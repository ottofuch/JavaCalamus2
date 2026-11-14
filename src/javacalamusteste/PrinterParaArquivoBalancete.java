package javacalamusteste;

//PrinterParaArquivoBalancete 04-12-2005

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

/*********************** M�todos ****************************************
   ConsultaSQ
   LinhaDeFiltragem
   NomeDaImpressora

   CodigoReduzido
   TipoDeConta
   CodigoDeClassificacao
   NomeDaConta
   SaldoIniciacao
   Grau
   DataInic
   DataFin
   SaldInicDeb
   SaldInicDeb
   InicCred
   MovDeb
   MovCred
   SaldFinDeb
   SaldFinCred

   FileName
   ArquivExport
   Cabecalho
   MaxLinhas
   LinhaAtual
   PaginaAtual

   //================= set e get ===========================
   ConsultaSQ
     public void   setConsultaSQL(String strAConsultaSQL)
     public String getConsultaSQL()
   //------------------------------------------------------------
   LinhaDeFiltragem
     public void   setLinhaDeFiltragem(String strALinhaDeFiltragem)
     public String getLinhaDeFiltragem()
   //------------------------------------------------------------
   NomeDaImpressora
     public void   setNomeDaImpressora(String strONomeDaImpressora)
     public String getNomeDaImpressora()
   //------------------------------------------------------------
   CodigoReduzido
     public void   setCodigoLongReduzido(long lngOCodigoReduzido)
     public long   getLongCodigoReduzido()
   //------------------------------------------------------------
   CodigoReduzido 
     public void   setStringCodigoReduzido(String strOCodigoReduzido)
     public String getStringCodigoReduzido()
   //------------------------------------------------------------
   TipoDeConta
     public void   setTipoDeConta(String strOTipoDeConta)
     public String getTipoDeConta()
   //------------------------------------------------------------
   CodigoDeClassificacao
     public void   setCodigoDeClassificacao(String strOCodigoDeClassificacao)
     public String getCodigoDeClassificacao()
   //------------------------------------------------------------
   NomeDaConta
     public void   setNomeDaConta(String strONomeDaConta)
     public String getNomeDaConta()
   //------------------------------------------------------------
   SaldoIniciacao
     public void   setDoubleSaldoIniciacao(double dblOSaldoIniciacao)
     public double getDoubleSaldoIniciacao()
   //------------------------------------------------------------
   SaldoIniciacao
     public void   setStringSaldoIniciacao(String strOSaldoIniciacao)
     public String getStringSaldoIniciacao()
   //------------------------------------------------------------
   Grau
     public void   setIntGrau(int intOGrau)
     public int    getIntGrau()
   //------------------------------------------------------------
   Grau
     public void   setStringGrau(String strOGrau)
     public String getStringGrau()
   //------------------------------------------------------------
   setDataInic
     public void   setDataInic(String strADataInic)
     public String getDataInic()
   //------------------------------------------------------------
   DataFin
     public void   setDataFin(String strADataFin)
     public String getDataFin()
   //------------------------------------------------------------
   SaldInicDeb
     public void   setDoubleSaldInicDeb(double dblOSaldInicDeb)
     public double getDoubleSaldInicDeb()
   //------------------------------------------------------------
   SaldInicDeb
     public void   setStringSaldInicDeb(String strOSaldInicDeb)
     public String getStringSaldInicDeb()
   //------------------------------------------------------------
   InicCred
     public void   setDoubleSaldInicCred(double dblOSaldInicCred)
     public double getDoubleSaldInicCred()
   //------------------------------------------------------------
   InicCred
     public void   setStringSaldInicCred(String strOSaldInicCred)
     public String getStringSaldInicCred()
   //------------------------------------------------------------
   MovDeb
     public void   setDoubleMovDeb(double dblOMovDeb)
     public double getDoubleMovDeb()
   //------------------------------------------------------------
   MovDeb
     public void   setStringMovDeb(String strOMovDeb)
     public String getStringMovDeb()
   //------------------------------------------------------------
   MovCred
     public void   setDoubleMovCred(double dblOMovCred)
     public double getDoubleMovCred()
   //------------------------------------------------------------
   MovCred
     public void   setStringMovCred(String strOMovCred)
     public String getStringMovCred()
   //------------------------------------------------------------
   SaldFinDeb
     public void   setDoubleSaldFinDeb(double dblOSaldFinDeb)
     public double getDoubleSaldFinDeb()
   //------------------------------------------------------------
   SaldFinDeb
     public void   setStringSaldFinDeb(String strOSaldFinDeb)
     public String getStringSaldFinDeb()
   //------------------------------------------------------------
   SaldFinCred
     public void   setDoubleSaldFinCred(double dblOSaldFinCred)
     public double getDoubleSaldFinCred()
   //------------------------------------------------------------
   SaldFinCred
     public void   setStringSaldFinCred(String strOSaldFinCred)
     public String getStringSaldFinCred()
   //------------------------------------------------------------
   FileName
     public void   setFileName(String strOFileName)
     public String getFileName()
   //------------------------------------------------------------
   ArquivExport
     public void   setansArquivExport(String ansOArquivExport)
     public String getansArquivExport()
   //------------------------------------------------------------
   Cabecalho
     public void   setCabecalho(String strOCabecalho)
     public String getCabecalho()
   //------------------------------------------------------------
   MaxLinhas
     public void   setMaxLinhas(int intAsMaxLinhas)
     public int    getMaxLinhas()
   //------------------------------------------------------------
   LinhaAtual
     public void   setLinhaAtual(int intALinhaAtual)
     public int    getLinhaAtual()
   //------------------------------------------------------------
   PaginaAtual
     public void   setPaginaAtual()
     public int    getPaginaAtual()
   //------------------------------------------------------------

   //========== Metodos Auxiliares =========================
    //--------------------------------------------------------
    public void   setOutSize(int lin, int col)
    public void   printCharAtCol(int lin, int colunaIn, int colunaEnd, String text)
    public void   printCharAtLin(int linhaIn, int linhaEnd, int coluna, String text)
    public void   printTextLinCol(int lin, int coluna, String text)
    public void   printCharAtLinCol(int linIn, int linEnd, int colunaIn, int colunaEnd, String text)
    public void   toPrinter(String printerName)
    public void   avancarLinha(String printerName)
    public void   avancarPagina(String printerName)
    public void   criarArquivoTexto(String printerName)
    public String alinharADireita(int tamCampo, String text)
    public String alinharAEsquerda(int tamCampo, String text)
    public String centralizar(int tamCampo, String text)
    public void   limparPage(int intQuantLinhas, int intQuantColunas)
    public double inverterSinalDeContasPares(
      String strCodigoContabil,
      double curValorOriginal)
    public void ativarConexaoFirebird()

   //=========== M�todos Principais ========================
   // public int    gerarCorpoDoRelatorio(
   //   Connection con,
   //   String strLinhasSQL ,
   //   String strLinhas,
   //   int intTipoImpressao) // 1 - colocar na tela/arquivo; 2 - matricial; 3 - grafica)      

   // public String cabecalho(Connection con, int intNumPag)

    public int processarImpressaoBalancete(
      Connection con,
      int intImprimirNulos,
      int intImprimirDataHoje, 
      int intMaxLinhas,
      int intFolhaInicial,
      int intTipoImpressora,
      String strLinhaDeFiltragem)   

    public int processarLinha(
      Connection con        ,
      int intValoresNules   ,
      int intTipoImpressora , // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
      int intMaxLinhas      ,
      int intPaginaInicial  ,
      int intImprimeDataHoje,
      int intLinhaInicial   ,
      String strDataInicial ,
      String strDataFinal   , 
      String strLinhaDeFiltragemSQL)

    public String montarCabecalhoBalancete( 
      Connection con,
      int    intPaginaCorrente,
      String strDataInicio,
      String strDataFim,
      int    intImprimeDataHoje,
      int    intTipoImpressora
      )



******************************************************************/



