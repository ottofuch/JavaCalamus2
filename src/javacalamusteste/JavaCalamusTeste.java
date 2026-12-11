package javacalamusteste;

import java.awt.AWTKeyStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FocusTraversalPolicy;
import java.awt.Font;
import java.awt.KeyboardFocusManager;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.HashSet;
import java.util.Set;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;

/**
 * Módulo Principal do sistema contábil Calamus 2 (Java 17 LTS + Banco H2).
 * Interface Swing 100% em código Java puro (sem metadados .form).
 */
public class JavaCalamusTeste extends JFrame {

    private static final DateTimeFormatter FORMATO_BANCO =
            DateTimeFormatter.ofPattern("uuuuMMdd").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter FORMATO_EXIBICAO =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private static final String TEXTO_NAO_CONFIGURADO = "(Não configurado)";

    // Painéis principais
    private final JPanel jPanel1 = new JPanel();
    private final JPanel jPanel2 = new JPanel();
    private final JPanel jPanel3 = new JPanel();
    private final JPanel jPanel4 = new JPanel();
    private final JPanel jPanel6 = new JPanel();

    // Botões de módulos
    JButton jbtnPlanoDeContas   = new JButton();
    JButton jbtnHistoricos      = new JButton();
    JButton jbtnLancamentos     = new JButton();
    JButton jbtnRelatorios      = new JButton();
    JButton jbtnExportacao      = new JButton();
    JButton jbtnImportacao      = new JButton();
    JButton jbtnParametros      = new JButton();
    JButton jbtnConsultarGeral  = new JButton();
    JButton jbtnConsultarContas = new JButton();
    JButton jbtnFerramentas     = new JButton();
    JButton jbtnSair            = new JButton();

    // Rótulos de identificação
    private final JLabel lblPrograma        = new JLabel();
    private final JLabel lblAutor           = new JLabel();
    private final JLabel lblVersao          = new JLabel();
    private final JLabel lblMultiplataforma = new JLabel();
    private final JLabel lblIcon            = new JLabel(new ImageIcon("jbird1.gif", "Calamus 2"));

    // Rótulos do painel de cabeçalho (Dados da Empresa / Período / Máscara)
    private final JLabel lblEmpresa          = new JLabel();
    JLabel lblNomeEmpresa                    = new JLabel();
    private final JLabel lblInicioPeriodo    = new JLabel();
    JLabel lblDataInicio                     = new JLabel();
    private final JLabel lblFimPeriodo       = new JLabel();
    JLabel lblDataFim                        = new JLabel();
    private final JLabel lblMascara          = new JLabel();
    JLabel lblFormatoDaMascara               = new JLabel();

    // Estado interno dos parâmetros carregados do H2 (datas no padrão interno AAAAMMDD)
    String strNomeEmpresa = "";
    String strPeriodoContabilInicio = "";
    String strPeriodoContabilFim = "";
    String strMascara = "";

    private boolean parametrosBasicosConfigurados = false;
    private boolean avisoPrimeiroAcessoExibido = false;

    static MyOwnFocusTraversalPolicy newPolicy;

    public JavaCalamusTeste() {
        mostra();
        atualizarDadosPainelPrincipal(false);
        configurarNavegacaoTeclado();
    }

