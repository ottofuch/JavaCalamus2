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
import java.sql.SQLException;
import java.util.List;
import javax.swing.AbstractAction;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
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
 * Módulo Folha: Relatório de Balanço Patrimonial (Etapa 12 — Java 17 + H2 + HTML A4).
 * Interface 100% em Java Swing puro (sem .form), sem opções legadas de matricial/colunas fixas.
 */
public class RelatorioBalancoGui extends JDialog {

    private final JTextField txtDataInicial = new JTextField(10);
    private final JTextField txtDataFinal = new JTextField(10);
    private final JTextField txtFolhaInicial = new JTextField(6);
    private final JComboBox<String> cmbGrauMaximo = new JComboBox<>();

    private final JRadioButton rbSoAtivoPassivo = new JRadioButton("Só Ativo e Passivo (Grupos 1 e 2)", true);
    private final JRadioButton rbTodasContas = new JRadioButton("Todas as Contas do Plano");

    private final JCheckBox chkImprimirSaldoZero = new JCheckBox("Imprimir contas com saldo zero (0,00)", false);
    private final JCheckBox chkDataHoje = new JCheckBox("Imprimir data de emissão no cabeçalho", true);

    private final JButton btnVisualizar = new JButton("Visualizar Balanço  (F8)");
    private final JButton btnAbrirNavegador = new JButton("Abrir no Navegador / PDF  (F5)");
    private final JButton btnVoltar = new JButton("Voltar  (F4 / ESC)");

    // ==================== Construtores Compatíveis ====================

    public RelatorioBalancoGui(Frame f, String title, String message) {
        this(f, title, message, null);
    }

    public RelatorioBalancoGui(Frame f, String title, String message, Connection con) {
        super(f, title != null && !title.isBlank() ? title : "Relatório — Balanço Patrimonial", true);
        inicializarDialogo(true);
    }

    public RelatorioBalancoGui(JDialog f, String title, String message, Connection con) {
        super(f, title != null && !title.isBlank() ? title : "Relatório — Balanço Patrimonial", true);
        inicializarDialogo(true);
    }

    RelatorioBalancoGui(Frame f, boolean exibir) {
        super(f, "Relatório — Balanço Patrimonial", true);
        inicializarDialogo(exibir);
    }

