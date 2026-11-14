package javacalamusteste;

//HistoricosGui //28-01-2006 Dialog

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;
import java.sql.*;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 *
 * public class HistoricosGui extends JFrame
 *   public HistoricosGui()
 *   private void jbInit() throws Exception
 *   jbtnVoltar.addActionListener(new ActionListener()
 *   jbtnMostarHistoricos.addActionListener(new ActionListener()
 *   jbtnExecutaPesquisa.addActionListener(new ActionListener()
 *   jbtnAchar.addActionListener(new ActionListener()
 *   jbtnInicio.addActionListener(new java.awt.event.ActionListener()
 *   jbtnFim.addActionListener(new java.awt.event.ActionListener()
 *   jbtnAnterior.addActionListener(new java.awt.event.ActionListener()
 *   jbtnSeguinte.addActionListener(new java.awt.event.ActionListener()
 *   protected void processWindowEvent(WindowEvent e)
 *   public static void main(String[] args)
 *   public void retrieveDataHistoricos()
 *   public void retrieveDataHistoricosLTD( String strConsultaSQL ) throws SQLException, ClassNotFoundException
 *   void leArquivoIni() throws IOException
 *
 *class Historicos
 *   public Historicos(int intCodigoHistorico, String strTextoHistorico)
 *   public int getCodigo()
 *   public String getTexto()
 *
 */

public class HistoricosGui extends JDialog //JFrame
{
  //--------------------------------------------
  String strConsultaSQL  = "";
  int intPosicao         = 0;
  String nomeArq         = "JavaCalamus.ini";
  String nomeServidor    = "";
  String caminhoBD       = "";
  int    CODIGOHISTORICO = 0;
  String TEXTOHISTORICO  = "";
  //--------------------------------------------

  //String strConsultaSQL  = "";
  int    intPosicaoAnt   = 0;
  int    intPosicaoPosInclusao = 0;

  int    MAX             = 0;
  int    COUNT           = 0;

  int intCodigoHistoricoSeguinte = 0;
  int intStatus          = 0; //0 = Inativo | 1 = Incluindo | 2 = Alterando

  //----------------------------------------------

  JPanel contentPane;
  JLabel jlblCodigoDoHistorico    = new JLabel();
  JTextField jtxfCodigoHistorico  = new JTextField();
  JLabel jlblTextoDoHistorico     = new JLabel();
  JTextField jtxfTextoDoHistorico = new JTextField();
  JPanel jpnlStatus               = new JPanel();
  Border border1;
  Border border2;
  JPanel jpnlProcurar     = new JPanel();
  Border border3;
  JPanel jpnlNavegar      = new JPanel();
  JPanel jpnlOperacoes    = new JPanel();
  JLabel jlblStatus       = new JLabel();
  JButton jbtnFim         = new JButton();
  JButton jbtnSeguinte    = new JButton();
  JButton jbtnInicio      = new JButton();
  JButton jbtnAnterior    = new JButton();
  JButton jbtnVoltar      = new JButton();
  JButton jbtnCancelar    = new JButton();
  JButton jbtnExcluir     = new JButton();
  JButton jbtnGravar      = new JButton();
  JButton jbtnAlterar     = new JButton();
  JButton jbtnIncluir     = new JButton();
  JTextField jtxfProcurar = new JTextField();
  JButton jbtnAchar       = new JButton();
  JLabel jlblOpcoes       = new JLabel();
  Border border4;
  TitledBorder titledBorder1;
  JButton jbtnMostarHistoricos = new JButton();

  HistoricosTableData m_HistoricosData; 

  Connection conn = null;
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy; 
  //private Action MostrarPlanoContas = new MostrarPlanoContas();

  //====================================================
  public HistoricosGui(Frame f, String title, String message)
  {
     super(f, title, true);
     strMensagem = message;
     executarHistoricosGui(conn);
  }
  //---------------------------------------------------
  public HistoricosGui(Frame f, String title, String message, Connection con)
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarHistoricosGui(conn);
  }
  //---------------------------------------------------
  public HistoricosGui(JDialog f, String title, String message, Connection con)
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarHistoricosGui(conn);
  }
  //----------------------------------------------------
  public void executarHistoricosGui(Connection con)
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
        ativarConexaoFirebird();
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
  }

  //=================================================== 

  //Component initialization
  private void jbInit() throws Exception
  {

    m_HistoricosData = new HistoricosTableData();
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
//    this.setLocation(100,100); //(screenSize.width - frameSize.width) / 2, (screenSize.height - frameSize.height) / 2);
    this.setLocation(650,350); 
    this.setSize(606, 550); //460);

    //.......................................

    contentPane = (JPanel) this.getContentPane();
    border1 = BorderFactory.createLineBorder(SystemColor.controlText,1);
    border2 = BorderFactory.createLineBorder(SystemColor.controlText,1);
    border3 = new TitledBorder(BorderFactory.createLineBorder(SystemColor.controlText,1)," Procurar ");
    border4 = BorderFactory.createLineBorder(Color.black,2);
    titledBorder1 = new TitledBorder(border4,"Opera��es");
    jlblCodigoDoHistorico.setText("C�digo do Hist�rico");
    jlblCodigoDoHistorico.setBounds(new Rectangle(46, 29, 120 /*100*/, 15));
    contentPane.setLayout(null);

    this.setSize(new Dimension(620 /*591*/, 376));
    this.setTitle("Historicos 28-01-2006 Dialog");

    jtxfCodigoHistorico.setText("");
    jtxfCodigoHistorico.setEditable(false);
    jtxfCodigoHistorico.setBounds(new Rectangle( 163 , 26, 57, 21));
    jtxfCodigoHistorico.setBackground(Color.orange);



    jbtnMostarHistoricos.setBounds(new Rectangle(385, 27, 171 /*151*/, 25));
    jbtnMostarHistoricos.setMargin(new Insets(2, 1, 2, 1));
    jbtnMostarHistoricos.setRolloverEnabled(false);
    jbtnMostarHistoricos.setText("Mostrar Hist�ricos F10");
    jbtnMostarHistoricos.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnMostarHistoricos.setFocusable(false);

    jlblTextoDoHistorico.setText("Texto do Hist�rico");
    jlblTextoDoHistorico.setBounds(new Rectangle( 44, 68, 104 /*94*/, 15));
    jlblTextoDoHistorico.setFont(new java.awt.Font("Dialog", 0, 12));

    jtxfTextoDoHistorico.setBounds(new Rectangle( 164 /*154*/, 66, 393, 21));
    jtxfTextoDoHistorico.setEditable(false);
    jtxfTextoDoHistorico.setBackground(Color.cyan);


    jpnlStatus.setBackground(Color.cyan); //.setOpaque(true);
    jpnlStatus.setBorder(BorderFactory.createLineBorder(Color.black));
    jpnlStatus.setBounds(new Rectangle(114, 117, 139, 39));
    jpnlStatus.setLayout(null);
    jpnlProcurar.setBackground(new Color(105, 144, 146));
    jpnlProcurar.setBorder(border3);
    jpnlProcurar.setBounds(new Rectangle(392, 106, 130, 101));
    jpnlProcurar.setLayout(null);
    jpnlNavegar.setBackground(new Color(158, 164, 0));
    jpnlNavegar.setBorder(titledBorder1);
    jpnlNavegar.setBounds(new Rectangle(17 /*27*/, 262, 580/*552*/, 71));
    jpnlNavegar.setLayout(null);
    jpnlOperacoes.setBackground(Color.lightGray);
    jpnlOperacoes.setBorder(BorderFactory.createLineBorder(Color.black));
    jpnlOperacoes.setBounds(new Rectangle(66, 205,228, 38));
    jpnlOperacoes.setLayout(null);

    jlblStatus.setFont(new java.awt.Font("Dialog", 1, 18));
    jlblStatus.setHorizontalAlignment(SwingConstants.CENTER);
    jlblStatus.setText("Inativo");
    //jlblStatus.setOpaque(true); 
    jlblStatus.setBounds(new Rectangle(16, 11, 100, 15));
    //.setFont(new java.awt.Font("Dialog", 0, 12));


    jbtnFim.setBounds(new Rectangle(162, 6, 47, 25));
    jbtnFim.setMargin(new Insets(2, 1, 2, 1));
    jbtnFim.setText(">>");
    jbtnFim.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnFim.setFocusable(false);

    jbtnSeguinte.setBounds(new Rectangle(116, 6, 41, 25));
    jbtnSeguinte.setMargin(new Insets(2, 1, 2, 1));
    jbtnSeguinte.setText(">");
    jbtnSeguinte.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnSeguinte.setFocusable(false);

    jbtnInicio.setBounds(new Rectangle(18, 6, 47, 25));
    jbtnInicio.setMargin(new Insets(2, 1, 2, 1));
    jbtnInicio.setText("<<");
    jbtnInicio.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnInicio.setFocusable(false);

    jbtnAnterior.setBounds(new Rectangle(70, 6, 41, 25));
    jbtnAnterior.setMargin(new Insets(2, 1, 2, 1));
    jbtnAnterior.setText("<");
    jbtnAnterior.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnAnterior.setFocusable(false);

    jbtnVoltar.setBounds(new Rectangle(471, 26, 79, 25));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnVoltar.setFocusable(false);

    jbtnCancelar.setBounds(new Rectangle(373, 26, 93, 25));
    jbtnCancelar.setMargin(new Insets(2, 1, 2, 1));
    jbtnCancelar.setText("Cancelar F7");
    jbtnCancelar.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnCancelar.setFocusable(false);

    jbtnExcluir.setBounds(new Rectangle(287, 26, 81, 25));
    jbtnExcluir.setMargin(new Insets(2, 1, 2, 1));
    jbtnExcluir.setText("Excluir F9");
    jbtnExcluir.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnExcluir.setFocusable(false);

    jbtnGravar.setBounds(new Rectangle(199, 26, 83, 25));
    jbtnGravar.setMargin(new Insets(2, 1, 2, 1));
    jbtnGravar.setText("Gravar F8");
    jbtnGravar.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnGravar.setFocusable(false);

    jbtnAlterar.setBounds(new Rectangle(111, 26, 83, 25));
    jbtnAlterar.setMargin(new Insets(2, 1, 2, 1));
    jbtnAlterar.setText("Alterar F6");
    jbtnAlterar.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnAlterar.setFocusable(false);

    jbtnIncluir.setBounds(new Rectangle(29, 26, 77, 25));
    jbtnIncluir.setMargin(new Insets(2, 1, 2, 1));
    jbtnIncluir.setText("Incluir F5");
    jbtnIncluir.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnIncluir.setFocusable(false);

    jtxfProcurar.setText(" ");
    jtxfProcurar.setBounds(new Rectangle(41, 26, 48, 21));
    jtxfProcurar.setEditable(true);
    jtxfProcurar.setBackground(Color.white);

    jbtnAchar.setBounds(new Rectangle(29, 60, 73, 25));
    jbtnAchar.setMargin(new Insets(2, 1, 2, 1));
    jbtnAchar.setText("Achar F3");
    jbtnAchar.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnAchar.setFocusable(false);

    jlblOpcoes.setHorizontalAlignment(SwingConstants.CENTER);
    jlblOpcoes.setText("Home       PgDwn       PgUp        End");
    jlblOpcoes.setVerticalTextPosition(javax.swing.SwingConstants.CENTER);
    jlblOpcoes.setBounds(new Rectangle(64, 184, 222, 14));
    jlblOpcoes.setFont(new java.awt.Font("Dialog", 0, 12));

    //jbtnMostarHistoricos.setBounds(new Rectangle(317, 20, 216, 28));
    //jbtnMostarHistoricos.setText("Mostrar Hist�ricos F10");
    jpnlOperacoes.add(jbtnInicio, null);
    jpnlOperacoes.add(jbtnAnterior, null);
    jpnlOperacoes.add(jbtnSeguinte, null);
    jpnlOperacoes.add(jbtnFim, null);
    contentPane.add(jpnlNavegar, null);
    jpnlNavegar.add(jbtnIncluir, null);
    jpnlNavegar.add(jbtnAlterar, null);
    jpnlNavegar.add(jbtnGravar, null);
    jpnlNavegar.add(jbtnExcluir, null);
    jpnlNavegar.add(jbtnCancelar, null);
    jpnlNavegar.add(jbtnVoltar, null);
    contentPane.add(jlblOpcoes, null);
    jpnlProcurar.add(jtxfProcurar, null);
    jpnlProcurar.add(jbtnAchar, null);
    contentPane.add(jbtnMostarHistoricos, null);
    contentPane.add(jpnlStatus, null);
    jpnlStatus.add(jlblStatus, null);
    contentPane.add(jpnlOperacoes, null);
    contentPane.add(jlblTextoDoHistorico, null);
    contentPane.add(jtxfTextoDoHistorico, null);
    contentPane.add(jtxfCodigoHistorico, null);
    contentPane.add(jlblCodigoDoHistorico, null);
    contentPane.add(jpnlProcurar, null);

    //this.setVisible(true);

    //-----------------------------------------------------------
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener() //ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar();  
      }
    });
    //--------------------------------------
    //..................................
    jbtnMostarHistoricos.addActionListener(new java.awt.event.ActionListener() //ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {
        mostarHistoricos();        
      }
    });
    //..................................
    //..................................

    jbtnAchar.addActionListener(new java.awt.event.ActionListener() //ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {
         achar();           
       }
     });



    //====================================================
    //.......................................

   jbtnInicio.addActionListener(new java.awt.event.ActionListener()
   {
      public void actionPerformed(ActionEvent evt)
      {
        inicio(); 
      }
   });
   //---------------------------------------------------
   jbtnFim.addActionListener(new java.awt.event.ActionListener()
   {
     public void actionPerformed(ActionEvent evt)
     {
        fim();
     }
   });
   //----------------------------
   jbtnAnterior.addActionListener(new java.awt.event.ActionListener()
   {
     public void actionPerformed(ActionEvent evt)
     {
        anterior();
     }
   });
   //---------------------------------------------
   jbtnSeguinte.addActionListener(new java.awt.event.ActionListener()
   {
      public void actionPerformed(ActionEvent evt)
      {
        seguinte(); 
      }
    });
    //.......................................
    //=====================================================
      //==================== jbtnIncluir ====================
 
       jbtnIncluir.addActionListener(new java.awt.event.ActionListener()
       {
          public void actionPerformed(ActionEvent evt)
          {  
              incluir();
          }
       });
       //..................... fim Incluir ......................


       //====================== Alterar ========================
       jbtnAlterar.addActionListener(new java.awt.event.ActionListener()
       {
           public void actionPerformed(ActionEvent evt)
           {  
             alterar();
         }
       });
       //-------------------- fim Alterar -----------------------
       //===================== Gravar ===========================
       jbtnGravar.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent evt)
         {  
            gravar();
         }
       });
       //.................... fim Gravar .........................

       //====================== Excluir ==========================
       jbtnExcluir.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent evt)
         {
            excluir();
         }
      });

       //....................... fim Excluir .....................

       //==================== Cancelar ===========================
       jbtnCancelar.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent evt)
         {  
            cancelar();
         }
      });

      //..................... fim Cancelar ........................

      //====================================================
      //###########################################################
      UHistoricos historicos = new UHistoricos();
      HistoricosDados historicDados = new  HistoricosDados();
      if(historicos.contarLinhasTabelaHistoricos(conn) < 1)
      {
        JOptionPane.showMessageDialog(null,"A tabela Historicos est� vazia");
      }
      else
      {
        //..........................................
        //strConsultaSQL = "Select * from historicos";
        //retrieveDataHistoricos();
        //...........................................
        intPosicao = 1;
        //int    intCodigoHistorico = 0;
        //String strCodigoHistorico = "";
        //String strTextoHistorico  = "";
        //...............................................
        //HistoricosData h = (HistoricosData)m_HistoricosData.getPosicaoAt(intPosicao); 
        historicDados = historicos.consultIdEmUmReg(intPosicao);
        //----------------------------------------------
        //jtxfCodigoHistorico.setText(strCodigoHistorico.valueOf(h.getCodigo()));
        //jtxfTextoDoHistorico.setText(h.getTexto() );
        jtxfCodigoHistorico.setText( Integer. toString(historicDados.getCodigohistorico()));  //strCodigoHistorico.valueOf(h.getCodigo()));
        jtxfTextoDoHistorico.setText(historicDados.getTextohistorico());    //h.getTexto() );
        //...............................................
        //String strPosicao = "";
        //..........................................
      }
      this.setFocusTraversalPolicy(newPolicy);

      //###########################################################

      this.setVisible(true);

  }  // fim init

  //====================== Rotinas Auxiliares =====================

    public int  acharPosicao(int intPosicaoPosExclusao)
    {
           // . . . . . . . . . . . . . . . . . . . . . .
           Enumeration enumer = m_HistoricosData.m_vector.elements();
           int    intCodigoHistorico = 0;
           int    intH = 0;
           String strCodigoHistorico = "";
           String strTextoHistorico  = "";
           //...............................................
           int intIteracoes = 0;

           while(enumer.hasMoreElements())
           {
              enumer.nextElement();
 //             Historicos h = (Historicos)m_HistoricosData.m_vector.get(intIteracoes);
 //             if(h.getCodigo() == intPosicaoPosExclusao)
 //             {
 //               return  intIteracoes;
 //             }
 //             intIteracoes += 1;
           }
           //==================================================
           return -1; // intIteracoes;

    }
  //====================== Fim Rotinas Auxiliares =================




  //------------------------------------
  //Overridden so we can exit when window is closed
  protected void processWindowEvent(WindowEvent e)
  {
    super.processWindowEvent(e);
    if (e.getID() == WindowEvent.WINDOW_CLOSING)
    {
      dispose(); //System.exit(0);
    }
  }

     //=========================================================

  public void ativarConexaoFirebird() //Connection con)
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
     finally {
			if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
		}
     //--------------------------------------------------------

  } //Fim ativarConexaoFirebird



  //============================================================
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
          HistoricosGui d = new HistoricosGui(f, "Historicos",
                                  "Versao JDialog", con); 
       }
    });
     f.pack();
     f.setVisible(true);
     f.setLocationRelativeTo(null);
    //.........................................

    //new HistoricosGui();
  }  //----------------------------------------------------------
  //---------------------------------------------------
  public void bloquearCampos()
  {
    jtxfTextoDoHistorico.setEditable(false);
    jtxfTextoDoHistorico.setBackground(Color.cyan);

    jtxfProcurar.setEditable(true);
    jtxfProcurar.setBackground(Color.white);

  }
  
  public void desBloquearCampos()
  {
    jtxfTextoDoHistorico.setEditable(true);
    jtxfTextoDoHistorico.setBackground(Color.white);

    jtxfProcurar.setEditable(false);
    jtxfProcurar.setBackground(Color.cyan);
  }
  //-----------------------------------------------




  public void retrieveDataHistoricos()
  {
         strConsultaSQL = "SELECT * from Historicos";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           //m_data.retrieveDataPCLTD(strConsultaSQL);
           m_HistoricosData.retrieveDataHistoricosLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(null, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         //JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "Ponto 3" , "Error", JOptionPane.ERROR_MESSAGE);

  }
  //


 //............................................



  //============================================================================

  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 

       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {

         if(
            aComponent.equals(jtxfCodigoHistorico ) ||
            aComponent.equals(jtxfTextoDoHistorico) ||
            aComponent.equals(jtxfProcurar        ) ||
            aComponent.equals(jbtnFim             ) ||
            aComponent.equals(jbtnSeguinte        ) ||
            aComponent.equals(jbtnInicio          ) ||
            aComponent.equals(jbtnAnterior        ) ||
            aComponent.equals(jbtnVoltar          ) ||
            aComponent.equals(jbtnCancelar        ) ||
            aComponent.equals(jbtnExcluir         ) ||
            aComponent.equals(jbtnGravar          ) ||
            aComponent.equals(jbtnAlterar         ) ||
            aComponent.equals(jbtnIncluir         ) ||
            aComponent.equals(jtxfProcurar        ) ||
            aComponent.equals(jbtnAchar           ) ||
            aComponent.equals(jbtnMostarHistoricos) )
         {
           return HistoricosGui.this;
         }

         return jtxfTextoDoHistorico; 

     } 

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
         if ( 
            aComponent.equals(jtxfCodigoHistorico ) ||
            aComponent.equals(jtxfTextoDoHistorico) ||
            aComponent.equals(jtxfProcurar        ) ||
            aComponent.equals(jbtnFim             ) ||
            aComponent.equals(jbtnSeguinte        ) ||
            aComponent.equals(jbtnInicio          ) ||
            aComponent.equals(jbtnAnterior        ) ||
            aComponent.equals(jbtnVoltar          ) ||
            aComponent.equals(jbtnCancelar        ) ||
            aComponent.equals(jbtnExcluir         ) ||
            aComponent.equals(jbtnGravar          ) ||
            aComponent.equals(jbtnAlterar         ) ||
            aComponent.equals(jbtnIncluir         ) ||
            aComponent.equals(jtxfProcurar        ) ||
            aComponent.equals(jbtnAchar           ) ||
            aComponent.equals(jbtnMostarHistoricos) )
         {
           return HistoricosGui.this;
         }
         return jtxfTextoDoHistorico; 
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
           return HistoricosGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
           return jtxfTextoDoHistorico;
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
           return jtxfTextoDoHistorico;
     }

   }

  //=================================================
