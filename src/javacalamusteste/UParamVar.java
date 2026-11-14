package javacalamusteste;

// UParamVar.java 04/02/2006


import java.text.*;//
import java.util.*;
import java.util.Date;

import java.io.*;
import java.sql.*;

// CRIAR M�TODO DE CONFERIR A TABELA PARAMVAR: Se est� vazia, a Mascara, e as data
// inicial e final do per�odo

/**

   public int    alterarRegistro(
                     String strMascara               , 
                     String datPeriodoContabilInicio ,
                     String datPeriodoContabilFim    )
   public int     alterarMascara(Connection con, String strMascara)
   public int     alterarDatasDoPeriodo(Connection con, String strDataInicial, String strDataFinal)
   public int     alterarDataFimDoPeriodo(Connection con, String strDataFinal)                                     
   public void    ativarConexaoFirebirdParamVar()
   public int     batimentoContraMascara(String strCodClassif, String strMascara) //ok
   public int     batimentoParcialContraMascara(String strCodClassif, String strMascara) //ok
   public boolean bolVerificarSeDataEmPeriodo(Connection con, String strDataAVerificar);
   public boolean bolVerificarSeDataEmPeriodo(Connection con, String strDataAVerificar, String strDataInicio, String strDataFim);
   public int     confereMascara(String strCodClassif)                 // 
   public String  determinarTipoDeConta(Connection con, String strCodContabil)
   public int     exportarParametrosVariaveis(Connection con)
   public int     incluirMascara(Connection con)
   public int     incluirMascara(Connection con, String strMascara)
   public String  textoDeErro(int intCodErro)                                  // ok
   public int     verificacaoBasicaDaMascara(String strMascara)                   // ok  
   public String  obterMascara(Connection con)
   public String  obterDataInicial(Connection con)
   public String  obterDataFinal(Connection con)

   //-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-
   function  DataDentroDoPeridoContabil(ansData: AnsiString): Integer;
   function  DataInicialMenorQueDataFinal(ansDataInicial: AnsiString; ansDataFinal: AnsiString): Integer;
   function  DataInicialManorQueDataFinalNoPriodoContabil : Integer;
   function  ConferirTipoDeConta(strCodClassif: AnsiString; strTipoDeConta: AnsiString): Integer; //R|T|A
   procedure PovoarCampos;
   function  ContagemDeRegistros: Integer;
   function  VerSeTabelaVazia: Boolean;
   function  DeterminarTipoDeConta(ansiCodContabil: AnsiString): AnsiString;
   function  InformarPeriodoContabilInicio: AnsiString;
   function  InformarPariodocontabilFim:    AnsiString;


*/

public class UParamVar 
{

  static String etiqueta = "UParamVar.java 04/02/2006";
  Connection conn = null;
  String strConsultaSQL = "";

   //.........................................
   private String strMascara;         //Char(20)
   private long   lngUltimaConta;
   private int    intUltimoHistorico;
   private long   lngUltimaClave;
   private Date   datPeriodoContabilInicio;
   private Date   datPeriodoContabilFim;
   //.........................................

  //----------------------------- Batimento Contra Mascara -----------------------

  public int batimentoContraMascara(String strCodClassif, String strMascara)
  { //Verificar se a estrutura coincide com a estrutura da mascara 

    int iCaractere;
    int intComprimentoCodClassif;
    int intComprimentoMascara;
    String strCaractereAtual; // = new StringBuffer(); //    AnsiString;
    String strMaskara       ; // = new StringBuffer();
    StringBuffer strUltimoCaractere = new StringBuffer(); //   AnsiString;
    int intContaPontos;
    int intPosicaoPonto;
    int intContaDigitos;
    int intVerificacaoBasica = 0;

    strCodClassif = strCodClassif.trim();
    strMascara       = strMascara.trim();

    intComprimentoCodClassif = strCodClassif.trim().length();
    intComprimentoMascara    = strMascara.trim().length();

    intVerificacaoBasica = verificacaoBasicaDaMascara(strCodClassif);

    if (intVerificacaoBasica > 0) 
    { //Erro basico
      return intVerificacaoBasica; 
    } 

    //Verificar se strCodClassif � mais comprido que a m�scara
    if (intComprimentoCodClassif > intComprimentoMascara )
    { 
      //System.out.println("Ponto 1");
      intVerificacaoBasica = 12;
      return intVerificacaoBasica;
    } 

    //............................................................ 
    //verificar se strCodClassif adere � estrutura da m�scara
    for(iCaractere = 0; iCaractere < (intComprimentoCodClassif - 1); iCaractere++)
    {
       strCaractereAtual = strCodClassif.substring(iCaractere,iCaractere+1);
       strMaskara        = strMascara.substring(iCaractere,iCaractere+1);
       //System.out.println("strCaractereAtual: " + strCaractereAtual + " strMaskara: " + strMaskara);
       //if( (strCaractereAtual.equals(".") == true) && (strMaskara.equals(".") == true) ) 
       if( (strCaractereAtual.equals(".") == true)  && (strMaskara.equals(".") == true ) ||
           (strCaractereAtual.equals(".") == false) && (strMaskara.equals(".") == false) ) 
       {
       }
       else
       {
         //System.out.println("Ponto 2");
         intVerificacaoBasica = 12;
         return intVerificacaoBasica;
       }
    }
    //....................................................................

    //verificar se a parte de strCodClassif ap�s o ultimo ponto tem o tamanho de acordo com a mascara
    //determinar o grau
    intContaPontos  = 0;
    intPosicaoPonto = 0;

    for(iCaractere = 0;iCaractere < (intComprimentoCodClassif - 1) ;iCaractere++)
    {
      if (strCodClassif.substring(iCaractere,iCaractere + 1).equals(".") == true)
      { 
        intContaPontos  += intContaPontos;
        intPosicaoPonto = iCaractere;
      } 
    } 
    //System.out.println("intPosicaoPonto: " + intPosicaoPonto);
    //determinar na mascara o tamanho do campo numerico apos o ultimo ponto de grau valido
    intContaDigitos = 0; boolean bolEncontrouPonto = false;
    for( iCaractere = intPosicaoPonto + 1; iCaractere < (intComprimentoMascara - 1); iCaractere++)
    { 
      if (strMascara.substring(iCaractere,iCaractere + 1).equals(".") == true)
      { 
        bolEncontrouPonto = true; 
        //System.out.println("iCaractere: " + iCaractere + " bolEncontrouPonto = " + bolEncontrouPonto);
        break; 
        //goto tamanhoCorreto
      } 
      else
      { 
        intContaDigitos = intContaDigitos + 1;
      } 
    } 
    //System.out.println("intContaDigitos: " + intContaDigitos);
    if(bolEncontrouPonto == false)
    {
       intContaDigitos = strMascara.substring(intPosicaoPonto + 1).length();
    }

    //tamanhoCorreto:

    //determinar se o campo numerico final est� no tamanho correto
    if ((intPosicaoPonto + 1 + intContaDigitos) == intComprimentoCodClassif ) 
    {
      // OK
    }
    else 
    { 
      //'12. O Codigo Contabil n�o est� em conformidade com a mascara';
      //System.out.println("Ponto 3: " + " intPosicaoPonto: " + intPosicaoPonto + " intContaDigitos: " + intContaDigitos + " intComprimentoCodClassif: " + intComprimentoCodClassif );
      intVerificacaoBasica = 12;
      return intVerificacaoBasica;

      //BatimentoContraMascara := 12;
      //Exit
    } 

    //Verificar se strCodClassif � composto apenas de digitos de 0 a 9 e o ponto
    //For iCaractere := 1 to intComprimento do

    for(iCaractere = 0; iCaractere < intComprimentoCodClassif; iCaractere++) 
    { 
      if((strCodClassif.substring(iCaractere,iCaractere + 1).equals(".") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("0") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("1") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("2") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("3") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("4") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("5") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("6") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("7") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("8") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("9") == true) )
      {
      }
      else
      { //begin
        //' 7. Apenas digitos de 1 a 9 e Pontos sao permitidos no codigo contabil'
        intVerificacaoBasica = 7;
        return intVerificacaoBasica;
        //BatimentoContraMascara := 7
      } //end
    } //end

    return 0;

  } //  Fim de batimentoContraMascara

  // -------------------- batimentoParcialContraMascara ---------------------
  public int batimentoParcialContraMascara(String strCodClassif, String strMascara) //ok
  { //Verificar se a estrutura coincide com a estrutura da mascara 

    int iCaractere;
    int intComprimentoCodClassif;
    int intComprimentoMascara;
    String strCaractereAtual; // = new StringBuffer(); //    AnsiString;
    String strMaskara       ; // = new StringBuffer();
    StringBuffer strUltimoCaractere = new StringBuffer(); //   AnsiString;
    int intContaPontos;
    int intPosicaoPonto;
    int intContaDigitos;
    int intVerificacaoBasica = 0;

    strCodClassif = strCodClassif.trim();
    strMascara       = strMascara.trim();

    intComprimentoCodClassif = strCodClassif.trim().length();
    intComprimentoMascara    = strMascara.trim().length();

//System.out.println("Ponto 0");

    intVerificacaoBasica = verificacaoBasicaDaMascara(strCodClassif);

    if (intVerificacaoBasica > 0) 
    { //Erro basico
      return intVerificacaoBasica; 
    } 

    //Verificar se strCodClassif � mais comprido que a m�scara
    //if (intComprimentoCodClassif > intComprimentoMascara )
    //{ 
//System.out.println("Ponto 1  - strCodClassif: " + strCodClassif + " strMascara: " + strMascara);
    //  intVerificacaoBasica = 12;
    //  return intVerificacaoBasica;
    //} 

    //............................................................ 
    //verificar se strCodClassif adere � estrutura da m�scara
    for(iCaractere = 0; iCaractere < (intComprimentoCodClassif - 1); iCaractere++)
    {
       strCaractereAtual = strCodClassif.substring(iCaractere,iCaractere+1);
       strMaskara        = strMascara.substring(iCaractere,iCaractere+1);
       //System.out.println("strCaractereAtual: " + strCaractereAtual + " strMaskara: " + strMaskara);
       if( (strCaractereAtual.equals(".") == true)  && (strMaskara.equals(".") == true ) ||
           (strCaractereAtual.equals(".") == false) && (strMaskara.equals(".") == false) ) 
       {
       }
       else
       {
// System.out.println("Ponto 2 - strCaractereAtual: " + strCaractereAtual + " strMaskara: " + strMaskara);
         intVerificacaoBasica = 12;
         return intVerificacaoBasica;
       }
    }
    //....................................................................

    //verificar se a parte de strCodClassif ap�s o ultimo ponto tem o tamanho de acordo com a mascara
    //determinar o grau
    intContaPontos  = 0;
    intPosicaoPonto = 0;

    //for(iCaractere = 0;iCaractere < (intComprimentoCodClassif - 1) ;iCaractere++)
    //{
    //  if (strCodClassif.substring(iCaractere,iCaractere + 1).equals(".") == true)
    //  { 
    //    intContaPontos  += intContaPontos;
    //    intPosicaoPonto = iCaractere;
    //  } 
    //} 
    //determinar na mascara o tamanho do campo numerico apos o ultimo ponto de grau valido
    intContaDigitos = 0; boolean bolEncontrouPonto = false;
    //for( iCaractere = intPosicaoPonto + 1; iCaractere < (intComprimentoMascara - 1); iCaractere++)
    //{ 
    //  if (strMascara.substring(iCaractere,iCaractere + 1).equals(".") == true)
    //  { 
    //    bolEncontrouPonto = true; 
    //    //System.out.println("iCaractere: " + iCaractere + " bolEncontrouPonto = " + bolEncontrouPonto);
    //    break; 
    //  } 
    //  else
    //  { 
    //    intContaDigitos = intContaDigitos + 1;
    //  } 
    //} 

    //if(bolEncontrouPonto == false)
    //{
    //   intContaDigitos = strMascara.substring(intPosicaoPonto + 1).length();
    //}

    //tamanhoCorreto:
    //determinar se o campo numerico final est� no tamanho correto
    //if ((intPosicaoPonto + 1 + intContaDigitos) == intComprimentoCodClassif ) 
    //{
    //  // OK
    //}
    //else 
    //{ 
    //  //'12. O Codigo Contabil n�o est� em conformidade com a mascara';
    //  //System.out.println("Ponto 3: " + " intPosicaoPonto: " + intPosicaoPonto + " intContaDigitos: " + intContaDigitos + " intComprimentoCodClassif: " + intComprimentoCodClassif );
    //  intVerificacaoBasica = 12;
    //  return intVerificacaoBasica;
    //  //BatimentoContraMascara := 12;
    //  //Exit
    //} 
//System.out.println("Ponto 3");
    //Verificar se strCodClassif � composto apenas de digitos de 0 a 9 e o ponto
    //For iCaractere := 1 to intComprimento do

    for(iCaractere = 0; iCaractere < intComprimentoCodClassif; iCaractere++) 
    { 
      if((strCodClassif.substring(iCaractere,iCaractere + 1).equals(".") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("0") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("1") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("2") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("3") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("4") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("5") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("6") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("7") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("8") == true) ||
         (strCodClassif.substring(iCaractere,iCaractere + 1).equals("9") == true) )
      {
      }
      else
      { //begin
        //' 7. Apenas digitos de 1 a 9 e Pontos sao permitidos no codigo contabil'
        intVerificacaoBasica = 7;
        return intVerificacaoBasica;
        //BatimentoContraMascara := 7
      } //end
    } //end

    return 0;

  } //  Fim de batimentoContraMascara


