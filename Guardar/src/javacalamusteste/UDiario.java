package javacalamusteste;

//UDiario  03-02-2006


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


   public int gerarRazao(
     Connection  con
     String      strContasSelecionadas
     int         intCriterio   // 0= Todas as contas; 1= contas selecionadas
     int         intTipoImpressao // 1= em arquivo; 2= matricial; 3=grafica
     int         intMaxLinhas
     int         intMovimentoZero  // 0 = N�o; 1 = Sim;
     int         intAvancarPagina  // 0 = N�o; 1 = Sim;
     int         intImprimirHoje   // 0 = N�o; 1 = Sim;
                        )
   public String fazerScanning(String strTokenScanning)


   //------------------------ Delphi reformatado ---------------------------------------
   public boolean cabecalho(int intNumPag, boolean bolImprimeDataHoje,boolean bolPrimeiraPagina)
   public int copiarConta(
        String  strContaRazao   ,
        String  strCodRed       ,
        String  strSaldoInicial ,
        String  strSaldoFinal   ,
        String  strNomeDaConta  ,
        String  strDataInic     ,
        String  strDataFin      ,
        String  strLinhas       ,
        String  strCodigoDeBusca,
        String  strTextoDeBusca ,
        boolean bolMovZeroNao)
   public String fazerScanning(String strLinhaScanning)
   public int    filtrarLancamentosParaRazao(
        String  strContaRazao   ,
        String  strCodRed       ,
        String  strSaldoInicial ,
        String  strSaldoFinal   ,
        String  strNomeDaConta  ,
        String  strDataInic     ,
        String  strDataFin      ,
        String  strLinhas       ,
        String  strCodigoDeBusca,
        String  strTextoDeBusca ,
        boolean bolMovZeroNao   )
   public int   gerarCorpoDoRelatorio(String strLinhas,
                                  String  strCodigoDeBusca,
                                  String  strTextoDeBusca ,
                                  boolean bolMovZeroNao   )
   public int    impressoraGrafica(int intMaxLinhas, boolean bolImprimeDataHoje, boolean bolAvancarPagina)
   public int    impressoraMatricial(int intMaxLinhas, boolean bolImprimeDataHoje, boolean bolAvancarPagina)
   public int    impressoraArquivoTXT(int intMaxLinhas, boolean bolImprimeDataHoje, boolean bolAvancarPagina)
   public String recuperarTextoImpressao(int intMaxLinhas);

*/

public class UDiario
{
   static String etiqueta = "UDiario.java 05-05-2005";
   Connection conn = null;


   public UDiario() //Connection con )
   {
      /*
      conn = con;
      //String strConsultaSQL;
      //strConsultaSQL = "SELECT * FROM Lancamentos;";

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
      */

   }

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
      //----------------------------------------------------
      ULancamentos lancamentos = new ULancamentos();
      if(lancamentos.contarLinhasTabelaLancamentos(conn) < 1)
      {
        //JOptionPane.showMessageDialog(null,"A tabela Lancamentos est� vazia");
        //"408 A tabela de Lancamentos est� vazia"
        intErro = 408;
        return intErro;
      }
      //----------------------------------------------------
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

/*
          //---------------- Linhas do Diario --------------------------      

/*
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
*/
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


     UDiario razao = new UDiario(); //conec);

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
        
       UDiario diario = new UDiario();
       System.out.println(diario.gerarDiario(
         conec, //Connection  con           ,
         "01.08.2000", //String dataInicial        ,
         "31.08.2000", //String dataFinal          ,
         1,  //int    diarioNumero       ,
         2,  //int    folhaInicial       ,
         1,  //int    tipoImpressao      , // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
         60, //int    intMaxLinhas       ,  
         1,  //int    intImprimirDataHoje, // 0 = nao;         1 = sim;
         0 //int    intOrigem            // 0 = Lancamentos; 1 = LancamAux;
                        ) );

