package javacalamusteste;

// ImprimeTermoGrafica  06.12.2005


import java.text.*;
import java.util.*;
import java.util.Date;
import java.io.*;
import java.sql.*;

//------------------------------------
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
//------------------------------------
//import com.sun.image.codec.jpeg.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.text.*;
import java.util.Date;
import java.sql.*;
import java.awt.event.*;

//------------------------------------

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) </p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
*/

public class ImprimeTermoGrafica
{
   static String etiqueta = "ImprimeTermoGrafica.java 06-12-2005";

  static JFrame      frame  = new JFrame("Printing Example 2");

  static JTextField  text   = new JTextField(40);
  static JButton     button = new JButton("Print...");
  static File        file;
  static Font        font; 
  static FontMetrics fontMetrics;
  static int         fontHeight;
  static int         fontAscent;


   Connection conn = null;

   private String page[][];
   FileOutputStream fout;

    //-------------------------------------------------------------
//    int line    = fontAscent; // Pixel line on page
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


   public ImprimeTermoGrafica()
   {

   }
   //========== M�todos Auxiliares =========================
/*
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
*/
  //======================================================================



   //========================
   public int printTermo(
     Connection con,
     String strTipoImpressao,
     String strFolhas,
     String strPaginaInicial,
     String strDiarioNumero,
     String strDataPorExtenso,
     String strMaxLinhas,
     String strFonte,
     String strAcentos,
     String strNome,
     String strCategoria,
     String strConselhoEstado,
     String strRegistroCRC
     //String strNomeDaImpressora
    )
  {

     int intErro          = 0;
     int intTipoImpressao = 0;
     intTipoImpressao     = Integer.parseInt(strTipoImpressao.trim());

     //.......................................
     //     System.out.println("Folhas:           " + strFolhas.trim());
     //     System.out.println("Pagina Inicial:   " + strPaginaInicial.trim());
     //     System.out.println("Diario Numero:    " + strDiarioNumero.trim());
     //     System.out.println("Data por Extenso: " + strDataPorExtenso.trim());
     //     System.out.println("MaxLinhas:        " + strMaxLinhas.trim());
     //     System.out.println("Acentos:          " + strAcentos.trim());
     //     System.out.println("Nome Contabilista " + strNome.trim());
     //     System.out.println("Categoria:        " + strCategoria.trim());
     //     System.out.println("Conselho Estado:  " + strConselhoEstado.trim());
     //     System.out.println("Registro CRC:     " + strRegistroCRC.trim());
     //....................................... 

     String strTextoDoTermo = "";
     String strToParse      = "";

     String strNOMEEMPRESA        = ""; //	"D_CHAR40",
     String strENDERECO           = ""; //	"D_CHAR40",
     String strCEP                = ""; //	"D_CHAR20",
     String strCIDADE             = ""; //	"D_CHAR20",
     String strESTADO             = ""; //	"D_CHAR2",
     String strCNPJ               = ""; //	"D_CHAR20",
     String strINSCRICAOESTADUAL  = ""; //	"D_CHAR20",
     String strINSCRICAOMUNICIPAL = ""; //	"D_CHAR20",
     String strJUNTACOMERCIAL     = ""; //	"D_CHAR30"

     String strContem          = "";
     String strEletronicamente = "";
     String strServira         = "";
     String strLancamentos     = "";
     String strOperacoes       = "";
     String strEndereco        = "";
     String strInscricao       = "";
     String strMarco           = "";
     String strDiarioMaiuscula = "";
     String strDiarioMinuscula = "";
     String strProprias        = "";

     UParamFix   paramfix   = new UParamFix();
     UCalamGeral calamgeral = new UCalamGeral();
     String strCrLf         = "\r\n";
     
     strToParse = paramfix.obterConteudoCamposDaEmpresa(conn);
     if(strToParse.trim().equals("") )
     {
        //"812 String vazia: strToParse = paramfix.obterConteudoCamposDaEmpresa(conn)
        intErro = 812; 
        return intErro;
     }
     //System.out.println(strToParse + strCrLf);

     String strToken = "";
     int intI        = 0;
     StringTokenizer stTokenizer;

     int intContaTokens = 0;


          stTokenizer = new StringTokenizer(strToParse,"|");
          //----------------------------------------------
          while(stTokenizer.hasMoreElements())
          {
            strToken = "";
            strToken += stTokenizer.nextElement();
            //System.out.println(strToken);
            intContaTokens += 1;
            //------------------------------

            switch(intContaTokens)
            {
              case  1:
               strNOMEEMPRESA        = strToken;
               break;
              case  2:
               strENDERECO           = strToken;
               break;
              case  3:
               strCEP                = strToken;
               break;
              case  4:
               strCIDADE             = strToken;
               break;
              case  5:
               strESTADO             = strToken;
               break;
              case  6:
               strCNPJ               = strToken;
               break;
              case  7:
               strINSCRICAOESTADUAL  = strToken;
               break;
              case  8:
               strINSCRICAOMUNICIPAL = strToken;
               break;
              case  9:
               strJUNTACOMERCIAL     = strToken;
               break;
          } //Fim switch
          //------------------------------

         } //Fim while

         //.............................................

     //System.out.println(strNOMEEMPRESA)       ; //	"D_CHAR40",
     //System.out.println(strENDERECO)          ; //	"D_CHAR40",
     //System.out.println(strCEP)               ; //	"D_CHAR20",
     //System.out.println(strCIDADE)            ; //	"D_CHAR20",
     //System.out.println(strESTADO)            ; //	"D_CHAR2",
     //System.out.println(strCNPJ)              ; //	"D_CHAR20",
     //System.out.println(strINSCRICAOESTADUAL) ; //	"D_CHAR20",
     //System.out.println(strINSCRICAOMUNICIPAL); //	"D_CHAR20",
     //System.out.println(strJUNTACOMERCIAL)    ; //	"D_CHAR30"

     //.......................................................

     //FileOutputStream fout;
     int    intCaractereExportar = 0;
     int    intStatusLinha       = 0;
     String strMontarCabecalho   = "";

     String strErro = "";     

     boolean bolPrimeiraPagina = true;
     int     intPaginaCorrente = 0 ;
     int     intLinhaAtual     = 0 ;
     //------------------------------------------------------
      conn = con;
      //---------------------- Acessando o Firebird -----------------------
      if(conn == null)
      try 
      {
//        ativarConexaoFirebird();
      } 
      catch(Exception ex)  //SQLException ex) //
      {
        System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
        ex.printStackTrace();
      }
      //--------------------------------------------------------
    //-------------------Criar arquivo texto vazio ---------------------
    try
    {
      fout = new FileOutputStream("TermAberGfx.txt", false);
    }
    catch(FileNotFoundException e)
    {
      //"221 Erro ao abrir arquivo de saida TermAberGfx.txt"  
      intErro = 221;
      return(intErro);
    }
    try
    {
      fout.close();
    }
    catch(Exception e)
    {
      System.out.println("erro ao fechar arquivo RelPContGfx.txt");
    }
    //---------------------- Abrir arquivo de saida ---------------------     
    try
    {
      fout = new FileOutputStream("TermAberGfx.txt", true);
    }
    catch(FileNotFoundException e)
    {
      //"221 Erro ao abrir arquivo de saida TermAberGfx.txt"  
      intErro = 221;
      return(intErro);
    }
    //------------------------------------------------------------------


/* //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
      //-------------------Criar arquivo texto vazio ---------------------
        try
        {
          fout = new FileOutputStream("TermAber.txt", false);
        }
        catch(FileNotFoundException e)
        {
          //"813 Erro ao abrir arquivo de saida TermAber.txt"
          intErro = 813;  
          return intErro;
        }
        try
        {
          fout.close();
        }
        catch(Exception e)
        {
          System.out.println("erro ao fechar arquivo TermAber.txt");
        }
      //---------------------- Abrir arquivo de saida ---------------------     
      //try
      //{
      //  fout = new FileOutputStream("TermAber.txt", true);
      //}
      //catch(FileNotFoundException e)
      //{
      //    //"813 Erro ao abrir arquivo de saida TermAber.txt"
      //    intErro = 813;  
      //    return intErro;
      //}
      //--------------------------------------------------------------------

*/ //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++

      if(strAcentos.trim().equals("0") )
      { // sem acentos
        strContem          = "Contem";
        strEletronicamente = "eletronicamente";
        strServira         = "servira";
        strLancamentos     = "lancamentos";
        strOperacoes       = "operacoes";
        strEndereco        = "Endereco";
        strInscricao       = "Inscricao";
        strMarco           = "marco";
        strDiarioMaiuscula = "DIARIO";
        strDiarioMinuscula = "Diario";
        strProprias        = "proprias";

        if(strCategoria.trim().equals("0") == true)
        {
          strCategoria = "Tecnico em Contabilidade";
        }
        else
        {
          strCategoria = "Contador";
        }
      }
      else  // com acentos
      {
        strContem          = "Cont�m";
        strEletronicamente = "eletr�nicamente";
        strServira         = "servir�";
        strLancamentos     = "lan�amentos";
        strOperacoes       = "opera��es";
        strEndereco        = "Endere�o";
        strInscricao       = "Inscri��o";
        strMarco           = "mar�o";
        strDiarioMaiuscula = "DI�RIO";
        strDiarioMinuscula = "Di�rio";
        strProprias        = "pr�prias";
        if(strCategoria.trim().equals("0") == true)
        {
          strCategoria = "T�cnico em Contabilidade";
        }
        else
        {
          strCategoria = "Contador";
        }
      }

      strCategoria = strCategoria + " CRC-" + strConselhoEstado.trim() + " " + strRegistroCRC.trim();  

      //String strNOMEEMPRESA        = ""; //	"D_CHAR40",
      //String strENDERECO           = ""; //	"D_CHAR40",
      //String strCEP                = ""; //	"D_CHAR20",
      //String strCIDADE             = ""; //	"D_CHAR20",
      //String strESTADO             = ""; //	"D_CHAR2",
      //String strCNPJ               = ""; //	"D_CHAR20",
      //String strINSCRICAOESTADUAL  = ""; //	"D_CHAR20",
      //String strINSCRICAOMUNICIPAL = ""; //	"D_CHAR20",
      //String strJUNTACOMERCIAL     = ""; //	"D_CHAR30"



//====================================================================================
/*
      String strEmpresa = calamgeral.centralizarTexto(strNOMEEMPRESA,40,"D",true);
      String strDiario  = strDiarioMaiuscula + " N. " + calamgeral.estofarTexto(strDiarioNumero.trim(), " ", 22,"D")    //edtDiarioNumero.Text + StringOfChar(" ", 22)
                                + "PAG. " + strPaginaInicial.trim();
      strEmpresa += strDiario;
     
      String strEmpresaFinal = calamgeral.centralizarTexto(strNOMEEMPRESA,40,"D",true);
      String strDiarioFinal  = strDiarioMaiuscula + " N. " + calamgeral.estofarTexto(strDiarioNumero.trim(), " ", 22,"D")    //edtDiarioNumero.Text + StringOfChar(" ", 22)
                                + "PAG. " + strFolhas.trim();
      strEmpresaFinal += strDiarioFinal;

      String strOTermoDeAbertura = calamgeral.estofarTexto("TERMO DE ABERTURA", " ", 32,"A") ;
      String strOTermoDeEncerramento =  calamgeral.estofarTexto("TERMO DE ENCERRAMENTO", " ", 32,"A"); 
      String strODiario          = "     " + strContem + " este livro " + strDiarioMinuscula + " " + strFolhas.trim()
                                          + " folhas numeradas " + strEletronicamente;
      String strSeguidamente     = "     e seguidamente de N. 1 a " + strFolhas.trim()
                                          + " e " + strServira
                                          + " para os " + strLancamentos + " das";
      String strAsOperacoes      = "     " + strOperacoes
                                          + " " + strProprias + " do estabelecimento do contribuinte abaixo";
      String strDescrito         = "     descrito: ";
      String strONomeDaEmpresa   = "     Nome da Empresa......: " + strNOMEEMPRESA.trim();
      String strOEndereco        = "     " + strEndereco + ".............: " + strENDERECO.trim();
      String strOCEP             = "     CEP..................: " + strCEP.trim();
      String strACidade          = "     Cidade...............: " + strCIDADE.trim();
      String strOEstado          = "     Estado...............: " + strESTADO.trim();
      String strORegistroNaJunta = "     Registro na Junta....: " + strJUNTACOMERCIAL.trim();
      String strAInscricao       = "     " + strInscricao + " Estadual...: " + strINSCRICAOESTADUAL.trim();
      String strOCNPJ            = "     CNPJ.................: " + strCNPJ.trim(); 
      //--------------------------------------------------------------
      String strADataPorExtenso =  "     " + strCIDADE.trim() + ", "
      + strDataPorExtenso.trim();
      String strLinhaDeAssinatura =  "     " + calamgeral.estofarTexto(" ", "_", 29,"D") + calamgeral.estofarTexto(" ", " ", 9,"D") + calamgeral.estofarTexto(" ", "_", 29,"D");
      String strOTitular =  "     " + calamgeral.estofarTexto(" ", " ", 4,"D") + "Titular da Empresa" + calamgeral.estofarTexto(" ", " ", 9,"D");
      String strONome =  calamgeral.centralizarTexto(strNome.trim(),
                                  44,    //int     intComprimentoAlvo,
                                  "E",   //String  strLado,
                                  false); //boolean bolUnilateral) 
      String strORepresentanteLegal =  "     " + " " + "ou seu Representante Legal" + calamgeral.estofarTexto(" ", " ", 4,"D")
        + calamgeral.centralizarTexto(strCategoria.trim(),
                                  44,    //int     intComprimentoAlvo,
                                  "E",   //String  strLado,
                                  false); //boolean bolUnilateral
     //....................................................


        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        // salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //---- strEmpresa -------------  
        salvarLinhas(strEmpresa);//           fo.write(bytEmpresa);
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //-----------------------------------
        //---- strOTermoDeAbertura -----
        salvarLinhas(strOTermoDeAbertura);//           fo.write(bytOTermoDeAbertura);
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytODiario[] = strODiario.getBytes(null);
        salvarLinhas(strODiario);//           fo.write(bytODiario);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytSeguidamente[] = strSeguidamente.getBytes(null);
        salvarLinhas(strSeguidamente);//           fo.write(bytSeguidamente);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytAsOperacoes[] = strAsOperacoes.getBytes(null);
        salvarLinhas(strAsOperacoes);//           fo.write(bytAsOperacoes);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytDescrito[] = strDescrito.getBytes(null);
        salvarLinhas(strDescrito);//           fo.write(bytDescrito);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytstrONomeDaEmpresa[] = strONomeDaEmpresa.getBytes(null);
        salvarLinhas(strONomeDaEmpresa);//           fo.write(bytstrONomeDaEmpresa);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytOEndereco[] = strOEndereco.getBytes(null);
        salvarLinhas(strOEndereco);//           fo.write(bytOEndereco);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytOCEP[] = strOCEP.getBytes(null);
        salvarLinhas(strOCEP);//           fo.write(bytOCEP);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytACidade[] = strACidade.getBytes(null);
        salvarLinhas(strACidade);//           fo.write(bytACidade);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytOEstado[] = strOEstado.getBytes(null);
        salvarLinhas(strOEstado);//           fo.write(bytOEstado);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytORegistroNaJunta[] = strORegistroNaJunta.getBytes(null);
        salvarLinhas(strORegistroNaJunta);//           fo.write(bytORegistroNaJunta);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytAInscricao[] = strAInscricao.getBytes(null);
        salvarLinhas(strAInscricao);//           fo.write(bytAInscricao);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytOCNPJ[] = strOCNPJ.getBytes(null); 
        salvarLinhas(strOCNPJ);//           fo.write(bytOCNPJ);
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //----- strADataPorExtenso -------
        salvarLinhas(strADataPorExtenso);//           fo.write(bytADataPorExtenso);
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //----- strLinhaDeAssinatura -----
        salvarLinhas(strLinhaDeAssinatura);//           fo.write(bytLinhaDeAssinatura);
        //----- strOTitular strONOme -----
        salvarLinhas(strOTitular + strONome);//           fo.write(bytOTitular);
           //byte bytONome[] = strONome.getBytes(null) ;
        //----- strORepresentanteLegal ---
        salvarLinhas(strORepresentanteLegal);//           fo.write(bytORepresentanteLegal);

        salvarLinhas("|");//           fo.write(" \f".getBytes());  //#12;

           //=================== encerramento =========================
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //---- strEmpresaFinal --------------  
        salvarLinhas(strEmpresaFinal);//           fo.write(bytEmpresaFinal);
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //-----------------------------------
        //---- strOTermoDeEncerramento ------
/*
        salvarLinhas(strOTermoDeEncerramento);//           fo.write(bytOTermoDeEncerramento1);
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //---- strODiario ----------------
        salvarLinhas(strODiario);//           fo.write(bytODiario1);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytSeguidamente1[] = strSeguidamente.getBytes(null);
        salvarLinhas(strSeguidamente);//           fo.write(bytSeguidamente1);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytAsOperacoes1[] = strAsOperacoes.getBytes(null);
        salvarLinhas(strAsOperacoes);//           fo.write(bytAsOperacoes1);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytDescrito1[] = strDescrito.getBytes(null);
        salvarLinhas(strDescrito);//           fo.write(bytDescrito1);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytstrONomeDaEmpresa1[] = strONomeDaEmpresa.getBytes(null);
        salvarLinhas(strONomeDaEmpresa);//           fo.write(bytstrONomeDaEmpresa1);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytOEndereco1[] = strOEndereco.getBytes(null);
        salvarLinhas(strOEndereco);//           fo.write(bytOEndereco1);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytOCEP1[] = strOCEP.getBytes(null);
        salvarLinhas(strOCEP);//           fo.write(bytOCEP1);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytACidade1[] = strACidade.getBytes(null);
        salvarLinhas(strACidade);//           fo.write(bytACidade1);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytOEstado1[] = strOEstado.getBytes(null);
        salvarLinhas(strOEstado);//           fo.write(bytOEstado1);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytORegistroNaJunta1[] = strORegistroNaJunta.getBytes(null);
        salvarLinhas(strORegistroNaJunta);//           fo.write(bytORegistroNaJunta1);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytAInscricao1[] = strAInscricao.getBytes(null);
        salvarLinhas(strAInscricao);//           fo.write(bytAInscricao1);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytOCNPJ1[] = strOCNPJ.getBytes(null); 
        salvarLinhas(strOCNPJ);//
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytADataPorExtenso1[] = strADataPorExtenso.getBytes(null);
        salvarLinhas(strADataPorExtenso);//           fo.write(bytADataPorExtenso1);
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytLinhaDeAssinatura1[] = strLinhaDeAssinatura.getBytes(null);
        salvarLinhas(strLinhaDeAssinatura);//           fo.write(bytLinhaDeAssinatura1);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytOTitular1[] = strOTitular.getBytes(null);
        salvarLinhas(strOTitular + strONome);//           fo.write(bytOTitular1);
           //byte bytONome1[] = strONome.getBytes(null) ;
        //salvarLinhas(strONome);//           fo.write(bytONome1);
        //salvarLinhas("^\n");//           fo.write("^\n".getBytes());
           //byte bytORepresentanteLegal1[] = strORepresentanteLegal.getBytes(null); 
        salvarLinhas(strORepresentanteLegal);//           fo.write(bytORepresentanteLegal1);
        salvarLinhas("^\n");//           fo.write("^\n".getBytes());
        salvarLinhas("|");//           fo.write(" \f".getBytes());  //#12;
*/
      //============================================================================

     imprimeLinhaTermo(conn);
     System.out.println(" - - - - F I M - - - -"); 

     return intErro;

  } //Fim gerarTextoSemAcento


//============================================================================
  //============================ NOVO ==================================================
  public int imprimeLinhaTermo(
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

      file = new File("TermAberGfx.txt");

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

      while((data = bufferedReader.readLine()) != null)
      {

        //................................................
        if (data.equals("")) 
        {
          data = " ";
        }
        //.................................................

        //int    column   = 0; 
        int    intLen   = data.length();
        String strCarac = "";
        int    intI;      
        String strLinhaAimprimir = "";

        for(intI = 0; intI < intLen; intI++)
        {

          strCarac = data.substring(intI,intI + 1);
          if(strCarac.equals("|")) 
          {
            System.out.println("Sinal de avanco de pagina");
            graphics.dispose();                        // Flush page
            graphics = printJob.getGraphics();         // Access to printer
            graphics.translate(leftMargin, topMargin); // Skip margins
            graphics.clipRect(0, 0, pageSize.width, pageSize.height);  //pageSize.width, pageSize.height);
            graphics.setFont(font);
            line = fontAscent;   contadorGlobalDeLinhas = 0;
            column = 0;
            //------------------------------------------------------------
            line += fontHeight; 
            column = 0;                    
            //strLinhaAimprimir = ""; 
            //return intErro;
          }       
          else
          { 

            if(strCarac.equals("^")) 
            {
              //System.out.println("<" + strLinhaAimprimir + ">");
              //graphics.drawString(strLinhaAimprimir, column, line); //token, column, line);
              //line += fontHeight; 
              //strLinhaAimprimir = ""; 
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
                  //strCarac = "***";
                }
                else
                {
                  strLinhaAimprimir += strCarac;
                }
              }
            }
          }

        } //Fim for
        graphics.drawString(strLinhaAimprimir, column, line); //token, column, line);
        line += fontHeight; 
        System.out.println(strLinhaAimprimir);

      } //Fim while data = readLine() ...

      //graphics.dispose();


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
    

  } //Fim imprimeLinhaTermo
}
  //=============================== FIM NOVO =============================================




