/*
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
/*
/*
public class PlanoDeContasTableData extends AbstractTableModel
{

  String strConsultaSQL; // = "SELECT * from lancamentos"; 


  static final public ColumnData m_columns[] = 
  {

    new ColumnData("CODIGOREDUZIDO"       ,100,JLabel.RIGHT),
    new ColumnData("TIPODECONTA"          ,100,JLabel.RIGHT),
    new ColumnData("CODIGODECLASSIFICACAO",100,JLabel.RIGHT),
    new ColumnData("NOMEDACONTA"          ,100,JLabel.RIGHT),
    new ColumnData("SALDOINICIACAO"       ,100,JLabel.RIGHT),
    new ColumnData("GRAU"                 ,100,JLabel.RIGHT),
    new ColumnData("DATAINIC"             ,100,JLabel.RIGHT),
    new ColumnData("DATAFIN"              ,100,JLabel.RIGHT),
    new ColumnData("SALDINICDEB"          ,100,JLabel.RIGHT),
    new ColumnData("SALDINICCRED"         ,100,JLabel.RIGHT),
    new ColumnData("MOVDEB"               ,100,JLabel.RIGHT),
    new ColumnData("MOVCRED"              ,100,JLabel.RIGHT),
    new ColumnData("SALDFINDEB"           ,100,JLabel.RIGHT),
    new ColumnData("SALDFINCRED"          ,100,JLabel.RIGHT),


  };

  protected SimpleDateFormat m_frm;
  protected Vector           m_vector;
  protected Date             m_date;

  String nomeArq      = "JavaCalamus.ini";
  String nomeServidor = "";
  String caminhoBD    = "";

  public PlanoDeContasTableData()
  {
    m_frm    = new SimpleDateFormat("MM/dd/yyyy");
    m_vector = new Vector();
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

  public String getTitle()
  {
    if(m_date == null)
    {
      return "Plano de Contas"; //Lan�amentos";
    }
    return "Stock Quotes at " + m_frm.format(m_date);
  }
  
  //............................................



  //static final String QUERY = "SELECT * from lancamentos";

  public void retrieveDataPCLTD( String strConsultaSQL) throws SQLException, ClassNotFoundException
  {
    
    //.......................................
   //LerArquivoIni arqTxt = new LerArquivoIni();
    try
    {
      this.leArquivoIni();
    }
    catch(IOException ioe)
    {
      

    }
    //.......................................


    m_vector = new Vector();
    Connection conn = null;
    PreparedStatement pst = null;
    try
    {
      Class.forName("org.firebirdsql.jdbc.FBDriver");

      conn = DriverManager.getConnection("jdbc:firebirdsql:" + nomeServidor + "/3050:" + caminhoBD  , "SYSDBA", "masterkey");

      pst = conn.prepareStatement(strConsultaSQL); //QUERY);

      ResultSet results = pst.executeQuery();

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
/*
//-------------------------------------------
      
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
      if(conn != null) conn.close();
    }

  }
  //............................................

  //===========================================================
  void leArquivoIni() throws IOException
  {
     BufferedReader br = new BufferedReader(new FileReader(nomeArq));
     caminhoBD         = br.readLine();     
     nomeServidor      = br.readLine();
     System.out.println(caminhoBD);
     System.out.println(nomeServidor);
     br.close();   
  }
  //===========================================================
/*
  public static void main(String argv[])
  {
    //try 
    //{
    //  UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
    //}
    //catch(Exception e) 
    //{
    //}

    PlanoDeContasTableData frame = new PlanoDeContasTableData();
    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //frame.setVisible(true);
  }
 */
//}
/*
class PlanContData
{

  //public String m_symbol;
  //public String m_name;
  //public Double m_last;
  //public Double m_open;
  //public Double m_change;
  //public Double m_changePr;
  //public Long   m_volume;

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


  //public PlanContData(String symbol, String name, double last, double open, double change, double changePr, long volume)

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

    //m_symbol   = symbol;
    //m_name     = name;
    //m_last     = new Double(last);
    //m_open     = new Double(open);
    //m_change   = new Double(change);
    //m_changePr = new Double(changePr);
    //m_volume   = new Long(volume);
     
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


}
*/