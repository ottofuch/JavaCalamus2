package javacalamusteste;

//URelHist 29.09.2005 


import java.text.*;
import java.util.*;
import java.util.Date;

import java.io.*;
import java.sql.*;

import java.awt.*;
import java.awt.event.*;


/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) </p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0

  Classe URelHist 

  main  (this)  
    |
    + chama processarImpressaoHistoricos (this)
        |
        +---Chama ativarConexaoFirebird  (this)
        |
        +---chama montarCabecalhoHistoricos (this)
        |
        +---chama HardCopyWrite (outra classe)

  usam UCalamGeral, UParamFix

  public void ativarConexaoFirebird()
  public int processarImpressaoHistorico(
    Connection con       ,
    int intTipoImpressora,
    int intMaxLinhas     ,
    int intCriterio      )
  public String montarCabecalhoHistorico(
       Connection con,
       int intPaginaCorrente
       )
  public String montarCabecalhoHistorico(
       Connection con
       )

  //..........................................
  out = new HardcopyWriter(
         f,                      // frame 
         "ImpressoraMatricial",  //strNomeArquivo.trim(),  // jobname
         8 , //10,               // font size 
         .5,                     // left margin 
         .5,                     // right margin 
         .4, //.5,               // top margin
         .4, //.5,               // botton margin
         0 , //1 ,               // Pagina inicial
         strCabecalhoHistorico                
         );


  //..........................................
*/

public class URelHist
{
   static String etiqueta = "URelHist.java 29.09.2005";
   Connection conn = null;

   String strConsultaSQL = "";
   String strNomeArquivo = "RelHist.txt";

   public URelHist()
   {

   }

   //======================================================================


