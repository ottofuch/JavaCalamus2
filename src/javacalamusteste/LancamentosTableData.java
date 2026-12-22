package javacalamusteste;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Enumeration;
import java.util.Vector;
import javax.swing.JLabel;
import javax.swing.table.AbstractTableModel;

/**
 * TableModel para a tabela lancamentos no banco H2 (Calamus).
 * Compativel com Java 17 LTS: sem Firebird, sem SQLite, sem java.sql.Date e sem SimpleDateFormat.
 */
public class LancamentosTableData extends AbstractTableModel {

    public static final String SQL_PADRAO =
            "SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo, "
            + "valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula, "
            + "nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida "
            + "FROM lancamentos ORDER BY clave";

    public static final LancamentosColumnData[] m_columns = {
        new LancamentosColumnData("CLAVE",               80,  JLabel.RIGHT),
        new LancamentosColumnData("DATALANCAM",          95,  JLabel.CENTER),
        new LancamentosColumnData("DEBITOREDUZIDO",      90,  JLabel.RIGHT),
        new LancamentosColumnData("DEBITOLONGO",        120,  JLabel.LEFT),
        new LancamentosColumnData("CREDITOREDUZIDO",     90,  JLabel.RIGHT),
        new LancamentosColumnData("CREDITOLONGO",       120,  JLabel.LEFT),
        new LancamentosColumnData("VALORDEBITO",        110,  JLabel.RIGHT),
        new LancamentosColumnData("VALORCREDITO",       110,  JLabel.RIGHT),
        new LancamentosColumnData("CODIGOHISTORICO",     90,  JLabel.RIGHT),
        new LancamentosColumnData("COMPLEMENTO",        220,  JLabel.LEFT),
        new LancamentosColumnData("NAOPRIMEIRAFORMULA",  90,  JLabel.RIGHT),
        new LancamentosColumnData("NOMECONTADEBITO",    190,  JLabel.LEFT),
        new LancamentosColumnData("NOMECONTACREDITO",   190,  JLabel.LEFT),
        new LancamentosColumnData("TEXTOCODIGOHISTORIO",200,  JLabel.LEFT),
        new LancamentosColumnData("VALORPARTIDA",       110,  JLabel.RIGHT)
    };

    public Vector<LancamentosData> m_vector = new Vector<>();

    public LancamentosTableData() {
    }

    public boolean estaVazio() {
        return m_vector == null || m_vector.isEmpty();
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

    public Enumeration<LancamentosData> getElementos() {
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
        LancamentosData row = m_vector.elementAt(nRow);
        return switch (nCol) {
            case 0  -> row.m_CLAVE;
            case 1  -> ValidadorData.formatarParaExibicao(row.m_DATALANCAM);
            case 2  -> row.m_DEBITOREDUZIDO;
            case 3  -> row.m_DEBITOLONGO;
            case 4  -> row.m_CREDITOREDUZIDO;
            case 5  -> row.m_CREDITOLONGO;
            case 6  -> row.m_VALORDEBITO;
            case 7  -> row.m_VALORCREDITO;
            case 8  -> row.m_CODIGOHISTORICO;
            case 9  -> row.m_COMPLEMENTO;
            case 10 -> row.m_NAOPRIMEIRAFORMULA;
            case 11 -> row.m_NOMECONTADEBITO;
            case 12 -> row.m_NOMECONTACREDITO;
            case 13 -> row.m_TEXTOCODIGOHISTORIO;
            case 14 -> row.m_VALORPARTIDA;
            default -> "";
        };
    }

    public Object getPosicaoAt(int nRow) {
        if (nRow < 0 || nRow >= getRowCount()) {
            return null;
        }
        return m_vector.elementAt(nRow);
    }

    public LancamentosDados getDadosAt(int nRow) {
        if (nRow < 0 || nRow >= getRowCount()) {
            return null;
        }
        return m_vector.elementAt(nRow).toDados();
    }

    public Object getPosicao(int intPosicao) {
        if (intPosicao < 0 || intPosicao >= getRowCount()) {
            return null;
        }
        return m_vector.get(intPosicao);
    }

    public String getTitle() {
        return "Lançamentos (" + getRowCount() + " registros)";
    }

    /**
     * Localiza o índice no vetor pela clave, ou retorna -1 se não encontrado.
     */
    public int acharPorClave(long clave) {
        if (m_vector == null || clave <= 0) {
            return -1;
        }
        for (int i = 0; i < m_vector.size(); i++) {
            LancamentosData item = m_vector.get(i);
            if (item != null && item.getCLAVE() != null && item.getCLAVE() == clave) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Carrega todos os lançamentos ordenados por clave a partir do banco H2.
     */
    public void carregarTodos() throws SQLException {
        retrieveDataPCLTD(SQL_PADRAO);
    }

    /**
     * Carrega lançamentos no H2 usando PreparedStatement e try-with-resources.
     */
    public void retrieveDataPCLTD(String strConsultaSQL) throws SQLException {
        retrieveDataPCLTD(strConsultaSQL, null);
    }

    public void retrieveDataPCLTD(String strConsultaSQL, Connection con) throws SQLException {
        m_vector = new Vector<>();
        String sql = (strConsultaSQL == null || strConsultaSQL.isBlank())
                ? SQL_PADRAO
                : strConsultaSQL;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível estabelecer conexão com o banco H2.");
            }
            try (PreparedStatement pst = conn.prepareStatement(sql);
                 ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    m_vector.addElement(lerRegistro(rs));
                }
            }
        }
        fireTableDataChanged();
    }