//........................................
public class PrinterParaArquivoBalancete
{
   static String etiqueta = "PrinterParaArquivoBalancete.java 01-12-2005";
   Connection conn = null;

   private String strConsultaSQL      = "";
   private String strLinhaDeFiltragem = "";
   private String strNomeDaImpressora = "";

   private String page[][];


   //.........................................
   private long   lngCodigoReduzido        = 0 ; //Integer
   private String strCodigoReduzido        = "";        
   private String strTipoDeConta           = ""; //Char(1)
   private String strCodigoDeClassificacao = ""; //Char(20)
   private String strNomeDaConta           = ""; //Char(40)
   private double dblSaldoIniciacao        = 0 ; //Numeric(12,2)  flag
   private String strSaldoIniciacao        = ""; //Numeric(12,2)  flag
   private int    intGrau                  = 0 ; //SmallInt
   private String strGrau                  = ""; //SmallInt
   private String strDataInic              = ""; //Date
   private String strDataFin               = ""; //Date
   private double dblSaldInicDeb           = 0 ; //Numeric(12,2)          
   private String strSaldInicDeb           = "";
   private double dblSaldInicCred          = 0 ; //Numeric(12,2)
   private String strSaldInicCred          = "";
   private double dblMovDeb                = 0 ; //Numeric(12,2)
   private String strMovDeb                = "";  
   private double dblMovCred               = 0 ; //Numeric(12,2)
   private String strMovCred               = ""; 
   private double dblSaldFinDeb            = 0 ; //Numeric(12,2)
   private String strSaldFinDeb            = "";
   private double dblSaldFinCred           = 0 ;
   private String strSaldFinCred           = "";
   //....................................................
   private String strFileName        = "";
   private String ansArquivExport    = "";
   private String strCabecalho       = "";

   private int    intMaxLinhas       = 0;
   private int    intLinhaAtual      = 0;
   private int    intPaginaAtual     = 1;
   private int    intILinhas         = 1; // 
   private int    intQuantLinhas     = 0; //
   private int    intQuantColunas    = 0; //
   private int    intDataHojeImprime = 0; // 
   private int    intTipoImpressora  = 0; // 

   private int    intPaginaCorrente  = 0;

   //.........................................
   public PrinterParaArquivoBalancete()
   {
   }