   public int processarImpressaoHistorico(
      Connection con       ,
      int intTipoImpressora,
      int intMaxLinhas     ,
      int intCriterio      )
   { 

    //System.out.println("Tipo de Impressora: " + intTipoImpressora);

    int intErro = 0;    

    int    intPaginaCorrente   = 0 ;
    String strPaginaCorrente   = "";
    int intLinhaInicial        = 0 ;
    String strMaxLinhas        = "";
    String  strDataInicial     = "";
    String  strDataFinal       = "";
    String strLinhaDeFiltragem = "";   

    UParamFix    paramfix      = new UParamFix();
    UCalamGeral  calamgeral    = new UCalamGeral();
    UHistoricos  historicos    = new UHistoricos();
    String       strCabecalhoHistorico = "";

    //.......................................................
    int    intI                   = 0 ;
    int    intContagemDeLinhas    = 0 ;
    int    intContagemDeRegistros = 0 ;
    String strLinha               = "";

    String ansBarraVertical   = ""; //1
    String ansFimDeLinha      = "";
    String ansUmEspaco        = "";

    int    intLenAnsLinha     = 0 ;
    String strEnchimento      = "";

    boolean bolPrimeiraPagina = true;

    int     intLinhaAtual     = 0 ;

    FileOutputStream fout;
    int    intCaractereExportar = 0;
    int    intStatusLinha       = 0;

    intLinhaAtual  = intLinhaInicial ;

    //.......................................................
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
    //-------------------Criar arquivo texto vazio ---------------------
    if(intTipoImpressora == 1)
    {
      try
      {
        fout = new FileOutputStream("RelHist.txt", false);
      }
      catch(FileNotFoundException e)
      {
        //"221 Erro ao abrir arquivo de saida RelHist.txt"  
        intErro = 221;
        return(intErro);
      }
      try
      {
        fout.close();
      }
      catch(Exception e)
      {
        System.out.println("erro ao fechar arquivo RelHist.txt");
      }
    }
    //--------------------- preparar Impressora Matricial --------------
    if(intTipoImpressora == 1)
    {
       //???
    }
    //---------------------- Abrir arquivo de saida ---------------------     
    try
    {
      fout = new FileOutputStream("RelHist.txt", true);
    }
    catch(FileNotFoundException e)
    {
      //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
      intErro = 221;
      return(intErro);
    }
    //--------------------------------------------------------------------

    String strCodigoHistorico = "";
    String strTextoHistorico  = "";

    try  //try de fora
    {
      Statement stm = conn.createStatement();
      ResultSet rs = stm.executeQuery(strLinhaDeFiltragem);
      //....................................................
      strCabecalhoHistorico = montarCabecalhoHistorico(conn);

       //....................................................
       while (rs.next()) 
       {
          strCodigoHistorico       = rs.getString("CODIGOHISTORICO");
          strTextoHistorico        = rs.getString("TEXTOHISTORICO");

          //-------------- gravar cabecalhoBalanco --------------------------------------
          intLinhaAtual += 1;
          if(intLinhaAtual > intMaxLinhas ||  bolPrimeiraPagina == true)
          {
            strCabecalhoHistorico = montarCabecalhoHistorico(
               conn,
               intPaginaCorrente);

            intLinhaAtual   = 6; //4;
            intPaginaCorrente += 1;
            bolPrimeiraPagina = false;

            try
            {
                for(int intK = 0; intK < strCabecalhoHistorico.length(); intK++)
                {
                  intCaractereExportar = strCabecalhoHistorico.charAt(intK); //, intK+1) ;
                  fout.write(intCaractereExportar);
                }
            }
            catch(IOException e)
            {
                 System.out.println("Erro de Arquivo de Saida");
            }

         } // Fim if Cabecalho
         //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
         strCodigoHistorico = strCodigoHistorico.trim();
         strTextoHistorico  = strTextoHistorico.trim();
         //............................     
         strCodigoHistorico = calamgeral.estofarTexto(strCodigoHistorico,
                              " ", //String strEstofo,
                              6,   //int    intTamanhoMaximo,
                              "A"  //String strLado A ou a = Antes; D ou d = Depois
                              );
         //............................
         strLinha = strCodigoHistorico + "  "  + strTextoHistorico; // + "\r\n";
         //===============================================================================
         //-------------- gravar linha --------------------------------------
         try
         {
            for(int intK = 0; intK < strLinha.length(); intK++)
            {
              intCaractereExportar = strLinha.charAt(intK); //, intK+1) ;
              fout.write(intCaractereExportar);
            }
            fout.write('\r'); //0x0D);
            fout.write('\n'); //0x0A);
         }
         catch(IOException e)
         {
            System.out.println("Erro de Arquivo de Saida");
         }
         //===========================================================================
      } //Fim while rs.next()

    } //Fim try //try de fora
    catch(SQLException e)
    {
      System.out.println("SQL Exception... Erro dos Bravos no URelHist");
      e.printStackTrace();
    }
    catch (Exception e) 
    {
      System.err.println(e);
      intErro = 2000;
      //System.out.println("Apos 3 - intErro " + intErro);
      return intErro;             
    }
    //---------------------------------------------------------------
    //System.out.println("Ponto 4");
    try
    {
      fout.close();
    }
    catch(Exception e)
    {
      System.out.println("erro ao fechar arquivo PlanCont.txt");
    }
    //--------------------------------------------------------------
    //System.out.println("Fim intErro " + intErro);
    return intErro;

  } //Fim processarImpressaoHistorico

  //================================================================


  //----------------------------------------------------------------
  public String montarCabecalhoHistorico(
       Connection con,
       int intPaginaCorrente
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
        strMontarCabecalhoHistorico = "-801"; //'Erro 801: A p�gina tem mais do que 5 d�gitos';
        return strMontarCabecalhoHistorico;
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
       //............................

     }
     //--------------------------------

     //--------------------
     strHistorico   = " TABELA DE HISTORICOS                           PAG."; 
     strPulaLinha   = "\r\n";   //#13#10;

