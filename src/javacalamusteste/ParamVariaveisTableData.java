package javacalamusteste;

//ParamVariaveisTableData 02-09-2004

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
class ParamVariaveisTableData
  

*/

public class ParamVariaveisTableData extends AbstractTableModel
{

  Connection conn        = null;
  //--------------------------------------------
  String strConsultaSQL  = "";
  int intPosicao         = 0;
  String nomeArq         = "JavaCalamus.ini";
  String nomeServidor    = "";
  String caminhoBD       = "";

  int    CODIGOHISTORICO = 0;
  String TEXTOHISTORICO  = "";


  protected Vector       m_vector;
  //----------------------------------------------
  /*
  MASCARA
  ULTIMACONTA
  ULTIMOHISTORICO
  ULTIMACLAVE
  PERIODOCONTABILINICIO
  PERIODOCONTABILFIM
  */

  int    intPosicaoAnt   = 0;
  int    intPosicaoPosInclusao = 0;

  int    MAX             = 0;
  int    COUNT           = 0;

  int intCodigoHistoricoSeguinte = 0;
  int intStatus          = 0; //0 = Inativo | 1 = Incluindo | 2 = Alterando


  //-------------- posicao dos campos ----------------
  int intPosCODIGOHISTORICO = 0;
  int intPosTEXTOHISTORICO  = 0;

  String strNomeCampos[] = { // Numero do campo
    "MASCARA",                 // 0
    "ULTIMACONTA",             // 1
    "ULTIMOHISTORICO",         // 2
    "ULTIMACLAVE",             // 3
    "PERIODOCONTABILINICIO",   // 4
    "PERIODOCONTABILFIM"       // 5

    //"CODIGOHISTORICO" , //  0
    //"TEXTOHISTORICO"    //  1
  };
  //-------------------------------------------------- 

  static final public ParamVarColumnData m_columns[] = 
  {
    new ParamVarColumnData("MASCARA"               ,100,JLabel.RIGHT),
    new ParamVarColumnData("ULTIMACONTA"           ,100,JLabel.RIGHT),
    new ParamVarColumnData("ULTIMOHISTORICO"       ,100,JLabel.RIGHT),
    new ParamVarColumnData("ULTIMACLAVE"           ,100,JLabel.RIGHT),
    new ParamVarColumnData("PERIODOCONTABILINICIO" ,100,JLabel.RIGHT),
    new ParamVarColumnData("PERIODOCONTABILFIM"    ,100,JLabel.RIGHT)

    //new HistoricoColumnData("CODIGOHISTORICO"       ,100,JLabel.RIGHT),
    //new HistoricoColumnData("TEXTOHISTORICO"        ,100,JLabel.RIGHT) //,
  };

  protected SimpleDateFormat m_frm;
  protected Date             m_date;

