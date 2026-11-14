package javacalamusteste;

//LancamentosMultiplosGui 23-01-2006 Dialog
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

//..............................
import java.util.*;
import java.io.*;
import java.text.*;
import java.util.Date;
import java.sql.*;
import javacalamusteste.LancamentosGui.Balancete;
import javacalamusteste.LancamentosGui.MostrarTabelaDeLancamentos;
import javacalamusteste.LancamentosGui.MyOwnFocusTraversalPolicy;
import javacalamusteste.LancamentosGui.NovoPeriodo;
import javacalamusteste.LancamentosGui.Razao;
import javacalamusteste.LancamentosGui.Voltar2;

import javax.swing.event.*;
import javax.swing.plaf.basic.BasicComboBoxUI.KeyHandler;
import javax.swing.table.*;

//..............................


/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0

  public void  Achar()                                           //F3
  public class AlterarData extends AbstractAction                //Alt+A
  public void  alterarLancamento()                               //F6
  public void  anterior()                                        //Page Up
  public class Balancete extends AbstractAction                  //Alt+B
  public void  bloquearCampos()                                  //
  public void  cancelarLancamento()                              //F7
  public void  consultarContas()                                 //F2
  public void  desBloquearCampos()                               //
  public void  excluirLancamento()                               // F9
  public void  fim()                                             //End
  public void  gravarLancamento()                                //F8
  public class ExcluirPartidaMultipla extends AbstractAction     //Alt+X
  public class GravarPartidaMultipla extends AbstractAction      //Alt+G
  public class Historicos extends AbstractAction                 //Alt+H
  public void  incluirLancamento()                               //F5
  public void  inicio()                                          //Home
  public class MostrarTabelaDeLancamentos extends AbstractAction //ok L
  public class NovoPeriodo extends AbstractAction                //Alt+N
  public class PlanoDeContas extends AbstractAction              //Alt+C
  public class Razao extends AbstractAction                      //Alt+R
  public void  seguinte()                                        //Page Down
  public void  voltar()                                          // F4
  public class Voltar2 extends AbstractAction                    // Alt+V

  jtxfDataDoLancamento
  jtxfClave
  jtxfCodRedDebito
  jtxfCodContabilDebito
  jtxfNomeContaDebito
  jtxfCodRedCredito
  jtxfCodContabilCredito
  jtxfNomeContaCredito
  jtxfValorPartida
  jtxfCodigoHistorico
  jtxfTextoHistorico
  jtxfComplemento
  jtxfVlrAcumuladoDebito
  jtxfVlrAcumuladoCredito
  jtxNaoPrimeiraFormula
  jtxfDiferenca
  jtxfConsultar


 */

public class LancamentosMultiplosGui extends JDialog //JFrame 
{
  LancamauxTableData     m_dataLancAux = new LancamauxTableData();

//  private Action MostrarTabelaDeLancamentos = new MostrarTabelaDeLancamentos();
//  private Action Voltar2                    = new Voltar2();
//  private Action Balancete                  = new Balancete();
//  private Action NovoPeriodo                = new NovoPeriodo();
//  private Action Razao                      = new Razao();
//  private Action PlanoDeContas              = new PlanoDeContas();
//  private Action Historicos                 = new Historicos();
//  //private Action Molde                      = new Molde();
//  //private Action AlterarData                = new AlterarData(); 
//  //private Action ExcluirPartidaMultipla     = new ExcluirPartidaMultipla();
//  private Action GravarPartidaMultipla      = new GravarPartidaMultipla();


  String strConsultaSQL = "";

  int intPosicao        = 0;
  int intPosicaoAnt     = 0;
  int intStatus         = 0;


  //------------------------------------


  JPanel contentPane;
  JPanel jpnlNavegar = new JPanel();
  JPanel jPanel2 = new JPanel();
  JPanel jPanel3 = new JPanel();
  JPanel jPanel4 = new JPanel();
  Border border1;
  Border border2;
  Border border3;
  Border border4;
  TitledBorder titledBorder1;
  JButton jbtnInicio = new JButton();
  JButton jbtnAnterior = new JButton();
  JButton jbtnSeguinte = new JButton();
  JButton jbtnFim = new JButton();

  JLabel jlblPartidaMultipla = new JLabel();

  JButton jbtnGravarPartidaMultipla    = new JButton();
  JButton jbtnIncluir  = new JButton();
  JButton jbtnAlterar  = new JButton();
  JButton jbtnExcluir  = new JButton();
  JButton jbtnCancelar = new JButton();
  JButton jbtnGravar   = new JButton();
  JButton jbtnVoltar   = new JButton();
  JButton jbtnMostrarTabelaLancamentos = new JButton();

  JLabel jlblDataDoLancamento = new JLabel();
  JLabel jlblClave            = new JLabel();

  JTextField jtxfDataDoLancamento = new JTextField();
  JTextField jtxfClave = new JTextField();

  Border border5;
  Border border6;
  Border border7;
  JLabel jlblCodigoReduzido = new JLabel();
  JLabel jlblCodigoDoPlanoDeContas = new JLabel();
  JTextField jtxfCodRedDebito = new JTextField();
  JTextField jtxfCodContabilDebito = new JTextField();
  JTextField jtxfNomeContaDebito = new JTextField();
  JTextField jtxfCodRedCredito = new JTextField();
  JTextField jtxfCodContabilCredito = new JTextField();
  JTextField jtxfNomeContaCredito = new JTextField();
  JLabel jlblDebito = new JLabel();
  JLabel jlblCredito = new JLabel();
  JLabel jlblValor = new JLabel();
  JLabel jlblCodigoDoHistorico = new JLabel();
  JLabel jlblComplemento = new JLabel();

  JLabel jlblModoMolde   = new JLabel();

  JTextField jtxfValorPartida = new JTextField();
  JTextField jtxfCodigoHistorico = new JTextField();
  JTextField jtxfTextoHistorico = new JTextField();
  JTextField jtxfComplemento = new JTextField();
  JPanel jpnlStatus = new JPanel();
  Border border8;
  JLabel jlblStatus = new JLabel();
  JLabel jlblValorDebito = new JLabel();
  JLabel jlblValorCredito = new JLabel();
  JLabel jlblValoresAcumulados = new JLabel();
  JLabel jlblNaoPrimeiraFormula = new JLabel();
  JTextField jtxfVlrAcumuladoDebito = new JTextField();
  JTextField jtxfVlrAcumuladoCredito = new JTextField();
  JTextField jtxNaoPrimeiraFormula = new JTextField();
  JTextField jtxfDiferenca = new JTextField();
  JLabel jlblDif = new JLabel();
  JButton jbtnHistoricos = new JButton();
  JButton jbtnPlanoDeContas = new JButton();
  JButton jbtnRazao = new JButton();
  JButton jbtnNovoPeriodo = new JButton();
  JButton jbtnConsultarContas = new JButton();
  JButton jbtnBalancete = new JButton();
  JButton jButton1 = new JButton();
  JPanel jpnlConsultar = new JPanel();
  Border border9;
  TitledBorder titledBorder2;
  JTextField jtxfConsultar = new JTextField();
  JButton jbtnAchar = new JButton();
  JButton jbtnVoltar2 = new JButton();

  long   lngCodigoNPF           = 0;
 
  long   lngAuxCOdigoNPF        = 0;
  long   lngAuxClave            = 0;
  String strAuxDataLancam       = "";
  long   lngAuxDebitoReduzido   = 0;
  long   lngAuxCreditoReduzido  = 0;
  double dblAuxValor            = 0;
  int    intAuxCodigoHistorico  = 0; 
  String strAuxComplemento      = "";
  
  String strClaveAux             = "";
  String strDataLamcamAux        = "";
  String strDebitoReduzidoAux    = "";
  String strDebitoLongoAux       = "";
  String strCreditoReduzidoAux   = "";
  String strCreditoLongoAux      = "";
  String strValorDebitoAux       = "";
  String strValorCreditoAux      = "";
  String strCodigoHistoricoAux   = "";
  String strComplementoAux       = "";
  String strNaoPrimeiraAux       = "";
  String strNomeContaDebitoAux   = "";
  String strNomeContaCreditoAux  = "";
  String strTextoCodHistoricoAux = "";
  String strValorPartidaAux      = "";

  long   lngClaveMaxima          = 0;
  long   lngClaveMaximaAux       = 0; 

  long   lngCodigoNaoPrimeiraFormulaFixo = 0;
  String strCodigoNaoPrimeiraFormulaFixo = "";

  String strDataJava  = "";
  String strPeriodoInicio = "";
  String strPeriodoFim    = "";

  Connection conn       = null;
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy;
/*
  //== 1A === JDialog =====S� PARA TESTES ===== sem con ===============================
  public LancamentosMultiplosGui(JDialog f, String title, String message,long lngCNPF, String strIncioDoPeriodo, String strFimDoPeriodo)   
  {
    super(f, title, true);
    strMensagem = message;
    ULancamentos   lancamentos = new ULancamentos();

    strPeriodoInicio = strIncioDoPeriodo;
    strPeriodoFim    = strFimDoPeriodo;

      //========================================================
      //---------------------- Acessando o Firebird -----------------------
      if(conn == null)
      try 
      {
        ativarConexaoFirebirdLancamentos();
      }  //Fim Try
      catch(Exception ex)  //SQLException ex) //
      {
        System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
        ex.printStackTrace();
      }
      //--------------------------------------------------------
      //======================================================== 

    lngClaveMaxima = lancamentos.obterClaveMaximaDaTabelaLancamentos(conn);
    lngClaveMaximaAux = lngClaveMaxima;

    lngCodigoNPF = lngCNPF;
    lngCodigoNaoPrimeiraFormulaFixo = lngCNPF; 
    strCodigoNaoPrimeiraFormulaFixo = Long.toString(lngCNPF);

    //-----------------------------------------
    executarLancamentosMultiplosGui(conn);
    //-----------------------------------------

  }
  // ----- 1B --- Frame ------ S� PARA TESTES ------ sem con ---------------------
  public LancamentosMultiplosGui(Frame f, String title, String message,long lngCNPF, String strIncioDoPeriodo, String strFimDoPeriodo) 
  {
    super(f, title, true);
    strMensagem = message;
    ULancamentos   lancamentos = new ULancamentos();

    strPeriodoInicio = strIncioDoPeriodo;
    strPeriodoFim    = strFimDoPeriodo;

      //========================================================
      //---------------------- Acessando o Firebird -----------------------
      if(conn == null)
      try 
      {
        ativarConexaoFirebirdLancamentos();
      }  //Fim Try
      catch(Exception ex)  //SQLException ex) //
      {
        System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
        ex.printStackTrace();
      }
      //--------------------------------------------------------
      //======================================================== 

    lngClaveMaxima = lancamentos.obterClaveMaximaDaTabelaLancamentos(conn);
    lngClaveMaximaAux = lngClaveMaxima;

    lngCodigoNPF = lngCNPF;
    lngCodigoNaoPrimeiraFormulaFixo = lngCNPF; 
    strCodigoNaoPrimeiraFormulaFixo = Long.toString(lngCNPF);
    //---------------------------------------
    executarLancamentosMultiplosGui(conn);
    //---------------------------------------


  } //Fim 1B
*/

  //-- 2A --- JDialog -- Usado para excluir um lancamento de Registro Multiplo --------------
  public LancamentosMultiplosGui(JDialog f, String title, String message,Connection con, long lngCNPF, String strIncioDoPeriodo, String strFimDoPeriodo) 
  {
    super(f, title, true);
    strMensagem = message;
    ULancamentos   lancamentos = new ULancamentos();
    ULancamAux     lancamaux   = new ULancamAux();

    lngClaveMaxima = lancamentos.obterClaveMaximaDaTabelaLancamentos(conn);
    lngClaveMaximaAux = lngClaveMaxima;

    strPeriodoInicio = strIncioDoPeriodo;
    strPeriodoFim    = strFimDoPeriodo;    

    conn = con;
    //========================================================
    //---------------------- Acessando o Firebird -----------------------
    if(conn == null)
    try 
    {
//      ativarConexaoFirebirdLancamentos();
    }  
    catch(Exception ex)  //SQLException ex) //
    {
      System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
      ex.printStackTrace();
    }
    //--------------------------------------------------------
    //======================================================== 

    lngCodigoNPF = lancamaux.obterCNPFDeUmRegistroDeLancamaux(conn);
    lngCodigoNaoPrimeiraFormulaFixo = lancamaux.obterCNPFDeUmRegistroDeLancamaux(conn);
    strCodigoNaoPrimeiraFormulaFixo = Long.toString(lngCodigoNaoPrimeiraFormulaFixo); 
    //----------------------------------------
    executarLancamentosMultiplosGui(conn);
    //----------------------------------------
    UCalamGeral calamgeral = new UCalamGeral();
    jtxfDataDoLancamento.setText(calamgeral.obterDAtaDeHoje("."));

  }

/*
  //-- 2 B ---Frame ---------- S� PARA TESTES LOCAIS ------------------------
  public LancamentosMultiplosGui(Frame f, String title, String message,Connection con, long lngCNPF, String strIncioDoPeriodo, String strFimDoPeriodo) 
  {
    super(f, title, true);
    strMensagem = message;
    ULancamentos   lancamentos = new ULancamentos();
    ULancamAux     lancamaux   = new ULancamAux();

    lngClaveMaxima = lancamentos.obterClaveMaximaDaTabelaLancamentos(conn);
    lngClaveMaximaAux = lngClaveMaxima;

    strPeriodoInicio = strIncioDoPeriodo;
    strPeriodoFim    = strFimDoPeriodo;    

    conn = con;
    //========================================================
    //---------------------- Acessando o Firebird -----------------------
    if(conn == null)
    try 
    {
      ativarConexaoFirebirdLancamentos();
    } 
    catch(Exception ex)  //SQLException ex) //
    {
      System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
      ex.printStackTrace();
    }
    //--------------------------------------------------------
    //======================================================== 


    lngCodigoNPF = lancamaux.obterCNPFDeUmRegistroDeLancamaux(conn);
    lngCodigoNaoPrimeiraFormulaFixo = lancamaux.obterCNPFDeUmRegistroDeLancamaux(conn);
    strCodigoNaoPrimeiraFormulaFixo = Long.toString(lngCodigoNaoPrimeiraFormulaFixo); 
    //----------------------------------------
    executarLancamentosMultiplosGui(conn);
    //----------------------------------------
    UCalamGeral calamgeral = new UCalamGeral();
    jtxfDataDoLancamento.setText(calamgeral.obterDAtaDeHoje("."));

  } //Fim 2B
*/
  
