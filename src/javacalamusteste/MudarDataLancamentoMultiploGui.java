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
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyEvent;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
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
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

/**
 * Etapa 13 — Alteração de Data em lote de Lançamento Múltiplo (Java 17 + H2 + Swing puro, sem .form).
 * Aceita digitação em aaaammdd (8 dígitos) ou ddmmaa (6 dígitos), normalizando internamente via
 * ValidadorData para aaaammdd (20aammdd, entre 20000101 e 20991231) e validando o período contábil
 * vigente em parametrosvariaveis.
 */
public class MudarDataLancamentoMultiploGui extends JDialog {

    private static final BigDecimal ZERO = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    private static final int ANO_MINIMO_EXERCICIO = 2000;
    private static final int ANO_MAXIMO_EXERCICIO = 2099;

    private final long cnpf;
    private String periodoInicio = "";
    private String periodoFim = "";

    private final List<LancamentosDados> partidasAtuais = new ArrayList<>();
    private final PartidasTableModel tableModel = new PartidasTableModel();
    private final JTable tabelaPartidas = new JTable(tableModel);

    private final JTextField txtCnpf = new JTextField(8);
    private final JTextField txtDataAtual = new JTextField(8);
    private final JTextField txtNovaData = new JTextField(8);
    private final JLabel lblPreviewNovaData = new JLabel(" ");
    private final JLabel lblPeriodoExercicio = new JLabel(" ");
    private final JLabel lblResumoLote = new JLabel(" ");

    private final JButton btnAlterarData = new JButton("Alterar Data do Lote  (F8)");
    private final JButton btnVoltar = new JButton("Voltar  (F4 / ESC)");

    private boolean atualizacaoInterna = false;

    public record ResultadoAlteracaoData(long cnpf, String dataAnteriorAAAAMMDD, String novaDataAAAAMMDD, int registrosAtualizados) {
    }

    // ==================== Construtores Compatíveis ====================

    public MudarDataLancamentoMultiploGui(Frame f, String title, String message, String strVelhaData, long lngCNPF) {
        this(f, title, message, null, strVelhaData, lngCNPF, "", "");
    }

    public MudarDataLancamentoMultiploGui(
            Frame f, String title, String message, Connection con,
            String strVelhaData, long lngCNPF,
            String strPeriodoContabilInicio, String strPeriodoContabilFim) {
        super(f, title != null && !title.isBlank() ? title : "Alterar Data de Lançamento Múltiplo", true);
        this.cnpf = lngCNPF;
        this.periodoInicio = URelatorioHtml.limpar(strPeriodoContabilInicio);
        this.periodoFim = URelatorioHtml.limpar(strPeriodoContabilFim);
        inicializarDialogo(true);
    }

    public MudarDataLancamentoMultiploGui(
            JDialog f, String title, String message, Connection con,
            String strVelhaData, long lngCNPF,
            String strPeriodoContabilInicio, String strPeriodoContabilFim) {
        super(f, title != null && !title.isBlank() ? title : "Alterar Data de Lançamento Múltiplo", true);
        this.cnpf = lngCNPF;
        this.periodoInicio = URelatorioHtml.limpar(strPeriodoContabilInicio);
        this.periodoFim = URelatorioHtml.limpar(strPeriodoContabilFim);
        inicializarDialogo(true);
    }

    MudarDataLancamentoMultiploGui(Frame f, long lngCNPF, boolean exibir) {
        super(f, "Alterar Data de Lançamento Múltiplo", true);
        this.cnpf = lngCNPF;
        inicializarDialogo(exibir);
    }

    private void inicializarDialogo(boolean exibir) {
        montarInterface();
        configurarFiltroNovaData();
        configurarEventosEAtalhos();
        carregarDadosDoBanco();
        if (exibir) {
            setVisible(true);
        }
    }

