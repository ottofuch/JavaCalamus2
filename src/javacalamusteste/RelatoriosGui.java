package javacalamusteste;

//  RelatoriosGui 16-04-2005

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

//...............................

import java.util.*;
//import java.io.*;
//import java.text.*;
//import java.util.Date;
import java.sql.*;
import javacalamusteste.RelatorioDiarioGui;

//...............................

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class RelatoriosGui extends JDialog //JFrame 
{
  JPanel contentPane;
  JButton jbtnPlanoDeContas = new JButton();
  JButton jbtnHistoricos = new JButton();
  JButton jbtnDiario = new JButton();
  JButton jbtnRazao = new JButton();
  JButton jbtnBalancete = new JButton();
  JButton jbtnBalanco = new JButton();
  JButton jbtnTermoDeAbertura = new JButton();
  JButton jbtnVoltar = new JButton();
  JPanel jPanel1 = new JPanel();
  Border border1;
  JLabel jlblDataInicialTitulo = new JLabel();
  JLabel jlblDataInicialValor = new JLabel();
  JLabel jlblDataFinalTitulo = new JLabel();
  JLabel jlblDataFinalValor = new JLabel();
  JButton jbtnGerarNovoPeriodo = new JButton();

  //48, 34, 175, 25
  int intBtnCol    = 48;
  int intBtnLin    = 34;
  int intBtnLarg   = 175;
  int intBtnAlt    = 25;
  int intDeltaVert = 12;
  int intDeltaHor  = 263 - 48 - 175;

  String strInicioPeriodo = "";
  String strFimPeriodo    = "";

  Connection conn = null;
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy;

  //------------------------------------
  public RelatoriosGui(Frame f, String title, String message, String strPeriodoInicio, String strPeriodoFim) 
  {
     super(f, title, true);
     strMensagem = message;
     strInicioPeriodo = strPeriodoInicio; 
     strFimPeriodo    = strPeriodoFim;
     executarRelatoriosGui(conn);
  }
  //------------------------------------------------
  public RelatoriosGui(Frame f, String title, String message, Connection con, String strPeriodoInicio, String strPeriodoFim) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     strInicioPeriodo = strPeriodoInicio; 
     strFimPeriodo    = strPeriodoFim;
     executarRelatoriosGui(conn);
  }
  //------------------------------------------------
  public RelatoriosGui(JDialog f, String title, String message, Connection con, String strPeriodoInicio, String strPeriodoFim) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     strInicioPeriodo = strPeriodoInicio; 
     strFimPeriodo    = strPeriodoFim;
     executarRelatoriosGui(conn);
  }
  //------------------------------------------------
  public void executarRelatoriosGui(Connection con) 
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

      UCalamGeral calamgeral = new UCalamGeral();
      jlblDataInicialValor.setText(strInicioPeriodo);
      jlblDataFinalValor.setText(strFimPeriodo);

      //if(conn == null)
      //{
      //   //...............................................................
      //   try 
      //   {
      //      ConectarFirebird fireBird  = new ConectarFirebird();
      //      conn = fireBird.abrirBD();
      //      if(conn == null)
      //      {
      //        System.out.println("1. RelatiosGuiJava executarRelatoriosGui conec igual null");
      //      }
      //      else
      //      {
      //        System.out.println("2. RelatiosGuiJava executarRelatoriosGui conec NOT igual null");
      //      }
      //      //new UPlanoContas(conn);      
      //   }
      //   catch(Exception ex) 
      //   {
      //     ex.printStackTrace();
      //   }
      // } 
      // else
      // {
      //   System.out.println("RelatiosGuiJava executarRelatoriosGui conn diferente de null");
      // }  //fim if..else
      //-------------------------------------------------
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
  }

  //----------------------------------------------
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();
    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    contentPane.setLayout(null);

    this.setSize(new Dimension(527, 348));  //692, 472));
    this.setTitle("Relatorios 16-04-2005");

    //...........................................
    Toolkit kit = Toolkit.getDefaultToolkit();

    Dimension screenSize = kit.getScreenSize();
    int screenHeight = screenSize.height;
    int screenWidth  = screenSize.width;

    this.setLocation((screenWidth - 527) / 2, (screenHeight - 348) / 2);

    //...........................................

    jbtnPlanoDeContas.setBounds(new Rectangle(intBtnCol /*48*/, intBtnLin /*34*/, intBtnLarg /*175*/, intBtnAlt /*25*/));
    jbtnPlanoDeContas.setText("Plano de Contas F2");
    jbtnPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnPlanoDeContas.setMargin(new Insets(2, 1, 2, 1));
    jbtnPlanoDeContas.setFocusable(false);


    jbtnHistoricos.setBounds(new Rectangle( intBtnCol , intBtnLin += intBtnAlt + intDeltaVert  , intBtnLarg , intBtnAlt )); //  49, 71, 176, 25));
    jbtnHistoricos.setText("Historicos F3");
    jbtnHistoricos.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnHistoricos.setMargin(new Insets(2, 1, 2, 1));
    jbtnHistoricos.setFocusable(false);

    jbtnDiario.setBounds(new Rectangle(intBtnCol , intBtnLin += intBtnAlt + intDeltaVert , intBtnLarg , intBtnAlt )); //51, 110, 175, 25));
    jbtnDiario.setText("Diario F5");
    jbtnDiario.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnDiario.setMargin(new Insets(2, 1, 2, 1));
    jbtnDiario.setFocusable(false);

    jbtnRazao.setBounds(new Rectangle(intBtnCol , intBtnLin += intBtnAlt + intDeltaVert , intBtnLarg , intBtnAlt )); //51, 152, 173, 25));
    jbtnRazao.setText("Razao F6");
    jbtnRazao.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnRazao.setMargin(new Insets(2, 1, 2, 1));
    jbtnRazao.setFocusable(false);

    jbtnBalancete.setBounds(new Rectangle(intBtnCol , intBtnLin += intBtnAlt + intDeltaVert , intBtnLarg , intBtnAlt )); //53, 191, 172, 25));
    jbtnBalancete.setText("Balancete F7");
    jbtnBalancete.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnBalancete.setMargin(new Insets(2, 1, 2, 1));
    jbtnBalancete.setFocusable(false);

    jbtnBalanco.setBounds(new Rectangle(intBtnCol , intBtnLin += intBtnAlt + intDeltaVert , intBtnLarg , intBtnAlt )); //53, 232, 170, 25));
    jbtnBalanco.setText("Balanco F9");
    jbtnBalanco.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnBalanco.setMargin(new Insets(2, 1, 2, 1));
    jbtnBalanco.setFocusable(false);

    jbtnTermoDeAbertura.setBounds(new Rectangle(intBtnCol , intBtnLin += intBtnAlt + intDeltaVert , intBtnLarg , intBtnAlt )); //56, 274, 164, 25));
    jbtnTermoDeAbertura.setText("Termo de Abertura F10");
    jbtnTermoDeAbertura.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnTermoDeAbertura.setMargin(new Insets(2, 1, 2, 1));
    jbtnTermoDeAbertura.setFocusable(false);

    jbtnVoltar.setBounds(new Rectangle(281 + 30, intBtnLin /*270*/, 125, 25));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setFocusable(false);

    jPanel1.setBorder(border1);

    jPanel1.setBounds(new Rectangle(263, 32, 210, 191));
    jPanel1.setLayout(null);

    jlblDataInicialTitulo.setText("Data Inicial do Exercicio");
    jlblDataInicialTitulo.setBounds(new Rectangle(27, 16, 150, 17)); //129, 17));
    jlblDataInicialTitulo.setFont(new java.awt.Font("Dialog", 0, 11));
    //jlblDataInicialTitulo.setMargin(new Insets(2, 1, 2, 1));

    jlblDataInicialValor.setText("00-00-0000");
    jlblDataInicialValor.setBounds(new Rectangle(55, 48, 93, 15));
    jlblDataInicialValor.setFont(new java.awt.Font("Dialog", 0, 11));
    //.setMargin(new Insets(2, 1, 2, 1));

    jlblDataFinalTitulo.setText("Data Final do Exercicio");
    jlblDataFinalTitulo.setBounds(new Rectangle(27, 79, 137, 15)); //116, 15));
    jlblDataFinalTitulo.setFont(new java.awt.Font("Dialog", 0, 11));
    //jlblDataFinalTitulo.setMargin(new Insets(2, 1, 2, 1));

    jlblDataFinalValor.setText("00-00-0000");
    jlblDataFinalValor.setBounds(new Rectangle(53, 109, 76, 15));
    jlblDataFinalValor.setFont(new java.awt.Font("Dialog", 0, 11));
    //.setMargin(new Insets(2, 1, 2, 1));

    jbtnGerarNovoPeriodo.setBounds(new Rectangle(27, 142, 162, 25));
    jbtnGerarNovoPeriodo.setText("Gerar Novo Periodo F8");
    jbtnGerarNovoPeriodo.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnGerarNovoPeriodo.setMargin(new Insets(2, 1, 2, 1));
    jbtnGerarNovoPeriodo.setFocusable(false);

    contentPane.add(jbtnPlanoDeContas, null);
    contentPane.add(jbtnHistoricos, null);
    contentPane.add(jbtnDiario, null);
    contentPane.add(jbtnRazao, null);
    contentPane.add(jbtnBalancete, null);
    contentPane.add(jbtnBalanco, null);
    contentPane.add(jbtnTermoDeAbertura, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jPanel1, null);
    jPanel1.add(jlblDataInicialTitulo, null);
    jPanel1.add(jlblDataFinalTitulo, null);
    jPanel1.add(jbtnGerarNovoPeriodo, null);
    jPanel1.add(jlblDataInicialValor, null);
    jPanel1.add(jlblDataFinalValor, null);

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
        //new RelatorioPlanoDeContasGui();
      } 
    });
    jbtnHistoricos.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        historicos();
        //new RelatorioHistoricosGui();
      } 
    });
    jbtnDiario.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        diario(); 
        //new RelatorioDiarioGui();
      } 
    });
    jbtnRazao.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
        razao();
        //new RelatorioRazaoGui(); 
      }
    });
    jbtnGerarNovoPeriodo.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
        gerarNovoPeriodo(); 
        //new GerarDadosBasicosGui(); 
      }
    });
    jbtnBalancete.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
        balancete();
        //new RelatorioBalanceteGui(); 
      }
    });
    jbtnBalanco.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
        balanco(); 
        //new RelatorioBalancoGui(); 
      }
    });
    jbtnTermoDeAbertura.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
        termoDeAbertura();
        //new RelatorioTermoDeAberturaGui(); 
      }
    });
    //-------------------------------------------------------

    UCalamGeral calamgeral = new UCalamGeral();
    jlblDataInicialValor.setText(strInicioPeriodo);
    jlblDataFinalValor.setText(strFimPeriodo);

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

  //---------------------------------------------------------
  public static void main(String[] args) 
  {
    String strInicioPeriodo = "31.12.1999"; //1999-12-31"; //
    String strFimPeriodo    = "31.12.2000"; //2000-12-31"; //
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
          RelatoriosGui d = new RelatoriosGui(f, "Relatorios", "Versao JDialog", con, "31.12.1999", "31.12.2000"); 
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

  }

  //==================================================================

  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 
       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if (
                  aComponent.equals(jbtnPlanoDeContas)    ||
                  aComponent.equals(jbtnHistoricos)       ||
                  aComponent.equals(jbtnVoltar)           ||
                  aComponent.equals(jbtnDiario)           ||
                  aComponent.equals(jbtnRazao)            ||
                  aComponent.equals(jbtnBalancete)        ||
                  aComponent.equals(jbtnGerarNovoPeriodo) ||
                  aComponent.equals(jbtnBalanco)          ||
                  aComponent.equals(jbtnTermoDeAbertura)  )
         {
            return RelatoriosGui.this;
         } 
         return RelatoriosGui.this;
     } 
     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
         if ( 
                  aComponent.equals(jbtnPlanoDeContas)    ||
                  aComponent.equals(jbtnHistoricos)       ||
                  aComponent.equals(jbtnVoltar)           ||
                  aComponent.equals(jbtnDiario)           ||
                  aComponent.equals(jbtnRazao)            ||
                  aComponent.equals(jbtnBalancete)        ||
                  aComponent.equals(jbtnGerarNovoPeriodo) ||
                  aComponent.equals(jbtnBalanco)          ||
                  aComponent.equals(jbtnTermoDeAbertura)  )
         {
            return RelatoriosGui.this;
         } 

         return RelatoriosGui.this;
     }
     public Component getDefaultComponent(Container focusCycleRoot) 
     {
         return RelatoriosGui.this;
     } 
     public Component getLastComponent(Container focusCycleRoot) 
     {
         return RelatoriosGui.this;
     }
     public Component getFirstComponent(Container focusCycleRoot) 
     { 
         return RelatoriosGui.this;
     }
   }
   //=================================================
  //=================================================

