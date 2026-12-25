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
import java.io.IOException;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.AbstractAction;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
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
 * Módulo Folha: Relatório do Plano de Contas (Etapa 12 — Java 17 + H2 + HTML A4).
 * Interface 100% em Java Swing puro (sem .form), sem opções legadas de matricial/colunas fixas.
 */
public class RelatorioPlanoDeContasGui extends JDialog {

    public enum FiltroTipo { TODAS, ANALITICAS, SINTETICAS }
    public enum CriterioOrdem { CLASSIFICACAO, CODIGO_REDUZIDO, NOME_CONTA }

    private final JRadioButton rbTodas = new JRadioButton("Analíticas e Sintéticas (Todas)", true);
    private final JRadioButton rbAnaliticas = new JRadioButton("Só Contas Analíticas");
    private final JRadioButton rbSinteticas = new JRadioButton("Só Contas Sintéticas / Raiz");

    private final JRadioButton rbOrdemClassif = new JRadioButton("Classificação Contábil", true);
    private final JRadioButton rbOrdemReduzido = new JRadioButton("Código Reduzido");
    private final JRadioButton rbOrdemNome = new JRadioButton("Nome da Conta");

    private final JRadioButton rbTodoPlano = new JRadioButton("Todo o Plano de Contas", true);
    private final JRadioButton rbUmGrupo = new JRadioButton("Um Grupo de Contas (prefixo):");
    private final JTextField txtGrupo = new JTextField(20);

    private final JComboBox<String> cmbGrauMaximo = new JComboBox<>();
    private final JCheckBox chkDataHoje = new JCheckBox("Exibir data de emissão no cabeçalho", true);

    private final JButton btnVisualizar = new JButton("Visualizar Relatório  (F8)");
    private final JButton btnAbrirNavegador = new JButton("Abrir no Navegador / PDF  (F5)");
    private final JButton btnPlanoDeContas = new JButton("Consultar Plano de Contas  (F2)");
    private final JButton btnVoltar = new JButton("Voltar  (F4 / ESC)");

    // ==================== Construtores Compatíveis ====================

    public RelatorioPlanoDeContasGui(Frame f, String title, String message) {
        this(f, title, message, null);
    }

    public RelatorioPlanoDeContasGui(Frame f, String title, String message, Connection con) {
        super(f, title != null && !title.isBlank() ? title : "Relatório — Plano de Contas", true);
        inicializarDialogo(true);
    }

    public RelatorioPlanoDeContasGui(JDialog f, String title, String message, Connection con) {
        super(f, title != null && !title.isBlank() ? title : "Relatório — Plano de Contas", true);
        inicializarDialogo(true);
    }

    RelatorioPlanoDeContasGui(Frame f, boolean exibir) {
        super(f, "Relatório — Plano de Contas", true);
        inicializarDialogo(exibir);
    }

