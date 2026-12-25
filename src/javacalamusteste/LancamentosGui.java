package javacalamusteste;

import java.awt.AWTKeyStroke;
import java.awt.BorderLayout;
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
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Módulo de Lançamentos Contábeis (tabela lancamentos e integração com Lancamaux) no H2.
 * Interface 100% em código Java Swing puro (sem .form), Java 17 LTS.
 *
 * Máquina de Estados padrão:
 *   0 = INATIVO   (navegação/consulta - fundo ciano)
 *   1 = INCLUINDO (novo lançamento    - fundo verde)
 *   2 = ALTERANDO (edição existente   - fundo amarelo)
 */
public class LancamentosGui extends JDialog {

    public static final int STATUS_INATIVO   = 0;
    public static final int STATUS_INCLUINDO = 1;
    public static final int STATUS_ALTERANDO = 2;

    private static final Color COR_INATIVO      = Color.CYAN;
    private static final Color COR_INCLUINDO    = Color.GREEN;
    private static final Color COR_ALTERANDO    = Color.YELLOW;
    private static final Color COR_EDITAVEL     = Color.WHITE;
    private static final Color COR_SOMENTE_LEIT = Color.ORANGE;
    private static final Color COR_NAVEGACAO    = new Color(105, 144, 146);
    private static final Color COR_MULTIPLAS    = new Color(0, 164, 0);

    final LancamentosTableData m_dataLanc = new LancamentosTableData();
    private final ULancamentos uLancamentos = new ULancamentos();
    private final UHistoricos uHistoricos = new UHistoricos();
    private final UParamVar uParamVar = new UParamVar();

    int statusOperacao = STATUS_INATIVO;
    int intPosicao = 0;
    private int posicaoAnterior = 0;
    private String[] snapshotCampos = new String[13];

    private boolean atualizandoProgramaticamente = false;
    private boolean resolvendoCampo = false;
    private boolean debitoEditadoPorClassificacao = false;
    private boolean creditoEditadoPorClassificacao = false;

    String strInicioDoPeriodoContabil = "";
    String strFimDoPeriodoContabil = "";

    // Actions (mantidas para compatibilidade de atalhos Alt+Tecla e módulos auxiliares)
    private final Action acaoMostrarTabelaLancamentos = new MostrarTabelaDeLancamentos();
    private final Action acaoVoltar2                  = new Voltar2();
    private final Action acaoBalancete                = new Balancete();
    private final Action acaoNovoPeriodo              = new NovoPeriodo();
    private final Action acaoRazao                    = new Razao();
    private final Action acaoPlanoDeContas            = new PlanoDeContasAction();
    private final Action acaoHistoricos               = new HistoricosAction();
    private final Action acaoMolde                    = new MoldeAction();
    private final Action acaoAlterarData              = new AlterarDataAction();
    private final Action acaoExcluirPartidaMultipla   = new ExcluirPartidaMultiplaAction();

    // Componentes Swing
    final JPanel jpnlNavegar           = new JPanel();
    final JPanel jpnlPartidaSimples    = new JPanel();
    final JPanel jpnlPartidasMultiplas = new JPanel();
    final JPanel jpnlOperacoes         = new JPanel();
    final JPanel jpnlStatus            = new JPanel();
    final JPanel jpnlProcurar          = new JPanel();
    final JPanel jpnlConsultas         = new JPanel();

    final JLabel jlblPartidaSimples = new JLabel("Partida Simples");
    final JLabel jlblStatus         = new JLabel("INATIVO");
    final JLabel jlblPosicao        = new JLabel("");
    final JLabel jlblPeriodoInfo    = new JLabel("");

    // Botões de navegação
    final JButton jbtnInicio   = new JButton("<<");
    final JButton jbtnAnterior = new JButton("<");
    final JButton jbtnSeguinte = new JButton(">");
    final JButton jbtnFim      = new JButton(">>");

    // Botões de Partidas Múltiplas (prontos para Etapa 7)
    final JButton jbtnExcluirPartidaMultipla = new JButton(acaoExcluirPartidaMultipla);
    final JButton jbtnAlterarData            = new JButton(acaoAlterarData);
    final JButton jbtnMolde                  = new JButton(acaoMolde);

    // Botões de Operações
    final JButton jbtnIncluir  = new JButton("Incluir F5");
    final JButton jbtnAlterar  = new JButton("Alterar F6");
    final JButton jbtnExcluir  = new JButton("Excluir F9");
    final JButton jbtnCancelar = new JButton("Cancelar F7");
    final JButton jbtnGravar   = new JButton("Gravar F8");
    final JButton jbtnVoltar   = new JButton("Voltar F4");
    final JButton jbtnVoltar2  = new JButton(acaoVoltar2);

    // Botões de Pesquisa e Consultas
    final JButton jbtnMostrarTabelaDeLancamentos = new JButton(acaoMostrarTabelaLancamentos);
    final JButton jbtnAchar                      = new JButton("Achar F3");
    final JButton jbtnHistoricos                 = new JButton(acaoHistoricos);
    final JButton jbtnPlanoDeContas              = new JButton(acaoPlanoDeContas);
    final JButton jbtnRazao                      = new JButton(acaoRazao);
    final JButton jbtnNovoPeriodo                = new JButton(acaoNovoPeriodo);
    final JButton jbtnConsultarConta             = new JButton("Consultar Conta F2");
    final JButton jbtnBalancete                  = new JButton(acaoBalancete);

    // Campos de dados do lançamento
    final JTextField jtxfDataDoLancamento   = new JTextField();
    final JTextField jtxfClave              = new JTextField();
    final JTextField jtxfCodRedDebito       = new JTextField();
    final JTextField jtxfPlanConDebito      = new JTextField();
    final JTextField jtxfNomeContaDebito    = new JTextField();
    final JTextField jtxfCodRedCredito      = new JTextField();
    final JTextField jtxfPlanConCredito     = new JTextField();
    final JTextField jtxfNomeContaCredito   = new JTextField();
    final JTextField jtxfValor              = new JTextField();
    final JTextField jtxfCodigoDoHistorico  = new JTextField();
    final JTextField jtxfTextoDoHistorico   = new JTextField();
    final JTextField jtxfTextoDoComplemento = new JTextField();
    final JTextField jtxfNaoPrimeiraFormula = new JTextField();
    final JTextField jtxfProcurar           = new JTextField();

    static MyOwnFocusTraversalPolicy newPolicy;

    // ==================== Construtores ====================

    public LancamentosGui(
            Frame f, String title, String message,
            String strPeriodoContabilInicio, String strPeriodoContabilFim) {
        this(f, title, strPeriodoContabilInicio, strPeriodoContabilFim, true);
    }

    public LancamentosGui(
            Frame f, String title, String message, Connection con,
            String strPeriodoContabilInicio, String strPeriodoContabilFim) {
        this(f, title, strPeriodoContabilInicio, strPeriodoContabilFim, true);
    }

    public LancamentosGui(
            JDialog f, String title, String message, Connection con,
            String strPeriodoContabilInicio, String strPeriodoContabilFim) {
        super(f, title, true);
        inicializar(strPeriodoContabilInicio, strPeriodoContabilFim, true);
    }

    public LancamentosGui(
            JDialog f, String title, String message,
            String strPeriodoContabilInicio, String strPeriodoContabilFim) {
        super(f, title, true);
        inicializar(strPeriodoContabilInicio, strPeriodoContabilFim, true);
    }

    /**
     * Construtor interno para testes automatizados sem bloqueio modal.
     */
    LancamentosGui(
            Frame f, String title,
            String strPeriodoContabilInicio, String strPeriodoContabilFim,
            boolean exibirAutomaticamente) {
        super(f, title, true);
        inicializar(strPeriodoContabilInicio, strPeriodoContabilFim, exibirAutomaticamente);
    }

