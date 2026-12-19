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
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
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
 * Módulo EditarLancamAux — Inspeção e edição de registros temporários da tabela Lancamaux
 * no banco H2 (Calamus), ex.: registros oriundos da importação de lançamentos.
 *
 * Interface 100% em código Java Swing puro (sem .form e sem tabela/grade inferior), Java 17 LTS.
 * Totalmente separado do fluxo de Lançamentos Múltiplos (LancamentosMultiplosGui).
 *
 * Máquina de Estados padrão:
 *   0 = INATIVO   (navegação/consulta - fundo ciano)
 *   1 = INCLUINDO (novo registro      - fundo verde)
 *   2 = ALTERANDO (edição existente   - fundo amarelo)
 */
public class EditarLancamAuxGui extends JDialog {

    public static final int STATUS_INATIVO   = 0;
    public static final int STATUS_INCLUINDO = 1;
    public static final int STATUS_ALTERANDO = 2;

    private static final Color COR_INATIVO      = Color.CYAN;
    private static final Color COR_INCLUINDO    = Color.GREEN;
    private static final Color COR_ALTERANDO    = Color.YELLOW;
    private static final Color COR_EDITAVEL     = Color.WHITE;
    private static final Color COR_SOMENTE_LEIT = Color.ORANGE;
    private static final Color COR_NAVEGACAO    = new Color(105, 144, 146);
    private static final Color COR_EXCLUIDO_BG  = new Color(255, 210, 210);
    private static final Color COR_EXCLUIDO_FG  = new Color(175, 0, 0);
    private static final Color COR_DIF_ZERO_BG  = new Color(144, 238, 144);
    private static final Color COR_DIF_ERRO_BG  = new Color(200, 0, 0);

    private static final Font FONTE_NORMAL  = new Font("Dialog", Font.PLAIN, 12);
    private static final Font FONTE_NEGRITO = new Font("Dialog", Font.BOLD, 12);

    private final UEditarLancamAux controle = new UEditarLancamAux();
    private final UParamVar uParamVar = new UParamVar();

    private List<LancamentosDados> registros = new ArrayList<>();
    int statusOperacao = STATUS_INATIVO;
    int intPosicao = 0;
    private int posicaoAnterior = 0;
    private String[] snapshotCampos = new String[13];

    private boolean atualizandoProgramaticamente = false;
    private boolean resolvendoCampo = false;
    private boolean debitoEditadoPorClassificacao = false;
    private boolean creditoEditadoPorClassificacao = false;

    private String strPeriodoInicio = "";
    private String strPeriodoFim = "";

    // Painéis
    private final JPanel jpnlOperacoes = new JPanel();
    private final JPanel jpnlNavegar   = new JPanel();
    private final JPanel jpnlStatus    = new JPanel();
    private final JPanel jpnlTotais    = new JPanel();
    private final JPanel jpnlProcurar  = new JPanel();
    private final JPanel jpnlConsultas = new JPanel();

    // Rótulos
    private final JLabel jlblStatus   = new JLabel("INATIVO");
    private final JLabel jlblPosicao  = new JLabel("");
    private final JLabel jlblInfoLote = new JLabel("");

    // Botões de Operação
    final JButton jbtnIncluir  = new JButton("Incluir F5");
    final JButton jbtnAlterar  = new JButton("Alterar F6");
    final JButton jbtnCancelar = new JButton("Cancelar F7");
    final JButton jbtnExcluir  = new JButton("Excluir F9");
    final JButton jbtnGravar   = new JButton("Gravar F8");

    // Navegação
    final JButton jbtnInicio   = new JButton("«");
    final JButton jbtnAnterior = new JButton("<");
    final JButton jbtnSeguinte = new JButton(">");
    final JButton jbtnFim      = new JButton("»");

    // Pesquisa, Consultas e Voltar
    final JButton jbtnAchar         = new JButton("Achar F3");
    final JButton jbtnLancamentos   = new JButton("Lançamentos");
    final JButton jbtnPlanoDeContas = new JButton("Plano de Contas");
    final JButton jbtnHistoricos    = new JButton("Históricos");
    final JButton jbtnVoltar        = new JButton("Voltar F4");

    // Campos de dados do registro em Lancamaux
    final JTextField jtxfDataDoLancamento   = new JTextField();
    final JTextField jtxfClave              = new JTextField();
    final JTextField jtxfCodRedDebito       = new JTextField();
    final JTextField jtxfCodContabilDebito  = new JTextField();
    final JTextField jtxfNomeContaDebito    = new JTextField();
    final JTextField jtxfCodRedCredito      = new JTextField();
    final JTextField jtxfCodContabilCredito = new JTextField();
    final JTextField jtxfNomeContaCredito   = new JTextField();
    final JTextField jtxfValorPartida       = new JTextField();
    final JTextField jtxfCodigoHistorico    = new JTextField();
    final JTextField jtxfTextoHistorico     = new JTextField();
    final JTextField jtxfComplemento        = new JTextField();
    final JTextField jtxfCNPF               = new JTextField();

    // Totalizadores em tela (BigDecimal)
    final JTextField jtxfSomaDebitos  = new JTextField();
    final JTextField jtxfSomaCreditos = new JTextField();
    final JTextField jtxfDiferenca    = new JTextField();

    // Pesquisa por Clave
    final JTextField jtxfProcurarClave = new JTextField();

    // ==================== Construtores ====================

    public EditarLancamAuxGui(Frame owner, String title, String message) {
        this(owner, title, true);
    }

    public EditarLancamAuxGui(Frame owner, String title, String message, Connection con) {
        this(owner, title, true);
    }

    public EditarLancamAuxGui(JDialog owner, String title, String message) {
        super(owner, title, true);
        inicializar(true);
    }

    public EditarLancamAuxGui(JDialog owner, String title, String message, Connection con) {
        super(owner, title, true);
        inicializar(true);
    }

    EditarLancamAuxGui(Frame owner, String title, boolean exibirAutomaticamente) {
        super(owner, title, true);
        inicializar(exibirAutomaticamente);
    }

