package javacalamusteste;

import java.awt.AWTKeyStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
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
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.TitledBorder;

/**
 * Módulo Ramo: F10 Ferramentas (FerramentasGui).
 * Acessado pelo botão F10 Ferramentas no Módulo Raiz (JavaCalamusTeste).
 *
 * Java 17 LTS + H2 Database (SelectApp) + Swing 100% em código puro (sem .form).
 * Botões obsoletos eliminados: Compactar Base de Dados, Reparar Base de Dados e
 * Impressão em Linha de Comando.
 */
public class FerramentasGui extends JDialog {

    JPanel contentPane;

    JButton jbtnEncerramentoDoExercicio     = new JButton();
    JButton jbtnGerarDadosBasicos           = new JButton();
    JButton jbtnExcluirFaixaDeRegistros     = new JButton();
    JButton jbtnExcluirRegistrosDeUmPeriodo = new JButton();
    JButton jbtnLancamentosMultiplos        = new JButton();
    JButton jbtnEsvaziarTabelaAuxiliar      = new JButton();
    JButton jbtnZerarValoresDoPlanoDeContas = new JButton();
    JButton jbtnConferenciasDiversas        = new JButton();
    JButton jbtnVoltar                      = new JButton();

    JPanel jPanel1 = new JPanel();
    TitledBorder titledBorder1;
    JButton jbtnVerificarCorrespondencia = new JButton();
    JLabel jlblEntreCodigoReduzido       = new JLabel();
    JLabel jlblECodigoContabil           = new JLabel();

    String strInicioPeriodo = "";
    String strFimPeriodo    = "";

    private final UParamVar uParamVar       = new UParamVar();
    private final ULancamAux uLancamAux     = new ULancamAux();
    private final ULancamentos uLancamentos = new ULancamentos();
    private final UPlanoContas uPlanoContas = new UPlanoContas();

    private MyOwnFocusTraversalPolicy newPolicy;

    // ==================== Construtores ====================

    public FerramentasGui(
            Frame f, String title, String message, String strPeriodoInicio, String strPeriodoFim) {
        super(f, title == null || title.isBlank() ? "Ferramentas" : title, true);
        carregarPeriodo(strPeriodoInicio, strPeriodoFim);
        executarFerramentasGui();
    }

    public FerramentasGui(
            Frame f, String title, String message, Connection con,
            String strPeriodoInicio, String strPeriodoFim) {
        this(f, title, message, strPeriodoInicio, strPeriodoFim);
    }

    public FerramentasGui(
            JDialog f, String title, String message, Connection con,
            String strPeriodoInicio, String strPeriodoFim) {
        super(f, title == null || title.isBlank() ? "Ferramentas" : title, true);
        carregarPeriodo(strPeriodoInicio, strPeriodoFim);
        executarFerramentasGui();
    }

    public FerramentasGui(
            JDialog f, String title, String message, String strPeriodoInicio, String strPeriodoFim) {
        this(f, title, message, null, strPeriodoInicio, strPeriodoFim);
    }

    // ==================== Inicialização ====================

    private void carregarPeriodo(String inicioInformado, String fimInformado) {
        String ini = ValidadorData.paraAAAAMMDD(inicioInformado);
        String fim = ValidadorData.paraAAAAMMDD(fimInformado);
        if (ini == null || ini.isBlank()) {
            ini = ValidadorData.paraAAAAMMDD(uParamVar.obterDataInicial());
        }
        if (fim == null || fim.isBlank()) {
            fim = ValidadorData.paraAAAAMMDD(uParamVar.obterDataFinal());
        }
        this.strInicioPeriodo = ini != null ? ini : "";
        this.strFimPeriodo    = fim != null ? fim : "";
    }

    private void executarFerramentasGui() {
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

        setVisible(true);
    }

