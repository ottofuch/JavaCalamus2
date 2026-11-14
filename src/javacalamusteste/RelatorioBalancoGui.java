package javacalamusteste;

// RelatorioBalancoGui 23-01-2006 Dialog Temporario para Relatorio Diario

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

//..............................
import java.util.*;
import java.io.*;
import java.sql.*;
import javax.swing.event.*;
//..............................



/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */


public class RelatorioBalancoGui extends JDialog //JFrame 
{
  JPanel contentPane;
  JButton jbtnGerarRelatorio = new JButton();
  JButton jbtnSalvarTexto = new JButton();
  JButton jbtnRecuperarTexto = new JButton();
  JButton jbtnImpressoraMatricial = new JButton();
  JButton jbtnImpressoraGrafica = new JButton();
  JPanel jpnlDataInicialFinal = new JPanel();
  JPanel jpnlFolhaInicial = new JPanel();
  JPanel jpnlSaldoZero = new JPanel();
  JPanel jpnlSoAtivo = new JPanel();
  JPanel jpnlDataDeHoje = new JPanel();
  JButton jbtnVoltar = new JButton();
  JTextArea jtxaBalanco = new JTextArea();
  JButton jbtnAjuda = new JButton();
  Border border1;
  Border border2;
  Border border3;
  TitledBorder titledBorder1;
  JPanel jpnlEscolherLinhas = new JPanel();
  Border border4;
  TitledBorder titledBorder2;
  Border border5;
  TitledBorder titledBorder3;
  Border border6;
  TitledBorder titledBorder4;
  Border border7;
  TitledBorder titledBorder5;
  JLabel jlblDataDeHoje = new JLabel();
  JLabel jlblPassivo = new JLabel();
  JLabel jlblContas = new JLabel();
  JLabel jlblSaldoZero = new JLabel();
  JLabel jlblDataInicial = new JLabel();
  JTextField jtxfDataInicial = new JTextField();
  JLabel jlblDataFinal = new JLabel();
  JTextField jtxfDataFinal = new JTextField();
  JTextField jtxfFolhaInicial = new JTextField();
  JButton jbtnAtivar = new JButton();
  JComboBox jcmbxLinhasPorPagina = new JComboBox();
  JButton jbtnOKLinhas = new JButton();

  JScrollPane jscrollpps = new JScrollPane();
  String strBalancoAjuda = "";
  int intStatusAjuda     = 0;
  //------------------------------------------------------
  JRadioButton jrbtnSoAtivoEPassivo = new JRadioButton();
  JRadioButton jrbtnTodasContas     = new JRadioButton();
  final ButtonGroup groupImprimirTudoOuParte   = new ButtonGroup();

  JRadioButton jrbtnSimSaldoZero = new JRadioButton();
  JRadioButton jrbtnNaoSaldoZero = new JRadioButton();
  final ButtonGroup groupImprimirSaldoZero    = new ButtonGroup();

  JRadioButton jrbtnSimImprimirDataHoje = new JRadioButton();
  JRadioButton jrbtnNaoImprimirDataHoje = new JRadioButton();
  final ButtonGroup groupImprimirDataHoje = new ButtonGroup();
  //-------------------------------------------------------

  private Action SimImprimeValoresNulos = new SimImprimeValoresNulos(); 
  private Action NaoImprimeValoresNulos = new NaoImprimeValoresNulos(); 
  private Action SoAtivoEPassivo        = new SoAtivoEPassivo(); 
  private Action TodasAsContas          = new TodasAsContas(); 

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

  String strNomeDaImpressora = "";

  static MyOwnFocusTraversalPolicy newPolicy; 

