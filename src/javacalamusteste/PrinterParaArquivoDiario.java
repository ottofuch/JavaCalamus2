package javacalamusteste;

//  PrinterParaArquivoDiario  //08.02.2006
// 

// Decompiled by Jad v1.5.8f. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:     PrinterParaArquivoDiario.java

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


public class   PrinterParaArquivoDiario
{
    Connection conn            = null;
    String strConsultaSQL      = "";
    String strLinhaDeFiltragem = "";
    String strNomeDaImpressora = "";
    String strDiarioNumero     = "";
    String strLinha            = "";
    String strCabecalhoPlanoContas = "";  

    int intILinhas          = 1 ;
    int intMaxLinhas        = 0 ;
    int intPaginaCorrente   = 0 ;
    int intQuantLinhas      = 0;
    int intQuantColunas     = 0;
    int intDiarioNumero     = 0;

    int intDataHojeImprimir = 0; 

    double dblSomaDebitos     = 0.0;
    double dblSomaCreditos    = 0.0;
    boolean bolPrimeiraPagina = true;

    String strDataAnterior    = "";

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

      String strclave               = "";
      String strdatalancam          = "";
      String strdebitoreduzido      = "";
      String strdebitolongo         = "";
      String strcreditoreduzido     = "";
      String strcreditolongo        = "";
      String strvalordebito         = "";
      String strvalorcredito        = "";
      String strcodigohistorico     = ""; 
      String strcomplemento         = ""; 
      String strnaoprimeiraformula  = "";
      String strNomeContaDebito     = "";
      String strNomeContaCredito    = ""; 
      String strtextocodigohistorio = "";
      String strHistoricoCompleto   = "";
      String strinicialFormat       = "";
      String strLinhaDiario         = "";
      String strSomaDebitos         = "";
      String strSomaCreditos        = "";
      int    intStatusPartida       = 0;
    //----------------------------------------------------------


  
    //----------------------------------------------------------------
    public   PrinterParaArquivoDiario()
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

    //----------------------- toPrinter --------------------------    
    public void toPrinter(String printerName)
    {
        String strTexto = "";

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
//                        fo.write("$".getBytes());
                        b++;
                    }
                } //Fim for
                if(strTexto.trim().equals("") ){continue;}
