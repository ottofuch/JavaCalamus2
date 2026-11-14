package javacalamusteste;

//  ImprimeDiarioGrafica  //02.02.2006
// 

// Decompiled by Jad v1.5.8f. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:     ImprimeDiarioGrafica.java

//package br.com.adilson.util;

//import com.sun.image.codec.jpeg.*;
import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.InetAddress;
import java.net.Socket;
import java.text.*;
import java.util.Date;
import java.sql.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;


/*
.  public   ImprimeDiarioGrafica()
.  public String gerarLinhaDosTotais(int pageSize_width)
.  public String gerarLinhaDosTotaisFinal(int pageSize_width)
.  public void gerarLinhaDaData(int pageSize_width )
.  public int printDiario(
     Connection  con            ,
     String strDataInicial      ,
     String strDataFinal        ,
     int    intDiarioNumero     ,
     int    folhaInicial        ,
     //int    intTipoImpressao  , // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
     int    intMaximoLinhas     ,  
     int    intImprimirDataHoje , // 0 = nao;         1 = sim;
     int    intOrigem           , // 0 = Lancamentos; 1 = LancamAux;
     String strONomeDaImpressora,
     Font   fonte       
     ) 
.   public int linhasDoDiario( 
      Connection con,
      int intPageSize_Width,
      boolean bolUltimoRegistro
      )
.  public int imprimeLinhaDiario(
    String  strTextoAImprimir,
    int     pageSize_width   ,
    boolean bolUltimoRegistro
    ) 
.  public String montarCabecalhoDiario(  
    Connection con            ,
    String strNomeDaImpressora,
    int intDiarioNumero       ,
    int intPagina 
    )
.  public int inserirCabecalhoDiaro(
    String      strCabecalhoDiario,
    int         line,
    int         fontHeight,
    FontMetrics fontMetrics,
    Graphics    graphics  
    )
.   public void ativarConexaoFirebird() 


*/


public class   ImprimeDiarioGrafica
{

    FileOutputStream fout;
    
    Font   fonte; 

    static JFrame      frame  = new JFrame("Imprimir Diario em impressora Gr�fica");

    String  strDataAtual      = "";
    String  strDataAnterior   = "";
    String  strLinhaDaData    = "";
    String  strLinhaDoTotal   = "";
 
    //String strPonto = "A";
    int    intFlag  = 0;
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

    static JTextField  text   = new JTextField(40);
    static JButton     button = new JButton("Print...");
    static File        file;
    static Font        font; 
    static FontMetrics fontMetrics;
    static int         fontHeight;
    static int         fontAscent;

    Connection conn            = null;
    String strConsultaSQL      = "";
    String strLinhaDeFiltragem = "";
    String strNomeDaImpressora = "";
    String strDiarioNumero     = "";
    String strCabecalhoPlanoContas = "";  
    String strCabecalhoDiaro   = "";
    String strUltimoTotal      = "";

    int intMaxLinhas           = 0 ;
    int intPaginaCorrente      = 0 ;
    int intQuantLinhas         = 0 ;
    int intQuantColunas        = 0 ;
    int intDiarioNumero        = 0 ;
    int intCase20              = 0 ;

    double dblSomaDebitos     = 0.0;
    double dblSomaCreditos    = 0.0;
    //boolean bolPrimeiraPagina = true;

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
      String data = "";

  
    //----------------------------------------------------------------
    public   ImprimeDiarioGrafica()
    {
    }

   //---------------------------------------------------

