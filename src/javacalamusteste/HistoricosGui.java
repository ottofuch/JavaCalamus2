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
import java.sql.Connection;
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
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

/**
 * Módulo de Cadastro e Manutenção de Históricos Contábeis (tabela historicos) no H2.
 * Interface 100% em Java Swing puro (sem .form), Java 17 LTS.
 *
 * Máquina de Estados padrão:
 *   0 = INATIVO   (navegação/consulta - fundo ciano)
 *   1 = INCLUINDO (novo registro      - fundo verde)
 *   2 = ALTERANDO (edição existente   - fundo amarelo)
 */
public class HistoricosGui extends JDialog {

    public static final int STATUS_INATIVO   = 0;
    public static final int STATUS_INCLUINDO = 1;
    public static final int STATUS_ALTERANDO = 2;

    private static final Color COR_INATIVO   = Color.CYAN;
    private static final Color COR_INCLUINDO = Color.GREEN;
    private static final Color COR_ALTERANDO = Color.YELLOW;
    private static final Color COR_EDITAVEL  = Color.WHITE;
    private static final Color COR_CODIGO    = Color.ORANGE;

    private static final String SQL_CARREGAR_HISTORICOS =
            "SELECT codigohistorico, textohistorico FROM historicos ORDER BY codigohistorico";

    final HistoricosTableData m_HistoricosData = new HistoricosTableData();
    private final UHistoricos uHistoricos = new UHistoricos();

    int statusOperacao = STATUS_INATIVO;
    int intPosicao = 0;
    private int posicaoAnterior = 0;
    private String[] snapshotCampos = new String[2];

    // Campos de cadastro
    final JTextField jtxfCodigoHistorico  = new JTextField();
    final JTextField jtxfTextoDoHistorico = new JTextField();

    // Campos de pesquisa rápida
    final JTextField jtxfProcurarCodigo = new JTextField();
    final JTextField jtxfProcurarTexto  = new JTextField();

    // Painel de status e posição
    final JPanel jpnlStatus = new JPanel();
    final JLabel jlblStatus = new JLabel();
    final JLabel jlblPosicao = new JLabel();

    // Botões de navegação
    final JButton jbtnInicio   = new JButton("<<");
    final JButton jbtnAnterior = new JButton("<");
    final JButton jbtnSeguinte = new JButton(">");
    final JButton jbtnFim      = new JButton(">>");

    // Botões de pesquisa e consulta
    final JButton jbtnMostrarHistoricos = new JButton("Mostrar Históricos (F10)");
    final JButton jbtnAcharCodigo       = new JButton("Achar");
    final JButton jbtnAcharTexto        = new JButton("Achar");

    // Botões de operações
    final JButton jbtnIncluir  = new JButton("Incluir (F5)");
    final JButton jbtnAlterar  = new JButton("Alterar (F6)");
    final JButton jbtnExcluir  = new JButton("Excluir (F3)");
    final JButton jbtnGravar   = new JButton("Gravar (F8)");
    final JButton jbtnCancelar = new JButton("Cancelar (F7)");
    final JButton jbtnVoltar   = new JButton("Voltar (F4)");

    // ==================== Construtores ====================

    public HistoricosGui(Frame f, String title, String message) {
        this(f, title, true);
    }

    public HistoricosGui(Frame f, String title, String message, Connection con) {
        this(f, title, true);
    }

    public HistoricosGui(JDialog f, String title, String message) {
        super(f, title, true);
        inicializar(true);
    }

    public HistoricosGui(JDialog f, String title, String message, Connection con) {
        super(f, title, true);
        inicializar(true);
    }

    /**
     * Construtor interno para testes automatizados sem bloqueio modal.
     */
    HistoricosGui(Frame f, String title, boolean exibirAutomaticamente) {
        super(f, title, true);
        inicializar(exibirAutomaticamente);
    }