   //================= set e get ===========================
   public void setConsultaSQL(String strAConsultaSQL)
   {
     strConsultaSQL = strAConsultaSQL;
   }
   public String getConsultaSQL()
   {
     return strConsultaSQL;
   }
   //-------------------------------------------------------
   public void setLinhaDeFiltragem(String strALinhaDeFiltragem)
   {   
     strLinhaDeFiltragem = strALinhaDeFiltragem;
   }
   public String getLinhaDeFiltragem()
   {   
     return strLinhaDeFiltragem;
   }
   //-------------------------------------------------------
   public void setNomeDaImpressora(String strONomeDaImpressora)
   {
     strNomeDaImpressora = strONomeDaImpressora;
   }
   public String getNomeDaImpressora()
   {
     return strNomeDaImpressora;
   }
   //-------------------------------------------------------
   public void setCodigoLongReduzido(long lngOCodigoReduzido)
   {
     lngCodigoReduzido = lngOCodigoReduzido;
   }
   public long getLongCodigoReduzido()
   {
     return lngCodigoReduzido;
   }
   //-------------------------------------------------------
   public void setStringCodigoReduzido(String strOCodigoReduzido)
   {
     strCodigoReduzido = strOCodigoReduzido;        
   }
   public String getStringCodigoReduzido()
   {
     return strCodigoReduzido.trim();        
   }
   //-------------------------------------------------------
   public void setTipoDeConta(String strOTipoDeConta)
   {
     strTipoDeConta  = strOTipoDeConta; //Char(1)
   }
   public String getTipoDeConta()
   {
     return strTipoDeConta.trim(); //Char(1)
   }
   //-------------------------------------------------------
   public void setCodigoDeClassificacao(String strOCodigoDeClassificacao)
   {
     strCodigoDeClassificacao = strOCodigoDeClassificacao.trim(); //Char(20)
   }
   public String getCodigoDeClassificacao()
   {
     return strCodigoDeClassificacao.trim(); //Char(20)
   }
   //-------------------------------------------------------
   public void setNomeDaConta(String strONomeDaConta)
   {
     strNomeDaConta = strONomeDaConta; //Char(40)
   }
   public String getNomeDaConta()
   {
     return strNomeDaConta.trim(); //Char(40)
   }
   //-------------------------------------------------------
   public void setDoubleSaldoIniciacao(double dblOSaldoIniciacao)
   {
     dblSaldoIniciacao = dblOSaldoIniciacao; //Numeric(12,2)  flag
   }
   public double getDoubleSaldoIniciacao()
   {
     return dblSaldoIniciacao; //Numeric(12,2)  flag
   }
   //-------------------------------------------------------
   public void setStringSaldoIniciacao(String strOSaldoIniciacao)
   {
     strSaldoIniciacao = strOSaldoIniciacao; //Numeric(12,2)  flag
   }
   public String getStringSaldoIniciacao()
   {
     return strSaldoIniciacao; //Numeric(12,2)  flag
   }
   //-------------------------------------------------------
   public void setIntGrau(int intOGrau)
   {
     intGrau = intOGrau ; //SmallInt
   }
   public int getIntGrau()
   {
     return intGrau; //SmallInt
   }
   //-------------------------------------------------------
   public void setStringGrau(String strOGrau)
   {
     strGrau = strOGrau; //SmallInt
   }
   public String getStringGrau()
   {
     return strGrau; //SmallInt
   }
   //-------------------------------------------------------
   public void setDataInic(String strADataInic)
   {
     strDataInic = strADataInic; //Date
   }
   public String getDataInic()
   {
     return strDataInic; //Date
   }
   //-------------------------------------------------------
   public void setDataFin(String strADataFin)
   {
     strDataFin = strADataFin; //Date
   }
   public String getDataFin()
   {
     return strDataFin; //Date
   }
   //-------------------------------------------------------
   public void setDoubleSaldInicDeb(double dblOSaldInicDeb)
   {
     dblSaldInicDeb = dblOSaldInicDeb ; //Numeric(12,2)          
   }
   public double getDoubleSaldInicDeb()
   {
     return dblSaldInicDeb; //Numeric(12,2)          
   }
   //-------------------------------------------------------
   public void setStringSaldInicDeb(String strOSaldInicDeb)
   {
     strSaldInicDeb = strOSaldInicDeb;
   }
   public String getStringSaldInicDeb()
   {
     return strSaldInicDeb;
   }
   //-------------------------------------------------------
   public void setDoubleSaldInicCred(double dblOSaldInicCred)
   {
     dblSaldInicCred = dblOSaldInicCred ; //Numeric(12,2)
   }
   public double getDoubleSaldInicCred()
   {
     return dblSaldInicCred; //Numeric(12,2)
   }
   //-------------------------------------------------------
   public void setStringSaldInicCred(String strOSaldInicCred)
   {
     strSaldInicCred = strOSaldInicCred;
   }
   public String getStringSaldInicCred()
   {
     return strSaldInicCred;
   }
   //-------------------------------------------------------
   public void setDoubleMovDeb(double dblOMovDeb)
   {
     dblMovDeb = dblOMovDeb ; //Numeric(12,2)
   }
   public double getDoubleMovDeb()
   {
     return dblMovDeb; //Numeric(12,2)
   }
   //-------------------------------------------------------
   public void setStringMovDeb(String strOMovDeb)
   {
     strMovDeb = strOMovDeb;  
   }
   public String getStringMovDeb()
   {
     return strMovDeb;  
   }
   //-------------------------------------------------------
   public void setDoubleMovCred(double dblOMovCred)
   {
     dblMovCred = dblOMovCred ; //Numeric(12,2)
   }
   public double getDoubleMovCred()
   {
     return dblMovCred; //Numeric(12,2)
   }
   //-------------------------------------------------------
   public void setStringMovCred(String strOMovCred)
   {
     strMovCred = strOMovCred; 
   }
   public String getStringMovCred()
   {
     return strMovCred; 
   }
   //-------------------------------------------------------
   public void setDoubleSaldFinDeb(double dblOSaldFinDeb)
   {
     dblSaldFinDeb = dblOSaldFinDeb; //Numeric(12,2)
   }
   public double getDoubleSaldFinDeb()
   {
     return dblSaldFinDeb; //Numeric(12,2)
   }
   //-------------------------------------------------------
   public void setStringSaldFinDeb(String strOSaldFinDeb)
   {
     strSaldFinDeb = strOSaldFinDeb;
   }
   public String getStringSaldFinDeb()
   {
     return strSaldFinDeb;
   }
   //-------------------------------------------------------
   public void setDoubleSaldFinCred(double dblOSaldFinCred)
   {
     dblSaldFinCred = dblOSaldFinCred ;
   }
   public double getDoubleSaldFinCred()
   {
     return dblSaldFinCred;
   }
   //-------------------------------------------------------
   public void setStringSaldFinCred(String strOSaldFinCred)
   {
     strSaldFinCred = strOSaldFinCred;
   }
   public String getStringSaldFinCred()
   {
     return strSaldFinCred;
   }
   //-------------------------------------------------------
   public void setFileName(String strOFileName)
   {
     strFileName = strOFileName;
   }
   public String getFileName()
   {
     return strFileName;
   }
   //-------------------------------------------------------
   public void setansArquivExport(String ansOArquivExport)
   {
     ansArquivExport = ansOArquivExport;
   }
   public String getansArquivExport()
   {
     return ansArquivExport;
   }
   //-------------------------------------------------------
   public void setCabecalho(String strOCabecalho)
   {
     strCabecalho = strOCabecalho;
   }
   public String getCabecalho()
   {
     return strCabecalho;
   }
   //-------------------------------------------------------
   public void setMaxLinhas(int intAsMaxLinhas)
   {
     intMaxLinhas = intAsMaxLinhas;
   }
   public int getMaxLinhas()
   {
     return intMaxLinhas;
   }
   //-------------------------------------------------------
   public void setLinhaAtual(int intALinhaAtual)
   {
     intLinhaAtual = intALinhaAtual;
   }
   public int getLinhaAtual()
   {
     return intLinhaAtual;
   }
   //-------------------------------------------------------
   public void setPaginaAtual()
   {
     intPaginaAtual = 1;
   }
   public int getPaginaAtual()
   {
     return intPaginaAtual;
   }
   //-------------------------------------------------------

