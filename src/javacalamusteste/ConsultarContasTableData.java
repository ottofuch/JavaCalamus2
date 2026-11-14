package javacalamusteste;

//ConsultarContasTableData 08-12-2004

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;
import java.text.*;
import java.util.Date;
import java.sql.*;


import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.*;
import javax.swing.table.*;


/** //===================================================================
class ConsultarContasTableData
  public ConsultarContasTableData()

  public int     acharCodRed(String strCodRed)                    // ok Apura no Vetor 
  public int     acharCodContabil(String strCodContabil)          // ok Apura no Vetor
  public int     apurarOMaiorCodRedLivre();                       // ok Retorna o primeiro CodigoReduzido seguinte livre
  public int     apurarOMaiorGrau();                              // ok
  public int     buscarMaiorCodigoReduzido();                     // ok
  public int     contagemDeRegistros();                           // ok 
  public String  determinarCodContabilPai(String strCodContabil); // falta implementar
  public int     determinarOGrauDaConta(String strCodContabil);   // falta implementar   
  public int     getRowCount()                      // Apura no Vector
  public int     getColumnCount()                   // Apura no Vector
  public String  getColumnName(int column)          // Apura no Vector
  public Object  getValueAt(int nRow, int nCol)     // Apura no Vector
  public String  getTitle()                         // Apura no Vector 
  public boolean isCellEditable(int nRow, int nCol) // Apura no Vector 
  public int     localizarCodContabil(String strCodContabil);     // falta implementar
  public Boolean localizarCodigoReduzido(String strCodRed);       // falta implementar
  public int     localizarCodReduzido(int intCodRed);             // falta implementar
  public String  obterCodigoContabilApartirDoCodigoReduzido(String strCodigoReduzido); // falta implementar
  public String  obterCodigoContabilPai(String strCodigoFilho);   // falta implementar
  public String  obterCodigoReduzidoApartirDoCodigoContabil(string strCodigoContabil); // falta implementar
  public string  obterNomeDaContaDoCodigoReduzido(string strCodigoReduzido);           // falta implementar
  public void    retrieveDataPCLTD( String strConsultaSQL) throws SQLException, ClassNotFoundException
  public Boolean verificarSeContaEAnalitica();                              // falta implementar
  public int     verificarSeContaExisteEAnalitca(String strCodigoContabil); // falta implementar
  public String  verificarSeRaizContabilEPar();  //(P)ar, (I)mpar, (E)rro   // falta implementar
  public int     verSeTemContaFilho(String strCodigoClassificacaoPai);      // falta implementar



class ConsultarContasData
  public ConsultarContasData(
     long   CODIGOREDUZIDO,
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

class PlanContColumnData
  PlanContColumnData(String title, int width, int alignment)

*/ //==============================================================

public class ConsultarContasTableData extends AbstractTableModel
{

  String strConsultaSQL; // = "SELECT * from lancamentos"; 
  Connection conn = null; //20-07
  int    intMAX             = 0;
  int    intCOUNT           = 0;
  int intCodigoReduzidoSeguinte = 0;

  //-------------- posicao dos campos ----------------

  int intPosCLAVE               =  0; // 0;
  int intPosDATALANCAM          =  1; // 1;
  int intPosDEBITOLONGO         =  2; // 3;
  int intPosCREDITOLONGO        =  3; // 5;
  int intPosVALORDEBITO         =  4; // 6;
  int intPosVALORCREDITO        =  5; // 7;
  int intPosSaldo               =  6;  
  int intPosTEXTOCODIGOHISTORIO =  7; // 13;
  int intPosCOMPLEMENTO         =  8; // 9;
  int intPosDEBITOREDUZIDO      =  9; // 2;
  int intPosCREDITOREDUZIDO     = 10; // 4;
  int intPosNOMECONTADEBITO     = 11; // 11;
  int intPosNOMECONTACREDITO    = 12; // 12;
  int intPosNAOPRIMEIRAFORMULA  = 13; // 10;
  int intPosVALORPARTIDA        = 14; // 14;
  int intPosCODIGOHISTORICO     = 15; // 8;


