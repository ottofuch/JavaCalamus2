package javacalamusteste;

// ULancamAux  //31-12-2006

import java.text.*;
import java.util.*;
import java.util.Date;

import java.io.*;
import java.sql.*;


/*

1) Verificar se tabela historicos est� vazia
2) Verificar se tabela PlanoDeContas est� vazia
3) Verificar se tabela LancamAux est� vazia
4) confirmar igualdade de d�bitos e cr�ditos

Verificar os tres requisitos: em ULancamAux
5) existencia do codigo do historico no Historicos //ja
   public int localizarCodigoHistorico(Connection con, int intCodHist)
   Em UHistoricos
6) no Plano de contas existencia dos codigos reduzidos - conta debitada - conta Creditada
   planoDeContas.verificarSeCodigoReduzidoExiste(conec, 200)
   Em UPlanoContas
7) CodRedDeb = 0 and CodRedCred = 0
8) Se naoprimeiraformula > 0 , * (codigo longo) ou 0 (zero, codigo reduzido) em um dos campos
   Em LancamAux

   private void   abrirTabelaLancamentos(Connection conn, String strConsultaSQL) 
   public  void   ativarConexaoFirebirdLancamAux() //Connection con)
   public  int    alterarUmCampoDeUmRegistro(Connection con, String strClave, String strCampo, String strNovoConteudo)

   public  int    alterarDoisCamposDeUmRegistro(Connection con, 
              String   strClave, 
              String   strCampo1,
              String   strCampo2,
              String   strNovoConteudo1,
              String   strNovoConteudo2)

   public  int    alterarUmRegistroEmLancamAux(Connection con,
       String strClave,             //long
       String strDataLamcam,        //String
       String strDebitoReduzido,    //long
       String strDebitoLongo,       //String
       String strCreditoReduzido,   //long
       String strCreditoLongo,      //String
       String strValorDebito,       //double
       String strValorCredito,      //double
       String strCodigoHistorico,   //int
       String strComplemento,       //String
       String strNaoPrimeira,       //long
       String strNomeContaDebito,   //String
       String strNomeContaCredito,  //String
       String strTextoCodHistorico, //String
       String strValorPartida)      //String

   public  String conferirSomaLancMultipoEmLancamAux(Connection con)
   public  long   contarLinhasTabelaLancamAux(Connection con, String strConsultaSQL) 
   public  int    copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(Connection con, String strCNPF)
   public  int    copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(Connection con, String strCNPF)
   public  int    copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(Connection con, long lngCodigoInicial, long lngCodigoFinal )

   public  int    copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliarSQL(Connection con, String strConsultaSQL )

   public  int    excluirUmRegistroDaTabelaAuxiliar(Connection con, String strClave)
   public  int    exportarTabelaAuxiliarDeLancamentos(Connection con) jw
   public  int    esvaziarTabelaAuxiliar(Connection con);            jw
   public  int    gerarDataMolde(Connection con, String strCNPF, String strDataMolde)

   public  int    gerarLancamentosDeEncerramentoLancAux(Connection con,
                        String strCodigoReduzido,
                        String strCodLongEnc,
                        String strNomeContEnc);

   public int   gravarLancamentoMultiploParaLancamentos(Connection con,
                String strInicioDoPeriodoContabil,
                String strFimDoPeriodoContabil)
   public  int    importarLancamAux(Connection con)
   //............................................
   public  int    incluirRegistro(Connection con,
       String strClave,             //long
       String strDataLamcam,        //String
       String strDebitoReduzido,    //long
       String strDebitoLongo,       //String
       String strCreditoReduzido,   //long
       String strCreditoLongo,      //String
       String strValorDebito,       //double
       String strValorCredito,      //double
       String strCodigoHistorico,   //int
       String strComplemento,       //String
       String strNaoPrimeira,       //long
       String strNomeContaDebito,   //String
       String strNomeContaCredito,  //String
       String strTextoCodHistorico, //String
       String strValorPartida)      //String
   //............................................
   public  long   obterClaveMaximaDaTabelaLancamAux(Connection con) //<<
   public  long   obterClaveMinimaDaTabelaLancamAux(Connection con) //<<
   public  long   obterCNPFDeUmRegistroDeLancamaux(Connection con)

   public  String obterDataMaximaDaTabelaLancamAux(Connection con) //<<
   public  String obterDataMinimaDaTabelaLancamAux(Connection con) //<<

   public  int    renumerarClavesLancamAux(Connection con)
   public  int    renumerarCNPFemLancamaux(Connection con)
   public  double somarColunaTabelaLancamentos(Connection con, String strConsultaSQL) 
   public  int    validarDadosLancamAux(Connection con);
   public  int    validarDadosLancamAux(Connection con, long lngSkip)
   public  int    verificarSeHaAlgumCNPFcomValorZero(con)
   public  int    VerificarSeHaApenasUmaData(Connection con)
   public  int    verificarSeHaApenasUmCNPFeMaiorQueZero(Connection con)
   public  int    verificarSeHaClavesRepetidasEmLancamaux(Connection con)
   public  int    verificarSeTodosRegistrosTemNPFnegativa(Connection con)
   public  long   verSeTabelaLancamAuxVazia(Connection con)


   // delphi ----
   function  AplicarAtualizacao: Integer;           //ok
   function  BuscarMaiorClave: Integer;     //ok
   procedure CancelarOperacao;             //ok
   procedure CancelarUpdates;              //ok
   function  ContagemDeRegistros: Integer;          //ok
   function  CopiarParaTabelaLancamentos: Integer;
   function  IncluirNaTabelaLancamentos: Integer;
   procedure EditarRegistroExistente;      //ok
   procedure ExcluirRegistro;              //ok
   function  ExclusaoInclusaoVirtualDeLancamento(strClave: AnsiString): Integer;
   function  GravarNoBancoDeDadosSemExclusoes: Integer;
   function  GerarLancamentosDeEncerramentoLancAux(strCodigoReduzido: AnsiString;
                                                   strCodLongEnc:     AnsiString;
                                                   strNomeContEnc:    AnsiString): Integer;
   procedure GravarRegistro;               //ok
   procedure IncluirRegistroNovo;          //ok      //desdobrar em fun��es
   function  LocalizarClave(strClave: AnsiString): Integer; //
   procedure MoverFimTabela;               //ok
   procedure MoverInicioTabela;            //ok
   procedure MoverRegistroAnterior;        //ok
   procedure MoverRegistroSeguinte;        //ok
   procedure PovoarCampos;                 //ok
   //............................................
   procedure  PreencherRegistro(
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
   procedure RefrescarDataSetProvider;     //ok
   procedure ReverterRegistro;             //ok
   function  SomaDebitoContaEncerramento(strCodigoReduzido: AnsiString): Currency;
   function  SomaCreditoContaEncerramento(strCodigoReduzido: AnsiString): Currency;
   function  SomarDebitos: Currency;
   function  SomarCreditos: Currency;
   function  TextoDeErro(intCodErro: Integer):  AnsiString;  //ok
   function  verificarSeHaApenasUmCNPFeDiferenteDeZero: Integer;
   function  VerificarSeHaApenasUmaData: Integer;
   function  VerificarSeHaApenasUmCNPF: Integer;
   function VerSeTabelaVazia: Boolean;             
   public double verSeTabelaLancamAuxVazia(Connection con)

*/

public class ULancamAux
{
   static String etiqueta = "ULancamAux.java 04-05-2005";
   Connection conn = null;
   String strConsultaSQL = "";

   PlanoDeContasTableData m_dataPC         = new PlanoDeContasTableData(); 
   HistoricosTableData    m_HistoricosData = new HistoricosTableData();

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
   public ULancamAux(Connection con )
   {
      conn = con;
      String strConsultaSQL;
      strConsultaSQL = "select * from lancamaux;";

      if(conn == null)
      {
        System.out.println("2a. ULancamAux conn igual null");
        ativarConexaoFirebirdLancamAux();
      }
      else
      {
        System.out.println("2b. ULancamAux conn NOT igual null");
      }
      //.....................................
      strConsultaSQL = "SELECT * from planodecontas order by codigoreduzido";
      try
      {          
        //System.out.println("ULancamAux Construtor antes de RetrieveDataPCLTD");
        m_dataPC.retrieveDataPCLTD(strConsultaSQL,conn);
      }
      catch(Exception ex)
      {
        System.out.println("Erro recuperando dados: " + ex.getMessage());
      }
      //-----------------------------------------------
      //..........................................
      strConsultaSQL = "Select * from historicos";
      try
      {          
        m_HistoricosData.retrieveDataHistoricosLTD(strConsultaSQL, conn);
      }
      catch(Exception ex)
      {
        System.out.println("Historicos -- Erro recuperando dados: " + ex.getMessage());
      }
      //-----------------------------------------------

      //...........................................

      


   }

   public ULancamAux()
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

   public ULancamAux(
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

      System.out.println("ULancamAux - Entrando em abrirTabelaLancamentos()");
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

          //System.out.println(linha);
        }

