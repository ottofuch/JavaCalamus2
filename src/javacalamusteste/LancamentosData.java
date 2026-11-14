/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javacalamusteste;

/**
 *
 * @author Otto
 */
import java.util.Date;

class LancamentosData {
  Long    m_CLAVE;
  Date    m_DATALANCAM;
  String  m_DataSqlite;
  Long    m_DEBITOREDUZIDO;
  String  m_DEBITOLONGO;
  Long    m_CREDITOREDUZIDO;
  String  m_CREDITOLONGO;
  Double  m_VALORDEBITO;
  Double  m_VALORCREDITO;
  Integer m_CODIGOHISTORICO;
  String  m_COMPLEMENTO;
  Long    m_NAOPRIMEIRAFORMULA;
  String  m_NOMECONTADEBITO;
  String  m_NOMECONTACREDITO;
  String  m_TEXTOCODIGOHISTORIO;
  String  m_VALORPARTIDA;
 
  //----------------------------------------------------------
    public LancamentosData(
	Long  	CLAVE,
	Date    DATALANCAM,
        String  DataSqlite, //datum,
	Long    DEBITOREDUZIDO,
	String  DEBITOLONGO,
	Long    CREDITOREDUZIDO,
	String  CREDITOLONGO,
	Double  VALORDEBITO,
	Double  VALORCREDITO,
	Integer CODIGOHISTORICO,
	String  COMPLEMENTO,
	Long    NAOPRIMEIRAFORMULA,
	String  NOMECONTADEBITO,
	String  NOMECONTACREDITO,
	String  TEXTOCODIGOHISTORIO,
	String  VALORPARTIDA) 
	{
		this.m_CLAVE               = CLAVE;
		this.m_DATALANCAM          = DATALANCAM;
                this. m_DataSqlite         = DataSqlite; //datum;
		this.m_DEBITOREDUZIDO      = DEBITOREDUZIDO;
		this.m_DEBITOLONGO         = DEBITOLONGO;
		this.m_CREDITOREDUZIDO     = CREDITOREDUZIDO;
		this.m_CREDITOLONGO        = CREDITOLONGO;
		this.m_VALORDEBITO         = VALORDEBITO;
		this.m_VALORCREDITO        = VALORCREDITO;
		this.m_CODIGOHISTORICO     = CODIGOHISTORICO;
		this.m_COMPLEMENTO         = COMPLEMENTO;
		this.m_NAOPRIMEIRAFORMULA  = NAOPRIMEIRAFORMULA;
		this.m_NOMECONTADEBITO     = NOMECONTADEBITO;
		this.m_NOMECONTACREDITO    = NOMECONTACREDITO;
		this.m_TEXTOCODIGOHISTORIO = TEXTOCODIGOHISTORIO;
		this.m_VALORPARTIDA        = VALORPARTIDA;
	}
    //----------------------------------------------------------
    public LancamentosData(
	Long  	CLAVE,
	Date    DATALANCAM,
 	Long    DEBITOREDUZIDO,
	String  DEBITOLONGO,
	Long    CREDITOREDUZIDO,
	String  CREDITOLONGO,
	Double  VALORDEBITO,
	Double  VALORCREDITO,
	Integer CODIGOHISTORICO,
	String  COMPLEMENTO,
	Long    NAOPRIMEIRAFORMULA,
	String  NOMECONTADEBITO,
	String  NOMECONTACREDITO,
	String  TEXTOCODIGOHISTORIO,
	String  VALORPARTIDA) 
	{
		this.m_CLAVE               = CLAVE;
		this.m_DATALANCAM          = DATALANCAM;
                this. m_DataSqlite         = "";
		this.m_DEBITOREDUZIDO      = DEBITOREDUZIDO;
		this.m_DEBITOLONGO         = DEBITOLONGO;
		this.m_CREDITOREDUZIDO     = CREDITOREDUZIDO;
		this.m_CREDITOLONGO        = CREDITOLONGO;
		this.m_VALORDEBITO         = VALORDEBITO;
		this.m_VALORCREDITO        = VALORCREDITO;
		this.m_CODIGOHISTORICO     = CODIGOHISTORICO;
		this.m_COMPLEMENTO         = COMPLEMENTO;
		this.m_NAOPRIMEIRAFORMULA  = NAOPRIMEIRAFORMULA;
		this.m_NOMECONTADEBITO     = NOMECONTADEBITO;
		this.m_NOMECONTACREDITO    = NOMECONTACREDITO;
		this.m_TEXTOCODIGOHISTORIO = TEXTOCODIGOHISTORIO;
		this.m_VALORPARTIDA        = VALORPARTIDA;
	}


