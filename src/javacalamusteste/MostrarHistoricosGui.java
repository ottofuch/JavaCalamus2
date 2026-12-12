package javacalamusteste;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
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
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumn;

/**
 * Consulta tabular dos Históricos Contábeis no banco H2 (Calamus).
 * Interface 100% em Java Swing puro (sem .form), utilizando SelectApp e PreparedStatement.
 */
public class MostrarHistoricosGui extends JDialog {

    private static final String SELECT_BASE =
            "SELECT codigohistorico, textohistorico FROM historicos ";

    final HistoricosTableData m_data = new HistoricosTableData();
    private JTable m_table;
    private JLabel m_title;
    private int intPosicao = 0;

    private final JTextField jtxfProcurar = new JTextField(22);
    private final JRadioButton jrbtNoTextoDoHistorico = new JRadioButton("Texto do Histórico", true);
    private final JRadioButton jrbtnNoCodigoDoHistorico = new JRadioButton("Código do Histórico");

    public MostrarHistoricosGui() {
        super((Frame) null, "Mostrar Históricos", true);
        inicializar(true);
    }

    public MostrarHistoricosGui(Frame f, String title, String message) {
        super(f, title, true);
        inicializar(true);
    }

    public MostrarHistoricosGui(Frame f, String title, String message, Connection con) {
        super(f, title, true);
        inicializar(true);
    }

    public MostrarHistoricosGui(JDialog f, String title, String message) {
        super(f, title, true);
        inicializar(true);
    }

    public MostrarHistoricosGui(JDialog f, String title, String message, Connection con) {
        super(f, title, true);
        inicializar(true);
    }

    MostrarHistoricosGui(Frame f, String title, boolean exibirAutomaticamente) {
        super(f, title, true);
        inicializar(exibirAutomaticamente);
    }

    private void inicializar(boolean exibirAutomaticamente) {
        montarInterface();
        carregarConsulta(SELECT_BASE + "ORDER BY codigohistorico");
        configurarAtalhos();

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        if (exibirAutomaticamente) {
            setVisible(true);
        }
    }

