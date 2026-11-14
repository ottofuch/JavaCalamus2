package javacalamusteste;

// RelatorioDiarioGui 31-01-2006 Dialog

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
import javacalamusteste.PrinterParaArquivoDiario;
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


public class RelatorioDiarioGui extends JDialog //JFrame 
{
  JPanel contentPane;
  JPanel jpnlNavegar = new JPanel();
  Border border1;
  JPanel jpnlDataInicialEFinal = new JPanel();
  JPanel jpnlDadosIniciais = new JPanel();
  JPanel jpnlEscolherLinhas = new JPanel();
  JPanel jpnlImprimeDataHoje = new JPanel();
  Border border2;
  TitledBorder titledBorder1;
  Border border3;
  TitledBorder titledBorder2;
  JPanel jpnlOrigem = new JPanel();
  Border border4;
  TitledBorder titledBorder3;
  Border border5;
  TitledBorder titledBorder4;
  Border border6;
  Border border7;

  JTextArea jtxaRelatorioDiario = new JTextArea();
  JScrollPane jscrollpps = new JScrollPane();
  String strAjuda = "";
  int intStatusAjuda     = 0;


  Border border8;

  JRadioButton jrbtnSimImprimeDataHoje = new JRadioButton();
  JRadioButton jrbtnNaoImprimeDataHoje = new JRadioButton();
  final ButtonGroup groupImprimirData  = new ButtonGroup();

  JRadioButton jrbtnLancam      = new JRadioButton();
  JRadioButton jrbtnAuxiliar    = new JRadioButton();
  final ButtonGroup groupOrigem = new ButtonGroup();

  JButton jbtnAjuda             = new JButton();
  JButton jbtnGerarArquivo      = new JButton();
  JButton jbtnRecuperarTexto    = new JButton();
  JButton jbtnSalvarTexto       = new JButton();
  JButton jbtnImpressoraMatricial = new JButton();
  JButton jbtnImpressoraGrafica = new JButton();
  JLabel jlblDataInicial        = new JLabel();
  JTextField jtxfDataInicial    = new JTextField();
  JLabel jlblDataFinal          = new JLabel();
  JTextField jtxfDataFinal      = new JTextField();
  JLabel jlblDiarioNumero       = new JLabel();
  JTextField jtxfDiarioNumero   = new JTextField();
  JLabel jlblFolhaInicial       = new JLabel();
  JTextField jtxfFolhaInicial   = new JTextField();
  JButton jbtnAtivar            = new JButton();
  JComboBox jcmbxLinhas         = new JComboBox();
  JButton jbtnOKLinhas          = new JButton();


  JButton jbtnVoltar            = new JButton();

  Connection conn = null;
  String strMensagem = "";

  boolean bolNaoPermitidoGerar  = true;
  int     intMaxLinhasNaoOK     = 0;
  int     intTipoImpressao      = 0; // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
  int     intFolhaInicial       = 0;
  int     intPrimeiraFolha      = 0;
  int     intMaxLinhas          = 0;
  int     intPrimeiraFolhaNaoOK = 0;
  String  strMaxLinhas          = "";
  boolean bolAtivado            = false;
  int     intDiarioNumero       = 0; 
  int     intPaginaInicial      = 0;

  private Action SimImprimeDataHoje = new SimImprimeDataHoje(); 
  private Action NaoImprimeDataHoje = new NaoImprimeDataHoje(); 
  private Action Lancam             = new Lancam(); 
  private Action Auxiliar           = new Auxiliar(); 


  static MyOwnFocusTraversalPolicy newPolicy; 

