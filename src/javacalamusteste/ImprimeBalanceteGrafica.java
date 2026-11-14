package javacalamusteste;

//  ImprimeBalanceteGrafica  //16.01.2006
// 

// Decompiled by Jad v1.5.8f. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:     ImprimeBalanceteGrafica.java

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
.  public   ImprimeBalanceteGrafica()
.  public String gerarLinhaDosTotais(int pageSize_width)
.  public String gerarLinhaDosTotaisFinal(int pageSize_width)
.  public void gerarLinhaDaData(int pageSize_width )
.  public int printBalancete(
     Connection  con            ,
     String strDataInicial      ,
     String strDataFinal        ,
     int    intBalanceteNumero     ,
     int    folhaInicial        ,
     //int    intTipoImpressao  , // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
     int    intMaximoLinhas     ,  
     int    intImprimirDataHoje , // 0 = nao;         1 = sim;
     int    intOrigem           , // 0 = Lancamentos; 1 = LancamAux;
     String strONomeDaImpressora,
     Font   fonte       
     ) 
.   public int linhasDoBalancete( 
      Connection con,
      int intPageSize_Width,
      boolean bolUltimoRegistro
      )
.  public int imprimeLinhaBalancete(
    String  strTextoAImprimir,
    int     pageSize_width   ,
    boolean bolUltimoRegistro
    ) 
.  public String montarCabecalhoBalancete(  
    Connection con            ,
    String strNomeDaImpressora,
    int intBalanceteNumero       ,
    int intPagina 
    )
.  public int inserirCabecalhoDiaro(
    String      strCabecalhoBalancete,
    int         line,
    int         fontHeight,
    FontMetrics fontMetrics,
    Graphics    graphics  
    )
.   public void ativarConexaoFirebird() 


*/


public class   ImprimeBalanceteGrafica
{

    FileOutputStream fout;
    
    Font   fonte; 

    static JFrame      frame  = new JFrame("Imprimir Balancete em impressora Gr�fica");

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
    String strBalanceteNumero     = "";
    String strCabecalhoPlanoContas = "";  
    String strCabecalhoDiaro   = "";
    String strUltimoTotal      = "";

    int intMaxLinhas           = 0 ;
    int intPaginaCorrente      = 0 ;
    int intQuantLinhas         = 0 ;
    int intQuantColunas        = 0 ;
    int intBalanceteNumero        = 0 ;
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

 //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++

   static String etiqueta = "PrinterParaArquivoBalancete.java 01-12-2005";
   //Connection conn = null;

   //private String strConsultaSQL      = "";
   //private String strLinhaDeFiltragem = "";
   //private String strNomeDaImpressora = "";

//   private String page[][];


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
   //private String strCabecalho       = "";

   //private int    intMaxLinhas       = 0;
   private int    intLinhaAtual      = 0;
   private int    intPaginaAtual     = 1;
   private int    intILinhas         = 1; // 
   //private int    intQuantLinhas     = 0; //
   //private int    intQuantColunas    = 0; //
   private int    intDataHojeImprime = 0; // 
   private int    intTipoImpressora  = 0; // 

   //private int    intPaginaCorrente  = 0;




//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++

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
      String strLinhaBalancete         = "";
      String strSomaDebitos         = "";
      String strSomaCreditos        = "";
      int    intStatusPartida       = 0;
      //----------------------------------------------------------
      String data = "";

  
    //----------------------------------------------------------------
    public   ImprimeBalanceteGrafica()
    {
    }