// VK_END       jbtnFim             fim()
// VK_PAGE_UP   jbtnSeguinte        seguinte()
// VK_HOME      jbtnInicio          inicio()
// VK_PAGE_DOWN jbtnAnterior        anterior()
// VK_F4        jbtnVoltar          voltar()
// VK_F8        jbtnGravar          gravarLancamento()
// VK_F7        jbtnCancelar        cancelarLancamento()
// VK_F9        jbtnExcluir         excluirLancamento()
// VK_F6        jbtnAlterar         alterarLancamento()
// VK_F5        jbtnIncluir         incluirLancamento()
// VK_F3        jbtnAchar           Achar() 
// VK_F2        jbtnConsultarConta  consultarContas()

//  .jbtnPlanoDeContas    F2
//  .jbtnHistoricos       F3
//  .jbtnVoltar           F4
//  .jbtnDiario           F5
//  .jbtnRazao            F6
//  .jbtnBalancete        F7
//  .jbtnGerarNovoPeriodo F8
//  .jbtnBalanco          F9
//  .jbtnTermoDeAbertura  F10



  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if( 
              keyCode == KeyEvent.VK_F2)  {planoDeContas()   ; }   
      else if(keyCode == KeyEvent.VK_F3)  {historicos()      ; }
      else if(keyCode == KeyEvent.VK_F4)  {voltar()          ; }
      else if(keyCode == KeyEvent.VK_F5)  {diario()          ; }
      else if(keyCode == KeyEvent.VK_F6)  {razao()           ; }
      else if(keyCode == KeyEvent.VK_F7)  {balancete()       ; }
      else if(keyCode == KeyEvent.VK_F8)  {gerarNovoPeriodo(); }
      else if(keyCode == KeyEvent.VK_F9)  {balanco()         ; }
      else if(keyCode == KeyEvent.VK_F10) {termoDeAbertura() ; }
    }
    public void keyReleased(KeyEvent event)
    {
    }

    public void keyTyped(KeyEvent event)
    {
    }

  } //Fim class KeyHandler

  //-------------------------------------------------------------------
  //  jbtnPlanoDeContas    F2
  public void planoDeContas()
  {
     //JOptionPane.showMessageDialog(RelatoriosGui.this, "Apertou F2");   
     //new RelatorioPlanoDeContasGui(conn);
     new RelatorioPlanoDeContasGui(RelatoriosGui.this, "Relatorio Plano De Contas", "Versao JDialog", conn); 
  }
  //-------------------------------------------------------------------
  //  jbtnHistoricos       F3
  public void historicos()
  {
     //JOptionPane.showMessageDialog(RelatoriosGui.this, "Apertou F3");   
     //new RelatorioHistoricosGui(conn);
     new RelatorioHistoricosGui(RelatoriosGui.this, "Relatorio Historicos", "Versao JDialog", conn); 
  }
  //-------------------------------------------------------------------
  //  jbtnVoltar           F4
  public void voltar()
  {
    dispose(); //System.exit(0); //
  }
  //-------------------------------------------------------------------
  //  jbtnDiario           F5
  public void diario()
  {
     //JOptionPane.showMessageDialog(RelatoriosGui.this, "Apertou F5");   
     //new RelatorioDiarioGui(conn);
     new RelatorioDiarioGui(RelatoriosGui.this, "Relatorio Diario", "Versao JDialog", conn); 
  }
  //-------------------------------------------------------------------
  //  jbtnRazao            F6
  public void razao()
  {
     //JOptionPane.showMessageDialog(RelatoriosGui.this, "Apertou F6");   
     //new RelatorioRazaoGui(conn); 
     //new RelatorioRazaoGui(RelatoriosGui.this, "Relatorio Razao", "Versao JDialog", conn); 
     new RelatorioRazaoGui(RelatoriosGui.this, "Relatorio Razao","Versao JDialog", conn);

  }
  //-------------------------------------------------------------------
  //  jbtnBalancete        F7
  public void balancete()
  {
     //JOptionPane.showMessageDialog(RelatoriosGui.this, "Apertou F7");   
     //new RelatorioBalanceteGui(conn); 
     new RelatorioBalanceteGui(RelatoriosGui.this, "Relatorio Balancete", "Versao JDialog", conn); 
  }
  //-------------------------------------------------------------------
  //  jbtnGerarNovoPeriodo F8
  public void gerarNovoPeriodo()
  {
     //JOptionPane.showMessageDialog(RelatoriosGui.this, "Apertou F8");   
     //new GerarDadosBasicosGui(conn, strInicioPeriodo, strFimPeriodo);
     System.out.println("RelatoriosGui->gerarNovoPeriodo strInicioPeriodo "+ strInicioPeriodo + " strFimPeriodo " + strFimPeriodo + "<==========<<"); 
     new GerarDadosBasicosGui(RelatoriosGui.this, "Gerar Dados B�sicos", "Versao JDialog", conn,strInicioPeriodo, strFimPeriodo); 
  }
  //-------------------------------------------------------------------
  //  jbtnBalanco          F9
  public void balanco()
  {
     //JOptionPane.showMessageDialog(RelatoriosGui.this, "Apertou F9");
     //new RelatorioBalancoGui(conn); 
     new RelatorioBalancoGui(RelatoriosGui.this, "Relatorio Balanco", "Versao JDialog", conn); 
  }
  //-------------------------------------------------------------------
  //  jbtnTermoDeAbertura  F10
  public void termoDeAbertura()
  {
     //JOptionPane.showMessageDialog(RelatoriosGui.this, "Apertou F10");   
     //new RelatorioTermoDeAberturaGui(conn);
     new RelatorioTermoDeAberturaGui(RelatoriosGui.this, "Relatorio Termo De Abertura", "Versao JDialog", conn); 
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



} //Fim class RelatoriosGui
//