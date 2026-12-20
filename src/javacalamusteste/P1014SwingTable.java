package javacalamusteste;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.AbstractAction;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.table.AbstractTableModel;

/**
 * Módulo Consultar Geral (P1014SwingTable) — Swing 100% em código Java puro.
 * Conecta ao banco H2 via SelectApp em modo estritamente somente leitura.
 */
public class P1014SwingTable extends javax.swing.JFrame {

    private static final Set<String> PALAVRAS_PROIBIDAS = Set.of(
            "INSERT", "UPDATE", "DELETE", "DROP", "ALTER", "TRUNCATE",
            "CREATE", "MERGE", "GRANT", "REVOKE", "CALL", "SCRIPT",
            "RUNSCRIPT", "EXECUTE"
    );

    private static final Pattern PADRAO_IDENTIFICADOR = Pattern.compile("\\b([A-Z_][A-Z0-9_]*)\\b");
    private static final Pattern PADRAO_INICIO_SELECT = Pattern.compile("^SELECT\\b");
    private static final Pattern PADRAO_INICIO_WITH   = Pattern.compile("^WITH\\b");
    private static final Pattern PADRAO_CONTEM_SELECT = Pattern.compile("\\bSELECT\\b");

    private final JPanel jPanel2 = new JPanel();
    private final JLabel jLabel1 = new JLabel("Tabelas");
    private final JComboBox<String> jComboBoxTabelas = new JComboBox<>();
    private final JButton jButtonSelecionar = new JButton("Selecionar (F5)");
    private final JButton jButtonSair = new JButton("Voltar (F4)");
    private final JTextField hostField = new JTextField(SelectApp.DB_URL);
    private final JTextArea queryField = new JTextArea(4, 60);

    private final QueryTableModel qtm = new QueryTableModel();
    private final JTable jTable1 = new JTable(qtm);

    private boolean carregandoCombo = false;

    public P1014SwingTable() {
        super("Consultar Geral");
        inicializarInterface();
        carregarTabelasH2();
    }

    public P1014SwingTable(Frame owner) {
        this();
    }

