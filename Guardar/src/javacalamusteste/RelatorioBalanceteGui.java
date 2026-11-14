package javacalamusteste;

//RelatorioBalanceteGui 23-01-2006 Dialog Especial Balancete 

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

//..............................
import java.util.*;
import java.io.*;
//import java.text.*;
//import java.util.Date;
import java.sql.*;
import javax.swing.event.*;
//import javax.swing.table.*;
//..............................


/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class RelatorioBalanceteGui extends JDialog //JFrame 
{
  JPanel contentPane;
  JPanel jPanel1 = new JPanel();
  JPanel jPanel2 = new JPanel();
  JPanel jPanel3 = new JPanel();
  JPanel jPanel4 = new JPanel();
  JPanel jPanel5 = new JPanel();
  JPanel jPanel6 = new JPanel();
  JButton jbtnAjuda = new JButton();
  JButton jbtnEsvaziar = new JButton();
  JButton jbtnPlanoDeContas = new JButton();
  JButton jbtnVoltar = new JButton();
  JTextField jtxfEscolha = new JTextField();
  JLabel jlblEscolha = new JLabel();
  JTextArea jtxaBalancete = new JTextArea();
  JLabel jlblDataInicial = new JLabel();
  JTextField jtxfDataInicial = new JTextField();   
  JLabel jlblDataFinal = new JLabel();
  JTextField jtxfDataFinal = new JTextField();
  JButton jbtnGerarRelatorio = new JButton();
  JButton jbtnSalvarTexto = new JButton();
  JButton jbtnRecuperarTexto = new JButton();
  JButton jbtnImpressoraMatricial = new JButton();
  JButton jbtnImpressoraGrafica = new JButton();
  JLabel jlblImprimirContaCom = new JLabel();
  JLabel jlblTodosValoresNulos = new JLabel();
  JLabel jlblFolhaInicial = new JLabel();
  JTextField jtxfFolhaInicial = new JTextField();
  JButton jbtnAtivar = new JButton();
  JComboBox jcmbxLinhasPorPagina = new JComboBox();
  JButton jbtnOKLinhas = new JButton();
  JLabel jlblImprimirData = new JLabel();
  JLabel jlblDeHoje = new JLabel();
  Border border1;
  TitledBorder titledBorder1;
  Border border2;
  TitledBorder titledBorder2;
  Border border3;
  TitledBorder titledBorder3;
  Border border4;
  TitledBorder titledBorder4;
  Border border5;
  TitledBorder titledBorder5;
  Border border6;

  JScrollPane jscrollpps = new JScrollPane();

  String strBalanceteAjuda = "";
  //------------------------------------------------------
  //JRadioButton jrdbSimTodosValoresNulos   = new JRadioButton();
  //JRadioButton jrbtNaoTodosValoresNulos   = new JRadioButton();
  //JRadioButton jrbtnImprimirDataDeHoje    = new JRadioButton();
  //JRadioButton jrbtnNaoImprimirDataDeHoje = new JRadioButton();

  JRadioButton jrdbSimTodosValoresNulos   = new JRadioButton();
  JRadioButton jrbtNaoTodosValoresNulos   = new JRadioButton();
  final ButtonGroup groupImprimirNulos    = new ButtonGroup();

  JRadioButton jrbtnImprimirDataDeHoje    = new JRadioButton();
  JRadioButton jrbtnNaoImprimirDataDeHoje = new JRadioButton();
  final ButtonGroup groupImprimirDataHoje = new ButtonGroup();

  //-------------------------------------------------------
  private Action SimImprimeValoresNulos = new SimImprimeValoresNulos(); 
  private Action NaoImprimeValoresNulos = new NaoImprimeValoresNulos(); 
  private Action Esvaziar               = new Esvaziar(); 
  private Action Contas                 = new Contas(); 
  private Action SimImprimirDataHoje    = new SimImprimirDataHoje(); 
  private Action NaomprimirDataHoje     = new NaomprimirDataHoje(); 

  Connection conn = null;
  String strMensagem = "";
  //int intMaxLinhas = 0;

  static MyOwnFocusTraversalPolicy newPolicy; 

  String strInicioDoPeriodo = "";
  String strFimDoPeriodo    = "";

  boolean bolNaoPermitidoGerar  = true;
  int     intPrimeiraFolha      = 0;
  int     intMaxLinhas          = 0;
  int     intPrimeiraFolhaNaoOK = 0;
  int     intMaxLinhasNaoOK     = 0;
  int     intTipoImpressao      = 0; // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
  int     intFolhaInicial       = 0;

  //===========================================
  public RelatorioBalanceteGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarRelatorioBalanceteGui(conn);
  }
  //-------------------------------------------
  public RelatorioBalanceteGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;  
     executarRelatorioBalanceteGui(conn);
  }
  //-------------------------------------------
  public RelatorioBalanceteGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;  
     executarRelatorioBalanceteGui(conn);
  }
  //-------------------------------------------
  public void executarRelatorioBalanceteGui(Connection con) 
  {
    int intErro = 0;
    UCalamGeral  calamgeral    = new UCalamGeral();
    UPlanoContas planodecontas = new UPlanoContas();

    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    newPolicy = new MyOwnFocusTraversalPolicy();

    KeyHandler listener = new KeyHandler();
    this.addKeyListener(listener);
    this.setFocusable(true);

    try 
    {
      //JOptionPane.showMessageDialog(null, strMensagem);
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
      Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
      Set newForwardKeys = new HashSet(forwardKeys);
      newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
      setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
      this.setFocusTraversalPolicy(newPolicy);
      //-------------------------------------------------
      intErro = planodecontas.testarGerarPeriodo(conn);
      if(intErro > 0)
      {
         JOptionPane.showMessageDialog(null,calamgeral.textoDeErro(intErro)  );
         bolNaoPermitidoGerar = true;
      }
      else
      {
         bolNaoPermitidoGerar = false;
      }
     
      jbInit();


      //jtxfFolhaInicial.requestFocus();
      //if(conn == null)
      // {
      //   //...............................................................
      //   try 
      //   {
      //      ConectarFirebird fireBird  = new ConectarFirebird();
      //      conn = fireBird.abrirBD();
      //      if(conn == null)
      //      {
      //        System.out.println("1. GerarDadosBasicosGui conec igual null");
      //      }
      //      else
      //      {
      //        System.out.println("2. GerarDadosBasicosGui conec NOT igual null");
      //      }
      //   }
      //   catch(Exception ex) 
      //   {
      //     ex.printStackTrace();
      //   }
      // } 
      // else
      // {
      //   System.out.println("GerarDadosBasicosGui conn diferente de null");
      // }  //fim if..else
       //.................................................

       //Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
       //Set newForwardKeys = new HashSet(forwardKeys);
       //newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
       //setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
       //this.setFocusTraversalPolicy(newPolicy);
   
       //.................................................



    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  }

  //===========================================

  //-----------------------------------------
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();

    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder1 = new TitledBorder(border1, " Imprimir Nulos? ");
    titledBorder1 = new TitledBorder(border1, " Imprimir Nulos? ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border2 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder2 = new TitledBorder(border2, " Dados Iniciais ");
    titledBorder2 = new TitledBorder(border2, " Dados Iniciais ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border3 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder3 = new TitledBorder(border3, " Escolher Linhas ");
    titledBorder3 = new TitledBorder(border3, " Escolher Linhas ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border4 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder4 = new TitledBorder(border4, " Impressoras");
    titledBorder4 = new TitledBorder(border4, " Impressoras ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border5 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder5 = new TitledBorder(border5, " Texto ");
    titledBorder5 = new TitledBorder(border5, " Texto ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border6 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    contentPane.setLayout(null);

    this.setSize(new Dimension(717, 424)); //400, 300));
    this.setTitle("Relat�rio: Balancete  23-01-2006 Dialog");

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
    jtxaBalancete.setText("");
    jtxaBalancete.setBounds(new Rectangle(22, 207, 667, 143));
    jtxaBalancete.setFont(new java.awt.Font("MonoSpaced",0,12));
    jtxaBalancete.setLineWrap(false); //true);
    jtxaBalancete.setFocusable(true); // false); //
    jtxaBalancete.setEditable(true);  //false);  //
    //..........................................................
    jscrollpps.setBorder(BorderFactory.createLineBorder(Color.black));
    jscrollpps.setBounds(new Rectangle(22, 207, 667, 143));   //14, 274, 675, 164));
    jscrollpps.setFocusable(false);
    //..........................................................

    jPanel1.setBackground(Color.lightGray);
    jPanel1.setBorder(titledBorder5);
    jPanel1.setBounds(new Rectangle(23, 10, 346, 51));
    jPanel1.setLayout(null);
    jPanel2.setBackground(Color.lightGray);
    jPanel2.setBorder(titledBorder4);
    jPanel2.setBounds(new Rectangle(415, 10, 271, 53));
    jPanel2.setLayout(null);
    jPanel3.setBackground(Color.pink);
    jPanel3.setBorder(titledBorder1);
    jPanel3.setBounds(new Rectangle(20, 63, 132, 100));
    jPanel3.setLayout(null);
    jPanel4.setBackground(Color.green);
    jPanel4.setBorder(titledBorder2);
    jPanel4.setBounds(new Rectangle(158, 61, 119, 103));
    jPanel4.setLayout(null);
    jPanel5.setBackground(Color.cyan);
    jPanel5.setBorder(titledBorder3);
    jPanel5.setBounds(new Rectangle(286, 62, 117, 101));
    jPanel5.setLayout(null);
    jPanel6.setBackground(Color.yellow);
    jPanel6.setBorder(border6);
    jPanel6.setBounds(new Rectangle(514, 66, 172, 99));
    jPanel6.setLayout(null);

    jbtnAjuda.setBounds(new Rectangle(417, 66, 84, 25));
    jbtnAjuda.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAjuda.setMargin(new Insets(2, 1, 2, 1));
    jbtnAjuda.setText("Ajuda F1");
    jbtnAjuda.setFocusable(false);

    jbtnEsvaziar = new JButton(Esvaziar);
    jbtnEsvaziar.setBounds(new Rectangle(417, 100, 83, 25));
    jbtnEsvaziar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnEsvaziar.setMargin(new Insets(2, 1, 2, 1));
    //jbtnEsvaziar.setText("Esvaziar");
    jbtnEsvaziar.setFocusable(false);

    jbtnPlanoDeContas = new JButton(Contas);
    jbtnPlanoDeContas.setBounds(new Rectangle(418, 138, 83, 25));
    jbtnPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnPlanoDeContas.setMargin(new Insets(2, 1, 2, 1));
    //jbtnPlanoDeContas.setText("Contas");
    jbtnPlanoDeContas.setFocusable(false);

    jbtnVoltar.setBounds(new Rectangle(547, 173, 96, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);

    jtxfEscolha.setText("*");
    jtxfEscolha.setBounds(new Rectangle(120, 167, 334, 29));
    jtxfEscolha.setEditable(true);
    jtxfEscolha.setFocusable(true); 

    jlblEscolha.setFont(new java.awt.Font("Dialog", 0, 15));
    jlblEscolha.setText("Escolha: (F5)");
    jlblEscolha.setBounds(new Rectangle(25, 172, 105, 15));  //85, 15)); 

    strBalanceteAjuda = 
    " Sequ�ncia de Opera��es (Clique dentro e use PageUp e PageDown para ler)" + "\n" +
    "  a) A Data Inicial e a Data Final N�O s�o modific�veis" + "\n" +
    "  b) Digitar a Folha Inicial do Balancete e apertar o bot�o [Ativar]" + "\n" +
    "  c) Escolher linhas por p�gina e apertar o bot�o [OK Linhas] " + "\n" +
    "        60 linhas para impressora matricial " + "\n" +
    "        96 linhas para impressora laser HP " + "\n" +
    "        Digitar manualmente o numero de linhas para outras " + "\n" +
    "           impressoras, tais como a jato de tinta " + "\n" +
    "  d) Para gerar o Raz�o de todo Plano de Contas, digite um asterico " + "\n" +
    "       no campo Escolha; " + "\n" +
    "     Para gerar o Raz�o de apenas uma parte do Plano de Contas, digite " + "\n" +
    "       o C�digo Reduzido ou o C�digo Cont�bil no campo Escolha. Se voc� " + "\n" +
    "       digitar o C�digo Contabil, duas op��es se apresentam: digitar sem " + "\n" +
    "       um ponto final, ou com um ponto final. Exemplo: 1.1 ou 1.1.; se voc� " + "\n" +
    "       digitar 1.1, este c�digo estar� incluido na sele��o; se digitar 1.1. a " + "\n" +
    "       sele��o come�ara a partir de 1.1.1 (experimente, sem imprimir) " + "\n" +
    "  e) Apertar bot�o [Gerar Texto] " + "\n" +
    "  f) Apertar bot�o [Salvar Texto] (obrigat�rio com impressora matricial) " + "\n" +
    "  g) Apertar bot�o [Imprimir Texto] " + "\n" +
    "     (Se foram escolhidas 60 linhas, vai aparecer uma tela preta " + "\n" +
    "      com um menu - selecionar a op��o 1 - Balancete) " + "\n";

    //memImprimBalancete.Font.Name := "Courier New";
    //memImprimBalancete.Font.Size := 8;
    //memImprimBalancete.Text := "";
    //memImprimBalancete.Text := strBalanceteAjuda;


    //jtxaBalancete.setText("Balancete");
    //jtxaBalancete.setBounds(new Rectangle(22, 207, 667, 143));

    jlblDataInicial.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblDataInicial.setText("Data Inicial");
    jlblDataInicial.setBounds(new Rectangle(27, 357, 76, 15));
    jlblDataFinal.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblDataFinal.setText("Data Final");
    jlblDataFinal.setBounds(new Rectangle(254, 359, 87, 15));

    jtxfDataInicial.setText("");
    jtxfDataInicial.setBounds(new Rectangle(115, 357, 96, 21));
    jtxfDataInicial.setEditable(false);
    jtxfDataInicial.setFocusable(false);
    jtxfDataInicial.setBackground(Color.orange);

    jtxfDataFinal.setText("");
    jtxfDataFinal.setBounds(new Rectangle(352, 358, 91, 21));
    jtxfDataFinal.setEditable(false);
    jtxfDataFinal.setFocusable(false);
    jtxfDataFinal.setBackground(Color.orange);

    jbtnGerarRelatorio.setBounds(new Rectangle(16, 16, 73, 25));
    jbtnGerarRelatorio.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnGerarRelatorio.setMargin(new Insets(2, 1, 2, 1));
    jbtnGerarRelatorio.setText("Gerar F8");
    jbtnGerarRelatorio.setFocusable(false);

    jbtnSalvarTexto.setBounds(new Rectangle(117, 15, 73, 25));
    jbtnSalvarTexto.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnSalvarTexto.setMargin(new Insets(2, 1, 2, 1));
    jbtnSalvarTexto.setText("Salvar F6");
    jbtnSalvarTexto.setFocusable(false);

    jbtnRecuperarTexto.setBounds(new Rectangle(226, 15, 96, 25));
    jbtnRecuperarTexto.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnRecuperarTexto.setMargin(new Insets(2, 1, 2, 1));
    jbtnRecuperarTexto.setText("Recuperar F7");
    jbtnRecuperarTexto.setFocusable(false);

    jbtnImpressoraMatricial.setBounds(new Rectangle(22, 20, 101, 25));
    jbtnImpressoraMatricial.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnImpressoraMatricial.setMargin(new Insets(2, 1, 2, 1));
    jbtnImpressoraMatricial.setText("Matricial F9");
    jbtnImpressoraMatricial.setFocusable(false);

    jbtnImpressoraGrafica.setBounds(new Rectangle(148, 18, 99, 25));
    jbtnImpressoraGrafica.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnImpressoraGrafica.setMargin(new Insets(2, 1, 2, 1));
    jbtnImpressoraGrafica.setText("Gr�fica F10");
    jbtnImpressoraGrafica.setFocusable(false);

    jlblImprimirContaCom.setBackground(Color.pink);
    jlblImprimirContaCom.setFont(new java.awt.Font("Dialog", 0, 10));
    jlblImprimirContaCom.setText("Imprimir Contas com");
    jlblImprimirContaCom.setBounds(new Rectangle(14, 24, 108, 15));
    jlblTodosValoresNulos.setFont(new java.awt.Font("Dialog", 0, 10));
    jlblTodosValoresNulos.setText("Todos Valores Nulos");
    jlblTodosValoresNulos.setBounds(new Rectangle(13, 36, 109, 15));

    //---------------- radio buttons ---------------------------------
    jrdbSimTodosValoresNulos = new JRadioButton(SimImprimeValoresNulos);
    jrdbSimTodosValoresNulos.setBackground(Color.pink);
    jrdbSimTodosValoresNulos.setFont(new java.awt.Font("Dialog", 0, 11));
    jrdbSimTodosValoresNulos.setMargin(new Insets(2, 1, 2, 1));
    jrdbSimTodosValoresNulos.setSelected(false); //true);
    //jrdbSimTodosValoresNulos.setText("Sim");
    jrdbSimTodosValoresNulos.setBounds(new Rectangle(7, 52, 75, 23));
    jrdbSimTodosValoresNulos.setFocusable(false);
    jrdbSimTodosValoresNulos.setActionCommand("sim");  

    jrbtNaoTodosValoresNulos = new JRadioButton(NaoImprimeValoresNulos);
    jrbtNaoTodosValoresNulos.setBackground(Color.pink);
    jrbtNaoTodosValoresNulos.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtNaoTodosValoresNulos.setMargin(new Insets(2, 1, 2, 1));
    jrbtNaoTodosValoresNulos.setSelected(true);
    //jrbtNaoTodosValoresNulos.setText("N�o");
    jrbtNaoTodosValoresNulos.setBounds(new Rectangle(6, 71, 63, 23));
    jrbtNaoTodosValoresNulos.setFocusable(false);
    jrbtNaoTodosValoresNulos.setActionCommand("nao");  

    groupImprimirNulos.add(jrdbSimTodosValoresNulos);
    groupImprimirNulos.add(jrbtNaoTodosValoresNulos);

    //---------------------------------------------------------------
    jrbtnImprimirDataDeHoje = new JRadioButton(SimImprimirDataHoje);
    jrbtnImprimirDataDeHoje.setBackground(Color.yellow);
    jrbtnImprimirDataDeHoje.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnImprimirDataDeHoje.setMargin(new Insets(2, 1, 2, 1));
    jrbtnImprimirDataDeHoje.setSelected(true);
    //jrbtnImprimirDataDeHoje.setText("Imprimir Data de Hoje");
    jrbtnImprimirDataDeHoje.setBounds(new Rectangle(11, 42, 139, 23));
    jrbtnImprimirDataDeHoje.setFocusable(false);
    jrbtnImprimirDataDeHoje.setActionCommand("sim");  

    jrbtnNaoImprimirDataDeHoje = new JRadioButton(NaomprimirDataHoje);
    jrbtnNaoImprimirDataDeHoje.setBackground(Color.yellow);
    jrbtnNaoImprimirDataDeHoje.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnNaoImprimirDataDeHoje.setMargin(new Insets(2, 1, 2, 1));
    //jrbtnNaoImprimirDataDeHoje.setText("N�o Imprimir");
    jrbtnNaoImprimirDataDeHoje.setBounds(new Rectangle(10, 64, 117, 23));
    jrbtnNaoImprimirDataDeHoje.setFocusable(false);
    jrbtnNaoImprimirDataDeHoje.setActionCommand("nao");  

    groupImprimirDataHoje.add(jrbtnImprimirDataDeHoje);
    groupImprimirDataHoje.add(jrbtnNaoImprimirDataDeHoje);

//  jrdbSimTodosValoresNulos
//  jrbtNaoTodosValoresNulos
//  groupImprimirNulos

//  jrbtnImprimirDataDeHoje
//  jrbtnNaoImprimirDataDeHoje
//  groupImprimirDataHoje

    //---------------------------------------------------------------

    jlblFolhaInicial.setFont(new java.awt.Font("Dialog", 0, 10));
    jlblFolhaInicial.setText("Folha Inicial F11");
    jlblFolhaInicial.setBounds(new Rectangle(13, 18, 93, 15));

    jtxfFolhaInicial.setText("");
    jtxfFolhaInicial.setBounds(new Rectangle(28, 38, 57, 21));
    jtxfFolhaInicial.setEditable(true);
    jtxfFolhaInicial.setFocusable(true);

    jbtnAtivar.setBounds(new Rectangle(19, 66, 79, 25));
    jbtnAtivar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAtivar.setMargin(new Insets(2, 1, 2, 1));
    jbtnAtivar.setText("Ativar F2");
    jbtnAtivar.setFocusable(false);

    jcmbxLinhasPorPagina.setBounds(new Rectangle(11, 24, 88, 21));
    jcmbxLinhasPorPagina.addItem("60");
    jcmbxLinhasPorPagina.addItem("96");
    jcmbxLinhasPorPagina.setEditable(true);
    jcmbxLinhasPorPagina.setFont(new java.awt.Font("Dialog", 0, 11));
    jcmbxLinhasPorPagina.setFocusable(true);

    jbtnOKLinhas.setBounds(new Rectangle(17, 54, 79, 25));
    jbtnOKLinhas.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnOKLinhas.setMargin(new Insets(2, 1, 2, 1));
    jbtnOKLinhas.setText("OK Linhas F3");
    jbtnOKLinhas.setFocusable(false);

    jlblImprimirData.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblImprimirData.setText("Imprimir a Data");
    jlblImprimirData.setBounds(new Rectangle(12, 5, 84, 15));
    jlblDeHoje.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblDeHoje.setText("de Hoje");
    jlblDeHoje.setBounds(new Rectangle(11, 19, 80, 15));

    contentPane.setFont(new java.awt.Font("MS Sans Serif", 0, 11));
    jPanel1.add(jbtnGerarRelatorio, null);
    jPanel1.add(jbtnRecuperarTexto, null);
    jPanel1.add(jbtnSalvarTexto, null);
    contentPane.add(jPanel3, null);
    //contentPane.add(jtxaBalancete, null);
    contentPane.add(jlblDataInicial, null);
    contentPane.add(jtxfDataInicial, null);
    contentPane.add(jlblDataFinal, null);
    contentPane.add(jtxfDataFinal, null);
    contentPane.add(jPanel1, null);
    contentPane.add(jPanel2, null);
    jPanel4.add(jtxfFolhaInicial, null);
    jPanel4.add(jlblFolhaInicial, null);
    jPanel4.add(jbtnAtivar, null);
    jPanel5.add(jcmbxLinhasPorPagina, null);
    jPanel5.add(jbtnOKLinhas, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jtxfEscolha, null);
    contentPane.add(jlblEscolha, null);
    contentPane.add(jbtnAjuda, null);
    contentPane.add(jbtnEsvaziar, null);
    contentPane.add(jbtnPlanoDeContas, null);
    contentPane.add(jPanel6, null);
    //...................................
    contentPane.add(jscrollpps, null);
    jscrollpps.getViewport().setBackground(jtxaBalancete.getBackground()); //m_table.getBackground());
    jscrollpps.getViewport().add(jtxaBalancete);  //m_table);
    //...................................

    jPanel6.add(jlblImprimirData, null);
    jPanel6.add(jlblDeHoje, null);
    jPanel6.add(jrbtnNaoImprimirDataDeHoje, null);
    jPanel6.add(jrbtnImprimirDataDeHoje, null);
    contentPane.add(jPanel5, null);
    jPanel2.add(jbtnImpressoraMatricial, null);
    jPanel2.add(jbtnImpressoraGrafica, null);
    jPanel3.add(jrdbSimTodosValoresNulos, null);
    jPanel3.add(jrbtNaoTodosValoresNulos, null);
    jPanel3.add(jlblTodosValoresNulos, null);
    jPanel3.add(jlblImprimirContaCom, null);
    contentPane.add(jPanel4, null);

    //.......................................
    //this.setVisible(true);

    //........................................
                    // F1
    jbtnAjuda.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         ajuda();
      }
    });
    //.......................................
                   // F2
    jbtnAtivar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        ativar();
      }
    });
    //.......................................
                 // F3
    jbtnOKLinhas.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        oKLinhas();
      }
    });
    //........................................    
                 // F4
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar(); 
        //dispose();  //System.exit(0);
      }
    });
    //.......................................
                 // F5
    jbtnEsvaziar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         esvaziar();
      }
    });
    //.......................................
              // F6
    jbtnSalvarTexto.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         salvarTexto();
      }
    });
    //.......................................
           // F7
    jbtnRecuperarTexto.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        recuperarTexto();
      }
    });
    //.......................................
           // F8
    jbtnGerarRelatorio.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        intTipoImpressao = 1;
        gerar();
      }
    });
    //.......................................
          // F9
    jbtnImpressoraMatricial.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        impressoraMatricial();
      }
    });
    //.......................................
        // F10
    jbtnImpressoraGrafica.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         impressoraGrafica();
      }
    });
    //.......................................
            // F11 
    jbtnPlanoDeContas.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         planoDeContas();
      }
    });
    //.......................................
    jtxfFolhaInicial.requestFocus();

    UPlanoContas planoDeContas = new UPlanoContas();
    jtxfDataInicial.setText(planoDeContas.obterDataInicial(conn, ".") );
    jtxfDataFinal.setText(planoDeContas.obterDataFinal(conn, ".") );

    this.setVisible(true);


  } //Fim jbInit

  //Overridden so we can exit when window is closed
  protected void processWindowEvent(WindowEvent e) {
    super.processWindowEvent(e);
    if (e.getID() == WindowEvent.WINDOW_CLOSING) {
      System.exit(0);
    }
  }

  public static void main(String argv[])
  {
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
          RelatorioBalanceteGui d = new RelatorioBalanceteGui(f, "Relatorio Balancete",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................
    //RelatorioBalanceteGui frame = new RelatorioBalanceteGui();
    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //frame.setVisible(true);
  }

  //============================================================================
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 

       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if(aComponent.equals(jtxfFolhaInicial))
         {
            return RelatorioBalanceteGui.this;
         } 

         if(aComponent.equals(jcmbxLinhasPorPagina)) //jcmbxEscolherLinhas))
         {
            return RelatorioBalanceteGui.this;
         }
         if(
             aComponent.equals(jtxfEscolha)                 ||
             aComponent.equals(jtxaBalancete)               ||
             aComponent.equals(jtxfDataInicial)             ||
             aComponent.equals(jtxfDataFinal)               ||
             aComponent.equals(jbtnAjuda)                   || // F1
             aComponent.equals(jbtnAtivar)                  || // F2
             aComponent.equals(jbtnOKLinhas)                || // F3
             aComponent.equals(jbtnVoltar)                  || // F4
             aComponent.equals(jbtnEsvaziar)                || // F5
             aComponent.equals(jbtnSalvarTexto)             || // F6
             aComponent.equals(jbtnRecuperarTexto)          || // F7
             aComponent.equals(jbtnGerarRelatorio)           || // F8
             aComponent.equals(jbtnImpressoraMatricial)     || // F9
             aComponent.equals(jbtnImpressoraGrafica)       || // F10
             aComponent.equals(jbtnPlanoDeContas)           || // F11 
             aComponent.equals(jrdbSimTodosValoresNulos)    ||
             aComponent.equals(jrbtNaoTodosValoresNulos)    ||
             aComponent.equals(jrbtnImprimirDataDeHoje)     ||
             aComponent.equals(jrbtnNaoImprimirDataDeHoje)  )
        {
           return RelatorioBalanceteGui.this;
        } 
        return RelatorioBalanceteGui.this;
     } 

