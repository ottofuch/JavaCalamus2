package javacalamusteste;

// ParametrosGui  04-02-2006 Dialog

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


  jtxfEmpresa
  jtxfEndereco
  jtxfCEP
  jtxfCidade
  jtxfEstado
  jtxfCNPJ
  jtxfInscricaoEstadual
  jtxfInscricaoMunicipal
  jtxfJuntaComercial

 */

public class ParametrosGui extends JDialog //JFrame 
{
  JPanel contentPane;
  JLabel jlblEmpresa = new JLabel();
  JLabel jlblEndereco = new JLabel();
  JLabel jlblCEP = new JLabel();
  JLabel jlblCidade = new JLabel();
  JLabel jlblEstado = new JLabel();
  JLabel jlblCNPJ = new JLabel();
  JLabel jlblInscricaoEstadual = new JLabel();
  JLabel jlblInscricaoMunicipal = new JLabel();
  JLabel jlblJuntaComercial = new JLabel();
  JTextField jtxfEmpresa = new JTextField();
  JTextField jtxfEndereco = new JTextField();
  JTextField jtxfCEP = new JTextField();
  JTextField jtxfCidade = new JTextField();
  JTextField jtxfEstado = new JTextField();
  JTextField jtxfCNPJ = new JTextField();
  JTextField jtxfInscricaoEstadual = new JTextField();
  JTextField jtxfInscricaoMunicipal = new JTextField();
  JTextField jtxfJuntaComercial = new JTextField();
  JPanel jPanel1 = new JPanel();
  Border border1;
  JButton jbtnVoltar = new JButton();
  JButton jbtnCancelar = new JButton();
  JButton jbtnGravar = new JButton();
  JButton jbtnIncluirOuAlterar = new JButton();
  JPanel jpnlStatus = new JPanel();
  Border border2;
  JLabel jlblStatus = new JLabel();

  int intStatus          = 0; //0 = Inativo | 1 = Incluindo ou  Alterando

  private Action IncluirOuAlterar = new IncluirOuAlterar();
  private Action Gravar           = new Gravar();
  private Action Cancelar         = new Cancelar();
  private Action Voltar           = new Voltar();

  String strConsultaSQL = "";
  int intPosicao = 0;

  //ParamFixosTableData frame = new ParamFixosTableData();
  ParamFixosTableData m_ParamFixData = new ParamFixosTableData();

  Connection conn = null;
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy; 

