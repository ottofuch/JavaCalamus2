package javacalamusteste;

// ConferenciasDiversasGui 18-02-2005 Dialog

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

//////////////// incluir ///////////////////////////////////////////////////////////
// Incluir:
// Verificar se todos os dias est�o balanceados
// select datalancam, sum(valordebito) as debito, sum(valorcredito) as credito, sum(valordebito) - sum(valorcredito) as diferenca
// from lancamentos
// group by datalancam
//
// (Todos campos ser�o null se diferenca for igual a 0)
// select datalancam, sum(valordebito) as debito, sum(valorcredito) as credito, sum(valordebito) - sum(valorcredito) as diferenca
// from lancamentos
// group by datalancam
// having (sum(valordebito) - sum(valorcredito)) > 0
// ----------------------------------------------------------------------------------
// Tamb�m transferir para c� Verificar Correpondencia de Ferramentas
// (Conferencia entre C�digo Reduzido e C�digo Cont�bil)
// ----------------------------------------------------------------------------------
// Eliminar a grid, por desnecess�ria. Aproveitar o espa�o para esclarecimentos 
/////////////////////////////////////////////////////////////////////////////////////
 */

public class ConferenciasDiversasGui extends JDialog //JFrame 
{
  JPanel contentPane;
  JPanel jpnlConferir = new JPanel();
  Border border1;
  JButton jbtnConferirValorPartida = new JButton();
  JButton jbtnSomarDebitosECreditos = new JButton();
  JButton jbtnNaoPrimeiraFormula = new JButton();
  JButton jbtnConsistenciaPlanoDeContas = new JButton();

  JTextArea jtxaMensagens = new JTextArea();
  JScrollPane jscrollpps = new JScrollPane();
  String strAjuda = "";
  int intStatusAjuda     = 0;


  Border border2;
  JScrollPane jScrollPane1 = new JScrollPane();
  Border border3;
  JButton jbtnVoltar = new JButton();
  JPanel jpnlNavegar = new JPanel();
  Border border4;
  JButton jbtnInicio = new JButton();
  JButton jbtnAnterior = new JButton();
  JButton jbtnSeguinte = new JButton();
  JButton jbtnFim = new JButton();
  Border border5;
  JLabel jlblVideArquivoTexto = new JLabel();
  Border border6;

  //private Action SaiDoTexto = new SaiDoTexto();

  String strConsultaSQL = "";

  Connection conn = null;
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy; 

