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
import java.math.BigDecimal;
import java.sql.Connection;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;

/**
 * Módulo Folha: Exportar Tabela Auxiliar de Lançamentos — LancamAux
 * (Java 17 LTS + Swing puro + H2 + BigDecimal).
 *
 * Exporta os registros momentaneamente armazenados na tabela Lancamaux para Lancamen.txt
 * com separador ';', datas AAAAMMDD e valores em BigDecimal.
 */
public class ExportarLancamAuxGui extends JDialog {

    private static final Color COR_CABECALHO = new Color(34, 74, 108);
    private static final Color COR_FUNDO_PAINEL = new Color(242, 246, 250);
    private static final Font FONTE_TITULO = new Font("Dialog", Font.BOLD, 15);
    private static final Font FONTE_BOTAO = new Font("Dialog", Font.BOLD, 12);
    private static final Font FONTE_CAMPO = new Font("Monospaced", Font.BOLD, 13);

    private final UExportacao exportacao = new UExportacao();
    private final ULancamAux uLancamAux = new ULancamAux();

    private JTextField jtxfQuantidade;
    private JTextField jtxfSomaDebitos;
    private JTextField jtxfSomaCreditos;
    private JTextField jtxfDiferenca;
    private JLabel jlblStatus;
    private JButton jbtnExportar;
    private JButton jbtnVoltar;

    public ExportarLancamAuxGui(Frame owner, String title, String message) {
        super(owner, title == null || title.isBlank()
                ? "Exportar Tabela Auxiliar de Lançamentos" : title, true);
        inicializarInterface();
    }

    public ExportarLancamAuxGui(Frame owner, String title, String message, Connection con) {
        this(owner, title, message);
    }

    public ExportarLancamAuxGui(JDialog owner, String title, String message) {
        super(owner, title == null || title.isBlank()
                ? "Exportar Tabela Auxiliar de Lançamentos" : title, true);
        inicializarInterface();
    }

    public ExportarLancamAuxGui(JDialog owner, String title, String message, Connection con) {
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

        JLabel lblTitulo = new JLabel("Exportar Tabela Auxiliar de Lançamentos (LancamAux)", SwingConstants.CENTER);
        lblTitulo.setFont(FONTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel(
                "Arquivo destino: " + UExportacao.ARQ_LANCAM_AUX + " • Separador ';' • Datas AAAAMMDD",
                SwingConstants.CENTER);
        lblSub.setFont(new Font("Dialog", Font.PLAIN, 12));
        lblSub.setForeground(new Color(220, 232, 245));

        painelTopo.add(lblTitulo, BorderLayout.NORTH);
        painelTopo.add(lblSub, BorderLayout.SOUTH);
        add(painelTopo, BorderLayout.NORTH);

        // Resumo de Lancamaux
        JPanel painelCentro = new JPanel(new BorderLayout(8, 8));
        painelCentro.setBorder(BorderFactory.createEmptyBorder(8, 18, 6, 18));

        JPanel painelResumo = new JPanel(new GridLayout(4, 2, 8, 8));
        painelResumo.setBackground(COR_FUNDO_PAINEL);
        painelResumo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Situação Atual da Tabela LancamAux ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));

        jtxfQuantidade   = criarCampoSomenteLeitura();
        jtxfSomaDebitos  = criarCampoSomenteLeitura();
        jtxfSomaCreditos = criarCampoSomenteLeitura();
        jtxfDiferenca    = criarCampoSomenteLeitura();

        painelResumo.add(new JLabel("Registros em LancamAux:"));
        painelResumo.add(jtxfQuantidade);
        painelResumo.add(new JLabel("Soma Débitos (R$):"));
        painelResumo.add(jtxfSomaDebitos);
        painelResumo.add(new JLabel("Soma Créditos (R$):"));
        painelResumo.add(jtxfSomaCreditos);
        painelResumo.add(new JLabel("Diferença (Débito - Crédito):"));
        painelResumo.add(jtxfDiferenca);

