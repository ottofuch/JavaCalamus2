package javacalamusteste;

// PrinterParaArquivoTermo  06.12.2005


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
*/

public class PrinterParaArquivoTermo
{
   static String etiqueta = "PrinterParaArquivoTermo.java 06-12-2005";
   Connection conn = null;

   private String page[][];


   public PrinterParaArquivoTermo()
   {

   }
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



   //========================
   public int gerarTextoDoTermo(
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
     String strRegistroCRC,
     String strNomeDaImpressora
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

     FileOutputStream fout;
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
        ativarConexaoFirebird();
      } 
      catch(Exception ex)  //SQLException ex) //
      {
        System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
        ex.printStackTrace();
      }
      //--------------------------------------------------------

      //strConsultaSQL =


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


/*
      //------------------- cabecalho abertura ------------
      strTextoDoTermo = strCrLf
      + calamgeral.centralizarTexto(strNOMEEMPRESA,40,"D",true)
      + strDiarioMaiuscula + " N. " + calamgeral.estofarTexto(strDiarioNumero.trim(), " ", 22,"D")    //edtDiarioNumero.Text + StringOfChar(" ", 22)
      + "PAG. " + strPaginaInicial.trim()
      + strCrLf
      + strCrLf + strCrLf + strCrLf
      + strCrLf + strCrLf + strCrLf
      + strCrLf + strCrLf + strCrLf;

      //--------------------- fim abertura --------------

      strTextoDoTermo = strTextoDoTermo
      + calamgeral.estofarTexto("TERMO DE ABERTURA", " ", 32,"A")   //StringOfChar(' ', 32)  + 'TERMO DE ABERTURA'
      + strCrLf
      + strCrLf + strCrLf + strCrLf
      + strCrLf + strCrLf + strCrLf
      + "     " + strContem + " este livro " + strDiarioMinuscula + " " + strFolhas.trim()
      + " folhas numeradas " + strEletronicamente
      + strCrLf
      + "     e seguidamente de N. 1 a "
      + strFolhas.trim()
      + " e " + strServira
      + " para os " + strLancamentos + " das"
      + strCrLf
      + "     " + strOperacoes
      + " " + strProprias + " do estabelecimento do contribuinte abaixo"
      + strCrLf
      + "     descrito: ";


      strTextoDoTermo = strTextoDoTermo
      + strCrLf + strCrLf
      + "     Nome da Empresa......: " + strNOMEEMPRESA.trim()
      + strCrLf
      + "     " + strEndereco + ".............: " + strENDERECO.trim()
      + strCrLf
      + "     CEP..................: " + strCEP.trim()
      + strCrLf
      + "     Cidade...............: " + strCIDADE.trim()   
      + strCrLf
      + "     Estado...............: " + strESTADO.trim()
      + strCrLf
      + "     Registro na Junta....: " + strJUNTACOMERCIAL.trim()
      + strCrLf
      + "     " + strInscricao + " Estadual...: " + strINSCRICAOESTADUAL.trim()
      + strCrLf
      + "     CNPJ.................: " + strCNPJ.trim(); 

      ////strTipoImpressao,
      //String strFolhas,
      //String strPaginaInicial,
      //String strDiarioNumero,
      //String strDataPorExtenso,
      //String strMaxLinhas,
      ////strFonte,
      //strAcentos,
      //String strNome,
      //String strCategoria,
      //String strConselhoEstado,
      //String strRegistroCRC

      strTextoDoTermo = strTextoDoTermo
      + strCrLf
      + strCrLf + strCrLf + strCrLf
      + "     " + strCIDADE.trim() + ", "
      + strDataPorExtenso.trim()
      + strCrLf
      + strCrLf + strCrLf + strCrLf
      + "     " + calamgeral.estofarTexto(" ", "_", 29,"D") + calamgeral.estofarTexto(" ", " ", 9,"D") + calamgeral.estofarTexto(" ", "_", 29,"D")
      + strCrLf
      + "     " + calamgeral.estofarTexto(" ", " ", 4,"D") + "Titular da Empresa" + calamgeral.estofarTexto(" ", " ", 9,"D")

      + calamgeral.centralizarTexto(strNome.trim(),
                                  44,    //int     intComprimentoAlvo,
                                  "E",   //String  strLado,
                                  false) //boolean bolUnilateral) 
      + strCrLf
      + "     " + " " + "ou seu Representante Legal" + calamgeral.estofarTexto(" ", " ", 4,"D")

        + calamgeral.centralizarTexto(strCategoria.trim(),
                                  44,    //int     intComprimentoAlvo,
                                  "E",   //String  strLado,
                                  false) //boolean bolUnilateral) 
      + strCrLf + "\f"; //#12;

      //------------------- Termo de Encerramento ---------------------
      //#############################################################################################
      //------------------- cabecalho encerramento ------------
      strTextoDoTermo += strCrLf
      + calamgeral.centralizarTexto(strNOMEEMPRESA,40,"D",true)
      + strDiarioMaiuscula + " N. " + calamgeral.estofarTexto(strDiarioNumero.trim(), " ", 22,"D")    //edtDiarioNumero.Text + StringOfChar(" ", 22)
      + "PAG. " + strFolhas.trim()   //strPaginaInicial.trim()
      + strCrLf
      + strCrLf + strCrLf + strCrLf
      + strCrLf + strCrLf + strCrLf
      + strCrLf + strCrLf + strCrLf;

      //--------------------- fim encerramento --------------

      strTextoDoTermo = strTextoDoTermo
      + calamgeral.estofarTexto("TERMO DE ENCERRAMENTO", " ", 32,"A")   //StringOfChar(' ', 32)  + 'TERMO DE ABERTURA'
      + strCrLf
      + strCrLf + strCrLf + strCrLf
      + strCrLf + strCrLf + strCrLf
      + "     " + strContem + " este livro " + strDiarioMinuscula + " " + strFolhas.trim()
      + " folhas numeradas " + strEletronicamente
      + strCrLf
      + "     e seguidamente de N. 1 a "
      + strFolhas.trim()
      + " e " + strServira
      + " para os " + strLancamentos + " das"
      + strCrLf
      + "     " + strOperacoes
      + " " + strProprias + " do estabelecimento do contribuinte abaixo"
      + strCrLf
      + "     descrito: ";


      strTextoDoTermo = strTextoDoTermo
      + strCrLf + strCrLf
      + "     Nome da Empresa......: " + strNOMEEMPRESA.trim()
      + strCrLf
      + "     " + strEndereco + ".............: " + strENDERECO.trim()
      + strCrLf
      + "     CEP..................: " + strCEP.trim()
      + strCrLf
      + "     Cidade...............: " + strCIDADE.trim()   
      + strCrLf
      + "     Estado...............: " + strESTADO.trim()
      + strCrLf
      + "     Registro na Junta....: " + strJUNTACOMERCIAL.trim()
      + strCrLf
      + "     " + strInscricao + " Estadual...: " + strINSCRICAOESTADUAL.trim()
      + strCrLf
      + "     CNPJ.................: " + strCNPJ.trim(); 

      strTextoDoTermo = strTextoDoTermo
      + strCrLf
      + strCrLf + strCrLf + strCrLf
      + "     " + strCIDADE.trim() + ", "
      + strDataPorExtenso.trim()
      + strCrLf
      + strCrLf + strCrLf + strCrLf
      + "     " + calamgeral.estofarTexto(" ", "_", 29,"D") + calamgeral.estofarTexto(" ", " ", 9,"D") + calamgeral.estofarTexto(" ", "_", 29,"D")
      + strCrLf
      + "     " + calamgeral.estofarTexto(" ", " ", 4,"D") + "Titular da Empresa" + calamgeral.estofarTexto(" ", " ", 9,"D")

      + calamgeral.centralizarTexto(strNome.trim(),
                                  44,    //int     intComprimentoAlvo,
                                  "E",   //String  strLado,
                                  false) //boolean bolUnilateral) 
      + strCrLf
      + "     " + " " + "ou seu Representante Legal" + calamgeral.estofarTexto(" ", " ", 4,"D")

        + calamgeral.centralizarTexto(strCategoria.trim(),
                                  44,    //int     intComprimentoAlvo,
                                  "E",   //String  strLado,
                                  false) //boolean bolUnilateral) 

      + strCrLf + "\f"; //#12;


*/

//====================================================================================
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
     try
     {
           FileOutputStream fo = new FileOutputStream(strNomeDaImpressora, true); //printerName);
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
 //          byte bytEmpresa[] = strEmpresa.getBytes(null);  
 //          fo.write(bytEmpresa);
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           //-----------------------------------
//           byte bytOTermoDeAbertura[] = strOTermoDeAbertura.getBytes(null);
//           fo.write(bytOTermoDeAbertura);
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
          
//           byte bytODiario[] = strODiario.getBytes(null);
//           fo.write(bytODiario);
           fo.write(" \n".getBytes());
 //          byte bytSeguidamente[] = strSeguidamente.getBytes(null);
 //          fo.write(bytSeguidamente);
           fo.write(" \n".getBytes());
//           byte bytAsOperacoes[] = strAsOperacoes.getBytes(null);
//           fo.write(bytAsOperacoes);
           fo.write(" \n".getBytes());
 //          byte bytDescrito[] = strDescrito.getBytes(null);
 //          fo.write(bytDescrito);

           fo.write(" \n".getBytes());
//           byte bytstrONomeDaEmpresa[] = strONomeDaEmpresa.getBytes(null);
//           fo.write(bytstrONomeDaEmpresa);
           fo.write(" \n".getBytes());
//           byte bytOEndereco[] = strOEndereco.getBytes(null);
//           fo.write(bytOEndereco);
           fo.write(" \n".getBytes());
//           byte bytOCEP[] = strOCEP.getBytes(null);
//           fo.write(bytOCEP);
           fo.write(" \n".getBytes());
//           byte bytACidade[] = strACidade.getBytes(null);
//           fo.write(bytACidade);
           fo.write(" \n".getBytes());
//           byte bytOEstado[] = strOEstado.getBytes(null);
//           fo.write(bytOEstado);
           fo.write(" \n".getBytes());
//           byte bytORegistroNaJunta[] = strORegistroNaJunta.getBytes(null);
//           fo.write(bytORegistroNaJunta);
           fo.write(" \n".getBytes());
//           byte bytAInscricao[] = strAInscricao.getBytes(null);
//           fo.write(bytAInscricao);
           fo.write(" \n".getBytes());
//           byte bytOCNPJ[] = strOCNPJ.getBytes(null); 
//           fo.write(bytOCNPJ);

           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
//           byte bytADataPorExtenso[] = strADataPorExtenso.getBytes(null);
//           fo.write(bytADataPorExtenso);
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
//           byte bytLinhaDeAssinatura[] = strLinhaDeAssinatura.getBytes(null);
//           fo.write(bytLinhaDeAssinatura);
           fo.write(" \n".getBytes());
//           byte bytOTitular[] = strOTitular.getBytes(null);
//           fo.write(bytOTitular);
//           byte bytONome[] = strONome.getBytes(null) ;
//           fo.write(bytONome);
           fo.write(" \n".getBytes());
//           byte bytORepresentanteLegal[] = strORepresentanteLegal.getBytes(null); 
//           fo.write(bytORepresentanteLegal);
           fo.write(" \n".getBytes());
           fo.write(" \f".getBytes());  //#12;
           //=================== encerramento =========================
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
//           byte bytEmpresaFinal[] = strEmpresaFinal.getBytes(null);  
//           fo.write(bytEmpresaFinal);
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           //-----------------------------------
//           byte bytOTermoDeEncerramento1[] = strOTermoDeEncerramento.getBytes(null);
//           fo.write(bytOTermoDeEncerramento1);
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
          
//           byte bytODiario1[] = strODiario.getBytes(null);
//           fo.write(bytODiario1);
           fo.write(" \n".getBytes());
//           byte bytSeguidamente1[] = strSeguidamente.getBytes(null);
//           fo.write(bytSeguidamente1);
           fo.write(" \n".getBytes());
//           byte bytAsOperacoes1[] = strAsOperacoes.getBytes(null);
//           fo.write(bytAsOperacoes1);
           fo.write(" \n".getBytes());
//           byte bytDescrito1[] = strDescrito.getBytes(null);
//           fo.write(bytDescrito1);

           fo.write(" \n".getBytes());
//           byte bytstrONomeDaEmpresa1[] = strONomeDaEmpresa.getBytes(null);
//           fo.write(bytstrONomeDaEmpresa1);
           fo.write(" \n".getBytes());
//           byte bytOEndereco1[] = strOEndereco.getBytes(null);
//           fo.write(bytOEndereco1);
//           fo.write(" \n".getBytes());/
//           byte bytOCEP1[] = strOCEP.getBytes(null);
//           fo.write(bytOCEP1);
           fo.write(" \n".getBytes());
//           byte bytACidade1[] = strACidade.getBytes(null);
//           fo.write(bytACidade1);
           fo.write(" \n".getBytes());
//           byte bytOEstado1[] = strOEstado.getBytes(null);
//           fo.write(bytOEstado1);
           fo.write(" \n".getBytes());
//           byte bytORegistroNaJunta1[] = strORegistroNaJunta.getBytes(null);
//           fo.write(bytORegistroNaJunta1);
           fo.write(" \n".getBytes());
//           byte bytAInscricao1[] = strAInscricao.getBytes(null);
//           fo.write(bytAInscricao1);
           fo.write(" \n".getBytes());
//           byte bytOCNPJ1[] = strOCNPJ.getBytes(null); 
//           fo.write(bytOCNPJ1);

           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
//           byte bytADataPorExtenso1[] = strADataPorExtenso.getBytes(null);
//           fo.write(bytADataPorExtenso1);
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
//           byte bytLinhaDeAssinatura1[] = strLinhaDeAssinatura.getBytes(null);
//           fo.write(bytLinhaDeAssinatura1);
           fo.write(" \n".getBytes());
//           byte bytOTitular1[] = strOTitular.getBytes(null);
 //          fo.write(bytOTitular1);
//           byte bytONome1[] = strONome.getBytes(null) ;
//           fo.write(bytONome1);
           fo.write(" \n".getBytes());
//           byte bytORepresentanteLegal1[] = strORepresentanteLegal.getBytes(null); 
//           fo.write(bytORepresentanteLegal1);
           fo.write(" \n".getBytes());
           fo.write(" \f".getBytes());  //#12;
           //==========================================================

           fo.flush();
           fo.close();
     }
     catch(Exception e)
     {
            e.printStackTrace();
     }
     //.................................................................
//====================================================================================


//#############################################################################################


