package javacalamusteste;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Enumeration;
import java.util.Vector;
import javax.swing.JLabel;
import javax.swing.table.AbstractTableModel;

/**
 * TableModel para consulta de lançamentos de uma conta analítica (F9 Consultar Contas)
 * no banco H2 (Calamus), em Java 17 LTS.
 *
 * Sem Firebird, sem SQLite, sem java.sql.Date/SimpleDateFormat e utilizando BigDecimal
 * para todos os cálculos de saldo acumulado.
 */
public class ConsultarContasTableData extends AbstractTableModel {

    private static final BigDecimal ZERO_MOEDA = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

    private static final String SQL_CONSULTA_CONTA = """
            SELECT clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo,
                   valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,
                   nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida
            FROM lancamentos
            WHERE (debitoreduzido = ? OR creditoreduzido = ?)
              AND datalancam >= ? AND datalancam <= ?
            ORDER BY datalancam, clave
            """;

    public static final LancamentosColumnData[] m_columns = {
        new LancamentosColumnData("CLAVE",               75,  JLabel.RIGHT),
        new LancamentosColumnData("DATALANCAM",          90,  JLabel.CENTER),
        new LancamentosColumnData("DEBITOLONGO",        115,  JLabel.LEFT),
        new LancamentosColumnData("CREDITOLONGO",       115,  JLabel.LEFT),
        new LancamentosColumnData("VALORDEBITO",        105,  JLabel.RIGHT),
        new LancamentosColumnData("VALORCREDITO",       105,  JLabel.RIGHT),
        new LancamentosColumnData("SALDO",              110,  JLabel.RIGHT),
        new LancamentosColumnData("TEXTOCODIGOHISTORIO",180,  JLabel.LEFT),
        new LancamentosColumnData("COMPLEMENTO",        220,  JLabel.LEFT),
        new LancamentosColumnData("DEBITOREDUZIDO",      85,  JLabel.RIGHT),
        new LancamentosColumnData("CREDITOREDUZIDO",     85,  JLabel.RIGHT),
        new LancamentosColumnData("NOMECONTADEBITO",    180,  JLabel.LEFT),
        new LancamentosColumnData("NOMECONTACREDITO",   180,  JLabel.LEFT),
        new LancamentosColumnData("NAOPRIMEIRAFORMULA",  85,  JLabel.RIGHT),
        new LancamentosColumnData("VALORPARTIDA",       100,  JLabel.RIGHT),
        new LancamentosColumnData("CODIGOHISTORICO",     85,  JLabel.RIGHT)
    };

    public Vector<ConsultarContasData> m_vector = new Vector<>();

