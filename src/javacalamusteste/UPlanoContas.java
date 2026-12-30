package javacalamusteste;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Regras de negócio, validações hierárquicas e persistência da tabela planodecontas
 * no banco H2 (Calamus), em Java 17 LTS.
 *
 * Todas as consultas e atualizações passam por SelectApp.connect() utilizando
 * PreparedStatement, try-with-resources e datas VARCHAR(8) no formato AAAAMMDD.
 */
public class UPlanoContas {

    private long   lngCodigoReduzido;
    private String strTipoDeConta = "";
    private String strCodigoDeClassificacao = "";
    private String strNomeDaConta = "";
    private double dblSaldoIniciacao;
    private long   lngGrau;
    private String strDataInic = "";
    private String strDataFin = "";
    private double dblSaldInicDeb;
    private double dblSaldInicCred;
    private double dblMovDeb;
    private double dblMovCred;
    private double dblSaldFinDeb;
    private double dblSaldFinCred;
    private String ultimoErroTecnico = "";

    public UPlanoContas() {
    }

    public String getUltimoErroTecnico() {
        return ultimoErroTecnico;
    }

    public String textoDeErro(int intCodErro) {
        return switch (intCodErro) {
            case 200 -> "200. Conta não encontrada na tabela planodecontas (nenhum registro afetado).";
            case 204 -> "204. Erro de conexão ou SQL ao acessar/modificar a tabela planodecontas.";
            case 206 -> "206. A tabela planodecontas está vazia.";
            default  -> "Código de erro: " + intCodErro;
        };
    }

    public UPlanoContas(
            long clngCodigoReduzido,
            String cstrTipoDeConta,
            String cstrCodigoDeClassificacao,
            String cstrNomeDaConta,
            double cdblSaldoIniciacao,
            long clngGrau,
            String cstrDataInic,
            String cstrDataFin,
            double cdblSaldInicDeb,
            double cdblSaldInicCred,
            double cdblMovDeb,
            double cdblMovCred,
            double cdblSaldFinDeb,
            double cdblSaldFinCred) {
        this.lngCodigoReduzido        = clngCodigoReduzido;
        this.strTipoDeConta           = limpar(cstrTipoDeConta);
        this.strCodigoDeClassificacao = limpar(cstrCodigoDeClassificacao);
        this.strNomeDaConta           = limpar(cstrNomeDaConta);
        this.dblSaldoIniciacao        = cdblSaldoIniciacao;
        this.lngGrau                  = clngGrau;
        this.strDataInic              = limpar(cstrDataInic);
        this.strDataFin               = limpar(cstrDataFin);
        this.dblSaldInicDeb           = cdblSaldInicDeb;
        this.dblSaldInicCred          = cdblSaldInicCred;
        this.dblMovDeb                = cdblMovDeb;
        this.dblMovCred               = cdblMovCred;
        this.dblSaldFinDeb            = cdblSaldFinDeb;
        this.dblSaldFinCred           = cdblSaldFinCred;
    }

    // ==================== Regras de Negócio e Validações (Etapa 4) ====================

    /**
     * Calcula automaticamente o próximo código reduzido livre:
     * MAX(codigoreduzido) + 1, ou 1 caso a tabela planodecontas esteja vazia.
     */
    public int calcularProximoCodigoReduzido() {
        return apurarCodigoMaximoDaTabela() + 1;
    }

    /**
     * Calcula o grau hierárquico a partir da quantidade de grupos separados por '.':
     * Ex.: "1" -> 1 (Raiz), "1.01" -> 2, "1.01.01" -> 3, "1.01.01.001" -> 4.
     */
    public int determinarOGrauDaConta(String codClassificacao) {
        String cod = limpar(codClassificacao);
        if (cod.isEmpty()) {
            return 0;
        }
        return cod.split("\\.", -1).length;
    }

    /**
     * Retorna o código de classificação imediatamente superior (pai), ou "" para contas Raiz.
     */
    public String determinarCodContabilPai(String strCodContabilFilho) {
        String cod = limpar(strCodContabilFilho);
        int ultimoPonto = cod.lastIndexOf('.');
        return ultimoPonto <= 0 ? "" : cod.substring(0, ultimoPonto);
    }

