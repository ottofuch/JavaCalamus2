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
 * Módulo LancamAux — Lançamentos Múltiplos (Java 17 LTS + Banco H2).
 * Interface 100% em código Java Swing puro (sem .form e sem tabela/grade inferior).
 *
 * Atua exclusivamente no fluxo de múltiplas partidas iniciado pelo módulo Lancamentos:
 *  - Modo 1: Incluir novo Lançamento Múltiplo
 *  - Modo 2: Alterar Lançamento Múltiplo existente
 *  - Modo 3: Excluir logicamente partida de Lançamento Múltiplo existente
 *  - Modo 4: Criar novo Lançamento Múltiplo a partir de Molde
 *
 * Máquina de Estados padrão:
 *   0 = INATIVO   (navegação/consulta - fundo ciano)
 *   1 = INCLUINDO (nova partida       - fundo verde)
 *   2 = ALTERANDO (editando partida   - fundo amarelo)
 */
public class LancamentosMultiplosGui extends JDialog {

    public static final int STATUS_INATIVO   = 0;
    public static final int STATUS_INCLUINDO = 1;
    public static final int STATUS_ALTERANDO = 2;

    private static final Color COR_INATIVO        = Color.CYAN;
    private static final Color COR_INCLUINDO      = Color.GREEN;
    private static final Color COR_ALTERANDO      = Color.YELLOW;
    private static final Color COR_EDITAVEL       = Color.WHITE;
    private static final Color COR_SOMENTE_LEIT   = Color.ORANGE;
    private static final Color COR_NAVEGACAO      = new Color(105, 144, 146);
    private static final Color COR_EXCLUIDO_BG    = new Color(255, 210, 210);
    private static final Color COR_EXCLUIDO_FG    = new Color(175, 0, 0);
    private static final Color COR_DIF_ZERO_BG    = new Color(144, 238, 144);
    private static final Color COR_DIF_ERRO_BG    = new Color(200, 0, 0);
    private static final Color COR_GRAVAR_LOTE_BG = new Color(255, 240, 140);

    private static final Font FONTE_NORMAL = new Font("Dialog", Font.PLAIN, 12);
    private static final Font FONTE_NEGRITO = new Font("Dialog", Font.BOLD, 12);

    final LancamauxTableData m_dataLancAux = new LancamauxTableData();
    private final ULancamAux uLancamAux = new ULancamAux();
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
    private boolean inicializacaoAbortada = false;

    /** Data fixa do lote em AAAAMMDD (imutável nesta tela). */
    private String dataFixaDoLote = "";
    /** Identificador do lote (CNPF / naoprimeiraformula > 0) compartilhado por todas as partidas. */
    private long cnpfFixo = 0L;
    private boolean modoMolde = false;

    String strPeriodoInicio = "";
    String strPeriodoFim = "";

    // Painéis
    private final JPanel jpnlOperacoes = new JPanel();
    private final JPanel jpnlNavegar = new JPanel();
    private final JPanel jpnlStatus = new JPanel();
    private final JPanel jpnlTotais = new JPanel();
    private final JPanel jpnlProcurar = new JPanel();
    private final JPanel jpnlConsultas = new JPanel();

    // Rótulos
    private final JLabel jlblStatus = new JLabel("INATIVO");
    private final JLabel jlblPosicao = new JLabel("");
    private final JLabel jlblRegistroExcluido = new JLabel("");
    private final JLabel jlblModoMolde = new JLabel("MODO MOLDE");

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

    // Gravar lote definitivo e Voltar
    final JButton jbtnGravarSemExcluidos = new JButton("Gravar Sem os Registros Excluídos");
    final JButton jbtnAchar              = new JButton("Achar F3");
    final JButton jbtnLancamentos        = new JButton("Lançamentos");
    final JButton jbtnPlanoDeContas      = new JButton("Plano de Contas");
    final JButton jbtnHistoricos         = new JButton("Históricos");
    final JButton jbtnVoltar             = new JButton("Voltar F4");

    // Campos de dados da partida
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

    // Pesquisa rápida por clave
    final JTextField jtxfProcurarClave = new JTextField();

    // ==================== Construtores ====================

    /**
     * Construtor principal para Modos 1 (Incluir) e 2 (Alterar) chamados a partir de LancamentosGui.
     */
    public LancamentosMultiplosGui(
            JDialog owner,
            String title,
            int operacao,
            LancamentosDados dadosIniciais,
            String periodoInicio,
            String periodoFim) {
        super(owner, title, true);
        carregarPeriodoContabil(periodoInicio, periodoFim);
        long claveAlvo = prepararModoIncluirOuAlterar(operacao, dadosIniciais);
        if (!inicializacaoAbortada) {
            finalizarInicializacao(claveAlvo, true);
        }
    }

    /**
     * Construtor principal para Modos 3 (Excluir partida) e 4 (Molde) chamados a partir de LancamentosGui.
     */
    public LancamentosMultiplosGui(
            JDialog owner,
            String title,
            int operacao,
            long claveSelecionada,
            long cnpfOriginal,
            String periodoInicio,
            String periodoFim) {
        super(owner, title, true);
        carregarPeriodoContabil(periodoInicio, periodoFim);
        long claveAlvo = prepararModoExcluirOuMolde(operacao, claveSelecionada, cnpfOriginal);
        if (!inicializacaoAbortada) {
            finalizarInicializacao(claveAlvo, true);
        }
    }