  //------------------------------ main ----------------------------------
  public static void main(String args[])
  {
    //---------------------------------------------------
    final Connection con = null;
    font = new Font("monospaced", Font.PLAIN, 7);
    final int intCriterio = 0;
 
    final ImprimeDiarioGrafica paraGrafica = new ImprimeDiarioGrafica(); 
    font = new Font("monospaced", Font.PLAIN, 7);

    text.setEditable(false);
    frame.getContentPane().add(text, "Center");
    text.setText("Press \"Print\" to print"); 
    frame.getContentPane().add(button, "East");

    button.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
        System.out.println(paraGrafica.printDiario(
           con           , //Connection  con            ,
           "01.08.2000"  , //String strDataInicial      ,
           "05.08.2000"  , //String strDataFinal        ,
           1             , //int    intDiarioNumero     ,
           1             , //int    folhaInicial        ,
           96            , //int    intMaximoLinhas     ,  
           1             , //int intImprimirDataHoje , // 0 = nao;         1 = sim;
           0             , //int intOrigem           , // 0 = Lancamentos; 1 = LancamAux;
           "Diario.txt"  , //strONomeDaImpressora,
           font            //Font   fonte       
           ) ); 
      }
    });

    frame.pack();
    frame.addWindowListener(new WindowAdapter() 
    {
      public void windowClosing(WindowEvent evt) 
      {
        System.exit(0);
      }
    });
    frame.setVisible(true);



        //---------------------------------------------------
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


    } //Fim main
    //-----------------------------------------------------------------------   

  //==============================================================
  public String gerarLinhaDosTotais() //int pageSize_width)
  {
    strSomaDebitos  = "";
    strSomaCreditos = "";
    //strDataAtual    = "";
    strLinhaDaData  = "";
    strLinhaDoTotal = "";
    String strLinhaDataAImprimir = "";
    String strQualquerCoisa = "";

    UCalamGeral  calamgeral      = new UCalamGeral();

    NumberFormat nf    = NumberFormat.getInstance();
    NumberFormat nfCur = NumberFormat.getInstance();
    nfCur.setMinimumFractionDigits(2);

    //----------------------------------------------------
    if(bolPrimeiraPagina == true)
    {
      //---------------------- 07-01-06 ----------- resolveu soma da data iniciada na primeira pagina
      dblSomaDebitos  +=  Double.parseDouble(strvalordebito.trim());
      dblSomaCreditos +=  Double.parseDouble(strvalorcredito.trim());
      //------------------------------------------

      return strQualquerCoisa;
    }

    //==========================================================================
    //...............................................
    if(strDataAtual.trim().equals(strDataAnterior.trim()) == true)
    {
      dblSomaDebitos  +=  Double.parseDouble(strvalordebito.trim());
      dblSomaCreditos +=  Double.parseDouble(strvalorcredito.trim());
    }
    else
    {
      strSomaDebitos  = nfCur.format(dblSomaDebitos);
      strSomaCreditos = nfCur.format(dblSomaCreditos);
      //...........................................................
      //variavel, estofo, tamanho, A ou D
      strSomaDebitos        = calamgeral.estofarTexto(strSomaDebitos," ",16,"A" );
      strSomaCreditos       = calamgeral.estofarTexto(strSomaCreditos," ",16,"A" );

      strLinhaDoTotal = "                                                                    TOTAL =         "
        + strSomaDebitos + strSomaCreditos;

      dblSomaDebitos  = 0.0; 
      dblSomaCreditos = 0.0; 

      dblSomaDebitos  =  Double.parseDouble(strvalordebito.trim());
      dblSomaCreditos =  Double.parseDouble(strvalorcredito.trim());             

      int intErro = 0;
      data        = "";   
      data        = strLinhaDoTotal; 

      if (data.equals("")) 
      {
        data = " ";
      }
      //................................................
      if (data.equals("")) 
      {
        data = " ";
      }
      //.................................................
      salvarLinhas(data);

    } //Fim datas diferentes

    //----------------------------------------------------
    return strQualquerCoisa;
  }
  //==========================================================================
  public String gerarLinhaDosTotaisFinal() //int pageSize_width)
  {
    strSomaDebitos  = "";
    strSomaCreditos = "";
    //strDataAtual    = "";
    strLinhaDaData  = "";
    strLinhaDoTotal = "";
    String strLinhaDataAImprimir = "";
    String strQualquerCoisa = "";

    UCalamGeral  calamgeral      = new UCalamGeral();

    NumberFormat nf    = NumberFormat.getInstance();
    NumberFormat nfCur = NumberFormat.getInstance();
    nfCur.setMinimumFractionDigits(2);

    //==========================================================================
    strSomaDebitos  = nfCur.format(dblSomaDebitos);
    strSomaCreditos = nfCur.format(dblSomaCreditos);
    //...........................................................
    //variavel, estofo, tamanho, A ou D
    strSomaDebitos        = calamgeral.estofarTexto(strSomaDebitos," ",16,"A" );
    strSomaCreditos       = calamgeral.estofarTexto(strSomaCreditos," ",16,"A" );

    strLinhaDoTotal = "                                                                    TOTAL =         "
      + strSomaDebitos + strSomaCreditos;

    dblSomaDebitos  = 0.0; //05,02,2006 //Double.parseDouble(strvalordebito.trim());
    dblSomaCreditos = 0.0; //05,02,2006 //Double.parseDouble(strvalorcredito.trim());             

    int intErro = 0;
    //...........................................................
    data = "";   
    data = strLinhaDoTotal; 

    if (data.equals("")) 
    {
      data = " ";
    }
    //................................................
    if (data.equals("")) 
    {
      data = " ";
    }
    //System.out.println(data);
    salvarLinhas(data);
    //----------------------------------------------------
    return strLinhaDoTotal; //strQualquerCoisa;

  } //Fim gerarLinhaDosTotaisFinal

  //==========================================================================
  // --------------------------------- gerarLinhaDaData -----------
  public void gerarLinhaDaData() //int pageSize_width )
  {  
    int    intErro         = 0;

    strLinhaDaData  = "";
    strLinhaDoTotal = "";
    String strLinhaDataAImprimir = "";

    UCalamGeral  calamgeral      = new UCalamGeral();

    NumberFormat nf    = NumberFormat.getInstance();
    NumberFormat nfCur = NumberFormat.getInstance();
    nfCur.setMinimumFractionDigits(2);

    //--------------- gravar Linha da Data---------------------
    //                                                               01/10/2000 ****************************************
    strDataAtual = calamgeral.converterDataJavaParaDDMMAAAA(strdatalancam.trim(), "/");
    strLinhaDaData = "                                                               "
    + strDataAtual
    + "****************************************"; // + strPonto;
    //----------------------------------------------------
    data = "";   
    data = strLinhaDaData; 
    if (data.equals("")) 
    {
      data = " ";
    }
    //................................................
    if (data.equals("")) 
    {
      data = " ";
    }
    //.................................................
    salvarLinhas(data);
    //----------------------------------------------------
  } //Fim gerarLinhaDaData
  //-------------------------------------------------------------------

  //==============================================================

  //......................... Gr�fica .......................
  public int printDiario(
     Connection  con            ,
     String strDataInicial      ,
     String strDataFinal        ,
     int    intDiarioNum        ,
     int    folhaInicial        ,
     //int    intTipoImpressao  , // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
     int    intMaximoLinhas     ,  
     int    intImprimirDataHoje , // 0 = nao;         1 = sim;
     int    intOrigem           , // 0 = Lancamentos; 1 = LancamAux;
     String strONomeDaImpressora,
     Font   fonte       
     ) 
  {

     //fonte = font; 

     intDataHojeImprimir      = intImprimirDataHoje;

     font = new Font("monospaced", Font.PLAIN, 7);

    int intErro              = 0;
  
    intDiarioNumero         = intDiarioNum;      
    //strDiarioNumero       = strDiarioNumero;
    strCabecalhoPlanoContas = "";  
    UCalamGeral  calamgeral = new UCalamGeral();

    intPagina = folhaInicial;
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
    //----------------------------------------------------
    ULancamentos lancamentos = new ULancamentos();
    if(lancamentos.contarLinhasTabelaLancamentos(conn) < 1)
    {
      //"408 A tabela de Lancamentos est� vazia"
      intErro = 408;
      return intErro;
    }
    //----------------------------------------------------


    //-------------------Criar arquivo texto vazio ---------------------
    try
    {
      fout = new FileOutputStream("DiarioGfx.txt", false);
    }
    catch(FileNotFoundException e)
    {
      //"221 Erro ao abrir arquivo de saida DiarioGfx.txt"  
      intErro = 221;
      return(intErro);
    }
    try
    {
      fout.close();
    }
    catch(Exception e)
    {
      System.out.println("erro ao fechar arquivo DiarioGfx.txt");
    }
    //---------------------- Abrir arquivo de saida ---------------------     
    try
    {
      fout = new FileOutputStream("DiarioGfx.txt", true);
    }
    catch(FileNotFoundException e)
    {
      //"221 Erro ao abrir arquivo de saida DiarioGfx.txt"  
      intErro = 221;
      return(intErro);
    }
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

    UCalamGeral calamGeral = new UCalamGeral();

    strNomeDaImpressora = strONomeDaImpressora.trim();  //"Diario.txt";

    try  //try rs
    {
      Statement stm = conn.createStatement();
      ResultSet rs = stm.executeQuery(strConsultaSQL); //strLinhaDeFiltragem);

      String  strLinhaDaData    = "";
      String  strLinhaDoTotal   = "";
      bolPrimeiraPagina = true;


        //---------------------------- rotina principal --------------------- 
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

          strDataAnterior = strDataAtual;
          strDataAtual    = calamgeral.converterDataJavaParaDDMMAAAA(strdatalancam.trim(), "/");


          linhasDoDiario(conn); //, intPageSize_Width, false); 
          //...............................................

       } //Fim while rs.next()

//..........................................................................
//System.out.println(
//    "clave:               " + strclave               + "\n" +
//    "datalancam:          " + strdatalancam          + "\n" +
//    "debitoreduzido:      " + strdebitoreduzido      + "\n" +
//    "debitolongo:         " + strdebitolongo         + "\n" +
//    "creditoreduzido:     " + strcreditoreduzido     + "\n" +
//    "creditolongo:        " + strcreditolongo        + "\n" +
//    "valordebito:         " + strvalordebito         + "\n" +
//    "valorcredito:        " + strvalorcredito        + "\n" +
//    "codigohistorico:     " + strcodigohistorico     + "\n" +
//    "complemento:         " + strcomplemento.trim()  + "\n" +
//    "naoprimeiraformula:  " + strnaoprimeiraformula  + "\n" +
//    "NomeContaDebito:     " + strNomeContaDebito     + "\n" +
//    "NomeContaCredito:    " + strNomeContaCredito    + "\n" +
//    "textocodigohistorio: " + strtextocodigohistorio + "\n" +
//    "DataAtual:           " + strDataAtual           + "\n" +          
//    "DataAnterior:        " + strDataAnterior        + "\n"
//    );
//..........................................................................

      gerarLinhaDosTotaisFinal(); //intPageSize_Width);
      //------------------------------------------------------------
    } //Fim try rs
    catch(SQLException e)
    {
      System.out.println("SQL Exception... Erro dos Bravos no ImprimeMatricial");
      e.printStackTrace();
    }
    catch (Exception e) 
    {
      System.err.println(e);
      e.printStackTrace();
      intErro = 2000;
      return intErro;             
    }
    //---------------------------------------------------------------

    imprimeLinhaDiario(conn);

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

    System.out.println(" = = = F I M = = =");
    return intErro;

  } //Fim printDiario

   //===================== Linhas do Diario ==============================
   public int linhasDoDiario( 
      Connection con //,
      )
   {
     //System.out.println("<1>");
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
    //--------------- gravar Linha da Data---------------------
     //strDataAnterior = 
     if(bolCabecalho == false)
     {
     }

     //........... Primeiro cabecalho ................................

     if(bolPrimeiraPagina == true) //bolCabecalho == true)
     {
       //       strCabecalhoDiaro = montarCabecalhoDiario(  
       //               conn               ,
       //               strNomeDaImpressora,
       //               intDiarioNumero    ,
       //               intPagina 
       //               );
       //        line = inserirCabecalhoDiaro(
       //                strCabecalhoDiaro,
       //                line,
       //                fontHeight,
       //                fontMetrics,
       //                graphics  
       //        );
       //--------------- gravar So Data da Linha da Data---------------------
       gerarLinhaDaData(); //intPageSize_Width);
     } 

     //............... totais e data ............................

     gerarLinhaDosTotais(); //intPageSize_Width);

     if(strDataAtual.trim().equals(strDataAnterior.trim()) == true)
     {
     }
     else
     {
       if(bolPrimeiraPagina == true)
       {
         bolPrimeiraPagina = false;
       }
       else
       {
          gerarLinhaDaData(); //intPageSize_Width);
       }
     }
     //---------------------------------------------------------- 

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

     //if(bolUltimoRegistro == true)
     //{
     //  gerarLinhaDosTotaisFinal(intPageSize_Width);
     //  //System.out.println("<bolUltimoRegistro == true> contadorGlobalDeLinhas: " + contadorGlobalDeLinhas);
     //}

     switch(intStatusPartida)
     {
       case 1: // 0 1  Partida Multipla, lado credito

         strLinhaDiario = 
           "a " + calamgeral.estofarTexto(strNomeContaCredito.trim()," ",40,"D" ) + " " 
            + calamgeral.estofarTexto(strcreditolongo.trim()," ",12,"D" )         + " "
            + calamgeral.estofarTexto(strcreditoreduzido.trim()," ",5,"A" )       + " ";     
            //................................................
            //imprimeLinhaDiario(strLinhaDiario, intPageSize_Width, bolUltimoRegistro); contadorGlobalDeLinhas += 1;
            salvarLinhas(strLinhaDiario);             
            intQuantLinhas += 1; 
            //................................................
            if(strHistoricoCompleto2.trim().equals(""))
            {
              strHistoricoCredito1 
              += calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" )       + "|"
              +  calamgeral.estofarTexto(strclave.trim()," ",5,"A" )                    + "|"
              +  "              " //+ strvalordebito            + " "
              +  calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalorcredito.trim()))," ",16,"A" ) + " ";
              //................................................
              //imprimeLinhaDiario(strHistoricoCredito1, intPageSize_Width, bolUltimoRegistro);  contadorGlobalDeLinhas += 1;
              salvarLinhas(strHistoricoCredito1);
              intQuantLinhas += 1; 
              //................................................
            }
            else
            {
              //imprimeLinhaDiario(strHistoricoCredito1, intPageSize_Width, bolUltimoRegistro);  contadorGlobalDeLinhas += 1;
              salvarLinhas(strHistoricoCredito1);
              intQuantLinhas += 1; 
              //................................................
              strHistoricoCredito2 
              += calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" )       + "|"
              +  calamgeral.estofarTexto(strclave.trim()," ",5,"A" )                    + "|"
              +  "              " //+ strvalordebito            + " "
              +  calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalorcredito.trim()))," ",16,"A" ) + " ";
              //................................................
              //imprimeLinhaDiario(strHistoricoCredito2, intPageSize_Width, bolUltimoRegistro);  contadorGlobalDeLinhas += 1;
              salvarLinhas(strHistoricoCredito2);
              intQuantLinhas += 1; 
              //................................................

            }
            break;
      case 10: // 1 0  Partida Multipla, lado d�bito
           strLinhaDiario += 
           calamgeral.estofarTexto(strNomeContaDebito.trim()," ",40,"D" )   + "   " //strNomeContaDebito.trim()    + " " 
           + calamgeral.estofarTexto(strdebitolongo.trim()," ",12,"D" )       + " "
           + calamgeral.estofarTexto(strdebitoreduzido.trim()," ",5,"A" )     + " ";
           //................................................
           //imprimeLinhaDiario(strLinhaDiario, intPageSize_Width, bolUltimoRegistro); contadorGlobalDeLinhas += 1;
           salvarLinhas(strLinhaDiario);
           intQuantLinhas += 1; 
           //................................................
           if(strHistoricoCompleto2.trim().equals(""))
           {
              strHistoricoDebito1 
              += calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" ) + "|"
              + calamgeral.estofarTexto(strclave.trim()," ",5,"A" )              + "|"
              + calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalordebito.trim()))," ",16,"A" )  + " "
              + "              "; //+ strvalorcredito      + " ";
              //................................................
              //imprimeLinhaDiario(strHistoricoDebito1, intPageSize_Width, bolUltimoRegistro); contadorGlobalDeLinhas += 1;
              salvarLinhas(strHistoricoDebito1);
              intQuantLinhas += 1; 
              //................................................
            }
            else // historico em duas linhas
            {
              //System.out.println("<10> " + strHistoricoDebito1);
              //imprimeLinhaDiario(strHistoricoDebito1, intPageSize_Width, bolUltimoRegistro); contadorGlobalDeLinhas += 1;
              salvarLinhas(strHistoricoDebito1);
              intQuantLinhas += 1; 
              //................................................
              strHistoricoDebito2 
              += calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" ) + "|"
              + calamgeral.estofarTexto(strclave.trim()," ",5,"A" )              + "|"
              + calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalordebito.trim()))," ",16,"A" )  + " "
              + "              "; //+ strvalorcredito      + " ";
              //................................................
              //imprimeLinhaDiario(strHistoricoDebito2, intPageSize_Width, bolUltimoRegistro);  contadorGlobalDeLinhas += 1;
              salvarLinhas(strHistoricoDebito2);
              intQuantLinhas += 1; 
              //................................................
            }
            break;

      //===========================================================================
      case 11: //partida simples
            strLinhaDiario = //debito
            calamgeral.estofarTexto(strNomeContaDebito.trim()," ",40,"D" )   + "   " //strNomeContaDebito.trim()    + " " 
            + calamgeral.estofarTexto(strdebitolongo.trim()," ",12,"D" )       + " "
            + calamgeral.estofarTexto(strdebitoreduzido.trim()," ",5,"A" )     + " ";
            //................................................
            //imprimeLinhaDiario(strLinhaDiario, intPageSize_Width, bolUltimoRegistro); contadorGlobalDeLinhas += 1;
            salvarLinhas(strLinhaDiario);
            intQuantLinhas += 1; 
            //................................................ 
            if(strHistoricoCompleto2.trim().equals(""))
            {
               strHistoricoDebito1 //debito
               += calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" ) + "|"
               + calamgeral.estofarTexto(strclave.trim()," ",5,"A" )              + "|"
               + calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalordebito.trim()))," ",16,"A" )  + " "
               + "              "; //+ strvalorcredito      + " "
               //................................................
               //imprimeLinhaDiario(strHistoricoDebito1, intPageSize_Width, bolUltimoRegistro);  contadorGlobalDeLinhas += 1;
               salvarLinhas(strHistoricoDebito1);
               intQuantLinhas += 1; 
               //................................................
            }
            else // Historico em 2 linhas
            {
               //................................................
               //imprimeLinhaDiario(strHistoricoDebito1, intPageSize_Width, bolUltimoRegistro);  contadorGlobalDeLinhas += 1;
               salvarLinhas(strHistoricoDebito1);
               intQuantLinhas += 1; 
               //................................................           
               strHistoricoDebito2 
               += calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" ) + "|"
               + calamgeral.estofarTexto(strclave.trim()," ",5,"A" )              + "|"
               + calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalordebito.trim()))," ",16,"A" )  + " "
               + "              "; //+ strvalorcredito      + " "
               //................................................
               //imprimeLinhaDiario(strHistoricoDebito2, intPageSize_Width, bolUltimoRegistro); contadorGlobalDeLinhas += 1;
               salvarLinhas(strHistoricoDebito2);
               intQuantLinhas += 1; 
               //................................................
            }
            strLinhaDiario =  //credito
            "a " + calamgeral.estofarTexto(strNomeContaCredito.trim()," ",40,"D" ) + " " 
            + calamgeral.estofarTexto(strcreditolongo.trim()," ",12,"D" )            + " "
            + calamgeral.estofarTexto(strcreditoreduzido.trim()," ",5,"A" )          + " ";
            //................................................
            //imprimeLinhaDiario(strLinhaDiario, intPageSize_Width, bolUltimoRegistro);  contadorGlobalDeLinhas += 1;
            salvarLinhas(strLinhaDiario);
            intQuantLinhas += 1; 
            //................................................
            if(strHistoricoCompleto2.trim().equals(""))
            {
               strHistoricoCredito1 //"              " 
               += calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" )       + "|"
               + calamgeral.estofarTexto(strclave.trim()," ",5,"A" )                    + "|"
               + "              " //+ strvalordebito            + " "
               + calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalorcredito.trim()))," ",16,"A" ) + " ";
               //................................................
               //imprimeLinhaDiario(strHistoricoCredito1, intPageSize_Width, bolUltimoRegistro);
               salvarLinhas(strHistoricoCredito1);
               intQuantLinhas += 1; 
               //................................................
            }
            else  //duas linhas
            {
               //imprimeLinhaDiario(strHistoricoCredito1, intPageSize_Width, bolUltimoRegistro);
               salvarLinhas(strHistoricoCredito1);
               intQuantLinhas += 1; 
               //..............................................
               strHistoricoCredito2 
               += calamgeral.estofarTexto(strnaoprimeiraformula.trim()," ",15,"A" )       + "|"
               + calamgeral.estofarTexto(strclave.trim()," ",5,"A" )                    + "|"
               + "              " //+ strvalordebito            + " "
               + calamgeral.estofarTexto(nfCur.format(Double.parseDouble(strvalorcredito.trim()))," ",16,"A" ) + " ";
               //................................................
               //imprimeLinhaDiario(strHistoricoCredito2, intPageSize_Width, bolUltimoRegistro); 
               salvarLinhas(strHistoricoCredito2);
               intQuantLinhas += 1; 
               //................................................
            }
            break;  
      case 0:
        default:
           intErro = 1999; 
           return intErro;      

    } //Fim switch intStatusPartida

    return intErro;

  } //Fim linhasDoDiario
  //====================================================================================
  //============================ NOVO ==================================================

  public int imprimeLinhaDiario(
    Connection con //,
    //int pageSize_width   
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

      file = new File("DiarioGfx.txt");

      BufferedReader bufferedReader = new BufferedReader(new FileReader(file));

      System.out.println("pageSize.height: " + pageSize.height);
      System.out.println("fontHeight     : " + fontHeight);
      System.out.println("maxLine        : " + maxLine);
      System.out.println("line           : " + line);
      System.out.println("contadorGlobalDeLinhas: " + contadorGlobalDeLinhas);
      //-------------- cabecalho pela primeira vez ---------------------
      //int intPagina = 0;

      text.setText("Printing started");
      //........... Primeiro cabecalho ................................
      strCabecalhoDiaro = montarCabecalhoDiario(  
            conn               ,
            strNomeDaImpressora,
            intDiarioNumero    ,
            intPagina 
            );
      line = inserirCabecalhoDiaro(
            strCabecalhoDiaro,
            line,
            fontHeight,
            fontMetrics,
            graphics  
            );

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
          //System.out.println("Mudou pagina para " + intPagina + " line: " + line + " maxLine: " + maxLine + " GlobalLinhas: " +  contadorGlobalDeLinhas);
    //fonte = new Font("monospaced", Font.PLAIN, 7);
    //System.out.println("Fonte: " + fonte.toString());
          //------------------------------------------------------------
          graphics.dispose();                        // Flush page
          graphics = printJob.getGraphics();         // Access to printer
          graphics.translate(leftMargin, topMargin); // Skip margins
          graphics.clipRect(0, 0, pageSize.width, pageSize.height);  //pageSize.width, pageSize.height);
          graphics.setFont(font);
          line = fontAscent;   contadorGlobalDeLinhas = 0;
          column = 0;
          //------------------------------------------------------------
          strCabecalhoDiaro = montarCabecalhoDiario(  
                 conn               ,
                 strNomeDaImpressora,
                 intDiarioNumero    ,
                 intPagina 
                 );
          line = inserirCabecalhoDiaro(
                  strCabecalhoDiaro,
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
      graphics.dispose();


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


  } //Fim imprimeLinhaDiario
  //=============================== FIM NOVO =============================================

  //--------------------------------------------------------------
    public String montarCabecalhoDiario(  
       Connection con            ,
       String strNomeDaImpressora,
       int intDiarioNumero       ,
       int intPagina 
       )
   {

     String strCabecalhoMontado = "";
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
     String strErro             = "";

     UParamFix    paramfix      = new UParamFix();
     UCalamGeral  calamgeral    = new UCalamGeral();

     //..............................................
     if(paramfix.contarLinhasTabelaParamFix(conn) < 1)
     {
       //"60. A Tabela ParametrosFixos est� vazia"
       strErro = "-60";
       return strErro;
     }
     //..............................................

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
        return strErro;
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


//1
//2
//3     Viacao Vera Cruz S.A.                            DIARIO No    7                                         PAG.00002
//4           (Impresso em 05/05/2005)
//5      NOME DA CONTA    HISTORICO              CLASSIFICACAO CODIGO           GRUPO  CLAVE          DEBITO        CREDITO
//6
//
     strHistorico = " DIARIO No" + strDiarioNumero + "                                         PAG.";

  
     //strPulaLinha   = "\r\n";   //#13#10;
     strPulaLinha   =  "^";
     strmontarCabecalhoDiario = strNomeDaEmpresa  
           + strHistorico + strPaginaCorrente;
     
     //String strDataHoje = " ";
     //-------------------------------------------
     String strDataHoje = " ";
     if(intDataHojeImprimir > 0)
     {
       strDataHoje = calamgeral.obterDataDeHojeJava();
       strDataHoje = "Impresso em " + calamgeral.converterDataJavaParaDDMMAAAA(strDataHoje, "/");
     }
     //-------------------------------------------



     String strMontarTitulos = " NOME DA CONTA    HISTORICO              CLASSIFICACAO CODIGO           GRUPO  CLAVE          DEBITO        CREDITO";

     strCabecalhoMontado = strPulaLinha 
      + strPulaLinha
      + strmontarCabecalhoDiario
      + strPulaLinha
      + strDataHoje
      + strPulaLinha
      + strMontarTitulos
      + strPulaLinha;

      //System.out.println(strCabecalhoMontado);

     return strCabecalhoMontado;

  } //Fim montarCabecalhoDiario 
  //--------------------------------------------------------------

  //--------------------------------------------------------------
  public int inserirCabecalhoDiaro(
    String      strCabecalhoDiario,
    int         line       ,
    int         fontHeight ,
    FontMetrics fontMetrics,
    Graphics    graphics     
    )
  {
    int    column   = 0; 
    int    intLen   = strCabecalhoDiario.length();
    String strCarac = "";
    int    intI;      
       
    for(intI = 0; intI < intLen; intI++)
    {
       strCarac = strCabecalhoDiario.substring(intI,intI + 1);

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
    //System.out.println();
    return line;
  }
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