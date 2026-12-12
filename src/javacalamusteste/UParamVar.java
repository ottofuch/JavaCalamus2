package javacalamusteste;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Regras de negócio e persistência da tabela parametrosvariaveis no banco H2 (Calamus).
 * Todas as datas são armazenadas e manipuladas como VARCHAR(8) no formato AAAAMMDD.
 */
public class UParamVar {

    // ==================== Validações de Negócio ====================

    /**
     * Valida a máscara contábil segundo as regras oficiais do Calamus 2:
     * obrigatória, até 20 caracteres, composta apenas por dígitos (0-9) e ponto (.),
     * sem ponto no início ou no fim e sem dois pontos consecutivos (..).
     *
     * @return mensagem de erro em português, ou null se válida
     */
    public static String validarMascara(String mascara) {
        if (mascara == null || mascara.isBlank()) {
            return "A máscara do plano de contas é obrigatória.";
        }
        String m = mascara.trim();
        if (m.length() > 20) {
            return "A máscara não pode exceder 20 caracteres.";
        }
        if (m.startsWith(".")) {
            return "A máscara não pode começar com ponto (.).";
        }
        if (m.endsWith(".")) {
            return "A máscara não pode terminar com ponto (.).";
        }
        if (m.contains("..")) {
            return "A máscara não pode conter dois pontos consecutivos (..).";
        }
        if (!m.matches("[0-9.]+")) {
            return "A máscara deve conter apenas dígitos (0-9) e pontos (.), ex.: 9.99.99.999.";
        }
        return null;
    }

    /**
     * Valida os campos de Parâmetros Variáveis (máscara + período contábil).
     *
     * @param mascara               texto da máscara
     * @param validarFormatoMascara true ao incluir ou ao alterar a máscara; false quando
     *                              a máscara permanece bloqueada/inalterada no exercício
     * @param dataInicioInput       data de início digitada pelo usuário
     * @param dataFimInput          data de fim digitada pelo usuário
     * @return lista de mensagens de erro (vazia se tudo válido)
     */
    public static List<String> validarParametrosVariaveis(
            String mascara,
            boolean validarFormatoMascara,
            String dataInicioInput,
            String dataFimInput) {

        List<String> erros = new ArrayList<>();

        if (validarFormatoMascara) {
            String erroMascara = validarMascara(mascara);
            if (erroMascara != null) {
                erros.add(erroMascara);
            }
        } else if (mascara == null || mascara.isBlank()) {
            erros.add("A máscara do plano de contas é obrigatória.");
        }

        String erroInicio = ValidadorData.obterMensagemErroData(dataInicioInput, "Início do Período");
        if (erroInicio != null) {
            erros.add(erroInicio);
        }

        String erroFim = ValidadorData.obterMensagemErroData(dataFimInput, "Fim do Período");
        if (erroFim != null) {
            erros.add(erroFim);
        }

        if (erroInicio == null && erroFim == null
                && !ValidadorData.isPeriodoValido(dataInicioInput, dataFimInput)) {
            erros.add("O Início do Período deve ser menor ou igual ao Fim do Período.");
        }

        return erros;
    }

    // ==================== Verificações Estruturais no H2 ====================

    /**
     * Verifica se existem registros em planodecontas, lancamentos ou Lancamaux.
     * Usado para impedir alteração direta da máscara dentro de um exercício ativo.
     */
    public boolean existemMovimentosOuContasAtivas() {
        int contas = SelectApp.contarRegistros("planodecontas");
        int lanc = SelectApp.contarRegistros("lancamentos");
        int lancAux = SelectApp.contarRegistros("Lancamaux");
        return contas > 0 || lanc > 0 || lancAux > 0;
    }

    public long contarLinhasTabelaParamVar() {
        return contarLinhasTabelaParamVar(null);
    }

