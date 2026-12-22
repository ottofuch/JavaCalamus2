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
import java.awt.SystemColor;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;

/**
 * Módulo Folha: Mostrar Tabela de Lançamentos (ConsultarLancamentosGui).
 * Acessado via Raiz -> Lançamentos -> Partida Simples -> Mostrar Tabela de Lançamentos.
 *
 * Java 17 LTS + H2 Database (SelectApp) + Swing 100% em código puro (sem .form).
 * Preserva os nomes de componentes e o layout original da tela.
 */
public class ConsultarLancamentosGui extends JDialog {

    private static final BigDecimal ZERO_MOEDA = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

    private static final Set<String> PALAVRAS_SQL_PROIBIDAS = Set.of(
            "INSERT", "UPDATE", "DELETE", "DROP", "ALTER", "TRUNCATE",
            "CREATE", "MERGE", "GRANT", "REVOKE", "CALL", "SCRIPT",
            "RUNSCRIPT", "EXECUTE", "EXEC", "SHUTDOWN", "BACKUP",
            "CSVWRITE", "FILE_WRITE", "SUM", "COUNT"
    );

    private static final Pattern PADRAO_IDENTIFICADOR = Pattern.compile("\\b([A-Z_][A-Z0-9_]*)\\b");
    private static final Pattern PADRAO_INICIO_SELECT = Pattern.compile("^SELECT\\b");
    private static final Pattern PADRAO_INICIO_WITH   = Pattern.compile("^WITH\\b");
    private static final Pattern PADRAO_CONTEM_SELECT = Pattern.compile("\\bSELECT\\b");

    private static final String SELECT_BASE =
            "SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo, "
            + "valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula, "
            + "nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida "
            + "FROM lancamentos ";

    int intPosicao = 0;

    protected JTable m_table;
    protected LancamentosTableData m_data;
    protected JLabel m_title;

    String strConsultaSQL = "";

    JPanel contentPane;
    JButton jbtnInicio = new JButton();

    JPanel jPanel1 = new JPanel();
    Border border1;
    TitledBorder titledBorder1;
    JTextArea jtaTextoSQL = new JTextArea();

    JScrollPane jscrollppsSQL = new JScrollPane();

    Border border2;
    JPanel jPanel2 = new JPanel();
    Border border3;
    TitledBorder titledBorder2;
    JScrollPane jscrollpps = new JScrollPane();

    JButton jbtnAnterior                     = new JButton();
    JButton jbtnSeguinte                     = new JButton();
    JButton jbtnFim                          = new JButton();
    JButton jbtnVoltar                       = new JButton();
    JButton jbtnSaldoDeUmaConta              = new JButton();
    JButton jbtnSaldoDeUmPeriodo             = new JButton();
    JButton jbtnPesquisaComplementoHistorico = new JButton();
    JButton jbtnSaldoDeUmaData               = new JButton();
    JButton jbtnSomatorioDeLancamentos       = new JButton();
    JButton jbtnSomaDeLancamentosMultiplos   = new JButton();
    JButton jbtnExecutarSQL                  = new JButton();

    JButton jbtnConsultarPlanoDeContas       = new JButton();
    JButton jbtnConsultarHistoricos          = new JButton();
    JButton jbtnSalvarConsulta               = new JButton();
    JButton jbtnRecuperarConsulta            = new JButton();
    JButton jbtnSalvarTabela                 = new JButton();
    JButton jbtnReiniciarTabela              = new JButton();
    JButton jbtnPlanilhaExterna              = new JButton();

    JLabel jlblResultado    = new JLabel();
    JLabel jlblContaUm      = new JLabel();
    JLabel klblPrimeiraData = new JLabel();
    JLabel jlblCampoUm      = new JLabel();
    JLabel jlblCampo2       = new JLabel();
    JLabel jlblSegundaData  = new JLabel();
    JLabel jlblCampoTres    = new JLabel();
    JLabel jlblSaldoInicial = new JLabel();
    JLabel jlblDebito       = new JLabel();
    JLabel jlblCredito      = new JLabel();
    JLabel jlblSaldoFinal   = new JLabel();

    JTextField jtxfCampoUm      = new JTextField();
    JTextField jtxfCampoDois    = new JTextField();
    JTextField jtxfCampoTres    = new JTextField();
    JTextField jtxfSaldoInicial = new JTextField();
    JTextField jtxfDebitos      = new JTextField();
    JTextField jtxfCreditos     = new JTextField();
    JTextField jtxfSaldoFinal   = new JTextField();

    private final Action acaoSomatorioDeLancamentos       = new SomatorioDeLancamentos();
    private final Action acaoSomaDeLancamentosMultiplos   = new SomaDeLancamentosMultiplos();
    private final Action acaoPesquisaComplementoHistorico = new PesquisaComplementoHistorico();
    private final Action acaoExecutarSQL                  = new ExecutarSQL();
    private final Action acaoSaldoDeUmaData               = new SaldoDeUmaData();
    private final Action acaoSaldoDeUmPeriodo             = new SaldoDeUmPeriodo();

    private final Action acaoConsultarPlanoDeContas       = new ConsultarPlanoDeContas();
    private final Action acaoConsultarHistoricos          = new ConsultarHistoricos();
    private final Action acaoSalvarConsulta               = new SalvarConsulta();
    private final Action acaoRecuperarConsulta            = new RecuperarConsulta();
    private final Action acaoSalvarTabela                 = new SalvarTabela();
    private final Action acaoReiniciarTabela              = new ReiniciarTabela();
    private final Action acaoPlanilhaExterna              = new PlanilhaExterna();

    private final ULancamentos uLancamentos = new ULancamentos();
    private final ULancamAux uLancamAux     = new ULancamAux();

    private MyOwnFocusTraversalPolicy newPolicy;

    // ==================== Construtores ====================

    public ConsultarLancamentosGui(Frame f, String title, String message) {
        super(f, title == null || title.isBlank() ? "Consultar Tabela de Lançamentos" : title, true);
        executarConsultarLancamentosGui();
    }

    public ConsultarLancamentosGui(Frame f, String title, String message, Connection con) {
        this(f, title, message);
    }

    public ConsultarLancamentosGui(JDialog f, String title, String message) {
        super(f, title == null || title.isBlank() ? "Consultar Tabela de Lançamentos" : title, true);
        executarConsultarLancamentosGui();
    }

    public ConsultarLancamentosGui(JDialog f, String title, String message, Connection con) {
        this(f, title, message);
    }

    // ==================== Inicialização ====================

    private void executarConsultarLancamentosGui() {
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
        carregarTodosLancamentos();

        jtxfCampoUm.requestFocusInWindow();
        setVisible(true);
    }