  String strNomeCampos[] = { // Numero do campo
     "CLAVE"               , //  0;
     "DATAL"               , //  1; DATALANCAM
     "DEBITO"              , //  3; DEBITOLONGO
     "CREDITO"             , //  5; CREDITOLONGO
     "VALORDEBITO"         , //  6;
     "VALORCREDITO"        , //  7;
     "SALDO"               ,
     "HISTORIcO"           , // 13; TEXTOCODIGOHISTORIO
     "COMPLEMENTO"         , //  9;
     "CODDEB"              , //  2; DEBITOREDUZIDO
     "CODCREDITO"          , //  4; CREDITOREDUZIDO
     "CONTADEBITO"         , // 11; NOMECONTADEBITO
     "CONTACREDITO"        , // 12; NOMECONTACREDITO
     "CNPF"                , // 10; NAOPRIMEIRAFORMULA
     "VALORPARTIDA"        ,  // 14;
     "CODHIST"              //  8; CODIGOHISTORICO
  };


  //-------------------------------------------------- 

  static final public LancamentosColumnData m_columns[] = 
  {
    new LancamentosColumnData("CLAVE"               ,100,JLabel.RIGHT),
    new LancamentosColumnData("DATALANCAM"          ,100,JLabel.RIGHT),
    new LancamentosColumnData("DEBITOLONGO"         ,100,JLabel.RIGHT),
    new LancamentosColumnData("CREDITOLONGO"        ,100,JLabel.RIGHT),
    new LancamentosColumnData("VALORDEBITO"         ,100,JLabel.RIGHT),
    new LancamentosColumnData("VALORCREDITO"        ,100,JLabel.RIGHT),
    new LancamentosColumnData("SALDO"               ,100,JLabel.RIGHT),
    new LancamentosColumnData("TEXTOCODIGOHISTORIO" ,100,JLabel.RIGHT),
    new LancamentosColumnData("COMPLEMENTO"         ,100,JLabel.RIGHT),
    new LancamentosColumnData("DEBITOREDUZIDO"      ,100,JLabel.RIGHT),
    new LancamentosColumnData("CREDITOREDUZIDO"     ,100,JLabel.RIGHT),
    new LancamentosColumnData("NOMECONTADEBITO"     ,100,JLabel.RIGHT),
    new LancamentosColumnData("NOMECONTACREDITO"    ,100,JLabel.RIGHT),
    new LancamentosColumnData("NAOPRIMEIRAFORMULA"  ,100,JLabel.RIGHT),
    new LancamentosColumnData("VALORPARTIDA"        ,100,JLabel.RIGHT),
    new LancamentosColumnData("CODIGOHISTORICO"     ,100,JLabel.RIGHT),
  };

  protected SimpleDateFormat m_frm;
  public    Vector           m_vector;
  protected Date             m_date;

  public ConsultarContasTableData()
  {
    m_frm    = new SimpleDateFormat("MM/dd/yyyy");
    //16/07    m_vector = new Vector();
  }

  //........................................................
  public int posicionaLinha(String strMovimento) // << < > >>
  {
    int intMovimento = 0;
    strMovimento = strMovimento.trim();

    if(strMovimento.equals("<<") == true) {intMovimento = 1;}
    if(strMovimento.equals("<")  == true) {intMovimento = 2;}
    if(strMovimento.equals(">")  == true) {intMovimento = 3;}
    if(strMovimento.equals(">>") == true) {intMovimento = 4;}

    switch(intMovimento)
    {
      case 1: 
             
             break;
      case 2:

             break;
      case 3:

             break;
      case 4:

             break;
    }
    return intMovimento;
    
  }

  //.......................................................

  public Enumeration getElementos() 
  {
    return m_vector.elements(); 
  }

  public int getRowCount()
  {
    return m_vector == null ? 0 : m_vector.size(); 
  }

  public int getColumnCount()
  {
    return m_columns.length;
  }

