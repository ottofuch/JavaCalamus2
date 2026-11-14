package javacalamusteste;

// EncerramentoDoExercicioGui 18-02-2005 Dialog

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;


//.........................
import java.util.*;
import java.io.*;
import java.text.*;
import java.util.Date;
import java.sql.*;

import javax.swing.event.*;
import javax.swing.table.*;
//.........................

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0




 */

public class EncerramentoDoExercicioGui extends JDialog //JFrame 
{
  LancamauxTableData     m_dataLancAux = new LancamauxTableData();
  protected JTable m_table;
  protected JLabel m_title;

  String strConsultaSQL = "";
  int    intPosicao     = 0;

  JPanel contentPane;
  JPanel jpnlEncerramentoDoExercicio = new JPanel();
  Border border1;
  JPanel jPanel2 = new JPanel();
  Border border2;
  JScrollPane jScrollPane1 = new JScrollPane();
  Border border3;
  JButton jbtnPlanodeContas = new JButton();

  //JProgressBar jProgressBar1 = new JProgressBar();
  JLabel jlblTextoContaDeEncerramento = new JLabel();

  JButton jbtnVoltar = new JButton();
  JPanel jPanel3 = new JPanel();
  Border border4;

  JScrollPane jScrollPane2LancAux = new JScrollPane();

  JLabel jlblTabelaAuxiliarDeLancamentos = new JLabel();
  JLabel jlblContaDeEncerramento = new JLabel();
  JLabel jlblCodigoReduzido = new JLabel();
  JTextField jtxfCodRedEncerramento = new JTextField();
  JButton jbtnConfirmarConta = new JButton();
  JButton jbtnExecutarEncerramento = new JButton();
  JButton jbtnGravarLancamentos = new JButton();
  JLabel jlblSaldoDeDebitos = new JLabel();
  JLabel jlblECreditos = new JLabel();
  JTextField jtxfSaldoDeDebitoseCreditos = new JTextField();
  JLabel jlblSaldoDaContaDe = new JLabel();
  JLabel jlblEncerramento = new JLabel();
  JTextField jtxfSaldoDaContaDeEncerramento = new JTextField();
  JButton jbtnInicio = new JButton();
  JButton jbtnAnterior = new JButton();
  JButton jbtnSeguinte = new JButton();
  JButton jbtnFim = new JButton();
  Border border5;


  int intStatus = 0; //0 = inativo; 1 = confirmou conta; 2 = Executou encerramento.
  String strContaValida = "N";
  String strCodLongEnc  = "";
  String strNomeContEnc = "";

  //String strContaEncerram    = "";
  //String strCodigoClassif    = "";
  //String strCodigoReduzido   = "";


  Connection conn = null;
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy; 

  //============================================
  public EncerramentoDoExercicioGui(Frame f, String title, String message) 
  {
    super(f, title, true);
    strMensagem = message;
    executarEncerramentoDoExercicioGui(conn);
  }
  //--------------------------------------------
  public EncerramentoDoExercicioGui(Frame f, String title, String message ,Connection con) 
  {
    super(f, title, true);
    strMensagem = message;
    conn = con;
    executarEncerramentoDoExercicioGui(conn);
  }
  //--------------------------------------------
  //EncerramentoDoExercicioGui(FerramentasGui.this,"Encerramento do Exercicio","Versao JDialog",conn);
  //-------------------------------------------
  public EncerramentoDoExercicioGui(JDialog f, String title, String message ,Connection con) 
  {
    super(f, title, true);
    strMensagem = message;
    conn = con;
    executarEncerramentoDoExercicioGui(conn);
  }
  //-====================== executarEncerramentoDoExercicioGui com con ==============
  public EncerramentoDoExercicioGui(JDialog f, String title, String message ) 
  {
    super(f, title, true);
    strMensagem = message;
    executarEncerramentoDoExercicioGui(conn);
  }
  //--------------------------------------------
  public void executarEncerramentoDoExercicioGui(Connection con) 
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
      jtxfCodRedEncerramento.requestFocus();
      //conn = con;
      //if(conn == null)
      // {
      //   //...............................................................
      //   try 
      //   {
      //      ConectarFirebird fireBird  = new ConectarFirebird();
      //      conn = fireBird.abrirBD();
      //      if(conn == null)
      //      {
      //        System.out.println("1. MostrarHistoricosGui retrieveDataPCLTD conec igual null");
      //      }
      //      else
      //      {
      //        System.out.println("2. MostrarHistoricosGui retrieveDataPCLTD conec NOT igual null");
      //      }
      //      new UPlanoContas(conn);      
      //   }
      //   catch(Exception ex) 
      //   {
      //     ex.printStackTrace();
      //   }
      // } 
      // else
      // {
      //   System.out.println("3. MostrarHistoricosGui conn diferente de null");
      // }  //fim if..else
      //......................................