    /**
     * Monta todos os componentes Swing da janela principal em código Java puro.
     */
    public void mostra() {
        getContentPane().setLayout(null);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int larguraJanela = 606;
        int alturaJanela = 460;
        setSize(larguraJanela, alturaJanela);
        setLocation((screenSize.width - larguraJanela) / 2, (screenSize.height - alturaJanela) / 2);
        setTitle("Calamus 2 - Sistema Contábil (Java 17 + H2)");
        setResizable(false);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        int intBotLargura = 152;
        int intBotAltura = 30;
        int interBotoes = 5;
        Font fonteBotao = new Font("Dialog", Font.PLAIN, 12);

        // ===== jPanel1: Menu de Operações =====
        jPanel1.setBounds(new Rectangle(20, 8, 170, 400));
        jPanel1.setLayout(null);
        jPanel1.setBackground(new Color(128, 128, 128));
        jPanel1.setBorder(new TitledBorder(" Operações "));

        int intX = 10;
        int intY = 30;

        configurarBotao(jbtnPlanoDeContas, "F2 Plano de Contas", "PlanoDeContas",
                fonteBotao, intX, intY, intBotLargura, intBotAltura);
        configurarBotao(jbtnHistoricos, "F3 Históricos", "Historicos",
                fonteBotao, intX, intY += intBotAltura + interBotoes, intBotLargura, intBotAltura);
        configurarBotao(jbtnLancamentos, "F5 Lançamentos", "Lancamentos",
                fonteBotao, intX, intY += intBotAltura + interBotoes, intBotLargura, intBotAltura);
        configurarBotao(jbtnRelatorios, "F6 Relatórios", "Relatorios",
                fonteBotao, intX, intY += intBotAltura + interBotoes, intBotLargura, intBotAltura);
        configurarBotao(jbtnExportacao, "F7 Exportação", "Exportacao",
                fonteBotao, intX, intY += intBotAltura + interBotoes, intBotLargura, intBotAltura);

        configurarBotao(jbtnImportacao, "Importação", "Importacao",
                fonteBotao, intX, intY += intBotAltura + interBotoes, intBotLargura, intBotAltura);
        jbtnImportacao.setMnemonic(KeyEvent.VK_I);

        configurarBotao(jbtnParametros, "Parâmetros", "Parametros",
                fonteBotao, intX, intY += intBotAltura + interBotoes, intBotLargura, intBotAltura);
        jbtnParametros.setMnemonic(KeyEvent.VK_P);

        configurarBotao(jbtnConsultarGeral, "F8 Consultar Geral", "ConsultarGeral",
                fonteBotao, intX, intY += intBotAltura + interBotoes, intBotLargura, intBotAltura);
        configurarBotao(jbtnConsultarContas, "F9 Consultar Contas", "ConsultarContas",
                fonteBotao, intX, intY += intBotAltura + interBotoes, intBotLargura, intBotAltura);
        configurarBotao(jbtnFerramentas, "F10 Ferramentas", "Ferramentas",
                fonteBotao, intX, intY += intBotAltura + interBotoes, intBotLargura, intBotAltura);

        jPanel1.add(jbtnPlanoDeContas);
        jPanel1.add(jbtnHistoricos);
        jPanel1.add(jbtnLancamentos);
        jPanel1.add(jbtnRelatorios);
        jPanel1.add(jbtnExportacao);
        jPanel1.add(jbtnImportacao);
        jPanel1.add(jbtnParametros);
        jPanel1.add(jbtnConsultarGeral);
        jPanel1.add(jbtnConsultarContas);
        jPanel1.add(jbtnFerramentas);
        getContentPane().add(jPanel1);

        // ===== jPanel2: Identificação do Sistema =====
        jPanel2.setLayout(null);
        jPanel2.setBorder(new TitledBorder(" Sobre o Calamus 2 "));
        jPanel2.setBounds(new Rectangle(196, 9, 390, 120));
        jPanel2.setBackground(new Color(210, 210, 200));

        lblIcon.setBounds(new Rectangle(8, 10, 145, 110));
        jPanel2.add(lblIcon);

        lblPrograma.setFont(new Font("Dialog", Font.BOLD, 24));
        lblPrograma.setText("Calamus 2");
        lblPrograma.setBounds(new Rectangle(160, 15, 210, 30));
        jPanel2.add(lblPrograma);

        lblAutor.setFont(new Font("Dialog", Font.BOLD, 14));
        lblAutor.setText("Autor: Otto Fuchshuber");
        lblAutor.setBounds(new Rectangle(160, 50, 210, 30));
        jPanel2.add(lblAutor);

        lblVersao.setFont(new Font("Dialog", Font.BOLD, 14));
        lblVersao.setText("Java 17 LTS + H2");
        lblVersao.setBounds(new Rectangle(160, 80, 210, 30));
        jPanel2.add(lblVersao);

        getContentPane().add(jPanel2);

        // ===== jPanel3: Cabeçalho (Empresa, Período e Máscara) =====
        jPanel3.setLayout(null);
        jPanel3.setBackground(new Color(0, 255, 255));
        jPanel3.setBorder(new TitledBorder(" Dados da Empresa "));
        jPanel3.setBounds(new Rectangle(196, 130, 390, 170));

        intX = 10;
        intY = 15;

        lblEmpresa.setText("Empresa:");
        lblEmpresa.setBounds(new Rectangle(intX, intY + interBotoes, 75, 30));
        jPanel3.add(lblEmpresa);

        lblNomeEmpresa.setText(TEXTO_NAO_CONFIGURADO);
        lblNomeEmpresa.setBounds(new Rectangle(intX + 75, intY + interBotoes, 295, 30));
        jPanel3.add(lblNomeEmpresa);

        lblInicioPeriodo.setText("Início do Período:");
        lblInicioPeriodo.setBounds(new Rectangle(intX, intY += 30 + interBotoes, 120, 30));
        jPanel3.add(lblInicioPeriodo);

        lblDataInicio.setText(TEXTO_NAO_CONFIGURADO);
        lblDataInicio.setBounds(new Rectangle(intX + 125, intY, 245, 30));
        jPanel3.add(lblDataInicio);

        lblFimPeriodo.setText("Fim do Período:");
        lblFimPeriodo.setBounds(new Rectangle(intX, intY += 30 + interBotoes, 120, 30));
        jPanel3.add(lblFimPeriodo);

        lblDataFim.setText(TEXTO_NAO_CONFIGURADO);
        lblDataFim.setBounds(new Rectangle(intX + 125, intY, 245, 30));
        jPanel3.add(lblDataFim);

        lblMascara.setText("Máscara:");
        lblMascara.setBounds(new Rectangle(intX, intY += 30 + interBotoes, 120, 30));
        jPanel3.add(lblMascara);

        lblFormatoDaMascara.setText(TEXTO_NAO_CONFIGURADO);
        lblFormatoDaMascara.setBounds(new Rectangle(intX + 125, intY, 245, 30));
        jPanel3.add(lblFormatoDaMascara);

        getContentPane().add(jPanel3);

        // ===== jPanel4: Rodapé e Botão Sair =====
        jPanel4.setLayout(null);
        jPanel4.setBorder(new TitledBorder(""));
        jPanel4.setBounds(new Rectangle(196, 302, 390, 106));
        jPanel4.setBackground(new Color(210, 210, 200));

        jPanel6.setBackground(new Color(51, 255, 0));
        jPanel6.setBorder(new EtchedBorder());
        jPanel6.setBounds(new Rectangle(20, 35, 240, 40));

        lblMultiplataforma.setFont(new Font("Dialog", Font.BOLD, 18));
        lblMultiplataforma.setText("Java (Multiplataforma)");
        lblMultiplataforma.setBounds(new Rectangle(2, 2, 239, 20));
        jPanel6.add(lblMultiplataforma);

        jbtnSair.setFont(fonteBotao);
        jbtnSair.setText("F4 Sair");
        jbtnSair.setActionCommand("Sair");
        jbtnSair.setBounds(new Rectangle(282, 39, intBotLargura / 2, intBotAltura));
        jbtnSair.setFocusable(false);

        jPanel4.add(jPanel6);
        jPanel4.add(jbtnSair);
        getContentPane().add(jPanel4);

        // ===== Listeners dos botões =====
        jbtnSair.addActionListener(ev -> sair());
        jbtnPlanoDeContas.addActionListener(evt -> planoDeContas());
        jbtnHistoricos.addActionListener(evt -> historicos());
        jbtnLancamentos.addActionListener(evt -> lancamentos());
        jbtnRelatorios.addActionListener(evt -> relatorios());
        jbtnExportacao.addActionListener(evt -> exportacao());
        jbtnImportacao.addActionListener(evt -> importacao());
        jbtnParametros.addActionListener(evt -> parametros());
        jbtnConsultarGeral.addActionListener(evt -> consultarGeral());
        jbtnConsultarContas.addActionListener(evt -> consultarContas());
        jbtnFerramentas.addActionListener(evt -> ferramentas());

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                if (!parametrosBasicosConfigurados && !avisoPrimeiroAcessoExibido) {
                    avisoPrimeiroAcessoExibido = true;
                    exibirAvisoPrimeiroAcesso();
                }
            }

