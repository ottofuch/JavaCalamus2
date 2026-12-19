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
 * Módulo Ramo: Exportação (Java 17 LTS + Swing puro + H2).
 *
 * Atua exclusivamente como tela intermediária chamando os 5 Módulos Folha de Exportação:
 * 1) Plano de Contas
 * 2) Históricos
 * 3) Lançamentos
 * 4) Dunga
 * 5) Tabela Auxiliar de Lançamentos (LancamAux)
 */
public class ExportarGui extends JDialog {

    private static final Color COR_CABECALHO = new Color(34, 74, 108);
    private static final Color COR_FUNDO_PAINEL = new Color(242, 246, 250);
    private static final Font FONTE_TITULO = new Font("Dialog", Font.BOLD, 15);
    private static final Font FONTE_SUBTITULO = new Font("Dialog", Font.PLAIN, 12);
    private static final Font FONTE_BOTAO = new Font("Dialog", Font.BOLD, 12);

    private JButton jbtnPlanoDeContas;
    private JButton jbtnHistoricos;
    private JButton jbtnLancamentos;
    private JButton jbtnDunga;
    private JButton jbtnTabelaAuxiliar;
    private JButton jbtnVoltar;

    public ExportarGui(Frame owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Exportação" : title, true);
        inicializarInterface();
    }

    public ExportarGui(Frame owner, String title, String message, Connection con) {
        this(owner, title, message);
    }

    public ExportarGui(JDialog owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Exportação" : title, true);
        inicializarInterface();
    }

    public ExportarGui(JDialog owner, String title, String message, Connection con) {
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

        JLabel lblTitulo = new JLabel("Módulo de Exportação", SwingConstants.CENTER);
        lblTitulo.setFont(FONTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSubtitulo = new JLabel(
                "Selecione o módulo folha desejado (separador padrão ';', datas AAAAMMDD)",
                SwingConstants.CENTER);
        lblSubtitulo.setFont(FONTE_SUBTITULO);
        lblSubtitulo.setForeground(new Color(220, 232, 245));

        painelTopo.add(lblTitulo, BorderLayout.NORTH);
        painelTopo.add(lblSubtitulo, BorderLayout.SOUTH);
        add(painelTopo, BorderLayout.NORTH);

        // Painel central com os 5 botões de Módulos Folha
        JPanel painelCentro = new JPanel(new BorderLayout());
        painelCentro.setBorder(BorderFactory.createEmptyBorder(6, 18, 6, 18));

        JPanel painelBotoes = new JPanel(new GridLayout(5, 1, 8, 8));
        painelBotoes.setBackground(COR_FUNDO_PAINEL);
        painelBotoes.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Exportar Dados ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));

        jbtnPlanoDeContas = criarBotaoFolha("Plano de Contas (F2)");
        jbtnHistoricos    = criarBotaoFolha("Históricos (F3)");
        jbtnLancamentos   = criarBotaoFolha("Lançamentos (F5)");
        jbtnDunga         = criarBotaoFolha("Dunga — Saldo Inicial / Movimento / Saldo Final (F6)");
        jbtnTabelaAuxiliar = criarBotaoFolha("Tabela Auxiliar de Lançamentos — LancamAux (F7)");

        jbtnPlanoDeContas.addActionListener(e -> abrirPlanoDeContas());
        jbtnHistoricos.addActionListener(e -> abrirHistoricos());
        jbtnLancamentos.addActionListener(e -> abrirLancamentos());
        jbtnDunga.addActionListener(e -> abrirDunga());
        jbtnTabelaAuxiliar.addActionListener(e -> abrirTabelaAuxiliar());

        painelBotoes.add(jbtnPlanoDeContas);
        painelBotoes.add(jbtnHistoricos);
        painelBotoes.add(jbtnLancamentos);
        painelBotoes.add(jbtnDunga);
        painelBotoes.add(jbtnTabelaAuxiliar);

        painelCentro.add(painelBotoes, BorderLayout.CENTER);
        add(painelCentro, BorderLayout.CENTER);

        // Rodapé com botão Voltar
        JPanel painelRodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 10));
        jbtnVoltar = new JButton("Voltar (F4)");
        jbtnVoltar.setFont(FONTE_BOTAO);
        jbtnVoltar.setPreferredSize(new Dimension(120, 32));
        jbtnVoltar.addActionListener(e -> voltar());
        painelRodape.add(jbtnVoltar);
        add(painelRodape, BorderLayout.SOUTH);

        configurarAtalhosTeclado();

        setSize(480, 385);
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }

    private JButton criarBotaoFolha(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(FONTE_BOTAO);
        btn.setPreferredSize(new Dimension(380, 36));
        btn.setFocusPainted(false);
        return btn;
    }

    private void configurarAtalhosTeclado() {
        registrarAtalho(KeyEvent.VK_F2, "exportarPlanoDeContas", this::abrirPlanoDeContas);
        registrarAtalho(KeyEvent.VK_F3, "exportarHistoricos", this::abrirHistoricos);
        registrarAtalho(KeyEvent.VK_F4, "voltar", this::voltar);
        registrarAtalho(KeyEvent.VK_ESCAPE, "voltarEsc", this::voltar);
        registrarAtalho(KeyEvent.VK_F5, "exportarLancamentos", this::abrirLancamentos);
        registrarAtalho(KeyEvent.VK_F6, "exportarDunga", this::abrirDunga);
        registrarAtalho(KeyEvent.VK_F7, "exportarLancamAux", this::abrirTabelaAuxiliar);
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

    // ==================== Chamadas aos 5 Módulos Folha ====================

    public void abrirPlanoDeContas() {
        new ExportarPlanoDeContasGui(this, "Exportar Plano de Contas", "Versao JDialog");
    }

    public void abrirHistoricos() {
        new ExportarHistoricosGui(this, "Exportar Históricos", "Versao JDialog");
    }

    public void abrirLancamentos() {
        new ExportarLancamentosGui(this, "Exportar Lançamentos", "Versao JDialog");
    }

    public void abrirDunga() {
        new DungaGui(this, "Exportar Dunga", "Versao JDialog");
    }

    public void abrirTabelaAuxiliar() {
        new ExportarLancamAuxGui(this, "Exportar Tabela Auxiliar de Lançamentos", "Versao JDialog");
    }

    public void voltar() {
        dispose();
    }
}
