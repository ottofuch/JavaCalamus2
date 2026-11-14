package javacalamusteste;

//  ImprimeRazaoGrafica   //17-01.2006

// Decompiled by Jad v1.5.8f. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:     ImprimeRazaoGrafica.java

//package br.com.adilson.util;

//import com.sun.image.codec.jpeg.*;
import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.InetAddress;
import java.net.Socket;

//........................................
import java.text.*;
import java.util.*;
import java.util.Date;

import java.sql.*;

import java.awt.event.*;
import javax.swing.*;
//........................................







public class   ImprimeRazaoGrafica
{
  static JFrame      frame  = new JFrame("Printing Example 2");

  static JTextField  text   = new JTextField(40);
  static JButton     button = new JButton("Print...");
  static File        file;
  static Font        font; 
  static FontMetrics fontMetrics;
  static int         fontHeight;
  static int         fontAscent;
    //-------------------------------------------------------------
    int line    = fontAscent; // Pixel line on page
    int contadorGlobalDeLinhas = 0;
    int column  = 0;				// Pixel column on page
    int maxLine = 0; // pageSize.height - fontHeight;
    int topMargin  = 0;			// 1 inch
    int leftMargin = 0;
    int intDataHojeImprimir = 0;
    boolean isTab;					// True when we find a Tab
    boolean bolCabecalho = true; //??
    boolean bolPrimeiraPagina = true;

    int intPagina = 0;

    PrintJob printJob;
    Dimension pageSize; // = new Dimension(printJob.getPageDimension());
    int pageSize_height = 0;
    Graphics    graphics;
    //---------------------------------------------------------------


    Connection conn                = null;
    FileOutputStream fout;


    String strConsultaSQL          = "";
    String strLinhaDeFiltragem     = "";
    String strNomeDaImpressora     = "";
    String strDiarioNumero         = "";
    String strLinha                = "";
    String strLinhaRazao           = "";
    String strCabecalhoRazao       = "";  
    //String strDataAnterior         = ""; 
    //String strcodigoreduzido       = ""; 
    String strContraPartida        = "";     
    String strDebitoOuCredito      = "";
    String strHistorico            = "";
    String strHistorico1           = "";
    String strHistorico2           = "";

    String  strDataAtual      = "";
    String  strDataAnterior   = "";
    String  strLinhaDaData    = "";
    String  strLinhaDoTotal   = "";

    int    intLinhaAtual       = 0;
    int    intILinhas          = 1;
    int    intMaxLinhas        = 0;
    int    intPaginaCorrente   = 0;
    int    intQuantLinhas      = 0;
    int    intQuantColunas     = 0;
    int    intDiarioNumero     = 0;

    double dblSomaDebitos      = 0.0;
    double dblSomaCreditos     = 0.0;
    double dblSaldo            = 0.0;
    double dblSaldoForm        = 0.0;

    String strDataInicio      = "";
    String strDataFim         = "";
    int    intDataHojeImprime =  0;

    private String page[][];
      //--------------------------------------------------------------------
      String strCabecalho     = "";
      String strInicioDaConta = "";     
      String strSaldo         = "";

      NumberFormat nf    = NumberFormat.getInstance();
      NumberFormat nfCur = NumberFormat.getInstance();

      String ansBarraVertical       = "|";      //1
      String ansFimDeLinha          =  "\r\n"; //#13#10';
      String ansUmEspaco            = " ";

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
      //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
      String strCodigoContabilAnterior = "";


      //String strclave               = "";
      //String strdatalancam          = "";
      //String strdebitoreduzido      = "";
      //String strdebitolongo         = "";
      //String strcreditoreduzido     = "";
      //String strcreditolongo        = "";
      //String strvalordebito         = "";
      //String strvalorcredito        = "";
      //String strcodigohistorico     = ""; 
      //String strcomplemento         = ""; 
      //String strnaoprimeiraformula  = "";
      //String strNomeContaDebito     = "";
      //String strNomeContaCredito    = ""; 
      //String strtextocodigohistorio = "";
      //String strHistoricoCompleto   = "";
      //String strinicialFormat       = "";
      //String strLinhaDiario         = "";
      //String strSomaDebitos         = "";
      //String strSomaCreditos        = "";
      //int    intStatusPartida       = 0;
      //----------------------------------------------------------
 
    //----------------------------------------------------------------
    public   ImprimeRazaoGrafica()
    {
      nfCur.setMinimumFractionDigits(2);
    }

    //--------------------------------------------------------
   //===================== Linhas do Razao ==============================

