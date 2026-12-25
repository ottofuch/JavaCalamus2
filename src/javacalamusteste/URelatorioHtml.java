package javacalamusteste;

import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Insets;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.swing.JTextField;

/**
 * Utilitário central da Etapa 12 para geração de relatórios contábeis em HTML UTF-8
 * otimizados para papel A4 em impressoras jato de tinta e laser (Windows, Linux e macOS),
 * sem dependência de bibliotecas externas nem de impressoras matriciais.
 *
 * Todo acesso ao H2 é feito via {@link SelectApp} com {@link PreparedStatement} e try-with-resources;
 * todos os cálculos monetários utilizam {@link BigDecimal}; todas as datas passam por {@link ValidadorData}.
 */
public final class URelatorioHtml {

    public static final Path PASTA_RELATORIOS = Path.of("relatorios");
    public static final BigDecimal ZERO = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

    private URelatorioHtml() {
    }

    // ==================== Records de Dados ====================

    public record CabecalhoEmpresa(
            String nomeEmpresa,
            String endereco,
            String cep,
            String cidade,
            String estado,
            String cgc,
            String inscricaoEstadual,
            String inscricaoMunicipal,
            String juntaComercial,
            String periodoInicio,
            String periodoFim,
            String mascara) {
    }

    public record PeriodoReferencia(String dataInicialAAAAMMDD, String dataFinalAAAAMMDD) {
    }

    public record LinhaApuracaoConta(
            int codigoReduzido,
            String tipoDeConta,
            String codigoClassificacao,
            String nomeDaConta,
            int grau,
            BigDecimal saldoInicial,
            BigDecimal movDebito,
            BigDecimal movCredito,
            BigDecimal saldoFinal) {

        public boolean isTodosValoresZero() {
            return saldoInicial.compareTo(BigDecimal.ZERO) == 0
                    && movDebito.compareTo(BigDecimal.ZERO) == 0
                    && movCredito.compareTo(BigDecimal.ZERO) == 0
                    && saldoFinal.compareTo(BigDecimal.ZERO) == 0;
        }

        public boolean isAnalitica() {
            return "A".equalsIgnoreCase(tipoDeConta);
        }
    }

    // ==================== Carregamento de Cabeçalho e Período (H2) ====================

    public static CabecalhoEmpresa carregarCabecalhoEmpresa() throws SQLException {
        String nomeEmpresa = "";
        String endereco = "";
        String cep = "";
        String cidade = "";
        String estado = "";
        String cgc = "";
        String ie = "";
        String im = "";
        String junta = "";
        String periodoInicio = "";
        String periodoFim = "";
        String mascara = "";

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2 (" + SelectApp.DB_URL + ").");
            }

