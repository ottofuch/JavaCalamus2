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
 * TableModel para a tabela parametrosfixos no banco H2 (Calamus).
 * Compativel com Java 17 LTS (sem referencias a Firebird, SQLite ou java.util.Date).
 */
public class ParamFixosTableData extends AbstractTableModel {

    protected Vector<ParamFixosData> m_vector = new Vector<>();

    String[] strNomeCampos = {
        "NOMEEMPRESA",
        "ENDERECO",
        "CEP",
        "CIDADE",
        "ESTADO",
        "CGC",
        "INSCRICAOESTADUAL",
        "INSCRICAOMUNICIPAL",
        "JUNTACOMERCIAL"
    };

    public static final ParamFixosColumnData[] m_columns = {
        new ParamFixosColumnData("NOMEEMPRESA",        100, JLabel.LEFT),
        new ParamFixosColumnData("ENDERECO",           100, JLabel.LEFT),
        new ParamFixosColumnData("CEP",                 80, JLabel.LEFT),
        new ParamFixosColumnData("CIDADE",             100, JLabel.LEFT),
        new ParamFixosColumnData("ESTADO",              40, JLabel.CENTER),
        new ParamFixosColumnData("CGC",                100, JLabel.LEFT),
        new ParamFixosColumnData("INSCRICAOESTADUAL",  100, JLabel.LEFT),
        new ParamFixosColumnData("INSCRICAOMUNICIPAL", 100, JLabel.LEFT),
        new ParamFixosColumnData("JUNTACOMERCIAL",     100, JLabel.LEFT)
    };

    public ParamFixosTableData() {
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

    public Enumeration<ParamFixosData> getElementos() {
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
        ParamFixosData row = m_vector.elementAt(nRow);
        return switch (nCol) {
            case 0 -> row.m_NOMEEMPRESA;
            case 1 -> row.m_ENDERECO;
            case 2 -> row.m_CEP;
            case 3 -> row.m_CIDADE;
            case 4 -> row.m_ESTADO;
            case 5 -> row.m_CNPJ;
            case 6 -> row.m_INSCRICAOESTADUAL;
            case 7 -> row.m_INSCRICAOMUNICIPAL;
            case 8 -> row.m_JUNTACOMERCIAL;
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
        return "Parâmetros Fixos";
    }

    /**
     * Carrega todos os registros de parametrosfixos diretamente do banco H2 via SelectApp.
     */
    public void carregarDados() throws SQLException {
        String sql = """
                SELECT nomeempresa, endereco, cep, cidade, Estado, CGC,
                       inscricaoestadual, inscricaomunicipal, juntacomercial
                FROM parametrosfixos
                """;
        retrieveDataParamFixosLTD(sql, null);
    }

    /**
     * Mantém assinatura legada utilizada pelos módulos do sistema, conectando ao H2
     * via SelectApp com PreparedStatement e try-with-resources.
     */
    public void retrieveDataParamFixosLTD(String strConsultaSQL, Connection con)
            throws SQLException {
        m_vector = new Vector<>();
        String sql = (strConsultaSQL == null || strConsultaSQL.isBlank())
                ? """
                  SELECT nomeempresa, endereco, cep, cidade, Estado, CGC,
                         inscricaoestadual, inscricaomunicipal, juntacomercial
                  FROM parametrosfixos
                  """
                : strConsultaSQL;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível estabelecer conexão com o banco H2.");
            }
            try (PreparedStatement pst = conn.prepareStatement(sql);
                 ResultSet results = pst.executeQuery()) {
                while (results.next()) {
                    m_vector.addElement(new ParamFixosData(
                            valorSeguro(results.getString(1)),
                            valorSeguro(results.getString(2)),
                            valorSeguro(results.getString(3)),
                            valorSeguro(results.getString(4)),
                            valorSeguro(results.getString(5)),
                            valorSeguro(results.getString(6)),
                            valorSeguro(results.getString(7)),
                            valorSeguro(results.getString(8)),
                            valorSeguro(results.getString(9))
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

class ParamFixosData {

    public String m_NOMEEMPRESA;
    public String m_ENDERECO;
    public String m_CEP;
    public String m_CIDADE;
    public String m_ESTADO;
    public String m_CNPJ;
    public String m_INSCRICAOESTADUAL;
    public String m_INSCRICAOMUNICIPAL;
    public String m_JUNTACOMERCIAL;

    public ParamFixosData(
            String NOMEEMPRESA,
            String ENDERECO,
            String CEP,
            String CIDADE,
            String ESTADO,
            String CNPJ,
            String INSCRICAOESTADUAL,
            String INSCRICAOMUNICIPAL,
            String JUNTACOMERCIAL) {
        this.m_NOMEEMPRESA        = NOMEEMPRESA == null ? "" : NOMEEMPRESA;
        this.m_ENDERECO           = ENDERECO == null ? "" : ENDERECO;
        this.m_CEP                = CEP == null ? "" : CEP;
        this.m_CIDADE             = CIDADE == null ? "" : CIDADE;
        this.m_ESTADO             = ESTADO == null ? "" : ESTADO;
        this.m_CNPJ               = CNPJ == null ? "" : CNPJ;
        this.m_INSCRICAOESTADUAL  = INSCRICAOESTADUAL == null ? "" : INSCRICAOESTADUAL;
        this.m_INSCRICAOMUNICIPAL = INSCRICAOMUNICIPAL == null ? "" : INSCRICAOMUNICIPAL;
        this.m_JUNTACOMERCIAL     = JUNTACOMERCIAL == null ? "" : JUNTACOMERCIAL;
    }

    public String getNOMEEMPRESA()        { return m_NOMEEMPRESA; }
    public String getENDERECO()           { return m_ENDERECO; }
    public String getCEP()                { return m_CEP; }
    public String getCIDADE()             { return m_CIDADE; }
    public String getESTADO()             { return m_ESTADO; }
    public String getCNPJ()               { return m_CNPJ; }
    public String getCGC()                { return m_CNPJ; }
    public String getINSCRICAOESTADUAL()  { return m_INSCRICAOESTADUAL; }
    public String getINSCRICAOMUNICIPAL() { return m_INSCRICAOMUNICIPAL; }
    public String getJUNTACOMERCIAL()     { return m_JUNTACOMERCIAL; }
}

class ParamFixosColumnData {

    public String m_title;
    public int m_width;
    public int m_alignment;

    ParamFixosColumnData(String title, int width, int alignment) {
        this.m_title     = title;
        this.m_width     = width;
        this.m_alignment = alignment;
    }
}