    private void montarInterface() {
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // Cabeçalho
        JPanel topo = new JPanel(new BorderLayout(0, 4));
        topo.setBackground(new Color(28, 56, 92));
        topo.setBorder(new EmptyBorder(12, 16, 12, 16));
        JLabel lblTitulo = new JLabel("Alterar Data de Lançamento Múltiplo (Lote Completo)");
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        JLabel lblSub = new JLabel(
                "Informe a nova data em aaaammdd (8 dígitos) ou ddmmaa (6 dígitos), dentro do exercício vigente.");
        lblSub.setFont(new Font("Dialog", Font.PLAIN, 11));
        lblSub.setForeground(new Color(210, 226, 245));
        topo.add(lblTitulo, BorderLayout.NORTH);
        topo.add(lblSub, BorderLayout.SOUTH);
        add(topo, BorderLayout.NORTH);

        // Centro
        JPanel centro = new JPanel(new BorderLayout(8, 8));
        centro.setBorder(new EmptyBorder(8, 14, 4, 14));

        JPanel pnlCampos = new JPanel(new GridBagLayout());
        pnlCampos.setBorder(new CompoundBorder(
                new TitledBorder(" Dados do Lote e Nova Data "),
                new EmptyBorder(8, 10, 8, 10)
        ));

        Font fonteMono = new Font(Font.MONOSPACED, Font.BOLD, 13);
        URelatorioHtml.configurarCampoTexto(txtCnpf, 8, fonteMono);
        txtCnpf.setEditable(false);
        txtCnpf.setBackground(new Color(238, 242, 247));

        URelatorioHtml.configurarCampoTexto(txtDataAtual, 8, fonteMono);
        txtDataAtual.setEditable(false);
        txtDataAtual.setBackground(new Color(238, 242, 247));

        URelatorioHtml.configurarCampoTexto(txtNovaData, 8, new Font(Font.MONOSPACED, Font.PLAIN, 14));
        txtNovaData.setEditable(true);
        txtNovaData.setEnabled(true);
        txtNovaData.setToolTipText("Digite aaaammdd (ex.: 20261225) ou ddmmaa (ex.: 251226)");

        GridBagConstraints g = new GridBagConstraints();
        g.anchor = GridBagConstraints.WEST;
        g.insets = new Insets(4, 4, 4, 10);

        g.gridx = 0; g.gridy = 0; pnlCampos.add(new JLabel("CNPF:"), g);
        g.gridx = 1; pnlCampos.add(txtCnpf, g);
        g.gridx = 2; pnlCampos.add(new JLabel("Data Atual (aaaammdd):"), g);
        g.gridx = 3; pnlCampos.add(txtDataAtual, g);

        g.gridx = 0; g.gridy = 1; pnlCampos.add(new JLabel("Nova Data *:"), g);
        g.gridx = 1; pnlCampos.add(txtNovaData, g);
        g.gridx = 2; g.gridwidth = 2; g.weightx = 1.0; g.fill = GridBagConstraints.HORIZONTAL;
        lblPreviewNovaData.setFont(new Font("Dialog", Font.ITALIC, 11));
        pnlCampos.add(lblPreviewNovaData, g);

        g.gridx = 0; g.gridy = 2; g.gridwidth = 4;
        lblPeriodoExercicio.setFont(new Font("Dialog", Font.BOLD, 11));
        lblPeriodoExercicio.setForeground(new Color(28, 72, 120));
        pnlCampos.add(lblPeriodoExercicio, g);

        g.gridy = 3;
        lblResumoLote.setFont(new Font("Dialog", Font.PLAIN, 11));
        pnlCampos.add(lblResumoLote, g);

        centro.add(pnlCampos, BorderLayout.NORTH);

        tabelaPartidas.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tabelaPartidas.setRowHeight(22);
        tabelaPartidas.setFillsViewportHeight(true);
        ajustarLargurasTabela();

        JScrollPane scroll = new JScrollPane(tabelaPartidas);
        scroll.setBorder(BorderFactory.createTitledBorder(" Partidas que terão a data atualizada "));
        scroll.setPreferredSize(new Dimension(820, 240));
        centro.add(scroll, BorderLayout.CENTER);

        add(centro, BorderLayout.CENTER);

        // Rodapé
        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 10));
        rodape.setBorder(new EmptyBorder(0, 10, 6, 10));
        btnAlterarData.setFont(new Font("Dialog", Font.BOLD, 12));
        btnVoltar.setFocusable(false);

        rodape.add(btnAlterarData);
        rodape.add(btnVoltar);
        add(rodape, BorderLayout.SOUTH);

        pack();
        int larg = Math.max(getWidth() + 20, 860);
        int alt = Math.max(getHeight() + 16, 480);
        setSize(larg, alt);
        setMinimumSize(new Dimension(740, 440));
        setLocationRelativeTo(getOwner());
    }

    private void ajustarLargurasTabela() {
        int[] larguras = {65, 85, 65, 175, 65, 175, 100, 100, 200};
        for (int i = 0; i < larguras.length && i < tabelaPartidas.getColumnCount(); i++) {
            tabelaPartidas.getColumnModel().getColumn(i).setPreferredWidth(larguras[i]);
        }
    }

    private void configurarFiltroNovaData() {
        ((AbstractDocument) txtNovaData.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String text, AttributeSet attr)
                    throws BadLocationException {
                if (text == null) {
                    return;
                }
                if (atualizacaoInterna) {
                    super.insertString(fb, offset, text, attr);
                    return;
                }
                String digitos = extrairDigitos(text);
                int disp = 8 - fb.getDocument().getLength();
                if (disp <= 0 || digitos.isEmpty()) {
                    return;
                }
                if (digitos.length() > disp) {
                    digitos = digitos.substring(0, disp);
                }
                super.insertString(fb, offset, digitos, attr);
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                    throws BadLocationException {
                if (text == null) {
                    super.replace(fb, offset, length, null, attrs);
                    return;
                }
                if (atualizacaoInterna) {
                    super.replace(fb, offset, length, text, attrs);
                    return;
                }
                String digitos = extrairDigitos(text);
                int disp = 8 - (fb.getDocument().getLength() - length);
                if (disp <= 0) {
                    if (length > 0 && digitos.isEmpty()) {
                        super.replace(fb, offset, length, "", attrs);
                    }
                    return;
                }
                if (digitos.length() > disp) {
                    digitos = digitos.substring(0, disp);
                }
                super.replace(fb, offset, length, digitos, attrs);
            }
        });
    }

    private static String extrairDigitos(String s) {
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private void definirTextoInterno(JTextField campo, String valor) {
        atualizacaoInterna = true;
        try {
            campo.setText(valor == null ? "" : valor);
        } finally {
            atualizacaoInterna = false;
        }
    }

    private void configurarEventosEAtalhos() {
        txtNovaData.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                normalizarNovaDataNaTela();
            }
        });

        btnAlterarData.addActionListener(e -> acaoAlterarData());
        btnVoltar.addActionListener(e -> dispose());

        registrarAtalho(KeyEvent.VK_F4, "voltarF4", this::dispose);
        registrarAtalho(KeyEvent.VK_ESCAPE, "voltarEsc", this::dispose);
        registrarAtalho(KeyEvent.VK_F8, "alterarF8", this::acaoAlterarData);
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

    private void normalizarNovaDataNaTela() {
        String bruto = txtNovaData.getText().trim();
        if (bruto.isEmpty()) {
            lblPreviewNovaData.setText(" ");
            return;
        }
        String norm = normalizarData2000a2099(bruto);
        if (norm != null) {
            definirTextoInterno(txtNovaData, norm);
            lblPreviewNovaData.setForeground(new Color(18, 120, 48));
            lblPreviewNovaData.setText("Válida: " + norm + " (" + ValidadorData.formatarParaExibicao(norm) + ")");
        } else {
            lblPreviewNovaData.setForeground(new Color(180, 35, 35));
            lblPreviewNovaData.setText("Data inválida (use aaaammdd ou ddmmaa entre 20000101 e 20991231)");
        }
    }

    private void carregarDadosDoBanco() {
        txtCnpf.setText(String.valueOf(cnpf));

        // Carrega sempre o período vigente em parametrosvariaveis
        UParamVar uParamVar = new UParamVar();
        ParamVarData pv = uParamVar.buscarParametrosVariaveis();
        if (pv != null) {
            periodoInicio = URelatorioHtml.limpar(pv.getPERIODOCONTABILINICIO());
            periodoFim = URelatorioHtml.limpar(pv.getPERIODOCONTABILFIM());
        }
        lblPeriodoExercicio.setText("Exercício vigente (parametrosvariaveis): "
                + periodoInicio + " (" + ValidadorData.formatarParaExibicao(periodoInicio) + ") a "
                + periodoFim + " (" + ValidadorData.formatarParaExibicao(periodoFim) + ")");

        partidasAtuais.clear();
        try {
            partidasAtuais.addAll(ExcluirLancamentoMultiploGui.carregarPartidasPorCnpf(cnpf));
            tableModel.setLinhas(partidasAtuais);

            BigDecimal somaDeb = ZERO;
            BigDecimal somaCred = ZERO;
            for (LancamentosDados d : partidasAtuais) {
                somaDeb = somaDeb.add(d.getValordebito()).setScale(2, RoundingMode.HALF_UP);
                somaCred = somaCred.add(d.getValorcredito()).setScale(2, RoundingMode.HALF_UP);
            }

            if (!partidasAtuais.isEmpty()) {
                txtDataAtual.setText(partidasAtuais.get(0).getDatalancam());
                lblResumoLote.setText("Partidas no lote: " + partidasAtuais.size()
                        + "  |  Soma Débitos: R$ " + URelatorioHtml.formatarMoeda(somaDeb)
                        + "  |  Soma Créditos: R$ " + URelatorioHtml.formatarMoeda(somaCred));
                btnAlterarData.setEnabled(true);
            } else {
                txtDataAtual.setText("");
                lblResumoLote.setText("Nenhuma partida encontrada para o CNPF " + cnpf + ".");
                btnAlterarData.setEnabled(false);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar Lançamento Múltiplo:\n" + ex.getMessage(),
                    "Erro de Leitura",
                    JOptionPane.ERROR_MESSAGE
            );
            btnAlterarData.setEnabled(false);
        }
    }

    private void acaoAlterarData() {
        normalizarNovaDataNaTela();
        String novaDataInput = txtNovaData.getText().trim();

        try {
            ResultadoAlteracaoData res = alterarDataLote(cnpf, novaDataInput);
            carregarDadosDoBanco();
            definirTextoInterno(txtNovaData, res.novaDataAAAAMMDD());
            normalizarNovaDataNaTela();

            JOptionPane.showMessageDialog(
                    this,
                    "Data do Lançamento Múltiplo CNPF " + res.cnpf() + " alterada com sucesso!\n\n"
                    + "• Data anterior: " + res.dataAnteriorAAAAMMDD()
                    + " (" + ValidadorData.formatarParaExibicao(res.dataAnteriorAAAAMMDD()) + ")\n"
                    + "• Nova data:     " + res.novaDataAAAAMMDD()
                    + " (" + ValidadorData.formatarParaExibicao(res.novaDataAAAAMMDD()) + ")\n"
                    + "• Partidas atualizadas: " + res.registrosAtualizados(),
                    "Data Alterada",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Validação da Nova Data",
                    JOptionPane.WARNING_MESSAGE
            );
            txtNovaData.requestFocusInWindow();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao atualizar a data no banco H2:\n" + ex.getMessage(),
                    "Erro de Banco de Dados",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ==================== Normalização e Persistência Transacional (H2) ====================

    /**
     * Normaliza entrada (aaaammdd ou ddmmaa) para aaaammdd estritamente no intervalo 20000101..20991231.
     */
    public static String normalizarData2000a2099(String dataInput) {
        if (dataInput == null || dataInput.isBlank()) {
            return null;
        }
        String norm = ValidadorData.paraAAAAMMDD(dataInput.trim());
        if (norm == null || norm.length() != 8) {
            return null;
        }
        int ano = Integer.parseInt(norm.substring(0, 4));
        if (ano < ANO_MINIMO_EXERCICIO || ano > ANO_MAXIMO_EXERCICIO) {
            return null;
        }
        return norm;
    }

    /**
     * Valida a nova data contra 20000101..20991231 e contra [periodocontabilinicio, periodocontabilfim]
     * de parametrosvariaveis e atualiza todas as partidas do CNPF em uma única transação H2.
     */
    public static ResultadoAlteracaoData alterarDataLote(long cnpf, String novaDataInput) throws SQLException {
        if (cnpf <= 0L) {
            throw new IllegalArgumentException("Código CNPF inválido: " + cnpf);
        }

        String novaData = normalizarData2000a2099(novaDataInput);
        if (novaData == null) {
            throw new IllegalArgumentException(
                    "Nova Data inválida ('" + URelatorioHtml.limpar(novaDataInput) + "').\n"
                    + "Informe no formato aaaammdd (8 dígitos) ou ddmmaa (6 dígitos), entre 20000101 e 20991231.");
        }

        UParamVar uParamVar = new UParamVar();
        ParamVarData pv = uParamVar.buscarParametrosVariaveis();
        if (pv != null) {
            String ini = URelatorioHtml.limpar(pv.getPERIODOCONTABILINICIO());
            String fim = URelatorioHtml.limpar(pv.getPERIODOCONTABILFIM());
            if (!ini.isEmpty() && !fim.isEmpty()
                    && !ValidadorData.isDataDentroDoPeriodo(novaData, ini, fim)) {
                throw new IllegalArgumentException(
                        "A nova data " + novaData + " (" + ValidadorData.formatarParaExibicao(novaData)
                        + ") está fora do período contábil vigente em parametrosvariaveis ("
                        + ini + " a " + fim + ").");
            }
        }

        List<LancamentosDados> existentes = ExcluirLancamentoMultiploGui.carregarPartidasPorCnpf(cnpf);
        if (existentes.isEmpty()) {
            throw new IllegalStateException("Nenhuma partida encontrada em lancamentos para o CNPF " + cnpf + ".");
        }
        String dataAnterior = existentes.get(0).getDatalancam();

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2.");
            }
            boolean autoCommitAnterior = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(
                    "UPDATE lancamentos SET datalancam = ? WHERE naoprimeiraformula = ?")) {
                ps.setString(1, novaData);
                ps.setLong(2, cnpf);
                int atualizados = ps.executeUpdate();
                conn.commit();
                return new ResultadoAlteracaoData(cnpf, dataAnterior, novaData, atualizados);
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
