package javacalamusteste;

//PlanoDeContasTableData 15-01-2005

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
class PlanoDeContasTableData
  public PlanoDeContasTableData()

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
  public int     zerarCodigoDeClassificacao(conn)


class PlanContData
  public PlanContData(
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

public class PlanoDeContasTableData extends AbstractTableModel
{

  String strConsultaSQL; // = "SELECT * from lancamentos"; 
  Connection conn = null; //20-07
  int    intMAX             = 0;
  int    intCOUNT           = 0;
  //protected Vector       m_vector;
  int intCodigoReduzidoSeguinte = 0;

  //-------------- posicao dos campos ----------------
  int intPosCODIGOREDUZIDO         =  0;
  int intPosTIPODECONTA            =  1;
  int intPosCODIGODECLASSIFICACAO  =  2;
  int intPosNOMEDACONTA            =  3;
  int intPosSALDOINICIACAO         =  4;
  int intPosGRAU                   =  5;
  int intPosDATAINIC               =  6;
  int intPosDATAFIN                =  7;
  int intPosSALDINICDEB            =  8;
  int intPosSALDINICCRED           =  9;
  int intPosMOVDEB                 = 10;
  int intPosMOVCRED                = 11;
  int intPosSALDFINDEB             = 12;
  int intPosSALDFINCRED            = 13;

  String strNomeCampos[] = { // Numero do campo
    "CODIGOREDUZIDO"       , //  0
    "TIPODECONTA"          , //  1
    "CODIGODECLASSIFICACAO", //  2
    "NOMEDACONTA"          , //  3
    "SALDOINICIACAO"       , //  4
    "GRAU"                 , //  5
    "DATAINIC"             , //  6
    "DATAFIN"              , //  7
    "SALDINICDEB"          , //  8
    "SALDINICCRED"         , //  9
    "MOVDEB"               , // 10
    "MOVCRED"              , // 11
    "SALDFINDEB"           , // 12
    "SALDFINCRED"          , // 13
  };
  //-------------------------------------------------- 

  //static final public ColumnData m_columns[] = 
  static final public PlanContColumnData m_columns[] = 
  {
    new PlanContColumnData("CODIGOREDUZIDO"       ,100,JLabel.RIGHT),
    new PlanContColumnData("TIPODECONTA"          ,100,JLabel.RIGHT),
    new PlanContColumnData("CODIGODECLASSIFICACAO",100,JLabel.RIGHT),
    new PlanContColumnData("NOMEDACONTA"          ,100,JLabel.RIGHT),
    new PlanContColumnData("SALDOINICIACAO"       ,100,JLabel.RIGHT),
    new PlanContColumnData("GRAU"                 ,100,JLabel.RIGHT),
    new PlanContColumnData("DATAINIC"             ,100,JLabel.RIGHT),
    new PlanContColumnData("DATAFIN"              ,100,JLabel.RIGHT),
    new PlanContColumnData("SALDINICDEB"          ,100,JLabel.RIGHT),
    new PlanContColumnData("SALDINICCRED"         ,100,JLabel.RIGHT),
    new PlanContColumnData("MOVDEB"               ,100,JLabel.RIGHT),
    new PlanContColumnData("MOVCRED"              ,100,JLabel.RIGHT),
    new PlanContColumnData("SALDFINDEB"           ,100,JLabel.RIGHT),
    new PlanContColumnData("SALDFINCRED"          ,100,JLabel.RIGHT),
  };

  protected SimpleDateFormat m_frm;
  //protected Vector           m_vector;
  public    Vector           m_vector;
  protected Date             m_date;

  //String nomeArq      = "JavaCalamus.ini";
  //String nomeServidor = "";
  //String caminhoBD    = "";

  public PlanoDeContasTableData()
  {
    //m_frm    = new SimpleDateFormat("MM/dd/yyyy");
    String pattern = "yyyy-MM-dd";
    SimpleDateFormat m_frm  = new SimpleDateFormat(pattern); //2020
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
    //return m_vector == null ? 0 : m_vector.size(); 
    if(m_vector == null){  //20220502
       return 0;
    } else {
        return m_vector.size();
    }
    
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
    PlanContData row = (PlanContData) m_vector.elementAt(nRow);
    switch(nCol)
    {
      
      case  0: return row.m_CODIGOREDUZIDO       ; 
      case  1: return row.m_TIPODECONTA          ; 
      case  2: return row.m_CODIGODECLASSIFICACAO; 
      case  3: return row.m_NOMEDACONTA          ; 
      case  4: return row.m_SALDOINICIACAO       ; 
      case  5: return row.m_GRAU                 ; 
      case  6: return row.m_DATAINIC             ; 
      case  7: return row.m_DATAFIN              ; 
      case  8: return row.m_SALDINICDEB          ; 
      case  9: return row.m_SALDINICCRED         ; 
      case 10: return row.m_MOVDEB               ; 
      case 11: return row.m_MOVCRED              ; 
      case 12: return row.m_SALDFINDEB           ; 
      case 13: return row.m_SALDFINCRED          ; 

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
    PlanContData row = (PlanContData) m_vector.elementAt(nRow);
    return row;
  }


  //............................................

  public String getTitle()
  {
    if(m_date == null)
    {
      return "Plano de Contas"; //Lan�amentos";
    }
    return "O que sera?"; //Stock Quotes at " + m_frm.format(m_date);
  }
  
  //...........................................
  public Object getPosicao(int intPosicao)
  {
    return m_vector.get(intPosicao); 
  } 
  //............................................

  //###############################################################
  //public void retrieveDataPCLTD( String strConsultaSQL) throws SQLException, ClassNotFoundException
  public void retrieveDataPCLTD( String strConsultaSQL, Connection con) throws SQLException, ClassNotFoundException
  {
   
   // conn = con; 
      con = null;
      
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
    String strMensagemDeErro = "";
    int intResultado      = 0;

    //ConectarFirebird fireBird  = new ConectarFirebird();
    //=======================================================

    m_vector = new Vector();
    PreparedStatement pst = null;
    //++++++++++++++++++ 20/07/2004 +++++++++++++++++++++++++++++++++++++++++++++++++++++++++
    try
    {
      //if(conn == null)
      //{
      //  //...............................................................
      //  try 
      //  {
      //     ConectarFirebird fireBird  = new ConectarFirebird();
      //     conn = fireBird.abrirBD();
      //     if(conn == null)
      //     {
      //       System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
      //     }
      //     else
      //     {
      //       System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
      //     }
      //     new UPlanoContas();      //conn); 20220503
      //  }
      //  catch(Exception ex) 
      //  {
      //    ex.printStackTrace();
      //  }
    // }

     //else
     //{
       System.out.println("conn diferente de null");
     //}   
     //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
      //.................................................................

      pst = conn.prepareStatement(strConsultaSQL); //QUERY);

      ResultSet results = pst.executeQuery();
      
      while(results.next())
      {
        long   CODIGOREDUZIDO         = results.getLong( 1);
        String TIPODECONTA            = results.getString( 2);
        String CODIGODECLASSIFICACAO  = results.getString( 3);
        String NOMEDACONTA            = results.getString( 4);
        double SALDOINICIACAO         = results.getDouble( 5);
        long   GRAU                   = results.getLong( 6);
        Date   DATAINIC               = results.getDate( 7);
        Date   DATAFIN                = results.getDate( 8);
        double SALDINICDEB            = results.getDouble( 9);
        double SALDINICCRED           = results.getDouble(10);
        double MOVDEB                 = results.getDouble(11);
        double MOVCRED                = results.getDouble(12);
        double SALDFINDEB             = results.getDouble(13);
        double SALDFINCRED            = results.getDouble(14);

        //System.out.println("Codigo de Classificacao " + CODIGODECLASSIFICACAO);
        //-----------------------------------------------
        m_vector.addElement(new PlanContData(

              CODIGOREDUZIDO       ,
              TIPODECONTA          ,
              CODIGODECLASSIFICACAO,
              NOMEDACONTA          ,
              SALDOINICIACAO       ,
              GRAU                 ,
              DATAINIC             ,
              DATAFIN              ,
              SALDINICDEB          ,
              SALDINICCRED         ,
              MOVDEB               ,
              MOVCRED              ,
              SALDFINDEB           ,
              SALDFINCRED          

         ));
      }
    }
    catch(SQLException e)
	{
			System.out.println("JCT SQL Exception... Erro dos Bravos");
			e.printStackTrace();
	}
    
                
            
    finally
    {
      if(pst  != null) pst.close();
      //if(conn != null) conn.close();  //20-07-04
      if (conn != null) {
		try {
			conn.close(); // <-- This is important
		} catch (SQLException e) {
			// handle exception 
		}
	}
      
    }

  }
  //............................................

  
  //##############################################################
  	//======================== retrieveDataPCLTD sem con ==============================================
	public void retrieveDataPCLTD( String strConsultaSQL ) throws SQLException, ClassNotFoundException
	{
            //conn = con; 
            //=======================================================
            String strMensagemDeErro = "";
            int intResultado      = 0;
            //=======================================================
            m_vector = new Vector();
            PreparedStatement pst = null;
            //-------------------------------------- 2022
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
		//++++++++++++++++++ 20/07/2004 +++++++++++++++++++++++++++++++++++++++++++++++++++++++++
		try
		{
			pst = conn.prepareStatement(strConsultaSQL); //QUERY);
			ResultSet results = pst.executeQuery();
			while(results.next())
			{
				long   CODIGOREDUZIDO         = results.getLong( 1);
				String TIPODECONTA            = results.getString( 2);
				String CODIGODECLASSIFICACAO  = results.getString( 3);
				String NOMEDACONTA            = results.getString( 4);
				double SALDOINICIACAO         = results.getDouble( 5);
				long   GRAU                   = results.getLong( 6);
				Date   DATAINIC               = results.getDate( 7);
				Date   DATAFIN                = results.getDate( 8);
				double SALDINICDEB            = results.getDouble( 9);
				double SALDINICCRED           = results.getDouble(10);
				double MOVDEB                 = results.getDouble(11);
				double MOVCRED                = results.getDouble(12);
				double SALDFINDEB             = results.getDouble(13);
				double SALDFINCRED            = results.getDouble(14);

				System.out.println("Codigo de Classificacao " + CODIGODECLASSIFICACAO);
				//-----------------------------------------------
				m_vector.addElement(new PlanContData(
					CODIGOREDUZIDO       ,
					TIPODECONTA          ,
					CODIGODECLASSIFICACAO,
					NOMEDACONTA          ,
					SALDOINICIACAO       ,
					GRAU                 ,
					DATAINIC             ,
					DATAFIN              ,
					SALDINICDEB          ,
					SALDINICCRED         ,
					MOVDEB               ,
					MOVCRED              ,
					SALDFINDEB           ,
					SALDFINCRED          
				));	
			}
		}
		finally
		{
			if(pst  != null) pst.close();
			//if(conn != null) conn.close();  //20-07-04
		}
	}
	//################## Fim retrieveDataPCLTD sem con ###########################

  
  
  /*
  //public void retrieveDataPCLTD( String strConsultaSQL) throws SQLException, ClassNotFoundException
  public void retrieveDataPCLTD( String strConsultaSQL, Connection con) throws SQLException, ClassNotFoundException
  {
    con =null;
    //conn = con; 
 
    //=======================================================
    String strMensagemDeErro = "";
    int intResultado      = 0;

    //ConectarFirebird fireBird  = new ConectarFirebird();
    //=======================================================

    m_vector = new Vector();
    PreparedStatement pst = null;
    //++++++++++++++++++ 20/07/2004 +++++++++++++++++++++++++++++++++++++++++++++++++++++++++
   
    //try
    //{
    //  if(conn == null)
    //  {
    //    //...............................................................
    //    try 
    //    {
    //       ConectarFirebird fireBird  = new ConectarFirebird();
    //       conn = fireBird.abrirBD();
    //       if(conn == null)
    //       {
    //         System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
    //       }
    //       else
    //       {
    //         System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
    //       }
    //       new UPlanoContas(conn);      
    //    }
    //    catch(Exception ex) 
    //    {
    //      ex.printStackTrace();
    //    }
     //}

     //else
     //{
     //  System.out.println("conn diferente de null");
     //}   
    
     //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
     		//--------------------------------------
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
        new UPlanoContas(); //conn);  20220503
      //.................................................................
      pst = conn.prepareStatement(strConsultaSQL); //QUERY);
      ResultSet results = pst.executeQuery();
      while(results.next())
      {
        long   CODIGOREDUZIDO         = results.getLong( 1);
        String TIPODECONTA            = results.getString( 2);
        String CODIGODECLASSIFICACAO  = results.getString( 3);
        String NOMEDACONTA            = results.getString( 4);
        double SALDOINICIACAO         = results.getDouble( 5);
        long   GRAU                   = results.getLong( 6);
        Date   DATAINIC               = results.getDate( 7);
        Date   DATAFIN                = results.getDate( 8);
        double SALDINICDEB            = results.getDouble( 9);
        double SALDINICCRED           = results.getDouble(10);
        double MOVDEB                 = results.getDouble(11);
        double MOVCRED                = results.getDouble(12);
        double SALDFINDEB             = results.getDouble(13);
        double SALDFINCRED            = results.getDouble(14);
        System.out.println("Codigo de Classificacao " + CODIGODECLASSIFICACAO);
        //-----------------------------------------------
        m_vector.addElement(new PlanContData(

              CODIGOREDUZIDO       ,
              TIPODECONTA          ,
              CODIGODECLASSIFICACAO,
              NOMEDACONTA          ,
              SALDOINICIACAO       ,
              GRAU                 ,
              DATAINIC             ,
              DATAFIN              ,
              SALDINICDEB          ,
              SALDINICCRED         ,
              MOVDEB               ,
              MOVCRED              ,
              SALDFINDEB           ,
              SALDFINCRED          

         ));
    
        // finally {
			if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
	//}
      //}
    }
    //finally
    //{
    //  if(pst  != null) pst.close();
    //  //if(conn != null) conn.close();  //20-07-04
    //}
   
  }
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
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
           }
           else
           {
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
           }
           new UPlanoContas();      //conn); 202205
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
        long   CODIGOREDUZIDO         = results.getLong( 1);
        String TIPODECONTA            = results.getString( 2);
        String CODIGODECLASSIFICACAO  = results.getString( 3);
        String NOMEDACONTA            = results.getString( 4);
        double SALDOINICIACAO         = results.getDouble( 5);
        long   GRAU                   = results.getLong( 6);
        Date   DATAINIC               = results.getDate( 7);
        Date   DATAFIN                = results.getDate( 8);
        double SALDINICDEB            = results.getDouble( 9);
        double SALDINICCRED           = results.getDouble(10);
        double MOVDEB                 = results.getDouble(11);
        double MOVCRED                = results.getDouble(12);
        double SALDFINDEB             = results.getDouble(13);
        double SALDFINCRED            = results.getDouble(14);

        //System.out.println("Codigo de Classificacao " + CODIGODECLASSIFICACAO);
        //-----------------------------------------------
        m_vector.addElement(new PlanContData(

              CODIGOREDUZIDO       ,
              TIPODECONTA          ,
              CODIGODECLASSIFICACAO,
              NOMEDACONTA          ,
              SALDOINICIACAO       ,
              GRAU                 ,
              DATAINIC             ,
              DATAFIN              ,
              SALDINICDEB          ,
              SALDINICCRED         ,
              MOVDEB               ,
              MOVCRED              ,
              SALDFINDEB           ,
              SALDFINCRED          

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

*/
  //............................................

  public static void main(String args[])
  {
    //-----------------------------------------
    if(args.length > 0) //== 1)
    {
      System.out.println("Otto Fuchshuber\nJavaCalamus\nPlanoDeContasTableData 15-01-2005");
      return;
    }

    //-----------------------------------------

    PlanoDeContasTableData frame = new PlanoDeContasTableData();
    System.out.println("Edicao de 13-01-2005");
    try 
    {
      Connection conn = null;
      frame.retrieveDataPCLTD("select * from planodecontas", frame.conn);

      int intPosicao                  = 4;
      int    intCodigoReduzido        = 0;
      String strCodigodeClassificacao = "";

      String strDataInicial = "01.10.2000";
      String strDataFinal   = "31.10.2000";
 
      //...............................................
      //PlanContData p = (PlanContData)frame.m_vector.get(intPosicao);
      //----------------------------------------------
      //strCodigodeClassificacao = p.getCodigoClassificacao();

      //System.out.println("Codigo de Classificacao " + strCodigodeClassificacao); //p.getCodigoClassificacao()); 
      //System.out.println("Maior CodRed Seguinte " + frame.apurarOMaiorCodRedLivre()); 
      //System.out.println("contagem de Registros " + frame.contagemDeRegistros());
      //System.out.println("Maior Codigo Reduzido " + frame.buscarMaiorCodigoReduzido());  
      //System.out.println("Nome do Campo " +  frame.strNomeCampos[frame.intPosNOMEDACONTA]);
      //System.out.println("getValueAt(3,frame.intPosNOMEDACONTA) " + frame.getValueAt(3,frame.intPosNOMEDACONTA ) );
      //System.out.println("Maior Grau " + frame.apurarOMaiorGrau());
      //System.out.println("acharCodRed " + frame.acharCodRed("5") );
      //System.out.println("acharCodigoContabil " + frame.acharCodContabil("1.1.1.01.002"));

      UPlanoContas planoDeContas = new UPlanoContas();

      //planoDeContas.gerarPeriodoNovo(conn, strDataInicial, strDataFinal);
      //frame.apurarSaldosContasSinteticas(conn);  
      //frame.apurarSaldos(conn);
      frame.intGerarPeriodo(conn, strDataInicial, strDataFinal);

    }
    catch(Exception ex) 
    {
      ex.printStackTrace();
    }

  }

  //===================== Metodos Otto =================================
  public int intGerarPeriodo(Connection con, String strDataInicial, String strDataFinal) 
  {
     int intErro = 0;
     
     //---------------------------------------------------      
	String strDataUSInic = strDataInicial.substring(6,10) + "-" +
		strDataInicial.substring(3,5) + "-" +
		strDataInicial.substring(0,2);
	strDataInicial = strDataUSInic;
	String strDataUSFin = strDataFinal.substring(6,10) + "-" +
		strDataFinal.substring(3,5) + "-" +
		strDataFinal.substring(0,2);
	strDataFinal = strDataUSFin;
	//---------------------------------------------------
        System.out.println("PlanoDeContasTableData intGerarPeriodo strDataInicial  " + strDataInicial +  " strDataFinal " + strDataFinal + "<&&&&&&&&&&&&&&&&&&&&&&&&<<");
     conn = con;
     reAtivarConexao(conn);

     UPlanoContas planoDeContas = new UPlanoContas();

     try
     {
 //Não Desmarcar      planoDeContas.gerarPeriodoNovo(conn, strDataInicial, strDataFinal);
       System.out.println("ANTES DEapurarSaldosContasSinteticas<UUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUU<<<<");
       apurarSaldosContasSinteticas(conn);  
       apurarSaldos(conn);
       planoDeContas.zerarCampoSaldoIniciacaoDoPlanoDeContas(conn);
     }
     catch(Exception ex) 
     {
       ex.printStackTrace();
     }  
     return intErro;
  }
  //--------------------- apurarSaldosContasSinteticas -----------------
   public int  apurarSaldosContasSinteticas(Connection con)
   {
       con = null;
     //conn = con;
     reAtivarConexao(conn);
     
     System.out.println("ENTROU EM apurarSaldosContasSinteticas <hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh<<<<");
     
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

     int  intErro = 0;
     int  intGrauMaximo = 0;
     UPlanoContas planodecontas = new UPlanoContas();

     intGrauMaximo =  planodecontas.apurarGrauMaximoDaTabela(conn);
     if(intGrauMaximo <= 0)
     { 
        //"223 Falhou a apura��o do Grau M�ximo da Tabela PlanoDeContas"
        intErro = 223;
        return intErro;
     }
     //strConsultaSQL = "Select * From PlanoDeContas where tipodeconta = 'A' Order By codigodeclassificacao";
     //try
     //{
     //   retrieveDataPCLTD( strConsultaSQL, conn);
     //}
     //catch(Exception ex) 
     //{
     //  ex.printStackTrace();
     //}

     UCalamGeral calamgeral = new UCalamGeral();
 
     //int    intGrauMaximo        = 0;
     int    intI                 = 0;
     String strClassificacaoPai  = "";
     String strClassificacaoPai2 = "";

     String strConsultaSQL       = "";
     String strConsultaSQLSint   = "";

     String strUpdateSQL         = "";

     int    intProgresso         = 0;

   String strdebitoinic        = "";
   String strcreditoinic       = "";
   String strmovideb           = "";
   String strmovicred          = "";
   String strfinaldeb          = "";
   String strfinalcred         = "";

   String strGrau              = "";

   double dblSALDINICDEB  = 0;
   double dblSALDINICCRED = 0;
   double dblMOVDEB       = 0;
   double dblMOVCRED      = 0;
   double dblSALDFINDEB   = 0;
   double dblSALDFINCRED  = 0;

   String strCODIGODECLASSIFICACAO = "";
   String strSALDINICDEB  = "";
   String strSALDINICCRED = "";
   String strMOVDEB   = "";
   String strMOVCRED  = "";

   int intGrau    = 0;

   for(intI = intGrauMaximo - 1; intI > 0; intI--) // downto 1 do
   { 
     intGrau = intI + 1;
     strGrau = String.valueOf(intGrau);

     //'select * from planodecontas where grau = ' + IntToStr(intI)
     //DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Close;
     //DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandText := 'select * from planodecontas where grau = ' + IntToStr(intI);
     //DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Open;

     //DataModule1AuxiliarCLX.SQLDataSetPlanContAux.First;

     try
     {
       strConsultaSQL = "select * from planodecontas where grau = " + String. valueOf(intI);
       retrieveDataPCLTD( strConsultaSQL, conn);
     }
     catch(Exception ex) 
     {
       ex.printStackTrace();
     }



//######################################################################################
     Enumeration enumer = m_vector.elements();
     int intIteracoes = 0;

     //String planodecontas.determinarCodContabilPai(String strCodContabilFilho )

     while(enumer.hasMoreElements())
     {
        enumer.nextElement();
 
        dblSALDINICDEB  = 0;
        dblSALDINICCRED = 0;
        dblMOVDEB       = 0;
        dblMOVCRED      = 0;
        dblSALDFINDEB   = 0;
        dblSALDFINCRED  = 0;

        PlanContData p = (PlanContData)m_vector.get(intIteracoes);

        strCODIGODECLASSIFICACAO = p.getCodigoClassificacao();
        //dblSALDINICDEB  = p.getSaldInicDeb().doubleValue() ;
        //dblSALDINICCRED = p.getSaldInicCred().doubleValue();
        //dblMOVDEB       = p.getMovDeb().doubleValue()      ;
        //dblMOVCRED      = p.getMovCred().doubleValue()     ;

        strSALDINICDEB  = "";
        strSALDINICCRED = "";
        strMOVDEB   = "";
        strMOVCRED  = "";

        //strSALDINICDEB  = String.valueOf(dblSALDINICDEB);
        //strSALDINICCRED = String.valueOf(dblSALDINICCRED);
        //strSALDFINDEB   = String.valueOf(dblSALDFINDEB);
        //strSALDFINCRED  = String.valueOf(dblSALDFINCRED);

        //strUpdateSQL = "update PlanoDeContas set " + 
        // " SaldInicDeb  = " + strSALDINICDEB  + ", " + 
        // " SaldInicCred = " + strSALDINICCRED + ", " +
        // " SaldFinDeb   = " + strSALDFINDEB   + ", " +
        // " SaldFinCred  = " + strSALDFINCRED  + "  " +
        // " where CODIGODECLASSIFICACAO = '" + strCODIGODECLASSIFICACAO.trim() + "'"; 


        //System.out.println(strCODIGODECLASSIFICACAO + " " + strSALDINICDEB);
        //===========================================================================
        //----------------- Totalizar grau anterior --------------------
         try
         {
             strConsultaSQLSint = "select sum(saldinicdeb) as debitoinic, " + 
                 " sum(saldiniccred) as creditoinic , " + 
                 " sum(movdeb) as movideb,sum(movcred) as movicred  " +
                 " from planodecontas where codigodeclassificacao like  '" + strCODIGODECLASSIFICACAO.trim() + "%'" +
                 "  and grau = " + strGrau;
             System.out.println("UPlanoDeContas apurarSaldosContasSinteticas  " + strConsultaSQLSint + ">>UUUUUUUUUUUUUUUUUUUUUUUUUUUUU>");

             Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
             ResultSet rsTot = stm.executeQuery(strConsultaSQLSint);
              rsTot.next();
              if(rsTot.getString("debitoinic") == null)
              {  
                strSALDINICDEB  = "0";
              }
              else
              { 
                strSALDINICDEB  = rsTot.getString("debitoinic");
              }
              //-------------------------------------------------
              if(rsTot.getString("creditoinic") == null)
              {  
                strSALDINICCRED  = "0";
              }
              else
              { 
                strSALDINICCRED = rsTot.getString("creditoinic");
              }
              //------------------------------------------------- 
              if(rsTot.getString("movideb") == null)
              {  
                strMOVDEB  = "0";
              }
              else
              { 
                strMOVDEB       = rsTot.getString("movideb");
              }
              //-------------------------------------------------
              if(rsTot.getString("movicred") == null)
              {  
                strMOVCRED  = "0";
              }
              else
              { 
                strMOVCRED      = rsTot.getString("movicred");
              }
             //--------------------------------------
             //System.out.println(strCODIGODECLASSIFICACAO + " " + strSALDINICDEB);
           }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
           ex.printStackTrace();
         }


        //----------------- Gravar no grau atual ------------------------

        strUpdateSQL = "update PlanoDeContas set " + 
         " SaldInicDeb  = " + strSALDINICDEB  + ", " + 
         " SaldInicCred = " + strSALDINICCRED + ", " +
         " MovDeb   = " + strMOVDEB           + ", " +
         " MovCred  = " + strMOVCRED          + "  " +
         " where CODIGODECLASSIFICACAO = '" + strCODIGODECLASSIFICACAO.trim() + "'"; 

         try
         {
           //......................................................
           Statement stmPC = conn.createStatement();
           int intUpdateCount = stmPC.executeUpdate(strUpdateSQL); //strConsultaSQL);
           //.............................................
         }  //Fim Try
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
           ex.printStackTrace();
         }
         //===========================================================================

        intIteracoes += 1;
      }

//######################################################################################

    } //Fim end;  //Grau
             //finally {
			if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
		//}

   

      return intErro;
   } //Fim apurarSaldosContasSinteticas


   //-------------------- apurarSaldos ----------------------------------------
   public int apurarSaldos(Connection con)  throws SQLException, ClassNotFoundException
   {
     int  intErro = 0;
     long lngQuantidadeDeRegistros = 0;

     UPlanoContas planoDeContas = new UPlanoContas();
     //conn = con;
     con = null;
     //reAtivarConexao(conn);
     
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

     lngQuantidadeDeRegistros = planoDeContas.contarLinhasTabelaPlanoDeContas(conn);


     //Vector(int�initialCapacity, int�capacityIncrement)

     //m_vector = new Vector((int) lngQuantidadeDeRegistros, 50);

     //strConsultaSQL = "Select * From PlanoDeContas where tipodeconta = 'A' Order By codigodeclassificacao";
     strConsultaSQL = "Select * From PlanoDeContas Order By codigodeclassificacao";
     retrieveDataPCLTD( strConsultaSQL, conn);
    
     //=====================================

     //long   CODIGOREDUZIDO,
     //String TIPODECONTA,
     String strCODIGODECLASSIFICACAO = "";
     //String NOMEDACONTA,
     //double SALDOINICIACAO,
     //long   GRAU,
     //Date   DATAINIC,
     //Date   DATAFIN,
     double dblSALDINICDEB  = 0;
     double dblSALDINICCRED = 0;
     double dblMOVDEB       = 0;
     double dblMOVCRED      = 0;
     double dblSALDFINDEB   = 0;
     double dblSALDFINCRED  = 0;

     String strSALDINICDEB  = "";
     String strSALDINICCRED = "";
     String strMOVDEB       = "";
     String strMOVCRED      = "";
     String strSALDFINDEB   = "";
     String strSALDFINCRED  = "";

     Enumeration enumer = m_vector.elements();
     //int    intCodigoReduzido = 0;
     //String strCodigoReduzido = "";
     int intIteracoes = 0;

     String strUpdateSQL = "";

     while(enumer.hasMoreElements())
     {
        enumer.nextElement();
 
        dblSALDINICDEB  = 0;
        dblSALDINICCRED = 0;
        dblMOVDEB       = 0;
        dblMOVCRED      = 0;
        dblSALDFINDEB   = 0;
        dblSALDFINCRED  = 0;

        PlanContData p = (PlanContData)m_vector.get(intIteracoes);

        strCODIGODECLASSIFICACAO = p.getCodigoClassificacao();
        dblSALDINICDEB  = p.getSaldInicDeb().doubleValue() ;
        dblSALDINICCRED = p.getSaldInicCred().doubleValue();
        dblMOVDEB       = p.getMovDeb().doubleValue()      ;
        dblMOVCRED      = p.getMovCred().doubleValue()     ;

        if(dblSALDINICDEB > dblSALDINICCRED)
        {
//          System.out.print(strCODIGODECLASSIFICACAO.trim() + "| " + dblSALDINICDEB + " | " + dblSALDINICCRED );
          dblSALDINICDEB  = dblSALDINICDEB - dblSALDINICCRED;
          dblSALDINICCRED = 0;
//          System.out.println("| "   + dblSALDINICDEB + " | " + dblSALDINICCRED );
        }
        else 
        {
          if(dblSALDINICCRED > dblSALDINICDEB)
          { 
//            System.out.print(strCODIGODECLASSIFICACAO.trim() + "| " + dblSALDINICDEB + " | " + dblSALDINICCRED );
            dblSALDINICCRED = dblSALDINICCRED - dblSALDINICDEB;
            dblSALDINICDEB  = 0;  
//            System.out.println("| "   + dblSALDINICDEB + " | " + dblSALDINICCRED );
          }
          else
          {
            //System.out.println("Antes =: "  + strCODIGODECLASSIFICACAO.trim() + ": " + dblSALDINICDEB + " | " + dblSALDINICCRED );
            dblSALDINICDEB  = 0;
            dblSALDINICCRED = 0;
            //System.out.println("Depois: "  + strCODIGODECLASSIFICACAO.trim() + ": " + dblSALDINICDEB + " | " + dblSALDINICCRED );
          }        
        }        


        dblSALDFINDEB  = dblSALDINICDEB +  dblMOVDEB;
        dblSALDFINCRED = dblSALDINICCRED + dblMOVCRED;

        if(dblSALDFINDEB > dblSALDFINCRED)
        {
          dblSALDFINDEB  = dblSALDFINDEB - dblSALDFINCRED;
          dblSALDFINCRED = 0;
        }
        else 
        {
          if(dblSALDFINCRED > dblSALDFINDEB)
          {
            dblSALDFINCRED = dblSALDFINCRED - dblSALDFINDEB;
            dblSALDFINDEB  = 0;
          }
          else
          {
            dblSALDFINDEB  = 0;
            dblSALDFINCRED = 0;
          }        
        }        

        //System.out.println(strCODIGODECLASSIFICACAO + ": " + dblSALDFINDEB + " " + dblSALDFINCRED );


      strSALDINICDEB  = "";
      strSALDINICCRED = "";
      strSALDFINDEB   = "";
      strSALDFINCRED  = "";

      strSALDINICDEB  = String.valueOf(dblSALDINICDEB);
      strSALDINICCRED = String.valueOf(dblSALDINICCRED);
      strSALDFINDEB   = String.valueOf(dblSALDFINDEB);
      strSALDFINCRED  = String.valueOf(dblSALDFINCRED);

      //System.out.println(strCODIGODECLASSIFICACAO.trim() + ": " + strSALDFINDEB + " " + strSALDFINCRED );

          //===========================================================================
          //strUpdateSQL = "update PlanoDeContas set "; 
          //strUpdateSQL = strUpdateSQL + "  SaldInicDeb = " + strSALDINICDEB;
          //strUpdateSQL = strUpdateSQL + " , SaldInicCred = " + strSALDINICCRED ;
          //strUpdateSQL = strUpdateSQL + " , SaldFinDeb = " + strSALDFINDEB;
          //strUpdateSQL = strUpdateSQL + " , SaldFinCred = " + strSALDFINCRED;
          //strUpdateSQL = strUpdateSQL + " where CODIGODECLASSIFICACAO = '" + strCODIGODECLASSIFICACAO.trim() + "'"; 

      strUpdateSQL = "update PlanoDeContas set " + 
       " SaldInicDeb  = " + strSALDINICDEB  + ", " + 
       " SaldInicCred = " + strSALDINICCRED + ", " +
       " SaldFinDeb   = " + strSALDFINDEB   + ", " +
       " SaldFinCred  = " + strSALDFINCRED  + "  " +
       " where CODIGODECLASSIFICACAO = '" + strCODIGODECLASSIFICACAO.trim() + "'"; 

       //System.out.println(strUpdateSQL); 
          //===========================================================================

          try
          {
            //......................................................
            Statement stmPC = conn.createStatement();
            int intUpdateCount = stmPC.executeUpdate(strUpdateSQL); //strConsultaSQL);
            //.............................................

          }  //Fim Try
          catch(SQLException ex) //Exception ex)  //
          {
            System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
            ex.printStackTrace();
          }

          //===========================================================================

        intIteracoes += 1;
      }


      System.out.println(" >>>> Fim apurarSaldos <<<<");
    
    //==================================================



//ottto

/*
   // Ideia Inicial:
   // a) Criar Vector Object no tamanho da tabela PlanoDecontas com as colunas
   //    rs.getString("CODIGODECLASSIFICACAO")
   //    rs.getString("SALDINICDEB")          
   //    rs.getString("SALDINICCRED")         
   //    rs.getString("MOVDEB")               
   //    rs.getString("MOVCRED")              
   //    rs.getString("SALDFINDEB")           
   //    rs.getString("SALDFINCRED")
   // b) Povoar este Vector 
   // c) Calcular os saldos inicial e final
   // d) Gravar saldos na tabela PlanoDeContas



var
   CalamGeral:        TCalamGeral;

   curInicDebPC:      Currency;
   curInicCredPC:     Currency;

   curSaldInicDebPC:  Currency;
   curSaldInicCredPC: Currency;
   curMovDebPC:       Currency;
   curMovCredPC:      Currency;
   curSaldFinDebPC:   Currency;
   curSaldFinCredPC:  Currency;

   curApuracaoDoSaldo: Currency;

   strUpdateSQL:      AnsiString;
   strClassPlanCont:  AnsiString;

   strSaldInicDebPC:  AnsiString;
   strSaldInicCredPC: AnsiString;
   strMovDebPC:       AnsiString;
   strMovCredPC:      AnsiString;
   strSaldFinDebPC:   AnsiString;
   strSaldFinCredPC:  AnsiString;

begin
  ApurarSaldos := 0;
  //-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-

   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := 'Select * From PlanoDeContas where tipodeconta = ''A'' Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetPlanCont.Open;

   CalamGeral := TCalamGeral.Create;

   DataModule1Basico.SQLDataSetPlanCont.First;

   while DataModule1Basico.SQLDataSetPlanCont.Eof = false do
   begin
     //-------------------------------------------
     curApuracaoDoSaldo := 0;
     strClassPlanCont := DataModule1Basico.SQLDataSetPlanCont.FieldByName('CodigoDeClassificacao').AsString;

     curInicDebPC     := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldInicDeb').AsCurrency;
     curInicCredPC    := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldInicCred').AsCurrency;
     curMovDebPC      := DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovDeb').AsCurrency;
     curMovCredPC     := DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovCred').AsCurrency;

     if curInicDebPC = curInicCredPC then
     begin
       curSaldInicDebPC  := 0;//curSaldFinDebPC  := 0;
       curSaldInicCredPC := 0;//curSaldFinCredPC := 0;
     end
     else
     begin
       if curInicDebPC > curInicCredPC then
       begin
         curSaldInicDebPC  := curInicDebPC - curInicCredPC;;
         curSaldInicCredPC := 0;
       end
       else  //curInicDebPC < curInicCredPC
       begin
         curSaldInicDebPC  := 0;
         curSaldInicCredPC := curInicCredPC - curInicDebPC;
       end
     end;

     curApuracaoDoSaldo := curInicDebPC - curInicCredPC + curMovDebPC - curMovCredPC;

     if curApuracaoDoSaldo = 0 then
     begin
        curSaldFinDebPC  := 0;
        curSaldFinCredPC := 0;
     end
     else
     begin
       if curApuracaoDoSaldo > 0 then
       begin
         curSaldFinDebPC  := curApuracaoDoSaldo;
         curSaldFinCredPC := 0;
       end
       else
       begin
         curSaldFinDebPC  := 0;
         curSaldFinCredPC := curApuracaoDoSaldo * -1;
       end
     end;

     //-----------------------------------------------------
     strSaldInicDebPC  := CurrToStr(curSaldInicDebPC);
     strSaldInicCredPC := CurrToStr(curSaldInicCredPC);
     //strMovDebPC       := CurrToStr(curMovDebPC);
     //strMovCredPC      := CurrToStr(curMovCredPC);
     strSaldFinDebPC   := CurrToStr(curSaldFinDebPC);
     strSaldFinCredPC  := CurrToStr(curSaldFinCredPC);

     strSaldInicDebPC  := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strSaldInicDebPC);
     strSaldInicCredPC := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strSaldInicCredPC);
     //strMovDebPC       := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strMovDebPC);
     //strMovCredPC      := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strMovCredPC);
     strSaldFinDebPC   := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strSaldFinDebPC);
     strSaldFinCredPC  := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strSaldFinCredPC);
     //-----------------------------------------------------

     strUpdateSQL := 'update PlanoDeContas set SaldInicDeb = ' + strSaldInicDebPC;
     strUpdateSQL := strUpdateSQL + ' , SaldInicCred = ' + strSaldInicCredPC;
     //strUpdateSQL := strUpdateSQL + ' , movdeb       = ' + strMovDebPC;
     //strUpdateSQL := strUpdateSQL + ' , movcred      = ' + strMovCredPC;
     strUpdateSQL := strUpdateSQL + ' , saldfindeb   = ' + strSaldFinDebPC;
     strUpdateSQL := strUpdateSQL + ' , saldfincred  = ' + strSaldFinCredPC;
     strUpdateSQL := strUpdateSQL + ' where codigodeclassificacao = ';
     strUpdateSQL := strUpdateSQL + QuotedStr(Trim(strClassPlanCont)) ;

     DataModule1Basico.SQLConnection1.ExecuteDirect(strUpdateSQL);

     //-------------------------------------------
     DataModule1Basico.SQLDataSetPlanCont.Next;
   end;
   FreeAndNil(CalamGeral);
*/
        //finally {
			if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
		//}

     return intErro;

   } //Fim apurarSaldos


   //====================================================
   public void reAtivarConexao(Connection con)
   {
     //===================== Acessando o Firebird ==============================
     try
     {
       conn = con;
       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
            ConectarFirebird fireBird  = new ConectarFirebird();
            conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. UPlanoContas  conn igual null");
            }
            else
            {
              System.out.println("2. UPlanoContas  conn NOT igual null");
            }
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
   
       } 
       else
       {
         System.out.println("UPlandoContas conn diferente de null");
       }  //fim if..else
     }  //Fim Try

     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

     //===========================================================================
  } //Fim reativarConexao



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
       PlanContData p = (PlanContData)m_vector.get(intIteracoes);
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
       PlanContData p = (PlanContData)m_vector.get(intIteracoes);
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
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
           }
           else
           {
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
           }
           new UPlanoContas();      //conn);  20220503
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
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
           }
           else
           {
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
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
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
           }
           else
           {
             System.out.println("2. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
           }
           new UPlanoContas();      //conn);  20220503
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


}

