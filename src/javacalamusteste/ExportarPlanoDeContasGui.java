package javacalamusteste;

// ExportarPlanoDeContasGui 23-01-2006 Dialog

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
import javacalamusteste.UParamFix;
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

public class ExportarPlanoDeContasGui extends JDialog //JFrame 
{
  JPanel contentPane;
  JPanel jPanel1 = new JPanel();
  JPanel jPanel2 = new JPanel();
  JButton jbtnExportarPlanoDeContas = new JButton();
  JButton jbtnVoltar = new JButton();
  JButton jbtnExportarComSaldos = new JButton();
  JButton jbtnExportarParamtrosFixos = new JButton();
  JButton jbtnExportarParametrosVariaveis = new JButton();
  Border border1;
  TitledBorder titledBorder1;
  Border border2;
  TitledBorder titledBorder2;
  JPanel jPanel3 = new JPanel();
  Border border3;
  TitledBorder titledBorder3;
  JLabel jlblCasoNormal = new JLabel();
  JLabel jlblCasoEspecial = new JLabel();

  Connection conn = null;
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy; 


  //==================================
  public ExportarPlanoDeContasGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarExportarPlanoDeContasGui(conn); 
  }
  //-----------------------------------
  public ExportarPlanoDeContasGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarExportarPlanoDeContasGui(conn); 
  }
  //-----------------------------------
  public ExportarPlanoDeContasGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarExportarPlanoDeContasGui(conn); 
  }
  //-------------------------------------
  public void executarExportarPlanoDeContasGui(Connection con) 
  {
    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    newPolicy = new MyOwnFocusTraversalPolicy();

    KeyHandler listener = new KeyHandler();
    this.addKeyListener(listener);
    this.setFocusable(true);

    Connection conn = null;
    
    try  
    {
      //JOptionPane.showMessageDialog(null, strMensagem);
      //---------------------- Acessando o Firebird -----------------------
      if(conn == null)
      try 
      {
         conn = SelectApp.connect();
        //ativarConexaoFirebirdLancamentos();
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
      // {
      //   //...............................................................
      //   try 
      //  {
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

  //=====================================

  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();

    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder1 = new TitledBorder(border1, " Exportar Contas com Saldos ");
    titledBorder1 = new TitledBorder(border1, " Exportar Contas com Saldos ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border2 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder2 = new TitledBorder(border2, " Exportar Par�metros ");
    titledBorder2 = new TitledBorder(border2, " Exportar Par�metros ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border3 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder3 = new TitledBorder(border3," Exportar Plano de Contas ");
    titledBorder3 = new TitledBorder(border3, " Exportar Plano de Contas ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    contentPane.setLayout(null);

    this.setSize(new Dimension(660, 442));
    this.setTitle("Exportar Plano de Contas 23-01-2006 Dialog");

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


    jPanel1.setBackground(Color.green);
    jPanel1.setBorder(titledBorder2);
    jPanel1.setBounds(new Rectangle(319, 60, 272, 127));
    jPanel1.setLayout(null);
    jPanel2.setBackground(Color.yellow);
    jPanel2.setBorder(titledBorder1);
    jPanel2.setBounds(new Rectangle(50, 244, 227, 102));
    jPanel2.setLayout(null);

    jbtnExportarPlanoDeContas.setBounds(new Rectangle(16, 58, 194, 25));
    jbtnExportarPlanoDeContas.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnExportarPlanoDeContas.setMargin(new Insets(2, 1, 2, 1));
    jbtnExportarPlanoDeContas.setText("Exportar Plano deContas F5");
    jbtnExportarPlanoDeContas.setFocusable(false);
    jbtnExportarPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnVoltar.setBounds(new Rectangle(410, 279, 99, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnExportarComSaldos.setBounds(new Rectangle(23, 57, 181, 25));
    jbtnExportarComSaldos.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnExportarComSaldos.setMargin(new Insets(2, 1, 2, 1));
    jbtnExportarComSaldos.setText("Exportar com Saldos F8");
    jbtnExportarComSaldos.setFocusable(false);
    jbtnExportarComSaldos.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnExportarParamtrosFixos.setBounds(new Rectangle(25, 30, 219, 25));
    jbtnExportarParamtrosFixos.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnExportarParamtrosFixos.setMargin(new Insets(2, 1, 2, 1));
    jbtnExportarParamtrosFixos.setText("Exportar Par�metros Fixos F6");
    jbtnExportarParamtrosFixos.setFocusable(false);
    jbtnExportarParamtrosFixos.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnExportarParametrosVariaveis.setBounds(new Rectangle(24, 70, 224, 28));
    jbtnExportarParametrosVariaveis.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnExportarParametrosVariaveis.setMargin(new Insets(2, 1, 2, 1));
    jbtnExportarParametrosVariaveis.setText("Exportar Par�metros Vari�veis F7");
    jbtnExportarParametrosVariaveis.setFocusable(false);
    jbtnExportarParametrosVariaveis.setFont(new java.awt.Font("Dialog", 0, 11));

    jPanel3.setBackground(Color.green);
    jPanel3.setBorder(titledBorder3);
    jPanel3.setBounds(new Rectangle(50, 57, 227, 134));
    jPanel3.setLayout(null);

    jlblCasoNormal.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblCasoNormal.setHorizontalAlignment(SwingConstants.CENTER);
    jlblCasoNormal.setText("Caso Normal");
    jlblCasoNormal.setBounds(new Rectangle(47, 31, 134, 12));
    jlblCasoNormal.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblCasoEspecial.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblCasoEspecial.setHorizontalAlignment(SwingConstants.CENTER);
    jlblCasoEspecial.setText("Caso Especial");
    jlblCasoEspecial.setBounds(new Rectangle(44, 28, 138, 12));
    jlblCasoEspecial.setFont(new java.awt.Font("Dialog", 0, 11));

    contentPane.add(jPanel2, null);
    jPanel2.add(jbtnExportarComSaldos, null);
    jPanel2.add(jlblCasoEspecial, null);
    jPanel1.add(jbtnExportarParamtrosFixos, null);
    jPanel1.add(jbtnExportarParametrosVariaveis, null);
    contentPane.add(jPanel3, null);
    jPanel3.add(jbtnExportarPlanoDeContas, null);
    jPanel3.add(jlblCasoNormal, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jPanel1, null);

    //.......................................
    //this.setVisible(true);


    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar(); 
        //dispose();  //System.exit(0);
      }
    });
    //.......................................
    jbtnExportarPlanoDeContas.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        jbtnExportarPlanoDeContas_actionPerformed(ev);
      }
    });
    //.......................................
    jbtnExportarParametrosVariaveis.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        jbtnExportarParametrosVariaveis_actionPerformed(ev);
      }
    });
    //.......................................
    jbtnExportarParamtrosFixos.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        jbtnExportarParamtrosFixos_actionPerformed(ev);
      }
    });
    //.......................................

    jbtnExportarComSaldos.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        jbtnExportarComSaldos_actionPerformed(ev);
      }
    });
    //.......................................
    this.setVisible(true);

  } //Fim jbInit

  //=============================================== 01110
  void jbtnExportarPlanoDeContas_actionPerformed(ActionEvent ev)
  { //ok
    Runnable updater = new Runnable()
    {
      public void run()
      {
        exportarPlanoDeContas();     
        //UPlanoContas planodecontas = new UPlanoContas(); 
        //planodecontas.exportarPlanoDeContas(conn);
      }
    };
    SwingUtilities.invokeLater(updater);
  }
  //===============================================
  void jbtnExportarParametrosVariaveis_actionPerformed(ActionEvent ev)
  { //ok
    Runnable updater = new Runnable()
    {
      public void run()
      {
        exportarParametrosVariaveis();
        //UParamVar paramvar = new UParamVar(); 
        //paramvar.exportarParametrosVariaveis(conn);
      }
    };
    SwingUtilities.invokeLater(updater);
  }
  //===============================================
  void jbtnExportarParamtrosFixos_actionPerformed(ActionEvent ev)
  { //ok
    Runnable updater = new Runnable()
    {
      public void run()
      {
        exportarParamtrosFixos();
        //UParamFix paramfix = new UParamFix(); 
        //paramfix.exportarParametrosFixos(conn);
      }
    };
    SwingUtilities.invokeLater(updater);
  }
  //===============================================
  void jbtnExportarComSaldos_actionPerformed(ActionEvent ev)
  { //ok
    Runnable updater = new Runnable()
    {
      public void run()
      {
        exportarComSaldos();
        //UPlanoContas planodecontas = new UPlanoContas(); 
        //planodecontas.exportarPlanoDeContasComSaldos(conn);
      }
    };
    SwingUtilities.invokeLater(updater);
  }
  //===============================================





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
          ExportarPlanoDeContasGui d = new ExportarPlanoDeContasGui(f, "Exportar Plano De Contas",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

    //ExportarPlanoDeContasGui frame = new ExportarPlanoDeContasGui();
    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //frame.setVisible(true);
  }

  //============================================================================
 
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 

       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
        if(
             aComponent.equals(jbtnVoltar)                      || // F4
             aComponent.equals(jbtnExportarPlanoDeContas)        || // F5
             aComponent.equals(jbtnExportarParamtrosFixos)      || // F6
             aComponent.equals(jbtnExportarParametrosVariaveis) || // F7
             aComponent.equals(jbtnExportarComSaldos)              // F8
          )
        {
           return ExportarPlanoDeContasGui.this;
        } 
        return ExportarPlanoDeContasGui.this;
     } 

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
        if(
             aComponent.equals(jbtnVoltar)                      || // F4
             aComponent.equals(jbtnExportarPlanoDeContas)        || // F5
             aComponent.equals(jbtnExportarParamtrosFixos)      || // F6
             aComponent.equals(jbtnExportarParametrosVariaveis) || // F7
             aComponent.equals(jbtnExportarComSaldos)              // F8
          )
        {
           return ExportarPlanoDeContasGui.this;
        } 
        return ExportarPlanoDeContasGui.this;
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
         return ExportarPlanoDeContasGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return ExportarPlanoDeContasGui.this; 
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
         return ExportarPlanoDeContasGui.this;
     }

   }

  //=================================================
  //=================================================

  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
           if(keyCode == KeyEvent.VK_F4)   {voltar()                     ; }
      else if(keyCode == KeyEvent.VK_F5)   {exportarPlanoDeContas()      ; }
      else if(keyCode == KeyEvent.VK_F6)   {exportarParamtrosFixos()     ; }
      else if(keyCode == KeyEvent.VK_F7)   {exportarParametrosVariaveis(); }
      else if(keyCode == KeyEvent.VK_F8)   {exportarComSaldos()          ; }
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
  //  jbtnVoltar               F4
  public void voltar()
  {
    dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //                      F5
  public void exportarPlanoDeContas()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F5" );
    UPlanoContas planodecontas = new UPlanoContas(); 
    planodecontas.exportarPlanoDeContas(conn);
  }
  //-------------------------------------------------------------------  
  //               F6
  public void exportarParamtrosFixos()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F6" );
    UParamFix paramfix = new UParamFix(); 
    paramfix.exportarParametrosFixos(conn);
  }
  //-------------------------------------------------------------------  
  //               F7
  public void exportarParametrosVariaveis()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F7" );
    UParamVar paramvar = new UParamVar(); 
    paramvar.exportarParametrosVariaveis(conn);
  }
  //-------------------------------------------------------------------  
  //               F8
  public void exportarComSaldos()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F8" );
    UPlanoContas planodecontas = new UPlanoContas(); 
    planodecontas.exportarPlanoDeContasComSaldos(conn);
  }
  //-------------------------------------------------------------------  


  //=================================================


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