  //=====================================================
  public ConferenciasDiversasGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarConferenciasDiversasGui(conn);
  }
  //-------------------------------------------------------
  public ConferenciasDiversasGui(JDialog f, String title, String message,Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarConferenciasDiversasGui(conn);
  }
  //------------------------------------------------------
  public ConferenciasDiversasGui(JDialog f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarConferenciasDiversasGui(conn);
  }
  //------------------------------------------------------
  //ConferenciasDiversasGui(FerramentasGui.this,"Conferencias Diversas Gui","Versao JDialog",conn); 
  //-------------------------------------------------------
  public ConferenciasDiversasGui(Frame f, String title, String message,Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarConferenciasDiversasGui(conn);
  }
  //================ executarConferenciasDiversasGui com con ==================
  public void executarConferenciasDiversasGui(Connection con) 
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
    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  }  //Fim executarConferenciasDiversasGui com con
  //=====================================================
  //============== executarConferenciasDiversasGui sem con ==============
  public void executarConferenciasDiversasGui() 
  {
    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    newPolicy = new MyOwnFocusTraversalPolicy();
    KeyHandler listener = new KeyHandler();
    this.addKeyListener(listener);
    this.setFocusable(true);  
    try 
    {
      //JOptionPane.showMessageDialog(null, strMensagem);
      //-------------------- Acessando o Firebird -----------------------
      //-----------------------------------------------------------------
      Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
      Set newForwardKeys = new HashSet(forwardKeys);
      newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
      setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
      this.setFocusTraversalPolicy(newPolicy);
      //-------------------------------------------------
      jbInit();
    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  } //Fim executarConferenciasDiversasGui sem con
  //=====================================================

  //-------------------------------------------------------
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();
    border1 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Conferir ",0,0,new java.awt.Font("Dialog", 0, 11));

    border2 = BorderFactory.createEtchedBorder(Color.white,new Color(178, 178, 178));
    border3 = BorderFactory.createLineBorder(Color.black,1);
    border4 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border5 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border6 = BorderFactory.createLineBorder(SystemColor.controlText,1);
    contentPane.setLayout(null);

    this.setSize(new Dimension(724, 433));
    this.setTitle("Conferncias Diversas  18-02-2005 Dialog");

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


    jpnlConferir.setBackground(Color.cyan);
    jpnlConferir.setBorder(border1);
    jpnlConferir.setBounds(new Rectangle(31, 12, 428, 120));
    jpnlConferir.setLayout(null);

    jbtnConferirValorPartida.setBounds(new Rectangle(13, 31, 168, 25));
    jbtnConferirValorPartida.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnConferirValorPartida.setMargin(new Insets(2, 1, 2, 1));
    jbtnConferirValorPartida.setText("Valor Partida F2");
    jbtnConferirValorPartida.setFocusable(false);
 
    jbtnSomarDebitosECreditos.setBounds(new Rectangle(199, 28, 210, 25));
    jbtnSomarDebitosECreditos.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnSomarDebitosECreditos.setMargin(new Insets(2, 1, 2, 1));
    jbtnSomarDebitosECreditos.setText("Somar Debitos e Creditos F3");
    jbtnSomarDebitosECreditos.setFocusable(false);
 
    jbtnNaoPrimeiraFormula.setBounds(new Rectangle(14, 70, 170, 25));
    jbtnNaoPrimeiraFormula.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnNaoPrimeiraFormula.setMargin(new Insets(2, 1, 2, 1));
    jbtnNaoPrimeiraFormula.setText("Nao Primeira Formula F5");
    jbtnNaoPrimeiraFormula.setFocusable(false);
 
    jbtnConsistenciaPlanoDeContas.setBounds(new Rectangle(198, 70, 213, 25));
    jbtnConsistenciaPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnConsistenciaPlanoDeContas.setMargin(new Insets(2, 1, 2, 1));
    jbtnConsistenciaPlanoDeContas.setText("Consistencia do Plano de Contas F6");
    jbtnConsistenciaPlanoDeContas.setFocusable(false);

    jtxaMensagens.setBorder(border2);
    jtxaMensagens.setText("Mensagens");
    jtxaMensagens.setBounds(new Rectangle(31, 142, 652, 96));
    jtxaMensagens.setFocusable(false);


    strAjuda = "";
    //..........................................................
    jscrollpps.setBorder(BorderFactory.createLineBorder(Color.black));
    jscrollpps.setBounds(new Rectangle(31, 142, 652, 96));
    jscrollpps.setFocusable(false);
    //..........................................................


    jScrollPane1.setBorder(border5);
    jScrollPane1.setBounds(new Rectangle(32, 248, 653, 124));

    jbtnVoltar.setBounds(new Rectangle(545, 47, 73, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);

    jpnlNavegar.setBorder(border4);
    jpnlNavegar.setBounds(new Rectangle(477, 88, 207, 39));
    jpnlNavegar.setLayout(null);

    jbtnInicio.setBounds(new Rectangle(10, 6, 40, 25));
    jbtnInicio.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnInicio.setMargin(new Insets(2, 1, 2, 1));
    jbtnInicio.setText("<<");
    jbtnInicio.setFocusable(false);

    jbtnAnterior.setBounds(new Rectangle(56, 6, 39, 25));
    jbtnAnterior.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAnterior.setMargin(new Insets(2, 1, 2, 1));
    jbtnAnterior.setText("<");
    jbtnAnterior.setFocusable(false);

    jbtnSeguinte.setBounds(new Rectangle(104, 6, 40, 25));
    jbtnSeguinte.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnSeguinte.setMargin(new Insets(2, 1, 2, 1));
    jbtnSeguinte.setText(">");
    jbtnSeguinte.setFocusable(false);

    jbtnFim.setBounds(new Rectangle(150, 7, 39, 25));
    jbtnFim.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnFim.setMargin(new Insets(2, 1, 2, 1));
    jbtnFim.setText(">>");
    jbtnFim.setFocusable(false);

    jlblVideArquivoTexto.setBackground(Color.yellow);
    jlblVideArquivoTexto.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblVideArquivoTexto.setBorder(border6);
    jlblVideArquivoTexto.setOpaque(true);
    jlblVideArquivoTexto.setHorizontalAlignment(SwingConstants.CENTER);
    jlblVideArquivoTexto.setText("Vide arquivo Conferencia.txt");
    jlblVideArquivoTexto.setBounds(new Rectangle(476, 15, 214, 21));

    jpnlConferir.add(jbtnConferirValorPartida, null);
    jpnlConferir.add(jbtnNaoPrimeiraFormula, null);
    jpnlConferir.add(jbtnConsistenciaPlanoDeContas, null);
    jpnlConferir.add(jbtnSomarDebitosECreditos, null);

    contentPane.add(jbtnVoltar, null);
    contentPane.add(jlblVideArquivoTexto, null);
    //contentPane.add(jtxaMensagens, null);
    contentPane.add(jScrollPane1, null);
    contentPane.add(jpnlNavegar, null);
    jpnlNavegar.add(jbtnInicio, null);
    jpnlNavegar.add(jbtnFim, null);
    jpnlNavegar.add(jbtnSeguinte, null);
    jpnlNavegar.add(jbtnAnterior, null);
    contentPane.add(jpnlConferir, null);

    //...................................
    //jtxaMensagens
    contentPane.add(jscrollpps, null);
    jscrollpps.getViewport().setBackground(jtxaMensagens.getBackground());
    jscrollpps.getViewport().add(jtxaMensagens); 
    //...................................


    //.......................................
    //this.setVisible(true);
    
    //........................................
    jbtnConferirValorPartida.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         conferirValorPartida();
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
    jbtnSomarDebitosECreditos.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         somarDebitosECreditos();
      }
    });
    //........................................
    jbtnNaoPrimeiraFormula.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         naoPrimeiraFormula();
      }
    });
    //........................................
    jbtnConsistenciaPlanoDeContas.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         consistenciaPlanoDeContas(); 
      }
    });
    //........................................
    jbtnInicio.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         inicio();
      }
    });
    //........................................
    jbtnAnterior.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         anterior();
      }
    });
    //........................................
    jbtnSeguinte.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        seguinte();
      }
    });
    //........................................
    jbtnFim.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         fim();
      }
    });
    //........................................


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
  //ConferenciasDiversasGui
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
          ConferenciasDiversasGui d = new ConferenciasDiversasGui(f, "Conferencias Diversas",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);

    //.........................................

    //ConferenciasDiversasGui frame = new ConferenciasDiversasGui();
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
              aComponent.equals(jtxaMensagens)                ||
              aComponent.equals(jScrollPane1)                 ||
              aComponent.equals(jbtnConferirValorPartida)     || // F2
              aComponent.equals(jbtnSomarDebitosECreditos)    || // F3
              aComponent.equals(jbtnNaoPrimeiraFormula)       || // F5
              aComponent.equals(jbtnConsistenciaPlanoDeContas)|| // F6
              aComponent.equals(jbtnVoltar)                   || // F4
              aComponent.equals(jbtnInicio)                   || // Home
              aComponent.equals(jbtnAnterior)                 || // Page Down
              aComponent.equals(jbtnSeguinte)                 || // Page Up
              aComponent.equals(jbtnFim)                         // End
           )
         { 
            return ConferenciasDiversasGui.this;
         } 
         //...............................................
         return ConferenciasDiversasGui.this;
      } 