    public ConsultarContasTableData() {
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

    public Enumeration<ConsultarContasData> getElementos() {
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
        ConsultarContasData row = m_vector.elementAt(nRow);
        return switch (nCol) {
            case 0  -> row.m_CLAVE;
            case 1  -> ValidadorData.formatarParaExibicao(row.m_DATALANCAM);
            case 2  -> row.m_DEBITOLONGO;
            case 3  -> row.m_CREDITOLONGO;
            case 4  -> row.m_valorDebitoBD;
            case 5  -> row.m_valorCreditoBD;
            case 6  -> row.m_saldoBD;
            case 7  -> row.m_TEXTOCODIGOHISTORIO;
            case 8  -> row.m_COMPLEMENTO;
            case 9  -> row.m_DEBITOREDUZIDO;
            case 10 -> row.m_CREDITOREDUZIDO;
            case 11 -> row.m_NOMECONTADEBITO;
            case 12 -> row.m_NOMECONTACREDITO;
            case 13 -> row.m_NAOPRIMEIRAFORMULA;
            case 14 -> row.m_VALORPARTIDA;
            case 15 -> row.m_CODIGOHISTORICO;
            default -> "";
        };
    }

    public ConsultarContasData getPosicaoAt(int nRow) {
        if (nRow < 0 || nRow >= getRowCount()) {
            return null;
        }
        return m_vector.elementAt(nRow);
    }

    public ConsultarContasData getPosicao(int intPosicao) {
        return getPosicaoAt(intPosicao);
    }

    public String getTitle() {
        return "Lançamentos da Conta (" + getRowCount() + " registros)";
    }

    /**
     * Carrega os lançamentos de uma conta analítica no período [dataInicioAAAAMMDD, dataFimAAAAMMDD],
     * calculando o saldo acumulado linha a linha com BigDecimal a partir de saldoInicial.
     */
    public void carregarMovimentosConta(
            int codRedConta,
            String dataInicioAAAAMMDD,
            String dataFimAAAAMMDD,
            BigDecimal saldoInicial) throws SQLException {

        m_vector = new Vector<>();
        BigDecimal saldoAcumulado = normalizarValor(saldoInicial);

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2.");
            }
            conn.setReadOnly(true);
            try (PreparedStatement ps = conn.prepareStatement(SQL_CONSULTA_CONTA)) {
                ps.setInt(1, codRedConta);
                ps.setInt(2, codRedConta);
                ps.setString(3, dataInicioAAAAMMDD);
                ps.setString(4, dataFimAAAAMMDD);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        saldoAcumulado = adicionarLinha(rs, codRedConta, saldoAcumulado);
                    }
                }
            }
        }
        fireTableDataChanged();
    }

    /**
     * Assinatura de compatibilidade sem conta selecionada.
     */
    public void retrieveDataPCLTD(String strConsultaSQL, Connection con) throws SQLException {
        retrieveDataPCLTD(strConsultaSQL, con, 0L, 0.0);
    }

    /**
     * Assinatura de compatibilidade com conta escolhida e saldo inicial.
     */
    public void retrieveDataPCLTD(
            String strConsultaSQL, Connection con, long lngContaEscolhida, double dblSaldoInicial)
            throws SQLException {

        m_vector = new Vector<>();
        String sql = (strConsultaSQL == null || strConsultaSQL.isBlank())
                ? LancamentosTableData.SQL_PADRAO
                : strConsultaSQL;
        BigDecimal saldoAcumulado = BigDecimal.valueOf(dblSaldoInicial).setScale(2, RoundingMode.HALF_UP);

        try (Connection conn = SelectApp.connect()) {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco H2.");
            }
            conn.setReadOnly(true);
            try (PreparedStatement pst = conn.prepareStatement(sql);
                 ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    saldoAcumulado = adicionarLinha(rs, lngContaEscolhida, saldoAcumulado);
                }
            }
        }
        fireTableDataChanged();
    }

    private BigDecimal adicionarLinha(ResultSet rs, long contaEscolhida, BigDecimal saldoAnterior)
            throws SQLException {

        long clave            = rs.getLong("clave");
        String dataBanco      = normalizarDataBanco(rs.getString("datalancam"));
        long debRed           = rs.getLong("debitoreduzido");
        String debLongo       = limpar(rs.getString("debitolongo"));
        long credRed          = rs.getLong("creditoreduzido");
        String credLongo      = limpar(rs.getString("creditolongo"));
        BigDecimal valDeb     = normalizarValor(rs.getBigDecimal("valordebito"));
        BigDecimal valCred    = normalizarValor(rs.getBigDecimal("valorcredito"));
        int codHist           = rs.getInt("codigohistorico");
        String complemento    = limpar(rs.getString("complemento"));
        long npf              = rs.getLong("naoprimeiraformula");
        String nomeDeb        = limpar(rs.getString("nomecontadebito"));
        String nomeCred       = limpar(rs.getString("nomecontacredito"));
        String textoHist      = limpar(rs.getString("textocodigohistorio"));
        String valorPartida   = limpar(rs.getString("valorpartida"));

        BigDecimal novoSaldo = saldoAnterior;
        if (contaEscolhida > 0L) {
            if (contaEscolhida == debRed) {
                novoSaldo = novoSaldo.add(valDeb);
            }
            if (contaEscolhida == credRed) {
                novoSaldo = novoSaldo.subtract(valCred);
            }
        } else {
            novoSaldo = novoSaldo.add(valDeb).subtract(valCred);
        }
        novoSaldo = novoSaldo.setScale(2, RoundingMode.HALF_UP);

        m_vector.addElement(new ConsultarContasData(
                clave, dataBanco, debRed, debLongo, credRed, credLongo,
                valDeb, valCred, codHist, complemento, npf,
                nomeDeb, nomeCred, textoHist, valorPartida, novoSaldo));
        return novoSaldo;
    }

    private static String normalizarDataBanco(String dataBruta) {
        String limpa = limpar(dataBruta);
        String convertida = ValidadorData.paraAAAAMMDD(limpa);
        return convertida != null ? convertida : limpa;
    }

    private static BigDecimal normalizarValor(BigDecimal valor) {
        return (valor == null ? ZERO_MOEDA : valor).setScale(2, RoundingMode.HALF_UP);
    }

    private static String limpar(String s) {
        return s == null ? "" : s.trim();
    }
}

