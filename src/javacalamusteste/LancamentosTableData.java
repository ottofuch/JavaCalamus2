package javacalamusteste;



//LancamentosTableData 05-01-2005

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
class LancamentosTableData
  public LancamentosTableData()

  public int     acharCodRed(String strCodRed)                    // ok Apura no Vetor 
  public int     acharCodContabil(String strCodContabil)          // ok Apura no Vetor
  public int     apurarOMaiorCodRedLivre();                       // ok Retorna o primeiro CodigoReduzido seguinte livre
  public int     apurarOMaiorGrau();                              // ok
  public int     buscarMaiorCodigoReduzido();                     // ok
  public int     contagemDeRegistros();                           // ok 
  public String  determinarCodContabilPai(String strCodContabil); // falta implementar
  public int     determinarOGrauDaConta(String strCodContabil);   // falta implementar   
  public boolean estaVazio()
  public void    exportarParaPlanilha(String strNomeDoArquivoPlanilha) throws SQLException, ClassNotFoundException 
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
  


class LancamentosData
  public LancamentosData(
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

*/

public class LancamentosTableData extends AbstractTableModel
{
  FileOutputStream fout;

  String strConsultaSQL; // = "SELECT * from lancamentos"; 
  Connection conn = null; //20-07
  int    intMAX             = 0;
  int    intCOUNT           = 0;
  int intCodigoReduzidoSeguinte = 0;

  //-------------- posicao dos campos ----------------
/*
  CLAVE               =  0;
  DATALANCAM          =  1;
  DEBITOREDUZIDO      =  2;
  DEBITOLONGO         =  3;
  CREDITOREDUZIDO     =  4;
  CREDITOLONGO        =  5;
  VALORDEBITO         =  6;
  VALORCREDITO        =  7;
  CODIGOHISTORICO     =  8;
  COMPLEMENTO         =  9;
  NAOPRIMEIRAFORMULA  = 10;
  NOMECONTADEBITO     = 11;
  NOMECONTACREDITO    = 12;
  TEXTOCODIGOHISTORIO = 13;
  VALORPARTIDA        = 14;
*/

  int intPosCLAVE               =  0;
  int intPosDATALANCAM          =  1;
  int intPosDEBITOREDUZIDO      =  2;
  int intPosDEBITOLONGO         =  3;
  int intPosCREDITOREDUZIDO     =  4;
  int intPosCREDITOLONGO        =  5;
  int intPosVALORDEBITO         =  6;
  int intPosVALORCREDITO        =  7;
  int intPosCODIGOHISTORICO     =  8;
  int intPosCOMPLEMENTO         =  9;
  int intPosNAOPRIMEIRAFORMULA  = 10;
  int intPosNOMECONTADEBITO     = 11;
  int intPosNOMECONTACREDITO    = 12;
  int intPosTEXTOCODIGOHISTORIO = 13;
  int intPosVALORPARTIDA        = 14;


  String strNomeCampos[] = { // Numero do campo
     "CLAVE"               , //  0;
     "DATALANCAM"          , //  1;
     "DEBITOREDUZIDO"      , //  2;
     "DEBITOLONGO"         , //  3;
     "CREDITOREDUZIDO"     , //  4;
     "CREDITOLONGO"        , //  5;
     "VALORDEBITO"         , //  6;
     "VALORCREDITO"        , //  7;
     "CODIGOHISTORICO"     , //  8;
     "COMPLEMENTO"         , //  9;
     "NAOPRIMEIRAFORMULA"  , // 10;
     "NOMECONTADEBITO"     , // 11;
     "NOMECONTACREDITO"    , // 12;
     "TEXTOCODIGOHISTORIO" , // 13;
     "VALORPARTIDA"          // 14;

  };

  //-------------------------------------------------- 


  static final public LancamentosColumnData m_columns[] = 
  {

    new LancamentosColumnData("CLAVE"               ,100,JLabel.RIGHT),
    new LancamentosColumnData("DATALANCAM"          ,100,JLabel.RIGHT),
    new LancamentosColumnData("DEBITOREDUZIDO"      ,100,JLabel.RIGHT),
    new LancamentosColumnData("DEBITOLONGO"         ,100,JLabel.RIGHT),
    new LancamentosColumnData("CREDITOREDUZIDO"     ,100,JLabel.RIGHT),
    new LancamentosColumnData("CREDITOLONGO"        ,100,JLabel.RIGHT),
    new LancamentosColumnData("VALORDEBITO"         ,100,JLabel.RIGHT),
    new LancamentosColumnData("VALORCREDITO"        ,100,JLabel.RIGHT),
    new LancamentosColumnData("CODIGOHISTORICO"     ,100,JLabel.RIGHT),
    new LancamentosColumnData("COMPLEMENTO"         ,100,JLabel.RIGHT),
    new LancamentosColumnData("NAOPRIMEIRAFORMULA"  ,100,JLabel.RIGHT),
    new LancamentosColumnData("NOMECONTADEBITO"     ,100,JLabel.RIGHT),
    new LancamentosColumnData("NOMECONTACREDITO"    ,100,JLabel.RIGHT),
    new LancamentosColumnData("TEXTOCODIGOHISTORIO" ,100,JLabel.RIGHT),
    new LancamentosColumnData("VALORPARTIDA"        ,100,JLabel.RIGHT),
  };

  protected SimpleDateFormat m_frm;
  public    Vector           m_vector;
  protected Date             m_date;

  public LancamentosTableData()
  {
    m_frm    = new SimpleDateFormat("MM/dd/yyyy");
    //16/07    m_vector = new Vector();
  }

  public boolean estaVazio()
  {
     return m_vector.isEmpty();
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
   
    LancamentosData row = (LancamentosData) m_vector.elementAt(nRow);
    switch(nCol)
    {
/*  */    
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
/* */        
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
    LancamentosData row = (LancamentosData) m_vector.elementAt(nRow);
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
  //================================== retrieveDataPCLTD com con =============================
  //public void retrieveDataPCLTD( String strConsultaSQL) throws SQLException, ClassNotFoundException
  public void retrieveDataPCLTD( String strConsultaSQL, Connection con) throws SQLException, ClassNotFoundException, ParseException
  {
/* */  
    //conn = con; 
    Connection conn = null;  
    //=======================================================
    String strMensagemDeErro = "";
    int intResultado      = 0;
    
    System.out.println(strConsultaSQL);///SELECT * from lancamentos order by clave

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
            conn = SelectApp.connect();
           //ConectarFirebird fireBird  = new ConectarFirebird();
           //conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1a. LancamentosTableData retrieveDataPCLTD conn igual null");
           }
           else
           {
             System.out.println("1b. LancamentosTableData retrieveDataPCLTD conn NOT igual null");
           }
           new UPlanoContas();  //    conn); 20220503     //<====<<
        }
        catch(Exception ex) 
        {
          ex.printStackTrace();
        }
         
     }

     else
     {
       System.out.println("LTD conn diferente de null");
     }   
     //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
     DateFormat formato = new SimpleDateFormat("yyyy-MM-dd"); 
      //.................................................................

      pst = conn.prepareStatement(strConsultaSQL); //QUERY);
      ResultSet results = pst.executeQuery();
     
      while(results.next())
      {
        long    CLAVE              = results.getLong(1);
        Date    DATALANCAM         = formato.parse(results.getString("datalancam")); //results.getDate(2);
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

        //System.out.println("Codigo de Classificacao " + CODIGODECLASSIFICACAO);
        //-----------------------------------------------
     
        m_vector.addElement(new LancamentosData(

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
      //f(pst  != null) pst.close();
      if(conn != null) conn.close();  //20-07-04
    }
/* */
  } //Fim retrieveDataPCLTD com con
  //=================================================================
    //================================== retrieveDataPCLTD sem con =============================
  //public void retrieveDataPCLTD( String strConsultaSQL) throws SQLException, ClassNotFoundException
  public void retrieveDataPCLTD( String strConsultaSQL) throws SQLException, ClassNotFoundException, ParseException
  {
    //conn = con; 
     //=======================================================
    String strMensagemDeErro = "";
    int intResultado      = 0;
    
    System.out.println(strConsultaSQL);///SELECT * from lancamentos order by clave
    //-------------- oficial ------------------------
        Connection conn =null;
        try
        {
            conn = SelectApp.connect();
        }
        catch(Exception ex)
        {
             ex.printStackTrace();
        }
	//------------------------------------
	if(conn == null)
	{
             System.out.println("1.(:-( Conexao conn igual null");
	}
	else
	{
             System.out.println("2. (:-)= Conrexao conn NOT null");
	}
	//----------------------------------------------------
    //=======================================================
    m_vector = new Vector();
    PreparedStatement pst = null;
    //++++++++++++++++++ 20/07/2004 +++++++++++++++++++++++++++++++++++++++++++++++++++++++++
    DateFormat formato = new SimpleDateFormat("yyyy-MM-dd"); 
    try
    {
     //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
      pst = conn.prepareStatement(strConsultaSQL); //QUERY);
      ResultSet results = pst.executeQuery();
      while(results.next())
      {
        long    CLAVE              = results.getLong(1);
        Date    DATALANCAM         = formato.parse(results.getString("datalancam"));   //results.getDate(2);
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

       // System.out.println(CLAVE, DATALANCAM, DEBITOREDUZIDO, DEBITOLONGO, CREDITOREDUZIDO, CREDITOLONGO, VALORDEBITO, VALORCREDITO, CODIGOHISTORICO, COMPLEMENTO, NAOPRIMEIRAFORMULA, NOMECONTADEBITO, NOMECONTACREDITO, TEXTOCODIGOHISTORIO, VALORPARTIDA);
       //System.out.println(CLAVE, Date.parse(DATALANCAM));
        //DateFormat dateFormat = new SimpleDateFormat("yyyy-mm-dd");  
        //String strDate = dateFormat.format(DATALANCAM); 
        //System.out.println("DATALANCAM " + strDate);
        //------------------------------------------------------
        Date dataAtual = DATALANCAM; //new Date();
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String dataFormatada = dateFormat.format(dataAtual);
        System.out.println("LANCAMENTOSTABLEDATA.retrieveDataPCLTD SEM CON " + dataFormatada);
       //-------------------------------------------------------
          m_vector.addElement(new LancamentosData(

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
    finally {
	if (conn != null) {
            try {
		conn.close(); // <-- This is important
            } catch (SQLException e) {
		// handle exception 
            }
	}
    }
/* */
  } //Fim retrieveDataPCLTD sem con
  //=================================================================
  	//===================== retrieveDataPCLTD retornando LancamentosData =============================== 
	public LancamentosData  retrieveDataPCLTD( String strConsultaSQL, int opcoes) throws SQLException, ClassNotFoundException
	{        
		LancamentosData lancdata = new LancamentosData();
		//=======================================================
		int intResultado      = 0;
		System.out.println(strConsultaSQL);///SELECT * from lancamentos order by clave
		//-------------- oficial ------------------------
                 Connection conn =null;
                try
                 {
                    conn = SelectApp.connect();
                }
                catch(Exception ex)
                {
                    ex.printStackTrace();
                }
		//------------------------------------
		if(conn == null)
		{
                    System.out.println("1.(:-( Conexao conn igual null");
		}
		else
		{
                    System.out.println("2. (:-)= Conrexao conn NOT null");
		}
		//----------------------------------------------------
		//m_vector = new Vector();
		PreparedStatement pst = null;
		try
		{
			pst = conn.prepareStatement(strConsultaSQL); //QUERY);
			ResultSet results = pst.executeQuery();
			results.next();
				long    CLAVE              = results.getLong(1);
				Date    DATALANCAM         = results.getDate(2);
                                String dataSQLite           = results.getString("datum") ;// .getString(2); // .getDate(2);
				long    DEBITOREDUZIDO     = results.getLong("debitoreduzido");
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
                       
				// System.out.println(CLAVE, DATALANCAM, DEBITOREDUZIDO, DEBITOLONGO, CREDITOREDUZIDO, CREDITOLONGO, VALORDEBITO, VALORCREDITO, CODIGOHISTORICO, COMPLEMENTO, NAOPRIMEIRAFORMULA, NOMECONTADEBITO, NOMECONTACREDITO, TEXTOCODIGOHISTORIO, VALORPARTIDA);
				//DateFormat dateFormat = new SimpleDateFormat("yyyy-mm-dd");  
				//String strDate = dateFormat.format(DATALANCAM); 
				//System.out.println("DATALANCAM " + strDate);
          		
                                        lancdata.m_CLAVE = CLAVE; //              ,
					lancdata.m_DATALANCAM = DATALANCAM; //           ,
                                        lancdata.m_DataSqlite = dataSQLite;
					lancdata.m_DEBITOREDUZIDO = DEBITOREDUZIDO; //       ,
					lancdata.m_DEBITOLONGO = DEBITOLONGO; //          ,
					lancdata.m_CREDITOREDUZIDO = CREDITOREDUZIDO; //      ,
                                	lancdata.m_CREDITOLONGO = CREDITOLONGO; //         ,
					lancdata.m_VALORDEBITO = VALORDEBITO; //          ,
					lancdata.m_VALORCREDITO = VALORCREDITO; //         ,
					lancdata.m_CODIGOHISTORICO = CODIGOHISTORICO; //      ,
					lancdata.m_COMPLEMENTO = COMPLEMENTO; //          ,
					lancdata.m_NAOPRIMEIRAFORMULA = NAOPRIMEIRAFORMULA; //   ,
					lancdata.m_NOMECONTADEBITO = NOMECONTADEBITO; //      ,
                                        lancdata.m_NOMECONTACREDITO = NOMECONTACREDITO; //     ,
					lancdata.m_TEXTOCODIGOHISTORIO = TEXTOCODIGOHISTORIO; //  ,
					lancdata.m_VALORPARTIDA = VALORPARTIDA; //     );
                                     
		}
		finally {
			if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} 	catch (SQLException e) {
					// handle exception 
				}
			}
		}
		return lancdata;
	} //Fim retrieveDataPCLTD sem con
	//=========================================================


  //............................................

  public static void main(String args[])
  {
    //-----------------------------------------
    if(args.length > 0) //== 1)
    {
      System.out.println("Otto Fuchshuber\nJavaCalamus\nLancamentosTableData 05-01-2005");
      return;
    }

    //-----------------------------------------

    LancamentosTableData frame = new LancamentosTableData();
    System.out.println("Edicao de 05-01-2005");
    try 
    {
      //frame.retrieveDataPCLTD("select  * from lancamentos limit 100");//, frame.conn);
      //System.out.println("frame.intPosDATALANCAM " + frame.intPosDATALANCAM);

      int intPosicao                  = 10; //1;
      int    intCodigoReduzido        = 0;
      String strCodigodeClassificacao = "";

      //######################################
      LancamentosData lancata = new LancamentosData();
      //String strCodigodSQL = "select date(datalancam)as datum, debitoreduzido, debitolongo, creditoreduzido from lancamentos where clave = 15";
      String strCodigodSQL = "select clave, datalancam, date(datalancam)as datum,* from lancamentos";
      lancata = frame.retrieveDataPCLTD(strCodigodSQL, 1);
      DateFormat dateFormat = new SimpleDateFormat("yyyy-mm-dd");  
//       String strDate = dateFormat.format(lancata.m_DATALANCAM); 
    
      System.out.print(lancata.m_DATALANCAM + ",");
      System.out.print(lancata.m_DataSqlite);  //strDate);
      System.out.println("  " + lancata.m_DEBITOREDUZIDO);
      //#####################################
      //...............................................
      //frame.exportarParaPlanilha();
      //LancamentosTableData lancTD = new LancamentosTableData();
      //LancamentosData p = (LancamentosData)frame.m_vector.get(intPosicao);
      ////----------------------------------------------
     //Date strData = p.getDATALANCAM(strData);
     //System.out.println(p.getDATALANCAM());
     //System.out.println(p.m_DATALANCAM);
     
      //strCodigodeClassificacao = p.getDEBITOLONGO();
      //System.out.println("Codigo de Classificacao Debito : " + strCodigodeClassificacao); 
      //strCodigodeClassificacao = p.getCREDITOLONGO(); 
      //System.out.println("Codigo de Classificacao Credito: " + strCodigodeClassificacao);
      //System.out.println("Quantidade de registros: " + frame.getRowCount());
      //strCodigodeClassificacao = p.getDEBITOREDUZIDO().toString();
      //System.out.println("Codigo ReduzidoDebito: " + strCodigodeClassificacao);
 //strCodigodeClassificacao = lancTD.getPosicaoAt(0).toString();
 //System.out.println(strCodigodeClassificacao);
    }
    catch(Exception ex) 
    {
      ex.printStackTrace();
    }

  }

  //===================== Metodos Otto =================================
  public int salvarPlanilhaEmLancamAux(Connection con)  throws SQLException, ClassNotFoundException 
  {
    int intPosicao = 0;
    Enumeration enumer = m_vector.elements();
    String strLinhaExportada = "";
    int intIteracoes = 0;

    int    intI                = 0; 
    String strArquivoGravacaoConsulta = "";
    String strConstulaExportar = "";
    int intCaractereExportar   = 0;
  
    UCalamGeral calamgeral = new UCalamGeral();
    ULancamAux  lancamaux  = new ULancamAux();

    String strClave             = "";
    String strDataLancam        = "";
    String strDebitoReduzido    = "";
    String strDebitoLongo       = "";
    String strCreditoReduzido   = "";
    String strCreditoLongo      = "";
    String strValorDebito       = "";
    String strValorCredito      = "";
    String strCodigoHistorico   = "";
    String strComplemento       = "";
    String strNaoPrimeira       = "";
    String strNomeContaDebito   = "";
    String strNomeContaCredito  = "";
    String strTextoCodHistorico = "";
    String strValorPartida      = "";

    int intErro = 0;

    //-----------------------------------------------------------------------------

    while(enumer.hasMoreElements())
    {//ootoo
       enumer.nextElement();
       LancamentosData p = (LancamentosData)m_vector.get(intIteracoes);
       //.............................................................


       strDataLancam   = p.getDATALANCAM().toString().trim();
       strDataLancam   = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancam, "/");

       strValorDebito  = p.getVALORDEBITO().toString().trim();
       strValorDebito  = calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorDebito);

       strValorCredito = p.getVALORCREDITO().toString().trim();
       strValorCredito = calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorCredito);

       strLinhaExportada = "";
       strLinhaExportada =                           "\"" +      
       p.getCLAVE().toString().trim()              + "|"  + // Long

       p.getDATALANCAM().toString().trim()         + "|"  + // Date
       strDataLancam                               + "|"  +    

       p.getDEBITOREDUZIDO().toString().trim()     + "|"  + // Long
       p.getDEBITOLONGO().trim()                   + "|"  + // String                     
       p.getCREDITOREDUZIDO().toString().trim()    + "|"  + // Long
       p.getCREDITOLONGO().trim()                  + "|"  + // String

       //p.getVALORDEBITO().toString().trim()        + "|"  + // Double
       strValorDebito                              + "|"  +    

       //p.getVALORCREDITO().toString().trim()       + "|"  + // Double
       strValorCredito                             + "|"  +    

       p.getCODIGOHISTORICO().toString().trim()    + "|"  + // Integer
       p.getCOMPLEMENTO().trim()                   + "|"  + // String
       p.getNAOPRIMEIRAFORMULA().toString().trim() + "|"  + // Long
       p.getNOMECONTADEBITO().trim()               + "|"  + // String
       p.getNOMECONTACREDITO().trim()              + "|"  + // String
       p.getTEXTOCODIGOHISTORIO().trim()           + "|"  + // String
       p.getVALORPARTIDA().trim()                  + "\"\n"; // String


       strClave             = p.getCLAVE().toString().trim();

       strDataLancam   = p.getDATALANCAM().toString().trim();
       strDataLancam   = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancam, ".");

       strDebitoReduzido    = p.getDEBITOREDUZIDO().toString().trim();
       strDebitoLongo       = p.getDEBITOLONGO().trim();
       strCreditoReduzido   = p.getCREDITOREDUZIDO().toString().trim();
       strCreditoLongo      = p.getCREDITOLONGO().trim();

       strValorDebito  = p.getVALORDEBITO().toString().trim();
       //strValorDebito  = calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorDebito);

       strValorCredito = p.getVALORCREDITO().toString().trim();
       //strValorCredito = calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorCredito);

       strCodigoHistorico   = p.getCODIGOHISTORICO().toString().trim();
       strComplemento       = p.getCOMPLEMENTO().trim();
       strNaoPrimeira       = p.getNAOPRIMEIRAFORMULA().toString().trim();
       strNomeContaDebito   = p.getNOMECONTADEBITO().trim();
       strNomeContaCredito  = p.getNOMECONTACREDITO().trim();
       strTextoCodHistorico = p.getTEXTOCODIGOHISTORIO().trim();
       strValorPartida      = p.getVALORPARTIDA().trim();


       //.............................................................
       
    //   System.out.println(     
    //     strClave              + " " +
    //     strDataLancam         + " " +
    //     strDebitoReduzido     + " " +
    //     strDebitoLongo        + " " +
    //     strCreditoReduzido    + " " +
    //     strCreditoLongo       + " " +
    //     strValorDebito        + " " +
    //     strValorCredito       + " " +
    //     strCodigoHistorico    + " " +
    //     strComplemento        + " " +
    //     strNaoPrimeira        + " " +
    //     strNomeContaDebito    + " " +
    //     strNomeContaCredito   + " " +
    //     strTextoCodHistorico  + " " +
    //     strValorPartida       + "\n"
    //     );
        
       //..............................................................
       //----------- gravar os caracteres da consulta  ---------------------------


       intErro = lancamaux.incluirRegistroDeLancamentos(conn,
         strClave,             //long
         strDataLancam,        //String
         strDebitoReduzido,    //long
         strDebitoLongo,       //String
         strCreditoReduzido,   //long
         strCreditoLongo,      //String
         strValorDebito,       //double
         strValorCredito,      //double
         strCodigoHistorico,   //int
         strComplemento,       //String
         strNaoPrimeira,       //long
         strNomeContaDebito,   //String
         strNomeContaCredito,  //String
         strTextoCodHistorico, //String
         strValorPartida);      //String

         //System.out.println("intErro :" + intErro);

       //for(int intK = 0; intK < strLinhaExportada.length(); intK++)
       //{
       //   intCaractereExportar = strLinhaExportada.charAt(intK);
       //   try
       //   {
       //     fout.write(intCaractereExportar);
       //   }         
       //   catch(IOException e)
       //   {
       //     System.out.println("Erro de Arquivo de Saida");
       //   }
       //   //.............................................................
       //}
       //.............................................................

       intIteracoes += 1;
    }

    return intErro;    
    //==================================================
/**/    
  }



  //---------------------- exportarParaPlanilha ---------------------
  public void exportarParaPlanilha(String strNomeDoArquivoPlanilha) throws SQLException, ClassNotFoundException 
  {
    int intPosicao = 0;
    Enumeration enumer = m_vector.elements();
    String strLinhaExportada = "";
    int intIteracoes = 0;

    int    intI                = 0; 
    String strArquivoGravacaoConsulta = "";
    String strConstulaExportar = "";
    int intCaractereExportar   = 0;
  
    UCalamGeral calamgeral = new UCalamGeral();

    String strDataLancam   = "";
    String strValorDebito  = "";
    String strValorCredito = "";

    //---------------------- Abrir arquivo de saida da consulta--------------------     
    try
    {
      fout = new FileOutputStream(strNomeDoArquivoPlanilha); //"Historic.txt");
    }
    catch(FileNotFoundException e)
    {
      System.out.println("Erro ao abrir arquivo de saida do " + strNomeDoArquivoPlanilha);  
    }
    //-----------------------------------------------------------------------------
    strLinhaExportada = 
     "CLAVE"               + "|" +
     "DATALANCAM"          + "|" +
     "DEBITOREDUZIDO"      + "|" +
     "DEBITOLONGO"         + "|" +
     "CREDITOREDUZIDO"     + "|" +
     "CREDITOLONGO"        + "|" +
     "VALORDEBITO"         + "|" +
     "VALORCREDITO"        + "|" +
     "CODIGOHISTORICO"     + "|" +
     "COMPLEMENTO"         + "|" +
     "NAOPRIMEIRAFORMULA"  + "|" +
     "NOMECONTADEBITO"     + "|" +
     "NOMECONTACREDITO"    + "|" +
     "TEXTOCODIGOHISTORIO" + "|" +
     "VALORPARTIDA"        + "\n";


    //----------- gravar os caracteres dos titulos de colunas ---------------------
       for(int intK = 0; intK < strLinhaExportada.length(); intK++)
       {
          intCaractereExportar = strLinhaExportada.charAt(intK);
          try
          {
            fout.write(intCaractereExportar);
          }         
          catch(IOException e)
          {
            System.out.println("Erro de Arquivo de Saida");
          }
          //.............................................................
       }
       //.............................................................


    //------------------- exportar Linhas -----------------------------------
    while(enumer.hasMoreElements())
    {//ootoo
       enumer.nextElement();
       LancamentosData p = (LancamentosData)m_vector.get(intIteracoes);
       //.............................................................
       strDataLancam   = p.getDATALANCAM().toString().trim();
       strDataLancam   = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancam, "/");

       strValorDebito  = p.getVALORDEBITO().toString().trim();
       strValorDebito  = calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorDebito);

       strValorCredito = p.getVALORCREDITO().toString().trim();
       strValorCredito = calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorCredito);
       strLinhaExportada = "";
       strLinhaExportada =                         //  "\"" +      
       p.getCLAVE().toString().trim()              + "|"  + // Long

       p.getDATALANCAM().toString().trim()         + "|"  + // Date
       strDataLancam                               + "|"  +    

       p.getDEBITOREDUZIDO().toString().trim()     + "|"  + // Long
       p.getDEBITOLONGO().trim()                   + "|"  + // String                     
       p.getCREDITOREDUZIDO().toString().trim()    + "|"  + // Long
       p.getCREDITOLONGO().trim()                  + "|"  + // String

       p.getVALORDEBITO().toString().trim()        + "|"  + // Double
       strValorDebito                              + "|"  +    

       p.getVALORCREDITO().toString().trim()       + "|"  + // Double
       strValorCredito                             + "|"  +    

       p.getCODIGOHISTORICO().toString().trim()    + "|"  + // Integer
       p.getCOMPLEMENTO().trim()                   + "|"  + // String
       p.getNAOPRIMEIRAFORMULA().toString().trim() + "|"  + // Long
       p.getNOMECONTADEBITO().trim()               + "|"  + // String
       p.getNOMECONTACREDITO().trim()              + "|"  + // String
       p.getTEXTOCODIGOHISTORIO().trim()           + "|"  + // String
       p.getVALORPARTIDA().trim()                  + "\n"; //"\"\n"; // String

       //.............................................................
       //System.out.println(strLinhaExportada);
       //----------- gravar os caracteres da consulta  ---------------------------
       for(int intK = 0; intK < strLinhaExportada.length(); intK++)
       {
          intCaractereExportar = strLinhaExportada.charAt(intK);
          try
          {
            fout.write(intCaractereExportar);
          }         
         catch(IOException e)
         {
            System.out.println("Erro de Arquivo de Saida");
          }
          //.............................................................
       }
       //.............................................................

       intIteracoes += 1;
    }
      try
      {
        fout.close();
      }
      catch(Exception e)
      {
        System.out.println("erro ao fechar arquivo ");
      }

    
    //==================================================
    
  }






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

    Enumeration enumer = m_vector.elements();
    int    intCodigoReduzido = 0;
    String strCodigoReduzido = "";
    int intIteracoes = 0;

    //System.out.println("strCodContabil " + strCodContabil );

    while(enumer.hasMoreElements())
    {//ootoo
       enumer.nextElement();
       LancamentosData p = (LancamentosData)m_vector.get(intIteracoes);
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
    Enumeration enumer = m_vector.elements();
    int    intCodigoReduzido = 0;
    String strCodigoReduzido = "";
    int intIteracoes = 0;

    //System.out.println("intCodRed " + intCodRed );
    //long CodRed = 0;
    while(enumer.hasMoreElements())
    {
       enumer.nextElement();
       LancamentosData p = (LancamentosData)m_vector.get(intIteracoes);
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
             System.out.println("1. LancamentosTableData retrieveDataPCLTD conec igual null");
           }
           else
           {
             System.out.println("1. LancamentosTableData retrieveDataPCLTD conec NOT igual null");
           }
           new UPlanoContas();  //    conn); 20220503  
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
             System.out.println("1. LancamentosTableData retrieveDataPCLTD conec igual null");
           }
           else
           {
             System.out.println("1. LancamentosTableData retrieveDataPCLTD conec NOT igual null");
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
             System.out.println("1. LancamentosTableData retrieveDataPCLTD conec igual null");
           }
           else
           {
             System.out.println("2. LancamentosTableData retrieveDataPCLTD conec NOT igual null");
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

  //===================== /fim Metodos Otto ================


*/ 
}
/*
class LancamentosData
{
  public Long    m_CLAVE              ;
  public Date    m_DATALANCAM         ;
  public Long    m_DEBITOREDUZIDO     ;
  public String  m_DEBITOLONGO        ;
  public Long    m_CREDITOREDUZIDO    ;
  public String  m_CREDITOLONGO       ;
  public Double  m_VALORDEBITO        ;
  public Double  m_VALORCREDITO       ;
  public Integer m_CODIGOHISTORICO    ;
  public String  m_COMPLEMENTO        ;
  public Long    m_NAOPRIMEIRAFORMULA ;
  public String  m_NOMECONTADEBITO    ;
  public String  m_NOMECONTACREDITO   ;
  public String  m_TEXTOCODIGOHISTORIO;
  public String  m_VALORPARTIDA       ;


  public LancamentosData(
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
    String  VALORPARTIDA       )      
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
  }
*/
/*
x  public Long    m_CLAVE              ;
x  public Date    m_DATALANCAM         ;
x  public Long    m_DEBITOREDUZIDO     ;
x  public String  m_DEBITOLONGO        ;
x  public Long    m_CREDITOREDUZIDO    ;
x  public String  m_CREDITOLONGO       ;
x  public Double  m_VALORDEBITO        ;
x  public Double  m_VALORCREDITO       ;
x  public Integer m_CODIGOHISTORICO    ;
x  public String  m_COMPLEMENTO        ;
x  public Long    m_NAOPRIMEIRAFORMULA ;
x  public string  m_NOMECONTADEBITO    ;
x  public String  m_NOMECONTACREDITO   ;
x  public String  m_TEXTOCODIGOHISTORIO;
x  public String  m_VALORPARTIDA       ;

*/
//  public Long getCLAVE()
//  {
//     return m_CLAVE;
//  }
//  public Date getDATALANCAM()
//  {
//     return m_DATALANCAM;
//  }
//  public Long getDEBITOREDUZIDO()
//  {
//    return m_DEBITOREDUZIDO;
//  }
//  public String getDEBITOLONGO()
//  {
//    return m_DEBITOLONGO;
//  }
//  public Long getCREDITOREDUZIDO()
//  {
//    return m_CREDITOREDUZIDO;
//  }
//  public String getCREDITOLONGO()
//  {
//    return m_CREDITOLONGO;
//  }
//  public Double getVALORDEBITO() 
//  {
//    return m_VALORDEBITO;
//  }
//  public Double getVALORCREDITO()
//  {
//    return m_VALORCREDITO;
//  }
//  public Integer getCODIGOHISTORICO()
//  {
//    return m_CODIGOHISTORICO;
//  }
//  public String getCOMPLEMENTO()
//  {
//    return m_COMPLEMENTO;
//  }
//  public Long getNAOPRIMEIRAFORMULA()
//  {
//    return m_NAOPRIMEIRAFORMULA;
//  }
//  public String getNOMECONTADEBITO()
//  {
//    return m_NOMECONTADEBITO;
//  }
//  public String getNOMECONTACREDITO()
//  {
//    return m_NOMECONTACREDITO;
//  }
//  public String getTEXTOCODIGOHISTORIO()
//  {
//    return m_TEXTOCODIGOHISTORIO;
//  }
//  public String getVALORPARTIDA()
//  {
//    return m_VALORPARTIDA;
//  }


// }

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

