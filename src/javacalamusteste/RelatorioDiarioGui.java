package javacalamusteste;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.AbstractAction;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

/**
 * Módulo Folha: Relatório do Livro Diário (Etapa 12 — Java 17 + H2 + HTML A4).
 * Interface 100% em Java Swing puro (sem .form), sem opções legadas de matricial/colunas fixas.
 */
public class RelatorioDiarioGui extends JDialog {

    private final JTextField txtDataInicial = new JTextField(10);
    private final JTextField txtDataFinal = new JTextField(10);
    private final JTextField txtDiarioNumero = new JTextField(6);
    private final JTextField txtFolhaInicial = new JTextField(6);

    private final JRadioButton rbOrigemLancamentos = new JRadioButton("Tabela Lancamentos (Oficial)", true);
    private final JRadioButton rbOrigemLancamAux = new JRadioButton("Tabela Lancamaux (Auxiliar)");
    private final JCheckBox chkDataHoje = new JCheckBox("Imprimir data de emissão no cabeçalho", true);

    private final JButton btnVisualizar = new JButton("Visualizar Relatório  (F8)");
    private final JButton btnAbrirNavegador = new JButton("Abrir no Navegador / PDF  (F5)");
    private final JButton btnVoltar = new JButton("Voltar  (F4 / ESC)");

    // ==================== Construtores Compatíveis ====================

    public RelatorioDiarioGui(Frame f, String title, String message) {
        this(f, title, message, null);
    }

    public RelatorioDiarioGui(Frame f, String title, String message, Connection con) {
        super(f, title != null && !title.isBlank() ? title : "Relatório — Livro Diário", true);
        inicializarDialogo(true);
    }

    public RelatorioDiarioGui(JDialog f, String title, String message, Connection con) {
        super(f, title != null && !title.isBlank() ? title : "Relatório — Livro Diário", true);
        inicializarDialogo(true);
    }

    public RelatorioDiarioGui(JDialog f, String title, String message) {
        this(f, title, message, null);
    }

    RelatorioDiarioGui(Frame f, boolean exibir) {
        super(f, "Relatório — Livro Diário", true);
        inicializarDialogo(exibir);
    }

    private void inicializarDialogo(boolean exibir) {
        montarInterface();
        preencherPeriodoPadrao();
        configurarEventosEAtalhos();
        if (exibir) {
            setVisible(true);
        }
    }

