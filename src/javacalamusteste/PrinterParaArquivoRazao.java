package javacalamusteste;

//  PrinterParaArquivoRazao   //06-02.2006

// Decompiled by Jad v1.5.8f. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:     PrinterParaArquivoRazao.java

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

//........................................


public class   PrinterParaArquivoRazao
{
    Connection conn                = null;
    String strConsultaSQL          = "";
    String strLinhaDeFiltragem     = "";
    String strNomeDaImpressora     = "";
    String strDiarioNumero         = "";
    String strLinha                = "";
    String strLinhaRazao           = "";
    String strCabecalhoPlanoContas = "";  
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


    boolean bolPrimeiraPagina  = true;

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
    public   PrinterParaArquivoRazao()
    {
      nfCur.setMinimumFractionDigits(2);
    }

    //--------------------------------------------------------
    public void setOutSize(int lin, int col)
    {
        page = new String[lin][col];
    }

    public void printCharAtCol(int lin, int colunaIn, int colunaEnd, String text)
    {
        for(int i = 0; i < colunaEnd; i++)
        {
            if(i >= colunaIn - 1 && i <= colunaEnd - 1)
            { 
                page[lin - 1][i] = text;
            }
        }
    }

    public void printCharAtLin(int linhaIn, int linhaEnd, int coluna, String text)
    {
        for(int i = 0; i < linhaEnd; i++)
        {
            if(i >= linhaIn - 1 && i <= linhaEnd - 1)
            {
                page[i][coluna - 1] = text;
            }
        }
    }

    public void printTextLinCol(int lin, int coluna, String text)
    {
        //System.out.println("*" + text);
        for(int i = 0; i < coluna; i++)
        {
            if(i == coluna - 1)
            {
                page[lin - 1][i] = text;
            }
        }
    }

    public void printCharAtLinCol(int linIn, int linEnd, int colunaIn, int colunaEnd, String text)
    {
        for(int i = 0; i < linEnd; i++)
        {
            if(i < linIn - 1 || i > linEnd - 1)
            { 
                continue;
            }
            for(int c = 0; c < colunaEnd; c++)
            {
                if(c >= colunaIn - 1 && c <= colunaEnd - 1)
                {
                    page[i][c] = text;
                }
            }
        }

    }

