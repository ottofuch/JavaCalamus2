package javacalamusteste;

//ULancamentos 22-03-2005

import java.text.*;
import java.util.*;
import java.util.Date;

import java.io.*;
import java.sql.*;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;


/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) </p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 public class Ulancamentos

  private void   abrirTabelaLancamentos(Connection conn, String strConsultaSQL) 
  public  int    alterarUmRegistroEmLancamentos(Connection con,
       String strClave                   , //long
       String strDataLamcam              , //String
       String strDebitoReduzido          , //long
       String strDebitoLongo             , //String
       String strCreditoReduzido         , //long
       String strCreditoLongo            , //String
       String strValorDebito             , //double
       String strValorCredito            , //double
       String strCodigoHistorico         , //int
       String strComplemento             , //String
       String strNaoPrimeira             , //long
       String strNomeContaDebito         , //String
       String strNomeContaCredito        , //String
       String strTextoCodHistorico       , //String
       String strValorPartida            ,
       String strInicioDoPeriodoContabil ,
       String strFimDoPeriodoContabil  
        )      
   public  int    alterarUmCampoDeUmRegistro(Connection con, //falta testar
              String   strClave, 
              String   strCampo, 
              String   strNovoConteudo,
              boolean  bolComAspasSimples)
   public  int  alterarUmCampoDeTodosRegistros(Connection con, 
              String   strCampoWhere, 
              String   strConteudoCampoWhere, 
              String   strCampoQueSeraAlterado, 
              String   strNovoConteudo,
              boolean  bolComAspasSimplesConteudoWhere,
              boolean  bolComAspasSimplesNovoConteudo)

  public  void   ativarConexaoFirebirdLancamentos() //Connection con)

  public  String batimentoValorPartidaContraDebOuCred(Connection conn)

  public  long   contarLinhasTabelaLancamentos(Connection conn) 
  public  long   contarLinhasTabelaLancamainentos(Connection conn, String strConsultaSQL) 
  public  int    excluirUmRegistroDaTabelaLancamentos(Connection con, String strClave)
  public  int    excluirVariosRegistrosDaTabelaLancamentosSQL(Connection con, String strSQLConsulta)   

  public  int    excluirUmLancamentoMultiploDeLancamentos(Connection con, String strNPF)
  public  int    excluirUmLancamentoMultiploDeLancamentos(Connection con, lngCodigoInicial, lngCodigoFinal)

//copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(conn, lngCodigoInicial, lngCodigoFinal );
  public  int    exportarLancamentosDeUmPeriodo(Connection con, String strDataInicial,String strDataFinal)
  public  int    exportarTodaTabelaDeLancamentos(Connection con);
  public  int    exportarLancamentoMultiplo(Connection con, String strCodigoNPF)
  public  int    importarLancamentos(Connection con)
  public  int    incluirRegistroLancamentos(Connection con,
       String strClave            , //long
       String strDataLamcam       , //String
       String strDebitoReduzido   , //long
       String strDebitoLongo      , //String
       String strCreditoReduzido  , //long
       String strCreditoLongo     , //String
       String strValorDebito      , //double
       String strValorCredito     , //double
       String strCodigoHistorico  , //int
       String strComplemento      , //String
       String strNaoPrimeira      , //long
       String strNomeContaDebito  , //String
       String strNomeContaCredito , //String
       String strTextoCodHistorico, //String
       String strValorPartida     , //String
       String strInicioDoPeriodoContabil ,
       String strFimDoPeriodoContabil)  

  public long    obterClaveMaximaDaTabelaLancamentos(Connection con)
  public long    obterClaveMinimaDaTabelaLancamentos(Connection con)  
  public double  somarColunaTabelaLancamentos(Connection conn, String strConsultaSQL) 
  public String  VerificarCorrespondenciaCodReduzidoCodContabil()
  public boolean verificarSeClaveExiste(Connection con, String strClave)
  public boolean verificarSeTemLancamentoComDadaConta(Connection con, String strCodigoContabil)

  //function  ExportarParaImportarEmPlanilha(strNomeDoArquivo: AnsiString; strConsultaSQL: AnsiString): Integer;





*/

public class ULancamentos
{
   static String etiqueta = "ULancamentos.java 22-03-2005";

   Connection conn = null;
   String strConsultaSQL = "";

/*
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
*/


   //.........................................

  private long    lngCLAVE              ; //Integer
  private String  strDATALANCAM         ; //Date
  private int     intDEBITOREDUZIDO     ; //Integer
  private String  strDEBITOLONGO        ; //Char(20)
  private int     intCREDITOREDUZIDO    ; //Integer
  private String  strCREDITOLONGO       ; //Char(20)
  private double  dblVALORDEBITO        ; //Numeric(12,2) 
  private double  dblVALORCREDITO       ; //Numeric(12,2)
  private int     intCODIGOHISTORICO    ; //Integer
  private String  strCOMPLEMENTO        ; //Char(70)
  private int     intNAOPRIMEIRAFORMULA ; //Integer
  private String  strNOMECONTADEBITO    ; //Char(40)
  private String  strNOMECONTACREDITO   ; //Char(40)
  private String  strTEXTOCODIGOHISTORIO; //Char(40)
  private String  strVALORPARTIDA       ; //Char(40)

   //.........................................
   public ULancamentos(Connection con )
   {
      conn = con;
      String strConsultaSQL;
      strConsultaSQL = "SELECT * FROM Lancamentos;";

      if(conn == null)
      {
        System.out.println("2a. ULancamentos conn igual null");
      }
      else
      {
        System.out.println("2b. ULancamentos conn NOT igual null");
      }
   }

/**/
   public ULancamentos(Connection con, int first )
   {
      conn = con;
      Integer intFirst = new Integer(first); 
      String strFirst = "";
      strFirst = intFirst.toString();

      String strConsultaSQL;
      //strConsultaSQL = "SELECT first(" + strFirst + ") * FROM Lancamentos;";
      strConsultaSQL = "SELECT 8 FROM Lancamentos limit "+ strFirst + ")" ;
      
      if(conn == null)
      {
        System.out.println("2a. ULancamentos conn igual null");
      }
      else
      {
        System.out.println("2b. ULancamentos conn NOT igual null");
      }

      abrirTabelaLancamentos(conn,strConsultaSQL);
   }
/**/

   public ULancamentos()
   {
     lngCLAVE              = 0; 
     strDATALANCAM         = ""; 
     intDEBITOREDUZIDO     = 0; 
     strDEBITOLONGO        = ""; 
     intCREDITOREDUZIDO    = 0; 
     strCREDITOLONGO       = ""; 
     dblVALORDEBITO        = 0; 
     dblVALORCREDITO       = 0; 
     intCODIGOHISTORICO    = 0; 
     strCOMPLEMENTO        = ""; 
     intNAOPRIMEIRAFORMULA = 0; 
     strNOMECONTADEBITO    = ""; 
     strNOMECONTACREDITO   = ""; 
     strTEXTOCODIGOHISTORIO= ""; 
     strVALORPARTIDA       = ""; 
   }

   public ULancamentos(
      long    clngCLAVE              ,
      String  cstrDATALANCAM         ,
      int     cintDEBITOREDUZIDO     ,
      String  cstrDEBITOLONGO        ,
      int     cintCREDITOREDUZIDO    ,
      String  cstrCREDITOLONGO       ,
      double  cdblVALORDEBITO        ,
      double  cdblVALORCREDITO       ,
      int     cintCODIGOHISTORICO    ,
      String  cstrCOMPLEMENTO        ,
      int     cintNAOPRIMEIRAFORMULA ,
      String  cstrNOMECONTADEBITO    ,
      String  cstrNOMECONTACREDITO   ,
      String  cstrTEXTOCODIGOHISTORIO,
      String  cstrVALORPARTIDA       )
   {
     lngCLAVE               = clngCLAVE              ;
     strDATALANCAM          = cstrDATALANCAM         ;
     intDEBITOREDUZIDO      = cintDEBITOREDUZIDO     ;
     strDEBITOLONGO         = cstrDEBITOLONGO        ;
     intCREDITOREDUZIDO     = cintCREDITOREDUZIDO    ;
     strCREDITOLONGO        = cstrCREDITOLONGO       ;
     dblVALORDEBITO         = cdblVALORDEBITO        ;
     dblVALORCREDITO        = cdblVALORCREDITO       ;
     intCODIGOHISTORICO     = cintCODIGOHISTORICO    ;
     strCOMPLEMENTO         = cstrCOMPLEMENTO        ;
     intNAOPRIMEIRAFORMULA  = cintNAOPRIMEIRAFORMULA ;
     strNOMECONTADEBITO     = cstrNOMECONTADEBITO    ;
     strNOMECONTACREDITO    = cstrNOMECONTACREDITO   ;
     strTEXTOCODIGOHISTORIO = cstrTEXTOCODIGOHISTORIO;
     strVALORPARTIDA        = cstrVALORPARTIDA       ; 
   }

