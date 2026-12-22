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
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Set;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;

/**
 * Módulo Folha: Encerramento do Exercício (EncerramentoDoExercicioGui).
 * Acessado por Raiz -> Ferramentas -> Encerramento do Exercício.
 *
 * Java 17 LTS + H2 Database (SelectApp) + Swing 100% em código puro (sem .form).
 *
 * Rotina contábil:
 * 1) Todas as contas de Despesa (Grupo 3) são creditadas pelo saldo final e o total
 *    das despesas é debitado na Conta de Encerramento (Grupo 5).
 * 2) Todas as contas de Receita (Grupo 4) são debitadas pelo saldo final e a soma dos
 *    créditos é creditada na Conta de Encerramento (Grupo 5).
 * 3) Apura o saldo da Conta de Encerramento (Grupo 5):
 *    - Se CREDOR: debita Grupo 5 e credita a Conta de Resultado no Patrimônio Líquido (Grupo 2).
 *    - Se DEVEDOR: credita Grupo 5 e debita a Conta de Resultado no Patrimônio Líquido (Grupo 2).
 * 4) Registra o texto do complemento informado e a data do último dia do exercício.
 */
public class EncerramentoDoExercicioGui extends JDialog {

    LancamauxTableData m_dataLancAux = new LancamauxTableData();
    protected JTable m_table;
    protected JLabel m_title;

    int intPosicao = 0;

    JPanel contentPane;
    JPanel jpnlEncerramentoDoExercicio = new JPanel();
    Border border1;
    JPanel jPanel2 = new JPanel();
    Border border2;
    Border border4;
    Border border5;

    JButton jbtnPlanodeContas = new JButton();

    JLabel jlblTextoContaDeEncerramento     = new JLabel();
    JLabel jlblTextoContaPatrimonioLiquido  = new JLabel();

    JButton jbtnVoltar = new JButton();
    JPanel jPanel3     = new JPanel();

    JScrollPane jScrollPane2LancAux = new JScrollPane();

    JLabel jlblTabelaAuxiliarDeLancamentos = new JLabel();

    // Controles do painel esquerdo (Encerramento do Exercício)
    JLabel jlblContaDeEncerramento = new JLabel();
    JTextField jtxfCodRedEncerramento = new JTextField();

    JLabel jlblContaPatrimonioLiquido = new JLabel();
    JTextField jtxfCodRedPatrimonioLiquido = new JTextField();

    JLabel jlblDataEncerramento = new JLabel();
    JTextField jtxfDataEncerramento = new JTextField();

    JLabel jlblComplemento = new JLabel();
    JTextField jtxfComplemento = new JTextField();

    JButton jbtnConfirmarConta       = new JButton();
    JButton jbtnExecutarEncerramento = new JButton();
    JButton jbtnGravarLancamentos    = new JButton();

    // Controles do painel Totais de Controle
    JLabel jlblTotalDespesas = new JLabel();
    JTextField jtxfTotalDespesas = new JTextField();

    JLabel jlblTotalReceitas = new JLabel();
    JTextField jtxfTotalReceitas = new JTextField();

    JLabel jlblSaldoDeDebitos = new JLabel();
    JTextField jtxfSaldoDeDebitoseCreditos = new JTextField();

    JLabel jlblSaldoDaContaDe = new JLabel();
    JTextField jtxfSaldoDaContaDeEncerramento = new JTextField();

    // Navegação na tabela auxiliar
    JButton jbtnInicio   = new JButton();
    JButton jbtnAnterior = new JButton();
    JButton jbtnSeguinte = new JButton();
    JButton jbtnFim      = new JButton();

    // Estado da operação: 0 = inativo; 1 = contas confirmadas; 2 = encerramento gerado em Lancamaux
    int intStatus = 0;

    private int codRedEncConfirmado  = 0;
    private String strCodLongEnc     = "";
    private String strNomeContEnc    = "";

    private int codRedPLConfirmado   = 0;
    private String strCodLongPL      = "";
    private String strNomeContPL     = "";

    private String dataEncerramentoValidadaAAAAMMDD = "";

    private boolean atualizandoProgramaticamente = false;

    private final UPlanoContas uPlanoContas = new UPlanoContas();
    private final ULancamentos uLancamentos = new ULancamentos();
    private final ULancamAux uLancamAux     = new ULancamAux();
    private final UParamVar uParamVar       = new UParamVar();

    private MyOwnFocusTraversalPolicy newPolicy;

    // ==================== Construtores ====================

    public EncerramentoDoExercicioGui(Frame f, String title, String message) {
        super(f, title == null || title.isBlank() ? "Encerramento do Exercício" : title, true);
        executarEncerramentoDoExercicioGui();
    }

    public EncerramentoDoExercicioGui(Frame f, String title, String message, Connection con) {
        this(f, title, message);
    }

    public EncerramentoDoExercicioGui(JDialog f, String title, String message, Connection con) {
        this(f, title, message);
    }

    public EncerramentoDoExercicioGui(JDialog f, String title, String message) {
        super(f, title == null || title.isBlank() ? "Encerramento do Exercício" : title, true);
        executarEncerramentoDoExercicioGui();
    }

