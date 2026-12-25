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
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.AbstractAction;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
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
 * Módulo Folha: Termos de Abertura e Encerramento do Livro Diário (Etapa 12 — Java 17 + H2 + HTML A4).
 * Interface 100% em Java Swing puro (sem .form), sem opções legadas de matricial/sem acentos/colunas fixas.
 */
public class RelatorioTermoDeAberturaGui extends JDialog {

    private final JTextField txtFolhas = new JTextField(8);
    private final JTextField txtPaginaInicial = new JTextField(8);
    private final JTextField txtDiarioNumero = new JTextField(8);
    private final JTextField txtDataPorExtenso = new JTextField(28);

    private final JTextField txtNomeContabilista = new JTextField(30);
    private final JRadioButton rbContador = new JRadioButton("Contador", true);
    private final JRadioButton rbTecnico = new JRadioButton("Técnico em Contabilidade");
    private final JTextField txtConselhoEstado = new JTextField(4);
    private final JTextField txtRegistroCRC = new JTextField(16);

    private final JButton btnVisualizar = new JButton("Visualizar Termos  (F8)");
    private final JButton btnAbrirNavegador = new JButton("Abrir no Navegador / PDF  (F5)");
    private final JButton btnVoltar = new JButton("Voltar  (F4 / ESC)");

    // ==================== Construtores Compatíveis ====================

    public RelatorioTermoDeAberturaGui(Frame f, String title, String message) {
        this(f, title, message, null);
    }

    public RelatorioTermoDeAberturaGui(Frame f, String title, String message, Connection con) {
        super(f, title != null && !title.isBlank() ? title : "Relatório — Termos de Abertura e Encerramento", true);
        inicializarDialogo(true);
    }

    public RelatorioTermoDeAberturaGui(JDialog f, String title, String message, Connection con) {
        super(f, title != null && !title.isBlank() ? title : "Relatório — Termos de Abertura e Encerramento", true);
        inicializarDialogo(true);
    }

    RelatorioTermoDeAberturaGui(Frame f, boolean exibir) {
        super(f, "Relatório — Termos de Abertura e Encerramento", true);
        inicializarDialogo(exibir);
    }

