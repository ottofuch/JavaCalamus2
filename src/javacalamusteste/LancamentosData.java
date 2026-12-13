package javacalamusteste;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Representação de linha de Lançamento Contábil para compatibilidade com TableModels
 * e telas auxiliares (Java 17 + Banco H2).
 * Sem java.util.Date, java.sql.Date ou campos específicos de SQLite.
 */
class LancamentosData {

    Long       m_CLAVE;
    String     m_DATALANCAM; // VARCHAR(8) AAAAMMDD
    Long       m_DEBITOREDUZIDO;
    String     m_DEBITOLONGO;
    Long       m_CREDITOREDUZIDO;
    String     m_CREDITOLONGO;
    Double     m_VALORDEBITO;
    Double     m_VALORCREDITO;
    Integer    m_CODIGOHISTORICO;
    String     m_COMPLEMENTO;
    Long       m_NAOPRIMEIRAFORMULA;
    String     m_NOMECONTADEBITO;
    String     m_NOMECONTACREDITO;
    String     m_TEXTOCODIGOHISTORIO;
    String     m_VALORPARTIDA;

    LancamentosData() {
        this.m_CLAVE               = 0L;
        this.m_DATALANCAM          = "";
        this.m_DEBITOREDUZIDO      = 0L;
        this.m_DEBITOLONGO         = "";
        this.m_CREDITOREDUZIDO     = 0L;
        this.m_CREDITOLONGO        = "";
        this.m_VALORDEBITO         = 0.0;
        this.m_VALORCREDITO        = 0.0;
        this.m_CODIGOHISTORICO     = 0;
        this.m_COMPLEMENTO         = "";
        this.m_NAOPRIMEIRAFORMULA  = 0L;
        this.m_NOMECONTADEBITO     = "";
        this.m_NOMECONTACREDITO    = "";
        this.m_TEXTOCODIGOHISTORIO = "";
        this.m_VALORPARTIDA        = "";
    }

    public LancamentosData(
            Long CLAVE,
            String DATALANCAM,
            Long DEBITOREDUZIDO,
            String DEBITOLONGO,
            Long CREDITOREDUZIDO,
            String CREDITOLONGO,
            Double VALORDEBITO,
            Double VALORCREDITO,
            Integer CODIGOHISTORICO,
            String COMPLEMENTO,
            Long NAOPRIMEIRAFORMULA,
            String NOMECONTADEBITO,
            String NOMECONTACREDITO,
            String TEXTOCODIGOHISTORIO,
            String VALORPARTIDA) {
        this.m_CLAVE               = CLAVE == null ? 0L : CLAVE;
        this.m_DATALANCAM          = limpar(DATALANCAM);
        this.m_DEBITOREDUZIDO      = DEBITOREDUZIDO == null ? 0L : DEBITOREDUZIDO;
        this.m_DEBITOLONGO         = limpar(DEBITOLONGO);
        this.m_CREDITOREDUZIDO     = CREDITOREDUZIDO == null ? 0L : CREDITOREDUZIDO;
        this.m_CREDITOLONGO        = limpar(CREDITOLONGO);
        this.m_VALORDEBITO         = VALORDEBITO == null ? 0.0 : VALORDEBITO;
        this.m_VALORCREDITO        = VALORCREDITO == null ? 0.0 : VALORCREDITO;
        this.m_CODIGOHISTORICO     = CODIGOHISTORICO == null ? 0 : CODIGOHISTORICO;
        this.m_COMPLEMENTO         = limpar(COMPLEMENTO);
        this.m_NAOPRIMEIRAFORMULA  = NAOPRIMEIRAFORMULA == null ? 0L : NAOPRIMEIRAFORMULA;
        this.m_NOMECONTADEBITO     = limpar(NOMECONTADEBITO);
        this.m_NOMECONTACREDITO    = limpar(NOMECONTACREDITO);
        this.m_TEXTOCODIGOHISTORIO = limpar(TEXTOCODIGOHISTORIO);
        this.m_VALORPARTIDA        = limpar(VALORPARTIDA);
    }

    public static LancamentosData fromDados(LancamentosDados d) {
        if (d == null) {
            return new LancamentosData();
        }
        return new LancamentosData(
                d.getClave(),
                d.getDatalancam(),
                (long) d.getDebitoreduzido(),
                d.getDebitolongo(),
                (long) d.getCreditoreduzido(),
                d.getCreditolongo(),
                d.getValordebito().doubleValue(),
                d.getValorcredito().doubleValue(),
                d.getCodigohistorico(),
                d.getComplemento(),
                d.getNaoprimeiraformula(),
                d.getNomecontadebito(),
                d.getNomecontacredito(),
                d.getTextocodigohistorio(),
                d.getValorpartida()
        );
    }