    // ==================== Inicialização ====================

    private void executarEncerramentoDoExercicioGui() {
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
        preencherPadroesIniciais();
        carregarTabelaLancamAux();

        SwingUtilities.invokeLater(this::focoCodRedEncerramento);
        setVisible(true);
    }

    private void montarInterface() {
        contentPane = (JPanel) getContentPane();
        contentPane.setLayout(null);

        Font fonteLabel = new Font("Dialog", Font.PLAIN, 11);
        Insets margemMin = new Insets(2, 1, 2, 1);

        border1 = new TitledBorder(
                BorderFactory.createEtchedBorder(Color.white, new Color(148, 145, 140)),
                " Encerramento do Exercício (F12) ",
                TitledBorder.LEFT, TitledBorder.TOP, fonteLabel);
        border2 = new TitledBorder(
                BorderFactory.createEtchedBorder(Color.white, new Color(148, 145, 140)),
                " Totais de Controle ",
                TitledBorder.LEFT, TitledBorder.TOP, fonteLabel);
        border4 = BorderFactory.createEtchedBorder(Color.white, new Color(148, 145, 140));
        border5 = new EtchedBorder(EtchedBorder.RAISED, Color.white, new Color(148, 145, 140));

        setSize(new Dimension(760, 505));
        setTitle("Calamus 2 - Encerramento do Exercício");
        setResizable(false);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        Dimension frameSize = getSize();
        setLocation(
                Math.max(0, (screenSize.width - frameSize.width) / 2),
                Math.max(0, (screenSize.height - frameSize.height) / 2));

        // ===== Painel Esquerdo: Parâmetros e Ações de Encerramento =====
        jpnlEncerramentoDoExercicio.setBorder(border1);
        jpnlEncerramentoDoExercicio.setBounds(new Rectangle(18, 12, 236, 268));
        jpnlEncerramentoDoExercicio.setLayout(null);

        jlblContaDeEncerramento.setFont(fonteLabel);
        jlblContaDeEncerramento.setText("Conta de Encerramento (Grupo 5):");
        jlblContaDeEncerramento.setBounds(new Rectangle(14, 22, 210, 15));

        jtxfCodRedEncerramento.setText("");
        jtxfCodRedEncerramento.setBounds(new Rectangle(14, 39, 115, 22));
        jtxfCodRedEncerramento.setToolTipText("Código Reduzido ou Classificação de conta Analítica do Grupo 5");

        jlblContaPatrimonioLiquido.setFont(fonteLabel);
        jlblContaPatrimonioLiquido.setText("Conta Resultado no PL (Grupo 2):");
        jlblContaPatrimonioLiquido.setBounds(new Rectangle(14, 67, 210, 15));

        jtxfCodRedPatrimonioLiquido.setText("");
        jtxfCodRedPatrimonioLiquido.setBounds(new Rectangle(14, 84, 115, 22));
        jtxfCodRedPatrimonioLiquido.setToolTipText("Código Reduzido ou Classificação da conta de Resultado no Patrimônio Líquido (Grupo 2)");

        jlblDataEncerramento.setFont(fonteLabel);
        jlblDataEncerramento.setText("Data do Encerramento:");
        jlblDataEncerramento.setBounds(new Rectangle(14, 112, 130, 15));

        jtxfDataEncerramento.setText("");
        jtxfDataEncerramento.setBounds(new Rectangle(14, 129, 115, 22));
        jtxfDataEncerramento.setToolTipText("Último dia do exercício (aceita ddmmaa, ddmmaaaa, aaaammdd ou dd/mm/aaaa)");

        jbtnConfirmarConta.setBounds(new Rectangle(14, 162, 206, 26));
        jbtnConfirmarConta.setFont(fonteLabel);
        jbtnConfirmarConta.setMargin(margemMin);
        jbtnConfirmarConta.setText("Confirmar Contas (F6)");
        jbtnConfirmarConta.setFocusable(false);

        jbtnExecutarEncerramento.setBounds(new Rectangle(14, 195, 206, 26));
        jbtnExecutarEncerramento.setFont(fonteLabel);
        jbtnExecutarEncerramento.setMargin(margemMin);
        jbtnExecutarEncerramento.setText("Executar Encerramento (F7)");
        jbtnExecutarEncerramento.setFocusable(false);

        jbtnGravarLancamentos.setBounds(new Rectangle(14, 228, 206, 26));
        jbtnGravarLancamentos.setFont(fonteLabel);
        jbtnGravarLancamentos.setMargin(margemMin);
        jbtnGravarLancamentos.setText("Gravar Lançamentos (F8)");
        jbtnGravarLancamentos.setFocusable(false);

        jpnlEncerramentoDoExercicio.add(jlblContaDeEncerramento);
        jpnlEncerramentoDoExercicio.add(jtxfCodRedEncerramento);
        jpnlEncerramentoDoExercicio.add(jlblContaPatrimonioLiquido);
        jpnlEncerramentoDoExercicio.add(jtxfCodRedPatrimonioLiquido);
        jpnlEncerramentoDoExercicio.add(jlblDataEncerramento);
        jpnlEncerramentoDoExercicio.add(jtxfDataEncerramento);
        jpnlEncerramentoDoExercicio.add(jbtnConfirmarConta);
        jpnlEncerramentoDoExercicio.add(jbtnExecutarEncerramento);
        jpnlEncerramentoDoExercicio.add(jbtnGravarLancamentos);

        // Invalida confirmação se usuário editar contas/data
        DocumentListener invalidarConfirmacao = new DocumentListener() {
            private void resetar() {
                if (!atualizandoProgramaticamente && intStatus != 0) {
                    intStatus = 0;
                }
            }

            @Override
            public void insertUpdate(DocumentEvent e) { resetar(); }

            @Override
            public void removeUpdate(DocumentEvent e) { resetar(); }

            @Override
            public void changedUpdate(DocumentEvent e) { resetar(); }
        };
        jtxfCodRedEncerramento.getDocument().addDocumentListener(invalidarConfirmacao);
        jtxfCodRedPatrimonioLiquido.getDocument().addDocumentListener(invalidarConfirmacao);
        jtxfDataEncerramento.getDocument().addDocumentListener(invalidarConfirmacao);

        // ===== Painel Direito Superior: Totais de Controle + Botão Plano de Contas =====
        jPanel2.setBorder(border2);
        jPanel2.setBounds(new Rectangle(266, 12, 290, 154));
        jPanel2.setLayout(null);

        jlblTotalDespesas.setFont(fonteLabel);
        jlblTotalDespesas.setText("Total Despesas (Grupo 3):");
        jlblTotalDespesas.setBounds(new Rectangle(14, 24, 145, 15));
        configurarCampoTotal(jtxfTotalDespesas, 160, 21, 116);

        jlblTotalReceitas.setFont(fonteLabel);
        jlblTotalReceitas.setText("Total Receitas (Grupo 4):");
        jlblTotalReceitas.setBounds(new Rectangle(14, 54, 145, 15));
        configurarCampoTotal(jtxfTotalReceitas, 160, 51, 116);

        jlblSaldoDeDebitos.setFont(fonteLabel);
        jlblSaldoDeDebitos.setText("Resultado Apurado (Gr. 5):");
        jlblSaldoDeDebitos.setBounds(new Rectangle(14, 84, 145, 15));
        configurarCampoTotal(jtxfSaldoDeDebitoseCreditos, 160, 81, 116);

        jlblSaldoDaContaDe.setFont(fonteLabel);
        jlblSaldoDaContaDe.setText("Saldo Final Grupo 5:");
        jlblSaldoDaContaDe.setBounds(new Rectangle(14, 114, 145, 15));
        configurarCampoTotal(jtxfSaldoDaContaDeEncerramento, 160, 111, 116);

        jPanel2.add(jlblTotalDespesas);
        jPanel2.add(jtxfTotalDespesas);
        jPanel2.add(jlblTotalReceitas);
        jPanel2.add(jtxfTotalReceitas);
        jPanel2.add(jlblSaldoDeDebitos);
        jPanel2.add(jtxfSaldoDeDebitoseCreditos);
        jPanel2.add(jlblSaldoDaContaDe);
        jPanel2.add(jtxfSaldoDaContaDeEncerramento);

        jbtnPlanodeContas.setBounds(new Rectangle(568, 22, 162, 28));
        jbtnPlanodeContas.setFont(fonteLabel);
        jbtnPlanodeContas.setMargin(margemMin);
        jbtnPlanodeContas.setText("Plano de Contas (F2)");
        jbtnPlanodeContas.setFocusable(false);

        jbtnVoltar.setBounds(new Rectangle(568, 130, 162, 28));
        jbtnVoltar.setFont(fonteLabel);
        jbtnVoltar.setMargin(margemMin);
        jbtnVoltar.setText("Voltar (F4)");
        jbtnVoltar.setFocusable(false);

        // ===== Labels de Confirmação das Contas + Complemento =====
        jlblTextoContaDeEncerramento.setBorder(border5);
        jlblTextoContaDeEncerramento.setBounds(new Rectangle(266, 174, 464, 24));
        jlblTextoContaDeEncerramento.setFont(fonteLabel);
        jlblTextoContaDeEncerramento.setText(" Conta de Encerramento (Grupo 5): não confirmada");

        jlblTextoContaPatrimonioLiquido.setBorder(border5);
        jlblTextoContaPatrimonioLiquido.setBounds(new Rectangle(266, 204, 464, 24));
        jlblTextoContaPatrimonioLiquido.setFont(fonteLabel);
        jlblTextoContaPatrimonioLiquido.setText(" Conta Resultado no PL (Grupo 2): não confirmada");

        jlblComplemento.setFont(fonteLabel);
        jlblComplemento.setText("Complemento dos lançamentos (máx. 70 caracteres):");
        jlblComplemento.setBounds(new Rectangle(266, 236, 320, 15));

        jtxfComplemento.setText("");
        jtxfComplemento.setBounds(new Rectangle(266, 254, 464, 24));

        // ===== Barra de Navegação e Título da Tabela Auxiliar =====
        jlblTabelaAuxiliarDeLancamentos.setFont(new Font("Dialog", Font.BOLD, 11));
        jlblTabelaAuxiliarDeLancamentos.setText("Tabela Auxiliar de Lançamentos (LancamAux)");
        jlblTabelaAuxiliarDeLancamentos.setBounds(new Rectangle(18, 294, 340, 18));

        jPanel3.setBorder(border4);
        jPanel3.setBounds(new Rectangle(470, 284, 260, 36));
        jPanel3.setLayout(null);

        configurarBotaoNav(jbtnInicio,   "<<",  14, fonteLabel, margemMin);
        configurarBotaoNav(jbtnAnterior, "<",   74, fonteLabel, margemMin);
        configurarBotaoNav(jbtnSeguinte, ">",  134, fonteLabel, margemMin);
        configurarBotaoNav(jbtnFim,      ">>", 194, fonteLabel, margemMin);

        jPanel3.add(jbtnInicio);
        jPanel3.add(jbtnAnterior);
        jPanel3.add(jbtnSeguinte);
        jPanel3.add(jbtnFim);

        // ===== Grade LancamAux =====
        m_dataLancAux = new LancamauxTableData();
        m_title = new JLabel(m_dataLancAux.getTitle(), SwingConstants.LEFT);

        m_table = new JTable(m_dataLancAux);
        m_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        m_table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        m_table.setRowHeight(20);
        configurarColunasTabela();

        JTableHeader header = m_table.getTableHeader();
        header.setReorderingAllowed(false);

        jScrollPane2LancAux.setBounds(new Rectangle(18, 324, 712, 134));
        jScrollPane2LancAux.setViewportView(m_table);
        jScrollPane2LancAux.getViewport().setBackground(m_table.getBackground());

        contentPane.add(jpnlEncerramentoDoExercicio);
        contentPane.add(jPanel2);
        contentPane.add(jbtnPlanodeContas);
        contentPane.add(jbtnVoltar);
        contentPane.add(jlblTextoContaDeEncerramento);
        contentPane.add(jlblTextoContaPatrimonioLiquido);
        contentPane.add(jlblComplemento);
        contentPane.add(jtxfComplemento);
        contentPane.add(jlblTabelaAuxiliarDeLancamentos);
        contentPane.add(jPanel3);
        contentPane.add(jScrollPane2LancAux);

        // Listeners
        jbtnVoltar.addActionListener(e -> voltar());
        jbtnPlanodeContas.addActionListener(e -> planodeContas());
        jbtnConfirmarConta.addActionListener(e -> confirmarConta());
        jbtnExecutarEncerramento.addActionListener(e -> executarEncerramento());
        jbtnGravarLancamentos.addActionListener(e -> gravarLancamentos());
        jbtnInicio.addActionListener(e -> inicio());
        jbtnAnterior.addActionListener(e -> anterior());
        jbtnSeguinte.addActionListener(e -> seguinte());
        jbtnFim.addActionListener(e -> fim());
    }

