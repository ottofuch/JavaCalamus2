package javacalamusteste;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;

/**
 * Módulo Ramo: Importação (Java 17 LTS + Swing puro + H2).
 *
 * Atua exclusivamente como tela intermediária chamando os 3 Módulos Folha de Importação:
 * 1) Importar Plano de Contas (inclui Parâmetros Fixos e Parâmetros Variáveis)
 * 2) Importar Históricos
 * 3) Importar Lançamentos (fluxo em 2 estágios via LancamAux)
 */
public class ImportarGui extends JDialog {

    private static final Color COR_CABECALHO = new Color(34, 74, 108);
    private static final Color COR_FUNDO_PAINEL = new Color(242, 246, 250);
    private static final Font FONTE_TITULO = new Font("Dialog", Font.BOLD, 15);
    private static final Font FONTE_SUBTITULO = new Font("Dialog", Font.PLAIN, 12);
    private static final Font FONTE_BOTAO = new Font("Dialog", Font.BOLD, 12);

    private JButton jbtnPlanoDeContas;
    private JButton jbtnHistoricos;
    private JButton jbtnLancamentos;
    private JButton jbtnVoltar;

    public ImportarGui(Frame owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Importação" : title, true);
        inicializarInterface();
    }

    public ImportarGui(Frame owner, String title, String message, Connection con) {
        this(owner, title, message);
    }

    public ImportarGui(JDialog owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Importação" : title, true);
        inicializarInterface();
    }

    public ImportarGui(JDialog owner, String title, String message, Connection con) {
        this(owner, title, message);
    }

    private void inicializarInterface() {
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        // Cabeçalho
        JPanel painelTopo = new JPanel(new BorderLayout(4, 4));
        painelTopo.setBackground(COR_CABECALHO);
        painelTopo.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        JLabel lblTitulo = new JLabel("Módulo de Importação", SwingConstants.CENTER);
        lblTitulo.setFont(FONTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSubtitulo = new JLabel(
                "Selecione o módulo folha desejado (separador ';' ou '^' legado • datas AAAAMMDD)",
                SwingConstants.CENTER);
        lblSubtitulo.setFont(FONTE_SUBTITULO);
        lblSubtitulo.setForeground(new Color(220, 232, 245));

        painelTopo.add(lblTitulo, BorderLayout.NORTH);
        painelTopo.add(lblSubtitulo, BorderLayout.SOUTH);
        add(painelTopo, BorderLayout.NORTH);

        // Painel central com os 3 botões dos Módulos Folha
        JPanel painelCentro = new JPanel(new BorderLayout());
        painelCentro.setBorder(BorderFactory.createEmptyBorder(8, 18, 6, 18));

        JPanel painelBotoes = new JPanel(new GridLayout(3, 1, 8, 10));
        painelBotoes.setBackground(COR_FUNDO_PAINEL);
        painelBotoes.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Importar Dados ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)));

        jbtnPlanoDeContas = criarBotaoFolha("Importar Plano de Contas e Parâmetros (F2)");
        jbtnHistoricos    = criarBotaoFolha("Importar Históricos (F3)");
        jbtnLancamentos   = criarBotaoFolha("Importar Lançamentos via LancamAux (F5)");

        jbtnPlanoDeContas.addActionListener(e -> planoDeContas());
        jbtnHistoricos.addActionListener(e -> historicos());
        jbtnLancamentos.addActionListener(e -> lancamentos());

        painelBotoes.add(jbtnPlanoDeContas);
        painelBotoes.add(jbtnHistoricos);
        painelBotoes.add(jbtnLancamentos);

        painelCentro.add(painelBotoes, BorderLayout.CENTER);
        add(painelCentro, BorderLayout.CENTER);

        // Rodapé com Voltar
        JPanel painelRodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 10));
        jbtnVoltar = new JButton("Voltar (F4)");
        jbtnVoltar.setFont(FONTE_BOTAO);
        jbtnVoltar.setPreferredSize(new Dimension(120, 32));
        jbtnVoltar.addActionListener(e -> voltar());
        painelRodape.add(jbtnVoltar);
        add(painelRodape, BorderLayout.SOUTH);

        configurarAtalhos();

        setSize(470, 320);
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }

    private JButton criarBotaoFolha(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(FONTE_BOTAO);
        btn.setPreferredSize(new Dimension(360, 38));
        btn.setFocusPainted(false);
        return btn;
    }

    private void configurarAtalhos() {
        registrarAtalho(KeyEvent.VK_F2, "planoDeContas", this::planoDeContas);
        registrarAtalho(KeyEvent.VK_F3, "historicos", this::historicos);
        registrarAtalho(KeyEvent.VK_F5, "lancamentos", this::lancamentos);
        registrarAtalho(KeyEvent.VK_F4, "voltar", this::voltar);
        registrarAtalho(KeyEvent.VK_ESCAPE, "voltarEsc", this::voltar);
    }

    private void registrarAtalho(int keyCode, String nome, Runnable acao) {
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(keyCode, 0), nome);
        getRootPane().getActionMap().put(nome, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                acao.run();
            }
        });
    }

    // ==================== Chamadas aos 3 Módulos Folha ====================

    public void planoDeContas() {
        new ImportarPlanoDeContasGui(this, "Importar Plano de Contas", "Versao JDialog");
    }

    public void historicos() {
        new ImportarHistoricosGui(this, "Importar Históricos", "Versao JDialog");
    }

    public void lancamentos() {
        new ImportarLancamentosGui(this, "Importar Lançamentos", "Versao JDialog");
    }

    public void voltar() {
        dispose();
    }
}