//====================================================================================
  //----------------------- salvarLinhas -------------------------------

/*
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
*/
   //-------------------------------------------------------------------

/*

   public static void 	main(String[] args)
   {
     String strMensagemDeErro = "";
     long   lngResultado = 0;
     double dblResultado = 0;
     final Connection conec = null;

    //-----------------------------------------
    if(args.length > 0) //== 1)
    {
      System.out.println("\nOtto Fuchshuber\nJavaCalamus\n" + etiqueta);
      return;
    }


     final ImprimeTermoGrafica termoabertura = new ImprimeTermoGrafica();


    //---------------------------------------------------
    final Connection con = null;
    font = new Font("monospaced", Font.PLAIN, 7);
    final int intCriterio = 0;
 

    text.setEditable(false);
    frame.getContentPane().add(text, "Center");
    text.setText("Press \"Print\" to print"); 
    frame.getContentPane().add(button, "East");
  */  
/*
    button.addActionListener(new ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
        termoabertura.printTermo(
          conec       ,
          "1"         , 
          "100"       , //String strFolhas,
          "2"         , //String strPaginaInicial,
          "3"         , //String strDiarioNumero,
          "31 de agosto de 2000", //String strDataPorExtenso,
          "60"        , //String strMaxLinhas,
          "12"        ,
          "0"         , //String strAcentos,
          "Otto Fuchshuber", //String strNome,
          "0"         , //String strCategoria,
          "RJ"        , //String strConselhoEstado,
          "011.015-53"  //String strRegistroCRC
          //"TermAberGfx.txt"
          );
*/
//          Connection con,
//          String strTipoImpressao,
//          String strFolhas,
//          String strPaginaInicial,
//          String strDiarioNumero,
//          String strDataPorExtenso,
//          String strMaxLinhas,
//          String strFonte,
//          String strAcentos,
//          String strNome,
//          String strCategoria,
//          String strConselhoEstado,
//          String strRegistroCRC,
//          String strNomeDaImpressora
//    )
//                  con, //           Connection con        ,
//                  0  , //          int intValoresNules   ,
//                  96 , //           int intMaxLinhas      ,
//                  1  , //           int intPaginaInicial  ,
//                  1  , //           int intImprimeDataHoje,
//                  1  , //           int intLinhaInicial   ,
//                  "select * from planodecontas order by codigodeclassificacao" //, //           String strLinhaDeFiltragemSQL,
//                  );

