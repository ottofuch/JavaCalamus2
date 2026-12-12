package javacalamusteste;

// RelatorioHistoricosGui 30-01-2006 Dialog 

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


//.............................
import java.text.*;
//.............................


/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0


  public RelatorioHistoricosGui(Frame f, String title, String message) 
  public RelatorioHistoricosGui(Frame f, String title, String message, Connection con) 
  public RelatorioHistoricosGui(JDialog f, String title, String message, Connection con) 
  public void executarRelatorioHistoricosGui(Connection con) 
  private void jbInit() throws Exception  

  public void ajuda()
  public void oKLinhas()
  public void voltar()
  public void consultarHistoricos()
  public void salvarTexto()
  public void recuperarTexto()
  public void GerarRelatorioEmArquivo()
  public int  gerarRelatorio()
  public void impressoraMatricial()
  public void impressoraGrafica()
  public void ativarConexaoFirebirdLancamentos()

 */

/* para uso mais adiante
        //########################################################
        strConsultaSQL = ""; 
        String choice = group.getSelection().getActionCommand();
        //.................................  
        if(choice.equals("analiticas") == true)
        {
           
        } 
        if(choice.equals("todas") == true)
        {

        }
        //.................................
        //JOptionPane.showMessageDialog(null,strConsultaSQL, "Teste"  , JOptionPane.ERROR_MESSAGE);
        
        //########################################################
*/


public class RelatorioHistoricosGui extends JDialog //JFrame 
{
    //...................................
    static JFrame      frame  = new JFrame("Printing Example 2");
    static JTextField  text   = new JTextField(40);
    static JButton     button = new JButton("Print...");
    static File        file;
    static Font        font; 
    static FontMetrics fontMetrics;
    static int         fontHeight;
    static int         fontAscent;

    //...................................


  JPanel  contentPane;
  JPanel  jpnlCriterio = new JPanel();
  JPanel  jpnlEscolherLinhas = new JPanel();
  JButton jbtnGerarRelatorio = new JButton();
  JButton jbtnSalvarTexto = new JButton();
  JButton jbtnRecuperarTexto = new JButton();
  JButton jbtnImpressoraMatricial = new JButton();
  JButton jbtnImpressoraGrafica = new JButton();
  JButton jbtnAjuda = new JButton();
  JButton jbtnConsultarHistoricos = new JButton();
  JButton jbtnVoltar = new JButton();
  JTextArea jtxaRelatorioHistoricos = new JTextArea();
  Border  border1;
  Border  border2;
  TitledBorder titledBorder1;
  Border  border3;
  TitledBorder titledBorder2;

  JScrollPane jscrollpps = new JScrollPane();
  String strAjuda = "";
  int intStatusAjuda     = 0;


  JRadioButton jrbtnPeloCodigoDoHistorico = new JRadioButton();
  JRadioButton jrbtnEmOrdemAlfabetica     = new JRadioButton();
  final ButtonGroup groupCriterio         = new ButtonGroup();

  JComboBox jComboBox1 = new JComboBox();
  JButton jbtnOKLinhas = new JButton();

  private Action PeloCodigoDoHistorico = new PeloCodigoDoHistorico();
  private Action EmOrdemAlfabetica     = new EmOrdemAlfabetica();

  Connection conn = null;

  String strMensagem = "";
  boolean bolNaoPermitidoGerar  = true;
  int     intPrimeiraFolha      = 0;
  int     intMaxLinhas          = 0;
  int     intPrimeiraFolhaNaoOK = 0;
  int     intMaxLinhasNaoOK     = 0;
  int     intTipoImpressao      = 0; // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
  int     intFolhaInicial       = 0;



  static MyOwnFocusTraversalPolicy newPolicy; 

