package javacalamusteste;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

/**
 * Módulo Folha: Conferências Diversas (Java 17 + H2 + Swing puro, sem .form e sem Firebird).
 *
 * Funcionalidades:
 * - F2 Valor Partida: confere valorpartida contra valordebito/valorcredito em BigDecimal (centavos exatos).
 * - F3 Somar Débitos e Créditos: totaliza toda a tabela lancamentos em BigDecimal.
 * - F5 Não Primeira Fórmula: totaliza e verifica equilíbrio dos Lançamentos Múltiplos em BigDecimal.
 * - F6 Consistência do Plano de Contas: valida hierarquia e graus de planodecontas.
 * - Grava sempre o resultado em relatorios/Conferencia.txt (caminho absoluto explícito) e exibe o caminho completo.
 */
public class ConferenciasDiversasGui extends JDialog {

    private static final BigDecimal ZERO = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    private static final DateTimeFormatter FMT_DATA_HORA = DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm:ss");

    private final JButton jbtnConferirValorPartida = new JButton("Valor Partida  (F2)");
    private final JButton jbtnSomarDebitosECreditos = new JButton("Somar Débitos e Créditos  (F3)");
    private final JButton jbtnNaoPrimeiraFormula = new JButton("Não Primeira Fórmula  (F5)");
    private final JButton jbtnConsistenciaPlanoDeContas = new JButton("Consistência do Plano de Contas  (F6)");
    private final JButton jbtnVoltar = new JButton("Voltar  (F4 / ESC)");

    private final JTextArea jtxaMensagens = new JTextArea();
    private final JLabel lblArquivoSaida = new JLabel();

    // ==================== Construtores Compatíveis ====================

    public ConferenciasDiversasGui(Frame f, String title, String message) {
        this(f, title, message, null);
    }

    public ConferenciasDiversasGui(Frame f, String title, String message, Connection con) {
        super(f, title != null && !title.isBlank() ? title : "Calamus 2 — Conferências Diversas", true);
        inicializarDialogo(true);
    }

    public ConferenciasDiversasGui(JDialog f, String title, String message) {
        this(f, title, message, null);
    }

    public ConferenciasDiversasGui(JDialog f, String title, String message, Connection con) {
        super(f, title != null && !title.isBlank() ? title : "Calamus 2 — Conferências Diversas", true);
        inicializarDialogo(true);
    }