        System.out.println("select realizado\n");
      }

      catch(SQLException e)
      {
        System.out.println("SQL Exception... 1. Erro dos Bravos no PlanoDeContas");
       e.printStackTrace();
      }
   }


   //------------------ verSeTabelaLancamAuxVazia -----------
  
   public long verSeTabelaLancamAuxVazia(Connection con)
   {
      long lngErro = 0;
      if(con == null)
      { 
         //System.out.println("verSeTabelaLancamAuxVazia conn = null ");
         ativarConexaoFirebirdLancamAux();
      }
      strConsultaSQL = "Select count(clave) from lancamaux"; 
      lngErro = contarLinhasTabelaLancamAux(con, strConsultaSQL);
      return lngErro;
   }
   //------------------- contar linhas -------------

   public long contarLinhasTabelaLancamAux(Connection con, String strConsultaSQL) 
   {
      if(conn == null)
      { 
         //System.out.println("###### conn = null #####");
         ativarConexaoFirebirdLancamAux();
      }
      //System.out.println("ULancamAux - Entrando em somarColunaTabelaLancamentos()");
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
        System.out.println("SQL Exception... 2. Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      }
      return lngContagem;

   }

   //--------------------- somar uma coluna ------------
   public double somarColunaTabelaLancamentos(Connection con, String strConsultaSQL) 
   {

      if(conn == null)
      { 
        //System.out.println("somarColunaTablaLancamentos ###### conn = null #####");
        ativarConexaoFirebirdLancamAux();
      }

      //System.out.println("ULancamAux - Entrando em somarColunaTabelaLancamentos()");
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
        System.out.println("SQL Exception... 3. Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      }
      return dblSoma;

   }
  
  //==================================================
  public int exportarTabelaAuxiliarDeLancamentos(Connection con)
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

     strConsultaSQL = "select * from lancamaux";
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
         //System.out.println("conn diferente de null");
       }  //fim if..else
       //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
       String strDataLancamJava  = "";
       String strDataLancamWin   = "";
       String strDataJavaInicio  = "";
       String strValorDebitoVg   = "";
       String strValorCreditoVg  = "";

       //......................................................
       UCalamGeral calamgeral = new UCalamGeral();

       String strValorPartidaComVirgula = "";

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

          strValorPartidaComVirgula = rs.getString("VALORPARTIDA").trim();
          strValorPartidaComVirgula = calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorPartidaComVirgula);
  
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
                         //rs.getString("VALORPARTIDA").trim()        +
                         strValorPartidaComVirgula                  +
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
       System.out.println("(2) SQL Exception... 4. Erro dos Bravos");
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

   //======================== esvaziarTabelaAuxiliar ======= 

   public int  esvaziarTabelaAuxiliar(Connection con)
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
         //.............................................
         //strConsultaSQL = "DELETE FROM LancamAux";
         //Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
         //int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         //System.out.println("Executou DELETE FROM LancamAux");
         //.............................................
   
       } 
       else
       {
         //System.out.println("conn diferente de null");
       }  //fim if..else
       //......................................................
       strConsultaSQL = "DELETE FROM LancamAux";
       Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       int intUpdateCount = stm.executeUpdate(strConsultaSQL);

       System.out.println(" >>>>>>>>>>> Executou DELETE FROM LancamAux >>>>>>>>>>>");
       //.............................................

     }  //Fim Try

     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

     return (intErro);


   }

  //------------------- excluir um Registro da Tabela Auxiliar ------------
   public int excluirUmRegistroDaTabelaAuxiliar(Connection con, String strClave)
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
       strConsultaSQL = "DELETE FROM LancamAux WHERE CLAVE = " + strClave;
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


   }


  //Fim exclurUmRegistro 
  //================== importarLancamAux =================

  public int importarLancamAux(Connection con)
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
         //.............................................
         //strConsultaSQL = "DELETE FROM LancamAux";
         //Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
         ////ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
         //int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         //.............................................
   
       } 
       else
       {
         //System.out.println("conn diferente de null");
       }  //fim if..else
       //......................................................
       //UCalamGeral calamgeral = new UCalamGeral();

     }  //Fim Try

     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

    //------------------------------
    byte buff[] = new byte[1];
    try 
    {
      InputStream fileIn = new FileInputStream("Lancamen.txt");
      while(( /*intI = */ fileIn.read(buff)) != -1)
      {
        String strCaractere = new String(buff);
        if(strCaractere.equals("\n") == true)
        {
//          System.out.println(strLinha);

//==============================
if(strLinha.equals("") == true || strLinha.equals("\n") == true) 
{
   System.out.println("strLinha: |" + strLinha + "|");
}
else
{

//==============================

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

         //.............................................
         strConsultaSQL = "INSERT INTO LANCAMAUX VALUES ("
           + "'" + strCLAVE               + "',"
           + "'" + strDataLancamWin       + "',"
           + "'" + strDEBITOREDUZIDO      + "',"
           + "'" + strDEBITOLONGO         + "',"
           + "'" + strCREDITOREDUZIDO     + "',"
           + "'" + strCREDITOLONGO        + "',"
           + "'" + strValorDebitoVg       + "',"
           + "'" + strValorCreditoVg      + "',"
           + "'" + strCODIGOHISTORICO     + "',"
           + "'" + strCOMPLEMENTO         + "',"
           + "'" + strNAOPRIMEIRAFORMULA  + "',"
           + "'" + strNOMECONTADEBITO     + "',"
           + "'" + strNOMECONTACREDITO    + "',"
           + "'" + strTEXTOCODIGOHISTORIO + "',"
           + "'" + strVALORPARTIDA        + "')";
         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos");
           System.out.println("strLinha: |" + strLinha + "|");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }
         //.............................................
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
//          System.out.println(strLinhaTokens);   
//          System.out.println("------------------------------------------");
          //..........................................
          strLinha = "";
//==============================
} // strLinha vazio
//=============================

        }
        else
        {
          if(strCaractere.equals("\"") == true || strCaractere.equals("\r"))
          {
          }
          else
          { 
            if(strCaractere.equals("\'"))
            {
              strLinha += "\'\'";
            }
            else
            {
              strLinha += strCaractere;
            } 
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


  //=======================================================
  public int validarDadosLancamAux(Connection con, long lngSkip)
  {
    int intErro            = 0; 
    int intContagemDeErros = 0;
    String strLinha        = "";
    String strLinhaTokens  = ""; 
    String strToken        = "";
    int intI               = 0;
    StringTokenizer stTokenizer;
    int intContaTokens     = 0;
    int intCaractereExportar   = 0;

    FileOutputStream fout = null;

    //---------------------- Abrir arquivo de saida ---------------------     
    try
    {
      fout = new FileOutputStream("ErrosImp.txt");
    }
    catch(FileNotFoundException e)
    {
      intContagemDeErros += 1;
      System.out.println("Erro ao tentar abrir o arquivo <ErrosImp.txt>");
    }
    //-------------------------------------------------------------------


    UCalamGeral calamgeral = new UCalamGeral();
     //-------------------- Acessando o Firebird ----------------------------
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
              System.out.println("1. ULancamAux PlanoDeContasTableData conn igual null");
            }
            else
            {
              System.out.println("2. ULancamAux PlanoDeContasTableData conn NOT igual null");
            }
            new UPlanoContas(conn);      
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
       System.out.println("(3) SQL Exception... ULancamAux PlanoDeContasTableData ... 8. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

    //##################################################################
    //5) existencia do codigo do historico no Historicos //ja
    //   public int localizarCodigoHistorico(Connection con, int intCodHist)
    //   Em UHistoricos
    //6) no Plano de contas existencia dos codigos reduzidos - conta debitada - conta Creditada
    //   planoDeContas.verificarSeCodigoReduzidoExiste(conec, 200)
    //   Em UPlanoContas
    //
    // Historico existe
    // Conta existe
    // N�o existe ao mesmo tempo codred debito e credito igual a zero
    // N�o existe ao mesmo tempo codlong debito e credito igual a *
    // CNPF > 0 n�o existem ao mesmo tempo debito e credito:
    //   1. code red: um tem que ser 0
    //   2. codigo longo: um tem que ser *
    //   3. valordebito: um tem que ser zero
    //   4. valorcredito: um tem que ser zero
    // A data tem que estar dentro do per�odo cont�bil

    UHistoricos  historicos      = new UHistoricos();
    UPlanoContas planocontas     = new UPlanoContas();

    String strClave              = "";
    int    intErroBatimento      = 0;
    String strErroBatimento      = "";
    int    intCodigoHistorico    = 0;
    int    intDebitoReduzido     = 0;
    int    intCreditoReduzido    = 0;
    long   lngNaoPrimeiraFormula = 0;

    String strDebitoLongo        = "";
    String strCreditoLongo       = "";
    double dblValorDebito        = 0;
    double dblValorCredito       = 0;
    String strNomeContaDebito    = ""; 
    String strNomeContaCredito   = "";

    String strComplemento         = "";
    String strTextoCodigoHistorio = "";
    String strValorPartida        = "";

    String strLinhaDeErros        = "Erros Sem�nticos na Importa��o de Lan�amentos\n\n";
    long lngLinhas     = 0;    
    long lngIncremento = 0; 
    String strSkip     = ""; 

    long lngContaLinhas    = 0;
    long lngContaRegistros = 0;

    String strCreditoReduzido = "";
    String strCodigoHistorico = "";

    try 
    {   //first(1000)

       lngContaRegistros = lngSkip;

       Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs;

       strSkip = "" + lngSkip; strSkip = strSkip.trim();
 
       strConsultaSQL = "select first(1000) skip(" + strSkip + ") * from lancamaux order by clave";
       lngSkip += 1000;
       rs = stm.executeQuery(strConsultaSQL); 

       lngSkip = 0;
      //==================================
      //.....................................
      strConsultaSQL = "SELECT * from planodecontas order by codigoreduzido";
      try
      {          
        System.out.println("RetrieveDataPCLTD");
        m_dataPC.retrieveDataPCLTD(strConsultaSQL,conn);
      }
      catch(Exception ex)
      {
         System.out.println("Erro recuperando dados: " + ex.getMessage());
      }
      //-----------------------------------------------
      //-----------------------------------------------
      //..........................................
      strConsultaSQL = "Select * from historicos";
      try
      {          
        System.out.println("retrieveDataHistoricosLTD");
        m_HistoricosData.retrieveDataHistoricosLTD(strConsultaSQL, conn);
//        m_HistoricosData.retrieveDataHistoricosLTD("select * from historicos", frame.conn);
      }
      catch(Exception ex)
      {
        System.out.println("Historicos -- Erro recuperando dados: " + ex.getMessage());
      }
      //-----------------------------------------------
       
      UCalamGeral calamGeral = new UCalamGeral();
      UParamVar   paramvar   = new UParamVar();

      String strDataInicial = "";
      String strDataFinal   = "";       
 
      strDataInicial = paramvar.obterDataInicial(conn);
      strDataInicial = calamgeral.ajeitarData(strDataInicial);

      strDataFinal   = paramvar.obterDataFinal(conn);
      strDataFinal   = calamgeral.ajeitarData(strDataFinal);
System.out.println(">>> strDataInicial: " + strDataInicial + " strDataFinal: " + strDataFinal);

       Enumeration enumer = m_dataPC.getElementos(); 
       int    intCodRed    =  0; 
       String strCodRed    = "";
       String strTipoConta = "";   
       String strNomeConta = "";
       //==================================
       int intValue = 0;
       String strDebitoReduzido = "";
       int intPosicao = 0;
       String strDataAtual = "";

       while (rs.next())
       {
          strDataAtual = "";
          strDataAtual = rs.getString("DATALANCAM").trim();  //strDATALANCAM; //datPeriodoContabilInicio;
          strDataAtual = calamgeral.converterDataJavaParaDDMMAAAA(strDataAtual, ".");
          // ver se est� dentro do exercicio em curso
          //strDataLancamWin  = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancamJava,"/");
System.out.println("strDataAtual: " + strDataAtual);
          //..........................................
          //Falta
          if(paramvar.bolVerificarSeDataEmPeriodo(con, strDataAtual , strDataInicial, strDataFinal) == true)
          {
            //System.out.println("A data esta dentro do periodo");
          }
          else
          {
            //System.out.println(" >>> A data NAO esta dentro do periodo <<<");
            strErroBatimento = strClave + "A data " + strDataAtual + " nao esta dentro do periodo " + strDataInicial + " a " + strDataFinal + "\n";            
          }
          //.........................................
          //-------------------------------------------
          dblValorDebito  = rs.getDouble("VALORDEBITO");
          dblValorCredito = rs.getDouble("VALORCREDITO");
          strClave = rs.getString("CLAVE").trim();
          //-------------------------------------------  

          lngContaRegistros += 1;
      System.out.println("lngContaRegistros: " + lngContaRegistros + " Clave: " + rs.getLong("CLAVE"));       

          intErroBatimento  = 0;
          intDebitoReduzido = rs.getInt("DEBITOREDUZIDO");
          if(intDebitoReduzido > 0)
          {  
            try
            {          
              //intErroBatimento = planocontas.verificarSeCodigoReduzidoExiste(conn, intDebitoReduzido);
              //----------------------------------------------
              intPosicao        = 0;
              strDebitoReduzido = "" + intDebitoReduzido;
              strDebitoReduzido = strDebitoReduzido.trim();
              intPosicao = m_dataPC.acharCodRed(strDebitoReduzido); 
              if(intPosicao < 1)
              {
                //"200 Codigo Reduzido N�O encontrado"System.out.println("C�digo n�o encontrado");
                //System.out.println("intValue() = " + intValue + "  intCodRed = " + intCodRed);
                intErroBatimento = 200;
              }
              //----------------------------------------------
              if(intErroBatimento > 0)
              {
                strErroBatimento = strClave + " Debito " + calamgeral.textoDeErro(intErroBatimento) + "\n";            
                System.out.println(strErroBatimento);
                strLinhaDeErros += strErroBatimento;
                intContagemDeErros += 1;  
              }
            }
            catch(Exception ex) 
            {
              ex.printStackTrace();
            }
          }
          //-------------------------------
          strDebitoLongo = rs.getString("DEBITOLONGO").trim();
          if(strDebitoLongo.equals("") == true)
          {
             strErroBatimento = strClave + " Erros sem�nticos dentro do DebitoLongo (pelos um asterisco *)\n";
             System.out.println(strErroBatimento);
             strLinhaDeErros += strErroBatimento;
             intContagemDeErros += 1;
          }  
          //-------------------------------
          intCreditoReduzido = rs.getInt("CREDITOREDUZIDO");
          if(intCreditoReduzido > 0)
          {
            try
            {          
              // intErroBatimento = planocontas.verificarSeCodigoReduzidoExiste(conn, intCreditoReduzido);
              //----------------------------------------------
              intPosicao        = 0;
              strCreditoReduzido = "" + intCreditoReduzido;
              strCreditoReduzido = strCreditoReduzido.trim();
              intPosicao = m_dataPC.acharCodRed(strCreditoReduzido); 
              if(intPosicao < 1)
              {
                //"200 Codigo Reduzido N�O encontrado"System.out.println("C�digo n�o encontrado");
                //System.out.println("intValue() = " + intValue + "  intCodRed = " + intCodRed);
                intErroBatimento = 200;
              }
              //----------------------------------------------
              if(intErroBatimento > 0)
              {
                strErroBatimento = strClave + " Credito " + calamgeral.textoDeErro(intErroBatimento) + "\n";            
                System.out.println(strErroBatimento);
                strLinhaDeErros += strErroBatimento;
                intContagemDeErros += 1;
              }
            }
            catch(Exception ex) 
            {
              ex.printStackTrace();
            }
          }  
          //--------------------------------
          strCreditoLongo = rs.getString("CREDITOLONGO").trim();
          if(strCreditoLongo.equals("") == true)
          {
               strErroBatimento = strClave + " Erros sem�nticos dentro do CreditoLongo (pelos um asterisco *)\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
          }  

          //-------------------------------
          intCodigoHistorico = rs.getInt("CODIGOHISTORICO");
//          intErroBatimento = historicos.localizarCodigoHistorico(conn, intCodigoHistorico);
          //----------------------------------------------
      if(intCodigoHistorico > 0)
      {
          try
          {          

            intPosicao        = 0;
            strCodigoHistorico = "" + intCodigoHistorico;
            strCodigoHistorico = strCodigoHistorico.trim();
          //intPosicao = m_HistoricosData.acharCodidgoHistorico(conec,"15");     
            intPosicao = m_HistoricosData.acharCodidgoHistorico(conn, strCodigoHistorico);  //acharCodRed(intCodigoHistorico); 
  //System.out.println(">>> strCodigoHistorico: " + strCodigoHistorico + " Posicao: " + intPosicao );
            
            if(intPosicao < 0)
            {
              //"100 Codigo do Hist�rico n�o encontrado"System.out.println("C�digo n�o encontrado");
              //System.out.println("intValue() = " + intValue + "  intCodRed = " + intCodRed);
              intErroBatimento = 100; //200;
            }
            else
            {
              intErroBatimento = 0; 
            } 
            //----------------------------------------------
            if(intErroBatimento > 0)
            {
              strErroBatimento = strClave + " " + calamgeral.textoDeErro(intErroBatimento) + "\n";            
              //System.out.println(strErroBatimento);
              strLinhaDeErros += strErroBatimento;
              intContagemDeErros += 1;
            }
          }
          catch(Exception ex) 
          {
              ex.printStackTrace();
          }
      } //Fim intCodigoHistorico
          //-------------------------------
          strComplemento = rs.getString("COMPLEMENTO");
          if(strComplemento.equals("") == true)
          {
               strErroBatimento = strClave + " Erros sem�nticos dentro do Complemento (pelos um ponto .)\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
          }  
          //--------------------------------
          strNomeContaDebito  = rs.getString("NOMECONTADEBITO").trim();
          if(strNomeContaDebito.equals("") == true)
          {
               strErroBatimento = strClave + " Erros sem�nticos dentro do NomeContaDebito (pelos um aster�sco *)\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
          }  
          //-------------------------------
          strNomeContaCredito =rs.getString("NOMECONTACREDITO").trim();
          if(strNomeContaCredito.equals("") == true)
          {
               strErroBatimento = strClave + " Erros sem�nticos dentro do strNomeContaCredito (pelos um aster�sco *)\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
          }  
          //-----------------------------------

          lngNaoPrimeiraFormula = rs.getLong("NAOPRIMEIRAFORMULA");
          if(lngNaoPrimeiraFormula > 0)
          {
            if(
                (
                   intDebitoReduzido               >  0     &&
                   intCreditoReduzido              == 0     && 
                   strDebitoLongo.equals("*")      == false &&      
                   strCreditoLongo.equals("*")     == true  &&    
                   dblValorDebito                  >  0     &&
                   dblValorCredito                 == 0     &&
                   strNomeContaDebito.equals("*")  == false &&
                   strNomeContaCredito.equals("*") == true 
                )
                ||
                (
                   intDebitoReduzido               == 0     &&
                   intCreditoReduzido              >  0     && 
                   strDebitoLongo.equals("*")      == true  &&      
                   strCreditoLongo.equals("*")     == false &&    
                   dblValorDebito                  == 0     &&
                   dblValorCredito                 >  0     &&
                   strNomeContaDebito.equals("*")  == true  &&
                   strNomeContaCredito.equals("*") == false 
                )
               )
            {
              //ok
            }
            else  //erro
            {
               strErroBatimento = strClave + " Erros sem�nticos dentro do Lan�amento M�ltiplo " + lngNaoPrimeiraFormula + "\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
            }
          }
          else // � primeira formula
          {
            if(
                   intDebitoReduzido               >  0     &&
                   intCreditoReduzido              >  0     && 
                   strDebitoLongo.equals("*")      == false &&      
                   strCreditoLongo.equals("*")     == false &&    
                   dblValorDebito                  >  0     &&
                   dblValorCredito                 >  0     &&
                   strNomeContaDebito.equals("*")  == false &&
                   strNomeContaCredito.equals("*") == false 
              )
            {
              //ok
            }
            else // erro
            {  
               strErroBatimento = strClave + " Erros sem�nticos dentro do Lan�amento Simples\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
            }
          }
          //-------------------------------------

          strTextoCodigoHistorio = rs.getString("TEXTOCODIGOHISTORIO").trim();
          if(strTextoCodigoHistorio.equals("") == true)
          {
               strErroBatimento = strClave + " Erros sem�nticos dentro do TextoCodigoHistorio (pelos um h�fen - )\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
          }  

          //-------------------------------------
          strValorPartida = rs.getString("VALORPARTIDA").trim();
          if(strValorPartida.equals("") == true)
          {
               strErroBatimento = strClave + " Erros sem�nticos dentro do ValorPartida (pelos um zero 0)\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
          }  

          //----------- gravar os caracteres da linha  ---------------------------
          try
          {
            //bufLinhaDeErros.append(strErroBatimento);

            for(int intK = 0; intK < strLinhaDeErros.length(); intK++)
            {
              intCaractereExportar = strLinhaDeErros.charAt(intK); 
                fout.write(intCaractereExportar);
            }
            strLinhaDeErros = "";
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
       System.out.println("(2) SQL Exception... 9. Erro dos Bravos");
       System.out.println("Registro: " + lngContaRegistros);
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

//#################################################################


    //------------------------------
    return intContagemDeErros;

  } //Fim validarDadosLancamAux
   //=======================================================

  //=========================================================

  public void ativarConexaoFirebirdLancamAux() //Connection con)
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
  public  int   incluirRegistro(Connection con,
       String strClave,             //long
       String strDataLamcam,        //String
       String strDebitoReduzido,    //long
       String strDebitoLongo,       //String
       String strCreditoReduzido,   //long
       String strCreditoLongo,      //String
       String strValorDebito,       //double
       String strValorCredito,      //double
       String strCodigoHistorico,   //int
       String strComplemento,       //String
       String strNaoPrimeira,       //long
       String strNomeContaDebito,   //String
       String strNomeContaCredito,  //String
       String strTextoCodHistorico, //String
       String strValorPartida)      //String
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
       ativarConexaoFirebirdLancamAux();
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
//############################################################################################
  //========================================================= 
  //............................................
  public  int   incluirRegistroDeLancamentos(Connection con,
       String strClave,             //long
       String strDataLamcam,        //String
       String strDebitoReduzido,    //long
       String strDebitoLongo,       //String
       String strCreditoReduzido,   //long
       String strCreditoLongo,      //String
       String strValorDebito,       //double
       String strValorCredito,      //double
       String strCodigoHistorico,   //int
       String strComplemento,       //String
       String strNaoPrimeira,       //long
       String strNomeContaDebito,   //String
       String strNomeContaCredito,  //String
       String strTextoCodHistorico, //String
       String strValorPartida)      //String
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
       ativarConexaoFirebirdLancamAux();
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     //--------------------------------------------------------
     //--------------------------------------------------------
     //--------------------------------------------------------
     //--------------------------------------------------------
     //--------------------------------------------------------
     //--------------------------------------------------------
     //--------------------------------------------------------
     //--------------------------------------------------------
     //--------------------------------------------------------
     //--------------------------------------------------------
     //--------------------------------------------------------
     //--------------------------------------------------------

     strConsultaSQL = "INSERT INTO LANCAMAUX VALUES ("
           + ""  + strClave               + ","
           + "'" + strDataLamcam          + "',"
           + ""  + strDebitoReduzido      + ","
           + "'" + strDebitoLongo         + "',"
           + ""  + strCreditoReduzido     + ","
           + "'" + strCreditoLongo        + "',"
           + ""  + strValorDebito         + ","
           + ""  + strValorCredito        + ","
           + ""  + strCodigoHistorico     + ","
           + "'" + strComplemento         + "',"
           + ""  + strNaoPrimeira         + ","
           + "'" + strNomeContaDebito     + "',"
           + "'" + strNomeContaCredito    + "',"
           + "'" + strTextoCodHistorico   + "',"
           + "'" + strValorPartida        + "')";

    //----------------------------------------------------
    /*
       String strClave,             //long
       String strDataLamcam,        //String
       String strDebitoReduzido,    //long
       String strDebitoLongo,       //String
       String strCreditoReduzido,   //long
       String strCreditoLongo,      //String
       String strValorDebito,       //double
       String strValorCredito,      //double
       String strCodigoHistorico,   //int
       String strComplemento,       //String
       String strNaoPrimeira,       //long
       String strNomeContaDebito,   //String
       String strNomeContaCredito,  //String
       String strTextoCodHistorico, //String
       String strValorPartida)      //String
    */
    //----------------------------------------------------

    //System.out.println(strConsultaSQL);
 
        try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
   //System.out.println(strConsultaSQL);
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

//############################################################################################ 

   //================== com CNPF =====================================

   public int copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(Connection con, String strCNPF)
   {                                                
     int intErro = 0;                               
     String strLinha = "";
     String strLinhaTokens = ""; 
     String strToken = "";
     int intI        = 0;
     StringTokenizer stTokenizer;

     int intContaTokens = 0;
     //long lngClave  = lngNovaClave;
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

       strConsultaSQL = "Select * from Lancamentos where NAOPRIMEIRAFORMULA = " + strCNPF.trim();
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

          //if(lngClave > 0)
          //{
          //  strCLAVE = "" + lngClave;            
          //  lngClave += 1;
          //}
          //else
          //{
            strCLAVE = rs.getString("CLAVE").trim();  
          //}
  
          strVALORPARTIDA = rs.getString("VALORPARTIDA").trim(); 
          strVALORPARTIDA = calamgeral.convertPontoParaVirgulaEmValorMonetario(strVALORPARTIDA);
          strCOMPLEMENTO  = "";
          strCOMPLEMENTO  = rs.getString("COMPLEMENTO").trim();
          strCOMPLEMENTO  = calamgeral.converterUmaAspaEmDuasAspas(strCOMPLEMENTO);

          strConsultaSQL = "INSERT INTO LANCAMAUX VALUES (" 
                         + ""  + rs.getString("CLAVE").trim()               + ","
                         //+ ""  + strCLAVE                                   + ","
                         + "'" + strDataLancamWin                           + "',"
                         + ""  + rs.getString("DEBITOREDUZIDO").trim()      + ","
                         + "'" + rs.getString("DEBITOLONGO").trim()         + "',"
                         + ""  + rs.getString("CREDITOREDUZIDO").trim()     + ","
                         + "'" + rs.getString("CREDITOLONGO").trim()        + "',"
                         + ""  + strValorDebitoVg                           + ","
                         + ""  + strValorCreditoVg                          + ","
                         + ""  + rs.getString("CODIGOHISTORICO").trim()     + ","
                         + "'" + rs.getString("COMPLEMENTO").trim()         + "',"
                         + ""  + rs.getString("NAOPRIMEIRAFORMULA").trim()  + ","
                         + "'" + rs.getString("NOMECONTADEBITO").trim()     + "',"
                         + "'" + rs.getString("NOMECONTACREDITO").trim()    + "',"
                         + "'" + rs.getString("TEXTOCODIGOHISTORIO").trim() + "',"
                         + "'" + rs.getString("VALORPARTIDA").trim()        + "')";
                         //+ "'" + strVALORPARTIDA                            + "')"; 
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
   } //Fim 1

   //---- 2 --------------------------  com Clave Inicial e Final -----------------
   public int copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(Connection con, 
             long lngCodigoInicial, long lngCodigoFinal )
   {
     int intErro = 0;                               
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
       String strDataJavaInicio  = "";

       //strConsultaSQL = "Select * from Lancamentos where NAOPRIMEIRAFORMULA = " + strCNPF.trim();

       strConsultaSQL = "SELECT * from lancamentos where NaoPrimeiraFormula = 0 and clave >= " + Long.toString(lngCodigoInicial) + " and clave <= " + Long.toString(lngCodigoFinal);  

       String strLinhaExportar = "";

       Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
       while (rs.next())
       {
          strDataLancamJava = rs.getString("DATALANCAM").trim();  
          strDataLancamWin  = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancamJava,".");
          strValorDebitoVg  = rs.getString("VALORDEBITO").trim(); 
          strValorCreditoVg = rs.getString("VALORCREDITO").trim();
          strVALORPARTIDA = rs.getString("VALORPARTIDA").trim(); 
          strVALORPARTIDA = calamgeral.convertPontoParaVirgulaEmValorMonetario(strVALORPARTIDA);
          strCOMPLEMENTO  = "";
          strCOMPLEMENTO  = rs.getString("COMPLEMENTO").trim();
          strCOMPLEMENTO  = calamgeral.converterUmaAspaEmDuasAspas(strCOMPLEMENTO);

          strConsultaSQL = "INSERT INTO LANCAMAUX VALUES (" 
                         + ""  + rs.getString("CLAVE").trim()               + ","
                         + "'" + strDataLancamWin                           + "',"
                         + ""  + rs.getString("DEBITOREDUZIDO").trim()      + ","
                         + "'" + rs.getString("DEBITOLONGO").trim()         + "',"
                         + ""  + rs.getString("CREDITOREDUZIDO").trim()     + ","
                         + "'" + rs.getString("CREDITOLONGO").trim()        + "',"
                         + ""  + strValorDebitoVg                           + ","
                         + ""  + strValorCreditoVg                          + ","
                         + ""  + rs.getString("CODIGOHISTORICO").trim()     + ","
                         + "'" + rs.getString("COMPLEMENTO").trim()         + "',"
                         + ""  + rs.getString("NAOPRIMEIRAFORMULA").trim()  + ","
                         + "'" + rs.getString("NOMECONTADEBITO").trim()     + "',"
                         + "'" + rs.getString("NOMECONTACREDITO").trim()    + "',"
                         + "'" + rs.getString("TEXTOCODIGOHISTORIO").trim() + "',"
                         + "'" + rs.getString("VALORPARTIDA").trim()        + "')";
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

   } //Fim 2 com clave inicial e clave final

   // ---- 3 ----- Com Consulta SQL -----------------------------------
   public  int copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliarSQL(Connection con, String strSQLConsulta )      
   {
     int intErro = 0;                               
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
       String strDataJavaInicio  = "";

       strConsultaSQL = strSQLConsulta; //"SELECT * from lancamentos where NaoPrimeiraFormula = 0 and clave >= " + Long.toString(lngCodigoInicial) + " and clave <= " + Long.toString(lngCodigoFinal);  

       String strLinhaExportar = "";

       Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
       while (rs.next())
       {
          strDataLancamJava = rs.getString("DATALANCAM").trim();  
          strDataLancamWin  = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancamJava,".");
          strValorDebitoVg  = rs.getString("VALORDEBITO").trim(); 
          strValorCreditoVg = rs.getString("VALORCREDITO").trim();
          strVALORPARTIDA = rs.getString("VALORPARTIDA").trim(); 
          strVALORPARTIDA = calamgeral.convertPontoParaVirgulaEmValorMonetario(strVALORPARTIDA);
          strCOMPLEMENTO  = "";
          strCOMPLEMENTO  = rs.getString("COMPLEMENTO").trim();
          strCOMPLEMENTO  = calamgeral.converterUmaAspaEmDuasAspas(strCOMPLEMENTO);

          strConsultaSQL = "INSERT INTO LANCAMAUX VALUES (" 
                         + ""  + rs.getString("CLAVE").trim()               + ","
                         + "'" + strDataLancamWin                           + "',"
                         + ""  + rs.getString("DEBITOREDUZIDO").trim()      + ","
                         + "'" + rs.getString("DEBITOLONGO").trim()         + "',"
                         + ""  + rs.getString("CREDITOREDUZIDO").trim()     + ","
                         + "'" + rs.getString("CREDITOLONGO").trim()        + "',"
                         + ""  + strValorDebitoVg                           + ","
                         + ""  + strValorCreditoVg                          + ","
                         + ""  + rs.getString("CODIGOHISTORICO").trim()     + ","
                         + "'" + rs.getString("COMPLEMENTO").trim()         + "',"
                         + ""  + rs.getString("NAOPRIMEIRAFORMULA").trim()  + ","
                         + "'" + rs.getString("NOMECONTADEBITO").trim()     + "',"
                         + "'" + rs.getString("NOMECONTACREDITO").trim()    + "',"
                         + "'" + rs.getString("TEXTOCODIGOHISTORIO").trim() + "',"
                         + "'" + rs.getString("VALORPARTIDA").trim()        + "')";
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



   } //Fim 3  com instru��o SQL
   //===================================================================================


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
       ativarConexaoFirebirdLancamAux();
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

UPDATE MYTABLE SET LAST_NAME='Overbeck' WHERE COLUMN1=1
executeUpdate throws an exception if the statement executed actually produces a resultSet.


   //----------------------- alterarUmCampoDeUmRegistro --------------------------------
   public  int    alterarUmCampoDeUmRegistro(Connection con, 
              String   strClave, 
              String   strCampo, 
              String   strNovoConteudo,
              boolean  bolComAspasSimples)

*/

    if(bolComAspasSimples == true)
    {
      strConsultaSQL = "UPDATE LANCAMAUX SET " + strCampo + " = '" + strNovoConteudo + "' WHERE CLAVE = " + strClave; 
    }
    else
    { 
      strConsultaSQL = "UPDATE LANCAMAUX SET " + strCampo + " = " + strNovoConteudo + " WHERE CLAVE = " + strClave; 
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
   } 
   //===================== renumerarClavesLancamAux =======================
   public  int    renumerarClavesLancamAux(Connection con)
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
     ULancamentos lancamentos   = new ULancamentos();

     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     try 
     {
       ativarConexaoFirebirdLancamAux();
     } 
     catch(Exception ex)  
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }


     //--------------------------------------------------------
     long lngClaveMaxima = 0;
     if(lancamentos.contarLinhasTabelaLancamentos(conn) < 1)
     {
       lngClaveMaxima = 0;
     }
     else
     {
       lngClaveMaxima = lancamentos.obterClaveMaximaDaTabelaLancamentos(conn);
       if(lngClaveMaxima < 1)
       {
         lngClaveMaxima = 0; 
       }
     }
     String strAlteraSQL  = "";
     long   lngClaveNova = lngClaveMaxima;

     strConsultaSQL =  "select * from lancamaux order by datalancam, naoprimeiraformula";
     try
     {
        Statement stm = conn.createStatement();
        //Statement stmUpdate = conn.createStatement();
        ResultSet results = stm.executeQuery(strConsultaSQL); 
        //.........................................

        while(results.next())
        {
          long    lngCLAVE              = results.getLong(1);
          //String  strNAOPRIMEIRAFORMULA = results.getString(11);
          //-------------------------------------------------------
          lngClaveNova += 1;
          strAlteraSQL = "UPDATE lancamaux SET "              
           + " CLAVE = " + Long.toString(lngClaveNova) 
           + " where CLAVE = " + Long.toString(lngCLAVE);

           //+ " NAOPRIMEIRAFORMULA  = "  + strNAOPRIMEIRAFORMULA_inc  + ","

          //System.out.println(strConsultaSQL);
          try 
          {
            //Statement stm = conn.createStatement(); 
            int intUpdateCount = stm.executeUpdate(strAlteraSQL);
          }
          catch(SQLException ex) //Exception ex)  //
          {
            System.out.println("(2) SQL Exception... 7. Erro dos Bravos");
            System.out.println(strAlteraSQL);
            ex.printStackTrace();
          }
          //.............................................
          //------------------------------------------------------------------
        } //Fim while
        //.........................................    
      } //Fim try
      catch(SQLException e)
      {
        System.out.println("SQL Exception... 2. Erro dos Bravos no UCalamAux");
        e.printStackTrace();
      }
      //---------------------------------------------------
      return intErro; 
   } 
   //=========================================================================

//occco
   public int renumerarCNPFemLancamaux(Connection con)
   {
     int intErro = 0;
     int intI    = 0;
     UCalamGeral  calamgeral    = new UCalamGeral();
     UPlanoContas planodecontas = new UPlanoContas();
     //UHistoricos  historicos    = new UHistoricos();
     //ULancamentos lancamentos   = new ULancamentos();

     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     try 
     {
       ativarConexaoFirebirdLancamAux();
     } 
     catch(Exception ex)  
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     String strAlteraSQL = "";
     long   lngCLAVE     =  0; 
     long   lngCNPF      =  0; 
     
     long   lngClaveBase =  0;
     long   lngCNPFBase  =  0; 
     int    intStatus    =  1;
     //---------------------------------------------------------------------------
     try
     {
        //------------------- Verificar se h� lancamentos multiplos ----------------
        strConsultaSQL = "select count(clave) as contagem from lancamaux where naoprimeiraformula > 0";
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
        //.........................................
        rs.next();
        long    lngContagem  = rs.getLong(1);
        if(lngContagem < 1)
        {
           return intErro;
        }
        //------------------ renumerarCNPF ------------------
        strConsultaSQL =  "select * from lancamaux where naoprimeiraformula > 0 order by datalancam, naoprimeiraformula, clave";
        stm = conn.createStatement();
        rs  = stm.executeQuery(strConsultaSQL); 
   
        long lngContaIteracoes = 0;

        while(rs.next())
        {
          lngCLAVE = rs.getLong("CLAVE"); 
          lngCNPF  = rs.getLong("NAOPRIMEIRAFORMULA"); 

         lngContaIteracoes += 1;

          switch(intStatus)
          {
            case 1:
              lngClaveBase = lngCLAVE;
              lngCNPFBase  = lngCNPF; 
              //------------------------------------------------
              strAlteraSQL = "UPDATE lancamaux SET "              
              + " NAOPRIMEIRAFORMULA = " + Long.toString(lngClaveBase) 
              + " where CLAVE = " + Long.toString(lngCLAVE) ;
              //------------------------------------------------                           
              intStatus = 2;
              break;

            case 2: 
              if(lngCNPFBase == lngCNPF)
              {
                //------------------------------------------------
                strAlteraSQL = "UPDATE lancamaux SET "              
                + " NAOPRIMEIRAFORMULA = " + Long.toString(lngClaveBase) 
                + " where CLAVE = " + Long.toString(lngCLAVE);
                //------------------------------------------------                           
                intStatus = 3;
              }
              else
              {
                //523 Um Lan�amento M�ltiplo tem que ter pelo menos duas partidas na tabela LancamAux
                intErro = 523;
                //System.out.println("iteracoes: " + lngContaIteracoes + " intErro = " + intErro + " lngClaveBase: " + lngClaveBase + " lngCNPF: " + lngCNPF);
                return intErro;
              }
              break;

            case 3:
              if(lngCNPFBase == lngCNPF)
              {
                //------------------------------------------------
                strAlteraSQL = "UPDATE lancamaux SET "              
                + " NAOPRIMEIRAFORMULA = " + Long.toString(lngClaveBase) 
                + " where CLAVE = " + Long.toString(lngCLAVE);
                //------------------------------------------------                           
                //System.out.print("A ");
                intStatus = 3;
              }
              else
              {
                lngClaveBase = lngCLAVE;
                lngCNPFBase  = lngCNPF; 
                //------------------------------------------------
                strAlteraSQL = "UPDATE lancamaux SET "              
                + " NAOPRIMEIRAFORMULA = " + Long.toString(lngClaveBase) 
                + " where CLAVE = " + Long.toString(lngCLAVE);
                //------------------------------------------------                           
                //System.out.print("B ");
                intStatus = 2;
              }
              break;
            default:
               //"25. Erro Absurdo"  
               intErro = 25;
               return intErro;

           } //Fim switch

          //-------------------------------------------------------

          //.............................................
          try 
          {
            int intUpdateCount = stm.executeUpdate(strAlteraSQL);
            //System.out.println(intUpdateCount + " | " + lngContaIteracoes + " Status: " + intStatus + " CNPF:" + lngCNPF + " clave:" + lngCLAVE + "\n" +  strAlteraSQL);
          }
          catch(SQLException ex) //Exception ex)  //
          {
            System.out.println("(2) SQL Exception... 7. Erro dos Bravos");
            System.out.println(strAlteraSQL);
            ex.printStackTrace();
          }
          //.............................................

          //------------------------------------------------------------------
        } //Fim while
        //.........................................    
      } //Fim try
      catch(SQLException e)
      {
        System.out.println("SQL Exception... 2. Erro dos Bravos no UCalamAux");
        e.printStackTrace();
      }
      //---------------------------------------------------
      return intErro; 
   } //Fim renumerarCNPFemLancamaux

   //============================= conferirSomaLancMultipoEmLancamAux ======
   public  String    conferirSomaLancMultipoEmLancamAux(Connection con)
   {
     //int    intErro = 0;
     String strErro = "";
     int    intI    = 0;
     
     UCalamGeral  calamgeral    = new UCalamGeral();
     UPlanoContas planodecontas = new UPlanoContas();

     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     try 
     {
       ativarConexaoFirebirdLancamAux();
     } 
     catch(Exception ex)  
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     //---------------------------------------------------------------------------
     try
     {
        //------------------- Verificar se h� lancamentos multiplos ----------------
        strConsultaSQL = "select count(clave) as contagem from lancamaux where naoprimeiraformula > 0";
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
        //.........................................
        rs.next();
        long    lngContagem  = rs.getLong(1);
        if(lngContagem < 1)
        {
           return strErro; //intErro;
        }
        //------------------ renumerarCNPF ------------------
        strConsultaSQL =  "select datalancam, naoprimeiraformula, sum(valordebito) as debito, "
          + " sum(valorcredito) as credito, sum(valordebito - valorcredito) as saldo "
          + " from lancamaux "
          + " group by  datalancam, naoprimeiraformula "
          + " having naoprimeiraformula > 0 ";

        stm = conn.createStatement();
        rs  = stm.executeQuery(strConsultaSQL); 
        while(rs.next())
        {
           if(rs.getDouble(5) != 0)
           {          
              strErro = "O Lan�amento M�ltipo " + Long.toString(rs.getLong(2))  + "\napresenta uma diferen�a de R$ " + Double.toString(rs.getDouble(5));
              return strErro;          
           }
        } //Fim while
        //.........................................    
      } //Fim try
      catch(SQLException e)
      {
        System.out.println("SQL Exception... 2. Erro dos Bravos no UCalamAux");
        e.printStackTrace();
      }
      //---------------------------------------------------
      return strErro; 


   }
   //=======***================================================================
   public int alterarUmRegistroEmLancamAux(Connection con,
       String strClave,             //long
       String strDataLamcam,        //String
       String strDebitoReduzido,    //long
       String strDebitoLongo,       //String
       String strCreditoReduzido,   //long
       String strCreditoLongo,      //String
       String strValorDebito,       //double
       String strValorCredito,      //double
       String strCodigoHistorico,   //int
       String strComplemento,       //String
       String strNaoPrimeira,       //long
       String strNomeContaDebito,   //String
       String strNomeContaCredito,  //String
       String strTextoCodHistorico, //String
       String strValorPartida)      //String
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
       ativarConexaoFirebirdLancamAux();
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
//     strConsultaSQL = "INSERT INTO LANCAMAUX VALUES ("
//           + ""  + strCLAVE_inc               + ","
//           + "'" + strDataLancamWin_inc       + "',"
//           + ""  + strDEBITOREDUZIDO_inc      + ","
//           + "'" + strDEBITOLONGO_inc         + "',"
//           + ""  + strCREDITOREDUZIDO_inc     + ","
//           + "'" + strCREDITOLONGO_inc        + "',"
//           + ""  + strValorDebito_inc         + ","
//           + ""  + strValorCredito_inc        + ","
//           + ""  + strCODIGOHISTORICO_inc     + ","
//           + "'" + strCOMPLEMENTO_inc         + "',"
//           + ""  + strNAOPRIMEIRAFORMULA_inc  + ","
//           + "'" + strNOMECONTADEBITO_inc     + "',"
//           + "'" + strNOMECONTACREDITO_inc    + "',"
//           + "'" + strTEXTOCODIGOHISTORIO_inc + "',"
//           + "'" + strVALORPARTIDA_inc        + "')";

//strConsultaSQL = "UPDATE LANCAMAUX SET " + strCampo + " = " + strNovoConteudo + " WHERE CLAVE = " + strClave;

     strConsultaSQL = "UPDATE LANCAMAUX SET "              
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
////   System.out.println(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }
         //.............................................
     return intErro;
  } //Fim alterarUmRegistroEmLancamAux
  //=========================================================
//############################################################################################
  //========================================================= 
  //............................................

   //================== obterClaveMaximaDaTabelaLancamAux =======================================
   public  long    obterClaveMaximaDaTabelaLancamAux(Connection con)
   {
      String strConsultaSQL = "";
      strConsultaSQL = "select max(clave) from lancamaux";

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
              System.out.println("1. ULancamAux obterClaveMaximaDaTabelaLancamAux con igual null");
            }
            else
            {
              System.out.println("2. ULancamAux obterClaveMaximaDaTabelaLancamAux con NOT igual null");
            }
       }  //Fim Try
       catch(Exception e) // SQLException e) //
       {
         System.out.println("(3) Exception... Erro dos Bravos -- ULancamAux obterClaveMaximaDaTabelaLancamAux");
         e.printStackTrace();
       }
     } 
     else
     {
        System.out.println("conn diferente de null - ULancamAux obterClaveMaximaDaTabelaLancamAux");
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
        System.out.println("(4) SQL Exception... Erro dos Bravos no ULancamAux obterClaveMaximaDaTabelaLancamAux con");
        e.printStackTrace();
     }
     return lngClaveMaxima;

   } //Fim  obterClaveMaximaDaTabelaLancamAux

   //======================= obterClaveMinimaDaTabelaLancamAux ======
   public  long obterClaveMinimaDaTabelaLancamAux(Connection con) 
   {
      String strConsultaSQL = "";
      strConsultaSQL = "select min(clave) from lancamaux";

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
              System.out.println("1. ULancamAux obterClaveMinimaDaTabelaLancamAux con igual null");
            }
            else
            {
              System.out.println("2. ULancamAux obterClaveMinimaDaTabelaLancamAux con NOT igual null");
            }
       }  //Fim Try
       catch(Exception e) // SQLException e) //
       {
         System.out.println("(3) Exception... Erro dos Bravos -- ULancamAux obterClaveMinimaDaTabelaLancamAux");
         e.printStackTrace();
       }
     } 
     else
     {
        System.out.println("conn diferente de null - ULancamAux obterClaveMinimaDaTabelaLancamAux");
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
        System.out.println("(4) SQL Exception... Erro dos Bravos no ULancamAux obterClaveMaximaDaTabelaLancamAux con");
        e.printStackTrace();
     }
     return lngClaveMinima;

   } //Fim obterClaveMinimaDaTabelaLancamAux

   // ================ obterDataMaximaDaTabelaLancamAux ===========
   public String obterDataMaximaDaTabelaLancamAux(Connection con) 
   {
      String strConsultaSQL = "";
      strConsultaSQL = "select max(datalancam) from lancamaux";

      String strDataMaxima = "";
      UCalamGeral calamgeral = new UCalamGeral();

      if(conn == null)
      {
         //...............................................................
         try 
         {
            ConectarFirebird fireBird  = new ConectarFirebird();
            conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. ULancamAux obterDataMaximaDaTabelaLancamAux con igual null");
            }
            else
            {
              System.out.println("2. ULancamAux obterDataMaximaDaTabelaLancamAux con NOT igual null");
            }
       }  //Fim Try
       catch(Exception e) // SQLException e) //
       {
         System.out.println("(3) Exception... Erro dos Bravos -- ULancamAux obterDataMaximaDaTabelaLancamAux");
         e.printStackTrace();
       }
     } 
     else
     {
        System.out.println("conn diferente de null - ULancamAux obterDataMaximaDaTabelaLancamAux");
     }  //fim if..else

     //...........................................................
      long lngContagemLinhas = 0;
      lngContagemLinhas = contarLinhasTabelaLancamAux(conn, "Select count(clave) from lancamaux");
      if(lngContagemLinhas < 1)
      {
        //"503 A Tabela LANCAMAUX j� est� vazia"
        strDataMaxima = "-503"; 
        return strDataMaxima;
      }

     //...........................................................


     try
     {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        strDataMaxima = rs.getString(1);
        strDataMaxima = calamgeral.converterDataJavaParaDDMMAAAA(strDataMaxima, ".");
        return strDataMaxima;

     }
     catch(SQLException e)
     {
        System.out.println("(4) SQL Exception... Erro dos Bravos no ULancamAux obterDataMaximaDaTabelaLancamAux con");
        e.printStackTrace();
     }
     return strDataMaxima;

   } //Fim obterDataMaximaDaTabelaLancamAux
   //================== obterDataMinimaDaTabelaLancamAux ==========

   public String obterDataMinimaDaTabelaLancamAux(Connection con) 
   {
      String strConsultaSQL = "";
      strConsultaSQL = "select min(datalancam) from lancamaux";

      String strDataMinima = "";
      UCalamGeral calamgeral = new UCalamGeral();

      if(conn == null)
      {
         //...............................................................
         try 
         {
            ConectarFirebird fireBird  = new ConectarFirebird();
            conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. ULancamAux obterDataMinimaDaTabelaLancamAux con igual null");
            }
            else
            {
              System.out.println("2. ULancamAux obterDataMinimaDaTabelaLancamAux con NOT igual null");
            }
       }  //Fim Try
       catch(Exception e) // SQLException e) //
       {
         System.out.println("(3) Exception... Erro dos Bravos -- ULancamAux obterDataMinimaDaTabelaLancamAux");
         e.printStackTrace();
       }
     } 
     else
     {
        System.out.println("conn diferente de null - ULancamAux obterDataMinimaDaTabelaLancamAux");
     }  //fim if..else

     //...........................................................
      long lngContagemLinhas = 0;
      lngContagemLinhas = contarLinhasTabelaLancamAux(conn, "Select count(clave) from lancamaux");
      if(lngContagemLinhas < 1)
      {
        //"503 A Tabela LANCAMAUX j� est� vazia"
        strDataMinima = "-503"; 
        return strDataMinima;
      }

     //...........................................................

     try
     {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        strDataMinima = rs.getString(1);
        strDataMinima = calamgeral.converterDataJavaParaDDMMAAAA(strDataMinima, ".");
        return strDataMinima;

     }
     catch(SQLException e)
     {
        System.out.println("(4) SQL Exception... Erro dos Bravos no ULancamAux obterDataMinimaDaTabelaLancamAux con");
        e.printStackTrace();
     }
     return strDataMinima;

   } //Fim obterDataMinimaDaTabelaLancamAux

   //================= obterCNPFDeUmRegistroDeLancamaux =============
   public  long   obterCNPFDeUmRegistroDeLancamaux(Connection con)
   {
     long lngCNPF = 0;

     //---------------------- Acessando o Firebird -----------------------
     conn = con;
     if(conn == null)
     try 
     {
       ativarConexaoFirebird();
     } 
     catch(Exception ex) 
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos no\nULancamAux obterClaveMaximaDaTabelaLancamAux obterCNPFDeUmRegistroDeLancamaux ");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     lngCNPF = verSeTabelaLancamAuxVazia(conn);
     if(lngCNPF < 1)
     {

        return lngCNPF;
     }
     strConsultaSQL = "select first 1 naoprimeiraformula from lancamaux";
     try
     {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        lngCNPF = rs.getLong(1);
     }
     catch(SQLException e)
     {
        System.out.println("(4) SQL Exception... Erro dos Bravos no\nULancamAux obterClaveMaximaDaTabelaLancamAux obterCNPFDeUmRegistroDeLancamaux");
        e.printStackTrace();
     }
     if(lngCNPF < 0){lngCNPF = lngCNPF * -1;} 
     //-------------------------------------------
     return lngCNPF;
   } 
   //=========================== gerarDataMolde ====================================
   public int  gerarDataMolde(Connection con, String strCNPF, String strDataMolde)
   {
     int intErro = 0;
     //=======================================================
     int intI        = 0;
     //------------------------------
     String strCLAVE_inc               = "";
     String strDataLancamWin_inc       = "";  // formata dd.mm.aaaa
     String strNAOPRIMEIRAFORMULA_inc  = "";
     //------------------------------
     //UCalamGeral  calamgeral    = new UCalamGeral();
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


     //.........................................................................
     //Alterar a Data
     strConsultaSQL = "UPDATE LANCAMAUX SET DATALANCAM  = '" + strDataMolde + 
          "' WHERE NAOPRIMEIRAFORMULA  = " + strCNPF.trim(); 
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
   }
   //==XXX=============== alterarDoisCamposDeUmRegistro =======================
   public  int    alterarDoisCamposDeUmRegistro(Connection con, 
              String   strClave, 
              String   strCampo1,
              String   strCampo2,
              String   strNovoConteudo1,
              String   strNovoConteudo2)
   {
     int intErro = 0;
     int intI        = 0;
     //------------------------------
     //String strCLAVE_inc               = "";
     //String strNAOPRIMEIRAFORMULA_inc  = "";
     //------------------------------
     //UCalamGeral  calamgeral    = new UCalamGeral();
     //UPlanoContas planodecontas = new UPlanoContas();
     //UHistoricos  historicos    = new UHistoricos();
     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     try 
     {
       ativarConexaoFirebirdLancamAux();
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

     strConsultaSQL = "UPDATE LANCAMAUX SET " + strCampo1 + " = " + strNovoConteudo1 + ", " + strCampo2 + " = " + strNovoConteudo2 + " WHERE CLAVE = " + strClave; 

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

   } //Fim alterarDoisCamposDeUmRegistro

   //=================== verificarSeTodosRegistrosTemNPFnegativa ==================
   public  int    verificarSeTodosRegistrosTemNPFnegativa(Connection con)
   { 
     int intErro = 0;
     long lngContaLinhasTotal = 0;
     long lngContaLinhasNPFNegativo = 0;
     //-------------------------------------------
     if(con == null)
     { 
        ativarConexaoFirebirdLancamAux();
     }
     // 1. Contar a totalidade de registros
     strConsultaSQL = "Select count(clave) from lancamaux"; 
     lngContaLinhasTotal = contarLinhasTabelaLancamAux(con, strConsultaSQL);

     // 2. Contar a quantidade de registros com naoprimeiraformual < 0
     strConsultaSQL = "select count(naoprimeiraformula) from lancamaux where naoprimeiraformula < 0";
     lngContaLinhasNPFNegativo = contarLinhasTabelaLancamAux(con, strConsultaSQL);
     // 3. se (1) e (2) forem iguais retornar c�digo de Erro. 
     if((lngContaLinhasTotal - lngContaLinhasNPFNegativo) < 0 || lngContaLinhasTotal - lngContaLinhasNPFNegativo > 0)
     {
        intErro = 0;
     }
     else
     {
        //"518 Todos Lancamentos da tabela LancamAux est�o com CNPF negativo"
        intErro = 518;
     }
     //System.out.println("\nTotal:        " + lngContaLinhasTotal + "\nNPF negativos " + lngContaLinhasNPFNegativo);
     //-------------------------------------------
     return intErro;
   }
   //========================== verificarSeHaAlgumCNPFcomValorZero =============
   public  int    verificarSeHaAlgumCNPFcomValorZero(Connection con)
   {
     int intErro = 0;
     //----------------------------------
     long lngContagem = 0;
      //-------------------------------------------------------
      strConsultaSQL = "select count(naoprimeiraformula) from lancamaux where naoprimeiraformula = 0"; 
      if(conn == null)
      { 
         ativarConexaoFirebirdLancamAux();
      }
      //--------------------------------------
      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 

        rs.next(); 
        lngContagem = rs.getLong(1);
        if(lngContagem > 0)
        {
           //"521 H� Registros com o campo NaoPrimeiraFormula igual a zero (0) na tabela LancamAux"
           intErro = 521; 
           return intErro;
        }
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... 2. Erro dos Bravos no UCalamAux\n Metodo verificarSeHaAlgumCNPFcomValorZero");
        e.printStackTrace();
      }
     //-----------------------------------
     return intErro;
   }
   //=================== verificar Se Ha Apenas Um CNPF Diferente de Zero =========
   public  int    verificarSeHaApenasUmCNPFeDiferenteDeZero(Connection con)
   { 
     int intErro = 0;
     long lngNPFPositivo = 0; 
     long lngNPFNegtivo  = 0;
     long lngContaLinhasNPF   = 0;
     long lngContagemPositivo = 0;
     long lngContagemNegativo = 0;

      //-------------------------------------------------------
      //strConsultaSQL = "select naoprimeiraformula,count(distinct naoprimeiraformula) from lancamaux where naoprimeiraformula > 0 group by naoprimeiraformula";
      strConsultaSQL = "select count(distinct naoprimeiraformula) from lancamaux where naoprimeiraformula > 0"; 
      if(conn == null)
      { 
         ativarConexaoFirebirdLancamAux();
      }
     //---------------------- valores positivos ----------------
      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 

        rs.next(); 
        lngContagemPositivo = rs.getLong(1);
        //System.out.println("\nlngContagemPositivo: " + lngContagemPositivo);
        if(lngContagemPositivo > 1)
        {
           //"519 H� mais do que um CNPF na tabela LancamAux"
           intErro = 5191; 
           return intErro;
        }
        if(lngContagemPositivo > 0)
        {
          strConsultaSQL = "select naoprimeiraformula,count(distinct naoprimeiraformula) from lancamaux where naoprimeiraformula > 0 group by naoprimeiraformula";
          stm = conn.createStatement();
          rs = stm.executeQuery(strConsultaSQL); 
    
          rs.next(); 
          lngNPFPositivo      = rs.getLong(1);
          lngContagemPositivo = rs.getLong(2);
          //System.out.println("\nlngNPFPositivo: " + lngNPFPositivo +  "\nlngContagemPositivo: " + lngContagemPositivo);
          if(lngContagemPositivo > 1)
          {
           //"519 H� mais do que um CNPF na tabela LancamAux"
           intErro = 5192; 
           return intErro;
          }
        }
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... 2. Erro dos Bravos no UCalamAux");
        e.printStackTrace();
      }

      //------------------------ valores negativos ---------------
      //strConsultaSQL = "select naoprimeiraformula,count(distinct naoprimeiraformula) from lancamaux where naoprimeiraformula < 0 group by naoprimeiraformula";
      strConsultaSQL = "select count(distinct naoprimeiraformula) from lancamaux where naoprimeiraformula < 0";
      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 

        rs.next(); 
        lngContagemNegativo = rs.getLong(1);
        if(lngContagemNegativo > 1)
        {
           //"519 H� mais do que um CNPF na tabela LancamAux"
           intErro = 5193; 
           return intErro;
        }
        if(lngContagemNegativo > 0)
        {
          strConsultaSQL = "select naoprimeiraformula,count(distinct naoprimeiraformula) from lancamaux where naoprimeiraformula < 0 group by naoprimeiraformula";
          stm = conn.createStatement();
          rs = stm.executeQuery(strConsultaSQL); 
          rs.next(); 
          lngNPFNegtivo       = rs.getLong(1);
          lngContagemNegativo = rs.getLong(2);
          if(lngContagemNegativo > 1)
          {
             //"519 H� mais do que um CNPF na tabela LancamAux"
             intErro = 5194; 
             return intErro;
          }
        }   
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... 2. Erro dos Bravos no UCalamAux");
        e.printStackTrace();
      }
      //--------------------------- comparando CNPF positivo com CNPF negativo
      //System.out.println("\nlngNPFPositivo: " + lngNPFPositivo +  "\nlngNPFNegtivo: " + lngNPFNegtivo);
      if(lngContagemPositivo > 0 && lngContagemNegativo > 0)
      {
        if((lngNPFPositivo + lngNPFNegtivo) != 0)
        {
           //"519 H� mais do que um CNPF na tabela LancamAux"
           intErro = 5195; 
           return intErro;
        }
      }

      return intErro;
   }

   //===================== Verificar Se Ha Apenas Uma Data =================
   public  int    verificarSeHaApenasUmaData(Connection con)
   {
     int intErro       = 0;
     long lngResultado = 0; 

      //-------------------------------------------------------
      strConsultaSQL = "select count(distinct datalancam) from lancamaux";
      if(conn == null)
      { 
         ativarConexaoFirebirdLancamAux();
      }
     //---------------------- valores positivos ----------------
      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        lngResultado      = rs.getLong(1);
        if(lngResultado > 1)
        {
           //"520 H� mais do que uma Data na tabela LancamAux"
           intErro = 520; 
           return intErro;
        }
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... 2. Erro dos Bravos no UCalamAux");
        e.printStackTrace();
      }

      return intErro;
   }
  
   //================= gravar Lancamento Multiplo para Lancamentos =========
   public int   gravarLancamentoMultiploParaLancamentos(Connection con,
                String strInicioDoPeriodoContabil,
                String strFimDoPeriodoContabil)
   {
    ////////////////////////////////////////////////////////////////////////////////
    // Regra para Claves na tabela Lancamentos:                                   //
    //    Antes de gravar, obter a maior clave na tabela lancamentos e usar       //
    //    este valor como ponto de partida, somando um (+1) para cada nova Clave  //
    //   >>===> FALTA IMPLEMENTAR 09.02.2005                                      //
    ////////////////////////////////////////////////////////////////////////////////

      int intErro = 0;
      //---------------------------------------------------
      if(conn == null)
      { 
         ativarConexaoFirebirdLancamAux();
      }
      //--------------------------------------
      ULancamentos lancamentos = new ULancamentos();
      UCalamGeral  calamgeral  = new UCalamGeral();

      strConsultaSQL = "select * from lancamaux";

      try
      {
        Statement stm = conn.createStatement();
        ResultSet results = stm.executeQuery(strConsultaSQL); 
        //.........................................
        while(results.next())
        {
          long    lngCLAVE              = results.getLong(1);
          Date    datDATALANCAM         = results.getDate(2);
          long    lngDEBITOREDUZIDO     = results.getLong(3);
          long    lngCREDITOREDUZIDO    = results.getLong(5);
          double  dblVALORDEBITO        = results.getDouble(7);
          double  dblVALORCREDITO       = results.getDouble(8);
          int     intCODIGOHISTORICO    = results.getInt(9);
          long    lngNAOPRIMEIRAFORMULA = results.getLong(11);
          String  strCLAVE              = results.getString(1);
          String  strDATALANCAM         = results.getString(2);
          String  strDEBITOREDUZIDO     = results.getString(3);
          String  strDEBITOLONGO        = results.getString(4);
          String  strCREDITOREDUZIDO    = results.getString(5);
          String  strCREDITOLONGO       = results.getString(6);
          String  strVALORDEBITO        = results.getString(7);
          String  strVALORCREDITO       = results.getString(8);
          String  strCODIGOHISTORICO    = results.getString(9);
          String  strCOMPLEMENTO        = results.getString(10);
          String  strNAOPRIMEIRAFORMULA = results.getString(11);
          String  strNOMECONTADEBITO    = results.getString(12);
          String  strNOMECONTACREDITO   = results.getString(13);
          String  strTEXTOCODIGOHISTORIO= results.getString(14);
          String  strVALORPARTIDA       = results.getString(15 );
          //-------------------------------------------------------
          //if(lancamentos.verificarSeTemLancamentoComDadaConta(conn, strCLAVE) == true)
         
          strDATALANCAM = calamgeral.converterDataJavaParaDDMMAAAA(strDATALANCAM, ".");


          if(lancamentos.verificarSeClaveExiste(conn, strCLAVE) == true)
          {              
            //----------------- excluir registro -------------------------------------
            if(lngNAOPRIMEIRAFORMULA < 0) 
            {
               intErro = lancamentos.excluirUmRegistroDaTabelaLancamentos(conn, strCLAVE);  
               if(intErro > 0)
               {
                 return intErro;
               }
            } 
            else
            {
             //------------ alterar registro -------------------------------------
             intErro =  lancamentos.alterarUmRegistroEmLancamentos(conn,
                strCLAVE                  ,
                strDATALANCAM             ,
                strDEBITOREDUZIDO         ,
                strDEBITOLONGO            ,
                strCREDITOREDUZIDO        ,
                strCREDITOLONGO           ,
                strVALORDEBITO            ,
                strVALORCREDITO           ,
                strCODIGOHISTORICO        ,
                strCOMPLEMENTO            ,
                strNAOPRIMEIRAFORMULA     ,
                strNOMECONTADEBITO        ,
                strNOMECONTACREDITO       ,
                strTEXTOCODIGOHISTORIO    ,
                strVALORPARTIDA           ,
                strInicioDoPeriodoContabil,
                strFimDoPeriodoContabil   );
              if(intErro > 0)
              {
                 return intErro;
              } 
            }         
          }
          else // Se n�o encontrar o registro na tabela Lancamentos 
          {
             //-------------- gravar novo registro -------------------------------
             intErro = lancamentos.incluirRegistroLancamentos(conn,
                strCLAVE                  ,
                strDATALANCAM             ,
                strDEBITOREDUZIDO         ,
                strDEBITOLONGO            ,
                strCREDITOREDUZIDO        ,
                strCREDITOLONGO           ,
                strVALORDEBITO            ,
                strVALORCREDITO           ,
                strCODIGOHISTORICO        ,
                strCOMPLEMENTO            ,
                strNAOPRIMEIRAFORMULA     ,
                strNOMECONTADEBITO        ,
                strNOMECONTACREDITO       ,
                strTEXTOCODIGOHISTORIO    ,
                strVALORPARTIDA           ,
                strInicioDoPeriodoContabil,
                strFimDoPeriodoContabil   );      
              if(intErro > 0)
              {
                 return intErro;
              } 
          }
          //------------------------------------------------------------------
        } //Fim while
        //.........................................    
      } //Fim try
      catch(SQLException e)
      {
        System.out.println("SQL Exception... 2. Erro dos Bravos no UCalamAux");
        e.printStackTrace();
      }
      //---------------------------------------------------
      return intErro; 
   } 
   
   //============= verificar Se Ha Claves Repetidas Em Lancamaux =========
   public  int    verificarSeHaClavesRepetidasEmLancamaux(Connection con)
   {
      int  intErro     = 0;
      int  intContagem = 0;
      long lngClaves  = 0;
      //---------------------------------
      if(conn == null)
      { 
         ativarConexaoFirebirdLancamAux();
      }
      //----------------------------------
      try
      {
        strConsultaSQL = "select clave, count( clave) as contagem  from lancamaux group by clave";
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
        while (rs.next())
        {
           lngClaves   = rs.getLong(1);    
           intContagem = rs.getInt(2);

           if(intContagem > 1)
           {
              //"522 H� Claves repetidas na tabela LancamAux"
              intErro  = 522;
              System.out.println("A Clave " + lngClaves + " est� repetida " + intContagem + " vezes");
           }
        }
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... 1. Erro dos Bravos no PlanoDeContas");
       e.printStackTrace();
      }


      //---------------------------------
      return intErro;
   }
 
   //================== gerarLancamentosDeEncerramentoLancAux ===========
   public  int    gerarLancamentosDeEncerramentoLancAux(Connection con,
                        String strCodigoReduzidoEnc,
                        String strCodLongEnc,
                        String strNomeContEnc)
   { 
      conn = con;
      if(conn == null)
      {
        System.out.println("2a. ULancamAux conn igual null");
        ativarConexaoFirebirdLancamAux();
      }
      else
      {
        System.out.println("2b. ULancamAux conn NOT igual null");
      }
      //.....................................

     int intErro = 0;
     //---------------------------------

     long longContaRegistros = 0;
     UPlanoContas planodecontas = new UPlanoContas();

     if(strCodigoReduzidoEnc.equals("") ||
        strCodLongEnc.equals("")        ||
        strNomeContEnc.equals("")       )
     {
         //'513 Algum campo de entrada de dados est� vazio'
         //intGerarLancamentosDeEncerramentoLancAux = 513;
         intErro = 513;
         return intErro;
     }

     long   lngCODIGOREDUZIDO         = 0;
     String strCODIGOREDUZIDO         = "";
     String strTIPODECONTA            = "";
     String strCODIGODECLASSIFICACAO  = "";
     String strNOMEDACONTA            = "";
     double dblSALDOINICIACAO         = 0;
     String strSALDOINICIACAO         = "";
     long   lngGRAU                   = 0;
     String strGRAU                   = "";
     String strDATAINIC               = "";
     String strDATAFIN                = "";
     double dblSALDINICDEB            = 0;
     String strSALDINICDEB            = "";
     double dblSALDINICCRED           = 0;
     String strSALDINICCRED           = "";
     double dblMOVDEB                 = 0;
     String strMOVDEB                 = "";
     double dblMOVCRED                = 0;
     String strMOVCRED                = "";
     double dblSALDFINDEB             = 0;
     String strSALDFINDEB             = "";
     double dblSALDFINCRED            = 0;
     String strSALDFINCRED            = "";

      UCalamGeral calamgeral = new UCalamGeral();
 
      strConsultaSQL = "  select * from planodecontas " +
        " where tipodeconta = 'A' " +
        " and (codigodeclassificacao like('3%') or codigodeclassificacao like('4%') )";

      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
        while (rs.next())
        {
          lngCODIGOREDUZIDO         = rs.getLong( 1);
          strCODIGOREDUZIDO         = rs.getString( 1);
          strTIPODECONTA            = rs.getString( 2);
          strCODIGODECLASSIFICACAO  = rs.getString( 3);
          strNOMEDACONTA            = rs.getString( 4);
          dblSALDOINICIACAO         = rs.getDouble( 5);
          strSALDOINICIACAO         = rs.getString( 5);
          lngGRAU                   = rs.getLong( 6);
          strGRAU                   = rs.getString( 6);
          strDATAINIC               = rs.getString( 7);
          strDATAFIN                = rs.getString( 8);
          dblSALDINICDEB            = rs.getDouble( 9);
          strSALDINICDEB            = rs.getString( 9);
          dblSALDINICCRED           = rs.getDouble(10);
          strSALDINICCRED           = rs.getString(10);
          dblMOVDEB                 = rs.getDouble(11);
          strMOVDEB                 = rs.getString(11);
          dblMOVCRED                = rs.getDouble(12);
          strMOVCRED                = rs.getString(12);
          dblSALDFINDEB             = rs.getDouble(13);
          strSALDFINDEB             = rs.getString(13);
          dblSALDFINCRED            = rs.getDouble(14);
          strSALDFINCRED            = rs.getString(14);

          strDATAINIC               = calamgeral.converterDataJavaParaDDMMAAAA(strDATAINIC, ".");
          strDATAFIN                = calamgeral.converterDataJavaParaDDMMAAAA(strDATAFIN, ".");

          //String linha = "Linha: " +
          //               rs.getString( 1) + "  " +
          //               rs.getString( 2) + "  " +
          //               rs.getString( 3) + "  " +
          //               rs.getString( 4) + "  " +
          //               rs.getString( 5) + "  " +
          //               rs.getString( 6) + "  " +
          //               calamgeral.converterDataJavaParaDDMMAAAA(strDATAINIC, ".") + "  " +
          //               calamgeral.converterDataJavaParaDDMMAAAA(strDATAFIN, ".")  + "  " +
          //               rs.getString( 9) + "  " +
          //               rs.getString(10) + "  " +
          //               rs.getString(11) + "  " +
          //               rs.getString(12) + "  " +
          //               rs.getString(13) + "  " +
          //               rs.getString(14);
          //System.out.println(linha);
      
          //------------------------------------------------------------------

          //------- debito = 0 e credito = 0 -----
          if (dblSALDFINDEB  == 0 &&
              dblSALDFINCRED == 0 )
          {
              continue; //GoTo Prossegue;
          }

          //------- debito > 0 e credito = 0 ----
          if (dblSALDFINDEB  > 0 &&
              dblSALDFINCRED == 0 )
          {
             longContaRegistros = longContaRegistros + 1;

             intErro = incluirRegistro(conn,
               Long.toString(longContaRegistros), //String strClave,             //long
               strDATAFIN,                        //String strDataLamcam,        //String
               strCodigoReduzidoEnc,              //String strDebitoReduzido,    //long
               strCodLongEnc,                     //String strDebitoLongo,       //String
               strCODIGOREDUZIDO,                 //String strCreditoReduzido,   //long
               strCODIGODECLASSIFICACAO,          //String strCreditoLongo,      //String
               strSALDFINDEB,                     //String strValorDebito,       //double
               strSALDFINDEB,                     //String strValorCredito,      //double
               "0",                               //String strCodigoHistorico,   //int
               "Encerramento das Contas de Despesas e Receitas em " + strDATAFIN, //String strComplemento,       //String
               "0",                               //String strNaoPrimeira,       //long
               strNomeContEnc,                    //String strNomeContaDebito,   //String
               strNOMEDACONTA,                    //String strNomeContaCredito,  //String
               "-",                               //String strTextoCodHistorico, //String
               strSALDFINDEB);                    //String strValorPartida)      //String

             if(intErro > 0)
             {
                return intErro;
             }                
          }  //Fim if //End; // If
          //'------- debito = 0 e credito > 0 ----
          if (dblSALDFINDEB  == 0 &&
              dblSALDFINCRED > 0 )
          {
             longContaRegistros = longContaRegistros + 1;

             intErro = incluirRegistro(conn,
               Long.toString(longContaRegistros), //String strClave,             //long
               strDATAFIN,                        //String strDataLamcam,        //String
               strCODIGOREDUZIDO,                 //String strCreditoReduzido,   //long
               strCODIGODECLASSIFICACAO,          //String strCreditoLongo,      //String
               strCodigoReduzidoEnc,              //String strDebitoReduzido,    //long
               strCodLongEnc,                     //String strDebitoLongo,       //String
               strSALDFINCRED,                     //String strValorDebito,       //double
               strSALDFINCRED,                    //String strValorCredito,      //double
               "0",                               //String strCodigoHistorico,   //int
               "Encerramento das Contas de Despesas e Receitas em " + strDATAFIN, //String strComplemento,       //String
               "0",                               //String strNaoPrimeira,       //long
               strNOMEDACONTA,                    //String strNomeContaCredito,  //String
               strNomeContEnc,                    //String strNomeContaDebito,   //String
               "-",                               //String strTextoCodHistorico, //String
               strSALDFINDEB);                    //String strValorPartida)      //String

             if(intErro > 0)
             {
                return intErro;
             }                
          }  //Fim if //End; // If
          //------------------------------------------------------------------ 
          //...........................................................
          if (dblSALDFINDEB  > 0 &&
              dblSALDFINCRED > 0 )
          {
             //'511 Saldo Devedor e Saldo Credor, ao mesmo tempo ambos maiores do que ZERO. Investique o ERRO
             intErro = 511;
             return intErro;
          }
          //'------- debito ou credito < 0 ------ ERRO
          if (dblSALDFINDEB  < 0 ||
              dblSALDFINCRED < 0 )
          {
             //'512 Saldo Devedor ou Saldo Credor,  menor do que ZERO. Investique o ERRO'
             intErro = 512;
             return intErro;
          }
          //...........................................
 
          //System.out.println(linha);
        } //Fim while rs.next()

        //System.out.println("select realizado\n");
      } //Fim try

      catch(SQLException e)
      {
        System.out.println("SQL Exception... 1. Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      }



/*
      //...........................................................
      If (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfindeb').AsCurrency  > 0) And
         (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfincred').AsCurrency > 0) Then
      begin
         //'511 Saldo Devedor e Saldo Credor, ao mesmo tempo ambos maiores do que ZERO. Investique o ERRO
         GerarLancamentosDeEncerramentoLancAux := 511;
         DataModule1Basico.ClientDataSetLancAux.CancelUpdates;
         Exit;
      End;
      //'------- debito ou credito < 0 ------ ERRO
      If (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfindeb').AsCurrency  < 0) or
         (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfincred').AsCurrency < 0) Then
      begin
         //'512 Saldo Devedor ou Saldo Credor,  menor do que ZERO. Investique o ERRO'
         GerarLancamentosDeEncerramentoLancAux := 512;
         DataModule1Basico.ClientDataSetLancAux.CancelUpdates;
         Exit;
      End;
      //...........................................


*/
     //----------------------------------
     return intErro;
   }

   //========================== main =========================================  
   public static void main(String[] args)
   {
    //-----------------------------------------
    if(args.length > 0) //== 1)
    {
      System.out.println("\nOtto Fuchshuber\nJavaCalamus\n" + etiqueta);
      return;
    }
    //-----------------------------------------


     String strMensagemDeErro = "";
     long   lngResultado = 0;
     double dblResultado = 0;
     Connection conec = null;
     String strConsultaSQL = "";
     double dblSomaValorDebito = 0;
     double dblSomaValorCredito = 0;
     ULancamAux lancamaux = new ULancamAux();
     UCalamGeral calamgeral = new UCalamGeral();
     int intErro = 0;
     int intPosicao = 0; 
     //HistoricosTableData  = new HistoricosTableData();
     HistoricosTableData m_HistoricosData = new HistoricosTableData();

     try
     {
       //lngResultado = lancamentos.exportarTodaTabelaDeLancamentos(conec);
       //lngResultado = lancamentos.exportarLancamentosDeUmPeriodo(conec, "01/07/2001","31/07/2001");
       //lngResultado   = lancamentos.exportarTabelaAuxiliarDeLancamentos(conec);
       //lancamentos.importarLancamAux(conec); 
       //lancamentos.validarDadosLancamAux(conec);
       //lancamentos.exportarTabelaAuxiliarDeLancamentos(conec);
       //strConsultaSQL      = "Select sum(valordebito) from lancamaux";  
       //dblSomaValorDebito  = lancamaux.somarColunaTabelaLancamentos(conec,strConsultaSQL);
       
       //NumberFormat nf = NumberFormat.getInstance();
       //System.out.println("Soma ValorDebito: " + nf.format(dblSomaValorDebito)); 

       //strConsultaSQL      = "Select sum(valorcredito) from lancamaux";  
       //dblSomaValorCredito  = lancamaux.somarColunaTabelaLancamentos(conec,strConsultaSQL);
       //System.out.println("Soma ValorCredito: " + nf.format(dblSomaValorCredito));

       //System.out.println("\nmain - contagem: " + lngResultado);

       //intErro = lancamaux.validarDadosLancamAux(conec);    //esvaziarTabelaAuxiliar(conec);        
       //if(intErro > 0)
       //{
       //   System.out.println("validarDadosLancamAux: " + calamgeral.textoDeErro(intErro));
       //}
       //m_HistoricosData.retrieveDataHistoricosLTD("select * from historicos", m_HistoricosData.conn);
       //intPosicao = m_HistoricosData.acharCodidgoHistorico(conec,"15"); 
       //System.out.println("Posicao: " + intPosicao);

       String strClave             = "8669";             //long
       String strDataLamcam        = "14/12/2000";        //String
       String strDebitoReduzido    = "131";        //long
       String strDebitoLongo       = "2.1.6.007";       //String
       String strCreditoReduzido   = "8";   //long
       String strCreditoLongo      = "1.1.2.003";      //String
       String strValorDebito       = "1500,25";       //double
       String strValorCredito      = "1500,25";      //double
       String strCodigoHistorico   = "1";   //int
       String strComplemento       = "104216-Cecilio's do Nascimento acid em 05.11.00 com o carro 017, 2parc alem dos 70 caracteres";       //String
       String strNaoPrimeira       = "0";       //long
       String strNomeContaDebito   = "OUTRAS CONTAS A PAGAR       ";   //String
       String strNomeContaCredito  = "UNIBANCO S.A.-AG.25 AGOSTO-CAXIAS       ";  //String
       String strTextoCodHistorico = "Pago conf.cheque n.                     "; //String
       String strValorPartida      = "1500.25";     //String


       //intErro = lancamaux.incluirRegistro( conec,
       //   strClave,             //long
       //   strDataLamcam,        //String
       //   strDebitoReduzido,    //long
       //   strDebitoLongo,       //String
       //   strCreditoReduzido,   //long
       //   strCreditoLongo,      //String
       //   strValorDebito,       //double
       //   strValorCredito,      //double
       //   strCodigoHistorico,   //int
       //   strComplemento,       //String
       //   strNaoPrimeira,       //long
       //   strNomeContaDebito,   //String
       //   strNomeContaCredito,  //String
       //   strTextoCodHistorico, //String
       //   strValorPartida
       //  );      //String

       //lancamaux.copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(conec,"7187"); // String strCNPF)

       //intErro = lancamaux.alterarUmCampoDeUmRegistro(conec, 
       //       "7598"               , //strClave, 
       //       "NAOPRIMEIRAFORMULA" , //strCampo, 
       //       "-7598"              , //   strNovoConteudo,
       //       false                  //bolComAspasSimples
       //   );

       //intErro = lancamaux.verificarSeHaApenasUmaData(conec);
       //lngResultado = lancamaux.obterCNPFDeUmRegistroDeLancamaux(conec);
       //intErro = lancamaux.gerarLancamentosDeEncerramentoLancAux( conec,
       //                 "364",
       //                 "5.1.1.001",
       //                 "Encerramento do exercicio");

       //intErro = lancamaux.renumerarClavesLancamAux(conec);

       //System.out.println("\nintErro = " + intErro);         
       //System.out.println(lancamaux.renumerarCNPFemLancamaux(conec) );

       //strMensagemDeErro = lancamaux.conferirSomaLancMultipoEmLancamAux(conec).trim();
       //if(strMensagemDeErro.equals(""))
       //{
       //  System.out.println("Os Lancamentos Multiplos estao balanceados");
       //}
       //else
       //{
       //  System.out.println(strMensagemDeErro); 
       //} 
       
       System.out.println(lancamaux.obterDataMinimaDaTabelaLancamAux(conec) + " " + lancamaux.obterDataMaximaDaTabelaLancamAux(conec));

     }
     catch(Exception ex)
     {
       ex.printStackTrace();
     }

  } //Fim main

    //=========================================================

  public void ativarConexaoFirebird() 
  {
 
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



} // fim class ULancamAux




/*
//############################ DELPHI #######################################

//============================= implementatrion ===============================
implementation

uses DataModule1BasicoCLX, DataModule2AuxiliarCLX, SysUtils, DB, SqlExpr,
  UPlanoContas, ULancamAux;

{ TLancamAux }

function TLancamAux.AplicarAtualizacao: Integer;
begin
   AplicarAtualizacao := 0;

   if (DataModule1Basico.ClientDataSetLancAux.ApplyUpdates(0)  > 0 ) then
   begin
     {111 Erro ao aplicar Apply Updates}
     AplicarAtualizacao := 111;
     exit;
   end;

end;

function TLancamAux.BuscarMaiorClave: Integer;
begin
  BuscarMaiorClave := 0;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select max(clave) from lancamaux';
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

  BuscarMaiorClave  := DataModule1AuxiliarCLX.SQLDataSetLancamSecund.fieldbyname('max').AsInteger;

  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamaux order by clave';
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;
  //..................................................


end;

procedure TLancamAux.CancelarOperacao;
begin
  DataModule1Basico.ClientDataSetLancAux.Cancel;
end;

procedure TLancamAux.CancelarUpdates;
begin
  DataModule1Basico.ClientDataSetLancAux.CancelUpdates;
end;

function TLancamAux.ContagemDeRegistros: Integer;
begin
  ContagemDeRegistros := DataModule1Basico.ClientDataSetLancAux.RecordCount;
end;

constructor TLancamAux.Create;
begin

end;

procedure TLancamAux.EditarRegistroExistente;
begin
  DataModule1Basico.ClientDataSetLancAux.Edit;
end;

function TLancamAux.EsvaziarTabelaAuxiliar: Integer;
begin
  //------------------------------------------------
  EsvaziarTabelaAuxiliar := 0;
  if DataModule1Basico.SQLDataSetLancAux.RecordCount > 0 then
     //ShowMessage('CHEIO: RecordCount = ' + IntToStr(DataModule1_Basico.SQLDataSetLancAux.RecordCount))
  else
  begin
     {'503 A Tabela LANCAMAUX est� j� vazia'}
     EsvaziarTabelaAuxiliar := 503;
     exit;
  end;
  //------------------------------------------------

  DataModule1Basico.SQLDataSetLancAux.Close;
  DataModule1Basico.SQLDataSetLancAux.CommandType := ctQuery;
  DataModule1Basico.SQLDataSetLancAux.CommandText := 'DELETE FROM LANCAMAUX';
  DataModule1Basico.SQLDataSetLancAux.ExecSQL;

  DataModule1Basico.SQLDataSetLancAux.Close;
  DataModule1Basico.SQLDataSetLancAux.CommandType := ctQuery;
  DataModule1Basico.SQLDataSetLancAux.CommandText := 'SELECT * FROM LANCAMAUX';
  DataModule1Basico.SQLDataSetLancAux.Open;

  if DataModule1Basico.ClientDataSetLancAux.ChangeCount = 0 then
    DataModule1Basico.ClientDataSetLancAux.Refresh
  else
  begin
    //'500 LancamAux: ChangeLog n�o est� vazio'
    EsvaziarTabelaAuxiliar := 500;
  end;

end;

procedure TLancamAux.ExcluirRegistro;
begin
  DataModule1Basico.ClientDataSetLancAux.Delete;
end;

procedure TLancamAux.GravarRegistro;
begin
  DataModule1Basico.ClientDataSetLancAux.Post;
end;

//========================= decompor em varias fun��es ou procedimentos ===============
procedure TLancamAux.IncluirRegistroNovo;
begin
  DataModule1Basico.ClientDataSetLancAux.Insert;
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
   DataModule1Basico.ClientDataSetLancAux.Append;
//   DataModule1Basico.ClientDataSetHistoric.FieldByName('codigohistorico').AsInteger := BuscarMaiorCodigoDeHistorico;   //StrToInt(Trim(edtCodigoHistorico.text));
//   DataModule1Basico.ClientDataSetHistoric.FieldByName('textohistorico').AsString   := ansTextHist; //edtTextoHistorico.Text;
   DataModule1Basico.ClientDataSetHistoric.Post;
   DataModule1Basico.ClientDataSetHistoric.ApplyUpdates(0);


end;
}
//=================================== fim decompor =============================


function TLancamAux.LocalizarClave(strClave: AnsiString): Integer;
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

  if DataModule1Basico.ClientDataSetLancAux.Locate('Clave',strClave,[loCaseInsensitive]) = true then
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

procedure TLancamAux.MoverFimTabela;
begin
  DataModule1Basico.ClientDataSetLancAux.Last;
  PovoarCampos;
end;

procedure TLancamAux.MoverInicioTabela;
begin
  DataModule1Basico.ClientDataSetLancAux.First;
  PovoarCampos;
end;

procedure TLancamAux.MoverRegistroAnterior;
begin
  DataModule1Basico.ClientDataSetLancAux.Prior;
  if DataModule1Basico.ClientDataSetLancAux.Bof then
  begin
     DataModule1Basico.ClientDataSetLancAux.First;
  end;
  PovoarCampos;
end;

procedure TLancamAux.MoverRegistroSeguinte;
begin
  DataModule1Basico.ClientDataSetLancAux.Next;
  if DataModule1Basico.ClientDataSetLancAux.Eof then
  begin
    DataModule1Basico.ClientDataSetLancAux.Last;
  end;
  PovoarCampos;
end;

procedure TLancamAux.PovoarCampos;
begin

   FintClave             := DataModule1Basico.ClientDataSetLancAux.FieldByName('Clave').AsInteger ;
   FstrDataLamcam        := DataModule1Basico.ClientDataSetLancAux.FieldByName('DataLancam').AsString;
   FintDebitoReduzido    := DataModule1Basico.ClientDataSetLancAux.FieldByName('DebitoReduzido').AsInteger;
   FstrDebitoLongo       := DataModule1Basico.ClientDataSetLancAux.FieldByName('DebitoLongo').AsString;
   FintCreditoReduzido   := DataModule1Basico.ClientDataSetLancAux.FieldByName('CreditoReduzido').AsInteger;
   FstrCreditoLongo      := DataModule1Basico.ClientDataSetLancAux.FieldByName('CreditoLongo').AsString;
   FcurValorDebito       := DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorDebito').AsCurrency;
   FcurValorCredito      := DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorCredito').AsCurrency;
   FintCodigoHistorico   := DataModule1Basico.ClientDataSetLancAux.FieldByName('CodigoHistorico').AsInteger;
   FstrComplemento       := DataModule1Basico.ClientDataSetLancAux.FieldByName('Complemento').AsString;
   FintNaoPrimeira       := DataModule1Basico.ClientDataSetLancAux.FieldByName('NaoPrimeiraFormula').AsInteger;
   FstrNomeContaDebito   := DataModule1Basico.ClientDataSetLancAux.FieldByName('NomeContaDebito').AsString;
   FstrNomeContaCredito  := DataModule1Basico.ClientDataSetLancAux.FieldByName('NomeContaCredito').AsString;
   FstrTextoCodHistorico := DataModule1Basico.ClientDataSetLancAux.FieldByName('TextoCodigoHistorio').AsString;
   FstrValorPartida      := DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorPartida').AsString;

end;

procedure TLancamAux.PreencherRegistro(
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
{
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
}
       DataModule1Basico.ClientDataSetLancAux.FieldByName('Clave').AsInteger            := PintClave;           //FintClave;
       DataModule1Basico.ClientDataSetLancAux.FieldByName('DataLancam').AsString        := PstrDataLamcam;      //FstrDataLamcam;
       DataModule1Basico.ClientDataSetLancAux.FieldByName('DebitoReduzido').AsInteger   := PintDebitoReduzido;  //FintDebitoReduzido;
       DataModule1Basico.ClientDataSetLancAux.FieldByName('DebitoLongo').AsString       := PstrDebitoLongo;     //FstrDebitoLongo;
       DataModule1Basico.ClientDataSetLancAux.FieldByName('CreditoReduzido').AsInteger  := PintCreditoReduzido; //FintCreditoReduzido;
       DataModule1Basico.ClientDataSetLancAux.FieldByName('CreditoLongo').AsString      := PstrCreditoLongo;    //FstrCreditoLongo;
       DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorDebito').AsCurrency     := PcurValorDebito;     //FcurValorDebito;
       DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorCredito').AsCurrency    := PcurValorCredito;    //FcurValorCredito;
       DataModule1Basico.ClientDataSetLancAux.FieldByName('CodigoHistorico').AsInteger  := PintCodigoHistorico; //FintCodigoHistorico;
       DataModule1Basico.ClientDataSetLancAux.FieldByName('Complemento').AsString       := PstrComplemento;     //FstrComplemento;
       DataModule1Basico.ClientDataSetLancAux.FieldByName('NaoPrimeiraFormula').AsInteger      := PintNaoPrimeira;     //FintNaoPrimeira;
       DataModule1Basico.ClientDataSetLancAux.FieldByName('NomeContaDebito').AsString   := PstrNomeContaDebito; //FstrNomeContaDebito;
       DataModule1Basico.ClientDataSetLancAux.FieldByName('NomeContaCredito').AsString  := PstrNomeContaCredito; //FstrNomeContaCredito;
       DataModule1Basico.ClientDataSetLancAux.FieldByName('TextoCodigoHistorio').AsString := PstrTextoCodHistorico; //FstrTextoCodHistorico;
       DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorPartida').AsString      := PstrValorPartida;     //FstrValorPartida;

       //20/08/2003
      { DataModule1Basico.ClientDataSetLancAux.Post;
       if DataModule1Basico.ClientDataSetLancAux.ApplyUpdates(0) > 0 then
       begin
           //'505 Erro: DataModule1Basico.ClientDataSetLancAux.ApplyUpdates(0) deu valor maior do que zero'
       end;
      }
end;

procedure TLancamAux.RefrescarDataSetProvider;
begin
  DataModule1Basico.ClientDataSetLancAux.Close;
  DataModule1Basico.ClientDataSetLancAux.CommandText := 'select * from Lancamentos';
  DataModule1Basico.ClientDataSetLancAux.Open
end;

procedure TLancamAux.ReverterRegistro;
begin
  DataModule1Basico.ClientDataSetLancAux.RevertRecord;
end;

function TLancamAux.TextoDeErro(intCodErro: Integer): AnsiString;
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

      // Lancamaux
      500: TextoDeErro := '500 LancamAux: ChangeLog n�o est� vazio';
      503: TextoDeErro := '503 A Tabela LANCAMAUX est� j� vazia';

      end;
end;

function TLancamAux.SomarDebitos: Currency;
var
  curSomaDebito: Currency;
begin
  SomarDebitos := 0;

  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.CommandText := 'select sum(valorDebito) as SomaDebito from lancamaux where naoprimeiraformula > 0'; // + Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Open;

  curSomaDebito  := DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.fieldbyname('SomaDebito').AsCurrency;
  SomarDebitos := curSomaDebito;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.CommandText := 'select * from lancamaux'; // where naoprimeiraformula = ' + Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Open;
  //..................................................


end;

function TLancamAux.SomarCreditos: Currency;
var
  curSomaCredito: Currency;
begin
  SomarCreditos := 0;

  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.CommandText := 'select sum(valorCredito) as SomaCredito from lancamaux where naoprimeiraformula > 0'; //+ Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Open;

  curSomaCredito := DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.fieldbyname('SomaCredito').AsCurrency;
  SomarCreditos  := curSomaCredito;

  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.CommandText := 'select * from lancamaux'; // where naoprimeiraformula = ' + Trim(strNPF);
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Open;
  //..................................................


end;



function TLancamAux.ExclusaoInclusaoVirtualDeLancamento(
  strClave: AnsiString): Integer;
var
  intNaoPrimeiraFormula: Integer;
  intErro:  Integer;
  intClave: Integer;

begin
  ExclusaoInclusaoVirtualDeLancamento := 0;
  intNaoPrimeiraFormula := 0;
  intClave := StrToInt(Trim(strClave));

  if DataModule1Basico.ClientDataSetLancAux.FieldByName('Clave').AsInteger = intClave then
  begin
    intNaoPrimeiraFormula := DataModule1Basico.ClientDataSetLancAux.FieldByName('NaoPrimeiraFormula').AsInteger * -1;
    DataModule1Basico.ClientDataSetLancAux.Edit;
    DataModule1Basico.ClientDataSetLancAux.FieldByName('NaoPrimeiraFormula').AsInteger := intNaoPrimeiraFormula;
    DataModule1Basico.ClientDataSetLancAux.Post;

    intErro := DataModule1Basico.ClientDataSetLancAux.ApplyUpdates(0);
    if intErro > 0 then
    begin
      intNaoPrimeiraFormula := 505;
    end;
  end
  else
  begin
    // N�o encontrou a clave
    intNaoPrimeiraFormula := 506;
  end;


end;


function TLancamAux.VerificarSeTodosRegistrosTemNPFnegativa: Integer;
var
  intContaCNPF:         Integer;
  intContaCNPFNegativo: Integer;
begin
  intContaCNPF         := 0;
  intContaCNPFNegativo := 0;
  VerificarSeTodosRegistrosTemNPFnegativa := 0;

  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.CommandText := 'select count(naoprimeiraformula) as ContaNPF from lancamaux where naoprimeiraformula > 0';
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Open;

  intContaCNPF := DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.fieldbyname('ContaNPF').AsInteger;

  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.CommandText := 'select count(naoprimeiraformula) as ContaNPFNegativo from lancamaux where naoprimeiraformula <= 0';
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Open;

  intContaCNPFNegativo := DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.fieldbyname('ContaNPFNegativo').AsInteger;

  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.CommandText := 'select * from lancamaux';
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Open;
  //..................................................
  VerificarSeTodosRegistrosTemNPFnegativa := intContaCNPF - intContaCNPFNegativo;


end;

function TLancamAux.VerificarSeHaApenasUmaData: Integer;
var
  intContaDatas:         Integer;

begin
  intContaDatas              := 0;
  VerificarSeHaApenasUmaData := 0;

  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.CommandText := 'select distinct datalancam from lancamaux';
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Open;

  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.First;
  while DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Eof = false do
  begin
    intContaDatas := intContaDatas + 1;
    DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Next;
  end;

  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.CommandText := 'select * from lancamaux';
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Open;
  //..................................................
  VerificarSeHaApenasUmaData := intContaDatas;

end;

function TLancamAux.VerificarSeHaApenasUmCNPF: Integer;
var
  intContaCNPF:         Integer;

begin
  intContaCNPF              := 0;
  VerificarSeHaApenasUmCNPF := 0;

  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.CommandText := 'select distinct naoprimeiraformula from lancamaux where naoprimeiraformula > 0';
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Open;

  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.First;
  while DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Eof = false do
  begin
    intContaCNPF := intContaCNPF + 1;

    DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Next;
  end;
  //intContaCNPF := DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.RecordCount;

  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.CommandText := 'select * from lancamaux';
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Open;
  //..................................................
  VerificarSeHaApenasUmCNPF := intContaCNPF;

end;

(* *)

function TLancamAux.CopiarParaTabelaLancamentos: Integer;
var
   strClave: AnsiString;
begin
  CopiarParaTabelaLancamentos := 0;
  //DataModule1Basico.SQLDataSetLancam.First;
  DataModule1Basico.ClientDataSetLancAux.First;

  //while DataModule1Basico.SQLDataSetLancam.Eof = false do
  while DataModule1Basico.ClientDataSetLancAux.Eof = false do
  begin
    strClave := '';
    strClave := DataModule1Basico.ClientDataSetLancam.FieldByName('Clave').AsString;
    //---------------- excluir, incluir ou alterar registro
    if DataModule1Basico.ClientDataSetLancam.Locate('Clave',strClave,[loCaseInsensitive]) = true then
    begin
      { Encontrado 0 (zero) representa sem erro, no caso, sucesso na localiza��o}
      //----------------- excluir registro -------------------------------------
      if DataModule1Basico.ClientDataSetLancam.FieldByName('naoprimeiraformula').AsInteger < 0 then
      begin
         DataModule1Basico.ClientDataSetLancam.Delete;
      end
      else //------------ alterar registro -------------------------------------
      begin
         DataModule1Basico.ClientDataSetLancam.Edit; //.Append;

         //DataModule1Basico.ClientDataSetLancam.FieldByName('Clave').AsInteger              :=
         //  DataModule1Basico.ClientDataSetLancAux.FieldByName('Clave').AsInteger ;

         //DataModule1Basico.ClientDataSetLancam.FieldByName('DataLancam').AsString          :=
         //  DataModule1Basico.ClientDataSetLancAux.FieldByName('DataLancam').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('DebitoReduzido').AsInteger     :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('DebitoReduzido').AsInteger;

         DataModule1Basico.ClientDataSetLancam.FieldByName('DebitoLongo').AsString         :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('DebitoLongo').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('CreditoReduzido').AsInteger    :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('CreditoReduzido').AsInteger;

         DataModule1Basico.ClientDataSetLancam.FieldByName('CreditoLongo').AsString        :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('CreditoLongo').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('ValorDebito').AsCurrency       :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorDebito').AsCurrency;

         DataModule1Basico.ClientDataSetLancam.FieldByName('ValorCredito').AsCurrency      :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorCredito').AsCurrency;

         DataModule1Basico.ClientDataSetLancam.FieldByName('CodigoHistorico').AsInteger    :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('CodigoHistorico').AsInteger;

         DataModule1Basico.ClientDataSetLancam.FieldByName('Complemento').AsString         :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('Complemento').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('NaoPrimeiraFormula').AsInteger :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('NaoPrimeiraFormula').AsInteger;

         DataModule1Basico.ClientDataSetLancam.FieldByName('NomeContaDebito').AsString     :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('NomeContaDebito').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('NomeContaCredito').AsString    :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('NomeContaCredito').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('TextoCodigoHistorio').AsString :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('TextoCodigoHistorio').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('ValorPartida').AsString        :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorPartida').AsString;

         DataModule1Basico.ClientDataSetLancam.Post;
         try
           DataModule1Basico.ClientDataSetLancam.ApplyUpdates(0)
         except
           CopiarParaTabelaLancamentos := 501;
         end;

      end
    end
    else  //-------------- gravare novo registro -------------------------------
    begin // N�o encontrado - gravar registro novo
      {'Clave N�O encontrada'}
         DataModule1Basico.ClientDataSetLancam.Append;

         DataModule1Basico.ClientDataSetLancam.FieldByName('Clave').AsInteger              :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('Clave').AsInteger ;

         DataModule1Basico.ClientDataSetLancam.FieldByName('DataLancam').AsString          :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('DataLancam').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('DebitoReduzido').AsInteger     :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('DebitoReduzido').AsInteger;

         DataModule1Basico.ClientDataSetLancam.FieldByName('DebitoLongo').AsString         :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('DebitoLongo').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('CreditoReduzido').AsInteger    :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('CreditoReduzido').AsInteger;

         DataModule1Basico.ClientDataSetLancam.FieldByName('CreditoLongo').AsString        :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('CreditoLongo').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('ValorDebito').AsCurrency       :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorDebito').AsCurrency;

         DataModule1Basico.ClientDataSetLancam.FieldByName('ValorCredito').AsCurrency      :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorCredito').AsCurrency;

         DataModule1Basico.ClientDataSetLancam.FieldByName('CodigoHistorico').AsInteger    :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('CodigoHistorico').AsInteger;

         DataModule1Basico.ClientDataSetLancam.FieldByName('Complemento').AsString         :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('Complemento').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('NaoPrimeiraFormula').AsInteger :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('NaoPrimeiraFormula').AsInteger;

         DataModule1Basico.ClientDataSetLancam.FieldByName('NomeContaDebito').AsString     :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('NomeContaDebito').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('NomeContaCredito').AsString    :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('NomeContaCredito').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('TextoCodigoHistorio').AsString :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('TextoCodigoHistorio').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('ValorPartida').AsString        :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorPartida').AsString;

         DataModule1Basico.ClientDataSetLancam.Post;

    end;


    //-------------------------------------------------------
    DataModule1Basico.ClientDataSetLancAux.Next;
  end;

  try
      DataModule1Basico.ClientDataSetLancam.ApplyUpdates(0)
  except
      CopiarParaTabelaLancamentos := 501;
  end;


end;

(* *)
{ ========================================================================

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
  ========================================================================
}



function TLancamAux.AbrirTabelaLancamAux: Integer;
begin
  AbrirTabelaLancamAux := 0;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.CommandText := 'select * from lancamaux order by clave';
  DataModule1AuxiliarCLX.SQLDataSetLancamSecund.Open;

end;

function TLancamAux.EsportarTabelaAuxiliarDeLancamentos: Integer;
var
   intContagemDeCampos: Integer;
   intI:                Integer;
   ansArquivExport:     AnsiString;
   ArquivoTexto:        TextFile;

begin
   EsportarTabelaAuxiliarDeLancamentos := 0;
   ansArquivExport := '';

   AssignFile(ArquivoTexto,'Lancamen.txt');

   Rewrite(ArquivoTexto);

   //...................................
   DataModule1Basico.SQLDataSetLancAux.Active := false;
   DataModule1Basico.SQLDataSetLancAux.CommandText := 'Select * From Lancamaux Order By clave';
   DataModule1Basico.SQLDataSetLancAux.Active := true;

   if DataModule1Basico.SQLDataSetLancAux.IsEmpty = true then //.RecordCount = 0 then
   begin
      EsportarTabelaAuxiliarDeLancamentos := 508 ; // '508 A Tabela LANCAMAUX est� vazia'
      CloseFile(ArquivoTexto);
      Exit;
   end;

   intContagemDeCampos := DataModule1Basico.SQLDataSetLancAux.FieldCount;

   DataModule1Basico.SQLDataSetLancAux.First;
   while DataModule1Basico.SQLDataSetLancAux.Eof = false do
   begin
     //-------------------------------------------------------
     ansArquivExport := '"';
     for intI := 0 to intContagemDeCampos - 1 do
     begin
       if DataModule1Basico.SQLDataSetLancAux.Fields[intI].IsNull = true then
       begin
          ansArquivExport := ansArquivExport + ' ';
       end
       else
       begin
          ansArquivExport := ansArquivExport + Trim(DataModule1Basico.SQLDataSetLancAux.Fields[intI].AsString);// + '^';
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
     DataModule1Basico.SQLDataSetLancAux.Next;
   end;

   CloseFile(ArquivoTexto);


end;

function TLancamAux.GravarNoBancoDeDadosSemExclusoes: Integer;
var
  curSomaDosDebitos:  Currency;
  curSomaDosCreditos: Currency;

begin
   GravarNoBancoDeDadosSemExclusoes := 0;

   //if DataModule1Basico.ClientDataSetLancAux.ChangeCount = 0 then
   //begin
   //  //'509 ChangeCount est� igual a Zero - Nenhuma mudan�a foi efetuada'
   //  GravarNoBancoDeDadosSemExclusoes := 509;
   //  exit;
   //end;

   // 1. Excluir lan�amentos com NPF negativo
   DataModule1Basico.ClientDataSetLancAux.First;
   while DataModule1Basico.ClientDataSetLancAux.Eof = false do
   begin
      if DataModule1Basico.ClientDataSetLancAux.FieldByName('NaoPrimeiraFormula').AsInteger <= 0 then
      begin
        DataModule1Basico.ClientDataSetLancAux.Delete;
      end;
      DataModule1Basico.ClientDataSetLancAux.Next
   end;
   if DataModule1Basico.ClientDataSetLancAux.Eof then
   begin
     DataModule1Basico.ClientDataSetLancAux.Last;
   end;

   // 2. Verificar se soma d�bitos = soma creditos
   curSomaDosDebitos  := SomarDebitos;
   curSomaDosCreditos := SomarCreditos;

   if curSomaDosDebitos = curSomaDosCreditos then
   begin
   end
   else
   begin
     //'510 A Soma dos D�bitos n�o � igual � Soma dos Cr�ditos'
     GravarNoBancoDeDadosSemExclusoes := 510;
     DataModule1Basico.ClientDataSetLancAux.CancelUpdates;
     exit;
   end;

   // 3. Proceder rotina de grava�ao de toda tabela
   if DataModule1Basico.ClientDataSetLancAux.ApplyUpdates(0) > 1 then
   begin
      //'505 Erro: DataModule1Basico.ClientDataSetLancAux.ApplyUpdates(0) deu valor maior do que zero'
      GravarNoBancoDeDadosSemExclusoes := 505;
      Exit;
   end;


end;

function TLancamAux.GerarLancamentosDeEncerramentoLancAux(
           strCodigoReduzido: AnsiString;
           strCodLongEnc:     AnsiString;
           strNomeContEnc:    AnsiString): Integer;
var
  longContaRegistros: Integer;
  PlanoContas:        TPlanoContas;

label
  Prossegue;

begin
    longContaRegistros := 0;
    GerarLancamentosDeEncerramentoLancAux := 0;

    if (strCodigoReduzido = '') or
       (strCodLongEnc     = '') or
       (strNomeContEnc    = '') then
    begin
       //'513 Algum campo de entrada de dados est� vazio'
       GerarLancamentosDeEncerramentoLancAux := 513;
       Exit;
    end;

    PlanoContas := TPlanoContas.Create; 
    if PlanoContas.FiltrarClasses3e4 > 0 then
    begin
      //'219 Falhou a Filtragem pelas Classes 3 (Despesas) e 4 (Receitos)'
      GerarLancamentosDeEncerramentoLancAux := 219;
      FreeAndNil(PlanoContas);
      Exit;
    end;

    DataModule1AuxiliarCLX.ClientDataSetPlanContAux.First;
    //datPlanoContas.Recordset.MoveFirst
    //Do While Not datPlanoContas.Recordset.EOF
    while DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Eof = false do
    begin
      //------- debito = 0 e credito = 0 -----
      If (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfindeb').AsCurrency = 0) And
         (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfincred').AsCurrency = 0) Then
      begin
        GoTo Prossegue;
      End;

      //------- debito > 0 e credito = 0 ----
      //If datPlanoContas.Recordset("saldfindeb") > 0 And _
      //   datPlanoContas.Recordset("saldfincred") = 0 Then
      If (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfindeb').AsCurrency > 0) And
         (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfincred').AsCurrency = 0) Then
      begin
         longContaRegistros := longContaRegistros + 1;
         //datLancAux.Recordset.AddNew
         DataModule1Basico.ClientDataSetLancAux.Append; //.Insert;
         //'--------------------------
         DataModule1Basico.ClientDataSetLancAux.FieldByName('clave').AsInteger              :=
               longContaRegistros;
         DataModule1Basico.ClientDataSetLancAux.FieldByName('datalancam').AsString          :=
             DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('datafin').AsString;
         DataModule1Basico.ClientDataSetLancAux.FieldByName('debitoreduzido').AsInteger     :=
             StrToInt(Trim(strCodigoReduzido) );
         DataModule1Basico.ClientDataSetLancAux.FieldByName('debitolongo').AsString         :=
             strCodLongEnc;
         DataModule1Basico.ClientDataSetLancAux.FieldByName('creditoreduzido').AsInteger    :=
             DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('codigoreduzido').AsInteger;
         DataModule1Basico.ClientDataSetLancAux.FieldByName('creditolongo').AsString        :=
             DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('codigodeclassificacao').AsString;
         DataModule1Basico.ClientDataSetLancAux.FieldByName('valordebito').AsCurrency       :=
             DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfindeb').AsCurrency;
         DataModule1Basico.ClientDataSetLancAux.FieldByName('valorcredito').AsCurrency      :=
             DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfindeb').AsCurrency;
         DataModule1Basico.ClientDataSetLancAux.FieldByName('codigohistorico').AsInteger    := 0;

         DataModule1Basico.ClientDataSetLancAux.FieldByName('complemento').AsString         :=
            'Encerramento das Contas de Despesas e Receitas em '
            + DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('datafin').AsString;
         DataModule1Basico.ClientDataSetLancAux.FieldByName('naoprimeiraformula').AsInteger := 0;

         DataModule1Basico.ClientDataSetLancAux.FieldByName('nomecontadebito').AsString     :=
            strNomeContEnc;
         DataModule1Basico.ClientDataSetLancAux.FieldByName('nomecontacredito').AsString    :=
           DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('nomedaconta').AsString;
         DataModule1Basico.ClientDataSetLancAux.FieldByName('textocodigohistorio').AsString := '.';

         DataModule1Basico.ClientDataSetLancAux.FieldByName('valorpartida').AsString        :=
           DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfindeb').AsString;
         //---------------------------
         //datLancAux.Recordset.Update
         DataModule1Basico.ClientDataSetLancAux.Post;
      End; // If

//=========================================================

      //'------- debito = 0 e credito > 0 ----
      //If datPlanoContas.Recordset("saldfindeb") = 0 And _
      //   datPlanoContas.Recordset("saldfincred") > 0 Then
      If (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfindeb').AsCurrency = 0) And
         (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfincred').AsCurrency > 0) Then
      begin
         longContaRegistros := longContaRegistros + 1;
         //datLancAux.Recordset.AddNew
         DataModule1Basico.ClientDataSetLancAux.Append; //.Insert;
         //'--------------------------
         DataModule1Basico.ClientDataSetLancAux.FieldByName('clave').AsInteger :=
           longContaRegistros;

         DataModule1Basico.ClientDataSetLancAux.FieldByName('datalancam').AsString :=
           DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('datafin').AsString;

         DataModule1Basico.ClientDataSetLancAux.FieldByName('debitoreduzido').AsInteger  :=
           DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('codigoreduzido').AsInteger;

         DataModule1Basico.ClientDataSetLancAux.FieldByName('debitolongo').AsString :=
           DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('codigodeclassificacao').AsString;

         DataModule1Basico.ClientDataSetLancAux.FieldByName('creditoreduzido').AsInteger :=
           StrToInt(Trim(strCodigoReduzido) );

         DataModule1Basico.ClientDataSetLancAux.FieldByName('creditolongo').AsString  :=
           strCodLongEnc;

         DataModule1Basico.ClientDataSetLancAux.FieldByName('valordebito').AsCurrency :=
           DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfincred').AsCurrency;

         DataModule1Basico.ClientDataSetLancAux.FieldByName('valorcredito').AsCurrency :=
           DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfincred').AsCurrency;

         DataModule1Basico.ClientDataSetLancAux.FieldByName('codigohistorico').AsInteger := 0;

         DataModule1Basico.ClientDataSetLancAux.FieldByName('complemento').AsString     :=
           'Encerramento das Contas de Despesas e Receitas em '
           + DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('datafin').AsString;

         DataModule1Basico.ClientDataSetLancAux.FieldByName('naoprimeiraformula').AsInteger := 0;

         DataModule1Basico.ClientDataSetLancAux.FieldByName('nomecontadebito').AsString :=
           DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('nomedaconta').AsString;

         DataModule1Basico.ClientDataSetLancAux.FieldByName('nomecontacredito').AsString :=
           strNomeContEnc;

         DataModule1Basico.ClientDataSetLancAux.FieldByName('textocodigohistorio').AsString := '.';

         DataModule1Basico.ClientDataSetLancAux.FieldByName('valorpartida').AsString    :=
           DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfincred').AsString;
         //---------------------------
         //datLancAux.Recordset.Update
         DataModule1Basico.ClientDataSetLancAux.Post;

      End; // If

      //------- debito > 0 e credito > 0 --- ERRO
      //If datPlanoContas.Recordset("saldfindeb") > 0 And _
      //   datPlanoContas.Recordset("saldfincred") > 0 Then
      If (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfindeb').AsCurrency  > 0) And
         (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfincred').AsCurrency > 0) Then
      begin
         //'511 Saldo Devedor e Saldo Credor, ao mesmo tempo ambos maiores do que ZERO. Investique o ERRO
         GerarLancamentosDeEncerramentoLancAux := 511;
         DataModule1Basico.ClientDataSetLancAux.CancelUpdates;
         Exit;
      End;
      //'------- debito ou credito < 0 ------ ERRO
      //If datPlanoContas.Recordset("saldfindeb") < 0 Or _
      //   datPlanoContas.Recordset("saldfincred") < 0 Then
      If (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfindeb').AsCurrency  < 0) or
         (DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('saldfincred').AsCurrency < 0) Then
      begin
         //'512 Saldo Devedor ou Saldo Credor,  menor do que ZERO. Investique o ERRO'
         GerarLancamentosDeEncerramentoLancAux := 512;
         DataModule1Basico.ClientDataSetLancAux.CancelUpdates;
         Exit;
      End;
      //-----------------------------

Prossegue:

      //datPlanoContas.Recordset.MoveNext
      DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Next;
    //Loop
  end; //while

  //---------------------------------------------
  //'514 CancelUpdates(0) retornou Erro'
  if DataModule1Basico.ClientDataSetLancAux.ApplyUpdates(0) > 0 then
  begin
    DataModule1Basico.ClientDataSetLancAux.CancelUpdates;
    GerarLancamentosDeEncerramentoLancAux := 514;
    exit;
  end;




  (*




  //========= fim gerar lancamentos de encerramento ======
  //------------ Apura total de conta de encerramento ----
  dblSaldoDepois := 0;

  If datLancAux.Recordset.BOF = True And _
     datLancAux.Recordset.EOF = True Then
     MsgBox "A Tabela Auxiliar de Lancamentos esta vazia"
     Exit Sub
  End If

  datLancAux.Recordset.MoveFirst
  Do While Not datLancAux.Recordset.EOF
     If datLancAux.Recordset("debitoreduzido") = Val(edtCodigoReduzido.Text) Then
        dblSaldoDepois = dblSaldoDepois + datLancAux.Recordset("valordebito")
     End If
     If datLancAux.Recordset("creditoreduzido") = Val(edtCodigoReduzido.Text) Then
        dblSaldoDepois = dblSaldoDepois - datLancAux.Recordset("valorcredito")
     End If
     '-------------------------------------









     datLancAux.Recordset.MoveNext
  Loop
  varSaldoDepois = dblSaldoDepois
  lblContaEncerrVlr.Caption = Format(varSaldoDepois, "Currency")
  datLancAux.Recordset.MoveLast
  datLancAux.Refresh
  datLancAux.Recordset.MoveFirst
  MSFlexGrid2.Refresh
  '------------------------------------------------------

*)

end;

function TLancamAux.SomaDebitoContaEncerramento(
  strCodigoReduzido: AnsiString): Currency;
var
  strConsultaSQL: AnsiString;

begin
  // '515 Erro ao Executar a Fun��o SomaDebitoContaEncerramento'
  SomaDebitoContaEncerramento := -515;

  strConsultaSQL := '';
  strConsultaSQL := 'select sum(valordebito) as somadebito';
  strConsultaSQL := strConsultaSQL + ' from lancamaux ';
  strConsultaSQL := strConsultaSQL + ' where debitoreduzido = ' + strCodigoReduzido;

  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.CommandType := ctQuery;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.CommandText := strConsultaSQL;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Open;

  DataModule1AuxiliarCLX.ClientDataSetLancAuxSec.Close;
  DataModule1AuxiliarCLX.ClientDataSetLancAuxSec.Open;

  SomaDebitoContaEncerramento := DataModule1AuxiliarCLX.ClientDataSetLancAuxSec.FieldByName('somadebito').AsCurrency;


end;


function TLancamAux.SomaCreditoContaEncerramento(
  strCodigoReduzido: AnsiString): Currency;
var
  strConsultaSQL: AnsiString;

begin
  // '516 Erro ao Executar a Fun��o SomaCreditoContaEncerramento'
  SomaCreditoContaEncerramento := -516;

  strConsultaSQL := '';
  strConsultaSQL := 'select sum(valorcredito) as somacredito';
  strConsultaSQL := strConsultaSQL + ' from lancamaux ';
  strConsultaSQL := strConsultaSQL + ' where creditoreduzido = ' + strCodigoReduzido;

  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.CommandType := ctQuery;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.CommandText := strConsultaSQL;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Open;

  DataModule1AuxiliarCLX.ClientDataSetLancAuxSec.Close;
  DataModule1AuxiliarCLX.ClientDataSetLancAuxSec.Open;

  SomaCreditoContaEncerramento := DataModule1AuxiliarCLX.ClientDataSetLancAuxSec.FieldByName('somacredito').AsCurrency;

  strConsultaSQL := '';
  strConsultaSQL := 'select *';
  strConsultaSQL := strConsultaSQL + ' from lancamaux ';

  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Close;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.CommandType := ctQuery;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.CommandText := strConsultaSQL;
  DataModule1AuxiliarCLX.SQLDataSetLancAuxSec.Open;

  DataModule1AuxiliarCLX.ClientDataSetLancAuxSec.Close;
  DataModule1AuxiliarCLX.ClientDataSetLancAuxSec.Open;


end;


function TLancamAux.IncluirNaTabelaLancamentos: Integer;
var
   strClave:    AnsiString;
   Lancamentos: TLancamentos;
   intClave:    Integer;

begin
  IncluirNaTabelaLancamentos := 0;
  //------------------ Buscar a Maior Clave -----------------
  Lancamentos := TLancamentos.Create;
  intClave    := 0;
  intClave    := Lancamentos.BuscarMaiorClave;
  //-------------------------------------------------------

  DataModule1Basico.ClientDataSetLancAux.First;

  while DataModule1Basico.ClientDataSetLancAux.Eof = false do
  begin
         //intClave := intClave + 1;

         DataModule1Basico.ClientDataSetLancam.Insert;       //scheisse

         DataModule1Basico.ClientDataSetLancam.FieldByName('Clave').AsInteger              :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('Clave').AsInteger + intClave;

         DataModule1Basico.ClientDataSetLancam.FieldByName('DataLancam').AsString          :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('DataLancam').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('DebitoReduzido').AsInteger     :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('DebitoReduzido').AsInteger;

         DataModule1Basico.ClientDataSetLancam.FieldByName('DebitoLongo').AsString         :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('DebitoLongo').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('CreditoReduzido').AsInteger    :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('CreditoReduzido').AsInteger;

         DataModule1Basico.ClientDataSetLancam.FieldByName('CreditoLongo').AsString        :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('CreditoLongo').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('ValorDebito').AsCurrency       :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorDebito').AsCurrency;

         DataModule1Basico.ClientDataSetLancam.FieldByName('ValorCredito').AsCurrency      :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorCredito').AsCurrency;

         DataModule1Basico.ClientDataSetLancam.FieldByName('CodigoHistorico').AsInteger    :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('CodigoHistorico').AsInteger;

         DataModule1Basico.ClientDataSetLancam.FieldByName('Complemento').AsString         :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('Complemento').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('NaoPrimeiraFormula').AsInteger :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('NaoPrimeiraFormula').AsInteger;

         DataModule1Basico.ClientDataSetLancam.FieldByName('NomeContaDebito').AsString     :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('NomeContaDebito').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('NomeContaCredito').AsString    :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('NomeContaCredito').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('TextoCodigoHistorio').AsString :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('TextoCodigoHistorio').AsString;

         DataModule1Basico.ClientDataSetLancam.FieldByName('ValorPartida').AsString        :=
           DataModule1Basico.ClientDataSetLancAux.FieldByName('ValorPartida').AsString;

         DataModule1Basico.ClientDataSetLancam.Post;
    //-------------------------------------------------------
    DataModule1Basico.ClientDataSetLancAux.Next;
  end;

  try
      DataModule1Basico.ClientDataSetLancam.ApplyUpdates(0)
  except
      IncluirNaTabelaLancamentos := 501;
      FreeAndNil(Lancamentos);
  end;

  FreeAndNil(Lancamentos);

end;

*/