    /**
     * Construtor de compatibilidade (assinatura legada Modos 1 e 2 com Connection e Strings).
     */
    public LancamentosMultiplosGui(
            JDialog f, String title, String message, Connection con,
            int intOperacao,
            String strClave,
            String strDataLancam,
            String strDebitoReduzido,
            String strDebitoLongo,
            String strCreditoReduzido,
            String strCreditoLongo,
            String strValorDebito,
            String strValorCredito,
            String strCodigoHistorico,
            String strComplemento,
            String strNaoPrimeira,
            String strNomeContaDebito,
            String strNomeContaCredito,
            String strTextoCodHistorico,
            String strValorPartida,
            String strInicioDoPeriodo,
            String strFimDoPeriodo) throws SQLException {
        super(f, title, true);
        carregarPeriodoContabil(strInicioDoPeriodo, strFimDoPeriodo);
        LancamentosDados dados = new LancamentosDados(
                parseLongSeguro(strClave),
                limpar(strDataLancam),
                parseIntSeguro(strDebitoReduzido, 0),
                limpar(strDebitoLongo),
                parseIntSeguro(strCreditoReduzido, 0),
                limpar(strCreditoLongo),
                parseBigDecimalSeguro(strValorDebito),
                parseBigDecimalSeguro(strValorCredito),
                parseIntSeguro(strCodigoHistorico, 0),
                limpar(strComplemento),
                parseLongSeguro(strNaoPrimeira),
                limpar(strNomeContaDebito),
                limpar(strNomeContaCredito),
                limpar(strTextoCodHistorico),
                limpar(strValorPartida)
        );
        long claveAlvo = prepararModoIncluirOuAlterar(intOperacao, dados);
        if (!inicializacaoAbortada) {
            finalizarInicializacao(claveAlvo, true);
        }
    }

    /**
     * Construtor de compatibilidade (assinatura legada Modos 3 e 4 com Connection e Strings).
     */
    public LancamentosMultiplosGui(
            JDialog f, String title, String message, Connection con,
            int intOperacao,
            String strClave,
            String strNaoPrimeira,
            String strInicioDoPeriodo,
            String strFimDoPeriodo) {
        super(f, title, true);
        carregarPeriodoContabil(strInicioDoPeriodo, strFimDoPeriodo);
        long claveAlvo = prepararModoExcluirOuMolde(
                intOperacao, parseLongSeguro(strClave), parseLongSeguro(strNaoPrimeira));
        if (!inicializacaoAbortada) {
            finalizarInicializacao(claveAlvo, true);
        }
    }

    /**
     * Construtor de compatibilidade para abertura direta em testes.
     */
    public LancamentosMultiplosGui(
            JDialog f, String title, String message, Connection con,
            long lngCNPF, String strInicioDoPeriodo, String strFimDoPeriodo) {
        super(f, title, true);
        carregarPeriodoContabil(strInicioDoPeriodo, strFimDoPeriodo);
        this.cnpfFixo = lngCNPF > 0 ? lngCNPF : uLancamAux.obterCNPFDeUmRegistroDeLancamaux();
        finalizarInicializacao(-1L, true);
    }

    /**
     * Construtor interno para testes automatizados sem exibição modal bloqueante.
     */
    LancamentosMultiplosGui(
            Frame owner, String title,
            int operacao, LancamentosDados dadosIniciais,
            String periodoInicio, String periodoFim,
            boolean exibirAutomaticamente) {
        super(owner, title, true);
        carregarPeriodoContabil(periodoInicio, periodoFim);
        long claveAlvo = prepararModoIncluirOuAlterar(operacao, dadosIniciais);
        if (!inicializacaoAbortada) {
            finalizarInicializacao(claveAlvo, exibirAutomaticamente);
        }
    }

    // ==================== Preparação da Tabela Lancamaux por Modo ====================

    private long prepararModoIncluirOuAlterar(int operacao, LancamentosDados dados) {
        if (dados == null) {
            abortarComErro("Dados iniciais do Lançamento Múltiplo não foram informados.");
            return -1L;
        }

        // Regra: antes de iniciar LancamAux a partir de Lancamentos, esvaziar/zerar Lancamaux
        int errLimpar = uLancamAux.esvaziarTabelaAuxiliar();
        if (errLimpar != 0) {
            abortarComErro("Erro ao esvaziar a tabela Lancamaux:\n" + uLancamAux.textoDeErro(errLimpar));
            return -1L;
        }

        String dataNorm = ValidadorData.paraAAAAMMDD(dados.getDatalancam());
        if (dataNorm == null) {
            abortarComErro("Data inicial do Lançamento Múltiplo inválida: " + dados.getDatalancam());
            return -1L;
        }
        dados.setDatalancam(dataNorm);

        long cnpf = Math.abs(dados.getNaoprimeiraformula());
        if (cnpf <= 0L) {
            cnpf = dados.getClave();
            dados.setNaoprimeiraformula(cnpf);
        }
        this.cnpfFixo = cnpf;
        this.dataFixaDoLote = dataNorm;

        if (operacao == 2) {
            // Modo 2: Alterar — copia o lote completo de lancamentos e aplica a alteração recebida
            int errCopiar = uLancamAux.copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(
                    String.valueOf(cnpf));
            if (errCopiar != 0) {
                abortarComErro("Erro ao carregar o Lançamento Múltiplo (CNPF " + cnpf + ") para Lancamaux.");
                return -1L;
            }
            // Preserva a data original do lote (Data é imutável no módulo LancamAux)
            LancamentosDados orig = uLancamAux.buscarPorClave(dados.getClave());
            int errOper;
            if (orig != null) {
                if (!orig.getDatalancam().isEmpty()) {
                    this.dataFixaDoLote = orig.getDatalancam();
                    dados.setDatalancam(this.dataFixaDoLote);
                }
                errOper = uLancamAux.alterarRegistro(dados);
            } else {
                errOper = uLancamAux.incluirRegistro(dados);
            }
            if (errOper != 0) {
                abortarComErro("Erro ao aplicar a alteração inicial em Lancamaux:\n" + uLancamAux.textoDeErro(errOper));
                return -1L;
            }
        } else {
            // Modo 1: Incluir — insere a 1ª partida digitada em LancamentosGui
            int errInc = uLancamAux.incluirRegistro(dados);
            if (errInc != 0) {
                abortarComErro("Erro ao gravar a partida inicial em Lancamaux:\n" + uLancamAux.textoDeErro(errInc));
                return -1L;
            }
        }

        return dados.getClave();
    }