  //-- 3 -- JDialog --------- S� para 3 Excluir e 4 modo Molde ----------------
  public LancamentosMultiplosGui(JDialog f, String title, String message, Connection con,    //EXCLUIR REGISTRO NA INICIALIZACAO
    int    intOperacao, // 1=incluir, 2= alterar, 3 = excluir , 4 = modo Molde
    String strClave             ,
    String strNaoPrimeira,
    String strIncioDoPeriodo, String strFimDoPeriodo       
       ) 
  {
    super(f, title, true);
    strMensagem = message;
    strPeriodoInicio = strIncioDoPeriodo;
    strPeriodoFim    = strFimDoPeriodo;

    ULancamentos   lancamentos = new ULancamentos();
    lngClaveMaxima = lancamentos.obterClaveMaximaDaTabelaLancamentos(); //conn);
    lngClaveMaximaAux = lngClaveMaxima;

    String strCodigoNPF = "";    
    String strDataMolde = "";

    //lngCodigoNPF = Long.toString(strNaoPrimeira.trim()); //lngCNPF;
    //lngCodigoNaoPrimeiraFormulaFixo = Long.toString(strNaoPrimeira.trim()); //lngCNPF; 
    strCodigoNaoPrimeiraFormulaFixo = strNaoPrimeira.trim();

    conn = con;
      //========================================================
      //---------------------- Acessando o Firebird -----------------------
/*      
      if(conn == null)
      try 
      {
        ativarConexaoFirebirdLancamentos();
      }  //Fim Try
      catch(Exception ex)  //SQLException ex) //
      {
        System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
        ex.printStackTrace();
      }
*/
      //--------------------------------------------------------
      //======================================================== 

    String strClaveExcluir = strClave.trim();
    strCodigoNPF    = strNaoPrimeira.trim();   

    UCalamGeral calamgeral = new UCalamGeral();
    ULancamAux  lancamaux  = new ULancamAux();
    UParamVar   paramvar   = new UParamVar();
    int intErro = 0;

    //--------------------- esvaziar tabela auxiliar -----------------------------
    long lngLinhas = 0;
    lngLinhas = lancamaux.verSeTabelaLancamAuxVazia(conn);
    if(lngLinhas > 0)  
    {
      intErro =  lancamaux.esvaziarTabelaAuxiliar(); //conn); 
      if(intErro > 0)
      {
         JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Erro ao esvaziar Tabela Auxiliar de Lan�amentos " + calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
         return;
      }
    }
    //----------------- carregar Tabela Auxiliar ---------------------------------
    intErro =  lancamaux.copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar( strCodigoNPF.trim());  //conn, strCodigoNPF.trim());
    if(intErro > 0)
    {
      JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Erro ao preencher a Tabela Auxiliar de Lan�amentos " + calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }

    switch(intOperacao)
    {
       case 3:
         //-------------------- marcar registro como excluido ---------------
         intErro = lancamaux.alterarUmCampoDeUmRegistro(conn, 
            strClave              , //strClave, 
            "NAOPRIMEIRAFORMULA"  , //strCampo, 
            "-" + strNaoPrimeira  , //strNovoConteudo,
            false                   //bolComAspasSimples
          );
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Erro ao marcar Registro " + strClave + " como l�gicamente excluido\n" + calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
           return;
         } 
         //------------------------------------------------------------------
         executarLancamentosMultiplosGui(conn); 
         //------------------------------------------------------------------
         //------------------- Posicionar no Registro marcado como Excluido --------
         Enumeration enumer = m_dataLancAux.getElementos(); 
         int    intClave    =  0; 
         strClave = strClave.trim();
         intClave = Integer.parseInt(strClave);

         int intIteracoes = 0; boolean bolHouveBreak = false;
         while(enumer.hasMoreElements())
         {
           enumer.nextElement();
//           LancamauxData ln = (LancamauxData)m_dataLancAux.getPosicaoAt(intIteracoes); 

//           if(ln.getCLAVE().intValue()  ==  intClave ) 
//           {
//              bolHouveBreak = true;
//              break;
//           }

           intIteracoes += 1;
         }
         //...............................................
         if(bolHouveBreak == false)
         {
           // clave n�o encontrada 
           JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "C�digo n�o encontrado" , "Mensagem", JOptionPane.ERROR_MESSAGE);
           jtxfConsultar.setText(""); 
           return;
         } 
         //..............................................
         intPosicao = intIteracoes; 
         preencherCamposDaTabela(intPosicao);
         //----------------------------------------------------
         break;

       case 4: //modo Molde
          
          // 1. Obter a data do molde e verificar se est� dentro do per�odo cont�bil
          strDataMolde = (String)JOptionPane.showInputDialog(null, "Digite a data do Molde", "Data do Molde", JOptionPane.QUESTION_MESSAGE, null, null, null);
          strDataMolde = strDataMolde.trim();
          strDataMolde = calamgeral.ajeitarData(strDataMolde);
          intErro = calamgeral.conferirFormatoDeData(strDataMolde);
          if(intErro > 0)
          {
            JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);             
            return;
          }
          if(paramvar.bolVerificarSeDataEmPeriodo(conn, strDataMolde, strPeriodoInicio, strPeriodoFim) == false)
          {
            JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "A Data est� fora do Per�odo Cont�bil" , "Erro", JOptionPane.ERROR_MESSAGE);             
            return;
          }
          // 2. renumerar os registros a partir da clave maxima +1 da tabela lancamentos
          //    e alterar a data informada quando da entrada em LancamentosMultiplosGui
          // Alterar a Data

          lancamaux.gerarDataMolde(conn, strNaoPrimeira, strDataMolde);

         //...........................................
         strConsultaSQL = "SELECT * from lancamaux";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_dataLancAux.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         if(conn == null){JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));

         //...........................................
          m_dataLancAux.incluirClavesDoMolde(conn, lngClaveMaxima);
          //------------------------------------------------------------------
          executarLancamentosMultiplosGui(conn); 
          //------------------------------------------------------------------
          intPosicao = 1; //intIteracoes; 
          preencherCamposDaTabela(intPosicao);
          jlblModoMolde.setVisible(true); 

        break;  
     }

  }

  //-- 4 ---JDialog --- S� para 1 Incluir e 2 alterar --------------------------

  public LancamentosMultiplosGui(JDialog f, String title, String message, Connection con,   
       int    intOperacao, // 1=incluir, 2= alterar, 3 = excluir, 4 = modo Molde
       String strClave             ,
       String strDataLamcam        ,
       String strDebitoReduzido    ,
       String strDebitoLongo       ,
       String strCreditoReduzido   ,
       String strCreditoLongo      ,
       String strValorDebito       ,
       String strValorCredito      ,
       String strCodigoHistorico   ,
       String strComplemento       ,
       String strNaoPrimeira       ,
       String strNomeContaDebito   ,
       String strNomeContaCredito  ,
       String strTextoCodHistorico ,
       String strValorPartida      ,
       String strIncioDoPeriodo, String  strFimDoPeriodo
        ) throws SQLException 
  {
    super(f, title, true);
    strMensagem = message;
    strPeriodoInicio = strIncioDoPeriodo;
    strPeriodoFim    = strFimDoPeriodo;

    ULancamentos   lancamentos = new ULancamentos();
    lngClaveMaxima = lancamentos.obterClaveMaximaDaTabelaLancamentos(conn);
    lngClaveMaximaAux = lngClaveMaxima;

    String strCodigoNPF = strNaoPrimeira;    

    //lngCodigoNPF = Long.toString(strNaoPrimeira.trim()); //lngCNPF;
    //lngCodigoNaoPrimeiraFormulaFixo = Long.toString(strNaoPrimeira.trim()); //lngCNPF; 
    strCodigoNaoPrimeiraFormulaFixo = strNaoPrimeira.trim();

    conn = con;
      //========================================================
      //---------------------- Acessando o Firebird -----------------------
      if(conn == null)
      try 
      {
//        ativarConexaoFirebirdLancamentos();
      }  //Fim Try
      catch(Exception ex)  //SQLException ex) //
      {
        System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
        ex.printStackTrace();
      }
      //--------------------------------------------------------

      //======================================================== 

    strClaveAux             = strClave;
    strDataLamcamAux        = strDataLamcam;
    strDebitoReduzidoAux    = strDebitoReduzido;
    strDebitoLongoAux       = strDebitoLongo;
    strCreditoReduzidoAux   = strCreditoReduzido;
    strCreditoLongoAux      = strCreditoLongo;
    strValorDebitoAux       = strValorDebito;
    strValorCreditoAux      = strValorCredito;
    strCodigoHistoricoAux   = strCodigoHistorico;
    strComplementoAux       = strComplemento;
    strNaoPrimeiraAux       = strNaoPrimeira;
    strNomeContaDebitoAux   = strNomeContaDebito;
    strNomeContaCreditoAux  = strNomeContaCredito;
    strTextoCodHistoricoAux = strTextoCodHistorico;
    strValorPartidaAux      = strValorPartida;

    UCalamGeral calamgeral = new UCalamGeral();
    ULancamAux  lancamaux  = new ULancamAux();
    int intErro = 0;

    //--------------------- esvaziar tabela auxiliar -----------------------------
    long lngLinhas = 0;
    lngLinhas = lancamaux.verSeTabelaLancamAuxVazia(conn);
    if(lngLinhas > 0)  
    {
      intErro =  lancamaux.esvaziarTabelaAuxiliar(); //conn); 
      if(intErro > 0)
      {
         JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Erro ao esvaziar Tabela Auxiliar de Lan�amentos " + calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
         return;
      }
    }
    //----------------- carregar Tabela Auxiliar ---------------------------------
    switch(intOperacao) // 1=incluir, 2= alterar, 3 = excluir, 4 = modo Molde   
    {
      case 1: //incluir
        String strResumo = "";
        strResumo = 
        strClave             + "," +
        strDataLamcam        + "," +
        strDebitoReduzido    + "," +
        strDebitoLongo       + "," +
        strCreditoReduzido   + "," +
        strCreditoLongo      + "," +
        strValorDebito       + "," +
        strValorCredito      + "," +
        strCodigoHistorico   + "," +
        strComplemento       + "," +
        strNaoPrimeira       + "," +
        strNomeContaDebito   + "," +
        strNomeContaCredito  + "," +
        strTextoCodHistorico + "," +
        strValorPartida      ;
        //JOptionPane.showMessageDialog(LancamentosMultiplosGui.this,strResumo  , "Teste", JOptionPane.ERROR_MESSAGE);

        intErro = lancamaux.incluirRegistro(conn,
           strClaveAux,             //long
           strDataLamcamAux,        //String
           strDebitoReduzidoAux,    //long
           strDebitoLongoAux,       //String
           strCreditoReduzidoAux,   //long
           strCreditoLongoAux,      //String
           strValorDebitoAux,       //double
           strValorCreditoAux,      //double
           strCodigoHistoricoAux,   //int
           strComplementoAux,       //String
           strNaoPrimeiraAux,       //long
           strNomeContaDebitoAux,   //String
           strNomeContaCreditoAux,  //String
           strTextoCodHistoricoAux, //String
           strValorPartidaAux) ;    //String 

           if(intErro > 0)
           {
             JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Erro ao preencher a Tabela Auxiliar de Lan�amentos " + calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
             return;
           }          
           //lngClaveMaximaAux = Long.parseLong(strClaveAux.trim());
           lngClaveMaximaAux = lancamaux.obterClaveMaximaDaTabelaLancamAux(conn);           
  
        break;
      case 2:  //ALTERAR REGISTRO NA INICIALIZACAO
          //JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, intOperacao + " " + strNaoPrimeiraAux , "Controle", JOptionPane.ERROR_MESSAGE);

          intErro =  lancamaux.copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(conn, strCodigoNPF.trim()); 
          if(intErro > 0)
          {
             JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Erro ao preencher a Tabela Auxiliar de Lan�amentos " + calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
             return;
          }

          //..................... Gravar Altera��o em LancamAux ................

          intErro = lancamaux.alterarUmRegistroEmLancamAux(conn,
           strClaveAux,             //long
           strDataLamcamAux,        //String
           strDebitoReduzidoAux,    //long
           strDebitoLongoAux,       //String
           strCreditoReduzidoAux,   //long
           strCreditoLongoAux,      //String
           strValorDebitoAux,       //double
           strValorCreditoAux,      //double
           strCodigoHistoricoAux,   //int
           strComplementoAux,       //String
           strNaoPrimeiraAux,       //long
           strNomeContaDebitoAux,   //String
           strNomeContaCreditoAux,  //String
           strTextoCodHistoricoAux, //String
           strValorPartidaAux) ;    //String 

           if(intErro > 0)
           {
             JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Erro ao preencher a Tabela Auxiliar de Lan�amentos " + calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
             return;
           }          

          //....................................................................

        break;

    } //Fim switch intOperacao 


    //-----------------------------------------------
    executarLancamentosMultiplosGui(conn);
    //-----------------------------------------------

    //------------ somar ----------------------------
    double dblSomaDebitos  = 0;
    double dblSomaCreditos = 0;
    double dblDiferenca    = 0;
 
    dblSomaDebitos  = lancamaux.somarColunaTabelaLancamentos(conn,"select sum(valordebito) from lancamaux");    //String strConsultaSQL);
    dblSomaCreditos = lancamaux.somarColunaTabelaLancamentos(conn, "select sum(valorcredito) from lancamaux"); //String strConsultaSQL);
    dblDiferenca    = dblSomaDebitos - dblSomaCreditos; 


    jtxfVlrAcumuladoDebito.setText(Double.toString(dblSomaDebitos));
    jtxfVlrAcumuladoCredito.setText(Double.toString(dblSomaCreditos));
    jtxfDiferenca.setText(Double.toString(dblDiferenca));

  }
  //------------------------------------------------------


  //------------------------------------------------------
////* fecha em 686  
///  public void executarLancamentosMultiplosGui(Connection con) 
///  {
///    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
/////    newPolicy = new MyOwnFocusTraversalPolicy();
///
/////    KeyHandler listener = new KeyHandler();
/////   this.addKeyListener(listener);
///    this.setFocusable(true);  
////*
///    try 
///    {
///      //JOptionPane.showMessageDialog(null, strMensagem);
///      //---------------------- Acessando o Firebird -----------------------
///      if(conn == null)
///      try 
///      {
///        ativarConexaoFirebirdLancamentos();
///      }  //Fim Try
///      catch(Exception ex)  //SQLException ex) //
///      {
 ///       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
 ///       ex.printStackTrace();
 ///     }