    private void inicializarDialogo(boolean exibir) {
        montarInterface();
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
        JLabel lblTitulo = new JLabel("Relatório — Plano de Contas");
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        JLabel lblSub = new JLabel("Saída em HTML UTF-8 otimizada para papel A4 (impressoras jato de tinta / laser / PDF).");
        lblSub.setFont(new Font("Dialog", Font.PLAIN, 11));
        lblSub.setForeground(new Color(210, 226, 245));
        topo.add(lblTitulo, BorderLayout.NORTH);
        topo.add(lblSub, BorderLayout.SOUTH);
        add(topo, BorderLayout.NORTH);

        // Filtros
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setBorder(new EmptyBorder(8, 14, 4, 14));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 0.5;

        // Painel Tipo de Contas
        ButtonGroup bgTipo = new ButtonGroup();
        bgTipo.add(rbTodas);
        bgTipo.add(rbAnaliticas);
        bgTipo.add(rbSinteticas);
        JPanel pnlTipo = criarPainelRadios(" Tipo de Contas ", rbTodas, rbAnaliticas, rbSinteticas);

        gbc.gridx = 0;
        gbc.gridy = 0;
        centro.add(pnlTipo, gbc);

        // Painel Ordenação
        ButtonGroup bgOrdem = new ButtonGroup();
        bgOrdem.add(rbOrdemClassif);
        bgOrdem.add(rbOrdemReduzido);
        bgOrdem.add(rbOrdemNome);
        JPanel pnlOrdem = criarPainelRadios(" Critério de Ordenação ", rbOrdemClassif, rbOrdemReduzido, rbOrdemNome);

        gbc.gridx = 1;
        gbc.gridy = 0;
        centro.add(pnlOrdem, gbc);

        // Painel Abrangência e Grau
        JPanel pnlFiltro = new JPanel(new GridBagLayout());
        pnlFiltro.setBorder(new CompoundBorder(
                new TitledBorder(" Abrangência e Nível "),
                new EmptyBorder(8, 10, 8, 10)
        ));
        ButtonGroup bgAbrang = new ButtonGroup();
        bgAbrang.add(rbTodoPlano);
        bgAbrang.add(rbUmGrupo);

        URelatorioHtml.configurarCampoTexto(txtGrupo, 20, new Font(Font.MONOSPACED, Font.PLAIN, 13));
        txtGrupo.setEnabled(false);
        txtGrupo.setToolTipText("Informe o prefixo da classificação contábil (ex.: 1, 1.01, 3.05)");

        cmbGrauMaximo.addItem("Todos os graus");
        int grauMax = URelatorioHtml.obterGrauMaximoPlanoDeContas();
        for (int g = 1; g <= grauMax; g++) {
            cmbGrauMaximo.addItem("Até grau " + g);
        }

        GridBagConstraints gf = new GridBagConstraints();
        gf.anchor = GridBagConstraints.WEST;
        gf.insets = new Insets(4, 4, 4, 6);

        gf.gridx = 0;
        gf.gridy = 0;
        gf.gridwidth = 2;
        pnlFiltro.add(rbTodoPlano, gf);

        gf.gridy = 1;
        gf.gridwidth = 1;
        pnlFiltro.add(rbUmGrupo, gf);

        gf.gridx = 1;
        pnlFiltro.add(txtGrupo, gf);

        gf.gridx = 0;
        gf.gridy = 2;
        pnlFiltro.add(new JLabel("Nível / Grau máximo:"), gf);

        gf.gridx = 1;
        pnlFiltro.add(cmbGrauMaximo, gf);

        gf.gridx = 0;
        gf.gridy = 3;
        gf.gridwidth = 2;
        pnlFiltro.add(chkDataHoje, gf);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        centro.add(pnlFiltro, gbc);

        add(centro, BorderLayout.CENTER);

        // Barra inferior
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
        int larg = Math.max(getWidth() + 30, 660);
        int alt = Math.max(getHeight() + 16, 400);
        setSize(larg, alt);
        setMinimumSize(new Dimension(larg, alt));
        setLocationRelativeTo(getOwner());
    }