   //========== M�todos Auxiliares =========================
    //--------------------------------------------------------
    public void setOutSize(int lin, int col)
    {
        page = new String[lin][col];
    }
    //--------------------------------------------------------
    public void printTextLinCol(int lin, int coluna, String text)
    {
        //System.out.println("lin: " + lin + " col: " + coluna + " |" + text + "|"); 
        for(int i = 0; i < coluna; i++)
        {
            //System.out.print(i + " |");
            if(i == coluna - 1)
            {
                page[lin - 1][i] = text;
            }
        }
        //System.out.println();
    }
    //--------------------------------------------------------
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
    public void toPrinterUltimaPagina(String printerName, int intILinhas)
    {
        String strTexto = "";
        //System.out.println("printerName: " + printerName);
        //int intI = 0;
        try
        {
            FileOutputStream fo = new FileOutputStream(printerName, true);              //printerName);

            for(int i = 0; i < (intILinhas - 1); i++)    //page.length; i++)
            {
                //intI += 1;
                //System.out.print(intI + ": ");

                for(int b = 0; b < page[i].length;)
                {
                    String tmp = page[i][b];

                    strTexto += tmp;
       
                    if(tmp != null && !tmp.equals(""))
                    {
                        //System.out.print(tmp);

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
                //if(tmp == null || strTexto.trim().equals("") ){break;}
                fo.write("\n".getBytes());
                strTexto = "";

                //System.out.println();
            }
            fo.flush();
            fo.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        //System.out.println("toPrinterUltimaPagina Depois");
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
    //------------------------------------------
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
  //======================================================================
  public int processarImpressaoBalancete(
     Connection con         ,
     int intImprimirNulos   ,
     int intImprimirDataHoje, 
     int intMaximLinhas     ,
     int intFolhaInicial    ,
     int intTipoImpressora  ,
     String strLinhaDeFiltragem,
     String strNomeDaImpressora  //= "balncete.txt";
     )   
  { 
    int intErro = 0;    

    intPaginaCorrente        = 0 ;
    String strPaginaCorrente = "";
    int    intLinhaInicial   = 0 ;

    String strMaxLinhas      = "";
    String strDataInicial    = "";
    String strDataFinal      = "";

    intMaxLinhas = intMaximLinhas;

System.out.println("1. intMaxLinhas: " + intMaxLinhas);

    UParamFix    paramfix      = new UParamFix();
    UCalamGeral  calamgeral    = new UCalamGeral();
    UPlanoContas planodecontas = new UPlanoContas();

    intPaginaCorrente = intFolhaInicial;
    String strLinhaDeFiltragemSQL = "";

    strDataInicial = planodecontas.obterDataInicial(conn, "/");
    strDataFinal   = planodecontas.obterDataFinal(conn, "/");

    intQuantLinhas           = intMaxLinhas - 5; //6; //54; //60;
    intQuantColunas          = 132;

    setOutSize(intQuantLinhas,intQuantColunas);

    //----------------------- Filtrar Tabela --------------
    strLinhaDeFiltragemSQL = strLinhaDeFiltragem.trim(); 
    intErro = processarLinha(
                                conn,
                                intImprimirNulos ,
                                intTipoImpressora, // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
                                intMaxLinhas,
                                intFolhaInicial, 
                                intImprimirDataHoje,
                                intLinhaInicial, 
                                strDataInicial ,
                                strDataFinal   , 
                                strLinhaDeFiltragemSQL,
                                intQuantLinhas,
                                intQuantColunas,
                                strNomeDaImpressora //= "balncete.txt"
                            );
    if (intErro > 0)
    {
      //ShowMessage(CalamGeral.TextoDeErro(intErro));

      return intErro;
    }

    return intErro;
  } //Fim processarImpressao

   //===================================================================================
   public int processarLinha(
                             Connection con        ,
                             int intValoresNules   ,
                             int intTipoImpressora , // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
                             int intMaxLinhas      ,
                             int intPaginaInicial  ,
                             int intImprimeDataHoje,
                             int intLinhaInicial   ,
                             String strDataInicial ,
                             String strDataFinal   , 
                             String strLinhaDeFiltragemSQL,
                             int    intQuantLinhas ,
                             int    intQuantColunas,
                             String strNomeDaImpressora //= "balncete.txt"                         
                            )
   {
      UPlanoContas planodecontas = new UPlanoContas();
      UCalamGeral  calamgeral    = new UCalamGeral();

      this.intQuantLinhas = intQuantLinhas;
 
      String ultimaPosicao = "|";      

      setOutSize(intQuantLinhas,intQuantColunas);

      int    intGrauMaximo          = 0 ;
      int    intGrauAtual           = 0 ;
      int    intGrauSeginte         = 0 ;
      int    intGrauAnterior        = 0 ;
      int    intI                   = 0 ;
      int    intContagemDeLinhas    = 0 ;
      int    intContagemDeRegistros = 0 ;
      int    intErro                = 0 ;
      String ansLinha               = "";

      double curSaldoAnterior   = 0;
      double curSaldoAtual      = 0;

      String ansBarraVertical   = ""; //1
      String ansCodRed          = ""; //4      Format('%4u', [4444])
      String ansCodContabil     = ""; //20     Format('%-20s', ['abcde'])
      String ansNomeConta       = ""; //40     Format('%-40s', ['abcde'])
      String ansSaldoAnterior   = ""; //12/16  Format('%16.2n', [-8976517123.45])
      String ansDebito          = "";
      String ansCredito         = "";
      String ansSaldoAtual      = "";
      String ansFimDeLinha      = "";
      String ansUmEspaco        = "";

      int    intLenAnsLinha     = 0 ;
      String strEnchimento      = "";

      boolean bolPrimeiraPagina = true;
      int     intPaginaCorrente = 0 ;
      int     intLinhaAtual     = 0 ;

      FileOutputStream fout;
      int    intCaractereExportar = 0;
      int    intStatusLinha       = 0;
      String strMontarCabecalho   = "";


      //intPaginaCorrente = intPaginaInicial;
      intPaginaAtual = intPaginaInicial;

      intLinhaAtual  = intLinhaInicial ;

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
      //--------------------------------------------------------
      intGrauMaximo = planodecontas.apurarGrauMaximoDaTabela(conn); 


      String strCabecalho = "";
     
      NumberFormat nf    = NumberFormat.getInstance();

      NumberFormat nfCur = NumberFormat.getInstance();
      nfCur.setMinimumFractionDigits(2);
      nfCur.setMaximumFractionDigits(2);
      //nfCur. setMinimumIntegerDigits(10);  //12);   //16);

      Stack stack = new Stack();  
      int intGrau  = 0;
      intGrauAtual = 0;
      int intCodigoReduzido = 0;

      int    intCodRedPop       = 0;
      String strNomeDaContaPop  = "";
      String strCodContabilPoP  = "";
      int    intGrauPop         = 0;
      double dblSaldInicDebPop  = 0;
      double dblSaldInicCredPop = 0;
      double dblMovDebPop       = 0;
      double dblMovCredPop      = 0;
      double dblSaldFinDebPop   = 0;
      double dblSaldFinCredPop  = 0;

      String ansCodRedPop        =  "";
      String ansSaldoAnteriorPop =  "";
      String ansDebitoPop        =  "";
      String ansCreditoPop       =  "";
      String ansSaldoAtualPop    =  "";

      double curSaldoAnteriorPop = 0;
      double curSaldoAtualPop    = 0;

      int    intGrausAPopar     = 0; 
      int    intRestaPopar      = 0;

      criarArquivoTexto(strNomeDaImpressora);

      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strLinhaDeFiltragemSQL);
        while (rs.next())
        {
          lngCodigoReduzido        = rs.getLong("CODIGOREDUZIDO");
          intCodigoReduzido        = rs.getInt("CODIGOREDUZIDO");
          strTipoDeConta           = rs.getString("TIPODECONTA");
          strCodigoDeClassificacao = rs.getString("CODIGODECLASSIFICACAO");
          strNomeDaConta           = rs.getString("NOMEDACONTA");
          dblSaldoIniciacao        = rs.getDouble("SALDOINICIACAO");
          //lngGrau                  = rs.getLong("GRAU");
          intGrau                  = rs.getInt("GRAU");
          strDataInic              = rs.getString("DATAINIC");
          strDataFin               = rs.getString("DATAFIN");
          dblSaldInicDeb           = rs.getDouble("SALDINICDEB");
          dblSaldInicCred          = rs.getDouble("SALDINICCRED");
          dblMovDeb                = rs.getDouble("MOVDEB");
          dblMovCred               = rs.getDouble("MOVCRED");
          dblSaldFinDeb            = rs.getDouble("SALDFINDEB");
          dblSaldFinCred           = rs.getDouble("SALDFINCRED");

          //-------------- gravar cabecalho --------------------------------------

// intPaginaAtual += 1;

          intLinhaAtual += 1;
          //if(intLinhaAtual > intMaxLinhas || bolPrimeiraPagina == true)
          if(bolPrimeiraPagina == true)
          {
             strCabecalho = montarCabecalhoBalancete(
                            conn, 
                            intPaginaAtual,//intPaginaCorrente,
                            strDataInic,
                            strDataFin,
                            intImprimeDataHoje, 
                            intTipoImpressora,
                            strNomeDaImpressora //= "balncete.txt";
                            );

            intLinhaAtual   = 6; //4;
            intPaginaAtual += 1; //intPaginaCorrente += 1;
            bolPrimeiraPagina = false;
          }
          //--------------------------------------------------------
          //------------------------------------------------------
          // Inverter sinal das contas de saldo credor
          curSaldoAnterior = dblSaldInicDeb - dblSaldInicCred; //PlanoContas.curSaldInicDeb - PlanoContas.curSaldInicCred;
          curSaldoAtual    = dblSaldFinDeb  - dblSaldFinCred;  //PlanoContas.curSaldFinDeb  - PlanoContas.curSaldFinCred;

          curSaldoAnterior = inverterSinalDeContasPares(strCodigoDeClassificacao.trim(), curSaldoAnterior);
          curSaldoAtual    = inverterSinalDeContasPares(strCodigoDeClassificacao.trim(), curSaldoAtual);
          //-------------------------------------------------------

          ansLinha = "";
          ansBarraVertical = "|";      //1
          ansCodRed        =  nf.format(lngCodigoReduzido); //Format('%4u',    [PlanoContas.intCodigoReduzido]);          //4      Format('%4u', [4444])
          ansCodContabil   =  strCodigoDeClassificacao;//Format('%-20s',  [PlanoContas.ansCodigoDeClassificacao]); //20     Format('%-20s', ['abcde'])
          ansNomeConta     =  strNomeDaConta; //Format('%-40s',  [PlanoContas.ansNomeDaConta]);           //40     Format('%-40s', ['abcde'])
          ansSaldoAnterior =  nfCur.format(curSaldoAnterior); //Format('%16.2n', [curSaldoAnterior]);   //PlanoContas.curSaldInicDeb - PlanoContas.curSaldInicCred ]);   //12/16  Format('%16.2n', [-8976517123.45])
          ansDebito        =  nfCur.format(dblMovDeb); //Format('%16.2n', [PlanoContas.curMovDeb ]);              //12/16  Format('%16.2n', [-8976517123.45])
          ansCredito       =  nfCur.format(dblMovCred);  //Format('%16.2n', [PlanoContas.curMovCred ]);
          ansSaldoAtual    =  nfCur.format(curSaldoAtual); //Format('%16.2n', [curSaldoAtual]);      //PlanoContas.curSaldFinDeb - PlanoContas.curSaldFinCred ]);
          ansFimDeLinha    =  "\r\n"; //#13#10';
          ansUmEspaco      = " ";

          if(ansSaldoAnterior.trim().equals("-0,00")) {ansSaldoAnterior = "0,00";}
          if(ansSaldoAtual.trim().equals("-0,00"))    {ansSaldoAtual    = "0,00";}

          //...........................................................
          //variavel, estofo, tamanho, A ou D
          ansCodRed        = calamgeral.estofarTexto(ansCodRed,"0",4,"A" );
          ansSaldoAnterior = calamgeral.estofarTexto(ansSaldoAnterior,"*",16,"A"); //18, "A");
          ansDebito        = calamgeral.estofarTexto(ansDebito,"*",16,"A");        //18, "A");
          ansCredito       = calamgeral.estofarTexto(ansCredito,"*",16,"A");       //18, "A");
          ansSaldoAtual    = calamgeral.estofarTexto(ansSaldoAtual,"*",16,"A");    //18, "A");
          //...........................................................
          intGrauAnterior  = intGrauAtual;
          intGrauAtual     = rs.getInt("GRAU"); //PlanoContas.intGrau;

          //---------------------- Montar Linha a Imprimir --------------------------- 
          if(intGrauAtual < intGrauMaximo)
          {
            if(intGrauAtual > intGrauAnterior) // push e imprimir
            {
               stack.push(new AcumuladoBalancete(
                 intCodigoReduzido,
                 ansNomeConta     ,                 
                 ansCodContabil   ,
                 intGrau          ,
                 dblSaldInicDeb   ,
                 dblSaldInicCred  ,
                 dblMovDeb        ,
                 dblMovCred       ,
                 dblSaldFinDeb    , 
                 dblSaldFinCred )  
                 );
               //................................................
               ansLinha = ansCodRed + ansBarraVertical + ansCodContabil + ansUmEspaco + 
                  ansNomeConta; // + ansSaldoAnterior + ansUmEspaco + ansDebito + ansUmEspaco + 
                  //ansCredito + ansUmEspaco + ansSaldoAtual;
               //..................................................................
               printTextLinCol(intILinhas, 1,ansLinha); 
               intILinhas += 1;
               seILinhasMaiorQueQuantLinhas(strNomeDaImpressora);
               //..................................................................
            }
            else  // pop n graus e imprimir; push novo valor e imprimir
            { 
               //0003|        ** TOTAL DE  CAIXA...................................      277.402,09    1.644.119,93    1.797.014,05      124.507,97 
               //........................................................

               intGrausAPopar = intGrauMaximo - intGrauAtual;

               while(stack.empty() == false && intGrausAPopar > 0)
               {
                  AcumuladoBalancete output = (AcumuladoBalancete)stack.pop();

                  intCodRedPop       = output.m_intCodRed      ;
                  strNomeDaContaPop  = output.m_strNomeDaConta ;
                  strCodContabilPoP  = output.m_strCodClassific;
                  intGrauPop         = output.m_intGrau        ;
                  dblSaldInicDebPop  = output.m_dblSaldInicDeb ;
                  dblSaldInicCredPop = output.m_dblSaldInicCred;
                  dblMovDebPop       = output.m_dblMovDeb      ;
                  dblMovCredPop      = output.m_dblMovCred     ;
                  dblSaldFinDebPop   = output.m_dblSaldFinDeb  ;
                  dblSaldFinCredPop  = output.m_dblSaldFinCred ;

                  //------------------------------------------------------
                  // Inverter sinal das contas de saldo credor
                  curSaldoAnteriorPop = dblSaldInicDebPop - dblSaldInicCredPop; 
                  curSaldoAtualPop    = dblSaldFinDebPop  - dblSaldFinCredPop; 

                  curSaldoAnteriorPop = inverterSinalDeContasPares(strCodContabilPoP.trim(), curSaldoAnteriorPop);
                  curSaldoAtualPop    = inverterSinalDeContasPares(strCodContabilPoP.trim(), curSaldoAtualPop);

                  //-------------------------------------------------------
                  //===========================================================================
                  ansLinha = "";
                  ansCodRedPop        =  nf.format(intCodRedPop);
                  ansSaldoAnteriorPop =  nfCur.format(curSaldoAnteriorPop); //dblSaldInicDebPop - dblSaldInicCredPop);
                  ansDebitoPop        =  nfCur.format(dblMovDebPop); 
                  ansCreditoPop       =  nfCur.format(dblMovCredPop);
                  ansSaldoAtualPop    =  nfCur.format(curSaldoAtualPop); //dblSaldFinDebPop - dblSaldFinCredPop); 

                  if(ansSaldoAnteriorPop.trim().equals("-0,00")) {ansSaldoAnteriorPop = "0,00";}
                  if(ansSaldoAtualPop.trim().equals("-0,00"))    {ansSaldoAtualPop    = "0,00";}

                  //...........................................................
                  //variavel, estofo, tamanho, A ou D
                  ansCodRedPop        = calamgeral.estofarTexto(ansCodRedPop,"0",4,"A" );
                  ansSaldoAnteriorPop = calamgeral.estofarTexto(ansSaldoAnteriorPop,"*",16,"A"); //18, "A");18, "A");
                  ansDebitoPop        = calamgeral.estofarTexto(ansDebitoPop,"*",16,"A");        //18, "A");18, "A");
                  ansCreditoPop       = calamgeral.estofarTexto(ansCreditoPop,"*",16,"A");       //18, "A");18, "A");
                  ansSaldoAtualPop    = calamgeral.estofarTexto(ansSaldoAtualPop,"*",16,"A");    //18, "A");18, "A");
                  //=============================================================================

                  ansLinha = ansCodRedPop + ansBarraVertical + "        ** TOTAL DE  "  + 
                    strNomeDaContaPop +
                    ansSaldoAnteriorPop + ansUmEspaco + ansDebitoPop + ansUmEspaco + 
                    ansCreditoPop + ansUmEspaco + ansSaldoAtualPop;
                  //..................................................................
                  //System.out.println("1|" + ansLinha);
                  printTextLinCol(intILinhas, 1,ansLinha); 
                  intILinhas += 1;
                  seILinhasMaiorQueQuantLinhas(strNomeDaImpressora);
                  //..................................................................
                  //===========================================================================
                  intGrausAPopar = intGrausAPopar - 1; 

               } //Fim stack.empty() == false && intGrausAPopar > 0

               //........................................................
               stack.push(new AcumuladoBalancete(
                 intCodigoReduzido,
                 ansNomeConta     ,
                 ansCodContabil   , 
                 intGrau          ,
                 dblSaldInicDeb   ,
                 dblSaldInicCred  ,
                 dblMovDeb        ,
                 dblMovCred       ,
                 dblSaldFinDeb    , 
                 dblSaldFinCred )  
                 );
               //........................................................
               ansLinha = ansCodRed + ansBarraVertical + ansCodContabil + ansUmEspaco + 
                  ansNomeConta; // + ansSaldoAnterior + ansUmEspaco + ansDebito + ansUmEspaco + 
                  //ansCredito + ansUmEspaco + ansSaldoAtual;
               //..................................................................
               printTextLinCol(intILinhas, 1,ansLinha); 
               intILinhas += 1;
               seILinhasMaiorQueQuantLinhas(strNomeDaImpressora);  
               //..................................................................
            }
          }
          else //imprimir
          {
            ansLinha = ansCodRed + ansBarraVertical + ansCodContabil + ansUmEspaco + ansNomeConta +
                  ansSaldoAnterior + ansUmEspaco + ansDebito + ansUmEspaco + ansCredito + ansUmEspaco + ansSaldoAtual; // +  #13#10; //ansFimDeLinha;
            //..................................................................
            printTextLinCol(intILinhas, 1,ansLinha); 
            intILinhas += 1;
            seILinhasMaiorQueQuantLinhas(strNomeDaImpressora);
            //..................................................................
          }
          //-------------------------------------------------------------------------
          ultimaPosicao = girarNaConsole(ultimaPosicao);

        } //Fim while rs.next()
       //............. ultima rodada - ajustar ao case.......................

       //System.out.println("intILinhas: " + intILinhas);
       //ultimaPagina(strNomeDaImpressora);






       intGrausAPopar = intGrauMaximo - intGrauAtual;

       while(stack.empty() == false) // && intGrausAPopar > 0)
       {
          AcumuladoBalancete output = (AcumuladoBalancete)stack.pop();

          intCodRedPop       = output.m_intCodRed      ;
          strNomeDaContaPop  = output.m_strNomeDaConta ;
          strCodContabilPoP  = output.m_strCodClassific;
          intGrauPop         = output.m_intGrau        ;
          dblSaldInicDebPop  = output.m_dblSaldInicDeb ;
          dblSaldInicCredPop = output.m_dblSaldInicCred;
          dblMovDebPop       = output.m_dblMovDeb      ;
          dblMovCredPop      = output.m_dblMovCred     ;
          dblSaldFinDebPop   = output.m_dblSaldFinDeb  ;
          dblSaldFinCredPop  = output.m_dblSaldFinCred ;

          //------------------------------------------------------
          // Inverter sinal das contas de saldo credor
          curSaldoAnteriorPop = dblSaldInicDebPop - dblSaldInicCredPop; 
          curSaldoAtualPop    = dblSaldFinDebPop  - dblSaldFinCredPop; 

          curSaldoAnteriorPop = inverterSinalDeContasPares(strCodContabilPoP.trim(), curSaldoAnteriorPop);
          curSaldoAtualPop    = inverterSinalDeContasPares(strCodContabilPoP.trim(), curSaldoAtualPop);
          //-------------------------------------------------------

          //===========================================================================
          ansLinha = "";
          ansCodRedPop        =  nf.format(intCodRedPop);
          ansSaldoAnteriorPop =  nfCur.format(curSaldoAnteriorPop); //dblSaldInicDebPop - dblSaldInicCredPop);
          ansDebitoPop        =  nfCur.format(dblMovDebPop); 
          ansCreditoPop       =  nfCur.format(dblMovCredPop);
          ansSaldoAtualPop    =  nfCur.format(curSaldoAtualPop); //dblSaldFinDebPop - dblSaldFinCredPop); 

          if(ansSaldoAnteriorPop.trim().equals("-0,00")) {ansSaldoAnteriorPop = "0,00";}
          if(ansSaldoAtualPop.trim().equals("-0,00"))    {ansSaldoAtualPop    = "0,00";}

          //...........................................................
          //variavel, estofo, tamanho, A ou D
          ansCodRedPop        = calamgeral.estofarTexto(ansCodRedPop,"0",4,"A" );
          ansSaldoAnteriorPop = calamgeral.estofarTexto(ansSaldoAnteriorPop,"*",16,"A"); //18, "A");18, "A");
          ansDebitoPop        = calamgeral.estofarTexto(ansDebitoPop,"*",16,"A");        //18, "A");18, "A");
          ansCreditoPop       = calamgeral.estofarTexto(ansCreditoPop,"*",16,"A");       //18, "A");18, "A");
          ansSaldoAtualPop    = calamgeral.estofarTexto(ansSaldoAtualPop,"*",16,"A");     //18, "A");18, "A");
          //=============================================================================

          ansLinha = ansCodRedPop + ansBarraVertical + "        ** TOTAL DE  "  + 
             strNomeDaContaPop +
             ansSaldoAnteriorPop + ansUmEspaco + ansDebitoPop + ansUmEspaco + 
             ansCreditoPop + ansUmEspaco + ansSaldoAtualPop;

          //======================================================================================
          //-------------------------- Gravar ou Imprimir -----------------------------
          //..................................................................
          printTextLinCol(intILinhas, 1,ansLinha); 
          intILinhas += 1;
          seILinhasMaiorQueQuantLinhas(strNomeDaImpressora);
          //ultimaPagina(strNomeDaImpressora);
          //..................................................................
          //=======================================================================================
       } //Fim while stack.empty() == false
       ultimaPagina(strNomeDaImpressora);
       //........................................................

        System.out.println("select realizado\n");
      } //Fim try

      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
       e.printStackTrace();
      }
 

     return intErro;

   } //Fim processarLinha

   //---------------------------------------------------------------
   public String girarNaConsole(String ultimaPosicao)
   {
     String novaPosicao = "";     
     if(ultimaPosicao.equals("|") ) {novaPosicao  = "/" ;}
     if(ultimaPosicao.equals("/") ) {novaPosicao  = "-" ;}
     if(ultimaPosicao.equals("-") ) {novaPosicao  = "\\";}
     if(ultimaPosicao.equals("\\") ) {novaPosicao  = "|" ;}
     System.out.print(ultimaPosicao);
     return novaPosicao;
   }
   //================================================================

  public String montarCabecalhoBalancete( 
       Connection con,
       int    intPaginaCorrente,
       String strDataInicio,
       String strDataFim,
       int    intImprimeDataHoje,
       int    intTipoImpressora,
       String strNomeDaImpressora 
       )
  {
     String strNomeDaEmpresa    = "";
     String strBalancete        = "";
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

     UParamFix    paramfix      = new UParamFix();
     UCalamGeral  calamgeral    = new UCalamGeral();
     UPlanoContas planodecontas = new UPlanoContas(); 
     
     //String strNomeDaImpressora = "balncete.txt";
     //------------------- nome da empresa -------------------------
     intMontarCabecalho = intPaginaCorrente;


     strNomeDaEmpresa = paramfix.obterNomeDaEmpresa(conn); //Trim(ParamFix.ansNomeEmpresa);
     strNomeDaEmpresa = strNomeDaEmpresa.trim();
     intComprimento   = strNomeDaEmpresa.trim().length();

     if(intComprimento > 40)
     {
        strNomeDaEmpresa = strNomeDaEmpresa.substring(0,40);  //copy(strNomeDaEmpresa,1,40);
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

     if(intPaginaCorrente > 99999)     //intComprimento > 5 then
     {
        //801:  TextoDeErro := '801 A pagina inicial tem mais do que 5 d�gitos';
        strMontarCabecalho = "-801"; //'Erro 801: A p�gina tem mais do que 5 d�gitos';
        return strMontarCabecalho;
     }
     else
     {
       //strPaginaCorrente = Format('%5u', [intPaginaCorrente + 1]);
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
     //--------------------
     strBalancete   = "                         BALANCETE         PERIODO DE ";
     strDataInicial = planodecontas.obterDataInicial(conn, "/");  //PlanoContas.ansDataInic; 
     strAte         = " ATE ";
     strDataFinal   = planodecontas.obterDataFinal(conn, "/");  //PlanoContas.ansDataFin;   //strDataFim;
     strPag         = "    PAG." ;
     strPulaLinha   = "\r\n";   //#13#10;
     strTitulosDeColunas = "                                  NOME                              SALDO ANTERIOR       DEBITOS        CREDITOS      SALDO ATUAL";

     String strDataHoje = calamgeral.obterDAtaDeHoje("/");

     strCabecalho1Branco     = " ";
     strCabecalho2Empresa    = strNomeDaEmpresa + strBalancete + strDataInicial 
                                + strAte  + strDataFinal + strPag + strPaginaCorrente;
     if(intImprimeDataHoje == 0)
     {
        strCabecalho3BrancoData = " ";
     }
     else
     {
       strCabecalho3BrancoData = "      (Impresso em "  + strDataHoje + ")";
     }
     strCabecalho4Titulos    = strTitulosDeColunas;
     strCabecalho5Branco     = " ";
//.................................................................
/*
1
2 Viacao Vera Cruz S.A.                                             BALANCETE         PERIODO DE 01/09/2000 ATE 30/09/2000    PAG.00001
3      (Impresso em 02/12/2005)
4                                  NOME                              SALDO ANTERIOR       DEBITOS        CREDITOS      SALDO ATUAL
5
*/
 /*    try
     {
           FileOutputStream fo = new FileOutputStream(strNomeDaImpressora, true); //printerName);
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           byte bytMontar[] = strCabecalho2Empresa.getBytes(null);  
           fo.write(bytMontar);
           fo.write(" \n".getBytes());
//           fo.write(" \n".getBytes());
           //-----------------------------------
           byte bytMontarDataHoje[] = strCabecalho3BrancoData.getBytes(null);
           fo.write(bytMontarDataHoje);
           fo.write(" \n".getBytes());
//           fo.write(" \n".getBytes());
           //-----------------------------------
           byte bytMontarTitulos[] = strTitulosDeColunas.getBytes(null);
           fo.write(bytMontarTitulos);
           fo.write(" \n".getBytes());
//           fo.write(" \n".getBytes());
           fo.flush();
           fo.close();
        
     }
     catch(Exception e)
     {
            e.printStackTrace();
     }
     //.................................................................
*/
     return strMontarCabecalho; 

  } //Fim montarCabecalhoBalancete

   //===================================================================================

    //----------------------- iLinhasMaiorQueQuantLinhas -------
    public int seILinhasMaiorQueQuantLinhas(String strNomeDaImpressora)
    {
      int intErro = 0;     
      String strErro = "";
      //................................................
      if(intILinhas > intQuantLinhas)
      {
        toPrinter(strNomeDaImpressora); 
        intILinhas = 1;
        limparPage(intQuantLinhas, intQuantColunas);
        avancarPagina(strNomeDaImpressora);
        //........................................................

        strErro = montarCabecalhoBalancete( 
                     conn          ,
                     intPaginaAtual, //intPaginaCorrente,
                     strDataInic   , //strDataInicio,
                     strDataFin    , //strDataFim,
                     intDataHojeImprime, //intImprimeDataHoje,
                     intTipoImpressora,
                     strNomeDaImpressora //= "balncete.txt";
                     );

         //........................................................
         //intPaginaCorrente += 1;
         intPaginaAtual += 1;
      }
      //................................................ 
      return intErro; 
    }
    //---------------------- ultimaPagina ---------------------
    public int ultimaPagina(String strNomeDaImpressora)
    {
      int    intErro = 0 ;     
      String strErro = "";
      //................................................
      if(intILinhas > intQuantLinhas)
      {
        toPrinterUltimaPagina(strNomeDaImpressora, intILinhas );
        intILinhas = 1;
        limparPage(intQuantLinhas, intQuantColunas);
        avancarPagina(strNomeDaImpressora);
        strErro = montarCabecalhoBalancete( 
                     conn          ,
                     intPaginaAtual, //intPaginaCorrente,
                     strDataInic   , //strDataInicio,
                     strDataFin    , //strDataFim,
                     intDataHojeImprime, //intImprimeDataHoje,
                     intTipoImpressora,
                     strNomeDaImpressora //= "balncete.txt";
                     );

      }
      else
      {
        toPrinterUltimaPagina(strNomeDaImpressora, intILinhas);
        intILinhas = 1;
        limparPage(intQuantLinhas, intQuantColunas);
      }
      //................................................ 
      return intErro; 

    }

   //===================================================================================
   public static void main(String[] args)
   {
     String strMensagemDeErro = "";
     int intResultado      = 0;
     Connection conn = null;
     String strData = "";

     UPlanoContas planoDeContas = new UPlanoContas();
     UCalamGeral  calamgeral    = new UCalamGeral();

    //-----------------------------------------
    if(args.length > 0) //== 1)
    {
      System.out.println("\nAutor     : Otto Fuchshuber\nAplicativo: JavaCalamus\nClasse    : " + etiqueta);
      return;
    }
    //-----------------------------------------

    String strDataInicial = "01.09.2000";
    String strDataFinal   = "30.09.2000";
    String strCodigoContabil = "1";  //"1.1";  //"1.1.1";  //"1.1.1.001";

    try
    {
       //planoDeContas.gerarCorpoDoRelatorio(
       //  conn,
       //  "Select * from planodecontas  where (tipodeconta = 'R' or tipodeconta = 'A' or tipodeconta = 'T')  order by codigodeclassificacao " ,
       //  "60");
       //System.out.println(planoDeContas.cabecalho(conn, 60) );

       PrinterParaArquivoBalancete arquivobalancete = new PrinterParaArquivoBalancete();

       //arquivobalancete.montarCabecalhoBalancete(
       //   conn        , //Connection con,
       //   1           , //int    intPaginaCorrente,
       //   "01/08/2000", //String strDataInicio,
       //   "31/08/2000", //String strDataFim,
       //   1           , //int    intImprimeDataHoje,
       //   1             //int    intTipoImpressora
       //);

       //intResultado = planoDeContas.processarMaxLinhasBalancete(
       //                         conn               , //Connection con,
       //                         60, //intMaxLinhas       , //int intMaxLinhas,
       //                         60, //intLinhaAtual      , //int intLinhaAtual,
       //                         1, //intPaginaCorrente  , //int intPaginaCorrente,
       //                         "01/09/2000", //strDataInicial     , //String strDataInic,
       //                         "30/09/2000", // strDataFinal       , //String strDataFin,
       //                         1, //intTipoImpressora  , //int intTipoImpressora,
       //                         1 //intImprimeDataHoje   //int intImprimirDataHoje
       //                         );     
       // System.out.println("intResultado = " + intResultado);

       //System.out.println(planoDeContas.inverterSinalDeContasPares("2.1.1.001", -550.00));

       //planoDeContas.processarLinha(
       arquivobalancete.processarLinha(
                             conn        ,
                             1,  //int intValoresNules   , orginalmente 0
                             1,  //int intTipoImpressora ,
                             60, //int intMaxLinhas      ,
                             1,  //int intPaginaInicial  ,
                             1,  //int intImprimeDataHoje,
                             60, //1,  //int intLinhaInicial   ,
                             "01/09/2000",
                             "30/09/2000",
                             "select * from planodecontas order by codigodeclassificacao",
                             60, //intQuantLinhas 
                             132, //intQuantColunas
                             "balncete.txt" // strNomeDaImpressora //= "balncete.txt"
                              );



    }
    catch(Exception ex)
    {
      ex.printStackTrace();
    }


   }  //Fim main
   //=========================================================
   //               (*** INVERTER SINAL DE CONTAS PARES ***)
   public double inverterSinalDeContasPares(
      String strCodigoContabil,
      double curValorOriginal)
   {
     String strPrimeiroDigito       = "";
     double curValorComSinalTrocado = 0 ;

     curValorComSinalTrocado = curValorOriginal;
     strPrimeiroDigito = strCodigoContabil.trim().substring(0,1); //   ),1,1);
 
     if(strPrimeiroDigito.equals("2") || // contas passivas ou que normalmente tem saldo credor
        strPrimeiroDigito.equals("4") ||
        strPrimeiroDigito.equals("6") ||
        strPrimeiroDigito.equals("8") )
     {
        curValorComSinalTrocado    = curValorComSinalTrocado * -1;
        //InverterSinalDeContasPares = curValorComSinalTrocado;
     }
     else
     {  // contas ativas ou que normalmente tem saldo devedor
        if( strPrimeiroDigito.equals("1") ||
            strPrimeiroDigito.equals("3") ||
            strPrimeiroDigito.equals("5") ||
            strPrimeiroDigito.equals("7") ||
            strPrimeiroDigito.equals("9") )
        {
           curValorComSinalTrocado    = curValorComSinalTrocado;
           //InverterSinalDeContasPares = curValorComSinalTrocado;
        }
        else
        {
          // raise error
        }
     }
     return curValorComSinalTrocado;

   } //Fim inverterSinalDeContasPares


  //===========================================================
  public void ativarConexaoFirebird() //Connection con)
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

} //Fim PrinterParaArquivoBalancete

class AcumuladoBalancete 
{
    int    m_intCodRed      ;
    String m_strNomeDaConta ;
    String m_strCodClassific;
    int    m_intGrau        ;
    double m_dblSaldInicDeb ;
    double m_dblSaldInicCred;
    double m_dblMovDeb      ;
    double m_dblMovCred     ;
    double m_dblSaldFinDeb  ;
    double m_dblSaldFinCred ;

    public AcumuladoBalancete() {};

    public AcumuladoBalancete(
      int    intCodRed      ,
      String strNomeDaConta ,
      String strCodClassific,
      int    intGrau        ,
      double dblSaldInicDeb ,
      double dblSaldInicCred,
      double dblMovDeb      ,
      double dblMovCred     ,
      double dblSaldFinDeb  ,
      double dblSaldFinCred )
    { 
      m_intCodRed       = intCodRed      ;
      m_strNomeDaConta  = strNomeDaConta ;
      m_strCodClassific = strCodClassific;
      m_intGrau         = intGrau        ;
      m_dblSaldInicDeb  = dblSaldInicDeb ;
      m_dblSaldInicCred = dblSaldInicCred; 
      m_dblMovDeb       = dblMovDeb      ;
      m_dblMovCred      = dblMovCred     ;
      m_dblSaldFinDeb   = dblSaldFinDeb  ;
      m_dblSaldFinCred  = dblSaldFinCred ;
    }
} //Fim class AcumuladoBalancete