    ConferenciasDiversasGui(Frame f, boolean exibir) {
        super(f, "Calamus 2 — Conferências Diversas", true);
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
        JLabel lblTitulo = new JLabel("Conferências Diversas");
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        JLabel lblSub = new JLabel("Auditoria em BigDecimal (H2) com gravação explícita do relatório em relatorios/Conferencia.txt.");
        lblSub.setFont(new Font("Dialog", Font.PLAIN, 11));
        lblSub.setForeground(new Color(210, 226, 245));
        topo.add(lblTitulo, BorderLayout.NORTH);
        topo.add(lblSub, BorderLayout.SOUTH);
        add(topo, BorderLayout.NORTH);

        // Centro: Botões de Conferência + Área de Mensagens
        JPanel centro = new JPanel(new BorderLayout(8, 10));
        centro.setBorder(new EmptyBorder(8, 14, 4, 14));

        JPanel pnlBotoes = new JPanel(new GridLayout(2, 2, 10, 8));
        pnlBotoes.setBorder(new CompoundBorder(
                new TitledBorder(" Rotinas de Conferência "),
                new EmptyBorder(8, 10, 8, 10)
        ));

        Font fonteBtn = new Font("Dialog", Font.BOLD, 12);
        for (JButton btn : new JButton[]{
                jbtnConferirValorPartida, jbtnSomarDebitosECreditos,
                jbtnNaoPrimeiraFormula, jbtnConsistenciaPlanoDeContas}) {
            btn.setFont(fonteBtn);
            btn.setFocusable(false);
            btn.setMargin(new Insets(8, 10, 8, 10));
            pnlBotoes.add(btn);
        }
        centro.add(pnlBotoes, BorderLayout.NORTH);

        jtxaMensagens.setEditable(false);
        jtxaMensagens.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        jtxaMensagens.setLineWrap(true);
        jtxaMensagens.setWrapStyleWord(true);
        jtxaMensagens.setText("Selecione uma das conferências acima (F2, F3, F5 ou F6).\n"
                + "Arquivo de saída: " + obterCaminhoArquivoConferencia());

        JScrollPane scroll = new JScrollPane(jtxaMensagens);
        scroll.setBorder(BorderFactory.createTitledBorder(" Resultado da Conferência "));
        scroll.setPreferredSize(new Dimension(740, 260));
        centro.add(scroll, BorderLayout.CENTER);

        add(centro, BorderLayout.CENTER);

        // Rodapé
        JPanel rodape = new JPanel(new BorderLayout(8, 0));
        rodape.setBorder(new EmptyBorder(2, 14, 10, 14));

        lblArquivoSaida.setFont(new Font("Dialog", Font.ITALIC, 11));
        lblArquivoSaida.setForeground(Color.DARK_GRAY);
        lblArquivoSaida.setText("Saída: " + obterCaminhoArquivoConferencia());

        JPanel pnlVoltar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        jbtnVoltar.setFocusable(false);
        pnlVoltar.add(jbtnVoltar);

        rodape.add(lblArquivoSaida, BorderLayout.WEST);
        rodape.add(pnlVoltar, BorderLayout.EAST);
        add(rodape, BorderLayout.SOUTH);

        pack();
        int larg = Math.max(getWidth() + 20, 780);
        int alt = Math.max(getHeight() + 16, 480);
        setSize(larg, alt);
        setMinimumSize(new Dimension(700, 420));
        setLocationRelativeTo(getOwner());
    }

    private void configurarEventosEAtalhos() {
        jbtnConferirValorPartida.addActionListener(e -> conferirValorPartida());
        jbtnSomarDebitosECreditos.addActionListener(e -> somarDebitosECreditos());
        jbtnNaoPrimeiraFormula.addActionListener(e -> naoPrimeiraFormula());
        jbtnConsistenciaPlanoDeContas.addActionListener(e -> consistenciaPlanoDeContas());
        jbtnVoltar.addActionListener(e -> voltar());

        registrarAtalho(KeyEvent.VK_F2, "valorPartidaF2", this::conferirValorPartida);
        registrarAtalho(KeyEvent.VK_F3, "somarDebCredF3", this::somarDebitosECreditos);
        registrarAtalho(KeyEvent.VK_F5, "npfF5", this::naoPrimeiraFormula);
        registrarAtalho(KeyEvent.VK_F6, "consistenciaF6", this::consistenciaPlanoDeContas);
        registrarAtalho(KeyEvent.VK_F4, "voltarF4", this::voltar);
        registrarAtalho(KeyEvent.VK_ESCAPE, "voltarEsc", this::voltar);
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

    // ==================== Caminho Absoluto e Gravação de Conferencia.txt ====================

    /**
     * Retorna o caminho absoluto explícito para relatorios/Conferencia.txt (junto à pasta do banco H2/JAR).
     */
    public static Path obterCaminhoArquivoConferencia() {
        return URelatorioHtml.PASTA_RELATORIOS.resolve("Conferencia.txt").toAbsolutePath().normalize();
    }

    /**
     * Grava o relatório em relatorios/Conferencia.txt (UTF-8), criando o diretório se necessário.
     */
    public static Path gravarArquivoConferencia(String conteudo) throws IOException {
        Path destino = obterCaminhoArquivoConferencia();
        if (destino.getParent() != null) {
            Files.createDirectories(destino.getParent());
        }
        Files.writeString(destino, conteudo, StandardCharsets.UTF_8);
        return destino;
    }

    private Path gravarComAlertaIO(String conteudo) {
        try {
            Path salvo = gravarArquivoConferencia(conteudo);
            lblArquivoSaida.setText("Arquivo salvo: " + salvo.toAbsolutePath());
            return salvo;
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao gravar o arquivo Conferencia.txt em:\n"
                    + obterCaminhoArquivoConferencia() + "\n\nDetalhe: " + ex.getMessage(),
                    "Erro de Gravação (I/O)",
                    JOptionPane.ERROR_MESSAGE
            );
            return null;
        }
    }

