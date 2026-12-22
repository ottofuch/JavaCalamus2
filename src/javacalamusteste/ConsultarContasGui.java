package javacalamusteste;

import java.awt.AWTKeyStroke;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FocusTraversalPolicy;
import java.awt.Frame;
import java.awt.KeyboardFocusManager;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.util.HashSet;
import java.util.Set;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Módulo Folha: F9 Consultar Contas (ConsultarContasGui).
 * Acessado pelo botão Consultar Contas (F9) no Módulo Raiz e por Lançamentos.
 *
 * Java 17 LTS + H2 Database (SelectApp) + Swing 100% em código puro (sem .form).
 * Utiliza ConsultarContasGuiPanel e ConsultarContasTableData.
 */
public class ConsultarContasGui extends JDialog {

    private ConsultarContasGuiPanel painelConsulta;
    private MyOwnFocusTraversalPolicy newPolicy;

    // ==================== Construtores ====================

    public ConsultarContasGui(Frame f, String title, String message) {
        super(f, title == null || title.isBlank() ? "Consultar Contas" : title, true);
        executarConsultarContasGui();
    }

    public ConsultarContasGui(Frame f, String title, String message, Connection con) {
        this(f, title, message);
    }

    public ConsultarContasGui(JDialog f, String title, String message) {
        super(f, title == null || title.isBlank() ? "Consultar Contas" : title, true);
        executarConsultarContasGui();
    }

    public ConsultarContasGui(JDialog f, String title, String message, Connection con) {
        this(f, title, message);
    }

    // ==================== Inicialização ====================

    private void executarConsultarContasGui() {
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setTitle("Calamus 2 - Consultar Contas (F9)");
        setResizable(false);

        painelConsulta = new ConsultarContasGuiPanel(this::voltar);
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(painelConsulta, BorderLayout.CENTER);

        setSize(new Dimension(746, 500));
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        Dimension frameSize = getSize();
        setLocation(
                Math.max(0, (screenSize.width - frameSize.width) / 2),
                Math.max(0, (screenSize.height - frameSize.height) / 2));

        newPolicy = new MyOwnFocusTraversalPolicy();
        Set<AWTKeyStroke> forwardKeys =
                getFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
        Set<AWTKeyStroke> newForwardKeys = new HashSet<>(forwardKeys);
        newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
        setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
        setFocusTraversalPolicy(newPolicy);

        configurarAtalhosTeclado();

        SwingUtilities.invokeLater(this::focalizarContaAconsultar);
        setVisible(true);
    }

    private void configurarAtalhosTeclado() {
        registrarAtalho(KeyEvent.VK_F2,        "planoDeContas", this::planoDeContas);
        registrarAtalho(KeyEvent.VK_F4,        "voltarF4",      this::voltar);
        registrarAtalho(KeyEvent.VK_ESCAPE,    "voltarEsc",     this::voltar);
        registrarAtalho(KeyEvent.VK_F5,        "consultar",     this::consultar);
        registrarAtalho(KeyEvent.VK_F6,        "inicioF6",      this::inicio);
        registrarAtalho(KeyEvent.VK_HOME,      "inicioHome",    this::inicio);
        registrarAtalho(KeyEvent.VK_F7,        "anteriorF7",    this::anterior);
        registrarAtalho(KeyEvent.VK_PAGE_DOWN, "anteriorPgDn",  this::anterior);
        registrarAtalho(KeyEvent.VK_F8,        "seguinteF8",    this::seguinte);
        registrarAtalho(KeyEvent.VK_PAGE_UP,   "seguintePgUp",  this::seguinte);
        registrarAtalho(KeyEvent.VK_F9,        "fimF9",         this::fim);
        registrarAtalho(KeyEvent.VK_END,       "fimEnd",        this::fim);
        registrarAtalho(KeyEvent.VK_F12,       "focoConta",     this::focalizarContaAconsultar);
    }

    private void registrarAtalho(int keyCode, String nomeAcao, Runnable acao) {
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(keyCode, 0), nomeAcao);
        getRootPane().getActionMap().put(nomeAcao, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                acao.run();
            }
        });
    }

    // ==================== Delegação Pública ====================

    public void planoDeContas() {
        painelConsulta.planoDeContas();
    }

    public void voltar() {
        dispose();
    }

    public void consultar() {
        painelConsulta.consultar();
    }

    public void inicio() {
        painelConsulta.inicio();
    }

    public void anterior() {
        painelConsulta.anterior();
    }

    public void seguinte() {
        painelConsulta.seguinte();
    }

    public void fim() {
        painelConsulta.fim();
    }

    public void focalizarContaAconsultar() {
        painelConsulta.focalizarContaAconsultar();
    }

    // ==================== Política de Foco ====================

    class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy {
        @Override
        public Component getComponentAfter(Container focusCycleRoot, Component aComponent) {
            if (aComponent.equals(painelConsulta.jtxfContaAconsultar)) {
                return painelConsulta.jtxfDataInicial;
            }
            if (aComponent.equals(painelConsulta.jtxfDataInicial)) {
                return painelConsulta.jtxfDataFinal;
            }
            return painelConsulta.jtxfContaAconsultar;
        }

        @Override
        public Component getComponentBefore(Container focusCycleRoot, Component aComponent) {
            if (aComponent.equals(painelConsulta.jtxfDataFinal)) {
                return painelConsulta.jtxfDataInicial;
            }
            if (aComponent.equals(painelConsulta.jtxfDataInicial)) {
                return painelConsulta.jtxfContaAconsultar;
            }
            return painelConsulta.jtxfDataFinal;
        }

        @Override
        public Component getDefaultComponent(Container focusCycleRoot) {
            return painelConsulta.jtxfContaAconsultar;
        }

        @Override
        public Component getLastComponent(Container focusCycleRoot) {
            return painelConsulta.jtxfDataFinal;
        }

        @Override
        public Component getFirstComponent(Container focusCycleRoot) {
            return painelConsulta.jtxfContaAconsultar;
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Teste Consultar Contas");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            new ConsultarContasGui(frame, "Consultar Contas", "Versao JDialog");
            frame.dispose();
        });
    }
}
