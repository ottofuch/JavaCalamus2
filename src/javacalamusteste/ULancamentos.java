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
import java.util.Set;

/**
 * Regras de negócio, validações contábeis e persistência da tabela lancamentos
 * no banco H2 (Calamus), em Java 17 LTS.
 *
 * Todas as consultas e gravações utilizam SelectApp.connect(), PreparedStatement,
 * try-with-resources, datas VARCHAR(8) AAAAMMDD via ValidadorData e valores BigDecimal(15,2).
 */
public class ULancamentos {

    private static final BigDecimal VALOR_MAXIMO = new BigDecimal("9999999999999.99");
    private static final Set<String> COLUNAS_PERMITIDAS = Set.of(
            "CLAVE", "DATALANCAM", "DEBITOREDUZIDO", "DEBITOLONGO",
            "CREDITOREDUZIDO", "CREDITOLONGO", "VALORDEBITO", "VALORCREDITO",
            "CODIGOHISTORICO", "COMPLEMENTO", "NAOPRIMEIRAFORMULA",
            "NOMECONTADEBITO", "NOMECONTACREDITO", "TEXTOCODIGOHISTORIO", "VALORPARTIDA"
    );

    public ULancamentos() {
    }

    public ULancamentos(Connection con) {
    }

    // ==================== Regras de Negócio e Validações (Etapa 6) ====================

    /**
     * Retorna a maior clave considerando simultaneamente as tabelas lancamentos e Lancamaux
     * (ou 0 se ambas estiverem vazias).
     */
    public long obterClaveMaximaEntreTabelas() {
        long maxLanc = obterClaveMaximaDaTabela("lancamentos");
        long maxAux  = obterClaveMaximaDaTabela("Lancamaux");
        return Math.max(maxLanc, maxAux);
    }

    /**
     * Calcula a próxima clave livre ao acionar Incluir:
     * MAX(clave) + 1 considerando o maior valor entre lancamentos e Lancamaux (ou 1 se ambas vazias).
     */
    public long calcularProximaClave() {
        return obterClaveMaximaEntreTabelas() + 1L;
    }

