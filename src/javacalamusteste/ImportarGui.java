package javacalamusteste;

//ImportarGui 23-01-2006 Dialog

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

public class ImportarGui extends JDialog //JFrame 
{
  JPanel contentPane;
  Border border1;
  TitledBorder titledBorder1;
  JPanel jpnlImportar = new JPanel();
  Border border2;
  TitledBorder titledBorder2;
  JButton jbtnPlanoDeContas = new JButton();
  JButton jbtnHistoricos = new JButton();
  JButton jbtnLancamentos = new JButton();
  JButton jbtnVoltar = new JButton();

  Connection conn = null;
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy; 

  //=========================================
  public ImportarGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarImportarGui(conn); 
  }
  //--------------------------------------------
  public ImportarGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarImportarGui(conn); 
  }
  //--------------------------------------------
  public ImportarGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarImportarGui(conn); 
  }
  //--------------------------------------------
  public void executarImportarGui(Connection con) 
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
      //        System.out.println("1. ExportarGui conn igual null");
      //      }
      //      else
      //      {
      //        System.out.println("2. ExportarGui conn NOT igual null");
      //      }
      //   }
      //   catch(Exception ex) 
      //   {
      //     ex.printStackTrace();
      //   }
      // } 
      // else
      // {
      //   System.out.println("ExportarGui conn conn diferente de null");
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

  //================================================

  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();

    border2 = new EtchedBorder(EtchedBorder.RAISED,Color.black,new Color(148, 145, 140));
//  titledBorder2 = new TitledBorder(new EtchedBorder(EtchedBorder.RAISED,Color.white,new Color(148, 145, 140))," Importar ");
    titledBorder2 = new TitledBorder(new EtchedBorder(EtchedBorder.RAISED,Color.white,new Color(148, 145, 140)), " Importar ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    jpnlImportar.setBorder(titledBorder2);
    jpnlImportar.setBounds(new Rectangle(46, 43, 240, 251));
    jpnlImportar.setLayout(null);
    border1 = BorderFactory.createLineBorder(SystemColor.controlText,1);
//  titledBorder1 = new TitledBorder(border1, " Importar ");
    titledBorder1 = new TitledBorder(border1, " Importar ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    contentPane.setLayout(null);

    this.setSize(new Dimension(546, 355));
    this.setTitle("Importar 23-01-2006 Dialog");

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
    jbtnPlanoDeContas.setBounds(new Rectangle(30, 53, 174, 25));
    jbtnPlanoDeContas.setText("Plano De Contas F2");
    jbtnPlanoDeContas.setFocusable(false); 
    jbtnPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 11));
    //jbtnPlanoDeContas.setMnemonic('p'); // n�o funcionou 040205

    jbtnHistoricos.setBounds(new Rectangle(30, 115, 173, 25));
    jbtnHistoricos.setText("Historicos F3");
    jbtnHistoricos.setFocusable(false); 
    jbtnHistoricos.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnLancamentos.setBounds(new Rectangle(32, 173, 171, 25));
    jbtnLancamentos.setText("Lancamentos F5");
    jbtnLancamentos.setFocusable(false); 
    jbtnLancamentos.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnVoltar.setBounds(new Rectangle(349, 159, 120, 25));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false); 
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));

    contentPane.add(jpnlImportar, null);

    jpnlImportar.add(jbtnPlanoDeContas, null);
    jpnlImportar.add(jbtnHistoricos, null);
    jpnlImportar.add(jbtnLancamentos, null);
    contentPane.add(jbtnVoltar, null);

    //this.setVisible(true);

    //-----------------------------------------------------------
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar();  
        //dispose(); //System.exit(0); //
      } 
    });
    //--------------------------------------
    jbtnPlanoDeContas.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        planoDeContas();
      } 
    });
    jbtnHistoricos.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         historicos();
      } 
    });
    jbtnLancamentos.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         //new ImportarLancamentosGui(conn);
         lancamentos();
      } 
    });
    //-------------------------------------------------

    this.setVisible(true);

  } //Fim Init


  //Main method
  public static void main(String[] args) 
  {
    try 
    {
      //UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
      UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
    }
    catch(Exception e) 
    {
      e.printStackTrace();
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
          ImportarGui d = new ImportarGui(f, "Importar",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

    //new ImportarGui();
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

  //==================================================================================
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 
       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
        if(
             aComponent.equals(jbtnPlanoDeContas) || // F2
             aComponent.equals(jbtnHistoricos)    || // F3
             aComponent.equals(jbtnVoltar)        || // F4
             aComponent.equals(jbtnLancamentos)      // F5
          )
        {
           return ImportarGui.this;
        } 
        return ImportarGui.this;
     } 
//  JButton jbtnPlanoDeContas = new JButton();
//  JButton jbtnHistoricos = new JButton();
//  JButton jbtnLancamentos = new JButton();
//  JButton jbtnVoltar = new JButton();

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
        if(
             aComponent.equals(jbtnPlanoDeContas) || // F2
             aComponent.equals(jbtnHistoricos)    || // F3
             aComponent.equals(jbtnVoltar)        || // F4
             aComponent.equals(jbtnLancamentos)      // F5
          )
        {
           return ImportarGui.this;
        } 
        return ImportarGui.this;
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
       return ImportarGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return ImportarGui.this; 
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
         return ImportarGui.this;
     }

   }

  //=================================================
  //=================================================
/*

*/


  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if(    
              keyCode == KeyEvent.VK_F2)   {planoDeContas(); } 
      else if(keyCode == KeyEvent.VK_F3)   {historicos()   ; }
      else if(keyCode == KeyEvent.VK_F4)   {voltar()       ; }
      else if(keyCode == KeyEvent.VK_F5)   {lancamentos()  ; }
    }
    public void keyReleased(KeyEvent event)
    {
    }
    public void keyTyped(KeyEvent event)
    {
    }
  } //Fim class KeyHandler
  //-------------------------------------------------------------------
  //                     F2
  public void planoDeContas()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F2" );
    //new ImportarPlanoDeContasGui(conn);
    new ImportarPlanoDeContasGui(ImportarGui.this, "Importar Plano D eContas", "Versao JDialog",conn); 
  }
  //-------------------------------------------------------------------
  //                  F3
  public void historicos()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F3" );
    //new ImportarHistoricosGui(conn);
    new ImportarHistoricosGui(ImportarGui.this, "Importar Historicos", "Versao JDialog"); //,conn); 
  }
  //-------------------------------------------------------------------
  //  jbtnVoltar               F4
  public void voltar()
  {
    dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //                      F5
  public void lancamentos()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F5" );
    //new ImportarLancamentosGui(conn);
    new ImportarLancamentosGui(ImportarGui.this, "Importar Plano De Contas", "Versao JDialog",conn); 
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