    /**
     * Retorna toda a cadeia de ancestrais de uma conta (da Raiz até o pai imediato).
     * Ex.: para "1.01.01.001" retorna ["1", "1.01", "1.01.01"].
     */
    public List<String> obterCadeiaSuperior(String codClassificacao) {
        List<String> ancestrais = new ArrayList<>();
        String cod = limpar(codClassificacao);
        if (cod.isEmpty() || !cod.contains(".")) {
            return ancestrais;
        }
        String[] grupos = cod.split("\\.", -1);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < grupos.length - 1; i++) {
            if (i > 0) {
                sb.append('.');
            }
            sb.append(grupos[i]);
            ancestrais.add(sb.toString());
        }
        return ancestrais;
    }

    /**
     * Valida um código contábil (de classificação) contra a máscara do Plano de Contas,
     * comparando nível a nível conforme o tipo da conta (R, S ou A).
     *
     * Regras:
     * 1. Separa código e máscara pelos pontos literais usando split("\\.", -1).
     * 2. O código não pode ter mais níveis que a máscara (codigoSplit.length <= mascaraSplit.length).
     * 3. Se tipoConta for "R" (Raiz), exige codigoSplit.length == 1.
     * 4. Se tipoConta for "A" (Analítica), exige codigoSplit.length == mascaraSplit.length.
     *    Se tipoConta for "S" (ou legado "T", Sintética), exige nível intermediário.
     * 5. Nível 0: mascaraSplit[0] deve ser "X" (case-insensitive) e codigoSplit[0] deve casar com [1-9].
     * 6. Níveis 1+: codigoSplit[i] deve conter apenas dígitos [0-9]+ com a mesma quantidade
     *    de dígitos que a quantidade de "X" (case-insensitive) em mascaraSplit[i].
     *
     * @param codigo    código contábil de classificação (ex.: "1", "1.01", "1.01.01", "1.01.01.025")
     * @param mascara   máscara configurada em parametrosvariaveis (ex.: "X.XX.XX.XXX")
     * @param tipoConta tipo da conta ("R", "S", "T" ou "A"), ou null/vazio para validar qualquer nível
     * @return true se o código é válido perante a máscara e o tipo informados
     */
    public static boolean validarCodigoComMascara(String codigo, String mascara, String tipoConta) {
        return obterErrosCodigoComMascara(codigo, mascara, tipoConta).isEmpty();
    }

    /**
     * Sobrecarga sem tipoConta: valida o código contábil nível a nível contra o prefixo
     * correspondente da máscara (válido para contas R, S ou A).
     */
    public static boolean validarCodigoComMascara(String codigo, String mascara) {
        return validarCodigoComMascara(codigo, mascara, null);
    }

    /**
     * Valida o código contábil contra a máscara nível a nível e retorna a lista detalhada
     * de erros (lista vazia indica código válido).
     */
    public static List<String> obterErrosCodigoComMascara(
            String codigo, String mascara, String tipoConta) {
        List<String> erros = new ArrayList<>();

        String cod = limpar(codigo);
        String masc = limpar(mascara);

        if (masc.isEmpty()) {
            erros.add("Máscara do Plano de Contas não informada.");
            return erros;
        }
        if (cod.isEmpty()) {
            erros.add("Código de Classificação é obrigatório.");
            return erros;
        }
        if (cod.length() > 20) {
            erros.add("Código de Classificação deve ter no máximo 20 caracteres.");
            return erros;
        }

        String[] mascaraSplit = masc.split("\\.", -1);
        String[] codigoSplit = cod.split("\\.", -1);

        // Valida a estrutura da máscara (nível 0 = "X" case-insensitive; níveis 1+ = [Xx]+)
        if (!"X".equalsIgnoreCase(mascaraSplit[0])) {
            erros.add("Máscara inválida ('" + masc + "'): o 1º nível deve ser exatamente 'X'.");
            return erros;
        }
        for (int i = 1; i < mascaraSplit.length; i++) {
            if (!mascaraSplit[i].matches("[Xx]+")) {
                erros.add("Máscara inválida ('" + masc + "'): o nível " + (i + 1)
                        + " ('" + mascaraSplit[i] + "') deve conter apenas caracteres 'X'.");
                return erros;
            }
        }

        // Regra 2: o código não pode ter mais níveis que a máscara
        if (codigoSplit.length > mascaraSplit.length) {
            erros.add("Código de Classificação possui " + codigoSplit.length
                    + " níveis, mas a máscara '" + masc + "' possui apenas " + mascaraSplit.length + ".");
            return erros;
        }

        // Regras 3 e 4: quantidade de níveis exigida conforme tipo da conta
        String tipoNorm = (tipoConta == null) ? "" : PlanoContasDados.normalizarTipoConta(tipoConta);
        if ("R".equals(tipoNorm) && codigoSplit.length != 1) {
            erros.add("Conta Raiz (R) deve possuir exatamente 1 nível (sem pontos).");
        } else if ("A".equals(tipoNorm) && codigoSplit.length != mascaraSplit.length) {
            erros.add("Conta Analítica (A) deve preencher todos os " + mascaraSplit.length
                    + " níveis da máscara '" + masc + "'.");
        } else if ("S".equals(tipoNorm)) {
            if (mascaraSplit.length <= 2) {
                erros.add("A máscara '" + masc + "' não possui níveis intermediários para Conta Sintética (S).");
            } else if (codigoSplit.length < 2 || codigoSplit.length >= mascaraSplit.length) {
                erros.add("Conta Sintética (S) deve ocupar nível intermediário da máscara '" + masc
                        + "' (entre 2 e " + (mascaraSplit.length - 1) + " níveis).");
            }
        }

        // Regra 5: nível 0 deve ser exatamente 1 dígito numérico de 1 a 9 ([1-9])
        if (!codigoSplit[0].matches("[1-9]")) {
            erros.add("O 1º nível (Raiz) deve ser exatamente 1 dígito numérico de 1 a 9 (encontrado '"
                    + codigoSplit[0] + "').");
        }

        // Regra 6: níveis 1 em diante devem ter apenas dígitos [0-9]+ com a mesma quantidade de 'X'
        for (int i = 1; i < codigoSplit.length; i++) {
            int qtdEsperada = mascaraSplit[i].length();
            if (!codigoSplit[i].matches("[0-9]+")) {
                erros.add("Nível " + (i + 1) + " ('" + codigoSplit[i]
                        + "') deve conter apenas dígitos numéricos de 0 a 9.");
            } else if (codigoSplit[i].length() != qtdEsperada) {
                erros.add("Nível " + (i + 1) + " ('" + codigoSplit[i] + "') tem " + codigoSplit[i].length()
                        + " dígito(s), mas a máscara '" + masc + "' exige exatamente "
                        + qtdEsperada + " dígito(s).");
            }
        }

        return erros;
    }

    /**
     * Valida integralmente os dados de uma conta do Plano de Contas antes de gravar:
     * - Tipo de conta apenas R (Raiz), S (Sintética) ou A (Analítica)
     * - Conformidade estrutural exata com a máscara em parametrosvariaveis
     * - Raiz (R): 1 dígito de 1 a 9, sem pontos, sem repetição
     * - Sintética (S): níveis intermediários conforme grupos da máscara
     * - Analítica (A): código completo até o último grupo da máscara
     * - Unicidade de CODIGODECLASSIFICACAO na tabela
     * - Cadeia hierárquica completa (Raiz + todas as Sintéticas intermediárias já cadastradas)
     * - Nome da conta obrigatório (até 40 caracteres)
     *
     * @return lista de erros encontrados (lista vazia indica conta válida)
     */
    public List<String> validarConta(
            int codigoReduzido,
            String tipoDeConta,
            String codigoClassificacao,
            String nomeDaConta,
            boolean inclusao) {

        List<String> erros = new ArrayList<>();

        String tipo = limpar(tipoDeConta).toUpperCase();
        String cod = limpar(codigoClassificacao);
        String nome = limpar(nomeDaConta);

        if (codigoReduzido <= 0) {
            erros.add("Código Reduzido deve ser um número inteiro maior que zero.");
        }

        boolean tipoValido = "R".equals(tipo) || "S".equals(tipo) || "A".equals(tipo);
        if (!tipoValido) {
            erros.add("Tipo de Conta inválido. Informe apenas R (Raiz), S (Sintética) ou A (Analítica).");
        }

        if (nome.isEmpty()) {
            erros.add("Nome da Conta é obrigatório.");
        } else if (nome.length() > 40) {
            erros.add("Nome da Conta deve ter no máximo 40 caracteres.");
        }

        String mascara = new UParamVar().obterMascara();
        if (mascara.isEmpty()) {
            erros.add("Nenhuma máscara cadastrada em Parâmetros Variáveis.");
            return erros;
        }

        List<String> errosMascara = obterErrosCodigoComMascara(cod, mascara, tipoValido ? tipo : null);
        boolean estruturaOk = errosMascara.isEmpty();
        if (!estruturaOk) {
            erros.addAll(errosMascara);
        }

        // Unicidade e Integridade Hierárquica no H2
        if (estruturaOk) {
            if (existeClassificacaoDuplicada(cod, inclusao ? -1 : codigoReduzido)) {
                erros.add("Já existe uma conta cadastrada com o Código de Classificação '" + cod + "'.");
            }

            if ("S".equals(tipo) || "A".equals(tipo)) {
                List<String> faltantes = new ArrayList<>();
                for (String ancestral : obterCadeiaSuperior(cod)) {
                    if (!verificarSeCodigoContabilExisteBoolean(ancestral)) {
                        faltantes.add(ancestral);
                    }
                }
                if (!faltantes.isEmpty()) {
                    erros.add("Integridade hierárquica: cadastre primeiro a(s) conta(s) superior(es) ausente(s): "
                            + String.join(", ", faltantes) + ".");
                }
            }
        }

        return erros;
    }

    /**
     * Verifica se o código de classificação já existe em outro registro de planodecontas.
     */
    public boolean existeClassificacaoDuplicada(String codigoClassificacao, int ignorarCodigoReduzido) {
        String cod = limpar(codigoClassificacao);
        String sql = (ignorarCodigoReduzido > 0)
                ? "SELECT COUNT(*) FROM planodecontas WHERE TRIM(CODIGODECLASSIFICACAO) = ? AND codigoreduzido <> ?"
                : "SELECT COUNT(*) FROM planodecontas WHERE TRIM(CODIGODECLASSIFICACAO) = ?";

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, cod);
                if (ignorarCodigoReduzido > 0) {
                    ps.setInt(2, ignorarCodigoReduzido);
                }
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() && rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao verificar duplicidade de classificação: " + e.getMessage());
            return false;
        }
    }

    /**
     * Consulta as tabelas lancamentos e Lancamaux verificando se a conta já foi utilizada
     * em qualquer lançamento (por código reduzido ou código longo, a débito ou a crédito).
     */
    public boolean contaUsadaEmLancamentos(int codigoReduzido, String codigoClassificacao) {
        String codLongo = limpar(codigoClassificacao);
        String sqlLanc = """
                SELECT COUNT(*) FROM lancamentos
                WHERE debitoreduzido = ? OR creditoreduzido = ?
                   OR TRIM(debitolongo) = ? OR TRIM(creditolongo) = ?
                """;
        String sqlAux = """
                SELECT COUNT(*) FROM Lancamaux
                WHERE debitoreduzido = ? OR creditoreduzido = ?
                   OR TRIM(debitolongo) = ? OR TRIM(creditolongo) = ?
                """;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return false;
            }
            if (contarUsoEmTabela(conn, sqlLanc, codigoReduzido, codLongo) > 0) {
                return true;
            }
            return contarUsoEmTabela(conn, sqlAux, codigoReduzido, codLongo) > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao verificar uso da conta em lançamentos: " + e.getMessage());
            return true; // por segurança contábil, bloqueia em caso de erro de consulta
        }
    }

    private int contarUsoEmTabela(Connection conn, String sql, int codRed, String codLongo)
            throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, codRed);
            ps.setInt(2, codRed);
            ps.setString(3, codLongo);
            ps.setString(4, codLongo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    /**
     * Verifica se existem contas subordinadas (filhas) abaixo de uma conta Raiz ou Sintética.
     */
    public boolean verSeTemContaFilho(String strCodigoClassificacaoPai) {
        String pai = limpar(strCodigoClassificacaoPai);
        if (pai.isEmpty()) {
            return false;
        }
        String sql = "SELECT COUNT(*) FROM planodecontas WHERE TRIM(CODIGODECLASSIFICACAO) LIKE ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, pai + ".%");
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() && rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao verificar contas filhas: " + e.getMessage());
            return true;
        }
    }

    /**
     * Verifica se a conta pode ser alterada.
     *
     * @return mensagem explicativa de bloqueio, ou null se a alteração for permitida
     */
    public String verificarBloqueioAlteracao(int codigoReduzido, String codigoClassificacao) {
        if (contaUsadaEmLancamentos(codigoReduzido, codigoClassificacao)) {
            return "Esta conta (Código Reduzido " + codigoReduzido + " / Classificação "
                    + limpar(codigoClassificacao) + ") já possui lançamentos registrados em "
                    + "'lancamentos' ou 'Lancamaux' e não pode ser alterada.";
        }
        return null;
    }

    /**
     * Verifica se a conta pode ser excluída (trava de lançamentos + trava de contas filhas).
     *
     * @return mensagem explicativa de bloqueio, ou null se a exclusão for permitida
     */
    public String verificarBloqueioExclusao(
            int codigoReduzido, String tipoDeConta, String codigoClassificacao) {

        if (contaUsadaEmLancamentos(codigoReduzido, codigoClassificacao)) {
            return "Esta conta (Código Reduzido " + codigoReduzido + " / Classificação "
                    + limpar(codigoClassificacao) + ") já foi utilizada em lançamentos "
                    + "('lancamentos' ou 'Lancamaux') e não pode ser excluída.";
        }

        String tipoNorm = PlanoContasDados.normalizarTipoConta(tipoDeConta);
        if (("R".equals(tipoNorm) || "S".equals(tipoNorm)) && verSeTemContaFilho(codigoClassificacao)) {
            return "Não é permitido excluir a conta " + limpar(codigoClassificacao) + " ("
                    + ("R".equals(tipoNorm) ? "Raiz" : "Sintética")
                    + ") porque existem contas subordinadas vinculadas a ela no Plano de Contas.";
        }

        return null;
    }

    // ==================== CRUD Principal no H2 ====================

    /**
     * Inclui uma nova conta em planodecontas preenchendo automaticamente GRAU
     * e mantendo os campos auxiliares/balancete compatíveis (datas AAAAMMDD e saldos 0.00).
     */
    public int incluirConta(
            int codigoReduzido,
            String tipoDeConta,
            String codigoClassificacao,
            String nomeDaConta) {

        String tipo = limpar(tipoDeConta).toUpperCase();
        String cod = limpar(codigoClassificacao);
        String nome = limpar(nomeDaConta);
        int grau = determinarOGrauDaConta(cod);

        UParamVar uParamVar = new UParamVar();
        String dataInic = uParamVar.obterDataInicial();
        String dataFin = uParamVar.obterDataFinal();

        String sql = """
                INSERT INTO planodecontas (
                    codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA,
                    SALDOINICIACAO, GRAU, DATAINIC, DATAFIN,
                    SALDINICDEB, SALDINICCRED, MOVDEB, MOVCRED, SALDFINDEB, SALDFINCRED
                ) VALUES (?, ?, ?, ?, 0, ?, ?, ?, 0.00, 0.00, 0.00, 0.00, 0.00, 0.00)
                """;

        ultimoErroTecnico = "";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                ultimoErroTecnico = "Não foi possível conectar ao banco H2 (" + SelectApp.DB_URL + ").";
                return 204;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, codigoReduzido);
                ps.setString(2, tipo);
                ps.setString(3, cod);
                ps.setString(4, nome);
                ps.setInt(5, grau);
                ps.setString(6, dataInic);
                ps.setString(7, dataFin);
                ps.executeUpdate();
                if (!conn.getAutoCommit()) {
                    conn.commit();
                }
                return 0;
            }
        } catch (SQLException e) {
            ultimoErroTecnico = formatarErroSql("incluir conta (codigoreduzido=" + codigoReduzido + ")", e);
            System.err.println(ultimoErroTecnico);
            return 204;
        }
    }

    /**
     * Atualiza os dados cadastrais de uma conta (TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA, GRAU),
     * preservando intactos os campos auxiliares/balancete (SALDOINICIACAO, DATAINIC, DATAFIN e saldos).
     */
    public int alterarConta(
            int codigoReduzido,
            String tipoDeConta,
            String codigoClassificacao,
            String nomeDaConta) {

        String tipo = limpar(tipoDeConta).toUpperCase();
        String cod = limpar(codigoClassificacao);
        String nome = limpar(nomeDaConta);
        int grau = determinarOGrauDaConta(cod);

        String sql = """
                UPDATE planodecontas
                SET TIPODECONTA = ?, CODIGODECLASSIFICACAO = ?, NOMEDACONTA = ?, GRAU = ?
                WHERE codigoreduzido = ?
                """;

        ultimoErroTecnico = "";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                ultimoErroTecnico = "Não foi possível conectar ao banco H2 (" + SelectApp.DB_URL + ").";
                return 204;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, tipo);
                ps.setString(2, cod);
                ps.setString(3, nome);
                ps.setInt(4, grau);
                ps.setInt(5, codigoReduzido);
                int afetados = ps.executeUpdate();
                if (!conn.getAutoCommit()) {
                    conn.commit();
                }
                if (afetados == 0) {
                    ultimoErroTecnico = "Nenhum registro atualizado em planodecontas para codigoreduzido="
                            + codigoReduzido + " (classificação '" + cod + "').";
                    return 200;
                }
                return 0;
            }
        } catch (SQLException e) {
            ultimoErroTecnico = formatarErroSql("alterar conta (codigoreduzido=" + codigoReduzido + ")", e);
            System.err.println(ultimoErroTecnico);
            return 204;
        }
    }

    /**
     * Exclui uma conta pelo código reduzido após validação prévia de travas.
     */
    public int excluirConta(int codigoReduzido) {
        return excluirConta(codigoReduzido, null);
    }

    /**
     * Exclui uma conta pelo código reduzido (com diagnóstico detalhado pela classificação
     * caso nenhum registro seja afetado) e registra eventual motivo técnico em {@link #getUltimoErroTecnico()}.
     */
    public int excluirConta(int codigoReduzido, String codigoClassificacao) {
        String codClassif = limpar(codigoClassificacao);
        String sql = "DELETE FROM planodecontas WHERE codigoreduzido = ?";
        ultimoErroTecnico = "";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                ultimoErroTecnico = "Não foi possível conectar ao banco H2 (" + SelectApp.DB_URL + ").";
                return 204;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, codigoReduzido);
                int afetados = ps.executeUpdate();
                if (afetados > 0) {
                    if (!conn.getAutoCommit()) {
                        conn.commit();
                    }
                    return 0;
                }
            }

            // Diagnóstico detalhado quando DELETE por codigoreduzido afeta 0 registros
            if (!codClassif.isEmpty()) {
                String sqlDiag = """
                        SELECT codigoreduzido, CODIGODECLASSIFICACAO, NOMEDACONTA
                        FROM planodecontas
                        WHERE TRIM(CODIGODECLASSIFICACAO) = ?
                        """;
                try (PreparedStatement psDiag = conn.prepareStatement(sqlDiag)) {
                    psDiag.setString(1, codClassif);
                    try (ResultSet rs = psDiag.executeQuery()) {
                        if (rs.next()) {
                            Object codRedBanco = rs.getObject("codigoreduzido");
                            if (codRedBanco == null) {
                                String sqlDelNull = "DELETE FROM planodecontas "
                                        + "WHERE codigoreduzido IS NULL AND TRIM(CODIGODECLASSIFICACAO) = ?";
                                try (PreparedStatement psDelNull = conn.prepareStatement(sqlDelNull)) {
                                    psDelNull.setString(1, codClassif);
                                    if (psDelNull.executeUpdate() > 0) {
                                        if (!conn.getAutoCommit()) {
                                            conn.commit();
                                        }
                                        return 0;
                                    }
                                }
                            }
                            ultimoErroTecnico = "DELETE por codigoreduzido=" + codigoReduzido
                                    + " afetou 0 registros, mas a classificação '" + codClassif
                                    + "' existe no banco H2 com codigoreduzido=" + codRedBanco + ".";
                            System.err.println(ultimoErroTecnico);
                            return 200;
                        }
                    }
                }
            }

            ultimoErroTecnico = "DELETE por codigoreduzido=" + codigoReduzido
                    + (codClassif.isEmpty() ? "" : " (classificação '" + codClassif + "')")
                    + " afetou 0 registros: conta não encontrada na tabela planodecontas "
                    + "(pode já ter sido excluída ou a listagem em tela estava desatualizada).";
            System.err.println(ultimoErroTecnico);
            return 200;
        } catch (SQLException e) {
            ultimoErroTecnico = formatarErroSql("excluir conta (codigoreduzido=" + codigoReduzido + ")", e);
            System.err.println(ultimoErroTecnico);
            return 204;
        }
    }

    private static String formatarErroSql(String operacao, SQLException e) {
        return "Erro SQL ao " + operacao + ": " + e.getMessage()
                + " [SQLState=" + e.getSQLState() + ", ErrorCode=" + e.getErrorCode() + "]";
    }

    // ==================== Métodos de Consulta e Compatibilidade com Demais Módulos ====================

    public long contarLinhasTabelaPlanoDeContas() {
        return contarLinhasTabelaPlanoDeContas(null);
    }

    public long contarLinhasTabelaPlanoDeContas(Connection con) {
        String sql = "SELECT COUNT(*) FROM planodecontas";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao contar planodecontas: " + e.getMessage());
            return 0;
        }
    }

    public long contarLinhasTabelaPlanoDeContas(Connection con, String strSQLConsulta) {
        if (strSQLConsulta == null || strSQLConsulta.isBlank()) {
            return contarLinhasTabelaPlanoDeContas();
        }
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0;
            }
            try (PreparedStatement ps = conn.prepareStatement(strSQLConsulta);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao contar planodecontas com filtro: " + e.getMessage());
            return 0;
        }
    }

    public int verSeTabelaPlanoContasVazio() {
        return contarLinhasTabelaPlanoDeContas() < 1 ? 206 : 0;
    }

    public int verSeTabelaPlanoContasVazio(Connection con) {
        return verSeTabelaPlanoContasVazio();
    }

    public int apurarCodigoMaximoDaTabela() {
        return apurarCodigoMaximoDaTabela(null);
    }

    public int apurarCodigoMaximoDaTabela(Connection con) {
        String sql = "SELECT COALESCE(MAX(codigoreduzido), 0) FROM planodecontas";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao apurar código máximo em planodecontas: " + e.getMessage());
            return 0;
        }
    }

    public int apurarGrauMaximoDaTabela(Connection con) {
        String sql = "SELECT COALESCE(MAX(GRAU), 0) FROM planodecontas";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao apurar grau máximo em planodecontas: " + e.getMessage());
            return 0;
        }
    }

    /**
     * Verifica se o código reduzido existe E é conta Analítica ('A').
     * Mantém contrato legado: 0 = existe e é analítica, >0 = não encontrada ou não analítica.
     */
    public int verificarSeCodigoReduzidoExiste(Connection con, int intCodigoReduzido) {
        String sql = "SELECT TIPODECONTA FROM planodecontas WHERE codigoreduzido = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 2002;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, intCodigoReduzido);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        return 2001;
                    }
                    String tipo = limpar(rs.getString("TIPODECONTA")).toUpperCase();
                    return "A".equals(tipo) ? 0 : 2002;
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao verificar código reduzido: " + e.getMessage());
            return 2002;
        }
    }

    public int verificarSeCodigoReduzidoExisteTodasContas(Connection con, int intCodigoReduzido) {
        String sql = "SELECT COUNT(*) FROM planodecontas WHERE codigoreduzido = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 200;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, intCodigoReduzido);
                try (ResultSet rs = ps.executeQuery()) {
                    return (rs.next() && rs.getInt(1) > 0) ? 0 : 200;
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao verificar código reduzido (todas): " + e.getMessage());
            return 200;
        }
    }

    public int verificarSeEcontaAnalitica(Connection con, int intCodigoReduzido) {
        return verificarSeCodigoReduzidoExiste(con, intCodigoReduzido) == 0 ? 0 : 200;
    }

    public int verificarSeContaEAnalitica(Connection con, String strCodigoContabil) {
        String sql = "SELECT TIPODECONTA FROM planodecontas WHERE TRIM(CODIGODECLASSIFICACAO) = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 204;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, limpar(strCodigoContabil));
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        return 229;
                    }
                    return "A".equalsIgnoreCase(limpar(rs.getString("TIPODECONTA"))) ? 0 : 200;
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao verificar se conta é analítica: " + e.getMessage());
            return 204;
        }
    }

    public int verificarSeCodigoContabilExiste(String strCodigoContabil) {
        return verificarSeCodigoContabilExiste(null, strCodigoContabil);
    }

    public int verificarSeCodigoContabilExiste(Connection con, String strCodigoContabil) {
        return verificarSeCodigoContabilExisteBoolean(strCodigoContabil) ? 0 : 229;
    }

    public int verificarSeCodigoContabilExiste(String strCodigoContabil, int intCodigoReduzido) {
        return verificarSeCodigoContabilExiste(null, strCodigoContabil, intCodigoReduzido);
    }

    public int verificarSeCodigoContabilExiste(
            Connection con, String strCodigoContabil, int intCodigoReduzido) {
        return existeClassificacaoDuplicada(strCodigoContabil, intCodigoReduzido) ? 204 : 0;
    }

    public boolean verificarSeCodigoContabilExisteBoolean(String strCodigoContabil) {
        return verificarSeCodigoContabilExisteBoolean(null, strCodigoContabil);
    }

    public boolean verificarSeCodigoContabilExisteBoolean(Connection con, String strCodigoContabil) {
        String cod = limpar(strCodigoContabil);
        if (cod.isEmpty()) {
            return false;
        }
        String sql = "SELECT COUNT(*) FROM planodecontas WHERE TRIM(CODIGODECLASSIFICACAO) = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, cod);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() && rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao verificar código contábil: " + e.getMessage());
            return false;
        }
    }

    public String obterCodigoContabil(Connection con, int intCodigoReduzido) {
        return obterCodigoContabilTodosTipos(con, intCodigoReduzido);
    }

    public String obterCodigoContabilTodosTipos(Connection con, int intCodigoReduzido) {
        String sql = "SELECT CODIGODECLASSIFICACAO FROM planodecontas WHERE codigoreduzido = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return "";
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, intCodigoReduzido);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? limpar(rs.getString(1)) : "";
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao obter código contábil: " + e.getMessage());
            return "";
        }
    }

    public String obterNomeDaConta(Connection con, int intCodigoReduzido) {
        String sql = "SELECT NOMEDACONTA FROM planodecontas WHERE codigoreduzido = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return "";
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, intCodigoReduzido);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? limpar(rs.getString(1)) : "";
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao obter nome da conta: " + e.getMessage());
            return "";
        }
    }

    public String obterTipoDaConta(int intCodigoReduzido) {
        return obterTipoDaConta(null, intCodigoReduzido);
    }

    public String obterTipoDaConta(Connection con, int intCodigoReduzido) {
        String sql = "SELECT TIPODECONTA FROM planodecontas WHERE codigoreduzido = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return "";
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, intCodigoReduzido);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? PlanoContasDados.normalizarTipoConta(rs.getString(1)) : "";
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao obter tipo da conta: " + e.getMessage());
            return "";
        }
    }

    public String obterDataInicial(Connection con, String strSeparador) {
        String sql = "SELECT DATAINIC FROM planodecontas FETCH FIRST 1 ROW ONLY";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return "";
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return formatarDataComSeparador(limpar(rs.getString(1)), strSeparador);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao obter DATAINIC de planodecontas: " + e.getMessage());
        }
        return "";
    }

    public String obterDataFinal(Connection con, String strSeparador) {
        String sql = "SELECT DATAFIN FROM planodecontas FETCH FIRST 1 ROW ONLY";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return "";
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return formatarDataComSeparador(limpar(rs.getString(1)), strSeparador);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao obter DATAFIN de planodecontas: " + e.getMessage());
        }
        return "";
    }

    private static String formatarDataComSeparador(String dataAAAAMMDD, String separador) {
        String exib = ValidadorData.formatarParaExibicao(dataAAAAMMDD);
        if (exib.isEmpty()) {
            return "";
        }
        String sep = (separador == null || separador.isEmpty()) ? "/" : separador;
        return "/".equals(sep) ? exib : exib.replace("/", sep);
    }

    // ==================== Assinaturas Legadas de CRUD ====================

    public int incluirUmaConta(
            String strCODIGOREDUZIDO,
            String strTIPODECONTA,
            String strCODIGODECLASSIFICACAO,
            String strNOMEDACONTA,
            String strSALDOINICIACAO,
            String strGRAU,
            String strDATAINI,
            String strDATAFIN,
            String strSALDINICDEB,
            String strSALDINICCRED,
            String strMOVDEB,
            String strMOVCRED,
            String strSALDFINDEB,
            String strSALDFINCRED) {
        int codRed = parseIntSeguro(strCODIGOREDUZIDO);
        List<String> erros = validarConta(
                codRed, strTIPODECONTA, strCODIGODECLASSIFICACAO, strNOMEDACONTA, true);
        if (!erros.isEmpty()) {
            return 204;
        }
        return incluirConta(codRed, strTIPODECONTA, strCODIGODECLASSIFICACAO, strNOMEDACONTA);
    }

    public int alterarUmaConta(
            Connection con,
            String strCODIGOREDUZIDO,
            String strTIPODECONTA,
            String strCODIGODECLASSIFICACAO,
            String strNOMEDACONTA,
            String strSALDOINICIACAO,
            String strGRAU,
            String strDATAINI,
            String strDATAFIN,
            String strSALDINICDEB,
            String strSALDINICCRED,
            String strMOVDEB,
            String strMOVCRED,
            String strSALDFINDEB,
            String strSALDFINCRED) {
        return alterarUmaConta(
                strCODIGOREDUZIDO, strTIPODECONTA, strCODIGODECLASSIFICACAO, strNOMEDACONTA,
                strSALDOINICIACAO, strGRAU, strDATAINI, strDATAFIN,
                strSALDINICDEB, strSALDINICCRED, strMOVDEB, strMOVCRED, strSALDFINDEB, strSALDFINCRED);
    }

    public int alterarUmaConta(
            String strCODIGOREDUZIDO,
            String strTIPODECONTA,
            String strCODIGODECLASSIFICACAO,
            String strNOMEDACONTA,
            String strSALDOINICIACAO,
            String strGRAU,
            String strDATAINI,
            String strDATAFIN,
            String strSALDINICDEB,
            String strSALDINICCRED,
            String strMOVDEB,
            String strMOVCRED,
            String strSALDFINDEB,
            String strSALDFINCRED) {
        int codRed = parseIntSeguro(strCODIGOREDUZIDO);
        if (verificarBloqueioAlteracao(codRed, strCODIGODECLASSIFICACAO) != null) {
            return 204;
        }
        List<String> erros = validarConta(
                codRed, strTIPODECONTA, strCODIGODECLASSIFICACAO, strNOMEDACONTA, false);
        if (!erros.isEmpty()) {
            return 204;
        }
        return alterarConta(codRed, strTIPODECONTA, strCODIGODECLASSIFICACAO, strNOMEDACONTA);
    }

    public int excluirUmaConta(String strCodigoReduzido) {
        int codRed = parseIntSeguro(strCodigoReduzido);
        String tipo = obterTipoDaConta(codRed);
        String codClassif = obterCodigoContabilTodosTipos(null, codRed);
        if (verificarBloqueioExclusao(codRed, tipo, codClassif) != null) {
            return 204;
        }
        return excluirConta(codRed);
    }

    public int esvaziarTabelaPlanoContas(Connection con) {
        String sql = "DELETE FROM planodecontas";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 204;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao esvaziar planodecontas: " + e.getMessage());
            return 204;
        }
    }

    // ==================== Consistência, Saldos e Balancete ====================

    public record ResultadoConsistenciaPlano(int totalContasVerificadas, List<String> inconsistencias) {
        public boolean isConsistente() {
            return inconsistencias == null || inconsistencias.isEmpty();
        }
    }

    /**
     * Verifica consistência hierárquica do Plano de Contas (todas as contas S e A devem ter
     * toda a cadeia superior cadastrada e grau coerente com a classificação), retornando resultado estruturado.
     */
    public ResultadoConsistenciaPlano verificarConsistenciaPlanoContasDetalhado() throws SQLException {
        List<String> inconsistencias = new ArrayList<>();
        int totalContas = 0;
        String sql = """
                SELECT codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA, GRAU
                FROM planodecontas
                ORDER BY CODIGODECLASSIFICACAO
                """;
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2.");
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    totalContas++;
                    int codRed = rs.getInt("codigoreduzido");
                    String tipo = PlanoContasDados.normalizarTipoConta(rs.getString("TIPODECONTA"));
                    String cod = limpar(rs.getString("CODIGODECLASSIFICACAO"));
                    int grauBanco = rs.getInt("GRAU");
                    int grauEsperado = determinarOGrauDaConta(cod);

                    if (grauBanco != grauEsperado) {
                        inconsistencias.add("Conta " + codRed + " (" + cod
                                + "): grau divergente (banco=" + grauBanco
                                + ", esperado=" + grauEsperado + ")");
                    }
                    if ("S".equals(tipo) || "A".equals(tipo)) {
                        for (String pai : obterCadeiaSuperior(cod)) {
                            if (!verificarSeCodigoContabilExisteBoolean(pai)) {
                                inconsistencias.add("Conta " + codRed + " (" + cod
                                        + "): conta superior ausente -> " + pai);
                            }
                        }
                    }
                }
            }
        }
        return new ResultadoConsistenciaPlano(totalContas, inconsistencias);
    }

    /**
     * Verifica consistência hierárquica do Plano de Contas (todas as contas S e A devem ter
     * toda a cadeia superior cadastrada e grau coerente com a classificação).
     */
    public String verificarConsistenciaPlanoContas(Connection con) {
        try {
            ResultadoConsistenciaPlano res = verificarConsistenciaPlanoContasDetalhado();
            if (res.isConsistente()) {
                return "Plano de Contas consistente! Nenhuma irregularidade encontrada.";
            }
            return String.join("\n", res.inconsistencias()) + "\n";
        } catch (SQLException e) {
            return "Erro ao verificar consistência do Plano de Contas: " + e.getMessage();
        }
    }

    public int zerarTodosCamposDeValorDoPlanoDeContas(Connection con) {
        String sql = """
                UPDATE planodecontas
                SET SALDINICDEB = 0.00, SALDINICCRED = 0.00,
                    MOVDEB = 0.00, MOVCRED = 0.00,
                    SALDFINDEB = 0.00, SALDFINCRED = 0.00
                """;
        return executarUpdateSimples(sql);
    }

    public int zerarTodosOsCampos(Connection con) {
        String sql = """
                UPDATE planodecontas
                SET SALDOINICIACAO = 0,
                    SALDINICDEB = 0.00, SALDINICCRED = 0.00,
                    MOVDEB = 0.00, MOVCRED = 0.00,
                    SALDFINDEB = 0.00, SALDFINCRED = 0.00
                """;
        return executarUpdateSimples(sql);
    }

    public int zerarSomasSinteticas(Connection con) {
        String sql = """
                UPDATE planodecontas
                SET SALDINICDEB = 0.00, SALDINICCRED = 0.00,
                    MOVDEB = 0.00, MOVCRED = 0.00,
                    SALDFINDEB = 0.00, SALDFINCRED = 0.00
                WHERE UPPER(TRIM(TIPODECONTA)) IN ('R', 'S', 'T')
                """;
        return executarUpdateSimples(sql);
    }

    public int zerarCampoSaldoIniciacaoDoPlanoDeContas(Connection con) {
        return executarUpdateSimples("UPDATE planodecontas SET SALDOINICIACAO = 0");
    }

    public int gravarDatasInicialeFinaldoPeriodo(Connection con, String strDataInicial, String strDataFinal) {
        String inicio = ValidadorData.paraAAAAMMDD(strDataInicial);
        String fim = ValidadorData.paraAAAAMMDD(strDataFinal);
        if (inicio == null || fim == null) {
            return 204;
        }
        String sql = "UPDATE planodecontas SET DATAINIC = ?, DATAFIN = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 204;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, inicio);
                ps.setString(2, fim);
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao gravar datas em planodecontas: " + e.getMessage());
            return 204;
        }
    }

    public int apurarSaldoInicialDebito(Connection con, String strDataInicial, String strDataFinal) {
        String inicio = ValidadorData.paraAAAAMMDD(strDataInicial);
        if (inicio == null) {
            return 204;
        }
        String sqlSel = """
                SELECT debitoreduzido, COALESCE(SUM(valordebito), 0) AS total
                FROM lancamentos
                WHERE datalancam < ?
                GROUP BY debitoreduzido
                """;
        return acumularColunaSaldo("SALDINICDEB", sqlSel, inicio, null);
    }

    public int apurarSaldoInicialCredito(Connection con, String strDataInicial, String strDataFinal) {
        String inicio = ValidadorData.paraAAAAMMDD(strDataInicial);
        if (inicio == null) {
            return 204;
        }
        String sqlSel = """
                SELECT creditoreduzido, COALESCE(SUM(valorcredito), 0) AS total
                FROM lancamentos
                WHERE datalancam < ?
                GROUP BY creditoreduzido
                """;
        return acumularColunaSaldo("SALDINICCRED", sqlSel, inicio, null);
    }

    public int apurarMovimentoDebito(Connection con, String strDataInicial, String strDataFinal) {
        String inicio = ValidadorData.paraAAAAMMDD(strDataInicial);
        String fim = ValidadorData.paraAAAAMMDD(strDataFinal);
        if (inicio == null || fim == null) {
            return 204;
        }
        String sqlSel = """
                SELECT debitoreduzido, COALESCE(SUM(valordebito), 0) AS total
                FROM lancamentos
                WHERE datalancam >= ? AND datalancam <= ?
                GROUP BY debitoreduzido
                """;
        return acumularColunaSaldo("MOVDEB", sqlSel, inicio, fim);
    }

    public int apurarMovimentoCredito(Connection con, String strDataInicial, String strDataFinal) {
        String inicio = ValidadorData.paraAAAAMMDD(strDataInicial);
        String fim = ValidadorData.paraAAAAMMDD(strDataFinal);
        if (inicio == null || fim == null) {
            return 204;
        }
        String sqlSel = """
                SELECT creditoreduzido, COALESCE(SUM(valorcredito), 0) AS total
                FROM lancamentos
                WHERE datalancam >= ? AND datalancam <= ?
                GROUP BY creditoreduzido
                """;
        return acumularColunaSaldo("MOVCRED", sqlSel, inicio, fim);
    }

    private int acumularColunaSaldo(String colunaDestino, String sqlSelect, String p1, String p2) {
        String sqlUpd = "UPDATE planodecontas SET " + colunaDestino + " = ? WHERE codigoreduzido = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 204;
            }
            try (PreparedStatement sel = conn.prepareStatement(sqlSelect);
                 PreparedStatement upd = conn.prepareStatement(sqlUpd)) {
                sel.setString(1, p1);
                if (p2 != null) {
                    sel.setString(2, p2);
                }
                try (ResultSet rs = sel.executeQuery()) {
                    while (rs.next()) {
                        int codRed = rs.getInt(1);
                        BigDecimal total = rs.getBigDecimal(2);
                        upd.setBigDecimal(1, total == null ? BigDecimal.ZERO : total.setScale(2, RoundingMode.HALF_UP));
                        upd.setInt(2, codRed);
                        upd.executeUpdate();
                    }
                }
            }
            return 0;
        } catch (SQLException e) {
            System.err.println("Erro ao apurar " + colunaDestino + ": " + e.getMessage());
            return 204;
        }
    }

    public double apurarSaldoFinalTotalContasAnaliticas(Connection con, String strCampoAserSomado) {
        return apurarSaldoFinalTotalContasAnaliticas(con, strCampoAserSomado, "");
    }

    public double apurarSaldoFinalTotalContasAnaliticas(
            Connection con, String strCampoAserSomado, String strGruposDeContas) {
        return apurarSaldoFinalTotalContasAnaliticasBD(strCampoAserSomado, strGruposDeContas).doubleValue();
    }

    /**
     * Soma uma das 6 colunas de saldo/movimento das contas analíticas ('A') usando BigDecimal.
     * O parâmetro grupos aceita dígitos de raízes (ex.: "3", "4", "34" para grupos 3 e 4) ou vazio para todos.
     */
    public BigDecimal apurarSaldoFinalTotalContasAnaliticasBD(
            String strCampoAserSomado, String strGruposDeContas) {
        String campoValidado = switch (limpar(strCampoAserSomado).toUpperCase(Locale.ROOT)) {
            case "SALDINICDEB"  -> "SALDINICDEB";
            case "SALDINICCRED" -> "SALDINICCRED";
            case "MOVDEB"       -> "MOVDEB";
            case "MOVCRED"      -> "MOVCRED";
            case "SALDFINDEB"   -> "SALDFINDEB";
            case "SALDFINCRED"  -> "SALDFINCRED";
            default -> "";
        };
        if (campoValidado.isEmpty()) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }

        StringBuilder sql = new StringBuilder(
                "SELECT COALESCE(SUM(" + campoValidado + "), 0) FROM planodecontas "
                + "WHERE UPPER(TRIM(TIPODECONTA)) = 'A'");

        String grupos = limpar(strGruposDeContas);
        List<String> prefixos = new ArrayList<>();
        if (!grupos.isEmpty()) {
            if (grupos.matches("[1-9]+")) {
                sql.append(" AND (");
                for (int i = 0; i < grupos.length(); i++) {
                    if (i > 0) {
                        sql.append(" OR ");
                    }
                    sql.append("TRIM(CODIGODECLASSIFICACAO) LIKE ?");
                    prefixos.add(grupos.charAt(i) + "%");
                }
                sql.append(")");
            } else {
                String[] tokens = grupos.split("[,\\s]+");
                List<String> validos = new ArrayList<>();
                for (String tk : tokens) {
                    if (tk.matches("[1-9]")) {
                        validos.add(tk + "%");
                    }
                }
                if (!validos.isEmpty()) {
                    sql.append(" AND (");
                    for (int i = 0; i < validos.size(); i++) {
                        if (i > 0) {
                            sql.append(" OR ");
                        }
                        sql.append("TRIM(CODIGODECLASSIFICACAO) LIKE ?");
                    }
                    sql.append(")");
                    prefixos.addAll(validos);
                }
            }
        }

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
            }
            try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
                for (int i = 0; i < prefixos.size(); i++) {
                    ps.setString(i + 1, prefixos.get(i));
                }
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        BigDecimal bd = rs.getBigDecimal(1);
                        return bd == null
                                ? BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP)
                                : bd.setScale(2, RoundingMode.HALF_UP);
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao somar saldo de contas analíticas: " + e.getMessage());
        }
        return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }

    public double inverterSinalDeContasPares(String strCodigoContabil, double curValorOriginal) {
        String cod = limpar(strCodigoContabil);
        if (cod.isEmpty()) {
            return curValorOriginal;
        }
        char raiz = cod.charAt(0);
        if (Character.isDigit(raiz) && ((raiz - '0') % 2 == 0)) {
            return -curValorOriginal;
        }
        return curValorOriginal;
    }

    public int dunga(Connection con, int intInicialMovimentoFinal, String strComplementoDigitado) {
        UExportacao.ResultadoExportacao res = new UExportacao()
                .exportarDunga(intInicialMovimentoFinal, strComplementoDigitado);
        return res.sucesso() ? 0 : res.codigoErro();
    }

    public int testarGerarPeriodo(Connection con) {
        UParamVar uv = new UParamVar();
        return gerarPeriodoNovo(con, uv.obterDataInicial(), uv.obterDataFinal());
    }

    /**
     * Gera os dados básicos do período [strDataInicial, strDataFinal] na tabela planodecontas:
     * 1) Zera colunas de saldo/movimento e grava DATAINIC/DATAFIN (VARCHAR(8) AAAAMMDD).
     * 2) Apura Saldo Inicial líquido (antes de DATAINIC), Movimento do Período e Saldo Final líquido
     *    para todas as contas Analíticas ('A') usando BigDecimal.
     * 3) Acumula os saldos e movimentos nas contas Sintéticas ('S'/'T') e Raiz ('R') de forma hierárquica.
     *
     * @return 0 em sucesso, ou código de erro (> 0)
     */
    public int gerarPeriodoNovo(Connection con, String strDataInicial, String strDataFinal) {
        String dataIni = ValidadorData.paraAAAAMMDD(strDataInicial);
        String dataFim = ValidadorData.paraAAAAMMDD(strDataFinal);
        if (dataIni == null || dataFim == null || !ValidadorData.isPeriodoValido(dataIni, dataFim)) {
            return 204;
        }

        final BigDecimal zero = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

        record ContaResumo(int codRed, String tipo, String codClassif) {}

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 204;
            }

            boolean autoCommitAnterior = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try {
                // 1. Zera valores e atualiza datas do período em todas as contas
                String sqlZerar = """
                        UPDATE planodecontas
                        SET DATAINIC = ?, DATAFIN = ?,
                            SALDINICDEB = 0.00, SALDINICCRED = 0.00,
                            MOVDEB = 0.00, MOVCRED = 0.00,
                            SALDFINDEB = 0.00, SALDFINCRED = 0.00
                        """;
                try (PreparedStatement ps = conn.prepareStatement(sqlZerar)) {
                    ps.setString(1, dataIni);
                    ps.setString(2, dataFim);
                    ps.executeUpdate();
                }

                // 2. Carrega todas as contas do plano
                List<ContaResumo> contas = new ArrayList<>();
                String sqlContas = """
                        SELECT codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO
                        FROM planodecontas
                        ORDER BY CODIGODECLASSIFICACAO
                        """;
                try (PreparedStatement ps = conn.prepareStatement(sqlContas);
                     ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        contas.add(new ContaResumo(
                                rs.getInt("codigoreduzido"),
                                limpar(rs.getString("TIPODECONTA")).toUpperCase(Locale.ROOT),
                                limpar(rs.getString("CODIGODECLASSIFICACAO"))
                        ));
                    }
                }

                // 3. Agrega saldos iniciais e movimentos a partir de lancamentos
                Map<Integer, BigDecimal> inicDebMap = carregarSomaPorConta(
                        conn,
                        "SELECT debitoreduzido, COALESCE(SUM(valordebito), 0) FROM lancamentos WHERE datalancam < ? GROUP BY debitoreduzido",
                        dataIni, null);
                Map<Integer, BigDecimal> inicCredMap = carregarSomaPorConta(
                        conn,
                        "SELECT creditoreduzido, COALESCE(SUM(valorcredito), 0) FROM lancamentos WHERE datalancam < ? GROUP BY creditoreduzido",
                        dataIni, null);
                Map<Integer, BigDecimal> movDebMap = carregarSomaPorConta(
                        conn,
                        "SELECT debitoreduzido, COALESCE(SUM(valordebito), 0) FROM lancamentos WHERE datalancam >= ? AND datalancam <= ? GROUP BY debitoreduzido",
                        dataIni, dataFim);
                Map<Integer, BigDecimal> movCredMap = carregarSomaPorConta(
                        conn,
                        "SELECT creditoreduzido, COALESCE(SUM(valorcredito), 0) FROM lancamentos WHERE datalancam >= ? AND datalancam <= ? GROUP BY creditoreduzido",
                        dataIni, dataFim);

                // 4. Calcula valores líquidos de cada conta Analítica ('A')
                Map<String, BigDecimal[]> valoresAnaliticas = new HashMap<>();
                // índice: [0]=saldInicDeb, [1]=saldInicCred, [2]=movDeb, [3]=movCred, [4]=saldFinDeb, [5]=saldFinCred
                Map<Integer, BigDecimal[]> valoresPorCodRed = new HashMap<>();

                for (ContaResumo c : contas) {
                    if (!"A".equals(c.tipo())) {
                        continue;
                    }
                    BigDecimal rawInicDeb  = inicDebMap.getOrDefault(c.codRed(), zero);
                    BigDecimal rawInicCred = inicCredMap.getOrDefault(c.codRed(), zero);
                    BigDecimal saldoInicLiq = rawInicDeb.subtract(rawInicCred).setScale(2, RoundingMode.HALF_UP);

                    BigDecimal saldInicDeb  = saldoInicLiq.compareTo(BigDecimal.ZERO) > 0 ? saldoInicLiq : zero;
                    BigDecimal saldInicCred = saldoInicLiq.compareTo(BigDecimal.ZERO) < 0 ? saldoInicLiq.abs() : zero;

                    BigDecimal movDeb  = movDebMap.getOrDefault(c.codRed(), zero);
                    BigDecimal movCred = movCredMap.getOrDefault(c.codRed(), zero);

                    BigDecimal saldoFinLiq = saldoInicLiq.add(movDeb).subtract(movCred).setScale(2, RoundingMode.HALF_UP);
                    BigDecimal saldFinDeb  = saldoFinLiq.compareTo(BigDecimal.ZERO) > 0 ? saldoFinLiq : zero;
                    BigDecimal saldFinCred = saldoFinLiq.compareTo(BigDecimal.ZERO) < 0 ? saldoFinLiq.abs() : zero;

                    BigDecimal[] arr = new BigDecimal[]{
                        saldInicDeb, saldInicCred, movDeb, movCred, saldFinDeb, saldFinCred
                    };
                    valoresAnaliticas.put(c.codClassif(), arr);
                    valoresPorCodRed.put(c.codRed(), arr);
                }

                // 5. Acumula contas Sintéticas ('S'/'T') e Raiz ('R') somando todas as analíticas subordinadas
                for (ContaResumo c : contas) {
                    if ("A".equals(c.tipo()) || c.codClassif().isEmpty()) {
                        continue;
                    }
                    String prefixo = c.codClassif() + ".";
                    BigDecimal somaInicLiq = zero;
                    BigDecimal somaMovDeb  = zero;
                    BigDecimal somaMovCred = zero;

                    for (Map.Entry<String, BigDecimal[]> entry : valoresAnaliticas.entrySet()) {
                        if (entry.getKey().startsWith(prefixo)) {
                            BigDecimal[] v = entry.getValue();
                            somaInicLiq = somaInicLiq.add(v[0]).subtract(v[1]);
                            somaMovDeb  = somaMovDeb.add(v[2]);
                            somaMovCred = somaMovCred.add(v[3]);
                        }
                    }

                    somaInicLiq = somaInicLiq.setScale(2, RoundingMode.HALF_UP);
                    somaMovDeb  = somaMovDeb.setScale(2, RoundingMode.HALF_UP);
                    somaMovCred = somaMovCred.setScale(2, RoundingMode.HALF_UP);
                    BigDecimal somaFinLiq = somaInicLiq.add(somaMovDeb).subtract(somaMovCred).setScale(2, RoundingMode.HALF_UP);

                    BigDecimal saldInicDeb  = somaInicLiq.compareTo(BigDecimal.ZERO) > 0 ? somaInicLiq : zero;
                    BigDecimal saldInicCred = somaInicLiq.compareTo(BigDecimal.ZERO) < 0 ? somaInicLiq.abs() : zero;
                    BigDecimal saldFinDeb   = somaFinLiq.compareTo(BigDecimal.ZERO) > 0 ? somaFinLiq : zero;
                    BigDecimal saldFinCred  = somaFinLiq.compareTo(BigDecimal.ZERO) < 0 ? somaFinLiq.abs() : zero;

                    valoresPorCodRed.put(c.codRed(), new BigDecimal[]{
                        saldInicDeb, saldInicCred, somaMovDeb, somaMovCred, saldFinDeb, saldFinCred
                    });
                }

                // 6. Grava todos os valores calculados em lote na tabela planodecontas
                String sqlUpd = """
                        UPDATE planodecontas
                        SET SALDINICDEB = ?, SALDINICCRED = ?,
                            MOVDEB = ?, MOVCRED = ?,
                            SALDFINDEB = ?, SALDFINCRED = ?
                        WHERE codigoreduzido = ?
                        """;
                try (PreparedStatement ps = conn.prepareStatement(sqlUpd)) {
                    for (Map.Entry<Integer, BigDecimal[]> entry : valoresPorCodRed.entrySet()) {
                        BigDecimal[] v = entry.getValue();
                        ps.setBigDecimal(1, v[0]);
                        ps.setBigDecimal(2, v[1]);
                        ps.setBigDecimal(3, v[2]);
                        ps.setBigDecimal(4, v[3]);
                        ps.setBigDecimal(5, v[4]);
                        ps.setBigDecimal(6, v[5]);
                        ps.setInt(7, entry.getKey());
                        ps.addBatch();
                    }
                    ps.executeBatch();
                }

                conn.commit();
                return 0;
            } catch (SQLException e) {
                conn.rollback();
                System.err.println("Erro ao gerar período novo no H2: " + e.getMessage());
                return 204;
            } finally {
                conn.setAutoCommit(autoCommitAnterior);
            }
        } catch (SQLException e) {
            System.err.println("Erro de conexão ao gerar período novo: " + e.getMessage());
            return 204;
        }
    }

    private Map<Integer, BigDecimal> carregarSomaPorConta(
            Connection conn, String sql, String p1, String p2) throws SQLException {
        Map<Integer, BigDecimal> mapa = new HashMap<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p1);
            if (p2 != null) {
                ps.setString(2, p2);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int codRed = rs.getInt(1);
                    BigDecimal val = rs.getBigDecimal(2);
                    if (codRed > 0 && val != null) {
                        mapa.put(codRed, val.setScale(2, RoundingMode.HALF_UP));
                    }
                }
            }
        }
        return mapa;
    }

    public int processarImpressaoBalancete(
            Connection con,
            int intImprimirNulos,
            int intImprimirDataHoje,
            int intMaxLinhas,
            int intFolhaInicial,
            int intTipoImpressora,
            String strLinhaDeFiltragem) {
        return 0;
    }

    public int processarLinha(
            Connection con,
            int intValoresNules,
            int intTipoImpressora,
            int intMaxLinhas,
            int intPaginaInicial,
            int intImprimeDataHoje,
            int intLinhaInicial,
            String strDataInicial,
            String strDataFinal,
            String strLinhaDeFiltragemSQL) {
        return 0;
    }

    public int apurarPosMovimentoDebito(Connection con, String strDataInicial, String strDataFinal) {
        return 0;
    }

    public int apurarPosMovimentoCredito(Connection con, String strDataInicial, String strDataFinal) {
        return 0;
    }

    public int batimentoDosTotais(Connection con) {
        BigDecimal difInic = somarTesteBigDecimal(1, true);
        BigDecimal movDeb  = somarTesteBigDecimal(2, true);
        BigDecimal movCred = somarTesteBigDecimal(3, true);
        BigDecimal difFin  = somarTesteBigDecimal(4, true);
        if (difInic.compareTo(BigDecimal.ZERO) != 0
                || movDeb.compareTo(movCred) != 0
                || difFin.compareTo(BigDecimal.ZERO) != 0) {
            return 204;
        }
        return 0;
    }

    public int apurarSaldosContasSinteticas(Connection con) {
        String dataIni = obterDataInicial(con, "/");
        String dataFim = obterDataFinal(con, "/");
        if (dataIni.isEmpty() || dataFim.isEmpty()) {
            return 0;
        }
        return gerarPeriodoNovo(con, dataIni, dataFim);
    }

    public int saldarContasSinteticas(Connection con) {
        return apurarSaldosContasSinteticas(con);
    }

    public int apurarSaldos(Connection con) throws SQLException {
        return apurarSaldosContasSinteticas(con);
    }

    public String testarSomas(Connection con) {
        return testarSomas(con, 4, true);
    }

    /**
     * Executa o Teste de Somas sobre planodecontas usando BigDecimal:
     *  1 = Saldo Anterior (SUM(SALDINICDEB) - SUM(SALDINICCRED))
     *  2 = Movimento Débito (SUM(MOVDEB))
     *  3 = Movimento Crédito (SUM(MOVCRED))
     *  4 = Saldo Atual (SUM(SALDFINDEB) - SUM(SALDFINCRED))
     *
     * @param bolSoAnaliticas true para filtrar apenas contas Analíticas ('A'); false para somar todas as contas
     * @return valor formatado no padrão brasileiro (#,##0.00)
     */
    public String testarSomas(Connection con, int intSaldoOuMovimento, boolean bolSoAnaliticas) {
        return formatarMoedaBR(somarTesteBigDecimal(intSaldoOuMovimento, bolSoAnaliticas));
    }

    private BigDecimal somarTesteBigDecimal(int intSaldoOuMovimento, boolean bolSoAnaliticas) {
        String expressao = switch (intSaldoOuMovimento) {
            case 1 -> "COALESCE(SUM(SALDINICDEB), 0) - COALESCE(SUM(SALDINICCRED), 0)";
            case 2 -> "COALESCE(SUM(MOVDEB), 0)";
            case 3 -> "COALESCE(SUM(MOVCRED), 0)";
            case 4 -> "COALESCE(SUM(SALDFINDEB), 0) - COALESCE(SUM(SALDFINCRED), 0)";
            default -> null;
        };
        if (expressao == null) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
        String filtro = bolSoAnaliticas ? " WHERE UPPER(TRIM(TIPODECONTA)) = 'A'" : "";
        String sql = "SELECT " + expressao + " FROM planodecontas" + filtro;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
            }
            conn.setReadOnly(true);
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    BigDecimal bd = rs.getBigDecimal(1);
                    return bd == null
                            ? BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP)
                            : bd.setScale(2, RoundingMode.HALF_UP);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro em testarSomas: " + e.getMessage());
        }
        return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }

    private static String formatarMoedaBR(BigDecimal valor) {
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols(Locale.forLanguageTag("pt-BR"));
        simbolos.setDecimalSeparator(',');
        simbolos.setGroupingSeparator('.');
        DecimalFormat df = new DecimalFormat("#,##0.00", simbolos);
        BigDecimal bd = (valor == null ? BigDecimal.ZERO : valor).setScale(2, RoundingMode.HALF_UP);
        return df.format(bd);
    }

    // ==================== Exportação e Importação (PlanCont.txt / PlanContSaldos.txt) ====================

    public int exportarPlanoDeContas(Connection con) {
        UExportacao.ResultadoExportacao res = new UExportacao().exportarPlanoDeContasCasoNormal();
        return res.sucesso() ? 0 : res.codigoErro();
    }

    public int exportarPlanoDeContasComSaldos(Connection con) {
        UExportacao.ResultadoExportacao res = new UExportacao().exportarPlanoDeContasCasoEspecial();
        return res.sucesso() ? 0 : res.codigoErro();
    }

    public int importarPlanoDeContas(Connection con) {
        UImportacao.ResultadoImportacao res = new UImportacao().importarPlanoDeContas();
        return res.sucesso() ? 0 : res.codigoErro();
    }

    // ==================== Auxiliares ====================

    private int executarUpdateSimples(String sql) {
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 204;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro em atualização de planodecontas: " + e.getMessage());
            return 204;
        }
    }

    private static String parte(String[] arr, int idx) {
        return idx < arr.length ? limpar(arr[idx]) : "";
    }

    private static int parseIntSeguro(String s) {
        try {
            return limpar(s).isEmpty() ? 0 : Integer.parseInt(limpar(s));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static String limpar(String s) {
        return s == null ? "" : s.trim();
    }
}
