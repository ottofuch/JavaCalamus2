package javacalamusteste;

//UBalanco  03-02-2006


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

public class UBalanco
{
   static String etiqueta = "UDiario.java 03-02-2006";
   Connection conn = null;

   String strConsultaSQL = "";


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


   //.........................................


   public UBalanco() //Connection con )
   {

   }

   //======================================================================


  public int processarImpressaoBalanco(
     Connection con,
     int intImprimirNulos,
     int intImprimirDataHoje, 
     int intMaxLinhas,
     int intFolhaInicial,
     int intTipoImpressora,
     String strLinhaDeFiltragem)   
  { 
    int intErro = 0;    

    int    intPaginaCorrente = 0 ;
    String strPaginaCorrente = "";
    int intLinhaInicial      = 0 ;
    String strMaxLinhas      = "";
    String  strDataInicial   = "";
    String  strDataFinal     = "";



    UParamFix    paramfix      = new UParamFix();
    UCalamGeral  calamgeral    = new UCalamGeral();
    UPlanoContas planodecontas = new UPlanoContas();

    intPaginaCorrente = intFolhaInicial;
    String strLinhaDeFiltragemSQL = "";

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
                                strLinhaDeFiltragemSQL);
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
                             String strLinhaDeFiltragemSQL)
   {
      UPlanoContas planodecontas = new UPlanoContas();
      UCalamGeral  calamgeral    = new UCalamGeral();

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
      String strMontarcabecalhoBalanco   = "";

      intPaginaCorrente = intPaginaInicial;
 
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
      //...........................................................
      if(planodecontas.contarLinhasTabelaPlanoDeContas(conn) < 1)
      {
        //"206 A tabela PlanoDeContas est� vazia"
        intErro = 206;
        return intErro;
      }
      //...........................................................


      intGrauMaximo = planodecontas.apurarGrauMaximoDaTabela(conn); 



      //-------------------Criar arquivo texto vazio ---------------------
      if(intTipoImpressora == 1)
      {
        try
        {
          fout = new FileOutputStream("Balanco.txt", false);
        }
        catch(FileNotFoundException e)
        {
          //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
          intErro = 221;
          return(intErro);
        }
        try
        {
          fout.close();
        }
        catch(Exception e)
        {
          System.out.println("erro ao fechar arquivo Balanco.txt");
        }
      }
      //---------------------- Abrir arquivo de saida ---------------------     
      try
      {
        fout = new FileOutputStream("Balanco.txt", true);
      }
      catch(FileNotFoundException e)
      {
        //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
        intErro = 221;
        return(intErro);
      }
      //--------------------------------------------------------------------

      String strCabecalhoBalanco = "";
     
      NumberFormat nf    = NumberFormat.getInstance();

      NumberFormat nfCur = NumberFormat.getInstance();
      nfCur.setMinimumFractionDigits(2);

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
          if(intLinhaAtual > intMaxLinhas || /*intPaginaCorrente == 1 ||*/  bolPrimeiraPagina == true)
          {
             strCabecalhoBalanco = montarCabecalhoBalanco(
                            conn, 
                            intPaginaCorrente,
                            strDataInic,
                            strDataFin,
                            intImprimeDataHoje, 
                            intTipoImpressora);

            intLinhaAtual   = 6; //4;
            intPaginaCorrente += 1;
            bolPrimeiraPagina = false;
//utttu
//===============================================================================
            switch(intTipoImpressora) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
            {
              case 1: //1 - gera arquivo .txt

              try
              {
                for(int intK = 0; intK < strCabecalhoBalanco.length(); intK++)
                {
                  intCaractereExportar = strCabecalhoBalanco.charAt(intK); //, intK+1) ;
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

//===========================================================================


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
//               stack.push(new Acumulado(
 //                intCodigoReduzido,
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
               //................................................
               ansLinha = ansCodRed + ansBarraVertical + ansCodContabil + ansUmEspaco + 
                  ansNomeConta; // + ansSaldoAnterior + ansUmEspaco + ansDebito + ansUmEspaco + 
                  //ansCredito + ansUmEspaco + ansSaldoAtual;

            }
            else  // pop n graus e imprimir; push novo valor e imprimir
            { 
               //0003|        ** TOTAL DE  CAIXA...................................      277.402,09    1.644.119,93    1.797.014,05      124.507,97 
               //........................................................

               intGrausAPopar = intGrauMaximo - intGrauAtual;

               while(stack.empty() == false && intGrausAPopar > 0)
               {
 //                 Acumulado output = (Acumulado)stack.pop();
//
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

//===============================================================================
                   switch(intTipoImpressora) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
                   {
                     case 1: //1 - gera arquivo .txt
                       //-------------- gravar linha --------------------------------------
                       try
                       {
                         for(int intK = 0; intK < ansLinha.length(); intK++)
                         {
                           intCaractereExportar = ansLinha.charAt(intK); //, intK+1) ;
                           fout.write(intCaractereExportar);
                         }
                         fout.write('\r'); //0x0D);
                         fout.write('\n'); //0x0A);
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
                      break;
                      //-------------------------------------- 
                    case 3: // 3 - impressora grafica
                      //--------------------------------------
                      System.out.println("Impressora Grafica - nao implementado");  
                      break;
                      //--------------------------------------
                  } // fim switch // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
 
//===========================================================================

                  intGrausAPopar = intGrausAPopar - 1; 
               }

               //........................................................
//               stack.push(new Acumulado(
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
                  ansNomeConta; // + ansSaldoAnterior + ansUmEspaco + ansDebito + ansUmEspaco + 
                  //ansCredito + ansUmEspaco + ansSaldoAtual;
            }
          }
          else //imprimir
          {
            ansLinha = ansCodRed + ansBarraVertical + ansCodContabil + ansUmEspaco + ansNomeConta 
               //+ ansSaldoAnterior + ansUmEspaco + ansDebito + ansUmEspaco + ansCredito 
               + ansUmEspaco + ansSaldoAtual; // +  #13#10; //ansFimDeLinha;

          }
          //-------------------------------------------------------------------------

//          System.out.println(ansLinha);

//================================================================================
          //-------------------------- Gravar ou Imprimir -----------------------------
          switch(intTipoImpressora) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
          {
            case 1: //1 - gera arquivo .txt
              //-------------- gravar linha --------------------------------------
              try
              {
                 for(int intK = 0; intK < ansLinha.length(); intK++)
                 {
                   intCaractereExportar = ansLinha.charAt(intK); //, intK+1) ;
                   fout.write(intCaractereExportar);
                 }
                 fout.write('\r'); //0x0D);
                 fout.write('\n'); //0x0A);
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
              break;
              //-------------------------------------- 

            case 3: // 3 - impressora grafica
              //--------------------------------------
              System.out.println("Impressora Grafica - nao implementado");
              break;
              //--------------------------------------
          } // fim switch // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica

//================================================================================

        } //Fim while
       //............. ultima rodada - ajustar ao case.......................

               intGrausAPopar = intGrauMaximo - intGrauAtual;

               while(stack.empty() == false) // && intGrausAPopar > 0)
               {
//                  Acumulado output = (Acumulado)stack.pop();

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

          //ansLinha = ansCodRedPop + ansBarraVertical + "        ** TOTAL DE  "  + 
          //   strNomeDaContaPop +
          //   ansSaldoAnteriorPop + ansUmEspaco + ansDebitoPop + ansUmEspaco + 
          //   ansCreditoPop + ansUmEspaco + ansSaldoAtualPop;

//======================================================================================
          //-------------------------- Gravar ou Imprimir -----------------------------
          switch(intTipoImpressora) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
          {
            case 1: //1 - gera arquivo .txt

                  //-------------- gravar linha --------------------------------------
                  try
                  {
                     for(int intK = 0; intK < ansLinha.length(); intK++)
                     {
                       intCaractereExportar = ansLinha.charAt(intK); //, intK+1) ;
                       fout.write(intCaractereExportar);
                     }
                     fout.write('\r'); //0x0D);
                     fout.write('\n'); //0x0A);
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
              break;
              //-------------------------------------- 
              
            case 3: // 3 - impressora grafica
              //--------------------------------------
              System.out.println("Impressora Grafica - nao implementado");
              break;
              //--------------------------------------
          } // fim switch // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica

//=======================================================================================

       }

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

   } //Fim processarLinha

   //================================================================


  public String montarCabecalhoBalanco(  //31-03-2005
       Connection con,
       int    intPaginaCorrente,
       String strDataInicio,
       String strDataFim,
       int    intImprimeDataHoje,
       int    intTipoImpressora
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

     if(intImprimeDataHoje == 0)
     {
       strMontarCabecalhoBalanco = strPulaLinha + strNomeDaEmpresa 
           + strBalanco // + strDataInicial + strAte
           + strDataFinal + strPag + strPaginaCorrente + strPulaLinha + strPulaLinha
           + strTitulosDeColunas + strPulaLinha + strPulaLinha;

       strCabecalho1BalancoBranco     = " ";
       strCabecalho2BalancoEmpresa    = strNomeDaEmpresa + strBalanco 
           //+ strDataInicial + strAte  
           + strDataFinal + strPag + strPaginaCorrente;
       strCabecalho3BalancoBrancoData = " ";
       strCabecalho4BalancoTitulos    = strTitulosDeColunas;
       strCabecalho5BalancoBranco     = " ";
     }
     else
     {
       strMontarCabecalhoBalanco = strPulaLinha + strNomeDaEmpresa + strBalanco 
           //+ strDataInicial + strAte
           + strDataFinal + strPag + strPaginaCorrente + strPulaLinha
           + "      (Impresso em " + strDataHoje + ")" + strPulaLinha
           + strTitulosDeColunas + strPulaLinha + strPulaLinha;

       strCabecalho1BalancoBranco     = " ";
       strCabecalho2BalancoEmpresa    = strNomeDaEmpresa + strBalanco 
           + strDataInicial + strAte  
           + strDataFinal   + strPag + strPaginaCorrente;
       strCabecalho3BalancoBrancoData = "      (Impresso em "  + strDataHoje + ")";
       strCabecalho4BalancoTitulos    = strTitulosDeColunas;
       strCabecalho5BalancoBranco     = " ";
     }

     //System.out.println(strMontarCabecalhoBalanco);
     return strMontarCabecalhoBalanco;  //intMontarCabecalhoBalanco;


  } //Fim montarCabecalhoBalanco


   //===================================================================================
   public static void main(String[] args)
   {
     String strMensagemDeErro = "";
     int intResultado      = 0;
     Connection conn = null;
     String strData = "";

     UPlanoContas planoDeContas = new UPlanoContas();
     UCalamGeral  calamgeral    = new UCalamGeral();
     UBalanco     balanco       = new UBalanco();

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

       //System.out.println(balanco.processarLinhaBalanco(
       //                      conn        ,
       //                      0,  //int intValoresNules   ,
       //                      1,  //int intTipoImpressora ,
       //                      60, //int intMaxLinhas      ,
       //                      1,  //int intPaginaInicial  ,
       //                      1,  //int intImprimeDataHoje,
       //                      60, //1,  //int intLinhaInicial   ,
       //                      "01/09/2000",
       //                      "30/09/2000",
       //                      "select * from planodecontas order by codigodeclassificacao" ));

       balanco.processarImpressaoBalanco(
         conn,
         0 , //int intImprimirNulos,
         1 , //int intImprimirDataHoje, 
         60, //int intMaxLinhas,
         31, //int intFolhaInicial,
         1 , //int intTipoImpressora,
         "select * from planodecontas where CodigoDeClassificacao like '1%' or CodigoDeClassificacao like '2%'  and (  saldfindeb > 0 or saldfincred > 0)  order by codigodeclassificacao"  //String strLinhaDeFiltragem
         );


    }
    catch(Exception ex)
    {
      ex.printStackTrace();
    }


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








}