  //---------------------------- VerificacaoBasicaDaMascara ----------------------

  public int verificacaoBasicaDaMascara(String strMascara)
  {

    int    iCaractere     ;
    int    intComprimento ;
    int    intVerificacaoBasicaDaMascara;

    intVerificacaoBasicaDaMascara = 0;
    strMascara = strMascara.trim(); 
    intComprimento = strMascara.length(); 

    //System.out.println("strMascara " + strMascara + "length " + intComprimento);

    //Verificar se ansiMascara tem comprimento zero  //excluido em 22-11-2004
    //if (intComprimento < 5) //== 0) 
    //{ 
    //  //' 4. A Mascara, ou o codigo contabil, tem que ter, no minimo, cinco caracteres R.T.A';
    //  return intVerificacaoBasicaDaMascara = 4;
    //} 

    //verificar se ansiMascara tem mais de 20 caracteres
    if (intComprimento > 20) 
    { 
      //' 3. O comprimento da Mascara, ou o codigo contabil, nao pode ser maior que 20 caracteres'
      return intVerificacaoBasicaDaMascara = 3;
    } 

    //Verificar se ansiMascara come�a com ponto
    if (strMascara. substring(0,1).equals(".") ) 
    { 
      //' 1. A mascara, ou o codigo contabil, nao pode come�ar com um ponto'
      return intVerificacaoBasicaDaMascara = 1;
    } 

    // ---------------- verificar se ansiMascara termina com ponto
    if (strMascara.trim().endsWith(".") == true)
    { 
      //' 2. A mascara, ou o codigo contabil, nao pode terminar com um ponto'
      return intVerificacaoBasicaDaMascara = 2;
    }

    //Verificar se ansiMascara tem dois pontos consecutivos
    for(iCaractere = 0;iCaractere <  intComprimento; iCaractere++)
    { 
      if( (strMascara.substring(iCaractere, iCaractere + 1).equals(".") ) && //ansiMascara[iCaractere]     = '.') and
          (strMascara.substring(iCaractere + 1,iCaractere + 2).equals(".") ) )  // ansiMascara[iCaractere + 1] = '.') 
      { 
        //5. Nao pode haver dois pontos consecutivos'
        return intVerificacaoBasicaDaMascara = 5;
      }
    }


    return intVerificacaoBasicaDaMascara = 0;

  } //Fim verificacaoBasicaDaMascara


  //------------------------- exportarParametrosVariaveis ------
  public int exportarParametrosVariaveis(Connection con)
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

     strConsultaSQL = "Select * From ParametrosVariaveis";
     //conn = con;
     con = null;
     //-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
		//------------------------------------
		if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
		else{System.out.println("2. (:-)= Conrexao conn NOT null");}
		//----------------------------------------------------
     
     
     Connection conn = konn; //null;
 
     //---------------------- Abrir arquivo de saida ---------------------     
     try
     {
       fout = new FileOutputStream("ParamVar.txt");
     }
     catch(FileNotFoundException e)
     {
       //"704 Erro ao abrir arquivo de saida ParamVar.txt"  
       intErro = 704;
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
            new UPlanoContas();        //conn);020220503
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
       } 
       else
       {
         System.out.println("conn diferente de null Var 1");
       }  //fim if..else
       //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
       String strDataJavaInicio = "";
       String strDataJavaFim    = "";
       String strDataWinInicio  = "";
       String strDataWinFim     = "";
       //......................................................
       UCalamGeral calamgeral = new UCalamGeral();

       Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
       while (rs.next())
       {
         strMascara               = rs.getString("MASCARA"); 
         lngUltimaConta           = rs.getLong("ULTIMACONTA");
         intUltimoHistorico       = rs.getInt("ULTIMOHISTORICO");
         lngUltimaClave           = rs.getLong("ULTIMACLAVE");
         datPeriodoContabilInicio = rs.getDate("PERIODOCONTABILINICIO"); 
         datPeriodoContabilFim    = rs.getDate("PERIODOCONTABILFIM"); 
         //----------- gravar os caracteres da linha  ---------------------------
         strDataJavaInicio += datPeriodoContabilInicio;
         strDataJavaFim    += datPeriodoContabilFim;

         strDataWinInicio = calamgeral.converterDataJavaParaDDMMAAAA(strDataJavaInicio,"/");
         strDataWinFim = calamgeral.converterDataJavaParaDDMMAAAA(strDataJavaFim,"/");

         strLinhaExportar = "\" " 
           + strMascara.trim()        +  "^"
           + lngUltimaConta           +  "^"
           + intUltimoHistorico       +  "^"
           + lngUltimaClave           +  "^"
           + strDataWinInicio +  "^"
           + strDataWinFim //+  "^"
           + "\"" + "\n";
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
     //=======================================================================
     try
     {
       fout.close();
     }
     catch(Exception e)
     {
       System.out.println("erro ao fechar arquivo ParamVar.txt");
     }

     return (intErro);

  } //Fim ExportarParametrosVariaveis

