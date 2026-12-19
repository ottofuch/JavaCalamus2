package javacalamusteste;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;

/**
 * Módulo Folha: Exportar Plano de Contas (Java 17 LTS + Swing puro + H2).
 *
 * Disponibiliza 4 botões oficiais (todos usando separador ';'):
 * - Caso Normal: campos cadastrais de planodecontas, DATAINIC/DATAFIN vazios ("")
 *   e saldos/movimentos/vazio zerados como 0.0 (PlanCont.txt).
 * - Caso Especial: todos os campos reais de planodecontas (PlanContSaldos.txt).
 * - Parâmetros Fixos: conteúdo completo de parametrosfixos (ParamFix.txt).
 * - Parâmetros Variáveis: conteúdo completo de parametrosvariaveis (ParamVar.txt).
 */
public class ExportarPlanoDeContasGui extends JDialog {

    private static final Color COR_CABECALHO = new Color(34, 74, 108);
    private static final Color COR_FUNDO_PAINEL = new Color(242, 246, 250);
    private static final Font FONTE_TITULO = new Font("Dialog", Font.BOLD, 15);
    private static final Font FONTE_BOTAO = new Font("Dialog", Font.BOLD, 12);
    private static final Font FONTE_STATUS = new Font("Dialog", Font.PLAIN, 12);

    private final UExportacao exportacao = new UExportacao();

    private JButton jbtnCasoNormal;
    private JButton jbtnCasoEspecial;
    private JButton jbtnParametrosFixos;
    private JButton jbtnParametrosVariaveis;
    private JButton jbtnVoltar;
    private JLabel jlblStatus;

    public ExportarPlanoDeContasGui(Frame owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Exportar Plano de Contas" : title, true);
        inicializarInterface();
    }

    public ExportarPlanoDeContasGui(Frame owner, String title, String message, Connection con) {
        this(owner, title, message);
    }

    public ExportarPlanoDeContasGui(JDialog owner, String title, String message) {
        super(owner, title == null || title.isBlank() ? "Exportar Plano de Contas" : title, true);
        inicializarInterface();
    }

    public ExportarPlanoDeContasGui(JDialog owner, String title, String message, Connection con) {
        this(owner, title, message);
    }