  public ParamVariaveisTableData() 
  {
    m_frm    = new SimpleDateFormat("MM/dd/yyyy");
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
    ParamVarData row = (ParamVarData) m_vector.elementAt(nRow);

    switch(nCol)
    {
      case  0: return row.m_MASCARA              ;
      case  1: return row.m_ULTIMACONTA          ;
      case  2: return row.m_ULTIMOHISTORICO      ;
      case  3: return row.m_ULTIMACLAVE          ;
      case  4: return row.m_PERIODOCONTABILINICIO;
      case  5: return row.m_PERIODOCONTABILFIM   ;

      //case  0: return row.m_CODIGOHISTORICO; 
      //case  1: return row.m_TEXTOHISTORICO ;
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
    ParamVarData row = (ParamVarData) m_vector.elementAt(nRow);

    return row;
  }


  //............................................

  public String getTitle()
  {
    if(m_date == null)
    {
      return "Par�metros Vari�veis"; 
    }
    return "O que sera?"; //Stock Quotes at " + m_frm.format(m_date);
  }
  
  //...........................................
  public Object getPosicao(int intPosicao)
  {
    return m_vector.get(intPosicao); 
  } 
  //............................................
//01110

   //public void retrieveDataParamVarLTD( String strConsultaSQL, Connection con) throws SQLException, ClassNotFoundException
  public void retrieveDataParamVarLTD( String strConsultaSQL) throws SQLException, ClassNotFoundException
  {
    //=======================================================
    String strMensagemDeErro = "";
    int intResultado      = 0;
    //conn = con;
    //Connection conec = null;
    //ConectarFirebird fireBird  = new ConectarFirebird();
    UHistoricos Historicos = new UHistoricos();
    //=======================================================

    m_vector = new Vector();
    PreparedStatement pst = null;
    //++++++++++++++++++ 27/08/2004 +++++++++++++++++++++++++++++++++++++++++++++++++++++++++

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
      //       System.out.println("1. ParamVariaveisTableData retrieveDataParamVarsLTD conec igual null");
      //     }
      //     else
      //     {
      //       System.out.println("1. ParamVariaveisTableData retrieveDataParamVarLTD conec NOT igual null");
      //     }
      //     new UHistoricos(conn); 
      //  }
      //  catch(Exception ex) 
      //  {
      //    ex.printStackTrace();
        //}
     //}

     //else
     //{
       //System.out.println("conn diferente de null");
     //}
     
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
     //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
      //.................................................................

      pst = conn.prepareStatement(strConsultaSQL); //QUERY);

      ResultSet results = pst.executeQuery();
      while(results.next())
      {
        String MASCARA               = results.getString(1);
        int    ULTIMACONTA           = results.getInt(2)   ;
        int    ULTIMOHISTORICO       = results.getInt(3)   ;
        int    ULTIMACLAVE           = results.getInt(4)   ;
        Date   PERIODOCONTABILINICIO = results.getDate(5)  ;
        Date   PERIODOCONTABILFIM    = results.getDate(6)  ;


        //int      CODIGOHISTORICO  = results.getInt( 1); 
        //String   TEXTOHISTORICO   = results.getString( 2); 
        //-----------------------------------------------

        m_vector.addElement(new ParamVarData(
              MASCARA              ,
              ULTIMACONTA          ,
              ULTIMOHISTORICO      ,
              ULTIMACLAVE          ,
              PERIODOCONTABILINICIO,
              PERIODOCONTABILFIM

              //CODIGOHISTORICO, 
              //TEXTOHISTORICO      
         ));
      }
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

  } // fim retrieve
  //............................................

  public static void main(String args[])
  {

    if(args.length > 0) //== 1)
    {
         System.out.println("Otto Fuchshuber\nJavaCalamus\nParamVarTableData 02-09-2004");
         return;
    }

    //PlanoDeContasTableData frame = new PlanoDeContasTableData();
    ParamVariaveisTableData frame = new ParamVariaveisTableData();

    System.out.println("Edicao de 02-09-2004");

    try 
    {
      //frame.retrieveDataPCLTD("select * from historicos");
      frame.retrieveDataParamVarLTD("select * from parametrosvariaveis");  ////, frame.conn);

      int    intPosicao        = 0;
      //int    intCodigoReduzido = 0;
      String strTextoParamVar    = "";

      //...............................................
      ParamVarData pv = (ParamVarData)frame.m_vector.get(intPosicao); 
      //----------------------------------------------
      strTextoParamVar = pv.getMascara();

      System.out.println("Mascara " + strTextoParamVar);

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
    Enumeration enum = m_vector.elements();
    int    intCodigoReduzido = 0;
    String strCodigoReduzido = "";
    int intIteracoes = 0;

    //System.out.println("intCodRed " + intCodRed );
    //long CodRed = 0;
    while(enum.hasMoreElements())
    {
       enum.nextElement();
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
             System.out.println("1. ParamVariaveisTableData retrieveDataParamVarLTD conec igual null");
           }
           else
           {
             System.out.println("1. ParamVariaveisTableData retrieveDataParamVarLTD conec NOT igual null");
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

     retrieveDataParamVarLTD("select * from parametrosvariaveis");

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
             System.out.println("1. PlanoDeContasTableData retrieveDataHistoricosLTD conec igual null");
           }
           else
           {
             System.out.println("1. PlanoDeContasTableData retrieveDataHistoricosLTD conec NOT igual null");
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

     retrieveDataHistoricosLTD("select * from planodecontas order by codigoreduzido");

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
             System.out.println("1. PlanoDeContasTableData retrieveDataHistoricosLTD conec igual null");
           }
           else
           {
             System.out.println("2. PlanoDeContasTableData retrieveDataHistoricosLTD conec NOT igual null");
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

*/
  //===================== /fim Metodos Otto ================


}

class ParamVarData
{

  //public Integer m_CODIGOHISTORICO;
  //public String  m_TEXTOHISTORICO;

  public String  m_MASCARA              ;
  public Integer m_ULTIMACONTA          ;
  public Integer m_ULTIMOHISTORICO      ;
  public Integer m_ULTIMACLAVE          ;
  public Date    m_PERIODOCONTABILINICIO;
  public Date    m_PERIODOCONTABILFIM   ;


  public ParamVarData(
       String  MASCARA              ,
       int     ULTIMACONTA          ,
       int     ULTIMOHISTORICO      ,
       int     ULTIMACLAVE          ,
       Date    PERIODOCONTABILINICIO,
       Date    PERIODOCONTABILFIM
     
     //int CODIGOHISTORICO, String TEXTOHISTORICO
     )
  {
    m_MASCARA               = MASCARA;
    m_ULTIMACONTA           = new Integer(ULTIMACONTA);
    m_ULTIMOHISTORICO       = new Integer(ULTIMOHISTORICO);
    m_ULTIMACLAVE           = new Integer(ULTIMACLAVE);
    m_PERIODOCONTABILINICIO = PERIODOCONTABILINICIO;
    m_PERIODOCONTABILFIM    = PERIODOCONTABILFIM;

    //m_CODIGOHISTORICO = new Integer(CODIGOHISTORICO);
    //m_TEXTOHISTORICO  = TEXTOHISTORICO;
  }

  public String getMascara()
  {
     return m_MASCARA;
  }

  public Integer getULTIMACONTA()
  {
    return m_ULTIMACONTA; 
  }
  
  public Integer getULTIMACLAVE()
  {
    return m_ULTIMACLAVE;
  }

  public Date PERIODOCONTABILINICIO()
  {
    return m_PERIODOCONTABILINICIO;
  }

  public Date getPERIODOCONTABILFIM()
  {
    return m_PERIODOCONTABILFIM;
  }
}



class ParamVarColumnData
{
  public String m_title;
  public int    m_width;
  public int    m_alignment;

  ParamVarColumnData(String title, int width, int alignment)
  {
    m_title     = title;
    m_width     = width;
    m_alignment = alignment;
  } 
}