//12                fo.write(" \r".getBytes());
                fo.write(" \n".getBytes());

                strTexto = "";
            }
            fo.flush();
            fo.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    } //Fim toPrinter

    //--------------------------------------------------------  ootoo
    public void toPrinterUltimaPagina(String printerName)
    {
        String strTexto = "";

        try
        {
            FileOutputStream fo = new FileOutputStream(printerName, true);              //printerName);

            for(int i = 0; i < page.length; i++)
            {
                for(int b = 0; b < page[i].length;)
                {
                    String tmp = page[i][b];

                    strTexto += tmp;
                    //System.out.print(tmp);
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

                //System.out.println(strTexto);
                if(strTexto.trim().equals("") ){break;}
                fo.write(" \r".getBytes());
                fo.write(" \n".getBytes());
                strTexto = "";
                //System.out.println(" ");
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
           fo.write(" \r".getBytes());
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
//        limparPage(intQuantLinhas, intQuantColunas);
        avancarPagina(strNomeDaImpressora);
        intErro = montarCabecalhoDiario(conn, strNomeDaImpressora, intDiarioNumero); 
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
        //toPrinterUltimaPagina(strNomeDaImpressora);
        intILinhas = 1;
//        limparPage(intQuantLinhas, intQuantColunas);
        avancarPagina(strNomeDaImpressora);
        intErro = montarCabecalhoDiario(conn, strNomeDaImpressora, intDiarioNumero); 
      }
      else
      {
        toPrinter(strNomeDaImpressora); 
        //toPrinterUltimaPagina(strNomeDaImpressora);
        intILinhas = 1;
//        limparPage(intQuantLinhas, intQuantColunas);
      }
      //................................................ 
      return intErro; 

    }
   //===================== Linhas do Diario ==============================
   public int linhasDoDiario( Connection conn)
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

     //---------------------------------------------------
     if(Integer.parseInt(strdebitoreduzido.trim()) > 0 )
     { 
       if(Integer.parseInt(strcreditoreduzido.trim()) > 0 )
       { // 1 1 Partida Simples
         intStatusPartida = 11;               
       }
       else //strcreditoreduzido == 0
       { // 1 0  Partida Multipla, lado d�bito
         intStatusPartida = 10;  
       }
     }
     else // strdebitoreduzido == 0
     {
       if(Integer.parseInt(strcreditoreduzido.trim()) > 0 )
       { // 0 1  Partida Multipla, lado credito
         intStatusPartida = 1;
       }
       else //strcreditoreduzido == 0
       { // 0 0  Erro, imposs�vel
         intStatusPartida = 0; // Erro
       }
     }
     //------------------------------------------------------
     strHistoricoCompleto = strtextocodigohistorio.trim() + " " + strcomplemento.trim();
     if(strHistoricoCompleto.length() > 53)
     {  // gravar 2 linhas
        strHistoricoCompleto1 = "      " + strHistoricoCompleto.substring(0,53); // + "\r\n"
        strHistoricoCompleto2 = "      " + calamgeral.estofarTexto(strHistoricoCompleto.substring(53).trim()," ",53,"D" ) 
        + "   ";
     }
     else
     {  // gravar uma linha
       strHistoricoCompleto1 = "      " + calamgeral.estofarTexto(strHistoricoCompleto.trim()," ",53,"D" ) 
       + "   ";
     }

     strHistoricoDebito1   = strHistoricoCompleto1;
     strHistoricoDebito2   = strHistoricoCompleto2; 
     strHistoricoCredito1  = strHistoricoCompleto1;
     strHistoricoCredito2  = strHistoricoCompleto2; 

     intILinhas = intILinhas + 1;
     seILinhasMaiorQueQuantLinhas();

     switch(intStatusPartida)
     {
       case 1: // 0 1  Partida Multipla, lado credito

         strLinhaDiario = 
           "a " + calamgeral.estofarTexto(strNomeContaCredito.trim()," ",40,"D" ) + " " 
            + calamgeral.estofarTexto(strcreditolongo.trim()," ",12,"D" )         + " "
            + calamgeral.estofarTexto(strcreditoreduzido.trim()," ",5,"A" )       + " ";     
            //................................................
            printTextLinCol(intILinhas, 1,strLinhaDiario); intILinhas += 1;
            seILinhasMaiorQueQuantLinhas();
            //................................................
            if(strHistoricoCompleto2.trim().equals(""))
            {
              strHistoricoCredito1 
              += calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" )       + "|"
              +  calamgeral.estofarTexto(strclave.trim()," ",5,"A" )                    + "|"
              +  "              " //+ strvalordebito            + " "
              +  calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalorcredito.trim()))," ",16,"A" ) + " ";
              //................................................
              printTextLinCol(intILinhas, 1,strHistoricoCredito1); intILinhas += 1;
              seILinhasMaiorQueQuantLinhas();
              //................................................

            }
            else
            {
              printTextLinCol(intILinhas, 1,strHistoricoCredito1); intILinhas += 1;
              seILinhasMaiorQueQuantLinhas();
              //................................................
              strHistoricoCredito2 
              += calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" )       + "|"
              +  calamgeral.estofarTexto(strclave.trim()," ",5,"A" )                    + "|"
              +  "              " //+ strvalordebito            + " "
              +  calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalorcredito.trim()))," ",16,"A" ) + " ";
              //................................................
              printTextLinCol(intILinhas, 1,strHistoricoCredito2); intILinhas += 1;
              seILinhasMaiorQueQuantLinhas();
              //................................................

            }
            break;
      case 10: // 1 0  Partida Multipla, lado d�bito

           strLinhaDiario += 
           calamgeral.estofarTexto(strNomeContaDebito.trim()," ",40,"D" )   + "   " //strNomeContaDebito.trim()    + " " 
           + calamgeral.estofarTexto(strdebitolongo.trim()," ",12,"D" )       + " "
           + calamgeral.estofarTexto(strdebitoreduzido.trim()," ",5,"A" )     + " ";
           //................................................
           printTextLinCol(intILinhas, 1,strLinhaDiario); intILinhas += 1;  
           seILinhasMaiorQueQuantLinhas();
           //................................................

           if(strHistoricoCompleto2.trim().equals(""))
           {
              strHistoricoDebito1 
              += calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" ) + "|"
              + calamgeral.estofarTexto(strclave.trim()," ",5,"A" )              + "|"
              + calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalordebito.trim()))," ",16,"A" )  + " "
              + "              "; //+ strvalorcredito      + " ";
              //................................................
              printTextLinCol(intILinhas, 1,strHistoricoDebito1); intILinhas += 1; 
              seILinhasMaiorQueQuantLinhas();             
              //................................................
            }
            else // historico em duas linhas
            {
              //................................................
              seILinhasMaiorQueQuantLinhas();
              //................................................
              printTextLinCol(intILinhas, 1,strHistoricoDebito1); intILinhas += 1;
              seILinhasMaiorQueQuantLinhas();
              //................................................

              strHistoricoDebito2 
              += calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" ) + "|"
              + calamgeral.estofarTexto(strclave.trim()," ",5,"A" )              + "|"
              + calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalordebito.trim()))," ",16,"A" )  + " "
              + "              "; //+ strvalorcredito      + " ";
              //................................................
              printTextLinCol(intILinhas, 1,strHistoricoDebito2); intILinhas += 1;
              seILinhasMaiorQueQuantLinhas();
              //................................................

            }
            break;
      case 11: //partida simples

            strLinhaDiario = //debito
            calamgeral.estofarTexto(strNomeContaDebito.trim()," ",40,"D" )   + "   " //strNomeContaDebito.trim()    + " " 
            + calamgeral.estofarTexto(strdebitolongo.trim()," ",12,"D" )       + " "
            + calamgeral.estofarTexto(strdebitoreduzido.trim()," ",5,"A" )     + " ";
            //................................................
            printTextLinCol(intILinhas, 1,strLinhaDiario); intILinhas += 1;
            seILinhasMaiorQueQuantLinhas();
            //................................................ 

            if(strHistoricoCompleto2.trim().equals(""))
            {
               strHistoricoDebito1 //debito
               += calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" ) + "|"
               + calamgeral.estofarTexto(strclave.trim()," ",5,"A" )              + "|"
               + calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalordebito.trim()))," ",16,"A" )  + " "
               + "              "; //+ strvalorcredito      + " "
               //................................................
               printTextLinCol(intILinhas, 1,strHistoricoDebito1); intILinhas += 1; 
               seILinhasMaiorQueQuantLinhas();               
               //................................................

            }
            else // Historico em 2 linhas
            {
               //................................................
               printTextLinCol(intILinhas, 1,strHistoricoDebito1); intILinhas += 1;
               seILinhasMaiorQueQuantLinhas();
               //................................................           

               strHistoricoDebito2 
               += calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" ) + "|"
               + calamgeral.estofarTexto(strclave.trim()," ",5,"A" )              + "|"
               + calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalordebito.trim()))," ",16,"A" )  + " "
               + "              "; //+ strvalorcredito      + " "
               //................................................
               printTextLinCol(intILinhas, 1,strHistoricoDebito2); intILinhas += 1; 
               seILinhasMaiorQueQuantLinhas();
               //................................................
            }

            strLinhaDiario =  //credito
            "a " + calamgeral.estofarTexto(strNomeContaCredito.trim()," ",40,"D" ) + " " 
            + calamgeral.estofarTexto(strcreditolongo.trim()," ",12,"D" )            + " "
            + calamgeral.estofarTexto(strcreditoreduzido.trim()," ",5,"A" )          + " ";
            //................................................
            printTextLinCol(intILinhas, 1,strLinhaDiario); intILinhas += 1; 
            seILinhasMaiorQueQuantLinhas(); // *** PROBLEMA ***
            //................................................
            if(strHistoricoCompleto2.trim().equals(""))
            {
               strHistoricoCredito1 //"              " 
               += calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" )       + "|"
               + calamgeral.estofarTexto(strclave.trim()," ",5,"A" )                    + "|"
               + "              " //+ strvalordebito            + " "
               + calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalorcredito.trim()))," ",16,"A" ) + " ";
               //................................................
               printTextLinCol(intILinhas, 1,strHistoricoCredito1); intILinhas += 1;
               seILinhasMaiorQueQuantLinhas();
               //................................................
            }
            else  //duas linhas
            {
               printTextLinCol(intILinhas, 1,strHistoricoCredito1); intILinhas += 1;
               seILinhasMaiorQueQuantLinhas();
               //..............................................

               strHistoricoCredito2 
               += calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" )       + "|"
               + calamgeral.estofarTexto(strclave.trim()," ",5,"A" )                    + "|"
               + "              " //+ strvalordebito            + " "
               + calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalorcredito.trim()))," ",16,"A" ) + " ";
               //................................................
               printTextLinCol(intILinhas, 1,strHistoricoCredito2); intILinhas += 1;
               seILinhasMaiorQueQuantLinhas();
               //................................................
            }

            break;  
      case 0:
        default:
           intErro = 1999; 
           return intErro;      

    } //Fim switch intStatusPartida
    //................................................
    seILinhasMaiorQueQuantLinhas();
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

        PrinterParaArquivoDiario paraArquivo = new  PrinterParaArquivoDiario();
 /*
        paraArquivo.processarImpressaoMatricialParaArquivo(
          conn        , // Connection  con           ,
          "01.06.2005", // String strDataInicial     ,
          "07.06.2005", // String strDataFinal       ,
          1           , // int    intDiarioNumero    ,
          1           , // int    folhaInicial       ,
          //int    intTipoImpressao , // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
          60          , // int    intMaxLinhas       ,  
          1           , //int    intImprimirDataHoje, // 0 = nao;         1 = sim;
          0           ,  //int    intOrigem            // 0 = Lancamentos; 1 = LancamAux;
          "Diario.txt"
        );
*/


    }
    //-----------------------------------------------------------------------   

    //==============================================================
    public int montarCabecalhoDiario(  
       Connection con            ,
       //int intPaginaCorrente   ,
       String strNomeDaImpressora,
       int intDiarioNum          //String strDiarioNumero
       )
   {

     intDiarioNumero = intDiarioNum;

     /*
     Viacao Vera Cruz S.A.                            DIARIO No    7                                         PAG.00002
           (Impresso em 05/05/2005)
      NOME DA CONTA    HISTORICO              CLASSIFICACAO CODIGO           GRUPO  CLAVE          DEBITO        CREDITO
                                                               01/09/2000****************************************
     NUMERARIOS EM CAIXA                        1.1.1.001        4 
           Recebido pela venda de passagens                                      0| 6176|       43.414,57               
     a VALE TRANSPORTE                          1.1.4.002       16 
           Recebido pela venda de passagens                                      0| 6176|                     43.414,57 


     SALARIOS A PAGAR                           2.1.4.001      116 
           - Valor ref ferias de Sebastiao Gomes da Silva                        0| 7035|          874,33               
     a FERIAS ANTECIPADAS                       1.1.5.001       21 
           - Valor ref ferias de Sebastiao Gomes da Silva                        0| 7035|                        874,33 
                                                                    TOTAL =               120.425,79      120.425,79
                                                               02/09/2000****************************************
     NUMERARIOS EM CAIXA                        1.1.1.001        4 
           Recebido pela venda de passagens .                                    0| 6199|       33.256,65               
     a VALE TRANSPORTE                          1.1.4.002       16 
           Recebido pela venda de passagens .                                    0| 6199|                     33.256,65 


     */

     String strNomeDaEmpresa    = "";

     String strHistorico        = "";

     String strPag              = "";
     String strNumeroDaPagina   = "";
     String strPulaLinha        = "";
     String strPaginaCorrente   = "";

     String strmontarCabecalhoDiario = ""; 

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
     strDiarioNumero = Integer.toString(intDiarioNumero);

     strDiarioNumero = calamgeral.estofarTexto(strDiarioNumero,
                              "0", //String strEstofo,
                              4,   //int    intTamanhoMaximo,
                              "A"  //String strLado A ou a = Antes; D ou d = Depois
                              );

     //--------------------------------

/*
1
2
3     Viacao Vera Cruz S.A.                            DIARIO No    7                                         PAG.00002
4           (Impresso em 05/05/2005)
5      NOME DA CONTA    HISTORICO              CLASSIFICACAO CODIGO           GRUPO  CLAVE          DEBITO        CREDITO
6
*/
     //strHistorico   = " PLANO DE CONTAS                           PAG.";         //<==<<
     strHistorico = " DIARIO No" + strDiarioNumero + "                                         PAG.";

  
     strPulaLinha   = "\r\n";   //#13#10;

     strmontarCabecalhoDiario = strNomeDaEmpresa  
           + strHistorico + strPaginaCorrente;
     

     //-------------------------------------------
     String strDataHoje = " ";
     if(intDataHojeImprimir > 0)
     {
       strDataHoje = calamgeral.obterDataDeHojeJava();
       strDataHoje = "Impresso em " + calamgeral.converterDataJavaParaDDMMAAAA(strDataHoje, "/");
     }
     //-------------------------------------------

     String strMontarTitulos = " NOME DA CONTA    HISTORICO              CLASSIFICACAO CODIGO           GRUPO  CLAVE          DEBITO        CREDITO";
/*
     try
     {
           FileOutputStream fo = new FileOutputStream(strNomeDaImpressora, true); //printerName);
//           fo.write(" \r".getBytes());
           fo.write(" \n".getBytes());
intILinhas += 1;
           byte bytMontar[] = strmontarCabecalhoDiario.getBytes(null);  
           fo.write(bytMontar);
//           fo.write(" \r".getBytes());
           fo.write(" \n".getBytes());
intILinhas += 1;
           //-----------------------------------
           byte bytMontarDataHoje[] = strDataHoje.getBytes(null);
           fo.write(bytMontarDataHoje);
//           fo.write(" \r".getBytes());
           fo.write(" \n".getBytes());
intILinhas += 1;
           //-----------------------------------
           byte bytMontarTitulos[] = strMontarTitulos.getBytes(null);
           fo.write(bytMontarTitulos);
//           fo.write(" \r".getBytes());
           fo.write(" \n".getBytes());
intILinhas += 1;
           fo.flush();
           fo.close();
        
     }
     catch(Exception e)
     {
            e.printStackTrace();
     }
*/
     return intErro;

  } //Fim montarCabecalhoDiario 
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
       seILinhasMaiorQueQuantLinhas();
       //................................................