///*/    
///      //--------------------------------------------------------
///      Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
///      Set newForwardKeys = new HashSet(forwardKeys);
///      newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
///      setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
///      this.setFocusTraversalPolicy(newPolicy);
///      //-------------------------------------------------
///
//////      jbInit();
///
///      //if(conn == null)
///      // {
///      //   //...............................................................
///      //   try 
///      //   {
///      //      ConectarFirebird fireBird  = new ConectarFirebird();
///      //      conn = fireBird.abrirBD();
///      //      if(conn == null)
///      //      {
///      //        System.out.println("1. LancamentosMultiplosGui conec igual null");
///      //      }
///      //      else
///      //      {
///      //        System.out.println("1. LancamentosMultiplosGui conec NOT igual null");
///      //      }
///      //      new UPlanoContas(conn);      
///      //   }
///      //   catch(Exception ex) 
///      //   {
///      //     ex.printStackTrace();
///      //   }
///      // } 
///      // else
///      // {
///      //   System.out.println("LancamentosMultiplosGui conn diferente de null");
///      // }  //fim if..else
///      //.................................................
///
///*/
///       //...........................................
///         strConsultaSQL = "SELECT * from lancamaux";
///         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
///         try
///         {
///           m_dataLancAux.retrieveDataPCLTD(strConsultaSQL, conn);
///         }
///         catch(Exception ex)
///         {
///           JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
///         }
///         if(conn == null){JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
///         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
///         //m_title.setText(m_dataLancAux.getTitle());
///         //m_table.tableChanged(new TableModelEvent(m_dataLancAux));
///
///       //...........................................
///      //===============================================
///      preencherCamposDaTabela(intPosicao);
///      //===============================================
///      ULancamentos   lancamentos = new ULancamentos();
///      lngClaveMaxima = lancamentos.obterClaveMaximaDaTabelaLancamentos(conn);
///      //-------------------------------------------------
///
///      //Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
///      //Set newForwardKeys = new HashSet(forwardKeys);
///      //newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
///      //setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
///      //this.setFocusTraversalPolicy(newPolicy);
///
///      //------------------------------------------------- 
///
///    }
///    catch(Exception e) 
///    {
///      e.printStackTrace();
///    }
///*/      
///  }
///*/
  //========================================================

  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();
    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border2 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border3 = BorderFactory.createBevelBorder(BevelBorder.RAISED,Color.white,Color.white,new Color(103, 101, 98),new Color(148, 145, 140));
    border4 = BorderFactory.createEtchedBorder(Color.red,new Color(148, 145, 140));
    titledBorder1 = new TitledBorder(border4," Aten��o ");
    border5 = BorderFactory.createLineBorder(Color.white,1);
    border6 = BorderFactory.createLineBorder(Color.white,1);
    border7 = BorderFactory.createEmptyBorder();
    border8 = BorderFactory.createBevelBorder(BevelBorder.LOWERED,Color.white,Color.white,new Color(103, 101, 98),new Color(148, 145, 140));

    //border9 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border9 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Consultar F11 ",0,0,new java.awt.Font("Dialog", 0, 11));
    //titledBorder2 = new TitledBorder(border9," Consultar ");


    contentPane.setLayout(null);

    this.setSize(new Dimension(707, 526));
    this.setTitle("Lan�amentos Multiplos  23-01-2006 Dialog");

    //............................................
    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    Dimension frameSize = this.getSize();
    if (frameSize.height > screenSize.height) 
    {
      frameSize.height = screenSize.height;
    }
    if (frameSize.width > screenSize.width) 
    {
      frameSize.width = screenSize.width;
    }
    //this.setLocation(100,100); //(screenSize.width - frameSize.width) / 2, (screenSize.height - frameSize.height) / 2);
    this.setLocation((screenSize.width - frameSize.width) / 2, (screenSize.height - frameSize.height) / 2);
    //..........................................................
    //.....................................
    strConsultaSQL = "SELECT * from lancamaux order by clave";
    setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
    try  //01110
    {          
      m_dataLancAux.retrieveDataPCLTD(strConsultaSQL,conn);
    }
    catch(Exception ex)
    {
      JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    //-----------------------------------------------

    jpnlNavegar.setBackground(new Color(105, 144, 146));
    jpnlNavegar.setBorder(border2);
    jpnlNavegar.setBounds(new Rectangle(18, 25, 204, 45));
    jpnlNavegar.setLayout(null);
    jPanel2.setBackground(Color.black);
    jPanel2.setBorder(border3);
    jPanel2.setBounds(new Rectangle(260, 29, 156, 34));
    jPanel2.setLayout(null);
    jPanel3.setBackground(Color.yellow);
    jPanel3.setBorder(titledBorder1);
    jPanel3.setBounds(new Rectangle(437, 8, 193, 62));
    jPanel3.setLayout(null);
    jPanel4.setBackground(Color.gray);
    jPanel4.setBorder(border1);
    jPanel4.setBounds(new Rectangle(17, 78, 635, 48));
    jPanel4.setLayout(null);

    jbtnInicio.setBounds(new Rectangle(12, 12, 37, 25));
    jbtnInicio.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnInicio.setMargin(new Insets(2, 1, 2, 1));
    jbtnInicio.setText("<<");
    jbtnInicio.setFocusable(false);

    jbtnAnterior.setBounds(new Rectangle(60, 12, 37, 25));
    jbtnAnterior.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAnterior.setMargin(new Insets(2, 1, 2, 1));
    jbtnAnterior.setText("<");
    jbtnAnterior.setFocusable(false);

    jbtnSeguinte.setBounds(new Rectangle(107, 11, 37, 25));
    jbtnSeguinte.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnSeguinte.setMargin(new Insets(2, 1, 2, 1));
    jbtnSeguinte.setText(">");
    jbtnSeguinte.setFocusable(false);

    jbtnFim.setBounds(new Rectangle(156, 9, 34, 25));
    jbtnFim.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnFim.setMargin(new Insets(2, 1, 2, 1));
    jbtnFim.setText(">>");
    jbtnFim.setFocusable(false);

    jlblPartidaMultipla.setFont(new java.awt.Font("Dialog", 1, 17));
    jlblPartidaMultipla.setForeground(Color.white);
    jlblPartidaMultipla.setHorizontalAlignment(SwingConstants.CENTER);
    jlblPartidaMultipla.setText("Partida M�ltipla");
    jlblPartidaMultipla.setBounds(new Rectangle(12, 9, 135, 15));

//  jbtnGravarPartidaMultipla = new JButton(GravarPartidaMultipla);
    jbtnGravarPartidaMultipla.setBounds(new Rectangle(15, 19, 158, 30));
    jbtnGravarPartidaMultipla.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnGravarPartidaMultipla.setMargin(new Insets(2, 1, 2, 1));
    //jbtnGravarPartidaMultipla.setText("Gravar Partida M�ltipla F12");
    jbtnGravarPartidaMultipla.setFocusable(false);

    jbtnIncluir.setBounds(new Rectangle(30, 12, 73, 25));
    jbtnIncluir.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnIncluir.setMargin(new Insets(2, 1, 2, 1));
    jbtnIncluir.setText("Incluir F5");
    jbtnIncluir.setFocusable(false);

    jbtnAlterar.setBounds(new Rectangle(125, 14, 73, 25));
    jbtnAlterar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAlterar.setMargin(new Insets(2, 1, 2, 1));
    jbtnAlterar.setText("Alterar F6");
    jbtnAlterar.setFocusable(false);

    jbtnExcluir.setBounds(new Rectangle(229, 13, 73, 25));
    jbtnExcluir.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnExcluir.setMargin(new Insets(2, 1, 2, 1));
    jbtnExcluir.setText("Excluir F9");
    jbtnExcluir.setFocusable(false);

    jbtnCancelar.setBounds(new Rectangle(337, 12, 73, 25));
    jbtnCancelar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnCancelar.setMargin(new Insets(2, 1, 2, 1));
    jbtnCancelar.setText("Cancelar F7");
    jbtnCancelar.setFocusable(false);

    jbtnGravar.setBounds(new Rectangle(433, 11, 73, 25));
    jbtnGravar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnGravar.setMargin(new Insets(2, 1, 2, 1));
    jbtnGravar.setText("Gravar F8");
    jbtnGravar.setFocusable(false);

    jbtnVoltar.setBounds(new Rectangle(523, 13, 73, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);

    jlblDataDoLancamento.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblDataDoLancamento.setText("Data do Lan�amento");
    jlblDataDoLancamento.setBounds(new Rectangle(28, 137, 112, 15));

    jtxfDataDoLancamento.setBorder(BorderFactory.createLineBorder(Color.black));
    jtxfDataDoLancamento.setText("0000-00-00");
    jtxfDataDoLancamento.setHorizontalAlignment(SwingConstants.CENTER);
    jtxfDataDoLancamento.setBounds(new Rectangle(152, 132, 79, 21));
    jtxfDataDoLancamento.setEditable(false);    
    jtxfDataDoLancamento.setBackground(Color.orange);
    jtxfDataDoLancamento.setFocusable(false);

    jlblClave.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblClave.setText("Clave");
    jlblClave.setBounds(new Rectangle(247, 135, 42, 15));

    jtxfClave.setBackground(Color.white);
    jtxfClave.setBorder(BorderFactory.createLineBorder(Color.black));
    jtxfClave.setText("Clave");
    jtxfClave.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfClave.setBounds(new Rectangle(293, 132, 91, 21));
    jtxfClave.setEditable(false);    
    jtxfClave.setBackground(Color.orange);
    jtxfClave.setFocusable(false);
  
//  jbtnMostrarTabelaLancamentos = new JButton(MostrarTabelaDeLancamentos);
    jbtnMostrarTabelaLancamentos.setBounds(new Rectangle(452, 135, 194, 26));
    jbtnMostrarTabelaLancamentos.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnMostrarTabelaLancamentos.setMargin(new Insets(2, 1, 2, 1));
    //jbtnMostrarTabelaLancamentos.setText("Mostrar Tabela de Lan�amentos");
    jbtnMostrarTabelaLancamentos.setFocusable(false);

    contentPane.setBorder(border7);
    jlblCodigoReduzido.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblCodigoReduzido.setText("C�digo Reduzido");
    jlblCodigoReduzido.setBounds(new Rectangle(124, 172, 92, 15));
    jlblCodigoDoPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblCodigoDoPlanoDeContas.setText("C�digo do Plano de Contas");
    jlblCodigoDoPlanoDeContas.setBounds(new Rectangle(266, 171, 152, 15));

    jtxfCodRedDebito.setText("CodRedDebito");
    jtxfCodRedDebito.setBounds(new Rectangle(122, 192, 57, 21));

    jtxfCodContabilDebito.setText("CodigoContabilDebito");
    jtxfCodContabilDebito.setBounds(new Rectangle(189, 191, 176, 21));
    jtxfCodContabilDebito.setEditable(false);    
    jtxfCodContabilDebito.setBackground(Color.orange);
    jtxfCodContabilDebito.setFocusable(false);

    jtxfNomeContaDebito.setText("NomeContaDebito");
    jtxfNomeContaDebito.setBounds(new Rectangle(375, 190, 299, 21));
    jtxfNomeContaDebito.setEditable(false);    
    jtxfNomeContaDebito.setBackground(Color.orange);
    jtxfNomeContaDebito.setFocusable(false);

    jtxfCodRedCredito.setText("CodRedCredito");
    jtxfCodRedCredito.setBounds(new Rectangle(123, 218, 57, 21));

    jtxfCodContabilCredito.setText("jTextField5");
    jtxfCodContabilCredito.setBounds(new Rectangle(188, 217, 176, 21));
    jtxfCodContabilCredito.setEditable(false);    
    jtxfCodContabilCredito.setBackground(Color.orange);
    jtxfCodContabilCredito.setFocusable(false);

    jtxfNomeContaCredito.setText("NomeContaCredito");
    jtxfNomeContaCredito.setBounds(new Rectangle(372, 219, 301, 21));
    jtxfNomeContaCredito.setEditable(false);    
    jtxfNomeContaCredito.setBackground(Color.orange);
    jtxfNomeContaCredito.setFocusable(false);

    jlblDebito.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblDebito.setText("D�bito");
    jlblDebito.setBounds(new Rectangle(40, 189, 34, 15));
    jlblCredito.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblCredito.setText("Cr�dito");
    jlblCredito.setBounds(new Rectangle(40, 214, 59, 15));
    jlblValor.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblValor.setText("Valor");
    jlblValor.setBounds(new Rectangle(40, 250, 34, 15));
    jlblCodigoDoHistorico.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblCodigoDoHistorico.setText("Codigo do Hist�rico");
    jlblCodigoDoHistorico.setBounds(new Rectangle(19, 269, 102, 15));

    jlblComplemento.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblComplemento.setText("Complemento");
    jlblComplemento.setBounds(new Rectangle(19, 290, 77, 15));

    jtxfValorPartida.setText("Valor");
    jtxfValorPartida.setHorizontalAlignment(SwingConstants.LEADING);
    jtxfValorPartida.setBounds(new Rectangle(123, 244, 118, 21));

    jtxfCodigoHistorico.setText("CodigoHistorico");
    jtxfCodigoHistorico.setBounds(new Rectangle(121, 271, 57, 21));

    jtxfTextoHistorico.setText("TextoHistorico");
    jtxfTextoHistorico.setBounds(new Rectangle(191, 269, 235, 21));
    jtxfTextoHistorico.setEditable(false);    
    jtxfTextoHistorico.setBackground(Color.orange);
    jtxfTextoHistorico.setFocusable(false);

    jtxfComplemento.setText("Complemento");
    jtxfComplemento.setBounds(new Rectangle(120, 296, 554, 21));

    jpnlStatus.setBackground(Color.cyan);
    jpnlStatus.setBorder(border8);
    jpnlStatus.setBounds(new Rectangle(453, 250, 204, 40));
    jpnlStatus.setLayout(null);
    jlblStatus.setFont(new java.awt.Font("Dialog", 1, 17));
    jlblStatus.setHorizontalAlignment(SwingConstants.CENTER);
    jlblStatus.setText("Inativo");
    jlblStatus.setBounds(new Rectangle(11, 7, 184, 22));
    jlblValorDebito.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblValorDebito.setText("Valor D�bito");
    jlblValorDebito.setBounds(new Rectangle(135, 340, 78, 15));
    jlblValorCredito.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblValorCredito.setText("Valor Cr�dito");
    jlblValorCredito.setBounds(new Rectangle(269, 343, 82, 15));
    jlblValoresAcumulados.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblValoresAcumulados.setText("Valores Acumulados");
    jlblValoresAcumulados.setBounds(new Rectangle(24, 361, 118, 15));

    jlblNaoPrimeiraFormula.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblNaoPrimeiraFormula.setText("N�o Primeira F�rmula");
    jlblNaoPrimeiraFormula.setBounds(new Rectangle(23, 383, 118, 15));

    jlblModoMolde.setFont(new java.awt.Font("Dialog", 1, 17)); //0, 11));
    jlblModoMolde.setText("Modo MOLDE");
    jlblModoMolde.setBounds(new Rectangle(23, 420, 135, 15));
    jlblModoMolde.setForeground(Color.blue);
    jlblModoMolde.setVisible(false);

    jtxfVlrAcumuladoDebito.setText("VlrAcumuladoDebito");
    jtxfVlrAcumuladoDebito.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfVlrAcumuladoDebito.setBounds(new Rectangle(135, 359, 121, 21));
    jtxfVlrAcumuladoDebito.setEditable(false);    
    jtxfVlrAcumuladoDebito.setBackground(Color.green); //orange);
    jtxfVlrAcumuladoDebito.setFocusable(false);

    jtxfVlrAcumuladoCredito.setText("999.999.999.999,00");
    jtxfVlrAcumuladoCredito.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfVlrAcumuladoCredito.setBounds(new Rectangle(270, 359, 116, 21));
    jtxfVlrAcumuladoCredito.setEditable(false);    
    jtxfVlrAcumuladoCredito.setBackground(Color.green); //orange);
    jtxfVlrAcumuladoCredito.setFocusable(false);

    jtxNaoPrimeiraFormula.setText("CNPF");
    jtxNaoPrimeiraFormula.setHorizontalAlignment(SwingConstants.CENTER);
    jtxNaoPrimeiraFormula.setBounds(new Rectangle(133, 384, 94, 21));
    jtxNaoPrimeiraFormula.setEditable(false);    
    jtxNaoPrimeiraFormula.setBackground(Color.green); //orange);
    jtxNaoPrimeiraFormula.setFocusable(false);

    jtxfDiferenca.setText("");
    jtxfDiferenca.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfDiferenca.setBounds(new Rectangle(268, 384, 119, 21));
    jtxfDiferenca.setEditable(false);    
    jtxfDiferenca.setBackground(Color.green); //orange);
    jtxfDiferenca.setFocusable(false);

    jlblDif.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblDif.setText("Dif");
    jlblDif.setBounds(new Rectangle(247, 388, 20, 15));

//  jbtnHistoricos = new JButton(Historicos);
    jbtnHistoricos.setBounds(new Rectangle(26, 447, 83, 25));
    jbtnHistoricos.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnHistoricos.setDebugGraphicsOptions(0);
    jbtnHistoricos.setMargin(new Insets(2, 1, 2, 1));
    //jbtnHistoricos.setText("Hist�ricos");
    jbtnHistoricos.setFocusable(false);

//  jbtnPlanoDeContas = new JButton(PlanoDeContas);
    jbtnPlanoDeContas.setBounds(new Rectangle(128, 447, 106, 25));
    jbtnPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnPlanoDeContas.setMargin(new Insets(2, 1, 2, 1));
    //jbtnPlanoDeContas.setText("Plano de Contas");
    jbtnPlanoDeContas.setFocusable(false);

//  jbtnRazao = new JButton(Razao);
    jbtnRazao.setBounds(new Rectangle(257, 448, 73, 25));
    jbtnRazao.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnRazao.setMargin(new Insets(2, 1, 2, 1));
    //jbtnRazao.setText("Raz�o");
    jbtnRazao.setFocusable(false);

//  jbtnNovoPeriodo = new JButton(NovoPeriodo);
    jbtnNovoPeriodo.setBounds(new Rectangle(350, 447, 93, 25));
    jbtnNovoPeriodo.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnNovoPeriodo.setMargin(new Insets(2, 1, 2, 1));
    //jbtnNovoPeriodo.setRolloverEnabled(false);
    //jbtnNovoPeriodo.setText("Novo Per�do");
    jbtnNovoPeriodo.setFocusable(false);

    jbtnConsultarContas.setBounds(new Rectangle(459, 448, 119, 25));
    jbtnConsultarContas.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnConsultarContas.setMargin(new Insets(2, 1, 2, 1));
    jbtnConsultarContas.setText("Consultar Contas F2");
    jbtnConsultarContas.setFocusable(false);

//  jbtnBalancete = new JButton(Balancete);
    jbtnBalancete.setBounds(new Rectangle(594, 447, 73, 25));
    jbtnBalancete.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnBalancete.setMargin(new Insets(2, 1, 2, 1));
    //jbtnBalancete.setText("Balancete");
    jbtnBalancete.setFocusable(false);

    //jbtnVoltar2 = new JButton(Voltar2);
    //jbtnVoltar2.setBounds(new Rectangle(411, 376, 73, 25));
    //jbtnVoltar2.setFont(new java.awt.Font("Dialog", 0, 11));
    //jbtnVoltar2.setMargin(new Insets(2, 1, 2, 1));

    //jbtnVoltar2.setText("jButton1");

    jpnlConsultar.setBackground(new Color(105, 144, 146));
    jpnlConsultar.setBorder(border9); //titledBorder2);
    jpnlConsultar.setBounds(new Rectangle(518, 331, 152, 96));
    jpnlConsultar.setLayout(null);

    jtxfConsultar.setText("");
    jtxfConsultar.setBounds(new Rectangle(20, 24, 110, 21));

    jbtnAchar.setBounds(new Rectangle(38, 56, 81, 25));
    jbtnAchar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAchar.setMargin(new Insets(2, 1, 2, 1));
    jbtnAchar.setText("Achar F3");
    jbtnAchar.setFocusable(false);

 // jbtnVoltar2 = new JButton(Voltar2);
    jbtnVoltar2.setBounds(new Rectangle(407, 366, 86, 26));
    jbtnVoltar2.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar2.setMargin(new Insets(2, 1, 2, 1));
    //jbtnVoltar2.setText("Voltar F4");
    jbtnVoltar2.setFocusable(false);

    contentPane.add(jpnlNavegar, null);
    contentPane.add(jPanel2, null);
    jPanel2.add(jlblPartidaMultipla, null);
    contentPane.add(jPanel3, null);
    jPanel3.add(jbtnGravarPartidaMultipla, null);
    contentPane.add(jPanel4, null);
    jpnlNavegar.add(jbtnFim, null);
    jpnlNavegar.add(jbtnInicio, null);
    jpnlNavegar.add(jbtnAnterior, null);
    jpnlNavegar.add(jbtnSeguinte, null);
    jPanel4.add(jbtnVoltar, null);
    jPanel4.add(jbtnGravar, null);
    jPanel4.add(jbtnCancelar, null);
    jPanel4.add(jbtnExcluir, null);
    jPanel4.add(jbtnAlterar, null);
    jPanel4.add(jbtnIncluir, null);
    contentPane.add(jlblDataDoLancamento, null);
    contentPane.add(jbtnMostrarTabelaLancamentos, null);
    contentPane.add(jlblClave, null);
    contentPane.add(jtxfDataDoLancamento, null);
    contentPane.add(jtxfClave, null);
    contentPane.add(jlblCodigoDoPlanoDeContas, null);
    contentPane.add(jlblDebito, null);
    contentPane.add(jlblCredito, null);
    contentPane.add(jlblComplemento, null);
    contentPane.add(jlblModoMolde, null);
    contentPane.add(jlblCodigoDoHistorico, null);
    contentPane.add(jlblValor, null);
    contentPane.add(jtxfCodigoHistorico, null);
    contentPane.add(jtxfComplemento, null);
    contentPane.add(jtxfCodRedCredito, null);
    contentPane.add(jtxfCodContabilDebito, null);
    contentPane.add(jtxfCodRedDebito, null);
    contentPane.add(jtxfCodContabilCredito, null);
    contentPane.add(jtxfTextoHistorico, null);
    contentPane.add(jtxfNomeContaCredito, null);
    contentPane.add(jtxfNomeContaDebito, null);
    contentPane.add(jpnlStatus, null);
    jpnlStatus.add(jlblStatus, null);
    contentPane.add(jlblValoresAcumulados, null);
    contentPane.add(jlblNaoPrimeiraFormula, null);
    contentPane.add(jtxNaoPrimeiraFormula, null);
    contentPane.add(jtxfVlrAcumuladoCredito, null);
    contentPane.add(jlblValorDebito, null);
    contentPane.add(jlblValorCredito, null);
    contentPane.add(jtxfVlrAcumuladoDebito, null);
    contentPane.add(jlblDif, null);
    contentPane.add(jtxfDiferenca, null);
    contentPane.add(jtxfValorPartida, null);
    contentPane.add(jbtnConsultarContas, null);
    contentPane.add(jbtnRazao, null);
    contentPane.add(jbtnPlanoDeContas, null);
    contentPane.add(jbtnHistoricos, null);
    contentPane.add(jbtnNovoPeriodo, null);
    contentPane.add(jbtnBalancete, null);
    contentPane.add(jpnlConsultar, null);
    jpnlConsultar.add(jtxfConsultar, null);
    jpnlConsultar.add(jbtnAchar, null);
    contentPane.add(jbtnVoltar2, null);
    contentPane.add(jlblCodigoReduzido, null);

    //=======================================================
    m_dataLancAux = new LancamauxTableData();
    
    //m_title = new JLabel(m_dataLancAux.getTitle(), new ImageIcon("money.gif"), SwingConstants.CENTER);
    //m_title.setFont(new Font("Helvetica", Font.PLAIN, 24));
    //getContentPane().add(m_title, BorderLayout.NORTH);

    //m_table = new JTable();
    //m_table.setAutoCreateColumnsFromModel(true); //false); //

    //-----------------
    //m_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
    //m_table.setColumnSelectionAllowed(true);
    //-----------------------

    //m_table.setModel(m_dataLancAux);

    //JTableHeader header = m_table.getTableHeader();
    //header.setUpdateTableInRealTime(false);

    //.................................
                
    //setJMenuBar(createMenuBar());
    //.................................
    //jscrollpps
    //JScrollPane ps = new JScrollPane();
    //jscrollpps.getViewport().setBackground(m_table.getBackground());
    //jscrollpps.getViewport().add(m_table);
 
    //getContentPane().add(ps, BorderLayout.CENTER);

    //=======================================================

//.......................................
    //this.setVisible(true);
  
//============================================================
    //.......................................
    jbtnInicio.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

            intPosicao = 0;
            m_dataLancAux.getPosicaoAt(intPosicao);
            JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            //m_table.changeSelection(intPosicao , 0, false, false);
            preencherCamposDaTabela(intPosicao);
      }
    });
     //=============================================================
     jbtnFim.addActionListener(new java.awt.event.ActionListener()
     {
       public void actionPerformed(ActionEvent evt)
       {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

            intPosicao = m_dataLancAux.getRowCount() - 1;
            m_dataLancAux.getPosicaoAt(intPosicao);
            JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            //m_table.changeSelection(intPosicao , 0, false, false);
            preencherCamposDaTabela(intPosicao);
         }
     });
     //==============================================================
     jbtnAnterior.addActionListener(new java.awt.event.ActionListener()
     {
       public void actionPerformed(ActionEvent evt)
       {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

         intPosicao = intPosicao - 1;
         if(intPosicao < 0) {intPosicao = 0;}
         m_dataLancAux.getPosicaoAt(intPosicao);
         JButton button = (JButton)evt.getSource();
         int index = intPosicao; 
         //m_table.changeSelection(intPosicao , 0, false, false);
         preencherCamposDaTabela(intPosicao);
       }
     });
     //=============================================================
     jbtnSeguinte.addActionListener(new java.awt.event.ActionListener()
     {
        public void actionPerformed(ActionEvent evt)
        {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         intPosicao = intPosicao + 1;
         if(intPosicao >= m_dataLancAux.getRowCount() ) {intPosicao = m_dataLancAux.getRowCount() - 1;}
         m_dataLancAux.getPosicaoAt(intPosicao);
         JButton button = (JButton)evt.getSource();
         int index = intPosicao; 
         //m_table.changeSelection(intPosicao , // int�rowIndex, 
         //                      0,             // int�columnIndex,
         //                      false,         // boolean�toggle,
         //                      false);        // boolean�extend)
         preencherCamposDaTabela(intPosicao);
       }
    });

    //============================================================

    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        if(intStatus > 0)
        {
          JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
          return;
        }
        dispose();  //System.exit(0);
      }
    });

    jbtnVoltar2.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