  //------------------------------ main ----------------------------------
  public static void main(String args[])
  {
    //---------------------------------------------------
    final Connection con = null;
    font = new Font("monospaced", Font.PLAIN, 7);
    final int intCriterio = 0;
 
    final ImprimeBalanceteGrafica paraGrafica = new ImprimeBalanceteGrafica(); 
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
        paraGrafica.printBalancete(
                  con, //           Connection con        ,
                  0  , //          int intValoresNules   ,
//                  3  , //         int intTipoImpressora , // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
                  96 , //           int intMaxLinhas      ,
                  1  , //           int intPaginaInicial  ,
                  1  , //           int intImprimeDataHoje,
                  1  , //           int intLinhaInicial   ,
//                  "01.08.2000", //           String strDataInicial ,
//                  "31.08.2000", //           String strDataFinal   , 
                  "select * from planodecontas order by codigodeclassificacao" //, //           String strLinhaDeFiltragemSQL,
//                  96 , //           int    intQuantLinhas ,
//                  132, //           int    intQuantColunas,
//                  " "  //         String strNomeDaImpressora //= "balncete.txt"                         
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

  } //Fim main
  //-----------------------------------------------------------------------   
//    //--------------------------------------------------------
//    public void limparPage(int intQuantLinhas, int intQuantColunas)
//    {
//      int intLinhas ;
//      int intColunas;
//
//      for(intLinhas = 0; intLinhas < intQuantLinhas; intLinhas++)
//      {    
//         for(intColunas = 0; intColunas < intQuantColunas ; intColunas++)
//         {
//            page[intLinhas][intColunas] = "";
//         }
//      }
//    }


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
/*
  //==============================================================
  public String gerarLinhaDosTotais()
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

      dblSomaDebitos  = 0.0; //07.02.2006
      dblSomaCreditos = 0.0; //07.02.2006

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
//      salvarLinhas(data);

    } //Fim datas diferentes

    //----------------------------------------------------
    return strQualquerCoisa;
  }
*/
  //==========================================================================
/*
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
//    salvarLinhas(data);
    //----------------------------------------------------
    return strLinhaDoTotal; //strQualquerCoisa;

  } //Fim gerarLinhaDosTotaisFinal
*/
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
//    salvarLinhas(data);
    //----------------------------------------------------
  } //Fim gerarLinhaDaData
  //-------------------------------------------------------------------

  //==============================================================

