package javacalamusteste;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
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
 * Módulo Folha: Exportar Lançamentos (Java 17 LTS + Swing puro + H2 + BigDecimal).
 *
 * Modos de exportação (todos para Lancamen.txt com separador ';' e datas AAAAMMDD):
 * 1) Toda Tabela: exporta toda a tabela lancamentos.
 * 2) De um Período: exibe Data Inicial e Data Final (validadas via ValidadorData nos formatos
 *    aaaammdd, ddmmaa, ddmmaaaa ou dd/mm/aaaa) + botão de confirmação.
 * 3) De um Lançamento Múltiplo: exibe campo CNPF (naoprimeiraformula) + botão para localizar e exportar.
 */
public class ExportarLancamentosGui extends JDialog {

    private static final Color COR_CABECALHO = new Color(34, 74, 108);
    private static final Color COR_PAINEL_MODOS = new Color(235, 243, 248);
    private static final Color COR_PAINEL_PERIODO = new Color(246, 241, 250);
    private static final Color COR_PAINEL_CNPF = new Color(236, 248, 246);
    private static final Font FONTE_TITULO = new Font("Dialog", Font.BOLD, 15);
    private static final Font FONTE_BOTAO = new Font("Dialog", Font.BOLD, 12);
    private static final Font FONTE_MOEDA = new Font("Monospaced", Font.BOLD, 13);

    private final UExportacao exportacao = new UExportacao();

    private JButton jbtnTodaTabela;
    private JButton jbtnDeUmPeriodo;
    private JButton jbtnDeUmLancamentoMultiplo;

    private JPanel jpnlPeriodo;
    private JTextField jtxfDataInicial;
    private JTextField jtxfDataFinal;
    private JButton jbtnConfirmarPeriodo;

    private JPanel jpnlCnpf;
    private JTextField jtxfCnpf;
    private JButton jbtnConfirmarCnpf;

    private JTextField jtxfTotalDebitos;
    private JTextField jtxfTotalCreditos;
    private JTextField jtxfDiferenca;
    private JLabel jlblStatus;
    private JButton jbtnVoltar;

    public ExportarLancamentosGui() {
        this((Frame) null, "Exportar Lançamentos", "Versao JDialog");
    }

    public ExportarLancamentosGui(Frame owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Exportar Lançamentos" : title, true);
        inicializarInterface();
    }

    public ExportarLancamentosGui(Frame owner, String title, String message, Connection con) {
        this(owner, title, message);
    }

    public ExportarLancamentosGui(JDialog owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Exportar Lançamentos" : title, true);
        inicializarInterface();
    }

