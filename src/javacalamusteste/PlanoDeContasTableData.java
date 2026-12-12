package javacalamusteste;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Enumeration;
import java.util.Vector;
import javax.swing.JLabel;
import javax.swing.table.AbstractTableModel;

/**
 * TableModel para a tabela planodecontas no banco H2 (Calamus).
 * Compativel com Java 17 LTS: sem Firebird, sem SQLite e sem java.sql.Date/SimpleDateFormat.
 */
public class PlanoDeContasTableData extends AbstractTableModel {

    public static final PlanContColumnData[] m_columns = {
        new PlanContColumnData("Cód. Red.",     70, JLabel.RIGHT),
        new PlanContColumnData("Tipo",          45, JLabel.CENTER),
        new PlanContColumnData("Classificação", 125, JLabel.LEFT),
        new PlanContColumnData("Nome da Conta", 250, JLabel.LEFT),
        new PlanContColumnData("Saldo Inic.",   75, JLabel.RIGHT),
        new PlanContColumnData("Grau",          45, JLabel.CENTER),
        new PlanContColumnData("Data Inic.",    85, JLabel.CENTER),
        new PlanContColumnData("Data Fin.",     85, JLabel.CENTER),
        new PlanContColumnData("Sald.Inic.Deb", 95, JLabel.RIGHT),
        new PlanContColumnData("Sald.Inic.Cred",95, JLabel.RIGHT),
        new PlanContColumnData("Mov. Deb",      95, JLabel.RIGHT),
        new PlanContColumnData("Mov. Cred",     95, JLabel.RIGHT),
        new PlanContColumnData("Sald.Fin.Deb",  95, JLabel.RIGHT),
        new PlanContColumnData("Sald.Fin.Cred", 95, JLabel.RIGHT)
    };

    public Vector<PlanContData> m_vector = new Vector<>();

    public PlanoDeContasTableData() {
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

    public Enumeration<PlanContData> getElementos() {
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
        PlanContData row = m_vector.elementAt(nRow);
        return switch (nCol) {
            case 0  -> row.m_CODIGOREDUZIDO;
            case 1  -> row.m_TIPODECONTA;
            case 2  -> row.m_CODIGODECLASSIFICACAO;
            case 3  -> row.m_NOMEDACONTA;
            case 4  -> row.m_SALDOINICIACAO;
            case 5  -> row.m_GRAU;
            case 6  -> ValidadorData.formatarParaExibicao(row.m_DATAINIC);
            case 7  -> ValidadorData.formatarParaExibicao(row.m_DATAFIN);
            case 8  -> row.m_SALDINICDEB;
            case 9  -> row.m_SALDINICCRED;
            case 10 -> row.m_MOVDEB;
            case 11 -> row.m_MOVCRED;
            case 12 -> row.m_SALDFINDEB;
            case 13 -> row.m_SALDFINCRED;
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
        return "Plano de Contas (" + getRowCount() + " contas)";
    }

    /**
     * Carrega as contas usando a consulta informada (ou consulta padrão ordenada por codigoreduzido)
     * diretamente do banco H2 via SelectApp, PreparedStatement e try-with-resources.
     */
    public void retrieveDataPCLTD(String strConsultaSQL) throws SQLException {
        retrieveDataPCLTD(strConsultaSQL, null);
    }

    public void retrieveDataPCLTD(String strConsultaSQL, Connection con) throws SQLException {
        m_vector = new Vector<>();
        String sql = (strConsultaSQL == null || strConsultaSQL.isBlank())
                ? "SELECT codigoreduzido, TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA, "
                        + "SALDOINICIACAO, GRAU, DATAINIC, DATAFIN, "
                        + "SALDINICDEB, SALDINICCRED, MOVDEB, MOVCRED, SALDFINDEB, SALDFINCRED "
                        + "FROM planodecontas ORDER BY codigoreduzido"
                : strConsultaSQL;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2.");
            }
            try (PreparedStatement pst = conn.prepareStatement(sql);
                 ResultSet rs = pst.executeQuery()) {
                lerResultSet(rs);
            }
        }
        fireTableDataChanged();
    }

