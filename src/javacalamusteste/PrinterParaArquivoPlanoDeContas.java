package javacalamusteste;

//  PrinterParaArquivoPlanoDeContas  //24.10.2005
// 

// Decompiled by Jad v1.5.8f. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:     PrinterParaArquivoPlanoDeContas.java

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


public class   PrinterParaArquivoPlanoDeContas
{
    Connection conn            = null;
    String strConsultaSQL      = "";
    String strLinhaDeFiltragem = "";
    String strNomeDaImpressora   = "";

    private String page[][];

    public   PrinterParaArquivoPlanoDeContas()
    {
    }


    public   PrinterParaArquivoPlanoDeContas(Connection con, 
             String strLinhasSql,
             int intMaxLinhas
             )
    {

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
      UCalamGeral calamGeral = new UCalamGeral();

      //------------------------------------------------------------------- 
       int intQuantLinhas  = intMaxLinhas; //60;
       int intQuantColunas = 132;
       setOutSize(intQuantLinhas,intQuantColunas); //60, 132);        
     
       processarImpressaoMatricialParaArquvio(conn, 
           strLinhasSql,
           intMaxLinhas
            );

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


    public void toPrinter(String printerName)
    {
        try
        {
            FileOutputStream fo = new FileOutputStream(printerName, true);              //printerName);

            for(int i = 0; i < page.length; i++)
            {
                for(int b = 0; b < page[i].length;)
                {
                    String tmp = page[i][b];
                    if(tmp != null && !tmp.equals(""))
                    {
                        int size = tmp.length();
                        b += size;
                        fo.write(tmp.getBytes());
                    } 
                    else
                    {
                        fo.write(" ".getBytes());
                        b++;
                    }
                }

                fo.write("\n".getBytes());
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
    //--------------------- experimental ---------------------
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
    //------------------------ experimental ------------------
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

    //------------------------------ main ----------------------------------
    public static void main(String args[])
    {
        int intQuantLinhas  = 60;
        int intQuantColunas = 132;

        String strTipo    = " where (tipodeconta = 'R' or tipodeconta = 'A' or tipodeconta = 'T') ";
        String strLike    = "";
        String strOrderBy = " order by codigoreduzido ";

        String strLinhasSql = "Select * from planodecontas "
          + strTipo + strLike + strOrderBy;

        Connection conn = null; 
        int intCriterio = 0;

         PrinterParaArquivoPlanoDeContas t = new  PrinterParaArquivoPlanoDeContas( 
          conn          , 
          strLinhasSql  ,
          intQuantLinhas);

    }
    //-----------------------------------------------------------------------   

    //==============================================================
    public int montarCabecalhoPlanoContas(
       Connection con,
       int intPaginaCorrente,
       String strNomeDaImpressora
       )
   {

     /*
     Viacao Vera Cruz S.A.                              PLANO DE CONTAS                           PAG.  1
 
     RED TIPO    CLASSIF         NOME                                   GRAU

     0001 R 1................... ATIVO................................... 1
     0002 T 1.1                  CIRCULANTE                               2
     0003 T 1.1.1                CAIXA                                    3
     0004 A 1.1.1.001            NUMERARIOS EM CAIXA                      4
     0005 T 1.1.2                BANCOS                                   3
     0006 A 1.1.2.001            UNIBANCO S.A.-DUQUE DE CAXIAS            4
     */

     String strNomeDaEmpresa    = "";

     String strHistorico        = "";

     String strPag              = "";
     String strNumeroDaPagina   = "";
     String strPulaLinha        = "";
     String strPaginaCorrente   = "";

     String strmontarCabecalhoPlanoContas = "";

     int intComprimento         = 0;
     int intI                   = 0;
     int intErro                = 0;

     UParamFix    paramfix      = new UParamFix();
     UCalamGeral  calamgeral    = new UCalamGeral();
     UPlanoContas  historicos    = new UPlanoContas();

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
     //strHistorico   = " TABELA DE HISTORICOS                           PAG."; 
     strHistorico   = " PLANO DE CONTAS                           PAG."; 

     strPulaLinha   = "\r\n";   //#13#10;

     strmontarCabecalhoPlanoContas = strNomeDaEmpresa 
           + strHistorico + strPaginaCorrente;

     String strMontarTitulos = "RED TIPO    CLASSIF            NOME                                   GRAU";

     try
     {
           FileOutputStream fo = new FileOutputStream(strNomeDaImpressora, true); //printerName);
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
//           byte bytMontar[] = strmontarCabecalhoPlanoContas.getBytes(null); 
//           fo.write(bytMontar);
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
//           byte bytMontarTitulos[] = strMontarTitulos.getBytes(null);
//           fo.write(bytMontarTitulos);
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.flush();
           fo.close();
     }
     catch(Exception e)
     {
            e.printStackTrace();
     }

     return intErro;

  } //Fim montarCabecalhoPlanoContas
  //--------------------------------------------------------------

  //......................... Para dentro de Arquivo .......................
  public int processarImpressaoMatricialParaArquvio(Connection con, 
             String strLinhasSql,
             int intMaxLinhas
             )
  {
    int intErro                  = 0;
    int intPaginaCorrente        = 0;
    int intQuantLinhas           = intMaxLinhas - 6; //54; //60;
    int intQuantColunas          = 132;

    String strCabecalhoPlanoContas = "";
    String strLinha              = "";
    UCalamGeral  calamgeral      = new UCalamGeral();

    strLinhaDeFiltragem = strLinhasSql;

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
    //...........................................................
    UPlanoContas planodecontas = new UPlanoContas();
    if(planodecontas.contarLinhasTabelaPlanoDeContas(conn) < 1)
    {
      System.out.println("206 A tabela PlanoDeContas est� vazia");
      //"206 A tabela PlanoDeContas est� vazia"
      return 206;
   }
   //...........................................................

    String strCodigoReduzido      = "";
    String strTipoDeConta         = "";
    String strCodigoClassificacao = "";
    String strNomeDaConta         = "";
    String strGrauDaConta         = "";

    setOutSize(intQuantLinhas,intQuantColunas);
    UCalamGeral calamGeral = new UCalamGeral();

    strNomeDaImpressora = "RelPCont.txt";

    try  //try rs
    {
      Statement stm = conn.createStatement();
      ResultSet rs = stm.executeQuery(strLinhaDeFiltragem);

      criarArquivoTexto(strNomeDaImpressora);


      intErro = montarCabecalhoPlanoContas(conn , intPaginaCorrente, strNomeDaImpressora);

      limparPage(intQuantLinhas, intQuantColunas);
       //....................................................
       int intILinhas = 1;

       while (rs.next()) 
       {
          strCodigoReduzido      = rs.getString("CODIGOREDUZIDO");
          strTipoDeConta         = rs.getString("TIPODECONTA");
          strCodigoClassificacao = rs.getString("CODIGODECLASSIFICACAO");
          strNomeDaConta         = rs.getString("NOMEDACONTA");
          strGrauDaConta         = rs.getString("GRAU");

          strCodigoReduzido      = strCodigoReduzido.trim();
          strTipoDeConta         = strTipoDeConta.trim();
          strCodigoClassificacao = strCodigoClassificacao.trim();
          strNomeDaConta         = strNomeDaConta.trim();
          strGrauDaConta         = strGrauDaConta.trim();

          strCodigoReduzido = calamgeral.estofarTexto(strCodigoReduzido,
                              "0", //String strEstofo,
                              4,   //int    intTamanhoMaximo,
                              "A"  //String strLado A ou a = Antes; D ou d = Depois
                              );
          strCodigoClassificacao = calamgeral.estofarTexto(strCodigoClassificacao,
                              ".", //String strEstofo,
                              20,   //int    intTamanhoMaximo,
                              "D"  //String strLado A ou a = Antes; D ou d = Depois
                              );
 
          strNomeDaConta = calamgeral.estofarTexto(strNomeDaConta,
                              " ", //String strEstofo,
                              40,   //int    intTamanhoMaximo,
                              "D"  //String strLado A ou a = Antes; D ou d = Depois
                              );

          strLinha = strCodigoReduzido + "  "  +  
                     strTipoDeConta + "  "  + 
                     strCodigoClassificacao + "  "  + 
                     strNomeDaConta + "  "  + 
                     strGrauDaConta;

          intILinhas = intILinhas + 1;


          if(intILinhas > intQuantLinhas)
          {
             toPrinter(strNomeDaImpressora); 
             intILinhas = 1;
             limparPage(intQuantLinhas, intQuantColunas);
             avancarPagina(strNomeDaImpressora);
             intPaginaCorrente += 1; 
             intErro = montarCabecalhoPlanoContas(conn, intPaginaCorrente, strNomeDaImpressora);
          }
          printTextLinCol(intILinhas, 1,strLinha);

      } //Fim while rs.next()

          intILinhas = intILinhas + 1;
          if(intILinhas <= intQuantLinhas)
          {
             toPrinter(strNomeDaImpressora);
             avancarLinha(strNomeDaImpressora);
          }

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

  } //Fim processarImpressaoMatricialParaArquvio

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