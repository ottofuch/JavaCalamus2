package javacalamusteste;

//ParamVariaveisTableData 15-12-2004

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

public class ParamFixosTableData extends AbstractTableModel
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
  NOMEEMPRESA
  ENDERECO
  CEP
  CIDADE
  ESTADO
  CNPJ
  INSCRICAOESTADUAL
  INSCRICAOMUNICIPAL
  JUNTACOMERCIAL

  //MASCARA
  //ULTIMACONTA
  //ULTIMOHISTORICO
  //ULTIMACLAVE
  //PERIODOCONTABILINICIO
  //PERIODOCONTABILFIM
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
    "NOMEEMPRESA",              // 0
    "ENDERECO",                 // 1
    "CEP",                      // 2
    "CIDADE",                   // 3
    "ESTADO",                   // 4
    "CNPJ",                     // 5
    "INSCRICAOESTADUAL",        // 6
    "INSCRICAOMUNICIPAL",       // 7
    "JUNTACOMERCIAL"            // 8
  };
  //-------------------------------------------------- 
  static final public ParamFixosColumnData m_columns[] = 
  {
    new ParamFixosColumnData("NOMEEMPRESA"       ,100,JLabel.RIGHT),
    new ParamFixosColumnData("ENDERECO"          ,100,JLabel.RIGHT),
    new ParamFixosColumnData("CEP"               ,100,JLabel.RIGHT),
    new ParamFixosColumnData("CIDADE"            ,100,JLabel.RIGHT),
    new ParamFixosColumnData("ESTADO"            ,100,JLabel.RIGHT),
    new ParamFixosColumnData("CNPJ"              ,100,JLabel.RIGHT),
    new ParamFixosColumnData("INSCRICAOESTADUAL" ,100,JLabel.RIGHT),
    new ParamFixosColumnData("INSCRICAOMUNICIPAL",100,JLabel.RIGHT),
    new ParamFixosColumnData("JUNTACOMERCIAL"    ,100,JLabel.RIGHT)
  };

  protected SimpleDateFormat m_frm;
  protected Date             m_date;

  public ParamFixosTableData() 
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
    ParamFixosData row = (ParamFixosData) m_vector.elementAt(nRow);

    switch(nCol)
    {
      case  0: return row.m_NOMEEMPRESA       ;
      case  1: return row.m_ENDERECO          ;
      case  2: return row.m_CEP               ;
      case  3: return row.m_CIDADE            ;
      case  4: return row.m_ESTADO            ;
      case  5: return row.m_CNPJ              ;
      case  6: return row.m_INSCRICAOESTADUAL ;
      case  7: return row.m_INSCRICAOMUNICIPAL;
      case  8: return row.m_JUNTACOMERCIAL    ;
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
    ParamFixosData row = (ParamFixosData) m_vector.elementAt(nRow);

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

  public void retrieveDataParamFixosLTD( String strConsultaSQL, Connection con) throws SQLException, ClassNotFoundException
  {
    //=======================================================
    String strMensagemDeErro = "";
    int intResultado      = 0;
    conn = con;
    //Connection conec = null;
    //ConectarFirebird fireBird  = new ConectarFirebird();
    UParamFix paramfix = new UParamFix();
    //=======================================================

System.out.println("Ponto 1");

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
             System.out.println("1. ParamFixosTableData retrieveDataParamFixosLTD conec igual null");
           }
           else
           {
             System.out.println("1. ParamFixosTableData retrieveDataParamFixosLTD conec NOT igual null");
           }
           //new UHistoricos(conn); 
        }
        catch(Exception ex) 
        {
          ex.printStackTrace();
        }
     }

     else
     {
       System.out.println("ParamFixosTableData retrieveDataParamFixosLTD conn diferente de null");
     }   
     //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
      //.................................................................
