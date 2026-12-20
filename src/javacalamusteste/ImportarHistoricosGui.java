package javacalamusteste;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumn;

/**
 * Módulo Folha: Importar Históricos (Java 17 LTS + Swing puro + H2).
 *
 * Regras oficiais (Etapa 9):
 * - Importa a tabela historicos somente se ela estiver vazia.
 * - Separador ';' (com fallback automático para '^' legado).
 */
public class ImportarHistoricosGui extends JDialog {

    private static final Color COR_CABECALHO = new Color(34, 74, 108);
    private static final Color COR_VERDE = new Color(20, 115, 45);
    private static final Color COR_VERMELHO = new Color(175, 30, 30);
    private static final Font FONTE_TITULO = new Font("Dialog", Font.BOLD, 15);
    private static final Font FONTE_BOTAO = new Font("Dialog", Font.BOLD, 12);

    private final UImportacao importacao = new UImportacao();
    private final UHistoricos uHistoricos = new UHistoricos();

    private JLabel jlblContagem;
    private JLabel jlblStatus;
    private JButton jbtnImportar;
    private JButton jbtnVoltar;

    private HistoricosTableData tableModel;
    private JTable tabelaHistoricos;

    public ImportarHistoricosGui(Frame owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Importar Históricos" : title, true);
        inicializarInterface();
    }

    public ImportarHistoricosGui(Frame owner, String title, String message, Connection con) {
        this(owner, title, message);
    }

    public ImportarHistoricosGui(JDialog owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Importar Históricos" : title, true);
        inicializarInterface();
    }

    public ImportarHistoricosGui(JDialog owner, String title, String message, Connection con) {
        this(owner, title, message);
    }

