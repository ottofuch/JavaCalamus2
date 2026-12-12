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
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.Border;

/**
 * Módulo de Parâmetros (Parâmetros Fixos e Parâmetros Variáveis) do Calamus 2.
 * Implementado 100% em Java Swing puro (sem .form), Java 17 LTS e banco H2 via SelectApp.
 *
 * Máquina de Estados padrão em cada aba:
 *   0 = INATIVO   (navegação/consulta - fundo ciano)
 *   1 = INCLUINDO (novo registro      - fundo verde)
 *   2 = ALTERANDO (edição existente   - fundo amarelo)
 */
public class ParametrosGui extends JDialog {

    public static final int STATUS_INATIVO   = 0;
    public static final int STATUS_INCLUINDO = 1;
    public static final int STATUS_ALTERANDO = 2;

    private static final Color COR_INATIVO   = Color.CYAN;
    private static final Color COR_INCLUINDO = Color.GREEN;
    private static final Color COR_ALTERANDO = Color.YELLOW;
    private static final Color COR_EDITAVEL  = Color.WHITE;
    private static final Color COR_IMUTAVEL  = new Color(224, 224, 224);

    private static final int ABA_FIXOS     = 0;
    private static final int ABA_VARIAVEIS = 1;

    private final UParamFix uParamFix = new UParamFix();
    private final UParamVar uParamVar = new UParamVar();
    final ParamFixosTableData m_ParamFixData = new ParamFixosTableData();
    final ParamVariaveisTableData m_ParamVarData = new ParamVariaveisTableData();

    // Controle de abas
    final JTabbedPane tabbedPane = new JTabbedPane();
    private int abaAtual = ABA_FIXOS;
    private boolean ignorarEventoAba = false;

    // ==================== Componentes: Aba Parâmetros Fixos ====================
    int statusOperacaoFixos = STATUS_INATIVO;
    private boolean existeRegistroFixos = false;
    private String[] snapshotFixos = new String[9];

    final JTextField jtxfEmpresa            = new JTextField();
    final JTextField jtxfEndereco           = new JTextField();
    final JTextField jtxfCEP                = new JTextField();
    final JTextField jtxfCidade             = new JTextField();
    final JTextField jtxfEstado             = new JTextField();
    final JTextField jtxfCNPJ               = new JTextField();
    final JTextField jtxfInscricaoEstadual  = new JTextField();
    final JTextField jtxfInscricaoMunicipal = new JTextField();
    final JTextField jtxfJuntaComercial     = new JTextField();

    final JPanel jpnlStatusFixos = new JPanel();
    final JLabel jlblStatusFixos = new JLabel();

    final JButton jbtnIncluirFixos  = new JButton("Incluir");
    final JButton jbtnAlterarFixos  = new JButton("Alterar");
    final JButton jbtnGravarFixos   = new JButton("Gravar (F8)");
    final JButton jbtnCancelarFixos = new JButton("Cancelar (F7)");
    final JButton jbtnVoltarFixos   = new JButton("Voltar (F4)");

    // ==================== Componentes: Aba Parâmetros Variáveis ====================
    int statusOperacaoVar = STATUS_INATIVO;
    private boolean existeRegistroVar = false;
    private boolean mascaraDesbloqueadaParaEdicao = false;
    private String mascaraOriginalBanco = "";
    private String[] snapshotVar = new String[3];

    final JTextField jtxfMascara       = new JTextField();
    final JTextField jtxfPeriodoInicio = new JTextField();
    final JTextField jtxfPeriodoFim    = new JTextField();
    final JButton jbtnDesbloquearMascara = new JButton("Desbloquear Máscara (Início de Exercício)");

    final JPanel jpnlStatusVar = new JPanel();
    final JLabel jlblStatusVar = new JLabel();

    final JButton jbtnIncluirVar  = new JButton("Incluir");
    final JButton jbtnAlterarVar  = new JButton("Alterar");
    final JButton jbtnGravarVar   = new JButton("Gravar (F8)");
    final JButton jbtnCancelarVar = new JButton("Cancelar (F7)");
    final JButton jbtnVoltarVar   = new JButton("Voltar (F4)");

    // ==================== Construtores ====================

    public ParametrosGui(Frame f, String title, String message) {
        this(f, title, true);
    }

    public ParametrosGui(Frame f, String title, String message, Connection con) {
        this(f, title, true);
    }

    public ParametrosGui(JDialog f, String title, String message, Connection con) {
        super(f, title, true);
        inicializarDialogo(true);
    }

    public ParametrosGui(JDialog f, String title, String message) {
        super(f, title, true);
        inicializarDialogo(true);
    }