      //Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
      //Set newForwardKeys = new HashSet(forwardKeys);
      //newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
      //setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
      //this.setFocusTraversalPolicy(newPolicy);

    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  } //Fim executarEncerramentoDoExercicioGui com con
  //================================================================
  //=============== executarEncerramentoDoExercicioGui sem con ==================
  public void executarEncerramentoDoExercicioGui() 
  {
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
      jbInit();
      jtxfCodRedEncerramento.requestFocus();
      //......................................

      //Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
      //Set newForwardKeys = new HashSet(forwardKeys);
      //newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
      //setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
      //this.setFocusTraversalPolicy(newPolicy);

    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  } //Fim executarEncerramentoDoExercicioGui com con
  //=======================================================
  //=======================================================
  //------------------------------------------------------------
  private void jbInit() throws Exception
  {
    contentPane = (JPanel) this.getContentPane();
    border1 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Encerramento do Exercicio F12 ",0,0,new java.awt.Font("Dialog", 0, 11));
    border2 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Totais de Controle ",0,0,new java.awt.Font("Dialog", 0, 11));

//    titledBorder1 = new TitledBorder(border1, " Imprimir com Movimento Zero? ",0,0,new java.awt.Font("Dialog", 0, 11)); 


    border3 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border4 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border5 = new EtchedBorder(EtchedBorder.RAISED,Color.white,new Color(148, 145, 140));
    contentPane.setLayout(null);

    this.setSize(new Dimension(717, 424));
    this.setTitle("Encerramento do Exercicio 18-02-2005 Dialog");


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


    jpnlEncerramentoDoExercicio.setBorder(border1);
    jpnlEncerramentoDoExercicio.setBounds(new Rectangle(21, 13, 194, 237));
    jpnlEncerramentoDoExercicio.setLayout(null);
    jPanel2.setBorder(border2);
    jPanel2.setBounds(new Rectangle(228, 13, 216, 156));
    jPanel2.setLayout(null);
    jScrollPane1.setBorder(border3);
    jScrollPane1.setBounds(new Rectangle(454, 47, 236, 119));

    jbtnPlanodeContas.setBounds(new Rectangle(495, 14, 161, 25));
    jbtnPlanodeContas.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnPlanodeContas.setMargin(new Insets(2, 1, 2, 1));
    jbtnPlanodeContas.setText("Plano de Contas F2");
    jbtnPlanodeContas.setFocusable(false);

    //jProgressBar1.setBorder(border5);
    //jProgressBar1.setBounds(new Rectangle(230, 181, 457, 24));
    //jProgressBar1.setFocusable(false);

    jlblTextoContaDeEncerramento.setBorder(border5);
    jlblTextoContaDeEncerramento.setBounds(new Rectangle(230, 181, 457, 24));
    jlblTextoContaDeEncerramento.setFocusable(false);
    jlblTextoContaDeEncerramento.setText("");   //conta de encerramento");

    jbtnVoltar.setBounds(new Rectangle(286, 223, 86, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);
 
    jPanel3.setBorder(border4);
    jPanel3.setBounds(new Rectangle(428, 225, 259, 40));
    jPanel3.setLayout(null);
    jScrollPane2LancAux.setBounds(new Rectangle(21, 269, 666, 97));

    jlblTabelaAuxiliarDeLancamentos.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblTabelaAuxiliarDeLancamentos.setText("Tabela Auxiliar de Lancamentos");
    jlblTabelaAuxiliarDeLancamentos.setBounds(new Rectangle(22, 253, 230, 15));

    jlblContaDeEncerramento.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblContaDeEncerramento.setHorizontalAlignment(SwingConstants.CENTER);
    jlblContaDeEncerramento.setText("Conta de Encerramento");
    jlblContaDeEncerramento.setBounds(new Rectangle(19, 20, 147, 15));

    jlblCodigoReduzido.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblCodigoReduzido.setHorizontalAlignment(SwingConstants.CENTER);
    jlblCodigoReduzido.setText("Codigo Reduzido");
    jlblCodigoReduzido.setBounds(new Rectangle(25, 36, 134, 15));

    jtxfCodRedEncerramento.setText("");
    jtxfCodRedEncerramento.setBounds(new Rectangle(47, 60, 78, 25));

    jbtnConfirmarConta.setBounds(new Rectangle(15, 108, 161, 25));
    jbtnConfirmarConta.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnConfirmarConta.setMargin(new Insets(2, 1, 2, 1));
    jbtnConfirmarConta.setText("Confirmar Conta F6");
    jbtnConfirmarConta.setFocusable(false);

    jbtnExecutarEncerramento.setBounds(new Rectangle(15, 144, 162, 25));
    jbtnExecutarEncerramento.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnExecutarEncerramento.setMargin(new Insets(2, 1, 2, 1));
    jbtnExecutarEncerramento.setText("Executar Encerramento F7");
    jbtnExecutarEncerramento.setFocusable(false);

    jbtnGravarLancamentos.setBounds(new Rectangle(14, 183, 163, 25));
    jbtnGravarLancamentos.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnGravarLancamentos.setMargin(new Insets(2, 1, 2, 1));
    jbtnGravarLancamentos.setText("Gravar Lancamentos F8");
    jbtnGravarLancamentos.setFocusable(false);

    jlblSaldoDeDebitos.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblSaldoDeDebitos.setText("Saldo de Debitos");
    jlblSaldoDeDebitos.setBounds(new Rectangle(24, 16, 162, 15));
    jlblECreditos.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblECreditos.setText("e Creditos");
    jlblECreditos.setBounds(new Rectangle(26, 29, 111, 15));

    jtxfSaldoDeDebitoseCreditos.setText("00.000.000.000,00");
    jtxfSaldoDeDebitoseCreditos.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfSaldoDeDebitoseCreditos.setBounds(new Rectangle(26, 46, 160, 21));
    jtxfSaldoDeDebitoseCreditos.setFocusable(false);

    jlblSaldoDaContaDe.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblSaldoDaContaDe.setHorizontalAlignment(SwingConstants.LEADING);
    jlblSaldoDaContaDe.setText("Saldo da Conta de");
    jlblSaldoDaContaDe.setBounds(new Rectangle(26, 76, 126, 15));
    jlblEncerramento.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblEncerramento.setText("Encerramento");
    jlblEncerramento.setBounds(new Rectangle(26, 91, 128, 15));

    jtxfSaldoDaContaDeEncerramento.setText("00.000.000.000,00");
    jtxfSaldoDaContaDeEncerramento.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfSaldoDaContaDeEncerramento.setBounds(new Rectangle(26, 111, 159, 21));
    jtxfSaldoDaContaDeEncerramento.setFocusable(false);

    jbtnInicio.setBounds(new Rectangle(16, 7, 49, 25));
    jbtnInicio.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnInicio.setMargin(new Insets(2, 1, 2, 1));
    jbtnInicio.setText("<<");
    jbtnInicio.setFocusable(false);

    jbtnAnterior.setBounds(new Rectangle(76, 7, 49, 25));
    jbtnAnterior.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAnterior.setMargin(new Insets(2, 1, 2, 1));
    jbtnAnterior.setText("<");
    jbtnAnterior.setFocusable(false);

    jbtnSeguinte.setBounds(new Rectangle(136, 7, 48, 25));
    jbtnSeguinte.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnSeguinte.setMargin(new Insets(2, 1, 2, 1));
    jbtnSeguinte.setText(">");
    jbtnSeguinte.setFocusable(false);

    jbtnFim.setBounds(new Rectangle(197, 7, 46, 25));
    jbtnFim.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnFim.setMargin(new Insets(2, 1, 2, 1));
    jbtnFim.setText(">>");
    jbtnFim.setFocusable(false);

    contentPane.add(jpnlEncerramentoDoExercicio, null);
    jpnlEncerramentoDoExercicio.add(jbtnConfirmarConta, null);
    jpnlEncerramentoDoExercicio.add(jbtnExecutarEncerramento, null);
    jpnlEncerramentoDoExercicio.add(jbtnGravarLancamentos, null);
    jpnlEncerramentoDoExercicio.add(jlblContaDeEncerramento, null);
    jpnlEncerramentoDoExercicio.add(jlblCodigoReduzido, null);
    jpnlEncerramentoDoExercicio.add(jtxfCodRedEncerramento, null);
    jPanel2.add(jtxfSaldoDeDebitoseCreditos, null);
    jPanel2.add(jtxfSaldoDaContaDeEncerramento, null);
    jPanel2.add(jlblSaldoDeDebitos, null);
    jPanel2.add(jlblECreditos, null);
    jPanel2.add(jlblEncerramento, null);
    jPanel2.add(jlblSaldoDaContaDe, null);
    contentPane.add(jbtnPlanodeContas, null);

    contentPane.add(jScrollPane1, null);
jScrollPane1.setVisible(false);
    contentPane.add(jPanel3, null);
    contentPane.add(jPanel2, null);
    jPanel3.add(jbtnInicio, null);
    jPanel3.add(jbtnAnterior, null);
    jPanel3.add(jbtnSeguinte, null);
    jPanel3.add(jbtnFim, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jlblTabelaAuxiliarDeLancamentos, null);
    contentPane.add(jScrollPane2LancAux, null);
    //contentPane.add(jProgressBar1, null);
    contentPane.add(jlblTextoContaDeEncerramento,null);

    //.......................................
    //=======================================================
    m_dataLancAux = new LancamauxTableData();

    //-----------------------------------------------
    strConsultaSQL = "SELECT * from lancamaux order by clave";
//    setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
    try  //01110
    {          
      m_dataLancAux.retrieveDataPCLTD(strConsultaSQL,conn);
    }
    catch(Exception ex)
    {
      JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this, "Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    //-----------------------------------------------

    
    m_title = new JLabel(m_dataLancAux.getTitle(), new ImageIcon("money.gif"), SwingConstants.CENTER);
    m_title.setFont(new Font("Helvetica", Font.PLAIN, 24));
    getContentPane().add(m_title, BorderLayout.NORTH);

    m_table = new JTable();
    m_table.setAutoCreateColumnsFromModel(true); //false); //

    //-----------------
    m_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
    m_table.setColumnSelectionAllowed(true);
  m_table.setFocusable(false);
    //-----------------------

    m_table.setModel(m_dataLancAux);

    JTableHeader header = m_table.getTableHeader();
    header.setUpdateTableInRealTime(false);

    //.................................
                
    //setJMenuBar(createMenuBar());
    //.................................
    //jScrollPane2LancAux 
    //JScrollPane ps = new JScrollPane();
    jScrollPane2LancAux .getViewport().setBackground(m_table.getBackground());
    jScrollPane2LancAux .getViewport().add(m_table);
 
    //getContentPane().add(ps, BorderLayout.CENTER);

    //=======================================================
//============================================================


    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar();
        //dispose();  //System.exit(0);
      }
    });
    //.......................................
    jbtnPlanodeContas.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {
        planodeContas(); 
        //new PlanoDeContasGui(conn);
      }
    });
    //.......................................
    jbtnConfirmarConta.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {
         confirmarConta();   
      }
    });
    //.......................................
    jbtnExecutarEncerramento.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {
         executarEncerramento(); 
      }
    });
    //.......................................
    jbtnGravarLancamentos.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {
         gravarLancamentos();   
      }
    });
    //.......................................
    jbtnInicio.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {
         inicio();   
      }
    });
    //.......................................
    jbtnAnterior.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {
         anterior();   
      }
    });
    //.......................................
    jbtnSeguinte.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {
         seguinte();        
      }
    });
    //.......................................
    jbtnFim.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {
         fim();   
      }
    });
    //.......................................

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
  //EncerramentoDoExercicioGui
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
          EncerramentoDoExercicioGui d = new EncerramentoDoExercicioGui(f, "Encerramento Do Exercicio",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);

    //.........................................


      //EncerramentoDoExercicioGui frame = new EncerramentoDoExercicioGui();
      //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      //frame.setVisible(true);
  }

  //============================================================================

  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 
       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         //...............................................
         if (

              aComponent.equals(jtxfSaldoDeDebitoseCreditos)    ||
              aComponent.equals(jtxfSaldoDaContaDeEncerramento) ||
              aComponent.equals(jtxfCodRedEncerramento)         ||
              aComponent.equals(jlblTextoContaDeEncerramento)        || //jProgressBar1)                  ||
              aComponent.equals(jScrollPane1)                   ||
              aComponent.equals(jScrollPane2LancAux)                   ||
              aComponent.equals(jbtnPlanodeContas)              || // F2
              aComponent.equals(jbtnVoltar)                     || // F4
              aComponent.equals(jbtnConfirmarConta)             || // F6
              aComponent.equals(jbtnExecutarEncerramento)       || // F7
              aComponent.equals(jbtnGravarLancamentos)          || // F8
              aComponent.equals(jbtnInicio)                     || // Home
              aComponent.equals(jbtnAnterior)                   || // Page Down
              aComponent.equals(jbtnSeguinte)                   || // Page Up
              aComponent.equals(jbtnFim)                           // End
           )
         { 
            return EncerramentoDoExercicioGui.this;
         } 
         //...............................................
         return EncerramentoDoExercicioGui.this;
      } 