    private void montarInterface() {
        contentPane = (JPanel) getContentPane();
        contentPane.setLayout(null);

        Font fonteBotao = new Font("Dialog", Font.PLAIN, 11);
        Insets margemMin = new Insets(2, 1, 2, 1);

        titledBorder1 = new TitledBorder(
                BorderFactory.createEtchedBorder(Color.white, new Color(148, 145, 140)),
                " Conferência entre Códigos ",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                fonteBotao);

        setSize(new Dimension(586, 375));
        setTitle("Calamus 2 - Ferramentas (F10)");
        setResizable(false);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        Dimension frameSize = getSize();
        setLocation(
                Math.max(0, (screenSize.width - frameSize.width) / 2),
                Math.max(0, (screenSize.height - frameSize.height) / 2));

        int intDistVertical = 18;
        int intLinha = 28;

        // Coluna esquerda (5 botões mantidos; Compactar e Reparar eliminados)
        configurarBotao(jbtnEncerramentoDoExercicio, "Encerramento do Exercício (F2)",
                42, intLinha, 215, 28, fonteBotao, margemMin);

        intLinha += 28 + intDistVertical;
        configurarBotao(jbtnGerarDadosBasicos, "Gerar Novo Período (F3)",
                42, intLinha, 215, 28, fonteBotao, margemMin);

        intLinha += 28 + intDistVertical;
        configurarBotao(jbtnLancamentosMultiplos, "Editar LancamAux (F5)",
                42, intLinha, 215, 28, fonteBotao, margemMin);

        intLinha += 28 + intDistVertical;
        configurarBotao(jbtnExcluirFaixaDeRegistros, "Excluir Faixa de Registros (F9)",
                42, intLinha, 215, 28, fonteBotao, margemMin);

        intLinha += 28 + intDistVertical;
        configurarBotao(jbtnExcluirRegistrosDeUmPeriodo, "Excluir Registros de um Período (F10)",
                42, intLinha, 215, 28, fonteBotao, margemMin);

        // Coluna direita (Impressão em Linha de Comando eliminada)
        intLinha = 28;
        configurarBotao(jbtnEsvaziarTabelaAuxiliar, "Esvaziar Tabela Auxiliar (F6)",
                306, intLinha, 215, 28, fonteBotao, margemMin);

        intLinha += 28 + 14;
        jPanel1.setBorder(titledBorder1);
        jPanel1.setBounds(new Rectangle(290, intLinha, 248, 96));
        jPanel1.setFont(fonteBotao);
        jPanel1.setLayout(null);

        jlblEntreCodigoReduzido.setText("Verificar correspondência entre Código");
        jlblEntreCodigoReduzido.setBounds(new Rectangle(18, 20, 215, 15));
        jlblEntreCodigoReduzido.setFont(fonteBotao);

        jlblECodigoContabil.setText("Reduzido e Código Contábil");
        jlblECodigoContabil.setBounds(new Rectangle(18, 36, 215, 15));
        jlblECodigoContabil.setFont(fonteBotao);

        configurarBotao(jbtnVerificarCorrespondencia, "Conferência entre Códigos (F7)",
                16, 58, 215, 26, fonteBotao, margemMin);

        jPanel1.add(jlblEntreCodigoReduzido);
        jPanel1.add(jlblECodigoContabil);
        jPanel1.add(jbtnVerificarCorrespondencia);

        intLinha += 96 + 14;
        configurarBotao(jbtnZerarValoresDoPlanoDeContas, "Zerar Valores do Plano de Contas (F11)",
                306, intLinha, 215, 28, fonteBotao, margemMin);

        intLinha += 28 + 14;
        configurarBotao(jbtnConferenciasDiversas, "Conferências Diversas (F8)",
                306, intLinha, 215, 28, fonteBotao, margemMin);

        // Botão Voltar (F4) centralizado no rodapé
        int posXVoltar = (frameSize.width - 120) / 2;
        configurarBotao(jbtnVoltar, "Voltar (F4)", posXVoltar, 290, 120, 28, fonteBotao, margemMin);

        contentPane.add(jbtnEncerramentoDoExercicio);
        contentPane.add(jbtnGerarDadosBasicos);
        contentPane.add(jbtnLancamentosMultiplos);
        contentPane.add(jbtnExcluirFaixaDeRegistros);
        contentPane.add(jbtnExcluirRegistrosDeUmPeriodo);
        contentPane.add(jbtnEsvaziarTabelaAuxiliar);
        contentPane.add(jPanel1);
        contentPane.add(jbtnZerarValoresDoPlanoDeContas);
        contentPane.add(jbtnConferenciasDiversas);
        contentPane.add(jbtnVoltar);

        // Listeners
        jbtnEncerramentoDoExercicio.addActionListener(e -> encerramentoDoExercicio());
        jbtnGerarDadosBasicos.addActionListener(e -> gerarDadosBasicos());
        jbtnVoltar.addActionListener(e -> voltar());
        jbtnLancamentosMultiplos.addActionListener(e -> lancamentosMultiplos());
        jbtnEsvaziarTabelaAuxiliar.addActionListener(e -> esvaziarTabelaAuxiliar());
        jbtnVerificarCorrespondencia.addActionListener(e -> verificarCorrespondencia());
        jbtnConferenciasDiversas.addActionListener(e -> conferenciasDiversas());
        jbtnExcluirFaixaDeRegistros.addActionListener(e -> excluirFaixaDeRegistros());
        jbtnExcluirRegistrosDeUmPeriodo.addActionListener(e -> excluirRegistrosDeUmPeriodo());
        jbtnZerarValoresDoPlanoDeContas.addActionListener(e -> zerarValoresDoPlanoDeContas());
    }