    private void inicializarInterface() {
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        // Cabeçalho
        JPanel painelTopo = new JPanel(new BorderLayout(4, 4));
        painelTopo.setBackground(COR_CABECALHO);
        painelTopo.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        JLabel lblTitulo = new JLabel("Exportar Plano de Contas e Parâmetros", SwingConstants.CENTER);
        lblTitulo.setFont(FONTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel(
                "Separador de campos ';' • Datas AAAAMMDD • Valores em BigDecimal",
                SwingConstants.CENTER);
        lblSub.setFont(new Font("Dialog", Font.PLAIN, 12));
        lblSub.setForeground(new Color(220, 232, 245));

        painelTopo.add(lblTitulo, BorderLayout.NORTH);
        painelTopo.add(lblSub, BorderLayout.SOUTH);
        add(painelTopo, BorderLayout.NORTH);

        // Painel central com os 4 botões
        JPanel painelCentro = new JPanel(new BorderLayout(8, 8));
        painelCentro.setBorder(BorderFactory.createEmptyBorder(6, 18, 6, 18));

        JPanel painelBotoes = new JPanel(new GridLayout(4, 1, 8, 8));
        painelBotoes.setBackground(COR_FUNDO_PAINEL);
        painelBotoes.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(),
                        " Opções de Exportação ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Dialog", Font.BOLD, 12)),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));

        jbtnCasoNormal = criarBotao("Caso Normal — Cadastral sem Saldos (F2)");
        jbtnCasoNormal.setToolTipText(
                "Exporta PlanCont.txt com campos cadastrais, DATAINIC/DATAFIN vazios e saldos/vazio = 0.0");

        jbtnCasoEspecial = criarBotao("Caso Especial — Todos os Campos Reais (F3)");
        jbtnCasoEspecial.setToolTipText(
                "Exporta PlanContSaldos.txt com todos os campos reais da tabela planodecontas");

        jbtnParametrosFixos = criarBotao("Parâmetros Fixos (F5)");
        jbtnParametrosFixos.setToolTipText("Exporta ParamFix.txt com todos os campos de parametrosfixos");

        jbtnParametrosVariaveis = criarBotao("Parâmetros Variáveis (F6)");
        jbtnParametrosVariaveis.setToolTipText("Exporta ParamVar.txt com todos os campos de parametrosvariaveis");

        jbtnCasoNormal.addActionListener(e -> exportarCasoNormal());
        jbtnCasoEspecial.addActionListener(e -> exportarCasoEspecial());
        jbtnParametrosFixos.addActionListener(e -> exportarParametrosFixos());
        jbtnParametrosVariaveis.addActionListener(e -> exportarParametrosVariaveis());

        painelBotoes.add(jbtnCasoNormal);
        painelBotoes.add(jbtnCasoEspecial);
        painelBotoes.add(jbtnParametrosFixos);
        painelBotoes.add(jbtnParametrosVariaveis);

        jlblStatus = new JLabel("Pronto para exportar.", SwingConstants.LEFT);
        jlblStatus.setFont(FONTE_STATUS);
        jlblStatus.setForeground(new Color(45, 70, 95));
        jlblStatus.setBorder(BorderFactory.createEmptyBorder(4, 4, 2, 4));

        painelCentro.add(painelBotoes, BorderLayout.CENTER);
        painelCentro.add(jlblStatus, BorderLayout.SOUTH);
        add(painelCentro, BorderLayout.CENTER);

        // Rodapé
        JPanel painelRodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 10));
        jbtnVoltar = new JButton("Voltar (F4)");
        jbtnVoltar.setFont(FONTE_BOTAO);
        jbtnVoltar.setPreferredSize(new Dimension(120, 32));
        jbtnVoltar.addActionListener(e -> voltar());
        painelRodape.add(jbtnVoltar);
        add(painelRodape, BorderLayout.SOUTH);

        configurarAtalhos();

        setSize(470, 375);
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }

    private JButton criarBotao(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(FONTE_BOTAO);
        btn.setPreferredSize(new Dimension(360, 36));
        btn.setFocusPainted(false);
        return btn;
    }

    private void configurarAtalhos() {
        registrarAtalho(KeyEvent.VK_F2, "casoNormal", this::exportarCasoNormal);
        registrarAtalho(KeyEvent.VK_F3, "casoEspecial", this::exportarCasoEspecial);
        registrarAtalho(KeyEvent.VK_F5, "paramFixos", this::exportarParametrosFixos);
        registrarAtalho(KeyEvent.VK_F6, "paramVariaveis", this::exportarParametrosVariaveis);
        registrarAtalho(KeyEvent.VK_F4, "voltar", this::voltar);
        registrarAtalho(KeyEvent.VK_ESCAPE, "voltarEsc", this::voltar);
    }

    private void registrarAtalho(int keyCode, String nome, Runnable acao) {
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(keyCode, 0), nome);
        getRootPane().getActionMap().put(nome, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                acao.run();
            }
        });
    }

    // ==================== Ações dos 4 Botões ====================

    public void exportarCasoNormal() {
        if (!confirmar("Deseja exportar o Plano de Contas (Caso Normal) para "
                + UExportacao.ARQ_PLANO_NORMAL + "?")) {
            return;
        }
        exibirResultado(exportacao.exportarPlanoDeContasCasoNormal());
    }

    public void exportarCasoEspecial() {
        if (!confirmar("Deseja exportar o Plano de Contas completo (Caso Especial) para "
                + UExportacao.ARQ_PLANO_ESPECIAL + "?")) {
            return;
        }
        exibirResultado(exportacao.exportarPlanoDeContasCasoEspecial());
    }

    public void exportarParametrosFixos() {
        if (!confirmar("Deseja exportar os Parâmetros Fixos para "
                + UExportacao.ARQ_PARAM_FIXOS + "?")) {
            return;
        }
        exibirResultado(exportacao.exportarParametrosFixos());
    }

    public void exportarParametrosVariaveis() {
        if (!confirmar("Deseja exportar os Parâmetros Variáveis para "
                + UExportacao.ARQ_PARAM_VAR + "?")) {
            return;
        }
        exibirResultado(exportacao.exportarParametrosVariaveis());
    }

    public void voltar() {
        dispose();
    }

    private boolean confirmar(String pergunta) {
        return JOptionPane.showConfirmDialog(
                this,
                pergunta,
                "Confirmar Exportação",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }

    private void exibirResultado(UExportacao.ResultadoExportacao res) {
        if (res.sucesso()) {
            jlblStatus.setForeground(new Color(20, 110, 45));
            jlblStatus.setText("Exportado: " + res.nomeArquivo() + " (" + res.quantidadeRegistros() + " registro(s))");
            JOptionPane.showMessageDialog(
                    this,
                    res.mensagem()
                            + "\n\nArquivo: " + res.caminhoCompleto()
                            + "\nRegistros exportados: " + res.quantidadeRegistros(),
                    "Exportação Concluída",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            jlblStatus.setForeground(new Color(175, 30, 30));
            jlblStatus.setText("Falha na exportação (" + res.nomeArquivo() + ").");
            JOptionPane.showMessageDialog(
                    this,
                    res.mensagem(),
                    "Aviso de Exportação",
                    JOptionPane.WARNING_MESSAGE);
        }
    }
}