class ConsultarContasData {

    public Long       m_CLAVE;
    public String     m_DATALANCAM;
    public String     m_DEBITOLONGO;
    public String     m_CREDITOLONGO;
    public Double     m_VALORDEBITO;
    public Double     m_VALORCREDITO;
    public Double     m_SALDO;
    public BigDecimal m_valorDebitoBD;
    public BigDecimal m_valorCreditoBD;
    public BigDecimal m_saldoBD;
    public String     m_TEXTOCODIGOHISTORIO;
    public String     m_COMPLEMENTO;
    public Long       m_DEBITOREDUZIDO;
    public Long       m_CREDITOREDUZIDO;
    public String     m_NOMECONTADEBITO;
    public String     m_NOMECONTACREDITO;
    public Long       m_NAOPRIMEIRAFORMULA;
    public String     m_VALORPARTIDA;
    public Integer    m_CODIGOHISTORICO;

    public ConsultarContasData(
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
            String VALORPARTIDA,
            BigDecimal SALDO) {
        this.m_CLAVE               = CLAVE;
        this.m_DATALANCAM          = limpar(DATALANCAM);
        this.m_DEBITOREDUZIDO      = DEBITOREDUZIDO;
        this.m_DEBITOLONGO         = limpar(DEBITOLONGO);
        this.m_CREDITOREDUZIDO     = CREDITOREDUZIDO;
        this.m_CREDITOLONGO        = limpar(CREDITOLONGO);
        this.m_valorDebitoBD       = normalizar(VALORDEBITO);
        this.m_valorCreditoBD      = normalizar(VALORCREDITO);
        this.m_saldoBD             = normalizar(SALDO);
        this.m_VALORDEBITO         = this.m_valorDebitoBD.doubleValue();
        this.m_VALORCREDITO        = this.m_valorCreditoBD.doubleValue();
        this.m_SALDO               = this.m_saldoBD.doubleValue();
        this.m_CODIGOHISTORICO     = CODIGOHISTORICO;
        this.m_COMPLEMENTO         = limpar(COMPLEMENTO);
        this.m_NAOPRIMEIRAFORMULA  = NAOPRIMEIRAFORMULA;
        this.m_NOMECONTADEBITO     = limpar(NOMECONTADEBITO);
        this.m_NOMECONTACREDITO    = limpar(NOMECONTACREDITO);
        this.m_TEXTOCODIGOHISTORIO = limpar(TEXTOCODIGOHISTORIO);
        this.m_VALORPARTIDA        = limpar(VALORPARTIDA);
    }

    public Long getCLAVE()                { return m_CLAVE; }
    public String getDATALANCAM()         { return m_DATALANCAM; }
    public Long getDEBITOREDUZIDO()       { return m_DEBITOREDUZIDO; }
    public String getDEBITOLONGO()        { return m_DEBITOLONGO; }
    public Long getCREDITOREDUZIDO()      { return m_CREDITOREDUZIDO; }
    public String getCREDITOLONGO()       { return m_CREDITOLONGO; }
    public Double getVALORDEBITO()        { return m_VALORDEBITO; }
    public Double getVALORCREDITO()       { return m_VALORCREDITO; }
    public Double getSALDO()              { return m_SALDO; }
    public BigDecimal getValorDebitoBD()  { return m_valorDebitoBD; }
    public BigDecimal getValorCreditoBD() { return m_valorCreditoBD; }
    public BigDecimal getSaldoBD()        { return m_saldoBD; }
    public Integer getCODIGOHISTORICO()   { return m_CODIGOHISTORICO; }
    public String getCOMPLEMENTO()        { return m_COMPLEMENTO; }
    public Long getNAOPRIMEIRAFORMULA()   { return m_NAOPRIMEIRAFORMULA; }
    public String getNOMECONTADEBITO()    { return m_NOMECONTADEBITO; }
    public String getNOMECONTACREDITO()   { return m_NOMECONTACREDITO; }
    public String getTEXTOCODIGOHISTORIO(){ return m_TEXTOCODIGOHISTORIO; }
    public String getVALORPARTIDA()       { return m_VALORPARTIDA; }

    private static BigDecimal normalizar(BigDecimal v) {
        return (v == null ? BigDecimal.ZERO : v).setScale(2, RoundingMode.HALF_UP);
    }

    private static String limpar(String s) {
        return s == null ? "" : s.trim();
    }
}