    private void inicializarDialogo(boolean exibir) {
        montarInterface();
        preencherValoresPadrao();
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
        JLabel lblTitulo = new JLabel("Termos de Abertura e Encerramento do Livro Diário");
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        JLabel lblSub = new JLabel("Gera duas páginas A4 prontas para impressão/PDF (Termo de Abertura + Termo de Encerramento).");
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

        Font fonteNum = new Font(Font.MONOSPACED, Font.PLAIN, 13);
        Font fonteTxt = new Font("Dialog", Font.PLAIN, 12);

        URelatorioHtml.configurarCampoTexto(txtFolhas, 8, fonteNum);
        URelatorioHtml.configurarCampoTexto(txtPaginaInicial, 8, fonteNum);
        URelatorioHtml.configurarCampoTexto(txtDiarioNumero, 8, fonteNum);
        URelatorioHtml.configurarCampoTexto(txtDataPorExtenso, 28, fonteTxt);

        URelatorioHtml.configurarCampoTexto(txtNomeContabilista, 30, fonteTxt);
        URelatorioHtml.configurarCampoTexto(txtConselhoEstado, 4, fonteNum);
        URelatorioHtml.configurarCampoTexto(txtRegistroCRC, 16, fonteNum);

        // Painel Dados do Livro Diário
        JPanel pnlLivro = new JPanel(new GridBagLayout());
        pnlLivro.setBorder(new CompoundBorder(
                new TitledBorder(" Dados do Livro Diário "),
                new EmptyBorder(8, 10, 8, 10)
        ));
        GridBagConstraints gl = new GridBagConstraints();
        gl.anchor = GridBagConstraints.WEST;
        gl.insets = new Insets(4, 4, 4, 8);

        gl.gridx = 0; gl.gridy = 0;
        pnlLivro.add(new JLabel("Total de Folhas *:"), gl);
        gl.gridx = 1;
        pnlLivro.add(txtFolhas, gl);

        gl.gridx = 2;
        pnlLivro.add(new JLabel("Página Inicial *:"), gl);
        gl.gridx = 3;
        pnlLivro.add(txtPaginaInicial, gl);

        gl.gridx = 0; gl.gridy = 1;
        pnlLivro.add(new JLabel("Diário Número *:"), gl);
        gl.gridx = 1;
        pnlLivro.add(txtDiarioNumero, gl);

        gl.gridx = 0; gl.gridy = 2;
        pnlLivro.add(new JLabel("Data por Extenso *:"), gl);
        gl.gridx = 1; gl.gridwidth = 3;
        pnlLivro.add(txtDataPorExtenso, gl);

        gbc.gridx = 0;
        gbc.gridy = 0;
        centro.add(pnlLivro, gbc);

        // Painel Contabilista
        JPanel pnlContab = new JPanel(new GridBagLayout());
        pnlContab.setBorder(new CompoundBorder(
                new TitledBorder(" Contabilista Responsável "),
                new EmptyBorder(8, 10, 8, 10)
        ));
        ButtonGroup bgCat = new ButtonGroup();
        bgCat.add(rbContador);
        bgCat.add(rbTecnico);

        GridBagConstraints gc = new GridBagConstraints();
        gc.anchor = GridBagConstraints.WEST;
        gc.insets = new Insets(4, 4, 4, 8);

        gc.gridx = 0; gc.gridy = 0;
        pnlContab.add(new JLabel("Nome *:"), gc);
        gc.gridx = 1; gc.gridwidth = 3;
        pnlContab.add(txtNomeContabilista, gc);

        gc.gridx = 0; gc.gridy = 1; gc.gridwidth = 1;
        pnlContab.add(new JLabel("Categoria:"), gc);
        gc.gridx = 1; gc.gridwidth = 3;
        JPanel pnlCat = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        pnlCat.add(rbContador);
        pnlCat.add(rbTecnico);
        pnlContab.add(pnlCat, gc);

        gc.gridx = 0; gc.gridy = 2; gc.gridwidth = 1;
        pnlContab.add(new JLabel("CRC — UF *:"), gc);
        gc.gridx = 1;
        pnlContab.add(txtConselhoEstado, gc);
        gc.gridx = 2;
        pnlContab.add(new JLabel("Número Registro *:"), gc);
        gc.gridx = 3;
        pnlContab.add(txtRegistroCRC, gc);

        gbc.gridy = 1;
        centro.add(pnlContab, gbc);
        add(centro, BorderLayout.CENTER);

        // Rodapé
        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 10));
        rodape.setBorder(new EmptyBorder(0, 10, 6, 10));
        btnVisualizar.setFont(new Font("Dialog", Font.BOLD, 12));
        btnAbrirNavegador.setFocusable(false);
        btnVoltar.setFocusable(false);

        rodape.add(btnVisualizar);
        rodape.add(btnAbrirNavegador);
        rodape.add(btnVoltar);
        add(rodape, BorderLayout.SOUTH);

        pack();
        int larg = Math.max(getWidth() + 30, 640);
        int alt = Math.max(getHeight() + 16, 400);
        setSize(larg, alt);
        setMinimumSize(new Dimension(larg, alt));
        setLocationRelativeTo(getOwner());
    }

    private void preencherValoresPadrao() {
        txtFolhas.setText("100");
        txtPaginaInicial.setText("1");
        txtDiarioNumero.setText("1");

        DateTimeFormatter fmtExtenso = DateTimeFormatter.ofPattern(
                "d 'de' MMMM 'de' uuuu", Locale.forLanguageTag("pt-BR"));
        txtDataPorExtenso.setText(LocalDate.now().format(fmtExtenso));

        try {
            URelatorioHtml.CabecalhoEmpresa emp = URelatorioHtml.carregarCabecalhoEmpresa();
            if (!emp.estado().isEmpty()) {
                txtConselhoEstado.setText(emp.estado());
            }
        } catch (SQLException ignored) {
            // mantém UF em branco para preenchimento manual
        }
    }

    private void configurarEventosEAtalhos() {
        btnVisualizar.addActionListener(e -> acaoGerar(false));
        btnAbrirNavegador.addActionListener(e -> acaoGerar(true));
        btnVoltar.addActionListener(e -> dispose());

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
        int folhas = parsePositivo(txtFolhas.getText(), "Total de Folhas");
        if (folhas <= 0) {
            txtFolhas.requestFocusInWindow();
            return;
        }
        int pagInicial = parsePositivo(txtPaginaInicial.getText(), "Página Inicial");
        if (pagInicial <= 0) {
            txtPaginaInicial.requestFocusInWindow();
            return;
        }
        int diarioNum = parsePositivo(txtDiarioNumero.getText(), "Diário Número");
        if (diarioNum <= 0) {
            txtDiarioNumero.requestFocusInWindow();
            return;
        }

        String dataExtenso = txtDataPorExtenso.getText().trim();
        String nomeContab = txtNomeContabilista.getText().trim();
        String ufCrc = txtConselhoEstado.getText().trim().toUpperCase(Locale.ROOT);
        String regCrc = txtRegistroCRC.getText().trim();

        if (dataExtenso.isEmpty() || nomeContab.isEmpty() || ufCrc.isEmpty() || regCrc.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Preencha todos os campos obrigatórios (Data por Extenso, Nome do Contabilista, UF e Registro CRC).",
                    "Campos Obrigatórios",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String categoria = rbContador.isSelected() ? "Contador" : "Técnico em Contabilidade";

        try {
            String html = gerarHtml(folhas, pagInicial, diarioNum, dataExtenso, nomeContab, categoria, ufCrc, regCrc);
            if (abrirDiretoNavegador) {
                Path arquivo = URelatorioHtml.salvarRelatorioHtml("Relatorio_Termos_Diario", html);
                URelatorioHtml.abrirNoNavegador(arquivo);
            } else {
                VisualizadorRelatorioGui.exibir(
                        this, "Termos de Abertura e Encerramento", "Relatorio_Termos_Diario", html);
            }
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException | IOException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao gerar Termos de Abertura e Encerramento:\n" + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private int parsePositivo(String texto, String nomeCampo) {
        String limpo = URelatorioHtml.limpar(texto);
        try {
            int v = Integer.parseInt(limpo);
            if (v > 0) {
                return v;
            }
        } catch (NumberFormatException ignored) {
            // tratado abaixo
        }
        JOptionPane.showMessageDialog(
                this,
                nomeCampo + " deve ser um número inteiro maior que zero.",
                "Valor Inválido",
                JOptionPane.WARNING_MESSAGE
        );
        return -1;
    }

    // ==================== Geração de HTML (2 páginas A4: Abertura + Encerramento) ====================

    public static String gerarHtml(
            int totalFolhas,
            int paginaInicial,
            int diarioNumero,
            String dataPorExtenso,
            String nomeContabilista,
            String categoria,
            String ufCrc,
            String registroCrc) throws SQLException {

        URelatorioHtml.CabecalhoEmpresa emp = URelatorioHtml.carregarCabecalhoEmpresa();
        if (emp.nomeEmpresa().isEmpty()) {
            throw new IllegalStateException(
                    "Os Parâmetros Fixos da empresa não estão preenchidos. Cadastre-os em Parâmetros antes de emitir os Termos.");
        }

        String crcCompleto = categoria + " — CRC-" + ufCrc.toUpperCase(Locale.ROOT) + " " + registroCrc;

        StringBuilder corpo = new StringBuilder(4096);
        corpo.append(montarPaginaTermo(
                "TERMO DE ABERTURA",
                "Contém este livro Diário <b>" + totalFolhas + "</b> folhas numeradas eletronicamente "
                + "e seguidamente de n.º <b>" + paginaInicial + "</b> a <b>" + totalFolhas + "</b>, e servirá "
                + "para os lançamentos das operações próprias do estabelecimento do contribuinte abaixo descrito:",
                emp, diarioNumero, paginaInicial, dataPorExtenso, nomeContabilista, crcCompleto, false));

        corpo.append(montarPaginaTermo(
                "TERMO DE ENCERRAMENTO",
                "Contém este livro Diário <b>" + totalFolhas + "</b> folhas numeradas eletronicamente "
                + "e seguidamente de n.º <b>" + paginaInicial + "</b> a <b>" + totalFolhas + "</b>, e serviu "
                + "para os lançamentos das operações próprias do estabelecimento do contribuinte abaixo descrito:",
                emp, diarioNumero, totalFolhas, dataPorExtenso, nomeContabilista, crcCompleto, true));

        return URelatorioHtml.montarDocumentoHtml(
                "", "", null, "", false, false, corpo.toString()
        );
    }

    private static String montarPaginaTermo(
            String tituloTermo,
            String textoLegalHtml,
            URelatorioHtml.CabecalhoEmpresa emp,
            int diarioNumero,
            int numeroPagina,
            String dataPorExtenso,
            String nomeContabilista,
            String crcCompleto,
            boolean quebraPaginaAntes) {

        StringBuilder sb = new StringBuilder(1600);
        sb.append("<div class=\"termo-pagina").append(quebraPaginaAntes ? " page-break" : "").append("\">\n");

        sb.append("<table class=\"termo-topo\"><tr>\n");
        sb.append("<td style=\"width:55%;\">").append(URelatorioHtml.escaparHtml(emp.nomeEmpresa())).append("</td>\n");
        sb.append("<td style=\"width:25%; text-align:center;\">DIÁRIO N.º ").append(diarioNumero).append("</td>\n");
        sb.append("<td style=\"width:20%; text-align:right;\">PÁG. ").append(numeroPagina).append("</td>\n");
        sb.append("</tr></table>\n");

        sb.append("<div class=\"termo-titulo\">").append(tituloTermo).append("</div>\n");
        sb.append("<p class=\"termo-texto\">").append(textoLegalHtml).append("</p>\n");

        sb.append("<table class=\"termo-dados\">\n");
        adicionarLinhaDados(sb, "Nome da Empresa", emp.nomeEmpresa());
        adicionarLinhaDados(sb, "Endereço", emp.endereco());
        adicionarLinhaDados(sb, "CEP", emp.cep());
        adicionarLinhaDados(sb, "Cidade / Estado", emp.cidade() + (emp.estado().isEmpty() ? "" : " / " + emp.estado()));
        if (!emp.juntaComercial().isEmpty()) {
            adicionarLinhaDados(sb, "Registro na Junta / Órgão", emp.juntaComercial());
        }
        if (!emp.inscricaoEstadual().isEmpty()) {
            adicionarLinhaDados(sb, "Inscrição Estadual", emp.inscricaoEstadual());
        }
        if (!emp.inscricaoMunicipal().isEmpty()) {
            adicionarLinhaDados(sb, "Inscrição Municipal", emp.inscricaoMunicipal());
        }
        adicionarLinhaDados(sb, "CNPJ / CGC", emp.cgc());
        if (!emp.periodoInicio().isEmpty() && !emp.periodoFim().isEmpty()) {
            adicionarLinhaDados(sb, "Período Contábil",
                    URelatorioHtml.formatarDataBR(emp.periodoInicio()) + " a " + URelatorioHtml.formatarDataBR(emp.periodoFim()));
        }
        sb.append("</table>\n");

        sb.append("<div class=\"termo-local\">")
                .append(URelatorioHtml.escaparHtml(emp.cidade()))
                .append(", ")
                .append(URelatorioHtml.escaparHtml(dataPorExtenso))
                .append(".</div>\n");

        sb.append("<table class=\"assinaturas\"><tr>\n");
        sb.append("<td><div class=\"linha-assinatura\"><b>Titular da Empresa</b><br>ou seu Representante Legal</div></td>\n");
        sb.append("<td><div class=\"linha-assinatura\"><b>").append(URelatorioHtml.escaparHtml(nomeContabilista))
                .append("</b><br>").append(URelatorioHtml.escaparHtml(crcCompleto)).append("</div></td>\n");
        sb.append("</tr></table>\n");

        sb.append("</div>\n");
        return sb.toString();
    }

    private static void adicionarLinhaDados(StringBuilder sb, String rotulo, String valor) {
        sb.append("<tr><td class=\"rotulo\">").append(URelatorioHtml.escaparHtml(rotulo))
                .append("</td><td>").append(URelatorioHtml.escaparHtml(valor)).append("</td></tr>\n");
    }
}
