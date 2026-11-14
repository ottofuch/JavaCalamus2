package javacalamusteste;

//ExportarGui 23-01-2006 Dialog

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

public class ExportarGui extends JDialog //JFrame 
{
  JPanel contentPane;
  Border border1;
  TitledBorder titledBorder1;
  JPanel jPanel1 = new JPanel();
  Border border2;
  TitledBorder titledBorder2;
  JButton jbtnPlanoDeContas = new JButton();
  JButton jbtnHistoricos = new JButton();
  JButton jbtnLancamentos = new JButton();
  JButton jbtnDunga = new JButton();
  JButton jbtnTabelaAuxiliarDeLancamentos = new JButton();
  JButton jbtnVoltar = new JButton();

  Connection conn = null;
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy; 

  //========================================================
  public ExportarGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarExportarGui(conn);
  }
  //---------------------------------------------
  public ExportarGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarExportarGui(conn);
  }
  //---------------------------------------------
  public ExportarGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarExportarGui(conn);
  }
  //---------------------------------------------
  public void executarExportarGui(Connection con) 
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
  
  //============================================

  //--------------------------------------------
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();

    border1 = BorderFactory.createLineBorder(SystemColor.controlText,1);
//  titledBorder1 = new TitledBorder(border1, " Exportar ");
    titledBorder1 = new TitledBorder(border1, " Exportar ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border2 = BorderFactory.createLineBorder(SystemColor.controlText,1);
//  titledBorder2 = new TitledBorder(new EtchedBorder(EtchedBorder.RAISED,new Color(150, 205, 208),new Color(73, 100, 102))," Exportar ");
    titledBorder2 = new TitledBorder(border2, " Exportar ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    contentPane.setLayout(null);
    this.setSize(new Dimension(605, 400));
    this.setTitle("Exportar 23-01-2006 Dialog");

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


    jPanel1.setBackground(new Color(105, 144, 146));
    jPanel1.setBorder(titledBorder2);
    jPanel1.setBounds(new Rectangle(54, 41 , 330 , 288 ));
    jPanel1.setLayout(null);

    jbtnPlanoDeContas.setBounds(new Rectangle(38, 37, 250, 25));
    jbtnPlanoDeContas.setText("Plano de Contas F2");
    jbtnPlanoDeContas.setFocusable(false);
    jbtnPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnHistoricos.setBounds(new Rectangle(38, 83, 250 , 25));
    jbtnHistoricos.setText("Hist�ricos F3");
    jbtnHistoricos.setFocusable(false);
    jbtnHistoricos.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnLancamentos.setBounds(new Rectangle(38, 130, 250 , 25));
    jbtnLancamentos.setText("Lan�amentos F5");
    jbtnLancamentos.setFocusable(false);
    jbtnLancamentos.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnDunga.setBounds(new Rectangle(38, 181, 250 , 25));
    jbtnDunga.setText("Dunga F6");
    jbtnDunga.setFocusable(false);
    jbtnDunga.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnTabelaAuxiliarDeLancamentos.setBounds(new Rectangle(38, 227, 250, 25));
    jbtnTabelaAuxiliarDeLancamentos.setText("Tabela Auxiliar de Lan�amentos F7");
    jbtnTabelaAuxiliarDeLancamentos.setFocusable(false);
    jbtnTabelaAuxiliarDeLancamentos.setFont(new java.awt.Font("Dialog", 0, 11));
                                   
    jbtnVoltar.setBounds(new Rectangle(425, 170 , 128, 30));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));

    contentPane.add(jPanel1, null);
    jPanel1.add(jbtnPlanoDeContas, null);
    jPanel1.add(jbtnHistoricos, null);
    jPanel1.add(jbtnLancamentos, null);
    jPanel1.add(jbtnTabelaAuxiliarDeLancamentos, null);
    jPanel1.add(jbtnDunga, null);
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
        //new ExportarPlanoDeContasGui(conn);
      } 
    });

    jbtnHistoricos.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        historicos();
        //new ExportarHistoricosGui(conn);
      } 
    });
    jbtnLancamentos.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        lancamentos();
        //new ExportarLancamentosGui(conn);
      } 
    });
    jbtnDunga.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        dunga();
        //new DungaGui(conn);
      } 
    });
    jbtnTabelaAuxiliarDeLancamentos.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         jbtnTabelaAuxiliarDeLancamentos_actionPerformed(ev);
      } 
    });
    //----------------------------------------------------------

    this.setVisible(true);


  }  //Fim JBInit

  //===============================================
  void jbtnTabelaAuxiliarDeLancamentos_actionPerformed(ActionEvent ev)
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
         tabelaAuxiliarDeLancamentos();