  public String getColumnName(int column)
  {
    return m_columns[column].m_title;
  }

  public boolean isCellEditable(int nRow, int nCol)
  {
    return false;
  }  

  public Object getValueAt(int nRow, int nCol)
  {
    if(nRow < 0 || nRow >= getRowCount() )
    {
      return "";
    }
    ConsultarContasData row = (ConsultarContasData) m_vector.elementAt(nRow);
    switch(nCol)
    {
      case  0: return row.m_CLAVE              ;
      case  1: return row.m_DATALANCAM         ;
      case  2: return row.m_DEBITOLONGO        ;
      case  3: return row.m_CREDITOLONGO       ;
      case  4: return row.m_VALORDEBITO        ;
      case  5: return row.m_VALORCREDITO       ;
      case  6: return row.m_SALDO              ;
      case  7: return row.m_TEXTOCODIGOHISTORIO;
      case  8: return row.m_COMPLEMENTO        ;
      case  9: return row.m_DEBITOREDUZIDO     ;
      case 10: return row.m_CREDITOREDUZIDO    ;
      case 11: return row.m_NOMECONTADEBITO    ;
      case 12: return row.m_NOMECONTACREDITO   ;
      case 13: return row.m_NAOPRIMEIRAFORMULA ;
      case 14: return row.m_VALORPARTIDA       ;
      case 15: return row.m_CODIGOHISTORICO    ;
    }
    return "";
  }

  //............................................
  public Object getPosicaoAt(int nRow)
  {  

    if(nRow < 0 || nRow >= getRowCount() )
    {
      return "";
    }
    ConsultarContasData row = (ConsultarContasData) m_vector.elementAt(nRow);
    return row;
  }
  //............................................

  public String getTitle()
  {
    if(m_date == null)
    {
      return "Lancamentos";
    }
    return "O que sera?"; //Stock Quotes at " + m_frm.format(m_date);
  }
  
