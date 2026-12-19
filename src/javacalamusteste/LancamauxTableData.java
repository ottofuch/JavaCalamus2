package javacalamusteste;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Vector;
import javax.swing.JLabel;
import javax.swing.table.AbstractTableModel;

/**
 * TableModel e estrutura de dados da tabela Lancamaux no banco H2 (Calamus).
 * Compativel com Java 17 LTS: sem Firebird, sem SQLite, sem java.sql.Date/SimpleDateFormat
 * e utilizando BigDecimal para todos os calculos monetarios.
 */
public class LancamauxTableData extends AbstractTableModel {

    public static final String SQL_PADRAO =
            "SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo, "
            + "valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula, "
            + "nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida "
            + "FROM Lancamaux ORDER BY clave";

    public static final LancamauxColumnData[] m_columns = {
        new LancamauxColumnData("CLAVE",               80,  JLabel.RIGHT),
        new LancamauxColumnData("DATALANCAM",          95,  JLabel.CENTER),
        new LancamauxColumnData("DEBITOREDUZIDO",      90,  JLabel.RIGHT),
        new LancamauxColumnData("DEBITOLONGO",        120,  JLabel.LEFT),
        new LancamauxColumnData("CREDITOREDUZIDO",     90,  JLabel.RIGHT),
        new LancamauxColumnData("CREDITOLONGO",       120,  JLabel.LEFT),
        new LancamauxColumnData("VALORDEBITO",        110,  JLabel.RIGHT),
        new LancamauxColumnData("VALORCREDITO",       110,  JLabel.RIGHT),
        new LancamauxColumnData("CODIGOHISTORICO",     90,  JLabel.RIGHT),
        new LancamauxColumnData("COMPLEMENTO",        220,  JLabel.LEFT),
        new LancamauxColumnData("NAOPRIMEIRAFORMULA",  90,  JLabel.RIGHT),
        new LancamauxColumnData("NOMECONTADEBITO",    190,  JLabel.LEFT),
        new LancamauxColumnData("NOMECONTACREDITO",   190,  JLabel.LEFT),
        new LancamauxColumnData("TEXTOCODIGOHISTORIO",200,  JLabel.LEFT),
        new LancamauxColumnData("VALORPARTIDA",       110,  JLabel.RIGHT)
    };

    public Vector<LancamauxData> m_vector = new Vector<>();

