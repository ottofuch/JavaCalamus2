package javacalamusteste;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import java.util.List;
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
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Módulo de Cadastro e Manutenção do Plano de Contas (tabela planodecontas) no H2.
 * Interface 100% em Java Swing puro (sem .form), Java 17 LTS.
 *
 * Máquina de Estados padrão:
 *   0 = INATIVO   (navegação/consulta - fundo ciano)
 *   1 = INCLUINDO (novo registro      - fundo verde)
 *   2 = ALTERANDO (edição existente   - fundo amarelo)
 */
public class PlanoDeContasGui extends JDialog {

    public static final int STATUS_INATIVO   = 0;
    public static final int STATUS_INCLUINDO = 1;
    public static final int STATUS_ALTERANDO = 2;

    private static final Color COR_INATIVO   = Color.CYAN;
    private static final Color COR_INCLUINDO = Color.GREEN;
    private static final Color COR_ALTERANDO = Color.YELLOW;
    private static final Color COR_EDITAVEL  = Color.WHITE;
    private static final Color COR_COD_RED   = Color.ORANGE;
    private static final Color COR_IMUTAVEL  = new Color(224, 224, 224);

    private static final String SQL_CARREGAR_PLANO =
            "SELECT codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA, "
            + "SALDOINICIACAO, GRAU, DATAINIC, DATAFIN, "
            + "SALDINICDEB, SALDINICCRED, MOVDEB, MOVCRED, SALDFINDEB, SALDFINCRED "
            + "FROM planodecontas ORDER BY codigoreduzido";

    final PlanoDeContasTableData m_dataPC = new PlanoDeContasTableData();
    private final UPlanoContas uPlanoContas = new UPlanoContas();
    private final UParamVar uParamVar = new UParamVar();

    int statusOperacao = STATUS_INATIVO;
    int intPosicao = 0;
    private int posicaoAnterior = 0;
    private String[] snapshotCampos = new String[5];
    private boolean classificacaoBloqueadaPorFilhos = false;
    private String mascaraVigente = "";

    // Campos de cadastro
    final JTextField jtxfCodRed     = new JTextField();
    final JTextField jtxfTipoConta  = new JTextField();
    final JTextField jtxfGrau       = new JTextField();
    final JTextField jtxfCodClassif = new JTextField();
    final JTextField jtxfNomeConta  = new JTextField();

    // Campos de pesquisa rápida
    final JTextField jtxfProcurarCodRed         = new JTextField();
    final JTextField jtxfProcurarCodigoContabil = new JTextField();

    // Painel de status e posição
    final JPanel jpnlStatus = new JPanel();
    final JLabel jlblStatus = new JLabel();
    final JLabel jlblPosicao = new JLabel();
    final JLabel jlblMascaraInfo = new JLabel();

    // Botões de navegação
    final JButton jbtnInicio   = new JButton("<<");
    final JButton jbtnAnterior = new JButton("<");
    final JButton jbtnSeguinte = new JButton(">");
    final JButton jbtnFim      = new JButton(">>");

    // Botões de pesquisa e consulta
    final JButton jbtnMostrarPlanoContas  = new JButton("Mostrar Plano de Contas");
    final JButton jbtnAcharCodigoReduzido = new JButton("Achar");
    final JButton jbtnAcharCodigoContabil = new JButton("Achar");

    // Botões de operações
    final JButton jbtnIncluir  = new JButton("Incluir (F5)");
    final JButton jbtnAlterar  = new JButton("Alterar (F6)");
    final JButton jbtnExcluir  = new JButton("Excluir (F3)");
    final JButton jbtnGravar   = new JButton("Gravar (F8)");
    final JButton jbtnCancelar = new JButton("Cancelar (F7)");
    final JButton jbtnVoltar   = new JButton("Voltar (F4)");

    // ==================== Construtores ====================

    public PlanoDeContasGui(Frame f, String title, String message) {
        this(f, title, true);
    }

    public PlanoDeContasGui(JDialog f, String title, String message) {
        super(f, title, true);
        inicializar(true);
    }