//        voltar();
        //if(intStatus > 0)
        //{
        //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        //  return;
        //}
        //dispose();  //System.exit(0);
      }
    });
    //.......................................
    jbtnMostrarTabelaLancamentos.addActionListener( new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent ev)
      {
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
//        new ConsultarLancamentosGui();
      } 
    });
    //------------------------------------------
    jbtnPlanoDeContas.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
//        new PlanoDeContasGui();
      }
    });
    jbtnHistoricos.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
//        new HistoricosGui(); 
      }
    });
    jbtnConsultarContas.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
//         consultarContas(); 
//        new ConsultarContasGui(); 
      }
    });
    jbtnRazao.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
//        new RelatorioRazaoGui(); 
      }
    });
    jbtnNovoPeriodo.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
//        new GerarDadosBasicosGui(); 
      }
    });
    jbtnBalancete.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
//        new RelatorioBalanceteGui(); 
      }
    });
    //..................................

    jbtnAchar.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         Enumeration enumer = m_dataLancAux.getElementos(); 
         int    intClave    =  0; 
         String strclave    = "";
         //String strTipoConta = "";   
         //String strNomeConta = "";

         //...............................................
         ///int    intClave  = 0;
         strclave = jtxfConsultar.getText();
         strclave = strclave.trim();
         jtxfConsultar.setText(strclave);

         UCalamGeral calamGeral = new UCalamGeral();

         if(calamGeral.verSeStringSoTemNumeros(strclave)== true)
         {
         }
         else
         {
            JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
            return;
         }
         intClave = Integer.parseInt(strclave);
         if(intClave <= 0)
         {
           JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
           return;
         }
         //----------------------------------------------
         int intIteracoes = 0; boolean bolHouveBreak = false;
         while(enumer.hasMoreElements())
         {
           enumer.nextElement();
 //          LancamauxData ln = (LancamauxData)m_dataLancAux.getPosicaoAt(intIteracoes); 

//           if(ln.getCLAVE().intValue()  ==  intClave ) 
//           {
//              bolHouveBreak = true;
//              break;
//           }

           intIteracoes += 1;
         }
         //...............................................
         if(bolHouveBreak == false)
         {
           // clave n�o encontrada 
           JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "C�digo n�o encontrado" , "Mensagem", JOptionPane.ERROR_MESSAGE);
           jtxfConsultar.setText(""); 
           return;
         } 
         //..............................................

         intPosicao = intIteracoes; 
         preencherCamposDaTabela(intPosicao);

         //LancamentosData ln = (LancamentosData)m_dataLancAux.getPosicaoAt(intIteracoes);  
         ////----------------------------------------------
         //jtxfDataDoLancamento.setText(ln.getDATALANCAM().toString() );
         //jtxfClave.setText(ln.getCLAVE().toString());   
         //jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
         //jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
         //jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
         //jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
         //jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
         //jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
         //jtxfValor.setText(ln.getVALORPARTIDA().trim());
         //jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
         //jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
         //jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
         //jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );
         //jtxfProcurar.setText("");
         //...............................................

       }

      });  //Fim acharCodigoReduzido
    //======================================================

      //==================== jbtnIncluir ====================
 
       jbtnIncluir.addActionListener(new java.awt.event.ActionListener()
       {
           public void actionPerformed(ActionEvent evt)
           { 
 //             incluirLancamento();
/*
             // ------------ ver se h� opera��o em curso ----------------
             if(intStatus > 0)
             {
                JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
                return;
             }
             //------------- retrieve
             intPosicaoAnt = intPosicao;

             setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

             try
             {
                 jpnlStatus.setBackground(Color.green); //cyan); //.setOpaque(true); 
                 jlblStatus.setBackground(Color.green);
                 jlblStatus.setText("Incluindo");

             }
             catch(Exception ex)
             {
               JOptionPane.showMessageDialog(null, "Error cancelling: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
             }

             setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
             String strNovoCodigo = "";


           intStatus = 1; //0=inativo, 1=incluir, 2=alterar
           desBloquearCampos();
*/
         }
       });
       //..................... fim Incluir ......................


       //====================== Alterar ========================
       jbtnAlterar.addActionListener(new java.awt.event.ActionListener()
       {
           public void actionPerformed(ActionEvent evt)
           {  //
             // ------------ ver se h� opera��o em curso ----------------
 //            alterarLancamento();
/*
             if(intStatus > 0)
             {
                JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
                return;
             }
             jpnlStatus.setBackground(new Color(255,255,0)); //Color.cyan);
             jlblStatus.setBackground(new Color(255,255,0)); //Color.green);
             jlblStatus.setText("Alterando");
             String strNovoCodigo = "";
             intStatus = 2; //0=inativo, 1=incluir, 2=alterar
             desBloquearCampos();
*/
         }
       });
       //-------------------- fim Alterar -----------------------

       //===================== Gravar ===========================
       jbtnGravar.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent evt)
         {  //
//            gravarLancamento();
     
/*
           // ------------ ver se h� opera��o em curso ----------------
           if(intStatus < 1)
           {
             JOptionPane.showMessageDialog(null,"Nenhuma opera��o est� em curso. Execute antes Incluir ou Alterar", "Display",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           //==================== Incluir ou Alterar ===================
           switch(intStatus)
           {
             case 1: // Incluir
                  //if(jtxfTextoDoHistorico.getText().trim().equals("") || jtxfTextoDoHistorico.getText().trim().length() < 1)
                  //{
                  //  JOptionPane.showMessageDialog(null,"Digite o Texto do Hist�rico", "Display",JOptionPane.PLAIN_MESSAGE);
                  //  return;
                  //}
                  break;
             case 2: //Alterar
                  //=======================================================
                  //if(jtxfTextoDoHistorico.getText().trim().equals("") || jtxfTextoDoHistorico.getText().trim().length() < 1)
                  //{
                  //  JOptionPane.showMessageDialog(null,"Digite o Texto do Hist�rico", "Display",JOptionPane.PLAIN_MESSAGE);
                  //  return;
                  //}
                  break; 
           }
           jpnlStatus.setBackground(Color.cyan);
           jlblStatus.setBackground(Color.cyan);
           jlblStatus.setText("Inativo");

           setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
           String strNovoCodigo = "";
           intStatus = 0; //0=inativo, 1=incluir, 2=alterar
           bloquearCampos();
*/
         }
       });
       //.................... fim Gravar .........................

       //====================== Excluir ==========================
       jbtnExcluir.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent evt)
         {  //

//           excluirLancamento();
/*
           // ------------ ver se h� opera��o em curso ----------------
           if(intStatus > 0)
           {
              JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
              return;
           }
           //----------------------------------------------
           if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
                  "Deseja mesmo excluir?",
                  null, //BOX_TITLE,
                  JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
           {
             bloquearCampos();
             return;
           }
           //JOptionPane.showMessageDialog(null,"Aqui ser� executada a rotina de exclus�o ", "Display",JOptionPane.PLAIN_MESSAGE);
           //#################################################################
           //=======================================================

           setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
          setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
          String strNovoCodigo = "";
          intStatus = 0; //0=inativo, 1=incluir, 2=alterar
          bloquearCampos();
*/
        }
      });

       //....................... fim Excluir .....................

       //==================== Cancelar ===========================
       jbtnCancelar.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent evt)
         {  //
  //          cancelarLancamento();

/*
           // ------------ ver se h� opera��o em curso ----------------
           if(intStatus < 1)
           {
             return;
           }
           //----------------------------------------------
           intPosicao = intPosicaoAnt;
           int    intCodigoHistorico = 0;
           String strCodigoHistorico = "";
           String strTextoHistorico  = "";

          try
          {
             jpnlStatus.setBackground(Color.cyan);
             jlblStatus.setBackground(Color.cyan);
             jlblStatus.setText("Inativo");
          }
          catch(Exception ex)
          {
            JOptionPane.showMessageDialog(null, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
          }
          //.................................................
          setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
          String strNovoCodigo = "";
          intStatus = 0; //0=inativo, 1=incluir, 2=alterar
          bloquearCampos();
*/
        }
      });

      //..................... fim Cancelar ........................

      //====================================================
      jbtnGravarPartidaMultipla.addActionListener(new java.awt.event.ActionListener() 
      {
        public void actionPerformed(ActionEvent evt) 
        {
        // if(intStatus > 0)
        // {
        //   JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        //   return;
        // }
//        new (); 
        }
      });
      //..................................
