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
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
 * Etapa 13 — Criação de Lançamento Múltiplo a partir de Molde (Java 17 + H2 + Swing puro, sem .form).
 *
 * Regras:
 * - Exige nova data em aaaammdd (8 dígitos) ou ddmmaa (6 dígitos), normalizada via ValidadorData
 *   para aaaammdd (20aammdd, entre 20000101 e 20991231) e dentro do exercício em parametrosvariaveis.
 * - Permite ajustar os valores das partidas (vírgula ou ponto) e complementos, calculando
 *   Soma Débitos, Soma Créditos e Diferença em BigDecimal (exigindo Diferença == 0,00).
 * - Conferência obrigatória de duplicidade no mesmo ano/mês (aaaamm) antes de gravar:
 *   mesmas contas debitadas e creditadas e mesmos valores conta por conta (BigDecimal.compareTo == 0).
 */
public class MoldeLancamentoMultiploGui extends JDialog {

    private static final BigDecimal ZERO = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

    private final long cnpfOrigem;
    private final String novaDataInicial;
    private long novoCnpfGravado = -1L;

    private final MoldeTableModel tableModel = new MoldeTableModel();
    private final JTable tabelaPartidas = new JTable(tableModel);

    private final JTextField txtCnpfOrigem = new JTextField(8);
    private final JTextField txtDataOrigem = new JTextField(8);
    private final JTextField txtNovaData = new JTextField(8);
    private final JLabel lblPreviewNovaData = new JLabel(" ");
    private final JLabel lblPeriodoExercicio = new JLabel(" ");

    private final JTextField txtSomaDebitos = new JTextField(14);
    private final JTextField txtSomaCreditos = new JTextField(14);
    private final JTextField txtDiferenca = new JTextField(14);

    private final JButton btnGravarMolde = new JButton("Gravar Novo Lançamento Múltiplo  (F8)");
    private final JButton btnVoltar = new JButton("Voltar  (F4 / ESC)");

    private boolean atualizacaoInterna = false;

    public record PartidaMolde(
            int debitoreduzido,
            String debitolongo,
            String nomecontadebito,
            int creditoreduzido,
            String creditolongo,
            String nomecontacredito,
            BigDecimal valordebito,
            BigDecimal valorcredito,
            int codigohistorico,
            String textocodigohistorio,
            String complemento) {

        public boolean isDebito() {
            return debitoreduzido > 0;
        }

        public BigDecimal valorAtivo() {
            return isDebito() ? valordebito : valorcredito;
        }
    }

    public record AssinaturaContaValor(
            int debitoreduzido,
            int creditoreduzido,
            BigDecimal valordebito,
            BigDecimal valorcredito) implements Comparable<AssinaturaContaValor> {

        private static final Comparator<AssinaturaContaValor> COMP = Comparator
                .comparingInt(AssinaturaContaValor::debitoreduzido)
                .thenComparingInt(AssinaturaContaValor::creditoreduzido)
                .thenComparing(AssinaturaContaValor::valordebito)
                .thenComparing(AssinaturaContaValor::valorcredito);

        @Override
        public int compareTo(AssinaturaContaValor o) {
            return COMP.compare(this, o);
        }

        public boolean equivaleA(AssinaturaContaValor outro) {
            return this.debitoreduzido == outro.debitoreduzido
                    && this.creditoreduzido == outro.creditoreduzido
                    && this.valordebito.compareTo(outro.valordebito) == 0
                    && this.valorcredito.compareTo(outro.valorcredito) == 0;
        }
    }

    public record DuplicidadeEncontrada(
            long cnpfExistente,
            String dataExistenteAAAAMMDD,
            int quantidadePartidas,
            BigDecimal totalValor) {
    }

    public record ResultadoMolde(
            long novoCnpf,
            String novaDataAAAAMMDD,
            int quantidadePartidas,
            BigDecimal totalDebitos) {
    }

    // ==================== Construtores ====================

    public MoldeLancamentoMultiploGui(JDialog owner, String title, long cnpfOrigem) {
        this(owner, title, cnpfOrigem, "");
    }

