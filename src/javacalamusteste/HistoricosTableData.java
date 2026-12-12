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
 * TableModel para a tabela historicos no banco H2 (Calamus).
 * Compativel com Java 17 LTS: sem Firebird, sem SQLite e sem java.util.Date/SimpleDateFormat.
 */
public class HistoricosTableData extends AbstractTableModel {

    public static final HistoricoColumnData[] m_columns = {
        new HistoricoColumnData("Código", 90, JLabel.RIGHT),
        new HistoricoColumnData("Texto do Histórico", 420, JLabel.LEFT)
    };

    protected Vector<HistoricosData> m_vector = new Vector<>();

    public HistoricosTableData() {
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

    public Enumeration<HistoricosData> getElementos() {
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
        HistoricosData row = m_vector.elementAt(nRow);
        return switch (nCol) {
            case 0 -> row.m_CODIGOHISTORICO;
            case 1 -> row.m_TEXTOHISTORICO;
            default -> "";
        };
    }

    public Object getPosicaoAt(int nRow) {
        if (nRow < 0 || nRow >= getRowCount()) {
            return null;
        }
        return m_vector.elementAt(nRow);
    }

    public Object getPosicao(int intPosicao) {
        if (intPosicao < 0 || intPosicao >= getRowCount()) {
            return null;
        }
        return m_vector.get(intPosicao);
    }

    public String getTitle() {
        return "Históricos (" + getRowCount() + " registros)";
    }

    /**
     * Carrega registros da tabela historicos no H2 usando PreparedStatement e try-with-resources.
     */
    public void retrieveDataHistoricosLTD(String strConsultaSQL) throws SQLException {
        retrieveDataHistoricosLTD(strConsultaSQL, null);
    }

    public void retrieveDataHistoricosLTD(String strConsultaSQL, Connection con) throws SQLException {
        m_vector = new Vector<>();
        String sql = (strConsultaSQL == null || strConsultaSQL.isBlank())
                ? "SELECT codigohistorico, textohistorico FROM historicos ORDER BY codigohistorico"
                : strConsultaSQL;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível estabelecer conexão com o banco H2.");
            }
            try (PreparedStatement pst = conn.prepareStatement(sql);
                 ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    int cod = rs.getInt(1);
                    String texto = rs.getString(2);
                    m_vector.addElement(new HistoricosData(cod, texto == null ? "" : texto.trim()));
                }
            }
        }
        fireTableDataChanged();
    }

    /**
     * Carrega históricos aplicando filtro parametrizado seguro (evita SQL injection).
     */
    public void retrieveDataComFiltro(String sqlComParametro, Object parametro) throws SQLException {
        m_vector = new Vector<>();
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível estabelecer conexão com o banco H2.");
            }
            try (PreparedStatement pst = conn.prepareStatement(sqlComParametro)) {
                if (parametro instanceof Integer i) {
                    pst.setInt(1, i);
                } else {
                    pst.setString(1, parametro == null ? "" : parametro.toString());
                }
                try (ResultSet rs = pst.executeQuery()) {
                    while (rs.next()) {
                        int cod = rs.getInt(1);
                        String texto = rs.getString(2);
                        m_vector.addElement(new HistoricosData(cod, texto == null ? "" : texto.trim()));
                    }
                }
            }
        }
        fireTableDataChanged();
    }

    /**
     * Mantém assinatura legada (com grafia original) delegando para busca por código no vetor.
     */
    public int acharCodidgoHistorico(Connection con, String strCodigoHistorico) {
        return acharCodigoHistorico(strCodigoHistorico);
    }

    /**
     * Localiza o índice no vetor pelo codigohistorico, ou retorna -1 se não encontrado.
     */
    public int acharCodigoHistorico(String strCodigoHistorico) {
        if (strCodigoHistorico == null || strCodigoHistorico.isBlank()) {
            return -1;
        }
        try {
            int alvo = Integer.parseInt(strCodigoHistorico.trim());
            for (int i = 0; i < m_vector.size(); i++) {
                if (m_vector.get(i).getCodigoHistorico().intValue() == alvo) {
                    return i;
                }
            }
        } catch (NumberFormatException ignored) {
            return -1;
        }
        return -1;
    }

    /**
     * Localiza o índice do primeiro histórico cujo texto contenha o termo pesquisado
     * (ignorando maiúsculas/minúsculas), buscando a partir de indiceInicial (com wrap-around).
     */
    public int acharTextoHistorico(String termo, int indiceInicial) {
        if (termo == null || termo.isBlank() || m_vector.isEmpty()) {
            return -1;
        }
        String busca = termo.trim().toLowerCase();
        int total = m_vector.size();
        int inicio = Math.max(0, Math.min(indiceInicial, total - 1));
        for (int offset = 0; offset < total; offset++) {
            int idx = (inicio + offset) % total;
            String texto = m_vector.get(idx).getTextoHistorico();
            if (texto != null && texto.toLowerCase().contains(busca)) {
                return idx;
            }
        }
        return -1;
    }
}

class HistoricosData {

    public Integer m_CODIGOHISTORICO;
    public String  m_TEXTOHISTORICO;

    public HistoricosData(int CODIGOHISTORICO, String TEXTOHISTORICO) {
        this.m_CODIGOHISTORICO = Integer.valueOf(CODIGOHISTORICO);
        this.m_TEXTOHISTORICO  = TEXTOHISTORICO == null ? "" : TEXTOHISTORICO.trim();
    }

    public Integer getCodigoHistorico() {
        return m_CODIGOHISTORICO;
    }

    public String getTextoHistorico() {
        return m_TEXTOHISTORICO;
    }
}

class HistoricoColumnData {

    public String m_title;
    public int m_width;
    public int m_alignment;

    HistoricoColumnData(String title, int width, int alignment) {
        this.m_title     = title;
        this.m_width     = width;
        this.m_alignment = alignment;
    }
}
