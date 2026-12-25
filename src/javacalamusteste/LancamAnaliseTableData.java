package javacalamusteste;

//LancamAnaliseTableData 16-09-2004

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


/**
class LancamAnaliseTableData
  public LancamAnaliseTableData()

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



class LancamAnaliseData

  public LancamAnaliseData(
     long   CLAVE,
     Data   DATALANCAM,
     String DEB_CRED,
     String CLASSIFICACAO,
     double VALORDEBITO 

     //long   CODIGOREDUZIDO,
     //String TIPODECONTA,
     //String CODIGODECLASSIFICACAO,
     //String NOMEDACONTA,
     //double SALDOINICIACAO,
     //long   GRAU,
     //Date   DATAINIC,
     //Date   DATAFIN,
     //double SALDINICDEB,
     //double SALDINICCRED,
     //double MOVDEB,
     //double MOVCRED,
     //double SALDFINDEB,
     //double SALDFINCRED 

     )

class PlanContColumnData
  PlanContColumnData(String title, int width, int alignment)

*/

public class LancamAnaliseTableData extends AbstractTableModel
{

  String strConsultaSQL; 
  Connection conn = null;
  int    intMAX                 = 0;
  int    intCOUNT               = 0;
  int intCodigoReduzidoSeguinte = 0;

  //-------------- posicao dos campos ----------------
/*
    CLAVE         = 0;   
    DATALANCAM    = 1;
    DEB_CRED      = 2;
    CLASSIFICACAO = 3;
    VALORDEBITO   = 4;

  //CLAVE               =  0;
  //DATALANCAM          =  1;
  //DEBITOREDUZIDO      =  2;
  //DEBITOLONGO         =  3;
  //CREDITOREDUZIDO     =  4;
  //CREDITOLONGO        =  5;
  //VALORDEBITO         =  6;
  //VALORCREDITO        =  7;
  //CODIGOHISTORICO     =  8;
  //COMPLEMENTO         =  9;
  //NAOPRIMEIRAFORMULA  = 10;
  //NOMECONTADEBITO     = 11;
  //NOMECONTACREDITO    = 12;
  //TEXTOCODIGOHISTORIO = 13;
  //VALORPARTIDA        = 14;
*/

  int intCLAVE         = 0;   
  int intDATALANCAM    = 1;
  int intDEB_CRED      = 2;
  int intCLASSIFICACAO = 3;
  int intVALORDEBITO   = 4;

  //int intPosCLAVE               =  0;
  //int intPosDATALANCAM          =  1;
  //int intPosDEBITOREDUZIDO      =  2;
  //int intPosDEBITOLONGO         =  3;
  //int intPosCREDITOREDUZIDO     =  4;
  //int intPosCREDITOLONGO        =  5;
  //int intPosVALORDEBITO         =  6;
  //int intPosVALORCREDITO        =  7;
  //int intPosCODIGOHISTORICO     =  8;
  //int intPosCOMPLEMENTO         =  9;
  //int intPosNAOPRIMEIRAFORMULA  = 10;
  //int intPosNOMECONTADEBITO     = 11;
  //int intPosNOMECONTACREDITO    = 12;
  //int intPosTEXTOCODIGOHISTORIO = 13;
  //int intPosVALORPARTIDA        = 14;


  String strNomeCampos[] = { // Numero do campo
     "CLAVE"         , // 0;   
     "DATALANCAM"    , // 1;
     "DEB_CRED"      , // 2;
     "CLASSIFICACAO" , // 3;
     "VALORDEBITO"     // 4;

     //"CLAVE"               , //  0;
     //"DATALANCAM"          , //  1;
     //"DEBITOREDUZIDO"      , //  2;
     //"DEBITOLONGO"         , //  3;
     //"CREDITOREDUZIDO"     , //  4;
     //"CREDITOLONGO"        , //  5;
     //"VALORDEBITO"         , //  6;
     //"VALORCREDITO"        , //  7;
     //"CODIGOHISTORICO"     , //  8;
     //"COMPLEMENTO"         , //  9;
     //"NAOPRIMEIRAFORMULA"  , // 10;
     //"NOMECONTADEBITO"     , // 11;
     //"NOMECONTACREDITO"    , // 12;
     //"TEXTOCODIGOHISTORIO" , // 13;
     //"VALORPARTIDA"          // 14;

  };

  //-------------------------------------------------- 