   public int linhasDoRazao( Connection conn)
   {
     UCalamGeral calamgeral = new UCalamGeral();

     String strLinhaDiario        = "";
     String strHistoricoCompleto  = "";
     String strHistoricoCompleto1 = "";
     String strHistoricoCompleto2 = "";
     String strHistoricoDebito1   = "";
     String strHistoricoDebito2   = ""; 
     String strHistoricoCredito1  = "";
     String strHistoricoCredito2  = ""; 

     int    intErro               = 0 ;
     int    intStatusPartida      = 0 ;

       //.....................................................
       intILinhas = intILinhas + 1;
       //seILinhasMaiorQueQuantLinhas();
       //.....................................................



          //---------------- Linhas do Razao --------------------------      

          //   DATA             HISTORICO                               CONTRAPARTIDA CHAVE          DEBITO         CREDITO           SALDO
          //10/04/2000|Pago a Rainha Supermercados Ltda. nf/000787...........|   392|  2712|               |          48,55|      77.955,15 D|

          strLinhaRazao = "";

                    //  = calamgeral.converterDataJavaParaDDMMAAAA(strdatainic.trim(),".");
          strdatalancam = calamgeral.converterDataJavaParaDDMMAAAA(strdatalancam.trim(), "/");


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
               + strSaldo + " " + strDebitoOuCredito + "|";// + ansFimDeLinha ;
          }
          else
          {
             strHistorico1 = strHistorico.substring(0,54); 
             strHistorico1 += "|      |      |               |               |                 ";
             strHistorico2 = strHistorico.substring(54);
             strHistorico2 = calamgeral.estofarTexto(strHistorico2,".",54,"D");
 
             strLinhaRazao = strdatalancam + "|" + strHistorico1 + "|\r\n" + "          " + "|" + strHistorico2  + "|" + strContraPartida  + "|"
               + strclave + "|" + strvalordebito + "|" + strvalorcredito + "|"
               + strSaldo + " " + strDebitoOuCredito + "|" ;// + ansFimDeLinha ;

             intLinhaAtual += 1;
          }
       //.....................................................
       salvarLinhas(strLinhaRazao); 
       intILinhas += 1;
       //.....................................................
      return intErro;

  } //Fim linhasDoRazao
  //====================================================================================



    //------------------------------ main ----------------------------------
    public static void main(String args[])
    {
        int intQuantLinhas  = 60;
        int intQuantColunas = 132;

      final Connection conn = null; 
        int intCriterio = 0;

        ImprimeRazaoGrafica paraArquivo = new  ImprimeRazaoGrafica();

        //---------------- testes -------------------------- 
    final String strContasSelecionadas = " and (codigodeclassificacao like '1.1.1.001%') ";

    final Connection con = null;
    font = new Font("monospaced", Font.PLAIN, 7);
    //final int intCriterio = 0;
    final ImprimeRazaoGrafica imprimeRazaoGrafica = new ImprimeRazaoGrafica( );

    font = new Font("monospaced", Font.PLAIN, 7);

    text.setEditable(false);
    frame.getContentPane().add(text, "Center");
    text.setText("Press \"Print\" to print"); 
    frame.getContentPane().add(button, "East");
/*
    button.addActionListener(new ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {

        imprimeRazaoGrafica.printRazao(
          conn        , // Connection  con                  ,
          strContasSelecionadas, // String      strContasSelecionadas,
          1           , // int         intCriterio          , // 0= Todas as contas; 1= contas selecionadas
          60          , // int         intMaximoLinhas      ,
           0          , // int         intMovimentoZero     , // 0 = N�o; 1 = Sim;
           0          , // int         intAvancarPagina     , // 0 = N�o; 1 = Sim;
           1            // int         intImprimirHoje      , // 0 = N�o; 1 = Sim;
          );

      }
    });
*/
    frame.pack();
    frame.addWindowListener(new WindowAdapter() 
    {
      public void windowClosing(WindowEvent evt) 
      {
        System.exit(0);
      }
    });
    frame.setVisible(true);
        


    }
    //-----------------------------------------------------------------------   

    //==============================================================
    public int montarCabecalhoRazao(  
       Connection con,
       String strNomeDaImpressora
       )
   {

     String strNomeDaEmpresa    = "";
     String strHistorico        = "";

     String strPag              = "";
     String strNumeroDaPagina   = "";
     String strPulaLinha        = "";
     String strPaginaCorrente   = "";

     String strmontarCabecalhoRazao = ""; 

     int intComprimento         = 0;
     int intI                   = 0;
     int intErro                = 0;

     UParamFix    paramfix      = new UParamFix();
     UCalamGeral  calamgeral    = new UCalamGeral();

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
     intPaginaCorrente = intPaginaCorrente + 1;

     if(intPaginaCorrente > 99999)   
     {
        //801:  TextoDeErro := '801 A pagina inicial tem mais do que 5 d�gitos';
        intErro = 801;
        return intErro;
     }
     else
     {
       strPaginaCorrente = nf.format(intPaginaCorrente); 
       //............................     
       strPaginaCorrente = calamgeral.estofarTexto(strPaginaCorrente,
                              "0", //String strEstofo,
                              5,   //int    intTamanhoMaximo,
                              "A"  //String strLado A ou a = Antes; D ou d = Depois
                              );
     }
     //--------------------------------

/*
1
2Viacao Vera Cruz S.A.                                             RAZAO                 PERIODO DE 01/09/2000 ATE 30/09/2000    PAG.00001
3      (Impresso em 25/11/2005)
4 DATA             HISTORICO                               CONTRAPARTIDA CHAVE          DEBITO         CREDITO           SALDO
5
*/

//System.out.println("Montar Cabecalho - strDataInicio: " + strDataInicio + " strDataFim: " + strDataFim);

     String strLinhaDataHoje = "";
     if(intDataHojeImprime == 1)
     {
       strLinhaDataHoje = calamgeral.obterDAtaDeHoje("/");
     }
     else
     {
       strLinhaDataHoje = "          ";
     }
     //strHistorico = " DIARIO No" + strDiarioNumero + "                                         PAG.";
     strHistorico = " RAZAO                 PERIODO DE " + strDataInicio + " ATE " + strDataFim + "    PAG.";
  
     strPulaLinha   = "\r\n";   //#13#10;

     strmontarCabecalhoRazao = strNomeDaEmpresa  
           + strHistorico + strPaginaCorrente;
     
     //String strDataHoje = " ";
     String strMontarTitulos = " DATA             HISTORICO                               CONTRAPARTIDA CHAVE          DEBITO         CREDITO           SALDO";

//     try
//     {
//           FileOutputStream fo = new FileOutputStream(strNomeDaImpressora, true); //printerName);
//           fo.write(" \n".getBytes());
//           fo.write(" \n".getBytes());
//           byte bytMontar[] = strmontarCabecalhoRazao.getBytes(null);  
//           fo.write(bytMontar);
//           fo.write(" \n".getBytes());
//           //-----------------------------------
//           byte bytMontarDataHoje[] = strLinhaDataHoje.getBytes(null); //strDataHoje.getBytes(null);
//           fo.write(bytMontarDataHoje);
//           fo.write(" \n".getBytes());
//           //-----------------------------------
//           byte bytMontarTitulos[] = strMontarTitulos.getBytes(null);
//           fo.write(bytMontarTitulos);
//           fo.write(" \n".getBytes());
//           fo.flush();
//           fo.close();
//     }
//     catch(Exception e)
//     {
//            e.printStackTrace();
//     }

     return intErro;

  } //Fim montarCabecalhoRazao 
  //--------------------------------------------------------------

  //--------------------------------- gerarLinhaDaData -----------
  public String gerarLinhaDaData(
      //String strdatalancam  , 
      //String strDataAnterior,
      //String strvalordebito ,
      //String strvalorcredito, 
      //int    intQuantLinhas, 
      //int    intQuantColunas, 
      //int    intPaginaCorrente,
      //int    intDiarioNumero,
      boolean bolUltimo       //true == impress�o s� dos totais
      )
  {  

    int    intErro         = 0;

    String strSomaDebitos  = "";
    String strSomaCreditos = "";
    String strDataAtual    = "";
    String strLinhaDaData  = "";
    String strLinhaDoTotal = "";

    UCalamGeral  calamgeral      = new UCalamGeral();

    NumberFormat nf    = NumberFormat.getInstance();
    NumberFormat nfCur = NumberFormat.getInstance();
    nfCur.setMinimumFractionDigits(2);
System.out.println("[" + strdatalancam + "]");

    if(strdatalancam.trim().equals(""))
    {
      System.out.println("[" + strdatalancam + "]");   
      return("Apurar"); 
    }


    //--------------- gravar Linha da Data---------------------
    //                                                               01/10/2000 ****************************************
    strDataAtual = calamgeral.converterDataJavaParaDDMMAAAA(strdatalancam.trim(), "/");


    //................................................
    if(bolUltimo == true)
    {


      strSomaDebitos  = nfCur.format(dblSomaDebitos);
      strSomaCreditos = nfCur.format(dblSomaCreditos);

      strSomaDebitos        = calamgeral.estofarTexto(strSomaDebitos," ",16,"A" );
      strSomaCreditos       = calamgeral.estofarTexto(strSomaCreditos," ",16,"A" );

      strLinhaDoTotal = "                                                                    TOTAL =         "
        + strSomaDebitos + strSomaCreditos; //  + "\r\n";

       //................................................
       //.....................................................
       //salvarLinhas(strLinhaDoTotal); 
       //................................................  
       //intILinhas += 1;
//       seILinhasMaiorQueQuantLinhas();
       //................................................
      //try
      //{
           //FileOutputStream fo = new FileOutputStream(strNomeDaImpressora, true); //printerName);
       //.....................................................
       salvarLinhas(strLinhaDoTotal); 
       //................................................  
       intILinhas += 1;
//       seILinhasMaiorQueQuantLinhas();
       //................................................
           //------------------------------------
           //byte bytMontarTotais[] = strLinhaDoTotal.getBytes(null);  
           //fo.write(bytMontarTotais);
       //.....................................................
       //salvarLinhas(strInicioDaConta); 
       //................................................  
       //................................................
       intILinhas += 1;
//       seILinhasMaiorQueQuantLinhas();
       //................................................

           //-----------------------------------
           //fo.flush();
           //fo.close();
      //}
      //catch(Exception e)
      //{
      //      e.printStackTrace();
      //}

      return strDataAnterior;
    }
    //...............................................



    if(strDataAtual.trim().equals(strDataAnterior.trim()) == true)
    {
      // Imprimir totais de debitos e creditos
      // reiniciar somas de debitos e creditos
      // Imprimir nova linha de data

      dblSomaDebitos  +=  Double.parseDouble(strvalordebito.trim());
      dblSomaCreditos +=  Double.parseDouble(strvalorcredito.trim());

    }
    else
    {
      //System.out.println("Anterior: " + strDataAnterior.trim() + " atual: " + strDataAtual.trim());
      strSomaDebitos  = nfCur.format(dblSomaDebitos);
      strSomaCreditos = nfCur.format(dblSomaCreditos);

      //...........................................................
      //variavel, estofo, tamanho, A ou D
      strSomaDebitos        = calamgeral.estofarTexto(strSomaDebitos," ",16,"A" );
      strSomaCreditos       = calamgeral.estofarTexto(strSomaCreditos," ",16,"A" );

      strDataAtual = calamgeral.converterDataJavaParaDDMMAAAA(strdatalancam.trim(), "/");
      strLinhaDaData = "                                                               "
      + strDataAtual
      + "****************************************";
      //+ "\r\n";

      strLinhaDoTotal = "                                                                    TOTAL =         "
        + strSomaDebitos + strSomaCreditos; //  + "\r\n";

      dblSomaDebitos  =  Double.parseDouble(strvalordebito.trim());
      dblSomaCreditos =  Double.parseDouble(strvalorcredito.trim());             

      try
      {
        if(bolPrimeiraPagina == true)
        {
            strLinhaDoTotal   = " ";
            bolPrimeiraPagina = false;
        }
        //................................................
//        seILinhasMaiorQueQuantLinhas();
        //................................................

        strLinha = strLinhaDoTotal;
       //.....................................................
       salvarLinhas(strLinha); 
       intILinhas += 1;
       //................................................  
//        printTextLinCol(intILinhas, 1,strLinha); intILinhas += 1;
        //................................................
//        seILinhasMaiorQueQuantLinhas();
        //................................................
        strLinha = strLinhaDaData;
       //.....................................................
       salvarLinhas(strLinha); 
       intILinhas += 1;
       //................................................  
//        printTextLinCol(intILinhas, 1,strLinha); intILinhas += 1;
        //................................................
//        seILinhasMaiorQueQuantLinhas();
        //................................................
      }
      catch(Exception e)
      {
            e.printStackTrace();
      }

          //--------------- Fim gravar Linha da Data---------------------
    } //Fim datas diferentes

    strDataAnterior = strDataAtual.trim();

    return strDataAnterior;

  } //Fim gerarLinhaDaData
  //-------------------------------------------------------------------



  //########################################################################

  //......................... Para dentro de Arquivo .......................

  public int printRazao(
     Connection  con           ,
     String      strContasSelecionadas,
     int         intCriterio          , // 0= Todas as contas; 1= contas selecionadas
     int         intMaximoLinhas      ,
     int         intMovimentoZero     , // 0 = N�o; 1 = Sim;
     int         intAvancarPagina     , // 0 = N�o; 1 = Sim;
     int         intImprimirHoje        // 0 = N�o; 1 = Sim;
     )
  {
    int intErro          = 0;
    intMaxLinhas         = intMaximoLinhas;    
    intQuantLinhas       = intMaxLinhas - 5; //6; //54; //60;
    intQuantColunas      = 132;
   
    intDataHojeImprime   = intImprimirHoje;

    //this.strDiarioNumero = strDiarioNumero;
    strCabecalhoRazao = "";  
    UCalamGeral  calamgeral = new UCalamGeral();

    UPlanoContas planodecontas   = new UPlanoContas();

    //-------------------Criar arquivo texto vazio ---------------------
    try
    {
      fout = new FileOutputStream("RazaoGfx.txt", false);
    }
    catch(FileNotFoundException e)
    {
      //"221 Erro ao abrir arquivo de saida RazaoGfx.txt"  
      intErro = 221;
      return(intErro);
    }
    try
    {
      fout.close();
    }
    catch(Exception e)
    {
      System.out.println("erro ao fechar arquivo RazaoGfx.txt");
    }
    //---------------------- Abrir arquivo de saida ---------------------     
    try
    {
      fout = new FileOutputStream("RazaoGfx.txt", true);
    }
    catch(FileNotFoundException e)
    {
      //"221 Erro ao abrir arquivo de saida RazaoGfx.txt"  
      intErro = 221;
      return(intErro);
    }
    //------------------------------------------------------------------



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
    //-------------------------------------------------------------------
    strDataInicio      = planodecontas.obterDataInicial(conn, "."); //strDataInicial.trim();
    strDataFim         = planodecontas.obterDataFinal(conn, "."); //strDataFinal.trim();
    //-------------------------------------------------------------------
    //System.out.println("strDataInicio: " + straDataInicio + " strDataFim: " + strDataFim);
    //----------------------- CRIAR LINHA SQL ---------------------------
    String strConsultaSQL = "select * " ;
   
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
        + " and datalancam between '" + strDataInicio.trim() + "' and '" + strDataFim.trim() + "'";

      if(intMovimentoZero == 0) // 0 = N�o; 1 = Sim;
      {
         strConsultaSQL += 
             " and ( saldinicdeb - saldiniccred != 0 "
           + " or movdeb > 0 "
           + " or movcred > 0 "
           + " or saldfindeb - saldfincred != 0 ) ";
      }
   
     strConsultaSQL += " order by codigodeclassificacao, datalancam ";
    //-------------------------------------------------------------------

    UCalamGeral calamGeral = new UCalamGeral();

    strNomeDaImpressora = "Razao.txt";//"LPT1";//

      //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
      strcodigoreduzido        = "";
      strcodigodeclassificacao = "";
      strnomedaconta           = ""; 
      strdatainic              = ""; 
      strdatafin               = "";
      strinicial               = "";
      strmovdeb                = "";
      strmovcred               = ""; 
      strfinal                 = ""; 
      strclave                 = "";
      strdatalancam            = "";
      strdebitoreduzido        = "";
      strdebitolongo           = "";
      strcreditoreduzido       = "";
      strcreditolongo          = "";
      strvalordebito           = "";
      strvalorcredito          = "";
      strcodigohistorico       = ""; 
      strcomplemento           = ""; 
      strnaoprimeiraformula    = "";
      strtextocodigohistorio   = "";

      strinicialFormat         = "";
      //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
      strCodigoContabilAnterior = "";
System.out.println("***1***");
    try  //try rs
    {
      Statement stm = conn.createStatement();
      ResultSet rs = stm.executeQuery(strConsultaSQL); //strLinhaDeFiltragem);

      intILinhas = 1;

      strDataAtual      = "";
      strDataAnterior   = "";
      String  strLinhaDaData    = "";
      String  strLinhaDoTotal   = "";
      bolPrimeiraPagina = true;

      //intErro =     montarCabecalhoRazao(  
      //   conn               ,
      //   strNomeDaImpressora
      // );

       while (rs.next()) 
       {
          //============================================================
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
          //============================================================
          //strDataAtual = calamgeral.converterDataJavaParaDDMMAAAA(strdatalancam.trim(), "/");
          //--------------- gravar Linha da Data---------------------
          // N�o aplicado strDataAnterior = gerarLinhaDaData(false);
          //---------------------------------------------------------- 

          strdatainic = calamgeral.converterDataJavaParaDDMMAAAA(strdatainic.trim(),".");
          strdatafin  = calamgeral.converterDataJavaParaDDMMAAAA(strdatafin.trim(),".");
          //--------------- gravar Inicio da Conta---------------------
          if(strcodigodeclassificacao.trim().equals(strCodigoContabilAnterior.trim()) == true)
          {
            linhasDoRazao(conn);
          }
          else //rondonia
          {
            gravarInicioDaConta(
              strNomeDaImpressora  , //String strNomeDaImpressora,
              strinicial           , //String strinicial,
              strcodigoreduzido    ,
              strcodigodeclassificacao.trim(), //String strcodigodeclassificacao,
              strnomedaconta.trim(), //String strnomedaconta,
              strinicial             //String strSaldoAnterior <==<<
              );
            linhasDoRazao(conn);
          }
          strCodigoContabilAnterior = strcodigodeclassificacao.trim();

          //...............................................

       } //Fim while rs.next()

System.out.println("***2***");

       intILinhas = intILinhas + 1;

       strDataAnterior = gerarLinhaDaData(true);

    } //Fim try rs
    catch(SQLException e)
    {
      System.out.println("SQL Exception... Erro dos Bravos no ImprimeMatricial");
      e.printStackTrace();
    }
    catch (Exception e) 
    {
      System.err.println(e);
      intErro = 2000;
      return intErro;             
    }
    //---------------------------------------------------------------
    imprimeLinhaRazao(conn);

    System.out.println(" - - - - F I M - - - -");


    return intErro;

  } //Fim printRazao

