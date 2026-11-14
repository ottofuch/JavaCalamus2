package javacalamusteste;

//UParamFix 04-02-2006

import java.text.*;
import java.util.*;
import java.util.Date;

import java.io.*;
import java.sql.*;



/*

    public void   ativarConexaoFirebird() //Connection con)
    public int    exportarParametrosFixos(Connection con)
    public long   contarLinhasTabelaParamFix(Connection conn) 
    public int    importarParametrosFixos(Connection con)
    public int    esvaziarTabelaParametrosFixos(Connection con)
    public String obterConteudoCamposDaEmpresa(Connection con)
    public String obterNomeDaEmpresa(Connection con)
    public int  alterarRegistroEmParamFix(Connection con,
           String strNomeEmpresa       ,
           String strEndereco          ,
           String strCep               ,
           String strCidade            ,
           String strEstado            ,
           String strCNPJ              ,
           String strInscricaoEstadual ,
           String strInscricaoMunicipal,
           String strJuntaComercial    )

    public  int    incluirRegistroLancamentos(Connection con,
           String strNomeEmpresa       ,
           String strEndereco          ,
           String strCep               ,
           String strCidade            ,
           String strEstado            ,
           String strCNPJ              ,
           String strInscricaoEstadual ,
           String strInscricaoMunicipal,
           String strJuntaComercial    )


   ExcluirRegistro
   IncluirRegistroNovo
   PovoarCampos
*/

public class UParamFix 
{

  static String etiqueta = "UParamFix.java 04-02-2006";
  Connection conn = null;
  String strConsultaSQL = "";

   //.........................................
   private String strNomeEmpresa;        //Char(40)
   private String strEndereco;           //Char(40)
   private String strCEP;                //Char(20)
   private String strCidade;             //Char(20)
   private String strEstado;             //Char(2)
   private String strCNPJ;               //Char(20)
   private String strInscricaoEstadual;  //Char(20)
   private String strInscricaoMunicipal; //Char(20)
   private String strJuntaComercial;     //Char(30)
   //.........................................


