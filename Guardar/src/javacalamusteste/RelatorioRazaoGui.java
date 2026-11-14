package javacalamusteste;

// RelatorioRazaoGui 06-02-2006 Dialog Especial Razao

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
import java.util.StringTokenizer;
import javacalamusteste.PrinterParaArquivoRazao;

//..............................


/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */


public class RelatorioRazaoGui extends JDialog //JFrame 
{
  JPanel contentPane;
  JButton jbtnGerarRelatorio = new JButton();
  JButton jbtnSalvarTexto = new JButton();
  JButton jbtnRecuperarTexto = new JButton();
  JButton jbtnImpressoraMatricial = new JButton();
  JButton jbtnAjuda = new JButton();
  JComboBox jcmbxCodigoDeBusca = new JComboBox();
  JComboBox jcmbxLinhasPorPagina = new JComboBox();
  JButton jbtnOKLinhas = new JButton();
  JButton jbtnImpressoraGrafica = new JButton();
  JButton jbtnLimparTela = new JButton();
  JButton jbtnVoltar = new JButton();

  JTextArea jtxaRazao = new JTextArea();
  JScrollPane jscrollpps = new JScrollPane();
  String strAjuda = "";
  int intStatusAjuda     = 0;


  JButton jbtnPlanoDeContas = new JButton();
  JPanel jpnlImprimirComMovimentoZero = new JPanel();
  JPanel jpnlAvancarPagina = new JPanel();
  JPanel jpnlImprimirDataHoje = new JPanel();
  Border border1;
  TitledBorder titledBorder1;
  Border border2;
  TitledBorder titledBorder2;
  Border border3;
  TitledBorder titledBorder3;
  Border border4;

  //------------------------------------------------------
  JRadioButton jrbtnNaoImprimirMovimentoZero    = new JRadioButton();
  JRadioButton jrbtnSimImprimirComMovimentoZero = new JRadioButton();
  final ButtonGroup groupImprimirComMovimento   = new ButtonGroup();

  JRadioButton jrbtnNaoAvancarPagina      = new JRadioButton();
  JRadioButton jrbtnSimAvancarPagina      = new JRadioButton();
  final ButtonGroup groupAvancarPagina    = new ButtonGroup();

  JRadioButton jrbtnNaoImprimirDataHoje   = new JRadioButton();
  JRadioButton jrbtnSimImprimirDataHoje   = new JRadioButton();
  final ButtonGroup groupImprimirDataHoje = new ButtonGroup();
  //-------------------------------------------------------

  JLabel jlblCodigoDeBusca = new JLabel();
  JLabel jlblLinhasPorPagina = new JLabel();

  private Action SimMovimentoZero = new SimMovimentoZero();
  private Action NaoMovimentoZero = new NaoMovimentoZero();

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

  static MyOwnFocusTraversalPolicy newPolicy; 


