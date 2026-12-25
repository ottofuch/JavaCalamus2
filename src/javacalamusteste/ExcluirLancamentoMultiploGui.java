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
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.AbstractTableModel;

/**
 * Etapa 13 — Exclusão em lote de Lançamento Múltiplo (Java 17 + H2 + Swing puro, sem .form).
 * Antes de excluir todas as partidas de um mesmo CNPF (naoprimeiraformula) da tabela lancamentos,
 * grava automaticamente uma cópia de segurança completa na tabela Lancamaux na mesma transação.
 */
public class ExcluirLancamentoMultiploGui extends JDialog {

    private static final BigDecimal ZERO = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

    private final long cnpf;
    private final List<LancamentosDados> partidasAtuais = new ArrayList<>();
    private final PartidasTableModel tableModel = new PartidasTableModel();
    private final JTable tabelaPartidas = new JTable(tableModel);

    private final JTextField txtCnpf = new JTextField(8);
    private final JTextField txtDataLote = new JTextField(8);
    private final JTextField txtQtdPartidas = new JTextField(6);
    private final JTextField txtSomaDebitos = new JTextField(14);
    private final JTextField txtSomaCreditos = new JTextField(14);
    private final JLabel lblStatusBackup = new JLabel(" ");

    private final JButton btnExcluirLote = new JButton("Excluir Lançamento Múltiplo  (F9)");
    private final JButton btnRestaurar = new JButton("Desfazer / Restaurar de Lancamaux");
    private final JButton btnVoltar = new JButton("Voltar  (F4 / ESC)");

    private boolean exclusaoExecutada = false;

    public record ResultadoExclusao(
            long cnpf,
            int quantidadeBackupLancamAux,
            int quantidadeExcluidosLancamentos,
            BigDecimal somaDebitos,
            BigDecimal somaCreditos) {
    }

    // ==================== Construtores Compatíveis ====================

    public ExcluirLancamentoMultiploGui(Frame f, String title, String message, long lngCNPF) {
        this(f, title, message, null, lngCNPF);
    }

    public ExcluirLancamentoMultiploGui(Frame f, String title, String message, Connection con, long lngCNPF) {
        super(f, title != null && !title.isBlank() ? title : "Excluir Lançamento Múltiplo", true);
        this.cnpf = lngCNPF;
        inicializarDialogo(true);
    }

    public ExcluirLancamentoMultiploGui(JDialog f, String title, String message, Connection con, long lngCNPF) {
        super(f, title != null && !title.isBlank() ? title : "Excluir Lançamento Múltiplo", true);
        this.cnpf = lngCNPF;
        inicializarDialogo(true);
    }

    ExcluirLancamentoMultiploGui(Frame f, long lngCNPF, boolean exibir) {
        super(f, "Excluir Lançamento Múltiplo", true);
        this.cnpf = lngCNPF;
        inicializarDialogo(exibir);
    }

    private void inicializarDialogo(boolean exibir) {
        montarInterface();
        configurarEventosEAtalhos();
        carregarPartidasDoLote();
        if (exibir) {
            setVisible(true);
        }
    }

