package javacalamusteste;

import java.awt.Frame;
import java.sql.Connection;
import javax.swing.JDialog;

/**
 * Wrapper de compatibilidade legado redirecionando para o novo módulo separado EditarLancamAuxGui.
 * Sem Firebird, sem .form e sem tabela/grade inferior.
 */
public class LancamentoMultiploAuxiliarGui extends EditarLancamAuxGui {

    public LancamentoMultiploAuxiliarGui(Frame f, String title, String message) {
        super(f, title, message);
    }

    public LancamentoMultiploAuxiliarGui(Frame f, String title, String message, Connection con) {
        super(f, title, message, con);
    }

    public LancamentoMultiploAuxiliarGui(JDialog f, String title, String message) {
        super(f, title, message);
    }

    public LancamentoMultiploAuxiliarGui(JDialog f, String title, String message, Connection con) {
        super(f, title, message, con);
    }
}