    /**
     * Carrega contas filtradas por parâmetro seguro (usado por telas de busca com LIKE).
     */
    public void retrieveDataComFiltro(String sqlComParametro, Object parametro) throws SQLException {
        m_vector = new Vector<>();
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2.");
            }
            try (PreparedStatement pst = conn.prepareStatement(sqlComParametro)) {
                if (parametro instanceof Integer i) {
                    pst.setInt(1, i);
                } else {
                    pst.setString(1, parametro == null ? "" : parametro.toString());
                }
                try (ResultSet rs = pst.executeQuery()) {
                    lerResultSet(rs);
                }
            }
        }
        fireTableDataChanged();
    }

    private void lerResultSet(ResultSet rs) throws SQLException {
        while (rs.next()) {
            long codRed         = rs.getLong("codigoreduzido");
            String tipo         = PlanoContasDados.normalizarTipoConta(rs.getString("TIPODECONTA"));
            String codClassif   = limpar(rs.getString("CODIGODECLASSIFICACAO"));
            String nome         = limpar(rs.getString("NOMEDACONTA"));
            double saldoInic    = rs.getDouble("SALDOINICIACAO");
            long grau           = rs.getLong("GRAU");
            String dataInic     = limpar(rs.getString("DATAINIC"));
            String dataFin      = limpar(rs.getString("DATAFIN"));
            double saldInicDeb  = lerDecimal(rs, "SALDINICDEB");
            double saldInicCred = lerDecimal(rs, "SALDINICCRED");
            double movDeb       = lerDecimal(rs, "MOVDEB");
            double movCred      = lerDecimal(rs, "MOVCRED");
            double saldFinDeb   = lerDecimal(rs, "SALDFINDEB");
            double saldFinCred  = lerDecimal(rs, "SALDFINCRED");

            m_vector.addElement(new PlanContData(
                    codRed, tipo, codClassif, nome, saldoInic, grau,
                    dataInic, dataFin,
                    saldInicDeb, saldInicCred, movDeb, movCred, saldFinDeb, saldFinCred
            ));
        }
    }

    private static double lerDecimal(ResultSet rs, String col) throws SQLException {
        BigDecimal bd = rs.getBigDecimal(col);
        return bd == null ? 0.0 : bd.doubleValue();
    }

    private static String limpar(String s) {
        return s == null ? "" : s.trim();
    }

    /**
     * Localiza o índice no vetor pelo Código Reduzido, ou retorna -1 se não encontrado.
     */
    public int acharCodRed(String strCodRed) {
        if (strCodRed == null || strCodRed.isBlank()) {
            return -1;
        }
        try {
            long alvo = Long.parseLong(strCodRed.trim());
            for (int i = 0; i < m_vector.size(); i++) {
                if (m_vector.get(i).getCodigoReduzido().longValue() == alvo) {
                    return i;
                }
            }
        } catch (NumberFormatException ignored) {
            return -1;
        }
        return -1;
    }

    /**
     * Localiza o índice no vetor pelo Código de Classificação (Contábil), ou retorna -1 se não encontrado.
     */
    public int acharCodContabil(String strCodContabil) {
        if (strCodContabil == null || strCodContabil.isBlank()) {
            return -1;
        }
        String alvo = strCodContabil.trim();
        for (int i = 0; i < m_vector.size(); i++) {
            if (m_vector.get(i).getCodigoClassificacao().trim().equals(alvo)) {
                return i;
            }
        }
        return -1;
    }

    public int buscarMaiorCodigoReduzido() {
        return new UPlanoContas().apurarCodigoMaximoDaTabela();
    }

    public int apurarOMaiorCodRedLivre() {
        return new UPlanoContas().calcularProximoCodigoReduzido();
    }

    public int apurarOMaiorGrau() {
        return new UPlanoContas().apurarGrauMaximoDaTabela(null);
    }

    public int contagemDeRegistros() {
        return (int) new UPlanoContas().contarLinhasTabelaPlanoDeContas();
    }

    public int intGerarPeriodo(Connection con, String strDataInicial, String strDataFinal) {
        return new UPlanoContas().gerarPeriodoNovo(con, strDataInicial, strDataFinal);
    }
}