    private void inicializarInterface() {
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setResizable(true);
        setLayout(new BorderLayout(8, 8));

        // Cabeçalho
        JPanel painelTopo = new JPanel(new BorderLayout(4, 4));
        painelTopo.setBackground(COR_CABECALHO);
        painelTopo.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));

        JLabel lblTitulo = new JLabel("Importar Tabela de Históricos", SwingConstants.CENTER);
        lblTitulo.setFont(FONTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel(
                "A importação é permitida somente quando a tabela historicos está vazia (separador ';' ou '^')",
                SwingConstants.CENTER);
        lblSub.setFont(new Font("Dialog", Font.PLAIN, 12));
        lblSub.setForeground(new Color(220, 232, 245));

        painelTopo.add(lblTitulo, BorderLayout.NORTH);
        painelTopo.add(lblSub, BorderLayout.SOUTH);
        add(painelTopo, BorderLayout.NORTH);

        // Corpo
        JPanel painelCorpo = new JPanel(new BorderLayout(8, 8));
        painelCorpo.setBorder(BorderFactory.createEmptyBorder(6, 14, 4, 14));

        JPanel painelAcao = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 8));
        painelAcao.setBackground(new Color(242, 246, 250));
        painelAcao.setBorder(BorderFactory.createEtchedBorder());

        jbtnImportar = new JButton("Importar Históricos (F8)");
        jbtnImportar.setFont(FONTE_BOTAO);
        jbtnImportar.setPreferredSize(new Dimension(210, 34));
        jbtnImportar.setFocusPainted(false);
        jbtnImportar.addActionListener(e -> importarHistoricos());

        jlblContagem = new JLabel();
        jlblContagem.setFont(new Font("Dialog", Font.BOLD, 12));

        painelAcao.add(jbtnImportar);
        painelAcao.add(jlblContagem);

        painelCorpo.add(painelAcao, BorderLayout.NORTH);
        painelCorpo.add(criarPainelTabela(), BorderLayout.CENTER);
        add(painelCorpo, BorderLayout.CENTER);

        // Rodapé
        JPanel painelRodape = new JPanel(new BorderLayout(10, 0));
        painelRodape.setBorder(BorderFactory.createEmptyBorder(2, 14, 10, 14));

        jlblStatus = new JLabel("Pronto para importar.");
        jlblStatus.setFont(new Font("Dialog", Font.PLAIN, 12));
        jlblStatus.setForeground(new Color(45, 70, 95));

        jbtnVoltar = new JButton("Voltar (F4)");
        jbtnVoltar.setFont(FONTE_BOTAO);
        jbtnVoltar.setPreferredSize(new Dimension(120, 32));
        jbtnVoltar.addActionListener(e -> voltar());

        painelRodape.add(jlblStatus, BorderLayout.CENTER);
        painelRodape.add(jbtnVoltar, BorderLayout.EAST);
        add(painelRodape, BorderLayout.SOUTH);

        configurarAtalhos();
        atualizarTabela();

        setSize(660, 460);
        setMinimumSize(new Dimension(600, 400));
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }

    private JPanel criarPainelTabela() {
        JPanel painel = new JPanel(new BorderLayout(4, 4));
        painel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                " Registros em historicos (H2) ",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Dialog", Font.BOLD, 12)));

        JPanel barraNav = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 2));
        barraNav.add(criarBotaoNav("<<", () -> moverLinha(0)));
        barraNav.add(criarBotaoNav("<", () -> moverLinha(tabelaHistoricos.getSelectedRow() - 1)));
        barraNav.add(criarBotaoNav(">", () -> moverLinha(tabelaHistoricos.getSelectedRow() + 1)));
        barraNav.add(criarBotaoNav(">>", () -> moverLinha(tableModel.getRowCount() - 1)));

        tableModel = new HistoricosTableData();
        tabelaHistoricos = new JTable();
        tabelaHistoricos.setAutoCreateColumnsFromModel(false);
        tabelaHistoricos.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tabelaHistoricos.setColumnSelectionAllowed(false);
        tabelaHistoricos.setModel(tableModel);

        for (int k = 0; k < tableModel.getColumnCount(); k++) {
            DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
            renderer.setHorizontalAlignment(HistoricosTableData.m_columns[k].m_alignment);
            TableColumn col = new TableColumn(k, HistoricosTableData.m_columns[k].m_width, renderer, null);
            tabelaHistoricos.addColumn(col);
        }

        painel.add(barraNav, BorderLayout.NORTH);
        painel.add(new JScrollPane(tabelaHistoricos), BorderLayout.CENTER);
        return painel;
    }

    private JButton criarBotaoNav(String texto, Runnable acao) {
        JButton b = new JButton(texto);
        b.setFont(new Font("Dialog", Font.BOLD, 11));
        b.setFocusPainted(false);
        b.addActionListener(e -> acao.run());
        return b;
    }

    private void moverLinha(int linha) {
        int total = tableModel.getRowCount();
        if (total <= 0) {
            return;
        }
        int alvo = Math.max(0, Math.min(linha, total - 1));
        tabelaHistoricos.setRowSelectionInterval(alvo, alvo);
        tabelaHistoricos.scrollRectToVisible(tabelaHistoricos.getCellRect(alvo, 0, true));
    }

    private void configurarAtalhos() {
        registrarAtalho(KeyEvent.VK_F8, "importarF8", this::importarHistoricos);
        registrarAtalho(KeyEvent.VK_F2, "importarF2", this::importarHistoricos);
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

    private void atualizarTabela() {
        long qtd = uHistoricos.contarLinhasTabelaHistoricos();
        if (qtd == 0) {
            jlblContagem.setForeground(new Color(45, 70, 95));
            jlblContagem.setText("Tabela historicos: VAZIA (pronta para importar)");
        } else {
            jlblContagem.setForeground(COR_VERDE);
            jlblContagem.setText("Tabela historicos: " + qtd + " registro(s) cadastrado(s)");
        }

        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            tableModel.retrieveDataHistoricosLTD("");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar Históricos:\n" + ex.getMessage(),
                    "Erro de Consulta",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            setCursor(Cursor.getDefaultCursor());
        }
    }

    public void importarHistoricos() {
        if (uHistoricos.contarLinhasTabelaHistoricos() > 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "A tabela de Históricos não está vazia.\nA importação só é permitida quando a tabela está vazia.",
                    "Tabela Não Vazia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser chooser = new JFileChooser(new File("."));
        chooser.setDialogTitle("Selecionar Arquivo de Históricos");
        chooser.setFileFilter(new FileNameExtensionFilter("Arquivos CSV / TXT (*.csv, *.txt)", "csv", "txt"));
        File padrao = new File(UExportacao.ARQ_HISTORICOS);
        if (padrao.isFile()) {
            chooser.setSelectedFile(padrao);
        }
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File arquivo = chooser.getSelectedFile();
        UImportacao.ResultadoImportacao res = importacao.importarHistoricos(arquivo);
        atualizarTabela();

        if (res.sucesso()) {
            jlblStatus.setForeground(COR_VERDE);
            jlblStatus.setText("Históricos importados com sucesso (" + res.quantidadeRegistros() + " registro(s)).");
            JOptionPane.showMessageDialog(
                    this,
                    res.mensagem()
                            + "\n\nArquivo: " + res.caminhoArquivo()
                            + "\nRegistros importados: " + res.quantidadeRegistros(),
                    "Importação de Históricos",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            jlblStatus.setForeground(COR_VERMELHO);
            jlblStatus.setText("Importação de Históricos bloqueada.");
            exibirErros(res.mensagem(), res.detalhesErros());
        }
    }

    private void exibirErros(String resumo, List<String> erros) {
        if (erros == null || erros.isEmpty()) {
            JOptionPane.showMessageDialog(this, resumo, "Aviso de Importação", JOptionPane.WARNING_MESSAGE);
            return;
        }
        StringBuilder sb = new StringBuilder(resumo).append("\n\nDetalhes:\n");
        for (String e : erros) {
            sb.append(" • ").append(e).append("\n");
        }
        JTextArea area = new JTextArea(sb.toString());
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(560, 280));
        JOptionPane.showMessageDialog(this, scroll, "Erros na Importação de Históricos", JOptionPane.ERROR_MESSAGE);
    }

    public void voltar() {
        dispose();
    }
}