//###########################################################################
  //============================ NOVO ==================================================
  public int imprimeLinhaRazao(
    Connection con
    ) 
  {
    int intErro = 0;
    // Print the file content
    text.setText("Imprimindo arquivo ..."); //Printing file...");

    Properties props = new Properties();
		
    //PrintJob 
    PrintJob printJob = Toolkit.getDefaultToolkit().getPrintJob(frame, "Print File", props);

    if (printJob == null) 
    {
      text.setText("Printing cancelled");
      return intErro;
    }

    int printerResolution = printJob.getPageResolution();
    topMargin  = printerResolution;			// 1 inch
    leftMargin = printerResolution/2;		// 0.5 inches
 
    Dimension pageSize = new Dimension(printJob.getPageDimension());
    pageSize.width    -= 2 *leftMargin;
    pageSize.height   -= 2 * topMargin;

    pageSize_height = pageSize.height;
    int intPageSize_Width = pageSize.width;

    try
    {
      String data = "";   
      font        = new Font("monospaced", Font.PLAIN, 7);
      // Set margin and clip
      Graphics graphics = printJob.getGraphics();
      graphics.translate(leftMargin, topMargin);	// Skip margins
      graphics.clipRect(0, 0, pageSize.width, pageSize.height);
      graphics.setFont(font);

      // Get font metrics from the printer graphics
      fontMetrics = graphics.getFontMetrics();
      fontHeight  = fontMetrics.getHeight();
      fontAscent  = fontMetrics.getAscent();

      int line    = fontAscent; // Pixel line on page
      int column  = 0;				// Pixel column on page

      maxLine = pageSize.height - fontHeight;
      int tabGap  = 8 * fontMetrics.stringWidth(" ");
      boolean isTab;					// True when we find a Tab

      file = new File("RazaoGfx.txt");

      BufferedReader bufferedReader = new BufferedReader(new FileReader(file));

      System.out.println("pageSize.width   : " + pageSize.width);
      System.out.println("printerResolution: " + printerResolution);
      System.out.println("pageSize.height  : " + pageSize.height);
      System.out.println("fontHeight       : " + fontHeight);
      System.out.println("maxLine          : " + maxLine);
      System.out.println("line             : " + line);
      System.out.println("contadorGlobalDeLinhas: " + contadorGlobalDeLinhas);
      //-------------- cabecalho pela primeira vez ---------------------
      //int intPagina = 0;

      text.setText("Printing started");
      //........... Primeiro cabecalho ................................
          //------------------------------------------------------------

          strCabecalhoRazao = montarCabecalhoRazao(
             conn //,
             //intPagina
             );
          line = inserirCabecalhoRazao(
                  strCabecalhoRazao,
                  line       ,
                  fontHeight ,
                  fontMetrics,
                  graphics   
                  );

          line += fontHeight; 
          column = 0;
          bolCabecalho = false;

          //------------------------------------------------------------

      while((data = bufferedReader.readLine()) != null)
      {
        //................................................
        if (data.equals("")) 
        {
          data = " ";
        }
        //.................................................
        if (line > maxLine) 
        {
          intPagina += 1;
          //------------------------------------------------------------
          graphics.dispose();                        // Flush page
          graphics = printJob.getGraphics();         // Access to printer
          graphics.translate(leftMargin, topMargin); // Skip margins
          graphics.clipRect(0, 0, pageSize.width, pageSize.height);  //pageSize.width, pageSize.height);
          graphics.setFont(font);
          line = fontAscent;   contadorGlobalDeLinhas = 0;
          column = 0;
          //------------------------------------------------------------

          strCabecalhoRazao = montarCabecalhoRazao(
             conn //,
             //intPagina
             );
          line = inserirCabecalhoRazao(
                  strCabecalhoRazao,
                  line       ,
                  fontHeight ,
                  fontMetrics,
                  graphics   
                  );

          line += fontHeight; 
          column = 0;
          bolCabecalho = false;
          //------------------------------------------------------------
        }//Fim if (line > maxLine
        //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++

        graphics.drawString(data, column, line); //token, column, line);
        line += fontHeight; 
        //===================================================================

      } //Fim while data = readLine() ...


    } //Fim try
    catch(Exception e)
    {
      System.out.println("Excecao ao ler dados do arquivo: " + e); 
    }
    finally
    {
      printJob.end();
      text.setText("Printing completed");
    }
    return intErro;


  } //Fim imprimeLinhaBalancete

  //=============================== FIM NOVO =============================================
    //==============================================================
    public String montarCabecalhoRazao(
       Connection con
       )
   {

     String strNomeDaEmpresa    = "";
     String strHistorico        = "";

     String strPag              = "";
     String strNumeroDaPagina   = "";
     String strPulaLinha        = "";
     String strPaginaCorrente   = "";

     String strmontarCabecalhoRazao = ""; 

     int intComprimento         = 0;
     int intI                   = 0;
     int intErro                = 0;

     UParamFix    paramfix      = new UParamFix();
     UCalamGeral  calamgeral    = new UCalamGeral();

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
     intPaginaCorrente = intPaginaCorrente + 1;

     if(intPaginaCorrente > 99999)   
     {
        //801:  TextoDeErro := '801 A pagina inicial tem mais do que 5 d�gitos';
        intErro = 801;
        return "-801";
     }
     else
     {
       strPaginaCorrente = nf.format(intPaginaCorrente); 
       //............................     
       strPaginaCorrente = calamgeral.estofarTexto(strPaginaCorrente,
                              "0", //String strEstofo,
                              5,   //int    intTamanhoMaximo,
                              "A"  //String strLado A ou a = Antes; D ou d = Depois
                              );
     }
     //--------------------------------

/*
1
2Viacao Vera Cruz S.A.                                             RAZAO                 PERIODO DE 01/09/2000 ATE 30/09/2000    PAG.00001
3      (Impresso em 25/11/2005)
4 DATA             HISTORICO                               CONTRAPARTIDA CHAVE          DEBITO         CREDITO           SALDO
5
*/

//System.out.println("Montar Cabecalho - strDataInicio: " + strDataInicio + " strDataFim: " + strDataFim);

     String strLinhaDataHoje = "";
     if(intDataHojeImprime == 1)
     {
       strLinhaDataHoje = calamgeral.obterDAtaDeHoje("/");
     }
     else
     {
       strLinhaDataHoje = "          ";
     }
     //strHistorico = " DIARIO No" + strDiarioNumero + "                                         PAG.";
     strHistorico = " RAZAO                 PERIODO DE " + strDataInicio + " ATE " + strDataFim + "    PAG.";
  
     strPulaLinha   = "\r\n";   //#13#10;

     strmontarCabecalhoRazao = strNomeDaEmpresa  
           + strHistorico + strPaginaCorrente;
     
     //String strDataHoje = " ";
     String strMontarTitulos = " DATA             HISTORICO                               CONTRAPARTIDA CHAVE          DEBITO         CREDITO           SALDO";

     strmontarCabecalhoRazao = " ^"
        + strmontarCabecalhoRazao + "^"
        + " ^"
        + strLinhaDataHoje  + "^"
        + " ^"
        + strMontarTitulos  + "^"
        + " ^";


     //try
     //{
     //      FileOutputStream fo = new FileOutputStream(strNomeDaImpressora, true); //printerName);
     //      fo.write(" \n".getBytes());
     //      fo.write(" \n".getBytes());
     //      byte bytMontar[] = strmontarCabecalhoRazao.getBytes(null);  
     //      fo.write(bytMontar);
     //      fo.write(" \n".getBytes());
     //      //-----------------------------------
     //      byte bytMontarDataHoje[] = strLinhaDataHoje.getBytes(null); //strDataHoje.getBytes(null);
     //      fo.write(bytMontarDataHoje);
     //      fo.write(" \n".getBytes());
     //      //-----------------------------------
     //      byte bytMontarTitulos[] = strMontarTitulos.getBytes(null);
     //      fo.write(bytMontarTitulos);
     //      fo.write(" \n".getBytes());
     //      fo.flush();
     //     fo.close();
     //   
     //}
     //catch(Exception e)
     //{
     //       e.printStackTrace();
     //}

     return strmontarCabecalhoRazao;



  } //Fim montarCabecalhoRazao
  //--------------------------------------------------------------


