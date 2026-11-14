package javacalamusteste;

//UBalancete

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.NumberFormat;
import java.util.Stack;


  //===================================================================================
public class UBalancete
{
   static String etiqueta = "UDiario.java 05-05-2005";
   Connection conn = null;


   public UBalancete() 
   {

   }

   //static String etiqueta = "UDiario.java 05-05-2005";
   //Connection conn = null;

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



  public int gerarCorpoDoRelatorio(
     Connection con,
     String strLinhasSQL ,
     String strLinhas,
     int intTipoImpressao) // 1 - colocar na tela/arquivo; 2 - matricial; 3 - grafica)
  {
    String strFileName       = "";
    String ansArquivExport   = "";
    int    intI              = 0;
    String strCarac          = "";
    String strToken          = "";
    String strCabecalho      = "";

    int    intMaxLinhas      = 0;
    int    intLinhaAtual     = 0;
    int    intPaginaAtual    = 1;

    int intErro              = 0;
    UCalamGeral calamgeral = new UCalamGeral();

    if(calamgeral.verSeStringSoTemNumeros(strLinhas.trim()) == true)
    {
      intMaxLinhas = Integer.parseInt(strLinhas.trim());
    }
    else
    {
       //"32. Apenas numeros de 0 a 9 s�o permitidos"
       intErro = 32;
       //JOptionPane.showMessageDialog(RelatorioPlanoDeContasGui.this, "Selecione a quantidade de Linhas por P�gina;\nSe digitar valor diferente de 60 ou 96\naperte Enter" , "Error", JOptionPane.ERROR_MESSAGE);
       return intErro;
    }
    //...................................................

    if( intMaxLinhas < 1 )
    {
      //'23. MaxLinhas � menor do que 1;
      intErro = 23;
      return intErro;
    }

    //--------------------------------------------------------
    //conn = con;
    Connection conn = null;
    if(conn == null)
    try 
    {
      ativarConexaoFirebird();
    }  //Fim Try
    catch(Exception ex) 
    {
      ex.printStackTrace();
    }
    //--------------------------------------------------------

    //--------------------------------------------------------
    ////memPlanoContas.Font.Name := 'Courier New';
    ////memPlanoContas.Font.Size := 7;
    ////memPlanoContas.Text      := '';

//    if(verSeTabelaPlanoContasVazio(conn) > 0)
//    {
//       //"206 A tabela PlanoDeContas est� vazia"
//       intErro = 206;
//       return intErro; 
//    }   

     int    intContagemDeCampos = 0; 
     String strLinhaExportar    = "";
     int intCaractereExportar   = 0;
     FileOutputStream fout;

     int intExportarHistoricos = 0;
     ansArquivExport = "";

     strConsultaSQL = strLinhasSQL.trim();
     //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
     //"Select ... from planodecontas  where  ...

     //---------------------- Abrir arquivo de saida ---------------------     
     try
     {
       fout = new FileOutputStream("RelPCont.txt");
     }
     catch(FileNotFoundException e)
     {
       //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
       intErro = 221;
       return(intErro);
     }
     //......................................................
     String strCodigoReduzido = "";
     String strGrau           = "";
     
     try
     {
       conn = SelectApp.connect();
       Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL);
       while (rs.next())
       {
          //lngCodigoReduzido         = rs.getLong("CODIGOREDUZIDO");          // 1);
          strCodigoReduzido         = rs.getString("CODIGOREDUZIDO");          // 1);

          strTipoDeConta            = rs.getString("TIPODECONTA");           // 2);
          strCodigoDeClassificacao  = rs.getString("CODIGODECLASSIFICACAO"); // 3);
          strNomeDaConta            = rs.getString("NOMEDACONTA");           // 4);
          dblSaldoIniciacao         = rs.getDouble("SALDOINICIACAO");        // 5);

          //lngGrau                   = rs.getLong("GRAU");                    // 6);
          strGrau                   = rs.getString("GRAU");                    // 6);

          strDataInic               = rs.getString("DATAINIC");              // 7);
          strDataFin                = rs.getString("DATAFIN");               // 8);
          dblSaldInicDeb            = rs.getDouble("SALDINICDEB");           // 9);
          dblSaldInicCred           = rs.getDouble("SALDINICCRED");          //10);
          dblMovDeb                 = rs.getDouble("MOVDEB");                //11);
          dblMovCred                = rs.getDouble("MOVCRED");               //12);
          dblSaldFinDeb             = rs.getDouble("SALDFINDEB");            //13);
          dblSaldFinCred            = rs.getDouble("SALDFINCRED");           //14);

          //-------------- gravar cabecalho --------------------------------------
          intLinhaAtual += 1;
          if(intLinhaAtual > Integer.parseInt(strLinhas) || intPaginaAtual == 1)
          {
            strCabecalho    = cabecalho(conn, intPaginaAtual);
            //System.out.println(strCabecalho);

            intLinhaAtual   = 6; //4;
            intPaginaAtual += 1;
            switch(intTipoImpressao)
            {
              case 1:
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
              case 2:

                break;
              case 3:

                break;
            } //Fim switch
          } // Fim if
          //----------- gravar os caracteres da linha  ---------------------------
          strLinhaExportar = 
              strCodigoReduzido     +  "\t"
              + strTipoDeConta +  " "
              + strCodigoDeClassificacao +  " "
              + strNomeDaConta +  " "
              + strGrau +  "\r\n";
 
          //=============================================
          switch(intTipoImpressao)
          {
            case 1: 
              try
              {
                for(int intK = 0; intK < strLinhaExportar.length(); intK++)
                {
                  //intCaractereExportar = Integer.parseInt(strLinhaExportar.substring(intK, intK+1) );
                  intCaractereExportar = strLinhaExportar.charAt(intK); //, intK+1) ;
                  fout.write(intCaractereExportar);
                }
              }         
              catch(IOException e)
              {
                 System.out.println("Erro de Arquivo de Saida");
              }
              //--------------------------------------
              break;
            case 2:
     
              break;
            case 3:

              break;

          } //Fim switch
          //==========================================================

        } //Fim while


      }  //Fim Try?
      catch(SQLException e)
      {
        System.out.println("(2) SQL Exception... Erro dos Bravos");
        e.printStackTrace();
      }
      //---------------------------------------------------------------
      //if(intTipoImpressao == 1)
      //{
        try
        {
          fout.close();
        }
        catch(Exception e)
        {
          System.out.println("erro ao fechar arquivo PlanCont.txt");
        }
      //}
      return intErro;
   } //Fim gerarCorpoDoRelatorio


   //============================ Cabecalho ================================
   public String cabecalho(Connection con, int intNumPag)
   {
     UCalamGeral calamgeral = new UCalamGeral();
     UParamFix   paramfix   = new UParamFix();

     String strImprimePlanCont = "";
     String strCabecalho       = "";

     //strCabecalho       = "";
     //strImprimePlanCont = "";

     //--------------------------------------------------------
     //conn = con;
     Connection conn = null;
     if(conn == null)
     try 
     {
       conn = SelectApp.connect();
     }  //Fim Try
     catch(Exception ex) 
     {
       ex.printStackTrace();
     }
     //--------------------------------------------------------


     strImprimePlanCont =
        "\r\n" //#13 + #10
      + paramfix.obterNomeDaEmpresa(conn)         
      + calamgeral.stringDeCaracteres(" ", 30) //StringOfChar(' ', 30) //String(30, ' ')
      + "PLANO DE CONTAS" + calamgeral.stringDeCaracteres(" ", 20)     //StringOfChar(' ', 20)
      + calamgeral.stringDeCaracteres(" ", 7) + "PAG. "
      + Integer.toString(intNumPag) + "\r\n\r\n"                       //#13 + #10 + #13 + #10
      + "REDUZ TIPO         CLASSIF  NOME  E GRAU"
      + "\r\n\r\n" ; //#13 + #10 + #13 + #10;

      strCabecalho = strImprimePlanCont;
      //'220 Erro ao Geral Cabe�alho'
      return strCabecalho;

   }

   //======================================================================


  public int processarImpressaoBalancete(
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



    UParamFix paramfix     = new UParamFix();
    UCalamGeral calamgeral = new UCalamGeral();

    intPaginaCorrente = intFolhaInicial;
    String strLinhaDeFiltragemSQL = "";

 //   strDataInicial = obterDataInicial(conn, "/");
 //   strDataFinal   = obterDataFinal(conn, "/");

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
                                strLinhaDeFiltragemSQL);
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
      String strMontarCabecalho   = "";

      intPaginaCorrente = intPaginaInicial;
 
      intLinhaAtual  = intLinhaInicial ;
                       

      //------------------------------------------------------------------
      //conn = con;
      Connection conn = null;
      if(conn == null)
      try 
      {
        conn = SelectApp.connect();
        //ativarConexaoFirebird();
      } 
      catch(Exception ex) 
      {
        ex.printStackTrace();
      }