       //System.out.println(diario.montarCabecalhoRazao(
       //  conec, //Connection con,
       //  1 ,//int    intPaginaCorrente,
       //  "01.08.2000",//String strDataInicio,
       //  "31.08.2000",//String strDataFim,
       //  1,//int    intDiarioNumero,
       //  1,//int    intImprimeDataHoje, //intImprimirHoje,   // 0 = nao;         1 = sim; 
       //  1 //int    intTipoImpressora // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
       //  ) );


  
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




} //Fim class URazao

//########################## DELPHI #################################
/*
type
  TRazao = Class
  private
{    FstrContaRazao    : AnsiString;
    FlngCodRed        : Integer; //Long
    FcurSaldoInicial  : Currency; //As Double
    FcurSaldoFinal    : Currency; //As Double
    FstrGerarAntes    : AnsiString; // As String
    FstrNomeDaConta   : AnsiString; //
    FstrFileName      : AnsiString; // As String
    FintContaArquivos : Integer; //As Integer
    FintNumPag        : Integer;
    FintContaLinhas   : Integer;
    FPrimeiraPagina   : Integer;
    FintPagAnt        : Integer;
//    FintMaxLinhas     : Integer;
    FstrNomeEmpresa   : AnsiString;
    FstrTexto         : AnsiString;
    FintTogleAjuda    : Integer;
    FstrPrecisaGerar  : AnsiString;
}
  protected

  public
   //intContaItens: Integer;

{   FMyFile: TextFile;
   constructor Create;
   //----------------------------------------------------------------
   property strContaRazao    : AnsiString  read FstrContaRazao    write FstrContaRazao ;
   property lngCodRed        : Integer     read FlngCodRed        write FlngCodRed ;
   property curSaldoInicial  : Currency    read FcurSaldoInicial  write FcurSaldoInicial ;
   property curSaldoFinal    : Currency    read FcurSaldoFinal    write FcurSaldoFinal ;
   property strGerarAntes    : AnsiString  read FstrGerarAntes    write FstrGerarAntes ;
   property strNomeDaConta   : AnsiString  read FstrNomeDaConta   write FstrNomeDaConta ;
   property strFileName      : AnsiString  read FstrFileName      write FstrFileName ;
   property intContaArquivos : Integer     read FintContaArquivos write FintContaArquivos ;
   property intNumPag        : Integer     read FintNumPag        write FintNumPag ;
   property intContaLinhas   : Integer     read FintContaLinhas   write FintContaLinhas ;
   property PrimeiraPagina   : Integer     read FPrimeiraPagina   write FPrimeiraPagina ;
   property intPagAnt        : Integer     read FintPagAnt        write FintPagAnt ;
//   property intMaxLinhas     : Integer     read FintMaxLinhas     write FintMaxLinhas ;
   property strNomeEmpresa   : AnsiString  read FstrNomeEmpresa   write FstrNomeEmpresa ;
   property strTexto         : AnsiString  read FstrTexto         write FstrTexto ;
   property intTogleAjuda    : Integer     read FintTogleAjuda    write FintTogleAjuda ;
   property strPrecisaGerar  : AnsiString  read FstrPrecisaGerar  write FstrPrecisaGerar ;
}
   //------------------------------------------------------------------------------

   function  Cabecalho(intNumPag: Integer; bolImprimeDataHoje: Boolean; bolPrimeiraPagina: Boolean):  AnsiString;
   function  CopiarConta(
        strContaRazao: AnsiString;
        strCodRed    : AnsiString;
        strSaldoInicial,
        strSaldoFinal: AnsiString;
        strNomeDaConta,
        strDataInic,
        strDataFin: AnsiString;
        strLinhas       : AnsiString;
        strCodigoDeBusca: AnsiString;
        strTextoDeBusca : AnsiString;
        bolMovZeroNao   : Boolean ): Integer;
   function  FazerScanning(varLinhaScanning: AnsiString): AnsiString;
   function  FiltrarLancamentosParaRazao(
        strContaRazao   : AnsiString;
        strCodRed       : AnsiString;
        strSaldoInicial : AnsiString;
        strSaldoFinal   : AnsiString;
        strNomeDaConta  : AnsiString;
        strDataInic     : AnsiString;
        strDataFin      : AnsiString;
        strLinhas       : AnsiString;
        strCodigoDeBusca: AnsiString;
        strTextoDeBusca : AnsiString;
        bolMovZeroNao   : Boolean   ): Integer;
   function GerarCorpoDoRelatorio(strLinhas:        AnsiString;
                                  strCodigoDeBusca: AnsiString;
                                  strTextoDeBusca : AnsiString;
                                  bolMovZeroNao   : Boolean): Integer;
   function  ImpressoraGrafica(intMaxLinhas: Integer; bolImprimeDataHoje: Boolean; bolAvancarPagina: Boolean): Integer;
   function  ImpressoraMatricial(intMaxLinhas: Integer; bolImprimeDataHoje: Boolean; bolAvancarPagina: Boolean): Integer;
   function  ImpressoraArquivoTXT(intMaxLinhas: Integer; bolImprimeDataHoje: Boolean; bolAvancarPagina: Boolean): Integer;
   function  RecuperarTextoImpressao(intMaxLinhas: Integer): AnsiString;

end;


implementation
uses SysUtils, UCalamGeral, UPlanoContas, DataModule2AuxiliarCLX, SqlExpr,
  UParamVar, ULancamentos, DataModule1BasicoCLX, QPrinters, Types;
{ TRazao }


//------------------------------------------------------------------------------
function TRazao.Cabecalho(
  intNumPag: Integer;
  bolImprimeDataHoje: Boolean;
  bolPrimeiraPagina: Boolean): AnsiString;
var
  strImprimeRazao: AnsiString;

begin
    Cabecalho := ''; //0;
    strImprimeRazao := '';

    if bolPrimeiraPagina = false then
    begin
       strImprimeRazao := strImprimeRazao + #12;
    end;

    strImprimeRazao :=  strImprimeRazao
    + #13 + #10
    + DataModule1Basico.ClientDataSetParamFixos.FieldByName('nomeempresa').AsString
    + StringOfChar(' ', 30)
    + '  RAZAO  '   + StringOfChar('.', 15)
    + 'PERIODO DE ' + DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('datainic').AsString
    + ' ATE '       + DataModule1AuxiliarCLX.ClientDataSetPlanContAux.FieldByName('datafin').AsString
    + StringOfChar('.', 7) + 'PAG. '
    + IntToStr(intNumPag) + #13 + #10; // + #13 + #10

    if bolImprimeDataHoje = true then
    begin
      strImprimeRazao := strImprimeRazao + DateToStr(Date) + #13 + #10;
    end
    else
    begin
      strImprimeRazao := strImprimeRazao +  #13 + #10;
    end;

    strImprimeRazao := strImprimeRazao
    + '...DATA...'
    + StringOfChar('.',10) + 'HISTORICO'
    + StringOfChar('.',31) + 'CONTRAPARTIDA'
    + StringOfChar('.', 1) + 'CHAVE'
    + StringOfChar('.',10) + 'DEBITO'
    + StringOfChar('.', 9) + 'CREDITO'
    + StringOfChar('.',11) + 'SALDO'
    + #13 + #10 + #13 + #10;

    Cabecalho := strImprimeRazao;
    //'220 Erro ao Geral Cabe�alho'

end;

function TRazao.CopiarConta(
   strContaRazao: AnsiString;
   strCodRed    : AnsiString;
   strSaldoInicial,
   strSaldoFinal: AnsiString;
   strNomeDaConta,
   strDataInic,
   strDataFin      : AnsiString;
   strLinhas       : AnsiString;
   strCodigoDeBusca: AnsiString;
   strTextoDeBusca : AnsiString;
   bolMovZeroNao   : Boolean  ): Integer;

var
  ArquivoTexto     : TextFile;

  dtaData          : AnsiString;
  strHistorico     : AnsiString;
  lngContraPartida : Integer;
  strContraPartida : AnsiString;
  lngClave         : Integer;
  strClave         : AnsiString;
  varDebito        : Currency; //As Variant
  strDebito        : AnsiString;
  varCredito       : Currency; //As Variant
  strCredito       : AnsiString;
  varSaldo         : Currency; //As Variant
  strSaldo         : AnsiString;
  strLetraDC       : AnsiString;
  intTamCampo      : Integer; //AnsiString; //?
  strDeb_Cred      : AnsiString;
  varTempor        : Currency; //As Variant
  strLado          : AnsiString;
  strHistLongo     : AnsiString;
  strRazao         : AnsiString;
  lngCodRed        : Integer;

  strDataGuardada  : AnsiString;
  strDataCopiada   : AnsiString;
  strDataEmBranco  : AnsiString;
  strLocaliza      : AnsiString;
  strImprimeRazao  : AnsiString;
  varSaldoInicial  : Currency;

  intCodRed:    Integer;
  intMaxLinhas: Integer;
  strSaldoAntTempor: AnsiString;
  intI:         Integer;
  strCarac:     AnsiString;
  intLen:       Integer;

  Const intTamData          = 10;
  Const intTamHistor        = 54;
  Const intTamConta         = 40;
  Const intTamContraPartida = 6 ;
  Const intTamClave         = 6 ;
  Const intTamMoeda         = 16; //15;

begin
  CopiarConta      := 0;
  strDataEmBranco  := '          ';
  strLocaliza      := '';

  dtaData          := '';
  strHistorico     := '';
  lngContraPartida := 0;
  strContraPartida := '';
  lngClave         := 0;
  strClave         := '';
  varDebito        := 0;
  strDebito        := '';
  varCredito       := 0;
  strCredito       := '';
  //varSaldo         := 0;
  strSaldo         := '';
  strDeb_Cred      := 'X';
  strLetraDC       := '';
  varTempor        := 0;
  strLado          := '';
  strHistLongo     := 'N';
  //intNumPag       := 0;

  intTamCampo      := 0;
  //varSaldo = dblSaldoInicial
  strImprimeRazao  := '';

//AssignFile(ArquivoTexto,'RazaoMatric.txt');
//Rewrite(ArquivoTexto);
//Writeln(ArquivoTexto,strLinhaSql);
//CloseFile(ArquivoTexto);

  strRazao := '';

  strDataGuardada := '01/01/1981';
  strDataCopiada  := '01/01/1981';
  //.....................................
  intMaxLinhas := StrToInt(strLinhas);

  if intMaxLinhas = 60 then
  begin
    AssignFile(ArquivoTexto,'RazaoCorpo.txt'); //RazaoMatric.txt');
  end
  else
  begin
    if intMaxLinhas > 60 then
    begin
      AssignFile(ArquivoTexto,'RazaoCorpo.txt'); //RazaoGrafic.txt');
    end
    else
    begin
      //'24. MaxLinhas � menor do que 60'
      CopiarConta := 24;
      Exit;
    end;
  end;

  //AssignFile(ArquivoTexto,'RazaoMatric.txt');
  Append(ArquivoTexto); //TATU

  //---------------------- Titulo da conta -------------------------------------
  varSaldo := StrToCurr(strSaldoInicial);             //ottto

  if Copy(Trim(strSaldoInicial),1,1) = '-' then
  begin
    strLetraDC := 'C';
    intLen := Length(Trim(strSaldoInicial));
    strSaldoAntTempor := '';
    for intI := 2 to intLen do
    begin
      strCarac := Copy(strSaldoInicial,intI,1);
      strSaldoAntTempor := strSaldoAntTempor + strCarac;
    end;
    strSaldoInicial := strSaldoAntTempor;
  end
  else
  begin
    strLetraDC := 'D';
  end;

  //Format('%16.2n', [varDebito]);
  strRazao := '';
  strRazao := #13 + #10;

  strRazao := strRazao
  + 'CONTA:    '
  + strCodRed   //IntToStr(lngCodRed)
  + '   ' + strContaRazao
  + '        ' + strNomeDaConta
  + #13 + #10;

   strRazao := strRazao
   + #13 + #10;

   strRazao := strRazao
   + '           '
   + 'SALDO ANTERIOR'
   + StringofChar('.',89) //7)
   + Format('%16.2n', [StrToCurr(strSaldoInicial)]) //strSaldoInicial
   + ' ' + strLetraDC
   + #13 + #10;

   //strRazao := strRazao
   //+ #13 + #10;

   //Put #1, , strRazao
   Writeln(ArquivoTexto,strRazao);
   strRazao := '';
   //'=============================================

  //--------------------- corpo da conta ---------------------------------------
  DataModule1AuxiliarCLX.ClientDataSetLancamSecund.First;

  while DataModule1AuxiliarCLX.ClientDataSetLancamSecund.Eof = false do
  begin
    dtaData          := '';
    strHistorico     := '';
    lngContraPartida := 0;
    strContraPartida := '';
    lngClave         := 0;
    strClave         := '';
    varDebito        := 0;
    strDebito        := '';
    varCredito       := 0;
    strCredito       := '';
    strSaldo         := '';
    strDeb_Cred      := 'X';
    strLetraDC       := '';
    varTempor        := 0;
    strLado          := '';
    strHistLongo     := 'N';

    dtaData := Trim(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('datalancam').AsString);

    //'......................... 17/09/2002
    strDataGuardada := strDataCopiada;
    strDataCopiada  := dtaData;
    //'-------------- historico ---------------------------
    //'Lembrar: quanto o comprimento do texto for > 54 <==<<
    intTamCampo := 0;

    If DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('codigohistorico').AsInteger = 0 Then
    begin
      strHistorico := Trim(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('complemento').AsString);
    end
    Else
    begin
      strHistorico := Trim(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('textocodigohistorio').AsString)
         + ' ' + Trim(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('complemento').AsString);
    End;

    intTamCampo := intTamHistor - Length(strHistorico);
    If intTamCampo >= 0 Then
    begin
      strHistorico := strHistorico + StringOfChar('.', intTamCampo); //String(intTamCampo, ".");
    end
    Else
    begin
      strHistLongo := 'S';
      //'---------------------------------------------
      //'>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
      strRazao := '';
      //GoSub avancaLinha
      If strDataGuardada = strDataCopiada Then
      begin
        strRazao := strDataEmBranco
        + '|' + Copy(strHistorico, 1, 54)
        + '|';// + #13 + #10;
{        Put #1, , strRazao }
        Writeln(ArquivoTexto,strRazao);
        strRazao := ''
      end
      Else //'Antigo mantido 17/09/2002
      begin
        strRazao := dtaData //CDate(dtaData)
         +  '|' + Copy(strHistorico, 1, 54)
         +  '|';// + #13 + #10;
{        Put #1, , strRazao }
        Writeln(ArquivoTexto,strRazao);
        strRazao := '';
      End;
      //'>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>

      strHistorico := Copy(strHistorico, 55, 108);
      intTamCampo := intTamHistor - Length(strHistorico);
      //.........................
      intTamCampo := intTamHistor - Length(strHistorico);
      If intTamCampo >= 0 Then
      begin
        strHistorico := strHistorico + StringOfChar('.',intTamCampo);
      End;
      //'........................
    End;// If
    //'--------------- contra partida -----------------------
    //'Primeira Formula = direto
    //'Quarta Formula = campo naoprimeiraformula e asterisco
    lngCodRed := StrToInt(strCodRed);
    If lngCodRed = DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('debitoreduzido').AsInteger Then
    begin
      strDeb_Cred := 'D';
      If Trim(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('creditolongo').AsString) = '*' Then
      begin
        strContraPartida := '*' + Trim(IntToStr(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('naoprimeiraFormula').AsInteger));
      end
      Else
      begin
        strContraPartida := Trim(IntToStr(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('creditoreduzido').AsInteger));
      End;
    end
    Else
    begin
      If lngCodRed = DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('creditoreduzido').AsInteger Then
      begin
        strDeb_Cred := 'C';
        If Trim(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('debitolongo').AsString) = '*' Then
        begin
          strContraPartida := '*' + Trim(IntToStr(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('naoprimeiraFormula').AsInteger));
        end
        Else
        begin
          strContraPartida := Trim(IntToStr(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('debitoreduzido').AsInteger));
        End;
      end
      Else
      begin
        strRazao := 'Erro - Impossivel continuar gerar o Razao: Vide, em Lan�amentos, a clave ' + IntToStr(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('clave').AsInteger) +
                    ' onde o Codigo Reduzido n�o corresponde ao Codigo de Classifica��o do Plano de Contas, no D�bito ou no Cr�dito';
        Writeln(ArquivoTexto,strRazao);
        strDeb_Cred := 'X';
        CloseFile(ArquivoTexto);
        Exit;
      End
    End;
    intTamCampo := 0;
    intTamCampo := intTamContraPartida - Length(strContraPartida);
    If intTamCampo > 0 Then
    begin
      strContraPartida := StringOfChar(' ',intTamCampo) + strContraPartida;
    end
    Else
    begin
      strContraPartida := strContraPartida; //?
    End;

    //------------- Clave --------------------------------
    strClave    := Trim(IntToStr(DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('clave').AsInteger));
    intTamCampo := intTamClave - Length(strClave);
    strClave    := StringOfChar(' ',intTamCampo) + strClave;
    //'----------- Debito e Credito ------------------------

    If strDeb_Cred = 'D' Then
    begin
      varDebito  := DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('valordebito').AsCurrency;
      varCredito := 0;
    end
    Else
    begin
      If strDeb_Cred = 'C' Then
      begin
        varDebito  := 0;
        varCredito := DataModule1AuxiliarCLX.ClientDataSetLancamSecund.FieldByName('valorcredito').AsCurrency;
      end
      Else
      begin
         strRazao := 'Erro Impossivel: Deb_Cred = ' + strDeb_Cred;
         Writeln(ArquivoTexto,strRazao);
         CloseFile(ArquivoTexto);
         Exit;
      End;
    End;
    //' 16/02/2000 mudar aqui para nao aparecer 0,00 - idem impressora grafica
    If varDebito = 0 Then
    begin
       strDebito := ' ';
    end
    Else
    begin
       strDebito := Format('%16.2n', [varDebito]); //Format(varDebito, "Standard")
    End;

    intTamCampo := 0;
    intTamCampo := intTamMoeda - Length(strDebito);
    strDebito   := StringOfChar(' ',intTamCampo) + strDebito;
    If varCredito = 0 Then
    begin
      strCredito := ' ';
    end
    Else
    begin
      strCredito := Format('%16.2n', [varCredito]);
    End;

    intTamCampo := 0;
    intTamCampo := intTamMoeda - Length(strCredito);
    strCredito := StringOfChar(' ',intTamCampo) + strCredito;
    //------------------ Saldos  e letra D ou C ----------
    varSaldo := varSaldo + varDebito - varCredito;
    If (Copy(strContaRazao, 1, 1) = '1') Or
       (Copy(strContaRazao, 1, 1) = '3') Or
       (Copy(strContaRazao, 1, 1) = '5') Or
       (Copy(strContaRazao, 1, 1) = '7') Or
       (Copy(strContaRazao, 1, 1) = '9') Then
    begin
       strLado := 'A';
       If varSaldo >= 0 Then
       begin
         strLetraDC := 'D'
       end
       Else
       begin
         strLetraDC := 'C';
       End;
    end
    Else
    begin
       strLado := 'P';
       If varSaldo >= 0 Then
       begin
         strLetraDC := 'D';
       end
       Else
       begin
         strLetraDC := 'C';
       End;
    End;
    varTempor   := varSaldo;
    If strLado  = 'P' Then
    begin
      varTempor := varTempor * -1;
    End;

    strSaldo    := Format('%16.2n', [varTempor]);
    intTamCampo := 0;
    intTamCampo := intTamMoeda - Length(strSaldo);
    strSaldo    := StringOfChar(' ',intTamCampo) + strSaldo;

    //'====================== formar texto =================
    If strHistLongo = 'S' Then
    begin
      strHistLongo := 'N';
      strRazao := '';
      //'.....................................
      strRazao := StringOfChar(' ',10)
           + '|' + strHistorico
           + '|' + strContraPartida
           + '|' + strClave
           + '|' + strDebito
           + '|' + strCredito
           + '|' + strSaldo
           + ' ' + strLetraDC
           + '|';
           //+ #13 + #10;
{      Put #1, , strRazao}
      Writeln(ArquivoTexto,strRazao);
      strRazao := '';
      //'GoSub avancaLinha
      //'>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
    end
    Else
    begin
      strRazao := '';
      //'.....................................
      If strDataGuardada = strDataCopiada Then
      begin
        strRazao := strDataEmBranco
           + '|' + strHistorico
           + '|' + strContraPartida
           + '|' + strClave
           + '|' + strDebito
           + '|' + strCredito
           + '|' + strSaldo
           + ' ' + strLetraDC
           + '|';
           //+ #13 + #10;
      end
      Else
      begin
        //'-------------- texto original anterior
        strRazao := dtaData //CDate(dtaData)
           + '|' + strHistorico
           + '|' + strContraPartida
           + '|' + strClave
           + '|' + strDebito
           + '|' + strCredito
           + '|' + strSaldo
           + ' ' + strLetraDC
           + '|';
           //+ #13 + #10;
      End;
{      Put #1, , strRazao }
      Writeln(ArquivoTexto,strRazao);
      strRazao := '';
      //'>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>

    End;
    //'--------------------------------------
    DataModule1AuxiliarCLX.ClientDataSetLancamSecund.Next;
   End; //Wend

//******************************************************************************

   CloseFile(ArquivoTexto);


  //'----------------------------------------------------
  //Printer.KillDoc
  //Exit Sub
  (*
  //'------------------- avancaLinha
  avancaLinha:
  intContaLinhas = intContaLinhas + 1
  If intContaLinhas > intMaxLinhas Or _
     PrimeiraPagina = 1 Then

    intContaLinhas = 0
      'GoSub cabecalho
    '===================================================
    intNumPag = intNumPag + 1
     '>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
    ''strRazao = ""
     If PrimeiraPagina = 1 Then
        PrimeiraPagina = 0
        strRazao = strRazao & Chr(13) & Chr(10)
     Else
       If intMaxLinhas = 60 Then
         strRazao = strRazao & Chr(12) & Chr(13) & Chr(10)
       Else
         strRazao = strRazao & Chr(13) & Chr(10)
       End If

     End If

     strRazao = strRazao _
     & strNomeEmpresa _
     & String(5, " ") _
     & "  RAZAO  " & String(15, " ") _
     & "PERIODO DE " & CDate(datPlanCont.Recordset("datainic")) _
     & " ATE " & CDate(datPlanCont.Recordset("datafin")) _
     & String(7, " ") & "PAG. " _
     & Str(intNumPag) & Chr(13) & Chr(10) _
     & Chr(13) & Chr(10) _
     & "   DATA   " _
     & String(10, " ") & "HISTORICO" _
     & String(31, " ") & "CONTRAPARTIDA" _
     & String(1, " ") & "CHAVE" _
     & String(10, " ") & "DEBITO" _
     & String(9, " ") & "CREDITO" _
     & String(11, " ") & "SALDO" & Chr(13) & Chr(10) _
     & Chr(13) & Chr(10)

     Put #1, , strRazao
     strRazao = ""
     '>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
     If PrimeiraPagina = 0 Then
       If intMaxLinhas = 60 Then
          intContaLinhas = 6
       Else
          intContaLinhas = 5
       End If
     Else
       intContaLinhas = 5
     End If

  '===================================================
  End If
*)

*/