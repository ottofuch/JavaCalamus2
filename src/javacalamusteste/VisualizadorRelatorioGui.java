package javacalamusteste;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dialog;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JEditorPane;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 * Pré-visualizador interno de relatórios HTML do Calamus 2 (Etapa 12).
 * Exibe o relatório em um JEditorPane somente leitura dentro de JScrollPane,
 * com atalho F5 para gravar em ./relatorios/ e abrir no navegador padrão (impressão A4 / PDF)
 * e F4 / ESC para voltar/fechar.
 */
public class VisualizadorRelatorioGui extends JDialog {

    private final String tituloRelatorio;
    private final String nomeBaseArquivo;
    private final String conteudoHtml;

    private final JEditorPane editorPane = new JEditorPane();
    private final JButton btnAbrirNavegador = new JButton("Abrir no Navegador / Imprimir (PDF)  (F5)");
    private final JButton btnSalvarComo = new JButton("Salvar HTML Como...");
    private final JButton btnVoltar = new JButton("Voltar  (F4 / ESC)");
    private final JLabel lblStatus = new JLabel(" ");

    public VisualizadorRelatorioGui(
            Window owner,
            String tituloRelatorio,
            String nomeBaseArquivo,
            String conteudoHtml) {
        super(owner, "Visualizar Relatório — " + tituloRelatorio, Dialog.ModalityType.APPLICATION_MODAL);
        this.tituloRelatorio = tituloRelatorio;
        this.nomeBaseArquivo = nomeBaseArquivo;
        this.conteudoHtml = conteudoHtml;
        inicializarInterface();
        configurarAtalhos();
        carregarHtml();
    }

    private void inicializarInterface() {
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setSize(980, 680);
        setMinimumSize(new Dimension(780, 520));
        setLocationRelativeTo(getOwner());
        setLayout(new BorderLayout(0, 0));

        // ==================== Barra Superior ====================
        JPanel barraTopo = new JPanel(new BorderLayout(10, 0));
        barraTopo.setBackground(new Color(28, 56, 92));
        barraTopo.setBorder(new EmptyBorder(10, 14, 10, 14));

        JLabel lblTitulo = new JLabel("Pré-visualização: " + tituloRelatorio);
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 15));
        lblTitulo.setForeground(Color.WHITE);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        painelBotoes.setOpaque(false);

        btnAbrirNavegador.setFont(new Font("Dialog", Font.BOLD, 12));
        btnAbrirNavegador.setFocusable(false);
        btnAbrirNavegador.addActionListener(e -> acaoAbrirNoNavegador());

        btnSalvarComo.setFont(new Font("Dialog", Font.PLAIN, 12));
        btnSalvarComo.setFocusable(false);
        btnSalvarComo.addActionListener(e -> acaoSalvarComo());

        btnVoltar.setFont(new Font("Dialog", Font.PLAIN, 12));
        btnVoltar.setFocusable(false);
        btnVoltar.addActionListener(e -> dispose());

        painelBotoes.add(btnAbrirNavegador);
        painelBotoes.add(btnSalvarComo);
        painelBotoes.add(btnVoltar);

        barraTopo.add(lblTitulo, BorderLayout.WEST);
        barraTopo.add(painelBotoes, BorderLayout.EAST);
        add(barraTopo, BorderLayout.NORTH);

        // ==================== Área de Pré-visualização HTML ====================
        editorPane.setContentType("text/html; charset=UTF-8");
        editorPane.setEditable(false);
        editorPane.setBackground(Color.WHITE);
        editorPane.putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, Boolean.FALSE);

        JScrollPane scrollPane = new JScrollPane(
                editorPane,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);

        // ==================== Rodapé ====================
        JPanel rodape = new JPanel(new BorderLayout());
        rodape.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY),
                new EmptyBorder(6, 14, 6, 14)
        ));
        lblStatus.setFont(new Font("Dialog", Font.PLAIN, 11));
        lblStatus.setForeground(Color.DARK_GRAY);
        lblStatus.setText("Pronto — Pressione F5 para abrir no navegador e imprimir em A4 / salvar em PDF, ou F4 / ESC para voltar.");
        rodape.add(lblStatus, BorderLayout.WEST);
        add(rodape, BorderLayout.SOUTH);
    }

    private void carregarHtml() {
        editorPane.setText(conteudoHtml);
        SwingUtilities.invokeLater(() -> editorPane.setCaretPosition(0));
    }

    private void configurarAtalhos() {
        registrarAtalho(KeyEvent.VK_F4, "voltarF4", this::dispose);
        registrarAtalho(KeyEvent.VK_ESCAPE, "voltarEsc", this::dispose);
        registrarAtalho(KeyEvent.VK_F5, "abrirNavegadorF5", this::acaoAbrirNoNavegador);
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

    private void acaoAbrirNoNavegador() {
        try {
            Path arquivo = URelatorioHtml.salvarRelatorioHtml(nomeBaseArquivo, conteudoHtml);
            URelatorioHtml.abrirNoNavegador(arquivo);
            lblStatus.setText("Relatório aberto no navegador: " + arquivo.toAbsolutePath());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível abrir o relatório no navegador:\n" + ex.getMessage(),
                    "Abrir no Navegador / Imprimir",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void acaoSalvarComo() {
        JFileChooser chooser = new JFileChooser(URelatorioHtml.PASTA_RELATORIOS.toFile());
        chooser.setDialogTitle("Salvar Relatório HTML");
        chooser.setFileFilter(new FileNameExtensionFilter("Arquivos HTML (*.html)", "html", "htm"));
        String nomeSugestao = nomeBaseArquivo.endsWith(".html") ? nomeBaseArquivo : nomeBaseArquivo + ".html";
        chooser.setSelectedFile(new java.io.File(nomeSugestao));

        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            Path destino = chooser.getSelectedFile().toPath();
            if (!destino.toString().toLowerCase().endsWith(".html")) {
                destino = Path.of(destino + ".html");
            }
            try {
                if (destino.getParent() != null) {
                    Files.createDirectories(destino.getParent());
                }
                Files.writeString(destino, conteudoHtml, StandardCharsets.UTF_8);
                lblStatus.setText("Arquivo HTML salvo em: " + destino.toAbsolutePath());
                JOptionPane.showMessageDialog(
                        this,
                        "Relatório salvo com sucesso em:\n" + destino.toAbsolutePath(),
                        "Salvar HTML",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Erro ao salvar arquivo HTML:\n" + ex.getMessage(),
                        "Erro de Gravação",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    /**
     * Utilitário prático para exibir a pré-visualização modal de um relatório HTML.
     */
    public static void exibir(Window owner, String titulo, String nomeBaseArquivo, String html) {
        VisualizadorRelatorioGui dlg = new VisualizadorRelatorioGui(owner, titulo, nomeBaseArquivo, html);
        dlg.setVisible(true);
    }
}
