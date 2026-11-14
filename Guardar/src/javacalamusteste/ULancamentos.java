package javacalamusteste;

//ULancamentos 22-03-2005

import java.text.*;
import java.util.*;
import java.util.Date;

import java.io.*;
import java.sql.*;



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

/*
   public ULancamentos(Connection con, int first )
   {
      conn = con;
      Integer intFirst = new Integer(first); 
      String strFirst = "";
      strFirst = intFirst.toString();

      String strConsultaSQL;
      strConsultaSQL = "SELECT first(" + strFirst + ") * FROM Lancamentos;";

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
*/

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
   private void abrirTabelaLancamentos(Connection conn, String strConsultaSQL) 
   {

      System.out.println("ULancamentos - Entrando em abrirTabelaLancamentos()");
      System.out.println("strConsultaSQL: " + strConsultaSQL);

      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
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
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
       e.printStackTrace();
      }
   }

   //------------------- contar linhas -------------
   public long contarLinhasTabelaLancamentos(Connection conn) 
   {
      String strConsultaSQL = "";
      strConsultaSQL = "Select count(clave) from lancamentos";

      //if(conn == null){ System.out.println("###### conn = null #####");}
      //---------------------- Acessando o Firebird -----------------------
      if(conn == null)
      try 
      {
        ativarConexaoFirebirdLancamentos();
      }  //Fim Try
      catch(Exception ex)  //SQLException ex) //
      {
        System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
        ex.printStackTrace();
      }
      //--------------------------------------------------------

      long lngContagem = 0;

      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        lngContagem = rs.getLong(1);
        //System.out.println("select realizado - Contagem: " + lngContagem  + "\n");
        return lngContagem;

      }

      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      }
      return lngContagem;

   }


   // - - - - - - - - - - - - - - - - - - - - - - - - - - - -
   public long contarLinhasTabelaLancamentos(Connection conn, String strConsultaSQL) 
   {

      //if(conn == null){ System.out.println("###### conn = null #####");}
      //---------------------- Acessando o Firebird -----------------------
      if(conn == null)
      try 
      {
        ativarConexaoFirebirdLancamentos();
      }  //Fim Try
      catch(Exception ex)  //SQLException ex) //
      {
        System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
        ex.printStackTrace();
      }
      //--------------------------------------------------------

      //System.out.println("ULancamentos - Entrando em somarColunaTabelaLancamentos()");
      //System.out.println("strConsultaSQL: " + strConsultaSQL);
      long lngContagem = 0;

      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        lngContagem = rs.getLong(1);
        //System.out.println("select realizado - Contagem: " + lngContagem  + "\n");
        return lngContagem;

      }

      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      }
      return lngContagem;

   }

   //--------------------- somar uma coluna ------------
   public double somarColunaTabelaLancamentos(Connection conn, String strConsultaSQL) 
   {

      //if(conn == null){ System.out.println("###### conn = null #####");}
      //....................................................
      //---------------------- Acessando o Firebird -----------------------
      if(conn == null)
      try 
      {
        ativarConexaoFirebirdLancamentos();
      }  //Fim Try
      catch(Exception ex)  //SQLException ex) //
      {
        System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
        ex.printStackTrace();
      }
      //--------------------------------------------------------
      //....................................................

      //System.out.println("ULancamentos - Entrando em somarColunaTabelaLancamentos()");
      //System.out.println("strConsultaSQL: " + strConsultaSQL);
      double dblSoma = 0;      

      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        dblSoma       = rs.getDouble(1);
        //System.out.println("select realizado - Contagem: " + dblSoma  + "\n");
        return dblSoma;

      }

      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      }
      return dblSoma;

   }

/*  
  //================== importarLancamentos =================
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
          // Inserir aqui o mecanismo de importa��o na tabela Lancamaux <==<<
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
            strCLAVE               + "}\n{" +
            strDataLancamWin       + "}\n{" +
            strDEBITOREDUZIDO      + "}\n{" +
            strDEBITOLONGO         + "}\n{" +
            strCREDITOREDUZIDO     + "}\n{" +
            strCREDITOLONGO        + "}\n{" +
            strValorDebitoVg       + "}\n{" +
            strValorCreditoVg      + "}\n{" +
            strCODIGOHISTORICO     + "}\n{" +
            strCOMPLEMENTO         + "}\n{" +
            strNAOPRIMEIRAFORMULA  + "}\n{" +
            strNOMECONTADEBITO     + "}\n{" +
            strNOMECONTACREDITO    + "}\n{" +
            strTEXTOCODIGOHISTORIO + "}\n{" +
            strVALORPARTIDA        + "}";
          //----------------------------------------

          System.out.println(strLinhaTokens);   
          System.out.println("------------------------------------------");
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
  }
*/

  //========================================================
  public int exportarTodaTabelaDeLancamentos(Connection con)
  {

     int    intContagemDeCampos = 0; 
     int    intI                = 0; 
     String ansArquivExport     = "";
     String strLinhaExportar    = "";
     int intCaractereExportar   = 0;
     int intErro                = 0;
     FileOutputStream fout;

     int intExportarHistoricos = 0;
     ansArquivExport = "";

     strConsultaSQL = "Select * From lancamentos order by clave";
     conn = con;
 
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

     //===================== Acessando o Firebird ==============================
     try
     {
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
              System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
            }
            else
            {
              System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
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
       }  //fim if..else
       //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
       String strDataLancamJava  = "";
       String strDataLancamWin   = "";
       String strDataJavaInicio  = "";
       String strValorDebitoVg   = "";
       String strValorCreditoVg  = "";

       //......................................................
       UCalamGeral calamgeral = new UCalamGeral();

       Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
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

     return (intErro);

   } //Fim exportarTodaTabelaDeLancamentos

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

/*
"Select * From lancamentos where datalancam between'" + strDatInicial + "' and  '" + strDatFinal + "' order by clave"
*/
     //strConsultaSQL = "Select * From lancamentos order by clave";
     strConsultaSQL  = "Select * From lancamentos where datalancam between'" + strDatInicial + "' and  '" + strDatFinal + "' order by clave";
     //System.out.println(strConsultaSQL);

     conn = con;
 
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
            ConectarFirebird fireBird  = new ConectarFirebird();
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
       }  //fim if..else
       //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
       String strDataLancamJava  = "";
       String strDataLancamWin   = "";
       String strDataJavaInicio  = "";
       String strValorDebitoVg   = "";
       String strValorCreditoVg  = "";

       //......................................................
       //UCalamGeral calamgeral = new UCalamGeral();

       Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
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

     conn = con;
 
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
            ConectarFirebird fireBird  = new ConectarFirebird();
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
       }  //fim if..else
       //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
       String strDataLancamJava  = "";
       String strDataLancamWin   = "";
       String strDataJavaInicio  = "";
       String strValorDebitoVg   = "";
       String strValorCreditoVg  = "";

       //......................................................
       //UCalamGeral calamgeral = new UCalamGeral();

       Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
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

   //=======================================================