//      bloquearCampos();

      //----------------------------------------------------
       //...........................................
         strConsultaSQL = "SELECT * from lancamaux";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_dataLancAux.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         if(conn == null){JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         //m_title.setText(m_dataLancAux.getTitle());
         //m_table.tableChanged(new TableModelEvent(m_dataLancAux));

       //...........................................
      //===============================================
      preencherCamposDaTabela(intPosicao);
      //===============================================
      ULancamentos   lancamentos = new ULancamentos();
      lngClaveMaxima = lancamentos.obterClaveMaximaDaTabelaLancamentos(conn);
      //-------------------------------------------------

      //----------------------------------------------------

      this.setVisible(true);

  } //Fim jbInit


  //===================================================
  public void obterSomasDeLancamAux(Connection con)
  {
    // N�o soma os valores deletados l�gicamente mediante CNPF negativo

    double dblSomaDebitos  = 0;
    double dblSomaCreditos = 0;
    double dblDiferenca    = 0;

    String strSQL          = "";
    ULancamAux lancamaux = new ULancamAux();    
    
    strSQL = "select sum(valordebito) from lancamaux where naoprimeiraformula >= 0";
    dblSomaDebitos  = lancamaux.somarColunaTabelaLancamentos(con, strSQL); 

    strSQL = "select sum(valorcredito) from lancamaux where naoprimeiraformula >= 0";
    dblSomaCreditos = lancamaux.somarColunaTabelaLancamentos(con, strSQL); 

    NumberFormat nf = NumberFormat.getInstance();

    jtxfVlrAcumuladoDebito.setText(nf.format(dblSomaDebitos));    //strSomaDebitos.valueOf(dblSomaDebitos));
    jtxfVlrAcumuladoCredito.setText(nf.format(dblSomaCreditos));    //strSomaCreditos.valueOf(dblSomaCreditos));

    dblDiferenca = dblSomaDebitos - dblSomaCreditos;  
    jtxfDiferenca.setText(nf.format(dblDiferenca));

  }
  //===================================================
  public void obterSomasDeLancamAuxAbsoluta(Connection con)
  {
    // Soma todos valores, inclusive dos registros com CNPF negativo

    double dblSomaDebitos  = 0;
    double dblSomaCreditos = 0;
    //String strSomaDebitos  = "";
    //String strSomaCreditos = "";


    String strSQL          = "";
    ULancamAux lancamaux = new ULancamAux();    
    
    strSQL = "select sum(valordebito) from lancamaux";
    dblSomaDebitos  = lancamaux.somarColunaTabelaLancamentos(con, strSQL); 

    strSQL = "select sum(valorcredito) from lancamaux";
    dblSomaCreditos = lancamaux.somarColunaTabelaLancamentos(con, strSQL); 

    NumberFormat nf = NumberFormat.getInstance();

    jtxfVlrAcumuladoDebito.setText(nf.format(dblSomaDebitos));    //strSomaDebitos.valueOf(dblSomaDebitos));
    jtxfVlrAcumuladoCredito.setText(nf.format(dblSomaCreditos));    //strSomaCreditos.valueOf(dblSomaCreditos));

  }

  //===================================================
  public void preencherCamposDaTabela(int intPosicao)
  {
    //intPosicao = 0;
    String  strClave               = "";
    String  strDataLancam          = "";
    String  strDebitoReduzido      = "";
    String  strDebitoLongo         = "";
    String  strCreditoReduzido     = "";
    String  strCreditoLongo        = "";
    String  strValorDebito         = "";
    String  strValorCredito        = "";
    String  strCodigoHistorico     = "";
    String  strComplemento         = "";
    String  strNaoPrimeiraFormula  = "";
    String  strNomeContaDebito     = "";
    String  strNomeContaCredito    = "";
    String  strTextoCodigoHistorio = "";
    String  strValorPartida        = "";

    double dblSomaDebitos  = 0;
    double dblSomaCreditos = 0;
    double dblDiferenca    = 0;

    ULancamAux lancamaux = new ULancamAux();
    long lngLinhas = 0;

    if(m_dataLancAux.estaVazio() == true)
    {
      lngLinhas = 0;
    } 
    else
    {
      lngLinhas = 1;
    }

//    lngLinhas = lancamaux.verSeTabelaLancamAuxVazia(conn); // problema

    NumberFormat nf = NumberFormat.getInstance(); //getCurrencyInstance(); //
    nf.setMinimumFractionDigits(2);   

    if(lngLinhas > 0)  
    {
//      LancamauxData laux = (LancamauxData)m_dataLancAux.getPosicaoAt(intPosicao);
        
      //----------------------------------------------
      UCalamGeral calamgeral = new UCalamGeral();
//      strDataJava = laux.getDATALANCAM().toString();
      ///jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));
      jtxfDataDoLancamento.setText(strDataJava);

      //jtxfDataDoLancamento.setText(strClave.valueOf(laux.getDATALANCAM()));/
//      jtxfClave.setText(strClave.valueOf(laux.getCLAVE()));
//      jtxfCodRedDebito.setText(strClave.valueOf(laux.getDEBITOREDUZIDO()));
//      jtxfNomeContaDebito.setText(strClave.valueOf(laux.getNOMECONTADEBITO()));
//      jtxfCodContabilDebito.setText(strClave.valueOf(laux.getDEBITOLONGO()));
//      jtxfCodRedCredito.setText(strClave.valueOf(laux.getCREDITOREDUZIDO()));
//      jtxfCodContabilCredito.setText(strClave.valueOf(laux.getCREDITOLONGO()));
//      jtxfNomeContaCredito.setText(strClave.valueOf(laux.getNOMECONTACREDITO()));
//      jtxfValorPartida.setText(strClave.valueOf(laux.getVALORPARTIDA()));
//      jtxfValorPartida.setText(jtxfValorPartida.getText().trim());
//      jtxfCodigoHistorico.setText(strClave.valueOf(laux.getCODIGOHISTORICO()));
//      jtxfTextoHistorico.setText(strClave.valueOf(laux.getTEXTOCODIGOHISTORIO()));
//      jtxfComplemento.setText(strClave.valueOf(laux.getCOMPLEMENTO()));
//      jtxNaoPrimeiraFormula.setText(strClave.valueOf(laux.getNAOPRIMEIRAFORMULA()));
      //jtxfValorPartidaPartidaDebito.setText(strClave.valueOf(laux.getVALORDEBITO()));
      //jtxfValorPartidaPartidaCredito.setText(strClave.valueOf(laux.getVALORCREDITO()));
      //...............................................
      //------------ somar ----------------------------
      //double somarAcumulado(int intDebitoOuCredito) // 1 = debito, 2 = credito
 
      dblSomaDebitos  = somarAcumulado(1); // 1 = debito, 2 = credito
      dblSomaCreditos = somarAcumulado(2);


//      dblSomaDebitos  = lancamaux.somarColunaTabelaLancamentos(conn,"select sum(valordebito) from lancamaux where NAOPRIMEIRAFORMULA >= 0");    //String strConsultaSQL);
//      dblSomaCreditos = lancamaux.somarColunaTabelaLancamentos(conn, "select sum(valorcredito) from lancamaux where NAOPRIMEIRAFORMULA >= 0"); //String strConsultaSQL);

       

      //dblDiferenca    = dblSomaDebitos - dblSomaCreditos; 

      jtxfVlrAcumuladoDebito.setText(nf.format(dblSomaDebitos));
      jtxfVlrAcumuladoCredito.setText(nf.format(dblSomaCreditos));

      String strSomaDebitos  = "";
      String strSomaCreditos = ""; 

      strSomaDebitos  = calamgeral.converterVirgulaParaPontoEmValorMonetarioExcluindoPontosSeparadores(jtxfVlrAcumuladoDebito.getText().trim());
      strSomaCreditos = calamgeral.converterVirgulaParaPontoEmValorMonetarioExcluindoPontosSeparadores(jtxfVlrAcumuladoCredito.getText().trim());

      dblDiferenca = Double.parseDouble(strSomaDebitos.trim()) - Double.parseDouble(strSomaCreditos.trim());

      if(dblDiferenca > 0 || dblDiferenca < 0)
      {
         jtxfDiferenca.setBackground(Color.red);
         jtxfDiferenca.setForeground(Color.white);
      }
      else
      {
         jtxfDiferenca.setBackground(Color.green);
         jtxfDiferenca.setForeground(Color.black); 
      } 

      //JOptionPane.showMessageDialog(null,strSomaDebitos + " | " + strSomaCreditos + " | " + dblDiferenca , "Conferencia", JOptionPane.ERROR_MESSAGE);

      jtxfDiferenca.setText(nf.format(dblDiferenca));
      //===============================================
      //---------------- Lancamento excluido logicamente -------------------
      if(Long.parseLong(jtxNaoPrimeiraFormula.getText().trim()) < 0)
      {
         jtxNaoPrimeiraFormula.setBackground(Color.red);

      }
      else
      {
         jtxNaoPrimeiraFormula.setBackground(Color.green);
      }
      //--------------------------------------------------------------------


    }
    else
    {

      jtxfDataDoLancamento.setText("");
      jtxfClave.setText("");
      jtxfCodRedDebito.setText("");
      jtxfNomeContaDebito.setText("");
      jtxfCodContabilDebito.setText("");
      jtxfCodRedCredito.setText("");
      jtxfCodContabilCredito.setText("");
      jtxfNomeContaCredito.setText("");
      jtxfValorPartida.setText("");
      jtxfValorPartida.setText("");
      jtxfCodigoHistorico.setText("");
      jtxfTextoHistorico.setText("");
      jtxfComplemento.setText("");
      jtxNaoPrimeiraFormula.setText("");

      //------------ somar ----------------------------
      jtxfVlrAcumuladoDebito.setText("");
      jtxfVlrAcumuladoCredito.setText("");
      jtxfDiferenca.setText("");
    }

  }

  //===================================================


  //Overridden so we can exit when window is closed
  protected void processWindowEvent(WindowEvent e) {
    super.processWindowEvent(e);
    if (e.getID() == WindowEvent.WINDOW_CLOSING) {
      System.exit(0);
    }
  }



  //--------------------------------------------------------
  public double somarAcumulado(int intDebitoOuCredito) // 1 = debito, 2 = credito
  {
      double dblSomaAcumulada = 0;

      //public Double getVALORDEBITO() 
      //public Double getVALORCREDITO()

         Enumeration enumer = m_dataLancAux.getElementos(); 
         int    intClave    =  0; 
         String strclave    = "";
         //...............................................

         UCalamGeral calamGeral = new UCalamGeral();

         //----------------------------------------------
         int intIteracoes = 0; 
         while(enumer.hasMoreElements())
         {
           enumer.nextElement();
//           LancamauxData ln = (LancamauxData)m_dataLancAux.getPosicaoAt(intIteracoes); 

           //if(ln.getCLAVE().intValue()  ==  intClave ) 
//           if(ln.getNAOPRIMEIRAFORMULA().doubleValue() > 0)
//           {
//             switch(intDebitoOuCredito)
//             {
//                case 1:
//                  dblSomaAcumulada = dblSomaAcumulada + ln.getVALORDEBITO().doubleValue();
//                  break;
//                case 2:
//                  dblSomaAcumulada = dblSomaAcumulada + ln.getVALORCREDITO().doubleValue();
//                  break;
//                default:
//                  JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Erro Fatal na Soma " + intDebitoOuCredito  , "Mensagem", JOptionPane.ERROR_MESSAGE);
//                  return 0;
//             }
//           }

//           intIteracoes += 1;
         }
         //...............................................
         //} 
         //..............................................
//JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Erro Fatal na Soma " + intDebitoOuCredito  , "Mensagem", JOptionPane.ERROR_MESSAGE);

         return dblSomaAcumulada;
  }
  //-------------------------------------------------------------------