    /**
     * Construtor interno que permite instanciar a tela sem exibir modalmente (útil para testes).
     */
    ParametrosGui(Frame f, String title, boolean exibirAutomaticamente) {
        super(f, title, true);
        inicializarDialogo(exibirAutomaticamente);
    }

    private void inicializarDialogo(boolean exibirAutomaticamente) {
        montarInterface();
        carregarParametrosFixos();
        carregarParametrosVariaveis();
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
        setTitle("Calamus 2 - Parâmetros Fixos e Variáveis");
        setSize(new Dimension(690, 470));
        setResizable(false);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((screenSize.width - getWidth()) / 2, (screenSize.height - getHeight()) / 2);

        tabbedPane.addTab("Parâmetros Fixos", criarPainelParametrosFixos());
        tabbedPane.addTab("Parâmetros Variáveis", criarPainelParametrosVariaveis());

        tabbedPane.addChangeListener(e -> {
            if (ignorarEventoAba) {
                return;
            }
            int novaAba = tabbedPane.getSelectedIndex();
            if (novaAba != abaAtual && haOperacaoEmCurso()) {
                ignorarEventoAba = true;
                tabbedPane.setSelectedIndex(abaAtual);
                ignorarEventoAba = false;
                exibirPopupOperacaoEmCurso();
                return;
            }
            abaAtual = novaAba;
        });

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel criarPainelParametrosFixos() {
        JPanel painel = new JPanel(null);
        Font fonteLabel = new Font("Dialog", Font.PLAIN, 12);
        Font fonteDica = new Font("Dialog", Font.ITALIC, 11);
        Border bordaLinha = BorderFactory.createLineBorder(Color.DARK_GRAY, 1);

        adicionarCampo(painel, "Empresa *:", jtxfEmpresa, fonteLabel, 24, 20, 145, 480);
        jtxfEmpresa.setToolTipText("Obrigatório — razão social da empresa (até 40 caracteres)");

        adicionarCampo(painel, "Endereço *:", jtxfEndereco, fonteLabel, 24, 50, 145, 480);
        jtxfEndereco.setToolTipText("Obrigatório — logradouro e número (até 40 caracteres)");

        adicionarCampo(painel, "CEP *:", jtxfCEP, fonteLabel, 24, 80, 145, 110);
        jtxfCEP.setToolTipText("Obrigatório — formato xxxxx-xxx");
        JLabel lblDicaCep = new JLabel("Formato: xxxxx-xxx");
        lblDicaCep.setFont(fonteDica);
        lblDicaCep.setForeground(Color.DARK_GRAY);
        lblDicaCep.setBounds(290, 80, 180, 22);
        painel.add(lblDicaCep);

        adicionarCampo(painel, "Cidade *:", jtxfCidade, fonteLabel, 24, 110, 145, 290);
        jtxfCidade.setToolTipText("Obrigatório — até 30 caracteres");

        adicionarCampo(painel, "Estado (UF) *:", jtxfEstado, fonteLabel, 24, 140, 145, 50);
        jtxfEstado.setToolTipText("Obrigatório — 2 letras maiúsculas (UF brasileira válida)");
        JLabel lblDicaUf = new JLabel("2 letras maiúsculas (ex.: RJ, SP)");
        lblDicaUf.setFont(fonteDica);
        lblDicaUf.setForeground(Color.DARK_GRAY);
        lblDicaUf.setBounds(230, 140, 220, 22);
        painel.add(lblDicaUf);

        adicionarCampo(painel, "CNPJ (CGC) *:", jtxfCNPJ, fonteLabel, 24, 170, 145, 190);
        jtxfCNPJ.setToolTipText("Obrigatório — XX.XXX.XXX/XXXX-XX (numérico ou alfanumérico). Imutável após gravado.");

        adicionarCampo(painel, "Inscrição Estadual:", jtxfInscricaoEstadual, fonteLabel, 24, 200, 145, 190);
        jtxfInscricaoEstadual.setToolTipText("Opcional — preenchimento livre (até 20 caracteres)");

        adicionarCampo(painel, "Inscrição Municipal:", jtxfInscricaoMunicipal, fonteLabel, 24, 230, 145, 190);
        jtxfInscricaoMunicipal.setToolTipText("Opcional — preenchimento livre (até 20 caracteres)");

        adicionarCampo(painel, "Junta Comercial:", jtxfJuntaComercial, fonteLabel, 24, 260, 145, 290);
        jtxfJuntaComercial.setToolTipText("Opcional — Junta Comercial, RCPJ, Cartório ou OAB (até 30 caracteres)");

        JLabel lblLegenda = new JLabel("* Campos obrigatórios. O CNPJ (CGC) torna-se imutável após a primeira gravação.");
        lblLegenda.setFont(fonteDica);
        lblLegenda.setForeground(Color.DARK_GRAY);
        lblLegenda.setBounds(24, 294, 580, 20);
        painel.add(lblLegenda);

        // Painel de Status colorido (preservando padrão legado)
        jpnlStatusFixos.setLayout(new BorderLayout());
        jpnlStatusFixos.setBorder(bordaLinha);
        jpnlStatusFixos.setBounds(new Rectangle(410, 168, 235, 56));
        jlblStatusFixos.setFont(new Font("Dialog", Font.BOLD, 18));
        jlblStatusFixos.setHorizontalAlignment(SwingConstants.CENTER);
        jpnlStatusFixos.add(jlblStatusFixos, BorderLayout.CENTER);
        painel.add(jpnlStatusFixos);

        // Barra de botões
        JPanel barraBotoes = criarBarraBotoes(
                bordaLinha,
                jbtnIncluirFixos, jbtnAlterarFixos, jbtnGravarFixos, jbtnCancelarFixos, jbtnVoltarFixos);
        barraBotoes.setBounds(24, 330, 621, 46);
        painel.add(barraBotoes);

        // Listeners
        jbtnIncluirFixos.addActionListener(e -> iniciarInclusaoFixos());
        jbtnAlterarFixos.addActionListener(e -> iniciarAlteracaoFixos());
        jbtnGravarFixos.addActionListener(e -> gravarFixos());
        jbtnCancelarFixos.addActionListener(e -> cancelarFixos());
        jbtnVoltarFixos.addActionListener(e -> voltar());

        registrarAlertaCliqueBloqueado(jbtnIncluirFixos, () -> statusOperacaoFixos, true);
        registrarAlertaCliqueBloqueado(jbtnAlterarFixos, () -> statusOperacaoFixos, true);
        registrarAlertaCliqueBloqueado(jbtnVoltarFixos,  () -> statusOperacaoFixos, true);
        registrarAlertaCliqueBloqueado(jbtnGravarFixos,  () -> statusOperacaoFixos, false);

        return painel;
    }

    private JPanel criarPainelParametrosVariaveis() {
        JPanel painel = new JPanel(null);
        Font fonteLabel = new Font("Dialog", Font.PLAIN, 12);
        Font fonteDica = new Font("Dialog", Font.ITALIC, 11);
        Border bordaLinha = BorderFactory.createLineBorder(Color.DARK_GRAY, 1);

        adicionarCampo(painel, "Máscara *:", jtxfMascara, fonteLabel, 24, 30, 165, 200);
        jtxfMascara.setToolTipText("Obrigatória — dígitos e pontos (ex.: 9.99.99.999), até 20 caracteres");

        JLabel lblDicaMascara = new JLabel(
                "Apenas dígitos e '.' (ex.: 9.99.99.999). Imutável durante o exercício ativo.");
        lblDicaMascara.setFont(fonteDica);
        lblDicaMascara.setForeground(Color.DARK_GRAY);
        lblDicaMascara.setBounds(194, 56, 450, 20);
        painel.add(lblDicaMascara);

        jbtnDesbloquearMascara.setFont(new Font("Dialog", Font.PLAIN, 11));
        jbtnDesbloquearMascara.setBounds(194, 82, 275, 26);
        jbtnDesbloquearMascara.setFocusable(false);
        jbtnDesbloquearMascara.setVisible(false);
        jbtnDesbloquearMascara.addActionListener(e -> solicitarDesbloqueioMascara());
        painel.add(jbtnDesbloquearMascara);

        adicionarCampo(painel, "Início do Período *:", jtxfPeriodoInicio, fonteLabel, 24, 130, 165, 140);
        jtxfPeriodoInicio.setToolTipText("Aceita ddmmaa, ddmmaaaa, aaaammdd ou dd/mm/aaaa");

        JLabel lblDicaInicio = new JLabel("Formatos aceitos: ddmmaa, ddmmaaaa, aaaammdd ou dd/mm/aaaa");
        lblDicaInicio.setFont(fonteDica);
        lblDicaInicio.setForeground(Color.DARK_GRAY);
        lblDicaInicio.setBounds(340, 130, 320, 22);
        painel.add(lblDicaInicio);

        adicionarCampo(painel, "Fim do Período *:", jtxfPeriodoFim, fonteLabel, 24, 170, 165, 140);
        jtxfPeriodoFim.setToolTipText("Deve ser maior ou igual ao Início do Período");

        JLabel lblDicaFim = new JLabel("Armazenado no H2 em VARCHAR(8) no formato AAAAMMDD");
        lblDicaFim.setFont(fonteDica);
        lblDicaFim.setForeground(Color.DARK_GRAY);
        lblDicaFim.setBounds(340, 170, 320, 22);
        painel.add(lblDicaFim);

        JLabel lblInfoLegado = new JLabel(
                "<html><i>Nota: os campos legados de controle interno (ultimaconta, ultimohistorico e ultimaclave)<br>"
                + "são mantidos automaticamente pelo banco H2 sem necessidade de digitação.</i></html>");
        lblInfoLegado.setFont(fonteDica);
        lblInfoLegado.setForeground(Color.DARK_GRAY);
        lblInfoLegado.setBounds(24, 230, 440, 45);
        painel.add(lblInfoLegado);

        // Painel de Status colorido
        jpnlStatusVar.setLayout(new BorderLayout());
        jpnlStatusVar.setBorder(bordaLinha);
        jpnlStatusVar.setBounds(new Rectangle(410, 20, 235, 56));
        jlblStatusVar.setFont(new Font("Dialog", Font.BOLD, 18));
        jlblStatusVar.setHorizontalAlignment(SwingConstants.CENTER);
        jpnlStatusVar.add(jlblStatusVar, BorderLayout.CENTER);
        painel.add(jpnlStatusVar);

        // Barra de botões
        JPanel barraBotoes = criarBarraBotoes(
                bordaLinha,
                jbtnIncluirVar, jbtnAlterarVar, jbtnGravarVar, jbtnCancelarVar, jbtnVoltarVar);
        barraBotoes.setBounds(24, 330, 621, 46);
        painel.add(barraBotoes);

        // Listeners
        jbtnIncluirVar.addActionListener(e -> iniciarInclusaoVariaveis());
        jbtnAlterarVar.addActionListener(e -> iniciarAlteracaoVariaveis());
        jbtnGravarVar.addActionListener(e -> gravarVariaveis());
        jbtnCancelarVar.addActionListener(e -> cancelarVariaveis());
        jbtnVoltarVar.addActionListener(e -> voltar());

        registrarAlertaCliqueBloqueado(jbtnIncluirVar, () -> statusOperacaoVar, true);
        registrarAlertaCliqueBloqueado(jbtnAlterarVar, () -> statusOperacaoVar, true);
        registrarAlertaCliqueBloqueado(jbtnVoltarVar,  () -> statusOperacaoVar, true);
        registrarAlertaCliqueBloqueado(jbtnGravarVar,  () -> statusOperacaoVar, false);

        return painel;
    }

    private void adicionarCampo(
            JPanel painel,
            String rotulo,
            JTextField campo,
            Font fonteLabel,
            int x,
            int y,
            int larguraLabel,
            int larguraCampo) {
        JLabel label = new JLabel(rotulo);
        label.setFont(fonteLabel);
        label.setBounds(x, y, larguraLabel, 22);
        painel.add(label);

        campo.setBounds(x + larguraLabel + 5, y, larguraCampo, 22);
        painel.add(campo);
    }

    private JPanel criarBarraBotoes(
            Border borda,
            JButton btnIncluir,
            JButton btnAlterar,
            JButton btnGravar,
            JButton btnCancelar,
            JButton btnVoltar) {
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        barra.setBorder(borda);

        Font fonteBtn = new Font("Dialog", Font.PLAIN, 12);
        for (JButton b : List.of(btnIncluir, btnAlterar, btnGravar, btnCancelar, btnVoltar)) {
            b.setFont(fonteBtn);
            b.setFocusable(false);
            barra.add(b);
        }
        return barra;
    }

    /**
     * Garante que o clique em botão desabilitado durante inclusão/alteração (ou clique em Gravar
     * com status INATIVO) exiba popup informativo claro ao usuário, conforme a SKILL.md.
     */
    private void registrarAlertaCliqueBloqueado(
            JButton botao,
            java.util.function.IntSupplier fornecedorStatus,
            boolean bloquearQuandoEmOperacao) {
        botao.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (botao.isEnabled()) {
                    return;
                }
                int st = fornecedorStatus.getAsInt();
                if (bloquearQuandoEmOperacao && st != STATUS_INATIVO) {
                    exibirPopupOperacaoEmCurso();
                } else if (!bloquearQuandoEmOperacao && st == STATUS_INATIVO) {
                    exibirPopupNenhumaOperacao();
                }
            }
        });
    }

    private void configurarAtalhosTeclado() {
        JComponent root = getRootPane();

        registrarAtalho(root, KeyEvent.VK_F3, "acaoIncluirOuAlterar", () -> {
            if (abaAtual == ABA_FIXOS) {
                if (existeRegistroFixos) {
                    iniciarAlteracaoFixos();
                } else {
                    iniciarInclusaoFixos();
                }
            } else {
                if (existeRegistroVar) {
                    iniciarAlteracaoVariaveis();
                } else {
                    iniciarInclusaoVariaveis();
                }
            }
        });

        registrarAtalho(root, KeyEvent.VK_F4, "acaoVoltar", this::voltar);

        registrarAtalho(root, KeyEvent.VK_F7, "acaoCancelar", () -> {
            if (abaAtual == ABA_FIXOS) {
                cancelarFixos();
            } else {
                cancelarVariaveis();
            }
        });

        registrarAtalho(root, KeyEvent.VK_F8, "acaoGravar", () -> {
            if (abaAtual == ABA_FIXOS) {
                gravarFixos();
            } else {
                gravarVariaveis();
            }
        });

        registrarAtalho(root, KeyEvent.VK_F12, "acaoFocalizar", () -> {
            if (abaAtual == ABA_FIXOS) {
                jtxfEmpresa.requestFocusInWindow();
            } else {
                jtxfPeriodoInicio.requestFocusInWindow();
            }
        });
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

    // ==================== Máquina de Estados: Parâmetros Fixos ====================

    public void carregarParametrosFixos() {
        ParamFixosData dados = uParamFix.buscarParametrosFixos();
        existeRegistroFixos = (dados != null);

        if (dados != null) {
            jtxfEmpresa.setText(dados.getNOMEEMPRESA());
            jtxfEndereco.setText(dados.getENDERECO());
            jtxfCEP.setText(dados.getCEP());
            jtxfCidade.setText(dados.getCIDADE());
            jtxfEstado.setText(dados.getESTADO());
            jtxfCNPJ.setText(dados.getCGC());
            jtxfInscricaoEstadual.setText(dados.getINSCRICAOESTADUAL());
            jtxfInscricaoMunicipal.setText(dados.getINSCRICAOMUNICIPAL());
            jtxfJuntaComercial.setText(dados.getJUNTACOMERCIAL());
        } else {
            limparCamposFixos();
        }

        try {
            m_ParamFixData.carregarDados();
        } catch (Exception ignored) {
            // mantém carga primária já concluída
        }

        aplicarEstadoFixos(STATUS_INATIVO);
    }

    public void iniciarInclusaoFixos() {
        if (statusOperacaoFixos != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        if (existeRegistroFixos) {
            JOptionPane.showMessageDialog(
                    this,
                    "Já existe um registro de Parâmetros Fixos cadastrado.\n"
                            + "Utilize o botão Alterar para modificar os dados da empresa.",
                    "Parâmetros Fixos",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
        snapshotFixos = capturarCamposFixos();
        limparCamposFixos();
        aplicarEstadoFixos(STATUS_INCLUINDO);
        jtxfEmpresa.requestFocusInWindow();
    }

    public void iniciarAlteracaoFixos() {
        if (statusOperacaoFixos != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        if (!existeRegistroFixos) {
            JOptionPane.showMessageDialog(
                    this,
                    "A tabela Parâmetros Fixos está vazia.\n"
                            + "Utilize o botão Incluir para cadastrar os dados iniciais da empresa.",
                    "Parâmetros Fixos",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
        snapshotFixos = capturarCamposFixos();
        aplicarEstadoFixos(STATUS_ALTERANDO);
        jtxfEmpresa.requestFocusInWindow();
    }

    public void cancelarFixos() {
        if (statusOperacaoFixos == STATUS_INATIVO) {
            exibirPopupNenhumaOperacao();
            return;
        }
        restaurarCamposFixos(snapshotFixos);
        aplicarEstadoFixos(STATUS_INATIVO);
    }

    public void gravarFixos() {
        if (statusOperacaoFixos == STATUS_INATIVO) {
            exibirPopupNenhumaOperacao();
            return;
        }

        String empresa = jtxfEmpresa.getText().trim();
        String endereco = jtxfEndereco.getText().trim();
        String cep = jtxfCEP.getText().trim();
        String cidade = jtxfCidade.getText().trim();
        String estado = jtxfEstado.getText().trim().toUpperCase();
        String cgc = jtxfCNPJ.getText().trim().toUpperCase();
        String ie = jtxfInscricaoEstadual.getText().trim();
        String im = jtxfInscricaoMunicipal.getText().trim();
        String junta = jtxfJuntaComercial.getText().trim();

        // Normaliza UF e CNPJ em caixa alta nos campos da tela
        jtxfEstado.setText(estado);
        jtxfCNPJ.setText(cgc);

        List<String> erros = UParamFix.validarParametrosFixos(
                empresa, endereco, cep, cidade, estado, cgc, ie, im, junta);
        if (!erros.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Corrija os seguintes erros antes de gravar:\n\n• " + String.join("\n• ", erros),
                    "Validação - Parâmetros Fixos",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int resultado;
        if (statusOperacaoFixos == STATUS_INCLUINDO) {
            resultado = uParamFix.incluirParametrosFixos(
                    empresa, endereco, cep, cidade, estado, cgc, ie, im, junta);
        } else {
            resultado = uParamFix.alterarRegistroEmParamFix(
                    null, empresa, endereco, cep, cidade, estado, cgc, ie, im, junta);
        }

        if (resultado != 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível gravar os Parâmetros Fixos no banco H2 (código " + resultado + ").",
                    "Erro ao Gravar",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        carregarParametrosFixos();
        notificarTelaPrincipal();
        JOptionPane.showMessageDialog(
                this,
                "Parâmetros Fixos gravados com sucesso no banco H2!",
                "Parâmetros Fixos",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void aplicarEstadoFixos(int novoStatus) {
        this.statusOperacaoFixos = novoStatus;
        boolean emOperacao = (novoStatus != STATUS_INATIVO);

        switch (novoStatus) {
            case STATUS_INCLUINDO -> {
                jpnlStatusFixos.setBackground(COR_INCLUINDO);
                jlblStatusFixos.setText("INCLUINDO");
            }
            case STATUS_ALTERANDO -> {
                jpnlStatusFixos.setBackground(COR_ALTERANDO);
                jlblStatusFixos.setText("ALTERANDO");
            }
            default -> {
                jpnlStatusFixos.setBackground(COR_INATIVO);
                jlblStatusFixos.setText("INATIVO");
            }
        }

        boolean editavel = emOperacao;
        configurarEditabilidadeCampo(jtxfEmpresa, editavel, false);
        configurarEditabilidadeCampo(jtxfEndereco, editavel, false);
        configurarEditabilidadeCampo(jtxfCEP, editavel, false);
        configurarEditabilidadeCampo(jtxfCidade, editavel, false);
        configurarEditabilidadeCampo(jtxfEstado, editavel, false);

        // Regra crítica: CGC é editável apenas na inclusão inicial (status == 1), imutável em status == 2
        boolean cnpjEditavel = (novoStatus == STATUS_INCLUINDO);
        boolean cnpjImutavel = (novoStatus == STATUS_ALTERANDO);
        configurarEditabilidadeCampo(jtxfCNPJ, cnpjEditavel, cnpjImutavel);

        configurarEditabilidadeCampo(jtxfInscricaoEstadual, editavel, false);
        configurarEditabilidadeCampo(jtxfInscricaoMunicipal, editavel, false);
        configurarEditabilidadeCampo(jtxfJuntaComercial, editavel, false);

        jbtnIncluirFixos.setEnabled(!emOperacao && !existeRegistroFixos);
        jbtnAlterarFixos.setEnabled(!emOperacao && existeRegistroFixos);
        jbtnGravarFixos.setEnabled(emOperacao);
        jbtnCancelarFixos.setEnabled(emOperacao);
        jbtnVoltarFixos.setEnabled(!emOperacao);
    }

    private String[] capturarCamposFixos() {
        return new String[] {
            jtxfEmpresa.getText(),
            jtxfEndereco.getText(),
            jtxfCEP.getText(),
            jtxfCidade.getText(),
            jtxfEstado.getText(),
            jtxfCNPJ.getText(),
            jtxfInscricaoEstadual.getText(),
            jtxfInscricaoMunicipal.getText(),
            jtxfJuntaComercial.getText()
        };
    }

    private void restaurarCamposFixos(String[] valores) {
        if (valores == null || valores.length < 9) {
            return;
        }
        jtxfEmpresa.setText(valores[0]);
        jtxfEndereco.setText(valores[1]);
        jtxfCEP.setText(valores[2]);
        jtxfCidade.setText(valores[3]);
        jtxfEstado.setText(valores[4]);
        jtxfCNPJ.setText(valores[5]);
        jtxfInscricaoEstadual.setText(valores[6]);
        jtxfInscricaoMunicipal.setText(valores[7]);
        jtxfJuntaComercial.setText(valores[8]);
    }

    private void limparCamposFixos() {
        jtxfEmpresa.setText("");
        jtxfEndereco.setText("");
        jtxfCEP.setText("");
        jtxfCidade.setText("");
        jtxfEstado.setText("");
        jtxfCNPJ.setText("");
        jtxfInscricaoEstadual.setText("");
        jtxfInscricaoMunicipal.setText("");
        jtxfJuntaComercial.setText("");
    }

    // ==================== Máquina de Estados: Parâmetros Variáveis ====================

    public void carregarParametrosVariaveis() {
        ParamVarData dados = uParamVar.buscarParametrosVariaveis();
        existeRegistroVar = (dados != null);
        mascaraDesbloqueadaParaEdicao = false;

        if (dados != null) {
            mascaraOriginalBanco = dados.getMascara();
            jtxfMascara.setText(dados.getMascara());
            jtxfPeriodoInicio.setText(ValidadorData.formatarParaExibicao(dados.getPERIODOCONTABILINICIO()));
            jtxfPeriodoFim.setText(ValidadorData.formatarParaExibicao(dados.getPERIODOCONTABILFIM()));
        } else {
            mascaraOriginalBanco = "";
            limparCamposVariaveis();
        }

        try {
            m_ParamVarData.carregarDados();
        } catch (Exception ignored) {
            // mantém carga primária já concluída
        }

        aplicarEstadoVariaveis(STATUS_INATIVO);
    }

    public void iniciarInclusaoVariaveis() {
        if (statusOperacaoVar != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        if (existeRegistroVar) {
            JOptionPane.showMessageDialog(
                    this,
                    "Já existe um registro de Parâmetros Variáveis cadastrado.\n"
                            + "Utilize o botão Alterar para editar o período contábil.",
                    "Parâmetros Variáveis",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
        snapshotVar = capturarCamposVariaveis();
        limparCamposVariaveis();
        mascaraDesbloqueadaParaEdicao = true;
        aplicarEstadoVariaveis(STATUS_INCLUINDO);
        jtxfMascara.requestFocusInWindow();
    }

    public void iniciarAlteracaoVariaveis() {
        if (statusOperacaoVar != STATUS_INATIVO) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        if (!existeRegistroVar) {
            JOptionPane.showMessageDialog(
                    this,
                    "A tabela Parâmetros Variáveis está vazia.\n"
                            + "Utilize o botão Incluir para cadastrar a máscara e o período contábil.",
                    "Parâmetros Variáveis",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
        snapshotVar = capturarCamposVariaveis();
        mascaraDesbloqueadaParaEdicao = !uParamVar.existemMovimentosOuContasAtivas();
        aplicarEstadoVariaveis(STATUS_ALTERANDO);
        if (mascaraDesbloqueadaParaEdicao) {
            jtxfMascara.requestFocusInWindow();
        } else {
            jtxfPeriodoInicio.requestFocusInWindow();
        }
    }

    private void solicitarDesbloqueioMascara() {
        if (statusOperacaoVar != STATUS_ALTERANDO || mascaraDesbloqueadaParaEdicao) {
            return;
        }
        int opcao = JOptionPane.showConfirmDialog(
                this,
                """
                ATENÇÃO: Existem contas no Plano de Contas ou lançamentos cadastrados neste banco.

                Pela regra contábil do Calamus 2, a máscara é imutável durante o exercício
                e só deve ser alterada no início de um novo exercício com reformulação global
                do Plano de Contas.

                Confirma que se trata de início de exercício e deseja desbloquear a edição da máscara?
                """,
                "Confirmação - Alteração de Máscara",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
        if (opcao == JOptionPane.YES_OPTION) {
            mascaraDesbloqueadaParaEdicao = true;
            aplicarEstadoVariaveis(STATUS_ALTERANDO);
            jtxfMascara.requestFocusInWindow();
        }
    }

    public void cancelarVariaveis() {
        if (statusOperacaoVar == STATUS_INATIVO) {
            exibirPopupNenhumaOperacao();
            return;
        }
        restaurarCamposVariaveis(snapshotVar);
        mascaraDesbloqueadaParaEdicao = false;
        aplicarEstadoVariaveis(STATUS_INATIVO);
    }

    public void gravarVariaveis() {
        if (statusOperacaoVar == STATUS_INATIVO) {
            exibirPopupNenhumaOperacao();
            return;
        }

        String mascara = jtxfMascara.getText().trim();
        String inicioInput = jtxfPeriodoInicio.getText().trim();
        String fimInput = jtxfPeriodoFim.getText().trim();

        boolean alterarMascaraNoBanco = (statusOperacaoVar == STATUS_INCLUINDO)
                || (mascaraDesbloqueadaParaEdicao && !mascara.equals(mascaraOriginalBanco));

        List<String> erros = UParamVar.validarParametrosVariaveis(
                mascara, alterarMascaraNoBanco, inicioInput, fimInput);
        if (!erros.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Corrija os seguintes erros antes de gravar:\n\n• " + String.join("\n• ", erros),
                    "Validação - Parâmetros Variáveis",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        String inicioAAAAMMDD = ValidadorData.paraAAAAMMDD(inicioInput);
        String fimAAAAMMDD = ValidadorData.paraAAAAMMDD(fimInput);

        int resultado;
        if (statusOperacaoVar == STATUS_INCLUINDO) {
            resultado = uParamVar.incluirParametrosVariaveis(mascara, inicioAAAAMMDD, fimAAAAMMDD);
        } else {
            resultado = uParamVar.alterarParametrosVariaveis(
                    mascara, alterarMascaraNoBanco, inicioAAAAMMDD, fimAAAAMMDD);
        }

        if (resultado != 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível gravar os Parâmetros Variáveis:\n" + uParamVar.textoDeErro(resultado),
                    "Erro ao Gravar",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        carregarParametrosVariaveis();
        notificarTelaPrincipal();
        JOptionPane.showMessageDialog(
                this,
                "Parâmetros Variáveis gravados com sucesso no banco H2!",
                "Parâmetros Variáveis",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void aplicarEstadoVariaveis(int novoStatus) {
        this.statusOperacaoVar = novoStatus;
        boolean emOperacao = (novoStatus != STATUS_INATIVO);

        switch (novoStatus) {
            case STATUS_INCLUINDO -> {
                jpnlStatusVar.setBackground(COR_INCLUINDO);
                jlblStatusVar.setText("INCLUINDO");
            }
            case STATUS_ALTERANDO -> {
                jpnlStatusVar.setBackground(COR_ALTERANDO);
                jlblStatusVar.setText("ALTERANDO");
            }
            default -> {
                jpnlStatusVar.setBackground(COR_INATIVO);
                jlblStatusVar.setText("INATIVO");
            }
        }

        boolean mascaraEditavel = (novoStatus == STATUS_INCLUINDO)
                || (novoStatus == STATUS_ALTERANDO && mascaraDesbloqueadaParaEdicao);
        boolean mascaraBloqueadaNoExercicio = (novoStatus == STATUS_ALTERANDO && !mascaraDesbloqueadaParaEdicao);

        configurarEditabilidadeCampo(jtxfMascara, mascaraEditavel, mascaraBloqueadaNoExercicio);
        jbtnDesbloquearMascara.setVisible(mascaraBloqueadaNoExercicio);

        configurarEditabilidadeCampo(jtxfPeriodoInicio, emOperacao, false);
        configurarEditabilidadeCampo(jtxfPeriodoFim, emOperacao, false);

        jbtnIncluirVar.setEnabled(!emOperacao && !existeRegistroVar);
        jbtnAlterarVar.setEnabled(!emOperacao && existeRegistroVar);
        jbtnGravarVar.setEnabled(emOperacao);
        jbtnCancelarVar.setEnabled(emOperacao);
        jbtnVoltarVar.setEnabled(!emOperacao);
    }

    private String[] capturarCamposVariaveis() {
        return new String[] {
            jtxfMascara.getText(),
            jtxfPeriodoInicio.getText(),
            jtxfPeriodoFim.getText()
        };
    }

    private void restaurarCamposVariaveis(String[] valores) {
        if (valores == null || valores.length < 3) {
            return;
        }
        jtxfMascara.setText(valores[0]);
        jtxfPeriodoInicio.setText(valores[1]);
        jtxfPeriodoFim.setText(valores[2]);
    }

    private void limparCamposVariaveis() {
        jtxfMascara.setText("");
        jtxfPeriodoInicio.setText("");
        jtxfPeriodoFim.setText("");
    }

    // ==================== Ações Compartilhadas e Auxiliares ====================

    public void voltar() {
        if (haOperacaoEmCurso()) {
            exibirPopupOperacaoEmCurso();
            return;
        }
        notificarTelaPrincipal();
        dispose();
    }

    private boolean haOperacaoEmCurso() {
        return statusOperacaoFixos != STATUS_INATIVO || statusOperacaoVar != STATUS_INATIVO;
    }

    private void notificarTelaPrincipal() {
        if (getOwner() instanceof JavaCalamusTeste principal) {
            principal.atualizarDadosPainelPrincipal();
        }
    }

    private void configurarEditabilidadeCampo(JTextField campo, boolean editavel, boolean bloqueioImutavel) {
        campo.setEditable(editavel);
        if (editavel) {
            campo.setBackground(COR_EDITAVEL);
        } else if (bloqueioImutavel) {
            campo.setBackground(COR_IMUTAVEL);
        } else {
            campo.setBackground(COR_INATIVO);
        }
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
            JFrame owner = new JFrame("Teste Parâmetros");
            owner.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            new ParametrosGui(owner, "Parâmetros", "Java 17 + H2");
            owner.dispose();
            System.exit(0);
        });
    }
}
