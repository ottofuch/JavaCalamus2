package javacalamusteste;

//ConectarFirebird  11-06-2004

import java.sql.*;
import java.io.*;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0

  public class ConectarFirebird
    public             ConectarFirebird()
    private       void abrirBD()
                  void leArquivoIni() throws IOException
    public static void main(String[] args) 
 */

import java.sql.*;


public class ConectarFirebird 
{

  String nomeArq = "JavaCalamus.ini";
  String caminhoBD = "";
  String nomeServidor = "";

  String strNomeEmpresa;
  String strPeriodoContabilInicio;
  String strPeriodoContabilFim;
  String strMascara;

  //Connection conn = null;

  public ConectarFirebird() //Connection 
  {

    Connection conn = null;
    try {
      Class.forName("org.sqlite.JDBC");  //
      //conn = DriverManager.getConnection("jdbc:C:\\Calamus\\JavaCalamus2006\\JavaCalamusTeste\\JavaCalamusTeste\\bd\\calamus.s3db");
      //conn = DriverManager.getConnection("jdbc:sqlite:/Calamus/JavaCalamus2006/JavaCalamusTeste/bd/calamus.s3db");
      conn = DriverManager.getConnection("jdbc:sqlite:./bd/calamus.s3db");
    } catch ( Exception e ) {
      System.err.println( e.getClass().getName() + ": " + e.getMessage() );
      System.exit(0);
    }
    System.out.println("Opened database successfully"); 
      
    //================================================
    /*
    try
    {
      this.leArquivoIni();
    }
    catch(IOException ioe)
    {
    }
    //.......................................
    // Acessar Banco de Dados
    try 
    {
      abrirBD();   //aqui
      //abrirTabelaPlanoDeContas();
    }
    catch(Exception ex) 
    {
      ex.printStackTrace();
    }
    */
    //===============================================================


  }

//    Connection conectado;
//    return conectado;

  // ==================== Acessar BD Firebird =================
  //private Connection abrirBD()//void abrirBD()
  public Connection abrirBD()//void abrirBD()
  {
    Connection conn = null;
    System.out.println("testando acesso a banco de dado Firebird\n\n");

    try
    {
      Class.forName("org.sqlite.JDBC");
        //Connection conn = DriverManager.getConnection("jdbc:C:\\Calamus\\JavaCalamus2006\\JavaCalamusTeste\\JavaCalamusTeste\\bd\\calamus.s3db");
        //Connection conn = DriverManager.getConnection("jdbc:sqlite:/Calamus/JavaCalamusTeste/bd/calamus.s3db");
        ///Calamus/JavaCalamusTeste/bd/
        //conn = DriverManager.getConnection("jdbc:sqlite:/Calamus/JavaCalamusTeste/bd/calamus.s3db");
        conn = DriverManager.getConnection("jdbc:sqlite:/Calamus/JavaCalamus2006/JavaCalamusTeste/bd/calamus.s3db");
                                                        
        //Class.forName("org.firebirdsql.jdbc.FBDriver");
        //conn = DriverManager.getConnection("jdbc:firebirdsql:"+ nomeServidor + "/3050:" + caminhoBD  , "SYSDBA", "masterkey"); 

      System.out.println("ConectarFirebird.abrirBD Sucesso na conexao!\n");
      //conn = conn;
    }
    catch(ClassNotFoundException e)
    {
      System.out.println("excecao ClassNotFound...");
      e.printStackTrace();
    }

    catch(SQLException e)
    {
      System.out.println("SQL Exception... Erro dos Bravos");
      e.printStackTrace();
    }

//    finally
//    {
//      try
//      {
//        conn.close();
//        return conectado;
//      }
//      catch(SQLException onConClose)
//      {
//        System.out.println("erro ao fechar");
//        onConClose.printStackTrace();
//      }
//   }
   return conn;
 }

  //===========================================================
  void leArquivoIni() throws IOException
  {
//    BufferedReader br = new BufferedReader(new FileReader(nomeArq));
//    caminhoBD        = br.readLine();     
//    nomeServidor = br.readLine();
//    System.out.println(caminhoBD);
//    System.out.println(nomeServidor);
//    br.close();   
  }
  //===========================================================


  //Main method
  public static void main(String[] args) 
  {
    new ConectarFirebird();
  }

     //================================================== oottoo
/*  
   private void abrirTabelaPlanoDeContas() // Connection conn)
   {

      System.out.println("Entrando em abrirTabelaPlanoDeContas()");
      String teste = "SELECT * FROM PlanoDeContas;";

      try
      {

        Statement stm = conn.createStatement();

        ResultSet rs = stm.executeQuery(teste);

        while (rs.next())
        {
            
          String linha = rs.getString("CODIGOREDUZIDO")        + "  " +
                         rs.getString("TIPODECONTA")           + "  " +
                         rs.getString("CODIGODECLASSIFICACAO") + "  " +
                         rs.getString("NOMEDACONTA")           + "  " +
                         rs.getString("SALDOINICIACAO")        + "  " +
                         rs.getString("GRAU")                  + "  " + 
                         rs.getString("DATAINIC")              + "  " +
                         rs.getString("DATAFIN")               + "  " +               
                         rs.getString("SALDINICDEB")           + "  " +
                         rs.getString("SALDINICCRED")          + "  " + 
                         rs.getString("MOVDEB")                + "  " + 
                         rs.getString("MOVCRED")               + "  " +
                         rs.getString("SALDFINDEB")            + "  " +
                         rs.getString("SALDFINCRED");

          System.out.println(linha);
        }
                
        System.out.println("select realizado\n");
      }
          
      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      }



      finally
      {
        try
        {
          conn.close();
        }

        catch(SQLException onConClose)
        {
          System.out.println("erro ao fechar");
          onConClose.printStackTrace();
        }
      }

   }
   
*/
   //==================================================



}