/*
  jtxaMensagens
  jScrollPane1
  jbtnConferirValorPartida      F2
  jbtnSomarDebitosECreditos     F3
  jbtnNaoPrimeiraFormula        F5
  jbtnConsistenciaPlanoDeContas F6
  jbtnVoltar                    F4 
  jbtnInicio                    Home
  jbtnAnterior                  Page Down 
  jbtnSeguinte                  Page Up
  jbtnFim                       End

*/
     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
         //...............................................
         if (
              aComponent.equals(jtxaMensagens)                ||
              aComponent.equals(jScrollPane1)                 ||
              aComponent.equals(jbtnConferirValorPartida)     || // F2
              aComponent.equals(jbtnSomarDebitosECreditos)    || // F3
              aComponent.equals(jbtnNaoPrimeiraFormula)       || // F5
              aComponent.equals(jbtnConsistenciaPlanoDeContas)|| // F6
              aComponent.equals(jbtnVoltar)                   || // F4
              aComponent.equals(jbtnInicio)                   || // Home
              aComponent.equals(jbtnAnterior)                 || // Page Down
              aComponent.equals(jbtnSeguinte)                 || // Page Up
              aComponent.equals(jbtnFim)                         // End
           )
         { 
            return ConferenciasDiversasGui.this;
         } 
         //...............................................
         return ConferenciasDiversasGui.this;
     }
     public Component getDefaultComponent(Container focusCycleRoot) 
     {
        return ConferenciasDiversasGui.this;
     } 
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return ConferenciasDiversasGui.this;
     }
     public Component getFirstComponent(Container focusCycleRoot) 
     { 
       return ConferenciasDiversasGui.this; 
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
              keyCode == KeyEvent.VK_F2)        {conferirValorPartida()     ; }    
      else if(keyCode == KeyEvent.VK_F3)        {somarDebitosECreditos()    ; } // F3
      else if(keyCode == KeyEvent.VK_F5)        {naoPrimeiraFormula()       ; } //  F5
      else if(keyCode == KeyEvent.VK_F6)        {consistenciaPlanoDeContas(); } // F6
      else if(keyCode == KeyEvent.VK_F4)        {voltar()                   ; }
      else if(keyCode == KeyEvent.VK_PAGE_UP)   {seguinte()                 ; }
      else if(keyCode == KeyEvent.VK_PAGE_DOWN) {anterior()                 ; }
      else if(keyCode == KeyEvent.VK_HOME)      {inicio()                   ; }
      else if(keyCode == KeyEvent.VK_END)       {fim()                      ; }
    }
    public void keyReleased(KeyEvent event)
    {
    }

    public void keyTyped(KeyEvent event)
    {
    }

  } //Fim class KeyHandler