  //===================================================
  public ParametrosGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarParametrosGui(conn); 
  }
  //------------------------------------------------------
  public ParametrosGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarParametrosGui(conn); 
  }
  //------------------------------------------------------
  //ParametrosGui(JavaCalamusTeste.this, "Parametros", "Versao JDialog", conn);
  //-------------------------------------------------------
  public ParametrosGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarParametrosGui(conn); 
  }
  //--------------------------------------------------------
  public ParametrosGui(JDialog f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarParametrosGui(); 
  }
  //=================== executarParametrosGui com con ==================-
  public void executarParametrosGui(Connection con) 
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
  } //Fim executarParametrosGui com con
  //=====================================================
  //=============== executarParametrosGui sem con =====================
  public void executarParametrosGui() 
  {
    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    newPolicy = new MyOwnFocusTraversalPolicy();

    KeyHandler listener = new KeyHandler();
    this.addKeyListener(listener);
    this.setFocusable(true);

    try 
    {
      //---------------------- Acessando o Firebird -----------------------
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
  } //Fim executarParametrosGui sem con 
  //=====================================================

  //---------------------------------------------------
  private void jbInit() throws Exception  
  {
    int intErro = 0;

    contentPane = (JPanel) this.getContentPane();
    border1 = BorderFactory.createLineBorder(SystemColor.controlText,1);
    border2 = BorderFactory.createLineBorder(SystemColor.controlText,1);

    jlblEmpresa.setText("Empresa   F12");
    jlblEmpresa.setBounds(new Rectangle(42, 36, 107, 15));
    jlblEmpresa.setFont(new java.awt.Font("Dialog", 0, 11));

    contentPane.setLayout(null);

    this.setSize(new Dimension(648, 442));
    this.setTitle("Parametros 04-02-2006 Dialog");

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


    jlblEndereco.setText("Endere�o");
    jlblEndereco.setBounds(new Rectangle(42, 66, 87, 15));
    jlblEndereco.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblCEP.setText("CEP");
    jlblCEP.setBounds(new Rectangle(41, 96, 115, 15));
    jlblCEP.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblCidade.setText("Cidade");
    jlblCidade.setBounds(new Rectangle(42, 124, 126, 15));
    jlblCidade.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblEstado.setText("Estado");
    jlblEstado.setBounds(new Rectangle(44, 149, 34, 15));
    jlblEstado.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblCNPJ.setText("CNPJ");
    jlblCNPJ.setBounds(new Rectangle(44, 181, 125, 15));
    jlblCNPJ.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblInscricaoEstadual.setText("Inscri��o Estadual");
    jlblInscricaoEstadual.setBounds(new Rectangle(44, 207, 130, 15));
    jlblInscricaoEstadual.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblInscricaoMunicipal.setText("Inscri��o Municipal");
    jlblInscricaoMunicipal.setBounds(new Rectangle(45, 232, 132, 15));
    jlblInscricaoMunicipal.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblJuntaComercial.setText("Junta Comercial");
    jlblJuntaComercial.setBounds(new Rectangle(42, 261, 127, 15));
    jlblJuntaComercial.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfEmpresa.setText("Empresa");
    jtxfEmpresa.setBounds(new Rectangle(180, 39, 387, 21));
    jtxfEmpresa.setMaximumSize(new Dimension(40, 21));
    jtxfEmpresa.setPreferredSize(new Dimension(40, 21));


    jtxfEndereco.setText("Endere�o");
    jtxfEndereco.setBounds(new Rectangle(180, 68, 388, 21));
    jtxfEndereco.setMaximumSize(new Dimension(40, 21));
    jtxfEndereco.setPreferredSize(new Dimension(40, 21));


    jtxfCEP.setText("0000-00");
    jtxfCEP.setBounds(new Rectangle(179, 95, 89, 21));
    jtxfCEP.setMaximumSize(new Dimension(20, 21));
    jtxfCEP.setPreferredSize(new Dimension(20, 21));


    jtxfCidade.setText("Cidade");
    jtxfCidade.setBounds(new Rectangle(180, 122, 289, 21));
    jtxfCidade.setMaximumSize(new Dimension(20, 21));
    jtxfCidade.setPreferredSize(new Dimension(20, 21));


    jtxfEstado.setText("Estado");
    jtxfEstado.setBounds(new Rectangle(181, 150, 36, 21));
    jtxfEstado.setMaximumSize(new Dimension(2, 21));
    jtxfEstado.setPreferredSize(new Dimension(2, 21));


    jtxfCNPJ.setText("CNPJ");
    jtxfCNPJ.setBounds(new Rectangle(182, 177, 175, 21));
    jtxfCNPJ.setMaximumSize(new Dimension(20, 21));
    jtxfCNPJ.setPreferredSize(new Dimension(20, 21));


    jtxfInscricaoEstadual.setText("Inscri��o Estadual");
    jtxfInscricaoEstadual.setBounds(new Rectangle(182, 203, 175, 21));
    jtxfInscricaoEstadual.setMaximumSize(new Dimension(20, 21));
    jtxfInscricaoEstadual.setPreferredSize(new Dimension(20, 21));

    jtxfInscricaoMunicipal.setText("Inscri��o Municipal");
    jtxfInscricaoMunicipal.setBounds(new Rectangle(183, 231, 173, 21));
    jtxfInscricaoMunicipal.setMaximumSize(new Dimension(20, 21));
    jtxfInscricaoMunicipal.setPreferredSize(new Dimension(20, 21));

    jtxfJuntaComercial.setText("Junta Comercial");
    jtxfJuntaComercial.setBounds(new Rectangle(184, 259, 282, 21));
    jtxfJuntaComercial.setMaximumSize(new Dimension(30, 21));
    jtxfJuntaComercial.setPreferredSize(new Dimension(30, 21));

    jPanel1.setBorder(border1);
    jPanel1.setBounds(new Rectangle(44, 327, 546, 42));
 
    jbtnIncluirOuAlterar = new JButton(IncluirOuAlterar);
    jbtnIncluirOuAlterar.setText("Incluir ou Alterar F3");
    jbtnIncluirOuAlterar.setFocusable(false);
    jbtnIncluirOuAlterar.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnVoltar = new JButton(Voltar);
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnCancelar = new JButton(Cancelar);
    jbtnCancelar.setText("Cancelar F7");
    jbtnCancelar.setFocusable(false);
    jbtnCancelar.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnGravar = new JButton(Gravar);
    jbtnGravar.setText("Gravar F8");
    jbtnGravar.setFocusable(false);
    jbtnGravar.setFont(new java.awt.Font("Dialog", 0, 11));

    jpnlStatus.setBackground(Color.cyan);
    jpnlStatus.setBorder(border2);
    jpnlStatus.setBounds(new Rectangle(388, 173, 213, 50));
    jpnlStatus.setLayout(null);

    jlblStatus.setFont(new java.awt.Font("Dialog", 1, 18));
    jlblStatus.setHorizontalAlignment(SwingConstants.CENTER);
    jlblStatus.setText("Inativo");
    jlblStatus.setBounds(new Rectangle(19, 17, 174, 17));

    contentPane.add(jlblEmpresa, null);
    contentPane.add(jlblEndereco, null);
    contentPane.add(jlblEstado, null);
    contentPane.add(jlblCNPJ, null);
    contentPane.add(jlblInscricaoEstadual, null);
    contentPane.add(jtxfEmpresa, null);
    contentPane.add(jtxfEndereco, null);
    contentPane.add(jtxfCEP, null);
    contentPane.add(jlblCEP, null);
    contentPane.add(jtxfCidade, null);
    contentPane.add(jlblCidade, null);
    contentPane.add(jtxfEstado, null);
    contentPane.add(jtxfCNPJ, null);
    contentPane.add(jtxfInscricaoEstadual, null);
    contentPane.add(jtxfInscricaoMunicipal, null);
    contentPane.add(jlblInscricaoMunicipal, null);
    contentPane.add(jtxfJuntaComercial, null);
    contentPane.add(jlblJuntaComercial, null);
    contentPane.add(jPanel1, null);
    jPanel1.add(jbtnIncluirOuAlterar, null);
    jPanel1.add(jbtnGravar, null);
    jPanel1.add(jbtnCancelar, null);
    jPanel1.add(jbtnVoltar, null);
    contentPane.add(jpnlStatus, null);
    jpnlStatus.add(jlblStatus, null);

    bloquearCampos();

    //this.setVisible(true);

    //-----------------------------------------------------------
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar();
        //dispose(); //System.exit(0); 
      } 
    });
    //--------------------------------------
    jbtnCancelar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         cancelar();
      } 
    });
    //--------------------------------------
    jbtnGravar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         gravar();
      } 
    });
    //--------------------------------------
    jbtnIncluirOuAlterar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         incluirOuAlterar();
      } 
    });
    //--------------------------------------

    UCalamGeral calamgeral = new UCalamGeral();
    //..........................................
    intErro = retrieveDataParametrosFixos();
    if(intErro > 0)
    {
      JOptionPane.showMessageDialog(null,calamgeral.textoDeErro(intErro));
    }
    else
    {
       //...........................................
       intPosicao = 0;
       //...............................................
       ParamFixosData h = (ParamFixosData)m_ParamFixData.getPosicaoAt(intPosicao); 
       //----------------------------------------------
       jtxfEmpresa.setText(h.getNOMEEMPRESA());
       jtxfEndereco.setText(h.getENDERECO());
       jtxfCEP.setText(h.getCEP());
       jtxfCidade.setText(h.getCIDADE());
       jtxfEstado.setText(h.getESTADO());
       jtxfCNPJ.setText(h.getCNPJ());
       jtxfInscricaoEstadual.setText(h.getINSCRICAOESTADUAL());
       jtxfInscricaoMunicipal.setText(h.getINSCRICAOMUNICIPAL());
       jtxfJuntaComercial.setText(h.getJUNTACOMERCIAL());
       //...............................................
    } //Fim intErro == 0
    String strPosicao = "";
    //.................................................

    this.setVisible(true);

  } //Fim jbInit


  //--------------------------------------------------------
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
          ParametrosGui d = new ParametrosGui(f, "Parametros",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

    //new ParametrosGui();
  }
  //---------------------------------------------------
  //public void retrieveDataParametrosFixos()
  public int retrieveDataParametrosFixos()
  {
    int intErro = 0;  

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


   //----------------------------------------------------
   UParamFix paramfix = new UParamFix();
   if(paramfix.contarLinhasTabelaParamFix(conn) < 1)
   {
     //"60. A Tabela ParametrosFixos est� vazia"
     //JOptionPane.showMessageDialog(null,"A tabela ParametrosFixos est� vazia");
     intErro = 60;
     return intErro;
   }
   //----------------------------------------------------

         strConsultaSQL = "SELECT * from ParametrosFixos";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_ParamFixData.retrieveDataParamFixosLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(null, " ** Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         //JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "Ponto 3" , "Error", JOptionPane.ERROR_MESSAGE);

     return intErro;

  }
  //---------------------------------------------------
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
         if(aComponent.equals(jtxfEmpresa))
         {
            return jtxfEndereco;
         } 
         if(aComponent.equals(jtxfEndereco))
         {
            return jtxfCEP;
         } 
         if(aComponent.equals(jtxfCEP))
         {
            return jtxfCidade;
         } 
         if(aComponent.equals(jtxfCidade))
         {
            return jtxfEstado;
         } 
         if(aComponent.equals(jtxfEstado))
         {
            return jtxfCNPJ;
         } 
         if(aComponent.equals(jtxfCNPJ))
         {
            return jtxfInscricaoEstadual;
         } 
         if(aComponent.equals(jtxfInscricaoEstadual))
         {
            return jtxfInscricaoMunicipal;
         } 
         if(aComponent.equals(jtxfInscricaoMunicipal))
         {
            return jtxfJuntaComercial;
         } 
         if(aComponent.equals(jtxfJuntaComercial))
         {
            return ParametrosGui.this;
         } 
         if(
             aComponent.equals(jbtnIncluirOuAlterar) || // F3
             aComponent.equals(jbtnVoltar)           || // F4
             aComponent.equals(jbtnCancelar)         || // F7
             aComponent.equals(jbtnGravar)              // F8
          )
        {
           return ParametrosGui.this;
        } 
        return ParametrosGui.this;
     } 