    private long prepararModoExcluirOuMolde(int operacao, long claveSelecionada, long cnpfOriginal) {
        if (cnpfOriginal <= 0L) {
            abortarComErro("CNPF (Não Primeira Fórmula) inválido para o Lançamento Múltiplo.");
            return -1L;
        }

        if (operacao == 4) {
            // Modo 4: Molde — solicita nova data válida dentro do período contábil
            String entradaData = JOptionPane.showInputDialog(
                    getOwner(),
                    "Digite a nova Data para o Lançamento Múltiplo (Molde)\n"
                            + "Formatos aceitos: ddmmaa, ddmmaaaa, aaaammdd ou dd/mm/aaaa:",
                    "Data do Molde",
                    JOptionPane.QUESTION_MESSAGE);
            if (entradaData == null) {
                inicializacaoAbortada = true;
                dispose();
                return -1L;
            }
            String novaData = ValidadorData.validarEConverterComPopup(getOwner(), entradaData, "Data do Molde");
            if (novaData == null) {
                inicializacaoAbortada = true;
                dispose();
                return -1L;
            }
            if (!ValidadorData.isDataDentroDoPeriodo(novaData, strPeriodoInicio, strPeriodoFim)) {
                abortarComErro("A Data do Molde (" + ValidadorData.formatarParaExibicao(novaData)
                        + ") está fora do Período Contábil vigente ("
                        + ValidadorData.formatarParaExibicao(strPeriodoInicio) + " a "
                        + ValidadorData.formatarParaExibicao(strPeriodoFim) + ").");
                return -1L;
            }

            long novoCnpf = uLancamAux.prepararMoldeEmLancamAux(cnpfOriginal, novaData);
            if (novoCnpf <= 0L) {
                abortarComErro("Não foi possível gerar o Molde a partir do CNPF " + cnpfOriginal + ".");
                return -1L;
            }
            this.cnpfFixo = novoCnpf;
            this.dataFixaDoLote = novaData;
            this.modoMolde = true;
            return novoCnpf;
        }

        // Modo 3: Excluir logicamente uma partida de um lançamento múltiplo existente
        int errLimpar = uLancamAux.esvaziarTabelaAuxiliar();
        if (errLimpar != 0) {
            abortarComErro("Erro ao esvaziar a tabela Lancamaux:\n" + uLancamAux.textoDeErro(errLimpar));
            return -1L;
        }
        int errCopiar = uLancamAux.copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(
                String.valueOf(cnpfOriginal));
        if (errCopiar != 0) {
            abortarComErro("Erro ao copiar o Lançamento Múltiplo (CNPF " + cnpfOriginal + ") para Lancamaux.");
            return -1L;
        }
        int errMarcar = uLancamAux.marcarExclusaoLogica(claveSelecionada, true);
        if (errMarcar != 0) {
            abortarComErro("Erro ao marcar a Clave " + claveSelecionada + " como excluída logicamente.");
            return -1L;
        }
        this.cnpfFixo = cnpfOriginal;
        LancamentosDados reg = uLancamAux.buscarPorClave(claveSelecionada);
        if (reg != null) {
            this.dataFixaDoLote = reg.getDatalancam();
        }
        return claveSelecionada;
    }

    private void abortarComErro(String mensagem) {
        inicializacaoAbortada = true;
        JOptionPane.showMessageDialog(getOwner(), mensagem, "Lançamentos Múltiplos", JOptionPane.ERROR_MESSAGE);
        dispose();
    }

    private void carregarPeriodoContabil(String periodoInicioParam, String periodoFimParam) {
        String iniBanco = uParamVar.obterDataInicial();
        String fimBanco = uParamVar.obterDataFinal();
        String ini = !iniBanco.isEmpty() ? iniBanco : ValidadorData.paraAAAAMMDD(periodoInicioParam);
        String fim = !fimBanco.isEmpty() ? fimBanco : ValidadorData.paraAAAAMMDD(periodoFimParam);
        strPeriodoInicio = ini == null ? "" : ini;
        strPeriodoFim = fim == null ? "" : fim;
    }