  static final public LancamanaliseColumnData m_columns[] = 
  {
    new LancamanaliseColumnData("CLAVE"         ,100,JLabel.RIGHT),
    new LancamanaliseColumnData("DATALANCAM"    ,100,JLabel.RIGHT),
    new LancamanaliseColumnData("DEB_CRED"      ,100,JLabel.RIGHT),
    new LancamanaliseColumnData("CLASSIFICACAO" ,100,JLabel.RIGHT),
    new LancamanaliseColumnData("VALORDEBITO"   ,100,JLabel.RIGHT),

    //new LancamauxColumnData("CLAVE"               ,100,JLabel.RIGHT),
    //new LancamauxColumnData("DATALANCAM"          ,100,JLabel.RIGHT),
    //new LancamauxColumnData("DEBITOREDUZIDO"      ,100,JLabel.RIGHT),
    //new LancamauxColumnData("DEBITOLONGO"         ,100,JLabel.RIGHT),
    //new LancamauxColumnData("CREDITOREDUZIDO"     ,100,JLabel.RIGHT),
    //new LancamauxColumnData("CREDITOLONGO"        ,100,JLabel.RIGHT),
    //new LancamauxColumnData("VALORDEBITO"         ,100,JLabel.RIGHT),
    //new LancamauxColumnData("VALORCREDITO"        ,100,JLabel.RIGHT),
    //new LancamauxColumnData("CODIGOHISTORICO"     ,100,JLabel.RIGHT),
    //new LancamauxColumnData("COMPLEMENTO"         ,100,JLabel.RIGHT),
    //new LancamauxColumnData("NAOPRIMEIRAFORMULA"  ,100,JLabel.RIGHT),
    //new LancamauxColumnData("NOMECONTADEBITO"     ,100,JLabel.RIGHT),
    //new LancamauxColumnData("NOMECONTACREDITO"    ,100,JLabel.RIGHT),
    //new LancamauxColumnData("TEXTOCODIGOHISTORIO" ,100,JLabel.RIGHT),
    //new LancamauxColumnData("VALORPARTIDA"        ,100,JLabel.RIGHT),
  };

  protected SimpleDateFormat m_frm;
  public    Vector           m_vector;
  protected Date             m_date;

  public LancamAnaliseTableData()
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
    LancamauxData row = (LancamauxData) m_vector.elementAt(nRow);
    switch(nCol)
    {
      


      case  0: return row.m_CLAVE              ;
      case  1: return row.m_DATALANCAM         ;
      case  2: return row.m_DEBITOREDUZIDO     ;
      case  3: return row.m_DEBITOLONGO        ;
      case  4: return row.m_CREDITOREDUZIDO    ;
      case  5: return row.m_CREDITOLONGO       ;
      case  6: return row.m_VALORDEBITO        ;
      case  7: return row.m_VALORCREDITO       ;
      case  8: return row.m_CODIGOHISTORICO    ;
      case  9: return row.m_COMPLEMENTO        ;
      case 10: return row.m_NAOPRIMEIRAFORMULA ;
      case 11: return row.m_NOMECONTADEBITO    ;
      case 12: return row.m_NOMECONTACREDITO   ;
      case 13: return row.m_TEXTOCODIGOHISTORIO;
      case 14: return row.m_VALORPARTIDA       ;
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
    LancamauxData row = (LancamauxData) m_vector.elementAt(nRow);
    return "";//row;   <+==<< ERRO
  }


  //............................................

  public String getTitle()
  {
    if(m_date == null)
    {
      return "Lancamaux";
    }
    return "O que sera?"; //Stock Quotes at " + m_frm.format(m_date);
  }
  
  //...........................................
  public Object getPosicao(int intPosicao)
  {
    return m_vector.get(intPosicao); 
  } 
  //............................................

  //public void retrieveDataPCLTD( String strConsultaSQL) throws SQLException, ClassNotFoundException
  public void retrieveDataPCLTD( String strConsultaSQL, Connection con) throws SQLException, ClassNotFoundException
  {
   
    conn = con; 
    //=======================================================
    String strMensagemDeErro = "";
    int intResultado      = 0;

    //ConectarFirebird fireBird  = new ConectarFirebird();
    //=======================================================

     long lngQuantidadeDeRegistros = 0;
     ULancamentos lancamentos = new ULancamentos();
     lngQuantidadeDeRegistros = lancamentos.contarLinhasTabelaLancamentos(conn);
     //Vector(int�initialCapacity, int�capacityIncrement)
     m_vector = new Vector((int) lngQuantidadeDeRegistros, 50);


//    m_vector = new Vector();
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
             System.out.println("1a. LancamAnaliseTableData retrieveDataPCLTD conn igual null");
           }
           else
           {
             System.out.println("1b. LancamAnaliseTableData retrieveDataPCLTD conn NOT igual null");
           }
           new UPlanoContas(); //conn);  20220503      //<====<<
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
      //.................................................................