//.............................................
/*
  JTextArea jtxaBalancete = new JTextArea();

  +jtxfEscolha         ->
  +jtxaBalancete
  +jtxfDataInicial     ->jcmbxEscolherLinhas
  +jtxfDataFinal
  +jtxfFolhaInicial

  +jcmbxEscolherLinhas ->jtxfEscolha  
   

  .jbtnAjuda         F1
  >+jbtnAtivar        F2
  .jbtnOKLinhas      F3
  .jbtnVoltar        F4
  >+jbtnEsvaziar      F5
  .jbtnSalvarTexto        F6
  .jbtnRecuperarTexto     F7
  .jbtnGerarRelatorio         F8
  .jbtnImpressoraMatricial     F9
  .jbtnImpressoraGrafica       F10
  .jbtnPlanoDeContas        F11

  >jrdbSimTodosValoresNulos
  >jrbtNaoTodosValoresNulos
  >jrbtnImprimirDataDeHoje
  >jrbtnNaoImprimirDataDeHoje
*/
//.........................................................

//  -jtxaRazao
//  -jcmbxCodigoDeBusca
//  -jrbtnNaoImprimirMovimentoZero
//  -jrbtnSimImprimirComMovimentoZero
//  -jrbtnNaoAvancarPagina
//  -jrbtnSimAvancarPagina
//  -jrbtnNaoImprimirDataHoje
//  -jrbtnSimImprimirDataHoje