class PlanContData {

    public Long   m_CODIGOREDUZIDO;
    public String m_TIPODECONTA;
    public String m_CODIGODECLASSIFICACAO;
    public String m_NOMEDACONTA;
    public Double m_SALDOINICIACAO;
    public Long   m_GRAU;
    public String m_DATAINIC;
    public String m_DATAFIN;
    public Double m_SALDINICDEB;
    public Double m_SALDINICCRED;
    public Double m_MOVDEB;
    public Double m_MOVCRED;
    public Double m_SALDFINDEB;
    public Double m_SALDFINCRED;

    public PlanContData(
            long CODIGOREDUZIDO,
            String TIPODECONTA,
            String CODIGODECLASSIFICACAO,
            String NOMEDACONTA,
            double SALDOINICIACAO,
            long GRAU,
            String DATAINIC,
            String DATAFIN,
            double SALDINICDEB,
            double SALDINICCRED,
            double MOVDEB,
            double MOVCRED,
            double SALDFINDEB,
            double SALDFINCRED) {
        this.m_CODIGOREDUZIDO        = Long.valueOf(CODIGOREDUZIDO);
        this.m_TIPODECONTA           = TIPODECONTA == null ? "" : TIPODECONTA.trim();
        this.m_CODIGODECLASSIFICACAO = CODIGODECLASSIFICACAO == null ? "" : CODIGODECLASSIFICACAO.trim();
        this.m_NOMEDACONTA           = NOMEDACONTA == null ? "" : NOMEDACONTA.trim();
        this.m_SALDOINICIACAO        = Double.valueOf(SALDOINICIACAO);
        this.m_GRAU                  = Long.valueOf(GRAU);
        this.m_DATAINIC              = DATAINIC == null ? "" : DATAINIC.trim();
        this.m_DATAFIN               = DATAFIN == null ? "" : DATAFIN.trim();
        this.m_SALDINICDEB           = Double.valueOf(SALDINICDEB);
        this.m_SALDINICCRED          = Double.valueOf(SALDINICCRED);
        this.m_MOVDEB                = Double.valueOf(MOVDEB);
        this.m_MOVCRED               = Double.valueOf(MOVCRED);
        this.m_SALDFINDEB            = Double.valueOf(SALDFINDEB);
        this.m_SALDFINCRED           = Double.valueOf(SALDFINCRED);
    }

    public Long getCodigoReduzido()         { return m_CODIGOREDUZIDO; }
    public String getTipoDeConta()          { return m_TIPODECONTA; }
    public String getCodigoClassificacao()  { return m_CODIGODECLASSIFICACAO; }
    public String getNomeDaConta()          { return m_NOMEDACONTA; }
    public Double getSaldoIniciacao()       { return m_SALDOINICIACAO; }
    public Long getGrau()                   { return m_GRAU; }
    public String getDataInic()             { return m_DATAINIC; }
    public String getDataFin()              { return m_DATAFIN; }
    public Double getSaldInicDeb()          { return m_SALDINICDEB; }
    public Double getSaldInicCred()         { return m_SALDINICCRED; }
    public Double getMovDeb()               { return m_MOVDEB; }
    public Double getMovCred()              { return m_MOVCRED; }
    public Double getSaldFinDeb()           { return m_SALDFINDEB; }
    public Double getSaldFinCred()          { return m_SALDFINCRED; }
}

class PlanContColumnData {

    public String m_title;
    public int m_width;
    public int m_alignment;

    PlanContColumnData(String title, int width, int alignment) {
        this.m_title     = title;
        this.m_width     = width;
        this.m_alignment = alignment;
    }
}