    private void configurarCampoTotal(JTextField campo, int x, int y, int largura) {
        campo.setText("0,00");
        campo.setHorizontalAlignment(SwingConstants.RIGHT);
        campo.setBounds(new Rectangle(x, y, largura, 22));
        campo.setEditable(false);
        campo.setFocusable(false);
        campo.setBackground(new Color(255, 248, 220));
    }

    private void configurarBotaoNav(JButton btn, String texto, int x, Font fonte, Insets margem) {
        btn.setBounds(new Rectangle(x, 6, 50, 24));
        btn.setFont(fonte);
        btn.setMargin(margem);
        btn.setText(texto);
        btn.setFocusable(false);
    }

    private void configurarColunasTabela() {
        DefaultTableCellRenderer renderMoeda = new DefaultTableCellRenderer() {
            @Override
            protected void setValue(Object value) {
                if (value instanceof BigDecimal bd) {
                    setText(ULancamAux.formatarMoedaBR(bd));
                } else if (value instanceof Number n) {
                    setText(ULancamAux.formatarMoedaBR(BigDecimal.valueOf(n.doubleValue())));
                } else {
                    super.setValue(value);
                }
            }
        };
        renderMoeda.setHorizontalAlignment(SwingConstants.RIGHT);

        for (int k = 0; k < m_dataLancAux.getColumnCount(); k++) {
            TableColumn col = m_table.getColumnModel().getColumn(k);
            col.setPreferredWidth(LancamauxTableData.m_columns[k].m_width);
            if (k == 6 || k == 7) {
                col.setCellRenderer(renderMoeda);
            } else {
                DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
                renderer.setHorizontalAlignment(LancamauxTableData.m_columns[k].m_alignment);
                col.setCellRenderer(renderer);
            }
        }
    }

