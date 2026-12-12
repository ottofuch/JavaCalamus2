package javacalamusteste;

// ULancamAux  //31-12-2006

import java.text.*;
import java.util.*;
import java.util.Date;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;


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
        m_dataPC.retrieveDataPCLTD(strConsultaSQL); //,conn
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
        m_HistoricosData.retrieveDataHistoricosLTD(strConsultaSQL); //, conn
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


   //-================ verSeTabelaLancamAuxVazia com con =============
   public long verSeTabelaLancamAuxVazia(Connection con)
   {
      long lngErro = 0;
      if(con == null)
      { 
         //System.out.println("verSeTabelaLancamAuxVazia conn = null ");
         ativarConexaoFirebirdLancamAux();
      }
      strConsultaSQL = "Select count(clave) from lancamaux"; 
      lngErro = contarLinhasTabelaLancamAux(strConsultaSQL);//con, strConsultaSQL);
      return lngErro;
   } //Fim verSeTabelaLancamAuxVazia com con 
   //-================ verSeTabelaLancamAuxVazia com con =============
   public long verSeTabelaLancamAuxVazia()
   {
      long lngErro = 0;
      strConsultaSQL = "Select count(clave) from lancamaux"; 
      lngErro = contarLinhasTabelaLancamAux(strConsultaSQL);//con, strConsultaSQL);
      return lngErro;
   } //Fim verSeTabelaLancamAuxVazia com con 
   //====================== ccontarLinhasTabelaLancamAux com con =================-------------
   public long contarLinhasTabelaLancamAux(Connection con, String strConsultaSQL)  //Connection con, String strConsultaSQL) 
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

   } //Fim ccontarLinhasTabelaLancamAux com con 
   //==========================================================================
   //====================== ccontarLinhasTabelaLancamAux sem con =================-------------
   public long contarLinhasTabelaLancamAux(String strConsultaSQL) 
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
        finally {
			if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
		}

        return lngContagem;
   } //Fim ccontarLinhasTabelaLancamAux sem con 
   //==========================================================================


   //=========================somarColunaTabelaLancamentos com con =================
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

   } //Fim omarColunaTabelaLancamentos com con 
   //===============================================================
   //=========================somarColunaTabelaLancamentos sem con =================
   public double somarColunaTabelaLancamentos(String strConsultaSQL) 
   {

      //if(conn == null)
      //{ 
      //  //System.out.println("somarColunaTablaLancamentos ###### conn = null #####");
      //  ativarConexaoFirebirdLancamAux();
      //}

      //System.out.println("ULancamAux - Entrando em somarColunaTabelaLancamentos()");
      //System.out.println("strConsultaSQL: " + strConsultaSQL);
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
      finally {
			if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
		}
      return dblSoma;

   } //Fim omarColunaTabelaLancamentos sem con 
   //===============================================================
  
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
     con = null;
     //-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
		//------------------------------------
		if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
		else{System.out.println("2. (:-)= Conrexao conn NOT null");}
		//----------------------------------------------------
     
     conn = konn; //con;
 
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
            new UPlanoContas();      //conn); 20220503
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

   //======================== esvaziarTabelaAuxiliar com con ======= 
/*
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
            new UPlanoContas();      //conn);   20220503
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


   } //Fim esvaziarTabelaAuxiliar com con
 */
   // ==========================================================================
   //===================== esvaziarTabelaAuxiliar sem con ====================== 
   public int  esvaziarTabelaAuxiliar()
   {
		int intErro = 0;
		//-------------- oficial ------------------------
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
	//----------------------------------------------------	 
	try
	{
			//......................................................
			strConsultaSQL = "DELETE FROM LancamAux";
			Statement stm = conn.createStatement(); 
			int intUpdateCount = stm.executeUpdate(strConsultaSQL);

			System.out.println(" >>>>>>>>>>> Executou DELETE FROM Lancam	Aux >>>>>>>>>>>");
			//.............................................

	}  //Fim Try
		catch(SQLException ex) //Exception ex)  //
		{
			System.out.println("(2) SQL Exception... 5. Erro dos Bravos");
			ex.printStackTrace();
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
		return (intErro);	
   } //Fim esvaziarTabelaAuxiliar sem con
   //===============================================================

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
            new UPlanoContas();      //conn); 20220503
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
  public int importarLancamAux() //Connection con)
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
         System.out.println(strConsultaSQL);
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
  } //Fim importarLancamAux


  //======================== validarDadosLancamAux com con ===============================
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
            new UPlanoContas();      //conn);  20220503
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
          //intCodigoHistorico = rs.getInt("CODIGOHISTORICO");
//          intErroBatimento = historicos.localizarCodigoHistorico(conn, intCodigoHistorico);
          //--------APARNTEMENTE DUPLICADO --------------------------------------
          //  if(intCodigoHistorico > 0)
          //  {
          //      try
          //  {          
          //  intPosicao        = 0;
          //  strCodigoHistorico = "" + intCodigoHistorico;
          //  strCodigoHistorico = strCodigoHistorico.trim();
          ////intPosicao = m_HistoricosData.acharCodidgoHistorico(conec,"15");     
          //  intPosicao = m_HistoricosData.acharCodidgoHistorico(conn, strCodigoHistorico);  //acharCodRed(intCodigoHistorico); 
          //  //System.out.println(">>> strCodigoHistorico: " + strCodigoHistorico + " Posicao: " + intPosicao );
          //  
          //  if(intPosicao < 0)
          //  {
          //    //"100 Codigo do Hist�rico n�o encontrado"System.out.println("C�digo n�o encontrado");
          //    //System.out.println("intValue() = " + intValue + "  intCodRed = " + intCodRed);
          //    intErroBatimento = 100; //200;
          //  }
          //  else
          //  {
          //    intErroBatimento = 0; 
          //  } 
          //  //----------------------------------------------
          //  if(intErroBatimento > 0)
          //  {
          //    strErroBatimento = strClave + " " + calamgeral.textoDeErro(intErroBatimento) + "\n";            
          //    //System.out.println(strErroBatimento);
          //    strLinhaDeErros += strErroBatimento;
          //    intContagemDeErros += 1;
          //  }
          //}
          //catch(Exception ex) 
          //{
          //    ex.printStackTrace();
          //}
          //  } //Fim intCodigoHistorico
          //--------------------- COMPLEMENT ---------------------
          strComplemento = rs.getString("COMPLEMENTO");
          if(strComplemento.equals("") == true)
          {
               strErroBatimento = strClave + " Erros sem�nticos dentro do Complemento (pelos um ponto .)\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
          }  
          //-------------------- NOMECONTADEBITO ----------------------
          strNomeContaDebito  = rs.getString("NOMECONTADEBITO").trim();
          if(strNomeContaDebito.equals("") == true)
          {
               strErroBatimento = strClave + " Erros sem�nticos dentro do NomeContaDebito (pelos um aster�sco *)\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
          }  
          //-------------------- NOMECONTACREDITO --------------------------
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

  } //Fim validarDadosLancamAux com con
   //=======================================================
  //======================== validarDadosLancamAux sem con ===============================
  public int validarDadosLancamAux(long lngSkip)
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
     //-------------------- Acessando o Firebird ----------------------------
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

    String strLinhaDeErros        = "Erros Semanticos na Importacao de Lancamentos\n\n";
    long lngLinhas     = 0;    
    long lngIncremento = 0; 
    String strSkip     = ""; 

    long lngContaLinhas    = 0;
    long lngContaRegistros = 0;

    String strCreditoReduzido = "";
    String strCodigoHistorico = "";
    //------------------------------------------
    String strErros = testarHashMap();
    System.out.println("strErros " + strErros);
    //------------------------------------------

