package javacalamusteste;

import java.awt.Frame;
import java.sql.Connection;
import javax.swing.JDialog;

/**
 * Wrapper de compatibilidade para o nome legado ExcportarLancamentosGui.
 * Delega integralmente para o Módulo Folha migrado ExportarLancamentosGui
 * (Java 17 + Swing puro + H2 + BigDecimal + separador ';').
 */
public class ExcportarLancamentosGui extends ExportarLancamentosGui {

    public ExcportarLancamentosGui(Frame owner, String title, String message) {
        super(owner, title, message);
    }

    public ExcportarLancamentosGui(Frame owner, String title, String message, Connection con) {
        super(owner, title, message, con);
    }

    public ExcportarLancamentosGui(JDialog owner, String title, String message) {
        super(owner, title, message);
    }

    public ExcportarLancamentosGui(JDialog owner, String title, String message, Connection con) {
        super(owner, title, message, con);
    }
}
