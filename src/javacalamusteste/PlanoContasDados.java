/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javacalamusteste;

import java.util.Date;

/**
 *
 * @author Otto
 */
public class PlanoContasDados {
  public Long   CODIGOREDUZIDO; //int CODIGOREDUZIDO;//
  public String TIPODECONTA;
  public String CODIGODECLASSIFICACAO;
  public String NOMEDACONTA;
  public Double SALDOINICIACAO;
  public Long   GRAU;
  public Date   DATAINIC;
  public Date   DATAFIN;
  public Double SALDINICDEB;
  public Double SALDINICCRED;
  public Double MOVDEB;
  public Double MOVCRED;
  public Double SALDFINDEB;
  public Double SALDFINCRED;


  public PlanoContasDados(
     long   CODIGOREDUZIDO, //int    CODIGOREDUZIDO,//
     String TIPODECONTA,
     String CODIGODECLASSIFICACAO,
     String NOMEDACONTA,
     double SALDOINICIACAO,
     long   GRAU,
     Date   DATAINIC,
     Date   DATAFIN,
     double SALDINICDEB,
     double SALDINICCRED,
     double MOVDEB,
     double MOVCRED,
     double SALDFINDEB,
     double SALDFINCRED )
  {
     this.CODIGOREDUZIDO = CODIGOREDUZIDO;
     this.TIPODECONTA    = TIPODECONTA;
     this.CODIGODECLASSIFICACAO    = CODIGODECLASSIFICACAO;
     this.NOMEDACONTA    = NOMEDACONTA;
     this.SALDOINICIACAO = SALDOINICIACAO;
     this.GRAU           = GRAU;
     this.DATAINIC       = DATAINIC;
     this.DATAFIN        = DATAFIN;
     this.SALDINICDEB    = SALDINICDEB;
     this.SALDINICCRED   = SALDINICCRED;
     this.MOVDEB         = MOVDEB;
     this.MOVCRED        = MOVCRED;
     this.SALDFINDEB     = SALDFINDEB;
     this.SALDFINCRED    = SALDFINCRED;
  }
  
   public PlanoContasDados(){
       
   }

    public Long getCODIGOREDUZIDO() {
        return CODIGOREDUZIDO;
    }

    public void setCODIGOREDUZIDO(Long CODIGOREDUZIDO) {
        this.CODIGOREDUZIDO = CODIGOREDUZIDO;
    }

    public String getTIPODECONTA() {
        return TIPODECONTA;
    }

    public void setTIPODECONTA(String TIPODECONTA) {
        this.TIPODECONTA = TIPODECONTA;
    }

    public String getCODIGODECLASSIFICACAO() {
        return CODIGODECLASSIFICACAO;
    }

    public void setCODIGODECLASSIFICACAO(String CODIGODECLASSIFICACAO) {
        this.CODIGODECLASSIFICACAO = CODIGODECLASSIFICACAO;
    }

    public String getNOMEDACONTA() {
        return NOMEDACONTA;
    }

    public void setNOMEDACONTA(String NOMEDACONTA) {
        this.NOMEDACONTA = NOMEDACONTA;
    }

    public Double getSALDOINICIACAO() {
        return SALDOINICIACAO;
    }

    public void setSALDOINICIACAO(Double SALDOINICIACAO) {
        this.SALDOINICIACAO = SALDOINICIACAO;
    }

    public Long getGRAU() {
        return GRAU;
    }

    public void setGRAU(Long GRAU) {
        this.GRAU = GRAU;
    }

    public Date getDATAINIC() {
        return DATAINIC;
    }

    public void setDATAINIC(Date DATAINIC) {
        this.DATAINIC = DATAINIC;
    }

    public Date getDATAFIN() {
        return DATAFIN;
    }

    public void setDATAFIN(Date DATAFIN) {
        this.DATAFIN = DATAFIN;
    }

    public Double getSALDINICDEB() {
        return SALDINICDEB;
    }

    public void setSALDINICDEB(Double SALDINICDEB) {
        this.SALDINICDEB = SALDINICDEB;
    }

    public Double getSALDINICCRED() {
        return SALDINICCRED;
    }

    public void setSALDINICCRED(Double SALDINICCRED) {
        this.SALDINICCRED = SALDINICCRED;
    }

    public Double getMOVDEB() {
        return MOVDEB;
    }

    public void setMOVDEB(Double MOVDEB) {
        this.MOVDEB = MOVDEB;
    }

    public Double getMOVCRED() {
        return MOVCRED;
    }

    public void setMOVCRED(Double MOVCRED) {
        this.MOVCRED = MOVCRED;
    }

    public Double getSALDFINDEB() {
        return SALDFINDEB;
    }

    public void setSALDFINDEB(Double SALDFINDEB) {
        this.SALDFINDEB = SALDFINDEB;
    }

    public Double getSALDFINCRED() {
        return SALDFINCRED;
    }

    public void setSALDFINCRED(Double SALDFINCRED) {
        this.SALDFINCRED = SALDFINCRED;
    }

    //void getCODIGOREDUZIDO(int aInt) {
    //    throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    //}

    
}