    private void configurarBotao(
            JButton botao, String texto, int x, int y, int largura, int altura,
            Font fonte, Insets margem) {
        botao.setBounds(new Rectangle(x, y, largura, altura));
        botao.setMargin(margem);
        botao.setText(texto);
        botao.setFont(fonte);
        botao.setFocusable(false);
    }

    private void configurarAtalhosTeclado() {
        registrarAtalho(KeyEvent.VK_F2,     "encerramento",    this::encerramentoDoExercicio);
        registrarAtalho(KeyEvent.VK_F3,     "gerarPeriodo",    this::gerarDadosBasicos);
        registrarAtalho(KeyEvent.VK_F4,     "voltarF4",        this::voltar);
        registrarAtalho(KeyEvent.VK_ESCAPE, "voltarEsc",       this::voltar);
        registrarAtalho(KeyEvent.VK_F5,     "editarLancamAux", this::lancamentosMultiplos);
        registrarAtalho(KeyEvent.VK_F6,     "esvaziarAux",     this::esvaziarTabelaAuxiliar);
        registrarAtalho(KeyEvent.VK_F7,     "conferirCodigos", this::verificarCorrespondencia);
        registrarAtalho(KeyEvent.VK_F8,     "conferencias",    this::conferenciasDiversas);
        registrarAtalho(KeyEvent.VK_F9,     "excluirFaixa",    this::excluirFaixaDeRegistros);
        registrarAtalho(KeyEvent.VK_F10,    "excluirPeriodo",  this::excluirRegistrosDeUmPeriodo);
        registrarAtalho(KeyEvent.VK_F11,    "zerarValoresPC",  this::zerarValoresDoPlanoDeContas);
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

    // ==================== Ações dos Módulos ====================

    /** F2: Encerramento do Exercício */
    public void encerramentoDoExercicio() {
        new EncerramentoDoExercicioGui(
                FerramentasGui.this, "Encerramento do Exercício", "Versao JDialog");
    }

    /** F3: Gerar Novo Período */
    public void gerarDadosBasicos() {
        new GerarDadosBasicosGui(
                FerramentasGui.this, "Gerar Novo Período", "Versao JDialog",
                null, strInicioPeriodo, strFimPeriodo);
    }

    /** F4: Voltar */
    public void voltar() {
        dispose();
    }

    /** F5: Editar LancamAux (já migrado) */
    public void lancamentosMultiplos() {
        new EditarLancamAuxGui(FerramentasGui.this, "Editar LancamAux", "Versao JDialog");
    }

    /** F6: Esvaziar Tabela Auxiliar (Lancamaux) */
    public void esvaziarTabelaAuxiliar() {
        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja mesmo esvaziar a Tabela Auxiliar de Lançamentos (LancamAux)?",
                "Confirmar Esvaziamento",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        int erro = uLancamAux.esvaziarTabelaAuxiliar();
        if (erro > 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível esvaziar a tabela LancamAux:\n" + uLancamAux.textoDeErro(erro),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Tabela Auxiliar de Lançamentos (LancamAux) esvaziada com sucesso.",
                "Esvaziar Tabela Auxiliar",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /** F7: Conferência entre Código Reduzido e Código Contábil */
    public void verificarCorrespondencia() {
        String resultado = uLancamentos.VerificarCorrespondenciaCodReduzidoCodContabil(null);
        String limpo = resultado == null ? "" : resultado.trim();

        if ("OK".equalsIgnoreCase(limpo) || "Sem Erros".equalsIgnoreCase(limpo)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Conferência concluída sem erros: todos os lançamentos possuem correspondência exata\n"
                            + "entre Código Reduzido e Código Contábil no Plano de Contas.",
                    "Conferência entre Códigos",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Divergências encontradas entre Código Reduzido e Código Contábil:\n\n" + limpo,
                    "Divergências Encontradas",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /** F8: Conferências Diversas */
    public void conferenciasDiversas() {
        try (Connection dialogConn = SelectApp.connect()) {
            new ConferenciasDiversasGui(
                    FerramentasGui.this, "Conferências Diversas", "Versao JDialog", dialogConn);
        } catch (SQLException ex) {
            exibirErroConexao(ex);
        }
    }

    /** F9: Excluir Faixa de Registros por Claves */
    public void excluirFaixaDeRegistros() {
        try (Connection dialogConn = SelectApp.connect()) {
            new ExcluirFaixaDeRegistrosPorClavesGui(
                    FerramentasGui.this, "Excluir Faixa de Registros por Claves", "Versao JDialog", dialogConn);
        } catch (SQLException ex) {
            exibirErroConexao(ex);
        }
    }

    /** F10: Excluir Registros de um Período */
    public void excluirRegistrosDeUmPeriodo() {
        try (Connection dialogConn = SelectApp.connect()) {
            new ExcluirRegistrosDeumPeriodoGui(
                    FerramentasGui.this, "Excluir Registros de um Período", "Versao JDialog", dialogConn);
        } catch (SQLException ex) {
            exibirErroConexao(ex);
        }
    }

    /** F11: Zerar Valores do Plano de Contas */
    public void zerarValoresDoPlanoDeContas() {
        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja mesmo zerar todos os campos de valor da tabela do Plano de Contas?",
                "Confirmar Operação",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        int erro = uPlanoContas.zerarTodosCamposDeValorDoPlanoDeContas(null);
        if (erro > 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao zerar os valores do Plano de Contas (código " + erro + ").",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Todos os campos de valor do Plano de Contas foram zerados com sucesso.",
                "Valores do Plano de Contas",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void exibirErroConexao(SQLException ex) {
        JOptionPane.showMessageDialog(
                this,
                "Erro ao conectar ao banco H2:\n" + ex.getMessage(),
                "Erro de Conexão",
                JOptionPane.ERROR_MESSAGE);
    }

    // ==================== Política de Foco ====================

    class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy {
        @Override
        public Component getComponentAfter(Container focusCycleRoot, Component aComponent) {
            return FerramentasGui.this;
        }

        @Override
        public Component getComponentBefore(Container focusCycleRoot, Component aComponent) {
            return FerramentasGui.this;
        }

        @Override
        public Component getDefaultComponent(Container focusCycleRoot) {
            return FerramentasGui.this;
        }

        @Override
        public Component getLastComponent(Container focusCycleRoot) {
            return FerramentasGui.this;
        }

        @Override
        public Component getFirstComponent(Container focusCycleRoot) {
            return FerramentasGui.this;
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Teste Ferramentas");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            UParamVar pv = new UParamVar();
            new FerramentasGui(
                    frame, "Ferramentas", "Versao JDialog",
                    pv.obterDataInicial(), pv.obterDataFinal());
            frame.dispose();
        });
    }
}