    private void finalizarInicializacao(long selecionarClave, boolean exibirAutomaticamente) {
        montarInterface();
        configurarNavegacaoFoco();
        configurarAtalhosTeclado();
        carregarRegistros(selecionarClave);

        if (dataFixaDoLote.isEmpty() && m_dataLancAux.getRowCount() > 0) {
            LancamentosDados primeiro = m_dataLancAux.getDadosAt(0);
            if (primeiro != null) {
                dataFixaDoLote = primeiro.getDatalancam();
            }
        }
        if (cnpfFixo <= 0L && m_dataLancAux.getRowCount() > 0) {
            LancamentosDados primeiro = m_dataLancAux.getDadosAt(0);
            if (primeiro != null) {
                cnpfFixo = Math.abs(primeiro.getNaoprimeiraformula());
            }
        }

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

    // ==================== Interface Swing Pura (Sem .form e Sem Tabela Inferior) ====================

    private void montarInterface() {
        setTitle("Calamus 2 - Lançamentos Múltiplos (LancamAux) — Java 17 + H2");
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

        // ===== Topo Esquerdo: Barra de Operações Tradicional =====
        jpnlOperacoes.setBackground(Color.GRAY);
        jpnlOperacoes.setBorder(bordaLinha);
        jpnlOperacoes.setBounds(new Rectangle(16, 12, 502, 40));
        jpnlOperacoes.setLayout(null);

        configurarBotao(jbtnIncluir,  "Incluir F5",   8, 7,  90, 26, FONTE_NORMAL);
        configurarBotao(jbtnAlterar,  "Alterar F6", 104, 7,  90, 26, FONTE_NORMAL);
        configurarBotao(jbtnCancelar, "Cancelar F7",200, 7, 100, 26, FONTE_NORMAL);
        configurarBotao(jbtnExcluir,  "Excluir F9", 306, 7,  92, 26, FONTE_NORMAL);
        configurarBotao(jbtnGravar,   "Gravar F8",  404, 7,  90, 26, FONTE_NORMAL);
        jbtnExcluir.setToolTipText("Alterna exclusão lógica: exclui sem apagar ou reinclui o registro selecionado");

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

        // ===== Linha 2: Data (Imutável), Clave, Status, Gravar Sem Excluídos =====
        JLabel jlblData = new JLabel("Data (Fixa):");
        jlblData.setFont(FONTE_NORMAL);
        jlblData.setBounds(new Rectangle(18, 66, 74, 22));
        contentPane.add(jlblData);

        jtxfDataDoLancamento.setBounds(new Rectangle(94, 66, 92, 22));
        jtxfDataDoLancamento.setEditable(false);
        jtxfDataDoLancamento.setFocusable(false);
        jtxfDataDoLancamento.setBackground(COR_SOMENTE_LEIT);
        jtxfDataDoLancamento.setHorizontalAlignment(SwingConstants.CENTER);
        jtxfDataDoLancamento.setToolTipText("A Data do Lançamento Múltiplo é imutável nesta tela.");
        contentPane.add(jtxfDataDoLancamento);

        JLabel jlblClave = new JLabel("Clave:");
        jlblClave.setFont(FONTE_NORMAL);
        jlblClave.setBounds(new Rectangle(198, 66, 42, 22));
        contentPane.add(jlblClave);

        jtxfClave.setBounds(new Rectangle(242, 66, 74, 22));
        jtxfClave.setEditable(false);
        jtxfClave.setFocusable(false);
        jtxfClave.setBackground(COR_SOMENTE_LEIT);
        jtxfClave.setHorizontalAlignment(SwingConstants.RIGHT);
        contentPane.add(jtxfClave);

        jpnlStatus.setBackground(COR_INATIVO);
        jpnlStatus.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        jpnlStatus.setBounds(new Rectangle(330, 62, 160, 32));
        jpnlStatus.setLayout(new BorderLayout());
        jlblStatus.setFont(new Font("Dialog", Font.BOLD, 15));
        jlblStatus.setHorizontalAlignment(SwingConstants.CENTER);
        jpnlStatus.add(jlblStatus, BorderLayout.CENTER);
        contentPane.add(jpnlStatus);

        configurarBotao(jbtnGravarSemExcluidos, "Gravar Sem os Registros Excluídos", 502, 62, 250, 32, FONTE_NEGRITO);
        jbtnGravarSemExcluidos.setBackground(COR_GRAVAR_LOTE_BG);
        jbtnGravarSemExcluidos.setMnemonic(KeyEvent.VK_G);
        jbtnGravarSemExcluidos.setToolTipText("Grava em 'lancamentos' apenas os registros não excluídos (requer Diferença = 0,00)");
        contentPane.add(jbtnGravarSemExcluidos);

        // ===== Faixa de Aviso de Exclusão Lógica / Posição / Modo Molde =====
        jlblRegistroExcluido.setFont(new Font("Dialog", Font.BOLD, 12));
        jlblRegistroExcluido.setForeground(COR_EXCLUIDO_FG);
        jlblRegistroExcluido.setBounds(new Rectangle(18, 98, 470, 18));
        contentPane.add(jlblRegistroExcluido);

        jlblModoMolde.setFont(new Font("Dialog", Font.BOLD, 12));
        jlblModoMolde.setForeground(Color.BLUE);
        jlblModoMolde.setBounds(new Rectangle(330, 98, 120, 18));
        jlblModoMolde.setVisible(modoMolde);
        contentPane.add(jlblModoMolde);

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
        jtxfCodRedDebito.setToolTipText("Código reduzido da conta Analítica ou 0 se a partida for de Crédito");
        contentPane.add(jtxfCodRedDebito);

        jtxfCodContabilDebito.setBounds(new Rectangle(194, 142, 184, 22));
        jtxfCodContabilDebito.setToolTipText("Código de classificação (ou 0 / * para contrapartida)");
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
        jtxfCodRedCredito.setToolTipText("Código reduzido da conta Analítica ou 0 se a partida for de Débito");
        contentPane.add(jtxfCodRedCredito);

        jtxfCodContabilCredito.setBounds(new Rectangle(194, 172, 184, 22));
        jtxfCodContabilCredito.setToolTipText("Código de classificação (ou 0 / * para contrapartida)");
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

        JLabel jlblCNPF = new JLabel("CNPF (Lote):");
        jlblCNPF.setFont(FONTE_NORMAL);
        jlblCNPF.setBounds(new Rectangle(562, 204, 82, 22));
        contentPane.add(jlblCNPF);

        jtxfCNPF.setBounds(new Rectangle(648, 204, 104, 22));
        jtxfCNPF.setEditable(false);
        jtxfCNPF.setFocusable(false);
        jtxfCNPF.setHorizontalAlignment(SwingConstants.RIGHT);
        jtxfCNPF.setToolTipText("Não Primeira Fórmula: positivo = ativo; negativo = excluído logicamente");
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

        // ===== Painel de Totalizadores (BigDecimal) + Pesquisa por Clave =====
        jpnlTotais.setBorder(new TitledBorder(bordaLinha, " Totalizadores do Lote (Somente Registros Ativos) ", 0, 0, FONTE_NEGRITO));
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
        jbtnVoltar.setToolTipText("Cancela todo o lançamento múltiplo e retorna ao módulo Lançamentos");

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

        // Operações CRUD + Exclusão Lógica + Gravação Definitiva
        jbtnIncluir.addActionListener(e -> incluirPartida());
        jbtnAlterar.addActionListener(e -> alterarPartida());
        jbtnCancelar.addActionListener(e -> cancelarOperacao());
        jbtnExcluir.addActionListener(e -> alternarExclusaoLogica());
        jbtnGravar.addActionListener(e -> gravarPartida());
        jbtnGravarSemExcluidos.addActionListener(e -> gravarSemRegistrosExcluidos());

        // Pesquisa e Consultas
        jbtnAchar.addActionListener(e -> acharPorClave());
        jtxfProcurarClave.addActionListener(e -> acharPorClave());
        jbtnLancamentos.addActionListener(e -> abrirConsultaLancamentos());
        jbtnPlanoDeContas.addActionListener(e -> abrirConsultaPlanoDeContas());
        jbtnHistoricos.addActionListener(e -> abrirConsultaHistoricos());
        jbtnVoltar.addActionListener(e -> voltar());

        // Popups para cliques em botões bloqueados
        for (JButton b : List.of(
                jbtnIncluir, jbtnAlterar, jbtnExcluir, jbtnVoltar,
                jbtnInicio, jbtnAnterior, jbtnSeguinte, jbtnFim,
                jbtnAchar, jbtnGravarSemExcluidos, jbtnLancamentos)) {
            registrarAlertaCliqueBloqueado(b, true);
        }
        registrarAlertaCliqueBloqueado(jbtnGravar, false);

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
        Set<AWTKeyStroke> forwardKeys = getFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
        Set<AWTKeyStroke> newForwardKeys = new HashSet<>(forwardKeys);
        newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
        setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
        setFocusTraversalPolicy(new PoliticaFocoMultiplo());
    }

    private void configurarAtalhosTeclado() {
        JComponent root = getRootPane();
        registrarAtalho(root, KeyEvent.VK_F3,        "achar",            this::acharPorClave);
        registrarAtalho(root, KeyEvent.VK_F4,        "voltar",           this::voltar);
        registrarAtalho(root, KeyEvent.VK_F5,        "incluir",          this::incluirPartida);
        registrarAtalho(root, KeyEvent.VK_F6,        "alterar",          this::alterarPartida);
        registrarAtalho(root, KeyEvent.VK_F7,        "cancelar",         this::cancelarOperacao);
        registrarAtalho(root, KeyEvent.VK_F8,        "gravar",           this::gravarPartida);
        registrarAtalho(root, KeyEvent.VK_F9,        "excluirToggle",    this::alternarExclusaoLogica);
        registrarAtalho(root, KeyEvent.VK_F11,       "focoProcurar",     this::focalizarProcurarClave);
        registrarAtalho(root, KeyEvent.VK_F12,       "gravarLote",       this::gravarSemRegistrosExcluidos);
        registrarAtalho(root, KeyEvent.VK_HOME,      "inicio",           this::inicio);
        registrarAtalho(root, KeyEvent.VK_END,       "fim",              this::fim);
        registrarAtalho(root, KeyEvent.VK_PAGE_UP,   "seguinte",         this::seguinte);
        registrarAtalho(root, KeyEvent.VK_PAGE_DOWN, "anterior",         this::anterior);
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
            m_dataLancAux.carregarTodos();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar registros da tabela Lancamaux no H2:\n" + ex.getMessage(),
                    "Erro de Banco de Dados",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
        }

        if (m_dataLancAux.getRowCount() == 0) {
            intPosicao = 0;
            limparCamposEditaveis();
        } else {
            if (selecionarClave > 0) {
                int idx = m_dataLancAux.acharPorClave(selecionarClave);
                intPosicao = idx >= 0 ? idx : Math.min(intPosicao, m_dataLancAux.getRowCount() - 1);
            } else if (intPosicao < 0 || intPosicao >= m_dataLancAux.getRowCount()) {
                intPosicao = 0;
            }
            exibirRegistro(intPosicao);
        }

        atualizarTotalizadores();
        aplicarEstado(STATUS_INATIVO);
    }

