package javacalamusteste;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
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
 * Módulo Folha: Importar Plano de Contas (Java 17 LTS + Swing puro + H2).
 *
 * Regras oficiais (Etapa 9):
 * - 3 botões: Importar Parâmetros Fixos, Importar Parâmetros Variáveis e Importar Plano de Contas.
 * - Cada tabela só pode ser importada se estiver vazia.
 * - Pré-condição: planodecontas só pode ser importada após parametrosfixos e parametrosvariaveis.
 * - Validação estrita de máscara: se qualquer conta divergir da máscara configurada, nenhum registro
 *   é gravado (bloqueio/rollback total) e todos os detalhes são exibidos para correção.
 */
public class ImportarPlanoDeContasGui extends JDialog {

    private static final Color COR_CABECALHO = new Color(34, 74, 108);
    private static final Color COR_PAINEL_STATUS = new Color(242, 246, 250);
    private static final Color COR_VERDE = new Color(20, 115, 45);
    private static final Color COR_VERMELHO = new Color(175, 30, 30);
    private static final Font FONTE_TITULO = new Font("Dialog", Font.BOLD, 15);
    private static final Font FONTE_BOTAO = new Font("Dialog", Font.BOLD, 12);

    private final UImportacao importacao = new UImportacao();
    private final UParamFix uParamFix = new UParamFix();
    private final UParamVar uParamVar = new UParamVar();
    private final UPlanoContas uPlano = new UPlanoContas();

    private JButton jbtnImportarParamFixos;
    private JButton jbtnImportarParamVariaveis;
    private JButton jbtnImportarPlanoDeContas;
    private JButton jbtnVoltar;

    private JLabel jlblSitParamFixos;
    private JLabel jlblSitParamVariaveis;
    private JLabel jlblSitPlanoContas;
    private JLabel jlblStatus;

    private PlanoDeContasTableData tableModel;
    private JTable tabelaPlano;

    public ImportarPlanoDeContasGui(Frame owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Importar Plano de Contas" : title, true);
        inicializarInterface();
    }

    public ImportarPlanoDeContasGui(Frame owner, String title, String message, Connection con) {
        this(owner, title, message);
    }

    public ImportarPlanoDeContasGui(JDialog owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Importar Plano de Contas" : title, true);
        inicializarInterface();
    }

    public ImportarPlanoDeContasGui(JDialog owner, String title, String message, Connection con) {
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

        JLabel lblTitulo = new JLabel("Importar Plano de Contas e Parâmetros", SwingConstants.CENTER);
        lblTitulo.setFont(FONTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel(
                "Ordem obrigatória: 1º Parâmetros Fixos e Variáveis  →  2º Plano de Contas (com validação estrita de máscara)",
                SwingConstants.CENTER);
        lblSub.setFont(new Font("Dialog", Font.PLAIN, 12));
        lblSub.setForeground(new Color(220, 232, 245));

        painelTopo.add(lblTitulo, BorderLayout.NORTH);
        painelTopo.add(lblSub, BorderLayout.SOUTH);
        add(painelTopo, BorderLayout.NORTH);

        // Corpo
        JPanel painelCorpo = new JPanel(new BorderLayout(8, 8));
        painelCorpo.setBorder(BorderFactory.createEmptyBorder(4, 14, 4, 14));

        JPanel painelSuperior = new JPanel(new GridLayout(1, 2, 10, 0));
        painelSuperior.add(criarPainelBotoes());
        painelSuperior.add(criarPainelSituacao());

        painelCorpo.add(painelSuperior, BorderLayout.NORTH);
        painelCorpo.add(criarPainelTabela(), BorderLayout.CENTER);
        add(painelCorpo, BorderLayout.CENTER);

        // Rodapé
        JPanel painelRodape = new JPanel(new BorderLayout(10, 0));
        painelRodape.setBorder(BorderFactory.createEmptyBorder(2, 14, 10, 14));

        jlblStatus = new JLabel("Pronto para importar (somente tabelas vazias podem receber importação).");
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
        atualizarSituacaoETabela();

        setSize(820, 520);
        setMinimumSize(new Dimension(740, 460));
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }

    private JPanel criarPainelBotoes() {
        JPanel painel = new JPanel(new GridLayout(3, 1, 6, 8));
        painel.setBackground(COR_PAINEL_STATUS);
        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Ações de Importação ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        jbtnImportarParamFixos = new JButton("Importar Parâmetros Fixos (F5)");
        jbtnImportarParamVariaveis = new JButton("Importar Parâmetros Variáveis (F6)");
        jbtnImportarPlanoDeContas = new JButton("Importar Plano de Contas (F8)");

        for (JButton b : new JButton[]{jbtnImportarParamFixos, jbtnImportarParamVariaveis, jbtnImportarPlanoDeContas}) {
            b.setFont(FONTE_BOTAO);
            b.setFocusPainted(false);
            b.setPreferredSize(new Dimension(280, 34));
        }

        jbtnImportarParamFixos.addActionListener(e -> importarParametrosFixos());
        jbtnImportarParamVariaveis.addActionListener(e -> importarParametrosVariaveis());
        jbtnImportarPlanoDeContas.addActionListener(e -> importarPlanoDeContas());

        painel.add(jbtnImportarParamFixos);
        painel.add(jbtnImportarParamVariaveis);
        painel.add(jbtnImportarPlanoDeContas);
        return painel;
    }

    private JPanel criarPainelSituacao() {
        JPanel painel = new JPanel(new GridLayout(3, 1, 6, 6));
        painel.setBackground(Color.WHITE);
        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Situação Atual das Tabelas (H2) ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        jlblSitParamFixos = new JLabel();
        jlblSitParamVariaveis = new JLabel();
        jlblSitPlanoContas = new JLabel();

        Font f = new Font("Dialog", Font.BOLD, 12);
        jlblSitParamFixos.setFont(f);
        jlblSitParamVariaveis.setFont(f);
        jlblSitPlanoContas.setFont(f);

        painel.add(jlblSitParamFixos);
        painel.add(jlblSitParamVariaveis);
        painel.add(jlblSitPlanoContas);
        return painel;
    }

    private JPanel criarPainelTabela() {
        JPanel painel = new JPanel(new BorderLayout(4, 4));
        painel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                " Plano de Contas no Banco H2 ",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Dialog", Font.BOLD, 12)));

        JPanel barraNav = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 2));
        JButton btnIni = criarBotaoNav("<<", () -> moverLinha(0));
        JButton btnAnt = criarBotaoNav("<", () -> moverLinha(tabelaPlano.getSelectedRow() - 1));
        JButton btnSeg = criarBotaoNav(">", () -> moverLinha(tabelaPlano.getSelectedRow() + 1));
        JButton btnFim = criarBotaoNav(">>", () -> moverLinha(tableModel.getRowCount() - 1));
        barraNav.add(btnIni);
        barraNav.add(btnAnt);
        barraNav.add(btnSeg);
        barraNav.add(btnFim);