  //============================================================
  public RelatorioRazaoGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarRelatorioRazaoGui(conn);
  }
  //------------------------------------------------------------------
  public RelatorioRazaoGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarRelatorioRazaoGui(conn);
  }
  //------------------------------------------------------------------
  public RelatorioRazaoGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarRelatorioRazaoGui(conn);
  }
  //------------------------------------------------------------------
  public void executarRelatorioRazaoGui(Connection con) 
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
      //-------------------------------------------------

      jbInit();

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

  //==============================================================

  //--------------------------------------------------------------
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();

    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    //titledBorder1 = new TitledBorder(border1," Imprimir com Movimento Zero? ");
    titledBorder1 = new TitledBorder(border1, " Imprimir com Movimento Zero? ",0,0,new java.awt.Font("Dialog", 0, 11)); 


    border2 = BorderFactory.createEtchedBorder(Color.cyan,new Color(0, 178, 178));
    //titledBorder2 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(0, 178, 178)),"  Avan�ar P�gina?");
    titledBorder2 = new TitledBorder(border2, "Avan�ar P�gina? Home/End",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border3 = BorderFactory.createEtchedBorder(Color.yellow,new Color(178, 178, 0));
    //titledBorder3 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(178, 178, 0))," Imprimir Data de Hoje? ");
    titledBorder3 = new TitledBorder(border3, " Imprimir Data de Hoje? ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border4 = BorderFactory.createEtchedBorder(Color.white,new Color(178, 178, 178));

    jbtnGerarRelatorio.setBounds(new Rectangle(19, 19, 111, 25));
    jbtnGerarRelatorio.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnGerarRelatorio.setMargin(new Insets(2, 1, 2, 1));
    jbtnGerarRelatorio.setText("Gerar Arquivo F8");

    contentPane.setLayout(null);
    this.setSize(new Dimension(717, 424)); //400, 300));
    this.setTitle("Relat�rio Raz�o  06-02-2006 Dialog");

   //.......................................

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

    this.setLocation((screenSize.width - frameSize.width) / 2, (screenSize.height - frameSize.height) / 2);


    //..........................................................



    jbtnSalvarTexto.setBounds(new Rectangle(143, 20, 103, 25));
    jbtnSalvarTexto.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnSalvarTexto.setMargin(new Insets(2, 1, 2, 1));
    jbtnSalvarTexto.setText("Salvar Texto F6");
    jbtnSalvarTexto.setFocusable(false);

    jbtnRecuperarTexto.setBounds(new Rectangle(259, 18, 117, 25));
    jbtnRecuperarTexto.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnRecuperarTexto.setMargin(new Insets(2, 1, 2, 1));
    jbtnRecuperarTexto.setText("Recuperar Texto F7");
    jbtnRecuperarTexto.setFocusable(false);

    jbtnImpressoraMatricial.setBounds(new Rectangle(391, 16, 131, 32));
    jbtnImpressoraMatricial.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnImpressoraMatricial.setMargin(new Insets(2, 1, 2, 1));
    jbtnImpressoraMatricial.setText("Impressora Matricial F9");
    jbtnImpressoraMatricial.setFocusable(false);

    jbtnAjuda.setBounds(new Rectangle(563, 14, 111, 25));
    jbtnAjuda.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAjuda.setMargin(new Insets(2, 1, 2, 1));
    jbtnAjuda.setText("Ajuda F1");
    jbtnAjuda.setFocusable(false);

    jcmbxCodigoDeBusca.setBounds(new Rectangle(19, 61, 111, 21)); //94, 21));
    jcmbxCodigoDeBusca.addItem("Escolher Crit�rio");
    jcmbxCodigoDeBusca.addItem("Todas as Contas");
    jcmbxCodigoDeBusca.addItem("Contas Selecionadas");
    jcmbxCodigoDeBusca.setEditable(false);
    jcmbxCodigoDeBusca.setFont(new java.awt.Font("Dialog", 0, 11));


    jcmbxLinhasPorPagina.setBounds(new Rectangle(143, 61, 105, 21));
    jcmbxLinhasPorPagina.addItem("60");
    jcmbxLinhasPorPagina.addItem("96");
    jcmbxLinhasPorPagina.setEditable(true);
    jcmbxLinhasPorPagina.setFont(new java.awt.Font("Dialog", 0, 11));
    jcmbxLinhasPorPagina.setFocusable(true);

    jbtnOKLinhas.setBounds(new Rectangle(260, 55, 114, 25));
    jbtnOKLinhas.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnOKLinhas.setMargin(new Insets(2, 1, 2, 1));
    jbtnOKLinhas.setText("OK Linhas F3");
    jbtnOKLinhas.setFocusable(false);

    jbtnImpressoraGrafica.setBounds(new Rectangle(392, 56, 130, 32));
    jbtnImpressoraGrafica.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnImpressoraGrafica.setMargin(new Insets(2, 1, 2, 1));
    jbtnImpressoraGrafica.setText("Impressora Gr�fica F10");
    jbtnImpressoraGrafica.setFocusable(false);

    jbtnLimparTela.setBounds(new Rectangle(562, 46, 109, 25));
    jbtnLimparTela.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnLimparTela.setMargin(new Insets(2, 1, 2, 1));
    jbtnLimparTela.setText("Limpar Tela F2");
    jbtnLimparTela.setFocusable(false);

    jbtnVoltar.setBounds(new Rectangle(562, 77, 107, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);

    jtxaRazao.setBorder(border4);
    jtxaRazao.setText("");
    jtxaRazao.setBounds(new Rectangle(20, 112, 653, 214));
    jtxaRazao.setFont(new java.awt.Font("MonoSpaced",0,12));

    strAjuda = "";
    //..........................................................
    jscrollpps.setBorder(BorderFactory.createLineBorder(Color.black));
    jscrollpps.setBounds(new Rectangle(20, 112, 653, 214));
    jscrollpps.setFocusable(false);
    //..........................................................


    jbtnPlanoDeContas.setBounds(new Rectangle(21, 342, 132, 25));
    jbtnPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnPlanoDeContas.setMargin(new Insets(2, 1, 2, 1));
    jbtnPlanoDeContas.setText("Plano De Contas F5");
    jbtnPlanoDeContas.setFocusable(false);

    jpnlImprimirComMovimentoZero.setBackground(Color.green);
    jpnlImprimirComMovimentoZero.setBorder(titledBorder1);
    jpnlImprimirComMovimentoZero.setBounds(new Rectangle(169, 332, 168, 47));
    jpnlImprimirComMovimentoZero.setLayout(null);

    jpnlAvancarPagina.setBackground(Color.cyan);
    jpnlAvancarPagina.setBorder(titledBorder2);
    jpnlAvancarPagina.setBounds(new Rectangle(360, 328, 150, 49));
    jpnlAvancarPagina.setLayout(null);

    jpnlImprimirDataHoje.setBackground(Color.yellow);
    jpnlImprimirDataHoje.setBorder(titledBorder3);
    jpnlImprimirDataHoje.setBounds(new Rectangle(527, 328, 145, 48));
    jpnlImprimirDataHoje.setLayout(null);

    //----------------- grupo ImprimirMovimentoZero -------------
/*
  private Action SimMovimentoZero = new SimMovimentoZero();
  private Action NaoMovimentoZero = new NaoMovimentoZero();

*/

    jrbtnNaoImprimirMovimentoZero = new JRadioButton(NaoMovimentoZero);
    jrbtnNaoImprimirMovimentoZero.setBackground(Color.green);
    jrbtnNaoImprimirMovimentoZero.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnNaoImprimirMovimentoZero.setMargin(new Insets(2, 1, 2, 1));
    jrbtnNaoImprimirMovimentoZero.setSelected(true);
    jrbtnNaoImprimirMovimentoZero.setBounds(new Rectangle(15, 17, 57, 23));
    jrbtnNaoImprimirMovimentoZero.setFocusable(false);
    jrbtnNaoImprimirMovimentoZero.setActionCommand("naozero");

    jrbtnSimImprimirComMovimentoZero = new JRadioButton(SimMovimentoZero);
    jrbtnSimImprimirComMovimentoZero.setBackground(Color.green);
    jrbtnSimImprimirComMovimentoZero.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnSimImprimirComMovimentoZero.setMargin(new Insets(2, 1, 2, 1));    //jrbtnSimImprimirComMovimentoZero.setText("Sim");
    jrbtnSimImprimirComMovimentoZero.setBounds(new Rectangle(88, 17, 65, 23));
    jrbtnSimImprimirComMovimentoZero.setFocusable(false);
    jrbtnSimImprimirComMovimentoZero.setActionCommand("simzero");

    groupImprimirComMovimento.add(jrbtnNaoImprimirMovimentoZero);
    groupImprimirComMovimento.add(jrbtnSimImprimirComMovimentoZero);

    //------------------- grupo AvancarPagina ----------------------
    jrbtnNaoAvancarPagina.setBackground(Color.cyan);
    jrbtnNaoAvancarPagina.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnNaoAvancarPagina.setMargin(new Insets(2, 1, 2, 1));
    jrbtnNaoAvancarPagina.setSelected(true);
    jrbtnNaoAvancarPagina.setText("N�o");
    jrbtnNaoAvancarPagina.setBounds(new Rectangle(11, 19, 59, 23));
    jrbtnNaoAvancarPagina.setFocusable(false);
    jrbtnNaoAvancarPagina.setActionCommand("naoavancar");

    jrbtnSimAvancarPagina.setBackground(Color.cyan);
    jrbtnSimAvancarPagina.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnSimAvancarPagina.setMargin(new Insets(2, 1, 2, 1));
    jrbtnSimAvancarPagina.setText("Sim");
    jrbtnSimAvancarPagina.setBounds(new Rectangle(75, 19, 56, 23));
    jrbtnSimAvancarPagina.setFocusable(false);
    jrbtnSimAvancarPagina.setActionCommand("simavancar");

    groupAvancarPagina.add(jrbtnNaoAvancarPagina);
    groupAvancarPagina.add(jrbtnSimAvancarPagina);

    //--------------------- grupo ImprimirDataHoje -------------------
    jrbtnNaoImprimirDataHoje.setBackground(Color.yellow);
    jrbtnNaoImprimirDataHoje.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnNaoImprimirDataHoje.setMargin(new Insets(2, 1, 2, 1));
    jrbtnNaoImprimirDataHoje.setText("N�o Up");
    jrbtnNaoImprimirDataHoje.setBounds(new Rectangle(15, 18, 59, 23)); //49, 23));
    jrbtnNaoImprimirDataHoje.setFocusable(false);
    jrbtnNaoImprimirDataHoje.setActionCommand("naodatahoje");

    jrbtnSimImprimirDataHoje.setBackground(Color.yellow);
    jrbtnSimImprimirDataHoje.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnSimImprimirDataHoje.setMargin(new Insets(2, 1, 2, 1));
    jrbtnSimImprimirDataHoje.setSelected(true);
    jrbtnSimImprimirDataHoje.setText("Sim");
    jrbtnSimImprimirDataHoje.setBounds(new Rectangle(73, 17, 62, 23));
    jrbtnSimImprimirDataHoje.setFocusable(false);
    jrbtnSimImprimirDataHoje.setActionCommand("simdatahoje");

    groupImprimirDataHoje.add(jrbtnNaoImprimirDataHoje);
    groupImprimirDataHoje.add(jrbtnSimImprimirDataHoje);
    //--------------------- fim grupos ----------------------------------

    jlblCodigoDeBusca.setText("Codigo de Busca F11");
    jlblCodigoDeBusca.setBounds(new Rectangle(22, 45, 107, 14));  //83, 14));
    jlblCodigoDeBusca.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblLinhasPorPagina.setText("Linhas por P�gina F12");
    jlblLinhasPorPagina.setBounds(new Rectangle(141, 45, 107, 15)); //94, 15));
    jlblLinhasPorPagina.setFont(new java.awt.Font("Dialog", 0, 11));

    contentPane.add(jcmbxCodigoDeBusca, null);
    contentPane.add(jcmbxLinhasPorPagina, null);
    contentPane.add(jbtnAjuda, null);
    contentPane.add(jbtnLimparTela, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jtxaRazao, null);
    contentPane.add(jbtnGerarRelatorio, null);
    contentPane.add(jbtnRecuperarTexto, null);
    contentPane.add(jbtnSalvarTexto, null);
    contentPane.add(jbtnOKLinhas, null);
    contentPane.add(jbtnImpressoraMatricial, null);
    contentPane.add(jbtnImpressoraGrafica, null);

    contentPane.add(jlblCodigoDeBusca, null);
    contentPane.add(jlblLinhasPorPagina, null);


    jpnlImprimirComMovimentoZero.add(jrbtnNaoImprimirMovimentoZero, null);
    jpnlImprimirComMovimentoZero.add(jrbtnSimImprimirComMovimentoZero, null);
    contentPane.add(jpnlAvancarPagina, null);
    contentPane.add(jpnlImprimirComMovimentoZero, null);
    jpnlAvancarPagina.add(jrbtnNaoAvancarPagina, null);
    jpnlAvancarPagina.add(jrbtnSimAvancarPagina, null);
    contentPane.add(jbtnPlanoDeContas, null);
    contentPane.add(jpnlImprimirDataHoje, null);
    jpnlImprimirDataHoje.add(jrbtnSimImprimirDataHoje, null);
    jpnlImprimirDataHoje.add(jrbtnNaoImprimirDataHoje, null);

    //...................................
    //jtxaRazao
    contentPane.add(jscrollpps, null);
    jscrollpps.getViewport().setBackground(jtxaRazao.getBackground());
    jscrollpps.getViewport().add(jtxaRazao); 
    //...................................


    //.......................................
    //this.setVisible(true);

    //.......................................
    jbtnAjuda.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        ajuda();
      }
    });
    //.......................................
    jbtnLimparTela.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         limparTela();
      }
    });
    //........................................
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar();
        //dispose();  //System.exit(0);
      }
    });
    //.......................................
    jbtnOKLinhas.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         okLinhas();
      }
    });
    //.......................................
    jbtnPlanoDeContas.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         planoDeContas();
      }
    });
    //.......................................
    jbtnSalvarTexto.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         salvarTexto();
      }
    });
    //.......................................
    jbtnRecuperarTexto.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        recuperarTexto();
      }
    });
    //.......................................
    jbtnGerarRelatorio.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         gerarRelatorioEmArquivo();
      }
    });
    //.......................................
    jbtnImpressoraMatricial.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         impressoraMatricial();
      }
    });
    //.......................................
    jbtnImpressoraGrafica.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         impressoraGrafica();
      }
    });
    //.......................................


    this.setVisible(true);


  }  //Fim jbInit

  //Overridden so we can exit when window is closed
  protected void processWindowEvent(WindowEvent e) 
  {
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
          RelatorioRazaoGui d = new RelatorioRazaoGui(f, "Relatorio Razao",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................
    //RelatorioRazaoGui frame = new RelatorioRazaoGui();
    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //frame.setVisible(true);
  }

  //============================================================================
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 

       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if (
             aComponent.equals(jtxaRazao)                        ||
             aComponent.equals(jcmbxCodigoDeBusca)               ||
             aComponent.equals(jcmbxLinhasPorPagina)             ||
             aComponent.equals(jbtnGerarRelatorio)               || //F8
             aComponent.equals(jbtnSalvarTexto)                  || //F6
             aComponent.equals(jbtnRecuperarTexto)               || //F7
             aComponent.equals(jbtnImpressoraMatricial)          || //F9
             aComponent.equals(jbtnImpressoraGrafica)            || //F10
             aComponent.equals(jbtnPlanoDeContas)                || //F5 
             aComponent.equals(jbtnAjuda)                        || //F1
             aComponent.equals(jbtnVoltar)                       || //F4
             aComponent.equals(jbtnOKLinhas)                     || //F3
             aComponent.equals(jbtnLimparTela)                   || //F2 
             aComponent.equals(jrbtnNaoImprimirMovimentoZero)    ||
             aComponent.equals(jrbtnSimImprimirComMovimentoZero) ||
             aComponent.equals(jrbtnNaoAvancarPagina)            ||
             aComponent.equals(jrbtnSimAvancarPagina)            || 
             aComponent.equals(jrbtnNaoImprimirDataHoje)         || 
             aComponent.equals(jrbtnSimImprimirDataHoje)
           )
         { 
           return RelatorioRazaoGui.this;
         } 
         return RelatorioRazaoGui.this;
     } 

