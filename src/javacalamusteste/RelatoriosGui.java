package javacalamusteste;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

/**
 * Módulo Ramo: Menu de Relatórios do Calamus 2 (Etapa 12 — Java 17 + H2 + HTML A4).
 * Preserva todos os botões e atalhos originais (F2..F10 e F4/ESC), sem Firebird e sem .form.
 */
public class RelatoriosGui extends JDialog {

    private final JButton jbtnPlanoDeContas = new JButton("Plano de Contas  (F2)");
    private final JButton jbtnHistoricos = new JButton("Históricos  (F3)");
    private final JButton jbtnDiario = new JButton("Diário  (F5)");
    private final JButton jbtnRazao = new JButton("Razão  (F6)");
    private final JButton jbtnBalancete = new JButton("Balancete  (F7)");
    private final JButton jbtnBalanco = new JButton("Balanço  (F9)");
    private final JButton jbtnTermoDeAbertura = new JButton("Termo de Abertura  (F10)");
    private final JButton jbtnGerarNovoPeriodo = new JButton("Gerar Novo Período  (F8)");
    private final JButton jbtnVoltar = new JButton("Voltar  (F4 / ESC)");

    private final JLabel jlblDataInicialValor = new JLabel();
    private final JLabel jlblDataFinalValor = new JLabel();

    private String strInicioPeriodo = "";
    private String strFimPeriodo = "";

    // ==================== Construtores Compatíveis ====================

    public RelatoriosGui(Frame f, String title, String message, String strPeriodoInicio, String strPeriodoFim) {
        this(f, title, message, null, strPeriodoInicio, strPeriodoFim);
    }

    public RelatoriosGui(Frame f, String title, String message, Connection con, String strPeriodoInicio, String strPeriodoFim) {
        super(f, title != null && !title.isBlank() ? title : "Calamus 2 — Relatórios", true);
        this.strInicioPeriodo = URelatorioHtml.limpar(strPeriodoInicio);
        this.strFimPeriodo = URelatorioHtml.limpar(strPeriodoFim);
        inicializarDialogo(true);
    }

    public RelatoriosGui(JDialog f, String title, String message, Connection con, String strPeriodoInicio, String strPeriodoFim) {
        super(f, title != null && !title.isBlank() ? title : "Calamus 2 — Relatórios", true);
        this.strInicioPeriodo = URelatorioHtml.limpar(strPeriodoInicio);
        this.strFimPeriodo = URelatorioHtml.limpar(strPeriodoFim);
        inicializarDialogo(true);
    }

    private void inicializarDialogo(boolean exibir) {
        montarInterface();
        atualizarDatasPeriodo();
        configurarEventosEAtalhos();
        if (exibir) {
            setVisible(true);
        }
    }

