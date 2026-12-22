package javacalamusteste;

import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Regras de negócio, validações contábeis e persistência da tabela Lancamaux
 * no banco H2 (Calamus), em Java 17 LTS.
 *
 * Centraliza operações do módulo de Lançamentos Múltiplos (LancamAux) e mantém
 * compatibilidade com módulos legados (Importação, Exclusões em Lote, Encerramento).
 */
public class ULancamAux {

    private static final BigDecimal ZERO_MOEDA = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

    private static final Set<String> COLUNAS_PERMITIDAS = Set.of(
            "CLAVE", "DATALANCAM", "DEBITOREDUZIDO", "DEBITOLONGO",
            "CREDITOREDUZIDO", "CREDITOLONGO", "VALORDEBITO", "VALORCREDITO",
            "CODIGOHISTORICO", "COMPLEMENTO", "NAOPRIMEIRAFORMULA",
            "NOMECONTADEBITO", "NOMECONTACREDITO", "TEXTOCODIGOHISTORIO", "VALORPARTIDA"
    );

    public ULancamAux() {
    }

    public ULancamAux(Connection con) {
    }

    public ULancamAux(
            long clngCLAVE,
            String cstrDATALANCAM,
            int cintDEBITOREDUZIDO,
            String cstrDEBITOLONGO,
            int cintCREDITOREDUZIDO,
            String cstrCREDITOLONGO,
            double cdblVALORDEBITO,
            double cdblVALORCREDITO,
            int cintCODIGOHISTORICO,
            String cstrCOMPLEMENTO,
            int cintNAOPRIMEIRAFORMULA,
            String cstrNOMECONTADEBITO,
            String cstrNOMECONTACREDITO,
            String cstrTEXTOCODIGOHISTORIO,
            String cstrVALORPARTIDA) {
    }

    // ==================== Formatação Monetária (BigDecimal) ====================

    public static String formatarMoedaBR(BigDecimal valor) {
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols(Locale.forLanguageTag("pt-BR"));
        simbolos.setDecimalSeparator(',');
        simbolos.setGroupingSeparator('.');
        DecimalFormat df = new DecimalFormat("#,##0.00", simbolos);
        return df.format(normalizarValor(valor));
    }

    // ==================== CRUD Principal em Lancamaux (H2) ====================