/*
  public static void main(String argv[])
  {
    Connection conn = null;
    int intErro = 0;
    ULancamAux  lancamaux  = new ULancamAux();
    UCalamGeral calamgeral = new UCalamGeral();
    try
    {
      UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
    }
    catch(Exception e)
    {
    }
    //........................................
    final JFrame f = new JFrame("Test SimpleConfirmDialog");
    f.addWindowListener(new WindowAdapter() 
    {
      public void windowClosing(WindowEvent evt) 
      {
        System.exit(0);
      }
    });
    JButton button = new JButton("Press for dialog");
    f.getContentPane().add(button, BorderLayout.CENTER);
    final Connection con = null;

    button.addActionListener(new java.awt.event.ActionListener() 
    {
       public void actionPerformed(ActionEvent evt) 
       {
          //-- 2A -------------- S� PARA TESTES LOCAIS -----------------------  
          //LancamentosMultiplosGui d = new LancamentosMultiplosGui(f, "Lancamentos Multiplos",
          //                        "Versao JDialog", con, 1, "31.12.1999", "31.12.2000");
          LancamentosGui d = new LancamentosGui(f, "Lancamentos",
                                  "Versao JDialog", con, "31.12.1999", "31.12.2000");


       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

    //LancamentosMultiplosGui frame = new LancamentosMultiplosGui(1, "31.12.1999", "31.12.2000");
    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //frame.setVisible(true);



  }
*/

  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 
       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if(aComponent.equals(jtxfDataDoLancamento))
         {
           return LancamentosMultiplosGui.this; //jtxfCodRedDebito;
         }
         else if (aComponent.equals(jtxfCodRedDebito)) 
         { 
           return jtxfCodRedCredito; 
         } 
         else if (aComponent.equals(jtxfCodRedCredito)) 
         { 
           return jtxfValorPartida; //jtxfValor;  
         } 
         else if (aComponent.equals(jtxfValorPartida)) //jtxfValor))  
         {
           return jtxfCodigoHistorico; 
         } 
         else if (aComponent.equals(jtxfCodigoHistorico)) 
         { 
           return jtxfComplemento; //jtxfTextoDoComplemento; 
         } 
         else if (aComponent.equals(jtxfComplemento)) //jtxfTextoDoComplemento)) 
         { 
           return LancamentosMultiplosGui.this; 
         } 
         else if (aComponent.equals(jtxfConsultar)) //jtxfProcurar)) 
         { 
           return LancamentosMultiplosGui.this; 
         } 
         else if (//aComponent.equals(jbtnExcluirPartidaMultipla) ||
                  aComponent.equals(jbtnVoltar2)                ||
                  aComponent.equals(jbtnBalancete)              ||
                  aComponent.equals(jbtnNovoPeriodo)            ||
                  aComponent.equals(jbtnRazao)                  ||
                  aComponent.equals(jbtnPlanoDeContas)          ||
                  aComponent.equals(jbtnHistoricos)             ) //||
                  //aComponent.equals(jbtnMolde)                  ||
                  //aComponent.equals(jbtnAlterarData)            ||
                  //aComponent.equals(jbtnExcluirPartidaMultipla)  )
         {
            return LancamentosMultiplosGui.this;
         } 

         return jtxfCodRedDebito; //tf1; // jtxfDataDoLancamento; //
     } 

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
         if(aComponent.equals(jtxfDataDoLancamento))
         {
           return LancamentosMultiplosGui.this; 
         }
         else if (aComponent.equals(jtxfCodRedDebito)) 
         { 
           return LancamentosMultiplosGui.this; //jtxfDataDoLancamento; 
         } 
         else if (aComponent.equals(jtxfCodRedCredito)) 
         { 
           return jtxfCodRedDebito;  
         } 
         else if (aComponent.equals(jtxfValorPartida)) //jtxfValor))  
         {
           return jtxfCodRedCredito; 
         } 
         else if (aComponent.equals(jtxfCodigoHistorico)) 
         { 
           return jtxfValorPartida; //jtxfValor; 
         } 
         else if (aComponent.equals(jtxfComplemento)) //jtxfTextoDoComplemento)) 
         { 
           return jtxfCodigoHistorico; 
         } 
         else if (aComponent.equals(jtxfConsultar)) //jtxfProcurar)) 
         { 
           return LancamentosMultiplosGui.this; 
         } 
         return jtxfComplemento; //jtxfTextoDoComplemento; //jtxfComplemento; //tf1; 
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
        return LancamentosMultiplosGui.this; //LancamentoMultiploAuxiliarGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return jtxfComplemento; //jtxfTextoDoComplemento; //return jtxfComplemento; //table;
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
       return jtxfDataDoLancamento; //return jtxfCodRedDebito; //tf1; 
     }

   }


  //=================================================


// VK_END       jbtnFim             fim()
// VK_PAGE_UP   jbtnSeguinte        seguinte()
// VK_HOME      jbtnInicio          inicio()
// VK_PAGE_DOWN jbtnAnterior        anterior()
// VK_F4        jbtnVoltar          voltar()
// VK_F8        jbtnGravar          gravarLancamento()
// VK_F7        jbtnCancelar        cancelarLancamento()
// VK_F9        jbtnExcluir         excluirLancamento()
// VK_F6        jbtnAlterar         alterarLancamento()
// VK_F5        jbtnIncluir         incluirLancamento()
// VK_F3        jbtnAchar           Achar() 
// VK_F2        jbtnConsultarConta  consultarContas()

/*
  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();

      //JOptionPane.showMessageDialog(null,"Algo foi digitado " );
      if(     keyCode == KeyEvent.VK_F5)  {incluirLancamento() ; }
      else if(keyCode == KeyEvent.VK_F2)  {consultarContas()   ; }
      else if(keyCode == KeyEvent.VK_F3)  {Achar()             ; }
      else if(keyCode == KeyEvent.VK_F4)  {voltar()            ; }
      else if(keyCode == KeyEvent.VK_F6)  {alterarLancamento() ; }
      else if(keyCode == KeyEvent.VK_F7)  {cancelarLancamento(); }   
      else if(keyCode == KeyEvent.VK_F8)  {gravarLancamento()  ; }
      else if(keyCode == KeyEvent.VK_F9)  {excluirLancamento() ; }
      else if(keyCode == KeyEvent.VK_F11) {jtxfConsultar.requestFocus(); }
      else if(keyCode == KeyEvent.VK_F12) {gravarPartidaMultipla(); }      
      else if(keyCode == KeyEvent.VK_PAGE_UP)   {seguinte()    ; }
      else if(keyCode == KeyEvent.VK_PAGE_DOWN) {anterior()    ; }
      else if(keyCode == KeyEvent.VK_HOME)      {inicio()      ; }
      else if(keyCode == KeyEvent.VK_END)       {fim()         ; }
    }
    public void keyReleased(KeyEvent event)
    {
    }

    public void keyTyped(KeyEvent event)
    {
       //JOptionPane.showMessageDialog(null,"Algo est� sendo preenchido " );
    }

  } //Fim class KeyHandler
*/
  //-------------------------------------------------------------------