    public LancamentosDados toDados() {
        return new LancamentosDados(
                m_CLAVE == null ? 0L : m_CLAVE,
                m_DATALANCAM,
                m_DEBITOREDUZIDO == null ? 0 : m_DEBITOREDUZIDO.intValue(),
                m_DEBITOLONGO,
                m_CREDITOREDUZIDO == null ? 0 : m_CREDITOREDUZIDO.intValue(),
                m_CREDITOLONGO,
                BigDecimal.valueOf(m_VALORDEBITO == null ? 0.0 : m_VALORDEBITO)
                        .setScale(2, RoundingMode.HALF_UP),
                BigDecimal.valueOf(m_VALORCREDITO == null ? 0.0 : m_VALORCREDITO)
                        .setScale(2, RoundingMode.HALF_UP),
                m_CODIGOHISTORICO == null ? 0 : m_CODIGOHISTORICO,
                m_COMPLEMENTO,
                m_NAOPRIMEIRAFORMULA == null ? 0L : m_NAOPRIMEIRAFORMULA,
                m_NOMECONTADEBITO,
                m_NOMECONTACREDITO,
                m_TEXTOCODIGOHISTORIO,
                m_VALORPARTIDA
        );
    }

    public Long getCLAVE() { return this.m_CLAVE; }
    public String getDATALANCAM() { return this.m_DATALANCAM; }
    public Long getDEBITOREDUZIDO() { return this.m_DEBITOREDUZIDO; }
    public String getDEBITOLONGO() { return this.m_DEBITOLONGO; }
    public Long getCREDITOREDUZIDO() { return this.m_CREDITOREDUZIDO; }
    public String getCREDITOLONGO() { return this.m_CREDITOLONGO; }
    public Double getVALORDEBITO() { return this.m_VALORDEBITO; }
    public Double getVALORCREDITO() { return this.m_VALORCREDITO; }
    public Integer getCODIGOHISTORICO() { return this.m_CODIGOHISTORICO; }
    public String getCOMPLEMENTO() { return this.m_COMPLEMENTO; }
    public Long getNAOPRIMEIRAFORMULA() { return this.m_NAOPRIMEIRAFORMULA; }
    public String getNOMECONTADEBITO() { return this.m_NOMECONTADEBITO; }
    public String getNOMECONTACREDITO() { return this.m_NOMECONTACREDITO; }
    public String getTEXTOCODIGOHISTORIO() { return this.m_TEXTOCODIGOHISTORIO; }
    public String getVALORPARTIDA() { return this.m_VALORPARTIDA; }

    public void setM_CLAVE(Long m_CLAVE) { this.m_CLAVE = m_CLAVE; }
    public void setM_DATALANCAM(String m_DATALANCAM) { this.m_DATALANCAM = limpar(m_DATALANCAM); }
    public void setM_DEBITOREDUZIDO(Long m_DEBITOREDUZIDO) { this.m_DEBITOREDUZIDO = m_DEBITOREDUZIDO; }
    public void setM_DEBITOLONGO(String m_DEBITOLONGO) { this.m_DEBITOLONGO = limpar(m_DEBITOLONGO); }
    public void setM_CREDITOREDUZIDO(Long m_CREDITOREDUZIDO) { this.m_CREDITOREDUZIDO = m_CREDITOREDUZIDO; }
    public void setM_CREDITOLONGO(String m_CREDITOLONGO) { this.m_CREDITOLONGO = limpar(m_CREDITOLONGO); }
    public void setM_VALORDEBITO(Double m_VALORDEBITO) { this.m_VALORDEBITO = m_VALORDEBITO; }
    public void setM_VALORCREDITO(Double m_VALORCREDITO) { this.m_VALORCREDITO = m_VALORCREDITO; }
    public void setM_CODIGOHISTORICO(Integer m_CODIGOHISTORICO) { this.m_CODIGOHISTORICO = m_CODIGOHISTORICO; }
    public void setM_COMPLEMENTO(String m_COMPLEMENTO) { this.m_COMPLEMENTO = limpar(m_COMPLEMENTO); }
    public void setM_NAOPRIMEIRAFORMULA(Long m_NAOPRIMEIRAFORMULA) { this.m_NAOPRIMEIRAFORMULA = m_NAOPRIMEIRAFORMULA; }
    public void setM_NOMECONTADEBITO(String m_NOMECONTADEBITO) { this.m_NOMECONTADEBITO = limpar(m_NOMECONTADEBITO); }
    public void setM_NOMECONTACREDITO(String m_NOMECONTACREDITO) { this.m_NOMECONTACREDITO = limpar(m_NOMECONTACREDITO); }
    public void setM_TEXTOCODIGOHISTORIO(String m_TEXTOCODIGOHISTORIO) { this.m_TEXTOCODIGOHISTORIO = limpar(m_TEXTOCODIGOHISTORIO); }
    public void setM_VALORPARTIDA(String m_VALORPARTIDA) { this.m_VALORPARTIDA = limpar(m_VALORPARTIDA); }

    private static String limpar(String s) {
        return s == null ? "" : s.trim();
    }
}
