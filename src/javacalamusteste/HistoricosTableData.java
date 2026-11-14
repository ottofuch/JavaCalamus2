package javacalamusteste;

//HistoricosTableData 03-10-2004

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
class PlanContColumnData
  PlanContColumnData(String title, int width, int alignment)

*/

public class HistoricosTableData extends AbstractTableModel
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
    "CODIGOHISTORICO" , //  0
    "TEXTOHISTORICO"    //  1
  };
  //-------------------------------------------------- 

  static final public HistoricoColumnData m_columns[] = 
  {
    new HistoricoColumnData("CODIGOHISTORICO"       ,100,JLabel.RIGHT),
    new HistoricoColumnData("TEXTOHISTORICO"        ,100,JLabel.RIGHT) //,
  };

  protected SimpleDateFormat m_frm;
  protected Date             m_date;

  public HistoricosTableData() //PlanoDeContasTableData()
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
    HistoricosData row = (HistoricosData) m_vector.elementAt(nRow);

    switch(nCol)
    {
      case  0: return row.m_CODIGOHISTORICO; 
      case  1: return row.m_TEXTOHISTORICO ;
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
    HistoricosData row = (HistoricosData) m_vector.elementAt(nRow);

    return row;
  }


  //............................................

  public String getTitle()
  {
    if(m_date == null)
    {
      return "Historicos"; 
    }
    return "O que sera?"; //Stock Quotes at " + m_frm.format(m_date);
  }
  
  //...........................................
  public Object getPosicao(int intPosicao)
  {
    return m_vector.get(intPosicao); 
  } 
  //========================== retrieveDataHistoricosLTD com con =========================================
  public void retrieveDataHistoricosLTD( String strConsultaSQL, Connection con) throws SQLException, ClassNotFoundException
  {
    //=======================================================
    String strMensagemDeErro = "";
    int intResultado      = 0;
 
    conn = con; 

    //Connection conec = null;
    //ConectarFirebird fireBird  = new ConectarFirebird();
    UHistoricos Historicos = new UHistoricos();
    //=======================================================

    m_vector = new Vector();
    PreparedStatement pst = null;
    //++++++++++++++++++ 27/08/2004 +++++++++++++++++++++++++++++++++++++++++++++++++++++++++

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
             System.out.println("1. HistoricoTableData retrieveDataHistoricosLTD conec igual null");
           }
           else
           {
             System.out.println("1. HistoricoTableData retrieveDataHistoricosLTD conec NOT igual null");
           }
           new UHistoricos(conn); 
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
        int      CODIGOHISTORICO  = results.getInt( 1); 
        String   TEXTOHISTORICO   = results.getString( 2); 
        //-----------------------------------------------

        m_vector.addElement(new HistoricosData(
              CODIGOHISTORICO, 
              TEXTOHISTORICO      
         ));
      }
    }
    finally
    {
      if(pst  != null) pst.close();
      //if(conn != null) conn.close();  //20-07-04
    }

  } // fim retrieve
  	//=========================== 06-05-2022 sem con ============================================
	public void retrieveDataHistoricosLTD(String strConsultaSQL) throws SQLException, ClassNotFoundException ////sem Connection con 
	{
		UHistoricos Historicos = new UHistoricos();
		m_vector = new Vector();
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
              System.out.println("1. retrieveDataHistoricosLTD() (:-( Conexao conn igual null");
		}
		else
		{
              System.out.println("2. retrieveDataHistoricosLTD() (:-)= Conrexao conn NOT null");
		}
		//----------------------------------------------------
                PreparedStatement pst = null;
		try
		{
			//PreparedStatement pst = null;
			pst = conn.prepareStatement(strConsultaSQL); 
			ResultSet results = pst.executeQuery();
			while(results.next())
			{
				int      CODIGOHISTORICO  = results.getInt( 1); 
				String   TEXTOHISTORICO   = results.getString( 2); 
				m_vector.addElement(new HistoricosData(
					CODIGOHISTORICO, 
					TEXTOHISTORICO      
				));
			}
		}
		finally
		{
			if(pst  != null) pst.close();
			if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
		}
  } // Fim retrieveDataHistoricosLTD() //sem con
  //======================================================

  //............................................
  //---------------------- achar CodRed ----------------------------
  public int acharCodidgoHistorico(Connection con, String strCodidgoHistorico) throws SQLException, ClassNotFoundException 
  {
    int    intCodHist = 0;
    int    intPosicao = 0;
    String strCodHist = "";
    strCodHist = strCodidgoHistorico.trim();

    UCalamGeral calamGeral = new UCalamGeral();

     //-------------------- Acessando o Firebird ----------------------------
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
              System.out.println("1. Acessando Firebird conn igual null");
            }
            else
            {
              System.out.println("2. Acessando Firebird conn NOT igual null");
            }
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
         //.............................................
       } 
       else
       {
         //System.out.println("conn diferente de null");
       }  //fim if..else
       //......................................................
     }  //Fim Try

     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(3) SQL Exception... Acessando Firebird  ... 8. Erro dos Bravos");
       ex.printStackTrace();
     }
     //========================= fim Firebird ====================
     //System.out.println("1 " + strCodidgoHistorico + " " + strCodHist);

    if(calamGeral.verSeStringSoTemNumeros(strCodidgoHistorico)== true)
    {
    }
    else
    {
       JOptionPane.showMessageDialog(null, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
       return intPosicao;
    }
    intCodHist = Integer.parseInt(strCodHist);
    //System.out.println("2 intCodHist: " + intCodHist);
    if(intCodHist < 0)
    {
      JOptionPane.showMessageDialog(null, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
      return intPosicao;
    }
    //----------------------------------------------
    Enumeration enumer = m_vector.elements();

    int intIteracoes = 0;
    boolean bolAchou = false;
    while(enumer.hasMoreElements())
    {
       enumer.nextElement();
       HistoricosData h = (HistoricosData)m_vector.get(intIteracoes);
       //System.out.println("h.getCodigo() = " + h.getCodigo() + " intCodHist = "  + intCodHist);
       if(h.getCodigo().intValue() == intCodHist) 
       { 
         bolAchou = true;                              
         break;
       }

       intIteracoes += 1;
    }
    //System.out.println("getCodigoReduzido " + CodRed );
    //==================================================
    if(bolAchou == true)
    {
      intPosicao =  intIteracoes;
    }
    else
    {
      intPosicao = -1;
    }
    return intPosicao;

  }


  //............................................  

  public static void main(String args[])
  {

    if(args.length > 0) //== 1)
    {
         System.out.println("Otto Fuchshuber\nJavaCalamus\nHistoricosTableData 03-10-2004");
         return;


      //if(args[0].equals("*") == true)
      //{
      //   System.out.println("HistoricosTableData 03-09-2004");
      //   return;
      //}
    }

    //PlanoDeContasTableData frame = new PlanoDeContasTableData();

    Connection conec = null; // = new Connection();
    HistoricosTableData frame = new HistoricosTableData();


    System.out.println("Edicao de 03-10-2004");

    try 
    {
      frame.retrieveDataHistoricosLTD("select * from historicos", frame.conn);
      int    intPosicao        = 6;
      int    intCodigoReduzido = 0;
      String strTextoHistorico = "";

      //...............................................
      //HistoricosData h = (HistoricosData)frame.m_vector.get(intPosicao); 
      intPosicao = frame.acharCodidgoHistorico(conec,"15"); 
      System.out.println("Posicao: " + intPosicao);
      //----------------------------------------------
      //strTextoHistorico = h.getTexto();

      //System.out.println("Texto do Historico " + strTextoHistorico);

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

class HistoricosData
{
  //private int codigo;
  //private String texto;

  public Integer m_CODIGOHISTORICO;
  public String  m_TEXTOHISTORICO;

  public HistoricosData(int CODIGOHISTORICO, String TEXTOHISTORICO)
  {
    m_CODIGOHISTORICO = new Integer(CODIGOHISTORICO);
    m_TEXTOHISTORICO  = TEXTOHISTORICO;
  }

  public Integer getCodigo()
  {
     return m_CODIGOHISTORICO;
  }

  public String getTexto()
  {
     return m_TEXTOHISTORICO;
  }
}



class HistoricoColumnData
{
  public String m_title;
  public int    m_width;
  public int    m_alignment;

  HistoricoColumnData(String title, int width, int alignment)
  {
    m_title     = title;
    m_width     = width;
    m_alignment = alignment;
  } 
}


/* *************************************************** 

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


/*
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



*/ //************************************************