  //======================================================================
//02220
  public String obterMascara(Connection con)
  {
     int    intContagemDeCampos = 0; 
     int    intI                = 0; 
     String ansArquivExport     = "";
     String strLinhaExportar    = "";
     int intCaractereExportar   = 0;
     int intErro                = 0;
     FileOutputStream fout;

     //*****************************/
     if(con == null){
         System.out.println("CON IGUAL NULLLLLLLL");
     }
     //*****************************
     con = null;
     
     int intExportarHistoricos = 0;
     ansArquivExport = "";

     strConsultaSQL = "Select * From ParametrosVariaveis";
     //conn = con;
     //Connection conn = con; //null;
     		//---------------------------------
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

     strMascara = "";
 
     //------------------ Acessando o Firebird -----------------------------
     try
     {
       //...............................................
/*         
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
              System.out.println("1. UParamVar obterMascara con igual null");
            }
            else
            {
              System.out.println("2. UParamVar obterMascara con NOT igual null");
            }
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
       } 
       else
       {
         System.out.println("conn diferente de null Var 2");
       }  //fim if..else
*/         
       //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
       String strDataJavaInicio = "";
       String strDataJavaFim    = "";
       String strDataWinInicio  = "";
       String strDataWinFim     = "";
       //......................................................
       UCalamGeral calamgeral = new UCalamGeral();
     //*****************************/
     if(conn == null){
         System.out.println("CONN IGUAL NULLLLLLLL");
     }
     //*****************************

       //Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
       Statement stm = conn.createStatement();
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
       //while (
       rs.next(); //);
       //{
         strMascara               = rs.getString("MASCARA"); 
         //lngUltimaConta           = rs.getLong("ULTIMACONTA");
         //intUltimoHistorico       = rs.getInt("ULTIMOHISTORICO");
         //lngUltimaClave           = rs.getLong("ULTIMACLAVE");
         //datPeriodoContabilInicio = rs.getDate("PERIODOCONTABILINICIO"); 
         //datPeriodoContabilFim    = rs.getDate("PERIODOCONTABILFIM"); 
         //----------- gravar os caracteres da linha  ---------------------------
         //strDataJavaInicio += datPeriodoContabilInicio;
         //strDataJavaFim    += datPeriodoContabilFim;

         //strDataWinInicio = calamgeral.converterDataJavaParaDDMMAAAA(strDataJavaInicio,"/");
         //strDataWinFim = calamgeral.converterDataJavaParaDDMMAAAA(strDataJavaFim,"/");
         //--------------------------------------
         //System.out.println(strLinhaExportar);
       //} //Fim while
       //System.out.println("select realizado\n");
     }  //Fim Try
     catch(SQLException e)
     {
       System.out.println("(2) SQL Exception... Erro dos Bravos -- UParamVar obterMascara");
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
     //=======================================================================

     return (strMascara);


  } //Fim obterMascara(Connection con)
  
  	//====================== 30-04-2022 ===========================
	public String obterMascara()  
	{
		int    intContagemDeCampos = 0; 
		int    intI                = 0; 
		String ansArquivExport     = "";
		String strLinhaExportar    = "";
		int intCaractereExportar   = 0;
		int intErro                = 0;
		int intExportarHistoricos = 0;
  		//---------------------------------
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
		strMascara = "";
		strConsultaSQL = "Select * From ParametrosVariaveis";
		//------------------ Acessando SQLite -----------------------------
		try
		{
			//...............................................
			String strDataJavaInicio = "";
			String strDataJavaFim    = "";
			String strDataWinInicio  = "";
			String strDataWinFim     = "";
			//......................................................
			UCalamGeral calamgeral = new UCalamGeral();

			if(conn == null){
				System.out.println("CONN IGUAL NULLLLLLLL");
			}
			Statement stm = conn.createStatement();
			ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
			rs.next(); 
			strMascara  = rs.getString("MASCARA"); 
		}  //Fim Try
		catch(SQLException e)
		{
			System.out.println("(2) SQL Exception... Erro dos Bravos -- UParamVar obterMascara");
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
		//=======================================================================
		return (strMascara);
	}
	//===================== obterDataInicial() =========================

  //===================== obterDataInicial com con=========================
  public String obterDataInicial(Connection con)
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
     con = null;

     strConsultaSQL = "Select * From ParametrosVariaveis";
     //conn = con;
     //Connection conn = null;

     //strMascara = "";
     String strDataInicial = "";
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
 
     //------------------ Acessando o Firebird -----------------------------
     //try
     //{
     //  //...............................................
     //  if(conn == null)
     //  {
     //    //...............................................................
     //    try 
     //    {
     //       conn = con;//SelectApp.connect();
     //       //ConectarFirebird fireBird  = new ConectarFirebird();
     //       //conn = fireBird.abrirBD();
     //       if(conn == null)
     //       {
     //         System.out.println("1. UParamVar obterDataInicial con igual null");
     //       }
     //       else
     //       {
     //         System.out.println("2. UParamVar obterDataInicial con NOT igual null");
     //       }
     //    }
     //    catch(Exception ex) 
     //    {
     //      ex.printStackTrace();
     //    }
     //  } 
     //  else
     //  {
     //    System.out.println("conn diferente de null Var 3");
     //  }  //fim if..else
       //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
       String strDataJavaInicio = "";
       String strDataJavaFim    = "";
       String strDataWinInicio  = "";
       String strDataWinFim     = "";
       //......................................................
       UCalamGeral calamgeral = new UCalamGeral();

       try( //Connection connn = con;
       Statement stm = conn.createStatement(); //ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
       )      //while (]
       {
       rs.next(); //);
       //{
         //strMascara               = rs.getString("MASCARA"); 
         //lngUltimaConta           = rs.getLong("ULTIMACONTA");
         //intUltimoHistorico       = rs.getInt("ULTIMOHISTORICO");
         //lngUltimaClave           = rs.getLong("ULTIMACLAVE");
         strDataInicial             = rs.getString("PERIODOCONTABILINICIO"); 
         //System.out.println("Data inicial " + strDataInicial);         
         //datPeriodoContabilFim    = rs.getDate("PERIODOCONTABILFIM"); 
         //----------- gravar os caracteres da linha  ---------------------------
         //strDataJavaInicio += datPeriodoContabilInicio;
         //strDataJavaFim    += datPeriodoContabilFim;

         //strDataWinInicio = calamgeral.converterDataJavaParaDDMMAAAA(strDataJavaInicio,"/");
         //strDataWinFim = calamgeral.converterDataJavaParaDDMMAAAA(strDataJavaFim,"/");
         //--------------------------------------
         //System.out.println(strLinhaExportar);
       //} //Fim while
       //System.out.println("select realizado\n");
     }  //Fim Try
     catch(SQLException e)
     {
       System.out.println("(2) SQL Exception... Erro dos Bravos -- UParamVar obterDataInicial");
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
     //=======================================================================
     //UCalamGeral calamgeral = new UCalamGeral();
     //------------------------------------------------------
     //     DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
     //     String dataFormatada = dateFormat.format(ln.getDATALANCAM());
     //     jtxfDataDoLancamento.setText(dataFormatada);
         //------------------------------------------------------
     strDataInicial = calamgeral.converterDataJavaParaDDMMAAAA(strDataInicial, "/");
     return (strDataInicial);

  } //Fim obterDataInicial com con
  //=======================================================
  //===================== obterDataInicial sem con=========================
  public String obterDataInicial()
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

     strConsultaSQL = "Select * From ParametrosVariaveis";
     //conn = con;
     //Connection conn = null;

     //strMascara = "";
     String strDataInicial = "";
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
 
     //------------------ Acessando o Firebird -----------------------------
       //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
       String strDataJavaInicio = "";
       String strDataJavaFim    = "";
       String strDataWinInicio  = "";
       String strDataWinFim     = "";
       //......................................................
       UCalamGeral calamgeral = new UCalamGeral();

       try(
       Statement stm = conn.createStatement(); //ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
       )      //while (]
       {
       rs.next(); //);
         strDataInicial             = rs.getString("PERIODOCONTABILINICIO"); 
     }  //Fim Try
     catch(SQLException e)
     {
       System.out.println("(2) SQL Exception... Erro dos Bravos -- UParamVar obterDataInicial");
       e.printStackTrace();
     }
     //=======================================================================
     //UCalamGeral calamgeral = new UCalamGeral();
     strDataInicial = calamgeral.converterDataJavaParaAAAAMMDDseparadorHifen(strDataInicial, "-");
     return (strDataInicial);

  } //Fim obterDataInicial sem con
  //=======================================================
 
  //===================== obterDataFinal com con =========================
  public String obterDataFinal(Connection con)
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

     strConsultaSQL = "Select * From ParametrosVariaveis";
     //conn = con;
     //Connection conn = null;
     con = null;
     
     String strDataFinal = "";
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
 
     //------------------ Acessando o Firebird -----------------------------
     try
     {
       //...............................................
       //if(conn == null)
       //{
       //  //...............................................................
       //  try 
       //  {
       //     conn = con;//SelectApp.connect();
       //     //ConectarFirebird fireBird  = new ConectarFirebird();
       //     //conn = fireBird.abrirBD();
       //     if(conn == null)
       //     {
       //       System.out.println("1. UParamVar obterDataInicial con igual null");
       //     }
       //     else
       //     {
       //       System.out.println("2. UParamVar obterDataInicial con NOT igual null");
       //     }
       //  }
       //  catch(Exception ex) 
       //  {
       //    ex.printStackTrace();
        // }
       //} 
      //else
      // {
      //   System.out.println("conn diferente de null Var 4");
      // }  //fim if..else
       //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
       String strDataJavaInicio = "";
       String strDataJavaFim    = "";
       String strDataWinInicio  = "";
       String strDataWinFim     = "";
       //......................................................
       UCalamGeral calamgeral = new UCalamGeral();

       Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
       //while (
       rs.next(); //);
       //{
         //strMascara               = rs.getString("MASCARA"); 
         //lngUltimaConta           = rs.getLong("ULTIMACONTA");
         //intUltimoHistorico       = rs.getInt("ULTIMOHISTORICO");
         //lngUltimaClave           = rs.getLong("ULTIMACLAVE");
         //strDataInicial             = rs.getString("PERIODOCONTABILINICIO"); 
         strDataFinal               = rs.getString("PERIODOCONTABILFIM"); 
         //----------- gravar os caracteres da linha  ---------------------------
         //strDataJavaInicio += datPeriodoContabilInicio;
         //strDataJavaFim    += datPeriodoContabilFim;

         //strDataWinInicio = calamgeral.converterDataJavaParaDDMMAAAA(strDataJavaInicio,"/");
         //strDataWinFim = calamgeral.converterDataJavaParaDDMMAAAA(strDataJavaFim,"/");
         //--------------------------------------
         //System.out.println(strLinhaExportar);
       //} //Fim while
       //System.out.println("select realizado\n");
     }  //Fim Try
     catch(SQLException e)
     {
       System.out.println("(2) SQL Exception... Erro dos Bravos -- UParamVar obterDataInicial");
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
     //=======================================================================
     UCalamGeral calamgeral = new UCalamGeral();
     strDataFinal = calamgeral.converterDataJavaParaDDMMAAAA(strDataFinal, "/");
     return (strDataFinal);

  } //Fim obterDataFinal com con
  //==========================================================
  //===================== obterDataFinal com con =========================
  public String obterDataFinal()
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

     strConsultaSQL = "Select * From ParametrosVariaveis";
     //conn = con;
     String strDataFinal = "";
     //------------------ Acessando o Firebird -----------------------------
     try
     {
       //...............................................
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
         
       //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
       String strDataJavaInicio = "";
       String strDataJavaFim    = "";
       String strDataWinInicio  = "";
       String strDataWinFim     = "";
       //......................................................
       UCalamGeral calamgeral = new UCalamGeral();

       Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
       //while (
       rs.next(); //);
       //{
         //strMascara               = rs.getString("MASCARA"); 
         //lngUltimaConta           = rs.getLong("ULTIMACONTA");
         //intUltimoHistorico       = rs.getInt("ULTIMOHISTORICO");
         //lngUltimaClave           = rs.getLong("ULTIMACLAVE");
         //strDataInicial             = rs.getString("PERIODOCONTABILINICIO"); 
         strDataFinal               = rs.getString("PERIODOCONTABILFIM"); 
         //----------- gravar os caracteres da linha  ---------------------------
         //strDataJavaInicio += datPeriodoContabilInicio;
         //strDataJavaFim    += datPeriodoContabilFim;

         //strDataWinInicio = calamgeral.converterDataJavaParaDDMMAAAA(strDataJavaInicio,"/");
         //strDataWinFim = calamgeral.converterDataJavaParaDDMMAAAA(strDataJavaFim,"/");
         //--------------------------------------
         //System.out.println(strLinhaExportar);
       //} //Fim while
       //System.out.println("select realizado\n");
     }  //Fim Try
     catch(SQLException e)
     {
       System.out.println("(2) SQL Exception... Erro dos Bravos -- UParamVar obterDataInicial");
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
     //=======================================================================
     UCalamGeral calamgeral = new UCalamGeral();
     strDataFinal = calamgeral.converterDataJavaParaDDMMAAAA(strDataFinal, "/");
     return (strDataFinal);

  } //Fim obterDataFinalsem con
  //==========================================================

  


  //================== importarParametrosVariaveis =================

  public int importarParametrosVariaveis(Connection con)
  {
    int intErro     = 0; 
    String strLinha = "";
    //String strLinhaTokens = ""; 
    String strToken = "";
    int intI        = 0;
    StringTokenizer stTokenizer;

    int intContaTokens = 0;
    //------------------------------
    //.........................................
    String strMascara               = ""; 
    String lngUltimaConta           = "";
    String intUltimoHistorico       = "";
    String lngUltimaClave           = "";
    String datPeriodoContabilInicio = "";
    String datPeriodoContabilFim    = "";
    //.........................................

    //.........................................
    //String strNomeEmpresa        = "";
    //String strEndereco           = "";
    //String strCEP                = "";
    //String strCidade             = "";
    //String strEstado             = "";
    //String strCNPJ               = "";
    //String strInscricaoEstadual  = "";
    //String strInscricaoMunicipal = "";
    //String strJuntaComercial     = "";
    //.........................................
    con = null;
    //-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
		//------------------------------------
		if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
		else{System.out.println("2. (:-)= Conrexao conn NOT null");}
		//----------------------------------------------------

    Connection conn = konn; //null;

    UCalamGeral  calamgeral  = new UCalamGeral();

     //----------------------- Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null); //
       {
         //...............................................................
         try 
         {
            conn = con;//SelectApp.connect();
           //ConectarFirebird fireBird  = new ConectarFirebird();
            //conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. UParamVar importarParametrosVar conn igual null");
            }
            else
            {
              System.out.println("2. UParamVar importarParametrosVar conn NOT igual null");
            }
            //new UPlanoContas(conn);      
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
         //.............................................
       } 
    ///   else
    ///   {
    ///     System.out.println("3. UParamVar importarParamVar conn diferente de null Var 5");
    ///   }  //fim if..else
       //......................................................
     }  //Fim Try

     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(4) SQL Exception... 6. Erro dos Bravos -- UParamFix importarParametrosFixos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

    //------------------------------
    byte buff[] = new byte[1];
    try 
    {
      InputStream fileIn = new FileInputStream("ParamVar.txt");
      while(( intI =  fileIn.read(buff)) != -1)
      {
        String strCaractere = new String(buff);
        if(strCaractere.equals("\n") == true)
        {
        //System.out.println(strLinha);

          intContaTokens = 0;
          //strLinhaTokens = "";
          stTokenizer = new StringTokenizer(strLinha,"^");
          //----------------------------------------------
          while(stTokenizer.hasMoreElements())
          {
            strToken = "";
            strToken += stTokenizer.nextElement();
            //System.out.println(strToken);
            intContaTokens += 1;
            //------------------------------
    //.........................................
    //String 1 strMascara               = ""; 
    //String 2 lngUltimaConta           = "";
    //String 3 intUltimoHistorico       = "";
    //String 4 lngUltimaClave           = "";
    //String 5 datPeriodoContabilInicio = "";
    //String 6 datPeriodoContabilFim    = "";
    //.........................................

            switch(intContaTokens)
            {
              case  1:
               strMascara               = strToken;
               break;
              case  2:
               lngUltimaConta           = strToken;
               break;
              case  3:
               intUltimoHistorico       = strToken;
               break;
              case  4:
               lngUltimaClave           = strToken;
               break;
              case  5:
               datPeriodoContabilInicio = strToken;
               break;
              case  6:
               datPeriodoContabilFim    = strToken;
               break;
          } //Fim switch
          //------------------------------

         } //Fim while

         //.............................................
         strConsultaSQL = "INSERT INTO PARAMETROSVARIAVEIS VALUES ("
           + "'"  + strMascara               + "',"
           + ""   + lngUltimaConta           + ","
           + ""   + intUltimoHistorico       + ","
           + ""   + lngUltimaClave           + ","
           + "'"  + calamgeral.ajeitarData(datPeriodoContabilInicio.trim()) + "',"
           + "'"  + calamgeral.ajeitarData(datPeriodoContabilFim.trim())    + "')";

           //+ "'"  + strNomeEmpresa        + "',"
           //+ "'"  + strEndereco           + "',"
           //+ "'"  + strCEP                + "',"
           //+ "'"  + strCidade             + "',"
           //+ "'"  + strEstado             + "',"
           //+ "'"  + strCNPJ               + "',"
           //+ "'"  + strInscricaoEstadual  + "',"
           //+ "'"  + strInscricaoMunicipal + "',"
           //+ "'"  + strJuntaComercial     + "')";

           //System.out.println(strConsultaSQL);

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
  } //Fim importarParametrosVariaveis

  //====================================================

  public int  esvaziarTabelaParametrosVariaveis(Connection con)
  {
     int intErro = 0;
     Connection conn = null;
     //---------------------- Acessando o Firebird ----------------------------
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
              System.out.println("1. UParamVar esvaziarTabelaParametrosVariaveis conn igual null");
            }
            else
            {
              System.out.println("2. UParamVar esvaziarTabelaParametrosVariaveis conn NOT igual null");
            }
            new UPlanoContas();       //conn); 20220503
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
         //.............................................
         strConsultaSQL = "DELETE FROM ParametrosVariaveis";
         Statement stm = conn.createStatement();

         int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         //.............................................
   
       } 
       else
       {
         System.out.println("conn diferente de null Var 6");
       }  //fim if..else
       //......................................................

     }  //Fim Try

     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(3) SQL Exception... 5. Erro dos Bravos UParamVar esvaziarTabelaParametrosVariaveis");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

     return (intErro);

  } //Fim esvaziarParametrosVariaveis
  //=====================================================