//      }
 //   });
/*
    frame.pack();
    frame.addWindowListener(new WindowAdapter() 
    {
      public void windowClosing(WindowEvent evt) 
      {
        System.exit(0);
      }
    });
    frame.setVisible(true);



/* //===========================================================================
     try
     {

       termoabertura.printTermo(
          conec       ,
          "1"         , 
          "100"       , //String strFolhas,
          "2"         , //String strPaginaInicial,
          "3"         , //String strDiarioNumero,
          "31 de agosto de 2000", //String strDataPorExtenso,
          "60"        , //String strMaxLinhas,
          "12"        ,
          "0"         , //String strAcentos,
          "Otto Fuchshuber", //String strNome,
          "0"         , //String strCategoria,
          "RJ"        , //String strConselhoEstado,
          "011.015-53", //String strRegistroCRC
          "TermAberGfx.txt"
        );
     }
     catch(Exception ex)
     {
       ex.printStackTrace();
     }
*/ //=========================================================================


//  } //Fim main

/*
  //===========================================================
  //----------------------- salvarLinhas -------------------------------
  public int salvarLinhas(String linhaASalvar)
  {
     int intErro              = 0;
     int intCaractereExportar = 0;

     if (linhaASalvar.equals("")) 
     {
       linhaASalvar = " ";
     }



if(linhaASalvar.equals(""))
{
  System.out.println("linhaASalvar vazia"); 
  return intErro;
}
//else
//{
//  System.out.println(linhaASalvar);
//}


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




} //Fim class ImprimeTermoGrafica

*/
//###############################################################################

