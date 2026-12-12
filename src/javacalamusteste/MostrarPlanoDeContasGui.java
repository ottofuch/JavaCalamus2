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
 * Consulta tabular do Plano de Contas no banco H2 (Calamus).
 * Interface 100% Java Swing puro (sem .form), utilizando SelectApp e PreparedStatement.
 */
public class MostrarPlanoDeContasGui extends JDialog {

    private static final String SELECT_BASE =
            "SELECT codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA, "
            + "SALDOINICIACAO, GRAU, DATAINIC, DATAFIN, "
            + "SALDINICDEB, SALDINICCRED, MOVDEB, MOVCRED, SALDFINDEB, SALDFINCRED "
            + "FROM planodecontas ";

    final PlanoDeContasTableData m_data = new PlanoDeContasTableData();
    private JTable m_table;
    private JLabel m_title;
    private int intPosicao = 0;

    private final JTextField jtxfTextoPesquisar = new JTextField(22);
    private final JRadioButton jrbtnNoNomeDaConta = new JRadioButton("Nome da Conta", true);
    private final JRadioButton jrbtnNoCodigoReduzido = new JRadioButton("Código Reduzido");
    private final JRadioButton jrbtnNoCodigoContabil = new JRadioButton("Código Contábil");

    public MostrarPlanoDeContasGui() {
        super((Frame) null, "Mostrar Plano de Contas", true);
        inicializar(true);
    }

    public MostrarPlanoDeContasGui(Connection con) {
        super((Frame) null, "Mostrar Plano de Contas", true);
        inicializar(true);
    }

    public MostrarPlanoDeContasGui(Frame f, String title, String message) {
        super(f, title, true);
        inicializar(true);
    }

    public MostrarPlanoDeContasGui(Frame f, String title, String message, Connection con) {
        super(f, title, true);
        inicializar(true);
    }

    public MostrarPlanoDeContasGui(JDialog f, String title, String message) {
        super(f, title, true);
        inicializar(true);
    }

    public MostrarPlanoDeContasGui(JDialog f, String title, String message, Connection con) {
        super(f, title, true);
        inicializar(true);
    }

    MostrarPlanoDeContasGui(Frame f, String title, boolean exibirAutomaticamente) {
        super(f, title, true);
        inicializar(exibirAutomaticamente);
    }

    private void inicializar(boolean exibirAutomaticamente) {
        montarInterface();
        carregarConsulta(SELECT_BASE + "ORDER BY CODIGODECLASSIFICACAO");
        configurarAtalhos();

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        if (exibirAutomaticamente) {
            setVisible(true);
        }
    }

    private void montarInterface() {
        setTitle("Calamus 2 - Consulta ao Plano de Contas");
        setSize(new Dimension(860, 520));
        setResizable(true);
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((screen.width - getWidth()) / 2, (screen.height - getHeight()) / 2);

        m_title = new JLabel(m_data.getTitle(), SwingConstants.CENTER);
        m_title.setFont(new Font("Dialog", Font.BOLD, 16));
        m_title.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        m_table = new JTable(m_data);
        m_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        m_table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        m_table.setRowHeight(22);

        for (int k = 0; k < m_data.getColumnCount(); k++) {
            DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
            renderer.setHorizontalAlignment(PlanoDeContasTableData.m_columns[k].m_alignment);
            TableColumn col = m_table.getColumnModel().getColumn(k);
            col.setPreferredWidth(PlanoDeContasTableData.m_columns[k].m_width);
            col.setCellRenderer(renderer);
        }

        JScrollPane scroll = new JScrollPane(m_table);

        // Painel de ordenação e navegação
        JPanel painelOrdenacao = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        painelOrdenacao.setBorder(BorderFactory.createTitledBorder(" Ordenar / Navegar "));

        JButton btnCodRed = new JButton("Código Reduzido");
        JButton btnCodContabil = new JButton("Código Contábil");
        JButton btnAlfabetica = new JButton("Ordem Alfabética");
        JButton btnInicio = new JButton("<<");
        JButton btnAnterior = new JButton("<");
        JButton btnSeguinte = new JButton(">");
        JButton btnFim = new JButton(">>");

        btnCodRed.addActionListener(e -> carregarConsulta(SELECT_BASE + "ORDER BY codigoreduzido"));
        btnCodContabil.addActionListener(e -> carregarConsulta(SELECT_BASE + "ORDER BY CODIGODECLASSIFICACAO"));
        btnAlfabetica.addActionListener(e -> carregarConsulta(SELECT_BASE + "ORDER BY UPPER(NOMEDACONTA)"));
        btnInicio.addActionListener(e -> selecionarLinha(0));
        btnAnterior.addActionListener(e -> selecionarLinha(intPosicao - 1));
        btnSeguinte.addActionListener(e -> selecionarLinha(intPosicao + 1));
        btnFim.addActionListener(e -> selecionarLinha(m_data.getRowCount() - 1));

        painelOrdenacao.add(btnCodRed);
        painelOrdenacao.add(btnCodContabil);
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
        grupo.add(jrbtnNoNomeDaConta);
        grupo.add(jrbtnNoCodigoReduzido);
        grupo.add(jrbtnNoCodigoContabil);

        JButton btnPesquisar = new JButton("Pesquisar");
        JButton btnLimpar = new JButton("Mostrar Todas");
        JButton btnVoltar = new JButton("Voltar (F4)");

        btnPesquisar.addActionListener(e -> executarPesquisa());
        btnLimpar.addActionListener(e -> {
            jtxfTextoPesquisar.setText("");
            carregarConsulta(SELECT_BASE + "ORDER BY CODIGODECLASSIFICACAO");
        });
        btnVoltar.addActionListener(e -> dispose());
        jtxfTextoPesquisar.addActionListener(e -> executarPesquisa());

        painelPesquisa.add(jrbtnNoNomeDaConta);
        painelPesquisa.add(jrbtnNoCodigoReduzido);
        painelPesquisa.add(jrbtnNoCodigoContabil);
        painelPesquisa.add(jtxfTextoPesquisar);
        painelPesquisa.add(btnPesquisar);
        painelPesquisa.add(btnLimpar);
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
            m_data.retrieveDataPCLTD(sql);
            atualizarAposCarga();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao consultar Plano de Contas no banco H2:\n" + ex.getMessage(),
                    "Erro de Consulta",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void executarPesquisa() {
        String termo = jtxfTextoPesquisar.getText().trim();
        if (termo.isEmpty()) {
            carregarConsulta(SELECT_BASE + "ORDER BY CODIGODECLASSIFICACAO");
            return;
        }
        try {
            if (jrbtnNoCodigoReduzido.isSelected()) {
                int codRed;
                try {
                    codRed = Integer.parseInt(termo);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Informe um número inteiro válido para pesquisar por Código Reduzido.",
                            "Pesquisa",
                            JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }
                m_data.retrieveDataComFiltro(SELECT_BASE + "WHERE codigoreduzido = ?", codRed);
            } else if (jrbtnNoCodigoContabil.isSelected()) {
                m_data.retrieveDataComFiltro(
                        SELECT_BASE + "WHERE TRIM(CODIGODECLASSIFICACAO) LIKE ? ORDER BY CODIGODECLASSIFICACAO",
                        termo + "%");
            } else {
                m_data.retrieveDataComFiltro(
                        SELECT_BASE + "WHERE UPPER(NOMEDACONTA) LIKE UPPER(?) ORDER BY CODIGODECLASSIFICACAO",
                        "%" + termo + "%");
            }
            atualizarAposCarga();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao pesquisar Plano de Contas:\n" + ex.getMessage(),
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