  //...........................................
  public Object getPosicao(int intPosicao)
  {
    return m_vector.get(intPosicao); 
  } 
  //............................................
  //====================================================================================
  //------------------------------ Sem Conta Escolhida -----------------------
  //public void retrieveDataPCLTD( String strConsultaSQL) throws SQLException, ClassNotFoundException
  public void retrieveDataPCLTD( String strConsultaSQL, Connection con) throws SQLException, ClassNotFoundException
  {
   
    conn = con; 
    //=======================================================
    String strMensagemDeErro = "";
    int intResultado      = 0;

    //ConectarFirebird fireBird  = new ConectarFirebird();
    //=======================================================

    m_vector = new Vector();
    PreparedStatement pst = null;
    //++++++++++++++++++ 20/07/2004 +++++++++++++++++++++++++++++++++++++++++++++++++++++++++
    try
    {
      if(conn == null)
      {
        //...............................................................
        try 
        {
           ConectarFirebird fireBird  = new ConectarFirebird();
           conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1a. ConsultarContasTableData retrieveDataPCLTD conn igual null");
           }
           else
           {
             System.out.println("1b. ConsultarContasTableData retrieveDataPCLTD conn NOT igual null");
           }
        }
        catch(Exception ex) 
        {
          ex.printStackTrace();
        }
     }

     else
     {
       System.out.println("conn diferente de null");
     }   
     //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
     double dblAcumularSaldo = 0;
     //.................................................................

      pst = conn.prepareStatement(strConsultaSQL); //QUERY);

      ResultSet results = pst.executeQuery();

      while(results.next())
      {
        long    CLAVE              = results.getLong(1);
        Date    DATALANCAM         = results.getDate(2);
        long    DEBITOREDUZIDO     = results.getLong(3);
        String  DEBITOLONGO        = results.getString(4);
        long    CREDITOREDUZIDO    = results.getLong(5);
        String  CREDITOLONGO       = results.getString(6);
        double  VALORDEBITO        = results.getDouble(7);
        double  VALORCREDITO       = results.getDouble(8);
        int     CODIGOHISTORICO    = results.getInt(9);
        String  COMPLEMENTO        = results.getString(10);
        long    NAOPRIMEIRAFORMULA = results.getLong(11);
        String  NOMECONTADEBITO    = results.getString(12);
        String  NOMECONTACREDITO   = results.getString(13);
        String  TEXTOCODIGOHISTORIO= results.getString(14);
        String  VALORPARTIDA       = results.getString(15 );

        dblAcumularSaldo = dblAcumularSaldo + VALORDEBITO  - VALORCREDITO;
        double  SALDO              = dblAcumularSaldo;  //0; 

        //System.out.println("Debito: " + VALORDEBITO + " | Credito: " + VALORCREDITO +  " | Saldo: " + SALDO);
        //-----------------------------------------------
        m_vector.addElement(new ConsultarContasData(
              CLAVE              ,
              DATALANCAM         ,
              DEBITOREDUZIDO     ,
              DEBITOLONGO        ,
              CREDITOREDUZIDO    ,
              CREDITOLONGO       ,
              VALORDEBITO        ,
              VALORCREDITO       ,
              CODIGOHISTORICO    ,
              COMPLEMENTO        ,
              NAOPRIMEIRAFORMULA ,
              NOMECONTADEBITO    ,
              NOMECONTACREDITO   ,
              TEXTOCODIGOHISTORIO,
              VALORPARTIDA       ,
              SALDO  
         ));
      }
    }
    finally
    {
      if(pst  != null) pst.close();
      //if(conn != null) conn.close();  //20-07-04
    }

  }
  //----------------------------- COM Conta Escolhida ----------------------
  public void retrieveDataPCLTD( String strConsultaSQL, Connection con, long lngContaEscolhida, double dblSaldoInicial) throws SQLException, ClassNotFoundException
  {
   
    conn = con; 
    //=======================================================
    String strMensagemDeErro = "";
    int intResultado      = 0;

    //ConectarFirebird fireBird  = new ConectarFirebird();
    //=======================================================

    m_vector = new Vector();
    PreparedStatement pst = null;
    //++++++++++++++++++ 20/07/2004 +++++++++++++++++++++++++++++++++++++++++++++++++++++++++
    try
    {
      if(conn == null)
      {
        //...............................................................
        try 
        {
           ConectarFirebird fireBird  = new ConectarFirebird();
           conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1a. ConsultarContasTableData retrieveDataPCLTD conn igual null");
           }
           else
           {
             System.out.println("1b. ConsultarContasTableData retrieveDataPCLTD conn NOT igual null");
           }
        }
        catch(Exception ex) 
        {
          ex.printStackTrace();
        }
     }

     else
     {
       System.out.println("conn diferente de null");
     }   
     //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
     double dblAcumularSaldo = 0;
     dblAcumularSaldo = dblSaldoInicial;
     //.................................................................

      pst = conn.prepareStatement(strConsultaSQL); //QUERY);

      ResultSet results = pst.executeQuery();

      while(results.next())
      {
        long    CLAVE              = results.getLong(1);
        Date    DATALANCAM         = results.getDate(2);
        long    DEBITOREDUZIDO     = results.getLong(3);
        String  DEBITOLONGO        = results.getString(4);
        long    CREDITOREDUZIDO    = results.getLong(5);
        String  CREDITOLONGO       = results.getString(6);
        double  VALORDEBITO        = results.getDouble(7);
        double  VALORCREDITO       = results.getDouble(8);
        int     CODIGOHISTORICO    = results.getInt(9);
        String  COMPLEMENTO        = results.getString(10);
        long    NAOPRIMEIRAFORMULA = results.getLong(11);
        String  NOMECONTADEBITO    = results.getString(12);
        String  NOMECONTACREDITO   = results.getString(13);
        String  TEXTOCODIGOHISTORIO= results.getString(14);
        String  VALORPARTIDA       = results.getString(15 );

        //................................................................
        if(lngContaEscolhida > 0)
        {
          if(lngContaEscolhida == DEBITOREDUZIDO)
          {
            dblAcumularSaldo = dblAcumularSaldo + VALORDEBITO; 
          }
          else if(lngContaEscolhida == CREDITOREDUZIDO)
          {
            dblAcumularSaldo = dblAcumularSaldo - VALORCREDITO;
          }
        }
        double  SALDO              = dblAcumularSaldo;  //0; 
        //................................................................

        //System.out.println("Debito: " + VALORDEBITO + " | Credito: " + VALORCREDITO +  " | Saldo: " + SALDO);
        //-----------------------------------------------
        m_vector.addElement(new ConsultarContasData(
              CLAVE              ,
              DATALANCAM         ,
              DEBITOREDUZIDO     ,
              DEBITOLONGO        ,
              CREDITOREDUZIDO    ,
              CREDITOLONGO       ,
              VALORDEBITO        ,
              VALORCREDITO       ,
              CODIGOHISTORICO    ,
              COMPLEMENTO        ,
              NAOPRIMEIRAFORMULA ,
              NOMECONTADEBITO    ,
              NOMECONTACREDITO   ,
              TEXTOCODIGOHISTORIO,
              VALORPARTIDA       ,
              SALDO  
         ));
      }
    }
    finally
    {
      if(pst  != null) pst.close();
      //if(conn != null) conn.close();  //20-07-04
    }

  }
  //========================================================================
  //............................................

  public static void main(String args[])
  {
    //-----------------------------------------
    if(args.length > 0) //== 1)
    {
      System.out.println("Otto Fuchshuber\nJavaCalamus\nConsultarContasTableData 08-12-2004");
      return;
    }

    //-----------------------------------------
    String strConsultaSQL = "";
    ConsultarContasTableData frame = new ConsultarContasTableData();
    System.out.println("Edicao de 08-12-2004");
    try 
    {
         strConsultaSQL = "select * from lancamentos"       +
                          " where (debitoreduzido = 63"     +
                          " or creditoreduzido = 63)"       +
                          " and datalancam >= '01.08.2000'" +
                          " and datalancam <= '31.08.2000' order by datalancam";
  

      //frame.retrieveDataPCLTD("select first(10) * from lancamentos", frame.conn);
      //frame.retrieveDataPCLTD(strConsultaSQL, frame.conn);
      frame.retrieveDataPCLTD(strConsultaSQL, frame.conn, 63, 0); //long lngContaEscolhida)

      int intPosicao                  = 1;
      int    intCodigoReduzido        = 0;
      String strCodigodeClassificacao = "";

      //...............................................
      ConsultarContasData p = (ConsultarContasData)frame.m_vector.get(intPosicao);
      //----------------------------------------------
      //strCodigodeClassificacao = p.getDEBITOLONGO();
      //System.out.println("Codigo de Classificacao Debito : " + strCodigodeClassificacao); 
      //strCodigodeClassificacao = p.getCREDITOLONGO(); 
      //System.out.println("Codigo de Classificacao Credito: " + strCodigodeClassificacao);
      System.out.println("Quantidade de registros: " + frame.getRowCount());
      //strCodigodeClassificacao = p.getDEBITOREDUZIDO().toString();
      //System.out.println("Codigo ReduzidoDebito: " + strCodigodeClassificacao);
    }
    catch(Exception ex) 
    {
      ex.printStackTrace();
    }

  }

}