  //====================================================
  public RelatorioHistoricosGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarRelatorioHistoricosGui(conn);
  }
  //----------------------------------------
  public RelatorioHistoricosGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarRelatorioHistoricosGui(conn);
  }
  //----------------------------------------
  public RelatorioHistoricosGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarRelatorioHistoricosGui(conn);
  }
  //-----------------------------------------
  public void executarRelatorioHistoricosGui(Connection con) 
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
      jbInit();

      //if(conn == null)
      //{
      //   //...............................................................
      //   try 
      //   {
      //      ConectarFirebird fireBird  = new ConectarFirebird();
      //      conn = fireBird.abrirBD();
      //      if(conn == null)
      //      {
      //        System.out.println("1. RelatorioHistoricosGui conec igual null");
      //      }
      //      else
      //      {
      //        System.out.println("2. RelatorioHistoricosGui conec NOT igual null");
      //   }
      //   }
      //   catch(Exception ex) 
      //   {
      //     ex.printStackTrace();
      //   }
      // } 
      // else
      // {
      //   System.out.println("RelatorioHistoricosGui conn diferente de null");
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

  //=========================================

  //----------------------------------------------
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();
    border1 = BorderFactory.createEtchedBorder(Color.gray,new Color(178, 178, 178));

    border2 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder1 = new TitledBorder(border2," Crit�rio ");
    titledBorder1 = new TitledBorder(border2, " Criterio ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border3 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder2 = new TitledBorder(border3," Escolher Linhas");
    titledBorder2 = new TitledBorder(border3, " Escolher Linhas F12 ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    contentPane.setLayout(null);

    this.setSize(new Dimension(696, 413));
    this.setTitle("Relatorio Historicos 30-01-2006 Dialog");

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

    jpnlCriterio.setBackground(Color.pink);
    jpnlCriterio.setBorder(titledBorder1);
    jpnlCriterio.setBounds(new Rectangle(25, 22, 172, 126));
    jpnlCriterio.setLayout(null);
    jpnlEscolherLinhas.setBackground(Color.orange);
    jpnlEscolherLinhas.setBorder(titledBorder2);
    jpnlEscolherLinhas.setBounds(new Rectangle(210, 25, 165, 128));
    jpnlEscolherLinhas.setLayout(null);

    jbtnGerarRelatorio.setBounds(new Rectangle(385, 32, 121, 25));
    jbtnGerarRelatorio.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnGerarRelatorio.setMargin(new Insets(2, 1, 2, 1));
    jbtnGerarRelatorio.setText("Gerar Relatorio F8");
    jbtnGerarRelatorio.setFocusable(false);

    jbtnSalvarTexto.setBounds(new Rectangle(388, 79, 119, 25));
    jbtnSalvarTexto.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnSalvarTexto.setMargin(new Insets(2, 1, 2, 1));
    jbtnSalvarTexto.setText("Salvar Texto F6");
    jbtnSalvarTexto.setFocusable(false);

    jbtnRecuperarTexto.setBounds(new Rectangle(388, 126, 122, 25));
    jbtnRecuperarTexto.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnRecuperarTexto.setMargin(new Insets(2, 1, 2, 1));
    jbtnRecuperarTexto.setText("Recuperar Texto F7");
    jbtnRecuperarTexto.setFocusable(false);

    jbtnImpressoraMatricial.setBackground(Color.lightGray);
    jbtnImpressoraMatricial.setBounds(new Rectangle(525, 46, 144, 40));
    jbtnImpressoraMatricial.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnImpressoraMatricial.setMargin(new Insets(2, 1, 2, 1));
    jbtnImpressoraMatricial.setText("Impressora Matricial F9");
    jbtnImpressoraMatricial.setFocusable(false);

    jbtnImpressoraGrafica.setBackground(Color.lightGray);
    jbtnImpressoraGrafica.setBounds(new Rectangle(524, 101, 145, 36));
    jbtnImpressoraGrafica.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnImpressoraGrafica.setMargin(new Insets(2, 1, 2, 1));
    jbtnImpressoraGrafica.setText("Impressora Grafica F10");
    jbtnImpressoraGrafica.setFocusable(false);

    jbtnAjuda.setBounds(new Rectangle(29, 162, 78, 25));
    jbtnAjuda.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAjuda.setMargin(new Insets(2, 1, 2, 1));
    jbtnAjuda.setText("Ajuda F1");
    jbtnAjuda.setFocusable(false);

    jbtnConsultarHistoricos.setBounds(new Rectangle(131, 163, 151, 25));
    jbtnConsultarHistoricos.setEnabled(true);
    jbtnConsultarHistoricos.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnConsultarHistoricos.setMargin(new Insets(2, 1, 2, 1));
    jbtnConsultarHistoricos.setText("Consultar Historicos F5");
    jbtnConsultarHistoricos.setFocusable(false);

    jbtnVoltar.setBounds(new Rectangle(565, 162, 73, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);

    jtxaRelatorioHistoricos.setBorder(border1);
    jtxaRelatorioHistoricos.setText("");
    jtxaRelatorioHistoricos.setBounds(new Rectangle(29, 202, 635, 156));
    jtxaRelatorioHistoricos.setFocusable(false);
    jtxaRelatorioHistoricos.setEditable(true);
    jtxaRelatorioHistoricos.setFont(new java.awt.Font("MonoSpaced",0,12));

    strAjuda = "";
    //..........................................................
    jscrollpps.setBorder(BorderFactory.createLineBorder(Color.black));
    jscrollpps.setBounds(new Rectangle(29, 202, 635, 156));   //14, 274, 675, 164));
    jscrollpps.setFocusable(false);
    //..........................................................


    jrbtnPeloCodigoDoHistorico = new JRadioButton(PeloCodigoDoHistorico);
    jrbtnPeloCodigoDoHistorico.setBackground(Color.pink);
    jrbtnPeloCodigoDoHistorico.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnPeloCodigoDoHistorico.setMargin(new Insets(2, 1, 2, 1));
    jrbtnPeloCodigoDoHistorico.setSelected(true);
    jrbtnPeloCodigoDoHistorico.setBounds(new Rectangle(15, 41, 146, 23));
    jrbtnPeloCodigoDoHistorico.setActionCommand("codigohistorico");
    jrbtnPeloCodigoDoHistorico.setFocusable(false);
    jrbtnPeloCodigoDoHistorico.setFocusable(false);
    jrbtnPeloCodigoDoHistorico.setActionCommand("codigohistorico");  

    jrbtnEmOrdemAlfabetica = new JRadioButton(EmOrdemAlfabetica);
    jrbtnEmOrdemAlfabetica.setBackground(Color.pink);
    jrbtnEmOrdemAlfabetica.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnEmOrdemAlfabetica.setMargin(new Insets(2, 1, 2, 1));
    jrbtnEmOrdemAlfabetica.setBounds(new Rectangle(13, 70, 138, 23));
    jrbtnEmOrdemAlfabetica.setActionCommand("emordemalfabetica");
    jrbtnEmOrdemAlfabetica.setFocusable(false);
    jrbtnEmOrdemAlfabetica.setFocusable(false);
    jrbtnEmOrdemAlfabetica.setActionCommand("ordemalfabetica");

    groupCriterio.add(jrbtnPeloCodigoDoHistorico);
    groupCriterio.add(jrbtnEmOrdemAlfabetica);

    jComboBox1.setBounds(new Rectangle(23, 30, 118, 21));
    //jComboBox1.setFocusable(false);    
    jComboBox1.addItem("60");
    jComboBox1.addItem("96");
    jComboBox1.setEditable(true);
    jComboBox1.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnOKLinhas.setBounds(new Rectangle(30, 70, 110, 25));
    jbtnOKLinhas.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnOKLinhas.setMargin(new Insets(2, 1, 2, 1));
    jbtnOKLinhas.setText("OK Linhas F3");
    jbtnOKLinhas.setFocusable(false);

    contentPane.add(jpnlCriterio, null);
    jpnlCriterio.add(jrbtnEmOrdemAlfabetica, null);
    jpnlCriterio.add(jrbtnPeloCodigoDoHistorico, null);
    jpnlEscolherLinhas.add(jComboBox1, null);
    jpnlEscolherLinhas.add(jbtnOKLinhas, null);
    contentPane.add(jbtnRecuperarTexto, null);
    contentPane.add(jbtnSalvarTexto, null);
    contentPane.add(jbtnGerarRelatorio, null);
    contentPane.add(jbtnImpressoraGrafica, null);
    contentPane.add(jbtnImpressoraMatricial, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jtxaRelatorioHistoricos, null);
    contentPane.add(jbtnAjuda, null);
    contentPane.add(jbtnConsultarHistoricos, null);
    contentPane.add(jpnlEscolherLinhas, null);


    contentPane.add(jscrollpps, null);
    jscrollpps.getViewport().setBackground(jtxaRelatorioHistoricos.getBackground());
    jscrollpps.getViewport().add(jtxaRelatorioHistoricos); 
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
    }); //F1
    //.......................................
    jbtnOKLinhas.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        oKLinhas();
      }
    }); //F3

    //.......................................
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar();
        //dispose();  //System.exit(0);
      }
    });
    //.......................................
    jbtnConsultarHistoricos.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        consultarHistoricos(); 
      } 
    });  //F5
    //.......................................
    jbtnSalvarTexto.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        salvarTexto();
      }
    }); //F6
    //.......................................
    jbtnRecuperarTexto.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        recuperarTexto();
      }
    }); //F7
    jbtnGerarRelatorio.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        GerarRelatorioEmArquivo(); //gerarRelatorio();
      }
    }); //F8
    //.......................................
    jbtnImpressoraMatricial.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        impressoraMatricial();
      }
    }); //F9
    //.......................................
    jbtnImpressoraGrafica.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        impressoraGrafica();
      }
    }); //F10
    //.......................................


    this.setVisible(true);


  }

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
          RelatorioHistoricosGui d = new RelatorioHistoricosGui(f, "Relatorio Historicos",
                                  "Versao JDialog", con); //"Teste");  

       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................
    //RelatorioHistoricosGui frame = new RelatorioHistoricosGui();
    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //frame.setVisible(true);
  }

  //============================================================================
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 

       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if (
             aComponent.equals(jtxaRelatorioHistoricos)    || 
             aComponent.equals(jbtnAjuda)                  || //F1
             aComponent.equals(jbtnOKLinhas)               || //F3
             aComponent.equals(jbtnVoltar)                 || //F4
             aComponent.equals(jbtnConsultarHistoricos)    || //F5
             aComponent.equals(jbtnSalvarTexto)            || //F6
             aComponent.equals(jbtnRecuperarTexto)         || //F7 
             aComponent.equals(jbtnGerarRelatorio)         || //F8
             aComponent.equals(jbtnImpressoraMatricial)    || //F9
             aComponent.equals(jbtnImpressoraGrafica)      || //F10
             aComponent.equals(jrbtnPeloCodigoDoHistorico) || //E
             aComponent.equals(jrbtnEmOrdemAlfabetica)     || //A
             aComponent.equals(jComboBox1)    
            )
         { 
           return RelatorioHistoricosGui.this;
         } 
         return RelatorioHistoricosGui.this;
     } 