//  .jbtnAjuda                   F1
//  -jbtnLimparTela              F2
//  .jbtnOkLinhas                F3
//  .jbtnVoltar                  F4
//  .jbtnPlanoDeContas           F11  //F5 
//  .jbtnSalvarTextoTexto             F6
//  .jbtnRecuperarTextoTexto          F7
//  .jbtnGerarRelatorioRelatorio          F8
//  .jbtnImpressoraMatricial     F9
//  .jbtnImpressoraGrafica       F10


//  -jcmbxLinhasPorPagina        E    //= new JComboBox();


//..........................................................................

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
       if(aComponent.equals(jtxfFolhaInicial))
       {
          return RelatorioBalanceteGui.this;
       } 
       if(aComponent.equals(jcmbxLinhasPorPagina)) //jcmbxEscolherLinhas))
       {
          return RelatorioBalanceteGui.this;
       }
       if(
             aComponent.equals(jtxfEscolha)                 ||
             aComponent.equals(jtxaBalancete)               ||
             aComponent.equals(jtxfDataInicial)             ||
             aComponent.equals(jtxfDataFinal)               ||
             aComponent.equals(jbtnAjuda)                   || // F1
             aComponent.equals(jbtnAtivar)                  || // F2
             aComponent.equals(jbtnOKLinhas)                || // F3
             aComponent.equals(jbtnVoltar)                  || // F4
             aComponent.equals(jbtnEsvaziar)                || // F5
             aComponent.equals(jbtnSalvarTexto)             || // F6
             aComponent.equals(jbtnRecuperarTexto)          || // F7
             aComponent.equals(jbtnGerarRelatorio)          || // F8
             aComponent.equals(jbtnImpressoraMatricial)     || // F9
             aComponent.equals(jbtnImpressoraGrafica)       || // F10
             aComponent.equals(jbtnPlanoDeContas)           || // F11 
             aComponent.equals(jrdbSimTodosValoresNulos)    ||
             aComponent.equals(jrbtNaoTodosValoresNulos)    ||
             aComponent.equals(jrbtnImprimirDataDeHoje)     ||
             aComponent.equals(jscrollpps)                  ||
             aComponent.equals(jrbtnNaoImprimirDataDeHoje)  )
       {
         return RelatorioBalanceteGui.this;
       } 
       return RelatorioBalanceteGui.this; 
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
         return RelatorioBalanceteGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return RelatorioBalanceteGui.this; 
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
         return jtxfFolhaInicial;
     }

   }

  //=================================================
  //=================================================