//  jbtnInicio           Home
//  jbtnSeguinte         Page Up
//  jbtnAnterior         Page Down
//  jbtnFim              End     
//  jbtnAchar            F3
//  jbtnVoltar           F4
//  jbtnIncluir          F5
//  jbtnAlterar          F6
//  jbtnCancelar         F7
//  jbtnGravar           F8
//  jbtnExcluir          F9
//  jbtnMostarHistoricos F10



  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      //JOptionPane.showMessageDialog(null,"Algo foi digitado " );

      if(     keyCode == KeyEvent.VK_F3)  {achar()             ; }
      else if(keyCode == KeyEvent.VK_F4)  {voltar()            ; }
      else if(keyCode == KeyEvent.VK_F5)  {incluir()           ; }
      else if(keyCode == KeyEvent.VK_F6)  {alterar()           ; }
      else if(keyCode == KeyEvent.VK_F7)  {cancelar()          ; }   
      else if(keyCode == KeyEvent.VK_F8)  {gravar()            ; }
      else if(keyCode == KeyEvent.VK_F9)  {excluir()           ; }
      else if(keyCode == KeyEvent.VK_F10) {mostarHistoricos()  ; }
      else if(keyCode == KeyEvent.VK_PAGE_UP)   {seguinte()    ; }
      else if(keyCode == KeyEvent.VK_PAGE_DOWN) {anterior()    ; }
      else if(keyCode == KeyEvent.VK_HOME)      {inicio()      ; }
      else if(keyCode == KeyEvent.VK_END)       {fim()         ; }
    }
    public void keyReleased(KeyEvent event)
    {
    }

    public void keyTyped(KeyEvent event)
    {
    }

  } //Fim class KeyHandler

  //-------------------------------------------------------------------
  //  jbtnAcharCodigoReduzido F2 
  public void achar()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

         UHistoricos historicos = new UHistoricos();
         if(historicos.contarLinhasTabelaHistoricos(conn) < 1)
         {
           JOptionPane.showMessageDialog(null,"A tabela Historicos est� vazia");
           return;
         }
         Enumeration enumer = m_HistoricosData.getElementos();   
         int    intCodigoHistorico = 0;
         int    intH = 0;
         String strCodigoHistorico = "";
         String strTextoHistorico  = "";

         //...............................................
         int    intCodigo = 0;
         String strCodigo;
         strCodigo = jtxfProcurar.getText();
         strCodigo = strCodigo.trim();
         jtxfProcurar.setText(strCodigo);

         UCalamGeral calamGeral = new UCalamGeral();

         if(calamGeral.verSeStringSoTemNumeros(jtxfProcurar.getText())== true)
         {
         }
         else
         {
            JOptionPane.showMessageDialog(HistoricosGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
            return;
         }
         intCodigo = Integer.parseInt(strCodigo);
         if(intCodigo <= 0)
         {
           JOptionPane.showMessageDialog(HistoricosGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
           return;
         }
         //----------------------------------------------
         if(intCodigo > m_HistoricosData.getRowCount() ) //m_vector.size() )
         {
           JOptionPane.showMessageDialog(HistoricosGui.this, "C�digo n�o encontrado" , "Error", JOptionPane.ERROR_MESSAGE);
           return;
         }
         //-------------------------------------------------------
         int intIteracoes = 0;
         while(enumer.hasMoreElements())
         {
           enumer.nextElement();
//           HistoricosData h = (HistoricosData)m_HistoricosData.getPosicaoAt(intIteracoes);
//
//           if(h.getCodigo().intValue() ==  Integer.parseInt(jtxfProcurar.getText()))
//           {
              break;
//           }

//           intIteracoes += 1;
         }
         //==================================================
         intPosicao =  intIteracoes;
         //JOptionPane.showMessageDialog(null, "Ponto Alfa: " + intPosicao); // , "Error", JOptionPane.ERROR_MESSAGE);

 //        HistoricosData h = (HistoricosData)m_HistoricosData.getPosicaoAt(intPosicao);
         //----------------------------------------------
//         jtxfCodigoHistorico.setText(strCodigoHistorico.valueOf(h.getCodigo()));
//         jtxfTextoDoHistorico.setText(h.getTexto() );
         //...............................................
         String strPosicao = "";
         //jtxfRegistroNumero.setText(strPosicao.valueOf(intPosicao));
         //==================================================
  
  } //Fim achar
  //----------------------------------------------------------------
  //----------------------------------------------------------------
  //  jbtnVoltar              F4
  public void voltar()
  {
        if(intStatus > 0)
        {
          JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
          return;
        }
        dispose(); 
  }
  //----------------------------------------------------------
  //  jbtnInicio              Home
  public void inicio()
  {
        if(intStatus > 0)
        {
          JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
          return;
        }
        UHistoricos historicos = new UHistoricos();
        HistoricosDados historicDados = new  HistoricosDados();
        if(historicos.contarLinhasTabelaHistoricos(conn) < 1)
        {
          JOptionPane.showMessageDialog(null,"A tabela Historicos est� vazia");
          return;
        }
        intPosicao = 1;
        int    intCodigoHistorico = 0;
        String strCodigoHistorico = "";
        String strTextoHistorico  = "";
        //...............................................
        //HistoricosData h = (HistoricosData)m_HistoricosData.getPosicaoAt(intPosicao);
        historicDados = historicos.consultIdEmUmReg(intPosicao);
        //----------------------------------------------
        //jtxfCodigoHistorico.setText(strCodigoHistorico.valueOf(h.getCodigo()));
        //jtxfTextoDoHistorico.setText(h.getTexto() );
        jtxfCodigoHistorico.setText( Integer. toString(historicDados.getCodigohistorico()));  //strCodigoHistorico.valueOf(h.getCodigo()));
        jtxfTextoDoHistorico.setText(historicDados.getTextohistorico()); 
        //...............................................
  }
  //----------------------------------------------------------
  //  jbtnSeguinte            Page Up
  public void seguinte()
  {
        if(intStatus > 0)
        {
          JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
          return;
        }
        UHistoricos historicos = new UHistoricos();
        HistoricosDados historicDados = new  HistoricosDados();
        if(historicos.contarLinhasTabelaHistoricos(conn) < 1)
        {
          JOptionPane.showMessageDialog(null,"A tabela Historicos est� vazia");
          return;
        }

        int    intCodigoHistorico = 0;
        String strCodigoHistorico = "";
        String strTextoHistorico  = "";
        //...............................................
        intPosicao =  Integer. parseInt(jtxfCodigoHistorico.getText());
        //intPosicao = intPosicao + 1;
        int intPosicaoMax = historicos.buscarMaiorCodigoDeHistorico();
        //if(intPosicao >= m_HistoricosData.m_vector.size() ) {intPosicao = m_HistoricosData.m_vector.size() - 1;}
        //if(intPosicao >= m_HistoricosData.getRowCount() ) {intPosicao = m_HistoricosData.getRowCount() - 1;}
        if(intPosicao > intPosicaoMax){
           intPosicao = intPosicaoMax; 
        }
        historicDados = historicos.consultIdEmUmReg(intPosicao,3); ////intDirecao 1 = a mesma, 2 = anterior, 3 = seguinte

        //HistoricosData h = (HistoricosData)m_HistoricosData.getPosicaoAt(intPosicao);
        //----------------------------------------------
        //jtxfCodigoHistorico.setText(strCodigoHistorico.valueOf(h.getCodigo()));
        //jtxfTextoDoHistorico.setText(h.getTexto() );
        jtxfCodigoHistorico.setText( Integer. toString(historicDados.getCodigohistorico())); 
        jtxfTextoDoHistorico.setText(historicDados.getTextohistorico()); 
        //...............................................
  } //Fim seguinte()
  //-----------------------------------------------------------
  //  jbtnAnterior            Page Down
  public void anterior()
  {
        if(intStatus > 0)
        {
          JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
          return;
        }
       UHistoricos historicos = new UHistoricos();
       HistoricosDados historicDados = new  HistoricosDados();
       if(historicos.contarLinhasTabelaHistoricos(conn) < 1)
       {
         JOptionPane.showMessageDialog(null,"A tabela Historicos est� vazia");
         return;
       }
       int    intCodigoHistorico = 0;
       String strCodigoHistorico = "";
       String strTextoHistorico  = "";
       //...............................................
       intPosicao =  Integer. parseInt(jtxfCodigoHistorico.getText());
       //intPosicao = intPosicao - 1;
       if(intPosicao < 0) {intPosicao = 1;}
//       HistoricosData h = (HistoricosData)m_HistoricosData.getPosicaoAt(intPosicao);
        historicDados = historicos.consultIdEmUmReg(intPosicao, 2); //intDirecao 1 = a mesma, 2 = anterior, 3 = seguinte
       //----------------------------------------------
       //jtxfCodigoHistorico.setText(strCodigoHistorico.valueOf(h.getCodigo()));
       //jtxfTextoDoHistorico.setText(h.getTexto() );
       jtxfCodigoHistorico.setText( Integer. toString(historicDados.getCodigohistorico())); 
       jtxfTextoDoHistorico.setText(historicDados.getTextohistorico()); 
       
       //...............................................
       //String strPosicao = "";
       //jtxfRegistroNumero.setText(strPosicao.valueOf(intPosicao));
  } //Fim anterior()
  //-----------------------------------------------------------
  //  jbtnFim                 End
  public void fim()
  {
        UHistoricos historicos = new UHistoricos();
        HistoricosDados historicDados = new  HistoricosDados();
        if(historicos.contarLinhasTabelaHistoricos(conn) < 1)
        {
          JOptionPane.showMessageDialog(null,"A tabela Historicos est� vazia", "Display",JOptionPane.PLAIN_MESSAGE);
          return;
        }
        if(intStatus > 0)
        {
          JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
          return;
        }

       int    intCodigoHistorico = 0;
       String strCodigoHistorico = "";
       String strTextoHistorico  = "";
       //...............................................
       //intPosicao = m_HistoricosData.getRowCount() - 1; //m_vector.size() - 1;
       intPosicao = historicos.buscarMaiorCodigoDeHistorico();
//       HistoricosData h = (HistoricosData)m_HistoricosData.getPosicaoAt(intPosicao);
        historicDados = historicos.consultIdEmUmReg(intPosicao);
       //----------------------------------------------
       //jtxfCodigoHistorico.setText(strCodigoHistorico.valueOf(h.getCodigo()));
       //jtxfTextoDoHistorico.setText(h.getTexto() );
        jtxfCodigoHistorico.setText( Integer. toString(historicDados.getCodigohistorico())); 
        jtxfTextoDoHistorico.setText(historicDados.getTextohistorico());
       //...............................................
  }
  //-----------------------------------------------------------  
  //  jbtnCancelar            F7
  public void cancelar()
  {
           // ------------ ver se h� opera��o em curso ----------------
           if(intStatus < 1)
           {
             return;
           }
           //----------------------------------------------
           intPosicao = intPosicaoAnt;
           int    intCodigoHistorico = 0;
           String strCodigoHistorico = "";
           String strTextoHistorico  = "";

           UHistoricos historicos = new UHistoricos();
           if(historicos.contarLinhasTabelaHistoricos(conn) < 1)
           {
             JOptionPane.showMessageDialog(null,"A tabela Historicos est� vazia");
           }
           else
           {
             try
             {
               //...............................................
 //               HistoricosData h = (HistoricosData)m_HistoricosData.getPosicaoAt(intPosicao);
                //----------------------------------------------
//                jtxfCodigoHistorico.setText(strCodigoHistorico.valueOf(h.getCodigo()));
//                jtxfTextoDoHistorico.setText(h.getTexto() );
                //...............................................
             }
             catch(Exception ex)
             {
               JOptionPane.showMessageDialog(null, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
             }
          }
          String strPosicao = ""; 
          jtxfTextoDoHistorico.setEditable(false);
          jtxfTextoDoHistorico.setBackground(new Color(217, 255, 255)); //255,255,255));
          jpnlStatus.setBackground(Color.cyan);
          jlblStatus.setBackground(Color.cyan);
          jlblStatus.setText("Inativo");
          //.................................................
          setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
          String strNovoCodigo = "";
          intStatus = 0; //0=inativo, 1=incluir, 2=alterar
          bloquearCampos();

  }  //Fim cancelar
  //---------------------------------------------------
  //  jbtnGravar              F8
  public void gravar()
  {
     // ------------ ver se h� opera��o em curso ----------------
     if(intStatus < 1)
     {
       JOptionPane.showMessageDialog(null,"Nenhuma opera��o est� em curso. Execute antes Incluir ou Alterar", "Display",JOptionPane.PLAIN_MESSAGE);
       return;
     }
     //----------------------------------------
     UCalamGeral  calamgeral = new UCalamGeral();
     UParamVar    paramvar   = new UParamVar();
     UHistoricos  historicos = new UHistoricos();
     int intErro = 0;

     //-------------------------- Verificar campos de dados --------------
     // ... jtxfCodigoHistorico.getText().trim() -----------------
     if(jtxfCodigoHistorico.getText().trim().equals("") || jtxfCodigoHistorico.getText().trim().length() < 1)
     {
       JOptionPane.showMessageDialog(null,"O campo do C�digo do Hist�rico est� em branco\nfale com o Autor do Programa", "Erro",JOptionPane.PLAIN_MESSAGE);
       return;
     }
     //  Verificar se � numero   
     //if(calamgeral.verSeSoTemNumero(jtxfCodigoHistorico.getText().trim()) == false)
     if(calamgeral.verSeStringSoTemNumeros(jtxfCodigoHistorico.getText().trim()) == false)
     {
       JOptionPane.showMessageDialog(null,"O campo do C�digo do Hist�rico s� pode conter d�gitos de 0 a 9\nfale com o Autor do Programa", "Erro",JOptionPane.PLAIN_MESSAGE);
       return;
     }
     // ... jtxfTextoDoHistorico ---------------
     if(jtxfTextoDoHistorico.getText().trim().equals("") || jtxfTextoDoHistorico.getText().trim().length() < 1)
     {
       JOptionPane.showMessageDialog(null,"Digite o Texto do Hist�rico", "Erro",JOptionPane.PLAIN_MESSAGE);
       return;
     }
     // verificar comprimento maximo 40
     if(jtxfTextoDoHistorico.getText().trim().length() > 40)
     {
       JOptionPane.showMessageDialog(null,"O tamanho m�ximo do Texto do Hist�rico � de 40 carateres\nmas est� com " + jtxfTextoDoHistorico.getText().trim().length() +  " caracteres", "Erro",JOptionPane.PLAIN_MESSAGE);
       return;
     }
     //jtxfCodigoHistorico
     //jtxfTextoDoHistorico
     //----------------------------------------
     String strCODIGOHISTORICO = jtxfCodigoHistorico.getText().trim();  
     String strTEXTOHISTORICO  = jtxfTextoDoHistorico.getText().trim();
     //----------------------------------------
     String strMostrar = "" 
     + strCODIGOHISTORICO        + "\n"
     + strTEXTOHISTORICO         ;
     //JOptionPane.showMessageDialog(null,strMostrar, "Mostrar",JOptionPane.PLAIN_MESSAGE);
     
     //------------------------ Incluir ou Alterar -----------------------
JOptionPane.showMessageDialog(null,"0.");  
     switch(intStatus)
     {
                
             case 1: // Incluir
JOptionPane.showMessageDialog(null,"0.1");                   
                  //------------------- executar a Inclusao ---------------------
                  intErro = 0;
                  intErro =  historicos.incluirUmaConta( //conn, 
                      strCODIGOHISTORICO ,  
                      strTEXTOHISTORICO  );
                  if(intErro > 0)
                  {
                     JOptionPane.showMessageDialog(null,"Gravar case: 1 " + calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
                     return;
                  }
                  //----------------------------------------------------------
                  break;

             case 2: //Alterar
                  intErro = 0;
                  //---------------------- executar a altera��o --------------
                  intErro = 0;
                  //JOptionPane.showMessageDialog(null,strCODIGOHISTORICO + "\n" + strTEXTOHISTORICO, "Mostrar",JOptionPane.PLAIN_MESSAGE);

                  intErro =  historicos.alterarUmaConta( //conn, 
                      strCODIGOHISTORICO ,  
                      strTEXTOHISTORICO  );
                  if(intErro > 0)
                  {
                     JOptionPane.showMessageDialog(null,calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
                     return;
                  }

                  //----------------------------------------------------------
                  break; 
           }

           jpnlStatus.setBackground(Color.cyan);
           jlblStatus.setBackground(Color.cyan);
           jlblStatus.setText("Inativo");

           //...............................................
JOptionPane.showMessageDialog(null,"1.");           
           //.....................................
           strConsultaSQL = "SELECT * from Historicos order by codigoHistorico";
           setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
           try
           {          
             //m_dataPC.retrieveDataPCLTD(strConsultaSQL,conn);
             m_HistoricosData.retrieveDataHistoricosLTD(strConsultaSQL, conn);
           }
           catch(Exception ex)
           {
             JOptionPane.showMessageDialog(HistoricosGui.this, "1. Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
           }
           //-----------------------------------------------

           intPosicao = m_HistoricosData.getRowCount() - 1;
//           HistoricosData p = (HistoricosData)m_HistoricosData.getPosicaoAt(intPosicao);
           //----------------------------------------------
           String strCodHist = "";

//           jtxfCodigoHistorico.setText(strCodHist.valueOf(p.getCodigo()));
//           jtxfTextoDoHistorico.setText(p.getTexto());

           //...............................................
           setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
           //String strNovoCodigo = "";
           intStatus = 0; //0=inativo, 1=incluir, 2=alterar
           bloquearCampos();
  }  //Fim gravar
  //------------------------------------------------------------------
  //  jbtnIncluir             F5
  public void incluir()
  {
     UHistoricos historicos = new UHistoricos();
     int intErro = 0;
     int intCodigoHistoricoSeguinte = 0;

     // ------------ ver se h� opera��o em curso ----------------
     if(intStatus > 0)
     {
        JOptionPane.showMessageDialog(HistoricosGui.this,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
     }
          //-------------- Achar o Codigo do Historico Seguinte -----------
     // Ver se tabela Firebird Est� vazia

     intErro = historicos.verSeTabelaVazia(); // conn);

     //     if(intErro == 103) vazio

     // Se vazia, codigo Historico = 1
     // senao codigo Historico = Maior Codigo + 1


     //------------- retrieve
     intPosicaoAnt = intPosicao;
     //-----------------------------------------
     switch(intErro)
     {
       case 103:
          intCodigoHistoricoSeguinte = 1;
          break;
       case 0:
          // ----------  Achar pr�ximo codigo reduzido ------
          intErro = historicos.buscarMaiorCodigoDeHistorico(); ////conn);
          if(intErro < 0)
          {
             JOptionPane.showMessageDialog(HistoricosGui.this, "Erro ao determinar o C�digo Contabil Maximo", "Erro", JOptionPane.ERROR_MESSAGE);   
             return;
          }
          intCodigoHistoricoSeguinte = intErro + 1;
          break;
       default:
          JOptionPane.showMessageDialog(HistoricosGui.this, "Erro cadav�rico ao determinar o C�digo Contabil Maximo", "Erro", JOptionPane.ERROR_MESSAGE);       
          return;
    } //Fim switch intErro

    jtxfCodigoHistorico.setText(Integer.toString(intCodigoHistoricoSeguinte ));     
    jtxfTextoDoHistorico.setText("");

    jpnlStatus.setBackground(Color.green); 
    jlblStatus.setBackground(Color.green);
    jlblStatus.setText("Incluindo");

    intStatus = 1; //0=inativo, 1=incluir, 2=alterar
    desBloquearCampos();

  }  //Fim incluir

  //--------------------------------------------------------
  //  jbtnAlterar             F6
  public void alterar()
  {
             // ------------ ver se h� opera��o em curso ----------------
             if(intStatus > 0)
             {
                JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
                return;
             }
             jpnlStatus.setBackground(new Color(255,255,0)); //Color.cyan);
             jlblStatus.setBackground(new Color(255,255,0)); //Color.green);
             jlblStatus.setText("Alterando");
             String strNovoCodigo = "";
             intStatus = 2; //0=inativo, 1=incluir, 2=alterar
             desBloquearCampos(); 
  }
  //------------------------------------------------------------
  //  jbtnExcluir             F9
  public void excluir()
  {
    UHistoricos historicos = new UHistoricos();
    UCalamGeral calamgeral = new UCalamGeral();

           // ------------ ver se h� opera��o em curso ----------------
           if(intStatus > 0)
           {
              JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
              return;
           }
           //----------------------------------------------
           if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
                  "Deseja mesmo excluir?",
                  null, //BOX_TITLE,
                  JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
           {
             return;
           }
           //-------------------------------------------------------
          setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
          //---------------- Excluir a conta ----------------------------------
          if(historicos.contarLinhasTabelaHistoricos(conn) < 1)    
          {
            JOptionPane.showMessageDialog(null,"A tabela Historicos est� vazia");
            //return;
          }
          else
          {

            int intErro = 0;
            //intErro = historicos.excluirUmHistorico(conn, jtxfCodigoHistorico.getText().trim());
            intErro = historicos.excluirUmHistorico(jtxfCodigoHistorico.getText().trim());
            if(intErro > 0)
            {
               JOptionPane.showMessageDialog(HistoricosGui.this,calamgeral.textoDeErro(intErro));               
            }
            //-------------------------------------------------------------------
             //.....................................
             strConsultaSQL = "SELECT * from Historicos order by codigoHistorico";
             setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
             try
             {          
               m_HistoricosData.retrieveDataHistoricosLTD(strConsultaSQL, conn);
             }
             catch(Exception ex)
             {
               JOptionPane.showMessageDialog(HistoricosGui.this, "2 Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
             }
             //-----------------------------------------------

             intPosicao = m_HistoricosData.getRowCount() - 1;
             if(intPosicao < 0) {intPosicao = 0;}
//             HistoricosData p = (HistoricosData)m_HistoricosData.getPosicaoAt(intPosicao);
             //----------------------------------------------
             String strCodHist = "";
//             jtxfCodigoHistorico.setText(strCodHist.valueOf(p.getCodigo()));
//             jtxfTextoDoHistorico.setText(p.getTexto());
           }
           //...............................................
           setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
           intStatus = 0; //0=inativo, 1=incluir, 2=alterar
           bloquearCampos();

 } //Fim excluir

  public void  mostarHistoricos()
  {
    if(intStatus > 0)
    {
      JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
      return;
    }
    //new MostrarHistoricosGui(conn);   
     new MostrarHistoricosGui(HistoricosGui.this, "Mostrar Historicos", "Versao JDialog", conn);      
  }

  //====================== Alt + Tecla ==============
/*

//  .jbtnMostrarPlanoContas  Alt+M
//  jbtnInicio              Home
//  jbtnFim                 End
//  jbtnAcharCodigoReduzido F2 
//  jbtnAcharCodigoContabil F3
//  jbtnVoltar              F4
//  jbtnExcluir             F9
//  jbtnAlterar             F6
//  jbtnCancelar            F7
//  jbtnGravar              F8
//  jbtnIncluir             F5
//  jbtnAnterior            Page Down
//  jbtnSeguinte            Page Up


  //------------------------------------------------
  //  jbtnMostrarPlanoContas  Alt+M
/*
  public class MostrarPlanoContas extends AbstractAction 
  {
    public MostrarPlanoContas() 
    {
      putValue(NAME, "Mostrar Plano de Contas");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_M));
    }
    public void actionPerformed(ActionEvent ae) 
    {    
      mostrarPlanoDeContas(); 
      
      //if(intStatus > 0)
      //{
      //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
      //  return;
      //}
      //JOptionPane.showMessageDialog(null, "Apertou Alt+M");
    }
  }
  //=================================================
  public void mostrarPlanoDeContas()
  {
        //JOptionPane.showMessageDialog(null, "Apertou Alt+M");
        if(intStatus > 0)
        {
          JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
          return;
        }
        //.............................
        new MostrarPlanoDeContasGui(conn);  
 
  }
  //====================================================

*/
 //============================================================

}

//+=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=