//  .jtxaRelatorioHistoricos
//  .jrbtnPeloCodigoDoHistorico H
//  .jrbtnEmOrdemAlfabetica     A
//  .jComboBox1             
//   
//  .jbtnAjuda                F1
//  .jbtnOKLinhas             F3
//  .jbtnVoltar               F4
//  .jbtnConsultarHistoricos  F5
//  .jbtnSalvarTexto          F6
//  .jbtnRecuperarTexto       F7
//  .jbtnGerarRelatorio       F8
//  .jbtnImpressoraMatricial  F9
//  .jbtnImpressoraGrafica    F10

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
       if (
             aComponent.equals(jtxaRelatorioHistoricos)    || 
             aComponent.equals(jbtnAjuda)                  || //F1
             aComponent.equals(jbtnOKLinhas)               || //F3
             aComponent.equals(jbtnVoltar)                 || //F4
             aComponent.equals(jbtnConsultarHistoricos)    || //F5
             aComponent.equals(jbtnSalvarTexto)            || //F6
             aComponent.equals(jbtnRecuperarTexto)         || //F7 
             aComponent.equals(jbtnGerarRelatorio)         || //F8
             aComponent.equals(jbtnImpressoraMatricial)    || //F9
             aComponent.equals(jbtnImpressoraGrafica)      || //F10
             aComponent.equals(jrbtnPeloCodigoDoHistorico) || //E
             aComponent.equals(jrbtnEmOrdemAlfabetica)     || //A
             aComponent.equals(jComboBox1)    
          )
       {
         return RelatorioHistoricosGui.this;
       } 
       return RelatorioHistoricosGui.this; 
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
         return RelatorioHistoricosGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return RelatorioHistoricosGui.this; 
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
         return RelatorioHistoricosGui.this;
     }

   }

  //=================================================