    private void inicializarDialogo(boolean exibir) {
        montarInterface();
        preencherValoresPadrao();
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
        JLabel lblTitulo = new JLabel("Relatório — Balanço Patrimonial");
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        JLabel lblSub = new JLabel("Demonstrativo patrimonial em BigDecimal com layout HTML A4 pronto para impressão/PDF.");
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
        URelatorioHtml.configurarCampoTexto(txtFolhaInicial, 6, fonteCampo);

        cmbGrauMaximo.addItem("Todos os graus");
        int grauMax = URelatorioHtml.obterGrauMaximoPlanoDeContas();
        for (int g = 1; g <= grauMax; g++) {
            cmbGrauMaximo.addItem("Até grau " + g);
        }

        // Painel Período
        JPanel pnlPeriodo = new JPanel(new GridBagLayout());
        pnlPeriodo.setBorder(new CompoundBorder(
                new TitledBorder(" Período de Referência e Paginação "),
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
        pnlPeriodo.add(new JLabel("Folha Inicial:"), gp);
        gp.gridx = 1;
        pnlPeriodo.add(txtFolhaInicial, gp);
        gp.gridx = 2;
        pnlPeriodo.add(new JLabel("Nível / Grau:"), gp);
        gp.gridx = 3;
        pnlPeriodo.add(cmbGrauMaximo, gp);

        gbc.gridx = 0;
        gbc.gridy = 0;
        centro.add(pnlPeriodo, gbc);

        // Painel Grupos e Opções
        ButtonGroup bgGrupos = new ButtonGroup();
        bgGrupos.add(rbSoAtivoPassivo);
        bgGrupos.add(rbTodasContas);

        JPanel pnlOpcoes = new JPanel(new GridBagLayout());
        pnlOpcoes.setBorder(new CompoundBorder(
                new TitledBorder(" Contas e Opções de Impressão "),
                new EmptyBorder(8, 10, 8, 10)
        ));
        GridBagConstraints go = new GridBagConstraints();
        go.anchor = GridBagConstraints.WEST;
        go.insets = new Insets(3, 4, 3, 12);

        go.gridx = 0; go.gridy = 0;
        pnlOpcoes.add(rbSoAtivoPassivo, go);
        go.gridx = 1;
        pnlOpcoes.add(rbTodasContas, go);

        go.gridx = 0; go.gridy = 1; go.gridwidth = 2;
        pnlOpcoes.add(chkImprimirSaldoZero, go);
        go.gridy = 2;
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
        int alt = Math.max(getHeight() + 16, 360);
        setSize(larg, alt);
        setMinimumSize(new Dimension(larg, alt));
        setLocationRelativeTo(getOwner());
    }

    private void preencherValoresPadrao() {
        URelatorioHtml.PeriodoReferencia ref = URelatorioHtml.obterPeriodoReferencia();
        txtDataInicial.setText(ref.dataInicialAAAAMMDD());
        txtDataFinal.setText(ref.dataFinalAAAAMMDD());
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

        int grauMaximo = cmbGrauMaximo.getSelectedIndex();
        int folhaIni = parsePositivoOuPadrao(txtFolhaInicial.getText(), 1);

        try {
            String html = gerarHtml(
                    dataIni, dataFim,
                    rbSoAtivoPassivo.isSelected(),
                    chkImprimirSaldoZero.isSelected(),
                    grauMaximo,
                    folhaIni,
                    chkDataHoje.isSelected()
            );
            if (abrirDiretoNavegador) {
                Path arquivo = URelatorioHtml.salvarRelatorioHtml("Relatorio_Balanco", html);
                URelatorioHtml.abrirNoNavegador(arquivo);
            } else {
                VisualizadorRelatorioGui.exibir(this, "Balanço Patrimonial", "Relatorio_Balanco", html);
            }
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException | IOException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao gerar Balanço Patrimonial:\n" + ex.getMessage(),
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

    // ==================== Geração de HTML (BigDecimal + A4 Portrait) ====================

    public static String gerarHtml(
            String dataInicialInput,
            String dataFinalInput,
            boolean apenasAtivoPassivo,
            boolean imprimirSaldoZero,
            int grauMaximo,
            int folhaInicial,
            boolean imprimirDataHoje) throws SQLException {

        String dataIni = URelatorioHtml.normalizarData(dataInicialInput);
        String dataFim = URelatorioHtml.normalizarData(dataFinalInput);
        if (dataIni == null || dataFim == null || !ValidadorData.isPeriodoValido(dataIni, dataFim)) {
            throw new IllegalArgumentException("Período inválido para o Balanço Patrimonial.");
        }

        URelatorioHtml.CabecalhoEmpresa emp = URelatorioHtml.carregarCabecalhoEmpresa();
        List<URelatorioHtml.LinhaApuracaoConta> contas = URelatorioHtml.calcularApuracaoContas(dataIni, dataFim);

        StringBuilder corpo = new StringBuilder(8192);
        corpo.append("<table class=\"dados\">\n<thead>\n<tr>\n");
        corpo.append("<th style=\"width:18%;\">Classificação</th>\n");
        corpo.append("<th style=\"width:48%;\">Conta Patrimonial</th>\n");
        corpo.append("<th class=\"num\" style=\"width:17%;\">Saldo Anterior</th>\n");
        corpo.append("<th class=\"num\" style=\"width:17%;\">Saldo Atual</th>\n");
        corpo.append("</tr>\n</thead>\n<tbody>\n");

        int exibidas = 0;
        BigDecimal totalAtivoAtual = URelatorioHtml.ZERO;
        BigDecimal totalPassivoAtual = URelatorioHtml.ZERO;

        for (URelatorioHtml.LinhaApuracaoConta c : contas) {
            String cl = c.codigoClassificacao();
            boolean grupoAtivo = cl.equals("1") || cl.startsWith("1.");
            boolean grupoPassivo = cl.equals("2") || cl.startsWith("2.");

            if (apenasAtivoPassivo && !grupoAtivo && !grupoPassivo) {
                continue;
            }
            if (grauMaximo > 0 && c.grau() > grauMaximo) {
                continue;
            }
            if (!imprimirSaldoZero
                    && c.saldoInicial().compareTo(BigDecimal.ZERO) == 0
                    && c.saldoFinal().compareTo(BigDecimal.ZERO) == 0) {
                continue;
            }

            if (cl.equals("1")) {
                totalAtivoAtual = c.saldoFinal().abs().setScale(2, RoundingMode.HALF_UP);
            } else if (cl.equals("2")) {
                totalPassivoAtual = c.saldoFinal().abs().setScale(2, RoundingMode.HALF_UP);
            }

            exibidas++;
            String classeTr = "R".equalsIgnoreCase(c.tipoDeConta()) ? "raiz"
                    : !c.isAnalitica() ? "sintetica"
                    : (exibidas % 2 == 0 ? "par" : "");
            String indent = c.grau() > 1 ? "&nbsp;&nbsp;&nbsp;".repeat(Math.min(c.grau() - 1, 6)) : "";

            corpo.append("<tr").append(classeTr.isEmpty() ? "" : " class=\"" + classeTr + "\"").append(">\n");
            corpo.append("<td>").append(URelatorioHtml.escaparHtml(cl)).append("</td>\n");
            corpo.append("<td>").append(indent).append(URelatorioHtml.escaparHtml(c.nomeDaConta())).append("</td>\n");
            corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarSaldoDC(c.saldoInicial())).append("</td>\n");
            corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarSaldoDC(c.saldoFinal())).append("</td>\n");
            corpo.append("</tr>\n");
        }

        if (exibidas == 0) {
            throw new IllegalStateException("Nenhuma conta encontrada para os filtros do Balanço Patrimonial.");
        }

        corpo.append("</tbody>\n</table>\n");

        BigDecimal dif = totalAtivoAtual.subtract(totalPassivoAtual).setScale(2, RoundingMode.HALF_UP);
        corpo.append("<div class=\"resumo\"><b>Total do Ativo (Grupo 1):</b> ")
                .append(URelatorioHtml.formatarMoeda(totalAtivoAtual))
                .append(" &nbsp;|&nbsp; <b>Total do Passivo + PL (Grupo 2):</b> ")
                .append(URelatorioHtml.formatarMoeda(totalPassivoAtual))
                .append(" &nbsp;|&nbsp; <b>Diferença (Ativo − Passivo):</b> ")
                .append(URelatorioHtml.formatarMoeda(dif))
                .append("</div>\n");

        // Bloco de assinaturas
        corpo.append("<table class=\"assinaturas\"><tr>\n");
        corpo.append("<td><div class=\"linha-assinatura\"><b>Titular da Empresa</b><br>ou Representante Legal</div></td>\n");
        corpo.append("<td><div class=\"linha-assinatura\"><b>Contabilista Responsável</b><br>CRC</div></td>\n");
        corpo.append("</tr></table>\n");

        String subtitulo = (apenasAtivoPassivo ? "Ativo e Passivo (Grupos 1 e 2)" : "Todas as Contas")
                + " — Folha Inicial: " + folhaInicial
                + (grauMaximo > 0 ? " — Até grau " + grauMaximo : "");
        String periodoTexto = URelatorioHtml.formatarDataBR(dataIni) + " a " + URelatorioHtml.formatarDataBR(dataFim);

        return URelatorioHtml.montarDocumentoHtml(
                "BALANÇO PATRIMONIAL", subtitulo, emp, periodoTexto, imprimirDataHoje, false, corpo.toString()
        );
    }
}