//###########################################################################

//==============================================================
   public int gravarInicioDaConta(
     String strNomeDaImpressora,
     String strinic,
     String strcodigoreduzido,
     String strcodigodeclassificacao,
     String strnomedaconta,
     String strSaldoAnterior
     )
   {   //pindaiba
      //--------------- gravar Inicio da Conta---------------------
 
      //1 CONTA:     4   1.1.1.001        NUMERARIOS EM CAIXA
      //2 . 
      //3            SALDO ANTERIOR.......................................................................................      78.003,70 D
      //4 . 
      //...........................................................
      int intErro = 0;      
      double dblstrinicial      = Double.parseDouble(strinic);
      //double dblSaldo           = dblstrinicial; 
      dblSaldo           = dblstrinicial; 
      String strinicialFormat   = "";
      String strDebitoOuCredito = ""; 
      UCalamGeral calamgeral = new UCalamGeral();

      if(dblstrinicial < 0)
      {
        dblstrinicial = dblstrinicial * -1;
      }

      strinicialFormat = nf.format(dblstrinicial);

      if(strinicialFormat.length() < 15)
      {
        strinicialFormat = calamgeral.estofarTexto(strinicialFormat," ",15,"A");
      }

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
      strInicioDaConta = "CONTA: " + strcodigoreduzido + "   " + strcodigodeclassificacao + "   " + strnomedaconta;
      strSaldoAnterior = "           SALDO ANTERIOR......................................................................................." + strinicialFormat + " " + strDebitoOuCredito; 

     //1 strInicioDaConta = "CONTA: " + strcodigoreduzido + " " + strcodigodeclassificacao + strnomedaconta
     //2 "\n"
     //3 strSaldoAnterior = "           SALDO ANTERIOR......................................................................................." + strinicialFormat; //strinicial;
     //4 "\n"
     //................. gravar ...................... 
       //................................................  
       salvarLinhas(" "); 
       intILinhas = intILinhas + 1;
       //.....................................................
       salvarLinhas(strInicioDaConta);
       intILinhas = intILinhas + 1; 
       //................................................  
       salvarLinhas(" "); 
       intILinhas = intILinhas + 1;
       //................................................
       salvarLinhas(" "); 
       intILinhas = intILinhas + 1;
       //................................................  
       salvarLinhas(" "); 
       intILinhas = intILinhas + 1;
       //.....................................................
       salvarLinhas(strSaldoAnterior); 
       intILinhas = intILinhas + 1;
       //................................................  
       salvarLinhas(" "); 
       intILinhas = intILinhas + 1;
       //................................................  
       salvarLinhas(" "); 
       intILinhas = intILinhas + 1;
       //.....................................................

     return intErro;

   } //Fim gravarInicioDaConta

