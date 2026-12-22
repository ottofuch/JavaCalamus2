package javacalamusteste;

import java.awt.AWTKeyStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FocusTraversalPolicy;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Insets;
import java.awt.KeyboardFocusManager;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.util.HashSet;
import java.util.Set;
import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Módulo Folha: Gerar Novo Período / Gerar Dados Básicos (GerarDadosBasicosGui).
 * Acessado por Raiz -> Relatórios -> Gerar Novo Período, Raiz -> Ferramentas -> Gerar Novo Período
 * e Raiz -> Lançamentos -> Novo Período.
 *
 * Java 17 LTS + H2 Database (SelectApp) + Swing 100% em código puro (sem .form).
 */
public class GerarDadosBasicosGui extends JDialog {

    JPanel contentPane;
    JPanel jpnlDataInicialEFinal = new JPanel();
    JPanel jpnlGerarDadosBasicos = new JPanel();
    JPanel jPanel3               = new JPanel();
    JPanel jpnlTesteDeSomas      = new JPanel();
    JPanel jpnlPeriodoContabil   = new JPanel();

    Border border1;
    TitledBorder titledBorder1;
    Border border2;
    TitledBorder titledBorder2;
    Border border3;
    TitledBorder titledBorder3;
    Border border4;
    TitledBorder titledBorder4;
    Border border5;
    TitledBorder titledBorder5;

    JLabel jlblDataInicial                = new JLabel();
    JLabel jlblDataFinal                  = new JLabel();
    JTextField jtxfDataInicial            = new JTextField();
    JTextField jtxfDataFinal              = new JTextField();
    JButton jbtnValidarDatas              = new JButton();
    JButton jbtnDadosDoPeriodoAGerar      = new JButton();

    JLabel jlblDataInicialDoPeriodoGerado = new JLabel();
    JLabel jlblDataFinalDoPeriodoGerado   = new JLabel();
    JTextField jtxfDataInicialDoPeriodoGerado = new JTextField();
    JTextField jtxfFimDoPeriodoGerado     = new JTextField();

    JLabel jlblInicioDoPeriodo            = new JLabel();
    JLabel jlblFimDoPeriodo               = new JLabel();
    JTextField jtxfInicioDoPeriodo        = new JTextField();
    JTextField jtxfFimDoPeriodo           = new JTextField();

    JLabel jlblSaldoAnterior              = new JLabel();
    JTextField jtxfSaldoAnterior          = new JTextField();
    JLabel jlblMovimentoDebito            = new JLabel();
    JTextField jtxfMovimentoDebito        = new JTextField();
    JLabel jlblMovimentoCredito           = new JLabel();
    JTextField jtxfMovimentoCredito       = new JTextField();
    JLabel jlblSaldoAtual                 = new JLabel();
    JTextField jtxfSaldoAtual             = new JTextField();

    JRadioButton jrbtnSoContasAnaliticas  = new JRadioButton();
    JRadioButton jrbtnSomarTodasAsContas  = new JRadioButton();
    final ButtonGroup group               = new ButtonGroup();

    JButton jbtnTestarSomas               = new JButton();
    JButton jbtnVoltar                    = new JButton();

    private final Action acaoSoContasAnaliticas = new SoContasAnaliticas();
    private final Action acaoSomarTodasAsContas = new SomarTodasAsContas();

    private final UPlanoContas uPlanoContas = new UPlanoContas();
    private final UParamVar uParamVar       = new UParamVar();

    String strInicioDoPeriodo = "";
    String strFimDoPeriodo    = "";

    private String dataInicialValidadaAAAAMMDD = "";
    private String dataFinalValidadaAAAAMMDD   = "";

    boolean bolValidarDatasOK = false;
    boolean bolSoAnaliticas   = false;
    private boolean atualizandoCampos = false;

    private MyOwnFocusTraversalPolicy newPolicy;

    // ==================== Construtores ====================

    public GerarDadosBasicosGui(
            Frame f, String title, String message, String strPeriodoInicio, String strPeriodoFim) {
        super(f, title == null || title.isBlank() ? "Gerar Novo Período" : title, true);
        carregarExercicioContabil(strPeriodoInicio, strPeriodoFim);
        executarGerarDadosBasicosGui();
    }