            @Override
            public void windowClosing(WindowEvent e) {
                aoFechar(e);
            }
        });
    }

    private void configurarBotao(
            JButton botao,
            String texto,
            String actionCommand,
            Font fonte,
            int x,
            int y,
            int largura,
            int altura) {
        botao.setFont(fonte);
        botao.setText(texto);
        botao.setActionCommand(actionCommand);
        botao.setBounds(new Rectangle(x, y, largura, altura));
        botao.setFocusable(false);
    }

    private void configurarNavegacaoTeclado() {
        newPolicy = new MyOwnFocusTraversalPolicy();
        addKeyListener(new KeyHandler());
        setFocusable(true);

        Set<AWTKeyStroke> forwardKeys =
                getFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
        Set<AWTKeyStroke> newForwardKeys = new HashSet<>(forwardKeys);
        newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
        setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);

        setFocusTraversalPolicy(newPolicy);
    }

    /**
     * Recarrega os dados de cabeçalho diretamente do banco H2 (Calamus),
     * atualiza os 4 campos do painel superior e habilita ou bloqueia os botões
     * dos módulos conforme a existência dos parâmetros básicos.
     *
     * @return true se parametrosfixos e parametrosvariaveis possuem registros válidos
     */
    public boolean atualizarDadosPainelPrincipal() {
        return atualizarDadosPainelPrincipal(false);
    }

    /**
     * Recarrega os dados do painel principal a partir do banco H2 e, opcionalmente,
     * exibe o alerta de primeiro acesso caso os parâmetros básicos estejam ausentes.
     *
     * @param exibirAvisoSeVazio se true, exibe popup de alerta caso falte configuração
     * @return true se os parâmetros básicos estiverem preenchidos no banco H2
     */
    public boolean atualizarDadosPainelPrincipal(boolean exibirAvisoSeVazio) {
        strNomeEmpresa = "";
        strPeriodoContabilInicio = "";
        strPeriodoContabilFim = "";
        strMascara = "";

        boolean temParametrosFixos = false;
        boolean temParametrosVariaveis = false;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Não foi possível conectar ao banco de dados H2 (" + SelectApp.DB_URL + ").",
                        "Erro de Conexão",
                        JOptionPane.ERROR_MESSAGE
                );
                aplicarEstadoPainel(false);
                return false;
            }

            String sqlFixos = "SELECT nomeempresa FROM parametrosfixos FETCH FIRST 1 ROW ONLY";
            try (PreparedStatement ps = conn.prepareStatement(sqlFixos);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String empresa = limparTexto(rs.getString("nomeempresa"));
                    if (!empresa.isEmpty()) {
                        strNomeEmpresa = empresa;
                        temParametrosFixos = true;
                    }
                }
            }

            String sqlVariaveis = """
                    SELECT periodocontabilinicio, periodocontabilfim, mascara
                    FROM parametrosvariaveis
                    FETCH FIRST 1 ROW ONLY
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sqlVariaveis);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String inicio = limparTexto(rs.getString("periodocontabilinicio"));
                    String fim = limparTexto(rs.getString("periodocontabilfim"));
                    String mascara = limparTexto(rs.getString("mascara"));
                    strPeriodoContabilInicio = inicio;
                    strPeriodoContabilFim = fim;
                    strMascara = mascara;
                    if (!inicio.isEmpty() && !fim.isEmpty() && !mascara.isEmpty()) {
                        temParametrosVariaveis = true;
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao carregar parâmetros iniciais do H2: " + e.getMessage());
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao consultar os parâmetros no banco H2:\n" + e.getMessage(),
                    "Erro de Banco de Dados",
                    JOptionPane.ERROR_MESSAGE
            );
            aplicarEstadoPainel(false);
            return false;
        }

        boolean configuracaoCompleta = temParametrosFixos && temParametrosVariaveis;
        aplicarEstadoPainel(configuracaoCompleta);

        if (!configuracaoCompleta && exibirAvisoSeVazio) {
            avisoPrimeiroAcessoExibido = true;
            exibirAvisoPrimeiroAcesso();
        }
        return configuracaoCompleta;
    }

    private void aplicarEstadoPainel(boolean configuracaoCompleta) {
        this.parametrosBasicosConfigurados = configuracaoCompleta;

        lblNomeEmpresa.setText(strNomeEmpresa.isEmpty()
                ? TEXTO_NAO_CONFIGURADO : strNomeEmpresa);
        lblDataInicio.setText(strPeriodoContabilInicio.isEmpty()
                ? TEXTO_NAO_CONFIGURADO : formatarDataParaExibicao(strPeriodoContabilInicio));
        lblDataFim.setText(strPeriodoContabilFim.isEmpty()
                ? TEXTO_NAO_CONFIGURADO : formatarDataParaExibicao(strPeriodoContabilFim));
        lblFormatoDaMascara.setText(strMascara.isEmpty()
                ? TEXTO_NAO_CONFIGURADO : strMascara);

        // Regra de Primeiro Acesso: somente Parâmetros e Sair ficam ativos enquanto o banco estiver sem parâmetros básicos
        jbtnPlanoDeContas.setEnabled(configuracaoCompleta);
        jbtnHistoricos.setEnabled(configuracaoCompleta);
        jbtnLancamentos.setEnabled(configuracaoCompleta);
        jbtnRelatorios.setEnabled(configuracaoCompleta);
        jbtnExportacao.setEnabled(configuracaoCompleta);
        jbtnImportacao.setEnabled(configuracaoCompleta);
        jbtnConsultarGeral.setEnabled(configuracaoCompleta);
        jbtnConsultarContas.setEnabled(configuracaoCompleta);
        jbtnFerramentas.setEnabled(configuracaoCompleta);

        jbtnParametros.setEnabled(true);
        jbtnSair.setEnabled(true);
    }

    private void exibirAvisoPrimeiroAcesso() {
        JOptionPane.showMessageDialog(
                this,
                """
                Os dados básicos da empresa ainda não estão cadastrados no banco de dados.

                Antes de utilizar os demais módulos do Calamus 2, preencha imediatamente
                os dados da empresa, o período contábil e a máscara do plano de contas
                através dos botões Parâmetros Fixos e Parâmetros Variáveis (menu Parâmetros).

                Os demais módulos permanecerão bloqueados até que esses parâmetros sejam salvos.
                """,
                "Primeiro Acesso - Configuração Obrigatória",
                JOptionPane.WARNING_MESSAGE
        );
    }

    /**
     * Converte uma data interna no formato AAAAMMDD para exibição amigável dd/MM/aaaa.
     */
    static String formatarDataParaExibicao(String dataAAAAMMDD) {
        String limpa = limparTexto(dataAAAAMMDD);
        if (limpa.length() == 8) {
            try {
                LocalDate data = LocalDate.parse(limpa, FORMATO_BANCO);
                return data.format(FORMATO_EXIBICAO);
            } catch (DateTimeParseException ignored) {
                // retorna valor original se não for data válida no padrão AAAAMMDD
            }
        }
        return limpa;
    }

    private static String limparTexto(String valor) {
        return valor == null ? "" : valor.trim();
    }

    private void aoFechar(WindowEvent e) {
        sair();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
        } catch (Exception ignored) {
            // mantém LookAndFeel padrão da JVM caso Metal não esteja disponível
        }
        SwingUtilities.invokeLater(() -> {
            JavaCalamusTeste janela = new JavaCalamusTeste();
            janela.setVisible(true);
        });
    }

    // ==================== Ações dos Módulos ====================

    public void planoDeContas() {
        if (!jbtnPlanoDeContas.isEnabled()) {
            return;
        }
        new PlanoDeContasGui(JavaCalamusTeste.this, "Plano De Contas", "Versao JDialog");
    }

    public void historicos() {
        if (!jbtnHistoricos.isEnabled()) {
            return;
        }
        try (Connection dialogConn = SelectApp.connect()) {
            new HistoricosGui(JavaCalamusTeste.this, "Historicos", "Versao JDialog", dialogConn);
        } catch (SQLException e) {
            System.err.println("Erro ao fechar conexão após HistoricosGui: " + e.getMessage());
        }
    }

    public void sair() {
        System.exit(0);
    }

    public void lancamentos() {
        if (!jbtnLancamentos.isEnabled()) {
            return;
        }
        new LancamentosGui(
                JavaCalamusTeste.this,
                "Lancamentos",
                "Versao JDialog",
                strPeriodoContabilInicio,
                strPeriodoContabilFim
        );
    }

    public void relatorios() {
        if (!jbtnRelatorios.isEnabled()) {
            return;
        }
        new RelatoriosGui(
                JavaCalamusTeste.this,
                "Relatorios",
                "Versao JDialog",
                strPeriodoContabilInicio,
                strPeriodoContabilFim
        );
    }

    public void exportacao() {
        if (!jbtnExportacao.isEnabled()) {
            return;
        }
        try (Connection dialogConn = SelectApp.connect()) {
            new ExportarGui(JavaCalamusTeste.this, "Exportar", "Versao JDialog", dialogConn);
        } catch (SQLException e) {
            System.err.println("Erro ao fechar conexão após ExportarGui: " + e.getMessage());
        }
    }

    public void importacao() {
        if (!jbtnImportacao.isEnabled()) {
            return;
        }
        try (Connection dialogConn = SelectApp.connect()) {
            new ImportarGui(JavaCalamusTeste.this, "Importar", "Versao JDialog", dialogConn);
        } catch (SQLException e) {
            System.err.println("Erro ao fechar conexão após ImportarGui: " + e.getMessage());
        }
        atualizarDadosPainelPrincipal();
    }

    public void parametros() {
        new ParametrosGui(JavaCalamusTeste.this, "Parametros", "Versao JDialog");
        atualizarDadosPainelPrincipal();
    }

    public void consultarGeral() {
        if (!jbtnConsultarGeral.isEnabled()) {
            return;
        }
        try (Connection dialogConn = SelectApp.connect()) {
            new ConsultarLancamentosGui(
                    JavaCalamusTeste.this,
                    "Consultar Lancamentos",
                    "Versao JDialog",
                    dialogConn
            );
        } catch (SQLException e) {
            System.err.println("Erro ao fechar conexão após ConsultarLancamentosGui: " + e.getMessage());
        }
    }

    public void consultarContas() {
        if (!jbtnConsultarContas.isEnabled()) {
            return;
        }
        try (Connection dialogConn = SelectApp.connect()) {
            new ConsultarContasGui(
                    JavaCalamusTeste.this,
                    "Consultar Contas",
                    "Versao JDialog",
                    dialogConn
            );
        } catch (SQLException e) {
            System.err.println("Erro ao fechar conexão após ConsultarContasGui: " + e.getMessage());
        }
    }

    public void ferramentas() {
        if (!jbtnFerramentas.isEnabled()) {
            return;
        }
        try (Connection dialogConn = SelectApp.connect()) {
            new FerramentasGui(
                    JavaCalamusTeste.this,
                    "Ferramentas",
                    "Versao JDialog",
                    dialogConn,
                    strPeriodoContabilInicio,
                    strPeriodoContabilFim
            );
        } catch (SQLException e) {
            System.err.println("Erro ao fechar conexão após FerramentasGui: " + e.getMessage());
        }
        atualizarDadosPainelPrincipal();
    }

    // ==================== Política de Foco e Atalhos ====================

    class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy {

        @Override
        public Component getComponentAfter(Container focusCycleRoot, Component aComponent) {
            return JavaCalamusTeste.this;
        }

        @Override
        public Component getComponentBefore(Container focusCycleRoot, Component aComponent) {
            return JavaCalamusTeste.this;
        }

        @Override
        public Component getDefaultComponent(Container focusCycleRoot) {
            return JavaCalamusTeste.this;
        }

        @Override
        public Component getLastComponent(Container focusCycleRoot) {
            return JavaCalamusTeste.this;
        }

        @Override
        public Component getFirstComponent(Container focusCycleRoot) {
            return JavaCalamusTeste.this;
        }
    }

    private class KeyHandler implements KeyListener {

        @Override
        public void keyPressed(KeyEvent event) {
            int keyCode = event.getKeyCode();
            switch (keyCode) {
                case KeyEvent.VK_F2  -> planoDeContas();
                case KeyEvent.VK_F3  -> historicos();
                case KeyEvent.VK_F4  -> sair();
                case KeyEvent.VK_F5  -> lancamentos();
                case KeyEvent.VK_F6  -> relatorios();
                case KeyEvent.VK_F7  -> exportacao();
                case KeyEvent.VK_F8  -> consultarGeral();
                case KeyEvent.VK_F9  -> consultarContas();
                case KeyEvent.VK_F10 -> ferramentas();
                default -> {
                    // outras teclas são tratadas pelos mnemônicos (Alt+I / Alt+P)
                }
            }
        }

        @Override
        public void keyReleased(KeyEvent event) {
        }

        @Override
        public void keyTyped(KeyEvent event) {
        }
    }
}
