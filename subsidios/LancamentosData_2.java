/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author otto
 */
import java.util.Date;

class LancamentosData {
        public Long m_CLAVE;
  
  public Date m_DATALANCAM;
  
  public Long m_DEBITOREDUZIDO;
  
  public String m_DEBITOLONGO;
  
  public Long m_CREDITOREDUZIDO;
  
  public String m_CREDITOLONGO;
  
  public Double m_VALORDEBITO;
  
  public Double m_VALORCREDITO;
  
  public Integer m_CODIGOHISTORICO;
  
  public String m_COMPLEMENTO;
  
  public Long m_NAOPRIMEIRAFORMULA;
  
  public String m_NOMECONTADEBITO;
  
  public String m_NOMECONTACREDITO;
  
  public String m_TEXTOCODIGOHISTORIO;
  
  public String m_VALORPARTIDA;
  
  public LancamentosData(long paramLong1, Date paramDate, long paramLong2, String paramString1, long paramLong3, String paramString2, double paramDouble1, double paramDouble2, int paramInt, String paramString3, long paramLong4, String paramString4, String paramString5, String paramString6, String paramString7) {
    this.m_CLAVE = new Long(paramLong1);
    this.m_DATALANCAM = paramDate;
    this.m_DEBITOREDUZIDO = new Long(paramLong2);
    this.m_DEBITOLONGO = paramString1;
    this.m_CREDITOREDUZIDO = new Long(paramLong3);
    this.m_CREDITOLONGO = paramString2;
    this.m_VALORDEBITO = new Double(paramDouble1);
    this.m_VALORCREDITO = new Double(paramDouble2);
    this.m_CODIGOHISTORICO = new Integer(paramInt);
    this.m_COMPLEMENTO = paramString3;
    this.m_NAOPRIMEIRAFORMULA = new Long(paramLong4);
    this.m_NOMECONTADEBITO = paramString4;
    this.m_NOMECONTACREDITO = paramString5;
    this.m_TEXTOCODIGOHISTORIO = paramString6;
    this.m_VALORPARTIDA = paramString7;
  }
  
  public Long getCLAVE() {
    return this.m_CLAVE;
  }
  
  public Date getDATALANCAM() {
    return this.m_DATALANCAM;
  }
  
  public Long getDEBITOREDUZIDO() {
    return this.m_DEBITOREDUZIDO;
  }
  
  public String getDEBITOLONGO() {
    return this.m_DEBITOLONGO;
  }
  
  public Long getCREDITOREDUZIDO() {
    return this.m_CREDITOREDUZIDO;
  }
  
  public String getCREDITOLONGO() {
    return this.m_CREDITOLONGO;
  }
  
  public Double getVALORDEBITO() {
    return this.m_VALORDEBITO;
  }
  
  public Double getVALORCREDITO() {
    return this.m_VALORCREDITO;
  }
  
  public Integer getCODIGOHISTORICO() {
    return this.m_CODIGOHISTORICO;
  }
  
  public String getCOMPLEMENTO() {
    return this.m_COMPLEMENTO;
  }
  
  public Long getNAOPRIMEIRAFORMULA() {
    return this.m_NAOPRIMEIRAFORMULA;
  }
  
  public String getNOMECONTADEBITO() {
    return this.m_NOMECONTADEBITO;
  }
  
  public String getNOMECONTACREDITO() {
    return this.m_NOMECONTACREDITO;
  }
  
  public String getTEXTOCODIGOHISTORIO() {
    return this.m_TEXTOCODIGOHISTORIO;
  }
  
  public String getVALORPARTIDA() {
    return this.m_VALORPARTIDA;
  }

}
