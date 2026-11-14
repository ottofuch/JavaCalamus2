package javacalamusteste;

// FerramentasGui  23-01-2006 JDialog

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
import javax.swing.table.*;

//..............................



/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0


 */

public class FerramentasGui extends JDialog //JFrame 
{
  JPanel contentPane;

  JButton jbtnEncerramentoDoExercicio = new JButton();
  JButton jbtnGerarDadosBasicos = new JButton();
  JButton jbtnCompactarBaseDeDados = new JButton();
  JButton jbtnRepararBaseDeDados = new JButton();
  JButton jbtnExcluirFaixaDeRegistros = new JButton();
  JButton jbtnExcluirRegistrosDeUmPeriodo = new JButton();
  JButton jbtnLancamentosMultiplos = new JButton();
  JButton jbtnEsvaziarTabelaAuxiliar = new JButton();
  JButton jbtnImpressaoEmLinhaDeComando = new JButton();
  JButton jbtnZerarValoresDoPlanoDeContas = new JButton();
  JButton jbtnConferenciasDiversas = new JButton();
  JButton jbtnVoltar = new JButton();

  JPanel jPanel1 = new JPanel();
  Border border1;
  TitledBorder titledBorder1;
  JButton jbtnVerificarCorrespondencia = new JButton();
  JLabel jlblEntreCodigoReduzido = new JLabel();
  JLabel jlblECodigoContabil = new JLabel();

  private Action CompactarBaseDeDados      = new CompactarBaseDeDados();
  private Action RepararBaseDeDados        = new RepararBaseDeDados();
  private Action ImpressaoEmLinhaDeComando = new ImpressaoEmLinhaDeComando();

  String strInicioPeriodo = "";
  String strFimPeriodo    = "";

  Connection conn = null;  
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy;

  //=====================================================
  public FerramentasGui(Frame f, String title, String message,String strPeriodoInicio, String strPeriodoFim) 
  {
     super(f, title, true);
     strMensagem = message;
     strInicioPeriodo = strPeriodoInicio; 
     strFimPeriodo    = strPeriodoFim;
     executarFerramentasGui(conn);
  }
  //-------------------------------------------
  public FerramentasGui(Frame f, String title, String message,Connection con, String strPeriodoInicio, String strPeriodoFim) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     strInicioPeriodo = strPeriodoInicio; 
     strFimPeriodo    = strPeriodoFim;
     executarFerramentasGui(conn);
  }
  //-------------------------------------------
  public FerramentasGui(JDialog f, String title, String message,Connection con, String strPeriodoInicio, String strPeriodoFim) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     strInicioPeriodo = strPeriodoInicio; 
     strFimPeriodo    = strPeriodoFim;
//JOptionPane.showMessageDialog(null, strMensagem);
     executarFerramentasGui(conn);
  }
  //-------------------------------------------
  public void executarFerramentasGui(Connection con) 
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
      //        System.out.println("1. FerramentasGui conec igual null");
      //      }
      //      else
      //      {
      //        System.out.println("2. FerramentasGui conec NOT igual null");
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
      //   System.out.println("FerramentasGui conn diferente de null");
      // }  //fim if..else
      //.................................................
       //...........................................
       //-------------------------------------------------
       //Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
       //Set newForwardKeys = new HashSet(forwardKeys);
       //newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
       //setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
       //this.setFocusTraversalPolicy(newPolicy);
       //...........................................
    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  }


  //==========================================
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();
    border1 = BorderFactory.createLineBorder(SystemColor.controlText,1);