//  jtxfSaldoDeDebitoseCreditos
//  jtxfSaldoDaContaDeEncerramento
//  jtxfCodRedEncerramento
//  jProgressBar1
//  jScrollPane1
//  jScrollPane2LancAux
//  jbtnPlanodeContas         F2
//  jbtnVoltar                F4
//  jbtnConfirmarConta        F6
//  jbtnExecutarEncerramento  F7
//  jbtnGravarLancamentos     F8
//  jbtnInicio                Home
//  jbtnAnterior              Page Down
//  jbtnSeguinte              Page Up
//  jbtnFim                   End


     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
         //...............................................

         if (
              aComponent.equals(jtxfSaldoDeDebitoseCreditos)    ||
              aComponent.equals(jtxfSaldoDaContaDeEncerramento) ||
              aComponent.equals(jtxfCodRedEncerramento)         ||
              aComponent.equals(jlblTextoContaDeEncerramento)        || //jProgressBar1)                  ||
              aComponent.equals(jScrollPane1)                   ||
              aComponent.equals(jScrollPane2LancAux)                   ||
              aComponent.equals(jbtnPlanodeContas)              || // F2
              aComponent.equals(jbtnVoltar)                     || // F4
              aComponent.equals(jbtnConfirmarConta)             || // F6
              aComponent.equals(jbtnExecutarEncerramento)       || // F7
              aComponent.equals(jbtnGravarLancamentos)          || // F8
              aComponent.equals(jbtnInicio)                     || // Home
              aComponent.equals(jbtnAnterior)                   || // Page Down
              aComponent.equals(jbtnSeguinte)                   || // Page Up
              aComponent.equals(jbtnFim)                           // End
           )
         { 
            return EncerramentoDoExercicioGui.this;
         } 
         //...............................................
         return EncerramentoDoExercicioGui.this;
     }
     public Component getDefaultComponent(Container focusCycleRoot) 
     {
        return EncerramentoDoExercicioGui.this;
     } 
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return EncerramentoDoExercicioGui.this;
     }
     public Component getFirstComponent(Container focusCycleRoot) 
     { 
       return EncerramentoDoExercicioGui.this; 
     }
   }


  //=================================================

  //-----------------------------------------------

  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if(   
              keyCode == KeyEvent.VK_F2)        {planodeContas()         ; }    
      else if(keyCode == KeyEvent.VK_F4)        {voltar()                ; }
      else if(keyCode == KeyEvent.VK_F6)        {confirmarConta()        ; }
      else if(keyCode == KeyEvent.VK_F7)        {executarEncerramento()  ; }
      else if(keyCode == KeyEvent.VK_F8)        {gravarLancamentos()     ; }
      else if(keyCode == KeyEvent.VK_F12)       {focoCodRedEncerramento();}
      else if(keyCode == KeyEvent.VK_PAGE_UP)   {seguinte()              ; }
      else if(keyCode == KeyEvent.VK_PAGE_DOWN) {anterior()              ; }
      else if(keyCode == KeyEvent.VK_HOME)      {inicio()                ; }
      else if(keyCode == KeyEvent.VK_END)       {fim()                   ; }

    }
    public void keyReleased(KeyEvent event)
    {
    }

    public void keyTyped(KeyEvent event)
    {
    }

  } //Fim class KeyHandler