    private void montarInterface() {
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // Cabeçalho
        JPanel topo = new JPanel(new BorderLayout(0, 3));
        topo.setBackground(new Color(28, 56, 92));
        topo.setBorder(new EmptyBorder(12, 16, 12, 16));
        JLabel lblTitulo = new JLabel("Módulo de Relatórios Contábeis");
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        JLabel lblSub = new JLabel("Relatórios em HTML A4 prontos para visualização interna, impressão jato de tinta/laser e PDF.");
        lblSub.setFont(new Font("Dialog", Font.PLAIN, 11));
        lblSub.setForeground(new Color(210, 226, 245));
        topo.add(lblTitulo, BorderLayout.NORTH);
        topo.add(lblSub, BorderLayout.SOUTH);
        add(topo, BorderLayout.NORTH);

        // Corpo (2 colunas: 7 relatórios à esquerda, período + Gerar Novo Período + Voltar à direita)
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setBorder(new EmptyBorder(10, 14, 12, 14));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.fill = GridBagConstraints.BOTH;

        JPanel pnlRelatorios = new JPanel(new GridLayout(7, 1, 0, 8));
        pnlRelatorios.setBorder(new CompoundBorder(
                new TitledBorder(" Relatórios Disponíveis "),
                new EmptyBorder(8, 10, 8, 10)
        ));

        Font fonteBtn = new Font("Dialog", Font.PLAIN, 12);
        for (JButton btn : new JButton[]{
                jbtnPlanoDeContas, jbtnHistoricos, jbtnDiario, jbtnRazao,
                jbtnBalancete, jbtnBalanco, jbtnTermoDeAbertura}) {
            btn.setFont(fonteBtn);
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setMargin(new Insets(6, 12, 6, 12));
            btn.setFocusable(false);
            pnlRelatorios.add(btn);
        }

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.56;
        gbc.weighty = 1.0;
        centro.add(pnlRelatorios, gbc);

        // Painel direito: Período + Gerar Novo Período + Voltar
        JPanel pnlDireito = new JPanel(new BorderLayout(0, 14));

        JPanel pnlPeriodo = new JPanel(new GridBagLayout());
        pnlPeriodo.setBorder(new CompoundBorder(
                new TitledBorder(" Período do Exercício "),
                new EmptyBorder(10, 12, 10, 12)
        ));
        GridBagConstraints gp = new GridBagConstraints();
        gp.gridx = 0;
        gp.anchor = GridBagConstraints.CENTER;
        gp.fill = GridBagConstraints.HORIZONTAL;
        gp.weightx = 1.0;
        gp.insets = new Insets(4, 2, 4, 2);

        JLabel lblIniTit = new JLabel("Data Inicial do Exercício:", SwingConstants.CENTER);
        lblIniTit.setFont(new Font("Dialog", Font.BOLD, 12));
        jlblDataInicialValor.setHorizontalAlignment(SwingConstants.CENTER);
        jlblDataInicialValor.setFont(new Font(Font.MONOSPACED, Font.BOLD, 13));
        jlblDataInicialValor.setForeground(new Color(28, 56, 92));

        JLabel lblFimTit = new JLabel("Data Final do Exercício:", SwingConstants.CENTER);
        lblFimTit.setFont(new Font("Dialog", Font.BOLD, 12));
        jlblDataFinalValor.setHorizontalAlignment(SwingConstants.CENTER);
        jlblDataFinalValor.setFont(new Font(Font.MONOSPACED, Font.BOLD, 13));
        jlblDataFinalValor.setForeground(new Color(28, 56, 92));

        jbtnGerarNovoPeriodo.setFont(new Font("Dialog", Font.BOLD, 12));
        jbtnGerarNovoPeriodo.setFocusable(false);
        jbtnGerarNovoPeriodo.setMargin(new Insets(8, 10, 8, 10));

        gp.gridy = 0; pnlPeriodo.add(lblIniTit, gp);
        gp.gridy = 1; pnlPeriodo.add(jlblDataInicialValor, gp);
        gp.gridy = 2; gp.insets = new Insets(12, 2, 4, 2); pnlPeriodo.add(lblFimTit, gp);
        gp.gridy = 3; gp.insets = new Insets(4, 2, 14, 2); pnlPeriodo.add(jlblDataFinalValor, gp);
        gp.gridy = 4; gp.insets = new Insets(8, 2, 4, 2); pnlPeriodo.add(jbtnGerarNovoPeriodo, gp);

        jbtnVoltar.setFont(new Font("Dialog", Font.BOLD, 12));
        jbtnVoltar.setFocusable(false);
        jbtnVoltar.setMargin(new Insets(8, 12, 8, 12));
        JPanel pnlVoltar = new JPanel(new BorderLayout());
        pnlVoltar.setBorder(BorderFactory.createEmptyBorder(4, 0, 0, 0));
        pnlVoltar.add(jbtnVoltar, BorderLayout.SOUTH);

        pnlDireito.add(pnlPeriodo, BorderLayout.CENTER);
        pnlDireito.add(pnlVoltar, BorderLayout.SOUTH);

        gbc.gridx = 1;
        gbc.weightx = 0.44;
        centro.add(pnlDireito, gbc);
        add(centro, BorderLayout.CENTER);

        pack();
        int larg = Math.max(getWidth() + 30, 580);
        int alt = Math.max(getHeight() + 16, 400);
        setSize(larg, alt);
        setMinimumSize(new Dimension(larg, alt));
        setLocationRelativeTo(getOwner());
    }