   //==================================================
   private void abrirTabelaLancamentos(Connection con, String strConsultaSQL) 
   {

      System.out.println("ULancamentos - Entrando em abrirTabelaLancamentos()");
      System.out.println("strConsultaSQL: " + strConsultaSQL);
      
      Connection conn = null; //SelectApp.connect();
      Statement stmt  = null; //conn.createStatement();
      ResultSet rs    = null;

      try
      {
    	 conn = con; //SelectApp.connect();
         stmt  = conn.createStatement();
         rs    = stmt.executeQuery(strConsultaSQL);	
          
          
        //Statement stm = conn.createStatement();
        //ResultSet rs = stm.executeQuery(strConsultaSQL); 
        while (rs.next())
        {
          lngCLAVE               = rs.getLong("CLAVE"); 
          strDATALANCAM          = rs.getString("DATALANCAM"); 
          intDEBITOREDUZIDO      = rs.getInt("DEBITOREDUZIDO"); 
          strDEBITOLONGO         = rs.getString("DEBITOLONGO"); 
          intCREDITOREDUZIDO     = rs.getInt("CREDITOREDUZIDO"); 
          strCREDITOLONGO        = rs.getString("CREDITOLONGO"); 
          dblVALORDEBITO         = rs.getDouble("VALORDEBITO"); 
          dblVALORCREDITO        = rs.getDouble("VALORCREDITO"); 
          intCODIGOHISTORICO     = rs.getInt("CODIGOHISTORICO"); 
          strCOMPLEMENTO         = rs.getString("COMPLEMENTO"); 
          intNAOPRIMEIRAFORMULA  = rs.getInt("NAOPRIMEIRAFORMULA"); 
          strNOMECONTADEBITO     = rs.getString("NOMECONTADEBITO"); 
          strNOMECONTACREDITO    = rs.getString("NOMECONTACREDITO"); 
          strTEXTOCODIGOHISTORIO = rs.getString("TEXTOCODIGOHISTORIO"); 
          strVALORPARTIDA        = rs.getString("VALORPARTIDA"); 

          String linha = "Linha: " +
                         rs.getString("CLAVE")               + "  " +
                         rs.getString("DATALANCAM")          + "  " +
                         rs.getString("DEBITOREDUZIDO")      + "  " +
                         rs.getString("DEBITOLONGO")         + "  " +
                         rs.getString("CREDITOREDUZIDO")     + "  " +
                         rs.getString("CREDITOLONGO")        + "  " +
                         rs.getString("VALORDEBITO")         + "  " +
                         rs.getString("VALORCREDITO")        + "  " +
                         rs.getString("CODIGOHISTORICO")     + "  " +
                         rs.getString("COMPLEMENTO")         + "  " +
                         rs.getString("NAOPRIMEIRAFORMULA")  + "  " +
                         rs.getString("NOMECONTADEBITO")     + "  " +
                         rs.getString("NOMECONTACREDITO")    + "  " +
                         rs.getString("TEXTOCODIGOHISTORIO") + "  " +
                         rs.getString("VALORPARTIDA");

          System.out.println(linha);
        }

        System.out.println("select realizado\n");
      }
      catch(SQLException e)
      {
        System.out.println("1. SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      }    finally {
        if(rs != null){
             try{
                  rs.close();
             } catch(Exception e){
                 e.printStackTrace();
             }
        }
        
    }
   }

   //contarLinhasTabelaLancamentos contarLinhasTabelaLancamentos com con=================
   public long contarLinhasTabelaLancamentos(Connection con) 
   {
      String strConsultaSQL = "";
      strConsultaSQL = "Select count(clave) from lancamentos";
      
      //Connection conn = null; //SelectApp.connect();
      Statement stmt  = null; //conn.createStatement();
      ResultSet rs    = null;
      
      con = null;

   
      //conn =con;
      

//      if(conn == null)
//      { 
//          System.out.println("###### conn = null #####");
//      }else 
//      {
//          System.out.println(">>>> conn diferente de null <<<");
//      }
      //---------------------- Acessando o Firebird -----------------------
      
//      if(conn == null)
//      try 
//      {
//        conn = SelectApp.connect();
//        //ativarConexaoFirebirdLancamentos();
//      }  //Fim Try
//      catch(Exception ex)  //SQLException ex) //
//      {
//        System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
//        ex.printStackTrace();
//      }

      //--------------------------------------------------------
      //if(conn == null) {System.out.println("###### 2 conn = null #####");} else{System.out.println(">>>> 2 conn NOT null <<<<");}
/**/
      long lngContagem = 0;
      
//System.out.println("U1 " + strConsultaSQL);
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

      try
      {
    	 //conn = con;//SelectApp.connect();
         stmt  = conn.createStatement();
         rs    = stmt.executeQuery(strConsultaSQL);	
        //System.out.println("Salada" );          
        //Statement stm = conn.createStatement();//  .createStatement();
        //ResultSet rs = stm.executeQuery(strConsultaSQL); //  .executeQuery(strConsultaSQL); 
        rs.next(); 
        lngContagem = rs.getLong(1);
        System.out.println("select realizado - Contagem: " + lngContagem  + "\n");
        return lngContagem;

      }
      catch(SQLException e)
      {
        System.out.println("2. SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      } finally {
        if(rs != null){
             try{
                  rs.close();
             } catch(Exception e){
                 e.printStackTrace();
             }
        }
    }
      return lngContagem;
   } //Fim contarLinhasTabelaLancamentos com con
   //======================================================
   //contarLinhasTabelaLancamentos contarLinhasTabelaLancamentos sem con=================
   public long contarLinhasTabelaLancamentos() 
   {
      String strConsultaSQL = "";
      strConsultaSQL = "Select count(clave) from lancamentos";
      
      Statement stmt  = null; //conn.createStatement();
      ResultSet rs    = null;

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
      
      long lngContagem = 0;
      try
      {
         stmt  = conn.createStatement();
         rs    = stmt.executeQuery(strConsultaSQL);	
        //Statement stm = conn.createStatement();//  .createStatement();
        //ResultSet rs = stm.executeQuery(strConsultaSQL); //  .executeQuery(strConsultaSQL); 
        rs.next(); 
        lngContagem = rs.getLong(1);
        System.out.println("select realizado - Contagem: " + lngContagem  + "\n");
        return lngContagem;

      }
      catch(SQLException e)
      {
        System.out.println("2. SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      } finally {
        if(rs != null){
             try{
                  rs.close();
             } catch(Exception e){
                 e.printStackTrace();
             }
        }
    }
      return lngContagem;
   } //Fim contarLinhasTabelaLancamentos sem con
   //======================================================
  //============================ contarLinhasTabelaLancamentos com con ===================
   public long contarLinhasTabelaLancamentos(Connection con, String strConsultaSQL) 
   {

      //if(conn == null){ System.out.println("###### conn = null #####");}
      //---------------------- Acessando o Firebird -----------------------
      //if(conn == null)
      //try 
      //{
      //  ativarConexaoFirebirdLancamentos();
      //}  //Fim Try
      //catch(Exception ex)  //SQLException ex) //
      //{
      //  System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
      //  ex.printStackTrace();
      //}
      //--------------------------------------------------------

      //System.out.println("ULancamentos - Entrando em somarColunaTabelaLancamentos()");
      //System.out.println("strConsultaSQL: " + strConsultaSQL);
      long lngContagem = 0;

       Connection conn = null;  
        Statement stm = null;
        ResultSet rs = null; 
       
      
      try
      {
        conn = con;//SelectApp.connect();  
        stm = conn.createStatement();
        rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        lngContagem = rs.getLong(1);
        //System.out.println("<*> select realizado - Contagem: " + lngContagem  + "\n");
        return lngContagem;

      }
      catch(SQLException e)
      {
        System.out.println("4. SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      } finally {
        if(rs != null){
             try{
                  rs.close();
             } catch(Exception e){
                 e.printStackTrace();
             }
        }
        
    }
      return lngContagem;
   } //Fim contarLinhasTabelaLancamentos com con
   //===============================================================
   //============================ contarLinhasTabelaLancamentos sem con ===================
   public long contarLinhasTabelaLancamentos(String strConsultaSQL) 
   {
      long lngContagem = 0;
       Connection conn = null;  
        Statement stm = null;
        ResultSet rs = null; 
        
        //-------------- oficial ------------------------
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
      try
      {
        stm = conn.createStatement();
        rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        lngContagem = rs.getLong(1);
        //System.out.println("<*> select realizado - Contagem: " + lngContagem  + "\n");
        return lngContagem;

      }
      catch(SQLException e)
      {
        System.out.println("4. SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      } finally {
        if(rs != null){
             try{
                  rs.close();
             } catch(Exception e){
                 e.printStackTrace();
             }
        }
        
    }
      return lngContagem;
   } //Fim contarLinhasTabelaLancamentos sem con
   //===============================================================

   //========================= somarColunaTabelaLancamentos( com con ======================
   public double somarColunaTabelaLancamentos(Connection con, String strConsultaSQL) 
   {

      //if(conn == null){ System.out.println("###### conn = null #####");}
       System.out.println(strConsultaSQL);
      //....................................................
      con = null;
//-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
	//------------------------------------
	if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
	else{System.out.println("2. (:-)= Conrexao conn NOT null <X><X><X><X><X><X>");}
	//----------------------------------------------------
      //....................................................

      //System.out.println("ULancamentos - Entrando em somarColunaTabelaLancamentos()");
      //System.out.println("strConsultaSQL: " + strConsultaSQL);
      double dblSoma = 0;      

      Connection conn = null;  
      Statement stm = null;
      ResultSet rs = null; 
      
      try
      {
        conn = konn; //con;//SelectApp.connect();  
        if(conn == null){System.out.println("conn = NULL - NÃO ESTÁ CONECTADO");}
        stm = conn.createStatement();
        rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        dblSoma       = rs.getDouble(1);
        //System.out.println("select realizado - Contagem: " + dblSoma  + "\n");
        return dblSoma;
      }
      catch(SQLException e)
      {
        System.out.println("5. SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      }finally {
        if(rs != null){
             try{
                  rs.close();
             } catch(Exception e){
                 e.printStackTrace();
             }
        }
        
    }
      return dblSoma;

   } //Fim somarColunaTabelaLancamentos( com con
   //=====================================================================
   //========================= somarColunaTabelaLancamentos( sem con ======================
   public double somarColunaTabelaLancamentos(String strConsultaSQL) 
   {
      double dblSoma = 0;      
      Statement stm = null;
      ResultSet rs = null; 
      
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
      
      try
      {
        stm = conn.createStatement();
        rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        dblSoma       = rs.getDouble(1);
        //System.out.println("select realizado - Contagem: " + dblSoma  + "\n");
        return dblSoma;
      }
      catch(SQLException e)
      {
        System.out.println("5. SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      }finally {
        if(rs != null){
             try{
                  rs.close();
             } catch(Exception e){
                 e.printStackTrace();
             }
        }
        
    }
      return dblSoma;

   } //Fim somarColunaTabelaLancamentos( sem con
   //=====================================================================
  //================== importarLancamentos com con ================
//     // TRANSEFERIR PARA ULANCAMAUX............................<<
  public int importarLancamentos(Connection con)
  {
    int intErro     = 0; 
    String strLinha = "";
    String strLinhaTokens = ""; 
    String strToken = "";
    int intI        = 0;
    StringTokenizer stTokenizer;

    int intContaTokens = 0;
    //------------------------------
    String strCLAVE               = "";
    String strDataLancamWin       = "";
    String strDEBITOREDUZIDO      = "";
    String strDEBITOLONGO         = "";
    String strCREDITOREDUZIDO     = "";
    String strCREDITOLONGO        = "";
    String strValorDebitoVg       = "";
    String strValorCreditoVg      = "";
    String strCODIGOHISTORICO     = "";
    String strCOMPLEMENTO         = "";
    String strNAOPRIMEIRAFORMULA  = "";
    String strNOMECONTADEBITO     = "";
    String strNOMECONTACREDITO    = "";
    String strTEXTOCODIGOHISTORIO = "";
    String strVALORPARTIDA        = "";
    //------------------------------
    String strSQL = "";
    UCalamGeral calamgeral = new UCalamGeral();

    //------------------------------
    byte buff[] = new byte[1];
    try 
    {
      InputStream fileIn = new FileInputStream("Lancamen.txt");
      while(( fileIn.read(buff)) != -1)
      {
        String strCaractere = new String(buff);
        if(strCaractere.equals("\n") == true)
        {
//          System.out.println(strLinha);
          //..........................................
          // Inserir aqui o mecanismo de importação na tabela Lancamaux <==<<
          // a) PREPARAR DADOS 
          //    1. Decompor strLinha em tokens
          //    2. Fazer as modifica��es em formatos n�o assinalados com ok
          // rs.getString("CLAVE").trim()               + "^" + ok
          // strDataLancamWin + "^" +                           data dd.mm.ssaa 
          // rs.getString("DEBITOREDUZIDO").trim()      + "^" + ok
          // rs.getString("DEBITOLONGO").trim()         + "^" + ok
          // rs.getString("CREDITOREDUZIDO").trim()     + "^" + ok
          // rs.getString("CREDITOLONGO").trim()        + "^" + ok
          // strValorDebitoVg                           + "^" + substituir , por .
          // strValorCreditoVg                          + "^" + susbtituir , por .
          // rs.getString("CODIGOHISTORICO").trim()     + "^" + ok
          // rs.getString("COMPLEMENTO").trim()         + "^" + ok
          // rs.getString("NAOPRIMEIRAFORMULA").trim()  + "^" + ok
          // rs.getString("NOMECONTADEBITO").trim()     + "^" + ok
          // rs.getString("NOMECONTACREDITO").trim()    + "^" + ok
          // rs.getString("TEXTOCODIGOHISTORIO").trim() + "^" + ok
          // rs.getString("VALORPARTIDA").trim()        +       ok
          // b) MONTAR LINHA SQL
          // c) IMPORTAR EM LANCAMAUX
          //..........................................

          intContaTokens = 0;
          strLinhaTokens = "";
          stTokenizer = new StringTokenizer(strLinha,"^");
          //----------------------------------------------
          while(stTokenizer.hasMoreElements())
          {
            strToken = "";
            strToken += stTokenizer.nextElement();
            intContaTokens += 1;
            //------------------------------

            switch(intContaTokens)
            {
              case  1:
               strCLAVE               = strToken; 
               break;
              case  2:
               strDataLancamWin       = strToken; 
               strDataLancamWin = calamgeral.ajeitarData(strDataLancamWin);
               break;
              case  3:
               strDEBITOREDUZIDO      = strToken; 
               break;
              case  4:
               strDEBITOLONGO         = strToken;
               break;
              case  5:
               strCREDITOREDUZIDO     = strToken; 
               break;
              case  6:
               strCREDITOLONGO        = strToken; 
               break;
              case  7:
               strValorDebitoVg       = strToken; 
               strValorDebitoVg = calamgeral.converterVirgulaParaPontoEmValorMonetario(strValorDebitoVg);
               break;
              case  8:
               strValorCreditoVg      = strToken; 
               strValorCreditoVg = calamgeral.converterVirgulaParaPontoEmValorMonetario(strValorCreditoVg);
               break;
              case  9:
               strCODIGOHISTORICO     = strToken; 
               break;
              case 10:
               strCOMPLEMENTO         = strToken; 
               break;
              case 11:
               strNAOPRIMEIRAFORMULA  = strToken; 
               break;
              case 12:
               strNOMECONTADEBITO     = strToken; 
               break;
              case 13:
               strNOMECONTACREDITO    = strToken; 
               break;
              case 14:
               strTEXTOCODIGOHISTORIO = strToken; 
               break;
              case 15:
               strVALORPARTIDA        = strToken; 
               break;
          } //Fim switch
          //------------------------------

         } //Fim while
     
          //----------------------------------------
          strLinhaTokens = "{"     +
            strCLAVE.trim()               + "}\n{" +
            strDataLancamWin.trim()       + "}\n{" +
            strDEBITOREDUZIDO.trim()      + "}\n{" +
            strDEBITOLONGO.trim()         + "}\n{" +
            strCREDITOREDUZIDO.trim()     + "}\n{" +
            strCREDITOLONGO.trim()        + "}\n{" +
            strValorDebitoVg.trim()       + "}\n{" +
            strValorCreditoVg.trim()      + "}\n{" +
            strCODIGOHISTORICO.trim()     + "}\n{" +
            strCOMPLEMENTO.trim()         + "}\n{" +
            strNAOPRIMEIRAFORMULA.trim()  + "}\n{" +
            strNOMECONTADEBITO.trim()     + "}\n{" +
            strNOMECONTACREDITO.trim()    + "}\n{" +
            strTEXTOCODIGOHISTORIO.trim() + "}\n{" +
            strVALORPARTIDA.trim()        + "}";
          //----------------------------------------

//          System.out.println(strLinhaTokens);   
//          System.out.println("------------------------------------------");
          //.......................................... 2020
strSQL = "INSERT INTO Lancamaux( clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo, valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula, nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida) VALUES (" +
strCLAVE.trim()               + ",'"   +
strDataLancamWin.trim()       + "',"   +
strDEBITOREDUZIDO.trim()      + ",'"  +
strDEBITOLONGO.trim()         + "',"  +
strCREDITOREDUZIDO.trim()     + ",'"  +
strCREDITOLONGO.trim()        + "',"  +
strValorDebitoVg.trim()       + ","   +
strValorCreditoVg.trim()      + ","   +
strCODIGOHISTORICO.trim()     + ",'"  +
strCOMPLEMENTO.trim()         + "',"  +
strNAOPRIMEIRAFORMULA.trim()  + ",'"  +
strNOMECONTADEBITO.trim()     + "','" +
strNOMECONTACREDITO.trim()    + "','" +
strTEXTOCODIGOHISTORIO.trim() + "','" +
strVALORPARTIDA.trim()        + "'"   +
")";  
        System.out.println(strSQL);
          //..........................................
          strLinha = "";
        }
        else
        {
          if(strCaractere.equals("\"") == true)
          {
          }
          else
          { 
             strLinha += strCaractere;
          }
        }
      }
    }
    catch(FileNotFoundException e) 
    {
    }
    catch(IOException e) 
    {
    }

    //------------------------------



    return intErro;
  }  //Fim importarLancamentos com con 
  //====================================================================
    //================== importarLancamentos sem con ================
    // TRANSEFERIR PARA ULANCAMAUX............................<<
  public int importarLancamentos()
  {
    int intErro     = 0; 
    String strLinha = "";
    String strLinhaTokens = ""; 
    String strToken = "";
    int intI        = 0;
    StringTokenizer stTokenizer;
//          System.out.println(strLinha);
          //..........................................
          // Inserir aqui o mecanismo de importação na tabela Lancamaux <==<<
          // a) PREPARAR DADOS 
          //    1. Decompor strLinha em tokens
          //    2. Fazer as modifica��es em formatos n�o assinalados com ok
          // rs.getString("CLAVE").trim()               + "^" + ok
          // strDataLancamWin + "^" +                           data dd.mm.ssaa 
          // rs.getString("DEBITOREDUZIDO").trim()      + "^" + ok
          // rs.getString("DEBITOLONGO").trim()         + "^" + ok
          // rs.getString("CREDITOREDUZIDO").trim()     + "^" + ok
          // rs.getString("CREDITOLONGO").trim()        + "^" + ok
          // strValorDebitoVg                           + "^" + substituir , por .
          // strValorCreditoVg                          + "^" + susbtituir , por .
          // rs.getString("CODIGOHISTORICO").trim()     + "^" + ok
          // rs.getString("COMPLEMENTO").trim()         + "^" + ok
          // rs.getString("NAOPRIMEIRAFORMULA").trim()  + "^" + ok
          // rs.getString("NOMECONTADEBITO").trim()     + "^" + ok
          // rs.getString("NOMECONTACREDITO").trim()    + "^" + ok
          // rs.getString("TEXTOCODIGOHISTORIO").trim() + "^" + ok
          // rs.getString("VALORPARTIDA").trim()        +       ok
          // b) MONTAR LINHA SQL
          // c) IMPORTAR EM LANCAMAUX
          //..........................................

    int intContaTokens = 0;
    //------------------------------
    String strCLAVE               = "";
    String strDataLancamWin       = "";
    String strDEBITOREDUZIDO      = "";
    String strDEBITOLONGO         = "";
    String strCREDITOREDUZIDO     = "";
    String strCREDITOLONGO        = "";
    String strValorDebitoVg       = "";
    String strValorCreditoVg      = "";
    String strCODIGOHISTORICO     = "";
    String strCOMPLEMENTO         = "";
    String strNAOPRIMEIRAFORMULA  = "";
    String strNOMECONTADEBITO     = "";
    String strNOMECONTACREDITO    = "";
    String strTEXTOCODIGOHISTORIO = "";
    String strVALORPARTIDA        = "";
    //------------------------------
    String strSQL = "";
    UCalamGeral calamgeral = new UCalamGeral();

    //------------------------------
    byte buff[] = new byte[1];
    try 
    {
      InputStream fileIn = new FileInputStream("Lancamen.txt");
      while(( fileIn.read(buff)) != -1)
      {
        String strCaractere = new String(buff);
        if(strCaractere.equals("\n") == true)
        {

          intContaTokens = 0;
          strLinhaTokens = "";
          stTokenizer = new StringTokenizer(strLinha,"^");
          //----------------------------------------------
          while(stTokenizer.hasMoreElements())
          {
            strToken = "";
            strToken += stTokenizer.nextElement();
            intContaTokens += 1;
            //------------------------------

            switch(intContaTokens)
            {
              case  1:
               strCLAVE               = strToken; 
               break;
              case  2:
               strDataLancamWin       = strToken; 
               strDataLancamWin = calamgeral.ajeitarData(strDataLancamWin);
               break;
              case  3:
               strDEBITOREDUZIDO      = strToken; 
               break;
              case  4:
               strDEBITOLONGO         = strToken;
               break;
              case  5:
               strCREDITOREDUZIDO     = strToken; 
               break;
              case  6:
               strCREDITOLONGO        = strToken; 
               break;
              case  7:
               strValorDebitoVg       = strToken; 
               strValorDebitoVg = calamgeral.converterVirgulaParaPontoEmValorMonetario(strValorDebitoVg);
               break;
              case  8:
               strValorCreditoVg      = strToken; 
               strValorCreditoVg = calamgeral.converterVirgulaParaPontoEmValorMonetario(strValorCreditoVg);
               break;
              case  9:
               strCODIGOHISTORICO     = strToken; 
               break;
              case 10:
               strCOMPLEMENTO         = strToken; 
               break;
              case 11:
               strNAOPRIMEIRAFORMULA  = strToken; 
               break;
              case 12:
               strNOMECONTADEBITO     = strToken; 
               break;
              case 13:
               strNOMECONTACREDITO    = strToken; 
               break;
              case 14:
               strTEXTOCODIGOHISTORIO = strToken; 
               break;
              case 15:
               strVALORPARTIDA        = strToken; 
               break;
          } //Fim switch
          //------------------------------

         } //Fim while
     
          //----------------------------------------
          strLinhaTokens = "{"     +
            strCLAVE.trim()               + "}\n{" +
            strDataLancamWin.trim()       + "}\n{" +
            strDEBITOREDUZIDO.trim()      + "}\n{" +
            strDEBITOLONGO.trim()         + "}\n{" +
            strCREDITOREDUZIDO.trim()     + "}\n{" +
            strCREDITOLONGO.trim()        + "}\n{" +
            strValorDebitoVg.trim()       + "}\n{" +
            strValorCreditoVg.trim()      + "}\n{" +
            strCODIGOHISTORICO.trim()     + "}\n{" +
            strCOMPLEMENTO.trim()         + "}\n{" +
            strNAOPRIMEIRAFORMULA.trim()  + "}\n{" +
            strNOMECONTADEBITO.trim()     + "}\n{" +
            strNOMECONTACREDITO.trim()    + "}\n{" +
            strTEXTOCODIGOHISTORIO.trim() + "}\n{" +
            strVALORPARTIDA.trim()        + "}";
          //----------------------------------------

//          System.out.println(strLinhaTokens);   
//          System.out.println("------------------------------------------");
          //.......................................... 2020
strSQL = "INSERT INTO lancamentos( clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo, valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula, nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida) VALUES (" +
strCLAVE.trim()               + ",'"   +
strDataLancamWin.trim()       + "',"   +
strDEBITOREDUZIDO.trim()      + ",'"  +
strDEBITOLONGO.trim()         + "',"  +
strCREDITOREDUZIDO.trim()     + ",'"  +
strCREDITOLONGO.trim()        + "',"  +
strValorDebitoVg.trim()       + ","   +
strValorCreditoVg.trim()      + ","   +
strCODIGOHISTORICO.trim()     + ",'"  +
strCOMPLEMENTO.trim()         + "',"  +
strNAOPRIMEIRAFORMULA.trim()  + ",'"  +
strNOMECONTADEBITO.trim()     + "','" +
strNOMECONTACREDITO.trim()    + "','" +
strTEXTOCODIGOHISTORIO.trim() + "','" +
strVALORPARTIDA.trim()        + "'"   +
")";  
        System.out.println(strSQL);
          //..........................................
          strLinha = "";
        }
        else
        {
          if(strCaractere.equals("\"") == true)
          {
          }
          else
          { 
             strLinha += strCaractere;
          }
        }
      }
    }
    catch(FileNotFoundException e) 
    {
    }
    catch(IOException e) 
    {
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
    //------------------------------
    return intErro;
  }  //Fim importarLancamentos sem con 
  //====================================================================
 
  //====================================================================



  //========================================================
public int exportarTodaTabelaDeLancamentos(Connection con) {
    int intErro = 0;
    String strLinhaExportar = "";
    int intCaractereExportar = 0;
    FileOutputStream fout = null;
    //Connection conn = con; // Usa a conexão que veio por parâmetro
    con = null;
     //-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
		//------------------------------------
		if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
		else{System.out.println("2. (:-)= Conrexao conn NOT null");}
		//----------------------------------------------------

    
    // 1. DEFINIR O CAMINHO DO ARQUIVO NA PASTA DO PROGRAMA
    String localDoPrograma = System.getProperty("user.dir");
    File arquivoSaida = new File(localDoPrograma, "Lancamen.txt");
    
    System.out.println("Diretório de trabalho atual: " + localDoPrograma);
    System.out.println("Arquivo será criado em: " + arquivoSaida.getAbsolutePath());

    // 2. ABRIR ARQUIVO DE SAÍDA
    try {
        fout = new FileOutputStream(arquivoSaida);
    } catch (FileNotFoundException e) {
        System.out.println("Erro ao abrir arquivo de saida: " + arquivoSaida.getAbsolutePath());
        return 428; 
    }
    Connection conn = konn;
    // 3. VERIFICAR CONEXÃO
    if (conn == null) {
        System.out.println("Erro: A conexão recebida é NULL.");
        try { fout.close(); } catch (Exception ex) {}
        return 1; // Ou outro código de erro de conexão
    }
    
    Statement stm = null;
    ResultSet rs = null;

    try {
        UCalamGeral calamgeral = new UCalamGeral();
        strConsultaSQL = "Select * From lancamentos order by clave";

        // Criar o Statement e ResultSet
        stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);
        rs = stm.executeQuery(strConsultaSQL);

        while (rs.next()) {
            // Tratamento de Dados
            String strDataLancamJava = rs.getString("DATALANCAM") != null ? rs.getString("DATALANCAM").trim() : "";
            String strDataLancamWin = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancamJava, "/");

            String strValorDebitoVg = rs.getString("VALORDEBITO") != null ? rs.getString("VALORDEBITO").trim() : "0";
            strValorDebitoVg = calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorDebitoVg);

            String strValorCreditoVg = rs.getString("VALORCREDITO") != null ? rs.getString("VALORCREDITO").trim() : "0";
            strValorCreditoVg = calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorCreditoVg);

            // Montagem da Linha (usando campos com tratamento para nulos)
            strLinhaExportar = "\" " +
                    rs.getString("CLAVE").trim() + "^" +
                    strDataLancamWin + "^" +
                    rs.getString("DEBITOREDUZIDO").trim() + "^" +
                    rs.getString("DEBITOLONGO").trim() + "^" +
                    rs.getString("CREDITOREDUZIDO").trim() + "^" +
                    rs.getString("CREDITOLONGO").trim() + "^" +
                    strValorDebitoVg + "^" +
                    strValorCreditoVg + "^" +
                    rs.getString("CODIGOHISTORICO").trim() + "^" +
                    rs.getString("COMPLEMENTO").trim() + "^" +
                    rs.getString("NAOPRIMEIRAFORMULA").trim() + "^" +
                    rs.getString("NOMECONTADEBITO").trim() + "^" +
                    rs.getString("NOMECONTACREDITO").trim() + "^" +
                    rs.getString("TEXTOCODIGOHISTORIO").trim() + "^" +
                    rs.getString("VALORPARTIDA").trim() +
                    "\"" + "\n";

            // 4. GRAVAÇÃO CARACTERE POR CARACTERE
            try {
                for (int intK = 0; intK < strLinhaExportar.length(); intK++) {
                    intCaractereExportar = strLinhaExportar.charAt(intK);
                    fout.write(intCaractereExportar);
                }
            } catch (IOException e) {
                System.out.println("Erro ao escrever no arquivo de saída");
            }
        }
    } catch (SQLException e) {
        System.out.println("SQL Exception durante a exportação");
        e.printStackTrace();
        intErro = 1;
    } finally {
        // 5. FECHAR RECURSOS DO BANCO (Evita o erro "this.db is null")
        try {
            if (rs != null) rs.close();
            if (stm != null) stm.close();
            if (fout != null) fout.close();
        } catch (Exception e) {
            System.out.println("Erro ao fechar recursos");
        }
    }

    return intErro;
}

   //=================================================================== 
   //+----------------- exportarLancamentosDeUmPeriodo -------------------
   public int exportarLancamentosDeUmPeriodo(Connection con, String strDataInicial,String strDataFinal)
   {
     int intErro = 0;
     int    intContagemDeCampos = 0; 
     int    intI                = 0; 
     String ansArquivExport     = "";
     String strLinhaExportar    = "";
     int intCaractereExportar   = 0;
     FileOutputStream fout;

     int intExportarHistoricos = 0;
     ansArquivExport = "";

     String strDatInicial = strDataInicial.trim();
     String strDatFinal   = strDataFinal.trim();

     UCalamGeral calamgeral = new UCalamGeral();
     strDatInicial = calamgeral.ajeitarData(strDatInicial);
     strDatFinal   = calamgeral.ajeitarData(strDatFinal);
     con = null;
      //-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
		//------------------------------------
		if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
		else{System.out.println("2. (:-)= Conrexao conn NOT null");}
		//----------------------------------------------------
/*
"Select * From lancamentos where datalancam between'" + strDatInicial + "' and  '" + strDatFinal + "' order by clave"
*/
     //strConsultaSQL = "Select * From lancamentos order by clave";
     strConsultaSQL  = "Select * From lancamentos where datalancam between'" + strDatInicial + "' and  '" + strDatFinal + "' order by clave";
     //System.out.println(strConsultaSQL);

//     conn = con;
    Connection conn = konn; //null;
     //---------------------- Abrir arquivo de saida ---------------------     
     try
     {
       fout = new FileOutputStream("Lancamen.txt");
     }
     catch(FileNotFoundException e)
     {
       //"428 Erro ao abrir arquivo de saida lancamen.txt"  
       intErro = 428;
       return(intErro);
     }

     //----------------- Acessando o Firebird -------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
             conn = con;//SelectApp.connect();
            //ConectarFirebird fireBird  = new ConectarFirebird();
            //conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. LancamentosTableData retrieveDataPCLTD conec igual null");
            }
            else
            {
              System.out.println("1. LancamentosTableData retrieveDataPCLTD conec NOT igual null");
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
         System.out.println("2 conn diferente de null");
       }  //fim if..else
       //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
       String strDataLancamJava  = "";
       String strDataLancamWin   = "";
       String strDataJavaInicio  = "";
       String strValorDebitoVg   = "";
       String strValorCreditoVg  = "";

       //......................................................
       //UCalamGeral calamgeral = new UCalamGeral();

       Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
       while (rs.next())
       {
          strDataLancamJava = rs.getString("DATALANCAM").trim();  //strDATALANCAM; //datPeriodoContabilInicio;
          strDataLancamWin  = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancamJava,"/");

          strValorDebitoVg  = rs.getString("VALORDEBITO").trim(); //         + "^" +
          strValorDebitoVg  = calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorDebitoVg);
 
          strValorCreditoVg = rs.getString("VALORCREDITO").trim(); //       + "^" +
          strValorCreditoVg = calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorCreditoVg);

          strLinhaExportar = "\" " +
                         rs.getString("CLAVE").trim()               + "^" +
                         strDataLancamWin + "^" +
                         rs.getString("DEBITOREDUZIDO").trim()      + "^" +
                         rs.getString("DEBITOLONGO").trim()         + "^" +
                         rs.getString("CREDITOREDUZIDO").trim()     + "^" +
                         rs.getString("CREDITOLONGO").trim()        + "^" +
                         strValorDebitoVg                           + "^" +
                         strValorCreditoVg                          + "^" +
                         rs.getString("CODIGOHISTORICO").trim()     + "^" +
                         rs.getString("COMPLEMENTO").trim()         + "^" +
                         rs.getString("NAOPRIMEIRAFORMULA").trim()  + "^" +
                         rs.getString("NOMECONTADEBITO").trim()     + "^" +
                         rs.getString("NOMECONTACREDITO").trim()    + "^" +
                         rs.getString("TEXTOCODIGOHISTORIO").trim() + "^" +
                         rs.getString("VALORPARTIDA").trim()        +
                           "\"" + "\n";

 
         //----------- gravar os caracteres da linha  ---------------------------
         try
         {
           for(int intK = 0; intK < strLinhaExportar.length(); intK++)
           {
             intCaractereExportar = strLinhaExportar.charAt(intK); 
               fout.write(intCaractereExportar);
           }
         }         
         catch(IOException e)
         {
            System.out.println("Erro de Arquivo de Saida");
         }
         //--------------------------------------
         //System.out.println(strLinhaExportar);
       } //Fim while
       //System.out.println("select realizado\n");
     }  //Fim Try
     catch(SQLException e)
     {
       System.out.println("(2) SQL Exception... Erro dos Bravos");
       e.printStackTrace();
     }
     //--------------------------------------------------------
     try
     {
       fout.close();
     }
     catch(Exception e)
     {
       System.out.println("erro ao fechar arquivo lancamentos.txt");
     }