    public LancamauxTableData() {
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

    public Enumeration<LancamauxData> getElementos() {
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
        LancamauxData row = m_vector.elementAt(nRow);
        return switch (nCol) {
            case 0  -> row.m_CLAVE;
            case 1  -> ValidadorData.formatarParaExibicao(row.m_DATALANCAM);
            case 2  -> row.m_DEBITOREDUZIDO;
            case 3  -> row.m_DEBITOLONGO;
            case 4  -> row.m_CREDITOREDUZIDO;
            case 5  -> row.m_CREDITOLONGO;
            case 6  -> row.m_valorDebitoBD;
            case 7  -> row.m_valorCreditoBD;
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

    public Object getPosicao(int intPosicao) {
        if (intPosicao < 0 || intPosicao >= getRowCount()) {
            return null;
        }
        return m_vector.get(intPosicao);
    }

    public LancamentosDados getDadosAt(int nRow) {
        if (nRow < 0 || nRow >= getRowCount()) {
            return null;
        }
        return m_vector.elementAt(nRow).toDados();
    }

    public List<LancamentosDados> getTodosDados() {
        List<LancamentosDados> lista = new ArrayList<>(getRowCount());
        for (LancamauxData item : m_vector) {
            if (item != null) {
                lista.add(item.toDados());
            }
        }
        return lista;
    }

    public String getTitle() {
        return "LancamAux (" + getRowCount() + " registros)";
    }

    /**
     * Localiza o indice no vetor pela clave, ou retorna -1 se nao encontrado.
     */
    public int acharPorClave(long clave) {
        if (m_vector == null || clave <= 0) {
            return -1;
        }
        for (int i = 0; i < m_vector.size(); i++) {
            LancamauxData item = m_vector.get(i);
            if (item != null && item.getCLAVE() != null && item.getCLAVE() == clave) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Soma os debitos dos registros NAO excluidos logicamente (naoprimeiraformula >= 0) em BigDecimal.
     */
    public BigDecimal somarDebitosAtivos() {
        BigDecimal total = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        for (LancamauxData item : m_vector) {
            if (item != null && !item.isExcluidoLogicamente()) {
                total = total.add(item.getValorDebitoBD());
            }
        }
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Soma os creditos dos registros NAO excluidos logicamente (naoprimeiraformula >= 0) em BigDecimal.
     */
    public BigDecimal somarCreditosAtivos() {
        BigDecimal total = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        for (LancamauxData item : m_vector) {
            if (item != null && !item.isExcluidoLogicamente()) {
                total = total.add(item.getValorCreditoBD());
            }
        }
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calcula Diferenca = Soma Debitos - Soma Creditos dos registros ativos em BigDecimal.
     */
    public BigDecimal calcularDiferencaAtivos() {
        return somarDebitosAtivos().subtract(somarCreditosAtivos()).setScale(2, RoundingMode.HALF_UP);
    }

    public int contarRegistrosAtivos() {
        int count = 0;
        for (LancamauxData item : m_vector) {
            if (item != null && !item.isExcluidoLogicamente()) {
                count++;
            }
        }
        return count;
    }

    public int contarRegistrosExcluidos() {
        int count = 0;
        for (LancamauxData item : m_vector) {
            if (item != null && item.isExcluidoLogicamente()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Carrega todos os registros da tabela Lancamaux ordenados por clave a partir do H2.
     */
    public void carregarTodos() throws SQLException {
        retrieveDataPCLTD(SQL_PADRAO);
    }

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

    private static LancamauxData lerRegistro(ResultSet rs) throws SQLException {
        long clave             = rs.getLong("clave");
        String dataBanco       = normalizarDataBanco(rs.getString("datalancam"));
        long debitoReduzido    = rs.getLong("debitoreduzido");
        String debitoLongo     = limpar(rs.getString("debitolongo"));
        long creditoReduzido   = rs.getLong("creditoreduzido");
        String creditoLongo    = limpar(rs.getString("creditolongo"));
        BigDecimal vDeb        = normalizarValor(rs.getBigDecimal("valordebito"));
        BigDecimal vCred       = normalizarValor(rs.getBigDecimal("valorcredito"));
        int codHistorico       = rs.getInt("codigohistorico");
        String complemento     = limpar(rs.getString("complemento"));
        long naoPrimeira       = rs.getLong("naoprimeiraformula");
        String nomeDebito      = limpar(rs.getString("nomecontadebito"));
        String nomeCredito     = limpar(rs.getString("nomecontacredito"));
        String textoHistorico  = limpar(rs.getString("textocodigohistorio"));
        String valorPartida    = limpar(rs.getString("valorpartida"));

        return new LancamauxData(
                clave,
                dataBanco,
                debitoReduzido,
                debitoLongo,
                creditoReduzido,
                creditoLongo,
                vDeb,
                vCred,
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
     * Renumera as claves e o CNPF dos registros atualmente carregados em Lancamaux
     * a partir de lngClaveMaximaLancamentos + 1 (usado pelo modo Molde).
     */
    public int incluirClavesDoMolde(Connection con, long lngClaveMaximaLancamentos) {
        if (m_vector == null || m_vector.isEmpty()) {
            return 0;
        }
        long novaBase = lngClaveMaximaLancamentos + 1L;
        long novoCnpf = novaBase;

        String sqlUpdate = "UPDATE Lancamaux SET clave = ?, naoprimeiraformula = ? WHERE clave = ?";
        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                return 304;
            }
            boolean autoCommitAnterior = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try {
                // Passo 1: desloca claves para valores temporarios negativos evitando colisao de PK
                long tempClave = -1L;
                List<Long> clavesTemporarias = new ArrayList<>(m_vector.size());
                try (PreparedStatement ps = conn.prepareStatement(sqlUpdate)) {
                    for (LancamauxData item : m_vector) {
                        ps.setLong(1, tempClave);
                        ps.setLong(2, novoCnpf);
                        ps.setLong(3, item.getCLAVE());
                        ps.executeUpdate();
                        clavesTemporarias.add(tempClave);
                        tempClave--;
                    }
                }
                // Passo 2: aplica as claves definitivas sequenciais
                long claveAtual = novaBase;
                try (PreparedStatement ps = conn.prepareStatement(sqlUpdate)) {
                    for (Long chaveTemp : clavesTemporarias) {
                        ps.setLong(1, claveAtual++);
                        ps.setLong(2, novoCnpf);
                        ps.setLong(3, chaveTemp);
                        ps.executeUpdate();
                    }
                }
                conn.commit();
                return 0;
            } catch (SQLException e) {
                conn.rollback();
                System.err.println("Erro ao renumerar claves do Molde em Lancamaux: " + e.getMessage());
                return 304;
            } finally {
                conn.setAutoCommit(autoCommitAnterior);
            }
        } catch (SQLException e) {
            System.err.println("Erro de conexão ao renumerar Molde: " + e.getMessage());
            return 304;
        }
    }

    private static String normalizarDataBanco(String dataBruta) {
        String limpa = limpar(dataBruta);
        String convertida = ValidadorData.paraAAAAMMDD(limpa);
        return convertida != null ? convertida : limpa;
    }

    private static BigDecimal normalizarValor(BigDecimal valor) {
        return (valor == null ? BigDecimal.ZERO : valor).setScale(2, RoundingMode.HALF_UP);
    }

    private static String limpar(String s) {
        return s == null ? "" : s.trim();
    }
}

class LancamauxData {

    public Long       m_CLAVE;
    public String     m_DATALANCAM; // VARCHAR(8) AAAAMMDD
    public Long       m_DEBITOREDUZIDO;
    public String     m_DEBITOLONGO;
    public Long       m_CREDITOREDUZIDO;
    public String     m_CREDITOLONGO;
    public Double     m_VALORDEBITO;
    public Double     m_VALORCREDITO;
    public BigDecimal m_valorDebitoBD;
    public BigDecimal m_valorCreditoBD;
    public Integer    m_CODIGOHISTORICO;
    public String     m_COMPLEMENTO;
    public Long       m_NAOPRIMEIRAFORMULA;
    public String     m_NOMECONTADEBITO;
    public String     m_NOMECONTACREDITO;
    public String     m_TEXTOCODIGOHISTORIO;
    public String     m_VALORPARTIDA;

    public LancamauxData(
            long CLAVE,
            String DATALANCAM,
            long DEBITOREDUZIDO,
            String DEBITOLONGO,
            long CREDITOREDUZIDO,
            String CREDITOLONGO,
            BigDecimal VALORDEBITO,
            BigDecimal VALORCREDITO,
            int CODIGOHISTORICO,
            String COMPLEMENTO,
            long NAOPRIMEIRAFORMULA,
            String NOMECONTADEBITO,
            String NOMECONTACREDITO,
            String TEXTOCODIGOHISTORIO,
            String VALORPARTIDA) {
        this.m_CLAVE               = CLAVE;
        this.m_DATALANCAM          = limpar(DATALANCAM);
        this.m_DEBITOREDUZIDO      = DEBITOREDUZIDO;
        this.m_DEBITOLONGO         = limpar(DEBITOLONGO);
        this.m_CREDITOREDUZIDO     = CREDITOREDUZIDO;
        this.m_CREDITOLONGO        = limpar(CREDITOLONGO);
        this.m_valorDebitoBD       = normalizarValor(VALORDEBITO);
        this.m_valorCreditoBD      = normalizarValor(VALORCREDITO);
        this.m_VALORDEBITO         = this.m_valorDebitoBD.doubleValue();
        this.m_VALORCREDITO        = this.m_valorCreditoBD.doubleValue();
        this.m_CODIGOHISTORICO     = CODIGOHISTORICO;
        this.m_COMPLEMENTO         = limpar(COMPLEMENTO);
        this.m_NAOPRIMEIRAFORMULA  = NAOPRIMEIRAFORMULA;
        this.m_NOMECONTADEBITO     = limpar(NOMECONTADEBITO);
        this.m_NOMECONTACREDITO    = limpar(NOMECONTACREDITO);
        this.m_TEXTOCODIGOHISTORIO = limpar(TEXTOCODIGOHISTORIO);
        this.m_VALORPARTIDA        = limpar(VALORPARTIDA);
    }

    public LancamauxData(
            long CLAVE,
            String DATALANCAM,
            long DEBITOREDUZIDO,
            String DEBITOLONGO,
            long CREDITOREDUZIDO,
            String CREDITOLONGO,
            double VALORDEBITO,
            double VALORCREDITO,
            int CODIGOHISTORICO,
            String COMPLEMENTO,
            long NAOPRIMEIRAFORMULA,
            String NOMECONTADEBITO,
            String NOMECONTACREDITO,
            String TEXTOCODIGOHISTORIO,
            String VALORPARTIDA) {
        this(
                CLAVE, DATALANCAM, DEBITOREDUZIDO, DEBITOLONGO, CREDITOREDUZIDO, CREDITOLONGO,
                BigDecimal.valueOf(VALORDEBITO).setScale(2, RoundingMode.HALF_UP),
                BigDecimal.valueOf(VALORCREDITO).setScale(2, RoundingMode.HALF_UP),
                CODIGOHISTORICO, COMPLEMENTO, NAOPRIMEIRAFORMULA,
                NOMECONTADEBITO, NOMECONTACREDITO, TEXTOCODIGOHISTORIO, VALORPARTIDA
        );
    }

    public boolean isExcluidoLogicamente() {
        return m_NAOPRIMEIRAFORMULA != null && m_NAOPRIMEIRAFORMULA < 0L;
    }

    public LancamentosDados toDados() {
        return new LancamentosDados(
                m_CLAVE == null ? 0L : m_CLAVE,
                m_DATALANCAM,
                m_DEBITOREDUZIDO == null ? 0 : m_DEBITOREDUZIDO.intValue(),
                m_DEBITOLONGO,
                m_CREDITOREDUZIDO == null ? 0 : m_CREDITOREDUZIDO.intValue(),
                m_CREDITOLONGO,
                getValorDebitoBD(),
                getValorCreditoBD(),
                m_CODIGOHISTORICO == null ? 0 : m_CODIGOHISTORICO,
                m_COMPLEMENTO,
                m_NAOPRIMEIRAFORMULA == null ? 0L : m_NAOPRIMEIRAFORMULA,
                m_NOMECONTADEBITO,
                m_NOMECONTACREDITO,
                m_TEXTOCODIGOHISTORIO,
                m_VALORPARTIDA
        );
    }

    public Long getCLAVE() { return m_CLAVE; }
    public String getDATALANCAM() { return m_DATALANCAM; }
    public Long getDEBITOREDUZIDO() { return m_DEBITOREDUZIDO; }
    public String getDEBITOLONGO() { return m_DEBITOLONGO; }
    public Long getCREDITOREDUZIDO() { return m_CREDITOREDUZIDO; }
    public String getCREDITOLONGO() { return m_CREDITOLONGO; }
    public Double getVALORDEBITO() { return m_VALORDEBITO; }
    public Double getVALORCREDITO() { return m_VALORCREDITO; }
    public BigDecimal getValorDebitoBD() { return normalizarValor(m_valorDebitoBD); }
    public BigDecimal getValorCreditoBD() { return normalizarValor(m_valorCreditoBD); }
    public Integer getCODIGOHISTORICO() { return m_CODIGOHISTORICO; }
    public String getCOMPLEMENTO() { return m_COMPLEMENTO; }
    public Long getNAOPRIMEIRAFORMULA() { return m_NAOPRIMEIRAFORMULA; }
    public String getNOMECONTADEBITO() { return m_NOMECONTADEBITO; }
    public String getNOMECONTACREDITO() { return m_NOMECONTACREDITO; }
    public String getTEXTOCODIGOHISTORIO() { return m_TEXTOCODIGOHISTORIO; }
    public String getVALORPARTIDA() { return m_VALORPARTIDA; }

    private static BigDecimal normalizarValor(BigDecimal v) {
        return (v == null ? BigDecimal.ZERO : v).setScale(2, RoundingMode.HALF_UP);
    }

    private static String limpar(String s) {
        return s == null ? "" : s.trim();
    }
}

class LancamauxColumnData {

    public String m_title;
    public int    m_width;
    public int    m_alignment;

    LancamauxColumnData(String title, int width, int alignment) {
        this.m_title     = title;
        this.m_width     = width;
        this.m_alignment = alignment;
    }
}