        jlblStatus = new JLabel("Pronto para exportar.", SwingConstants.LEFT);
        jlblStatus.setFont(new Font("Dialog", Font.PLAIN, 12));
        jlblStatus.setForeground(new Color(45, 70, 95));
        jlblStatus.setBorder(BorderFactory.createEmptyBorder(4, 4, 2, 4));

        painelCentro.add(painelResumo, BorderLayout.CENTER);
        painelCentro.add(jlblStatus, BorderLayout.SOUTH);
        add(painelCentro, BorderLayout.CENTER);

        // Rodapé
        JPanel painelRodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 10));
        jbtnExportar = new JButton("Exportar LancamAux (F8)");
        jbtnExportar.setFont(FONTE_BOTAO);
        jbtnExportar.setPreferredSize(new Dimension(200, 34));
        jbtnExportar.addActionListener(e -> exportar());

        jbtnVoltar = new JButton("Voltar (F4)");
        jbtnVoltar.setFont(FONTE_BOTAO);
        jbtnVoltar.setPreferredSize(new Dimension(120, 34));
        jbtnVoltar.addActionListener(e -> voltar());

        painelRodape.add(jbtnExportar);
        painelRodape.add(jbtnVoltar);
        add(painelRodape, BorderLayout.SOUTH);

        configurarAtalhos();
        atualizarResumo();

        setSize(490, 330);
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }

    private JTextField criarCampoSomenteLeitura() {
        JTextField tf = new JTextField();
        tf.setEditable(false);
        tf.setFocusable(false);
        tf.setHorizontalAlignment(SwingConstants.RIGHT);
        tf.setFont(FONTE_CAMPO);
        tf.setBackground(Color.WHITE);
        return tf;
    }

    private void configurarAtalhos() {
        registrarAtalho(KeyEvent.VK_F8, "exportarF8", this::exportar);
        registrarAtalho(KeyEvent.VK_F2, "exportarF2", this::exportar);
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

    private void atualizarResumo() {
        long qtd = uLancamAux.verSeTabelaLancamAuxVazia();
        BigDecimal somaDeb = uLancamAux.somarColunaBigDecimal(
                "SELECT COALESCE(SUM(valordebito), 0) FROM Lancamaux");
        BigDecimal somaCred = uLancamAux.somarColunaBigDecimal(
                "SELECT COALESCE(SUM(valorcredito), 0) FROM Lancamaux");
        BigDecimal dif = somaDeb.subtract(somaCred);

        jtxfQuantidade.setText(String.valueOf(qtd));
        jtxfSomaDebitos.setText(UExportacao.formatarMoedaBR(somaDeb));
        jtxfSomaCreditos.setText(UExportacao.formatarMoedaBR(somaCred));
        jtxfDiferenca.setText(UExportacao.formatarMoedaBR(dif));
        jtxfDiferenca.setForeground(dif.compareTo(BigDecimal.ZERO) == 0
                ? new Color(20, 110, 45) : new Color(175, 30, 30));
    }

    public void exportar() {
        atualizarResumo();
        int resp = JOptionPane.showConfirmDialog(
                this,
                "Deseja exportar todos os registros atualmente armazenados na tabela LancamAux\n"
                        + "para o arquivo " + UExportacao.ARQ_LANCAM_AUX + "?",
                "Confirmar Exportação",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (resp != JOptionPane.YES_OPTION) {
            return;
        }

        UExportacao.ResultadoExportacao res = exportacao.exportarTabelaAuxiliarLancamAux();
        if (res.sucesso()) {
            jlblStatus.setForeground(new Color(20, 110, 45));
            jlblStatus.setText("Exportado: " + res.nomeArquivo() + " (" + res.quantidadeRegistros() + " registro(s))");
            JOptionPane.showMessageDialog(
                    this,
                    res.mensagem()
                            + "\n\nArquivo: " + res.caminhoCompleto()
                            + "\nRegistros exportados: " + res.quantidadeRegistros()
                            + "\nSoma Débitos: R$ " + UExportacao.formatarMoedaBR(res.somaDebitos())
                            + "\nSoma Créditos: R$ " + UExportacao.formatarMoedaBR(res.somaCreditos())
                            + "\nDiferença: R$ " + UExportacao.formatarMoedaBR(res.diferenca()),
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