     return(intErro);
   } //Fim exportarLancamentosDeUmPeriodo
   //=======================================================
   //---------------- exportarLancamentoMultiplo ----------
   public int exportarLancamentoMultiplo(Connection con, String strCodigoNPF)
   {  
     int intErro = 0;
     int    intContagemDeCampos = 0; 
     int    intI                = 0; 
     String ansArquivExport     = "";
     String strLinhaExportar    = "";
     int intCaractereExportar   = 0;
     FileOutputStream fout;

     int intExportarHistoricos = 0;
     ansArquivExport = "";

     //String strDatInicial = strDataInicial.trim();
     //String strDatFinal   = strDataFinal.trim();

     UCalamGeral calamgeral = new UCalamGeral();

     String strNPF = strCodigoNPF.trim();
     intErro = calamgeral.conferirNumeroInteiro(strNPF);
     if(intErro > 0)
     {
       return(intErro);
     }


     //strDatInicial = calamgeral.ajeitarData(strDatInicial);
     //strDatFinal   = calamgeral.ajeitarData(strDatFinal);

     //Select * From lancamentos where " + strNPF + " = 1 order by clave

     //strConsultaSQL = "Select * From lancamentos order by clave";
     strConsultaSQL  = "Select * From lancamentos where naoprimeiraformula = " + strNPF + " order by clave";
     //System.out.println(strConsultaSQL);

     //conn = con;
     Connection conn = null;
     //---------------------- Abrir arquivo de saida ---------------------     
     try
     {
       fout = new FileOutputStream("Lancamen.txt");
     }
     catch(FileNotFoundException e)
     {
       //"428 Erro ao abrir arquivo de saida lancamen.txt"  
       intErro = 428;
       return(intErro);
     }

     //----------------- Acessando o Firebird -------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
             conn = con;//SelectApp.connect();
            //ConectarFirebird fireBird  = new ConectarFirebird();
            //conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. LancamentosTableData retrieveDataPCLTD conec igual null");
            }
            else
            {
              System.out.println("1. LancamentosTableData retrieveDataPCLTD conec NOT igual null");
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
         System.out.println("3 conn diferente de null");
       }  //fim if..else
       //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
       String strDataLancamJava  = "";
       String strDataLancamWin   = "";
       String strDataJavaInicio  = "";
       String strValorDebitoVg   = "";
       String strValorCreditoVg  = "";

       //......................................................
       //UCalamGeral calamgeral = new UCalamGeral();

       Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
       while (rs.next())
       {
          strDataLancamJava = rs.getString("DATALANCAM").trim();  //strDATALANCAM; //datPeriodoContabilInicio;
          strDataLancamWin  = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancamJava,"/");

          strValorDebitoVg  = rs.getString("VALORDEBITO").trim(); //         + "^" +
          strValorDebitoVg  = calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorDebitoVg);
 
          strValorCreditoVg = rs.getString("VALORCREDITO").trim(); //       + "^" +
          strValorCreditoVg = calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorCreditoVg);

          strLinhaExportar = "\" " +
                         rs.getString("CLAVE").trim()               + "^" +
                         strDataLancamWin + "^" +
                         rs.getString("DEBITOREDUZIDO").trim()      + "^" +
                         rs.getString("DEBITOLONGO").trim()         + "^" +
                         rs.getString("CREDITOREDUZIDO").trim()     + "^" +
                         rs.getString("CREDITOLONGO").trim()        + "^" +
                         strValorDebitoVg                           + "^" +
                         strValorCreditoVg                          + "^" +
                         rs.getString("CODIGOHISTORICO").trim()     + "^" +
                         rs.getString("COMPLEMENTO").trim()         + "^" +
                         rs.getString("NAOPRIMEIRAFORMULA").trim()  + "^" +
                         rs.getString("NOMECONTADEBITO").trim()     + "^" +
                         rs.getString("NOMECONTACREDITO").trim()    + "^" +
                         rs.getString("TEXTOCODIGOHISTORIO").trim() + "^" +
                         rs.getString("VALORPARTIDA").trim()        +
                           "\"" + "\n";

 
         //----------- gravar os caracteres da linha  ---------------------------
         try
         {
           for(int intK = 0; intK < strLinhaExportar.length(); intK++)
           {
             intCaractereExportar = strLinhaExportar.charAt(intK); 
               fout.write(intCaractereExportar);
           }
         }         
         catch(IOException e)
         {
            System.out.println("Erro de Arquivo de Saida");
         }
         //--------------------------------------
         //System.out.println(strLinhaExportar);
       } //Fim while
       //System.out.println("select realizado\n");
     }  //Fim Try
     catch(SQLException e)
     {
       System.out.println("(2) SQL Exception... Erro dos Bravos");
       e.printStackTrace();
     }
     //--------------------------------------------------------
     try
     {
       fout.close();
     }
     catch(Exception e)
     {
       System.out.println("erro ao fechar arquivo lancamentos.txt");
     }

     return(intErro);

   } //Fim exportarLancamentoMultiplo

   //============= importarTodaTabelaLancamAuxParaTabelaLancamentos com con =========================
   public int importarTodaTabelaLancamAuxParaTabelaLancamentos(Connection con, long lngNovaClave)
   {                                                //lngNovaClave = 0 mantem clave;   
     int intErro = 0;                               //lngNovaClave > 0 gera nova clave a partir de lngNovaClave   
     String strLinha = "";
     String strLinhaTokens = ""; 
     String strToken = "";
     int intI        = 0;
     StringTokenizer stTokenizer;

     int intContaTokens = 0;
     long lngClave  = lngNovaClave;
     //------------------------------
     String strCLAVE               = "";
     String strDataLancamWin       = "";
     String strDEBITOREDUZIDO      = "";
     String strDEBITOLONGO         = "";
     String strCREDITOREDUZIDO     = "";
     String strCREDITOLONGO        = "";
     String strValorDebitoVg       = "";
     String strValorCreditoVg      = "";
     String strCODIGOHISTORICO     = "";
     String strCOMPLEMENTO         = "";
     String strNAOPRIMEIRAFORMULA  = "";
     String strNOMECONTADEBITO     = "";
     String strNOMECONTACREDITO    = "";
     String strTEXTOCODIGOHISTORIO = "";
     String strVALORPARTIDA        = "";
     //------------------------------
     UCalamGeral calamgeral = new UCalamGeral();
     Connection conn = null;
     //----------------- Acessando o Firebird -------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
            conn = con;//SelectApp.connect(); 
            //ConectarFirebird fireBird  = new ConectarFirebird();
            //conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. LancamentosTableData retrieveDataPCLTD conec igual null");
            }
            else
            {
              System.out.println("1. LancamentosTableData retrieveDataPCLTD conec NOT igual null");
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
         System.out.println("4 conn diferente de null");
       }  //fim if..else
       //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
       String strDataLancamJava  = "";
       //String strDataLancamWin   = "";
       String strDataJavaInicio  = "";
       //String strValorDebitoVg   = "";
       //String strValorCreditoVg  = "";
       //UCalamGeral calamgeral = new UCalamGeral();
       strConsultaSQL = "Select * from Lancamaux";
       String strLinhaExportar = "";
       Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
       while (rs.next())
       {
          strDataLancamJava = rs.getString("DATALANCAM").trim();  //strDATALANCAM; //datPeriodoContabilInicio;
          strDataLancamWin  = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancamJava,".");
          strValorDebitoVg  = rs.getString("VALORDEBITO").trim(); //         + "^" +
          //strValorDebitoVg  = calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorDebitoVg);
          strValorCreditoVg = rs.getString("VALORCREDITO").trim(); //       + "^" +
          //strValorCreditoVg = calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorCreditoVg);
          if(lngClave > 0)
          {
            strCLAVE = "" + lngClave;            
            lngClave += 1;
          }
          else
          {
            strCLAVE = rs.getString("CLAVE").trim();  
          }
          strVALORPARTIDA = rs.getString("VALORPARTIDA").trim(); 
          strVALORPARTIDA = calamgeral.convertPontoParaVirgulaEmValorMonetario(strVALORPARTIDA);
          strCOMPLEMENTO  = "";
          strCOMPLEMENTO  = rs.getString("COMPLEMENTO").trim();
          strCOMPLEMENTO  = calamgeral.converterUmaAspaEmDuasAspas(strCOMPLEMENTO);
          strConsultaSQL = "INSERT INTO LANCAMENTOS VALUES (" 
                         //+ ""  + rs.getString("CLAVE").trim()               + ","
                         + ""  + strCLAVE                                   + ","
                         + "'" + strDataLancamWin                           + "',"
                         + ""  + rs.getString("DEBITOREDUZIDO").trim()      + ","
                         + "'" + rs.getString("DEBITOLONGO").trim()         + "',"
                         + ""  + rs.getString("CREDITOREDUZIDO").trim()     + ","
                         + "'" + rs.getString("CREDITOLONGO").trim()        + "',"
                         + ""  + strValorDebitoVg                           + ","
                         + ""  + strValorCreditoVg                          + ","
                         + ""  + rs.getString("CODIGOHISTORICO").trim()     + ","
                         + "'" + strCOMPLEMENTO + "'," // rs.getString("COMPLEMENTO").trim()         + "',"
                         + ""  + rs.getString("NAOPRIMEIRAFORMULA").trim()  + ","
                         + "'" + rs.getString("NOMECONTADEBITO").trim()     + "',"
                         + "'" + rs.getString("NOMECONTACREDITO").trim()    + "',"
                         + "'" + rs.getString("TEXTOCODIGOHISTORIO").trim() + "',"
                         //+ "'" + rs.getString("VALORPARTIDA").trim()        + "')";
                         + "'" + strVALORPARTIDA                            + "')"; 
                         //  "\"" + "\n";
                         //System.out.println(strConsultaSQL); //strLinhaExportar);
         try 
         {
           Statement stm2 = conn.createStatement(); 
           int intUpdateCount = stm2.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos");
           ex.printStackTrace();
         }
         //.............................................
        } //Fim while
       //......................................................
     }  //Fim Try
     catch(SQLException e) //Exception e) //
     {
       System.out.println("(2) SQL Exception... Erro dos Bravos");
       e.printStackTrace();
     }
     //--------------------------------------------------------
     return intErro;
   } //Fim importarTodaTabelaLancamAuxParaTabelaLancamentos
   //=======================================================
      //======== importarTodaTabelaLancamAuxParaTabelaLancamentos sem con ============
   public int importarTodaTabelaLancamAuxParaTabelaLancamentos(long lngNovaClave)
   {                                                //lngNovaClave = 0 mantem clave;   
     int intErro = 0;                               //lngNovaClave > 0 gera nova clave a partir de lngNovaClave   
     String strLinha = "";
     String strLinhaTokens = ""; 
     String strToken = "";
     int intI        = 0;
     StringTokenizer stTokenizer;

     int intContaTokens = 0;
     long lngClave  = lngNovaClave;
     //------------------------------
     String strCLAVE               = "";
     String strDataLancamWin       = "";
     String strDEBITOREDUZIDO      = "";
     String strDEBITOLONGO         = "";
     String strCREDITOREDUZIDO     = "";
     String strCREDITOLONGO        = "";
     String strValorDebitoVg       = "";
     String strValorCreditoVg      = "";
     String strCODIGOHISTORICO     = "";
     String strCOMPLEMENTO         = "";
     String strNAOPRIMEIRAFORMULA  = "";
     String strNOMECONTADEBITO     = "";
     String strNOMECONTACREDITO    = "";
     String strTEXTOCODIGOHISTORIO = "";
     String strVALORPARTIDA        = "";
     //------------------------------

     UCalamGeral calamgeral = new UCalamGeral();
     Connection conn = null;
	 //-------------- oficial ------------------------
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
     
     //----------------- Acessando o Firebird -------------------------
	 //----------------------------------------------------------------
     try
     {
       //...............................................
       String strDataLancamJava  = "";
       //String strDataLancamWin   = "";
       String strDataJavaInicio  = "";
       //String strValorDebitoVg   = "";
       //String strValorCreditoVg  = "";
       //UCalamGeral calamgeral = new UCalamGeral();

       strConsultaSQL = "select clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo, valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula, nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida from Lancamaux "; //"Select * from Lancamaux";
       String strLinhaExportar = "";

       Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
       while (rs.next())
       {
          strDataLancamJava = rs.getString("DATALANCAM").trim();  //strDATALANCAM; //datPeriodoContabilInicio;
          strDataLancamWin  = calamgeral.converterDataJavaParaAAAAMMDDseparadorHifen(strDataLancamJava, "-");
          strValorDebitoVg  = rs.getString("VALORDEBITO").trim(); //         + "^" +
          strValorCreditoVg = rs.getString("VALORCREDITO").trim(); //       + "^" +
          if(lngClave > 0)
          {
            strCLAVE = "" + lngClave;            
            lngClave += 1;
          }
          else
          {
            strCLAVE = rs.getString("CLAVE").trim();  
          }
          strVALORPARTIDA = rs.getString("VALORPARTIDA").trim(); 
          strVALORPARTIDA = calamgeral.convertPontoParaVirgulaEmValorMonetario(strVALORPARTIDA);
          strCOMPLEMENTO  = "";
          strCOMPLEMENTO  = rs.getString("COMPLEMENTO").trim();
          strCOMPLEMENTO  = calamgeral.converterUmaAspaEmDuasAspas(strCOMPLEMENTO);

          strConsultaSQL = "INSERT INTO LANCAMENTOS VALUES (" 
                         + ""  + strCLAVE                                   + ","
                         + "'" + strDataLancamWin                           + "',"
                         + ""  + rs.getString("DEBITOREDUZIDO").trim()      + ","
                         + "'" + rs.getString("DEBITOLONGO").trim()         + "',"
                         + ""  + rs.getString("CREDITOREDUZIDO").trim()     + ","
                         + "'" + rs.getString("CREDITOLONGO").trim()        + "',"
                         + ""  + strValorDebitoVg                           + ","
                         + ""  + strValorCreditoVg                          + ","
                         + ""  + rs.getString("CODIGOHISTORICO").trim()     + ","
                         + "'" + strCOMPLEMENTO + "'," // rs.getString("COMPLEMENTO").trim()         + "',"
                         + ""  + rs.getString("NAOPRIMEIRAFORMULA").trim()  + ","
                         + "'" + rs.getString("NOMECONTADEBITO").trim()     + "',"
                         + "'" + rs.getString("NOMECONTACREDITO").trim()    + "',"
                         + "'" + rs.getString("TEXTOCODIGOHISTORIO").trim() + "',"
                         //+ "'" + rs.getString("VALORPARTIDA").trim()        + "')";
                         + "'" + strVALORPARTIDA                            + "')"; 
                          System.out.println(strConsultaSQL); //strLinhaExportar);
         try 
         {
           Statement stm2 = conn.createStatement(); 
           int intUpdateCount = stm2.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos");
           ex.printStackTrace();
         }
         //.............................................
        } //Fim while


       //......................................................
     }  //Fim Try
     catch(SQLException e) //Exception e) //
     {
       System.out.println("(2) SQL Exception... Erro dos Bravos");
       e.printStackTrace();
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
     //--------------------------------------------------------
     return intErro;
   } //Fim importarTodaTabelaLancamAuxParaTabelaLancamentos
   //=======================================================
   
   public int esvaziarTodaTabelaDeLancamentos(Connection con)
   {
     int intErro = 0;
     Connection conn = null;
     //===================== Acessando o Firebird ==============================
     try
     {

       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
             conn = con;//SelectApp.connect();
            //ConectarFirebird fireBird  = new ConectarFirebird();
            //conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. ULancamentos  esvaziarTodaTabelaDeLancamentos con igual null");
            }
            else
            {
              System.out.println("2. ULancamentos  esvaziarTodaTabelaDeLancamentos con NOT igual null");
            }
            new UPlanoContas();      //conn);  20220503
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
         //.............................................
         strConsultaSQL = "DELETE FROM Lancamentos";
         Statement stm = conn.createStatement();
         int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         //.............................................
   
       } 
       else
       {
         System.out.println("con diferente de null");
       }  //fim if..else
       //......................................................

     }  //Fim Try

     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(3) SQL Exception... 5. Erro dos Bravos -- ULancamentos  esvaziarTodaTabelaDeLancamentos con");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

     return (intErro);


   }
   //=======================================================
   //===================== obterClaveMaximaDaTabelaLancamentos com con ======================
   public long obterClaveMaximaDaTabelaLancamentos(Connection con) 
   {
      String strConsultaSQL = "";
      strConsultaSQL = "select max(clave) from lancamentos";

      long lngClaveMaxima = 0;
      //Connection conn = con;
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
      
      //if(conn == null)
      //{
         //...............................................................
         //try 
         //{
            //conn = con;//SelectApp.connect(); 
            //ConectarFirebird fireBird  = new ConectarFirebird();
            //conn = fireBird.abrirBD();
            //if(conn == null)
            //{
              //System.out.println("1. ULancamentos obterClaveMaximaDaTabelaLancamentos con igual null");
            //}
            //else
            //{
            //  System.out.println("2. ULancamentos obterClaveMaximaDaTabelaLancamentos con NOT igual null");
            //}
       //}  //Fim Try
       //catch(Exception e) // SQLException e) //
       //{
       //  System.out.println("(3) Exception... Erro dos Bravos -- ULancamentos obterClaveMaximaDaTabelaLancamentos");
       //  e.printStackTrace();
       //}
     //} 
     //else
     //{
     //   System.out.println("5 conn diferente de null");
     //}  //fim if..else

     try
     {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        lngClaveMaxima = rs.getLong(1);
        return lngClaveMaxima;

     }
     catch(SQLException e)
     {
        System.out.println("(4) SQL Exception... Erro dos Bravos no PlanoDeContas -- ULancamentos obterClaveMaximaDaTabelaLancamentos con");
        e.printStackTrace();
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
     return lngClaveMaxima;

   } //Fim bterClaveMaximaDaTabelaLancamentos com con 
   //===================================================================
      //===================== obterClaveMaximaDaTabelaLancamentos sem con ======================
   public long obterClaveMaximaDaTabelaLancamentos() 
   {
      String strConsultaSQL = "";
      strConsultaSQL = "select max(clave) from lancamentos";

      long lngClaveMaxima = 0;
      
      ///-------------- oficial ------------------------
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
     try
     {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        lngClaveMaxima = rs.getLong(1);
        return lngClaveMaxima;

     }
     catch(SQLException e)
     {
        System.out.println("(4) SQL Exception... Erro dos Bravos no PlanoDeContas -- ULancamentos obterClaveMaximaDaTabelaLancamentos con");
        e.printStackTrace();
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
     return lngClaveMaxima;

   } //Fim bterClaveMaximaDaTabelaLancamentos sem con 
   //===================================================================


  //====================================================================
  public long    obterClaveMinimaDaTabelaLancamentos(Connection con)  
  {
      String strConsultaSQL = "";
      strConsultaSQL = "select min(clave) from lancamentos";

      long lngClaveMinima = 0;
      Connection conn = null;

      if(conn == null)
      {
         //...............................................................
         try 
         {
             conn = con;//SelectApp.connect();
            //ConectarFirebird fireBird  = new ConectarFirebird();
            //conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. ULancamentos obterClaveMaximaDaTabelaLancamentos con igual null");
            }
            else
            {
              System.out.println("2. ULancamentos obterClaveMaximaDaTabelaLancamentos con NOT igual null");
            }
       }  //Fim Try
       catch(Exception e) // SQLException e) //
       {
         System.out.println("(3) Exception... Erro dos Bravos -- ULancamentos obterClaveMaximaDaTabelaLancamentos");
         e.printStackTrace();
       }
     } 
     else
     {
        System.out.println("6 conn diferente de null");
     }  //fim if..else

     try
     {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        lngClaveMinima = rs.getLong(1);
        return lngClaveMinima;

     }
     catch(SQLException e)
     {
        System.out.println("(4) SQL Exception... Erro dos Bravos no PlanoDeContas -- ULancamentos obterClaveMaximaDaTabelaLancamentos con");
        e.printStackTrace();
     }
     return lngClaveMinima;
    

  }
  //===========================================================

  public void ativarConexaoFirebirdLancamentos(Connection con)
  {
     //int intErro = 0;
     Connection conn = null;
     try
     {
       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
             conn = con;//SelectApp.connect();
            //ConectarFirebird fireBird  = new ConectarFirebird();
            //conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. UParamVar conn igual null");
            }
            else
            {
              System.out.println("2. UParamVar conn NOT igual null");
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
         //System.out.println("3. UParamVar 7 conn diferente de null");
       }  //fim if..else
       //......................................................
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(4) SQL Exception... 6. Erro dos Bravos -- UParamVar");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

  } //Fim ativarConexaoFirebird


  //===================== incluirRegistro ==================================== 
  //............................................
  public  int   incluirRegistroLancamentos(Connection con,
       String strClave            , //long
       String strDataLamcam       , //String
       String strDebitoReduzido   , //long
       String strDebitoLongo      , //String
       String strCreditoReduzido  , //long
       String strCreditoLongo     , //String
       String strValorDebito      , //double
       String strValorCredito     , //double
       String strCodigoHistorico  , //int
       String strComplemento      , //String
       String strNaoPrimeira      , //long
       String strNomeContaDebito  , //String
       String strNomeContaCredito , //String
       String strTextoCodHistorico, //String
       String strValorPartida     , //String
       String strInicioDoPeriodoContabil ,
       String strFimDoPeriodoContabil)  
  {
System.out.println(strNomeContaDebito + " a " + strNomeContaCredito);      
      
     int intErro = 0;
     int intI        = 0;
     //------------------------------
     String strCLAVE_inc               = "";
     String strDataLancamWin_inc       = "";  // formata dd.mm.aaaa
     String strDEBITOREDUZIDO_inc      = "";
     String strDEBITOLONGO_inc         = "";
     String strCREDITOREDUZIDO_inc     = "";
     String strCREDITOLONGO_inc        = "";
     String strValorDebito_inc         = ""; // separador decimal ponto
     String strValorCredito_inc        = ""; // separador decimal ponto
     String strCODIGOHISTORICO_inc     = "";
     String strCOMPLEMENTO_inc         = ""; // duplicar aspas simples 
     String strNAOPRIMEIRAFORMULA_inc  = "";
     String strNOMECONTADEBITO_inc     = "";
     String strNOMECONTACREDITO_inc    = "";
     String strTEXTOCODIGOHISTORIO_inc = "";
     String strVALORPARTIDA_inc        = ""; // separador decimal virgula
     //------------------------------
     UCalamGeral  calamgeral    = new UCalamGeral();
     UPlanoContas planodecontas = new UPlanoContas();
     UHistoricos  historicos    = new UHistoricos();
     
     //Connection = con;
     Statement stm = null;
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
     
     //---------------------- Acessando o Firebird -----------------------
     //if(conn == null)
     //try 
     //{
     //    conn = con;//SelectApp.connect();
     //  //ativarConexaoFirebirdLancamentos();
     //}  //Fim Try
     //catch(Exception ex)  //SQLException ex) //
     //{
     //  System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
     //  ex.printStackTrace();
     //}
     //--------------------------------------------------------
     //System.out.println("  >>>> Iniciando <<<<");
System.out.println("Parada 1");
     strCLAVE_inc               = strClave.trim();
     if(strCLAVE_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro                    = calamgeral.conferirNumeroInteiro(strCLAVE_inc);
     if(intErro > 0)
     {
       return intErro;
     }
System.out.println("Parada 1.1");     
     //--------------------------------------------------------
     strDataLancamWin_inc       = strDataLamcam.trim();  // formata dd.mm.aaaa
     if(strDataLancamWin_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
System.out.println("Parada 1.2 " + strDataLancamWin_inc);     
     strDataLancamWin_inc = calamgeral.ajeitarData(strDataLancamWin_inc);
System.out.println("Parada 1.3 " + strDataLancamWin_inc);     
///     intErro = calamgeral.conferirFormatoDeData(strDataLancamWin_inc);
System.out.println("Parada 1.3.1 " + intErro);     
     if(intErro > 0)
     {
       return intErro; //202
     }
System.out.println("Parada 2");
     // verificar se est� no periodo contabil
     UParamVar paramvar = new UParamVar();
     if(paramvar.bolVerificarSeDataEmPeriodo(conn, strDataLancamWin_inc) == false)
     {
       //"331 A Data est� fora do per�odo cont�bil vigente"
       intErro = 331;
       return intErro;
     }
System.out.println("Parada 3");
     //--------------------------------------------------------
     int intCodigoReduzidoDebito = 0;
     strDEBITOREDUZIDO_inc = strDebitoReduzido.trim();
     if(strDEBITOREDUZIDO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strDEBITOREDUZIDO_inc);
     if(intErro > 0)
     {
       return intErro;
     }
System.out.println("Parada 4");     
     // verificar se consta do plano de contas
     intCodigoReduzidoDebito = Integer.parseInt(strDEBITOREDUZIDO_inc);
     if(intCodigoReduzidoDebito > 0)
     {
       intErro = planodecontas.verificarSeCodigoReduzidoExiste(conn, intCodigoReduzidoDebito);
       if(intErro > 0)
       {
          return intErro; 
       }
     }
System.out.println("Parada 5");     
     //--------------------------------------------------------
     if(intCodigoReduzidoDebito > 0)
     {
       strDEBITOLONGO_inc = strDebitoLongo.trim();
       if(strDEBITOLONGO_inc.equals("") == true)
       {
         //"17. Campos em branco n�o s�o permitidos"
         intErro = 17;
         return intErro;
       }
       String strMascaraObtida = "";
       strMascaraObtida = paramvar.obterMascara(conn);
       intErro = paramvar.batimentoContraMascara(strDEBITOLONGO_inc, strMascaraObtida);
       if(intErro > 0)
       {
          return intErro; 
       }
System.out.println("Parada 6");       
       intErro = planodecontas.verificarSeCodigoContabilExiste(conn, strDEBITOLONGO_inc, intCodigoReduzidoDebito);     
       if(intErro > 0)
       {
          return intErro; 
       }
       //System.out.println("  >>>> Continuando 1 <<<<");
     }
     else
     {
       strDEBITOLONGO_inc = "*";
     }
     //--------------------------------------------------------  
     int intCodigoReduzidoCredito = 0;
     strCREDITOREDUZIDO_inc = strCreditoReduzido.trim();
     if(strCREDITOREDUZIDO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
System.out.println("Parada 7");     
     intErro = calamgeral.conferirNumeroInteiro(strCREDITOREDUZIDO_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     // verificar se consta do plano de contas
     intCodigoReduzidoCredito = Integer. parseInt(strCREDITOREDUZIDO_inc);
     if(intCodigoReduzidoCredito > 0)
     {
       intErro = planodecontas.verificarSeCodigoReduzidoExiste(conn, intCodigoReduzidoCredito);
       if(intErro > 0)
       {
          return intErro; 
       }
     } 
System.out.println("Parada 8");     
    //--------------------------------------------------------
     if(intCodigoReduzidoCredito > 0)
     {
       strCREDITOLONGO_inc        = strCreditoLongo.trim();
       if(strCREDITOLONGO_inc.equals("") == true)
       {
         //"17. Campos em branco n�o s�o permitidos"
         intErro = 17;
         return intErro;
       }
       String strMascaraObtida = "";
       strMascaraObtida = paramvar.obterMascara(conn);
       intErro = paramvar.batimentoContraMascara(strCREDITOLONGO_inc, strMascaraObtida);
       if(intErro > 0)
       {
          return intErro; 
       }
       intErro = planodecontas.verificarSeCodigoContabilExiste(conn, strCREDITOLONGO_inc, intCodigoReduzidoCredito);     
       if(intErro > 0)
       {
          return intErro; 
       }
     }
     else
     {
        strCREDITOLONGO_inc = "*";
     }
System.out.println("Parada 9");     
     //--------------------------------------------------------
     strValorDebito_inc = strValorDebito.trim(); // separador decimal ponto
     if(strValorDebito_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strValorDebito_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strValorDebito_inc);
     //System.out.println("strValorDebito_inc: |" + strValorDebito_inc + "|");
     intErro = calamgeral.conferirValorMonetario(strValorDebito_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //System.out.println("  >>>> Continuando 2 <<<<");
     //--------------------------------------------------------
     strValorCredito_inc = strValorCredito.trim(); // separador decimal ponto
     if(strValorCredito_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strValorCredito_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strValorCredito_inc);
     intErro = calamgeral.conferirValorMonetario(strValorCredito_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //--------------------------------------------------------
     strCODIGOHISTORICO_inc     = strCodigoHistorico.trim();
     if(strCODIGOHISTORICO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strCODIGOHISTORICO_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     //Verificar se c�digo do Hist�rico existe
     int intCodigoHistorico = 0;
     intCodigoHistorico = Integer. parseInt(strCODIGOHISTORICO_inc);
     if(intCodigoHistorico > 0)
     {
       intErro = historicos.verificarSeCodHistExiste(conn, intCodigoHistorico);
       if(intErro > 0)
       {
         return intErro;
       }
     }
        //System.out.println("  >>>> Continuando 3 <<<<");
     //--------------------------------------------------------
     strCOMPLEMENTO_inc = strComplemento.trim(); // duplicar aspas simples etc
     if(strCOMPLEMENTO_inc.equals("") == true)
     {
       strCOMPLEMENTO_inc = ".";
     }
     if(strCOMPLEMENTO_inc.length() > 70)
     {
       strCOMPLEMENTO_inc = strCOMPLEMENTO_inc.substring(1,70); 

     }
     strCOMPLEMENTO_inc = calamgeral.converterUmaAspaEmDuasAspas(strCOMPLEMENTO_inc);
     //--------------------------------------------------------
     strNAOPRIMEIRAFORMULA_inc  = strNaoPrimeira.trim();
     if(strNAOPRIMEIRAFORMULA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     //--------------------------------------------------------
     strNOMECONTADEBITO_inc     = strNomeContaDebito.trim();
     if(strNOMECONTADEBITO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     if(intCodigoReduzidoDebito <= 0)
     {
        strNOMECONTADEBITO_inc = "*";
     }
     //--------------------------------------------------------
     strNOMECONTACREDITO_inc    = strNomeContaCredito.trim();
     if(strNOMECONTACREDITO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     if(intCodigoReduzidoCredito <= 0)
     {
        strNOMECONTACREDITO_inc = "*";
     }
     //--------------------------------------------------------
     strTEXTOCODIGOHISTORIO_inc = strTextoCodHistorico;
     if(strTEXTOCODIGOHISTORIO_inc.equals("") == true || intCodigoHistorico <= 0)
     {
       strTEXTOCODIGOHISTORIO_inc = "-";
     }
     //--------------------------------------------------------
     strVALORPARTIDA_inc = strValorPartida.trim(); // separador decimal virgula
     if(strVALORPARTIDA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirValorMonetario(strVALORPARTIDA_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     strVALORPARTIDA_inc = calamgeral.convertPontoParaVirgulaEmValorMonetario(strVALORPARTIDA_inc);
     //--------------------------------------------------------
     strConsultaSQL = "INSERT INTO LANCAMENTOS("  
            + "clave, datalancam,debitoreduzido, debitolongo,  creditoreduzido, creditolongo,"
            + "valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula, nomecontadebito, nomecontacredito,"
            + "textocodigohistorio, valorpartida)VALUES ("
           + ""  + strCLAVE_inc               + ","
           + "'" + strDataLancamWin_inc       + "',"
           + ""  + strDEBITOREDUZIDO_inc      + ","
           + "'" + strDEBITOLONGO_inc         + "',"
           + ""  + strCREDITOREDUZIDO_inc     + ","
           + "'" + strCREDITOLONGO_inc        + "',"
           + ""  + strValorDebito_inc         + ","
           + ""  + strValorCredito_inc        + ","
           + ""  + strCODIGOHISTORICO_inc     + ","
           + "'" + strCOMPLEMENTO_inc         + "',"
           + ""  + strNAOPRIMEIRAFORMULA_inc  + ","
           + "'" + strNOMECONTADEBITO_inc     + "',"
           + "'" + strNOMECONTACREDITO_inc    + "',"
           + "'" + strTEXTOCODIGOHISTORIO_inc + "',"
           + "'" + strVALORPARTIDA_inc        + "')";
System.out.println(strConsultaSQL);
         try 
         {
           stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
//System.out.println(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2 2020) SQL Exception... 7. Erro dos Bravos");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }finally {
          if(stm != null){
            try{
                stm.close();
            } catch(Exception e){
                e.printStackTrace();
            }
        }
    }
         
         //.............................................
     return intErro;
  } //Fim incluirRegistro
  //=========================================================
   //=======***================================================================
   public int alterarUmRegistroEmLancamentos(Connection con,
       String strClave                   , //long
       String strDataLamcam              , //String
       String strDebitoReduzido          , //long
       String strDebitoLongo             , //String
       String strCreditoReduzido         , //long
       String strCreditoLongo            , //String
       String strValorDebito             , //double
       String strValorCredito            , //double
       String strCodigoHistorico         , //int
       String strComplemento             , //String
       String strNaoPrimeira             , //long
       String strNomeContaDebito         , //String
       String strNomeContaCredito        , //String
       String strTextoCodHistorico       , //String
       String strValorPartida            ,
       String strInicioDoPeriodoContabil ,
       String strFimDoPeriodoContabil  
        )      
  {
     int intErro = 0;
     int intI        = 0;
     //------------------------------
     String strCLAVE_inc               = "";
     String strDataLancamWin_inc       = "";  // formata dd.mm.aaaa
     String strDEBITOREDUZIDO_inc      = "";
     String strDEBITOLONGO_inc         = "";
     String strCREDITOREDUZIDO_inc     = "";
     String strCREDITOLONGO_inc        = "";
     String strValorDebito_inc         = ""; // separador decimal ponto
     String strValorCredito_inc        = ""; // separador decimal ponto
     String strCODIGOHISTORICO_inc     = "";
     String strCOMPLEMENTO_inc         = ""; // duplicar aspas simples 
     String strNAOPRIMEIRAFORMULA_inc  = "";
     String strNOMECONTADEBITO_inc     = "";
     String strNOMECONTACREDITO_inc    = "";
     String strTEXTOCODIGOHISTORIO_inc = "";
     String strVALORPARTIDA_inc        = ""; // separador decimal virgula
     //------------------------------
     UCalamGeral  calamgeral    = new UCalamGeral();
     UPlanoContas planodecontas = new UPlanoContas();
     UHistoricos  historicos    = new UHistoricos();
     
     //---------------------- Acessando o Firebird -----------------------
     con = null;
     //-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
		//------------------------------------
		if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
		else{System.out.println("2. (:-)= Conrexao conn NOT null");}
		//----------------------------------------------------
     Connection conn = konn; //ull;
     if(conn == null)
     try 
     {
         conn = con;//SelectApp.connect();
       //ativarConexaoFirebirdLancamentos();
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     //System.out.println("  >>>> Iniciando <<<<");

     strCLAVE_inc               = strClave.trim();
     if(strCLAVE_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro                    = calamgeral.conferirNumeroInteiro(strCLAVE_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     //--------------------------------------------------------

     strDataLancamWin_inc       = strDataLamcam.trim();  // formata dd.mm.aaaa
     if(strDataLancamWin_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }

     ///strDataLancamWin_inc = calamgeral.ajeitarData(strDataLancamWin_inc);
     //................................................
	///	ValidadorData validata = new ValidadorData();
        ///        String dataInvertida = validata.converterSqlParaBrasil(strDataLancamWin_inc);
        ///        strDataLancamWin_inc =  dataInvertida;
	///	if(dataInvertida.equals("Data inválida")){
	///		return 313;
	///	}
		//................................................................


		///boolean valida = validata.validarData(strDataLancamWin_inc);
		///if(valida == false){
	 	///	//JOptionPane.showMessageDialog(null,"Data Incálida " + strDataLancamWin_inc, "Erro",JOptionPane.PLAIN_MESSAGE);
                ///        System.out.println("Data Incálida " + strDataLancamWin_inc);
                ///        intErro = 312;
                ///        return intErro;
		///}
		//................................................... 

     ///intErro = calamgeral.conferirFormatoDeData(strDataLancamWin_inc);
     ///if(intErro > 0)
     ///{
     ///  return intErro;
     ///}
     // verificar se est� no periodo contabil
     UParamVar paramvar = new UParamVar();
     if(paramvar.bolVerificarSeDataEmPeriodo(conn, strDataLancamWin_inc) == false)
     {
       //"331 A Data est� fora do per�odo cont�bil vigente"
       intErro = 331;
       return intErro;
     }
     //--------------------------------------------------------
     int intCodigoReduzidoDebito = 0;
     strDEBITOREDUZIDO_inc = strDebitoReduzido.trim();
     if(strDEBITOREDUZIDO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strDEBITOREDUZIDO_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     // verificar se consta do plano de contas
     intCodigoReduzidoDebito = Integer.parseInt(strDEBITOREDUZIDO_inc);
     if(intCodigoReduzidoDebito > 0)
     {
       intErro = planodecontas.verificarSeCodigoReduzidoExiste(conn, intCodigoReduzidoDebito);
       if(intErro > 0)
       {
          return intErro; 
       }
     }
     //--------------------------------------------------------
     if(intCodigoReduzidoDebito > 0)
     {
       strDEBITOLONGO_inc = strDebitoLongo.trim();
       if(strDEBITOLONGO_inc.equals("") == true)
       {
         //"17. Campos em branco n�o s�o permitidos"
         intErro = 17;
         return intErro;
       }
       String strMascaraObtida = "";
       strMascaraObtida = paramvar.obterMascara(conn);
       intErro = paramvar.batimentoContraMascara(strDEBITOLONGO_inc, strMascaraObtida);
       if(intErro > 0)
       {
          return intErro; 
       }
       intErro = planodecontas.verificarSeCodigoContabilExiste(conn, strDEBITOLONGO_inc, intCodigoReduzidoDebito);     
       if(intErro > 0)
       {
          return intErro; 
       }
       //System.out.println("  >>>> Continuando 1 <<<<");
     }
     else
     {
       strDEBITOLONGO_inc = "*";
     }
     //--------------------------------------------------------  
     int intCodigoReduzidoCredito = 0;
     strCREDITOREDUZIDO_inc = strCreditoReduzido.trim();
     if(strCREDITOREDUZIDO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strCREDITOREDUZIDO_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     // verificar se consta do plano de contas
     intCodigoReduzidoCredito = Integer. parseInt(strCREDITOREDUZIDO_inc);
     if(intCodigoReduzidoCredito > 0)
     {
       intErro = planodecontas.verificarSeCodigoReduzidoExiste(conn, intCodigoReduzidoCredito);
       if(intErro > 0)
       {
          return intErro; 
       }
     } 
    //--------------------------------------------------------
     if(intCodigoReduzidoCredito > 0)
     {
       strCREDITOLONGO_inc        = strCreditoLongo.trim();
       if(strCREDITOLONGO_inc.equals("") == true)
       {
         //"17. Campos em branco n�o s�o permitidos"
         intErro = 17;
         return intErro;
       }
       String strMascaraObtida = "";
       strMascaraObtida = paramvar.obterMascara(conn);
       intErro = paramvar.batimentoContraMascara(strCREDITOLONGO_inc, strMascaraObtida);
       if(intErro > 0)
       {
          return intErro; 
       }
       intErro = planodecontas.verificarSeCodigoContabilExiste(conn, strCREDITOLONGO_inc, intCodigoReduzidoCredito);     
       if(intErro > 0)
       {
          return intErro; 
       }
     }
     else
     {
        strCREDITOLONGO_inc = "*";
     }
     //--------------------------------------------------------
     strValorDebito_inc = strValorDebito.trim(); // separador decimal ponto
     if(strValorDebito_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strValorDebito_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strValorDebito_inc);
     //System.out.println("strValorDebito_inc: |" + strValorDebito_inc + "|");
     intErro = calamgeral.conferirValorMonetario(strValorDebito_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //System.out.println("  >>>> Continuando 2 <<<<");
     //--------------------------------------------------------
     strValorCredito_inc = strValorCredito.trim(); // separador decimal ponto
     if(strValorCredito_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strValorCredito_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strValorCredito_inc);
     intErro = calamgeral.conferirValorMonetario(strValorCredito_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //--------------------------------------------------------
     strCODIGOHISTORICO_inc     = strCodigoHistorico.trim();
     if(strCODIGOHISTORICO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strCODIGOHISTORICO_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     //Verificar se c�digo do Hist�rico existe
     int intCodigoHistorico = 0;
     intCodigoHistorico = Integer. parseInt(strCODIGOHISTORICO_inc);
     if(intCodigoHistorico > 0)
     {
       intErro = historicos.verificarSeCodHistExiste(conn, intCodigoHistorico);
       if(intErro > 0)
       {
         return intErro;
       }
     }
     //System.out.println("  >>>> Continuando 3 <<<<");
     //--------------------------------------------------------
     strCOMPLEMENTO_inc = strComplemento.trim(); // duplicar aspas simples etc
     if(strCOMPLEMENTO_inc.equals("") == true)
     {
       strCOMPLEMENTO_inc = ".";
     }
     if(strCOMPLEMENTO_inc.length() > 70)
     {
       strCOMPLEMENTO_inc = strCOMPLEMENTO_inc.substring(1,70); 

     }
     strCOMPLEMENTO_inc = calamgeral.converterUmaAspaEmDuasAspas(strCOMPLEMENTO_inc);
     //--------------------------------------------------------
     strNAOPRIMEIRAFORMULA_inc  = strNaoPrimeira.trim();
     if(strNAOPRIMEIRAFORMULA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     //--------------------------------------------------------
     strNOMECONTADEBITO_inc     = strNomeContaDebito.trim();
     if(strNOMECONTADEBITO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     if(intCodigoReduzidoDebito <= 0)
     {
        strNOMECONTADEBITO_inc = "*";
     }
     //--------------------------------------------------------
     strNOMECONTACREDITO_inc    = strNomeContaCredito.trim();
     if(strNOMECONTACREDITO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     if(intCodigoReduzidoCredito <= 0)
     {
        strNOMECONTACREDITO_inc = "*";
     }
     //--------------------------------------------------------
     strTEXTOCODIGOHISTORIO_inc = strTextoCodHistorico;
     if(strTEXTOCODIGOHISTORIO_inc.equals("") == true || intCodigoHistorico <= 0)
     {
       strTEXTOCODIGOHISTORIO_inc = "-";
     }
     //--------------------------------------------------------
     strVALORPARTIDA_inc = strValorPartida.trim(); // separador decimal virgula
     if(strVALORPARTIDA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirValorMonetario(strVALORPARTIDA_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     strVALORPARTIDA_inc = calamgeral.convertPontoParaVirgulaEmValorMonetario(strVALORPARTIDA_inc);
     //--------------------------------------------------------
     strConsultaSQL = "UPDATE LANCAMENTOS SET "              
           //+ " CLAVE               = "  + strCLAVE_inc           + ","
           + " DATALANCAM          = '" + strDataLancamWin_inc       + "',"
           + " DEBITOREDUZIDO      = "  + strDEBITOREDUZIDO_inc      + ","
           + " DEBITOLONGO         = '" + strDEBITOLONGO_inc         + "',"
           + " CREDITOREDUZIDO     = "  + strCREDITOREDUZIDO_inc     + ","
           + " CREDITOLONGO        = '" + strCREDITOLONGO_inc        + "',"
           + " VALORDEBITO         = "  + strValorDebito_inc         + ","
           + " VALORCREDITO        = "  + strValorCredito_inc        + ","
           + " CODIGOHISTORICO     = "  + strCODIGOHISTORICO_inc     + ","
           + " COMPLEMENTO         = '" + strCOMPLEMENTO_inc         + "',"
           + " NAOPRIMEIRAFORMULA  = "  + strNAOPRIMEIRAFORMULA_inc  + ","
           + " NOMECONTADEBITO     = '" + strNOMECONTADEBITO_inc     + "',"
           + " NOMECONTACREDITO    = '" + strNOMECONTACREDITO_inc    + "',"
           + " TEXTOCODIGOHISTORIO = '" + strTEXTOCODIGOHISTORIO_inc + "',"
           + " VALORPARTIDA        = '" + strVALORPARTIDA_inc        + "'" 
           + " WHERE CLAVE = " + strCLAVE_inc;


         //System.out.println(strConsultaSQL);
         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }
         //.............................................
     return intErro;
  } //Fim alterarUmRegistroEmLancamentos
  //=========================================================
  //------------------- excluir um Registro da Tabela Auxiliar ------------
   public int excluirUmRegistroDaTabelaLancamentos(Connection con, String strClave)
   {
     int intErro = 0;
     Connection conn = null;
     //===================== Acessando o Firebird ==============================
     try
     {

       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
             conn = con;//SelectApp.connect();
            //ConectarFirebird fireBird  = new ConectarFirebird();
            //conn = fireBird.abrirBD();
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
         //System.out.println("8 conn diferente de null");
       }  //fim if..else
       //......................................................
       strConsultaSQL = "DELETE FROM Lancamentos WHERE CLAVE = " + strClave;
       Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       int intUpdateCount = stm.executeUpdate(strConsultaSQL);

       System.out.println(" >>>>>>>>>>> Executou DELETE de um Registro FROM LancamAux >>>>>>>>>>>");
       //.............................................

     }  //Fim Try

     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

     return (intErro);


   }  //Fim excluirUmRegistro 

   //----------------------- excluirVariosRegistros SQL------------------------------
   public int  excluirVariosRegistrosDaTabelaLancamentosSQL(Connection con, String strSQLConsulta)   
   {
     int intErro = 0;
     Connection conn = null;
     //===================== Acessando o Firebird ==============================
     try
     {

       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
            conn = con;//SelectApp.connect();
            //ConectarFirebird fireBird  = new ConectarFirebird();
            //conn = fireBird.abrirBD();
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
         //System.out.println("9 conn diferente de null");
       }  //fim if..else
       //......................................................
       strConsultaSQL = strSQLConsulta; //"DELETE FROM Lancamentos WHERE CLAVE = " + strClave;
       Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       int intUpdateCount = stm.executeUpdate(strConsultaSQL);

       System.out.println(" >>>>>>>>>>> Executou DELETE de um Registro FROM Lancamentos >>>>>>>>>>>");
       //.............................................

     }  //Fim Try

     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

     return (intErro);

   } //Fim excluirVariosRegistros
   //------------------------------------------------------------------------------

   //======= 1 =========== Por CNPF ===============================================
   public  int    excluirUmLancamentoMultiploDeLancamentos(Connection con, String strNPF)
   {
     int intErro = 0;

     //===================== Acessando o Firebird ==============================
     try
     {

       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
 //           ConectarFirebird fireBird  = new ConectarFirebird();
            conn = con;//fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
            }
            else
            {
              System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
            }
            new UPlanoContas();      //conn); 20220503
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
   
       } 
       else
       {
         //System.out.println("10 conn diferente de null");
       }  //fim if..else
       //......................................................
       strConsultaSQL = "DELETE FROM Lancamentos WHERE NAOPRIMEIRAFORMULA = " + strNPF;
       Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       int intUpdateCount = stm.executeUpdate(strConsultaSQL);

       System.out.println(" >>>>>>>>>>> Executou DELETE FROM Lancamentos WHERE NAOPRIMEIRAFORMULA = >>>>>>>>>>>");
       //.............................................

     }  //Fim Try

     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

     return (intErro);

   }  //Fim 1 excluirUmLancamentoMultiploDeLancamentos

   //---- 2 ----------- excluirUmLancamentoMultiploDeLancamentos --------------
   public  int    excluirUmLancamentoMultiploDeLancamentos(Connection con, long lngCodigoInicial, long lngCodigoFinal) 
   {
     int intErro = 0;
     Connection conn = null;
     //===================== Acessando o Firebird ==============================
     try
     {

       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
             conn = con;//SelectApp.connect();
            //ConectarFirebird fireBird  = new ConectarFirebird();
            //conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
            }
            else
            {
              System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
            }
            new UPlanoContas();      //conn);    220503
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
   
       } 
       else
       {
         //System.out.println("11 conn diferente de null");
       }  //fim if..else
       //......................................................
       strConsultaSQL = "DELETE FROM Lancamentos WHERE NAOPRIMEIRAFORMULA = 0  and clave >= " + Long.toString(lngCodigoInicial) + " and clave <= " + Long.toString(lngCodigoFinal);  

       Statement stm = conn.createStatement(); 
       int intUpdateCount = stm.executeUpdate(strConsultaSQL);

       System.out.println(" >>>>>>>>>>> Executou DELETE FROM Lancamentos WHERE NAOPRIMEIRAFORMULA = 0 and >>>>>>>>>>>");
       //.............................................

     }  //Fim Try

     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

     return (intErro);

   } //Fim 2 ExcluirUmLancamentoMultiplo
   //====================================================================================

   //------------------------------ alterarUmCampoDeUmRegistro -------------------------
   public  int    alterarUmCampoDeUmRegistro(Connection con, 
              String   strClave, 
              String   strCampo, 
              String   strNovoConteudo,
              boolean  bolComAspasSimples)
   {
     int intErro = 0;
     int intI        = 0;
     //------------------------------
     String strCLAVE_inc               = "";
     String strDataLancamWin_inc       = "";  // formata dd.mm.aaaa
     String strDEBITOREDUZIDO_inc      = "";
     String strDEBITOLONGO_inc         = "";
     String strCREDITOREDUZIDO_inc     = "";
     String strCREDITOLONGO_inc        = "";
     String strValorDebito_inc         = ""; // separador decimal ponto
     String strValorCredito_inc        = ""; // separador decimal ponto
     String strCODIGOHISTORICO_inc     = "";
     String strCOMPLEMENTO_inc         = ""; // duplicar aspas simples 
     String strNAOPRIMEIRAFORMULA_inc  = "";
     String strNOMECONTADEBITO_inc     = "";
     String strNOMECONTACREDITO_inc    = "";
     String strTEXTOCODIGOHISTORIO_inc = "";
     String strVALORPARTIDA_inc        = ""; // separador decimal virgula
     //------------------------------
     UCalamGeral  calamgeral    = new UCalamGeral();
     UPlanoContas planodecontas = new UPlanoContas();
     UHistoricos  historicos    = new UHistoricos();
     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     try 
     {
//       ativarConexaoFirebirdLancamentos();
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
/*
     strCLAVE_inc               = strClave.trim();
     if(strCLAVE_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro                    = calamgeral.conferirNumeroInteiro(strCLAVE_inc);
     if(intErro > 0)
     {
       return intErro;
     }
/*     //--------------------------------------------------------
     strDataLancamWin_inc       = strDataLamcam.trim();  // formata dd.mm.aaaa
     if(strDataLancamWin_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strDataLancamWin_inc = calamgeral.ajeitarData(strDataLancamWin_inc);
     intErro = calamgeral.conferirFormatoDeData(strDataLancamWin_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     // verificar se est� no periodo contabil
     UParamVar paramvar = new UParamVar();
     if(paramvar.bolVerificarSeDataEmPeriodo(conn, strDataLancamWin_inc) == false)
     {
       //"331 A Data est� fora do per�odo cont�bil vigente"
       intErro = 331;
       return intErro;
     }
     //--------------------------------------------------------
     int intCodigoReduzidoDebito = 0;
     strDEBITOREDUZIDO_inc = strDebitoReduzido.trim();
     if(strDEBITOREDUZIDO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strDEBITOREDUZIDO_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     // verificar se consta do plano de contas
     intCodigoReduzidoDebito = Integer.parseInt(strDEBITOREDUZIDO_inc);
     if(intCodigoReduzidoDebito > 0)
     {
       intErro = planodecontas.verificarSeCodigoReduzidoExiste(conn, intCodigoReduzidoDebito);
       if(intErro > 0)
       {
          return intErro; 
       }
     }
     //--------------------------------------------------------
     if(intCodigoReduzidoDebito > 0)
     {
       strDEBITOLONGO_inc = strDebitoLongo.trim();
       if(strDEBITOLONGO_inc.equals("") == true)
       {
         //"17. Campos em branco n�o s�o permitidos"
         intErro = 17;
         return intErro;
       }
       String strMascaraObtida = "";
       strMascaraObtida = paramvar.obterMascara(conn);
       intErro = paramvar.batimentoContraMascara(strDEBITOLONGO_inc, strMascaraObtida);
       if(intErro > 0)
       {
          return intErro; 
       }
       intErro = planodecontas.verificarSeCodigoContabilExiste(conn, strDEBITOLONGO_inc, intCodigoReduzidoDebito);     
       if(intErro > 0)
       {
          return intErro; 
       }
       //System.out.println("  >>>> Continuando 1 <<<<");
     }
     else
     {
       strDEBITOLONGO_inc = "*";
     }
     //--------------------------------------------------------  
     int intCodigoReduzidoCredito = 0;
     strCREDITOREDUZIDO_inc = strCreditoReduzido.trim();
     if(strCREDITOREDUZIDO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strCREDITOREDUZIDO_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     // verificar se consta do plano de contas
     intCodigoReduzidoCredito = Integer. parseInt(strCREDITOREDUZIDO_inc);
     if(intCodigoReduzidoCredito > 0)
     {
       intErro = planodecontas.verificarSeCodigoReduzidoExiste(conn, intCodigoReduzidoCredito);
       if(intErro > 0)
       {
          return intErro; 
       }
     } 
    //--------------------------------------------------------
     if(intCodigoReduzidoCredito > 0)
     {
       strCREDITOLONGO_inc        = strCreditoLongo.trim();
       if(strCREDITOLONGO_inc.equals("") == true)
       {
         //"17. Campos em branco n�o s�o permitidos"
         intErro = 17;
         return intErro;
       }
       String strMascaraObtida = "";
       strMascaraObtida = paramvar.obterMascara(conn);
       intErro = paramvar.batimentoContraMascara(strCREDITOLONGO_inc, strMascaraObtida);
       if(intErro > 0)
       {
          return intErro; 
       }
       intErro = planodecontas.verificarSeCodigoContabilExiste(conn, strCREDITOLONGO_inc, intCodigoReduzidoCredito);     
       if(intErro > 0)
       {
          return intErro; 
       }
     }
     else
     {
        strCREDITOLONGO_inc = "*";
     }
     //--------------------------------------------------------
     strValorDebito_inc = strValorDebito.trim(); // separador decimal ponto
     if(strValorDebito_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strValorDebito_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strValorDebito_inc);
     //System.out.println("strValorDebito_inc: |" + strValorDebito_inc + "|");
     intErro = calamgeral.conferirValorMonetario(strValorDebito_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //System.out.println("  >>>> Continuando 2 <<<<");
     //--------------------------------------------------------
     strValorCredito_inc = strValorCredito.trim(); // separador decimal ponto
     if(strValorCredito_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strValorCredito_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strValorCredito_inc);
     intErro = calamgeral.conferirValorMonetario(strValorCredito_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //--------------------------------------------------------
     strCODIGOHISTORICO_inc     = strCodigoHistorico.trim();
     if(strCODIGOHISTORICO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strCODIGOHISTORICO_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     //Verificar se c�digo do Hist�rico existe
     int intCodigoHistorico = 0;
     intCodigoHistorico = Integer. parseInt(strCODIGOHISTORICO_inc);
     if(intCodigoHistorico > 0)
     {
       intErro = historicos.verificarSeCodHistExiste(conn, intCodigoHistorico);
       if(intErro > 0)
       {
         return intErro;
       }
     }
     //System.out.println("  >>>> Continuando 3 <<<<");
     //--------------------------------------------------------
     strCOMPLEMENTO_inc = strComplemento.trim(); // duplicar aspas simples etc
     if(strCOMPLEMENTO_inc.equals("") == true)
     {
       strCOMPLEMENTO_inc = ".";
     }
     if(strCOMPLEMENTO_inc.length() > 70)
     {
       strCOMPLEMENTO_inc = strCOMPLEMENTO_inc.substring(1,70); 

     }
     strCOMPLEMENTO_inc = calamgeral.converterUmaAspaEmDuasAspas(strCOMPLEMENTO_inc);
     //--------------------------------------------------------
     strNAOPRIMEIRAFORMULA_inc  = strNaoPrimeira.trim();
     if(strNAOPRIMEIRAFORMULA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     //--------------------------------------------------------
     strNOMECONTADEBITO_inc     = strNomeContaDebito.trim();
     if(strNOMECONTADEBITO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     if(intCodigoReduzidoDebito <= 0)
     {
        strNOMECONTADEBITO_inc = "*";
     }
     //--------------------------------------------------------
     strNOMECONTACREDITO_inc    = strNomeContaCredito.trim();
     if(strNOMECONTACREDITO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     if(intCodigoReduzidoCredito <= 0)
     {
        strNOMECONTACREDITO_inc = "*";
     }
     //--------------------------------------------------------
     strTEXTOCODIGOHISTORIO_inc = strTextoCodHistorico;
     if(strTEXTOCODIGOHISTORIO_inc.equals("") == true || intCodigoHistorico <= 0)
     {
       strTEXTOCODIGOHISTORIO_inc = "-";
     }
     //--------------------------------------------------------
     strVALORPARTIDA_inc = strValorPartida.trim(); // separador decimal virgula
     if(strVALORPARTIDA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirValorMonetario(strVALORPARTIDA_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     strVALORPARTIDA_inc = calamgeral.convertPontoParaVirgulaEmValorMonetario(strVALORPARTIDA_inc);

     //--------------------------------------------------------
     strConsultaSQL = "INSERT INTO LANCAMAUX VALUES ("
           + ""  + strCLAVE_inc               + ","
           + "'" + strDataLancamWin_inc       + "',"
           + ""  + strDEBITOREDUZIDO_inc      + ","
           + "'" + strDEBITOLONGO_inc         + "',"
           + ""  + strCREDITOREDUZIDO_inc     + ","
           + "'" + strCREDITOLONGO_inc        + "',"
           + ""  + strValorDebito_inc         + ","
           + ""  + strValorCredito_inc        + ","
           + ""  + strCODIGOHISTORICO_inc     + ","
           + "'" + strCOMPLEMENTO_inc         + "',"
           + ""  + strNAOPRIMEIRAFORMULA_inc  + ","
           + "'" + strNOMECONTADEBITO_inc     + "',"
           + "'" + strNOMECONTACREDITO_inc    + "',"
           + "'" + strTEXTOCODIGOHISTORIO_inc + "',"
           + "'" + strVALORPARTIDA_inc        + "')";
         //System.out.println(strConsultaSQL);


*/

    if(bolComAspasSimples == true)
    {
      strConsultaSQL = "UPDATE LANCAMENTOS SET " + strCampo + " = '" + strNovoConteudo + "' WHERE CLAVE = " + strClave; 
    }
    else
    { 
      strConsultaSQL = "UPDATE LANCAMAMENTOS SET " + strCampo + " = " + strNovoConteudo + " WHERE CLAVE = " + strClave; 
    }
         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);

         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }
         //.............................................
      return intErro;
   }  //Fim alterarUmCampoDeUmRegistro
   //=======================================================
   //alterarUmCampoDeTodosRegistros
   public  int  alterarUmCampoDeTodosRegistros(Connection con, 
              String   strCampoWhere, 
              String   strConteudoCampoWhere, 
              String   strCampoQueSeraAlterado, 
              String   strNovoConteudo,
              boolean  bolComAspasSimplesConteudoWhere,
              boolean  bolComAspasSimplesNovoConteudo)
   {
     int intErro = 0;
     int intI        = 0;
     //------------------------------
     String strCLAVE_inc               = "";
     String strDataLancamWin_inc       = "";  // formata dd.mm.aaaa
     String strDEBITOREDUZIDO_inc      = "";
     String strDEBITOLONGO_inc         = "";
     String strCREDITOREDUZIDO_inc     = "";
     String strCREDITOLONGO_inc        = "";
     String strValorDebito_inc         = ""; // separador decimal ponto
     String strValorCredito_inc        = ""; // separador decimal ponto
     String strCODIGOHISTORICO_inc     = "";
     String strCOMPLEMENTO_inc         = ""; // duplicar aspas simples 
     String strNAOPRIMEIRAFORMULA_inc  = "";
     String strNOMECONTADEBITO_inc     = "";
     String strNOMECONTACREDITO_inc    = "";
     String strTEXTOCODIGOHISTORIO_inc = "";
     String strVALORPARTIDA_inc        = ""; // separador decimal virgula
     //------------------------------
     UCalamGeral  calamgeral    = new UCalamGeral();
     UPlanoContas planodecontas = new UPlanoContas();
     UHistoricos  historicos    = new UHistoricos();
     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     try 
     {
//       ativarConexaoFirebirdLancamentos();
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
/*
     strCLAVE_inc               = strClave.trim();
     if(strCLAVE_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro                    = calamgeral.conferirNumeroInteiro(strCLAVE_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     //--------------------------------------------------------
     strDataLancamWin_inc       = strDataLamcam.trim();  // formata dd.mm.aaaa
     if(strDataLancamWin_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strDataLancamWin_inc = calamgeral.ajeitarData(strDataLancamWin_inc);
     intErro = calamgeral.conferirFormatoDeData(strDataLancamWin_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     // verificar se est� no periodo contabil
     UParamVar paramvar = new UParamVar();
     if(paramvar.bolVerificarSeDataEmPeriodo(conn, strDataLancamWin_inc) == false)
     {
       //"331 A Data est� fora do per�odo cont�bil vigente"
       intErro = 331;
       return intErro;
     }
     //--------------------------------------------------------
     int intCodigoReduzidoDebito = 0;
     strDEBITOREDUZIDO_inc = strDebitoReduzido.trim();
     if(strDEBITOREDUZIDO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strDEBITOREDUZIDO_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     // verificar se consta do plano de contas
     intCodigoReduzidoDebito = Integer.parseInt(strDEBITOREDUZIDO_inc);
     if(intCodigoReduzidoDebito > 0)
     {
       intErro = planodecontas.verificarSeCodigoReduzidoExiste(conn, intCodigoReduzidoDebito);
       if(intErro > 0)
       {
          return intErro; 
       }
     }
     //--------------------------------------------------------
     if(intCodigoReduzidoDebito > 0)
     {
       strDEBITOLONGO_inc = strDebitoLongo.trim();
       if(strDEBITOLONGO_inc.equals("") == true)
       {
         //"17. Campos em branco n�o s�o permitidos"
         intErro = 17;
         return intErro;
       }
       String strMascaraObtida = "";
       strMascaraObtida = paramvar.obterMascara(conn);
       intErro = paramvar.batimentoContraMascara(strDEBITOLONGO_inc, strMascaraObtida);
       if(intErro > 0)
       {
          return intErro; 
       }
       intErro = planodecontas.verificarSeCodigoContabilExiste(conn, strDEBITOLONGO_inc, intCodigoReduzidoDebito);     
       if(intErro > 0)
       {
          return intErro; 
       }
       //System.out.println("  >>>> Continuando 1 <<<<");
     }
     else
     {
       strDEBITOLONGO_inc = "*";
     }
     //--------------------------------------------------------  
     int intCodigoReduzidoCredito = 0;
     strCREDITOREDUZIDO_inc = strCreditoReduzido.trim();
     if(strCREDITOREDUZIDO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strCREDITOREDUZIDO_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     // verificar se consta do plano de contas
     intCodigoReduzidoCredito = Integer. parseInt(strCREDITOREDUZIDO_inc);
     if(intCodigoReduzidoCredito > 0)
     {
       intErro = planodecontas.verificarSeCodigoReduzidoExiste(conn, intCodigoReduzidoCredito);
       if(intErro > 0)
       {
          return intErro; 
       }
     } 
    //--------------------------------------------------------
     if(intCodigoReduzidoCredito > 0)
     {
       strCREDITOLONGO_inc        = strCreditoLongo.trim();
       if(strCREDITOLONGO_inc.equals("") == true)
       {
         //"17. Campos em branco n�o s�o permitidos"
         intErro = 17;
         return intErro;
       }
       String strMascaraObtida = "";
       strMascaraObtida = paramvar.obterMascara(conn);
       intErro = paramvar.batimentoContraMascara(strCREDITOLONGO_inc, strMascaraObtida);
       if(intErro > 0)
       {
          return intErro; 
       }
       intErro = planodecontas.verificarSeCodigoContabilExiste(conn, strCREDITOLONGO_inc, intCodigoReduzidoCredito);     
       if(intErro > 0)
       {
          return intErro; 
       }
     }
     else
     {
        strCREDITOLONGO_inc = "*";
     }
     //--------------------------------------------------------
     strValorDebito_inc = strValorDebito.trim(); // separador decimal ponto
     if(strValorDebito_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strValorDebito_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strValorDebito_inc);
     //System.out.println("strValorDebito_inc: |" + strValorDebito_inc + "|");
     intErro = calamgeral.conferirValorMonetario(strValorDebito_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //System.out.println("  >>>> Continuando 2 <<<<");
     //--------------------------------------------------------
     strValorCredito_inc = strValorCredito.trim(); // separador decimal ponto
     if(strValorCredito_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strValorCredito_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strValorCredito_inc);
     intErro = calamgeral.conferirValorMonetario(strValorCredito_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //--------------------------------------------------------
     strCODIGOHISTORICO_inc     = strCodigoHistorico.trim();
     if(strCODIGOHISTORICO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strCODIGOHISTORICO_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     //Verificar se c�digo do Hist�rico existe
     int intCodigoHistorico = 0;
     intCodigoHistorico = Integer. parseInt(strCODIGOHISTORICO_inc);
     if(intCodigoHistorico > 0)
     {
       intErro = historicos.verificarSeCodHistExiste(conn, intCodigoHistorico);
       if(intErro > 0)
       {
         return intErro;
       }
     }
     //System.out.println("  >>>> Continuando 3 <<<<");
     //--------------------------------------------------------
     strCOMPLEMENTO_inc = strComplemento.trim(); // duplicar aspas simples etc
     if(strCOMPLEMENTO_inc.equals("") == true)
     {
       strCOMPLEMENTO_inc = ".";
     }
     if(strCOMPLEMENTO_inc.length() > 70)
     {
       strCOMPLEMENTO_inc = strCOMPLEMENTO_inc.substring(1,70); 

     }
     strCOMPLEMENTO_inc = calamgeral.converterUmaAspaEmDuasAspas(strCOMPLEMENTO_inc);
     //--------------------------------------------------------
     strNAOPRIMEIRAFORMULA_inc  = strNaoPrimeira.trim();
     if(strNAOPRIMEIRAFORMULA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     //--------------------------------------------------------
     strNOMECONTADEBITO_inc     = strNomeContaDebito.trim();
     if(strNOMECONTADEBITO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     if(intCodigoReduzidoDebito <= 0)
     {
        strNOMECONTADEBITO_inc = "*";
     }
     //--------------------------------------------------------
     strNOMECONTACREDITO_inc    = strNomeContaCredito.trim();
     if(strNOMECONTACREDITO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     if(intCodigoReduzidoCredito <= 0)
     {
        strNOMECONTACREDITO_inc = "*";
     }
     //--------------------------------------------------------
     strTEXTOCODIGOHISTORIO_inc = strTextoCodHistorico;
     if(strTEXTOCODIGOHISTORIO_inc.equals("") == true || intCodigoHistorico <= 0)
     {
       strTEXTOCODIGOHISTORIO_inc = "-";
     }
     //--------------------------------------------------------
     strVALORPARTIDA_inc = strValorPartida.trim(); // separador decimal virgula
     if(strVALORPARTIDA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirValorMonetario(strVALORPARTIDA_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     strVALORPARTIDA_inc = calamgeral.convertPontoParaVirgulaEmValorMonetario(strVALORPARTIDA_inc);

     //--------------------------------------------------------
     strConsultaSQL = "INSERT INTO LANCAMAUX VALUES ("
           + ""  + strCLAVE_inc               + ","
           + "'" + strDataLancamWin_inc       + "',"
           + ""  + strDEBITOREDUZIDO_inc      + ","
           + "'" + strDEBITOLONGO_inc         + "',"
           + ""  + strCREDITOREDUZIDO_inc     + ","
           + "'" + strCREDITOLONGO_inc        + "',"
           + ""  + strValorDebito_inc         + ","
           + ""  + strValorCredito_inc        + ","
           + ""  + strCODIGOHISTORICO_inc     + ","
           + "'" + strCOMPLEMENTO_inc         + "',"
           + ""  + strNAOPRIMEIRAFORMULA_inc  + ","
           + "'" + strNOMECONTADEBITO_inc     + "',"
           + "'" + strNOMECONTACREDITO_inc    + "',"
           + "'" + strTEXTOCODIGOHISTORIO_inc + "',"
           + "'" + strVALORPARTIDA_inc        + "')";
         //System.out.println(strConsultaSQL);



alterarUmCampoDeTodosRegistros(Connection con, 
              String   strCampoWhere, 
              String   strConteudoCampoWhere, 
              String   strCampoQueSeraAlterado, 
              String   strNovoConteudo,
              boolean  bolComAspasSimplesConteudoWhere,
              boolean  bolComAspasSimplesNovoConteudo)


// 11  verdadeiro, verdadeiro
   "UPDATE LANCAMENTOS SET " + strCampoQueSeraAlterado + " = '" + strNovoConteudo + 
          "' WHERE " + strCampoWhere " = '" + strConteudoCampoWhere + "'"; 

// 12  verdadeiro, falso 
   "UPDATE LANCAMENTOS SET " + strCampo + " = " + strNovoConteudo + 
          " WHERE " + strCampoWhere " = '" + strConteudoCampoWhere + "'"; 

// 21 falso, verdadeiro
   "UPDATE LANCAMENTOS SET " + strCampo + " = '" + strNovoConteudo + 
          "' WHERE " + strCampoWhere " = " + strConteudoCampoWhere + ""; 
// 22 falso, falso
   "UPDATE LANCAMENTOS SET " + strCampo + " = " + strNovoConteudo + 
          " WHERE " + strCampoWhere " = " + strConteudoCampoWhere + ""; 

*/


   //.........................................................................
   if(bolComAspasSimplesConteudoWhere == true)     
   {
      if(bolComAspasSimplesNovoConteudo == true)  //11
      {
        strConsultaSQL = "UPDATE LANCAMENTOS SET " + strCampoQueSeraAlterado + " = '" + strNovoConteudo + 
          "' WHERE " + strCampoWhere + " = '" + strConteudoCampoWhere + "'"; 
      }
      else                                        //12
      { 
         strConsultaSQL = "UPDATE LANCAMENTOS SET " + strCampoQueSeraAlterado + " = " + strNovoConteudo + 
          " WHERE " + strCampoWhere + " = '" + strConteudoCampoWhere + "'"; 
      }
    }
    else
    {
      if(bolComAspasSimplesNovoConteudo == true)  //21 
      {
        strConsultaSQL = "UPDATE LANCAMENTOS SET " + strCampoQueSeraAlterado + " = '" + strNovoConteudo + 
          "' WHERE " + strCampoWhere + " = " + strConteudoCampoWhere + "";  
      }
      else                                        //22
      { 
        strConsultaSQL = "UPDATE LANCAMENTOS SET " + strCampoQueSeraAlterado + " = " + strNovoConteudo + 
          " WHERE " + strCampoWhere + " = " + strConteudoCampoWhere + ""; 
      }
   }
   //..........................................................................

         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);

         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }
         //.............................................
      return intErro;
   }  //Fim alterarUmCampoDeTodosRegistros 

   //======================== verificarSeTemLancamentoComDadaConta ==============
   public boolean verificarSeTemLancamentoComDadaConta(String strCodigoContabil) ////Connection con, 
   {
      long lngContagem      = 0;
      String strConsultaSQL = "";
      boolean bolConstaDeLancamentos = true;
      strCodigoContabil = strCodigoContabil.trim();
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

     //conn = con;
     //Connection conn = null;
     //if(conn == null)
     //{
     //    conn = con;//SelectApp.connect();
     //    //ativarConexaoFirebirdLancamentos();
     //}
     try
     {
        strConsultaSQL = "select count(*)  as contagem from lancamentos where debitolongo = '" + strCodigoContabil + "' or creditolongo = '" + strCodigoContabil + "'";
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
        rs.next(); 
        lngContagem = rs.getLong("CONTAGEM");
     }
     catch(SQLException e)
     {
        System.out.println("(4) SQL Exception... Erro dos Bravos no PlanoDeContas -- ULancamentos obterClaveMaximaDaTabelaLancamentos con");
        e.printStackTrace();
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
     if(lngContagem > 0 || lngContagem < 0)
     {
        bolConstaDeLancamentos = true;
     }
     else
     {
        bolConstaDeLancamentos = false;
     }

     return bolConstaDeLancamentos;

   } //Fim verificarSeTemLancamentoComDadaConta

  //============== batimentoValorPartidaContraDebOuCred ===================
  public  String batimentoValorPartidaContraDebOuCred(Connection con)
  {
     String strErro = "";
     conn = con;
     Connection conn = null;
     FileOutputStream fout;

     //---------------------- Abrir arquivo de saida ---------------------     
     try
     {
       fout = new FileOutputStream("Conferencia.txt");
     }
     catch(FileNotFoundException e)
     {
       //"429 Erro ao abrir o arquivo de erros Conferencia.txt"
       strErro = "-428";
       return(strErro);
     }
     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     try 
     {
         conn = con;//SelectApp.connect();
       //ativarConexaoFirebirdLancamentos();
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
     String strDataLancamJava  = "";
     String strDataLancamWin   = "";
     String strDataJavaInicio  = "";
     String strValorDebitoVg   = "";
     String strValorCreditoVg  = "";
  
    int intCaractereExportar = 0;
    String strValorPartida = "";
    String ansValorPartida = "";
    double curValorPartida = 0;
    double curValorDebito  = 0;
    double curValorCredito = 0;
 
    UCalamGeral CalamGeral = new UCalamGeral();
    String strRichTextBox1  = "";
    String vbCrLf = "\n";
    //......................................................
    try
    {
       UCalamGeral calamgeral = new UCalamGeral();
       strConsultaSQL = "select * from lancamentos order by clave";

       Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL);

       strRichTextBox1 = ""; 

       while (rs.next())
       {
         strRichTextBox1 = "";
         strDataLancamJava = rs.getString("DATALANCAM").trim();  //strDATALANCAM; //datPeriodoContabilInicio;
         strDataLancamWin  = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancamJava,"/");

         strValorDebitoVg  = rs.getString("VALORDEBITO").trim(); //         + "^" +
         strValorDebitoVg  = calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorDebitoVg);

         strValorCreditoVg = rs.getString("VALORCREDITO").trim(); //       + "^" +
         strValorCreditoVg = CalamGeral.convertPontoParaVirgulaEmValorMonetario(strValorCreditoVg);


         strValorPartida = "";
         strValorPartida = rs.getString("VALORPARTIDA").trim() ; //DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('valorpartida').AsString; //.Recordset!valorpartida
         strValorPartida = calamgeral.converterVirgulaParaPontoEmValorMonetario(strValorPartida);
         curValorPartida = Double.parseDouble(strValorPartida); 
 
         curValorDebito  =  rs.getDouble("VALORDEBITO") ; //DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('valordebito').AsCurrency; //Adodc1.Recordset!valordebito
         curValorCredito =  rs.getDouble("VALORCREDITO") ; //DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('valorcredito').AsCurrency; //Adodc1.Recordset!valorcredito

        //......................................................
        if( rs.getLong("DEBITOREDUZIDO") > 0 )
        {    // D>0
          if(rs.getLong("CREDITOREDUZIDO") > 0 )
          {   // C>0
            if (curValorPartida != curValorDebito && curValorPartida != curValorCredito) 
            { //begin    //D<>X e C<>X
              strRichTextBox1 = strRichTextBox1 + "Erro na Clave "
              + rs.getString("CLAVE").trim()    //IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger)
              + " Debito e Credito " + Double.toString(curValorPartida) + " "
              + Double.toString(curValorDebito) + " " + Double.toString(curValorCredito) + vbCrLf;
          } 
          else
          {   // Ou D<>X ou C<>X
            if (curValorPartida != curValorDebito) 
            {  //D<>X
              strRichTextBox1 = strRichTextBox1 + "Erro na Clave "
              + rs.getString("CLAVE").trim()    //IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger)
              + " Debito " + " Debito e Credito " + Double.toString(curValorPartida) + ' '
              + Double.toString(curValorDebito) + " " + Double.toString(curValorCredito)  + vbCrLf;
            }
            else
            {  //C<>X
              if( curValorPartida != curValorCredito )
              { //begin
                strRichTextBox1 = strRichTextBox1 + "Erro na Clave "
                + rs.getString("CLAVE").trim()  //IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger)
                + " Credito" + " Debito e Credito " + Double.toString(curValorPartida) + " "
                + Double.toString(curValorDebito) + " " + Double.toString(curValorCredito)  + vbCrLf;
              }
            } 
          } 
          if(rs.getLong("NAOPRIMEIRAFORMULA") > 0 )
          { 
            strRichTextBox1 = strRichTextBox1 + "Erro na Clave "
            + rs.getString("CLAVE").trim() //IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger )
            + " CodigoNaoPrimeiraFormula teria que ser igual a zero"
            + " " + Double.toString(curValorDebito) + " " + Double.toString(curValorCredito)  + vbCrLf;
          }  //If
        } //End
        else //D>0 C=0 Credito reduzido = 0
        { 
             if( curValorPartida != curValorDebito)
             {
               strRichTextBox1 = strRichTextBox1 + "Erro na Clave "
               + rs.getString("CLAVE").trim() //IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger)
               + " Debito" + " Debito e Credito " + Double.toString(curValorPartida)
               + " " + Double.toString(curValorDebito) + " " + Double.toString(curValorCredito)  + vbCrLf;
             } //If
             if (rs.getLong("NAOPRIMEIRAFORMULA") == 0 )  //DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('naoprimeiraformula').AsInteger = 0 )
             {
               strRichTextBox1 = strRichTextBox1 + "Erro na Clave "
               + rs.getString("CLAVE").trim() //IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger)
               + " Partida Multipla orf� - CNPF teria que ser maior que zero "
               + " " + Double.toString(curValorDebito) + " " + Double.toString(curValorCredito)  + vbCrLf;
             }//If
           } //Fim D>0 C=0
          } //Fim D>0
         else //Debito reduzido = 0
         { //D=0
          if(rs.getDouble("VALORCREDITO") > 0)    //DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('creditoreduzido').AsInteger > 0)
          { //D=0 C>0
             if( curValorPartida != curValorCredito)
             { 
               strRichTextBox1 = strRichTextBox1 + "Erro na Clave "
               + rs.getString("CLAVE").trim() //IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger)
               + " Credito" + " Debito e Credito " + Double.toString(curValorPartida)
               + " " + Double.toString(curValorDebito) + " " + Double.toString(curValorCredito)  + vbCrLf;
             } //If
             if(rs.getLong("NAOPRIMEIRAFORMULA") == 0)   //DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('naoprimeiraformula').AsInteger = 0 )
             { 
               strRichTextBox1 = strRichTextBox1 + "Erro na Clave "
               + rs.getString("CLAVE").trim() //IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger)
               + " Partida Multipla orf� - CNPF teria que ser maior que zero" + " "
               + Double.toString(curValorDebito) + " " + Double.toString(curValorCredito)  + vbCrLf;
             }
         } // If
          else
          { //D=0 C=0
            strRichTextBox1 = strRichTextBox1 + "Erro na Clave "
               + rs.getString("CLAVE").trim() //IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger)
               + " D�bito e Cr�dito ambos com Valor Zero numa Partida Simples" + " "
               + Double.toString(curValorDebito) + " " + Double.toString(curValorCredito)  + vbCrLf;
          } // If
        } //end;
       //......................................................
        if( strRichTextBox1.length() > 1000)
        { 
           strRichTextBox1 = strRichTextBox1.substring(1,1000);
        } 
        //------------------------------------------------

         if(strRichTextBox1.equals("") == true)
         {
         }
         else
         {         
           //System.out.println(strRichTextBox1);
           //----------- gravar os caracteres da linha  ---------------------------
           try
           {
             for(int intK = 0; intK < strRichTextBox1.length(); intK++)
             {
               intCaractereExportar = strRichTextBox1.charAt(intK); 
                 fout.write(intCaractereExportar);
             }
           }         
           catch(IOException e)
           {
              System.out.println("Erro de Arquivo de Saida");
           }
           //--------------------------------------

         } 

      } //Fim while

    }
    catch(SQLException e)
    {
        System.out.println("SQL Exception... Erro dos Bravos em Lancamentos");
        e.printStackTrace();
    }

     if(strRichTextBox1.equals("") == true)
     {
       strErro = "Sem Erro";
     }
     else
     {         
        strErro = "Com Erro(s)";
     } 
     System.out.println("batimentoValorPartidaContraDebOuCred: " + strErro);
     return strErro;
  } //Fim batimentoValorPartidaContraDebOuCred   

   //=====================
   public boolean verificarSeClaveExiste(Connection con, String strClave)
   {
      boolean bolConstaDeLancamentos = false;
      UCalamGeral calamgeral = new UCalamGeral();
      //------------------------------------
      long lngContagem      = 0;
      String strConsultaSQL = "";
      strClave = strClave.trim();
      //System.out.println("ULancamentos - verificarSeClaveExiste strClave = " + strClave);
      if(calamgeral.verSeStringSoTemNumeros(strClave) == false)
      {
         return bolConstaDeLancamentos;
      }
      //conn = con;
      Connection conn = null;
      if(conn == null)
      {
         conn = con;//SelectApp.connect();
          //ativarConexaoFirebirdLancamentos();
      }
      try
      {
         strConsultaSQL = "select count(clave)  as contagem from lancamentos where clave = " + strClave;
 
         Statement stm = conn.createStatement();
         ResultSet rs = stm.executeQuery(strConsultaSQL); 
     
         rs.next(); 
         lngContagem = rs.getLong("CONTAGEM");
      }
      catch(SQLException e)
      {
         System.out.println("(4) SQL Exception... Erro dos Bravos no  ULancamentos verificarSeClaveExiste");
         e.printStackTrace();
      }
      if(lngContagem > 0 || lngContagem < 0)
      {
         bolConstaDeLancamentos = true;
      }
      else
      {
         bolConstaDeLancamentos = false;
      }
      //------------------------------------
      return bolConstaDeLancamentos;
   } 
   //=========== VerificarCorrespondenciaCodReduzidoCodContabil =============
   public String  VerificarCorrespondenciaCodReduzidoCodContabil(Connection con)
   { 
     String strErro = "Tabela  Vazia"; //"Sem Erros";
     //conn = con;
     Connection conn = null;
     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     try 
     {
         conn = con;//SelectApp.connect();
       //ativarConexaoFirebirdLancamentos();
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

     String strMensagem = "";
     String strTitulo   = "";
     int    intCodRed   = 0;
     String strCodRed   = "";
     int    intContador = 0;
     int    intClave    = 0;
     int    intErro     = 0;
     long   lngErro     = 0;
     String strCodLong  = "";


     if(contarLinhasTabelaLancamentos(conn) < 1)
     {
        //'408 A tabela de Lancamentos est� vazia';
        strErro = "408 A tabela de Lancamentos est� vazia";
        return strErro;
     }

/*
Usar 
select l.clave, l.debitoreduzido, l.debitolongo, p.codigodeclassificacao
from lancamentos l LEFT OUTER JOIN planodecontas p
ON lancamentos.debitoreduzido = planodecontas.codigoreduzido
where l.debitoreduzido > 0

select l.clave, l.creditoreduzido, l.creditolongo, p.codigodeclassificacao
from lancamentos l LEFT OUTER JOIN planodecontas p
ON lancamentos.creditoreduzido = planodecontas.codigoreduzido
where l.creditoreduzido > 0

Se n�o houver nenhum erro, o resultado ter� todos campos null
*/

     ULancamentos lancamentos   = new ULancamentos();
     UPlanoContas planodecontas = new UPlanoContas();
     UCalamGeral  calamgeral    = new UCalamGeral();
     //===========================================================================
     //DataModule1AuxiliarCLX.ClientDataSetLancamSecund.First;
     //---------------------------------------
     intErro = planodecontas.verSeTabelaPlanoContasVazio(conn); 
     if(intErro > 0)
     {
       //'206 A tabela PlanoDeContas est� vazia'
       strErro = "206 A tabela PlanoDeContas est� vazia";
       return strErro;
     }

      long    lngCLAVE               = 0 ; //Integer
      String  strDATALANCAM          = ""; //Date
      int     intDEBITOREDUZIDO      = 0;; //Integer
      String  strDEBITOLONGO         = ""; //Char(20)
      int     intCREDITOREDUZIDO     = 0;; //Integer
      String  strCREDITOLONGO        = ""; //Char(20)
      double  dblVALORDEBITO         = 0 ; //Numeric(12,2) 
      double  dblVALORCREDITO        = 0 ; //Numeric(12,2)
      int     intCODIGOHISTORICO     = 0 ; //Integer
      String  strCOMPLEMENTO         = ""; //Char(70)
      int     intNAOPRIMEIRAFORMULA  = 0 ; //Integer
      String  strNOMECONTADEBITO     = ""; //Char(40)
      String  strNOMECONTACREDITO    = ""; //Char(40)
      String  strTEXTOCODIGOHISTORIO = ""; //Char(40)
      String  strVALORPARTIDA        = ""; //Char(40)

      String   strCODIGODECLASSIFICACAO = "";

      //strConsultaSQL = "Select * from lancamentos";     

//oottoo
      //String  strConsultaSQLPC = "";

      try
      {
        Statement stmPC = conn.createStatement();
        //ResultSet rsPC; //  = stmPC.executeQuery(strConsultaSQL); 

        Statement stm = conn.createStatement();
        ResultSet rs;// = stm.executeQuery(strConsultaSQL); 
    
        //--------------------- DEBITO ---------------------

        strConsultaSQL = " select l.clave, l.debitoreduzido, l.debitolongo, p.codigodeclassificacao " +
        " from lancamentos l LEFT OUTER JOIN planodecontas p "                       +
        " ON l.debitoreduzido = p.codigoreduzido "             +
        " where l.debitoreduzido > 0 ";
        rs = stm.executeQuery(strConsultaSQL); 


        while (rs.next())
        { 
          lngCLAVE                 = rs.getLong("CLAVE"); 
          intDEBITOREDUZIDO        = rs.getInt("DEBITOREDUZIDO"); 
          strDEBITOLONGO           = rs.getString("DEBITOLONGO"); 
          strCODIGODECLASSIFICACAO = rs.getString("CODIGODECLASSIFICACAO");

          if(strDEBITOLONGO.trim().equals(strCODIGODECLASSIFICACAO.trim()) == true)
          {               
             strErro = "Sem Erros";
          }
          else
          {
            strErro = "Debito: Erro na Clave " + Long.toString(lngCLAVE) + 
             " - C�digo Reduzido " + Integer.toString(intDEBITOREDUZIDO) + 
             " n�o corresponde ao C�digo de Classifica��o " + strCODIGODECLASSIFICACAO;
             return strErro;
          }
        } //Fim while Debito    
        //Fim ----------------- DEBIT0 ---------------------

        //--------------------- CREDITO --------------------
        strConsultaSQL = " select l.clave, l.creditoreduzido, l.creditolongo, p.codigodeclassificacao " +
        " from lancamentos l LEFT OUTER JOIN planodecontas p "                       +
        " ON l.creditoreduzido = p.codigoreduzido "             +
        " where l.creditoreduzido > 0 ";
        rs = stm.executeQuery(strConsultaSQL); 

        while (rs.next())
        { 
          lngCLAVE                 = rs.getLong("CLAVE"); 
          intCREDITOREDUZIDO       = rs.getInt("CREDITOREDUZIDO"); 
          strCREDITOLONGO           = rs.getString("CREDITOLONGO"); 
          strCODIGODECLASSIFICACAO = rs.getString("CODIGODECLASSIFICACAO");

          if(strCREDITOLONGO.trim().equals(strCODIGODECLASSIFICACAO.trim()) == true)
          {               
          }
          else
          {
             strErro = "Credito: Erro na Clave " + Long.toString(lngCLAVE) + 
              " - C�digo Reduzido " + Integer.toString(intCREDITOREDUZIDO) + 
              " n�o corresponde ao C�digo de Classifica��o " + strCODIGODECLASSIFICACAO;
              return strErro;
          }
        } //Fim while Credito    
        //Fim ----------------- CREDITO --------------------

        System.out.println("select realizado\n");
      }

      catch(SQLException e)
      {
        System.out.println("3. SQL Exception... Erro dos Bravos no PlanoDeContas <==<<");
        e.printStackTrace();
      }

      return strErro;
   } //Fim VerificarCorrespondenciaCodReduzidoCodContabil

   		//######################################################################
        //======================== 11/05/2022 =====================================		
	public LancamentosData consultIdEmUmReg(int IdProcurado, int intDirecao) throws ParseException //intDirecao 1 = a mesma, 2 = anterior, 3 = seguinte
	{       
            LancamentosData lancdata = new LancamentosData();
            if(IdProcurado < 1){
                IdProcurado = 1;
            }
			//-------------------------------------------------
			Connection conn = null;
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
			String strConsultaSQL = "";
			switch(intDirecao)
			{
				case 1: //direto  //select clave, datalancam, date(datalancam)as datum, from lancamentos  where clave =  100
					//strConsultaSQL = "select clave, datalancam, date(datalancam)as datum, from lancamentos  where clave = " + IdProcurado;
                                        strConsultaSQL = "select clave, datalancam, date(datalancam)as datum, debitoreduzido, debitolongo, creditoreduzido, creditolongo, " + 
                                            " valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula, nomecontadebito, nomecontacredito, " + 
                                            " textocodigohistorio, valorpartida  from lancamentos where clave = "  + IdProcurado;
					break;
				case 2: //anterior    //select clave,datalancam, date(datalancam)as datum,* from lancamentos where clave <  100 ORDER BY clave DESC LIMIT 1
					//strConsultaSQL = "select clave  as chave,datalancam, date(datalancam)as datum,* from lancamentos where clave < "  + IdProcurado + " ORDER BY clave DESC LIMIT 1 ";
                                        strConsultaSQL = "select clave, datalancam, date(datalancam)as datum, debitoreduzido, debitolongo, creditoreduzido, creditolongo, " + 
                                            " valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula, nomecontadebito, nomecontacredito, " + 
                                            " textocodigohistorio, valorpartida  from lancamentos where clave < "  + IdProcurado + " ORDER BY clave DESC LIMIT 1 ";
					break;
				case 3: //seguinte  //select clave,datalancam, date(datalancam)as datum,* from lancamentos WHERE clave > 100 ORDER BY clave LIMIT 1
					//strConsultaSQL = "select clave,datalancam, date(datalancam)as datum,* from lancamentos WHERE clave > "  + IdProcurado + " ORDER BY clave LIMIT 1 ";
                                        strConsultaSQL = "select clave, datalancam, date(datalancam)as datum, debitoreduzido, debitolongo, creditoreduzido, creditolongo, " + 
                                            " valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula, nomecontadebito, nomecontacredito, " + 
                                            " textocodigohistorio, valorpartida  from lancamentos where clave > "  + IdProcurado + " ORDER BY clave LIMIT 1 ";
					break;
				default:
					System.out.println("ULancamentos.consultIdEmUmReg(int IdProcurado, int intDirecao) so 1 a 3");
					return lancdata;
			}
			//-----------------------------------  
			System.out.println(strConsultaSQL);
                        DateFormat formato = new SimpleDateFormat("yyyy-MM-dd"); 
			try
			{
				Statement stm = conn.createStatement();
				ResultSet results = stm.executeQuery(strConsultaSQL); 
				lancdata.m_CLAVE               = results.getLong("clave");
				lancdata.m_DATALANCAM          = formato.parse(results.getString("datalancam"));  //      = results.getDate("datalancam");
                                lancdata.m_DataSqlite          = results.getString("datum") ;// .getString(2); // .getDate(2);
				lancdata.m_DEBITOREDUZIDO      = results.getLong("debitoreduzido");
				lancdata.m_DEBITOLONGO         = results.getString("debitolongo");
				lancdata.m_CREDITOREDUZIDO     = results.getLong("creditoreduzido");
				lancdata.m_CREDITOLONGO        = results.getString("creditolongo");
				lancdata.m_VALORDEBITO         = results.getDouble("valordebito");
				lancdata.m_VALORCREDITO        = results.getDouble("valorcredito");
				lancdata.m_CODIGOHISTORICO     = results.getInt("codigohistorico");
				lancdata.m_COMPLEMENTO         = results.getString("complemento");
				lancdata.m_NAOPRIMEIRAFORMULA  = results.getLong("naoprimeiraformula");
				lancdata.m_NOMECONTADEBITO     = results.getString("nomecontadebito");
				lancdata.m_NOMECONTACREDITO    = results.getString("nomecontacredito");
				lancdata.m_TEXTOCODIGOHISTORIO = results.getString("textocodigohistorio");
				lancdata.m_VALORPARTIDA        = results.getString("valorpartida");
				
                                System.out.println("IdProcurado " + IdProcurado + ", intDirecao " + intDirecao + ",lancdata.m_CLAVE " + lancdata.m_CLAVE);
				//--------------------------------
			}
			catch(SQLException e)
			{
				System.out.println("JCT SQL Exception... Erro dos Bravos");
				e.printStackTrace();
			}
			finally {
				if (conn != null) {
					try {
						conn.close(); // <-- This is important
					} catch (SQLException e) {
						/* handle exception */
					}
				}
			}
			return lancdata;
		
		} //Fim consultIdEmUmReg(int IdProcurado, int intDirecao)
		//============================================	

  //###############################################################################################
   //======================================================================
    public void  testarConverterDataSQLiteEmDateJava()
	{
            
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
                String strConsultaSQL = "";
                String InstrucaoSQL = "";
		//-----------------------------------
		try
		{ 	
			Statement stm = conn.createStatement();
			String consultaSQL = "select datalancam from lancamentos where clave = 1";
			DateFormat formato = new SimpleDateFormat("yyyy-MM-dd"); 
			ResultSet rs = stm.executeQuery(consultaSQL); 
			try{
				Date dataLanc = rs.getDate("datalancam"); //formato.parse(rs.getString("datalancam")); 
				System.out.println("dataLanc: " + dataLanc.toString()); //formato.format(dataLanc)); 
			//}catch(ParseException ex)
			//{
			//	ex.printStackTrace(); 
			//}
                        }
                        catch(SQLException e)
                        {
                            System.out.println("JCT SQL Exception... Erro dos Bravos");
                            e.printStackTrace();
                        }
		}	
		catch(SQLException e)
		{
			System.out.println("JCT SQL Exception... Erro dos Bravos");
			e.printStackTrace();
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
                
	} //Fim testarConverterDataSQLiteEmDateJava
    //======================================================================


   
   //============================================================================
/*    
   public static void 	main(String[] args)
   {
       
     int intI = 0;  
     String strMensagemDeErro = "";
     long   lngResultado = 0;
     double dblResultado = 0;
     //Connection conec = null;
     Connection conn = null;
    //-----------------------------------------
    if(args.length > 0) //== 1)
    {
      System.out.println("\nOtto Fuchshuber\nJavaCalamus\n" + etiqueta);
      return;
    }


     ULancamentos lancamentos = new ULancamentos();

    try
    {
    
    
    
        //conn = SelectApp.connect();
        //LancamentosData lancata = new LancamentosData();
        //lancamentos.testarConverterDataSQLiteEmDateJava();
        
        //String dataLocal = LocalDate.now().toString();
        //System.out.println("dataLocal  " + dataLocal);
        //LocalDate ld =  LocalDate.parse( dataLocal);
        
        //lancamentos.importarTodaTabelaLancamAuxParaTabelaLancamentos(1);
        //lancata = lancamentos.consultIdEmUmReg(150, 3);
        //Date dati = lancata.getDATALANCAM();    //.getM_DataSqlite() ;
        //String datum = lancata.getM_DataSqlite();
        //System.out.println("dati = " + dati);
        //System.out.println("datum = " + datum);
        
        
        //Date dataAtual = dati; //new Date();
        //DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        //String dataFormatada = dateFormat.format(dataAtual);
 
        //System.out.println("Date em String formatada: " + dataFormatada);
        
        //if(lancamentos.contarLinhasTabelaLancamentos(conn) < 1){};
        //lancamentos.abrirTabelaLancamentos(conn, "Select * from lancamentos");    
        //lancamentos.contarLinhasTabelaLancamentos(conn, "Select * from lancamentos");    
        //lngResultado = lancamentos.exportarTodaTabelaDeLancamentos(conn);
        //lngResultado = lancamentos.exportarLancamentosDeUmPeriodo(conn, "01/07/2020","31/07/2020");
        //lngResultado = lancamentos.exportarLancamentoMultiplo(conn, "1");
        //lancamentos.exportarTodaTabelaDeLancamentos(conn);                     
        
        //lancamentos.importarLancamentos(conn); 
      
        //intI = lancamentos.incluirRegistroLancamentos(conn,"200", "22/06/2020", "34", "2.03.03.001", "6", "1.01.02.001", "5000", "5000", "10", ".","0", "Lucros Acumulados", "Banco Bradesco", "Distribuicao de Lucros a Proprietaria", "5000", "31/12/2019","31/12/2020");
        //System.out.println("Retorno: " + intI);        
        //lancamentos.importarTodaTabelaLancamAuxParaTabelaLancamentos(conn,1);
        //lancamentos.esvaziarTodaTabelaDeLancamentos(conn);
  
        //lngResultado = lancamentos.obterClaveMaximaDaTabelaLancamentos(conn); 
        //System.out.println("\nmain - claveMaxima: " + lngResultado);
        //strMensagemDeErro = lancamentos.batimentoValorPartidaContraDebOuCred(conn);
        //if( lancamentos.verificarSeClaveExiste(conn, "155") == true)
        //{ 
        //  System.out.println("\nExiste: Sim" + "\n");
        //}
        //else
        //{
        //   System.out.println("\nExiste: Não" + "\n");
        //}
        //lancamentos.VerificarCorrespondenciaCodReduzidoCodContabil(conn);
        //System.out.println(lancamentos.VerificarCorrespondenciaCodReduzidoCodContabil(conn) );
        //lngResultado = lancamentos.obterClaveMaximaDaTabelaLancamentos(conn);
        //System.out.println("maior Clave " + lngResultado);
     }
     catch(Exception ex)
     {
       ex.printStackTrace();
     }

  } //Fim main
*/
    //####################################################
public static void main(String[] args) throws IOException {
       ULancamentos ulancamentos = new ULancamentos();
       ulancamentos.testar();
        
    }
    public void testar() throws IOException
    {
        System.out.println("FUNCCIONA");
        //-------------- oficial ------------------------
        Connection konn = null;
        try
        {
            konn = SelectApp.connect();
        }
        catch(Exception ex)
        {
        }
		//------------------------------------
		if(konn == null)
		{
                     System.out.println("1.(:-( Conexao conn igual null");
		}
		else
		{
                    System.out.println("2. (:-)= Conrexao conn NOT null");
		}
		//----------------------------------------------------
                
                    //..................................................

        //double soma = somarColunaTabelaLancamentos(konn, "Select sum(valordebito) from lancamentos");   
        //System.out.println("Soma = " + soma);
        //exportarTodaTabelaDeLancamentos(konn);
        //System.out.println("Diretório de trabalho atual: " + System.getProperty("user.dir"));
   
   }    
    //####################################################





} // fim class ULancamentos