//  .jtxaRazao
//  .jcmbxCodigoDeBusca
//  -jrbtnNaoImprimirMovimentoZero
//  -jrbtnSimImprimirComMovimentoZero
//  -jrbtnNaoAvancarPagina
//  -jrbtnSimAvancarPagina
//  -jrbtnNaoImprimirDataHoje
//  -jrbtnSimImprimirDataHoje
//  .jbtnGerarRelatorio          F8
//  .jbtnSalvarTexto             F6
//  .jbtnRecuperarTexto          F7
//  .jbtnImpressoraMatricial     F9
//  .jbtnImpressoraGrafica       F10
//  .jbtnPlanoDeContas           F5 
//  .jbtnAjuda                   F1
//  .jbtnVoltar                  F4
//  .jbtnOkLinhas                F3
//  .jcmbxLinhasPorPagina        E    //= new JComboBox();
//   jbtnLimparTela              F2

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
       if (
             aComponent.equals(jtxaRazao)                        ||
             aComponent.equals(jcmbxCodigoDeBusca)               ||
             aComponent.equals(jcmbxLinhasPorPagina)             ||
             aComponent.equals(jbtnGerarRelatorio)               || //F8
             aComponent.equals(jbtnSalvarTexto)                  || //F6
             aComponent.equals(jbtnRecuperarTexto)               || //F7
             aComponent.equals(jbtnImpressoraMatricial)          || //F9
             aComponent.equals(jbtnImpressoraGrafica)            || //F10
             aComponent.equals(jbtnPlanoDeContas)                || //F5 
             aComponent.equals(jbtnAjuda)                        || //F1
             aComponent.equals(jbtnVoltar)                       || //F4
             aComponent.equals(jbtnOKLinhas)                     || //F3
             aComponent.equals(jbtnLimparTela)                   || //F2 
             aComponent.equals(jrbtnNaoImprimirMovimentoZero)    ||
             aComponent.equals(jrbtnSimImprimirComMovimentoZero) ||
             aComponent.equals(jrbtnNaoAvancarPagina)            ||
             aComponent.equals(jrbtnSimAvancarPagina)            || 
             aComponent.equals(jrbtnNaoImprimirDataHoje)         || 
             aComponent.equals(jrbtnSimImprimirDataHoje)
          )
       {
         return RelatorioRazaoGui.this;
       } 
       return RelatorioRazaoGui.this; 
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
         return RelatorioRazaoGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return RelatorioRazaoGui.this; 
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
         return RelatorioRazaoGui.this;
     }

   }


  //=================================================