class PlanContData
{

  public Long   m_CODIGOREDUZIDO;
  public String m_TIPODECONTA;
  public String m_CODIGODECLASSIFICACAO;
  public String m_NOMEDACONTA;
  public Double m_SALDOINICIACAO;
  public Long   m_GRAU;
  public Date   m_DATAINIC;
  public Date   m_DATAFIN;
  public Double m_SALDINICDEB;
  public Double m_SALDINICCRED;
  public Double m_MOVDEB;
  public Double m_MOVCRED;
  public Double m_SALDFINDEB;
  public Double m_SALDFINCRED;


  public PlanContData(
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
  {
     m_CODIGOREDUZIDO = new Long(CODIGOREDUZIDO);
     m_TIPODECONTA    = TIPODECONTA;
     m_CODIGODECLASSIFICACAO    = CODIGODECLASSIFICACAO;
     m_NOMEDACONTA    = NOMEDACONTA;
     m_SALDOINICIACAO = new Double(SALDOINICIACAO);
     m_GRAU           = new Long(GRAU);
     m_DATAINIC       = DATAINIC;
     m_DATAFIN        = DATAFIN;
     m_SALDINICDEB    = new Double(SALDINICDEB);
     m_SALDINICCRED   = new Double(SALDINICCRED);
     m_MOVDEB         = new Double(MOVDEB);
     m_MOVCRED        = new Double(MOVCRED);
     m_SALDFINDEB     = new Double(SALDFINDEB);
     m_SALDFINCRED    = new Double(SALDFINCRED);
  }

  public Long getCodigoReduzido()
  {
     return m_CODIGOREDUZIDO;
  }
  public String getTipoDeConta()
  {
     return m_TIPODECONTA;
  }
  public String getCodigoClassificacao()
  {
    return m_CODIGODECLASSIFICACAO;
  }
  public String getNomeDaConta()
  {
    return m_NOMEDACONTA;
  }
  public Double getSaldoIniciacao()
  {
    return m_SALDOINICIACAO;
  }
  public Long getGrau()
  {
    return m_GRAU;
  }
  public Date getDataInic() 
  {
    return m_DATAINIC;
  }
  public Date getDataFin()
  {
    return m_DATAFIN;
  }
  public Double getSaldInicDeb()
  {
    return m_SALDINICDEB;
  }
  public Double getSaldInicCred()
  {
    return m_SALDINICCRED;
  }
  public Double getMovDeb()
  {
    return m_MOVDEB;
  }
  public Double getMovCred()
  {
    return m_MOVCRED;
  }
  public Double getSaldFinDeb()
  {
    return m_SALDFINDEB;
  }
  public Double getSaldFinCred()
  {
    return m_SALDFINCRED;
  }


}


class PlanContColumnData
{
  public String m_title;
  public int    m_width;
  public int    m_alignment;

  PlanContColumnData(String title, int width, int alignment)
  {
    m_title     = title;
    m_width     = width;
    m_alignment = alignment;
  } 
}

/*
  CODIGOREDUZIDO
  TIPODECONTA
  CODIGODECLASSIFICACAO
  NOMEDACONTA
  SALDOINICIACAO
  GRAU
  DATAINIC
  DATAFIN
  SALDINICDEB
  SALDINICCRED
  MOVDEB
  MOVCRED
  SALDFINDEB
  SALDFINCRED

*/