  //=====================================================
   //------------------- contar linhas -------------
   public long contarLinhasTabelaParamVar() ////Connection con)
   {
      String strConsultaSQL = "";
      strConsultaSQL = "Select count(*) as limhas from parametrosvariaveis";
       
      //Connection conn = null;
      //if(conn == null){ System.out.println("###### conn = null #####");}
     //----------------------- Acessando o Firebird ------------------------
/* 
     try
     {
       //...............................................
       if(con == null)
       {
         //...............................................................
         try 
         {
             con = SelectApp.connect();
     //       conn = con;//SelectApp.connect();
     //       //ConectarFirebird fireBird  = new ConectarFirebird();
     //       //conn = fireBird.abrirBD();
            if(con == null)
            {
              System.out.println("1.(:-( UParamVar alterarMascara conn igual null");
            }
            else
            {
              System.out.println("2. {:-)= UParamVar alterarMascara conn NOT igual null");
            }
     //       //new UPlanoContas(conn);      
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
         //.............................................
       } 
       else
       {
         System.out.println("3. UParamVar alterarMascara conn diferente de null Var 7");
       }  //fim if..else
       //......................................................
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(4) SQL Exception... 6. Erro dos Bravos -- UParamVar alterarMascara");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
*/

      long lngContagem = 0;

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
      //------------------------------------
     //if(con == null)
      //{
      //    System.out.println("1.(:-( UParamVar contarLinhasTabelaParamVar conn igual null");
      //}
      //else
     // {
     //    System.out.println("2. {:-)= UParamVar contarLinhasTabelaParamVar conn NOT null");
      //}
      System.out.println(strConsultaSQL);
      //-----------------------------------
      //Connection conec = SelectApp.connect();
       //try (Connection conn = conec; //con;
       try
       {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
       // )
      //{
        rs.next(); 
        lngContagem = rs.getLong(1);
        System.out.println("lngContagem = " + lngContagem); //  .println("lngContagem = " + lngContagem);
        return lngContagem;

      }

      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas contarLinhasTabelaPlanoDeContas");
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

   } //Fim contarLinhasTabelaParamFix


  //====================================================

//------------------------------ Confere Mascara -------------------------------
  //function TParamVar.ConfereMascara(strCodClassif: AnsiString): Integer;
  public int confereMascara(String strCodClassif)
  {
    int    intVerificacaoBasica = 0;
    String strCaractere         = "";
    int    intStatus            = 0;
    String strFimOk             = "";
    int    iContador            = 0;
    int    intComprimento       = 0;
    String strMascara           = "";
    int    intErro              = 0;

    UCalamGeral calamgeral = new UCalamGeral();  

    int intTemErro = 0;
    intComprimento = strCodClassif.trim().length();
    strMascara     = strCodClassif.trim();
    //------------------------------------------------------
    intErro = verificacaoBasicaDaMascara(strMascara);
    if(intErro > 0) 
    {         
      //JOptionPane.showMessageDialog(JavaCalamusManut.this, calamgeral.textoDeErro(intErro) , "Aviso", JOptionPane.ERROR_MESSAGE);         
      return intErro;
    } 
    //-------------------------------------------------------

    for(iContador = 0; iContador < intComprimento; iContador++)
    {
      if(iContador == intComprimento - 1)
      {
        strCaractere = strMascara.substring(iContador); 
      }
      else
      {
        strCaractere = strMascara.substring(iContador,iContador + 1) ; 
      }

      if(strCaractere.equals("R") == true || 
         strCaractere.equals("r") == true ||
         strCaractere.equals("T") == true ||
         strCaractere.equals("t") == true ||
         strCaractere.equals("A") == true ||
         strCaractere.equals("a") == true ||
         strCaractere.equals(".") == true  )
      {
      } 
      else 
      {
        intTemErro += 1; 
        break;
      } 
    } //Fim end;

    //System.out.println("intTemErro: " + intTemErro + " <==<<"); 

    if(intTemErro > 0)
    {   
      //6. Apenas letras  R(Raiz), T (Titulo), A (Analitica) e Pontos sao permitidos na Mascara      
      intErro = 6;
      return(intErro);
    }
    //------------------------------------------------------------------
    //Grafo:
    //1R2 2.3 3T4 4T4 4.5 5T4 5A6 6A6 onde 1 = inicio e 6 = fim
    //'---------------------- scanning ------------------------
    intStatus = 0;
    strFimOk  = "S"; //"N";

     //For iContador := 1 To intComprimento do
     for(iContador = 0; iContador < intComprimento; iContador++)
     { //begin
       //strCaractere := Copy(strMascara, iContador, 1);
       //'....................................
       if(iContador == intComprimento - 1)
       {
         strCaractere = strMascara.substring(iContador); 
         //System.out.println("Ultimo Caractere: " + strCaractere);
         if(strCaractere.equals("A") == false && strCaractere.equals("a") == false)
         {
           //"31. A mascara tem que terminar no m�nimo com uma letra A ap�s um ponto (.)"
           intErro = 31;
           return intErro;
         }

       }
       else
       {
         strCaractere = strMascara.substring(iContador,iContador + 1) ; 
       } 

       switch(intStatus)
       {
          case 0:
              if(strCaractere.equals("R") == true || strCaractere.equals("r") == true)
              {
                 intStatus = 1;
              }
              else
              {
                 //" 9. O primeiro caractere tem que ser R"
                 intErro = 9;
                 strFimOk = "N";
              }
              break;
          case 1:
              if(strCaractere.equals("."))
              {
                 intStatus = 2;
              }
              else
              {
                 //10. O segundo caractere tem que ser um ponto
                 intErro  = 10;
                 strFimOk = "N";
              }
              break;
          case 2:
              if(strCaractere.equals("T") == true || strCaractere.equals("t") == true)
              {
                 intStatus = 3;
              } 
              else
              {
                 strFimOk = "N";
                 //"30. Aqui, o caractere T"
                 intErro  = 30;
              }
              break;
          case 3:
              if(strCaractere.equals("T") == true || strCaractere.equals("t") )
              {
                 intStatus = 3;
              }

              if(strCaractere.equals(".") == true)
              {
                 intStatus = 4;
              }

              if (strCaractere.equals("T") == false && 
                  strCaractere.equals("t") == false && 
                  strCaractere.equals(".") == false )
              {
                 //8. Aqui, ou o caractere T ou o ponto
                 intErro = 8;
                 strFimOk = "N";
              }
              break;
          case 4:
              if(strCaractere.equals("T") == true || strCaractere.equals("t") )
              {
                 intStatus = 3;
              }

              if(strCaractere.equals("A") == true || strCaractere.equals("a") == true)
              {
                 intStatus = 5;
                 strFimOk  = "S";
              }
              if(strCaractere.equals(".") == true)
              {
                 intStatus = 3;
              }

              if(strCaractere.equals("T") == false &&
                 strCaractere.equals("t") == false &&
                 strCaractere.equals("A") == false &&
                 strCaractere.equals("a") == false &&
                 strCaractere.equals(".") == false)
              {
                  // 6. Apenas letras  R(Raiz), T (Titulo), A (Analitica) e Pontos sao permitidos na Mascara  ou no tipo de conta
                 intErro  = 6;
                 strFimOk = "N";
              }
              break;
          case 5:
              if(strCaractere.equals("A") == true || strCaractere.equals("a") )
              {
                 //"5 ### E A: (" & strCaractere & ") "
                 intStatus = 5;
                 strFimOk  = "S";
              }
              if(strCaractere.equals("A") == false &&
                 strCaractere.equals("a") == false )
              {
                 //18. Nao foi encontrado caractere A ou o fim da Mascara
                 intErro  = 18;
                 strFimOk = "N";
              }
              break;
      } //Fim switchEnd; // case Select

      if(intErro > 0){ break;}
    
      //'....................................
      //Next iContador
    } //Fim  //for

    if (strFimOk.equals("S") == true)
    {
      //" 0. Mascara Correta"
      intErro  = 0;
    }
    else
    {
      //MsgBox "13. H� erros na Mascara"
      return intErro;
    }

    return intErro;
    //'--------------- Fim Verifica Mascara ----------------------

  } //Fim confereMascara

  //================================================================
  //--------------------- alterarMascara --------------------
  public int alterarMascara(Connection con, String strMascara)
  {
    int intErro = 0;
    //conn        = con;
    Connection conn = null;
    //------------------------------
    //.........................................
    //String strMascara               = ""; 
    //String lngUltimaConta           = "";
    //String intUltimoHistorico       = "";
    //String lngUltimaClave           = "";
    //String datPeriodoContabilInicio = "";
    //String datPeriodoContabilFim    = "";
    //.........................................

    strMascara = strMascara.trim();
    UCalamGeral  calamgeral  = new UCalamGeral();

    //---------------------------------------------------------
    intErro = confereMascara(strMascara);
    if(intErro > 0)
    {
      return intErro;
    }

     //----------------------- Acessando o Firebird ------------------------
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
              System.out.println("1. UParamVar alterarMascara conn igual null");
            }
            else
            {
              System.out.println("2. UParamVar alterarMascara conn NOT igual null");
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
         System.out.println("3. UParamVar alterarMascara conn diferente de null Var 7");
       }  //fim if..else
       //......................................................
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(4) SQL Exception... 6. Erro dos Bravos -- UParamVar alterarMascara");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

     strConsultaSQL = "UPDATE PARAMETROSVARIAVEIS "
        + "SET MASCARA = '"  + strMascara + "'";

     //System.out.println(strConsultaSQL);

     try 
     {
        Statement stm = conn.createStatement(); 
        int intUpdateCount = stm.executeUpdate(strConsultaSQL);
     }
     catch(SQLException ex) //Exception ex)  //
     {
        System.out.println("(2) SQL Exception... 7. Erro dos Bravos -- ParamVar alterarMascara");
        ex.printStackTrace();
     }