  public int exportarParametrosFixos(Connection con)
  {

     int    intContagemDeCampos = 0; 
     int    intI                = 0; 
     String ansArquivExport     = "";
     String strLinhaExportar    = "";
     int intCaractereExportar   = 0;
     int intErro                = 0;
     FileOutputStream fout;

     int intExportar = 0;
     ansArquivExport = "";

     strConsultaSQL = "Select * From ParametrosFixos";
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
       fout = new FileOutputStream("ParamFix.txt");
     }
     catch(FileNotFoundException e)
     {
       //61 Erro ao abrir arquivo de saida ParamFix.txt";  
       intErro = 61;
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
            //ConectarFirebird fireBird  = new ConectarFirebird();
            //conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. retrieve*LTD.retrieveDataPCLTD conec igual null");
            }
            else
            {
              System.out.println("1. retrieve*LTD conec NOT igual null");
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
       String strDataJavaInicio = "";
       String strDataJavaFim    = "";
       String strDataWinInicio  = "";
       String strDataWinFim     = "";
       //......................................................
       UCalamGeral calamgeral = new UCalamGeral();
       
       if(contarLinhasTabelaParamFix(conn) < 1)
       {
         //"60. A Tabela ParametrosFixos est� vazia"
         intErro = 60;
         return intErro;
       }

       //  strNomeEmpresa
       //  strEndereco
       //  strCEP
       //  strCidade
       //  strEstado
       //  strCNPJ
       //  strInscricaoEstadual
       //  strInscricaoMunicipal
       //  strJuntaComercial

       Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
       while (rs.next())
       {

         strNomeEmpresa        = rs.getString("NOMEEMPRESA"); 
         strEndereco           = rs.getString("ENDERECO");
         strCEP                = rs.getString("CEP");
         strCidade             = rs.getString("CIDADE");
         strEstado             = rs.getString("ESTADO");
         strCNPJ               = rs.getString("CGC"); //CNPJ");
         strInscricaoEstadual  = rs.getString("INSCRICAOESTADUAL");
         strInscricaoMunicipal = rs.getString("INSCRICAOMUNICIPAL");
         strJuntaComercial     = rs.getString("JUNTACOMERCIAL");


         //strMascara               = rs.getString("MASCARA"); 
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

         strLinhaExportar = "\" " 
           + strNomeEmpresa.trim()        +  "^"
           + strEndereco.trim()           +  "^"
           + strCEP.trim()                +  "^"
           + strCidade.trim()             +  "^"
           + strEstado.trim()             +  "^"
           + strCNPJ.trim()               +  "^"
           + strInscricaoEstadual.trim()  +  "^"
           + strInscricaoMunicipal.trim() +  "^"
           + strJuntaComercial.trim()

           //+ strMascara.trim()        +  "^"
           //+ lngUltimaConta           +  "^"
           //+ intUltimoHistorico       +  "^"
           //+ lngUltimaClave           +  "^"
           //+ strDataWinInicio +  "^"
           //+ strDataWinFim //+  "^"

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
     //-------------------------------------------------------------------
     try
     {
       fout.close();
     }
     catch(Exception e)
     {
       System.out.println("erro ao fechar arquivo ParamFix.txt");
     }

     return (intErro);

  } //Fim ExportarParametrosVariaveis

  //=====================================================
   //------------------- contar linhas -------------
   public long contarLinhasTabelaParamFix(Connection con) 
   {
      String strConsultaSQL = "";
      strConsultaSQL = "Select count(*)as xontagem from parametrosfixos";
      
      	//-----------------------------------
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
      long lngContagem = 0;

      try  //Connection conn = con;
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
      //  )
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
				/* handle exception */
			}
		}
	}
      return lngContagem;

   } //Fim contarLinhasTabelaParamFix


  //====================================================
  //================== importarParametrosFixos =================

  public int importarParametrosFixos(Connection con)
  {
    int intErro     = 0; 
    String strLinha = "";
    //String strLinhaTokens = ""; 
    String strToken = "";
    int intI        = 0;
    StringTokenizer stTokenizer;

    int intContaTokens = 0;
    //------------------------------
    con = null;
    
        //-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
		//------------------------------------
		if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
		else{System.out.println("2. (:-)= Conrexao conn NOT null");}
		//----------------------------------------------------
    
    Connection conn = konn; //con;
            
    //.........................................
    String strNomeEmpresa        = "";
    String strEndereco           = "";
    String strCEP                = "";
    String strCidade             = "";
    String strEstado             = "";
    String strCNPJ               = "";
    String strInscricaoEstadual  = "";
    String strInscricaoMunicipal = "";
    String strJuntaComercial     = "";
    //.........................................

    UCalamGeral  calamgeral  = new UCalamGeral();

     //===================== Acessando o Firebird ==============================
     try
     {

       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
            //ConectarFirebird fireBird  = new ConectarFirebird();
            // conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. UParamFix importarParametrosFixos conn igual null");
            }
            else
            {
              System.out.println("2. UParamFix importarParametrosFixos conn NOT igual null");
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
         System.out.println("3. UParamFix importarParamFix conn diferente de null");
       }  //fim if..else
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
      InputStream fileIn = new FileInputStream("ParamFix.txt");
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
    // 1 String strNomeEmpresa        = "";
    // 2 String strEndereco           = "";
    // 3 String strCEP                = "";
    // 4 String strCidade             = "";
    // 5 String strEstado             = "";
    // 6 String strCNPJ               = "";
    // 7 String strInscricaoEstadual  = "";
    // 8 String strInscricaoMunicipal = "";
    // 9 String strJuntaComercial     = "";
   //.........................................

            switch(intContaTokens)
            {
              case  1:
               strNomeEmpresa        = strToken;
               break;
              case  2:
               strEndereco           = strToken;
               break;
              case  3:
               strCEP                = strToken;
               break;
              case  4:
               strCidade             = strToken;
               break;
              case  5:
               strEstado             = strToken;
               break;
              case  6:
               strCNPJ               = strToken;
               break;
              case  7:
               strInscricaoEstadual  = strToken;
               break;
              case  8:
               strInscricaoMunicipal = strToken;
               break;
              case  9:
               strJuntaComercial     = strToken;
               break;
          } //Fim switch
          //------------------------------

         } //Fim while

         //.............................................

         strConsultaSQL = "INSERT INTO PARAMETROSFIXOS VALUES ("
           + "'"  + strNomeEmpresa        + "',"
           + "'"  + strEndereco           + "',"
           + "'"  + strCEP                + "',"
           + "'"  + strCidade             + "',"
           + "'"  + strEstado             + "',"
           + "'"  + strCNPJ               + "',"
           + "'"  + strInscricaoEstadual  + "',"
           + "'"  + strInscricaoMunicipal + "',"
           + "'"  + strJuntaComercial     + "')";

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
  } //Fim importarLancamAux

  //====================================================

  public int  esvaziarTabelaParametrosFixos(Connection con)
  {
     int intErro = 0;
     Connection conn = con;
     //---------------------- Acessando o Firebird ----------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
            //ConectarFirebird fireBird  = new ConectarFirebird();
            //conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. UParamFix esvaziarTabelaParametrosFixos conn igual null");
            }
            else
            {
              System.out.println("2. UParamFix esvaziarTabelaParametrosFixos conn NOT igual null");
            }
            new UPlanoContas();       //conn); 20220503
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
         //.............................................
         strConsultaSQL = "DELETE FROM ParametrosFixos";
         Statement stm = conn.createStatement();

         int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         //.............................................
   
       } 
       else
       {
         System.out.println("conn diferente de null");
       }  //fim if..else
       //......................................................

     }  //Fim Try

     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(3) SQL Exception... 5. Erro dos Bravos UParamFixs esvaziarTabelaParametrosFixos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

     return (intErro);

  } //Fim esvaziarTabelaPlanoContas
  //=====================================================
  public void ativarConexaoFirebird(Connection con)
  {
     //int intErro = 0;
      Connection conn = con;
     try
     {
       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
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

  //===================================================================
  //=======***================================================================
  public int  alterarRegistroEmParamFix(Connection con,
           String strNomeEmpresa       ,
           String strEndereco          ,
           String strCep               ,
           String strCidade            ,
           String strEstado            ,
           String strCNPJ              ,
           String strInscricaoEstadual ,
           String strInscricaoMunicipal,
           String strJuntaComercial    )
  {
     int intErro = 0;
     int intI        = 0;
     //------------------------------
     //------------------------------
     UCalamGeral  calamgeral    = new UCalamGeral();
     //---------------------- Acessando o Firebird -----------------------
     Connection conn = con;
     if(conn == null)
     {
       //ativarConexaoFirebird();
         System.out.println("conn igual a null <<<<<<<<<<");
     }
     //--------------------------------------------------------
     //System.out.println("  >>>> Iniciando paramfix.alterarRegistroEmParamFix <<<<");

     //--------------------------------------------------------  
     strConsultaSQL = "UPDATE PARAMETROSFIXOS SET "              
          + " NomeEmpresa        = '" + strNomeEmpresa.trim()        + "',"
          + " Endereco           = '" + strEndereco.trim()           + "',"
          + " Cep                = '" + strCep.trim()                + "',"
          + " Cidade             = '" + strCidade.trim()             + "',"
          + " Estado             = '" + strEstado.trim()             + "',"
          + " CGC                = '" + strCNPJ.trim()               + "'," //CNPJ
          + " InscricaoEstadual  = '" + strInscricaoEstadual.trim()  + "',"
          + " InscricaoMunicipal = '" + strInscricaoMunicipal.trim() + "',"
          + " JuntaComercial     = '" + strJuntaComercial.trim()     + "'"   ;

  System.out.println(strConsultaSQL);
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
  } //Fim alterarRegistroEmParamFix

  //=========================================================
  public  int    incluirRegistroLancamentos(Connection con,
           String strNomeEmpresa       ,
           String strEndereco          ,
           String strCep               ,
           String strCidade            ,
           String strEstado            ,
           String strCNPJ              ,
           String strInscricaoEstadual ,
           String strInscricaoMunicipal,
           String strJuntaComercial    )
  {
     int intErro = 0;
     int intI        = 0;
     //------------------------------
     //------------------------------
     UCalamGeral  calamgeral    = new UCalamGeral();
     //---------------------- Acessando o Firebird -----------------------
     //conn = con;
     if(conn == null)
     {
//      ativarConexaoFirebird();
     }
     //--------------------------------------------------------
     //System.out.println("  >>>> Iniciando <<<<");
   
   long lngQuantLinhas = contarLinhasTabelaParamFix(conn);

System.out.println("lngQuantLinhas = " + lngQuantLinhas);

   if(lngQuantLinhas < 1)
   {
     strConsultaSQL = "INSERT INTO PARAMETROSFIXOS VALUES  " //UPDATE PARAMETROSFIXOS SET              
          + " ('" + strNomeEmpresa.trim()        + "',"
          + "  '" + strEndereco.trim()           + "',"
          + "  '" + strCep.trim()                + "',"
          + "  '" + strCidade.trim()             + "',"
          + "  '" + strEstado.trim()             + "',"
          + "  '" + strCNPJ.trim()               + "',"
          + "  '" + strInscricaoEstadual.trim()  + "',"
          + "  '" + strInscricaoMunicipal.trim() + "',"
          + "  '" + strJuntaComercial.trim()     + "')" ;
   }
   else
   {
     // SE VAZIO, INSERT, SE CONTIVER UM REGISTRO, UPDATE
     //--------------------------------------------------------  
     // ISTO � PARA INSERT
     strConsultaSQL = "UPDATE PARAMETROSFIXOS SET "              
          + " NomeEmpresa        = '" + strNomeEmpresa.trim()        + "',"
          + " Endereco           = '" + strEndereco.trim()           + "',"
          + " Cep                = '" + strCep.trim()                + "',"
          + " Cidade             = '" + strCidade.trim()             + "',"
          + " Estado             = '" + strEstado.trim()             + "',"
          + " CNPJ               = '" + strCNPJ.trim()               + "',"
          + " InscricaoEstadual  = '" + strInscricaoEstadual.trim()  + "',"
          + " InscricaoMunicipal = '" + strInscricaoMunicipal.trim() + "',"
          + " JuntaComercial     = '" + strJuntaComercial.trim()     + "'"   ;
   }



if(lngQuantLinhas < 1)
{
  System.out.println("Zero: lngQuantLinhas: " + lngQuantLinhas);
  return intErro;
}
if(lngQuantLinhas >= 1)
{
  System.out.println("Maior que Zero: lngQuantLinhas: " + lngQuantLinhas);
  return intErro;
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
  } //Fim alterarRegistroEmParamFix


//     strConsultaSQL = "INSERT INTO LANCAMENTOS VALUES ("

  //=====================  obterNomeDaEmpresa =========================
  public String obterNomeDaEmpresa(Connection con)
  {
     String strNomeDaEmpresa = "";  
     //---------------------- Acessando o Firebird -----------------------
     Connection conn = con;
     if(conn == null)
     {
//       ativarConexaoFirebird();
     }
     //--------------------------------------------------------
     UCalamGeral calamgeral = new UCalamGeral();

   
     if(contarLinhasTabelaParamFix(conn) < 1)
     {
       System.out.println("UParamFix obterNome: A tabela ParametrosFixos est� vazia");
       //"60. A Tabela ParametrosFixos est� vazia"
       return "-60";
     }

     strConsultaSQL = "select * from parametrosfixos";  //.TYPE_SCROLL_INSENSITIVE
     try
     {
       Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY , ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       strNomeDaEmpresa = rs.getString("NOMEEMPRESA"); 
     }  
     catch(SQLException e)
     {
       System.out.println("(2) SQL Exception... Erro dos Bravos");
       e.printStackTrace();
     }
     //-------------------------------------------------------------------
     return strNomeDaEmpresa;
  } //Fim obterNomeDaEmpresa

  //===================================================================
  public String obterConteudoCamposDaEmpresa(Connection con)
  { 
     String strConteudoCampos = "";

     String strNOMEEMPRESA        = ""; //	"D_CHAR40",
     String strENDERECO           = ""; //	"D_CHAR40",
     String strCEP                = ""; //	"D_CHAR20",
     String strCIDADE             = ""; //	"D_CHAR20",
     String strESTADO             = ""; //	"D_CHAR2",
     String strCNPJ               = ""; //	"D_CHAR20",
     String strINSCRICAOESTADUAL  = ""; //	"D_CHAR20",
     String strINSCRICAOMUNICIPAL = ""; //	"D_CHAR20",
     String strJUNTACOMERCIAL     = ""; //	"D_CHAR30"

     //---------------------- Acessando o Firebird -----------------------
     Connection conn = con;
     if(conn == null)
     {
//       ativarConexaoFirebird();
     }
     //--------------------------------------------------------
     UCalamGeral calamgeral = new UCalamGeral();

     long lngContagemDeLinhas = contarLinhasTabelaParamFix(conn);

     if(lngContagemDeLinhas < 1)
     {
        return("");
     }

     strConsultaSQL = "select * from parametrosfixos";
     try
     {
       Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();

       //strNomeDaEmpresa = rs.getString("NOMEEMPRESA"); 

       strNOMEEMPRESA        = rs.getString("NOMEEMPRESA").trim();
       strENDERECO           = rs.getString("ENDERECO").trim();
       strCEP                = rs.getString("CEP").trim();
       strCIDADE             = rs.getString("CIDADE").trim();
       strESTADO             = rs.getString("ESTADO").trim();
       strCNPJ               = rs.getString("CNPJ").trim();
       strINSCRICAOESTADUAL  = rs.getString("INSCRICAOESTADUAL").trim();
       strINSCRICAOMUNICIPAL = rs.getString("INSCRICAOMUNICIPAL").trim();
       strJUNTACOMERCIAL     = rs.getString("JUNTACOMERCIAL").trim();
     }  
     catch(SQLException e)
     {
       System.out.println("(2) SQL Exception... Erro dos Bravos");
       e.printStackTrace();
     }
     //-------------------------------------------------------------------
     strConteudoCampos = 
       strNOMEEMPRESA        + "|" + //	"D_CHAR40",
       strENDERECO           + "|" + //	"D_CHAR40",
       strCEP                + "|" + //	"D_CHAR20",
       strCIDADE             + "|" + //	"D_CHAR20",
       strESTADO             + "|" + //	"D_CHAR2",
       strCNPJ               + "|" + //	"D_CHAR20",
       strINSCRICAOESTADUAL  + "|" + //	"D_CHAR20",
       strINSCRICAOMUNICIPAL + "|" + //	"D_CHAR20",
       strJUNTACOMERCIAL     ;       //	"D_CHAR30"


     return strConteudoCampos;
  }
  //===================================================================
  //Main method ---------------------------------------------
  public static void main(String[] args) 
  {
    //-----------------------------------------
    if(args.length > 0) //== 1)
    {
      System.out.println("\nOtto Fuchshuber\nJavaCalamus\n" + etiqueta);
      return;
    }

    //-----------------------------------------
    Connection conn =null;
    try
    {
        conn = SelectApp.connect();
    }
    catch(Exception ex)
    {
      ex.printStackTrace();
    }    
    //-----------------------------------------

    String strEntrada    = "";
    String strDataSaida      = "";
    String strMensagemDeErro = "";
    int intResultado      = 0;
    String strCentralizar = "";
    String strInteiro     = "";
    boolean bolaVerdadeiroFalso = false;
    int intCodigoDeErro = 0;


    //Connection con = null;

      UCalamGeral calamgeral = new UCalamGeral();
      UParamFix paramfix = new UParamFix();


      long lngContagem = 0;
      lngContagem = paramfix.contarLinhasTabelaParamFix(conn);
      System.out.println("Contagem: " + lngContagem);
//      paramfix.alterarRegistroEmParamFix(conn, 
//           "E.A.S.F  SERVICOS CONTABEIS EIRELI ME",
//           "RUA TOMAS COELHO 80 APT 102"          ,
//           "20540-110"                            ,
//           "RIO DE JANEIRO"                       ,
//           "RJ"                                   ,
//           "29.233.569/0001-89"                   ,
//           "ISENTO"                               ,
//           "ISENTO"                               ,
//           "RCPJ  274276 07/12/2017");
        //System.out.println("con tar linhas " + paramfix.contarLinhasTabelaParamFix(conn));
  }



} //Fim class 
