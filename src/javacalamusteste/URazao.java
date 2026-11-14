package javacalamusteste;

//URazao  29-04-2005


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


   public int gerarRazao(
     Connection  con
     String      strContasSelecionadas
     int         intCriterio   // 0= Todas as contas; 1= contas selecionadas
     int         intTipoImpressao // 1= em arquivo; 2= matricial; 3=grafica
     int         intMaxLinhas
     int         intMovimentoZero  // 0 = N�o; 1 = Sim;
     int         intAvancarPagina  // 0 = N�o; 1 = Sim;
     int         intImprimirHoje   // 0 = N�o; 1 = Sim;
                        )
   public String fazerScanning(String strTokenScanning)


   //------------------------ Delphi reformatado ---------------------------------------
   public boolean cabecalho(int intNumPag, boolean bolImprimeDataHoje,boolean bolPrimeiraPagina)
   public int copiarConta(
        String  strContaRazao   ,
        String  strCodRed       ,
        String  strSaldoInicial ,
        String  strSaldoFinal   ,
        String  strNomeDaConta  ,
        String  strDataInic     ,
        String  strDataFin      ,
        String  strLinhas       ,
        String  strCodigoDeBusca,
        String  strTextoDeBusca ,
        boolean bolMovZeroNao)
   public String fazerScanning(String strLinhaScanning)
   public int    filtrarLancamentosParaRazao(
        String  strContaRazao   ,
        String  strCodRed       ,
        String  strSaldoInicial ,
        String  strSaldoFinal   ,
        String  strNomeDaConta  ,
        String  strDataInic     ,
        String  strDataFin      ,
        String  strLinhas       ,
        String  strCodigoDeBusca,
        String  strTextoDeBusca ,
        boolean bolMovZeroNao   )
   public int   gerarCorpoDoRelatorio(String strLinhas,
                                  String  strCodigoDeBusca,
                                  String  strTextoDeBusca ,
                                  boolean bolMovZeroNao   )
   public int    impressoraGrafica(int intMaxLinhas, boolean bolImprimeDataHoje, boolean bolAvancarPagina)
   public int    impressoraMatricial(int intMaxLinhas, boolean bolImprimeDataHoje, boolean bolAvancarPagina)
   public int    impressoraArquivoTXT(int intMaxLinhas, boolean bolImprimeDataHoje, boolean bolAvancarPagina)
   public String recuperarTextoImpressao(int intMaxLinhas);

*/

public class URazao
{
   static String etiqueta = "URazao.java 29-04-2005";
   Connection conn = null;


   public URazao() //Connection con )
   {
      /*
      conn = con;
      //String strConsultaSQL;
      //strConsultaSQL = "SELECT * FROM Lancamentos;";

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
      */

   }