System.out.println(strConsultaSQL);
      pst = conn.prepareStatement(strConsultaSQL); //QUERY);

      ResultSet results = pst.executeQuery();
      while(results.next())
      {

        String NOMEEMPRESA        = results.getString(1);
        String ENDERECO           = results.getString(2);
        String CEP                = results.getString(3);
        String CIDADE             = results.getString(4);
        String ESTADO             = results.getString(5);
        String CNPJ               = results.getString(6);
        String INSCRICAOESTADUAL  = results.getString(7);
        String INSCRICAOMUNICIPAL = results.getString(8);
        String JUNTACOMERCIAL     = results.getString(9);
        //-----------------------------------------------

        m_vector.addElement(new ParamFixosData(
              NOMEEMPRESA       ,
              ENDERECO          ,
              CEP               ,
              CIDADE            ,
              ESTADO            ,
              CNPJ              ,
              INSCRICAOESTADUAL ,
              INSCRICAOMUNICIPAL, 
              JUNTACOMERCIAL
         ));
      }
    }
    finally
    {
      if(pst  != null) pst.close();
    }

  } // fim retrieve
  //............................................

  public static void main(String args[])
  {

    if(args.length > 0) //== 1)
    {
         System.out.println("Otto Fuchshuber\nJavaCalamus\nParamFixosTableData 15-12-2004");
         return;
    }

    ParamFixosTableData frame = new ParamFixosTableData();

    System.out.println("Edicao de 15-12-2004");

    try 
    {
      frame.retrieveDataParamFixosLTD("select * from parametrosfixos", frame.conn);

      int    intPosicao        = 0;
      String strTextoParamFixos    = "";
      String strTeste = "";
      //...............................................
      ParamFixosData pv = (ParamFixosData)frame.m_vector.get(intPosicao); 
      //----------------------------------------------
      strTextoParamFixos = 
        "1 NomeDaEmpresa      : " + pv.getNOMEEMPRESA()        + "\n" +
        "2 Endereco           : " + pv.getENDERECO()           + "\n" +
        "3 CEP                : " + pv.getCEP()                + "\n" +
        "4 Cidade             : " + pv.getCIDADE()             + "\n" +
        "5 Estado             : " + pv.getESTADO()             + "\n" +
        "6 CNPJ               : " + pv.getCNPJ()               + "\n" +
        "7 Inscricao Estadual : " + pv.getINSCRICAOESTADUAL()  + "\n" +
        "8 Inscricao Municipal: " + pv.getINSCRICAOMUNICIPAL() + "\n" +
        "9 Junta Comercial    : " + pv.getJUNTACOMERCIAL()     + "\n"; 


      System.out.println(strTextoParamFixos);
     // System.out.println("\n**** " + pv.getINSCRICAOMUNICIPAL()     + "\n" );


    }
    catch(Exception ex) 
    {
      ex.printStackTrace();
    }

  }

}

class ParamFixosData
{
  public String  m_NOMEEMPRESA       ;
  public String  m_ENDERECO          ;
  public String  m_CEP               ;
  public String  m_CIDADE            ;
  public String  m_ESTADO            ;
  public String  m_CNPJ              ;
  public String  m_INSCRICAOESTADUAL ;
  public String  m_INSCRICAOMUNICIPAL;
  public String  m_JUNTACOMERCIAL    ; 

  public ParamFixosData(
       String NOMEEMPRESA       ,
       String ENDERECO          ,
       String CEP               ,
       String CIDADE            ,
       String ESTADO            ,
       String CNPJ              ,
       String INSCRICAOESTADUAL ,
       String INSCRICAOMUNICIPAL,
       String JUNTACOMERCIAL
     )
  {
     m_NOMEEMPRESA        = NOMEEMPRESA       ;
     m_ENDERECO           = ENDERECO          ;
     m_CEP                = CEP               ; 
     m_CIDADE             = CIDADE            ;
     m_ESTADO             = ESTADO            ;
     m_CNPJ               = CNPJ              ; 
     m_INSCRICAOESTADUAL  = INSCRICAOESTADUAL ;
     m_INSCRICAOMUNICIPAL = INSCRICAOMUNICIPAL;
     m_JUNTACOMERCIAL     = JUNTACOMERCIAL    ;
  }

  public String getNOMEEMPRESA()
  {
     return m_NOMEEMPRESA;
  }

  public String getENDERECO()
  {
    return m_ENDERECO; 
  }
  
  public String getCEP()
  {
    return m_CEP;
  }

/*
  NOMEEMPRESA
  ENDERECO
  CEP
  CIDADE
  ESTADO
  CNPJ
  INSCRICAOESTADUAL
  INSCRICAOMUNICIPAL
  JUNTACOMERCIAL
*/

  public String getCIDADE()
  {
    return m_CIDADE;
  }
  public String getESTADO()
  {
    return m_ESTADO;
  }
  public String getCNPJ()
  {
    return m_CNPJ;
  }
  public String getINSCRICAOESTADUAL()
  {
    return m_INSCRICAOESTADUAL;
  }
  public String getINSCRICAOMUNICIPAL()
  {
    return m_INSCRICAOMUNICIPAL;
  }
  //public String getJUNTACOMERCIAL()
  //{
  //  return m_JUNTACOMERCIAL;
  //}

  public String getJUNTACOMERCIAL()
  {
    //System.out.println(m_JUNTACOMERCIAL);
    return m_JUNTACOMERCIAL;  
  }

}



class ParamFixosColumnData
{
  public String m_title;
  public int    m_width;
  public int    m_alignment;

  ParamFixosColumnData(String title, int width, int alignment)
  {
    m_title     = title;
    m_width     = width;
    m_alignment = alignment;
  } 
}