    private void exibirRegistro(int indice) {
        LancamentosDados d = m_dataLancAux.getDadosAt(indice);
        if (d == null) {
            limparCamposEditaveis();
            return;
        }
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
        atualizarRotuloPosicao();
        aplicarEstiloExclusaoLogica();
    }

    private void limparCamposEditaveis() {
        atualizandoProgramaticamente = true;
        try {
            jtxfDataDoLancamento.setText(ValidadorData.formatarParaExibicao(dataFixaDoLote));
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
            jtxfCNPF.setText(cnpfFixo > 0 ? String.valueOf(cnpfFixo) : "");
            debitoEditadoPorClassificacao = false;
            creditoEditadoPorClassificacao = false;
        } finally {
            atualizandoProgramaticamente = false;
        }
        atualizarRotuloPosicao();
    }

    private void atualizarRotuloPosicao() {
        int total = m_dataLancAux.getRowCount();
        if (total == 0) {
            jlblPosicao.setText("Nenhuma partida no lote");
        } else {
            int ativas = m_dataLancAux.contarRegistrosAtivos();
            int excluidas = m_dataLancAux.contarRegistrosExcluidos();
            String extra = excluidas > 0
                    ? " (" + ativas + " ativas, " + excluidas + " excluída" + (excluidas > 1 ? "s" : "") + ")"
                    : " (" + ativas + " ativas)";
            jlblPosicao.setText("Partida " + (intPosicao + 1) + " de " + total + extra);
        }
    }

    /**
     * Atualiza Soma Débitos, Soma Créditos e Diferença usando BigDecimal,
     * ignorando registros marcados como excluídos logicamente (naoprimeiraformula < 0).
     */
    private void atualizarTotalizadores() {
        BigDecimal somaDebitos = m_dataLancAux.somarDebitosAtivos();
        BigDecimal somaCreditos = m_dataLancAux.somarCreditosAtivos();
        BigDecimal diferenca = somaDebitos.subtract(somaCreditos).setScale(2, RoundingMode.HALF_UP);

        jtxfSomaDebitos.setText(ULancamAux.formatarMoedaBR(somaDebitos));
        jtxfSomaCreditos.setText(ULancamAux.formatarMoedaBR(somaCreditos));
        jtxfDiferenca.setText(ULancamAux.formatarMoedaBR(diferenca));

        if (diferenca.compareTo(BigDecimal.ZERO) == 0 && m_dataLancAux.contarRegistrosAtivos() > 0) {
            jtxfDiferenca.setBackground(COR_DIF_ZERO_BG);
            jtxfDiferenca.setForeground(Color.BLACK);
        } else {
            jtxfDiferenca.setBackground(COR_DIF_ERRO_BG);
            jtxfDiferenca.setForeground(Color.WHITE);
        }
    }

    private boolean isRegistroAtualExcluido() {
        if (statusOperacao != STATUS_INATIVO || m_dataLancAux.estaVazio()) {
            return false;
        }
        LancamentosDados atual = m_dataLancAux.getDadosAt(intPosicao);
        return atual != null && atual.getNaoprimeiraformula() < 0L;
    }