  //===========================================
  public RelatorioBalancoGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarRelatorioBalancoGui(conn);
  }
  //-------------------------------------------
  public RelatorioBalancoGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;  
     executarRelatorioBalancoGui(conn);
  }
  //-------------------------------------------
  public RelatorioBalancoGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;  
     executarRelatorioBalancoGui(conn);
  }
  //-------------------------------------------
  public void executarRelatorioBalancoGui(Connection con) 
  {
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
      int intErro = 0;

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

      jtxfFolhaInicial.requestFocus();

    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  }

  //================================================

  //------------------------------------------------
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();
    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(178, 178, 178));
    border2 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border3 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));

    //titledBorder1 = new TitledBorder(border3," Folha Inicial");
    titledBorder1 = new TitledBorder(border3, " Folha Inicial F11 ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border4 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));

  //titledBorder2 = new TitledBorder(border4, "Escolher Linhas F12");
    titledBorder2 = new TitledBorder(border4, "Escolher Linhas F12",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border5 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));

    //titledBorder3 = new TitledBorder(border5,"Imprimir com");
    titledBorder3 = new TitledBorder(border5, "Imprimir com",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border6 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));

    //titledBorder4 = new TitledBorder(border6,"Imprimir");
    titledBorder4 = new TitledBorder(border6, "Imprimir",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border7 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));

    //titledBorder5 = new TitledBorder(border7,"Imprimir");
    titledBorder5 = new TitledBorder(border7, "Imprimir",0,0,new java.awt.Font("Dialog", 0, 11)); 

    jbtnGerarRelatorio.setBounds(new Rectangle(24, 17, 107, 25));
    jbtnGerarRelatorio.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnGerarRelatorio.setMargin(new Insets(2, 1, 2, 1));
    jbtnGerarRelatorio.setText("Gerar Texto F8");
    jbtnGerarRelatorio.setFocusable(false);

    contentPane.setLayout(null);

    this.setSize(new Dimension(731, 424));
    this.setTitle("Relatorio: Balanco  23-01-2006 Dialog");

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


    jbtnSalvarTexto.setBounds(new Rectangle(141, 17, 103, 25));
    jbtnSalvarTexto.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnSalvarTexto.setMargin(new Insets(2, 1, 2, 1));
    jbtnSalvarTexto.setText("Salvar Texto F6");
    jbtnSalvarTexto.setFocusable(false);

    jbtnRecuperarTexto.setBounds(new Rectangle(256, 17, 130, 25));
    jbtnRecuperarTexto.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnRecuperarTexto.setMargin(new Insets(2, 1, 2, 1));
    jbtnRecuperarTexto.setText("RecuperarTexto F7");
    jbtnRecuperarTexto.setFocusable(false);

    jbtnImpressoraMatricial.setBounds(new Rectangle(399, 18, 143, 25));
    jbtnImpressoraMatricial.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnImpressoraMatricial.setMargin(new Insets(2, 1, 2, 1));
    jbtnImpressoraMatricial.setText("Impressora Matricial F9");
    jbtnImpressoraMatricial.setFocusable(false);

    jbtnImpressoraGrafica.setBounds(new Rectangle(554, 18, 144, 25));
    jbtnImpressoraGrafica.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnImpressoraGrafica.setMargin(new Insets(2, 1, 2, 1));
    jbtnImpressoraGrafica.setText("Impressora Grafica F10");
    jbtnImpressoraGrafica.setFocusable(false);

    jpnlDataInicialFinal.setBorder(border2);
    jpnlDataInicialFinal.setBounds(new Rectangle(24, 54, 113, 101));
    jpnlDataInicialFinal.setLayout(null);
    jpnlFolhaInicial.setBorder(titledBorder1);
    jpnlFolhaInicial.setBounds(new Rectangle(143, 49, 106, 106));
    jpnlFolhaInicial.setLayout(null);
    jpnlSaldoZero.setBackground(Color.cyan);
    jpnlSaldoZero.setBorder(titledBorder3);
    jpnlSaldoZero.setBounds(new Rectangle(376, 49, 105, 88));
    jpnlSaldoZero.setLayout(null);
    jpnlSoAtivo.setBackground(Color.green);
    jpnlSoAtivo.setBorder(titledBorder4);
    jpnlSoAtivo.setBounds(new Rectangle(484, 48, 91, 91));
    jpnlSoAtivo.setLayout(null);
    jpnlDataDeHoje.setBackground(Color.yellow);
    jpnlDataDeHoje.setBorder(titledBorder5);
    jpnlDataDeHoje.setBounds(new Rectangle(582, 46, 117, 90));
    jpnlDataDeHoje.setLayout(null);

    jbtnVoltar.setBounds(new Rectangle(554, 144, 73, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);

    jtxaBalanco.setBorder(border1);
    jtxaBalanco.setText("");
    jtxaBalanco.setBounds(new Rectangle(26, 177, 671, 195));
    jtxaBalanco.setFont(new java.awt.Font("MonoSpaced",0,12));


    strBalancoAjuda = "";
    //..........................................................
    jscrollpps.setBorder(BorderFactory.createLineBorder(Color.black));
    jscrollpps.setBounds(new Rectangle(26, 177, 671, 195));   //14, 274, 675, 164));
    jscrollpps.setFocusable(false);
    //..........................................................


    jbtnAjuda.setBounds(new Rectangle(433, 146, 73, 25));
    jbtnAjuda.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAjuda.setMargin(new Insets(2, 1, 2, 1));
    jbtnAjuda.setText("Ajuda F1");
    jbtnAjuda.setFocusable(false);

    jpnlEscolherLinhas.setBorder(titledBorder2);
    jpnlEscolherLinhas.setBounds(new Rectangle(256, 48, 115, 106));
    jpnlEscolherLinhas.setLayout(null);

    //--------------------- radio buttons ---------------
    jrbtnSimImprimirDataHoje.setBackground(Color.yellow);
    jrbtnSimImprimirDataHoje.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnSimImprimirDataHoje.setMargin(new Insets(2, 1, 2, 1));
    jrbtnSimImprimirDataHoje.setText("Sim");
    jrbtnSimImprimirDataHoje.setBounds(new Rectangle(20, 33, 62, 23));
    jrbtnSimImprimirDataHoje.setFocusable(false);
    jrbtnSimImprimirDataHoje.setActionCommand("simdatahoje");

    jrbtnNaoImprimirDataHoje.setBackground(Color.yellow);
    jrbtnNaoImprimirDataHoje.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnNaoImprimirDataHoje.setSelected(true);
    jrbtnNaoImprimirDataHoje.setText("Nao");
    jrbtnNaoImprimirDataHoje.setBounds(new Rectangle(19, 52, 55, 23));
    jrbtnNaoImprimirDataHoje.setFocusable(false);
    jrbtnNaoImprimirDataHoje.setActionCommand("naodatahoje");

    groupImprimirDataHoje.add(jrbtnSimImprimirDataHoje);
    groupImprimirDataHoje.add(jrbtnNaoImprimirDataHoje);

//.SimImprimeValoresNulos
//.NaoImprimeValoresNulos
//.SoAtivoEPassivo
//.TodasAsContas


    //----------------------------------------------------
    jrbtnSoAtivoEPassivo = new JRadioButton(SoAtivoEPassivo);
    jrbtnSoAtivoEPassivo.setBackground(Color.green);
    jrbtnSoAtivoEPassivo.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnSoAtivoEPassivo.setMargin(new Insets(1, 1, 1, 1));
    jrbtnSoAtivoEPassivo.setSelected(true);
    jrbtnSoAtivoEPassivo.setText("So Ativo e Passivo");
    jrbtnSoAtivoEPassivo.setBounds(new Rectangle(5, 18, 78, 20));
    jrbtnSoAtivoEPassivo.setFocusable(false);
    jrbtnSoAtivoEPassivo.setActionCommand("soativoepassivo");

    jrbtnTodasContas = new JRadioButton(TodasAsContas);
    jrbtnTodasContas.setBackground(Color.green);
    jrbtnTodasContas.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnTodasContas.setMargin(new Insets(1, 1, 1, 1));
    jrbtnTodasContas.setBounds(new Rectangle(6, 50, 78, 19));
    jrbtnTodasContas.setFocusable(false);
    jrbtnTodasContas.setActionCommand("todasascontas");

    groupImprimirTudoOuParte.add(jrbtnSoAtivoEPassivo);
    groupImprimirTudoOuParte.add(jrbtnTodasContas);

    //-----------------------------------------------------
    jrbtnSimSaldoZero = new JRadioButton(SimImprimeValoresNulos);
    jrbtnSimSaldoZero.setBackground(Color.cyan);
    jrbtnSimSaldoZero.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnSimSaldoZero.setBounds(new Rectangle(11, 30, 57, 23));
    jrbtnSimSaldoZero.setFocusable(false);
    jrbtnSimSaldoZero.setActionCommand("simsaldoZero");

    jrbtnNaoSaldoZero = new JRadioButton(NaoImprimeValoresNulos);
    jrbtnNaoSaldoZero.setBackground(Color.cyan);
    jrbtnNaoSaldoZero.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnNaoSaldoZero.setSelected(true);
    jrbtnNaoSaldoZero.setText("Nao");
    jrbtnNaoSaldoZero.setBounds(new Rectangle(11, 52, 59, 23));
    jrbtnNaoSaldoZero.setFocusable(false);
    jrbtnNaoSaldoZero.setActionCommand("naosaldozero");

    groupImprimirSaldoZero.add(jrbtnSimSaldoZero);
    groupImprimirSaldoZero.add(jrbtnNaoSaldoZero);
   
    //-----------------------------------------------------

    jlblDataDeHoje.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblDataDeHoje.setText(" Data de hoje");
    jlblDataDeHoje.setBounds(new Rectangle(12, 20, 96, 15));

    jlblPassivo.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblPassivo.setText("Passivo");
    jlblPassivo.setBounds(new Rectangle(25, 34, 72, 15));
    jlblContas.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblContas.setText("Contas");
    jlblContas.setBounds(new Rectangle(25, 64, 74, 15));
    jlblSaldoZero.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblSaldoZero.setText("Saldo Zero");
    jlblSaldoZero.setBounds(new Rectangle(9, 15, 68, 15));


    jlblDataInicial.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblDataInicial.setText("Data Inicial");
    jlblDataInicial.setBounds(new Rectangle(8, 10, 90, 15));

    jtxfDataInicial.setText("00-00-0000");
    jtxfDataInicial.setBounds(new Rectangle(8, 24, 93, 23));
    jtxfDataInicial.setEditable(false);
    jtxfDataInicial.setFocusable(false);
    jtxfDataInicial.setBackground(Color.orange);

    jlblDataFinal.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblDataFinal.setText("Data Final");
    jlblDataFinal.setBounds(new Rectangle(7, 51, 96, 15));

    jtxfDataFinal.setText("00-00-0000");
    jtxfDataFinal.setBounds(new Rectangle(6, 67, 96, 21));
    jtxfDataFinal.setEditable(false);
    jtxfDataFinal.setFocusable(false);
    jtxfDataFinal.setBackground(Color.orange);


    jtxfFolhaInicial.setText("");
    jtxfFolhaInicial.setBounds(new Rectangle(10, 32, 81, 20));
    jtxfFolhaInicial.setEditable(true);
    jtxfFolhaInicial.setFocusable(true);

    jbtnAtivar.setBounds(new Rectangle(9, 66, 86, 25));
    jbtnAtivar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAtivar.setMargin(new Insets(2, 1, 2, 1));
    jbtnAtivar.setText("Ativar F2");
    jbtnAtivar.setFocusable(false);

    jcmbxLinhasPorPagina.setBounds(new Rectangle(14, 25, 84, 21));
    jcmbxLinhasPorPagina.addItem("60");
    jcmbxLinhasPorPagina.addItem("96");
    jcmbxLinhasPorPagina.setEditable(true);
    jcmbxLinhasPorPagina.setFont(new java.awt.Font("Dialog", 0, 11));
    jcmbxLinhasPorPagina.setFocusable(true);


    jbtnOKLinhas.setBounds(new Rectangle(11, 62, 92, 25));
    jbtnOKLinhas.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnOKLinhas.setMargin(new Insets(2, 1, 2, 1));
    jbtnOKLinhas.setText("OK Linhas F3");
    jbtnOKLinhas.setFocusable(false);

    contentPane.add(jbtnGerarRelatorio, null);

    //contentPane.add(jtxaBalanco, null);

    contentPane.add(jbtnSalvarTexto, null);
    contentPane.add(jbtnRecuperarTexto, null);
    contentPane.add(jbtnImpressoraMatricial, null);
    contentPane.add(jbtnImpressoraGrafica, null);
    contentPane.add(jpnlDataDeHoje, null);
    contentPane.add(jpnlSaldoZero, null);
    jpnlDataDeHoje.add(jlblDataDeHoje, null);
    jpnlDataDeHoje.add(jrbtnSimImprimirDataHoje, null);
    jpnlDataDeHoje.add(jrbtnNaoImprimirDataHoje, null);
    jpnlSoAtivo.add(jrbtnSoAtivoEPassivo, null);
    jpnlSoAtivo.add(jlblPassivo, null);
    jpnlSoAtivo.add(jrbtnTodasContas, null);
    jpnlSoAtivo.add(jlblContas, null);
    contentPane.add(jbtnAjuda, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jpnlDataInicialFinal, null);
    jpnlSaldoZero.add(jlblSaldoZero, null);
    jpnlSaldoZero.add(jrbtnSimSaldoZero, null);
    jpnlSaldoZero.add(jrbtnNaoSaldoZero, null);
    jpnlDataInicialFinal.add(jlblDataInicial, null);
    jpnlDataInicialFinal.add(jtxfDataInicial, null);
    jpnlDataInicialFinal.add(jlblDataFinal, null);
    jpnlDataInicialFinal.add(jtxfDataFinal, null);
    contentPane.add(jpnlFolhaInicial, null);
    jpnlFolhaInicial.add(jtxfFolhaInicial, null);
    jpnlFolhaInicial.add(jbtnAtivar, null);
    contentPane.add(jpnlEscolherLinhas, null);
    jpnlEscolherLinhas.add(jcmbxLinhasPorPagina, null);
    jpnlEscolherLinhas.add(jbtnOKLinhas, null);
    contentPane.add(jpnlSoAtivo, null);
    //...................................
    contentPane.add(jscrollpps, null);
    jscrollpps.getViewport().setBackground(jtxaBalanco.getBackground());
    jscrollpps.getViewport().add(jtxaBalanco); 
    //...................................

    //.......................................
    //this.setVisible(true);

//    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
//    {
//      public void actionPerformed(ActionEvent ev)
//      {
//        dispose();  //System.exit(0);
//      }
//    });
    //.......................................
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
        //gerarRelatorio();
        gerarRelatorioArquivo();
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
    //------------------------------------------------
    UPlanoContas planoDeContas = new UPlanoContas();
    jtxfDataInicial.setText(planoDeContas.obterDataInicial(conn, ".") );
    jtxfDataFinal.setText(planoDeContas.obterDataFinal(conn, ".") );

    this.setVisible(true);

  } //Fim jbInit

  //Overridden so we can exit when window is closed
  protected void processWindowEvent(WindowEvent e) 
  {
    super.processWindowEvent(e);
    if (e.getID() == WindowEvent.WINDOW_CLOSING) 
    {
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
          RelatorioBalancoGui d = new RelatorioBalancoGui(f, "Relatorio Balanco",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................
    //RelatorioBalancoGui frame = new RelatorioBalancoGui();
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
            return RelatorioBalancoGui.this;
         } 
         if(aComponent.equals(jcmbxLinhasPorPagina))
         {
            return RelatorioBalancoGui.this;
         }
         if(
             aComponent.equals(jtxaBalanco)               ||
             aComponent.equals(jtxfDataInicial)           ||
             aComponent.equals(jtxfDataFinal)             ||
             aComponent.equals(jbtnAjuda)                 || // F1
             aComponent.equals(jbtnAtivar)                || // F2
             aComponent.equals(jbtnOKLinhas)              || // F3
             aComponent.equals(jbtnVoltar)                || // F4
             aComponent.equals(jbtnSalvarTexto)           || // F6
             aComponent.equals(jbtnRecuperarTexto)        || // F7
             aComponent.equals(jbtnGerarRelatorio)        || // F8
             aComponent.equals(jbtnImpressoraMatricial)   || // F9
             aComponent.equals(jbtnImpressoraGrafica)     || // F10
             aComponent.equals(jrbtnSoAtivoEPassivo)      ||
             aComponent.equals(jrbtnTodasContas)          ||
             aComponent.equals(jrbtnSimSaldoZero)         ||
             aComponent.equals(jrbtnNaoSaldoZero)         ||
             aComponent.equals(jrbtnSimImprimirDataHoje)  ||
             aComponent.equals(jrbtnNaoImprimirDataHoje) 
          )
        {
           return RelatorioBalancoGui.this;
        } 
        return RelatorioBalancoGui.this;
     } 

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
       if(aComponent.equals(jtxfFolhaInicial))
       {
          return RelatorioBalancoGui.this;
       } 
       if(aComponent.equals(jcmbxLinhasPorPagina)) //jcmbxEscolherLinhas))
       {
          return RelatorioBalancoGui.this;
       }
       if(
             aComponent.equals(jtxaBalanco)               ||
             aComponent.equals(jtxfDataInicial)           ||
             aComponent.equals(jtxfDataFinal)             ||
             aComponent.equals(jbtnAjuda)                 || // F1
             aComponent.equals(jbtnAtivar)                || // F2
             aComponent.equals(jbtnOKLinhas)              || // F3
             aComponent.equals(jbtnVoltar)                || // F4
             aComponent.equals(jbtnSalvarTexto)           || // F6
             aComponent.equals(jbtnRecuperarTexto)        || // F7
             aComponent.equals(jbtnGerarRelatorio)        || // F8
             aComponent.equals(jbtnImpressoraMatricial)   || // F9
             aComponent.equals(jbtnImpressoraGrafica)     || // F10
             aComponent.equals(jrbtnSoAtivoEPassivo)      ||
             aComponent.equals(jrbtnTodasContas)          ||
             aComponent.equals(jrbtnSimSaldoZero)         ||
             aComponent.equals(jrbtnNaoSaldoZero)         ||
             aComponent.equals(jrbtnSimImprimirDataHoje)  ||
             aComponent.equals(jrbtnNaoImprimirDataHoje)
          )
       {
         return RelatorioBalancoGui.this;
       } 
       return RelatorioBalancoGui.this; 
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
         return RelatorioBalancoGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return RelatorioBalancoGui.this; 
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
         return jtxfFolhaInicial;
     }

   }

  //=================================================
  //=================================================

  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if(     keyCode == KeyEvent.VK_F1)   {ajuda()              ; }
      else if(keyCode == KeyEvent.VK_F2)   {ativar()             ; } 
      else if(keyCode == KeyEvent.VK_F3)   {oKLinhas()           ; }
      else if(keyCode == KeyEvent.VK_F4)   {voltar()             ; }
      //else if(keyCode == KeyEvent.VK_F5)   {esvaziar()           ; } //+
      else if(keyCode == KeyEvent.VK_F6)   {salvarTexto()        ; }
      else if(keyCode == KeyEvent.VK_F7)   {recuperarTexto()     ; }
      else if(keyCode == KeyEvent.VK_F8)   {gerarRelatorio()     ; }
      else if(keyCode == KeyEvent.VK_F9)   {impressoraMatricial(); }
      else if(keyCode == KeyEvent.VK_F10)  {impressoraGrafica()  ; }
      else if(keyCode == KeyEvent.VK_F11)  {jtxfFolhaInicial.requestFocus()    ; }
      else if(keyCode == KeyEvent.VK_F12)  {jcmbxLinhasPorPagina.requestFocus(); }
      else if(keyCode == KeyEvent.VK_PAGE_UP)   {jrbtnSimImprimirDataHoje.setSelected(true); }
      else if(keyCode == KeyEvent.VK_PAGE_DOWN) {jrbtnNaoImprimirDataHoje.setSelected(true); }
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
      strBalancoAjuda = 
       "\n" +
       " Sequ�ncia de Opera��es (Clique dentro e use PageUp e PageDown para ler)\n" +

       "\n" +

       "  a) A Data Inicial e a Data Final N�O s�o modific�veis\n" +

       "  b) Digitar a Folha Inicial do Balanco e apertar o bot�o [Ativar]\n" +

       "  c) Escolher linhas por p�gina e apertar o bot�o [OK Linhas]\n" +

       "        60 linhas para impressora matricial\n" + 

       "        96 linhas para impressora laser HP\n" + 

       "        Digitar manualmente o numero de linhas para outras\n" + 

       "           impressoras, tais como a jato de tinta\n" + 

       "  d) Apertar botao [Gerar Texto]\n" + 

       "  e) Apertar bot�o [Salvar Texto] (obrigat�rio com impressora matricial)\n" +

       "  f) Apertar bot�o [Imprimir Texto]\n" +

       "     (Se foram escolhidas 60 linhas, vai aparecer uma tela preta\n" +

       "      com um menu - selecionar a op��o 2 - Balanco)\n" ;
      intStatusAjuda = 1;
      jtxaBalanco.setText(strBalancoAjuda);
    }
    else
    { 
      strBalancoAjuda = "";
      intStatusAjuda = 0; 
      jtxaBalanco.setText(strBalancoAjuda);
      jtxfFolhaInicial.requestFocus();
    }

  }
  //-------------------------------------------------------------------
  //                F2 
  public void ativar()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F2" );
    UCalamGeral calamGeral = new UCalamGeral();
    //------------------------ Folha Inicial ----------------------
    int intPaginaInicial = 0;
    if(calamGeral.verSeStringSoTemNumeros(jtxfFolhaInicial.getText()) == true)
    {
    }
    else
    {
       JOptionPane.showMessageDialog(RelatorioBalancoGui.this, "A Folha Inicial tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
       bolAtivado = false;
       return;
    }
    intPaginaInicial = Integer.parseInt(jtxfFolhaInicial.getText().trim());
    if(intPaginaInicial <= 0)
    {
      JOptionPane.showMessageDialog(RelatorioBalancoGui.this, "Digite a P�gina Inicial" , "Error", JOptionPane.ERROR_MESSAGE);
      bolAtivado = false;
      return;
    }
    //------------------------------------------------------
    intPrimeiraFolha = intPaginaInicial;
    bolAtivado = true;

  }
  //-------------------------------------------------------------------  
  //  jbtnOkLinhas                F3
  public void oKLinhas()
  {
    //------------------------ Linhas por P�gina --------------------
    //UCalamGeral calamGeral = new UCalamGeral();
    //strMaxLinhas = jcmbxLinhasPorPagina.getSelectedItem().toString();
    //if(calamGeral.verSeStringSoTemNumeros(jcmbxLinhasPorPagina.getSelectedItem().toString()) == true)
    //{
    //   JOptionPane.showMessageDialog(RelatorioBalancoGui.this, jcmbxLinhasPorPagina.getSelectedItem().toString() + " linhas\nSe voc� digitou um valor diferente, aperte Enter depois de digitar");
    //}
    //else
    //{
    //   JOptionPane.showMessageDialog(RelatorioBalancoGui.this, "Selecione a quantidade de Linhas por P�gina;\nSe digitar valor diferente de 60 ou 96\naperte Enter" , "Error", JOptionPane.ERROR_MESSAGE);
    //   return;
    //}
    //...................................................
    //intMaxLinhas =  Integer.parseInt(strMaxLinhas); 
    //intMaxLinhasNaoOK = 1;
    //-------------------------------------------------------------
    UCalamGeral calamGeral = new UCalamGeral();
    intMaxLinhasNaoOK = 0;   

    //------------------------ Linhas por P�gina --------------------
    String strMaxLinhas = "";
    strMaxLinhas = jcmbxLinhasPorPagina.getSelectedItem().toString();

    if(calamGeral.verSeStringSoTemNumeros(strMaxLinhas) == false)    //boolean
    {
       JOptionPane.showMessageDialog(RelatorioBalancoGui.this, "Apenas digitos de 0 a 9 podem ser usados" , "Erro", JOptionPane.ERROR_MESSAGE);
       intMaxLinhasNaoOK = 0;
       return;
    }
    //...................................................
    intMaxLinhas =  Integer.parseInt(strMaxLinhas); 
    if(intMaxLinhas < 1)
    {
       JOptionPane.showMessageDialog(RelatorioBalancoGui.this, "A quantidade de linhas tem que ser maior do que zero" , "Erro", JOptionPane.ERROR_MESSAGE);
       intMaxLinhasNaoOK = 0;
       return;
    }
    //...................................................

    if(calamGeral.verSeStringSoTemNumeros(strMaxLinhas.trim()) == true) 
    {
       JOptionPane.showMessageDialog(RelatorioBalancoGui.this, jcmbxLinhasPorPagina.getSelectedItem().toString() + " linhas\nSe voc� digitou um valor diferente, aperte Enter depois de digitar");
    }
    else
    {
       JOptionPane.showMessageDialog(RelatorioBalancoGui.this, "Selecione a quantidade de Linhas por P�gina;\nSe digitar valor diferente de 60 ou 96\naperte Enter" , "Erro", JOptionPane.ERROR_MESSAGE);
       intMaxLinhasNaoOK = 0;
       return;
    }

    intMaxLinhasNaoOK = 1;


  }
  //-------------------------------------------------------------------
  //  jbtnVoltar               F4
  public void voltar()
  {
    dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //  esvaziar                    F5
  public void esvaziar()
  {
    JOptionPane.showMessageDialog(null,"Apertou F5" );
  }
  //-------------------------------------------------------------------  
  //  jbtnSalvarTexto             F6
  public void salvarTexto()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F6" );

     int intQuantidadeDeLinhas = 0;
     if(jtxaBalanco.getText().trim().equals(""))   
     {
        JOptionPane.showMessageDialog(null,"N�o h� Texto para Salvar" ); 
        return;
     }
     else
     {
        intQuantidadeDeLinhas = jtxaBalanco.getLineCount();
        //JOptionPane.showMessageDialog(null,"Quantidade de Linhas " + intQuantidadeDeLinhas);      
     }
     //---------------------- Abrir arquivo de saida ---------------------     
     FileOutputStream fout;
     int    intCaractereExportar = 0;
     String strLinhaExportar     = "";

     try
     {
       fout = new FileOutputStream("Balanco.txt");
     }
     catch(FileNotFoundException e)
     {
       //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
       JOptionPane.showMessageDialog(null,"221 Erro ao abrir arquivo de saida Balanco.txt");
       return;
     }
     //......................................................

     strLinhaExportar = jtxaBalanco.getText();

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
       System.out.println("erro ao fechar arquivo Balnaco.txt");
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
    jtxaBalanco.setText("");

    byte buff[] = new byte[1];
    try 
    {
      InputStream fileIn = new FileInputStream("Balanco.txt");
      while(( intI =  fileIn.read(buff)) != -1)
      {
        String strCaractere = new String(buff);
        if(strCaractere.equals("\n") == true)
        {
          strLinha += strCaractere;
          jtxaBalanco.append(strLinha);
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
    int intErro = 0;
    intTipoImpressao = 1; // 1 - colocar na tela; 2 - matricial; 3 - grafica
    strNomeDaImpressora = "Balanco.txt";

    intErro = gerarRelatorio();
    if(intErro > 0)
    {
       return;
    }
    recuperarTexto();

  }
  //--------------------------------------------------------------------
  public int gerarRelatorio()
  {

    int intErro = 0;
    String strLinhaDeFiltragemSQL = "";

    if( bolNaoPermitidoGerar == true)
    {
      JOptionPane.showMessageDialog(null,"Houve altera��es desde que o Per�odo foi gerado pela �ltima vez. Gere o Per�odo novamente");
      return 800;
    }
    if(bolAtivado == false)
    {
      JOptionPane.showMessageDialog(RelatorioBalancoGui.this, "Faltou ativar a Folha Inicial" , "Error", JOptionPane.ERROR_MESSAGE);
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
    int intImprimirNulos    = 0;
    int intTodasOuAP        = 0;
    //------------------ Imprimir Todas contas ou s� Ativo e Passivo-------------------
    String strChoiceTodasOuAP = groupImprimirTudoOuParte.getSelection().getActionCommand();
    if(strChoiceTodasOuAP.equals("soativoepassivo") == true)
    {
      intTodasOuAP = 1;  //S� Ativo e Passivo
      //strLinhaDeFiltragemSQL = "select * from planodecontas order by codigodeclassificacao";
      strLinhaDeFiltragemSQL = "select * from planodecontas where CodigoDeClassificacao like '1%' or CodigoDeClassificacao like '2%' ";
    } 
    if(strChoiceTodasOuAP.equals("todasascontas") == true)
    {
      intTodasOuAP = 0;
      strLinhaDeFiltragemSQL   = "select * from planodecontas  where codigodeclassificacao like '%' ";
    } 


    //--------------- ImprimirNulos --------------------------------
    String strChoiceImprimirSaldosZero = groupImprimirSaldoZero.getSelection().getActionCommand();
    if(strChoiceImprimirSaldosZero.equals("simsaldoZero") == true)
    {
      intImprimirNulos    = 1;   
    } 
    if(strChoiceImprimirSaldosZero.equals("naosaldozero") == true)
    {
      intImprimirNulos    = 0; 
      //strLinhaDeFiltragem = strLinhaDeFiltragem + " and (saldinicdeb > 0 or saldiniccred > 0 or movdeb > 0 or movcred > 0 or saldfindeb > 0 or saldfincred > 0) ";  
      strLinhaDeFiltragemSQL = strLinhaDeFiltragemSQL + " and (  saldfindeb > 0 or saldfincred > 0) ";  
    } 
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
    strLinhaDeFiltragemSQL = strLinhaDeFiltragemSQL + " order by codigodeclassificacao";
    //--------------------------------------------------------------------
    //JOptionPane.showMessageDialog(null, strLinhaDeFiltragem);

    //Connection
    //DataInicial         jtxfDataInicial
    //DataFinal           jtxfDataFinal
    //FolhaInicial        intFolhaInicial
    //LinhasPorPagina     intMaxLinhas
    //TipoDeImpressao     intTipoImpressao
    //SaldoZero           intImprimirNulos
    //SoAtivoPassivo      intTodasOuAP
    //DataHoje            intImprimirDataHoje 

    //UBalanco balanco = new UBalanco();
    PrinterParaArquivoBalanco     balanco       = new PrinterParaArquivoBalanco();
    //...........................................................
    jtxaBalanco.setText("");
    //jtxaBalanco.append("ImprimirNulos:     " + Integer.toString(intImprimirNulos)    + "\n");
    //jtxaBalanco.append("ImprimirDataHoje:  " + Integer.toString(intImprimirDataHoje) + "\n");
    //jtxaBalanco.append("LinhasPorPagina:   " + Integer.toString(intMaxLinhas)        + "\n");
    //jtxaBalanco.append("Folha Inicial:     " + Integer.toString(intPrimeiraFolha)    + "\n");
    //jtxaBalanco.append("Tipo de Impressao: " + Integer.toString(intTipoImpressao)    + "\n");
    //jtxaBalanco.append("\n");
    //jtxaBalanco.append("Data Inicial:      " + jtxfDataInicial.getText().trim()      + "\n");
    //jtxaBalanco.append("Data Final:        " + jtxfDataFinal.getText().trim()        + "\n");
    //jtxaBalanco.append("TodasOuAP:         " + Integer.toString(intTodasOuAP)        + "\n");
    //jtxaBalanco.append("\n" + strLinhaDeFiltragemSQL + "\n");

    //...........................................................
/*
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
*/

  switch(intTipoImpressao)
  {

    case 1:
    case 2:
      intErro = balanco.processarImpressaoBalanco(
         conn                  , //Connection con,               
         intImprimirNulos      , //int intImprimirNulos,
         intImprimirDataHoje   , //int intImprimirDataHoje, 
         intMaxLinhas          , //int intMaxLinhas,
         intPrimeiraFolha      , //int intFolhaInicial,
         intTipoImpressao      , //int intTipoImpressora,
         strLinhaDeFiltragemSQL, //String strLinhaDeFiltragem,
         strNomeDaImpressora     //String strNomeDaImpressora  //= "balanco.txt";
         );   

        if(intErro > 0)
        {
          return intErro;
        }
        break;
    case 3:

        //---------------------------------------------------------------------------------
        ImprimeBalancoGrafica paraGrafica = new ImprimeBalancoGrafica();

        paraGrafica.printBalanco(
                 conn                  , //         Connection con        ,
                 intImprimirNulos      , //intImprimirNulos   , // 0 , //  int intValoresNules   ,
                 intMaxLinhas          , //intMaxLinhas       , //96 , //  int intMaxLinhas      ,
                 intPrimeiraFolha      , //intFolhaInicial    , // 1 , //  int intPaginaInicial  ,
                 intImprimirDataHoje   , //intImprimirDataHoje, // 1 , //  int intImprimeDataHoje,
                 intPrimeiraFolha      , //intFolhaInicial    , // 1 , //  int intLinhaInicial   ,
                 strLinhaDeFiltragemSQL  //strLinhaDeFiltragem  //   , //  "select * from planodecontas order by codigodeclassificacao", //           String strLinhaDeFiltragemSQL,
                 );

         //---------------------------------------------------------------------------------

      break;


   } //Fim switch()

    //--------------------------------------------------------------------
    bolAtivado = false; 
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
    strNomeDaImpressora = "LPT1";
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
  //                A
  public class SoAtivoEPassivo extends AbstractAction 
  {
    public SoAtivoEPassivo() 
    {
      putValue(NAME, "S� Ativo e");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_A));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //jtxaBalanco.setText("");
      //jtxfFolhaInicial.requestFocus();
    }
  }
  //.......................................................
  //                T
  public class TodasAsContas extends AbstractAction 
  {
    public TodasAsContas() 
    {
      putValue(NAME, "Todas");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_T));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+A");
    }
  }
  //------------------------------------------------------

  //====================================================================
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