  //==============================================
  public RelatorioDiarioGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarRelatorioDiarioGui(conn); 
  }
  //--------------------------------------------------------
  public RelatorioDiarioGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con; 
     executarRelatorioDiarioGui(conn); 
  }
  //--------------------------------------------------------
  public RelatorioDiarioGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con; 
     executarRelatorioDiarioGui(conn); 
  }
  //------------------------------------------------------------
  public RelatorioDiarioGui(JDialog f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarRelatorioDiarioGui(conn); 
  }
  //=================== executarRelatorioDiarioGui com con ===================
  public void executarRelatorioDiarioGui(Connection con) 
  {
    int intErro = 0;
    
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
      //-------------------------------------------------
      UPlanoContas planodecontas = new UPlanoContas();
      UCalamGeral  calamgeral    = new UCalamGeral();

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
      //-------------------------------------------------


      jbInit();

      //jtxfDataInicial.requestFocus();

      //if(conn == null)
      //{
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
  } //Fim executarRelatorioDiarioGui com con
  //==============================================
  //--------------------------------------------
    //=================== executarRelatorioDiarioGui sem con ===================
  public void executarRelatorioDiarioGui() 
  {
    int intErro = 0;
    
    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    newPolicy = new MyOwnFocusTraversalPolicy();

    KeyHandler listener = new KeyHandler();
    this.addKeyListener(listener);
    this.setFocusable(true);

    try 
    {
      //---------------------- Acessando o Firebird -----------------------
      //-------------------------------------------------------------------
      Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
      Set newForwardKeys = new HashSet(forwardKeys);
      newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
      setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
      this.setFocusTraversalPolicy(newPolicy);
      //-------------------------------------------------
      //-------------------------------------------------
      UPlanoContas planodecontas = new UPlanoContas();
      UCalamGeral  calamgeral    = new UCalamGeral();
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
      //-------------------------------------------------
      jbInit();
    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  } //Fim executarRelatorioDiarioGui sem con
  //==============================================
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();
    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));

    border2 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder1 = new TitledBorder(border2," Data Inicial e Final ");
    titledBorder1 = new TitledBorder(border2, " Data Inicial e Final ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border3 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder2 = new TitledBorder(border3," Dados Iniciais ");
    titledBorder2 = new TitledBorder(border3, " Dados Iniciais ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border4 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder3 = new TitledBorder(border4," Origem ");
    titledBorder3 = new TitledBorder(border4, " Origem ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border5 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder4 = new TitledBorder(border5, " Escolher Linhas ");
    titledBorder4 = new TitledBorder(border5, " Escolher Linhas F12 ",0,0,new java.awt.Font("Dialog", 0, 11)); 


    border6 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border7 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border8 = BorderFactory.createEtchedBorder(Color.white,new Color(178, 178, 178));
    contentPane.setLayout(null);


    this.setSize(new Dimension(717, 424));
    this.setTitle("Relatorio Diario  31-01-2006 Dialog");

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


    jpnlNavegar.setBorder(border1);
    jpnlNavegar.setBounds(new Rectangle(17, 18, 669, 45));
    jpnlNavegar.setLayout(null);
    jpnlDataInicialEFinal.setBorder(titledBorder1);
    jpnlDataInicialEFinal.setBounds(new Rectangle(18, 67, 144, 118));
    jpnlDataInicialEFinal.setLayout(null);
    jpnlDadosIniciais.setBorder(titledBorder2);
    jpnlDadosIniciais.setBounds(new Rectangle(169, 68, 167, 115));
    jpnlDadosIniciais.setLayout(null);
    jpnlEscolherLinhas.setBorder(titledBorder4);
    jpnlEscolherLinhas.setBounds(new Rectangle(343, 68, 146, 111));
    jpnlEscolherLinhas.setLayout(null);
    jpnlImprimeDataHoje.setBackground(Color.green);
    jpnlImprimeDataHoje.setBorder(border7);
    jpnlImprimeDataHoje.setBounds(new Rectangle(155, 339, 518, 36));
    jpnlImprimeDataHoje.setLayout(null);
    jpnlOrigem.setBackground(Color.green);
    jpnlOrigem.setBorder(titledBorder3);
    jpnlOrigem.setBounds(new Rectangle(526, 69, 138, 69));
    jpnlOrigem.setLayout(null);

    jtxaRelatorioDiario.setBorder(border8);
    jtxaRelatorioDiario.setText("");
    jtxaRelatorioDiario.setBounds(new Rectangle(19, 190, 664, 142));
    jtxaRelatorioDiario.setEditable(false);
    jtxaRelatorioDiario.setFocusable(false);
    jtxaRelatorioDiario.setFont(new java.awt.Font("MonoSpaced",0,12));

    strAjuda = "";
    //..........................................................
    jscrollpps.setBorder(BorderFactory.createLineBorder(Color.black));
    jscrollpps.setBounds(new Rectangle(19, 190, 664, 142));
    jscrollpps.setFocusable(false);
    //..........................................................

    jrbtnSimImprimeDataHoje = new JRadioButton(SimImprimeDataHoje);
    jrbtnSimImprimeDataHoje.setBackground(Color.green);
    jrbtnSimImprimeDataHoje.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnSimImprimeDataHoje.setMargin(new Insets(2, 1, 2, 1));
    jrbtnSimImprimeDataHoje.setSelected(true);
    //jrbtnSimImprimeDataHoje.setText("Sim, Imprime a Data de Hoje");
    jrbtnSimImprimeDataHoje.setBounds(new Rectangle(21, 6, 205, 23));
    jrbtnSimImprimeDataHoje.setActionCommand("simdatahoje");

    jrbtnNaoImprimeDataHoje = new JRadioButton(NaoImprimeDataHoje);
    jrbtnNaoImprimeDataHoje.setBackground(Color.green);
    jrbtnNaoImprimeDataHoje.setFocusable(false);
    jrbtnNaoImprimeDataHoje.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnNaoImprimeDataHoje.setMargin(new Insets(2, 1, 2, 1));
    //jrbtnNaoImprimeDataHoje.setText("N�o Imprime a Data de Hoje");
    jrbtnNaoImprimeDataHoje.setBounds(new Rectangle(236, 5, 244, 23));
    jrbtnNaoImprimeDataHoje.setFocusable(false);
    jrbtnNaoImprimeDataHoje.setActionCommand("naodatahoje");

    groupImprimirData.add(jrbtnSimImprimeDataHoje);
    groupImprimirData.add(jrbtnNaoImprimeDataHoje);

    jbtnAjuda.setBounds(new Rectangle(34, 345, 82, 25));
    jbtnAjuda.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAjuda.setMargin(new Insets(2, 1, 2, 1));
    jbtnAjuda.setText("Ajuda F1");
    jbtnAjuda.setFocusable(false);

    jbtnGerarArquivo.setBounds(new Rectangle(13, 9, 110, 25));
    jbtnGerarArquivo.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnGerarArquivo.setMargin(new Insets(2, 1, 2, 1));
    jbtnGerarArquivo.setText("Gerar Arquivo F8");
    jbtnGerarArquivo.setFocusable(false);

    jbtnRecuperarTexto.setBounds(new Rectangle(244, 8, 120, 25));
    jbtnRecuperarTexto.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnRecuperarTexto.setMargin(new Insets(2, 1, 2, 1));
    jbtnRecuperarTexto.setText("Recuperar Texto F7");
    jbtnRecuperarTexto.setFocusable(false);

    jbtnSalvarTexto.setBounds(new Rectangle(129, 8, 106, 25));
    jbtnSalvarTexto.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnSalvarTexto.setMargin(new Insets(2, 1, 2, 1));
    jbtnSalvarTexto.setText("Salvar Texto F6");
    jbtnSalvarTexto.setFocusable(false);

    jbtnImpressoraMatricial.setBounds(new Rectangle(372, 8, 133, 25));
    jbtnImpressoraMatricial.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnImpressoraMatricial.setMargin(new Insets(2, 1, 2, 1));
    jbtnImpressoraMatricial.setText("Impressora Matricial F9");
    jbtnImpressoraMatricial.setFocusable(false);

    jbtnImpressoraGrafica.setBounds(new Rectangle(512, 9, 141, 25));
    jbtnImpressoraGrafica.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnImpressoraGrafica.setMargin(new Insets(2, 1, 2, 1));
    jbtnImpressoraGrafica.setText("Impressora Grafica F10");
    jbtnImpressoraGrafica.setFocusable(false);

    jlblDataInicial.setFont(new java.awt.Font("Dialog", 0, 10));
    jlblDataInicial.setText("Data Inicial F11");
    jlblDataInicial.setBounds(new Rectangle(11, 20, 85, 15));

    jtxfDataInicial.setText("");
    jtxfDataInicial.setBounds(new Rectangle(28, 36, 96, 21));
    jtxfDataInicial.setEditable(true);
    jtxfDataInicial.setFocusable(true);
    //jtxfDataInicial.setBackground(Color.white);

    jlblDataFinal.setFont(new java.awt.Font("Dialog", 0, 10));
    jlblDataFinal.setText("Data Final");
    jlblDataFinal.setBounds(new Rectangle(11, 63, 98, 15));

    jtxfDataFinal.setText("");
    jtxfDataFinal.setBounds(new Rectangle(26, 80, 99, 21));
    jtxfDataFinal.setEditable(true);
    jtxfDataFinal.setFocusable(true);
    jtxfDataFinal.setBackground(Color.white);

    jlblDiarioNumero.setFont(new java.awt.Font("Dialog", 0, 10));
    jlblDiarioNumero.setText("Di�rio N�mero");
    jlblDiarioNumero.setBounds(new Rectangle(16, 18, 91, 15));

    jtxfDiarioNumero.setText("");
    jtxfDiarioNumero.setBounds(new Rectangle(16, 32, 57, 21));
    jtxfDiarioNumero.setEditable(true);
    jtxfDiarioNumero.setFocusable(true);

    jlblFolhaInicial.setFont(new java.awt.Font("Dialog", 0, 10));
    jlblFolhaInicial.setText("Folha Inicial");
    jlblFolhaInicial.setBounds(new Rectangle(15, 56, 70, 15));

    jtxfFolhaInicial.setText("");
    jtxfFolhaInicial.setBounds(new Rectangle(15, 73, 57, 21));
    jtxfFolhaInicial.setEditable(true);
    jtxfFolhaInicial.setFocusable(true);

    jbtnAtivar.setBounds(new Rectangle(86, 50, 64, 25));
    jbtnAtivar.setFont(new java.awt.Font("Dialog", 0, 10));
    jbtnAtivar.setMargin(new Insets(2, 1, 2, 1));
    jbtnAtivar.setText("Ativar F2");
    jbtnAtivar.setFocusable(false);

    jcmbxLinhas.setBounds(new Rectangle(25, 23, 93, 23));
    jcmbxLinhas.setEditable(true);
    jcmbxLinhas.setFocusable(true);
    jcmbxLinhas.addItem("60");
    jcmbxLinhas.addItem("96");
    jcmbxLinhas.setFont(new java.awt.Font("Dialog", 0, 10));

    jbtnOKLinhas.setBounds(new Rectangle(22, 59, 104, 25));
    jbtnOKLinhas.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnOKLinhas.setMaximumSize(new Dimension(79, 25));
    jbtnOKLinhas.setMargin(new Insets(2, 1, 2, 1));
    jbtnOKLinhas.setText("OK Linhas F3");
    jbtnOKLinhas.setFocusable(false);

    jrbtnLancam = new JRadioButton(Lancam);
    jrbtnLancam.setBackground(Color.green);
    jrbtnLancam.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnLancam.setMargin(new Insets(2, 1, 2, 1));
    jrbtnLancam.setSelected(true);
    //jrbtnLancam.setText("Lancam");
    jrbtnLancam.setBounds(new Rectangle(11, 14, 85, 23));
    jrbtnLancam.setFocusable(false);
    jrbtnLancam.setActionCommand("lancam");

    jrbtnAuxiliar = new JRadioButton(Auxiliar);
    jrbtnAuxiliar.setBackground(Color.green);
    jrbtnAuxiliar.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnAuxiliar.setMargin(new Insets(2, 1, 2, 1));
    //jrbtnAuxiliar.setText("Auxiliar");
    jrbtnAuxiliar.setBounds(new Rectangle(12, 39, 73, 23));
    jrbtnAuxiliar.setFocusable(false);
    jrbtnAuxiliar.setActionCommand("auxiliar");

    groupOrigem.add(jrbtnLancam);
    groupOrigem.add(jrbtnAuxiliar);

    jbtnVoltar.setBounds(new Rectangle(547, 149, 92, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);

    jpnlImprimeDataHoje.add(jrbtnNaoImprimeDataHoje, null);
    jpnlImprimeDataHoje.add(jrbtnSimImprimeDataHoje, null);
    contentPane.add(jbtnAjuda, null);
    jpnlNavegar.add(jbtnGerarArquivo, null);
    jpnlNavegar.add(jbtnSalvarTexto, null);
    jpnlNavegar.add(jbtnRecuperarTexto, null);
    jpnlNavegar.add(jbtnImpressoraMatricial, null);
    jpnlNavegar.add(jbtnImpressoraGrafica, null);
    contentPane.add(jpnlDataInicialEFinal, null);
    contentPane.add(jtxaRelatorioDiario, null);
    contentPane.add(jpnlDadosIniciais, null);
    contentPane.add(jpnlNavegar, null);
    jpnlDataInicialEFinal.add(jlblDataInicial, null);
    jpnlDataInicialEFinal.add(jtxfDataInicial, null);
    jpnlDataInicialEFinal.add(jlblDataFinal, null);
    jpnlDataInicialEFinal.add(jtxfDataFinal, null);
    jpnlDadosIniciais.add(jlblDiarioNumero, null);
    jpnlDadosIniciais.add(jtxfDiarioNumero, null);
    jpnlDadosIniciais.add(jlblFolhaInicial, null);
    jpnlDadosIniciais.add(jtxfFolhaInicial, null);
    jpnlDadosIniciais.add(jbtnAtivar, null);
    contentPane.add(jpnlEscolherLinhas, null);
    jpnlEscolherLinhas.add(jcmbxLinhas, null);
    jpnlEscolherLinhas.add(jbtnOKLinhas, null);
    jpnlOrigem.add(jrbtnLancam, null);
    jpnlOrigem.add(jrbtnAuxiliar, null);
    contentPane.add(jpnlImprimeDataHoje, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jpnlOrigem, null);

    //..........................................................
    //jtxaRelatorioDiario
    contentPane.add(jscrollpps, null);
    jscrollpps.getViewport().setBackground(jtxaRelatorioDiario.getBackground());
    jscrollpps.getViewport().add(jtxaRelatorioDiario); 
    //...................................


    //.......................................
    //this.setVisible(true);

    //.......................................    
    //jbtnVoltar              F4
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar();
        //dispose();  //System.exit(0);
      }
    });
    //.......................................
    //jbtnAjuda               F1
    jbtnAjuda.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         ajuda();
      }
    });
    //.......................................
    //jbtnGerarArquivo        F8
    jbtnGerarArquivo.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         gerarRelatorioArquivo();
      }
    });
    //.......................................
    //jbtnRecuperarTexto      F7
    jbtnRecuperarTexto.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         recuperarTexto();
      }
    });
    //.......................................
    //jbtnSalvarTexto         F6 
    jbtnSalvarTexto.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         salvarTexto();
      }
    });
    //.......................................
    //jbtnImpressoraMatricial F9
    jbtnImpressoraMatricial.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         impressoraMatricial();
      }
    });
    //.......................................
    //jbtnImpressoraGrafica   F10
    jbtnImpressoraGrafica.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         impressoraGrafica();
      }
    });
    //.......................................
    //jbtnAtivar              F2
    jbtnAtivar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         ativar();
      }
    });
    //.......................................
    //jbtnOKLinhas            F3
    jbtnOKLinhas .addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         oKLinhas();
      }
    });
    //.......................................
    jtxfDataInicial.requestFocus();
 
    this.setVisible(true);



  } //Fim Init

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
          RelatorioDiarioGui d = new RelatorioDiarioGui(f, "Relatorio Diario",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

    //RelatorioDiarioGui frame = new RelatorioDiarioGui();
    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //frame.setVisible(true);
  }

  //============================================================================
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 

       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if(aComponent.equals(jtxfDataInicial))
         {
           return jtxfDataFinal;
         } 
         if(aComponent.equals(jtxfDataFinal))
         {
           return jtxfDiarioNumero;
         } 
         if(aComponent.equals(jtxfDiarioNumero))
         {
           return jtxfFolhaInicial;
         } 
         if (
             //aComponent.equals(jtxfDataInicial)            ||
             //aComponent.equals(jtxfDataFinal)              ||
             //aComponent.equals(jtxfDiarioNumero)           ||
             aComponent.equals(jtxfFolhaInicial)           ||
             aComponent.equals(jtxaRelatorioDiario)                 ||
             aComponent.equals(jbtnAjuda)                  || //F1
             aComponent.equals(jbtnAtivar)                 || //F2
             aComponent.equals(jbtnOKLinhas)               || //F3
             aComponent.equals(jbtnVoltar)                 || //F4
             aComponent.equals(jbtnSalvarTexto)            || //F6
             aComponent.equals(jbtnRecuperarTexto)         || //F7
             aComponent.equals(jbtnGerarArquivo)           || //F8
             aComponent.equals(jbtnImpressoraMatricial)    || //F9
             aComponent.equals(jbtnImpressoraGrafica)      || //F10
             aComponent.equals(jrbtnSimImprimeDataHoje)    || // I
             aComponent.equals(jrbtnNaoImprimeDataHoje)    || // N
             aComponent.equals(jrbtnLancam)                || // L
             aComponent.equals(jrbtnAuxiliar)              || // A
             aComponent.equals(jcmbxLinhas)                )  // E
       {
         return RelatorioDiarioGui.this;
       } 
       return RelatorioDiarioGui.this; 
     } 