    private void montarInterface() {
        setTitle("Calamus 2 - Consulta de Históricos");
        setSize(new Dimension(680, 480));
        setResizable(true);
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((screen.width - getWidth()) / 2, (screen.height - getHeight()) / 2);

        m_title = new JLabel(m_data.getTitle(), SwingConstants.CENTER);
        m_title.setFont(new Font("Dialog", Font.BOLD, 16));
        m_title.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        m_table = new JTable(m_data);
        m_table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        m_table.setRowHeight(22);

        for (int k = 0; k < m_data.getColumnCount(); k++) {
            DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
            renderer.setHorizontalAlignment(HistoricosTableData.m_columns[k].m_alignment);
            TableColumn col = m_table.getColumnModel().getColumn(k);
            col.setPreferredWidth(HistoricosTableData.m_columns[k].m_width);
            col.setCellRenderer(renderer);
        }

        JScrollPane scroll = new JScrollPane(m_table);

        // Painel de ordenação e navegação
        JPanel painelOrdenacao = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        painelOrdenacao.setBorder(BorderFactory.createTitledBorder(" Ordenar / Navegar "));

        JButton btnNumerica = new JButton("Ordem Numérica");
        JButton btnAlfabetica = new JButton("Ordem Alfabética");
        JButton btnInicio = new JButton("<<");
        JButton btnAnterior = new JButton("<");
        JButton btnSeguinte = new JButton(">");
        JButton btnFim = new JButton(">>");

        btnNumerica.addActionListener(e -> carregarConsulta(SELECT_BASE + "ORDER BY codigohistorico"));
        btnAlfabetica.addActionListener(e -> carregarConsulta(SELECT_BASE + "ORDER BY UPPER(textohistorico)"));
        btnInicio.addActionListener(e -> selecionarLinha(0));
        btnAnterior.addActionListener(e -> selecionarLinha(intPosicao - 1));
        btnSeguinte.addActionListener(e -> selecionarLinha(intPosicao + 1));
        btnFim.addActionListener(e -> selecionarLinha(m_data.getRowCount() - 1));

        painelOrdenacao.add(btnNumerica);
        painelOrdenacao.add(btnAlfabetica);
        painelOrdenacao.add(btnInicio);
        painelOrdenacao.add(btnAnterior);
        painelOrdenacao.add(btnSeguinte);
        painelOrdenacao.add(btnFim);

        // Painel de pesquisa
        JPanel painelPesquisa = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        painelPesquisa.setBorder(BorderFactory.createTitledBorder(" Pesquisar "));
        painelPesquisa.setBackground(new Color(235, 242, 245));

        ButtonGroup grupo = new ButtonGroup();
        grupo.add(jrbtNoTextoDoHistorico);
        grupo.add(jrbtnNoCodigoDoHistorico);

        JButton btnPesquisar = new JButton("Pesquisar");
        JButton btnMostrarTodos = new JButton("Todos");
        JButton btnVoltar = new JButton("Voltar (F4)");

        btnPesquisar.addActionListener(e -> executarPesquisa());
        btnMostrarTodos.addActionListener(e -> {
            jtxfProcurar.setText("");
            carregarConsulta(SELECT_BASE + "ORDER BY codigohistorico");
        });
        btnVoltar.addActionListener(e -> dispose());
        jtxfProcurar.addActionListener(e -> executarPesquisa());

        painelPesquisa.add(jrbtNoTextoDoHistorico);
        painelPesquisa.add(jrbtnNoCodigoDoHistorico);
        painelPesquisa.add(jtxfProcurar);
        painelPesquisa.add(btnPesquisar);
        painelPesquisa.add(btnMostrarTodos);
        painelPesquisa.add(btnVoltar);

        JPanel painelSul = new JPanel(new BorderLayout());
        painelSul.add(painelOrdenacao, BorderLayout.NORTH);
        painelSul.add(painelPesquisa, BorderLayout.SOUTH);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(m_title, BorderLayout.NORTH);
        getContentPane().add(scroll, BorderLayout.CENTER);
        getContentPane().add(painelSul, BorderLayout.SOUTH);
    }

    private void configurarAtalhos() {
        JComponent root = getRootPane();
        root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_F4, 0), "fechar");
        root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "fechar");
        root.getActionMap().put("fechar", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                dispose();
            }
        });
    }

    private void carregarConsulta(String sql) {
        try {
            m_data.retrieveDataHistoricosLTD(sql);
            atualizarAposCarga();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao consultar Históricos no banco H2:\n" + ex.getMessage(),
                    "Erro de Consulta",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void executarPesquisa() {
        String termo = jtxfProcurar.getText().trim();
        if (termo.isEmpty()) {
            carregarConsulta(SELECT_BASE + "ORDER BY codigohistorico");
            return;
        }
        try {
            if (jrbtnNoCodigoDoHistorico.isSelected()) {
                int cod;
                try {
                    cod = Integer.parseInt(termo);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Informe um número inteiro válido para pesquisar por Código do Histórico.",
                            "Pesquisa",
                            JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }
                m_data.retrieveDataComFiltro(SELECT_BASE + "WHERE codigohistorico = ?", cod);
            } else {
                m_data.retrieveDataComFiltro(
                        SELECT_BASE + "WHERE UPPER(textohistorico) LIKE UPPER(?) ORDER BY codigohistorico",
                        "%" + termo + "%");
            }
            atualizarAposCarga();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao pesquisar Históricos:\n" + ex.getMessage(),
                    "Erro de Consulta",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void atualizarAposCarga() {
        m_title.setText(m_data.getTitle());
        if (m_data.getRowCount() > 0) {
            selecionarLinha(0);
        } else {
            intPosicao = 0;
        }
    }

    private void selecionarLinha(int novaPosicao) {
        int total = m_data.getRowCount();
        if (total <= 0) {
            intPosicao = 0;
            return;
        }
        intPosicao = Math.max(0, Math.min(novaPosicao, total - 1));
        m_table.setRowSelectionInterval(intPosicao, intPosicao);
        m_table.scrollRectToVisible(m_table.getCellRect(intPosicao, 0, true));
    }
}
