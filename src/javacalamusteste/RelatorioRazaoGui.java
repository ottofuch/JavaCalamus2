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
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.swing.AbstractAction;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

/**
 * Módulo Folha: Relatório do Livro Razão Analítico (Etapa 12 — Java 17 + H2 + HTML A4).
 * Interface 100% em Java Swing puro (sem .form), sem opções legadas de matricial/colunas fixas.
 */
public class RelatorioRazaoGui extends JDialog {

    private final JTextField txtDataInicial = new JTextField(10);
    private final JTextField txtDataFinal = new JTextField(10);

    private final JRadioButton rbTodasContas = new JRadioButton("Todas as Contas Analíticas", true);
    private final JRadioButton rbContasSelecionadas = new JRadioButton("Contas Selecionadas:");
    private final JTextField txtContasSelecionadas = new JTextField(32);

    private final JCheckBox chkMovimentoZero = new JCheckBox("Imprimir contas sem movimento e saldo zero", false);
    private final JCheckBox chkQuebraPagina = new JCheckBox("Quebrar página a cada conta na impressão (A4)", false);
    private final JCheckBox chkDataHoje = new JCheckBox("Imprimir data de emissão no cabeçalho", true);

    private final JButton btnVisualizar = new JButton("Visualizar Relatório  (F8)");
    private final JButton btnAbrirNavegador = new JButton("Abrir no Navegador / PDF  (F5)");
    private final JButton btnPlanoDeContas = new JButton("Plano de Contas  (F2)");
    private final JButton btnVoltar = new JButton("Voltar  (F4 / ESC)");

    // ==================== Construtores Compatíveis ====================

    public RelatorioRazaoGui(Frame f, String title, String message) {
        this(f, title, message, null);
    }

    public RelatorioRazaoGui(Frame f, String title, String message, Connection con) {
        super(f, title != null && !title.isBlank() ? title : "Relatório — Livro Razão", true);
        inicializarDialogo(true);
    }

    public RelatorioRazaoGui(JDialog f, String title, String message, Connection con) {
        super(f, title != null && !title.isBlank() ? title : "Relatório — Livro Razão", true);
        inicializarDialogo(true);
    }

    RelatorioRazaoGui(Frame f, boolean exibir) {
        super(f, "Relatório — Livro Razão", true);
        inicializarDialogo(exibir);
    }