//    titledBorder1 = new TitledBorder(border1," Verificar Correspond�ncia ");
//    titledBorder1 = new TitledBorder(BorderFactory.createLineBorder(SystemColor.controlText,1)," Verificar Correspond�ncia ");
    titledBorder1 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140)),"");

   //.......................................
   this.setSize(new Dimension(586,427)); //735, 427)); //606,
   this.setTitle("Ferramentas 23-01-2006 JDialog");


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
    contentPane.setLayout(null);

    int intDistVertical = 15; 
    int intLinha = 33;
    jbtnEncerramentoDoExercicio.setBounds(new Rectangle(42, intLinha, 207, 25));
    jbtnEncerramentoDoExercicio.setMargin(new Insets(2, 1, 2, 1));
    jbtnEncerramentoDoExercicio.setText("Encerramento do Exercicio F2");
    jbtnEncerramentoDoExercicio.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnEncerramentoDoExercicio.setFocusable(false); 

    intLinha += 25 + intDistVertical;
    jbtnGerarDadosBasicos.setBounds(new Rectangle(42, intLinha , 207, 25));
    jbtnGerarDadosBasicos.setMargin(new Insets(2, 1, 2, 1));
    jbtnGerarDadosBasicos.setText("Gerar Novo Periodo F3");
    jbtnGerarDadosBasicos.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnGerarDadosBasicos.setFocusable(false); 

    intLinha += 25 + intDistVertical;
  jbtnCompactarBaseDeDados = new JButton(CompactarBaseDeDados);
    jbtnCompactarBaseDeDados.setBounds(new Rectangle(42, intLinha, 207, 25));
    jbtnCompactarBaseDeDados.setMargin(new Insets(2, 1, 2, 1));
    //jbtnCompactarBaseDeDados.setText("Compactar Base de Dados");
    jbtnCompactarBaseDeDados.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnCompactarBaseDeDados.setFocusable(true); //(false); 

    intLinha += 25 + intDistVertical;
  jbtnRepararBaseDeDados = new JButton(RepararBaseDeDados);
    jbtnRepararBaseDeDados.setBounds(new Rectangle(42, intLinha, 207, 25));
    jbtnRepararBaseDeDados.setMargin(new Insets(2, 1, 2, 1));
    //jbtnRepararBaseDeDados.setText("Reparar Base de Dados");
    jbtnRepararBaseDeDados.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnRepararBaseDeDados.setFocusable(false); 

  //jbtnCompactarBaseDeDados         C
  //jbtnRepararBaseDeDados           R
  //jbtnImpressaoEmLinhaDeComando    I

    intLinha += 25 + intDistVertical;
    jbtnExcluirFaixaDeRegistros.setBounds(new Rectangle(42, intLinha, 207, 25));
    jbtnExcluirFaixaDeRegistros.setMargin(new Insets(2, 1, 2, 1));
    jbtnExcluirFaixaDeRegistros.setText("Excluir Faixa de Registros F9");
    jbtnExcluirFaixaDeRegistros.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnExcluirFaixaDeRegistros.setFocusable(false); 

    intLinha += 25 + intDistVertical;
    jbtnExcluirRegistrosDeUmPeriodo.setBounds(new Rectangle(42, intLinha, 207, 25));
    jbtnExcluirRegistrosDeUmPeriodo.setMargin(new Insets(2, 1, 2, 1));
    jbtnExcluirRegistrosDeUmPeriodo.setText("Excluir Registros de um Periodo  F10");
    jbtnExcluirRegistrosDeUmPeriodo.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnExcluirRegistrosDeUmPeriodo.setFocusable(false); 

    intLinha += 25 + intDistVertical;
    jbtnLancamentosMultiplos.setBounds(new Rectangle(42, intLinha, 207, 25));
    jbtnLancamentosMultiplos.setMargin(new Insets(2, 1, 2, 1));
    jbtnLancamentosMultiplos.setText("Lancamentos Multiplos F5");
    jbtnLancamentosMultiplos.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnLancamentosMultiplos.setFocusable(false); 

    intLinha = 33;                                                       
    jbtnEsvaziarTabelaAuxiliar.setBounds(new Rectangle(306, intLinha, 207, 25));
    jbtnEsvaziarTabelaAuxiliar.setMargin(new Insets(2, 1, 2, 1));
    jbtnEsvaziarTabelaAuxiliar.setText("Esvaziar Tabela Auxiliar F6");
    jbtnEsvaziarTabelaAuxiliar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnEsvaziarTabelaAuxiliar.setFocusable(false); 

    intLinha += 25 + intDistVertical;
  jbtnImpressaoEmLinhaDeComando = new JButton(ImpressaoEmLinhaDeComando);
    jbtnImpressaoEmLinhaDeComando.setBounds(new Rectangle(306, intLinha /*74*/, 207, 25));
    jbtnImpressaoEmLinhaDeComando.setMargin(new Insets(2, 1, 2, 1));
    jbtnImpressaoEmLinhaDeComando.setText("Impressao em Linha de Comando");
    jbtnImpressaoEmLinhaDeComando.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnImpressaoEmLinhaDeComando.setFocusable(false); 

    intLinha += 25 + intDistVertical;
    jPanel1.setBorder(titledBorder1);
    jPanel1.setBounds(new Rectangle(288, intLinha, 245, 105 /*119*/ ));
    jPanel1.setFont(new java.awt.Font("Dialog", 0, 11));
    jPanel1.setLayout(null);

    intLinha += 105 + intDistVertical;
    jbtnZerarValoresDoPlanoDeContas.setBounds(new Rectangle(306, intLinha /*243*/ , 207, 25));
    jbtnZerarValoresDoPlanoDeContas.setMargin(new Insets(2, 1, 2, 1));
    jbtnZerarValoresDoPlanoDeContas.setText("Zerar Valores do Plano de Contas F11");
    jbtnZerarValoresDoPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnZerarValoresDoPlanoDeContas.setFocusable(false); 

    intLinha += 25 + intDistVertical;
    jbtnConferenciasDiversas.setBounds(new Rectangle(306, intLinha /*284*/ , 207, 25));
    jbtnConferenciasDiversas.setMargin(new Insets(2, 1, 2, 1));
    jbtnConferenciasDiversas.setText("Conferencias Diversas F8");
    jbtnConferenciasDiversas.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnConferenciasDiversas.setFocusable(false); 

    int intPosicao = (frameSize.width / 2) - (118 / 2);
    intLinha += 25 + (intDistVertical * 2);

    jbtnVoltar.setBounds(new Rectangle(intPosicao, intLinha /*339*/ , 118, 25)); 
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar.setFocusable(false); 

    jbtnVerificarCorrespondencia.setBounds(new Rectangle(18, 59 /*66*/, 207, 25));
    jbtnVerificarCorrespondencia.setMargin(new Insets(2, 1, 2, 1));
    jbtnVerificarCorrespondencia.setText("Verificar Correspondencia F7");
    jbtnVerificarCorrespondencia.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVerificarCorrespondencia.setFocusable(false); 

    jlblEntreCodigoReduzido.setText("Verificar Correspond�ncia entre C�digo");
    jlblEntreCodigoReduzido.setBounds(new Rectangle(27, 15 /*22*/, 200 /*130*/, 15));
    jlblEntreCodigoReduzido.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblECodigoContabil.setIconTextGap(4);
    jlblECodigoContabil.setText("Reduzido e C�digo Cont�bil");
    jlblECodigoContabil.setBounds(new Rectangle(27, 35 /*42*/, 137, 14));
    jlblECodigoContabil.setFont(new java.awt.Font("Dialog", 0, 11));

    contentPane.add(jbtnEsvaziarTabelaAuxiliar, null);
    contentPane.add(jbtnZerarValoresDoPlanoDeContas, null);
    contentPane.add(jbtnConferenciasDiversas, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jbtnImpressaoEmLinhaDeComando, null);

    jPanel1.add(jlblEntreCodigoReduzido, null);
    jPanel1.add(jlblECodigoContabil, null);
    jPanel1.add(jbtnVerificarCorrespondencia, null);

    contentPane.add(jbtnEncerramentoDoExercicio, null);
    contentPane.add(jbtnGerarDadosBasicos, null);
    contentPane.add(jbtnCompactarBaseDeDados, null);
    contentPane.add(jbtnRepararBaseDeDados, null);
    contentPane.add(jbtnExcluirFaixaDeRegistros, null);
    contentPane.add(jbtnExcluirRegistrosDeUmPeriodo, null);
    contentPane.add(jbtnLancamentosMultiplos, null);
    contentPane.add(jPanel1, null);

    //this.setVisible(true);

    //....................... F4 ................
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()    //new ActionListener() // Voltar  Button1
    {
      public void actionPerformed(ActionEvent ev)
      {
         voltar();
         //dispose(); //System.exit(0); // 
      } 
    });
    //........................ F7 ...............
    jbtnVerificarCorrespondencia.addActionListener(new java.awt.event.ActionListener()    //new ActionListener() // Voltar  Button1
    {
      public void actionPerformed(ActionEvent ev)
      {
         verificarCorrespondencia();
      } 
    });

    //........................ F6 ...............
    jbtnEsvaziarTabelaAuxiliar.addActionListener(new java.awt.event.ActionListener()    //new ActionListener() // Voltar  Button1
    {
      public void actionPerformed(ActionEvent ev)
      {
         esvaziarTabelaAuxiliar();
      } 
    });
    //........................ F2 ...............
    jbtnEncerramentoDoExercicio.addActionListener(new java.awt.event.ActionListener()    //new ActionListener() // Voltar  Button1
    {
      public void actionPerformed(ActionEvent ev)
      {
         encerramentoDoExercicio();
         //  new EncerramentoDoExercicioGui();
      } 
    });
    //........................ F3 ...............
    jbtnGerarDadosBasicos.addActionListener(new java.awt.event.ActionListener()    //new ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         gerarDadosBasicos();  
         // new GerarDadosBasicosGui(); 
      }
    });
    //........................ F9 ...............
    jbtnExcluirFaixaDeRegistros.addActionListener(new java.awt.event.ActionListener()    //new ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
        excluirFaixaDeRegistros();
         // new ExcluirFaixaDeRegistrosPorClavesGui(); 
      }
    });
    //........................ F5 ...............
    jbtnLancamentosMultiplos.addActionListener(new java.awt.event.ActionListener()    //new ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
        lancamentosMultiplos();
        //new LancamentoMultiploAuxiliarGui(conn); 
      }
    });
    //........................ F8 ...............
    jbtnConferenciasDiversas.addActionListener(new java.awt.event.ActionListener()    //new ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         conferenciasDiversas();    
         //new ConferenciasDiversasGui(); 
      }
    });
    //........................ F10 ...............
    jbtnExcluirRegistrosDeUmPeriodo.addActionListener(new java.awt.event.ActionListener()    //new ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
        excluirRegistrosDeUmPeriodo() ;
        // new ExcluirRegistrosDeumPeriodoGui() ; 
      }
    });
    //........................ F11 ................
    jbtnZerarValoresDoPlanoDeContas.addActionListener(new java.awt.event.ActionListener()    //new ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      { 
        zerarValoresDoPlanoDeContas();
      }
    });
    //.............................................
    this.setVisible(true);

  } //Fim Init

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
      //UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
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
          //FerramentasGui d = new FerramentasGui(f, "FerramentasGui","Versao JDialog", con);
          //FerramentasGui ferramentas = new FerramentasGui(con, "01.08.2000", "31.08.2000");           
          FerramentasGui ferramentas = new FerramentasGui(f, "FerramentasGui","Versao JDialog",con, "01.08.2000", "31.08.2000");           
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................
    //FerramentasGui frame = new FerramentasGui("01.10.2000", "31.10.2000");
    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //frame.setVisible(true);

  }



  //==================================================================

  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 
       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if (
              aComponent.equals(jbtnEncerramentoDoExercicio)     || // F2
              aComponent.equals(jbtnGerarDadosBasicos)           || // F3
              aComponent.equals(jbtnVoltar)                      || // F4
              aComponent.equals(jbtnLancamentosMultiplos)        || // F5
              aComponent.equals(jbtnEsvaziarTabelaAuxiliar)      || // F6
              aComponent.equals(jbtnVerificarCorrespondencia)    || // F7
              aComponent.equals(jbtnConferenciasDiversas)        || // F8
              aComponent.equals(jbtnExcluirFaixaDeRegistros)     || // F9
              aComponent.equals(jbtnExcluirRegistrosDeUmPeriodo) || // F10
              aComponent.equals(jbtnZerarValoresDoPlanoDeContas) || // F11
              aComponent.equals(jbtnCompactarBaseDeDados)        || // Alt+C
              aComponent.equals(jbtnRepararBaseDeDados)          || // Alt+R
              aComponent.equals(jbtnImpressaoEmLinhaDeComando)      // Alt+I
            )
         {
            return FerramentasGui.this;
         } 

         return FerramentasGui.this;
     } 

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
         if (
              aComponent.equals(jbtnEncerramentoDoExercicio)     || // F2
              aComponent.equals(jbtnGerarDadosBasicos)           || // F3
              aComponent.equals(jbtnVoltar)                      || // F4
              aComponent.equals(jbtnLancamentosMultiplos)        || // F5
              aComponent.equals(jbtnEsvaziarTabelaAuxiliar)      || // F6
              aComponent.equals(jbtnVerificarCorrespondencia)    || // F7
              aComponent.equals(jbtnConferenciasDiversas)        || // F8
              aComponent.equals(jbtnExcluirFaixaDeRegistros)     || // F9
              aComponent.equals(jbtnExcluirRegistrosDeUmPeriodo) || // F10
              aComponent.equals(jbtnZerarValoresDoPlanoDeContas) || // F11
              aComponent.equals(jbtnCompactarBaseDeDados)        || // Alt+C
              aComponent.equals(jbtnRepararBaseDeDados)          || // Alt+R
              aComponent.equals(jbtnImpressaoEmLinhaDeComando)      // Alt+I
            )
         {
            return FerramentasGui.this;
         } 

         return FerramentasGui.this;
     }
     public Component getDefaultComponent(Container focusCycleRoot) 
     {
        return FerramentasGui.this;
     } 
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return FerramentasGui.this;
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
       return FerramentasGui.this; 
     }
   }


  //=================================================
  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if(     keyCode == KeyEvent.VK_F2)  {encerramentoDoExercicio()    ; }   
      else if(keyCode == KeyEvent.VK_F3)  {gerarDadosBasicos()          ; }
      else if(keyCode == KeyEvent.VK_F4)  {voltar()                     ; }
      else if(keyCode == KeyEvent.VK_F5)  {lancamentosMultiplos()       ; }
      else if(keyCode == KeyEvent.VK_F6)  {esvaziarTabelaAuxiliar()     ; }
      else if(keyCode == KeyEvent.VK_F7)  {verificarCorrespondencia()   ; }
      else if(keyCode == KeyEvent.VK_F8)  {conferenciasDiversas()       ; }
      else if(keyCode == KeyEvent.VK_F9)  {excluirFaixaDeRegistros()    ; }
      else if(keyCode == KeyEvent.VK_F10) {excluirRegistrosDeUmPeriodo(); }
      else if(keyCode == KeyEvent.VK_F11) {zerarValoresDoPlanoDeContas(); }
      else if(keyCode == KeyEvent.VK_F12) {jbtnCompactarBaseDeDados.requestFocus();}
    }
    public void keyReleased(KeyEvent event)
    {
    }

    public void keyTyped(KeyEvent event)
    {
    }

  } //Fim class KeyHandler