  //......................... Gr�fica .......................
  public int printBalancete(
                             Connection con        ,
                             int intValoresNules   ,
                             //int intTipoImpressora , // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
                             int intMaxLinhas      ,
                             int intPaginaInicial  ,
                             int intImprimeDataHoje,
                             int intLinhaInicial   ,
                             //String strDataInicial ,
                             //String strDataFinal   , 
                             String strLinhaDeFiltragemSQL //,
                             //int    intQuantLinhas ,
                             //int    intQuantColunas,
                             //String strNomeDaImpressora //= "balncete.txt"                         
                            )
   {
      UPlanoContas planodecontas = new UPlanoContas();
      UCalamGeral  calamgeral    = new UCalamGeral();

      this.intQuantLinhas = intQuantLinhas;
      intDataHojeImprimir = intImprimeDataHoje;
 
      String ultimaPosicao = "|";      

      //setOutSize(intQuantLinhas,intQuantColunas);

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

      int    intCaractereExportar = 0;
      int    intStatusLinha       = 0;
      String strMontarCabecalho   = "";
      intPaginaAtual = intPaginaInicial;
      intLinhaAtual  = intLinhaInicial ;

    //setOutSize(intQuantLinhas,intQuantColunas);

    //-------------------Criar arquivo texto vazio ---------------------
    try
    {
      fout = new FileOutputStream("BalanceteGfx.txt", false);
    }
    catch(FileNotFoundException e)
    {
      //"221 Erro ao abrir arquivo de saida BalanceteGfx.txt"  
      intErro = 221;
      return(intErro);
    }
    try
    {
      fout.close();
    }
    catch(Exception e)
    {
      System.out.println("erro ao fechar arquivo BalanceteGfx.txt");
    }
    //---------------------- Abrir arquivo de saida ---------------------     
    try
    {
      fout = new FileOutputStream("BalanceteGfx.txt", true);
    }
    catch(FileNotFoundException e)
    {
      //"221 Erro ao abrir arquivo de saida BalanceteGfx.txt"  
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
          intGrau                  = rs.getInt("GRAU");
          strDataInic              = rs.getString("DATAINIC");
          strDataFin               = rs.getString("DATAFIN");
          dblSaldInicDeb           = rs.getDouble("SALDINICDEB");
          dblSaldInicCred          = rs.getDouble("SALDINICCRED");
          dblMovDeb                = rs.getDouble("MOVDEB");
          dblMovCred               = rs.getDouble("MOVCRED");
          dblSaldFinDeb            = rs.getDouble("SALDFINDEB");
          dblSaldFinCred           = rs.getDouble("SALDFINCRED");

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
 //              stack.push(new AcumuladoBalancete(
 //                intCodigoReduzido,
 //                ansNomeConta     ,                 
 //                ansCodContabil   ,
 //                intGrau          ,
 //                dblSaldInicDeb   ,
 //                dblSaldInicCred  ,
 //                dblMovDeb        ,
 //                dblMovCred       ,
 //                dblSaldFinDeb    , 
 //                dblSaldFinCred )  
 //                );
               //................................................
               ansLinha = ansCodRed + ansBarraVertical + ansCodContabil + ansUmEspaco + 
                  ansNomeConta; // + ansSaldoAnterior + ansUmEspaco + ansDebito + ansUmEspaco + 
               //..................................................................
               salvarLinhas(ansLinha);
               //................................................
               intILinhas += 1;
               //..................................................................
            }
            else  // pop n graus e imprimir; push novo valor e imprimir
            { 
               //0003|        ** TOTAL DE  CAIXA...................................      277.402,09    1.644.119,93    1.797.014,05      124.507,97 
               //........................................................

               intGrausAPopar = intGrauMaximo - intGrauAtual;

               while(stack.empty() == false && intGrausAPopar > 0)
               {
 //                 AcumuladoBalancete output = (AcumuladoBalancete)stack.pop();

//                  intCodRedPop       = output.m_intCodRed      ;
//                  strNomeDaContaPop  = output.m_strNomeDaConta ;
//                  strCodContabilPoP  = output.m_strCodClassific;
//                  intGrauPop         = output.m_intGrau        ;
//                  dblSaldInicDebPop  = output.m_dblSaldInicDeb ;
//                  dblSaldInicCredPop = output.m_dblSaldInicCred;
//                  dblMovDebPop       = output.m_dblMovDeb      ;
//                  dblMovCredPop      = output.m_dblMovCred     ;
//                  dblSaldFinDebPop   = output.m_dblSaldFinDeb  ;
//                  dblSaldFinCredPop  = output.m_dblSaldFinCred ;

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
                  //................................................  
                  salvarLinhas(ansLinha); 
                  //................................................
                  intILinhas += 1;
                  //..................................................................
                  //===========================================================================
                  intGrausAPopar = intGrausAPopar - 1; 

               } //Fim stack.empty() == false && intGrausAPopar > 0

               //........................................................
//               stack.push(new AcumuladoBalancete(
//                 intCodigoReduzido,
//                 ansNomeConta     ,
//                 ansCodContabil   , 
//                 intGrau          ,
//                 dblSaldInicDeb   ,
//                 dblSaldInicCred  ,
//                 dblMovDeb        ,
//                 dblMovCred       ,
//                 dblSaldFinDeb    , 
//                 dblSaldFinCred )  
//                 );
               //........................................................
               ansLinha = ansCodRed + ansBarraVertical + ansCodContabil + ansUmEspaco + 
                  ansNomeConta; 
               //..................................................................
               salvarLinhas(ansLinha); 
               intILinhas += 1;
               //..................................................................
            }
          }
          else //imprimir
          {
            ansLinha = ansCodRed + ansBarraVertical + ansCodContabil + ansUmEspaco + ansNomeConta +
                  ansSaldoAnterior + ansUmEspaco + ansDebito + ansUmEspaco + ansCredito + ansUmEspaco + ansSaldoAtual; // +  #13#10; //ansFimDeLinha;
            //..................................................................
            salvarLinhas(ansLinha); 
            intILinhas += 1;
            //..................................................................
          }
          //-------------------------------------------------------------------------
          ultimaPosicao = girarNaConsole(ultimaPosicao);

        } //Fim while rs.next()
       //............. ultima rodada - ajustar ao case.......................

       intGrausAPopar = intGrauMaximo - intGrauAtual;

       while(stack.empty() == false) // && intGrausAPopar > 0)
       {
//          AcumuladoBalancete output = (AcumuladoBalancete)stack.pop();

//          intCodRedPop       = output.m_intCodRed      ;
//          strNomeDaContaPop  = output.m_strNomeDaConta ;
//          strCodContabilPoP  = output.m_strCodClassific;
//          intGrauPop         = output.m_intGrau        ;
//          dblSaldInicDebPop  = output.m_dblSaldInicDeb ;
//          dblSaldInicCredPop = output.m_dblSaldInicCred;
//          dblMovDebPop       = output.m_dblMovDeb      ;
//          dblMovCredPop      = output.m_dblMovCred     ;
//          dblSaldFinDebPop   = output.m_dblSaldFinDeb  ;
//          dblSaldFinCredPop  = output.m_dblSaldFinCred ;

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
          salvarLinhas(ansLinha); //strLinhaBalancete); 
          intILinhas += 1;
          //..................................................................
          //=======================================================================================
       } //Fim while stack.empty() == false