//==============================================================


  //----------------------- salvarLinhas -------------------------------
  public int salvarLinhas(String linhaASalvar)
  {
     int intErro              = 0;
     int intCaractereExportar = 0;

     try
     {
        for(int intK = 0; intK < linhaASalvar.length(); intK++)
        {
          intCaractereExportar = linhaASalvar.charAt(intK); //, intK+1) ;
          fout.write(intCaractereExportar);
        }
        fout.write('\r');
        fout.write('\n');
     }
     catch(IOException e)
     {
       System.out.println("Erro de Arquivo de Saida");
     }


      return intErro;
   }
   //-------------------------------------------------------------------
  //--------------------------------------------------------------
  public int inserirCabecalhoRazao(
    String      strCabecalhoPlanoDeContas,
    int         line,
    int         fontHeight,
    FontMetrics fontMetrics,
    Graphics    graphics  
    )
  {
    int    column   = 0; 
    int    intLen   = strCabecalhoPlanoDeContas.length();
    String strCarac = "";
    int    intI;      
        
    for(intI = 0; intI < intLen; intI++)
    {
       strCarac = strCabecalhoPlanoDeContas.substring(intI,intI + 1);

       if(strCarac.equals("^")) 
       {
         line += fontHeight;
         column = 0;                    
       } //Fim ^
       else
       {
         if(strCarac.equals("\r") || strCarac.equals("\n"))
         {
         }
         else
         {
            if (strCarac.equals("")) 
            {
              strCarac = "***";
            }
            //------------------------------------------------
            int stringWidth;
            stringWidth = fontMetrics.stringWidth(strCarac);
            //-----------------------------------------------
            graphics.drawString(strCarac, column, line);
            column += stringWidth;
          }
       }
    } //Fim for
    return line;
  }


   //-------------------------------------------------------------------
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


  //==============================================================
} //Fim classe

//