    public MoldeLancamentoMultiploGui(JDialog owner, String title, long cnpfOrigem, String novaDataInicial) {
        super(owner, title != null && !title.isBlank() ? title : "Novo Lançamento Múltiplo (Molde)", true);
        this.cnpfOrigem = cnpfOrigem;
        this.novaDataInicial = URelatorioHtml.limpar(novaDataInicial);
        inicializarDialogo(true);
    }

    public MoldeLancamentoMultiploGui(Frame owner, String title, long cnpfOrigem) {
        this(owner, title, cnpfOrigem, "");
    }

    public MoldeLancamentoMultiploGui(Frame owner, String title, long cnpfOrigem, String novaDataInicial) {
        super(owner, title != null && !title.isBlank() ? title : "Novo Lançamento Múltiplo (Molde)", true);
        this.cnpfOrigem = cnpfOrigem;
        this.novaDataInicial = URelatorioHtml.limpar(novaDataInicial);
        inicializarDialogo(true);
    }

    MoldeLancamentoMultiploGui(Frame owner, long cnpfOrigem, String novaDataInicial, boolean exibir) {
        super(owner, "Novo Lançamento Múltiplo (Molde)", true);
        this.cnpfOrigem = cnpfOrigem;
        this.novaDataInicial = URelatorioHtml.limpar(novaDataInicial);
        inicializarDialogo(exibir);
    }

    MoldeLancamentoMultiploGui(Frame owner, long cnpfOrigem, boolean exibir) {
        this(owner, cnpfOrigem, "", exibir);
    }

    public long getNovoCnpfGravado() {
        return novoCnpfGravado;
    }