/*
  ..jbtnEncerramentoDoExercicio      F2
  ..jbtnGerarDadosBasicos            F3
  ..jbtnVoltar                       F4
  ..jbtnLancamentosMultiplos         F5
  ..jbtnEsvaziarTabelaAuxiliar       F6
  ..jbtnVerificarCorrespondencia     F7
  ..jbtnConferenciasDiversas         F8
  ..jbtnExcluirFaixaDeRegistros      F9
  ..jbtnExcluirRegistrosDeUmPeriodo  F10
  ..jbtnZerarValoresDoPlanoDeContas  F11
  jbtnCompactarBaseDeDados         C
  jbtnRepararBaseDeDados           R
  jbtnImpressaoEmLinhaDeComando    I

*/


  //-------------------------------------------------------------------
  //                F2
  public void encerramentoDoExercicio()
  {
    //JOptionPane.showMessageDialog(null, "apertou F2");
    new EncerramentoDoExercicioGui(FerramentasGui.this,"Encerramento do Exercicio","Versao JDialog"); //,conn);
  }
  //-------------------------------------------------------------------
  //                    F3
  public void gerarDadosBasicos()
  {
    //JOptionPane.showMessageDialog(null, "apertou F3");
    //new GerarDadosBasicosGui(conn, strInicioPeriodo, strFimPeriodo); 
    new GerarDadosBasicosGui(FerramentasGui.this, "Gerar Dados B�sicos", "Versao JDialog", conn, strInicioPeriodo, strFimPeriodo); 
  }
  //-------------------------------------------------------------------
  //                   F4
  public void voltar()
  {
    dispose();  //System.exit(0);
  }
  //-------------------------------------------------------------------
  //               F5
  public void lancamentosMultiplos()
  {
    //JOptionPane.showMessageDialog(null, "apertou F5");
    //new LancamentoMultiploAuxiliarGui(conn); 
    new LancamentoMultiploAuxiliarGui(FerramentasGui.this,"Lancamentos Multiplos","Versao JDialog"); //,conn);
  }
  //-------------------------------------------------------------------
  //                 F6
  public void esvaziarTabelaAuxiliar()
  {

    //JOptionPane.showMessageDialog(null, "apertou F6");
    //----------------------------------------------
    if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
             "Deseja mesmo esvaziar a Tabela Auxiliar de Lan�amentos?",
              "Decis�o de Esvaziar", //null, //BOX_TITLE,
              JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
    {
       return;
    }
    //-------------------------------------------------------
    int intErro = 0;
    UCalamGeral calamgeral = new UCalamGeral();
    ULancamAux  lancamaux  = new ULancamAux();

    intErro = lancamaux.esvaziarTabelaAuxiliar(); //conn);
    if(intErro > 0)
    {
       JOptionPane.showMessageDialog(FerramentasGui.this,calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
       return;
    }

  }
  //-------------------------------------------------------------------
  //                 F7
  public void verificarCorrespondencia()
  {
    //JOptionPane.showMessageDialog(null, "apertou F7");
    ULancamentos lancamentos = new ULancamentos();
    UCalamGeral  calamgeral  = new UCalamGeral();
    String strErro = "";

    strErro = lancamentos.VerificarCorrespondenciaCodReduzidoCodContabil(conn);
    if(strErro.trim().equals("Sem Erros") == false)
    {
      JOptionPane.showMessageDialog(FerramentasGui.this,strErro , "Erro", JOptionPane.ERROR_MESSAGE);
    }
    else
    {
      //JOptionPane.showMessageDialog(FerramentasGui.this,strErro , "Mensagem", JOptionPane.PLAIN_MESSAGE);
      JOptionPane.showMessageDialog(null, strErro);
    }
  }
  //-------------------------------------------------------------------
  //                 F8
  public void conferenciasDiversas()
  {
    //JOptionPane.showMessageDialog(null, "apertou F8");
    //new ConferenciasDiversasGui(conn);
    new ConferenciasDiversasGui(FerramentasGui.this,"Conferencias Diversas Gui","Versao JDialog");     //,conn);
  }
  //-------------------------------------------------------------------
  //                 F9
  public void excluirFaixaDeRegistros()
  {
    //JOptionPane.showMessageDialog(null, "apertou F9");
    // new ExcluirFaixaDeRegistrosPorClavesGui(conn);
    new ExcluirFaixaDeRegistrosPorClavesGui(FerramentasGui.this,"Excluir Faixa De Registros Por Claves","Versao JDialog",conn); 
  }
  //-------------------------------------------------------------------
  //                 F10
  public void excluirRegistrosDeUmPeriodo()
  {
    //JOptionPane.showMessageDialog(null, "apertou F10");
    new ExcluirRegistrosDeumPeriodoGui(FerramentasGui.this,"Excluir Registros De um Periodo","Versao JDialog",conn); 
  }
  //-------------------------------------------------------------------
  //                 F11
  public void zerarValoresDoPlanoDeContas() //zerarTodosOsCampos()
  {
    //JOptionPane.showMessageDialog(null, "apertou F11");
    //----------------------------------------------
    if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
             "Deseja mesmo zerar todos campos de valor/ne de data da tabela do Plano de Contas?",
              "Decis�o de Zerar", //null, //BOX_TITLE,
              JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
    {
       return;
    }
    //-------------------------------------------------------
    int intErro = 0;
    UCalamGeral calamgeral = new UCalamGeral();
    UPlanoContas  planodecontas  = new UPlanoContas();

    intErro = planodecontas.zerarTodosCamposDeValorDoPlanoDeContas(conn);
    if(intErro > 0)
    {
       JOptionPane.showMessageDialog(FerramentasGui.this,calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);
       return;
    }

  }
  //-------------------------------------------------------------------


  //====================== Alt + Tecla ==============
  public class CompactarBaseDeDados extends AbstractAction 
  {
    public CompactarBaseDeDados() 
    {
      putValue(NAME, "Compactar Base de Dados");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_C));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      JOptionPane.showMessageDialog(null, "Esta operaaoo e executada em programa auxiliar de manutencao");      //Apertou Alt+C");
    }
  }
  //------------------------------------------------
  public class RepararBaseDeDados extends AbstractAction 
  {
    public RepararBaseDeDados() 
    {
      putValue(NAME, "Reparar Base de Dados");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_R));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      JOptionPane.showMessageDialog(null, "Esta operacao e executada em programa auxiliar de manutencao");    //Apertou Alt+R");
    }
  }
  //-------------------------------------------------
  public class ImpressaoEmLinhaDeComando extends AbstractAction 
  {
    public ImpressaoEmLinhaDeComando() 
    {
      putValue(NAME, "Impress�o em Linha de Comando");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_I));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      JOptionPane.showMessageDialog(null, "Prov�velmente desnecess�rio - poder� ser eliminado"); //Apertou Alt+I");

    }
  }
  //-------------------------------------------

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