/*       
      try
      {
        FileOutputStream fo = new FileOutputStream(strNomeDaImpressora, true); //printerName);
        intILinhas += 1;
        seILinhasMaiorQueQuantLinhas();
        byte bytMontarTotais[] = strLinhaDoTotal.getBytes(null);  
        fo.write(bytMontarTotais);
        intILinhas += 1;
        seILinhasMaiorQueQuantLinhas();
        fo.flush();
        fo.close();
      }
      catch(Exception e)
      {
            e.printStackTrace();
      }
      return strDataAnterior;
    }
*/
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
/*
  public int processarImpressaoMatricialParaArquivo(
     Connection  con           ,
     String strDataInicial     ,
     String strDataFinal       ,
     int    intDiarioNum       ,
     int    folhaInicial       ,
     //int    intTipoImpressao , // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
     int    intMaximoLinhas       ,  
     int    intImprimirDataHoje, // 0 = nao;         1 = sim;
     int    intOrigem          ,  // 0 = Lancamentos; 1 = LancamAux;
     String strONomeDaImpressora 
     )
  {
    int intErro              = 0;
    //int intPaginaCorrente    = 0;
    intMaxLinhas             = intMaximoLinhas;    
    intQuantLinhas           = intMaxLinhas; // - 5; //6; //54; //60; alterado em 13,01,2006
    intQuantColunas          = 132;

    intDataHojeImprimir      = intImprimirDataHoje;
   
    intDiarioNumero          = intDiarioNum; 

//    this.strDiarioNumero         = strDiarioNumero;  cp,
    strCabecalhoPlanoContas      = "";  
    UCalamGeral  calamgeral      = new UCalamGeral();
    ULancamentos lancamentos = new ULancamentos();
    ULancamAux   lancamaux       = new ULancamAux();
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
    if( intOrigem == 0) // 0 = Lancamentos; 1 = LancamAux
    { //Lancamentos
      //----------------------------------------------------
      if(lancamentos.contarLinhasTabelaLancamentos(conn) < 1)
      {
        //JOptionPane.showMessageDialog(null,"A tabela Lancamentos est� vazia");
        //"408 A tabela de Lancamentos est� vazia"
        intErro = 408;
        return intErro;
      }
      //----------------------------------------------------
    }
    else
    { //Lancamaux
      long lngContagemLinhas = 0;
      lngContagemLinhas = lancamaux.contarLinhasTabelaLancamAux(conn, "Select count(clave) from lancamaux");
      if(lngContagemLinhas < 1)
      {
        //"503 A Tabela LANCAMAUX j� est� vazia"
        intErro = 503;
        return intErro;
      }
    } 
    //-------------------------------------------------------------------

    //----------------------- CRIAR LINHA SQL ---------------------------
    String strConsultaSQL = "select * " ;
   
    if( intOrigem == 0) // 0 = Lancamentos; 1 = LancamAux
    {
        strConsultaSQL += " from lancamentos "
         + " where (datalancam between '" + strDataInicial + "' and '" + strDataFinal + "') "
         + " order by datalancam, naoprimeiraformula, clave";

    }
    else
    {
        strConsultaSQL += " from lancamaux "  
        + " order by datalancam, naoprimeiraformula, clave";
    } 
    //-------------------------------------------------------------------
    setOutSize(intQuantLinhas,intQuantColunas);
    UCalamGeral calamGeral = new UCalamGeral();

    strNomeDaImpressora = strONomeDaImpressora.trim();  //"Diario.txt";

    try  //try rs
    {
      Statement stm = conn.createStatement();
      ResultSet rs = stm.executeQuery(strConsultaSQL); //strLinhaDeFiltragem);

      criarArquivoTexto(strNomeDaImpressora);

      intILinhas = 1;

      String  strDataAtual      = "";
      String  strDataAnterior   = "";
      String  strLinhaDaData    = "";
      String  strLinhaDoTotal   = "";
      bolPrimeiraPagina = true;

      intErro =     montarCabecalhoDiario(  
         conn               ,
         //intPaginaCorrente  ,
         strNomeDaImpressora,
         intDiarioNumero  //strDiarioNumero
       );

      limparPage(intQuantLinhas, intQuantColunas);
       //....................................................

       while (rs.next()) 
       {
          //..........................................................................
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
          strNomeContaDebito       = rs.getString("NomeContaDebito");
          strNomeContaCredito      = rs.getString("NomeContaCredito");

          strtextocodigohistorio   = rs.getString("textocodigohistorio");
          strDataAtual = calamgeral.converterDataJavaParaDDMMAAAA(strdatalancam.trim(), "/");
          //--------------- gravar Linha da Data---------------------
          strDataAnterior = gerarLinhaDaData(false);

          //---------------------------------------------------------- 
          linhasDoDiario(conn);
          //...............................................

       } //Fim while rs.next()

//----------------------------------------------------
//System.out.println(
//         "Clave             : " + strclave.trim()               + "\n" +
//         "DataLancam        : " + strdatalancam.trim()          + "\n" +
//         "DebitoReduzido    : " + strdebitoreduzido.trim()      + "\n" +
//         "DebitoLongo       : " + strdebitolongo.trim()         + "\n" +
//         "CreditoReduzido   : " + strcreditoreduzido.trim()     + "\n" +
//         "CreditoLongo      : " + strcreditolongo.trim()        + "\n" +
//         "ValorDebito       : " + strvalordebito.trim()         + "\n" +
//         "ValorCredito      : " + strvalorcredito.trim()        + "\n" +
//         "CodigoHistorico   : " + strcodigohistorico.trim()     + "\n" +
//         "Complemento       : " + strcomplemento.trim()         + "\n" +
//         "NaoPrimeiraFormula: " + strnaoprimeiraformula.trim()  + "\n" +
//         "NomeContaDebito   : " + strNomeContaDebito.trim()     + "\n" +
//         "NomeContaCredito  : " + strNomeContaCredito.trim()    + "\n" +
//         "TextoHistorico    : " + strtextocodigohistorio.trim() + "\n");
//-----------------------------------------------------

       intILinhas = intILinhas + 1;
       seILinhasMaiorQueQuantLinhas();
       ultimaPagina();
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

    return intErro;

  } //Fim processarImpressaoMatricialParaArquivo
*/
   //-------------------------------------------------------------------
/*   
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
*/
/*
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
*/
return "";
  }
  //==============================================================
} //Fim classe
//