//  .jbtnAjuda                   F1
//  -jbtnLimparTela              F2
//  .jbtnVoltar                  F4
//  .jbtnOkLinhas                F3
//  .jbtnPlanoDeContas           F5 
//  .jbtnSalvarTexto             F6
//  .jbtnRecuperarTexto          F7
//  .jbtnGerarRelatorio          F8
//  .jbtnImpressoraMatricial     F9
//  .jbtnImpressoraGrafica       F10


  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if(     keyCode == KeyEvent.VK_F1)   {ajuda()              ; }
      else if(keyCode == KeyEvent.VK_F2)   {limparTela()         ; }
      else if(keyCode == KeyEvent.VK_F3)   {okLinhas()           ; }
      else if(keyCode == KeyEvent.VK_F4)   {voltar()             ; }
      else if(keyCode == KeyEvent.VK_F5)   {planoDeContas()      ; }
      else if(keyCode == KeyEvent.VK_F6)   {salvarTexto()        ; }
      else if(keyCode == KeyEvent.VK_F7)   {recuperarTexto()     ; }
      else if(keyCode == KeyEvent.VK_F8)   {gerarRelatorio()     ; }
      else if(keyCode == KeyEvent.VK_F9)   {impressoraMatricial(); }
      else if(keyCode == KeyEvent.VK_F10)  {impressoraGrafica()  ; }
      else if(keyCode == KeyEvent.VK_F11)  {jcmbxCodigoDeBusca.requestFocus()  ; }
      else if(keyCode == KeyEvent.VK_F12)  {jcmbxLinhasPorPagina.requestFocus(); }
      else if(keyCode == KeyEvent.VK_PAGE_UP)   {jrbtnNaoImprimirDataHoje.setSelected(true); }
      else if(keyCode == KeyEvent.VK_PAGE_DOWN) {jrbtnSimImprimirDataHoje.setSelected(true); }
      else if(keyCode == KeyEvent.VK_HOME)      {jrbtnNaoAvancarPagina.setSelected(true)   ; }
      else if(keyCode == KeyEvent.VK_END)       {jrbtnSimAvancarPagina.setSelected(true)   ; }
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
      " Codigo de Busca e Sequ�ncia de Opera��es" +  "\n" +
      " Clique dentro e use PageUp e PageDown para ler) " + "\n\n" +
      " Codigo de Busca - Exemplos: " + "\n\n" +
      " *  - todo plano de contas " + "\n" +
      " /  - contas selecionadas " + "\n" +
      "      Neste caso digitar na tela grande branca (a presente tela) " + "\n" +
      "      os diversos c�digos reduzidos ou ou c�digos contabeis, separados" + "\n" +
      "      por um ou mais espa�os ou por <Enter> " + "\n" +
      " 1. - todo Ativo (com um ponto) " + "\n" +
      " 4. - todas Receitas (com um ponto) " + "\n" +
      " 1.1 - todo grupo 1.1 " + "\n" +
      " 2.1.4 - todo grupo 2.1.4 " + "\n" +
      " 1.1.1.001 - apenas a conta analitica 1.1.1.001 " + "\n" +
      " 4   - c�digo reduzido 4 (sem ponto) " + "\n" +
      " 248 - c�digo reduzido 248 (sem ponto) " + "\n" +
      " " + "\n" +
      " SEQU�NCIA DE OPERA��ES: " + "\n" +
      "  a) Preencher c�digo de busca " + "\n" +
      "  b) Escolher linhas por p�gina " + "\n" +
      "        60 linhas para impressora matricial " + "\n" +
      "        96 linhas para impressora laser HP " + "\n" +
      "        Digitar manualmente o numero de linhas para outras " + "\n" +
      "           impressoras, tais como a jato de tinta " + "\n" +
      "  c) Apertar botao [Gerar Arquivo] " + "\n" +
      "  d) Apertar bot�o [Salvar Texto] (obrigat�rio com impressora matricial) " + "\n" +
      "  e) Apertar bot�o [Imprimir] " + "\n" +
      "     (Se foram escolhidas 60 linhas, vai aparecer uma tela preta " + "\n" +
      "      com um menu - selecionar a op��o 3 - Razao) " + "\n";
      intStatusAjuda = 1;
      jtxaRazao.setText(strAjuda);
      jcmbxCodigoDeBusca.requestFocus()  ;
    }
    else
    { 
      strAjuda = "";
      intStatusAjuda = 0; 
      jtxaRazao.setText(strAjuda);
      jcmbxLinhasPorPagina.requestFocus();
    }
  }
  //-------------------------------------------------------------------
  //  jbtnLimparTela              F2
  public void limparTela()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F2" );
    jtxaRazao.setText("");
  }
  //-------------------------------------------------------------------  
  //  jbtnOkLinhas                F3
  public void okLinhas()
  {
    UCalamGeral calamGeral = new UCalamGeral();

    //------------------------ Linhas por P�gina --------------------
    strMaxLinhas = jcmbxLinhasPorPagina.getSelectedItem().toString();
    //------------------------ Linhas por P�gina --------------------
    if(calamGeral.verSeStringSoTemNumeros(strMaxLinhas) == false)    //boolean
    {
       JOptionPane.showMessageDialog(RelatorioRazaoGui.this, "Apenas digitos de 0 a 9 podem ser usados" , "Erro", JOptionPane.ERROR_MESSAGE);
       intMaxLinhasNaoOK = 0;
       return;
    }
    //...................................................
    intMaxLinhas =  Integer.parseInt(strMaxLinhas); 
    if(intMaxLinhas < 1)
    {
       JOptionPane.showMessageDialog(RelatorioRazaoGui.this, "A quantidade de linhas tem que ser maior do que zero" , "Erro", JOptionPane.ERROR_MESSAGE);
       intMaxLinhasNaoOK = 0;
       return;
    }
    //...................................................

    if(calamGeral.verSeStringSoTemNumeros(jcmbxLinhasPorPagina.getSelectedItem().toString()) == true)
    {
       JOptionPane.showMessageDialog(RelatorioRazaoGui.this, jcmbxLinhasPorPagina.getSelectedItem().toString() + " linhas\nSe voc� digitou um valor diferente, aperte Enter depois de digitar");
    }
    else
    {
       JOptionPane.showMessageDialog(RelatorioRazaoGui.this, "Selecione a quantidade de Linhas por P�gina;\nSe digitar valor diferente de 60 ou 96\naperte Enter" , "Error", JOptionPane.ERROR_MESSAGE);
       return;
    }
    //...................................................
    intMaxLinhasNaoOK = 1;
  }
  //-------------------------------------------------------------------
  //  jbtnVoltar               F4
  public void voltar()
  {
    dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //  jbtnPlanoDeContas           F5 
  public void planoDeContas()
  {
    //JOptionPane.showMessageDialog(null,"Tempor�riamente Desativado" );
    new MostrarPlanoDeContasGui(RelatorioRazaoGui.this, "Mostrar Plano de Contas", "Versao JDialog", conn);      
  }
  //-------------------------------------------------------------------  
  //  jbtnSalvarTexto             F6
  public void salvarTexto()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F6" );

     int intQuantidadeDeLinhas = 0;
     if(jtxaRazao.getText().trim().equals(""))   
     {
        JOptionPane.showMessageDialog(null,"N�o h� Texto para Salvar" ); 
        return;
     }
     else
     {
        intQuantidadeDeLinhas = jtxaRazao.getLineCount();
        //JOptionPane.showMessageDialog(null,"Quantidade de Linhas " + intQuantidadeDeLinhas);      
     }
     //---------------------- Abrir arquivo de saida ---------------------     
     FileOutputStream fout;
     int    intCaractereExportar = 0;
     String strLinhaExportar     = "";

     try
     {
       fout = new FileOutputStream("Razao.txt");
     }
     catch(FileNotFoundException e)
     {
       //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
       JOptionPane.showMessageDialog(null,"221 Erro ao abrir arquivo de saida Razao.txt");
       return;
     }
     //......................................................

     strLinhaExportar = jtxaRazao.getText();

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

    jtxaRazao.setText("");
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
      InputStream fileIn = new FileInputStream("razao.txt");
      while(( intI =  fileIn.read(buff)) != -1)
      {
        String strCaractere = new String(buff);
        if(strCaractere.equals("\n") == true)
        {
          strLinha += strCaractere;
          jtxaRazao.append(strLinha);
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
  //  jbtnGerarRelatorio F8         
  public void gerarRelatorioEmArquivo()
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
  public int gerarRelatorio()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F8" );
    int intErro = 0;

    if( bolNaoPermitidoGerar == true)
    {
      JOptionPane.showMessageDialog(null,"Houve altera��es desde que o Per�odo foi gerado pela �ltima vez. Gere o Per�odo novamente");
      intErro = 800;
      return intErro;
    }
    if(intMaxLinhasNaoOK == 0)
    {
      JOptionPane.showMessageDialog(null,"Digite ou selecione o n�mero de Linhas por P�gina\ne a seguir aperte o bot�o [OK Linhas F3]");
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

    //------------------------ Escolher Criterio --------------------
    int intCriterio = 0; // 0 Escolha um Criterio 1 Todas as Contas; 2 Contas Selecionadas
    //...................................................
    if(jcmbxCodigoDeBusca.getSelectedItem().toString().trim().equals("Todas as Contas") )
    {
       //JOptionPane.showMessageDialog(RelatorioRazaoGui.this, "Todas as Contas");
       intCriterio = 1; // 0 Escolha um Criterio 1 Todas as Contas 2 Contas Selecionadas
    }
    else  //contas selecionadas
    {
      //...................................
      if(jcmbxCodigoDeBusca.getSelectedItem().toString().trim().equals("Contas Selecionadas") )
      {
        //JOptionPane.showMessageDialog(RelatorioRazaoGui.this, "Contas Selecionadas"); 
        intCriterio = 2; // 0 Escolha um Criterio 1 Todas as Contas 2 Contas Selecionadas
      }
      else
      {
        JOptionPane.showMessageDialog(RelatorioRazaoGui.this, "Escolha um Crit�rio");
        intCriterio = 0; // 0 Escolha um Criterio 1 Todas as Contas 2 Contas Selecionadas
        intErro = 800;
        return intErro;
      }
      //...................................
    }

    //----------------------------------------------------------

    int intImprimirNulos    = 0;
    int intImprimirDataHoje = 0;
    int intAvancarPagina    = 0;

    //--------------- ImprimirNulos --------------------------------
    String strChoiceImprimirNulos = groupImprimirComMovimento.getSelection().getActionCommand();
    if(strChoiceImprimirNulos.equals("simzero") == true)
    {
      intImprimirNulos    = 1;   
    } 
    if(strChoiceImprimirNulos.equals("naozero") == true)
    {
      intImprimirNulos    = 0; 
      //strLinhaDeFiltragem = strLinhaDeFiltragem + " and (saldinicdeb > 0 or saldiniccred > 0 or movdeb > 0 or movcred > 0 or saldfindeb > 0 or saldfincred > 0) ";  
    } 
    //strLinhaDeFiltragem = strLinhaDeFiltragem + " order by codigodeclassificacao";

    //---------------- ImprimirDataHoje ----------------------------------
    String strChoiceImprimirDataHoje = groupImprimirDataHoje.getSelection().getActionCommand();
    if(strChoiceImprimirDataHoje.equals("simdatahoje") == true)
    {
      intImprimirDataHoje = 1;
    } 
    if(strChoiceImprimirDataHoje.equals("naodatahoje") == true)
    {
      intImprimirDataHoje = 0;
    } 

    //------------------ avancar pagina ----------------------------------
    String strChoiceAvancarPagina = groupAvancarPagina.getSelection().getActionCommand();
    if(strChoiceAvancarPagina.equals("simavancar") == true)
    {
      intAvancarPagina = 1;
    } 
    if(strChoiceAvancarPagina.equals("naoavancar") == true)
    {
      intAvancarPagina = 0;
    } 
    //--------------------------------------------------------------------
    //JOptionPane.showMessageDialog(null, "Imprimir Nulos = " + intImprimirNulos + "\nImprimir Data Hoje " + intImprimirDataHoje + "\nAvancar Pagina "  + intAvancarPagina);
    //intTipoImpressao = 1;     // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica


    //-----------------------------------------------------------------
    URazao razao = new URazao();
    String strContasSelecionadas = "";
    String strContasASelecionar  = "";

    strContasASelecionar = jtxaRazao.getText().trim();
    StringTokenizer st = new StringTokenizer(strContasASelecionar);

    //-------------------------------------------------------

    // Se foi selecionado o crit�rio Contas Selecionadas, deva a strContasSelecionadas
    // ser decomposta em tokens, e cada token testado para ver se � codigo reduzido ou
    // c�digo de lanc�mento, e em ambos os casos, se existem no Plano de Contas.
    // A seguir, n�o havendo erros, strContasSelecionadas � regerada s� com c�digo 
    // reduzido para tornar a strContasSelecionadas a menor poss�vel. Como separadores 
    // � aceito white space, isto �, " ", \n, tab etc.

    String strRetornoDeScanning = "";


    if(intCriterio == 2) // 0 Escolha um Criterio 1 Todas as Contas; 2 Contas Selecionadas
    {
      strContasSelecionadas = "and (codigodeclassificacao like 'x%'";
      if(strContasASelecionar.trim().equals("") == true)
      {
        JOptionPane.showMessageDialog(null,"Digite o c�digo reduzido ou cont�bil\ndas Contas a Selecionar");
        intErro = 900;
        return intErro;        
      }
      while(st.hasMoreTokens() )
      {
        String strToken = st.nextToken();
        strRetornoDeScanning = razao.fazerScanning(conn, strToken);  
        //JOptionPane.showMessageDialog(null,strRetornoDeScanning);

        if(strRetornoDeScanning.substring(0,1).equals("E") )
        {
           JOptionPane.showMessageDialog(null,strRetornoDeScanning);
           intErro = 900; 
           return intErro;
        }
        else
        {
           strContasSelecionadas += "or codigodeclassificacao like '" + strRetornoDeScanning + "%' ";
        }
      } //Fim while
    }
    else
    {
       strContasSelecionadas = "and (codigodeclassificacao like '%'";
       //strContasSelecionadas = "*";
    }
    strContasSelecionadas += ")";
    PrinterParaArquivoRazao paraArquivo = new  PrinterParaArquivoRazao();

    JOptionPane.showMessageDialog(null,strContasSelecionadas);
    ImprimeRazaoGrafica imprimeRazaoGrafica = new ImprimeRazaoGrafica( );

    //if(intTipoImpressao == 1)
    switch(intTipoImpressao)
    {
       case 1:     
        // Forma antiga inicial <==<< N�O APAGAR
        intErro = razao.gerarRazao(
          conn                 , //Connection  con                  ,
          strContasSelecionadas, //String      strContasSelecionadas,
          intCriterio          , // 0= Todas as contas; 1= contas selecionadas
          intTipoImpressao     , // 1= em arquivo; 2= matricial; 3=grafica
          intMaxLinhas         ,
          intImprimirNulos     , // int         intMovimentoZero     , // 0 = N�o; 1 = Sim;
          intAvancarPagina     , // 0 = N�o; 1 = Sim;
          intImprimirDataHoje    // int intImprimirHoje        // 0 = N�o; 1 = Sim;
          );   
        //--------------------------------------------------------
        //intErro = paraArquivo.processarImpressaoMatricialParaArquivo(
        //conn                 , // Connection  con                  ,
        //strContasSelecionadas, // String      strContasSelecionadas,
        //intCriterio          , // int         intCriterio          , // 0= Todas as contas; 1= contas selecionadas
        //intMaxLinhas         , // int         intMaximoLinhas      ,
        //intImprimirNulos     , // int         intMovimentoZero     , // 0 = N�o; 1 = Sim;
        //intAvancarPagina     , // int         intAvancarPagina     , // 0 = N�o; 1 = Sim;
        //intImprimirDataHoje    // int         intImprimirHoje       // 0 = N�o; 1 = Sim;
        //);
        //----------------------------------------------------
        break;
 
      case 2:
        //--------------------------------------------------------
        intErro = paraArquivo.processarImpressaoMatricialParaArquivo(
        conn                 , // Connection  con                  ,
        strContasSelecionadas, // String      strContasSelecionadas,
        intCriterio          , // int         intCriterio          , // 0= Todas as contas; 1= contas selecionadas
        intMaxLinhas         , // int         intMaximoLinhas      ,
        intImprimirNulos     , // int         intMovimentoZero     , // 0 = N�o; 1 = Sim;
        intAvancarPagina     , // int         intAvancarPagina     , // 0 = N�o; 1 = Sim;
        intImprimirDataHoje    // int         intImprimirHoje       // 0 = N�o; 1 = Sim;
        );
        //----------------------------------------------------
       
        break;
      case 3:
        //ImprimeRazaoGrafica imprimeRazaoGrafica = new ImprimeRazaoGrafica( );
        imprimeRazaoGrafica.printRazao(
          conn        , // Connection  con                  ,
          strContasSelecionadas, // String      strContasSelecionadas,
          intCriterio          , //1           , // int         intCriterio          , // 0= Todas as contas; 1= contas selecionadas
          intMaxLinhas         ,//96          , // int         intMaximoLinhas      ,
          intImprimirNulos     , // 0          , // int         intMovimentoZero     , // 0 = N�o; 1 = Sim;
          intAvancarPagina     , // 0          , // int         intAvancarPagina     , // 0 = N�o; 1 = Sim;
          intImprimirDataHoje        // 1            // int         intImprimirHoje      , // 0 = N�o; 1 = Sim;
          );

        break; 
      case 4:  
        //-------------------------------------------------------
        // Forma antiga inicial <==<< N�O APAGAR
        intErro = razao.gerarRazao(
          conn                 , //Connection  con                  ,
          strContasSelecionadas, //String      strContasSelecionadas,
          intCriterio          , // 0= Todas as contas; 1= contas selecionadas
          intTipoImpressao     , // 1= em arquivo; 2= matricial; 3=grafica
          intMaxLinhas         ,
          intImprimirNulos     , // int         intMovimentoZero     , // 0 = N�o; 1 = Sim;
          intAvancarPagina     , // 0 = N�o; 1 = Sim;
          intImprimirDataHoje    // int intImprimirHoje        // 0 = N�o; 1 = Sim;
          );   
        break; 
    }


    if(intErro > 0)
    {
        JOptionPane.showMessageDialog(null,"Houve um Erro ao gerar o Razao");
        intErro = 900;
        return intErro;        
    }
    //---------------------------------------------------
    //jtxaRazao.setText(strContasSelecionadas);  //"");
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

  //=================================================
/*
  private Action SimMovimentoZero = new SimMovimentoZero();
  private Action NaoMovimentoZero = new NaoMovimentoZero();

*/

  //------------------------------------------------------
  //              N
  public class NaoMovimentoZero extends AbstractAction 
  {
    public NaoMovimentoZero() 
    {
      putValue(NAME, "N�o");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_N));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+N");
    }
  }
  //.......................................................
  //        S
  public class SimMovimentoZero extends AbstractAction 
  {
    public SimMovimentoZero() 
    {
      putValue(NAME, "Sim");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_S));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+T");
    }
  }
  //------------------------------------------------------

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