    /**
     * Construtor interno para testes automatizados sem bloqueio modal.
     */
    PlanoDeContasGui(Frame f, String title, boolean exibirAutomaticamente) {
        super(f, title, true);
        inicializar(exibirAutomaticamente);
    }

    private void inicializar(boolean exibirAutomaticamente) {
        mascaraVigente = uParamVar.obterMascara();
        montarInterface();
        carregarPlanoDeContas(-1);
        configurarAtalhosTeclado();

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

    // ==================== Montagem da Interface Swing Pura ====================

    private void montarInterface() {
        setTitle("Calamus 2 - Plano de Contas (Java 17 + H2)");
        setSize(new Dimension(660, 440));
        setResizable(false);
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((screen.width - getWidth()) / 2, (screen.height - getHeight()) / 2);

        JPanel contentPane = new JPanel(null);
        setContentPane(contentPane);

        Font fonteLabel = new Font("Dialog", Font.PLAIN, 12);
        Font fonteDica  = new Font("Dialog", Font.ITALIC, 11);
        Border bordaLinha = BorderFactory.createLineBorder(Color.DARK_GRAY, 1);
        Border bordaStatus = BorderFactory.createBevelBorder(
                BevelBorder.LOWERED, Color.CYAN, Color.CYAN,
                new Color(0, 124, 124), new Color(0, 178, 178));

        // ===== Linha 1: Código Reduzido + Status + Navegação =====
        JLabel lblCodRed = new JLabel("Código Reduzido:");
        lblCodRed.setFont(fonteLabel);
        lblCodRed.setBounds(20, 22, 115, 22);
        contentPane.add(lblCodRed);

        jtxfCodRed.setBounds(140, 22, 65, 22);
        jtxfCodRed.setEditable(false);
        jtxfCodRed.setBackground(COR_COD_RED);
        jtxfCodRed.setHorizontalAlignment(SwingConstants.RIGHT);
        jtxfCodRed.setFocusable(false);
        contentPane.add(jtxfCodRed);

        // Painel de Status Colorido (preservando padrão legado)
        jpnlStatus.setLayout(new BorderLayout());
        jpnlStatus.setBorder(bordaStatus);
        jpnlStatus.setBounds(new Rectangle(220, 16, 155, 48));
        jlblStatus.setFont(new Font("Dialog", Font.BOLD, 16));
        jlblStatus.setHorizontalAlignment(SwingConstants.CENTER);
        jpnlStatus.add(jlblStatus, BorderLayout.CENTER);
        contentPane.add(jpnlStatus);

        // Painel de Navegação (<< < > >>)
        JPanel jpnlNavegar = new JPanel(new FlowLayout(FlowLayout.CENTER, 4, 8));
        jpnlNavegar.setBackground(Color.GRAY);
        jpnlNavegar.setBorder(bordaLinha);
        jpnlNavegar.setBounds(new Rectangle(390, 16, 240, 48));
        for (JButton b : List.of(jbtnInicio, jbtnAnterior, jbtnSeguinte, jbtnFim)) {
            b.setFont(new Font("Dialog", Font.BOLD, 11));
            b.setPreferredSize(new Dimension(50, 28));
            b.setFocusable(false);
            jpnlNavegar.add(b);
        }
        contentPane.add(jpnlNavegar);

        // ===== Linha 2: Tipo de Conta (R / S / A) + Grau =====
        JLabel lblTipo = new JLabel("Tipo (R / S / A):");
        lblTipo.setFont(fonteLabel);
        lblTipo.setBounds(20, 56, 115, 22);
        contentPane.add(lblTipo);

        jtxfTipoConta.setBounds(140, 56, 36, 22);
        jtxfTipoConta.setHorizontalAlignment(SwingConstants.CENTER);
        jtxfTipoConta.setToolTipText("R = Raiz | S = Sintética | A = Analítica");
        contentPane.add(jtxfTipoConta);

        JLabel lblGrau = new JLabel("Grau:");
        lblGrau.setFont(fonteLabel);
        lblGrau.setBounds(220, 72, 40, 22);
        contentPane.add(lblGrau);

        jtxfGrau.setBounds(262, 72, 42, 22);
        jtxfGrau.setEditable(false);
        jtxfGrau.setBackground(COR_IMUTAVEL);
        jtxfGrau.setHorizontalAlignment(SwingConstants.CENTER);
        jtxfGrau.setFocusable(false);
        jtxfGrau.setToolTipText("Calculado automaticamente pela profundidade do Código de Classificação");
        contentPane.add(jtxfGrau);

        jlblMascaraInfo.setFont(fonteDica);
        jlblMascaraInfo.setForeground(Color.DARK_GRAY);
        jlblMascaraInfo.setText("Máscara: " + (mascaraVigente.isEmpty() ? "(não definida)" : mascaraVigente));
        jlblMascaraInfo.setBounds(320, 72, 190, 22);
        contentPane.add(jlblMascaraInfo);

        jlblPosicao.setFont(fonteDica);
        jlblPosicao.setHorizontalAlignment(SwingConstants.RIGHT);
        jlblPosicao.setBounds(505, 72, 125, 22);
        contentPane.add(jlblPosicao);

        // ===== Linha 3: Código de Classificação + Mostrar Plano =====
        JLabel lblCodClassif = new JLabel("Classificação (F12):");
        lblCodClassif.setFont(fonteLabel);
        lblCodClassif.setBounds(20, 102, 120, 22);
        contentPane.add(lblCodClassif);

        jtxfCodClassif.setBounds(140, 102, 240, 22);
        jtxfCodClassif.setToolTipText("Conforme máscara vigente (ex.: 1, 1.01, 1.01.01, 1.01.01.001)");
        contentPane.add(jtxfCodClassif);

        // Atualiza Grau (e sugere Tipo na inclusão) automaticamente conforme digita a classificação
        jtxfCodClassif.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e)  { atualizarGrauETipoSugerido(); }
            @Override public void removeUpdate(DocumentEvent e)  { atualizarGrauETipoSugerido(); }
            @Override public void changedUpdate(DocumentEvent e) { atualizarGrauETipoSugerido(); }
        });

        jbtnMostrarPlanoContas.setFont(new Font("Dialog", Font.PLAIN, 12));
        jbtnMostrarPlanoContas.setBounds(395, 100, 235, 26);
        jbtnMostrarPlanoContas.setFocusable(false);
        contentPane.add(jbtnMostrarPlanoContas);

        // ===== Linha 4: Nome da Conta =====
        JLabel lblNome = new JLabel("Nome da Conta:");
        lblNome.setFont(fonteLabel);
        lblNome.setBounds(20, 136, 115, 22);
        contentPane.add(lblNome);

        jtxfNomeConta.setBounds(140, 136, 490, 22);
        jtxfNomeConta.setToolTipText("Obrigatório — até 40 caracteres");
        contentPane.add(jtxfNomeConta);

        // ===== Painéis de Pesquisa Rápida =====
        JPanel jpnlProcCodRed = new JPanel(null);
        jpnlProcCodRed.setBackground(new Color(105, 144, 146));
        jpnlProcCodRed.setBorder(new TitledBorder(bordaLinha, " Procurar por Código Reduzido "));
        jpnlProcCodRed.setBounds(20, 176, 290, 92);

        JLabel lblProcRed = new JLabel("Código Reduzido:");
        lblProcRed.setForeground(Color.WHITE);
        lblProcRed.setFont(fonteLabel);
        lblProcRed.setBounds(14, 24, 120, 20);
        jpnlProcCodRed.add(lblProcRed);

        jtxfProcurarCodRed.setBounds(14, 48, 150, 24);
        jpnlProcCodRed.add(jtxfProcurarCodRed);

        jbtnAcharCodigoReduzido.setBounds(174, 48, 95, 24);
        jbtnAcharCodigoReduzido.setFocusable(false);
        jpnlProcCodRed.add(jbtnAcharCodigoReduzido);
        contentPane.add(jpnlProcCodRed);

        JPanel jpnlProcCodContabil = new JPanel(null);
        jpnlProcCodContabil.setBackground(new Color(105, 144, 146));
        jpnlProcCodContabil.setBorder(new TitledBorder(bordaLinha, " Procurar por Código Contábil "));
        jpnlProcCodContabil.setBounds(330, 176, 300, 92);

        JLabel lblProcContabil = new JLabel("Código de Classificação:");
        lblProcContabil.setForeground(Color.WHITE);
        lblProcContabil.setFont(fonteLabel);
        lblProcContabil.setBounds(14, 24, 160, 20);
        jpnlProcCodContabil.add(lblProcContabil);

        jtxfProcurarCodigoContabil.setBounds(14, 48, 165, 24);
        jpnlProcCodContabil.add(jtxfProcurarCodigoContabil);

        jbtnAcharCodigoContabil.setBounds(189, 48, 95, 24);
        jbtnAcharCodigoContabil.setFocusable(false);
        jpnlProcCodContabil.add(jbtnAcharCodigoContabil);
        contentPane.add(jpnlProcCodContabil);

        // ===== Barra de Operações =====
        JPanel jpnlOperacoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 10));
        jpnlOperacoes.setBorder(new TitledBorder(bordaLinha, " Operações "));
        jpnlOperacoes.setBounds(20, 286, 610, 74);

        Font fonteBtn = new Font("Dialog", Font.PLAIN, 12);
        for (JButton b : List.of(jbtnIncluir, jbtnAlterar, jbtnExcluir, jbtnGravar, jbtnCancelar, jbtnVoltar)) {
            b.setFont(fonteBtn);
            b.setFocusable(false);
            jpnlOperacoes.add(b);
        }
        contentPane.add(jpnlOperacoes);

        // ===== Listeners =====
        jbtnInicio.addActionListener(e -> inicio());
        jbtnAnterior.addActionListener(e -> anterior());
        jbtnSeguinte.addActionListener(e -> seguinte());
        jbtnFim.addActionListener(e -> fim());

        jbtnMostrarPlanoContas.addActionListener(e -> mostrarPlanoDeContas());
        jbtnAcharCodigoReduzido.addActionListener(e -> acharCodigoReduzido());
        jbtnAcharCodigoContabil.addActionListener(e -> acharCodigoContabil());
        jtxfProcurarCodRed.addActionListener(e -> acharCodigoReduzido());
        jtxfProcurarCodigoContabil.addActionListener(e -> acharCodigoContabil());

        jbtnIncluir.addActionListener(e -> incluir());
        jbtnAlterar.addActionListener(e -> alterar());
        jbtnExcluir.addActionListener(e -> excluir());
        jbtnGravar.addActionListener(e -> gravar());
        jbtnCancelar.addActionListener(e -> cancelar());
        jbtnVoltar.addActionListener(e -> voltar());

        // Alertas ao clicar em botões bloqueados conforme SKILL.md
        for (JButton b : List.of(
                jbtnIncluir, jbtnAlterar, jbtnExcluir, jbtnVoltar,
                jbtnInicio, jbtnAnterior, jbtnSeguinte, jbtnFim,
                jbtnAcharCodigoReduzido, jbtnAcharCodigoContabil, jbtnMostrarPlanoContas)) {
            registrarAlertaCliqueBloqueado(b, true);
        }
        registrarAlertaCliqueBloqueado(jbtnGravar, false);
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

    private void configurarAtalhosTeclado() {
        JComponent root = getRootPane();
        registrarAtalho(root, KeyEvent.VK_F3,  "excluir",  this::excluir);
        registrarAtalho(root, KeyEvent.VK_F4,  "voltar",   this::voltar);
        registrarAtalho(root, KeyEvent.VK_F5,  "incluir",  this::incluir);
        registrarAtalho(root, KeyEvent.VK_F6,  "alterar",  this::alterar);
        registrarAtalho(root, KeyEvent.VK_F7,  "cancelar", this::cancelar);
        registrarAtalho(root, KeyEvent.VK_F8,  "gravar",   this::gravar);
        registrarAtalho(root, KeyEvent.VK_F12, "focoCod",  () -> jtxfCodClassif.requestFocusInWindow());
    }

    private void registrarAtalho(JComponent root, int keyCode, String nome, Runnable acao) {
        root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(keyCode, 0), nome);
        root.getActionMap().put(nome, new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                acao.run();
            }
        });
    }

    // ==================== Carga e Exibição ====================

    public void carregarPlanoDeContas(int selecionarCodReduzido) {
        try {
            m_dataPC.retrieveDataPCLTD(SQL_CARREGAR_PLANO);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar Plano de Contas do banco H2:\n" + ex.getMessage(),
                    "Erro de Banco de Dados",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        int total = m_dataPC.getRowCount();
        if (total == 0) {
            intPosicao = 0;
            limparCamposCadastro();
        } else {
            if (selecionarCodReduzido > 0) {
                int encontrado = m_dataPC.acharCodRed(String.valueOf(selecionarCodReduzido));
                intPosicao = (encontrado >= 0) ? encontrado : 0;
            } else {
                intPosicao = Math.max(0, Math.min(intPosicao, total - 1));
            }
            preencherCamposComPosicao(intPosicao);
        }

        classificacaoBloqueadaPorFilhos = false;
        aplicarEstado(STATUS_INATIVO);
    }

    private void preencherCamposComPosicao(int pos) {
        PlanContData p = (PlanContData) m_dataPC.getPosicaoAt(pos);
        if (p == null) {
            limparCamposCadastro();
            jlblPosicao.setText("0 registros");
            return;
        }
        jtxfCodRed.setText(String.valueOf(p.getCodigoReduzido()));
        jtxfTipoConta.setText(p.getTipoDeConta());
        jtxfCodClassif.setText(p.getCodigoClassificacao());
        jtxfNomeConta.setText(p.getNomeDaConta());
        jtxfGrau.setText(String.valueOf(uPlanoContas.determinarOGrauDaConta(p.getCodigoClassificacao())));
        jlblPosicao.setText("Conta " + (pos + 1) + " de " + m_dataPC.getRowCount());
    }

    private void atualizarGrauETipoSugerido() {
        if (statusOperacao == STATUS_INATIVO) {
            return;
        }
        String cod = jtxfCodClassif.getText().trim();
        int grau = uPlanoContas.determinarOGrauDaConta(cod);
        jtxfGrau.setText(grau > 0 ? String.valueOf(grau) : "");

        if (statusOperacao == STATUS_INCLUINDO && !cod.isEmpty() && !mascaraVigente.isEmpty()) {
            String sugerido = uParamVar.determinarTipoDeConta(cod);
            if ("R".equals(sugerido) || "S".equals(sugerido) || "A".equals(sugerido)) {
                jtxfTipoConta.setText(sugerido);
            }
        }
    }

    // ==================== Máquina de Estados ====================

    public void incluir() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        posicaoAnterior = intPosicao;
        snapshotCampos = capturarCampos();
        classificacaoBloqueadaPorFilhos = false;

        limparCamposCadastro();
        int proximoCodRed = uPlanoContas.calcularProximoCodigoReduzido();
        jtxfCodRed.setText(String.valueOf(proximoCodRed));
        jtxfGrau.setText("");

        aplicarEstado(STATUS_INCLUINDO);
        jtxfCodClassif.requestFocusInWindow();
    }

    public void alterar() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        if (m_dataPC.getRowCount() == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não há contas cadastradas no Plano de Contas para alterar.",
                    "Plano de Contas",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        PlanContData atual = (PlanContData) m_dataPC.getPosicaoAt(intPosicao);
        int codRed = atual.getCodigoReduzido().intValue();
        String codClassif = atual.getCodigoClassificacao();

        // Trava de Alteração: bloqueia se a conta já foi usada em lancamentos ou Lancamaux
        String bloqueio = uPlanoContas.verificarBloqueioAlteracao(codRed, codClassif);
        if (bloqueio != null) {
            JOptionPane.showMessageDialog(
                    this,
                    bloqueio,
                    "Alteração Bloqueada",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        posicaoAnterior = intPosicao;
        snapshotCampos = capturarCampos();
        // Se for conta Raiz/Sintética com filhas, protege o código de classificação e o tipo
        String tipoNorm = PlanoContasDados.normalizarTipoConta(atual.getTipoDeConta());
        classificacaoBloqueadaPorFilhos =
                ("R".equals(tipoNorm) || "S".equals(tipoNorm)) && uPlanoContas.verSeTemContaFilho(codClassif);

        aplicarEstado(STATUS_ALTERANDO);
        if (classificacaoBloqueadaPorFilhos) {
            jtxfNomeConta.requestFocusInWindow();
        } else {
            jtxfCodClassif.requestFocusInWindow();
        }
    }

    public void excluir() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        if (m_dataPC.getRowCount() == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não há contas cadastradas no Plano de Contas para excluir.",
                    "Plano de Contas",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        PlanContData atual = (PlanContData) m_dataPC.getPosicaoAt(intPosicao);
        if (atual == null) {
            carregarPlanoDeContas(-1);
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível localizar a conta selecionada. A lista foi recarregada do banco H2.",
                    "Plano de Contas",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        int codRed = atual.getCodigoReduzido().intValue();
        String tipo = atual.getTipoDeConta();
        String codClassif = atual.getCodigoClassificacao();
        String nome = atual.getNomeDaConta();

        // Trava de Exclusão: verifica lancamentos, Lancamaux e contas filhas subordinadas
        String bloqueio = uPlanoContas.verificarBloqueioExclusao(codRed, tipo, codClassif);
        if (bloqueio != null) {
            JOptionPane.showMessageDialog(
                    this,
                    bloqueio,
                    "Exclusão Bloqueada",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int confirma = JOptionPane.showConfirmDialog(
                this,
                "Confirma a exclusão da conta?\n\n"
                        + "Código Reduzido: " + codRed + "\n"
                        + "Classificação: " + codClassif + " (" + tipo + ")\n"
                        + "Nome: " + nome,
                "Confirmar Exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        if (confirma != JOptionPane.YES_OPTION) {
            return;
        }

        int resultado = uPlanoContas.excluirConta(codRed, codClassif);
        if (resultado != 0) {
            String detalhe = uPlanoContas.getUltimoErroTecnico();
            String msg = "Erro ao excluir a conta no banco H2:\n"
                    + uPlanoContas.textoDeErro(resultado)
                    + (detalhe == null || detalhe.isBlank() ? "" : "\n\nDetalhe técnico:\n" + detalhe);
            if (resultado == 200) {
                carregarPlanoDeContas(-1);
            }
            JOptionPane.showMessageDialog(
                    this,
                    msg,
                    "Erro ao Excluir",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (intPosicao > 0 && intPosicao >= m_dataPC.getRowCount() - 1) {
            intPosicao--;
        }
        carregarPlanoDeContas(-1);
        JOptionPane.showMessageDialog(
                this,
                "Conta excluída com sucesso!",
                "Plano de Contas",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public void cancelar() {
        if (statusOperacao == STATUS_INATIVO) {
            exibirPopupNenhumaOperacao();
            return;
        }
        intPosicao = posicaoAnterior;
        classificacaoBloqueadaPorFilhos = false;
        restaurarCampos(snapshotCampos);
        aplicarEstado(STATUS_INATIVO);
    }

    public void gravar() {
        if (statusOperacao == STATUS_INATIVO) {
            exibirPopupNenhumaOperacao();
            return;
        }

        int codRed;
        try {
            codRed = Integer.parseInt(jtxfCodRed.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Código Reduzido inválido.",
                    "Validação",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        String tipo = jtxfTipoConta.getText().trim().toUpperCase();
        String codClassif = jtxfCodClassif.getText().trim();
        String nome = jtxfNomeConta.getText().trim();
        jtxfTipoConta.setText(tipo);

        boolean inclusao = (statusOperacao == STATUS_INCLUINDO);

        // Revalida trava de lançamentos antes de efetivar alteração
        if (!inclusao) {
            PlanContData original = (PlanContData) m_dataPC.getPosicaoAt(intPosicao);
            String bloqueio = uPlanoContas.verificarBloqueioAlteracao(
                    codRed, original != null ? original.getCodigoClassificacao() : codClassif);
            if (bloqueio != null) {
                JOptionPane.showMessageDialog(this, bloqueio, "Alteração Bloqueada", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        List<String> erros = uPlanoContas.validarConta(codRed, tipo, codClassif, nome, inclusao);
        if (!erros.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Corrija os seguintes erros antes de gravar:\n\n• " + String.join("\n• ", erros),
                    "Validação - Plano de Contas",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int resultado = inclusao
                ? uPlanoContas.incluirConta(codRed, tipo, codClassif, nome)
                : uPlanoContas.alterarConta(codRed, tipo, codClassif, nome);

        if (resultado != 0) {
            String detalhe = uPlanoContas.getUltimoErroTecnico();
            String msg = "Não foi possível gravar a conta no banco H2:\n"
                    + uPlanoContas.textoDeErro(resultado)
                    + (detalhe == null || detalhe.isBlank() ? "" : "\n\nDetalhe técnico:\n" + detalhe);
            JOptionPane.showMessageDialog(
                    this,
                    msg,
                    "Erro ao Gravar",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        carregarPlanoDeContas(codRed);
        JOptionPane.showMessageDialog(
                this,
                inclusao ? "Conta incluída com sucesso!" : "Conta alterada com sucesso!",
                "Plano de Contas",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public void voltar() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        dispose();
    }

    // ==================== Navegação e Pesquisa ====================

    public void inicio() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        if (m_dataPC.getRowCount() == 0) {
            return;
        }
        intPosicao = 0;
        preencherCamposComPosicao(intPosicao);
    }

    public void anterior() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        if (m_dataPC.getRowCount() == 0) {
            return;
        }
        if (intPosicao > 0) {
            intPosicao--;
        }
        preencherCamposComPosicao(intPosicao);
    }

    public void seguinte() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        int total = m_dataPC.getRowCount();
        if (total == 0) {
            return;
        }
        if (intPosicao < total - 1) {
            intPosicao++;
        }
        preencherCamposComPosicao(intPosicao);
    }

    public void fim() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        int total = m_dataPC.getRowCount();
        if (total == 0) {
            return;
        }
        intPosicao = total - 1;
        preencherCamposComPosicao(intPosicao);
    }

    public void acharCodigoReduzido() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        String texto = jtxfProcurarCodRed.getText().trim();
        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Informe um Código Reduzido para pesquisar.",
                    "Pesquisa",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        int idx = m_dataPC.acharCodRed(texto);
        if (idx < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Código Reduzido '" + texto + "' não encontrado no Plano de Contas.",
                    "Pesquisa",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
        intPosicao = idx;
        preencherCamposComPosicao(intPosicao);
    }

    public void acharCodigoContabil() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        String texto = jtxfProcurarCodigoContabil.getText().trim();
        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Informe um Código de Classificação (Contábil) para pesquisar.",
                    "Pesquisa",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        int idx = m_dataPC.acharCodContabil(texto);
        if (idx < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Código de Classificação '" + texto + "' não encontrado no Plano de Contas.",
                    "Pesquisa",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
        intPosicao = idx;
        preencherCamposComPosicao(intPosicao);
    }

    public void mostrarPlanoDeContas() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        new MostrarPlanoDeContasGui(PlanoDeContasGui.this, "Mostrar Plano de Contas", "Versao JDialog");
    }

    // ==================== Controle Visual da Máquina de Estados ====================

    private void aplicarEstado(int novoStatus) {
        this.statusOperacao = novoStatus;
        boolean emOperacao = (novoStatus != STATUS_INATIVO);
        boolean temRegistros = m_dataPC.getRowCount() > 0;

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

        boolean tipoClassifEditavel = emOperacao && !classificacaoBloqueadaPorFilhos;
        configurarCampo(jtxfTipoConta, tipoClassifEditavel, emOperacao && classificacaoBloqueadaPorFilhos);
        configurarCampo(jtxfCodClassif, tipoClassifEditavel, emOperacao && classificacaoBloqueadaPorFilhos);
        configurarCampo(jtxfNomeConta, emOperacao, false);

        // Campos de pesquisa ativos somente em INATIVO
        jtxfProcurarCodRed.setEditable(!emOperacao);
        jtxfProcurarCodigoContabil.setEditable(!emOperacao);

        // Botões de navegação e pesquisa bloqueados durante inclusão/alteração
        boolean navegarAtivo = !emOperacao && temRegistros;
        jbtnInicio.setEnabled(navegarAtivo);
        jbtnAnterior.setEnabled(navegarAtivo);
        jbtnSeguinte.setEnabled(navegarAtivo);
        jbtnFim.setEnabled(navegarAtivo);
        jbtnAcharCodigoReduzido.setEnabled(navegarAtivo);
        jbtnAcharCodigoContabil.setEnabled(navegarAtivo);
        jbtnMostrarPlanoContas.setEnabled(!emOperacao);

        // Botões de operação conforme máquina de estados
        jbtnIncluir.setEnabled(!emOperacao);
        jbtnAlterar.setEnabled(!emOperacao && temRegistros);
        jbtnExcluir.setEnabled(!emOperacao && temRegistros);
        jbtnGravar.setEnabled(emOperacao);
        jbtnCancelar.setEnabled(emOperacao);
        jbtnVoltar.setEnabled(!emOperacao);

        if (!temRegistros && !emOperacao) {
            jlblPosicao.setText("0 registros");
        }
    }

    private void configurarCampo(JTextField campo, boolean editavel, boolean bloqueioEstrutural) {
        campo.setEditable(editavel);
        if (editavel) {
            campo.setBackground(COR_EDITAVEL);
        } else if (bloqueioEstrutural) {
            campo.setBackground(COR_IMUTAVEL);
        } else {
            campo.setBackground(COR_INATIVO);
        }
    }

    private String[] capturarCampos() {
        return new String[] {
            jtxfCodRed.getText(),
            jtxfTipoConta.getText(),
            jtxfCodClassif.getText(),
            jtxfNomeConta.getText(),
            jtxfGrau.getText()
        };
    }

    private void restaurarCampos(String[] valores) {
        if (valores == null || valores.length < 5) {
            return;
        }
        jtxfCodRed.setText(valores[0]);
        jtxfTipoConta.setText(valores[1]);
        jtxfCodClassif.setText(valores[2]);
        jtxfNomeConta.setText(valores[3]);
        jtxfGrau.setText(valores[4]);
    }

    private void limparCamposCadastro() {
        jtxfCodRed.setText("");
        jtxfTipoConta.setText("");
        jtxfCodClassif.setText("");
        jtxfNomeConta.setText("");
        jtxfGrau.setText("");
    }

    private void exibirPopupOperacaoEmCurso() {
        JOptionPane.showMessageDialog(
                this,
                "Há uma operação em curso.\nÉ necessário Gravar ou Cancelar antes de continuar ou sair.",
                "Operação em Curso",
                JOptionPane.WARNING_MESSAGE
        );
    }

    private void exibirPopupNenhumaOperacao() {
        JOptionPane.showMessageDialog(
                this,
                "Nenhuma operação está em curso.\nClique em Incluir ou Alterar antes de gravar.",
                "Aviso",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> {
            JFrame owner = new JFrame("Teste Plano de Contas");
            owner.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            new PlanoDeContasGui(owner, "Plano de Contas", "Java 17 + H2");
            owner.dispose();
            System.exit(0);
        });
    }
}