    private void montarInterface() {
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // Cabeçalho
        JPanel topo = new JPanel(new BorderLayout(0, 3));
        topo.setBackground(new Color(28, 56, 92));
        topo.setBorder(new EmptyBorder(12, 16, 12, 16));
        JLabel lblTitulo = new JLabel("Relatório — Livro Diário");
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        JLabel lblSub = new JLabel("Datas aceitam aaaammdd, ddmmaa ou dd/MM/aaaa. Saída em HTML A4 otimizada para impressão/PDF.");
        lblSub.setFont(new Font("Dialog", Font.PLAIN, 11));
        lblSub.setForeground(new Color(210, 226, 245));
        topo.add(lblTitulo, BorderLayout.NORTH);
        topo.add(lblSub, BorderLayout.SOUTH);
        add(topo, BorderLayout.NORTH);

        // Formulário
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setBorder(new EmptyBorder(8, 14, 4, 14));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;

        Font fonteCampo = new Font(Font.MONOSPACED, Font.PLAIN, 13);
        URelatorioHtml.configurarCampoTexto(txtDataInicial, 10, fonteCampo);
        URelatorioHtml.configurarCampoTexto(txtDataFinal, 10, fonteCampo);
        URelatorioHtml.configurarCampoTexto(txtDiarioNumero, 6, fonteCampo);
        URelatorioHtml.configurarCampoTexto(txtFolhaInicial, 6, fonteCampo);

        // Painel Período e Numeração
        JPanel pnlPeriodo = new JPanel(new GridBagLayout());
        pnlPeriodo.setBorder(new CompoundBorder(
                new TitledBorder(" Período e Numeração do Livro "),
                new EmptyBorder(8, 10, 8, 10)
        ));
        GridBagConstraints gp = new GridBagConstraints();
        gp.anchor = GridBagConstraints.WEST;
        gp.insets = new Insets(4, 4, 4, 10);

        gp.gridx = 0; gp.gridy = 0;
        pnlPeriodo.add(new JLabel("Data Inicial *:"), gp);
        gp.gridx = 1;
        pnlPeriodo.add(txtDataInicial, gp);
        gp.gridx = 2;
        pnlPeriodo.add(new JLabel("Data Final *:"), gp);
        gp.gridx = 3;
        pnlPeriodo.add(txtDataFinal, gp);

        gp.gridx = 0; gp.gridy = 1;
        pnlPeriodo.add(new JLabel("Diário N.º:"), gp);
        gp.gridx = 1;
        pnlPeriodo.add(txtDiarioNumero, gp);
        gp.gridx = 2;
        pnlPeriodo.add(new JLabel("Folha Inicial:"), gp);
        gp.gridx = 3;
        pnlPeriodo.add(txtFolhaInicial, gp);

        gbc.gridx = 0;
        gbc.gridy = 0;
        centro.add(pnlPeriodo, gbc);

        // Painel Origem e Opções
        ButtonGroup bgOrigem = new ButtonGroup();
        bgOrigem.add(rbOrigemLancamentos);
        bgOrigem.add(rbOrigemLancamAux);

        JPanel pnlOpcoes = new JPanel(new GridBagLayout());
        pnlOpcoes.setBorder(new CompoundBorder(
                new TitledBorder(" Origem dos Lançamentos e Opções "),
                new EmptyBorder(8, 10, 8, 10)
        ));
        GridBagConstraints go = new GridBagConstraints();
        go.anchor = GridBagConstraints.WEST;
        go.insets = new Insets(3, 4, 3, 12);

        go.gridx = 0; go.gridy = 0;
        pnlOpcoes.add(rbOrigemLancamentos, go);
        go.gridx = 1;
        pnlOpcoes.add(rbOrigemLancamAux, go);
        go.gridx = 0; go.gridy = 1; go.gridwidth = 2;
        pnlOpcoes.add(chkDataHoje, go);

        gbc.gridy = 1;
        centro.add(pnlOpcoes, gbc);
        add(centro, BorderLayout.CENTER);

        // Rodapé
        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 10));
        rodape.setBorder(new EmptyBorder(0, 10, 6, 10));
        btnVisualizar.setFont(new Font("Dialog", Font.BOLD, 12));
        btnAbrirNavegador.setFocusable(false);
        btnVoltar.setFocusable(false);

        rodape.add(btnVisualizar);
        rodape.add(btnAbrirNavegador);
        rodape.add(btnVoltar);
        add(rodape, BorderLayout.SOUTH);

        pack();
        int larg = Math.max(getWidth() + 30, 620);
        int alt = Math.max(getHeight() + 16, 340);
        setSize(larg, alt);
        setMinimumSize(new Dimension(larg, alt));
        setLocationRelativeTo(getOwner());
    }

    private void preencherPeriodoPadrao() {
        URelatorioHtml.PeriodoReferencia ref = URelatorioHtml.obterPeriodoReferencia();
        txtDataInicial.setText(ref.dataInicialAAAAMMDD());
        txtDataFinal.setText(ref.dataFinalAAAAMMDD());
        txtDiarioNumero.setText("1");
        txtFolhaInicial.setText("1");
    }

    private void configurarEventosEAtalhos() {
        FocusAdapter normalizadorData = new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                JTextField campo = (JTextField) e.getComponent();
                String norm = URelatorioHtml.normalizarData(campo.getText());
                if (norm != null) {
                    campo.setText(norm);
                }
            }
        };
        txtDataInicial.addFocusListener(normalizadorData);
        txtDataFinal.addFocusListener(normalizadorData);

        btnVisualizar.addActionListener(e -> acaoGerar(false));
        btnAbrirNavegador.addActionListener(e -> acaoGerar(true));
        btnVoltar.addActionListener(e -> dispose());

        registrarAtalho(KeyEvent.VK_F4, "voltarF4", this::dispose);
        registrarAtalho(KeyEvent.VK_ESCAPE, "voltarEsc", this::dispose);
        registrarAtalho(KeyEvent.VK_F5, "navegadorF5", () -> acaoGerar(true));
        registrarAtalho(KeyEvent.VK_F8, "visualizarF8", () -> acaoGerar(false));
    }

    private void registrarAtalho(int keyCode, String nome, Runnable acao) {
        JComponent root = getRootPane();
        root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(keyCode, 0), nome);
        root.getActionMap().put(nome, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                acao.run();
            }
        });
    }

    private void acaoGerar(boolean abrirDiretoNavegador) {
        String dataIni = ValidadorData.validarEConverterComPopup(this, txtDataInicial.getText(), "Data Inicial");
        if (dataIni == null) {
            txtDataInicial.requestFocusInWindow();
            return;
        }
        String dataFim = ValidadorData.validarEConverterComPopup(this, txtDataFinal.getText(), "Data Final");
        if (dataFim == null) {
            txtDataFinal.requestFocusInWindow();
            return;
        }
        txtDataInicial.setText(dataIni);
        txtDataFinal.setText(dataFim);

        if (!ValidadorData.isPeriodoValido(dataIni, dataFim)) {
            JOptionPane.showMessageDialog(
                    this,
                    "A Data Inicial não pode ser posterior à Data Final.",
                    "Período Inválido",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int diarioNum = parsePositivoOuPadrao(txtDiarioNumero.getText(), 1);
        int folhaIni = parsePositivoOuPadrao(txtFolhaInicial.getText(), 1);
        boolean usarAuxiliar = rbOrigemLancamAux.isSelected();

        try {
            String html = gerarHtml(dataIni, dataFim, usarAuxiliar, diarioNum, folhaIni, chkDataHoje.isSelected());
            if (abrirDiretoNavegador) {
                Path arquivo = URelatorioHtml.salvarRelatorioHtml("Relatorio_Diario", html);
                URelatorioHtml.abrirNoNavegador(arquivo);
            } else {
                VisualizadorRelatorioGui.exibir(this, "Livro Diário", "Relatorio_Diario", html);
            }
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException | IOException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao gerar Livro Diário:\n" + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private static int parsePositivoOuPadrao(String texto, int padrao) {
        try {
            int v = Integer.parseInt(URelatorioHtml.limpar(texto));
            return v > 0 ? v : padrao;
        } catch (NumberFormatException e) {
            return padrao;
        }
    }

    // ==================== Geração de HTML (H2 via SelectApp + PreparedStatement + BigDecimal) ====================

    public static String gerarHtml(
            String dataInicialInput,
            String dataFinalInput,
            boolean usarLancamAux,
            int diarioNumero,
            int folhaInicial,
            boolean imprimirDataHoje) throws SQLException {

        String dataIni = URelatorioHtml.normalizarData(dataInicialInput);
        String dataFim = URelatorioHtml.normalizarData(dataFinalInput);
        if (dataIni == null || dataFim == null || !ValidadorData.isPeriodoValido(dataIni, dataFim)) {
            throw new IllegalArgumentException("Período inválido para o Livro Diário.");
        }

        URelatorioHtml.CabecalhoEmpresa emp = URelatorioHtml.carregarCabecalhoEmpresa();
        String tabela = usarLancamAux ? "Lancamaux" : "lancamentos";

        String sql = """
                SELECT clave, datalancam, debitoreduzido, debitolongo, nomecontadebito,
                       creditoreduzido, creditolongo, nomecontacredito,
                       valordebito, valorcredito, codigohistorico, textocodigohistorio,
                       complemento, naoprimeiraformula
                FROM %s
                WHERE datalancam >= ? AND datalancam <= ?
                ORDER BY datalancam, clave
                """.formatted(tabela);

        StringBuilder corpo = new StringBuilder(8192);
        corpo.append("<table class=\"dados\">\n<thead>\n<tr>\n");
        corpo.append("<th class=\"ctr\" style=\"width:8%;\">Data</th>\n");
        corpo.append("<th class=\"ctr\" style=\"width:6%;\">Clave</th>\n");
        corpo.append("<th style=\"width:21%;\">Conta Débito</th>\n");
        corpo.append("<th style=\"width:21%;\">Conta Crédito</th>\n");
        corpo.append("<th style=\"width:24%;\">Histórico / Complemento</th>\n");
        corpo.append("<th class=\"num\" style=\"width:10%;\">Débito</th>\n");
        corpo.append("<th class=\"num\" style=\"width:10%;\">Crédito</th>\n");
        corpo.append("</tr>\n</thead>\n<tbody>\n");

        int totalRegistros = 0;
        String dataAtual = null;
        BigDecimal subDeb = URelatorioHtml.ZERO;
        BigDecimal subCred = URelatorioHtml.ZERO;
        BigDecimal totDeb = URelatorioHtml.ZERO;
        BigDecimal totCred = URelatorioHtml.ZERO;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2.");
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, dataIni);
                ps.setString(2, dataFim);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        String dt = URelatorioHtml.limpar(rs.getString("datalancam"));
                        if (dataAtual != null && !dataAtual.equals(dt)) {
                            anexarSubtotalDia(corpo, dataAtual, subDeb, subCred);
                            subDeb = URelatorioHtml.ZERO;
                            subCred = URelatorioHtml.ZERO;
                        }
                        dataAtual = dt;
                        totalRegistros++;

                        int clave = rs.getInt("clave");
                        int debRed = rs.getInt("debitoreduzido");
                        String debLongo = URelatorioHtml.limpar(rs.getString("debitolongo"));
                        String debNome = URelatorioHtml.limpar(rs.getString("nomecontadebito"));
                        int credRed = rs.getInt("creditoreduzido");
                        String credLongo = URelatorioHtml.limpar(rs.getString("creditolongo"));
                        String credNome = URelatorioHtml.limpar(rs.getString("nomecontacredito"));

                        BigDecimal vDeb = URelatorioHtml.normalizarValor(rs.getBigDecimal("valordebito"));
                        BigDecimal vCred = URelatorioHtml.normalizarValor(rs.getBigDecimal("valorcredito"));

                        int codHist = rs.getInt("codigohistorico");
                        String txtHist = URelatorioHtml.limpar(rs.getString("textocodigohistorio"));
                        String compl = URelatorioHtml.limpar(rs.getString("complemento"));
                        int cnpf = rs.getInt("naoprimeiraformula");

                        String contaDebStr = debRed > 0
                                ? formatarConta(debRed, debLongo, debNome)
                                : "—";
                        String contaCredStr = credRed > 0
                                ? formatarConta(credRed, credLongo, credNome)
                                : "—";

                        StringBuilder histSb = new StringBuilder();
                        if (codHist > 0) {
                            histSb.append("[").append(codHist).append("] ");
                        }
                        if (!txtHist.isEmpty()) {
                            histSb.append(txtHist);
                        }
                        if (!compl.isEmpty()) {
                            if (histSb.length() > 0) {
                                histSb.append(" — ");
                            }
                            histSb.append(compl);
                        }
                        if (cnpf > 0) {
                            histSb.append(" (Múlt. #").append(cnpf).append(")");
                        }

                        subDeb = subDeb.add(vDeb).setScale(2, RoundingMode.HALF_UP);
                        subCred = subCred.add(vCred).setScale(2, RoundingMode.HALF_UP);
                        totDeb = totDeb.add(vDeb).setScale(2, RoundingMode.HALF_UP);
                        totCred = totCred.add(vCred).setScale(2, RoundingMode.HALF_UP);

                        corpo.append("<tr").append(totalRegistros % 2 == 0 ? " class=\"par\"" : "").append(">\n");
                        corpo.append("<td class=\"ctr\">").append(URelatorioHtml.formatarDataBR(dt)).append("</td>\n");
                        corpo.append("<td class=\"ctr\">").append(clave).append("</td>\n");
                        corpo.append("<td>").append(URelatorioHtml.escaparHtml(contaDebStr)).append("</td>\n");
                        corpo.append("<td>").append(URelatorioHtml.escaparHtml(contaCredStr)).append("</td>\n");
                        corpo.append("<td>").append(URelatorioHtml.escaparHtml(histSb.toString())).append("</td>\n");
                        corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarMoedaOuVazio(vDeb)).append("</td>\n");
                        corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarMoedaOuVazio(vCred)).append("</td>\n");
                        corpo.append("</tr>\n");
                    }
                }
            }
        }

        if (totalRegistros == 0) {
            throw new IllegalStateException(
                    "Nenhum lançamento encontrado na tabela " + tabela + " no período de "
                    + URelatorioHtml.formatarDataBR(dataIni) + " a " + URelatorioHtml.formatarDataBR(dataFim) + ".");
        }

        anexarSubtotalDia(corpo, dataAtual, subDeb, subCred);

        corpo.append("<tr class=\"total\">\n");
        corpo.append("<td colspan=\"5\">TOTAL GERAL DO PERÍODO (").append(totalRegistros).append(" registros)</td>\n");
        corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarMoeda(totDeb)).append("</td>\n");
        corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarMoeda(totCred)).append("</td>\n");
        corpo.append("</tr>\n");
        corpo.append("</tbody>\n</table>\n");

        BigDecimal dif = totDeb.subtract(totCred).setScale(2, RoundingMode.HALF_UP);
        corpo.append("<div class=\"resumo\"><b>Total Débitos:</b> ").append(URelatorioHtml.formatarMoeda(totDeb))
                .append(" &nbsp;|&nbsp; <b>Total Créditos:</b> ").append(URelatorioHtml.formatarMoeda(totCred))
                .append(" &nbsp;|&nbsp; <b>Diferença:</b> ").append(URelatorioHtml.formatarMoeda(dif))
                .append(dif.compareTo(BigDecimal.ZERO) == 0 ? " (Equilibrado)" : " (Atenção: diferença encontrada)")
                .append("</div>\n");

        String subtitulo = "Livro Diário N.º " + diarioNumero + " — Folha Inicial: " + folhaInicial
                + (usarLancamAux ? " (Origem: Tabela Auxiliar Lancamaux)" : "");
        String periodoTexto = URelatorioHtml.formatarDataBR(dataIni) + " a " + URelatorioHtml.formatarDataBR(dataFim);

        return URelatorioHtml.montarDocumentoHtml(
                "LIVRO DIÁRIO", subtitulo, emp, periodoTexto, imprimirDataHoje, true, corpo.toString()
        );
    }

    private static void anexarSubtotalDia(
            StringBuilder corpo, String dataAAAAMMDD, BigDecimal subDeb, BigDecimal subCred) {
        corpo.append("<tr class=\"subtotal\">\n");
        corpo.append("<td colspan=\"5\">Subtotal do dia ")
                .append(URelatorioHtml.formatarDataBR(dataAAAAMMDD)).append("</td>\n");
        corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarMoeda(subDeb)).append("</td>\n");
        corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarMoeda(subCred)).append("</td>\n");
        corpo.append("</tr>\n");
    }

    private static String formatarConta(int codRed, String longo, String nome) {
        StringBuilder sb = new StringBuilder();
        sb.append(codRed);
        if (!longo.isEmpty()) {
            sb.append(" (").append(longo).append(")");
        }
        if (!nome.isEmpty()) {
            sb.append(" ").append(nome);
        }
        return sb.toString();
    }
}
