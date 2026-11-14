package javacalamusteste;

//ExportarHistoricosGu 23-01-2006 Dialog

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

//..............................
import java.util.*;
import java.io.*;
import java.text.*;
import java.util.Date;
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

public class ExportarHistoricosGui extends JDialog //JFrame 
{
  JPanel contentPane;
  JButton jbtnExportarHistoricos = new JButton();
  JButton jbtnVoltar = new JButton();

  Connection conn = null;
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy; 

  //======================================
  public ExportarHistoricosGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarExportarHistoricosGui(conn);
  }
  //----------------------------------------------------
  public ExportarHistoricosGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarExportarHistoricosGui(conn);
  }
  //----------------------------------------------------
  public ExportarHistoricosGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarExportarHistoricosGui(conn);
  }
  //----------------------------------------------------
  public void executarExportarHistoricosGui(Connection con) 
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


  //========================================

  //Component initialization
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();

    jbtnExportarHistoricos.setBounds(new Rectangle(110, 91, 169, 28));
    jbtnExportarHistoricos.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnExportarHistoricos.setMargin(new Insets(2, 1, 2, 1));
    jbtnExportarHistoricos.setText("Exportar Hist�ricos F8");
    jbtnExportarHistoricos.setFocusable(false);
    jbtnExportarHistoricos.setFont(new java.awt.Font("Dialog", 0, 11));

    contentPane.setLayout(null);

    this.setSize(new Dimension(400, 300));
    this.setTitle("Exportar Hist�ricos  23-01-2006 Dialog");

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


    jbtnVoltar.setBounds(new Rectangle(146, 172, 92, 27));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setRolloverEnabled(false);
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));

    contentPane.add(jbtnExportarHistoricos, null);
    contentPane.add(jbtnVoltar, null);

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

    //============================================================
    jbtnExportarHistoricos.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {//         
         jbtnExportarHistoricos_actionPerformed(evt);
       }
    });
    //=============================================================
    this.setVisible(true);

  } //Fim jbInit
  
  //===================================================
  void jbtnExportarHistoricos_actionPerformed(ActionEvent e) 
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
        exportarHistoricos(); 
        //UHistoricos historicos = new UHistoricos(); 
        //historicos.exportarHistoricos(conn);
      }
    };
    SwingUtilities.invokeLater(updater);
  }

  //=================================================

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
          ExportarHistoricosGui d = new ExportarHistoricosGui(f, "Exportar Historicos",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

    //ExportarHistoricosGui frame = new ExportarHistoricosGui();
    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //frame.setVisible(true);
  }

  //============================================================================
 
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 
       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
        if(
             aComponent.equals(jbtnVoltar)             || // F4
             aComponent.equals(jbtnExportarHistoricos)    // F8
          )
        {
           return ExportarHistoricosGui.this;
        } 
        return ExportarHistoricosGui.this;
     } 

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
        if(
             aComponent.equals(jbtnVoltar)             || // F4
             aComponent.equals(jbtnExportarHistoricos)    // F8
          )
        {
           return ExportarHistoricosGui.this;
        } 
        return ExportarHistoricosGui.this;
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
         return ExportarHistoricosGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return ExportarHistoricosGui.this; 
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
         return ExportarHistoricosGui.this;
     }

   }

  //=================================================
  //=================================================
//  jbtnExportarHistoricos F8
//  jbtnVoltar             F4

  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
           if(keyCode == KeyEvent.VK_F4)   {voltar()            ; }
      else if(keyCode == KeyEvent.VK_F8)   {exportarHistoricos(); }
    }
    public void keyReleased(KeyEvent event)
    {
    }
    public void keyTyped(KeyEvent event)
    {
    }
  } //Fim class KeyHandler
  //-------------------------------------------------------------------
  //  jbtnVoltar               F4
  public void voltar()
  {
    dispose();  //System.exit(0);
  }
  //-------------------------------------------------------------------  
  //               F8
  public void exportarHistoricos()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F8" );
    UHistoricos historicos = new UHistoricos(); 
    historicos.exportarHistoricos(conn);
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
