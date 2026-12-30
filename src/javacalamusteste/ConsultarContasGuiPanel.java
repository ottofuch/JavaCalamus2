package javacalamusteste;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dialog;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.SystemColor;
import java.awt.Window;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;

/**
 * Painel principal do módulo F9 Consultar Contas (Java 17 LTS + H2 + Swing puro).
 *
 * Consulta as linhas da tabela LANCAMENTOS para uma conta analítica do Plano de Contas
 * (identificada por código reduzido ou código contábil) dentro de um período informado,
 * calculando Saldo Inicial, Débitos, Créditos, Saldo Final e Saldo Acumulado em BigDecimal.
 */
public class ConsultarContasGuiPanel extends JPanel {

    private static final BigDecimal ZERO_MOEDA = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

    protected JTable m_table;
    protected ConsultarContasTableData m_data;
    protected JLabel m_title;

    JButton jbtnPlanoDeContas = new JButton();
    JLabel jlblF2             = new JLabel();
    JLabel jlblClave          = new JLabel();
    JLabel jlblData           = new JLabel();
    JLabel jlblCNPF           = new JLabel();
    JLabel jlblSaldoAcumulado = new JLabel();

    JTextField jtxfClave          = new JTextField();
    JTextField jtxfData           = new JTextField();
    JTextField jtxfSaldoAcumulado = new JTextField();
    JTextField jtxfCNPF           = new JTextField();

    JLabel jlblDebito    = new JLabel();
    JLabel jlblCredito   = new JLabel();
    JLabel jlblHistorico = new JLabel();

    JTextField jtxfCodRedDebito         = new JTextField();
    JTextField jtxfCodContabilDebito    = new JTextField();
    JTextField jtxfNomeContaDebito      = new JTextField();
    JTextField jtxfValorDebito          = new JTextField();
    JTextField jtxfCodRedCredito        = new JTextField();
    JTextField jtxfCodContabilCredito   = new JTextField();
    JTextField jtxfNomeContaCredito     = new JTextField();
    JTextField jtxfValorCredito         = new JTextField();
    JTextField jtxfCodigoHistorico      = new JTextField();
    JTextField jtxfTextoHistorico       = new JTextField();
    JTextField jtxfComplementoHistorico = new JTextField();

    JPanel jPanel1 = new JPanel();
    Border border2;
    TitledBorder titledBorder2;
    JButton jbtnVoltar = new JButton();

    JLabel jlblSaldoInicial = new JLabel();
    JLabel jlblDebitos      = new JLabel();
    JLabel jlblCreditos     = new JLabel();
    JLabel jlblSaldoFinal   = new JLabel();

    JTextField jtxfSaldoInicial = new JTextField();
    JTextField jtxfDebitos      = new JTextField();
    JTextField jtxfCreditos     = new JTextField();
    JTextField jtxfSaldoFinal   = new JTextField();

    JPanel jPanel2 = new JPanel();
    Border border3;
    TitledBorder titledBorder3;

    JLabel jlblConta       = new JLabel();
    JLabel jlblDataInicial = new JLabel();
    JLabel jlblDataFinal   = new JLabel();
    JLabel jlblF5          = new JLabel();
    JLabel jlblF6          = new JLabel();
    JLabel jlblF7          = new JLabel();
    JLabel jlblF8          = new JLabel();
    JLabel jlblF9          = new JLabel();

    JTextField jtxfContaAconsultar = new JTextField();
    JTextField jtxfDataInicial     = new JTextField();
    JTextField jtxfDataFinal       = new JTextField();

    JButton jbtnInicio    = new JButton();
    JButton jbtnAnterior  = new JButton();
    JButton jbtnSeguinte  = new JButton();
    JButton jbtnFim       = new JButton();
    JButton jbtnConsultar = new JButton();

    JScrollPane jscrollpps = new JScrollPane();

    int intPosicao = 0;
    private int codRedContaConsultada = 0;

    private final ULancamentos uLancamentos = new ULancamentos();
    private final UParamVar uParamVar       = new UParamVar();
    private final Runnable acaoVoltar;

    public ConsultarContasGuiPanel() {
        this(null);
    }

    public ConsultarContasGuiPanel(Runnable acaoVoltar) {
        this.acaoVoltar = acaoVoltar;
        montarInterface();
        preencherPeriodoVigente();
    }