      pst = conn.prepareStatement(strConsultaSQL); //QUERY);

      ResultSet results = pst.executeQuery();
      
      while(results.next())
      {
        long    CLAVE              = results.getLong(1);
        String  dataBruta          = results.getString(2);
        String  dataConvertida     = ValidadorData.paraAAAAMMDD(dataBruta);
        String  DATALANCAM         = dataConvertida != null ? dataConvertida : (dataBruta == null ? "" : dataBruta.trim());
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

        //System.out.println("COMPLEMENTO " + COMPLEMENTO);
        //-----------------------------------------------
        m_vector.addElement(new LancamauxData(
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
              VALORPARTIDA       
         ));
      }
    }
    finally
    {
      if(pst  != null) pst.close();
      //if(conn != null) conn.close();  //20-07-04
    }

  }
  //............................................

  public static void main(String args[])
  {
    //-----------------------------------------
    if(args.length > 0) //== 1)
    {
      System.out.println("Otto Fuchshuber\nJavaCalamus\nLancamAnaliseTableData 16-09-2004");
      return;
    }

    //-----------------------------------------

    LancamAnaliseTableData frame = new LancamAnaliseTableData();
    System.out.println("Edicao de 16-09-2004");
    try 
    {
    //  frame.retrieveDataPCLTD("select  * from lancamaux", frame.conn);
    //  int intPosicao                  = 1;
    //  int    intCodigoReduzido        = 0;
    //  String strCodigodeClassificacao = "";
    //  //...............................................
    //  LancamauxData p = (LancamauxData)frame.m_vector.get(intPosicao);
    //  //----------------------------------------------
    //  strCodigodeClassificacao = p.getDEBITOLONGO();
    //  System.out.println("Codigo de Classificacao Debito : " + strCodigodeClassificacao); 
    //  strCodigodeClassificacao = p.getCREDITOLONGO(); 
    //  System.out.println("Codigo de Classificacao Credito: " + strCodigodeClassificacao);
    //  System.out.println("Quantidade de registros: " + frame.getRowCount());
    //  strCodigodeClassificacao = p.getDEBITOREDUZIDO().toString();
    //  System.out.println("Codigo ReduzidoDebito: " + strCodigodeClassificacao);
    }
    catch(Exception ex) 
    {
      ex.printStackTrace();
    }

  }

  //===================== Metodos Otto =================================