    public long contarLinhasTabelaParamVar(Connection con) {
        String sql = "SELECT COUNT(*) FROM parametrosvariaveis";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 0;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao contar registros em parametrosvariaveis: " + e.getMessage());
            return 0;
        }
    }

    /**
     * Busca o registro único de parametrosvariaveis no banco H2.
     */
    public ParamVarData buscarParametrosVariaveis() {
        String sql = """
                SELECT mascara, ultimaconta, ultimohistorico, ultimaclave,
                       periodocontabilinicio, periodocontabilfim
                FROM parametrosvariaveis
                FETCH FIRST 1 ROW ONLY
                """;
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return null;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new ParamVarData(
                            limpar(rs.getString("mascara")),
                            rs.getInt("ultimaconta"),
                            rs.getInt("ultimohistorico"),
                            rs.getInt("ultimaclave"),
                            limpar(rs.getString("periodocontabilinicio")),
                            limpar(rs.getString("periodocontabilfim"))
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar parametrosvariaveis: " + e.getMessage());
        }
        return null;
    }

    /**
     * Inclui o registro inicial em parametrosvariaveis mantendo os campos legados
     * (ultimaconta, ultimohistorico, ultimaclave) preenchidos com 0 para compatibilidade.
     */
    public int incluirParametrosVariaveis(
            String mascara,
            String dataInicioAAAAMMDD,
            String dataFimAAAAMMDD) {

        if (contarLinhasTabelaParamVar() >= 1) {
            return 705;
        }

        String inicio = ValidadorData.paraAAAAMMDD(dataInicioAAAAMMDD);
        String fim = ValidadorData.paraAAAAMMDD(dataFimAAAAMMDD);
        if (inicio == null || fim == null || !ValidadorData.isPeriodoValido(inicio, fim)) {
            return 706;
        }

        String sql = """
                INSERT INTO parametrosvariaveis (
                    mascara, ultimaconta, ultimohistorico, ultimaclave,
                    periodocontabilinicio, periodocontabilfim
                ) VALUES (?, 0, 0, 0, ?, ?)
                """;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 704;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, limpar(mascara));
                ps.setString(2, inicio);
                ps.setString(3, fim);
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao incluir parametrosvariaveis: " + e.getMessage());
            return 704;
        }
    }

    /**
     * Atualiza parametrosvariaveis no H2 preservando os campos legados
     * (ultimaconta, ultimohistorico, ultimaclave). A máscara só é atualizada quando
     * explicitamente permitido (atualizarMascara == true).
     */
    public int alterarParametrosVariaveis(
            String mascara,
            boolean atualizarMascara,
            String dataInicioAAAAMMDD,
            String dataFimAAAAMMDD) {

        if (contarLinhasTabelaParamVar() < 1) {
            return 700;
        }

        String inicio = ValidadorData.paraAAAAMMDD(dataInicioAAAAMMDD);
        String fim = ValidadorData.paraAAAAMMDD(dataFimAAAAMMDD);
        if (inicio == null || fim == null || !ValidadorData.isPeriodoValido(inicio, fim)) {
            return 706;
        }

        String sql = atualizarMascara
                ? """
                  UPDATE parametrosvariaveis
                  SET mascara = ?, periodocontabilinicio = ?, periodocontabilfim = ?
                  """
                : """
                  UPDATE parametrosvariaveis
                  SET periodocontabilinicio = ?, periodocontabilfim = ?
                  """;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 704;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                if (atualizarMascara) {
                    ps.setString(1, limpar(mascara));
                    ps.setString(2, inicio);
                    ps.setString(3, fim);
                } else {
                    ps.setString(1, inicio);
                    ps.setString(2, fim);
                }
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao alterar parametrosvariaveis: " + e.getMessage());
            return 704;
        }
    }

    // ==================== Métodos de Consulta Compatíveis com Módulos Legados ====================

    public String obterMascara() {
        return obterMascara(null);
    }

    public String obterMascara(Connection con) {
        ParamVarData dados = buscarParametrosVariaveis();
        return dados == null ? "" : dados.getMascara();
    }

    public String obterDataInicial() {
        return obterDataInicial(null);
    }

    public String obterDataInicial(Connection con) {
        ParamVarData dados = buscarParametrosVariaveis();
        return dados == null ? "" : dados.getPERIODOCONTABILINICIO();
    }

    public String obterDataFinal() {
        return obterDataFinal(null);
    }

    public String obterDataFinal(Connection con) {
        ParamVarData dados = buscarParametrosVariaveis();
        return dados == null ? "" : dados.getPERIODOCONTABILFIM();
    }

    public int alterarMascara(Connection con, String strMascara) {
        String erro = validarMascara(strMascara);
        if (erro != null) {
            return verificacaoBasicaDaMascara(strMascara);
        }
        String sql = "UPDATE parametrosvariaveis SET mascara = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 704;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, limpar(strMascara));
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao alterar máscara: " + e.getMessage());
            return 704;
        }
    }

    public int incluirMascara(Connection con) {
        return incluirMascara(con, "9.99.99.999");
    }

    public int incluirMascara(Connection con, String strMascara) {
        String sql = """
                INSERT INTO parametrosvariaveis (
                    mascara, ultimaconta, ultimohistorico, ultimaclave,
                    periodocontabilinicio, periodocontabilfim
                ) VALUES (?, 0, 0, 0, '', '')
                """;
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 704;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, limpar(strMascara));
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao incluir máscara: " + e.getMessage());
            return 704;
        }
    }

    public int alterarDatasDoPeriodo(Connection con, String strDataInicial, String strDataFinal) {
        return alterarParametrosVariaveis(null, false, strDataInicial, strDataFinal);
    }

    public int alterarDataFimDoPeriodo(Connection con, String strDataFinalAtual, String dataFinalNova) {
        String inicio = obterDataInicial();
        return alterarParametrosVariaveis(null, false, inicio, dataFinalNova);
    }

    public int esvaziarTabelaParametrosVariaveis(Connection con) {
        String sql = "DELETE FROM parametrosvariaveis";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 704;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.executeUpdate();
                return 0;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao esvaziar parametrosvariaveis: " + e.getMessage());
            return 704;
        }
    }

    // ==================== Validação de Período Contábil ====================

    public boolean bolVerificarSeDataEmPeriodo(Connection con, String strDataAVerificar) {
        String inicio = obterDataInicial();
        String fim = obterDataFinal();
        return bolVerificarSeDataEmPeriodo(strDataAVerificar, inicio, fim);
    }

    public boolean bolVerificarSeDataEmPeriodo(
            Connection con, String strDataAVerificar, String strDataInicio, String strDataFim) {
        return bolVerificarSeDataEmPeriodo(strDataAVerificar, strDataInicio, strDataFim);
    }

    public boolean bolVerificarSeDataEmPeriodo(
            String strDataAVerificar, String strDataInicio, String strDataFim) {
        return ValidadorData.isDataDentroDoPeriodo(strDataAVerificar, strDataInicio, strDataFim);
    }

    // ==================== Batimento de Código Contábil Contra Máscara ====================

    public int verificacaoBasicaDaMascara(String strMascara) {
        if (strMascara == null || strMascara.isBlank()) {
            return 4;
        }
        String m = strMascara.trim();
        if (m.length() > 20) {
            return 3;
        }
        if (m.startsWith(".")) {
            return 1;
        }
        if (m.endsWith(".")) {
            return 2;
        }
        if (m.contains("..")) {
            return 5;
        }
        return 0;
    }

    public int batimentoContraMascara(String strCodClassif, String strMascara) {
        String cod = limpar(strCodClassif);
        String masc = limpar(strMascara);

        int erroBasico = verificacaoBasicaDaMascara(cod);
        if (erroBasico > 0) {
            return erroBasico;
        }
        if (cod.length() > masc.length()) {
            return 12;
        }
        if (!cod.matches("[0-9.]+")) {
            return 7;
        }

        // Verifica alinhamento dos pontos em todas as posições do código
        for (int i = 0; i < cod.length(); i++) {
            boolean pontoCod = cod.charAt(i) == '.';
            boolean pontoMasc = masc.charAt(i) == '.';
            if (pontoCod != pontoMasc) {
                return 12;
            }
        }

        // Se o código é mais curto que a máscara, o próximo caractere na máscara precisa ser '.'
        // (garante que o último grupo informado está completo no grau correspondente)
        if (cod.length() < masc.length() && masc.charAt(cod.length()) != '.') {
            return 12;
        }

        return 0;
    }

    public int batimentoParcialContraMascara(String strCodClassif, String strMascara) {
        String cod = limpar(strCodClassif);
        String masc = limpar(strMascara);

        int erroBasico = verificacaoBasicaDaMascara(cod);
        if (erroBasico > 0) {
            return erroBasico;
        }
        if (cod.length() > masc.length()) {
            return 12;
        }
        if (!cod.matches("[0-9.]+")) {
            return 7;
        }

        for (int i = 0; i < cod.length(); i++) {
            boolean pontoCod = cod.charAt(i) == '.';
            boolean pontoMasc = masc.charAt(i) == '.';
            if (pontoCod != pontoMasc) {
                return 12;
            }
        }
        return 0;
    }

    public int confereMascara(String strCodClassif) {
        return batimentoContraMascara(strCodClassif, obterMascara());
    }

    public String determinarTipoDeConta(Connection con, String strCodContabil) {
        return determinarTipoDeConta(strCodContabil);
    }

    /**
     * Determina o tipo da conta conforme a quantidade de grupos em relação à máscara:
     * "R" (Raiz - 0 pontos), "A" (Analítica - último grau), "T" (Sintética/Totalizadora intermediária),
     * ou "#" se código em branco.
     */
    public String determinarTipoDeConta(String strCodContabil) {
        String cod = limpar(strCodContabil);
        if (cod.isEmpty()) {
            return "#";
        }
        String mascara = obterMascara();
        long pontosMascara = mascara.chars().filter(ch -> ch == '.').count();
        long pontosCodigo = cod.chars().filter(ch -> ch == '.').count();

        if (pontosCodigo == 0) {
            return "R";
        }
        return (pontosCodigo == pontosMascara) ? "A" : "T";
    }

    public String textoDeErro(int intCodErro) {
        return switch (intCodErro) {
            case 1   -> "1. A máscara ou o código contábil não pode começar com um ponto.";
            case 2   -> "2. A máscara ou o código contábil não pode terminar com um ponto.";
            case 3   -> "3. O comprimento da máscara ou código contábil não pode exceder 20 caracteres.";
            case 4   -> "4. A máscara ou código contábil não pode ficar em branco.";
            case 5   -> "5. Não pode haver dois pontos consecutivos (..).";
            case 7   -> "7. Apenas dígitos de 0 a 9 e pontos são permitidos no código contábil.";
            case 12  -> "12. O código contábil não está em conformidade com a máscara.";
            case 700 -> "700. A tabela ParametrosVariaveis está vazia.";
            case 704 -> "704. Erro ao acessar ou gravar os parâmetros variáveis.";
            case 705 -> "705. A tabela ParametrosVariaveis já possui um registro cadastrado.";
            case 706 -> "706. Período contábil inválido: verifique as datas (início deve ser <= fim).";
            default  -> "Código de erro: " + intCodErro;
        };
    }

    // ==================== Exportação / Importação (ParamVar.txt) ====================

    public int exportarParametrosVariaveis(Connection con) {
        ParamVarData d = buscarParametrosVariaveis();
        if (d == null) {
            return 700;
        }
        String inicioExib = ValidadorData.formatarParaExibicao(d.getPERIODOCONTABILINICIO());
        String fimExib = ValidadorData.formatarParaExibicao(d.getPERIODOCONTABILFIM());
        String linha = "\" "
                + d.getMascara()          + "^"
                + d.getULTIMACONTA()      + "^"
                + d.getULTIMOHISTORICO()  + "^"
                + d.getULTIMACLAVE()      + "^"
                + inicioExib              + "^"
                + fimExib
                + "\"\n";

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("ParamVar.txt", StandardCharsets.UTF_8))) {
            writer.write(linha);
            return 0;
        } catch (IOException e) {
            System.err.println("Erro ao gravar arquivo ParamVar.txt: " + e.getMessage());
            return 704;
        }
    }

    public int importarParametrosVariaveis(Connection con) {
        String sql = """
                INSERT INTO parametrosvariaveis (
                    mascara, ultimaconta, ultimohistorico, ultimaclave,
                    periodocontabilinicio, periodocontabilfim
                ) VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (BufferedReader reader = new BufferedReader(
                     new FileReader("ParamVar.txt", StandardCharsets.UTF_8));
             Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 704;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                String linha;
                while ((linha = reader.readLine()) != null) {
                    String limpa = linha.replace("\"", "").trim();
                    if (limpa.isEmpty()) {
                        continue;
                    }
                    String[] partes = limpa.split("\\^", -1);
                    String mascara = obterParte(partes, 0);
                    int ultimaConta = parseIntSeguro(obterParte(partes, 1));
                    int ultimoHist = parseIntSeguro(obterParte(partes, 2));
                    int ultimaClave = parseIntSeguro(obterParte(partes, 3));
                    String inicio = ValidadorData.paraAAAAMMDD(obterParte(partes, 4));
                    String fim = ValidadorData.paraAAAAMMDD(obterParte(partes, 5));

                    if (inicio == null || fim == null) {
                        return 706;
                    }
                    ps.setString(1, mascara);
                    ps.setInt(2, ultimaConta);
                    ps.setInt(3, ultimoHist);
                    ps.setInt(4, ultimaClave);
                    ps.setString(5, inicio);
                    ps.setString(6, fim);
                    ps.executeUpdate();
                }
            }
            return 0;
        } catch (IOException | SQLException e) {
            System.err.println("Erro ao importar ParamVar.txt: " + e.getMessage());
            return 704;
        }
    }

    private static String obterParte(String[] partes, int indice) {
        return indice < partes.length ? limpar(partes[indice]) : "";
    }

    private static int parseIntSeguro(String valor) {
        try {
            return valor.isEmpty() ? 0 : Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static String limpar(String valor) {
        return valor == null ? "" : valor.trim();
    }
}