    public GerarDadosBasicosGui(
            Frame f, String title, String message, Connection con,
            String strPeriodoInicio, String strPeriodoFim) {
        this(f, title, message, strPeriodoInicio, strPeriodoFim);
    }

    public GerarDadosBasicosGui(
            JDialog f, String title, String message, Connection con,
            String strPeriodoInicio, String strPeriodoFim) {
        super(f, title == null || title.isBlank() ? "Gerar Novo Período" : title, true);
        carregarExercicioContabil(strPeriodoInicio, strPeriodoFim);
        executarGerarDadosBasicosGui();
    }

    public GerarDadosBasicosGui(
            JDialog f, String title, String message,
            String strPeriodoInicio, String strPeriodoFim) {
        this(f, title, message, null, strPeriodoInicio, strPeriodoFim);
    }

    // ==================== Inicialização ====================

    private void carregarExercicioContabil(String inicioInformado, String fimInformado) {
        String ini = ValidadorData.paraAAAAMMDD(inicioInformado);
        String fim = ValidadorData.paraAAAAMMDD(fimInformado);
        if (ini == null || ini.isBlank()) {
            ini = ValidadorData.paraAAAAMMDD(uParamVar.obterDataInicial());
        }
        if (fim == null || fim.isBlank()) {
            fim = ValidadorData.paraAAAAMMDD(uParamVar.obterDataFinal());
        }
        this.strInicioDoPeriodo = ini != null ? ini : "";
        this.strFimDoPeriodo    = fim != null ? fim : "";
    }

    private void executarGerarDadosBasicosGui() {
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        newPolicy = new MyOwnFocusTraversalPolicy();

        Set<AWTKeyStroke> forwardKeys =
                getFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
        Set<AWTKeyStroke> newForwardKeys = new HashSet<>(forwardKeys);
        newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
        setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
        setFocusTraversalPolicy(newPolicy);

        montarInterface();
        configurarAtalhosTeclado();
        atualizarDatasExibidas();

        jtxfDataInicial.requestFocusInWindow();
        setVisible(true);
    }