    public ExportarLancamentosGui(JDialog owner, String title, String message, Connection con) {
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

        JLabel lblTitulo = new JLabel("Exportar Lançamentos", SwingConstants.CENTER);
        lblTitulo.setFont(FONTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel(
                "Arquivo destino: " + UExportacao.ARQ_LANCAMENTOS + " • Separador ';' • Datas AAAAMMDD",
                SwingConstants.CENTER);
        lblSub.setFont(new Font("Dialog", Font.PLAIN, 12));
        lblSub.setForeground(new Color(220, 232, 245));

        painelTopo.add(lblTitulo, BorderLayout.NORTH);
        painelTopo.add(lblSub, BorderLayout.SOUTH);
        add(painelTopo, BorderLayout.NORTH);

        // Área central: 3 colunas (Modos | Período | CNPF)
        JPanel painelCentro = new JPanel(new BorderLayout(10, 10));
        painelCentro.setBorder(BorderFactory.createEmptyBorder(6, 16, 4, 16));

        JPanel painelSuperior = new JPanel(new GridLayout(1, 3, 10, 0));
        painelSuperior.add(criarPainelModos());
        painelSuperior.add(criarPainelPeriodo());
        painelSuperior.add(criarPainelCnpf());

        painelCentro.add(painelSuperior, BorderLayout.CENTER);
        painelCentro.add(criarPainelSomas(), BorderLayout.SOUTH);
        add(painelCentro, BorderLayout.CENTER);

        // Rodapé
        JPanel painelRodape = new JPanel(new BorderLayout(10, 0));
        painelRodape.setBorder(BorderFactory.createEmptyBorder(2, 16, 10, 16));

        jlblStatus = new JLabel("Escolha uma das opções de exportação.", SwingConstants.LEFT);
        jlblStatus.setFont(new Font("Dialog", Font.PLAIN, 12));
        jlblStatus.setForeground(new Color(45, 70, 95));

        jbtnVoltar = new JButton("Voltar (F4)");
        jbtnVoltar.setFont(FONTE_BOTAO);
        jbtnVoltar.setPreferredSize(new Dimension(120, 32));
        jbtnVoltar.addActionListener(e -> voltar());

        painelRodape.add(jlblStatus, BorderLayout.CENTER);
        painelRodape.add(jbtnVoltar, BorderLayout.EAST);
        add(painelRodape, BorderLayout.SOUTH);

        jpnlPeriodo.setVisible(false);
        jpnlCnpf.setVisible(false);

        configurarAtalhos();

        setSize(760, 415);
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }

    private JPanel criarPainelModos() {
        JPanel painel = new JPanel(new GridLayout(3, 1, 8, 10));
        painel.setBackground(COR_PAINEL_MODOS);
        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Modo de Exportação ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        jbtnTodaTabela = new JButton("Toda Tabela (F2)");
        jbtnDeUmPeriodo = new JButton("De um Período (F3)");
        jbtnDeUmLancamentoMultiplo = new JButton("De um Lançamento Múltiplo (F5)");

        for (JButton b : new JButton[]{jbtnTodaTabela, jbtnDeUmPeriodo, jbtnDeUmLancamentoMultiplo}) {
            b.setFont(FONTE_BOTAO);
            b.setFocusPainted(false);
        }

        jbtnTodaTabela.addActionListener(e -> todaTabela());
        jbtnDeUmPeriodo.addActionListener(e -> exibirModoPeriodo());
        jbtnDeUmLancamentoMultiplo.addActionListener(e -> exibirModoCnpf());

        painel.add(jbtnTodaTabela);
        painel.add(jbtnDeUmPeriodo);
        painel.add(jbtnDeUmLancamentoMultiplo);
        return painel;
    }

    private JPanel criarPainelPeriodo() {
        jpnlPeriodo = new JPanel(new GridBagLayout());
        jpnlPeriodo.setBackground(COR_PAINEL_PERIODO);
        jpnlPeriodo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Período (Datas) ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(3, 2, 3, 2);

        gbc.gridy = 0;
        jpnlPeriodo.add(new JLabel("Data Inicial (ddmmaa / ddmmaaaa / aaaammdd):"), gbc);

        gbc.gridy = 1;
        jtxfDataInicial = new JTextField(12);
        jtxfDataInicial.setFont(new Font("Monospaced", Font.PLAIN, 13));
        jtxfDataInicial.addActionListener(e -> jtxfDataFinal.requestFocusInWindow());
        jpnlPeriodo.add(jtxfDataInicial, gbc);

        gbc.gridy = 2;
        jpnlPeriodo.add(new JLabel("Data Final:"), gbc);

        gbc.gridy = 3;
        jtxfDataFinal = new JTextField(12);
        jtxfDataFinal.setFont(new Font("Monospaced", Font.PLAIN, 13));
        jtxfDataFinal.addActionListener(e -> confirmarPeriodo());
        jpnlPeriodo.add(jtxfDataFinal, gbc);

        gbc.gridy = 4;
        gbc.insets = new Insets(10, 2, 2, 2);
        jbtnConfirmarPeriodo = new JButton("Confirmar Período (F6)");
        jbtnConfirmarPeriodo.setFont(FONTE_BOTAO);
        jbtnConfirmarPeriodo.setFocusPainted(false);
        jbtnConfirmarPeriodo.addActionListener(e -> confirmarPeriodo());
        jpnlPeriodo.add(jbtnConfirmarPeriodo, gbc);

        return jpnlPeriodo;
    }

    private JPanel criarPainelCnpf() {
        jpnlCnpf = new JPanel(new GridBagLayout());
        jpnlCnpf.setBackground(COR_PAINEL_CNPF);
        jpnlCnpf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Lançamento Múltiplo (CNPF) ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(4, 2, 4, 2);

        gbc.gridy = 0;
        jpnlCnpf.add(new JLabel("Código CNPF (naoprimeiraformula):"), gbc);

        gbc.gridy = 1;
        jtxfCnpf = new JTextField(12);
        jtxfCnpf.setFont(new Font("Monospaced", Font.PLAIN, 13));
        jtxfCnpf.addActionListener(e -> confirmarCnpf());
        jpnlCnpf.add(jtxfCnpf, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(14, 2, 2, 2);
        jbtnConfirmarCnpf = new JButton("Localizar e Exportar (F7)");
        jbtnConfirmarCnpf.setFont(FONTE_BOTAO);
        jbtnConfirmarCnpf.setFocusPainted(false);
        jbtnConfirmarCnpf.addActionListener(e -> confirmarCnpf());
        jpnlCnpf.add(jbtnConfirmarCnpf, gbc);

        return jpnlCnpf;
    }

    private JPanel criarPainelSomas() {
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 6));
        painel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                " Totalizadores da Exportação (BigDecimal) ",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Dialog", Font.BOLD, 12)));

        jtxfTotalDebitos = criarCampoTotal();
        jtxfTotalCreditos = criarCampoTotal();
        jtxfDiferenca = criarCampoTotal();

        painel.add(new JLabel("Total Débitos (R$):"));
        painel.add(jtxfTotalDebitos);
        painel.add(new JLabel("Total Créditos (R$):"));
        painel.add(jtxfTotalCreditos);
        painel.add(new JLabel("Diferença:"));
        painel.add(jtxfDiferenca);

        return painel;
    }