class ConsultarContasData
{     

    public Long    m_CLAVE              ; // 1
    public Date    m_DATALANCAM         ; // 2
    public String  m_DEBITOLONGO        ; // 3
    public String  m_CREDITOLONGO       ; // 4
    public Double  m_VALORDEBITO        ; // 5
    public Double  m_VALORCREDITO       ; // 6
    public Double  m_SALDO              ; // 7
    public String  m_TEXTOCODIGOHISTORIO; // 13
    public String  m_COMPLEMENTO        ; // 8
    public Long    m_DEBITOREDUZIDO     ; // 9
    public Long    m_CREDITOREDUZIDO    ; // 10
    public String  m_NOMECONTADEBITO    ; // 11
    public String  m_NOMECONTACREDITO   ; // 12
    public Long    m_NAOPRIMEIRAFORMULA ; // 14
    public String  m_VALORPARTIDA       ; // 15
    public Integer m_CODIGOHISTORICO    ; // 16


  public ConsultarContasData(
    long    CLAVE              ,
    Date    DATALANCAM         ,
    long    DEBITOREDUZIDO     ,
    String  DEBITOLONGO        ,
    long    CREDITOREDUZIDO    ,
    String  CREDITOLONGO       ,
    double  VALORDEBITO        ,
    double  VALORCREDITO       ,
    int     CODIGOHISTORICO    ,
    String  COMPLEMENTO        ,
    long    NAOPRIMEIRAFORMULA ,
    String  NOMECONTADEBITO    ,
    String  NOMECONTACREDITO   ,
    String  TEXTOCODIGOHISTORIO,
    String  VALORPARTIDA       ,       
    double  SALDO 

  )      
  {
     m_CLAVE              = new Long(CLAVE);
     m_DATALANCAM         = DATALANCAM;
     m_DEBITOREDUZIDO     = new Long(DEBITOREDUZIDO);
     m_DEBITOLONGO        = DEBITOLONGO;
     m_CREDITOREDUZIDO    = new Long(CREDITOREDUZIDO);
     m_CREDITOLONGO       = CREDITOLONGO;
     m_VALORDEBITO        = new Double(VALORDEBITO);
     m_VALORCREDITO       = new Double(VALORCREDITO);
     m_CODIGOHISTORICO    = new Integer(CODIGOHISTORICO);
     m_COMPLEMENTO        = COMPLEMENTO;
     m_NAOPRIMEIRAFORMULA = new Long(NAOPRIMEIRAFORMULA);
     m_NOMECONTADEBITO    = NOMECONTADEBITO;
     m_NOMECONTACREDITO   = NOMECONTACREDITO;
     m_TEXTOCODIGOHISTORIO= TEXTOCODIGOHISTORIO;
     m_VALORPARTIDA       = VALORPARTIDA;
     m_SALDO              = new Double(SALDO);
  }

