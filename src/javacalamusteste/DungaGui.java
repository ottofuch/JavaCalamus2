package javacalamusteste;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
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
import java.sql.SQLException;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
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
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumn;

/**
 * Módulo Folha: Exportar Dunga — Saldo Inicial / Movimento / Saldo Final
 * (Java 17 LTS + Swing puro + H2 + BigDecimal).
 *
 * - Exibe no topo à esquerda a Data Inicial e a Data Final do período atual.
 * - Ao lado, três JRadioButton em ButtonGroup: Saldo Inicial, Movimento e Saldo Final
 *   (padrão usual: Saldo Final, para inicializar o exercício seguinte).
 * - Campo de texto para informar o Complemento (até 70 caracteres) gravado em todos os registros exportados.
 * - Gera DungInic.txt, DungMov.txt ou DungFin.txt com separador ';' e datas AAAAMMDD.
 */
public class DungaGui extends JDialog {

    private static final Color COR_CABECALHO = new Color(34, 74, 108);
    private static final Color COR_PAINEL_DATAS = new Color(234, 246, 236);
    private static final Color COR_PAINEL_OPCOES = new Color(234, 246, 250);
    private static final Color COR_PAINEL_INFO = new Color(248, 249, 252);
    private static final Font FONTE_TITULO = new Font("Dialog", Font.BOLD, 15);
    private static final Font FONTE_BOTAO = new Font("Dialog", Font.BOLD, 12);

    private final UExportacao exportacao = new UExportacao();

    private JTextField jtxfDataInicial;
    private JTextField jtxfDataFinal;
    private JLabel jlblSaldoEscolhido;

    private ButtonGroup grupoOpcoes;
    private JRadioButton jrbtnSaldoInicial;
    private JRadioButton jrbtnMovimento;
    private JRadioButton jrbtnSaldoFinal;

    private JTextField jtxfComplemento;
    private JButton jbtnAtivar;
    private JButton jbtnVoltar;
    private JLabel jlblStatus;

    private PlanoDeContasTableData tableModel;
    private JTable tabelaContas;

    public DungaGui(Frame owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Exportar Dunga" : title, true);
        inicializarInterface();
    }

    public DungaGui(Frame owner, String title, String message, Connection con) {
        this(owner, title, message);
    }

    public DungaGui(JDialog owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Exportar Dunga" : title, true);
        inicializarInterface();
    }