    private void inicializarDialogo(boolean exibir) {
        montarInterface();
        configurarFiltroNovaData();
        configurarEventosEAtalhos();
        carregarMoldeDoBanco();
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
        JLabel lblTitulo = new JLabel("Criar Lançamento Múltiplo a partir de Molde");
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        JLabel lblSub = new JLabel(
                "Informe a nova data (aaaammdd ou ddmmaa), ajuste os valores/complementos na grade e pressione F8 para gravar.");
        lblSub.setFont(new Font("Dialog", Font.PLAIN, 11));
        lblSub.setForeground(new Color(210, 226, 245));
        topo.add(lblTitulo, BorderLayout.NORTH);
        topo.add(lblSub, BorderLayout.SOUTH);
        add(topo, BorderLayout.NORTH);

        // Centro
        JPanel centro = new JPanel(new BorderLayout(8, 8));
        centro.setBorder(new EmptyBorder(8, 14, 4, 14));

        // Painel Superior de Dados
        JPanel pnlDados = new JPanel(new GridBagLayout());
        pnlDados.setBorder(new CompoundBorder(
                new TitledBorder(" Origem do Molde e Nova Data "),
                new EmptyBorder(8, 10, 8, 10)
        ));

        Font fonteMono = new Font(Font.MONOSPACED, Font.BOLD, 13);
        configurarCampoSomenteLeitura(txtCnpfOrigem, 8, fonteMono);
        configurarCampoSomenteLeitura(txtDataOrigem, 8, fonteMono);

        URelatorioHtml.configurarCampoTexto(txtNovaData, 8, new Font(Font.MONOSPACED, Font.PLAIN, 14));
        txtNovaData.setEditable(true);
        txtNovaData.setEnabled(true);
        txtNovaData.setBackground(Color.WHITE);
        txtNovaData.setToolTipText("Digite aaaammdd (ex.: 20261225) ou ddmmaa (ex.: 251226)");

        GridBagConstraints g = new GridBagConstraints();
        g.anchor = GridBagConstraints.WEST;
        g.insets = new Insets(4, 4, 4, 10);

        g.gridx = 0; g.gridy = 0; pnlDados.add(new JLabel("Molde CNPF:"), g);
        g.gridx = 1; pnlDados.add(txtCnpfOrigem, g);
        g.gridx = 2; pnlDados.add(new JLabel("Data do Molde:"), g);
        g.gridx = 3; pnlDados.add(txtDataOrigem, g);

        g.gridx = 0; g.gridy = 1; pnlDados.add(new JLabel("Nova Data *:"), g);
        g.gridx = 1; pnlDados.add(txtNovaData, g);
        g.gridx = 2; g.gridwidth = 2; g.weightx = 1.0; g.fill = GridBagConstraints.HORIZONTAL;
        lblPreviewNovaData.setFont(new Font("Dialog", Font.ITALIC, 11));
        pnlDados.add(lblPreviewNovaData, g);

        g.gridx = 0; g.gridy = 2; g.gridwidth = 4;
        lblPeriodoExercicio.setFont(new Font("Dialog", Font.BOLD, 11));
        lblPeriodoExercicio.setForeground(new Color(28, 72, 120));
        pnlDados.add(lblPeriodoExercicio, g);

        centro.add(pnlDados, BorderLayout.NORTH);

        // Grade Editável
        tabelaPartidas.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tabelaPartidas.setRowHeight(24);
        tabelaPartidas.setFillsViewportHeight(true);
        tabelaPartidas.putClientProperty("terminateEditOnFocusLost", Boolean.TRUE);
        ajustarLargurasTabela();
        tableModel.addTableModelListener(e -> atualizarTotalizadores());

        JScrollPane scroll = new JScrollPane(tabelaPartidas);
        scroll.setBorder(BorderFactory.createTitledBorder(
                " Partidas do Molde (edite as colunas 'Valor' e 'Complemento'; aceita vírgula ou ponto) "));
        scroll.setPreferredSize(new Dimension(880, 260));
        centro.add(scroll, BorderLayout.CENTER);

        // Painel de Totalizadores
        JPanel pnlTotais = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 6));
        pnlTotais.setBorder(new TitledBorder(" Totalizadores do Novo Lote (BigDecimal) "));
        configurarCampoSomenteLeitura(txtSomaDebitos, 14, fonteMono);
        configurarCampoSomenteLeitura(txtSomaCreditos, 14, fonteMono);
        configurarCampoSomenteLeitura(txtDiferenca, 14, fonteMono);

        pnlTotais.add(new JLabel("Soma Débitos:"));
        pnlTotais.add(txtSomaDebitos);
        pnlTotais.add(new JLabel("Soma Créditos:"));
        pnlTotais.add(txtSomaCreditos);
        pnlTotais.add(new JLabel("Diferença:"));
        pnlTotais.add(txtDiferenca);
        centro.add(pnlTotais, BorderLayout.SOUTH);

        add(centro, BorderLayout.CENTER);

        // Rodapé
        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 10));
        rodape.setBorder(new EmptyBorder(0, 10, 6, 10));
        btnGravarMolde.setFont(new Font("Dialog", Font.BOLD, 12));
        btnVoltar.setFocusable(false);

        rodape.add(btnGravarMolde);
        rodape.add(btnVoltar);
        add(rodape, BorderLayout.SOUTH);

        pack();
        int larg = Math.max(getWidth() + 20, 920);
        int alt = Math.max(getHeight() + 16, 540);
        setSize(larg, alt);
        setMinimumSize(new Dimension(800, 480));
        setLocationRelativeTo(getOwner());
    }

    private void configurarCampoSomenteLeitura(JTextField campo, int colunas, Font fonte) {
        URelatorioHtml.configurarCampoTexto(campo, colunas, fonte);
        campo.setEditable(false);
        campo.setBackground(new Color(238, 242, 247));
    }

    private void ajustarLargurasTabela() {
        int[] larguras = {35, 65, 165, 65, 165, 130, 175, 105};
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

        btnGravarMolde.addActionListener(e -> acaoGravar());
        btnVoltar.addActionListener(e -> dispose());

        registrarAtalho(KeyEvent.VK_F4, "voltarF4", this::dispose);
        registrarAtalho(KeyEvent.VK_ESCAPE, "voltarEsc", this::dispose);
        registrarAtalho(KeyEvent.VK_F8, "gravarF8", this::acaoGravar);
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
        String norm = MudarDataLancamentoMultiploGui.normalizarData2000a2099(bruto);
        if (norm != null) {
            definirTextoInterno(txtNovaData, norm);
            lblPreviewNovaData.setForeground(new Color(18, 120, 48));
            lblPreviewNovaData.setText("Válida: " + norm + " (" + ValidadorData.formatarParaExibicao(norm) + ")");
        } else {
            lblPreviewNovaData.setForeground(new Color(180, 35, 35));
            lblPreviewNovaData.setText("Data inválida (use aaaammdd ou ddmmaa entre 20000101 e 20991231)");
        }
    }

    private void carregarMoldeDoBanco() {
        txtCnpfOrigem.setText(String.valueOf(cnpfOrigem));

        UParamVar uParamVar = new UParamVar();
        ParamVarData pv = uParamVar.buscarParametrosVariaveis();
        if (pv != null) {
            String ini = URelatorioHtml.limpar(pv.getPERIODOCONTABILINICIO());
            String fim = URelatorioHtml.limpar(pv.getPERIODOCONTABILFIM());
            lblPeriodoExercicio.setText("Exercício vigente (parametrosvariaveis): "
                    + ini + " (" + ValidadorData.formatarParaExibicao(ini) + ") a "
                    + fim + " (" + ValidadorData.formatarParaExibicao(fim) + ")");
        }

        try {
            List<LancamentosDados> originais = ExcluirLancamentoMultiploGui.carregarPartidasPorCnpf(cnpfOrigem);
            if (originais.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Nenhuma partida encontrada para o Molde CNPF " + cnpfOrigem + ".",
                        "Molde Não Encontrado",
                        JOptionPane.WARNING_MESSAGE
                );
                btnGravarMolde.setEnabled(false);
                return;
            }

            txtDataOrigem.setText(originais.get(0).getDatalancam());
            String novaDataNorm = MudarDataLancamentoMultiploGui.normalizarData2000a2099(novaDataInicial);
            definirTextoInterno(txtNovaData, novaDataNorm != null ? novaDataNorm : "");
            txtNovaData.setEditable(true);
            txtNovaData.setEnabled(true);
            txtNovaData.setBackground(Color.WHITE);
            normalizarNovaDataNaTela();

            List<LinhaEditavelMolde> linhas = new ArrayList<>();
            for (LancamentosDados d : originais) {
                BigDecimal val = d.getDebitoreduzido() > 0 ? d.getValordebito() : d.getValorcredito();
                linhas.add(new LinhaEditavelMolde(
                        d.getDebitoreduzido(), d.getDebitolongo(), d.getNomecontadebito(),
                        d.getCreditoreduzido(), d.getCreditolongo(), d.getNomecontacredito(),
                        d.getCodigohistorico(), d.getTextocodigohistorio(), d.getComplemento(),
                        ULancamentos.formatarValorPartida(val)
                ));
            }
            tableModel.setLinhas(linhas);
            atualizarTotalizadores();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar Molde do banco H2:\n" + ex.getMessage(),
                    "Erro de Leitura",
                    JOptionPane.ERROR_MESSAGE
            );
            btnGravarMolde.setEnabled(false);
        }
    }

    private void atualizarTotalizadores() {
        BigDecimal somaDeb = ZERO;
        BigDecimal somaCred = ZERO;
        boolean erroValor = false;

        for (LinhaEditavelMolde l : tableModel.getLinhas()) {
            try {
                BigDecimal v = ULancamentos.parseValorPartida(l.valorTexto);
                if (l.debitoreduzido > 0) {
                    somaDeb = somaDeb.add(v).setScale(2, RoundingMode.HALF_UP);
                } else if (l.creditoreduzido > 0) {
                    somaCred = somaCred.add(v).setScale(2, RoundingMode.HALF_UP);
                }
            } catch (IllegalArgumentException e) {
                erroValor = true;
            }
        }

        BigDecimal dif = somaDeb.subtract(somaCred).setScale(2, RoundingMode.HALF_UP);
        txtSomaDebitos.setText(URelatorioHtml.formatarMoeda(somaDeb));
        txtSomaCreditos.setText(URelatorioHtml.formatarMoeda(somaCred));
        txtDiferenca.setText(erroValor ? "VALOR INVÁLIDO" : URelatorioHtml.formatarMoeda(dif));
        if (erroValor || dif.compareTo(BigDecimal.ZERO) != 0) {
            txtDiferenca.setForeground(new Color(180, 25, 25));
        } else {
            txtDiferenca.setForeground(new Color(18, 120, 48));
        }
    }

    private void acaoGravar() {
        if (tabelaPartidas.isEditing() && tabelaPartidas.getCellEditor() != null) {
            tabelaPartidas.getCellEditor().stopCellEditing();
        }
        normalizarNovaDataNaTela();
        atualizarTotalizadores();

        String novaDataInput = txtNovaData.getText().trim();
        List<PartidaMolde> partidas = new ArrayList<>();
        List<String> erros = new ArrayList<>();

        int linhaNum = 0;
        for (LinhaEditavelMolde l : tableModel.getLinhas()) {
            linhaNum++;
            BigDecimal val;
            try {
                val = ULancamentos.parseValorPartida(l.valorTexto);
            } catch (IllegalArgumentException ex) {
                erros.add("Partida #" + linhaNum + ": " + ex.getMessage());
                continue;
            }
            String compl = URelatorioHtml.limpar(l.complemento);
            if (compl.length() > 70) {
                erros.add("Partida #" + linhaNum + ": Complemento excede 70 caracteres.");
                continue;
            }
            BigDecimal vDeb = l.debitoreduzido > 0 ? val : ZERO;
            BigDecimal vCred = l.creditoreduzido > 0 ? val : ZERO;
            partidas.add(new PartidaMolde(
                    l.debitoreduzido, l.debitolongo, l.nomecontadebito,
                    l.creditoreduzido, l.creditolongo, l.nomecontacredito,
                    vDeb, vCred, l.codigohistorico, l.textocodigohistorio, compl
            ));
        }

        if (!erros.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Corrija os erros nas partidas antes de gravar:\n\n• " + String.join("\n• ", erros),
                    "Validação das Partidas do Molde",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            ResultadoMolde res = gravarNovoLancamentoDoMolde(novaDataInput, partidas);
            this.novoCnpfGravado = res.novoCnpf();

            JOptionPane.showMessageDialog(
                    this,
                    "Novo Lançamento Múltiplo gravado com sucesso a partir do Molde!\n\n"
                    + "• Novo CNPF (clave inicial): " + res.novoCnpf() + "\n"
                    + "• Data: " + res.novaDataAAAAMMDD()
                    + " (" + ValidadorData.formatarParaExibicao(res.novaDataAAAAMMDD()) + ")\n"
                    + "• Partidas gravadas: " + res.quantidadePartidas() + "\n"
                    + "• Valor total (Débitos = Créditos): R$ " + URelatorioHtml.formatarMoeda(res.totalDebitos()),
                    "Molde Gravado",
                    JOptionPane.INFORMATION_MESSAGE
            );
            dispose();
        } catch (DuplicidadeMoldeException dupEx) {
            JOptionPane.showMessageDialog(
                    this,
                    dupEx.getMessage(),
                    "Duplicidade Detectada no Mesmo Mês/Ano",
                    JOptionPane.WARNING_MESSAGE
            );
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Validação do Molde",
                    JOptionPane.WARNING_MESSAGE
            );
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao gravar novo Lançamento Múltiplo no H2:\n" + ex.getMessage(),
                    "Erro de Banco de Dados",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static final class DuplicidadeMoldeException extends RuntimeException {
        private final DuplicidadeEncontrada duplicidade;

        public DuplicidadeMoldeException(DuplicidadeEncontrada duplicidade, String mensagem) {
            super(mensagem);
            this.duplicidade = duplicidade;
        }

        public DuplicidadeEncontrada getDuplicidade() {
            return duplicidade;
        }
    }

    // ==================== Conferência de Duplicidade + Gravação Transacional (H2) ====================

    /**
     * Verifica na tabela lancamentos se já existe um Lançamento Múltiplo no mesmo ano/mês (aaaamm)
     * com exatamente as mesmas contas debitadas/creditadas e os mesmos valores conta por conta
     * (comparados via BigDecimal.compareTo(...) == 0).
     */
    public static DuplicidadeEncontrada verificarDuplicidadeNoMes(
            Connection conn,
            String novaDataAAAAMMDD,
            List<PartidaMolde> novasPartidas) throws SQLException {

        String anoMes = novaDataAAAAMMDD.substring(0, 6);
        List<AssinaturaContaValor> assinaturaNova = novasPartidas.stream()
                .map(p -> new AssinaturaContaValor(
                        p.debitoreduzido(),
                        p.creditoreduzido(),
                        URelatorioHtml.normalizarValor(p.valordebito()),
                        URelatorioHtml.normalizarValor(p.valorcredito())))
                .sorted()
                .toList();

        String sql = """
                SELECT naoprimeiraformula, datalancam, debitoreduzido, creditoreduzido,
                       valordebito, valorcredito
                FROM lancamentos
                WHERE naoprimeiraformula > 0
                  AND datalancam LIKE ?
                ORDER BY naoprimeiraformula, clave
                """;

        Map<Long, List<AssinaturaContaValor>> lotesPorCnpf = new LinkedHashMap<>();
        Map<Long, String> dataPorCnpf = new LinkedHashMap<>();

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, anoMes + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    long cnpfExist = rs.getLong("naoprimeiraformula");
                    dataPorCnpf.putIfAbsent(cnpfExist, URelatorioHtml.limpar(rs.getString("datalancam")));
                    lotesPorCnpf.computeIfAbsent(cnpfExist, k -> new ArrayList<>())
                            .add(new AssinaturaContaValor(
                                    rs.getInt("debitoreduzido"),
                                    rs.getInt("creditoreduzido"),
                                    URelatorioHtml.normalizarValor(rs.getBigDecimal("valordebito")),
                                    URelatorioHtml.normalizarValor(rs.getBigDecimal("valorcredito"))
                            ));
                }
            }
        }

        for (Map.Entry<Long, List<AssinaturaContaValor>> entry : lotesPorCnpf.entrySet()) {
            List<AssinaturaContaValor> existenteOrdenado = new ArrayList<>(entry.getValue());
            if (existenteOrdenado.size() != assinaturaNova.size()) {
                continue;
            }
            existenteOrdenado.sort(null);

            boolean identico = true;
            BigDecimal totalDeb = ZERO;
            for (int i = 0; i < assinaturaNova.size(); i++) {
                if (!assinaturaNova.get(i).equivaleA(existenteOrdenado.get(i))) {
                    identico = false;
                    break;
                }
                totalDeb = totalDeb.add(existenteOrdenado.get(i).valordebito()).setScale(2, RoundingMode.HALF_UP);
            }
            if (identico) {
                long cnpfDup = entry.getKey();
                return new DuplicidadeEncontrada(
                        cnpfDup, dataPorCnpf.getOrDefault(cnpfDup, ""), existenteOrdenado.size(), totalDeb);
            }
        }
        return null;
    }

    /**
     * Valida data, equilíbrio (Débitos == Créditos em BigDecimal), verifica duplicidade no mesmo
     * ano/mês (aaaamm) e grava o novo Lançamento Múltiplo em lancamentos em transação atômica.
     */
    public static ResultadoMolde gravarNovoLancamentoDoMolde(
            String novaDataInput,
            List<PartidaMolde> partidas) throws SQLException {

        String novaData = MudarDataLancamentoMultiploGui.normalizarData2000a2099(novaDataInput);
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
                        + ") está fora do exercício vigente (" + ini + " a " + fim + ").");
            }
        }

        if (partidas == null || partidas.size() < 2) {
            throw new IllegalArgumentException("Um Lançamento Múltiplo precisa conter ao menos 2 partidas.");
        }

        BigDecimal somaDeb = ZERO;
        BigDecimal somaCred = ZERO;
        for (PartidaMolde p : partidas) {
            BigDecimal vd = URelatorioHtml.normalizarValor(p.valordebito());
            BigDecimal vc = URelatorioHtml.normalizarValor(p.valorcredito());
            if (vd.compareTo(BigDecimal.ZERO) <= 0 && vc.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Todas as partidas do Molde devem possuir valor maior que zero.");
            }
            somaDeb = somaDeb.add(vd).setScale(2, RoundingMode.HALF_UP);
            somaCred = somaCred.add(vc).setScale(2, RoundingMode.HALF_UP);
        }

        BigDecimal dif = somaDeb.subtract(somaCred).setScale(2, RoundingMode.HALF_UP);
        if (dif.compareTo(BigDecimal.ZERO) != 0) {
            throw new IllegalArgumentException(
                    "Lançamento Múltiplo desbalanceado!\n"
                    + "Soma Débitos:  R$ " + URelatorioHtml.formatarMoeda(somaDeb) + "\n"
                    + "Soma Créditos: R$ " + URelatorioHtml.formatarMoeda(somaCred) + "\n"
                    + "Diferença:     R$ " + URelatorioHtml.formatarMoeda(dif) + "\n\n"
                    + "Ajuste os valores para que a diferença seja exatamente 0,00 antes de gravar.");
        }

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2.");
            }

            // Conferência obrigatória de duplicidade no mesmo ano/mês (aaaamm)
            DuplicidadeEncontrada dup = verificarDuplicidadeNoMes(conn, novaData, partidas);
            if (dup != null) {
                String mesAno = novaData.substring(4, 6) + "/" + novaData.substring(0, 4);
                throw new DuplicidadeMoldeException(
                        dup,
                        "GRAVAÇÃO BLOQUEADA — POSSÍVEL DUPLICIDADE NO MÊS " + mesAno + "!\n\n"
                        + "Já existe em lancamentos um Lançamento Múltiplo no mesmo ano e mês com exatamente\n"
                        + "as mesmas contas debitadas/creditadas e os mesmos valores conta por conta:\n\n"
                        + "• CNPF existente: " + dup.cnpfExistente() + "\n"
                        + "• Data registrada: " + dup.dataExistenteAAAAMMDD()
                        + " (" + ValidadorData.formatarParaExibicao(dup.dataExistenteAAAAMMDD()) + ")\n"
                        + "• Quantidade de partidas: " + dup.quantidadePartidas() + "\n"
                        + "• Valor total: R$ " + URelatorioHtml.formatarMoeda(dup.totalValor()) + "\n\n"
                        + "Altere a data (para outro mês) ou ajuste os valores antes de gravar.");
            }

            boolean autoCommitAnterior = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try {
                long proximaClave = calcularProximaClaveNaConexao(conn);
                long novoCnpf = proximaClave;

                String sqlInsert = """
                        INSERT INTO lancamentos (
                            clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                            valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                            nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                        ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                        """;

                try (PreparedStatement ps = conn.prepareStatement(sqlInsert)) {
                    for (PartidaMolde p : partidas) {
                        BigDecimal vd = URelatorioHtml.normalizarValor(p.valordebito());
                        BigDecimal vc = URelatorioHtml.normalizarValor(p.valorcredito());
                        BigDecimal valPartida = p.isDebito() ? vd : vc;

                        ps.setLong(1, proximaClave);
                        ps.setString(2, novaData);
                        ps.setInt(3, p.debitoreduzido());
                        ps.setString(4, p.debitolongo());
                        ps.setInt(5, p.creditoreduzido());
                        ps.setString(6, p.creditolongo());
                        ps.setBigDecimal(7, vd);
                        ps.setBigDecimal(8, vc);
                        ps.setInt(9, p.codigohistorico());
                        ps.setString(10, p.complemento());
                        ps.setLong(11, novoCnpf);
                        ps.setString(12, p.nomecontadebito());
                        ps.setString(13, p.nomecontacredito());
                        ps.setString(14, p.textocodigohistorio());
                        ps.setString(15, ULancamentos.formatarValorPartida(valPartida));
                        ps.executeUpdate();
                        proximaClave++;
                    }
                }

                conn.commit();
                return new ResultadoMolde(novoCnpf, novaData, partidas.size(), somaDeb);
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

    private static long calcularProximaClaveNaConexao(Connection conn) throws SQLException {
        long maxLanc = 0L;
        long maxAux = 0L;
        try (PreparedStatement ps = conn.prepareStatement("SELECT COALESCE(MAX(clave), 0) FROM lancamentos");
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                maxLanc = rs.getLong(1);
            }
        }
        try (PreparedStatement ps = conn.prepareStatement("SELECT COALESCE(MAX(clave), 0) FROM Lancamaux");
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                maxAux = rs.getLong(1);
            }
        }
        return Math.max(maxLanc, maxAux) + 1L;
    }

    // ==================== Modelo Editável da Grade do Molde ====================

    private static final class LinhaEditavelMolde {
        final int debitoreduzido;
        final String debitolongo;
        final String nomecontadebito;
        final int creditoreduzido;
        final String creditolongo;
        final String nomecontacredito;
        final int codigohistorico;
        final String textocodigohistorio;
        String complemento;
        String valorTexto;

        LinhaEditavelMolde(
                int debitoreduzido, String debitolongo, String nomecontadebito,
                int creditoreduzido, String creditolongo, String nomecontacredito,
                int codigohistorico, String textocodigohistorio, String complemento, String valorTexto) {
            this.debitoreduzido = debitoreduzido;
            this.debitolongo = debitolongo;
            this.nomecontadebito = nomecontadebito;
            this.creditoreduzido = creditoreduzido;
            this.creditolongo = creditolongo;
            this.nomecontacredito = nomecontacredito;
            this.codigohistorico = codigohistorico;
            this.textocodigohistorio = textocodigohistorio;
            this.complemento = complemento;
            this.valorTexto = valorTexto;
        }
    }

    private static final class MoldeTableModel extends AbstractTableModel {

        private static final String[] COLUNAS = {
                "#", "Cód. Déb.", "Conta Débito", "Cód. Créd.", "Conta Crédito",
                "Histórico", "Complemento (editável)", "Valor (editável)"
        };

        private final List<LinhaEditavelMolde> linhas = new ArrayList<>();

        public void setLinhas(List<LinhaEditavelMolde> novas) {
            linhas.clear();
            linhas.addAll(novas);
            fireTableDataChanged();
        }

        public List<LinhaEditavelMolde> getLinhas() {
            return linhas;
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
        public boolean isCellEditable(int rowIndex, int columnIndex) {
            return columnIndex == 6 || columnIndex == 7;
        }

        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            LinhaEditavelMolde l = linhas.get(rowIndex);
            return switch (columnIndex) {
                case 0 -> rowIndex + 1;
                case 1 -> l.debitoreduzido > 0 ? l.debitoreduzido : "";
                case 2 -> l.debitoreduzido > 0 ? l.nomecontadebito : "";
                case 3 -> l.creditoreduzido > 0 ? l.creditoreduzido : "";
                case 4 -> l.creditoreduzido > 0 ? l.nomecontacredito : "";
                case 5 -> l.codigohistorico + " - " + l.textocodigohistorio;
                case 6 -> l.complemento;
                case 7 -> l.valorTexto;
                default -> "";
            };
        }

        @Override
        public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
            LinhaEditavelMolde l = linhas.get(rowIndex);
            String txt = aValue == null ? "" : aValue.toString().trim();
            if (columnIndex == 6) {
                l.complemento = txt;
                fireTableCellUpdated(rowIndex, columnIndex);
            } else if (columnIndex == 7) {
                l.valorTexto = txt;
                fireTableCellUpdated(rowIndex, columnIndex);
            }
        }
    }
}