    private void inicializar(boolean exibirAutomaticamente) {
        carregarPeriodoContabil();
        montarInterface();
        configurarNavegacaoFoco();
        configurarAtalhosTeclado();
        carregarRegistros(-1L);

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

    private void carregarPeriodoContabil() {
        strPeriodoInicio = uParamVar.obterDataInicial();
        strPeriodoFim = uParamVar.obterDataFinal();
    }

    // ==================== Interface Swing Pura (Sem .form e Sem Tabela Inferior) ====================

    private void montarInterface() {
        setTitle("Calamus 2 - Editar Tabela Auxiliar (EditarLancamAux) — Java 17 + H2");
        setSize(new Dimension(780, 470));
        setResizable(false);
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((screen.width - getWidth()) / 2, (screen.height - getHeight()) / 2);

        JPanel contentPane = new JPanel(null);
        setContentPane(contentPane);

        Border bordaEtched = BorderFactory.createEtchedBorder(Color.WHITE, new Color(148, 145, 140));
        Border bordaLinha  = BorderFactory.createLineBorder(Color.DARK_GRAY, 1);
        Border bordaRaised = new EtchedBorder(EtchedBorder.RAISED, Color.WHITE, new Color(148, 145, 140));
        Font fonteDica     = new Font("Dialog", Font.ITALIC, 11);

        // ===== Topo Esquerdo: Barra de Operações =====
        jpnlOperacoes.setBackground(Color.GRAY);
        jpnlOperacoes.setBorder(bordaLinha);
        jpnlOperacoes.setBounds(new Rectangle(16, 12, 502, 40));
        jpnlOperacoes.setLayout(null);

        configurarBotao(jbtnIncluir,  "Incluir F5",   8, 7,  90, 26, FONTE_NORMAL);
        configurarBotao(jbtnAlterar,  "Alterar F6", 104, 7,  90, 26, FONTE_NORMAL);
        configurarBotao(jbtnCancelar, "Cancelar F7",200, 7, 100, 26, FONTE_NORMAL);
        configurarBotao(jbtnExcluir,  "Excluir F9", 306, 7,  92, 26, FONTE_NORMAL);
        configurarBotao(jbtnGravar,   "Gravar F8",  404, 7,  90, 26, FONTE_NORMAL);

        jpnlOperacoes.add(jbtnIncluir);
        jpnlOperacoes.add(jbtnAlterar);
        jpnlOperacoes.add(jbtnCancelar);
        jpnlOperacoes.add(jbtnExcluir);
        jpnlOperacoes.add(jbtnGravar);
        contentPane.add(jpnlOperacoes);

        // ===== Topo Direito: Navegação [«] [<] [>] [»] =====
        jpnlNavegar.setBackground(COR_NAVEGACAO);
        jpnlNavegar.setBorder(bordaEtched);
        jpnlNavegar.setBounds(new Rectangle(528, 12, 224, 40));
        jpnlNavegar.setLayout(null);

        configurarBotao(jbtnInicio,   "«",  10, 7, 46, 26, FONTE_NEGRITO);
        configurarBotao(jbtnAnterior, "<",  62, 7, 46, 26, FONTE_NEGRITO);
        configurarBotao(jbtnSeguinte, ">", 114, 7, 46, 26, FONTE_NEGRITO);
        configurarBotao(jbtnFim,      "»", 166, 7, 46, 26, FONTE_NEGRITO);

        jpnlNavegar.add(jbtnInicio);
        jpnlNavegar.add(jbtnAnterior);
        jpnlNavegar.add(jbtnSeguinte);
        jpnlNavegar.add(jbtnFim);
        contentPane.add(jpnlNavegar);

        // ===== Linha 2: Data (Editável), Clave, Banner Status e Identificação do Módulo =====
        JLabel jlblData = new JLabel("Data:");
        jlblData.setFont(FONTE_NORMAL);
        jlblData.setBounds(new Rectangle(18, 66, 42, 22));
        contentPane.add(jlblData);

        jtxfDataDoLancamento.setBounds(new Rectangle(64, 66, 98, 22));
        jtxfDataDoLancamento.setToolTipText("Formatos aceitos: ddmmaa, ddmmaaaa, aaaammdd ou dd/mm/aaaa");
        contentPane.add(jtxfDataDoLancamento);

        JLabel jlblClave = new JLabel("Clave:");
        jlblClave.setFont(FONTE_NORMAL);
        jlblClave.setBounds(new Rectangle(176, 66, 44, 22));
        contentPane.add(jlblClave);

        jtxfClave.setBounds(new Rectangle(222, 66, 78, 22));
        jtxfClave.setEditable(false);
        jtxfClave.setFocusable(false);
        jtxfClave.setBackground(COR_SOMENTE_LEIT);
        jtxfClave.setHorizontalAlignment(SwingConstants.RIGHT);
        contentPane.add(jtxfClave);

        jpnlStatus.setBackground(COR_INATIVO);
        jpnlStatus.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        jpnlStatus.setBounds(new Rectangle(320, 62, 180, 32));
        jpnlStatus.setLayout(new BorderLayout());
        jlblStatus.setFont(new Font("Dialog", Font.BOLD, 15));
        jlblStatus.setHorizontalAlignment(SwingConstants.CENTER);
        jpnlStatus.add(jlblStatus, BorderLayout.CENTER);
        contentPane.add(jpnlStatus);

        JPanel jpnlTituloModulo = new JPanel(new BorderLayout());
        jpnlTituloModulo.setBackground(new Color(45, 75, 110));
        jpnlTituloModulo.setBorder(bordaLinha);
        jpnlTituloModulo.setBounds(new Rectangle(514, 62, 238, 32));
        JLabel jlblTituloModulo = new JLabel("Editar Tabela LancamAux", SwingConstants.CENTER);
        jlblTituloModulo.setFont(new Font("Dialog", Font.BOLD, 14));
        jlblTituloModulo.setForeground(Color.WHITE);
        jpnlTituloModulo.add(jlblTituloModulo, BorderLayout.CENTER);
        contentPane.add(jpnlTituloModulo);

        // ===== Info Período / Aviso e Posição =====
        jlblInfoLote.setFont(fonteDica);
        jlblInfoLote.setForeground(Color.DARK_GRAY);
        jlblInfoLote.setBounds(new Rectangle(18, 98, 470, 18));
        contentPane.add(jlblInfoLote);

        jlblPosicao.setFont(fonteDica);
        jlblPosicao.setHorizontalAlignment(SwingConstants.RIGHT);
        jlblPosicao.setBounds(new Rectangle(495, 98, 256, 18));
        contentPane.add(jlblPosicao);

        // ===== Contas Débito e Crédito (Bidirecional) =====
        JLabel jlblCodRed = new JLabel("Cód. Reduzido");
        jlblCodRed.setFont(FONTE_NORMAL);
        jlblCodRed.setBounds(new Rectangle(94, 120, 92, 18));
        contentPane.add(jlblCodRed);

        JLabel jlblCodPlano = new JLabel("Classificação (Plano de Contas)");
        jlblCodPlano.setFont(FONTE_NORMAL);
        jlblCodPlano.setBounds(new Rectangle(194, 120, 190, 18));
        contentPane.add(jlblCodPlano);

        JLabel jlblNomeConta = new JLabel("Nome da Conta (Analítica)");
        jlblNomeConta.setFont(FONTE_NORMAL);
        jlblNomeConta.setBounds(new Rectangle(388, 120, 220, 18));
        contentPane.add(jlblNomeConta);

        JLabel jlblDebito = new JLabel("Débito:");
        jlblDebito.setFont(FONTE_NORMAL);
        jlblDebito.setBounds(new Rectangle(18, 142, 68, 22));
        contentPane.add(jlblDebito);

        jtxfCodRedDebito.setBounds(new Rectangle(94, 142, 86, 22));
        jtxfCodRedDebito.setToolTipText("Código reduzido da conta Analítica (ou 0 em partida múltipla)");
        contentPane.add(jtxfCodRedDebito);

        jtxfCodContabilDebito.setBounds(new Rectangle(194, 142, 184, 22));
        jtxfCodContabilDebito.setToolTipText("Código de classificação (ou 0 / * em partida múltipla)");
        contentPane.add(jtxfCodContabilDebito);

        jtxfNomeContaDebito.setBounds(new Rectangle(388, 142, 364, 22));
        jtxfNomeContaDebito.setEditable(false);
        jtxfNomeContaDebito.setFocusable(false);
        jtxfNomeContaDebito.setBackground(COR_SOMENTE_LEIT);
        contentPane.add(jtxfNomeContaDebito);

        JLabel jlblCredito = new JLabel("Crédito:");
        jlblCredito.setFont(FONTE_NORMAL);
        jlblCredito.setBounds(new Rectangle(18, 172, 68, 22));
        contentPane.add(jlblCredito);

        jtxfCodRedCredito.setBounds(new Rectangle(94, 172, 86, 22));
        jtxfCodRedCredito.setToolTipText("Código reduzido da conta Analítica (ou 0 em partida múltipla)");
        contentPane.add(jtxfCodRedCredito);

        jtxfCodContabilCredito.setBounds(new Rectangle(194, 172, 184, 22));
        jtxfCodContabilCredito.setToolTipText("Código de classificação (ou 0 / * em partida múltipla)");
        contentPane.add(jtxfCodContabilCredito);

        jtxfNomeContaCredito.setBounds(new Rectangle(388, 172, 364, 22));
        jtxfNomeContaCredito.setEditable(false);
        jtxfNomeContaCredito.setFocusable(false);
        jtxfNomeContaCredito.setBackground(COR_SOMENTE_LEIT);
        contentPane.add(jtxfNomeContaCredito);

        // ===== Valor + CNPF =====
        JLabel jlblValor = new JLabel("Valor:");
        jlblValor.setFont(FONTE_NORMAL);
        jlblValor.setBounds(new Rectangle(18, 204, 68, 22));
        contentPane.add(jlblValor);

        jtxfValorPartida.setBounds(new Rectangle(94, 204, 140, 22));
        jtxfValorPartida.setToolTipText("Sem separador de milhares; vírgula ou ponto decimal com até 2 casas (ex.: 1500,50)");
        contentPane.add(jtxfValorPartida);

        JLabel jlblDicaValor = new JLabel("Sem separador de milhares (ex.: 1500,50)");
        jlblDicaValor.setFont(fonteDica);
        jlblDicaValor.setForeground(Color.DARK_GRAY);
        jlblDicaValor.setBounds(new Rectangle(242, 206, 230, 18));
        contentPane.add(jlblDicaValor);

        JLabel jlblCNPF = new JLabel("CNPF (NPF):");
        jlblCNPF.setFont(FONTE_NORMAL);
        jlblCNPF.setBounds(new Rectangle(562, 204, 82, 22));
        contentPane.add(jlblCNPF);

        jtxfCNPF.setBounds(new Rectangle(648, 204, 104, 22));
        jtxfCNPF.setHorizontalAlignment(SwingConstants.RIGHT);
        jtxfCNPF.setToolTipText("0 para lançamento simples; código do lote para lançamento múltiplo");
        contentPane.add(jtxfCNPF);

        // ===== Histórico =====
        JLabel jlblHistorico = new JLabel("Histórico:");
        jlblHistorico.setFont(FONTE_NORMAL);
        jlblHistorico.setBounds(new Rectangle(18, 234, 68, 22));
        contentPane.add(jlblHistorico);

        jtxfCodigoHistorico.setBounds(new Rectangle(94, 234, 72, 22));
        jtxfCodigoHistorico.setToolTipText("Código cadastrado na tabela de Históricos (ou 0 para sem histórico padrão)");
        contentPane.add(jtxfCodigoHistorico);

        jtxfTextoHistorico.setBounds(new Rectangle(174, 234, 578, 22));
        jtxfTextoHistorico.setEditable(false);
        jtxfTextoHistorico.setFocusable(false);
        jtxfTextoHistorico.setBackground(COR_SOMENTE_LEIT);
        contentPane.add(jtxfTextoHistorico);

        // ===== Complemento (VARCHAR(70)) =====
        JLabel jlblComplemento = new JLabel("Complemento:");
        jlblComplemento.setFont(FONTE_NORMAL);
        jlblComplemento.setBounds(new Rectangle(18, 264, 86, 22));
        contentPane.add(jlblComplemento);

        jtxfComplemento.setBounds(new Rectangle(108, 264, 644, 22));
        jtxfComplemento.setToolTipText("Texto complementar opcional (máximo 70 caracteres)");
        contentPane.add(jtxfComplemento);

        // ===== Totalizadores da Tabela Auxiliar + Pesquisa por Clave =====
        jpnlTotais.setBorder(new TitledBorder(bordaLinha, " Totalizadores da Tabela LancamAux (Ativos) ", 0, 0, FONTE_NEGRITO));
        jpnlTotais.setBounds(new Rectangle(18, 298, 520, 74));
        jpnlTotais.setLayout(null);

        JLabel jlblSomaDeb = new JLabel("Soma Débitos:");
        jlblSomaDeb.setFont(FONTE_NORMAL);
        jlblSomaDeb.setBounds(new Rectangle(14, 20, 150, 18));
        jpnlTotais.add(jlblSomaDeb);

        jtxfSomaDebitos.setBounds(new Rectangle(14, 40, 152, 22));
        jtxfSomaDebitos.setEditable(false);
        jtxfSomaDebitos.setFocusable(false);
        jtxfSomaDebitos.setHorizontalAlignment(SwingConstants.RIGHT);
        jtxfSomaDebitos.setFont(FONTE_NEGRITO);
        jtxfSomaDebitos.setBackground(new Color(235, 245, 255));
        jpnlTotais.add(jtxfSomaDebitos);

        JLabel jlblSomaCred = new JLabel("Soma Créditos:");
        jlblSomaCred.setFont(FONTE_NORMAL);
        jlblSomaCred.setBounds(new Rectangle(184, 20, 150, 18));
        jpnlTotais.add(jlblSomaCred);

        jtxfSomaCreditos.setBounds(new Rectangle(184, 40, 152, 22));
        jtxfSomaCreditos.setEditable(false);
        jtxfSomaCreditos.setFocusable(false);
        jtxfSomaCreditos.setHorizontalAlignment(SwingConstants.RIGHT);
        jtxfSomaCreditos.setFont(FONTE_NEGRITO);
        jtxfSomaCreditos.setBackground(new Color(235, 245, 255));
        jpnlTotais.add(jtxfSomaCreditos);

        JLabel jlblDif = new JLabel("Diferença (Déb - Créd):");
        jlblDif.setFont(FONTE_NORMAL);
        jlblDif.setBounds(new Rectangle(354, 20, 154, 18));
        jpnlTotais.add(jlblDif);

        jtxfDiferenca.setBounds(new Rectangle(354, 40, 152, 22));
        jtxfDiferenca.setEditable(false);
        jtxfDiferenca.setFocusable(false);
        jtxfDiferenca.setHorizontalAlignment(SwingConstants.RIGHT);
        jtxfDiferenca.setFont(FONTE_NEGRITO);
        jpnlTotais.add(jtxfDiferenca);

        contentPane.add(jpnlTotais);

        jpnlProcurar.setBackground(COR_NAVEGACAO);
        jpnlProcurar.setBorder(new TitledBorder(bordaLinha, " Procurar Clave (F11) ", 0, 0, new Font("Dialog", Font.PLAIN, 11)));
        jpnlProcurar.setBounds(new Rectangle(550, 298, 202, 74));
        jpnlProcurar.setLayout(null);

        jtxfProcurarClave.setBounds(new Rectangle(14, 30, 88, 24));
        jtxfProcurarClave.setToolTipText("Digite a Clave e pressione Enter ou Achar F3");
        jpnlProcurar.add(jtxfProcurarClave);

        configurarBotao(jbtnAchar, "Achar F3", 110, 30, 78, 24, FONTE_NORMAL);
        jpnlProcurar.add(jbtnAchar);
        contentPane.add(jpnlProcurar);

        // ===== Barra Inferior: Consultas Auxiliares + Voltar =====
        jpnlConsultas.setBackground(Color.LIGHT_GRAY);
        jpnlConsultas.setBorder(bordaRaised);
        jpnlConsultas.setBounds(new Rectangle(18, 384, 734, 42));
        jpnlConsultas.setLayout(null);

        JLabel jlblConsultas = new JLabel("Consultas:");
        jlblConsultas.setFont(FONTE_NEGRITO);
        jlblConsultas.setBounds(new Rectangle(14, 11, 74, 20));
        jpnlConsultas.add(jlblConsultas);

        configurarBotao(jbtnLancamentos,   "Lançamentos",     94,  8, 128, 26, FONTE_NORMAL);
        configurarBotao(jbtnPlanoDeContas, "Plano de Contas", 232, 8, 140, 26, FONTE_NORMAL);
        configurarBotao(jbtnHistoricos,    "Históricos",      382, 8, 114, 26, FONTE_NORMAL);
        configurarBotao(jbtnVoltar,        "Voltar F4",       602, 8, 118, 26, FONTE_NEGRITO);

        jbtnLancamentos.setMnemonic(KeyEvent.VK_L);
        jbtnPlanoDeContas.setMnemonic(KeyEvent.VK_C);
        jbtnHistoricos.setMnemonic(KeyEvent.VK_H);
        jbtnVoltar.setToolTipText("Sai do módulo (se houver edição em curso, alerta antes de fechar)");

        jpnlConsultas.add(jbtnLancamentos);
        jpnlConsultas.add(jbtnPlanoDeContas);
        jpnlConsultas.add(jbtnHistoricos);
        jpnlConsultas.add(jbtnVoltar);
        contentPane.add(jpnlConsultas);

        registrarListeners();
    }

    private void configurarBotao(
            JButton botao, String texto, int x, int y, int largura, int altura, Font fonte) {
        botao.setBounds(new Rectangle(x, y, largura, altura));
        botao.setMargin(new Insets(2, 4, 2, 4));
        botao.setFont(fonte);
        botao.setText(texto);
        botao.setFocusable(false);
    }

    private void registrarListeners() {
        // Navegação
        jbtnInicio.addActionListener(e -> inicio());
        jbtnAnterior.addActionListener(e -> anterior());
        jbtnSeguinte.addActionListener(e -> seguinte());
        jbtnFim.addActionListener(e -> fim());

        // CRUD
        jbtnIncluir.addActionListener(e -> incluirRegistro());
        jbtnAlterar.addActionListener(e -> alterarRegistro());
        jbtnCancelar.addActionListener(e -> cancelarOperacao());
        jbtnExcluir.addActionListener(e -> excluirRegistro());
        jbtnGravar.addActionListener(e -> gravarRegistro());

        // Pesquisa, Consultas e Voltar
        jbtnAchar.addActionListener(e -> acharPorClave());
        jtxfProcurarClave.addActionListener(e -> acharPorClave());
        jbtnLancamentos.addActionListener(e -> abrirConsultaLancamentos());
        jbtnPlanoDeContas.addActionListener(e -> abrirConsultaPlanoDeContas());
        jbtnHistoricos.addActionListener(e -> abrirConsultaHistoricos());
        jbtnVoltar.addActionListener(e -> voltar());

        // Popups para cliques em botões bloqueados
        for (JButton b : List.of(
                jbtnIncluir, jbtnAlterar, jbtnExcluir,
                jbtnInicio, jbtnAnterior, jbtnSeguinte, jbtnFim,
                jbtnAchar, jbtnLancamentos)) {
            registrarAlertaCliqueBloqueado(b, true);
        }
        registrarAlertaCliqueBloqueado(jbtnGravar, false);

        // Formatação automática de data ao sair do campo
        jtxfDataDoLancamento.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (!ignorarEventoFoco(e)) {
                    formatarCampoDataSeValida();
                }
            }
        });
        jtxfDataDoLancamento.addActionListener(e -> formatarCampoDataSeValida());

        // Rastreamento bidirecional de Débito e Crédito
        instalarRastreadorEdicao(jtxfCodRedDebito, () -> debitoEditadoPorClassificacao = false);
        instalarRastreadorEdicao(jtxfCodContabilDebito, () -> debitoEditadoPorClassificacao = true);
        instalarRastreadorEdicao(jtxfCodRedCredito, () -> creditoEditadoPorClassificacao = false);
        instalarRastreadorEdicao(jtxfCodContabilCredito, () -> creditoEditadoPorClassificacao = true);

        jtxfCodRedDebito.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (!ignorarEventoFoco(e) && !debitoEditadoPorClassificacao) {
                    resolverContaPorReduzido(jtxfCodRedDebito, jtxfCodContabilDebito, jtxfNomeContaDebito, "Débito", false);
                }
            }
        });
        jtxfCodRedDebito.addActionListener(e ->
                resolverContaPorReduzido(jtxfCodRedDebito, jtxfCodContabilDebito, jtxfNomeContaDebito, "Débito", true));

        jtxfCodContabilDebito.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (!ignorarEventoFoco(e) && debitoEditadoPorClassificacao) {
                    resolverContaPorClassificacao(jtxfCodRedDebito, jtxfCodContabilDebito, jtxfNomeContaDebito, "Débito", false);
                }
            }
        });
        jtxfCodContabilDebito.addActionListener(e ->
                resolverContaPorClassificacao(jtxfCodRedDebito, jtxfCodContabilDebito, jtxfNomeContaDebito, "Débito", true));

        jtxfCodRedCredito.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (!ignorarEventoFoco(e) && !creditoEditadoPorClassificacao) {
                    resolverContaPorReduzido(jtxfCodRedCredito, jtxfCodContabilCredito, jtxfNomeContaCredito, "Crédito", false);
                }
            }
        });
        jtxfCodRedCredito.addActionListener(e ->
                resolverContaPorReduzido(jtxfCodRedCredito, jtxfCodContabilCredito, jtxfNomeContaCredito, "Crédito", true));

        jtxfCodContabilCredito.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (!ignorarEventoFoco(e) && creditoEditadoPorClassificacao) {
                    resolverContaPorClassificacao(jtxfCodRedCredito, jtxfCodContabilCredito, jtxfNomeContaCredito, "Crédito", false);
                }
            }
        });
        jtxfCodContabilCredito.addActionListener(e ->
                resolverContaPorClassificacao(jtxfCodRedCredito, jtxfCodContabilCredito, jtxfNomeContaCredito, "Crédito", true));

        jtxfCodigoHistorico.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (!ignorarEventoFoco(e)) {
                    resolverHistorico(false);
                }
            }
        });
        jtxfCodigoHistorico.addActionListener(e -> resolverHistorico(true));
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
        return destino == jbtnCancelar || destino == jbtnVoltar;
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
        Set<AWTKeyStroke> forwardKeys = getFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
        Set<AWTKeyStroke> newForwardKeys = new HashSet<>(forwardKeys);
        newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
        setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
        setFocusTraversalPolicy(new PoliticaFocoEditarAux());
    }

    private void configurarAtalhosTeclado() {
        JComponent root = getRootPane();
        registrarAtalho(root, KeyEvent.VK_F3,        "achar",        this::acharPorClave);
        registrarAtalho(root, KeyEvent.VK_F4,        "voltar",       this::voltar);
        registrarAtalho(root, KeyEvent.VK_F5,        "incluir",      this::incluirRegistro);
        registrarAtalho(root, KeyEvent.VK_F6,        "alterar",      this::alterarRegistro);
        registrarAtalho(root, KeyEvent.VK_F7,        "cancelar",     this::cancelarOperacao);
        registrarAtalho(root, KeyEvent.VK_F8,        "gravar",       this::gravarRegistro);
        registrarAtalho(root, KeyEvent.VK_F9,        "excluir",      this::excluirRegistro);
        registrarAtalho(root, KeyEvent.VK_F11,       "focoProcurar", this::focalizarProcurarClave);
        registrarAtalho(root, KeyEvent.VK_HOME,      "inicio",       this::inicio);
        registrarAtalho(root, KeyEvent.VK_END,       "fim",          this::fim);
        registrarAtalho(root, KeyEvent.VK_PAGE_UP,   "seguinte",     this::seguinte);
        registrarAtalho(root, KeyEvent.VK_PAGE_DOWN, "anterior",     this::anterior);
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

    // ==================== Carga, Exibição e Totalizadores ====================

    public void carregarRegistros(long selecionarClave) {
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            registros = controle.listarTodos();
        } catch (SQLException ex) {
            registros = new ArrayList<>();
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar registros de Lancamaux no H2:\n" + ex.getMessage(),
                    "Erro de Banco de Dados",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
        }

        if (registros.isEmpty()) {
            intPosicao = 0;
            limparCampos();
        } else {
            if (selecionarClave > 0) {
                int idx = acharIndicePorClave(selecionarClave);
                intPosicao = idx >= 0 ? idx : Math.min(intPosicao, registros.size() - 1);
            } else if (intPosicao < 0 || intPosicao >= registros.size()) {
                intPosicao = 0;
            }
            exibirRegistro(intPosicao);
        }

        atualizarTotalizadores();
        aplicarEstado(STATUS_INATIVO);
    }

    private int acharIndicePorClave(long clave) {
        for (int i = 0; i < registros.size(); i++) {
            if (registros.get(i).getClave() == clave) {
                return i;
            }
        }
        return -1;
    }

    private void exibirRegistro(int indice) {
        if (indice < 0 || indice >= registros.size()) {
            limparCampos();
            return;
        }
        LancamentosDados d = registros.get(indice);
        atualizandoProgramaticamente = true;
        try {
            jtxfDataDoLancamento.setText(d.getDataLancamFormatada());
            jtxfClave.setText(String.valueOf(d.getClave()));
            jtxfCodRedDebito.setText(String.valueOf(d.getDebitoreduzido()));
            jtxfCodContabilDebito.setText(d.getDebitolongo());
            jtxfNomeContaDebito.setText(d.getNomecontadebito());
            jtxfCodRedCredito.setText(String.valueOf(d.getCreditoreduzido()));
            jtxfCodContabilCredito.setText(d.getCreditolongo());
            jtxfNomeContaCredito.setText(d.getNomecontacredito());
            jtxfValorPartida.setText(d.getValorpartida());
            jtxfCodigoHistorico.setText(String.valueOf(d.getCodigohistorico()));
            jtxfTextoHistorico.setText(d.getTextocodigohistorio());
            jtxfComplemento.setText(d.getComplemento());
            jtxfCNPF.setText(String.valueOf(d.getNaoprimeiraformula()));
            debitoEditadoPorClassificacao = false;
            creditoEditadoPorClassificacao = false;
        } finally {
            atualizandoProgramaticamente = false;
        }
        atualizarRotulosInfo();
        aplicarEstiloRegistroAtual();
    }

    private void limparCampos() {
        atualizandoProgramaticamente = true;
        try {
            jtxfDataDoLancamento.setText("");
            jtxfClave.setText("");
            jtxfCodRedDebito.setText("");
            jtxfCodContabilDebito.setText("");
            jtxfNomeContaDebito.setText("");
            jtxfCodRedCredito.setText("");
            jtxfCodContabilCredito.setText("");
            jtxfNomeContaCredito.setText("");
            jtxfValorPartida.setText("");
            jtxfCodigoHistorico.setText("");
            jtxfTextoHistorico.setText("");
            jtxfComplemento.setText("");
            jtxfCNPF.setText("0");
            debitoEditadoPorClassificacao = false;
            creditoEditadoPorClassificacao = false;
        } finally {
            atualizandoProgramaticamente = false;
        }
        atualizarRotulosInfo();
    }

    private void atualizarRotulosInfo() {
        String ini = ValidadorData.formatarParaExibicao(strPeriodoInicio);
        String fim = ValidadorData.formatarParaExibicao(strPeriodoFim);
        boolean excluido = isRegistroAtualExcluido();
        if (excluido && statusOperacao == STATUS_INATIVO) {
            jlblInfoLote.setForeground(COR_EXCLUIDO_FG);
            jlblInfoLote.setFont(FONTE_NEGRITO);
            jlblInfoLote.setText("Atenção: este registro possui CNPF negativo (marcado como excluído logicamente).");
        } else {
            jlblInfoLote.setForeground(Color.DARK_GRAY);
            jlblInfoLote.setFont(new Font("Dialog", Font.ITALIC, 11));
            if (!ini.isEmpty() && !fim.isEmpty()) {
                jlblInfoLote.setText("Período contábil vigente: " + ini + " a " + fim);
            } else {
                jlblInfoLote.setText("Inspeção e edição de registros temporários em Lancamaux.");
            }
        }

        int total = registros.size();
        if (total == 0) {
            jlblPosicao.setText("Tabela Lancamaux vazia");
        } else {
            jlblPosicao.setText("Registro " + (intPosicao + 1) + " de " + total);
        }
    }

    private void atualizarTotalizadores() {
        UEditarLancamAux.TotaisAuxiliares totais = controle.calcularTotais(registros);
        jtxfSomaDebitos.setText(ULancamAux.formatarMoedaBR(totais.somaDebitos()));
        jtxfSomaCreditos.setText(ULancamAux.formatarMoedaBR(totais.somaCreditos()));
        jtxfDiferenca.setText(ULancamAux.formatarMoedaBR(totais.diferenca()));

        if (totais.diferenca().compareTo(BigDecimal.ZERO) == 0 && totais.registrosAtivos() > 0) {
            jtxfDiferenca.setBackground(COR_DIF_ZERO_BG);
            jtxfDiferenca.setForeground(Color.BLACK);
        } else if (totais.totalRegistros() == 0) {
            jtxfDiferenca.setBackground(new Color(235, 245, 255));
            jtxfDiferenca.setForeground(Color.BLACK);
        } else {
            jtxfDiferenca.setBackground(COR_DIF_ERRO_BG);
            jtxfDiferenca.setForeground(Color.WHITE);
        }
    }

    private boolean isRegistroAtualExcluido() {
        if (statusOperacao != STATUS_INATIVO || registros.isEmpty() || intPosicao < 0 || intPosicao >= registros.size()) {
            return false;
        }
        return registros.get(intPosicao).getNaoprimeiraformula() < 0L;
    }

    private void aplicarEstiloRegistroAtual() {
        boolean excluido = isRegistroAtualExcluido();
        boolean editando = (statusOperacao != STATUS_INATIVO);

        if (excluido && !editando) {
            for (JTextField campo : List.of(
                    jtxfDataDoLancamento, jtxfClave,
                    jtxfCodRedDebito, jtxfCodContabilDebito, jtxfNomeContaDebito,
                    jtxfCodRedCredito, jtxfCodContabilCredito, jtxfNomeContaCredito,
                    jtxfValorPartida, jtxfCodigoHistorico, jtxfTextoHistorico, jtxfComplemento)) {
                campo.setBackground(COR_EXCLUIDO_BG);
                campo.setForeground(COR_EXCLUIDO_FG);
                campo.setFont(FONTE_NEGRITO);
            }
            jtxfCNPF.setBackground(Color.RED);
            jtxfCNPF.setForeground(Color.WHITE);
            jtxfCNPF.setFont(FONTE_NEGRITO);
        } else {
            Color corCampo = editando ? COR_EDITAVEL : COR_INATIVO;
            for (JTextField campo : List.of(
                    jtxfDataDoLancamento,
                    jtxfCodRedDebito, jtxfCodContabilDebito,
                    jtxfCodRedCredito, jtxfCodContabilCredito,
                    jtxfValorPartida, jtxfCodigoHistorico, jtxfComplemento, jtxfCNPF)) {
                campo.setBackground(corCampo);
                campo.setForeground(Color.BLACK);
                campo.setFont(FONTE_NORMAL);
            }
            for (JTextField campo : List.of(
                    jtxfClave, jtxfNomeContaDebito, jtxfNomeContaCredito, jtxfTextoHistorico)) {
                campo.setBackground(COR_SOMENTE_LEIT);
                campo.setForeground(Color.BLACK);
                campo.setFont(FONTE_NORMAL);
            }
        }
    }

    private void salvarSnapshotCampos() {
        posicaoAnterior = intPosicao;
        snapshotCampos = new String[] {
            jtxfDataDoLancamento.getText(),
            jtxfClave.getText(),
            jtxfCodRedDebito.getText(),
            jtxfCodContabilDebito.getText(),
            jtxfNomeContaDebito.getText(),
            jtxfCodRedCredito.getText(),
            jtxfCodContabilCredito.getText(),
            jtxfNomeContaCredito.getText(),
            jtxfValorPartida.getText(),
            jtxfCodigoHistorico.getText(),
            jtxfTextoHistorico.getText(),
            jtxfComplemento.getText(),
            jtxfCNPF.getText()
        };
    }

    private void restaurarSnapshotCampos() {
        intPosicao = posicaoAnterior;
        atualizandoProgramaticamente = true;
        try {
            jtxfDataDoLancamento.setText(snapshotCampos[0]);
            jtxfClave.setText(snapshotCampos[1]);
            jtxfCodRedDebito.setText(snapshotCampos[2]);
            jtxfCodContabilDebito.setText(snapshotCampos[3]);
            jtxfNomeContaDebito.setText(snapshotCampos[4]);
            jtxfCodRedCredito.setText(snapshotCampos[5]);
            jtxfCodContabilCredito.setText(snapshotCampos[6]);
            jtxfNomeContaCredito.setText(snapshotCampos[7]);
            jtxfValorPartida.setText(snapshotCampos[8]);
            jtxfCodigoHistorico.setText(snapshotCampos[9]);
            jtxfTextoHistorico.setText(snapshotCampos[10]);
            jtxfComplemento.setText(snapshotCampos[11]);
            jtxfCNPF.setText(snapshotCampos[12]);
            debitoEditadoPorClassificacao = false;
            creditoEditadoPorClassificacao = false;
        } finally {
            atualizandoProgramaticamente = false;
        }
        atualizarRotulosInfo();
    }

    // ==================== Máquina de Estados ====================

    private void aplicarEstado(int novoStatus) {
        this.statusOperacao = novoStatus;
        boolean editando = (novoStatus != STATUS_INATIVO);
        boolean temRegistros = !registros.isEmpty();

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

        for (JTextField campo : List.of(
                jtxfDataDoLancamento,
                jtxfCodRedDebito, jtxfCodContabilDebito,
                jtxfCodRedCredito, jtxfCodContabilCredito,
                jtxfValorPartida, jtxfCodigoHistorico, jtxfComplemento, jtxfCNPF)) {
            campo.setEditable(editando);
        }
        jtxfClave.setEditable(false);
        jtxfNomeContaDebito.setEditable(false);
        jtxfNomeContaCredito.setEditable(false);
        jtxfTextoHistorico.setEditable(false);

        jtxfProcurarClave.setEditable(!editando);
        jtxfProcurarClave.setBackground(editando ? Color.LIGHT_GRAY : Color.WHITE);

        jbtnIncluir.setEnabled(!editando);
        jbtnAlterar.setEnabled(!editando && temRegistros);
        jbtnExcluir.setEnabled(!editando && temRegistros);
        jbtnGravar.setEnabled(editando);
        jbtnCancelar.setEnabled(editando);

        jbtnInicio.setEnabled(!editando && temRegistros);
        jbtnAnterior.setEnabled(!editando && temRegistros);
        jbtnSeguinte.setEnabled(!editando && temRegistros);
        jbtnFim.setEnabled(!editando && temRegistros);
        jbtnAchar.setEnabled(!editando && temRegistros);

        // Consultas e Voltar (Voltar permanece clicável para alertar sobre perda de edição ao sair)
        jbtnLancamentos.setEnabled(!editando);
        jbtnPlanoDeContas.setEnabled(true);
        jbtnHistoricos.setEnabled(true);
        jbtnVoltar.setEnabled(true);

        atualizarRotulosInfo();
        aplicarEstiloRegistroAtual();
    }

    // ==================== Preenchimento Automático ====================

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
            PlanoContasDados conta = controle.buscarContaPorCodigoReduzido(codRed);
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
                return true;
            }
            PlanoContasDados conta = controle.buscarContaPorCodigoClassificacao(texto);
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

    private boolean resolverHistorico(boolean exibirPopupErro) {
        String txt = jtxfCodigoHistorico.getText().trim();
        if (txt.isEmpty()) {
            atualizandoProgramaticamente = true;
            try {
                jtxfTextoHistorico.setText("");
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
                    jtxfTextoHistorico.setText("");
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
            if (!controle.historicoExiste(codHist)) {
                atualizandoProgramaticamente = true;
                try {
                    jtxfTextoHistorico.setText("");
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
            String textoHist = controle.obterTextoHistorico(codHist);
            atualizandoProgramaticamente = true;
            try {
                jtxfTextoHistorico.setText(textoHist);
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
        if (registros.isEmpty()) {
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
        if (registros.isEmpty()) {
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
        if (registros.isEmpty()) {
            exibirTabelaVazia();
            return;
        }
        intPosicao = Math.min(registros.size() - 1, intPosicao + 1);
        exibirRegistro(intPosicao);
    }

    public void fim() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        if (registros.isEmpty()) {
            exibirTabelaVazia();
            return;
        }
        intPosicao = registros.size() - 1;
        exibirRegistro(intPosicao);
    }

    public void acharPorClave() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        if (registros.isEmpty()) {
            exibirTabelaVazia();
            return;
        }
        String busca = jtxfProcurarClave.getText().trim();
        if (busca.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Informe a Clave a procurar.", "Pesquisa por Clave", JOptionPane.WARNING_MESSAGE);
            jtxfProcurarClave.requestFocus();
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
                    this, "A Clave deve ser um número inteiro maior que zero.", "Pesquisa por Clave", JOptionPane.ERROR_MESSAGE);
            jtxfProcurarClave.requestFocus();
            return;
        }
        int idx = acharIndicePorClave(claveAlvo);
        if (idx < 0) {
            JOptionPane.showMessageDialog(
                    this, "Clave " + claveAlvo + " não encontrada em Lancamaux.", "Pesquisa por Clave", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        intPosicao = idx;
        exibirRegistro(intPosicao);
    }

    public void focalizarProcurarClave() {
        if (statusOperacao == STATUS_INATIVO) {
            jtxfProcurarClave.requestFocus();
        }
    }

    // ==================== Operações CRUD ====================

    public void incluirRegistro() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        salvarSnapshotCampos();
        limparCampos();

        long proximaClave = controle.calcularProximaClave();
        atualizandoProgramaticamente = true;
        try {
            jtxfClave.setText(String.valueOf(proximaClave));
            jtxfCNPF.setText("0");
        } finally {
            atualizandoProgramaticamente = false;
        }

        aplicarEstado(STATUS_INCLUINDO);
        jtxfDataDoLancamento.requestFocus();
    }

    public void alterarRegistro() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        if (registros.isEmpty()) {
            exibirTabelaVazia();
            return;
        }
        salvarSnapshotCampos();
        aplicarEstado(STATUS_ALTERANDO);
        jtxfDataDoLancamento.requestFocus();
    }

    public void cancelarOperacao() {
        if (statusOperacao == STATUS_INATIVO) {
            aplicarEstado(STATUS_INATIVO);
            return;
        }
        restaurarSnapshotCampos();
        aplicarEstado(STATUS_INATIVO);
    }

    public void excluirRegistro() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        if (registros.isEmpty() || intPosicao < 0 || intPosicao >= registros.size()) {
            exibirTabelaVazia();
            return;
        }
        LancamentosDados atual = registros.get(intPosicao);
        int resp = JOptionPane.showConfirmDialog(
                this,
                "Deseja mesmo excluir o registro temporário Clave " + atual.getClave()
                        + " (" + atual.getDataLancamFormatada() + " — Valor: " + atual.getValorpartida() + ") de Lancamaux?",
                "Confirmar Exclusão em Lancamaux",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (resp != JOptionPane.YES_OPTION) {
            return;
        }

        int err = controle.excluir(atual.getClave());
        if (err != 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível excluir o registro:\n" + controle.textoDeErro(err),
                    "Erro ao Excluir",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int novaPos = Math.max(0, intPosicao - 1);
        carregarRegistros(-1L);
        if (!registros.isEmpty()) {
            intPosicao = Math.min(novaPos, registros.size() - 1);
            exibirRegistro(intPosicao);
        }
    }

    public void gravarRegistro() {
        if (statusOperacao == STATUS_INATIVO) {
            exibirPopupNenhumaOperacao();
            return;
        }

        List<String> erros = new ArrayList<>();
        LancamentosDados dados = montarEValidarDaTela(erros);
        if (!erros.isEmpty()) {
            StringBuilder msg = new StringBuilder("Corrija os seguintes pontos antes de gravar:\n\n");
            for (String erro : erros) {
                msg.append("• ").append(erro).append("\n");
            }
            JOptionPane.showMessageDialog(
                    this, msg.toString(), "Validação — EditarLancamAux", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int err = (statusOperacao == STATUS_INCLUINDO)
                ? controle.incluir(dados)
                : controle.alterar(dados);
        if (err != 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível gravar o registro em Lancamaux:\n" + controle.textoDeErro(err),
                    "Erro ao Gravar",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        carregarRegistros(dados.getClave());
    }

    private LancamentosDados montarEValidarDaTela(List<String> errosSaida) {
        resolverContaBidirecionalNoEnvio(true, errosSaida);
        resolverContaBidirecionalNoEnvio(false, errosSaida);

        String histTxt = jtxfCodigoHistorico.getText().trim();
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

        long clave = parseLongSeguro(jtxfClave.getText());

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

        int debRed = parseIntSeguro(jtxfCodRedDebito.getText(), -1);
        int credRed = parseIntSeguro(jtxfCodRedCredito.getText(), -1);
        String debLongo = debRed == 0 ? "*" : jtxfCodContabilDebito.getText().trim();
        String credLongo = credRed == 0 ? "*" : jtxfCodContabilCredito.getText().trim();
        String nomeDeb = debRed == 0 ? "*" : jtxfNomeContaDebito.getText().trim();
        String nomeCred = credRed == 0 ? "*" : jtxfNomeContaCredito.getText().trim();

        BigDecimal valorConvertido = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        String valorDigitado = jtxfValorPartida.getText().trim();
        String valorPartidaTexto = valorDigitado;
        try {
            valorConvertido = ULancamentos.parseValorPartida(valorDigitado);
            valorPartidaTexto = ULancamentos.formatarValorPartida(valorConvertido);
        } catch (IllegalArgumentException ignored) {
            // controle.validarRegistro() reportará o detalhe
        }

        BigDecimal valorDebito = (debRed > 0) ? valorConvertido : BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        BigDecimal valorCredito = (credRed > 0) ? valorConvertido : BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

        long cnpf = 0L;
        String cnpfTxt = jtxfCNPF.getText().trim();
        if (!cnpfTxt.isEmpty()) {
            try {
                cnpf = Long.parseLong(cnpfTxt);
            } catch (NumberFormatException ex) {
                errosSaida.add("CNPF (Não Primeira Fórmula) deve ser um número inteiro.");
            }
        }

        String textoHist = (codHist == 0) ? "-" : jtxfTextoHistorico.getText().trim();
        String complemento = jtxfComplemento.getText().trim();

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
                cnpf,
                nomeDeb,
                nomeCred,
                textoHist,
                valorPartidaTexto
        );

        carregarPeriodoContabil();
        errosSaida.addAll(controle.validarRegistro(
                dados, statusOperacao == STATUS_INCLUINDO, strPeriodoInicio, strPeriodoFim));
        return dados;
    }

    private void resolverContaBidirecionalNoEnvio(boolean isDebito, List<String> erros) {
        JTextField campoRed   = isDebito ? jtxfCodRedDebito       : jtxfCodRedCredito;
        JTextField campoLongo = isDebito ? jtxfCodContabilDebito  : jtxfCodContabilCredito;
        JTextField campoNome  = isDebito ? jtxfNomeContaDebito    : jtxfNomeContaCredito;
        boolean porClassif    = isDebito ? debitoEditadoPorClassificacao : creditoEditadoPorClassificacao;
        String rotulo         = isDebito ? "Débito" : "Crédito";

        String txtRed = campoRed.getText().trim();
        String txtLongo = campoLongo.getText().trim();

        if (txtRed.isEmpty() && txtLongo.isEmpty()) {
            erros.add("Conta de " + rotulo + ": informe o código reduzido ou a classificação (ou 0 se contrapartida múltipla).");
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

    /**
     * Botão Voltar: apenas sai do módulo EditarLancamAux (mantendo os dados da tabela Lancamaux).
     * Se houver edição não gravada (statusOperacao != 0), alerta o usuário que a edição em curso
     * será perdida antes de fechar.
     */
    public void voltar() {
        if (statusOperacao != STATUS_INATIVO) {
            int resp = JOptionPane.showConfirmDialog(
                    this,
                    "Há uma edição em curso (" + jlblStatus.getText() + ") que ainda não foi gravada.\n"
                            + "Se você sair agora, a edição em curso será perdida.\n\n"
                            + "Deseja sair do módulo mesmo assim?",
                    "Edição Não Gravada",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
            if (resp != JOptionPane.YES_OPTION) {
                return;
            }
        }
        dispose();
    }

    // ==================== Botões Auxiliares de Consulta ====================

    public void abrirConsultaLancamentos() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        try (Connection dialogConn = SelectApp.connect()) {
            new ConsultarLancamentosGui(
                    EditarLancamAuxGui.this, "Consultar Lançamentos", "Versao JDialog", dialogConn);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this, "Erro ao conectar ao banco H2:\n" + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void abrirConsultaPlanoDeContas() {
        new MostrarPlanoDeContasGui(EditarLancamAuxGui.this, "Mostrar Plano de Contas", "Versao JDialog");
    }

    public void abrirConsultaHistoricos() {
        new MostrarHistoricosGui(EditarLancamAuxGui.this, "Mostrar Históricos", "Versao JDialog");
    }

    // ==================== Popups Auxiliares ====================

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
                "A tabela temporária Lancamaux está vazia.",
                "EditarLancamAux",
                JOptionPane.INFORMATION_MESSAGE);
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

    // ==================== Política de Foco ====================

    private class PoliticaFocoEditarAux extends FocusTraversalPolicy {

        private final List<Component> ordemCampos = List.of(
                jtxfDataDoLancamento,
                jtxfCodRedDebito,
                jtxfCodContabilDebito,
                jtxfCodRedCredito,
                jtxfCodContabilCredito,
                jtxfValorPartida,
                jtxfCNPF,
                jtxfCodigoHistorico,
                jtxfComplemento
        );

        @Override
        public Component getComponentAfter(Container focusCycleRoot, Component aComponent) {
            int idx = ordemCampos.indexOf(aComponent);
            return idx >= 0 ? ordemCampos.get((idx + 1) % ordemCampos.size()) : jtxfDataDoLancamento;
        }

        @Override
        public Component getComponentBefore(Container focusCycleRoot, Component aComponent) {
            int idx = ordemCampos.indexOf(aComponent);
            return idx >= 0 ? ordemCampos.get((idx - 1 + ordemCampos.size()) % ordemCampos.size()) : jtxfComplemento;
        }

        @Override
        public Component getDefaultComponent(Container focusCycleRoot) {
            return jtxfDataDoLancamento;
        }

        @Override
        public Component getLastComponent(Container focusCycleRoot) {
            return jtxfComplemento;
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
            JFrame frame = new JFrame("Teste EditarLancamAux");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            new EditarLancamAuxGui(frame, "Editar LancamAux", "Versao JDialog");
            frame.dispose();
        });
    }
}
