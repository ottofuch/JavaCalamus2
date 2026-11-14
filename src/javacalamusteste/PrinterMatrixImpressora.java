package javacalamusteste;

// PrinterMatrixImpressora.java  //31.01.2006

// Decompiled by Jad v1.5.8f. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:    PrinterMatrixImpressora.java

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


public class  PrinterMatrixImpressora
{
    Connection conn            = null;
    String strConsultaSQL      = "";
    String strLinhaDeFiltragem = "";
    //String strNomeDaImpressora = "";
    String strNomeDaImpressora   = "";

    private String page[][];

    public  PrinterMatrixImpressora()
    {
    }


/* //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
    public  PrinterMatrixImpressora( 
        Connection  con              ,
        int         intTipoImpressora,
        int         intMaxLinhas     ,
        int         intCriterio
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

      try
      {
        strNomeDaImpressora = calamGeral.obterImpressoraMatricial();
      }
      catch(Exception e)
      {
         System.out.println("Erro com obterImpressoraMatricial");
         e.printStackTrace();
      }

      //------------------------------------------------------------------- 
       int intQuantLinhas  = intMaxLinhas; //60;
       int intQuantColunas = 132;
       setOutSize(intQuantLinhas,intQuantColunas); //60, 132);        
       processarImpressaoMatricial(conn, intCriterio); 
    }
*/ //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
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
            FileOutputStream fo = new FileOutputStream(printerName);
            //FileOutputStream fo = new FileOutputStream(printerName, true); //23.08.2005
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
           FileOutputStream fo = new FileOutputStream(printerName);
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

/*        int intQuantLinhas  = 60;
        int intQuantColunas = 132;

        Connection conn = null; 
        int intCriterio = 0;


//        PrinterMatrixImpressora t = new  PrinterMatrixImpressora();
        PrinterMatrixImpressora t = new PrinterMatrixImpressora( 
          conn          , //Connection con              ,
          1             , //int        intTipoImpressora,
          intQuantLinhas, //int        intMaxLinhas     ,
          intCriterio     //int        intCriterio
        );



        //t.processarImpressaoMatricial(conn, intCriterio); 
*/

    }
    //-----------------------------------------------------------------------   

    //==============================================================
    public int montarCabecalhoHistorico(
       Connection con,
       int intCriterio,
       int intPaginaCorrente,
       String strNomeDaImpressora
       )
   {

     String strNomeDaEmpresa    = "";
     String strHistorico        = "";
     String strPag              = "";
     String strNumeroDaPagina   = "";
     String strPulaLinha        = "";
     String strPaginaCorrente   = "";

     String strMontarCabecalhoHistorico = "";

     int intComprimento         = 0;
     int intI                   = 0;
     int intErro                = 0;

     UParamFix    paramfix      = new UParamFix();
     UCalamGeral  calamgeral    = new UCalamGeral();
     UHistoricos  historicos    = new UHistoricos();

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
     strHistorico   = " TABELA DE HISTORICOS                           PAG."; 
     strPulaLinha   = "\r\n";   //#13#10;

     strMontarCabecalhoHistorico = strNomeDaEmpresa 
           + strHistorico + strPaginaCorrente;
/*
     try
     {
           FileOutputStream fo = new FileOutputStream(strNomeDaImpressora); //printerName);
           fo.write(" \n".getBytes());
           byte bytMontar[] = strMontarCabecalhoHistorico.getBytes(null); 
           fo.write(bytMontar);
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.flush();
           fo.close();
     }
     catch(Exception e)
     {
            e.printStackTrace();
     }
*/
     return intErro;

  } //Fim montarCabecalhoHistorico
  //--------------------------------------------------------------

  //.......................................................
  //public int processarImpressaoMatricial(Connection con, int intCriterio)
  public int processarImpressaoMatricial( 
        Connection  con              ,
        int         intTipoImpressora,
        int         intMaxLinhas     ,
        int         intCriterio
        )

  {

    int intErro                  = 0;
    int intPaginaCorrente        = 0;
    String strCabecalhoHistorico = "";
    String strLinha              = "";
    UCalamGeral  calamgeral      = new UCalamGeral();

    //=============================================================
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
      try
      {
        strNomeDaImpressora = calamgeral.obterImpressoraMatricial();
      }
      catch(Exception e)
      {
         System.out.println("Erro com obterImpressoraMatricial");
         e.printStackTrace();
      }

      //------------------------------------------------------------------- 
       int intQuantLinhas  = intMaxLinhas; //60;
       int intQuantColunas = 132;
       setOutSize(intQuantLinhas,intQuantColunas); //60, 132);        

     //=============================================================
     //-----------------------------------------------------
     UHistoricos historicos = new UHistoricos();
     if(historicos.contarLinhasTabelaHistoricos(conn) < 1)
     {
       //"103 A tabela de Historicos esta vazia"
       intErro = 103;
       return intErro;
     }
    //----------------------- Filtrar Tabela --------------
    if(intCriterio == 0)
    {
      strLinhaDeFiltragem = "select * from historicos order by codigohistorico"; 
    }
    else
    {
      if(intCriterio == 1)
      {
        strLinhaDeFiltragem = "select * from historicos order by textohistorico";
      }
      else
      {
         //"814 O Crit�rio s� pode ser ordenar pelo C�digo do Hist�rico ou em Ordem Alfab�tica"
         intErro = 814;
         return intErro;
      }
    }
    //-------------------------------------------------------------------

    String strCodigoHistorico  = "";
    String strTextoHistorico   = "";
    String strNomeDaImpressora = "";

    setOutSize(intQuantLinhas,intQuantColunas);
 
    strNomeDaImpressora = "LPT1";

    try  //try rs
    {
      Statement stm = conn.createStatement();
      ResultSet rs = stm.executeQuery(strLinhaDeFiltragem);

      //strNomeDaImpressora = "testers1.txt"; //"LPT1"; // 
      intErro = montarCabecalhoHistorico(conn, intCriterio, intPaginaCorrente, strNomeDaImpressora);

       //....................................................
       int intI = 1;
       while (rs.next()) 
       {
          strCodigoHistorico       = rs.getString("CODIGOHISTORICO");
          strTextoHistorico        = rs.getString("TEXTOHISTORICO");

          strCodigoHistorico = strCodigoHistorico.trim();
          strTextoHistorico  = strTextoHistorico.trim();

          strCodigoHistorico = calamgeral.estofarTexto(strCodigoHistorico,
                              " ", //String strEstofo,
                              6,   //int    intTamanhoMaximo,
                              "A"  //String strLado A ou a = Antes; D ou d = Depois
                              );

          strLinha = strCodigoHistorico + "  "  + strTextoHistorico; // + "\r\n";

          intI = intI + 1;
          if(intI > intQuantLinhas)
          {
             toPrinter(strNomeDaImpressora);   //"testers1.txt"); //"LPT1"); //
             intI = 1;
             limparPage(intQuantLinhas, intQuantColunas);
             avancarLinha(strNomeDaImpressora);   //"LPT1"); //"testers2.txt"); //
             avancarLinha(strNomeDaImpressora);   //"LPT1"); //"testers2.txt"); //

             intPaginaCorrente += 1; 
             intErro = montarCabecalhoHistorico(conn, intCriterio, intPaginaCorrente, strNomeDaImpressora);
          }
          printTextLinCol(intI, 1,strLinha);

      } //Fim while rs.next()

          intI = intI + 1;
          if(intI <= intQuantLinhas)
          {
             toPrinter(strNomeDaImpressora); //   "LPT1"); //"testers2.txt"); //
             avancarLinha(strNomeDaImpressora); //"LPT1"); //"testers1.txt"); //String printerName);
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

  } //Fim processarImpressaoMatricial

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