    private void montarInterface() {
        contentPane = (JPanel) getContentPane();
        contentPane.setLayout(null);

        Font fonteLabel = new Font("Dialog", Font.PLAIN, 11);
        Insets margemMin = new Insets(2, 1, 2, 1);

        border1 = BorderFactory.createEtchedBorder(Color.white, new Color(148, 145, 140));
        titledBorder1 = new TitledBorder(border1, " Datas Inicial e Final ", TitledBorder.LEFT, TitledBorder.TOP, fonteLabel);

        border2 = BorderFactory.createEtchedBorder(Color.white, new Color(148, 145, 140));
        titledBorder2 = new TitledBorder(border2, " Gerar Dados Básicos ", TitledBorder.LEFT, TitledBorder.TOP, fonteLabel);

        border3 = BorderFactory.createEtchedBorder(Color.white, new Color(148, 145, 140));
        titledBorder3 = new TitledBorder(border3, " Período Gerado ", TitledBorder.LEFT, TitledBorder.TOP, fonteLabel);

        border4 = BorderFactory.createEtchedBorder(Color.white, new Color(148, 145, 140));
        titledBorder4 = new TitledBorder(border4, " Exercício Contábil ", TitledBorder.LEFT, TitledBorder.TOP, fonteLabel);

        border5 = BorderFactory.createEtchedBorder(Color.white, new Color(148, 145, 140));
        titledBorder5 = new TitledBorder(border5, " Teste de Somas ", TitledBorder.LEFT, TitledBorder.TOP, fonteLabel);

        setSize(new Dimension(696, 381));
        setTitle("Calamus 2 - Gerar Novo Período");
        setResizable(false);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        Dimension frameSize = getSize();
        setLocation(
                Math.max(0, (screenSize.width - frameSize.width) / 2),
                Math.max(0, (screenSize.height - frameSize.height) / 2));

        // Painéis
        jpnlDataInicialEFinal.setBorder(titledBorder1);
        jpnlDataInicialEFinal.setBounds(new Rectangle(34, 24, 170, 186));
        jpnlDataInicialEFinal.setLayout(null);

        jpnlGerarDadosBasicos.setBorder(titledBorder2);
        jpnlGerarDadosBasicos.setBounds(new Rectangle(219, 22, 224, 71));
        jpnlGerarDadosBasicos.setLayout(null);

        jPanel3.setBorder(titledBorder3);
        jPanel3.setBounds(new Rectangle(219, 100, 225, 107));
        jPanel3.setLayout(null);

        jpnlTesteDeSomas.setBorder(titledBorder5);
        jpnlTesteDeSomas.setBounds(new Rectangle(459, 22, 208, 318));
        jpnlTesteDeSomas.setLayout(null);

        jpnlPeriodoContabil.setBorder(titledBorder4);
        jpnlPeriodoContabil.setBounds(new Rectangle(34, 229, 235, 96));
        jpnlPeriodoContabil.setLayout(null);

        // Painel 1: Datas Inicial e Final
        jlblDataInicial.setFont(fonteLabel);
        jlblDataInicial.setText("Data Inicial F12");
        jlblDataInicial.setBounds(new Rectangle(19, 34, 110, 15));

        jlblDataFinal.setFont(fonteLabel);
        jlblDataFinal.setText("Data Final");
        jlblDataFinal.setBounds(new Rectangle(22, 81, 100, 15));

        jtxfDataInicial.setText("");
        jtxfDataInicial.setBounds(new Rectangle(28, 55, 95, 21));
        jtxfDataInicial.setToolTipText("Aceita ddmmaa, ddmmaaaa, aaaammdd ou dd/mm/aaaa");

        jtxfDataFinal.setText("");
        jtxfDataFinal.setBounds(new Rectangle(28, 102, 95, 21));
        jtxfDataFinal.setToolTipText("Aceita ddmmaa, ddmmaaaa, aaaammdd ou dd/mm/aaaa");

        DocumentListener invalidarAoEditar = new DocumentListener() {
            private void resetar() {
                if (!atualizandoCampos) {
                    bolValidarDatasOK = false;
                }
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                resetar();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                resetar();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                resetar();
            }
        };
        jtxfDataInicial.getDocument().addDocumentListener(invalidarAoEditar);
        jtxfDataFinal.getDocument().addDocumentListener(invalidarAoEditar);

        jbtnValidarDatas.setBounds(new Rectangle(20, 141, 128, 25));
        jbtnValidarDatas.setFont(fonteLabel);
        jbtnValidarDatas.setMargin(margemMin);
        jbtnValidarDatas.setText("Validar Datas F3");
        jbtnValidarDatas.setFocusable(false);

        jpnlDataInicialEFinal.add(jlblDataInicial);
        jpnlDataInicialEFinal.add(jlblDataFinal);
        jpnlDataInicialEFinal.add(jtxfDataInicial);
        jpnlDataInicialEFinal.add(jtxfDataFinal);
        jpnlDataInicialEFinal.add(jbtnValidarDatas);

        // Painel 2: Gerar Dados Básicos
        jbtnDadosDoPeriodoAGerar.setBounds(new Rectangle(18, 25, 190, 25));
        jbtnDadosDoPeriodoAGerar.setFont(fonteLabel);
        jbtnDadosDoPeriodoAGerar.setMargin(margemMin);
        jbtnDadosDoPeriodoAGerar.setText("Dados Do Período a Gerar F8");
        jbtnDadosDoPeriodoAGerar.setFocusable(false);
        jpnlGerarDadosBasicos.add(jbtnDadosDoPeriodoAGerar);

        // Painel 3: Período Gerado
        jlblDataInicialDoPeriodoGerado.setFont(fonteLabel);
        jlblDataInicialDoPeriodoGerado.setText("Data Inicial");
        jlblDataInicialDoPeriodoGerado.setBounds(new Rectangle(18, 28, 72, 15));

        jlblDataFinalDoPeriodoGerado.setFont(fonteLabel);
        jlblDataFinalDoPeriodoGerado.setText("Data Final");
        jlblDataFinalDoPeriodoGerado.setBounds(new Rectangle(18, 62, 72, 15));

        jtxfDataInicialDoPeriodoGerado.setText("");
        jtxfDataInicialDoPeriodoGerado.setBounds(new Rectangle(98, 25, 92, 21));
        jtxfDataInicialDoPeriodoGerado.setEditable(false);
        jtxfDataInicialDoPeriodoGerado.setBackground(Color.GREEN);
        jtxfDataInicialDoPeriodoGerado.setFocusable(false);

        jtxfFimDoPeriodoGerado.setText("");
        jtxfFimDoPeriodoGerado.setBounds(new Rectangle(98, 59, 92, 21));
        jtxfFimDoPeriodoGerado.setEditable(false);
        jtxfFimDoPeriodoGerado.setBackground(Color.GREEN);
        jtxfFimDoPeriodoGerado.setFocusable(false);

        jPanel3.add(jlblDataInicialDoPeriodoGerado);
        jPanel3.add(jlblDataFinalDoPeriodoGerado);
        jPanel3.add(jtxfDataInicialDoPeriodoGerado);
        jPanel3.add(jtxfFimDoPeriodoGerado);

        // Painel 4: Exercício Contábil
        jlblInicioDoPeriodo.setFont(fonteLabel);
        jlblInicioDoPeriodo.setText("Início do Exercício");
        jlblInicioDoPeriodo.setBounds(new Rectangle(15, 29, 110, 15));

        jlblFimDoPeriodo.setFont(fonteLabel);
        jlblFimDoPeriodo.setText("Fim do Exercício");
        jlblFimDoPeriodo.setBounds(new Rectangle(15, 60, 110, 15));

        jtxfInicioDoPeriodo.setText("");
        jtxfInicioDoPeriodo.setBounds(new Rectangle(128, 26, 92, 21));
        jtxfInicioDoPeriodo.setEditable(false);
        jtxfInicioDoPeriodo.setBackground(Color.CYAN);
        jtxfInicioDoPeriodo.setFocusable(false);

        jtxfFimDoPeriodo.setText("");
        jtxfFimDoPeriodo.setBounds(new Rectangle(128, 56, 92, 21));
        jtxfFimDoPeriodo.setEditable(false);
        jtxfFimDoPeriodo.setBackground(Color.CYAN);
        jtxfFimDoPeriodo.setFocusable(false);

        jpnlPeriodoContabil.add(jlblInicioDoPeriodo);
        jpnlPeriodoContabil.add(jlblFimDoPeriodo);
        jpnlPeriodoContabil.add(jtxfInicioDoPeriodo);
        jpnlPeriodoContabil.add(jtxfFimDoPeriodo);

        // Painel 5: Teste de Somas
        jlblSaldoAnterior.setFont(fonteLabel);
        jlblSaldoAnterior.setText("Saldo Anterior");
        jlblSaldoAnterior.setBounds(new Rectangle(27, 21, 120, 15));

        configurarCampoSoma(jtxfSaldoAnterior, 29, 40, 155);

        jlblMovimentoDebito.setFont(fonteLabel);
        jlblMovimentoDebito.setText("Movimento Débito");
        jlblMovimentoDebito.setBounds(new Rectangle(27, 69, 153, 15));

        configurarCampoSoma(jtxfMovimentoDebito, 29, 87, 155);

        jlblMovimentoCredito.setFont(fonteLabel);
        jlblMovimentoCredito.setText("Movimento Crédito");
        jlblMovimentoCredito.setBounds(new Rectangle(27, 112, 153, 15));

        configurarCampoSoma(jtxfMovimentoCredito, 29, 129, 155);

        jlblSaldoAtual.setFont(fonteLabel);
        jlblSaldoAtual.setText("Saldo Atual");
        jlblSaldoAtual.setBounds(new Rectangle(27, 153, 151, 15));

        configurarCampoSoma(jtxfSaldoAtual, 29, 173, 155);

        jrbtnSoContasAnaliticas = new JRadioButton(acaoSoContasAnaliticas);
        jrbtnSoContasAnaliticas.setFont(fonteLabel);
        jrbtnSoContasAnaliticas.setMargin(new Insets(2, 1, 2, 12));
        jrbtnSoContasAnaliticas.setSelected(false);
        jrbtnSoContasAnaliticas.setBounds(new Rectangle(25, 206, 165, 23));
        jrbtnSoContasAnaliticas.setActionCommand("analiticas");
        jrbtnSoContasAnaliticas.setFocusable(false);

        jrbtnSomarTodasAsContas = new JRadioButton(acaoSomarTodasAsContas);
        jrbtnSomarTodasAsContas.setFont(fonteLabel);
        jrbtnSomarTodasAsContas.setMargin(new Insets(2, 1, 2, 1));
        jrbtnSomarTodasAsContas.setSelected(true);
        jrbtnSomarTodasAsContas.setBounds(new Rectangle(25, 230, 168, 23));
        jrbtnSomarTodasAsContas.setActionCommand("todas");
        jrbtnSomarTodasAsContas.setFocusable(false);

        group.add(jrbtnSoContasAnaliticas);
        group.add(jrbtnSomarTodasAsContas);

        jbtnTestarSomas.setBounds(new Rectangle(44, 268, 126, 25));
        jbtnTestarSomas.setFont(fonteLabel);
        jbtnTestarSomas.setMargin(margemMin);
        jbtnTestarSomas.setText("Testar Somas F2");
        jbtnTestarSomas.setFocusable(false);

        jpnlTesteDeSomas.add(jlblSaldoAnterior);
        jpnlTesteDeSomas.add(jtxfSaldoAnterior);
        jpnlTesteDeSomas.add(jlblMovimentoDebito);
        jpnlTesteDeSomas.add(jtxfMovimentoDebito);
        jpnlTesteDeSomas.add(jlblMovimentoCredito);
        jpnlTesteDeSomas.add(jtxfMovimentoCredito);
        jpnlTesteDeSomas.add(jlblSaldoAtual);
        jpnlTesteDeSomas.add(jtxfSaldoAtual);
        jpnlTesteDeSomas.add(jrbtnSoContasAnaliticas);
        jpnlTesteDeSomas.add(jrbtnSomarTodasAsContas);
        jpnlTesteDeSomas.add(jbtnTestarSomas);

        // Botão Voltar
        jbtnVoltar.setBounds(new Rectangle(315, 254, 92, 25));
        jbtnVoltar.setFont(fonteLabel);
        jbtnVoltar.setMargin(margemMin);
        jbtnVoltar.setText("Voltar F4");
        jbtnVoltar.setFocusable(false);

        contentPane.add(jpnlDataInicialEFinal);
        contentPane.add(jpnlGerarDadosBasicos);
        contentPane.add(jPanel3);
        contentPane.add(jpnlPeriodoContabil);
        contentPane.add(jpnlTesteDeSomas);
        contentPane.add(jbtnVoltar);

        // Listeners
        jbtnVoltar.addActionListener(e -> voltar());
        jbtnValidarDatas.addActionListener(e -> validarDatas());
        jbtnDadosDoPeriodoAGerar.addActionListener(e -> dadosDoPeriodoAGerar());
        jbtnTestarSomas.addActionListener(e -> testarSomas());
    }