//  .jtxfDataInicial
//  .jtxfDataFinal
//  .jtxfDiarioNumero
//  .jtxfFolhaInicial
//  .jtxaRelatorioDiario
//  jrbtnSimImprimeDataHoje  I
//  jrbtnNaoImprimeDataHoje  N
//  groupImprimirData
//  jrbtnLancam              L
//  jrbtnAuxiliar            A
//  groupOrigem

//  .jbtnAjuda               F1
//  .jbtnGerarArquivo        F8
//  .jbtnRecuperarTexto      F7
//  .jbtnSalvarTexto         F6 
//  .jbtnImpressoraMatricial F9
//  .jbtnImpressoraGrafica   F10
//  .jbtnAtivar              F2
//  .jbtnOKLinhas            F3
//  .jbtnVoltar              F4
//  .jcmbxLinhas

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
       if(aComponent.equals(jtxfDataFinal))
       {
         return jtxfDataInicial;
       } 
       if(aComponent.equals(jtxfDiarioNumero))
       {
         return jtxfDataFinal;
       } 
       if(aComponent.equals(jtxfFolhaInicial))
       {
          return jtxfDiarioNumero;
       } 
       if(
             //aComponent.equals(jtxfDataInicial)            ||
             //aComponent.equals(jtxfDataFinal)              ||
             //aComponent.equals(jtxfDiarioNumero)           ||
             //aComponent.equals(jtxfFolhaInicial)           ||
             aComponent.equals(jtxaRelatorioDiario)                 ||
             aComponent.equals(jbtnAjuda)                  || //F1
             aComponent.equals(jbtnAtivar)                 || //F2
             aComponent.equals(jbtnOKLinhas)               || //F3
             aComponent.equals(jbtnVoltar)                 || //F4
             aComponent.equals(jbtnSalvarTexto)            || //F6
             aComponent.equals(jbtnRecuperarTexto)         || //F7
             aComponent.equals(jbtnGerarArquivo)           || //F8
             aComponent.equals(jbtnImpressoraMatricial)    || //F9
             aComponent.equals(jbtnImpressoraGrafica)      || //F10
             aComponent.equals(jrbtnSimImprimeDataHoje)    || // I
             aComponent.equals(jrbtnNaoImprimeDataHoje)    || // N
             aComponent.equals(jrbtnLancam)                || // L
             aComponent.equals(jrbtnAuxiliar)              || // A
             aComponent.equals(jcmbxLinhas)                )  // E
       {
         return RelatorioDiarioGui.this;
       } 
       return RelatorioDiarioGui.this; 
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
         return RelatorioDiarioGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return RelatorioDiarioGui.this; 
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
         return jtxfDataInicial;
     }

   }

  //=================================================
  //=================================================