    private long obterClaveMaximaDaTabela(String tabela) {
        String tabelaSegura = "Lancamaux".equalsIgnoreCase(tabela) ? "Lancamaux" : "lancamentos";
        String sql = "SELECT COALESCE(MAX(clave), 0) FROM " + tabelaSegura;
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0L;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0L;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao obter clave máxima de " + tabelaSegura + ": " + e.getMessage());
            return 0L;
        }
    }

    /**
     * Converte o valor textual digitado em valorpartida (sem separador de milhares,
     * aceitando vírgula ou ponto decimal com até 2 casas decimais) para BigDecimal > 0
     * com escala fixa de 2 casas decimais.
     *
     * @throws IllegalArgumentException se o formato for inválido, contiver separador de milhares ou <= 0
     */
    public static BigDecimal parseValorPartida(String textoValor) {
        String bruto = limpar(textoValor);
        if (bruto.isEmpty()) {
            throw new IllegalArgumentException("O Valor é obrigatório e não pode ficar em branco.");
        }
        if (bruto.contains(",") && bruto.contains(".")) {
            throw new IllegalArgumentException(
                    "Não utilize separador de milhares no Valor (ex.: informe 1500,50 ou 1500.50).");
        }
        if (!bruto.matches("\\d+([.,]\\d{1,2})?")) {
            throw new IllegalArgumentException(
                    "Valor inválido ('" + bruto + "'). Informe apenas números sem separador de milhares, "
                    + "com vírgula ou ponto decimal e até 2 casas decimais (ex.: 1250,50).");
        }

        String normalizado = bruto.replace(',', '.');
        BigDecimal valor = new BigDecimal(normalizado).setScale(2, RoundingMode.HALF_UP);
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O Valor do lançamento deve ser maior que zero.");
        }
        if (valor.compareTo(VALOR_MAXIMO) > 0) {
            throw new IllegalArgumentException("O Valor informado excede o limite suportado (DECIMAL(15,2)).");
        }
        return valor;
    }

    /**
     * Formata BigDecimal no padrão textual brasileiro sem separador de milhares (ex.: "1500,50").
     */
    public static String formatarValorPartida(BigDecimal valor) {
        BigDecimal bd = (valor == null ? BigDecimal.ZERO : valor).setScale(2, RoundingMode.HALF_UP);
        return bd.toPlainString().replace('.', ',');
    }

    /**
     * Busca uma conta completa em planodecontas pelo código reduzido.
     */
    public PlanoContasDados buscarContaPorCodigoReduzido(int codigoReduzido) {
        if (codigoReduzido <= 0) {
            return null;
        }
        String sql = """
                SELECT codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA,
                       SALDOINICIACAO, GRAU, DATAINIC, DATAFIN,
                       SALDINICDEB, SALDINICCRED, MOVDEB, MOVCRED, SALDFINDEB, SALDFINCRED
                FROM planodecontas
                WHERE codigoreduzido = ?
                """;
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return null;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, codigoReduzido);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return mapearConta(rs);
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar conta por código reduzido: " + e.getMessage());
        }
        return null;
    }

    /**
     * Busca uma conta completa em planodecontas pelo código de classificação (código longo).
     */
    public PlanoContasDados buscarContaPorCodigoClassificacao(String codigoClassificacao) {
        String cod = limpar(codigoClassificacao);
        if (cod.isEmpty() || "*".equals(cod) || "0".equals(cod)) {
            return null;
        }
        String sql = """
                SELECT codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA,
                       SALDOINICIACAO, GRAU, DATAINIC, DATAFIN,
                       SALDINICDEB, SALDINICCRED, MOVDEB, MOVCRED, SALDFINDEB, SALDFINCRED
                FROM planodecontas
                WHERE TRIM(CODIGODECLASSIFICACAO) = ?
                """;
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return null;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, cod);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return mapearConta(rs);
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar conta por classificação: " + e.getMessage());
        }
        return null;
    }

    private static PlanoContasDados mapearConta(ResultSet rs) throws SQLException {
        return new PlanoContasDados(
                rs.getLong("codigoreduzido"),
                limpar(rs.getString("TIPODECONTA")),
                limpar(rs.getString("CODIGODECLASSIFICACAO")),
                limpar(rs.getString("NOMEDACONTA")),
                rs.getDouble("SALDOINICIACAO"),
                rs.getLong("GRAU"),
                limpar(rs.getString("DATAINIC")),
                limpar(rs.getString("DATAFIN")),
                rs.getDouble("SALDINICDEB"),
                rs.getDouble("SALDINICCRED"),
                rs.getDouble("MOVDEB"),
                rs.getDouble("MOVCRED"),
                rs.getDouble("SALDFINDEB"),
                rs.getDouble("SALDFINCRED")
        );
    }

    /**
     * Valida integralmente um lançamento (simples ou gatilho de múltiplo) antes da gravação
     * ou transferência para o módulo de Lançamentos Múltiplos.
     *
     * @return lista de erros encontrados (vazia se válido)
     */
    public List<String> validarLancamento(
            LancamentosDados dados,
            boolean inclusao,
            String periodoInicio,
            String periodoFim) {

        List<String> erros = new ArrayList<>();
        if (dados == null) {
            erros.add("Dados do lançamento não informados.");
            return erros;
        }

        // 1. Clave
        if (dados.getClave() <= 0) {
            erros.add("Clave deve ser um número inteiro maior que zero.");
        } else if (inclusao && verificarSeClaveExiste(dados.getClave())) {
            erros.add("A Clave " + dados.getClave() + " já está cadastrada em 'lancamentos'.");
        }

        // 2. Data + período contábil
        String erroData = ValidadorData.obterMensagemErroData(dados.getDatalancam(), "Data do Lançamento");
        if (erroData != null) {
            erros.add(erroData);
        } else {
            String dataAAAAMMDD = ValidadorData.paraAAAAMMDD(dados.getDatalancam());
            String ini = limpar(periodoInicio);
            String fim = limpar(periodoFim);
            if (ini.isEmpty() || fim.isEmpty()) {
                UParamVar paramVar = new UParamVar();
                ini = paramVar.obterDataInicial();
                fim = paramVar.obterDataFinal();
            }
            if (!ValidadorData.isDataDentroDoPeriodo(dataAAAAMMDD, ini, fim)) {
                erros.add("A Data do Lançamento (" + ValidadorData.formatarParaExibicao(dataAAAAMMDD)
                        + ") está fora do Período Contábil vigente ("
                        + ValidadorData.formatarParaExibicao(ini) + " a "
                        + ValidadorData.formatarParaExibicao(fim) + ").");
            }
        }

        // 3. Contas Débito e Crédito (existência e exigência de conta Analítica 'A')
        int deb = dados.getDebitoreduzido();
        int cred = dados.getCreditoreduzido();

        if (deb < 0) {
            erros.add("Código Reduzido de Débito não pode ser negativo.");
        }
        if (cred < 0) {
            erros.add("Código Reduzido de Crédito não pode ser negativo.");
        }
        if (deb == 0 && cred == 0) {
            erros.add("Informe ao menos uma conta (Débito ou Crédito). Ambas não podem ser zero.");
        }
        if (deb > 0 && cred > 0 && deb == cred) {
            erros.add("Em lançamento simples, a conta de Débito e a conta de Crédito não podem ser iguais.");
        }

        if (deb > 0) {
            PlanoContasDados contaDeb = buscarContaPorCodigoReduzido(deb);
            if (contaDeb == null) {
                erros.add("Conta de Débito (código reduzido " + deb + ") não encontrada no Plano de Contas.");
            } else if (!"A".equalsIgnoreCase(contaDeb.getTIPODECONTA())) {
                erros.add("A conta de Débito " + deb + " (" + contaDeb.getNOMEDACONTA()
                        + ") é do tipo '" + contaDeb.getTIPODECONTA()
                        + "'. Somente contas Analíticas ('A') podem receber lançamentos.");
            }
        }

        if (cred > 0) {
            PlanoContasDados contaCred = buscarContaPorCodigoReduzido(cred);
            if (contaCred == null) {
                erros.add("Conta de Crédito (código reduzido " + cred + ") não encontrada no Plano de Contas.");
            } else if (!"A".equalsIgnoreCase(contaCred.getTIPODECONTA())) {
                erros.add("A conta de Crédito " + cred + " (" + contaCred.getNOMEDACONTA()
                        + ") é do tipo '" + contaCred.getTIPODECONTA()
                        + "'. Somente contas Analíticas ('A') podem receber lançamentos.");
            }
        }

        // 4. Valor da partida
        try {
            parseValorPartida(dados.getValorpartida());
        } catch (IllegalArgumentException ex) {
            erros.add(ex.getMessage());
        }

        // 5. Histórico e Complemento
        int codHist = dados.getCodigohistorico();
        if (codHist < 0) {
            erros.add("Código do Histórico não pode ser negativo.");
        } else if (codHist > 0) {
            UHistoricos uHist = new UHistoricos();
            if (uHist.verificarSeCodHistExiste(codHist) != 0) {
                erros.add("Código do Histórico " + codHist + " não encontrado na tabela de Históricos.");
            }
        }

        String compl = limpar(dados.getComplemento());
        if (compl.length() > 70) {
            erros.add("Complemento deve ter no máximo 70 caracteres (atual: " + compl.length() + ").");
        }

        // 6. Proteção contra conversão indevida de lançamento múltiplo em simples na alteração
        if (!inclusao && deb > 0 && cred > 0 && dados.getNaoprimeiraformula() > 0) {
            erros.add("Não é permitido transformar um Lançamento Múltiplo em Lançamento Simples.");
        }

        return erros;
    }

    // ==================== CRUD Principal no H2 ====================

    /**
     * Grava um novo lançamento na tabela lancamentos do H2 via PreparedStatement.
     *
     * @return 0 em sucesso, ou código de erro (>0)
     */
    public int incluirLancamento(LancamentosDados dados) {
        if (dados == null) {
            return 304;
        }
        String dataBanco = ValidadorData.paraAAAAMMDD(dados.getDatalancam());
        if (dataBanco == null) {
            return 306;
        }

        String sql = """
                INSERT INTO lancamentos (
                    clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                    valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                    nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, dados.getClave());
                ps.setString(2, dataBanco);
                ps.setInt(3, dados.getDebitoreduzido());
                ps.setString(4, truncar(dados.getDebitolongo(), 20));
                ps.setInt(5, dados.getCreditoreduzido());
                ps.setString(6, truncar(dados.getCreditolongo(), 20));
                ps.setBigDecimal(7, dados.getValordebito());
                ps.setBigDecimal(8, dados.getValorcredito());
                ps.setInt(9, dados.getCodigohistorico());
                ps.setString(10, truncar(dados.getComplemento(), 70));
                ps.setLong(11, dados.getNaoprimeiraformula());
                ps.setString(12, truncar(dados.getNomecontadebito(), 40));
                ps.setString(13, truncar(dados.getNomecontacredito(), 40));
                ps.setString(14, truncar(dados.getTextocodigohistorio(), 60));
                ps.setString(15, truncar(dados.getValorpartida(), 20));
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao incluir lançamento no H2: " + e.getMessage());
            return 304;
        }
    }

    /**
     * Atualiza um lançamento existente em lancamentos mantendo a clave imutável.
     *
     * @return 0 em sucesso, 300 se não encontrado, 304/306 em erro
     */
    public int alterarLancamento(LancamentosDados dados) {
        if (dados == null || dados.getClave() <= 0) {
            return 304;
        }
        String dataBanco = ValidadorData.paraAAAAMMDD(dados.getDatalancam());
        if (dataBanco == null) {
            return 306;
        }

        String sql = """
                UPDATE lancamentos SET
                    datalancam = ?, debitoreduzido = ?, debitolongo = ?,
                    creditoreduzido = ?, creditolongo = ?,
                    valordebito = ?, valorcredito = ?,
                    codigohistorico = ?, complemento = ?, naoprimeiraformula = ?,
                    nomecontadebito = ?, nomecontacredito = ?,
                    textocodigohistorio = ?, valorpartida = ?
                WHERE clave = ?
                """;
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, dataBanco);
                ps.setInt(2, dados.getDebitoreduzido());
                ps.setString(3, truncar(dados.getDebitolongo(), 20));
                ps.setInt(4, dados.getCreditoreduzido());
                ps.setString(5, truncar(dados.getCreditolongo(), 20));
                ps.setBigDecimal(6, dados.getValordebito());
                ps.setBigDecimal(7, dados.getValorcredito());
                ps.setInt(8, dados.getCodigohistorico());
                ps.setString(9, truncar(dados.getComplemento(), 70));
                ps.setLong(10, dados.getNaoprimeiraformula());
                ps.setString(11, truncar(dados.getNomecontadebito(), 40));
                ps.setString(12, truncar(dados.getNomecontacredito(), 40));
                ps.setString(13, truncar(dados.getTextocodigohistorio(), 60));
                ps.setString(14, truncar(dados.getValorpartida(), 20));
                ps.setLong(15, dados.getClave());
                int afetados = ps.executeUpdate();
                return afetados > 0 ? 0 : 300;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao alterar lançamento no H2: " + e.getMessage());
            return 304;
        }
    }

    /**
     * Exclui um lançamento simples pela clave.
     */
    public int excluirLancamento(long clave) {
        if (clave <= 0) {
            return 300;
        }
        String sql = "DELETE FROM lancamentos WHERE clave = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, clave);
                int afetados = ps.executeUpdate();
                return afetados > 0 ? 0 : 300;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao excluir lançamento no H2: " + e.getMessage());
            return 304;
        }
    }

    /**
     * Busca um lançamento completo pela clave no banco H2.
     */
    public LancamentosDados buscarPorClave(long clave) {
        if (clave <= 0) {
            return null;
        }
        String sql = """
                SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                       valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                       nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                FROM lancamentos
                WHERE clave = ?
                """;
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return null;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, clave);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return mapearLancamento(rs);
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar lançamento por clave: " + e.getMessage());
        }
        return null;
    }

    private static LancamentosDados mapearLancamento(ResultSet rs) throws SQLException {
        return new LancamentosDados(
                rs.getLong("clave"),
                limpar(rs.getString("datalancam")),
                rs.getInt("debitoreduzido"),
                limpar(rs.getString("debitolongo")),
                rs.getInt("creditoreduzido"),
                limpar(rs.getString("creditolongo")),
                rs.getBigDecimal("valordebito"),
                rs.getBigDecimal("valorcredito"),
                rs.getInt("codigohistorico"),
                limpar(rs.getString("complemento")),
                rs.getLong("naoprimeiraformula"),
                limpar(rs.getString("nomecontadebito")),
                limpar(rs.getString("nomecontacredito")),
                limpar(rs.getString("textocodigohistorio")),
                limpar(rs.getString("valorpartida"))
        );
    }

    // ==================== Consultas e Métodos de Compatibilidade ====================

    public long contarLinhasTabelaLancamentos() {
        return contarLinhasTabelaLancamentos((Connection) null);
    }

    public long contarLinhasTabelaLancamentos(Connection con) {
        String sql = "SELECT COUNT(clave) FROM lancamentos";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0L;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0L;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao contar registros em lancamentos: " + e.getMessage());
            return 0L;
        }
    }

    public long contarLinhasTabelaLancamentos(String strConsultaSQL) {
        return contarLinhasTabelaLancamentos(null, strConsultaSQL);
    }

    public long contarLinhasTabelaLancamentos(Connection con, String strConsultaSQL) {
        if (strConsultaSQL == null || strConsultaSQL.isBlank()) {
            return contarLinhasTabelaLancamentos();
        }
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0L;
            }
            try (PreparedStatement ps = conn.prepareStatement(strConsultaSQL);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0L;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao contar lançamentos com filtro: " + e.getMessage());
            return 0L;
        }
    }

    public double somarColunaTabelaLancamentos(String strConsultaSQL) {
        return somarColunaTabelaLancamentos(null, strConsultaSQL);
    }

    public double somarColunaTabelaLancamentos(Connection con, String strConsultaSQL) {
        if (strConsultaSQL == null || strConsultaSQL.isBlank()) {
            return 0.0;
        }
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0.0;
            }
            try (PreparedStatement ps = conn.prepareStatement(strConsultaSQL);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    BigDecimal soma = rs.getBigDecimal(1);
                    return soma == null ? 0.0 : soma.doubleValue();
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao somar coluna em lancamentos: " + e.getMessage());
        }
        return 0.0;
    }

    public long obterClaveMaximaDaTabelaLancamentos() {
        return obterClaveMaximaDaTabela("lancamentos");
    }

    public long obterClaveMaximaDaTabelaLancamentos(Connection con) {
        return obterClaveMaximaDaTabela("lancamentos");
    }

    public long obterClaveMinimaDaTabelaLancamentos() {
        return obterClaveMinimaDaTabelaLancamentos(null);
    }

    public long obterClaveMinimaDaTabelaLancamentos(Connection con) {
        String sql = "SELECT COALESCE(MIN(clave), 0) FROM lancamentos";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0L;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0L;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao obter clave mínima de lancamentos: " + e.getMessage());
            return 0L;
        }
    }

    public boolean verificarSeClaveExiste(long clave) {
        if (clave <= 0) {
            return false;
        }
        String sql = "SELECT COUNT(*) FROM lancamentos WHERE clave = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, clave);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() && rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao verificar existência de clave: " + e.getMessage());
            return false;
        }
    }

    public boolean verificarSeClaveExiste(Connection con, String strClave) {
        long clave = parseLongSeguro(strClave);
        return verificarSeClaveExiste(clave);
    }

    public boolean verificarSeTemLancamentoComDadaConta(String strCodigoContabil) {
        String cod = limpar(strCodigoContabil);
        if (cod.isEmpty()) {
            return false;
        }
        String sql = "SELECT COUNT(*) FROM lancamentos WHERE TRIM(debitolongo) = ? OR TRIM(creditolongo) = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, cod);
                ps.setString(2, cod);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() && rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao verificar uso da conta em lancamentos: " + e.getMessage());
            return false;
        }
    }

    // ==================== Assinaturas Legadas de CRUD e Utilitários ====================

    public int incluirRegistroLancamentos(
            Connection con,
            String strClave,
            String strDataLancam,
            String strDebitoReduzido,
            String strDebitoLongo,
            String strCreditoReduzido,
            String strCreditoLongo,
            String strValorDebito,
            String strValorCredito,
            String strCodigoHistorico,
            String strComplemento,
            String strNaoPrimeira,
            String strNomeContaDebito,
            String strNomeContaCredito,
            String strTextoCodHistorico,
            String strValorPartida,
            String strInicioDoPeriodoContabil,
            String strFimDoPeriodoContabil) {

        LancamentosDados dados = montarDadosDeStrings(
                strClave, strDataLancam, strDebitoReduzido, strDebitoLongo,
                strCreditoReduzido, strCreditoLongo, strValorDebito, strValorCredito,
                strCodigoHistorico, strComplemento, strNaoPrimeira,
                strNomeContaDebito, strNomeContaCredito, strTextoCodHistorico, strValorPartida);

        List<String> erros = validarLancamento(dados, true, strInicioDoPeriodoContabil, strFimDoPeriodoContabil);
        if (!erros.isEmpty()) {
            System.err.println("Validação falhou ao incluir lançamento: " + String.join(" | ", erros));
            return 304;
        }
        return incluirLancamento(dados);
    }

    public int alterarUmRegistroEmLancamentos(
            Connection con,
            String strClave,
            String strDataLancam,
            String strDebitoReduzido,
            String strDebitoLongo,
            String strCreditoReduzido,
            String strCreditoLongo,
            String strValorDebito,
            String strValorCredito,
            String strCodigoHistorico,
            String strComplemento,
            String strNaoPrimeira,
            String strNomeContaDebito,
            String strNomeContaCredito,
            String strTextoCodHistorico,
            String strValorPartida,
            String strInicioDoPeriodoContabil,
            String strFimDoPeriodoContabil) {

        LancamentosDados dados = montarDadosDeStrings(
                strClave, strDataLancam, strDebitoReduzido, strDebitoLongo,
                strCreditoReduzido, strCreditoLongo, strValorDebito, strValorCredito,
                strCodigoHistorico, strComplemento, strNaoPrimeira,
                strNomeContaDebito, strNomeContaCredito, strTextoCodHistorico, strValorPartida);

        List<String> erros = validarLancamento(dados, false, strInicioDoPeriodoContabil, strFimDoPeriodoContabil);
        if (!erros.isEmpty()) {
            System.err.println("Validação falhou ao alterar lançamento: " + String.join(" | ", erros));
            return 304;
        }
        return alterarLancamento(dados);
    }

    public int excluirUmRegistroDaTabelaLancamentos(Connection con, String strClave) {
        return excluirLancamento(parseLongSeguro(strClave));
    }

    public int excluirVariosRegistrosDaTabelaLancamentosSQL(Connection con, String strSQLConsulta) {
        if (strSQLConsulta == null || strSQLConsulta.isBlank()) {
            return 304;
        }
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(strSQLConsulta)) {
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao excluir registros de lancamentos via SQL: " + e.getMessage());
            return 304;
        }
    }

    public int excluirUmLancamentoMultiploDeLancamentos(Connection con, String strNPF) {
        long npf = parseLongSeguro(strNPF);
        if (npf <= 0) {
            return 300;
        }
        String sql = "DELETE FROM lancamentos WHERE naoprimeiraformula = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, npf);
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao excluir lançamento múltiplo (NPF=" + npf + "): " + e.getMessage());
            return 304;
        }
    }

    public int excluirUmLancamentoMultiploDeLancamentos(
            Connection con, long lngCodigoInicial, long lngCodigoFinal) {
        String sql = "DELETE FROM lancamentos WHERE clave >= ? AND clave <= ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, lngCodigoInicial);
                ps.setLong(2, lngCodigoFinal);
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao excluir faixa de claves em lancamentos: " + e.getMessage());
            return 304;
        }
    }

    public int alterarUmCampoDeUmRegistro(
            Connection con,
            String strClave,
            String strCampo,
            String strNovoConteudo,
            boolean bolComAspasSimples) {

        String coluna = validarColuna(strCampo);
        long clave = parseLongSeguro(strClave);
        if (coluna == null || clave <= 0) {
            return 304;
        }
        String valor = normalizarValorColuna(coluna, strNovoConteudo);
        if (valor == null) {
            return 306;
        }

        String sql = "UPDATE lancamentos SET " + coluna + " = ? WHERE clave = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                definirParametroColuna(ps, 1, coluna, valor);
                ps.setLong(2, clave);
                return ps.executeUpdate() > 0 ? 0 : 300;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao alterar campo " + coluna + " da clave " + clave + ": " + e.getMessage());
            return 304;
        }
    }

    public int alterarUmCampoDeTodosRegistros(
            Connection con,
            String strCampoWhere,
            String strConteudoCampoWhere,
            String strCampoQueSeraAlterado,
            String strNovoConteudo,
            boolean bolComAspasSimplesConteudoWhere,
            boolean bolComAspasSimplesNovoConteudo) {

        String colWhere = validarColuna(strCampoWhere);
        String colSet   = validarColuna(strCampoQueSeraAlterado);
        if (colWhere == null || colSet == null) {
            return 304;
        }

        String novoValor = normalizarValorColuna(colSet, strNovoConteudo);
        String whereValor = normalizarValorColuna(colWhere, strConteudoCampoWhere);
        if (novoValor == null || whereValor == null) {
            return 306;
        }

        String sql = "UPDATE lancamentos SET " + colSet + " = ? WHERE " + colWhere + " = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                definirParametroColuna(ps, 1, colSet, novoValor);
                definirParametroColuna(ps, 2, colWhere, whereValor);
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao alterar campo em lote em lancamentos: " + e.getMessage());
            return 304;
        }
    }

    public int esvaziarTodaTabelaDeLancamentos(Connection con) {
        String sql = "DELETE FROM lancamentos";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao esvaziar tabela lancamentos: " + e.getMessage());
            return 304;
        }
    }

    // ==================== Exportação / Importação / Conferências ====================

    public int exportarTodaTabelaDeLancamentos(Connection con) {
        String sql = LancamentosTableData.SQL_PADRAO;
        return exportarConsultaParaArquivo(sql, null, null, null);
    }

    public int exportarLancamentosDeUmPeriodo(
            Connection con, String strDataInicial, String strDataFinal) {
        String ini = ValidadorData.paraAAAAMMDD(strDataInicial);
        String fim = ValidadorData.paraAAAAMMDD(strDataFinal);
        if (ini == null || fim == null || !ValidadorData.isPeriodoValido(ini, fim)) {
            return 306;
        }
        String sql = """
                SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                       valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                       nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                FROM lancamentos
                WHERE datalancam >= ? AND datalancam <= ?
                ORDER BY clave
                """;
        return exportarConsultaParaArquivo(sql, ini, fim, null);
    }

    public int exportarLancamentoMultiplo(Connection con, String strCodigoNPF) {
        long npf = parseLongSeguro(strCodigoNPF);
        if (npf <= 0) {
            return 300;
        }
        String sql = """
                SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                       valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                       nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                FROM lancamentos
                WHERE naoprimeiraformula = ?
                ORDER BY clave
                """;
        return exportarConsultaParaArquivo(sql, null, null, npf);
    }

    private int exportarConsultaParaArquivo(
            String sql, String dataIni, String dataFim, Long npf) {
        try (Connection conn = SelectApp.connect();
             BufferedWriter writer = new BufferedWriter(
                     new FileWriter("Lancamen.txt", StandardCharsets.UTF_8))) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                if (dataIni != null && dataFim != null) {
                    ps.setString(1, dataIni);
                    ps.setString(2, dataFim);
                } else if (npf != null) {
                    ps.setLong(1, npf);
                }
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        String dataExib = ValidadorData.formatarParaExibicao(rs.getString("datalancam"));
                        String vDeb = formatarValorPartida(rs.getBigDecimal("valordebito"));
                        String vCred = formatarValorPartida(rs.getBigDecimal("valorcredito"));
                        writer.write(rs.getLong("clave") + "^"
                                + dataExib + "^"
                                + rs.getInt("debitoreduzido") + "^"
                                + limpar(rs.getString("debitolongo")) + "^"
                                + rs.getInt("creditoreduzido") + "^"
                                + limpar(rs.getString("creditolongo")) + "^"
                                + vDeb + "^"
                                + vCred + "^"
                                + rs.getInt("codigohistorico") + "^"
                                + limpar(rs.getString("complemento")) + "^"
                                + rs.getLong("naoprimeiraformula") + "^"
                                + limpar(rs.getString("nomecontadebito")) + "^"
                                + limpar(rs.getString("nomecontacredito")) + "^"
                                + limpar(rs.getString("textocodigohistorio")) + "^"
                                + limpar(rs.getString("valorpartida")) + "\n");
                    }
                }
            }
            return 0;
        } catch (IOException | SQLException e) {
            System.err.println("Erro ao exportar Lancamen.txt: " + e.getMessage());
            return 304;
        }
    }

    public int importarLancamentos() {
        return importarLancamentos(null);
    }

    public int importarLancamentos(Connection con) {
        String sql = """
                INSERT INTO Lancamaux (
                    clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                    valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                    nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (BufferedReader reader = new BufferedReader(
                     new FileReader("Lancamen.txt", StandardCharsets.UTF_8));
             Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                String linha;
                while ((linha = reader.readLine()) != null) {
                    String limpa = linha.replace("\"", "").trim();
                    if (limpa.isEmpty()) {
                        continue;
                    }
                    String[] p = limpa.split("\\^", -1);
                    if (p.length < 15) {
                        continue;
                    }
                    String dataBanco = ValidadorData.paraAAAAMMDD(p[1]);
                    if (dataBanco == null) {
                        continue;
                    }
                    ps.setLong(1, parseLongSeguro(p[0]));
                    ps.setString(2, dataBanco);
                    ps.setInt(3, parseIntSeguro(p[2]));
                    ps.setString(4, truncar(limpar(p[3]), 20));
                    ps.setInt(5, parseIntSeguro(p[4]));
                    ps.setString(6, truncar(limpar(p[5]), 20));
                    ps.setBigDecimal(7, parseBigDecimalSeguro(p[6]));
                    ps.setBigDecimal(8, parseBigDecimalSeguro(p[7]));
                    ps.setInt(9, parseIntSeguro(p[8]));
                    ps.setString(10, truncar(limpar(p[9]), 70));
                    ps.setLong(11, parseLongSeguro(p[10]));
                    ps.setString(12, truncar(limpar(p[11]), 40));
                    ps.setString(13, truncar(limpar(p[12]), 40));
                    ps.setString(14, truncar(limpar(p[13]), 60));
                    ps.setString(15, truncar(limpar(p[14]), 20));
                    ps.executeUpdate();
                }
            }
            return 0;
        } catch (IOException | SQLException e) {
            System.err.println("Erro ao importar Lancamen.txt: " + e.getMessage());
            return 304;
        }
    }

    public int importarTodaTabelaLancamAuxParaTabelaLancamentos(long lngNovaClave) {
        return importarTodaTabelaLancamAuxParaTabelaLancamentos(null, lngNovaClave);
    }

    public int importarTodaTabelaLancamAuxParaTabelaLancamentos(Connection con, long lngNovaClave) {
        String sqlSelect = """
                SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                       valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                       nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                FROM Lancamaux ORDER BY clave
                """;
        String sqlInsert = """
                INSERT INTO lancamentos (
                    clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                    valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                    nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            long proximaClave = lngNovaClave > 0 ? lngNovaClave : calcularProximaClave();
            try (PreparedStatement psSel = conn.prepareStatement(sqlSelect);
                 ResultSet rs = psSel.executeQuery();
                 PreparedStatement psIns = conn.prepareStatement(sqlInsert)) {
                while (rs.next()) {
                    String dataBanco = ValidadorData.paraAAAAMMDD(rs.getString("datalancam"));
                    if (dataBanco == null) {
                        dataBanco = limpar(rs.getString("datalancam"));
                    }
                    psIns.setLong(1, proximaClave++);
                    psIns.setString(2, dataBanco);
                    psIns.setInt(3, rs.getInt("debitoreduzido"));
                    psIns.setString(4, truncar(limpar(rs.getString("debitolongo")), 20));
                    psIns.setInt(5, rs.getInt("creditoreduzido"));
                    psIns.setString(6, truncar(limpar(rs.getString("creditolongo")), 20));
                    psIns.setBigDecimal(7, rs.getBigDecimal("valordebito"));
                    psIns.setBigDecimal(8, rs.getBigDecimal("valorcredito"));
                    psIns.setInt(9, rs.getInt("codigohistorico"));
                    psIns.setString(10, truncar(limpar(rs.getString("complemento")), 70));
                    psIns.setLong(11, rs.getLong("naoprimeiraformula"));
                    psIns.setString(12, truncar(limpar(rs.getString("nomecontadebito")), 40));
                    psIns.setString(13, truncar(limpar(rs.getString("nomecontacredito")), 40));
                    psIns.setString(14, truncar(limpar(rs.getString("textocodigohistorio")), 60));
                    psIns.setString(15, truncar(limpar(rs.getString("valorpartida")), 20));
                    psIns.executeUpdate();
                }
            }
            return 0;
        } catch (SQLException e) {
            System.err.println("Erro ao importar Lancamaux para lancamentos: " + e.getMessage());
            return 304;
        }
    }

    public String batimentoValorPartidaContraDebOuCred(Connection con) {
        String sql = "SELECT clave, valordebito, valorcredito, valorpartida FROM lancamentos ORDER BY clave";
        StringBuilder divergencias = new StringBuilder();
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return "Erro de conexão com o banco H2.";
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    long clave = rs.getLong("clave");
                    BigDecimal deb = rs.getBigDecimal("valordebito");
                    BigDecimal cred = rs.getBigDecimal("valorcredito");
                    BigDecimal partida = parseBigDecimalSeguro(rs.getString("valorpartida"));
                    BigDecimal esperado = (deb != null && deb.compareTo(BigDecimal.ZERO) > 0) ? deb : cred;
                    if (esperado != null && partida.compareTo(esperado.setScale(2, RoundingMode.HALF_UP)) != 0) {
                        divergencias.append("Clave ").append(clave).append("; ");
                    }
                }
            }
        } catch (SQLException e) {
            return "Erro ao verificar batimento: " + e.getMessage();
        }
        return divergencias.isEmpty() ? "OK" : divergencias.toString();
    }

    public String VerificarCorrespondenciaCodReduzidoCodContabil(Connection con) {
        String sql = "SELECT clave, debitoreduzido, debitolongo, creditoreduzido, creditolongo FROM lancamentos ORDER BY clave";
        StringBuilder divergencias = new StringBuilder();
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return "Erro de conexão com o banco H2.";
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    long clave = rs.getLong("clave");
                    int debRed = rs.getInt("debitoreduzido");
                    String debLongo = limpar(rs.getString("debitolongo"));
                    int credRed = rs.getInt("creditoreduzido");
                    String credLongo = limpar(rs.getString("creditolongo"));

                    if (debRed > 0) {
                        PlanoContasDados conta = buscarContaPorCodigoReduzido(debRed);
                        if (conta == null || !conta.getCODIGODECLASSIFICACAO().equals(debLongo)) {
                            divergencias.append("Clave ").append(clave).append(" (Débito); ");
                        }
                    }
                    if (credRed > 0) {
                        PlanoContasDados conta = buscarContaPorCodigoReduzido(credRed);
                        if (conta == null || !conta.getCODIGODECLASSIFICACAO().equals(credLongo)) {
                            divergencias.append("Clave ").append(clave).append(" (Crédito); ");
                        }
                    }
                }
            }
        } catch (SQLException e) {
            return "Erro ao conferir correspondência: " + e.getMessage();
        }
        return divergencias.isEmpty() ? "OK" : divergencias.toString();
    }

    /**
     * Consulta um lançamento no H2 por clave:
     * intDirecao: 1 = igual, 2 = anterior (<), 3 = seguinte (>).
     */
    public LancamentosData consultIdEmUmReg(int idProcurado, int intDirecao) {
        String sql = switch (intDirecao) {
            case 2 -> "SELECT * FROM lancamentos WHERE clave < ? ORDER BY clave DESC FETCH FIRST 1 ROW ONLY";
            case 3 -> "SELECT * FROM lancamentos WHERE clave > ? ORDER BY clave ASC FETCH FIRST 1 ROW ONLY";
            default -> "SELECT * FROM lancamentos WHERE clave = ?";
        };
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return null;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idProcurado);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return LancamentosData.fromDados(mapearLancamento(rs));
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao consultar lançamento por clave: " + e.getMessage());
        }
        return null;
    }

    public String textoDeErro(int intCodErro) {
        return switch (intCodErro) {
            case 300 -> "300. Lançamento não encontrado.";
            case 303 -> "303. A tabela de Lançamentos está vazia.";
            case 304 -> "304. Erro ao acessar ou gravar na tabela de Lançamentos.";
            case 306 -> "306. Data inválida ou fora do Período Contábil.";
            default  -> "Código de erro: " + intCodErro;
        };
    }

    // ==================== Auxiliares Privados ====================

    private static LancamentosDados montarDadosDeStrings(
            String strClave,
            String strDataLancam,
            String strDebitoReduzido,
            String strDebitoLongo,
            String strCreditoReduzido,
            String strCreditoLongo,
            String strValorDebito,
            String strValorCredito,
            String strCodigoHistorico,
            String strComplemento,
            String strNaoPrimeira,
            String strNomeContaDebito,
            String strNomeContaCredito,
            String strTextoCodHistorico,
            String strValorPartida) {

        return new LancamentosDados(
                parseLongSeguro(strClave),
                limpar(strDataLancam),
                parseIntSeguro(strDebitoReduzido),
                limpar(strDebitoLongo),
                parseIntSeguro(strCreditoReduzido),
                limpar(strCreditoLongo),
                parseBigDecimalSeguro(strValorDebito),
                parseBigDecimalSeguro(strValorCredito),
                parseIntSeguro(strCodigoHistorico),
                limpar(strComplemento),
                parseLongSeguro(strNaoPrimeira),
                limpar(strNomeContaDebito),
                limpar(strNomeContaCredito),
                limpar(strTextoCodHistorico),
                limpar(strValorPartida)
        );
    }

    private static String validarColuna(String campo) {
        String c = limpar(campo).toUpperCase();
        return COLUNAS_PERMITIDAS.contains(c) ? c : null;
    }

    private static String normalizarValorColuna(String coluna, String valor) {
        String limpo = limpar(valor);
        if ("DATALANCAM".equals(coluna)) {
            return ValidadorData.paraAAAAMMDD(limpo);
        }
        return limpo;
    }

    private static void definirParametroColuna(
            PreparedStatement ps, int index, String coluna, String valor) throws SQLException {
        switch (coluna) {
            case "CLAVE", "NAOPRIMEIRAFORMULA" -> ps.setLong(index, parseLongSeguro(valor));
            case "DEBITOREDUZIDO", "CREDITOREDUZIDO", "CODIGOHISTORICO" -> ps.setInt(index, parseIntSeguro(valor));
            case "VALORDEBITO", "VALORCREDITO" -> ps.setBigDecimal(index, parseBigDecimalSeguro(valor));
            default -> ps.setString(index, valor);
        }
    }

    private static long parseLongSeguro(String s) {
        try {
            String t = limpar(s);
            return t.isEmpty() ? 0L : Long.parseLong(t);
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    private static int parseIntSeguro(String s) {
        try {
            String t = limpar(s);
            return t.isEmpty() ? 0 : Integer.parseInt(t);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static BigDecimal parseBigDecimalSeguro(String s) {
        try {
            String t = limpar(s).replace(',', '.');
            return t.isEmpty()
                    ? BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP)
                    : new BigDecimal(t).setScale(2, RoundingMode.HALF_UP);
        } catch (NumberFormatException e) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
    }

    private static String limpar(String s) {
        return s == null ? "" : s.trim();
    }

    private static String truncar(String s, int max) {
        String limpo = limpar(s);
        return limpo.length() > max ? limpo.substring(0, max) : limpo;
    }
}
