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
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumn;

/**
 * Módulo Folha: Importar Lançamentos em 2 estágios via LancamAux
 * (Java 17 LTS + Swing puro + H2 + BigDecimal).
 *
 * Fluxo obrigatório (Etapa 9):
 * 1) Esvaziar Arquivo Auxiliar (limpa LancamAux).
 * 2) Importar Lançamentos (carrega .csv/.txt exclusivamente para LancamAux, nunca direto para lancamentos).
 * 3) Validar Dados Importados (soma débitos == créditos em BigDecimal, contas analíticas e nomes/códigos
 *    conferindo com planodecontas, código e texto do histórico em historicos, data dentro do período).
 * 4) Transferir Dados (copia LancamAux -> lancamentos somente se TODOS os registros forem aprovados).
 *
 * Modos de numeração de clave:
 * - Exercício inteiro (requer lancamentos vazia): manter claves do arquivo ou gerar novas a partir de 1.
 * - Arquivo externo (.csv de outros sistemas): sempre gera novas claves a partir de MAX(clave) + 1.
 *
 * Compatibilidade Dunga:
 * - Substitui o fluxo legado destrutivo de mover/renomear (DungInic/DungMov/DungFin -> Lancamen.txt)
 *   por um atalho não destrutivo que carrega diretamente o arquivo Dunga selecionado para LancamAux.
 */
public class ImportarLancamentosGui extends JDialog {

    private static final Color COR_CABECALHO = new Color(34, 74, 108);
    private static final Color COR_PAINEL_FLUXO = new Color(235, 243, 248);
    private static final Color COR_PAINEL_TOTAIS = new Color(252, 248, 236);
    private static final Color COR_PAINEL_DUNGA = new Color(255, 245, 228);
    private static final Color COR_PAINEL_CLAVES = new Color(235, 248, 246);
    private static final Color COR_VERDE = new Color(20, 115, 45);
    private static final Color COR_VERMELHO = new Color(175, 30, 30);
    private static final Font FONTE_TITULO = new Font("Dialog", Font.BOLD, 15);
    private static final Font FONTE_BOTAO = new Font("Dialog", Font.BOLD, 12);
    private static final Font FONTE_MOEDA = new Font("Monospaced", Font.BOLD, 12);

    private final UImportacao importacao = new UImportacao();
    private final ULancamAux uLancamAux = new ULancamAux();
    private final ULancamentos uLancamentos = new ULancamentos();

    private boolean validacaoAprovada = false;

    private JButton jbtnEsvaziarAuxiliar;
    private JButton jbtnImportarLancamentos;
    private JButton jbtnValidarDados;
    private JButton jbtnTransferirDados;
    private JButton jbtnVoltar;

    private JTextField jtxfQtdAux;
    private JTextField jtxfQtdLanc;
    private JTextField jtxfSomaDebitos;
    private JTextField jtxfSomaCreditos;
    private JTextField jtxfDiferenca;
    private JLabel jlblEstadoValidacao;

    private JRadioButton jrbtnDungInic;
    private JRadioButton jrbtnDungMov;
    private JRadioButton jrbtnDungFin;
    private JButton jbtnCarregarDunga;

    private JRadioButton jrbtnExercicioManter;
    private JRadioButton jrbtnExercicioNovas;
    private JRadioButton jrbtnArquivoExterno;

    private JLabel jlblStatus;
    private LancamauxTableData tableModel;
    private JTable tabelaAuxiliar;

    public ImportarLancamentosGui(Frame owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Importar Lançamentos" : title, true);
        inicializarInterface();
    }

    public ImportarLancamentosGui(Frame owner, String title, String message, Connection con) {
        this(owner, title, message);
    }

    public ImportarLancamentosGui(JDialog owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Importar Lançamentos" : title, true);
        inicializarInterface();
    }

    public ImportarLancamentosGui(JDialog owner, String title, String message, Connection con) {
        this(owner, title, message);
    }

    public ImportarLancamentosGui(Connection con) {
        this((Frame) null, "Importar Lançamentos", "Versao JDialog");
    }