   //======================= gerarRazao ========================================== 
   public int gerarRazao(
     Connection  con                  ,
     String      strContasSelecionadas,
     int         intCriterio          , // 0= Todas as contas; 1= contas selecionadas
     int         intTipoImpressao     , // 1= em arquivo; 2= matricial; 3=grafica
     int         intMaxLinhas         ,
     int         intMovimentoZero     , // 0 = N�o; 1 = Sim;
     int         intAvancarPagina     , // 0 = N�o; 1 = Sim;
     int         intImprimirHoje        // 0 = N�o; 1 = Sim;
                        )
   {
     int intErro = 0;
     String strConsultaSQL            = "";
     String strCodigoContabilAnterior = "";
     String strDebitoOuCredito        = "";

     FileOutputStream fout;
     int    intCaractereExportar = 0;
     int    intStatusLinha       = 0;
     String strMontarCabecalho   = "";


     boolean bolPrimeiraPagina = true;
     int     intPaginaCorrente = 0 ;
     int     intLinhaAtual     = 0 ;
     //------------------------------------------------------
      conn = con;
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

      strConsultaSQL = 
          "select codigoreduzido, codigodeclassificacao, nomedaconta, datainic, datafin, "
        + " saldinicdeb - saldiniccred as inicial, movdeb, movcred, saldfindeb - saldfincred as final, "
        + " clave, datalancam, debitoreduzido,debitolongo, creditoreduzido, creditolongo, valordebito, valorcredito, codigohistorico, complemento, "
        + " naoprimeiraformula, textocodigohistorio "
        + " from planodecontas, lancamentos "
        + " where tipodeconta = 'A' ";
      strConsultaSQL += " " + strContasSelecionadas + " ";
      
      strConsultaSQL += 
          " and (codigoreduzido = debitoreduzido or codigoreduzido = creditoreduzido) "
        + " and datalancam between datainic and datafin ";

      if(intMovimentoZero == 0) // 0 = N�o; 1 = Sim;
      {
         strConsultaSQL += 
             " and ( saldinicdeb - saldiniccred != 0 "
           + " or movdeb > 0 "
           + " or movcred > 0 "
           + " or saldfindeb - saldfincred != 0 ) ";
      }
   
      strConsultaSQL += " order by codigodeclassificacao, datalancam ";

      //System.out.println("\n-------------- SQL --------------------\n" + strConsultaSQL + "\n--------------------------------"); 
      //--------------------------------------------------------
      //-------------------Criar arquivo texto vazio ---------------------
      if(intTipoImpressao == 1)
      {
        try
        {
          fout = new FileOutputStream("Razao.txt", false);
        }
        catch(FileNotFoundException e)
        {
          //"221 Erro ao abrir arquivo de saida Razao.txt"  
          intErro = 221;
          return(intErro);
        }
        try
        {
          fout.close();
        }
        catch(Exception e)
        {
          System.out.println("erro ao fechar arquivo Razao.txt");
        }
      }
      //---------------------- Abrir arquivo de saida ---------------------     
      try
      {
        fout = new FileOutputStream("Razao.txt", true);
      }
      catch(FileNotFoundException e)
      {
        //"221 Erro ao abrir arquivo de saida Razao.txt"  
        intErro = 221;
        return(intErro);
      }
      //--------------------------------------------------------------------

      String strCabecalho     = "";
      String strInicioDaConta = "";     
      String strSaldo         = "";
      NumberFormat nf    = NumberFormat.getInstance();

      NumberFormat nfCur = NumberFormat.getInstance();
      nfCur.setMinimumFractionDigits(2);

      String ansBarraVertical = "|";      //1
      String ansFimDeLinha    =  "\r\n"; //#13#10';
      String ansUmEspaco      = " ";
      String strDataAnterior  = "";
      
      //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
      String strcodigoreduzido        = "";
      String strcodigodeclassificacao = "";
      String strnomedaconta           = ""; 
      String strdatainic              = ""; 
      String strdatafin               = "";
      String strinicial               = "";
      String strmovdeb                = "";
      String strmovcred               = ""; 
      String strfinal                 = ""; 
      String strclave                 = "";
      String strdatalancam            = "";
      String strdebitoreduzido        = "";
      String strdebitolongo           = "";
      String strcreditoreduzido       = "";
      String strcreditolongo          = "";
      String strvalordebito           = "";
      String strvalorcredito          = "";
      String strcodigohistorico       = ""; 
      String strcomplemento           = ""; 
      String strnaoprimeiraformula    = "";
      String strtextocodigohistorio   = "";

      String strinicialFormat         = "";

/*
      codigoreduzido
      codigodeclassificacao
      nomedaconta
      datainic
      datafin
      inicial
      movdeb
      movcred
      final
      clave
      datalancam
      debitolongo
      creditolongo
      valordebito
      valorcredito
      codigohistorico
      complemento
      naoprimeiraformula
      textocodigohistorio
*/
      UCalamGeral calamgeral = new UCalamGeral();
      double dblstrinicial = 0;
      double dblSaldo      = 0;
      double dblSaldoForm  = 0;
      String strLinhaRazao    = "";
      //String strdatalancam    = "";
      String strHistorico     = "";
      String strContraPartida = "";
      String strChave         = "";
      String strHistorico1    = "";
      String strHistorico2    = "";

      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL);
        while (rs.next())
        {
          strcodigoreduzido        = rs.getString("codigoreduzido")       ;
          strcodigodeclassificacao = rs.getString("codigodeclassificacao");
          strnomedaconta           = rs.getString("nomedaconta")          ;
          strdatainic              = rs.getString("datainic");
          strdatafin               = rs.getString("datafin");
          strinicial               = rs.getString("inicial");
          strmovdeb                = rs.getString("movdeb");
          strmovcred               = rs.getString("movcred");
          strfinal                 = rs.getString("final");
          strclave                 = rs.getString("clave");
          strdatalancam            = rs.getString("datalancam");
          strdebitoreduzido        = rs.getString("debitoreduzido"); 
          strdebitolongo           = rs.getString("debitolongo");
          strcreditoreduzido       = rs.getString("creditoreduzido");
          strcreditolongo          = rs.getString("creditolongo");
          strvalordebito           = rs.getString("valordebito");
          strvalorcredito          = rs.getString("valorcredito");
          strcodigohistorico       = rs.getString("codigohistorico");
          strcomplemento           = rs.getString("complemento");
          strnaoprimeiraformula    = rs.getString("naoprimeiraformula");
          strtextocodigohistorio   = rs.getString("textocodigohistorio");

          //lngCodigoReduzido        = rs.getLong("CODIGOREDUZIDO");
          //intCodigoReduzido        = rs.getInt("CODIGOREDUZIDO");
          //strTipoDeConta           = rs.getString("TIPODECONTA");
          //strCodigoDeClassificacao = rs.getString("CODIGODECLASSIFICACAO");
          //dblSaldoIniciacao        = rs.getDouble("SALDOINICIACAO");

          //-------------- gravar cabecalho --------------------------------------
          intLinhaAtual += 1;
          
          if(intLinhaAtual > intMaxLinhas || bolPrimeiraPagina == true)
          {
             intPaginaCorrente += 1;
             strCabecalho = montarCabecalhoRazao(
                            conn, 
                            intPaginaCorrente,
                            strdatainic,
                            strdatafin,
                            intImprimirHoje, //intImprimeDataHoje, 
                            intTipoImpressao);

            intLinhaAtual   = 6; //4;
            bolPrimeiraPagina = false;
            //------------------------------------------------------------------------
            switch(intTipoImpressao) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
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
            //--------------------------------------------------------------------
          }
          //--------------- Fim gravarCabecalho -----------------------
          //--------------- gravar Inicio da Conta---------------------
          if(strcodigodeclassificacao.trim().equals(strCodigoContabilAnterior.trim()) == true)
          {

          }
          else
          {
            //CONTA:     4   1.1.1.001        NUMERARIOS EM CAIXA
            //. 
            //           SALDO ANTERIOR.......................................................................................      78.003,70 D
            //. 


          //...........................................................
          //variavel, estofo, tamanho, A ou D
          //ansCodRed        = calamgeral.estofarTexto(ansCodRed,"0",4,"A" );
          //...........................................................
          dblstrinicial = Double.parseDouble(strinicial);
          dblSaldo      = dblstrinicial; 

          if(dblstrinicial < 0)
          {
            dblstrinicial = dblstrinicial * -1;
          }

          strinicialFormat = nf.format(dblstrinicial);


          if(strinicialFormat.length() < 15)
          {
            strinicialFormat = calamgeral.estofarTexto(strinicialFormat," ",15,"A");
          }

          strInicioDaConta = "CONTA: " + strcodigoreduzido + " " + strcodigodeclassificacao
            + strnomedaconta + ansFimDeLinha  + ansFimDeLinha
            + "           SALDO ANTERIOR......................................................................................." 
            + strinicialFormat; //strinicial;

          if(Double.parseDouble(strinicial) > 0)
          {
            strDebitoOuCredito = "D";
          }
          else
          {
            if(Double.parseDouble(strinicial) < 0)
            {
              strDebitoOuCredito = "C";
            }
            else
            {
              strDebitoOuCredito = " ";
            } 
          }
          strInicioDaConta += " " + strDebitoOuCredito + ansFimDeLinha + ansFimDeLinha;  
          //................. gravar ...................... 
          switch(intTipoImpressao) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
          {
              case 1: //1 - gera arquivo .txt

              try
              {
                for(int intK = 0; intK < strInicioDaConta.length(); intK++)
                {
                  intCaractereExportar = strInicioDaConta.charAt(intK); //, intK+1) ;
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
            //................ fim gravar ..................
          } //Fim switch
          strCodigoContabilAnterior = strcodigodeclassificacao.trim();
          //---------------- Fim Inicio da Conta ----------------------

          //---------------- Linhas do Razao --------------------------      

          //   DATA             HISTORICO                               CONTRAPARTIDA CHAVE          DEBITO         CREDITO           SALDO
          //10/04/2000|Pago a Rainha Supermercados Ltda. nf/000787...........|   392|  2712|               |          48,55|      77.955,15 D|

          strLinhaRazao = "";
          strdatalancam = calamgeral.converterDataJavaParaDDMMAAAA(strdatalancam, "/");

          if(strdatalancam.equals(strDataAnterior.trim()) == true)
          {
            strDataAnterior = strdatalancam;
            strdatalancam = "          ";  
          }
          else
          {
            strDataAnterior = strdatalancam;  
          }
          if(Long.parseLong(strnaoprimeiraformula) > 0 )
          {
            strContraPartida = strnaoprimeiraformula.trim();
          }
          else
          {
            if(strcodigoreduzido.trim().equals(strdebitoreduzido.trim()) == true)
            {
               strContraPartida = strcreditoreduzido.trim();
            }
            else
            { 
               strContraPartida = strdebitoreduzido.trim();
            }
          }

          strcodigoreduzido = strcodigoreduzido.trim();  
          strcodigoreduzido = calamgeral.estofarTexto(strcodigoreduzido," ",6,"A");

          strContraPartida = strContraPartida.trim();  
          strContraPartida = calamgeral.estofarTexto(strContraPartida," ",6,"A");

          if(strcodigoreduzido.trim().equals(strdebitoreduzido.trim()) == true)
          {
            dblSaldo       += Double.parseDouble(strvalordebito.trim());
            strvalordebito  = calamgeral.formatarNumerosDouble(strvalordebito," ",15, "A");             
            strvalorcredito = "               ";
          }
          else
          {
            dblSaldo       -= Double.parseDouble(strvalorcredito.trim()); 
            strvalordebito  = "               ";            
            strvalorcredito = calamgeral.formatarNumerosDouble(strvalorcredito," ",15, "A");
          }
          
          dblSaldoForm = dblSaldo;
          if(dblSaldoForm > 0)
          {
            strDebitoOuCredito = "D";
          }
          else
          {
            if(dblSaldoForm < 0)
            {
              strDebitoOuCredito = "C";
            }
            else
            {
              strDebitoOuCredito = " ";
            } 
          }

          if(dblSaldoForm < 0)
          {
            dblSaldoForm = dblSaldoForm * -1;
          }
          strSaldo = nfCur.format(dblSaldoForm);
          strSaldo = calamgeral.estofarTexto(strSaldo," ",15,"A");


          strclave = calamgeral.estofarTexto(strclave," ",6,"A");


          strHistorico     = strtextocodigohistorio.trim() + " " + strcomplemento.trim();
          if(strHistorico.length() <= 54)
          {
             strHistorico = calamgeral.estofarTexto(strHistorico,".",54,"D");
             //--------------------------------------------------------------------
             strLinhaRazao = strdatalancam + "|" + strHistorico + "|" + strContraPartida  + "|"
               + strclave + "|" + strvalordebito + "|" + strvalorcredito + "|"
               + strSaldo + " " + strDebitoOuCredito + "|" + ansFimDeLinha ;
          }
          else
          {
             strHistorico1 = strHistorico.substring(0,54); 
             strHistorico1 += "|      |      |               |               |                 ";
             strHistorico2 = strHistorico.substring(54);
             strHistorico2 = calamgeral.estofarTexto(strHistorico2,".",54,"D");
 
             strLinhaRazao = strdatalancam + "|" + strHistorico1 + "|\r\n" + "          " + "|" + strHistorico2  + "|" + strContraPartida  + "|"
               + strclave + "|" + strvalordebito + "|" + strvalorcredito + "|"
               + strSaldo + " " + strDebitoOuCredito + "|" + ansFimDeLinha ;

             intLinhaAtual += 1;
          }



          //................. gravar linha ...................... 
            switch(intTipoImpressao) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
            {
              case 1: //1 - gera arquivo .txt

              try
              {
                for(int intK = 0; intK < strLinhaRazao.length(); intK++)
                {
                  intCaractereExportar = strLinhaRazao.charAt(intK); //, intK+1) ;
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
            //................ fim gravar ..................




          //---------------- Fim Linhas do Razao --------------------------



        } //Fim while

       //............. ultima rodada - ajustar ao case.......................



        System.out.println("select realizado\n");
      } //Fim try

      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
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
     //--------------------------------------------------------------


      //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
      //--------------------------------------------------------

     return intErro; 
   } //Fim gerarRazao  

   //====================== montarCabecalhoRazao ======================
   public String montarCabecalhoRazao(
       Connection con,
       int    intPaginaCorrente,
       String strDataInicio,
       String strDataFim,
       int    intImprimeDataHoje,
       int    intTipoImpressora
       )
   {
     String strNomeDaEmpresa    = "";
     String strRazao            = "";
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

     //Viacao Vera Cruz S.A.                          RAZAO                 PERIODO DE 10/04/2000 ATE 10/04/2000       PAG.  1
     //
     // DATA             HISTORICO                               CONTRAPARTIDA CHAVE          DEBITO         CREDITO           SALDO


     //------------------- nome da empresa -------------------------
     intMontarCabecalho = intPaginaCorrente;


     strNomeDaEmpresa = paramfix.obterNomeDaEmpresa(conn); 
     strNomeDaEmpresa = strNomeDaEmpresa.trim();
     intComprimento   = strNomeDaEmpresa.trim().length();

     if(intComprimento > 40)
     {
        strNomeDaEmpresa = strNomeDaEmpresa.substring(0,40);  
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


     if(intPaginaCorrente > 99999)     
     {
        //801:  TextoDeErro := '801 A pagina inicial tem mais do que 5 d�gitos';
        strMontarCabecalho = "-801"; //'Erro 801: A p�gina tem mais do que 5 d�gitos';
        return strMontarCabecalho;
     }
     else
     {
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
     //Viacao Vera Cruz S.A.                          RAZAO                 PERIODO DE 10/04/2000 ATE 10/04/2000       PAG.  1
     //
     // DATA             HISTORICO                               CONTRAPARTIDA CHAVE          DEBITO         CREDITO           SALDO


     //--------------------
     UPlanoContas planodecontas = new UPlanoContas();
     strRazao       = "                         RAZAO                 PERIODO DE ";
     strDataInicial = planodecontas.obterDataInicial(conn, "/"); 
     strAte         = " ATE ";
     strDataFinal   = planodecontas.obterDataFinal(conn, "/");  
     strPag         = "    PAG." ;
     strPulaLinha   = "\r\n";  
     strTitulosDeColunas = " DATA             HISTORICO                               CONTRAPARTIDA CHAVE          DEBITO         CREDITO           SALDO";

     String strDataHoje = calamgeral.obterDAtaDeHoje("/");

     if(intImprimeDataHoje == 0)
     {
       strMontarCabecalho = strPulaLinha + strPulaLinha + strNomeDaEmpresa 
           + strRazao + strDataInicial + strAte
           + strDataFinal + strPag + strPaginaCorrente + strPulaLinha + strPulaLinha
           + strTitulosDeColunas + strPulaLinha + strPulaLinha;

       strCabecalho1Branco     = " ";
       strCabecalho2Empresa    = strNomeDaEmpresa + strRazao + strDataInicial 
                                 + strAte  + strDataFinal + strPag + strPaginaCorrente;
       strCabecalho3BrancoData = " ";
       strCabecalho4Titulos    = strTitulosDeColunas;
       strCabecalho5Branco     = " ";
     }
     else
     {
       strMontarCabecalho = strPulaLinha + strNomeDaEmpresa + strRazao 
           + strDataInicial + strAte
           + strDataFinal + strPag + strPaginaCorrente + strPulaLinha
           + "      (Impresso em " + strDataHoje + ")" + strPulaLinha
           + strTitulosDeColunas + strPulaLinha + strPulaLinha;

       strCabecalho1Branco     = " ";
       strCabecalho2Empresa    = strNomeDaEmpresa + strRazao 
                                    + strDataInicial + strAte  + strDataFinal 
                                    + strPag + strPaginaCorrente;
       strCabecalho3BrancoData = "      (Impresso em "  + strDataHoje + ")";
       strCabecalho4Titulos    = strTitulosDeColunas;
       strCabecalho5Branco     = " ";
     }

     return strMontarCabecalho; 


  } //Fim montarCabecalhoRazao

   


   //===================== fazerScanning ========================================
   public String fazerScanning(Connection con, String strTokenScanning)
   {   
     UCalamGeral  calamgeral    = new UCalamGeral();
     UPlanoContas planodecontas = new UPlanoContas();
     UParamVar    paramvar      = new UParamVar();

     int intErro = 0;

     String strRetorno = "Erro n�o definido";
     if(strTokenScanning.length() < 1)
     {
       strRetorno = "Erro - o Token est� vazio"; 
       return strRetorno;
     }
     //-------------------------------------
     if(calamgeral.verSeStringSoTemNumeros(strTokenScanning.trim()) == true) 
     {
        intErro = planodecontas.verificarSeCodigoReduzidoExisteTodasContas(conn, Integer.parseInt(strTokenScanning.trim()));
        if(intErro == 0)
        {
          strRetorno = planodecontas.obterCodigoContabilTodosTipos(conn, Integer.parseInt(strTokenScanning.trim()));
          //System.out.println(strTokenScanning.trim() + " " + strRetorno);
          return strRetorno;
        }
        else
        {
          strRetorno = "Erro - " + calamgeral.textoDeErro(intErro);
          return strRetorno;
        }
     } 
     else
     {
        String strMascara = paramvar.obterMascara(conn);
        intErro = paramvar.batimentoParcialContraMascara(strTokenScanning.trim(), strMascara);
        if(intErro > 0)
        {
          strRetorno = "Erro - " + calamgeral.textoDeErro(intErro);
          return strRetorno;
        }
        else
        {
           intErro = planodecontas.verificarSeCodigoContabilExiste(conn, strTokenScanning.trim());
           if(intErro > 0)
           {
             strRetorno = "Erro - " + calamgeral.textoDeErro(intErro);
             return strRetorno;
           }
           else
           {   
             strRetorno = strTokenScanning.trim();
             return strRetorno;
           }   
        }
     }
     //-------------------------------------------
     //return strRetorno;
   } //Fim fazerScanning  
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


     URazao razao = new URazao(); //conec);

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
       //System.out.println(lancamentos.VerificarCorrespondenciaCodReduzidoCodContabil(conec) );
       razao.gerarRazao(
        conec,                 
        "and (codigodeclassificacao like 'x%'or codigodeclassificacao like '2.1.1.001%' )",
        1,  //int         intCriterio          , // 0= Todas as contas; 1= contas selecionadas
        1,  //int         intTipoImpressao     , // 1= em arquivo; 2= matricial; 3=grafica
        60, //int         intMaxLinhas         ,
        0,  //int         intMovimentoZero     , // 0 = N�o; 1 = Sim;
        0,  //int         intAvancarPagina     , // 0 = N�o; 1 = Sim;
        1   //int         intImprimirHoje        // 0 = N�o; 1 = Sim;
        );



  
     }
     catch(Exception ex)
     {
       ex.printStackTrace();
     }

  } //Fim main

  //===========================================================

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




} //Fim class URazao

//########################## DELPHI #################################
/*
type
  TRazao = Class
  private
{    FstrContaRazao    : AnsiString;
    FlngCodRed        : Integer; //Long
    FcurSaldoInicial  : Currency; //As Double
    FcurSaldoFinal    : Currency; //As Double
    FstrGerarAntes    : AnsiString; // As String
    FstrNomeDaConta   : AnsiString; //
    FstrFileName      : AnsiString; // As String
    FintContaArquivos : Integer; //As Integer
    FintNumPag        : Integer;
    FintContaLinhas   : Integer;
    FPrimeiraPagina   : Integer;
    FintPagAnt        : Integer;
//    FintMaxLinhas     : Integer;
    FstrNomeEmpresa   : AnsiString;
    FstrTexto         : AnsiString;
    FintTogleAjuda    : Integer;
    FstrPrecisaGerar  : AnsiString;
}
  protected

  public
   //intContaItens: Integer;

{   FMyFile: TextFile;
   constructor Create;
   //----------------------------------------------------------------
   property strContaRazao    : AnsiString  read FstrContaRazao    write FstrContaRazao ;
   property lngCodRed        : Integer     read FlngCodRed        write FlngCodRed ;
   property curSaldoInicial  : Currency    read FcurSaldoInicial  write FcurSaldoInicial ;
   property curSaldoFinal    : Currency    read FcurSaldoFinal    write FcurSaldoFinal ;
   property strGerarAntes    : AnsiString  read FstrGerarAntes    write FstrGerarAntes ;
   property strNomeDaConta   : AnsiString  read FstrNomeDaConta   write FstrNomeDaConta ;
   property strFileName      : AnsiString  read FstrFileName      write FstrFileName ;
   property intContaArquivos : Integer     read FintContaArquivos write FintContaArquivos ;
   property intNumPag        : Integer     read FintNumPag        write FintNumPag ;
   property intContaLinhas   : Integer     read FintContaLinhas   write FintContaLinhas ;
   property PrimeiraPagina   : Integer     read FPrimeiraPagina   write FPrimeiraPagina ;
   property intPagAnt        : Integer     read FintPagAnt        write FintPagAnt ;
//   property intMaxLinhas     : Integer     read FintMaxLinhas     write FintMaxLinhas ;
   property strNomeEmpresa   : AnsiString  read FstrNomeEmpresa   write FstrNomeEmpresa ;
   property strTexto         : AnsiString  read FstrTexto         write FstrTexto ;
   property intTogleAjuda    : Integer     read FintTogleAjuda    write FintTogleAjuda ;
   property strPrecisaGerar  : AnsiString  read FstrPrecisaGerar  write FstrPrecisaGerar ;
}
   //------------------------------------------------------------------------------

   function  Cabecalho(intNumPag: Integer; bolImprimeDataHoje: Boolean; bolPrimeiraPagina: Boolean):  AnsiString;
   function  CopiarConta(
        strContaRazao: AnsiString;
        strCodRed    : AnsiString;
        strSaldoInicial,
        strSaldoFinal: AnsiString;
        strNomeDaConta,
        strDataInic,
        strDataFin: AnsiString;
        strLinhas       : AnsiString;
        strCodigoDeBusca: AnsiString;
        strTextoDeBusca : AnsiString;
        bolMovZeroNao   : Boolean ): Integer;
   function  FazerScanning(varLinhaScanning: AnsiString): AnsiString;
   function  FiltrarLancamentosParaRazao(
        strContaRazao   : AnsiString;
        strCodRed       : AnsiString;
        strSaldoInicial : AnsiString;
        strSaldoFinal   : AnsiString;
        strNomeDaConta  : AnsiString;
        strDataInic     : AnsiString;
        strDataFin      : AnsiString;
        strLinhas       : AnsiString;
        strCodigoDeBusca: AnsiString;
        strTextoDeBusca : AnsiString;
        bolMovZeroNao   : Boolean   ): Integer;
   function GerarCorpoDoRelatorio(strLinhas:        AnsiString;
                                  strCodigoDeBusca: AnsiString;
                                  strTextoDeBusca : AnsiString;
                                  bolMovZeroNao   : Boolean): Integer;
   function  ImpressoraGrafica(intMaxLinhas: Integer; bolImprimeDataHoje: Boolean; bolAvancarPagina: Boolean): Integer;
   function  ImpressoraMatricial(intMaxLinhas: Integer; bolImprimeDataHoje: Boolean; bolAvancarPagina: Boolean): Integer;
   function  ImpressoraArquivoTXT(intMaxLinhas: Integer; bolImprimeDataHoje: Boolean; bolAvancarPagina: Boolean): Integer;
   function  RecuperarTextoImpressao(intMaxLinhas: Integer): AnsiString;

end;


implementation
uses SysUtils, UCalamGeral, UPlanoContas, DataModule2AuxiliarCLX, SqlExpr,
  UParamVar, ULancamentos, DataModule1BasicoCLX, QPrinters, Types;
{ TRazao }


//------------------------------------------------------------------------------
function TRazao.Cabecalho(
  intNumPag: Integer;
  bolImprimeDataHoje: Boolean;
  bolPrimeiraPagina: Boolean): AnsiString;
var
  strImprimeRazao: AnsiString;

begin
    Cabecalho := ''; //0;
    strImprimeRazao := '';

    if bolPrimeiraPagina = false then
    begin
       strImprimeRazao := strImprimeRazao + #12;
    end;

    strImprimeRazao :=  strImprimeRazao
    + #13 + #10
    + DataModule1Basico.ClientDataSetParamFixos.FieldByName('nomeempresa').AsString
    + StringOfChar(' ', 30)
    + '  RAZAO  '   + StringOfChar('.', 15)
    + 'PERIODO DE ' + DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('datainic').AsString
    + ' ATE '       + DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('datafin').AsString
    + StringOfChar('.', 7) + 'PAG. '
    + IntToStr(intNumPag) + #13 + #10; // + #13 + #10

    if bolImprimeDataHoje = true then
    begin
      strImprimeRazao := strImprimeRazao + DateToStr(Date) + #13 + #10;
    end
    else
    begin
      strImprimeRazao := strImprimeRazao +  #13 + #10;
    end;

    strImprimeRazao := strImprimeRazao
    + '...DATA...'
    + StringOfChar('.',10) + 'HISTORICO'
    + StringOfChar('.',31) + 'CONTRAPARTIDA'
    + StringOfChar('.', 1) + 'CHAVE'
    + StringOfChar('.',10) + 'DEBITO'
    + StringOfChar('.', 9) + 'CREDITO'
    + StringOfChar('.',11) + 'SALDO'
    + #13 + #10 + #13 + #10;

    Cabecalho := strImprimeRazao;
    //'220 Erro ao Geral Cabe�alho'

end;

function TRazao.CopiarConta(
   strContaRazao: AnsiString;
   strCodRed    : AnsiString;
   strSaldoInicial,
   strSaldoFinal: AnsiString;
   strNomeDaConta,
   strDataInic,
   strDataFin      : AnsiString;
   strLinhas       : AnsiString;
   strCodigoDeBusca: AnsiString;
   strTextoDeBusca : AnsiString;
   bolMovZeroNao   : Boolean  ): Integer;

var
  ArquivoTexto     : TextFile;

  dtaData          : AnsiString;
  strHistorico     : AnsiString;
  lngContraPartida : Integer;
  strContraPartida : AnsiString;
  lngClave         : Integer;
  strClave         : AnsiString;
  varDebito        : Currency; //As Variant
  strDebito        : AnsiString;
  varCredito       : Currency; //As Variant
  strCredito       : AnsiString;
  varSaldo         : Currency; //As Variant
  strSaldo         : AnsiString;
  strLetraDC       : AnsiString;
  intTamCampo      : Integer; //AnsiString; //?
  strDeb_Cred      : AnsiString;
  varTempor        : Currency; //As Variant
  strLado          : AnsiString;
  strHistLongo     : AnsiString;
  strRazao         : AnsiString;
  lngCodRed        : Integer;

  strDataGuardada  : AnsiString;
  strDataCopiada   : AnsiString;
  strDataEmBranco  : AnsiString;
  strLocaliza      : AnsiString;
  strImprimeRazao  : AnsiString;
  varSaldoInicial  : Currency;

  intCodRed:    Integer;
  intMaxLinhas: Integer;
  strSaldoAntTempor: AnsiString;
  intI:         Integer;
  strCarac:     AnsiString;
  intLen:       Integer;

  Const intTamData          = 10;
  Const intTamHistor        = 54;
  Const intTamConta         = 40;
  Const intTamContraPartida = 6 ;
  Const intTamClave         = 6 ;
  Const intTamMoeda         = 16; //15;

begin
  CopiarConta      := 0;
  strDataEmBranco  := '          ';
  strLocaliza      := '';

  dtaData          := '';
  strHistorico     := '';
  lngContraPartida := 0;
  strContraPartida := '';
  lngClave         := 0;
  strClave         := '';
  varDebito        := 0;
  strDebito        := '';
  varCredito       := 0;
  strCredito       := '';
  //varSaldo         := 0;
  strSaldo         := '';
  strDeb_Cred      := 'X';
  strLetraDC       := '';
  varTempor        := 0;
  strLado          := '';
  strHistLongo     := 'N';
  //intNumPag       := 0;

  intTamCampo      := 0;
  //varSaldo = dblSaldoInicial
  strImprimeRazao  := '';

//AssignFile(ArquivoTexto,'RazaoMatric.txt');
//Rewrite(ArquivoTexto);
//Writeln(ArquivoTexto,strLinhaSql);
//CloseFile(ArquivoTexto);

  strRazao := '';

  strDataGuardada := '01/01/1981';
  strDataCopiada  := '01/01/1981';
  //.....................................
  intMaxLinhas := StrToInt(strLinhas);

  if intMaxLinhas = 60 then
  begin
    AssignFile(ArquivoTexto,'RazaoCorpo.txt'); //RazaoMatric.txt');
  end
  else
  begin
    if intMaxLinhas > 60 then
    begin
      AssignFile(ArquivoTexto,'RazaoCorpo.txt'); //RazaoGrafic.txt');
    end
    else
    begin
      //'24. MaxLinhas � menor do que 60'
      CopiarConta := 24;
      Exit;
    end;
  end;

  //AssignFile(ArquivoTexto,'RazaoMatric.txt');
  Append(ArquivoTexto); //TATU

  //---------------------- Titulo da conta -------------------------------------
  varSaldo := StrToCurr(strSaldoInicial);             //ottto

  if Copy(Trim(strSaldoInicial),1,1) = '-' then
  begin
    strLetraDC := 'C';
    intLen := Length(Trim(strSaldoInicial));
    strSaldoAntTempor := '';
    for intI := 2 to intLen do
    begin
      strCarac := Copy(strSaldoInicial,intI,1);
      strSaldoAntTempor := strSaldoAntTempor + strCarac;
    end;
    strSaldoInicial := strSaldoAntTempor;
  end
  else
  begin
    strLetraDC := 'D';
  end;

  //Format('%16.2n', [varDebito]);
  strRazao := '';
  strRazao := #13 + #10;

  strRazao := strRazao
  + 'CONTA:    '
  + strCodRed   //IntToStr(lngCodRed)
  + '   ' + strContaRazao
  + '        ' + strNomeDaConta
  + #13 + #10;

   strRazao := strRazao
   + #13 + #10;

   strRazao := strRazao
   + '           '
   + 'SALDO ANTERIOR'
   + StringofChar('.',89) //7)
   + Format('%16.2n', [StrToCurr(strSaldoInicial)]) //strSaldoInicial
   + ' ' + strLetraDC
   + #13 + #10;

   //strRazao := strRazao
   //+ #13 + #10;

   //Put #1, , strRazao
   Writeln(ArquivoTexto,strRazao);
   strRazao := '';
   //'=============================================

  //--------------------- corpo da conta ---------------------------------------
  DataModule1AuxiliarCLX.ClientDataSetLancamSecund.First;

  while DataModule1AuxiliarCLX.ClientDataSetLancamSecund.Eof = false do
  begin
    dtaData          := '';
    strHistorico     := '';
    lngContraPartida := 0;
    strContraPartida := '';
    lngClave         := 0;
    strClave         := '';
    varDebito        := 0;
    strDebito        := '';
    varCredito       := 0;
    strCredito       := '';
    strSaldo         := '';
    strDeb_Cred      := 'X';
    strLetraDC       := '';
    varTempor        := 0;
    strLado          := '';
    strHistLongo     := 'N';

    dtaData := Trim(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('datalancam').AsString);

    //'......................... 17/09/2002
    strDataGuardada := strDataCopiada;
    strDataCopiada  := dtaData;
    //'-------------- historico ---------------------------
    //'Lembrar: quanto o comprimento do texto for > 54 <==<<
    intTamCampo := 0;

    If DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('codigohistorico').AsInteger = 0 Then
    begin
      strHistorico := Trim(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('complemento').AsString);
    end
    Else
    begin
      strHistorico := Trim(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('textocodigohistorio').AsString)
         + ' ' + Trim(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('complemento').AsString);
    End;

    intTamCampo := intTamHistor - Length(strHistorico);
    If intTamCampo >= 0 Then
    begin
      strHistorico := strHistorico + StringOfChar('.', intTamCampo); //String(intTamCampo, ".");
    end
    Else
    begin
      strHistLongo := 'S';
      //'---------------------------------------------
      //'>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
      strRazao := '';
      //GoSub avancaLinha
      If strDataGuardada = strDataCopiada Then
      begin
        strRazao := strDataEmBranco
        + '|' + Copy(strHistorico, 1, 54)
        + '|';// + #13 + #10;
{        Put #1, , strRazao }
        Writeln(ArquivoTexto,strRazao);
        strRazao := ''
      end
      Else //'Antigo mantido 17/09/2002
      begin
        strRazao := dtaData //CDate(dtaData)
         +  '|' + Copy(strHistorico, 1, 54)
         +  '|';// + #13 + #10;
{        Put #1, , strRazao }
        Writeln(ArquivoTexto,strRazao);
        strRazao := '';
      End;
      //'>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>

      strHistorico := Copy(strHistorico, 55, 108);
      intTamCampo := intTamHistor - Length(strHistorico);
      //.........................
      intTamCampo := intTamHistor - Length(strHistorico);
      If intTamCampo >= 0 Then
      begin
        strHistorico := strHistorico + StringOfChar('.',intTamCampo);
      End;
      //'........................
    End;// If
    //'--------------- contra partida -----------------------
    //'Primeira Formula = direto
    //'Quarta Formula = campo naoprimeiraformula e asterisco
    lngCodRed := StrToInt(strCodRed);
    If lngCodRed = DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('debitoreduzido').AsInteger Then
    begin
      strDeb_Cred := 'D';
      If Trim(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('creditolongo').AsString) = '*' Then
      begin
        strContraPartida := '*' + Trim(IntToStr(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('naoprimeiraFormula').AsInteger));
      end
      Else
      begin
        strContraPartida := Trim(IntToStr(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('creditoreduzido').AsInteger));
      End;
    end
    Else
    begin
      If lngCodRed = DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('creditoreduzido').AsInteger Then
      begin
        strDeb_Cred := 'C';
        If Trim(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('debitolongo').AsString) = '*' Then
        begin
          strContraPartida := '*' + Trim(IntToStr(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('naoprimeiraFormula').AsInteger));
        end
        Else
        begin
          strContraPartida := Trim(IntToStr(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('debitoreduzido').AsInteger));
        End;
      end
      Else
      begin
        strRazao := 'Erro - Impossivel continuar gerar o Razao: Vide, em Lan�amentos, a clave ' + IntToStr(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('clave').AsInteger) +
                    ' onde o Codigo Reduzido n�o corresponde ao Codigo de Classifica��o do Plano de Contas, no D�bito ou no Cr�dito';
        Writeln(ArquivoTexto,strRazao);
        strDeb_Cred := 'X';
        CloseFile(ArquivoTexto);
        Exit;
      End
    End;
    intTamCampo := 0;
    intTamCampo := intTamContraPartida - Length(strContraPartida);
    If intTamCampo > 0 Then
    begin
      strContraPartida := StringOfChar(' ',intTamCampo) + strContraPartida;
    end
    Else
    begin
      strContraPartida := strContraPartida; //?
    End;

    //------------- Clave --------------------------------
    strClave    := Trim(IntToStr(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('clave').AsInteger));
    intTamCampo := intTamClave - Length(strClave);
    strClave    := StringOfChar(' ',intTamCampo) + strClave;
    //'----------- Debito e Credito ------------------------

    If strDeb_Cred = 'D' Then
    begin
      varDebito  := DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('valordebito').AsCurrency;
      varCredito := 0;
    end
    Else
    begin
      If strDeb_Cred = 'C' Then
      begin
        varDebito  := 0;
        varCredito := DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('valorcredito').AsCurrency;
      end
      Else
      begin
         strRazao := 'Erro Impossivel: Deb_Cred = ' + strDeb_Cred;
         Writeln(ArquivoTexto,strRazao);
         CloseFile(ArquivoTexto);
         Exit;
      End;
    End;
    //' 16/02/2000 mudar aqui para nao aparecer 0,00 - idem impressora grafica
    If varDebito = 0 Then
    begin
       strDebito := ' ';
    end
    Else
    begin
       strDebito := Format('%16.2n', [varDebito]); //Format(varDebito, "Standard")
    End;

    intTamCampo := 0;
    intTamCampo := intTamMoeda - Length(strDebito);
    strDebito   := StringOfChar(' ',intTamCampo) + strDebito;
    If varCredito = 0 Then
    begin
      strCredito := ' ';
    end
    Else
    begin
      strCredito := Format('%16.2n', [varCredito]);
    End;

    intTamCampo := 0;
    intTamCampo := intTamMoeda - Length(strCredito);
    strCredito := StringOfChar(' ',intTamCampo) + strCredito;
    //------------------ Saldos  e letra D ou C ----------
    varSaldo := varSaldo + varDebito - varCredito;
    If (Copy(strContaRazao, 1, 1) = '1') Or
       (Copy(strContaRazao, 1, 1) = '3') Or
       (Copy(strContaRazao, 1, 1) = '5') Or
       (Copy(strContaRazao, 1, 1) = '7') Or
       (Copy(strContaRazao, 1, 1) = '9') Then
    begin
       strLado := 'A';
       If varSaldo >= 0 Then
       begin
         strLetraDC := 'D'
       end
       Else
       begin
         strLetraDC := 'C';
       End;
    end
    Else
    begin
       strLado := 'P';
       If varSaldo >= 0 Then
       begin
         strLetraDC := 'D';
       end
       Else
       begin
         strLetraDC := 'C';
       End;
    End;
    varTempor   := varSaldo;
    If strLado  = 'P' Then
    begin
      varTempor := varTempor * -1;
    End;

    strSaldo    := Format('%16.2n', [varTempor]);
    intTamCampo := 0;
    intTamCampo := intTamMoeda - Length(strSaldo);
    strSaldo    := StringOfChar(' ',intTamCampo) + strSaldo;

    //'====================== formar texto =================
    If strHistLongo = 'S' Then
    begin
      strHistLongo := 'N';
      strRazao := '';
      //'.....................................
      strRazao := StringOfChar(' ',10)
           + '|' + strHistorico
           + '|' + strContraPartida
           + '|' + strClave
           + '|' + strDebito
           + '|' + strCredito
           + '|' + strSaldo
           + ' ' + strLetraDC
           + '|';
           //+ #13 + #10;
{      Put #1, , strRazao}
      Writeln(ArquivoTexto,strRazao);
      strRazao := '';
      //'GoSub avancaLinha
      //'>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
    end
    Else
    begin
      strRazao := '';
      //'.....................................
      If strDataGuardada = strDataCopiada Then
      begin
        strRazao := strDataEmBranco
           + '|' + strHistorico
           + '|' + strContraPartida
           + '|' + strClave
           + '|' + strDebito
           + '|' + strCredito
           + '|' + strSaldo
           + ' ' + strLetraDC
           + '|';
           //+ #13 + #10;
      end
      Else
      begin
        //'-------------- texto original anterior
        strRazao := dtaData //CDate(dtaData)
           + '|' + strHistorico
           + '|' + strContraPartida
           + '|' + strClave
           + '|' + strDebito
           + '|' + strCredito
           + '|' + strSaldo
           + ' ' + strLetraDC
           + '|';
           //+ #13 + #10;
      End;
{      Put #1, , strRazao }
      Writeln(ArquivoTexto,strRazao);
      strRazao := '';
      //'>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>

    End;
    //'--------------------------------------
    DataModule1AuxiliarCLX.ClientDataSetLancamSecund.Next;
   End; //Wend

//******************************************************************************

   CloseFile(ArquivoTexto);


  //'----------------------------------------------------
  //Printer.KillDoc
  //Exit Sub
  (*
  //'------------------- avancaLinha
  avancaLinha:
  intContaLinhas = intContaLinhas + 1
  If intContaLinhas > intMaxLinhas Or _
     PrimeiraPagina = 1 Then

    intContaLinhas = 0
      'GoSub cabecalho
    '===================================================
    intNumPag = intNumPag + 1
     '>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
    ''strRazao = ""
     If PrimeiraPagina = 1 Then
        PrimeiraPagina = 0
        strRazao = strRazao & Chr(13) & Chr(10)
     Else
       If intMaxLinhas = 60 Then
         strRazao = strRazao & Chr(12) & Chr(13) & Chr(10)
       Else
         strRazao = strRazao & Chr(13) & Chr(10)
       End If

     End If

     strRazao = strRazao _
     & strNomeEmpresa _
     & String(5, " ") _
     & "  RAZAO  " & String(15, " ") _
     & "PERIODO DE " & CDate(datPlanCont.Recordset("datainic")) _
     & " ATE " & CDate(datPlanCont.Recordset("datafin")) _
     & String(7, " ") & "PAG. " _
     & Str(intNumPag) & Chr(13) & Chr(10) _
     & Chr(13) & Chr(10) _
     & "   DATA   " _
     & String(10, " ") & "HISTORICO" _
     & String(31, " ") & "CONTRAPARTIDA" _
     & String(1, " ") & "CHAVE" _
     & String(10, " ") & "DEBITO" _
     & String(9, " ") & "CREDITO" _
     & String(11, " ") & "SALDO" & Chr(13) & Chr(10) _
     & Chr(13) & Chr(10)

     Put #1, , strRazao
     strRazao = ""
     '>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
     If PrimeiraPagina = 0 Then
       If intMaxLinhas = 60 Then
          intContaLinhas = 6
       Else
          intContaLinhas = 5
       End If
     Else
       intContaLinhas = 5
     End If

  '===================================================
  End If
*)

*/