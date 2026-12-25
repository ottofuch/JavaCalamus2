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
 * Módulo Folha: Relatório de Históricos (Etapa 12 — Java 17 + H2 + HTML A4).
 * Interface 100% em Java Swing puro (sem .form), sem opções legadas de matricial/colunas fixas.
 */
public class RelatorioHistoricosGui extends JDialog {

    private final JRadioButton rbPorCodigo = new JRadioButton("Pelo Código do Histórico", true);
    private final JRadioButton rbAlfabetica = new JRadioButton("Em Ordem Alfabética");

    private final JTextField txtCodigoInicial = new JTextField(8);
    private final JTextField txtCodigoFinal = new JTextField(8);
    private final JTextField txtFiltroTexto = new JTextField(24);
    private final JCheckBox chkDataHoje = new JCheckBox("Exibir data de emissão no cabeçalho", true);

    private final JButton btnVisualizar = new JButton("Visualizar Relatório  (F8)");
    private final JButton btnAbrirNavegador = new JButton("Abrir no Navegador / PDF  (F5)");
    private final JButton btnConsultarHistoricos = new JButton("Consultar Históricos  (F2)");
    private final JButton btnVoltar = new JButton("Voltar  (F4 / ESC)");

    // ==================== Construtores Compatíveis ====================

    public RelatorioHistoricosGui(Frame f, String title, String message) {
        this(f, title, message, null);
    }

    public RelatorioHistoricosGui(Frame f, String title, String message, Connection con) {
        super(f, title != null && !title.isBlank() ? title : "Relatório — Históricos", true);
        inicializarDialogo(true);
    }

    public RelatorioHistoricosGui(JDialog f, String title, String message, Connection con) {
        super(f, title != null && !title.isBlank() ? title : "Relatório — Históricos", true);
        inicializarDialogo(true);
    }