//  =.jbtnAjuda               F1
//  !.jbtnGerarArquivo        F8
//  =.jbtnRecuperarTexto      F7
//  =.jbtnSalvarTexto         F6 
//  =.jbtnImpressoraMatricial F9
//  =.jbtnImpressoraGrafica   F10
//  .jbtnAtivar              F2
//  =.jbtnOKLinhas            F3
//  =.jbtnVoltar              F4


//  =.jbtnAjuda                   F1
//  =.jbtnOkLinhas                F3
//  =.jbtnVoltar                  F4
//  N.jbtnPlanoDeContas           F5 
//  =.jbtnSalvarTexto             F6
//  =.jbtnRecuperarTexto          F7
//  !.jbtnGerarRelatorio          F8
//  =.jbtnImpressoraMatricial     F9
//  =.jbtnImpressoraGrafica       F10

  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if(     keyCode == KeyEvent.VK_F1)   {ajuda()              ; }
      else if(keyCode == KeyEvent.VK_F3)   {oKLinhas()           ; }
      else if(keyCode == KeyEvent.VK_F4)   {voltar()             ; }
      else if(keyCode == KeyEvent.VK_F2)   {ativar()             ; }
      else if(keyCode == KeyEvent.VK_F6)   {salvarTexto()        ; }
      else if(keyCode == KeyEvent.VK_F7)   {recuperarTexto()     ; }
      else if(keyCode == KeyEvent.VK_F8)   {gerarRelatorioArquivo()     ; }
      else if(keyCode == KeyEvent.VK_F9)   {impressoraMatricial(); }
      else if(keyCode == KeyEvent.VK_F10)  {impressoraGrafica()  ; }
      else if(keyCode == KeyEvent.VK_F11)  {jtxfDataInicial.requestFocus(); }
      else if(keyCode == KeyEvent.VK_F12)  {jcmbxLinhas.requestFocus()    ; }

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
    if(intStatusAjuda == 0)
    {
      strAjuda = 
      " Sequ�ncia de Opera��es  (Clique dentro e use PageUp e PageDown para ler)" + "\n" + "\n" +
      "  a) Digitar a Data Inicial e a Data Final e apertar o bot�o [Validar] " + "\n" +
      "  b) Digitar o Numero do Di�rio e a Folha Inicial do Di�rio e apertar o " + "\n" +
      "     bot�o [Ativar]" + "\n" +
      "     . Lembrar-se de que a Primeira Folha � a do Termo de Abertura  " + "\n" +
      "       e que a �ltima Folha � a do Termo de Encerramento " + "\n" +
      "  b) Escolher linhas por p�gina e apertar o bot�o [OK Linhas] " + "\n" +
      "        60 linhas para impressora matricial " + "\n" +
      "        96 linhas para impressora laser HP " + "\n" +
      "        Digitar manualmente o numero de linhas para outras " + "\n" +
      "           impressoras, tais como a jato de tinta " + "\n" +
      "  c) Apertar botao [Gerar Texto] " + "\n" +
      "  d) Apertar bot�o [Salvar Texto] (obrigat�rio com impressora matricial) " + "\n" +
      "  e) Apertar bot�o [Imprimir] " + "\n" +
      "     (Se foram escolhidas 60 linhas, vai aparecer uma tela preta " + "\n" +
      "      com um menu - selecionar a op��o 6 - Diario) " + "\n" +
      "  Nota: A m�ltipla escolha <Origem> permite escolher entre gerar o" + "\n" +
      "  Di�rio a partir da Tabela de Lancamentos (Lancam) ou da Tabela" + "\n" +
      "  Auxiliar de Lancamentos (Auxiliar) " + "\n";
      intStatusAjuda = 1;
      jtxaRelatorioDiario.setText(strAjuda);
    }
    else
    { 
      strAjuda = "";
      intStatusAjuda = 0; 
      jtxaRelatorioDiario.setText(strAjuda);
      jtxfDataInicial.requestFocus();
    }

  }
  //-------------------------------------------------------------------  
  //  jbtnAtivar                 F2
  public void ativar()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F2" );
    String strChoiceOrigem = groupOrigem.getSelection().getActionCommand();

    UCalamGeral calamGeral = new UCalamGeral();
    ULancamAux  lancamaux  = new ULancamAux();

    //-------------- preparar datas ------------------------
    int intErro = 0;
    UCalamGeral calamgeral = new UCalamGeral();        
    String strDataInicial = "";
    String strDataFinal   = "";

    if(strChoiceOrigem.equals("lancam") == true)
    {  
        strDataInicial = jtxfDataInicial.getText().trim();
        strDataInicial = calamgeral.ajeitarData(strDataInicial);
  
        intErro = calamgeral.conferirFormatoDeData(strDataInicial);
        if(intErro > 0)
        {
           JOptionPane.showMessageDialog(null, "Data Inicial - " + calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);          
           bolAtivado = false;
           return;
        }
        jtxfDataInicial.setText(strDataInicial.trim());
     }
     else
     {
      jtxfDataInicial.setText(lancamaux.obterDataMinimaDaTabelaLancamAux(conn)); // DataInicial
     }
     //..............................................
     intErro = 0;
     if(strChoiceOrigem.equals("lancam") == true)
     {  
        strDataFinal = jtxfDataFinal.getText().trim();
        strDataFinal = calamgeral.ajeitarData(strDataFinal);
  
        intErro = calamgeral.conferirFormatoDeData(strDataFinal);
        if(intErro > 0)
        {
           JOptionPane.showMessageDialog(null, "Data Final - " + calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);          
           bolAtivado = false;
           return;
        }
        jtxfDataFinal.setText(strDataFinal);
     }
     else
     {
       jtxfDataFinal.setText(lancamaux.obterDataMaximaDaTabelaLancamAux(conn) ); // DataFinal
     }
     //-------------------- Verificar se datas crescentes ---------
     intErro = 0;
     if(strChoiceOrigem.equals("lancam") == true)
     {  
        intErro = calamgeral.verificarSeDataEmOrdemCrescente(strDataInicial.trim(), strDataFinal); 
        if(intErro > 0)
        {
           JOptionPane.showMessageDialog(null, calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);          
           bolAtivado = false;
           return;
        }
      }
       //------------------------ Diario Numero ----------------------
       //int intDiarioNumero = 0;
       if(calamGeral.verSeStringSoTemNumeros(jtxfDiarioNumero.getText()) == true)
       {
       }
       else
       {
          JOptionPane.showMessageDialog(RelatorioDiarioGui.this, "A O N�mero do Di�rio tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
          bolAtivado = false;
          return;
       }
       intDiarioNumero = Integer.parseInt(jtxfDiarioNumero.getText().trim());
       if(intDiarioNumero <= 0)
       {
         JOptionPane.showMessageDialog(RelatorioDiarioGui.this, "Digite o Numero do Diario" , "Error", JOptionPane.ERROR_MESSAGE);
         bolAtivado = false;
         return;
       }
       //------------------------ Folha Inicial ----------------------
             //aComponent.equals(jtxfDiarioNumero)           ||
             //aComponent.equals(jtxfFolhaInicial)           ||

       //int intPaginaInicial = 0;
       if(calamGeral.verSeStringSoTemNumeros(jtxfFolhaInicial.getText()) == true)
       {
       }
       else
       {
          JOptionPane.showMessageDialog(RelatorioDiarioGui.this, "A Folha Inicial tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
          bolAtivado = false;
          return;
       }
       intPaginaInicial = Integer.parseInt(jtxfFolhaInicial.getText().trim());
       if(intPaginaInicial <= 0)
       {
         JOptionPane.showMessageDialog(RelatorioDiarioGui.this, "Digite a P�gina Inicial" , "Error", JOptionPane.ERROR_MESSAGE);
         bolAtivado = false;
         return;
       }

      //------------------------------------------------------
      bolAtivado = true;

  }
  //-------------------------------------------------------------------
  //  jbtnOkLinhas                F3
  public void oKLinhas()
  {           
    //------------------------ Linhas por P�gina --------------------
    UCalamGeral calamGeral = new UCalamGeral();
    strMaxLinhas = jcmbxLinhas.getSelectedItem().toString().trim();
    if(calamGeral.verSeStringSoTemNumeros(strMaxLinhas) == false)    //boolean
    {
       JOptionPane.showMessageDialog(RelatorioDiarioGui.this, "Apenas digitos de 0 a 9 podem ser usados" , "Erro", JOptionPane.ERROR_MESSAGE);
       intMaxLinhasNaoOK = 0;
       return;
    }
    //...................................................
    intMaxLinhas =  Integer.parseInt(strMaxLinhas); 
    if(intMaxLinhas < 1)
    {
       JOptionPane.showMessageDialog(RelatorioDiarioGui.this, "A quantidade de linhas tem que ser maior do que zero" , "Erro", JOptionPane.ERROR_MESSAGE);
       intMaxLinhasNaoOK = 0;
       return;
    }
    //...................................................

    if(calamGeral.verSeStringSoTemNumeros(strMaxLinhas) == true) //jcmbxLinhas.getSelectedItem().toString()
    {
       JOptionPane.showMessageDialog(RelatorioDiarioGui.this, jcmbxLinhas.getSelectedItem().toString() + " linhas\nSe voc� digitou um valor diferente, aperte Enter depois de digitar");
    }
    else
    {
       JOptionPane.showMessageDialog(RelatorioDiarioGui.this, "Selecione a quantidade de Linhas por P�gina;\nSe digitar valor diferente de 60 ou 96\naperte Enter" , "Error", JOptionPane.ERROR_MESSAGE);
       return;
    }
    //...................................................
    intMaxLinhasNaoOK = 1;
  }
  //-------------------------------------------------------------------
  //  jbtnVoltar                  F4
  public void voltar()
  {
    dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //  jbtnSalvarTexto             F6
  public void salvarTexto()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F6" );
     int intQuantidadeDeLinhas = 0;
     if(jtxaRelatorioDiario.getText().trim().equals(""))   
     {
        JOptionPane.showMessageDialog(null,"N�o h� Texto para Salvar" ); 
        return;
     }
     else
     {
        intQuantidadeDeLinhas = jtxaRelatorioDiario.getLineCount();
        //JOptionPane.showMessageDialog(null,"Quantidade de Linhas " + intQuantidadeDeLinhas);      
     }
     //---------------------- Abrir arquivo de saida ---------------------     
     FileOutputStream fout;
     int    intCaractereExportar = 0;
     String strLinhaExportar     = "";

     try
     {
       fout = new FileOutputStream("Diario.txt");
     }
     catch(FileNotFoundException e)
     {
       //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
       JOptionPane.showMessageDialog(null,"221 Erro ao abrir arquivo de saida Diario.txt");
       return;
     }
     //......................................................

     strLinhaExportar = jtxaRelatorioDiario.getText();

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
       System.out.println("erro ao fechar arquivo Razao.txt");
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

    jtxaRelatorioDiario.setText("");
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
    byte buff[] = new byte[1];
    try 
    {
      InputStream fileIn = new FileInputStream("diario.txt");
      while(( intI =  fileIn.read(buff)) != -1)
      {
        String strCaractere = new String(buff);
        if(strCaractere.equals("\n") == true)
        {
          strLinha += strCaractere;
          jtxaRelatorioDiario.append(strLinha);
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
  //  jbtnGerarRelatorio          F8
  public void gerarRelatorioArquivo()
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
  //------------------------------------------------------------------
  public int gerarRelatorio()
  {
    int intErro = 0;

    if( bolNaoPermitidoGerar == true)
    {
      JOptionPane.showMessageDialog(null,"Houve altera��es desde que o Per�odo foi gerado pela �ltima vez. Gere o Per�odo novamente");
      return 800;
    }
    if(bolAtivado == false)
    {
      JOptionPane.showMessageDialog(RelatorioDiarioGui.this, "Faltou ativar Data Inicial, Data Final, Diario N�mero e Folha Inicial" , "Error", JOptionPane.ERROR_MESSAGE);
      return 800;
    }
    if(intMaxLinhasNaoOK == 0)
    {
      JOptionPane.showMessageDialog(null,"Digite ou selecione o n�mero de Linhas por P�gina\ne a seguir aperte o bot�o [OK Linhas F3]");
      return 800;
    }
    //---------------------------------------------------
    if(intMaxLinhas < 1)
    {
      JOptionPane.showMessageDialog(null,"N�o pode ser Zero linhas" );
      return 800;
    }

    int intImprimirDataHoje = 0;
    int intOrigem           = 0;
    //---------------- ImprimirDataHoje ----------------------------------
    String strChoiceImprimirDataHoje = groupImprimirData.getSelection().getActionCommand();
    if(strChoiceImprimirDataHoje.equals("simdatahoje") == true)
    {
      intImprimirDataHoje = 1;
    } 
    if(strChoiceImprimirDataHoje.equals("naodatahoje") == true)
    {
      intImprimirDataHoje = 0;
    } 

    //------------------ Origem: lancamentos ou lancamaux -----------------------------
    String strChoiceOrigem = groupOrigem.getSelection().getActionCommand();
    if(strChoiceOrigem.equals("lancam") == true)
    {
      intOrigem = 0;
    } 
    if(strChoiceOrigem.equals("auxiliar") == true)
    {
      intOrigem = 1;
    } 

    //--------------------------------------------------------------------
    //JOptionPane.showMessageDialog(null, "nImprimir Data Hoje " + intImprimirDataHoje + "\nOrigem "  + intOrigem);

    //------------------------ Escolher Criterio --------------------

       UPlanoContas planodecontas = new UPlanoContas();
       ULancamAux   lancamaux     = new ULancamAux();

        PrinterParaArquivoDiario paraArquivo = new  PrinterParaArquivoDiario();
        String strNomeDaImpressora = "";

        if(intTipoImpressao == 1)
        {
          strNomeDaImpressora = "Diario.txt";
        }
        else
        {
          if(intTipoImpressao == 2)
          {
            strNomeDaImpressora = "LPT1";
          }
          else
          {
            strNomeDaImpressora = "";
          }
        }

        switch(intTipoImpressao)
        {
          case 1:
          case 2:
/*
            intErro = paraArquivo.processarImpressaoMatricialParaArquivo(
              conn        , // Connection  con           ,
              jtxfDataInicial.getText().trim(), // "01.08.2000", // String strDataInicial     ,
              jtxfDataFinal.getText().trim()  , // "31.08.2000", // String strDataFinal       ,
              intDiarioNumero                 , // 1           , // int    intDiarioNumero    ,
              intPaginaInicial                , // 1           , // int    folhaInicial       ,
              //int    intTipoImpressao , // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
              intMaxLinhas                    , // 60          , // int    intMaxLinhas       ,  
              intImprimirDataHoje             , // 0           , //int    intImprimirDataHoje, // 0 = nao;         1 = sim;
              intOrigem                       , //0             //int    intOrigem            // 0 = Lancamentos; 1 = LancamAux;
              strNomeDaImpressora 
              );
*/            
             break;
           case 3:  //Matricial 
              Font        font; 
              FontMetrics fontMetrics;
              int         fontHeight;
              int         fontAscent;

              font = new Font("monospaced", Font.PLAIN, 7);
 
              ImprimeDiarioGrafica paraGrafica = new ImprimeDiarioGrafica(); 
              intErro = paraGrafica.printDiario(
                  conn        , // Connection  con           ,
                  jtxfDataInicial.getText().trim(), // "01.08.2000", // String strDataInicial     ,
                  jtxfDataFinal.getText().trim()  , // "31.08.2000", // String strDataFinal       ,
                  intDiarioNumero                 , // 1           , // int    intDiarioNumero    ,
                  intPaginaInicial                , // 1           , // int    folhaInicial       ,
                  intMaxLinhas                    , // 60          , // int    intMaxLinhas       ,  
                  intImprimirDataHoje             , // 0           , //int    intImprimirDataHoje, // 0 = nao;         1 = sim;
                  intOrigem                       , //0             //int    intOrigem            // 0 = Lancamentos; 1 = LancamAux;
                  strNomeDaImpressora             ,
                  font
              ); 
              //###################################################################################
              break;
         } //Fim switch
    //------------------------------------
    bolAtivado = false;
    UCalamGeral calamgeral = new UCalamGeral();
    if(intErro > 0)
    {
      JOptionPane.showMessageDialog(null,calamgeral.textoDeErro(intErro));
    }
    return intErro;
  } //Fim gerarRelatorio
  //-------------------------------------------------------------------  
  //  jbtnImpressoraMatricial     F9
  public void impressoraMatricial()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F9" );
    intTipoImpressao = 2; // 1 - colocar na tela; 2 - matricial; 3 - grafica
    if(intMaxLinhas == 60)
    {
    }
    else
    {
      JOptionPane.showMessageDialog(null,"A impressora Matricial exige 60 linhas por p�gina" );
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
    intTipoImpressao = 3; // 1 - colocar na tela; 2 - matricial; 3 - grafica
    if(gerarRelatorio() > 0)
    {
       return;   
    }
  }
  //-------------------------------------------------------------------  
  //====================================================================

  //====================== Alt + Tecla ==============
  //.......................................................
  //jrbtnSimImprimeDataHoje  S
  public class SimImprimeDataHoje extends AbstractAction 
  {
    public SimImprimeDataHoje() 
    {
      putValue(NAME, "Sim, Imprimir a Data de Hoje");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_S));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+I");
    }
  }
  //------------------------------------------------------
  //  jrbtnNaoImprimeDataHoje  N
  public class NaoImprimeDataHoje extends AbstractAction 
  {
    public NaoImprimeDataHoje() 
    {
      putValue(NAME, "Nao Imprime a Data de Hoje");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_N));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+N");
    }
  }
  //------------------------------------------------------
  //  jrbtnLancam              L
  public class Lancam extends AbstractAction 
  {
    public Lancam() 
    {
      putValue(NAME, "Lancam");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_L));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+L");
    }
  }
  //.......................................................
  //    jrbtnAuxiliar            A
  public class Auxiliar extends AbstractAction 
  {
    public Auxiliar() 
    {
      putValue(NAME, "Auxiliar");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_A));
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