/*
  jbtnAjuda)                   || // F1
  jbtnAtivar)                  || // F2
  jbtnOKLinhas)                || // F3
  jbtnVoltar)                  || // F4
  jbtnEsvaziar)                || // F5
  jbtnSalvarTexto)             || // F6
  jbtnRecuperarTexto)          || // F7
  jbtnGerarRelatorio)          || // F8
  jbtnImpressoraMatricial)     || // F9
  jbtnImpressoraGrafica)       || // F10
  jbtnPlanoDeContas)           || // F11 
*/

  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if(     keyCode == KeyEvent.VK_F1)   {ajuda()              ; }
      else if(keyCode == KeyEvent.VK_F2)   {ativar()             ; }
      else if(keyCode == KeyEvent.VK_F3)   {oKLinhas()           ; }
      else if(keyCode == KeyEvent.VK_F4)   {voltar()             ; }
      else if(keyCode == KeyEvent.VK_F5)   {jtxfEscolha.requestFocus(); } 
      else if(keyCode == KeyEvent.VK_F6)   {salvarTexto()        ; }
      else if(keyCode == KeyEvent.VK_F7)   {recuperarTexto()     ; }
      else if(keyCode == KeyEvent.VK_F8)   {intTipoImpressao = 1 ; gerar()     ; }
      else if(keyCode == KeyEvent.VK_F9)   {impressoraMatricial(); }
      else if(keyCode == KeyEvent.VK_F10)  {impressoraGrafica()  ; }
      else if(keyCode == KeyEvent.VK_F11)  {jtxfFolhaInicial.requestFocus()    ; }
      else if(keyCode == KeyEvent.VK_F12)  {jcmbxLinhasPorPagina.requestFocus(); }
    }
    public void keyReleased(KeyEvent event)
    {
    }
    public void keyTyped(KeyEvent event)
    {
       //JOptionPane.showMessageDialog(null,"Algo est� sendo preenchido " );
    }
  } //Fim class KeyHandler
  //-------------------------------------------------------------------
  //  jbtnAjuda                   F1
  public void ajuda()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F1" );
    //memImprimBalancete.Font.Name := "Courier New";
    //memImprimBalancete.Font.Size := 8;
    //memImprimBalancete.Text := "";
    //memImprimBalancete.Text := strBalanceteAjuda;
    jtxaBalancete.setText(strBalanceteAjuda);     //"Balancete");
    jtxaBalancete.requestFocus();
  }
  //-------------------------------------------------------------------
  //  jbtnLimparTela              F2 +
  public void ativar()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F2" );

    UCalamGeral calamGeral = new UCalamGeral();
    //------------------------ Folha Inicial ----------------------
    //int intFolhaInicial = 0;
    if(calamGeral.verSeStringSoTemNumeros(jtxfFolhaInicial.getText()) == true)
    {
    }
    else
    {
       JOptionPane.showMessageDialog(RelatorioBalanceteGui.this, "A Folha Inicial tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
       intPrimeiraFolhaNaoOK = 0;
       return;
    }
    intFolhaInicial = Integer.parseInt(jtxfFolhaInicial.getText().trim());
    if(intFolhaInicial <= 0)
    {
      JOptionPane.showMessageDialog(RelatorioBalanceteGui.this, "Digite a P�gina Inicial" , "Error", JOptionPane.ERROR_MESSAGE);
      intPrimeiraFolhaNaoOK = 0;
      return;
    }
    intPrimeiraFolhaNaoOK = 1;
   //------------------------------------------------------
  }
  //-------------------------------------------------------------------  
  //  jbtnOkLinhas                F3
  public void oKLinhas()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F3" );
    //------------------------ Linhas por P�gina --------------------
    UCalamGeral calamGeral = new UCalamGeral();
    //int intLinhas = 0;
    String strMaxLinhas = "";
    strMaxLinhas = jcmbxLinhasPorPagina.getSelectedItem().toString();

    if(calamGeral.verSeStringSoTemNumeros(strMaxLinhas) == false)    //boolean
    {
       JOptionPane.showMessageDialog(RelatorioBalanceteGui.this, "Apenas digitos de 0 a 9 podem ser usados" , "Erro", JOptionPane.ERROR_MESSAGE);
       intMaxLinhasNaoOK = 0;
       return;
    }
    //...................................................
    intMaxLinhas =  Integer.parseInt(strMaxLinhas); 
    if(intMaxLinhas < 1)
    {
       JOptionPane.showMessageDialog(RelatorioBalanceteGui.this, "A quantidade de linhas tem que ser maior do que zero" , "Erro", JOptionPane.ERROR_MESSAGE);
       intMaxLinhasNaoOK = 0;
       return;
    }
    //...................................................

    if(calamGeral.verSeStringSoTemNumeros(strMaxLinhas.trim()) == true) // jcbxEcolherLinhas.getSelectedItem().toString()) == true)
    {
       JOptionPane.showMessageDialog(RelatorioBalanceteGui.this, jcmbxLinhasPorPagina.getSelectedItem().toString() + " linhas\nSe voc� digitou um valor diferente, aperte Enter depois de digitar");
    }
    else
    {
       JOptionPane.showMessageDialog(RelatorioBalanceteGui.this, "Selecione a quantidade de Linhas por P�gina;\nSe digitar valor diferente de 60 ou 96\naperte Enter" , "Error", JOptionPane.ERROR_MESSAGE);
       intMaxLinhasNaoOK = 0;
       return;
    }
    //...................................................
    intMaxLinhas =  Integer.parseInt(strMaxLinhas); 
    intMaxLinhasNaoOK = 1;
  }
  //-------------------------------------------------------------------
  //  jbtnVoltar               F4
  public void voltar()
  {
    dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //  esvaziar                   
  public void esvaziar()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F5" );
  }
  //-------------------------------------------------------------------  
  //  jbtnSalvarTexto             F6
  public void salvarTexto()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F6" );
     int intQuantidadeDeLinhas = 0;
     if(jtxaBalancete.getText().trim().equals(""))   
     {
        JOptionPane.showMessageDialog(null,"N�o h� Texto para Salvar" ); 
        return;
     }
     else
     {
        intQuantidadeDeLinhas = jtxaBalancete.getLineCount();
        //JOptionPane.showMessageDialog(null,"Quantidade de Linhas " + intQuantidadeDeLinhas);      
     }
     //---------------------- Abrir arquivo de saida ---------------------     
     FileOutputStream fout;
     int    intCaractereExportar = 0;
     String strLinhaExportar     = "";

     try
     {
       fout = new FileOutputStream("Balncete.txt");
     }
     catch(FileNotFoundException e)
     {
       //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
       JOptionPane.showMessageDialog(null,"221 Erro ao abrir arquivo de saida Balncete.txt");
       return;
     }
     //......................................................

     strLinhaExportar = jtxaBalancete.getText();

     try
     {
       for(int intK = 0; intK < strLinhaExportar.length(); intK++)
       {
          intCaractereExportar = strLinhaExportar.charAt(intK); //, intK+1) ;
          fout.write(intCaractereExportar);
       }
     }         
     catch(IOException e)
     {
        System.out.println("Erro de Arquivo de Saida");
     }
     //---------------------------------------------------------------
     try
     {
      fout.close();
     }
     catch(Exception e)
     {
       System.out.println("erro ao fechar arquivo Balncete.txt");
     }
     //------------------------------------------------------------
  }
  //-------------------------------------------------------------------  
  //  jbtnRecuperarTexto          F7
  public void recuperarTexto()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F7" );
    String strLinha = "";
    int intI        = 0;

    UCalamGeral  calamgeral  = new UCalamGeral();
    UPlanoContas planoContas = new UPlanoContas();

    //--------------------------------------------------------
    //conn = con;
    if(conn == null)
    try 
    {
      ativarConexaoFirebirdLancamentos();
    }  //Fim Try
    catch(Exception ex) 
    {
      ex.printStackTrace();
    }
    //--------------------------------------------------------
    jtxaBalancete.setText("");

    byte buff[] = new byte[1];
    try 
    {
      InputStream fileIn = new FileInputStream("Balncete.txt");
      while(( intI =  fileIn.read(buff)) != -1)
      {
        String strCaractere = new String(buff);
        if(strCaractere.equals("\n") == true)
        {
          strLinha += strCaractere;
          jtxaBalancete.append(strLinha);
          //..........................................
          strLinha = "";
        }
        else
        {
          strLinha += strCaractere;
        }
      }
    }
    catch(FileNotFoundException e) 
    {
    }
    catch(IOException e) 
    {
    }
    //------------------------------




  }

  //-------------------------------------------------------------------  
  //  jbtnGerar     F8
  public void gerar()
  {
    UCalamGeral calamgeral = new UCalamGeral();
    int intErro = 0;

    intTipoImpressao = 1;  // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica

    //"800 Erro n�o comentado, por desnecess�rio"
    intErro = gerarRelatorio();
    if(intErro == 800)
    {
      return;
    }

    recuperarTexto();
  }

  //-------------------------------------------------------------------  
  //  gerarRelatorio         
  public int gerarRelatorio()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F8" );

    int intErro = 0;

    //intTipoImpressao = 1; // 1 - colocar na tela; 2 - matricial; 3 - grafica

    if( bolNaoPermitidoGerar == true)
    {
      JOptionPane.showMessageDialog(null,"Houve altera��es desde que o Per�odo foi gerado pela �ltima vez. Gere o Per�odo novamente");
      intErro = 800;
      return intErro;
    }
    if(intPrimeiraFolhaNaoOK == 0) 
    {
      JOptionPane.showMessageDialog(null,"Digite o n�mero da Primeira Folha de forma correta e a seguir aperte o bot�o [Ativar F2]");
      intErro = 800;
      return intErro;
    }
    if(intMaxLinhasNaoOK == 0)
    {
      JOptionPane.showMessageDialog(null,"Digite ou selecione o n�mero de Linhas por P�gina e a seguir aperte o bot�o [OK Linhas F3]");
      intErro = 800;
      return intErro;
    }

    //---------------------------------------------------
    if(intMaxLinhas < 1)
    {
      JOptionPane.showMessageDialog(null,"N�o pode ser Zero linhas" );
      intErro = 800;
      return intErro;
    }
    //-------------------- verificar se jtxfEscolha � OK -------
    // em branco, *, codigo reduzido, ou codigo cont�bil.
    String strLinhaDeEntradaAProcessar = "";
    String strCodigoContabilObtido     = "";
    String strLinhaDeFiltragem         = "";
    String GerarLinhaDeFiltragemSQL    = "";
    String strMascara                  = "";
    int    intErro2                    = 0 ;
    int    intCodigoReduzido           = 0 ;

    UParamVar    paramvar      = new UParamVar();
    UCalamGeral  calamgeral    = new UCalamGeral();
    UPlanoContas planodecontas = new UPlanoContas();

    strLinhaDeEntradaAProcessar = jtxfEscolha.getText().trim(); //  Trim(strLinhaDeEntrada);
    strCodigoContabilObtido     = "";

    if (strLinhaDeEntradaAProcessar.trim().equals("*") || // = '*') or
       strLinhaDeEntradaAProcessar.trim().equals("") )    // = '') then
    {
       strLinhaDeFiltragem      = "select * from planodecontas  where codigodeclassificacao like '%' "; //order by codigodeclassificacao";
       GerarLinhaDeFiltragemSQL = strLinhaDeFiltragem;
    }
    else
    {  // batimento contra mascara
      strMascara =  paramvar.obterMascara(conn);
      if(strLinhaDeEntradaAProcessar.trim().length() == strMascara.trim().length())
      {
        intErro = paramvar.batimentoContraMascara(strLinhaDeEntradaAProcessar.trim(), strMascara);
      }
      else
      {
        if(calamgeral.conferirNumeroInteiro(strLinhaDeEntradaAProcessar) > 0)
        { 
          intErro = paramvar.batimentoParcialContraMascara(strLinhaDeEntradaAProcessar.trim(), strMascara);  
        }
        else
        { 
          intErro = 1000; 
        }
      }
      if(intErro == 0)
      {
        strCodigoContabilObtido = strLinhaDeEntradaAProcessar.trim() + "%";
        strLinhaDeFiltragem = "select * from planodecontas where codigodeclassificacao like '" + strCodigoContabilObtido + "'"; // order by codigodeclassificacao";
        GerarLinhaDeFiltragemSQL = strLinhaDeFiltragem;
      }
      else
      {
         intErro2 = calamgeral.conferirNumeroInteiro(strLinhaDeEntradaAProcessar);

         if(intErro2 > 0)
         {
           //ShowMessage('Erro 317: Apenas digitos de 0 a 9 ');
           //GerarLinhaDeFiltragemSQL := '-317';
           JOptionPane.showMessageDialog(null, calamgeral.textoDeErro(intErro) + "\nC�digo Reduzido: " + calamgeral.textoDeErro(intErro2) );
           intErro = 800;
           return intErro;
         }
         else
         {
           //strCodigoContabilObtido = planodecontas.ObterCodigoContabilApartirDoCodigoReduzido(strLinhaDeEntradaAProcessar);
           intCodigoReduzido = Integer. parseInt(strLinhaDeEntradaAProcessar);
           strCodigoContabilObtido = planodecontas.obterCodigoContabilTodosTipos(conn, intCodigoReduzido);

           if(strCodigoContabilObtido.trim().equals("-200") )
           {
              JOptionPane.showMessageDialog(null,"200 Codigo Reduzido N�O encontrado");
              //GerarLinhaDeFiltragemSQL := '-200';
              intErro = 800;
              return intErro;
           }
           else
           {
             strCodigoContabilObtido = strCodigoContabilObtido.trim() + "%";
             strLinhaDeFiltragem = "select * from planodecontas where codigodeclassificacao like '" + strCodigoContabilObtido + "'" ; //order by codigodeclassificacao";
             //GerarLinhaDeFiltragemSQL = strLinhaDeFiltragem;
           }
        }
      }
    }
    //----------------------------------------------------------

    int intImprimirNulos    = 0;
    int intImprimirDataHoje = 0;

    //--------------- ImprimirNulos --------------------------------
    String strChoiceImprimirNulos = groupImprimirNulos.getSelection().getActionCommand();
    if(strChoiceImprimirNulos.equals("sim") == true)
    {
      intImprimirNulos    = 1;   
    } 
    if(strChoiceImprimirNulos.equals("nao") == true)
    {
      intImprimirNulos    = 0; 
      strLinhaDeFiltragem = strLinhaDeFiltragem + " and (saldinicdeb > 0 or saldiniccred > 0 or movdeb > 0 or movcred > 0 or saldfindeb > 0 or saldfincred > 0) ";  
    } 
    strLinhaDeFiltragem = strLinhaDeFiltragem + " order by codigodeclassificacao";
    //---------------- ImprimirDataHoje ----------------------------------
    String strChoiceImprimirDataHoje = groupImprimirDataHoje.getSelection().getActionCommand();
    if(strChoiceImprimirDataHoje.equals("sim") == true)
    {
      intImprimirDataHoje = 1;
    } 
    if(strChoiceImprimirDataHoje.equals("nao") == true)
    {
      intImprimirDataHoje = 0;
    } 

    //intTipoImpressao = 1;     // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica

    //----------------------------------------------------------------- uddo
    String strNomeDaImpressora = "";
    switch(intTipoImpressao)
    {
       case 1:
          strNomeDaImpressora = "balncete.txt";
          break;
       case 2:
          strNomeDaImpressora = "LPT1";
          break;
       case 3:
          strNomeDaImpressora = " ";
          //JOptionPane.showMessageDialog(null,"Op��o ainda n�o implementada" );            
          //intErro = 800;
          //return intErro;

          break;
       default:
          JOptionPane.showMessageDialog(null,"Tipo de Impress�o: op��o imposs�vel" );            
          intErro = 800;
          return intErro;
    }
    //-----------------------------------------------------------------
    PrinterParaArquivoBalancete printerbalancete = new PrinterParaArquivoBalancete();

    //intErro = planodecontas.processarImpressaoBalancete(
    switch(intTipoImpressao)
    {
      case 1:
      case 2:
        intErro = printerbalancete.processarImpressaoBalancete( 
           conn,
           intImprimirNulos,
           intImprimirDataHoje, 
           intMaxLinhas,
           intFolhaInicial,
           intTipoImpressao,     // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
           strLinhaDeFiltragem,
           strNomeDaImpressora
           );   
         break;
      case 3:
        //---------------------------------------------------------------------------------
        ImprimeBalanceteGrafica paraGrafica = new ImprimeBalanceteGrafica();


        paraGrafica.printBalancete(
                 conn               , //         Connection con        ,
                 intImprimirNulos   , // 0 , //  int intValoresNules   ,
                 intMaxLinhas       , //96 , //  int intMaxLinhas      ,
                 intFolhaInicial    , // 1 , //  int intPaginaInicial  ,
                 intImprimirDataHoje, // 1 , //  int intImprimeDataHoje,
                 intFolhaInicial    , // 1 , //  int intLinhaInicial   ,
                 strLinhaDeFiltragem  //   , //  "select * from planodecontas order by codigodeclassificacao", //           String strLinhaDeFiltragemSQL,
                 );

         //---------------------------------------------------------------------------------
         break;
    } //Fim switch

    if(intErro > 0)
    {
      JOptionPane.showMessageDialog(null,calamgeral.textoDeErro(intErro));       
      intErro = 800;
      return intErro;
    }

    intTipoImpressao = 0;     // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
    intPrimeiraFolhaNaoOK = 0;

    return intErro;

  } //Fim gerarRelatorio

  //-------------------------------------------------------------------  
  //  jbtnImpressoraMatricial     F9
  public void impressoraMatricial()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F9" );
    //---------------------------------------------------
    //if(intMaxLinhas > 60)
    //{
    //  JOptionPane.showMessageDialog(null,"Linhas por p�gina superior a 60 linhas.\nAltere as linhas para  60 ou\nuse impressora gr�fica" );
    //  return;
    //}
    //intTipoImpressao = 2;  // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
    //gerarRelatorio();

    intTipoImpressao = 2; // 1 - colocar na tela; 2 - matricial; 3 - grafica
    if(intMaxLinhas == 60)
    {
    }
    else
    {
      JOptionPane.showMessageDialog(RelatorioBalanceteGui.this,"A impressora Matricial exige 60 linhas por p�gina" );
      return;
    }
    if(gerarRelatorio() > 0)
    {
       return;   
    }

  }
  //-------------------------------------------------------------------  
  //  jbtnImpressoraGrafica       F10
  public void impressoraGrafica()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F10" );
    intTipoImpressao = 3;     // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
    //---------------------------------------------------
    //if(intMaxLinhas <= 60)
    //{
    //  JOptionPane.showMessageDialog(null,"Linhas por p�gina igual ou inferior a 60 linhas.\nAltere as linhas para  maior do que 60\nou use impressora matricial" );
    //  return;
    //}
    //gerarRelatorio();
    intTipoImpressao = 3; // 1 - colocar na tela; 2 - matricial; 3 - grafica
    if(gerarRelatorio() > 0)
    {
       return;   
    }


  }
  //-------------------------------------------------------------------  
  //  jbtnPlanoDeContas           F11 
  public void planoDeContas()
  {
    //JOptionPane.showMessageDialog(null,"Temporariamente Desabilitado 2005-12-02" );
    //new MostrarPlanoDeContasGui(conn);
    new MostrarPlanoDeContasGui(RelatorioBalanceteGui.this, "Mostrar Plano de Contas", "Versao JDialog", conn);      
  }
  //-------------------------------------------------------------------  

  //=================================================
  //====================== Alt + Tecla ==============
  //.......................................................
  //        S
  public class SimImprimeValoresNulos extends AbstractAction 
  {
    public SimImprimeValoresNulos() 
    {
      putValue(NAME, "Sim");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_S));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+I");
    }
  }
  //------------------------------------------------------
  //        N
  public class NaoImprimeValoresNulos extends AbstractAction 
  {
    public NaoImprimeValoresNulos() 
    {
      putValue(NAME, "N�o");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_N));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+N");
    }
  }
  //------------------------------------------------------
  //                E
  public class Esvaziar extends AbstractAction 
  {
    public Esvaziar() 
    {
      putValue(NAME, "Esvaziar");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_E));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      jtxaBalancete.setText("");
      jtxfFolhaInicial.requestFocus();
    }
  }
  //.......................................................
  //                C
  public class Contas extends AbstractAction 
  {
    public Contas() 
    {
      putValue(NAME, "Contas");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_C));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+A");
    }
  }
  //------------------------------------------------------
  //------------------------------------------------------
  //                H
  public class SimImprimirDataHoje extends AbstractAction 
  {
    public SimImprimirDataHoje() 
    {
      putValue(NAME, "ImprimirDataDeHoje");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_H));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+L");
    }
  }
  //.......................................................
  //                M
  public class NaomprimirDataHoje extends AbstractAction 
  {
    public NaomprimirDataHoje() 
    {
      putValue(NAME, "N�o Imprimir");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_M));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+A");
    }
  }
  //------------------------------------------------------

  //====================================================================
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




}
//