/*
  jbtnConferirValorPartida      F2
  jbtnSomarDebitosECreditos     F3
  jbtnNaoPrimeiraFormula        F5
  jbtnConsistenciaPlanoDeContas F6
  jbtnVoltar                    F4 
  jbtnInicio                    Home
  jbtnAnterior                  Page Down 
  jbtnSeguinte                  Page Up
  jbtnFim                       End
*/

  //-------------------------------------------------------------------
  //           F2
  public void conferirValorPartida()
  {
    //JOptionPane.showMessageDialog(null, "Apertou F2");
    ULancamentos lancamentos = new ULancamentos();
    UCalamGeral  calamgeral  = new UCalamGeral();
    int intErro    = 0;
    String strErro = "";
    String  strDataDeHoje = calamgeral.obterDAtaDeHoje(".");

    String strMensagens   = "";

    setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

    strErro = lancamentos.batimentoValorPartidaContraDebOuCred(conn);
    strErro = strErro.trim();
    if(strErro.substring(0,1).equals("-"))
    {
      //------------- verificar se s� tem n�meros e o sinal negativo ---
      if(calamgeral.verSeStringSoTemNumeros(strErro.substring(1)) == false)
      {
         JOptionPane.showMessageDialog(ConferenciasDiversasGui.this, "Erro de Sistema retornou " + strErro + "\nConferir em ULancamentos.batimentoValorPartidaContraDebOuCred(conn)", "Erro", JOptionPane.ERROR_MESSAGE);      
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         return;
      } 
      else
      {
         intErro = Integer.parseInt(strErro);
         if(intErro < 0) {intErro = intErro * -1;}
         JOptionPane.showMessageDialog(ConferenciasDiversasGui.this, calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);      
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         return; 
      }
    }
    else
    {
      strMensagens   = strDataDeHoje + "\n" + "Valor Partida\n" + 
          "Mensagem: " + strErro; // + "\n"; // +

          //"Consulte o arquivo Conferencia.txt";
      if(strErro.substring(0).equals("Com Erro(s)") == true)
      {
         strMensagens = strMensagens + "\nConsulte o arquivo Conferencia.txt";
      }
    }

    jtxaMensagens.setText("");   
    jtxaMensagens.setText(strMensagens);

    setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));

  }
  //------------------------------------------------------------------
  //           F3
  public void somarDebitosECreditos()
  {

    //JOptionPane.showMessageDialog(null, "Apertou F3");
    //....................................................
         int    intErro        = 0;
         double dblSomaDebito  = 0;
         double dblSomaCredito = 0;
         String strCampo       = "";

         String strSomaDebito  = "";
         String strSomaCredito = "";
         String strSaldoFinal  = "";
         String strDataDeHoje  = "";

         ULancamentos lancamentos = new ULancamentos(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();
         strDataDeHoje = calamgeral.obterDAtaDeHoje(".");

         String strMensagens   = strDataDeHoje + "\n" + "Somar D�bitos e Cr�ditos\n" + 
                "Somas:" + "\n" +

                "D�bito      = ";

         //------------ somar debitos
         NumberFormat nf = NumberFormat.getInstance();

         strConsultaSQL = "Select sum(valordebito) from lancamentos";  
         dblSomaDebito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         strSomaDebito = nf.format(dblSomaDebito);

         strMensagens = strMensagens + strSomaDebito + "\nCr�dito     = "; 
         //------------ somar creditos
         strConsultaSQL = "Select sum(valorcredito) from lancamentos";  
         dblSomaCredito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         strSomaCredito = nf.format(dblSomaCredito);
         strMensagens = strMensagens + strSomaCredito + "\nDiferen�a = "; 

         //-----------  diferen�a entre somas
         strSaldoFinal = nf.format(dblSomaDebito - dblSomaCredito);
         strMensagens  = strMensagens + strSaldoFinal + "\n";
         //---------------------------------------
         jtxaMensagens.setText("");   
         jtxaMensagens.setText(strMensagens);
      //....................................................
/*
      FileOutputStream fout;
      int    intI                = 0; 
      String strArquivoGravacaoMensagem = "Conferencia.txt";
      String strMensagemExportar        = "";
      int intCaractereExportar          = 0;
      //---------------------- Abrir arquivo de mensagens --------------------     
      try
      {
        fout = new FileOutputStream(strArquivoGravacaoMensagem);
      }
      catch(FileNotFoundException e)
      {
        JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Erro ao abrir arquivo de saida do " + strArquivoGravacaoConsulta, "Erro", JOptionPane.ERROR_MESSAGE);  
      }
      //----------- gravar os caracteres do arquivo de mensagens ---------------------------
      try
      {
        for(int intK = 0; intK < strConstulaExportar.length(); intK++)
        {
          intCaractereExportar = strConstulaExportar.charAt(intK);
          fout.write(intCaractereExportar);
        }
      }         
      catch(IOException e)
      {
        System.out.println("Erro de Arquivo de Saida");
      }
      try
      {
        fout.close();
      }
      catch(Exception e)
      {
        System.out.println("erro ao fechar arquivo ");
      }
*/
 


  }
  //----------------------------------------------------------------
  //           F5
  public void naoPrimeiraFormula()
  {
    //JOptionPane.showMessageDialog(null, "Apertou F5");
    //....................................................
         int    intErro        = 0;
         double dblSomaDebito  = 0;
         double dblSomaCredito = 0;
         String strCampo       = "";

         String strSomaDebito  = "";
         String strSomaCredito = "";
         String strSaldoFinal  = "";
         String strDataDeHoje  = "";

         ULancamentos lancamentos = new ULancamentos(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();
         strDataDeHoje = calamgeral.obterDAtaDeHoje(".");

         String strMensagens   = strDataDeHoje + "\n" + "N�o Primeira Formula\n" +
                "Somas:" + "\n" +

                "D�bito      = ";

         //------------ somar debitos
         NumberFormat nf = NumberFormat.getInstance();

         strConsultaSQL = "Select sum(valordebito) from lancamentos  where naoprimeiraformula > 0";  
         dblSomaDebito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         strSomaDebito = nf.format(dblSomaDebito);

         strMensagens = strMensagens + strSomaDebito + "\nCr�dito     = "; 
         //------------ somar creditos
         strConsultaSQL = "Select sum(valorcredito) from lancamentos where naoprimeiraformula > 0";  
         dblSomaCredito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         strSomaCredito = nf.format(dblSomaCredito);
         strMensagens = strMensagens + strSomaCredito + "\nDiferen�a = "; 

         //-----------  diferen�a entre somas
         strSaldoFinal = nf.format(dblSomaDebito - dblSomaCredito);
         strMensagens  = strMensagens + strSaldoFinal + "\n";
         //---------------------------------------
         jtxaMensagens.setText("");   
         jtxaMensagens.setText(strMensagens);
      //....................................................


  }
  //----------------------------------------------------------------
  //           F6
  public void consistenciaPlanoDeContas()
  {
    // JOptionPane.showMessageDialog(null, "Apertou F6");
    int    intErro      = 0;
    String strErro      = "";
    String strMensagens = "";

    UCalamGeral  calamgeral    = new UCalamGeral();
    UPlanoContas planodecontas = new UPlanoContas();

    String  strDataDeHoje = calamgeral.obterDAtaDeHoje(".");

    setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

    strErro = planodecontas.verificarConsistenciaPlanoContas(conn);
    strErro = strErro.trim();
    if(strErro.equals(""))       
    {
        strMensagens   = strDataDeHoje + "\n" + "Consistencia do Plano de Contas\n" + 
            "Mensagem: Sem Erros";

    }
    else
    {
      if(strErro.substring(0,1).equals("-"))
      {
        intErro = Integer.parseInt(strErro.substring(1));
        if(intErro < 0){ intErro = intErro * -1;}
        strMensagens = calamgeral.textoDeErro(intErro) ;
      }
      else
      {
        strMensagens   = strDataDeHoje + "\n" + 
           "Mensagem: Com Erros" +

           "\nConsulte o arquivo Conferencia.txt";
      }
    }
    jtxaMensagens.setText("");   
    jtxaMensagens.setText(strMensagens);

    setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
  }
  //----------------------------------------------------------------
  //  jbtnVoltar                F4
  public void voltar()
  {
     dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //               F12
  //public void focoClaveInicial()
  //{
  //   //JOptionPane.showMessageDialog(null, "Apertou F12");     
  //   jtxfClaveInicial.requestFocus();
  //}
  //----------------------------------------------------------
  //  jbtnInicio              Home
  public void inicio()
  {
     JOptionPane.showMessageDialog(null, "Apertou Home");     
         //   intPosicao = 0;
         //   m_data.getPosicaoAt(intPosicao);
         //   //JButton button = (JButton)evt.getSource();
         //   int index = intPosicao; 
         //   m_table.changeSelection(intPosicao , 0, false, false);

  }
  //----------------------------------------------------------
  //  jbtnSeguinte            Page Up
  public void seguinte()
  {
     JOptionPane.showMessageDialog(null, "Apertou Page Up");
         //    intPosicao = intPosicao + 1;
         //    if(intPosicao >= m_data.getRowCount() ) {intPosicao = m_data.getRowCount() - 1;}
         //    m_data.getPosicaoAt(intPosicao);
         //    //JButton button = (JButton)evt.getSource();
         //    int index = intPosicao; 
         //    m_table.changeSelection(intPosicao , // int�rowIndex, 
         //                          0,             // int�columnIndex,
         //                          false,         // boolean�toggle,
         //                          false);        // boolean�extend)
  }
  //-----------------------------------------------------------
  //  jbtnAnterior            Page Down
  public void anterior()
  {
     JOptionPane.showMessageDialog(null, "Apertou Page Down");
       //     intPosicao = intPosicao - 1;
       //     if(intPosicao < 0) {intPosicao = 0;}
       //     m_data.getPosicaoAt(intPosicao);
       //     //JButton button = (JButton)evt.getSource();
       //     int index = intPosicao; 
       //     m_table.changeSelection(intPosicao , 0, false, false);
  }
  //-----------------------------------------------------------
  //  jbtnFim                 End
  public void fim()
  {
     JOptionPane.showMessageDialog(null, "Apertou Page End");
       //     intPosicao = m_data.getRowCount() - 1;
       //     m_data.getPosicaoAt(intPosicao);
       //     //JButton button = (JButton)evt.getSource();
       //     int index = intPosicao; 
       //     m_table.changeSelection(intPosicao , 0, false, false);
  }
  //-----------------------------------------------------------  


  //====================== Alt + Tecla ==============
  //SaiDoTexto  N�o deu certo 011204
  //.......................................................
  //        V
  //public class SaiDoTexto extends AbstractAction 
  //{
  //  public SaiDoTexto() 
  //  {
  //    putValue(NAME, "Ver Arquivo Conferencia.txt");
  //    putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_V));
  //  }
  //  public void actionPerformed(ActionEvent ae) 
  //  {
  //    //JOptionPane.showMessageDialog(null, "Apertou Alt+v");
  //  }
  //}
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