    private void montarInterface() {
        contentPane = (JPanel) getContentPane();
        contentPane.setLayout(null);

        border1 = BorderFactory.createLineBorder(SystemColor.controlText, 1);
        titledBorder1 = new TitledBorder(
                border1, " Consultar Lançamentos ", TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Dialog", Font.PLAIN, 11));

        border2 = BorderFactory.createLineBorder(Color.black, 0);

        border3 = BorderFactory.createLineBorder(SystemColor.controlText, 1);
        titledBorder2 = new TitledBorder(
                border3, " Somas ou Saldos ", TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Dialog", Font.PLAIN, 11));

        setSize(new Dimension(710, 505));
        setTitle("Calamus 2 - Consultar Tabela de Lançamentos");
        setResizable(false);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        Dimension frameSize = getSize();
        setLocation(
                Math.max(0, (screenSize.width - frameSize.width) / 2),
                Math.max(0, (screenSize.height - frameSize.height) / 2));

        // Botões de navegação + Voltar F4
        Font fonteNav = new Font("Dialog", Font.PLAIN, 12);
        Font fontePequena = new Font("Dialog", Font.PLAIN, 10);
        Insets margemMin = new Insets(2, 1, 2, 1);

        jbtnInicio.setBounds(new Rectangle(16, 10, 48, 25));
        jbtnInicio.setFont(fonteNav);
        jbtnInicio.setText("<<");
        jbtnInicio.setMargin(margemMin);
        jbtnInicio.setFocusable(false);

        jbtnAnterior.setBounds(new Rectangle(65, 10, 48, 25));
        jbtnAnterior.setFont(fonteNav);
        jbtnAnterior.setText("<");
        jbtnAnterior.setMargin(margemMin);
        jbtnAnterior.setFocusable(false);

        jbtnSeguinte.setBounds(new Rectangle(113, 10, 48, 25));
        jbtnSeguinte.setFont(fonteNav);
        jbtnSeguinte.setText(">");
        jbtnSeguinte.setMargin(margemMin);
        jbtnSeguinte.setFocusable(false);

        jbtnFim.setBounds(new Rectangle(162, 10, 48, 25));
        jbtnFim.setFont(fonteNav);
        jbtnFim.setText(">>");
        jbtnFim.setMargin(margemMin);
        jbtnFim.setFocusable(false);

        jbtnVoltar.setBounds(new Rectangle(217, 10, 84, 25));
        jbtnVoltar.setFont(fonteNav);
        jbtnVoltar.setText("Voltar F4");
        jbtnVoltar.setMargin(margemMin);
        jbtnVoltar.setFocusable(false);

        // Editor SQL personalizado (somente leitura)
        jtaTextoSQL.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 11));
        jtaTextoSQL.setBorder(border2);
        jtaTextoSQL.setText("");
        jtaTextoSQL.setLineWrap(true);
        jtaTextoSQL.setWrapStyleWord(true);

        jscrollppsSQL.setBorder(BorderFactory.createLineBorder(Color.black));
        jscrollppsSQL.setBounds(new Rectangle(16, 41, 285, 74));
        jscrollppsSQL.setFocusable(false);
        jscrollppsSQL.setViewportView(jtaTextoSQL);

        // Botões auxiliares à esquerda
        jbtnConsultarPlanoDeContas = new JButton(acaoConsultarPlanoDeContas);
        jbtnConsultarPlanoDeContas.setBounds(new Rectangle(16, 120, 94, 25));
        jbtnConsultarPlanoDeContas.setFont(fontePequena);
        jbtnConsultarPlanoDeContas.setMargin(margemMin);
        jbtnConsultarPlanoDeContas.setFocusable(false);

        jbtnConsultarHistoricos = new JButton(acaoConsultarHistoricos);
        jbtnConsultarHistoricos.setBounds(new Rectangle(113, 120, 84, 25));
        jbtnConsultarHistoricos.setFont(fontePequena);
        jbtnConsultarHistoricos.setMargin(margemMin);
        jbtnConsultarHistoricos.setFocusable(false);

        jbtnSalvarConsulta = new JButton(acaoSalvarConsulta);
        jbtnSalvarConsulta.setBounds(new Rectangle(200, 120, 104, 25));
        jbtnSalvarConsulta.setFont(fontePequena);
        jbtnSalvarConsulta.setMargin(margemMin);
        jbtnSalvarConsulta.setFocusable(false);

        jbtnRecuperarConsulta = new JButton(acaoRecuperarConsulta);
        jbtnRecuperarConsulta.setBounds(new Rectangle(200, 147, 104, 25));
        jbtnRecuperarConsulta.setFont(fontePequena);
        jbtnRecuperarConsulta.setMargin(margemMin);
        jbtnRecuperarConsulta.setFocusable(false);

        jbtnSalvarTabela = new JButton(acaoSalvarTabela);
        jbtnSalvarTabela.setBounds(new Rectangle(200, 174, 104, 25));
        jbtnSalvarTabela.setFont(fontePequena);
        jbtnSalvarTabela.setMargin(margemMin);
        jbtnSalvarTabela.setFocusable(false);

        jbtnReiniciarTabela = new JButton(acaoReiniciarTabela);
        jbtnReiniciarTabela.setBounds(new Rectangle(200, 201, 104, 25));
        jbtnReiniciarTabela.setFont(fontePequena);
        jbtnReiniciarTabela.setMargin(margemMin);
        jbtnReiniciarTabela.setFocusable(false);

        jbtnPlanilhaExterna = new JButton(acaoPlanilhaExterna);
        jbtnPlanilhaExterna.setBounds(new Rectangle(200, 228, 104, 25));
        jbtnPlanilhaExterna.setFont(fontePequena);
        jbtnPlanilhaExterna.setMargin(margemMin);
        jbtnPlanilhaExterna.setFocusable(false);

        jlblResultado.setFont(fontePequena);
        jlblResultado.setText("Resultado:");
        jlblResultado.setBounds(new Rectangle(18, 150, 175, 16));

        // Painel Somas ou Saldos (jPanel2)
        jPanel2.setBorder(titledBorder2);
        jPanel2.setBounds(new Rectangle(16, 166, 181, 88));
        jPanel2.setLayout(null);

        jlblSaldoInicial.setFont(fontePequena);
        jlblSaldoInicial.setText("Saldo Inicial");
        jlblSaldoInicial.setBounds(new Rectangle(6, 15, 62, 16));

        jlblDebito.setFont(fontePequena);
        jlblDebito.setText("Débito");
        jlblDebito.setBounds(new Rectangle(6, 33, 62, 16));

        jlblCredito.setFont(fontePequena);
        jlblCredito.setText("Crédito");
        jlblCredito.setBounds(new Rectangle(6, 51, 62, 16));

        jlblSaldoFinal.setFont(fontePequena);
        jlblSaldoFinal.setText("Saldo Final");
        jlblSaldoFinal.setBounds(new Rectangle(6, 68, 62, 16));

        configurarCampoTotal(jtxfSaldoInicial, 68, 14);
        configurarCampoTotal(jtxfDebitos,      68, 32);
        configurarCampoTotal(jtxfCreditos,     68, 50);
        configurarCampoTotal(jtxfSaldoFinal,   68, 68);

        jPanel2.add(jlblSaldoInicial);
        jPanel2.add(jlblDebito);
        jPanel2.add(jlblCredito);
        jPanel2.add(jlblSaldoFinal);
        jPanel2.add(jtxfSaldoInicial);
        jPanel2.add(jtxfDebitos);
        jPanel2.add(jtxfCreditos);
        jPanel2.add(jtxfSaldoFinal);

        // Painel Consultar Lançamentos (jPanel1)
        jPanel1.setFont(fontePequena);
        jPanel1.setBorder(titledBorder1);
        jPanel1.setBounds(new Rectangle(316, 17, 374, 236));
        jPanel1.setLayout(null);

        jbtnSaldoDeUmaConta.setBounds(new Rectangle(14, 21, 168, 26));
        jbtnSaldoDeUmaConta.setFont(fontePequena);
        jbtnSaldoDeUmaConta.setText("Saldo de Uma Conta F2");
        jbtnSaldoDeUmaConta.setMargin(margemMin);
        jbtnSaldoDeUmaConta.setFocusable(false);

        jbtnSaldoDeUmPeriodo = new JButton(acaoSaldoDeUmPeriodo);
        jbtnSaldoDeUmPeriodo.setBounds(new Rectangle(188, 21, 168, 26));
        jbtnSaldoDeUmPeriodo.setFont(fontePequena);
        jbtnSaldoDeUmPeriodo.setMargin(margemMin);
        jbtnSaldoDeUmPeriodo.setFocusable(false);

        jbtnPesquisaComplementoHistorico = new JButton(acaoPesquisaComplementoHistorico);
        jbtnPesquisaComplementoHistorico.setBounds(new Rectangle(14, 49, 168, 26));
        jbtnPesquisaComplementoHistorico.setFont(fontePequena);
        jbtnPesquisaComplementoHistorico.setMargin(margemMin);
        jbtnPesquisaComplementoHistorico.setFocusable(false);

        jbtnSaldoDeUmaData = new JButton(acaoSaldoDeUmaData);
        jbtnSaldoDeUmaData.setBounds(new Rectangle(188, 49, 168, 26));
        jbtnSaldoDeUmaData.setFont(fontePequena);
        jbtnSaldoDeUmaData.setMargin(margemMin);
        jbtnSaldoDeUmaData.setFocusable(false);

        jbtnSomatorioDeLancamentos = new JButton(acaoSomatorioDeLancamentos);
        jbtnSomatorioDeLancamentos.setBounds(new Rectangle(14, 77, 168, 26));
        jbtnSomatorioDeLancamentos.setFont(fontePequena);
        jbtnSomatorioDeLancamentos.setMargin(margemMin);
        jbtnSomatorioDeLancamentos.setFocusable(false);

        jbtnSomaDeLancamentosMultiplos = new JButton(acaoSomaDeLancamentosMultiplos);
        jbtnSomaDeLancamentosMultiplos.setBounds(new Rectangle(188, 77, 168, 26));
        jbtnSomaDeLancamentosMultiplos.setFont(fontePequena);
        jbtnSomaDeLancamentosMultiplos.setMargin(margemMin);
        jbtnSomaDeLancamentosMultiplos.setFocusable(false);

        jlblContaUm.setFont(fontePequena);
        jlblContaUm.setText("Conta, Clave ou Complemento (F12)");
        jlblContaUm.setBounds(new Rectangle(18, 112, 220, 16));

        jlblCampoUm.setFont(fontePequena);
        jlblCampoUm.setText("1.");
        jlblCampoUm.setBounds(new Rectangle(16, 130, 20, 16));

        jtxfCampoUm.setFont(new Font("Dialog", Font.PLAIN, 11));
        jtxfCampoUm.setBounds(new Rectangle(37, 128, 310, 20));

        klblPrimeiraData.setFont(fontePequena);
        klblPrimeiraData.setText("Primeira Data, Segunda Clave ou Segunda Conta");
        klblPrimeiraData.setBounds(new Rectangle(18, 149, 280, 16));

        jlblCampo2.setFont(fontePequena);
        jlblCampo2.setText("2.");
        jlblCampo2.setBounds(new Rectangle(16, 166, 20, 16));

        jtxfCampoDois.setFont(new Font("Dialog", Font.PLAIN, 11));
        jtxfCampoDois.setBounds(new Rectangle(37, 164, 310, 20));

        jlblSegundaData.setFont(fontePequena);
        jlblSegundaData.setText("Segunda Data");
        jlblSegundaData.setBounds(new Rectangle(18, 186, 125, 16));

        jlblCampoTres.setFont(fontePequena);
        jlblCampoTres.setText("3.");
        jlblCampoTres.setBounds(new Rectangle(16, 203, 20, 16));

        jtxfCampoTres.setFont(new Font("Dialog", Font.PLAIN, 11));
        jtxfCampoTres.setBounds(new Rectangle(37, 201, 130, 20));

        jbtnExecutarSQL = new JButton(acaoExecutarSQL);
        jbtnExecutarSQL.setBounds(new Rectangle(180, 194, 171, 28));
        jbtnExecutarSQL.setFont(fontePequena);
        jbtnExecutarSQL.setMargin(margemMin);
        jbtnExecutarSQL.setFocusable(false);

        jPanel1.add(jbtnSaldoDeUmaConta);
        jPanel1.add(jbtnSaldoDeUmPeriodo);
        jPanel1.add(jbtnPesquisaComplementoHistorico);
        jPanel1.add(jbtnSaldoDeUmaData);
        jPanel1.add(jbtnSomatorioDeLancamentos);
        jPanel1.add(jbtnSomaDeLancamentosMultiplos);
        jPanel1.add(jlblContaUm);
        jPanel1.add(klblPrimeiraData);
        jPanel1.add(jlblCampoUm);
        jPanel1.add(jlblCampo2);
        jPanel1.add(jlblSegundaData);
        jPanel1.add(jlblCampoTres);
        jPanel1.add(jtxfCampoUm);
        jPanel1.add(jtxfCampoDois);
        jPanel1.add(jtxfCampoTres);
        jPanel1.add(jbtnExecutarSQL);

        // Tabela de lançamentos (JTable + LancamentosTableData)
        m_data = new LancamentosTableData();
        m_title = new JLabel(m_data.getTitle(), SwingConstants.LEFT);
        m_title.setFont(new Font("Dialog", Font.BOLD, 11));

        m_table = new JTable(m_data);
        m_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        m_table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        m_table.setRowHeight(20);
        configurarColunasTabela();

        JTableHeader header = m_table.getTableHeader();
        header.setReorderingAllowed(false);

        jscrollpps.setBounds(new Rectangle(16, 263, 674, 196));
        jscrollpps.setViewportView(m_table);
        jscrollpps.getViewport().setBackground(m_table.getBackground());

        // Adiciona componentes ao contentPane
        contentPane.add(jbtnInicio);
        contentPane.add(jbtnAnterior);
        contentPane.add(jbtnSeguinte);
        contentPane.add(jbtnFim);
        contentPane.add(jbtnVoltar);
        contentPane.add(jscrollppsSQL);
        contentPane.add(jbtnConsultarPlanoDeContas);
        contentPane.add(jbtnConsultarHistoricos);
        contentPane.add(jbtnSalvarConsulta);
        contentPane.add(jbtnRecuperarConsulta);
        contentPane.add(jbtnSalvarTabela);
        contentPane.add(jbtnReiniciarTabela);
        contentPane.add(jbtnPlanilhaExterna);
        contentPane.add(jlblResultado);
        contentPane.add(jPanel2);
        contentPane.add(jPanel1);
        contentPane.add(jscrollpps);

        // Listeners diretos
        jbtnVoltar.addActionListener(e -> voltar());
        jbtnInicio.addActionListener(e -> inicio());
        jbtnAnterior.addActionListener(e -> anterior());
        jbtnSeguinte.addActionListener(e -> seguinte());
        jbtnFim.addActionListener(e -> fim());
        jbtnSaldoDeUmaConta.addActionListener(e -> saldoDeUmaConta());
    }