    return intErro;
  } //Fim alterarMascara
  //============== incluir Mascara =====================
  //--------------------- incluirMascara 1 -------------
  public int incluirMascara(Connection con)
  {
    int intErro = 0;
   //conn        = con;
    Connection conn = null;
    //------------------------------
    //.........................................
    //String strMascara               = ""; 
    //String lngUltimaConta           = "";
    //String intUltimoHistorico       = "";
    //String lngUltimaClave           = "";
    //String datPeriodoContabilInicio = "";
    //String datPeriodoContabilFim    = "";
    //.........................................

    //strMascara = strMascara.trim();

    UCalamGeral  calamgeral  = new UCalamGeral();

    //---------------------------------------------------------
    //intErro = confereMascara(strMascara);
    //if(intErro > 0)
    //{
    //  return intErro;
    //}

     //----------------------- Acessando o Firebird ------------------------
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
              System.out.println("1. UParamVar alterarMascara conn igual null");
            }
            else
            {
              System.out.println("2. UParamVar alterarMascara conn NOT igual null");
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
         System.out.println("3. UParamVar alterarMascara conn diferente de null Var 7");
       }  //fim if..else
       //......................................................
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(4) SQL Exception... 6. Erro dos Bravos -- UParamVar alterarMascara");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     String strDataDeHoje = calamgeral.obterDAtaDeHoje("."); //obterDAtaDeHoje(".");

         strConsultaSQL = "INSERT INTO PARAMETROSVARIAVEIS VALUES ("
           + "'Sem Mascara',"            //"MASCARA"	,
           + "0,"                        //"ULTIMACONTA,
           + "0,"                        //"ULTIMOHISTORICO",
           + "0,"                        //"ULTIMACLAVE",
           + "'" + strDataDeHoje + "',"  //"PERIODOCONTABILINICIO",
           + "'" + strDataDeHoje + "')"; //"PERIODOCONTABILFIM"
     try 
     {
        Statement stm = conn.createStatement(); 
        int intUpdateCount = stm.executeUpdate(strConsultaSQL);
     }
     catch(SQLException ex) //Exception ex)  //
     {
        System.out.println("(2) SQL Exception... 7. Erro dos Bravos -- ParamVar alterarMascara");
        ex.printStackTrace();
     }

    return intErro;
  } //Fim incluirMascara 1

  //--------------------- incluirMascara 2 -------------
  public int incluirMascara(Connection con, String strMascara)
  {
    int intErro = 0;
    //conn        = con;
    Connection conn = null;
    //------------------------------
    //.........................................
    //String strMascara               = ""; 
    //String lngUltimaConta           = "";
    //String intUltimoHistorico       = "";
    //String lngUltimaClave           = "";
    //String datPeriodoContabilInicio = "";
    //String datPeriodoContabilFim    = "";
    //.........................................

    strMascara = strMascara.trim();
    UCalamGeral  calamgeral  = new UCalamGeral();

    //---------------------------------------------------------
    intErro = confereMascara(strMascara);
    if(intErro > 0)
    {
      return intErro;
    }

     //----------------------- Acessando o Firebird ------------------------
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
              System.out.println("1. UParamVar alterarMascara conn igual null");
            }
            else
            {
              System.out.println("2. UParamVar alterarMascara conn NOT igual null");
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
         System.out.println("3. UParamVar alterarMascara conn diferente de null Var 7");
       }  //fim if..else
       //......................................................
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(4) SQL Exception... 6. Erro dos Bravos -- UParamVar alterarMascara");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     //strConsultaSQL = "UPDATE PARAMETROSVARIAVEIS "
     //   + "SET MASCARA = '"  + strMascara + "'";
     //System.out.println(strConsultaSQL);
 
     String strDataDeHoje = calamgeral.obterDAtaDeHoje(".");

         strConsultaSQL = "INSERT INTO PARAMETROSVARIAVEIS VALUES ("
           + "'Sem Mascara',"            //"MASCARA"	,
           + "0,"                        //"ULTIMACONTA,
           + "0,"                        //"ULTIMOHISTORICO",
           + "0,"                        //"ULTIMACLAVE",
           + "'" + strDataDeHoje + "',"  //"PERIODOCONTABILINICIO",
           + "'" + strDataDeHoje + "')"; //"PERIODOCONTABILFIM"

           //+ "'"  + strNomeEmpresa        + "',"
           //+ "'"  + strEndereco           + "',"
           //+ "'"  + strCEP                + "',"
           //+ "'"  + strCidade             + "',"
           //+ "'"  + strEstado             + "',"
           //+ "'"  + strCNPJ               + "',"
           //+ "'"  + strInscricaoEstadual  + "',"
           //+ "'"  + strInscricaoMunicipal + "',"
           //+ "'"  + strJuntaComercial     + "')";
     try 
     {
        Statement stm = conn.createStatement(); 
        int intUpdateCount = stm.executeUpdate(strConsultaSQL);
     }
     catch(SQLException ex) //Exception ex)  //
     {
        System.out.println("(2) SQL Exception... 7. Erro dos Bravos -- ParamVar alterarMascara");
        ex.printStackTrace();
     }

    return intErro;
  } //Fim incluirMascara 2


  //====================================================

  public int alterarDatasDoPeriodo(Connection con, String strDataInicial, String strDataFinal)
  {
    int intErro = 0;
    Connection conn = null;
    //------------------------------
    //.........................................
    //String strMascara               = ""; 
    //String lngUltimaConta           = "";
    //String intUltimoHistorico       = "";
    //String lngUltimaClave           = "";
    //String datPeriodoContabilInicio = "";
    //String datPeriodoContabilFim    = "";
    //.........................................

    UCalamGeral  calamgeral  = new UCalamGeral();

    strDataInicial = strDataInicial.trim();
    strDataInicial = calamgeral.ajeitarData(strDataInicial);
    intErro        = calamgeral.conferirFormatoDeData(strDataInicial);
    if(intErro > 0)
    {
      return intErro;
    }

    strDataFinal   = strDataFinal.trim();
    strDataFinal   = calamgeral.ajeitarData(strDataFinal);
    intErro        = calamgeral.conferirFormatoDeData(strDataFinal);
    if(intErro > 0)
    {
      return intErro;
    }
    //..........................................
    intErro = calamgeral.verificarSePrimeiraDataEposteriorAsegundaData(strDataInicial, strDataFinal);
    if(intErro > 0)
    {
      return intErro;
    }
    //..........................................
    //---------------------------------------------------------
    //conn = con;
    ativarConexaoFirebirdParamVar();

     strConsultaSQL = "UPDATE PARAMETROSVARIAVEIS "
        + "SET  PERIODOCONTABILINICIO = '"  + strDataInicial + "'"
        + " , PERIODOCONTABILFIM    = '"  + strDataFinal   + "'";

     //System.out.println(strConsultaSQL);

     try 
     {
        conn = con;//SelectApp.connect(); 
        Statement stm = conn.createStatement(); 
        int intUpdateCount = stm.executeUpdate(strConsultaSQL);
     }
     catch(SQLException ex) //Exception ex)  //
     {
        System.out.println("(2) SQL Exception... 7. Erro dos Bravos -- ParamVar alterarMascara");
        ex.printStackTrace();
     }

    return intErro;
  } //Fim alterarDatasDoPeriodo

  //=========================================================

  public void ativarConexaoFirebirdParamVar()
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
//            conn = SelectApp.connect();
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
         System.out.println("3. UParamVar conn diferente de null Var 9");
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

  //========================================================= 

  public int alterarDataFimDoPeriodo(Connection con, String strDataFinalAtual, String DataFinalNova)
  {
    int intErro = 0;

    //------------------------------
    //.........................................
    //String strMascara               = ""; 
    //String lngUltimaConta           = "";
    //String intUltimoHistorico       = "";
    //String lngUltimaClave           = "";
    //String datPeriodoContabilInicio = "";
    //String datPeriodoContabilFim    = "";
    //.........................................

    UCalamGeral  calamgeral  = new UCalamGeral();

    strDataFinalAtual = strDataFinalAtual.trim();
    strDataFinalAtual = calamgeral.ajeitarData(strDataFinalAtual);
    intErro           = calamgeral.conferirFormatoDeData(strDataFinalAtual);
    if(intErro > 0)
    {
      return intErro;
    }

    DataFinalNova   = DataFinalNova.trim();
    DataFinalNova   = calamgeral.ajeitarData(DataFinalNova);
    intErro         = calamgeral.conferirFormatoDeData(DataFinalNova);
    if(intErro > 0)
    {
      return intErro;
    }
    //..........................................
    intErro = calamgeral.verificarSePrimeiraDataEposteriorAsegundaData(strDataFinalAtual, DataFinalNova);
    if(intErro > 0)
    {
      return intErro;
    }
    //..........................................
    //---------------------------------------------------------
    //conn = con;
    Connection conn = null;
    ativarConexaoFirebirdParamVar();

     strConsultaSQL = "UPDATE PARAMETROSVARIAVEIS "
        + "SET  PERIODOCONTABILFIM = '"  + DataFinalNova + "'";

     //System.out.println(strConsultaSQL);

     try 
     {
        conn = con;//SelectApp.connect(); 
        Statement stm = conn.createStatement(); 
        int intUpdateCount = stm.executeUpdate(strConsultaSQL);
     }
     catch(SQLException ex) //Exception ex)  //
     {
        System.out.println("(2) SQL Exception... 7. Erro dos Bravos -- ParamVar alterarMascara");
        ex.printStackTrace();
     }

    return intErro;
  } //Fim alterarDataFimDoPeriodo
  //=================== bolVerificarSeDataEmPeriodo com con ===========================
  public boolean bolVerificarSeDataEmPeriodo(Connection con, String strDataAVerificar)
  {
    boolean bolEstaNoPeriodo       = false;
    boolean bolEstaNoPeriodoInicio = false;
    boolean bolEstaNoPeriodoFim    = false;

    Connection conn = con;
    
    String strDataInicial = "";
    String strDataFinal   = "";       

    UCalamGeral calamgeral = new UCalamGeral();
 
    strDataInicial = obterDataInicial(conn);
    strDataInicial = calamgeral.ajeitarData(strDataInicial);

    strDataFinal   =  obterDataFinal(conn);
    strDataFinal   =  calamgeral.ajeitarData(strDataFinal);
System.out.println("Inicial " + strDataFinal + " Final " + strDataFinal );
    int intErroI = 0;
///    intErroI = calamgeral.verificarSeDataEmOrdemCrescente( strDataInicial /*strDataMenor*/, strDataAVerificar /*strDataMaior*/) ;

    if(intErroI > 0) //calamgeral.verificarSeDataEmOrdemCrescente( strDataInicial /*strDataMenor*/, strDataAVerificar /*strDataMaior*/) > 0 )
    {
      bolEstaNoPeriodoInicio = false; 
    }
    else
    {
      bolEstaNoPeriodoInicio = true;
    }

    int intErroF = 0;
    ///intErroF = calamgeral.verificarSeDataEmOrdemCrescente( strDataAVerificar /*strDataMenor*/, strDataFinal /*strDataMaior*/);

    if( 
        intErroI == 0 && //bolEstaNoPeriodoInicio == true &&
        intErroF == 0 )  //bolEstaNoPeriodoFim    == false)
    {
      bolEstaNoPeriodo = true;
    }
    else
    {
      bolEstaNoPeriodo = false; 
    }
    return bolEstaNoPeriodo;
  } //Fim bolVerificarSeDataEmPeriodo com con
  //====================================================================
  // ======================= bolVerificarSeDataEmPeriodo com con 2 ==========================
  public boolean bolVerificarSeDataEmPeriodo(Connection con, String strDataAVerificar, String strDataInicio, String strDataFim)
  {
    boolean bolEstaNoPeriodo       = false;
    boolean bolEstaNoPeriodoInicio = false;
    boolean bolEstaNoPeriodoFim    = false;

    String strDataInicial = "";
    String strDataFinal   = "";       

    UCalamGeral calamgeral = new UCalamGeral();
 
    strDataInicial = strDataInicio.trim(); //obterDataInicial(conn);
    strDataInicial = calamgeral.ajeitarData(strDataInicial);

    strDataFinal   =  strDataFim.trim(); //obterDataFinal(conn);
    strDataFinal   =  calamgeral.ajeitarData(strDataFinal);

    int intErroI = 0;
    intErroI = calamgeral.verificarSeDataEmOrdemCrescente( strDataInicial /*strDataMenor*/, strDataAVerificar /*strDataMaior*/) ;

    if(intErroI > 0) //calamgeral.verificarSeDataEmOrdemCrescente( strDataInicial /*strDataMenor*/, strDataAVerificar /*strDataMaior*/) > 0 )
    {
      bolEstaNoPeriodoInicio = false; 
    }
    else
    {
      bolEstaNoPeriodoInicio = true;
    }

    int intErroF = 0;
    intErroF = calamgeral.verificarSeDataEmOrdemCrescente( strDataAVerificar /*strDataMenor*/, strDataFinal /*strDataMaior*/);

    if( 
        intErroI == 0 && //bolEstaNoPeriodoInicio == true &&
        intErroF == 0 )  //bolEstaNoPeriodoFim    == false)
    {
      bolEstaNoPeriodo = true;
    }
    else
    {
      bolEstaNoPeriodo = false; 
    }
    return bolEstaNoPeriodo;
  } //Fim bolVerificarSeDataEmPeriodo com con 2
  //======================================================
    // ======================= bolVerificarSeDataEmPeriodo sem con 2 ==========================
  public boolean bolVerificarSeDataEmPeriodo(String strDataAVerificar, String strDataInicio, String strDataFim)
  {
    boolean bolEstaNoPeriodo       = false;
    boolean bolEstaNoPeriodoInicio = false;
    boolean bolEstaNoPeriodoFim    = false;

    String strDataInicial = "";
    String strDataFinal   = "";       

    UCalamGeral calamgeral = new UCalamGeral();
 
    strDataInicial = strDataInicio.trim(); //obterDataInicial(conn);
    strDataInicial = calamgeral.ajeitarData(strDataInicial);

    strDataFinal   =  strDataFim.trim(); //obterDataFinal(conn);
    strDataFinal   =  calamgeral.ajeitarData(strDataFinal);

    int intErroI = 0;
    intErroI = calamgeral.verificarSeDataEmOrdemCrescente( strDataInicial /*strDataMenor*/, strDataAVerificar /*strDataMaior*/) ;

    if(intErroI > 0) //calamgeral.verificarSeDataEmOrdemCrescente( strDataInicial /*strDataMenor*/, strDataAVerificar /*strDataMaior*/) > 0 )
    {
      bolEstaNoPeriodoInicio = false; 
    }
    else
    {
      bolEstaNoPeriodoInicio = true;
    }

    int intErroF = 0;
    intErroF = calamgeral.verificarSeDataEmOrdemCrescente( strDataAVerificar /*strDataMenor*/, strDataFinal /*strDataMaior*/);

    if( 
        intErroI == 0 && //bolEstaNoPeriodoInicio == true &&
        intErroF == 0 )  //bolEstaNoPeriodoFim    == false)
    {
      bolEstaNoPeriodo = true;
    }
    else
    {
      bolEstaNoPeriodo = false; 
    }
    return bolEstaNoPeriodo;
  } //Fim bolVerificarSeDataEmPeriodo sem con 2
  //======================================================

  
  //===================== obterTipoDeConta=================
 //---------------------------- Determinar Tipo de conta R/T/A ---------------
  public String determinarTipoDeConta(String strCodContabil) ////onnection con, String strCodContabil)
  {
//$$##

    String strCopiaMascara  = "";
    int    intPontosMascara = 0;
    int    intPontosCodigo  = 0;
    int    intI             = 0;
    String strChar          = "";
    String strRetorno       = "";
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

    //conn = con;
    //Connection conn = con; //null;
    //if(conn == null)
    //{
    //  ativarConexaoFirebirdParamVar();    
    //}

    strCodContabil = strCodContabil.trim();
    if(strCodContabil.trim().equals(""))
    {
       strRetorno = "#";
       return strRetorno;
    }
    strCopiaMascara = obterMascara(conn);

    for(intI = 0; intI < strCopiaMascara.length(); intI++)
    {
       strChar = strCopiaMascara.substring(intI,intI + 1);
       if(strChar.equals(".") == true)
       {
         intPontosMascara = intPontosMascara + 1;
       }
    }
    for(intI = 0; intI < strCodContabil.length(); intI++)
    {
       strChar = strCodContabil.substring(intI,intI + 1);
       if(strChar.equals(".") == true)
       {
         intPontosCodigo = intPontosCodigo + 1;
       }
    }
    if( intPontosCodigo == 0)
    {
      strRetorno = "R";
    }
    else
    {
      if( intPontosCodigo == intPontosMascara)
      {
        strRetorno = "A";
      }
      else
      {
        strRetorno = "T";
      }
    }
    return strRetorno;

  }//end;

  //Fim obterTipoDeConta
  //========================================================
  //Main method ---------------------------------------------
   // private Connection connect() {
        // SQLite connection string
      //  String url = "jdbc:sqlite:bd/calamus.s3db";
      //  Connection conn = null;
      //  try {
      //      conn = DriverManager.getConnection(url);
      //  } catch (SQLException e) {
      //      System.out.println(e.getMessage());
     //   }
     //   return conn;
    //}
  
  public static void main(String[] args) 
  {
    //-----------------------------------------
    //if(args.length > 0) //== 1)
    //{
      //System.out.println("Otto Fuchshuber\nJavaCalamus\nUParamVar.java 30/08/2004");
    //  System.out.println("\nOtto Fuchshuber\nJavaCalamus\n" + etiqueta);
     // return;
    //}
    //-----------------------------------------
    //InsertApp app = new InsertApp();
    //Connection conn =null;
    //try
   //{
   //     conn = SelectApp.connect();
   //}
   //catch(Exception ex)
   //{
   //  ex.printStackTrace();
   //}	
    //-----------------------------------------

    //String strEntrada    = "";
    //String strDataSaida      = "";
    //String strMensagemDeErro = "";
    //int intResultado      = 0;
    //String strCentralizar = "";
    //String strInteiro     = "";
    //boolean bolaVerdadeiroFalso = false;
    //int intCodigoDeErro = 0;

    //String strDataInicial = "";
    //String strDataFinal   = "";

    //String strTeste = "1.1.1";
    //String strMasc  = "R.T.T.AAA"; //"R.T.T.TT.AAA";

    //Connection conn = null;
   

     // UCalamGeral calamgeral = new UCalamGeral();
      //UParamVar paramvar = new UParamVar();
      //paramvar.esvaziarTabelaParametrosVariaveis(con); //importarParametrosVariaveis(con); 
      //System.out.println(paramvar.obterDataInicial(conn));
      //System.out.println(paramvar.contarLinhasTabelaParamVar()); ////conn));
      
      //intCodigoDeErro = paramvar.batimentoContraMascara(strTeste,strMasc);
      //intCodigoDeErro = paramvar.batimentoParcialContraMascara(strTeste,strMasc);
      //if(intCodigoDeErro > 0)
      //{
      //  System.out.println(calamgeral.textoDeErro(intCodigoDeErro));
      //}

      //intCodigoDeErro = paramvar.exportarParametrosVariaveis(con); 

      //intCodigoDeErro = paramvar.verificacaoBasicaDaMascara("R.T.TT.AAA");

      //intCodigoDeErro = paramvar.confereMascara(strMasc);
      //if(intCodigoDeErro > 0)
      //{
      //  strMensagemDeErro = calamgeral.textoDeErro(intCodigoDeErro); 
      //}
      //else
      //{
      //  strMensagemDeErro = " 0. Sem erro basico";
      //}

      //intResultado = paramvar.alterarMascara("R.T.T.TT.AAA"); //"R.T.TT.AAA"); //  .obterDataFinal(con);

      //strDataInicial = "31/12/2002";
      //strDataFinal   = "31/01/2003";

      //intResultado = paramvar.alterarDataFimDoPeriodo( con,strDataInicial, strDataFinal);

      //if(paramvar.bolVerificarSeDataEmPeriodo(conn, "2020-05-20") == true)
      //if(paramvar.bolVerificarSeDataEmPeriodo(con, "15.05.2000", "31.12.1999", "31.12.2000") == true)
     // {
        //System.out.println("A data esta dentro do periodo");
     //}
    //  else
      //{
  //      System.out.println(" >>> A data NAO esta dentro do periodo <<<");
   //   }

      // paramvar.obterDataInicial(conn);
   
      //System.out.println(strTeste + "," + strMasc); 
      //System.out.println("Data Final: " + strMensagemDeErro);  //ParamVar.verificacaoBasicaDaMascara(strEntrada) );   //strDataSaida); //bolaVerdadeiroFalso);
      //System.out.println("Alterar Data Final: " + calamgeral.textoDeErro(intResultado));
      //String strCodContabil = "";
      //strMensagemDeErro = paramvar.determinarTipoDeConta(con, strCodContabil);
      //System.out.println("Codigo contabil: " + strCodContabil + " Tipo de conta: " + strMensagemDeErro); 

      //long lngContagem = 0; 
      //lngContagem = paramvar.contarLinhasTabelaParamVar(conn);
      //System.out.println(lngContagem);

  }




} // fim da classe UParamVar