      //============================================================================
/*
          //................. gravar linha ...................... 
            switch(intTipoImpressao) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
            {
              case 1: //1 - gera arquivo .txt

              try
              {
                for(int intK = 0; intK < strTextoDoTermo.length(); intK++)
                {
                  intCaractereExportar = strTextoDoTermo.charAt(intK); //, intK+1) ;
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
*/

     //---------------------------------------------------------------
     //try
     //{
     // fout.close();
     //}
     //catch(Exception e)
     //{
     //  System.out.println("erro ao fechar arquivo PlanCont.txt");
     //}
     //--------------------------------------------------------------

     return intErro;

  } //Fim gerarTextoSemAcento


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


     PrinterParaArquivoTermo termoabertura = new PrinterParaArquivoTermo();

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
       //razao.gerarRazao(
       // conec,                 
       // "and (codigodeclassificacao like 'x%'or codigodeclassificacao like '2.1.1.001%' )",
       // 1,  //int         intCriterio          , // 0= Todas as contas; 1= contas selecionadas
       // 1,  //int         intTipoImpressao     , // 1= em arquivo; 2= matricial; 3=grafica
       // 60, //int         intMaxLinhas         ,
       // 0,  //int         intMovimentoZero     , // 0 = N�o; 1 = Sim;
       // 0,  //int         intAvancarPagina     , // 0 = N�o; 1 = Sim;
       // 1   //int         intImprimirHoje        // 0 = N�o; 1 = Sim;
       // );
        
       //System.out.println(diario.gerarDiario(
       //  conec, //Connection  con           ,
       //  "01.08.2000", //String dataInicial        ,
       //  "31.08.2000", //String dataFinal          ,
       //  1,  //int    diarioNumero       ,
       //  2,  //int    folhaInicial       ,
       //  1,  //int    tipoImpressao      , // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
       //  60, //int    intMaxLinhas       ,  
       //  1,  //int    intImprimirDataHoje, // 0 = nao;         1 = sim;
       //  0 //int    intOrigem            // 0 = Lancamentos; 1 = LancamAux;
       //                 ) );

       //System.out.println(diario.montarCabecalhoRazao(
       //  conec, //Connection con,
       //  1 ,//int    intPaginaCorrente,
       //  "01.08.2000",//String strDataInicio,
       //  "31.08.2000",//String strDataFim,
       //  1,//int    intDiarioNumero,
       //  1,//int    intImprimeDataHoje, //intImprimirHoje,   // 0 = nao;         1 = sim; 
       //  1 //int    intTipoImpressora // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
       //  ) );

       termoabertura.gerarTextoDoTermo(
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
          "TermAber.txt"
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




} //Fim class PrinterParaArquivoTermo


