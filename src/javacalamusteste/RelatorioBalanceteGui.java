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
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

/**
 * Módulo Folha: Relatório de Balancete de Verificação (Etapa 12 — Java 17 + H2 + HTML A4).
 * Interface 100% em Java Swing puro (sem .form), sem opções legadas de matricial/colunas fixas.
 */
public class RelatorioBalanceteGui extends JDialog {

    private final JTextField txtDataInicial = new JTextField(10);
    private final JTextField txtDataFinal = new JTextField(10);
    private final JTextField txtFiltroConta = new JTextField(20);
    private final JTextField txtFolhaInicial = new JTextField(6);
    private final JComboBox<String> cmbGrauMaximo = new JComboBox<>();

    private final JCheckBox chkImprimirNulos = new JCheckBox("Imprimir contas com todos os valores nulos (0,00)", false);
    private final JCheckBox chkDataHoje = new JCheckBox("Imprimir data de emissão no cabeçalho", true);

    private final JButton btnVisualizar = new JButton("Visualizar Balancete  (F8)");
    private final JButton btnAbrirNavegador = new JButton("Abrir no Navegador / PDF  (F5)");
    private final JButton btnPlanoDeContas = new JButton("Plano de Contas  (F2)");
    private final JButton btnVoltar = new JButton("Voltar  (F4 / ESC)");

    // ==================== Construtores Compatíveis ====================

    public RelatorioBalanceteGui(Frame f, String title, String message) {
        this(f, title, message, null);
    }

    public RelatorioBalanceteGui(Frame f, String title, String message, Connection con) {
        super(f, title != null && !title.isBlank() ? title : "Relatório — Balancete de Verificação", true);
        inicializarDialogo(true);
    }

    public RelatorioBalanceteGui(JDialog f, String title, String message, Connection con) {
        super(f, title != null && !title.isBlank() ? title : "Relatório — Balancete de Verificação", true);
        inicializarDialogo(true);
    }