    /**
     * Carrega lançamentos no H2 usando PreparedStatement parametrizado e try-with-resources.
     */
    public void retrieveDataComParametros(String sql, Object... parametros) throws SQLException {
        m_vector = new Vector<>();
        String consulta = (sql == null || sql.isBlank()) ? SQL_PADRAO : sql;

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível estabelecer conexão com o banco H2.");
            }
            conn.setReadOnly(true);
            try (PreparedStatement pst = conn.prepareStatement(consulta)) {
                if (parametros != null) {
                    for (int i = 0; i < parametros.length; i++) {
                        Object p = parametros[i];
                        if (p instanceof Integer val) {
                            pst.setInt(i + 1, val);
                        } else if (p instanceof Long val) {
                            pst.setLong(i + 1, val);
                        } else if (p instanceof BigDecimal val) {
                            pst.setBigDecimal(i + 1, val);
                        } else {
                            pst.setString(i + 1, p == null ? "" : p.toString());
                        }
                    }
                }
                try (ResultSet rs = pst.executeQuery()) {
                    while (rs.next()) {
                        m_vector.addElement(lerRegistro(rs));
                    }
                }
            }
        }
        fireTableDataChanged();
    }

    private static LancamentosData lerRegistro(ResultSet rs) throws SQLException {
        long clave             = rs.getLong("clave");
        String dataBanco       = normalizarDataBanco(rs.getString("datalancam"));
        long debitoReduzido    = rs.getLong("debitoreduzido");
        String debitoLongo     = limpar(rs.getString("debitolongo"));
        long creditoReduzido   = rs.getLong("creditoreduzido");
        String creditoLongo    = limpar(rs.getString("creditolongo"));
        BigDecimal vDeb        = rs.getBigDecimal("valordebito");
        BigDecimal vCred       = rs.getBigDecimal("valorcredito");
        int codHistorico       = rs.getInt("codigohistorico");
        String complemento     = limpar(rs.getString("complemento"));
        long naoPrimeira       = rs.getLong("naoprimeiraformula");
        String nomeDebito      = limpar(rs.getString("nomecontadebito"));
        String nomeCredito     = limpar(rs.getString("nomecontacredito"));
        String textoHistorico  = limpar(rs.getString("textocodigohistorio"));
        String valorPartida    = limpar(rs.getString("valorpartida"));

        double valorDebito  = vDeb == null ? 0.0 : vDeb.setScale(2, RoundingMode.HALF_UP).doubleValue();
        double valorCredito = vCred == null ? 0.0 : vCred.setScale(2, RoundingMode.HALF_UP).doubleValue();

        return new LancamentosData(
                clave,
                dataBanco,
                debitoReduzido,
                debitoLongo,
                creditoReduzido,
                creditoLongo,
                valorDebito,
                valorCredito,
                codHistorico,
                complemento,
                naoPrimeira,
                nomeDebito,
                nomeCredito,
                textoHistorico,
                valorPartida
        );
    }

    /**
     * Grava os lançamentos atualmente carregados na tabela auxiliar Lancamaux do H2.
     */
    public int salvarPlanilhaEmLancamAux(Connection con) throws SQLException {
        String sql = """
                INSERT INTO Lancamaux (
                    clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                    valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                    nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                for (LancamentosData p : m_vector) {
                    ps.setLong(1, p.getCLAVE());
                    ps.setString(2, normalizarDataBanco(p.getDATALANCAM()));
                    ps.setInt(3, p.getDEBITOREDUZIDO().intValue());
                    ps.setString(4, limpar(p.getDEBITOLONGO()));
                    ps.setInt(5, p.getCREDITOREDUZIDO().intValue());
                    ps.setString(6, limpar(p.getCREDITOLONGO()));
                    ps.setBigDecimal(7, BigDecimal.valueOf(p.getVALORDEBITO()).setScale(2, RoundingMode.HALF_UP));
                    ps.setBigDecimal(8, BigDecimal.valueOf(p.getVALORCREDITO()).setScale(2, RoundingMode.HALF_UP));
                    ps.setInt(9, p.getCODIGOHISTORICO());
                    ps.setString(10, truncar(limpar(p.getCOMPLEMENTO()), 70));
                    ps.setLong(11, p.getNAOPRIMEIRAFORMULA());
                    ps.setString(12, truncar(limpar(p.getNOMECONTADEBITO()), 40));
                    ps.setString(13, truncar(limpar(p.getNOMECONTACREDITO()), 40));
                    ps.setString(14, truncar(limpar(p.getTEXTOCODIGOHISTORIO()), 60));
                    ps.setString(15, truncar(limpar(p.getVALORPARTIDA()), 20));
                    ps.executeUpdate();
                }
            }
        }
        return 0;
    }

    /**
     * Exporta os lançamentos carregados para arquivo delimitado por '|'.
     */
    public void exportarParaPlanilha(String strNomeDoArquivoPlanilha) throws SQLException {
        if (strNomeDoArquivoPlanilha == null || strNomeDoArquivoPlanilha.isBlank()) {
            return;
        }
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(strNomeDoArquivoPlanilha, StandardCharsets.UTF_8))) {
            writer.write("CLAVE|DATALANCAM|DEBITOREDUZIDO|DEBITOLONGO|CREDITOREDUZIDO|CREDITOLONGO|"
                    + "VALORDEBITO|VALORCREDITO|CODIGOHISTORICO|COMPLEMENTO|NAOPRIMEIRAFORMULA|"
                    + "NOMECONTADEBITO|NOMECONTACREDITO|TEXTOCODIGOHISTORIO|VALORPARTIDA\n");

            for (LancamentosData p : m_vector) {
                String dataExib = ValidadorData.formatarParaExibicao(p.getDATALANCAM());
                String vDeb = formatarValorVirgula(p.getVALORDEBITO());
                String vCred = formatarValorVirgula(p.getVALORCREDITO());
                writer.write(p.getCLAVE() + "|"
                        + dataExib + "|"
                        + p.getDEBITOREDUZIDO() + "|"
                        + limpar(p.getDEBITOLONGO()) + "|"
                        + p.getCREDITOREDUZIDO() + "|"
                        + limpar(p.getCREDITOLONGO()) + "|"
                        + vDeb + "|"
                        + vCred + "|"
                        + p.getCODIGOHISTORICO() + "|"
                        + limpar(p.getCOMPLEMENTO()) + "|"
                        + p.getNAOPRIMEIRAFORMULA() + "|"
                        + limpar(p.getNOMECONTADEBITO()) + "|"
                        + limpar(p.getNOMECONTACREDITO()) + "|"
                        + limpar(p.getTEXTOCODIGOHISTORIO()) + "|"
                        + limpar(p.getVALORPARTIDA()) + "\n");
            }
        } catch (IOException e) {
            System.err.println("Erro ao exportar planilha de lançamentos: " + e.getMessage());
        }
    }

    private static String normalizarDataBanco(String dataBruta) {
        String limpa = limpar(dataBruta);
        String convertida = ValidadorData.paraAAAAMMDD(limpa);
        return convertida != null ? convertida : limpa;
    }

    private static String formatarValorVirgula(Double valor) {
        BigDecimal bd = BigDecimal.valueOf(valor == null ? 0.0 : valor).setScale(2, RoundingMode.HALF_UP);
        return bd.toPlainString().replace('.', ',');
    }

    private static String limpar(String s) {
        return s == null ? "" : s.trim();
    }

    private static String truncar(String s, int max) {
        return s.length() > max ? s.substring(0, max) : s;
    }
}

class LancamentosColumnData {

    public String m_title;
    public int    m_width;
    public int    m_alignment;

    LancamentosColumnData(String title, int width, int alignment) {
        this.m_title     = title;
        this.m_width     = width;
        this.m_alignment = alignment;
    }
}