/*
  //-----------------------
  public int acharCodContabil(String strCodContabil) throws SQLException, ClassNotFoundException 
  {
    int    intCodRed = 0;
    int intPosicao = 0;

    //UCalamGeral calamGeral = new UCalamGeral();

    //if(calamGeral.verSeStringSoTemNumeros(strCodContabil)== true)
    //{
    //}
    //else
    //{
    //   JOptionPane.showMessageDialog(null, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
    //   return intPosicao;
    //}
    //intCodRed = Integer.parseInt(strCodRed);
    //if(intCodRed < 0)
    //{
    //  JOptionPane.showMessageDialog(null, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
    //  return intPosicao;
    //}
    //----------------------------------------------
  
    strCodContabil = strCodContabil.trim();    

    if(strCodContabil.equals("") || strCodContabil.length() < 1)
    {
      JOptionPane.showMessageDialog(null, "N�o h� C�digo Cont�bil" , "Error", JOptionPane.ERROR_MESSAGE);
      return intPosicao;
    }     

    Enumeration enum = m_vector.elements();
    int    intCodigoReduzido = 0;
    String strCodigoReduzido = "";
    int intIteracoes = 0;

    //System.out.println("strCodContabil " + strCodContabil );

    while(enum.hasMoreElements())
    {//ootoo
       enum.nextElement();
       LancamauxData p = (LancamauxData)m_vector.get(intIteracoes);
       if(p.getCodigoClassificacao().trim().equals(strCodContabil) )
       {
         break;
       }
       intIteracoes += 1;
    }
    //System.out.println("getCodigoReduzido " + CodRed );
    
    //==================================================
    intPosicao =  intIteracoes;

    return intPosicao;

    
  }
  //---------------------- achar CodRed ----------------------------
  public int acharCodRed(String strCodRed) throws SQLException, ClassNotFoundException 
  {
    int    intCodRed = 0;
    int intPosicao = 0;

    UCalamGeral calamGeral = new UCalamGeral();

    if(calamGeral.verSeStringSoTemNumeros(strCodRed)== true)
    {
    }
    else
    {
       JOptionPane.showMessageDialog(null, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
       return intPosicao;
    }
    intCodRed = Integer.parseInt(strCodRed);
    if(intCodRed < 0)
    {
      JOptionPane.showMessageDialog(null, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
      return intPosicao;
    }
    //----------------------------------------------
    Enumeration enum = m_vector.elements();
    int    intCodigoReduzido = 0;
    String strCodigoReduzido = "";
    int intIteracoes = 0;

    //System.out.println("intCodRed " + intCodRed );
    //long CodRed = 0;
    while(enum.hasMoreElements())
    {
       enum.nextElement();
       LancamauxData p = (LancamauxData)m_vector.get(intIteracoes);
       //CodRed = p.getCodigoReduzido().intValue();
       if(p.getCodigoReduzido().equals(new Long(intCodRed)) )
       {
         break;
       }
       intIteracoes += 1;
    }
    //System.out.println("getCodigoReduzido " + CodRed );
    
    //==================================================
    intPosicao =  intIteracoes;

    return intPosicao;

  }




  //----------------------- Apurar o Primeiro Codigo Reduzido Livre -------
  public int apurarOMaiorCodRedLivre() throws SQLException, ClassNotFoundException 
  {
    intCodigoReduzidoSeguinte = buscarMaiorCodigoReduzido() + 1;
    return intCodigoReduzidoSeguinte;
  }

  //-------------------------------- apurarOMaiorGrau ------------------------
  public int apurarOMaiorGrau() throws SQLException, ClassNotFoundException
  {
    String strMensagemDeErro = "";
    int intResultado         = 0;

    ConectarFirebird fireBird  = new ConectarFirebird();
    PreparedStatement pst = null;

    try
    {
      if(conn == null)
      {
        //...............................................................
        try 
        {
           conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. LancamAnaliseTableData retrieveDataPCLTD conec igual null");
           }
           else
           {
             System.out.println("1. LancamAnaliseTableData retrieveDataPCLTD conec NOT igual null");
           }
           new UPlanoContas();//conn);   20220503      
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

     strConsultaSQL = "select count(*) from planodecontas";
     pst = conn.prepareStatement(strConsultaSQL); 
     ResultSet results = pst.executeQuery();
     results.next();
     intCOUNT = results.getInt(1);

     if(intCOUNT < 1)
     {
       intCodigoReduzidoSeguinte = 0;
     }
     else
     {
       strConsultaSQL = "select max(GRAU) from planodecontas";
       pst = conn.prepareStatement(strConsultaSQL); //QUERY);
       results = pst.executeQuery();
       results.next();
       intMAX = results.getInt(1);
     }

     retrieveDataPCLTD("select * from planodecontas order by codigoreduzido", conn);

    }
    catch(Exception ex) 
    {
      ex.printStackTrace();
    }
    finally
    {
      if(pst  != null) pst.close();
    }
    //---------------------------------------

    return intMAX;

  }
  //---------------------- Buscar o Maior C�digo Reduzido --------------
  public int buscarMaiorCodigoReduzido()  throws SQLException, ClassNotFoundException
  {
    String strMensagemDeErro = "";
    int intResultado      = 0;

    ConectarFirebird fireBird  = new ConectarFirebird();
    PreparedStatement pst = null;

    try
    {
      if(conn == null)
      {
        //...............................................................
        try 
        {
           conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. LancamAnaliseTableData retrieveDataPCLTD conec igual null");
           }
           else
           {
             System.out.println("1. LancamAnaliseTableData retrieveDataPCLTD conec NOT igual null");
           }
           new UPlanoContas(conn);      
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

     strConsultaSQL = "select count(*) from planodecontas";
     pst = conn.prepareStatement(strConsultaSQL); 
     ResultSet results = pst.executeQuery();
     results.next();
     intCOUNT = results.getInt(1);

     if(intCOUNT < 1)
     {
       intMAX = 0; //intCodigoReduzidoSeguinte = 0;
     }
     else
     {
       strConsultaSQL = "select max(CODIGOREDUZIDo) from planodecontas";
       pst = conn.prepareStatement(strConsultaSQL); //QUERY);
       results = pst.executeQuery();
       results.next();
       intMAX = results.getInt(1);
     }

     retrieveDataPCLTD("select * from planodecontas order by codigoreduzido", conn);

    }
    catch(Exception ex) 
    {
      ex.printStackTrace();
    }
    finally
    {
      if(pst  != null) pst.close();
    }
    //---------------------------------------


     return intMAX;
  } 
  //--------------------- Contagem de Registros ------------

  public int contagemDeRegistros()  throws SQLException, ClassNotFoundException 
  {
    String strMensagemDeErro = "";
    int intResultado      = 0;

    ConectarFirebird fireBird  = new ConectarFirebird();
    PreparedStatement pst = null;

    try
    {
      if(conn == null)
      {
        //...............................................................
        try 
        {
           conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. LancamAnaliseTableData retrieveDataPCLTD conec igual null");
           }
           else
           {
             System.out.println("2. LancamAnaliseTableData retrieveDataPCLTD conec NOT igual null");
           }
           new UPlanoContas();      //conn);   20220503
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

     strConsultaSQL = "select count(*) from planodecontas";
     pst = conn.prepareStatement(strConsultaSQL); 
     ResultSet results = pst.executeQuery();
     results.next();
     intCOUNT = results.getInt(1);

    }
    catch(Exception ex) 
    {
      ex.printStackTrace();
    }
    finally
    {
      if(pst  != null) pst.close();
    }
    //---------------------------------------

    
    return intCOUNT;
  } 
*/
  //===================== /fim Metodos Otto ================


  //procedure TfrmGerarDadosBasicosCLX.btnDadosDoPeriodoGerarClick(
  //  Sender: TObject);

  //ottto
  public int dadosDoPeriodoGerar(Connection con, String strDataInicial, String strDataFinal)
  {


    UPlanoContas planoContas = new UPlanoContas();
    UCalamGeral  calamgeral  = new UCalamGeral();

    int   intErro      = 0;
    int   intProgresso = 0;

    String strMensagem = "";

    String strSaldoAnterior    = "";
    String strMovimentoDebito  = "";
    String strMovimentoCredito = "";
    String strSaldoAtual       = "";
    String strCarac            = "";
    String strToken            = "";
    int    intLenMensagem      = 0;
    int    intI                = 0;
    int intFase                = 0;

    String strConsultaSQL      = "";
    String strCodigoContabil   = "";
    //String strDataInicial      = "";
    //String strDataFinal        = "";
    String strDataAuxiliar     = "";
    String strDataInicialUS    = "";
    String strDataFinalUS      = "";


    //if bolValidarDatasOK = false then
    //begin
    //  ShowMessage('Valide as Datas antes para poder prosseguir');
    //  edtDataInicial.SetFocus;
    //  Exit;
    //end;


    //Zerar todos os campos do plano de contas
    UPlanoContas planocontas = new UPlanoContas();
    UCalamGeral  calamberal  = new UCalamGeral();

    intErro = planocontas.zerarTodosOsCampos(conn);
    if(intErro > 0)
    {
      return intErro;
    }
    //-------------------------------------------------
    //Obter Saldo Anterior Debito  e colocar a data
    //=================================================
    intErro = planocontas.apurarSaldoInicialDebito(conn, strDataInicial.trim(), strDataFinal.trim() );
    if(intErro > 0)
    {
      return intErro;
    }
    //--------------------------------------------------
    //Obter Saldo Anterior Credito
    //=================================================
    intErro = planocontas.apurarSaldoInicialCredito(conn, strDataInicial.trim(), strDataFinal.trim());
    if(intErro > 0)
    {
      return intErro;
    }

    //Obter Movimento Debito
    intErro = planoContas.apurarMovimentoDebito(conn, strDataInicial.trim(), strDataFinal.trim());
    if(intErro > 0)
    {
      return intErro;
    }

    //Obter Movimento Credito
    intErro = planoContas.apurarMovimentoCredito(conn, strDataInicial.trim(), strDataFinal.trim());
    if(intErro > 0)
    {
      return intErro;
    }

    // Apurar Movimento Pos Debito
    intErro = planoContas.apurarPosMovimentoDebito(conn, strDataInicial.trim(), strDataFinal.trim());
    if(intErro > 0)
    {
      return intErro;
    }

    // Apurar Movimento Pos Credito
    intErro = planoContas.apurarPosMovimentoCredito(conn, strDataInicial.trim(), strDataFinal.trim());
    if(intErro > 0)
    {
      return intErro;
    }

    // Conferir Batimento Somas Totais
    intErro = planoContas.batimentoDosTotais(conn);
    if(intErro > 0)
    {
      return intErro;
    }

    //--------------------------------------------------------------
    // Saldar Contas Analiticas
//    intErro = planoContas.apurarSaldos(conn);
    if(intErro > 0)
    {
      return intErro;
    }

    //Call TestarSomas
    //=================================================
    // PlanoContas := TPlanoContas.Create;
    // CalamGeral  := TCalamGeral.Create;

    strMensagem = "";

    strMensagem = planoContas.testarSomas(conn);

    //if (Copy(strMensagem,1,4) = '000:')
    if(strMensagem.substring(0,4).equals("000:"))
    {
      //
    }
    else
    {
      //ShowMessage(CalamGeral.TextoDeErro(StrToInt(Copy(strMensagem,1,3))) );
      //FreeAndNil(PlanoContas);
      //FreeandNil(CalamGeral);
    }

    intFase = 1;
    strMensagem = strMensagem + " "; //161204
    intLenMensagem = strMensagem.length(); //Length(strMensagem);
    strToken = "";

    for(intI = 5-1; intI <= intLenMensagem; intI++)    // to intLenMensagem do
    {
      strCarac = strMensagem.substring(intI, intI + 1);    //Copy(strMensagem,intI,1);
      if( strCarac.equals("|") )
      {
        //case intFase of
        switch(intFase)
        {
         case 1:
           //begin
           intFase = 2;
           strSaldoAnterior = strToken;
           strToken = "";
           break;
         case 2:
           //begin
           intFase = 3;
           strMovimentoDebito = strToken;
           strToken = "";
           break;
         case 3:
           //begin
           intFase = 4;
           strMovimentoCredito = strToken;
           strToken = "";
           break;
         case 4:
           //begin
           intFase = 5;
           strSaldoAtual = strToken;
           strToken = "";
           break;
        default:
           {
             //
           }
        } //End switch

      }
      else
      {
        strToken = strToken + strCarac;
      }
    } //end for

    //edtSaldoAntrior.Text     := Trim(strSaldoAnterior);
    //edtMovimentoDebito.Text  := Trim(strMovimentoDebito);
    //edtMovimentoCredito.Text := Trim(strMovimentoCredito);
    //edtSaldoAtual.Text       := Trim(strSaldoAtual);

    //=================================================

    //............................
    // Criar Saldos Sinteticos
    intErro = planoContas.apurarSaldosContasSinteticas(conn);
    if(intErro > 0)
    {
      return intErro;
    }

    //Saldar Contas Sint�ticas ou Raiz
    intErro = planoContas.saldarContasSinteticas(conn);
    if(intErro > 0)
    {
      return intErro;
    }
    //............................
    // Desfazer Filtragem de Lancamentos
    //PlanoContas.RefrescarDataSetProvider;
    //PlanoContas.PovoarCampos;
    //edtDataGeradaInicial.Text := PlanoContas.ansDataInic;
    //edtDataGeradaFinal.Text   := PlanoContas.ansDataFin;
    //Cancelar For�ar Periodo
    //PlanoContas.LimparForcarGerarPeriodo;


    return intErro;

  } //end dadosDoPeriodoGerar





}