    private void inicializarInterface() {
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setResizable(true);
        setLayout(new BorderLayout(8, 8));

        // Cabeçalho
        JPanel painelTopo = new JPanel(new BorderLayout(4, 4));
        painelTopo.setBackground(COR_CABECALHO);
        painelTopo.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));

        JLabel lblTitulo = new JLabel("Importar Lançamentos — Fluxo em 2 Estágios (via LancamAux)", SwingConstants.CENTER);
        lblTitulo.setFont(FONTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel(
                "1º Esvaziar LancamAux  →  2º Importar .CSV/.TXT  →  3º Validar Dados  →  4º Transferir para Lancamentos",
                SwingConstants.CENTER);
        lblSub.setFont(new Font("Dialog", Font.PLAIN, 12));
        lblSub.setForeground(new Color(220, 232, 245));

        painelTopo.add(lblTitulo, BorderLayout.NORTH);
        painelTopo.add(lblSub, BorderLayout.SOUTH);
        add(painelTopo, BorderLayout.NORTH);

        // Corpo
        JPanel painelCorpo = new JPanel(new BorderLayout(8, 8));
        painelCorpo.setBorder(BorderFactory.createEmptyBorder(4, 12, 4, 12));

        JPanel painelControles = new JPanel(new GridLayout(1, 3, 8, 0));
        painelControles.add(criarPainelFluxoPrincipal());
        painelControles.add(criarPainelTotais());
        painelControles.add(criarPainelAtalhoDunga());

        JPanel painelSuperiorCompleto = new JPanel(new BorderLayout(6, 6));
        painelSuperiorCompleto.add(painelControles, BorderLayout.CENTER);
        painelSuperiorCompleto.add(criarPainelModoClaves(), BorderLayout.SOUTH);

        painelCorpo.add(painelSuperiorCompleto, BorderLayout.NORTH);
        painelCorpo.add(criarPainelTabelaAuxiliar(), BorderLayout.CENTER);
        add(painelCorpo, BorderLayout.CENTER);

        // Rodapé
        JPanel painelRodape = new JPanel(new BorderLayout(10, 0));
        painelRodape.setBorder(BorderFactory.createEmptyBorder(2, 12, 10, 12));

        jlblStatus = new JLabel("Pronto. Os dados são sempre importados primeiro para LancamAux e validados antes da transferência.");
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
        atualizarTela(false);

        setSize(960, 650);
        setMinimumSize(new Dimension(860, 580));
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }

    private JPanel criarPainelFluxoPrincipal() {
        JPanel painel = new JPanel(new GridLayout(4, 1, 6, 6));
        painel.setBackground(COR_PAINEL_FLUXO);
        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Etapas de Importação ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));

        jbtnEsvaziarAuxiliar    = criarBotao("1. Esvaziar Arquivo Auxiliar (F5)");
        jbtnImportarLancamentos = criarBotao("2. Importar Lançamentos (F6)");
        jbtnValidarDados        = criarBotao("3. Validar Dados Importados (F7)");
        jbtnTransferirDados     = criarBotao("4. Transferir Dados (F8)");

        jbtnEsvaziarAuxiliar.addActionListener(e -> esvaziarArquivoAuxiliar());
        jbtnImportarLancamentos.addActionListener(e -> importarLancamentos());
        jbtnValidarDados.addActionListener(e -> validarDadosImportados());
        jbtnTransferirDados.addActionListener(e -> transferirDados());

        painel.add(jbtnEsvaziarAuxiliar);
        painel.add(jbtnImportarLancamentos);
        painel.add(jbtnValidarDados);
        painel.add(jbtnTransferirDados);
        return painel;
    }

    private JPanel criarPainelTotais() {
        JPanel painel = new JPanel(new GridLayout(6, 2, 6, 4));
        painel.setBackground(COR_PAINEL_TOTAIS);
        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Conferência LancamAux (BigDecimal) ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));

        jtxfQtdAux       = criarCampoResumo();
        jtxfQtdLanc      = criarCampoResumo();
        jtxfSomaDebitos  = criarCampoResumo();
        jtxfSomaCreditos = criarCampoResumo();
        jtxfDiferenca    = criarCampoResumo();

        jlblEstadoValidacao = new JLabel("NÃO VALIDADO", SwingConstants.CENTER);
        jlblEstadoValidacao.setFont(new Font("Dialog", Font.BOLD, 12));
        jlblEstadoValidacao.setOpaque(true);
        jlblEstadoValidacao.setBackground(Color.WHITE);
        jlblEstadoValidacao.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        painel.add(new JLabel("Registros LancamAux:"));
        painel.add(jtxfQtdAux);
        painel.add(new JLabel("Registros Lancamentos:"));
        painel.add(jtxfQtdLanc);
        painel.add(new JLabel("Soma Débitos (R$):"));
        painel.add(jtxfSomaDebitos);
        painel.add(new JLabel("Soma Créditos (R$):"));
        painel.add(jtxfSomaCreditos);
        painel.add(new JLabel("Diferença (R$):"));
        painel.add(jtxfDiferenca);
        painel.add(new JLabel("Validação:"));
        painel.add(jlblEstadoValidacao);

        return painel;
    }

    private JPanel criarPainelAtalhoDunga() {
        JPanel painel = new JPanel(new GridLayout(4, 1, 4, 4));
        painel.setBackground(COR_PAINEL_DUNGA);
        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Atalho Arquivo Dunga (Não Destrutivo) ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));

        jrbtnDungInic = new JRadioButton("DungInic.txt (Saldo Inicial)");
        jrbtnDungMov  = new JRadioButton("DungMov.txt (Movimento)");
        jrbtnDungFin  = new JRadioButton("DungFin.txt (Saldo Final)");
        jrbtnDungFin.setSelected(true);

        ButtonGroup grupoDunga = new ButtonGroup();
        for (JRadioButton rb : new JRadioButton[]{jrbtnDungInic, jrbtnDungMov, jrbtnDungFin}) {
            rb.setBackground(COR_PAINEL_DUNGA);
            rb.setFont(new Font("Dialog", Font.PLAIN, 12));
            rb.setFocusPainted(false);
            grupoDunga.add(rb);
            painel.add(rb);
        }

        jbtnCarregarDunga = new JButton("Carregar Dunga p/ LancamAux (F2)");
        jbtnCarregarDunga.setFont(new Font("Dialog", Font.BOLD, 11));
        jbtnCarregarDunga.setFocusPainted(false);
        jbtnCarregarDunga.setToolTipText(
                "Carrega o arquivo Dunga diretamente para LancamAux sem mover ou renomear o arquivo original");
        jbtnCarregarDunga.addActionListener(e -> carregarArquivoDunga());
        painel.add(jbtnCarregarDunga);

        return painel;
    }

    private JPanel criarPainelModoClaves() {
        JPanel painel = new JPanel(new GridLayout(3, 1, 4, 2));
        painel.setBackground(COR_PAINEL_CLAVES);
        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Modo de Importação e Numeração de Claves na Transferência ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)));

        jrbtnExercicioManter = new JRadioButton(
                "Exercício inteiro (lancamentos vazia) — Manter as claves originais do arquivo");
        jrbtnExercicioNovas = new JRadioButton(
                "Exercício inteiro (lancamentos vazia) — Gerar novas claves sequenciais a partir de 1");
        jrbtnArquivoExterno = new JRadioButton(
                "Arquivo externo (.csv de outros sistemas) — Sempre gerar novas claves a partir de MAX(clave) + 1");

        ButtonGroup grupoModo = new ButtonGroup();
        for (JRadioButton rb : new JRadioButton[]{jrbtnExercicioManter, jrbtnExercicioNovas, jrbtnArquivoExterno}) {
            rb.setBackground(COR_PAINEL_CLAVES);
            rb.setFont(new Font("Dialog", Font.PLAIN, 12));
            rb.setFocusPainted(false);
            grupoModo.add(rb);
            painel.add(rb);
        }

        // Seleciona modo seguro padrão conforme o estado atual de lancamentos
        if (uLancamentos.contarLinhasTabelaLancamentos() > 0) {
            jrbtnArquivoExterno.setSelected(true);
        } else {
            jrbtnExercicioNovas.setSelected(true);
        }

        return painel;
    }

    private JPanel criarPainelTabelaAuxiliar() {
        JPanel painel = new JPanel(new BorderLayout(4, 4));
        painel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                " Prévia da Tabela Temporária LancamAux (H2) ",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Dialog", Font.BOLD, 12)));

        tableModel = new LancamauxTableData();
        tabelaAuxiliar = new JTable();
        tabelaAuxiliar.setAutoCreateColumnsFromModel(false);
        tabelaAuxiliar.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tabelaAuxiliar.setColumnSelectionAllowed(false);
        tabelaAuxiliar.setModel(tableModel);

        for (int k = 0; k < tableModel.getColumnCount(); k++) {
            DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
            renderer.setHorizontalAlignment(LancamauxTableData.m_columns[k].m_alignment);
            TableColumn col = new TableColumn(k, LancamauxTableData.m_columns[k].m_width, renderer, null);
            tabelaAuxiliar.addColumn(col);
        }

        JScrollPane scroll = new JScrollPane(tabelaAuxiliar);
        scroll.setPreferredSize(new Dimension(900, 190));
        painel.add(scroll, BorderLayout.CENTER);
        return painel;
    }

    private JButton criarBotao(String texto) {
        JButton b = new JButton(texto);
        b.setFont(FONTE_BOTAO);
        b.setFocusPainted(false);
        return b;
    }

    private JTextField criarCampoResumo() {
        JTextField tf = new JTextField();
        tf.setEditable(false);
        tf.setFocusable(false);
        tf.setHorizontalAlignment(SwingConstants.RIGHT);
        tf.setFont(FONTE_MOEDA);
        tf.setBackground(Color.WHITE);
        return tf;
    }

    private void configurarAtalhos() {
        registrarAtalho(KeyEvent.VK_F2, "carregarDunga", this::carregarArquivoDunga);
        registrarAtalho(KeyEvent.VK_F5, "esvaziarAux", this::esvaziarArquivoAuxiliar);
        registrarAtalho(KeyEvent.VK_F6, "importarLanc", this::importarLancamentos);
        registrarAtalho(KeyEvent.VK_F7, "validarDados", this::validarDadosImportados);
        registrarAtalho(KeyEvent.VK_F8, "transferirDados", this::transferirDados);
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

    private void atualizarTela(boolean manterValidacao) {
        if (!manterValidacao) {
            validacaoAprovada = false;
        }

        int qtdAuxBruta = SelectApp.contarRegistros("Lancamaux");
        int qtdLancBruta = SelectApp.contarRegistros("lancamentos");
        boolean erroContagem = (qtdAuxBruta < 0 || qtdLancBruta < 0);
        long qtdAux = Math.max(0L, qtdAuxBruta);
        long qtdLanc = Math.max(0L, qtdLancBruta);
        BigDecimal somaDeb = uLancamAux.somarColunaBigDecimal(
                "SELECT COALESCE(SUM(valordebito), 0) FROM Lancamaux");
        BigDecimal somaCred = uLancamAux.somarColunaBigDecimal(
                "SELECT COALESCE(SUM(valorcredito), 0) FROM Lancamaux");
        BigDecimal dif = somaDeb.subtract(somaCred);

        jtxfQtdAux.setText(qtdAuxBruta < 0 ? "ERRO" : String.valueOf(qtdAux));
        jtxfQtdLanc.setText(qtdLancBruta < 0 ? "ERRO" : String.valueOf(qtdLanc));
        jtxfSomaDebitos.setText(UExportacao.formatarMoedaBR(somaDeb));
        jtxfSomaCreditos.setText(UExportacao.formatarMoedaBR(somaCred));
        jtxfDiferenca.setText(UExportacao.formatarMoedaBR(dif));
        jtxfDiferenca.setForeground(dif.compareTo(BigDecimal.ZERO) == 0 ? COR_VERDE : COR_VERMELHO);

        if (erroContagem) {
            validacaoAprovada = false;
            jlblStatus.setForeground(COR_VERMELHO);
            jlblStatus.setText("Erro ao consultar contagens no banco H2 (" + SelectApp.obterCaminhoBancoResolvido() + ").");
        }

        if (validacaoAprovada) {
            jlblEstadoValidacao.setText("APROVADO");
            jlblEstadoValidacao.setForeground(COR_VERDE);
            jlblEstadoValidacao.setBackground(new Color(225, 248, 230));
        } else {
            jlblEstadoValidacao.setText(qtdAux == 0 ? "VAZIO" : "NÃO VALIDADO");
            jlblEstadoValidacao.setForeground(qtdAux == 0 ? Color.DARK_GRAY : new Color(160, 95, 0));
            jlblEstadoValidacao.setBackground(Color.WHITE);
        }

        // Habilita opções de Exercício Inteiro somente quando lancamentos está vazia (e leitura OK)
        boolean lancVazia = !erroContagem && (qtdLanc == 0L);
        jrbtnExercicioManter.setEnabled(lancVazia);
        jrbtnExercicioNovas.setEnabled(lancVazia);
        if (!lancVazia) {
            jrbtnArquivoExterno.setSelected(true);
        }

        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            tableModel.retrieveDataPCLTD(LancamauxTableData.SQL_PADRAO);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar prévia de LancamAux:\n" + ex.getMessage(),
                    "Erro de Consulta",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            setCursor(Cursor.getDefaultCursor());
        }
    }

    private UImportacao.ModoImportacaoLancamentos obterModoSelecionado() {
        if (jrbtnExercicioManter.isSelected() && jrbtnExercicioManter.isEnabled()) {
            return UImportacao.ModoImportacaoLancamentos.EXERCICIO_MANTER_CLAVES;
        }
        if (jrbtnExercicioNovas.isSelected() && jrbtnExercicioNovas.isEnabled()) {
            return UImportacao.ModoImportacaoLancamentos.EXERCICIO_NOVAS_CLAVES;
        }
        return UImportacao.ModoImportacaoLancamentos.ARQUIVO_EXTERNO;
    }

    // ==================== Estágio 0: Esvaziar LancamAux ====================

    public void esvaziarArquivoAuxiliar() {
        long qtd = uLancamAux.verSeTabelaLancamAuxVazia();
        if (qtd == 0L) {
            JOptionPane.showMessageDialog(
                    this,
                    "A tabela auxiliar LancamAux já está vazia.",
                    "Tabela Auxiliar Vazia",
                    JOptionPane.INFORMATION_MESSAGE);
            atualizarTela(false);
            return;
        }

        int resp = JOptionPane.showConfirmDialog(
                this,
                "Deseja esvaziar a tabela auxiliar LancamAux (" + qtd + " registro(s))?",
                "Confirmar Esvaziamento",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (resp != JOptionPane.YES_OPTION) {
            return;
        }

        UImportacao.ResultadoImportacao res = importacao.esvaziarLancamAux();
        atualizarTela(false);
        jlblStatus.setForeground(res.sucesso() ? COR_VERDE : COR_VERMELHO);
        jlblStatus.setText(res.mensagem());
    }

    // ==================== Estágio 1: Importar Arquivo -> LancamAux ====================

    public void importarLancamentos() {
        if (uLancamAux.verSeTabelaLancamAuxVazia() > 0L) {
            JOptionPane.showMessageDialog(
                    this,
                    "A tabela auxiliar LancamAux não está vazia.\n"
                            + "Clique em '1. Esvaziar Arquivo Auxiliar (F5)' antes de importar um novo arquivo.",
                    "LancamAux Não Vazia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser chooser = new JFileChooser(new File("."));
        chooser.setDialogTitle("Selecionar Arquivo de Lançamentos (.csv / .txt)");
        chooser.setFileFilter(new FileNameExtensionFilter("Arquivos CSV / TXT (*.csv, *.txt)", "csv", "txt"));

        File csvBd = new File("./bd/Lancamen.csv");
        File txtRaiz = new File(UExportacao.ARQ_LANCAMENTOS);
        if (csvBd.isFile()) {
            chooser.setSelectedFile(csvBd);
        } else if (txtRaiz.isFile()) {
            chooser.setSelectedFile(txtRaiz);
        }

        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        carregarArquivoParaLancamAux(chooser.getSelectedFile());
    }

    public void carregarArquivoDunga() {
        if (uLancamAux.verSeTabelaLancamAuxVazia() > 0L) {
            JOptionPane.showMessageDialog(
                    this,
                    "A tabela auxiliar LancamAux não está vazia.\n"
                            + "Clique em '1. Esvaziar Arquivo Auxiliar (F5)' antes de carregar o arquivo Dunga.",
                    "LancamAux Não Vazia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nomeDunga = jrbtnDungInic.isSelected()
                ? UExportacao.TipoDunga.SALDO_INICIAL.getNomeArquivo()
                : (jrbtnDungMov.isSelected()
                        ? UExportacao.TipoDunga.MOVIMENTO.getNomeArquivo()
                        : UExportacao.TipoDunga.SALDO_FINAL.getNomeArquivo());

        File arquivo = new File(nomeDunga);
        if (!arquivo.isFile()) {
            JFileChooser chooser = new JFileChooser(new File("."));
            chooser.setDialogTitle("Localizar Arquivo Dunga (" + nomeDunga + ")");
            chooser.setFileFilter(new FileNameExtensionFilter("Arquivos Dunga / CSV / TXT (*.txt, *.csv)", "txt", "csv"));
            if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
                return;
            }
            arquivo = chooser.getSelectedFile();
        }
        carregarArquivoParaLancamAux(arquivo);
    }

    private void carregarArquivoParaLancamAux(File arquivo) {
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        UImportacao.ResultadoImportacao res = importacao.importarArquivoParaLancamAux(arquivo);
        setCursor(Cursor.getDefaultCursor());

        atualizarTela(false);

        if (res.sucesso()) {
            jlblStatus.setForeground(COR_VERDE);
            jlblStatus.setText("Carregados " + res.quantidadeRegistros()
                    + " registro(s) em LancamAux. Próximo passo: Validar Dados Importados (F7).");
            JOptionPane.showMessageDialog(
                    this,
                    res.mensagem()
                            + "\n\nArquivo: " + res.caminhoArquivo()
                            + "\nRegistros carregados em LancamAux: " + res.quantidadeRegistros()
                            + "\nSoma Débitos: R$ " + UExportacao.formatarMoedaBR(res.somaDebitos())
                            + "\nSoma Créditos: R$ " + UExportacao.formatarMoedaBR(res.somaCreditos()),
                    "Importação para LancamAux Concluída",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            jlblStatus.setForeground(COR_VERMELHO);
            jlblStatus.setText("Falha ao carregar arquivo para LancamAux.");
            exibirListaDeErros("Erro ao Importar para LancamAux", res.mensagem(), res.detalhesErros());
        }
    }

    // ==================== Estágio 2: Validar Dados em LancamAux ====================

    public void validarDadosImportados() {
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        UImportacao.ResultadoValidacao val = importacao.validarLancamAux();
        setCursor(Cursor.getDefaultCursor());

        validacaoAprovada = val.aprovado();
        atualizarTela(val.aprovado());

        if (val.aprovado()) {
            jlblStatus.setForeground(COR_VERDE);
            jlblStatus.setText(val.resumo());
            JOptionPane.showMessageDialog(
                    this,
                    val.resumo()
                            + "\n\nRegistros validados: " + val.quantidadeRegistros()
                            + "\nSoma Débitos: R$ " + UExportacao.formatarMoedaBR(val.somaDebitos())
                            + "\nSoma Créditos: R$ " + UExportacao.formatarMoedaBR(val.somaCreditos())
                            + "\nDiferença: R$ " + UExportacao.formatarMoedaBR(val.diferenca())
                            + "\n\nAgora você já pode acionar '4. Transferir Dados (F8)'.",
                    "Validação Aprovada",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            jlblEstadoValidacao.setText("REPROVADO");
            jlblEstadoValidacao.setForeground(COR_VERMELHO);
            jlblEstadoValidacao.setBackground(new Color(255, 232, 232));
            jlblStatus.setForeground(COR_VERMELHO);
            jlblStatus.setText(val.resumo());
            exibirListaDeErros("Validação Reprovada — Transferência Bloqueada", val.resumo(), val.erros());
        }
    }

    // ==================== Estágio 3: Transferir LancamAux -> lancamentos ====================

    public void transferirDados() {
        if (!validacaoAprovada) {
            JOptionPane.showMessageDialog(
                    this,
                    "Execute '3. Validar Dados Importados (F7)' e garanta que TODOS os registros\n"
                            + "sejam aprovados antes de transferir para a tabela Lancamentos.",
                    "Validação Obrigatória",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        UImportacao.ModoImportacaoLancamentos modo = obterModoSelecionado();
        int resp = JOptionPane.showConfirmDialog(
                this,
                "Deseja transferir os registros validados de LancamAux para a tabela Lancamentos?\n\n"
                        + "Modo selecionado:\n • " + modo.getDescricao(),
                "Confirmar Transferência",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (resp != JOptionPane.YES_OPTION) {
            return;
        }

        UImportacao.ResultadoImportacao res;
        jbtnTransferirDados.setEnabled(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            res = importacao.transferirLancamAuxParaLancamentos(modo);
        } finally {
            setCursor(Cursor.getDefaultCursor());
            jbtnTransferirDados.setEnabled(true);
        }

        // Reseta validação para impedir transferência duplicada acidental
        atualizarTela(false);

        if (res.sucesso()) {
            int totalPersistido = SelectApp.contarRegistros("lancamentos");
            jlblStatus.setForeground(COR_VERDE);
            jlblStatus.setText(res.mensagem());
            JOptionPane.showMessageDialog(
                    this,
                    res.mensagem()
                            + "\n\nRegistros confirmados em Lancamentos (H2): "
                            + (totalPersistido >= 0 ? totalPersistido : "erro ao consultar")
                            + "\nSoma Débitos: R$ " + UExportacao.formatarMoedaBR(res.somaDebitos())
                            + "\nSoma Créditos: R$ " + UExportacao.formatarMoedaBR(res.somaCreditos()),
                    "Transferência Concluída",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            jlblStatus.setForeground(COR_VERMELHO);
            jlblStatus.setText("Transferência bloqueada ou falhou no H2.");
            exibirListaDeErros("Transferência Bloqueada", res.mensagem(), res.detalhesErros());
        }
    }

    private void exibirListaDeErros(String titulo, String resumo, List<String> erros) {
        if (erros == null || erros.isEmpty()) {
            JOptionPane.showMessageDialog(this, resumo, titulo, JOptionPane.WARNING_MESSAGE);
            return;
        }
        StringBuilder sb = new StringBuilder(resumo).append("\n\nLista de inconsistências:\n");
        int limite = Math.min(erros.size(), 500);
        for (int i = 0; i < limite; i++) {
            sb.append(i + 1).append(". ").append(erros.get(i)).append("\n");
        }
        if (erros.size() > limite) {
            sb.append("\n... e mais ").append(erros.size() - limite)
              .append(" erro(s). Consulte o arquivo completo em ")
              .append(UImportacao.ARQ_ERROS_IMPORTACAO).append(".");
        }

        JTextArea area = new JTextArea(sb.toString());
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(680, 340));
        JOptionPane.showMessageDialog(this, scroll, titulo, JOptionPane.ERROR_MESSAGE);
    }

    public void voltar() {
        dispose();
    }
}