/*
  jtxfEmpresa
  jtxfEndereco
  jtxfCEP
  jtxfCidade
  jtxfEstado
  jtxfCNPJ
  jtxfInscricaoEstadual
  jtxfInscricaoMunicipal
  jtxfJuntaComercial

  jbtnIncluirOuAlterar F3
  jbtnVoltar           F4
  jbtnCancelar         F7
  jbtnGravar           F8
*/

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
         if(aComponent.equals(jtxfEmpresa))
         {
            return ParametrosGui.this;
         } 
         if(aComponent.equals(jtxfEndereco))
         {
            return jtxfEmpresa;
         } 
         if(aComponent.equals(jtxfCEP))
         {
            return jtxfEndereco;
         } 
         if(aComponent.equals(jtxfCidade))
         {
            return jtxfCEP;
         } 
         if(aComponent.equals(jtxfEstado))
         {
            return jtxfCidade;
         } 
         if(aComponent.equals(jtxfCNPJ))
         {
            return jtxfEstado;
         } 
         if(aComponent.equals(jtxfInscricaoEstadual))
         {
            return jtxfCNPJ;
         } 
         if(aComponent.equals(jtxfInscricaoMunicipal))
         {
            return jtxfInscricaoEstadual;
         } 
         if(aComponent.equals(jtxfJuntaComercial))
         {
            return jtxfInscricaoMunicipal;
         } 
         if(
             aComponent.equals(jbtnIncluirOuAlterar) || // F3
             aComponent.equals(jbtnVoltar)           || // F4
             aComponent.equals(jbtnCancelar)         || // F7
             aComponent.equals(jbtnGravar)              // F8
          )
        {
           return ParametrosGui.this;
        } 
        return ParametrosGui.this;
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
       return ParametrosGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return jtxfJuntaComercial; 
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
         return jtxfEmpresa;
     }

   }

  //=================================================
  //=================================================


  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if(    
              keyCode == KeyEvent.VK_F3)   {incluirOuAlterar(); } 
      else if(keyCode == KeyEvent.VK_F4)   {voltar()              ; }
      else if(keyCode == KeyEvent.VK_F7)   {cancelar()        ; }
      else if(keyCode == KeyEvent.VK_F8)   {gravar()          ; }
      else if(keyCode == KeyEvent.VK_F12)  {focalizarEmpresa()    ; }
    }
    public void keyReleased(KeyEvent event)
    {
    }
    public void keyTyped(KeyEvent event)
    {
    }
  } //Fim class KeyHandler