//01110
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

     //----------------- Acessando o Firebird -------------------------
     try
     {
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

       Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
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
   }
   //=======================================================
   public int esvaziarTodaTabelaDeLancamentos(Connection con)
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
            ConectarFirebird fireBird  = new ConectarFirebird();
            conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. ULancamentos  esvaziarTodaTabelaDeLancamentos con igual null");
            }
            else
            {
              System.out.println("2. ULancamentos  esvaziarTodaTabelaDeLancamentos con NOT igual null");
            }
            new UPlanoContas(conn);      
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
   //------------------- obterClaveMaxima -------------
   public long obterClaveMaximaDaTabelaLancamentos(Connection con) 
   {
      String strConsultaSQL = "";
      strConsultaSQL = "select max(clave) from lancamentos";

      long lngClaveMaxima = 0;

      if(conn == null)
      {
         //...............................................................
         try 
         {
            ConectarFirebird fireBird  = new ConectarFirebird();
            conn = fireBird.abrirBD();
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
        System.out.println("conn diferente de null");
     }  //fim if..else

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
     return lngClaveMaxima;

   }

  //=========================================================
  public long    obterClaveMinimaDaTabelaLancamentos(Connection con)  
  {
      String strConsultaSQL = "";
      strConsultaSQL = "select min(clave) from lancamentos";

      long lngClaveMinima = 0;

      if(conn == null)
      {
         //...............................................................
         try 
         {
            ConectarFirebird fireBird  = new ConectarFirebird();
            conn = fireBird.abrirBD();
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
        System.out.println("conn diferente de null");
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

  public void ativarConexaoFirebirdLancamentos() //Connection con)
  {
     //int intErro = 0;
  
     try
     {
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
         //System.out.println("3. UParamVar conn diferente de null");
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
       ativarConexaoFirebirdLancamentos();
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
     strConsultaSQL = "INSERT INTO LANCAMENTOS VALUES ("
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
         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
           //   System.out.println(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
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
     if(conn == null)
     try 
     {
       ativarConexaoFirebirdLancamentos();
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

     //===================== Acessando o Firebird ==============================
     try
     {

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
              System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
            }
            else
            {
              System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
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
         //System.out.println("conn diferente de null");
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

     //===================== Acessando o Firebird ==============================
     try
     {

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
              System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
            }
            else
            {
              System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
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
         //System.out.println("conn diferente de null");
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
            new UPlanoContas(conn);      
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
   
       } 
       else
       {
         //System.out.println("conn diferente de null");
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

     //===================== Acessando o Firebird ==============================
     try
     {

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
              System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
            }
            else
            {
              System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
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
         //System.out.println("conn diferente de null");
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
       ativarConexaoFirebirdLancamentos();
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
       ativarConexaoFirebirdLancamentos();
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
   public boolean verificarSeTemLancamentoComDadaConta(Connection con, String strCodigoContabil)
   {
      long lngContagem      = 0;
      String strConsultaSQL = "";
      boolean bolConstaDeLancamentos = true;
      strCodigoContabil = strCodigoContabil.trim();

     conn = con;
     if(conn == null)
     {
         ativarConexaoFirebirdLancamentos();
     }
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
       ativarConexaoFirebirdLancamentos();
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

       Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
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
      conn = con;
      if(conn == null)
      {
          ativarConexaoFirebirdLancamentos();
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
     conn = con;
     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     try 
     {
       ativarConexaoFirebirdLancamentos();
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
      //String  strDATALANCAM          = ""; //Date
      int     intDEBITOREDUZIDO      = 0;; //Integer
      String  strDEBITOLONGO         = ""; //Char(20)
      int     intCREDITOREDUZIDO     = 0;; //Integer
      String  strCREDITOLONGO        = ""; //Char(20)
      //double  dblVALORDEBITO         = 0 ; //Numeric(12,2) 
      //double  dblVALORCREDITO        = 0 ; //Numeric(12,2)
      //int     intCODIGOHISTORICO     = 0 ; //Integer
      //String  strCOMPLEMENTO         = ""; //Char(70)
      //int     intNAOPRIMEIRAFORMULA  = 0 ; //Integer
      //String  strNOMECONTADEBITO     = ""; //Char(40)
      //String  strNOMECONTACREDITO    = ""; //Char(40)
      //String  strTEXTOCODIGOHISTORIO = ""; //Char(40)
      //String  strVALORPARTIDA        = ""; //Char(40)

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
        " ON lancamentos.debitoreduzido = planodecontas.codigoreduzido "             +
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
        " ON lancamentos.creditoreduzido = planodecontas.codigoreduzido "             +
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
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      }

      return strErro;
   } //Fim VerificarCorrespondenciaCodReduzidoCodContabil

   //============================================================================
   public static void 	main(String[] args)
   {
     String strMensagemDeErro = "";
     long   lngResultado = 0;
     double dblResultado = 0;
     Connection conec = null;

    //-----------------------------------------
    if(args.length > 0) //== 1)
    {
      System.out.println("\nOtto Fuchshuber\nJavaCalamus\n" + etiqueta);
      return;
    }


     ULancamentos lancamentos = new ULancamentos();

     try
     {
       //lngResultado = lancamentos.exportarTodaTabelaDeLancamentos(conec);
       //lngResultado = lancamentos.exportarLancamentosDeUmPeriodo(conec, "01/07/2001","31/07/2001");
       //lngResultado = lancamentos.exportarLancamentoMultiplo(conec, "1");
 
       //lancamentos.importarLancamentos(conec); 
       //lancamentos.importarTodaTabelaLancamAuxParaTabelaLancamentos(conec,1);
       //lancamentos.esvaziarTodaTabelaDeLancamentos(conec);
  
       //lngResultado = lancamentos.obterClaveMaximaDaTabelaLancamentos(conec); 
       //System.out.println("\nmain - claveMaxima: " + lngResultado);
       //strMensagemDeErro = lancamentos.batimentoValorPartidaContraDebOuCred(conec);
       //if( lancamentos.verificarSeClaveExiste(conec, "20000") == true)
       //{ 
       //  System.out.println("\nExiste: Sim" + "\n");
       //}
       //else
       //{
       //  System.out.println("\nExiste: N�o" + "\n");
       //}

       System.out.println(lancamentos.VerificarCorrespondenciaCodReduzidoCodContabil(conec) );

  
     }
     catch(Exception ex)
     {
       ex.printStackTrace();
     }

  } //Fim main






} // fim class ULancamentos




/*################################# PASCAL #########################################


interface
type
 TLancamentos = Class
 private
   FintClave:             Integer;    // As Long
   FstrDataLancam:        AnsiString; // As String
   FintDebitoReduzido:    Integer;    // As Integer
   FstrDebitoLongo:       AnsiString; // As String
   FintCreditoReduzido:   Integer;    // As Integer
   FstrCreditoLongo:      AnsiString; // As String
   FcurValorDebito:       Currency;
   FcurValorCredito:      Currency;
   FintCodigoHistorico:   Integer;    // As Integer
   FstrComplemento:       AnsiString; // As String
   FintNaoPrimeira:       Integer;    // As Long
   FstrNomeContaDebito:   AnsiString; // As String
   FstrNomeContaCredito:  AnsiString; // As String
   FstrTextoCodHistorico: AnsiString; // As String
   FstrValorPartida:      AnsiString;

 protected
   //
 public
   constructor Create;
   //----------------------------------------------------------------
   property intClave:             Integer    read FintClave             write FintClave;
   property strDataLamcam:        AnsiString read FstrDataLancam        write FstrDataLancam;
   property intDebitoReduzido:    Integer    read FintDebitoReduzido    write FintDebitoReduzido;
   property strDebitoLongo:       AnsiString read FstrDebitoLongo       write FstrDebitoLongo;
   property intCreditoReduzido:   Integer    read FintCreditoReduzido   write FintCreditoReduzido;
   property strCreditoLongo:      AnsiString read FstrCreditoLongo      write FstrCreditoLongo;
   property curValorDebito:       Currency   read FcurValorDebito       write FcurValorDebito;
   property curValorCredito:      Currency   read FcurValorCredito      write FcurValorCredito;
   property intCodigoHistorico:   Integer    read FintCodigoHistorico   write FintCodigoHistorico;
   property strComplemento:       AnsiString read FstrComplemento       write FstrComplemento;
   property intNaoPrimeira:       Integer    read FintNaoPrimeira       write FintNaoPrimeira;
   property strNomeContaDebito:   AnsiString read FstrNomeContaDebito   write FstrNomeContaDebito;
   property strNomeContaCredito:  AnsiString read FstrNomeContaCredito  write FstrNomeContaCredito;
   property strTextoCodHistorico: AnsiString read FstrTextoCodHistorico write FstrTextoCodHistorico;
   property strValorPartida:      AnsiString read FstrValorPartida      write FstrValorPartida;


   //----------------------------------------------------------------
   function  AlterarDataGlobalmente(strCNPF: AnsiString; strDataAtual: ansiString;
             strDataNova: AnsiString): Integer;
   function  AplicarAtualizacao: Integer;           //ok
   function  ApurarSaldoInicial: Currency;
   function  BatimentoValorPartidaContraDebOuCred: AnsiString;
   function  BuscarMaiorClave: Integer;     //ok
   procedure CancelarOperacao;             //ok
   procedure CancelarUpdates;              //ok
   function  ConsultaSQLGenerica(strConsultaSQL: AnsiString): Integer;
   function  ContagemDeRegistros: Integer;          //ok
   function  CopiarParaTabelaAuxiliar: Integer;
   function  CopiarComoMolde(strDataNova: AnsiString; intClaveMaximaExistente: Integer): Integer;
   procedure EditarRegistroExistente;      //ok
   function  ExcluirFaixaDeRegistrosPorClave(intClaveInicial: Integer; intClaveFinal: Integer): Integer;
   function  ExcluirRegistro: Integer;
   function  ExcluirRegistroMultiplo(strCNPF: AnsiString): Integer;
   function  ExportarLancamentosDeUmPeriodo(strDataInicial: AnsiString; strDataFinal: AnsiString): Integer;
   function  ExportarLancamentoMultiplo(strCodigoNPF: AnsiString): Integer;
   function  ExportarParaImportarEmPlanilha(strNomeDoArquivo: AnsiString; strConsultaSQL: AnsiString): Integer;
   function  ExportarTodaTabelaDeLancamentos: Integer;
(*
   function  FiltrarLancamentosParaRazao(
        strContaRazao   : AnsiString;
        strCodRed       : AnsiString;
        strSaldoInicial : AnsiString;
        strSaldoFinal   : AnsiString;
        strNomeDaConta  : AnsiString;
        strDataInic     : AnsiString;
        strDataFin      : AnsiString ): Integer;
*)        
   function  FiltrarPeloCNPF(pintCNPF: Integer): Integer;
   function  FiltrarPorClaves(strClaveInicial: AnsiString; strClaveFinal: AnsiString): Integer;
   function  FiltrarPorDatas(strDataInicial: AnsiString; strDataFinal: AnsiString): Integer;
   function  FiltrarPorDatasEConta(strConta: AnsiString; strDataInicial: AnsiString;  strDataFinal: AnsiString): Integer;
   function  FiltrarPorDatasENPF(strDataInicial: AnsiString;  strDataFinal: AnsiString): Integer;
   procedure GravarRegistro;               //ok
   procedure IncluirRegistroNovo;          //ok      //desdobrar em fun��es
   function  LocalizarClave(strClave: AnsiString): Integer; //
   procedure MoverFimTabela;               //ok
   procedure MoverInicioTabela;            //ok
   procedure MoverRegistroAnterior;        //ok
   procedure MoverRegistroSeguinte;        //ok
   function  PesquisarNoComplementoDoHistorico(strComplemento: AnsiString): Integer;
   procedure PovoarCampos;                 //ok
   //............................................
   procedure PreencherRegistro(
       PintClave:             Integer;
       PstrDataLamcam:        AnsiString;
       PintDebitoReduzido:    Integer;
       PstrDebitoLongo:       AnsiString;
       PintCreditoReduzido:   Integer;
       PstrCreditoLongo:      AnsiString;
       PcurValorDebito:       Currency;
       PcurValorCredito:      Currency;
       PintCodigoHistorico:   Integer;
       PstrComplemento:       AnsiString;
       PintNaoPrimeira:       Integer;
       PstrNomeContaDebito:   AnsiString;
       PstrNomeContaCredito:  AnsiString;
       PstrTextoCodHistorico: AnsiString;
       PstrValorPartida:      AnsiString);
   //............................................
   procedure ReverterRegistro;             //ok
   procedure RefrescarDataSetProvider;     //ok
   procedure ReinicializarTabela;
   function  SomarDebitosNPF(strNPF: AnsiString): Currency;
   function  SomarCreditosNPF(strNPF: AnsiString): Currency;
   function  SomarTotalDebitosNPF: Currency;
   function  SomarTotalCreditoNPF: Currency;
   function  SomarDebitos: Currency;
   function  SomarCredito: Currency;
   function  SomatorioDeLancamentosDebitos(strClaveInicial: AnsiString; strClaveFinal: AnsiString) : Currency;
   function  SomatorioDeLancamentosCreditos(strClaveInicial: AnsiString; strClaveFinal: AnsiString) : Currency;
   function  SomaSaldoInicalContaData(strConta: AnsiString; strDataInicial: AnsiString; strDataFinal: AnsiString): Currency;
   function  SomaMovimentoDebitoContaData(strConta: AnsiString; strDataInicial: AnsiString; strDataFinal: AnsiString): Currency;
   function  SomaMovimentoCreditoContaData(strConta: AnsiString; strDataInicial: AnsiString; strDataFinal: AnsiString): Currency;
   function  SomaSaldoFinalContaData(strConta: AnsiString; strDataInicial: AnsiString; strDataFinal: AnsiString): Currency;
   function  TextoDeErro(intCodErro: Integer):  AnsiString;  //ok
   function  VerificarSeETabelaLancamentos: Integer;
   function  VerificarSeCodigoContabilDebitadoOuCreditado(strCodigoContabil: AnsiString): Integer;
   function  VerificarCorrespondenciaCodReduzidoCodContabil: AnsiString;
   function  VerSeTabelaVazia: Boolean;
   function  ZerarValoresDoPlanoDeContas: Integer;

{
   function TextoRepresentaNumeroInteiroPositivo(ansTexto: ansiString): Integer; //
   function VerificarSeCodHistExiste(intCodHist: Integer): Integer; //
                //
}
{
   procedure IncluirRegistroNovo;
   //procedure OrdenarPorCodigoContabil;
   //procedure OrdenarPorOrdemAlfabetica;
   //procedure OrdenarPorCodigoReduzido;

   function ContagemDeRegistros: Integer;
   function VerSeTabelaVazia: Boolean;
}
   //............................................
   //procedure PreencherRegistro(
   //    PintClave:             Integer;
   //    PstrDataLamcam:        AnsiString;
   //    PintDebitoReduzido:    Integer;
   //    PstrDebitoLongo:       AnsiString;
   //    PintCreditoReduzido:   Integer;
   //    PstrCreditoLongo:      AnsiString;
   //    PcurValorDebito:       Currency;
   //    PcurValorCredito:      Currency;
   //    PintCodigoHistorico:   Integer;
   //    PstrComplemento:       AnsiString;
   //    PintNaoPrimeira:       Integer;
   //    PstrNomeContaDebito:   AnsiString;
   //    PstrNomeContaCredito:  AnsiString;
   //    PstrTextoCodHistorico: AnsiString;
   //    PstrValorPartida:      AnsiString);
   //............................................



   //-----------------------------------------------------------------
   end;


implementation

uses DataModule1BasicoCLX, DataModule2AuxiliarCLX, SysUtils, DB, SqlExpr,
  UCalamGeral, UParamVar, ULancamAux;

{ TLancamentos }

function TLancamentos.AplicarAtualizacao: Integer;
begin
   AplicarAtualizacao := 0;

   if (DataModule1Basico.ClientDataSetLancam.ApplyUpdates(0)  > 0 ) then
   begin
     {111 Erro ao aplicar Apply Updates}
     AplicarAtualizacao := 111;
     exit;
   end;

end;

function TLancamentos.BuscarMaiorClave: Integer;
begin
  BuscarMaiorClave := 0;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select max(clave) from lancamentos';
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  BuscarMaiorClave  := DataModule1AuxiliarCLX.SQLDataSetLancamSecund.fieldbyname('max').AsInteger;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos';
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;
  //..................................................


end;

procedure TLancamentos.CancelarOperacao;
begin
  DataModule1Basico.ClientDataSetLancam.Cancel;
end;

procedure TLancamentos.CancelarUpdates;
begin
  DataModule1Basico.ClientDataSetLancam.CancelUpdates;
end;

function TLancamentos.ContagemDeRegistros: Integer;
begin
  ContagemDeRegistros := DataModule1Basico.ClientDataSetLancam.RecordCount;
end;

constructor TLancamentos.Create;
begin

end;

procedure TLancamentos.EditarRegistroExistente;
begin
  DataModule1Basico.ClientDataSetLancam.Edit;
end;

function TLancamentos.ExcluirRegistro: Integer;
var
  intErros: Integer;
begin
  ExcluirRegistro := 0;
  DataModule1Basico.ClientDataSetLancam.Delete;
  intErros := DataModule1Basico.ClientDataSetLancam.ApplyUpdates(0);
  if intErros > 0 then
  begin
     ExcluirRegistro := 414;
  end;

end;


//-------- Filtrar Pelo CNPF  ----------------------------
function TLancamentos.FiltrarPeloCNPF(pintCNPF: Integer): Integer;
begin
    //------------------------------------------------
  FiltrarPeloCNPF := 0;
  //if DataModule1Basico.SQLDataSetLancam.RecordCount > 0 then
  if DataModule1Basico.ClientDataSetLancam.RecordCount > 0 then
  else
  begin
     //'408 A tabela de Lancamentos est� vazia';
     FiltrarPeloCNPF := 408;
     exit;
  end;
  //------------------------------------------------

  DataModule1Basico.SQLDataSetLancam.Close;
  DataModule1Basico.SQLDataSetLancam.CommandType := ctQuery;
  DataModule1Basico.SQLDataSetLancam.CommandText := 'SELECT * FROM LANCAMENTOS WHERE naoprimeiraformula = ' + IntToStr(pintCNPF);
  DataModule1Basico.SQLDataSetLancam.Open;

  if DataModule1Basico.SQLDataSetLancam.RecordCount > 0 then
  else
  begin
     //'409 A tabela de Lancamentos filtrada pelo CNPF est� vazia';
     FiltrarPeloCNPF := 409;
     exit;
  end;


  DataModule1Basico.ClientDataSetLancam.Refresh;


end;

procedure TLancamentos.GravarRegistro;
begin
  DataModule1Basico.ClientDataSetLancam.Post;
end;

//========================= decompor em varias fun��es ou procedimentos ===============
procedure TLancamentos.IncluirRegistroNovo;
begin
  DataModule1Basico.ClientDataSetLancam.Insert;
end;

{
var
  BuscarMaiorClave: Integer;

begin
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select max(clave) from lancamentos';
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  BuscarMaiorClave := DataModule1AuxiliarCLX.SQLDataSetLancamSecund.fieldbyname('max').AsInteger;
  BuscarMaiorClave := BuscarMaiorClave + 1;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos';
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;
   //..................................................
   DataModule1Basico.ClientDataSetLancam.Append;
//   DataModule1Basico.ClientDataSetHistoric.FieldByName('codigohistorico').AsInteger := BuscarMaiorCodigoDeHistorico;   //StrToInt(Trim(edtCodigoHistorico.text));
//   DataModule1Basico.ClientDataSetHistoric.FieldByName('textohistorico').AsString   := ansTextHist; //edtTextoHistorico.Text;
   DataModule1Basico.ClientDataSetHistoric.Post;
   DataModule1Basico.ClientDataSetHistoric.ApplyUpdates(0);


end;
}
//=================================== fim decompor =============================


function TLancamentos.LocalizarClave(strClave: AnsiString): Integer;
begin
  if Trim(strClave) = '' then
  begin
    {'407 A Clave tem que ser um n�mero inteiro maior do que zero'}
    LocalizarClave := 407;
    exit;
  end;
  Try
    if StrToInt(strClave) < 1 then
    begin
      {'407 A Clave tem que ser um n�mero inteiro maior do que zero'}
      LocalizarClave := 407;
      exit;
    end;
  Except
    {'407 A Clave tem que ser um n�mero inteiro maior do que zero'}
    LocalizarClave := 407;
    exit;
  end;

  if DataModule1Basico.ClientDataSetLancam.Locate('Clave',strClave,[loCaseInsensitive]) = true then
  begin
     { 0 representa sem erro, no caso, sucesso na localiza��o}
     LocalizarClave := 0;
     PovoarCampos;
  end
  else
  begin
     {'400 Clave N�O encontrada'}
     LocalizarClave:= 400;
  end;
end;

procedure TLancamentos.MoverFimTabela;
begin
  DataModule1Basico.ClientDataSetLancam.Last;
  PovoarCampos;
end;

procedure TLancamentos.MoverInicioTabela;
begin
  DataModule1Basico.ClientDataSetLancam.First;
  PovoarCampos;
end;

procedure TLancamentos.MoverRegistroAnterior;
begin
  DataModule1Basico.ClientDataSetLancam.Prior;
  if DataModule1Basico.ClientDataSetLancam.Bof then
  begin
     DataModule1Basico.ClientDataSetLancam.First;
  end;
  PovoarCampos;
end;

procedure TLancamentos.MoverRegistroSeguinte;
begin
  DataModule1Basico.ClientDataSetLancam.Next;
  if DataModule1Basico.ClientDataSetLancam.Eof then
  begin
    DataModule1Basico.ClientDataSetLancam.Last;
  end;
  PovoarCampos;
end;

procedure TLancamentos.PovoarCampos;
begin

   FintClave             := DataModule1Basico.ClientDataSetLancam.FieldByName('Clave').AsInteger ;
   FstrDataLancam        := DataModule1Basico.ClientDataSetLancam.FieldByName('DataLancam').AsString;
   FintDebitoReduzido    := DataModule1Basico.ClientDataSetLancam.FieldByName('DebitoReduzido').AsInteger;
   FstrDebitoLongo       := DataModule1Basico.ClientDataSetLancam.FieldByName('DebitoLongo').AsString;
   FintCreditoReduzido   := DataModule1Basico.ClientDataSetLancam.FieldByName('CreditoReduzido').AsInteger;
   FstrCreditoLongo      := DataModule1Basico.ClientDataSetLancam.FieldByName('CreditoLongo').AsString;
   FcurValorDebito       := DataModule1Basico.ClientDataSetLancam.FieldByName('ValorDebito').AsCurrency;
   FcurValorCredito      := DataModule1Basico.ClientDataSetLancam.FieldByName('ValorCredito').AsCurrency;
   FintCodigoHistorico   := DataModule1Basico.ClientDataSetLancam.FieldByName('CodigoHistorico').AsInteger;
   FstrComplemento       := DataModule1Basico.ClientDataSetLancam.FieldByName('Complemento').AsString;
   FintNaoPrimeira       := DataModule1Basico.ClientDataSetLancam.FieldByName('NaoPrimeiraFormula').AsInteger;
   FstrNomeContaDebito   := DataModule1Basico.ClientDataSetLancam.FieldByName('NomeContaDebito').AsString;
   FstrNomeContaCredito  := DataModule1Basico.ClientDataSetLancam.FieldByName('NomeContaCredito').AsString;
   FstrTextoCodHistorico := DataModule1Basico.ClientDataSetLancam.FieldByName('TextoCodigoHistorio').AsString;
   FstrValorPartida      := DataModule1Basico.ClientDataSetLancam.FieldByName('ValorPartida').AsString;

end;

procedure TLancamentos.PreencherRegistro(
       PintClave: Integer;
       PstrDataLamcam: AnsiString;
       PintDebitoReduzido: Integer;
       PstrDebitoLongo: AnsiString;
       PintCreditoReduzido: Integer;
       PstrCreditoLongo: AnsiString;
       PcurValorDebito,
       PcurValorCredito: Currency;
       PintCodigoHistorico: Integer;
       PstrComplemento: AnsiString;
       PintNaoPrimeira: Integer;
       PstrNomeContaDebito,
       PstrNomeContaCredito,
       PstrTextoCodHistorico,
       PstrValorPartida: AnsiString);
begin
       intClave             := PintClave;
       strDataLamcam        := PstrDataLamcam;
       intDebitoReduzido    := PintDebitoReduzido;
       strDebitoLongo       := PstrDebitoLongo;
       intCreditoReduzido   := PintCreditoReduzido;
       strCreditoLongo      := PstrCreditoLongo;
       curValorDebito       := PcurValorDebito;
       curValorCredito      := PcurValorCredito;
       intCodigoHistorico   := PintCodigoHistorico;
       strComplemento       := PstrComplemento;
       intNaoPrimeira       := PintNaoPrimeira;
       strNomeContaDebito   := PstrNomeContaDebito;
       strNomeContaCredito  := PstrNomeContaCredito;
       strTextoCodHistorico := PstrTextoCodHistorico;
       strValorPartida      := PstrValorPartida;

       DataModule1Basico.ClientDataSetLancam.FieldByName('Clave').AsInteger            := FintClave;
       DataModule1Basico.ClientDataSetLancam.FieldByName('DataLancam').AsString        := FstrDataLancam;
       DataModule1Basico.ClientDataSetLancam.FieldByName('DebitoReduzido').AsInteger   := FintDebitoReduzido;
       DataModule1Basico.ClientDataSetLancam.FieldByName('DebitoLongo').AsString       := FstrDebitoLongo;
       DataModule1Basico.ClientDataSetLancam.FieldByName('CreditoReduzido').AsInteger  := FintCreditoReduzido;
       DataModule1Basico.ClientDataSetLancam.FieldByName('CreditoLongo').AsString      := FstrCreditoLongo;
       DataModule1Basico.ClientDataSetLancam.FieldByName('ValorDebito').AsCurrency     := FcurValorDebito;
       DataModule1Basico.ClientDataSetLancam.FieldByName('ValorCredito').AsCurrency    := FcurValorCredito;
       DataModule1Basico.ClientDataSetLancam.FieldByName('CodigoHistorico').AsInteger  := FintCodigoHistorico;
       DataModule1Basico.ClientDataSetLancam.FieldByName('Complemento').AsString       := FstrComplemento;
       DataModule1Basico.ClientDataSetLancam.FieldByName('NaoPrimeiraFormula').AsInteger      := FintNaoPrimeira;
       DataModule1Basico.ClientDataSetLancam.FieldByName('NomeContaDebito').AsString   := FstrNomeContaDebito;
       DataModule1Basico.ClientDataSetLancam.FieldByName('NomeContaCredito').AsString  := FstrNomeContaCredito;
       DataModule1Basico.ClientDataSetLancam.FieldByName('TextoCodigoHistorio').AsString  := FstrTextoCodHistorico;
       DataModule1Basico.ClientDataSetLancam.FieldByName('ValorPartida').AsString      := FstrValorPartida;


end;

procedure TLancamentos.RefrescarDataSetProvider;
begin
  DataModule1Basico.ClientDataSetLancam.Close;
  DataModule1Basico.ClientDataSetLancam.CommandText := 'select * from Lancamentos';
  DataModule1Basico.ClientDataSetLancam.Open
end;

procedure TLancamentos.ReverterRegistro;
begin
  DataModule1Basico.ClientDataSetLancam.RevertRecord;
end;

function TLancamentos.TextoDeErro(intCodErro: Integer): AnsiString;
begin
   // Erros proprios de lan�amentos tem codigo 4xx

      case intCodErro of
        0: TextoDeErro := '0 Resultado Esperado';
      //100: TextoDeErro := '100 Codigo do Hist�rico n�o encontrado com locate';
      //101: TextoDeErro := '101 O Texto do Historico esta vazio';
      102: TextoDeErro := '102 Nao ha texto SQL a executar - Digite o que vai pesquisar';
      //103: TextoDeErro := '103 A tabela de Historicos esta vazia';
      //104: TextoDeErro := '104 A tabela de Historicos NAO esta vazia';
      //105: TextoDeErro := '105 O arquivo Historic.txt anterior foi excluido';
      //106: TextoDeErro := '106 O C�digo do Hist�rico � sempre maior do que 0 (zero)';
      107: TextoDeErro := '107 O C�digo tem que ser um n�mero inteiro maior do que zero';
      //108: TextoDeErro := '108 Codigo do Historico n�o encontrado com Lookup';
      109: TextoDeErro := '109 O Texto est� vazio';
      110: TextoDeErro := '110 O Texto n�o representa um numero inteiro positivo';
      111: TextoDeErro := '111 Erro ao aplicar Apply Updates';

      200: TextoDeErro := '200 Codigo Reduzido N�O encontrado';
      201: TextoDeErro := '201 O C�digo Reduzido � sempre maior do que 0 (zero)';
      202: TextoDeErro := '202 O C�digo Reduzido n�o pode ser menor do que zero';
      203: TextoDeErro := '203 O C�digo Reduzido tem que ser um n�mero inteiro maior do que zero';
      204: TextoDeErro := '204 C�digo Cont�bil N�O encontrado';
      205: TextoDeErro := '205 Apenas n�meros s�o permitidos para pesquisar o c�digo reduzido de uma conta';

      400: TextoDeErro := '400 Clave N�O encontrada';
      407: TextoDeErro := '407 A Clave tem que ser um n�mero inteiro maior do que zero';
      408: TextoDeErro := '408 A tabela de Lancamentos est� vazia';
      409: TextoDeErro := '409 A tabela de Lancamentos filtrada pelo CNPF est� vazia';

      end;
end;

function TLancamentos.CopiarParaTabelaAuxiliar: Integer;
begin
  CopiarParaTabelaAuxiliar := 0;

  //DataModule1Basico.SQLDataSetLancAux.Close;
  //DataModule1Basico.ClientDataSetLancAux.CommandText := 'select * from lancamaux order by clave';
  //DataModule1Basico.ClientDataSetLancAux.Open;

  if DataModule1Basico.SQLDataSetLancam.Active = false then
    DataModule1Basico.SQLDataSetLancam.Active := true;

  DataModule1Basico.SQLDataSetLancam.First;

  while DataModule1Basico.SQLDataSetLancam.Eof = false do
  begin
    //-------------------------------------------------------
    DataModule1Basico.ClientDataSetLancAux.Append;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('Clave').AsInteger              :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('Clave').AsInteger ;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('DataLancam').AsString          :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('DataLancam').AsString;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('DebitoReduzido').AsInteger     :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('DebitoReduzido').AsInteger;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('DebitoLongo').AsString         :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('DebitoLongo').AsString;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('CreditoReduzido').AsInteger    :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('CreditoReduzido').AsInteger;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('CreditoLongo').AsString        :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('CreditoLongo').AsString;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorDebito').AsCurrency       :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('ValorDebito').AsCurrency;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorCredito').AsCurrency      :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('ValorCredito').AsCurrency;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('CodigoHistorico').AsInteger    :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('CodigoHistorico').AsInteger;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('Complemento').AsString         :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('Complemento').AsString;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('NaoPrimeiraFormula').AsInteger :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('NaoPrimeiraFormula').AsInteger;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('NomeContaDebito').AsString     :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('NomeContaDebito').AsString;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('NomeContaCredito').AsString    :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('NomeContaCredito').AsString;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('TextoCodigoHistorio').AsString :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('TextoCodigoHistorio').AsString;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorPartida').AsString        :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('ValorPartida').AsString;

    DataModule1Basico.ClientDataSetLancAux.Post;
    //-------------------------------------------------------
    DataModule1Basico.SQLDataSetLancam.Next;
  end;

  try
      DataModule1Basico.ClientDataSetLancAux.ApplyUpdates(0)
  except
      CopiarParaTabelaAuxiliar := 504;
  end;


end;


function TLancamentos.AlterarDataGlobalmente(strCNPF: AnsiString; strDataAtual: ansiString;
  strDataNova: AnsiString): Integer;
var
   intCNPF: Integer;
begin
  AlterarDataGlobalmente := 0;
  intCNPF := StrToInt(strCNPF);

  DataModule1Basico.ClientDataSetLancam.First; // .SQLDataSetLancam.First;

  while DataModule1Basico.ClientDataSetLancam.Eof = false do
  begin
    //-------------------------------------------------------
    DataModule1Basico.ClientDataSetLancam.Edit;

    if (DataModule1Basico.ClientDataSetLancam.FieldByName('DataLancam').AsString = Trim(strDataAtual)) and
       (DataModule1Basico.ClientDataSetLancam.FieldByName('NaoPrimeiraFormula').AsInteger = intCNPF) then
    begin
       DataModule1Basico.ClientDataSetLancam.FieldByName('DataLancam').AsString := strDataNova;
       DataModule1Basico.ClientDataSetLancam.Post;
    end
    else
    begin
       AlterarDataGlobalmente := 410;
       Exit;
    end;

    //-------------------------------------------------------
    DataModule1Basico.ClientDataSetLancam.Next;
  end;

  try
      DataModule1Basico.ClientDataSetLancam.ApplyUpdates(0)
  except
      AlterarDataGlobalmente := 411;
  end;

end;

function TLancamentos.SomarCreditosNPF(strNPF: AnsiString): Currency;
var
  curSomaCredito: Currency;
begin
  SomarCreditosNPF := 0;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select sum(valorCredito) as SomaCredito from lancamentos where naoprimeiraformula = ' + Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  curSomaCredito := DataModule1AuxiliarCLX.SQLDataSetLancamSecund.fieldbyname('SomaCredito').AsCurrency;
  SomarCreditosNPF  := curSomaCredito;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos where naoprimeiraformula = ' + Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;
  //..................................................


end;

function TLancamentos.SomarDebitosNPF(strNPF: AnsiString): Currency;
var
  curSomaDebito: Currency;
begin
  SomarDebitosNPF := 0;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select sum(valorDebito) as SomaDebito from lancamentos where naoprimeiraformula = ' + Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  curSomaDebito  := DataModule1AuxiliarCLX.SQLDataSetLancamSecund.fieldbyname('SomaDebito').AsCurrency;

  SomarDebitosNPF := curSomaDebito;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos where naoprimeiraformula = ' + Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;
  //..................................................


end;

function TLancamentos.ExcluirRegistroMultiplo(
  strCNPF: AnsiString): Integer;
begin
  ExcluirRegistroMultiplo := 0;
  //---------------------------------------------------------------------
  try
     DataModule1Basico.SQLDataSetLancam.Close;
     DataModule1Basico.SQLDataSetLancam.CommandType := ctQuery;
     DataModule1Basico.SQLDataSetLancam.CommandText := 'DELETE FROM lancamentos where naoprimeiraformula = ' + Trim(strCNPF);
     DataModule1Basico.SQLDataSetLancam.ExecSQL;
  except
     ExcluirRegistroMultiplo := 412;
     Exit;
  end;

  try
    DataModule1Basico.SQLDataSetLancam.Close;
    DataModule1Basico.SQLDataSetLancam.CommandText := 'select * from lancamentos where naoprimeiraformula = ' + Trim(strCNPF);
    DataModule1Basico.SQLDataSetLancam.Open;
  except
     ExcluirRegistroMultiplo := 413;
     Exit;
  end;
  //..................................................

  DataModule1Basico.ClientDataSetLancam.Refresh;

end;

function TLancamentos.ApurarSaldoInicial: Currency;
var
  curSaldoInicial: Currency;
begin
  (*
  SomarDebitos := 0;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select sum(valorDebito) as SomaDebito from lancamentos where naoprimeiraformula = ' + Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  curSomaDebito  := DataModule1AuxiliarCLX.SQLDataSetLancamSecund.fieldbyname('SomaDebito').AsCurrency;
  SomarDebitos := curSomaDebito;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos where naoprimeiraformula = ' + Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;
  //..................................................

  *)

end;

function TLancamentos.SomarCredito: Currency;
var
  curSomaCredito: Currency;         //14/08/2003
begin
  SomarCredito := 0;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select sum(valorCredito) as SomaCredito from lancamentos';
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  curSomaCredito  := DataModule1AuxiliarCLX.SQLDataSetLancamSecund.fieldbyname('SomaCredito').AsCurrency;

  SomarCredito := curSomaCredito;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos'; // where naoprimeiraformula = ' + Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;
  //..................................................

end;

function TLancamentos.SomarDebitos: Currency;
var
  curSomaDebito: Currency;
begin
  SomarDebitos := 0;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select sum(valorDebito) as SomaDebito from lancamentos'; // where naoprimeiraformula = ' + Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  curSomaDebito  := DataModule1AuxiliarCLX.SQLDataSetLancamSecund.fieldbyname('SomaDebito').AsCurrency;

  SomarDebitos := curSomaDebito;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos'; // where naoprimeiraformula = ' + Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;
  //..................................................


end;

function TLancamentos.SomatorioDeLancamentosCreditos(strClaveInicial,
  strClaveFinal: AnsiString): Currency;
var
  curSomaCredito: Currency;
begin
  SomatorioDeLancamentosCreditos := 0;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select sum(valorCredito) as SomaCredito from lancamentos where clave >= ' + Trim(strClaveInicial) + ' and clave <= ' + Trim(strClaveFinal);
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  curSomaCredito  := DataModule1AuxiliarCLX.SQLDataSetLancamSecund.fieldbyname('SomaCredito').AsCurrency;

  SomatorioDeLancamentosCreditos := curSomaCredito;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos';
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;
  //..................................................


end;

function TLancamentos.SomatorioDeLancamentosDebitos(strClaveInicial,
  strClaveFinal: AnsiString): Currency;
var
  curSomaDebito: Currency;
begin
  SomatorioDeLancamentosDebitos := 0;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select sum(valorDebito) as SomaDebito from lancamentos where clave >= ' + Trim(strClaveInicial) + ' and clave <= ' + Trim(strClaveFinal);
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  curSomaDebito  := DataModule1AuxiliarCLX.SQLDataSetLancamSecund.fieldbyname('SomaDebito').AsCurrency;

  SomatorioDeLancamentosDebitos := curSomaDebito;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos'; // where naoprimeiraformula = ' + Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;
  //..................................................


end;

procedure TLancamentos.ReinicializarTabela;
begin

  DataModule1Basico.SQLDataSetLancam.Close;
  DataModule1Basico.SQLDataSetLancam.CommandType := ctQuery;
  DataModule1Basico.SQLDataSetLancam.CommandText := 'SELECT * FROM LANCAMENTOS ';
  DataModule1Basico.SQLDataSetLancam.Open;

  DataModule1Basico.ClientDataSetLancam.Close;
  DataModule1Basico.ClientDataSetLancam.Open;


  //DataModule1Basico.ClientDataSetLancam.Refresh;

end;

function TLancamentos.FiltrarPorClaves(strClaveInicial,
  strClaveFinal: AnsiString): Integer;
begin
  FiltrarPorClaves := 0;

  if DataModule1Basico.ClientDataSetLancam.RecordCount > 0 then
  else
  begin
     //'408 A tabela de Lancamentos est� vazia';
     FiltrarPorClaves := 408;
     exit;
  end;
  //------------------------------------------------

  DataModule1Basico.SQLDataSetLancam.Close;
  DataModule1Basico.SQLDataSetLancam.CommandType := ctQuery;
  DataModule1Basico.SQLDataSetLancam.CommandText := 'select * from lancamentos where clave >= ' + Trim(strClaveInicial) + ' and clave <= ' + Trim(strClaveFinal);
  DataModule1Basico.SQLDataSetLancam.Open;

  DataModule1Basico.ClientDataSetLancam.Refresh;

  if DataModule1Basico.ClientDataSetLancam.RecordCount > 0 then
  else
  begin
     //415 A tabela de Lancamentos filtrada por Clave Inicial e Clave Final est� vazia';
     FiltrarPorClaves := 415;
     exit;
  end;


  //DataModule1Basico.ClientDataSetLancam.Refresh;


end;

function TLancamentos.PesquisarNoComplementoDoHistorico(
  strComplemento: AnsiString): Integer;

begin
  PesquisarNoComplementoDoHistorico := 0;

  DataModule1Basico.SQLDataSetLancam.Close;
  DataModule1Basico.SQLDataSetLancam.CommandText := 'select * from lancamentos where Upper(complemento) like Upper(''%' + Trim(strComplemento) + '%'')' ;
  DataModule1Basico.SQLDataSetLancam.Open;

  DataModule1Basico.ClientDataSetLancam.Refresh;


end;

function TLancamentos.FiltrarPorDatas(strDataInicial,
  strDataFinal: AnsiString): Integer;
var
  strDataAuxiliar: AnsiString;

begin
  FiltrarPorDatas := 0;

  strDataAuxiliar := '';
  strDataAuxiliar := Copy(strDataInicial,4,3) + Copy(strDataInicial,1,3) + Copy(strDataInicial,7,4);
  strDataInicial  := strDataAuxiliar;

  strDataAuxiliar := '';
  strDataAuxiliar := Copy(strDataFinal,4,3) + Copy(strDataFinal,1,3) + Copy(strDataFinal,7,4);
  strDataFinal    := strDataAuxiliar;

  if DataModule1Basico.ClientDataSetLancam.RecordCount > 0 then
  else
  begin
     //'408 A tabela de Lancamentos est� vazia';
     FiltrarPorDatas := 408;
     exit;
  end;
  //------------------------------------------------

  DataModule1Basico.SQLDataSetLancam.Close;
  DataModule1Basico.SQLDataSetLancam.CommandType := ctQuery;
  DataModule1Basico.SQLDataSetLancam.CommandText := 'select * from lancamentos where datalancam >= cast(''' + Trim(strDataInicial) + ''' as date) and datalancam <= cast(''' + Trim(strDataFinal) + ''' as date) ';
  DataModule1Basico.SQLDataSetLancam.Open;

  DataModule1Basico.ClientDataSetLancam.Refresh;

  if DataModule1Basico.ClientDataSetLancam.RecordCount > 0 then
  else
  begin
     //'416 A tabela de Lancamentos filtrada por Data Inicial e Data Final est� vazia'
     FiltrarPorDatas := 416;
     exit;
  end;

end;

function TLancamentos.CopiarComoMolde(strDataNova: AnsiString;
  intClaveMaximaExistente: Integer): Integer;
var
  intNovaClave:   Integer;
  intNaoPrimeira: Integer;
begin
  CopiarComoMolde := 0;
  intNovaClave    := intClaveMaximaExistente;
  intNaoPrimeira  := intClaveMaximaExistente + 1;

  DataModule1Basico.SQLDataSetLancam.First;

  while DataModule1Basico.SQLDataSetLancam.Eof = false do
  begin
    //-------------------------------------------------------
    DataModule1Basico.ClientDataSetLancAux.Append;

    intNovaClave := intNovaClave + 1;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('Clave').AsInteger              :=
       intNovaClave ; //DataModule1Basico.SQLDataSetLancam.FieldByName('Clave').AsInteger ;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('DataLancam').AsString          :=
       Trim(strDataNova); //DataModule1Basico.SQLDataSetLancam.FieldByName('DataLancam').AsString;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('DebitoReduzido').AsInteger     :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('DebitoReduzido').AsInteger;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('DebitoLongo').AsString         :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('DebitoLongo').AsString;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('CreditoReduzido').AsInteger    :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('CreditoReduzido').AsInteger;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('CreditoLongo').AsString        :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('CreditoLongo').AsString;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorDebito').AsCurrency       :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('ValorDebito').AsCurrency;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorCredito').AsCurrency      :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('ValorCredito').AsCurrency;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('CodigoHistorico').AsInteger    :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('CodigoHistorico').AsInteger;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('Complemento').AsString         :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('Complemento').AsString;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('NaoPrimeiraFormula').AsInteger :=
       intNaoPrimeira; //DataModule1Basico.SQLDataSetLancam.FieldByName('NaoPrimeiraFormula').AsInteger;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('NomeContaDebito').AsString     :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('NomeContaDebito').AsString;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('NomeContaCredito').AsString    :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('NomeContaCredito').AsString;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('TextoCodigoHistorio').AsString :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('TextoCodigoHistorio').AsString;

    DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorPartida').AsString        :=
       DataModule1Basico.SQLDataSetLancam.FieldByName('ValorPartida').AsString;

    DataModule1Basico.ClientDataSetLancAux.Post;
    //-------------------------------------------------------
    DataModule1Basico.SQLDataSetLancam.Next;
  end;

  try
      DataModule1Basico.ClientDataSetLancAux.ApplyUpdates(0)
  except
      CopiarComoMolde := 507; //'507 N�o gravou corretamente a c�pia do Lan�amento M�ltiplo antes de ser alterado para Molde';
  end;

end;

function TLancamentos.ConsultaSQLGenerica(
  strConsultaSQL: AnsiString): Integer;
var
  strTextoPrincipal: AnsiString;

begin
  ConsultaSQLGenerica := 0;

  if (Trim(strConsultaSQL) = '') or
     (Length(strConsultaSQL) < 1) then
  begin
     //'418 Faltou digitar o texto da Consulta SQL';
     ConsultaSQLGenerica := 418;
     Exit;
  end;

  strTextoPrincipal := Trim(strConsultaSQL);

  try
    DataModule1Basico.SQLDataSetLancam.Close;
    DataModule1Basico.SQLDataSetLancam.CommandType := ctQuery;
    DataModule1Basico.SQLDataSetLancam.CommandText := strTextoPrincipal; //'SELECT * FROM LANCAMENTOS ';
    DataModule1Basico.SQLDataSetLancam.Open;

    DataModule1Basico.ClientDataSetLancam.Close;
    DataModule1Basico.ClientDataSetLancam.Open;
  Except
    {'419 Erro na Consulta SQL';}
    ConsultaSQLGenerica := 419;
    exit;
  end;

end;

function TLancamentos.SomaMovimentoCreditoContaData(strConta,
  strDataInicial, strDataFinal: AnsiString): Currency;
var
  curSomaCredito:   Currency;
  strDataInicialUS: AnsiString;
  strDataFinalUS:   AnsiString;
  CalamGeral:       TCalamGeral;
  intConta:        Integer;

begin
  SomaMovimentoCreditoContaData := 0;
  CalamGeral :=      TCalamGeral.Create;
  FreeAndNil(CalamGeral);
  intConta := StrToInt(strConta);

  strDataInicialUS := CalamGeral.ConverterStringParaDataAmericana(Trim(strDataInicial));
  strDataFinalUS   := CalamGeral.ConverterStringParaDataAmericana(Trim(strDataFinal));


  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  if intConta > 0 then
  begin
    DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select sum(valorcredito) as SomaDebito  from lancamentos  where creditoreduzido = ' + strConta + ' and datalancam >= cast(' + QuotedStr(strDataInicialUS) + ' as date)   and datalancam <= cast(' + QuotedStr(strDataFinalUS)   + ' as date)';
  end
  else
  begin
    DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select sum(valorcredito) as SomaDebito  from lancamentos  where datalancam >= cast(' + QuotedStr(strDataInicialUS) + ' as date)   and datalancam <= cast(' + QuotedStr(strDataFinalUS)   + ' as date)';
  end;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  curSomaCredito  := DataModule1AuxiliarCLX.SQLDataSetLancamSecund.fieldbyname('SomaDebito').AsCurrency;

  SomaMovimentoCreditoContaData := curSomaCredito;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos'; // where naoprimeiraformula = ' + Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;
  //..................................................
  FreeAndNil(CalamGeral);


end;

function TLancamentos.SomaMovimentoDebitoContaData(strConta,
  strDataInicial, strDataFinal: AnsiString): Currency;
var
  curSomaDebito: Currency;
  strDataInicialUS: AnsiString;
  strDataFinalUS:   AnsiString;
  CalamGeral:      TCalamGeral;
  intConta:        Integer;

begin
  SomaMovimentoDebitoContaData := 0;
  CalamGeral :=      TCalamGeral.Create;
  FreeAndNil(CalamGeral);

  intConta := StrToInt(strConta);

  strDataInicialUS := CalamGeral.ConverterStringParaDataAmericana(Trim(strDataInicial));
  strDataFinalUS   := CalamGeral.ConverterStringParaDataAmericana(Trim(strDataFinal));


(*
select sum(valordebito)
from lancamentos
where debitoreduzido = 181
and datalancam >= cast('01/01/2001' as date)
and datalancam <= cast('12/31/2001' as date)

'select sum(valordebito) from lancamentos
 where debitoreduzido = ' + strConta + //181
' and datalancam >= cast(' + QuotedStr(strDataInicialUS) + ' as date)
  and datalancam <= cast(' + QuotedStr(strDataFinalUS)   + ' as date)'

'select sum(valordebito) from lancamentos  where debitoreduzido = ' + strConta + ' and datalancam >= cast(' + QuotedStr(strDataInicialUS) + ' as date)   and datalancam <= cast(' + QuotedStr(strDataFinalUS)   + ' as date)'


'select sum(valorDebito) as SomaDebito from lancamentos
where clave >= ' + Trim(strClaveInicial) + ' and clave <= ' + Trim(strClaveFinal);

*)

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  if intConta > 0 then
  begin
    DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select sum(valordebito) as SomaDebito  from lancamentos  where debitoreduzido = ' + strConta + ' and datalancam >= cast(' + QuotedStr(strDataInicialUS) + ' as date)   and datalancam <= cast(' + QuotedStr(strDataFinalUS)   + ' as date)';
  end
  else
  begin
    DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select sum(valordebito) as SomaDebito  from lancamentos  where  datalancam >= cast(' + QuotedStr(strDataInicialUS) + ' as date)   and datalancam <= cast(' + QuotedStr(strDataFinalUS)   + ' as date)';
  end;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  curSomaDebito  := DataModule1AuxiliarCLX.SQLDataSetLancamSecund.fieldbyname('SomaDebito').AsCurrency;

  SomaMovimentoDebitoContaData := curSomaDebito;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos'; // where naoprimeiraformula = ' + Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;
  //..................................................
  FreeAndNil(CalamGeral);

end;

function TLancamentos.SomaSaldoFinalContaData(strConta, strDataInicial,
  strDataFinal: AnsiString): Currency;
begin

end;

function TLancamentos.SomaSaldoInicalContaData(strConta, strDataInicial,
  strDataFinal: AnsiString): Currency;
var
  curSomaDebito:    Currency;
  curSomaCredito:   Currency;
  strDataInicialUS: AnsiString;
  strDataFinalUS:   AnsiString;
  CalamGeral:       TCalamGeral;
  intConta:        Integer;

begin
  SomaSaldoInicalContaData := 0;
  CalamGeral :=      TCalamGeral.Create;
  intConta := StrToInt(strConta);

  strDataInicialUS := CalamGeral.ConverterStringParaDataAmericana(Trim(strDataInicial));
  strDataFinalUS   := CalamGeral.ConverterStringParaDataAmericana(Trim(strDataFinal));

  //---------------------- Soma debito inicial ---------------------------------
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  if intConta > 0 then
  begin
    DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select sum(valordebito) as SomaDebito  from lancamentos  where debitoreduzido = ' + strConta + ' and datalancam < cast(' + QuotedStr(strDataInicialUS) + ' as date) '; //   and datalancam <= cast(' + QuotedStr(strDataFinalUS)   + ' as date)';
  end
  else
  begin
    DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select sum(valordebito) as SomaDebito  from lancamentos  where datalancam < cast(' + QuotedStr(strDataInicialUS) + ' as date) ';
  end;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  curSomaDebito  := DataModule1AuxiliarCLX.SQLDataSetLancamSecund.fieldbyname('SomaDebito').AsCurrency;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos'; // where naoprimeiraformula = ' + Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  //--------------------- soma credito inicial --------------------------------------------

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  if intConta > 0 then
  begin
    DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select sum(valorcredito) as SomaDebito  from lancamentos  where creditoreduzido = ' + strConta + ' and datalancam < cast(' + QuotedStr(strDataInicialUS) + ' as date) '; //  and datalancam <= cast(' + QuotedStr(strDataFinalUS)   + ' as date)';
  end
  else
  begin
    DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select sum(valorcredito) as SomaDebito  from lancamentos  where  datalancam < cast(' + QuotedStr(strDataInicialUS) + ' as date) ';
  end;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  curSomaCredito  := DataModule1AuxiliarCLX.SQLDataSetLancamSecund.fieldbyname('SomaDebito').AsCurrency;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos'; // where naoprimeiraformula = ' + Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  //..................................................
  SomaSaldoInicalContaData := CurSomaDebito - curSomaCredito;

  FreeAndNil(CalamGeral);


end;

function TLancamentos.FiltrarPorDatasEConta(strConta, strDataInicial,
  strDataFinal: AnsiString): Integer;
var
  strDataAuxiliar: AnsiString;
  intConta:        Integer;

begin
  FiltrarPorDatasEConta := 0;
  intConta := StrToInt(Trim(strConta));

  strDataAuxiliar := '';
  strDataAuxiliar := Copy(strDataInicial,4,3) + Copy(strDataInicial,1,3) + Copy(strDataInicial,7,4);
  strDataInicial  := strDataAuxiliar;

  strDataAuxiliar := '';
  strDataAuxiliar := Copy(strDataFinal,4,3) + Copy(strDataFinal,1,3) + Copy(strDataFinal,7,4);
  strDataFinal    := strDataAuxiliar;

  if DataModule1Basico.ClientDataSetLancam.RecordCount > 0 then
  else
  begin
     //'408 A tabela de Lancamentos est� vazia';
     FiltrarPorDatasEConta := 408;
     exit;
  end;
  //------------------------------------------------

  DataModule1Basico.SQLDataSetLancam.Close;
  DataModule1Basico.SQLDataSetLancam.CommandType := ctQuery;
  if intConta > 0 then
  begin
    DataModule1Basico.SQLDataSetLancam.CommandText := 'select * from lancamentos where (debitoreduzido = ' + Trim(strConta) + ' or creditoreduzido = ' + Trim(strConta) + ' ) and datalancam >= cast(''' + Trim(strDataInicial) + ''' as date) and datalancam <= cast(''' + Trim(strDataFinal) + ''' as date) ';
  end
  else
  begin
    DataModule1Basico.SQLDataSetLancam.CommandText := 'select * from lancamentos where  datalancam >= cast(''' + Trim(strDataInicial) + ''' as date) and datalancam <= cast(''' + Trim(strDataFinal) + ''' as date) ';
  end;
  DataModule1Basico.SQLDataSetLancam.Open;

  DataModule1Basico.ClientDataSetLancam.Close;// .Refresh;
  DataModule1Basico.ClientDataSetLancam.Open;

  if DataModule1Basico.ClientDataSetLancam.RecordCount > 0 then
  else
  begin
     //'416 A tabela de Lancamentos filtrada por Data Inicial e Data Final est� vazia'
     FiltrarPorDatasEConta := 416;
     exit;
  end;


end;

function TLancamentos.VerificarSeETabelaLancamentos: Integer;
begin
  VerificarSeETabelaLancamentos := 0;

  //=================================================================

  if DataModule1Basico.ClientDataSetLancam.Fields.Count = 15 then
  begin
  end
  else
  begin
    // 420: TextoDeErro := '420 Contagem de Campos n�o confere com o esperado';
    VerificarSeETabelaLancamentos := 420;
    //ShowMessage('420 Contagem de Campos n�o confere com o esperado');
    Exit;
  end;

  if
    (UpperCase(DataModule1Basico.ClientDataSetLancam.Fields[ 0].DisplayName) = UpperCase('Clave'))               and
    (UpperCase(DataModule1Basico.ClientDataSetLancam.Fields[ 1].DisplayName) = UpperCase('DataLancam'))          and
    (UpperCase(DataModule1Basico.ClientDataSetLancam.Fields[ 2].DisplayName) = UpperCase('DebitoReduzido'))      and
    (UpperCase(DataModule1Basico.ClientDataSetLancam.Fields[ 3].DisplayName) = UpperCase('DebitoLongo'))         and
    (UpperCase(DataModule1Basico.ClientDataSetLancam.Fields[ 4].DisplayName) = UpperCase('CreditoReduzido'))     and
    (UpperCase(DataModule1Basico.ClientDataSetLancam.Fields[ 5].DisplayName) = UpperCase('CreditoLongo'))        and
    (UpperCase(DataModule1Basico.ClientDataSetLancam.Fields[ 6].DisplayName) = UpperCase('ValorDebito'))         and
    (UpperCase(DataModule1Basico.ClientDataSetLancam.Fields[ 7].DisplayName) = UpperCase('ValorCredito'))        and
    (UpperCase(DataModule1Basico.ClientDataSetLancam.Fields[ 8].DisplayName) = UpperCase('CodigoHistorico'))     and
    (UpperCase(DataModule1Basico.ClientDataSetLancam.Fields[ 9].DisplayName) = UpperCase('Complemento'))         and
    (UpperCase(DataModule1Basico.ClientDataSetLancam.Fields[10].DisplayName) = UpperCase('NaoPrimeiraFormula'))  and
    (UpperCase(DataModule1Basico.ClientDataSetLancam.Fields[11].DisplayName) = UpperCase('NomeContaDebito'))     and
    (UpperCase(DataModule1Basico.ClientDataSetLancam.Fields[12].DisplayName) = UpperCase('NomeContaCredito'))    and
    (UpperCase(DataModule1Basico.ClientDataSetLancam.Fields[13].DisplayName) = UpperCase('TextoCodigoHistorio')) and
    (UpperCase(DataModule1Basico.ClientDataSetLancam.Fields[14].DisplayName) = UpperCase('ValorPartida'))        then
    begin
       VerificarSeETabelaLancamentos := 0;
       //ShowMessage('Nomes de campos conferem');
    end
    else
    begin
      // 421: TextoDeErro := '420 Nomes dos Campos n�o conferem com os da tabela Lancamentos';
      VerificarSeETabelaLancamentos := 421;
      //ShowMessage('421 Nomes dos Campos n�o conferem com os da tabela Lancamentos');
    end;

//=================================================================

end;

function TLancamentos.ExportarParaImportarEmPlanilha(strNomeDoArquivo,
  strConsultaSQL: AnsiString): Integer;
var
  intI:              Integer;
  intFieldsCount:    Integer;
  ansArquivExport:   AnsiString;
  ArquivoTexto:      TextFile;
  //strConsultaSQL:    AnsiString;
  strTextoPrincipal: AnsiString;

begin
  //===============================================================
    ExportarParaImportarEmPlanilha := 0;
    //strConsultaSQL    := memPesquisarSQL.Text;
    strTextoPrincipal := Trim(strConsultaSQL);

    if (Trim(strNomeDoArquivo) = '') or
     (Length(strConsultaSQL) < 1) then
    begin
     //'423 O nome do arquivo texto a gravar estava vazio';
     ExportarParaImportarEmPlanilha := 423;
     Exit;
    end;

    if (Trim(strConsultaSQL) = '') or
     (Length(strConsultaSQL) < 1) then
    begin
     //'418 Faltou digitar o texto da Consulta SQL';
     //ShowMessage('418 Faltou digitar o texto da Consulta SQL');
     ExportarParaImportarEmPlanilha := 418;
     Exit;
    end;

    try
      DataModule1Basico.SQLDataSetLancam.Close;
      DataModule1Basico.SQLDataSetLancam.CommandType := ctQuery;
      DataModule1Basico.SQLDataSetLancam.CommandText := strTextoPrincipal; //'SELECT * FROM LANCAMENTOS ';
      DataModule1Basico.SQLDataSetLancam.Open;

      DataModule1Basico.ClientDataSetLancam.Close;
      DataModule1Basico.ClientDataSetLancam.Open;
    Except
      {'419 Erro na Consulta SQL';}
      //ShowMessage('419 Erro na Consulta SQL');
      ExportarParaImportarEmPlanilha := 419;
      exit;
    end;
  //===============================================================

  AssignFile(ArquivoTexto,strNomeDoArquivo); //'PlanilhaPara.txt');
  Rewrite(ArquivoTexto);

  if DataModule1Basico.ClientDataSetLancam.RecordCount < 1 then
  begin
    //ShowMessage('422 A tabela criada pela consulta est� vazia');
    ExportarParaImportarEmPlanilha := 422;
    CloseFile(ArquivoTexto);
    Exit;
  end;

  intFieldsCount  := DataModule1Basico.ClientDataSetLancam.Fields.Count;
  ansArquivExport := '';

  for intI := 0 to (intFieldsCount -1) do
  begin
    ansArquivExport := ansArquivExport +
      UpperCase(DataModule1Basico.ClientDataSetLancam.Fields[intI].DisplayName) +
      '|';
  end;
  Writeln(ArquivoTexto,ansArquivExport);

  DataModule1Basico.ClientDataSetLancam.First;

  while DataModule1Basico.ClientDataSetLancam.Eof = false do
  begin
    ansArquivExport := '';
    for intI := 0 to (intFieldsCount -1) do
    begin
      if DataModule1Basico.ClientDataSetLancam.Fields[intI].IsNull = true then
      begin
         ansArquivExport := ansArquivExport + ' |';
      end
      else
      begin
         ansArquivExport := ansArquivExport + Trim(DataModule1Basico.ClientDataSetLancam.Fields[intI].AsString) + '|';
      end;
    end;
    Writeln(ArquivoTexto,ansArquivExport);
    DataModule1Basico.ClientDataSetLancam.Next;
  end;

  CloseFile(ArquivoTexto);


end;

function TLancamentos.ExportarLancamentoMultiplo(
  strCodigoNPF: AnsiString): Integer;
var
   intContagemDeCampos: Integer;
   intI:                Integer;
   ansArquivExport:     AnsiString;
   ArquivoTexto:        TextFile;
   CalamGeral:          TCalamGeral;
   intErro:            Integer;

begin
   ExportarLancamentoMultiplo := 0;

   //----------------------------------------------------------------
   // Verificar se se trata de numero inteiro positivo
   CalamGeral := TCalamGeral.Create;
   intErro := CalamGeral.ConferirNumeroInteiro(Trim(strCodigoNPF));
   if intErro > 0 then
   begin
     ExportarLancamentoMultiplo := intErro;
     FreeAndNil(CalamGeral);
     Exit;
   end;
   //----------------------------------------------------------------
   ansArquivExport := '';

   AssignFile(ArquivoTexto,'Lancamen.txt');

   Rewrite(ArquivoTexto);

   //...................................
   DataModule1Basico.SQLDataSetLancam.Active := false;
   DataModule1Basico.SQLDataSetLancam.CommandText := 'Select * From Lancamentos where naoprimeiraformula = ' + Trim(strCodigoNPF) + ' Order By clave';
   DataModule1Basico.SQLDataSetLancam.Active := true;

   if DataModule1Basico.SQLDataSetLancam.IsEmpty = true then //.RecordCount = 0 then
   begin
      ExportarLancamentoMultiplo := 408; // '408 A tabela de Lancamentos est� vazia'
      FreeAndNil(CalamGeral);
      CloseFile(ArquivoTexto);
      Exit;
   end;

   intContagemDeCampos := DataModule1Basico.SQLDataSetLancam.FieldCount;

   DataModule1Basico.SQLDataSetLancam.First;
   while DataModule1Basico.SQLDataSetLancam.Eof = false do
   begin
     //-------------------------------------------------------
     ansArquivExport := '"';
     for intI := 0 to intContagemDeCampos - 1 do
     begin
       if DataModule1Basico.SQLDataSetLancam.Fields[intI].IsNull = true then
       begin
          ansArquivExport := ansArquivExport + ' ';
       end
       else
       begin
          ansArquivExport := ansArquivExport + Trim(DataModule1Basico.SQLDataSetLancam.Fields[intI].AsString);// + '^';
       end;
       if intI < intContagemDeCampos - 1 then
       begin
          ansArquivExport := ansArquivExport  + '^';
       end
       else
       begin
          ansArquivExport := ansArquivExport  + '"';
       end;

     end;
     //-------------------------------------------------------
     Writeln(ArquivoTexto,ansArquivExport);
     DataModule1Basico.SQLDataSetLancam.Next;
   end;
   FreeAndNil(CalamGeral);
   CloseFile(ArquivoTexto);


end;

function TLancamentos.ExportarLancamentosDeUmPeriodo(strDataInicial,
  strDataFinal: AnsiString): Integer;
var
   intContagemDeCampos: Integer;
   intI:                Integer;
   ansArquivExport:     AnsiString;
   ArquivoTexto:        TextFile;
   CalamGeral:          TCalamGeral;
   ParamVar:            TParamVar;

   dataDataLancamento: TDateTime;
   dataIniciodoriodo:  TDateTime;
   dataFimDoPeriodo:   TDateTime;
   intErro:            Integer;

   strDataInicialUS:   AnsiString;
   strDataFinalUS:     AnsiString;

begin
   ExportarLancamentosDeUmPeriodo := 0;
   //--------------- Conferir data inicial --------------------------
   // Se � data v�lida, e se est� dentro do per�odo cont�bil
   CalamGeral := TCalamGeral.Create;
   ParamVar   := TParamVar.Create;
   ParamVar.PovoarCampos;

   strDataInicial := CalamGeral.AjeitarData(Trim(strDataInicial));
   intErro := 0;
   intErro := CalamGeral.ConferirFormatoDeData(Trim(strDataInicial));
   if intErro > 0 then
   begin
     ExportarLancamentosDeUmPeriodo := intErro;
     //ShowMessage(CalamGeral.TextoDeErro(intErro));
     FreeAndNil(CalamGeral);
     FreeAndNil(ParamVar);
     intErro := 0;
     Exit;
   end;
   dataDataLancamento := StrToDate(Trim(strDataInicial));
   dataIniciodoriodo  := StrToDate(ParamVar.ansPeriodoContabilInicio);
   dataFimDoPeriodo   := StrToDate(ParamVar.ansPeriodoContabilFim);

   if (dataDataLancamento < dataIniciodoriodo) then
   begin
     ExportarLancamentosDeUmPeriodo :=  320; //'320 A Data Inicial � anterior ao in�cio do Per�odo Cont�bil'
     //ShowMessage('Data anterior ao in�cio do per�odo cont�bil');
     FreeAndNil(ParamVar);
     FreeAndNil(CalamGeral);
     Exit;
   end;

   if (dataDataLancamento > dataFimDoPeriodo) then
   begin
     ExportarLancamentosDeUmPeriodo := 321;//'321 A Data Inicial � posterior ao fim do Per�odo Cont�bil'
     //ShowMessage('Data posterior ao fim do per�odo cont�bil');
     FreeAndNil(ParamVar);
     FreeAndNil(CalamGeral);
     Exit;
   end;

   //--------------- Conferir a data final --------------------------
   // Se � data v�lida, e se est� dentro do per�odo cont�bil
   strDataFinal := CalamGeral.AjeitarData(Trim(strDataFinal));
   intErro := 0;
   intErro := CalamGeral.ConferirFormatoDeData(Trim(strDataFinal));
   if intErro > 0 then
   begin
     ExportarLancamentosDeUmPeriodo := intErro;
     //ShowMessage(CalamGeral.TextoDeErro(intErro));
     FreeAndNil(CalamGeral);
     FreeAndNil(ParamVar);
     intErro := 0;
     Exit;
   end;
   dataDataLancamento := StrToDate(Trim(strDataFinal));

   if (dataDataLancamento < dataIniciodoriodo) then
   begin
     ExportarLancamentosDeUmPeriodo :=  322; //'322 A Data Final � anterior ao in�cio do Per�odo Cont�bil'
     //ShowMessage('322 A Data Final � anterior ao in�cio do Per�odo Cont�bil');
     FreeAndNil(ParamVar);
     FreeAndNil(CalamGeral);
     Exit;
   end;

   if (dataDataLancamento > dataFimDoPeriodo) then
   begin
     ExportarLancamentosDeUmPeriodo := 323;//'323 A Data Final � posterior ao fim do Per�odo Cont�bil'
     //ShowMessage('323 A Data Final � posterior ao fim do Per�odo Cont�bil');
     FreeAndNil(ParamVar);
     FreeAndNil(CalamGeral);
     Exit;
   end;
   //-------------------- Converter para data US --------------------
   strDataInicialUS := CalamGeral.ConverterStringParaDataAmericana(strDataInicial);
   strDataFinalUS   := CalamGeral.ConverterStringParaDataAmericana(strDataFinal);


   //----------------------------------------------------------------
   ansArquivExport := '';

   AssignFile(ArquivoTexto,'Lancamen.txt');

   Rewrite(ArquivoTexto);

   //...................................
   DataModule1Basico.SQLDataSetLancam.Active := false;

   DataModule1Basico.SQLDataSetLancam.CommandText := 'Select * From Lancamentos where datalancam >= cast(' + QuotedStr(strDataInicialUS) + ' as date) and   datalancam <= cast(' + QuotedStr(strDataFinalUS) + ' as date) Order By clave';
   DataModule1Basico.SQLDataSetLancam.Active := true;

   if DataModule1Basico.SQLDataSetLancam.IsEmpty = true then //.RecordCount = 0 then
   begin
      ExportarLancamentosDeUmPeriodo := 408; // '408 A tabela de Lancamentos est� vazia'
      FreeAndNil(ParamVar);
      FreeAndNil(CalamGeral);
      CloseFile(ArquivoTexto);
      Exit;
   end;

   intContagemDeCampos := DataModule1Basico.SQLDataSetLancam.FieldCount;

   DataModule1Basico.SQLDataSetLancam.First;
   while DataModule1Basico.SQLDataSetLancam.Eof = false do
   begin
     //-------------------------------------------------------
     ansArquivExport := '"';
     for intI := 0 to intContagemDeCampos - 1 do
     begin
       if DataModule1Basico.SQLDataSetLancam.Fields[intI].IsNull = true then
       begin
          ansArquivExport := ansArquivExport + ' ';
       end
       else
       begin
          ansArquivExport := ansArquivExport + Trim(DataModule1Basico.SQLDataSetLancam.Fields[intI].AsString);// + '^';
       end;
       if intI < intContagemDeCampos - 1 then
       begin
          ansArquivExport := ansArquivExport  + '^';
       end
       else
       begin
          ansArquivExport := ansArquivExport  + '"';
       end;

     end;
     //-------------------------------------------------------
     //Write(F2, Ch);
     Writeln(ArquivoTexto,ansArquivExport);
     DataModule1Basico.SQLDataSetLancam.Next;
   end;
   FreeAndNil(ParamVar);
   FreeAndNil(CalamGeral);
   CloseFile(ArquivoTexto);


end;

function TLancamentos.ExportarTodaTabelaDeLancamentos: Integer;
var
   intContagemDeCampos: Integer;
   intI:                Integer;
   ansArquivExport:     AnsiString;
   ArquivoTexto:        TextFile;

begin
   ExportarTodaTabelaDeLancamentos := 0;
   ansArquivExport := '';

   AssignFile(ArquivoTexto,'Lancamen.txt');

   Rewrite(ArquivoTexto);

   //...................................
   DataModule1Basico.SQLDataSetLancam.Active := false;
   DataModule1Basico.SQLDataSetLancam.CommandText := 'Select * From Lancamentos Order By clave';
   DataModule1Basico.SQLDataSetLancam.Active := true;

   if DataModule1Basico.SQLDataSetLancam.IsEmpty = true then //.RecordCount = 0 then
   begin
      ExportarTodaTabelaDeLancamentos := 408; // '408 A tabela de Lancamentos est� vazia'
      CloseFile(ArquivoTexto);
      Exit;
   end;

   intContagemDeCampos := DataModule1Basico.SQLDataSetLancam.FieldCount;

   DataModule1Basico.SQLDataSetLancam.First;
   while DataModule1Basico.SQLDataSetLancam.Eof = false do
   begin
     //-------------------------------------------------------
     ansArquivExport := '"';
     for intI := 0 to intContagemDeCampos - 1 do
     begin
       if DataModule1Basico.SQLDataSetLancam.Fields[intI].IsNull = true then
       begin
          ansArquivExport := ansArquivExport + ' ';
       end
       else
       begin
          ansArquivExport := ansArquivExport + Trim(DataModule1Basico.SQLDataSetLancam.Fields[intI].AsString);// + '^';
       end;
       if intI < intContagemDeCampos - 1 then
       begin
          ansArquivExport := ansArquivExport  + '^';
       end
       else
       begin
          ansArquivExport := ansArquivExport  + '"';
       end;

     end;
     //-------------------------------------------------------
     //Write(F2, Ch);
     Writeln(ArquivoTexto,ansArquivExport);
     DataModule1Basico.SQLDataSetLancam.Next;
   end;
   CloseFile(ArquivoTexto);


end;
//------------------------- VerificarSeCodigoContabilDebitadoOuCreditado -----
function TLancamentos.VerificarSeCodigoContabilDebitadoOuCreditado(
  strCodigoContabil: AnsiString): Integer;
var
  strSQL: AnsiString;
  strCodigoClassificacao: AnsiString;
  intContaRegistro: Integer;

begin
  VerificarSeCodigoContabilDebitadoOuCreditado     := 0;
  intContaRegistro       := 0;
  strCodigoClassificacao := '';
  strCodigoClassificacao := strCodigoContabil;

  //select * from lancamentos
  //where debitolongo = '2.1.1.01.004'
  //or creditolongo = '2.1.1.01.004'

  strSQL := '';
  strSQL := strSQL + 'select * from lancamentos';
  strSQL := strSQL + ' where debitolongo = ' + QuotedStr(strCodigoClassificacao);  //6.1.1.%'
  strSQL := strSQL + ' or creditolongo = '   + QuotedStr(strCodigoClassificacao);

  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Close;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandText := strSQL; //'select max(codigoreduzido) from planodecontas';
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Open;

  DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Refresh;
  intContaRegistro := DataModule1AuxiliarCLX.ClientDataSetPlanContAux.RecordCount;

  if intContaRegistro > 0 then
  begin
    //TextoDeErro := 424 Existem lan�amentos a D�bito ou a Cr�dito para a Conta que se quer excluir';
    VerificarSeCodigoContabilDebitadoOuCreditado := 424;
  end
  else
  begin
    VerificarSeCodigoContabilDebitadoOuCreditado := 0;
  end;


  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Close;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandText := 'select * from planodecontas order by codigoreduzido';
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Open;


end;
//---------------------------------------------------------------------------


function TLancamentos.SomarTotalCreditoNPF: Currency;
var
  curSomaCredito: Currency;
begin
  SomarTotalCreditoNPF := 0;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select sum(valorCredito) as SomaCredito from lancamentos where naoprimeiraformula > 0';
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  curSomaCredito  := DataModule1AuxiliarCLX.SQLDataSetLancamSecund.fieldbyname('SomaCredito').AsCurrency;

  SomarTotalCreditoNPF := curSomaCredito;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos order by clave';
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;
  //..................................................

end;

function TLancamentos.SomarTotalDebitosNPF: Currency;
var
  curSomaDebito: Currency;
begin
  SomarTotalDebitosNPF := 0;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select sum(valorDebito) as SomaDebito from lancamentos where naoprimeiraformula > 0';
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  curSomaDebito  := DataModule1AuxiliarCLX.SQLDataSetLancamSecund.fieldbyname('SomaDebito').AsCurrency;

  SomarTotalDebitosNPF := curSomaDebito;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos order by clave';
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;
  //..................................................


end;

function TLancamentos.VerSeTabelaVazia: Boolean;
begin
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos order by clave';
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  if DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Bof = true and
     DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Eof = true then
  begin
    VerSeTabelaVazia := true;
  end
  else
  begin
    VerSeTabelaVazia := false;
  end;

end;

function TLancamentos.BatimentoValorPartidaContraDebOuCred: AnsiString;
var
  strValorPartida: AnsiString;
  ansValorPartida: AnsiString;
  curValorPartida: Currency;
  curValorDebito:  Currency;
  curValorCredito: Currency;

  CalamGeral:      TCalamGeral;
  strRichTextBox1: AnsiString;
  vbCrLf:          AnsiString;

begin
  vbCrLf := #13+#10;
  BatimentoValorPartidaContraDebOuCred := 'Sem Erro'; //'0';

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos order by clave';
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.First;

  CalamGeral := TCalamGeral.Create;
  strRichTextBox1 := 'Sem Erro'; //'';

  while DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Eof = false do
  begin
    strValorPartida := '';
    strValorPartida := DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('valorpartida').AsString; //.Recordset!valorpartida
//?    ansValorPartida := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strValorPartida);//Replace(Trim(strValorPartida), ",", ".")

    curValorPartida := StrToCurr(strValorPartida); //?StrToCurr(ansValorPartida);

    curValorDebito  :=  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('valordebito').AsCurrency; //Adodc1.Recordset!valordebito
    curValorCredito :=  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('valorcredito').AsCurrency; //Adodc1.Recordset!valorcredito

    //......................................................
    If DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('debitoreduzido').AsCurrency > 0 Then
    begin   // D>0
     If DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('creditoreduzido').AsCurrency > 0 Then
     begin  // C>0
      If (curValorPartida <> curValorDebito) And (curValorPartida <> curValorCredito) Then
      begin    //D<>X e C<>X
        strRichTextBox1 := strRichTextBox1 + 'Erro na Clave '
        + IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger)
        + ' Debito e Credito ' + CurrToStr(curValorPartida) + ' '
        + CurrToStr(curValorDebito) + ' ' + CurrToStr(curValorCredito) + vbCrLf;
      end
      Else
      begin   // Ou D<>X ou C<>X
        If (curValorPartida <> curValorDebito) Then
        begin   //D<>X
          strRichTextBox1 := strRichTextBox1 + 'Erro na Clave '
          + IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger)
          + ' Debito' + ' Debito e Credito ' + CurrToStr(curValorPartida) + ' '
          + CurrToStr(curValorDebito) + ' ' + CurrToStr(curValorCredito)  + vbCrLf;
        end
        Else
        begin   //C<>X
          If curValorPartida <> curValorCredito Then
          begin
            strRichTextBox1 := strRichTextBox1 + 'Erro na Clave '
            + IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger)
            + ' Credito' + ' Debito e Credito ' + CurrToStr(curValorPartida) + ' '
            + CurrToStr(curValorDebito) + ' ' + CurrToStr(curValorCredito)  + vbCrLf;
          end
        end
       End;
       If DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('naoprimeiraformula').AsInteger > 0 Then
       begin //
         strRichTextBox1 := strRichTextBox1 + 'Erro na Clave '
         + IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger )
         + ' CodigoNaoPrimeiraFormula teria que ser igual a zero'
         + ' ' + CurrToStr(curValorDebito) + ' ' + CurrtoStr(curValorCredito)  + vbCrLf;
       End //If
     End
     Else //D>0 C=0 Credito reduzido = 0
     begin
         If curValorPartida <> curValorDebito Then
         begin
           strRichTextBox1 := strRichTextBox1 + 'Erro na Clave '
           + IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger)
           + ' Debito' + ' Debito e Credito ' + CurrToStr(curValorPartida)
           + ' ' + CurrToStr(curValorDebito) + ' ' + CurrToStr(curValorCredito)  + vbCrLf;
         End; //If
         If DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('naoprimeiraformula').AsInteger = 0 Then
         begin
           strRichTextBox1 := strRichTextBox1 + 'Erro na Clave '
           + IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger)
           + ' Partida Multipla orf� - CNPF teria que ser maior que zero '
           + ' ' + CurrToStr(curValorDebito) + ' ' + CurrToStr(curValorCredito)  + vbCrLf;
         End //If
     End // Fim D>0 C=0
    End  // fim D>0
    Else //Debito reduzido = 0
    begin  //D=0

      If DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('creditoreduzido').AsInteger > 0 Then
      begin  //D=0 C>0
         If curValorPartida <> curValorCredito Then
         begin
           strRichTextBox1 := strRichTextBox1 + 'Erro na Clave '
           + IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger)
           + ' Credito' + ' Debito e Credito ' + CurrtoStr(curValorPartida)
           + ' ' + CurrToStr(curValorDebito) + ' ' + CurrToStr(curValorCredito)  + vbCrLf;
         End; //If
         If DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('naoprimeiraformula').AsInteger = 0 Then
         begin
           strRichTextBox1 := strRichTextBox1 + 'Erro na Clave '
           + IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger)
           + ' Partida Multipla orf� - CNPF teria que ser maior que zero' + ' '
           + CurrToStr(curValorDebito) + ' ' + CurrToStr(curValorCredito)  + vbCrLf;
         End
      End // If
      Else
      begin  //D=0 C=0
        strRichTextBox1 := strRichTextBox1 + 'Erro na Clave '
           + IntToStr(DataModule1AuxiliarCLX.SQLDataSetLancamSecund.FieldByName('clave').AsInteger)
           + ' D�bito e Cr�dito ambos com Valor Zero numa Partida Simples' + ' '
           + CurrToStr(curValorDebito) + ' ' + CurrToStr(curValorCredito)  + vbCrLf;
      End; // If
    end;
    //......................................................
    if Length(strRichTextBox1) > 1000 then
    begin
       strRichTextBox1 := Copy(strRichTextBox1,1,1000);
    end;
    //------------------------------------------------
    DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Next;
  end;
  BatimentoValorPartidaContraDebOuCred := strRichTextBox1;
  FreeAndNil(CalamGeral);

end;

function TLancamentos.ZerarValoresDoPlanoDeContas: Integer;
var
  intErro: Integer;
begin
  ZerarValoresDoPlanoDeContas := 0;
  DataModule1AuxiliarCLX.ClientDataSetPlanContAux.First;

  While DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Eof = False do
  begin
     DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Edit;

     DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('datainic').AsString        := DateToStr(Date);
     DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('datafin').AsString         := DateToStr(Date);
     DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldinicdeb').AsCurrency   := 0;
     DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldiniccred').AsCurrency  := 0;
     DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('movdeb').AsCurrency        := 0;
     DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('movcred').AsCurrency       := 0;
     DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfindeb').AsCurrency    := 0;
     DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfincred').AsCurrency   := 0;
     DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldoiniciacao').AsInteger := 0;

     DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Post;

     DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Next;

  End;
  intErro := DataModule1AuxiliarCLX.ClientDataSetPlanContAux.ApplyUpdates(0);
  if intErro > 0 then
  begin
    //'111 Erro ao aplicar Apply Updates'
    ZerarValoresDoPlanoDeContas := 111;
  end;

end;

function TLancamentos.VerificarCorrespondenciaCodReduzidoCodContabil: AnsiString;
var
  strMensagem: AnsiString;
  strTitulo:   AnsiString;
  intCodRed:   Integer;
  strCodRed:   AnsiString;
  intContador: Integer;
  intClave:    Integer;
  strCodLong:  AnsiString;

label
  proximo;

begin
  VerificarCorrespondenciaCodReduzidoCodContabil := 'Sem Erros';

  if (DataModule1AuxiliarCLX.ClientDataSetLancamSecund.Bof = true) and
     (DataModule1AuxiliarCLX.ClientDataSetLancamSecund.Eof = true) then
  begin
     //'408 A tabela de Lancamentos est� vazia';
     VerificarCorrespondenciaCodReduzidoCodContabil := '408 A tabela de Lancamentos est� vazia';
     Exit;
  end;
  //===========================================================================
  //Let iContador = 0
  //'---------------------------------------
  //Dim lngContarRegistros As Long
  //lngContarRegistros = 0

  //datLancamento.Recordset.MoveLast

  //ProgressBar1.Max = datLancamento.Recordset.RecordCount

  //datLancamento.Recordset.MoveFirst
  DataModule1AuxiliarCLX.ClientDataSetLancamSecund.First;
  //ProgressBar1.Visible = True

  //---------------------------------------

  //Do While Not datLancamento.Recordset.EOF
  while DataModule1AuxiliarCLX.ClientDataSetLancamSecund.Eof = false do
  begin
    intClave := DataModule1AuxiliarCLX.ClientDataSetLancamSecund.fieldbyName('clave').AsInteger;
    //------------ debito reduzido ----------------------
    strCodLong := DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('debitolongo').AsString;
    intCodRed  := DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('debitoreduzido').AsInteger;
    If intCodRed = 0 Then GoTo proximo;

    strCodRed  := IntToStr(intCodRed);//"codigoreduzido = " & lngCodRed '& " '"
    //datPlanCont.Recordset.FindFirst strCodRed

    if DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Locate('codigoreduzido', strCodRed, [loPartialKey]) = false then
    begin
      //If datPlanCont.Recordset.NoMatch Then
      //MsgBox "Debito: Erro na Clave " & Str(lngClave) & " - Codigo Reduzido n�o encontrado"
      VerificarCorrespondenciaCodReduzidoCodContabil := 'Debito: Erro na Clave ' + IntToStr(intClave) + ' - C�digo Reduzido n�o encontrado';
      Exit; // Sub
    End;// If

    If DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('debitolongo').AsString
       <> DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('codigodeclassificacao').AsString Then
    begin
      VerificarCorrespondenciaCodReduzidoCodContabil := 'Debito: Erro na Clave ' + IntToStr(intClave) + ' - C�digo Reduzido ' + IntToStr(intCodRed) + ' n�o corresponde ao C�digo de Classifica��o ' +strCodLong;
      Exit;
    End;

    If DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('tipodeconta').AsString <> 'A' Then
    begin
      VerificarCorrespondenciaCodReduzidoCodContabil := 'Debito: Erro na Clave ' + IntToStr(intClave) + ' - C�digo Reduzido ' + IntToStr(intCodRed) + ' n�o corresponde a conta ANALITICA';
      Exit;
    End;

    //------------ credito reduzido ----------------------
    strCodLong := DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('creditolongo').AsString;
    intCodRed  := DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('creditoreduzido').AsInteger;
    strCodRed  := IntToStr(intCodRed);

    If intCodRed = 0 Then GoTo proximo;
    //strCodRed = "codigoreduzido = " & lngCodRed '& " '"
    //datPlanCont.Recordset.FindFirst strCodRed

    //If datPlanCont.Recordset.NoMatch Then
    if DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Locate('codigoreduzido', strCodRed, [loPartialKey]) = false then
    begin
      VerificarCorrespondenciaCodReduzidoCodContabil := 'Credito: Erro na Clave ' + IntToStr(intClave) + ' - C�digo Reduzido n�o encontrado';
      Exit;
    End;

    If DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('creditolongo').AsString
       <> DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('codigodeclassificacao').AsString Then
    begin
      VerificarCorrespondenciaCodReduzidoCodContabil := 'Credito: Erro na Clave ' + IntToStr(intClave) + ' - C�digo Reduzido ' + IntToStr(intCodRed) + ' n�o corresponde ao C�digo de Classifica��o ' + strCodLong;
      Exit;
    End;

    If DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('tipodeconta').AsString <> 'A' Then
    begin
      VerificarCorrespondenciaCodReduzidoCodContabil := 'Cr�dito: Erro na Clave ' + IntToStr(intClave) + ' - C�digo Reduzido ' + IntToStr(intCodRed) + ' n�o corresponde a conta ANALITICA';
      Exit;
    End;

    //'---------------------------------------------
proximo:
     DataModule1AuxiliarCLX.ClientDataSetLancamSecund.Next;

  end;


      //'----------------------------------------
      //lngContarRegistros = lngContarRegistros + 1
      //ProgressBar1.Value = lngContarRegistros
      //'----------------------------------------
      //iContador = iContador + 1
      //If iContador > 50000 Then
      //  GoTo saida:
      //End If
  //Loop
  //ProgressBar1.Visible = False
//saida:
  //datLancamento.Refresh
  //MsgBox "Quantidade de Registros: " & Str(lngContarRegistros)
  //Exit;

  //===========================================================================

end;
//------------------------- Excluir Por faixa de Claves ------------
function TLancamentos.ExcluirFaixaDeRegistrosPorClave(intClaveInicial,
  intClaveFinal: Integer): Integer;
var
  intErro:         Integer;
  strSQL:          AnsiString;
  curSomaDebitos:  Currency;
  curSomaCreditos: Currency;

  LancamAux:      TLancamAux;

begin
  ExcluirFaixaDeRegistrosPorClave := 0;

  // 0. Verificar se as claves inicial e final existem;
  //    se estiverem em ordem decrescente, inverter a ordem
  intErro := 0;
  intErro := LocalizarClave(IntToStr(intClaveInicial));
  if intErro > 0 then
  begin
    //'425 Clave Inicial N�O foi encontrada';
    ExcluirFaixaDeRegistrosPorClave := 425;
    Exit;
  end;

  intErro := 0;
  intErro := LocalizarClave(IntToStr(intClaveFinal));
  if intErro > 0 then
  begin
    //'426 Clave Final N�O foi encontrada'
    ExcluirFaixaDeRegistrosPorClave := 426;
    Exit;
  end;
  // 1. Desprezar as claves de partidas multiplas contidas na faixa
  // 2  Soma dos debitos e soma dos creditos das claves na faixa devem ser iguais
(*
select sum(valordebito) as debito, sum(valorcredito) as credito
from lancamentos
where clave >= 163
and clave <= 169
and naoprimeiraformula = 0
order by clave
*)

  strSQL := '';
  strSQL := strSQL + 'select *';
  strSQL := strSQL + ' from lancamentos';
  strSQL := strSQL + ' where clave >= ' + IntToStr(intClaveInicial) ;
  strSQL := strSQL + ' and clave <= ' + IntToStr(intClaveFinal);
  strSQL := strSQL + ' and naoprimeiraformula = 0';
  strSQL := strSQL + ' order by clave' ;

  DataModule1Basico.SQLDataSetLancam.Close;
  DataModule1Basico.SQLDataSetLancam.CommandText := strSQL;
  DataModule1Basico.SQLDataSetLancam.Open;

  strSQL := '';
  strSQL := strSQL + 'select sum(valordebito) as debito, sum(valorcredito) as credito';
  strSQL := strSQL + ' from lancamentos';
  strSQL := strSQL + ' where clave >= ' + IntToStr(intClaveInicial) ;
  strSQL := strSQL + ' and clave <= ' + IntToStr(intClaveFinal);
  strSQL := strSQL + ' and naoprimeiraformula = 0';
  strSQL := strSQL + ' order by clave' ;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := strSQL;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  DataModule1AuxiliarCLX.ClientDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.ClientDataSetLancamSecund.Open;

  curSomaDebitos  := DataModule1AuxiliarCLX.ClientDataSetLancamSecund.fieldbyname('debito').AsCurrency;
  curSomaCreditos := DataModule1AuxiliarCLX.ClientDataSetLancamSecund.fieldbyname('credito').AsCurrency;

  if curSomaDebitos <> curSomaCreditos then
  begin
    //'427 A soma dos D�bitos N�O � igual � soma dos Cr�ditos'
    ExcluirFaixaDeRegistrosPorClave := 427;
    DataModule1Basico.SQLDataSetLancam.Close;
    DataModule1Basico.SQLDataSetLancam.CommandText := 'Select * from lancamentos order by clave';
    DataModule1Basico.SQLDataSetLancam.Open;

    DataModule1Basico.ClientDataSetLancam.Close;
    DataModule1Basico.ClientDataSetLancam.Open;
    Exit;
  end;

  // 2. Copiar as claves a serem excluidas para a tabela auxiliar de lancamentos
  LancamAux := TLancamAux.Create;
  intErro := 0;
  intErro := LancamAux.EsvaziarTabelaAuxiliar;
  if intErro > 0 then
  begin
    {'503 A Tabela LANCAMAUX est� j� vazia'}
    if intErro <> 503 then
    begin
      ExcluirFaixaDeRegistrosPorClave := intErro;
      FreeAndNil(LancamAux);
      Exit;
    end
  end;
  intErro := 0;
  intErro := CopiarParaTabelaAuxiliar;
  if intErro > 0 then
  begin
    ExcluirFaixaDeRegistrosPorClave := intErro;
    FreeAndNil(LancamAux);
    Exit;
  end;

  // 4. Excluir as claves da faixa especificada
  strSQL := '';
  strSQL := strSQL + 'DELETE FROM LANCAMENTOS';
  strSQL := strSQL + ' where clave >= ' + IntToStr(intClaveInicial) ;
  strSQL := strSQL + ' and clave <= ' + IntToStr(intClaveFinal);
  strSQL := strSQL + ' and naoprimeiraformula = 0';
  //strSQL := strSQL + ' order by clave' ;

  DataModule1Basico.SQLDataSetLancam.Close;
  DataModule1Basico.SQLDataSetLancam.CommandType := ctQuery;
  DataModule1Basico.SQLDataSetLancam.CommandText := strSQL; //'DELETE FROM LANCAMENTOS';
  DataModule1Basico.SQLDataSetLancam.ExecSQL;

  DataModule1Basico.SQLDataSetLancam.Close;
  DataModule1Basico.SQLDataSetLancam.CommandText := 'Select * from lancamentos order by clave';
  DataModule1Basico.SQLDataSetLancam.Open;

  DataModule1Basico.ClientDataSetLancam.Close;
  DataModule1Basico.ClientDataSetLancam.Open;

  FreeAndNil(LancamAux);

end;

//-------------------------------------------------------------------
(*
function TLancamentos.FiltrarLancamentosParaRazao(
   strContaRazao: AnsiString;
   strCodRed    : AnsiString;
   strSaldoInicial,
   strSaldoFinal: AnsiString;
   strNomeDaConta,
   strDataInic,
   strDataFin: AnsiString): Integer;
var
   strLinhaSql: AnsiString;
   strDataInicAmericana: AnsiString;
   strDataFinAmericana : AnsiString;

begin
    FiltrarLancamentosParaRazao := 0;
    strDataInicAmericana := Copy(strDataInic,4,3) + Copy(strDataInic,1,3) + Copy(strDataInic,7,4);
    strDataFinAmericana  := Copy(strDataFin ,4,3) + Copy(strDataFin ,1,3) + Copy(strDataFin ,7,4);

   //select * from lancamentos where (debitolongo = '1.1.2.01.007' or creditolongo = '1.1.2.01.007' )
   //and datalancam >= '07/01/2000' and datalancam <= '07/31/2000'
   //order by datalancam,clave

   strLinhaSql := 'select * from lancamentos where (debitolongo = '  + QuotedStr(strContaRazao) +
                  ' or creditolongo = ' + QuotedStr(strContaRazao) + ' ) and datalancam >= ' +
                    QuotedStr(strDataInicAmericana) + ' and datalancam <= ' + QuotedStr(strDataFinAmericana) +
                  ' order by datalancam,clave';

   DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
   DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandType := ctQuery;
   DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := strLinhaSql;
   DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

   DataModule1AuxiliarCLX.ClientDataSetLancamSecund.Close;
   DataModule1AuxiliarCLX.ClientDataSetLancamSecund.Open;


end;
*)

function TLancamentos.FiltrarPorDatasENPF(strDataInicial,
  strDataFinal: AnsiString): Integer;
var
  strDataAuxiliar: AnsiString;

begin
  FiltrarPorDatasENPF := 0;

  strDataAuxiliar := '';
  strDataAuxiliar := Copy(strDataInicial,4,3) + Copy(strDataInicial,1,3) + Copy(strDataInicial,7,4);
  strDataInicial  := strDataAuxiliar;

  strDataAuxiliar := '';
  strDataAuxiliar := Copy(strDataFinal,4,3) + Copy(strDataFinal,1,3) + Copy(strDataFinal,7,4);
  strDataFinal    := strDataAuxiliar;

  if DataModule1Basico.ClientDataSetLancam.RecordCount > 0 then
  else
  begin
     //'408 A tabela de Lancamentos est� vazia';
     FiltrarPorDatasENPF := 408;
     exit;
  end;
  //------------------------------------------------

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandType := ctQuery;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamentos where datalancam >= cast(''' + Trim(strDataInicial) + ''' as date) and datalancam <= cast(''' + Trim(strDataFinal) + ''' as date) order by datalancam, naoprimeiraformula) ';
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  DataModule1AuxiliarCLX.ClientDataSetLancamSecund.Refresh;

  if DataModule1AuxiliarCLX.ClientDataSetLancamSecund.RecordCount > 0 then
  begin
  end
  else
  begin
     //'416 A tabela de Lancamentos filtrada por Data Inicial e Data Final est� vazia'
     FiltrarPorDatasENPF := 416;
     exit;
  end;


end;

end.
*/