//      if(verSeTabelaPlanoContasVazio(conn) > 0)
//      {
//         //"206 A tabela PlanoDeContas est� vazia"
//         intErro = 206;
//         return intErro; 
//      }   
      //--------------------------------------------------------
//      intGrauMaximo = apurarGrauMaximoDaTabela(conn); 

      //-------------------Criar arquivo texto vazio ---------------------
      if(intTipoImpressora == 1)
      {
        try
        {
          fout = new FileOutputStream("Balncete.txt", false);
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
          System.out.println("erro ao fechar arquivo PlanCont.txt");
        }
      }
      //---------------------- Abrir arquivo de saida ---------------------     
      try
      {
        fout = new FileOutputStream("Balncete.txt", true);
      }
      catch(FileNotFoundException e)
      {
        //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
        intErro = 221;
        return(intErro);
      }
      //--------------------------------------------------------------------

      String strCabecalho = "";
     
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

      try  //processarLinha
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
          intLinhaAtual += 1;
          if(intLinhaAtual > intMaxLinhas || /*intPaginaCorrente == 1 ||*/  bolPrimeiraPagina == true)
          {
             strCabecalho = montarCabecalhoBalancete(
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

//===========================================================================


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
    //           stack.push(new Acumulado(
    //             intCodigoReduzido,
    //             ansNomeConta     ,                 
    //             ansCodContabil   ,
    //             intGrau          ,
    //             dblSaldInicDeb   ,
    //             dblSaldInicCred  ,
    //             dblMovDeb        ,
    //             dblMovCred       ,
    //             dblSaldFinDeb    , 
    //             dblSaldFinCred )  
    //             );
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
    //              Acumulado output = (Acumulado)stack.pop();

    //              intCodRedPop       = output.m_intCodRed      ;
    //              strNomeDaContaPop  = output.m_strNomeDaConta ;
    //              strCodContabilPoP  = output.m_strCodClassific;
    //              intGrauPop         = output.m_intGrau        ;
    //              dblSaldInicDebPop  = output.m_dblSaldInicDeb ;
    //              dblSaldInicCredPop = output.m_dblSaldInicCred;
    //              dblMovDebPop       = output.m_dblMovDeb      ;
    //              dblMovCredPop      = output.m_dblMovCred     ;
    //              dblSaldFinDebPop   = output.m_dblSaldFinDeb  ;
    //              dblSaldFinCredPop  = output.m_dblSaldFinCred ;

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
                  ansSaldoAnteriorPop = calamgeral.estofarTexto(ansSaldoAnteriorPop,"*",18, "A");
                  ansDebitoPop        = calamgeral.estofarTexto(ansDebitoPop,"*",18, "A");
                  ansCreditoPop       = calamgeral.estofarTexto(ansCreditoPop,"*",18, "A");
                  ansSaldoAtualPop    = calamgeral.estofarTexto(ansSaldoAtualPop,"*",18, "A");
                  //=============================================================================

                  ansLinha = ansCodRedPop + ansBarraVertical + "        ** TOTAL DE  "  + 
                    strNomeDaContaPop +
                    ansSaldoAnteriorPop + ansUmEspaco + ansDebitoPop + ansUmEspaco + 
                    ansCreditoPop + ansUmEspaco + ansSaldoAtualPop;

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
            ansLinha = ansCodRed + ansBarraVertical + ansCodContabil + ansUmEspaco + ansNomeConta +
                  ansSaldoAnterior + ansUmEspaco + ansDebito + ansUmEspaco + ansCredito + ansUmEspaco + ansSaldoAtual; // +  #13#10; //ansFimDeLinha;

          }
          //-------------------------------------------------------------------------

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
 //                 Acumulado output = (Acumulado)stack.pop();

 //                 intCodRedPop       = output.m_intCodRed      ;
 //                 strNomeDaContaPop  = output.m_strNomeDaConta ;
 //                 strCodContabilPoP  = output.m_strCodClassific;
 //                 intGrauPop         = output.m_intGrau        ;
 //                 dblSaldInicDebPop  = output.m_dblSaldInicDeb ;
 //                 dblSaldInicCredPop = output.m_dblSaldInicCred;
 //                 dblMovDebPop       = output.m_dblMovDeb      ;
 //                 dblMovCredPop      = output.m_dblMovCred     ;
 //                 dblSaldFinDebPop   = output.m_dblSaldFinDeb  ;
 //                 dblSaldFinCredPop  = output.m_dblSaldFinCred ;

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
          ansSaldoAnteriorPop = calamgeral.estofarTexto(ansSaldoAnteriorPop,"*",18, "A");
          ansDebitoPop        = calamgeral.estofarTexto(ansDebitoPop,"*",18, "A");
          ansCreditoPop       = calamgeral.estofarTexto(ansCreditoPop,"*",18, "A");
          ansSaldoAtualPop    = calamgeral.estofarTexto(ansSaldoAtualPop,"*",18, "A");
          //=============================================================================

          ansLinha = ansCodRedPop + ansBarraVertical + "        ** TOTAL DE  "  + 
             strNomeDaContaPop +
             ansSaldoAnteriorPop + ansUmEspaco + ansDebitoPop + ansUmEspaco + 
             ansCreditoPop + ansUmEspaco + ansSaldoAtualPop;

          ansLinha = ansCodRedPop + ansBarraVertical + "        ** TOTAL DE  "  + 
             strNomeDaContaPop +
             ansSaldoAnteriorPop + ansUmEspaco + ansDebitoPop + ansUmEspaco + 
             ansCreditoPop + ansUmEspaco + ansSaldoAtualPop;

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

  public String montarCabecalhoBalancete(  //31-03-2005
       Connection con,
       int    intPaginaCorrente,
       String strDataInicio,
       String strDataFim,
       int    intImprimeDataHoje,
       int    intTipoImpressora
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

     UParamFix   paramfix   = new UParamFix();
     UCalamGeral calamgeral = new UCalamGeral();

     FileOutputStream fout;

     //Viacao Vera Cruz S.A.                              BALANCETE         PERIODO DE 29/02/2000 ATE 29/02/2000       PAG.  1
     //
     //                               NOME                              SALDO ANTERIOR       DEBITOS        CREDITOS      SALDO ATUAL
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
 //    strDataInicial = obterDataInicial(conn, "/");  //PlanoContas.ansDataInic; 
     strAte         = " ATE ";
//     strDataFinal   = obterDataFinal(conn, "/");  //PlanoContas.ansDataFin;   //strDataFim;
     strPag         = "    PAG." ;
     strPulaLinha   = "\r\n";   //#13#10;
     strTitulosDeColunas = "                                  NOME                              SALDO ANTERIOR       DEBITOS        CREDITOS      SALDO ATUAL";

     String strDataHoje = calamgeral.obterDAtaDeHoje("/");

     if(intImprimeDataHoje == 0)
     {
       strMontarCabecalho = strPulaLinha + strPulaLinha + strNomeDaEmpresa 
           + strBalancete + strDataInicial + strAte
           + strDataFinal + strPag + strPaginaCorrente + strPulaLinha + strPulaLinha
           + strTitulosDeColunas + strPulaLinha + strPulaLinha;

       strCabecalho1Branco     = " ";
       strCabecalho2Empresa    = strNomeDaEmpresa + strBalancete + strDataInicial 
                                 + strAte  + strDataFinal + strPag + strPaginaCorrente;
       strCabecalho3BrancoData = " ";
       strCabecalho4Titulos    = strTitulosDeColunas;
       strCabecalho5Branco     = " ";
     }
     else
     {
       strMontarCabecalho = strPulaLinha + strNomeDaEmpresa + strBalancete 
           + strDataInicial + strAte
           + strDataFinal + strPag + strPaginaCorrente + strPulaLinha
           + "      (Impresso em " + strDataHoje + ")" + strPulaLinha
           + strTitulosDeColunas + strPulaLinha + strPulaLinha;

       strCabecalho1Branco     = " ";
       strCabecalho2Empresa    = strNomeDaEmpresa + strBalancete 
                                    + strDataInicial + strAte  + strDataFinal 
                                    + strPag + strPaginaCorrente;
       strCabecalho3BrancoData = "      (Impresso em "  + strDataHoje + ")";
       strCabecalho4Titulos    = strTitulosDeColunas;
       strCabecalho5Branco     = " ";
     }

     return strMontarCabecalho;  //intMontarCabecalho;

  } //Fim montarCabecalhoBalancete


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
       //System.out.println("Grau " + intResultado); 
       //System.out.println("Data " + new java.util.Date() + "\n");    
       //planoDeContas.zerarTodosOsCampos(conn);
       //planoDeContas.apurarSaldoInicialDebito(conn, "01.10.2000", "31.10.2000");  
       //planoDeContas.testeGroupBy(conn);

       //planoDeContas.zerarTodosOsCampos(conn);
       //planoDeContas.gravarDatasInicialeFinaldoPeriodo(conn, strDataInicial, strDataFinal); 
       //planoDeContas.apurarSaldoInicialDebito(conn, strDataInicial, strDataFinal);
       //planoDeContas.apurarMovimentoDebito(conn, strDataInicial, strDataFinal);
       //planoDeContas.apurarSaldoInicialCredito(conn, strDataInicial, strDataFinal);
       //planoDeContas.apurarMovimentoCredito(   conn, strDataInicial, strDataFinal);
       //planoDeContas.gerarPeriodoNovo( conn, strDataInicial, strDataFinal);
       //System.out.println("Grau m�ximo: " + planoDeContas.apurarGrauMaximoDaTabela(conn));
       //System.out.println("Filho: " + strCodigoContabil + " Pai: " + planoDeContas.determinarCodContabilPai(strCodigoContabil) );
       //System.out.println("Movimento Debito : " + planoDeContas.testarSomas(conn, 2, false) ); //SaldoOuMovimento: 1 inicial, 2 movdeb, 3 movcred, 4 final    
       //System.out.println("Movimento Credito: " + planoDeContas.testarSomas(conn, 3, false) ); //SaldoOuMovimento: 1 inicial, 2 movdeb, 3 movcred, 4 final    
    
       //System.out.println(planoDeContas.apurarSaldoFinalTotalContasAnaliticas(conn, "saldfindeb"));
       //System.out.println(planoDeContas.apurarSaldoFinalTotalContasAnaliticas(conn, "saldfincred"));

       //System.out.println(planoDeContas.apurarSaldoFinalTotalContasAnaliticas(conn, "saldfindeb", "12") ); 
       //System.out.println(planoDeContas.apurarSaldoFinalTotalContasAnaliticas(conn, "saldfincred", "12") );

       //String strSQLConsulta = "Select CODIGOREDUZIDO, CODIGODECLASSIFICACAO from planodecontas  where TIPODECONTA = 'A' and CODIGOREDUZIDO = 804 "; //4"; //
       //String strSQLConsulta = "Select count(CODIGOREDUZIDO) from planodecontas  where TIPODECONTA = 'A' and CODIGOREDUZIDO = 4"; //804 "; //
       //System.out.println(planoDeContas.contarLinhasTabelaPlanoDeContas(conn, strSQLConsulta) ); 

       //System.out.println(planoDeContas.zerarTodosCamposDeValorDoPlanoDeContas(conn));
       //System.out.println(planoDeContas.zerarTodosOsCampos(conn));

       //planoDeContas.gerarCorpoDoRelatorio(
       //  conn,
       //  "Select * from planodecontas  where (tipodeconta = 'R' or tipodeconta = 'A' or tipodeconta = 'T')  order by codigodeclassificacao " ,
       //  "60");
       //System.out.println(planoDeContas.cabecalho(conn, 60) );

       //planoDeContas.montarCabecalhoBalancete(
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

       planoDeContas.processarLinha(
                             conn        ,
                             0,  //int intValoresNules   ,
                             1,  //int intTipoImpressora ,
                             60, //int intMaxLinhas      ,
                             1,  //int intPaginaInicial  ,
                             1,  //int intImprimeDataHoje,
                             60, //1,  //int intLinhaInicial   ,
                             "01/09/2000",
                             "30/09/2000",
                             "select * from planodecontas order by codigodeclassificacao" );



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
     Connection conn = null;
     try
     {
       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
            conn = SelectApp.connect();
            //ConectarFirebird fireBird  = new ConectarFirebird();
            //conn = fireBird.abrirBD();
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