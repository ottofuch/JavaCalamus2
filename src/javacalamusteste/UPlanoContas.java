package javacalamusteste;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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

    public UPlanoContas() {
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

        boolean estruturaOk = true;
        if (cod.isEmpty()) {
            erros.add("Código de Classificação é obrigatório.");
            estruturaOk = false;
        } else if (cod.length() > 20) {
            erros.add("Código de Classificação deve ter no máximo 20 caracteres.");
            estruturaOk = false;
        } else if (cod.startsWith(".") || cod.endsWith(".") || cod.contains("..")) {
            erros.add("Código de Classificação não pode começar/terminar com '.' nem conter '..'.");
            estruturaOk = false;
        } else if (!cod.matches("[0-9.]+")) {
            erros.add("Código de Classificação deve conter apenas dígitos (0-9) e separador '.'.");
            estruturaOk = false;
        }

        if (estruturaOk) {
            String[] gruposMascara = mascara.split("\\.", -1);
            String[] gruposCod = cod.split("\\.", -1);

            if (gruposCod.length > gruposMascara.length) {
                erros.add("Código de Classificação possui mais níveis (" + gruposCod.length
                        + ") do que a máscara vigente (" + mascara + ").");
                estruturaOk = false;
            } else {
                // Valida primeiro grupo (raiz de 1 dígito: 1 a 9)
                if (!gruposCod[0].matches("[1-9]")) {
                    erros.add("O primeiro nível (Raiz) deve ser um único dígito de 1 a 9.");
                    estruturaOk = false;
                }
                // Valida tamanho de cada grupo contra a máscara
                for (int i = 0; i < gruposCod.length; i++) {
                    if (gruposCod[i].length() != gruposMascara[i].length()) {
                        erros.add("Grupo " + (i + 1) + " ('" + gruposCod[i] + "') não corresponde ao tamanho "
                                + "esperado pela máscara '" + mascara + "' (" + gruposMascara[i].length() + " dígito(s)).");
                        estruturaOk = false;
                    }
                }
            }

            // Valida coerência entre Tipo de Conta (R / S / A) e nível hierárquico na máscara
            if (estruturaOk && tipoValido) {
                if ("R".equals(tipo)) {
                    if (gruposCod.length != 1) {
                        erros.add("Conta Raiz (R) deve ter apenas 1 dígito (1 a 9), sem pontos.");
                        estruturaOk = false;
                    }
                } else if ("S".equals(tipo)) {
                    if (gruposCod.length < 2 || gruposCod.length >= gruposMascara.length) {
                        erros.add("Conta Sintética (S) deve ocupar nível intermediário da máscara '"
                                + mascara + "' (entre 2 e " + (gruposMascara.length - 1) + " grupos).");
                        estruturaOk = false;
                    }
                } else if ("A".equals(tipo)) {
                    if (gruposCod.length != gruposMascara.length) {
                        erros.add("Conta Analítica (A) deve preencher todos os " + gruposMascara.length
                                + " níveis da máscara '" + mascara + "' (ex.: último nível analítico).");
                        estruturaOk = false;
                    }
                }
            }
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

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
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
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao incluir conta no H2: " + e.getMessage());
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

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 204;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, tipo);
                ps.setString(2, cod);
                ps.setString(3, nome);
                ps.setInt(4, grau);
                ps.setInt(5, codigoReduzido);
                int afetados = ps.executeUpdate();
                return afetados > 0 ? 0 : 200;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao alterar conta no H2: " + e.getMessage());
            return 204;
        }
    }

    /**
     * Exclui uma conta pelo código reduzido após validação prévia de travas.
     */
    public int excluirConta(int codigoReduzido) {
        String sql = "DELETE FROM planodecontas WHERE codigoreduzido = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 204;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, codigoReduzido);
                int afetados = ps.executeUpdate();
                return afetados > 0 ? 0 : 200;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao excluir conta no H2: " + e.getMessage());
            return 204;
        }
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

    /**
     * Verifica consistência hierárquica do Plano de Contas (todas as contas S e A devem ter
     * toda a cadeia superior cadastrada e grau coerente com a classificação).
     */
    public String verificarConsistenciaPlanoContas(Connection con) {
        StringBuilder relatorio = new StringBuilder();
        String sql = """
                SELECT codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA, GRAU
                FROM planodecontas
                ORDER BY CODIGODECLASSIFICACAO
                """;
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return "Erro: não foi possível conectar ao banco H2.";
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                int inconsistencias = 0;
                while (rs.next()) {
                    int codRed = rs.getInt("codigoreduzido");
                    String tipo = PlanoContasDados.normalizarTipoConta(rs.getString("TIPODECONTA"));
                    String cod = limpar(rs.getString("CODIGODECLASSIFICACAO"));
                    int grauBanco = rs.getInt("GRAU");
                    int grauEsperado = determinarOGrauDaConta(cod);

                    if (grauBanco != grauEsperado) {
                        relatorio.append("Conta ").append(codRed).append(" (").append(cod)
                                .append("): grau divergente (banco=").append(grauBanco)
                                .append(", esperado=").append(grauEsperado).append(")\n");
                        inconsistencias++;
                    }
                    if ("S".equals(tipo) || "A".equals(tipo)) {
                        for (String pai : obterCadeiaSuperior(cod)) {
                            if (!verificarSeCodigoContabilExisteBoolean(pai)) {
                                relatorio.append("Conta ").append(codRed).append(" (").append(cod)
                                        .append("): conta superior ausente -> ").append(pai).append("\n");
                                inconsistencias++;
                            }
                        }
                    }
                }
                if (inconsistencias == 0) {
                    return "Plano de Contas consistente! Nenhuma irregularidade encontrada.";
                }
            }
        } catch (SQLException e) {
            return "Erro ao verificar consistência do Plano de Contas: " + e.getMessage();
        }
        return relatorio.toString();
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
        String campoValidado = switch (limpar(strCampoAserSomado).toUpperCase()) {
            case "SALDINICDEB"  -> "SALDINICDEB";
            case "SALDINICCRED" -> "SALDINICCRED";
            case "MOVDEB"       -> "MOVDEB";
            case "MOVCRED"      -> "MOVCRED";
            case "SALDFINDEB"   -> "SALDFINDEB";
            case "SALDFINCRED"  -> "SALDFINCRED";
            default -> "";
        };
        if (campoValidado.isEmpty()) {
            return 0.0;
        }
        String filtro = limpar(strGruposDeContas);
        String sql = "SELECT COALESCE(SUM(" + campoValidado + "), 0) FROM planodecontas "
                + "WHERE UPPER(TRIM(TIPODECONTA)) = 'A'"
                + (filtro.isEmpty() ? "" : " AND " + filtro);
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0.0;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getDouble(1) : 0.0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao somar saldo de contas analíticas: " + e.getMessage());
            return 0.0;
        }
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
        // Mantém assinatura para DungaGui (será detalhado na etapa de Ferramentas/Encerramento)
        return 0;
    }

    public int testarGerarPeriodo(Connection con) {
        UParamVar uv = new UParamVar();
        return gerarPeriodoNovo(con, uv.obterDataInicial(), uv.obterDataFinal());
    }

    public int gerarPeriodoNovo(Connection con, String strDataInicial, String strDataFinal) {
        int r = zerarTodosCamposDeValorDoPlanoDeContas(con);
        if (r != 0) return r;
        r = gravarDatasInicialeFinaldoPeriodo(con, strDataInicial, strDataFinal);
        if (r != 0) return r;
        r = apurarSaldoInicialDebito(con, strDataInicial, strDataFinal);
        if (r != 0) return r;
        r = apurarSaldoInicialCredito(con, strDataInicial, strDataFinal);
        if (r != 0) return r;
        r = apurarMovimentoDebito(con, strDataInicial, strDataFinal);
        if (r != 0) return r;
        return apurarMovimentoCredito(con, strDataInicial, strDataFinal);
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
        return 0;
    }

    public int apurarSaldosContasSinteticas(Connection con) {
        return 0;
    }

    public int saldarContasSinteticas(Connection con) {
        return 0;
    }

    public int apurarSaldos(Connection con) throws SQLException {
        return 0;
    }

    public String testarSomas(Connection con) {
        return "";
    }

    public String testarSomas(Connection con, int intSaldoOuMovimento, boolean bolSoAnaliticas) {
        return "";
    }

    // ==================== Exportação e Importação (PlanCont.txt) ====================

    public int exportarPlanoDeContas(Connection con) {
        return exportarArquivoPlanoDeContas("PlanCont.txt", false);
    }

    public int exportarPlanoDeContasComSaldos(Connection con) {
        return exportarArquivoPlanoDeContas("PlanContSaldos.txt", true);
    }

    private int exportarArquivoPlanoDeContas(String nomeArquivo, boolean incluirSaldos) {
        if (contarLinhasTabelaPlanoDeContas() < 1) {
            return 206;
        }
        String sql = """
                SELECT codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA,
                       SALDOINICIACAO, GRAU, DATAINIC, DATAFIN,
                       SALDINICDEB, SALDINICCRED, MOVDEB, MOVCRED, SALDFINDEB, SALDFINCRED
                FROM planodecontas
                ORDER BY codigoreduzido
                """;
        try (Connection conn = SelectApp.connect();
             BufferedWriter writer = new BufferedWriter(
                     new FileWriter(nomeArquivo, StandardCharsets.UTF_8))) {
            if (conn == null) {
                return 204;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    StringBuilder sb = new StringBuilder("\" ");
                    sb.append(rs.getInt("codigoreduzido")).append('^')
                      .append(PlanoContasDados.normalizarTipoConta(rs.getString("TIPODECONTA"))).append('^')
                      .append(limpar(rs.getString("CODIGODECLASSIFICACAO"))).append('^')
                      .append(limpar(rs.getString("NOMEDACONTA"))).append('^')
                      .append(rs.getInt("SALDOINICIACAO")).append('^')
                      .append(rs.getInt("GRAU"));
                    if (incluirSaldos) {
                        sb.append('^').append(limpar(rs.getString("DATAINIC")))
                          .append('^').append(limpar(rs.getString("DATAFIN")))
                          .append('^').append(rs.getBigDecimal("SALDINICDEB"))
                          .append('^').append(rs.getBigDecimal("SALDINICCRED"))
                          .append('^').append(rs.getBigDecimal("MOVDEB"))
                          .append('^').append(rs.getBigDecimal("MOVCRED"))
                          .append('^').append(rs.getBigDecimal("SALDFINDEB"))
                          .append('^').append(rs.getBigDecimal("SALDFINCRED"));
                    }
                    sb.append("\"\n");
                    writer.write(sb.toString());
                }
            }
            return 0;
        } catch (IOException | SQLException e) {
            System.err.println("Erro ao exportar " + nomeArquivo + ": " + e.getMessage());
            return 204;
        }
    }

    public int importarPlanoDeContas(Connection con) {
        String sql = """
                INSERT INTO planodecontas (
                    codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA,
                    SALDOINICIACAO, GRAU, DATAINIC, DATAFIN,
                    SALDINICDEB, SALDINICCRED, MOVDEB, MOVCRED, SALDFINDEB, SALDFINCRED
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, 0.00, 0.00, 0.00, 0.00, 0.00, 0.00)
                """;
        UParamVar uv = new UParamVar();
        String dataInicPadrao = uv.obterDataInicial();
        String dataFinPadrao = uv.obterDataFinal();

        try (BufferedReader reader = new BufferedReader(
                     new FileReader("PlanCont.txt", StandardCharsets.UTF_8));
             Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 204;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                String linha;
                while ((linha = reader.readLine()) != null) {
                    String limpa = linha.replace("\"", "").trim();
                    if (limpa.isEmpty()) {
                        continue;
                    }
                    String[] p = limpa.split("\\^", -1);
                    int codRed = parseIntSeguro(parte(p, 0));
                    String tipo = PlanoContasDados.normalizarTipoConta(parte(p, 1));
                    String codClassif = parte(p, 2);
                    String nome = parte(p, 3);
                    int saldoInic = parseIntSeguro(parte(p, 4));
                    int grau = determinarOGrauDaConta(codClassif);
                    String dInic = p.length > 6 ? ValidadorData.paraAAAAMMDD(parte(p, 6)) : dataInicPadrao;
                    String dFin = p.length > 7 ? ValidadorData.paraAAAAMMDD(parte(p, 7)) : dataFinPadrao;

                    ps.setInt(1, codRed);
                    ps.setString(2, tipo);
                    ps.setString(3, codClassif);
                    ps.setString(4, nome);
                    ps.setInt(5, saldoInic);
                    ps.setInt(6, grau);
                    ps.setString(7, dInic == null ? dataInicPadrao : dInic);
                    ps.setString(8, dFin == null ? dataFinPadrao : dFin);
                    ps.executeUpdate();
                }
            }
            return 0;
        } catch (IOException | SQLException e) {
            System.err.println("Erro ao importar PlanCont.txt: " + e.getMessage());
            return 204;
        }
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