       strMontarCabecalhoHistorico = strPulaLinha + strNomeDaEmpresa 
           + strHistorico + strPaginaCorrente
           + strPulaLinha + strPulaLinha;

     return strMontarCabecalhoHistorico;

  } //Fim montarCabecalhoHistorico
  //--------------------------------------------------------------
  public String montarCabecalhoHistorico(
       Connection con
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

     //--------------------
     strHistorico   = " TABELA DE HISTORICOS                   PAG."; 

     strMontarCabecalhoHistorico = strNomeDaEmpresa 
           + strHistorico ;

     return strMontarCabecalhoHistorico;

  } //Fim montarCabecalhoHistorico_matricial
  //--------------------------------------------------------------

   //===================================================================================


   //===================================================================================
   public static void main(String[] args)
   {
     String strMensagemDeErro = "";
     int intResultado      = 0;
     int intImpressoraTipo = 0;
     int intErro           = 0;

     Connection conn = null;
     String strData = "";

     UCalamGeral  calamgeral    = new UCalamGeral();
     URelHist relhist = new URelHist();
     UHistoricos historicos = new UHistoricos();

    //.......................................................
    intErro = relhist.processarImpressaoHistorico(
        conn, //Connection
        2   , //int intTipoImpressora
        60  , //intMaxLinhas
        0     //int intCriterio 
        );

    //.......................................................
    //if(historicos.contarLinhasTabelaHistoricos(conn) < 1)
    //{
    //  //"103 A tabela de Historicos esta vazia"
    //  intErro = 103;
    //}

    if(intErro > 0)
    {
      System.out.println(calamgeral.textoDeErro(intErro));
    }

    //-----------------------------------------
    //if(args.length == 0 ) // > 0) //== 1)
    //{
    //  System.out.println("\nAutor     : Otto Fuchshuber\nAplicativo: JavaCalamus\nClasse    : " + etiqueta);
    //  return;
    //}
    //-----------------------------------------
    //if(args.length  > 1) 
    //{
    //  System.out.println("Apenas um numero pode ser digitado");
    //  return;
    //}
    //-----------------------------------------
 
    //if(args.length == 1)
    //{
    //  //-------------------------------------------------
    //  if(calamgeral.verSeStringSoTemNumeros(args[0]) == false)
    //  {
    //     System.out.println("O numero digitado tem que ser um numero inteiro");
    //     return;
    //  }
    //  //-------------------------------------------------
    //  //System.out.println("Opcao de Impressora: " + args[0]);
    //  intImpressoraTipo = Integer.parseInt(args[0]);
    //  if(intImpressoraTipo == 1 ||
    //     intImpressoraTipo == 2 ||  
    //     intImpressoraTipo == 3)
    //  {
    //     switch(intImpressoraTipo)
    //     {
    //        case 1: 
    //           System.out.println("Opcao de Impressora: " + intImpressoraTipo + " - gravar em arquivo texto");
    //           break;
    //        case 2:
//               System.out.println("Opcao de Impressora: " + intImpressoraTipo + " - Impressora Matricial");
//               break;
    //        case 3:
    //           System.out.println("Opcao de Impressora: " + intImpressoraTipo + " - Impressora Grafica");
    //           break;
    //     }
    //  }
    //  else
    //  {
    //    System.out.println("Opcao de Impressora: Apenas 1, 2 ou 3"); 
    //    return;
    //  }
    //}
    //-----------------------------------------
    //try
    //{
    //   System.out.println(relhist.processarImpressaoHistorico(
    //    conn,   //Connection
    //    2   ,   //int intTipoImpressora
    //    60  ,   //intMaxLinhas
    //    0  ) ); //int intCriterio
    //}
    //catch(Exception ex)
    //{
    //  ex.printStackTrace();
    //}


   }  //Fim main

   //=========================================================

   public void ativarConexaoFirebird() 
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


   //===================================================================================

} //Fim class