    private void inicializar(boolean exibirAutomaticamente) {
        montarInterface();
        carregarHistoricos(-1);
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
        setTitle("Calamus 2 - Históricos Contábeis (Java 17 + H2)");
        setSize(new Dimension(650, 410));
        setResizable(false);
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((screen.width - getWidth()) / 2, (screen.height - getHeight()) / 2);

        JPanel contentPane = new JPanel(null);
        setContentPane(contentPane);

        Font fonteLabel = new Font("Dialog", Font.PLAIN, 12);
        Font fonteDica  = new Font("Dialog", Font.ITALIC, 11);
        Border bordaLinha = BorderFactory.createLineBorder(Color.DARK_GRAY, 1);

        // ===== Linha 1: Código do Histórico + Status + Mostrar Históricos =====
        JLabel lblCodigo = new JLabel("Código do Histórico:");
        lblCodigo.setFont(fonteLabel);
        lblCodigo.setBounds(22, 24, 130, 22);
        contentPane.add(lblCodigo);

        jtxfCodigoHistorico.setBounds(155, 24, 65, 22);
        jtxfCodigoHistorico.setEditable(false);
        jtxfCodigoHistorico.setBackground(COR_CODIGO);
        jtxfCodigoHistorico.setHorizontalAlignment(SwingConstants.RIGHT);
        jtxfCodigoHistorico.setFocusable(false);
        contentPane.add(jtxfCodigoHistorico);

        jpnlStatus.setLayout(new BorderLayout());
        jpnlStatus.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        jpnlStatus.setBounds(new Rectangle(236, 16, 155, 42));
        jlblStatus.setFont(new Font("Dialog", Font.BOLD, 16));
        jlblStatus.setHorizontalAlignment(SwingConstants.CENTER);
        jpnlStatus.add(jlblStatus, BorderLayout.CENTER);
        contentPane.add(jpnlStatus);

        jbtnMostrarHistoricos.setFont(new Font("Dialog", Font.PLAIN, 12));
        jbtnMostrarHistoricos.setBounds(408, 22, 212, 28);
        jbtnMostrarHistoricos.setFocusable(false);
        contentPane.add(jbtnMostrarHistoricos);

        // ===== Linha 2: Texto do Histórico =====
        JLabel lblTexto = new JLabel("Texto do Histórico:");
        lblTexto.setFont(fonteLabel);
        lblTexto.setBounds(22, 74, 130, 22);
        contentPane.add(lblTexto);

        jtxfTextoDoHistorico.setBounds(155, 74, 465, 22);
        jtxfTextoDoHistorico.setToolTipText("Obrigatório, único e com no máximo 40 caracteres");
        contentPane.add(jtxfTextoDoHistorico);

        JLabel lblDicaTexto = new JLabel("Obrigatório, máximo 40 caracteres (não permite textos duplicados).");
        lblDicaTexto.setFont(fonteDica);
        lblDicaTexto.setForeground(Color.DARK_GRAY);
        lblDicaTexto.setBounds(155, 98, 360, 18);
        contentPane.add(lblDicaTexto);

        jlblPosicao.setFont(fonteDica);
        jlblPosicao.setHorizontalAlignment(SwingConstants.RIGHT);
        jlblPosicao.setBounds(490, 98, 130, 18);
        contentPane.add(jlblPosicao);

        // ===== Navegação (<< < > >>) =====
        JPanel jpnlNavegar = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 7));
        jpnlNavegar.setBackground(Color.LIGHT_GRAY);
        jpnlNavegar.setBorder(bordaLinha);
        jpnlNavegar.setBounds(22, 128, 240, 44);
        for (JButton b : List.of(jbtnInicio, jbtnAnterior, jbtnSeguinte, jbtnFim)) {
            b.setFont(new Font("Dialog", Font.BOLD, 11));
            b.setPreferredSize(new Dimension(50, 26));
            b.setFocusable(false);
            jpnlNavegar.add(b);
        }
        contentPane.add(jpnlNavegar);

        // ===== Pesquisa Rápida por Código e por Texto =====
        JPanel jpnlProcCodigo = new JPanel(null);
        jpnlProcCodigo.setBackground(new Color(105, 144, 146));
        jpnlProcCodigo.setBorder(new TitledBorder(bordaLinha, " Procurar por Código "));
        jpnlProcCodigo.setBounds(22, 182, 240, 74);

        jtxfProcurarCodigo.setBounds(12, 30, 120, 24);
        jtxfProcurarCodigo.setToolTipText("Digite o código numérico do histórico");
        jpnlProcCodigo.add(jtxfProcurarCodigo);

        jbtnAcharCodigo.setBounds(142, 30, 84, 24);
        jbtnAcharCodigo.setFocusable(false);
        jpnlProcCodigo.add(jbtnAcharCodigo);
        contentPane.add(jpnlProcCodigo);

        JPanel jpnlProcTexto = new JPanel(null);
        jpnlProcTexto.setBackground(new Color(105, 144, 146));
        jpnlProcTexto.setBorder(new TitledBorder(bordaLinha, " Procurar por Texto do Histórico "));
        jpnlProcTexto.setBounds(280, 128, 340, 128);

        JLabel lblProcTexto = new JLabel("Trecho do texto:");
        lblProcTexto.setForeground(Color.WHITE);
        lblProcTexto.setFont(fonteLabel);
        lblProcTexto.setBounds(14, 28, 180, 20);
        jpnlProcTexto.add(lblProcTexto);

        jtxfProcurarTexto.setBounds(14, 54, 215, 24);
        jtxfProcurarTexto.setToolTipText("Busca parcial ignorando maiúsculas/minúsculas");
        jpnlProcTexto.add(jtxfProcurarTexto);

        jbtnAcharTexto.setBounds(240, 54, 84, 24);
        jbtnAcharTexto.setFocusable(false);
        jpnlProcTexto.add(jbtnAcharTexto);

        JLabel lblDicaBusca = new JLabel("Clique novamente em Achar para próxima ocorrência.");
        lblDicaBusca.setForeground(Color.WHITE);
        lblDicaBusca.setFont(fonteDica);
        lblDicaBusca.setBounds(14, 88, 310, 18);
        jpnlProcTexto.add(lblDicaBusca);
        contentPane.add(jpnlProcTexto);

        // ===== Barra de Operações =====
        JPanel jpnlOperacoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 10));
        jpnlOperacoes.setBackground(new Color(158, 164, 0));
        jpnlOperacoes.setBorder(new TitledBorder(BorderFactory.createLineBorder(Color.BLACK, 2), " Operações "));
        jpnlOperacoes.setBounds(22, 272, 598, 76);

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

        jbtnMostrarHistoricos.addActionListener(e -> mostrarHistoricos());
        jbtnAcharCodigo.addActionListener(e -> acharPorCodigo());
        jbtnAcharTexto.addActionListener(e -> acharPorTexto());
        jtxfProcurarCodigo.addActionListener(e -> acharPorCodigo());
        jtxfProcurarTexto.addActionListener(e -> acharPorTexto());

        jbtnIncluir.addActionListener(e -> incluir());
        jbtnAlterar.addActionListener(e -> alterar());
        jbtnExcluir.addActionListener(e -> excluir());
        jbtnGravar.addActionListener(e -> gravar());
        jbtnCancelar.addActionListener(e -> cancelar());
        jbtnVoltar.addActionListener(e -> voltar());

        for (JButton b : List.of(
                jbtnIncluir, jbtnAlterar, jbtnExcluir, jbtnVoltar,
                jbtnInicio, jbtnAnterior, jbtnSeguinte, jbtnFim,
                jbtnAcharCodigo, jbtnAcharTexto, jbtnMostrarHistoricos)) {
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
        registrarAtalho(root, KeyEvent.VK_F10, "mostrar",  this::mostrarHistoricos);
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

    public void carregarHistoricos(int selecionarCodHistorico) {
        try {
            m_HistoricosData.retrieveDataHistoricosLTD(SQL_CARREGAR_HISTORICOS);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar Históricos do banco H2:\n" + ex.getMessage(),
                    "Erro de Banco de Dados",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        int total = m_HistoricosData.getRowCount();
        if (total == 0) {
            intPosicao = 0;
            limparCamposCadastro();
        } else {
            if (selecionarCodHistorico > 0) {
                int encontrado = m_HistoricosData.acharCodigoHistorico(String.valueOf(selecionarCodHistorico));
                intPosicao = (encontrado >= 0) ? encontrado : 0;
            } else {
                intPosicao = Math.max(0, Math.min(intPosicao, total - 1));
            }
            preencherCamposComPosicao(intPosicao);
        }

        aplicarEstado(STATUS_INATIVO);
    }

    private void preencherCamposComPosicao(int pos) {
        HistoricosData h = (HistoricosData) m_HistoricosData.getPosicaoAt(pos);
        if (h == null) {
            limparCamposCadastro();
            jlblPosicao.setText("0 registros");
            return;
        }
        jtxfCodigoHistorico.setText(String.valueOf(h.getCodigoHistorico()));
        jtxfTextoDoHistorico.setText(h.getTextoHistorico());
        jlblPosicao.setText("Registro " + (pos + 1) + " de " + m_HistoricosData.getRowCount());
    }

    // ==================== Máquina de Estados ====================

    public void incluir() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        posicaoAnterior = intPosicao;
        snapshotCampos = capturarCampos();

        limparCamposCadastro();
        int proximoCodigo = uHistoricos.calcularProximoCodigoHistorico();
        jtxfCodigoHistorico.setText(String.valueOf(proximoCodigo));

        aplicarEstado(STATUS_INCLUINDO);
        jtxfTextoDoHistorico.requestFocusInWindow();
    }

    public void alterar() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        if (m_HistoricosData.getRowCount() == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não há históricos cadastrados para alterar.",
                    "Históricos",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        HistoricosData atual = (HistoricosData) m_HistoricosData.getPosicaoAt(intPosicao);
        int codHist = atual.getCodigoHistorico().intValue();

        // Trava de Alteração: bloqueia se já usado em lancamentos ou Lancamaux
        String bloqueio = uHistoricos.verificarBloqueioAlteracao(codHist);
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
        aplicarEstado(STATUS_ALTERANDO);
        jtxfTextoDoHistorico.requestFocusInWindow();
    }

    public void excluir() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        if (m_HistoricosData.getRowCount() == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não há históricos cadastrados para excluir.",
                    "Históricos",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        HistoricosData atual = (HistoricosData) m_HistoricosData.getPosicaoAt(intPosicao);
        int codHist = atual.getCodigoHistorico().intValue();
        String texto = atual.getTextoHistorico();

        // Trava de Exclusão: bloqueia se já usado em lancamentos ou Lancamaux
        String bloqueio = uHistoricos.verificarBloqueioExclusao(codHist);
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
                "Confirma a exclusão do histórico?\n\n"
                        + "Código: " + codHist + "\n"
                        + "Texto: " + texto,
                "Confirmar Exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        if (confirma != JOptionPane.YES_OPTION) {
            return;
        }

        int resultado = uHistoricos.excluirHistorico(codHist);
        if (resultado != 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao excluir o histórico no banco H2:\n" + uHistoricos.textoDeErro(resultado),
                    "Erro ao Excluir",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (intPosicao > 0 && intPosicao >= m_HistoricosData.getRowCount() - 1) {
            intPosicao--;
        }
        carregarHistoricos(-1);
        JOptionPane.showMessageDialog(
                this,
                "Histórico excluído com sucesso!",
                "Históricos",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public void cancelar() {
        if (statusOperacao == STATUS_INATIVO) {
            exibirPopupNenhumaOperacao();
            return;
        }
        intPosicao = posicaoAnterior;
        restaurarCampos(snapshotCampos);
        aplicarEstado(STATUS_INATIVO);
    }

    public void gravar() {
        if (statusOperacao == STATUS_INATIVO) {
            exibirPopupNenhumaOperacao();
            return;
        }

        int codHist;
        try {
            codHist = Integer.parseInt(jtxfCodigoHistorico.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Código do Histórico inválido.",
                    "Validação",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        String texto = jtxfTextoDoHistorico.getText().trim();
        boolean inclusao = (statusOperacao == STATUS_INCLUINDO);

        // Revalida trava de lançamentos antes de efetivar alteração
        if (!inclusao) {
            String bloqueio = uHistoricos.verificarBloqueioAlteracao(codHist);
            if (bloqueio != null) {
                JOptionPane.showMessageDialog(
                        this,
                        bloqueio,
                        "Alteração Bloqueada",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }
        }

        List<String> erros = uHistoricos.validarHistorico(codHist, texto, inclusao);
        if (!erros.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Corrija os seguintes erros antes de gravar:\n\n• " + String.join("\n• ", erros),
                    "Validação - Históricos",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int resultado = inclusao
                ? uHistoricos.incluirHistorico(codHist, texto)
                : uHistoricos.alterarHistorico(codHist, texto);

        if (resultado != 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível gravar o histórico no banco H2:\n" + uHistoricos.textoDeErro(resultado),
                    "Erro ao Gravar",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        carregarHistoricos(codHist);
        JOptionPane.showMessageDialog(
                this,
                inclusao ? "Histórico incluído com sucesso!" : "Histórico alterado com sucesso!",
                "Históricos",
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
        if (m_HistoricosData.getRowCount() == 0) {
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
        if (m_HistoricosData.getRowCount() == 0) {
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
        int total = m_HistoricosData.getRowCount();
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
        int total = m_HistoricosData.getRowCount();
        if (total == 0) {
            return;
        }
        intPosicao = total - 1;
        preencherCamposComPosicao(intPosicao);
    }

    public void acharPorCodigo() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        String texto = jtxfProcurarCodigo.getText().trim();
        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Informe um Código do Histórico para pesquisar.",
                    "Pesquisa",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        int idx = m_HistoricosData.acharCodigoHistorico(texto);
        if (idx < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Histórico com código '" + texto + "' não encontrado.",
                    "Pesquisa",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
        intPosicao = idx;
        preencherCamposComPosicao(intPosicao);
    }

    public void acharPorTexto() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        String termo = jtxfProcurarTexto.getText().trim();
        if (termo.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Informe um trecho do Texto do Histórico para pesquisar.",
                    "Pesquisa",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        int total = m_HistoricosData.getRowCount();
        int proximoInicio = (total > 0) ? ((intPosicao + 1) % total) : 0;
        int idx = m_HistoricosData.acharTextoHistorico(termo, proximoInicio);
        if (idx < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Nenhum histórico encontrado contendo '" + termo + "'.",
                    "Pesquisa",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
        intPosicao = idx;
        preencherCamposComPosicao(intPosicao);
    }

    public void mostrarHistoricos() {
        if (statusOperacao != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        new MostrarHistoricosGui(HistoricosGui.this, "Mostrar Históricos", "Versao JDialog");
    }

    // ==================== Controle Visual da Máquina de Estados ====================

    private void aplicarEstado(int novoStatus) {
        this.statusOperacao = novoStatus;
        boolean emOperacao = (novoStatus != STATUS_INATIVO);
        boolean temRegistros = m_HistoricosData.getRowCount() > 0;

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

        jtxfTextoDoHistorico.setEditable(emOperacao);
        jtxfTextoDoHistorico.setBackground(emOperacao ? COR_EDITAVEL : COR_INATIVO);

        jtxfProcurarCodigo.setEditable(!emOperacao);
        jtxfProcurarTexto.setEditable(!emOperacao);

        boolean navegarAtivo = !emOperacao && temRegistros;
        jbtnInicio.setEnabled(navegarAtivo);
        jbtnAnterior.setEnabled(navegarAtivo);
        jbtnSeguinte.setEnabled(navegarAtivo);
        jbtnFim.setEnabled(navegarAtivo);
        jbtnAcharCodigo.setEnabled(navegarAtivo);
        jbtnAcharTexto.setEnabled(navegarAtivo);
        jbtnMostrarHistoricos.setEnabled(!emOperacao);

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

    private String[] capturarCampos() {
        return new String[] {
            jtxfCodigoHistorico.getText(),
            jtxfTextoDoHistorico.getText()
        };
    }

    private void restaurarCampos(String[] valores) {
        if (valores == null || valores.length < 2) {
            return;
        }
        jtxfCodigoHistorico.setText(valores[0]);
        jtxfTextoDoHistorico.setText(valores[1]);
    }

    private void limparCamposCadastro() {
        jtxfCodigoHistorico.setText("");
        jtxfTextoDoHistorico.setText("");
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
            JFrame owner = new JFrame("Teste Históricos");
            owner.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            new HistoricosGui(owner, "Históricos", "Java 17 + H2");
            owner.dispose();
            System.exit(0);
        });
    }
}
