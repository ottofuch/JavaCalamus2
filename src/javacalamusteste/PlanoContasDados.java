package javacalamusteste;

import java.math.BigDecimal;

/**
 * Modelo de dados de uma conta do Plano de Contas (tabela planodecontas no H2).
 * Datas armazenadas em String VARCHAR(8) no formato AAAAMMDD (nunca java.util.Date / java.sql.Date).
 */
public class PlanoContasDados {

    public Long   CODIGOREDUZIDO;
    public String TIPODECONTA;
    public String CODIGODECLASSIFICACAO;
    public String NOMEDACONTA;
    public Double SALDOINICIACAO;
    public Long   GRAU;
    public String DATAINIC;
    public String DATAFIN;
    public Double SALDINICDEB;
    public Double SALDINICCRED;
    public Double MOVDEB;
    public Double MOVCRED;
    public Double SALDFINDEB;
    public Double SALDFINCRED;

    public PlanoContasDados() {
        this.CODIGOREDUZIDO = 0L;
        this.TIPODECONTA = "";
        this.CODIGODECLASSIFICACAO = "";
        this.NOMEDACONTA = "";
        this.SALDOINICIACAO = 0.0;
        this.GRAU = 0L;
        this.DATAINIC = "";
        this.DATAFIN = "";
        this.SALDINICDEB = 0.0;
        this.SALDINICCRED = 0.0;
        this.MOVDEB = 0.0;
        this.MOVCRED = 0.0;
        this.SALDFINDEB = 0.0;
        this.SALDFINCRED = 0.0;
    }

    public PlanoContasDados(
            long codigoReduzido,
            String tipoDeConta,
            String codigoDeClassificacao,
            String nomeDaConta,
            double saldoIniciacao,
            long grau,
            String dataInic,
            String dataFin,
            double saldInicDeb,
            double saldInicCred,
            double movDeb,
            double movCred,
            double saldFinDeb,
            double saldFinCred) {
        this.CODIGOREDUZIDO = codigoReduzido;
        this.TIPODECONTA = normalizarTipoConta(tipoDeConta);
        this.CODIGODECLASSIFICACAO = limpar(codigoDeClassificacao);
        this.NOMEDACONTA = limpar(nomeDaConta);
        this.SALDOINICIACAO = saldoIniciacao;
        this.GRAU = grau;
        this.DATAINIC = limpar(dataInic);
        this.DATAFIN = limpar(dataFin);
        this.SALDINICDEB = saldInicDeb;
        this.SALDINICCRED = saldInicCred;
        this.MOVDEB = movDeb;
        this.MOVCRED = movCred;
        this.SALDFINDEB = saldFinDeb;
        this.SALDFINCRED = saldFinCred;
    }

    public static String normalizarTipoConta(String tipo) {
        if (tipo == null) {
            return "";
        }
        String t = tipo.trim().toUpperCase();
        // Compatibilidade de leitura com registros legados gravados com 'T' (Totalizadora/Sintética)
        return "T".equals(t) ? "S" : t;
    }

    private static String limpar(String s) {
        return s == null ? "" : s.trim();
    }

    public Long getCODIGOREDUZIDO() { return CODIGOREDUZIDO; }
    public void setCODIGOREDUZIDO(Long CODIGOREDUZIDO) { this.CODIGOREDUZIDO = CODIGOREDUZIDO; }

    public String getTIPODECONTA() { return TIPODECONTA; }
    public void setTIPODECONTA(String TIPODECONTA) { this.TIPODECONTA = normalizarTipoConta(TIPODECONTA); }

    public String getCODIGODECLASSIFICACAO() { return CODIGODECLASSIFICACAO; }
    public void setCODIGODECLASSIFICACAO(String CODIGODECLASSIFICACAO) {
        this.CODIGODECLASSIFICACAO = limpar(CODIGODECLASSIFICACAO);
    }

    public String getNOMEDACONTA() { return NOMEDACONTA; }
    public void setNOMEDACONTA(String NOMEDACONTA) { this.NOMEDACONTA = limpar(NOMEDACONTA); }

    public Double getSALDOINICIACAO() { return SALDOINICIACAO; }
    public void setSALDOINICIACAO(Double SALDOINICIACAO) { this.SALDOINICIACAO = SALDOINICIACAO; }

    public Long getGRAU() { return GRAU; }
    public void setGRAU(Long GRAU) { this.GRAU = GRAU; }

    public String getDATAINIC() { return DATAINIC; }
    public void setDATAINIC(String DATAINIC) { this.DATAINIC = limpar(DATAINIC); }

    public String getDATAFIN() { return DATAFIN; }
    public void setDATAFIN(String DATAFIN) { this.DATAFIN = limpar(DATAFIN); }

    public Double getSALDINICDEB() { return SALDINICDEB; }
    public void setSALDINICDEB(Double SALDINICDEB) { this.SALDINICDEB = SALDINICDEB; }
    public void setSALDINICDEB(BigDecimal v) { this.SALDINICDEB = v == null ? 0.0 : v.doubleValue(); }

    public Double getSALDINICCRED() { return SALDINICCRED; }
    public void setSALDINICCRED(Double SALDINICCRED) { this.SALDINICCRED = SALDINICCRED; }
    public void setSALDINICCRED(BigDecimal v) { this.SALDINICCRED = v == null ? 0.0 : v.doubleValue(); }

    public Double getMOVDEB() { return MOVDEB; }
    public void setMOVDEB(Double MOVDEB) { this.MOVDEB = MOVDEB; }
    public void setMOVDEB(BigDecimal v) { this.MOVDEB = v == null ? 0.0 : v.doubleValue(); }

    public Double getMOVCRED() { return MOVCRED; }
    public void setMOVCRED(Double MOVCRED) { this.MOVCRED = MOVCRED; }
    public void setMOVCRED(BigDecimal v) { this.MOVCRED = v == null ? 0.0 : v.doubleValue(); }

    public Double getSALDFINDEB() { return SALDFINDEB; }
    public void setSALDFINDEB(Double SALDFINDEB) { this.SALDFINDEB = SALDFINDEB; }
    public void setSALDFINDEB(BigDecimal v) { this.SALDFINDEB = v == null ? 0.0 : v.doubleValue(); }

    public Double getSALDFINCRED() { return SALDFINCRED; }
    public void setSALDFINCRED(Double SALDFINCRED) { this.SALDFINCRED = SALDFINCRED; }
    public void setSALDFINCRED(BigDecimal v) { this.SALDFINCRED = v == null ? 0.0 : v.doubleValue(); }
}