  public Long getCLAVE()
  {
     return m_CLAVE;
  }
  public Date getDATALANCAM()
  {
     return m_DATALANCAM;
  }
  public Long getDEBITOREDUZIDO()
  {
    return m_DEBITOREDUZIDO;
  }
  public String getDEBITOLONGO()
  {
    return m_DEBITOLONGO;
  }
  public Long getCREDITOREDUZIDO()
  {
    return m_CREDITOREDUZIDO;
  }
  public String getCREDITOLONGO()
  {
    return m_CREDITOLONGO;
  }
  public Double getVALORDEBITO() 
  {
    return m_VALORDEBITO;
  }
  public Double getVALORCREDITO()
  {
    return m_VALORCREDITO;
  }
  public Integer getCODIGOHISTORICO()
  {
    return m_CODIGOHISTORICO;
  }
  public String getCOMPLEMENTO()
  {
    return m_COMPLEMENTO;
  }
  public Long getNAOPRIMEIRAFORMULA()
  {
    return m_NAOPRIMEIRAFORMULA;
  }
  public String getNOMECONTADEBITO()
  {
    return m_NOMECONTADEBITO;
  }
  public String getNOMECONTACREDITO()
  {
    return m_NOMECONTACREDITO;
  }
  public String getTEXTOCODIGOHISTORIO()
  {
    return m_TEXTOCODIGOHISTORIO;
  }
  public String getVALORPARTIDA()
  {
    return m_VALORPARTIDA;
  }
  public Double getSALDO()
  {
    return m_SALDO; 
  }

}

/*
class LancamentosColumnData
{
  public String m_title;
  public int    m_width;
  public int    m_alignment;

  LancamentosColumnData(String title, int width, int alignment)
  {
    m_title     = title;
    m_width     = width;
    m_alignment = alignment;
  } 
}

*/