//  ..jbtnPlanodeContas         F2
//  ..jbtnVoltar                F4
//  ..jbtnConfirmarConta        F6
//  ..jbtnExecutarEncerramento  F7
//  .jbtnGravarLancamentos     F8
//  jbtnInicio                Home
//  jbtnAnterior              Page Down
//  jbtnSeguinte              Page Up
//  jbtnFim                   End


  //-------------------------------------------------------------------
  //  jbtnOrdemNumerica         F2
  public void planodeContas()
  {
    //JOptionPane.showMessageDialog(null, "Apertou F2");
//    new PlanoDeContasGui(conn);
      new PlanoDeContasGui(EncerramentoDoExercicioGui.this, "Plano D eContas", "Versao JDialog");      ////, conn);  , conn);  
  }
  //----------------------------------------------------------------
  //  jbtnVoltar                F4
  public void voltar()
  {
     dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //           F6
  public void confirmarConta()
  {
    String strContaEncerram    = "";
    String strCodigoClassif    = "";
    String strCodigoReduzido   = "";
    String strErro             = "";
    String strNomeDaConta      = "";
    int    intCodigo           = 0;
    int    intErro             = 0;
    int    intQuantRegistrosPC = 0;
    UPlanoContas planodecontas = new UPlanoContas();
    UCalamGeral  calamgeral    = new UCalamGeral();
    jlblTextoContaDeEncerramento.setText("");
    
    strCodigoReduzido = jtxfCodRedEncerramento.getText();
    strCodigoReduzido = strCodigoReduzido.trim();

    if(strCodigoReduzido.equals(""))
    {
      JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this, "Digite o C�digo Reduzido\nda Conta de Encerramento" , "Error", JOptionPane.ERROR_MESSAGE);
      return;
    }
    if(calamgeral.verSeStringSoTemNumeros(jtxfCodRedEncerramento.getText())== true)
    {
    }
    else
    {
      JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
      return;
    }
    intCodigo = Integer.parseInt(strCodigoReduzido);
    if(intCodigo < 1)
    {
      JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
      return;
    }
    //----------------------------------------------
 

    //if intQuantRegistrosPC < 1 then
    intErro = planodecontas.verSeTabelaPlanoContasVazio(conn); 
    if(intErro > 0)
    {
      //'206 A tabela PlanoDeContas est� vazia'
      JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this, calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);
      return;
    }

    //if PlanoContas.LocalizarCodigoReduzido(Trim(edtCodigoReduzido.Text)) = false then
    intErro = planodecontas.verificarSeCodigoReduzidoExiste(conn, intCodigo);
    if(intErro > 0)
    {
      //'200 Codigo Reduzido N�O encontrado''
      JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this, calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);
      return;
    }

    //strCodigoClassif := Trim(PlanoContas.ObterCodigoContabilApartirDoCodigoReduzido(Trim(edtCodigoReduzido.Text)) );
    strCodigoClassif = planodecontas.obterCodigoContabil(conn, intCodigo);
    strCodigoClassif = strCodigoClassif.trim();
 
    if(strCodigoClassif.substring(0,1).equals("1") ||
       strCodigoClassif.substring(0,1).equals("2") ||
       strCodigoClassif.substring(0,1).equals("3") ||
       strCodigoClassif.substring(0,1).equals("4") )
    {  
      JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this, "A conta transitoria de encerramento n�o\npode pertencer aos grupos de 1 a 4 - Conta selecionada: " + strCodigoClassif, "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    strNomeDaConta = planodecontas.obterNomeDaConta(conn, intCodigo);
    //jlblTextoContaDeEncerramento

    //strNomeDaConta := Trim(PlanoContas.ObterNomeDaContaDoCodigoReduzido(Trim(edtCodigoReduzido.Text)) );
 
    strNomeDaConta = strNomeDaConta.trim();
              
    //if Copy(strNomeDaConta,1,1) = '-' then  
   if( strNomeDaConta.substring(0,1).equals("-") )
    {
      strErro = strNomeDaConta.substring(1,4);  //Copy(strNomeDaConta,2,3);
      intErro = 0;
      intErro = calamgeral.conferirNumeroInteiro(strErro); //ConferirNumeroInteiro(strErro);
      if(intErro > 0)
      {
         //('Erro 317: Apenas numeros de 0 a 9 '
        JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this, "Bug - o c�digo de erro tinha que ser num�rico " + strCodigoClassif, "Erro", JOptionPane.ERROR_MESSAGE);
        return;
      }
      else
      {
        JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this,calamgeral.textoDeErro(Integer.parseInt(strErro)) , "Erro", JOptionPane.ERROR_MESSAGE);
        return;
      }
    }

    strContaValida = "S";
    jlblTextoContaDeEncerramento.setText(" " + strCodigoClassif + " - " + strNomeDaConta);

    strCodLongEnc  = strCodigoClassif;
    strNomeContEnc = strNomeDaConta;

    intStatus = 1; // 0=Inativo 1=ConfirmarContaOK 2=ExecutarEncerramentoOK

    //JOptionPane.showMessageDialog(null,"strContaValida em F6: " + strContaValida);

    //===================================================
  }

  //----------------------------------------------------------------
  //           F7
  public void executarEncerramento()
  {
    //JOptionPane.showMessageDialog(null, "Apertou F7");
    UPlanoContas planodecontas = new UPlanoContas();
    UCalamGeral  calamgeral    = new UCalamGeral();
    ULancamAux   lancamaux     = new ULancamAux();

    String strLinhasSql      = "";
    int    intQuantRegistros = 0;
    String strSaldoAntes     = "";
    String strCodigoReduzido = "";
    double curSaldoAntes     = 0;
    int    intErro           = 0;
    int    intCodigo         = 0;
    double curSomaDebitoContaEncerramento  = 0;
    double curSomaCreditoContaEncerramento = 0;
    double curSaldoContaEncerramento       = 0;

    //JOptionPane.showMessageDialog(null,"strContaValida em F7: " + strContaValida);
    //if(strCodigoReduzido.equals(""))
    //{
    //  JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this, "Digite e Confirme antes o C�digo Reduzido\nda Conta de Encerramento" , "Error", JOptionPane.ERROR_MESSAGE);
    //  return;
    //}
    if(intStatus != 1)  // 0=Inativo 1=ConfirmarContaOK 2=ExecutarEncerramentoOK
    {
      JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this,"Digite e Confirme primeiro a Conta Transitoria de Encerramento", "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    if(strContaValida.equals("S") == false)
    {
      JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this,"Escolher primeiro a Conta Transitoria de Encerramento", "Erro", JOptionPane.ERROR_MESSAGE);
      intStatus = 0; // 0=Inativo 1=ConfirmarContaOK 2=ExecutarEncerramentoOK
      return;
    }

    strCodigoReduzido = jtxfCodRedEncerramento.getText();
    strCodigoReduzido = strCodigoReduzido.trim();

    if(calamgeral.verSeStringSoTemNumeros(jtxfCodRedEncerramento.getText())== true)
    {
    }
    else
    {
      JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
      return;
    }
    intCodigo = Integer.parseInt(strCodigoReduzido);
    if(intCodigo < 1)
    {
      JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
      return;
    }
    //----------------------------------------------
    //if intQuantRegistrosPC < 1 then
    intErro = planodecontas.verSeTabelaPlanoContasVazio(conn); 
    if(intErro > 0)
    {
      //'206 A tabela PlanoDeContas est� vazia'
      JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this, calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);
      return;
    }
    //----------------------------------------------
    //if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
    //         "Deseja mesmo fazer o ENCERRAMENTO ?",
    //          "Decis�o", //null, //BOX_TITLE,
    //          JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
    //{
    //   intStatus = 0; // 0=Inativo 1=ConfirmarContaOK 2=ExecutarEncerramentoOK
    //   return;
    //}
    //-------------------------------------------------------
    NumberFormat nf = NumberFormat.getInstance();

    double dblSomaFinalDebito  = 0;
    double dblSomaFinalCredito = 0;

    //"230 Apenas os campos saldinicdeb, saldiniccred, movdeb, movcred, saldfindeb e saldfincred\ndo Plano de Contas podem ser somados"  
    dblSomaFinalDebito = planodecontas.apurarSaldoFinalTotalContasAnaliticas(conn, "saldfindeb", "34");
    if(dblSomaFinalDebito < 0)
    {
      dblSomaFinalDebito = dblSomaFinalDebito * -1;
      //"230 Apenas os campos saldinicdeb, saldiniccred, movdeb, movcred, saldfindeb e saldfincred\ndo Plano de Contas podem ser somados"  
      intErro = (int)dblSomaFinalDebito;
      JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this,calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
      return; 
    }
    //"230 Apenas os campos saldinicdeb, saldiniccred, movdeb, movcred, saldfindeb e saldfincred\ndo Plano de Contas podem ser somados"  
    dblSomaFinalCredito = planodecontas.apurarSaldoFinalTotalContasAnaliticas(conn, "saldfincred", "34");
    if(dblSomaFinalDebito < 0)
    {
      dblSomaFinalCredito = dblSomaFinalCredito * -1;
      //"230 Apenas os campos saldinicdeb, saldiniccred, movdeb, movcred, saldfindeb e saldfincred\ndo Plano de Contas podem ser somados"  
      intErro = (int)dblSomaFinalCredito;
      JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this,calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
      return; 
    }

    jtxfSaldoDeDebitoseCreditos.setText(nf.format(dblSomaFinalDebito - dblSomaFinalCredito)); // - dblSomaCreditoIni));

    ULancamAux ulancamaux = new ULancamAux();

    intErro = lancamaux.esvaziarTabelaAuxiliar(); //conn);
    if(intErro > 0)
    {
       JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this,calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
       intStatus = 0; // 0=Inativo 1=ConfirmarContaOK 2=ExecutarEncerramentoOK
       return;
    }

    intErro = 0;
    setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

    intErro = lancamaux.gerarLancamentosDeEncerramentoLancAux(conn,
                        strCodigoReduzido,
                        strCodLongEnc,
                        strNomeContEnc);
    if (intErro > 0)
    {
      JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this,calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
      intStatus = 0; // 0=Inativo 1=ConfirmarContaOK 2=ExecutarEncerramentoOK
      setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
      return;
    }


    //intErro = 0;
    //------------ Apurar Total da Conta de Encerramento -----------------
    double dblSomaDebitosLancAux  = 0;
    double dblSomaCreditosLancAux = 0;

    dblSomaDebitosLancAux  = lancamaux.somarColunaTabelaLancamentos(conn, "select sum(valordebito) from lancamaux where (debitolongo like('5%'))");     
    dblSomaCreditosLancAux = lancamaux.somarColunaTabelaLancamentos(conn, "select sum(valorcredito) from lancamaux where (creditolongo like('5%'))");     

    jtxfSaldoDaContaDeEncerramento.setText(nf.format(dblSomaDebitosLancAux - dblSomaCreditosLancAux)); // - dblSomaCreditoIni));
    //--------------------------------------------------------------------
    setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
    intStatus = 2;

  }  //Fim F7

  //----------------------------------------------------------------
  //        F8
  public void gravarLancamentos()
  {
    //JOptionPane.showMessageDialog(null, "Apertou F8");
    ULancamentos lancamentos = new ULancamentos();
    ULancamAux   lancamaux   = new ULancamAux();

    if(intStatus != 2)  // 0=Inativo 1=ConfirmarContaOK 2=ExecutarEncerramentoOK
    {
      JOptionPane.showMessageDialog(EncerramentoDoExercicioGui.this,"Execute primeiro o Encerramento F7", "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    //----------------------------------------------
    if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
             "Deseja mesmo gravar os LAN�AMENTOS?",
              "Decis�o de Gravar", //null, //BOX_TITLE,
              JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
    {
       intStatus = 0; // 0=Inativo 1=ConfirmarContaOK 2=ExecutarEncerramentoOK
       return;
    }
    //-------------------------------------------------------
    //..........................................................
    long lngNovaClave = 0;
    // verificar se a tabela Lancamentos est� vazia
    long lngContagemDeRegistros = 0;
    lngContagemDeRegistros = lancamentos.contarLinhasTabelaLancamentos(conn); 
    if(lngContagemDeRegistros > 0)
    {
    }
    else
    {
      JOptionPane.showMessageDialog(null,"A tabela Lancamentos est� vazia", "Erro"  , JOptionPane.ERROR_MESSAGE);
      return;
    } 
    //.................. verificar se LancamAux est� balanceado .......
    NumberFormat nf = NumberFormat.getInstance();

    double dblSomaDebitosAux  = 0;
    double dblSomaCreditosAux = 0;

    dblSomaDebitosAux  = lancamaux.somarColunaTabelaLancamentos(conn, "select sum(valordebito) as debito from lancamaux");
    dblSomaCreditosAux = lancamaux.somarColunaTabelaLancamentos(conn, "select sum(valorcredito) as credito from lancamaux"); 

    if(dblSomaDebitosAux > dblSomaCreditosAux ||
       dblSomaDebitosAux < dblSomaCreditosAux)
    {
      //nf.format(dblSomaDebitosAux - dblSomaCreditosAux)
      JOptionPane.showMessageDialog(null,"A tabela LancamAux est� desbakabceada e n�o pode ser gravada\nSoma D�bitos: " + nf.format(dblSomaDebitosAux) + "\nSoma Credito: " + nf.format(dblSomaCreditosAux) + "\nDiferenca: " + nf.format(dblSomaDebitosAux - dblSomaCreditosAux), "Erro"  , JOptionPane.ERROR_MESSAGE);
      return;
    }
    //..................................................................
    lngNovaClave = lancamentos.obterClaveMaximaDaTabelaLancamentos(conn) + 1; 
    //.................................
    lancamentos.importarTodaTabelaLancamAuxParaTabelaLancamentos(conn, lngNovaClave);
    //..........................................................
    intStatus = 0;
  }
  //-------------------------------------------------------------
  //               F12
  public void focoCodRedEncerramento()
  {
     //JOptionPane.showMessageDialog(null, "Apertou F12");     
     jtxfCodRedEncerramento.requestFocus();
  }
  //----------------------------------------------------------
  //  jbtnInicio              Home
  public void inicio()
  {
     //JOptionPane.showMessageDialog(null, "Apertou Home");     
            intPosicao = 0;
            m_dataLancAux.getPosicaoAt(intPosicao);
            //JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            m_table.changeSelection(intPosicao , 0, false, false);

  }
  //----------------------------------------------------------
  //  jbtnSeguinte            Page Up
  public void seguinte()
  {
     //JOptionPane.showMessageDialog(null, "Apertou Page Up");
             intPosicao = intPosicao + 1;
             if(intPosicao >= m_dataLancAux.getRowCount() ) {intPosicao = m_dataLancAux.getRowCount() - 1;}
             m_dataLancAux.getPosicaoAt(intPosicao);
             //JButton button = (JButton)evt.getSource();
             int index = intPosicao; 
             m_table.changeSelection(intPosicao , // int�rowIndex, 
                                   0,             // int�columnIndex,
                                   false,         // boolean�toggle,
                                   false);        // boolean�extend)
  }
  //-----------------------------------------------------------
  //  jbtnAnterior            Page Down
  public void anterior()
  {
     //JOptionPane.showMessageDialog(null, "Apertou Page Down");
            intPosicao = intPosicao - 1;
            if(intPosicao < 0) {intPosicao = 0;}
            m_dataLancAux.getPosicaoAt(intPosicao);
            //JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            m_table.changeSelection(intPosicao , 0, false, false);
  }
  //-----------------------------------------------------------
  //  jbtnFim                 End
  public void fim()
  {
     //JOptionPane.showMessageDialog(null, "Apertou Page End");
            intPosicao = m_dataLancAux.getRowCount() - 1;
            m_dataLancAux.getPosicaoAt(intPosicao);
            //JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            m_table.changeSelection(intPosicao , 0, false, false);
  }
  //-----------------------------------------------------------  


  //====================== Alt + Tecla ==============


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