class LancamAnaliseData
{

  public Long   m_CLAVE        ;
  public Date   m_DATALANCAM   ;
  public String m_DEB_CRED     ;
  public String m_CLASSIFICACAO;
  public Double m_VALORDEBITO  ; 

  //public Long    m_CLAVE              ;
  //public Date    m_DATALANCAM         ;
  //public Long    m_DEBITOREDUZIDO     ;
  //public String  m_DEBITOLONGO        ;
  //public Long    m_CREDITOREDUZIDO    ;
  //public String  m_CREDITOLONGO       ;
  //public Double  m_VALORDEBITO        ;
  //public Double  m_VALORCREDITO       ;
  //public Integer m_CODIGOHISTORICO    ;
  //public String  m_COMPLEMENTO        ;
  //public Long    m_NAOPRIMEIRAFORMULA ;
  //public String  m_NOMECONTADEBITO    ;
  //public String  m_NOMECONTACREDITO   ;
  //public String  m_TEXTOCODIGOHISTORIO;
  //public String  m_VALORPARTIDA       ;


  public LancamAnaliseData(
     long   CLAVE        ,
     Date   DATALANCAM   ,
     String DEB_CRED     ,
     String CLASSIFICACAO,
     double VALORDEBITO   

    //long    CLAVE              ,
    //Date    DATALANCAM         ,
    //long    DEBITOREDUZIDO     ,
    //String  DEBITOLONGO        ,
    //long    CREDITOREDUZIDO    ,
    //String  CREDITOLONGO       ,
    //double  VALORDEBITO        ,
    //double  VALORCREDITO       ,
    //int     CODIGOHISTORICO    ,
    //String  COMPLEMENTO        ,
    //long    NAOPRIMEIRAFORMULA ,
    //String  NOMECONTADEBITO    ,
    //String  NOMECONTACREDITO   ,
    //String  TEXTOCODIGOHISTORIO,
    //String  VALORPARTIDA 
    )      
  {
     m_CLAVE              = Long.valueOf(CLAVE);
     m_DATALANCAM         = DATALANCAM;
     m_DEB_CRED           = DEB_CRED;
     //m_DEBITOLONGO        = DEBITOLONGO;
     //m_CREDITOREDUZIDO    = new Long(CREDITOREDUZIDO);
     //m_CREDITOLONGO       = CREDITOLONGO;
     m_CLASSIFICACAO      = CLASSIFICACAO;
     m_VALORDEBITO        = Double.valueOf(VALORDEBITO);
     //m_VALORCREDITO       = new Double(VALORCREDITO);
     //m_CODIGOHISTORICO    = new Integer(CODIGOHISTORICO);
     //m_COMPLEMENTO        = COMPLEMENTO;
     //m_NAOPRIMEIRAFORMULA = new Long(NAOPRIMEIRAFORMULA);
     //m_NOMECONTADEBITO    = NOMECONTADEBITO;
     //m_NOMECONTACREDITO   = NOMECONTACREDITO;
     //m_TEXTOCODIGOHISTORIO= TEXTOCODIGOHISTORIO;
     //m_VALORPARTIDA       = VALORPARTIDA;
  }

/*
  public Long   m_CLAVE        ;
  public Date   m_DATALANCAM   ;
  public String m_DEB_CRED     ;
  public String m_CLASSIFICACAO;
  public Double m_VALORDEBITO  ; 

*/
  public Long getCLAVE()
  {
     return m_CLAVE;
  }
  public Date getDATALANCAM()
  {
     return m_DATALANCAM;
  }
  public String getDEB_CRED()
  {
    return m_DEB_CRED;
  }
  public String getCLASSIFICACAO()
  {
    return m_CLASSIFICACAO;
  }
  //public Long getCREDITOREDUZIDO()
  //{
  //  return m_CREDITOREDUZIDO;
  //}
  //public String getCREDITOLONGO()
  //{
  //  return m_CREDITOLONGO;
  //}
  public Double getVALORDEBITO() 
  {
    return m_VALORDEBITO;
  }
  //public Double getVALORCREDITO()
  //{
  //  return m_VALORCREDITO;
  //}
  //public Integer getCODIGOHISTORICO()
  //{
  //  return m_CODIGOHISTORICO;
  //}
  //public String getCOMPLEMENTO()
  //{
  //  return m_COMPLEMENTO;
  //}
  //public Long getNAOPRIMEIRAFORMULA()
  //{
  //  return m_NAOPRIMEIRAFORMULA;
  //}
  //public String getNOMECONTADEBITO()
  //{
  //  return m_NOMECONTADEBITO;
  //}
  //public String getNOMECONTACREDITO()
  //{
  //  return m_NOMECONTACREDITO;
  //}
  //public String getTEXTOCODIGOHISTORIO()
  //{
  //  return m_TEXTOCODIGOHISTORIO;
  //}
  //public String getVALORPARTIDA()
  //{
  //  return m_VALORPARTIDA;
  //}


}


class LancamanaliseColumnData
{
  public String m_title;
  public int    m_width;
  public int    m_alignment;

  LancamanaliseColumnData(String title, int width, int alignment)
  {
    m_title     = title;
    m_width     = width;
    m_alignment = alignment;
  } 
}


//