//  jbtnAjuda                F1
//  jbtnOKLinhas             F3
//  jbtnVoltar               F4
//  jbtnConsultarHistoricos  F5
//  jbtnSalvarTexto          F6
//  jbtnRecuperarTexto       F7
//  jbtnGerarRelatorio       F8
//  jbtnImpressoraMatricial  F9
//  jbtnImpressoraGrafica    F10

  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if(     keyCode == KeyEvent.VK_F1)   {ajuda()              ; }
      else if(keyCode == KeyEvent.VK_F3)   {oKLinhas()           ; }
      else if(keyCode == KeyEvent.VK_F4)   {voltar()             ; }
      else if(keyCode == KeyEvent.VK_F5)   {consultarHistoricos(); }
      else if(keyCode == KeyEvent.VK_F6)   {salvarTexto()        ; }
      else if(keyCode == KeyEvent.VK_F7)   {recuperarTexto()     ; }
      else if(keyCode == KeyEvent.VK_F8)   {GerarRelatorioEmArquivo();} //gerarRelatorio()     ; }
      else if(keyCode == KeyEvent.VK_F9)   {impressoraMatricial(); }
      else if(keyCode == KeyEvent.VK_F10)  {impressoraGrafica()  ; }
      else if(keyCode == KeyEvent.VK_F12)  {jComboBox1.requestFocus(); }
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
       " Sequ�ncia de Opera��es " + "\n" + 
       " (Clique dentro e use PageUp e PageDown para ler)" + "\n" + "\n" +
       "  a) Selecionar o Crit�rio" + "\n" +
       "  b) Escolher linhas por p�gina e apertar o bot�o [OK Linhas] " + "\n" +
       "        60 linhas para impressora matricial " + "\n" +
       "        96 linhas para impressora laser HP " + "\n" +
       "        Digitar manualmente o numero de linhas para outras " + "\n" +
       "           impressoras, tais como a jato de tinta " + "\n" +
       "  c) Apertar botao [Gerar Relatorio] " + "\n" +
       "  d) Apertar bot�o [Salvar Texto] (obrigat�rio com impressora  " + "\n" + 
       "      matricial) " + "\n" +
       "  e) Apertar bot�o [Imprimir Texto] " + "\n" +
       "     (Se foram escolhidas 60 linhas, vai aparecer uma tela preta " + "\n" +
       "      com um menu - selecionar a op��o 5 - Hist�ricos) " + "\n";
      intStatusAjuda = 1;
      jtxaRelatorioHistoricos.setText(strAjuda);
    }
    else
    { 
      strAjuda = "";
      intStatusAjuda = 0; 
      jtxaRelatorioHistoricos.setText(strAjuda);
    }



  }
  //-------------------------------------------------------------------  
  //  jbtnOKLinhas                F3
  public void oKLinhas()
  {
    UCalamGeral calamGeral = new UCalamGeral();
    intMaxLinhasNaoOK = 0;   
    //------------------------ Linhas por P�gina --------------------
    //int intLinhas = 0;
    //if(calamGeral.verSeStringSoTemNumeros(jComboBox1.getSelectedItem().toString()) == true)
    //{
    //   JOptionPane.showMessageDialog(RelatorioHistoricosGui.this, jComboBox1.getSelectedItem().toString() + " linhas\nSe voc� digitou um valor diferente, aperte Enter depois de digitar");
    //}
    //else
    //{
    //   JOptionPane.showMessageDialog(RelatorioHistoricosGui.this, "Selecione a quantidade de Linhas por P�gina;\nSe digitar valor diferente de 60 ou 96\naperte Enter" , "Error", JOptionPane.ERROR_MESSAGE);
    //   return;
    //}
    //...................................................

    //------------------------ Linhas por P�gina --------------------
    String strMaxLinhas = "";
    strMaxLinhas = jComboBox1.getSelectedItem().toString();

    if(calamGeral.verSeStringSoTemNumeros(strMaxLinhas) == false)    //boolean
    {
       JOptionPane.showMessageDialog(RelatorioHistoricosGui.this, "Apenas digitos de 0 a 9 podem ser usados" , "Erro", JOptionPane.ERROR_MESSAGE);
       intMaxLinhasNaoOK = 0;
       return;
    }
    //...................................................
    intMaxLinhas =  Integer.parseInt(strMaxLinhas); 
    if(intMaxLinhas < 1)
    {
       JOptionPane.showMessageDialog(RelatorioHistoricosGui.this, "A quantidade de linhas tem que ser maior do que zero" , "Erro", JOptionPane.ERROR_MESSAGE);
       intMaxLinhasNaoOK = 0;
       return;
    }
    //...................................................

    if(calamGeral.verSeStringSoTemNumeros(strMaxLinhas.trim()) == true) 
    {
       JOptionPane.showMessageDialog(RelatorioHistoricosGui.this, jComboBox1.getSelectedItem().toString() + " linhas\nSe voc� digitou um valor diferente, aperte Enter depois de digitar");
    }
    else
    {
       JOptionPane.showMessageDialog(RelatorioHistoricosGui.this, "Selecione a quantidade de Linhas por P�gina;\nSe digitar valor diferente de 60 ou 96\naperte Enter" , "Erro", JOptionPane.ERROR_MESSAGE);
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
  //  jbtnPlanoDeContas           F5 
  public void consultarHistoricos()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F5" );
    //new MostrarHistoricosGui(conn);
    new MostrarHistoricosGui(RelatorioHistoricosGui.this, "Mostrar Historicos", "Versao JDialog", conn);      
  }
  //-------------------------------------------------------------------  

  //  jbtnSalvarTexto             F6
  public void salvarTexto()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F6" );
     int intQuantidadeDeLinhas = 0;
     if(jtxaRelatorioHistoricos.getText().trim().equals(""))   
     {
        JOptionPane.showMessageDialog(null,"N�o h� Texto para Salvar" ); 
        return;
     }
     else
     {
        intQuantidadeDeLinhas = jtxaRelatorioHistoricos.getLineCount();
        //JOptionPane.showMessageDialog(null,"Quantidade de Linhas " + intQuantidadeDeLinhas);      
     }
     //---------------------- Abrir arquivo de saida ---------------------     
     FileOutputStream fout;
     int    intCaractereExportar = 0;
     String strLinhaExportar     = "";

     try
     {
       fout = new FileOutputStream("RelHist.txt");
     }
     catch(FileNotFoundException e)
     {
       //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
       JOptionPane.showMessageDialog(null,"221 Erro ao abrir arquivo de saida RelHist.txt");
       return;
     }
     //......................................................

     strLinhaExportar = jtxaRelatorioHistoricos.getText();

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
       System.out.println("erro ao fechar arquivo RelHist.txt");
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
    jtxaRelatorioHistoricos.setText("");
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
      InputStream fileIn = new FileInputStream("RelHist.txt");
      while(( intI =  fileIn.read(buff)) != -1)
      {
        String strCaractere = new String(buff);
        if(strCaractere.equals("\n") == true)
        {
          strLinha += strCaractere;
          jtxaRelatorioHistoricos.append(strLinha);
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
  public void GerarRelatorioEmArquivo()
  {

    UCalamGeral calamgeral = new UCalamGeral();
    intTipoImpressao = 1; // 1 - colocar na tela; 2 - matricial; 3 - grafica
    int intErro = 0;
 
    intErro = gerarRelatorio(intTipoImpressao); 

    if(intErro > 0)
    {
      //JOptionPane.showMessageDialog(null,calamgeral.textoDeErro(intErro));
       return;   
    }
    recuperarTexto();
  }
  //  jbtnImpressoraMatricial     F9
  public void impressoraMatricial()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F9" );
    //UCalamGeral calamgeral = new UCalamGeral();

    intTipoImpressao = 2; // 1 - colocar na tela; 2 - matricial; 3 - grafica
    int intErro = 0;
    if(intMaxLinhas >= 50 && intMaxLinhas <= 60)   //== 60)
    {
    }
    else
    {
      JOptionPane.showMessageDialog(null,"A impressora Matricial exige entre 50 e 60 linhas por p�gina" );
      return;
    }
    intErro = gerarRelatorio(intTipoImpressao);
    if(intErro > 0)
    {
       return;
    }
  }
  //-------------------------------------------------------------------  
  //  jbtnImpressoraGrafica       F10
  public void impressoraGrafica()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F10" );
    if(intMaxLinhasNaoOK == 0)
    {
      JOptionPane.showMessageDialog(null,"Digite ou selecione o n�mero de Linhas por P�gina e a seguir aperte o bot�o [OK Linhas F3]");
      return;
    }
    //---------------------------------------------------
    if(intMaxLinhas < 1)
    {
      JOptionPane.showMessageDialog(null,"N�o pode ser Zero linhas" );
      return;
    }
    //----------------------------------------------------
    //---------------------------------------------------
    if(intMaxLinhas <= 60)
    {
      JOptionPane.showMessageDialog(null,"A impressora Gr�fica exige em torno de 96 linhas por p�gina\nEscolha 96 linhas e aperte OK Linhas F3" );
      return;
    }
    //----------------------------------------------------

    intTipoImpressao = 3; // 1 - colocar na tela; 2 - matricial; 3 - grafica

    if(gerarRelatorio(intTipoImpressao) > 0)
    {
       return;
    }
  }
  //-------------------------------------------------------------------  

  //-------------------------------------------------------------------
  public int gerarRelatorio(int tipoImpressao)
  {


    UCalamGeral calamgeral = new UCalamGeral();
    int intErro = 0;
    //intTipoImpressao = 1; // 1 - colocar na tela; 2 - matricial; 3 - grafica

//    UHistoricos historicos = new UHistoricos();
//    if(historicos.contarLinhasTabelaHistoricos(conn) < 1)
//    {
//      JOptionPane.showMessageDialog(null,"A tabela Historicos est� vazia");
//      //"103 A tabela de Historicos esta vazia"
//      return 103;
//    }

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
    //----------------------------------------------------
    //--------------- Criterio --------------------------------
    int intCriterio = 0;
    String strChoiceCriterio = groupCriterio .getSelection().getActionCommand();
    if(strChoiceCriterio.equals("codigohistorico") == true)
    {
      intCriterio    = 0;   
    } 
    if(strChoiceCriterio.equals("ordemalfabetica") == true)
    {
      intCriterio    = 1; 
    } 
    //----------------------------------------------------

    jtxaRelatorioHistoricos.setText("");

    URelHist relhist = new URelHist();

    //intTipoImpressao = 1; // 1 - colocar na tela; 2 - matricial; 3 - grafica
    switch(intTipoImpressao)
    {
      case 1:

        intErro = relhist.processarImpressaoHistorico(
          conn            ,
          intTipoImpressao, //int intTipoImpressora,
          intMaxLinhas     ,
          intCriterio
          );

        break;
      case 2: // Impressora matricial removida na migração para Java 17 + H2
         JOptionPane.showMessageDialog(
                 this,
                 "O suporte a impressora matricial foi removido na versão Java 17.\n"
                         + "Utilize a opção de Impressão em Arquivo ou Impressora Gráfica.",
                 "Impressão Matricial Descontinuada",
                 JOptionPane.INFORMATION_MESSAGE);
         break;
      case 3: //Impressora Grafica
         //--------------------------------------------------------------RelatorioHistoricosGui
           font = new Font("monospaced", Font.PLAIN, 7);
           ImprimeHistoricosGrafica imprimeHistoricosGrafica = new ImprimeHistoricosGrafica();
           intErro = imprimeHistoricosGrafica.printHistoricos(conn, intCriterio, font);
         //--------------------------------------------------------------
         break;
      default:
         break;
    } //Fim switch()
    if(intErro > 0)
    {
      //if( intErro == 33)
      //{
        JOptionPane.showMessageDialog(null,calamgeral.textoDeErro(intErro));  
      //}
      //else
      //{
      //  JOptionPane.showMessageDialog(null,"Erro na gera��o do Relat�rio");
      //}
    }
    return intErro;

  } //Fim gerarRelatorio
  //-------------------------------------------------------------------  
  //=================================================
  //====================== Alt + Tecla ==============
  //  groupCriterio
  //                                H
  public class PeloCodigoDoHistorico extends AbstractAction 
  {
    public PeloCodigoDoHistorico() 
    {
      putValue(NAME, "Pelo Codigo do Historico");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_H));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+H");
    }
  }
  //------------------------------------------------------
  //                                 A
  public class EmOrdemAlfabetica extends AbstractAction 
  {
    public EmOrdemAlfabetica() 
    {
      putValue(NAME, "Em Ordem Alfabetica");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_A));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+A");
    }
  }
  //------------------------------------------------------
  //======================================================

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