        //---------------------------------------------------
    LancamentosData() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


  //public LancamentosData(long paramLong1, 
  //        Date paramDate, 
  //        long paramLong2, 
  //        String paramString1, 
  //        long paramLong3, 
  //        String paramString2, 
  //        double paramDouble1, 
  //        double paramDouble2, 
  //        int paramInt, 
  //        String paramString3, 
  //        long paramLong4, 
  //        String paramString4, 
  //        String paramString5, 
  //        String paramString6, 
  //        String paramString7) {
  //  this.m_CLAVE = new Long(paramLong1);
  //  this.m_DATALANCAM = paramDate;
  //  this.m_DEBITOREDUZIDO = new Long(paramLong2);
  //  this.m_DEBITOLONGO = paramString1;
  //  this.m_CREDITOREDUZIDO = new Long(paramLong3);
  //  this.m_CREDITOLONGO = paramString2;
  //  this.m_VALORDEBITO = new Double(paramDouble1);
  //  this.m_VALORCREDITO = new Double(paramDouble2);
  //  this.m_CODIGOHISTORICO = new Integer(paramInt);
  //  this.m_COMPLEMENTO = paramString3;
  //  this.m_NAOPRIMEIRAFORMULA = new Long(paramLong4);
  //  this.m_NOMECONTADEBITO = paramString4;
  //  this.m_NOMECONTACREDITO = paramString5;
  //  this.m_TEXTOCODIGOHISTORIO = paramString6;
  //  this.m_VALORPARTIDA = paramString7;
  //}
  
    public String getM_DataSqlite() {
        return m_DataSqlite;
    }

    public void setM_DataSqlite(String m_DataSqlite) {
        this.m_DataSqlite = m_DataSqlite;
    }
    
  public Long getCLAVE() {
    return this.m_CLAVE;
  }
  
  public Date getDATALANCAM() {
    return this.m_DATALANCAM;
  }

    public void setM_CLAVE(Long m_CLAVE) {
        this.m_CLAVE = m_CLAVE;
    }

    public void setM_DATALANCAM(Date m_DATALANCAM) {
        this.m_DATALANCAM = m_DATALANCAM;
    }

    public void setM_DEBITOREDUZIDO(Long m_DEBITOREDUZIDO) {
        this.m_DEBITOREDUZIDO = m_DEBITOREDUZIDO;
    }

    public void setM_DEBITOLONGO(String m_DEBITOLONGO) {
        this.m_DEBITOLONGO = m_DEBITOLONGO;
    }

    public void setM_CREDITOREDUZIDO(Long m_CREDITOREDUZIDO) {
        this.m_CREDITOREDUZIDO = m_CREDITOREDUZIDO;
    }

    public void setM_CREDITOLONGO(String m_CREDITOLONGO) {
        this.m_CREDITOLONGO = m_CREDITOLONGO;
    }

    public void setM_VALORDEBITO(Double m_VALORDEBITO) {
        this.m_VALORDEBITO = m_VALORDEBITO;
    }

    public void setM_VALORCREDITO(Double m_VALORCREDITO) {
        this.m_VALORCREDITO = m_VALORCREDITO;
    }

    public void setM_CODIGOHISTORICO(Integer m_CODIGOHISTORICO) {
        this.m_CODIGOHISTORICO = m_CODIGOHISTORICO;
    }

    public void setM_COMPLEMENTO(String m_COMPLEMENTO) {
        this.m_COMPLEMENTO = m_COMPLEMENTO;
    }

    public void setM_NAOPRIMEIRAFORMULA(Long m_NAOPRIMEIRAFORMULA) {
        this.m_NAOPRIMEIRAFORMULA = m_NAOPRIMEIRAFORMULA;
    }

    public void setM_NOMECONTADEBITO(String m_NOMECONTADEBITO) {
        this.m_NOMECONTADEBITO = m_NOMECONTADEBITO;
    }

    public void setM_NOMECONTACREDITO(String m_NOMECONTACREDITO) {
        this.m_NOMECONTACREDITO = m_NOMECONTACREDITO;
    }

    public void setM_TEXTOCODIGOHISTORIO(String m_TEXTOCODIGOHISTORIO) {
        this.m_TEXTOCODIGOHISTORIO = m_TEXTOCODIGOHISTORIO;
    }

    public void setM_VALORPARTIDA(String m_VALORPARTIDA) {
        this.m_VALORPARTIDA = m_VALORPARTIDA;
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