//##########################################################################

//============================ Codigo Object Pascal ========================
/*
unit UParamVar;  //18/09/2003

interface
type
 TParamVar = Class
 private
   FansMascara:               AnsiString; //Char(20)
   FintUltimaConta:           Integer;    //Integer
   FintUltimoHistorico:       Integer;    //SmallInt
   FintUltimaClave:           Integer;    //Integer
   FansPeriodoContabilInicio: AnsiString; //Date
   FansPeriodoContabilFim:    AnsiString; //Date

 protected
   //
 public
   constructor Create;
   //----------------------------------------------------------------
   property ansMascara:               AnsiString read  FansMascara               write FansMascara;
   property intUltimaConta:           Integer    read  FintUltimaConta           write FintUltimaConta;
   property intUltimoHistorico:       Integer    read  FintUltimoHistorico       write FintUltimoHistorico;
   property intUltimaClave:           Integer    read  FintUltimaClave           write FintUltimaClave;
   property ansPeriodoContabilInicio: AnsiString read  FansPeriodoContabilInicio write FansPeriodoContabilInicio;
   property ansPeriodoContabilFim:    AnsiString read  FansPeriodoContabilFim    write FansPeriodoContabilFim;

   //----------------------------------------------------------------

   procedure PovoarCampos;
   //procedure MoverInicioTabela;
   //procedure MoverRegistroSeguinte;
   //procedure MoverRegistroAnterior;
   //procedure MoverFimTabela;

   function ContagemDeRegistros: Integer;
   function VerSeTabelaVazia: Boolean;
   function ConfereMascara(strCodClassif: AnsiString): Integer;
   function BatimentoContraMascara(strCodClassif: AnsiString): Integer;
   function ConferirTipoDeConta(strCodClassif: AnsiString; strTipoDeConta: AnsiString): Integer; //R|T|A
   function TextoDeErro(intCodErro: Integer):  AnsiString;
   function DataDentroDoPeridoContabil(ansData: AnsiString): Integer;
   function DataInicialMenorQueDataFinal(ansDataInicial: AnsiString; ansDataFinal: AnsiString): Integer;
   function DataInicialManorQueDataFinalNoPriodoContabil : Integer;
   function VerificacaoBasicaDaMascara(ansiMascara: AnsiString): Integer;
   function DeterminarTipoDeConta(ansiCodContabil: AnsiString): AnsiString;

   function InformarPeriodoContabilInicio: AnsiString;
   function InformarPariodocontabilFim:    AnsiString;
   function ExportarParametrosVariaveis:   Integer;

   //-----------------------------------------------------------------

 protected
 published
 end;

//================================== Implementacao =============================
implementation
uses {DataModule1BasicoCLX} DB,SysUtils, DataModule1BasicoCLX;


{ TParamVar }

//----------------------------- Batimento Contra Mascara -----------------------
function TParamVar.BatimentoContraMascara( strCodClassif: AnsiString): Integer;
  { Verificar se a estrutura coincide com a estrutura da mascara }
var
  iCaractere:           Integer;
  intComprimento:       Integer;
  strCaractereAtual:    AnsiString;
  strMaskara:           AnsiString;
  strUltimoCaractere:   AnsiString;
  intContaPontos:       Integer;
  intPosicaoPonto:      Integer;
  intContaDigitos:      Integer;
  intVerificacaoBasica: Integer;

label
  tamanhocorreto;


begin
  PovoarCampos;
  BatimentoContraMascara := 0;
  intComprimento := Length(Trim(strCodClassif));

  intVerificacaoBasica := VerificacaoBasicaDaMascara(strCodClassif);

  if (intVerificacaoBasica <> 0) then
  begin
    BatimentoContraMascara := intVerificacaoBasica;
    exit
  end;

  {Verificar se strCodClassif � mais comprido que a m�scara}
  if (intComprimento > Length(Trim(ansMascara)) ) then
  begin
    BatimentoContraMascara := 12;
    Exit
  end;

  {verificar se strCodClassif adere � estrutura da m�scara}
  For iCaractere := 1 to intComprimento do
  begin
    strCaractereAtual  := Copy(Trim(strCodClassif),iCaractere,1);
    strMaskara         := Copy(Trim(ansMascara),iCaractere,1);
    strUltimoCaractere := strMaskara;

     If (strCaractereAtual = '.') And (strMaskara <> '.') Then
     begin
       BatimentoContraMascara := 12;
       Exit
     End;
  end;

  {verificar se a parte de strCodClassif ap�s o ultimo ponto tem o tamanho de acordo com a mascara}
  {determinar o grau}
  intContaPontos  := 0;
  intPosicaoPonto := 0;

  For iCaractere := 1 to intComprimento do
  begin
    if (strCodClassif[iCaractere] = '.') then
    begin
      intContaPontos  := intContaPontos + 1;
      intPosicaoPonto := iCaractere
    end
  end;

  {determinar na mascara o tamanho do campo numerico apos o ultimo ponto de grau valido}
  intContaDigitos := 0;
  For iCaractere := intPosicaoPonto + 1 to Length(Trim(ansMascara)) do
  begin
    if (Trim(ansMascara)[iCaractere] = '.') then
    begin
      goto tamanhoCorreto
    end
    else
    begin
      intContaDigitos := intContaDigitos + 1;
    end
  end;
  tamanhoCorreto:

  {determinar se o campo numerico est� no tamanho correto}
  if ((intPosicaoPonto + intContaDigitos) <> intComprimento ) then
  begin
    //'12. O Codigo Contabil n�o est� em conformidade com a mascara';
    BatimentoContraMascara := 12;
    Exit
  end;

  {Verificar se strCodClassif � composto apenas de digitos de 0 a 9 e o ponto}
  For iCaractere := 1 to intComprimento do
  begin
    if (strCodClassif[iCaractere] = '.') or
       (strCodClassif[iCaractere] = '0') or
       (strCodClassif[iCaractere] = '1') or
       (strCodClassif[iCaractere] = '2') or
       (strCodClassif[iCaractere] = '3') or
       (strCodClassif[iCaractere] = '4') or
       (strCodClassif[iCaractere] = '5') or
       (strCodClassif[iCaractere] = '6') or
       (strCodClassif[iCaractere] = '7') or
       (strCodClassif[iCaractere] = '8') or
       (strCodClassif[iCaractere] = '9') then
    else
    begin
       //' 7. Apenas digitos de 1 a 9 e Pontos sao permitidos no codigo contabil'
       BatimentoContraMascara := 7
    end
  end

end;

//------------------------------ Confere Mascara -------------------------------
function TParamVar.ConfereMascara(strCodClassif: AnsiString): Integer;
var
  intVerificacaoBasica: Integer;
  strCaractere:         AnsiString;
  intStatus:            Integer   ;
  strFimOk:             AnsiString;
  iContador:            Integer;
  intComprimento:       Integer;
  strMascara:           AnsiString;
  intErro:              Integer;

label
  Continua,
  Continua2;

begin
  ConfereMascara := 0;
  intErro  := 0;
  
  intVerificacaoBasica := VerificacaoBasicaDaMascara(strCodClassif);

  if (intVerificacaoBasica <> 0) then
  begin
    ConfereMascara := intVerificacaoBasica;
    exit
  end;
  //-------------------------------------------------------
  intComprimento := Length(Trim(strCodClassif));
  strMascara     := Trim(strCodClassif);

  For iContador := 1 To intComprimento do
  begin
     strCaractere := Copy(strMascara, iContador, 1);

     If strCaractere = 'R' Then
       GoTo Continua;
     If strCaractere = 'r' Then
       GoTo Continua;
     If strCaractere = 'T' Then
       GoTo Continua;
     If strCaractere = 't' Then
       GoTo Continua;
     If strCaractere = 'A' Then
       GoTo Continua;
     If strCaractere = 'a' Then
       GoTo Continua;
     If strCaractere = '.' Then
       GoTo Continua;
     {6. Apenas letras  R(Raiz), T (Titulo), A (Analitica) e Pontos sao permitidos na Mascara}
     ConfereMascara := 6;
     Exit;
Continua:
   end;
  //------------------------------------------------------------------
  //'---------------------- scanning ------------------------
  intStatus := 0;
  //Dim strFimOk As String
  strFimOk  := 'N';

  For iContador := 1 To intComprimento do
  begin
     strCaractere := Copy(strMascara, iContador, 1);
  //'....................................
      //Select Case intStatus
      case intStatus of
      0:
              If (strCaractere = 'R') Or (strCaractere = 'r') Then
                 intStatus := 1
              Else
              begin
                 //MsgBox " 9. O primeiro caractere tem que ser R"
                 intErro := 9;
                 strFimOk := 'N';
                 goto Continua2
              End;

      1:
              If strCaractere = '.' Then
                 intStatus := 2
              Else
              begin
                 //10. O segundo caractere tem que ser um ponto
                 intErro := 10;
                 strFimOk := 'N';
                 GoTo Continua2
              End;
      2:
              If (strCaractere = 'T') Or (strCaractere = 't') Then
                 intStatus := 3
              Else
              begin
                 strFimOk := 'N';
                 GoTo Continua2
              End;
      3:
          begin
              If (strCaractere = 'T') Or (strCaractere = 't') Then
              begin
                 intStatus := 3
              End;

              If (strCaractere = '.') Then
              begin
                 intStatus := 4
              End;

              If (strCaractere <> 'T') And (strCaractere <> 't') And (strCaractere <> '.') Then
              begin
                 //8. Aqui, ou o caractere T ou o ponto
                 intErro := 8;
                 strFimOk := 'N';
                 GoTo Continua2
              End
          end;
      4:
          begin
              If(strCaractere = 'T') Or (strCaractere = 't') Then
              begin
                  intStatus := 3;
              End;

              If (strCaractere = 'A') Or (strCaractere = 'a') Then
              begin
                 intStatus := 5;
                 strFimOk  := 'S'
              End;
              If (strCaractere = '.') Then
              begin
                 intStatus := 3
              End;

              If (strCaractere <> 'T') And (strCaractere <> 't') And (strCaractere <> 'A')
                                       And (strCaractere <> 'a') And (strCaractere <> '.') Then
              begin
                 //MsgBox "10. 4 O que eh? (" & strCaractere & ") "
                 //MsgBox "11. Apenas os caracteres A, T ou ponto sao permitidos"
                 // 6. Apenas letras  R(Raiz), T (Titulo), A (Analitica) e Pontos sao permitidos na Mascara  ou no tipo de conta
                 intErro := 6;
                 strFimOk := 'N';
                 GoTo Continua2
              End
          end;
      5:
          begin
              If (strCaractere = 'A') Or (strCaractere = 'a') Then
              begin
                 //'MsgBox "5 ### E A: (" & strCaractere & ") "
                 intStatus := 5;
                 strFimOk  := 'S'
              End;
              If (strCaractere <> 'A') And (strCaractere <> 'a') Then
              begin
                 //MsgBox "12. Nao foi encontrado caractere A ou o fim da Mascara"
                 //18. Nao foi encontrado caractere A ou o fim da Mascara
                 intErro  := 18;
                 strFimOk := 'N';
                 GoTo Continua2
              End
          end;
    End; // case Select
  //'....................................
  //Next iContador
  end; //for

Continua2:

  If (strFimOk = 'S') Then
  begin
     //MsgBox " 0. Mascara Correta"
     intErro  := 0;
     //Operacao := 'S'
  end
  Else
  begin
     //MsgBox "13. H� erros na Mascara"
     ConfereMascara := intErro  
     //Operacao := 'N'
  End;

  //'--------------- Fim Verifica Mascara ----------------------
  //------------------------------------------------------------------


end;
//------------------------------ Conferir Tipo de Conta ------------------------
function TParamVar.ConferirTipoDeConta(strCodClassif, strTipoDeConta: AnsiString): Integer;
var
  intBatimento:   Integer;

begin
   if (Trim(strCodClassif) = '') then
   begin
     { 17. Campos em branco n�o s�o permitidos}
     ConferirTipoDeConta := 17;
     exit
   end;

   if (Trim(strTipoDeConta) = '') then
   begin
     { 17. Campos em branco n�o s�o permitidos}
     ConferirTipoDeConta := 17;
     exit
   end;

   if (Trim(strTipoDeConta[1]) = 'R') or
      (Trim(strTipoDeConta[1]) = 'T') or
      (Trim(strTipoDeConta[1]) = 'A') then
   else
   Begin
     { 6. Apenas as letras  R(Raiz), T (Titulo), A (Analitica) e Pontos sao permitidos na Mascara  ou no tipo de conta}
     ConferirTipoDeConta := 6;
     exit
   end;

   ConferirTipoDeConta := 0;
   intBatimento := BatimentoContraMascara(  strCodClassif);
   if (intBatimento <> 0) then
   begin
     {12. O Codigo Contabil n�o est� em conformidade com a mascara}
     ConferirTipoDeConta := intBatimento;
     exit;
   end;
   if (Trim(strTipoDeConta[1]) <> Trim(ansMascara[Length(Trim(strCodClassif))])) then
   begin
     {11. O Tipo do Codigo Contabil n�o corresponde ao Tipo da Mascara}
     ConferirTipoDeConta := 11;
     exit
   end;
end;
//----------------------------------- Contagem de Registros -------------------
function TParamVar.ContagemDeRegistros: Integer;
begin
  ContagemDeRegistros := DataModule1Basico.ClientDataSetParamVar.RecordCount;
end;

//----------------------------------- Create -----------------------------------
constructor TParamVar.Create;
begin
  //
end;

//-------------------------- Dentro Do Periodo Contabil ------------------------
function TParamVar.DataDentroDoPeridoContabil( ansData: AnsiString): Integer;
var
  ADate: TDateTime;

begin
  PovoarCampos;
  DataDentroDoPeridoContabil := 0;
  try
     ADate := StrToDate(Trim(ansData));
     if(ADate >= DataModule1Basico.ClientDataSetParamVar.FieldByName('PeriodoContabilInicio').AsDateTime) and
       (ADate <= DataModule1Basico.ClientDataSetParamVar.FieldByName('PeriodoContabilFim').AsDateTime) then
     else
     begin
       {14. Data fora do per�odo cont�bil vigente}
       DataDentroDoPeridoContabil := 14;
       exit
     end;

  except
    on  EConvertError  do
    begin
     {13. Erro na digita��o da data. Use dd/mm/aaaa (exemplo: 01/01/2000)}
     DataDentroDoPeridoContabil := 13;
     exit
    end
  end;

end;


//----------- DataInicial Menor que Data Final no PeriodoContabil --------------
function TParamVar.DataInicialManorQueDataFinalNoPriodoContabil: Integer;
begin
   DataInicialManorQueDataFinalNoPriodoContabil := 0;

   if(DataModule1Basico.ClientDataSetParamVar.FieldByName('PeriodoContabilInicio').AsDateTime >
      DataModule1Basico.ClientDataSetParamVar.FieldByName('PeriodoContabilFim').AsDateTime) then
   begin
     {15. Data Inicial do Periodo Cont�bil maior que a Data Final do Periodo Cont�bil}
     DataInicialManorQueDataFinalNoPriodoContabil := 15;
     exit
   end
end;

//----------------------------- DataInicial menor que data Final ---------------
function TParamVar.DataInicialMenorQueDataFinal(ansDataInicial, ansDataFinal: AnsiString): Integer;
var
  ADataInicial: TDateTime;
  ADataFinal:   TDateTime;

begin
  DataInicialMenorQueDataFinal := 0;
  //............................. Data Inicial ..........................
  try
     ADataInicial := StrToDate(Trim(ansDataInicial));
  except
    on  EConvertError  do
    begin
     {13. Erro na digita��o da data. Use dd/mm/aaaa (exemplo: 01/01/2000)}
     DataInicialMenorQueDataFinal := 13;
     exit
    end
  end;
  //............................ data final ................................
  try
     ADataFinal := StrToDate(Trim(ansDataFinal));
  except
    on  EConvertError  do
    begin
     {13. Erro na digita��o da data. Use dd/mm/aaaa (exemplo: 01/01/2000)}
     DataInicialMenorQueDataFinal := 13;
     exit
    end
  end;
  //.......................... compara��o ...............................
  if (ADataInicial > ADataFinal) then
  begin
    { 16. Data Inicial maior que Data Final}
    DataInicialMenorQueDataFinal := 16;
    exit
  end

end;

//---------------------------- Determinar Tipo de conta R/T/A ---------------
function TParamVar.DeterminarTipoDeConta(
  ansiCodContabil: AnsiString): AnsiString;
var
   ansCopiaMascara:  AnsiString;
   intPontosMascara: Integer;
   intPontosCodigo:  Integer;
   intI:             Integer;
   ansChar:          AnsiString;

begin
   ansCopiaMascara  := '';
   intPontosMascara := 0;
   intPontosCodigo  := 0;
   intI             := 0;
   ansChar          := '';

   ansiCodContabil := Trim(ansiCodContabil);

   PovoarCampos;
   ansCopiaMascara := Trim(ansMascara);

   for intI := 1 to Length(ansCopiaMascara) do
   begin
      ansChar := Copy(ansCopiaMascara,intI,1);
      if ansChar = '.' then
        intPontosMascara := intPontosMascara + 1;
   end;

   for intI := 1 to Length(ansiCodContabil) do
   begin
      ansChar := Copy(ansiCodContabil,intI,1);
      if ansChar = '.' then
        intPontosCodigo := intPontosCodigo + 1;
   end;
   if intPontosCodigo = 0 then
     DeterminarTipoDeConta := 'R'
   else
     if intPontosCodigo = intPontosMascara then
       DeterminarTipoDeConta := 'A'
     else
       DeterminarTipoDeConta := 'T'

end;

function TParamVar.ExportarParametrosVariaveis: Integer;
var
   intContagemDeCampos: Integer;
   intI:                Integer;
   ansArquivExport:     AnsiString;
   ArquivoTexto:        TextFile;

begin
   ExportarParametrosVariaveis := 0;
   ansArquivExport := '';
   AssignFile(ArquivoTexto,'ParamVar.txt');
   Rewrite(ArquivoTexto);
   //...................................
   DataModule1Basico.SQLDataSetParamVar.Active := false;
   DataModule1Basico.SQLDataSetParamVar.CommandText := 'Select * From ParametrosVariaveis';
   DataModule1Basico.SQLDataSetParamVar.Active := true;

   DataModule1Basico.ClientDataSetParamVar.Active := false;
   DataModule1Basico.ClientDataSetParamVar.Active := true;

   if DataModule1Basico.ClientDataSetParamVar.RecordCount < 1 then
   begin
      //ShowMessage('701 A Tabela ParametrosVariaveis est� vazia');
      ExportarParametrosVariaveis := 701; // '701 A Tabela ParametrosVariaveis est� vazia'
      CloseFile(ArquivoTexto);
      Exit;
   end;

   intContagemDeCampos := DataModule1Basico.ClientDataSetParamVar.FieldCount;

   DataModule1Basico.ClientDataSetParamVar.First;

   //-------------------------------------------------------
   ansArquivExport := '"';
   for intI := 0 to intContagemDeCampos - 1 do
   begin
      if DataModule1Basico.ClientDataSetParamVar.Fields[intI].IsNull = true then
       begin
          ansArquivExport := ansArquivExport + ' ';
       end
       else
       begin
          ansArquivExport := ansArquivExport + Trim(DataModule1Basico.ClientDataSetParamVar.Fields[intI].AsString);// + '^';
       end;
       if intI < (intContagemDeCampos - 1) then //4 then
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
     CloseFile(ArquivoTexto);

end;

function TParamVar.InformarPariodocontabilFim: AnsiString;
begin

end;

function TParamVar.InformarPeriodoContabilInicio: AnsiString;
begin

end;

//----------------------------------- Povoar Campos ----------------------------
procedure TParamVar.PovoarCampos;
begin
  ansMascara                := DataModule1Basico.ClientDataSetParamVar.FieldByName('Mascara').AsString;
  intUltimaConta            := DataModule1Basico.ClientDataSetParamVar.FieldByName('UltimaConta').AsInteger;
  intUltimoHistorico        := DataModule1Basico.ClientDataSetParamVar.FieldByName('UltimoHistorico').AsInteger;
  intUltimaClave            := DataModule1Basico.ClientDataSetParamVar.FieldByName('UltimaClave').AsInteger;
  ansPeriodoContabilInicio  := DataModule1Basico.ClientDataSetParamVar.FieldByName('PeriodoContabilInicio').AsString;
  ansPeriodoContabilFim     := DataModule1Basico.ClientDataSetParamVar.FieldByName('PeriodoContabilFim').AsString;
end;

//------------------------------- TextoDeErro ----------------------------------
function TParamVar.TextoDeErro(intCodErro: Integer): AnsiString;
begin
   case intCodErro of
      0:  TextoDeErro := ' 0. Sem erro';
      1:  TextoDeErro := ' 1. A mascara, ou o codigo contabil, nao pode come�ar com um ponto';
      2:  TextoDeErro := ' 2. A mascara, ou o codigo contabil, nao pode terminar com um ponto';
      3:  TextoDeErro := ' 3. O comprimento da Mascara, ou o codigo contabil, nao pode ser maior que 20 caracteres';
      4:  TextoDeErro := ' 4. A Mascara, ou o codigo contabil, tem que ter, no minimo, um caractere';
      5:  TextoDeErro := ' 5. Nao pode haver dois pontos consecutivos';
      6:  TextoDeErro := ' 6. Apenas as letras  R(Raiz), T (Titulo), A (Analitica) s�o permitidos na Mascara  ou no Tipo de Conta';
      7:  TextoDeErro := ' 7. Apenas digitos de 1 a 9 e Pontos sao permitidos no codigo contabil';
      8:  TextoDeErro := ' 8. Aqui, ou o caractere T ou o ponto';
      9:  TextoDeErro := ' 9. O primeiro caractere tem que ser R';
     10:  TextoDeErro := '10. O segundo caractere tem que ser um ponto';
     11:  TextoDeErro := '11. O Tipo do Codigo Contabil n�o corresponde ao Tipo da Mascara';
     12:  TextoDeErro := '12. O Codigo Contabil n�o est� em conformidade com a mascara';
     13:  TextoDeErro := '13. Erro na digita��o da data. Use dd/mm/aaaa (exemplo: 01/01/2000)';
     14:  TextoDeErro := '14. Data fora do per�odo cont�bil vigente';
     15:  TextoDeErro := '15. Data Inicial do Periodo Cont�bil maior que a Data Final do Periodo Cont�bil';
     16:  TextoDeErro := '16. Data Inicial maior que Data Final';
     17:  TextoDeErro := '17. Campos em branco n�o s�o permitidos';
     18:  TextoDeErro := '18. Nao foi encontrado caractere A ou o fim da Mascara';

     81:  TextoDeErro := '81. Teste 1';
     82:  TextoDeErro := '82. Teste 2';
     83:  TextoDeErro := '83. Teste 3';
     84:  TextoDeErro := '84. Teste 4';
     85:  TextoDeErro := '85. Teste 5';
     86:  TextoDeErro := '86. Teste 6';

     99:  TextoDeErro := '99. H� erros na Mascara';
   else
     TextoDeErro := 'Erro com c�digo n�o identificado';
   end;

end;

//---------------------------- VerificacaoBasicaDaMascara ----------------------
function TParamVar.VerificacaoBasicaDaMascara( ansiMascara: AnsiString): Integer;
var
  iCaractere:         Integer;
  intComprimento:     Integer;
  strCaractereAtual:  AnsiString;
  strMaskara:         AnsiString;
  strUltimoCaractere: AnsiString;
  intContaPontos:     Integer;
  intPosicaoPonto:    Integer;
  intContaDigitos:    Integer;

label
  tamanhocorreto;

begin
  VerificacaoBasicaDaMascara := 0;
  intComprimento := Length(Trim(ansiMascara));

  {Verificar se ansiMascara tem comprimento zero}
  if (intComprimento = 0) then
    begin
    //' 4. A Mascara, ou o codigo contabil, tem que ter, no minimo, um caractere';
    VerificacaoBasicaDaMascara := 4;
    Exit
  end;

  {verificar se ansiMascara tem mais de 20 caracteres}
  if (intComprimento > 20) then
    begin
    //' 3. O comprimento da Mascara, ou o codigo contabil, nao pode ser maior que 20 caracteres'
    VerificacaoBasicaDaMascara := 3;
    Exit
  end;

  {Verificar se ansiMascara come�a com ponto}
  if (copy(Trim(ansiMascara),1,1) = '.') then
  begin
    //' 1. A mascara, ou o codigo contabil, nao pode come�ar com um ponto'
    VerificacaoBasicaDaMascara := 1;
    Exit
  end;

  {Verificar se ansiMascara tem dois pontos consecutivos}
  For iCaractere := 1 to intComprimento - 1 do
  begin
    if (ansiMascara[iCaractere]     = '.') and
       (ansiMascara[iCaractere + 1] = '.') then
    begin
       //5. Nao pode haver dois pontos consecutivos'
       VerificacaoBasicaDaMascara := 5;
       Exit
     End;
  end;

  {verificar se ansiMascara termina com ponto}
  if (copy(Trim(ansiMascara),intComprimento,1) = '.') then
  begin
    //' 2. A mascara, ou o codigo contabil, nao pode terminar com um ponto'
    VerificacaoBasicaDaMascara := 2;
    Exit
  end;


end;

//----------------------------- VerSeTabelaVazia -------------------------------
function TParamVar.VerSeTabelaVazia: Boolean;
begin
   if DataModule1Basico.ClientDataSetParamVar.Bof = true and
      DataModule1Basico.ClientDataSetParamVar.Eof = true then
   begin
      VerSeTabelaVazia := true;
   end
   else
   begin
      VerSeTabelaVazia := false;
   end;
end;

end.
*/