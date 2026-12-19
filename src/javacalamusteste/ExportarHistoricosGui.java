package javacalamusteste;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.sql.Connection;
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
import javax.swing.border.TitledBorder;

/**
 * Módulo Folha: Exportar Históricos (Java 17 LTS + Swing puro + H2).
 *
 * Exporta o conteúdo completo da tabela historicos para Historic.txt utilizando
 * ponto e vírgula (';') como separador de campos.
 */
public class ExportarHistoricosGui extends JDialog {

    private static final Color COR_CABECALHO = new Color(34, 74, 108);
    private static final Color COR_FUNDO_PAINEL = new Color(242, 246, 250);
    private static final Font FONTE_TITULO = new Font("Dialog", Font.BOLD, 15);
    private static final Font FONTE_BOTAO = new Font("Dialog", Font.BOLD, 12);

    private final UExportacao exportacao = new UExportacao();
    private final UHistoricos uHistoricos = new UHistoricos();

    private JLabel jlblContagem;
    private JLabel jlblStatus;
    private JButton jbtnExportar;
    private JButton jbtnVoltar;

    public ExportarHistoricosGui(Frame owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Exportar Históricos" : title, true);
        inicializarInterface();
    }

    public ExportarHistoricosGui(Frame owner, String title, String message, Connection con) {
        this(owner, title, message);
    }

    public ExportarHistoricosGui(JDialog owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Exportar Históricos" : title, true);
        inicializarInterface();
    }

    public ExportarHistoricosGui(JDialog owner, String title, String message, Connection con) {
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

        JLabel lblTitulo = new JLabel("Exportar Tabela de Históricos", SwingConstants.CENTER);
        lblTitulo.setFont(FONTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel(
                "Arquivo destino: " + UExportacao.ARQ_HISTORICOS + " (separador ';')",
                SwingConstants.CENTER);
        lblSub.setFont(new Font("Dialog", Font.PLAIN, 12));
        lblSub.setForeground(new Color(220, 232, 245));

        painelTopo.add(lblTitulo, BorderLayout.NORTH);
        painelTopo.add(lblSub, BorderLayout.SOUTH);
        add(painelTopo, BorderLayout.NORTH);

        // Conteúdo central
        JPanel painelCentro = new JPanel(new BorderLayout(8, 8));
        painelCentro.setBorder(BorderFactory.createEmptyBorder(8, 18, 6, 18));

        JPanel painelCard = new JPanel(new GridBagLayout());
        painelCard.setBackground(COR_FUNDO_PAINEL);
        painelCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Tabela historicos ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(4, 4, 10, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        long total = uHistoricos.contarLinhasTabelaHistoricos();
        jlblContagem = new JLabel(
                "Registros atualmente cadastrados em historicos: " + total,
                SwingConstants.CENTER);
        jlblContagem.setFont(new Font("Dialog", Font.BOLD, 13));
        jlblContagem.setForeground(new Color(30, 55, 80));
        painelCard.add(jlblContagem, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(4, 24, 6, 24);
        jbtnExportar = new JButton("Exportar Históricos (F2)");
        jbtnExportar.setFont(FONTE_BOTAO);
        jbtnExportar.setPreferredSize(new Dimension(260, 38));
        jbtnExportar.setFocusPainted(false);
        jbtnExportar.addActionListener(e -> exportarHistoricos());
        painelCard.add(jbtnExportar, gbc);

        jlblStatus = new JLabel("Pronto para exportar.", SwingConstants.LEFT);
        jlblStatus.setFont(new Font("Dialog", Font.PLAIN, 12));
        jlblStatus.setForeground(new Color(45, 70, 95));
        jlblStatus.setBorder(BorderFactory.createEmptyBorder(4, 4, 2, 4));

        painelCentro.add(painelCard, BorderLayout.CENTER);
        painelCentro.add(jlblStatus, BorderLayout.SOUTH);
        add(painelCentro, BorderLayout.CENTER);

        // Rodapé
        JPanel painelRodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 10));
        jbtnVoltar = new JButton("Voltar (F4)");
        jbtnVoltar.setFont(FONTE_BOTAO);
        jbtnVoltar.setPreferredSize(new Dimension(120, 32));
        jbtnVoltar.addActionListener(e -> voltar());
        painelRodape.add(jbtnVoltar);
        add(painelRodape, BorderLayout.SOUTH);

        configurarAtalhos();

        setSize(440, 280);
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }

    private void configurarAtalhos() {
        registrarAtalho(KeyEvent.VK_F2, "exportar", this::exportarHistoricos);
        registrarAtalho(KeyEvent.VK_F8, "exportarF8", this::exportarHistoricos);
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

    public void exportarHistoricos() {
        int resp = JOptionPane.showConfirmDialog(
                this,
                "Deseja exportar todos os registros da tabela Históricos para "
                        + UExportacao.ARQ_HISTORICOS + "?",
                "Confirmar Exportação",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (resp != JOptionPane.YES_OPTION) {
            return;
        }

        UExportacao.ResultadoExportacao res = exportacao.exportarHistoricos();
        jlblContagem.setText("Registros atualmente cadastrados em historicos: "
                + uHistoricos.contarLinhasTabelaHistoricos());

        if (res.sucesso()) {
            jlblStatus.setForeground(new Color(20, 110, 45));
            jlblStatus.setText("Exportado: " + res.nomeArquivo() + " (" + res.quantidadeRegistros() + " registro(s))");
            JOptionPane.showMessageDialog(
                    this,
                    res.mensagem()
                            + "\n\nArquivo: " + res.caminhoCompleto()
                            + "\nRegistros exportados: " + res.quantidadeRegistros(),
                    "Exportação Concluída",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            jlblStatus.setForeground(new Color(175, 30, 30));
            jlblStatus.setText("Exportação não concluída.");
            JOptionPane.showMessageDialog(
                    this,
                    res.mensagem(),
                    "Aviso de Exportação",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    public void voltar() {
        dispose();
    }
}