    private void configurarCampoSoma(JTextField campo, int x, int y, int largura) {
        campo.setText("");
        campo.setHorizontalAlignment(SwingConstants.RIGHT);
        campo.setBounds(new Rectangle(x, y, largura, 21));
        campo.setEditable(false);
        campo.setBackground(Color.orange);
        campo.setFocusable(false);
    }

    private void configurarAtalhosTeclado() {
        registrarAtalho(KeyEvent.VK_F2,     "testarSomas",  this::testarSomas);
        registrarAtalho(KeyEvent.VK_F3,     "validarDatas", this::validarDatas);
        registrarAtalho(KeyEvent.VK_F4,     "voltarF4",     this::voltar);
        registrarAtalho(KeyEvent.VK_ESCAPE, "voltarEsc",    this::voltar);
        registrarAtalho(KeyEvent.VK_F8,     "gerarPeriodo", this::dadosDoPeriodoAGerar);
        registrarAtalho(KeyEvent.VK_F12,    "focoDataIni",  () -> jtxfDataInicial.requestFocusInWindow());
    }

    private void registrarAtalho(int keyCode, String nomeAcao, Runnable acao) {
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(keyCode, 0), nomeAcao);
        getRootPane().getActionMap().put(nomeAcao, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                acao.run();
            }
        });
    }

    private void atualizarDatasExibidas() {
        jtxfInicioDoPeriodo.setText(ValidadorData.formatarParaExibicao(strInicioDoPeriodo));
        jtxfFimDoPeriodo.setText(ValidadorData.formatarParaExibicao(strFimDoPeriodo));

        String iniGerado = uPlanoContas.obterDataInicial(null, "/");
        String fimGerado = uPlanoContas.obterDataFinal(null, "/");
        jtxfDataInicialDoPeriodoGerado.setText(iniGerado.isEmpty() ? "--/--/----" : iniGerado);
        jtxfFimDoPeriodoGerado.setText(fimGerado.isEmpty() ? "--/--/----" : fimGerado);
    }

    // ==================== Ações dos Botões ====================

    /**
     * F2: Executa o teste de somas (Saldo Anterior, Mov. Débito, Mov. Crédito e Saldo Atual).
     */
    public void testarSomas() {
        String choice = group.getSelection() != null
                ? group.getSelection().getActionCommand()
                : "todas";
        bolSoAnaliticas = "analiticas".equals(choice);

        jtxfSaldoAnterior.setText(uPlanoContas.testarSomas(null, 1, bolSoAnaliticas));
        jtxfMovimentoDebito.setText(uPlanoContas.testarSomas(null, 2, bolSoAnaliticas));
        jtxfMovimentoCredito.setText(uPlanoContas.testarSomas(null, 3, bolSoAnaliticas));
        jtxfSaldoAtual.setText(uPlanoContas.testarSomas(null, 4, bolSoAnaliticas));
    }

    /**
     * F4: Fecha a tela sem encerrar a aplicação principal.
     */
    public void voltar() {
        dispose();
    }

    /**
     * F3: Valida Data Inicial e Data Final contra o calendário e contra o Exercício Contábil.
     */
    public void validarDatas() {
        bolValidarDatasOK = false;

        if (strInicioDoPeriodo.isEmpty() || strFimDoPeriodo.isEmpty()) {
            carregarExercicioContabil("", "");
            atualizarDatasExibidas();
        }
        if (strInicioDoPeriodo.isEmpty() || strFimDoPeriodo.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "O Exercício Contábil não está configurado em Parâmetros Variáveis.",
                    "Exercício Não Configurado",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        String dataIni = ValidadorData.validarEConverterComPopup(this, jtxfDataInicial.getText(), "Data Inicial");
        if (dataIni == null) {
            jtxfDataInicial.requestFocusInWindow();
            return;
        }

        String dataFim = ValidadorData.validarEConverterComPopup(this, jtxfDataFinal.getText(), "Data Final");
        if (dataFim == null) {
            jtxfDataFinal.requestFocusInWindow();
            return;
        }

        atualizandoCampos = true;
        try {
            jtxfDataInicial.setText(ValidadorData.formatarParaExibicao(dataIni));
            jtxfDataFinal.setText(ValidadorData.formatarParaExibicao(dataFim));
        } finally {
            atualizandoCampos = false;
        }

        if (!ValidadorData.isPeriodoValido(dataIni, dataFim)) {
            JOptionPane.showMessageDialog(
                    this,
                    "A Data Inicial não pode ser posterior à Data Final.",
                    "Período Inválido",
                    JOptionPane.ERROR_MESSAGE);
            jtxfDataInicial.requestFocusInWindow();
            return;
        }

        if (!ValidadorData.isDataDentroDoPeriodo(dataIni, strInicioDoPeriodo, strFimDoPeriodo)) {
            JOptionPane.showMessageDialog(
                    this,
                    "A Data Inicial (" + ValidadorData.formatarParaExibicao(dataIni)
                            + ") está fora do Exercício Contábil ("
                            + ValidadorData.formatarParaExibicao(strInicioDoPeriodo) + " a "
                            + ValidadorData.formatarParaExibicao(strFimDoPeriodo) + ").",
                    "Data Fora do Exercício",
                    JOptionPane.ERROR_MESSAGE);
            jtxfDataInicial.requestFocusInWindow();
            return;
        }

        if (!ValidadorData.isDataDentroDoPeriodo(dataFim, strInicioDoPeriodo, strFimDoPeriodo)) {
            JOptionPane.showMessageDialog(
                    this,
                    "A Data Final (" + ValidadorData.formatarParaExibicao(dataFim)
                            + ") está fora do Exercício Contábil ("
                            + ValidadorData.formatarParaExibicao(strInicioDoPeriodo) + " a "
                            + ValidadorData.formatarParaExibicao(strFimDoPeriodo) + ").",
                    "Data Fora do Exercício",
                    JOptionPane.ERROR_MESSAGE);
            jtxfDataFinal.requestFocusInWindow();
            return;
        }

        dataInicialValidadaAAAAMMDD = dataIni;
        dataFinalValidadaAAAAMMDD   = dataFim;
        bolValidarDatasOK = true;

        JOptionPane.showMessageDialog(
                this,
                "Datas validadas com sucesso ("
                        + ValidadorData.formatarParaExibicao(dataIni) + " a "
                        + ValidadorData.formatarParaExibicao(dataFim)
                        + ").\nClique em 'Dados Do Período a Gerar (F8)' para prosseguir.",
                "Datas Válidas",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * F8: Gera os saldos iniciais, movimentos e saldos finais do período no Plano de Contas (H2).
     */
    public void dadosDoPeriodoAGerar() {
        if (!bolValidarDatasOK) {
            JOptionPane.showMessageDialog(
                    this,
                    "Valide as Datas (F3) antes de gerar os dados do período.",
                    "Validação Obrigatória",
                    JOptionPane.WARNING_MESSAGE);
            jtxfDataInicial.requestFocusInWindow();
            return;
        }

        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            int resultado = uPlanoContas.gerarPeriodoNovo(
                    null, dataInicialValidadaAAAAMMDD, dataFinalValidadaAAAAMMDD);
            if (resultado > 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Erro ao gerar dados do período no Plano de Contas (código " + resultado + ").",
                        "Erro ao Gerar Período",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            bolValidarDatasOK = false;
            atualizarDatasExibidas();

            jrbtnSomarTodasAsContas.setSelected(true);
            bolSoAnaliticas = false;
            testarSomas();

            JOptionPane.showMessageDialog(
                    this,
                    "Período " + ValidadorData.formatarParaExibicao(dataInicialValidadaAAAAMMDD)
                            + " a " + ValidadorData.formatarParaExibicao(dataFinalValidadaAAAAMMDD)
                            + " gerado com sucesso no Plano de Contas!",
                    "Gerar Novo Período",
                    JOptionPane.INFORMATION_MESSAGE);
        } finally {
            setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
        }
    }

    // ==================== Actions de RadioButton ====================

    public class SoContasAnaliticas extends AbstractAction {
        public SoContasAnaliticas() {
            putValue(NAME, "Só Contas Analíticas");
            putValue(MNEMONIC_KEY, KeyEvent.VK_S);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            bolSoAnaliticas = true;
        }
    }

    public class SomarTodasAsContas extends AbstractAction {
        public SomarTodasAsContas() {
            putValue(NAME, "Somar Todas Contas");
            putValue(MNEMONIC_KEY, KeyEvent.VK_T);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            bolSoAnaliticas = false;
        }
    }

    // ==================== Política de Foco ====================

    class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy {
        @Override
        public Component getComponentAfter(Container focusCycleRoot, Component aComponent) {
            if (aComponent.equals(jtxfDataInicial)) {
                return jtxfDataFinal;
            }
            return jtxfDataInicial;
        }

        @Override
        public Component getComponentBefore(Container focusCycleRoot, Component aComponent) {
            if (aComponent.equals(jtxfDataFinal)) {
                return jtxfDataInicial;
            }
            return jtxfDataFinal;
        }

        @Override
        public Component getDefaultComponent(Container focusCycleRoot) {
            return jtxfDataInicial;
        }

        @Override
        public Component getLastComponent(Container focusCycleRoot) {
            return jtxfDataFinal;
        }

        @Override
        public Component getFirstComponent(Container focusCycleRoot) {
            return jtxfDataInicial;
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Teste Gerar Novo Período");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            UParamVar pv = new UParamVar();
            new GerarDadosBasicosGui(
                    frame, "Gerar Novo Período", "Versao JDialog",
                    pv.obterDataInicial(), pv.obterDataFinal());
            frame.dispose();
        });
    }
}