    private void atualizarDatasPeriodo() {
        String ini = strInicioPeriodo;
        String fim = strFimPeriodo;

        if (ini.isEmpty() || fim.isEmpty()) {
            URelatorioHtml.PeriodoReferencia ref = URelatorioHtml.obterPeriodoReferencia();
            if (ini.isEmpty()) {
                ini = ref.dataInicialAAAAMMDD();
            }
            if (fim.isEmpty()) {
                fim = ref.dataFinalAAAAMMDD();
            }
        }

        jlblDataInicialValor.setText(ini.isEmpty() ? "(Não definido)" : URelatorioHtml.formatarDataBR(ini));
        jlblDataFinalValor.setText(fim.isEmpty() ? "(Não definido)" : URelatorioHtml.formatarDataBR(fim));
    }

    private void configurarEventosEAtalhos() {
        jbtnPlanoDeContas.addActionListener(e -> planoDeContas());
        jbtnHistoricos.addActionListener(e -> historicos());
        jbtnDiario.addActionListener(e -> diario());
        jbtnRazao.addActionListener(e -> razao());
        jbtnBalancete.addActionListener(e -> balancete());
        jbtnGerarNovoPeriodo.addActionListener(e -> gerarNovoPeriodo());
        jbtnBalanco.addActionListener(e -> balanco());
        jbtnTermoDeAbertura.addActionListener(e -> termoDeAbertura());
        jbtnVoltar.addActionListener(e -> voltar());

        registrarAtalho(KeyEvent.VK_F2, "planoF2", this::planoDeContas);
        registrarAtalho(KeyEvent.VK_F3, "histF3", this::historicos);
        registrarAtalho(KeyEvent.VK_F4, "voltarF4", this::voltar);
        registrarAtalho(KeyEvent.VK_ESCAPE, "voltarEsc", this::voltar);
        registrarAtalho(KeyEvent.VK_F5, "diarioF5", this::diario);
        registrarAtalho(KeyEvent.VK_F6, "razaoF6", this::razao);
        registrarAtalho(KeyEvent.VK_F7, "balanceteF7", this::balancete);
        registrarAtalho(KeyEvent.VK_F8, "novoPeriodoF8", this::gerarNovoPeriodo);
        registrarAtalho(KeyEvent.VK_F9, "balancoF9", this::balanco);
        registrarAtalho(KeyEvent.VK_F10, "termoF10", this::termoDeAbertura);
    }

    private void registrarAtalho(int keyCode, String nome, Runnable acao) {
        JComponent root = getRootPane();
        root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(keyCode, 0), nome);
        root.getActionMap().put(nome, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                acao.run();
            }
        });
    }

    // ==================== Ações do Menu de Relatórios ====================

    public void planoDeContas() {
        new RelatorioPlanoDeContasGui(this, "Relatório — Plano de Contas", "HTML A4", null);
    }

    public void historicos() {
        new RelatorioHistoricosGui(this, "Relatório — Históricos", "HTML A4", null);
    }

    public void diario() {
        new RelatorioDiarioGui(this, "Relatório — Livro Diário", "HTML A4", null);
    }

    public void razao() {
        new RelatorioRazaoGui(this, "Relatório — Livro Razão", "HTML A4", null);
    }

    public void balancete() {
        new RelatorioBalanceteGui(this, "Relatório — Balancete de Verificação", "HTML A4", null);
    }

    public void gerarNovoPeriodo() {
        try (Connection dialogConn = SelectApp.connect()) {
            new GerarDadosBasicosGui(
                    this, "Gerar Novo Período", "Versao JDialog", dialogConn, strInicioPeriodo, strFimPeriodo);
            atualizarDatasPeriodo();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao conectar ao banco H2:\n" + ex.getMessage(),
                    "Erro de Conexão",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void balanco() {
        new RelatorioBalancoGui(this, "Relatório — Balanço Patrimonial", "HTML A4", null);
    }

    public void termoDeAbertura() {
        new RelatorioTermoDeAberturaGui(this, "Relatório — Termos de Abertura e Encerramento", "HTML A4", null);
    }

    public void voltar() {
        dispose();
    }
}
