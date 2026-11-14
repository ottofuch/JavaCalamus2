package javacalamusteste;

//PrinterParaArquivoBalanco  11-05-2005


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

  public int processarImpressaoBalanco(
     Connection con,
     int intImprimirNulos,
     int intImprimirDataHoje, 
     int intMaxLinhas,
     int intFolhaInicial,
     int intTipoImpressora,
     String strLinhaDeFiltragem)   
  public int processarLinhaBalanco(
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
  public String montarCabecalhoBalanco(  //31-03-2005
       Connection con,
       int    intPaginaCorrente,
       String strDataInicio,
       String strDataFim,
       int    intImprimeDataHoje,
       int    intTipoImpressora
       )
  public void ativarConexaoFirebird()

*/

public class PrinterParaArquivoBalanco
{
   static String etiqueta = "UDiario.java 05-05-2005";
   Connection conn = null;

   String strConsultaSQL = "";

   //............... alienigenas .............
   private int    intQuantLinhas     = 0; //
   private int    intQuantColunas    = 0; //
   private String strNomeDaImpressora = "";
   private int    intPaginaAtual     = 1;
   private int    intILinhas         = 1; // 
   private int    intDataHojeImprime = 0; // 
   private int    intTipoImpressora  = 0; // 


   //.........................................
   private long   lngCodigoReduzido;        //Integer
   private String strTipoDeConta;           //Char(1)
   private String strCodigoDeClassificacao; //Char(20)
   private String strNomeDaConta;           //Char(40)
   private double dblSaldoIniciacao;        //Numeric(12,2)  flag
   private double lngGrau;                  //SmallInt
   private String strDataInic;              //Date
   private String strDataFin;               //Date
   private double dblSaldInicDeb;           //Numeric(12,2)
   private double dblSaldInicCred;          //Numeric(12,2)
   private double dblMovDeb;                //Numeric(12,2)
   private double dblMovCred;               //Numeric(12,2)
   private double dblSaldFinDeb;            //Numeric(12,2)
   private double dblSaldFinCred;

   //........... locais ..............................
   private int    intPaginaCorrente = 0 ;
   private String strPaginaCorrente = "";
   private int intLinhaInicial      = 0 ;
   private String strMaxLinhas      = "";
   private String  strDataInicial   = "";
   private String  strDataFinal     = "";
   private String strLinhaDeFiltragemSQL = "";

   private int    intGrauMaximo          = 0 ;
   private int    intGrauAtual           = 0 ;
   private int    intGrauSeginte         = 0 ;
   private int    intGrauAnterior        = 0 ;
   private int    intI                   = 0 ;
   private int    intContagemDeLinhas    = 0 ;
   private int    intContagemDeRegistros = 0 ;
   private int    intErro                = 0 ;
   private String ansLinha               = "";

   private double curSaldoAnterior   = 0;
   private double curSaldoAtual      = 0;

   private String ansBarraVertical   = ""; //1
   private String ansCodRed          = ""; //4      Format('%4u', [4444])
   private String ansCodContabil     = ""; //20     Format('%-20s', ['abcde'])
   private String ansNomeConta       = ""; //40     Format('%-40s', ['abcde'])
   private String ansSaldoAnterior   = ""; //12/16  Format('%16.2n', [-8976517123.45])
   private String ansDebito          = "";
   private String ansCredito         = "";
   private String ansSaldoAtual      = "";
   private String ansFimDeLinha      = "";
   private String ansUmEspaco        = "";

   private int    intLenAnsLinha     = 0 ;
   private String strEnchimento      = "";

   private boolean bolPrimeiraPagina = true;
   private int     intLinhaAtual     = 0 ;

   FileOutputStream fout;
   private int    intCaractereExportar = 0;
   private int    intStatusLinha       = 0;
   private String strMontarcabecalhoBalanco   = "";

   private NumberFormat nf    = NumberFormat.getInstance();
   private NumberFormat nfCur = NumberFormat.getInstance();

   Stack stack = new Stack();  
   private int intGrau  = 0;
   private int intCodigoReduzido = 0;

   private int    intCodRedPop       = 0;
   private String strNomeDaContaPop  = "";
   private String strCodContabilPoP  = "";
   private int    intGrauPop         = 0;
   private double dblSaldInicDebPop  = 0;
   private double dblSaldInicCredPop = 0;
   private double dblMovDebPop       = 0;
   private double dblMovCredPop      = 0;
   private double dblSaldFinDebPop   = 0;
   private double dblSaldFinCredPop  = 0;

   private String ansCodRedPop        =  "";
   private String ansSaldoAnteriorPop =  "";
   private String ansDebitoPop        =  "";
   private String ansCreditoPop       =  "";
   private String ansSaldoAtualPop    =  "";

   private double curSaldoAnteriorPop = 0;
   private double curSaldoAtualPop    = 0;

   private int    intGrausAPopar     = 0; 
   private int    intRestaPopar      = 0;

   private String page[][];

   //.................................................

   public PrinterParaArquivoBalanco() //Connection con )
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


  //======================================================================
  public int processarImpressaoBalanco(
     Connection con,
     int intImprimirNulos,
     int intImprimirDataHoje, 
     int intMaxLinhas,
     int intFolhaInicial,
     int intTipoImpressora,
     String strLinhaDeFiltragem,
     String strNomeDaImpressora  //= "balncete.txt";
     )   
  { 
    int intErro = 0;    

    intPaginaCorrente = 0 ;
    strPaginaCorrente = "";
    intLinhaInicial      = 0 ;
    strMaxLinhas      = "";
    strDataInicial   = "";
    strDataFinal     = "";

    intQuantLinhas           = intMaxLinhas - 5; //6; //54; //60;
    intQuantColunas          = 132;

    setOutSize(intQuantLinhas,intQuantColunas);

    UParamFix    paramfix      = new UParamFix();
    UCalamGeral  calamgeral    = new UCalamGeral();
    UPlanoContas planodecontas = new UPlanoContas();

    intPaginaCorrente = intFolhaInicial;
    strLinhaDeFiltragemSQL = "";

    strDataInicial = planodecontas.obterDataInicial(conn, "/");
    strDataFinal   = planodecontas.obterDataFinal(conn, "/");

    //----------------------- Filtrar Tabela --------------
    strLinhaDeFiltragemSQL = strLinhaDeFiltragem.trim(); 
    intErro = processarLinhaBalanco(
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
                                intQuantLinhas ,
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

   public int processarLinhaBalanco(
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

      intGrauMaximo          = 0 ;
      intGrauAtual           = 0 ;
      intGrauSeginte         = 0 ;
      intGrauAnterior        = 0 ;
      intI                   = 0 ;
      intContagemDeLinhas    = 0 ;
      intContagemDeRegistros = 0 ;
      intErro                = 0 ;
      ansLinha               = "";

      curSaldoAnterior   = 0;
      curSaldoAtual      = 0;

      ansBarraVertical   = ""; //1
      ansCodRed          = ""; //4      Format('%4u', [4444])
      ansCodContabil     = ""; //20     Format('%-20s', ['abcde'])
      ansNomeConta       = ""; //40     Format('%-40s', ['abcde'])
      ansSaldoAnterior   = ""; //12/16  Format('%16.2n', [-8976517123.45])
      ansDebito          = "";
      ansCredito         = "";
      ansSaldoAtual      = "";
      ansFimDeLinha      = "";
      ansUmEspaco        = "";

      intLenAnsLinha     = 0 ;
      strEnchimento      = "";

      bolPrimeiraPagina = true;
      intPaginaCorrente = 0 ;
      intLinhaAtual     = 0 ;

      //FileOutputStream fout;
      intCaractereExportar = 0;
      intStatusLinha       = 0;
      strMontarcabecalhoBalanco   = "";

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


      String strCabecalhoBalanco = "";
      nfCur.setMinimumFractionDigits(2);
      Stack stack = new Stack();  
      intGrau             = 0;
      intGrauAtual        = 0;
      intCodigoReduzido   = 0;
      intCodRedPop        = 0;
      strNomeDaContaPop   = "";
      strCodContabilPoP   = "";
      intGrauPop          = 0;
      dblSaldInicDebPop   = 0;
      dblSaldInicCredPop  = 0;
      dblMovDebPop        = 0;
      dblMovCredPop       = 0;
      dblSaldFinDebPop    = 0;
      dblSaldFinCredPop   = 0;

      ansCodRedPop        =  "";
      ansSaldoAnteriorPop =  "";
      ansDebitoPop        =  "";
      ansCreditoPop       =  "";
      ansSaldoAtualPop    =  "";

      curSaldoAnteriorPop = 0;
      curSaldoAtualPop    = 0;

      intGrausAPopar     = 0; 
      intRestaPopar      = 0;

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

          //-------------- gravar cabecalhoBalanco --------------------------------------
          intLinhaAtual += 1;
          if(bolPrimeiraPagina == true)
          {
             strCabecalhoBalanco = montarCabecalhoBalanco(
                            conn              , 
                            intPaginaAtual    , //intPaginaCorrente ,
                            strDataInic       ,
                            strDataFin        ,
                            intImprimeDataHoje, 
                            intTipoImpressora ,
                            strNomeDaImpressora //= "balncete.txt";
                            );

            intLinhaAtual   = 6; //4;
            intPaginaAtual += 1; //intPaginaCorrente
            bolPrimeiraPagina = false;
          }
          //--------------------------------------------------------
        
          //------------------------------------------------------
          // Inverter sinal das contas de saldo credor
          curSaldoAnterior = dblSaldInicDeb - dblSaldInicCred; //PlanoContas.curSaldInicDeb - PlanoContas.curSaldInicCred;
          curSaldoAtual    = dblSaldFinDeb  - dblSaldFinCred;  //PlanoContas.curSaldFinDeb  - PlanoContas.curSaldFinCred;

          curSaldoAnterior = planodecontas.inverterSinalDeContasPares(strCodigoDeClassificacao.trim(), curSaldoAnterior);
          curSaldoAtual    = planodecontas.inverterSinalDeContasPares(strCodigoDeClassificacao.trim(), curSaldoAtual);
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
          ansSaldoAnterior = calamgeral.estofarTexto(ansSaldoAnterior,"*",18, "A");
          ansDebito        = calamgeral.estofarTexto(ansDebito,"*",18, "A");
          ansCredito       = calamgeral.estofarTexto(ansCredito,"*",18, "A");
          ansSaldoAtual    = calamgeral.estofarTexto(ansSaldoAtual,"*",18, "A");
          //...........................................................
          intGrauAnterior  = intGrauAtual;
          intGrauAtual     = rs.getInt("GRAU"); //PlanoContas.intGrau;

          //---------------------- Montar Linha a Imprimir --------------------------- 
          if(intGrauAtual < intGrauMaximo)
          {
            if(intGrauAtual > intGrauAnterior) // push e imprimir
            {
               stack.push(new AcumuladoBalanco(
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
                  AcumuladoBalanco output = (AcumuladoBalanco)stack.pop();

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

                  curSaldoAnteriorPop = planodecontas.inverterSinalDeContasPares(strCodContabilPoP.trim(), curSaldoAnteriorPop);
                  curSaldoAtualPop    = planodecontas.inverterSinalDeContasPares(strCodContabilPoP.trim(), curSaldoAtualPop);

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
                  ansSaldoAnteriorPop = calamgeral.estofarTexto(ansSaldoAnteriorPop,"*",18, "A");
                  ansDebitoPop        = calamgeral.estofarTexto(ansDebitoPop,"*",18, "A");
                  ansCreditoPop       = calamgeral.estofarTexto(ansCreditoPop,"*",18, "A");
                  ansSaldoAtualPop    = calamgeral.estofarTexto(ansSaldoAtualPop,"*",18, "A");
                  //=============================================================================

                  ansLinha = ansCodRedPop + ansBarraVertical + "        ** TOTAL DE  "  + 
                    strNomeDaContaPop +
                    //ansSaldoAnteriorPop + ansUmEspaco + ansDebitoPop + ansUmEspaco + 
                    //ansCreditoPop + 
                    ansUmEspaco + "                     " + ansSaldoAtualPop;
                  //..................................................................
                  printTextLinCol(intILinhas, 1,ansLinha); 
                  intILinhas += 1;
                  seILinhasMaiorQueQuantLinhas(strNomeDaImpressora);
                  //..................................................................
                  intGrausAPopar = intGrausAPopar - 1; 
               }

               //........................................................
               stack.push(new AcumuladoBalanco(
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
            }
          }
          else //imprimir
          {
            ansLinha = ansCodRed + ansBarraVertical + ansCodContabil + ansUmEspaco + ansNomeConta 
               //+ ansSaldoAnterior + ansUmEspaco + ansDebito + ansUmEspaco + ansCredito 
               + ansUmEspaco + ansSaldoAtual; // +  #13#10; //ansFimDeLinha;
               //..................................................................
               printTextLinCol(intILinhas, 1,ansLinha); 
               intILinhas += 1;
               seILinhasMaiorQueQuantLinhas(strNomeDaImpressora);
               //..................................................................
          }
          //-------------------------------------------------------------------------

          //-------------------------------------------------------------------------
          ultimaPosicao = girarNaConsole(ultimaPosicao);

        } //Fim while rs.next()
       //............. ultima rodada - ajustar ao case.......................

               intGrausAPopar = intGrauMaximo - intGrauAtual;

               while(stack.empty() == false) // && intGrausAPopar > 0)
               {
                  AcumuladoBalanco output = (AcumuladoBalanco)stack.pop();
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

          curSaldoAnteriorPop = planodecontas.inverterSinalDeContasPares(strCodContabilPoP.trim(), curSaldoAnteriorPop);
          curSaldoAtualPop    = planodecontas.inverterSinalDeContasPares(strCodContabilPoP.trim(), curSaldoAtualPop);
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
          ansSaldoAnteriorPop = calamgeral.estofarTexto(ansSaldoAnteriorPop,"*",18, "A");
          ansDebitoPop        = calamgeral.estofarTexto(ansDebitoPop,"*",18, "A");
          ansCreditoPop       = calamgeral.estofarTexto(ansCreditoPop,"*",18, "A");
          ansSaldoAtualPop    = calamgeral.estofarTexto(ansSaldoAtualPop,"*",18, "A");
          //=============================================================================

          ansLinha = ansCodRedPop + ansBarraVertical + "        ** TOTAL DE  "  + 
             strNomeDaContaPop +
             //ansSaldoAnteriorPop + ansUmEspaco + ansDebitoPop + ansUmEspaco + 
             //ansCreditoPop + 
             ansUmEspaco + "                     " + ansSaldoAtualPop;
          //..................................................................
          printTextLinCol(intILinhas, 1,ansLinha); 
          intILinhas += 1;
          seILinhasMaiorQueQuantLinhas(strNomeDaImpressora);
          //..................................................................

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



 
//---------------------------------------------
//tipo  //=============================================================
// 1    //0001|1................... ATIVO
        //0002|1.1................. CIRCULANTE                                              ................                ................
        //0003|1.1.1............... CAIXA                                   ................                ................
// 2    //0004|1.1.1.001........... NUMERARIOS EM CAIXA.....................       46.621,80       38.489,92       42.351,73       42.759,99

       //0152|1.3.2.02.003........ COMPUTADOR E PROGRAMAS..................        1.009,60            0,00            0,00        1.009,60
// 3   //0063|        ** TOTAL DE  OUTRAS IMOBILIZACOES....................        3.241,27            0,00            0,00        3.241,27
       //0060|        ** TOTAL DE  IMOBILIZADO.............................        7.667,62            0,00            0,00        7.667,62
       //0059|        ** TOTAL DE  PERMANENTE..............................        7.667,62            0,00            0,00        7.667,62
       //0001|        ** TOTAL DE  A T I V O...............................       12.432,79        2.631,40        4.079,31       10.984,88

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

  public String montarCabecalhoBalanco(  //31-03-2005
       Connection con,
       int    intPaginaCorrente,
       String strDataInicio,
       String strDataFim,
       int    intImprimeDataHoje,
       int    intTipoImpressora,
       String strNomeDaImpressora
       )
  {
     String strNomeDaEmpresa  = "";
     String strBalanco        = "";
     String strDataInicial      = "";
     String strAte              = "";
     String strDataFinal        = "";
     String strPag              = "";
     String strNumeroDaPagina   = "";
     String strPulaLinha        = "";
     String strTitulosDeColunas = "";
     String strPaginaCorrente   = "";

     String strMontarCabecalhoBalanco      = "";
     String strCabecalho1BalancoBranco     = "";
     String strCabecalho2BalancoEmpresa    = ""; //Viacao Vera Cruz S.A.                              BALANCO         PERIODO DE 29/02/2000 ATE 29/02/2000       PAG.  1
     String strCabecalho3BalancoBrancoData = "";
     String strCabecalho4BalancoTitulos    = ""; //                               NOME                              SALDO ANTERIOR       DEBITOS        CREDITOS      SALDO ATUAL
     String strCabecalho5BalancoBranco     = "";

     int intComprimento         = 0;
     int intI                   = 0;
     int intPaginaCorrenteLocal = 0;
     int intErro                = 0;
     int intMontarCabecalhoBalanco     = 0;

     UParamFix    paramfix      = new UParamFix();
     UCalamGeral  calamgeral    = new UCalamGeral();
     UPlanoContas planodecontas = new UPlanoContas();

     FileOutputStream fout;

     intMontarCabecalhoBalanco = intPaginaCorrente;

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
        strMontarCabecalhoBalanco = "-801"; //'Erro 801: A p�gina tem mais do que 5 d�gitos';
        return strMontarCabecalhoBalanco;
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

       intMontarCabecalhoBalanco = intPaginaCorrente;
     }
     //--------------------------------

//Viacao Vera Cruz S.A.                              BALANCO PATRIMONIAL     LEVANTADO EM 31/12/2000                      PAG.  2

//                                  NOME                       SALDOS:  ANALITICOS       SINTETICOS

     //--------------------
     strBalanco   = "BALANCO PATRIMONIAL     LEVANTADO EM ";  //"                         BALANCo         PERIODO DE ";
     //strDataInicial = planodecontas.obterDataInicial(conn, "/");  //PlanoContas.ansDataInic; 
     //strAte         = " ATE ";
     strDataFinal   = planodecontas.obterDataFinal(conn, "/");  
     strPag         = "    PAG." ;
     strPulaLinha   = "\r\n";   //#13#10;
     //strTitulosDeColunas = "                                  NOME                              SALDO ANTERIOR       DEBITOS        CREDITOS      SALDO ATUAL";
     strTitulosDeColunas = "                                  NOME                       SALDOS:  ANALITICOS       SINTETICOS";

     String strDataHoje = calamgeral.obterDAtaDeHoje("/");
  
     strCabecalho1BalancoBranco     = " ";
     strCabecalho2BalancoEmpresa    = strNomeDaEmpresa + strBalanco 
          //+ strDataInicial + strAte  
           + strDataFinal + strPag + strPaginaCorrente;
     if(intImprimeDataHoje == 0)
     {
       strCabecalho1BalancoBranco     = " ";
     }
     else
     {
       strCabecalho3BalancoBrancoData = "      (Impresso em "  + strDataHoje + ")";
     }
     strCabecalho4BalancoTitulos    = strTitulosDeColunas;
     strCabecalho5BalancoBranco     = " ";

     //....................................................
/*
     try
     {
           FileOutputStream fo = new FileOutputStream(strNomeDaImpressora, true); //printerName);
           fo.write(" \n".getBytes());
           fo.write(" \n".getBytes());
           byte bytMontar[] = strCabecalho2BalancoEmpresa.getBytes(null);  
           fo.write(bytMontar);
           fo.write(" \n".getBytes());
           //-----------------------------------
           byte bytMontarDataHoje[] = strCabecalho3BalancoBrancoData.getBytes(null);
           fo.write(bytMontarDataHoje);
           fo.write(" \n".getBytes());
           //-----------------------------------
           byte bytMontarTitulos[] = strCabecalho4BalancoTitulos.getBytes(null);
           fo.write(bytMontarTitulos);
           fo.write(" \n".getBytes());
           fo.flush();
           fo.close();
        
     }
     catch(Exception e)
     {
            e.printStackTrace();
     }
*/
     //.................................................................

     //System.out.println(strMontarCabecalhoBalanco);
     return strMontarCabecalhoBalanco;  //intMontarCabecalhoBalanco;


  } //Fim montarCabecalhoBalanco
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

        strErro = montarCabecalhoBalanco( 
                     conn          ,
                     intPaginaAtual, //intPaginaCorrente,
                     strDataInic   , //strDataInicio,
                     strDataFin    , //strDataFim,
                     intDataHojeImprime, //intImprimeDataHoje,
                     intTipoImpressora,
                     strNomeDaImpressora //= "balancO.txt";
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
        strErro = montarCabecalhoBalanco( 
                     conn          ,
                     intPaginaAtual, //intPaginaCorrente,
                     strDataInic   , //strDataInicio,
                     strDataFin    , //strDataFim,
                     intDataHojeImprime, //intImprimeDataHoje,
                     intTipoImpressora,
                     strNomeDaImpressora //= "balanco.txt";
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

   //===================================================================================
   public static void main(String[] args)
   {
     String strMensagemDeErro = "";
     int intResultado      = 0;
     Connection conn = null;
     String strData = "";

     UPlanoContas planoDeContas = new UPlanoContas();
     UCalamGeral  calamgeral    = new UCalamGeral();
     PrinterParaArquivoBalanco     balanco       = new PrinterParaArquivoBalanco();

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


       //System.out.println(balanco.montarCabecalhoBalanco(
       //   conn        , //Connection con,
       //   1           , //int    intPaginaCorrente,
       //   "01/08/2000", //String strDataInicio,
       //   "31/08/2000", //String strDataFim,
       //   1           , //int    intImprimeDataHoje,
       //   1             //int    intTipoImpressora
       //) );

       //intResultado = balanco.processarMaxLinhasBalanco(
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

       //balanco.processarLinhaBalanco(
       //                      conn        ,
       //                      0           , // int intValoresNules   ,
       //                      1           , // int intTipoImpressora ,
       //                      60          , // int intMaxLinhas      ,
       //                      1           , // int intPaginaInicial  ,
       //                      1           , // int intImprimeDataHoje,
       //                      60          , // 1,  //int intLinhaInicial   ,
       //                      "01/09/2000",
       //                      "30/09/2000",
       //                      "select * from planodecontas order by codigodeclassificacao",
       //                      60          , // int    intQuantLinhas ,
       //                      132         , // int    intQuantColunas,
       //                      "balanco.txt" // strNomeDaImpressora //
       //                      );

       //balanco.processarImpressaoBalanco(
       //  conn,
       //  0 , //int intImprimirNulos,
       //  1 , //int intImprimirDataHoje, 
       //  60, //int intMaxLinhas,
       //  31, //int intFolhaInicial,
       //  1 , //int intTipoImpressora,
       //  "select * from planodecontas where CodigoDeClassificacao like '1%' or CodigoDeClassificacao like '2%'  and (  saldfindeb > 0 or saldfincred > 0)  order by codigodeclassificacao",  //String strLinhaDeFiltragem
       //  "balnco.txt"
       //  );


    }
    catch(Exception ex)
    {
      ex.printStackTrace();
    }


   }  //Fim main
   //=========================================================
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


} //Fim class PrinterParaArquivoBalanco

class AcumuladoBalanco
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

    public AcumuladoBalanco() {};

    public AcumuladoBalanco(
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
} //Fim class AcumuladoBalanco