    //----------------------------- toPrinter --------------------------------
    public void toPrinter(String printerName)
    {
        String strTexto = "";
        String strTemporario = "";

        //System.out.println("toPrinter Antes: page.length " + page.length);
        try
        {
            FileOutputStream fo = new FileOutputStream(printerName, true);              //printerName);

            for(int i = 0; i < page.length; i++)
            {
                for(int b = 0; b < page[i].length;)
                {
                    String tmp = page[i][b];
                    strTexto += tmp;
                    if(tmp != null && !tmp.equals(""))
                    {
                        int size = tmp.length();
                        b += size;
                        fo.write(tmp.getBytes());
                    } 
                    else
                    {
                        b++;
                    }
                }
                if(strTexto.trim().equals("") ){continue;}
                fo.write("\n".getBytes());

                strTexto = "";
            }
            fo.flush();
            fo.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        //System.out.println(strTemporario);       
        //System.out.println("toPrinter Depois: page.length " + page.length);
    }
    //--------------------------------------------------------  ootoo
    public void toPrinterUltimaPagina(String printerName)
    {
        String strTexto = "";
        //System.out.println("toPrinterUltimaPagina Antes");
        try
        {
            FileOutputStream fo = new FileOutputStream(printerName, true);              //printerName);

            for(int i = 0; i < page.length; i++)
            {
                for(int b = 0; b < page[i].length;)
                {
                    String tmp = page[i][b];

                    strTexto += tmp;
                    //System.out.print("|" + tmp);
                    if(tmp != null && !tmp.equals(""))
                    {
                        int size = tmp.length();
                        b += size;
                        fo.write(tmp.getBytes());
                    } 
                    else
                    {
                        //fo.write("$".getBytes());
                        b++;
                    }
                }
                if(strTexto.trim().equals("") ){break;}
                fo.write("\n".getBytes());
                strTexto = "";
            }
            fo.flush();
            fo.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

    }

    //--------------------------------------------------------
    public void avancarLinha(String printerName)
    {
        try
        {
           FileOutputStream fo = new FileOutputStream(printerName, true);//  printerName);
           fo.write(" \n".getBytes());
           fo.flush();
           fo.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }   
    //-------------------------------------------------------- 
    //--------------------------------------------------------
    public void avancarPagina(String printerName)
    {
        try
        {
           FileOutputStream fo = new FileOutputStream(printerName, true);//  printerName);
           fo.write(" \f".getBytes());
           fo.flush();
           fo.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }   
    //----------------------------------------------------------
    public void  criarArquivoTexto(String printerName)
    {
        try
        {
           FileOutputStream fo = new FileOutputStream(printerName); //printerName, true);//  
           fo.write("".getBytes());
           fo.flush();
           fo.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    //--------------------------------------------------------

    public String alinharADireita(int tamCampo, String text)
    {
        int spaces = tamCampo - text.length();
        String newText = "";
        for(int i = 0; i < spaces; i++)
            newText = newText + " ";

        return newText + text;
    }

    public String alinharAEsquerda(int tamCampo, String text)
    {
        int spaces = tamCampo - text.length();
        String newText = "";
        for(int i = 0; i < spaces; i++)
            newText = newText + " ";

        return text + newText;
    }

    public String centralizar(int tamCampo, String text)
    {
        int spaces = tamCampo - text.length() / 2;
        String newText = "";
        for(int i = 0; i < spaces; i++)
            newText = newText + " ";

        return newText + text + newText;
    }
    //----------------------- iLinhasMaiorQueQuantLinhas -------
    public int seILinhasMaiorQueQuantLinhas() 
    {
      int intErro = 0;     
      //................................................
      if(intILinhas > intQuantLinhas)
      {
        toPrinter(strNomeDaImpressora); 
        intILinhas = 1;
        limparPage(intQuantLinhas, intQuantColunas);
        avancarPagina(strNomeDaImpressora);
//        intErro = montarCabecalhoRazao(conn, strNomeDaImpressora); 
      }
      //................................................ 
      return intErro; 
    }
    //---------------------- ultimaPagina ---------------------
    public int ultimaPagina()
    {
      int intErro = 0;     
      //................................................
      if(intILinhas > intQuantLinhas)
      {
        toPrinter(strNomeDaImpressora); 
        toPrinterUltimaPagina(strNomeDaImpressora);
        intILinhas = 1;
        limparPage(intQuantLinhas, intQuantColunas);
        avancarPagina(strNomeDaImpressora);
        intErro = montarCabecalhoRazao(conn, strNomeDaImpressora); 
      }
      else
      {
        toPrinter(strNomeDaImpressora); 
        //toPrinterUltimaPagina(strNomeDaImpressora);
        intILinhas = 1;
        limparPage(intQuantLinhas, intQuantColunas);
      }
      //................................................ 

      return intErro; 

    }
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
       seILinhasMaiorQueQuantLinhas();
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

          //System.out.println("strContraPartida: " + strContraPartida);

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
          //System.out.println("strvalorcredito: " + strvalorcredito + " strvalorcredito: " + strvalorcredito);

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
          //System.out.println("strLinhaRazao.length(): " + strLinhaRazao.length());
          //System.out.println(strLinhaRazao);
       printTextLinCol(intILinhas, 1,strLinhaRazao); 
       
       intILinhas += 1;
       seILinhasMaiorQueQuantLinhas();

       //................................................

       //................................................
       //    seILinhasMaiorQueQuantLinhas();
      //................................................
      return intErro;

  } //Fim linhasDoDiario
  //====================================================================================



    //------------------------------ main ----------------------------------
    public static void main(String args[])
    {
        int intQuantLinhas  = 60;
        int intQuantColunas = 132;

        Connection conn = null; 
        int intCriterio = 0;

        PrinterParaArquivoRazao paraArquivo = new  PrinterParaArquivoRazao();

        //---------------- testes -------------------------- 
        //paraArquivo.processarImpressaoMatricialParaArquivo(
        //  conn        , // Connection  con           ,
        //  "01.08.2000", // String strDataInicial     ,
        //  "31.08.2000", // String strDataFinal       ,
        //  1           , // int    intDiarioNumero    ,
        //  1           , // int    folhaInicial       ,
        //  //int    intTipoImpressao , // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
        //  60          , // int    intMaxLinhas       ,  
        //  0           , //int    intImprimirDataHoje, // 0 = nao;         1 = sim;
        //  0             //int    intOrigem            // 0 = Lancamentos; 1 = LancamAux;
        //);

        String strContasSelecionadas = " and (codigodeclassificacao like '2.01.05%') ";

        paraArquivo.processarImpressaoMatricialParaArquivo(
          conn        , // Connection  con                  ,
          strContasSelecionadas, // String      strContasSelecionadas,
          1           , // int         intCriterio          , // 0= Todas as contas; 1= contas selecionadas
          60          , // int         intMaximoLinhas      ,
           0          , // int         intMovimentoZero     , // 0 = N�o; 1 = Sim;
           0          , // int         intAvancarPagina     , // 0 = N�o; 1 = Sim;
           1            // int         intImprimirHoje      , // 0 = N�o; 1 = Sim;
          );

        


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

     try
     {
           FileOutputStream fo = new FileOutputStream(strNomeDaImpressora, true); //printerName);
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
//           byte bytMontar[] = strmontarCabecalhoRazao.getBytes(null);  
//           fo.write(bytMontar);
           fo.write(" \n".getBytes());
           //-----------------------------------
//           byte bytMontarDataHoje[] = strLinhaDataHoje.getBytes(null); //strDataHoje.getBytes(null);
//           fo.write(bytMontarDataHoje);
           fo.write(" \n".getBytes());
           //-----------------------------------
//           byte bytMontarTitulos[] = strMontarTitulos.getBytes(null);
//           fo.write(bytMontarTitulos);
           fo.write(" \n".getBytes());
           fo.flush();
           fo.close();
        
     }
     catch(Exception e)
     {
            e.printStackTrace();
     }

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
       //intILinhas += 1;
       seILinhasMaiorQueQuantLinhas();
       //................................................

      try
      {
           FileOutputStream fo = new FileOutputStream(strNomeDaImpressora, true); //printerName);
       //................................................
       intILinhas += 1;
       seILinhasMaiorQueQuantLinhas();
       //................................................
           //------------------------------------
//           byte bytMontarTotais[] = strLinhaDoTotal.getBytes(null);  
//           fo.write(bytMontarTotais);
       //................................................
       intILinhas += 1;
       seILinhasMaiorQueQuantLinhas();
       //................................................

           //-----------------------------------
           fo.flush();
           fo.close();
      }
      catch(Exception e)
      {
            e.printStackTrace();
      }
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
        seILinhasMaiorQueQuantLinhas();
        //................................................

        strLinha = strLinhaDoTotal;
        printTextLinCol(intILinhas, 1,strLinha); intILinhas += 1;
        //................................................
        seILinhasMaiorQueQuantLinhas();
        //................................................
        strLinha = strLinhaDaData;
        printTextLinCol(intILinhas, 1,strLinha); intILinhas += 1;
        //................................................
        seILinhasMaiorQueQuantLinhas();
        //................................................
        //strLinha = " ";
        //printTextLinCol(intILinhas, 1,strLinha); intILinhas += 1;
      }
      catch(Exception e)
      {
            e.printStackTrace();
      }
      //TESTAR NOVAMENTE AVANCO DE PAGINA       

          //--------------- Fim gravar Linha da Data---------------------
    } //Fim datas diferentes

    strDataAnterior = strDataAtual.trim();
    return strDataAnterior;

  } //Fim gerarLinhaDaData
  //-------------------------------------------------------------------



  //########################################################################

  //......................... Para dentro de Arquivo .......................

  public int processarImpressaoMatricialParaArquivo(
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
    intQuantLinhas       = intMaxLinhas; // - 5; //6; //54; //60;
    intQuantColunas      = 132;
   
    intDataHojeImprime   = intImprimirHoje;

    //this.strDiarioNumero = strDiarioNumero;
    strCabecalhoPlanoContas = "";  
    UCalamGeral  calamgeral = new UCalamGeral();

    UPlanoContas planodecontas   = new UPlanoContas();

    //------------------------------------------------------------------ o111o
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
     //System.out.println(strConsultaSQL);
    //-------------------------------------------------------------------

    setOutSize(intQuantLinhas,intQuantColunas);
    UCalamGeral calamGeral = new UCalamGeral();

    strNomeDaImpressora = "RazaoXX.txt";//"LPT1";//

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

    try  //try rs
    {
      Statement stm = conn.createStatement();
      ResultSet rs = stm.executeQuery(strConsultaSQL); //strLinhaDeFiltragem);

      criarArquivoTexto(strNomeDaImpressora);

      intILinhas = 1;

      strDataAtual      = "";
      strDataAnterior   = "";
      String  strLinhaDaData    = "";
      String  strLinhaDoTotal   = "";
      bolPrimeiraPagina = true;

      intErro =     montarCabecalhoRazao(  
         conn               ,
         strNomeDaImpressora
       );

      limparPage(intQuantLinhas, intQuantColunas);
       //....................................................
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

       intILinhas = intILinhas + 1;

       seILinhasMaiorQueQuantLinhas();
       ultimaPagina();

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

    return intErro;

  } //Fim processarImpressaoMatricialParaArquivo
//==============================================================
   public int gravarInicioDaConta(
     String strNomeDaImpressora,
     String strinicial,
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

      double dblstrinicial      = Double.parseDouble(strinicial);
      double dblSaldo           = dblstrinicial; 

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
     try
     {
       FileOutputStream fo = new FileOutputStream(strNomeDaImpressora, true); //printerName);
       fo.write(" \n".getBytes());
//       byte bytMontar[] = strInicioDaConta.getBytes(null);  
//       fo.write(bytMontar);
       //.....................................................
       intILinhas = intILinhas + 1;
       seILinhasMaiorQueQuantLinhas();
       //.....................................................
       fo.write(" \n".getBytes());
       //.....................................................
       intILinhas = intILinhas + 1;
       seILinhasMaiorQueQuantLinhas();
       //.....................................................
       fo.write(" \n".getBytes());
       //.....................................................
       intILinhas = intILinhas + 1;
       seILinhasMaiorQueQuantLinhas();
       //.....................................................
       //-----------------------------------
//       byte bytMontarSaldoAnterior[] = strSaldoAnterior.getBytes(null);
//       fo.write(bytMontarSaldoAnterior);
       //.....................................................
       intILinhas = intILinhas + 1;
       seILinhasMaiorQueQuantLinhas();
       //.....................................................
       fo.write(" \n".getBytes());
       //.....................................................
       intILinhas = intILinhas + 1;
       seILinhasMaiorQueQuantLinhas();
       //.....................................................
       fo.write(" \n".getBytes());
       //.....................................................
       intILinhas = intILinhas + 1;
       seILinhasMaiorQueQuantLinhas();
       //.....................................................
       fo.flush();
       fo.close();
     }
     catch(Exception e)
     {
            e.printStackTrace();
     }
     return intErro;

   } //Fim gravarInicioDaConta

//==============================================================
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

  public void limparPage(int intQuantLinhas, int intQuantColunas)
  {
    int intLinhas ;
    int intColunas;

    for(intLinhas = 0; intLinhas < intQuantLinhas; intLinhas++)
    {    
       for(intColunas = 0; intColunas < intQuantColunas ; intColunas++)
       {
          page[intLinhas][intColunas] = "";
       }
    }
  }

  //==============================================================
} //Fim classe
//
//