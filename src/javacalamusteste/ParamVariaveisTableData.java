package javacalamusteste;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Enumeration;
import java.util.Vector;
import javax.swing.JLabel;
import javax.swing.table.AbstractTableModel;

/**
 * TableModel para a tabela parametrosvariaveis no banco H2 (Calamus).
 * Datas sempre manipuladas como String VARCHAR(8) no formato AAAAMMDD (nunca java.sql.Date).
 */
public class ParamVariaveisTableData extends AbstractTableModel {

    protected Vector<ParamVarData> m_vector = new Vector<>();

    String[] strNomeCampos = {
        "MASCARA",
        "ULTIMACONTA",
        "ULTIMOHISTORICO",
        "ULTIMACLAVE",
        "PERIODOCONTABILINICIO",
        "PERIODOCONTABILFIM"
    };

    public static final ParamVarColumnData[] m_columns = {
        new ParamVarColumnData("MASCARA",               100, JLabel.LEFT),
        new ParamVarColumnData("ULTIMACONTA",            80, JLabel.RIGHT),
        new ParamVarColumnData("ULTIMOHISTORICO",        80, JLabel.RIGHT),
        new ParamVarColumnData("ULTIMACLAVE",            80, JLabel.RIGHT),
        new ParamVarColumnData("PERIODOCONTABILINICIO", 100, JLabel.CENTER),
        new ParamVarColumnData("PERIODOCONTABILFIM",    100, JLabel.CENTER)
    };

    public ParamVariaveisTableData() {
    }

    public int posicionaLinha(String strMovimento) {
        if (strMovimento == null) {
            return 0;
        }
        return switch (strMovimento.trim()) {
            case "<<" -> 1;
            case "<"  -> 2;
            case ">"  -> 3;
            case ">>" -> 4;
            default   -> 0;
        };
    }

    public Enumeration<ParamVarData> getElementos() {
        return m_vector.elements();
    }

    @Override
    public int getRowCount() {
        return m_vector == null ? 0 : m_vector.size();
    }

    @Override
    public int getColumnCount() {
        return m_columns.length;
    }

    @Override
    public String getColumnName(int column) {
        return m_columns[column].m_title;
    }

    @Override
    public boolean isCellEditable(int nRow, int nCol) {
        return false;
    }

    @Override
    public Object getValueAt(int nRow, int nCol) {
        if (nRow < 0 || nRow >= getRowCount()) {
            return "";
        }
        ParamVarData row = m_vector.elementAt(nRow);
        return switch (nCol) {
            case 0 -> row.m_MASCARA;
            case 1 -> row.m_ULTIMACONTA;
            case 2 -> row.m_ULTIMOHISTORICO;
            case 3 -> row.m_ULTIMACLAVE;
            case 4 -> row.m_PERIODOCONTABILINICIO;
            case 5 -> row.m_PERIODOCONTABILFIM;
            default -> "";
        };
    }

    public Object getPosicaoAt(int nRow) {
        if (nRow < 0 || nRow >= getRowCount()) {
            return "";
        }
        return m_vector.elementAt(nRow);
    }

    public Object getPosicao(int intPosicao) {
        return m_vector.get(intPosicao);
    }

    public String getTitle() {
        return "Parâmetros Variáveis";
    }

    /**
     * Carrega os dados de parametrosvariaveis diretamente do banco H2 via SelectApp.
     */
    public void carregarDados() throws SQLException {
        String sql = """
                SELECT mascara, ultimaconta, ultimohistorico, ultimaclave,
                       periodocontabilinicio, periodocontabilfim
                FROM parametrosvariaveis
                """;
        retrieveDataParamVarLTD(sql);
    }

    /**
     * Mantém a assinatura utilizada em PlanoDeContasGui e demais módulos.
     * Lê as datas como String AAAAMMDD usando PreparedStatement e try-with-resources.
     */
    public void retrieveDataParamVarLTD(String strConsultaSQL) throws SQLException {
        m_vector = new Vector<>();
        String sql = (strConsultaSQL == null || strConsultaSQL.isBlank())
                ? """
                  SELECT mascara, ultimaconta, ultimohistorico, ultimaclave,
                         periodocontabilinicio, periodocontabilfim
                  FROM parametrosvariaveis
                  """
                : strConsultaSQL;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível estabelecer conexão com o banco H2.");
            }
            try (PreparedStatement pst = conn.prepareStatement(sql);
                 ResultSet results = pst.executeQuery()) {
                while (results.next()) {
                    String mascara         = valorSeguro(results.getString(1));
                    int ultimaConta        = results.getInt(2);
                    int ultimoHistorico    = results.getInt(3);
                    int ultimaClave        = results.getInt(4);
                    String periodoInicio   = valorSeguro(results.getString(5));
                    String periodoFim      = valorSeguro(results.getString(6));

                    m_vector.addElement(new ParamVarData(
                            mascara,
                            ultimaConta,
                            ultimoHistorico,
                            ultimaClave,
                            periodoInicio,
                            periodoFim
                    ));
                }
            }
        }
        fireTableDataChanged();
    }

    private static String valorSeguro(String valor) {
        return valor == null ? "" : valor.trim();
    }
}

class ParamVarData {

    public String  m_MASCARA;
    public Integer m_ULTIMACONTA;
    public Integer m_ULTIMOHISTORICO;
    public Integer m_ULTIMACLAVE;
    public String  m_PERIODOCONTABILINICIO;
    public String  m_PERIODOCONTABILFIM;

    public ParamVarData(
            String MASCARA,
            int ULTIMACONTA,
            int ULTIMOHISTORICO,
            int ULTIMACLAVE,
            String PERIODOCONTABILINICIO,
            String PERIODOCONTABILFIM) {
        this.m_MASCARA               = MASCARA == null ? "" : MASCARA;
        this.m_ULTIMACONTA           = Integer.valueOf(ULTIMACONTA);
        this.m_ULTIMOHISTORICO       = Integer.valueOf(ULTIMOHISTORICO);
        this.m_ULTIMACLAVE           = Integer.valueOf(ULTIMACLAVE);
        this.m_PERIODOCONTABILINICIO = PERIODOCONTABILINICIO == null ? "" : PERIODOCONTABILINICIO;
        this.m_PERIODOCONTABILFIM    = PERIODOCONTABILFIM == null ? "" : PERIODOCONTABILFIM;
    }

    public String getMascara()                { return m_MASCARA; }
    public Integer getULTIMACONTA()           { return m_ULTIMACONTA; }
    public Integer getULTIMOHISTORICO()       { return m_ULTIMOHISTORICO; }
    public Integer getULTIMACLAVE()           { return m_ULTIMACLAVE; }
    public String PERIODOCONTABILINICIO()     { return m_PERIODOCONTABILINICIO; }
    public String getPERIODOCONTABILINICIO()  { return m_PERIODOCONTABILINICIO; }
    public String getPERIODOCONTABILFIM()     { return m_PERIODOCONTABILFIM; }
}

class ParamVarColumnData {

    public String m_title;
    public int m_width;
    public int m_alignment;

    ParamVarColumnData(String title, int width, int alignment) {
        this.m_title     = title;
        this.m_width     = width;
        this.m_alignment = alignment;
    }
}