            String sqlFix = """
                    SELECT nomeempresa, endereco, cep, cidade, Estado, CGC,
                           inscricaoestadual, inscricaomunicipal, juntacomercial
                    FROM parametrosfixos
                    FETCH FIRST 1 ROW ONLY
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sqlFix);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    nomeEmpresa = limpar(rs.getString("nomeempresa"));
                    endereco = limpar(rs.getString("endereco"));
                    cep = limpar(rs.getString("cep"));
                    cidade = limpar(rs.getString("cidade"));
                    estado = limpar(rs.getString("Estado"));
                    cgc = limpar(rs.getString("CGC"));
                    ie = limpar(rs.getString("inscricaoestadual"));
                    im = limpar(rs.getString("inscricaomunicipal"));
                    junta = limpar(rs.getString("juntacomercial"));
                }
            }

            String sqlVar = """
                    SELECT mascara, periodocontabilinicio, periodocontabilfim
                    FROM parametrosvariaveis
                    FETCH FIRST 1 ROW ONLY
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sqlVar);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    mascara = limpar(rs.getString("mascara"));
                    periodoInicio = limpar(rs.getString("periodocontabilinicio"));
                    periodoFim = limpar(rs.getString("periodocontabilfim"));
                }
            }
        }

        return new CabecalhoEmpresa(
                nomeEmpresa, endereco, cep, cidade, estado, cgc,
                ie, im, junta, periodoInicio, periodoFim, mascara
        );
    }

    /**
     * Obtém o período de referência atual: prioriza DATAINIC/DATAFIN gravados em planodecontas
     * (por Gerar Novo Período) quando válidos e dentro do exercício de parametrosvariaveis;
     * caso contrário utiliza periodocontabilinicio/periodocontabilfim de parametrosvariaveis.
     */
    public static PeriodoReferencia obterPeriodoReferencia() {
        String varIni = "";
        String varFim = "";
        String planoIni = "";
        String planoFim = "";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return new PeriodoReferencia("", "");
            }

            String sqlVar = """
                    SELECT periodocontabilinicio, periodocontabilfim
                    FROM parametrosvariaveis
                    FETCH FIRST 1 ROW ONLY
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sqlVar);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    varIni = limpar(rs.getString("periodocontabilinicio"));
                    varFim = limpar(rs.getString("periodocontabilfim"));
                }
            }

            String sqlPlano = """
                    SELECT DATAINIC, DATAFIN
                    FROM planodecontas
                    WHERE DATAINIC IS NOT NULL AND TRIM(DATAINIC) <> ''
                      AND DATAFIN IS NOT NULL AND TRIM(DATAFIN) <> ''
                    FETCH FIRST 1 ROW ONLY
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sqlPlano);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    planoIni = limpar(rs.getString("DATAINIC"));
                    planoFim = limpar(rs.getString("DATAFIN"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao obter período de referência: " + e.getMessage());
        }

        if (!planoIni.isEmpty() && !planoFim.isEmpty() && ValidadorData.isPeriodoValido(planoIni, planoFim)) {
            if (varIni.isEmpty() || varFim.isEmpty()
                    || (ValidadorData.isDataDentroDoPeriodo(planoIni, varIni, varFim)
                        && ValidadorData.isDataDentroDoPeriodo(planoFim, varIni, varFim))) {
                return new PeriodoReferencia(planoIni, planoFim);
            }
        }
        return new PeriodoReferencia(varIni, varFim);
    }

    /**
     * Retorna o maior grau existente na tabela planodecontas (ou 4 como padrão).
     */
    public static int obterGrauMaximoPlanoDeContas() {
        String sql = "SELECT COALESCE(MAX(GRAU), 0) FROM planodecontas";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 4;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int max = rs.getInt(1);
                    return max > 0 ? max : 4;
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao apurar grau máximo: " + e.getMessage());
        }
        return 4;
    }

    // ==================== Motor de Apuração Contábil em BigDecimal ====================

    /**
     * Apura Saldo Anterior (datalancam < dataInicial), Movimento Débito/Crédito
     * (dataInicial <= datalancam <= dataFinal) e Saldo Atual de todas as contas do Plano de Contas
     * em BigDecimal, acumulando hierarquicamente das contas Analíticas para Sintéticas e Raízes.
     */
    public static List<LinhaApuracaoConta> calcularApuracaoContas(
            String dataInicialAAAAMMDD,
            String dataFinalAAAAMMDD) throws SQLException {

        String dataIni = normalizarData(dataInicialAAAAMMDD);
        String dataFim = normalizarData(dataFinalAAAAMMDD);
        if (dataIni == null || dataFim == null) {
            throw new IllegalArgumentException("Datas do período inválidas para apuração.");
        }

        record ContaBase(int codigoReduzido, String tipo, String classif, String nome, int grau) {
        }

        List<ContaBase> contas = new ArrayList<>();
        Map<Integer, String> redParaClassif = new HashMap<>();
        Map<String, BigDecimal> mapaSaldoIni = new HashMap<>();
        Map<String, BigDecimal> mapaMovDeb = new HashMap<>();
        Map<String, BigDecimal> mapaMovCred = new HashMap<>();

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2.");
            }

            String sqlContas = """
                    SELECT codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA, GRAU
                    FROM planodecontas
                    ORDER BY CODIGODECLASSIFICACAO, codigoreduzido
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sqlContas);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int codRed = rs.getInt("codigoreduzido");
                    String tipo = limpar(rs.getString("TIPODECONTA")).toUpperCase(Locale.ROOT);
                    String classif = limpar(rs.getString("CODIGODECLASSIFICACAO"));
                    String nome = limpar(rs.getString("NOMEDACONTA"));
                    int grau = rs.getInt("GRAU");
                    if (grau <= 0 && !classif.isEmpty()) {
                        grau = classif.split("\\.", -1).length;
                    }
                    contas.add(new ContaBase(codRed, tipo, classif, nome, grau));
                    redParaClassif.put(codRed, classif);
                    mapaSaldoIni.put(classif, ZERO);
                    mapaMovDeb.put(classif, ZERO);
                    mapaMovCred.put(classif, ZERO);
                }
            }

            // 1. Saldo Anterior: datalancam < dataIni
            String sqlDebAnt = """
                    SELECT debitoreduzido, COALESCE(SUM(valordebito), 0)
                    FROM lancamentos
                    WHERE datalancam < ? AND debitoreduzido > 0
                    GROUP BY debitoreduzido
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sqlDebAnt)) {
                ps.setString(1, dataIni);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        String cl = redParaClassif.get(rs.getInt(1));
                        if (cl != null) {
                            BigDecimal val = normalizarValor(rs.getBigDecimal(2));
                            acumularHierarquia(mapaSaldoIni, cl, val);
                        }
                    }
                }
            }

            String sqlCredAnt = """
                    SELECT creditoreduzido, COALESCE(SUM(valorcredito), 0)
                    FROM lancamentos
                    WHERE datalancam < ? AND creditoreduzido > 0
                    GROUP BY creditoreduzido
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sqlCredAnt)) {
                ps.setString(1, dataIni);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        String cl = redParaClassif.get(rs.getInt(1));
                        if (cl != null) {
                            BigDecimal val = normalizarValor(rs.getBigDecimal(2)).negate();
                            acumularHierarquia(mapaSaldoIni, cl, val);
                        }
                    }
                }
            }

            // 2. Movimento no período: dataIni <= datalancam <= dataFim
            String sqlDebMov = """
                    SELECT debitoreduzido, COALESCE(SUM(valordebito), 0)
                    FROM lancamentos
                    WHERE datalancam >= ? AND datalancam <= ? AND debitoreduzido > 0
                    GROUP BY debitoreduzido
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sqlDebMov)) {
                ps.setString(1, dataIni);
                ps.setString(2, dataFim);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        String cl = redParaClassif.get(rs.getInt(1));
                        if (cl != null) {
                            BigDecimal val = normalizarValor(rs.getBigDecimal(2));
                            acumularHierarquia(mapaMovDeb, cl, val);
                        }
                    }
                }
            }

            String sqlCredMov = """
                    SELECT creditoreduzido, COALESCE(SUM(valorcredito), 0)
                    FROM lancamentos
                    WHERE datalancam >= ? AND datalancam <= ? AND creditoreduzido > 0
                    GROUP BY creditoreduzido
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sqlCredMov)) {
                ps.setString(1, dataIni);
                ps.setString(2, dataFim);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        String cl = redParaClassif.get(rs.getInt(1));
                        if (cl != null) {
                            BigDecimal val = normalizarValor(rs.getBigDecimal(2));
                            acumularHierarquia(mapaMovCred, cl, val);
                        }
                    }
                }
            }
        }

        List<LinhaApuracaoConta> resultado = new ArrayList<>(contas.size());
        for (ContaBase c : contas) {
            BigDecimal sIni = mapaSaldoIni.getOrDefault(c.classif(), ZERO);
            BigDecimal mDeb = mapaMovDeb.getOrDefault(c.classif(), ZERO);
            BigDecimal mCred = mapaMovCred.getOrDefault(c.classif(), ZERO);
            BigDecimal sFin = sIni.add(mDeb).subtract(mCred).setScale(2, RoundingMode.HALF_UP);
            resultado.add(new LinhaApuracaoConta(
                    c.codigoReduzido(), c.tipo(), c.classif(), c.nome(), c.grau(),
                    sIni, mDeb, mCred, sFin
            ));
        }
        return resultado;
    }

    private static void acumularHierarquia(
            Map<String, BigDecimal> mapa, String classifAnalitica, BigDecimal delta) {
        if (delta == null || delta.compareTo(BigDecimal.ZERO) == 0 || classifAnalitica.isEmpty()) {
            return;
        }
        String atual = classifAnalitica;
        while (!atual.isEmpty()) {
            if (mapa.containsKey(atual)) {
                mapa.put(atual, mapa.get(atual).add(delta).setScale(2, RoundingMode.HALF_UP));
            }
            int ultimoPonto = atual.lastIndexOf('.');
            atual = (ultimoPonto > 0) ? atual.substring(0, ultimoPonto) : "";
        }
    }

    // ==================== Geração de HTML UTF-8 Otimizado para A4 ====================

    /**
     * Monta documento HTML UTF-8 completo compatível com Swing JEditorPane e navegadores modernos,
     * com @media print otimizado para papel A4 em impressoras jato de tinta e laser.
     */
    public static String montarDocumentoHtml(
            String tituloRelatorio,
            String subtitulo,
            CabecalhoEmpresa emp,
            String periodoTexto,
            boolean imprimirDataHoje,
            boolean paisagem,
            String corpoHtml) {

        String orientacao = paisagem ? "A4 landscape" : "A4 portrait";
        String dataHoje = LocalDate.now().format(ValidadorData.FORMATO_EXIBICAO);

        StringBuilder sb = new StringBuilder(4096);
        sb.append("<!DOCTYPE html>\n");
        sb.append("<html lang=\"pt-BR\">\n<head>\n");
        sb.append("<meta charset=\"UTF-8\">\n");
        sb.append("<title>").append(escaparHtml(tituloRelatorio)).append(" — Calamus 2</title>\n");
        sb.append("<style>\n");
        sb.append("@page { size: ").append(orientacao).append("; margin: 12mm 12mm 14mm 12mm; }\n");
        sb.append("body { font-family: 'Segoe UI', Arial, Helvetica, sans-serif; font-size: 11px; color: #1b2430; background-color: #ffffff; margin: 14px; }\n");
        sb.append(".cabecalho { border-bottom: 2px solid #1c385c; padding-bottom: 8px; margin-bottom: 12px; }\n");
        sb.append(".cabecalho-tabela { width: 100%; border-collapse: collapse; border: none; margin: 0; }\n");
        sb.append(".cabecalho-tabela td { border: none; padding: 1px 0; vertical-align: top; }\n");
        sb.append(".empresa-nome { font-size: 15px; font-weight: bold; color: #1c385c; }\n");
        sb.append(".empresa-info { font-size: 10px; color: #44505f; }\n");
        sb.append(".relatorio-titulo { font-size: 14px; font-weight: bold; color: #1c385c; text-align: right; }\n");
        sb.append(".relatorio-meta { font-size: 10px; color: #334155; text-align: right; }\n");
        sb.append("table.dados { width: 100%; border-collapse: collapse; margin-top: 6px; margin-bottom: 12px; }\n");
        sb.append("table.dados th { background-color: #e6eef7; color: #1c385c; font-weight: bold; border: 1px solid #b5c6da; padding: 5px 6px; text-align: left; font-size: 10px; }\n");
        sb.append("table.dados th.num, table.dados td.num { text-align: right; white-space: nowrap; font-family: 'Consolas', 'Courier New', monospace; }\n");
        sb.append("table.dados th.ctr, table.dados td.ctr { text-align: center; white-space: nowrap; }\n");
        sb.append("table.dados td { border: 1px solid #d5dfe9; padding: 4px 6px; vertical-align: top; font-size: 10px; }\n");
        sb.append("table.dados tr.par td { background-color: #f8fbff; }\n");
        sb.append("table.dados tr.raiz td { background-color: #dce8f5; font-weight: bold; color: #122844; }\n");
        sb.append("table.dados tr.sintetica td { background-color: #eff4fa; font-weight: bold; }\n");
        sb.append("table.dados tr.subtotal td { background-color: #eef3f8; font-weight: bold; border-top: 1px solid #8fa7c2; }\n");
        sb.append("table.dados tr.total td { background-color: #dce8f5; font-weight: bold; border-top: 2px solid #1c385c; color: #122844; }\n");
        sb.append(".bloco-conta { background-color: #e6eef7; border: 1px solid #9ab2cc; padding: 6px 8px; margin-top: 12px; font-weight: bold; color: #1c385c; font-size: 11px; }\n");
        sb.append(".resumo { margin-top: 8px; padding: 6px 10px; background-color: #f4f7fb; border: 1px solid #c6d4e3; font-size: 10px; }\n");
        sb.append(".rodape { margin-top: 16px; border-top: 1px solid #c6d4e3; padding-top: 4px; font-size: 9px; color: #5b6878; text-align: right; }\n");
        sb.append(".termo-pagina { padding: 14px 22px; }\n");
        sb.append(".termo-topo { width: 100%; border-collapse: collapse; border-bottom: 1px solid #1c385c; margin-bottom: 24px; }\n");
        sb.append(".termo-topo td { border: none; padding: 4px 0; font-size: 11px; font-weight: bold; color: #1c385c; }\n");
        sb.append(".termo-titulo { text-align: center; font-size: 17px; font-weight: bold; letter-spacing: 1px; margin: 22px 0 18px 0; color: #1c385c; }\n");
        sb.append(".termo-texto { font-size: 12px; line-height: 1.6; text-align: justify; margin: 14px 0 18px 0; }\n");
        sb.append(".termo-dados { width: 100%; border-collapse: collapse; margin: 12px 0 26px 0; }\n");
        sb.append(".termo-dados td { border: 1px solid #d5dfe9; padding: 5px 8px; font-size: 11px; }\n");
        sb.append(".termo-dados td.rotulo { width: 28%; font-weight: bold; background-color: #f3f7fc; color: #1c385c; }\n");
        sb.append(".termo-local { font-size: 12px; margin: 24px 0 42px 0; text-align: right; }\n");
        sb.append(".assinaturas { width: 100%; border-collapse: collapse; margin-top: 32px; }\n");
        sb.append(".assinaturas td { width: 50%; text-align: center; border: none; padding: 8px 18px; vertical-align: top; font-size: 11px; }\n");
        sb.append(".linha-assinatura { border-top: 1px solid #1b2430; padding-top: 5px; margin: 0 16px; }\n");
        sb.append("@media print {\n");
        sb.append("  body { margin: 0; padding: 0; background-color: #ffffff; }\n");
        sb.append("  .no-print { display: none; }\n");
        sb.append("  thead { display: table-header-group; }\n");
        sb.append("  tfoot { display: table-footer-group; }\n");
        sb.append("  tr { page-break-inside: avoid; break-inside: avoid; }\n");
        sb.append("  .page-break { page-break-before: always; break-before: page; }\n");
        sb.append("}\n");
        sb.append("</style>\n</head>\n<body>\n");

        if (emp != null && !tituloRelatorio.isBlank()) {
            sb.append("<div class=\"cabecalho\">\n");
            sb.append("<table class=\"cabecalho-tabela\"><tr>\n");
            sb.append("<td style=\"width:62%;\">\n");
            sb.append("<div class=\"empresa-nome\">")
                    .append(escaparHtml(emp.nomeEmpresa().isEmpty() ? "Empresa não configurada" : emp.nomeEmpresa()))
                    .append("</div>\n");
            StringBuilder linhaEnd = new StringBuilder();
            if (!emp.endereco().isEmpty()) {
                linhaEnd.append(emp.endereco());
            }
            if (!emp.cidade().isEmpty() || !emp.estado().isEmpty()) {
                if (linhaEnd.length() > 0) {
                    linhaEnd.append(" — ");
                }
                linhaEnd.append(emp.cidade());
                if (!emp.estado().isEmpty()) {
                    linhaEnd.append("/").append(emp.estado());
                }
            }
            if (!emp.cep().isEmpty()) {
                linhaEnd.append(" — CEP ").append(emp.cep());
            }
            if (linhaEnd.length() > 0) {
                sb.append("<div class=\"empresa-info\">").append(escaparHtml(linhaEnd.toString())).append("</div>\n");
            }
            if (!emp.cgc().isEmpty()) {
                sb.append("<div class=\"empresa-info\">CNPJ/CGC: ").append(escaparHtml(emp.cgc()));
                if (!emp.inscricaoEstadual().isEmpty()) {
                    sb.append(" &nbsp;|&nbsp; IE: ").append(escaparHtml(emp.inscricaoEstadual()));
                }
                sb.append("</div>\n");
            }
            sb.append("</td>\n");
            sb.append("<td style=\"width:38%;\">\n");
            sb.append("<div class=\"relatorio-titulo\">").append(escaparHtml(tituloRelatorio)).append("</div>\n");
            if (subtitulo != null && !subtitulo.isBlank()) {
                sb.append("<div class=\"relatorio-meta\">").append(escaparHtml(subtitulo)).append("</div>\n");
            }
            if (periodoTexto != null && !periodoTexto.isBlank()) {
                sb.append("<div class=\"relatorio-meta\"><b>Período:</b> ").append(escaparHtml(periodoTexto)).append("</div>\n");
            } else if (!emp.periodoInicio().isEmpty() && !emp.periodoFim().isEmpty()) {
                sb.append("<div class=\"relatorio-meta\"><b>Exercício:</b> ")
                        .append(escaparHtml(formatarDataBR(emp.periodoInicio())))
                        .append(" a ")
                        .append(escaparHtml(formatarDataBR(emp.periodoFim())))
                        .append("</div>\n");
            }
            if (imprimirDataHoje) {
                sb.append("<div class=\"relatorio-meta\">Emissão: ").append(dataHoje).append("</div>\n");
            }
            sb.append("</td>\n");
            sb.append("</tr></table>\n");
            sb.append("</div>\n");
        }

        sb.append(corpoHtml);

        sb.append("<div class=\"rodape\">Calamus 2 (Java 17 + H2)");
        if (imprimirDataHoje) {
            sb.append(" — Emitido em ").append(dataHoje);
        }
        sb.append("</div>\n");
        sb.append("</body>\n</html>\n");
        return sb.toString();
    }

    // ==================== Salvamento em ./relatorios/ e Abertura no Navegador ====================

    public static Path salvarRelatorioHtml(String nomeBaseArquivo, String conteudoHtml) throws IOException {
        Files.createDirectories(PASTA_RELATORIOS);
        String seguro = nomeBaseArquivo.replaceAll("[^a-zA-Z0-9._-]", "_");
        if (!seguro.toLowerCase(Locale.ROOT).endsWith(".html")) {
            seguro = seguro + ".html";
        }
        Path destino = PASTA_RELATORIOS.resolve(seguro).toAbsolutePath().normalize();
        Files.writeString(destino, conteudoHtml, StandardCharsets.UTF_8);
        return destino;
    }

    public static void abrirNoNavegador(Path arquivoHtml) throws IOException {
        if (!Desktop.isDesktopSupported() || !Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
            throw new IOException("A abertura automática no navegador não é suportada neste ambiente.\n"
                    + "Abra manualmente o arquivo: " + arquivoHtml.toAbsolutePath());
        }
        Desktop.getDesktop().browse(arquivoHtml.toUri());
    }

    // ==================== Formatação e Utilitários ====================

    public static String formatarMoeda(BigDecimal valor) {
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols(Locale.forLanguageTag("pt-BR"));
        simbolos.setDecimalSeparator(',');
        simbolos.setGroupingSeparator('.');
        DecimalFormat df = new DecimalFormat("#,##0.00", simbolos);
        return df.format(normalizarValor(valor));
    }

    public static String formatarMoedaOuVazio(BigDecimal valor) {
        BigDecimal v = normalizarValor(valor);
        return v.compareTo(BigDecimal.ZERO) == 0 ? "" : formatarMoeda(v);
    }

    public static String formatarSaldoDC(BigDecimal saldo) {
        BigDecimal v = normalizarValor(saldo);
        int cmp = v.compareTo(BigDecimal.ZERO);
        if (cmp == 0) {
            return "0,00";
        }
        return formatarMoeda(v.abs()) + (cmp > 0 ? " D" : " C");
    }

    public static BigDecimal normalizarValor(BigDecimal valor) {
        return (valor == null ? BigDecimal.ZERO : valor).setScale(2, RoundingMode.HALF_UP);
    }

    public static String normalizarData(String input) {
        return ValidadorData.paraAAAAMMDD(input);
    }

    public static String formatarDataBR(String aaaammdd) {
        return ValidadorData.formatarParaExibicao(aaaammdd);
    }

    public static String escaparHtml(String texto) {
        if (texto == null || texto.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder(texto.length() + 16);
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            switch (c) {
                case '&' -> sb.append("&amp;");
                case '<' -> sb.append("&lt;");
                case '>' -> sb.append("&gt;");
                case '"' -> sb.append("&quot;");
                case '\'' -> sb.append("&#39;");
                default -> sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * Configura um JTextField com largura garantida em colunas e minimumSize == preferredSize
     * para evitar compressão em GridBagLayout.
     */
    public static void configurarCampoTexto(JTextField campo, int colunas, Font fonte) {
        campo.setColumns(colunas);
        campo.setFont(fonte);
        campo.setMargin(new Insets(3, 6, 3, 6));
        Dimension pref = campo.getPreferredSize();
        campo.setMinimumSize(new Dimension(pref.width, Math.max(pref.height, 26)));
    }

    public static String limpar(String s) {
        return s == null ? "" : s.trim();
    }
}