//  jbtnIncluirOuAlterar F3
//  jbtnVoltar           F4
//  jbtnCancelar         F7
//  jbtnGravar           F8
//                       F12   focalizarEmpresa()

  //-------------------------------------------------------------------
  //                  F3
  public void incluirOuAlterar()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F3" );
    // ------------ ver se h� opera��o em curso ----------------
    if(intStatus > 0)
    {
      JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
      return;
    }
    //------------- 
    intStatus = 1; //0 = Inativo | 1 = Incluindo ou  Alterando
    jtxfEmpresa.requestFocus();
    jpnlStatus.setBackground(Color.green); //cyan); //.setOpaque(true); 
    jlblStatus.setText("Incluindo/Alterando");
    jlblStatus.setFont(new java.awt.Font("Dialog", 1, 18));
    jlblStatus.setHorizontalAlignment(SwingConstants.CENTER);
    desBloquearCampos();
  }
  //-------------------------------------------------------------------
  //  jbtnVoltar               F4
  public void voltar()
  {
    if(intStatus > 0)
    {
      JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
      return;
    }
    //------------- 
    intStatus = 0; //0 = Inativo | 1 = Incluindo ou  Alterando

    dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //                      F7
  public void cancelar()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F7" );
    intStatus = 0; //0 = Inativo | 1 = Incluindo ou  Alterando
    jlblStatus.setFont(new java.awt.Font("Dialog", 1, 18));
    jlblStatus.setHorizontalAlignment(SwingConstants.CENTER);
    jlblStatus.setText("Inativo");
    jpnlStatus.setBackground(Color.cyan); //.setOpaque(true); 
    bloquearCampos();
  }
  //-------------------------------------------------------------------  
  //                     F8
  public void gravar()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F8" );
    if(intStatus < 1)
    {
      JOptionPane.showMessageDialog(null,"Nenhuma opera��o est� em curso", "Display",JOptionPane.PLAIN_MESSAGE);
      return;
    }
    //------------- conferir tamanho dos campos da tela --------
    String strErroNoComprimento = "";

    if(jtxfEmpresa.getText().trim().length() > 40)
    {
       strErroNoComprimento = strErroNoComprimento + "Empresa (40)\n";
    }
    if(jtxfEndereco.getText().trim().length() > 40)
    {
       strErroNoComprimento = strErroNoComprimento + "Endereco (40)\n";
    }
    if(jtxfCEP.getText().trim().length() > 20)
    {
       strErroNoComprimento = strErroNoComprimento + "CEP (20)\n";
    }
    if(jtxfCidade.getText().trim().length() > 20)
    {
       strErroNoComprimento = strErroNoComprimento + "Cidade (20)\n";
    }
    if(jtxfEstado.getText().trim().length() > 2)
    {
       strErroNoComprimento = strErroNoComprimento + "Estado (2)\n";
    }
    if(jtxfCNPJ.getText().trim().length() > 20)
    {
       strErroNoComprimento = strErroNoComprimento + "CNPJ (20)\n";
    }
    if(jtxfInscricaoEstadual.getText().trim().length() > 20)
    {
       strErroNoComprimento = strErroNoComprimento + "Inscricao Estadual (20)\n";
    }
    if(jtxfInscricaoMunicipal.getText().trim().length() > 20)
    {
       strErroNoComprimento = strErroNoComprimento + "Inscricao Municipal (20)\n";
    }
    if(jtxfJuntaComercial.getText().trim().length() > 30)
    {
       strErroNoComprimento = strErroNoComprimento + "JuntaComercial (30)\n ";
    }
    if(strErroNoComprimento.trim().length() > 0)
    {
       JOptionPane.showMessageDialog(ParametrosGui.this, "Erro no comprimento de texto\n(valores m�ximos entre par�nteses):\n" + strErroNoComprimento, "Error", JOptionPane.ERROR_MESSAGE);         
       return;
    }
    //------------- contar Linhas na tabela ParametrosFixos ---- 
    try
    {
        conn = SelectApp.connect();
    }
    catch(Exception ex)
    {
      ex.printStackTrace();
    }
    //----------------------------------------------------------
    UCalamGeral calamgeral = new UCalamGeral();
    UParamFix   paramfix   = new UParamFix();
    long lngContagemDeRegistros = 0;
    lngContagemDeRegistros = paramfix.contarLinhasTabelaParamFix(conn);
    int intI    = 0;
    int intErro = 0;

    if(lngContagemDeRegistros ==  0)
    {
      intI = 0;
    }
    else
    {
      if(lngContagemDeRegistros ==  1)
      { 
        intI = 1; 
      }
      else
      {
        intI = 2;
      }
    }

    JOptionPane.showMessageDialog(ParametrosGui.this,"intI: " + intI);

    switch(intI)
    {
      case 0: //A tabela ParametrosFixos est� vazia. Incluir Um Registro
        //-----------------------------------------

        intErro = paramfix.incluirRegistroLancamentos(conn,
             jtxfEmpresa.getText().trim()           ,
             jtxfEndereco.getText().trim()          ,
             jtxfCEP.getText().trim()               ,
             jtxfCidade.getText().trim()            ,
             jtxfEstado.getText().trim()            ,
             jtxfCNPJ.getText().trim()              ,
             jtxfInscricaoEstadual.getText().trim() ,
             jtxfInscricaoMunicipal.getText().trim(),
             jtxfJuntaComercial.getText().trim()    );
        if(intErro > 0)
        {
          JOptionPane.showMessageDialog(ParametrosGui.this, calamgeral.textoDeErro(intErro), "Error", JOptionPane.ERROR_MESSAGE);     
          return;
        } 

        //-----------------------------------------
        break;
      case 1: //A tabela ParametrosFixos tem um registro. Alterar o Registro
        //-----------------------------------------

        intErro =  paramfix.alterarRegistroEmParamFix(conn,
             jtxfEmpresa.getText().trim()           ,
             jtxfEndereco.getText().trim()          ,
             jtxfCEP.getText().trim()               ,
             jtxfCidade.getText().trim()            ,
             jtxfEstado.getText().trim()            ,
             jtxfCNPJ.getText().trim()              ,
             jtxfInscricaoEstadual.getText().trim() ,
             jtxfInscricaoMunicipal.getText().trim(),
             jtxfJuntaComercial.getText().trim()    );
        if(intErro > 0)
        {
          JOptionPane.showMessageDialog(ParametrosGui.this, calamgeral.textoDeErro(intErro), "Error", JOptionPane.ERROR_MESSAGE);     
          return;
        } 

        //-----------------------------------------
        break;
      case 2: //A tabela ParametrosFixos tem mais do que Um registro, o que n�o � permitido.
        JOptionPane.showMessageDialog(ParametrosGui.this, "A tabela ParametrosFixos s� pode ter um registro\nmas est� com " + lngContagemDeRegistros + " registros", "Error", JOptionPane.ERROR_MESSAGE);     
        return;
    }

    // refrescar tela

    intStatus = 0; //0 = Inativo | 1 = Incluindo ou  Alterando
    jlblStatus.setFont(new java.awt.Font("Dialog", 1, 18));
    jlblStatus.setHorizontalAlignment(SwingConstants.CENTER);
    jlblStatus.setText("Inativo");
    jpnlStatus.setBackground(Color.cyan); //.setOpaque(true); 
    bloquearCampos();
  }
  //-------------------------------------------------------------------
  //                     F12
  public void focalizarEmpresa()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F12" );
    jtxfEmpresa.requestFocus();
  }
  //-------------------------------------------------------------------

  //.IncluirOuAlterar
  //.Gravar
  //.Cancelar
  //.Voltar

  //=================================================
  //              A
  public class IncluirOuAlterar extends AbstractAction 
  {
    public IncluirOuAlterar() 
    {
      putValue(NAME, "Incluir ou Alterar");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_A));
    }
    public void actionPerformed(ActionEvent ae) 
    {
//       incluirOuAlterar();  
    }
  }
  //.......................................................
  //             G
  public class Gravar extends AbstractAction 
  {
    public Gravar() 
    {
      putValue(NAME, "Gravar");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_G));
    }
    public void actionPerformed(ActionEvent ae) 
    {
//      gravar();
    }
  }
  //------------------------------------------------------
  //              C
  public class Cancelar extends AbstractAction 
  {
    public Cancelar() 
    {
      putValue(NAME, "Cancelar");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_C));
    }
    public void actionPerformed(ActionEvent ae) 
    {
//      cancelar();
    }
  }
  //.......................................................
  //             Voltar
  public class Voltar extends AbstractAction 
  {
    public Voltar() 
    {
      putValue(NAME, "Voltar");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_V));
    }
    public void actionPerformed(ActionEvent ae) 
    {
//      voltar();
    }
  }
  //------------------------------------------------------
  public void bloquearCampos()
  {
    jtxfEmpresa.setEditable(false);
    jtxfEmpresa.setBackground(Color.cyan);

    jtxfEndereco.setEditable(false);
    jtxfEndereco.setBackground(Color.cyan);

    jtxfCEP.setEditable(false);
    jtxfCEP.setBackground(Color.cyan);

    jtxfCidade.setEditable(false);
    jtxfCidade.setBackground(Color.cyan);

    jtxfEstado.setEditable(false);
    jtxfEstado.setBackground(Color.cyan);

    jtxfCNPJ.setEditable(false);
    jtxfCNPJ.setBackground(Color.cyan);

    jtxfInscricaoEstadual.setEditable(false);
    jtxfInscricaoEstadual.setBackground(Color.cyan);

    jtxfInscricaoMunicipal.setEditable(false);
    jtxfInscricaoMunicipal.setBackground(Color.cyan);

    jtxfJuntaComercial.setEditable(false);
    jtxfJuntaComercial.setBackground(Color.cyan);
  }
  //-----------------------------------------------  
  public void desBloquearCampos()
  {

    jtxfEmpresa.setEditable(true);
    jtxfEmpresa.setBackground(Color.white);
    jtxfEmpresa.requestFocus();

    jtxfEndereco.setEditable(true);
    jtxfEndereco.setBackground(Color.white);

    jtxfCEP.setEditable(true);
    jtxfCEP.setBackground(Color.white);

    jtxfCidade.setEditable(true);
    jtxfCidade.setBackground(Color.white);

    jtxfEstado.setEditable(true);
    jtxfEstado.setBackground(Color.white);

    jtxfCNPJ.setEditable(true);
    jtxfCNPJ.setBackground(Color.white);

    jtxfInscricaoEstadual.setEditable(true);
    jtxfInscricaoEstadual.setBackground(Color.white);

    jtxfInscricaoMunicipal.setEditable(true);
    jtxfInscricaoMunicipal.setBackground(Color.white);

    jtxfJuntaComercial.setEditable(true);
    jtxfJuntaComercial.setBackground(Color.white);
  }
  //-----------------------------------------------------
  //===================================================
  public void refrescarTela()
  {

         strConsultaSQL = "SELECT * from ParametrosFixos";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_ParamFixData.retrieveDataParamFixosLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ParametrosGui.this, "Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         //-----------------------------------------------
         //-----------------------------------------------
         //setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         //===============================================
         //...............................................

         intPosicao = 0;
         ParamFixosData ln = (ParamFixosData)m_ParamFixData.getPosicaoAt(intPosicao); 

         //----------------------------------------------
         UCalamGeral calamgeral = new UCalamGeral();

         jtxfEmpresa.setText(ln.getNOMEEMPRESA().toString());   
         jtxfEndereco.setText(ln.getENDERECO().toString());
         jtxfCEP.setText(ln.getCEP().toString());
         jtxfCidade.setText(ln.getCIDADE().toString());
         jtxfEstado.setText(ln.getESTADO().toString());
         jtxfCNPJ.setText(ln.getCNPJ().toString());
         jtxfInscricaoEstadual.setText(ln.getINSCRICAOESTADUAL().toString());
         jtxfInscricaoMunicipal.setText(ln.getINSCRICAOMUNICIPAL().toString());
         jtxfJuntaComercial.setText(ln.getJUNTACOMERCIAL().toString());

         //strDataJava = ln.getDATALANCAM().toString();
         //jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));

         //jtxfClave.setText(ln.getCLAVE().toString());   
         //jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
         //jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
         //jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
         //jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
         //jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
         //jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
         //jtxfValor.setText(ln.getVALORPARTIDA().trim());
         //jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
         //jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
         //jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
         //jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );

         //jtxfProcurar.setText("");
         //...............................................
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         //===============================================
         //===============================================
         //preencherCamposDaTabela(intPosicao);
         //===============================================


  } //Fim refrescarTela

  //-----------------------------------------------------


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