//ottto
/*
        //jpnlDataInicialEFinal.setVisible(false); //true);
        //jpnlCodigoNaoPrimeiraFormula.setVisible(false); //true);
        //----------------------------------------------
        if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
              "Deseja mesmo exportar todos Lan�amentos da Tabela Auxiliar?",
               null, //BOX_TITLE,
               JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
        {
          return;
        }
        //------------- soma debitos e soma creditos ----
         int    intErro        = 0;

         //double dblSomaDebito  = 0;
         //double dblSomaCredito = 0;
         //String strCampo       = "";

         //jtxfTotalDebitos.setText("");
         //jtxfTotalCreditos.setText("");

         ULancamAux lancamaux = new ULancamAux(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();

         //strConsultaSQL = "Select sum(valordebito) from lancamaux";  
         //dblSomaDebito   = lancamaux.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         //jtxfTotalDebitos.setText(new Double(dblSomaDebito).toString());

         //------------ somar creditos
         //strConsultaSQL = "Select sum(valorcredito) from lancamentos";  
         //dblSomaCredito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         //jtxfTotalCreditos.setText(new Double(dblSomaCredito).toString());

        //-----------------------------------------------
        intErro = lancamaux.exportarTabelaAuxiliarDeLancamentos(conn);
        if(intErro > 0)
        {
          JOptionPane.showMessageDialog(null, "Tabela Auxiliar de Lan�amentos: " + calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);
          return;       
        }
*/
      }
    };
    SwingUtilities.invokeLater(updater);
  } //Fim jbInit
    //===============================================

  //Overridden so we can exit when window is closed
  protected void processWindowEvent(WindowEvent e) {
    super.processWindowEvent(e);
    if (e.getID() == WindowEvent.WINDOW_CLOSING) {
      System.exit(0);
    }
  }
  //------------------------------------------------------------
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
          ExportarGui d = new ExportarGui(f, "Exportar",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

    //new ExportarGui();

  }

  //============================================================================

/*
  .jbtnPlanoDeContas                 F2
  .jbtnHistoricos                    F3
  .jbtnVoltar                        F4
  .jbtnLancamentos                   F5
  .jbtnDunga                         F6
  .jbtnTabelaAuxiliarDeLancamentos   F7

*/
  
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 
       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
        if(
             aComponent.equals(jbtnPlanoDeContas) || // F2
             aComponent.equals(jbtnHistoricos)    || // F3
             aComponent.equals(jbtnVoltar)        || // F4
             aComponent.equals(jbtnLancamentos)   || // F5
             aComponent.equals(jbtnDunga)         || // F6
             aComponent.equals(jbtnTabelaAuxiliarDeLancamentos) //F7
          )
        {
           return ExportarGui.this;
        } 
        return ExportarGui.this;
     } 

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
        if(
             aComponent.equals(jbtnPlanoDeContas) || // F2
             aComponent.equals(jbtnHistoricos)    || // F3
             aComponent.equals(jbtnVoltar)        || // F4
             aComponent.equals(jbtnLancamentos)   || // F5
             aComponent.equals(jbtnDunga)         || // F6
             aComponent.equals(jbtnTabelaAuxiliarDeLancamentos) //F7
          )
        {
           return ExportarGui.this;
        } 
        return ExportarGui.this;
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
       return ExportarGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return ExportarGui.this; 
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
         return ExportarGui.this;
     }

   }

  //=================================================
  //=================================================
/*
  .jbtnPlanoDeContas                 F2
  .jbtnHistoricos                    F3
  .jbtnVoltar                        F4
  .jbtnLancamentos                   F5
  .jbtnDunga                         F6
  jbtnTabelaAuxiliarDeLancamentos   F7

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
      else if(keyCode == KeyEvent.VK_F6)   {dunga()        ; }
      else if(keyCode == KeyEvent.VK_F7)   {tabelaAuxiliarDeLancamentos(); }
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
  //                     F2
  public void planoDeContas()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F1" );
    //new ExportarPlanoDeContasGui(conn);
    new ExportarPlanoDeContasGui(ExportarGui.this, "Exportar Plano De Contas", "Versao JDialog", conn); 
  }
  //-------------------------------------------------------------------
  //                  F3
  public void historicos()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F3" );
    //new ExportarHistoricosGui(conn);
    new ExportarHistoricosGui(ExportarGui.this, "Exportar Historicos", "Versao JDialog", conn); 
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
    //new ExportarLancamentosGui(conn);
    new ExcportarLancamentosGui(ExportarGui.this, "Exportar Lancamentos", "Versao JDialog", conn); 
  }
  //-------------------------------------------------------------------  
  //               F6
  public void dunga()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F6" );
    //new DungaGui(conn);
    new DungaGui(ExportarGui.this, "Dunga", "Versao JDialog", conn); 
  }
  //-------------------------------------------------------------------  
  //            F7
  public void tabelaAuxiliarDeLancamentos()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F7" );

        //jpnlDataInicialEFinal.setVisible(false); //true);
        //jpnlCodigoNaoPrimeiraFormula.setVisible(false); //true);
        //----------------------------------------------
        if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
              "Deseja mesmo exportar todos Lan�amentos da Tabela Auxiliar?",
               null, //BOX_TITLE,
               JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
        {
          return;
        }
        //------------- soma debitos e soma creditos ----
         int    intErro        = 0;

         //double dblSomaDebito  = 0;
         //double dblSomaCredito = 0;
         //String strCampo       = "";

         //jtxfTotalDebitos.setText("");
         //jtxfTotalCreditos.setText("");

         ULancamAux lancamaux = new ULancamAux(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();

         //strConsultaSQL = "Select sum(valordebito) from lancamaux";  
         //dblSomaDebito   = lancamaux.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         //jtxfTotalDebitos.setText(new Double(dblSomaDebito).toString());

         //------------ somar creditos
         //strConsultaSQL = "Select sum(valorcredito) from lancamentos";  
         //dblSomaCredito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         //jtxfTotalCreditos.setText(new Double(dblSomaCredito).toString());

        //-----------------------------------------------
        intErro = lancamaux.exportarTabelaAuxiliarDeLancamentos(conn);
        if(intErro > 0)
        {
          JOptionPane.showMessageDialog(null, "Tabela Auxiliar de Lan�amentos: " + calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);
          return;       
        }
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
//