    private void montarInterface() {
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // Cabeçalho de alerta
        JPanel topo = new JPanel(new BorderLayout(0, 4));
        topo.setBackground(new Color(140, 32, 32));
        topo.setBorder(new EmptyBorder(12, 16, 12, 16));
        JLabel lblTitulo = new JLabel("Excluir Lançamento Múltiplo (Lote Completo)");
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        JLabel lblSub = new JLabel(
                "Todas as partidas do CNPF serão copiadas automaticamente para Lancamaux (backup) antes da exclusão em lancamentos.");
        lblSub.setFont(new Font("Dialog", Font.PLAIN, 11));
        lblSub.setForeground(new Color(255, 228, 228));
        topo.add(lblTitulo, BorderLayout.NORTH);
        topo.add(lblSub, BorderLayout.SOUTH);
        add(topo, BorderLayout.NORTH);

        // Centro: Resumo + Grade
        JPanel centro = new JPanel(new BorderLayout(8, 8));
        centro.setBorder(new EmptyBorder(8, 14, 4, 14));

        JPanel pnlResumo = new JPanel(new GridBagLayout());
        pnlResumo.setBorder(new CompoundBorder(
                new TitledBorder(" Resumo do Lançamento Múltiplo Selecionado "),
                new EmptyBorder(6, 10, 6, 10)
        ));

        Font fonteMono = new Font(Font.MONOSPACED, Font.BOLD, 13);
        configurarCampoSomenteLeitura(txtCnpf, 8, fonteMono);
        configurarCampoSomenteLeitura(txtDataLote, 8, fonteMono);
        configurarCampoSomenteLeitura(txtQtdPartidas, 6, fonteMono);
        configurarCampoSomenteLeitura(txtSomaDebitos, 14, fonteMono);
        configurarCampoSomenteLeitura(txtSomaCreditos, 14, fonteMono);

        GridBagConstraints g = new GridBagConstraints();
        g.anchor = GridBagConstraints.WEST;
        g.insets = new Insets(4, 4, 4, 10);

        g.gridx = 0; g.gridy = 0; pnlResumo.add(new JLabel("CNPF:"), g);
        g.gridx = 1; pnlResumo.add(txtCnpf, g);
        g.gridx = 2; pnlResumo.add(new JLabel("Data (aaaammdd):"), g);
        g.gridx = 3; pnlResumo.add(txtDataLote, g);
        g.gridx = 4; pnlResumo.add(new JLabel("Partidas:"), g);
        g.gridx = 5; pnlResumo.add(txtQtdPartidas, g);

        g.gridx = 0; g.gridy = 1; pnlResumo.add(new JLabel("Soma Débitos:"), g);
        g.gridx = 1; g.gridwidth = 2; pnlResumo.add(txtSomaDebitos, g);
        g.gridx = 3; g.gridwidth = 1; pnlResumo.add(new JLabel("Soma Créditos:"), g);
        g.gridx = 4; g.gridwidth = 2; pnlResumo.add(txtSomaCreditos, g);

        g.gridx = 0; g.gridy = 2; g.gridwidth = 6; g.weightx = 1.0; g.fill = GridBagConstraints.HORIZONTAL;
        lblStatusBackup.setFont(new Font("Dialog", Font.BOLD, 11));
        lblStatusBackup.setForeground(new Color(28, 72, 120));
        pnlResumo.add(lblStatusBackup, g);

        centro.add(pnlResumo, BorderLayout.NORTH);

        tabelaPartidas.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tabelaPartidas.setRowHeight(22);
        tabelaPartidas.setFillsViewportHeight(true);
        ajustarLargurasTabela();

        JScrollPane scroll = new JScrollPane(tabelaPartidas);
        scroll.setBorder(BorderFactory.createTitledBorder(" Partidas que compõem este Lançamento Múltiplo "));
        scroll.setPreferredSize(new Dimension(820, 260));
        centro.add(scroll, BorderLayout.CENTER);

        add(centro, BorderLayout.CENTER);

        // Rodapé
        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 10));
        rodape.setBorder(new EmptyBorder(0, 10, 6, 10));

        btnExcluirLote.setFont(new Font("Dialog", Font.BOLD, 12));
        btnExcluirLote.setForeground(new Color(145, 20, 20));
        btnRestaurar.setEnabled(false);
        btnRestaurar.setFocusable(false);
        btnVoltar.setFocusable(false);

        rodape.add(btnRestaurar);
        rodape.add(btnExcluirLote);
        rodape.add(btnVoltar);
        add(rodape, BorderLayout.SOUTH);

        pack();
        int larg = Math.max(getWidth() + 20, 880);
        int alt = Math.max(getHeight() + 16, 490);
        setSize(larg, alt);
        setMinimumSize(new Dimension(760, 440));
        setLocationRelativeTo(getOwner());
    }

    private void configurarCampoSomenteLeitura(JTextField campo, int colunas, Font fonte) {
        URelatorioHtml.configurarCampoTexto(campo, colunas, fonte);
        campo.setEditable(false);
        campo.setBackground(new Color(238, 242, 247));
    }

    private void ajustarLargurasTabela() {
        int[] larguras = {65, 85, 65, 175, 65, 175, 100, 100, 210};
        for (int i = 0; i < larguras.length && i < tabelaPartidas.getColumnCount(); i++) {
            tabelaPartidas.getColumnModel().getColumn(i).setPreferredWidth(larguras[i]);
        }
    }

    private void configurarEventosEAtalhos() {
        btnExcluirLote.addActionListener(e -> acaoExcluirLote());
        btnRestaurar.addActionListener(e -> acaoRestaurarBackup());
        btnVoltar.addActionListener(e -> dispose());

        registrarAtalho(KeyEvent.VK_F4, "voltarF4", this::dispose);
        registrarAtalho(KeyEvent.VK_ESCAPE, "voltarEsc", this::dispose);
        registrarAtalho(KeyEvent.VK_F9, "excluirF9", this::acaoExcluirLote);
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

    private void carregarPartidasDoLote() {
        partidasAtuais.clear();
        txtCnpf.setText(String.valueOf(cnpf));
        try {
            partidasAtuais.addAll(carregarPartidasPorCnpf(cnpf));
            tableModel.setLinhas(partidasAtuais);

            BigDecimal somaDeb = ZERO;
            BigDecimal somaCred = ZERO;
            for (LancamentosDados d : partidasAtuais) {
                somaDeb = somaDeb.add(d.getValordebito()).setScale(2, RoundingMode.HALF_UP);
                somaCred = somaCred.add(d.getValorcredito()).setScale(2, RoundingMode.HALF_UP);
            }

            txtQtdPartidas.setText(String.valueOf(partidasAtuais.size()));
            txtDataLote.setText(partidasAtuais.isEmpty() ? "" : partidasAtuais.get(0).getDatalancam());
            txtSomaDebitos.setText(URelatorioHtml.formatarMoeda(somaDeb));
            txtSomaCreditos.setText(URelatorioHtml.formatarMoeda(somaCred));

            boolean temPartidas = !partidasAtuais.isEmpty();
            btnExcluirLote.setEnabled(temPartidas);
            if (temPartidas) {
                lblStatusBackup.setText(
                        "Pronto: ao confirmar, " + partidasAtuais.size()
                        + " registro(s) serão salvos em Lancamaux antes da exclusão.");
            } else if (exclusaoExecutada) {
                lblStatusBackup.setText(
                        "Lote excluído de lancamentos. Backup disponível em Lancamaux (use 'Desfazer / Restaurar' se necessário).");
            } else {
                lblStatusBackup.setText("Nenhuma partida encontrada em lancamentos para o CNPF " + cnpf + ".");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar partidas do Lançamento Múltiplo:\n" + ex.getMessage(),
                    "Erro de Leitura",
                    JOptionPane.ERROR_MESSAGE
            );
            btnExcluirLote.setEnabled(false);
        }
    }

    private void acaoExcluirLote() {
        if (!btnExcluirLote.isEnabled() || partidasAtuais.isEmpty()) {
            return;
        }

        String msgConfirm = "CONFIRMAÇÃO DE EXCLUSÃO DE LANÇAMENTO MÚLTIPLO\n\n"
                + "CNPF: " + cnpf + "\n"
                + "Data: " + txtDataLote.getText() + " (" + ValidadorData.formatarParaExibicao(txtDataLote.getText()) + ")\n"
                + "Quantidade de partidas: " + partidasAtuais.size() + "\n"
                + "Soma Débitos:  R$ " + txtSomaDebitos.getText() + "\n"
                + "Soma Créditos: R$ " + txtSomaCreditos.getText() + "\n\n"
                + "Backup automático: todos os registros deste lote serão copiados para a tabela Lancamaux\n"
                + "antes de serem excluídos da tabela lancamentos (o conteúdo anterior de Lancamaux será substituído).\n\n"
                + "Deseja realmente excluir todas as partidas deste Lançamento Múltiplo?";

        int opcao = JOptionPane.showConfirmDialog(
                this,
                msgConfirm,
                "Confirmar Exclusão em Lote",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
        if (opcao != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            ResultadoExclusao res = excluirComBackupEmLancamAux(cnpf);
            exclusaoExecutada = true;
            btnRestaurar.setEnabled(true);
            carregarPartidasDoLote();

            JOptionPane.showMessageDialog(
                    this,
                    "Lançamento Múltiplo CNPF " + res.cnpf() + " excluído com sucesso!\n\n"
                    + "• Registros copiados para backup (Lancamaux): " + res.quantidadeBackupLancamAux() + "\n"
                    + "• Registros excluídos de lancamentos: " + res.quantidadeExcluidosLancamentos() + "\n"
                    + "• Total Débitos / Créditos: R$ " + URelatorioHtml.formatarMoeda(res.somaDebitos())
                    + " / R$ " + URelatorioHtml.formatarMoeda(res.somaCreditos()),
                    "Exclusão Concluída",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (IllegalStateException | SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao excluir Lançamento Múltiplo (transação revertida):\n" + ex.getMessage(),
                    "Erro na Exclusão",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void acaoRestaurarBackup() {
        int opcao = JOptionPane.showConfirmDialog(
                this,
                "Deseja restaurar os registros do CNPF " + cnpf + " a partir do backup em Lancamaux de volta para lancamentos?",
                "Confirmar Restauração",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        if (opcao != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            int restaurados = restaurarBackupDeLancamAux(cnpf);
            exclusaoExecutada = false;
            btnRestaurar.setEnabled(false);
            carregarPartidasDoLote();
            JOptionPane.showMessageDialog(
                    this,
                    restaurados + " partida(s) restaurada(s) com sucesso em lancamentos!",
                    "Restauração Concluída",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (IllegalStateException | SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível restaurar o backup de Lancamaux:\n" + ex.getMessage(),
                    "Erro na Restauração",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ==================== Operações Transacionais H2 (SelectApp + PreparedStatement) ====================

    public static List<LancamentosDados> carregarPartidasPorCnpf(long cnpf) throws SQLException {
        List<LancamentosDados> lista = new ArrayList<>();
        String sql = """
                SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                       valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                       nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                FROM lancamentos
                WHERE naoprimeiraformula = ?
                ORDER BY clave
                """;
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2.");
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, cnpf);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        lista.add(new LancamentosDados(
                                rs.getLong("clave"),
                                URelatorioHtml.limpar(rs.getString("datalancam")),
                                rs.getInt("debitoreduzido"),
                                URelatorioHtml.limpar(rs.getString("debitolongo")),
                                rs.getInt("creditoreduzido"),
                                URelatorioHtml.limpar(rs.getString("creditolongo")),
                                URelatorioHtml.normalizarValor(rs.getBigDecimal("valordebito")),
                                URelatorioHtml.normalizarValor(rs.getBigDecimal("valorcredito")),
                                rs.getInt("codigohistorico"),
                                URelatorioHtml.limpar(rs.getString("complemento")),
                                rs.getLong("naoprimeiraformula"),
                                URelatorioHtml.limpar(rs.getString("nomecontadebito")),
                                URelatorioHtml.limpar(rs.getString("nomecontacredito")),
                                URelatorioHtml.limpar(rs.getString("textocodigohistorio")),
                                URelatorioHtml.limpar(rs.getString("valorpartida"))
                        ));
                    }
                }
            }
        }
        return lista;
    }

    /**
     * Copia todas as partidas do CNPF para Lancamaux (backup obrigatório) e exclui de lancamentos
     * dentro de uma única transação atômica H2.
     */
    public static ResultadoExclusao excluirComBackupEmLancamAux(long cnpf) throws SQLException {
        if (cnpf <= 0L) {
            throw new IllegalArgumentException("Código CNPF inválido para exclusão em lote: " + cnpf);
        }

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2.");
            }
            boolean autoCommitAnterior = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try {
                BigDecimal somaDeb = ZERO;
                BigDecimal somaCred = ZERO;
                int qtdExistente = 0;

                String sqlSoma = """
                        SELECT COUNT(*), COALESCE(SUM(valordebito), 0), COALESCE(SUM(valorcredito), 0)
                        FROM lancamentos
                        WHERE naoprimeiraformula = ?
                        """;
                try (PreparedStatement ps = conn.prepareStatement(sqlSoma)) {
                    ps.setLong(1, cnpf);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            qtdExistente = rs.getInt(1);
                            somaDeb = URelatorioHtml.normalizarValor(rs.getBigDecimal(2));
                            somaCred = URelatorioHtml.normalizarValor(rs.getBigDecimal(3));
                        }
                    }
                }

                if (qtdExistente == 0) {
                    throw new IllegalStateException(
                            "Nenhum registro encontrado em lancamentos para o CNPF " + cnpf + ".");
                }

                // 1. Limpa Lancamaux para receber o backup limpo deste lote
                try (PreparedStatement psLimpar = conn.prepareStatement("DELETE FROM Lancamaux")) {
                    psLimpar.executeUpdate();
                }

                // 2. Copia todas as partidas do lote para Lancamaux (backup obrigatório)
                String sqlBackup = """
                        INSERT INTO Lancamaux (
                            clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                            valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                            nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                        )
                        SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                               valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                               nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                        FROM lancamentos
                        WHERE naoprimeiraformula = ?
                        ORDER BY clave
                        """;
                int qtdBackup;
                try (PreparedStatement psBackup = conn.prepareStatement(sqlBackup)) {
                    psBackup.setLong(1, cnpf);
                    qtdBackup = psBackup.executeUpdate();
                }

                if (qtdBackup != qtdExistente) {
                    throw new SQLException("Falha de integridade no backup em Lancamaux ("
                            + qtdBackup + " copiados de " + qtdExistente + ").");
                }

                // 3. Exclui o lote completo da tabela lancamentos
                int qtdExcluidos;
                try (PreparedStatement psDel = conn.prepareStatement(
                        "DELETE FROM lancamentos WHERE naoprimeiraformula = ?")) {
                    psDel.setLong(1, cnpf);
                    qtdExcluidos = psDel.executeUpdate();
                }

                conn.commit();
                return new ResultadoExclusao(cnpf, qtdBackup, qtdExcluidos, somaDeb, somaCred);
            } catch (SQLException | RuntimeException ex) {
                try {
                    conn.rollback();
                } catch (SQLException ignored) {
                    // mantém exceção principal
                }
                throw ex;
            } finally {
                try {
                    conn.setAutoCommit(autoCommitAnterior);
                } catch (SQLException ignored) {
                    // conexão será fechada
                }
            }
        }
    }

    /**
     * Restaura para lancamentos o backup gravado em Lancamaux para o CNPF informado.
     */
    public static int restaurarBackupDeLancamAux(long cnpf) throws SQLException {
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2.");
            }
            boolean autoCommitAnterior = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try {
                int qtdAux = 0;
                try (PreparedStatement ps = conn.prepareStatement(
                        "SELECT COUNT(*) FROM Lancamaux WHERE naoprimeiraformula = ?")) {
                    ps.setLong(1, cnpf);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            qtdAux = rs.getInt(1);
                        }
                    }
                }
                if (qtdAux == 0) {
                    throw new IllegalStateException("Não há backup em Lancamaux para o CNPF " + cnpf + ".");
                }

                String sqlRestaurar = """
                        INSERT INTO lancamentos (
                            clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                            valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                            nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                        )
                        SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                               valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                               nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                        FROM Lancamaux
                        WHERE naoprimeiraformula = ?
                        ORDER BY clave
                        """;
                int inseridos;
                try (PreparedStatement psIns = conn.prepareStatement(sqlRestaurar)) {
                    psIns.setLong(1, cnpf);
                    inseridos = psIns.executeUpdate();
                }

                try (PreparedStatement psLimpar = conn.prepareStatement(
                        "DELETE FROM Lancamaux WHERE naoprimeiraformula = ?")) {
                    psLimpar.setLong(1, cnpf);
                    psLimpar.executeUpdate();
                }

                conn.commit();
                return inseridos;
            } catch (SQLException | RuntimeException ex) {
                try {
                    conn.rollback();
                } catch (SQLException ignored) {
                    // mantém exceção principal
                }
                throw ex;
            } finally {
                try {
                    conn.setAutoCommit(autoCommitAnterior);
                } catch (SQLException ignored) {
                    // conexão será fechada
                }
            }
        }
    }

    // ==================== TableModel Somente Leitura ====================

    private static final class PartidasTableModel extends AbstractTableModel {

        private static final String[] COLUNAS = {
                "Clave", "Data", "Cód. Déb.", "Conta Débito",
                "Cód. Créd.", "Conta Crédito", "Débito", "Crédito", "Histórico / Complemento"
        };

        private List<LancamentosDados> linhas = List.of();

        public void setLinhas(List<LancamentosDados> novas) {
            this.linhas = new ArrayList<>(novas);
            fireTableDataChanged();
        }

        @Override
        public int getRowCount() {
            return linhas.size();
        }

        @Override
        public int getColumnCount() {
            return COLUNAS.length;
        }

        @Override
        public String getColumnName(int column) {
            return COLUNAS[column];
        }

        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            LancamentosDados d = linhas.get(rowIndex);
            return switch (columnIndex) {
                case 0 -> d.getClave();
                case 1 -> d.getDatalancam();
                case 2 -> d.getDebitoreduzido() > 0 ? d.getDebitoreduzido() : "";
                case 3 -> d.getDebitoreduzido() > 0 ? d.getNomecontadebito() : "";
                case 4 -> d.getCreditoreduzido() > 0 ? d.getCreditoreduzido() : "";
                case 5 -> d.getCreditoreduzido() > 0 ? d.getNomecontacredito() : "";
                case 6 -> URelatorioHtml.formatarMoedaOuVazio(d.getValordebito());
                case 7 -> URelatorioHtml.formatarMoedaOuVazio(d.getValorcredito());
                case 8 -> d.getTextocodigohistorio()
                        + (d.getComplemento().isEmpty() ? "" : " — " + d.getComplemento());
                default -> "";
            };
        }
    }
}