    private JTextField criarCampoTotal() {
        JTextField tf = new JTextField(12);
        tf.setEditable(false);
        tf.setFocusable(false);
        tf.setHorizontalAlignment(SwingConstants.RIGHT);
        tf.setFont(FONTE_MOEDA);
        tf.setBackground(Color.WHITE);
        tf.setText("0,00");
        return tf;
    }

    private void configurarAtalhos() {
        registrarAtalho(KeyEvent.VK_F2, "todaTabela", this::todaTabela);
        registrarAtalho(KeyEvent.VK_F3, "modoPeriodo", this::exibirModoPeriodo);
        registrarAtalho(KeyEvent.VK_F5, "modoCnpf", this::exibirModoCnpf);
        registrarAtalho(KeyEvent.VK_F6, "confirmarPeriodo", () -> {
            if (jpnlPeriodo.isVisible()) {
                confirmarPeriodo();
            }
        });
        registrarAtalho(KeyEvent.VK_F7, "confirmarCnpf", () -> {
            if (jpnlCnpf.isVisible()) {
                confirmarCnpf();
            }
        });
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

    // ==================== Ações dos 3 Modos ====================

    public void todaTabela() {
        jpnlPeriodo.setVisible(false);
        jpnlCnpf.setVisible(false);

        int resp = JOptionPane.showConfirmDialog(
                this,
                "Deseja exportar toda a tabela de Lançamentos para "
                        + UExportacao.ARQ_LANCAMENTOS + "?",
                "Confirmar Exportação",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (resp != JOptionPane.YES_OPTION) {
            return;
        }

        exibirResultado(exportacao.exportarLancamentosTodaTabela());
    }

    public void exibirModoPeriodo() {
        jpnlCnpf.setVisible(false);
        jpnlPeriodo.setVisible(true);

        if (jtxfDataInicial.getText().isBlank() && jtxfDataFinal.getText().isBlank()) {
            UParamVar uv = new UParamVar();
            jtxfDataInicial.setText(ValidadorData.formatarParaExibicao(uv.obterDataInicial()));
            jtxfDataFinal.setText(ValidadorData.formatarParaExibicao(uv.obterDataFinal()));
        }
        jlblStatus.setForeground(new Color(45, 70, 95));
        jlblStatus.setText("Informe a Data Inicial e a Data Final e clique em Confirmar Período (F6).");
        jtxfDataInicial.requestFocusInWindow();
        jtxfDataInicial.selectAll();
    }

    public void exibirModoCnpf() {
        jpnlPeriodo.setVisible(false);
        jpnlCnpf.setVisible(true);
        jlblStatus.setForeground(new Color(45, 70, 95));
        jlblStatus.setText("Informe o código CNPF (naoprimeiraformula) e clique em Localizar e Exportar (F7).");
        jtxfCnpf.requestFocusInWindow();
        jtxfCnpf.selectAll();
    }

    public void confirmarPeriodo() {
        String dataIniAAAAMMDD = ValidadorData.validarEConverterComPopup(
                this, jtxfDataInicial.getText(), "Data Inicial");
        if (dataIniAAAAMMDD == null) {
            jtxfDataInicial.requestFocusInWindow();
            return;
        }
        jtxfDataInicial.setText(ValidadorData.formatarParaExibicao(dataIniAAAAMMDD));

        String dataFimAAAAMMDD = ValidadorData.validarEConverterComPopup(
                this, jtxfDataFinal.getText(), "Data Final");
        if (dataFimAAAAMMDD == null) {
            jtxfDataFinal.requestFocusInWindow();
            return;
        }
        jtxfDataFinal.setText(ValidadorData.formatarParaExibicao(dataFimAAAAMMDD));

        if (!ValidadorData.isPeriodoValido(dataIniAAAAMMDD, dataFimAAAAMMDD)) {
            JOptionPane.showMessageDialog(
                    this,
                    "A Data Inicial deve ser menor ou igual à Data Final.",
                    "Período Inválido",
                    JOptionPane.WARNING_MESSAGE);
            jtxfDataInicial.requestFocusInWindow();
            return;
        }

        int resp = JOptionPane.showConfirmDialog(
                this,
                "Deseja exportar os Lançamentos do período de "
                        + ValidadorData.formatarParaExibicao(dataIniAAAAMMDD) + " a "
                        + ValidadorData.formatarParaExibicao(dataFimAAAAMMDD) + "?",
                "Confirmar Exportação por Período",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (resp != JOptionPane.YES_OPTION) {
            return;
        }

        UExportacao.ResultadoExportacao res = exportacao.exportarLancamentosPeriodo(dataIniAAAAMMDD, dataFimAAAAMMDD);
        exibirResultado(res);
    }

    public void confirmarCnpf() {
        String textoCnpf = jtxfCnpf.getText() == null ? "" : jtxfCnpf.getText().trim();
        if (textoCnpf.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Informe o código CNPF (naoprimeiraformula) do lançamento múltiplo.",
                    "Campo Obrigatório",
                    JOptionPane.WARNING_MESSAGE);
            jtxfCnpf.requestFocusInWindow();
            return;
        }

        long cnpf;
        try {
            cnpf = Long.parseLong(textoCnpf);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "O código CNPF deve ser um número inteiro positivo.",
                    "Valor Inválido",
                    JOptionPane.WARNING_MESSAGE);
            jtxfCnpf.requestFocusInWindow();
            jtxfCnpf.selectAll();
            return;
        }

        if (cnpf <= 0L) {
            JOptionPane.showMessageDialog(
                    this,
                    "O código CNPF deve ser maior que zero.",
                    "Valor Inválido",
                    JOptionPane.WARNING_MESSAGE);
            jtxfCnpf.requestFocusInWindow();
            return;
        }

        int resp = JOptionPane.showConfirmDialog(
                this,
                "Deseja localizar e exportar os Lançamentos do lote múltiplo CNPF " + cnpf + "?",
                "Confirmar Exportação de Lançamento Múltiplo",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (resp != JOptionPane.YES_OPTION) {
            return;
        }

        UExportacao.ResultadoExportacao res = exportacao.exportarLancamentoMultiplo(cnpf);
        exibirResultado(res);
    }

    private void exibirResultado(UExportacao.ResultadoExportacao res) {
        jtxfTotalDebitos.setText(UExportacao.formatarMoedaBR(res.somaDebitos()));
        jtxfTotalCreditos.setText(UExportacao.formatarMoedaBR(res.somaCreditos()));
        BigDecimal dif = res.diferenca();
        jtxfDiferenca.setText(UExportacao.formatarMoedaBR(dif));
        jtxfDiferenca.setForeground(dif.compareTo(BigDecimal.ZERO) == 0
                ? new Color(20, 110, 45) : new Color(175, 30, 30));

        if (res.sucesso()) {
            jlblStatus.setForeground(new Color(20, 110, 45));
            jlblStatus.setText("Exportado: " + res.nomeArquivo()
                    + " (" + res.quantidadeRegistros() + " lançamento(s))");
            JOptionPane.showMessageDialog(
                    this,
                    res.mensagem()
                            + "\n\nArquivo: " + res.caminhoCompleto()
                            + "\nRegistros exportados: " + res.quantidadeRegistros()
                            + "\nTotal Débitos: R$ " + UExportacao.formatarMoedaBR(res.somaDebitos())
                            + "\nTotal Créditos: R$ " + UExportacao.formatarMoedaBR(res.somaCreditos())
                            + "\nDiferença: R$ " + UExportacao.formatarMoedaBR(dif),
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