    private void montarInterface() {
        setLayout(null);
        setPreferredSize(new Dimension(740, 470));

        Font fonteLabel = new Font("Dialog", Font.PLAIN, 11);
        Font fonteMenor = new Font("Dialog", Font.PLAIN, 10);
        Insets margemMin = new Insets(2, 1, 2, 1);

        border2 = BorderFactory.createLineBorder(SystemColor.controlText, 1);
        titledBorder2 = new TitledBorder(
                border2, " Saldos e Movimentos Acumulados ", TitledBorder.LEFT, TitledBorder.TOP, fonteLabel);

        border3 = BorderFactory.createLineBorder(SystemColor.controlText, 1);
        titledBorder3 = new TitledBorder(
                border3, " Parâmetros de Consulta ", TitledBorder.LEFT, TitledBorder.TOP, fonteLabel);

        // ===== Painel 2: Parâmetros de Consulta =====
        jPanel2.setBackground(new Color(105, 144, 146));
        jPanel2.setBorder(titledBorder3);
        jPanel2.setBounds(new Rectangle(16, 10, 575, 74));
        jPanel2.setLayout(null);

        jlblConta.setForeground(Color.white);
        jlblConta.setFont(fonteLabel);
        jlblConta.setText("Conta F12");
        jlblConta.setBounds(new Rectangle(14, 18, 90, 15));

        jlblDataInicial.setForeground(Color.white);
        jlblDataInicial.setFont(fonteLabel);
        jlblDataInicial.setText("Data Inicial");
        jlblDataInicial.setBounds(new Rectangle(164, 18, 76, 15));

        jlblDataFinal.setForeground(Color.white);
        jlblDataFinal.setFont(fonteLabel);
        jlblDataFinal.setText("Data Final");
        jlblDataFinal.setBounds(new Rectangle(252, 18, 76, 15));

        jlblF5.setForeground(Color.white);
        jlblF5.setFont(fonteLabel);
        jlblF5.setText("F5");
        jlblF5.setBounds(new Rectangle(362, 16, 21, 15));

        jlblF6.setForeground(Color.white);
        jlblF6.setFont(fonteLabel);
        jlblF6.setText("F6");
        jlblF6.setBounds(new Rectangle(426, 16, 21, 15));

        jlblF7.setForeground(Color.white);
        jlblF7.setFont(fonteLabel);
        jlblF7.setText("F7");
        jlblF7.setBounds(new Rectangle(466, 16, 21, 15));

        jlblF8.setForeground(Color.white);
        jlblF8.setFont(fonteLabel);
        jlblF8.setText("F8");
        jlblF8.setBounds(new Rectangle(500, 16, 21, 15));

        jlblF9.setForeground(Color.white);
        jlblF9.setFont(fonteLabel);
        jlblF9.setText("F9");
        jlblF9.setBounds(new Rectangle(537, 16, 21, 15));

        jtxfContaAconsultar.setText("");
        jtxfContaAconsultar.setBounds(new Rectangle(14, 37, 142, 22));
        jtxfContaAconsultar.setToolTipText("Informe o Código Reduzido ou o Código Contábil de uma conta Analítica");

        jtxfDataInicial.setText("");
        jtxfDataInicial.setBounds(new Rectangle(162, 37, 82, 22));
        jtxfDataInicial.setToolTipText("Aceita ddmmaa, ddmmaaaa, aaaammdd ou dd/mm/aaaa");

        jtxfDataFinal.setText("");
        jtxfDataFinal.setBounds(new Rectangle(250, 37, 82, 22));
        jtxfDataFinal.setToolTipText("Aceita ddmmaa, ddmmaaaa, aaaammdd ou dd/mm/aaaa");

        jbtnConsultar.setBounds(new Rectangle(339, 33, 73, 25));
        jbtnConsultar.setMargin(margemMin);
        jbtnConsultar.setText("Consultar");
        jbtnConsultar.setFont(fonteLabel);
        jbtnConsultar.setFocusable(false);

        jbtnInicio.setBounds(new Rectangle(423, 33, 29, 25));
        jbtnInicio.setMargin(margemMin);
        jbtnInicio.setText("<<");
        jbtnInicio.setFont(fonteLabel);
        jbtnInicio.setFocusable(false);

        jbtnAnterior.setBounds(new Rectangle(459, 33, 30, 25));
        jbtnAnterior.setMargin(margemMin);
        jbtnAnterior.setText("<");
        jbtnAnterior.setFont(fonteLabel);
        jbtnAnterior.setFocusable(false);

        jbtnSeguinte.setBounds(new Rectangle(496, 33, 29, 25));
        jbtnSeguinte.setMargin(margemMin);
        jbtnSeguinte.setText(">");
        jbtnSeguinte.setFont(fonteLabel);
        jbtnSeguinte.setFocusable(false);

        jbtnFim.setBounds(new Rectangle(531, 33, 31, 25));
        jbtnFim.setMargin(margemMin);
        jbtnFim.setText(">>");
        jbtnFim.setFont(fonteLabel);
        jbtnFim.setFocusable(false);

        jPanel2.add(jlblConta);
        jPanel2.add(jlblDataInicial);
        jPanel2.add(jlblDataFinal);
        jPanel2.add(jlblF5);
        jPanel2.add(jlblF6);
        jPanel2.add(jlblF7);
        jPanel2.add(jlblF8);
        jPanel2.add(jlblF9);
        jPanel2.add(jtxfContaAconsultar);
        jPanel2.add(jtxfDataInicial);
        jPanel2.add(jtxfDataFinal);
        jPanel2.add(jbtnConsultar);
        jPanel2.add(jbtnInicio);
        jPanel2.add(jbtnAnterior);
        jPanel2.add(jbtnSeguinte);
        jPanel2.add(jbtnFim);

        // Botão Plano de Contas (F2)
        jlblF2.setText("F2");
        jlblF2.setBounds(new Rectangle(605, 14, 30, 15));
        jlblF2.setFont(fonteLabel);

        jbtnPlanoDeContas.setBounds(new Rectangle(602, 35, 110, 26));
        jbtnPlanoDeContas.setMargin(margemMin);
        jbtnPlanoDeContas.setText("Plano de Contas");
        jbtnPlanoDeContas.setFont(fonteLabel);
        jbtnPlanoDeContas.setFocusable(false);

        // ===== Detalhe do Lançamento Selecionado =====
        jlblClave.setText("Clave");
        jlblClave.setBounds(new Rectangle(18, 91, 45, 15));
        jlblClave.setFont(fonteLabel);

        configurarCampoDetalhe(jtxfClave, 60, 88, 70, SwingConstants.RIGHT);

        jlblData.setText("Data");
        jlblData.setBounds(new Rectangle(158, 91, 34, 15));
        jlblData.setFont(fonteMenor);

        configurarCampoDetalhe(jtxfData, 195, 88, 86, SwingConstants.CENTER);

        jlblCNPF.setText("CNPF");
        jlblCNPF.setBounds(new Rectangle(310, 91, 38, 15));
        jlblCNPF.setFont(fonteMenor);

        configurarCampoDetalhe(jtxfCNPF, 352, 88, 65, SwingConstants.RIGHT);

        jlblSaldoAcumulado.setText("Saldo Acumulado");
        jlblSaldoAcumulado.setBounds(new Rectangle(465, 91, 110, 15));
        jlblSaldoAcumulado.setFont(fonteLabel);

        configurarCampoDetalhe(jtxfSaldoAcumulado, 601, 88, 110, SwingConstants.RIGHT);

        // Linha Débito
        jlblDebito.setText("Débito");
        jlblDebito.setBounds(new Rectangle(16, 117, 42, 15));
        jlblDebito.setFont(fonteLabel);

        configurarCampoDetalhe(jtxfCodRedDebito,      60, 114,  57, SwingConstants.RIGHT);
        configurarCampoDetalhe(jtxfCodContabilDebito, 125, 114, 165, SwingConstants.LEFT);
        configurarCampoDetalhe(jtxfNomeContaDebito,   298, 114, 294, SwingConstants.LEFT);
        configurarCampoDetalhe(jtxfValorDebito,       601, 114, 110, SwingConstants.RIGHT);

        // Linha Crédito
        jlblCredito.setText("Crédito");
        jlblCredito.setBounds(new Rectangle(16, 142, 42, 15));
        jlblCredito.setFont(fonteLabel);

        configurarCampoDetalhe(jtxfCodRedCredito,      60, 139,  57, SwingConstants.RIGHT);
        configurarCampoDetalhe(jtxfCodContabilCredito, 125, 139, 165, SwingConstants.LEFT);
        configurarCampoDetalhe(jtxfNomeContaCredito,   298, 139, 294, SwingConstants.LEFT);
        configurarCampoDetalhe(jtxfValorCredito,       601, 139, 110, SwingConstants.RIGHT);

        // Linha Histórico
        jlblHistorico.setText("Histórico");
        jlblHistorico.setBounds(new Rectangle(8, 167, 50, 15));
        jlblHistorico.setFont(fonteLabel);

        configurarCampoDetalhe(jtxfCodigoHistorico,       60, 164,  57, SwingConstants.RIGHT);
        configurarCampoDetalhe(jtxfTextoHistorico,       125, 164, 173, SwingConstants.LEFT);
        configurarCampoDetalhe(jtxfComplementoHistorico, 304, 164, 407, SwingConstants.LEFT);

        // ===== Painel 1: Saldos e Movimentos Acumulados =====
        jPanel1.setBackground(Color.cyan);
        jPanel1.setBorder(titledBorder2);
        jPanel1.setBounds(new Rectangle(14, 196, 586, 69));
        jPanel1.setLayout(null);

        jlblSaldoInicial.setText("Saldo Inicial");
        jlblSaldoInicial.setBounds(new Rectangle(21, 16, 90, 15));
        jlblSaldoInicial.setFont(fonteLabel);

        jlblDebitos.setText("Débitos");
        jlblDebitos.setBounds(new Rectangle(156, 16, 70, 15));
        jlblDebitos.setFont(fonteLabel);

        jlblCreditos.setText("Créditos");
        jlblCreditos.setBounds(new Rectangle(288, 16, 70, 15));
        jlblCreditos.setFont(fonteLabel);

        jlblSaldoFinal.setText("Saldo Final");
        jlblSaldoFinal.setBounds(new Rectangle(420, 16, 80, 15));
        jlblSaldoFinal.setFont(fonteLabel);

        configurarCampoDetalhe(jtxfSaldoInicial,  19, 36, 124, SwingConstants.RIGHT);
        configurarCampoDetalhe(jtxfDebitos,      155, 36, 121, SwingConstants.RIGHT);
        configurarCampoDetalhe(jtxfCreditos,     290, 36, 119, SwingConstants.RIGHT);
        configurarCampoDetalhe(jtxfSaldoFinal,   419, 36, 145, SwingConstants.RIGHT);

        jPanel1.add(jlblSaldoInicial);
        jPanel1.add(jtxfSaldoInicial);
        jPanel1.add(jlblDebitos);
        jPanel1.add(jtxfDebitos);
        jPanel1.add(jlblCreditos);
        jPanel1.add(jtxfCreditos);
        jPanel1.add(jlblSaldoFinal);
        jPanel1.add(jtxfSaldoFinal);

        // Botão Voltar (F4)
        jbtnVoltar.setBounds(new Rectangle(612, 217, 92, 26));
        jbtnVoltar.setText("Voltar F4");
        jbtnVoltar.setFont(fonteLabel);
        jbtnVoltar.setMargin(margemMin);
        jbtnVoltar.setFocusable(false);

        // ===== Grade de Lançamentos da Conta =====
        m_data = new ConsultarContasTableData();
        m_title = new JLabel(m_data.getTitle(), SwingConstants.LEFT);

        m_table = new JTable(m_data);
        m_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        m_table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        m_table.setRowHeight(20);
        configurarColunasTabela();

        JTableHeader header = m_table.getTableHeader();
        header.setReorderingAllowed(false);

        m_table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int sel = m_table.getSelectedRow();
                if (sel >= 0 && sel < m_data.getRowCount()) {
                    intPosicao = sel;
                    exibirRegistro(intPosicao);
                }
            }
        });

        jscrollpps.setBorder(BorderFactory.createLineBorder(Color.black));
        jscrollpps.setBounds(new Rectangle(14, 274, 700, 178));
        jscrollpps.setViewportView(m_table);
        jscrollpps.getViewport().setBackground(m_table.getBackground());

        // Adiciona tudo ao painel
        add(jPanel2);
        add(jlblF2);
        add(jbtnPlanoDeContas);
        add(jlblClave);
        add(jtxfClave);
        add(jlblData);
        add(jtxfData);
        add(jlblCNPF);
        add(jtxfCNPF);
        add(jlblSaldoAcumulado);
        add(jtxfSaldoAcumulado);
        add(jlblDebito);
        add(jtxfCodRedDebito);
        add(jtxfCodContabilDebito);
        add(jtxfNomeContaDebito);
        add(jtxfValorDebito);
        add(jlblCredito);
        add(jtxfCodRedCredito);
        add(jtxfCodContabilCredito);
        add(jtxfNomeContaCredito);
        add(jtxfValorCredito);
        add(jlblHistorico);
        add(jtxfCodigoHistorico);
        add(jtxfTextoHistorico);
        add(jtxfComplementoHistorico);
        add(jPanel1);
        add(jbtnVoltar);
        add(jscrollpps);

        // Listeners
        jbtnVoltar.addActionListener(e -> voltar());
        jbtnPlanoDeContas.addActionListener(e -> planoDeContas());
        jbtnConsultar.addActionListener(e -> consultar());
        jbtnInicio.addActionListener(e -> inicio());
        jbtnAnterior.addActionListener(e -> anterior());
        jbtnSeguinte.addActionListener(e -> seguinte());
        jbtnFim.addActionListener(e -> fim());
    }

    private void configurarCampoDetalhe(JTextField campo, int x, int y, int largura, int alinhamento) {
        campo.setText("");
        campo.setBounds(new Rectangle(x, y, largura, 21));
        campo.setEditable(false);
        campo.setFocusable(false);
        campo.setBackground(Color.white);
        campo.setHorizontalAlignment(alinhamento);
    }

    private void configurarColunasTabela() {
        DefaultTableCellRenderer renderMoeda = new DefaultTableCellRenderer() {
            @Override
            protected void setValue(Object value) {
                if (value instanceof BigDecimal bd) {
                    setText(formatarMoedaBR(bd));
                } else if (value instanceof Number n) {
                    setText(formatarMoedaBR(BigDecimal.valueOf(n.doubleValue())));
                } else {
                    super.setValue(value);
                }
            }
        };
        renderMoeda.setHorizontalAlignment(SwingConstants.RIGHT);

        for (int k = 0; k < m_data.getColumnCount(); k++) {
            TableColumn col = m_table.getColumnModel().getColumn(k);
            col.setPreferredWidth(ConsultarContasTableData.m_columns[k].m_width);
            if (k == 4 || k == 5 || k == 6) {
                col.setCellRenderer(renderMoeda);
            } else {
                DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
                renderer.setHorizontalAlignment(ConsultarContasTableData.m_columns[k].m_alignment);
                col.setCellRenderer(renderer);
            }
        }
    }

    private void preencherPeriodoVigente() {
        String ini = uParamVar.obterDataInicial();
        String fim = uParamVar.obterDataFinal();
        if (ini != null && !ini.isBlank()) {
            jtxfDataInicial.setText(ValidadorData.formatarParaExibicao(ini));
        }
        if (fim != null && !fim.isBlank()) {
            jtxfDataFinal.setText(ValidadorData.formatarParaExibicao(fim));
        }
    }

    // ==================== Ações ====================

    public void planoDeContas() {
        Window janela = SwingUtilities.getWindowAncestor(this);
        if (janela instanceof JDialog dlg) {
            new MostrarPlanoDeContasGui(dlg, "Mostrar Plano de Contas", "Versao JDialog");
        } else if (janela instanceof Frame fr) {
            new MostrarPlanoDeContasGui(fr, "Mostrar Plano de Contas", "Versao JDialog");
        } else {
            new MostrarPlanoDeContasGui();
        }
    }

    public void voltar() {
        if (acaoVoltar != null) {
            acaoVoltar.run();
        } else {
            Window janela = SwingUtilities.getWindowAncestor(this);
            if (janela instanceof Dialog d) {
                d.dispose();
            } else if (janela != null) {
                janela.dispose();
            }
        }
    }

    public void focalizarContaAconsultar() {
        jtxfContaAconsultar.requestFocusInWindow();
    }

    /**
     * F5: Valida a conta analítica (por código reduzido ou código contábil) e o período,
     * apura os saldos (BigDecimal) e carrega os lançamentos na tabela.
     */
    public void consultar() {
        limparDetalhes();
        limparTotais();

        String entradaConta = jtxfContaAconsultar.getText().trim();
        if (entradaConta.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Digite o Código Reduzido ou o Código Contábil da conta analítica a consultar.",
                    "Consultar Contas",
                    JOptionPane.WARNING_MESSAGE);
            focalizarContaAconsultar();
            return;
        }

        if (!entradaConta.matches("[0-9.]+")) {
            JOptionPane.showMessageDialog(
                    this,
                    "O Código da Conta só pode conter dígitos (0 a 9) e o ponto (.).",
                    "Código Inválido",
                    JOptionPane.ERROR_MESSAGE);
            focalizarContaAconsultar();
            return;
        }

        PlanoContasDados conta;
        if (entradaConta.contains(".")) {
            String mascara = uParamVar.obterMascara();
            if (!UPlanoContas.validarCodigoComMascara(entradaConta, mascara)) {
                List<String> errosMasc = UPlanoContas.obterErrosCodigoComMascara(entradaConta, mascara, null);
                String msgErro = errosMasc.isEmpty()
                        ? uParamVar.textoDeErro(12)
                        : String.join("\n", errosMasc);
                JOptionPane.showMessageDialog(
                        this,
                        msgErro,
                        "Código Contábil Inválido",
                        JOptionPane.ERROR_MESSAGE);
                focalizarContaAconsultar();
                return;
            }
            conta = uLancamentos.buscarContaPorCodigoClassificacao(entradaConta);
            if (conta == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Código Contábil '" + entradaConta + "' não encontrado no Plano de Contas.",
                        "Conta Não Encontrada",
                        JOptionPane.ERROR_MESSAGE);
                focalizarContaAconsultar();
                return;
            }
        } else {
            int codRed;
            try {
                codRed = Integer.parseInt(entradaConta);
                if (codRed <= 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Informe um Código Reduzido inteiro maior que zero.",
                        "Código Inválido",
                        JOptionPane.ERROR_MESSAGE);
                focalizarContaAconsultar();
                return;
            }
            conta = uLancamentos.buscarContaPorCodigoReduzido(codRed);
            if (conta == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Código Reduzido " + codRed + " não encontrado no Plano de Contas.",
                        "Conta Não Encontrada",
                        JOptionPane.ERROR_MESSAGE);
                focalizarContaAconsultar();
                return;
            }
        }

        if (!"A".equalsIgnoreCase(conta.getTIPODECONTA())) {
            JOptionPane.showMessageDialog(
                    this,
                    "A conta " + conta.getCODIGODECLASSIFICACAO() + " (" + conta.getNOMEDACONTA()
                            + ") é do tipo '" + conta.getTIPODECONTA()
                            + "'.\nSomente contas Analíticas ('A') podem ser consultadas em Lançamentos.",
                    "Conta Não Analítica",
                    JOptionPane.WARNING_MESSAGE);
            focalizarContaAconsultar();
            return;
        }

        codRedContaConsultada = conta.getCODIGOREDUZIDO().intValue();
        jtxfContaAconsultar.setText(String.valueOf(codRedContaConsultada));

        // Valida datas via ValidadorData (aceita ddmmaa, ddmmaaaa, aaaammdd, dd/mm/aaaa)
        String dataIni = ValidadorData.validarEConverterComPopup(this, jtxfDataInicial.getText(), "Data Inicial");
        if (dataIni == null) {
            jtxfDataInicial.requestFocusInWindow();
            return;
        }
        String dataFim = ValidadorData.validarEConverterComPopup(this, jtxfDataFinal.getText(), "Data Final");
        if (dataFim == null) {
            jtxfDataFinal.requestFocusInWindow();
            return;
        }
        if (!ValidadorData.isPeriodoValido(dataIni, dataFim)) {
            JOptionPane.showMessageDialog(
                    this,
                    "A Data Inicial não pode ser posterior à Data Final.",
                    "Período Inválido",
                    JOptionPane.ERROR_MESSAGE);
            jtxfDataInicial.requestFocusInWindow();
            return;
        }

        jtxfDataInicial.setText(ValidadorData.formatarParaExibicao(dataIni));
        jtxfDataFinal.setText(ValidadorData.formatarParaExibicao(dataFim));

        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            BigDecimal debIni = somarBigDecimal(
                    "SELECT COALESCE(SUM(valordebito), 0) FROM lancamentos WHERE debitoreduzido = ? AND datalancam < ?",
                    codRedContaConsultada, dataIni);
            BigDecimal credIni = somarBigDecimal(
                    "SELECT COALESCE(SUM(valorcredito), 0) FROM lancamentos WHERE creditoreduzido = ? AND datalancam < ?",
                    codRedContaConsultada, dataIni);
            BigDecimal saldoInicial = debIni.subtract(credIni).setScale(2, RoundingMode.HALF_UP);

            BigDecimal debMov = somarBigDecimal(
                    "SELECT COALESCE(SUM(valordebito), 0) FROM lancamentos WHERE debitoreduzido = ? AND datalancam >= ? AND datalancam <= ?",
                    codRedContaConsultada, dataIni, dataFim);
            BigDecimal credMov = somarBigDecimal(
                    "SELECT COALESCE(SUM(valorcredito), 0) FROM lancamentos WHERE creditoreduzido = ? AND datalancam >= ? AND datalancam <= ?",
                    codRedContaConsultada, dataIni, dataFim);
            BigDecimal saldoFinal = saldoInicial.add(debMov).subtract(credMov).setScale(2, RoundingMode.HALF_UP);

            jtxfSaldoInicial.setText(formatarMoedaBR(saldoInicial));
            jtxfDebitos.setText(formatarMoedaBR(debMov));
            jtxfCreditos.setText(formatarMoedaBR(credMov));
            jtxfSaldoFinal.setText(formatarMoedaBR(saldoFinal));

            m_data.carregarMovimentosConta(codRedContaConsultada, dataIni, dataFim, saldoInicial);
            m_title.setText(m_data.getTitle());

            if (m_data.getRowCount() > 0) {
                inicio();
            } else {
                intPosicao = 0;
                limparDetalhes();
                JOptionPane.showMessageDialog(
                        this,
                        "Nenhum lançamento encontrado para a conta "
                                + conta.getCODIGODECLASSIFICACAO() + " - " + conta.getNOMEDACONTA()
                                + " no período de " + ValidadorData.formatarParaExibicao(dataIni)
                                + " a " + ValidadorData.formatarParaExibicao(dataFim) + ".",
                        "Consultar Contas",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao consultar lançamentos da conta no banco H2:\n" + ex.getMessage(),
                    "Erro de Consulta",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
        }
    }

    private BigDecimal somarBigDecimal(String sql, Object... parametros) throws SQLException {
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2.");
            }
            conn.setReadOnly(true);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                for (int i = 0; i < parametros.length; i++) {
                    Object p = parametros[i];
                    if (p instanceof Integer val) {
                        ps.setInt(i + 1, val);
                    } else if (p instanceof Long val) {
                        ps.setLong(i + 1, val);
                    } else {
                        ps.setString(i + 1, p == null ? "" : p.toString());
                    }
                }
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        BigDecimal bd = rs.getBigDecimal(1);
                        return bd == null ? ZERO_MOEDA : bd.setScale(2, RoundingMode.HALF_UP);
                    }
                }
            }
        }
        return ZERO_MOEDA;
    }

    // ==================== Navegação e Exibição ====================

    public void inicio() {
        selecionarLinha(0);
    }

    public void anterior() {
        selecionarLinha(intPosicao - 1);
    }

    public void seguinte() {
        selecionarLinha(intPosicao + 1);
    }

    public void fim() {
        selecionarLinha(m_data.getRowCount() - 1);
    }

    private void selecionarLinha(int novaPosicao) {
        int total = m_data.getRowCount();
        if (total <= 0) {
            intPosicao = 0;
            limparDetalhes();
            return;
        }
        intPosicao = Math.max(0, Math.min(novaPosicao, total - 1));
        m_table.setRowSelectionInterval(intPosicao, intPosicao);
        m_table.scrollRectToVisible(m_table.getCellRect(intPosicao, 0, true));
        exibirRegistro(intPosicao);
    }

    private void exibirRegistro(int indice) {
        ConsultarContasData p = m_data.getPosicaoAt(indice);
        if (p == null) {
            limparDetalhes();
            return;
        }
        jtxfClave.setText(String.valueOf(p.getCLAVE()));
        jtxfData.setText(ValidadorData.formatarParaExibicao(p.getDATALANCAM()));
        jtxfCNPF.setText(String.valueOf(p.getNAOPRIMEIRAFORMULA()));
        jtxfSaldoAcumulado.setText(formatarMoedaBR(p.getSaldoBD()));

        jtxfCodRedDebito.setText(String.valueOf(p.getDEBITOREDUZIDO()));
        jtxfCodContabilDebito.setText(p.getDEBITOLONGO());
        jtxfNomeContaDebito.setText(p.getNOMECONTADEBITO());
        jtxfValorDebito.setText(formatarMoedaBR(p.getValorDebitoBD()));

        jtxfCodRedCredito.setText(String.valueOf(p.getCREDITOREDUZIDO()));
        jtxfCodContabilCredito.setText(p.getCREDITOLONGO());
        jtxfNomeContaCredito.setText(p.getNOMECONTACREDITO());
        jtxfValorCredito.setText(formatarMoedaBR(p.getValorCreditoBD()));

        jtxfCodigoHistorico.setText(String.valueOf(p.getCODIGOHISTORICO()));
        jtxfTextoHistorico.setText(p.getTEXTOCODIGOHISTORIO());
        jtxfComplementoHistorico.setText(p.getCOMPLEMENTO());

        iluminarContaConsultada();
    }

    public void iluminarContaConsultada() {
        String codAlvo = String.valueOf(codRedContaConsultada);

        Color corDeb = codRedContaConsultada > 0 && jtxfCodRedDebito.getText().trim().equals(codAlvo)
                ? Color.yellow : Color.white;
        jtxfCodRedDebito.setBackground(corDeb);
        jtxfCodContabilDebito.setBackground(corDeb);
        jtxfNomeContaDebito.setBackground(corDeb);
        jtxfValorDebito.setBackground(corDeb);

        Color corCred = codRedContaConsultada > 0 && jtxfCodRedCredito.getText().trim().equals(codAlvo)
                ? Color.yellow : Color.white;
        jtxfCodRedCredito.setBackground(corCred);
        jtxfCodContabilCredito.setBackground(corCred);
        jtxfNomeContaCredito.setBackground(corCred);
        jtxfValorCredito.setBackground(corCred);
    }

    private void limparDetalhes() {
        jtxfClave.setText("");
        jtxfData.setText("");
        jtxfCNPF.setText("");
        jtxfSaldoAcumulado.setText("");
        jtxfCodRedDebito.setText("");
        jtxfCodContabilDebito.setText("");
        jtxfNomeContaDebito.setText("");
        jtxfValorDebito.setText("");
        jtxfCodRedCredito.setText("");
        jtxfCodContabilCredito.setText("");
        jtxfNomeContaCredito.setText("");
        jtxfValorCredito.setText("");
        jtxfCodigoHistorico.setText("");
        jtxfTextoHistorico.setText("");
        jtxfComplementoHistorico.setText("");

        jtxfCodRedDebito.setBackground(Color.white);
        jtxfCodContabilDebito.setBackground(Color.white);
        jtxfNomeContaDebito.setBackground(Color.white);
        jtxfValorDebito.setBackground(Color.white);
        jtxfCodRedCredito.setBackground(Color.white);
        jtxfCodContabilCredito.setBackground(Color.white);
        jtxfNomeContaCredito.setBackground(Color.white);
        jtxfValorCredito.setBackground(Color.white);
    }

    private void limparTotais() {
        jtxfSaldoInicial.setText("");
        jtxfDebitos.setText("");
        jtxfCreditos.setText("");
        jtxfSaldoFinal.setText("");
    }

    private static String formatarMoedaBR(BigDecimal valor) {
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols(Locale.forLanguageTag("pt-BR"));
        simbolos.setDecimalSeparator(',');
        simbolos.setGroupingSeparator('.');
        DecimalFormat df = new DecimalFormat("#,##0.00", simbolos);
        BigDecimal bd = (valor == null ? ZERO_MOEDA : valor).setScale(2, RoundingMode.HALF_UP);
        return df.format(bd);
    }
}