    RelatorioBalanceteGui(Frame f, boolean exibir) {
        super(f, "Relatório — Balancete de Verificação", true);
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
        JLabel lblTitulo = new JLabel("Relatório — Balancete de Verificação");
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        JLabel lblSub = new JLabel("Apuração hierárquica em BigDecimal (Saldo Anterior, Débito, Crédito e Saldo Atual) em A4.");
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
        URelatorioHtml.configurarCampoTexto(txtFiltroConta, 20, fonteCampo);
        URelatorioHtml.configurarCampoTexto(txtFolhaInicial, 6, fonteCampo);
        txtFiltroConta.setToolTipText("Use '*' ou deixe em branco para todas; ou informe código reduzido / prefixo (ex.: 1, 1.01)");

        cmbGrauMaximo.addItem("Todos os graus");
        int grauMax = URelatorioHtml.obterGrauMaximoPlanoDeContas();
        for (int g = 1; g <= grauMax; g++) {
            cmbGrauMaximo.addItem("Até grau " + g);
        }

        // Painel Período e Filtros
        JPanel pnlFiltros = new JPanel(new GridBagLayout());
        pnlFiltros.setBorder(new CompoundBorder(
                new TitledBorder(" Período e Filtros do Balancete "),
                new EmptyBorder(8, 10, 8, 10)
        ));
        GridBagConstraints gf = new GridBagConstraints();
        gf.anchor = GridBagConstraints.WEST;
        gf.insets = new Insets(4, 4, 4, 8);

        gf.gridx = 0; gf.gridy = 0;
        pnlFiltros.add(new JLabel("Data Inicial *:"), gf);
        gf.gridx = 1;
        pnlFiltros.add(txtDataInicial, gf);
        gf.gridx = 2;
        pnlFiltros.add(new JLabel("Data Final *:"), gf);
        gf.gridx = 3;
        pnlFiltros.add(txtDataFinal, gf);

        gf.gridx = 0; gf.gridy = 1;
        pnlFiltros.add(new JLabel("Conta / Grupo:"), gf);
        gf.gridx = 1;
        pnlFiltros.add(txtFiltroConta, gf);
        gf.gridx = 2;
        pnlFiltros.add(new JLabel("Nível / Grau:"), gf);
        gf.gridx = 3;
        pnlFiltros.add(cmbGrauMaximo, gf);

        gf.gridx = 0; gf.gridy = 2;
        pnlFiltros.add(new JLabel("Folha Inicial:"), gf);
        gf.gridx = 1;
        pnlFiltros.add(txtFolhaInicial, gf);

        gf.gridx = 0; gf.gridy = 3; gf.gridwidth = 4;
        pnlFiltros.add(chkImprimirNulos, gf);

        gf.gridy = 4;
        pnlFiltros.add(chkDataHoje, gf);

        gbc.gridx = 0;
        gbc.gridy = 0;
        centro.add(pnlFiltros, gbc);
        add(centro, BorderLayout.CENTER);

        // Rodapé
        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 10));
        rodape.setBorder(new EmptyBorder(0, 10, 6, 10));
        btnVisualizar.setFont(new Font("Dialog", Font.BOLD, 12));
        btnAbrirNavegador.setFocusable(false);
        btnPlanoDeContas.setFocusable(false);
        btnVoltar.setFocusable(false);

        rodape.add(btnPlanoDeContas);
        rodape.add(btnVisualizar);
        rodape.add(btnAbrirNavegador);
        rodape.add(btnVoltar);
        add(rodape, BorderLayout.SOUTH);

        pack();
        int larg = Math.max(getWidth() + 30, 660);
        int alt = Math.max(getHeight() + 16, 360);
        setSize(larg, alt);
        setMinimumSize(new Dimension(larg, alt));
        setLocationRelativeTo(getOwner());
    }

    private void preencherValoresPadrao() {
        URelatorioHtml.PeriodoReferencia ref = URelatorioHtml.obterPeriodoReferencia();
        txtDataInicial.setText(ref.dataInicialAAAAMMDD());
        txtDataFinal.setText(ref.dataFinalAAAAMMDD());
        txtFiltroConta.setText("*");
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
        btnPlanoDeContas.addActionListener(e ->
                new MostrarPlanoDeContasGui(this, "Consulta — Plano de Contas", "Consulta"));
        btnVoltar.addActionListener(e -> dispose());

        registrarAtalho(KeyEvent.VK_F2, "planoF2", () -> btnPlanoDeContas.doClick());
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
                    dataIni, dataFim, txtFiltroConta.getText().trim(), grauMaximo,
                    chkImprimirNulos.isSelected(), folhaIni, chkDataHoje.isSelected()
            );
            if (abrirDiretoNavegador) {
                Path arquivo = URelatorioHtml.salvarRelatorioHtml("Relatorio_Balancete", html);
                URelatorioHtml.abrirNoNavegador(arquivo);
            } else {
                VisualizadorRelatorioGui.exibir(this, "Balancete de Verificação", "Relatorio_Balancete", html);
            }
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException | IOException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao gerar Balancete:\n" + ex.getMessage(),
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

    // ==================== Geração de HTML (BigDecimal + A4 Landscape) ====================

    public static String gerarHtml(
            String dataInicialInput,
            String dataFinalInput,
            String filtroConta,
            int grauMaximo,
            boolean imprimirValoresNulos,
            int folhaInicial,
            boolean imprimirDataHoje) throws SQLException {

        String dataIni = URelatorioHtml.normalizarData(dataInicialInput);
        String dataFim = URelatorioHtml.normalizarData(dataFinalInput);
        if (dataIni == null || dataFim == null || !ValidadorData.isPeriodoValido(dataIni, dataFim)) {
            throw new IllegalArgumentException("Período inválido para o Balancete.");
        }

        URelatorioHtml.CabecalhoEmpresa emp = URelatorioHtml.carregarCabecalhoEmpresa();
        List<URelatorioHtml.LinhaApuracaoConta> contas = URelatorioHtml.calcularApuracaoContas(dataIni, dataFim);

        String filtro = URelatorioHtml.limpar(filtroConta);
        if ("*".equals(filtro)) {
            filtro = "";
        }

        // Se o usuário digitou um código reduzido inteiro (ex.: "15") que não é raiz de 1 dígito, resolve a classificação
        String prefixoResolvido = filtro;
        if (!filtro.isEmpty() && filtro.matches("\\d+") && filtro.length() > 1) {
            int codBuscado = Integer.parseInt(filtro);
            for (URelatorioHtml.LinhaApuracaoConta c : contas) {
                if (c.codigoReduzido() == codBuscado) {
                    prefixoResolvido = c.codigoClassificacao();
                    break;
                }
            }
        }

        StringBuilder corpo = new StringBuilder(8192);
        corpo.append("<table class=\"dados\">\n<thead>\n<tr>\n");
        corpo.append("<th class=\"ctr\" style=\"width:6%;\">Red.</th>\n");
        corpo.append("<th style=\"width:15%;\">Classificação</th>\n");
        corpo.append("<th style=\"width:31%;\">Nome da Conta</th>\n");
        corpo.append("<th class=\"num\" style=\"width:12%;\">Saldo Anterior</th>\n");
        corpo.append("<th class=\"num\" style=\"width:12%;\">Débito</th>\n");
        corpo.append("<th class=\"num\" style=\"width:12%;\">Crédito</th>\n");
        corpo.append("<th class=\"num\" style=\"width:12%;\">Saldo Atual</th>\n");
        corpo.append("</tr>\n</thead>\n<tbody>\n");

        int exibidas = 0;
        BigDecimal totAntDeb = URelatorioHtml.ZERO;
        BigDecimal totAntCred = URelatorioHtml.ZERO;
        BigDecimal totMovDeb = URelatorioHtml.ZERO;
        BigDecimal totMovCred = URelatorioHtml.ZERO;
        BigDecimal totAtuDeb = URelatorioHtml.ZERO;
        BigDecimal totAtuCred = URelatorioHtml.ZERO;

        for (URelatorioHtml.LinhaApuracaoConta c : contas) {
            if (!prefixoResolvido.isEmpty()
                    && !c.codigoClassificacao().equals(prefixoResolvido)
                    && !c.codigoClassificacao().startsWith(prefixoResolvido + ".")) {
                continue;
            }
            if (grauMaximo > 0 && c.grau() > grauMaximo) {
                continue;
            }
            if (!imprimirValoresNulos && c.isTodosValoresZero()) {
                continue;
            }

            exibidas++;
            if (c.isAnalitica()) {
                if (c.saldoInicial().compareTo(BigDecimal.ZERO) > 0) {
                    totAntDeb = totAntDeb.add(c.saldoInicial()).setScale(2, RoundingMode.HALF_UP);
                } else if (c.saldoInicial().compareTo(BigDecimal.ZERO) < 0) {
                    totAntCred = totAntCred.add(c.saldoInicial().abs()).setScale(2, RoundingMode.HALF_UP);
                }
                totMovDeb = totMovDeb.add(c.movDebito()).setScale(2, RoundingMode.HALF_UP);
                totMovCred = totMovCred.add(c.movCredito()).setScale(2, RoundingMode.HALF_UP);
                if (c.saldoFinal().compareTo(BigDecimal.ZERO) > 0) {
                    totAtuDeb = totAtuDeb.add(c.saldoFinal()).setScale(2, RoundingMode.HALF_UP);
                } else if (c.saldoFinal().compareTo(BigDecimal.ZERO) < 0) {
                    totAtuCred = totAtuCred.add(c.saldoFinal().abs()).setScale(2, RoundingMode.HALF_UP);
                }
            }

            String classeTr = "R".equalsIgnoreCase(c.tipoDeConta()) ? "raiz"
                    : !c.isAnalitica() ? "sintetica"
                    : (exibidas % 2 == 0 ? "par" : "");
            String indent = c.grau() > 1 ? "&nbsp;&nbsp;".repeat(Math.min(c.grau() - 1, 6)) : "";

            corpo.append("<tr").append(classeTr.isEmpty() ? "" : " class=\"" + classeTr + "\"").append(">\n");
            corpo.append("<td class=\"ctr\">").append(c.codigoReduzido()).append("</td>\n");
            corpo.append("<td>").append(URelatorioHtml.escaparHtml(c.codigoClassificacao())).append("</td>\n");
            corpo.append("<td>").append(indent).append(URelatorioHtml.escaparHtml(c.nomeDaConta())).append("</td>\n");
            corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarSaldoDC(c.saldoInicial())).append("</td>\n");
            corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarMoeda(c.movDebito())).append("</td>\n");
            corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarMoeda(c.movCredito())).append("</td>\n");
            corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarSaldoDC(c.saldoFinal())).append("</td>\n");
            corpo.append("</tr>\n");
        }

        if (exibidas == 0) {
            throw new IllegalStateException("Nenhuma conta encontrada para os filtros do Balancete.");
        }

        BigDecimal saldoAntLiq = totAntDeb.subtract(totAntCred).setScale(2, RoundingMode.HALF_UP);
        BigDecimal saldoAtuLiq = totAtuDeb.subtract(totAtuCred).setScale(2, RoundingMode.HALF_UP);

        corpo.append("<tr class=\"total\">\n");
        corpo.append("<td colspan=\"3\">TOTAIS (CONTAS ANALÍTICAS LISTADAS)</td>\n");
        corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarSaldoDC(saldoAntLiq)).append("</td>\n");
        corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarMoeda(totMovDeb)).append("</td>\n");
        corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarMoeda(totMovCred)).append("</td>\n");
        corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarSaldoDC(saldoAtuLiq)).append("</td>\n");
        corpo.append("</tr>\n");
        corpo.append("</tbody>\n</table>\n");

        corpo.append("<div class=\"resumo\"><b>Contas listadas:</b> ").append(exibidas)
                .append(" &nbsp;|&nbsp; <b>Saldo Anterior (D/C):</b> ")
                .append(URelatorioHtml.formatarMoeda(totAntDeb)).append(" D / ")
                .append(URelatorioHtml.formatarMoeda(totAntCred)).append(" C")
                .append(" &nbsp;|&nbsp; <b>Movimento (D/C):</b> ")
                .append(URelatorioHtml.formatarMoeda(totMovDeb)).append(" / ")
                .append(URelatorioHtml.formatarMoeda(totMovCred))
                .append(" &nbsp;|&nbsp; <b>Saldo Atual (D/C):</b> ")
                .append(URelatorioHtml.formatarMoeda(totAtuDeb)).append(" D / ")
                .append(URelatorioHtml.formatarMoeda(totAtuCred)).append(" C")
                .append("</div>\n");

        String subtitulo = "Folha Inicial: " + folhaInicial
                + (prefixoResolvido.isEmpty() ? "" : " — Filtro: " + prefixoResolvido)
                + (grauMaximo > 0 ? " — Até grau " + grauMaximo : "");
        String periodoTexto = URelatorioHtml.formatarDataBR(dataIni) + " a " + URelatorioHtml.formatarDataBR(dataFim);

        return URelatorioHtml.montarDocumentoHtml(
                "BALANCETE DE VERIFICAÇÃO", subtitulo, emp, periodoTexto, imprimirDataHoje, true, corpo.toString()
        );
    }
}
