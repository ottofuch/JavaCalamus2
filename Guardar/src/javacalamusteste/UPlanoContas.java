package javacalamusteste;

//UPlanoContas  30-01-2006

import java.text.*;
import java.util.*;
import java.util.Date;

import java.io.*;
import java.sql.*;

import java.util.Stack;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
   //----------------- implementa�ao GerarPeriodo
   public int     alterarUmaConta(Connection con, 
      String strCODIGOREDUZIDO       ,  
      String strTIPODECONTA          ,
      String strCODIGODECLASSIFICACAO,
      String strNOMEDACONTA          ,
      String strSALDOINICIACAO       ,
      String strGRAU                 ,
      String strDATAINI              ,
      String strDATAFIN              ,
      String strSALDINICDEB          ,
      String strSALDINICCRED         ,
      String strMOVDEB               ,
      String strMOVCRED              ,
      String strSALDFINDEB           ,
      String strSALDFINCRED          )

   public int     excluirUmaConta(Connection con, String strCodigoReduzido)

   public int     incluirUmaConta(Connection con, 
      String strCODIGOREDUZIDO       ,  
      String strTIPODECONTA          ,
      String strCODIGODECLASSIFICACAO,
      String strNOMEDACONTA          ,
      String strSALDOINICIACAO       ,
      String strGRAU                 ,
      String strDATAINI              ,
      String strDATAFIN              ,
      String strSALDINICDEB          ,
      String strSALDINICCRED         ,
      String strMOVDEB               ,
      String strMOVCRED              ,
      String strSALDFINDEB           ,
      String strSALDFINCRED          )

   public int     apurarCodigoMaximoDaTabela(Connection con)
   public int     apurarGrauMaximoDaTabela(Connection con)
   public int     apurarMovimentoDebito(Connection con, String strDataInicial, String strDataFinal)
   public int     apurarMovimentoCredito(Connection con, String strDataInicial, String strDataFinal);
   public int     apurarPosMovimentoDebito(Connection con, String strDataInicial, String trDataFinal);
   public int     apurarPosMovimentoCredito(Connection con, String strDataInicial, String strDataFinal);
   public int     apurarMovimentoDebito(Connection con, String strDataInicial, String strDataFinal)
   public double  apurarSaldoFinalTotalContasAnaliticas(Connection con, String strCampoAserSomado)
   public double  apurarSaldoFinalTotalContasAnaliticas(Connection con, String strCampoAserSomado, String strGruposDeContas)
   public int     apurarSaldos(Connection con);
   public int     apurarSaldosContasSinteticas(Connection con)
   public int     apurarSaldoInicialCredito(Connection con, String strDataInicial, String strDataFinal)
   public int     apurarSaldoInicialDebito(Connection con, String strDataInicial, String strDataFinal)
   public int     batimentoDosTotais(Connection con);
   public long    contarLinhasTabelaPlanoDeContas(Connection conn) 
   public String  determinarCodContabilPai(String strCodContabilFilho )
   public int     determinarOGrauDaConta(String ansCodContabil)
   public int     dunga(Connection con, int intInicialMovimentoFinal, String strComplementoDigitado)
   public int     esvaziarTabelaPlanoContas(Connection con)
   public int     exportarPlanoDeContas(Connection con)
   public int     exportarPlanoDeContasComSaldosConnection con)
   public int     gerarCorpoDoRelatorio(
                    Connection con,
                    String strLinhasSQL ,
                    String strLinhas,
                    int intTipoImpressao) // 1-colocar na tela/arquivo; 2-matricial; 3-grafica)
   public int     gerarPeriodoNovo(Connection con, String strDataInicial, String strDataFinal)
   public int     gravarDatasInicialeFinaldoPeriodo(Connection con, String strDataInicial, String strDataFinal) 
   public int     importarPlanoDeContas(Connection con)
   public double  inverterSinalDeContasPares(
                        String strCodigoContabil,
                        double curValorOriginal)
   public String  obterCodigoContabil(Connection con, int intCodigoReduzido)
   public String  obterCodigoContabilTodosTipos(Connection con, int intCodigoReduzido)

   Public String  obterDataInicial(Connection con, String strSeparador);
   public String  obterDataFinal(Connection con, String strSeparador)
   public String  obterNomeDaConta(Connection con, int intCodigoReduzido) 
   public String  obterTipoDaConta(Connection con, int intCodigoReduzido) 

   public int     processarImpressaoBalancete(
                    Connection con         ,
                    int intImprimirNulos   ,
                    int intImprimirDataHoje, 
                    int intMaxLinhas       ,
                    int intFolhaInicial    ,
                    int intTipoImpressora  ,
                    String strLinhaDeFiltragem)   

   public int     processarLinha(
                    Connection con        ,
                    int intValoresNules   ,
                    int intTipoImpressora ,
                    int intMaxLinhas      ,
                    int intPaginaInicial  ,
                    int intImprimeDataHoje,
                    int intLinhaInicial   ,
                    String strLinhaDeFiltragemSQL)

   public int     saldarContasSinteticas(Connection con)
   public int     testarGerarPeriodo(Connection con) 
   public String  testarSomas(Connection con)
   public String  testarSomas(Connection con, int intSaldoOuMovimento, boolean bolSoAnaliticas) //SaldoOuMovimento: 1 inicial, 2 movdeb, 3 movcred, 4 final
   public boolean verSeTemContaFilho(Connection con, String strCodigoClassificacaoPai)
   public int     verSeTabelaPlanoContasVazio(Connection con)   
   public String  VerificarConsistenciaPlanoContas()
   public int     verificarSeCodigoReduzidoExiste(Connection con, int intCodigoReduzido)
   public int     verificarSeCodigoReduzidoExisteTodasContas(Connection con, int intCodigoReduzido)

   public int     verificarSeCodigoContabilExiste(Connection con, String strCodigoContabil);
   public boolean verificarSeCodigoContabilExisteBoolean(Connection con, String strCodigoContabil)
   public int     verificarSeCodigoContabilExiste(Connection con, String strCodigoContabil, int intCodigoReduzido
//   public int     verificarSeEcontaAnalitica(Connection con, int intCodigoReduzido) //falta implementar
   public int     zerarTodosOsCampos(Connection con)
   public int     zerarTodosCamposDeValorDoPlanoDeContas(Connection con)
   public int     zerarCampoSaldoIniciacaoDoPlanoDeContas(Connection con) <==<< FALTA IMPLEMENTAR
   public int     zerarSomasSinteticas(Connection con);

   //public Boolean verificarSeContaEAnalitica(Connection con, String strCodigoContabil)
   //public Boolean verificarSeContaEAnalitica(Connection con,int intCodigoReduzido)
  


   //------------- Delphi
   function  AplicarAtualizacao: Integer;
   function @ ApurarOMaiorGrau: Integer;
   function  ApurarSaldoFinalTotalAnaliticas: Currency;
   //(// no original) function  ApurarSaldoFinalCreditoTotalAnaliticas: Currency;
   function  BatimentoDosTotais: Integer;
   function @ BuscarMaiorCodigoReduzido : Integer;
   function  Cabecalho(intNumPag: Integer): AnsiString; //Integer;
   procedure CancelarUpdates;
   function @ ContagemDeRegistros: Integer;
   function @ DeterminarCodContabilPai(ansCodContabil: AnsiString): AnsiString;
   procedure EditarRegistroExistente;
   function  EditarRegistroExistenteAplicar(
             PintCodigoReduzido:        Integer;         //Integer
             PansTipoDeConta:           AnsiString;      //Char(1)
             PansCodigoDeClassificacao: AnsiString;      //Char(20)
             PansNomeDaConta:           AnsiString) : Integer;
   procedure ExcluirRegistro;
   function  FiltrarPorCodigoContabil(strFiltroSQL: AnsiString): Integer;
   function  FiltrarClasses3e4: integer;
   function  FiltrarClasses1e2: Integer;
   function  ForcarGerarPeriodo(strCodigoReduzido: AnsiString): Integer;
   function  ForcarGerarPeriodoGlobalmente: Integer;
   function  GerarCorpoDoRelatorio(strLinhasSQL: AnsiString; strLinhas: AnsiString): Integer;
   procedure GravarRegistro;
   function  ImpressoraGrafica(intMaxLinhas: Integer): Integer;
   function  ImpressoraMatricial(intMaxLinhas: Integer): Integer;
   procedure IncluirRegistroNovo;
   function  IncluirRegistroNovoAplicar(
               PintCodigoReduzido:        Integer;         //Integer
               PansTipoDeConta:           AnsiString;      //Char(1)
               PansCodigoDeClassificacao: AnsiString;      //Char(20)
               PansNomeDaConta:           AnsiString) : Integer;
   function  LimparForcarGerarPeriodo: Integer;
   function @ LocalizarCodContabil(ansCodContabil: AnsiString): Integer;
   function @ LocalizarCodigoReduzido(strCodRed : AnsiString) : Boolean;
   function @ LocalizarCodReduzido(intCodRed: Integer): Integer;
   procedure MoverInicioTabela;
   procedure MoverRegistroSeguinte;
   procedure MoverRegistroAnteror;
   procedure MoverFimTabela;
   function @ ObterCodigoContabilApartirDoCodigoReduzido(strCodigoReduzido: AnsiString): Ansistring;
   function @ ObterCodigoContabilPai(strCodigoFilho: AnsiString): AnsiString;
   function @ ObterCodigoReduzidoApartirDoCodigoContabil(strCodigoContabil: AnsiString): Integer;
   function @ ObterNomeDaContaDoCodigoReduzido(strCodigoReduzido: AnsiString): AnsiString; //22/08/2003
   procedure @ OrdenarPorCodigoContabil;
   function  OrdenarPorCodigoDeClassificacao: Integer;
   procedure OrdenarPorOrdemAlfabetica;
   procedure OrdenarPorCodigoReduzido;
   function  PesquisarCodigoReduzido(PansCodReduzido: AnsiString): Integer;
   function  PesquisarNoNomeDaConta(PansNomeDaConta: AnsiString): Integer;
   function  PesquirCodigoContabil(PasnCodigoContabil: AnsiString): Integer;
   procedure PovoarCampos;
   procedure PreencherRegistro(
               PintCodigoReduzido:        Integer;         //Integer
               PansTipoDeConta:           AnsiString;      //Char(1)
               PansCodigoDeClassificacao: AnsiString;      //Char(20)
               PansNomeDaConta:           AnsiString);      //Char(40)
   function  RecuperarTextoImpressao(intMaxLinhas: Integer): AnsiString;
   procedure RefrescarDataSetProvider;                     // ok
   procedure ReverterRegistro;                             // ok
   function  SaldarContasSinteticas: Integer;
   function  TestarGerarPeriodo:Integer;
   function  TestarSomas: AnsiString;//Integer;
   function  TestarSomasEmSeparado: AnsiString;
   function  TextoDeErro(intCodErro: Integer): AnsiString;
   function  TextoRepresentaNumeroInteiroPositivo(ansTexto: ansiString): Integer;
   function @ VerificarSeContaEAnalitica : Boolean;
   function @ VerificarSeContaExisteEAnalitca(strCodigoContabil: AnsiString):Integer;
   function @ VerificarSeRaizContabilEPar: String;  //(P)ar, (I)mpar, (E)rro
   function  VerificarConsistenciaPlanoContas: AnsiString;
   function @ VerSeTemContaFilho(strCodigoClassificacaoPai: AnsiString ): Integer;
   function  VerSeTabelaVazia: Boolean;


 */

public class UPlanoContas
{

   Connection conn = null;
   String strConsultaSQL = "";

   static String etiqueta = "UPlanoContas.java 30-01-2006";

   //.........................................
   private long   lngCodigoReduzido;        //Integer
   private String strTipoDeConta;           //Char(1)
   private String strCodigoDeClassificacao; //Char(20)
   private String strNomeDaConta;           //Char(40)
   private double dblSaldoIniciacao;        //Numeric(12,2)  flag
   private double lngGrau;                  //SmallInt
   private String strDataInic;              //Date
   private String strDataFin;               //Date
   private double dblSaldInicDeb;           //Numeric(12,2)
   private double dblSaldInicCred;          //Numeric(12,2)
   private double dblMovDeb;                //Numeric(12,2)
   private double dblMovCred;               //Numeric(12,2)
   private double dblSaldFinDeb;            //Numeric(12,2)
   private double dblSaldFinCred;


   //.........................................
   public UPlanoContas(Connection con )
   {
      conn = con;
      strConsultaSQL = "SELECT * FROM PlanoDeContas;";

      if(conn == null)
      {
        System.out.println("2. UPlanoContas conn igual null");
      //}
      //else
      //{
      //  System.out.println("2. UPlanoContas conn NOT igual null");
      }

      abrirTabelaPlanoDeContas(strConsultaSQL);
   }

   public UPlanoContas()
   {
     lngCodigoReduzido        = 0;
     strTipoDeConta           = "";
     strCodigoDeClassificacao = "";
     strNomeDaConta           = "";
     dblSaldoIniciacao        = 0;
     lngGrau                  = 0;
     strDataInic              = "";
     strDataFin               = "";
     dblSaldInicDeb           = 0;
     dblSaldInicCred          = 0;
     dblMovDeb                = 0;
     dblMovCred               = 0;
     dblSaldFinDeb            = 0;
     dblSaldFinCred           = 0;
   }


   public UPlanoContas(
    long   clngCodigoReduzido,
    String cstrTipoDeConta,
    String cstrCodigoDeClassificacao,
    String cstrNomeDaConta,
    double cdblSaldoIniciacao,
    long   clngGrau,
    String cstrDataInic,
    String cstrDataFin,
    double cdblSaldInicDeb,
    double cdblSaldInicCred,
    double cdblMovDeb,
    double cdblMovCred,
    double cdblSaldFinDeb,
    double cdblSaldFinCred)

   {
     lngCodigoReduzido        = clngCodigoReduzido       ;
     strTipoDeConta           = cstrTipoDeConta          ;
     strCodigoDeClassificacao = cstrCodigoDeClassificacao;
     strNomeDaConta           = cstrNomeDaConta          ;
     dblSaldoIniciacao        = cdblSaldoIniciacao       ;
     lngGrau                  = clngGrau                 ;
     strDataInic              = cstrDataInic             ;
     strDataFin               = cstrDataFin              ;
     dblSaldInicDeb           = cdblSaldInicDeb          ;
     dblSaldInicCred          = cdblSaldInicCred         ;
     dblMovDeb                = cdblMovDeb               ;
     dblMovCred               = cdblMovCred              ;
     dblSaldFinDeb            = cdblSaldFinDeb           ;
     dblSaldFinCred           = cdblSaldFinCred          ;

   }

   //==================================================
   public String obterDataInicial(Connection con, String strSeparador)
   {
     String strDataInicial = "";

     strConsultaSQL = "Select first(1) * From PlanoDeContas where tipodeconta = 'A' ";
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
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
   if(contarLinhasTabelaPlanoDeContas(conn) < 1)
   {
     System.out.println("A tabela PlanoDeContas est� vazia");
     //"206 A tabela PlanoDeContas est� vazia"
     return "-206";
   }
      //........................................................  

      Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
      ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
      while (rs.next())
      {
        strDataInic               = rs.getString("DATAINIC");              // 7);
        //strDataFin                = rs.getString("DATAFIN");               // 8);
        strDataInicial = strDataInic.trim();  
        //--------------------------------------
       } //Fim while

     }  //Fim Try?
     catch(SQLException e)
     {
      System.out.println("(2) SQL Exception... Erro dos Bravos");
       e.printStackTrace();
     }
     //---------------------------------------------------------------
      UCalamGeral calamgeral = new UCalamGeral();
      strDataInicial = calamgeral.converterDataJavaParaDDMMAAAA(strDataInicial,strSeparador); //".");
      return(strDataInicial);

   } //Fim obterDataInicial 

   //============================================================================
   public String obterDataFinal(Connection con, String strSeparador)
   {
     String strDataFinal = "";

     strConsultaSQL = "Select first(1) * From PlanoDeContas where tipodeconta = 'A' ";
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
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
   if(contarLinhasTabelaPlanoDeContas(conn) < 1)
   {
     System.out.println("A tabela PlanoDeContas est� vazia");
     //"206 A tabela PlanoDeContas est� vazia"
     return "-206";
   }

      //......................................................
      Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
      ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
      while (rs.next())
      {
        //strDataInic               = rs.getString("DATAINIC");              // 7);
        strDataFin                = rs.getString("DATAFIN");               // 8);
        strDataFinal = strDataFin.trim();  
        //--------------------------------------
       } //Fim while

     }  //Fim Try?
     catch(SQLException e)
     {
      System.out.println("(2) SQL Exception... Erro dos Bravos");
       e.printStackTrace();
     }
     //---------------------------------------------------------------
      UCalamGeral calamgeral = new UCalamGeral();
      strDataFinal = calamgeral.converterDataJavaParaDDMMAAAA(strDataFinal, strSeparador); //".");
      return(strDataFinal);

   } //Fim obterDataFinal 

   //============================================================================
   private void abrirTabelaPlanoDeContas(String strConsultaSQL) // Connection conn)
   {

     //if(conn == null)
     //{
     //  System.out.println("conn igual null");
     //}

      System.out.println("UPlanoContas Entrando em abrirTabelaPlanoDeContas()");
      //String teste = "SELECT * FROM PlanoDeContas;";

      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL);  //teste);
        while (rs.next())
        {
          lngCodigoReduzido        = rs.getLong("CODIGOREDUZIDO");
          strTipoDeConta           = rs.getString("TIPODECONTA");
          strCodigoDeClassificacao = rs.getString("CODIGODECLASSIFICACAO");
          strNomeDaConta           = rs.getString("NOMEDACONTA");
          dblSaldoIniciacao        = rs.getDouble("SALDOINICIACAO");
          lngGrau                  = rs.getLong("GRAU");
          strDataInic              = rs.getString("DATAINIC");
          strDataFin               = rs.getString("DATAFIN");
          dblSaldInicDeb           = rs.getDouble("SALDINICDEB");
          dblSaldInicCred          = rs.getDouble("SALDINICCRED");
          dblMovDeb                = rs.getDouble("MOVDEB");
          dblMovCred               = rs.getDouble("MOVCRED");
          dblSaldFinDeb            = rs.getDouble("SALDFINDEB");
          dblSaldFinCred           = rs.getDouble("SALDFINCRED");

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

          //System.out.println(linha);
        }

        System.out.println("select realizado\n");
      }

      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
       e.printStackTrace();
      }
//      finally
//      {
//        try
//        {
//          conn.close();
//        }
//        catch(SQLException onConClose)
//        {
//          System.out.println("erro ao fechar");
//          onConClose.printStackTrace();
//        }
//      }

   }  //Fim abrirTabelaPlanoDeContas


   //==================================================
   //----------------- exportarPlanoDeContas ----------------------
   public int exportarPlanoDeContas(Connection con)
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

     strConsultaSQL = "Select * From PlanoDeContas Order By CodigoDeClassificacao";
     conn = con;

     //---------------------- Abrir arquivo de saida ---------------------     
     try
     {
       fout = new FileOutputStream("PlanCont.txt");
     }
     catch(FileNotFoundException e)
     {
       //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
       intErro = 221;
       return(intErro);
     }
    //------------------------ Acessando o Firebird ------------------------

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
     //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
     //......................................................
      Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
      ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
      while (rs.next())
      {
        //.........................................
        //intCodigoReduzido
        //strTipoDeConta
        //strCodigoDeClassificacao
        //strNomeDaConta
        //dblSaldoIniciacao
        //intGrau
        //strDataInic
        //strDataFin
        //dblSaldInicDeb
        //dblSaldInicCred
        //dblMovDeb
        //dblMovCred
        //dblSaldFinDeb
        //dblSaldFinCred
        //.........................................

        lngCodigoReduzido         = rs.getLong("CODIGOREDUZIDO");          // 1);
        strTipoDeConta            = rs.getString("TIPODECONTA");           // 2);
        strCodigoDeClassificacao  = rs.getString("CODIGODECLASSIFICACAO"); // 3);
        strNomeDaConta            = rs.getString("NOMEDACONTA");           // 4);
        dblSaldoIniciacao         = rs.getDouble("SALDOINICIACAO");        // 5);
        lngGrau                   = rs.getLong("GRAU");                    // 6);
        strDataInic               = rs.getString("DATAINIC");              // 7);
        strDataFin                = rs.getString("DATAFIN");               // 8);
        dblSaldInicDeb            = rs.getDouble("SALDINICDEB");           // 9);
        dblSaldInicCred           = rs.getDouble("SALDINICCRED");          //10);
        dblMovDeb                 = rs.getDouble("MOVDEB");                //11);
        dblMovCred                = rs.getDouble("MOVCRED");               //12);
        dblSaldFinDeb             = rs.getDouble("SALDFINDEB");            //13);
        dblSaldFinCred            = rs.getDouble("SALDFINCRED");           //14);

        //intCodigoHistorico  = rs.getInt("CODIGOHISTORICO");
        //strTextoHistorico   = rs.getString("TEXTOHISTORICO");
        //----------- gravar os caracteres da linha  ---------------------------
        //strLinhaExportar = "\" " + intCodigoHistorico +  "^" +  strTextoHistorico.trim() + "\"" + "\n";
        strLinhaExportar = "\" " 
            + lngCodigoReduzido +  "^"
            + strTipoDeConta.trim() +  "^"
            + strCodigoDeClassificacao.trim() +  "^"
            + strNomeDaConta.trim() +  "^"
            + dblSaldoIniciacao //+  "^"
          //  + lngGrau +  "^"
          //  + strDataInic.trim() +  "^"
          //  + strDataFin.trim() +  "^"
          //  + dblSaldInicDeb +  "^"
          //  + dblSaldInicCred +  "^"
          //  + dblMovDeb +  "^"
          //  + dblMovCred +  "^"
          //  + dblSaldFinDeb +  "^"
          //  + dblSaldFinCred +  "^"
            + "\"" + "\n";
        try
        {
          for(int intK = 0; intK < strLinhaExportar.length(); intK++)
          {
            //intCaractereExportar = Integer.parseInt(strLinhaExportar.substring(intK, intK+1) );
            intCaractereExportar = strLinhaExportar.charAt(intK); //, intK+1) ;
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
    }  //Fim Try?
    catch(SQLException e)
    {
      System.out.println("(2) SQL Exception... Erro dos Bravos");
      e.printStackTrace();
    }
   //---------------------------------------------------------------

   try
   {
     fout.close();
   }
   catch(Exception e)
   {
     System.out.println("erro ao fechar arquivo PlanCont.txt");
   }


/* ...

     if (DataModule1Basico.SQLDataSetHistoric.IsEmpty = true )
     {
        intExportarHistoricos = 103; // '103 A tabela de Historicos esta vazia'
     }

       //-------------------------------------------------------
         if( DataModule1Basico.SQLDataSetHistoric.Fields[intI].IsNull == true)
         {
            ansArquivExport = ansArquivExport + " ";
         }
         ///else
         {
            ///ansArquivExport = ansArquivExport + Trim(DataModule1Basico.SQLDataSetHistoric.Fields[intI].AsString);
         }
         if (intI < (intContagemDeCampos - 1) )
         {
            ansArquivExport = ansArquivExport  + "^";
         }
         else
         {
            ansArquivExport = ansArquivExport  + "\"\"";
         }


       }
       //-------------------------------------------------------
... */
     return(intErro); //-1);
   } //Fim exportarPlanoDeContas

   //==================================================
   public int exportarPlanoDeContasComSaldos(Connection con)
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

     strConsultaSQL = "Select * From PlanoDeContas Order By CodigoDeClassificacao";
     conn = con;

     //---------------------- Abrir arquivo de saida ---------------------     
     try
     {
       fout = new FileOutputStream("PlanContSaldos.txt");
     }
     catch(FileNotFoundException e)
     {
       //"222 Erro ao abrir arquivo de saida PlanContSaldos.txt"  
       intErro = 222;
       return(intErro);
     }
    //------------------- Acessando o Firebird -----------------------------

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
     //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
     //......................................................
      Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
      ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
      while (rs.next())
      {
        lngCodigoReduzido         = rs.getLong("CODIGOREDUZIDO");          // 1);
        strTipoDeConta            = rs.getString("TIPODECONTA");           // 2);
        strCodigoDeClassificacao  = rs.getString("CODIGODECLASSIFICACAO"); // 3);
        strNomeDaConta            = rs.getString("NOMEDACONTA");           // 4);
        dblSaldoIniciacao         = rs.getDouble("SALDOINICIACAO");        // 5);
        lngGrau                   = rs.getLong("GRAU");                    // 6);
        strDataInic               = rs.getString("DATAINIC");              // 7);
        strDataFin                = rs.getString("DATAFIN");               // 8);
        dblSaldInicDeb            = rs.getDouble("SALDINICDEB");           // 9);
        dblSaldInicCred           = rs.getDouble("SALDINICCRED");          //10);
        dblMovDeb                 = rs.getDouble("MOVDEB");                //11);
        dblMovCred                = rs.getDouble("MOVCRED");               //12);
        dblSaldFinDeb             = rs.getDouble("SALDFINDEB");            //13);
        dblSaldFinCred            = rs.getDouble("SALDFINCRED");           //14);

        //----------- gravar os caracteres da linha  ---------------------------
        strLinhaExportar = "\" " 
            + lngCodigoReduzido +  "^"
            + strTipoDeConta.trim() +  "^"
            + strCodigoDeClassificacao.trim() +  "^"
            + strNomeDaConta.trim() +  "^"
            + dblSaldoIniciacao + "^"
            + lngGrau +  "^"
            + strDataInic.trim() +  "^"
            + strDataFin.trim() +  "^"
            + dblSaldInicDeb +  "^"
            + dblSaldInicCred +  "^"
            + dblMovDeb +  "^"
            + dblMovCred +  "^"
            + dblSaldFinDeb +  "^"
            + dblSaldFinCred +  "^"
            + "\"" + "\n";
        try
        {
          for(int intK = 0; intK < strLinhaExportar.length(); intK++)
          {
            //intCaractereExportar = Integer.parseInt(strLinhaExportar.substring(intK, intK+1) );
            intCaractereExportar = strLinhaExportar.charAt(intK); //, intK+1) ;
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
    }  //Fim Try?
    catch(SQLException e)
    {
      System.out.println("(2) SQL Exception... Erro dos Bravos");
      e.printStackTrace();
    }
    //-----------------------------------------------------------

   try
   {
     fout.close();
   }
   catch(Exception e)
   {
     System.out.println("erro ao fechar arquivo PlanCont.txt");
   }

/* ...
     if (DataModule1Basico.SQLDataSetHistoric.IsEmpty = true )
     {
        intExportarHistoricos = 103; // '103 A tabela de Historicos esta vazia'
     }

       //-------------------------------------------------------
         if( DataModule1Basico.SQLDataSetHistoric.Fields[intI].IsNull == true)
         {
            ansArquivExport = ansArquivExport + " ";
         }
         ///else
         {
            ///ansArquivExport = ansArquivExport + Trim(DataModule1Basico.SQLDataSetHistoric.Fields[intI].AsString);
         }
         if (intI < (intContagemDeCampos - 1) )
         {
            ansArquivExport = ansArquivExport  + "^";
         }
         else
         {
            ansArquivExport = ansArquivExport  + "\"\"";
         }
       }
       //-------------------------------------------------------
... */
     return(intErro); 
   }  //Fim exportarPlanoDeContasComSaldos


   //==================================================
   

  public int PesquisarNoNomeDaConta(String strNomeDaConta)
  {
    String strTextoPrincipal;

    strTextoPrincipal = "select * from planodecontas where upper(nomedaconta) like upper('%" ;
    strTextoPrincipal = strTextoPrincipal + strNomeDaConta + "%')" ;

    //DataModule1Basico.SQLDataSetPlanCont.Active := false;
    //DataModule1Basico.SQLDataSetPlanCont.CommandText := strTextoPrincipal; //'Select * From PlanoDeContas Order By codigodeclassificacao';
    //DataModule1Basico.SQLDataSetPlanCont.Active := true;
    //DataModule1Basico.ClientDataSetPlanCont.Active := false;
    //DataModule1Basico.ClientDataSetPlanCont.Active := true;

    return 0;
  } //Fim PesquisarNoNomeDaConta



  //====================================================================
//
  public int dunga(Connection con, int intInicialMovimentoFinal, String strComplementoDigitado)
  {
    //-----------------------------------------------------
    int    intContagemDeCampos = 0; 
    int    intI                = 0; 
    String ansArquivExport     = "";
    String strLinhaExportar    = "";
    int intCaractereExportar   = 0;
    int intErro                = 0;
    FileOutputStream fout;

    int intExportarHistoricos  = 0;
    ansArquivExport            = "";

    String strDataInicial      = "";
    String strDataFinal        = "";
    String strDataLancam       = "";
    String strArquivoTexto     = "";

    //------------------------ Acessando o Firebird ------------------------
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

      //--------------------- Ver se Tabela Plano de Contas Vazio --------
      Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
      strConsultaSQL = "select count(*) from planodecontas where tipodeconta = 'A'";  
      ResultSet rs = stm.executeQuery(strConsultaSQL); 
      rs.next();
      if(rs.getLong(1) < 1)
      {
        //"206 A tabela PlanoDeContas est� vazia"
        intErro = 206;
        return intErro;
      }
      //----------------------- Obter dataInicial e dataFinal ----
      strDataInicial = obterDataInicial(conn,".");
      strDataFinal   = obterDataFinal(conn,".");
      //----------------------------------------------------------
      switch(intInicialMovimentoFinal)
      {
        case 1: //SaldoInicial
           strArquivoTexto = "DungInic.txt";

           strDataLancam = strDataInicial; //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;

           if(strComplementoDigitado.trim().equals("") == true)
           { 
             strComplementoDigitado = "Lancamento do Saldo Inicial";
           } 
           else
           { 
             strComplementoDigitado = strComplementoDigitado.trim();
           } 
           break; 

        case 2: //Movimento 
          strArquivoTexto  = "DungMov.txt";
          strDataLancam = strDataFinal; //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datafin').AsString;

          if(strComplementoDigitado.trim().equals("") == true)
          {
            strComplementoDigitado = "Movimento entre " + strDataInicial +  " e " + strDataFinal;
          }
          else
          {
            strComplementoDigitado = strComplementoDigitado.trim();
          } 
          break;
        case 3: //SaldoFinal
           strArquivoTexto  = "DungFin.txt";
           strDataLancam = strDataFinal; //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datafin').AsString;
           if(strComplementoDigitado.trim().equals("") == true) 
           {
             strComplementoDigitado = "Lancamento do Saldo Final";
           }
           else
           {
             strComplementoDigitado = strComplementoDigitado.trim();
           }
           break; 
   } //Fim switch

    //---------------------- Abrir arquivo de saida ---------------------     
    try  //(3)
    {
      fout = new FileOutputStream(strArquivoTexto);
    }
    catch(FileNotFoundException e) // fim(3)
    {
      //"222 Erro ao abrir arquivo de saida PlanContSaldos.txt"  
      intErro = 222;
      return(intErro);
    }

   long intNumeracaoClave = 0;
   //------------------------ PRINCIPAL ------------------------------
   String strClave             = "";
   String strDebitoReduzido    = "";
   String strDebitoLongo       = "";
   String strCreditoReduzido   = "";
   String strCreditoLongo      = "";
   String strValorDebito       = "";
   String strValorCredito      = "";
   String strCodigoHistorico   = "";
   String strComplemento       = "";
   String strTextoCodHistorico = "";
   String strNaoPrimeira       = "";
   String strNomeContaDebito   = "";
   String strNomeContaCredito  = "";
   String strValorPartida      = "";

   double curInicDebPC     = 0;
   double curInicCredPC    = 0;
   double curMovDebPC      = 0;
   double curMovCredPC     = 0;
   double curSaldFinDebPC  = 0;
   double curSaldFinCredPC = 0;

   UCalamGeral calamgeral = new UCalamGeral();

   strConsultaSQL = "Select * from planodecontas where tipodeconta = 'A'";  
   rs = stm.executeQuery(strConsultaSQL); 

   System.out.println("2. " + strConsultaSQL);

   while (rs.next())
   {
     lngCodigoReduzido        = rs.getLong("CODIGOREDUZIDO");
     strTipoDeConta           = rs.getString("TIPODECONTA");
     strCodigoDeClassificacao = rs.getString("CODIGODECLASSIFICACAO");
     strNomeDaConta           = rs.getString("NOMEDACONTA");
     dblSaldoIniciacao        = rs.getDouble("SALDOINICIACAO");
     lngGrau                  = rs.getLong("GRAU");
     strDataInic              = rs.getString("DATAINIC");
     strDataFin               = rs.getString("DATAFIN");
     dblSaldInicDeb           = rs.getDouble("SALDINICDEB");
     dblSaldInicCred          = rs.getDouble("SALDINICCRED");
     dblMovDeb                = rs.getDouble("MOVDEB");
     dblMovCred               = rs.getDouble("MOVCRED");
     dblSaldFinDeb            = rs.getDouble("SALDFINDEB");
     dblSaldFinCred           = rs.getDouble("SALDFINCRED");

      switch(intInicialMovimentoFinal)
      {
         case 1: //SaldoInicial:
            //...........................................................
            curInicDebPC     = dblSaldInicDeb  ; //DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldInicDeb').AsCurrency;
            curInicCredPC    = dblSaldInicCred ; //DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldInicCred').AsCurrency;
            curMovDebPC      = dblMovDeb       ; //DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovDeb').AsCurrency;
            curMovCredPC     = dblMovCred      ; //DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovCred').AsCurrency;
            curSaldFinDebPC  = dblSaldFinDeb   ; //DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldFinDeb').AsCurrency;
            curSaldFinCredPC = dblSaldFinCred  ; //DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldFinCred').AsCurrency;
            //.................................................................

            if(curInicDebPC > 0.0) // Lan�amento d�bito
            { 
              intNumeracaoClave    = intNumeracaoClave + 1;
              strClave             = "" + intNumeracaoClave;              //IntToStr(intNumeracaoClave);

              strDataLancam        = rs.getString("DATAINIC");    //strDataFinal.trim(); // DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
              strDataLancam        = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancam.trim(), "/");

              strDebitoReduzido    = rs.getString("CODIGOREDUZIDO"); //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
              strDebitoLongo       = strCodigoDeClassificacao.trim();        // Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
              strCreditoReduzido   = "0";
              strCreditoLongo      = "*";
              strValorDebito       = rs.getString("SALDINICDEB").trim(); //CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curInicDebPC));
              strValorCredito      = "0";
              strCodigoHistorico   = "0";
              strComplemento       = strComplementoDigitado.trim();
              strTextoCodHistorico = "-";
              strNaoPrimeira       = "1";
              strNomeContaDebito   = strNomeDaConta.trim(); //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
              strNomeContaCredito  = "*";
              strTextoCodHistorico = ".";
              strValorPartida      = strValorDebito; //calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorDebito);   //mudar ponto para virgula
              //.................................................................
              ansArquivExport = ""; 
              ansArquivExport = "\" "
               + strClave.trim()             + "^"
               + strDataLancam.trim()        + "^"
               + strDebitoReduzido.trim()    + "^"
               + strDebitoLongo.trim()       + "^"
               + strCreditoReduzido.trim()   + "^"
               + strCreditoLongo.trim()      + "^"
               + strValorDebito.trim()       + "^"
               + strValorCredito.trim()      + "^"
               + strCodigoHistorico.trim()   + "^"
               + strComplemento.trim()       + "^"
               + strNaoPrimeira.trim()       + "^"
               + strNomeContaDebito.trim()   + "^"
               + strNomeContaCredito.trim()  + "^"
               + strTextoCodHistorico.trim() + "^"
               + strValorPartida.trim()  //    + "^"
               + "\"\n";
 
              strLinhaExportar = ansArquivExport;
             //.............................................                                     
             try
             {
               for(int intK = 0; intK < strLinhaExportar.length(); intK++)
               {
                 intCaractereExportar = strLinhaExportar.charAt(intK); //, intK+1) ;
                 fout.write(intCaractereExportar);
               }
             }         
             catch(IOException e)
             {
               System.out.println("Erro de Arquivo de Saida");
             }
             //.................................................................
           }  //Fim if end
           else
           { 
             if(curInicCredPC > 0) // Lancamento Credito
             { 
               //-------------------------------------------------
               intNumeracaoClave    = intNumeracaoClave + 1;
               strClave             = "" + intNumeracaoClave;

               strDataLancam        = rs.getString("DATAINIC");    //strDataFinal.trim(); // DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
               strDataLancam        = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancam.trim(), "/");

               strDebitoReduzido    = "0";
               strDebitoLongo       = "*";
               strCreditoReduzido   = rs.getString("CODIGOREDUZIDO");  //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
               strCreditoLongo      = strCodigoDeClassificacao.trim(); //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
               strValorDebito       = "0";
               strValorCredito      = rs.getString("SALDINICCRED");    //CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curInicCredPC));
               strCodigoHistorico   = "0";
               strComplemento       = strComplementoDigitado.trim();
               strTextoCodHistorico = "-";
               strNaoPrimeira       = "1";
               strNomeContaDebito   = "*";
               strNomeContaCredito  = strNomeDaConta; //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
               strTextoCodHistorico = ".";
               strValorPartida      = strValorCredito; //calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorCredito); //CalamGeral.ConvertPontoParaVirgulaEmValorMonetario(strValorCredito);
               //.................................................................
              ansArquivExport = "";
              ansArquivExport = "\" "
               + strClave.trim()             + "^"
               + strDataLancam.trim()        + "^"
               + strDebitoReduzido.trim()    + "^"
               + strDebitoLongo.trim()       + "^"
               + strCreditoReduzido.trim()   + "^"
               + strCreditoLongo.trim()      + "^"
               + strValorDebito.trim()       + "^"
               + strValorCredito.trim()      + "^"
               + strCodigoHistorico.trim()   + "^"
               + strComplemento.trim()       + "^"
               + strNaoPrimeira.trim()       + "^"
               + strNomeContaDebito.trim()   + "^"
               + strNomeContaCredito.trim()  + "^"
               + strTextoCodHistorico.trim() + "^"
               + strValorPartida.trim()  //    + "^"
               + "\"\n";

               strLinhaExportar = ansArquivExport;
               //.............................................                                     
               try
               {
                 for(int intK = 0; intK < strLinhaExportar.length(); intK++)
                 {
                   intCaractereExportar = strLinhaExportar.charAt(intK); //, intK+1) ;
                   fout.write(intCaractereExportar);
                 }
               }         
               catch(IOException e)
               {
                  System.out.println("Erro de Arquivo de Saida");
               }
               //.............................................
             } //Fim if
          } //Fim else 
          //.................................................................
          break; //Fim case 1: Saldo Iniciao //end;
  
      case 2: //Movimento:
         //...........................................................
            curInicDebPC     = dblSaldInicDeb  ; 
            curInicCredPC    = dblSaldInicCred ; 
            curMovDebPC      = dblMovDeb       ; 
            curMovCredPC     = dblMovCred      ; 
            curSaldFinDebPC  = dblSaldFinDeb   ; 
            curSaldFinCredPC = dblSaldFinCred  ; 
           //.................................................................
         if(curMovDebPC > curMovCredPC) // Movimento Debito maior que Movimento Credito
         { 
           curMovDebPC  = curMovDebPC - curMovCredPC;
           curMovCredPC = 0;

           intNumeracaoClave    = intNumeracaoClave + 1;
           strClave             = "" + intNumeracaoClave;

           strDataLancam        = rs.getString("DATAFIN");    //strDataFinal.trim(); // DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
           strDataLancam        = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancam.trim(), "/");
           //strDataLancam        = strDataFinal.trim(); //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;

           strDebitoReduzido    = rs.getString("CODIGOREDUZIDO");  //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
           strDebitoLongo       = strCodigoDeClassificacao.trim(); //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
           strCreditoReduzido   = "0";
           strCreditoLongo      = "*";
           strValorDebito       = "" + curMovDebPC; // CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curMovDebPC));
           strValorCredito      = "0";
           strCodigoHistorico   = "0";
           strComplemento       = strComplementoDigitado;
           strNaoPrimeira       = "1";
           strNomeContaDebito   = strNomeDaConta; ////Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
           strNomeContaCredito  = "*";
           strTextoCodHistorico = ".";
           strValorPartida      = strValorDebito; //calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorDebito);   //mudar ponto para virgula
           //.................................................................
              ansArquivExport = "";
              ansArquivExport = "\" "
               + strClave.trim()             + "^"
               + strDataLancam.trim()        + "^"
               + strDebitoReduzido.trim()    + "^"
               + strDebitoLongo.trim()       + "^"
               + strCreditoReduzido.trim()   + "^"
               + strCreditoLongo.trim()      + "^"
               + strValorDebito.trim()       + "^"
               + strValorCredito.trim()      + "^"
               + strCodigoHistorico.trim()   + "^"
               + strComplemento.trim()       + "^"
               + strNaoPrimeira.trim()       + "^"
               + strNomeContaDebito.trim()   + "^"
               + strNomeContaCredito.trim()  + "^"
               + strTextoCodHistorico.trim() + "^"
               + strValorPartida.trim() //     + "^"
               + "\"\n";

               strLinhaExportar = ansArquivExport;
               //.............................................                                     
               try
               {
                 for(int intK = 0; intK < strLinhaExportar.length(); intK++)
                 {
                   intCaractereExportar = strLinhaExportar.charAt(intK); //, intK+1) ;
                   fout.write(intCaractereExportar);
                 }
               }         
               catch(IOException e)
               {
                 System.out.println("Erro de Arquivo de Saida");
               }
               //.............................................
         } //Fim if
         else
         { 
           if(curMovCredPC > curMovDebPC)  // Movimento Credito Maior que Movimento Debito
           { 
            curMovCredPC = curMovCredPC - curMovDebPC;
            curMovDebPC  = 0;
            //-------------------------------------------------
            intNumeracaoClave    = intNumeracaoClave + 1;
            strClave             = "" + intNumeracaoClave;

            strDataLancam        = rs.getString("DATAFIN");    //strDataFinal.trim(); // DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
            strDataLancam        = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancam.trim(), "/");
            //strDataLancam        = strDataFinal.trim(); //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;

            strDebitoReduzido    = "0";
            strDebitoLongo       = "*";
            strCreditoReduzido   = rs.getString("CODIGOREDUZIDO");  //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
            strCreditoLongo      = strCodigoDeClassificacao.trim(); //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
            strValorDebito       = "0";
            strValorCredito      = "" + curMovCredPC; //CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curMovCredPC));
            strCodigoHistorico   = "0";
            strComplemento       = strComplementoDigitado;
            strNaoPrimeira       = "1";
            strNomeContaDebito   = "*";
            strNomeContaCredito  = strNomeDaConta; //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
            strTextoCodHistorico = ".";
            strValorPartida      = strValorCredito; //calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorCredito);
            //.................................................................
              ansArquivExport = "";
              ansArquivExport = "\" "
               + strClave.trim()             + "^"
               + strDataLancam.trim()        + "^"
               + strDebitoReduzido.trim()    + "^"
               + strDebitoLongo.trim()       + "^"
               + strCreditoReduzido.trim()   + "^"
               + strCreditoLongo.trim()      + "^"
               + strValorDebito.trim()       + "^"
               + strValorCredito.trim()      + "^"
               + strCodigoHistorico.trim()   + "^"
               + strComplemento.trim()       + "^"
               + strNaoPrimeira.trim()       + "^"
               + strNomeContaDebito.trim()   + "^"
               + strNomeContaCredito.trim()  + "^"
               + strTextoCodHistorico.trim() + "^"
               + strValorPartida.trim()     // + "^"
               + "\"\n";

               //.................................................................
               strLinhaExportar = ansArquivExport;
               //.............................................                                     
               try
               {
                 for(int intK = 0; intK < strLinhaExportar.length(); intK++)
                 {
                   intCaractereExportar = strLinhaExportar.charAt(intK); //, intK+1) ;
                   fout.write(intCaractereExportar);
                 }
               }         
               catch(IOException e)
               {
                 System.out.println("Erro de Arquivo de Saida");
               }
               //.............................................
           } //Fim ifend
         } //Fim else end;
       break; //Final Movimento end;

     case 3: //SaldoFinal:
         //curSaldFinDebPC
         //...........................................................
            curInicDebPC     = dblSaldInicDeb  ; 
            curInicCredPC    = dblSaldInicCred ; 
            curMovDebPC      = dblMovDeb       ; 
            curMovCredPC     = dblMovCred      ; 
            curSaldFinDebPC  = dblSaldFinDeb   ; 
            curSaldFinCredPC = dblSaldFinCred  ; 
         //.................................................................
         if(curSaldFinDebPC > 0 ) // Lan�amento d�bito
         { 
           intNumeracaoClave    = intNumeracaoClave + 1;
           strClave             = "" + intNumeracaoClave;

           strDataLancam        = rs.getString("DATAFIN");    //strDataFinal.trim(); // DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
           strDataLancam        = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancam.trim(), "/");

           strDebitoReduzido    = rs.getString("CODIGOREDUZIDO");  //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
           strDebitoLongo       = strCodigoDeClassificacao.trim(); //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
           strCreditoReduzido   = "0";
           strCreditoLongo      = "*";
           strValorDebito       = rs.getString("SALDFINDEB");  //CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curSaldFinDebPC));
           strValorCredito      = "0";
           strCodigoHistorico   = "0";
           strComplemento       = strComplementoDigitado;
           strNaoPrimeira       = "1";
           strNomeContaDebito   = strNomeDaConta; //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
           strNomeContaCredito  = "*";
           strTextoCodHistorico = ".";
           strValorPartida      = strValorDebito; //calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorDebito);   //mudar ponto para virgula
           //-------------------------------------------------
              ansArquivExport = "";
              ansArquivExport = "\" "
               + strClave.trim()             + "^"
               + strDataLancam.trim()        + "^"
               + strDebitoReduzido.trim()    + "^"
               + strDebitoLongo.trim()       + "^"
               + strCreditoReduzido.trim()   + "^"
               + strCreditoLongo.trim()      + "^"
               + strValorDebito.trim()       + "^"
               + strValorCredito.trim()      + "^"
               + strCodigoHistorico.trim()   + "^"
               + strComplemento.trim()       + "^"
               + strNaoPrimeira.trim()       + "^"
               + strNomeContaDebito.trim()   + "^"
               + strNomeContaCredito.trim()  + "^"
               + strTextoCodHistorico.trim() + "^"
               + strValorPartida.trim() //     + "^"
               + "\"\n";
               //.................................................................
               strLinhaExportar = ansArquivExport;
               //.............................................                                     
               try
               {
                 for(int intK = 0; intK < strLinhaExportar.length(); intK++)
                 {
                   intCaractereExportar = strLinhaExportar.charAt(intK); //, intK+1) ;
                   fout.write(intCaractereExportar);
                 }
               }         
               catch(IOException e)
               {
                 System.out.println("Erro de Arquivo de Saida");
               }
               //.............................................
         } //Fim ifend
         else
         { 
           if( curSaldFinCredPC > 0) // Lancamento Credito
           { 
           //-------------------------------------------------
            intNumeracaoClave    = intNumeracaoClave + 1;
            strClave             = "" + intNumeracaoClave;

            strDataLancam        = rs.getString("DATAFIN");    //strDataFinal.trim(); // DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
            strDataLancam        = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancam.trim(), "/");

            strDebitoReduzido    = "0";
            strDebitoLongo       = "*";
            strCreditoReduzido   = rs.getString("CODIGOREDUZIDO");  //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
            strCreditoLongo      = strCodigoDeClassificacao.trim(); //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
            strValorDebito       = "0";
            strValorCredito      = rs.getString("SALDFINCRED");    //CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curSaldFinCredPC));
            strCodigoHistorico   = "0";
            strComplemento       = strComplementoDigitado;
            strNaoPrimeira       = "1";
            strNomeContaDebito   = "*";
            strNomeContaCredito  = strNomeDaConta; //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
            strTextoCodHistorico = ".";
            strValorPartida      = strValorCredito; //calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorCredito);
            //-------------------------------------------------
              ansArquivExport = "";
              ansArquivExport = "\" "
               + strClave.trim()             + "^"
               + strDataLancam.trim()        + "^"
               + strDebitoReduzido.trim()    + "^"
               + strDebitoLongo.trim()       + "^"
               + strCreditoReduzido.trim()   + "^"
               + strCreditoLongo.trim()      + "^"
               + strValorDebito.trim()       + "^"
               + strValorCredito.trim()      + "^"
               + strCodigoHistorico.trim()   + "^"
               + strComplemento.trim()       + "^"
               + strNaoPrimeira.trim()       + "^"
               + strNomeContaDebito.trim()   + "^"
               + strNomeContaCredito.trim()  + "^"
               + strTextoCodHistorico.trim() + "^"
               + strValorPartida.trim()     // + "^"
               + "\"\n";
               //.................................................................
               strLinhaExportar = ansArquivExport;
               //.............................................                                     
               try
               {
                 for(int intK = 0; intK < strLinhaExportar.length(); intK++)
                 {
                   intCaractereExportar = strLinhaExportar.charAt(intK); //, intK+1) ;
                   fout.write(intCaractereExportar);
                 }
               }         
               catch(IOException e)
               {
                 System.out.println("Erro de Arquivo de Saida");
               }
               //.............................................
           } //Fim if end;
         } //Fim else end;
         //.................................................................
         break;

       } //Fim swhitch

    } //Fim while

    try
    {
      fout.close();
    }
    catch(Exception e)
    {
      System.out.println("erro ao fechar arquivo PlanCont.txt");
    }
      //----------------------------------------------------------

    }
    catch(SQLException e) //fim (1)
    {
      System.out.println("(2) SQL Exception... Erro dos Bravos");
      e.printStackTrace();
    }

    return(intErro);
  } //Fim dunga

  //===============================================================================

  public int verificarSeCodigoReduzidoExiste(Connection con, int intCodigoReduzido)
  {
     int intErro = 0;
     long lngContagem = 0;
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
        System.out.println(">>>>>> conn igual a null verificarSeCodigoReduzidoExiste <<<<<<");
        //...............................................................
        try 
        {
           ConectarFirebird fireBird  = new ConectarFirebird();
           conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
           }
           else
           {
             System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
           }
           //new UPlanoContas(conn);      
        }
        catch(Exception ex) 
        {
          ex.printStackTrace();
        }
      } 
      else
      {
        //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
      }  //fim if..else
      //......................................................
      //conn.setAutoCommit(false);
      //......................................................
      if(intCodigoReduzido < 1)
      {
         //"200 Codigo Reduzido N�O encontrado"
         intErro = 200;
         return(intErro);
      }
      //--------------------- Ver se Tabela Plano de Contas Vazio --------
      Statement stm = conn.createStatement();
      strConsultaSQL = "select count(*) from planodecontas where TipoDeConta = 'A' and CODIGOREDUZIDO = " + intCodigoReduzido;  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         intErro = 200;
       }
       //conn.commit();
       //conn.setAutoCommit(true);
      }
      catch(SQLException e) //fim (1)
      {
        System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
        e.printStackTrace();
      }
      return(intErro);
  }
  //======= verificarSeCodigoReduzidoExisteTodasContas =====================
   public int verificarSeCodigoReduzidoExisteTodasContas(Connection con, int intCodigoReduzido)
   {
     int intErro = 0;
     long lngContagem = 0;
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
        System.out.println(">>>>>> conn igual a null verificarSeCodigoReduzidoExiste <<<<<<");
        //...............................................................
        try 
        {
           ConectarFirebird fireBird  = new ConectarFirebird();
           conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
           }
           else
           {
             System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
           }
           //new UPlanoContas(conn);      
        }
        catch(Exception ex) 
        {
          ex.printStackTrace();
        }
      } 
      else
      {
        //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
      }  //fim if..else
      //......................................................
      //conn.setAutoCommit(false);
      //......................................................
      if(intCodigoReduzido < 1)
      {
         //"200 Codigo Reduzido N�O encontrado"
         intErro = 200;
         return(intErro);
      }
      //--------------------- Ver se Tabela Plano de Contas Vazio --------
      Statement stm = conn.createStatement();
      strConsultaSQL = "select count(*) from planodecontas where CODIGOREDUZIDO = " + intCodigoReduzido;  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         intErro = 200;
       }
       //conn.commit();
       //conn.setAutoCommit(true);
      }
      catch(SQLException e) //fim (1)
      {
        System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
        e.printStackTrace();
      }
      return(intErro);


   } //Fim verificarSeCodigoReduzidoExisteTodasContas
  //========================================================================
  //--------------------------- verificarSeEcontaAnalitica -----------------
/*  falta implementar
  public int     verificarSeEcontaAnalitica(Connection con, int intCodigoReduzido)
  {
     int intErro = 0;
     long lngContagem = 0;
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
        System.out.println(">>>>>> conn igual a null verificarSeCodigoReduzidoExiste <<<<<<");
        //...............................................................
        try 
        {
           ConectarFirebird fireBird  = new ConectarFirebird();
           conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
           }
           else
           {
             System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
           }
           //new UPlanoContas(conn);      
        }
        catch(Exception ex) 
        {
          ex.printStackTrace();
        }
      } 
      else
      {
        //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
      }  //fim if..else
      //......................................................
      //conn.setAutoCommit(false);
      //......................................................
      if(intCodigoReduzido < 1)
      {
         //"200 Codigo Reduzido N�O encontrado"
         intErro = 200;
         return(intErro);
      }
      //--------------------- Ver se Tabela Plano de Contas Vazio --------
      Statement stm = conn.createStatement();
      strConsultaSQL = "select * from planodecontas where TipoDeConta = 'A' and CODIGOREDUZIDO = " + intCodigoReduzido;  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         intErro = 200;
       }
       //conn.commit();
       //conn.setAutoCommit(true);
      }
      catch(SQLException e) //fim (1)
      {
        System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
        e.printStackTrace();
      }
      return(intErro);


 
  } //Fim verificarSeEcontaAnalitica
*/
  //=================== verificarSeCodigoContabilExiste (3 m�todos) ------------------
   //---------(1)--------- verificaca��o a partir do c�digo cont�bil  --------------------
   public int verificarSeCodigoContabilExiste(Connection con, String strCodigoContabil)
   {
     int intErro = 0;
     long lngContagem = 0;
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
          System.out.println(">>>>>> conn igual a null verificarSeCodigoContabilExiste <<<<<<");
          //...............................................................
          try 
          {
             ConectarFirebird fireBird  = new ConectarFirebird();
             conn = fireBird.abrirBD();
             if(conn == null)
             {
               System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
             }
             else
             {
               System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
             }
             //new UPlanoContas(conn);      
          }
          catch(Exception ex) 
          {
            ex.printStackTrace();
          }
       } 
       else
       {
         //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
       }  //fim if..else

        //"228 O C�digo Cont�bil j� existe"
       //......................................................
       if(strCodigoContabil.trim().equals("") == true)
       {
          //229 O texto do C�digo Contabil est� em branco"
          intErro = 229;
          return(intErro);
       }
       //--------------------- Ver se Tabela Plano de Contas Vazio --------
       Statement stm = conn.createStatement();
       strConsultaSQL = "select count(*) from planodecontas where  CODIGODECLASSIFICACAO = '" + strCodigoContabil + "'";

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"204 C�digo Cont�bil N�O encontrado"
         intErro = 204;
       }

    }
    catch(SQLException e) //fim (1)
    {
      System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
      e.printStackTrace();
    }
    return(intErro);
  } //Fim a partir do codigo contabil int

   //---------(2)--------- verificaca��o a partir do c�digo cont�bil  --------------------
   public boolean verificarSeCodigoContabilExisteBoolean(Connection con, String strCodigoContabil)
   {
     boolean bolErro = false;
     long lngContagem = 0;
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
          System.out.println(">>>>>> conn igual a null verificarSeCodigoContabilExiste <<<<<<");
          //...............................................................
          try 
          {
             ConectarFirebird fireBird  = new ConectarFirebird();
             conn = fireBird.abrirBD();
             if(conn == null)
             {
               System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
             }
             else
             {
               System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
             }
             //new UPlanoContas(conn);      
          }
          catch(Exception ex) 
          {
            ex.printStackTrace();
          }
       } 
       else
       {
         //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
       }  //fim if..else

        //"228 O C�digo Cont�bil j� existe"
       //......................................................
       //if(strCodigoContabil.trim().equals("") == true)
       //{
       //   //229 O texto do C�digo Contabil est� em branco"
       //   intErro = 229;
       //   return(intErro);
       //}
       //--------------------- Ver se Tabela Plano de Contas Vazio --------
       Statement stm = conn.createStatement();
       strConsultaSQL = "select count(*) from planodecontas where  CODIGODECLASSIFICACAO = '" + strCodigoContabil + "'";

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"204 C�digo Cont�bil N�O encontrado"
         bolErro = false;
       }
       else
       {
          bolErro = true;
       }
    }
    catch(SQLException e) //fim (1)
    {
      System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
      e.printStackTrace();
    }
    return(bolErro);
  } //Fim a partir do codigo contabil boolean

   //-------(3)----------- verificaca��o a partir de codigo reduzido --------------------
   public int verificarSeCodigoContabilExiste(Connection con, String strCodigoContabil, int intCodigoReduzido)
   {
     int intErro = 0;
     long lngContagem = 0;
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
          System.out.println(">>>>>> conn igual a null verificarSeCodigoContabilExiste <<<<<<");
          //...............................................................
          try 
          {
             ConectarFirebird fireBird  = new ConectarFirebird();
             conn = fireBird.abrirBD();
             if(conn == null)
             {
               System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
             }
             else
             {
               System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
             }
             //new UPlanoContas(conn);      
          }
          catch(Exception ex) 
          {
            ex.printStackTrace();
          }
       } 
       else
       {
         //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
       }  //fim if..else
       //......................................................
       if(intCodigoReduzido < 1)
       {
          //"204 C�digo Cont�bil N�O encontrado"
          intErro = 204;
          return(intErro);
       }
       //--------------------- Ver se Tabela Plano de Contas Vazio --------
       Statement stm = conn.createStatement();
       strConsultaSQL = "select count(*) from planodecontas where TipoDeConta = 'A' and CODIGOREDUZIDO = " + intCodigoReduzido  + " AND CODIGODECLASSIFICACAO  = '" + strCodigoContabil + "'";

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         intErro = 200;
       }

    }
    catch(SQLException e) //fim (1)
    {
      System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
      e.printStackTrace();
    }
    return(intErro);
  }


  //-------------------------------------------------------------------------------
  public int verSeTabelaPlanoContasVazio(Connection con) //"206 A tabela PlanoDeContas est� vazia"
  {
     int intErro = 0;

      long lngContagem = 0;

      //try
      //{
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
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
         //--------------------- Ver se Tabela Plano de Contas Vazio --------
         Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
         strConsultaSQL = "select count(*) from planodecontas where tipodeconta = 'A'";  
         ResultSet rs = stm.executeQuery(strConsultaSQL); 
         rs.next();
         if(rs.getLong(1) < 1)
         {
           //"206 A tabela PlanoDeContas est� vazia"
           intErro = 206;
         }
      }
      catch(SQLException e) //fim (1)
      {
        System.out.println("(2) SQL Exception... Erro dos Bravos");
        e.printStackTrace();
      }
      return(intErro);
  }
  //====================================================
//01110
  public int determinarOGrauDaConta(String ansCodContabil)
  {
    int intI    = 0;
    int intGrau = 0;
    int intLen  = 0;
    String strCodContabil = "";
    strCodContabil = ansCodContabil.trim();

    intLen = strCodContabil.length();

    for(intI = 0; intI < intLen; intI++)
    {
      if(strCodContabil.charAt(intI) == '.')
      { 
        intGrau += 1;
      }
    }
    intGrau += 1;
    return intGrau;
  }
  //================== importarPlanoDeContas =================

  public int importarPlanoDeContas(Connection con)
  {
    int intErro     = 0; 
    String strLinha = "";
    String strLinhaTokens = ""; 
    String strToken = "";
    int intI        = 0;
    StringTokenizer stTokenizer;

    int intContaTokens = 0;
    //------------------------------
    String strCodigoReduzido        = "";
    String strTipoDeConta           = "";
    String strCodigoDeClassificacao = "";
    String strNomeDaConta           = "";
    String strSaldoIniciacao        = "";
    String strGrau                  = "";
    String strDataInic              = "";
    String strDataFin               = "";
    String strSaldInicDeb           = "0";
    String strSaldInicCred          = "0";
    String strMovDeb                = "0";
    String strMovCred               = "0";
    String strSaldFinDeb            = "0";
    String strSaldFinCred           = "0";
    //------------------------------

    UCalamGeral  calamgeral  = new UCalamGeral();
    UPlanoContas planoContas = new UPlanoContas();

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
              System.out.println("1. UPlanoContas importarPlanoDeContas conn igual null");
            }
            else
            {
              System.out.println("2. UPlanoContas importarPlanoDeContas conn NOT igual null");
            }
            //new UPlanoContas(conn);      
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
         //.............................................
       } 
       else
       {
         //System.out.println("3. UPlanoContas importarPlanoDeContas conn diferente de null");
       }  //fim if..else
       //......................................................
     }  //Fim Try

     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(4) SQL Exception... 6. Erro dos Bravos -- UPlanoContas importarPlanoDeContas");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

    //------------------------------
    byte buff[] = new byte[1];
    try 
    {
      InputStream fileIn = new FileInputStream("PlanCont.txt");
      while(( intI =  fileIn.read(buff)) != -1)
      {
        String strCaractere = new String(buff);
        if(strCaractere.equals("\n") == true)
        {
        //System.out.println(strLinha);

          intContaTokens = 0;
          strLinhaTokens = "";
          stTokenizer = new StringTokenizer(strLinha,"^");
          //----------------------------------------------
          while(stTokenizer.hasMoreElements())
          {
            strToken = "";
            strToken += stTokenizer.nextElement();
            //System.out.println(strToken);
            intContaTokens += 1;
            //------------------------------

            switch(intContaTokens)
            {
              case  1:
               strCodigoReduzido        = strToken;
               break;
              case  2:
               strTipoDeConta           = strToken;
               break;
              case  3:
               strCodigoDeClassificacao = strToken;
               break;
              case  4:
               strNomeDaConta           = strToken;
               break;
              case  5:
               strSaldoIniciacao        = strToken;
               break;
          } //Fim switch
          //------------------------------

         } //Fim while

         strGrau         = "" + planoContas.determinarOGrauDaConta(strCodigoDeClassificacao);
         strDataInic     = calamgeral.obterDataDeHojeJava();    
         strDataFin      = calamgeral.obterDataDeHojeJava();
         strSaldInicDeb  = "0";
         strSaldInicCred = "0";
         strMovDeb       = "0";
         strMovCred      = "0";
         strSaldFinDeb   = "0";
         strSaldFinCred  = "0";
         //.............................................

         strConsultaSQL = "INSERT INTO PLANODECONTAS VALUES ("
           + ""  + strCodigoReduzido        + ","
           + "'" + strTipoDeConta           + "',"
           + "'" + strCodigoDeClassificacao + "',"
           + "'" + strNomeDaConta           + "',"
           + ""  + strSaldoIniciacao        + ","
           + ""  + strGrau                  + ","
           + "'" + strDataInic              + "',"
           + "'" + strDataFin               + "',"
           + ""  + strSaldInicDeb           + ","
           + ""  + strSaldInicCred          + ","
           + ""  + strMovDeb                + ","
           + ""  + strMovCred               + ","
           + ""  + strSaldFinDeb            + ","
           + ""  + strSaldFinCred           + ")";

         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos");
           ex.printStackTrace();
         }

         //.............................................
         //----------------------------------------
         strLinhaTokens = "";
         strLinhaTokens = "{"     
           + "'" + strCodigoReduzido        + "',"
           + "'" + strTipoDeConta           + "',"
           + "'" + strCodigoDeClassificacao + "',"
           + "'" + strNomeDaConta           + "',"
           + "'" + strSaldoIniciacao        + "',"
           + "'" + strGrau                  + "',"
           + "'" + strDataInic              + "',"
           + "'" + strDataFin               + "',"
           + "'" + strSaldInicDeb           + "',"
           + "'" + strSaldInicCred          + "',"
           + "'" + strMovDeb                + "',"
           + "'" + strMovCred               + "',"
           + "'" + strSaldFinDeb            + "',"
           + "'" + strSaldFinCred           + "'}";


          //----------------------------------------
//          System.out.println(strLinhaTokens);   
//          System.out.println("------------------------------------------");
          strLinhaTokens = "";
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
  } //Fim importarLancamAux

  //====================================================
  public int  esvaziarTabelaPlanoContas(Connection con)
  {
     int intErro = 0;

     //---------------------- Acessando o Firebird ----------------------------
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
              System.out.println("1. UPlanoContas esvaziarTabelaPlanoContas conn igual null");
            }
            else
            {
              System.out.println("2. UPlanoContas esvaziarTabelaPlanoContas conn NOT igual null");
            }
            new UPlanoContas(conn);      
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
         //.............................................
         strConsultaSQL = "DELETE FROM PlanoDeContas";
         Statement stm = conn.createStatement();

         int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         //.............................................
   
       } 
       else
       {
         //System.out.println("conn diferente de null");
       }  //fim if..else
       //......................................................

     }  //Fim Try

     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(3) SQL Exception... 5. Erro dos Bravos UPlanoContas esvaziarTabelaPlanoContas");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

     return (intErro);

  } //Fim esvaziarTabelaPlanoContas
  //=====================================================
   //------------------- contar linhas -------------
   public long contarLinhasTabelaPlanoDeContas(Connection con) 
   {
      String strConsultaSQL = "";
      strConsultaSQL = "Select count(codigoreduzido) from planodecontas";

      conn = con;
      if(conn == null){ System.out.println("###### conn = null #####");}

      long lngContagem = 0;

      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        lngContagem = rs.getLong(1);
        return lngContagem;

      }

      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas contarLinhasTabelaPlanoDeContas");
        e.printStackTrace();
      }
      return lngContagem;

   } //Fim contarLinhasTabelaPlanoDeContas

   //=== 2 ================================================
   public long contarLinhasTabelaPlanoDeContas(Connection con, String strSQLConsulta) 
   {
      long lngContagem = 0;
      String strConsultaSQL = strSQLConsulta.trim();
      //--------------------------------------------------------
      conn = con;
      if(conn == null)
      try 
      {
        ativarConexaoFirebird();
      }  //Fim Try
      catch(Exception ex) 
      {
        ex.printStackTrace();
      }
      //--------------------------------------------------------

//oottoo
      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
        if(rs.last() == false)
        {
           System.out.println("Falso");    
           return 0;
        }
        else
        {
          rs = stm.executeQuery(strConsultaSQL);
          rs.next(); 
          lngContagem =  rs.getLong(1);
          return lngContagem;
        }
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas contarLinhasTabelaPlanoDeContas");
        e.printStackTrace();
      }
      return lngContagem;

   } //Fim contarLinhasTabelaPlanoDeContas - com SQL


   //====================================================
   //public int verificarSeContaEAnalitica(Connection con,int intCodigoReduzido)
   //{
   //  boolean bolResposta = false;
   //  return bolResposta;
   //}
   //====================================================
   public int verificarSeContaEAnalitica(Connection con, String strCodigoContabil)   
   {
     int intErro = 0;
     long lngContagem = 0;
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
          System.out.println(">>>>>> conn igual a null verificarSeCodigoContabilExiste <<<<<<");
          //...............................................................
          try 
          {
             ConectarFirebird fireBird  = new ConectarFirebird();
             conn = fireBird.abrirBD();
             if(conn == null)
             {
               System.out.println("1. UPlanoContas verificarSeContaEAnalitica con igual null");
             }
             else
             {
               System.out.println("2. UPlanoContas verificarSeContaEAnalitica con NOT igual null");
             }
             //new UPlanoContas(conn);      
          }
          catch(Exception ex) 
          {
            ex.printStackTrace();
          }
       } 
       else
       {
         //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
       }  //fim if..else
       //--------------------- Ver se Tabela Plano de Contas Vazio --------
       Statement stm = conn.createStatement();
       strConsultaSQL = "select count(*) from planodecontas where TipoDeConta = 'A' and CODIGODECLASSIFICACAO  = '" + strCodigoContabil + "'";

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"204 C�digo Cont�bil N�O encontrado"
         intErro = -204;
         return intErro;
       }
       //................................................
       strConsultaSQL = "select * from planodecontas where CODIGODECLASSIFICACAO  = '" + strCodigoContabil + "'";

       rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       intErro        = rs.getInt("CODIGOREDUZIDO");

       //if(rs.getLong(1) < 1)
       //{
       //  //"204 C�digo Cont�bil N�O encontrado"
       //  intErro = -204;
       //  return intErro;
       //}

       return intErro;

    }
    catch(SQLException e) //fim (1)
    {
      System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
      e.printStackTrace();
    }
    return(intErro);

   }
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

  //-------------------------- Determinar Codigo Contabil Pai --------------------
  public String determinarCodContabilPai(String strCodContabilFilho )
  {
    String strCodigoContabilPai  = "";
    int    intPosicaoUltimoPonto = 0;
    int    intI                  = 0;
    String ansChar               = "";

    strCodContabilFilho = strCodContabilFilho.trim();

    if(strCodContabilFilho.trim().equals("0") ||
       strCodContabilFilho.trim().equals("1") ||
       strCodContabilFilho.trim().equals("2") ||
       strCodContabilFilho.trim().equals("3") ||
       strCodContabilFilho.trim().equals("4") ||
       strCodContabilFilho.trim().equals("5") ||
       strCodContabilFilho.trim().equals("6") ||
       strCodContabilFilho.trim().equals("7") ||
       strCodContabilFilho.trim().equals("8") ||
       strCodContabilFilho.trim().equals("9") )
    {
        // C�digo Raiz, n�o tem pai
        strCodigoContabilPai = strCodContabilFilho;
    }
    else
    {  // Codigo Pai
       // Posi�ao do �ltimo ponto
      for(intI = 0; intI < strCodContabilFilho.length(); intI++)
      {
         ansChar = strCodContabilFilho.substring(intI,intI + 1); //  ,intI,1);
         if( ansChar.equals(".") )
         {
            intPosicaoUltimoPonto = intI;
         }
      }
      // Texto at� antes do �ltimo ponto
      strCodContabilFilho  = strCodContabilFilho.substring(0,intPosicaoUltimoPonto);
      strCodigoContabilPai = strCodContabilFilho;
    }
    return strCodigoContabilPai;

  } //Fim DeterminarCodContabilPai

  // ------------------------ testarSomas ------------------------
  public String  testarSomas(Connection con, int intSaldoOuMovimento, boolean bolSoAnaliticas) //SaldoOuMovimento: 1 inicial, 2 movdeb, 3 movcred, 4 final
  {
    String strSomaOuSaldo = "";
    conn = con;
    reAtivarConexao(conn);
    if(intSaldoOuMovimento < 1 || intSaldoOuMovimento > 4)
    {
      //"224 Erro ao Testar Somas do Plano de Contas"
      strSomaOuSaldo = "Erro 224";       
      return strSomaOuSaldo;
    }

    if(bolSoAnaliticas == true)
    {
       strConsultaSQL = "select sum(saldinicdeb) inicdeb, sum(saldiniccred) as iniccred, " +
          " sum(movdeb) as movideb, sum(movcred) as movicred, " +
          " sum(saldfindeb) as findeb, sum(saldfincred) as fincred " +
          " from planodecontas where tipodeconta = 'A' ";
    }
    else
    {
       strConsultaSQL = "select sum(saldinicdeb) inicdeb, sum(saldiniccred) as iniccred, " +
          " sum(movdeb) as movideb, sum(movcred) as movicred, " +
          " sum(saldfindeb) as findeb, sum(saldfincred) as fincred " +
          " from planodecontas ";
    }

    double dblSaldoInicial     = 0;
    double dblMovimentoDebito  = 0;
    double dblMovimentoCredito = 0;
    double dblSaldoFinal       = 0;

    try
    {
      Statement stm = conn.createStatement();
      ResultSet rs = stm.executeQuery(strConsultaSQL); 
      rs.next();

      NumberFormat nf = NumberFormat.getInstance();

      switch(intSaldoOuMovimento)
      {
        case 1:    
         dblSaldoInicial     = rs.getDouble("inicdeb") - rs.getDouble("iniccred");
          strSomaOuSaldo = nf.format(dblSaldoInicial);
          break; 
        case 2:
          dblMovimentoDebito  = rs.getDouble("movideb");
          strSomaOuSaldo = nf.format(dblMovimentoDebito);
          break;
        case 3:
          dblMovimentoCredito = rs.getDouble("movicred");
          strSomaOuSaldo = nf.format(dblMovimentoCredito);
          break;
        case 4:        
          dblSaldoFinal       = rs.getDouble("findeb") - rs.getDouble("fincred");
          strSomaOuSaldo = nf.format(dblSaldoFinal);
          break;
        default:
          strSomaOuSaldo = "Erro 224";
          break;
      }
   }  
   catch(SQLException e)
   {
     System.out.println("(2) SQL Exception... Erro dos Bravos");
      e.printStackTrace();
   }
   //---------------------------------------------------------------



/*
select sum(saldinicdeb) inicdeb, sum(saldiniccred) as iniccred,
       sum(movdeb) as movideb, sum(movcred) as movicred,
       sum(saldfindeb) as findeb, sum(saldfincred) as fincred
from planodecontas

select sum(saldinicdeb) inicdeb, sum(saldiniccred) as iniccred,
       sum(movdeb) as movideb, sum(movcred) as movicred,
       sum(saldfindeb) as findeb, sum(saldfincred) as fincred
from planodecontas
where tipodeconta = 'A'
*/




    return strSomaOuSaldo;
  }

  //----------------------------------- obterCodigoContabil ----------------
  public String  obterCodigoContabil(Connection con, int intCodigoReduzido)
  {
     String strCodigoContabil = "";
     //int intErro = 0;
     long lngContagem = 0;
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
        System.out.println(">>>>>> conn igual a null verificarSeCodigoReduzidoExiste <<<<<<");
        //...............................................................
        try 
        {
           ConectarFirebird fireBird  = new ConectarFirebird();
           conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
           }
           else
           {
             System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
           }
           //new UPlanoContas(conn);      
        }
        catch(Exception ex) 
        {
          ex.printStackTrace();
        }
      } 
      else
      {
        //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
      }  //fim if..else
      //......................................................
      //conn.setAutoCommit(false);
      //......................................................
      if(intCodigoReduzido < 1)
      {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strCodigoContabil = "-200";
         return(strCodigoContabil);
      }
      //--------------------- Ver se Tabela Plano de Contas Vazio --------
      Statement stm = conn.createStatement();
      strConsultaSQL = "select count(*) from planodecontas where TipoDeConta = 'A' and CODIGOREDUZIDO = " + intCodigoReduzido;  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strCodigoContabil = "-200";
         return strCodigoContabil; 
       }
      stm = conn.createStatement();
      strConsultaSQL = "select * from planodecontas where TipoDeConta = 'A' and CODIGOREDUZIDO = " + intCodigoReduzido;  

       rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       strCodigoContabil = rs.getString("CODIGODECLASSIFICACAO");
       strCodigoContabil = strCodigoContabil.trim();

    }
    catch(SQLException e) //fim (1)
    {
        System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
        e.printStackTrace();
    }

    return strCodigoContabil;

  } //Fim obterCodigoContabil
  //--------------------------- obterCodigoContabilTodosTipos -----------------
  public String obterCodigoContabilTodosTipos(Connection con, int intCodigoReduzido)
  {
     String strCodigoContabil = "";
     //int intErro = 0;
     long lngContagem = 0;
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
        System.out.println(">>>>>> conn igual a null verificarSeCodigoReduzidoExiste <<<<<<");
        //...............................................................
        try 
        {
           ConectarFirebird fireBird  = new ConectarFirebird();
           conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
           }
           else
           {
             System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
           }
           //new UPlanoContas(conn);      
        }
        catch(Exception ex) 
        {
          ex.printStackTrace();
        }
      } 
      else
      {
        //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
      }  //fim if..else
      //......................................................
      //conn.setAutoCommit(false);
      //......................................................
      if(intCodigoReduzido < 1)
      {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strCodigoContabil = "-200";
         return(strCodigoContabil);
      }
      //--------------------- Ver se Tabela Plano de Contas Vazio --------
      Statement stm = conn.createStatement();
      strConsultaSQL = "select count(*) from planodecontas where  CODIGOREDUZIDO = " + intCodigoReduzido;  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strCodigoContabil = "-200";
         return strCodigoContabil; 
       }
      stm = conn.createStatement();
      strConsultaSQL = "select * from planodecontas where  CODIGOREDUZIDO = " + intCodigoReduzido;  

       rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       strCodigoContabil = rs.getString("CODIGODECLASSIFICACAO");
       strCodigoContabil = strCodigoContabil.trim();

    }
    catch(SQLException e) //fim (1)
    {
        System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
        e.printStackTrace();
    }

    return strCodigoContabil;

  } //Fim obterCodigoContabilTodosTipos

  //--------------------------- obterNomeDaConta ---------------------------
  public String  obterNomeDaConta(Connection con, int intCodigoReduzido) 
  {
     String strNomeDaConta = "";
     //int intErro = 0;
     long lngContagem = 0;
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
        System.out.println(">>>>>> conn igual a null verificarSeCodigoReduzidoExiste <<<<<<");
        //...............................................................
        try 
        {
           ConectarFirebird fireBird  = new ConectarFirebird();
           conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
           }
           else
           {
             System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
           }
           //new UPlanoContas(conn);      
        }
        catch(Exception ex) 
        {
          ex.printStackTrace();
        }
      } 
      else
      {
        //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
      }  //fim if..else
      //......................................................
      //conn.setAutoCommit(false);
      //......................................................
      if(intCodigoReduzido < 1)
      {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strNomeDaConta = "-200";
         return(strNomeDaConta);
      }
      //--------------------- Ver se Tabela Plano de Contas Vazio --------
      Statement stm = conn.createStatement();
      strConsultaSQL = "select count(*) from planodecontas where TipoDeConta = 'A' and CODIGOREDUZIDO = " + intCodigoReduzido;  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strNomeDaConta = "-200";
         return strNomeDaConta; 
       }
      stm = conn.createStatement();
      strConsultaSQL = "select * from planodecontas where TipoDeConta = 'A' and CODIGOREDUZIDO = " + intCodigoReduzido;  

       rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       strNomeDaConta = rs.getString("NOMEDACONTA");
       strNomeDaConta = strNomeDaConta.trim();

    }
    catch(SQLException e) //fim (1)
    {
        System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
        e.printStackTrace();
    }

    return strNomeDaConta;

  } //Fim obteNomeDaConta
  //---------------------- obterTipoDaConta --------------------------
  public String  obterTipoDaConta(Connection con, int intCodigoReduzido) 
  {
     String strTipoDaConta    = "";
     String strCodigoReduzido = "";
     long lngContagem         = 0;
     conn                     = con;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
        System.out.println(">>>>>> conn igual a null verificarSeCodigoReduzidoExiste <<<<<<");
        //...............................................................
        try 
        {
           ConectarFirebird fireBird  = new ConectarFirebird();
           conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. UPlanoContas obterTipoDaConta con igual null");
           }
           else
           {
             System.out.println("2. UPlanoContas obterTipoDaConta con NOT igual null");
           }
           //new UPlanoContas(conn);      
        }
        catch(Exception ex) 
        {
          ex.printStackTrace();
        }
      } 
      else
      {
        //System.out.println("conn diferente de null obterTipoDaConta");
      }  //fim if..else
      //......................................................
      //......................................................
      if(intCodigoReduzido < 1)
      {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strTipoDaConta = "-200";
         return(strTipoDaConta);
      }
      //--------------------- Ver se Tabela Plano de Contas Vazio --------
      strCodigoReduzido = Integer.toString(intCodigoReduzido);

      Statement stm = conn.createStatement();
      strConsultaSQL = "select count(*) from planodecontas where CODIGOREDUZIDO = " + strCodigoReduzido;  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strTipoDaConta = "-200";
         return strTipoDaConta; 
       }
      stm = conn.createStatement();
      strConsultaSQL = "select * from planodecontas where CODIGOREDUZIDO = " + strCodigoReduzido;  

       rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       strTipoDaConta = rs.getString("TIPODECONTA");
       strTipoDaConta = strTipoDaConta.trim();

    }
    catch(SQLException e) //fim (1)
    {
        System.out.println("(3) SQL Exception... UPlanoContas obterTipoDeConta ... Erro dos Bravos");
        e.printStackTrace();
    }

    return strTipoDaConta;

  } //Fim obterTipoDaConta

  // ================== VerSeTemContaFilho ==========================  
  public boolean verSeTemContaFilho(Connection con, String strCodigoClassificacaoPai)
  {
     boolean bolTemContaFilho = true;
     long lngContagem         = 0;

     strCodigoClassificacaoPai = strCodigoClassificacaoPai.trim();
     conn = con;

      //......................................................
      if(strCodigoClassificacaoPai.equals("") )
      {
         bolTemContaFilho = true;
         return(bolTemContaFilho);
      }
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
        System.out.println(">>>>>> conn igual a null verificarSeCodigoReduzidoExiste <<<<<<");
        //...............................................................
        try 
        {
           ConectarFirebird fireBird  = new ConectarFirebird();
           conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. UPlanoContas verSeTemContaFilho con igual null");
           }
           else
           {
             System.out.println("2. UPlanoContas verSeTemContaFilho con NOT igual null");
           }
           //new UPlanoContas(conn);      
        }
        catch(Exception ex) 
        {
          ex.printStackTrace();
        }
      } 
      else
      {
        //System.out.println("conn diferente de null obterTipoDaConta");
      }  //fim if..else
      //......................................................
      //--------------------- Ver se Tabela Plano de Contas Vazio --------

      Statement stm = conn.createStatement();
      strConsultaSQL = "select count(*) as contagem from planodecontas where codigodeclassificacao like '" + strCodigoClassificacaoPai.trim() + "%'";  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       lngContagem = rs.getLong("CONTAGEM");

    }
    catch(SQLException e) //fim (1)
    {
        System.out.println("(3) SQL Exception... UPlanoContas obterTipoDeConta ... Erro dos Bravos");
        e.printStackTrace();
    }

    if(lngContagem > 1 || lngContagem < 1)
    {
      bolTemContaFilho = true;
    }
    else
    {
      bolTemContaFilho = false;
    }

    return bolTemContaFilho;

  } //Fim verSeTemContaFilho

  //======================== alterarUmRegistro =======================
  public int alterarUmaConta(Connection con, 
      String strCODIGOREDUZIDO       ,  
      String strTIPODECONTA          ,
      String strCODIGODECLASSIFICACAO,
      String strNOMEDACONTA          ,
      String strSALDOINICIACAO       ,
      String strGRAU                 ,
      String strDATAINI              ,
      String strDATAFIN              ,
      String strSALDINICDEB          ,
      String strSALDINICCRED         ,
      String strMOVDEB               ,
      String strMOVCRED              ,
      String strSALDFINDEB           ,
      String strSALDFINCRED          )
  {
     int intErro = 0;
     int intI    = 0;
     //------------------------------
      String strCODIGOREDUZIDO_inc        = "";  
      String strTIPODECONTA_inc           = "";
      String strCODIGODECLASSIFICACAO_inc = "";
      String strNOMEDACONTA_inc           = "";
      String strSALDOINICIACAO_inc        = "";
      String strGRAU_inc                  = "";
      String strDATAINI_inc               = "";
      String strDATAFIN_inc               = "";
      String strSALDINICDEB_inc           = "";
      String strSALDINICCRED_inc          = "";
      String strMOVDEB_inc                = "";
      String strMOVCRED_inc               = "";
      String strSALDFINDEB_inc            = "";
      String strSALDFINCRED_inc           = "";

     //------------------------------
     UCalamGeral  calamgeral    = new UCalamGeral();
     UParamVar    paramvar      = new UParamVar();
     //UPlanoContas planodecontas = new UPlanoContas();
     //UHistoricos  historicos    = new UHistoricos();
     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     try 
     {
       ativarConexaoFirebird();
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     //System.out.println("  >>>> Iniciando <<<<");

     strCODIGOREDUZIDO_inc = strCODIGOREDUZIDO.trim();
     if(strCODIGOREDUZIDO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strCODIGOREDUZIDO_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     //--------------------------------------------------------
     strTIPODECONTA_inc = strTIPODECONTA.trim(); 
     if(strTIPODECONTA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     //--------------------------------------------------------
     strCODIGODECLASSIFICACAO_inc = strCODIGODECLASSIFICACAO.trim();
     if(strCODIGODECLASSIFICACAO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     String strMascaraObtida = "";
     strMascaraObtida = paramvar.obterMascara(conn);
     intErro = paramvar.batimentoContraMascara(strCODIGODECLASSIFICACAO_inc, strMascaraObtida);
     if(intErro > 0)
     {
        return intErro; 
     }
     intErro = verificarSeCodigoContabilExiste(conn, strCODIGODECLASSIFICACAO_inc, Integer.parseInt(strCODIGOREDUZIDO_inc.trim()));     
     if(intErro > 0)
     {
        return intErro; 
     }
     //--------------------------------------------------------
     strNOMEDACONTA_inc = strNOMEDACONTA.trim();
     if(strNOMEDACONTA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     //--------------------------------------------------------
     strSALDOINICIACAO_inc = strSALDOINICIACAO.trim();
     if(strSALDOINICIACAO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDOINICIACAO_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDOINICIACAO_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDOINICIACAO_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strGRAU_inc = strGRAU.trim();
     if(strGRAU_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strGRAU_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     //----------------------------------------------------
     strDATAINI_inc = strDATAINI.trim();
     if(strDATAINI_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strDATAINI_inc = calamgeral.ajeitarData(strDATAINI_inc);
     intErro = calamgeral.conferirFormatoDeData(strDATAINI_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     // verificar se est� no periodo contabil
     //if(paramvar.bolVerificarSeDataEmPeriodo(conn, strDATAINI_inc) == false)
     //{
     //  //"331 A Data est� fora do per�odo cont�bil vigente"
     //  intErro = 331;
     //  return intErro;
     //}
     //----------------------------------------------------
     strDATAFIN_inc = strDATAFIN.trim();
     if(strDATAFIN_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strDATAFIN_inc = calamgeral.ajeitarData(strDATAFIN_inc);
     intErro = calamgeral.conferirFormatoDeData(strDATAFIN_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     // verificar se est� no periodo contabil

     //if(paramvar.bolVerificarSeDataEmPeriodo(conn, strDATAFIN_inc) == false)
     //{
     //  //"331 A Data est� fora do per�odo cont�bil vigente"
     //  intErro = 331;
     //  return intErro;
     //}
     //----------------------------------------------------
     strSALDINICDEB_inc   = strSALDINICDEB.trim();
     if(strSALDINICDEB_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDINICDEB_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDINICDEB_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDINICDEB_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strSALDINICCRED_inc = strSALDINICCRED.trim();
     if(strSALDINICCRED_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDINICCRED_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDINICCRED_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDINICCRED_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strMOVDEB_inc       = strMOVDEB.trim();
     if(strMOVDEB_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strMOVDEB_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strMOVDEB_inc);
     intErro = calamgeral.conferirValorMonetario(strMOVDEB_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strMOVCRED_inc      = strMOVCRED.trim();
     if(strMOVCRED_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strMOVCRED_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strMOVCRED_inc);
     intErro = calamgeral.conferirValorMonetario(strMOVCRED_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strSALDFINDEB_inc   = strSALDFINDEB.trim();
     if(strSALDFINDEB_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDFINDEB_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDFINDEB_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDFINDEB_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strSALDFINCRED_inc  = strSALDFINCRED.trim();
     if(strSALDFINCRED_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDFINCRED_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDFINCRED_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDFINCRED_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //+++++++++++++++++++++++++++++++++++++++++++++++++++++++



     //--------------------------------------------------------
     strConsultaSQL = "UPDATE PLANODECONTAS SET "              
        //+ " CODIGOREDUZIDO        =  " + strCODIGOREDUZIDO_inc        + " ,"
          + " TIPODECONTA           = '" +  strTIPODECONTA_inc          + "',"
          + " CODIGODECLASSIFICACAO = '" + strCODIGODECLASSIFICACAO_inc + "',"
          + " NOMEDACONTA           = '" + strNOMEDACONTA_inc           + "',"
          + " SALDOINICIACAO        =  " + strSALDOINICIACAO_inc        + ","
          + " GRAU                  =  " + strGRAU_inc                  + ","
          + " DATAINIC              = '" + strDATAINI_inc               + "',"
          + " DATAFIN               = '" + strDATAFIN_inc               + "',"
          + " SALDINICDEB           =  " + strSALDINICDEB_inc           + ","
          + " SALDINICCRED          =  " + strSALDINICCRED_inc          + ","
          + " MOVDEB                =  " + strMOVDEB_inc                + ","
          + " MOVCRED               =  " + strMOVCRED_inc               + ","
          + " SALDFINDEB            =  " + strSALDFINDEB_inc            + ","
          + " SALDFINCRED           =  " + strSALDFINCRED_inc           //+ ""
          + " WHERE CODIGOREDUZIDO  =  " + strCODIGOREDUZIDO_inc;

         //System.out.println(strConsultaSQL);

         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos/nincluirRegistro");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }

         //.............................................

         //.............................................
     return intErro;
  } //Fim alterarUmaConta

  //====================== Zerar Todos Campos de Valor ==============
  public int     zerarTodosCamposDeValorDoPlanoDeContas(Connection con)  
  {
     int intErro = 0;
     //------------------------------
     UCalamGeral  calamgeral    = new UCalamGeral();
     UParamVar    paramvar      = new UParamVar();
     //UPlanoContas planodecontas = new UPlanoContas();
     //UHistoricos  historicos    = new UHistoricos();
     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     try 
     {
       ativarConexaoFirebird();
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     //--------------------------------------------------------
     strConsultaSQL = "UPDATE PLANODECONTAS SET "              
          + " SALDINICDEB           =  0 ,"
          + " SALDINICCRED          =  0 ,"
          + " MOVDEB                =  0 ,"
          + " MOVCRED               =  0 ,"
          + " SALDFINDEB            =  0 ,"
          + " SALDFINCRED           =  0" ;

         //System.out.println(strConsultaSQL);

         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos/nincluirRegistro");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }

         //.............................................

     return intErro;

  } //Fim zerarTodosCamposDeValor
  
  //=================================================================
  public int zerarSomasSinteticas(Connection con)
  {
     int intErro = 0;
     //------------------------------
     UCalamGeral  calamgeral    = new UCalamGeral();
     UParamVar    paramvar      = new UParamVar();
     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     try 
     {
       ativarConexaoFirebird();
     }  
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     //--------------------------------------------------------
     strConsultaSQL = "UPDATE PLANODECONTAS SET "              
          + " SALDINICDEB           =  0 ,"
          + " SALDINICCRED          =  0 ,"
          + " MOVDEB                =  0 ,"
          + " MOVCRED               =  0 ,"
          + " SALDFINDEB            =  0 ,"
          + " SALDFINCRED           =  0  " 
          + " WHERE TIPODECONTA = 'R' OR TIPODECONTA = 'T' "
          + " OR    TIPODECONTA = 'r' OR TIPODECONTA = 't' " ;

         //System.out.println(strConsultaSQL);

         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos/nzerarSomasSinteticas");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }

         //.............................................

     return intErro;

  } //Fim zerarSomasSinteticas

  //====================== incluir uma Cobnta =======================
  public int incluirUmaConta(Connection con, 
      String strCODIGOREDUZIDO       ,  
      String strTIPODECONTA          ,
      String strCODIGODECLASSIFICACAO,
      String strNOMEDACONTA          ,
      String strSALDOINICIACAO       ,
      String strGRAU                 ,
      String strDATAINI              ,
      String strDATAFIN              ,
      String strSALDINICDEB          ,
      String strSALDINICCRED         ,
      String strMOVDEB               ,
      String strMOVCRED              ,
      String strSALDFINDEB           ,
      String strSALDFINCRED          )
  {
     int intErro = 0;
     int intI    = 0;
     //------------------------------
      String strCODIGOREDUZIDO_inc        = "";  
      String strTIPODECONTA_inc           = "";
      String strCODIGODECLASSIFICACAO_inc = "";
      String strNOMEDACONTA_inc           = "";
      String strSALDOINICIACAO_inc        = "";
      String strGRAU_inc                  = "";
      String strDATAINI_inc               = "";
      String strDATAFIN_inc               = "";
      String strSALDINICDEB_inc           = "";
      String strSALDINICCRED_inc          = "";
      String strMOVDEB_inc                = "";
      String strMOVCRED_inc               = "";
      String strSALDFINDEB_inc            = "";
      String strSALDFINCRED_inc           = "";

     //------------------------------
     UCalamGeral  calamgeral    = new UCalamGeral();
     UParamVar    paramvar      = new UParamVar();
     //UPlanoContas planodecontas = new UPlanoContas();
     //UHistoricos  historicos    = new UHistoricos();
     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     try 
     {
       ativarConexaoFirebird();
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
System.out.println("  >>>> Iniciando <<<<");

     strCODIGOREDUZIDO_inc = strCODIGOREDUZIDO.trim();
     if(strCODIGOREDUZIDO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strCODIGOREDUZIDO_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     //--------------------------------------------------------
     strTIPODECONTA_inc = strTIPODECONTA.trim(); 
     if(strTIPODECONTA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     //--------------------------------------------------------
     //System.out.print("A  ");
     strCODIGODECLASSIFICACAO_inc = strCODIGODECLASSIFICACAO.trim();
     if(strCODIGODECLASSIFICACAO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     //System.out.print("B  ");
     String strMascaraObtida = "";
     strMascaraObtida = paramvar.obterMascara(conn);
     intErro = paramvar.batimentoContraMascara(strCODIGODECLASSIFICACAO_inc, strMascaraObtida);
     if(intErro > 0)
     {
        return intErro; 
     } 

     intErro = verificarSeCodigoContabilExiste(conn, strCODIGODECLASSIFICACAO_inc); //, Integer.parseInt(strCODIGOREDUZIDO_inc.trim()));     
     if(intErro > 0)
     {
        //return intErro; 
     }
     else
     {
        //"228 O C�digo Cont�bil j� existe"
        return 228;
     }
     //System.out.print("C  ");
     //--------------------------------------------------------
     strNOMEDACONTA_inc = strNOMEDACONTA.trim();
     if(strNOMEDACONTA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     //--------------------------------------------------------
     strSALDOINICIACAO_inc = strSALDOINICIACAO.trim();
     if(strSALDOINICIACAO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDOINICIACAO_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDOINICIACAO_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDOINICIACAO_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strGRAU_inc = strGRAU.trim();
     if(strGRAU_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strGRAU_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     //----------------------------------------------------
     strDATAINI_inc = strDATAINI.trim();
     if(strDATAINI_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strDATAINI_inc = calamgeral.ajeitarData(strDATAINI_inc);
     intErro = calamgeral.conferirFormatoDeData(strDATAINI_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     // verificar se est� no periodo contabil
     //if(paramvar.bolVerificarSeDataEmPeriodo(conn, strDATAINI_inc) == false)
     //{
     //  //"331 A Data est� fora do per�odo cont�bil vigente"
     //  intErro = 331;
     //  return intErro;
     //}
     //----------------------------------------------------
     strDATAFIN_inc = strDATAFIN.trim();
     if(strDATAFIN_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strDATAFIN_inc = calamgeral.ajeitarData(strDATAFIN_inc);
     intErro = calamgeral.conferirFormatoDeData(strDATAFIN_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     // verificar se est� no periodo contabil

     //if(paramvar.bolVerificarSeDataEmPeriodo(conn, strDATAFIN_inc) == false)
     //{
     //  //"331 A Data est� fora do per�odo cont�bil vigente"
     //  intErro = 331;
     //  return intErro;
     //}
     //----------------------------------------------------
     strSALDINICDEB_inc   = strSALDINICDEB.trim();
     if(strSALDINICDEB_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDINICDEB_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDINICDEB_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDINICDEB_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strSALDINICCRED_inc = strSALDINICCRED.trim();
     if(strSALDINICCRED_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDINICCRED_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDINICCRED_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDINICCRED_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strMOVDEB_inc       = strMOVDEB.trim();
     if(strMOVDEB_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strMOVDEB_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strMOVDEB_inc);
     intErro = calamgeral.conferirValorMonetario(strMOVDEB_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strMOVCRED_inc      = strMOVCRED.trim();
     if(strMOVCRED_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strMOVCRED_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strMOVCRED_inc);
     intErro = calamgeral.conferirValorMonetario(strMOVCRED_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strSALDFINDEB_inc   = strSALDFINDEB.trim();
     if(strSALDFINDEB_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDFINDEB_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDFINDEB_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDFINDEB_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strSALDFINCRED_inc  = strSALDFINCRED.trim();
     if(strSALDFINCRED_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDFINCRED_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDFINCRED_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDFINCRED_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //+++++++++++++++++++++++++++++++++++++++++++++++++++++++



     //--------------------------------------------------------
     strConsultaSQL = "INSERT INTO PLANODECONTAS VALUES ("             
          + ""  + strCODIGOREDUZIDO_inc        + " ,"
          + "'" +  strTIPODECONTA_inc          + "',"
          + "'" + strCODIGODECLASSIFICACAO_inc + "',"
          + "'" + strNOMEDACONTA_inc           + "',"
          + ""  + strSALDOINICIACAO_inc        + ","
          + ""  + strGRAU_inc                  + ","
          + "'" + strDATAINI_inc               + "',"
          + "'" + strDATAFIN_inc               + "',"
          + ""  + strSALDINICDEB_inc           + ","
          + ""  + strSALDINICCRED_inc          + ","
          + ""  + strMOVDEB_inc                + ","
          + ""  + strMOVCRED_inc               + ","
          + ""  + strSALDFINDEB_inc            + ","
          + ""  + strSALDFINCRED_inc         //  + ", "
          //+ ""  + strCODIGOREDUZIDO_inc 
          + ")";

         //System.out.println(strConsultaSQL);

         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos/nincluirRegistro");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }
         //.............................................

     return intErro;
  } //Fim incluirUmaConta

  // ======================= excluirUmaConta =========================
  public int excluirUmaConta(Connection con, String strCodigoReduzido)  
  // public int excluirUmRegistroDaTabelaLancamentos(Connection con, String strClave)
   {
     int intErro = 0;
     strCodigoReduzido = strCodigoReduzido.trim();
     //...............................................
     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     try 
     {
       ativarConexaoFirebird();
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     UCalamGeral calamgeral = new UCalamGeral();
     // -------- verificar se strCodigoReduzido � um numero inteiro positivo
     intErro = calamgeral.conferirNumeroInteiro(strCodigoReduzido);
     if(intErro > 0)
     {
        return intErro;
     }
     // -------- verificar se este Codigo Reduzido existe
     int intCodigoReduzido = 0;
     intCodigoReduzido = Integer.parseInt(strCodigoReduzido);
//%%##
     intErro = verificarSeCodigoReduzidoExiste(conn, intCodigoReduzido);
     if(intErro > 0)
     {
        return intErro;
     }
     // -------- Verificar se tem subcontas ou se est� vinculado a algum lan�amento
     //UPlanoContas planodecontas = new UPlanoContas();
     ULancamentos lancamentos   = new ULancamentos();

     String strObterTipo = "";
     //int    intCodigoReduzido = 0;
     //intCodigoReduzido = Integer.parseInt(strCodigoReduzido);

     strObterTipo = obterTipoDaConta(conn, intCodigoReduzido);
     if(strObterTipo.trim().length() > 1) 
     {
       if(strObterTipo.trim().substring(0,1).equals("-"))
       {
         //JOptionPane.showMessageDialog(null,"Erro (1) na obten��o do Tipo da Conta ", "Aviso",JOptionPane.PLAIN_MESSAGE);
         //"225 Erro na obten��o do Tipo da Conta"
         intErro = 225;
         return intErro;
       }
     }
     int intTipoDeConta = 0; //1 = R; 2 = T; 3 = A
     if(strObterTipo.trim().equals("R") || strObterTipo.trim().equals("r"))
     {
       intTipoDeConta = 1;
     }
     else
     {
       if(strObterTipo.trim().equals("T") || strObterTipo.trim().equals("t"))
       {
         intTipoDeConta = 2;
       }
       else
       {
         if(strObterTipo.trim().equals("A") || strObterTipo.trim().equals("a"))
         {
           intTipoDeConta = 3;
         }
         else
         {
           //JOptionPane.showMessageDialog(null,"Erro (2) na obten��o do Tipo da Conta ", "Aviso",JOptionPane.PLAIN_MESSAGE);
           //"225 Erro na obten��o do Tipo da Conta"
           intErro = 225;
           return intErro;
         }
      }
   }
   String strCodClassif = "";
   strCodClassif = obterCodigoContabil(conn, intCodigoReduzido);
   
   switch(intTipoDeConta)
   {
      case 1: // R
      case 2: // T N�o pode ter subconta no plano de contas
        if(verSeTemContaFilho(conn, strCodClassif.trim()) == true)
        {  //Estudar se vai permitir alterar  <<*****
          //JOptionPane.showMessageDialog(PlanoDeContasGui.this,"A conta " + jtxfCodClassif.getText().trim() + " tem subcontas\ne assim n�o pode ser excluida");
          //"216 A Conta que se pretende excluir tem Conta subordinada"
          intErro = 216;
          return intErro;
        }
        break;
      case 3: // A N�o pode estar em nenhum lancamento na tabela lancamentos
        if(lancamentos.verificarSeTemLancamentoComDadaConta(conn,  strCodClassif.trim()) == true)
        {  //Estudar se vai permitir alterar  <<*****
          //JOptionPane.showMessageDialog(PlanoDeContasGui.this,"A conta " + jtxfCodClassif.getText().trim() + " consta em lancamentos\ne assim n�o pode ser excluida");
          //"226 A Conta Anal�tica que se pretende excluir � usada em Lan�amento e assim n�o pode ser excluida" 
          intErro = 226;
          return intErro;
        }
        break;
      default: // Erro
        //JOptionPane.showMessageDialog(null,"Erro (3) na verifica��o da existencia de\nsubcontas ou lan�amentos com a conta", "Aviso",JOptionPane.PLAIN_MESSAGE);
        //"227 Erro desconhecido {:-( na verifica��o da existencia de\nsubcontas ou lan�amentos com a conta"
        intErro = 227;
        return intErro;
    }

    //......... excluir o registro da conta .........................
     try
     {
       strConsultaSQL = "DELETE FROM PlanoDeContas  WHERE CODIGOREDUZIDO = " + strCodigoReduzido.trim();
       Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       int intUpdateCount = stm.executeUpdate(strConsultaSQL);

       System.out.println(" >>>>>>>>>>> Executou DELETE de um Registro FROM PlanoDeContas <<<<<<<<<<<");
       //.............................................
     }  //Fim Try
     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos -- excluirUmaConta");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

     return (intErro);


   } // Fim excluirUmaConta

   //================= VerificarConsistenciaPlanoContas ==============
   public String  verificarConsistenciaPlanoContas(Connection con)
   {
      FileOutputStream fout;
      int    intErro = 0;
      String strErro = "";
      conn = con;
      //---------------------- Abrir arquivo de saida ---------------------     
      try
      {
        fout = new FileOutputStream("Conferencia.txt");
      }
      catch(FileNotFoundException e)
      {
        //"429 Erro ao abrir o arquivo de erros Conferencia.txt"  
        intErro = 429 * -1;
        strErro = Integer.toString(intErro);
        return(strErro);
      }
      //---------------------- Acessando o Firebird -----------------------
      if(conn == null)
      try 
      {
        ativarConexaoFirebird();
      }  //Fim Try
      catch(Exception ex)  //SQLException ex) //
      {
        System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
        ex.printStackTrace();
        //--------------------------------------------------------
        try
        {
          fout.close();
        }
        catch(Exception ec)
        {
          System.out.println("erro ao fechar arquivo Conferencia.txt");
        }
        //------------------------------------------------------
      }
      //--------------------------------------------------------

      String strCodigoContabilPai = "";
      int    intIteracoes         = 0;
      int    intGrauCalculado     = 0;
      String strMensagemDeErro    = "";
      String vbCrLf               = "\n"; //#13+#10;
   
      String strVerificarConsistenciaPlanoContas = "";

      //DataModule1Basico.ClientDataSetPlanCont.Refresh;

      intErro = verSeTabelaPlanoContasVazio(conn);
      if(intErro > 0)
      {
         strErro = "206 A tabela PlanoDeContas est� vazia";
         //--------------------------------------------------------
         try
         {
           fout.close();
         }
         catch(Exception e)
         {
           System.out.println("erro ao fechar arquivo lancamentos.txt");
         }
         //------------------------------------------------------
         return strErro;
      }

   //------------------------ Verificar se existe conta pai -----------------
   //DataModule1Basico.ClientDataSetPlanCont.First;
   String strRichTextBox1 = "";
   strMensagemDeErro = "";
   intIteracoes      = 0;
   int intCaractereExportar = 0;

    try
    {
       UCalamGeral calamgeral = new UCalamGeral();
       strConsultaSQL = "select * from planodecontas order by codigodeclassificacao";

       Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL);

       strRichTextBox1 = ""; 

       //while DataModule1Basico.ClientDataSetPlanCont.Eof = false do
       while (rs.next())
       {
         strMensagemDeErro = "";

         //if(Trim(DataModule1Basico.ClientDataSetPlanCont.FieldByName('TipoDeConta').AsString) ) = 'R'  then
         if(rs.getString("TIPODECONTA").equals("R") == true)
         { 
         } 
         else
         { 
           //strCodigoContabilPai := DeterminarCodContabilPai(Trim(DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoDeClassificacao').AsString) );
           strCodigoContabilPai = determinarCodContabilPai(rs.getString("CODIGODECLASSIFICACAO")); //String strCodContabilFilho );
           //if DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Locate('CodigoDeClassificacao',strCodigoContabilPai,[loCaseInsensitive]) = true then
           if(verificarSeCodigoContabilExisteBoolean(conn, strCodigoContabilPai.trim()) == true)
           { 
           } 
           else
           { 
               strMensagemDeErro = strMensagemDeErro + "Erro na Conta de Codigo Reduzido "
               + rs.getString("CODIGOREDUZIDO")
               + " Codigo Contabil Pai n�o encontrado - conta orf� " + vbCrLf;
               //System.out.println("1. " + strMensagemDeErro);
               intErro = intErro + 1;
           } 
         } //end;
         intIteracoes = intIteracoes + 1;

         //......................................................
         if(strMensagemDeErro.length() > 1000 )
         { 
           strMensagemDeErro = strMensagemDeErro +  vbCrLf
             + " Primeira fase: Verificar se h� conta Pai" + vbCrLf
             + " H� mais erros - corrija estes primeiro, e depois reaplique o Teste" + vbCrLf;
             //System.out.println("*** " + strMensagemDeErro);
             intErro = intErro + 1;
           //----------- gravar os caracteres da linha  ---------------------------
           try
           {
             for(int intK = 0; intK < strMensagemDeErro.length(); intK++)
             {
               intCaractereExportar = strMensagemDeErro.charAt(intK); 
               fout.write(intCaractereExportar);
             }
           }         
           catch(IOException e)
           {
              System.out.println("Erro de Arquivo de Saida");
           }
           //--------------------------------------
         } 
         //------------------------------------------------

         //DataModule1Basico.ClientDataSetPlanCont.Next;
       } //Fim while

       //--------------------------- Verificar se grau est� correto ----------------
       //DeterminarOGrauDaConta  
       //DataModule1Basico.ClientDataSetPlanCont.First;
       intGrauCalculado = 0;
       intIteracoes = 0;

       //while DataModule1Basico.ClientDataSetPlanCont.Eof = false do
       while (rs.next())
       {
         strMensagemDeErro = "";
         intGrauCalculado = 0;
         intGrauCalculado = determinarOGrauDaConta(rs.getString("CODIGODECLASSIFICACAO").trim());//DeterminarOGrauDaConta(DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoDeClassificacao').AsString);

         if( intGrauCalculado == rs.getInt("GRAU")) //DataModule1Basico.ClientDataSetPlanCont.FieldByName('Grau').AsInteger ) 
         { 
         } 
         else
         { 
           //'204 C�digo Cont�bil N�O encontrado');
           strMensagemDeErro = strMensagemDeErro + "Erro na Conta de Codigo Reduzido "
               + rs.getString("CODIGOREDUZIDO")    //IntToStr(DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoReduzido').AsInteger)
               + " C�digo do Grau ERRADO "
               + " Grau registrado: " + rs.getString("Grau")
               + " Grau Calculado: "  + Integer.toString(intGrauCalculado) + vbCrLf;
               //System.out.println("2. " + strMensagemDeErro);
               intErro = intErro + 1;
         }
 
         //intIteracoes = intIteracoes + 1;

         //......................................................
         if(strMensagemDeErro.length() > 1000)
         { 
           strMensagemDeErro = strMensagemDeErro +  vbCrLf
             + " Segunda fase: Verificar recalculando o Grau da Conta" + vbCrLf
             + " H� mais erros - corrija estes primeiro, e depois reaplique o Teste" + vbCrLf;
         } 
         //------------------------------------------------

         //DataModule1Basico.ClientDataSetPlanCont.Next;
       } //end; //while

       //if( strMensagemDeErro.equals(""))
       //{ 
       //  strMensagemDeErro = "";
       //}
       //strVerificarConsistenciaPlanoContas = strMensagemDeErro;
       //---------------------------------------------------------------------------


    }

    catch(SQLException e)
    {
        System.out.println("SQL Exception... Erro dos Bravos em Lancamentos");
        e.printStackTrace();
         //--------------------------------------------------------
         try
         {
           fout.close();
         }
         catch(Exception ed)
         {
           System.out.println("erro ao fechar arquivo lancamentos.txt");
         }
         //------------------------------------------------------

    }

    if(intErro < 1)     //strMensagemDeErro.equals("") == true)
    {
       strErro = "";
    }
    else
    {         
       strErro = "Com Erro(s)";
    } 
    System.out.println("VerificarConsistenciaPlanoContas: " + strErro);

         //--------------------------------------------------------
         try
         {
           fout.close();
         }
         catch(Exception e)
         {
           System.out.println("erro ao fechar arquivo lancamentos.txt");
         }
         //------------------------------------------------------


      return strErro;

   } //Fim VerificarConsistenciaPlanoContas
  
   //=== 1 =============== apurarSaldoFinalTotalAnaliticas ===========
   public double  apurarSaldoFinalTotalContasAnaliticas(Connection con, String strCampoAserSomado)
   {
     double dblSoma = 0;
     //saldinicdeb, saldiniccred, movdeb, movcred, saldfindeb, saldfincred
     strCampoAserSomado = strCampoAserSomado.trim();

     if(strCampoAserSomado.equals("saldinicdeb") ||
        strCampoAserSomado.equals("saldiniccred") ||
        strCampoAserSomado.equals("movdeb") ||
        strCampoAserSomado.equals("movcred") ||
        strCampoAserSomado.equals("saldfindeb") ||
        strCampoAserSomado.equals("saldfincred") )
     {
     }
     else
     {
       //"230 Apenas os campos saldinicdeb, saldiniccred, movdeb, movcred, saldfindeb e saldfincred\ndo Plano de Contas podem ser somados"  
       dblSoma = -230; 
       return dblSoma;
     }
     //---------------------- Acessando o Firebird -----------------------
     conn = con;
     if(conn == null)
     try 
     {
       ativarConexaoFirebird();
     }  
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------



     //select sum(saldfindeb) as soma from planodecontas where tipodeconta = 'A'
     try
     {
      //-----------------------------

      Statement stm = conn.createStatement();
      strConsultaSQL = "select sum(" + strCampoAserSomado + ") as soma from planodecontas where tipodeconta = 'A'";  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       dblSoma = rs.getDouble("soma");

    }
    catch(SQLException e) //fim (1)
    {
        System.out.println("(3) SQL Exception... UPlanoContas obterTipoDeConta ... Erro dos Bravos");
        e.printStackTrace();
    }

      //----------------------------------------------------
      return dblSoma;
   } //Fim apurarSaldoFinalTotalAnaliticas

   //===== 2 ==incluindo Grupos de Contas = apurarSaldoFinalTotalContasAnaliticas ======
   public double  apurarSaldoFinalTotalContasAnaliticas(Connection con, String strCampoAserSomado, String strGruposDeContas)
   {
     double dblSoma = 0;
     //saldinicdeb, saldiniccred, movdeb, movcred, saldfindeb, saldfincred
     strCampoAserSomado = strCampoAserSomado.trim();

     if(strCampoAserSomado.equals("saldinicdeb") ||
        strCampoAserSomado.equals("saldiniccred") ||
        strCampoAserSomado.equals("movdeb") ||
        strCampoAserSomado.equals("movcred") ||
        strCampoAserSomado.equals("saldfindeb") ||
        strCampoAserSomado.equals("saldfincred") )
     {
     }
     else
     {
       //"230 Apenas os campos saldinicdeb, saldiniccred, movdeb, movcred, saldfindeb e saldfincred\ndo Plano de Contas podem ser somados"  
       dblSoma = -230; 
       return dblSoma;
     }
     // ----- Veriicar se strGrupoDeContas s� contem 0 a 9  "0123456789"
     strConsultaSQL = "select sum(" + strCampoAserSomado + ") as soma from planodecontas where tipodeconta = 'A'";  

     int    intContaOcorrencias   = 0;
     String strGruposSelecionados = "";

     strGruposDeContas = strGruposDeContas.trim();
     if( strGruposDeContas.indexOf('0') >= 0)
     {
        //intContaOcorrencias = intContaOcorrencias + 1;
     }
     else
     {
        if( strGruposDeContas.indexOf('1') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('1%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('1%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
        if( strGruposDeContas.indexOf('2') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('2%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('2%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
        if( strGruposDeContas.indexOf('3') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('3%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('3%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
        if( strGruposDeContas.indexOf('4') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('4%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('4%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
        if( strGruposDeContas.indexOf('5') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('5%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('5%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
        if( strGruposDeContas.indexOf('6') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('6%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('6%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
        if( strGruposDeContas.indexOf('7') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('7%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('7%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
        if( strGruposDeContas.indexOf('8') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('8%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('8%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
        if( strGruposDeContas.indexOf('9') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('9%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('9%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
     }
     if(intContaOcorrencias > 0)
     {
        strGruposSelecionados = strGruposSelecionados + ")";
     }

     strConsultaSQL = strConsultaSQL + strGruposSelecionados; 
     //System.out.println(strConsultaSQL); 
     // "select sum(" + strCampoAserSomado + ") as soma from planodecontas 
     //  where tipodeconta = 'A' and";  

     // select sum(saldfindeb) as soma from planodecontas
     // where tipodeconta = 'A' and codigodeclassificacao like('1%') 

     // select sum(saldfindeb) as soma from planodecontas
     // where tipodeconta = 'A' and (codigodeclassificacao like('1%') or codigodeclassificacao like('2%'))

     //---------------------- Acessando o Firebird -----------------------
     conn = con;
     if(conn == null)
     try 
     {
       ativarConexaoFirebird();
     }  
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     try
     {
       Statement stm = conn.createStatement();
       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       dblSoma = rs.getDouble("soma");

    }
    catch(SQLException e) //fim (1)
    {
        System.out.println("(3) SQL Exception... UPlanoContas obterTipoDeConta ... Erro dos Bravos");
        e.printStackTrace();
    }

      //----------------------------------------------------
      return dblSoma;
   } //Fim incluindo Grupos de Contas / apurarSaldoFinalTotalContasAnaliticas

  //===================================================================================

  public int gerarCorpoDoRelatorio(
     Connection con,
     String strLinhasSQL ,
     String strLinhas,
     int intTipoImpressao) // 1 - colocar na tela/arquivo; 2 - matricial; 3 - grafica)
  {
    String strFileName       = "";
    String ansArquivExport   = "";
    int    intI              = 0;
    String strCarac          = "";
    String strToken          = "";
    String strCabecalho      = "";

    int    intMaxLinhas      = 0;
    int    intLinhaAtual     = 0;
    int    intPaginaAtual    = 1;

    int intErro              = 0;
    UCalamGeral calamgeral = new UCalamGeral();

    if(calamgeral.verSeStringSoTemNumeros(strLinhas.trim()) == true)
    {
      intMaxLinhas = Integer.parseInt(strLinhas.trim());
    }
    else
    {
       //"32. Apenas numeros de 0 a 9 s�o permitidos"
       intErro = 32;
       //JOptionPane.showMessageDialog(RelatorioPlanoDeContasGui.this, "Selecione a quantidade de Linhas por P�gina;\nSe digitar valor diferente de 60 ou 96\naperte Enter" , "Error", JOptionPane.ERROR_MESSAGE);
       return intErro;
    }
    //...................................................

    if( intMaxLinhas < 1 )
    {
      //'23. MaxLinhas � menor do que 1;
      intErro = 23;
      return intErro;
    }

    //--------------------------------------------------------
    conn = con;
    if(conn == null)
    try 
    {
      ativarConexaoFirebird();
    }  //Fim Try
    catch(Exception ex) 
    {
      ex.printStackTrace();
    }
    //--------------------------------------------------------

    //--------------------------------------------------------
    ////memPlanoContas.Font.Name := 'Courier New';
    ////memPlanoContas.Font.Size := 7;
    ////memPlanoContas.Text      := '';

    if(verSeTabelaPlanoContasVazio(conn) > 0)
    {
       //"206 A tabela PlanoDeContas est� vazia"
       intErro = 206;
       return intErro; 
    }   

     int    intContagemDeCampos = 0; 
     String strLinhaExportar    = "";
     int intCaractereExportar   = 0;
     FileOutputStream fout;

     int intExportarHistoricos = 0;
     ansArquivExport = "";

     strConsultaSQL = strLinhasSQL.trim();
     //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
    
     //if(intTipoImpressao == 1)
     //{
       //---------------------- Abrir arquivo de saida ---------------------     
       try
       {
         fout = new FileOutputStream("RelPCont.txt");
       }
       catch(FileNotFoundException e)
       {
        //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
         intErro = 221;
         return(intErro);
       }
     //}
     //......................................................
     String strCodigoReduzido = "";
     String strGrau           = "";
     
     try
     {
       Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL);
       while (rs.next())
       {
          //lngCodigoReduzido         = rs.getLong("CODIGOREDUZIDO");          // 1);
          strCodigoReduzido         = rs.getString("CODIGOREDUZIDO");          // 1);

          strTipoDeConta            = rs.getString("TIPODECONTA");           // 2);
          strCodigoDeClassificacao  = rs.getString("CODIGODECLASSIFICACAO"); // 3);
          strNomeDaConta            = rs.getString("NOMEDACONTA");           // 4);
          dblSaldoIniciacao         = rs.getDouble("SALDOINICIACAO");        // 5);

          //lngGrau                   = rs.getLong("GRAU");                    // 6);
          strGrau                   = rs.getString("GRAU");                    // 6);

          strDataInic               = rs.getString("DATAINIC");              // 7);
          strDataFin                = rs.getString("DATAFIN");               // 8);
          dblSaldInicDeb            = rs.getDouble("SALDINICDEB");           // 9);
          dblSaldInicCred           = rs.getDouble("SALDINICCRED");          //10);
          dblMovDeb                 = rs.getDouble("MOVDEB");                //11);
          dblMovCred                = rs.getDouble("MOVCRED");               //12);
          dblSaldFinDeb             = rs.getDouble("SALDFINDEB");            //13);
          dblSaldFinCred            = rs.getDouble("SALDFINCRED");           //14);

          //-------------- gravar cabecalho --------------------------------------
          intLinhaAtual += 1;
          if(intLinhaAtual > Integer.parseInt(strLinhas) || intPaginaAtual == 1)
          {
            strCabecalho    = cabecalho(conn, intPaginaAtual);
            //System.out.println(strCabecalho);

            intLinhaAtual   = 6; //4;
            intPaginaAtual += 1;
            switch(intTipoImpressao)
            {
              case 1:
                try
                {
                  for(int intK = 0; intK < strCabecalho.length(); intK++)
                  {
                    intCaractereExportar = strCabecalho.charAt(intK); //, intK+1) ;
                    fout.write(intCaractereExportar);
                  }
                }
                catch(IOException e)
                {
                  System.out.println("Erro de Arquivo de Saida");
                }
                break;
              case 2:

                break;
              case 3:

                break;
            } //Fim switch
          } // Fim if
          //----------- gravar os caracteres da linha  ---------------------------
          strLinhaExportar = 
              strCodigoReduzido     +  "\t"
              + strTipoDeConta +  " "
              + strCodigoDeClassificacao +  " "
              + strNomeDaConta +  " "
              + strGrau +  "\r\n";
 
          //=============================================
          switch(intTipoImpressao)
          {
            case 1: 
              try
              {
                for(int intK = 0; intK < strLinhaExportar.length(); intK++)
                {
                  //intCaractereExportar = Integer.parseInt(strLinhaExportar.substring(intK, intK+1) );
                  intCaractereExportar = strLinhaExportar.charAt(intK); //, intK+1) ;
                  fout.write(intCaractereExportar);
                }
              }         
              catch(IOException e)
              {
                 System.out.println("Erro de Arquivo de Saida");
              }
              //--------------------------------------
              break;
            case 2:
     
              break;
            case 3:

              break;

          } //Fim switch
          //==========================================================

        } //Fim while


      }  //Fim Try?
      catch(SQLException e)
      {
        System.out.println("(2) SQL Exception... Erro dos Bravos");
        e.printStackTrace();
      }
      //---------------------------------------------------------------
      //if(intTipoImpressao == 1)
      //{
        try
        {
          fout.close();
        }
        catch(Exception e)
        {
          System.out.println("erro ao fechar arquivo PlanCont.txt");
        }
      //}
      return intErro;
   } //Fim gerarCorpoDoRelatorio


   //============================ Cabecalho ================================
   public String cabecalho(Connection con, int intNumPag)
   {
     UCalamGeral calamgeral = new UCalamGeral();
     UParamFix   paramfix   = new UParamFix();

     String strImprimePlanCont = "";
     String strCabecalho       = "";

     //strCabecalho       = "";
     //strImprimePlanCont = "";

     //--------------------------------------------------------
     conn = con;
     if(conn == null)
     try 
     {
       ativarConexaoFirebird();
     }  //Fim Try
     catch(Exception ex) 
     {
       ex.printStackTrace();
     }
     //--------------------------------------------------------


     strImprimePlanCont =
        "\r\n" //#13 + #10
      + paramfix.obterNomeDaEmpresa(conn)         
      + calamgeral.stringDeCaracteres(" ", 30) //StringOfChar(' ', 30) //String(30, ' ')
      + "PLANO DE CONTAS" + calamgeral.stringDeCaracteres(" ", 20)     //StringOfChar(' ', 20)
      + calamgeral.stringDeCaracteres(" ", 7) + "PAG. "
      + Integer.toString(intNumPag) + "\r\n\r\n"                       //#13 + #10 + #13 + #10
      + "REDUZ TIPO         CLASSIF  NOME  E GRAU"
      + "\r\n\r\n" ; //#13 + #10 + #13 + #10;

      strCabecalho = strImprimePlanCont;
      //'220 Erro ao Geral Cabe�alho'
      return strCabecalho;

   }

   //======================================================================


  public int processarImpressaoBalancete(
     Connection con,
     int intImprimirNulos,
     int intImprimirDataHoje, 
     int intMaxLinhas,
     int intFolhaInicial,
     int intTipoImpressora,
     String strLinhaDeFiltragem)   
  { 
    int intErro = 0;    

    int    intPaginaCorrente = 0 ;
    String strPaginaCorrente = "";
    int intLinhaInicial      = 0 ;
    String strMaxLinhas      = "";
    String  strDataInicial   = "";
    String  strDataFinal     = "";



    UParamFix paramfix     = new UParamFix();
    UCalamGeral calamgeral = new UCalamGeral();

    intPaginaCorrente = intFolhaInicial;
    String strLinhaDeFiltragemSQL = "";

    strDataInicial = obterDataInicial(conn, "/");
    strDataFinal   = obterDataFinal(conn, "/");

    //----------------------- Filtrar Tabela --------------
    strLinhaDeFiltragemSQL = strLinhaDeFiltragem.trim(); 
    intErro = processarLinha(
                                conn,
                                intImprimirNulos ,
                                intTipoImpressora, // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
                                intMaxLinhas,
                                intFolhaInicial, 
                                intImprimirDataHoje,
                                intLinhaInicial, 
                                strDataInicial ,
                                strDataFinal   , 
                                strLinhaDeFiltragemSQL);
    if (intErro > 0)
    {
      //ShowMessage(CalamGeral.TextoDeErro(intErro));

      return intErro;
    }

    return intErro;
  } //Fim processarImpressao

   //===================================================================================

   public int processarLinha(
                             Connection con        ,
                             int intValoresNules   ,
                             int intTipoImpressora , // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
                             int intMaxLinhas      ,
                             int intPaginaInicial  ,
                             int intImprimeDataHoje,
                             int intLinhaInicial   ,
                             String strDataInicial ,
                             String strDataFinal   , 
                             String strLinhaDeFiltragemSQL)
   {
      UPlanoContas planodecontas = new UPlanoContas();
      UCalamGeral  calamgeral    = new UCalamGeral();

      int    intGrauMaximo          = 0 ;
      int    intGrauAtual           = 0 ;
      int    intGrauSeginte         = 0 ;
      int    intGrauAnterior        = 0 ;
      int    intI                   = 0 ;
      int    intContagemDeLinhas    = 0 ;
      int    intContagemDeRegistros = 0 ;
      int    intErro                = 0 ;
      String ansLinha               = "";

      double curSaldoAnterior   = 0;
      double curSaldoAtual      = 0;

      String ansBarraVertical   = ""; //1
      String ansCodRed          = ""; //4      Format('%4u', [4444])
      String ansCodContabil     = ""; //20     Format('%-20s', ['abcde'])
      String ansNomeConta       = ""; //40     Format('%-40s', ['abcde'])
      String ansSaldoAnterior   = ""; //12/16  Format('%16.2n', [-8976517123.45])
      String ansDebito          = "";
      String ansCredito         = "";
      String ansSaldoAtual      = "";
      String ansFimDeLinha      = "";
      String ansUmEspaco        = "";

      int    intLenAnsLinha     = 0 ;
      String strEnchimento      = "";

      boolean bolPrimeiraPagina = true;
      int     intPaginaCorrente = 0 ;
      int     intLinhaAtual     = 0 ;

      FileOutputStream fout;
      int    intCaractereExportar = 0;
      int    intStatusLinha       = 0;
      String strMontarCabecalho   = "";

      intPaginaCorrente = intPaginaInicial;
 
      intLinhaAtual  = intLinhaInicial ;
                       

      //------------------------------------------------------------------
      conn = con;
      if(conn == null)
      try 
      {
        ativarConexaoFirebird();
      } 
      catch(Exception ex) 
      {
        ex.printStackTrace();
      }
      //--------------------------------------------------------
      intGrauMaximo = apurarGrauMaximoDaTabela(conn); 

      //-------------------Criar arquivo texto vazio ---------------------
      if(intTipoImpressora == 1)
      {
        try
        {
          fout = new FileOutputStream("Balncete.txt", false);
        }
        catch(FileNotFoundException e)
        {
          //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
          intErro = 221;
          return(intErro);
        }
        try
        {
          fout.close();
        }
        catch(Exception e)
        {
          System.out.println("erro ao fechar arquivo PlanCont.txt");
        }
      }
      //---------------------- Abrir arquivo de saida ---------------------     
      try
      {
        fout = new FileOutputStream("Balncete.txt", true);
      }
      catch(FileNotFoundException e)
      {
        //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
        intErro = 221;
        return(intErro);
      }
      //--------------------------------------------------------------------

      String strCabecalho = "";
     
      NumberFormat nf    = NumberFormat.getInstance();

      NumberFormat nfCur = NumberFormat.getInstance();
      nfCur.setMinimumFractionDigits(2);

      Stack stack = new Stack();  
      int intGrau  = 0;
      intGrauAtual = 0;
      int intCodigoReduzido = 0;

      int    intCodRedPop       = 0;
      String strNomeDaContaPop  = "";
      String strCodContabilPoP  = "";
      int    intGrauPop         = 0;
      double dblSaldInicDebPop  = 0;
      double dblSaldInicCredPop = 0;
      double dblMovDebPop       = 0;
      double dblMovCredPop      = 0;
      double dblSaldFinDebPop   = 0;
      double dblSaldFinCredPop  = 0;

      String ansCodRedPop        =  "";
      String ansSaldoAnteriorPop =  "";
      String ansDebitoPop        =  "";
      String ansCreditoPop       =  "";
      String ansSaldoAtualPop    =  "";

      double curSaldoAnteriorPop = 0;
      double curSaldoAtualPop    = 0;

      int    intGrausAPopar     = 0; 
      int    intRestaPopar      = 0;

      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strLinhaDeFiltragemSQL);
        while (rs.next())
        {
          lngCodigoReduzido        = rs.getLong("CODIGOREDUZIDO");
          intCodigoReduzido        = rs.getInt("CODIGOREDUZIDO");
          strTipoDeConta           = rs.getString("TIPODECONTA");
          strCodigoDeClassificacao = rs.getString("CODIGODECLASSIFICACAO");
          strNomeDaConta           = rs.getString("NOMEDACONTA");
          dblSaldoIniciacao        = rs.getDouble("SALDOINICIACAO");
          //lngGrau                  = rs.getLong("GRAU");
          intGrau                  = rs.getInt("GRAU");
          strDataInic              = rs.getString("DATAINIC");
          strDataFin               = rs.getString("DATAFIN");
          dblSaldInicDeb           = rs.getDouble("SALDINICDEB");
          dblSaldInicCred          = rs.getDouble("SALDINICCRED");
          dblMovDeb                = rs.getDouble("MOVDEB");
          dblMovCred               = rs.getDouble("MOVCRED");
          dblSaldFinDeb            = rs.getDouble("SALDFINDEB");
          dblSaldFinCred           = rs.getDouble("SALDFINCRED");

          //-------------- gravar cabecalho --------------------------------------
          intLinhaAtual += 1;
          if(intLinhaAtual > intMaxLinhas || /*intPaginaCorrente == 1 ||*/  bolPrimeiraPagina == true)
          {
             strCabecalho = montarCabecalhoBalancete(
                            conn, 
                            intPaginaCorrente,
                            strDataInic,
                            strDataFin,
                            intImprimeDataHoje, 
                            intTipoImpressora);

            intLinhaAtual   = 6; //4;
            intPaginaCorrente += 1;
            bolPrimeiraPagina = false;
//utttu
//===============================================================================
            switch(intTipoImpressora) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
            {
              case 1: //1 - gera arquivo .txt

              try
              {
                for(int intK = 0; intK < strCabecalho.length(); intK++)
                {
                  intCaractereExportar = strCabecalho.charAt(intK); //, intK+1) ;
                  fout.write(intCaractereExportar);
                }
              }
              catch(IOException e)
              {
                 System.out.println("Erro de Arquivo de Saida");
              }
              break;
              //--------------------------------------
               
              case 2: // 2 - impressora matricial
                //--------------------------------------  
                System.out.println("Impressora Matricial - nao implementado");
                //"33. Ainda nao implementado"
                intErro = 33;
                return intErro;
                //break;
                //-------------------------------------- 

              case 3: // 3 - impressora grafica
                //--------------------------------------
                System.out.println("Impressora Grafica - nao implementado");  
                //"33. Ainda nao implementado"
                intErro = 33;
                return intErro;
                //break;
                //--------------------------------------
          } // fim switch // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica

//===========================================================================


          }
          //--------------------------------------------------------

        
          //------------------------------------------------------
          // Inverter sinal das contas de saldo credor
          curSaldoAnterior = dblSaldInicDeb - dblSaldInicCred; //PlanoContas.curSaldInicDeb - PlanoContas.curSaldInicCred;
          curSaldoAtual    = dblSaldFinDeb  - dblSaldFinCred;  //PlanoContas.curSaldFinDeb  - PlanoContas.curSaldFinCred;

          curSaldoAnterior = inverterSinalDeContasPares(strCodigoDeClassificacao.trim(), curSaldoAnterior);
          curSaldoAtual    = inverterSinalDeContasPares(strCodigoDeClassificacao.trim(), curSaldoAtual);
          //-------------------------------------------------------

          ansLinha = "";
          ansBarraVertical = "|";      //1
          ansCodRed        =  nf.format(lngCodigoReduzido); //Format('%4u',    [PlanoContas.intCodigoReduzido]);          //4      Format('%4u', [4444])
          ansCodContabil   =  strCodigoDeClassificacao;//Format('%-20s',  [PlanoContas.ansCodigoDeClassificacao]); //20     Format('%-20s', ['abcde'])
          ansNomeConta     =  strNomeDaConta; //Format('%-40s',  [PlanoContas.ansNomeDaConta]);           //40     Format('%-40s', ['abcde'])
          ansSaldoAnterior =  nfCur.format(curSaldoAnterior); //Format('%16.2n', [curSaldoAnterior]);   //PlanoContas.curSaldInicDeb - PlanoContas.curSaldInicCred ]);   //12/16  Format('%16.2n', [-8976517123.45])
          ansDebito        =  nfCur.format(dblMovDeb); //Format('%16.2n', [PlanoContas.curMovDeb ]);              //12/16  Format('%16.2n', [-8976517123.45])
          ansCredito       =  nfCur.format(dblMovCred);  //Format('%16.2n', [PlanoContas.curMovCred ]);
          ansSaldoAtual    =  nfCur.format(curSaldoAtual); //Format('%16.2n', [curSaldoAtual]);      //PlanoContas.curSaldFinDeb - PlanoContas.curSaldFinCred ]);
          ansFimDeLinha    =  "\r\n"; //#13#10';
          ansUmEspaco      = " ";

          if(ansSaldoAnterior.trim().equals("-0,00")) {ansSaldoAnterior = "0,00";}
          if(ansSaldoAtual.trim().equals("-0,00"))    {ansSaldoAtual    = "0,00";}

          //...........................................................
          //variavel, estofo, tamanho, A ou D
          ansCodRed        = calamgeral.estofarTexto(ansCodRed,"0",4,"A" );
          ansSaldoAnterior = calamgeral.estofarTexto(ansSaldoAnterior,"*",18, "A");
          ansDebito        = calamgeral.estofarTexto(ansDebito,"*",18, "A");
          ansCredito       = calamgeral.estofarTexto(ansCredito,"*",18, "A");
          ansSaldoAtual    = calamgeral.estofarTexto(ansSaldoAtual,"*",18, "A");
          //...........................................................
          intGrauAnterior  = intGrauAtual;
          intGrauAtual     = rs.getInt("GRAU"); //PlanoContas.intGrau;

          //---------------------- Montar Linha a Imprimir --------------------------- 
          if(intGrauAtual < intGrauMaximo)
          {
            if(intGrauAtual > intGrauAnterior) // push e imprimir
            {
               stack.push(new Acumulado(
                 intCodigoReduzido,
                 ansNomeConta     ,                 
                 ansCodContabil   ,
                 intGrau          ,
                 dblSaldInicDeb   ,
                 dblSaldInicCred  ,
                 dblMovDeb        ,
                 dblMovCred       ,
                 dblSaldFinDeb    , 
                 dblSaldFinCred )  
                 );
               //................................................
               ansLinha = ansCodRed + ansBarraVertical + ansCodContabil + ansUmEspaco + 
                  ansNomeConta; // + ansSaldoAnterior + ansUmEspaco + ansDebito + ansUmEspaco + 
                  //ansCredito + ansUmEspaco + ansSaldoAtual;

            }
            else  // pop n graus e imprimir; push novo valor e imprimir
            { 
               //0003|        ** TOTAL DE  CAIXA...................................      277.402,09    1.644.119,93    1.797.014,05      124.507,97 
               //........................................................

               intGrausAPopar = intGrauMaximo - intGrauAtual;

               while(stack.empty() == false && intGrausAPopar > 0)
               {
                  Acumulado output = (Acumulado)stack.pop();

                  intCodRedPop       = output.m_intCodRed      ;
                  strNomeDaContaPop  = output.m_strNomeDaConta ;
                  strCodContabilPoP  = output.m_strCodClassific;
                  intGrauPop         = output.m_intGrau        ;
                  dblSaldInicDebPop  = output.m_dblSaldInicDeb ;
                  dblSaldInicCredPop = output.m_dblSaldInicCred;
                  dblMovDebPop       = output.m_dblMovDeb      ;
                  dblMovCredPop      = output.m_dblMovCred     ;
                  dblSaldFinDebPop   = output.m_dblSaldFinDeb  ;
                  dblSaldFinCredPop  = output.m_dblSaldFinCred ;

                  //------------------------------------------------------
                  // Inverter sinal das contas de saldo credor
                  curSaldoAnteriorPop = dblSaldInicDebPop - dblSaldInicCredPop; 
                  curSaldoAtualPop    = dblSaldFinDebPop  - dblSaldFinCredPop; 

                  curSaldoAnteriorPop = inverterSinalDeContasPares(strCodContabilPoP.trim(), curSaldoAnteriorPop);
                  curSaldoAtualPop    = inverterSinalDeContasPares(strCodContabilPoP.trim(), curSaldoAtualPop);

//System.out.println(strCodContabilPoP + " Ant " + curSaldoAnteriorPop + " Depois " + curSaldoAnteriorPop);
//ottto
                  //-------------------------------------------------------
                  //===========================================================================
                  ansLinha = "";
                  ansCodRedPop        =  nf.format(intCodRedPop);
                  ansSaldoAnteriorPop =  nfCur.format(curSaldoAnteriorPop); //dblSaldInicDebPop - dblSaldInicCredPop);
                  ansDebitoPop        =  nfCur.format(dblMovDebPop); 
                  ansCreditoPop       =  nfCur.format(dblMovCredPop);
                  ansSaldoAtualPop    =  nfCur.format(curSaldoAtualPop); //dblSaldFinDebPop - dblSaldFinCredPop); 

                  if(ansSaldoAnteriorPop.trim().equals("-0,00")) {ansSaldoAnteriorPop = "0,00";}
                  if(ansSaldoAtualPop.trim().equals("-0,00"))    {ansSaldoAtualPop    = "0,00";}

                  //...........................................................
                  //variavel, estofo, tamanho, A ou D
                  ansCodRedPop        = calamgeral.estofarTexto(ansCodRedPop,"0",4,"A" );
                  ansSaldoAnteriorPop = calamgeral.estofarTexto(ansSaldoAnteriorPop,"*",18, "A");
                  ansDebitoPop        = calamgeral.estofarTexto(ansDebitoPop,"*",18, "A");
                  ansCreditoPop       = calamgeral.estofarTexto(ansCreditoPop,"*",18, "A");
                  ansSaldoAtualPop    = calamgeral.estofarTexto(ansSaldoAtualPop,"*",18, "A");
                  //=============================================================================

                  ansLinha = ansCodRedPop + ansBarraVertical + "        ** TOTAL DE  "  + 
                    strNomeDaContaPop +
                    ansSaldoAnteriorPop + ansUmEspaco + ansDebitoPop + ansUmEspaco + 
                    ansCreditoPop + ansUmEspaco + ansSaldoAtualPop;

//===============================================================================
                   switch(intTipoImpressora) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
                   {
                     case 1: //1 - gera arquivo .txt
                       //-------------- gravar linha --------------------------------------
                       try
                       {
                         for(int intK = 0; intK < ansLinha.length(); intK++)
                         {
                           intCaractereExportar = ansLinha.charAt(intK); //, intK+1) ;
                           fout.write(intCaractereExportar);
                         }
                         fout.write('\r'); //0x0D);
                         fout.write('\n'); //0x0A);
                       }
                       catch(IOException e)
                       {
                         System.out.println("Erro de Arquivo de Saida");
                       }
                       break;
                      //--------------------------------------
                    case 2: // 2 - impressora matricial
                      //--------------------------------------  
                      System.out.println("Impressora Matricial - nao implementado");
                      break;
                      //-------------------------------------- 
                    case 3: // 3 - impressora grafica
                      //--------------------------------------
                      System.out.println("Impressora Grafica - nao implementado");  
                      break;
                      //--------------------------------------
                  } // fim switch // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
 
//===========================================================================

                  intGrausAPopar = intGrausAPopar - 1; 
               }

               //........................................................
               stack.push(new Acumulado(
                 intCodigoReduzido,
                 ansNomeConta     ,
                 ansCodContabil   , 
                 intGrau          ,
                 dblSaldInicDeb   ,
                 dblSaldInicCred  ,
                 dblMovDeb        ,
                 dblMovCred       ,
                 dblSaldFinDeb    , 
                 dblSaldFinCred )  
                 );
               //........................................................
               ansLinha = ansCodRed + ansBarraVertical + ansCodContabil + ansUmEspaco + 
                  ansNomeConta; // + ansSaldoAnterior + ansUmEspaco + ansDebito + ansUmEspaco + 
                  //ansCredito + ansUmEspaco + ansSaldoAtual;
            }
          }
          else //imprimir
          {
            ansLinha = ansCodRed + ansBarraVertical + ansCodContabil + ansUmEspaco + ansNomeConta +
                  ansSaldoAnterior + ansUmEspaco + ansDebito + ansUmEspaco + ansCredito + ansUmEspaco + ansSaldoAtual; // +  #13#10; //ansFimDeLinha;

          }
          //-------------------------------------------------------------------------

//          System.out.println(ansLinha);

//================================================================================
          //-------------------------- Gravar ou Imprimir -----------------------------
          switch(intTipoImpressora) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
          {
            case 1: //1 - gera arquivo .txt
              //-------------- gravar linha --------------------------------------
              try
              {
                 for(int intK = 0; intK < ansLinha.length(); intK++)
                 {
                   intCaractereExportar = ansLinha.charAt(intK); //, intK+1) ;
                   fout.write(intCaractereExportar);
                 }
                 fout.write('\r'); //0x0D);
                 fout.write('\n'); //0x0A);
              }
              catch(IOException e)
              {
                 System.out.println("Erro de Arquivo de Saida");
              }
              break;
              //--------------------------------------

            case 2: // 2 - impressora matricial
              //--------------------------------------  
              System.out.println("Impressora Matricial - nao implementado"); 
              break;
              //-------------------------------------- 

            case 3: // 3 - impressora grafica
              //--------------------------------------
              System.out.println("Impressora Grafica - nao implementado");
              break;
              //--------------------------------------
          } // fim switch // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica

//================================================================================

        } //Fim while
       //............. ultima rodada - ajustar ao case.......................

               intGrausAPopar = intGrauMaximo - intGrauAtual;

               while(stack.empty() == false) // && intGrausAPopar > 0)
               {
                  Acumulado output = (Acumulado)stack.pop();

                  intCodRedPop       = output.m_intCodRed      ;
                  strNomeDaContaPop  = output.m_strNomeDaConta ;
                  strCodContabilPoP  = output.m_strCodClassific;
                  intGrauPop         = output.m_intGrau        ;
                  dblSaldInicDebPop  = output.m_dblSaldInicDeb ;
                  dblSaldInicCredPop = output.m_dblSaldInicCred;
                  dblMovDebPop       = output.m_dblMovDeb      ;
                  dblMovCredPop      = output.m_dblMovCred     ;
                  dblSaldFinDebPop   = output.m_dblSaldFinDeb  ;
                  dblSaldFinCredPop  = output.m_dblSaldFinCred ;

          //------------------------------------------------------
          // Inverter sinal das contas de saldo credor
          curSaldoAnteriorPop = dblSaldInicDebPop - dblSaldInicCredPop; 
          curSaldoAtualPop    = dblSaldFinDebPop  - dblSaldFinCredPop; 

          curSaldoAnteriorPop = inverterSinalDeContasPares(strCodContabilPoP.trim(), curSaldoAnteriorPop);
          curSaldoAtualPop    = inverterSinalDeContasPares(strCodContabilPoP.trim(), curSaldoAtualPop);
          //-------------------------------------------------------

          //===========================================================================
          ansLinha = "";
          ansCodRedPop        =  nf.format(intCodRedPop);
          ansSaldoAnteriorPop =  nfCur.format(curSaldoAnteriorPop); //dblSaldInicDebPop - dblSaldInicCredPop);
          ansDebitoPop        =  nfCur.format(dblMovDebPop); 
          ansCreditoPop       =  nfCur.format(dblMovCredPop);
          ansSaldoAtualPop    =  nfCur.format(curSaldoAtualPop); //dblSaldFinDebPop - dblSaldFinCredPop); 

          if(ansSaldoAnteriorPop.trim().equals("-0,00")) {ansSaldoAnteriorPop = "0,00";}
          if(ansSaldoAtualPop.trim().equals("-0,00"))    {ansSaldoAtualPop    = "0,00";}

          //...........................................................
          //variavel, estofo, tamanho, A ou D
          ansCodRedPop        = calamgeral.estofarTexto(ansCodRedPop,"0",4,"A" );
          ansSaldoAnteriorPop = calamgeral.estofarTexto(ansSaldoAnteriorPop,"*",18, "A");
          ansDebitoPop        = calamgeral.estofarTexto(ansDebitoPop,"*",18, "A");
          ansCreditoPop       = calamgeral.estofarTexto(ansCreditoPop,"*",18, "A");
          ansSaldoAtualPop    = calamgeral.estofarTexto(ansSaldoAtualPop,"*",18, "A");
          //=============================================================================

          ansLinha = ansCodRedPop + ansBarraVertical + "        ** TOTAL DE  "  + 
             strNomeDaContaPop +
             ansSaldoAnteriorPop + ansUmEspaco + ansDebitoPop + ansUmEspaco + 
             ansCreditoPop + ansUmEspaco + ansSaldoAtualPop;

          ansLinha = ansCodRedPop + ansBarraVertical + "        ** TOTAL DE  "  + 
             strNomeDaContaPop +
             ansSaldoAnteriorPop + ansUmEspaco + ansDebitoPop + ansUmEspaco + 
             ansCreditoPop + ansUmEspaco + ansSaldoAtualPop;

//======================================================================================
          //-------------------------- Gravar ou Imprimir -----------------------------
          switch(intTipoImpressora) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
          {
            case 1: //1 - gera arquivo .txt

                  //-------------- gravar linha --------------------------------------
                  try
                  {
                     for(int intK = 0; intK < ansLinha.length(); intK++)
                     {
                       intCaractereExportar = ansLinha.charAt(intK); //, intK+1) ;
                       fout.write(intCaractereExportar);
                     }
                     fout.write('\r'); //0x0D);
                     fout.write('\n'); //0x0A);
                  }
                  catch(IOException e)
                  {
                     System.out.println("Erro de Arquivo de Saida");
                  }
              break;
              //--------------------------------------

            case 2: // 2 - impressora matricial
              //--------------------------------------  
              System.out.println("Impressora Matricial - nao implementado");
              break;
              //-------------------------------------- 
              
            case 3: // 3 - impressora grafica
              //--------------------------------------
              System.out.println("Impressora Grafica - nao implementado");
              break;
              //--------------------------------------
          } // fim switch // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica

//=======================================================================================

       }

       //........................................................



        System.out.println("select realizado\n");
      } //Fim try

      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
       e.printStackTrace();
      }



 
//---------------------------------------------
//tipo  //=============================================================
// 1    //0001|1................... ATIVO
        //0002|1.1................. CIRCULANTE                                              ................                ................
        //0003|1.1.1............... CAIXA                                   ................                ................
// 2    //0004|1.1.1.001........... NUMERARIOS EM CAIXA.....................       46.621,80       38.489,92       42.351,73       42.759,99

       //0152|1.3.2.02.003........ COMPUTADOR E PROGRAMAS..................        1.009,60            0,00            0,00        1.009,60
// 3   //0063|        ** TOTAL DE  OUTRAS IMOBILIZACOES....................        3.241,27            0,00            0,00        3.241,27
       //0060|        ** TOTAL DE  IMOBILIZADO.............................        7.667,62            0,00            0,00        7.667,62
       //0059|        ** TOTAL DE  PERMANENTE..............................        7.667,62            0,00            0,00        7.667,62
       //0001|        ** TOTAL DE  A T I V O...............................       12.432,79        2.631,40        4.079,31       10.984,88





    //---------------------------------------------------------------
     try
     {
      fout.close();
     }
     catch(Exception e)
     {
       System.out.println("erro ao fechar arquivo PlanCont.txt");
     }
     //--------------------------------------------------------------


     return intErro;

   } //Fim processarLinha

   //================================================================

  //--------------------- *** PROCESSAR MAXLINHAS *** -----------------
  //public int processarMaxLinhasBalancete(
  //                              Connection con,
  //                              int intMaxLinhas,
  //                              int intLinhaAtual,
  //                              int intPaginaCorrente,
  //                              String strDataInic, 
  //                              String strDataFin,
  //                              int intTipoImpressora,
  //                              int intImprimirDataHoje)
  //{
  //  int intLinhaAtualLocal = 0;
  //  int intProcessarMaxLinhas = 0;
  //  int intErro = 0;
  //
  //  intLinhaAtualLocal = intLinhaAtual + 1;
  //  if(intLinhaAtualLocal > intMaxLinhas)
  //  {
  //    intProcessarMaxLinhas = 1 + 5; 
  //    intErro = montarCabecalhoBalancete(
  //                    conn, 
  //                    intPaginaCorrente,
  //                    strDataInic,
  //                    strDataFin,
  //                    intImprimirDataHoje, 
  //                    intTipoImpressora);
  //    if(intErro < 0)
  //    { 
  //       intProcessarMaxLinhas = intErro;
  //       return intProcessarMaxLinhas;
  //    }
  //  }
  //  else
  //  {
  //     intProcessarMaxLinhas = intLinhaAtualLocal;
  //  }
  //  return intProcessarMaxLinhas;
  //
  //} //Fim processarMaxLinhas
  //===================================================================================

  public String montarCabecalhoBalancete(  //31-03-2005
       Connection con,
       int    intPaginaCorrente,
       String strDataInicio,
       String strDataFim,
       int    intImprimeDataHoje,
       int    intTipoImpressora
       )
  {
     String strNomeDaEmpresa    = "";
     String strBalancete        = "";
     String strDataInicial      = "";
     String strAte              = "";
     String strDataFinal        = "";
     String strPag              = "";
     String strNumeroDaPagina   = "";
     String strPulaLinha        = "";
     String strTitulosDeColunas = "";
     String strPaginaCorrente   = "";

     String strMontarCabecalho      = "";
     String strCabecalho1Branco     = "";
     String strCabecalho2Empresa    = ""; //Viacao Vera Cruz S.A.                              BALANCETE         PERIODO DE 29/02/2000 ATE 29/02/2000       PAG.  1
     String strCabecalho3BrancoData = "";
     String strCabecalho4Titulos    = ""; //                               NOME                              SALDO ANTERIOR       DEBITOS        CREDITOS      SALDO ATUAL
     String strCabecalho5Branco     = "";

     int intComprimento         = 0;
     int intI                   = 0;
     int intPaginaCorrenteLocal = 0;
     int intErro                = 0;
     int intMontarCabecalho     = 0;

     UParamFix   paramfix   = new UParamFix();
     UCalamGeral calamgeral = new UCalamGeral();

     FileOutputStream fout;

     //Viacao Vera Cruz S.A.                              BALANCETE         PERIODO DE 29/02/2000 ATE 29/02/2000       PAG.  1
     //
     //                               NOME                              SALDO ANTERIOR       DEBITOS        CREDITOS      SALDO ATUAL
     //------------------- nome da empresa -------------------------
     intMontarCabecalho = intPaginaCorrente;

     //ParamFix.PovoarCampos;

     //PlanoContas := TPlanoContas.Create;
     //PlanoContas.PovoarCampos;

     strNomeDaEmpresa = paramfix.obterNomeDaEmpresa(conn); //Trim(ParamFix.ansNomeEmpresa);
     strNomeDaEmpresa = strNomeDaEmpresa.trim();
     intComprimento   = strNomeDaEmpresa.trim().length();

     if(intComprimento > 40)
     {
        strNomeDaEmpresa = strNomeDaEmpresa.substring(0,40);  //copy(strNomeDaEmpresa,1,40);
     }
     else
     {
       for( intI = intComprimento; intI <= 40; intI++)
       {
          strNomeDaEmpresa = strNomeDaEmpresa + " ";
       }
     }
     //--------------------- pagina inicial -------------------------
     NumberFormat nf = NumberFormat.getInstance();

     intPaginaCorrenteLocal = intPaginaCorrente + 1;
  //   intPaginaCorrente      = intPaginaCorrenteLocal;

     if(intPaginaCorrente > 99999)     //intComprimento > 5 then
     {
        //801:  TextoDeErro := '801 A pagina inicial tem mais do que 5 d�gitos';
        strMontarCabecalho = "-801"; //'Erro 801: A p�gina tem mais do que 5 d�gitos';
        return strMontarCabecalho;
     }
     else
     {
       //strPaginaCorrente = Format('%5u', [intPaginaCorrente + 1]);
       strPaginaCorrente = nf.format(intPaginaCorrente); // + 1);
       //............................     
       strPaginaCorrente = calamgeral.estofarTexto(strPaginaCorrente,
                              "0", //String strEstofo,
                              5,   //int    intTamanhoMaximo,
                              "A"  //String strLado A ou a = Antes; D ou d = Depois
                              );
       //............................

       intMontarCabecalho = intPaginaCorrente;
     }
     //--------------------------------
     //--------------------
     strBalancete   = "                         BALANCETE         PERIODO DE ";
     strDataInicial = obterDataInicial(conn, "/");  //PlanoContas.ansDataInic; 
     strAte         = " ATE ";
     strDataFinal   = obterDataFinal(conn, "/");  //PlanoContas.ansDataFin;   //strDataFim;
     strPag         = "    PAG." ;
     strPulaLinha   = "\r\n";   //#13#10;
     strTitulosDeColunas = "                                  NOME                              SALDO ANTERIOR       DEBITOS        CREDITOS      SALDO ATUAL";

     String strDataHoje = calamgeral.obterDAtaDeHoje("/");

     if(intImprimeDataHoje == 0)
     {
       strMontarCabecalho = strPulaLinha + strPulaLinha + strNomeDaEmpresa 
           + strBalancete + strDataInicial + strAte
           + strDataFinal + strPag + strPaginaCorrente + strPulaLinha + strPulaLinha
           + strTitulosDeColunas + strPulaLinha + strPulaLinha;

       strCabecalho1Branco     = " ";
       strCabecalho2Empresa    = strNomeDaEmpresa + strBalancete + strDataInicial 
                                 + strAte  + strDataFinal + strPag + strPaginaCorrente;
       strCabecalho3BrancoData = " ";
       strCabecalho4Titulos    = strTitulosDeColunas;
       strCabecalho5Branco     = " ";
     }
     else
     {
       strMontarCabecalho = strPulaLinha + strNomeDaEmpresa + strBalancete 
           + strDataInicial + strAte
           + strDataFinal + strPag + strPaginaCorrente + strPulaLinha
           + "      (Impresso em " + strDataHoje + ")" + strPulaLinha
           + strTitulosDeColunas + strPulaLinha + strPulaLinha;

       strCabecalho1Branco     = " ";
       strCabecalho2Empresa    = strNomeDaEmpresa + strBalancete 
                                    + strDataInicial + strAte  + strDataFinal 
                                    + strPag + strPaginaCorrente;
       strCabecalho3BrancoData = "      (Impresso em "  + strDataHoje + ")";
       strCabecalho4Titulos    = strTitulosDeColunas;
       strCabecalho5Branco     = " ";
     }

     //System.out.println(strMontarCabecalho);

     //---------------------- Abrir arquivo de saida ---------------------     
     //try
     //{
     //  //fout = new FileOutputStream("Balncete.txt");
     //  fout = new FileOutputStream("Balncete.txt", true);
     //}
     //catch(FileNotFoundException e)
     //{
     //  //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
     //  intErro = 221;
     //  return(intErro);
     //}
     //--------------------------------------------------------------------
    //int intCaractereExportar = 0;

    //switch(intTipoImpressora) //case intTipoImpressora of
    //{
    //     case 1: //gravar arquivo texto
    //         //intTipoImpressora = 1
    //         // frmRelatBalanceteCLX.memImprimBalancete.Text = 
    //         //    frmRelatBalanceteCLX.memImprimBalancete.Text + strMontarCabecalho;
    //         //-------------- gravar cabecalho --------------------------------------
    //         try
    //         {
    //           for(int intK = 0; intK < strMontarCabecalho.length(); intK++)
    //           {
    //             intCaractereExportar = strMontarCabecalho.charAt(intK); //, intK+1) ;
    //             fout.write(intCaractereExportar);
    //           }
    //         }
    //         catch(IOException e)
    //         {
    //            System.out.println("Erro de Arquivo de Saida");
    //         }
    //         //--------------------------------------
    //         break;
    //
    //    case  2: //Imprimir em Impressora Matricial
    //          //inserir avan�ar p�gina
    //          //           Printer.NewPage;
//! //             intErro = self.ImprimirMatricial(strCabecalho1Branco,     Self, 1);
//! //             intErro = self.ImprimirMatricial(strCabecalho2Empresa,    Self, 0);
//! //             intErro = self.ImprimirMatricial(strCabecalho3BrancoData, Self, 0);
//! //             intErro = self.ImprimirMatricial(strCabecalho4Titulos,    Self, 0);
//! //             intErro = self.ImprimirMatricial(strCabecalho5Branco,     Self, 0); 
    //
    //          if(intErro > 0)
    //          {
    //             // '806 Problemas na impress�o matricial'
    //             intMontarCabecalho = intErro;
    //             return intMontarCabecalho;
    //          }
    //
    //        break;
    //    case 3: //Imprimir em Impressora Gr�fica
    //
    //        break;
    //  } //Fim  end case

     //MontarCabecalho := strMontarCabecalho;
    //---------------------------------------------------------------
     //try
     //{
     // fout.close();
     //}
     //catch(Exception e)
     //{
     //  System.out.println("erro ao fechar arquivo PlanCont.txt");
     //}
     //--------------------------------------------------------------


     return strMontarCabecalho;  //intMontarCabecalho;


  } //Fim montarCabecalhoBalancete


   //===================================================================================
   public static void main(String[] args)
   {
     String strMensagemDeErro = "";
     int intResultado      = 0;
     Connection conn = null;
     String strData = "";

     UPlanoContas planoDeContas = new UPlanoContas();
     UCalamGeral  calamgeral    = new UCalamGeral();

    //-----------------------------------------
    if(args.length > 0) //== 1)
    {
      System.out.println("\nAutor     : Otto Fuchshuber\nAplicativo: JavaCalamus\nClasse    : " + etiqueta);
      return;
    }
    //-----------------------------------------

    String strDataInicial = "01.09.2000";
    String strDataFinal   = "30.09.2000";
    String strCodigoContabil = "1";  //"1.1";  //"1.1.1";  //"1.1.1.001";

    try
    {
       //System.out.println("Grau " + intResultado); 
       //System.out.println("Data " + new java.util.Date() + "\n");    
       //planoDeContas.zerarTodosOsCampos(conn);
       //planoDeContas.apurarSaldoInicialDebito(conn, "01.10.2000", "31.10.2000");  
       //planoDeContas.testeGroupBy(conn);

       //planoDeContas.zerarTodosOsCampos(conn);
       //planoDeContas.gravarDatasInicialeFinaldoPeriodo(conn, strDataInicial, strDataFinal); 
       //planoDeContas.apurarSaldoInicialDebito(conn, strDataInicial, strDataFinal);
       //planoDeContas.apurarMovimentoDebito(conn, strDataInicial, strDataFinal);
       //planoDeContas.apurarSaldoInicialCredito(conn, strDataInicial, strDataFinal);
       //planoDeContas.apurarMovimentoCredito(   conn, strDataInicial, strDataFinal);
       //planoDeContas.gerarPeriodoNovo( conn, strDataInicial, strDataFinal);
       //System.out.println("Grau m�ximo: " + planoDeContas.apurarGrauMaximoDaTabela(conn));
       //System.out.println("Filho: " + strCodigoContabil + " Pai: " + planoDeContas.determinarCodContabilPai(strCodigoContabil) );
       //System.out.println("Movimento Debito : " + planoDeContas.testarSomas(conn, 2, false) ); //SaldoOuMovimento: 1 inicial, 2 movdeb, 3 movcred, 4 final    
       //System.out.println("Movimento Credito: " + planoDeContas.testarSomas(conn, 3, false) ); //SaldoOuMovimento: 1 inicial, 2 movdeb, 3 movcred, 4 final    
    
       //System.out.println(planoDeContas.apurarSaldoFinalTotalContasAnaliticas(conn, "saldfindeb"));
       //System.out.println(planoDeContas.apurarSaldoFinalTotalContasAnaliticas(conn, "saldfincred"));

       //System.out.println(planoDeContas.apurarSaldoFinalTotalContasAnaliticas(conn, "saldfindeb", "12") ); 
       //System.out.println(planoDeContas.apurarSaldoFinalTotalContasAnaliticas(conn, "saldfincred", "12") );

       //String strSQLConsulta = "Select CODIGOREDUZIDO, CODIGODECLASSIFICACAO from planodecontas  where TIPODECONTA = 'A' and CODIGOREDUZIDO = 804 "; //4"; //
       //String strSQLConsulta = "Select count(CODIGOREDUZIDO) from planodecontas  where TIPODECONTA = 'A' and CODIGOREDUZIDO = 4"; //804 "; //
       //System.out.println(planoDeContas.contarLinhasTabelaPlanoDeContas(conn, strSQLConsulta) ); 

       //System.out.println(planoDeContas.zerarTodosCamposDeValorDoPlanoDeContas(conn));
       //System.out.println(planoDeContas.zerarTodosOsCampos(conn));

       //planoDeContas.gerarCorpoDoRelatorio(
       //  conn,
       //  "Select * from planodecontas  where (tipodeconta = 'R' or tipodeconta = 'A' or tipodeconta = 'T')  order by codigodeclassificacao " ,
       //  "60");
       //System.out.println(planoDeContas.cabecalho(conn, 60) );

       //planoDeContas.montarCabecalhoBalancete(
       //   conn        , //Connection con,
       //   1           , //int    intPaginaCorrente,
       //   "01/08/2000", //String strDataInicio,
       //   "31/08/2000", //String strDataFim,
       //   1           , //int    intImprimeDataHoje,
       //   1             //int    intTipoImpressora
       //);

       //intResultado = planoDeContas.processarMaxLinhasBalancete(
       //                         conn               , //Connection con,
       //                         60, //intMaxLinhas       , //int intMaxLinhas,
       //                         60, //intLinhaAtual      , //int intLinhaAtual,
       //                         1, //intPaginaCorrente  , //int intPaginaCorrente,
       //                         "01/09/2000", //strDataInicial     , //String strDataInic,
       //                         "30/09/2000", // strDataFinal       , //String strDataFin,
       //                         1, //intTipoImpressora  , //int intTipoImpressora,
       //                         1 //intImprimeDataHoje   //int intImprimirDataHoje
       //                         );     
       // System.out.println("intResultado = " + intResultado);

       //System.out.println(planoDeContas.inverterSinalDeContasPares("2.1.1.001", -550.00));

       planoDeContas.processarLinha(
                             conn        ,
                             0,  //int intValoresNules   ,
                             1,  //int intTipoImpressora ,
                             60, //int intMaxLinhas      ,
                             1,  //int intPaginaInicial  ,
                             1,  //int intImprimeDataHoje,
                             60, //1,  //int intLinhaInicial   ,
                             "01/09/2000",
                             "30/09/2000",
                             "select * from planodecontas order by codigodeclassificacao" );



    }
    catch(Exception ex)
    {
      ex.printStackTrace();
    }


   }  //Fim main
   //=========================================================
   //               (*** INVERTER SINAL DE CONTAS PARES ***)
   public double inverterSinalDeContasPares(
      String strCodigoContabil,
      double curValorOriginal)
   {
     String strPrimeiroDigito       = "";
     double curValorComSinalTrocado = 0 ;

     curValorComSinalTrocado = curValorOriginal;
     strPrimeiroDigito = strCodigoContabil.trim().substring(0,1); //   ),1,1);
 
     if(strPrimeiroDigito.equals("2") || // contas passivas ou que normalmente tem saldo credor
        strPrimeiroDigito.equals("4") ||
        strPrimeiroDigito.equals("6") ||
        strPrimeiroDigito.equals("8") )
     {
        curValorComSinalTrocado    = curValorComSinalTrocado * -1;
        //InverterSinalDeContasPares = curValorComSinalTrocado;
     }
     else
     {  // contas ativas ou que normalmente tem saldo devedor
        if( strPrimeiroDigito.equals("1") ||
            strPrimeiroDigito.equals("3") ||
            strPrimeiroDigito.equals("5") ||
            strPrimeiroDigito.equals("7") ||
            strPrimeiroDigito.equals("9") )
        {
           curValorComSinalTrocado    = curValorComSinalTrocado;
           //InverterSinalDeContasPares = curValorComSinalTrocado;
        }
        else
        {
          // raise error
        }
     }
     return curValorComSinalTrocado;

   } //Fim inverterSinalDeContasPares



   //=========================================================
   public int testarGerarPeriodo(Connection con) 
   //function TPlanoContas.TestarGerarPeriodo: Integer;
   {
     int intErro = 0;

     long lngContagem = 0;

     //--------------------------------------------------------
     conn = con;
     if(conn == null)
     try 
     {
       ativarConexaoFirebird();
     } 
     catch(Exception ex) 
     {
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     //--------------------- Ver se Tabela Plano de Contas Vazio --------
     try
     {
       Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       strConsultaSQL = "select count(*) from planodecontas where saldoiniciacao > 0";  
       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
       }
       else
       {
         //"215 � preciso gerar novamente o per�odo, pois houve modifica��es desde a �ltima vez em que o per�odo foi gerado"
         intErro = 215; 
       }
     }
     catch(SQLException e) //fim (1)
     {
       System.out.println("(2) SQL Exception... Erro dos Bravos");
       e.printStackTrace();
     }
     return(intErro);

  }

  //===========================================================
  public void ativarConexaoFirebird() //Connection con)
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


 
   // ------------------------ Gerar Periodo Novo ------------------------------
   public int gerarPeriodoNovo(Connection con, String strDataInicial, String strDataFinal)
   {
      int intErro = 0;
      conn = con;
      reAtivarConexao(conn);
      zerarTodosOsCampos(conn);
      gravarDatasInicialeFinaldoPeriodo(conn, strDataInicial, strDataFinal); 
      apurarSaldoInicialDebito( conn, strDataInicial, strDataFinal);
      apurarMovimentoDebito(    conn, strDataInicial, strDataFinal);
      apurarSaldoInicialCredito(conn, strDataInicial, strDataFinal);
      apurarMovimentoCredito(   conn, strDataInicial, strDataFinal);

//em PlanoDeContasTableData:
//   public int apurarSaldos(Connection con)  throws SQLException, ClassNotFoundException


      return intErro;
   }
   //--------------------------- apurarCodigoMaximoDaTabela -----------------
   public  int apurarCodigoMaximoDaTabela(Connection con)
   {
     int intErro = -1;
     //====================================================      
     String strDataInicial = "";
                       
     strConsultaSQL = "Select max(CODIGOREDUZIDO) as maxCodRed  From PlanoDeContas ";
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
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
      Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
      ResultSet rs = stm.executeQuery(strConsultaSQL);
      while (rs.next())
      {
        intErro  = rs.getInt("maxCodRed"); 
        //--------------------------------------
      } //Fim while

     }  //Fim Try?
     catch(SQLException e)
     {
       System.out.println("(2) SQL Exception... Erro dos Bravos");
       e.printStackTrace();
     }
     //---------------------------------------------------------------


     //====================================================
      return intErro;
   }  //Fim apurarCodigoMaximoDaTabela 

   //--------------------------- apurarGrauMaximoDaTabela --------------------

   public  int apurarGrauMaximoDaTabela(Connection con)
   {
     int intErro = -1;
     //====================================================      
     String strDataInicial = "";
                       
     strConsultaSQL = "Select max(grau) as maxGrau  From PlanoDeContas ";
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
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
      Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
      ResultSet rs = stm.executeQuery(strConsultaSQL);
      while (rs.next())
      {
        intErro  = rs.getInt("maxGrau"); 
        //--------------------------------------
      } //Fim while

     }  //Fim Try?
     catch(SQLException e)
     {
       System.out.println("(2) SQL Exception... Erro dos Bravos");
       e.printStackTrace();
     }
     //---------------------------------------------------------------


     //====================================================
      return intErro;
   }  //Fim apurarGrauMaximoDaTabela

   //--------------------------- zerarTodosOsCampos ----------------------------
   public int zerarTodosOsCampos(Connection con)
   {
     int intErro = 0;
     //====================================================      

     String strUpdateSQL    = "";
     String strDataHoje     = "";
     String strDataUS       = "";
     String strDataAuxiliar = "";

     Date dNow = new Date();
     SimpleDateFormat formatter = new SimpleDateFormat("dd.MM.yyyy");
     String strFormatado = "";
     strFormatado = formatter.format(dNow);

     strDataHoje     = strFormatado; //"01.02.2004"; 
     strDataAuxiliar = "";
     strDataAuxiliar = strFormatado; //"01.02.2004"; 
     strDataUS       = strDataAuxiliar;

     //===========================================================================
     strUpdateSQL = "update PlanoDeContas set "; 
     strUpdateSQL = strUpdateSQL + "   datainic = '" +  strDataUS + "' ";
     strUpdateSQL = strUpdateSQL + " , datafin  = '" +  strDataUS + "' ";
     strUpdateSQL = strUpdateSQL + " , SaldInicDeb = 0 ";
     strUpdateSQL = strUpdateSQL + " , SaldInicCred = 0 ";
     strUpdateSQL = strUpdateSQL + " , MovDeb = 0";
     strUpdateSQL = strUpdateSQL + " , MovCred = 0";
     strUpdateSQL = strUpdateSQL + " , SaldFinDeb = 0";
     strUpdateSQL = strUpdateSQL + " , SaldFinCred = 0";
     //===========================================================================
     //DataModule1Basico.SQLConnection1.ExecuteDirect(strUpdateSQL);

     //===================== Acessando o Firebird ==============================
     conn = con;
     reAtivarConexao(conn);

     try
     {
       //......................................................
       Statement stm = conn.createStatement();
       int intUpdateCount = stm.executeUpdate(strUpdateSQL); //strConsultaSQL);
       System.out.println(" >>>>>>>>>>> Executou UPDATE PLANODECONTAS >>>>>>>>>>>");
       //.............................................

     }  //Fim Try
     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
       ex.printStackTrace();
     }
     //===========================================================================
     //System.out.println(strUpdateSQL);

     //====================================================
      return intErro;
   }  //Fim zerarTodosOsCampos
   //------------------ zerarCampoSaldoIniciacaoDoPlanoDeContas ----------------
   public int  zerarCampoSaldoIniciacaoDoPlanoDeContas(Connection con)
   {
     int intErro = 0;

     String strUpdateSQL    = "";

     strUpdateSQL = "update PlanoDeContas set " + 
     "  saldoiniciacao = 0";
     //===========================================================================

     //===================== Acessando o Firebird ==============================
     conn = con;
     reAtivarConexao(conn);
     try
     {
       //......................................................
       Statement stm = conn.createStatement();
       int intUpdateCount = stm.executeUpdate(strUpdateSQL);
       //System.out.println(" >>>>>>>>>>> Executou UPDATE PLANODECONTAS >>>>>>>>>>>");
       //.............................................

     } 
     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
       ex.printStackTrace();
     }
     //====================================================
     return intErro;
   }

   //--------------------------- Teste group by ---------------------------
   public int testeGroupBy(Connection con)
   {
      int    intErro = 0;
      conn = con;
      reAtivarConexao(conn);

      String strDEBITOLONGO        = "";
      String strSALDOINICIALDEBITO = "";
      String strUpdateSQL = "";

      strConsultaSQL = "select debitolongo, sum(valordebito) as saldoinicialdebito from lancamentos ";
      strConsultaSQL = strConsultaSQL + " where datalancam < '01.08.2000'";  //strDataInicialUS.trim() + "' ";
      strConsultaSQL = strConsultaSQL + " and debitolongo <> '*' group by debitolongo ";

      try
      {
        String linha = "\nDEBITOlONGO"   + "  " + "SALDOINICIALDEBITO\n"; 
        System.out.println(linha);
 
        Statement stmLanc = conn.createStatement();
        ResultSet rsLanc = stmLanc.executeQuery(strConsultaSQL);  //teste);
        while (rsLanc.next())
        {
          //lngCodigoReduzido        = rsLanc.getLong("CODIGOREDUZIDO");
          //strTipoDeConta           = rsLanc.getString("TIPODECONTA");
          //strCodigoDeClassificacao = rsLanc.getString("CODIGODECLASSIFICACAO");
          //strNomeDaConta           = rsLanc.getString("NOMEDACONTA");
          //dblSaldoIniciacao        = rsLanc.getDouble("SALDOINICIACAO");
          //lngGrau                  = rsLanc.getLong("GRAU");
          //strDataInic              = rsLanc.getString("DATAINIC");
          //strDataFin               = rsLanc.getString("DATAFIN");
          //dblSaldInicDeb           = rsLanc.getDouble("SALDINICDEB");
          //dblSaldInicCred          = rsLanc.getDouble("SALDINICCRED");
          //dblMovDeb                = rsLanc.getDouble("MOVDEB");
          //dblMovCred               = rsLanc.getDouble("MOVCRED");
          //dblSaldFinDeb            = rsLanc.getDouble("SALDFINDEB");
          //dblSaldFinCred           = rsLanc.getDouble("SALDFINCRED");

          strDEBITOLONGO        = rsLanc.getString("DEBITOLONGO").trim();
          strSALDOINICIALDEBITO = rsLanc.getString("SALDOINICIALDEBITO").trim();


          //===========================================================================
          strUpdateSQL = "update PlanoDeContas set "; 
          //strUpdateSQL = strUpdateSQL + "   datainic = '" +  strDataUS + "' ";
          //strUpdateSQL = strUpdateSQL + " , datafin  = '" +  strDataUS + "' ";
          strUpdateSQL = strUpdateSQL + "  SaldInicDeb = " + strSALDOINICIALDEBITO;
          //strUpdateSQL = strUpdateSQL + " , SaldInicCred = 0 ";
          //strUpdateSQL = strUpdateSQL + " , MovDeb = 0";
          //strUpdateSQL = strUpdateSQL + " , MovCred = 0";
          //strUpdateSQL = strUpdateSQL + " , SaldFinDeb = 0";
          //strUpdateSQL = strUpdateSQL + " , SaldFinCred = 0";
          strUpdateSQL = strUpdateSQL + " where CODIGODECLASSIFICACAO = '" + strDEBITOLONGO + "'"; 
          //===========================================================================

          try
          {
            //......................................................
            Statement stmPC = conn.createStatement();
            int intUpdateCount = stmPC.executeUpdate(strUpdateSQL); //strConsultaSQL);
            //System.out.println(" >>>>>>>>>>> Executou UPDATE PLANODECONTAS >>>>>>>>>>>");
            //.............................................

          }  //Fim Try
          catch(SQLException ex) //Exception ex)  //
          {
            System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
            ex.printStackTrace();
          }
          //===========================================================================


          //String 
          linha =  strDEBITOLONGO.trim() + "    " + //rs.getString("DEBITOLONGO").trim() + "  " +
                   strSALDOINICIALDEBITO.trim();    //rs.getString("SALDOINICIALDEBITO").trim();

                         //rs.getString("CODIGOREDUZIDO")        + "  " +
                         //rs.getString("TIPODECONTA")           + "  " +
                         //rs.getString("CODIGODECLASSIFICACAO") + "  " +
                         //rs.getString("NOMEDACONTA")           + "  " +
                         //rs.getString("SALDOINICIACAO")        + "  " +
                         //rs.getString("GRAU")                  + "  " +
                         //rs.getString("DATAINIC")              + "  " +
                         //rs.getString("DATAFIN")               + "  " +
                         //rs.getString("SALDINICDEB")           + "  " +
                         //rs.getString("SALDINICCRED")          + "  " +
                         //rs.getString("MOVDEB")                + "  " +
                         //rs.getString("MOVCRED")               + "  " +
                         //rs.getString("SALDFINDEB")            + "  " +
                         //rs.getString("SALDFINCRED");

          System.out.println(linha);
        }
        System.out.println("select realizado\n");
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      }

      return intErro;
   }

   
   //----------------------- saldo Inicial Debito --------------------------------------------
   public  int apurarSaldoInicialDebito(Connection con, String strDataInicial, String strDataFinal)
   {
      int    intErro = 0;
      conn = con;
      reAtivarConexao(conn);

      String strDEBITOLONGO        = "";
      String strSALDOINICIALDEBITO = "";
      String strUpdateSQL = "";

      strConsultaSQL = "select debitolongo, sum(valordebito) as saldoinicialdebito from lancamentos ";
      strConsultaSQL = strConsultaSQL + " where datalancam < '" + strDataInicial.trim() + "'";  //strDataInicialUS.trim() + "' ";
      strConsultaSQL = strConsultaSQL + " and debitolongo <> '*' group by debitolongo ";

      try
      {
        String linha = "\nDEBITOlONGO"   + "  " + "SALDOINICIALDEBITO\n"; 
        System.out.println(linha);
 
        Statement stmLanc = conn.createStatement();
        ResultSet rsLanc = stmLanc.executeQuery(strConsultaSQL);  //teste);
        while (rsLanc.next())
        {
          //lngCodigoReduzido        = rsLanc.getLong("CODIGOREDUZIDO");
          //strTipoDeConta           = rsLanc.getString("TIPODECONTA");
          //strCodigoDeClassificacao = rsLanc.getString("CODIGODECLASSIFICACAO");
          //strNomeDaConta           = rsLanc.getString("NOMEDACONTA");
          //dblSaldoIniciacao        = rsLanc.getDouble("SALDOINICIACAO");
          //lngGrau                  = rsLanc.getLong("GRAU");
          //strDataInic              = rsLanc.getString("DATAINIC");
          //strDataFin               = rsLanc.getString("DATAFIN");
          //dblSaldInicDeb           = rsLanc.getDouble("SALDINICDEB");
          //dblSaldInicCred          = rsLanc.getDouble("SALDINICCRED");
          //dblMovDeb                = rsLanc.getDouble("MOVDEB");
          //dblMovCred               = rsLanc.getDouble("MOVCRED");
          //dblSaldFinDeb            = rsLanc.getDouble("SALDFINDEB");
          //dblSaldFinCred           = rsLanc.getDouble("SALDFINCRED");

          strDEBITOLONGO        = rsLanc.getString("DEBITOLONGO").trim();
          strSALDOINICIALDEBITO = rsLanc.getString("SALDOINICIALDEBITO").trim();


          //===========================================================================
          strUpdateSQL = "update PlanoDeContas set "; 
          //strUpdateSQL = strUpdateSQL + "   datainic = '" +  strDataUS + "' ";
          //strUpdateSQL = strUpdateSQL + " , datafin  = '" +  strDataUS + "' ";
          strUpdateSQL = strUpdateSQL + "  SaldInicDeb = " + strSALDOINICIALDEBITO;
          //strUpdateSQL = strUpdateSQL + " , SaldInicCred = 0 ";
          //strUpdateSQL = strUpdateSQL + " , MovDeb = 0";
          //strUpdateSQL = strUpdateSQL + " , MovCred = 0";
          //strUpdateSQL = strUpdateSQL + " , SaldFinDeb = 0";
          //strUpdateSQL = strUpdateSQL + " , SaldFinCred = 0";
          strUpdateSQL = strUpdateSQL + " where CODIGODECLASSIFICACAO = '" + strDEBITOLONGO + "'"; 
          //===========================================================================

          try
          {
            //......................................................
            Statement stmPC = conn.createStatement();
            int intUpdateCount = stmPC.executeUpdate(strUpdateSQL); //strConsultaSQL);
            //System.out.println(" >>>>>>>>>>> Executou UPDATE PLANODECONTAS >>>>>>>>>>>");
            //.............................................

          }  //Fim Try
          catch(SQLException ex) //Exception ex)  //
          {
            System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
            ex.printStackTrace();
          }
          //===========================================================================


          //String 
          linha =  strDEBITOLONGO.trim() + "    " + //rs.getString("DEBITOLONGO").trim() + "  " +
                   strSALDOINICIALDEBITO.trim();    //rs.getString("SALDOINICIALDEBITO").trim();

                         //rs.getString("CODIGOREDUZIDO")        + "  " +
                         //rs.getString("TIPODECONTA")           + "  " +
                         //rs.getString("CODIGODECLASSIFICACAO") + "  " +
                         //rs.getString("NOMEDACONTA")           + "  " +
                         //rs.getString("SALDOINICIACAO")        + "  " +
                         //rs.getString("GRAU")                  + "  " +
                         //rs.getString("DATAINIC")              + "  " +
                         //rs.getString("DATAFIN")               + "  " +
                         //rs.getString("SALDINICDEB")           + "  " +
                         //rs.getString("SALDINICCRED")          + "  " +
                         //rs.getString("MOVDEB")                + "  " +
                         //rs.getString("MOVCRED")               + "  " +
                         //rs.getString("SALDFINDEB")            + "  " +
                         //rs.getString("SALDFINCRED");

//          System.out.println(linha);
        }
        System.out.println("select realizado\n");
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      }

      return intErro;
   } //Fim apurarSaldoInicialDebito

   //-------------------------- movimentoDebito ------------
   public  int apurarMovimentoDebito(Connection con, String strDataInicial, String strDataFinal)
   {
      int    intErro = 0;
      conn = con;
      reAtivarConexao(conn);

      String strDEBITOLONGO     = "";
      String strMOVIMENTODEBITO = "";
      String strUpdateSQL       = "";

      strConsultaSQL = "select debitolongo, sum(valordebito) as saldoinicialdebito from lancamentos ";
      strConsultaSQL = strConsultaSQL + " where datalancam >= '" + strDataInicial.trim() + "'";  //strDataInicialUS.trim() + "' ";
      strConsultaSQL = strConsultaSQL + " and datalancam <= '" + strDataFinal.trim() + "'";
      strConsultaSQL = strConsultaSQL + " and debitolongo <> '*' group by debitolongo ";

      try
      {
        String linha = "\nDEBITOlONGO"   + "  " + "SALDOINICIALDEBITO\n"; 
        System.out.println(linha);
 
        Statement stmLanc = conn.createStatement();
        ResultSet rsLanc = stmLanc.executeQuery(strConsultaSQL);  //teste);
        while (rsLanc.next())
        {
          //lngCodigoReduzido        = rsLanc.getLong("CODIGOREDUZIDO");
          //strTipoDeConta           = rsLanc.getString("TIPODECONTA");
          //strCodigoDeClassificacao = rsLanc.getString("CODIGODECLASSIFICACAO");
          //strNomeDaConta           = rsLanc.getString("NOMEDACONTA");
          //dblSaldoIniciacao        = rsLanc.getDouble("SALDOINICIACAO");
          //lngGrau                  = rsLanc.getLong("GRAU");
          //strDataInic              = rsLanc.getString("DATAINIC");
          //strDataFin               = rsLanc.getString("DATAFIN");
          //dblSaldInicDeb           = rsLanc.getDouble("SALDINICDEB");
          //dblSaldInicCred          = rsLanc.getDouble("SALDINICCRED");
          //dblMovDeb                = rsLanc.getDouble("MOVDEB");
          //dblMovCred               = rsLanc.getDouble("MOVCRED");
          //dblSaldFinDeb            = rsLanc.getDouble("SALDFINDEB");
          //dblSaldFinCred           = rsLanc.getDouble("SALDFINCRED");

          strDEBITOLONGO     = rsLanc.getString("DEBITOLONGO").trim();
          strMOVIMENTODEBITO = rsLanc.getString("SALDOINICIALDEBITO").trim();


          //===========================================================================
          strUpdateSQL = "update PlanoDeContas set "; 
          //strUpdateSQL = strUpdateSQL + "   datainic = '" +  strDataUS + "' ";
          //strUpdateSQL = strUpdateSQL + " , datafin  = '" +  strDataUS + "' ";
          //strUpdateSQL = strUpdateSQL + "  SaldInicDeb = " + strSALDOINICIALDEBITO;
          //strUpdateSQL = strUpdateSQL + " , SaldInicCred = 0 ";
          strUpdateSQL = strUpdateSQL + "  MovDeb = " + strMOVIMENTODEBITO;
          //strUpdateSQL = strUpdateSQL + " , MovCred = 0";
          //strUpdateSQL = strUpdateSQL + " , SaldFinDeb = 0";
          //strUpdateSQL = strUpdateSQL + " , SaldFinCred = 0";
          strUpdateSQL = strUpdateSQL + " where CODIGODECLASSIFICACAO = '" + strDEBITOLONGO + "'"; 
          //===========================================================================

          try
          {
            //......................................................
            Statement stmPC = conn.createStatement();
            int intUpdateCount = stmPC.executeUpdate(strUpdateSQL); //strConsultaSQL);
            //System.out.println(" >>>>>>>>>>> Executou UPDATE PLANODECONTAS >>>>>>>>>>>");
            //.............................................

          }  //Fim Try
          catch(SQLException ex) //Exception ex)  //
          {
            System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
            ex.printStackTrace();
          }
          //===========================================================================


          //String 
          linha =  strDEBITOLONGO.trim() + "    " + //rs.getString("DEBITOLONGO").trim() + "  " +
                   strMOVIMENTODEBITO.trim();    //rs.getString("SALDOINICIALDEBITO").trim();

                         //rs.getString("CODIGOREDUZIDO")        + "  " +
                         //rs.getString("TIPODECONTA")           + "  " +
                         //rs.getString("CODIGODECLASSIFICACAO") + "  " +
                         //rs.getString("NOMEDACONTA")           + "  " +
                         //rs.getString("SALDOINICIACAO")        + "  " +
                         //rs.getString("GRAU")                  + "  " +
                         //rs.getString("DATAINIC")              + "  " +
                         //rs.getString("DATAFIN")               + "  " +
                         //rs.getString("SALDINICDEB")           + "  " +
                         //rs.getString("SALDINICCRED")          + "  " +
                         //rs.getString("MOVDEB")                + "  " +
                         //rs.getString("MOVCRED")               + "  " +
                         //rs.getString("SALDFINDEB")            + "  " +
                         //rs.getString("SALDFINCRED");

//          System.out.println(linha);
        }
        System.out.println("select realizado\n");
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      }

      return intErro;
   } //Fim movimentoDebito


   //----------------- apurar Saldo Inicial Credito --------------------------
   public  int apurarSaldoInicialCredito(Connection con, String strDataInicial, String strDataFinal)
   {
      int    intErro = 0;
      conn = con;
      reAtivarConexao(conn);

      String strCREDITOLONGO        = "";
      String strSALDOINICIALCREDITO = "";
      String strUpdateSQL = "";

      strConsultaSQL = "select creditolongo, sum(valorCredito) as saldoinicialcredito from lancamentos ";
      strConsultaSQL = strConsultaSQL + " where datalancam < '" + strDataInicial + "'";  //strDataInicialUS.trim() + "' ";
      strConsultaSQL = strConsultaSQL + " and creditolongo <> '*' group by creditolongo ";

      try
      {
        //String linha = "\nCREDITOlONGO"   + "  " + "SALDOINICIALCREDITO\n"; 
        //System.out.println(linha);
 
        Statement stmLanc = conn.createStatement();
        ResultSet rsLanc = stmLanc.executeQuery(strConsultaSQL);  //teste);
        while (rsLanc.next())
        {
          //lngCodigoReduzido        = rsLanc.getLong("CODIGOREDUZIDO");
          //strTipoDeConta           = rsLanc.getString("TIPODECONTA");
          //strCodigoDeClassificacao = rsLanc.getString("CODIGODECLASSIFICACAO");
          //strNomeDaConta           = rsLanc.getString("NOMEDACONTA");
          //dblSaldoIniciacao        = rsLanc.getDouble("SALDOINICIACAO");
          //lngGrau                  = rsLanc.getLong("GRAU");
          //strDataInic              = rsLanc.getString("DATAINIC");
          //strDataFin               = rsLanc.getString("DATAFIN");
          //dblSaldInicDeb           = rsLanc.getDouble("SALDINICDEB");
          //dblSaldInicCred          = rsLanc.getDouble("SALDINICCRED");
          //dblMovDeb                = rsLanc.getDouble("MOVDEB");
          //dblMovCred               = rsLanc.getDouble("MOVCRED");
          //dblSaldFinDeb            = rsLanc.getDouble("SALDFINDEB");
          //dblSaldFinCred           = rsLanc.getDouble("SALDFINCRED");

          strCREDITOLONGO        = rsLanc.getString("CREDITOLONGO").trim();
          strSALDOINICIALCREDITO = rsLanc.getString("SALDOINICIALCREDITO").trim();


          //===========================================================================
          strUpdateSQL = "update PlanoDeContas set "; 
          //strUpdateSQL = strUpdateSQL + "   datainic = '" +  strDataUS + "' ";
          //strUpdateSQL = strUpdateSQL + " , datafin  = '" +  strDataUS + "' ";
          //strUpdateSQL = strUpdateSQL + "  SaldInicDeb = " + strSALDOINICIALDEBITO;
          strUpdateSQL = strUpdateSQL + "  SaldInicCred = "+ strSALDOINICIALCREDITO;
          //strUpdateSQL = strUpdateSQL + " , MovDeb = 0";
          //strUpdateSQL = strUpdateSQL + " , MovCred = 0";
          //strUpdateSQL = strUpdateSQL + " , SaldFinDeb = 0";
          //strUpdateSQL = strUpdateSQL + " , SaldFinCred = 0";
          strUpdateSQL = strUpdateSQL + " where CODIGODECLASSIFICACAO = '" + strCREDITOLONGO + "'"; 
          //===========================================================================

          try
          {
            //......................................................
            Statement stmPC = conn.createStatement();
            int intUpdateCount = stmPC.executeUpdate(strUpdateSQL); //strConsultaSQL);
            //System.out.println(" >>>>>>>>>>> Executou UPDATE PLANODECONTAS >>>>>>>>>>>");
            //.............................................

          }  //Fim Try
          catch(SQLException ex) //Exception ex)  //
          {
            System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
            ex.printStackTrace();
          }
          //===========================================================================


          String linha = ""; 
          linha =  strCREDITOLONGO.trim() + "    " + //rs.getString("DEBITOLONGO").trim() + "  " +
                   strSALDOINICIALCREDITO.trim();    //rs.getString("SALDOINICIALDEBITO").trim();

                         //rs.getString("CODIGOREDUZIDO")        + "  " +
                         //rs.getString("TIPODECONTA")           + "  " +
                         //rs.getString("CODIGODECLASSIFICACAO") + "  " +
                         //rs.getString("NOMEDACONTA")           + "  " +
                         //rs.getString("SALDOINICIACAO")        + "  " +
                         //rs.getString("GRAU")                  + "  " +
                         //rs.getString("DATAINIC")              + "  " +
                         //rs.getString("DATAFIN")               + "  " +
                         //rs.getString("SALDINICDEB")           + "  " +
                         //rs.getString("SALDINICCRED")          + "  " +
                         //rs.getString("MOVDEB")                + "  " +
                         //rs.getString("MOVCRED")               + "  " +
                         //rs.getString("SALDFINDEB")            + "  " +
                         //rs.getString("SALDFINCRED");

//          System.out.println(linha);
        }
        System.out.println("select realizado\n");
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      }

      return intErro;
   } //Fim apurarSaldoInicialCredito

   //----------------------------- apurarMovimentoCredito ---------------------------
   public int  apurarMovimentoCredito(Connection con, String strDataInicial, String strDataFinal)
   {
     int intErro = 0;
      conn = con;
      reAtivarConexao(conn);

      String strCREDITOLONGO      = "";
      String strMOVIMENTIOCREDITO = "";
      String strUpdateSQL = "";

      strConsultaSQL = "select creditolongo, sum(valorCredito) as MOVIMENTIOCREDITO from lancamentos ";
      strConsultaSQL = strConsultaSQL + " where datalancam >= '" + strDataInicial + "'";
      strConsultaSQL = strConsultaSQL + " and datalancam <= '" + strDataFinal + "'";
      strConsultaSQL = strConsultaSQL + " and creditolongo <> '*' group by creditolongo ";

      try
      {
 
        Statement stmLanc = conn.createStatement();
        ResultSet rsLanc = stmLanc.executeQuery(strConsultaSQL);  //teste);
        while (rsLanc.next())
        {
          strCREDITOLONGO      = rsLanc.getString("CREDITOLONGO").trim();
          strMOVIMENTIOCREDITO = rsLanc.getString("MOVIMENTIOCREDITO").trim();
          //===========================================================================
          strUpdateSQL = "update PlanoDeContas set "; 
          //strUpdateSQL = strUpdateSQL + "   datainic = '" +  strDataUS + "' ";
          //strUpdateSQL = strUpdateSQL + " , datafin  = '" +  strDataUS + "' ";
          //strUpdateSQL = strUpdateSQL + "  SaldInicDeb = " + strSALDOINICIALDEBITO;
          //strUpdateSQL = strUpdateSQL + "  SaldInicCred = " + strSALDOINICIALCREDITO;
          //strUpdateSQL = strUpdateSQL + " , MovDeb = 0";
          strUpdateSQL = strUpdateSQL + "  MovCred = " + strMOVIMENTIOCREDITO;
          //strUpdateSQL = strUpdateSQL + " , SaldFinDeb = 0";
          //strUpdateSQL = strUpdateSQL + " , SaldFinCred = 0";
          strUpdateSQL = strUpdateSQL + " where CODIGODECLASSIFICACAO = '" + strCREDITOLONGO + "'"; 
          //===========================================================================

          try
          {
            //......................................................
            Statement stmPC = conn.createStatement();
            int intUpdateCount = stmPC.executeUpdate(strUpdateSQL); //strConsultaSQL);
            //System.out.println(" >>>>>>>>>>> Executou UPDATE PLANODECONTAS >>>>>>>>>>>");
            //.............................................

          }  //Fim Try
          catch(SQLException ex) //Exception ex)  //
          {
            System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
            ex.printStackTrace();
          }
          //===========================================================================
          String linha = ""; 
          linha =  strCREDITOLONGO.trim() + "    " + //rs.getString("DEBITOLONGO").trim() + "  " +
                   strMOVIMENTIOCREDITO.trim();    //rs.getString("SALDOINICIALDEBITO").trim();

                         //rs.getString("CODIGOREDUZIDO")        + "  " +
                         //rs.getString("TIPODECONTA")           + "  " +
                         //rs.getString("CODIGODECLASSIFICACAO") + "  " +
                         //rs.getString("NOMEDACONTA")           + "  " +
                         //rs.getString("SALDOINICIACAO")        + "  " +
                         //rs.getString("GRAU")                  + "  " +
                         //rs.getString("DATAINIC")              + "  " +
                         //rs.getString("DATAFIN")               + "  " +
                         //rs.getString("SALDINICDEB")           + "  " +
                         //rs.getString("SALDINICCRED")          + "  " +
                         //rs.getString("MOVDEB")                + "  " +
                         //rs.getString("MOVCRED")               + "  " +
                         //rs.getString("SALDFINDEB")            + "  " +
                         //rs.getString("SALDFINCRED");

//          System.out.println(linha);
        }
        System.out.println("select realizado\n");
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      }

     return intErro;

   } //Fim apurarMovimentoCredito


   //------------------------------ Datas Incial e Final do Periodo -----------------
   public int gravarDatasInicialeFinaldoPeriodo(Connection con, String strDataInicial, String strDataFinal) 
   {
     int intErro = 0;
     conn = con;
     reAtivarConexao(conn);

     String strClassLancamam = "";
     String strClassPlanCont = "";

     String strDataAuxiliar  = "";
     String strDataInicialUS = "";
     String strDataFinalUS   = "";
     String strConsultaSQL   = "";
     String strUpdateSQL     = "";
     String strValorLancam   = "";
     String intProgresso     = "";

     UCalamGeral calamgeral  = new UCalamGeral();
     //-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-
     strDataInicial = strDataInicial.trim();
     strDataFinal   = strDataFinal.trim();

     strDataAuxiliar  = "";
     strDataAuxiliar  = strDataInicial; //Copy(strDataInicial,4,3) + Copy(strDataInicial,1,3) + Copy(strDataInicial,7,4);
     strDataInicialUS = strDataAuxiliar;

     strDataAuxiliar  = "";
     strDataAuxiliar  = strDataFinal; //Copy(strDataFinal,4,3) + Copy(strDataFinal,1,3) + Copy(strDataFinal,7,4);
     strDataFinalUS   = strDataAuxiliar;

     //===========================================================================
     strUpdateSQL = "update PlanoDeContas set "; 
     strUpdateSQL = strUpdateSQL + " datainic = '" +  strDataInicialUS + "' ";
     strUpdateSQL = strUpdateSQL + " , datafin  = '" +  strDataFinalUS   + "' ";

     //DataModule1Basico.SQLConnection1.ExecuteDirect(strUpdateSQL);
     try
     {
       //......................................................
       Statement stm = conn.createStatement();
       int intUpdateCount = stm.executeUpdate(strUpdateSQL); //strConsultaSQL);
       System.out.println(" >>>>>>>>>>> Executou UPDATE PLANODECONTAS >>>>>>>>>>>");
       //.............................................

     }  //Fim Try
     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
       ex.printStackTrace();
     }
     //===========================================================================


     return intErro;

   } //Fim gravarDatasInicialeFinaldoPeriodo

   //---------------------------------------------------------------------------------
   public int     apurarPosMovimentoDebito(Connection con, String strDataInicial, String trDataFinal)
   {
     int intErro = 0;
     return intErro;

   }
   public int     apurarPosMovimentoCredito(Connection con, String strDataInicial, String strDataFinal)
   {
     int intErro = 0;
     return intErro;

   }
   public int     batimentoDosTotais(Connection con)
   {
     int intErro = 0;
     return intErro;

   }

   //----------------------- apurarSaldos ---------------------------------------
   //Transferido para PlanoDeCotnasTableData
/*
   public int apurarSaldos(Connection con)  throws SQLException, ClassNotFoundException
   {
     int intErro = 0;
     conn = con;
     reAtivarConexao(conn);

     PreparedStatement pst = null;

     try
     {

    
       strConsultaSQL = "Select * From PlanoDeContas where tipodeconta = 'A' Order By codigodeclassificacao";
       pst = conn.prepareStatement(strConsultaSQL); 
       ResultSet results = pst.executeQuery();
       results.next();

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


*/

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


     return intErro;

   } //Fim apurarSaldos
*/
   //-----------------------------------
   public String  testarSomas(Connection con)
   {
     String strErro = "";
     return strErro;
   }
   public int     apurarSaldosContasSinteticas(Connection con)
   {
     int intErro = 0;
     return intErro;

   }
   public int     saldarContasSinteticas(Connection con)
   {
     int intErro = 0;
     return intErro;

   }


} //Fim classUPlanoContas

class Acumulado 
{
    int    m_intCodRed      ;
    String m_strNomeDaConta ;
    String m_strCodClassific;
    int    m_intGrau        ;
    double m_dblSaldInicDeb ;
    double m_dblSaldInicCred;
    double m_dblMovDeb      ;
    double m_dblMovCred     ;
    double m_dblSaldFinDeb  ;
    double m_dblSaldFinCred ;

    public Acumulado() {};

    public Acumulado(
      int    intCodRed      ,
      String strNomeDaConta ,
      String strCodClassific,
      int    intGrau        ,
      double dblSaldInicDeb ,
      double dblSaldInicCred,
      double dblMovDeb      ,
      double dblMovCred     ,
      double dblSaldFinDeb  ,
      double dblSaldFinCred )
    { 
      m_intCodRed       = intCodRed      ;
      m_strNomeDaConta  = strNomeDaConta ;
      m_strCodClassific = strCodClassific;
      m_intGrau         = intGrau        ;
      m_dblSaldInicDeb  = dblSaldInicDeb ;
      m_dblSaldInicCred = dblSaldInicCred; 
      m_dblMovDeb       = dblMovDeb      ;
      m_dblMovCred      = dblMovCred     ;
      m_dblSaldFinDeb   = dblSaldFinDeb  ;
      m_dblSaldFinCred  = dblSaldFinCred ;
    }
} //Fim class Acumulado







/* //################### PASCAL ##############################################


function TPlanoContas.BuscarMaiorCodigoReduzido: Integer;
begin

  DataModule1Basico.SQLDataSetPlanCont.Close;
  DataModule1Basico.SQLDataSetPlanCont.CommandText := 'select max(codigoreduzido) from planodecontas';
  DataModule1Basico.SQLDataSetPlanCont.Open;

  BuscarMaiorCodigoReduzido := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('max').AsInteger;

  DataModule1Basico.SQLDataSetPlanCont.Close;
  DataModule1Basico.SQLDataSetPlanCont.CommandText := 'select * from planodecontas';
  DataModule1Basico.SQLDataSetPlanCont.Open;

  PovoarCampos;

end;

function TPlanoContas.ContagemDeRegistros: Integer;
begin
   ContagemDeRegistros := 0;
   ContagemDeRegistros := DataModule1Basico.ClientDataSetPlanCont.RecordCount;
end;



function TPlanoContas.LocalizarCodigoReduzido(
  strCodRed: AnsiString): Boolean;
begin
  if Trim(strCodRed) = '' then
  begin
    LocalizarCodigoReduzido := false;
    exit;
  end;
  Try
    if StrToInt(strCodRed) < 1 then
    begin
      LocalizarCodigoReduzido := false;
      exit;
    end;
  Except
    LocalizarCodigoReduzido := false;
    exit;
  end;

  if DataModule1Basico.ClientDataSetPlanCont.Locate('CodigoReduzido',strCodRed,[loCaseInsensitive]) = true then
  begin
     LocalizarCodigoReduzido := true;
     PovoarCampos;
  end
  else
  begin
     LocalizarCodigoReduzido:= false;
  end;

end;

procedure TPlanoContas.MoverFimTabela;
begin
  DataModule1Basico.ClientDataSetPlanCont.Last;
  PovoarCampos;
end;

procedure TPlanoContas.MoverInicioTabela;
begin
  DataModule1Basico.ClientDataSetPlanCont.First;
  PovoarCampos;
end;

procedure TPlanoContas.MoverRegistroAnteror;
begin
  DataModule1Basico.ClientDataSetPlanCont.Prior;
  if DataModule1Basico.ClientDataSetPlanCont.Bof then
  begin
     DataModule1Basico.ClientDataSetPlanCont.First;
  end;
  PovoarCampos;
end;

procedure TPlanoContas.MoverRegistroSeguinte;
begin
  DataModule1Basico.ClientDataSetPlanCont.Next;
  if DataModule1Basico.ClientDataSetPlanCont.Eof then
  begin
    DataModule1Basico.ClientDataSetPlanCont.Last;
  end;
  PovoarCampos;
end;

procedure TPlanoContas.PovoarCampos;
begin
  FintCodigoReduzido        := DataModule1Basico.ClientDataSetPlanCont.FieldByName('codigoreduzido').AsInteger;
  FansTipoDeConta           := DataModule1Basico.ClientDataSetPlanCont.FieldByName('tipodeconta').AsString;
  FansCodigoDeClassificacao := DataModule1Basico.ClientDataSetPlanCont.FieldByName('codigodeclassificacao').AsString;
  FansNomeDaConta           := DataModule1Basico.ClientDataSetPlanCont.FieldByName('nomedaconta').AsString;
  FdblSaldoIniciacao        := DataModule1Basico.ClientDataSetPlanCont.FieldByName('saldoiniciacao').AsFloat;
  FintGrau                  := DataModule1Basico.ClientDataSetPlanCont.FieldByName('grau').AsInteger;
  FansDataInic              := DataModule1Basico.ClientDataSetPlanCont.FieldByName('datainic').AsString;
  FansDataFin               := DataModule1Basico.ClientDataSetPlanCont.FieldByName('datafin').AsString;
  FcurSaldInicDeb           := DataModule1Basico.ClientDataSetPlanCont.FieldByName('saldinicdeb').AsCurrency;
  FcurSaldInicCred          := DataModule1Basico.ClientDataSetPlanCont.FieldByName('saldiniccred').AsCurrency;
  FcurMovDeb                := DataModule1Basico.ClientDataSetPlanCont.FieldByName('movdeb').AsCurrency;
  FcurMovCred               := DataModule1Basico.ClientDataSetPlanCont.FieldByName('movcred').AsCurrency;
  FcurSaldFinDeb            := DataModule1Basico.ClientDataSetPlanCont.FieldByName('saldfindeb').AsCurrency;
  FcurSaldFinCred           := DataModule1Basico.ClientDataSetPlanCont.FieldByName('saldfincred').AsCurrency;

end;

//-------------------- TextoRepresentaNumeroInteiroPositivo ------------------
function TPlanoContas.TextoRepresentaNumeroInteiroPositivo(
  ansTexto: ansiString): Integer;
var
   ansTextoLocal:  AnsiString;
   intComprimento: Integer;
   intI:           Integer;
begin
   TextoRepresentaNumeroInteiroPositivo := 0;

   ansTextoLocal  := Trim(ansTexto);
   intComprimento := Length(ansTextoLocal);
   if (intComprimento  < 1) then
   begin
      {109 O Texto est� vazio}
      TextoRepresentaNumeroInteiroPositivo := 109;
      exit
   end;
   for intI := 1 to intComprimento do
   begin
     if (ansTextoLocal[intI] = '0') or
        (ansTextoLocal[intI] = '1') or
        (ansTextoLocal[intI] = '2') or
        (ansTextoLocal[intI] = '3') or
        (ansTextoLocal[intI] = '4') or
        (ansTextoLocal[intI] = '5') or
        (ansTextoLocal[intI] = '6') or
        (ansTextoLocal[intI] = '7') or
        (ansTextoLocal[intI] = '8') or
        (ansTextoLocal[intI] = '9') then
       //
     else
     begin
       {110 O Texto n�o representa um numero inteiro positivo}
       TextoRepresentaNumeroInteiroPositivo := 110;
       exit
     end
   end;  //for

end;
//-------------------------------------------------------------
function TPlanoContas.VerificarSeContaEAnalitica: Boolean;
begin
   PovoarCampos;
   if (Trim(ansTipoDeConta) = 'A') or (Trim(ansTipoDeConta) = 'a') then
   begin
     VerificarSeContaEAnalitica := true;
   end
   else
   begin
     VerificarSeContaEAnalitica := false;
   end;
end;

function TPlanoContas.VerificarSeRaizContabilEPar: String;
var                     //(P)ar, (I)mpar, (E)rro;
  ansiChar:  AnsiString;

begin
  PovoarCampos;
  ansiChar := '';
  AnsiChar := Copy(DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoDeClassificacao').AsString,1,1);

  if (AnsiChar = '1') or (AnsiChar = '3') or (AnsiChar = '5') or (AnsiChar = '7') or (AnsiChar = '9') then
  begin
    VerificarSeRaizContabilEPar := 'I';
  end
  else
  begin
       if  (AnsiChar = '2') or (AnsiChar = '4') or (AnsiChar = '6') or (AnsiChar = '8')  then
       begin
         VerificarSeRaizContabilEPar := 'P';
       end
       else        //erro
       begin
         VerificarSeRaizContabilEPar := 'E';
       end;
  end;

end;

function TPlanoContas.VerSeTabelaVazia: Boolean;
var
   strLinhasSql: AnsiString;
begin
   strLinhasSql := 'select * from planodecontas order by codigoreduzido';

   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := strLinhasSql;
   DataModule1Basico.SQLDataSetPlanCont.Open;

   DataModule1Basico.ClientDataSetPlanCont.Close;
   DataModule1Basico.ClientDataSetPlanCont.Open;


   if DataModule1Basico.ClientDataSetPlanCont.Bof = true and
      DataModule1Basico.ClientDataSetPlanCont.Eof = true then
      begin
         VerSeTabelaVazia := true;
      end
      else
      begin
         VerSeTabelaVazia := false;
      end;
end;

//---------------------------------- TextoDeErro-------------------------------
function TPlanoContas.TextoDeErro(intCodErro: Integer): AnsiString;
begin

    case intCodErro of
        0: TextoDeErro := '0 Resultado Esperado';
      100: TextoDeErro := '100 Codigo do Hist�rico n�o encontrado com locate';
      101: TextoDeErro := '101 O Texto do Historico esta vazio';
      102: TextoDeErro := '102 Nao ha texto SQL a executar - Digite o que vai pesquisar';
      103: TextoDeErro := '103 A tabela de Historicos esta vazia';
      104: TextoDeErro := '104 A tabela de Historicos NAO esta vazia';
      105: TextoDeErro := '105 O arquivo Historic.txt anterior foi excluido';
      106: TextoDeErro := '106 O C�digo do Hist�rico � sempre maior do que 0 (zero)';
      107: TextoDeErro := '107 O C�digo tem que ser um n�mero inteiro maior do que zero';
      108: TextoDeErro := '108 Codigo do Historico n�o encontrado com Lookup';
      109: TextoDeErro := '109 O Texto est� vazio';
      110: TextoDeErro := '110 O Texto n�o representa um numero inteiro positivo';
      111: TextoDeErro := '111 Erro ao aplicar Apply Updates';

      200: TextoDeErro := '200 Codigo Reduzido N�O encontrado';
      201: TextoDeErro := '201 O C�digo Reduzido � sempre maior do que 0 (zero)';
      202: TextoDeErro := '202 O C�digo Reduzido n�o pode ser menor do que zero';
      203: TextoDeErro := '203 O C�digo Reduzido tem que ser um n�mero inteiro maior do que zero';
      204: TextoDeErro := '204 C�digo Cont�bil N�O encontrado';
      205: TextoDeErro := '205 Apenas n�meros s�o permitidos para pesquisar o c�digo reduzido de uma conta';
      216: TextoDeErro := '216 A Conta que se pretende excluir tem Conta subordinada';


    end;
end;

//------------------------- LocalizarCodigoHistorico com Locate-----------------
function TPlanoContas.LocalizarCodReduzido(intCodRed: Integer): Integer;

begin
  if intCodRed = 0 then
  begin
    {201 O C�digo Reduzido � sempre maior do que 0 (zero)}
    LocalizarCodReduzido := 201;
    exit;
  end;
  Try
    if intCodRed < 0 then
    begin
      {202 O C�digo Reduzido n�o pode ser menor do que zero}
      LocalizarCodReduzido := 202;
      exit;
    end;
  Except
    {203 O C�digo Reduzido tem que ser um n�mero inteiro maior do que zero}
    LocalizarCodReduzido := 203;
    exit;
  end;

  if DataModule1Basico.ClientDataSetPlanCont.Locate('CodigoReduzido',IntToStr(intCodRed),[loCaseInsensitive]) = true then
  begin
     LocalizarCodReduzido := 0;
     PovoarCampos;
  end
  else
  begin
     {200 Codigo Reduzido N�O encontrado}
     LocalizarCodReduzido:= 200;
  end;

end;

//----------------------------------- Localizar Codigo Contabil ----------------
function TPlanoContas.LocalizarCodContabil(
  ansCodContabil: AnsiString): Integer;
begin
  ansCodContabil := Trim(ansCodContabil);
  if DataModule1Basico.ClientDataSetPlanCont.Locate('CodigoDeClassificacao',ansCodContabil,[loCaseInsensitive]) = true then
  begin
     LocalizarCodContabil := 0;
     PovoarCampos;
  end
  else
  begin
     {'204 C�digo Cont�bil N�O encontrado';}
     LocalizarCodContabil:= 204;
  end;

end;

//-------------------------- Determinar Codigo Contabil Pai --------------------
function TPlanoContas.DeterminarCodContabilPai(
  ansCodContabil: AnsiString): AnsiString;
var
  ansCodigoContabil:     AnsiString;
  intPosicaoUltimoPonto: Integer;
  intI:                  Integer;
  ansChar:               AnsiString;


begin
  ansCodigoContabil     := ''; ansChar := '';
  intPosicaoUltimoPonto := 0;
  intI                  := 0;

  ansCodContabil := Trim(ansCodContabil);

  if (Trim(ansCodContabil) = '0') or
     (Trim(ansCodContabil) = '1') or
     (Trim(ansCodContabil) = '2') or
     (Trim(ansCodContabil) = '3') or
     (Trim(ansCodContabil) = '4') or
     (Trim(ansCodContabil) = '5') or
     (Trim(ansCodContabil) = '6') or
     (Trim(ansCodContabil) = '7') or
     (Trim(ansCodContabil) = '8') or
     (Trim(ansCodContabil) = '9') then
  begin
      // C�digo Raiz, n�o tem pai
      DeterminarCodContabilPai := ansCodContabil; //'R';
  end
  else
  begin  // Codigo Pai
      // Posi�ao do �ltimo ponto
      for intI := 1 to Length(ansCodContabil) do
      begin
        ansChar := Copy(ansCodContabil,intI,1);
        if ansChar = '.' then
          intPosicaoUltimoPonto := intI;
      end;
      // Texto at� antes do �ltimo ponto
      ansCodigoContabil := Copy(ansCodContabil,1,intPosicaoUltimoPonto - 1);
      DeterminarCodContabilPai := ansCodigoContabil;
  end;


end;

//---------------------- CancelarUpdates----------------------------------------
procedure TPlanoContas.CancelarUpdates;
begin
  DataModule1Basico.ClientDataSetPlanCont.CancelUpdates;
end;

//--------------------------- EditarRegistroExistente --------------------------
procedure TPlanoContas.EditarRegistroExistente;
begin
  DataModule1Basico.ClientDataSetPlanCont.Edit;
end;
//-------------------------- Editar Registro Existente Aplicar -----------------
function TPlanoContas.EditarRegistroExistenteAplicar(
  PintCodigoReduzido: Integer;
  PansTipoDeConta,
  PansCodigoDeClassificacao,
  PansNomeDaConta: AnsiString): Integer;
var
  intGrauCalculado: Integer;

  strCodigoReduzido:        AnsiString;
  strTipoDeConta:           AnsiString;
  strCodigoDeClassificacao: AnsiString;
  strNomeDaConta:           AnsiString;
  strSaldoIniciacao:        AnsiString;
  strGrau:                  AnsiString;
  strDataInic:              AnsiString;
  strDataFin:               AnsiString;
  strSaldInicDeb:           AnsiString;
  strSaldInicCred:          AnsiString;
  strMovDeb:                AnsiString;
  strMovCred:               AnsiString;
  strSaldFinDeb:            AnsiString;
  strSaldFinCred:           AnsiString;
  intGrau:                  Integer;
  strSQL:                   AnsiString;
  strDataAmericana:         AnsiString;

  CalamGeral:               TCalamGeral;

begin
  intGrauCalculado := 0;
  intGrauCalculado := DeterminarOGrauDaConta(PansCodigoDeClassificacao);

  intCodigoReduzido        := PintCodigoReduzido;
  ansTipoDeConta           := Trim(PansTipoDeConta);
  ansCodigoDeClassificacao := Trim(PansCodigoDeClassificacao);
  ansNomeDaConta           := Trim(PansNomeDaConta);
  dblSaldoIniciacao        := 0; //PdblSaldoIniciacao;
  intGrau                  := intGrauCalculado; //DeterminarOGrauDaConta(PansCodigoDeClassificacao);//PintGrau;       //<==
  ansDataInic              := DateToStr(Date);//PansDataInic;   //<==
  ansDataFin               := DateToStr(Date);//PansDataFin;    //<==
  curSaldInicDeb           := 0; //PcurSaldInicDeb;
  curSaldInicCred          := 0; //PcurSaldInicCred;
  curMovDeb                := 0; //PcurMovDeb;
  curMovCred               := 0; //PcurMovCred;
  curSaldFinDeb            := 0; //PcurSaldFinDeb;
  curSaldFinCred           := 0; //PcurSaldFinCred;

  DataModule1Basico.ClientDataSetPlanCont.Edit;

  DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoReduzido').AsInteger       :=  FintCodigoReduzido;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('TipoDeConta').AsString           :=  FansTipoDeConta;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoDeClassificacao').AsString :=  FansCodigoDeClassificacao;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('NomeDaConta').AsString           :=  FansNomeDaConta;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldoIniciacao').AsFloat         :=  FdblSaldoIniciacao;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('Grau').AsInteger                 :=  intGrauCalculado; //FintGrau;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('DataInic').AsString              :=  FansDataInic;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('DataFin').AsString               :=  FansDataFin;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldInicDeb').AsCurrency         :=  FcurSaldInicDeb;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldInicCred').AsCurrency        :=  FcurSaldInicCred;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('MovDeb').AsCurrency              :=  FcurMovDeb;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('MovCred').AsCurrency             :=  FcurMovCred;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldFinDeb').AsCurrency          :=  FcurSaldFinDeb;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldFinCred').AsCurrency         :=  FcurSaldFinCred;

  DataModule1Basico.ClientDataSetPlanCont.Post;

   //================= Usando SQL ==============================================
   strCodigoReduzido        := DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoReduzido').asString;
   strTipoDeConta           := DataModule1Basico.ClientDataSetPlanCont.FieldByName('TipoDeConta').AsString;
   strCodigoDeClassificacao := DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoDeClassificacao').AsString;
   strNomeDaConta           := DataModule1Basico.ClientDataSetPlanCont.FieldByName('NomeDaConta').AsString;
   strSaldoIniciacao        := DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldoIniciacao').AsString;
   strGrau                  := DataModule1Basico.ClientDataSetPlanCont.FieldByName('Grau').AsString;
   strDataInic              := DataModule1Basico.ClientDataSetPlanCont.FieldByName('DataInic').AsString;
   strDataFin               := DataModule1Basico.ClientDataSetPlanCont.FieldByName('DataFin').AsString;
   strSaldInicDeb           := DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldInicDeb').AsString;
   strSaldInicCred          := DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldInicCred').AsString;
   strMovDeb                := DataModule1Basico.ClientDataSetPlanCont.FieldByName('MovDeb').AsString;
   strMovCred               := DataModule1Basico.ClientDataSetPlanCont.FieldByName('MovCred').AsString;
   strSaldFinDeb            := DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldFinDeb').AsString;
   strSaldFinCred           := DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldFinCred').AsString;

   DataModule1Basico.ClientDataSetPlanCont.CancelUpdates;
   //------------------------------------------------------

   CalamGeral := TCalamGeral.Create;

   strDataAmericana := '';
   strDataAmericana := CalamGeral.ConverterStringParaDataAmericana(strDataInic);
   strDataInic      := strDataAmericana;
   strDataAmericana := '';
   strDataAmericana := CalamGeral.ConverterStringParaDataAmericana(strDataFin);
   strDataFin       := strDataAmericana;

   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   strSQL := '';
   strSQL := strSQL + ' UPDATE PLANODECONTAS SET';
   //strSQL := strSQL + ' CodigoReduzido        = strCodigoReduzido, ' ;
   strSQL := strSQL + ' TipoDeConta           = ' + QuotedStr(strTipoDeConta)           + ', ' ;
   strSQL := strSQL + ' CodigoDeClassificacao = ' + QuotedStr(strCodigoDeClassificacao) + ', ' ;
   strSQL := strSQL + ' NomeDaConta           = ' + QuotedStr(strNomeDaConta)           + ', ' ;
   strSQL := strSQL + ' SaldoIniciacao        = ' + strSaldoIniciacao                   + ', ' ;
   strSQL := strSQL + ' Grau                  = ' + strGrau                             + ', ' ;
   strSQL := strSQL + ' DataInic              = ' + QuotedStr(strDataInic)              + ', ' ;
   strSQL := strSQL + ' DataFin               = ' + QuotedStr(strDataFin)               + ', ' ;
   strSQL := strSQL + ' SaldInicDeb           = ' + strSaldInicDeb                      + ', ' ;
   strSQL := strSQL + ' SaldInicCred          = ' + strSaldInicCred                     + ', ' ;
   strSQL := strSQL + ' MovDeb                = ' + strMovDeb                           + ', ' ;
   strSQL := strSQL + ' MovCred               = ' + strMovCred                          + ', ' ;
   strSQL := strSQL + ' SaldFinDeb            = ' + strSaldFinDeb                       + ', ' ;
   strSQL := strSQL + ' SaldFinCred           = ' + strSaldFinCred  ;
   strSQL := strSQL + ' WHERE CodigoReduzido  = ' + strCodigoReduzido ;

(* strSQL := strSQL + ' VALUES ( '                 ;
   strSQL := strSQL +  strCodigoReduzido                    + ', ' ;
   strSQL := strSQL +  QuotedStr(strTipoDeConta)            + ', ' ;
   strSQL := strSQL +  QuotedStr(strCodigoDeClassificacao)  + ', ' ;
   strSQL := strSQL +  QuotedStr(strNomeDaConta)            + ', ' ;
   strSQL := strSQL +  strSaldoIniciacao                    + ' ,' ;
   strSQL := strSQL +  strGrau                              + ', ' ;
   strSQL := strSQL +  QuotedStr(strDataInic)               + ', ' ;
   strSQL := strSQL +  QuotedStr(strDataFin)                + ', ' ;
   strSQL := strSQL +  strSaldInicDeb                       + ', ' ;
   strSQL := strSQL +  strSaldInicCred                      + ', ' ;
   strSQL := strSQL +  strMovDeb                            + ', ' ;
   strSQL := strSQL +  strMovCred                           + ', ' ;
   strSQL := strSQL +  strSaldFinDeb                        + ', ' ;
   strSQL := strSQL +  strSaldFinCred;//                       + ' '  ;
*)
   DataModule1Basico.SQLDataSetPlanCont.CommandText := strSQL;
   DataModule1Basico.SQLDataSetPlanCont.ExecSQL;
   //------------------------------------------

   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := 'SELECT * FROM PLANODECONTAS ORDER BY CODIGOREDUZIDO';
   DataModule1Basico.SQLDataSetPlanCont.Open;

   DataModule1Basico.ClientDataSetPlanCont.Close;
   DataModule1Basico.ClientDataSetPlanCont.Open;

  //============================================================================

  PovoarCampos;

  EditarRegistroExistenteAplicar := 0;

  //if (DataModule1Basico.ClientDataSetPlanCont.ApplyUpdates(0)  > 0 ) then
  //begin
  //   {111 Erro ao aplicar Apply Updates}
  //   EditarRegistroExistenteAplicar := 111;
  //   exit;
  //end;


end;


//----------------------------- Excluir Registro -------------------------------
procedure TPlanoContas.ExcluirRegistro;
begin
  DataModule1Basico.ClientDataSetPlanCont.Delete;
end;

//------------------------- GravarRegistro -------------------------------------
procedure TPlanoContas.GravarRegistro;
begin
  DataModule1Basico.ClientDataSetPlanCont.Post;
end;

//--------------------------- IncluirRegistroNovo ------------------------------
procedure TPlanoContas.IncluirRegistroNovo;
begin
  DataModule1Basico.ClientDataSetPlanCont.Insert; //.Append;
end;
//------------------------ Incluir Registro Novo Aplicar -----------------------
function TPlanoContas.IncluirRegistroNovoAplicar(
             PintCodigoReduzido:        Integer;         //Integer
             PansTipoDeConta:           AnsiString;      //Char(1)
             PansCodigoDeClassificacao: AnsiString;      //Char(20)
             PansNomeDaConta:           AnsiString) : Integer;

var

  strCodigoReduzido:        AnsiString;
  strTipoDeConta:           AnsiString;
  strCodigoDeClassificacao: AnsiString;
  strNomeDaConta:           AnsiString;
  strSaldoIniciacao:        AnsiString;
  strGrau:                  AnsiString;
  strDataInic:              AnsiString;
  strDataFin:               AnsiString;
  strSaldInicDeb:           AnsiString;
  strSaldInicCred:          AnsiString;
  strMovDeb:                AnsiString;
  strMovCred:               AnsiString;
  strSaldFinDeb:            AnsiString;
  strSaldFinCred:           AnsiString;
  intGrau:                  Integer;
  strSQL:                   AnsiString;

  CalamGeral:               TCalamGeral;
  strDataAmericana:         AnsiString;
  intGrauCalculado:         Integer;

  //ansTipoDeConta:           AnsiString;
  //ansCodigoReduzido:        AnsiString;
  //ansCodigoDeClassificacao: AnsiString;
  //ansNomeDaConta:           AnsiString;

begin
             (*
             PintCodigoReduzido:        Integer;         //Integer
             PansTipoDeConta:           AnsiString;      //Char(1)
             PansCodigoDeClassificacao: AnsiString;      //Char(20)
             PansNomeDaConta:           AnsiString);      //Char(40)
             PdblSaldoIniciacao:        Real;            //Numeric(12,2)  flag
             PintGrau:                  Integer;         //SmallInt
             PansDataInic:              AnsiString;      //Date
             PansDataFin:               AnsiString;      //Date
             PcurSaldInicDeb:           Currency;        //Numeric(12,2)
             PcurSaldInicCred:          Currency;        //Numeric(12,2)
             PcurMovDeb:                Currency;        //Numeric(12,2)
             PcurMovCred:               Currency;        //Numeric(12,2)
             PcurSaldFinDeb:            Currency;        //Numeric(12,2)
             PcurSaldFinCred:           Currency);        //Numeric(12,2)
             *)

  intGrauCalculado := 0;
  intGrauCalculado := DeterminarOGrauDaConta(PansCodigoDeClassificacao);

  intCodigoReduzido        := PintCodigoReduzido;
  ansTipoDeConta           := Trim(PansTipoDeConta);
  ansCodigoDeClassificacao := Trim(PansCodigoDeClassificacao);
  ansNomeDaConta           := Trim(PansNomeDaConta);
  dblSaldoIniciacao        := 0; //PdblSaldoIniciacao;
  intGrau                  := intGrauCalculado; //DeterminarOGrauDaConta(PansCodigoDeClassificacao);//PintGrau;       //<==
  ansDataInic              := DateToStr(Date);//PansDataInic;   //<==
  ansDataFin               := DateToStr(Date);//PansDataFin;    //<==
  curSaldInicDeb           := 0; //PcurSaldInicDeb;
  curSaldInicCred          := 0; //PcurSaldInicCred;
  curMovDeb                := 0; //PcurMovDeb;
  curMovCred               := 0; //PcurMovCred;
  curSaldFinDeb            := 0; //PcurSaldFinDeb;
  curSaldFinCred           := 0; //PcurSaldFinCred;

  //PovoarCampos;                //odddo

  DataModule1Basico.ClientDataSetPlanCont.Insert; //.Insert;  .Append;

  DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoReduzido').AsInteger       :=  FintCodigoReduzido;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('TipoDeConta').AsString           :=  FansTipoDeConta;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoDeClassificacao').AsString :=  FansCodigoDeClassificacao;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('NomeDaConta').AsString           :=  FansNomeDaConta;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldoIniciacao').AsFloat         :=  FdblSaldoIniciacao;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('Grau').AsInteger                 :=  intGrauCalculado; //FintGrau;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('DataInic').AsString              :=  FansDataInic;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('DataFin').AsString               :=  FansDataFin;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldInicDeb').AsCurrency         :=  FcurSaldInicDeb;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldInicCred').AsCurrency        :=  FcurSaldInicCred;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('MovDeb').AsCurrency              :=  FcurMovDeb;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('MovCred').AsCurrency             :=  FcurMovCred;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldFinDeb').AsCurrency          :=  fcurSaldFinDeb;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldFinCred').AsCurrency         :=  FcurSaldFinCred;

  DataModule1Basico.ClientDataSetPlanCont.Post;

  //================= Usando SQL ==============================================
   strCodigoReduzido        := DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoReduzido').asString;
   strTipoDeConta           := DataModule1Basico.ClientDataSetPlanCont.FieldByName('TipoDeConta').AsString;
   strCodigoDeClassificacao := DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoDeClassificacao').AsString;
   strNomeDaConta           := DataModule1Basico.ClientDataSetPlanCont.FieldByName('NomeDaConta').AsString;
   strSaldoIniciacao        := DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldoIniciacao').AsString;
   strGrau                  := DataModule1Basico.ClientDataSetPlanCont.FieldByName('Grau').AsString;
   strDataInic              := DataModule1Basico.ClientDataSetPlanCont.FieldByName('DataInic').AsString;
   strDataFin               := DataModule1Basico.ClientDataSetPlanCont.FieldByName('DataFin').AsString;
   strSaldInicDeb           := DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldInicDeb').AsString;
   strSaldInicCred          := DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldInicCred').AsString;
   strMovDeb                := DataModule1Basico.ClientDataSetPlanCont.FieldByName('MovDeb').AsString;
   strMovCred               := DataModule1Basico.ClientDataSetPlanCont.FieldByName('MovCred').AsString;
   strSaldFinDeb            := DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldFinDeb').AsString;
   strSaldFinCred           := DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldFinCred').AsString;

   DataModule1Basico.ClientDataSetPlanCont.CancelUpdates;
   //------------------------------------------------------

   CalamGeral := TCalamGeral.Create;

   strDataAmericana := '';
   strDataAmericana := CalamGeral.ConverterStringParaDataAmericana(strDataInic);
   strDataInic      := strDataAmericana;
   strDataAmericana := '';
   strDataAmericana := CalamGeral.ConverterStringParaDataAmericana(strDataFin);
   strDataFin       := strDataAmericana;

   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   strSQL := '';
   strSQL := strSQL + ' INSERT INTO PLANODECONTAS (';
   strSQL := strSQL + ' CodigoReduzido, '          ;
   strSQL := strSQL + ' TipoDeConta, '             ;
   strSQL := strSQL + ' CodigoDeClassificacao, '   ;
   strSQL := strSQL + ' NomeDaConta, '             ;
   strSQL := strSQL + ' SaldoIniciacao, '          ;
   strSQL := strSQL + ' Grau, '                    ;
   strSQL := strSQL + ' DataInic, '                ;
   strSQL := strSQL + ' DataFin, '                 ;
   strSQL := strSQL + ' SaldInicDeb, '             ;
   strSQL := strSQL + ' SaldInicCred, '            ;
   strSQL := strSQL + ' MovDeb, '                  ;
   strSQL := strSQL + ' MovCred, '                 ;
   strSQL := strSQL + ' SaldFinDeb, '              ;
   strSQL := strSQL + ' SaldFinCred) '             ;
   strSQL := strSQL + ' VALUES ( '                 ;
   strSQL := strSQL +  strCodigoReduzido                    + ', ' ;
   strSQL := strSQL +  QuotedStr(strTipoDeConta)            + ', ' ;
   strSQL := strSQL +  QuotedStr(strCodigoDeClassificacao)  + ', ' ;
   strSQL := strSQL +  QuotedStr(strNomeDaConta)            + ', ' ;
   strSQL := strSQL +  strSaldoIniciacao                    + ' ,' ;
   strSQL := strSQL +  strGrau                              + ', ' ;
   strSQL := strSQL +  QuotedStr(strDataInic)               + ', ' ;
   strSQL := strSQL +  QuotedStr(strDataFin)                + ', ' ;
   strSQL := strSQL +  strSaldInicDeb                       + ', ' ;
   strSQL := strSQL +  strSaldInicCred                      + ', ' ;
   strSQL := strSQL +  strMovDeb                            + ', ' ;
   strSQL := strSQL +  strMovCred                           + ', ' ;
   strSQL := strSQL +  strSaldFinDeb                        + ', ' ;
   strSQL := strSQL +  strSaldFinCred                       + ')'  ;

   DataModule1Basico.SQLDataSetPlanCont.CommandText := strSQL;
   DataModule1Basico.SQLDataSetPlanCont.ExecSQL;
   //------------------------------------------

   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := 'SELECT * FROM PLANODECONTAS ORDER BY CODIGOREDUZIDO';
   DataModule1Basico.SQLDataSetPlanCont.Open;

   DataModule1Basico.ClientDataSetPlanCont.Close;
   DataModule1Basico.ClientDataSetPlanCont.Open;

  //============================================================================
  PovoarCampos;

  IncluirRegistroNovoAplicar := 0;

  //if (DataModule1Basico.ClientDataSetPlanCont.ApplyUpdates(0)  > 0 ) then
  //begin
  //   {111 Erro ao aplicar Apply Updates}
  //   IncluirRegistroNovoAplicar := 111;
  //   exit;
  //end;


end;

//------------------------------------------------------------------------------
procedure TPlanoContas.PreencherRegistro(            //
             PintCodigoReduzido:        Integer;         //Integer
             PansTipoDeConta:           AnsiString;      //Char(1)
             PansCodigoDeClassificacao: AnsiString;      //Char(20)
             PansNomeDaConta:           AnsiString);      //Char(40)
            {
             PdblSaldoIniciacao:        Real;            //Numeric(12,2)  flag
             PintGrau:                  Integer;         //SmallInt
             PansDataInic:              AnsiString;      //Date
             PansDataFin:               AnsiString;      //Date
             PcurSaldInicDeb:           Currency;        //Numeric(12,2)
             PcurSaldInicCred:          Currency;        //Numeric(12,2)
             PcurMovDeb:                Currency;        //Numeric(12,2)
             PcurMovCred:               Currency;        //Numeric(12,2)
             PcurSaldFinDeb:            Currency;        //Numeric(12,2)
             PcurSaldFinCred:           Currency); }       //Numeric(12,2)
begin

  intCodigoReduzido        := PintCodigoReduzido;
  ansTipoDeConta           := Trim(PansTipoDeConta);
  ansCodigoDeClassificacao := Trim(PansCodigoDeClassificacao);
  ansNomeDaConta           := Trim(PansNomeDaConta);
  dblSaldoIniciacao        := 0; //PdblSaldoIniciacao;
  intGrau                  := DeterminarOGrauDaConta(PansCodigoDeClassificacao);//PintGrau;       //<==
  ansDataInic              := DateToStr(Date);//PansDataInic;   //<==
  ansDataFin               := DateToStr(Date);//PansDataFin;    //<==
  curSaldInicDeb           := 0; //PcurSaldInicDeb;
  curSaldInicCred          := 0; //PcurSaldInicCred;
  curMovDeb                := 0; //PcurMovDeb;
  curMovCred               := 0; //PcurMovCred;
  curSaldFinDeb            := 0; //PcurSaldFinDeb;
  curSaldFinCred           := 0; //PcurSaldFinCred;

  DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoReduzido').AsInteger       :=  FintCodigoReduzido;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('TipoDeConta').AsString           :=  FansTipoDeConta;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoDeClassificacao').AsString :=  FansCodigoDeClassificacao;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('NomeDaConta').AsString           :=  FansNomeDaConta;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldoIniciacao').AsFloat         :=  FdblSaldoIniciacao;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('Grau').AsInteger                 :=  FintGrau;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('DataInic').AsString              :=  FansDataInic;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('DataFin').AsString            :=  FansDataFin;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldInicDeb').AsCurrency         :=  FcurSaldInicDeb;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldInicCred').AsCurrency        :=  FcurSaldInicCred;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('MovDeb').AsCurrency              :=  FcurMovDeb;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('MovCred').AsCurrency             :=  FcurMovCred;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldFinDeb').AsCurrency          :=  FcurSaldFinDeb;
  DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldFinCred').AsCurrency      :=  FcurSaldFinCred;

end;

//-----------------------------------------------------------------
procedure TPlanoContas.RefrescarDataSetProvider;
begin
  //DataModule1Basico.ClientDataSetPlanCont.Close;
  //DataModule1Basico.ClientDataSetPlanCont.CommandText := 'select * from planodecontas';
  //DataModule1Basico.ClientDataSetPlanCont.Open;

  DataModule1Basico.SQLDataSetPlanCont.Close;
  DataModule1Basico.SQLDataSetPlanCont.CommandText := 'select * from planodecontas';
  DataModule1Basico.SQLDataSetPlanCont.Open;

  DataModule1Basico.ClientDataSetPlanCont.Refresh;

end;

procedure TPlanoContas.ReverterRegistro;
begin
  DataModule1Basico.ClientDataSetPlanCont.RevertRecord;
end;


function TPlanoContas.DeterminarOGrauDaConta(
  ansCodContabil: AnsiString): Integer;
var
  intI:            Integer;
  ansChar:         AnsiString;
  intContaPontos:  Integer;
  ansiCodContabil: AnsiString;
begin
  ansiCodContabil := Trim(ansCodContabil);
  intContaPontos  := 0;

  for intI := 1 to Length(ansiCodContabil) do
  begin
     ansChar := Copy(ansiCodContabil,intI,1);
     if ansChar = '.' then
     begin
       intContaPontos := intContaPontos + 1;
    end;
  end;

  DeterminarOGrauDaConta := intContaPontos + 1;
end;

function TPlanoContas.AplicarAtualizacao: Integer;
begin
     AplicarAtualizacao := 0;

   if (DataModule1Basico.ClientDataSetPlanCont.ApplyUpdates(0)  > 0 ) then
   begin
     {111 Erro ao aplicar Apply Updates}
     AplicarAtualizacao := 111;
     exit;
   end;

end;


procedure TPlanoContas.OrdenarPorCodigoContabil;
begin
  DataModule1Basico.SQLDataSetPlanCont.Active := false;

  DataModule1Basico.SQLDataSetPlanCont.CommandText := 'Select * From PlanoDeContas Order By codigodeclassificacao';
  DataModule1Basico.SQLDataSetPlanCont.Active := true;

  DataModule1Basico.ClientDataSetPlanCont.Active := false;
  DataModule1Basico.ClientDataSetPlanCont.Active := true;

end;

procedure TPlanoContas.OrdenarPorOrdemAlfabetica;
begin
  DataModule1Basico.SQLDataSetPlanCont.Active := false;

  DataModule1Basico.SQLDataSetPlanCont.CommandText := 'Select * From PlanoDeContas Order By nomedaconta';
  DataModule1Basico.SQLDataSetPlanCont.Active := true;

  DataModule1Basico.ClientDataSetPlanCont.Active := false;
  DataModule1Basico.ClientDataSetPlanCont.Active := true;

end;

procedure TPlanoContas.OrdenarPorCodigoReduzido;
begin
  DataModule1Basico.SQLDataSetPlanCont.Active := false;
  DataModule1Basico.SQLDataSetPlanCont.CommandText := 'Select * From PlanoDeContas Order By codigoreduzido';
  DataModule1Basico.SQLDataSetPlanCont.Active := true;

  DataModule1Basico.ClientDataSetPlanCont.Active := false;
  DataModule1Basico.ClientDataSetPlanCont.Active := true;
end;

function TPlanoContas.PesquisarNoNomeDaConta(
  PansNomeDaConta: AnsiString): Integer;
var
  strTextoPrincipal: AnsiString;
begin
  strTextoPrincipal := 'select * from planodecontas where upper(nomedaconta) like upper(''%' ;
  strTextoPrincipal := strTextoPrincipal + PansNomeDaConta + '%'')' ;

  DataModule1Basico.SQLDataSetPlanCont.Active := false;
  DataModule1Basico.SQLDataSetPlanCont.CommandText := strTextoPrincipal; //'Select * From PlanoDeContas Order By codigodeclassificacao';
  DataModule1Basico.SQLDataSetPlanCont.Active := true;
  DataModule1Basico.ClientDataSetPlanCont.Active := false;
  DataModule1Basico.ClientDataSetPlanCont.Active := true;

  PesquisarNoNomeDaConta := 0;
end;

function TPlanoContas.PesquisarCodigoReduzido(
  PansCodReduzido: AnsiString): Integer;
var
  ansNumero:         AnsiString;
  strTextoPrincipal: AnsiString;
  intI:              Integer;
  ansChar:           AnsiString;

begin
  PesquisarCodigoReduzido := 0;
  ansNumero := Trim(PansCodReduzido);
      for intI := 1 to Length(ansNumero) do
      begin
         ansChar := Copy(ansNumero,intI,1);
         if (ansChar = '0') or
            (ansChar = '1') or
            (ansChar = '2') or
            (ansChar = '3') or
            (ansChar = '4') or
            (ansChar = '5') or
            (ansChar = '6') or
            (ansChar = '7') or
            (ansChar = '8') or
            (ansChar = '9') then
          else
          begin
             {'205 Apenas n�meros s�o permitidos para pesquisar o c�digo reduzido de uma conta'}
             PesquisarCodigoReduzido := 205;
             //ShowMessage('Apenas n�meros s�o permitidos para pesquisar o c�digo reduzido de uma conta');
             Exit;
          end;
      end;
      //.....................................................

      strTextoPrincipal := 'select * from planodecontas where codigoreduzido = ';
      strTextoPrincipal := strTextoPrincipal + ansNumero; //  + '%''';

      DataModule1Basico.SQLDataSetPlanCont.Active      := false;
      DataModule1Basico.SQLDataSetPlanCont.CommandText := strTextoPrincipal; //'Select * From PlanoDeContas Order By codigodeclassificacao';
      DataModule1Basico.SQLDataSetPlanCont.Active      := true;
      DataModule1Basico.ClientDataSetPlanCont.Active   := false;
      DataModule1Basico.ClientDataSetPlanCont.Active   := true;

end;

function TPlanoContas.PesquirCodigoContabil(
  PasnCodigoContabil: AnsiString): Integer;
var
  strTextoPrincipal: AnsiString;

begin
  PesquirCodigoContabil := 0;
  strTextoPrincipal := 'select * from planodecontas where codigodeclassificacao like ''';    //''%' ;
  strTextoPrincipal := strTextoPrincipal + PasnCodigoContabil + '%''' ;

  DataModule1Basico.SQLDataSetPlanCont.Active := false;
  DataModule1Basico.SQLDataSetPlanCont.CommandText := strTextoPrincipal; //'Select * From PlanoDeContas Order By codigodeclassificacao';
  DataModule1Basico.SQLDataSetPlanCont.Active := true;
  DataModule1Basico.ClientDataSetPlanCont.Active := false;
  DataModule1Basico.ClientDataSetPlanCont.Active := true;
end;

function TPlanoContas.ExportarPlanoDeContas: Integer;
var
   intContagemDeCampos: Integer;
   intI:                Integer;
   ansArquivExport:     AnsiString;
   ArquivoTexto:        TextFile;

begin
   ExportarPlanoDeContas := 0;
   ansArquivExport := '';

   AssignFile(ArquivoTexto,'PlanCont.txt');

   Rewrite(ArquivoTexto);

   //...................................
   DataModule1Basico.SQLDataSetPlanCont.Active := false;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := 'Select * From PlanoDeContas Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetPlanCont.Active := true;

   if DataModule1Basico.SQLDataSetPlanCont.IsEmpty = true then //.RecordCount = 0 then
   begin
      ExportarPlanoDeContas := 206; // A tabela PlanoDeContas est� vazia'
      Exit;
   end;

   intContagemDeCampos := DataModule1Basico.SQLDataSetPlanCont.FieldCount;

   DataModule1Basico.SQLDataSetPlanCont.First;
   while DataModule1Basico.SQLDataSetPlanCont.Eof = false do
   begin
     //-------------------------------------------------------
     ansArquivExport := '"';
     for intI := 0 to 4 do //intContagemDeCampos - 1 do
     begin
       if DataModule1Basico.SQLDataSetPlanCont.Fields[intI].IsNull = true then
       begin
          ansArquivExport := ansArquivExport + ' ';
       end
       else
       begin
          ansArquivExport := ansArquivExport + Trim(DataModule1Basico.SQLDataSetPlanCont.Fields[intI].AsString);// + '^';
       end;
       if intI < 4 then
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
     DataModule1Basico.SQLDataSetPlanCont.Next;
   end;
   CloseFile(ArquivoTexto);
end;

function TPlanoContas.ApurarMovimentoCredito(strDataInicial,
  strDataFinal: AnsiString): Integer;
var
   strClassLancamam:  AnsiString;
   strClassPlanCont:  AnsiString;

   strDataAuxiliar:   AnsiString;
   strDataInicialUS:  AnsiString;
   strDataFinalUS:    AnsiString;
   strConsultaSQL:    AnsiString;
   strUpdateSQL:      AnsiString;
   strValorLancam:    AnsiString;
   intProgresso:      Integer;
   CalamGeral:        TCalamGeral;


label lblComeco;

begin
  ApurarMovimentoCredito := 0;
  //-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-
   strDataInicial := Trim(strDataInicial);
   strDataFinal   := Trim(strDataFinal);

   strDataAuxiliar := '';
   strDataAuxiliar := Copy(strDataInicial,4,3) + Copy(strDataInicial,1,3) + Copy(strDataInicial,7,4);
   strDataInicialUS  := strDataAuxiliar;

   strDataAuxiliar := '';
   strDataAuxiliar := Copy(strDataFinal,4,3) + Copy(strDataFinal,1,3) + Copy(strDataFinal,7,4);
   strDataFinalUS    := strDataAuxiliar;

   strConsultaSQL := 'select creditolongo, sum(valorcredito) as soma from lancamentos ';
   strConsultaSQL := strConsultaSQL + ' where datalancam >= cast(''' + Trim(strDataInicialUS);

   strConsultaSQL := strConsultaSQL + ''' as date)  and datalancam <= cast(''' + Trim(strDataFinalUS);

   strConsultaSQL := strConsultaSQL + ''' as date) and creditolongo <> ''*'' group by creditolongo ';


   DataModule1Basico.SQLDataSetLancam.Close;
   DataModule1Basico.SQLDataSetLancam.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetLancam.CommandText := strConsultaSQL;  //'Select * From PlanoDeContas Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetLancam.Open;

   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := 'Select * From PlanoDeContas where tipodeconta = ''A'' Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetPlanCont.Open;

   CalamGeral := TCalamGeral.Create;

   DataModule1Basico.SQLDataSetLancam.First;
   DataModule1Basico.SQLDataSetPlanCont.First;

   lblComeco:

   strClassLancamam := DataModule1Basico.SQLDataSetLancam.fieldByName('creditolongo').AsString;
   strValorLancam   := CurrToStr(DataModule1Basico.SQLDataSetLancam.fieldByName('soma').AsCurrency);
   strClassPlanCont := DataModule1Basico.SQLDataSetPlanCont.fieldByName('codigodeclassificacao').AsString;;

   strValorLancam := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strValorLancam);

   if strClassLancamam = strClassPlanCont then
   begin
     //-------------------------------------------

     strUpdateSQL := 'update PlanoDeContas set movcred = ' + strValorLancam;
     strUpdateSQL := strUpdateSQL + ' where codigodeclassificacao = ';
     strUpdateSQL := strUpdateSQL + QuotedStr(Trim(strClassPlanCont)) ;

     DataModule1Basico.SQLConnection1.ExecuteDirect(strUpdateSQL);

     //-------------------------------------------
     DataModule1Basico.SQLDataSetLancam.Next;
     DataModule1Basico.SQLDataSetPlanCont.Next;
   end
   else
   begin
     if strClassLancamam > strClassPlanCont then
     begin
       //DataModule1Basico.SQLDataSetLancam.Next;
       DataModule1Basico.SQLDataSetPlanCont.Next;
     end
     else
     begin

       DataModule1Basico.SQLDataSetLancam.Next;
       //DataModule1Basico.SQLDataSetPlanCont.Next;
     end;
   end;

   if (DataModule1Basico.SQLDataSetLancam.Eof = true) or
      (DataModule1Basico.SQLDataSetPlanCont.Eof = true) then
   begin
   end
   else
   begin
      goto lblComeco;
   end;
   FreeAndNil(CalamGeral);


end;

function TPlanoContas.ApurarMovimentoDebito(strDataInicial,
  strDataFinal: AnsiString): Integer;
var
   strClassLancamam:  AnsiString;
   strClassPlanCont:  AnsiString;

   strDataAuxiliar:   AnsiString;
   strDataInicialUS:  AnsiString;
   strDataFinalUS:    AnsiString;
   strConsultaSQL:    AnsiString;
   strUpdateSQL:      AnsiString;
   strValorLancam:    AnsiString;
   intProgresso:      Integer;
   CalamGeral:        TCalamGeral;


label lblComeco;

begin
  ApurarMovimentoDebito := 0;
  //-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-
   strDataInicial := Trim(strDataInicial); //edtDataInicial.Text);
   strDataFinal   := Trim(strDataFinal);   //edtDataFinal.Text);

   strDataAuxiliar := '';
   strDataAuxiliar := Copy(strDataInicial,4,3) + Copy(strDataInicial,1,3) + Copy(strDataInicial,7,4);
   strDataInicialUS  := strDataAuxiliar;

   strDataAuxiliar := '';
   strDataAuxiliar := Copy(strDataFinal,4,3) + Copy(strDataFinal,1,3) + Copy(strDataFinal,7,4);
   strDataFinalUS    := strDataAuxiliar;

   strConsultaSQL := 'select debitolongo, sum(valordebito) as soma from lancamentos ';
   strConsultaSQL := strConsultaSQL + ' where datalancam >= cast(''' + Trim(strDataInicialUS);

   strConsultaSQL := strConsultaSQL + ''' as date) and  datalancam <= cast(''' + Trim(strDataFinalUS);

   strConsultaSQL := strConsultaSQL + ''' as date) and debitolongo <> ''*'' group by debitolongo ';

   DataModule1Basico.SQLDataSetLancam.Close;
   DataModule1Basico.SQLDataSetLancam.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetLancam.CommandText := strConsultaSQL;  //'Select * From PlanoDeContas Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetLancam.Open;

   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := 'Select * From PlanoDeContas where tipodeconta = ''A'' Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetPlanCont.Open;

   CalamGeral := TCalamGeral.Create;

   DataModule1Basico.SQLDataSetLancam.First;
   DataModule1Basico.SQLDataSetPlanCont.First;

   lblComeco:

   strClassLancamam := DataModule1Basico.SQLDataSetLancam.fieldByName('debitolongo').AsString;
   strValorLancam   := CurrToStr(DataModule1Basico.SQLDataSetLancam.fieldByName('soma').AsCurrency);
   strClassPlanCont := DataModule1Basico.SQLDataSetPlanCont.fieldByName('codigodeclassificacao').AsString;;

   strValorLancam := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strValorLancam);

   if strClassLancamam = strClassPlanCont then
   begin
     //-------------------------------------------

     strUpdateSQL := 'update PlanoDeContas set movdeb = ' + strValorLancam;
     //strUpdateSQL := strUpdateSQL + ' , datainic = cast(' +  QuotedStr(Trim(strDataInicialUS)) + ' as date) ';
     //strUpdateSQL := strUpdateSQL + ' , datafin  = cast(' +  QuotedStr(Trim(strDataFinalUS))   + ' as date) ';
     strUpdateSQL := strUpdateSQL + ' where codigodeclassificacao = ';
     strUpdateSQL := strUpdateSQL + QuotedStr(Trim(strClassPlanCont)) ;

     DataModule1Basico.SQLConnection1.ExecuteDirect(strUpdateSQL);

     //-------------------------------------------
     DataModule1Basico.SQLDataSetLancam.Next;
     DataModule1Basico.SQLDataSetPlanCont.Next;
   end
   else
   begin
     if strClassLancamam > strClassPlanCont then
     begin
       //DataModule1Basico.SQLDataSetLancam.Next;
       DataModule1Basico.SQLDataSetPlanCont.Next;
     end
     else
     begin

       DataModule1Basico.SQLDataSetLancam.Next;
       //DataModule1Basico.SQLDataSetPlanCont.Next;
     end;
   end;

   if (DataModule1Basico.SQLDataSetLancam.Eof = true) or
      (DataModule1Basico.SQLDataSetPlanCont.Eof = true) then
   begin
   end
   else
   begin
      goto lblComeco;
   end;
   FreeAndNil(CalamGeral);


end;

function TPlanoContas.ApurarSaldoInicialCredito(strDataInicial,
  strDataFinal: AnsiString): Integer;
var
   strClassLancamam:  AnsiString;
   strClassPlanCont:  AnsiString;

   strDataAuxiliar:   AnsiString;
   strDataInicialUS:  AnsiString;
   strDataFinalUS:    AnsiString;
   strConsultaSQL:    AnsiString;
   strUpdateSQL:      AnsiString;
   strValorLancam:    AnsiString;
   intProgresso:      Integer;
   CalamGeral:        TCalamGeral;


label lblComeco;

begin
  ApurarSaldoInicialCredito := 0;
  //-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-
   strDataInicial := Trim(strDataInicial);
   strDataFinal   := Trim(strDataFinal);

   strDataAuxiliar := '';
   strDataAuxiliar := Copy(strDataInicial,4,3) + Copy(strDataInicial,1,3) + Copy(strDataInicial,7,4);
   strDataInicialUS  := strDataAuxiliar;

   strDataAuxiliar := '';
   strDataAuxiliar := Copy(strDataFinal,4,3) + Copy(strDataFinal,1,3) + Copy(strDataFinal,7,4);
   strDataFinalUS    := strDataAuxiliar;

   strConsultaSQL := 'select creditolongo, sum(valorcredito) as soma from lancamentos ';
   strConsultaSQL := strConsultaSQL + ' where datalancam < cast(''' + Trim(strDataInicialUS);
   strConsultaSQL := strConsultaSQL + ''' as date) and creditolongo <> ''*'' group by creditolongo ';

   //===========================================================================
   //strUpdateSQL := 'update PlanoDeContas set '; //saldinicdeb = ' + strValorLancam;
   //strUpdateSQL := strUpdateSQL + ' datainic = cast(' +  QuotedStr(Trim(strDataInicialUS)) + ' as date) ';
   //strUpdateSQL := strUpdateSQL + ' , datafin  = cast(' +  QuotedStr(Trim(strDataFinalUS))   + ' as date) ';
   //strUpdateSQL := strUpdateSQL + ' where codigodeclassificacao = ';
   //strUpdateSQL := strUpdateSQL + QuotedStr(Trim(strClassPlanCont)) ;

   //DataModule1Basico.SQLConnection1.ExecuteDirect(strUpdateSQL);
   //===========================================================================

   DataModule1Basico.SQLDataSetLancam.Close;
   DataModule1Basico.SQLDataSetLancam.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetLancam.CommandText := strConsultaSQL;  //'Select * From PlanoDeContas Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetLancam.Open;

   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := 'Select * From PlanoDeContas where tipodeconta = ''A'' Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetPlanCont.Open;

   CalamGeral := TCalamGeral.Create;

   DataModule1Basico.SQLDataSetLancam.First;
   DataModule1Basico.SQLDataSetPlanCont.First;

   lblComeco:

   strClassLancamam := DataModule1Basico.SQLDataSetLancam.fieldByName('creditolongo').AsString;
   strValorLancam   := CurrToStr(DataModule1Basico.SQLDataSetLancam.fieldByName('soma').AsCurrency);
   strClassPlanCont := DataModule1Basico.SQLDataSetPlanCont.fieldByName('codigodeclassificacao').AsString;;

   strValorLancam := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strValorLancam);

   if strClassLancamam = strClassPlanCont then
   begin
     //-------------------------------------------

     strUpdateSQL := 'update PlanoDeContas set saldiniccred = ' + strValorLancam;
     //strUpdateSQL := strUpdateSQL + ' , datainic = cast(' +  QuotedStr(Trim(strDataInicialUS)) + ' as date) ';
     //strUpdateSQL := strUpdateSQL + ' , datafin  = cast(' +  QuotedStr(Trim(strDataFinalUS))   + ' as date) ';
     strUpdateSQL := strUpdateSQL + ' where codigodeclassificacao = ';
     strUpdateSQL := strUpdateSQL + QuotedStr(Trim(strClassPlanCont)) ;

     DataModule1Basico.SQLConnection1.ExecuteDirect(strUpdateSQL);

     //-------------------------------------------
     DataModule1Basico.SQLDataSetLancam.Next;
     DataModule1Basico.SQLDataSetPlanCont.Next;
   end
   else
   begin
     if strClassLancamam > strClassPlanCont then
     begin
       //DataModule1Basico.SQLDataSetLancam.Next;
       DataModule1Basico.SQLDataSetPlanCont.Next;
     end
     else
     begin

       DataModule1Basico.SQLDataSetLancam.Next;
       //DataModule1Basico.SQLDataSetPlanCont.Next;
     end;
   end;

   if (DataModule1Basico.SQLDataSetLancam.Eof = true) or
      (DataModule1Basico.SQLDataSetPlanCont.Eof = true) then
   begin
   end
   else
   begin
      goto lblComeco;
   end;
   FreeAndNil(CalamGeral);

end;

function TPlanoContas.ApurarSaldoInicialDebito(strDataInicial,
  strDataFinal: AnsiString): Integer;
var
   strClassLancamam:  AnsiString;
   strClassPlanCont:  AnsiString;

   strDataAuxiliar:   AnsiString;
   strDataInicialUS:  AnsiString;
   strDataFinalUS:    AnsiString;
   strConsultaSQL:    AnsiString;
   strUpdateSQL:      AnsiString;
   strValorLancam:    AnsiString;
   intProgresso:      Integer;
   CalamGeral:        TCalamGeral;


label lblComeco;

begin
  ApurarSaldoInicialDebito := 0;
  //-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-
   strDataInicial := Trim(strDataInicial); //edtDataInicial.Text);
   strDataFinal   := Trim(strDataFinal);   //edtDataFinal.Text);

   strDataAuxiliar := '';
   strDataAuxiliar := Copy(strDataInicial,4,3) + Copy(strDataInicial,1,3) + Copy(strDataInicial,7,4);
   strDataInicialUS  := strDataAuxiliar;

   strDataAuxiliar := '';
   strDataAuxiliar := Copy(strDataFinal,4,3) + Copy(strDataFinal,1,3) + Copy(strDataFinal,7,4);
   strDataFinalUS    := strDataAuxiliar;

   strConsultaSQL := 'select debitolongo, sum(valordebito) as soma from lancamentos ';
   strConsultaSQL := strConsultaSQL + ' where datalancam < cast(''' + Trim(strDataInicialUS);
   strConsultaSQL := strConsultaSQL + ''' as date) and debitolongo <> ''*'' group by debitolongo ';

   //===========================================================================
   strUpdateSQL := 'update PlanoDeContas set '; //saldinicdeb = ' + strValorLancam;
   strUpdateSQL := strUpdateSQL + ' datainic = cast(' +  QuotedStr(Trim(strDataInicialUS)) + ' as date) ';
   strUpdateSQL := strUpdateSQL + ' , datafin  = cast(' +  QuotedStr(Trim(strDataFinalUS))   + ' as date) ';
   //strUpdateSQL := strUpdateSQL + ' where codigodeclassificacao = ';
   //strUpdateSQL := strUpdateSQL + QuotedStr(Trim(strClassPlanCont)) ;

   DataModule1Basico.SQLConnection1.ExecuteDirect(strUpdateSQL);
   //===========================================================================

   DataModule1Basico.SQLDataSetLancam.Close;
   DataModule1Basico.SQLDataSetLancam.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetLancam.CommandText := strConsultaSQL;  //'Select * From PlanoDeContas Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetLancam.Open;

   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := 'Select * From PlanoDeContas where tipodeconta = ''A'' Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetPlanCont.Open;

   CalamGeral := TCalamGeral.Create;

   DataModule1Basico.SQLDataSetLancam.First;
   DataModule1Basico.SQLDataSetPlanCont.First;

   lblComeco:

   strClassLancamam := DataModule1Basico.SQLDataSetLancam.fieldByName('debitolongo').AsString;
   strValorLancam   := CurrToStr(DataModule1Basico.SQLDataSetLancam.fieldByName('soma').AsCurrency);
   strClassPlanCont := DataModule1Basico.SQLDataSetPlanCont.fieldByName('codigodeclassificacao').AsString;;

   strValorLancam := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strValorLancam);

   if strClassLancamam = strClassPlanCont then
   begin
     //-------------------------------------------

     strUpdateSQL := 'update PlanoDeContas set saldinicdeb = ' + strValorLancam;
     strUpdateSQL := strUpdateSQL + ' , datainic = cast(' +  QuotedStr(Trim(strDataInicialUS)) + ' as date) ';
     strUpdateSQL := strUpdateSQL + ' , datafin  = cast(' +  QuotedStr(Trim(strDataFinalUS))   + ' as date) ';
     strUpdateSQL := strUpdateSQL + ' where codigodeclassificacao = ';
     strUpdateSQL := strUpdateSQL + QuotedStr(Trim(strClassPlanCont)) ;

     DataModule1Basico.SQLConnection1.ExecuteDirect(strUpdateSQL);

     //-------------------------------------------
     DataModule1Basico.SQLDataSetLancam.Next;
     DataModule1Basico.SQLDataSetPlanCont.Next;
   end
   else
   begin
     if strClassLancamam > strClassPlanCont then
     begin
       //DataModule1Basico.SQLDataSetLancam.Next;
       DataModule1Basico.SQLDataSetPlanCont.Next;
     end
     else
     begin

       DataModule1Basico.SQLDataSetLancam.Next;
       //DataModule1Basico.SQLDataSetPlanCont.Next;
     end;
   end;

   if (DataModule1Basico.SQLDataSetLancam.Eof = true) or
      (DataModule1Basico.SQLDataSetPlanCont.Eof = true) then
   begin
   end
   else
   begin
      goto lblComeco;
   end;
   FreeAndNil(CalamGeral);

end;

function TPlanoContas.ApurarSaldos: Integer;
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

end;

//function TPlanoContas.ApurarSomasSinteticas: Integer;
//begin
//
//end;

function TPlanoContas.TestarSomas: AnsiString; //Integer;
var
   strConsultaSQLPC:    AnsiString;
   strResultadoDoTeste: AnsiString;

   curInicDebPC:        Currency;
   curInicCredPC:       Currency;
   curMovDebPC:         Currency;
   curMovCredPC:        Currency;
   curSaldFinDebPC:     Currency;
   curSaldFinCredPC:    Currency;

   bolErro:             Boolean;

begin
   //BatimentoDosTotais := 0;

   //strConsultaSQL := 'select sum(valorDebito) as SomaDebitoLancam, sum(valorcredito) as SomaCreditoLancam from lancamentos ';

   //DataModule1Basico.SQLDataSetLancam.Close;
   //DataModule1Basico.SQLDataSetLancam.CommandType := ctQuery;
   //DataModule1Basico.SQLDataSetLancam.CommandText := strConsultaSQL;  //'Select * From PlanoDeContas Order By codigodeclassificacao';
   //DataModule1Basico.SQLDataSetLancam.Open;

   strConsultaSQLPC :=              'select sum(saldinicdeb) as InicDebPC, sum(saldiniccred) as InicCredPC, ';
   strConsultaSQLPC := strConsultaSQLPC + ' sum(movdeb) as MovDebPC, sum (movcred) as MovCredPC, ';
   strConsultaSQLPC := strConsultaSQLPC + ' sum(saldfindeb) as SaldFinDebPC, sum(saldfincred) as SaldFinCredPC from planodecontas';
//TestarSomas := strConsultaSQLPC; Exit;
   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := strConsultaSQLPC; //'Select * From PlanoDeContas where tipodeconta = ''A'' Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetPlanCont.Open;
//TestarSomas := 'Apos executar sql'; Exit;
   //curSomaDebitoLancam  := DataModule1Basico.SQLDataSetLancam.FieldByName('SomaDebitoLancam').AsCurrency;
   //curSomaCreditoLancam := DataModule1Basico.SQLDataSetLancam.FieldByName('SomaCreditoLancam').AsCurrency;;

   curInicDebPC         := DataModule1Basico.SQLDataSetPlanCont.FieldByName('InicDebPC').AsCurrency;
   curInicCredPC        := DataModule1Basico.SQLDataSetPlanCont.FieldByName('InicCredPC').AsCurrency;
   curMovDebPC          := DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovDebPC').AsCurrency;
   curMovCredPC         := DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovCredPC').AsCurrency;
   curSaldFinDebPC      := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldFinDebPC').AsCurrency;
   curSaldFinCredPC     := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldFinCredPC').AsCurrency;

   strResultadoDoTeste := '000:';
   bolErro := false;
   {
   if (curInicDebPC - curInicCredPC + curMovDebPC - curMovCredPC) = (curSaldFinDebPC - curSaldFinCredPC) then
   begin
     //strResultadoDoTeste := 'Bom :';
   end
   else
   begin
     bolErro := true;
     strResultadoDoTeste := strResultadoDoTeste + 'Erro: As somas n�o batem' + #13#10;
   end;
   }

   if (curInicDebPC - curInicCredPC) = 0 then
   begin
     //TestarSomas := '';
   end
   else
   begin
     bolErro := true;
     strResultadoDoTeste := '212:'; //'212 A Soma do Saldo Inicial Debito � diferente da Soma do Saldo Inicial Credito'
   end;

   if (curMovDebPC - curMovCredPC) = 0 then
   begin
     //strResultadoDoTeste := '';
   end
   else
   begin
     bolErro := true;
     strResultadoDoTeste := '213:'; //'213 A Soma Movimento Debito � diferente da Soma Movimento Credito';
   end;

   if ((curSaldFinDebPC - curSaldFinCredPC)) = 0 then
   begin
     //strResultadoDoTeste := '';
   end
   else
   begin
     bolErro := true;
     strResultadoDoTeste := '214:'; //'214 A Soma do Saldo Final Debito � diferente da Soma do Saldo Final Credito'
   end;

   if bolErro = false then
   begin
     strResultadoDoTeste := '000:'
   end;

   strResultadoDoTeste := strResultadoDoTeste +
       Format('%*.*n', [10, 2, curInicDebPC - curInicCredPC]) + '|' +
       Format('%*.*n', [10, 2, curMovDebPC]) + '|' +
       Format('%*.*n', [10, 2, curMovCredPC]) + '|' +
       Format('%*.*n', [10, 2, curSaldFinDebPC - curSaldFinCredPC]) + '|';

   TestarSomas := strResultadoDoTeste

end;

function TPlanoContas.ZerarTodosOsCampos: Integer;
var
  strUpdateSQL:    AnsiString;
  strDataHoje:     AnsiString;
  strDataUS:       AnsiString;
  strDataAuxiliar: AnsiString;

begin
  ZerarTodosOsCampos := 0;
  strDataHoje := DateToStr(Date);
  strDataAuxiliar := '';
  strDataAuxiliar := Copy(strDataHoje,4,3) + Copy(strDataHoje,1,3) + Copy(strDataHoje,7,4);
  strDataUS  := strDataAuxiliar;

  //===========================================================================
  strUpdateSQL := 'update PlanoDeContas set '; //saldinicdeb = ' + strValorLancam;
  strUpdateSQL := strUpdateSQL + ' datainic = cast(' +  QuotedStr(strDataUS) + ' as date) ';
  strUpdateSQL := strUpdateSQL + ' , datafin  = cast(' +  QuotedStr(strDataUS) + ' as date) ';
  strUpdateSQL := strUpdateSQL + ' , SaldInicDeb = 0 ';
  strUpdateSQL := strUpdateSQL + ' , SaldInicCred = 0 ';
  strUpdateSQL := strUpdateSQL + ' , MovDeb = 0';
  strUpdateSQL := strUpdateSQL + ' , MovCred = 0';
  strUpdateSQL := strUpdateSQL + ' , SaldFinDeb = 0';
  strUpdateSQL := strUpdateSQL + ' , SaldFinCred = 0';

  DataModule1Basico.SQLConnection1.ExecuteDirect(strUpdateSQL);
  //===========================================================================


  (*
  DataModule1Basico.SQLDataSetPlanCont.Close;
  DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
  DataModule1Basico.SQLDataSetPlanCont.CommandText := 'Select * From PlanoDeContas Order By codigodeclassificacao';
  DataModule1Basico.SQLDataSetPlanCont.Open;

  if DataModule1Basico.ClientDataSetPlanCont.ChangeCount = 0 then
    DataModule1Basico.ClientDataSetPlanCont.Refresh
  else
  begin
    //'600 LancamAnalise: ChangeLog n�o est� vazio'
    ZerarTodosOsCampos := 600;
    //ShowMessage('600 LancamAnalise: ChangeLog n�o est� vazio');
    Exit;
  end;

  DataModule1Basico.ClientDataSetPlanCont.First;

  while DataModule1Basico.ClientDataSetPlanCont.Eof = false do
  begin
     DataModule1Basico.ClientDataSetPlanCont.Edit;
     DataModule1Basico.ClientDataSetPlanCont.FieldByName('datainic').AsDateTime := Date;
     DataModule1Basico.ClientDataSetPlanCont.FieldByName('datafin').AsDateTime := Date;
     DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldInicDeb').AsCurrency := 0;
     DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldInicCred').AsCurrency := 0;
     DataModule1Basico.ClientDataSetPlanCont.FieldByName('MovDeb').AsCurrency := 0;
     DataModule1Basico.ClientDataSetPlanCont.FieldByName('MovCred').AsCurrency := 0;
     DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldFinDeb').AsCurrency := 0;
     DataModule1Basico.ClientDataSetPlanCont.FieldByName('SaldFinCred').AsCurrency := 0;
     DataModule1Basico.ClientDataSetPlanCont.Post;

     DataModule1Basico.ClientDataSetPlanCont.Next;
  end; //while
  if  DataModule1Basico.ClientDataSetPlanCont.ApplyUpdates(0) > 0 then
  begin
     //showmessage('207 N�o gravou o zeramento dos campos monet�rios no Plano de Contas');
     ZerarTodosOsCampos := 207; //'207 N�o gravou o zeramento dos campos monet�rios no Plano de Contas'
  end;

  //=================================================

*)

end;

function TPlanoContas.ApurarPosMovimentoCredito(strDataInicial,
  strDataFinal: AnsiString): Integer;
var
   strClassLancamam:  AnsiString;
   strClassPlanCont:  AnsiString;

   strDataAuxiliar:   AnsiString;
   strDataInicialUS:  AnsiString;
   strDataFinalUS:    AnsiString;
   strConsultaSQL:    AnsiString;
   strUpdateSQL:      AnsiString;
   strValorLancam:    AnsiString;
   intProgresso:      Integer;
   CalamGeral:        TCalamGeral;


label lblComeco;

begin
  ApurarPosMovimentoCredito := 0;
  //-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-
   strDataInicial := Trim(strDataInicial);
   strDataFinal   := Trim(strDataFinal);

   strDataAuxiliar := '';
   strDataAuxiliar := Copy(strDataInicial,4,3) + Copy(strDataInicial,1,3) + Copy(strDataInicial,7,4);
   strDataInicialUS  := strDataAuxiliar;

   strDataAuxiliar := '';
   strDataAuxiliar := Copy(strDataFinal,4,3) + Copy(strDataFinal,1,3) + Copy(strDataFinal,7,4);
   strDataFinalUS    := strDataAuxiliar;

   strConsultaSQL := 'select creditolongo, sum(valorcredito) as soma from lancamentos ';
   strConsultaSQL := strConsultaSQL + ' where datalancam > cast(''' + Trim(strDataFinalUS);
   strConsultaSQL := strConsultaSQL + ''' as date) and creditolongo <> ''*'' group by creditolongo ';

   DataModule1Basico.SQLDataSetLancam.Close;
   DataModule1Basico.SQLDataSetLancam.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetLancam.CommandText := strConsultaSQL;  //'Select * From PlanoDeContas Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetLancam.Open;

   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := 'Select * From PlanoDeContas where tipodeconta = ''A'' Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetPlanCont.Open;

   CalamGeral := TCalamGeral.Create;

   DataModule1Basico.SQLDataSetLancam.First;
   DataModule1Basico.SQLDataSetPlanCont.First;

   lblComeco:

   strClassLancamam := DataModule1Basico.SQLDataSetLancam.fieldByName('creditolongo').AsString;
   strValorLancam   := CurrToStr(DataModule1Basico.SQLDataSetLancam.fieldByName('soma').AsCurrency);
   strClassPlanCont := DataModule1Basico.SQLDataSetPlanCont.fieldByName('codigodeclassificacao').AsString;;

   strValorLancam := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strValorLancam);

   if strClassLancamam = strClassPlanCont then
   begin
     //-------------------------------------------

     strUpdateSQL := 'update PlanoDeContas set saldfincred = ' + strValorLancam;
     strUpdateSQL := strUpdateSQL + ' where codigodeclassificacao = ';
     strUpdateSQL := strUpdateSQL + QuotedStr(Trim(strClassPlanCont)) ;

     DataModule1Basico.SQLConnection1.ExecuteDirect(strUpdateSQL);

     //-------------------------------------------
     DataModule1Basico.SQLDataSetLancam.Next;
     DataModule1Basico.SQLDataSetPlanCont.Next;
   end
   else
   begin
     if strClassLancamam > strClassPlanCont then
     begin
       //DataModule1Basico.SQLDataSetLancam.Next;
       DataModule1Basico.SQLDataSetPlanCont.Next;
     end
     else
     begin

       DataModule1Basico.SQLDataSetLancam.Next;
       //DataModule1Basico.SQLDataSetPlanCont.Next;
     end;
   end;

   if (DataModule1Basico.SQLDataSetLancam.Eof = true) or
      (DataModule1Basico.SQLDataSetPlanCont.Eof = true) then
   begin
   end
   else
   begin
      goto lblComeco;
   end;
   FreeAndNil(CalamGeral);


end;

function TPlanoContas.ApurarPosMovimentoDebito(strDataInicial,
  strDataFinal: AnsiString): Integer;
var
   strClassLancamam:  AnsiString;
   strClassPlanCont:  AnsiString;

   strDataAuxiliar:   AnsiString;
   strDataInicialUS:  AnsiString;
   strDataFinalUS:    AnsiString;
   strConsultaSQL:    AnsiString;
   strUpdateSQL:      AnsiString;
   strValorLancam:    AnsiString;
   intProgresso:      Integer;
   CalamGeral:        TCalamGeral;


label lblComeco;

begin
  ApurarPosMovimentoDebito := 0;
  //-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-
   strDataInicial := Trim(strDataInicial); //edtDataInicial.Text);
   strDataFinal   := Trim(strDataFinal);   //edtDataFinal.Text);

   strDataAuxiliar := '';
   strDataAuxiliar := Copy(strDataInicial,4,3) + Copy(strDataInicial,1,3) + Copy(strDataInicial,7,4);
   strDataInicialUS  := strDataAuxiliar;

   strDataAuxiliar := '';
   strDataAuxiliar := Copy(strDataFinal,4,3) + Copy(strDataFinal,1,3) + Copy(strDataFinal,7,4);
   strDataFinalUS    := strDataAuxiliar;

   strConsultaSQL := 'select debitolongo, sum(valordebito) as soma from lancamentos ';
   strConsultaSQL := strConsultaSQL + ' where datalancam > cast(''' + Trim(strDataFinalUS);
   strConsultaSQL := strConsultaSQL + ''' as date) and debitolongo <> ''*'' group by debitolongo ';


   DataModule1Basico.SQLDataSetLancam.Close;
   DataModule1Basico.SQLDataSetLancam.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetLancam.CommandText := strConsultaSQL;  //'Select * From PlanoDeContas Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetLancam.Open;

   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := 'Select * From PlanoDeContas where tipodeconta = ''A'' Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetPlanCont.Open;

   CalamGeral := TCalamGeral.Create;

   DataModule1Basico.SQLDataSetLancam.First;
   DataModule1Basico.SQLDataSetPlanCont.First;

   lblComeco:

   strClassLancamam := DataModule1Basico.SQLDataSetLancam.fieldByName('debitolongo').AsString;
   strValorLancam   := CurrToStr(DataModule1Basico.SQLDataSetLancam.fieldByName('soma').AsCurrency);
   strClassPlanCont := DataModule1Basico.SQLDataSetPlanCont.fieldByName('codigodeclassificacao').AsString;;

   strValorLancam := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strValorLancam);

   if strClassLancamam = strClassPlanCont then
   begin
     //-------------------------------------------

     strUpdateSQL := 'update PlanoDeContas set saldfindeb = ' + strValorLancam;
     strUpdateSQL := strUpdateSQL + ' where codigodeclassificacao = ';
     strUpdateSQL := strUpdateSQL + QuotedStr(Trim(strClassPlanCont)) ;

     DataModule1Basico.SQLConnection1.ExecuteDirect(strUpdateSQL);

     //-------------------------------------------
     DataModule1Basico.SQLDataSetLancam.Next;
     DataModule1Basico.SQLDataSetPlanCont.Next;
   end
   else
   begin
     if strClassLancamam > strClassPlanCont then
     begin
       //DataModule1Basico.SQLDataSetLancam.Next;
       DataModule1Basico.SQLDataSetPlanCont.Next;
     end
     else
     begin

       DataModule1Basico.SQLDataSetLancam.Next;
       //DataModule1Basico.SQLDataSetPlanCont.Next;
     end;
   end;

   if (DataModule1Basico.SQLDataSetLancam.Eof = true) or
      (DataModule1Basico.SQLDataSetPlanCont.Eof = true) then
   begin
   end
   else
   begin
      goto lblComeco;
   end;
   FreeAndNil(CalamGeral);


end;

function TPlanoContas.BatimentoDosTotais: Integer;
var
   strConsultaSQL:   AnsiString;
   strConsultaSQLPC: AnsiString;

   curSomaDebitoLancam:  Currency;
   curSomaCreditoLancam: Currency;
   curInicDebPC:         Currency;
   curInicCredPC:        Currency;
   curMovDebPC:          Currency;
   curMovCredPC:         Currency;
   curSaldFinDebPC:      Currency;
   curSaldFinCredPC:     Currency;


begin
   BatimentoDosTotais := 0;

   strConsultaSQL := 'select sum(valorDebito) as SomaDebitoLancam, sum(valorcredito) as SomaCreditoLancam from lancamentos ';

   DataModule1Basico.SQLDataSetLancam.Close;
   DataModule1Basico.SQLDataSetLancam.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetLancam.CommandText := strConsultaSQL;  //'Select * From PlanoDeContas Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetLancam.Open;

   strConsultaSQLPC :=              'select sum(saldinicdeb) as InicDebPC, sum(saldiniccred) as InicCredPC, ';
   strConsultaSQLPC := strConsultaSQLPC + ' sum(movdeb) as MovDebPC, sum (movcred) as MovCredPC, ';
   strConsultaSQLPC := strConsultaSQLPC + ' sum(saldfindeb) as SaldFinDebPC, sum(saldfincred) as SaldFinCredPC from planodecontas';

   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := strConsultaSQLPC; //'Select * From PlanoDeContas where tipodeconta = ''A'' Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetPlanCont.Open;

   curSomaDebitoLancam  := DataModule1Basico.SQLDataSetLancam.FieldByName('SomaDebitoLancam').AsCurrency;
   curSomaCreditoLancam := DataModule1Basico.SQLDataSetLancam.FieldByName('SomaCreditoLancam').AsCurrency;;

   curInicDebPC         := DataModule1Basico.SQLDataSetPlanCont.FieldByName('InicDebPC').AsCurrency;
   curInicCredPC        := DataModule1Basico.SQLDataSetPlanCont.FieldByName('InicCredPC').AsCurrency;
   curMovDebPC          := DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovDebPC').AsCurrency;
   curMovCredPC         := DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovCredPC').AsCurrency;
   curSaldFinDebPC      := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldFinDebPC').AsCurrency;
   curSaldFinCredPC     := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldFinCredPC').AsCurrency;

   if  curSomaDebitoLancam = (curInicDebPC + curMovDebPC + curSaldFinDebPC) then
   begin
     BatimentoDosTotais := 0;
   end
   else
   begin
     //'210 Somas n�o s�o iguas no Batimento dos Debitos da Tabela Lancamentos contra a Tabela PlanoDeContas';
     BatimentoDosTotais :=  210;
   end;

   if  curSomaCreditoLancam = (curInicCredPC + curMovCredPC + curSaldFinCredPC) then
   begin
     BatimentoDosTotais := 0;
   end
   else
   begin
     //'211 Somas n�o s�o iguas no Batimento dos Creditos da Tabela Lancamentos contra a Tabela PlanoDeContas';
     BatimentoDosTotais := 211;
   end;


end;

function TPlanoContas.ObterCodigoContabilPai(
  strCodigoFilho: AnsiString): AnsiString;
var
   strCodigoContabilPai:  AnsiString;
   intI:                  Integer;
   strCarac:              AnsiString;
   intContaPontos:        Integer;
   intLenFilho:           Integer;
   intPosicaoUltimoPonto: Integer;

begin

   intLenFilho    := Length(strCodigoFilho);
   intContaPontos := 0;
   intPosicaoUltimoPonto := 0;

   for intI := 1 to intLenFilho do
   begin
     strCarac := Copy(strCodigoFilho,inti,1);
     if strCarac = '.' then
     begin
       intContaPontos := intContaPontos + 1;
       intPosicaoUltimoPonto := intI;
     end;
   end;

   strCodigoContabilPai := Copy(strCodigoFilho,1,intPosicaoUltimoPonto -1 );


end;

function TPlanoContas.ApurarOMaiorGrau: Integer;
begin
  DataModule1Basico.SQLDataSetPlanCont.Close;
  DataModule1Basico.SQLDataSetPlanCont.CommandText := 'select max(grau) from planodecontas';
  DataModule1Basico.SQLDataSetPlanCont.Open;

  ApurarOMaiorGrau := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('max').AsInteger;

  DataModule1Basico.SQLDataSetPlanCont.Close;
  DataModule1Basico.SQLDataSetPlanCont.CommandText := 'select * from planodecontas';
  DataModule1Basico.SQLDataSetPlanCont.Open;

end;

function TPlanoContas.ApurarSaldosContasSinteticas: Integer;
var
  //PlanoContas:    TPlanoContas;
  CalamGeral:     TCalamGeral;

  intGrauMaximo:  Integer;
  intI:           Integer;
  strClassificacaoPai: AnsiString;
  strClassificacaoPai2: AnsiString;
  strConsultaSQL: AnsiString;
  strUpdateSQL:   AnsiString;

  intProgresso:   Integer;

  strdebitoinic:  AnsiString;
  strcreditoinic: AnsiString;
  strmovideb:     AnsiString;
  strmovicred:    AnsiString;
  strfinaldeb:    AnsiString;
  strfinalcred:   AnsiString;

  strGrau:        AnsiString;

begin
  ApurarSaldosContasSinteticas := 0;
  CalamGeral  := TCalamGeral.Create;

  intGrauMaximo := ApurarOMaiorGrau;

  for intI := intGrauMaximo - 1 downto 1 do
  begin

    DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Close;
    DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandText := 'select * from planodecontas where grau = ' + IntToStr(intI);
    DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Open;

    DataModule1AuxiliarCLX.SQLDataSetPlanContAux.First;

    while DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Eof = false do
    begin
      strClassificacaoPai  := DataModule1AuxiliarCLX.SQLDataSetPlanContAux.fieldbyname('codigodeclassificacao').AsString;
      strClassificacaoPai2 := Trim(strClassificacaoPai) + '.%';
      //---------------------------------------------------
      strGrau := IntToStr(intI + 1);

      strConsultaSQL := 'select sum(saldinicdeb) as debitoinic,sum(saldiniccred) as creditoinic ,sum(movdeb) as movideb,sum(movcred) as movicred ,sum(saldfindeb) as finaldeb,sum(saldfincred) as finalcred';
      strConsultaSQL := strConsultaSQL + ' from planodecontas where codigodeclassificacao like ';
      strConsultaSQL := strConsultaSQL + QuotedStr(strClassificacaoPai2) + ' and grau = ' + strGrau;

      DataModule1Basico.SQLDataSetPlanCont.Close;
      DataModule1Basico.SQLDataSetPlanCont.CommandText := strConsultaSQL;
      DataModule1Basico.SQLDataSetPlanCont.Open;

      if DataModule1Basico.SQLDataSetPlanCont.IsEmpty = false then
      begin
        strdebitoinic  := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('debitoinic').AsString;
        strcreditoinic := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('creditoinic').AsString;
        strmovideb     := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('movideb').AsString;
        strmovicred    := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('movicred').AsString;
        strfinaldeb    := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('finaldeb').AsString;
        strfinalcred   := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('finalcred').AsString;

        strdebitoinic  := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strdebitoinic);
        strcreditoinic := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strcreditoinic);
        strmovideb     := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strmovideb);
        strmovicred    := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strmovicred);
        strfinaldeb    := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strfinaldeb);
        strfinalcred   := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strfinalcred);

        //------------------------------------------------------
        if Trim(strdebitoinic)  = '' then strdebitoinic  := '0';
        if Trim(strcreditoinic) = '' then strcreditoinic := '0';
        if Trim(strmovideb)     = '' then strmovideb     := '0';
        if Trim(strmovicred)    = '' then strmovicred    := '0';
        if Trim(strfinaldeb)    = '' then strfinaldeb    := '0';
        if Trim(strfinalcred)   = '' then strfinalcred   := '0';
        //------------------------------------------------------

        strUpdateSQL := 'update PlanoDeContas set saldinicdeb = ' + strdebitoinic;
        strUpdateSQL := strUpdateSQL + ' , saldiniccred = '       + strcreditoinic;
        strUpdateSQL := strUpdateSQL + ' , movdeb = '             + strmovideb;
        strUpdateSQL := strUpdateSQL + ' , movcred = '            + strmovicred;
        strUpdateSQL := strUpdateSQL + ' , saldfindeb = '         + strfinaldeb;
        strUpdateSQL := strUpdateSQL + ' , saldfincred = '        + strfinalcred;

        strUpdateSQL := strUpdateSQL + ' where codigodeclassificacao = ';
        strUpdateSQL := strUpdateSQL + QuotedStr(Trim(strClassificacaoPai)) ;

        DataModule1Basico.SQLConnection1.ExecuteDirect(strUpdateSQL);
      end;
      DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Next;
    end;
  end;  //Grau


end;

function TPlanoContas.SaldarContasSinteticas: Integer;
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
  SaldarContasSinteticas := 0;
  //-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-

   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := 'Select * From PlanoDeContas where tipodeconta <> ''A'' Order By codigodeclassificacao';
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


end;

function TPlanoContas.ExportarPlanoDeContasComSaldos: Integer;
var
   intContagemDeCampos: Integer;
   intI:                Integer;
   ansArquivExport:     AnsiString;
   ArquivoTexto:        TextFile;

begin
   ExportarPlanoDeContasComSaldos := 0;
   ansArquivExport := '';

   AssignFile(ArquivoTexto,'PlanContSaldos.txt');

   Rewrite(ArquivoTexto);

   //...................................
   DataModule1Basico.SQLDataSetPlanCont.Active := false;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := 'Select * From PlanoDeContas Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetPlanCont.Active := true;

   if DataModule1Basico.SQLDataSetPlanCont.IsEmpty = true then //.RecordCount = 0 then
   begin
      ExportarPlanoDeContasComSaldos := 206; // A tabela PlanoDeContas est� vazia'
      Exit;
   end;

   intContagemDeCampos := DataModule1Basico.SQLDataSetPlanCont.FieldCount;

   DataModule1Basico.SQLDataSetPlanCont.First;
   while DataModule1Basico.SQLDataSetPlanCont.Eof = false do
   begin
     //-------------------------------------------------------
     ansArquivExport := ''; //'"';
     for intI := 0 to intContagemDeCampos - 1 do
     begin
       if DataModule1Basico.SQLDataSetPlanCont.Fields[intI].IsNull = true then
       begin
          ansArquivExport := ansArquivExport + ' ';
       end
       else
       begin
          ansArquivExport := ansArquivExport + Trim(DataModule1Basico.SQLDataSetPlanCont.Fields[intI].AsString);// + '^';
       end;
       if intI < intContagemDeCampos - 1 then
       begin
          ansArquivExport := ansArquivExport  + '^';
       end
       else
       begin
          ansArquivExport := ansArquivExport  + '^'; //"';
       end;


     end;
     //-------------------------------------------------------
     //Write(F2, Ch);
     Writeln(ArquivoTexto,ansArquivExport);
     DataModule1Basico.SQLDataSetPlanCont.Next;
   end;
   CloseFile(ArquivoTexto);

end;

function TPlanoContas.TestarSomasEmSeparado: AnsiString;
var
   strConsultaSQLPC:    AnsiString;
   strResultadoDoTeste: AnsiString;

   curInicDebPC:        Currency;
   curInicCredPC:       Currency;
   curMovDebPC:         Currency;
   curMovCredPC:        Currency;
   curSaldFinDebPC:     Currency;
   curSaldFinCredPC:    Currency;

   bolErro:             Boolean;

begin
   strConsultaSQLPC :=              'select sum(saldinicdeb) as InicDebPC, sum(saldiniccred) as InicCredPC, ';
   strConsultaSQLPC := strConsultaSQLPC + ' sum(movdeb) as MovDebPC, sum (movcred) as MovCredPC, ';
   strConsultaSQLPC := strConsultaSQLPC + ' sum(saldfindeb) as SaldFinDebPC, sum(saldfincred) as SaldFinCredPC from planodecontas where tipodeconta = ''A'' ';

   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := strConsultaSQLPC; //'Select * From PlanoDeContas where tipodeconta = ''A'' Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetPlanCont.Open;

   curInicDebPC         := DataModule1Basico.SQLDataSetPlanCont.FieldByName('InicDebPC').AsCurrency;
   curInicCredPC        := DataModule1Basico.SQLDataSetPlanCont.FieldByName('InicCredPC').AsCurrency;
   curMovDebPC          := DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovDebPC').AsCurrency;
   curMovCredPC         := DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovCredPC').AsCurrency;
   curSaldFinDebPC      := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldFinDebPC').AsCurrency;
   curSaldFinCredPC     := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldFinCredPC').AsCurrency;

   strResultadoDoTeste := '000:';
   bolErro := false;

   if (curInicDebPC - curInicCredPC) = 0 then
   begin
     //TestarSomas := '';
   end
   else
   begin
     bolErro := true;
     strResultadoDoTeste := '212:'; //'212 A Soma do Saldo Inicial Debito � diferente da Soma do Saldo Inicial Credito'
   end;

   if (curMovDebPC - curMovCredPC) = 0 then
   begin
     //strResultadoDoTeste := '';
   end
   else
   begin
     bolErro := true;
     strResultadoDoTeste := '213:'; //'213 A Soma Movimento Debito � diferente da Soma Movimento Credito';
   end;

   if ((curSaldFinDebPC - curSaldFinCredPC)) = 0 then
   begin
     //strResultadoDoTeste := '';
   end
   else
   begin
     bolErro := true;
     strResultadoDoTeste := '214:'; //'214 A Soma do Saldo Final Debito � diferente da Soma do Saldo Final Credito'
   end;

   if bolErro = false then
   begin
     strResultadoDoTeste := '000:'
   end;

   strResultadoDoTeste := strResultadoDoTeste +
       Format('%*.*n', [10, 2, curInicDebPC - curInicCredPC]) + '|' +
       Format('%*.*n', [10, 2, curMovDebPC]) + '|' +
       Format('%*.*n', [10, 2, curMovCredPC]) + '|' +
       Format('%*.*n', [10, 2, curSaldFinDebPC - curSaldFinCredPC]) + '|';

   TestarSomasEmSeparado := strResultadoDoTeste


end;


function TPlanoContas.Dunga(intInicialMovimentoFinal: Integer;
  strComplementoDigitado: AnsiString): Integer;
var
   CalamGeral:          TCalamGeral;
   strConsultaSQLPC:    AnsiString;
   strResultadoDoTeste: AnsiString;

   intContagemDeCampos: Integer;
   intI:                Integer;
   ansArquivExport:     AnsiString;
   ArquivoTexto:        TextFile;
   intNumeracaoClave:   Integer;

   curInicDebPC:        Currency;
   curInicCredPC:       Currency;
   curMovDebPC:         Currency;
   curMovCredPC:        Currency;
   curSaldFinDebPC:     Currency;
   curSaldFinCredPC:    Currency;

   bolErro:             Boolean;
   //-------------------------------------------------------
   strClave:             AnsiString;
   strDataLancam:        AnsiString;
   strDebitoReduzido:    AnsiString;
   strDebitoLongo:       AnsiString;
   strCreditoReduzido:   AnsiString;
   strCreditoLongo:      AnsiString;
   strValorDebito:       AnsiString;
   strValorCredito:      AnsiString;
   strCodigoHistorico:   AnsiString;
   strComplemento:       AnsiString;
   strNaoPrimeira:       AnsiString;
   strNomeContaDebito:   AnsiString;
   strNomeContaCredito:  AnsiString;
   strTextoCodHistorico: AnsiString;
   strValorPartida :     AnsiString;
   //-------------------------------------------------------

const
   SaldoInicial = 1;
   Movimento    = 2;
   SaldoFinal   = 3;

begin

   Dunga := 0;

   ansArquivExport := '';
   //.................................................................
   strClave             := '';
   strDataLancam        := '';
   strDebitoReduzido    := '';
   strDebitoLongo       := '';
   strCreditoReduzido   := '';
   strCreditoLongo      := '';
   strValorDebito       := '';
   strValorCredito      := '';
   strCodigoHistorico   := '';
   strComplemento       := '';
   strNaoPrimeira       := '';
   strNomeContaDebito   := '';
   strNomeContaCredito  := '';
   strTextoCodHistorico := '';
   strValorPartida      := '';
   //.................................................................

   strConsultaSQLPC := 'select * from planodecontas where tipodeconta = ' + QuotedStr('A') + ' order by codigodeclassificacao ';

   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := strConsultaSQLPC;
   DataModule1Basico.SQLDataSetPlanCont.Open;

   if DataModule1Basico.SQLDataSetPlanCont.IsEmpty = true then //.RecordCount = 0 then
   begin
      Dunga := 206; // A tabela PlanoDeContas est� vazia'
      //ShowMessage('A tabela PlanoDeContas est� vazia');
      Exit;
   end;

   case intInicialMovimentoFinal of
     SaldoInicial:
       begin
        AssignFile(ArquivoTexto,'DungInic.txt');
        Rewrite(ArquivoTexto);
        strDataLancam := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
        if Trim(strComplementoDigitado) = '' then
        begin
          strComplementoDigitado := 'Lancamento do Saldo Inicial';
        end
        else
        begin
          strComplementoDigitado := Trim(strComplementoDigitado);
        end;
       end;
     Movimento:
       begin
        AssignFile(ArquivoTexto,'DungMov.txt');
        Rewrite(ArquivoTexto);
        strDataLancam := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datafin').AsString;
        if Trim(strComplementoDigitado) = '' then
        begin
          strComplementoDigitado := 'Movimento entre ' +  DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString +  ' e ' + DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datafin').AsString;
        end
        else
        begin
          strComplementoDigitado := Trim(strComplementoDigitado);
        end;
       end;
     SaldoFinal:
       begin
        AssignFile(ArquivoTexto,'DungFin.txt');
        Rewrite(ArquivoTexto);
        strDataLancam := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datafin').AsString;
        if Trim(strComplementoDigitado) = '' then
        begin
          strComplementoDigitado := 'Lancamento do Saldo Final';
        end
        else
        begin
          strComplementoDigitado := Trim(strComplementoDigitado);
        end;
       end;
   else
      begin

      end;
   end;

   //Rewrite(ArquivoTexto);       //otto
   intNumeracaoClave := 0;

   DataModule1Basico.SQLDataSetPlanCont.First;

   CalamGeral := TCalamGeral.Create;

   //------------------------ PRINCIPAL ------------------------------
   while DataModule1Basico.SQLDataSetPlanCont.Eof = false do
   begin
     //===========================================================
     case intInicialMovimentoFinal of
      SaldoInicial:
       begin
         //...........................................................
         curInicDebPC     := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldInicDeb').AsCurrency;
         curInicCredPC    := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldInicCred').AsCurrency;
         curMovDebPC      := DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovDeb').AsCurrency;
         curMovCredPC     := DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovCred').AsCurrency;
         curSaldFinDebPC  := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldFinDeb').AsCurrency;
         curSaldFinCredPC := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldFinCred').AsCurrency;
         //.................................................................
         if curInicDebPC > 0 then  // Lan�amento d�bito
         begin
           intNumeracaoClave := intNumeracaoClave + 1;
           strClave             := IntToStr(intNumeracaoClave);
           strDataLancam        := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
           strDebitoReduzido    := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
           strDebitoLongo       := Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
           strCreditoReduzido   := '0';
           strCreditoLongo      := '*';
           strValorDebito       := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curInicDebPC));
           strValorCredito      := '0';
           strCodigoHistorico   := '0';
           strComplemento       := strComplementoDigitado;
           strTextoCodHistorico := '-';
           strNaoPrimeira       := '1';
           strNomeContaDebito   := Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
           strNomeContaCredito  := '*';
           strTextoCodHistorico := '-';
           strValorPartida      := CalamGeral.ConvertPontoParaVirgulaEmValorMonetario(strValorDebito);   //mudar ponto para virgula
           //.................................................................
           ansArquivExport := '';
           ansArquivExport := '"';
           ansArquivExport := ansArquivExport + strClave             + '^';
           ansArquivExport := ansArquivExport + strDataLancam        + '^';
           ansArquivExport := ansArquivExport + strDebitoReduzido    + '^';
           ansArquivExport := ansArquivExport + strDebitoLongo       + '^';
           ansArquivExport := ansArquivExport + strCreditoReduzido   + '^';
           ansArquivExport := ansArquivExport + strCreditoLongo      + '^';
           ansArquivExport := ansArquivExport + strValorDebito       + '^';
           ansArquivExport := ansArquivExport + strValorCredito      + '^';
           ansArquivExport := ansArquivExport + strCodigoHistorico   + '^';
           ansArquivExport := ansArquivExport + strComplemento       + '^';
           ansArquivExport := ansArquivExport + strNaoPrimeira       + '^';
           ansArquivExport := ansArquivExport + strNomeContaDebito   + '^';
           ansArquivExport := ansArquivExport + strNomeContaCredito  + '^';
           ansArquivExport := ansArquivExport + strTextoCodHistorico + '^';
           ansArquivExport := ansArquivExport + strValorPartida      + '^"';
           Writeln(ArquivoTexto,ansArquivExport);
           //.................................................................
         end
         else
         begin
           if curInicCredPC > 0 then  // Lancamento Credito
           begin
           //-------------------------------------------------
            intNumeracaoClave    := intNumeracaoClave + 1;
            strClave             := IntToStr(intNumeracaoClave);
            strDataLancam        := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
            strDebitoReduzido    := '0';
            strDebitoLongo       := '*';
            strCreditoReduzido   := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
            strCreditoLongo      := Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
            strValorDebito       := '0';
            strValorCredito      := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curInicCredPC));
            strCodigoHistorico   := '0';
            strComplemento       := strComplementoDigitado;
            strTextoCodHistorico := '-';
            strNaoPrimeira       := '1';
            strNomeContaDebito   := '*';
            strNomeContaCredito  := Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
            strTextoCodHistorico := '-';
            strValorPartida      := CalamGeral.ConvertPontoParaVirgulaEmValorMonetario(strValorCredito);;
            //.................................................................
           ansArquivExport := '';
           ansArquivExport := '"';
           ansArquivExport := ansArquivExport + strClave             + '^';
           ansArquivExport := ansArquivExport + strDataLancam        + '^';
           ansArquivExport := ansArquivExport + strDebitoReduzido    + '^';
           ansArquivExport := ansArquivExport + strDebitoLongo       + '^';
           ansArquivExport := ansArquivExport + strCreditoReduzido   + '^';
           ansArquivExport := ansArquivExport + strCreditoLongo      + '^';
           ansArquivExport := ansArquivExport + strValorDebito       + '^';
           ansArquivExport := ansArquivExport + strValorCredito      + '^';
           ansArquivExport := ansArquivExport + strCodigoHistorico   + '^';
           ansArquivExport := ansArquivExport + strComplemento       + '^';
           ansArquivExport := ansArquivExport + strNaoPrimeira       + '^';
           ansArquivExport := ansArquivExport + strNomeContaDebito   + '^';
           ansArquivExport := ansArquivExport + strNomeContaCredito  + '^';
           ansArquivExport := ansArquivExport + strTextoCodHistorico + '^';
           ansArquivExport := ansArquivExport + strValorPartida      + '^"';
           Writeln(ArquivoTexto,ansArquivExport);
           //.................................................................
           //-------------------------------------------------
           end
         end;
         //.................................................................
       end;

     Movimento:
       begin
         //...........................................................
         curInicDebPC     := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldInicDeb').AsCurrency;
         curInicCredPC    := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldInicCred').AsCurrency;
         curMovDebPC      := DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovDeb').AsCurrency;
         curMovCredPC     := DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovCred').AsCurrency;
         curSaldFinDebPC  := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldFinDeb').AsCurrency;
         curSaldFinCredPC := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldFinCred').AsCurrency;
         //.................................................................
         if curMovDebPC > curMovCredPC then  // Movimento Debito maior que Movimento Credito
         begin
           curMovDebPC  := curMovDebPC - curMovCredPC;
           curMovCredPC := 0;

           intNumeracaoClave    := intNumeracaoClave + 1;
           strClave             := IntToStr(intNumeracaoClave);
           strDataLancam        := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
           strDebitoReduzido    := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
           strDebitoLongo       := Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
           strCreditoReduzido   := '0';
           strCreditoLongo      := '*';
           strValorDebito       := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curMovDebPC));
           strValorCredito      := '0';
           strCodigoHistorico   := '0';
           strComplemento       := strComplementoDigitado;
           strNaoPrimeira       := '1';
           strNomeContaDebito   := Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
           strNomeContaCredito  := '*';
           strTextoCodHistorico := '-';
           strValorPartida      := CalamGeral.ConvertPontoParaVirgulaEmValorMonetario(strValorDebito);   //mudar ponto para virgula
           //.................................................................
           ansArquivExport := '';
           ansArquivExport := '"';
           ansArquivExport := ansArquivExport + strClave             + '^';
           ansArquivExport := ansArquivExport + strDataLancam        + '^';
           ansArquivExport := ansArquivExport + strDebitoReduzido    + '^';
           ansArquivExport := ansArquivExport + strDebitoLongo       + '^';
           ansArquivExport := ansArquivExport + strCreditoReduzido   + '^';
           ansArquivExport := ansArquivExport + strCreditoLongo      + '^';
           ansArquivExport := ansArquivExport + strValorDebito       + '^';
           ansArquivExport := ansArquivExport + strValorCredito      + '^';
           ansArquivExport := ansArquivExport + strCodigoHistorico   + '^';
           ansArquivExport := ansArquivExport + strComplemento       + '^';
           ansArquivExport := ansArquivExport + strNaoPrimeira       + '^';
           ansArquivExport := ansArquivExport + strNomeContaDebito   + '^';
           ansArquivExport := ansArquivExport + strNomeContaCredito  + '^';
           ansArquivExport := ansArquivExport + strTextoCodHistorico + '^';
           ansArquivExport := ansArquivExport + strValorPartida      + '^"';
           Writeln(ArquivoTexto,ansArquivExport);
           //.................................................................
         end
         else
         begin
           if curMovCredPC > curMovDebPC then  // Movimento Credito Maior que Movimento Debito
           begin
            curMovCredPC := curMovCredPC - curMovDebPC;
            curMovDebPC  := 0;
             //-------------------------------------------------
            intNumeracaoClave    := intNumeracaoClave + 1;
            strClave             := IntToStr(intNumeracaoClave);
            strDataLancam        := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
            strDebitoReduzido    := '0';
            strDebitoLongo       := '*';
            strCreditoReduzido   := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
            strCreditoLongo      := Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
            strValorDebito       := '0';
            strValorCredito      := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curMovCredPC));
            strCodigoHistorico   := '0';
            strComplemento       := strComplementoDigitado;
            strNaoPrimeira       := '1';
            strNomeContaDebito   := '*';
            strNomeContaCredito  := Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
            strTextoCodHistorico := '-';
            strValorPartida      := CalamGeral.ConvertPontoParaVirgulaEmValorMonetario(strValorCredito);
            //.................................................................
           ansArquivExport := '';
           ansArquivExport := '"';
           ansArquivExport := ansArquivExport + strClave             + '^';
           ansArquivExport := ansArquivExport + strDataLancam        + '^';
           ansArquivExport := ansArquivExport + strDebitoReduzido    + '^';
           ansArquivExport := ansArquivExport + strDebitoLongo       + '^';
           ansArquivExport := ansArquivExport + strCreditoReduzido   + '^';
           ansArquivExport := ansArquivExport + strCreditoLongo      + '^';
           ansArquivExport := ansArquivExport + strValorDebito       + '^';
           ansArquivExport := ansArquivExport + strValorCredito      + '^';
           ansArquivExport := ansArquivExport + strCodigoHistorico   + '^';
           ansArquivExport := ansArquivExport + strComplemento       + '^';
           ansArquivExport := ansArquivExport + strNaoPrimeira       + '^';
           ansArquivExport := ansArquivExport + strNomeContaDebito   + '^';
           ansArquivExport := ansArquivExport + strNomeContaCredito  + '^';
           ansArquivExport := ansArquivExport + strTextoCodHistorico + '^';
           ansArquivExport := ansArquivExport + strValorPartida      + '^"';
           Writeln(ArquivoTexto,ansArquivExport);
           //.................................................................
           //-------------------------------------------------
           end
         end;
       end;
     SaldoFinal:
       begin   //curSaldFinDebPC
         //...........................................................
         curInicDebPC     := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldInicDeb').AsCurrency;
         curInicCredPC    := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldInicCred').AsCurrency;
         curMovDebPC      := DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovDeb').AsCurrency;
         curMovCredPC     := DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovCred').AsCurrency;
         curSaldFinDebPC  := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldFinDeb').AsCurrency;
         curSaldFinCredPC := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldFinCred').AsCurrency;
         //.................................................................
         if curSaldFinDebPC > 0 then  // Lan�amento d�bito
         begin
           intNumeracaoClave    := intNumeracaoClave + 1;
           strClave             := IntToStr(intNumeracaoClave);
           strDataLancam        := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
           strDebitoReduzido    := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
           strDebitoLongo       := Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
           strCreditoReduzido   := '0';
           strCreditoLongo      := '*';
           strValorDebito       := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curSaldFinDebPC));
           strValorCredito      := '0';
           strCodigoHistorico   := '0';
           strComplemento       := strComplementoDigitado;
           strNaoPrimeira       := '1';
           strNomeContaDebito   := Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
           strNomeContaCredito  := '*';
           strTextoCodHistorico := '-';
           strValorPartida      := CalamGeral.ConvertPontoParaVirgulaEmValorMonetario(strValorDebito);   //mudar ponto para virgula
           //-------------------------------------------------
            ansArquivExport := '';
            ansArquivExport := '"';
            //.................................................................
            ansArquivExport := ansArquivExport + strClave             + '^';
            ansArquivExport := ansArquivExport + strDataLancam        + '^';
            ansArquivExport := ansArquivExport + strDebitoReduzido    + '^';
            ansArquivExport := ansArquivExport + strDebitoLongo       + '^';
            ansArquivExport := ansArquivExport + strCreditoReduzido   + '^';
            ansArquivExport := ansArquivExport + strCreditoLongo      + '^';
            ansArquivExport := ansArquivExport + strValorDebito       + '^';
            ansArquivExport := ansArquivExport + strValorCredito      + '^';
            ansArquivExport := ansArquivExport + strCodigoHistorico   + '^';
            ansArquivExport := ansArquivExport + strComplemento       + '^';
            ansArquivExport := ansArquivExport + strNaoPrimeira       + '^';
            ansArquivExport := ansArquivExport + strNomeContaDebito   + '^';
            ansArquivExport := ansArquivExport + strNomeContaCredito  + '^';
            ansArquivExport := ansArquivExport + strTextoCodHistorico + '^';
            ansArquivExport := ansArquivExport + strValorPartida      + '^"';
            Writeln(ArquivoTexto,ansArquivExport);
         end
         else
         begin
           if curSaldFinCredPC > 0 then  // Lancamento Credito
           begin
           //-------------------------------------------------
            intNumeracaoClave    := intNumeracaoClave + 1;
            strClave             := IntToStr(intNumeracaoClave);
            strDataLancam        := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
            strDebitoReduzido    := '0';
            strDebitoLongo       := '*';
            strCreditoReduzido   := DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
            strCreditoLongo      := Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
            strValorDebito       := '0';
            strValorCredito      := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curSaldFinCredPC));
            strCodigoHistorico   := '0';
            strComplemento       := strComplementoDigitado;
            strNaoPrimeira       := '1';
            strNomeContaDebito   := '*';
            strNomeContaCredito  := Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
            strTextoCodHistorico := '-';
            strValorPartida      := CalamGeral.ConvertPontoParaVirgulaEmValorMonetario(strValorCredito);;
            //-------------------------------------------------
            ansArquivExport := '';
            ansArquivExport := '"';
            //.................................................................
            ansArquivExport := ansArquivExport + strClave             + '^';
            ansArquivExport := ansArquivExport + strDataLancam        + '^';
            ansArquivExport := ansArquivExport + strDebitoReduzido    + '^';
            ansArquivExport := ansArquivExport + strDebitoLongo       + '^';
            ansArquivExport := ansArquivExport + strCreditoReduzido   + '^';
            ansArquivExport := ansArquivExport + strCreditoLongo      + '^';
            ansArquivExport := ansArquivExport + strValorDebito       + '^';
            ansArquivExport := ansArquivExport + strValorCredito      + '^';
            ansArquivExport := ansArquivExport + strCodigoHistorico   + '^';
            ansArquivExport := ansArquivExport + strComplemento       + '^';
            ansArquivExport := ansArquivExport + strNaoPrimeira       + '^';
            ansArquivExport := ansArquivExport + strNomeContaDebito   + '^';
            ansArquivExport := ansArquivExport + strNomeContaCredito  + '^';
            ansArquivExport := ansArquivExport + strTextoCodHistorico + '^';
            ansArquivExport := ansArquivExport + strValorPartida      + '^"';
            Writeln(ArquivoTexto,ansArquivExport);
           end;
         end;
         //.................................................................
       end;
     else
          begin

          end;
     end;

     //===========================================================
     strClave             := '';
     strDataLancam        := '';
     strDebitoReduzido    := '';
     strDebitoLongo       := '';
     strCreditoReduzido   := '';
     strCreditoLongo      := '';
     strValorDebito       := '';
     strValorCredito      := '';
     strCodigoHistorico   := '';
     strComplemento       := '';
     strNaoPrimeira       := '';
     strNomeContaDebito   := '';
     strNomeContaCredito  := '';
     strTextoCodHistorico := '';
     strValorPartida      := '';

     DataModule1Basico.SQLDataSetPlanCont.Next;
   end;

   FreeAndNil(CalamGeral);
   CloseFile(ArquivoTexto);

end;




function TPlanoContas.TestarGerarPeriodo: Integer;
begin
  TestarGerarPeriodo := 0;

  DataModule1Basico.SQLDataSetPlanCont.Close;
  DataModule1Basico.SQLDataSetPlanCont.CommandText := 'Select * from planodecontas where saldoiniciacao > 0';
  DataModule1Basico.SQLDataSetPlanCont.Open;

  if DataModule1Basico.SQLDataSetPlanCont.IsEmpty = false then
  begin
    TestarGerarPeriodo := 215; //215 � preciso gerar novamente o per�odo, pois houve modifica��es desde a �ltima vez em que o per�odo foi gerado';
  end;

  DataModule1Basico.SQLDataSetPlanCont.Close;
  DataModule1Basico.SQLDataSetPlanCont.CommandText := 'select * from planodecontas';
  DataModule1Basico.SQLDataSetPlanCont.Open;

  PovoarCampos;

end;

function TPlanoContas.ForcarGerarPeriodo(strCodigoReduzido: AnsiString): Integer;
begin
  ForcarGerarPeriodo := 0;

  DataModule1Basico.SQLDataSetPlanCont.Close;
  DataModule1Basico.SQLConnection1.ExecuteDirect('UPDATE planodecontas SET saldoiniciacao = 1 where codigoreduzido = ' + Trim(strCodigoReduzido));
  DataModule1Basico.SQLDataSetPlanCont.Open;

  DataModule1Basico.SQLDataSetPlanCont.Close;
  DataModule1Basico.SQLDataSetPlanCont.CommandText := 'select * from planodecontas';
  DataModule1Basico.SQLDataSetPlanCont.Open;

  PovoarCampos;


end;

function TPlanoContas.LimparForcarGerarPeriodo: Integer;
begin
  LimparForcarGerarPeriodo := 0;

  DataModule1Basico.SQLDataSetPlanCont.Close;
  DataModule1Basico.SQLConnection1.ExecuteDirect('UPDATE planodecontas SET saldoiniciacao = 0 ');
  DataModule1Basico.SQLDataSetPlanCont.Open;

  DataModule1Basico.SQLDataSetPlanCont.Close;
  DataModule1Basico.SQLDataSetPlanCont.CommandText := 'select * from planodecontas';
  DataModule1Basico.SQLDataSetPlanCont.Open;

  PovoarCampos;

end;

function TPlanoContas.ForcarGerarPeriodoGlobalmente: Integer;
begin
  ForcarGerarPeriodoGlobalmente := 0;

  DataModule1Basico.SQLDataSetPlanCont.Close;
  DataModule1Basico.SQLConnection1.ExecuteDirect('UPDATE planodecontas SET saldoiniciacao = 1 ');
  DataModule1Basico.SQLDataSetPlanCont.Open;

  DataModule1Basico.SQLDataSetPlanCont.Close;
  DataModule1Basico.SQLDataSetPlanCont.CommandText := 'select * from planodecontas';
  DataModule1Basico.SQLDataSetPlanCont.Open;

  PovoarCampos;

end;

function TPlanoContas.ObterCodigoReduzidoApartirDoCodigoContabil(
  strCodigoContabil: AnsiString): Integer;
begin
  strCodigoContabil := Trim(strCodigoContabil);
  if DataModule1Basico.ClientDataSetPlanCont.Locate('CodigoDeClassificacao',strCodigoContabil,[loCaseInsensitive]) = true then
  begin
     ObterCodigoReduzidoApartirDoCodigoContabil :=
        DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoReduzido').AsInteger;
     PovoarCampos;
  end
  else
  begin
     {'204 C�digo Cont�bil N�O encontrado';}
     ObterCodigoReduzidoApartirDoCodigoContabil:= -204;
  end;

end;

function TPlanoContas.ObterCodigoContabilApartirDoCodigoReduzido(
  strCodigoReduzido: AnsiString): Ansistring;
begin
  //strCodigoContabil := Trim(strCodigoContabil);
  if DataModule1Basico.ClientDataSetPlanCont.Locate('CodigoReduzido',Trim(strCodigoReduzido),[loCaseInsensitive]) = true then
  begin
     ObterCodigoContabilApartirDoCodigoReduzido :=
        DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoDeClassificacao').AsString;
     PovoarCampos;
  end
  else
  begin
     {'200 Codigo Reduzido N�O encontrado';}
     ObterCodigoContabilApartirDoCodigoReduzido:= '-200';
  end;
end;

function TPlanoContas.FiltrarPorCodigoContabil(
  strFiltroSQL: AnsiString): Integer;
begin
   DataModule1Basico.SQLDataSetPlanCont.Active := false;

  DataModule1Basico.SQLDataSetPlanCont.CommandText := strFiltroSQL;//'Select * From PlanoDeContas Order By codigodeclassificacao';
  DataModule1Basico.SQLDataSetPlanCont.Active := true;

  DataModule1Basico.ClientDataSetPlanCont.Active := false;
  DataModule1Basico.ClientDataSetPlanCont.Active := true;

  PovoarCampos;

end;




function TPlanoContas.VerSeTemContaFilho( strCodigoClassificacaoPai: AnsiString): Integer;
var
  strSQL: AnsiString;
  strCodigoClassificacao: AnsiString;
  intContaRegistro: Integer;

begin
  VerSeTemContaFilho     := 0;
  intContaRegistro       := 0;
  strCodigoClassificacao := '';
  strCodigoClassificacao := strCodigoClassificacaoPai + '.%';

  //select * from planodecontas
  //where codigodeclassificacao like '6.1.1.%'
  //order by codigoreduzido

  strSQL := '';
  strSQL := strSQL + 'select * from planodecontas';
  strSQL := strSQL + ' where codigodeclassificacao like ' + QuotedStr(strCodigoClassificacao);  //6.1.1.%'

  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Close;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandText := strSQL; //'select max(codigoreduzido) from planodecontas';
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Open;

  DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Refresh;
  intContaRegistro := DataModule1AuxiliarCLX.ClientDataSetPlanContAux.RecordCount;

  if intContaRegistro > 0 then
  begin
    //TextoDeErro := '216 A Conta que se pretende excluir tem Conta subordinada';
    VerSeTemContaFilho := 216;
  end
  else
  begin
    VerSeTemContaFilho := 0;
  end;


  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Close;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandText := 'select * from planodecontas order by codigoreduzido';
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Open;

end;


function TPlanoContas.VerificarConsistenciaPlanoContas: AnsiString;
var
   strCodigoContabilPai: AnsiString;
   intIteracoes:         Integer;
   intGrauCalculado:     Integer;
   strMensagemDeErro:    AnsiString;
   vbCrLf:          AnsiString;

begin
  vbCrLf := #13+#10;
   VerificarConsistenciaPlanoContas := '0';

   DataModule1Basico.ClientDataSetPlanCont.Refresh;

   if (DataModule1Basico.ClientDataSetPlanCont.Bof = true) and
      (DataModule1Basico.ClientDataSetPlanCont.Eof = true) then
   begin
      //('206 A tabela PlanoDeContas est� vazia');
      VerificarConsistenciaPlanoContas := 'A tabela PlanoDeContas est� vazia';
      exit;
   end;

   //------------------------ Verificar se existe conta pai -----------------
   DataModule1Basico.ClientDataSetPlanCont.First;

   strMensagemDeErro := '';
   intIteracoes := 0;
   while DataModule1Basico.ClientDataSetPlanCont.Eof = false do
   begin
     if(Trim(DataModule1Basico.ClientDataSetPlanCont.FieldByName('TipoDeConta').AsString) ) = 'R'  then
     begin
     end
     else
     begin
       strCodigoContabilPai := DeterminarCodContabilPai(Trim(DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoDeClassificacao').AsString) );
       if DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Locate('CodigoDeClassificacao',strCodigoContabilPai,[loCaseInsensitive]) = true then
       begin
          //VerificarConsistenciaPlanoContas := '0';
       end
       else
       begin
           strMensagemDeErro := strMensagemDeErro + 'Erro na Conta de Codigo Reduzido '
           + IntToStr(DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoReduzido').AsInteger)
           + ' Codigo Contabil Pai n�o encontrado - conta orf� ' + vbCrLf;
         //VerificarConsistenciaPlanoContas:= strMensagemDeErro;
         //Exit;
       end;
     end;
     intIteracoes := intIteracoes + 1;
     //if intIteracoes > 5 then exit;
     //......................................................
     if Length(strMensagemDeErro) > 1000 then
     begin
       strMensagemDeErro := strMensagemDeErro +  vbCrLf
         + ' Primeira fase: Verificar se h� conta Pai' + vbCrLf
         + ' H� mais erros - corrija estes primeiro, e depois reaplique o Teste' + vbCrLf;
       //Exit;
     end;
    //------------------------------------------------

     DataModule1Basico.ClientDataSetPlanCont.Next;
   end;

   //--------------------------- Verificar se grau est� correto ----------------
   //DeterminarOGrauDaConta  
   DataModule1Basico.ClientDataSetPlanCont.First;
   intGrauCalculado := 0;
   intIteracoes := 0;
   while DataModule1Basico.ClientDataSetPlanCont.Eof = false do
   begin
     intGrauCalculado := DeterminarOGrauDaConta(DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoDeClassificacao').AsString);
     if intGrauCalculado = DataModule1Basico.ClientDataSetPlanCont.FieldByName('Grau').AsInteger then
     begin
        //VerificarConsistenciaPlanoContas := '0';
     end
     else
     begin
       //'204 C�digo Cont�bil N�O encontrado');
       strMensagemDeErro := strMensagemDeErro + 'Erro na Conta de Codigo Reduzido '
           + IntToStr(DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoReduzido').AsInteger)
           + ' C�digo do Grau ERRADO '
           + ' Grau registrado: ' + IntToStr(DataModule1Basico.ClientDataSetPlanCont.FieldByName('Grau').AsInteger)
           + ' Grau Calculado: '  + IntToStr(intGrauCalculado) + vbCrLf;
       //VerificarConsistenciaPlanoContas:= strMensagemDeErro;
       //Exit;
     end;

     intIteracoes := intIteracoes + 1;
     //if intIteracoes > 5 then exit;
     //......................................................
     if Length(strMensagemDeErro) > 1000 then
     begin
       strMensagemDeErro := strMensagemDeErro +  vbCrLf
         + ' Segunda fase: Verificar recalculando o Grau da Conta' + vbCrLf
         + ' H� mais erros - corrija estes primeiro, e depois reaplique o Teste' + vbCrLf;
       //Exit;
     end;
    //------------------------------------------------

     DataModule1Basico.ClientDataSetPlanCont.Next;
   end;
   if strMensagemDeErro = '' then strMensagemDeErro := '0';
   VerificarConsistenciaPlanoContas:= strMensagemDeErro;

   //---------------------------------------------------------------------------
(*
var
   strCodigoContabilPai: AnsiString;

begin     
   VerificarConsistenciaPlanoContas := 0;

   DataModule1Basico.ClientDataSetLancam.Refresh;
   if (DataModule1Basico.ClientDataSetLancam.Bof = true) and
      (DataModule1Basico.ClientDataSetLancam.Eof = true) then
   begin
      //'206 A tabela PlanoDeContas est� vazia';
      VerificarConsistenciaPlanoContas := 206;
      exit;
   end;
   DataModule1Basico.ClientDataSetLancam.First;

   while DataModule1Basico.ClientDataSetLancam.Eof = false do
   begin
     if(DeterminarCodContabilPai(Trim(DataModule1Basico.ClientDataSetLancam.FieldByName('TipoDeConta').AsString) ) = 'R' )then
     begin
       strCodigoContabilPai := DeterminarCodContabilPai(Trim(DataModule1Basico.ClientDataSetLancam.FieldByName('CodigoDeClassificacao').AsString) );

     end;
      DataModule1Basico.ClientDataSetLancam.Next;
   end;
*)


end;


function TPlanoContas.ObterNomeDaContaDoCodigoReduzido(
  strCodigoReduzido: AnsiString): AnsiString;
begin
//ottto

  if DataModule1Basico.ClientDataSetPlanCont.Locate('CodigoReduzido',Trim(strCodigoReduzido),[loCaseInsensitive]) = true then
  begin
     ObterNomeDaContaDoCodigoReduzido := DataModule1Basico.ClientDataSetPlanCont.FieldByName('NomeDaConta').AsString;
     PovoarCampos;
  end
  else
  begin
     {218 Nome da Conta para o Codigo Reduzido Pesquisado n�o encontrado'}
     ObterNomeDaContaDoCodigoReduzido := '-218';
  end;

end;

//--------------------------------------------------------------------
function TPlanoContas.ApurarSaldoFinalTotalAnaliticas: Currency;
var
  strConsultaSQL: AnsiString;

begin
  //---------------------------------------------------------
  {
select sum(saldfindeb) - sum(saldfincred) as saldo
from planodecontas
where tipodeconta = 'A'
and (codigodeclassificacao like '3%' or codigodeclassificacao like '4%')
  }

  ApurarSaldoFinalTotalAnaliticas := 0;

  strConsultaSQL := '';
  strConsultaSQL := 'select sum(saldfindeb) - sum(saldfincred) as saldo from planodecontas';
  strConsultaSQL := strConsultaSQL + ' where tipodeconta = ' + QuotedStr('A');
  strConsultaSQL := strConsultaSQL + ' and (codigodeclassificacao like ' + QuotedStr('3%') + ' or codigodeclassificacao like ' + QuotedStr('4%') + ')';

  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Close;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandType := ctQuery;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandText := strConsultaSQL;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Open;

  DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Close;
  DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Open;
  DataModule1AuxiliarCLX.ClientDataSetPlanContAux.First;

  ApurarSaldoFinalTotalAnaliticas :=
    DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldo').AsCurrency; //[1].AsCurrency;

  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Close;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandType := ctQuery;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandText := 'Select * From PlanoDeContas where tipodeconta = ''A'' Order By codigodeclassificacao';
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Open;



end;

//---------------------------------------------------------------------
//function TPlanoContas.ApurarSaldoFinalCreditoTotalAnaliticas: Currency;
//begin
  //---------------------------------------------------------
  //strLinhasSql = "select * from planodecontas where tipodeconta = 'A' and (codigodeclassificacao like '3*' or codigodeclassificacao like '4*')"
  //datPlanoContas.RecordSource = strLinhasSql
  //datPlanoContas.Refresh
  //--------------------------------------------------------
  {
select sum(saldfindeb)as SomaFinDeb, sum(saldfincred) as SomaFinCred,sum(saldfindeb) - sum(saldfincred) as saldo
from planodecontas
where tipodeconta = 'A'
and (codigodeclassificacao like '3%' or codigodeclassificacao like '4%')
  }

//end;
//---------------------------------------------------------------------

function TPlanoContas.FiltrarClasses3e4: integer;
var
  strConsultaSQL: AnsiString;

begin
  //---------------------------------------------------------
  FiltrarClasses3e4 := 0;

  strConsultaSQL := '';
  strConsultaSQL := 'select * from planodecontas';
  strConsultaSQL := strConsultaSQL + ' where tipodeconta = ' + QuotedStr('A');
  strConsultaSQL := strConsultaSQL + ' and (codigodeclassificacao like ' + QuotedStr('3%') + ' or codigodeclassificacao like ' + QuotedStr('4%') + ')';

  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Close;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandType := ctQuery;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandText := strConsultaSQL;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Open;

  DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Close;
  DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Open;


end;

//--------------------------------------------------------------------
function TPlanoContas.GerarCorpoDoRelatorio(
   strLinhasSQL ,
   strLinhas: AnsiString): Integer;
var
  strLinha: AnsiString;

  ArquivoTexto:    TextFile;
  strFileName:     AnsiString;
  ansArquivExport: AnsiString;
  intLenImprimeHist: Integer;
  intI:              Integer;
  strCarac:          AnsiString;
  intStatus:         Integer;
  strToken:          AnsiString;

  intMaxLinhas:      Integer;
  intCodigo:         Integer;

begin
  GerarCorpoDoRelatorio := 0;

  intMaxLinhas := StrToInt(Trim(strLinhas));

  If intMaxLinhas < 1 Then
  begin
    //'23. MaxLinhas � menor do que 1;
    GerarCorpoDoRelatorio := 23;
    Exit;
  End;

  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Close;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandType := ctQuery;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandText := strLinhasSql;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Open;

  DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Close;
  DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Open;

  //--------------------------------------------------------
  //memPlanoContas.Font.Name := 'Courier New';
  //memPlanoContas.Font.Size := 7;
  //memPlanoContas.Text      := '';

  If (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Bof = True) And
     (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Eof = True) Then
  begin
     //'206 A tabela PlanoDeContas est� vazia';
     GerarCorpoDoRelatorio := 206;
     Exit;
  End;

  ansArquivExport := '';
  if intMaxLinhas = 60 then
  begin
    AssignFile(ArquivoTexto,'RelPContMatric.txt');
  end
  else
  begin
    if intMaxLinhas > 60 then
    begin
      AssignFile(ArquivoTexto,'RelPContGrafic.txt');
    end
    else
    begin
      //'24. MaxLinhas � menor do que 60'
      GerarCorpoDoRelatorio := 24;
      Exit;
    end;
  end;
  Rewrite(ArquivoTexto);

  DataModule1AuxiliarCLX.ClientDataSetPlanContAux.First;
//Format('%8.2f', [123.456])
  While DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Eof = false do
  begin
    intCodigo := DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('codigoreduzido').AsInteger;
    strLinha := '';
    strLinha := strLinha
      + Format('%5d',[intCodigo])      //DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('codigoreduzido').AsString
      + #9  + DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('tipodeconta').AsString
      + #9  + DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('codigodeclassificacao').AsString
      + #9  + DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('nomedaconta').AsString
      + #9  + DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('grau').AsString;
      //+ #13 + #10;

      //Writeln(strLinha);
      Writeln(ArquivoTexto, strLinha);
    //'---------------------------------------
    DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Next
  end;

  CloseFile(ArquivoTexto);

(*
    SalvarTexto := 0;
  ansArquivExport := '';
  AssignFile(ArquivoTexto,'RelHist.txt');
  Rewrite(ArquivoTexto);
  intLenImprimeHist := Length(strImprimeHistorico);
  if intLenImprimeHist < 1 then
  begin
    //'109 O Texto est� vazio'
    SalvarTexto := 109;
    Exit;
  end;
  intI      := 0;
  strCarac  := '';
  intStatus := 0;
  strToken  := '';
  for intI := 1 to intLenImprimeHist do
  begin
    strCarac := Copy(strImprimeHistorico,intI,1);
        Write(ArquivoTexto, strCarac);
  end;
  CloseFile(ArquivoTexto);
*)

  //  strFileName = 'RelPCont.txt';


end;

function TPlanoContas.Cabecalho(intNumPag: Integer):  AnsiString; //Integer;
var
  strImprimePlanCont: AnsiString;

begin
   Cabecalho := ''; //0;
   strImprimePlanCont := '';

   strImprimePlanCont :=
      #13 + #10
    + DataModule1Basico.ClientDataSetParamFixos.FieldByName('nomeempresa').AsString
    + StringOfChar(' ', 30) //String(30, ' ')
    + 'PLANO DE CONTAS' + StringOfChar(' ', 20)
    + StringOfChar(' ', 7) + 'PAG. '
    + IntToStr(intNumPag) + #13 + #10 + #13 + #10
    + 'REDUZ TIPO         CLASSIF  NOME  E GRAU'
    + #13 + #10 + #13 + #10;

    Cabecalho := strImprimePlanCont;
    //'220 Erro ao Geral Cabe�alho'

end;
//------------------------------------------------------------------------------
function TPlanoContas.RecuperarTextoImpressao(intMaxLinhas: Integer): AnsiString;
var
  ArquivoTexto:      TextFile;
  strFileName:       AnsiString;
  strLinhaRecup: AnsiString;
  strPlanContRecup: AnsiString;

begin
  RecuperarTextoImpressao := '';

  if intMaxLinhas > 60 then
  begin
    AssignFile(ArquivoTexto,'RelPContGrafic.txt');
  end
  else
  begin
    if intMaxLinhas = 60 then
    begin
      AssignFile(ArquivoTexto,'RelPContMatric.txt');
    end
    else
    begin
      RecuperarTextoImpressao := 'Erro na gera��o do Relat�rio - Linhas = ' + IntToStr(intMaxLinhas);
    end;
  end;

  Reset(ArquivoTexto);

  strPlanContRecup := '';
  while not Eof(ArquivoTexto) do
  begin
    Readln(ArquivoTexto, strLinhaRecup);
    strPlanContRecup := strPlanContRecup + strLinhaRecup + #13 + #10;
  end;
  RecuperarTextoImpressao := strPlanContRecup;

  CloseFile(ArquivoTexto);

end;

function TPlanoContas.ImpressoraGrafica(intMaxLinhas: Integer): Integer;
var
  ArquivoTexto:      TextFile;
  strFileName:       AnsiString;
  strLinhaRecup:     AnsiString;
  strPlanContRecup:  AnsiString;
  intNumPagina:      Integer;
  intNumLinha:       Integer;
  intErro:           Integer;
  strLinha:          AnsiString;
  intLinhasMaximo:   Integer;
  //strCabecalho:      AnsiString;

begin
  ImpressoraGrafica := 0;
  intNumPagina      := 0;
  strPlanContRecup  := '';
  intNumLinha       := 0;
  intLinhasMaximo   := intMaxLinhas - 6; //5;

  AssignFile(ArquivoTexto,'RelPContGrafic.txt');
  Reset(ArquivoTexto);

  while not Eof(ArquivoTexto) do
  begin
    intNumLinha  := intNumLinha  + 1;

    Readln(ArquivoTexto, strLinhaRecup);
    strPlanContRecup := strPlanContRecup + strLinhaRecup + #13 + #10;

    if intNumLinha >= intLinhasMaximo then
    begin
      //---------------------------------------------
      intNumPagina := intNumPagina + 1;
      with Printer do
      begin
        Canvas.Font.Name := 'Courier New';
        Canvas.Font.Size := 7;

        strPlanContRecup := Cabecalho(intNumPagina) + strPlanContRecup;
        strPlanContRecup := strPlanContRecup + #13 + #10;

        BeginDoc;
        Canvas.TextRect(Rect(100,100,PageWidth-100,PageHeight-100),
                            100, 100, strPlanContRecup);
        EndDoc;
      end;
      strPlanContRecup  := '';
      intNumLinha := 0;
    end;
  end;

  // ------------- �ltima itera��o ----
  if intNumLinha > 0 then
  begin
      intNumPagina := intNumPagina + 1;
      //---------------------------------------------
      with Printer do
      begin
        Canvas.Font.Size := 7;
        Canvas.Font.Name := 'Courier New';
        strPlanContRecup := Cabecalho(intNumPagina) + strPlanContRecup + #13 + #10;;

        BeginDoc;
        Canvas.TextRect(Rect(100,100,PageWidth-100,PageHeight-100),
                        100, 100, strPlanContRecup);
        EndDoc;
      end;
      //---------------------------------------------
      intNumLinha := 0;
  end;
  //-----------------------------------

  CloseFile(ArquivoTexto);

end;


function TPlanoContas.ImpressoraMatricial(intMaxLinhas: Integer): Integer;

var
  ArquivoTexto:      TextFile;
  ImpressoraMatric:  TextFile;
  strFileName:       AnsiString;
  strLinhaRecup:     AnsiString;
  strPlanContRecup:  AnsiString;
  intNumPagina:      Integer;
  intNumLinha:       Integer;
  intErro:           Integer;
  strLinha:          AnsiString;
  intLinhasMaximo:   Integer;
  bolPrimeiraPagina: Boolean;

begin

  ImpressoraMatricial := 0;
  intNumPagina      := 0;
  strPlanContRecup  := '';
  intNumLinha       := 0;
  intLinhasMaximo   := intMaxLinhas - 6;

  AssignFile(ArquivoTexto,'RelPContMatric.txt');
  Reset(ArquivoTexto);

  AssignPrn(ImpressoraMatric);
  Rewrite(ImpressoraMatric);

  bolPrimeiraPagina := true;

  //AssignFile(ImpressoraMatric,'RelPCont60.txt');
  //Rewrite(ImpressoraMatric);

  while not Eof(ArquivoTexto) do
  begin
    intNumLinha  := intNumLinha  + 1;

    Readln(ArquivoTexto, strLinhaRecup);
    strPlanContRecup := strPlanContRecup + strLinhaRecup + #13 + #10;

    if intNumLinha >= intLinhasMaximo then
    begin
      //---------------------------------------------
      intNumPagina := intNumPagina + 1;
      strPlanContRecup := Cabecalho(intNumPagina) + strPlanContRecup;
      strPlanContRecup := strPlanContRecup;// + #13 + #10;
      Writeln(ImpressoraMatric,strPlanContRecup);
      strPlanContRecup  := '';
      Writeln(ImpressoraMatric,#12);
      intNumLinha := 0;
    end;
  end;

  // ------------- �ltima itera��o ----
  if intNumLinha > 0 then
  begin
      intNumPagina := intNumPagina + 1;
      //---------------------------------------------
      strPlanContRecup := Cabecalho(intNumPagina) + strPlanContRecup + #13 + #10;;
      strPlanContRecup := strPlanContRecup + #13 + #10;
      Writeln(ImpressoraMatric,strPlanContRecup);
      //---------------------------------------------
      Writeln(ImpressoraMatric,#12);
      intNumLinha := 0;
  end;
  //-----------------------------------
  CloseFile(ArquivoTexto);
  CloseFile(ImpressoraMatric);


end;



function TPlanoContas.VerificarSeContaExisteEAnalitca(
  strCodigoContabil: AnsiString): Integer;
var
  ansCodContabil: AnsiString;

begin
  ansCodContabil := Trim(strCodigoContabil);

  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Close;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandType := ctQuery;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandText := 'select * from planodecontas';
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Open;

  DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Close;
  DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Open;

  if DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Locate('CodigoDeClassificacao',ansCodContabil,[loCaseInsensitive]) = true then
  begin
    if (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('TipoDeConta').AsString = 'A') or
       (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('TipoDeConta').AsString = 'a') then
    begin
      VerificarSeContaExisteEAnalitca := 0;
    end
    else
    begin
      //'217 A Conta encontrada n�o � Conta Anal�tica'
      VerificarSeContaExisteEAnalitca:= 217;
    end;
  end
  else
  begin
     {'204 C�digo Cont�bil N�O encontrado';}
     VerificarSeContaExisteEAnalitca:= 204;
  end;

end;

function TPlanoContas.FiltrarClasses1e2: Integer;
var
  strConsultaSQL: AnsiString;

begin
  //---------------------------------------------------------
  FiltrarClasses1e2 := 0;

  strConsultaSQL := '';
  strConsultaSQL := 'select * from planodecontas';
  strConsultaSQL := strConsultaSQL + ' where tipodeconta = ' + QuotedStr('A');
  strConsultaSQL := strConsultaSQL + ' and (codigodeclassificacao like ' + QuotedStr('1%') + ' or codigodeclassificacao like ' + QuotedStr('4%') + ')';

  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Close;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandType := ctQuery;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandText := strConsultaSQL;
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Open;

  DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Close;
  DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Open;

  PovoarCampos;

end;

function TPlanoContas.OrdenarPorCodigoDeClassificacao: Integer;
begin
  OrdenarPorCodigoDeClassificacao := 0;

  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Active := false;

  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.CommandText := 'Select * From PlanoDeContas Order By codigodeclassificacao';
  DataModule1AuxiliarCLX.SQLDataSetPlanContAux.Active := true;

  DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Active := false;
  DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Active := true;

end;


*/