    // ==================== F2: Conferir Valor Partida ====================

    public void conferirValorPartida() {
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            ULancamentos lancamentos = new ULancamentos();
            String resultado = lancamentos.batimentoValorPartidaContraDebOuCred(null);
            String dataHora = LocalDateTime.now().format(FMT_DATA_HORA);

            StringBuilder rel = new StringBuilder();
            rel.append("====================================================================\n");
            rel.append("CONFERÊNCIA: VALOR PARTIDA x DÉBITO / CRÉDITO (BigDecimal)\n");
            rel.append("Data/Hora: ").append(dataHora).append("\n");
            rel.append("====================================================================\n\n");

            boolean semErros = "OK".equalsIgnoreCase(resultado.trim());
            if (semErros) {
                rel.append("RESULTADO: Sem divergências! Todas as partidas conferem com centavos exatos.\n");
            } else {
                rel.append("RESULTADO: Divergências encontradas:\n\n");
                rel.append(resultado).append("\n");
            }

            Path arquivo = gravarComAlertaIO(rel.toString());
            if (arquivo != null) {
                rel.append("\nArquivo salvo em:\n").append(arquivo.toAbsolutePath());
            }

            jtxaMensagens.setText(rel.toString());
            jtxaMensagens.setCaretPosition(0);

            if (semErros) {
                JOptionPane.showMessageDialog(
                        this,
                        "Conferência de Valor Partida concluída com sucesso: nenhuma divergência encontrada!"
                        + (arquivo != null ? "\n\nRelatório salvo em:\n" + arquivo.toAbsolutePath() : ""),
                        "Valor Partida — OK",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Foram encontradas divergências na conferência de Valor Partida.\n"
                        + (arquivo != null ? "Consulte o resultado na tela ou em:\n" + arquivo.toAbsolutePath() : ""),
                        "Valor Partida — Divergências Encontradas",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        } finally {
            setCursor(Cursor.getDefaultCursor());
        }
    }

    // ==================== F3: Somar Débitos e Créditos ====================

    public void somarDebitosECreditos() {
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            String dataHora = LocalDateTime.now().format(FMT_DATA_HORA);
            BigDecimal somaDeb = ZERO;
            BigDecimal somaCred = ZERO;
            int totalRegs = 0;

            String sql = "SELECT COUNT(*), COALESCE(SUM(valordebito), 0), COALESCE(SUM(valorcredito), 0) FROM lancamentos";
            try (Connection conn = SelectApp.connect()) {
                if (conn == null) {
                    throw new SQLException("Não foi possível conectar ao banco H2.");
                }
                try (PreparedStatement ps = conn.prepareStatement(sql);
                     ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        totalRegs = rs.getInt(1);
                        somaDeb = URelatorioHtml.normalizarValor(rs.getBigDecimal(2));
                        somaCred = URelatorioHtml.normalizarValor(rs.getBigDecimal(3));
                    }
                }
            }

            BigDecimal dif = somaDeb.subtract(somaCred).setScale(2, RoundingMode.HALF_UP);
            StringBuilder rel = new StringBuilder();
            rel.append("====================================================================\n");
            rel.append("CONFERÊNCIA: SOMAR DÉBITOS E CRÉDITOS (lancamentos — BigDecimal)\n");
            rel.append("Data/Hora: ").append(dataHora).append("\n");
            rel.append("====================================================================\n\n");
            rel.append("Registros analisados: ").append(totalRegs).append("\n");
            rel.append("Soma Débitos : R$ ").append(URelatorioHtml.formatarMoeda(somaDeb)).append("\n");
            rel.append("Soma Créditos: R$ ").append(URelatorioHtml.formatarMoeda(somaCred)).append("\n");
            rel.append("Diferença    : R$ ").append(URelatorioHtml.formatarMoeda(dif))
                    .append(dif.compareTo(BigDecimal.ZERO) == 0 ? "  (EQUILIBRADO)\n" : "  (DIFERENÇA DETECTADA)\n");

            Path arquivo = gravarComAlertaIO(rel.toString());
            if (arquivo != null) {
                rel.append("\nArquivo salvo em:\n").append(arquivo.toAbsolutePath());
            }

            jtxaMensagens.setText(rel.toString());
            jtxaMensagens.setCaretPosition(0);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao somar Débitos e Créditos:\n" + ex.getMessage(),
                    "Erro de Banco de Dados",
                    JOptionPane.ERROR_MESSAGE
            );
        } finally {
            setCursor(Cursor.getDefaultCursor());
        }
    }

    // ==================== F5: Não Primeira Fórmula ====================

    public void naoPrimeiraFormula() {
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            String dataHora = LocalDateTime.now().format(FMT_DATA_HORA);
            BigDecimal somaDeb = ZERO;
            BigDecimal somaCred = ZERO;
            int totalRegs = 0;
            List<String> lotesDesbalanceados = new ArrayList<>();

            try (Connection conn = SelectApp.connect()) {
                if (conn == null) {
                    throw new SQLException("Não foi possível conectar ao banco H2.");
                }
                String sqlTot = """
                        SELECT COUNT(*), COALESCE(SUM(valordebito), 0), COALESCE(SUM(valorcredito), 0)
                        FROM lancamentos
                        WHERE naoprimeiraformula > 0
                        """;
                try (PreparedStatement ps = conn.prepareStatement(sqlTot);
                     ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        totalRegs = rs.getInt(1);
                        somaDeb = URelatorioHtml.normalizarValor(rs.getBigDecimal(2));
                        somaCred = URelatorioHtml.normalizarValor(rs.getBigDecimal(3));
                    }
                }

                String sqlLotes = """
                        SELECT naoprimeiraformula, COALESCE(SUM(valordebito), 0), COALESCE(SUM(valorcredito), 0)
                        FROM lancamentos
                        WHERE naoprimeiraformula > 0
                        GROUP BY naoprimeiraformula
                        ORDER BY naoprimeiraformula
                        """;
                try (PreparedStatement ps = conn.prepareStatement(sqlLotes);
                     ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        long cnpf = rs.getLong(1);
                        BigDecimal d = URelatorioHtml.normalizarValor(rs.getBigDecimal(2));
                        BigDecimal c = URelatorioHtml.normalizarValor(rs.getBigDecimal(3));
                        if (d.compareTo(c) != 0) {
                            lotesDesbalanceados.add("CNPF " + cnpf + ": Débito=" + URelatorioHtml.formatarMoeda(d)
                                    + " | Crédito=" + URelatorioHtml.formatarMoeda(c)
                                    + " | Dif=" + URelatorioHtml.formatarMoeda(d.subtract(c)));
                        }
                    }
                }
            }

            BigDecimal dif = somaDeb.subtract(somaCred).setScale(2, RoundingMode.HALF_UP);
            StringBuilder rel = new StringBuilder();
            rel.append("====================================================================\n");
            rel.append("CONFERÊNCIA: NÃO PRIMEIRA FÓRMULA (LANÇAMENTOS MÚLTIPLOS — BigDecimal)\n");
            rel.append("Data/Hora: ").append(dataHora).append("\n");
            rel.append("====================================================================\n\n");
            rel.append("Partidas múltiplas analisadas: ").append(totalRegs).append("\n");
            rel.append("Soma Débitos : R$ ").append(URelatorioHtml.formatarMoeda(somaDeb)).append("\n");
            rel.append("Soma Créditos: R$ ").append(URelatorioHtml.formatarMoeda(somaCred)).append("\n");
            rel.append("Diferença    : R$ ").append(URelatorioHtml.formatarMoeda(dif)).append("\n\n");

            if (lotesDesbalanceados.isEmpty()) {
                rel.append("RESULTADO: Todos os lotes de Lançamentos Múltiplos estão equilibrados (0,00).\n");
            } else {
                rel.append("RESULTADO: Lotes desbalanceados encontrados (").append(lotesDesbalanceados.size()).append("):\n");
                for (String item : lotesDesbalanceados) {
                    rel.append("  • ").append(item).append("\n");
                }
            }

            Path arquivo = gravarComAlertaIO(rel.toString());
            if (arquivo != null) {
                rel.append("\nArquivo salvo em:\n").append(arquivo.toAbsolutePath());
            }

            jtxaMensagens.setText(rel.toString());
            jtxaMensagens.setCaretPosition(0);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao conferir Não Primeira Fórmula:\n" + ex.getMessage(),
                    "Erro de Banco de Dados",
                    JOptionPane.ERROR_MESSAGE
            );
        } finally {
            setCursor(Cursor.getDefaultCursor());
        }
    }

    // ==================== F6: Consistência do Plano de Contas ====================

    public void consistenciaPlanoDeContas() {
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            UPlanoContas planoDeContas = new UPlanoContas();
            UPlanoContas.ResultadoConsistenciaPlano res = planoDeContas.verificarConsistenciaPlanoContasDetalhado();
            String dataHora = LocalDateTime.now().format(FMT_DATA_HORA);

            StringBuilder rel = new StringBuilder();
            rel.append("====================================================================\n");
            rel.append("CONFERÊNCIA: CONSISTÊNCIA DO PLANO DE CONTAS\n");
            rel.append("Data/Hora: ").append(dataHora).append("\n");
            rel.append("====================================================================\n\n");
            rel.append("Contas verificadas: ").append(res.totalContasVerificadas()).append("\n\n");

            if (res.isConsistente()) {
                rel.append("RESULTADO: Plano de Contas consistente! Nenhuma irregularidade encontrada.\n");
            } else {
                rel.append("RESULTADO: ").append(res.inconsistencias().size())
                        .append(" inconsistência(s) encontrada(s):\n\n");
                for (String item : res.inconsistencias()) {
                    rel.append("  • ").append(item).append("\n");
                }
            }

            Path arquivo = gravarComAlertaIO(rel.toString());
            if (arquivo != null) {
                rel.append("\nArquivo salvo em:\n").append(arquivo.toAbsolutePath());
            }

            jtxaMensagens.setText(rel.toString());
            jtxaMensagens.setCaretPosition(0);

            if (res.isConsistente()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Plano de Contas consistente! Nenhuma irregularidade encontrada ("
                        + res.totalContasVerificadas() + " contas verificadas)."
                        + (arquivo != null ? "\n\nRelatório salvo em:\n" + arquivo.toAbsolutePath() : ""),
                        "Consistência do Plano de Contas — OK",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Foram encontradas " + res.inconsistencias().size()
                        + " inconsistência(s) no Plano de Contas.\n\n"
                        + (arquivo != null ? "Relatório completo salvo em:\n" + arquivo.toAbsolutePath() : ""),
                        "Consistência do Plano de Contas — Inconsistências",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao verificar Consistência do Plano de Contas:\n" + ex.getMessage(),
                    "Erro de Banco de Dados",
                    JOptionPane.ERROR_MESSAGE
            );
        } finally {
            setCursor(Cursor.getDefaultCursor());
        }
    }

    public void voltar() {
        dispose();
    }
}