//###############################################################################

/* =================================================================================

   //======================= gerarDiario ========================================== 
   public int gerarDiario(
     Connection  con           ,
     String strDataInicial     ,
     String strDataFinal       ,
     int    intDiarioNumero    ,
     int    folhaInicial       ,
     int    intTipoImpressao   , // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
     int    intMaxLinhas       ,  
     int    intImprimirDataHoje, // 0 = nao;         1 = sim;
     int    intOrigem            // 0 = Lancamentos; 1 = LancamAux;
                        )
   {
     int intErro = 0;

     String strConsultaSQL            = "";
     String strDataAnterior = "";
     String strDataAtual    = "";
     String strDebitoOuCredito        = "";
     String strLinhaDaData  = "";
     String strLinhaDoTotal = "";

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
        "select * " ;
   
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

      //System.out.println("\n-------------- SQL --------------------\n" + strConsultaSQL + "\n--------------------------------"); 
      //--------------------------------------------------------


      //-------------------Criar arquivo texto vazio ---------------------
      if(intTipoImpressao == 1)
      {
        try
        {
          fout = new FileOutputStream("Diario.txt", false);
        }
        catch(FileNotFoundException e)
        {
          //"221 Erro ao abrir arquivo de saida Diario.txt"  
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
        fout = new FileOutputStream("Diario.txt", true);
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
      //String strDataAnterior  = "";
      
      //+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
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
      String strNomeContaDebito       = "";
      String strNomeContaCredito      = ""; 
      String strtextocodigohistorio   = "";

      String strHistoricoCompleto     = "";

      String strinicialFormat         = "";

      String strLinhaDiario = "";

      UCalamGeral calamgeral = new UCalamGeral();

      //double dblstrinicial = 0;
      //double dblSaldo      = 0;
      //double dblSaldoForm  = 0;
      //String strLinhaRazao    = "";
      //String strdatalancam    = "";
      //String strHistorico     = "";
      //String strContraPartida = "";
      //String strChave         = "";
      //String strHistorico1    = "";
      //String strHistorico2    = "";

      String strSomaDebitos   = "";
      String strSomaCreditos  = "";
      double dblSomaDebitos   =  0;
      double dblSomaCreditos  =  0;
      int    intStatusPartida = 0;

      intPaginaCorrente = folhaInicial - 1;

      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL);
        while (rs.next())
        {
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

          //lngCodigoReduzido        = rs.getLong("CODIGOREDUZIDO");
          //intCodigoReduzido        = rs.getInt("CODIGOREDUZIDO");
          //strTipoDeConta           = rs.getString("TIPODECONTA");
          //dblSaldoIniciacao        = rs.getDouble("SALDOINICIACAO");

          //-------------- gravar cabecalho --------------------------------------
          intLinhaAtual += 1;

          
          if(intLinhaAtual > intMaxLinhas || bolPrimeiraPagina == true)
          {
             intPaginaCorrente += 1;
             strCabecalho = montarCabecalhoDiario(
                conn               , 
                intPaginaCorrente  ,
                intDiarioNumero    ,
                intImprimirDataHoje, //intImprimirHoje,   // 0 = nao;         1 = sim; 
                intTipoImpressao);   // 1 - gera arquivo *.txt; 2 - matricial; 3 - graf

            intLinhaAtual   = 6; //4;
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
          }  //Fim cabecalho

          //--------------- Fim gravarCabecalho -----------------------

          //--------------- gravar Linha da Data---------------------
          //                                                               01/10/2000 ****************************************

          strDataAtual = calamgeral.converterDataJavaParaDDMMAAAA(strdatalancam.trim(), "/");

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
               + "****************************************"
               + "\r\n";

            strLinhaDoTotal = "                                                                    TOTAL =         "
               + strSomaDebitos + strSomaCreditos  + "\r\n";

            if(bolPrimeiraPagina == true)
            {
               bolPrimeiraPagina = false;
            }
            else
            {
              strLinhaDaData = strLinhaDoTotal + strLinhaDaData;
            }             

            dblSomaDebitos  =  Double.parseDouble(strvalordebito.trim());
            dblSomaCreditos =  Double.parseDouble(strvalorcredito.trim());             
          
            //................. gravar ...................... 
            switch(intTipoImpressao) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
            {
                case 1: //1 - gera arquivo .txt

                try
                {
                  for(int intK = 0; intK < strLinhaDaData.length(); intK++)
                  {
                    intCaractereExportar = strLinhaDaData.charAt(intK); //, intK+1) ;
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
            } //Fim datas diferentes

            strDataAnterior = strDataAtual.trim();
           //---------------- Fim Inicio da Conta ----------------------


          //---------------- Linhas do Diario --------------------------      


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
      String strNomeContaDebito       = "";
      String strNomeContaCredito      = ""; 
      String strtextocodigohistorio   = "";

ENCARGOS SOCIAIS                            3.1.1.003    186
      FGTS Art.nono n/mes pessoal de operacao                               |  8309|         625,70
a SALARIOS A PAGAR                          2.1.4.001    116
      FGTS Art.nono n/mes pessoal de operacao                               |  8309|                        625,70
IMOBILIZACOES EM ANDAMENTO-COLETI           1.3.2.013     78
      Conf.Registro de Entradas n. 06, fls 3                            7899|  7947|     283.500,00
MATERIAL DE OFICINAS                        1.1.6.007     37
      Conf.Registro de Entradas n. 06, fls 3                            7899|  7945|       5.371,19

          strLinhaDiario = "";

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

          strHistoricoCompleto = strtextocodigohistorio.trim() + " " + strcomplemento.trim();
          if(strHistoricoCompleto.length() > 53)
          {
            strHistoricoCompleto = "      " + strHistoricoCompleto.substring(0,53) + "\r\n"
              + "      " + calamgeral.estofarTexto(strHistoricoCompleto.substring(53).trim()," ",53,"D" ) 
              + "   ";

          }
          else
          {
            strHistoricoCompleto = "      " + calamgeral.estofarTexto(strHistoricoCompleto.trim()," ",53,"D" ) 
               + "   ";

          }

          switch(intStatusPartida)
          {
            case 1: // 0 1  Partida Multipla, lado credito

               strLinhaDiario = 
                  "a " + calamgeral.estofarTexto(strNomeContaCredito.trim()," ",40,"D" ) + " " 
                + calamgeral.estofarTexto(strcreditolongo.trim()," ",12,"D" )            + " "
                + calamgeral.estofarTexto(strcreditoreduzido.trim()," ",5,"A" )          + " "     
                + "\r\n" + strHistoricoCompleto 
                + calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" )       + "|"
                + calamgeral.estofarTexto(strclave.trim()," ",5,"A" )                    + "|"
                + "              " //+ strvalordebito            + " "
                + calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalorcredito.trim()))," ",16,"A" ) + " "
                + "\r\n";

               break;
            case 10: // 1 0  Partida Multipla, lado d�bito
               strLinhaDiario = 
                  calamgeral.estofarTexto(strNomeContaDebito.trim()," ",40,"D" )   + "   " //strNomeContaDebito.trim()    + " " 
                + calamgeral.estofarTexto(strdebitolongo.trim()," ",12,"D" )       + " "
                + calamgeral.estofarTexto(strdebitoreduzido.trim()," ",5,"A" )     + " "
                + "\r\n" + strHistoricoCompleto 
                + calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" ) + "|"
                + calamgeral.estofarTexto(strclave.trim()," ",5,"A" )              + "|"
                + calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalordebito.trim()))," ",16,"A" )  + " "
                + "              " //+ strvalorcredito      + " "
                + "\r\n";

              break;
            case 11: //partida simples
               strLinhaDiario = 
                  calamgeral.estofarTexto(strNomeContaDebito.trim()," ",40,"D" )   + "   " //strNomeContaDebito.trim()    + " " 
                + calamgeral.estofarTexto(strdebitolongo.trim()," ",12,"D" )       + " "
                + calamgeral.estofarTexto(strdebitoreduzido.trim()," ",5,"A" )     + " "
                + "\r\n" + strHistoricoCompleto 
                + calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" ) + "|"
                + calamgeral.estofarTexto(strclave.trim()," ",5,"A" )              + "|"
                + calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalordebito.trim()))," ",16,"A" )  + " "
                + "              " //+ strvalorcredito      + " "
                + "\r\n"
                + "a " + calamgeral.estofarTexto(strNomeContaCredito.trim()," ",40,"D" ) + " " 
                + calamgeral.estofarTexto(strcreditolongo.trim()," ",12,"D" )            + " "
                + calamgeral.estofarTexto(strcreditoreduzido.trim()," ",5,"A" )          + " "
                + "\r\n" + strHistoricoCompleto
                + calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" )       + "|"
                + calamgeral.estofarTexto(strclave.trim()," ",5,"A" )                    + "|"
                + "              " //+ strvalordebito            + " "
                + calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalorcredito.trim()))," ",16,"A" ) + " "
                + "\r\n";

              break;  
            case 0:
            default:
              intErro = 1999; 
              return intErro;      

          } //Fim switch intStatusPartida


//====================================================================================



          //................. gravar strLinhaDiario ...................... 
            switch(intTipoImpressao) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
            {
              case 1: //1 - gera arquivo .txt

              try
              {
                for(int intK = 0; intK < strLinhaDiario.length(); intK++)
                {
                  intCaractereExportar = strLinhaDiario.charAt(intK); //, intK+1) ;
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




          //---------------- Fim Linhas do Diario --------------------------



        } //Fim while

       //............. ultima rodada - ajustar ao case.......................

//            dblSomaDebitos  +=  Double.parseDouble(strvalordebito.trim());
//            dblSomaCreditos +=  Double.parseDouble(strvalorcredito.trim());

            strSomaDebitos  = nfCur.format(dblSomaDebitos);
            strSomaCreditos = nfCur.format(dblSomaCreditos);

            //variavel, estofo, tamanho, A ou D
            strSomaDebitos        = calamgeral.estofarTexto(strSomaDebitos," ",16,"A" );
            strSomaCreditos       = calamgeral.estofarTexto(strSomaCreditos," ",16,"A" );

            strLinhaDoTotal = "                                                                    TOTAL =         "
               + strSomaDebitos + strSomaCreditos  + "\r\n";


//strLinhaDoTotal
            switch(intTipoImpressao) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
            {
              case 1: //1 - gera arquivo .txt

              try
              {
                for(int intK = 0; intK < strLinhaDoTotal.length(); intK++)
                {
                  intCaractereExportar = strLinhaDoTotal.charAt(intK); //, intK+1) ;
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
            //................ fim gravar Ultima Rodada..................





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



     return intErro; 
   } //Fim gerarRazao  

   //====================== montarCabecalhoDiario ======================
   public String montarCabecalhoDiario(
       Connection con,
       int    intPaginaCorrente,
       //String strDataInicio,
       //String strDataFim,
       int    intDiarioNumero,
       int    intImprimeDataHoje, //intImprimirHoje,   // 0 = nao;         1 = sim; 
       int    intTipoImpressora // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
       )
   {
     String strNomeDaEmpresa    = "";
     String strDiario           = "";
     String strDiarioNumero     = "";
     //String strDataInicial      = "";
     //String strAte              = "";
     //String strDataFinal        = "";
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

     //FileOutputStream fout;

//
//Viacao Vera Cruz S.A.                           DIARIO No  1                                            PAG.     2
//
//NOME DA CONTA    HISTORICO              CLASSIFICACAO CODIGO           GRUPO  CLAVE          DEBITO        CREDITO
//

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
     //
     //Viacao Vera Cruz S.A.                           DIARIO No  1                                            PAG.     2
     //
     //NOME DA CONTA    HISTORICO              CLASSIFICACAO CODIGO           GRUPO  CLAVE          DEBITO        CREDITO
     //

//ottto
     //Viacao Vera Cruz S.A.                          RAZAO                 PERIODO DE 10/04/2000 ATE 10/04/2000       PAG.  1
     //
     // DATA             HISTORICO                               CONTRAPARTIDA CHAVE          DEBITO         CREDITO           SALDO

     //strSomaCreditos = nfCur.format(dblSomaCreditos);

     strDiarioNumero = nf.format(intDiarioNumero);
     strDiarioNumero = calamgeral.estofarTexto(strDiarioNumero," ",4,"A" );

     //--------------------
     UPlanoContas planodecontas = new UPlanoContas();
     strDiario      = "        DIARIO No " + strDiarioNumero + "                                         PAG.";
     //strDataInicial = planodecontas.obterDataInicial(conn, "/"); 
     //strAte         = " ATE ";
     //strDataFinal   = planodecontas.obterDataFinal(conn, "/");  
     //strPag         = "    PAG." ;
     strPulaLinha   = "\r\n";  
     strTitulosDeColunas = " NOME DA CONTA    HISTORICO              CLASSIFICACAO CODIGO           GRUPO  CLAVE          DEBITO        CREDITO";

     String strDataHoje = calamgeral.obterDAtaDeHoje("/");

     if(intImprimeDataHoje == 0)
     {
       strMontarCabecalho = strPulaLinha + strPulaLinha + strNomeDaEmpresa 
           + strDiario // + strDataInicial + strAte
           //+ strDataFinal
           + strPag + strPaginaCorrente + strPulaLinha + strPulaLinha
           + strTitulosDeColunas + strPulaLinha + strPulaLinha;

       //strCabecalho1Branco     = " ";
       //strCabecalho2Empresa    = strNomeDaEmpresa + strRazao + strDataInicial 
       //                          + strAte  + strDataFinal + strPag + strPaginaCorrente;
       //strCabecalho3BrancoData = " ";
       //strCabecalho4Titulos    = strTitulosDeColunas;
       //strCabecalho5Branco     = " ";
     }
     else
     {
       strMontarCabecalho = strPulaLinha + strNomeDaEmpresa + strDiario 
           //+ strDataInicial + strAte
           //+ strDataFinal
           + strPag + strPaginaCorrente + strPulaLinha
           + "      (Impresso em " + strDataHoje + ")" + strPulaLinha
           + strTitulosDeColunas + strPulaLinha;// + strPulaLinha;

       //strCabecalho1Branco     = " ";
       //strCabecalho2Empresa    = strNomeDaEmpresa + strRazao 
       //                             + strDataInicial + strAte  + strDataFinal 
       //                             + strPag + strPaginaCorrente;
       //strCabecalho3BrancoData = "      (Impresso em "  + strDataHoje + ")";
       //strCabecalho4Titulos    = strTitulosDeColunas;
       //strCabecalho5Branco     = " ";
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
*/