    private void configurarCampoTotal(JTextField campo, int x, int y) {
        campo.setFont(new Font("Dialog", Font.PLAIN, 10));
        campo.setText("");
        campo.setBounds(new Rectangle(x, y, 106, 17));
        campo.setEditable(false);
        campo.setFocusable(false);
        campo.setBackground(Color.orange);
        campo.setHorizontalAlignment(SwingConstants.RIGHT);
    }

    private void configurarColunasTabela() {
        DefaultTableCellRenderer renderMoeda = new DefaultTableCellRenderer() {
            @Override
            protected void setValue(Object value) {
                if (value instanceof BigDecimal bd) {
                    setText(formatarMoedaBR(bd));
                } else if (value instanceof Number n) {
                    setText(formatarMoedaBR(BigDecimal.valueOf(n.doubleValue())));
                } else {
                    super.setValue(value);
                }
            }
        };
        renderMoeda.setHorizontalAlignment(SwingConstants.RIGHT);

        for (int k = 0; k < m_data.getColumnCount(); k++) {
            TableColumn col = m_table.getColumnModel().getColumn(k);
            col.setPreferredWidth(LancamentosTableData.m_columns[k].m_width);
            if (k == 6 || k == 7) {
                col.setCellRenderer(renderMoeda);
            } else {
                DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
                renderer.setHorizontalAlignment(LancamentosTableData.m_columns[k].m_alignment);
                col.setCellRenderer(renderer);
            }
        }
    }