/*
  public void fim()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

         intPosicao = m_dataLancAux.getRowCount() - 1;
         m_dataLancAux.getPosicaoAt(intPosicao);
         //JButton button = (JButton)evt.getSource();
         int index = intPosicao; 
         preencherCamposDaTabela(intPosicao);
  }
*/
  //-------------------------------------------------------------------
  /*
  public void inicio()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

         intPosicao = 0;
         m_dataLancAux.getPosicaoAt(intPosicao);
         //JButton button = (JButton)evt.getSource();
         int index = intPosicao; 
         preencherCamposDaTabela(intPosicao);
  }
*/
  //-------------------------------------------------------------------
  /*
  public void anterior()  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

         intPosicao = intPosicao - 1;
         if(intPosicao < 0) {intPosicao = 0;}
         m_dataLancAux.getPosicaoAt(intPosicao);
         //JButton button = (JButton)evt.getSource();
         int index = intPosicao; 
         //m_table.changeSelection(intPosicao , 0, false, false);
         preencherCamposDaTabela(intPosicao);
        //...............................................
  }
*/
  //-------------------------------------------------------------------
  /*
  public void seguinte()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         intPosicao = intPosicao + 1;
         if(intPosicao >= m_dataLancAux.getRowCount() ) {intPosicao = m_dataLancAux.getRowCount() - 1;}
         m_dataLancAux.getPosicaoAt(intPosicao);
         //JButton button = (JButton)evt.getSource();
         int index = intPosicao; 
         //m_table.changeSelection(intPosicao , // int�rowIndex, 
         //                      0,             // int�columnIndex,
         //                      false,         // boolean�toggle,
         //                      false);        // boolean�extend)
         preencherCamposDaTabela(intPosicao);
         //...............................................
  }
*/
  //-------------------------------------------------------------------
  /*
  public void excluirLancamento() // F9
  {

     int    intErro         = 0;
     ULancamAux  lancamaux  = new ULancamAux();
     UCalamGeral calamgeral = new UCalamGeral();
     String strNaoPrimeira  = "";
     long   lngNaoPrimeira  = 0;
     String strClave        = ""; 

           // ------------ ver se h� opera��o em curso ----------------
           if(intStatus > 0)
           {
              JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
              return;
           }
           //----------------------------------------------
           if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
                  "Deseja mesmo excluir?",
                  null, //BOX_TITLE,
                  JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
           {
             bloquearCampos();
             return;
           }
           //=======================================================
           strClave = jtxfClave.getText().trim();
           //JOptionPane.showMessageDialog(null,"Clave: " + jtxfClave.getText().trim()  + " ClaveMaxima: " + lngClaveMaxima);

      //     if(Long.parseLong(jtxfClave.getText().trim()) > lngClaveMaxima)
      //     { // exclui registro fisicamente
      //        intErro = lancamaux.excluirUmRegistroDaTabelaAuxiliar(conn, strClave);
      //        if(intErro > 0)
      //        {
      //           JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Erro ao marcar Registro " + strClave + " como l�gicamente excluido\n" + calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
      //           return;
      //        } 
      //     }
      //     else
      //     { // exclui registro logicamente
             if(Long.parseLong(jtxNaoPrimeiraFormula.getText().trim()) >= 0 )
             {
               //-------------------- marcar registro como excluido ---------------
               strNaoPrimeira = jtxNaoPrimeiraFormula.getText().trim();
               intErro = lancamaux.alterarUmCampoDeUmRegistro(conn, 
                  strClave              , //strClave, 
                  "NAOPRIMEIRAFORMULA"  , //strCampo, 
                  "-" + strNaoPrimeira  , //strNovoConteudo,
                  false                   //bolComAspasSimples
                 );
               if(intErro > 0)
               {
                 JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Erro ao marcar Registro " + strClave + " como l�gicamente excluido\n" + calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
                 return;
               } 
             }
             else
             { 
               //-------------------- marcar registro como reincluido ---------------
               lngNaoPrimeira = Long.parseLong(jtxNaoPrimeiraFormula.getText().trim()) * -1;
               jtxNaoPrimeiraFormula.setText(Long.toString(lngNaoPrimeira));
               strNaoPrimeira = jtxNaoPrimeiraFormula.getText().trim();
               intErro = lancamaux.alterarUmCampoDeUmRegistro(conn, 
                  strClave              , //strClave, 
                  "NAOPRIMEIRAFORMULA"  , //strCampo, 
                  strNaoPrimeira        , //strNovoConteudo,
                  false                   //bolComAspasSimples
                 );
               if(intErro > 0)
               {
                 JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Erro ao marcar Registro " + strClave + " como l�gicamente excluido\n" + calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
                 return;
               } 

             }

      //     }




          m_dataLancAux.getPosicaoAt(intPosicao);
          int index = intPosicao; 
       //...........................................
         strConsultaSQL = "SELECT * from lancamaux";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_dataLancAux.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         if(conn == null){JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));

        //...........................................
        //===============================================
        preencherCamposDaTabela(intPosicao);
        //===============================================

          //========================================================
          setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
          setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
          String strNovoCodigo = "";
          intStatus = 0; //0=inativo, 1=incluir, 2=alterar
          bloquearCampos();


  } //Fim excluirLancamento F9
*/
  //----------------------- gravarLancamento --------------------------------------------
  /*
  public void gravarLancamento() //F8
  {

           // ------------ ver se h� opera��o em curso ----------------
           if(intStatus < 1)
           {
             JOptionPane.showMessageDialog(null,"Nenhuma opera��o est� em curso. Execute antes Incluir ou Alterar", "Display",JOptionPane.PLAIN_MESSAGE);
             bloquearCampos();
             return;
           }



//  jtxfDataDoLancamento
//  jtxfClave
//  jtxfCodRedDebito
//  jtxfCodContabilDebito
//  jtxfNomeContaDebito
//  jtxfCodRedCredito
//  jtxfCodContabilCredito
//  jtxfNomeContaCredito
//  jtxfValorPartida
//  jtxfCodigoHistorico
//  jtxfTextoHistorico
//  jtxfComplemento
//  jtxfVlrAcumuladoDebito
//  jtxfVlrAcumuladoCredito
//  jtxNaoPrimeiraFormula
//  jtxfDiferenca
//  jtxfConsultar


      String strDataAjeitada = "";
      UParamVar paramvar = new UParamVar();
      UCalamGeral calamgeral = new UCalamGeral();

           String strValorDebito  = "";
           String strValorCredito = "";

           // ------------ ver se h� opera��o em curso ----------------
           if(intStatus < 1)
           {
             JOptionPane.showMessageDialog(null,"Nenhuma opera��o est� em curso. Execute antes Incluir ou Alterar", "Display",JOptionPane.PLAIN_MESSAGE);
             bloquearCampos();
             return;
           }
           //------------------------- ver se clave � n�mero Inteiro -------
           int intErro = 0;           
           intErro = calamgeral.conferirNumeroInteiro(jtxfClave.getText().trim());
           if(intErro > 0)
           { 
             JOptionPane.showMessageDialog(null,"Clave: " + calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           //----------------- verificar se o campo de data est� vazio ------
           if(jtxfDataDoLancamento.getText().trim().equals("") )  
           {
              JOptionPane.showMessageDialog(LancamentosMultiplosGui.this,"O campo Data do Lan�amento est� em branco\no que � inadmissivel", "Erro Bug",JOptionPane.PLAIN_MESSAGE);
              //jtxfDataDoLancamento.setText(calamgeral.obterDAtaDeHoje("."));
              //String strDataDeTeste = JOptionPane.showInputDialog(LancamentosMultiplosGui.this, 
              //             "Digite a data", "Data para Teste ( entre " + strPeriodoInicio + " e " + strPeriodoFim + ")" , 
              //             JOptionPane.QUESTION_MESSAGE);
              //if(strDataDeTeste == null)
              //{  
              //  JOptionPane.showMessageDialog(null,"Erro na digita��o da Data de Teste", "Erro",JOptionPane.PLAIN_MESSAGE);
              //  return;
              //}
              //else 
              //{
              //   jtxfDataDoLancamento.setText(strDataDeTeste.trim());
              //}
           }  
           //---------------------- ajeitar e verificar data ----------------
           strDataAjeitada = calamgeral.ajeitarData(jtxfDataDoLancamento.getText().trim());
           if(strDataAjeitada.equals("Erro - digite uma data"))
           {
             jtxfDataDoLancamento.setText("");
             JOptionPane.showMessageDialog(null,"Erro - digite uma data", "Erro",JOptionPane.PLAIN_MESSAGE);  
             return;
           }
           jtxfDataDoLancamento.setText(strDataAjeitada.trim());
           intErro = 0;           
           intErro = calamgeral.conferirFormatoDeData(strDataAjeitada.trim()); 
           if(intErro > 0)
           { 
             JOptionPane.showMessageDialog(null,"Data: " + calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           //verificar se dentro do periodo cont�bil
           if(paramvar.bolVerificarSeDataEmPeriodo(conn, strDataAjeitada.trim()) == false)
           {
              JOptionPane.showMessageDialog(null,"A Data digitada est� fora do Per�odo Cont�bil (Exerc�cio)", "Erro",JOptionPane.PLAIN_MESSAGE);
              return;
           }

           // --------------------- verificar se C�digo Reduzido D�bito � numero inteiro --------------
           if(jtxfCodRedDebito.getText().trim().equals("") )
           {
             JOptionPane.showMessageDialog(null,"C�digo Reduzido D�bito: n�o pode ficar em branco" , "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           intErro = 0;           
           intErro = calamgeral.conferirNumeroInteiro(jtxfCodRedDebito.getText().trim());
           if(intErro > 0)
           { 
             JOptionPane.showMessageDialog(null,"C�digo Reduzido D�bito: " + calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }

           //---------------------------- verificar se C�digo Reduzido Cr�dito � numero inteiro
           if(jtxfCodRedCredito.getText().trim().equals("") )
           {
             JOptionPane.showMessageDialog(null,"C�digo Reduzido Cr�dito: n�o pode ficar em branco" , "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           intErro = 0;           
           intErro = calamgeral.conferirNumeroInteiro(jtxfCodRedCredito.getText().trim());
           if(intErro > 0)
           { 
             JOptionPane.showMessageDialog(null,"C�digo Reduzido Cr�dito: " + calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           //----------------------Verificar se valor � um valor monet�rio -------------------------------
           if(jtxfValorPartida.getText().trim().equals("") ) //jtxfValor
           {
             JOptionPane.showMessageDialog(null,"Valor: n�o pode ficar em branco" , "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           intErro = 0;           
           intErro = calamgeral.conferirValorMonetario(jtxfValorPartida.getText().trim()); //jtxfValor
           if(intErro > 0)
           { 
             JOptionPane.showMessageDialog(null,jtxfValorPartida.getText().trim() + " Valor: " + calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           String strValorMonetario = "";
           strValorMonetario = calamgeral.converterVirgulaParaPontoEmValorMonetario(jtxfValorPartida.getText().trim()); //String strValorMonetario)
           
           // --------------------------- Verificar se o C�digo do Hist�rico � um numero inteiro ---------------------
           if(jtxfCodigoHistorico.getText().trim().equals("") )  //jtxfCodigoDoHistorico
           {
             JOptionPane.showMessageDialog(null,"C�digo do Hist�rico: n�o pode ficar em branco" , "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           intErro = 0;           
           intErro = calamgeral.conferirNumeroInteiro(jtxfCodigoHistorico.getText().trim());
           if(intErro > 0)
           { 
             JOptionPane.showMessageDialog(null,"C�digo do Hist�rico: " + calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           //JOptionPane.showMessageDialog(null,"Ponto 1", "Rastreamento",JOptionPane.PLAIN_MESSAGE);
           //========================= buscar os elementos faltantes ===============================

           //---------- Verificar se Codigo Reduzido Debito � igual ao Codigo Reduzido Credito -----
           int intCodigoReduzidoDebito  = Integer.parseInt(jtxfCodRedDebito.getText().trim());           
           int intCodigoReduzidoCredito = Integer.parseInt(jtxfCodRedCredito.getText().trim());
           if(intCodigoReduzidoDebito == intCodigoReduzidoCredito)
           {
             JOptionPane.showMessageDialog(null,"Os C�digos Reduzidos D�bito e Cr�dito n�o podem ser iguais", "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           //------------------- codigo contabil debito ---------------------------------------
           String strErro = "";
           UPlanoContas planodecontas = new UPlanoContas(); 
           //int intCodigoReduzidoDebito = Integer.parseInt(jtxfCodRedDebito.getText().trim());
           if(intCodigoReduzidoDebito > 0)
           {
             strErro = planodecontas.obterCodigoContabil(conn, intCodigoReduzidoDebito);
             if(strErro.substring(0,1).equals("-"))
             {
               JOptionPane.showMessageDialog(null,"Erro na obten��o do C�digo Cont�bil D�bito" , "Erro",JOptionPane.PLAIN_MESSAGE);
               return;
             }
             else
             {
               jtxfCodContabilDebito.setText(strErro.trim()); //jtxfPlanConDebito
             }
           }
           else
           {
               jtxfCodContabilDebito.setText("*"); //jtxfPlanConDebito
               if(intStatus == 1)
               { 
                 jtxNaoPrimeiraFormula.setText(jtxfClave.getText().trim()); //jtxfNaoPrimeiraFormula
               }
           } 
           //------------------- nome da conta debito ----------------------------------------
           if(intCodigoReduzidoDebito > 1)
           {
             strErro = planodecontas.obterNomeDaConta(conn, intCodigoReduzidoDebito);
             if(strErro.substring(0,1).equals("-"))
             {
               JOptionPane.showMessageDialog(null,"Erro na obten��o do Nome da Conta D�bito" , "Erro",JOptionPane.PLAIN_MESSAGE);
               return;
             }
             else
             {
               jtxfNomeContaDebito.setText(strErro.trim());
             }
             //jtxfNomeContaDebito.setText(planodecontas.obterNomeDaConta(conn, intCodigoReduzidoDebito));
           }
           else
           {
              jtxfNomeContaDebito.setText("*");
           }
           //--------------------codigo contabil credito -------------------------------------
           //int intCodigoReduzidoCredito = Integer.parseInt(jtxfCodRedCredito.getText().trim());
           if(intCodigoReduzidoCredito > 0)
           {
             strErro = planodecontas.obterCodigoContabil(conn, intCodigoReduzidoCredito);
             if(strErro.substring(0,1).equals("-"))
             {
               JOptionPane.showMessageDialog(null,"Erro na obten��o do C�digo Cont�bil Cr�dito" , "Erro",JOptionPane.PLAIN_MESSAGE);
               return;
             }
             else
             {
               jtxfCodContabilCredito.setText(strErro.trim()); //jtxfPlanConCredito
             }
           }
           else
           {           
              jtxfCodContabilCredito.setText("*"); //jtxfPlanConCredito
              if(intStatus == 1)
              { 
                jtxNaoPrimeiraFormula.setText(jtxfClave.getText().trim()); //jtxfNaoPrimeiraFormula
              }
           }
           //--------------------- nome da conta credito -------------------------------------
           if(intCodigoReduzidoCredito > 1)
           {
             strErro = planodecontas.obterNomeDaConta(conn, intCodigoReduzidoCredito);
             if(strErro.substring(0,1).equals("-"))
             {
               JOptionPane.showMessageDialog(null,"Erro na obten��o do Nome da Conta Cr�bito" , "Erro",JOptionPane.PLAIN_MESSAGE);
               return;
             }
             else
             {
               jtxfNomeContaCredito.setText(strErro.trim());
             }
             //jtxfNomeContaCredito.setText(planodecontas.obterNomeDaConta(conn, intCodigoReduzidoCredito));
           }
           else
           {
              jtxfNomeContaCredito.setText("*");
           }
          //----------------------- valor debito -------------------------------------------
          strValorDebito = strValorMonetario;                     
          if(intCodigoReduzidoDebito < 1)
          {
             strValorDebito = "0";
          }
          //------------------------ valor credito -------------------------------------------            
          strValorCredito = strValorMonetario;
          if(intCodigoReduzidoCredito < 1)
          {
             strValorCredito = "0";
          }
          //------------------------- texto do Codigo do Historico ---------------------------
          UHistoricos historicos = new UHistoricos();
          int intCodigoHistorico = Integer.parseInt(jtxfCodigoHistorico.getText().trim()); //jtxfCodigoDoHistorico
          if(intCodigoHistorico > 0)
          {
             strErro = historicos.obterTextoDoHistorico(conn, intCodigoHistorico);
             if(strErro.substring(0,1).equals("-"))
             {
               JOptionPane.showMessageDialog(null,"Erro na obten��o do Texto do Historico" , "Erro",JOptionPane.PLAIN_MESSAGE);
               return;
             }
             else
             {
               jtxfTextoHistorico.setText(strErro.trim()); //jtxfTextoDoHistorico
             }
          }
          else          
          {
            jtxfTextoHistorico.setText("-"); //jtxfTextoDoHistorico
          }
          //----------------------------------------------------------------------------------- 
          //JOptionPane.showMessageDialog(null,"Ponto 2", "Rastreamento",JOptionPane.PLAIN_MESSAGE);
           //==================== verificar se � Partida M�ltipla ======================
           int intOperacaoLancMult = 0;
           intOperacaoLancMult = intStatus;
           long lngNaoPrimeiraFormula = Long.parseLong(jtxNaoPrimeiraFormula.getText().trim()); //jtxfNaoPrimeiraFormula

           if(intCodigoReduzidoDebito  > 0 &&
              intCodigoReduzidoCredito > 0 &&
              lngNaoPrimeiraFormula > 0)
           {
               JOptionPane.showMessageDialog(null,"Voc� n�o pode transformar um Lancamento M�ltiplo\numm Lan�amento Simples" , "Erro",JOptionPane.PLAIN_MESSAGE);
               return;
           }

           ULancamAux lancamaux = new ULancamAux();

           if(intCodigoReduzidoDebito  < 1 ||
              intCodigoReduzidoCredito < 1 ||
              lngNaoPrimeiraFormula > 0)
           {

               //JOptionPane.showMessageDialog(null,"Lancamento Multiplo" , "Teste",JOptionPane.PLAIN_MESSAGE);
             switch(intStatus)
             {
//  .jtxfDataDoLancamento
//  .jtxfClave
//  .jtxfCodRedDebito
//  .jtxfCodContabilDebito
//  .jtxfNomeContaDebito
//  .jtxfCodRedCredito
//  .jtxfCodContabilCredito
//  .jtxfNomeContaCredito
//  .jtxfValorPartida
//  .jtxfCodigoHistorico
//  .jtxfTextoHistorico
//  .jtxfComplemento
//  jtxfVlrAcumuladoDebito
//  jtxfVlrAcumuladoCredito
//  .jtxNaoPrimeiraFormula
//  jtxfDiferenca
//  jtxfConsultar

       

               case 1: // Incluir
                     jtxNaoPrimeiraFormula.setText(strCodigoNaoPrimeiraFormulaFixo.trim());

                 intErro = lancamaux.incluirRegistro(conn,
                     jtxfClave.getText().trim()             , // strClaveAux,             //long
                     jtxfDataDoLancamento.getText().trim()  , // strDataLamcamAux,        //String
                     jtxfCodRedDebito.getText().trim()      , // strDebitoReduzidoAux,    //long
                     jtxfCodContabilDebito.getText().trim() , // strDebitoLongoAux,       //String
                     jtxfCodRedCredito.getText().trim()     , // strCreditoReduzidoAux,   //long
                     jtxfCodContabilCredito.getText().trim(), // strCreditoLongoAux,      //String
                     strValorDebito.trim()                  , // strValorDebitoAux,       //double
                     strValorCredito.trim()                 , // strValorCreditoAux,      //double
                     jtxfCodigoHistorico.getText().trim()   , // strCodigoHistoricoAux,   //int
                     jtxfComplemento.getText().trim()       , // strComplementoAux,       //String
                     jtxNaoPrimeiraFormula.getText().trim() , // strNaoPrimeiraAux,       //long
                     jtxfNomeContaDebito.getText().trim()   , // strNomeContaDebitoAux,   //String
                     jtxfNomeContaCredito.getText().trim()  , // strNomeContaCreditoAux,  //String
                     jtxfTextoHistorico.getText().trim()    , // strTextoCodHistoricoAux, //String
                     jtxfValorPartida.getText().trim()) ;             // strValorPartidaAux) ;    //String 
   
                     if(intErro > 0)
                     {
                       JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Erro ao incluir Registo na Tabela Auxiliar de Lan�amentos " + calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
                       return;
                     }          
                    lngClaveMaximaAux = Long.parseLong(jtxfClave.getText().trim()); //strClaveAux.trim());
                    break;
               case 2: //Alterar
                  //JOptionPane.showMessageDialog(null,"Ponto 3", "Rastreamento",JOptionPane.PLAIN_MESSAGE);
                  intErro = lancamaux.alterarUmRegistroEmLancamAux(conn,
                     jtxfClave.getText().trim()             , // strClaveAux,             //long
                     jtxfDataDoLancamento.getText().trim()  , // strDataLamcamAux,        //String
                     jtxfCodRedDebito.getText().trim()      , // strDebitoReduzidoAux,    //long
                     jtxfCodContabilDebito.getText().trim() , // strDebitoLongoAux,       //String
                     jtxfCodRedCredito.getText().trim()     , // strCreditoReduzidoAux,   //long
                     jtxfCodContabilCredito.getText().trim(), // strCreditoLongoAux,      //String
                     strValorDebito.trim()                  , // strValorDebitoAux,       //double
                     strValorCredito.trim()                 , // strValorCreditoAux,      //double
                     jtxfCodigoHistorico.getText().trim()   , // strCodigoHistoricoAux,   //int
                     jtxfComplemento.getText().trim()       , // strComplementoAux,       //String
                     jtxNaoPrimeiraFormula.getText().trim() , // strNaoPrimeiraAux,       //long
                     jtxfNomeContaDebito.getText().trim()   , // strNomeContaDebitoAux,   //String
                     jtxfNomeContaCredito.getText().trim()  , // strNomeContaCreditoAux,  //String
                     jtxfTextoHistorico.getText().trim()    , // strTextoCodHistoricoAux, //String
                     jtxfValorPartida.getText().trim() );              // strValorPartidaAux) ;    //String 

                    if(intErro > 0)
                    {
                      JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Erro ao preencher a Tabela Auxiliar de Lan�amentos " + calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
                      return;
                    }          
                    //lngClaveMaximaAux = Long.parseLong(strClaveAux.trim());
                    break; 
             }


           }
           else
           {
             //==================== Incluir ou Alterar Partida Simples ===================
             JOptionPane.showMessageDialog(null,"Partidas Simples n�o s�o permitidas aqu�", "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           } 
           //JOptionPane.showMessageDialog(null,"Ponto 4", "Rastreamento",JOptionPane.PLAIN_MESSAGE);
           jpnlStatus.setBackground(Color.cyan);
           jlblStatus.setBackground(Color.cyan);
           jlblStatus.setText("Inativo");

           //-----------------------------------
           //lngCNPF = verSeTabelaLancamAuxVazia(conn);
           if(lancamaux.verSeTabelaLancamAuxVazia(conn) < 1)
           {
              intPosicao = 0;
           }
           else
           {
              m_dataLancAux.getPosicaoAt(intPosicao);
              int index = intPosicao; 
           }
         //...........................................
         strConsultaSQL = "SELECT * from lancamaux";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_dataLancAux.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         if(conn == null){JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));

         //...........................................
         //===============================================
         preencherCamposDaTabela(intPosicao);
         //===============================================

         //========================================================
         //setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         String strNovoCodigo = "";
         intStatus = 0; //0=inativo, 1=incluir, 2=alterar
         bloquearCampos();

//orton


  } //Fim gravarLancamento() //F8
*/
  //-------------------------------------------------------------------
  /*
  public void cancelarLancamento()  //F7
  {

           // ------------ ver se h� opera��o em curso ----------------
           if(intStatus < 1)
           {
             bloquearCampos();
             return;
           }
           //----------------------------------------------
           intPosicao = intPosicaoAnt;
           int    intCodigoHistorico = 0;
           String strCodigoHistorico = "";
           String strTextoHistorico  = "";

          try
          {
             jpnlStatus.setBackground(Color.cyan);
             jlblStatus.setBackground(Color.cyan);
             jlblStatus.setText("Inativo");
          }
          catch(Exception ex)
          {
            JOptionPane.showMessageDialog(null, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
          }
          //.................................................
          ULancamAux lancamaux = new ULancamAux();
          //lngCNPF = verSeTabelaLancamAuxVazia(conn);
          if(lancamaux.verSeTabelaLancamAuxVazia(conn) < 1) //lngCNPF < 1)
          {
JOptionPane.showMessageDialog(null,"Tabela Vazia");
          }
          else
          {
            m_dataLancAux.getPosicaoAt(intPosicao);
            int index = intPosicao; 

            strConsultaSQL = "SELECT * from lancamaux";
            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            try
            {
              m_dataLancAux.retrieveDataPCLTD(strConsultaSQL, conn);
            }
            catch(Exception ex)
            {
              JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }

            if(conn == null){JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 

            //===============================================
            preencherCamposDaTabela(intPosicao);
            //===============================================
         }
         //...........................................
         //========================================================
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         String strNovoCodigo = "";
         intStatus = 0; //0=inativo, 1=incluir, 2=alterar
         bloquearCampos();

  }  //Fim cancelarLancamento()  //F7
*/