    private void configurarAtalhosTeclado() {
        registrarAtalho(KeyEvent.VK_F2,        "planoContas",          this::planodeContas);
        registrarAtalho(KeyEvent.VK_F4,        "voltarF4",             this::voltar);
        registrarAtalho(KeyEvent.VK_ESCAPE,    "voltarEsc",            this::voltar);
        registrarAtalho(KeyEvent.VK_F6,        "confirmarContas",      this::confirmarConta);
        registrarAtalho(KeyEvent.VK_F7,        "executarEncerramento", this::executarEncerramento);
        registrarAtalho(KeyEvent.VK_F8,        "gravarLancamentos",    this::gravarLancamentos);
        registrarAtalho(KeyEvent.VK_F12,       "focoEncerramento",     this::focoCodRedEncerramento);
        registrarAtalho(KeyEvent.VK_HOME,      "inicio",               this::inicio);
        registrarAtalho(KeyEvent.VK_END,       "fim",                  this::fim);
        registrarAtalho(KeyEvent.VK_PAGE_UP,   "seguinte",             this::seguinte);
        registrarAtalho(KeyEvent.VK_PAGE_DOWN, "anterior",             this::anterior);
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

    private void preencherPadroesIniciais() {
        atualizandoProgramaticamente = true;
        try {
            String fimExercicio = uParamVar.obterDataFinal();
            if (fimExercicio != null && !fimExercicio.isBlank()) {
                String dataExib = ValidadorData.formatarParaExibicao(fimExercicio);
                jtxfDataEncerramento.setText(dataExib);
                jtxfComplemento.setText("Encerramento do Exercício " + dataExib);
            } else {
                jtxfComplemento.setText("Encerramento do Exercício");
            }
        } finally {
            atualizandoProgramaticamente = false;
        }
    }

    private void carregarTabelaLancamAux() {
        try {
            m_dataLancAux.carregarTodos();
            m_title.setText(m_dataLancAux.getTitle());
            jlblTabelaAuxiliarDeLancamentos.setText(
                    "Tabela Auxiliar de Lançamentos (" + m_dataLancAux.getRowCount() + " registros)");
            if (m_dataLancAux.getRowCount() > 0) {
                selecionarLinha(0);
            } else {
                intPosicao = 0;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar a tabela auxiliar LancamAux:\n" + ex.getMessage(),
                    "Erro de Leitura",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ==================== Ações Contábeis ====================

    /** F2: Consulta ao Plano de Contas */
    public void planodeContas() {
        new MostrarPlanoDeContasGui(
                EncerramentoDoExercicioGui.this, "Mostrar Plano de Contas", "Versao JDialog");
    }

    /** F4: Voltar */
    public void voltar() {
        dispose();
    }

    /** F12: Foco no campo da Conta de Encerramento */
    public void focoCodRedEncerramento() {
        jtxfCodRedEncerramento.requestFocusInWindow();
    }

    /**
     * F6: Valida e confirma a Conta de Encerramento (Grupo 5), a Conta de Resultado no
     * Patrimônio Líquido (Grupo 2), a Data do Encerramento (último dia do exercício) e o Complemento.
     */
    public void confirmarConta() {
        intStatus = 0;
        codRedEncConfirmado = 0;
        strCodLongEnc = "";
        strNomeContEnc = "";
        codRedPLConfirmado = 0;
        strCodLongPL = "";
        strNomeContPL = "";
        dataEncerramentoValidadaAAAAMMDD = "";

        jlblTextoContaDeEncerramento.setText(" Conta de Encerramento (Grupo 5): não confirmada");
        jlblTextoContaPatrimonioLiquido.setText(" Conta Resultado no PL (Grupo 2): não confirmada");

        if (uPlanoContas.verSeTabelaPlanoContasVazio() > 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "A tabela Plano de Contas está vazia.",
                    "Plano de Contas Vazio",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 1) Conta de Encerramento (Grupo 5, Analítica)
        PlanoContasDados contaEnc = resolverContaAnaliticaDoGrupo(
                jtxfCodRedEncerramento.getText().trim(),
                "5",
                "Conta de Encerramento (Grupo 5)");
        if (contaEnc == null) {
            jtxfCodRedEncerramento.requestFocusInWindow();
            return;
        }

        // 2) Conta de Resultado no Patrimônio Líquido (Grupo 2, Analítica)
        PlanoContasDados contaPL = resolverContaAnaliticaDoGrupo(
                jtxfCodRedPatrimonioLiquido.getText().trim(),
                "2",
                "Conta de Resultado no Patrimônio Líquido (Grupo 2)");
        if (contaPL == null) {
            jtxfCodRedPatrimonioLiquido.requestFocusInWindow();
            return;
        }

        // 3) Data do Encerramento (dentro do período contábil; padrão último dia do exercício)
        String dataEnc = ValidadorData.validarEConverterComPopup(
                this, jtxfDataEncerramento.getText(), "Data do Encerramento");
        if (dataEnc == null) {
            jtxfDataEncerramento.requestFocusInWindow();
            return;
        }

        String iniExercicio = uParamVar.obterDataInicial();
        String fimExercicio = uParamVar.obterDataFinal();
        if (!iniExercicio.isEmpty() && !fimExercicio.isEmpty()
                && !ValidadorData.isDataDentroDoPeriodo(dataEnc, iniExercicio, fimExercicio)) {
            JOptionPane.showMessageDialog(
                    this,
                    "A Data do Encerramento (" + ValidadorData.formatarParaExibicao(dataEnc)
                            + ") está fora do Exercício Contábil ("
                            + ValidadorData.formatarParaExibicao(iniExercicio) + " a "
                            + ValidadorData.formatarParaExibicao(fimExercicio) + ").",
                    "Data Fora do Exercício",
                    JOptionPane.ERROR_MESSAGE);
            jtxfDataEncerramento.requestFocusInWindow();
            return;
        }

        // 4) Complemento (máx. 70 caracteres)
        String complemento = jtxfComplemento.getText().trim();
        if (complemento.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Informe o texto do Complemento para os lançamentos de encerramento.",
                    "Complemento Obrigatório",
                    JOptionPane.WARNING_MESSAGE);
            jtxfComplemento.requestFocusInWindow();
            return;
        }
        if (complemento.length() > 70) {
            JOptionPane.showMessageDialog(
                    this,
                    "O Complemento deve ter no máximo 70 caracteres (atual: " + complemento.length() + ").",
                    "Complemento Inválido",
                    JOptionPane.ERROR_MESSAGE);
            jtxfComplemento.requestFocusInWindow();
            return;
        }

        // Confirma tudo
        codRedEncConfirmado = contaEnc.getCODIGOREDUZIDO().intValue();
        strCodLongEnc       = contaEnc.getCODIGODECLASSIFICACAO();
        strNomeContEnc      = contaEnc.getNOMEDACONTA();

        codRedPLConfirmado  = contaPL.getCODIGOREDUZIDO().intValue();
        strCodLongPL        = contaPL.getCODIGODECLASSIFICACAO();
        strNomeContPL       = contaPL.getNOMEDACONTA();

        dataEncerramentoValidadaAAAAMMDD = dataEnc;

        atualizandoProgramaticamente = true;
        try {
            jtxfCodRedEncerramento.setText(String.valueOf(codRedEncConfirmado));
            jtxfCodRedPatrimonioLiquido.setText(String.valueOf(codRedPLConfirmado));
            jtxfDataEncerramento.setText(ValidadorData.formatarParaExibicao(dataEnc));
        } finally {
            atualizandoProgramaticamente = false;
        }

        jlblTextoContaDeEncerramento.setText(
                " Grupo 5: " + strCodLongEnc + " - " + strNomeContEnc + " (Cód. " + codRedEncConfirmado + ")");
        jlblTextoContaPatrimonioLiquido.setText(
                " PL (Grupo 2): " + strCodLongPL + " - " + strNomeContPL + " (Cód. " + codRedPLConfirmado + ")");

        intStatus = 1;
    }

    private PlanoContasDados resolverContaAnaliticaDoGrupo(
            String entrada, String grupoEsperado, String nomeCampo) {
        if (entrada == null || entrada.isBlank()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Digite o Código Reduzido ou o Código Contábil da " + nomeCampo + ".",
                    "Conta Obrigatória",
                    JOptionPane.WARNING_MESSAGE);
            return null;
        }
        if (!entrada.matches("[0-9.]+")) {
            JOptionPane.showMessageDialog(
                    this,
                    nomeCampo + ": informe apenas dígitos (0-9) e ponto (.).",
                    "Código Inválido",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }

        PlanoContasDados conta;
        if (entrada.contains(".")) {
            conta = uLancamentos.buscarContaPorCodigoClassificacao(entrada);
        } else {
            int cod;
            try {
                cod = Integer.parseInt(entrada);
                if (cod <= 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        nomeCampo + ": o código reduzido deve ser um número inteiro maior que zero.",
                        "Código Inválido",
                        JOptionPane.ERROR_MESSAGE);
                return null;
            }
            conta = uLancamentos.buscarContaPorCodigoReduzido(cod);
        }

        if (conta == null) {
            JOptionPane.showMessageDialog(
                    this,
                    nomeCampo + " ('" + entrada + "') não encontrada no Plano de Contas.",
                    "Conta Não Encontrada",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }

        if (!"A".equalsIgnoreCase(conta.getTIPODECONTA())) {
            JOptionPane.showMessageDialog(
                    this,
                    nomeCampo + ": a conta " + conta.getCODIGODECLASSIFICACAO() + " (" + conta.getNOMEDACONTA()
                            + ") é do tipo '" + conta.getTIPODECONTA()
                            + "'. Selecione uma conta Analítica ('A').",
                    "Conta Não Analítica",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }

        if (!conta.getCODIGODECLASSIFICACAO().startsWith(grupoEsperado)) {
            JOptionPane.showMessageDialog(
                    this,
                    nomeCampo + " deve pertencer ao Grupo " + grupoEsperado
                            + ".\nConta selecionada: " + conta.getCODIGODECLASSIFICACAO()
                            + " - " + conta.getNOMEDACONTA(),
                    "Grupo Contábil Inválido",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }

        return conta;
    }

    /**
     * F7: Gera os lançamentos de encerramento (Grupos 3, 4, 5 e transferência ao PL) em Lancamaux.
     */
    public void executarEncerramento() {
        if (intStatus != 1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Informe e confirme primeiro as contas e a data clicando em 'Confirmar Contas (F6)'.",
                    "Confirmação Pendente",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String complemento = jtxfComplemento.getText().trim();
        if (complemento.isEmpty() || complemento.length() > 70) {
            JOptionPane.showMessageDialog(
                    this,
                    "Informe um Complemento válido (de 1 a 70 caracteres).",
                    "Complemento Inválido",
                    JOptionPane.ERROR_MESSAGE);
            jtxfComplemento.requestFocusInWindow();
            return;
        }

        // Verifica se os saldos em planodecontas estão atualizados até a data de encerramento
        String iniExercicio = uParamVar.obterDataInicial();
        String dataFinGerada = ValidadorData.paraAAAAMMDD(uPlanoContas.obterDataFinal(null, "/"));
        BigDecimal somaDespCred = uPlanoContas.apurarSaldoFinalTotalContasAnaliticasBD("SALDFINDEB", "34")
                .add(uPlanoContas.apurarSaldoFinalTotalContasAnaliticasBD("SALDFINCRED", "34"));

        if (dataFinGerada == null
                || !dataFinGerada.equals(dataEncerramentoValidadaAAAAMMDD)
                || somaDespCred.compareTo(BigDecimal.ZERO) == 0) {
            int resp = JOptionPane.showConfirmDialog(
                    this,
                    "Os saldos finais no Plano de Contas podem estar desatualizados para a data de encerramento ("
                            + ValidadorData.formatarParaExibicao(dataEncerramentoValidadaAAAAMMDD) + ").\n"
                            + "Deseja recalcular os saldos do exercício ("
                            + ValidadorData.formatarParaExibicao(iniExercicio) + " a "
                            + ValidadorData.formatarParaExibicao(dataEncerramentoValidadaAAAAMMDD)
                            + ") antes de gerar o encerramento?",
                    "Atualizar Saldos do Plano de Contas",
                    JOptionPane.YES_NO_CANCEL_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
            if (resp == JOptionPane.CANCEL_OPTION) {
                return;
            }
            if (resp == JOptionPane.YES_OPTION) {
                setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                try {
                    int errPeriodo = uPlanoContas.gerarPeriodoNovo(
                            null, iniExercicio, dataEncerramentoValidadaAAAAMMDD);
                    if (errPeriodo > 0) {
                        JOptionPane.showMessageDialog(
                                this,
                                "Erro ao recalcular os saldos do período (código " + errPeriodo + ").",
                                "Erro",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } finally {
                    setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                }
            }
        }

        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            ULancamAux.ResultadoEncerramento res = uLancamAux.gerarEncerramentoCompletoEmLancamAux(
                    codRedEncConfirmado, strCodLongEnc, strNomeContEnc,
                    codRedPLConfirmado, strCodLongPL, strNomeContPL,
                    dataEncerramentoValidadaAAAAMMDD,
                    complemento);

            if (!res.sucesso()) {
                JOptionPane.showMessageDialog(
                        this,
                        res.mensagem(),
                        "Encerramento do Exercício",
                        JOptionPane.ERROR_MESSAGE);
                intStatus = 0;
                return;
            }

            jtxfTotalDespesas.setText(ULancamAux.formatarMoedaBR(res.totalDespesas()));
            jtxfTotalReceitas.setText(ULancamAux.formatarMoedaBR(res.totalReceitas()));

            String sufixoNatureza = switch (res.naturezaResultado()) {
                case "CREDOR"  -> " C";
                case "DEVEDOR" -> " D";
                default        -> "";
            };
            jtxfSaldoDeDebitoseCreditos.setText(
                    ULancamAux.formatarMoedaBR(res.saldoGrupo5AntesPL()) + sufixoNatureza);
            jtxfSaldoDaContaDeEncerramento.setText(
                    ULancamAux.formatarMoedaBR(res.saldoGrupo5AposPL()));

            carregarTabelaLancamAux();
            intStatus = 2;

            String descResultado = switch (res.naturezaResultado()) {
                case "CREDOR"  -> "Lucro (saldo credor de " + ULancamAux.formatarMoedaBR(res.saldoGrupo5AntesPL())
                        + " transferido a crédito do PL)";
                case "DEVEDOR" -> "Prejuízo (saldo devedor de " + ULancamAux.formatarMoedaBR(res.saldoGrupo5AntesPL())
                        + " transferido a débito do PL)";
                default        -> "Resultado nulo (Receitas = Despesas)";
            };

            JOptionPane.showMessageDialog(
                    this,
                    "Lançamentos de encerramento gerados em LancamAux para conferência!\n\n"
                            + "Quantidade de lançamentos: " + res.quantidadeLancamentos() + "\n"
                            + "Total Despesas (Grupo 3): " + ULancamAux.formatarMoedaBR(res.totalDespesas()) + "\n"
                            + "Total Receitas (Grupo 4): " + ULancamAux.formatarMoedaBR(res.totalReceitas()) + "\n"
                            + "Resultado apurado: " + descResultado + "\n"
                            + "Saldo final da Conta Grupo 5: " + ULancamAux.formatarMoedaBR(res.saldoGrupo5AposPL()) + "\n\n"
                            + "Confira a grade abaixo e clique em 'Gravar Lançamentos (F8)' para efetivar.",
                    "Encerramento Gerado",
                    JOptionPane.INFORMATION_MESSAGE);
        } finally {
            setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
        }
    }

    /**
     * F8: Valida o balanceamento de Lancamaux (BigDecimal) e transfere os lançamentos de
     * encerramento para a tabela definitiva lancamentos.
     */
    public void gravarLancamentos() {
        if (intStatus != 2) {
            JOptionPane.showMessageDialog(
                    this,
                    "Execute primeiro 'Executar Encerramento (F7)' antes de gravar os lançamentos.",
                    "Encerramento Não Executado",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        long qtdAux = uLancamAux.verSeTabelaLancamAuxVazia();
        if (qtdAux <= 0L) {
            JOptionPane.showMessageDialog(
                    this,
                    "A tabela auxiliar LancamAux está vazia. Não há lançamentos para gravar.",
                    "Tabela Auxiliar Vazia",
                    JOptionPane.ERROR_MESSAGE);
            intStatus = 0;
            return;
        }

        BigDecimal somaDeb  = uLancamAux.somarColunaBigDecimal("SELECT COALESCE(SUM(valordebito), 0) FROM Lancamaux");
        BigDecimal somaCred = uLancamAux.somarColunaBigDecimal("SELECT COALESCE(SUM(valorcredito), 0) FROM Lancamaux");
        BigDecimal diferenca = somaDeb.subtract(somaCred).setScale(2, RoundingMode.HALF_UP);

        if (diferenca.compareTo(BigDecimal.ZERO) != 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "A tabela LancamAux está desbalanceada e não pode ser gravada!\n\n"
                            + "Soma Débitos: " + ULancamAux.formatarMoedaBR(somaDeb) + "\n"
                            + "Soma Créditos: " + ULancamAux.formatarMoedaBR(somaCred) + "\n"
                            + "Diferença: " + ULancamAux.formatarMoedaBR(diferenca),
                    "Erro de Balanceamento",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirma = JOptionPane.showConfirmDialog(
                this,
                "Deseja mesmo gravar os " + qtdAux + " lançamentos de encerramento na tabela Lançamentos?\n"
                        + "Data: " + ValidadorData.formatarParaExibicao(dataEncerramentoValidadaAAAAMMDD) + "\n"
                        + "Total Débitos = Créditos: " + ULancamAux.formatarMoedaBR(somaDeb),
                "Confirmar Gravação do Encerramento",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (confirma != JOptionPane.YES_OPTION) {
            return;
        }

        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            long novaClave = uLancamentos.obterClaveMaximaDaTabelaLancamentos() + 1L;
            int erro = uLancamentos.importarTodaTabelaLancamAuxParaTabelaLancamentos(novaClave);
            if (erro > 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Erro ao gravar os lançamentos de encerramento em 'lancamentos':\n"
                                + uLancamentos.textoDeErro(erro),
                        "Erro ao Gravar",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            uLancamAux.esvaziarTabelaAuxiliar();
            carregarTabelaLancamAux();
            intStatus = 0;

            JOptionPane.showMessageDialog(
                    this,
                    qtdAux + " lançamento(s) de encerramento gravado(s) com sucesso em Lançamentos\n"
                            + "(a partir da Clave " + novaClave + ")!\n\n"
                            + "Para visualizar os saldos zerados de Despesas/Receitas e o resultado no PL,\n"
                            + "execute 'Gerar Novo Período' para o exercício.",
                    "Encerramento Concluído",
                    JOptionPane.INFORMATION_MESSAGE);
        } finally {
            setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
        }
    }

    // ==================== Navegação da Tabela ====================

    private void selecionarLinha(int novaPosicao) {
        int total = m_dataLancAux.getRowCount();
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
        selecionarLinha(m_dataLancAux.getRowCount() - 1);
    }

    // ==================== Política de Foco ====================

    class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy {
        @Override
        public Component getComponentAfter(Container focusCycleRoot, Component aComponent) {
            if (aComponent.equals(jtxfCodRedEncerramento)) {
                return jtxfCodRedPatrimonioLiquido;
            }
            if (aComponent.equals(jtxfCodRedPatrimonioLiquido)) {
                return jtxfDataEncerramento;
            }
            if (aComponent.equals(jtxfDataEncerramento)) {
                return jtxfComplemento;
            }
            return jtxfCodRedEncerramento;
        }

        @Override
        public Component getComponentBefore(Container focusCycleRoot, Component aComponent) {
            if (aComponent.equals(jtxfComplemento)) {
                return jtxfDataEncerramento;
            }
            if (aComponent.equals(jtxfDataEncerramento)) {
                return jtxfCodRedPatrimonioLiquido;
            }
            if (aComponent.equals(jtxfCodRedPatrimonioLiquido)) {
                return jtxfCodRedEncerramento;
            }
            return jtxfComplemento;
        }

        @Override
        public Component getDefaultComponent(Container focusCycleRoot) {
            return jtxfCodRedEncerramento;
        }

        @Override
        public Component getLastComponent(Container focusCycleRoot) {
            return jtxfComplemento;
        }

        @Override
        public Component getFirstComponent(Container focusCycleRoot) {
            return jtxfCodRedEncerramento;
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Teste Encerramento do Exercício");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            new EncerramentoDoExercicioGui(frame, "Encerramento do Exercício", "Versao JDialog");
            frame.dispose();
        });
    }
}