    private void inicializarDialogo(boolean exibir) {
        montarInterface();
        preencherPeriodoPadrao();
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
        JLabel lblTitulo = new JLabel("Relatório — Livro Razão Analítico");
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        JLabel lblSub = new JLabel("Apuração em BigDecimal com Saldo Inicial, Movimento e Saldo Acumulado por conta analítica.");
        lblSub.setFont(new Font("Dialog", Font.PLAIN, 11));
        lblSub.setForeground(new Color(210, 226, 245));
        topo.add(lblTitulo, BorderLayout.NORTH);
        topo.add(lblSub, BorderLayout.SOUTH);
        add(topo, BorderLayout.NORTH);

        // Formulário
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setBorder(new EmptyBorder(8, 14, 4, 14));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;

        Font fonteCampo = new Font(Font.MONOSPACED, Font.PLAIN, 13);
        URelatorioHtml.configurarCampoTexto(txtDataInicial, 10, fonteCampo);
        URelatorioHtml.configurarCampoTexto(txtDataFinal, 10, fonteCampo);
        URelatorioHtml.configurarCampoTexto(txtContasSelecionadas, 32, fonteCampo);
        txtContasSelecionadas.setEnabled(false);
        txtContasSelecionadas.setToolTipText(
                "Informe códigos reduzidos ou classificações/prefixos separados por vírgula (ex.: 10, 20, 1.01)");

        // Painel Período
        JPanel pnlPeriodo = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        pnlPeriodo.setBorder(new TitledBorder(" Período do Razão "));
        pnlPeriodo.add(new JLabel("Data Inicial *:"));
        pnlPeriodo.add(txtDataInicial);
        pnlPeriodo.add(new JLabel("Data Final *:"));
        pnlPeriodo.add(txtDataFinal);

        gbc.gridx = 0;
        gbc.gridy = 0;
        centro.add(pnlPeriodo, gbc);

        // Painel Seleção de Contas
        ButtonGroup bgContas = new ButtonGroup();
        bgContas.add(rbTodasContas);
        bgContas.add(rbContasSelecionadas);

        JPanel pnlContas = new JPanel(new GridBagLayout());
        pnlContas.setBorder(new CompoundBorder(
                new TitledBorder(" Seleção de Contas Analíticas "),
                new EmptyBorder(6, 10, 6, 10)
        ));
        GridBagConstraints gc = new GridBagConstraints();
        gc.anchor = GridBagConstraints.WEST;
        gc.insets = new Insets(3, 4, 3, 6);

        gc.gridx = 0; gc.gridy = 0; gc.gridwidth = 2;
        pnlContas.add(rbTodasContas, gc);

        gc.gridy = 1; gc.gridwidth = 1;
        pnlContas.add(rbContasSelecionadas, gc);
        gc.gridx = 1;
        pnlContas.add(txtContasSelecionadas, gc);

        gc.gridx = 1; gc.gridy = 2;
        JLabel lblDica = new JLabel(
                "<html><i>Ex.: códigos reduzidos (10, 25) ou classificações/grupos (1.01, 3.01.01) separados por vírgula.</i></html>");
        lblDica.setFont(new Font("Dialog", Font.PLAIN, 11));
        lblDica.setForeground(Color.DARK_GRAY);
        pnlContas.add(lblDica, gc);

        gbc.gridy = 1;
        centro.add(pnlContas, gbc);

        // Painel Opções
        JPanel pnlOpcoes = new JPanel(new GridBagLayout());
        pnlOpcoes.setBorder(new CompoundBorder(
                new TitledBorder(" Opções de Impressão (A4) "),
                new EmptyBorder(6, 10, 6, 10)
        ));
        GridBagConstraints go = new GridBagConstraints();
        go.gridx = 0; go.anchor = GridBagConstraints.WEST; go.weightx = 1.0;
        go.insets = new Insets(2, 4, 2, 4);
        go.gridy = 0; pnlOpcoes.add(chkMovimentoZero, go);
        go.gridy = 1; pnlOpcoes.add(chkQuebraPagina, go);
        go.gridy = 2; pnlOpcoes.add(chkDataHoje, go);

        gbc.gridy = 2;
        centro.add(pnlOpcoes, gbc);
        add(centro, BorderLayout.CENTER);

        // Rodapé
        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 10));
        rodape.setBorder(new EmptyBorder(0, 10, 6, 10));
        btnVisualizar.setFont(new Font("Dialog", Font.BOLD, 12));
        btnAbrirNavegador.setFocusable(false);
        btnPlanoDeContas.setFocusable(false);
        btnVoltar.setFocusable(false);

        rodape.add(btnPlanoDeContas);
        rodape.add(btnVisualizar);
        rodape.add(btnAbrirNavegador);
        rodape.add(btnVoltar);
        add(rodape, BorderLayout.SOUTH);

        pack();
        int larg = Math.max(getWidth() + 30, 680);
        int alt = Math.max(getHeight() + 16, 430);
        setSize(larg, alt);
        setMinimumSize(new Dimension(larg, alt));
        setLocationRelativeTo(getOwner());
    }

    private void preencherPeriodoPadrao() {
        URelatorioHtml.PeriodoReferencia ref = URelatorioHtml.obterPeriodoReferencia();
        txtDataInicial.setText(ref.dataInicialAAAAMMDD());
        txtDataFinal.setText(ref.dataFinalAAAAMMDD());
    }

    private void configurarEventosEAtalhos() {
        FocusAdapter normalizadorData = new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                JTextField campo = (JTextField) e.getComponent();
                String norm = URelatorioHtml.normalizarData(campo.getText());
                if (norm != null) {
                    campo.setText(norm);
                }
            }
        };
        txtDataInicial.addFocusListener(normalizadorData);
        txtDataFinal.addFocusListener(normalizadorData);

        rbTodasContas.addActionListener(e -> txtContasSelecionadas.setEnabled(false));
        rbContasSelecionadas.addActionListener(e -> {
            txtContasSelecionadas.setEnabled(true);
            txtContasSelecionadas.requestFocusInWindow();
        });

        btnVisualizar.addActionListener(e -> acaoGerar(false));
        btnAbrirNavegador.addActionListener(e -> acaoGerar(true));
        btnPlanoDeContas.addActionListener(e ->
                new MostrarPlanoDeContasGui(this, "Consulta — Plano de Contas", "Consulta"));
        btnVoltar.addActionListener(e -> dispose());

        registrarAtalho(KeyEvent.VK_F2, "planoF2", () -> btnPlanoDeContas.doClick());
        registrarAtalho(KeyEvent.VK_F4, "voltarF4", this::dispose);
        registrarAtalho(KeyEvent.VK_ESCAPE, "voltarEsc", this::dispose);
        registrarAtalho(KeyEvent.VK_F5, "navegadorF5", () -> acaoGerar(true));
        registrarAtalho(KeyEvent.VK_F8, "visualizarF8", () -> acaoGerar(false));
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

    private void acaoGerar(boolean abrirDiretoNavegador) {
        String dataIni = ValidadorData.validarEConverterComPopup(this, txtDataInicial.getText(), "Data Inicial");
        if (dataIni == null) {
            txtDataInicial.requestFocusInWindow();
            return;
        }
        String dataFim = ValidadorData.validarEConverterComPopup(this, txtDataFinal.getText(), "Data Final");
        if (dataFim == null) {
            txtDataFinal.requestFocusInWindow();
            return;
        }
        txtDataInicial.setText(dataIni);
        txtDataFinal.setText(dataFim);

        if (!ValidadorData.isPeriodoValido(dataIni, dataFim)) {
            JOptionPane.showMessageDialog(
                    this,
                    "A Data Inicial não pode ser posterior à Data Final.",
                    "Período Inválido",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String filtroContas = rbContasSelecionadas.isSelected() ? txtContasSelecionadas.getText().trim() : "";
        if (rbContasSelecionadas.isSelected() && filtroContas.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Informe ao menos um código reduzido ou classificação contábil.",
                    "Contas Obrigatórias",
                    JOptionPane.WARNING_MESSAGE
            );
            txtContasSelecionadas.requestFocusInWindow();
            return;
        }

        try {
            String html = gerarHtml(
                    dataIni, dataFim, filtroContas,
                    chkMovimentoZero.isSelected(),
                    chkQuebraPagina.isSelected(),
                    chkDataHoje.isSelected()
            );
            if (abrirDiretoNavegador) {
                Path arquivo = URelatorioHtml.salvarRelatorioHtml("Relatorio_Razao", html);
                URelatorioHtml.abrirNoNavegador(arquivo);
            } else {
                VisualizadorRelatorioGui.exibir(this, "Livro Razão", "Relatorio_Razao", html);
            }
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException | IOException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao gerar Livro Razão:\n" + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ==================== Geração de HTML (H2 via SelectApp + PreparedStatement + BigDecimal) ====================

    public static String gerarHtml(
            String dataInicialInput,
            String dataFinalInput,
            String contasSelecionadasTexto,
            boolean incluirMovimentoZero,
            boolean quebrarPaginaPorConta,
            boolean imprimirDataHoje) throws SQLException {

        String dataIni = URelatorioHtml.normalizarData(dataInicialInput);
        String dataFim = URelatorioHtml.normalizarData(dataFinalInput);
        if (dataIni == null || dataFim == null || !ValidadorData.isPeriodoValido(dataIni, dataFim)) {
            throw new IllegalArgumentException("Período inválido para o Livro Razão.");
        }

        URelatorioHtml.CabecalhoEmpresa emp = URelatorioHtml.carregarCabecalhoEmpresa();

        record ContaAnalitica(int codigoReduzido, String classif, String nome) {
        }
        record MovimentoConta(
                String data, int clave, String contrapartida, String historico,
                BigDecimal debito, BigDecimal credito) {
        }

        List<ContaAnalitica> contas = new ArrayList<>();
        Map<Integer, BigDecimal> saldosIniciais = new HashMap<>();
        Map<Integer, List<MovimentoConta>> movimentosPorConta = new HashMap<>();

        List<String> tokensFiltro = parseTokensFiltro(contasSelecionadasTexto);

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2.");
            }

            // 1. Carrega contas analíticas (aplicando filtro se informado)
            String sqlContas = """
                    SELECT codigoreduzido, CODIGODECLASSIFICACAO, NOMEDACONTA
                    FROM planodecontas
                    WHERE UPPER(TRIM(TIPODECONTA)) = 'A'
                    ORDER BY CODIGODECLASSIFICACAO, codigoreduzido
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sqlContas);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int codRed = rs.getInt("codigoreduzido");
                    String classif = URelatorioHtml.limpar(rs.getString("CODIGODECLASSIFICACAO"));
                    String nome = URelatorioHtml.limpar(rs.getString("NOMEDACONTA"));
                    if (correspondeFiltro(codRed, classif, tokensFiltro)) {
                        contas.add(new ContaAnalitica(codRed, classif, nome));
                        saldosIniciais.put(codRed, URelatorioHtml.ZERO);
                        movimentosPorConta.put(codRed, new ArrayList<>());
                    }
                }
            }

            if (contas.isEmpty()) {
                throw new IllegalStateException("Nenhuma conta analítica encontrada para o critério selecionado.");
            }

            // 2. Saldos iniciais (datalancam < dataIni)
            String sqlDebAnt = """
                    SELECT debitoreduzido, COALESCE(SUM(valordebito), 0)
                    FROM lancamentos
                    WHERE datalancam < ? AND debitoreduzido > 0
                    GROUP BY debitoreduzido
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sqlDebAnt)) {
                ps.setString(1, dataIni);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        int cod = rs.getInt(1);
                        if (saldosIniciais.containsKey(cod)) {
                            saldosIniciais.put(cod, saldosIniciais.get(cod)
                                    .add(URelatorioHtml.normalizarValor(rs.getBigDecimal(2)))
                                    .setScale(2, RoundingMode.HALF_UP));
                        }
                    }
                }
            }

            String sqlCredAnt = """
                    SELECT creditoreduzido, COALESCE(SUM(valorcredito), 0)
                    FROM lancamentos
                    WHERE datalancam < ? AND creditoreduzido > 0
                    GROUP BY creditoreduzido
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sqlCredAnt)) {
                ps.setString(1, dataIni);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        int cod = rs.getInt(1);
                        if (saldosIniciais.containsKey(cod)) {
                            saldosIniciais.put(cod, saldosIniciais.get(cod)
                                    .subtract(URelatorioHtml.normalizarValor(rs.getBigDecimal(2)))
                                    .setScale(2, RoundingMode.HALF_UP));
                        }
                    }
                }
            }

            // 3. Movimentos no período [dataIni, dataFim]
            String sqlMov = """
                    SELECT clave, datalancam, debitoreduzido, debitolongo, nomecontadebito,
                           creditoreduzido, creditolongo, nomecontacredito,
                           valordebito, valorcredito, codigohistorico, textocodigohistorio, complemento
                    FROM lancamentos
                    WHERE datalancam >= ? AND datalancam <= ?
                    ORDER BY datalancam, clave
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sqlMov)) {
                ps.setString(1, dataIni);
                ps.setString(2, dataFim);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        int clave = rs.getInt("clave");
                        String dt = URelatorioHtml.limpar(rs.getString("datalancam"));
                        int debRed = rs.getInt("debitoreduzido");
                        String debLongo = URelatorioHtml.limpar(rs.getString("debitolongo"));
                        String debNome = URelatorioHtml.limpar(rs.getString("nomecontadebito"));
                        int credRed = rs.getInt("creditoreduzido");
                        String credLongo = URelatorioHtml.limpar(rs.getString("creditolongo"));
                        String credNome = URelatorioHtml.limpar(rs.getString("nomecontacredito"));
                        BigDecimal vDeb = URelatorioHtml.normalizarValor(rs.getBigDecimal("valordebito"));
                        BigDecimal vCred = URelatorioHtml.normalizarValor(rs.getBigDecimal("valorcredito"));

                        int codHist = rs.getInt("codigohistorico");
                        String txtHist = URelatorioHtml.limpar(rs.getString("textocodigohistorio"));
                        String compl = URelatorioHtml.limpar(rs.getString("complemento"));
                        String descHist = montarHistorico(codHist, txtHist, compl);

                        if (debRed > 0 && movimentosPorConta.containsKey(debRed)) {
                            String contra = credRed > 0 ? credRed + " " + credLongo + " " + credNome : "Diversas";
                            movimentosPorConta.get(debRed).add(
                                    new MovimentoConta(dt, clave, contra.trim(), descHist, vDeb, URelatorioHtml.ZERO));
                        }
                        if (credRed > 0 && movimentosPorConta.containsKey(credRed)) {
                            String contra = debRed > 0 ? debRed + " " + debLongo + " " + debNome : "Diversas";
                            movimentosPorConta.get(credRed).add(
                                    new MovimentoConta(dt, clave, contra.trim(), descHist, URelatorioHtml.ZERO, vCred));
                        }
                    }
                }
            }
        }

        StringBuilder corpo = new StringBuilder(8192);
        int contasImpressas = 0;

        for (ContaAnalitica conta : contas) {
            BigDecimal saldoIni = saldosIniciais.getOrDefault(conta.codigoReduzido(), URelatorioHtml.ZERO);
            List<MovimentoConta> movs = movimentosPorConta.getOrDefault(conta.codigoReduzido(), List.of());

            if (!incluirMovimentoZero && saldoIni.compareTo(BigDecimal.ZERO) == 0 && movs.isEmpty()) {
                continue;
            }

            boolean aplicarQuebra = quebrarPaginaPorConta && contasImpressas > 0;
            contasImpressas++;

            corpo.append("<div class=\"bloco-conta").append(aplicarQuebra ? " page-break" : "").append("\">")
                    .append("Conta: ").append(conta.codigoReduzido())
                    .append(" — ").append(URelatorioHtml.escaparHtml(conta.classif()))
                    .append(" — ").append(URelatorioHtml.escaparHtml(conta.nome()))
                    .append(" &nbsp;|&nbsp; Saldo Anterior: ").append(URelatorioHtml.formatarSaldoDC(saldoIni))
                    .append("</div>\n");

            corpo.append("<table class=\"dados\">\n<thead>\n<tr>\n");
            corpo.append("<th class=\"ctr\" style=\"width:9%;\">Data</th>\n");
            corpo.append("<th class=\"ctr\" style=\"width:6%;\">Clave</th>\n");
            corpo.append("<th style=\"width:24%;\">Contrapartida</th>\n");
            corpo.append("<th style=\"width:29%;\">Histórico / Complemento</th>\n");
            corpo.append("<th class=\"num\" style=\"width:10%;\">Débito</th>\n");
            corpo.append("<th class=\"num\" style=\"width:10%;\">Crédito</th>\n");
            corpo.append("<th class=\"num\" style=\"width:12%;\">Saldo</th>\n");
            corpo.append("</tr>\n</thead>\n<tbody>\n");

            BigDecimal saldoAtual = saldoIni;
            BigDecimal totDeb = URelatorioHtml.ZERO;
            BigDecimal totCred = URelatorioHtml.ZERO;

            if (movs.isEmpty()) {
                corpo.append("<tr><td colspan=\"6\"><i>Sem movimentação no período selecionado.</i></td>")
                        .append("<td class=\"num\">").append(URelatorioHtml.formatarSaldoDC(saldoAtual)).append("</td></tr>\n");
            } else {
                int idx = 0;
                for (MovimentoConta m : movs) {
                    idx++;
                    saldoAtual = saldoAtual.add(m.debito()).subtract(m.credito()).setScale(2, RoundingMode.HALF_UP);
                    totDeb = totDeb.add(m.debito()).setScale(2, RoundingMode.HALF_UP);
                    totCred = totCred.add(m.credito()).setScale(2, RoundingMode.HALF_UP);

                    corpo.append("<tr").append(idx % 2 == 0 ? " class=\"par\"" : "").append(">\n");
                    corpo.append("<td class=\"ctr\">").append(URelatorioHtml.formatarDataBR(m.data())).append("</td>\n");
                    corpo.append("<td class=\"ctr\">").append(m.clave()).append("</td>\n");
                    corpo.append("<td>").append(URelatorioHtml.escaparHtml(m.contrapartida())).append("</td>\n");
                    corpo.append("<td>").append(URelatorioHtml.escaparHtml(m.historico())).append("</td>\n");
                    corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarMoedaOuVazio(m.debito())).append("</td>\n");
                    corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarMoedaOuVazio(m.credito())).append("</td>\n");
                    corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarSaldoDC(saldoAtual)).append("</td>\n");
                    corpo.append("</tr>\n");
                }
            }

            corpo.append("<tr class=\"total\">\n");
            corpo.append("<td colspan=\"4\">TOTAIS DA CONTA (").append(movs.size()).append(" lançamento(s))</td>\n");
            corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarMoeda(totDeb)).append("</td>\n");
            corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarMoeda(totCred)).append("</td>\n");
            corpo.append("<td class=\"num\">").append(URelatorioHtml.formatarSaldoDC(saldoAtual)).append("</td>\n");
            corpo.append("</tr>\n");
            corpo.append("</tbody>\n</table>\n");
        }

        if (contasImpressas == 0) {
            throw new IllegalStateException(
                    "Nenhuma conta apresentou saldo ou movimentação no período selecionado.");
        }

        corpo.append("<div class=\"resumo\"><b>Total de contas exibidas no Razão:</b> ")
                .append(contasImpressas).append("</div>\n");

        String subtitulo = tokensFiltro.isEmpty()
                ? "Todas as Contas Analíticas"
                : "Contas Selecionadas: " + String.join(", ", tokensFiltro);
        String periodoTexto = URelatorioHtml.formatarDataBR(dataIni) + " a " + URelatorioHtml.formatarDataBR(dataFim);

        return URelatorioHtml.montarDocumentoHtml(
                "LIVRO RAZÃO ANALÍTICO", subtitulo, emp, periodoTexto, imprimirDataHoje, true, corpo.toString()
        );
    }

    private static List<String> parseTokensFiltro(String texto) {
        Set<String> tokens = new LinkedHashSet<>();
        if (texto != null && !texto.isBlank()) {
            for (String parte : texto.split("[,;\\s]+")) {
                String p = parte.trim();
                if (!p.isEmpty() && !"*".equals(p)) {
                    tokens.add(p);
                }
            }
        }
        return new ArrayList<>(tokens);
    }

    private static boolean correspondeFiltro(int codRed, String classif, List<String> tokens) {
        if (tokens.isEmpty()) {
            return true;
        }
        String redStr = String.valueOf(codRed);
        for (String tok : tokens) {
            if (tok.equals(redStr) || classif.equals(tok) || classif.startsWith(tok + ".")) {
                return true;
            }
        }
        return false;
    }

    private static String montarHistorico(int codHist, String txtHist, String compl) {
        StringBuilder sb = new StringBuilder();
        if (codHist > 0) {
            sb.append("[").append(codHist).append("] ");
        }
        if (!txtHist.isEmpty()) {
            sb.append(txtHist);
        }
        if (!compl.isEmpty()) {
            if (sb.length() > 0) {
                sb.append(" — ");
            }
            sb.append(compl);
        }
        return sb.toString();
    }
}