//       ultimaPagina(strNomeDaImpressora);
       //........................................................

        System.out.println("select realizado\n");
      } //Fim try

      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
       e.printStackTrace();
      }
 
     imprimeLinhaBalancete(conn);

      System.out.println(" - - - - F I M - - - -");

     return intErro;

   } //Fim printBalancete

   //============================================================================

  //============================ NOVO ==================================================

  public int imprimeLinhaBalancete(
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

      file = new File("BalanceteGfx.txt");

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
      strCabecalhoDiaro = montarCabecalhoBalancete(  
                     conn          ,
                     intPaginaAtual, //intPaginaCorrente,
                     strDataInic   , //strDataInicio,
                     strDataFin    , //strDataFim,
                     intDataHojeImprime, //intImprimeDataHoje,
                     intTipoImpressora,
                     strNomeDaImpressora //= "balncete.txt";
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
          //------------------------------------------------------------
          graphics.dispose();                        // Flush page
          graphics = printJob.getGraphics();         // Access to printer
          graphics.translate(leftMargin, topMargin); // Skip margins
          graphics.clipRect(0, 0, pageSize.width, pageSize.height);  //pageSize.width, pageSize.height);
          graphics.setFont(font);
          line = fontAscent;   contadorGlobalDeLinhas = 0;
          column = 0;
          //------------------------------------------------------------
          strCabecalhoDiaro = montarCabecalhoBalancete(  
                     conn          ,
                     intPaginaAtual, //intPaginaCorrente,
                     strDataInic   , //strDataInicio,
                     strDataFin    , //strDataFim,
                     intDataHojeImprime, //intImprimeDataHoje,
                     intTipoImpressora,
                     strNomeDaImpressora //= "balncete.txt";
                     );
                     //System.out.println(strCabecalhoDiaro);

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


  } //Fim imprimeLinhaBalancete

  //=============================== FIM NOVO =============================================

  //--------------------------------------------------------------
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

     if(intDataHojeImprimir == 0) // intImprimeDataHoje == 0)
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

     strPulaLinha = "^";
     //--------------------------------------------------------------
     strMontarCabecalho = strPulaLinha 
      + strPulaLinha
      + strCabecalho2Empresa
      + strPulaLinha
      + strCabecalho3BrancoData
      + strPulaLinha
      + strTitulosDeColunas
      + strPulaLinha;


     //--------------------------------------------------------------
   

     return strMontarCabecalho; 

  } //Fim montarCabecalhoBalancete
  //===================================================================================

  //--------------------------------------------------------------
  public int inserirCabecalhoDiaro(
    String      strCabecalhoBalancete,
    int         line       ,
    int         fontHeight ,
    FontMetrics fontMetrics,
    Graphics    graphics     
    )
  {
    int    column   = 0; 
    int    intLen   = strCabecalhoBalancete.length();
    String strCarac = "";
    int    intI;      
       
    for(intI = 0; intI < intLen; intI++)
    {
       strCarac = strCabecalhoBalancete.substring(intI,intI + 1);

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

//if(linhaASalvar.equals("") || linhaASalvar.length() < 1)
//{
//  System.out.println("Erro: linhaASalvar vazia");
//  return intErro;
//}
//else
//{
//  System.out.println("<" + linhaASalvar + ">");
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

  //==============================================================
} //Fim classe