    private JPanel criarPainelRadios(String titulo, JRadioButton... botoes) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBorder(new CompoundBorder(new TitledBorder(titulo), new EmptyBorder(6, 8, 6, 8)));
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0;
        g.anchor = GridBagConstraints.WEST;
        g.weightx = 1.0;
        g.insets = new Insets(3, 2, 3, 2);
        for (int i = 0; i < botoes.length; i++) {
            g.gridy = i;
            p.add(botoes[i], g);
        }
        return p;
    }

    private void configurarEventosEAtalhos() {
        rbTodoPlano.addActionListener(e -> txtGrupo.setEnabled(false));
        rbUmGrupo.addActionListener(e -> {
            txtGrupo.setEnabled(true);
            txtGrupo.requestFocusInWindow();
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
        FiltroTipo tipo = rbAnaliticas.isSelected() ? FiltroTipo.ANALITICAS
                : rbSinteticas.isSelected() ? FiltroTipo.SINTETICAS : FiltroTipo.TODAS;
        CriterioOrdem ordem = rbOrdemReduzido.isSelected() ? CriterioOrdem.CODIGO_REDUZIDO
                : rbOrdemNome.isSelected() ? CriterioOrdem.NOME_CONTA : CriterioOrdem.CLASSIFICACAO;
        String prefixoGrupo = rbUmGrupo.isSelected() ? txtGrupo.getText().trim() : "";

        if (rbUmGrupo.isSelected() && prefixoGrupo.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Informe o prefixo da classificação contábil do grupo desejado (ex.: 1 ou 1.01).",
                    "Grupo de Contas Obrigatório",
                    JOptionPane.WARNING_MESSAGE
            );
            txtGrupo.requestFocusInWindow();
            return;
        }

        int grauMaximo = cmbGrauMaximo.getSelectedIndex(); // 0 = todos
        boolean imprimirDataHoje = chkDataHoje.isSelected();

        try {
            String html = gerarHtml(tipo, ordem, prefixoGrupo, grauMaximo, imprimirDataHoje);
            if (abrirDiretoNavegador) {
                Path arquivo = URelatorioHtml.salvarRelatorioHtml("Relatorio_PlanoDeContas", html);
                URelatorioHtml.abrirNoNavegador(arquivo);
            } else {
                VisualizadorRelatorioGui.exibir(this, "Plano de Contas", "Relatorio_PlanoDeContas", html);
            }
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException | IOException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao gerar relatório do Plano de Contas:\n" + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ==================== Geração de HTML (H2 via SelectApp + PreparedStatement) ====================

    public static String gerarHtml(
            FiltroTipo filtroTipo,
            CriterioOrdem criterioOrdem,
            String prefixoGrupo,
            int grauMaximo,
            boolean imprimirDataHoje) throws SQLException {

        URelatorioHtml.CabecalhoEmpresa emp = URelatorioHtml.carregarCabecalhoEmpresa();

        StringBuilder sql = new StringBuilder("""
                SELECT codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA, GRAU
                FROM planodecontas
                WHERE 1 = 1
                """);
        List<Object> params = new ArrayList<>();

        if (filtroTipo == FiltroTipo.ANALITICAS) {
            sql.append(" AND UPPER(TRIM(TIPODECONTA)) = 'A'");
        } else if (filtroTipo == FiltroTipo.SINTETICAS) {
            sql.append(" AND UPPER(TRIM(TIPODECONTA)) <> 'A'");
        }

        String prefixo = URelatorioHtml.limpar(prefixoGrupo);
        if (!prefixo.isEmpty()) {
            sql.append(" AND (CODIGODECLASSIFICACAO = ? OR CODIGODECLASSIFICACAO LIKE ?)");
            params.add(prefixo);
            params.add(prefixo + ".%");
        }

        if (grauMaximo > 0) {
            sql.append(" AND GRAU <= ?");
            params.add(grauMaximo);
        }

        switch (criterioOrdem) {
            case CODIGO_REDUZIDO -> sql.append(" ORDER BY codigoreduzido");
            case NOME_CONTA -> sql.append(" ORDER BY UPPER(NOMEDACONTA), CODIGODECLASSIFICACAO");
            default -> sql.append(" ORDER BY CODIGODECLASSIFICACAO, codigoreduzido");
        }

        StringBuilder corpo = new StringBuilder(4096);
        corpo.append("<table class=\"dados\">\n<thead>\n<tr>\n");
        corpo.append("<th class=\"ctr\" style=\"width:10%;\">Cód. Red.</th>\n");
        corpo.append("<th style=\"width:24%;\">Classificação Contábil</th>\n");
        corpo.append("<th class=\"ctr\" style=\"width:8%;\">Tipo</th>\n");
        corpo.append("<th class=\"ctr\" style=\"width:8%;\">Grau</th>\n");
        corpo.append("<th style=\"width:50%;\">Nome da Conta</th>\n");
        corpo.append("</tr>\n</thead>\n<tbody>\n");

        int total = 0;
        int totalAnaliticas = 0;
        int totalSinteticas = 0;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2.");
            }
            try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
                for (int i = 0; i < params.size(); i++) {
                    Object p = params.get(i);
                    if (p instanceof Integer iv) {
                        ps.setInt(i + 1, iv);
                    } else {
                        ps.setString(i + 1, p.toString());
                    }
                }
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        total++;
                        int codRed = rs.getInt("codigoreduzido");
                        String tipo = URelatorioHtml.limpar(rs.getString("TIPODECONTA")).toUpperCase(Locale.ROOT);
                        String classif = URelatorioHtml.limpar(rs.getString("CODIGODECLASSIFICACAO"));
                        String nome = URelatorioHtml.limpar(rs.getString("NOMEDACONTA"));
                        int grau = rs.getInt("GRAU");
                        if (grau <= 0 && !classif.isEmpty()) {
                            grau = classif.split("\\.", -1).length;
                        }

                        if ("A".equals(tipo)) {
                            totalAnaliticas++;
                        } else {
                            totalSinteticas++;
                        }

                        String classeTr = "R".equals(tipo) ? "raiz"
                                : !"A".equals(tipo) ? "sintetica"
                                : (total % 2 == 0 ? "par" : "");

                        StringBuilder indent = new StringBuilder();
                        if (criterioOrdem == CriterioOrdem.CLASSIFICACAO && grau > 1) {
                            indent.append("&nbsp;&nbsp;&nbsp;".repeat(Math.min(grau - 1, 6)));
                        }

                        corpo.append("<tr").append(classeTr.isEmpty() ? "" : " class=\"" + classeTr + "\"").append(">\n");
                        corpo.append("<td class=\"ctr\">").append(codRed).append("</td>\n");
                        corpo.append("<td>").append(URelatorioHtml.escaparHtml(classif)).append("</td>\n");
                        corpo.append("<td class=\"ctr\">").append(URelatorioHtml.escaparHtml(tipo)).append("</td>\n");
                        corpo.append("<td class=\"ctr\">").append(grau).append("</td>\n");
                        corpo.append("<td>").append(indent).append(URelatorioHtml.escaparHtml(nome)).append("</td>\n");
                        corpo.append("</tr>\n");
                    }
                }
            }
        }

        if (total == 0) {
            throw new IllegalStateException("Nenhuma conta encontrada no Plano de Contas para os filtros informados.");
        }

        corpo.append("</tbody>\n</table>\n");
        corpo.append("<div class=\"resumo\"><b>Total de contas listadas:</b> ").append(total)
                .append(" &nbsp;|&nbsp; <b>Analíticas:</b> ").append(totalAnaliticas)
                .append(" &nbsp;|&nbsp; <b>Sintéticas/Raiz:</b> ").append(totalSinteticas);
        if (!emp.mascara().isEmpty()) {
            corpo.append(" &nbsp;|&nbsp; <b>Máscara:</b> ").append(URelatorioHtml.escaparHtml(emp.mascara()));
        }
        corpo.append("</div>\n");

        String descTipo = switch (filtroTipo) {
            case ANALITICAS -> "Somente Analíticas";
            case SINTETICAS -> "Somente Sintéticas/Raiz";
            default -> "Analíticas e Sintéticas";
        };
        String subtitulo = descTipo + (prefixo.isEmpty() ? "" : " — Grupo: " + prefixo)
                + (grauMaximo > 0 ? " — Até grau " + grauMaximo : "");

        return URelatorioHtml.montarDocumentoHtml(
                "PLANO DE CONTAS", subtitulo, emp, "", imprimirDataHoje, false, corpo.toString()
        );
    }
}