/*
  //-------------------- alterarLancamentos -----------------------------------------------
  public void alterarLancamento()  //F6
  {

             // ------------ ver se h� opera��o em curso ----------------
             if(intStatus > 0)
             {
                JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
                return;
             }
             jpnlStatus.setBackground(new Color(255,255,0)); //Color.cyan);
             jlblStatus.setBackground(new Color(255,255,0)); //Color.green);
             jlblStatus.setText("Alterando");
             String strNovoCodigo = "";
             intStatus = 2; //0=inativo, 1=incluir, 2=alterar
             desBloquearCampos();


  } //Fim alterarLancamento()  //F6
*/
/*
  //-------------------------------------------------------------------
  public void voltar()
  {
     if(intStatus > 0)
     {
       JOptionPane.showMessageDialog(LancamentosMultiplosGui.this,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
       return;
     }
     //----------------------------------------------
     if(JOptionPane.showConfirmDialog(LancamentosMultiplosGui.this, //DialogBoxes.this,
            "Voce vai perder tudo o que digitou.\nConsidere [Gravar Partida M�ltipla F12].\nDeseja voltar assim mesmo?",
            "Voltar sem Gravar" , //null, //BOX_TITLE,
            JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
     {
        bloquearCampos();
        return;
     }
     //----------------------------------------------

     dispose();  //System.exit(0);

  }
*/
  //-------------------------------------------------------------------
  /*
  public void Achar()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         Enumeration enumer = m_dataLancAux.getElementos(); 
         int    intClave    =  0; 
         String strclave    = "";
         //...............................................
         ///int    intClave  = 0;
         strclave = jtxfConsultar.getText();
         strclave = strclave.trim();
         jtxfConsultar.setText(strclave);

         UCalamGeral calamGeral = new UCalamGeral();

         if(calamGeral.verSeStringSoTemNumeros(strclave)== true)
         {
         }
         else
         {
            JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
            return;
         }
         intClave = Integer.parseInt(strclave);
         if(intClave <= 0)
         {
           JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
           return;
         }
         //----------------------------------------------
         int intIteracoes = 0; boolean bolHouveBreak = false;
         while(enumer.hasMoreElements())
         {
           enumer.nextElement();
//           LancamauxData ln = (LancamauxData)m_dataLancAux.getPosicaoAt(intIteracoes); 

 //          if(ln.getCLAVE().intValue()  ==  intClave ) 
 //          {
 //             bolHouveBreak = true;
 //             break;
 //          }

           intIteracoes += 1;
         }
         //...............................................
         if(bolHouveBreak == false)
         {
           // clave n�o encontrada 
           JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "C�digo n�o encontrado" , "Mensagem", JOptionPane.ERROR_MESSAGE);
           jtxfConsultar.setText(""); 
           return;
         } 
         //..............................................
         intPosicao = intIteracoes; 
         preencherCamposDaTabela(intPosicao);

  }
*/
  //-------------------------------------------------------------------
  /*
  public void consultarContas() //F2
  {
         //----------------------------------------------
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         //----------------------------------------------
         //new ConsultarContasGui(); 
         new ConsultarContasGui(LancamentosMultiplosGui.this, "Consultar Contas",
                                  "Versao JDialog", conn);

  }
  //-------------------------------------------------------------------
  public void incluirLancamento()  //F5
  {

      // ------------ ver se h� opera��o em curso ----------------
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         return;
      }
      //------------- retrieve
      intPosicaoAnt = intPosicao;
      try
      {
        jpnlStatus.setBackground(Color.green); //cyan); //.setOpaque(true); 
        jlblStatus.setBackground(Color.green);
        jlblStatus.setText("Incluindo");
      }
      catch(Exception ex)
      {
        JOptionPane.showMessageDialog(null, "Error cancelling: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        bloquearCampos();
      }
      ULancamAux lancamaux = new ULancamAux();
      lngClaveMaximaAux = lngClaveMaximaAux + 1;
      jtxfClave.setText(Long.toString(lngClaveMaximaAux)); // lancamaux.obterClaveMaximaDaTabelaLancamAux(conn) + 1));
      intStatus = 1; //0=inativo, 1=incluir, 2=alterar
      desBloquearCampos();   

  } //Fim incluirLancamento()  //F5

*/
  //====================== Alt + Tecla ==============

//. T  jbtnMostrarTabelaDeLancamentos 
//. V  jbtnVoltar2                    
//. B  jbtnBalancete                  
//. N  jbtnNovoPeriodo                 
//. R  jbtnRazao
//. C  jbtnPlanoDeContas
//. H  jbtnHistoricos
//. M  jbtnMolde
//. A  jbtnAlterarData
//. X  jbtnExcluirPartidaMultipla

  //--------------------------------------------------------------------
  // T
  /*
  public class MostrarTabelaDeLancamentos extends AbstractAction 
  {
    public MostrarTabelaDeLancamentos() 
    {
      putValue(NAME, "Mostrar Tabela de Lan�amentos");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_T));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+T");
      //new ConsultarLancamentosGui(conn);
      new ConsultarLancamentosGui(LancamentosMultiplosGui.this, "Consultar Lancamentos", "Versao JDialog", conn); 
    }
  }
  //------------------------------------------------
  // V  jbtnVoltar2
  public class Voltar2 extends AbstractAction            // ok V
  {
    public Voltar2() 
    {
      putValue(NAME, "Voltar");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_V));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(LancamentosMultiplosGui.this,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+V");
     //----------------------------------------------
     if(JOptionPane.showConfirmDialog(LancamentosMultiplosGui.this, //DialogBoxes.this,
            "Voce vai perder tudo o que digitou.\nConsidere [Gravar Partida M�ltipla F12].\nDeseja voltar assim mesmo?",
            "Voltar sem Gravar" , //null, //BOX_TITLE,
            JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
     {
        bloquearCampos();
        return;
     }
     //----------------------------------------------
      dispose();  //System.exit(0);
    }
  }

  //-------------------------------------------------
  // B  jbtnBalancete
  public class Balancete extends AbstractAction 
  {
    public Balancete() 
    {
      putValue(NAME, "Balancete");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_B));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+B");
      //new RelatorioBalanceteGui(conn);
      new RelatorioBalanceteGui(LancamentosMultiplosGui.this, "Relatorio Balancete", "Versao JDialog", conn); 
    }
  }
  //-------------------------------------------
  // N  jbtnNovoPeriodo
  public class NovoPeriodo extends AbstractAction 
  {
    public NovoPeriodo() 
    {
      putValue(NAME, "Novo Per�odo");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_N));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+N");
      //new GerarDadosBasicosGui(conn);
      //new   GerarDadosBasicosGui(conn, strPeriodoInicio, strPeriodoFim); 
      new GerarDadosBasicosGui(LancamentosMultiplosGui.this, "Gerar Dados B�sicos", "Versao JDialog", conn, strPeriodoInicio, strPeriodoFim); 
    }
  }
*/
/*  
  //-------------------------------------------
  // R  jbtnRazao
  public class Razao extends AbstractAction 
  {
    public Razao() 
    {
      putValue(NAME, "Raz�o");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_R));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+R");
      //new RelatorioRazaoGui(conn);
      new RelatorioRazaoGui(LancamentosMultiplosGui.this, "Relatorio Razao","Versao JDialog", conn);
    }
  }
  //-------------------------------------------
  // C  jbtnPlanoDeContas
  public class PlanoDeContas extends AbstractAction //Alt+C
  {
    public PlanoDeContas() 
    {
      putValue(NAME, "Plano de Contas");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_C));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+C");
      //new PlanoDeContasGui(conn);
     new MostrarPlanoDeContasGui(LancamentosMultiplosGui.this, "Mostrar Plano de Contas", "Versao JDialog", conn);       
   }
  }
  //-------------------------------------------
  // H  jbtnHistoricos
  public class Historicos extends AbstractAction //Alt+H
  {
    public Historicos() 
    {
      putValue(NAME, "Hist�ricos");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_H));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+H");
      //new HistoricosGui(conn); 
      new MostrarHistoricosGui(LancamentosMultiplosGui.this, "Mostrar Historicos", "Versao JDialog", conn);      
    }
  }
  //-------------------------------------------
  // G  jbtnGravarPartidaMultipla
  public class GravarPartidaMultipla extends AbstractAction //Alt+G
  {
    public GravarPartidaMultipla() 
    {
      putValue(NAME, "Gravar Partida M�ltipla F12");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_G));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+G");
      gravarPartidaMultipla();
    }
  }
//ottto
  public void gravarPartidaMultipla() //F12
  {
     //JOptionPane.showMessageDialog(null, "Apertou Alt+G");
    ULancamAux   lancamaux     = new ULancamAux();
    UCalamGeral  calamgeral    = new UCalamGeral();
    UPlanoContas planodecontas = new UPlanoContas();

    double curDiferencaDebCred = 0;
    int    intErro             = 0;
    String strClave            = "";
    //------------- verifica��es preliminares -----------------
    if (intStatus  != 0) 
    {
       JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o" , "Erro", JOptionPane.ERROR_MESSAGE);
       return;
    }
    //-----------------------------------------------
    if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
        "Deseja mesmo gravar na tabela principal de lancamentos?",
         null, //BOX_TITLE,
         JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
    {
      bloquearCampos();
      return;
    }
    //-----------------------------------------------
    double dblSomaDebitos  = 0;
    double dblSomaCreditos = 0;

    dblSomaDebitos  = lancamaux.somarColunaTabelaLancamentos(conn, "select sum(valordebito) from lancamaux where naoprimeiraformula > 0");
    dblSomaCreditos = lancamaux.somarColunaTabelaLancamentos(conn, "select sum(valorcredito) from lancamaux where naoprimeiraformula > 0");

    curDiferencaDebCred = dblSomaDebitos - dblSomaCreditos;
    //JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, curDiferencaDebCred + " " + dblSomaDebitos + " " + dblSomaCreditos, "Erro", JOptionPane.ERROR_MESSAGE);
    //-------------------------- desbalanceamento ----------------
    if(curDiferencaDebCred > 0 || curDiferencaDebCred < 0)
    {
      JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "O Lan�amento M�ltiplo n�o est� balanceado,\no que impede a grava��o na tabela Lancamentos" , "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }

//  jtxfVlrAcumuladoDebito
//  jtxfVlrAcumuladoCredito

    String strVlrAcumuladoDebitoPontoDecimal  = "";
    String strVlrAcumuladoCreditoPontoDecimal = "";

    strVlrAcumuladoDebitoPontoDecimal  = calamgeral.converterVirgulaParaPontoEmValorMonetarioExcluindoPontosSeparadores(jtxfVlrAcumuladoDebito.getText().trim());
    strVlrAcumuladoCreditoPontoDecimal = calamgeral.converterVirgulaParaPontoEmValorMonetarioExcluindoPontosSeparadores(jtxfVlrAcumuladoCredito.getText().trim());

    //--------------------------- verificar se h� claves repetidas ------------------------
    intErro = lancamaux.verificarSeHaClavesRepetidasEmLancamaux(conn);
    if(intErro > 0)
    {  
      JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    //----------------------------- n�o excluir lancamento com valores acumulados nulos ----
    if(Double. parseDouble(strVlrAcumuladoDebitoPontoDecimal)  == 0.0 &&
       Double. parseDouble(strVlrAcumuladoCreditoPontoDecimal) == 0.0 )
    {
      JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "A. Valores Acumulados igual a Zero.\nPara excluir um Lan�amento M�ltiplo Inteiro, volte  para a tela anterior\ne use o bot�o [Excluir] em Lan�amentos M�ltiplos (Campo de c�r verde)" , "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    //----------------------- n�o excluir com todos lancamentos com NPF negativo -------------
    intErro = lancamaux.verificarSeTodosRegistrosTemNPFnegativa(conn);
    if(intErro > 0)
    {  
      JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "B Todos C�digos N�o Primeira Formula -- CNPF -- tem valor negativo.\nPara excluir um Lan�amento M�ltiplo Inteiro, volte para a tela anterior\ne use o bot�o [Excluir] em Lan�amentos M�ltiplos (Campo de c�r verde)" , "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    //--------------------------- verificar se h� CNPF com valor zero ---------------
    intErro = lancamaux.verificarSeHaAlgumCNPFcomValorZero(conn);
    if(intErro > 0)
    {  
      JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "A tabela LancamAux n�o cont�m exclusivamente um Lan�amento M�ltiplo.\nH� C�digo N�o Primeira Formula -- CNPF -- com valor zero" , "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    //--------------------------- verificar se h� apenas um CNPF maior do que zero ---
    intErro = lancamaux.verificarSeHaApenasUmCNPFeDiferenteDeZero(conn);
    if(intErro > 0)
    {  
      JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, intErro + " " + "H� mais do que um C�digo N�o Primeira F�rmula - CNPF" , "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    //------------------------------ Verificar se h� apenas uma data -----------------
    intErro = lancamaux.verificarSeHaApenasUmaData(conn);
    if(intErro > 0)
    {  
      JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "H� mais do que uma Data" , "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    //==========================  EXECUTAR GRAVA��O ==========================
    // Regra para Claves na tabela Lancamentos, no caso de Inclus�o:
    //    Antes de gravar, obter a maior clave na tabela lancamentos e usar
    //    este valor como ponto de partida, somando um (+1) para cada nova Clave


   intErro = lancamaux.gravarLancamentoMultiploParaLancamentos(conn,
                strPeriodoInicio.trim(),
                strPeriodoFim.trim());
    if(intErro > 0)
    {  
      JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    //========================================================================

    dispose();

  }

  //-------------------------------------------
  //-------------------------------------------
// jtxfDataDoLancamento
// jtxfCodRedDebito
// jtxfCodRedCredito
// jtxfValor
// jtxfCodigoDoHistorico
// jtxfTextoDoComplemento
// jtxfProcurar

  //---------------------------------------------------
  public void bloquearCampos()
  {
    jtxfDataDoLancamento.setEditable(false);
    //jtxfDataDoLancamento.setBackground(Color.cyan);

    jtxfCodRedDebito.setEditable(false);
    jtxfCodRedDebito.setBackground(Color.cyan);

    jtxfCodRedCredito.setEditable(false);
    jtxfCodRedCredito.setBackground(Color.cyan);

    jtxfValorPartida.setEditable(false);
    jtxfValorPartida.setBackground(Color.cyan);

    jtxfCodigoHistorico.setEditable(false);
    jtxfCodigoHistorico.setBackground(Color.cyan);

    jtxfComplemento.setEditable(false);
    jtxfComplemento.setBackground(Color.cyan);
  }
  
  public void desBloquearCampos()
  {
    jtxfDataDoLancamento.setEditable(false); //true);
    //jtxfDataDoLancamento.setBackground(Color.white);

    jtxfCodRedDebito.setEditable(true);
    jtxfCodRedDebito.setBackground(Color.white);

    jtxfCodRedCredito.setEditable(true);
    jtxfCodRedCredito.setBackground(Color.white);

    jtxfValorPartida.setEditable(true);
    jtxfValorPartida.setBackground(Color.white);

    jtxfCodigoHistorico.setEditable(true);
    jtxfCodigoHistorico.setBackground(Color.white);

    jtxfComplemento.setEditable(true);
    jtxfComplemento.setBackground(Color.white);
  }
  //.....................................


  //=========================================================
  public void ativarConexaoFirebirdLancamentos() //Connection con)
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
  //==================================================================
*/
	public void executarLancamentosMultiplosGui(Connection con) {
    try {
        // 1. CHAMA O MOTOR GRÁFICO (Estava comentado!)
        //-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
		//------------------------------------
		if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
		else{System.out.println("2. (:-)= Conrexao conn NOT null");}
		//----------------------------------------------------
                con = konn;
        jbInit(); 

        // 2. Configurações de foco que você já tinha
        enableEvents(AWTEvent.WINDOW_EVENT_MASK);
        this.setFocusable(true);
        
        // ... (mantenha a lógica de HashSet para o Enter se desejar) ...

        // 3. O COMANDO MÁGICO (Estava comentado no fim do jbInit)
        this.setVisible(true); 

    } catch(Exception e) {
        System.out.println("Erro ao montar a tela:");
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
    }
	}
	//================================================
//===========================================================
public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
        try {
            // Apenas cria a instância. 
            // Se o seu CONSTRUTOR já chama executarLancamentosMultiplosGui(), 
            // você não precisa chamar mais nada aqui.
            new LancamentosMultiplosGui(null, "Teste", "Msg", null, 0, "", "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    });
}	//==============================================================
    //================================================


    
    
    
    

} //Fim classe