    private void inicializarInterface() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new BorderLayout());

        // ==================== Painel Superior (jPanel2) ====================
        jPanel2.setBackground(new Color(51, 255, 51));
        jPanel2.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.anchor = GridBagConstraints.WEST;

        // Linha 0: jLabel1 ("Tabelas"), jComboBoxTabelas, jButtonSelecionar, jButtonSair
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        jPanel2.add(jLabel1, gbc);

        jComboBoxTabelas.setPreferredSize(new Dimension(260, 26));
        jComboBoxTabelas.addActionListener(e -> aoSelecionarTabela());
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        jPanel2.add(jComboBoxTabelas, gbc);

        jButtonSelecionar.addActionListener(e -> executarConsulta());
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        jPanel2.add(jButtonSelecionar, gbc);

        jButtonSair.addActionListener(e -> dispose());
        gbc.gridx = 3;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        jPanel2.add(jButtonSair, gbc);

        // Linha 1: hostField (somente leitura exibindo URL H2)
        hostField.setEditable(false);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 4;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        jPanel2.add(hostField, gbc);

        // Linha 2: queryField (JTextArea 4 linhas, fonte monoespaçada, editável, em JScrollPane)
        queryField.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        queryField.setEditable(true);
        queryField.setLineWrap(true);
        queryField.setWrapStyleWord(true);
        JScrollPane queryScroll = new JScrollPane(
                queryField,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        queryScroll.setPreferredSize(new Dimension(800, 90));

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 4;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        jPanel2.add(queryScroll, gbc);

        getContentPane().add(jPanel2, BorderLayout.NORTH);

        // ==================== Painel Inferior (jTable1) ====================
        jTable1.setBackground(new Color(102, 255, 255));
        jTable1.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        jTable1.setFillsViewportHeight(true);

        JScrollPane tableScroll = new JScrollPane(
                jTable1,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        getContentPane().add(tableScroll, BorderLayout.CENTER);

        // ==================== Atalhos de Teclado (F4 / F5) ====================
        configurarAtalhos();

        setSize(1024, 700);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
        SwingUtilities.invokeLater(() -> setExtendedState(JFrame.MAXIMIZED_BOTH));
    }

    private void configurarAtalhos() {
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_F4, 0), "voltarF4");
        getRootPane().getActionMap().put("voltarF4", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jButtonSair.doClick();
            }
        });

        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_F5, 0), "selecionarF5");
        getRootPane().getActionMap().put("selecionarF5", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jButtonSelecionar.doClick();
            }
        });
    }

    private void carregarTabelasH2() {
        List<String> tabelas = new ArrayList<>();

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Não foi possível conectar ao banco H2 (" + SelectApp.DB_URL + ").",
                        "Erro de Conexão",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }
            conn.setReadOnly(true);

            DatabaseMetaData meta = conn.getMetaData();
            try (ResultSet rs = meta.getTables(null, "PUBLIC", "%", new String[]{"TABLE"})) {
                while (rs.next()) {
                    String nome = rs.getString("TABLE_NAME");
                    if (nome != null && !nome.isBlank()) {
                        tabelas.add(nome.trim());
                    }
                }
            }

            if (tabelas.isEmpty()) {
                String sqlMeta = """
                        SELECT TABLE_NAME
                        FROM INFORMATION_SCHEMA.TABLES
                        WHERE TABLE_SCHEMA = 'PUBLIC'
                          AND TABLE_TYPE IN ('BASE TABLE', 'TABLE')
                        ORDER BY TABLE_NAME
                        """;
                try (PreparedStatement ps = conn.prepareStatement(sqlMeta);
                     ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        String nome = rs.getString(1);
                        if (nome != null && !nome.isBlank()) {
                            tabelas.add(nome.trim());
                        }
                    }
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao listar tabelas do H2:\n" + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        Collections.sort(tabelas, String.CASE_INSENSITIVE_ORDER);

        carregandoCombo = true;
        try {
            DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
            for (String tabela : tabelas) {
                model.addElement(tabela);
            }
            jComboBoxTabelas.setModel(model);
            if (!tabelas.isEmpty()) {
                jComboBoxTabelas.setSelectedIndex(0);
            }
        } finally {
            carregandoCombo = false;
        }

        if (!tabelas.isEmpty()) {
            aoSelecionarTabela();
        }
    }

    private void aoSelecionarTabela() {
        if (carregandoCombo) {
            return;
        }
        Object item = jComboBoxTabelas.getSelectedItem();
        if (item == null) {
            return;
        }
        queryField.setText("SELECT * FROM " + item);
        executarConsulta();
    }

    private void executarConsulta() {
        String sql = queryField.getText();
        String erroValidacao = validarSqlSomenteLeitura(sql);
        if (erroValidacao != null) {
            JOptionPane.showMessageDialog(
                    this,
                    erroValidacao,
                    "Consulta não permitida",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            qtm.setQuery(sql.trim());
        } catch (SecurityException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Consulta não permitida",
                    JOptionPane.WARNING_MESSAGE
            );
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao executar consulta SQL:\n" + ex.getMessage(),
                    "Erro SQL",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private static String validarSqlSomenteLeitura(String sqlOriginal) {
        if (sqlOriginal == null || sqlOriginal.isBlank()) {
            return "Informe uma consulta SELECT para executar.";
        }

        String sql = sqlOriginal.trim();

        if (sql.contains(";")) {
            return "O caractere ';' não é permitido (múltiplos comandos bloqueados).";
        }

        if (sql.contains("--") || sql.contains("/*") || sql.contains("*/")) {
            return "Comentários SQL ('--', '/*', '*/') não são permitidos.";
        }

        String sqlSemLiterais = removerLiteraisTexto(sql);
        if (sqlSemLiterais == null) {
            return "Consulta SQL inválida: aspas simples sem fechamento.";
        }

        String sqlUpper = sqlSemLiterais.trim().toUpperCase(Locale.ROOT);
        boolean iniciaComSelect = PADRAO_INICIO_SELECT.matcher(sqlUpper).find();
        boolean iniciaComWith = PADRAO_INICIO_WITH.matcher(sqlUpper).find();
        if (!iniciaComSelect && !(iniciaComWith && PADRAO_CONTEM_SELECT.matcher(sqlUpper).find())) {
            return "Apenas comandos SELECT (ou WITH ... SELECT) são permitidos.";
        }

        Matcher matcher = PADRAO_IDENTIFICADOR.matcher(sqlUpper);
        while (matcher.find()) {
            String token = matcher.group(1);
            if (PALAVRAS_PROIBIDAS.contains(token)) {
                return "Comando não permitido em modo somente leitura: " + token + ".";
            }
        }

        return null;
    }

    private static String removerLiteraisTexto(String sql) {
        StringBuilder sb = new StringBuilder(sql.length());
        boolean emAspas = false;
        int len = sql.length();

        for (int i = 0; i < len; i++) {
            char c = sql.charAt(i);
            if (emAspas) {
                if (c == '\'') {
                    if (i + 1 < len && sql.charAt(i + 1) == '\'') {
                        i++;
                    } else {
                        emAspas = false;
                        sb.append(' ');
                    }
                }
            } else {
                if (c == '\'') {
                    emAspas = true;
                    sb.append(' ');
                } else {
                    sb.append(c);
                }
            }
        }
        return emAspas ? null : sb.toString();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(P1014SwingTable::new);
    }

    // ==================== QueryTableModel (Somente Leitura) ====================

    static class QueryTableModel extends AbstractTableModel {

        private final List<String[]> cache = new ArrayList<>();
        private String[] headers = new String[0];
        private int colCount = 0;

        @Override
        public String getColumnName(int column) {
            return (column >= 0 && column < headers.length) ? headers[column] : "";
        }

        @Override
        public int getColumnCount() {
            return colCount;
        }

        @Override
        public int getRowCount() {
            return cache.size();
        }

        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            return cache.get(rowIndex)[columnIndex];
        }

        @Override
        public boolean isCellEditable(int rowIndex, int columnIndex) {
            return false;
        }

        public void setQuery(String sql) throws SQLException {
            String erroValidacao = validarSqlSomenteLeitura(sql);
            if (erroValidacao != null) {
                throw new SecurityException(erroValidacao);
            }

            List<String[]> novosRegistros = new ArrayList<>();
            String[] novosCabecalhos;
            int novaQtdColunas;

            try (Connection conn = SelectApp.connect()) {
                if (conn == null) {
                    throw new SQLException("Não foi possível conectar ao banco H2 (" + SelectApp.DB_URL + ").");
                }
                conn.setReadOnly(true);

                try (Statement stmt = conn.createStatement(
                        ResultSet.TYPE_FORWARD_ONLY,
                        ResultSet.CONCUR_READ_ONLY);
                     ResultSet rs = stmt.executeQuery(sql)) {

                    ResultSetMetaData meta = rs.getMetaData();
                    novaQtdColunas = meta.getColumnCount();
                    novosCabecalhos = new String[novaQtdColunas];

                    for (int i = 1; i <= novaQtdColunas; i++) {
                        String label = meta.getColumnLabel(i);
                        novosCabecalhos[i - 1] = (label != null && !label.isBlank())
                                ? label
                                : meta.getColumnName(i);
                    }

                    while (rs.next()) {
                        String[] linha = new String[novaQtdColunas];
                        for (int i = 0; i < novaQtdColunas; i++) {
                            String valor = rs.getString(i + 1);
                            linha[i] = (valor != null) ? valor : "";
                        }
                        novosRegistros.add(linha);
                    }
                }
            }

            cache.clear();
            cache.addAll(novosRegistros);
            headers = novosCabecalhos;
            colCount = novaQtdColunas;
            fireTableStructureChanged();
        }
    }
}