//    try 
//    {   //first(1000)
//       lngContaRegistros = lngSkip;
//       Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
//       ResultSet rs;
//       strSkip = "" + lngSkip; strSkip = strSkip.trim();
//		//select * from lancamaux LIMIT 20 OFFSET 10 e select * from lancamaux LIMIT 10,20
//       //strConsultaSQL = "select first(1000) skip(" + strSkip + ") * from lancamaux order by clave";
//	   strConsultaSQL = "select * from lancamaux  order by clave LIMIT 1000 OFFSET " + lngSkip ;
//           System.out.println(strConsultaSQL);
//           //Funciona select * from lancamaux   order by clave  LIMIT 10 OFFSET 30
//       lngSkip += 1000;
//       rs = stm.executeQuery(strConsultaSQL); 
//       lngSkip = 0;
      //==================================
      //.....................................
      strConsultaSQL = "SELECT * from planodecontas order by codigoreduzido";
      try
      {          
        System.out.println("RetrieveDataPCLTD");
        m_dataPC.retrieveDataPCLTD(strConsultaSQL);//,conn
      }
      catch(Exception ex)
      {
         System.out.println("Erro recuperando dados: " + ex.getMessage());
      }
      //..........................................
      strConsultaSQL = "Select * from historicos";
      try
      {          
        System.out.println("retrieveDataHistoricosLTD");
        m_HistoricosData.retrieveDataHistoricosLTD(strConsultaSQL); //, conn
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
      strDataInicial = paramvar.obterDataInicial(); //conn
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
       int intLinhaNoWhile = 0;
   //##############################################################################   
   if(conn == null)
	{
             System.out.println("1780.(:-( Conexao conn igual null BUUUUUUUUUUUUUUUUUUUUH");
	} else{
            System.out.println("1780.(:-( Conexao conn NICHT null AAAAAAAAAAAAAAAAAAAAAAAAAAAAH");
        }
  /* 
   try
   {
       String strConsultaSQL = "select * from lancamaux  order by clave";
       Statement stmt1 = conn.createStatement();
       System.out.println("Antes de: ResultSet rs1 = stmt1.executeQuery(strConsultaSQL);");
        System.out.println(strConsultaSQL);
       ResultSet rs1 = stmt1.executeQuery(strConsultaSQL); 
 
       while (rs1.next())
       {
           intLinhaNoWhile = intLinhaNoWhile + 1;
	    System.out.println("intLinhaNoWhile " + 1);
            
          strDataAtual = "";
          strDataAtual = rs1.getString("DATALANCAM"); //.trim(); 
          System.out.println("strDataAtual " + strDataAtual + "<=========================<<");
          strDataAtual = calamgeral.converterDataJavaParaAAAAMMDDseparadorHifen(strDataAtual, "-");// .converterDataJavaParaDDMMAAAA(strDataAtual, "-");
          // ver se est� dentro do exercicio em curso
          //strDataLancamWin  = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancamJava,"/");
          System.out.println("validarDadosLancamAux sem strDataAtual: " + strDataAtual);
          //..........................................
          //Falta
          if(paramvar.bolVerificarSeDataEmPeriodo(strDataAtual , strDataInicial, strDataFinal) == true) //con, 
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
          dblValorDebito  = rs1.getDouble("VALORDEBITO");
          dblValorCredito = rs1.getDouble("VALORCREDITO");
          strClave = rs1.getString("CLAVE").trim();
          //-------------------------------------------  
          lngContaRegistros += 1;
      //System.out.println("lngContaRegistros: " + lngContaRegistros + " Clave: " + rs1.getLong("CLAVE"));       

          intErroBatimento  = 0;
          intDebitoReduzido = rs1.getInt("DEBITOREDUZIDO");
          if(intDebitoReduzido > 0)
          {  
            try
            {          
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
          //--------------- DEBITOLONGO ----------------
          strDebitoLongo = rs1.getString("DEBITOLONGO").trim();
          if(strDebitoLongo.equals("") == true)
          {
             strErroBatimento = strClave + " validarDadosLancamAux sem Erros sem�nticos dentro do DebitoLongo (pelos um asterisco *)\n";
             System.out.println(strErroBatimento);
             strLinhaDeErros += strErroBatimento;
             intContagemDeErros += 1;
          }  
          //------------------- CREDITOREDUZIDO ---------------------
          intCreditoReduzido = rs1.getInt("CREDITOREDUZIDO");
          if(intCreditoReduzido > 0)
          {
            try
            {          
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
          //-------------------- CREDITOLONG ------------------
          strCreditoLongo = rs1.getString("CREDITOLONGO").trim();
          if(strCreditoLongo.equals("") == true)
          {
               strErroBatimento = strClave + " Erros sem�nticos dentro do CreditoLongo (pelos um asterisco *)\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
          }  
          //------------------ APARENTEMENTE DUPLICADO -------------
       //   intCodigoHistorico = rs1.getInt("CODIGOHISTORICO");
       //   //--------------- APARNEMENTE DUPLICADO -------------------------------
       //     if(intCodigoHistorico > 0)
       //     {
       //         try
       //         {          
       //             intPosicao        = 0;
       //             strCodigoHistorico = "" + intCodigoHistorico;
       //             strCodigoHistorico = strCodigoHistorico.trim();
       //             intPosicao = m_HistoricosData.acharCodidgoHistorico(conn, strCodigoHistorico);  //acharCodRed(intCodigoHistorico); 
       //            System.out.println(">>> strCodigoHistorico: " + strCodigoHistorico + " Posicao: " + intPosicao );
       //             if(intPosicao < 0)
       //             {
       //                  //"100 Codigo do Hist�rico n�o encontrado"System.out.println("C�digo n�o encontrado");
       //                 //System.out.println("intValue() = " + intValue + "  intCodRed = " + intCodRed);
       //                 intErroBatimento = 100; //200;
       //             }
       //             else
       //             {
       //                 intErroBatimento = 0; 
       //             } 
       //             //----------------------------------------------
       //           if(intErroBatimento > 0)
       //               strErroBatimento = strClave + " " + calamgeral.textoDeErro(intErroBatimento) + "\n";            
       //               //System.out.println(strErroBatimento);
       //             strLinhaDeErros += strErroBatimento;
       //               intContagemDeErros += 1;
       //              }
       //          }
       //          catch(Exception ex) 
       //          {
       //             ex.printStackTrace();
       //          }
       //      } //Fim intCodigoHistorico
          //---------------- COMPLEMENTO --------------------------
          strComplemento = rs1.getString("COMPLEMENTO");
          if(strComplemento.equals("") == true)
          {
               strErroBatimento = strClave + " Erros sem�nticos dentro do Complemento (pelos um ponto .)\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
          }  
          //------------------------- NOMECONTADEBITO -------------
          strNomeContaDebito  = rs1.getString("NOMECONTADEBITO").trim();
          if(strNomeContaDebito.equals("") == true)
          {
               strErroBatimento = strClave + " Erros sem�nticos dentro do NomeContaDebito (pelos um aster�sco *)\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
          }  
          //-------------------- NOMECONTACREDITO ---------------------
          strNomeContaCredito =rs1.getString("NOMECONTACREDITO").trim();
          if(strNomeContaCredito.equals("") == true)
          {
               strErroBatimento = strClave + " Erros sem�nticos dentro do strNomeContaCredito (pelos um aster�sco *)\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
          }  
          //----------------- NAOPRIMEIRAFORMULA -----------------------

          lngNaoPrimeiraFormula = rs1.getLong("NAOPRIMEIRAFORMULA");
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
               strErroBatimento = strClave + " Erros semanticos dentro do Lancamento M�ltiplo " + lngNaoPrimeiraFormula + "\n";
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
          strTextoCodigoHistorio = rs1.getString("TEXTOCODIGOHISTORIO").trim();
          if(strTextoCodigoHistorio.equals("") == true)
          {
               strErroBatimento = strClave + " Erros sem�nticos dentro do TextoCodigoHistorio (pelos um h�fen - )\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
          }  

          //-------------------------------------
          strValorPartida = rs1.getString("VALORPARTIDA").trim();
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
   
       //***********************************************************************************
       rs1.close();
       stmt1.close();
    //System.out.println("select realizado\n");

     }  //Fim Try
     catch(SQLException e)
     {
       System.out.println("validarDadosLancamAux sem (2) SQL Exception... 9. Erro dos Bravos");
       System.out.println("Registro: " + lngContaRegistros);
       e.printStackTrace();
     }
*/   
     //--------------------------------------------------------

     try
     {
          fout.close();
     }
     catch(Exception e)
     {
       System.out.println("erro ao fechar arquivo lancamentos.txt");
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
    return intContagemDeErros;

  } //Fim validarDadosLancamAux sem con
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
     //-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
		//------------------------------------
		if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
		else{System.out.println("2. (:-)= Conrexao conn NOT null");}
		//----------------------------------------------------
      conn = konn;          
     //---------------------- Acessando o Firebird -----------------------
     ///if(conn == null)
     ///try 
     ///{
     ///  ativarConexaoFirebirdLancamAux();
     ///}  //Fim Try
     ///catch(Exception ex)  //SQLException ex) //
     ///{//
      /// System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
      /// ex.printStackTrace();
     ///}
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
///     intErro = calamgeral.conferirFormatoDeData(strDataLancamWin_inc);
///     if(intErro > 0)
///     {
///       return intErro;
///     }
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
   //=========================== copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar com con ===================
   public int copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(Connection con, String strCNPF) throws SQLException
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
     
     //-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
		//------------------------------------
		if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
		else{System.out.println("2. (:-)= Conrexao conn NOT null");}
		//----------------------------------------------------
     conn = konn;
     //----------------- Acessando o Firebird -------------------------
     //try
     //{
       //...............................................
       ///if(conn == null)
       ///{
       ///  //...............................................................
       ///  try 
       ///  {
       ///     ConectarFirebird fireBird  = new ConectarFirebird();
       ///     conn = fireBird.abrirBD();
       ///     if(conn == null)
       ///     {
       ///       System.out.println("1. LancamentosTableData retrieveDataPCLTD conec igual null");
       ///     }
       ///     else
       ///     {
       ///       System.out.println("1. LancamentosTableData retrieveDataPCLTD conec NOT igual null");
       ///     }
       ///     new UPlanoContas();      //conn);  20220503
       ///  }
       ///  catch(Exception ex) 
       ///  {
       ///    ex.printStackTrace();
       ///  }
       //} 
       //else
       //{
       //  System.out.println("conn diferente de null");
       ///}  //fim if..else
       //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
       String strDataLancamJava  = "";
       //String strDataLancamWin   = "";
       String strDataJavaInicio  = "";
       //String strValorDebitoVg   = "";
       //String strValorCreditoVg  = "";
       //UCalamGeral calamgeral = new UCalamGeral();

       strConsultaSQL = "Select * from Lancamentos where NAOPRIMEIRAFORMULA = " + strCNPF.trim();
       String strLinhaExportar = "";

       Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
       while (rs.next())
       {
          strDataLancamJava = rs.getString("DATALANCAM").trim();  //strDATALANCAM; //datPeriodoContabilInicio;
   ///       strDataLancamWin  = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancamJava,".");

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

          strConsultaSQL = "INSERT OR IGNORE INTO LANCAMAUX VALUES (" 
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
     ///}  //Fim Try
     ///catch(SQLException e) //Exception e) //
     ///{
     ///  System.out.println("(2) SQL Exception... Erro dos Bravos");
     ///  e.printStackTrace();
     ///}
     //--------------------------------------------------------


     return intErro;
   } //Fim  copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar com con
   //====================================================================
   //=========================== copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar sem con ===================
   public int copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(String strCNPF)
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
     //----------------- Acessando o Firebird -------------------------
     try
     {
       //...............................................
       //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
       String strDataLancamJava  = "";
       //String strDataLancamWin   = "";
       String strDataJavaInicio  = "";
       //String strValorDebitoVg   = "";
       //String strValorCreditoVg  = "";
       //UCalamGeral calamgeral = new UCalamGeral();

       strConsultaSQL = "Select * from Lancamentos where NAOPRIMEIRAFORMULA = " + strCNPF.trim();
       String strLinhaExportar = "";

       Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
       while (rs.next())
       {
          strDataLancamJava = rs.getString("DATALANCAM").trim();  //strDATALANCAM; //datPeriodoContabilInicio;
          strDataLancamWin  = strDataLancamJava; //calamgeral.converterDataJavaParaDDMMAAAA(strDataLancamJava,"-");

          strValorDebitoVg  = rs.getString("VALORDEBITO").trim(); //         + "^" +
          strValorDebitoVg  = calamgeral.converterVirgulaParaPontoEmValorMonetario(strValorDebitoVg);
 
          strValorCreditoVg = rs.getString("VALORCREDITO").trim(); //       + "^" +
          strValorCreditoVg = calamgeral.converterVirgulaParaPontoEmValorMonetario(strValorCreditoVg);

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
   } //Fim  copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar sem con
   //====================================================================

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
   //===================== renumerarClavesLancamAux com con =======================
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
   } //Fim renumerarClavesLancamAux com con
   //=========================================================================
   //===================== renumerarClavesLancamAux sem con =======================
   public  int renumerarClavesLancamAux()
   {
     int intErro = 0;
     int intI        = 0;
     //------------------------------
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
     //------------------------------
     UCalamGeral  calamgeral    = new UCalamGeral();
     UPlanoContas planodecontas = new UPlanoContas();
     UHistoricos  historicos    = new UHistoricos();
     ULancamentos lancamentos   = new ULancamentos();
     //--------------------------------------------------------
     long lngClaveMaxima = 0;
     if(lancamentos.contarLinhasTabelaLancamentos() < 1)
     {
       lngClaveMaxima = 0;
     }
     else
     {
       lngClaveMaxima = lancamentos.obterClaveMaximaDaTabelaLancamentos();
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
        ResultSet results = stm.executeQuery(strConsultaSQL); 
        //.........................................

        while(results.next())
        {
          long    lngCLAVE              = results.getLong(1);
           //-------------------------------------------------------
          lngClaveNova += 1;
          strAlteraSQL = "UPDATE lancamaux SET "              
           + " CLAVE = " + Long.toString(lngClaveNova) 
           + " where CLAVE = " + Long.toString(lngCLAVE);
          System.out.println(strConsultaSQL);
            //Statement stm = conn.createStatement();
            //        int intUpdateCount = stm.executeUpdate(strAlteraSQL);
        } //Fim while
        //.........................................    
      } //Fim try
      catch(SQLException e)
      {
        System.out.println("SQL Exception... 2. Erro dos Bravos no UCalamAux");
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
      //---------------------------------------------------
      return intErro; 
   } //Fim renumerarClavesLancamAux sem con
   //=========================================================================

   //=========================== renumerarCNPFemLancamaux com con ==============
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
   } //Fim  renumerarCNPFemLancamaux com con
      //=========================== renumerarCNPFemLancamaux sem con ==============
   public int renumerarCNPFemLancamaux()
   {
     int intErro = 0;
     int intI    = 0;
     UCalamGeral  calamgeral    = new UCalamGeral();
     UPlanoContas planodecontas = new UPlanoContas();
     //UHistoricos  historicos    = new UHistoricos();
     //ULancamentos lancamentos   = new ULancamentos();

     //---------------------- Acessando o Firebird -----------------------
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
        //------------------- Verificar se ha lancamentos multiplos ----------------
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
	  finally {
			if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
		}
      //---------------------------------------------------
      return intErro; 
   } //Fim  renumerarCNPFemLancamaux sem con
   //=====================================================================

   //============================= conferirSomaLancMultipoEmLancamAux com con ======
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


   } //Fim conferirSomaLancMultipoEmLancamAux com con
   //============================= conferirSomaLancMultipoEmLancamAux sem con ======
   public  String    conferirSomaLancMultipoEmLancamAux()
   {
     String strErro = "";
     int    intI    = 0;
     
     UCalamGeral  calamgeral    = new UCalamGeral();
     UPlanoContas planodecontas = new UPlanoContas();

     //--------------------------------------------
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
           return strErro; 
        }
        //------------------ renumerarCNPF ------------------
        strConsultaSQL =  "select datalancam, naoprimeiraformula, round(sum(valordebito), 2) as debito, "
          + " round(sum(valorcredito), 2) as credito, round(sum(valordebito - valorcredito), 2) as saldo "
          + " from lancamaux "
          + " group by  datalancam, naoprimeiraformula "
          + " having naoprimeiraformula > 0 ";

        stm = conn.createStatement();
        rs  = stm.executeQuery(strConsultaSQL); 
        while(rs.next())
        {
           if(rs.getDouble(5) != 0)
           {          
              strErro = "O Lancamento Multipo " + Long.toString(rs.getLong(2))  + "\napresenta uma diferen�a de R$ " + Double.toString(rs.getDouble(5));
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
	  finally {
			if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
		}
      //---------------------------------------------------
      return strErro; 


   } //Fim conferirSomaLancMultipoEmLancamAux sem con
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
///     intErro = calamgeral.conferirFormatoDeData(strDataLancamWin_inc);
///     if(intErro > 0)
///     {
///       return intErro;
///     }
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
      //strConsultaSQL = "select min(clave) from lancamaux";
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
     strConsultaSQL = "select naoprimeiraformula from lancamaux limit 1";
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
   //================== importarLancamAuxNovo =================
public int importarLancamAuxNovo() throws FileNotFoundException //Connection con)
{
     //-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
		//------------------------------------
		if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
		else{System.out.println("2. (:-)= Conrexao conn NOT null");}
		//----------------------------------------------------
        //-------------- oficial ------------------------
        Connection conn = konn; //null;
/* 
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
*/                
		//----------------------------------------------------
                String strPathTXT = "./bd/"; // "C:\\Calamus\\JavaCalamus2006\\JavaCalamusTeste\\bd\\";
                int intErro = 0;
		Scanner in = new Scanner(new FileReader(strPathTXT + "Lancamen.csv"));
		while (in.hasNextLine()) {
                  String line = in.nextLine();
                  line = line.replace("^", ";");
                  line = line.replace("\"", "");
                  line = line.replace("/", "-");
          //        System.out.println(line);
                  
                  
                  String[] campos = line.split(";");
                  //-------------------------------------
        System.out.println("Comprimento de campos " + campos.length) ;        
        
                String clave               = campos[0];
		String datalancam          = campos[1];
                datalancam  = datalancam.substring(6,10) + "-" + datalancam.substring(3,5) + "-" +  datalancam.substring(0,2); 
        
		String debitoreduzido      = campos[2];
		String debitolongo         = campos[3];
		String creditoreduzido     = campos[4];
		String creditolongo        = campos[5];
		String valordebito         = campos[6];
		String valorcredito        = campos[7];
		String codigohistorico     = campos[8];
		String complemento         = campos[9];
		String naoprimeiraformula  = campos[10];
		String nomecontadebito     = campos[11];
		String nomecontacredito    = campos[12];
		String textocodigohistorio = campos[13];
 		String valorpartida        = campos[14];
                
                //.............................................
         strConsultaSQL = "INSERT INTO LANCAMAUX (clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo, valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula,  nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida) VALUES ("
           + "" + clave               + ","
           + "'" + datalancam       + "',"
           + "" + debitoreduzido      + ","
           + "'" + debitolongo         + "',"
           + "" + creditoreduzido     + ","
           + "'" + creditolongo        + "',"
           + "" + valordebito       + ","
           + "" + valorcredito      + ","
           + "" + codigohistorico     + ","
           + "'" + complemento         + "',"
           + "" + naoprimeiraformula  + ","
           + "'" + nomecontadebito     + "',"
           + "'" + nomecontacredito    + "',"
           + "'" + textocodigohistorio + "',"
           + "'" + valorpartida        + "')";
	 System.out.println(strConsultaSQL);
         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos");
          // System.out.println("strLinha: |" + strLinha + "|");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }
         //finally {
	//		if (conn != null) {
	//			try {
	//				conn.close(); // <-- This is important
	//			} catch (SQLException e) {
	//				// handle exception 
	//			}
	//		}
	//	}
         //.............................................
       
    
	//System.out.println(
	//	clave + "|" +  
	//	datalancam + "|" + 
        //        debitoreduzido + "|" +  
	//	debitolongo + "|" + 
	//	creditoreduzido + "|" +  
	//	creditolongo + "|" +  
	//	valordebito + "|" +  
	//	valorcredito + "|" +  
	//	codigohistorico + "|" +  
	//	complemento + "|" +  
	//	naoprimeiraformula + "|" +  
	//	nomecontadebito + "|" +  
	//	nomecontacredito + "|" +  
	//	textocodigohistorio + "|" +  
	//	valorpartida + "|"  
	//	);
    /* */ 
                  //------------------------------------
                  
         } //Fim while ============================================
         if (conn != null) {
		try {
			conn.close(); // <-- This is important
		} catch (SQLException e) {
			// handle exception 
                }
	}
          return intErro;
  }//Fim importarLancamAuxNovo
	//==========================================================
        //=========================somarColunaTabelaLancamentos novo =================
	public double somarSaldarColunasTabelaLancamaux() 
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
      double dblSaldo = -0.0;   
	  String strConsultaSQL = "select round((sum(valordebito)- sum(valorcredito)),2) as diferenca from lancamaux";

      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        dblSaldo       = rs.getDouble("diferenca"); //   1);
        System.out.println("select realizado - Saldo " + dblSaldo  + "\n");
        //return dblSoma;
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... 3. Erro dos Bravos no PlanoDeContas");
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
      return dblSaldo;
   } //Fim somarSaldarColunasTabelaLancamaux novo
   //===============================================================
        public void testarSeFunciona()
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
                //-----------------------------------------------
                int intPosicao;
                String strDebitoReduzido;
                int intErroBatimento  = 0;
                int intDebitoReduzido;
                double dblValorDebito;
                double dblValorCredito;
                long lngContaRegistros = 01; 
                UCalamGeral calamGeral = new UCalamGeral();
              	UParamVar   paramvar   = new UParamVar();
        	String strDataInicial = "";
                String strDataFinal   = ""; 
                strDataInicial = paramvar.obterDataInicial(); //conn
                strDataInicial = calamGeral.ajeitarData(strDataInicial);
                strDataFinal   = paramvar.obterDataFinal(); //conn);
                strDataFinal   = calamGeral.ajeitarData(strDataFinal);
                System.out.println(">>> strDataInicial: " + strDataInicial + " strDataFinal: " + strDataFinal);
                //----------------------------------------------------
                String strLinhaDeErros = "";
                int intContagemDeErros = 0;
                String  strErroBatimento;
                String strClave = "";
                String strDataAtual;
                String strDebitoLongo ;
                UCalamGeral calamgeral = new UCalamGeral();

                try
                {
			String strConsultaSQL = "select * from lancamaux  order by clave";
       			Statement stmt1 = conn.createStatement();
       			ResultSet rs1 = stmt1.executeQuery(strConsultaSQL); 
                        int contaIter = 0;
       			while (rs1.next())
			{
                            contaIter = contaIter + 1; 
                            System.out.println("contaIter " + contaIter);
                            //---------------------------------------------
                            strDataAtual = "";
                            strDataAtual = rs1.getString("DATALANCAM"); //.trim(); 
                            System.out.println("strDataAtual " + strDataAtual + "<=========================<<");
                            strDataAtual = calamgeral.converterDataJavaParaAAAAMMDDseparadorHifen(strDataAtual, "-");// .converterDataJavaParaDDMMAAAA(strDataAtual, "-");
                            // ver se est� dentro do exercicio em curso
                            //strDataLancamWin  = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancamJava,"/");
                            System.out.println("validarDadosLancamAux sem strDataAtual: " + strDataAtual);
                            //-------------------------------------------------------------------------------
                            if(paramvar.bolVerificarSeDataEmPeriodo(strDataAtual , strDataInicial, strDataFinal) == true) //con, 
                            {
                                  System.out.println("A data esta dentro do periodo");
                            }
                            else
                            {
                                System.out.println(" >>> A data NAO esta dentro do periodo <<<");
                                strErroBatimento = strClave + "A data " + strDataAtual + " nao esta dentro do periodo " + strDataInicial + " a " + strDataFinal + "\n";            
                            }
                            //--------------------------------------------------------------------------------
                            //-------------------------------------------
                            dblValorDebito  = rs1.getDouble("VALORDEBITO");
                            dblValorCredito = rs1.getDouble("VALORCREDITO");
                            strClave = rs1.getString("CLAVE").trim();
                            lngContaRegistros += 1;
                            System.out.println("lngContaRegistros: " + lngContaRegistros + " Clave: " + rs1.getLong("CLAVE"));       
                            //---------------------------------------------------------------------------------
                            UHistoricos historicos   = new UHistoricos();
                            String resposta;
                            
                            //------------------- DEBITOREDUZIDO ------------------------------------------------
                            intErroBatimento  = 0;
                            intDebitoReduzido = rs1.getInt("codigohistorico"); //DEBITOREDUZIDO");
                            if(intDebitoReduzido > 0)
                            {  
                                try
                                {          
                                    //----------------------------------------------
                                    intPosicao        = 0;
                                    //strDebitoReduzido = "" + intDebitoReduzido;
                                    //strDebitoReduzido = strDebitoReduzido.trim();
                                    resposta = historicos.localizarTextoHistorico(intDebitoReduzido);
                                    if(resposta.substring(0,4).equals("Erro"))
                                    {
                                        //"200 Codigo Reduzido NaO encontrado"System.out.println("C�digo n�o encontrado");
                                        //System.out.println("intValue() = " + intValue + "  intCodRed = " + intCodRed);
                                       intErroBatimento = 200;
                                    }
                                    else{
                                        System.out.println("resposta " + resposta);
                                    }
                                    //----------------------------------------------
                                    if(intErroBatimento > 0)
                                    {
                                        strErroBatimento = strClave + " Debito codred "  + intDebitoReduzido + calamgeral.textoDeErro(intErroBatimento) + "\n";            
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
                            //---------------------------------------------------------------------------------
                            //--------------- DEBITOLONGO ----------------
                            strDebitoLongo = rs1.getString("DEBITOLONGO").trim();
                            if(strDebitoLongo.equals("") == true)
                            {
                                 strErroBatimento = strClave + " validarDadosLancamAux sem Erros sem�nticos dentro do DebitoLongo (pelos um asterisco *)\n";
                                 System.out.println(strErroBatimento);
                                 strLinhaDeErros += strErroBatimento;
                                 intContagemDeErros += 1;
                            }  else{
                                System.out.println("strDebitoLongo " + strDebitoLongo);
                            }
                            //---------------------------------------------------------------------------------
                            //------------------- CREDITOREDUZIDO ------------------------------------------------
                            intErroBatimento  = 0;
                            int intCreditoReduzido = rs1.getInt("codigohistorico"); //CREDITOREDUZIDO");
                            if(intCreditoReduzido > 0)
                            {  
                                try
                                {          
                                    //----------------------------------------------
                                    intPosicao        = 0;
                                    //strCreditoReduzido = "" + intCreditoReduzido;
                                    //strCreditoReduzido = strCreditoReduzido.trim();
                                    resposta = historicos.localizarTextoHistorico(intCreditoReduzido);
                                    if(resposta.substring(0,4).equals("Erro"))
                                    {
                                        //"200 Codigo Reduzido NaO encontrado"System.out.println("C�digo n�o encontrado");
                                        //System.out.println("intValue() = " + intValue + "  intCodRed = " + intCodRed);
                                       intErroBatimento = 200;
                                    }
                                    else{
                                        System.out.println("resposta " + resposta);
                                    }
                                    //----------------------------------------------
                                    if(intErroBatimento > 0)
                                    {
                                        strErroBatimento = strClave + " Credito codred "  + intDebitoReduzido + calamgeral.textoDeErro(intErroBatimento) + "\n";            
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
                            //---------------------------------------------------------------------------------
                             //-------------------- CREDITOLONG ------------------
                            String strCreditoLongo = rs1.getString("CREDITOLONGO").trim();
                            if(strCreditoLongo.equals("") == true)
                            {
                                strErroBatimento = strClave + " Erros sem�nticos dentro do CreditoLongo (pelos um asterisco *)\n";
                                System.out.println(strErroBatimento);
                                strLinhaDeErros += strErroBatimento;
                                intContagemDeErros += 1;
                            } else{
                                System.out.println("strCreditoLongo " + strCreditoLongo);
                            }  
                            //-------------------------------
                            //--------------------- COMPLEMENT ---------------------
                            String strComplemento = rs1.getString("COMPLEMENTO");
                            if(strComplemento.equals("") == true)
                            {
                                strErroBatimento = strClave + " Erros sem�nticos dentro do Complemento (pelos um ponto .)\n";
                                System.out.println(strErroBatimento);
                                strLinhaDeErros += strErroBatimento;
                                intContagemDeErros += 1;
                            }  
                            //-------------------- NOMECONTADEBITO ----------------------
                            String strNomeContaDebito  = rs1.getString("NOMECONTADEBITO").trim();
                            if(strNomeContaDebito.equals("") == true)
                            {
                                strErroBatimento = strClave + " Erros sem�nticos dentro do NomeContaDebito (pelos um aster�sco *)\n";
                                System.out.println(strErroBatimento);
                                strLinhaDeErros += strErroBatimento;
                                intContagemDeErros += 1;
                            }  
          //-------------------- NOMECONTACREDITO --------------------------
                            String strNomeContaCredito =rs1.getString("NOMECONTACREDITO").trim();
                            if(strNomeContaCredito.equals("") == true)
                            {
                                strErroBatimento = strClave + " Erros sem�nticos dentro do strNomeContaCredito (pelos um aster�sco *)\n";
                                System.out.println(strErroBatimento);
                                strLinhaDeErros += strErroBatimento;
                                intContagemDeErros += 1;
                            }  
                            //---------------------- NAOPRIMEIRAFORMULA -------------
                            long lngNaoPrimeiraFormula = rs1.getLong("NAOPRIMEIRAFORMULA");
                                strErroBatimento = conferirNaoPrimeiraFormula(
				lngNaoPrimeiraFormula,
				intDebitoReduzido,
				intCreditoReduzido,
                                strDebitoLongo,    
                                strCreditoLongo,  
                                dblValorDebito,
                                dblValorCredito,
                                strNomeContaDebito,
                                strNomeContaCredito		
                            );
                                
                            if(strErroBatimento.trim() == "" || strErroBatimento.length() < 1)
                            {
                            } else	
                            {
                                System.out.println(strErroBatimento);
                            }  
                       }
                }
		catch(SQLException e)
    		 {
       			System.out.println("validarDadosLancamAux sem (2) SQL Exception... 9. Erro dos Bravos");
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

	} //Fim testarSeFunciona
	//=================================================================
        	//=================conferirNaoPrimeiraFormula novo =============
		public String conferirNaoPrimeiraFormula(
		long lngNaoPrimeiraFormula,
		int intDebitoReduzido,
		int intCreditoReduzido,
                String strDebitoLongo,    
                String strCreditoLongo,  
                double dblValorDebito,
                double dblValorCredito,
                String strNomeContaDebito,
                String strNomeContaCredito		
		)
		{
			//----------------- NAOPRIMEIRAFORMULA -----------------------
			String strErroBatimento = "";
			//lngNaoPrimeiraFormula = rs1.getLong("NAOPRIMEIRAFORMULA");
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
		//	}	
                                else  //erro
                                {
                                    strErroBatimento = "Erros semanticos dentro do Lancamento Multiplo " + lngNaoPrimeiraFormula + "\n";
                                    System.out.println(strErroBatimento);
               //strLinhaDeErros += strErroBatimento;
               //intContagemDeErros += 1;
                                }
          }
          else // E primeira formula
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
               strErroBatimento = "Erros semanticos dentro do Lancamento Simples\n";
               System.out.println(strErroBatimento);
               //strLinhaDeErros += strErroBatimento;
               //intContagemDeErros += 1;
            }
          }
		  return strErroBatimento;
          //-------------------------------------
	}  //Fim conferirNaoPrimeiraFormula novo 
	//=======================================================
        public String testarHashMap(){
		//-------------- oficial ------------------------
        	Connection conn = null;
        	try
        	{
                    conn =  SelectApp.connect();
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
                String strErros = "";
                PlanoContasDados planoContasDados; // = new PlanoContasDados();
		HashMap<Long, PlanoContasDados> hashPlanoDeContas = new HashMap<>();
		String strConsultaSQLpc = "select  codigoreduzido,  TIPODECONTA, CODIGODECLASSIFICACAO, NOMEDACONTA, SALDOINICIACAO, GRAU, DATAINIC, DATAFIN, SALDINICDEB, SALDINICCRED, MOVDEB, MOVCRED, SALDFINDEB, SALDFINCRED from planodecontas where  TIPODECONTA = 'A' order by  codigoreduzido";
			
		//String strConsultaSQL = "select  codigodeclassificacao, codigoreduzido, nomedaconta from planodecontas where codigoreduzido =  " + intReduzido;
		//----------------------------------------------------
		//import java.util.HashMap;
                try
                {
                                        //--------------------------------------------------
					Statement stmtpc = conn.createStatement();
					ResultSet rspc = stmtpc.executeQuery(strConsultaSQLpc);
					while (rspc.next())
					{
                                            planoContasDados = new PlanoContasDados();
                                            planoContasDados.setCODIGOREDUZIDO(rspc.getLong("codigoreduzido") );
                                            planoContasDados.setTIPODECONTA(rspc.getString("TIPODECONTA"));
                                            planoContasDados.setCODIGODECLASSIFICACAO(rspc.getString("CODIGODECLASSIFICACAO"));
                                            planoContasDados.setNOMEDACONTA(rspc.getString("NOMEDACONTA"));
                                            planoContasDados.setSALDOINICIACAO(rspc.getDouble("SALDOINICIACAO"));
                                            planoContasDados.setGRAU(rspc.getLong("GRAU"));
                                            planoContasDados.setDATAINIC(rspc.getString("DATAINIC"));
                                            planoContasDados.setDATAFIN(rspc.getString("DATAFIN"));
                                            planoContasDados.setSALDINICDEB(rspc.getDouble("SALDINICDEB"));
                                            planoContasDados.setSALDINICCRED(rspc.getDouble("SALDINICCRED"));
                                            planoContasDados.setMOVDEB(rspc.getDouble("MOVDEB"));
                                            planoContasDados.setMOVCRED(rspc.getDouble("MOVCRED"));
                                            planoContasDados.setSALDFINDEB(rspc.getDouble("SALDFINDEB"));
                                            planoContasDados.setSALDFINCRED(rspc.getDouble("SALDFINCRED"));
                                            
                                //            System.out.println(planoContasDados.getNOMEDACONTA());
                                            
                                            hashPlanoDeContas.put(planoContasDados.getCODIGOREDUZIDO(), planoContasDados );
					}
                                        //----------------------------------------------------------------
					for (Long codred : hashPlanoDeContas.keySet()) {
				//		System.out.println("key: " + codred + " value: " + hashPlanoDeContas.get(codred).getCODIGODECLASSIFICACAO());
					}
                                        //-------------------------------------------------------------
                                        //------------ Batimento de lancamentos contra hash map --------------------------------
					//String strErros = "";
					//String strConsultaSQL = "select distinct debitolongo, debitoreduzido, trim(nomecontadebito)  from Lancamaux where debitolongo <> '*' order by debitolongo";
					//String strErros = "";
                                        String strConsultaSQL = "select clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo, valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula, nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida from Lancamaux";
                                        Statement stmt2 = conn.createStatement();
					ResultSet rs2 = stmt2.executeQuery(strConsultaSQL); 
					while (rs2.next())
					{
						long codredD = rs2.getLong("debitoreduzido");
						long codredC = rs2.getLong("creditoreduzido");
                                                long clave  = rs2.getLong("clave");
                                                //String strErros = "";
                                                

                                                //Debito
                                            if(codredD < 1){
                                            } else{
                                                //--------------------------------------------------------------------
                                                String strNomeConta = hashPlanoDeContas.get(codredD).getNOMEDACONTA();   
                                   System.out.println("clave " + clave + " + codredD " + codredD  + " strNomeConta " + strNomeConta);             
                                                byte[] bytesOfString = strNomeConta.getBytes();   
                                                String encoded_String = new String(bytesOfString, StandardCharsets.UTF_8); //assertNotEquals(encoded_String, str);  
                                                //------------------------------------------------------------------------
						if(
                                                        
                                                   (codredD == hashPlanoDeContas.get(codredD).getCODIGOREDUZIDO() && 
                                                    rs2.getString("debitolongo").equals(hashPlanoDeContas.get(codredD).getCODIGODECLASSIFICACAO()) &&
                                                    rs2.getString("nomecontadebito").trim().equals(encoded_String))) //hashPlanoDeContas.get(codredD).getNOMEDACONTA())) 
						{
							//strErros += "Erro: clave debito " + String.valueOf(clave) + "sem erro";
                                                        //System.out.println("clave " + clave + "###############################################");
						} else{
							//strErros += "Erro: clave debito " + String.valueOf(clave) +" % " + 
                                                        //        rs2.getString("nomecontadebito") + "|" + encoded_String+ " nao bate com Plano de Contas\n";
                                                        //---------------------------------------------------
                                                        String strErro = "Erro *** - clave= " + String.valueOf(clave) + ":" +
                                                        String.valueOf(rs2.getLong("debitoreduzido")) + "|" + String.valueOf(hashPlanoDeContas.get(codredD).getCODIGOREDUZIDO()) + "$" + 
                                                        rs2.getString("debitolongo") + "|" + hashPlanoDeContas.get(codredD).getCODIGODECLASSIFICACAO() + "$" +
                                                        rs2.getString("nomecontadebito") + "|" + hashPlanoDeContas.get(codredD).getNOMEDACONTA().trim() + "!";
                                                        strErros += strErro + "\n";
                                                        //---------------------------------------------------
						}
						//System.out.print(strErros);
                                                //---------------------------------------------------
                                                //System.out.print("clave= " + clave + ":");
						//System.out.print(rs2.getLong("debitoreduzido") + "|" + hashPlanoDeContas.get(codredD).getCODIGOREDUZIDO() + "$" );
						//System.out.print(rs2.getString("debitolongo") + "|" + hashPlanoDeContas.get(codredD).getCODIGODECLASSIFICACAO() + "$");
						//System.out.println(rs2.getString("nomecontadebito") + "|" + hashPlanoDeContas.get(codredD).getNOMEDACONTA().trim() + "!");
						//---------------------------------------------------
                                            }     
						//Credito
                                        if(codredC < 1){
                                        } else{    
                                            //--------------------------------------------------------------------
                                                String strNomeConta = hashPlanoDeContas.get(codredC).getNOMEDACONTA();   
                                                byte[] bytesOfString = strNomeConta.getBytes();   
                                                String encoded_String = new String(bytesOfString, StandardCharsets.UTF_8); //assertNotEquals(encoded_String, str);  
                                                //------------------------------------------------------------------------
                                                //System.out.println("codredC = " + codredC);
						if((codredC == hashPlanoDeContas.get(codredC).getCODIGOREDUZIDO() &&
							//rs2.getLong("creditoreduzido") == hashPlanoDeContas.get(codredC).getCODIGOREDUZIDO() &&
							rs2.getString("creditolongo").equals(hashPlanoDeContas.get(codredC).getCODIGODECLASSIFICACAO()) &&
							rs2.getString("nomecontacredito").trim().equals(encoded_String))) //hashPlanoDeContas.get(codredC).getNOMEDACONTA()) 
						{
							//strErros += "Erro: clave credito " + String.valueOf(clave) + "sem erro";
                                                        //System.out.println("clave " + clave + "%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");
						} else{
							//strErros += "Erro: clave credito " + String.valueOf(clave) + " nao bate com Plano de Contas\n";
                                                        //---------------------------------------------------
                                                        String strErro = "Erro - clave= " + String.valueOf(clave) + ":" +
                                                        String.valueOf(rs2.getLong("creditoreduzido")) + "|" + String.valueOf(hashPlanoDeContas.get(codredC).getCODIGOREDUZIDO()) + "$"  +
                                                        rs2.getString("creditolongo") + "|" + hashPlanoDeContas.get(codredC).getCODIGODECLASSIFICACAO() + "$" + 
                                                        rs2.getString("nomecontacredito") + "|" + hashPlanoDeContas.get(codredC).getNOMEDACONTA().trim() + "!";
                                                        strErros += strErro + "\n";
                                                        //---------------------------------------------------
						}
						//System.out.println("Credito - " + strErros);
                                                //---------------------------------------------------
                                                //System.out.print("clave= " + clave + ":");
						//System.out.print(rs2.getLong("creditoreduzido") + "|" + hashPlanoDeContas.get(codredC).getCODIGOREDUZIDO() + "$" );
						//System.out.print(rs2.getString("creditolongo") + "|" + hashPlanoDeContas.get(codredC).getCODIGODECLASSIFICACAO() + "$");
						//System.out.println(rs2.getString("nomecontacredito") + "|" + hashPlanoDeContas.get(codredC).getNOMEDACONTA().trim() + "!");
						//---------------------------------------------------
                                        }	
                                    }	
                                    //--------------------------------------------------------------------------------------
                                    System.out.println(strErros);

			}
			catch(SQLException e)
			{
					System.out.println("validarDadosLancamAux sem (2) SQL Exception... 9. Erro dos Bravos");
					e.printStackTrace();
			}
			finally {
					if (conn != null) 
					{
						try 
						{
							conn.close(); // <-- This is important
						} 	catch (SQLException e) 
						{
							// handle exception 
						}
					}
			}

            return strErros;
            
        }//Fim testarHashMap
        //======================================================
        //======================== validarDadosLancamAux sem con sem Skip ===============================
	public long validarDadosLancamAux()
	{
		long  intContagemDeErros = 0;
		FileOutputStream fout = null;
                String strErros = "";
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
            //------------------------------------------
            //String strErros = testarHashMap();
            intContagemDeErros = testarLancamauxContraPlanoDeContas();
            //System.out.println(strErros);
            //------------------------------------------
            //if(strErros != "" || strErros.length() > 1)
            //{
           //	intContagemDeErros = 1;
            //}
            //--------------------------------------------------------
            try
            {
		fout.close();
            }
            catch(Exception e)
            {
		System.out.println("erro ao fechar arquivo lancamentos.txt");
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
                System.out.println("intContagemDeErros " + intContagemDeErros);
                //--------------------------------------------
                 BufferedWriter bufferedWriter = null;
                try {
                    bufferedWriter = new BufferedWriter(new FileWriter("ErrosImp.txt"));
                    bufferedWriter.write(strErros); //"Hey! Content to write in File");
            
                 } catch (IOException e) {
                    System.out.println("Exception occurred: " + e.getMessage());

                 } finally {
                        if (bufferedWriter != null)
                            try {
                                bufferedWriter.close();
                        } catch (IOException ex) {
                            Logger.getLogger(ULancamAux.class.getName()).log(Level.SEVERE, null, ex);
                        }
                 }
                //--------------------------------------------
		return intContagemDeErros;

    } //Fim validarDadosLancamAux sem con sem Skip
    //=======================================================
    //========== baterLancamAuxContraPlanoDeContas novo =============
    public int baterLancamAuxContraPlanoDeContas(
		long codigoreduzido,
		String codigodeclassificacao,
		String nomedaconta)
	{
		int intErro = 0;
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
		strConsultaSQL = "select count(codigoreduzido) as contagem from planodecontas " +
		" where codigoreduzido = " + codigoreduzido  + 
		" and codigodeclassificacao = '" + codigodeclassificacao + "' " + 
		" and nomedaconta = '" + nomedaconta + "' and tipodeconta = 'A' ";
		//-----------------------------------
               
                int intResulado = 0;
		try
		{ 	
			Statement stm = conn.createStatement();
			ResultSet rs = stm.executeQuery(strConsultaSQL); 
			intResulado = rs.getInt("contagem"); 
                        if(intResulado == 0){
                            intErro += 1;
                            System.out.println("codigoreduzido = " + codigoreduzido+ " codigodeclassificacao = " + codigodeclassificacao + " nomedaconta = " + nomedaconta);
                        }
                        
		} // Fim Try
		//--------------------------------------------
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
                
            return intErro;
	
	}//Fim baterLancamAuxContraPlanoDeContas novo
	//=================================================    
        //============== testarLancamauxContraPlanoDeContas novo ==============
        public long testarLancamauxContraPlanoDeContas()
		{
		//-------------- oficial ------------------------
        	Connection conn = null;
        	try
        	{
                    conn =  SelectApp.connect();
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
			long longErro = 0;
                        long longTempErro = 0;
			try
			{
				String strConsultaSQL = "select clave, datalancam, debitoreduzido, debitolongo, creditoreduzido, creditolongo, valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula, nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida from Lancamaux";
				Statement stmt = conn.createStatement();
					ResultSet rs = stmt.executeQuery(strConsultaSQL); 
					while (rs.next())
					{
						long   clave  = rs.getLong("clave");
						//datalancam, 
						long   debitoreduzido = rs.getLong("debitoreduzido");
						String debitolongo = rs.getString("debitolongo");
						long   creditoreduzido = rs.getLong("creditoreduzido");
						String creditolongo = rs.getString("creditolongo");
						double valordebito = rs.getDouble("valordebito");
						double valorcredito = rs.getDouble("valorcredito"); 
						long   codigohistorico = rs.getLong("codigohistorico");
						String complemento = rs.getString("complemento"); 
						long   naoprimeiraformula = rs.getLong("naoprimeiraformula");
						String nomecontadebito = rs.getString("nomecontadebito");
						String nomecontacredito = rs.getString("nomecontacredito");
						String textocodigohistorio = rs.getString("textocodigohistorio");
						String valorpartida = rs.getString("valorpartida");
						
                                                //System.out.println("clave: " + clave);
                                                
						if(debitoreduzido > 0){
                                                    longTempErro = baterLancamAuxContraPlanoDeContas(debitoreduzido, debitolongo, nomecontadebito);
                                                    longErro += longTempErro;
                                                    if(longTempErro > 0){System.out.println(" clave = " + clave);}
						}
						if(creditoreduzido > 0){
                                                    longTempErro = baterLancamAuxContraPlanoDeContas(creditoreduzido, creditolongo, nomecontacredito);
                                                    longErro += longTempErro;
                                                    if(longTempErro > 0){System.out.println(" clave = " + clave);}
                                                }                       
                                        }                            
			}
			catch(SQLException e)
			{
					System.out.println("validarDadosLancamAux sem (2) SQL Exception... 9. Erro dos Bravos");
					e.printStackTrace();
			}
			finally {
					if (conn != null) 
					{
						try 
						{
							conn.close(); // <-- This is important
						} 	catch (SQLException e) 
						{
							// handle exception 
						}
					}
			}

            return longErro;
                
            
        }//Fim testarLancamauxContraPlanoDeContas
        //======================================================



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
     //String strConsultaSQL = 

     try
     {
         System.out.println(".testarLancamauxContraPlanoDeContas " + lancamaux.testarLancamauxContraPlanoDeContas());
         //lancamaux.mioloValidarDadosLancamAux(); //Abandonar
        //  intErro = lancamaux.baterLancamAuxContraPlanoDeContas(6, "1.01.02.001", "Banco Bradesco");
          //System.out.println("intErro =   " + intErro);
         //lancamaux.validarDadosLancamAux();
         //lancamaux.testarHashMap();
         //lancamaux.testarSeFunciona();
        //dblResultado = lancamaux.somarSaldarColunasTabelaLancamaux();
        //if(dblResultado == 0.0){
        //    System.out.println("Saldo = " + dblResultado);
        //} else
        //{
        //    System.out.println("Deu XABU Saldo = " + dblResultado);
        //}
        //  lancamaux.importarLancamAuxNovo();    //importarLancamAux();
       //  lancamaux.verSeTabelaLancamAuxVazia();
       //lngResultad    o = lancamentos.exportarTodaTabelaDeLancamentos(conec);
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

      lancamaux.copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(conec,"207"); // String strCNPF)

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
       
       //System.out.println(lancamaux.obterDataMinimaDaTabelaLancamAux(conec) + " " + lancamaux.obterDataMaximaDaTabelaLancamAux(conec));

     }
     catch(Exception ex)
     {
       ex.printStackTrace();
     }

  } //Fim main
   //============= mioloValidar ========================
 public void mioloValidarDadosLancamAux()
 {
     int intLinhaNoWhile = 0;
     String strDataAtual;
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
			String strConsultaSQL = "select * from lancamaux  order by clave";
			Statement stmt1 = conn.createStatement();
			System.out.println("Antes de: ResultSet rs1 = stmt1.executeQuery(strConsultaSQL);");
			ResultSet rs1 = stmt1.executeQuery(strConsultaSQL); 
                    while (rs1.next())
                    {
			intLinhaNoWhile = intLinhaNoWhile + 1;
			System.out.print("intLinhaNoWhile " + intLinhaNoWhile + " ");
			strDataAtual = "";
			strDataAtual = rs1.getString("DATALANCAM"); //.trim(); 
			System.out.println("strDataAtual " + strDataAtual + "<=========================<<");
/*
                        strDataAtual = calamgeral.converterDataJavaParaAAAAMMDDseparadorHifen(strDataAtual, "-");// .converterDataJavaParaDDMMAAAA(strDataAtual, "-");
			// ver se est� dentro do exercicio em curso
			//strDataLancamWin  = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancamJava,"/");
			System.out.println("validarDadosLancamAux sem strDataAtual: " + strDataAtual);
			//..........................................
			//Falta
			if(paramvar.bolVerificarSeDataEmPeriodo(strDataAtual , strDataInicial, strDataFinal) == true) //con, 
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
			dblValorDebito  = rs1.getDouble("VALORDEBITO");
			dblValorCredito = rs1.getDouble("VALORCREDITO");
			strClave = rs1.getString("CLAVE").trim();
			//-------------------------------------------  
			lngContaRegistros += 1;
			//System.out.println("lngContaRegistros: " + lngContaRegistros + " Clave: " + rs1.getLong("CLAVE"));       
			intErroBatimento  = 0;
			intDebitoReduzido = rs1.getInt("DEBITOREDUZIDO");
			if(intDebitoReduzido > 0)
			{  
				try
				{          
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
			//--------------- DEBITOLONGO ----------------
			strDebitoLongo = rs1.getString("DEBITOLONGO").trim();
			if(strDebitoLongo.equals("") == true)
			{
				strErroBatimento = strClave + " validarDadosLancamAux sem Erros sem�nticos dentro do DebitoLongo (pelos um asterisco *)\n";
				System.out.println(strErroBatimento);
				strLinhaDeErros += strErroBatimento;
				intContagemDeErros += 1;
			}  
			//------------------- CREDITOREDUZIDO ---------------------
			intCreditoReduzido = rs1.getInt("CREDITOREDUZIDO");
			if(intCreditoReduzido > 0)
			{
				try
				{          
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
			//-------------------- CREDITOLONG ------------------
			strCreditoLongo = rs1.getString("CREDITOLONGO").trim();
			if(strCreditoLongo.equals("") == true)
			{
				strErroBatimento = strClave + " Erros sem�nticos dentro do CreditoLongo (pelos um asterisco *)\n";
				System.out.println(strErroBatimento);
				strLinhaDeErros += strErroBatimento;
				intContagemDeErros += 1;
			}  
			//------------------ APARENTEMENTE DUPLICADO -------------
			//---------------- COMPLEMENTO --------------------------
			strComplemento = rs1.getString("COMPLEMENTO");
			if(strComplemento.equals("") == true)
			{
				strErroBatimento = strClave + " Erros sem�nticos dentro do Complemento (pelos um ponto .)\n";
				System.out.println(strErroBatimento);
				strLinhaDeErros += strErroBatimento;
				intContagemDeErros += 1;
			}  
			//------------------------- NOMECONTADEBITO -------------
			strNomeContaDebito  = rs1.getString("NOMECONTADEBITO").trim();
			if(strNomeContaDebito.equals("") == true)
			{
				strErroBatimento = strClave + " Erros sem�nticos dentro do NomeContaDebito (pelos um aster�sco *)\n";
				System.out.println(strErroBatimento);
				strLinhaDeErros += strErroBatimento;
				intContagemDeErros += 1;
			}  
			//-------------------- NOMECONTACREDITO ---------------------
			strNomeContaCredito =rs1.getString("NOMECONTACREDITO").trim();
			if(strNomeContaCredito.equals("") == true)
			{
               strErroBatimento = strClave + " Erros sem�nticos dentro do strNomeContaCredito (pelos um aster�sco *)\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
			}  
			//----------------- NAOPRIMEIRAFORMULA -----------------------
			lngNaoPrimeiraFormula = rs1.getLong("NAOPRIMEIRAFORMULA");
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
               strErroBatimento = strClave + " Erros semanticos dentro do Lancamento M�ltiplo " + lngNaoPrimeiraFormula + "\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
            }
          }
          else // Eh primeira formula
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
          strTextoCodigoHistorio = rs1.getString("TEXTOCODIGOHISTORIO").trim();
          if(strTextoCodigoHistorio.equals("") == true)
          {
               strErroBatimento = strClave + " Erros sem�nticos dentro do TextoCodigoHistorio (pelos um h�fen - )\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
          }  
          //-------------------------------------
          strValorPartida = rs1.getString("VALORPARTIDA").trim();
          if(strValorPartida.equals("") == true)
          {
               strErroBatimento = strClave + " Erros sem�nticos dentro do ValorPartida (pelos um zero 0)\n";
               System.out.println(strErroBatimento);
               strLinhaDeErros += strErroBatimento;
               intContagemDeErros += 1;
          }  
         //System.out.println(strLinhaExportar);
*/		 
       } //Fim while
       //***********************************************************************************
       //rs1.close();
       //stmt1.close();
       //System.out.println("select realizado\n");
     }  //Fim Try
     catch(SQLException e)
     {
       System.out.println("validarDadosLancamAux sem (2) SQL Exception... 9. Erro dos Bravos");
       //System.out.println("Registro: " + lngContaRegistros);
       e.printStackTrace();
     }
     //--------------------------------------------------------
     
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
	} //Fim mioloValidar  
   //===================================================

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





//############################ DELPHI #######################################