    /**
     * Destaca visualmente em vermelho quando o registro navegado está marcado como excluído logicamente;
     * restaura aparência normal quando ativo.
     */
    private void aplicarEstiloExclusaoLogica() {
        boolean excluido = isRegistroAtualExcluido();
        boolean editando = (statusOperacao != STATUS_INATIVO);

        if (excluido && !editando) {
            jlblRegistroExcluido.setText("REGISTRO EXCLUÍDO LOGICAMENTE — clique em Excluir (F9) para reincluir");
            jlblRegistroExcluido.setVisible(true);

            for (JTextField campo : List.of(
                    jtxfClave, jtxfCodRedDebito, jtxfCodContabilDebito, jtxfNomeContaDebito,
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
            jlblRegistroExcluido.setText("");
            jlblRegistroExcluido.setVisible(false);

            Color corEditavelAtual = editando ? COR_EDITAVEL : COR_INATIVO;
            for (JTextField campo : List.of(
                    jtxfCodRedDebito, jtxfCodContabilDebito,
                    jtxfCodRedCredito, jtxfCodContabilCredito,
                    jtxfValorPartida, jtxfCodigoHistorico, jtxfComplemento)) {
                campo.setBackground(corEditavelAtual);
                campo.setForeground(Color.BLACK);
                campo.setFont(FONTE_NORMAL);
            }
            for (JTextField campo : List.of(
                    jtxfClave, jtxfNomeContaDebito, jtxfNomeContaCredito, jtxfTextoHistorico)) {
                campo.setBackground(COR_SOMENTE_LEIT);
                campo.setForeground(Color.BLACK);
                campo.setFont(FONTE_NORMAL);
            }
            jtxfCNPF.setBackground(COR_DIF_ZERO_BG);
            jtxfCNPF.setForeground(Color.BLACK);
            jtxfCNPF.setFont(FONTE_NEGRITO);
        }

        // Data é sempre imutável (somente leitura)
        jtxfDataDoLancamento.setEditable(false);
        jtxfDataDoLancamento.setBackground(COR_SOMENTE_LEIT);
        jtxfDataDoLancamento.setForeground(excluido && !editando ? COR_EXCLUIDO_FG : Color.BLACK);
        jtxfDataDoLancamento.setFont(excluido && !editando ? FONTE_NEGRITO : FONTE_NORMAL);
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
        atualizarRotuloPosicao();
    }

    // ==================== Máquina de Estados ====================

    private void aplicarEstado(int novoStatus) {
        this.statusOperacao = novoStatus;
        boolean editando = (novoStatus != STATUS_INATIVO);
        boolean temRegistros = m_dataLancAux.getRowCount() > 0;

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

        // Campos editáveis vs somente leitura (Data e Clave SEMPRE imutáveis)
        for (JTextField campo : List.of(
                jtxfCodRedDebito, jtxfCodContabilDebito,
                jtxfCodRedCredito, jtxfCodContabilCredito,
                jtxfValorPartida, jtxfCodigoHistorico, jtxfComplemento)) {
            campo.setEditable(editando);
        }
        jtxfDataDoLancamento.setEditable(false);
        jtxfClave.setEditable(false);
        jtxfNomeContaDebito.setEditable(false);
        jtxfNomeContaCredito.setEditable(false);
        jtxfTextoHistorico.setEditable(false);
        jtxfCNPF.setEditable(false);

        jtxfProcurarClave.setEditable(!editando);
        jtxfProcurarClave.setBackground(editando ? Color.LIGHT_GRAY : Color.WHITE);

        // Botões de operação
        jbtnIncluir.setEnabled(!editando);
        jbtnAlterar.setEnabled(!editando && temRegistros);
        jbtnExcluir.setEnabled(!editando && temRegistros);
        jbtnGravar.setEnabled(editando);
        jbtnCancelar.setEnabled(editando);

        // Navegação e pesquisa
        jbtnInicio.setEnabled(!editando && temRegistros);
        jbtnAnterior.setEnabled(!editando && temRegistros);
        jbtnSeguinte.setEnabled(!editando && temRegistros);
        jbtnFim.setEnabled(!editando && temRegistros);
        jbtnAchar.setEnabled(!editando && temRegistros);

        // Gravar lote definitivo e Voltar
        jbtnGravarSemExcluidos.setEnabled(!editando && temRegistros);
        jbtnVoltar.setEnabled(!editando);

        // Consultas auxiliares
        jbtnLancamentos.setEnabled(!editando);
        jbtnPlanoDeContas.setEnabled(true);
        jbtnHistoricos.setEnabled(true);

        aplicarEstiloExclusaoLogica();
    }

    // ==================== Preenchimento Bidirecional (Contas e Histórico) ====================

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
            if (codHist == 0) {
                atualizandoProgramaticamente = true;
                try {
                    jtxfTextoHistorico.setText("-");
                } finally {
                    atualizandoProgramaticamente = false;
                }
                return true;
            }
            if (codHist < 0 || uHistoricos.verificarSeCodHistExiste(codHist) != 0) {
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
            String textoHist = uHistoricos.obterTextoDoHistorico(codHist);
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
        if (m_dataLancAux.estaVazio()) {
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
        if (m_dataLancAux.estaVazio()) {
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
        if (m_dataLancAux.estaVazio()) {
            exibirTabelaVazia();
            return;
        }
        intPosicao = Math.min(m_dataLancAux.getRowCount() - 1, intPosicao + 1);
        exibirRegistro(intPosicao);
    }

    public void fim() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        if (m_dataLancAux.estaVazio()) {
            exibirTabelaVazia();
            return;
        }
        intPosicao = m_dataLancAux.getRowCount() - 1;
        exibirRegistro(intPosicao);
    }

    public void acharPorClave() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        if (m_dataLancAux.estaVazio()) {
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
        int idx = m_dataLancAux.acharPorClave(claveAlvo);
        if (idx < 0) {
            JOptionPane.showMessageDialog(
                    this, "Clave " + claveAlvo + " não encontrada no lote.", "Pesquisa por Clave", JOptionPane.INFORMATION_MESSAGE);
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

    // ==================== Operações CRUD, Exclusão Lógica (Toggle) e Gravação do Lote ====================

    public void incluirPartida() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        salvarSnapshotCampos();
        limparCamposEditaveis();

        long proximaClave = uLancamentos.calcularProximaClave();
        atualizandoProgramaticamente = true;
        try {
            jtxfDataDoLancamento.setText(ValidadorData.formatarParaExibicao(dataFixaDoLote));
            jtxfClave.setText(String.valueOf(proximaClave));
            jtxfCNPF.setText(String.valueOf(cnpfFixo));
        } finally {
            atualizandoProgramaticamente = false;
        }

        aplicarEstado(STATUS_INCLUINDO);
        jtxfCodRedDebito.requestFocus();
    }

    public void alterarPartida() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        if (m_dataLancAux.estaVazio()) {
            exibirTabelaVazia();
            return;
        }
        if (isRegistroAtualExcluido()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Este registro está marcado como excluído logicamente.\n"
                            + "Clique em Excluir (F9) novamente para reincluí-lo antes de alterar.",
                    "Registro Excluído Logicamente",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        salvarSnapshotCampos();
        aplicarEstado(STATUS_ALTERANDO);
        jtxfCodRedDebito.requestFocus();
    }

    public void cancelarOperacao() {
        if (statusOperacao == STATUS_INATIVO) {
            aplicarEstado(STATUS_INATIVO);
            return;
        }
        restaurarSnapshotCampos();
        aplicarEstado(STATUS_INATIVO);
    }

    /**
     * Exclusão Lógica (Toggle):
     * - NÃO apaga fisicamente a linha da tabela Lancamaux.
     * - Marca o registro como excluído logicamente (exibido em vermelho e excluído das somas).
     * - Clicar novamente em um registro já excluído desfaz a exclusão (reinclui).
     */
    public void alternarExclusaoLogica() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        if (m_dataLancAux.estaVazio()) {
            exibirTabelaVazia();
            return;
        }
        LancamentosDados atual = m_dataLancAux.getDadosAt(intPosicao);
        if (atual == null) {
            return;
        }

        boolean jaExcluido = atual.getNaoprimeiraformula() < 0L;
        String pergunta = jaExcluido
                ? "Este registro (Clave " + atual.getClave() + ") está excluído logicamente.\n"
                        + "Deseja desfazer a exclusão (reincluir o registro no lote e nas somas)?"
                : "Deseja marcar o registro Clave " + atual.getClave()
                        + " (Valor: " + atual.getValorpartida() + ") como excluído logicamente?\n"
                        + "(O registro permanecerá visível em vermelho e deixará de entrar nas somas.)";

        int resp = JOptionPane.showConfirmDialog(
                this,
                pergunta,
                jaExcluido ? "Reincluir Registro" : "Exclusão Lógica",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (resp != JOptionPane.YES_OPTION) {
            return;
        }

        int err = uLancamAux.alternarExclusaoLogica(atual.getClave());
        if (err != 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível alterar o estado de exclusão lógica:\n" + uLancamAux.textoDeErro(err),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        carregarRegistros(atual.getClave());
    }

    LancamentosDados montarEValidarPartidaDaTela(List<String> errosSaida) {
        // Permite preencher apenas um lado (Débito OU Crédito) deixando o outro em branco -> assume 0 / *
        normalizarContrapartidaEmBranco();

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
            // ULancamAux.validarPartidaMultipla reportará o detalhe
        }

        BigDecimal valorDebito = (debRed > 0) ? valorConvertido : BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        BigDecimal valorCredito = (credRed > 0) ? valorConvertido : BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

        String textoHist = (codHist == 0) ? "-" : jtxfTextoHistorico.getText().trim();
        String complemento = jtxfComplemento.getText().trim();

        LancamentosDados dados = new LancamentosDados(
                clave,
                dataFixaDoLote,
                debRed,
                debLongo,
                credRed,
                credLongo,
                valorDebito,
                valorCredito,
                codHist,
                complemento,
                cnpfFixo,
                nomeDeb,
                nomeCred,
                textoHist,
                valorPartidaTexto
        );

        carregarPeriodoContabil(strPeriodoInicio, strPeriodoFim);
        List<String> errosNegocio = uLancamAux.validarPartidaMultipla(
                dados, statusOperacao == STATUS_INCLUINDO, strPeriodoInicio, strPeriodoFim);
        errosSaida.addAll(errosNegocio);

        return dados;
    }

    private void normalizarContrapartidaEmBranco() {
        boolean debVazio = jtxfCodRedDebito.getText().trim().isEmpty()
                && jtxfCodContabilDebito.getText().trim().isEmpty();
        boolean credVazio = jtxfCodRedCredito.getText().trim().isEmpty()
                && jtxfCodContabilCredito.getText().trim().isEmpty();

        if (!debVazio && credVazio) {
            preencherContaZerada(jtxfCodRedCredito, jtxfCodContabilCredito, jtxfNomeContaCredito);
        } else if (debVazio && !credVazio) {
            preencherContaZerada(jtxfCodRedDebito, jtxfCodContabilDebito, jtxfNomeContaDebito);
        }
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
            erros.add("Conta de " + rotulo + ": informe o código reduzido/classificação ou 0 para contrapartida.");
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

    public void gravarPartida() {
        if (statusOperacao == STATUS_INATIVO) {
            exibirPopupNenhumaOperacao();
            return;
        }

        List<String> erros = new ArrayList<>();
        LancamentosDados dados = montarEValidarPartidaDaTela(erros);
        if (!erros.isEmpty()) {
            StringBuilder msg = new StringBuilder("Corrija os seguintes pontos antes de gravar a partida:\n\n");
            for (String erro : erros) {
                msg.append("• ").append(erro).append("\n");
            }
            JOptionPane.showMessageDialog(
                    this, msg.toString(), "Validação da Partida Múltipla", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int resultado = (statusOperacao == STATUS_INCLUINDO)
                ? uLancamAux.incluirRegistro(dados)
                : uLancamAux.alterarRegistro(dados);

        if (resultado != 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível gravar a partida em Lancamaux:\n" + uLancamAux.textoDeErro(resultado),
                    "Erro ao Gravar",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        carregarRegistros(dados.getClave());
    }

    /**
     * Botão "Gravar Sem os Registros Excluídos":
     *  - Só conclui quando Diferença == 0,00 (usando BigDecimal).
     *  - Se Diferença != 0,00, exibe aviso em popup e bloqueia.
     *  - Quando Diferença == 0,00, grava em 'lancamentos' apenas os registros NÃO marcados como excluídos.
     */
    public void gravarSemRegistrosExcluidos() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        if (m_dataLancAux.estaVazio()) {
            exibirTabelaVazia();
            return;
        }

        BigDecimal somaDebitos = m_dataLancAux.somarDebitosAtivos();
        BigDecimal somaCreditos = m_dataLancAux.somarCreditosAtivos();
        BigDecimal diferenca = somaDebitos.subtract(somaCreditos).setScale(2, RoundingMode.HALF_UP);
        int ativas = m_dataLancAux.contarRegistrosAtivos();
        int excluidas = m_dataLancAux.contarRegistrosExcluidos();

        if (ativas == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Todos os registros do lote estão marcados como excluídos logicamente.\n"
                            + "Não é possível gravar um Lançamento Múltiplo sem partidas ativas.\n"
                            + "Use [Voltar] para cancelar ou reinclua as partidas desejadas.",
                    "Gravação Bloqueada",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (diferenca.compareTo(BigDecimal.ZERO) != 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não é possível gravar o Lançamento Múltiplo: a Diferença deve ser igual a 0,00.\n\n"
                            + "Soma Débitos:  " + ULancamAux.formatarMoedaBR(somaDebitos) + "\n"
                            + "Soma Créditos: " + ULancamAux.formatarMoedaBR(somaCreditos) + "\n"
                            + "Diferença:     " + ULancamAux.formatarMoedaBR(diferenca),
                    "Lançamento Múltiplo Desbalanceado",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String resumoExcluidos = excluidas > 0
                ? "\n(" + excluidas + " registro(s) marcado(s) como excluído(s) serão descartados.)"
                : "";
        int resp = JOptionPane.showConfirmDialog(
                this,
                "Confirma gravar o Lançamento Múltiplo (CNPF " + cnpfFixo + ") na tabela 'lancamentos'?\n"
                        + "Partidas ativas: " + ativas + " | Total Débito/Crédito: " + ULancamAux.formatarMoedaBR(somaDebitos)
                        + resumoExcluidos,
                "Confirmar Gravação em Lançamentos",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (resp != JOptionPane.YES_OPTION) {
            return;
        }

        carregarPeriodoContabil(strPeriodoInicio, strPeriodoFim);
        List<String> erros = uLancamAux.gravarLancamentoMultiploSemExcluidos(strPeriodoInicio, strPeriodoFim);
        if (!erros.isEmpty()) {
            StringBuilder msg = new StringBuilder("Não foi possível concluir a gravação:\n\n");
            for (String erro : erros) {
                msg.append("• ").append(erro).append("\n");
            }
            JOptionPane.showMessageDialog(
                    this, msg.toString(), "Erro na Gravação do Lote", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Lançamento Múltiplo (CNPF " + cnpfFixo + ") gravado com sucesso em 'lancamentos'!",
                "Lançamentos Múltiplos",
                JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }

    /**
     * Botão Voltar: no módulo LancamAux (Lançamentos Múltiplos), cancela todo o lançamento múltiplo
     * (descarta o lote temporário em Lancamaux) e retorna ao módulo chamador Lancamentos.
     */
    public void voltar() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        int resp = JOptionPane.showConfirmDialog(
                this,
                "Deseja cancelar todo este Lançamento Múltiplo e voltar para Lançamentos?\n"
                        + "Todas as partidas ainda não gravadas via [Gravar Sem os Registros Excluídos] serão descartadas.",
                "Cancelar Lançamento Múltiplo",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        if (resp != JOptionPane.YES_OPTION) {
            return;
        }
        uLancamAux.esvaziarTabelaAuxiliar();
        dispose();
    }

    // ==================== Botões Auxiliares de Consulta ====================

    public void abrirConsultaLancamentos() {
        if (bloquearSeOperacaoEmCurso()) {
            return;
        }
        try (Connection dialogConn = SelectApp.connect()) {
            new ConsultarLancamentosGui(
                    LancamentosMultiplosGui.this, "Consultar Lançamentos", "Versao JDialog", dialogConn);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this, "Erro ao conectar ao banco H2:\n" + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void abrirConsultaPlanoDeContas() {
        new MostrarPlanoDeContasGui(LancamentosMultiplosGui.this, "Mostrar Plano de Contas", "Versao JDialog");
    }

    public void abrirConsultaHistoricos() {
        new MostrarHistoricosGui(LancamentosMultiplosGui.this, "Mostrar Históricos", "Versao JDialog");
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
                "Não há partidas cadastradas neste Lançamento Múltiplo.",
                "Lançamentos Múltiplos",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // ==================== Utilitários ====================

    private static long parseLongSeguro(String s) {
        try {
            String t = limpar(s);
            return t.isEmpty() ? 0L : Long.parseLong(t);
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    private static int parseIntSeguro(String s, int padrao) {
        try {
            String t = limpar(s);
            return t.isEmpty() ? padrao : Integer.parseInt(t);
        } catch (NumberFormatException e) {
            return padrao;
        }
    }

    private static BigDecimal parseBigDecimalSeguro(String s) {
        try {
            String t = limpar(s).replace(',', '.');
            return t.isEmpty()
                    ? BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP)
                    : new BigDecimal(t).setScale(2, RoundingMode.HALF_UP);
        } catch (NumberFormatException e) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
    }

    private static String limpar(String s) {
        return s == null ? "" : s.trim();
    }

    // ==================== Política de Foco ====================

    private class PoliticaFocoMultiplo extends FocusTraversalPolicy {

        private final List<Component> ordemCampos = List.of(
                jtxfCodRedDebito,
                jtxfCodContabilDebito,
                jtxfCodRedCredito,
                jtxfCodContabilCredito,
                jtxfValorPartida,
                jtxfCodigoHistorico,
                jtxfComplemento
        );

        @Override
        public Component getComponentAfter(Container focusCycleRoot, Component aComponent) {
            int idx = ordemCampos.indexOf(aComponent);
            return idx >= 0 ? ordemCampos.get((idx + 1) % ordemCampos.size()) : jtxfCodRedDebito;
        }

        @Override
        public Component getComponentBefore(Container focusCycleRoot, Component aComponent) {
            int idx = ordemCampos.indexOf(aComponent);
            return idx >= 0 ? ordemCampos.get((idx - 1 + ordemCampos.size()) % ordemCampos.size()) : jtxfComplemento;
        }

        @Override
        public Component getDefaultComponent(Container focusCycleRoot) {
            return jtxfCodRedDebito;
        }

        @Override
        public Component getLastComponent(Container focusCycleRoot) {
            return jtxfComplemento;
        }

        @Override
        public Component getFirstComponent(Container focusCycleRoot) {
            return jtxfCodRedDebito;
        }
    }

    // ==================== Execução Isolada ====================

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Teste Lançamentos Múltiplos");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            UParamVar pv = new UParamVar();
            new LancamentosMultiplosGui(
                    null, "Lançamentos Múltiplos", "Teste", null, 0L,
                    pv.obterDataInicial(), pv.obterDataFinal());
            frame.dispose();
        });
    }
}