    /**
     * Lista todos os registros da tabela Lancamaux ordenados por clave.
     */
    public List<LancamentosDados> listarTodos() throws SQLException {
        List<LancamentosDados> lista = new ArrayList<>();
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2.");
            }
            try (PreparedStatement ps = conn.prepareStatement(LancamauxTableData.SQL_PADRAO);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearRegistro(rs));
                }
            }
        }
        return lista;
    }

    /**
     * Busca um registro em Lancamaux pela clave.
     */
    public LancamentosDados buscarPorClave(long clave) {
        if (clave <= 0) {
            return null;
        }
        String sql = """
                SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                       valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                       nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                FROM Lancamaux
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
                        return mapearRegistro(rs);
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar registro em Lancamaux por clave: " + e.getMessage());
        }
        return null;
    }

    public boolean verificarSeClaveExiste(long clave) {
        if (clave <= 0) {
            return false;
        }
        String sql = "SELECT COUNT(*) FROM Lancamaux WHERE clave = ?";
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
            System.err.println("Erro ao verificar clave em Lancamaux: " + e.getMessage());
            return false;
        }
    }

    /**
     * Inclui um registro na tabela Lancamaux no H2.
     */
    public int incluirRegistro(LancamentosDados dados) {
        if (dados == null) {
            return 304;
        }
        String dataBanco = ValidadorData.paraAAAAMMDD(dados.getDatalancam());
        if (dataBanco == null) {
            return 306;
        }

        String sql = """
                INSERT INTO Lancamaux (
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
                preencherStatementInsert(ps, dados, dataBanco);
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao incluir registro em Lancamaux: " + e.getMessage());
            return 304;
        }
    }

    /**
     * Atualiza um registro existente na tabela Lancamaux no H2 mantendo a clave imutável.
     */
    public int alterarRegistro(LancamentosDados dados) {
        if (dados == null || dados.getClave() <= 0) {
            return 304;
        }
        String dataBanco = ValidadorData.paraAAAAMMDD(dados.getDatalancam());
        if (dataBanco == null) {
            return 306;
        }

        String sql = """
                UPDATE Lancamaux SET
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
                preencherStatementUpdate(ps, dados, dataBanco);
                return ps.executeUpdate() > 0 ? 0 : 300;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao alterar registro em Lancamaux: " + e.getMessage());
            return 304;
        }
    }

    /**
     * Exclui fisicamente um registro de Lancamaux pela clave (usado por EditarLancamAux).
     */
    public int excluirRegistroFisico(long clave) {
        if (clave <= 0) {
            return 300;
        }
        String sql = "DELETE FROM Lancamaux WHERE clave = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, clave);
                return ps.executeUpdate() > 0 ? 0 : 300;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao excluir registro físico em Lancamaux: " + e.getMessage());
            return 304;
        }
    }

    /**
     * Alterna a exclusão lógica (toggle) de um registro em Lancamaux sem apagar a linha:
     * - Se ativo (naoprimeiraformula > 0), marca como excluído logicamente (naoprimeiraformula negativo).
     * - Se excluído (naoprimeiraformula < 0), reinclui (naoprimeiraformula positivo).
     *
     * @return 0 em sucesso, 300 se não encontrado, 304 em erro
     */
    public int alternarExclusaoLogica(long clave) {
        LancamentosDados atual = buscarPorClave(clave);
        if (atual == null) {
            return 300;
        }
        long npfAtual = atual.getNaoprimeiraformula();
        if (npfAtual == 0L) {
            return 521;
        }
        long novoNpf = -npfAtual;
        return atualizarNaoPrimeiraFormula(clave, novoNpf);
    }

    /**
     * Define explicitamente o estado de exclusão lógica de um registro em Lancamaux.
     */
    public int marcarExclusaoLogica(long clave, boolean excluir) {
        LancamentosDados atual = buscarPorClave(clave);
        if (atual == null) {
            return 300;
        }
        long npfAbs = Math.abs(atual.getNaoprimeiraformula());
        if (npfAbs == 0L) {
            return 521;
        }
        long novoNpf = excluir ? -npfAbs : npfAbs;
        return atualizarNaoPrimeiraFormula(clave, novoNpf);
    }

    private int atualizarNaoPrimeiraFormula(long clave, long novoNpf) {
        String sql = "UPDATE Lancamaux SET naoprimeiraformula = ? WHERE clave = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, novoNpf);
                ps.setLong(2, clave);
                return ps.executeUpdate() > 0 ? 0 : 300;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar exclusão lógica em Lancamaux: " + e.getMessage());
            return 304;
        }
    }

    /**
     * Esvazia completamente a tabela auxiliar Lancamaux.
     */
    public int esvaziarTabelaAuxiliar() {
        return esvaziarTabelaAuxiliar(null);
    }

    public int esvaziarTabelaAuxiliar(Connection con) {
        String sql = "DELETE FROM Lancamaux";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao esvaziar Lancamaux: " + e.getMessage());
            return 304;
        }
    }

    // ==================== Totalizadores BigDecimal (Apenas Registros Ativos) ====================

    /**
     * Soma os valores de débito dos registros ativos (naoprimeiraformula >= 0) em Lancamaux.
     */
    public BigDecimal somarDebitosAtivos() {
        return somarColunaBigDecimal(
                "SELECT COALESCE(SUM(valordebito), 0) FROM Lancamaux WHERE naoprimeiraformula >= 0");
    }

    /**
     * Soma os valores de crédito dos registros ativos (naoprimeiraformula >= 0) em Lancamaux.
     */
    public BigDecimal somarCreditosAtivos() {
        return somarColunaBigDecimal(
                "SELECT COALESCE(SUM(valorcredito), 0) FROM Lancamaux WHERE naoprimeiraformula >= 0");
    }

    /**
     * Retorna Diferença = Soma Débitos - Soma Créditos dos registros ativos em BigDecimal.
     */
    public BigDecimal calcularDiferencaAtivos() {
        return somarDebitosAtivos().subtract(somarCreditosAtivos()).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal somarColunaBigDecimal(String sql) {
        if (sql == null || sql.isBlank()) {
            return ZERO_MOEDA;
        }
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return ZERO_MOEDA;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return normalizarValor(rs.getBigDecimal(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao somar coluna em Lancamaux: " + e.getMessage());
        }
        return ZERO_MOEDA;
    }

    // ==================== Validação de Partida Múltipla ====================

    /**
     * Valida uma partida individual dentro do módulo de Lançamentos Múltiplos (LancamAux).
     * Exige exatamente uma conta Analítica ('A') > 0 e contrapartida 0, data fixa válida no período,
     * valor > 0 (BigDecimal), histórico cadastrado (ou 0) e complemento <= 70 caracteres.
     */
    public List<String> validarPartidaMultipla(
            LancamentosDados dados,
            boolean inclusao,
            String periodoInicio,
            String periodoFim) {

        List<String> erros = new ArrayList<>();
        if (dados == null) {
            erros.add("Dados da partida não informados.");
            return erros;
        }

        ULancamentos uLanc = new ULancamentos();

        // 1. Clave
        if (dados.getClave() <= 0) {
            erros.add("Clave deve ser um número inteiro maior que zero.");
        } else if (inclusao && (verificarSeClaveExiste(dados.getClave())
                || uLanc.verificarSeClaveExiste(dados.getClave()))) {
            erros.add("A Clave " + dados.getClave() + " já existe em 'lancamentos' ou 'Lancamaux'.");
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
                UParamVar pv = new UParamVar();
                ini = pv.obterDataInicial();
                fim = pv.obterDataFinal();
            }
            if (!ValidadorData.isDataDentroDoPeriodo(dataAAAAMMDD, ini, fim)) {
                erros.add("A Data do Lançamento (" + ValidadorData.formatarParaExibicao(dataAAAAMMDD)
                        + ") está fora do Período Contábil vigente ("
                        + ValidadorData.formatarParaExibicao(ini) + " a "
                        + ValidadorData.formatarParaExibicao(fim) + ").");
            }
        }

        // 3. Contas: em Lançamentos Múltiplos, exatamente um lado (> 0, Analítica 'A') e o outro == 0
        int deb = dados.getDebitoreduzido();
        int cred = dados.getCreditoreduzido();

        if (deb < 0) {
            erros.add("Código Reduzido de Débito não pode ser negativo.");
        }
        if (cred < 0) {
            erros.add("Código Reduzido de Crédito não pode ser negativo.");
        }
        if (deb == 0 && cred == 0) {
            erros.add("Informe uma conta Analítica no Débito ou no Crédito (ambas não podem ser zero).");
        } else if (deb > 0 && cred > 0) {
            erros.add("Em Lançamentos Múltiplos, informe apenas Débito OU Crédito por partida (a contrapartida deve ser 0).");
        }

        if (deb > 0) {
            PlanoContasDados contaDeb = uLanc.buscarContaPorCodigoReduzido(deb);
            if (contaDeb == null) {
                erros.add("Conta de Débito (código reduzido " + deb + ") não encontrada no Plano de Contas.");
            } else if (!"A".equalsIgnoreCase(contaDeb.getTIPODECONTA())) {
                erros.add("A conta de Débito " + deb + " (" + contaDeb.getNOMEDACONTA()
                        + ") é do tipo '" + contaDeb.getTIPODECONTA()
                        + "'. Somente contas Analíticas ('A') podem receber lançamentos.");
            }
        }

        if (cred > 0) {
            PlanoContasDados contaCred = uLanc.buscarContaPorCodigoReduzido(cred);
            if (contaCred == null) {
                erros.add("Conta de Crédito (código reduzido " + cred + ") não encontrada no Plano de Contas.");
            } else if (!"A".equalsIgnoreCase(contaCred.getTIPODECONTA())) {
                erros.add("A conta de Crédito " + cred + " (" + contaCred.getNOMEDACONTA()
                        + ") é do tipo '" + contaCred.getTIPODECONTA()
                        + "'. Somente contas Analíticas ('A') podem receber lançamentos.");
            }
        }

        // 4. Valor
        try {
            ULancamentos.parseValorPartida(dados.getValorpartida());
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

        // 6. CNPF obrigatório > 0 para partida múltipla ativa
        if (dados.getNaoprimeiraformula() <= 0) {
            erros.add("Identificador do lote (CNPF / Não Primeira Fórmula) inválido.");
        }

        return erros;
    }

    // ==================== Gravação Definitiva Sem os Registros Excluídos ====================

    /**
     * Grava o lote de Lançamentos Múltiplos da tabela Lancamaux para a tabela lancamentos,
     * persistindo APENAS os registros não marcados como excluídos logicamente (naoprimeiraformula > 0)
     * e removendo de lancamentos eventuais partidas antigas marcadas como excluídas (naoprimeiraformula < 0).
     *
     * Bloqueia se Diferença != 0,00 (usando BigDecimal), se não houver partidas ativas ou
     * se houver inconsistências contábeis.
     *
     * @return lista vazia em caso de sucesso, ou lista de mensagens de erro detalhadas
     */
    public List<String> gravarLancamentoMultiploSemExcluidos(
            String periodoInicio, String periodoFim) {

        List<String> erros = new ArrayList<>();
        List<LancamentosDados> todos;
        try {
            todos = listarTodos();
        } catch (SQLException e) {
            erros.add("Erro ao ler a tabela Lancamaux no banco H2: " + e.getMessage());
            return erros;
        }

        if (todos.isEmpty()) {
            erros.add("A tabela Lancamaux está vazia. Não há registros para gravar.");
            return erros;
        }

        List<LancamentosDados> ativos = new ArrayList<>();
        List<LancamentosDados> excluidos = new ArrayList<>();
        Set<Long> cnpfsEncontrados = new HashSet<>();
        Set<String> datasEncontradas = new HashSet<>();

        BigDecimal somaDebitos = ZERO_MOEDA;
        BigDecimal somaCreditos = ZERO_MOEDA;

        for (LancamentosDados item : todos) {
            long npf = item.getNaoprimeiraformula();
            if (npf == 0L) {
                erros.add("Registro Clave " + item.getClave()
                        + " possui CNPF (Não Primeira Fórmula) igual a 0, incompatível com Lançamento Múltiplo.");
                continue;
            }
            cnpfsEncontrados.add(Math.abs(npf));

            if (npf < 0L) {
                excluidos.add(item);
            } else {
                ativos.add(item);
                somaDebitos = somaDebitos.add(item.getValordebito());
                somaCreditos = somaCreditos.add(item.getValorcredito());
                String dataNorm = ValidadorData.paraAAAAMMDD(item.getDatalancam());
                datasEncontradas.add(dataNorm != null ? dataNorm : item.getDatalancam());
            }
        }

        if (!erros.isEmpty()) {
            return erros;
        }

        if (ativos.isEmpty()) {
            erros.add("Todos os registros estão marcados como excluídos logicamente.\n"
                    + "Não é possível gravar um Lançamento Múltiplo vazio. Para cancelar, use [Voltar];\n"
                    + "para excluir um Lançamento Múltiplo já gravado, use o botão [Excluir] de Partidas Múltiplas na tela Lançamentos.");
            return erros;
        }

        if (cnpfsEncontrados.size() > 1) {
            erros.add("Há mais de um código de lote (CNPF / Não Primeira Fórmula) na tabela Lancamaux.");
            return erros;
        }

        if (datasEncontradas.size() > 1) {
            erros.add("Todos os registros ativos do Lançamento Múltiplo devem possuir a mesma Data.");
            return erros;
        }

        BigDecimal diferenca = somaDebitos.subtract(somaCreditos).setScale(2, RoundingMode.HALF_UP);
        if (diferenca.compareTo(BigDecimal.ZERO) != 0) {
            erros.add("O Lançamento Múltiplo não está balanceado (Diferença deve ser 0,00).\n"
                    + "Soma Débitos: " + formatarMoedaBR(somaDebitos)
                    + " | Soma Créditos: " + formatarMoedaBR(somaCreditos)
                    + " | Diferença: " + formatarMoedaBR(diferenca));
            return erros;
        }

        // Valida cada registro ativo individualmente antes de abrir transação
        for (LancamentosDados item : ativos) {
            List<String> errosItem = validarPartidaMultipla(item, false, periodoInicio, periodoFim);
            for (String err : errosItem) {
                erros.add("Clave " + item.getClave() + ": " + err);
            }
        }
        if (!erros.isEmpty()) {
            return erros;
        }

        String sqlExiste = "SELECT COUNT(*) FROM lancamentos WHERE clave = ?";
        String sqlDelete = "DELETE FROM lancamentos WHERE clave = ?";
        String sqlInsert = """
                INSERT INTO lancamentos (
                    clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                    valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                    nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        String sqlUpdate = """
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
                erros.add("Não foi possível conectar ao banco H2.");
                return erros;
            }
            boolean autoCommitAnterior = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try {
                // 1. Remove de lancamentos apenas as partidas que foram excluídas logicamente e já existiam lá
                try (PreparedStatement psDel = conn.prepareStatement(sqlDelete)) {
                    for (LancamentosDados exc : excluidos) {
                        psDel.setLong(1, exc.getClave());
                        psDel.executeUpdate();
                    }
                }

                // 2. Insere ou atualiza apenas os registros ativos (naoprimeiraformula > 0)
                try (PreparedStatement psExiste = conn.prepareStatement(sqlExiste);
                     PreparedStatement psIns = conn.prepareStatement(sqlInsert);
                     PreparedStatement psUpd = conn.prepareStatement(sqlUpdate)) {

                    for (LancamentosDados ativo : ativos) {
                        String dataBanco = ValidadorData.paraAAAAMMDD(ativo.getDatalancam());
                        if (dataBanco == null) {
                            throw new SQLException("Data inválida na Clave " + ativo.getClave());
                        }
                        psExiste.setLong(1, ativo.getClave());
                        boolean jaExiste;
                        try (ResultSet rs = psExiste.executeQuery()) {
                            jaExiste = rs.next() && rs.getInt(1) > 0;
                        }
                        if (jaExiste) {
                            preencherStatementUpdate(psUpd, ativo, dataBanco);
                            psUpd.executeUpdate();
                        } else {
                            preencherStatementInsert(psIns, ativo, dataBanco);
                            psIns.executeUpdate();
                        }
                    }
                }

                // 3. Limpa Lancamaux após commit bem-sucedido na tabela principal
                try (PreparedStatement psLimpar = conn.prepareStatement("DELETE FROM Lancamaux")) {
                    psLimpar.executeUpdate();
                }

                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                erros.add("Falha ao gravar o Lançamento Múltiplo em 'lancamentos': " + e.getMessage());
            } finally {
                conn.setAutoCommit(autoCommitAnterior);
            }
        } catch (SQLException e) {
            erros.add("Erro de conexão com o banco H2: " + e.getMessage());
        }

        return erros;
    }

    /**
     * Prepara um Lançamento Múltiplo no modo Molde:
     * esvazia Lancamaux, copia as partidas do CNPF original, atribui novas claves sequenciais
     * a partir de MAX(clave)+1, define o novo CNPF igual à primeira nova clave e aplica a nova data.
     *
     * @return novo CNPF gerado (> 0), ou -1 em caso de erro
     */
    public long prepararMoldeEmLancamAux(long npfOriginal, String novaDataAAAAMMDD) {
        if (npfOriginal <= 0 || !ValidadorData.validarDataAAAAMMDD(novaDataAAAAMMDD)) {
            return -1L;
        }
        String sqlSelect = """
                SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                       valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                       nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                FROM lancamentos
                WHERE naoprimeiraformula = ?
                ORDER BY clave
                """;
        String sqlInsert = """
                INSERT INTO Lancamaux (
                    clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                    valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                    nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return -1L;
            }
            List<LancamentosDados> originais = new ArrayList<>();
            try (PreparedStatement ps = conn.prepareStatement(sqlSelect)) {
                ps.setLong(1, npfOriginal);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        originais.add(mapearRegistro(rs));
                    }
                }
            }
            if (originais.isEmpty()) {
                return -1L;
            }

            long maxLanc = new ULancamentos().obterClaveMaximaDaTabelaLancamentos();
            long novaBase = maxLanc + 1L;
            long novoCnpf = novaBase;

            boolean autoCommitAnterior = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement psDel = conn.prepareStatement("DELETE FROM Lancamaux")) {
                    psDel.executeUpdate();
                }
                long claveAtual = novaBase;
                try (PreparedStatement psIns = conn.prepareStatement(sqlInsert)) {
                    for (LancamentosDados orig : originais) {
                        orig.setClave(claveAtual++);
                        orig.setDatalancam(novaDataAAAAMMDD);
                        orig.setNaoprimeiraformula(novoCnpf);
                        preencherStatementInsert(psIns, orig, novaDataAAAAMMDD);
                        psIns.executeUpdate();
                    }
                }
                conn.commit();
                return novoCnpf;
            } catch (SQLException e) {
                conn.rollback();
                System.err.println("Erro ao preparar Molde em Lancamaux: " + e.getMessage());
                return -1L;
            } finally {
                conn.setAutoCommit(autoCommitAnterior);
            }
        } catch (SQLException e) {
            System.err.println("Erro de conexão ao preparar Molde: " + e.getMessage());
            return -1L;
        }
    }

    // ==================== Métodos de Compatibilidade com Módulos Legados ====================

    public long verSeTabelaLancamAuxVazia() {
        return verSeTabelaLancamAuxVazia(null);
    }

    public long verSeTabelaLancamAuxVazia(Connection con) {
        return contarLinhasTabelaLancamAux("SELECT COUNT(clave) FROM Lancamaux");
    }

    public long contarLinhasTabelaLancamAux(String strConsultaSQL) {
        return contarLinhasTabelaLancamAux(null, strConsultaSQL);
    }

    public long contarLinhasTabelaLancamAux(Connection con, String strConsultaSQL) {
        String sql = (strConsultaSQL == null || strConsultaSQL.isBlank())
                ? "SELECT COUNT(clave) FROM Lancamaux"
                : strConsultaSQL;
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0L;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0L;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao contar linhas de Lancamaux: " + e.getMessage());
            return 0L;
        }
    }

    public double somarColunaTabelaLancamentos(String strConsultaSQL) {
        return somarColunaTabelaLancamentos(null, strConsultaSQL);
    }

    public double somarColunaTabelaLancamentos(Connection con, String strConsultaSQL) {
        return somarColunaBigDecimal(strConsultaSQL).doubleValue();
    }

    public double somarSaldarColunasTabelaLancamaux() {
        BigDecimal deb = somarColunaBigDecimal("SELECT COALESCE(SUM(valordebito), 0) FROM Lancamaux");
        BigDecimal cred = somarColunaBigDecimal("SELECT COALESCE(SUM(valorcredito), 0) FROM Lancamaux");
        return deb.subtract(cred).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    public long obterClaveMaximaDaTabelaLancamAux() {
        return obterClaveMaximaDaTabelaLancamAux(null);
    }

    public long obterClaveMaximaDaTabelaLancamAux(Connection con) {
        String sql = "SELECT COALESCE(MAX(clave), 0) FROM Lancamaux";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0L;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0L;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao obter clave máxima de Lancamaux: " + e.getMessage());
            return 0L;
        }
    }

    public long obterClaveMinimaDaTabelaLancamAux(Connection con) {
        String sql = "SELECT COALESCE(MIN(clave), 0) FROM Lancamaux";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0L;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0L;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao obter clave mínima de Lancamaux: " + e.getMessage());
            return 0L;
        }
    }

    public long obterCNPFDeUmRegistroDeLancamaux() {
        return obterCNPFDeUmRegistroDeLancamaux(null);
    }

    public long obterCNPFDeUmRegistroDeLancamaux(Connection con) {
        String sql = "SELECT naoprimeiraformula FROM Lancamaux ORDER BY clave FETCH FIRST 1 ROW ONLY";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0L;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Math.abs(rs.getLong(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao obter CNPF de Lancamaux: " + e.getMessage());
        }
        return 0L;
    }

    public String obterDataMaximaDaTabelaLancamAux(Connection con) {
        if (verSeTabelaLancamAuxVazia() < 1) {
            return "-503";
        }
        String sql = "SELECT MAX(datalancam) FROM Lancamaux";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return "";
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return ValidadorData.formatarParaExibicao(rs.getString(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao obter data máxima de Lancamaux: " + e.getMessage());
        }
        return "";
    }

    public String obterDataMinimaDaTabelaLancamAux(Connection con) {
        if (verSeTabelaLancamAuxVazia() < 1) {
            return "-503";
        }
        String sql = "SELECT MIN(datalancam) FROM Lancamaux";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return "";
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return ValidadorData.formatarParaExibicao(rs.getString(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao obter data mínima de Lancamaux: " + e.getMessage());
        }
        return "";
    }

    public int incluirRegistro(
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
            String strValorPartida) {

        LancamentosDados dados = montarDadosDeStrings(
                strClave, strDataLancam, strDebitoReduzido, strDebitoLongo,
                strCreditoReduzido, strCreditoLongo, strValorDebito, strValorCredito,
                strCodigoHistorico, strComplemento, strNaoPrimeira,
                strNomeContaDebito, strNomeContaCredito, strTextoCodHistorico, strValorPartida);
        return incluirRegistro(dados);
    }

    public int incluirRegistroDeLancamentos(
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
            String strValorPartida) {

        return incluirRegistro(
                con, strClave, strDataLancam, strDebitoReduzido, strDebitoLongo,
                strCreditoReduzido, strCreditoLongo, strValorDebito, strValorCredito,
                strCodigoHistorico, strComplemento, strNaoPrimeira,
                strNomeContaDebito, strNomeContaCredito, strTextoCodHistorico, strValorPartida);
    }

    public int alterarUmRegistroEmLancamAux(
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
            String strValorPartida) {

        LancamentosDados dados = montarDadosDeStrings(
                strClave, strDataLancam, strDebitoReduzido, strDebitoLongo,
                strCreditoReduzido, strCreditoLongo, strValorDebito, strValorCredito,
                strCodigoHistorico, strComplemento, strNaoPrimeira,
                strNomeContaDebito, strNomeContaCredito, strTextoCodHistorico, strValorPartida);
        return alterarRegistro(dados);
    }

    public int excluirUmRegistroDaTabelaAuxiliar(Connection con, String strClave) {
        return excluirRegistroFisico(parseLongSeguro(strClave));
    }

    public int alterarUmCampoDeUmRegistro(
            Connection con, String strClave, String strCampo, String strNovoConteudo) {
        return alterarUmCampoDeUmRegistro(con, strClave, strCampo, strNovoConteudo, true);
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
        String sql = "UPDATE Lancamaux SET " + coluna + " = ? WHERE clave = ?";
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
            System.err.println("Erro ao alterar campo " + coluna + " em Lancamaux: " + e.getMessage());
            return 304;
        }
    }

    public int alterarDoisCamposDeUmRegistro(
            Connection con,
            String strClave,
            String strCampo1,
            String strCampo2,
            String strNovoConteudo1,
            String strNovoConteudo2) {

        String col1 = validarColuna(strCampo1);
        String col2 = validarColuna(strCampo2);
        long clave = parseLongSeguro(strClave);
        if (col1 == null || col2 == null || clave <= 0) {
            return 304;
        }
        String val1 = normalizarValorColuna(col1, strNovoConteudo1);
        String val2 = normalizarValorColuna(col2, strNovoConteudo2);
        if (val1 == null || val2 == null) {
            return 306;
        }
        String sql = "UPDATE Lancamaux SET " + col1 + " = ?, " + col2 + " = ? WHERE clave = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                definirParametroColuna(ps, 1, col1, val1);
                definirParametroColuna(ps, 2, col2, val2);
                ps.setLong(3, clave);
                return ps.executeUpdate() > 0 ? 0 : 300;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao alterar dois campos em Lancamaux: " + e.getMessage());
            return 304;
        }
    }

    public int copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(String strCNPF) {
        try {
            return copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(null, strCNPF);
        } catch (SQLException e) {
            System.err.println("Erro ao copiar para Lancamaux: " + e.getMessage());
            return 304;
        }
    }

    public int copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(Connection con, String strCNPF)
            throws SQLException {
        long cnpf = parseLongSeguro(strCNPF);
        if (cnpf <= 0) {
            return 300;
        }
        String sql = """
                INSERT INTO Lancamaux (
                    clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                    valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                    nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                )
                SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                       valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                       nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                FROM lancamentos
                WHERE naoprimeiraformula = ?
                ORDER BY clave
                """;
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, cnpf);
                ps.executeUpdate();
                return 0;
            }
        }
    }

    public int copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(
            Connection con, long lngCodigoInicial, long lngCodigoFinal) {
        String sql = """
                INSERT INTO Lancamaux (
                    clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                    valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                    nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                )
                SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                       valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                       nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                FROM lancamentos
                WHERE naoprimeiraformula = 0 AND clave >= ? AND clave <= ?
                ORDER BY clave
                """;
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
            System.err.println("Erro ao copiar faixa de claves para Lancamaux: " + e.getMessage());
            return 304;
        }
    }

    public int copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliarSQL(
            Connection con, String strConsultaSQL) {
        if (strConsultaSQL == null || strConsultaSQL.isBlank()) {
            return 304;
        }
        String sqlInsert = """
                INSERT INTO Lancamaux (
                    clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                    valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                    nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement psSel = conn.prepareStatement(strConsultaSQL);
                 ResultSet rs = psSel.executeQuery();
                 PreparedStatement psIns = conn.prepareStatement(sqlInsert)) {
                while (rs.next()) {
                    LancamentosDados d = mapearRegistro(rs);
                    String dataBanco = ValidadorData.paraAAAAMMDD(d.getDatalancam());
                    preencherStatementInsert(psIns, d, dataBanco != null ? dataBanco : d.getDatalancam());
                    psIns.executeUpdate();
                }
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao copiar SQL para Lancamaux: " + e.getMessage());
            return 304;
        }
    }

    public int gerarDataMolde(Connection con, String strCNPF, String strDataMolde) {
        long cnpf = parseLongSeguro(strCNPF);
        String dataBanco = ValidadorData.paraAAAAMMDD(strDataMolde);
        if (cnpf <= 0 || dataBanco == null) {
            return 306;
        }
        String sql = "UPDATE Lancamaux SET datalancam = ? WHERE naoprimeiraformula = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, dataBanco);
                ps.setLong(2, cnpf);
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar data do molde em Lancamaux: " + e.getMessage());
            return 304;
        }
    }

    public int verificarSeTodosRegistrosTemNPFnegativa(Connection con) {
        long total = contarLinhasTabelaLancamAux("SELECT COUNT(clave) FROM Lancamaux");
        long negativos = contarLinhasTabelaLancamAux(
                "SELECT COUNT(clave) FROM Lancamaux WHERE naoprimeiraformula < 0");
        return (total == 0 || total == negativos) ? 518 : 0;
    }

    public int verificarSeHaAlgumCNPFcomValorZero(Connection con) {
        long zeros = contarLinhasTabelaLancamAux(
                "SELECT COUNT(clave) FROM Lancamaux WHERE naoprimeiraformula = 0");
        return zeros > 0 ? 521 : 0;
    }

    public int verificarSeHaApenasUmCNPFeDiferenteDeZero(Connection con) {
        String sql = "SELECT COUNT(DISTINCT ABS(naoprimeiraformula)) FROM Lancamaux WHERE naoprimeiraformula <> 0";
        long distintos = contarLinhasTabelaLancamAux(sql);
        return distintos > 1 ? 519 : 0;
    }

    public int verificarSeHaApenasUmaData(Connection con) {
        String sql = "SELECT COUNT(DISTINCT datalancam) FROM Lancamaux WHERE naoprimeiraformula >= 0";
        long distintas = contarLinhasTabelaLancamAux(sql);
        return distintas > 1 ? 520 : 0;
    }

    public int verificarSeHaClavesRepetidasEmLancamaux(Connection con) {
        String sql = "SELECT COUNT(*) FROM (SELECT clave FROM Lancamaux GROUP BY clave HAVING COUNT(*) > 1) t";
        return contarLinhasTabelaLancamAux(sql) > 0 ? 522 : 0;
    }

    public int gravarLancamentoMultiploParaLancamentos(
            Connection con, String strInicioDoPeriodoContabil, String strFimDoPeriodoContabil) {
        List<String> erros = gravarLancamentoMultiploSemExcluidos(
                strInicioDoPeriodoContabil, strFimDoPeriodoContabil);
        return erros.isEmpty() ? 0 : 304;
    }

    public String conferirSomaLancMultipoEmLancamAux() {
        return conferirSomaLancMultipoEmLancamAux(null);
    }

    public String conferirSomaLancMultipoEmLancamAux(Connection con) {
        String sql = """
                SELECT naoprimeiraformula,
                       COALESCE(SUM(valordebito), 0) AS deb,
                       COALESCE(SUM(valorcredito), 0) AS cred
                FROM Lancamaux
                WHERE naoprimeiraformula > 0
                GROUP BY naoprimeiraformula
                """;
        StringBuilder sb = new StringBuilder();
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return "Erro de conexão com o banco H2.";
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    long cnpf = rs.getLong("naoprimeiraformula");
                    BigDecimal deb = normalizarValor(rs.getBigDecimal("deb"));
                    BigDecimal cred = normalizarValor(rs.getBigDecimal("cred"));
                    if (deb.compareTo(cred) != 0) {
                        sb.append("CNPF ").append(cnpf)
                          .append(" desbalanceado (Débito: ").append(formatarMoedaBR(deb))
                          .append(", Crédito: ").append(formatarMoedaBR(cred)).append(")\n");
                    }
                }
            }
        } catch (SQLException e) {
            return "Erro ao conferir somas em Lancamaux: " + e.getMessage();
        }
        return sb.toString();
    }

    public int renumerarClavesLancamAux() {
        return renumerarClavesLancamAux(null);
    }

    public int renumerarClavesLancamAux(Connection con) {
        try {
            List<LancamentosDados> itens = listarTodos();
            if (itens.isEmpty()) {
                return 0;
            }
            long novaBase = new ULancamentos().obterClaveMaximaDaTabelaLancamentos() + 1L;
            Map<Long, Long> mapaClaves = new HashMap<>();
            long seq = novaBase;
            for (LancamentosDados item : itens) {
                mapaClaves.put(item.getClave(), seq++);
            }
            String sqlUpd = "UPDATE Lancamaux SET clave = ?, naoprimeiraformula = ? WHERE clave = ?";
            try (Connection conn = SelectApp.connect()) {
                if (conn == null) {
                    return 304;
                }
                boolean autoCommit = conn.getAutoCommit();
                conn.setAutoCommit(false);
                try {
                    long temp = -1L;
                    Map<Long, LancamentosDados> tempMap = new HashMap<>();
                    try (PreparedStatement ps = conn.prepareStatement(sqlUpd)) {
                        for (LancamentosDados item : itens) {
                            ps.setLong(1, temp);
                            ps.setLong(2, item.getNaoprimeiraformula());
                            ps.setLong(3, item.getClave());
                            ps.executeUpdate();
                            tempMap.put(temp, item);
                            temp--;
                        }
                    }
                    try (PreparedStatement ps = conn.prepareStatement(sqlUpd)) {
                        for (Map.Entry<Long, LancamentosDados> entry : tempMap.entrySet()) {
                            LancamentosDados item = entry.getValue();
                            long novaClave = mapaClaves.get(item.getClave());
                            long npfAntigo = item.getNaoprimeiraformula();
                            long novoNpf = npfAntigo;
                            if (npfAntigo != 0L) {
                                long absAntigo = Math.abs(npfAntigo);
                                long mapeado = mapaClaves.getOrDefault(absAntigo, absAntigo);
                                novoNpf = npfAntigo < 0L ? -mapeado : mapeado;
                            }
                            ps.setLong(1, novaClave);
                            ps.setLong(2, novoNpf);
                            ps.setLong(3, entry.getKey());
                            ps.executeUpdate();
                        }
                    }
                    conn.commit();
                    return 0;
                } catch (SQLException e) {
                    conn.rollback();
                    System.err.println("Erro ao renumerar claves em Lancamaux: " + e.getMessage());
                    return 304;
                } finally {
                    conn.setAutoCommit(autoCommit);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar Lancamaux para renumeração: " + e.getMessage());
            return 304;
        }
    }

    public int renumerarCNPFemLancamaux() {
        return renumerarCNPFemLancamaux(null);
    }

    public int renumerarCNPFemLancamaux(Connection con) {
        // Já mantido consistente em renumerarClavesLancamAux()
        return 0;
    }

    public int validarDadosLancamAux() {
        return validarDadosLancamAux(null, 0L);
    }

    public int validarDadosLancamAux(Connection con) {
        return validarDadosLancamAux(con, 0L);
    }

    public int validarDadosLancamAux(Connection con, long lngSkip) {
        int erros = 0;
        ULancamentos uLanc = new ULancamentos();
        UParamVar paramVar = new UParamVar();
        String ini = paramVar.obterDataInicial();
        String fim = paramVar.obterDataFinal();

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("ErrosImp.txt", StandardCharsets.UTF_8))) {
            writer.write("Erros Semânticos na Importação de Lançamentos\n\n");
            List<LancamentosDados> registros = listarTodos();
            for (LancamentosDados d : registros) {
                List<String> lista = uLanc.validarLancamento(d, false, ini, fim);
                for (String err : lista) {
                    writer.write("Clave " + d.getClave() + ": " + err + "\n");
                    erros++;
                }
            }
        } catch (IOException | SQLException e) {
            System.err.println("Erro ao validar dados de Lancamaux: " + e.getMessage());
            return 1;
        }
        return erros;
    }

    public int exportarTabelaAuxiliarDeLancamentos(Connection con) {
        UExportacao.ResultadoExportacao res = new UExportacao().exportarTabelaAuxiliarLancamAux();
        return res.sucesso() ? 0 : res.codigoErro();
    }

    public int importarLancamAux(Connection con) {
        UImportacao.ResultadoImportacao res = new UImportacao()
                .importarArquivoParaLancamAux(new java.io.File(UExportacao.ARQ_LANCAMENTOS));
        return res.sucesso() ? 0 : res.codigoErro();
    }

    public int importarLancamAuxNovo() throws FileNotFoundException {
        java.io.File arquivo = new java.io.File("./bd/Lancamen.csv");
        if (!arquivo.isFile()) {
            throw new FileNotFoundException(arquivo.getPath());
        }
        UImportacao.ResultadoImportacao res = new UImportacao().importarArquivoParaLancamAux(arquivo);
        return res.sucesso() ? 0 : res.codigoErro();
    }

    /**
     * Resultado detalhado da geração dos lançamentos de Encerramento do Exercício em Lancamaux.
     */
    public record ResultadoEncerramento(
            boolean sucesso,
            int codigoErro,
            String mensagem,
            BigDecimal totalDespesas,
            BigDecimal totalReceitas,
            BigDecimal saldoGrupo5AntesPL,
            String naturezaResultado,
            BigDecimal saldoGrupo5AposPL,
            int quantidadeLancamentos) {}

    /**
     * Executa integralmente a rotina contábil de Encerramento do Exercício em Lancamaux (H2):
     * 1) Credita todas as contas analíticas de Despesa (Grupo 3) pelo seu saldo final e debita
     *    na Conta de Encerramento (Grupo 5) — tratando eventuais saldos invertidos.
     * 2) Debita todas as contas analíticas de Receita (Grupo 4) pelo seu saldo final e credita
     *    na Conta de Encerramento (Grupo 5) — tratando eventuais saldos invertidos.
     * 3) Apura o saldo da Conta de Encerramento (Grupo 5):
     *    - Se CREDOR (Receitas > Despesas): debita Grupo 5 e credita a Conta de Resultado no Patrimônio Líquido.
     *    - Se DEVEDOR (Despesas > Receitas): credita Grupo 5 e debita a Conta de Resultado no Patrimônio Líquido.
     * 4) Registra todos os lançamentos com o complemento informado e a data do último dia do exercício.
     */
    public ResultadoEncerramento gerarEncerramentoCompletoEmLancamAux(
            int codRedEnc,
            String codLongEnc,
            String nomeEnc,
            int codRedPL,
            String codLongPL,
            String nomePL,
            String dataEncerramentoInput,
            String complementoInformado) {

        String codLongEncLimpo = limpar(codLongEnc);
        String nomeEncLimpo    = limpar(nomeEnc);
        String codLongPLLimpo  = limpar(codLongPL);
        String nomePLLimpo     = limpar(nomePL);

        if (codRedEnc <= 0 || codLongEncLimpo.isEmpty() || nomeEncLimpo.isEmpty()) {
            return new ResultadoEncerramento(
                    false, 513, "Conta de Encerramento (Grupo 5) não informada ou inválida.",
                    ZERO_MOEDA, ZERO_MOEDA, ZERO_MOEDA, "", ZERO_MOEDA, 0);
        }

        String dataBanco = ValidadorData.paraAAAAMMDD(dataEncerramentoInput);
        if (dataBanco == null) {
            dataBanco = ValidadorData.paraAAAAMMDD(new UParamVar().obterDataFinal());
        }
        if (dataBanco == null) {
            return new ResultadoEncerramento(
                    false, 306, "Data do encerramento inválida ou não configurada em Parâmetros Variáveis.",
                    ZERO_MOEDA, ZERO_MOEDA, ZERO_MOEDA, "", ZERO_MOEDA, 0);
        }

        String complFinal = limpar(complementoInformado);
        if (complFinal.isEmpty()) {
            complFinal = "Encerramento do Exercício " + ValidadorData.formatarParaExibicao(dataBanco);
        }
        complFinal = truncar(complFinal, 70);

        String sqlGrupo3 = """
                SELECT codigoreduzido, CODIGODECLASSIFICACAO, NOMEDACONTA, SALDFINDEB, SALDFINCRED
                FROM planodecontas
                WHERE UPPER(TRIM(TIPODECONTA)) = 'A'
                  AND TRIM(CODIGODECLASSIFICACAO) LIKE '3%'
                ORDER BY CODIGODECLASSIFICACAO
                """;
        String sqlGrupo4 = """
                SELECT codigoreduzido, CODIGODECLASSIFICACAO, NOMEDACONTA, SALDFINDEB, SALDFINCRED
                FROM planodecontas
                WHERE UPPER(TRIM(TIPODECONTA)) = 'A'
                  AND TRIM(CODIGODECLASSIFICACAO) LIKE '4%'
                ORDER BY CODIGODECLASSIFICACAO
                """;
        String sqlInsert = """
                INSERT INTO Lancamaux (
                    clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                    valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                    nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return new ResultadoEncerramento(
                        false, 304, "Não foi possível conectar ao banco H2.",
                        ZERO_MOEDA, ZERO_MOEDA, ZERO_MOEDA, "", ZERO_MOEDA, 0);
            }

            List<LancamentosDados> lancamentosGerados = new ArrayList<>();
            long seqClave = 0L;
            BigDecimal totalDebGrupo5 = ZERO_MOEDA;
            BigDecimal totalCredGrupo5 = ZERO_MOEDA;
            BigDecimal totalDespesas = ZERO_MOEDA;
            BigDecimal totalReceitas = ZERO_MOEDA;

            // 1) Encerramento das contas de DESPESA (Grupo 3)
            try (PreparedStatement ps = conn.prepareStatement(sqlGrupo3);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    BigDecimal saldoDeb  = normalizarValor(rs.getBigDecimal("SALDFINDEB"));
                    BigDecimal saldoCred = normalizarValor(rs.getBigDecimal("SALDFINCRED"));
                    if (saldoDeb.compareTo(BigDecimal.ZERO) > 0 && saldoCred.compareTo(BigDecimal.ZERO) > 0) {
                        return new ResultadoEncerramento(
                                false, 511, textoDeErro(511),
                                ZERO_MOEDA, ZERO_MOEDA, ZERO_MOEDA, "", ZERO_MOEDA, 0);
                    }
                    if (saldoDeb.compareTo(BigDecimal.ZERO) < 0 || saldoCred.compareTo(BigDecimal.ZERO) < 0) {
                        return new ResultadoEncerramento(
                                false, 512, textoDeErro(512),
                                ZERO_MOEDA, ZERO_MOEDA, ZERO_MOEDA, "", ZERO_MOEDA, 0);
                    }
                    if (saldoDeb.compareTo(BigDecimal.ZERO) == 0 && saldoCred.compareTo(BigDecimal.ZERO) == 0) {
                        continue;
                    }

                    int codRedConta     = rs.getInt("codigoreduzido");
                    String codLongConta = limpar(rs.getString("CODIGODECLASSIFICACAO"));
                    String nomeConta    = limpar(rs.getString("NOMEDACONTA"));

                    seqClave++;
                    if (saldoDeb.compareTo(BigDecimal.ZERO) > 0) {
                        // Despesa com saldo devedor: Debita Grupo 5 / Credita Despesa (Grupo 3)
                        lancamentosGerados.add(new LancamentosDados(
                                seqClave, dataBanco,
                                codRedEnc, codLongEncLimpo,
                                codRedConta, codLongConta,
                                saldoDeb, saldoDeb,
                                0, complFinal, 0L,
                                nomeEncLimpo, nomeConta, "-",
                                ULancamentos.formatarValorPartida(saldoDeb)));
                        totalDebGrupo5 = totalDebGrupo5.add(saldoDeb);
                        totalDespesas  = totalDespesas.add(saldoDeb);
                    } else {
                        // Despesa com saldo credor (estorno): Debita Despesa / Credita Grupo 5
                        lancamentosGerados.add(new LancamentosDados(
                                seqClave, dataBanco,
                                codRedConta, codLongConta,
                                codRedEnc, codLongEncLimpo,
                                saldoCred, saldoCred,
                                0, complFinal, 0L,
                                nomeConta, nomeEncLimpo, "-",
                                ULancamentos.formatarValorPartida(saldoCred)));
                        totalCredGrupo5 = totalCredGrupo5.add(saldoCred);
                        totalDespesas   = totalDespesas.subtract(saldoCred);
                    }
                }
            }

            // 2) Encerramento das contas de RECEITA (Grupo 4)
            try (PreparedStatement ps = conn.prepareStatement(sqlGrupo4);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    BigDecimal saldoDeb  = normalizarValor(rs.getBigDecimal("SALDFINDEB"));
                    BigDecimal saldoCred = normalizarValor(rs.getBigDecimal("SALDFINCRED"));
                    if (saldoDeb.compareTo(BigDecimal.ZERO) > 0 && saldoCred.compareTo(BigDecimal.ZERO) > 0) {
                        return new ResultadoEncerramento(
                                false, 511, textoDeErro(511),
                                ZERO_MOEDA, ZERO_MOEDA, ZERO_MOEDA, "", ZERO_MOEDA, 0);
                    }
                    if (saldoDeb.compareTo(BigDecimal.ZERO) < 0 || saldoCred.compareTo(BigDecimal.ZERO) < 0) {
                        return new ResultadoEncerramento(
                                false, 512, textoDeErro(512),
                                ZERO_MOEDA, ZERO_MOEDA, ZERO_MOEDA, "", ZERO_MOEDA, 0);
                    }
                    if (saldoDeb.compareTo(BigDecimal.ZERO) == 0 && saldoCred.compareTo(BigDecimal.ZERO) == 0) {
                        continue;
                    }

                    int codRedConta     = rs.getInt("codigoreduzido");
                    String codLongConta = limpar(rs.getString("CODIGODECLASSIFICACAO"));
                    String nomeConta    = limpar(rs.getString("NOMEDACONTA"));

                    seqClave++;
                    if (saldoCred.compareTo(BigDecimal.ZERO) > 0) {
                        // Receita com saldo credor: Debita Receita (Grupo 4) / Credita Grupo 5
                        lancamentosGerados.add(new LancamentosDados(
                                seqClave, dataBanco,
                                codRedConta, codLongConta,
                                codRedEnc, codLongEncLimpo,
                                saldoCred, saldoCred,
                                0, complFinal, 0L,
                                nomeConta, nomeEncLimpo, "-",
                                ULancamentos.formatarValorPartida(saldoCred)));
                        totalCredGrupo5 = totalCredGrupo5.add(saldoCred);
                        totalReceitas   = totalReceitas.add(saldoCred);
                    } else {
                        // Receita com saldo devedor (dedução): Debita Grupo 5 / Credita Receita
                        lancamentosGerados.add(new LancamentosDados(
                                seqClave, dataBanco,
                                codRedEnc, codLongEncLimpo,
                                codRedConta, codLongConta,
                                saldoDeb, saldoDeb,
                                0, complFinal, 0L,
                                nomeEncLimpo, nomeConta, "-",
                                ULancamentos.formatarValorPartida(saldoDeb)));
                        totalDebGrupo5 = totalDebGrupo5.add(saldoDeb);
                        totalReceitas  = totalReceitas.subtract(saldoDeb);
                    }
                }
            }

            if (lancamentosGerados.isEmpty()) {
                return new ResultadoEncerramento(
                        false, 503,
                        "Não há contas analíticas de Despesa (Grupo 3) ou Receita (Grupo 4) com saldo final diferente de zero no Plano de Contas.",
                        ZERO_MOEDA, ZERO_MOEDA, ZERO_MOEDA, "ZERO", ZERO_MOEDA, 0);
            }

            totalDebGrupo5  = totalDebGrupo5.setScale(2, RoundingMode.HALF_UP);
            totalCredGrupo5 = totalCredGrupo5.setScale(2, RoundingMode.HALF_UP);
            totalDespesas   = totalDespesas.setScale(2, RoundingMode.HALF_UP);
            totalReceitas   = totalReceitas.setScale(2, RoundingMode.HALF_UP);

            // 3) Apuração do saldo da Conta de Encerramento (Grupo 5) e transferência para o Patrimônio Líquido
            // Diferença (Crédito - Débito): > 0 => Saldo CREDOR (Lucro); < 0 => Saldo DEVEDOR (Prejuízo)
            BigDecimal saldoCredorGrupo5 = totalCredGrupo5.subtract(totalDebGrupo5).setScale(2, RoundingMode.HALF_UP);
            BigDecimal saldoAbsGrupo5    = saldoCredorGrupo5.abs().setScale(2, RoundingMode.HALF_UP);
            String natureza;
            BigDecimal saldoFinalGrupo5AposPL = ZERO_MOEDA;

            if (saldoCredorGrupo5.compareTo(BigDecimal.ZERO) > 0) {
                natureza = "CREDOR";
                if (codRedPL > 0 && !codLongPLLimpo.isEmpty() && !nomePLLimpo.isEmpty()) {
                    // Saldo CREDOR na conta Grupo 5: Debita Grupo 5 / Credita Patrimônio Líquido
                    seqClave++;
                    lancamentosGerados.add(new LancamentosDados(
                            seqClave, dataBanco,
                            codRedEnc, codLongEncLimpo,
                            codRedPL, codLongPLLimpo,
                            saldoAbsGrupo5, saldoAbsGrupo5,
                            0, complFinal, 0L,
                            nomeEncLimpo, nomePLLimpo, "-",
                            ULancamentos.formatarValorPartida(saldoAbsGrupo5)));
                    totalDebGrupo5 = totalDebGrupo5.add(saldoAbsGrupo5);
                } else {
                    saldoFinalGrupo5AposPL = totalDebGrupo5.subtract(totalCredGrupo5).setScale(2, RoundingMode.HALF_UP);
                }
            } else if (saldoCredorGrupo5.compareTo(BigDecimal.ZERO) < 0) {
                natureza = "DEVEDOR";
                if (codRedPL > 0 && !codLongPLLimpo.isEmpty() && !nomePLLimpo.isEmpty()) {
                    // Saldo DEVEDOR na conta Grupo 5: Debita Patrimônio Líquido / Credita Grupo 5
                    seqClave++;
                    lancamentosGerados.add(new LancamentosDados(
                            seqClave, dataBanco,
                            codRedPL, codLongPLLimpo,
                            codRedEnc, codLongEncLimpo,
                            saldoAbsGrupo5, saldoAbsGrupo5,
                            0, complFinal, 0L,
                            nomePLLimpo, nomeEncLimpo, "-",
                            ULancamentos.formatarValorPartida(saldoAbsGrupo5)));
                    totalCredGrupo5 = totalCredGrupo5.add(saldoAbsGrupo5);
                } else {
                    saldoFinalGrupo5AposPL = totalDebGrupo5.subtract(totalCredGrupo5).setScale(2, RoundingMode.HALF_UP);
                }
            } else {
                natureza = "ZERO";
            }

            if (codRedPL > 0 && !codLongPLLimpo.isEmpty() && !nomePLLimpo.isEmpty()) {
                saldoFinalGrupo5AposPL = totalDebGrupo5.subtract(totalCredGrupo5).setScale(2, RoundingMode.HALF_UP);
            }

            // 4) Grava todos os lançamentos em Lancamaux de forma atômica (esvazia + insere)
            boolean autoCommitAnterior = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement psDel = conn.prepareStatement("DELETE FROM Lancamaux")) {
                    psDel.executeUpdate();
                }
                try (PreparedStatement psIns = conn.prepareStatement(sqlInsert)) {
                    for (LancamentosDados lanc : lancamentosGerados) {
                        preencherStatementInsert(psIns, lanc, dataBanco);
                        psIns.addBatch();
                    }
                    psIns.executeBatch();
                }
                conn.commit();
            } catch (SQLException ex) {
                conn.rollback();
                return new ResultadoEncerramento(
                        false, 304, "Erro ao gravar lançamentos de encerramento em Lancamaux: " + ex.getMessage(),
                        ZERO_MOEDA, ZERO_MOEDA, ZERO_MOEDA, "", ZERO_MOEDA, 0);
            } finally {
                conn.setAutoCommit(autoCommitAnterior);
            }

            return new ResultadoEncerramento(
                    true,
                    0,
                    "Encerramento gerado com sucesso em Lancamaux (" + lancamentosGerados.size() + " lançamentos).",
                    totalDespesas,
                    totalReceitas,
                    saldoAbsGrupo5,
                    natureza,
                    saldoFinalGrupo5AposPL,
                    lancamentosGerados.size());

        } catch (SQLException e) {
            System.err.println("Erro ao gerar encerramento em Lancamaux: " + e.getMessage());
            return new ResultadoEncerramento(
                    false, 304, "Erro de conexão ao gerar encerramento: " + e.getMessage(),
                    ZERO_MOEDA, ZERO_MOEDA, ZERO_MOEDA, "", ZERO_MOEDA, 0);
        }
    }

    /**
     * Assinatura legada preservada por compatibilidade (sem conta de Patrimônio Líquido).
     */
    public int gerarLancamentosDeEncerramentoLancAux(
            Connection con,
            String strCodigoReduzidoEnc,
            String strCodLongEnc,
            String strNomeContEnc) {
        int codEnc = parseIntSeguro(strCodigoReduzidoEnc);
        String dataFin = new UParamVar().obterDataFinal();
        ResultadoEncerramento res = gerarEncerramentoCompletoEmLancamAux(
                codEnc, strCodLongEnc, strNomeContEnc,
                0, "", "",
                dataFin,
                "Encerramento Despesas/Receitas " + ValidadorData.formatarParaExibicao(dataFin));
        return res.sucesso() ? 0 : res.codigoErro();
    }

    public String textoDeErro(int intCodErro) {
        return switch (intCodErro) {
            case 300 -> "300. Registro não encontrado em Lancamaux.";
            case 304 -> "304. Erro ao acessar ou gravar na tabela Lancamaux.";
            case 306 -> "306. Data inválida ou fora do Período Contábil.";
            case 503 -> "503. A tabela Lancamaux está vazia.";
            case 511 -> "511. Saldo Devedor e Credor simultaneamente maiores que zero.";
            case 512 -> "512. Saldo negativo detectado no Plano de Contas.";
            case 513 -> "513. Dados da conta de encerramento incompletos.";
            case 518 -> "518. Todos os registros de Lancamaux estão marcados como excluídos logicamente.";
            case 519 -> "519. Há mais de um CNPF (Não Primeira Fórmula) em Lancamaux.";
            case 520 -> "520. Há mais de uma data diferente em Lancamaux.";
            case 521 -> "521. Há registro com CNPF igual a zero em Lancamaux.";
            case 522 -> "522. Há claves repetidas em Lancamaux.";
            default  -> "Código de erro: " + intCodErro;
        };
    }

    // ==================== Auxiliares Privados ====================

    private static LancamentosDados mapearRegistro(ResultSet rs) throws SQLException {
        return new LancamentosDados(
                rs.getLong("clave"),
                limpar(rs.getString("datalancam")),
                rs.getInt("debitoreduzido"),
                limpar(rs.getString("debitolongo")),
                rs.getInt("creditoreduzido"),
                limpar(rs.getString("creditolongo")),
                normalizarValor(rs.getBigDecimal("valordebito")),
                normalizarValor(rs.getBigDecimal("valorcredito")),
                rs.getInt("codigohistorico"),
                limpar(rs.getString("complemento")),
                rs.getLong("naoprimeiraformula"),
                limpar(rs.getString("nomecontadebito")),
                limpar(rs.getString("nomecontacredito")),
                limpar(rs.getString("textocodigohistorio")),
                limpar(rs.getString("valorpartida"))
        );
    }

    private static void preencherStatementInsert(
            PreparedStatement ps, LancamentosDados dados, String dataBanco) throws SQLException {
        ps.setLong(1, dados.getClave());
        ps.setString(2, dataBanco);
        ps.setInt(3, dados.getDebitoreduzido());
        ps.setString(4, truncar(dados.getDebitolongo(), 20));
        ps.setInt(5, dados.getCreditoreduzido());
        ps.setString(6, truncar(dados.getCreditolongo(), 20));
        ps.setBigDecimal(7, normalizarValor(dados.getValordebito()));
        ps.setBigDecimal(8, normalizarValor(dados.getValorcredito()));
        ps.setInt(9, dados.getCodigohistorico());
        ps.setString(10, truncar(dados.getComplemento(), 70));
        ps.setLong(11, dados.getNaoprimeiraformula());
        ps.setString(12, truncar(dados.getNomecontadebito(), 40));
        ps.setString(13, truncar(dados.getNomecontacredito(), 40));
        ps.setString(14, truncar(dados.getTextocodigohistorio(), 60));
        ps.setString(15, truncar(dados.getValorpartida(), 20));
    }

    private static void preencherStatementUpdate(
            PreparedStatement ps, LancamentosDados dados, String dataBanco) throws SQLException {
        ps.setString(1, dataBanco);
        ps.setInt(2, dados.getDebitoreduzido());
        ps.setString(3, truncar(dados.getDebitolongo(), 20));
        ps.setInt(4, dados.getCreditoreduzido());
        ps.setString(5, truncar(dados.getCreditolongo(), 20));
        ps.setBigDecimal(6, normalizarValor(dados.getValordebito()));
        ps.setBigDecimal(7, normalizarValor(dados.getValorcredito()));
        ps.setInt(8, dados.getCodigohistorico());
        ps.setString(9, truncar(dados.getComplemento(), 70));
        ps.setLong(10, dados.getNaoprimeiraformula());
        ps.setString(11, truncar(dados.getNomecontadebito(), 40));
        ps.setString(12, truncar(dados.getNomecontacredito(), 40));
        ps.setString(13, truncar(dados.getTextocodigohistorio(), 60));
        ps.setString(14, truncar(dados.getValorpartida(), 20));
        ps.setLong(15, dados.getClave());
    }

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
                    ? ZERO_MOEDA
                    : new BigDecimal(t).setScale(2, RoundingMode.HALF_UP);
        } catch (NumberFormatException e) {
            return ZERO_MOEDA;
        }
    }

    private static BigDecimal normalizarValor(BigDecimal v) {
        return (v == null ? BigDecimal.ZERO : v).setScale(2, RoundingMode.HALF_UP);
    }

    private static String limpar(String s) {
        return s == null ? "" : s.trim();
    }

    private static String truncar(String s, int max) {
        String limpo = limpar(s);
        return limpo.length() > max ? limpo.substring(0, max) : limpo;
    }
}