    private void inicializar(
            String periodoInicioParam, String periodoFimParam, boolean exibirAutomaticamente) {
        carregarPeriodoContabil(periodoInicioParam, periodoFimParam);
        montarInterface();
        configurarNavegacaoFoco();
        configurarAtalhosTeclado();
        carregarLancamentos(-1L);

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                voltar();
            }
        });

        if (exibirAutomaticamente) {
            setVisible(true);
        }
    }

    private void carregarPeriodoContabil(String periodoInicioParam, String periodoFimParam) {
        String iniBanco = uParamVar.obterDataInicial();
        String fimBanco = uParamVar.obterDataFinal();

        String ini = !iniBanco.isEmpty() ? iniBanco : ValidadorData.paraAAAAMMDD(periodoInicioParam);
        String fim = !fimBanco.isEmpty() ? fimBanco : ValidadorData.paraAAAAMMDD(periodoFimParam);

        strInicioDoPeriodoContabil = ini == null ? "" : ini;
        strFimDoPeriodoContabil = fim == null ? "" : fim;
    }

    // ==================== Montagem da Interface Swing Pura ====================

    private void montarInterface() {
        setTitle("Calamus 2 - Lançamentos Contábeis (Java 17 + H2)");
        setSize(new Dimension(760, 525));
        setResizable(false);
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((screen.width - getWidth()) / 2, (screen.height - getHeight()) / 2);

        JPanel contentPane = new JPanel(null);
        setContentPane(contentPane);

        Border bordaEtched = BorderFactory.createEtchedBorder(Color.WHITE, new Color(148, 145, 140));
        Border bordaLinha  = BorderFactory.createLineBorder(Color.DARK_GRAY, 1);
        Border bordaRaised = new EtchedBorder(EtchedBorder.RAISED, Color.WHITE, new Color(148, 145, 140));

        Font fonteLabel = new Font("Dialog", Font.PLAIN, 12);
        Font fonteBtn   = new Font("Dialog", Font.PLAIN, 12);
        Font fonteDica  = new Font("Dialog", Font.ITALIC, 11);

        // ===== Topo Esquerdo: Navegação (<< < > >>) =====
        jpnlNavegar.setBackground(COR_NAVEGACAO);
        jpnlNavegar.setBorder(bordaEtched);
        jpnlNavegar.setBounds(new Rectangle(14, 18, 208, 42));
        jpnlNavegar.setLayout(null);

        configurarBotao(jbtnInicio,   "<<", 10, 8, 40, 25, fonteBtn);
        configurarBotao(jbtnAnterior, "<",  58, 8, 40, 25, fonteBtn);
        configurarBotao(jbtnSeguinte, ">",  106, 8, 40, 25, fonteBtn);
        configurarBotao(jbtnFim,      ">>", 154, 8, 40, 25, fonteBtn);

        jpnlNavegar.add(jbtnInicio);
        jpnlNavegar.add(jbtnAnterior);
        jpnlNavegar.add(jbtnSeguinte);
        jpnlNavegar.add(jbtnFim);
        contentPane.add(jpnlNavegar);

        // ===== Topo Centro: Banner Partida Simples =====
        jpnlPartidaSimples.setBackground(Color.BLUE);
        jpnlPartidaSimples.setBorder(bordaLinha);
        jpnlPartidaSimples.setBounds(new Rectangle(232, 18, 204, 42));
        jpnlPartidaSimples.setLayout(new BorderLayout());

        jlblPartidaSimples.setFont(new Font("Dialog", Font.BOLD, 18));
        jlblPartidaSimples.setForeground(Color.WHITE);
        jlblPartidaSimples.setHorizontalAlignment(SwingConstants.CENTER);
        jpnlPartidaSimples.add(jlblPartidaSimples, BorderLayout.CENTER);
        contentPane.add(jpnlPartidaSimples);

        // ===== Topo Direito: Partidas Múltiplas (Etapa 7) =====
        jpnlPartidasMultiplas.setBackground(COR_MULTIPLAS);
        jpnlPartidasMultiplas.setBorder(
                new TitledBorder(bordaLinha, " Partidas Múltiplas ", 0, 0, new Font("Dialog", Font.BOLD, 11)));
        jpnlPartidasMultiplas.setBounds(new Rectangle(448, 8, 286, 56));
        jpnlPartidasMultiplas.setLayout(null);

        configurarBotao(jbtnExcluirPartidaMultipla, null, 10, 20, 76, 25, fonteBtn);
        configurarBotao(jbtnAlterarData,            null, 94, 20, 102, 25, fonteBtn);
        configurarBotao(jbtnMolde,                  null, 204, 20, 70, 25, fonteBtn);

        jpnlPartidasMultiplas.add(jbtnExcluirPartidaMultipla);
        jpnlPartidasMultiplas.add(jbtnAlterarData);
        jpnlPartidasMultiplas.add(jbtnMolde);
        contentPane.add(jpnlPartidasMultiplas);

        // ===== Barra de Operações =====
        jpnlOperacoes.setBackground(Color.GRAY);
        jpnlOperacoes.setBorder(bordaLinha);
        jpnlOperacoes.setBounds(new Rectangle(64, 72, 622, 36));
        jpnlOperacoes.setLayout(null);

        configurarBotao(jbtnIncluir,  "Incluir F5",  12,  5, 88, 25, fonteBtn);
        configurarBotao(jbtnAlterar,  "Alterar F6",  108, 5, 88, 25, fonteBtn);
        configurarBotao(jbtnExcluir,  "Excluir F9",  204, 5, 88, 25, fonteBtn);
        configurarBotao(jbtnCancelar, "Cancelar F7", 300, 5, 102, 25, fonteBtn);
        configurarBotao(jbtnGravar,   "Gravar F8",   410, 5, 96, 25, fonteBtn);
        configurarBotao(jbtnVoltar,   "Voltar F4",   514, 5, 94, 25, fonteBtn);

        jpnlOperacoes.add(jbtnIncluir);
        jpnlOperacoes.add(jbtnAlterar);
        jpnlOperacoes.add(jbtnExcluir);
        jpnlOperacoes.add(jbtnCancelar);
        jpnlOperacoes.add(jbtnGravar);
        jpnlOperacoes.add(jbtnVoltar);
        contentPane.add(jpnlOperacoes);

        // ===== Data do Lançamento + Clave + Mostrar Tabela =====
        JLabel jlblDataDoLancamento = new JLabel("Data do Lançamento (F11):");
        jlblDataDoLancamento.setFont(fonteLabel);
        jlblDataDoLancamento.setBounds(new Rectangle(18, 120, 155, 20));
        contentPane.add(jlblDataDoLancamento);

        jtxfDataDoLancamento.setBounds(new Rectangle(176, 118, 92, 22));
        jtxfDataDoLancamento.setToolTipText("Formatos aceitos: ddmmaa, ddmmaaaa, aaaammdd ou dd/mm/aaaa");
        contentPane.add(jtxfDataDoLancamento);

        JLabel jlblClave = new JLabel("Clave:");
        jlblClave.setFont(fonteLabel);
        jlblClave.setBounds(new Rectangle(284, 120, 42, 20));
        contentPane.add(jlblClave);

        jtxfClave.setBounds(new Rectangle(328, 118, 72, 22));
        jtxfClave.setEditable(false);
        jtxfClave.setBackground(COR_SOMENTE_LEIT);
        jtxfClave.setHorizontalAlignment(SwingConstants.RIGHT);
        jtxfClave.setFocusable(false);
        contentPane.add(jtxfClave);

        configurarBotao(jbtnMostrarTabelaDeLancamentos, null, 488, 117, 232, 26, fonteBtn);
        contentPane.add(jbtnMostrarTabelaDeLancamentos);

        jlblPeriodoInfo.setFont(fonteDica);
        jlblPeriodoInfo.setForeground(Color.DARK_GRAY);
        jlblPeriodoInfo.setBounds(new Rectangle(18, 142, 420, 16));
        atualizarTextoPeriodoInfo();
        contentPane.add(jlblPeriodoInfo);

        jlblPosicao.setFont(fonteDica);
        jlblPosicao.setHorizontalAlignment(SwingConstants.RIGHT);
        jlblPosicao.setBounds(new Rectangle(488, 144, 232, 16));
        contentPane.add(jlblPosicao);

        // ===== Contas Débito e Crédito (Bidirecional: Código Reduzido ou Classificação) =====
        JLabel jlblCodRed = new JLabel("Cód. Reduzido");
        jlblCodRed.setFont(fonteLabel);
        jlblCodRed.setBounds(new Rectangle(96, 162, 92, 18));
        contentPane.add(jlblCodRed);

        JLabel jlblCodPlano = new JLabel("Classificação (Plano de Contas)");
        jlblCodPlano.setFont(fonteLabel);
        jlblCodPlano.setBounds(new Rectangle(194, 162, 185, 18));
        contentPane.add(jlblCodPlano);

        JLabel jlblNomeConta = new JLabel("Nome da Conta (Analítica)");
        jlblNomeConta.setFont(fonteLabel);
        jlblNomeConta.setBounds(new Rectangle(384, 162, 200, 18));
        contentPane.add(jlblNomeConta);

        JLabel jlblDebito = new JLabel("Débito:");
        jlblDebito.setFont(fonteLabel);
        jlblDebito.setBounds(new Rectangle(24, 184, 62, 22));
        contentPane.add(jlblDebito);

        jtxfCodRedDebito.setBounds(new Rectangle(96, 184, 72, 22));
        jtxfCodRedDebito.setToolTipText("Código reduzido da conta Analítica (ou 0 para Lançamento Múltiplo)");
        contentPane.add(jtxfCodRedDebito);

        jtxfPlanConDebito.setBounds(new Rectangle(194, 184, 180, 22));
        jtxfPlanConDebito.setToolTipText("Código de classificação (ou * / 0 para Lançamento Múltiplo)");
        contentPane.add(jtxfPlanConDebito);

        jtxfNomeContaDebito.setBounds(new Rectangle(384, 184, 336, 22));
        jtxfNomeContaDebito.setEditable(false);
        jtxfNomeContaDebito.setBackground(COR_SOMENTE_LEIT);
        jtxfNomeContaDebito.setFocusable(false);
        contentPane.add(jtxfNomeContaDebito);

        JLabel jlblCredito = new JLabel("Crédito:");
        jlblCredito.setFont(fonteLabel);
        jlblCredito.setBounds(new Rectangle(24, 212, 62, 22));
        contentPane.add(jlblCredito);

        jtxfCodRedCredito.setBounds(new Rectangle(96, 212, 72, 22));
        jtxfCodRedCredito.setToolTipText("Código reduzido da conta Analítica (ou 0 para Lançamento Múltiplo)");
        contentPane.add(jtxfCodRedCredito);

        jtxfPlanConCredito.setBounds(new Rectangle(194, 212, 180, 22));
        jtxfPlanConCredito.setToolTipText("Código de classificação (ou * / 0 para Lançamento Múltiplo)");
        contentPane.add(jtxfPlanConCredito);

        jtxfNomeContaCredito.setBounds(new Rectangle(384, 212, 336, 22));
        jtxfNomeContaCredito.setEditable(false);
        jtxfNomeContaCredito.setBackground(COR_SOMENTE_LEIT);
        jtxfNomeContaCredito.setFocusable(false);
        contentPane.add(jtxfNomeContaCredito);

        // ===== Valor + Status =====
        JLabel jlblValor = new JLabel("Valor:");
        jlblValor.setFont(fonteLabel);
        jlblValor.setBounds(new Rectangle(24, 246, 62, 22));
        contentPane.add(jlblValor);

        jtxfValor.setBounds(new Rectangle(96, 246, 140, 22));
        jtxfValor.setToolTipText("Sem separador de milhares; vírgula ou ponto decimal com até 2 casas (ex.: 1500,50)");
        contentPane.add(jtxfValor);

        JLabel jlblDicaValor = new JLabel("Sem separador de milhares (ex.: 1500,50)");
        jlblDicaValor.setFont(fonteDica);
        jlblDicaValor.setForeground(Color.DARK_GRAY);
        jlblDicaValor.setBounds(new Rectangle(244, 248, 230, 18));
        contentPane.add(jlblDicaValor);

        jpnlStatus.setBackground(COR_INATIVO);
        jpnlStatus.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        jpnlStatus.setBounds(new Rectangle(496, 244, 224, 42));
        jpnlStatus.setLayout(new BorderLayout());

        jlblStatus.setFont(new Font("Dialog", Font.BOLD, 18));
        jlblStatus.setHorizontalAlignment(SwingConstants.CENTER);
        jpnlStatus.add(jlblStatus, BorderLayout.CENTER);
        contentPane.add(jpnlStatus);

        // ===== Histórico =====
        JLabel jlblCodHistorico = new JLabel("Cód. Histórico:");
        jlblCodHistorico.setFont(fonteLabel);
        jlblCodHistorico.setBounds(new Rectangle(24, 276, 98, 22));
        contentPane.add(jlblCodHistorico);

        jtxfCodigoDoHistorico.setBounds(new Rectangle(126, 276, 66, 22));
        jtxfCodigoDoHistorico.setToolTipText("Código cadastrado na tabela de Históricos (ou 0 para sem histórico padrão)");
        contentPane.add(jtxfCodigoDoHistorico);

        jtxfTextoDoHistorico.setBounds(new Rectangle(200, 276, 286, 22));
        jtxfTextoDoHistorico.setEditable(false);
        jtxfTextoDoHistorico.setBackground(COR_SOMENTE_LEIT);
        jtxfTextoDoHistorico.setFocusable(false);
        contentPane.add(jtxfTextoDoHistorico);

        // ===== Complemento =====
        JLabel jlblComplemento = new JLabel("Complemento:");
        jlblComplemento.setFont(fonteLabel);
        jlblComplemento.setBounds(new Rectangle(24, 306, 98, 22));
        contentPane.add(jlblComplemento);

        jtxfTextoDoComplemento.setBounds(new Rectangle(126, 306, 594, 22));
        jtxfTextoDoComplemento.setToolTipText("Texto complementar opcional (máximo 70 caracteres)");
        contentPane.add(jtxfTextoDoComplemento);

        // ===== Não Primeira Fórmula + Voltar2 + Procurar pela Clave =====
        JLabel jlblNPF = new JLabel("Não Primeira Fórmula:");
        jlblNPF.setFont(fonteLabel);
        jlblNPF.setBounds(new Rectangle(24, 342, 138, 22));
        contentPane.add(jlblNPF);

        jtxfNaoPrimeiraFormula.setBounds(new Rectangle(164, 342, 72, 22));
        jtxfNaoPrimeiraFormula.setEditable(false);
        jtxfNaoPrimeiraFormula.setBackground(COR_SOMENTE_LEIT);
        jtxfNaoPrimeiraFormula.setHorizontalAlignment(SwingConstants.RIGHT);
        jtxfNaoPrimeiraFormula.setFocusable(false);
        contentPane.add(jtxfNaoPrimeiraFormula);

        configurarBotao(jbtnVoltar2, null, 368, 372, 104, 26, fonteBtn);
        contentPane.add(jbtnVoltar2);

        jpnlProcurar.setBackground(COR_NAVEGACAO);
        jpnlProcurar.setBorder(
                new TitledBorder(bordaLinha, " Consultar pela Clave F12 ", 0, 0, new Font("Dialog", Font.PLAIN, 11)));
        jpnlProcurar.setBounds(new Rectangle(522, 336, 198, 92));
        jpnlProcurar.setLayout(null);

        jtxfProcurar.setBounds(new Rectangle(54, 24, 90, 22));
        jtxfProcurar.setToolTipText("Digite o número da Clave e pressione Enter ou Achar F3");
        jpnlProcurar.add(jtxfProcurar);

        configurarBotao(jbtnAchar, "Achar F3", 40, 54, 118, 25, fonteBtn);
        jpnlProcurar.add(jbtnAchar);
        contentPane.add(jpnlProcurar);

        // ===== Barra Inferior de Consultas e Relatórios =====
        jpnlConsultas.setBackground(Color.LIGHT_GRAY);
        jpnlConsultas.setBorder(bordaRaised);
        jpnlConsultas.setBounds(new Rectangle(26, 442, 700, 40));
        jpnlConsultas.setLayout(null);

        configurarBotao(jbtnHistoricos,     null,                 10, 7,  92, 25, fonteBtn);
        configurarBotao(jbtnPlanoDeContas,  null,                108, 7, 126, 25, fonteBtn);
        configurarBotao(jbtnRazao,          null,                240, 7,  74, 25, fonteBtn);
        configurarBotao(jbtnNovoPeriodo,    null,                320, 7, 108, 25, fonteBtn);
        configurarBotao(jbtnConsultarConta, "Consultar Conta F2",434, 7, 140, 25, fonteBtn);
        configurarBotao(jbtnBalancete,      null,                580, 7, 106, 25, fonteBtn);

        jpnlConsultas.add(jbtnHistoricos);
        jpnlConsultas.add(jbtnPlanoDeContas);
        jpnlConsultas.add(jbtnRazao);
        jpnlConsultas.add(jbtnNovoPeriodo);
        jpnlConsultas.add(jbtnConsultarConta);
        jpnlConsultas.add(jbtnBalancete);
        contentPane.add(jpnlConsultas);

        registrarListeners();
    }

    private void configurarBotao(
            JButton botao, String texto, int x, int y, int largura, int altura, Font fonte) {
        botao.setBounds(new Rectangle(x, y, largura, altura));
        botao.setMargin(new Insets(2, 2, 2, 2));
        botao.setFont(fonte);
        if (texto != null) {
            botao.setText(texto);
        }
        botao.setFocusable(false);
    }

    private void registrarListeners() {
        // Navegação
        jbtnInicio.addActionListener(e -> inicio());
        jbtnAnterior.addActionListener(e -> anterior());
        jbtnSeguinte.addActionListener(e -> seguinte());
        jbtnFim.addActionListener(e -> fim());

        // Pesquisa
        jbtnAchar.addActionListener(e -> Achar());
        jtxfProcurar.addActionListener(e -> Achar());

        // Operações CRUD
        jbtnIncluir.addActionListener(e -> incluirLancamento());
        jbtnAlterar.addActionListener(e -> alterarLancamento());
        jbtnExcluir.addActionListener(e -> excluirLancamento());
        jbtnCancelar.addActionListener(e -> cancelarLancamento());
        jbtnGravar.addActionListener(e -> gravarLancamento());
        jbtnVoltar.addActionListener(e -> voltar());
        jbtnConsultarConta.addActionListener(e -> consultarContas());

        // Popups para cliques em botões bloqueados
        for (JButton b : List.of(
                jbtnIncluir, jbtnAlterar, jbtnExcluir, jbtnVoltar, jbtnVoltar2,
                jbtnInicio, jbtnAnterior, jbtnSeguinte, jbtnFim, jbtnAchar,
                jbtnMostrarTabelaDeLancamentos, jbtnExcluirPartidaMultipla,
                jbtnAlterarData, jbtnMolde, jbtnRazao, jbtnNovoPeriodo,
                jbtnConsultarConta, jbtnBalancete)) {
            registrarAlertaCliqueBloqueado(b, true);
        }
        registrarAlertaCliqueBloqueado(jbtnGravar, false);

        // Rastreamento bidirecional dos campos de Débito e Crédito
        instalarRastreadorEdicao(jtxfCodRedDebito, () -> debitoEditadoPorClassificacao = false);
        instalarRastreadorEdicao(jtxfPlanConDebito, () -> debitoEditadoPorClassificacao = true);
        instalarRastreadorEdicao(jtxfCodRedCredito, () -> creditoEditadoPorClassificacao = false);
        instalarRastreadorEdicao(jtxfPlanConCredito, () -> creditoEditadoPorClassificacao = true);

        // Formatação automática de data ao sair do campo + alerta se bloqueada em Lançamento Múltiplo
        jtxfDataDoLancamento.setColumns(8);
        jtxfDataDoLancamento.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (statusOperacao == STATUS_ALTERANDO
                        && !jtxfDataDoLancamento.isEditable()
                        && parseLongSeguro(jtxfNaoPrimeiraFormula.getText()) > 0L) {
                    JOptionPane.showMessageDialog(
                            LancamentosGui.this,
                            "Não é permitido alterar individualmente a data de uma partida pertencente a um "
                                    + "Lançamento Múltiplo (CNPF " + jtxfNaoPrimeiraFormula.getText().trim() + ").\n\n"
                                    + "Cancele (F7) e utilize o botão 'Alterar Data' do agrupamento 'Partidas Múltiplas' "
                                    + "(canto superior direito) para alterar a data de todo o lote.",
                            "Alteração de Data Bloqueada",
                            JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        jtxfDataDoLancamento.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (ignorarEventoFoco(e)) {
                    return;
                }
                formatarCampoDataSeValida();
            }
        });
        jtxfDataDoLancamento.addActionListener(e -> formatarCampoDataSeValida());

        // Busca bidirecional Débito
        jtxfCodRedDebito.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (!ignorarEventoFoco(e) && !debitoEditadoPorClassificacao) {
                    resolverContaDebitoPorReduzido(false);
                }
            }
        });
        jtxfCodRedDebito.addActionListener(e -> resolverContaDebitoPorReduzido(true));

        jtxfPlanConDebito.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (!ignorarEventoFoco(e) && debitoEditadoPorClassificacao) {
                    resolverContaDebitoPorClassificacao(false);
                }
            }
        });
        jtxfPlanConDebito.addActionListener(e -> resolverContaDebitoPorClassificacao(true));

        // Busca bidirecional Crédito
        jtxfCodRedCredito.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (!ignorarEventoFoco(e) && !creditoEditadoPorClassificacao) {
                    resolverContaCreditoPorReduzido(false);
                }
            }
        });
        jtxfCodRedCredito.addActionListener(e -> resolverContaCreditoPorReduzido(true));

        jtxfPlanConCredito.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (!ignorarEventoFoco(e) && creditoEditadoPorClassificacao) {
                    resolverContaCreditoPorClassificacao(false);
                }
            }
        });
        jtxfPlanConCredito.addActionListener(e -> resolverContaCreditoPorClassificacao(true));

        // Busca automática de Histórico
        jtxfCodigoDoHistorico.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (!ignorarEventoFoco(e)) {
                    resolverHistorico(false);
                }
            }
        });
        jtxfCodigoDoHistorico.addActionListener(e -> resolverHistorico(true));
    }

    private void instalarRastreadorEdicao(JTextField campo, Runnable aoEditar) {
        campo.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e)  { if (!atualizandoProgramaticamente) aoEditar.run(); }
            @Override public void removeUpdate(DocumentEvent e)  { if (!atualizandoProgramaticamente) aoEditar.run(); }
            @Override public void changedUpdate(DocumentEvent e) { if (!atualizandoProgramaticamente) aoEditar.run(); }
        });
    }

    private boolean ignorarEventoFoco(FocusEvent e) {
        if (statusOperacao == STATUS_INATIVO || resolvendoCampo || atualizandoProgramaticamente) {
            return true;
        }
        if (e.isTemporary()) {
            return true;
        }
        Component destino = e.getOppositeComponent();
        return destino == jbtnCancelar;
    }

    private void registrarAlertaCliqueBloqueado(JButton botao, boolean bloquearEmOperacao) {
        botao.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (botao.isEnabled()) {
                    return;
                }
                if (bloquearEmOperacao && statusOperacao != STATUS_INATIVO) {
                    exibirPopupOperacaoEmCurso();
                } else if (!bloquearEmOperacao && statusOperacao == STATUS_INATIVO) {
                    exibirPopupNenhumaOperacao();
                }
            }
        });
    }

    private void configurarNavegacaoFoco() {
        newPolicy = new MyOwnFocusTraversalPolicy();
        Set<AWTKeyStroke> forwardKeys =
                getFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
        Set<AWTKeyStroke> newForwardKeys = new HashSet<>(forwardKeys);
        newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
        setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
        setFocusTraversalPolicy(newPolicy);
    }

    private void configurarAtalhosTeclado() {
        JComponent root = getRootPane();
        registrarAtalho(root, KeyEvent.VK_F2,        "consultarContas", this::consultarContas);
        registrarAtalho(root, KeyEvent.VK_F3,        "achar",           this::Achar);
        registrarAtalho(root, KeyEvent.VK_F4,        "voltar",          this::voltar);
        registrarAtalho(root, KeyEvent.VK_ESCAPE,    "voltarEsc",       this::voltar);
        registrarAtalho(root, KeyEvent.VK_F5,        "incluir",         this::incluirLancamento);
        registrarAtalho(root, KeyEvent.VK_F6,        "alterar",         this::alterarLancamento);
        registrarAtalho(root, KeyEvent.VK_F7,        "cancelar",        this::cancelarLancamento);
        registrarAtalho(root, KeyEvent.VK_F8,        "gravar",          this::gravarLancamento);
        registrarAtalho(root, KeyEvent.VK_F9,        "excluir",         this::excluirLancamento);
        registrarAtalho(root, KeyEvent.VK_F11,       "focoData",        this::focalizarDataDoLancamento);
        registrarAtalho(root, KeyEvent.VK_F12,       "focoProcurar",    this::focalizarConsultarPelaClave);
        registrarAtalho(root, KeyEvent.VK_HOME,      "inicio",          this::inicio);
        registrarAtalho(root, KeyEvent.VK_END,       "fim",             this::fim);
        registrarAtalho(root, KeyEvent.VK_PAGE_UP,   "seguinte",        this::seguinte);
        registrarAtalho(root, KeyEvent.VK_PAGE_DOWN, "anterior",        this::anterior);
    }

    private void registrarAtalho(JComponent root, int keyCode, String nome, Runnable acao) {
        root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(keyCode, 0), nome);
        root.getActionMap().put(nome, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                acao.run();
            }
        });
    }

    // ==================== Carga e Exibição ====================

    public void carregarLancamentos(long selecionarClave) {
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            m_dataLanc.carregarTodos();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar lançamentos do banco H2:\n" + ex.getMessage(),
                    "Erro de Banco de Dados",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
        }

        if (m_dataLanc.getRowCount() == 0) {
            intPosicao = 0;
            limparCampos();
        } else {
            if (selecionarClave > 0) {
                int idx = m_dataLanc.acharPorClave(selecionarClave);
                intPosicao = idx >= 0 ? idx : Math.min(intPosicao, m_dataLanc.getRowCount() - 1);
            } else if (intPosicao < 0 || intPosicao >= m_dataLanc.getRowCount()) {
                intPosicao = 0;
            }
            exibirRegistro(intPosicao);
        }

        aplicarEstado(STATUS_INATIVO);
    }

    public void refrescarTela() {
        long claveAtual = parseLongSeguro(jtxfClave.getText());
        carregarPeriodoContabil(strInicioDoPeriodoContabil, strFimDoPeriodoContabil);
        atualizarTextoPeriodoInfo();
        carregarLancamentos(claveAtual);
    }

    private void atualizarTextoPeriodoInfo() {
        String iniExib = ValidadorData.formatarParaExibicao(strInicioDoPeriodoContabil);
        String fimExib = ValidadorData.formatarParaExibicao(strFimDoPeriodoContabil);
        if (!iniExib.isEmpty() && !fimExib.isEmpty()) {
            jlblPeriodoInfo.setText("Período contábil vigente: " + iniExib + " a " + fimExib);
        } else {
            jlblPeriodoInfo.setText("Período contábil não configurado em Parâmetros Variáveis.");
        }
    }

    private void exibirRegistro(int indice) {
        LancamentosDados d = m_dataLanc.getDadosAt(indice);
        if (d == null) {
            limparCampos();
            return;
        }
        atualizandoProgramaticamente = true;
        try {
            jtxfDataDoLancamento.setText(d.getDataLancamFormatada());
            jtxfClave.setText(String.valueOf(d.getClave()));
            jtxfCodRedDebito.setText(String.valueOf(d.getDebitoreduzido()));
            jtxfPlanConDebito.setText(d.getDebitolongo());
            jtxfNomeContaDebito.setText(d.getNomecontadebito());
            jtxfCodRedCredito.setText(String.valueOf(d.getCreditoreduzido()));
            jtxfPlanConCredito.setText(d.getCreditolongo());
            jtxfNomeContaCredito.setText(d.getNomecontacredito());
            jtxfValor.setText(d.getValorpartida());
            jtxfCodigoDoHistorico.setText(String.valueOf(d.getCodigohistorico()));
            jtxfTextoDoHistorico.setText(d.getTextocodigohistorio());
            jtxfTextoDoComplemento.setText(d.getComplemento());
            jtxfNaoPrimeiraFormula.setText(String.valueOf(d.getNaoprimeiraformula()));
            debitoEditadoPorClassificacao = false;
            creditoEditadoPorClassificacao = false;
        } finally {
            atualizandoProgramaticamente = false;
        }
        atualizarRotuloPosicao();
    }

    private void limparCampos() {
        atualizandoProgramaticamente = true;
        try {
            jtxfDataDoLancamento.setText("");
            jtxfClave.setText("");
            jtxfCodRedDebito.setText("");
            jtxfPlanConDebito.setText("");
            jtxfNomeContaDebito.setText("");
            jtxfCodRedCredito.setText("");
            jtxfPlanConCredito.setText("");
            jtxfNomeContaCredito.setText("");
            jtxfValor.setText("");
            jtxfCodigoDoHistorico.setText("");
            jtxfTextoDoHistorico.setText("");
            jtxfTextoDoComplemento.setText("");
            jtxfNaoPrimeiraFormula.setText("0");
            debitoEditadoPorClassificacao = false;
            creditoEditadoPorClassificacao = false;
        } finally {
            atualizandoProgramaticamente = false;
        }
        atualizarRotuloPosicao();
    }

    private void atualizarRotuloPosicao() {
        int total = m_dataLanc.getRowCount();
        if (total == 0) {
            jlblPosicao.setText("Nenhum lançamento cadastrado");
        } else {
            jlblPosicao.setText("Lançamento " + (intPosicao + 1) + " de " + total);
        }
    }

    private void salvarSnapshotCampos() {
        posicaoAnterior = intPosicao;
        snapshotCampos = new String[] {
            jtxfDataDoLancamento.getText(),
            jtxfClave.getText(),
            jtxfCodRedDebito.getText(),
            jtxfPlanConDebito.getText(),
            jtxfNomeContaDebito.getText(),
            jtxfCodRedCredito.getText(),
            jtxfPlanConCredito.getText(),
            jtxfNomeContaCredito.getText(),
            jtxfValor.getText(),
            jtxfCodigoDoHistorico.getText(),
            jtxfTextoDoHistorico.getText(),
            jtxfTextoDoComplemento.getText(),
            jtxfNaoPrimeiraFormula.getText()
        };
    }

    private void restaurarSnapshotCampos() {
        intPosicao = posicaoAnterior;
        atualizandoProgramaticamente = true;
        try {
            jtxfDataDoLancamento.setText(snapshotCampos[0]);
            jtxfClave.setText(snapshotCampos[1]);
            jtxfCodRedDebito.setText(snapshotCampos[2]);
            jtxfPlanConDebito.setText(snapshotCampos[3]);
            jtxfNomeContaDebito.setText(snapshotCampos[4]);
            jtxfCodRedCredito.setText(snapshotCampos[5]);
            jtxfPlanConCredito.setText(snapshotCampos[6]);
            jtxfNomeContaCredito.setText(snapshotCampos[7]);
            jtxfValor.setText(snapshotCampos[8]);
            jtxfCodigoDoHistorico.setText(snapshotCampos[9]);
            jtxfTextoDoHistorico.setText(snapshotCampos[10]);
            jtxfTextoDoComplemento.setText(snapshotCampos[11]);
            jtxfNaoPrimeiraFormula.setText(snapshotCampos[12]);
            debitoEditadoPorClassificacao = false;
            creditoEditadoPorClassificacao = false;
        } finally {
            atualizandoProgramaticamente = false;
        }
        atualizarRotuloPosicao();
    }

    // ==================== Máquina de Estados ====================

    private void aplicarEstado(int novoStatus) {
        this.statusOperacao = novoStatus;
        boolean editando = (novoStatus != STATUS_INATIVO);
        boolean temRegistros = m_dataLanc.getRowCount() > 0;

        // Painel de status colorido
        switch (novoStatus) {
            case STATUS_INCLUINDO -> {
                jpnlStatus.setBackground(COR_INCLUINDO);
                jlblStatus.setText("INCLUINDO");
            }
            case STATUS_ALTERANDO -> {
                jpnlStatus.setBackground(COR_ALTERANDO);
                jlblStatus.setText("ALTERANDO");
            }
            default -> {
                jpnlStatus.setBackground(COR_INATIVO);
                jlblStatus.setText("INATIVO");
            }
        }

        // Campos editáveis vs somente leitura
        Color corCampo = editando ? COR_EDITAVEL : COR_INATIVO;
        for (JTextField campo : List.of(
                jtxfDataDoLancamento,
                jtxfCodRedDebito, jtxfPlanConDebito,
                jtxfCodRedCredito, jtxfPlanConCredito,
                jtxfValor, jtxfCodigoDoHistorico, jtxfTextoDoComplemento)) {
            campo.setEditable(editando);
            campo.setBackground(corCampo);
        }

        // Etapa 13: Impedir alterar a data de partida individual pertencente a Lançamento Múltiplo
        boolean alterandoMultiplo = (novoStatus == STATUS_ALTERANDO)
                && parseLongSeguro(jtxfNaoPrimeiraFormula.getText()) > 0L;
        if (alterandoMultiplo) {
            jtxfDataDoLancamento.setEditable(false);
            jtxfDataDoLancamento.setBackground(COR_SOMENTE_LEIT);
            jtxfDataDoLancamento.setToolTipText(
                    "Bloqueado para Lançamento Múltiplo: use o botão 'Alterar Data' em Partidas Múltiplas.");
        } else {
            jtxfDataDoLancamento.setToolTipText("Aceita ddmmaa, ddmmaaaa, aaaammdd ou dd/mm/aaaa");
        }

        // Campos imutáveis / calculados automaticamente
        jtxfClave.setEditable(false);
        jtxfClave.setBackground(COR_SOMENTE_LEIT);
        jtxfNomeContaDebito.setEditable(false);
        jtxfNomeContaDebito.setBackground(COR_SOMENTE_LEIT);
        jtxfNomeContaCredito.setEditable(false);
        jtxfNomeContaCredito.setBackground(COR_SOMENTE_LEIT);
        jtxfTextoDoHistorico.setEditable(false);
        jtxfTextoDoHistorico.setBackground(COR_SOMENTE_LEIT);
        jtxfNaoPrimeiraFormula.setEditable(false);
        jtxfNaoPrimeiraFormula.setBackground(COR_SOMENTE_LEIT);

        // Pesquisa pela clave
        jtxfProcurar.setEditable(!editando);
        jtxfProcurar.setBackground(editando ? Color.LIGHT_GRAY : Color.WHITE);

        // Botões de Operação
        jbtnIncluir.setEnabled(!editando);
        jbtnAlterar.setEnabled(!editando && temRegistros);
        jbtnExcluir.setEnabled(!editando && temRegistros);
        jbtnGravar.setEnabled(editando);
        jbtnCancelar.setEnabled(editando);
        jbtnVoltar.setEnabled(!editando);
        jbtnVoltar2.setEnabled(!editando);

        // Navegação e Pesquisa
        jbtnInicio.setEnabled(!editando && temRegistros);
        jbtnAnterior.setEnabled(!editando && temRegistros);
        jbtnSeguinte.setEnabled(!editando && temRegistros);
        jbtnFim.setEnabled(!editando && temRegistros);
        jbtnAchar.setEnabled(!editando && temRegistros);

        // Partidas Múltiplas e Relatórios/Consultas pesadas
        jbtnMostrarTabelaDeLancamentos.setEnabled(!editando);
        jbtnExcluirPartidaMultipla.setEnabled(!editando && temRegistros);
        jbtnAlterarData.setEnabled(!editando && temRegistros);
        jbtnMolde.setEnabled(!editando && temRegistros);
        jbtnRazao.setEnabled(!editando);
        jbtnNovoPeriodo.setEnabled(!editando);
        jbtnConsultarConta.setEnabled(!editando);
        jbtnBalancete.setEnabled(!editando);

        // Consultas diretas sem perda de contexto (sempre disponíveis)
        jbtnPlanoDeContas.setEnabled(true);
        jbtnHistoricos.setEnabled(true);
    }

    // ==================== Preenchimento Automático (Contas, Data e Histórico) ====================

    private void formatarCampoDataSeValida() {
        String txt = jtxfDataDoLancamento.getText().trim();
        if (txt.isEmpty()) {
            return;
        }
        String aaaammdd = ValidadorData.paraAAAAMMDD(txt);
        if (aaaammdd != null) {
            atualizandoProgramaticamente = true;
            try {
                jtxfDataDoLancamento.setText(ValidadorData.formatarParaExibicao(aaaammdd));
            } finally {
                atualizandoProgramaticamente = false;
            }
        }
    }

    boolean resolverContaDebitoPorReduzido(boolean exibirPopupErro) {
        return resolverContaPorReduzido(
                jtxfCodRedDebito, jtxfPlanConDebito, jtxfNomeContaDebito, "Débito", exibirPopupErro);
    }

    boolean resolverContaDebitoPorClassificacao(boolean exibirPopupErro) {
        return resolverContaPorClassificacao(
                jtxfCodRedDebito, jtxfPlanConDebito, jtxfNomeContaDebito, "Débito", exibirPopupErro);
    }

    boolean resolverContaCreditoPorReduzido(boolean exibirPopupErro) {
        return resolverContaPorReduzido(
                jtxfCodRedCredito, jtxfPlanConCredito, jtxfNomeContaCredito, "Crédito", exibirPopupErro);
    }

    boolean resolverContaCreditoPorClassificacao(boolean exibirPopupErro) {
        return resolverContaPorClassificacao(
                jtxfCodRedCredito, jtxfPlanConCredito, jtxfNomeContaCredito, "Crédito", exibirPopupErro);
    }

    private boolean resolverContaPorReduzido(
            JTextField campoRed, JTextField campoLongo, JTextField campoNome,
            String rotulo, boolean exibirPopupErro) {

        String texto = campoRed.getText().trim();
        if (texto.isEmpty()) {
            return true;
        }

        resolvendoCampo = true;
        try {
            int codRed;
            try {
                codRed = Integer.parseInt(texto);
            } catch (NumberFormatException ex) {
                limparParConta(null, campoLongo, campoNome);
                if (exibirPopupErro) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Código Reduzido de " + rotulo + " deve ser um número inteiro (0 ou maior).",
                            "Conta Inválida",
                            JOptionPane.WARNING_MESSAGE);
                }
                return false;
            }

            if (codRed == 0) {
                preencherContaZerada(campoRed, campoLongo, campoNome);
                atualizarPreviewNaoPrimeiraFormula();
                return true;
            }
            if (codRed < 0) {
                limparParConta(null, campoLongo, campoNome);
                if (exibirPopupErro) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Código Reduzido de " + rotulo + " não pode ser negativo.",
                            "Conta Inválida",
                            JOptionPane.WARNING_MESSAGE);
                }
                return false;
            }

            PlanoContasDados conta = uLancamentos.buscarContaPorCodigoReduzido(codRed);
            return aplicarResultadoBuscaConta(
                    conta, "código reduzido " + codRed, rotulo,
                    campoRed, campoLongo, campoNome, exibirPopupErro);
        } finally {
            resolvendoCampo = false;
        }
    }

    private boolean resolverContaPorClassificacao(
            JTextField campoRed, JTextField campoLongo, JTextField campoNome,
            String rotulo, boolean exibirPopupErro) {

        String texto = campoLongo.getText().trim();
        if (texto.isEmpty()) {
            return true;
        }

        resolvendoCampo = true;
        try {
            if ("0".equals(texto) || "*".equals(texto)) {
                preencherContaZerada(campoRed, campoLongo, campoNome);
                atualizarPreviewNaoPrimeiraFormula();
                return true;
            }

            PlanoContasDados conta = uLancamentos.buscarContaPorCodigoClassificacao(texto);
            return aplicarResultadoBuscaConta(
                    conta, "classificação '" + texto + "'", rotulo,
                    campoRed, campoLongo, campoNome, exibirPopupErro);
        } finally {
            resolvendoCampo = false;
        }
    }

    private boolean aplicarResultadoBuscaConta(
            PlanoContasDados conta, String descricaoBusca, String rotulo,
            JTextField campoRed, JTextField campoLongo, JTextField campoNome,
            boolean exibirPopupErro) {

        if (conta == null) {
            atualizandoProgramaticamente = true;
            try {
                campoNome.setText("");
            } finally {
                atualizandoProgramaticamente = false;
            }
            if (exibirPopupErro) {
                JOptionPane.showMessageDialog(
                        this,
                        "Conta de " + rotulo + " (" + descricaoBusca + ") não encontrada no Plano de Contas.",
                        "Conta Não Encontrada",
                        JOptionPane.WARNING_MESSAGE);
            }
            return false;
        }

        if (!"A".equalsIgnoreCase(conta.getTIPODECONTA())) {
            atualizandoProgramaticamente = true;
            try {
                campoRed.setText(String.valueOf(conta.getCODIGOREDUZIDO()));
                campoLongo.setText(conta.getCODIGODECLASSIFICACAO());
                campoNome.setText(conta.getNOMEDACONTA() + " [NÃO ANALÍTICA: " + conta.getTIPODECONTA() + "]");
            } finally {
                atualizandoProgramaticamente = false;
            }
            if (exibirPopupErro) {
                JOptionPane.showMessageDialog(
                        this,
                        "A conta de " + rotulo + " '" + conta.getCODIGODECLASSIFICACAO() + " - "
                                + conta.getNOMEDACONTA() + "' é do tipo '" + conta.getTIPODECONTA() + "'.\n"
                                + "Somente contas Analíticas ('A') podem receber lançamentos.",
                        "Conta Não Analítica",
                        JOptionPane.ERROR_MESSAGE);
            }
            return false;
        }

        atualizandoProgramaticamente = true;
        try {
            campoRed.setText(String.valueOf(conta.getCODIGOREDUZIDO()));
            campoLongo.setText(conta.getCODIGODECLASSIFICACAO());
            campoNome.setText(conta.getNOMEDACONTA());
        } finally {
            atualizandoProgramaticamente = false;
        }
        atualizarPreviewNaoPrimeiraFormula();
        return true;
    }

    private void preencherContaZerada(JTextField campoRed, JTextField campoLongo, JTextField campoNome) {
        atualizandoProgramaticamente = true;
        try {
            campoRed.setText("0");
            campoLongo.setText("*");
            campoNome.setText("*");
        } finally {
            atualizandoProgramaticamente = false;
        }
    }

    private void limparParConta(JTextField campoRed, JTextField campoLongo, JTextField campoNome) {
        atualizandoProgramaticamente = true;
        try {
            if (campoRed != null) campoRed.setText("");
            if (campoLongo != null) campoLongo.setText("");
            if (campoNome != null) campoNome.setText("");
        } finally {
            atualizandoProgramaticamente = false;
        }
    }

    private void atualizarPreviewNaoPrimeiraFormula() {
        if (statusOperacao != STATUS_INCLUINDO) {
            return;
        }
        String debTxt = jtxfCodRedDebito.getText().trim();
        String credTxt = jtxfCodRedCredito.getText().trim();
        boolean debZero = "0".equals(debTxt);
        boolean credZero = "0".equals(credTxt);

        atualizandoProgramaticamente = true;
        try {
            if ((debZero && !credZero && !credTxt.isEmpty())
                    || (credZero && !debZero && !debTxt.isEmpty())) {
                jtxfNaoPrimeiraFormula.setText(jtxfClave.getText().trim());
            } else {
                jtxfNaoPrimeiraFormula.setText("0");
            }
        } finally {
            atualizandoProgramaticamente = false;
        }
    }

    boolean resolverHistorico(boolean exibirPopupErro) {
        String txt = jtxfCodigoDoHistorico.getText().trim();
        if (txt.isEmpty()) {
            atualizandoProgramaticamente = true;
            try {
                jtxfTextoDoHistorico.setText("");
            } finally {
                atualizandoProgramaticamente = false;
            }
            return true;
        }

        resolvendoCampo = true;
        try {
            int codHist;
            try {
                codHist = Integer.parseInt(txt);
            } catch (NumberFormatException ex) {
                atualizandoProgramaticamente = true;
                try {
                    jtxfTextoDoHistorico.setText("");
                } finally {
                    atualizandoProgramaticamente = false;
                }
                if (exibirPopupErro) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Código do Histórico deve ser um número inteiro.",
                            "Histórico Inválido",
                            JOptionPane.WARNING_MESSAGE);
                }
                return false;
            }

            if (codHist == 0) {
                atualizandoProgramaticamente = true;
                try {
                    jtxfTextoDoHistorico.setText("-");
                } finally {
                    atualizandoProgramaticamente = false;
                }
                return true;
            }

            if (codHist < 0 || uHistoricos.verificarSeCodHistExiste(codHist) != 0) {
                atualizandoProgramaticamente = true;
                try {
                    jtxfTextoDoHistorico.setText("");
                } finally {
                    atualizandoProgramaticamente = false;
                }
                if (exibirPopupErro) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Código do Histórico " + codHist + " não encontrado na tabela de Históricos.",
                            "Histórico Não Encontrado",
                            JOptionPane.WARNING_MESSAGE);
                }
                return false;
            }

            String textoHist = uHistoricos.obterTextoDoHistorico(codHist);
            atualizandoProgramaticamente = true;
            try {
                jtxfTextoDoHistorico.setText(textoHist);
            } finally {
                atualizandoProgramaticamente = false;
            }
            return true;
        } finally {
            resolvendoCampo = false;
        }
    }

    // ==================== Navegação e Pesquisa ====================

    public void inicio() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        if (m_dataLanc.estaVazio()) {
            exibirTabelaVazia();
            return;
        }
        intPosicao = 0;
        exibirRegistro(intPosicao);
    }

    public void anterior() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        if (m_dataLanc.estaVazio()) {
            exibirTabelaVazia();
            return;
        }
        intPosicao = Math.max(0, intPosicao - 1);
        exibirRegistro(intPosicao);
    }

    public void seguinte() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        if (m_dataLanc.estaVazio()) {
            exibirTabelaVazia();
            return;
        }
        intPosicao = Math.min(m_dataLanc.getRowCount() - 1, intPosicao + 1);
        exibirRegistro(intPosicao);
    }

    public void fim() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        if (m_dataLanc.estaVazio()) {
            exibirTabelaVazia();
            return;
        }
        intPosicao = m_dataLanc.getRowCount() - 1;
        exibirRegistro(intPosicao);
    }

    public void Achar() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        if (m_dataLanc.estaVazio()) {
            exibirTabelaVazia();
            return;
        }
        String busca = jtxfProcurar.getText().trim();
        if (busca.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Informe a Clave a procurar.",
                    "Pesquisa por Clave",
                    JOptionPane.WARNING_MESSAGE);
            jtxfProcurar.requestFocus();
            return;
        }

        long claveAlvo;
        try {
            claveAlvo = Long.parseLong(busca);
            if (claveAlvo <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "A Clave deve ser um número inteiro maior que zero.",
                    "Pesquisa por Clave",
                    JOptionPane.ERROR_MESSAGE);
            jtxfProcurar.requestFocus();
            return;
        }

        int idx = m_dataLanc.acharPorClave(claveAlvo);
        if (idx < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Clave " + claveAlvo + " não encontrada.",
                    "Pesquisa por Clave",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        intPosicao = idx;
        exibirRegistro(intPosicao);
    }

    // ==================== Operações CRUD e Chaveamento Múltiplo ====================

    public void incluirLancamento() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        salvarSnapshotCampos();
        limparCampos();

        long proximaClave = uLancamentos.calcularProximaClave();
        atualizandoProgramaticamente = true;
        try {
            jtxfClave.setText(String.valueOf(proximaClave));
            jtxfNaoPrimeiraFormula.setText("0");
        } finally {
            atualizandoProgramaticamente = false;
        }

        aplicarEstado(STATUS_INCLUINDO);
        jtxfDataDoLancamento.requestFocus();
    }

    public void alterarLancamento() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        if (m_dataLanc.estaVazio()) {
            exibirTabelaVazia();
            return;
        }
        salvarSnapshotCampos();
        aplicarEstado(STATUS_ALTERANDO);
        if (parseLongSeguro(jtxfNaoPrimeiraFormula.getText()) > 0L) {
            jtxfCodRedDebito.requestFocus();
        } else {
            jtxfDataDoLancamento.requestFocus();
        }
    }

    public void cancelarLancamento() {
        if (statusOperacao == STATUS_INATIVO) {
            aplicarEstado(STATUS_INATIVO);
            return;
        }
        restaurarSnapshotCampos();
        aplicarEstado(STATUS_INATIVO);
    }

    /**
     * Monta e valida o LancamentosDados a partir dos campos atuais da tela.
     * Usado por gravarLancamento() e exposto package-private para testes.
     */
    LancamentosDados montarEValidarDaTela(List<String> errosSaida) {
        // 1. Garante resolução bidirecional das contas (Débito e Crédito)
        resolverContaBidirecionalNoEnvio(true, errosSaida);
        resolverContaBidirecionalNoEnvio(false, errosSaida);

        // 2. Garante resolução do histórico
        String histTxt = jtxfCodigoDoHistorico.getText().trim();
        int codHist = 0;
        if (histTxt.isEmpty()) {
            errosSaida.add("Código do Histórico é obrigatório (informe um código cadastrado ou 0).");
        } else {
            try {
                codHist = Integer.parseInt(histTxt);
                resolverHistorico(false);
            } catch (NumberFormatException ex) {
                errosSaida.add("Código do Histórico deve ser um número inteiro.");
            }
        }

        // 3. Clave
        long clave = parseLongSeguro(jtxfClave.getText());

        // 4. Data (ddmmaa, ddmmaaaa, aaaammdd, dd/MM/aaaa -> AAAAMMDD)
        String dataInput = jtxfDataDoLancamento.getText().trim();
        String dataAAAAMMDD = ValidadorData.paraAAAAMMDD(dataInput);
        if (dataAAAAMMDD != null) {
            atualizandoProgramaticamente = true;
            try {
                jtxfDataDoLancamento.setText(ValidadorData.formatarParaExibicao(dataAAAAMMDD));
            } finally {
                atualizandoProgramaticamente = false;
            }
        }

        // Etapa 13: Bloqueio defensivo contra alteração de data individual de partida pertencente a Lançamento Múltiplo
        if (statusOperacao == STATUS_ALTERANDO) {
            LancamentosDados atualRegistro = m_dataLanc.getDadosAt(intPosicao);
            if (atualRegistro != null && atualRegistro.isLancamentoMultiplo()) {
                String dataOriginal = atualRegistro.getDatalancam();
                if (dataAAAAMMDD == null || !dataAAAAMMDD.equals(dataOriginal)) {
                    errosSaida.add("Não é permitido alterar a data individualmente de uma partida pertencente a um "
                            + "Lançamento Múltiplo (CNPF " + atualRegistro.getNaoprimeiraformula() + "). "
                            + "Utilize o botão 'Alterar Data' do agrupamento Partidas Múltiplas.");
                }
            }
        }

        // 5. Contas
        int debRed = parseIntSeguro(jtxfCodRedDebito.getText(), -1);
        int credRed = parseIntSeguro(jtxfCodRedCredito.getText(), -1);
        String debLongo = debRed == 0 ? "*" : jtxfPlanConDebito.getText().trim();
        String credLongo = credRed == 0 ? "*" : jtxfPlanConCredito.getText().trim();
        String nomeDeb = debRed == 0 ? "*" : jtxfNomeContaDebito.getText().trim();
        String nomeCred = credRed == 0 ? "*" : jtxfNomeContaCredito.getText().trim();

        // 6. Valor
        BigDecimal valorConvertido = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        String valorDigitado = jtxfValor.getText().trim();
        String valorPartidaTexto = valorDigitado;
        try {
            valorConvertido = ULancamentos.parseValorPartida(valorDigitado);
            valorPartidaTexto = ULancamentos.formatarValorPartida(valorConvertido);
        } catch (IllegalArgumentException ignored) {
            // ULancamentos.validarLancamento() reportará a mensagem detalhada
        }

        BigDecimal valorDebito = (debRed > 0) ? valorConvertido : BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        BigDecimal valorCredito = (credRed > 0) ? valorConvertido : BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

        // 7. Regra naoprimeiraformula (0 para simples, clave inicial para múltiplo na inclusão)
        long npfAtual = parseLongSeguro(jtxfNaoPrimeiraFormula.getText());
        boolean gatilhoMultiplo = (debRed == 0 && credRed > 0) || (credRed == 0 && debRed > 0);
        long naoPrimeiraFormula;
        if (statusOperacao == STATUS_INCLUINDO) {
            naoPrimeiraFormula = gatilhoMultiplo ? clave : 0L;
        } else {
            naoPrimeiraFormula = (gatilhoMultiplo && npfAtual == 0L) ? clave : npfAtual;
        }

        String textoHist = (codHist == 0) ? "-" : jtxfTextoDoHistorico.getText().trim();
        String complemento = jtxfTextoDoComplemento.getText().trim();

        LancamentosDados dados = new LancamentosDados(
                clave,
                dataAAAAMMDD != null ? dataAAAAMMDD : dataInput,
                debRed,
                debLongo,
                credRed,
                credLongo,
                valorDebito,
                valorCredito,
                codHist,
                complemento,
                naoPrimeiraFormula,
                nomeDeb,
                nomeCred,
                textoHist,
                valorPartidaTexto
        );

        // Recarrega período contábil vigente do H2 antes de validar
        carregarPeriodoContabil(strInicioDoPeriodoContabil, strFimDoPeriodoContabil);
        List<String> errosNegocio = uLancamentos.validarLancamento(
                dados, statusOperacao == STATUS_INCLUINDO,
                strInicioDoPeriodoContabil, strFimDoPeriodoContabil);
        errosSaida.addAll(errosNegocio);

        return dados;
    }

    private void resolverContaBidirecionalNoEnvio(boolean isDebito, List<String> erros) {
        JTextField campoRed   = isDebito ? jtxfCodRedDebito   : jtxfCodRedCredito;
        JTextField campoLongo = isDebito ? jtxfPlanConDebito  : jtxfPlanConCredito;
        JTextField campoNome  = isDebito ? jtxfNomeContaDebito : jtxfNomeContaCredito;
        boolean porClassif    = isDebito ? debitoEditadoPorClassificacao : creditoEditadoPorClassificacao;
        String rotulo         = isDebito ? "Débito" : "Crédito";

        String txtRed = campoRed.getText().trim();
        String txtLongo = campoLongo.getText().trim();

        if (txtRed.isEmpty() && txtLongo.isEmpty()) {
            erros.add("Conta de " + rotulo + ": informe o código reduzido ou a classificação (ou 0 para Lançamento Múltiplo).");
            return;
        }

        if ((porClassif && !txtLongo.isEmpty()) || (txtRed.isEmpty() && !txtLongo.isEmpty())) {
            boolean ok = resolverContaPorClassificacao(campoRed, campoLongo, campoNome, rotulo, false);
            if (!ok && campoRed.getText().trim().isEmpty()) {
                erros.add("Conta de " + rotulo + " com classificação '" + txtLongo + "' não encontrada no Plano de Contas.");
            }
        } else {
            resolverContaPorReduzido(campoRed, campoLongo, campoNome, rotulo, false);
        }
    }

    public void gravarLancamento() {
        if (statusOperacao == STATUS_INATIVO) {
            exibirPopupNenhumaOperacao();
            return;
        }

        List<String> erros = new java.util.ArrayList<>();
        LancamentosDados dados = montarEValidarDaTela(erros);

        if (!erros.isEmpty()) {
            StringBuilder msg = new StringBuilder("Corrija os seguintes pontos antes de gravar:\n\n");
            for (String erro : erros) {
                msg.append("• ").append(erro).append("\n");
            }
            JOptionPane.showMessageDialog(
                    this, msg.toString(), "Validação do Lançamento", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Atualiza campo naoprimeiraformula na tela
        atualizandoProgramaticamente = true;
        try {
            jtxfNaoPrimeiraFormula.setText(String.valueOf(dados.getNaoprimeiraformula()));
            jtxfValor.setText(dados.getValorpartida());
        } finally {
            atualizandoProgramaticamente = false;
        }

        // Chaveamento automático para Lançamento Múltiplo (uma conta > 0 e a outra = 0, ou NPF > 0)
        if (dados.isLancamentoMultiplo()) {
            abrirModuloLancamentoMultiplo(dados, statusOperacao);
            carregarLancamentos(dados.getClave());
            return;
        }

        // Lançamento Simples (1ª fórmula: naoprimeiraformula = 0)
        int resultado = (statusOperacao == STATUS_INCLUINDO)
                ? uLancamentos.incluirLancamento(dados)
                : uLancamentos.alterarLancamento(dados);

        if (resultado != 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível gravar o lançamento no banco H2.\n" + uLancamentos.textoDeErro(resultado),
                    "Erro ao Gravar",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        carregarLancamentos(dados.getClave());
    }

    /**
     * Chaveia automaticamente para a tela de Lançamentos Múltiplos (LancamentosMultiplosGui / Lancamaux),
     * repassando todos os dados já digitados pelo usuário.
     */
    private void abrirModuloLancamentoMultiplo(LancamentosDados dados, int operacao) {
        new LancamentosMultiplosGui(
                LancamentosGui.this,
                "Lançamentos Múltiplos",
                operacao, // 1 = incluir, 2 = alterar
                dados,
                strInicioDoPeriodoContabil,
                strFimDoPeriodoContabil
        );
    }

    public void excluirLancamento() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        if (m_dataLanc.estaVazio()) {
            exibirTabelaVazia();
            return;
        }

        LancamentosDados atual = m_dataLanc.getDadosAt(intPosicao);
        if (atual == null) {
            return;
        }

        // Etapa 13: Bloqueio obrigatório contra exclusão individual de partida de Lançamento Múltiplo
        if (atual.isLancamentoMultiplo()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Esta partida (Clave " + atual.getClave() + ") pertence ao Lançamento Múltiplo CNPF "
                            + atual.getNaoprimeiraformula() + ".\n\n"
                            + "Não é permitido excluir individualmente uma partida de Lançamento Múltiplo.\n"
                            + "Utilize o botão 'Excluir' do agrupamento 'Partidas Múltiplas' (canto superior direito)\n"
                            + "para excluir todas as partidas do lote com backup automático em Lancamaux.",
                    "Exclusão Individual Bloqueada",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja mesmo excluir o lançamento Clave " + atual.getClave()
                        + " (" + atual.getDataLancamFormatada() + " — Valor: " + atual.getValorpartida() + ")?",
                "Confirmar Exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        int resultado = uLancamentos.excluirLancamento(atual.getClave());
        if (resultado != 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao excluir lançamento:\n" + uLancamentos.textoDeErro(resultado),
                    "Erro ao Excluir",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int novaPosicao = Math.max(0, intPosicao - 1);
        carregarLancamentos(-1L);
        if (m_dataLanc.getRowCount() > 0) {
            intPosicao = Math.min(novaPosicao, m_dataLanc.getRowCount() - 1);
            exibirRegistro(intPosicao);
        }
    }

    public void voltar() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        dispose();
    }

    // ==================== Foco, Consultas e Telas Auxiliares ====================

    public void focalizarDataDoLancamento() {
        if (statusOperacao != STATUS_INATIVO) {
            jtxfDataDoLancamento.requestFocus();
        }
    }

    public void focalizarConsultarPelaClave() {
        if (statusOperacao == STATUS_INATIVO) {
            jtxfProcurar.requestFocus();
        }
    }

    public void consultarContas() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        try (Connection dialogConn = SelectApp.connect()) {
            new ConsultarContasGui(LancamentosGui.this, "Consultar Contas", "Versao JDialog", dialogConn);
        } catch (SQLException ex) {
            exibirErroConexao(ex);
        }
    }

    public void abrirConsultaPlanoDeContas() {
        new MostrarPlanoDeContasGui(LancamentosGui.this, "Mostrar Plano de Contas", "Versao JDialog");
    }

    public void abrirConsultaHistoricos() {
        new MostrarHistoricosGui(LancamentosGui.this, "Mostrar Históricos", "Versao JDialog");
    }

    private void abrirExcluirPartidaMultipla() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        long npf = parseLongSeguro(jtxfNaoPrimeiraFormula.getText());
        if (npf < 1L) {
            JOptionPane.showMessageDialog(
                    this,
                    "Apenas Lançamento Múltiplo (Não Primeira Fórmula > 0) pode ser excluído por esta opção.",
                    "Lançamento Múltiplo",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        try (Connection dialogConn = SelectApp.connect()) {
            new ExcluirLancamentoMultiploGui(
                    LancamentosGui.this, "Excluir Lançamento Múltiplo", "Versao JDialog", dialogConn, npf);
        } catch (SQLException ex) {
            exibirErroConexao(ex);
        }
        refrescarTela();
    }

    private void abrirAlterarDataPartidaMultipla() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        long npf = parseLongSeguro(jtxfNaoPrimeiraFormula.getText());
        if (npf < 1L) {
            JOptionPane.showMessageDialog(
                    this,
                    "Apenas Lançamento Múltiplo (Não Primeira Fórmula > 0) pode ter a data alterada em lote.",
                    "Lançamento Múltiplo",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        try (Connection dialogConn = SelectApp.connect()) {
            new MudarDataLancamentoMultiploGui(
                    LancamentosGui.this,
                    "Mudar Data de Lançamento Múltiplo",
                    "Versao JDialog",
                    dialogConn,
                    jtxfDataDoLancamento.getText().trim(),
                    npf,
                    strInicioDoPeriodoContabil,
                    strFimDoPeriodoContabil
            );
        } catch (SQLException ex) {
            exibirErroConexao(ex);
        }
        refrescarTela();
    }

    private void abrirMoldePartidaMultipla() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        long npf = parseLongSeguro(jtxfNaoPrimeiraFormula.getText());
        if (npf < 1L) {
            JOptionPane.showMessageDialog(
                    this,
                    "Apenas Lançamento Múltiplo (Não Primeira Fórmula > 0) pode servir de Molde.",
                    "Lançamento Múltiplo",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Recarrega período vigente em parametrosvariaveis antes de solicitar a nova data
        carregarPeriodoContabil(strInicioDoPeriodoContabil, strFimDoPeriodoContabil);
        String novaDataAAAAMMDD = solicitarNovaDataParaMolde(npf);
        if (novaDataAAAAMMDD == null) {
            return;
        }

        MoldeLancamentoMultiploGui dlg = new MoldeLancamentoMultiploGui(
                LancamentosGui.this,
                "Novo Lançamento Múltiplo a partir de Molde",
                npf,
                novaDataAAAAMMDD
        );
        long novoCnpf = dlg.getNovoCnpfGravado();
        if (novoCnpf > 0L) {
            carregarLancamentos(novoCnpf);
        } else {
            refrescarTela();
        }
    }

    /**
     * Solicita obrigatoriamente ao usuário a Nova Data (aaaammdd ou ddmmaa) antes de abrir
     * a tela do Molde. Retorna a data normalizada em aaaammdd (20000101..20991231) dentro do
     * período contábil de parametrosvariaveis, ou null se o usuário cancelar ou informar data
     * inválida/fora do período.
     */
    private String solicitarNovaDataParaMolde(long npf) {
        JTextField campoNovaData = new JTextField(8);
        URelatorioHtml.configurarCampoTexto(campoNovaData, 8, new Font(Font.MONOSPACED, Font.PLAIN, 14));
        campoNovaData.setEditable(true);
        campoNovaData.setEnabled(true);
        campoNovaData.setBackground(Color.WHITE);
        campoNovaData.setToolTipText("Informe aaaammdd (8 dígitos) ou ddmmaa (6 dígitos)");

        ((javax.swing.text.AbstractDocument) campoNovaData.getDocument()).setDocumentFilter(
                new javax.swing.text.DocumentFilter() {
                    @Override
                    public void insertString(FilterBypass fb, int offset, String text,
                            javax.swing.text.AttributeSet attr) throws javax.swing.text.BadLocationException {
                        if (text == null) {
                            return;
                        }
                        String digitos = text.replaceAll("[^0-9]", "");
                        int disp = 8 - fb.getDocument().getLength();
                        if (disp <= 0 || digitos.isEmpty()) {
                            return;
                        }
                        if (digitos.length() > disp) {
                            digitos = digitos.substring(0, disp);
                        }
                        super.insertString(fb, offset, digitos, attr);
                    }

                    @Override
                    public void replace(FilterBypass fb, int offset, int length, String text,
                            javax.swing.text.AttributeSet attrs) throws javax.swing.text.BadLocationException {
                        if (text == null) {
                            super.replace(fb, offset, length, null, attrs);
                            return;
                        }
                        String digitos = text.replaceAll("[^0-9]", "");
                        int disp = 8 - (fb.getDocument().getLength() - length);
                        if (disp <= 0) {
                            if (length > 0 && digitos.isEmpty()) {
                                super.replace(fb, offset, length, "", attrs);
                            }
                            return;
                        }
                        if (digitos.length() > disp) {
                            digitos = digitos.substring(0, disp);
                        }
                        super.replace(fb, offset, length, digitos, attrs);
                    }
                });

        campoNovaData.addAncestorListener(new javax.swing.event.AncestorListener() {
            @Override
            public void ancestorAdded(javax.swing.event.AncestorEvent event) {
                SwingUtilities.invokeLater(campoNovaData::requestFocusInWindow);
            }

            @Override
            public void ancestorRemoved(javax.swing.event.AncestorEvent event) { }

            @Override
            public void ancestorMoved(javax.swing.event.AncestorEvent event) { }
        });

        String dataMolde = jtxfDataDoLancamento.getText().trim();
        JPanel painel = new JPanel(new java.awt.GridBagLayout());
        java.awt.GridBagConstraints g = new java.awt.GridBagConstraints();
        g.anchor = java.awt.GridBagConstraints.WEST;
        g.insets = new Insets(4, 4, 4, 6);

        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        painel.add(new JLabel("Molde selecionado: CNPF " + npf + " (Data original: " + dataMolde + ")"), g);

        g.gridy = 1;
        painel.add(new JLabel("Exercício vigente: " + strInicioDoPeriodoContabil + " ("
                + ValidadorData.formatarParaExibicao(strInicioDoPeriodoContabil) + ") a "
                + strFimDoPeriodoContabil + " ("
                + ValidadorData.formatarParaExibicao(strFimDoPeriodoContabil) + ")"), g);

        g.gridy = 2; g.gridwidth = 1;
        painel.add(new JLabel("Nova Data (aaaammdd ou ddmmaa) *:"), g);
        g.gridx = 1;
        painel.add(campoNovaData, g);

        int opcao = JOptionPane.showConfirmDialog(
                this,
                painel,
                "Molde — Informar Nova Data do Lançamento Múltiplo",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        if (opcao != JOptionPane.OK_OPTION) {
            return null;
        }

        String digitado = campoNovaData.getText().trim();
        String novaData = MudarDataLancamentoMultiploGui.normalizarData2000a2099(digitado);
        if (novaData == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Nova Data inválida ('" + digitado + "').\n"
                    + "Informe uma data válida no formato aaaammdd (8 dígitos) ou ddmmaa (6 dígitos),\n"
                    + "entre 20000101 e 20991231.",
                    "Data Inválida — Molde Cancelado",
                    JOptionPane.ERROR_MESSAGE
            );
            return null;
        }

        if (!strInicioDoPeriodoContabil.isEmpty() && !strFimDoPeriodoContabil.isEmpty()
                && !ValidadorData.isDataDentroDoPeriodo(
                        novaData, strInicioDoPeriodoContabil, strFimDoPeriodoContabil)) {
            JOptionPane.showMessageDialog(
                    this,
                    "A Nova Data " + novaData + " (" + ValidadorData.formatarParaExibicao(novaData)
                    + ") está fora do período contábil vigente ("
                    + strInicioDoPeriodoContabil + " a " + strFimDoPeriodoContabil + ").\n"
                    + "A abertura do Molde foi cancelada.",
                    "Data Fora do Período — Molde Cancelado",
                    JOptionPane.ERROR_MESSAGE
            );
            return null;
        }

        return novaData;
    }

    // ==================== Popups de Validação de Estado ====================

    private boolean bloquearSeOperacaoEmCurso() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return true;
        }
        return false;
    }

    private void exibirPopupOperacaoEmCurso() {
        JOptionPane.showMessageDialog(
                this,
                "Há uma operação em curso (" + jlblStatus.getText() + ").\n"
                        + "Grave (F8) ou Cancele (F7) antes de executar outra ação.",
                "Operação em Curso",
                JOptionPane.WARNING_MESSAGE);
    }

    private void exibirPopupNenhumaOperacao() {
        JOptionPane.showMessageDialog(
                this,
                "Nenhuma operação está em curso.\nAcione Incluir (F5) ou Alterar (F6) antes de gravar.",
                "Nenhuma Operação Ativa",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void exibirTabelaVazia() {
        JOptionPane.showMessageDialog(
                this,
                "A tabela de Lançamentos está vazia.",
                "Lançamentos",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void exibirErroConexao(SQLException ex) {
        JOptionPane.showMessageDialog(
                this,
                "Erro ao conectar ao banco H2:\n" + ex.getMessage(),
                "Erro de Conexão",
                JOptionPane.ERROR_MESSAGE);
    }

    private static long parseLongSeguro(String s) {
        try {
            String t = s == null ? "" : s.trim();
            return t.isEmpty() ? 0L : Long.parseLong(t);
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    private static int parseIntSeguro(String s, int padrao) {
        try {
            String t = s == null ? "" : s.trim();
            return t.isEmpty() ? padrao : Integer.parseInt(t);
        } catch (NumberFormatException e) {
            return padrao;
        }
    }

    // ==================== Actions (Públicas preservadas para compatibilidade com Etapa 7) ====================

    public class MostrarTabelaDeLancamentos extends AbstractAction {
        public MostrarTabelaDeLancamentos() {
            putValue(NAME, "Mostrar Tabela de Lançamentos");
            putValue(MNEMONIC_KEY, KeyEvent.VK_T);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            if (bloquearSeOperacaoEmCurso()) {
                return;
            }
            try (Connection dialogConn = SelectApp.connect()) {
                new ConsultarLancamentosGui(
                        LancamentosGui.this, "Consultar Lançamentos", "Versao JDialog", dialogConn);
            } catch (SQLException ex) {
                exibirErroConexao(ex);
            }
        }
    }

    public class Voltar2 extends AbstractAction {
        public Voltar2() {
            putValue(NAME, "Voltar");
            putValue(MNEMONIC_KEY, KeyEvent.VK_V);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            voltar();
        }
    }

    public class Balancete extends AbstractAction {
        public Balancete() {
            putValue(NAME, "Balancete");
            putValue(MNEMONIC_KEY, KeyEvent.VK_B);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            if (bloquearSeOperacaoEmCurso()) {
                return;
            }
            try (Connection dialogConn = SelectApp.connect()) {
                new RelatorioBalanceteGui(
                        LancamentosGui.this, "Relatório Balancete", "Versao JDialog", dialogConn);
            } catch (SQLException ex) {
                exibirErroConexao(ex);
            }
        }
    }

    public class NovoPeriodo extends AbstractAction {
        public NovoPeriodo() {
            putValue(NAME, "Novo Período");
            putValue(MNEMONIC_KEY, KeyEvent.VK_N);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            if (bloquearSeOperacaoEmCurso()) {
                return;
            }
            try (Connection dialogConn = SelectApp.connect()) {
                new GerarDadosBasicosGui(
                        LancamentosGui.this, "Gerar Dados Básicos", "Versao JDialog",
                        dialogConn, strInicioDoPeriodoContabil, strFimDoPeriodoContabil);
            } catch (SQLException ex) {
                exibirErroConexao(ex);
            }
        }
    }

    public class Razao extends AbstractAction {
        public Razao() {
            putValue(NAME, "Razão");
            putValue(MNEMONIC_KEY, KeyEvent.VK_R);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            if (bloquearSeOperacaoEmCurso()) {
                return;
            }
            try (Connection dialogConn = SelectApp.connect()) {
                new RelatorioRazaoGui(
                        LancamentosGui.this, "Relatório Razão", "Versao JDialog", dialogConn);
            } catch (SQLException ex) {
                exibirErroConexao(ex);
            }
        }
    }

    private class PlanoDeContasAction extends AbstractAction {
        PlanoDeContasAction() {
            putValue(NAME, "Plano de Contas");
            putValue(MNEMONIC_KEY, KeyEvent.VK_C);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            abrirConsultaPlanoDeContas();
        }
    }

    private class HistoricosAction extends AbstractAction {
        HistoricosAction() {
            putValue(NAME, "Históricos");
            putValue(MNEMONIC_KEY, KeyEvent.VK_H);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            abrirConsultaHistoricos();
        }
    }

    private class MoldeAction extends AbstractAction {
        MoldeAction() {
            putValue(NAME, "Molde");
            putValue(MNEMONIC_KEY, KeyEvent.VK_M);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            abrirMoldePartidaMultipla();
        }
    }

    private class AlterarDataAction extends AbstractAction {
        AlterarDataAction() {
            putValue(NAME, "Alterar Data");
            putValue(MNEMONIC_KEY, KeyEvent.VK_A);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            abrirAlterarDataPartidaMultipla();
        }
    }

    private class ExcluirPartidaMultiplaAction extends AbstractAction {
        ExcluirPartidaMultiplaAction() {
            putValue(NAME, "Excluir");
            putValue(MNEMONIC_KEY, KeyEvent.VK_X);
        }

        @Override
        public void actionPerformed(ActionEvent ae) {
            abrirExcluirPartidaMultipla();
        }
    }

    // ==================== Política de Foco ====================

    public class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy {

        private final List<Component> ordemCampos = List.of(
                jtxfDataDoLancamento,
                jtxfCodRedDebito,
                jtxfPlanConDebito,
                jtxfCodRedCredito,
                jtxfPlanConCredito,
                jtxfValor,
                jtxfCodigoDoHistorico,
                jtxfTextoDoComplemento
        );

        @Override
        public Component getComponentAfter(Container focusCycleRoot, Component aComponent) {
            int idx = ordemCampos.indexOf(aComponent);
            if (idx >= 0) {
                return ordemCampos.get((idx + 1) % ordemCampos.size());
            }
            return jtxfDataDoLancamento;
        }

        @Override
        public Component getComponentBefore(Container focusCycleRoot, Component aComponent) {
            int idx = ordemCampos.indexOf(aComponent);
            if (idx >= 0) {
                return ordemCampos.get((idx - 1 + ordemCampos.size()) % ordemCampos.size());
            }
            return jtxfTextoDoComplemento;
        }

        @Override
        public Component getDefaultComponent(Container focusCycleRoot) {
            return jtxfDataDoLancamento;
        }

        @Override
        public Component getLastComponent(Container focusCycleRoot) {
            return jtxfTextoDoComplemento;
        }

        @Override
        public Component getFirstComponent(Container focusCycleRoot) {
            return jtxfDataDoLancamento;
        }
    }

    // ==================== Execução Isolada ====================

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Teste Lançamentos");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            UParamVar pv = new UParamVar();
            new LancamentosGui(
                    frame,
                    "Lançamentos",
                    "Versao JDialog",
                    pv.obterDataInicial(),
                    pv.obterDataFinal());
            frame.dispose();
        });
    }
}