    private void configurarAtalhosTeclado() {
        registrarAtalho(KeyEvent.VK_F2,        "saldoConta",  this::saldoDeUmaConta);
        registrarAtalho(KeyEvent.VK_F4,        "voltarF4",    this::voltar);
        registrarAtalho(KeyEvent.VK_ESCAPE,    "voltarEsc",   this::voltar);
        registrarAtalho(KeyEvent.VK_F12,       "focoCampo1",  () -> jtxfCampoUm.requestFocusInWindow());
        registrarAtalho(KeyEvent.VK_HOME,      "inicio",      this::inicio);
        registrarAtalho(KeyEvent.VK_END,       "fim",         this::fim);
        registrarAtalho(KeyEvent.VK_PAGE_UP,   "seguinte",    this::seguinte);
        registrarAtalho(KeyEvent.VK_PAGE_DOWN, "anterior",    this::anterior);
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

    // ==================== Carga de Dados ====================

    private void carregarTodosLancamentos() {
        strConsultaSQL = LancamentosTableData.SQL_PADRAO;
        carregarConsulta(LancamentosTableData.SQL_PADRAO);
    }

    private void carregarConsulta(String sql, Object... parametros) {
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            if (parametros != null && parametros.length > 0) {
                m_data.retrieveDataComParametros(sql, parametros);
            } else {
                m_data.retrieveDataPCLTD(sql);
            }
            m_title.setText(m_data.getTitle());
            jlblResultado.setText("Resultado: " + m_data.getRowCount() + " registro(s)");
            if (m_data.getRowCount() > 0) {
                selecionarLinha(0);
            } else {
                intPosicao = 0;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao consultar lançamentos no banco H2:\n" + ex.getMessage(),
                    "Erro de Consulta",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
        }
    }

    public void retrieveData() {
        String sql = (strConsultaSQL == null || strConsultaSQL.isBlank())
                ? LancamentosTableData.SQL_PADRAO
                : strConsultaSQL;
        carregarConsulta(sql);
    }

    private BigDecimal somarBigDecimal(String sql, Object... parametros) throws SQLException {
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2.");
            }
            conn.setReadOnly(true);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                if (parametros != null) {
                    for (int i = 0; i < parametros.length; i++) {
                        Object p = parametros[i];
                        if (p instanceof Integer val) {
                            ps.setInt(i + 1, val);
                        } else if (p instanceof Long val) {
                            ps.setLong(i + 1, val);
                        } else {
                            ps.setString(i + 1, p == null ? "" : p.toString());
                        }
                    }
                }
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        BigDecimal bd = rs.getBigDecimal(1);
                        return bd == null ? ZERO_MOEDA : bd.setScale(2, RoundingMode.HALF_UP);
                    }
                }
            }
        }
        return ZERO_MOEDA;
    }

    private void limparTotais() {
        jtxfSaldoInicial.setText("");
        jtxfDebitos.setText("");
        jtxfCreditos.setText("");
        jtxfSaldoFinal.setText("");
    }

    // ==================== Navegação e Voltar ====================

    private void selecionarLinha(int novaPosicao) {
        int total = m_data.getRowCount();
        if (total <= 0) {
            intPosicao = 0;
            return;
        }
        intPosicao = Math.max(0, Math.min(novaPosicao, total - 1));
        m_table.setRowSelectionInterval(intPosicao, intPosicao);
        m_table.scrollRectToVisible(m_table.getCellRect(intPosicao, 0, true));
    }

    public void inicio() {
        selecionarLinha(0);
    }

    public void anterior() {
        selecionarLinha(intPosicao - 1);
    }

    public void seguinte() {
        selecionarLinha(intPosicao + 1);
    }

    public void fim() {
        selecionarLinha(m_data.getRowCount() - 1);
    }

    public void voltar() {
        dispose();
    }

    // ==================== Consultas Pré-Definidas ====================

    /**
     * F2: Saldo de Uma Conta em um Período (aceita código reduzido ou código contábil analítico).
     */
    public void saldoDeUmaConta() {
        limparTotais();

        String entradaConta = jtxfCampoUm.getText().trim();
        if (entradaConta.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Informe no Campo 1 o Código Reduzido ou o Código Contábil de uma conta Analítica.",
                    "Saldo de Uma Conta",
                    JOptionPane.WARNING_MESSAGE);
            jtxfCampoUm.requestFocusInWindow();
            return;
        }

        PlanoContasDados conta = resolverContaAnalitica(entradaConta);
        if (conta == null) {
            jtxfCampoUm.requestFocusInWindow();
            return;
        }

        int codRed = conta.getCODIGOREDUZIDO().intValue();
        jtxfCampoUm.setText(String.valueOf(codRed));

        String dataIni = ValidadorData.validarEConverterComPopup(this, jtxfCampoDois.getText(), "Primeira Data (Campo 2)");
        if (dataIni == null) {
            jtxfCampoDois.requestFocusInWindow();
            return;
        }
        String dataFim = ValidadorData.validarEConverterComPopup(this, jtxfCampoTres.getText(), "Segunda Data (Campo 3)");
        if (dataFim == null) {
            jtxfCampoTres.requestFocusInWindow();
            return;
        }
        if (!ValidadorData.isPeriodoValido(dataIni, dataFim)) {
            JOptionPane.showMessageDialog(
                    this,
                    "A Primeira Data não pode ser posterior à Segunda Data.",
                    "Período Inválido",
                    JOptionPane.ERROR_MESSAGE);
            jtxfCampoDois.requestFocusInWindow();
            return;
        }

        jtxfCampoDois.setText(ValidadorData.formatarParaExibicao(dataIni));
        jtxfCampoTres.setText(ValidadorData.formatarParaExibicao(dataFim));

        try {
            BigDecimal debIni = somarBigDecimal(
                    "SELECT COALESCE(SUM(valordebito), 0) FROM lancamentos WHERE debitoreduzido = ? AND datalancam < ?",
                    codRed, dataIni);
            BigDecimal credIni = somarBigDecimal(
                    "SELECT COALESCE(SUM(valorcredito), 0) FROM lancamentos WHERE creditoreduzido = ? AND datalancam < ?",
                    codRed, dataIni);
            BigDecimal saldoInicial = debIni.subtract(credIni).setScale(2, RoundingMode.HALF_UP);

            BigDecimal debMov = somarBigDecimal(
                    "SELECT COALESCE(SUM(valordebito), 0) FROM lancamentos WHERE debitoreduzido = ? AND datalancam >= ? AND datalancam <= ?",
                    codRed, dataIni, dataFim);
            BigDecimal credMov = somarBigDecimal(
                    "SELECT COALESCE(SUM(valorcredito), 0) FROM lancamentos WHERE creditoreduzido = ? AND datalancam >= ? AND datalancam <= ?",
                    codRed, dataIni, dataFim);
            BigDecimal saldoFinal = saldoInicial.add(debMov).subtract(credMov).setScale(2, RoundingMode.HALF_UP);

            jtxfSaldoInicial.setText(formatarMoedaBR(saldoInicial));
            jtxfDebitos.setText(formatarMoedaBR(debMov));
            jtxfCreditos.setText(formatarMoedaBR(credMov));
            jtxfSaldoFinal.setText(formatarMoedaBR(saldoFinal));

            carregarConsulta(
                    SELECT_BASE + "WHERE (debitoreduzido = ? OR creditoreduzido = ?) "
                            + "AND datalancam >= ? AND datalancam <= ? ORDER BY datalancam, clave",
                    codRed, codRed, dataIni, dataFim);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao apurar saldo da conta:\n" + ex.getMessage(),
                    "Erro de Consulta",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private PlanoContasDados resolverContaAnalitica(String entrada) {
        if (!entrada.matches("[0-9.]+")) {
            JOptionPane.showMessageDialog(
                    this,
                    "O Código da Conta deve conter apenas dígitos (0-9) e ponto (.).",
                    "Conta Inválida",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }

        PlanoContasDados conta;
        if (entrada.contains(".")) {
            conta = uLancamentos.buscarContaPorCodigoClassificacao(entrada);
            if (conta == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Código Contábil '" + entrada + "' não encontrado no Plano de Contas.",
                        "Conta Não Encontrada",
                        JOptionPane.ERROR_MESSAGE);
                return null;
            }
        } else {
            int codRed;
            try {
                codRed = Integer.parseInt(entrada);
                if (codRed <= 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Informe um Código Reduzido inteiro maior que zero.",
                        "Conta Inválida",
                        JOptionPane.ERROR_MESSAGE);
                return null;
            }
            conta = uLancamentos.buscarContaPorCodigoReduzido(codRed);
            if (conta == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Código Reduzido " + codRed + " não encontrado no Plano de Contas.",
                        "Conta Não Encontrada",
                        JOptionPane.ERROR_MESSAGE);
                return null;
            }
        }

        if (!"A".equalsIgnoreCase(conta.getTIPODECONTA())) {
            JOptionPane.showMessageDialog(
                    this,
                    "A conta " + conta.getCODIGODECLASSIFICACAO() + " (" + conta.getNOMEDACONTA()
                            + ") é do tipo '" + conta.getTIPODECONTA()
                            + "'. Informe uma conta Analítica ('A').",
                    "Conta Não Analítica",
                    JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return conta;
    }

    private void consultarSaldoPorIntervaloDatas(String dataIni, String dataFim) {
        try {
            BigDecimal debIni = somarBigDecimal(
                    "SELECT COALESCE(SUM(valordebito), 0) FROM lancamentos WHERE datalancam < ?", dataIni);
            BigDecimal credIni = somarBigDecimal(
                    "SELECT COALESCE(SUM(valorcredito), 0) FROM lancamentos WHERE datalancam < ?", dataIni);
            BigDecimal saldoInicial = debIni.subtract(credIni).setScale(2, RoundingMode.HALF_UP);

            BigDecimal debMov = somarBigDecimal(
                    "SELECT COALESCE(SUM(valordebito), 0) FROM lancamentos WHERE datalancam >= ? AND datalancam <= ?",
                    dataIni, dataFim);
            BigDecimal credMov = somarBigDecimal(
                    "SELECT COALESCE(SUM(valorcredito), 0) FROM lancamentos WHERE datalancam >= ? AND datalancam <= ?",
                    dataIni, dataFim);
            BigDecimal saldoFinal = saldoInicial.add(debMov).subtract(credMov).setScale(2, RoundingMode.HALF_UP);

            jtxfSaldoInicial.setText(formatarMoedaBR(saldoInicial));
            jtxfDebitos.setText(formatarMoedaBR(debMov));
            jtxfCreditos.setText(formatarMoedaBR(credMov));
            jtxfSaldoFinal.setText(formatarMoedaBR(saldoFinal));

            carregarConsulta(
                    SELECT_BASE + "WHERE datalancam >= ? AND datalancam <= ? ORDER BY datalancam, clave",
                    dataIni, dataFim);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao apurar saldo do período:\n" + ex.getMessage(),
                    "Erro de Consulta",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ==================== Validação SQL Somente Leitura ====================

    private static String validarSqlSomenteLeitura(String sqlOriginal) {
        if (sqlOriginal == null || sqlOriginal.isBlank()) {
            return "Digite uma consulta SELECT no campo SQL antes de executar.";
        }
        String sql = sqlOriginal.trim();
        if (sql.contains(";")) {
            return "O caractere ';' não é permitido (múltiplos comandos bloqueados).";
        }
        if (sql.contains("--") || sql.contains("/*") || sql.contains("*/")) {
            return "Comentários SQL ('--', '/*', '*/') não são permitidos.";
        }
        String semLiterais = removerLiteraisTexto(sql);
        if (semLiterais == null) {
            return "Consulta SQL inválida: aspas simples sem fechamento.";
        }
        String upper = semLiterais.trim().toUpperCase(Locale.ROOT);
        boolean iniciaSelect = PADRAO_INICIO_SELECT.matcher(upper).find();
        boolean iniciaWith = PADRAO_INICIO_WITH.matcher(upper).find();
        if (!iniciaSelect && !(iniciaWith && PADRAO_CONTEM_SELECT.matcher(upper).find())) {
            return "Apenas comandos SELECT sobre a tabela 'lancamentos' são permitidos.";
        }
        Matcher matcher = PADRAO_IDENTIFICADOR.matcher(upper);
        while (matcher.find()) {
            String token = matcher.group(1);
            if (PALAVRAS_SQL_PROIBIDAS.contains(token)) {
                return "O operador/comando '" + token + "' não é permitido nesta consulta.";
            }
        }
        return null;
    }

    private static String removerLiteraisTexto(String sql) {
        StringBuilder sb = new StringBuilder(sql.length());
        boolean emAspas = false;
        int len = sql.length();
        for (int i = 0; i < len; i++) {
            char c = sql.charAt(i);
            if (emAspas) {
                if (c == '\'') {
                    if (i + 1 < len && sql.charAt(i + 1) == '\'') {
                        i++;
                    } else {
                        emAspas = false;
                        sb.append(' ');
                    }
                }
            } else {
                if (c == '\'') {
                    emAspas = true;
                    sb.append(' ');
                } else {
                    sb.append(c);
                }
            }
        }
        return emAspas ? null : sb.toString();
    }

    private static String formatarMoedaBR(BigDecimal valor) {
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols(Locale.forLanguageTag("pt-BR"));
        simbolos.setDecimalSeparator(',');
        simbolos.setGroupingSeparator('.');
        DecimalFormat df = new DecimalFormat("#,##0.00", simbolos);
        BigDecimal bd = valor == null ? ZERO_MOEDA : valor.setScale(2, RoundingMode.HALF_UP);
        return df.format(bd);
    }

    // ==================== Actions (Alt + Tecla) ====================

    public class ExecutarSQL extends AbstractAction {
        public ExecutarSQL() {
            putValue(NAME, "Executar SQL");
            putValue(MNEMONIC_KEY, KeyEvent.VK_S);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            String sql = jtaTextoSQL.getText().trim();
            String erro = validarSqlSomenteLeitura(sql);
            if (erro != null) {
                JOptionPane.showMessageDialog(
                        ConsultarLancamentosGui.this, erro, "Consulta Não Permitida", JOptionPane.WARNING_MESSAGE);
                return;
            }
            strConsultaSQL = sql;
            jtxfCampoUm.setText("");
            jtxfCampoDois.setText("");
            jtxfCampoTres.setText("");
            limparTotais();
            carregarConsulta(sql);
        }
    }

    public class SomatorioDeLancamentos extends AbstractAction {
        public SomatorioDeLancamentos() {
            putValue(NAME, "Somatório de Lançamentos");
            putValue(MNEMONIC_KEY, KeyEvent.VK_L);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            limparTotais();
            jtxfCampoTres.setText("");

            String c1 = jtxfCampoUm.getText().trim();
            String c2 = jtxfCampoDois.getText().trim();
            if (c1.isEmpty() || c2.isEmpty()) {
                JOptionPane.showMessageDialog(
                        ConsultarLancamentosGui.this,
                        "Informe a Clave Inicial no Campo 1 e a Clave Final no Campo 2.",
                        "Somatório de Lançamentos",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            long claveIni;
            long claveFim;
            try {
                claveIni = Long.parseLong(c1);
                claveFim = Long.parseLong(c2);
                if (claveIni <= 0 || claveFim <= 0 || claveIni > claveFim) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        ConsultarLancamentosGui.this,
                        "As Claves dos Campos 1 e 2 devem ser números inteiros positivos (Clave 1 <= Clave 2).",
                        "Claves Inválidas",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                BigDecimal debIni = somarBigDecimal(
                        "SELECT COALESCE(SUM(valordebito), 0) FROM lancamentos WHERE clave < ?", claveIni);
                BigDecimal credIni = somarBigDecimal(
                        "SELECT COALESCE(SUM(valorcredito), 0) FROM lancamentos WHERE clave < ?", claveIni);
                BigDecimal saldoIni = debIni.subtract(credIni).setScale(2, RoundingMode.HALF_UP);

                BigDecimal debMov = somarBigDecimal(
                        "SELECT COALESCE(SUM(valordebito), 0) FROM lancamentos WHERE clave >= ? AND clave <= ?",
                        claveIni, claveFim);
                BigDecimal credMov = somarBigDecimal(
                        "SELECT COALESCE(SUM(valorcredito), 0) FROM lancamentos WHERE clave >= ? AND clave <= ?",
                        claveIni, claveFim);
                BigDecimal saldoFin = saldoIni.add(debMov).subtract(credMov).setScale(2, RoundingMode.HALF_UP);

                jtxfSaldoInicial.setText(formatarMoedaBR(saldoIni));
                jtxfDebitos.setText(formatarMoedaBR(debMov));
                jtxfCreditos.setText(formatarMoedaBR(credMov));
                jtxfSaldoFinal.setText(formatarMoedaBR(saldoFin));

                carregarConsulta(
                        SELECT_BASE + "WHERE clave >= ? AND clave <= ? ORDER BY clave",
                        claveIni, claveFim);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(
                        ConsultarLancamentosGui.this,
                        "Erro ao calcular somatório por claves:\n" + ex.getMessage(),
                        "Erro de Consulta",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public class SomaDeLancamentosMultiplos extends AbstractAction {
        public SomaDeLancamentosMultiplos() {
            putValue(NAME, "Soma de Lançam. Múltiplos");
            putValue(MNEMONIC_KEY, KeyEvent.VK_M);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            limparTotais();
            jtxfCampoDois.setText("");
            jtxfCampoTres.setText("");

            String c1 = jtxfCampoUm.getText().trim();
            if (c1.isEmpty()) {
                JOptionPane.showMessageDialog(
                        ConsultarLancamentosGui.this,
                        "Informe no Campo 1 o código CNPF (Não Primeira Fórmula) do Lançamento Múltiplo.",
                        "Lançamento Múltiplo",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            long cnpf;
            try {
                cnpf = Long.parseLong(c1);
                if (cnpf <= 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        ConsultarLancamentosGui.this,
                        "O código CNPF deve ser um número inteiro maior que zero.",
                        "CNPF Inválido",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                BigDecimal deb = somarBigDecimal(
                        "SELECT COALESCE(SUM(valordebito), 0) FROM lancamentos WHERE naoprimeiraformula = ?", cnpf);
                BigDecimal cred = somarBigDecimal(
                        "SELECT COALESCE(SUM(valorcredito), 0) FROM lancamentos WHERE naoprimeiraformula = ?", cnpf);
                BigDecimal dif = deb.subtract(cred).setScale(2, RoundingMode.HALF_UP);

                jtxfDebitos.setText(formatarMoedaBR(deb));
                jtxfCreditos.setText(formatarMoedaBR(cred));
                jtxfSaldoFinal.setText(formatarMoedaBR(dif));

                carregarConsulta(
                        SELECT_BASE + "WHERE naoprimeiraformula = ? ORDER BY clave", cnpf);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(
                        ConsultarLancamentosGui.this,
                        "Erro ao consultar lançamento múltiplo:\n" + ex.getMessage(),
                        "Erro de Consulta",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public class PesquisaComplementoHistorico extends AbstractAction {
        public PesquisaComplementoHistorico() {
            putValue(NAME, "Complemento de Histórico");
            putValue(MNEMONIC_KEY, KeyEvent.VK_C);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            String termo = jtxfCampoUm.getText().trim();
            if (termo.isEmpty()) {
                JOptionPane.showMessageDialog(
                        ConsultarLancamentosGui.this,
                        "Digite no Campo 1 o texto a pesquisar no Complemento do Histórico.",
                        "Pesquisa em Complemento",
                        JOptionPane.WARNING_MESSAGE);
                jtxfCampoUm.requestFocusInWindow();
                return;
            }

            jtxfCampoDois.setText("");
            jtxfCampoTres.setText("");
            limparTotais();

            carregarConsulta(
                    SELECT_BASE + "WHERE UPPER(complemento) LIKE UPPER(?) ORDER BY datalancam, clave",
                    "%" + termo + "%");
        }
    }

    public class SaldoDeUmaData extends AbstractAction {
        public SaldoDeUmaData() {
            putValue(NAME, "Saldo de uma Data");
            putValue(MNEMONIC_KEY, KeyEvent.VK_D);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            limparTotais();
            jtxfCampoUm.setText("");

            String data = ValidadorData.validarEConverterComPopup(
                    ConsultarLancamentosGui.this, jtxfCampoDois.getText(), "Data (Campo 2)");
            if (data == null) {
                jtxfCampoDois.requestFocusInWindow();
                return;
            }

            String dataExib = ValidadorData.formatarParaExibicao(data);
            jtxfCampoDois.setText(dataExib);
            jtxfCampoTres.setText(dataExib);

            consultarSaldoPorIntervaloDatas(data, data);
        }
    }

    public class SaldoDeUmPeriodo extends AbstractAction {
        public SaldoDeUmPeriodo() {
            putValue(NAME, "Saldo de um Período");
            putValue(MNEMONIC_KEY, KeyEvent.VK_P);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            limparTotais();
            jtxfCampoUm.setText("");

            String dataIni = ValidadorData.validarEConverterComPopup(
                    ConsultarLancamentosGui.this, jtxfCampoDois.getText(), "Primeira Data (Campo 2)");
            if (dataIni == null) {
                jtxfCampoDois.requestFocusInWindow();
                return;
            }
            String dataFim = ValidadorData.validarEConverterComPopup(
                    ConsultarLancamentosGui.this, jtxfCampoTres.getText(), "Segunda Data (Campo 3)");
            if (dataFim == null) {
                jtxfCampoTres.requestFocusInWindow();
                return;
            }
            if (!ValidadorData.isPeriodoValido(dataIni, dataFim)) {
                JOptionPane.showMessageDialog(
                        ConsultarLancamentosGui.this,
                        "A Primeira Data não pode ser posterior à Segunda Data.",
                        "Período Inválido",
                        JOptionPane.ERROR_MESSAGE);
                jtxfCampoDois.requestFocusInWindow();
                return;
            }

            jtxfCampoDois.setText(ValidadorData.formatarParaExibicao(dataIni));
            jtxfCampoTres.setText(ValidadorData.formatarParaExibicao(dataFim));

            consultarSaldoPorIntervaloDatas(dataIni, dataFim);
        }
    }

    public class ConsultarPlanoDeContas extends AbstractAction {
        public ConsultarPlanoDeContas() {
            putValue(NAME, "Plano de Contas");
            putValue(MNEMONIC_KEY, KeyEvent.VK_N);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            new MostrarPlanoDeContasGui(ConsultarLancamentosGui.this, "Mostrar Plano de Contas", "Versao JDialog");
        }
    }

    public class ConsultarHistoricos extends AbstractAction {
        public ConsultarHistoricos() {
            putValue(NAME, "Históricos");
            putValue(MNEMONIC_KEY, KeyEvent.VK_H);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            new MostrarHistoricosGui(ConsultarLancamentosGui.this, "Mostrar Históricos", "Versao JDialog");
        }
    }

    public class SalvarConsulta extends AbstractAction {
        public SalvarConsulta() {
            putValue(NAME, "Salvar Consulta");
            putValue(MNEMONIC_KEY, KeyEvent.VK_V);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            String sql = jtaTextoSQL.getText().trim();
            if (sql.isEmpty()) {
                JOptionPane.showMessageDialog(
                        ConsultarLancamentosGui.this,
                        "Não há consulta SQL digitada para salvar.",
                        "Salvar Consulta",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            JFileChooser chooser = new JFileChooser(new File("."));
            chooser.setDialogTitle("Salvar Consulta SQL");
            chooser.setFileFilter(new FileNameExtensionFilter("Consultas SQL (*.sql, *.txt)", "sql", "txt"));
            if (chooser.showSaveDialog(ConsultarLancamentosGui.this) == JFileChooser.APPROVE_OPTION) {
                File arquivo = chooser.getSelectedFile();
                try {
                    Files.writeString(arquivo.toPath(), sql, StandardCharsets.UTF_8);
                    JOptionPane.showMessageDialog(
                            ConsultarLancamentosGui.this,
                            "Consulta salva com sucesso em:\n" + arquivo.getAbsolutePath(),
                            "Salvar Consulta",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(
                            ConsultarLancamentosGui.this,
                            "Erro ao salvar arquivo:\n" + ex.getMessage(),
                            "Erro de Arquivo",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    public class RecuperarConsulta extends AbstractAction {
        public RecuperarConsulta() {
            putValue(NAME, "Recuperar Consulta");
            putValue(MNEMONIC_KEY, KeyEvent.VK_U);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            JFileChooser chooser = new JFileChooser(new File("."));
            chooser.setDialogTitle("Recuperar Consulta SQL");
            chooser.setFileFilter(new FileNameExtensionFilter("Consultas SQL (*.sql, *.txt)", "sql", "txt"));
            if (chooser.showOpenDialog(ConsultarLancamentosGui.this) == JFileChooser.APPROVE_OPTION) {
                File arquivo = chooser.getSelectedFile();
                try {
                    String conteudo = Files.readString(arquivo.toPath(), StandardCharsets.UTF_8);
                    jtaTextoSQL.setText(conteudo.trim());
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(
                            ConsultarLancamentosGui.this,
                            "Erro ao ler arquivo de consulta:\n" + ex.getMessage(),
                            "Erro de Arquivo",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    public class SalvarTabela extends AbstractAction {
        public SalvarTabela() {
            putValue(NAME, "Salvar Tabela");
            putValue(MNEMONIC_KEY, KeyEvent.VK_T);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            if (m_data.estaVazio()) {
                JOptionPane.showMessageDialog(
                        ConsultarLancamentosGui.this,
                        "Não há registros exibidos na tabela para salvar em LancamAux.",
                        "Salvar Tabela",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            try {
                int erroLimpar = uLancamAux.esvaziarTabelaAuxiliar();
                if (erroLimpar > 0) {
                    JOptionPane.showMessageDialog(
                            ConsultarLancamentosGui.this,
                            "Erro ao esvaziar LancamAux:\n" + uLancamAux.textoDeErro(erroLimpar),
                            "Erro",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int erroSalvar = m_data.salvarPlanilhaEmLancamAux(null);
                if (erroSalvar > 0) {
                    JOptionPane.showMessageDialog(
                            ConsultarLancamentosGui.this,
                            "Erro ao salvar registros em LancamAux:\n" + uLancamAux.textoDeErro(erroSalvar),
                            "Erro",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                JOptionPane.showMessageDialog(
                        ConsultarLancamentosGui.this,
                        m_data.getRowCount() + " registro(s) salvo(s) na tabela auxiliar LancamAux.",
                        "Salvar Tabela",
                        JOptionPane.INFORMATION_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(
                        ConsultarLancamentosGui.this,
                        "Erro ao salvar dados em LancamAux:\n" + ex.getMessage(),
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
            } finally {
                setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
            }
        }
    }

    public class ReiniciarTabela extends AbstractAction {
        public ReiniciarTabela() {
            putValue(NAME, "Reiniciar Tabela");
            putValue(MNEMONIC_KEY, KeyEvent.VK_R);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            jtxfCampoUm.setText("");
            jtxfCampoDois.setText("");
            jtxfCampoTres.setText("");
            limparTotais();
            carregarTodosLancamentos();
            jtxfCampoUm.requestFocusInWindow();
        }
    }

    public class PlanilhaExterna extends AbstractAction {
        public PlanilhaExterna() {
            putValue(NAME, "Planilha Externa");
            putValue(MNEMONIC_KEY, KeyEvent.VK_E);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            if (m_data.estaVazio()) {
                JOptionPane.showMessageDialog(
                        ConsultarLancamentosGui.this,
                        "Não há registros na grade para exportar.",
                        "Planilha Externa",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            JFileChooser chooser = new JFileChooser(new File("."));
            chooser.setDialogTitle("Exportar para Planilha Externa");
            chooser.setFileFilter(new FileNameExtensionFilter("Arquivos de Texto / CSV (*.txt, *.csv)", "txt", "csv"));
            if (chooser.showSaveDialog(ConsultarLancamentosGui.this) == JFileChooser.APPROVE_OPTION) {
                File arquivo = chooser.getSelectedFile();
                setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                try {
                    m_data.exportarParaPlanilha(arquivo.getAbsolutePath());
                    JOptionPane.showMessageDialog(
                            ConsultarLancamentosGui.this,
                            "Planilha exportada com sucesso para:\n" + arquivo.getAbsolutePath(),
                            "Planilha Externa",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(
                            ConsultarLancamentosGui.this,
                            "Erro ao exportar planilha:\n" + ex.getMessage(),
                            "Erro",
                            JOptionPane.ERROR_MESSAGE);
                } finally {
                    setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                }
            }
        }
    }

    // ==================== Política de Foco ====================

    class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy {
        @Override
        public Component getComponentAfter(Container focusCycleRoot, Component aComponent) {
            if (aComponent.equals(jtxfCampoUm)) {
                return jtxfCampoDois;
            }
            if (aComponent.equals(jtxfCampoDois)) {
                return jtxfCampoTres;
            }
            if (aComponent.equals(jtxfCampoTres)) {
                return jtxfCampoUm;
            }
            return jtxfCampoUm;
        }

        @Override
        public Component getComponentBefore(Container focusCycleRoot, Component aComponent) {
            if (aComponent.equals(jtxfCampoTres)) {
                return jtxfCampoDois;
            }
            if (aComponent.equals(jtxfCampoDois)) {
                return jtxfCampoUm;
            }
            return jtxfCampoTres;
        }

        @Override
        public Component getDefaultComponent(Container focusCycleRoot) {
            return jtxfCampoUm;
        }

        @Override
        public Component getLastComponent(Container focusCycleRoot) {
            return jtxfCampoTres;
        }

        @Override
        public Component getFirstComponent(Container focusCycleRoot) {
            return jtxfCampoUm;
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Teste Consultar Tabela de Lançamentos");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            new ConsultarLancamentosGui(frame, "Consultar Tabela de Lançamentos", "Versao JDialog");
            frame.dispose();
        });
    }
}