    RelatorioHistoricosGui(Frame f, boolean exibir) {
        super(f, "Relatório — Históricos", true);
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
        JLabel lblTitulo = new JLabel("Relatório — Históricos Padronizados");
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        JLabel lblSub = new JLabel("Saída em HTML UTF-8 otimizada para papel A4 (impressoras jato de tinta / laser / PDF).");
        lblSub.setFont(new Font("Dialog", Font.PLAIN, 11));
        lblSub.setForeground(new Color(210, 226, 245));
        topo.add(lblTitulo, BorderLayout.NORTH);
        topo.add(lblSub, BorderLayout.SOUTH);
        add(topo, BorderLayout.NORTH);

        // Conteúdo
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setBorder(new EmptyBorder(8, 14, 4, 14));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;

        // Painel Critério de Ordenação
        ButtonGroup bgOrdem = new ButtonGroup();
        bgOrdem.add(rbPorCodigo);
        bgOrdem.add(rbAlfabetica);
        JPanel pnlOrdem = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 6));
        pnlOrdem.setBorder(new TitledBorder(" Critério de Ordenação "));
        pnlOrdem.add(rbPorCodigo);
        pnlOrdem.add(rbAlfabetica);

        gbc.gridx = 0;
        gbc.gridy = 0;
        centro.add(pnlOrdem, gbc);

        // Painel Filtros Opcionais
        JPanel pnlFiltros = new JPanel(new GridBagLayout());
        pnlFiltros.setBorder(new CompoundBorder(
                new TitledBorder(" Filtros Opcionais (deixe em branco para listar todos) "),
                new EmptyBorder(8, 10, 8, 10)
        ));

        Font fonteCampo = new Font(Font.MONOSPACED, Font.PLAIN, 13);
        URelatorioHtml.configurarCampoTexto(txtCodigoInicial, 8, fonteCampo);
        URelatorioHtml.configurarCampoTexto(txtCodigoFinal, 8, fonteCampo);
        URelatorioHtml.configurarCampoTexto(txtFiltroTexto, 24, new Font("Dialog", Font.PLAIN, 12));

        GridBagConstraints gf = new GridBagConstraints();
        gf.anchor = GridBagConstraints.WEST;
        gf.insets = new Insets(4, 4, 4, 8);

        gf.gridx = 0;
        gf.gridy = 0;
        pnlFiltros.add(new JLabel("Código Inicial:"), gf);
        gf.gridx = 1;
        pnlFiltros.add(txtCodigoInicial, gf);
        gf.gridx = 2;
        pnlFiltros.add(new JLabel("Código Final:"), gf);
        gf.gridx = 3;
        pnlFiltros.add(txtCodigoFinal, gf);

        gf.gridx = 0;
        gf.gridy = 1;
        pnlFiltros.add(new JLabel("Contendo o texto:"), gf);
        gf.gridx = 1;
        gf.gridwidth = 3;
        pnlFiltros.add(txtFiltroTexto, gf);

        gf.gridx = 0;
        gf.gridy = 2;
        gf.gridwidth = 4;
        pnlFiltros.add(chkDataHoje, gf);

        gbc.gridy = 1;
        centro.add(pnlFiltros, gbc);
        add(centro, BorderLayout.CENTER);

        // Rodapé
        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 10));
        rodape.setBorder(new EmptyBorder(0, 10, 6, 10));
        btnVisualizar.setFont(new Font("Dialog", Font.BOLD, 12));
        btnAbrirNavegador.setFocusable(false);
        btnConsultarHistoricos.setFocusable(false);
        btnVoltar.setFocusable(false);

        rodape.add(btnConsultarHistoricos);
        rodape.add(btnVisualizar);
        rodape.add(btnAbrirNavegador);
        rodape.add(btnVoltar);
        add(rodape, BorderLayout.SOUTH);

        pack();
        int larg = Math.max(getWidth() + 30, 650);
        int alt = Math.max(getHeight() + 16, 350);
        setSize(larg, alt);
        setMinimumSize(new Dimension(larg, alt));
        setLocationRelativeTo(getOwner());
    }

    private void configurarEventosEAtalhos() {
        btnVisualizar.addActionListener(e -> acaoGerar(false));
        btnAbrirNavegador.addActionListener(e -> acaoGerar(true));
        btnConsultarHistoricos.addActionListener(e ->
                new MostrarHistoricosGui(this, "Consulta — Históricos", "Consulta"));
        btnVoltar.addActionListener(e -> dispose());

        registrarAtalho(KeyEvent.VK_F2, "histF2", () -> btnConsultarHistoricos.doClick());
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
        Integer codIni = parseInteiroOpcional(txtCodigoInicial.getText(), "Código Inicial");
        if (codIni != null && codIni < 0) {
            return;
        }
        Integer codFim = parseInteiroOpcional(txtCodigoFinal.getText(), "Código Final");
        if (codFim != null && codFim < 0) {
            return;
        }
        if (codIni != null && codFim != null && codIni > codFim) {
            JOptionPane.showMessageDialog(
                    this,
                    "O Código Inicial não pode ser maior que o Código Final.",
                    "Faixa Inválida",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            String html = gerarHtml(
                    rbAlfabetica.isSelected(),
                    codIni,
                    codFim,
                    txtFiltroTexto.getText().trim(),
                    chkDataHoje.isSelected()
            );
            if (abrirDiretoNavegador) {
                Path arquivo = URelatorioHtml.salvarRelatorioHtml("Relatorio_Historicos", html);
                URelatorioHtml.abrirNoNavegador(arquivo);
            } else {
                VisualizadorRelatorioGui.exibir(this, "Históricos", "Relatorio_Historicos", html);
            }
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException | IOException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao gerar relatório de Históricos:\n" + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private Integer parseInteiroOpcional(String texto, String nomeCampo) {
        String limpo = URelatorioHtml.limpar(texto);
        if (limpo.isEmpty()) {
            return null;
        }
        try {
            int val = Integer.parseInt(limpo);
            if (val <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        nomeCampo + " deve ser um número inteiro maior que zero.",
                        "Valor Inválido",
                        JOptionPane.WARNING_MESSAGE
                );
                return -1;
            }
            return val;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    nomeCampo + " inválido ('" + limpo + "'). Informe apenas números inteiros.",
                    "Valor Inválido",
                    JOptionPane.WARNING_MESSAGE
            );
            return -1;
        }
    }

    // ==================== Geração de HTML (H2 via SelectApp + PreparedStatement) ====================

    public static String gerarHtml(
            boolean ordemAlfabetica,
            Integer codigoInicial,
            Integer codigoFinal,
            String textoContido,
            boolean imprimirDataHoje) throws SQLException {

        URelatorioHtml.CabecalhoEmpresa emp = URelatorioHtml.carregarCabecalhoEmpresa();

        StringBuilder sql = new StringBuilder("""
                SELECT codigohistorico, textohistorico
                FROM historicos
                WHERE 1 = 1
                """);
        List<Object> params = new ArrayList<>();

        if (codigoInicial != null) {
            sql.append(" AND codigohistorico >= ?");
            params.add(codigoInicial);
        }
        if (codigoFinal != null) {
            sql.append(" AND codigohistorico <= ?");
            params.add(codigoFinal);
        }
        String filtro = URelatorioHtml.limpar(textoContido);
        if (!filtro.isEmpty()) {
            sql.append(" AND UPPER(textohistorico) LIKE UPPER(?)");
            params.add("%" + filtro + "%");
        }

        sql.append(ordemAlfabetica
                ? " ORDER BY UPPER(textohistorico), codigohistorico"
                : " ORDER BY codigohistorico");

        StringBuilder corpo = new StringBuilder(2048);
        corpo.append("<table class=\"dados\">\n<thead>\n<tr>\n");
        corpo.append("<th class=\"ctr\" style=\"width:15%;\">Código</th>\n");
        corpo.append("<th style=\"width:85%;\">Descrição do Histórico</th>\n");
        corpo.append("</tr>\n</thead>\n<tbody>\n");

        int total = 0;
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
                        int cod = rs.getInt("codigohistorico");
                        String texto = URelatorioHtml.limpar(rs.getString("textohistorico"));
                        corpo.append("<tr").append(total % 2 == 0 ? " class=\"par\"" : "").append(">\n");
                        corpo.append("<td class=\"ctr\">").append(cod).append("</td>\n");
                        corpo.append("<td>").append(URelatorioHtml.escaparHtml(texto)).append("</td>\n");
                        corpo.append("</tr>\n");
                    }
                }
            }
        }

        if (total == 0) {
            throw new IllegalStateException("Nenhum histórico encontrado para os filtros informados.");
        }

        corpo.append("</tbody>\n</table>\n");
        corpo.append("<div class=\"resumo\"><b>Total de históricos listados:</b> ").append(total).append("</div>\n");

        String subtitulo = ordemAlfabetica ? "Ordem Alfabética" : "Ordem de Código";
        return URelatorioHtml.montarDocumentoHtml(
                "RELAÇÃO DE HISTÓRICOS", subtitulo, emp, "", imprimirDataHoje, false, corpo.toString()
        );
    }
}