    public DungaGui(JDialog owner, String title, String message, Connection con) {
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

        JLabel lblTitulo = new JLabel(
                "Exportar Dunga — Saldo Inicial / Movimento / Saldo Final", SwingConstants.CENTER);
        lblTitulo.setFont(FONTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel(
                "Exporta saldos/movimentos das contas analíticas no formato de lançamentos (separador ';', datas AAAAMMDD)",
                SwingConstants.CENTER);
        lblSub.setFont(new Font("Dialog", Font.PLAIN, 12));
        lblSub.setForeground(new Color(220, 232, 245));

        painelTopo.add(lblTitulo, BorderLayout.NORTH);
        painelTopo.add(lblSub, BorderLayout.SOUTH);
        add(painelTopo, BorderLayout.NORTH);

        // Corpo central
        JPanel painelCorpo = new JPanel(new BorderLayout(8, 8));
        painelCorpo.setBorder(BorderFactory.createEmptyBorder(4, 14, 4, 14));

        // Linha superior: Datas do Período (esquerda) | Opções Radio (centro) | Info Arquivos (direita)
        JPanel painelControlesTopo = new JPanel(new GridLayout(1, 3, 10, 0));
        painelControlesTopo.add(criarPainelDatasPeriodo());
        painelControlesTopo.add(criarPainelOpcoesDunga());
        painelControlesTopo.add(criarPainelArquivosGerados());

        // Painel intermediário: Complemento
        JPanel painelComplemento = criarPainelComplemento();

        JPanel painelSuperiorCompleto = new JPanel(new BorderLayout(8, 8));
        painelSuperiorCompleto.add(painelControlesTopo, BorderLayout.CENTER);
        painelSuperiorCompleto.add(painelComplemento, BorderLayout.SOUTH);

        painelCorpo.add(painelSuperiorCompleto, BorderLayout.NORTH);
        painelCorpo.add(criarPainelTabelaAnaliticas(), BorderLayout.CENTER);

        add(painelCorpo, BorderLayout.CENTER);

        // Rodapé
        JPanel painelRodape = new JPanel(new BorderLayout(10, 0));
        painelRodape.setBorder(BorderFactory.createEmptyBorder(2, 14, 10, 14));

        jlblStatus = new JLabel("Selecione o tipo (padrão: Saldo Final), informe o Complemento e clique em Ativar (F8).");
        jlblStatus.setFont(new Font("Dialog", Font.PLAIN, 12));
        jlblStatus.setForeground(new Color(45, 70, 95));

        JPanel botoesRodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        jbtnAtivar = new JButton("Ativar / Exportar (F8)");
        jbtnAtivar.setFont(FONTE_BOTAO);
        jbtnAtivar.setPreferredSize(new Dimension(180, 32));
        jbtnAtivar.addActionListener(e -> ativar());

        jbtnVoltar = new JButton("Voltar (F4)");
        jbtnVoltar.setFont(FONTE_BOTAO);
        jbtnVoltar.setPreferredSize(new Dimension(115, 32));
        jbtnVoltar.addActionListener(e -> voltar());

        botoesRodape.add(jbtnAtivar);
        botoesRodape.add(jbtnVoltar);

        painelRodape.add(jlblStatus, BorderLayout.CENTER);
        painelRodape.add(botoesRodape, BorderLayout.EAST);
        add(painelRodape, BorderLayout.SOUTH);

        configurarAtalhos();
        carregarDadosIniciais();

        setSize(860, 560);
        setMinimumSize(new Dimension(780, 500));
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }

    private JPanel criarPainelDatasPeriodo() {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(COR_PAINEL_DATAS);
        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Período Atual ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(2, 2, 2, 2);

        gbc.gridy = 0;
        painel.add(new JLabel("Data Inicial:"), gbc);

        gbc.gridy = 1;
        jtxfDataInicial = new JTextField();
        jtxfDataInicial.setEditable(false);
        jtxfDataInicial.setFocusable(false);
        jtxfDataInicial.setHorizontalAlignment(SwingConstants.CENTER);
        jtxfDataInicial.setFont(new Font("Monospaced", Font.BOLD, 13));
        jtxfDataInicial.setBackground(new Color(255, 243, 210));
        painel.add(jtxfDataInicial, gbc);

        gbc.gridy = 2;
        painel.add(new JLabel("Data Final:"), gbc);

        gbc.gridy = 3;
        jtxfDataFinal = new JTextField();
        jtxfDataFinal.setEditable(false);
        jtxfDataFinal.setFocusable(false);
        jtxfDataFinal.setHorizontalAlignment(SwingConstants.CENTER);
        jtxfDataFinal.setFont(new Font("Monospaced", Font.BOLD, 13));
        jtxfDataFinal.setBackground(new Color(255, 243, 210));
        painel.add(jtxfDataFinal, gbc);

        gbc.gridy = 4;
        gbc.insets = new Insets(8, 2, 2, 2);
        jlblSaldoEscolhido = new JLabel("SALDO FINAL", SwingConstants.CENTER);
        jlblSaldoEscolhido.setFont(new Font("Dialog", Font.BOLD, 13));
        jlblSaldoEscolhido.setForeground(new Color(20, 65, 140));
        jlblSaldoEscolhido.setOpaque(true);
        jlblSaldoEscolhido.setBackground(Color.WHITE);
        jlblSaldoEscolhido.setBorder(BorderFactory.createLineBorder(new Color(140, 165, 195)));
        painel.add(jlblSaldoEscolhido, gbc);

        return painel;
    }

    private JPanel criarPainelOpcoesDunga() {
        JPanel painel = new JPanel(new GridLayout(3, 1, 4, 6));
        painel.setBackground(COR_PAINEL_OPCOES);
        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Exportar Valores de ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        jrbtnSaldoInicial = new JRadioButton("Saldo Inicial (F2)");
        jrbtnMovimento = new JRadioButton("Movimento (F3)");
        jrbtnSaldoFinal = new JRadioButton("Saldo Final (F5)");

        jrbtnSaldoInicial.setMnemonic(KeyEvent.VK_I);
        jrbtnMovimento.setMnemonic(KeyEvent.VK_M);
        jrbtnSaldoFinal.setMnemonic(KeyEvent.VK_F);

        for (JRadioButton rb : new JRadioButton[]{jrbtnSaldoInicial, jrbtnMovimento, jrbtnSaldoFinal}) {
            rb.setBackground(COR_PAINEL_OPCOES);
            rb.setFont(new Font("Dialog", Font.BOLD, 12));
            rb.setFocusPainted(false);
        }

        // Padrão usual: Saldo Final (para inicializar o exercício seguinte)
        jrbtnSaldoFinal.setSelected(true);

        jrbtnSaldoInicial.addActionListener(e -> atualizarIndicadorTipo());
        jrbtnMovimento.addActionListener(e -> atualizarIndicadorTipo());
        jrbtnSaldoFinal.addActionListener(e -> atualizarIndicadorTipo());

        grupoOpcoes = new ButtonGroup();
        grupoOpcoes.add(jrbtnSaldoInicial);
        grupoOpcoes.add(jrbtnMovimento);
        grupoOpcoes.add(jrbtnSaldoFinal);

        painel.add(jrbtnSaldoInicial);
        painel.add(jrbtnMovimento);
        painel.add(jrbtnSaldoFinal);
        return painel;
    }

    private JPanel criarPainelArquivosGerados() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(COR_PAINEL_INFO);
        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Arquivos Gerados ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));

        JTextArea txtInfo = new JTextArea(
                "Arquivos conforme a opção:\n"
                        + " • Saldo Inicial -> DungInic.txt\n"
                        + " • Movimento     -> DungMov.txt\n"
                        + " • Saldo Final   -> DungFin.txt\n\n"
                        + "Para importar no exercício seguinte,\n"
                        + "renomeie o arquivo gerado para:\n"
                        + "   Lancamen.txt");
        txtInfo.setEditable(false);
        txtInfo.setFocusable(false);
        txtInfo.setBackground(COR_PAINEL_INFO);
        txtInfo.setForeground(new Color(25, 60, 120));
        txtInfo.setFont(new Font("Dialog", Font.PLAIN, 12));

        painel.add(txtInfo, BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarPainelComplemento() {
        JPanel painel = new JPanel(new BorderLayout(8, 4));
        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Complemento Gravado em Todos os Registros (até 70 caracteres) — F12 ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(4, 8, 6, 8)));

        jtxfComplemento = new JTextField();
        jtxfComplemento.setFont(new Font("Dialog", Font.PLAIN, 13));
        jtxfComplemento.setToolTipText("Texto gravado no campo Complemento de todos os registros exportados");
        painel.add(jtxfComplemento, BorderLayout.CENTER);

        return painel;
    }

    private JPanel criarPainelTabelaAnaliticas() {
        JPanel painel = new JPanel(new BorderLayout(4, 4));
        painel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                " Contas Analíticas do Plano de Contas ",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Dialog", Font.BOLD, 12)));

        tableModel = new PlanoDeContasTableData();
        tabelaContas = new JTable();
        tabelaContas.setAutoCreateColumnsFromModel(false);
        tabelaContas.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tabelaContas.setColumnSelectionAllowed(false);
        tabelaContas.setModel(tableModel);

        for (int k = 0; k < tableModel.getColumnCount(); k++) {
            DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
            renderer.setHorizontalAlignment(PlanoDeContasTableData.m_columns[k].m_alignment);
            TableColumn col = new TableColumn(k, PlanoDeContasTableData.m_columns[k].m_width, renderer, null);
            tabelaContas.addColumn(col);
        }

        JScrollPane scroll = new JScrollPane(tabelaContas);
        scroll.setPreferredSize(new Dimension(800, 175));
        painel.add(scroll, BorderLayout.CENTER);

        return painel;
    }

    private void configurarAtalhos() {
        registrarAtalho(KeyEvent.VK_F2, "saldoInicial", () -> {
            jrbtnSaldoInicial.setSelected(true);
            atualizarIndicadorTipo();
        });
        registrarAtalho(KeyEvent.VK_F3, "movimento", () -> {
            jrbtnMovimento.setSelected(true);
            atualizarIndicadorTipo();
        });
        registrarAtalho(KeyEvent.VK_F5, "saldoFinal", () -> {
            jrbtnSaldoFinal.setSelected(true);
            atualizarIndicadorTipo();
        });
        registrarAtalho(KeyEvent.VK_F8, "ativar", this::ativar);
        registrarAtalho(KeyEvent.VK_F12, "focarComplemento", () -> jtxfComplemento.requestFocusInWindow());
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

    private void carregarDadosIniciais() {
        // Carrega datas do período (prioriza planodecontas; fallback parametrosvariaveis)
        UPlanoContas uPlano = new UPlanoContas();
        UParamVar uParamVar = new UParamVar();

        String dataIni = uPlano.obterDataInicial(null, "/");
        if (dataIni == null || dataIni.isBlank()) {
            dataIni = ValidadorData.formatarParaExibicao(uParamVar.obterDataInicial());
        }
        String dataFin = uPlano.obterDataFinal(null, "/");
        if (dataFin == null || dataFin.isBlank()) {
            dataFin = ValidadorData.formatarParaExibicao(uParamVar.obterDataFinal());
        }

        jtxfDataInicial.setText(dataIni.isBlank() ? "--/--/----" : dataIni);
        jtxfDataFinal.setText(dataFin.isBlank() ? "--/--/----" : dataFin);

        // Carrega tabela de contas analíticas via H2
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            String sql = """
                    SELECT codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA,
                           SALDOINICIACAO, GRAU, DATAINIC, DATAFIN,
                           SALDINICDEB, SALDINICCRED, MOVDEB, MOVCRED, SALDFINDEB, SALDFINCRED
                    FROM planodecontas
                    WHERE UPPER(TRIM(TIPODECONTA)) = 'A'
                    ORDER BY codigoreduzido
                    """;
            tableModel.retrieveDataPCLTD(sql);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar contas analíticas do Plano de Contas:\n" + ex.getMessage(),
                    "Erro de Consulta",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            setCursor(Cursor.getDefaultCursor());
        }

        atualizarIndicadorTipo();
    }

    private UExportacao.TipoDunga obterTipoSelecionado() {
        if (jrbtnSaldoInicial.isSelected()) {
            return UExportacao.TipoDunga.SALDO_INICIAL;
        }
        if (jrbtnMovimento.isSelected()) {
            return UExportacao.TipoDunga.MOVIMENTO;
        }
        return UExportacao.TipoDunga.SALDO_FINAL;
    }

    private void atualizarIndicadorTipo() {
        UExportacao.TipoDunga tipo = obterTipoSelecionado();
        jlblSaldoEscolhido.setText(tipo.getDescricao().toUpperCase());
    }

    public void ativar() {
        UExportacao.TipoDunga tipo = obterTipoSelecionado();
        atualizarIndicadorTipo();

        String complemento = jtxfComplemento.getText() == null ? "" : jtxfComplemento.getText().trim();

        if (complemento.length() > 70) {
            int respTrunc = JOptionPane.showConfirmDialog(
                    this,
                    "O texto do Complemento possui mais de 70 caracteres (" + complemento.length()
                            + ") e será truncado.\nDeseja continuar assim mesmo?",
                    "Complemento Acima de 70 Caracteres",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
            if (respTrunc != JOptionPane.YES_OPTION) {
                jtxfComplemento.requestFocusInWindow();
                return;
            }
            complemento = complemento.substring(0, 70);
            jtxfComplemento.setText(complemento);
        } else if (complemento.isEmpty()) {
            int respPadrao = JOptionPane.showConfirmDialog(
                    this,
                    "O campo Complemento está vazio. Será utilizado o texto padrão '"
                            + tipo.getComplementoPadrao() + "'.\nDeseja continuar?",
                    "Complemento Padrão",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
            if (respPadrao != JOptionPane.YES_OPTION) {
                jtxfComplemento.requestFocusInWindow();
                return;
            }
        }

        int respConf = JOptionPane.showConfirmDialog(
                this,
                "Deseja exportar Dunga (" + tipo.getDescricao() + ") para o arquivo "
                        + tipo.getNomeArquivo() + "?",
                "Confirmar Exportação Dunga",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (respConf != JOptionPane.YES_OPTION) {
            return;
        }

        UExportacao.ResultadoExportacao res = exportacao.exportarDunga(tipo, complemento);
        if (res.sucesso()) {
            BigDecimal dif = res.diferenca();
            jlblStatus.setForeground(new Color(20, 110, 45));
            jlblStatus.setText("Exportado: " + res.nomeArquivo()
                    + " (" + res.quantidadeRegistros() + " partida(s))");
            JOptionPane.showMessageDialog(
                    this,
                    res.mensagem()
                            + "\n\nArquivo: " + res.caminhoCompleto()
                            + "\nRegistros exportados: " + res.quantidadeRegistros()
                            + "\nTotal Débitos: R$ " + UExportacao.formatarMoedaBR(res.somaDebitos())
                            + "\nTotal Créditos: R$ " + UExportacao.formatarMoedaBR(res.somaCreditos())
                            + "\nDiferença: R$ " + UExportacao.formatarMoedaBR(dif),
                    "Exportação Dunga Concluída",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            jlblStatus.setForeground(new Color(175, 30, 30));
            jlblStatus.setText("Exportação Dunga não concluída.");
            JOptionPane.showMessageDialog(
                    this,
                    res.mensagem(),
                    "Aviso de Exportação Dunga",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    public void voltar() {
        dispose();
    }
}