        tableModel = new PlanoDeContasTableData();
        tabelaPlano = new JTable();
        tabelaPlano.setAutoCreateColumnsFromModel(false);
        tabelaPlano.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tabelaPlano.setColumnSelectionAllowed(false);
        tabelaPlano.setModel(tableModel);

        for (int k = 0; k < tableModel.getColumnCount(); k++) {
            DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
            renderer.setHorizontalAlignment(PlanoDeContasTableData.m_columns[k].m_alignment);
            TableColumn col = new TableColumn(k, PlanoDeContasTableData.m_columns[k].m_width, renderer, null);
            tabelaPlano.addColumn(col);
        }

        painel.add(barraNav, BorderLayout.NORTH);
        painel.add(new JScrollPane(tabelaPlano), BorderLayout.CENTER);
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
        tabelaPlano.setRowSelectionInterval(alvo, alvo);
        tabelaPlano.scrollRectToVisible(tabelaPlano.getCellRect(alvo, 0, true));
    }

    private void configurarAtalhos() {
        registrarAtalho(KeyEvent.VK_F5, "importarParamFixos", this::importarParametrosFixos);
        registrarAtalho(KeyEvent.VK_F6, "importarParamVariaveis", this::importarParametrosVariaveis);
        registrarAtalho(KeyEvent.VK_F8, "importarPlanoContas", this::importarPlanoDeContas);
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

    private void atualizarSituacaoETabela() {
        long qtdFix = uParamFix.contarLinhasTabelaParamFix();
        long qtdVar = uParamVar.contarLinhasTabelaParamVar();
        long qtdPlano = uPlano.contarLinhasTabelaPlanoDeContas();

        if (qtdFix > 0) {
            jlblSitParamFixos.setForeground(COR_VERDE);
            jlblSitParamFixos.setText("Parâmetros Fixos: Preenchida (" + uParamFix.obterNomeDaEmpresa() + ")");
        } else {
            jlblSitParamFixos.setForeground(COR_VERMELHO);
            jlblSitParamFixos.setText("Parâmetros Fixos: VAZIA (pronta para importar)");
        }

        if (qtdVar > 0) {
            String masc = uParamVar.obterMascara();
            String ini = ValidadorData.formatarParaExibicao(uParamVar.obterDataInicial());
            String fim = ValidadorData.formatarParaExibicao(uParamVar.obterDataFinal());
            jlblSitParamVariaveis.setForeground(COR_VERDE);
            jlblSitParamVariaveis.setText("Parâmetros Variáveis: Máscara " + masc + " (" + ini + " a " + fim + ")");
        } else {
            jlblSitParamVariaveis.setForeground(COR_VERMELHO);
            jlblSitParamVariaveis.setText("Parâmetros Variáveis: VAZIA (pronta para importar)");
        }

        if (qtdPlano > 0) {
            jlblSitPlanoContas.setForeground(COR_VERDE);
            jlblSitPlanoContas.setText("Plano de Contas: " + qtdPlano + " conta(s) cadastrada(s)");
        } else {
            jlblSitPlanoContas.setForeground(new Color(45, 70, 95));
            jlblSitPlanoContas.setText("Plano de Contas: VAZIA"
                    + (qtdFix > 0 && qtdVar > 0 ? " (pronta para importar)" : " (importe os parâmetros antes)"));
        }

        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            tableModel.retrieveDataPCLTD("");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar Plano de Contas:\n" + ex.getMessage(),
                    "Erro de Consulta",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            setCursor(Cursor.getDefaultCursor());
        }
    }

    // ==================== Ações dos 3 Botões ====================

    public void importarParametrosFixos() {
        if (uParamFix.contarLinhasTabelaParamFix() > 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "A tabela Parâmetros Fixos já possui registro.\nA importação só é permitida quando a tabela está vazia.",
                    "Tabela Não Vazia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        File arquivo = selecionarArquivo("Selecionar Arquivo de Parâmetros Fixos", UExportacao.ARQ_PARAM_FIXOS);
        if (arquivo == null) {
            return;
        }
        executarEExibirResultado(importacao.importarParametrosFixos(arquivo), "Importação de Parâmetros Fixos");
    }

    public void importarParametrosVariaveis() {
        if (uParamVar.contarLinhasTabelaParamVar() > 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "A tabela Parâmetros Variáveis já possui registro.\nA importação só é permitida quando a tabela está vazia.",
                    "Tabela Não Vazia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        File arquivo = selecionarArquivo("Selecionar Arquivo de Parâmetros Variáveis", UExportacao.ARQ_PARAM_VAR);
        if (arquivo == null) {
            return;
        }
        executarEExibirResultado(importacao.importarParametrosVariaveis(arquivo), "Importação de Parâmetros Variáveis");
    }

    public void importarPlanoDeContas() {
        if (uPlano.contarLinhasTabelaPlanoDeContas() > 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "A tabela Plano de Contas não está vazia.\nA importação só é permitida com a tabela vazia.",
                    "Tabela Não Vazia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (uParamFix.contarLinhasTabelaParamFix() < 1 || uParamVar.contarLinhasTabelaParamVar() < 1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Pré-condição obrigatória:\n"
                            + "Importe primeiro os Parâmetros Fixos e os Parâmetros Variáveis antes de importar o Plano de Contas.",
                    "Pré-condição Não Atendida",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        File arquivo = selecionarArquivo("Selecionar Arquivo do Plano de Contas", UExportacao.ARQ_PLANO_NORMAL);
        if (arquivo == null) {
            return;
        }
        executarEExibirResultado(importacao.importarPlanoDeContas(arquivo), "Importação do Plano de Contas");
    }

    private File selecionarArquivo(String titulo, String nomePadrao) {
        JFileChooser chooser = new JFileChooser(new File("."));
        chooser.setDialogTitle(titulo);
        chooser.setFileFilter(new FileNameExtensionFilter("Arquivos CSV / TXT (*.csv, *.txt)", "csv", "txt"));
        File padrao = new File(nomePadrao);
        if (padrao.isFile()) {
            chooser.setSelectedFile(padrao);
        }
        int resp = chooser.showOpenDialog(this);
        return resp == JFileChooser.APPROVE_OPTION ? chooser.getSelectedFile() : null;
    }

    private void executarEExibirResultado(UImportacao.ResultadoImportacao res, String titulo) {
        atualizarSituacaoETabela();
        if (res.sucesso()) {
            jlblStatus.setForeground(COR_VERDE);
            jlblStatus.setText(res.mensagem() + " (" + res.quantidadeRegistros() + " registro(s))");
            JOptionPane.showMessageDialog(
                    this,
                    res.mensagem()
                            + "\n\nArquivo: " + res.caminhoArquivo()
                            + "\nRegistros importados: " + res.quantidadeRegistros(),
                    titulo,
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            jlblStatus.setForeground(COR_VERMELHO);
            jlblStatus.setText("Importação bloqueada: verifique os detalhes informados.");
            exibirMensagemComDetalhes(titulo, res.mensagem(), res.detalhesErros());
        }
    }

    private void exibirMensagemComDetalhes(String titulo, String resumo, List<String> detalhes) {
        if (detalhes == null || detalhes.isEmpty()) {
            JOptionPane.showMessageDialog(this, resumo, titulo, JOptionPane.WARNING_MESSAGE);
            return;
        }
        StringBuilder sb = new StringBuilder(resumo).append("\n\nDetalhes encontrados:\n");
        for (String d : detalhes) {
            sb.append(" • ").append(d).append("\n");
        }
        JTextArea area = new JTextArea(sb.toString());
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(640, 320));
        JOptionPane.showMessageDialog(this, scroll, titulo, JOptionPane.ERROR_MESSAGE);
    }

    public void voltar() {
        dispose();
    }
}
