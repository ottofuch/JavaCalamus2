package javacalamusteste;

//package javacalamteste;  //06-02-2006 Dialog

import javax.swing.UIManager;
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

 public class PlanoDeContasGui
   public PlanoDeContasGui()
   private void jbInit() throws Exception
   protected void processWindowEvent(WindowEvent e) 
   public static void main(String[] args) 

   class PlanoDeContas



 */

public class PlanoDeContasGui  extends JDialog //JFrame
{

  boolean packFrame = false;
  int intPosicao = 0;
  //protected Vector m_vector;

  //PlanoDeContasTableData m_dataPC;
  PlanoDeContasTableData m_dataPC  = new PlanoDeContasTableData(); 
  ParamVariaveisTableData m_dataPV = new ParamVariaveisTableData();

  String strMascara = "";

  String strConsultaSQL;
  int intStatus = 0; //0 = Inativo | 1 = Incluindo | 2 = Alterando

  int    intPosicaoAnt   = 0;
  int    intPosicaoPosInclusao = 0;


  //--------------------------------------------

  TitledBorder titledBorder1;
  TitledBorder titledBorder2;
  TitledBorder titledBorder3;

  JPanel contentPane;
  JPanel jpnlStatus                 = new JPanel();
  JPanel jpnlNavegar                = new JPanel();
  JPanel jpnlEscolherOuAlterar      = new JPanel();
  JPanel jpnlProcurarCodigoReduzido = new JPanel();
  JPanel jpnlProcurarCodigoContabil = new JPanel();
  JPanel jpnlOperacoes              = new JPanel();

  Border border1;
  Border border2;
  Border border3;
  Border border4;
  Border border5;
  Border border6;

  JCheckBox jchbxCodigoContabil = new JCheckBox(); //REMOVER DEPOIS, PARECE SEM USO
  JCheckBox jchbxNomeDaConta    = new JCheckBox();

  JLabel jlblCodigoReduzido = new JLabel();
  JLabel jlblTipoDeConta    = new JLabel();
  JLabel jlblCodigoDeClassificacao  = new JLabel();
  JLabel jlblNomeDaConta    = new JLabel();
  JLabel jlblStatus         = new JLabel();
  JLabel jlblProcurarCodigoReduzido  = new JLabel();
  JLabel jlblProcurarCodigoContabil = new JLabel();

  JTextField jtxfProcurarCodRed         = new JTextField();
  JTextField jtxfProcurarCodigoContabil = new JTextField();
  JTextField jtxfCodRed                 = new JTextField();     // CodRed
  JTextField jtxfTipoConta              = new JTextField();  // TipoConta
  JTextField jtxfCodClassif             = new JTextField(); // CodClassif
  JTextField jtxfNomeConta              = new JTextField();      // NomeConta

  TitledBorder titledBorder4;

  JButton jbtnMostrarPlanoContas  = new JButton();
  JButton jbtnInicio   = new JButton();
  JButton jbtnFim      = new JButton();
  JButton jbtnAcharCodigoReduzido = new JButton();
  JButton jbtnAcharCodigoContabil = new JButton();
  JButton jbtnVoltar   = new JButton();
  JButton jbtnExcluir  = new JButton();
  JButton jbtnAlterar  = new JButton();
  JButton jbtnCancelar = new JButton();
  JButton jbtnGravar   = new JButton();
  JButton jbtnIncluir      = new JButton();
  JButton jbtnAnterior = new JButton();
  JButton jbtnSeguinte = new JButton();

  //JButton jbtnCarregar = new JButton();
 
  FlowLayout flowLayout1 = new FlowLayout();

  static MyOwnFocusTraversalPolicy newPolicy; 

  int intContaExiste = 0; //0 = n�o definido 1 = ir em frente 2 = conta j� existe

  private Action MostrarPlanoContas              = new MostrarPlanoContas();
  private Action EscolherOuAlterarCodigoContabil = new EscolherOuAlterarCodigoContabil();
  private Action EscolherOuAlterarNomeDaConta    = new EscolherOuAlterarNomeDaConta(); 

  boolean bolPodeGravar = false;  

  Connection conn = null;  
  String strMensagem = "";

  //==========================================
  public PlanoDeContasGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executaPlanoDeContasGui(conn);
  } //Fim PlanoDeContasGui()

  //---------------------------------------------------------------------
  public PlanoDeContasGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executaPlanoDeContasGui(conn);
  }
  //---------------------------------------------------------------------
  public PlanoDeContasGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executaPlanoDeContasGui(conn);
  }
  //---------------------------------------------------------------------
  public void executaPlanoDeContasGui(Connection con) 
  {

    bolPodeGravar = false;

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

      jbInit();

    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  } //Fim PlanoDeContasGui(con)
  //==========================================

  //-----------------------------------------------------------------
  private void jbInit() throws Exception  
  {
    contentPane   = (JPanel) this.getContentPane();
    border1       = BorderFactory.createBevelBorder(BevelBorder.LOWERED,Color.cyan,Color.cyan,new Color(0, 124, 124),new Color(0, 178, 178));
    border2       = BorderFactory.createLineBorder(SystemColor.controlText,1);
    //-----------------------------------------------------------------------
    border3       = BorderFactory.createLineBorder(SystemColor.controlText,1);
    //titledBorder1 = new TitledBorder(border3,"Escolher ou Alterar");
    titledBorder1 = new TitledBorder(border3, "Escolher ou Alterar",0,0,new java.awt.Font("Dialog", 0, 11)); 

    //----------------- codigo reduzido ------------------------------------- 
    border4       = BorderFactory.createLineBorder(SystemColor.controlText,1);
    //titledBorder2 = new TitledBorder(BorderFactory.createLineBorder(SystemColor.activeCaptionText,1),"Procurar");
    titledBorder2 = new TitledBorder(border4, "Procurar",0,0,new java.awt.Font("Dialog", 0, 11)); 
    //----------------- codigo contabil ------------------------------------- 
    border5       = BorderFactory.createLineBorder(SystemColor.controlText,1);
    //titledBorder3 = new TitledBorder(BorderFactory.createLineBorder(SystemColor.text,1),"Procurar");
    titledBorder3 = new TitledBorder(border5, "Procurar",0,0,new java.awt.Font("Dialog", 0, 11)); 
    //------------------------------------------------------------------- 
    border6       = BorderFactory.createLineBorder(SystemColor.controlText,1);
    //titledBorder4 = new TitledBorder(BorderFactory.createLineBorder(SystemColor.textText,1),"Opera��es");
    titledBorder4 = new TitledBorder(border5, " Opera��es ",0,0,new java.awt.Font("Dialog", 0, 11)); 
    //------------------------------------------------------------------- 
    contentPane.setMaximumSize(new Dimension(600, 600));
    contentPane.setMinimumSize(new Dimension(600, 600));
    contentPane.setPreferredSize(new Dimension(600, 600));

    jlblCodigoReduzido.setText("C�digo Reduzido");
    jlblCodigoReduzido.setBounds(new Rectangle(24, 24,100, 15)); // 87, 15));
    jlblCodigoReduzido.setFont(new java.awt.Font("Dialog", 0, 11));

    contentPane.setLayout(null);
    this.setSize(new Dimension(600,460)); //575, 407));
    this.setTitle("Plano de Contas 06-02-2006 Dialog");

    jlblTipoDeConta.setText("Tipo de Conta");
    jlblTipoDeConta.setBounds(new Rectangle(30, 53, 86, 15)); //73, 15));
    jlblTipoDeConta.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblCodigoDeClassificacao.setText("C�digo de Classifica��o F12");
    jlblCodigoDeClassificacao.setBounds(new Rectangle(17, 82, 139, 15));//116, 15));
    jlblCodigoDeClassificacao.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblNomeDaConta.setText("Nome da Conta");
    jlblNomeDaConta.setBounds(new Rectangle(24, 111, 97 /*84*/, 15));
    jlblNomeDaConta.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfCodRed.setText("");
    jtxfCodRed.setBounds(new Rectangle(136, 23, 53, 21));
    jtxfCodRed.setEditable(false);
    jtxfCodRed.setBackground(Color.orange);
    jtxfCodRed.setFocusable(false);


    jtxfTipoConta.setText("");
    jtxfTipoConta.setBounds(new Rectangle(137, 51, 29, 21));

    jtxfCodClassif.setText("");
    jtxfCodClassif.setBounds(new Rectangle(161 /*138*/, 80, 220, 21));

    jtxfNomeConta.setText("");
    jtxfNomeConta.setBounds(new Rectangle(137, 109, 398, 21));

    jbtnMostrarPlanoContas = new JButton(MostrarPlanoContas);
    jbtnMostrarPlanoContas.setBounds(new Rectangle(393, 82, 176 /*153*/, 24));
    //jbtnMostrarPlanoContas.setText("Mostrar Plano De Contas");
    jbtnMostrarPlanoContas.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnMostrarPlanoContas.setMargin(new Insets(2, 1, 2, 1));
    jbtnMostrarPlanoContas.setFocusable(false);
    jbtnMostrarPlanoContas.setFont(new java.awt.Font("Dialog", 0, 11));

    jpnlStatus.setBackground(Color.cyan);
    jpnlStatus.setBorder(border1);
    jpnlStatus.setBounds(new Rectangle(198, 20, 136, 44));
    jpnlStatus.setLayout(null);

    jpnlNavegar.setBackground(Color.gray);
    jpnlNavegar.setBorder(border2);
    jpnlNavegar.setBounds(new Rectangle(343, 16, 210, 46));
    jpnlNavegar.setLayout(null);

    jbtnInicio.setBounds(new Rectangle(6, 10, 50, 25));
    jbtnInicio.setText("<<");
    jbtnInicio.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnInicio.setFocusable(false);

    jbtnFim.setBounds(new Rectangle(154, 10, 48, 25));
    jbtnFim.setText(">>");
    jbtnFim.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnFim.setFocusable(false);

    jlblStatus.setFont(new java.awt.Font("Dialog", 1, 16));
    jlblStatus.setHorizontalAlignment(SwingConstants.CENTER);
    jlblStatus.setText("Inativo");
    jlblStatus.setBounds(new Rectangle(13, 17, 109, 15));
    //jlblStatus.setFont(new java.awt.Font("Dialog", 0, 11));

    jpnlEscolherOuAlterar.setBackground(Color.green);
    jpnlEscolherOuAlterar.setBorder(titledBorder1);
    jpnlEscolherOuAlterar.setBounds(new Rectangle(25, 141, 140, 112));
    jpnlEscolherOuAlterar.setLayout(null);
  jpnlEscolherOuAlterar.setVisible(false);
    jpnlProcurarCodigoReduzido.setBackground(new Color(105, 144, 146));
    jpnlProcurarCodigoReduzido.setBorder(titledBorder2);
    jpnlProcurarCodigoReduzido.setBounds(new Rectangle(203, 144, 142, 109));
    jpnlProcurarCodigoReduzido.setLayout(null);

    jpnlProcurarCodigoContabil.setBackground(new Color(105, 144, 146));
    jpnlProcurarCodigoContabil.setBorder(titledBorder3);
    jpnlProcurarCodigoContabil.setBounds(new Rectangle(383, 141, 176, 112)); //166, 112));
    jpnlProcurarCodigoContabil.setLayout(null);

    jchbxCodigoContabil = new JCheckBox(EscolherOuAlterarCodigoContabil);
    jchbxCodigoContabil.setOpaque(false); //true); //
    //jchbxCodigoContabil.setText("C�digo Cont�bil");
    jchbxCodigoContabil.setBounds(new Rectangle(15, 30, 114/*101*/, 26));
    //jchbxCodigoContabil.setBackground(Color.green);
    jchbxCodigoContabil.setFont(new java.awt.Font("Dialog", 0, 11));
    jchbxCodigoContabil.setFocusable(false);
    jchbxCodigoContabil.setSelected(false);

    jchbxNomeDaConta = new JCheckBox(EscolherOuAlterarNomeDaConta);
    jchbxNomeDaConta.setOpaque(false);
    //jchbxNomeDaConta.setText("Nome da Conta");
    jchbxNomeDaConta.setBounds(new Rectangle(15, 67, 112, 19));
    jchbxNomeDaConta.setFont(new java.awt.Font("Dialog", 0, 11));
    jchbxNomeDaConta.setFocusable(false);
    jchbxNomeDaConta.setSelected(false);

    jlblProcurarCodigoReduzido.setForeground(Color.white);
    jlblProcurarCodigoReduzido.setText("C�digo Reduzido F10");
    jlblProcurarCodigoReduzido.setBounds(new Rectangle(14, 21, 105, 15)); // 97, 15));  
    jlblProcurarCodigoReduzido.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfProcurarCodRed.setText("");
    jtxfProcurarCodRed.setBounds(new Rectangle(11, 44, 117, 23));

    jbtnAcharCodigoReduzido.setBounds(new Rectangle(22, 74, 93, 25));
    jbtnAcharCodigoReduzido.setText("Achar F2");
    jbtnAcharCodigoReduzido.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAcharCodigoReduzido.setFocusable(false);

    jlblProcurarCodigoContabil.setForeground(Color.white);
    jlblProcurarCodigoContabil.setText("C�digo Cont�bil F11");
    jlblProcurarCodigoContabil.setBounds(new Rectangle(39, 16, 107 , 24)); //100 /*87*/, 24));  
    jlblProcurarCodigoContabil.setFont(new java.awt.Font("Dialog", 0, 11));
   
    jtxfProcurarCodigoContabil.setText("");
    jtxfProcurarCodigoContabil.setBounds(new Rectangle(16, 44, 147 /*134*/, 21));
 
    jbtnAcharCodigoContabil.setBounds(new Rectangle(32, 75, 102, 25));
    jbtnAcharCodigoContabil.setText("Achar F3");
    jbtnAcharCodigoContabil.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAcharCodigoContabil.setFocusable(false);
  
    jpnlOperacoes.setBackground(new Color(158, 164, 0));
    jpnlOperacoes.setAlignmentY((float) 0.5);
    jpnlOperacoes.setBorder(titledBorder4);
    jpnlOperacoes.setBounds(new Rectangle(10 /*19*/, 270,580 /*535*/, 68));
    jpnlOperacoes.setLayout(flowLayout1);

    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar.setFocusable(false);
    //.......................................
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener() //new ActionListener() // Voltar
    {
      public void actionPerformed(ActionEvent ev)
      {
        if(intStatus > 0)
        {
          JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
          return;
        }
        voltar();
        //dispose();  //System.exit(0);
      } 
    });

    //.......................................

    jbtnExcluir.setText("Excluir F9");
    jbtnExcluir.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnExcluir.setFocusable(false);

    jbtnAlterar.setText("Alterar F6");
    jbtnAlterar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAlterar.setFocusable(false);

    jbtnCancelar.setText("Cancelar F7");
    jbtnCancelar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnCancelar.setFocusable(false);
 
    jbtnGravar.setText("Gravar F8");
    jbtnGravar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnGravar.setFocusable(false);

    jbtnIncluir.setText("Incluir F5");
    jbtnIncluir.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnIncluir.setFocusable(false);

    jbtnAnterior.setBounds(new Rectangle(62, 10, 41, 25));
    jbtnAnterior.setText("<");
    jbtnAnterior.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAnterior.setFocusable(false);

    jbtnSeguinte.setBounds(new Rectangle(108, 9, 42, 25));
    jbtnSeguinte.setText(">");
    jbtnSeguinte.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnSeguinte.setFocusable(false);

    contentPane.add(jlblCodigoReduzido, null);
    contentPane.add(jlblNomeDaConta, null);
    contentPane.add(jbtnMostrarPlanoContas, null);
    contentPane.add(jpnlProcurarCodigoContabil, null);
    contentPane.add(jpnlProcurarCodigoReduzido, null);

    jpnlProcurarCodigoReduzido.add(jlblProcurarCodigoReduzido, null);
    jpnlProcurarCodigoReduzido.add(jtxfProcurarCodRed, null);
    jpnlProcurarCodigoReduzido.add(jbtnAcharCodigoReduzido, null);

    contentPane.add(jpnlOperacoes, null);
    jpnlNavegar.add(jbtnInicio, null);
    jpnlNavegar.add(jbtnAnterior, null);
    jpnlNavegar.add(jbtnSeguinte, null);
    jpnlNavegar.add(jbtnFim, null);
    contentPane.add(jlblCodigoDeClassificacao, null);
    contentPane.add(jpnlStatus, null);
    jpnlStatus.add(jlblStatus, null);
    contentPane.add(jlblTipoDeConta, null);
    contentPane.add(jtxfCodRed, null);
    contentPane.add(jtxfTipoConta, null);
    contentPane.add(jtxfCodClassif, null);
    contentPane.add(jtxfNomeConta, null);
    contentPane.add(jpnlNavegar, null);
    contentPane.add(jpnlEscolherOuAlterar, null);
    jpnlEscolherOuAlterar.add(jchbxNomeDaConta, null);
    jpnlEscolherOuAlterar.add(jchbxCodigoContabil, null);
    jpnlProcurarCodigoContabil.add(jbtnAcharCodigoContabil, null);
    jpnlProcurarCodigoContabil.add(jtxfProcurarCodigoContabil, null);
  
    jpnlProcurarCodigoContabil.add(jlblProcurarCodigoContabil, null);

    jpnlOperacoes.add(jbtnIncluir, null);
    jpnlOperacoes.add(jbtnAlterar, null);
    jpnlOperacoes.add(jbtnCancelar, null);
    jpnlOperacoes.add(jbtnGravar, null);
    jpnlOperacoes.add(jbtnExcluir, null);
    jpnlOperacoes.add(jbtnVoltar, null);

    //..................................
    jbtnMostrarPlanoContas.addActionListener(new java.awt.event.ActionListener() //new ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
        mostrarPlanoDeContas();         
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
    //..................................
    jbtnAcharCodigoReduzido.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {
         acharCodigoReduzido(); 
       }
      });  // Fim acharCodigoReduzido
    //.................... jbtnAcharCodigoContabil ...................
    jbtnAcharCodigoContabil.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {
         acharCodigoContabil();
       }  // fim ActionPerformed
    });  // Fim AcharCodigoContabil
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
         {  //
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
         {  //
            cancelar();
         }
      });

      //..................... fim Cancelar ........................

      //====================================================
    //#######################################################################
    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    Dimension frameSize = this.getSize(); //frame.getSize();
    if (frameSize.height > screenSize.height) 
    {
      frameSize.height = screenSize.height;
    }
    if (frameSize.width > screenSize.width) 
    {
      frameSize.width = screenSize.width;
    }
    this.setLocation((screenSize.width - frameSize.width) / 2, (screenSize.height - frameSize.height) / 2);

    //.....................................
    //...........................................................
    UPlanoContas planodecontas = new UPlanoContas();
    UParamVar paramvar = new UParamVar();
    if(planodecontas.contarLinhasTabelaPlanoDeContas(conn) < 1 )
    {
      JOptionPane.showMessageDialog(null,"A tabela PlanoDeContas est� vazia");
      //return;
    }
    else
    {

      strConsultaSQL = "SELECT * from planodecontas order by codigoreduzido";
      setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
      try
      {          
        m_dataPC.retrieveDataPCLTD(strConsultaSQL,conn);
      }
      catch(Exception ex)
      {
        JOptionPane.showMessageDialog(PlanoDeContasGui.this, "Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
      }
      //-----------------------------------------------
      //...............................................
      int    intCodRed    =  0; 
      String strCodRed    = "";
      String strTipoConta = "";   
      String strNomeConta = "";
        
      intPosicao = 0;
      PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao); //m_vector.get(intPosicao);
      //----------------------------------------------
      jtxfCodRed.setText(strCodRed.valueOf(p.getCodigoReduzido()));
      jtxfTipoConta.setText(p.getTipoDeConta());                   
      jtxfCodClassif.setText(p.getCodigoClassificacao());          
      jtxfNomeConta.setText(p.getNomeDaConta());             
      //...............................................
    } //Fim if

    if(paramvar.contarLinhasTabelaParamVar(conn) < 1)
    {
      JOptionPane.showMessageDialog(null,"A Tabela ParamVar est� vazia");
      return;
    }
    else
    {
      strConsultaSQL = "SELECT * from ParametrosVariaveis";
      try
      {
         m_dataPV.retrieveDataParamVarLTD(strConsultaSQL, conn);
      }
      catch(Exception ex)
      {
        JOptionPane.showMessageDialog(PlanoDeContasGui.this, "Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
      }
      ParamVarData pv = (ParamVarData)m_dataPV.getPosicaoAt(0);
      //----------------------------------------------
      strMascara = pv.getMascara();   

      //JOptionPane.showMessageDialog(PlanoDeContasGui.this,"strMascara: " + strMascara);
      //-----------------------------------------------
      setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
    } //Fim if paramvar

    Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
    Set newForwardKeys = new HashSet(forwardKeys);
    newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
    setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);

    this.setFocusTraversalPolicy(newPolicy);
    bloquearCampos();
   //#######################################################################

    this.setVisible(true);

  }  // fim jbInit

  //Overridden so we can exit when window is closed
  protected void processWindowEvent(WindowEvent e) 
  {
    super.processWindowEvent(e);
    if (e.getID() == WindowEvent.WINDOW_CLOSING) 
    {
      dispose();  //System.exit(0);
    }
  }
  //....................................


  //------------------------------------------------------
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
          PlanoDeContasGui d = new PlanoDeContasGui(f, "Plano De Contas",
                                  "Versao JDialog", con);   
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................
    //new PlanoDeContasGui();
  }

    //====================================================
   //====================================
  //====================================
  //void jbtnCarregar_actionPerformed(ActionEvent e)
  //{
  //   Runnable updater = new Runnable()
  //   {
  //     public void run()
  //     {
  //
  //       strConsultaSQL = "SELECT * from planodecontas order by codigoreduzido";
  //       setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
  //       try
  //       {
  //         m_dataPC.retrieveDataPCLTD(strConsultaSQL, conn);
  //       }
  //       catch(Exception ex)
  //       {
  //         JOptionPane.showMessageDialog(PlanoDeContasGui.this, "Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
  //       }
  //       //-----------------------------------------------
  //            
  //       strConsultaSQL = "SELECT * from ParametrosVariaveis";
  //       try
  //       {
  //         m_dataPV.retrieveDataParamVarLTD(strConsultaSQL,conn);
  //       }
  //      catch(Exception ex)
  //       {
  //         JOptionPane.showMessageDialog(PlanoDeContasGui.this, "Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
  //       }
  //       //strMascara
  //       ParamVarData pv = (ParamVarData)m_dataPV.getPosicaoAt(0);
  //       //----------------------------------------------
  //       strMascara = pv.getMascara();   //.setText(strCodRed.valueOf(p.getCodigoReduzido()));
  //       //JOptionPane.showMessageDialog(PlanoDeContasGui.this, "Mascara: " + strMascara);
  //       //-----------------------------------------------
  //       setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
  //       //===============================================
  //       //...............................................
  //       int    intCodRed    =  0; 
  //       String strCodRed    = "";
  //       String strTipoConta = "";   
  //       String strNomeConta = "";
  //       
  //       intPosicao = 0;
  //       PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao); //m_vector.get(intPosicao);
  //       //----------------------------------------------
  //       jtxfCodRed.setText(strCodRed.valueOf(p.getCodigoReduzido()));
  //       jtxfTipoConta.setText(p.getTipoDeConta());                   
  //       jtxfCodClassif.setText(p.getCodigoClassificacao());          
  //       jtxfNomeConta.setText(p.getNomeDaConta());             
  //       //...............................................
  //       //===============================================
  //
  //     }
  //   };
  //   SwingUtilities.invokeLater(updater);
  //}
  //====================================================
  //============================================================================
  //public class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 

//  .jtxfProcurarCodRed           PlanoDeContasGui.this
//  .jtxfProcurarCodigoContabil   PlanoDeContasGui.this
//  .jtxfCodRed                   N�o editavel 
//  .jtxfTipoConta                ->Codigo de Classificacao  <-PlanoDeContasGui.this
//  .jtxfCodClassif               ->Nome da Conta            <-Codigo de Classificacao
//  .jtxfNomeConta                ->PlanoDeContasGui.this    <-Nome da Conta
//  jchbxCodigoContabil          ->jchbxNomeDaConta         <-PlanoDeContasGui.this 
//  jchbxNomeDaConta             ->PlanoDeContasGui.this    <-jchbxNomeDaConta

  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 

       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if (aComponent.equals(jtxfTipoConta)) 
         { 
           return jtxfCodClassif;
         } 
         else if (aComponent.equals(jtxfCodClassif))
         {
           return jtxfNomeConta;
         } 
         else if (aComponent.equals(jtxfNomeConta)) 
         { 
           return PlanoDeContasGui.this; 
         } 
         else if (aComponent.equals(jtxfProcurarCodRed)) 
         { 
           return PlanoDeContasGui.this;
         } 
         else if (aComponent.equals(jtxfProcurarCodigoContabil))
         { 
           return PlanoDeContasGui.this; 
         } 
         else if (aComponent.equals(jtxfCodRed)) 
         { 
           return PlanoDeContasGui.this;
         } 
         else if (aComponent.equals(jtxfProcurarCodigoContabil))
         { 
           return jchbxNomeDaConta; 
         } 
         else if (aComponent.equals(jchbxNomeDaConta)) 
         { 
           return PlanoDeContasGui.this;
         } 
         else if (
            aComponent.equals(jbtnMostrarPlanoContas ) ||
            aComponent.equals(jbtnInicio             ) ||
            aComponent.equals(jbtnFim                ) ||
            aComponent.equals(jbtnAcharCodigoReduzido) || 
            aComponent.equals(jbtnAcharCodigoContabil) ||
            aComponent.equals(jbtnVoltar             ) ||
            aComponent.equals(jbtnExcluir            ) ||
            aComponent.equals(jbtnAlterar            ) ||
            aComponent.equals(jbtnCancelar           ) ||
            aComponent.equals(jbtnGravar             ) ||
            aComponent.equals(jbtnIncluir            ) ||
            aComponent.equals(jbtnAnterior           ) ||
            aComponent.equals(jbtnSeguinte           ) )
         {
           return PlanoDeContasGui.this;
         }
         return jtxfTipoConta; 
     } 

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
         if (aComponent.equals(jtxfTipoConta)) 
         { 
           return PlanoDeContasGui.this;
         } 
         else if (aComponent.equals(jtxfCodClassif))
         {
           return jtxfTipoConta;
         } 
         else if (aComponent.equals(jtxfNomeConta)) 
         { 
           return jtxfCodClassif; 
         } 
         else if (aComponent.equals(jtxfProcurarCodRed)) 
         { 
           return PlanoDeContasGui.this;
         } 
         else if (aComponent.equals(jtxfProcurarCodigoContabil))
         { 
           return PlanoDeContasGui.this; 
         } 
         else if (aComponent.equals(jtxfCodRed)) 
         { 
           return PlanoDeContasGui.this;
         } 
         else if (aComponent.equals(jtxfProcurarCodigoContabil))
         { 
           return jchbxNomeDaConta; 
         } 
         else if (aComponent.equals(jchbxNomeDaConta)) 
         { 
           return PlanoDeContasGui.this;
         } 
         else if (
            aComponent.equals(jbtnMostrarPlanoContas ) ||
            aComponent.equals(jbtnInicio             ) ||
            aComponent.equals(jbtnFim                ) ||
            aComponent.equals(jbtnAcharCodigoReduzido) || 
            aComponent.equals(jbtnAcharCodigoContabil) ||
            aComponent.equals(jbtnVoltar             ) ||
            aComponent.equals(jbtnExcluir            ) ||
            aComponent.equals(jbtnAlterar            ) ||
            aComponent.equals(jbtnCancelar           ) ||
            aComponent.equals(jbtnGravar             ) ||
            aComponent.equals(jbtnIncluir            ) ||
            aComponent.equals(jbtnAnterior           ) ||
            aComponent.equals(jbtnSeguinte           ) )
         {
           return PlanoDeContasGui.this;
         }
         return jtxfTipoConta; 
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
           return PlanoDeContasGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
           return jtxfNomeConta;
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
           return jtxfCodClassif;
     }

   }


  //=================================================
//  .jbtnMostrarPlanoContas  Alt+M
//  +jbtnAcharCodigoReduzido F2 
//  +jbtnAcharCodigoContabil F3
//  +jbtnVoltar              F4
//  +jbtnIncluir             F5
//  +jbtnAlterar             F6
//  +jbtnCancelar            F7
//  +jbtnGravar              F8
//  +jbtnExcluir             F9
//  +jbtnSeguinte            Page Up
//  +jbtnAnterior            Page Down
//  +jbtnInicio              Home
//  +jbtnFim                 End


  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      //JOptionPane.showMessageDialog(null,"Algo foi digitado " );

      if(     keyCode == KeyEvent.VK_F2)  {acharCodigoReduzido()   ; }  
      else if(keyCode == KeyEvent.VK_F3)  {acharCodigoContabil()   ; }
      else if(keyCode == KeyEvent.VK_F4)  {voltar()   ; }
      else if(keyCode == KeyEvent.VK_F5)  {incluir()  ; }
      else if(keyCode == KeyEvent.VK_F6)  {alterar()  ; }
      else if(keyCode == KeyEvent.VK_F7)  {cancelar() ; }   
      else if(keyCode == KeyEvent.VK_F8)  {gravar()   ; }
      else if(keyCode == KeyEvent.VK_F9)  {excluir()  ; }
      else if(keyCode == KeyEvent.VK_F10) {focalizarProcurarCodRed();}
      else if(keyCode == KeyEvent.VK_F11) {focalizarProcurarCodigoContabil() ;}
      else if(keyCode == KeyEvent.VK_F12) {focalizarCodClassif();}
      else if(keyCode == KeyEvent.VK_PAGE_UP)   {seguinte()     ;}
      else if(keyCode == KeyEvent.VK_PAGE_DOWN) {anterior()     ;}
      else if(keyCode == KeyEvent.VK_HOME)      {inicio()       ;}
      else if(keyCode == KeyEvent.VK_END)       {fim()          ;}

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
  //                    F10  
  public void focalizarProcurarCodRed()
  {
     jtxfProcurarCodRed.requestFocus();

  }

  //-------------------------------------------------------------------
  //                    F11
  public void focalizarProcurarCodigoContabil()
  {
     jtxfProcurarCodigoContabil.requestFocus();

  }
  //-------------------------------------------------------------------
  //                    F12
  public void focalizarCodClassif()
  {
     jtxfCodClassif.requestFocus();

  }
  //-------------------------------------------------------------------
  //  jbtnAcharCodigoReduzido F2 
  public void acharCodigoReduzido()
  {
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
         //JOptionPane.showMessageDialog(null, "Apertou Contas F2"); 

         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

         int    intCodRed    =  0; 
         String strCodRed    = "";
         String strTipoConta = "";   
         String strNomeConta = "";

         strCodRed = jtxfProcurarCodRed.getText();
         strCodRed = strCodRed.trim();
         if(strCodRed.equals("") || strCodRed.length() < 1)
         {
           JOptionPane.showMessageDialog(null,"Digite o C�digo Reduzido ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         jtxfProcurarCodRed.setText(strCodRed);


         //Enumeration enum = m_dataPC.getElementos(); //m_vector.elements();


         //...............................................
         ///int    intClave  = 0;

         UCalamGeral calamGeral = new UCalamGeral();

         if(calamGeral.verSeStringSoTemNumeros(strCodRed)== true)
         {
         }
         else
         {
            JOptionPane.showMessageDialog(PlanoDeContasGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
            return;
         }
         intCodRed = Integer.parseInt(strCodRed);
         if(intCodRed <= 0)
         {
           JOptionPane.showMessageDialog(PlanoDeContasGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
           return;
         }
         //----------------------------------------------
         int intIteracoes = 0; boolean bolHouveBreak = false;
   //...........................................................
   UPlanoContas planodecontas = new UPlanoContas();
   if(planodecontas.contarLinhasTabelaPlanoDeContas(conn) < 1)
   {
     JOptionPane.showMessageDialog(null,"A tabela PlanoDeContas est� vazia");
     //return;
   }
   else
   {
           Enumeration enumer = m_dataPC.getElementos(); //m_vector.elements();

           while(enumer.hasMoreElements())
           {
             enumer.nextElement();
             PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intIteracoes); //m_vector.get(intIteracoes);

             if(p.getCodigoReduzido().intValue()  ==  intCodRed ) //Integer.parseInt(jtxfProcurarCodRed.getText())) )
             {
                bolHouveBreak = true;
                break;
             }

             intIteracoes += 1;
           }
           //...............................................
           if(bolHouveBreak == false)
           {
             // clave n�o encontrada 
             JOptionPane.showMessageDialog(PlanoDeContasGui.this, "C�digo n�o encontrado" , "Mensagem", JOptionPane.ERROR_MESSAGE);
             jtxfProcurarCodigoContabil.setText(""); 
             return;
           } 
           //..............................................

           intPosicao = intIteracoes; 
           PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intIteracoes); //m_vector.get(intPosicao);
           //----------------------------------------------
           jtxfCodRed.setText(strCodRed.valueOf(p.getCodigoReduzido()));
           jtxfTipoConta.setText(p.getTipoDeConta());                   
           jtxfCodClassif.setText(p.getCodigoClassificacao());          
           jtxfNomeConta.setText(p.getNomeDaConta());             
           //...............................................
           jtxfProcurarCodigoContabil.setText(jtxfCodClassif.getText() );
    }

  }
  //----------------------------------------------------------------
  //  jbtnAcharCodigoContabil F3
  public void acharCodigoContabil()
  {
         intContaExiste = 0; //0 = n�o definido 1 = ir em frente 2 = conta j� existe
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

         //Enumeration enum = m_dataPC.getElementos(); //m_vector.elements();

         String strCodContabil = "";
         String strTipoConta   = "";   
         String strNomeConta   = "";

         //...............................................

         strCodContabil = jtxfProcurarCodigoContabil.getText();
         strCodContabil = strCodContabil.trim();
         jtxfProcurarCodigoContabil.setText(strCodContabil);

         if(strCodContabil.equals("") == true)
         {
            JOptionPane.showMessageDialog(PlanoDeContasGui.this, "Digite um C�digo Cont�bil" , "Error", JOptionPane.ERROR_MESSAGE);
            return;
         }

         UCalamGeral calamGeral = new UCalamGeral();
         UParamVar   uParamVar  = new UParamVar();

         //------------ Apenas Numeros e Pontos s�o admitidos -----------     
         if(calamGeral.verSeSoTemNumeroOuPonto(strCodContabil) == true)  //(jtxfProcurarCodRed.getText())== true)
         {
         }
         else
         {
            JOptionPane.showMessageDialog(PlanoDeContasGui.this, "7. Apenas digitos de 1 a 9 e Pontos sao permitidos no codigo contabil" , "Error", JOptionPane.ERROR_MESSAGE);
            return;
         }
         //JOptionPane.showMessageDialog(PlanoDeContasGui.this, strCodContabil + "  " + strMascara);
         int intErro = 0;
         intErro = uParamVar.batimentoContraMascara(strCodContabil, strMascara);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(PlanoDeContasGui.this,calamGeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);
           return;
         }
         //----------------------------------------------
         int intIteracoes = 0; boolean bolHouveBreak = false;
         String strGetCodigoClassificacao = "";

         //...........................................................
         UPlanoContas planodecontas = new UPlanoContas();
         if(planodecontas.contarLinhasTabelaPlanoDeContas(conn) < 1)
         {
           JOptionPane.showMessageDialog(null,"A tabela PlanoDeContas est� vazia");
           // clave n�o encontrada 
           JOptionPane.showMessageDialog(PlanoDeContasGui.this, "C�digo Cont�bil n�o encontrado"); // , "Mensagem"); //, JOptionPane.ERROR_MESSAGE);
           jtxfProcurarCodRed.setText(""); 
           intContaExiste = 1; //0 = n�o definido 1 = ir em frente 2 = conta j� existe
           return;
         }
         else
         {
           Enumeration enumer = m_dataPC.getElementos(); //m_vector.elements();

           while(enumer.hasMoreElements())
           {
             enumer.nextElement();
             PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intIteracoes); //m_vector.get(intIteracoes);
             strGetCodigoClassificacao = p.getCodigoClassificacao().trim();

             if(strGetCodigoClassificacao.equals(strCodContabil) == true    ) //  getCodigoReduzido().intValue()  ==  intCodRed ) 
             {
                bolHouveBreak = true;
                //JOptionPane.showMessageDialog(PlanoDeContasGui.this, "bolHouveBreak: " + bolHouveBreak);
                break;
             }
             intIteracoes += 1;
           }
           //...............................................
           if(bolHouveBreak == false)
           {
             // clave n�o encontrada 
             JOptionPane.showMessageDialog(PlanoDeContasGui.this, "C�digo Cont�bil n�o encontrado"); // , "Mensagem"); //, JOptionPane.ERROR_MESSAGE);
             jtxfProcurarCodRed.setText(""); 
             intContaExiste = 1; //0 = n�o definido 1 = ir em frente 2 = conta j� existe
             return;
           }
           else
           {
             intContaExiste = 2; //0 = n�o definido 1 = ir em frente 2 = conta j� existe
           } 
           //..............................................
           intPosicao = intIteracoes; 
           PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intIteracoes); //m_vector.get(intPosicao);
           //----------------------------------------------
           String strCodRed = "";
           jtxfCodRed.setText(strCodRed.valueOf(p.getCodigoReduzido()));
           jtxfTipoConta.setText(p.getTipoDeConta());                   
           jtxfCodClassif.setText(p.getCodigoClassificacao());          
           jtxfNomeConta.setText(p.getNomeDaConta());  
           jtxfProcurarCodRed.setText(jtxfCodRed.getText() );            
           //...............................................
       }

  }

  //----------------------------------------------------------------
  //  jbtnVoltar              F4
  public void voltar()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         dispose();  //System.exit(0);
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

   //...........................................................
   UPlanoContas planodecontas = new UPlanoContas();
   if(planodecontas.contarLinhasTabelaPlanoDeContas(conn) < 1)
   {
     JOptionPane.showMessageDialog(null,"A tabela PlanoDeContas est� vazia");
     return;
   }
   //...........................................................


        intPosicao = 0;

        int    intCodRed    =  0; 
        String strCodRed    = "";
        String strTipoConta = "";   
        String strNomeConta = "";

        //...............................................
        PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao); //m_vector.get(intPosicao);
        //----------------------------------------------
        jtxfCodRed.setText(strCodRed.valueOf(p.getCodigoReduzido()));
        jtxfTipoConta.setText(p.getTipoDeConta());                   
        jtxfCodClassif.setText(p.getCodigoClassificacao());          
        jtxfNomeConta.setText(p.getNomeDaConta());             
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

   //...........................................................
   UPlanoContas planodecontas = new UPlanoContas();
   if(planodecontas.contarLinhasTabelaPlanoDeContas(conn) < 1)
   {
     JOptionPane.showMessageDialog(null,"A tabela PlanoDeContas est� vazia");
     return;
   }
   //...........................................................
         int    intCodRed    =  0; 
         String strCodRed    = "";
         String strTipoConta = "";   
         String strNomeConta = "";
         //...............................................
         intPosicao = intPosicao + 1;
         //if(intPosicao >= m_dataPC.m_vector.size() ) {intPosicao = m_dataPC.m_vector.size() - 1;}
         if(intPosicao >= m_dataPC.getRowCount() ) {intPosicao = m_dataPC.getRowCount() - 1;}

         PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao); //m_vector.get(intPosicao);
         //----------------------------------------------
         jtxfCodRed.setText(strCodRed.valueOf(p.getCodigoReduzido()));
         jtxfTipoConta.setText(p.getTipoDeConta());                   
         jtxfCodClassif.setText(p.getCodigoClassificacao());          
         jtxfNomeConta.setText(p.getNomeDaConta());             
         //...............................................

  }
  //-----------------------------------------------------------
  //  jbtnAnterior            Page Down
  public void anterior()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

   //...........................................................
   UPlanoContas planodecontas = new UPlanoContas();
   if(planodecontas.contarLinhasTabelaPlanoDeContas(conn) < 1)
   {
     JOptionPane.showMessageDialog(null,"A tabela PlanoDeContas est� vazia");
     return;
   }
   //...........................................................

        int    intCodRed    =  0; 
        String strCodRed    = "";
        String strTipoConta = "";   
        String strNomeConta = "";
        //...............................................
        intPosicao = intPosicao - 1;
        if(intPosicao < 0) {intPosicao = 0;}
        PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao); //m_vector.get(intPosicao);
        //----------------------------------------------
        jtxfCodRed.setText(strCodRed.valueOf(p.getCodigoReduzido()));
        jtxfTipoConta.setText(p.getTipoDeConta());                   
        jtxfCodClassif.setText(p.getCodigoClassificacao());          
        jtxfNomeConta.setText(p.getNomeDaConta());             
        //...............................................

  }
  //-----------------------------------------------------------
  //  jbtnFim                 End
  public void fim()
  {

         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

   //...........................................................
   UPlanoContas planodecontas = new UPlanoContas();
   if(planodecontas.contarLinhasTabelaPlanoDeContas(conn) < 1)
   {
     JOptionPane.showMessageDialog(null,"A tabela PlanoDeContas est� vazia");
     return;
   }
   //...........................................................

        int    intCodRed    =  0; 
        String strCodRed    = "";
        String strTipoConta = "";   
        String strNomeConta = "";
        //...............................................
        intPosicao = m_dataPC.getRowCount() - 1; //m_vector.size() - 1;
        PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao); //m_vector.get(intPosicao);
        //----------------------------------------------
        jtxfCodRed.setText(strCodRed.valueOf(p.getCodigoReduzido()));
        jtxfTipoConta.setText(p.getTipoDeConta());                   
        jtxfCodClassif.setText(p.getCodigoClassificacao());          
        jtxfNomeConta.setText(p.getNomeDaConta());             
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
          String strCodigoReduzido = "";
          bolPodeGravar = false;
  
          try
          {
            //...............................................
             PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao);
             //----------------------------------------------
             jtxfCodRed.setText(strCodigoReduzido.valueOf(p.getCodigoReduzido()));
             jtxfTipoConta.setText(p.getTipoDeConta() );
             jtxfCodClassif.setText(p.getCodigoClassificacao());
             jtxfNomeConta.setText(p.getNomeDaConta());


             //...............................................
             String strPosicao = "";
             //..........................................
             //jtxfTextoDoHistorico.setEditable(false);
             //jtxfTextoDoHistorico.setBackground(new Color(217, 255, 255)); //255,255,255));
             jpnlStatus.setBackground(Color.cyan);
             jlblStatus.setText("Inativo");
          }
          catch(Exception ex)
          {
            JOptionPane.showMessageDialog(null, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
          }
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
     if(bolPodeGravar == false)
     {
       JOptionPane.showMessageDialog(null,"A opera��o de Incluir ou Alterar n�o foi concluida com sucesso", "Mensagem",JOptionPane.PLAIN_MESSAGE);
       return;
     }
     //----------------------------------------
     String strCODIGOREDUZIDO        = "";  
     String strTIPODECONTA           = "";
     String strCODIGODECLASSIFICACAO = "";
     String strNOMEDACONTA           = "";
     String strSALDOINICIACAO        = "1";
     String strGRAU                  = "";
     String strDATAINI               = "";
     String strDATAFIN               = "";
     String strSALDINICDEB           = "0";
     String strSALDINICCRED          = "0";
     String strMOVDEB                = "0";
     String strMOVCRED               = "0";
     String strSALDFINDEB            = "0";
     String strSALDFINCRED           = "0";
     //----------------------------------------
//$$##
     UCalamGeral  calamgeral    = new UCalamGeral();
     UParamVar    paramvar      = new UParamVar();
     UPlanoContas planodecontas = new UPlanoContas();
     int intErro = 0;

     //-------------------------- Verificar campos de dados --------------
     // ... jtxfCodRed -----------------
     if(jtxfCodRed.getText().trim().equals("") || jtxfCodRed.getText().trim().length() < 1)
     {
       JOptionPane.showMessageDialog(null,"O campo do C�digo Reduzido est� em branco\nfale com o Autor do Programa", "Erro",JOptionPane.PLAIN_MESSAGE);
       return;
     }
     //  Verificar se � numero   
     //if(calamgeral.verSeSoTemNumero(jtxfCodRed.getText().trim()) == false)
     if(calamgeral.verSeStringSoTemNumeros(jtxfCodRed.getText().trim()) == false)
     {
       JOptionPane.showMessageDialog(null,"O campo do C�digo Reduzido s� pode conter d�gitos de 0 a 9\nfale com o Autor do Programa", "Erro",JOptionPane.PLAIN_MESSAGE);
       return;
     }
     // ... jtxfTipoConta --------------
     if(jtxfTipoConta.getText().trim().equals("") || jtxfTipoConta.getText().trim().length() < 1)
     {
       JOptionPane.showMessageDialog(null,"O campo do Tipo de Conta est� em branco\nfale com o Autor do Programa", "Erro",JOptionPane.PLAIN_MESSAGE);
       return;
     }
     if(jtxfTipoConta.getText().trim().equals("R") || jtxfTipoConta.getText().trim().equals("r") || 
        jtxfTipoConta.getText().trim().equals("T") || jtxfTipoConta.getText().trim().equals("t") ||
        jtxfTipoConta.getText().trim().equals("A") || jtxfTipoConta.getText().trim().equals("a") 
        )
     {
     }
     else
     {
       JOptionPane.showMessageDialog(null,"O campo do Tipo de Conta n�o contam R ou T ou A\nfale com o Autor do Programa\nfale com o Autor do Programa", "Erro",JOptionPane.PLAIN_MESSAGE);
       return;
     }
     // verificar comprimento maximo   1

     // ... jtxfCodClassif ------------------
     if(jtxfCodClassif.getText().trim().equals("") || jtxfCodClassif.getText().trim().length() < 1)
     {
       JOptionPane.showMessageDialog(null,"Digite o C�digo de Classificacao", "Erro",JOptionPane.PLAIN_MESSAGE);
       return;
     }
     // bater contra plano de contas  
     String strMascaraObtida = "";
     strMascaraObtida = paramvar.obterMascara(conn);
     intErro = paramvar.batimentoContraMascara(jtxfCodClassif.getText().trim(), strMascaraObtida);
     if(intErro > 0)
     {
       // return intErro; 
       JOptionPane.showMessageDialog(null,calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
       return;
     }
//     intErro = verificarSeCodigoContabilExiste(conn, jtxfCodClassif.getText().trim(), Integer.parseInt(strCODIGOREDUZIDO_inc.trim()));     
//     if(intErro > 0)
//     {
//        //return intErro; 
//       JOptionPane.showMessageDialog(null,calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
//       return;
//     }
     // verificar comprimento maximo 20
     if(jtxfCodClassif.getText().trim().length() > 20)
     {
       JOptionPane.showMessageDialog(null,"O tamanho m�ximo do C�digo de Classificacao � de 20 carateres\nmas est� com " + jtxfCodClassif.getText().trim().length() +  " caracteres", "Erro",JOptionPane.PLAIN_MESSAGE);
       return;
     }

     // ... jtxfNomeConta ---------------
     if(jtxfNomeConta.getText().trim().equals("") || jtxfNomeConta.getText().trim().length() < 1)
     {
       JOptionPane.showMessageDialog(null,"Digite o Nome da Conta", "Erro",JOptionPane.PLAIN_MESSAGE);
       return;
     }
     // verificar comprimento maximo 40
     if(jtxfNomeConta.getText().trim().length() > 40)
     {
       JOptionPane.showMessageDialog(null,"O tamanho m�ximo do Nome da Conta � de 40 carateres\nmas est� com " + jtxfNomeConta.getText().trim().length() +  " caracteres", "Erro",JOptionPane.PLAIN_MESSAGE);
       return;
     }

     //------------------------ obter o Grau da conta --------------------
     int    intGrauDaConta = 0;
     String strGrauDaConta = "";
     intGrauDaConta = planodecontas.determinarOGrauDaConta(jtxfCodClassif.getText().trim());
     strGrauDaConta = Integer.toString(intGrauDaConta);

     //------------------------ obter a data de hoje ---------------------
     String strDataDeHoje = "";
     strDataDeHoje = calamgeral.obterDataDeHojeJava();  //yyyy.mm.dd
     strDataDeHoje = calamgeral.converterDataJavaParaDDMMAAAA(strDataDeHoje,".");
     
     // ----------------------- copiar para as vari�veis -----------------
     //----------------------------------------
     strCODIGOREDUZIDO        = jtxfCodRed.getText().trim();  
     strTIPODECONTA           = jtxfTipoConta.getText().trim();
     strCODIGODECLASSIFICACAO = jtxfCodClassif.getText().trim();
     strNOMEDACONTA           = jtxfNomeConta.getText().trim();
     strSALDOINICIACAO        = "1";
     strGRAU                  = strGrauDaConta.trim();
     strDATAINI               = strDataDeHoje.trim();
     strDATAFIN               = strDataDeHoje.trim();
     strSALDINICDEB           = "0";
     strSALDINICCRED          = "0";
     strMOVDEB                = "0";
     strMOVCRED               = "0";
     strSALDFINDEB            = "0";
     strSALDFINCRED           = "0";
     //----------------------------------------
     String strMostrar = "" 
     + strCODIGOREDUZIDO        + "\n"
     + strTIPODECONTA           + "\n"
     + strCODIGODECLASSIFICACAO + "\n"
     + strNOMEDACONTA           + "\n"
     + strSALDOINICIACAO        + "\n"
     + strGRAU                  + "\n"
     + strDATAINI               + "\n"
     + strDATAFIN               + "\n"
     + strSALDINICDEB           + "\n"
     + strSALDINICCRED          + "\n"
     + strMOVDEB                + "\n"
     + strMOVCRED               + "\n"
     + strSALDFINDEB            + "\n"
     + strSALDFINCRED           ;
     //JOptionPane.showMessageDialog(null,strMostrar, "Mostrar",JOptionPane.PLAIN_MESSAGE);
     
     //------------------------ Incluir ou Alterar -----------------------
     int intErro2 = 0;

           switch(intStatus)
           {
             case 1: // Incluir
                  //JOptionPane.showMessageDialog(null,"Ponto 1", "Mostrar",JOptionPane.PLAIN_MESSAGE);
                  intErro = 0;
                  intErro = planodecontas.verificarSeCodigoContabilExiste(conn, strCODIGODECLASSIFICACAO.trim());
                  if(intErro > 0)      // <<PERMITE>>
                  {  // codigo nao existe
                  }                 
                  else
                  {  // codigo existe  // <<N�O PERMITE>>
                    JOptionPane.showMessageDialog(null,calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
                    return;
                  }
                  //JOptionPane.showMessageDialog(null,"Ponto 2", "Mostrar",JOptionPane.PLAIN_MESSAGE);
                  //------------------- executar a Inclusao ---------------------
                  intErro = 0;
                  intErro =  planodecontas.incluirUmaConta(conn, 
                      strCODIGOREDUZIDO       ,  
                      strTIPODECONTA          ,
                      strCODIGODECLASSIFICACAO,
                      strNOMEDACONTA          ,
                      strSALDOINICIACAO       ,
                      strGRAU                 ,
                      strDATAINI              ,
                      strDATAFIN              ,
                      strSALDINICDEB          ,
                      strSALDINICCRED         ,
                      strMOVDEB               ,
                      strMOVCRED              ,
                      strSALDFINDEB           ,
                      strSALDFINCRED          );
                  //JOptionPane.showMessageDialog(null,"Ponto 3", "Mostrar",JOptionPane.PLAIN_MESSAGE);
                  if(intErro > 0)
                  {
                     JOptionPane.showMessageDialog(null,calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
                     return;
                  }
                  //----------------------------------------------------------
                  //JOptionPane.showMessageDialog(null,"Ponto 4", "Mostrar",JOptionPane.PLAIN_MESSAGE);
                  break;

             case 2: //Alterar
                  intErro = 0;
                  intErro = planodecontas.verificarSeCodigoContabilExiste(conn, strCODIGODECLASSIFICACAO.trim());
                  if(intErro > 0)
                  { // codigo nao existe // <<PERMITE>>
                  }                 
                  else
                  { // codigo existe
                     intErro2 = 0; 
                     intErro2 = planodecontas.verificarSeCodigoContabilExiste(conn, strCODIGODECLASSIFICACAO.trim(), Integer.parseInt(strCODIGOREDUZIDO.trim()) );     
                     if(intErro2 > 0)    // <<N�O PERMITE>>
                     { // Codigo nao existe vinculado ao codigo reduzido
                       JOptionPane.showMessageDialog(null,"C�digo de Classificacao " + strCODIGODECLASSIFICACAO + " j� em uso", "Erro",JOptionPane.PLAIN_MESSAGE);
                       return;
                     }
                     else     // <<PERMITE>>
                     { // Codigo existe vinculado ao codigo reduzido
                     } 
                  }
                  //---------------------- executar a altera��o --------------
                  intErro = 0;
                  intErro =  planodecontas.alterarUmaConta(conn, 
                      strCODIGOREDUZIDO       ,  
                      strTIPODECONTA          ,
                      strCODIGODECLASSIFICACAO,
                      strNOMEDACONTA          ,
                      strSALDOINICIACAO       ,
                      strGRAU                 ,
                      strDATAINI              ,
                      strDATAFIN              ,
                      strSALDINICDEB          ,
                      strSALDINICCRED         ,
                      strMOVDEB               ,
                      strMOVCRED              ,
                      strSALDFINDEB           ,
                      strSALDFINCRED          );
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
         //.....................................
         strConsultaSQL = "SELECT * from planodecontas order by codigoreduzido";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {          
           m_dataPC.retrieveDataPCLTD(strConsultaSQL,conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(PlanoDeContasGui.this, "Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         //-----------------------------------------------
         //intPosicao = intPosicao + 1;
         //if(intPosicao >= m_dataPC.m_vector.size() ) {intPosicao = m_dataPC.m_vector.size() - 1;}
         //if(intPosicao >= m_dataPC.getRowCount() ) {intPosicao = m_dataPC.getRowCount() - 1;}
intPosicao = m_dataPC.getRowCount() - 1;
         PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao);
         //----------------------------------------------
         String strCodRed = "";
         jtxfCodRed.setText(strCodRed.valueOf(p.getCodigoReduzido()));
         jtxfTipoConta.setText(p.getTipoDeConta());                   
         jtxfCodClassif.setText(p.getCodigoClassificacao());          
         jtxfNomeConta.setText(p.getNomeDaConta());             
         //...............................................
           setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
           String strNovoCodigo = "";
           intStatus = 0; //0=inativo, 1=incluir, 2=alterar
           bloquearCampos();
           bolPodeGravar = false;

  }  //Fim gravarLancamento

  //----------------------- Incluir -------------------------------------------
  //  jbtnIncluir             F5
  public void incluir()
  {
    String strContaContabilPai = "";
    String strTipoDeConta      = "";
    String strInputString      = "";

    jchbxCodigoContabil.setSelected(false);
    jchbxNomeDaConta.setSelected(false);

    // ------------ ver se h� opera��o em curso ----------------
    if(intStatus > 0)
    {
      JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
      return;
    }
    //------------- retrieve
    intPosicaoAnt = intPosicao;

    ///setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

    //try
    //{
    //}
    //catch(Exception ex)
    //{
    //  JOptionPane.showMessageDialog(null, "Error cancelling: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    //}
    //-----------------------------------------------------
    switch(intContaExiste)  //0 = n�o definido 1 = ir em frente 2 = conta j� existe
    { //case intContaExiste of
       case 0:
          JOptionPane.showMessageDialog(PlanoDeContasGui.this, "Digite o c�digo da conta em Procurar C�digo Cont�bil, e verifique se ela j� existe", "Erro", JOptionPane.ERROR_MESSAGE);
          intStatus = 0;
          return; 
       case 1: 
           break;
       case 2:
         JOptionPane.showMessageDialog(PlanoDeContasGui.this, "A conta j� existe", "Erro", JOptionPane.ERROR_MESSAGE);
         intStatus = 0;
         return;
     default: //else
         JOptionPane.showMessageDialog(PlanoDeContasGui.this, " Nanu was ist den das?", "Erro", JOptionPane.ERROR_MESSAGE);
       intStatus = 0;
       return; 
   } 
   //---------------------------------------------------
   // ---------- 1. Ver se tem conta pai 
   // --------------------- Verificar se existe conta pai 
   UPlanoContas planodecontas = new UPlanoContas();

   if(jtxfProcurarCodigoContabil.getText().trim().equals("0"))
   {
     JOptionPane.showMessageDialog(PlanoDeContasGui.this, "O d�gito 0 (zero) -- um s� caractere -- n�o � codigo cont�bil v�lido", "Erro", JOptionPane.ERROR_MESSAGE);
     intStatus = 0;
     return; 
   }
   //...........................................................
   UParamVar paramvar = new UParamVar();
   int intErro = 0;
   if(planodecontas.contarLinhasTabelaPlanoDeContas(conn) < 1)
   {
     //"206 A tabela PlanoDeContas est� vazia"
     strTipoDeConta = paramvar.determinarTipoDeConta(conn, jtxfProcurarCodigoContabil.getText().trim());
     if(strTipoDeConta.equals("#") == true)
     {
        JOptionPane.showMessageDialog(PlanoDeContasGui.this, "Erro inexplicado na determina��o do Tipo de Conta", "Erro", JOptionPane.ERROR_MESSAGE);   
        return;
     }
     if(strTipoDeConta.equals("r") == true)
     {
       strTipoDeConta = "R";
     }
     if(strTipoDeConta.equals("R") == true)
     {
     }
     else
     { 
        JOptionPane.showMessageDialog(PlanoDeContasGui.this, "O tipo da primeira conta criada tem que ser R (Raiz)", "Erro", JOptionPane.ERROR_MESSAGE);   
        return;
     }
   }
   else  
   {
     strContaContabilPai = "";
     strContaContabilPai = planodecontas.determinarCodContabilPai(jtxfProcurarCodigoContabil.getText().trim() );      
     //JOptionPane.showMessageDialog(PlanoDeContasGui.this, "strContaContabilPai: " + strContaContabilPai);
     if(strContaContabilPai.equals("") == true)
     {
          JOptionPane.showMessageDialog(PlanoDeContasGui.this, "Digite o c�digo da conta em Procurar C�digo Cont�bil, e verifique se ela j� existe", "Erro", JOptionPane.ERROR_MESSAGE);
          intStatus = 0;
          return; 
     }
     //JOptionPane.showMessageDialog(PlanoDeContasGui.this, "Codigo Contabil Pai: " + strContaContabilPai);
     UCalamGeral calamgeral = new UCalamGeral();
     if( 
         strContaContabilPai.trim().equals("0") ||
         strContaContabilPai.trim().equals("1") ||
         strContaContabilPai.trim().equals("2") ||
         strContaContabilPai.trim().equals("3") ||
         strContaContabilPai.trim().equals("4") ||
         strContaContabilPai.trim().equals("5") ||
         strContaContabilPai.trim().equals("6") ||
         strContaContabilPai.trim().equals("7") ||
         strContaContabilPai.trim().equals("8") ||
         strContaContabilPai.trim().equals("9") )
     {
     }
     else
     {
       intErro = planodecontas.verificarSeCodigoContabilExiste(conn, strContaContabilPai);
       if(intErro > 0)
       {
          JOptionPane.showMessageDialog(PlanoDeContasGui.this, "C�digo Contabil Pai: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);   
          return;
       }
     }
     // ---------- 2. Achar o tipo de conta
     strTipoDeConta = paramvar.determinarTipoDeConta(conn, jtxfProcurarCodigoContabil.getText().trim());
     if(strTipoDeConta.equals("#") == true)
     {
        JOptionPane.showMessageDialog(PlanoDeContasGui.this, "Erro inexplicado na determina��o do Tipo de Conta", "Erro", JOptionPane.ERROR_MESSAGE);   
        return;
     }
   }

   // ---------- 3. Achar pr�ximo codigo reduzido
   intErro = planodecontas.apurarCodigoMaximoDaTabela(conn);
   if(intErro < 0)
   {
      JOptionPane.showMessageDialog(PlanoDeContasGui.this, "Erro ao determinar o C�digo Contabil Maximo", "Erro", JOptionPane.ERROR_MESSAGE);   
      return;
   }
   // ---------- 4. preencher os campos Codigo Reduzido, Tipo de Conta e Codigo de Classificacao
   jtxfCodRed.setText(Long.toString(intErro + 1));
   jtxfTipoConta.setText(strTipoDeConta.trim());
   jtxfCodClassif.setText(jtxfProcurarCodigoContabil.getText().trim());
   jtxfNomeConta.setText("");

   // ---------- 5. Digitar o nome da nova conta    

    ///setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
    String strNovoCodigo = "";


    //------------------------------------------------------
    intStatus = 1; //0=inativo, 1=incluir, 2=alterar

    jpnlStatus.setBackground(Color.green); //cyan); //.setOpaque(true); 
    jlblStatus.setBackground(Color.green);
    jlblStatus.setText("Incluindo");
    desBloquearCampos();
    bolPodeGravar = true;
    jtxfNomeConta.requestFocus();

  } //Fim incluir
  //==================================== Alterar ==========================
  // ==  jbtnAlterar             F6
  public void alterar()
  {
             // ------------ ver se h� opera��o em curso ----------------
             if(intStatus > 0)
             {
                JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
                return;
             }
             //JOptionPane.showMessageDialog(null,jtxfCodRed.getText());
             //jtxfCodRed n�o pode estar em branco, nem ter valor nao num�rico
             if(jtxfCodRed.getText().trim().equals(""))
             {
                JOptionPane.showMessageDialog(null,"Digite um numero inteiro positivo", "Display",JOptionPane.PLAIN_MESSAGE);
                return;
             }
             //--------------------------------------------------------------------
             UCalamGeral calamgeral = new UCalamGeral();

             if(calamgeral.verSeStringSoTemNumeros(jtxfCodRed.getText()) == false)
             {
                JOptionPane.showMessageDialog(null,"Digite um numero v�lido", "Display",JOptionPane.PLAIN_MESSAGE);
                return;
             }

             //-------------------------------------------------------
             // 1. O Tipo da conta n�o pode ser alterado.
             // 2. Uma conta Anal�tica s� pode ser alterada no C�digo de Classificaca��o
             //    ou no Nome da Conta se n�o houver nenhum lan�amento com ela.
             // 3. Uma conta T�tulo s� pode ser alterada no C�digo de Classificaca��o
             //    ou no Nome da Conta se n�o tiver nenhuma subconta.
             //--------------------------------------------------------
             UPlanoContas planodecontas = new UPlanoContas();
             ULancamentos lancamentos   = new ULancamentos();

             //...........................................................
             if(planodecontas.contarLinhasTabelaPlanoDeContas(conn) < 1)
             {
               JOptionPane.showMessageDialog(null,"A tabela PlanoDeContas est� vazia - nada existe para alterar");
               //"206 A tabela PlanoDeContas est� vazia"
               return;
             }
            //...........................................................


             String strObterTipo = "";
             int    intCodigoReduzido = 0;
             intCodigoReduzido = Integer.parseInt(jtxfCodRed.getText().trim());

             strObterTipo = planodecontas.obterTipoDaConta(conn, intCodigoReduzido);
             if(strObterTipo.trim().length() > 1) 
             {
               if(strObterTipo.trim().substring(0,1).equals("-"))
               {
                  JOptionPane.showMessageDialog(null,"Erro (1) na obten��o do Tipo da Conta ", "Aviso",JOptionPane.PLAIN_MESSAGE);
                  return;
               }
             }
             int intTipoDeConta = 0; //1 = R; 2 = T; 3 = A
             if(strObterTipo.trim().equals("R") || strObterTipo.trim().equals("r"))
             {
                intTipoDeConta = 1;
             }
             else
             {
                if(strObterTipo.trim().equals("T") || strObterTipo.trim().equals("t"))
                {
                  intTipoDeConta = 2;
                }
                else
                {
                  if(strObterTipo.trim().equals("A") || strObterTipo.trim().equals("a"))
                  {
                    intTipoDeConta = 3;
                  }
                  else
                  {
                    JOptionPane.showMessageDialog(null,"Erro (2) na obten��o do Tipo da Conta ", "Aviso",JOptionPane.PLAIN_MESSAGE);
                    return;
                  }
                }
             }
             //JOptionPane.showMessageDialog(null,"Tipo de Conta " + strObterTipo + " " + intTipoDeConta);
             switch(intTipoDeConta)
             {
                case 1: // R
                case 2: // T N�o pode ter subconta no plano de contas
                     if(planodecontas.verSeTemContaFilho(conn, jtxfCodClassif.getText().trim()) == true)
                     {  //Estudar se vai permitir alterar  <<*****
                        JOptionPane.showMessageDialog(PlanoDeContasGui.this,"A conta " + jtxfCodClassif.getText().trim() + " tem subcontas\ne assim n�o pode ser alterada");
                        return;
                     }
                     break;
                case 3: // A N�o pode estar em nenhum lancamento na tabela lancamentos
                     if(lancamentos.verificarSeTemLancamentoComDadaConta(conn,  jtxfCodClassif.getText().trim()) == true)
                     {  //Estudar se vai permitir alterar  <<*****
                        JOptionPane.showMessageDialog(PlanoDeContasGui.this,"A conta " + jtxfCodClassif.getText().trim() + " consta em lancamentos\ne assim n�o pode ser alterada");
                        return;
                     }
                     break;
                default: // Erro
                    JOptionPane.showMessageDialog(null,"Erro (3) na verifica��o da existencia de\nsubcontas ou lan�amentos com a conta", "Aviso",JOptionPane.PLAIN_MESSAGE);
                    return;
             }

            
 
             //-------------------------------------------------------
             jpnlStatus.setBackground(new Color(255,255,0)); //Color.cyan);
             jlblStatus.setBackground(new Color(255,255,0)); //Color.green);
             jlblStatus.setText("Alterando");
             String strNovoCodigo = "";
             intStatus = 2; //0=inativo, 1=incluir, 2=alterar
             desBloquearCampos(); 
             bolPodeGravar = true;

  } //Fim alterar
  //=================================== Excluir ==================================
  //  jbtnExcluir             F9
  public void excluir()
  {
     int intErro = 0;
     UCalamGeral calamgeral = new UCalamGeral();

   //...........................................................
   UPlanoContas planodecontas = new UPlanoContas();
   if(planodecontas.contarLinhasTabelaPlanoDeContas(conn) < 1)
   {
     JOptionPane.showMessageDialog(null,"A tabela PlanoDeContas est� vazia");
     return;
   }
   //...........................................................

           // ------------ ver se h� opera��o em curso ----------------
           if(intStatus > 0)
           {
              JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
              return;
           }
           if(jtxfCodRed.getText().trim().equals("") == true)
           {
              JOptionPane.showMessageDialog(null,"Digite o C�digo Reduzido da Conta a ser excluida ", "Display",JOptionPane.PLAIN_MESSAGE);
              return;
           }
           if(calamgeral.verSeStringSoTemNumeros(jtxfCodRed.getText()) == false)
           {
              JOptionPane.showMessageDialog(null,"Digite o C�digo Reduzido da Conta a ser excluida\nusando apenas n�meros", "Display",JOptionPane.PLAIN_MESSAGE);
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

           if(jtxfCodRed.getText().trim().equals("") == true)
           {
              JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
              return;
           }

           //-------------------------------------------------------
           // 1. Uma conta Anal�tica s� pode ser exluida se n�o houver nenhum lan�amento
           //    com ela.
           // 2. Uma conta T�tulo ou Raiz s� pode ser excluida se n�o tiver nenhuma subconta.
           //--------------------------------------------------------
           //UPlanoContas planodecontas = new UPlanoContas();
           ULancamentos lancamentos   = new ULancamentos();

           String strObterTipo = "";
           int    intCodigoReduzido = 0;
           intCodigoReduzido = Integer.parseInt(jtxfCodRed.getText().trim());

           strObterTipo = planodecontas.obterTipoDaConta(conn, intCodigoReduzido);
           if(strObterTipo.trim().length() > 1) 
           {
             if(strObterTipo.trim().substring(0,1).equals("-"))
             {
                JOptionPane.showMessageDialog(null,"Erro (1) na obten��o do Tipo da Conta ", "Aviso",JOptionPane.PLAIN_MESSAGE);
                return;
             }
           }
           int intTipoDeConta = 0; //1 = R; 2 = T; 3 = A
           if(strObterTipo.trim().equals("R") || strObterTipo.trim().equals("r"))
           {
              intTipoDeConta = 1;
           }
           else
           {
              if(strObterTipo.trim().equals("T") || strObterTipo.trim().equals("t"))
              {
                intTipoDeConta = 2;
              }
              else
              {
                if(strObterTipo.trim().equals("A") || strObterTipo.trim().equals("a"))
                {
                  intTipoDeConta = 3;
                }
                else
                {
                  JOptionPane.showMessageDialog(null,"Erro (2) na obten��o do Tipo da Conta ", "Aviso",JOptionPane.PLAIN_MESSAGE);
                  return;
                }
              }
           }
           //JOptionPane.showMessageDialog(null,"Tipo de Conta " + strObterTipo + " " + intTipoDeConta);
           switch(intTipoDeConta)
           {
              case 1: // R
              case 2: // T N�o pode ter subconta no plano de contas
                   if(planodecontas.verSeTemContaFilho(conn, jtxfCodClassif.getText().trim()) == true)
                   {  //Estudar se vai permitir alterar  <<*****
                      JOptionPane.showMessageDialog(PlanoDeContasGui.this,"A conta " + jtxfCodClassif.getText().trim() + " tem subcontas\ne assim n�o pode ser excluida");
                      return;
                   }
                   break;
              case 3: // A N�o pode estar em nenhum lancamento na tabela lancamentos
                   if(lancamentos.verificarSeTemLancamentoComDadaConta(conn,  jtxfCodClassif.getText().trim()) == true)
                   {  //Estudar se vai permitir alterar  <<*****
                      JOptionPane.showMessageDialog(PlanoDeContasGui.this,"A conta " + jtxfCodClassif.getText().trim() + " consta em lancamentos\ne assim n�o pode ser excluida");
                      return;
                   }
                   break;
              default: // Erro
                  JOptionPane.showMessageDialog(null,"Erro (3) na verifica��o da existencia de\nsubcontas ou lan�amentos com a conta", "Aviso",JOptionPane.PLAIN_MESSAGE);
                  return;
          }
          setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
          //---------------- Excluir a conta ----------------------------------
          intErro = planodecontas.excluirUmaConta(conn, jtxfCodRed.getText().trim());
          if(intErro > 0)
          {
             JOptionPane.showMessageDialog(PlanoDeContasGui.this,calamgeral.textoDeErro(intErro));               
          }
          //-------------------------------------------------------------------
          //.....................................
          strConsultaSQL = "SELECT * from planodecontas order by codigoreduzido";
          setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
          try
          {          
             m_dataPC.retrieveDataPCLTD(strConsultaSQL,conn);
          }
          catch(Exception ex)
          {
            JOptionPane.showMessageDialog(PlanoDeContasGui.this, "Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
          }
          //-----------------------------------------------
          //...............................................
          intPosicao = intPosicao - 1;
          if(intPosicao < 0) {intPosicao = 0;}
          PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao); 
          //----------------------------------------------
          String strCodigoReduzido = "";
          jtxfCodRed.setText(strCodigoReduzido.valueOf(p.getCodigoReduzido()));
          jtxfTipoConta.setText(p.getTipoDeConta() );
          jtxfCodClassif.setText(p.getCodigoClassificacao());
          jtxfNomeConta.setText(p.getNomeDaConta());
          //...............................................

          //-------------------------------------------------------------------
          setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
          String strNovoCodigo = "";
          intStatus = 0; //0=inativo, 1=incluir, 2=alterar
          bloquearCampos();
          bolPodeGravar = false; 

 } //Fim excluirRegistro

  //====================== Alt + Tecla ==============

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
  public class MostrarPlanoContas extends AbstractAction 
  {
    public MostrarPlanoContas() 
    {
      putValue(NAME, "Mostrar Plano de Contas");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_M));
    }
    public void actionPerformed(ActionEvent ae) 
    {    
      //new MostrarPlanoDeContasGui(conn);   
      new MostrarPlanoDeContasGui(PlanoDeContasGui.this, "Mostrar Plano de Contas", "Versao JDialog", conn);      
      //if(intStatus > 0)
      //{
      //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
      //  return;
      //}
      //JOptionPane.showMessageDialog(null, "Apertou Alt+M");
    }
  }
  //--------------------------------------------------
  // Escolher ou Alterar Codigo Cont�bil Alt+C
  public class EscolherOuAlterarCodigoContabil extends AbstractAction 
  {
    public EscolherOuAlterarCodigoContabil() 
    {
      putValue(NAME, "C�digo Cont�bil");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_C));
    }
    public void actionPerformed(ActionEvent ae) 
    {    
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+C");
    }
  }
  //--------------------------------------------------
  // Escolher ou Alterar Nome da Conta   Alt+N
  public class EscolherOuAlterarNomeDaConta extends AbstractAction 
  {
    public EscolherOuAlterarNomeDaConta() 
    {
      putValue(NAME, "Nome da Conta");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_N));
    }
    public void actionPerformed(ActionEvent ae) 
    {    
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+N");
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
        //new MostrarPlanoDeContasGui(conn);  

  }
  //====================================================

  //---------------------------------------------------
  public void bloquearCampos()
  {
    jtxfCodRed.setEditable(false);
    jtxfCodRed.setBackground(Color.orange);

    jtxfTipoConta.setEditable(false);
    jtxfTipoConta.setBackground(Color.orange);

    jtxfCodClassif.setEditable(false);
    jtxfCodClassif.setBackground(Color.orange);

    jtxfNomeConta.setEditable(false);
    jtxfNomeConta.setBackground(Color.cyan);

    jtxfProcurarCodRed.setEditable(true);
    jtxfProcurarCodRed.setBackground(Color.white);

    jtxfProcurarCodigoContabil.setEditable(true);
    jtxfProcurarCodigoContabil.setBackground(Color.white);
  }
  
  public void desBloquearCampos()
  {

    switch(intStatus)
    {
      case 1:
         jchbxCodigoContabil.setSelected(false);
         jchbxNomeDaConta.setSelected(false);
         jtxfCodClassif.setEditable(false);
         jtxfCodClassif.setBackground(Color.orange);

         break;
      case 2:
         jchbxCodigoContabil.setSelected(true);
         jchbxNomeDaConta.setSelected(true);
         jtxfCodClassif.setEditable(true);           
         jtxfCodClassif.setBackground(Color.white);  // se checkbox codigocontabil = marcado
                                                     // .getState(true|false)
         break;
    }
 
    jtxfCodRed.setEditable(false);
    jtxfCodRed.setBackground(Color.orange);

    jtxfTipoConta.setEditable(false);
    jtxfTipoConta.setBackground(Color.orange);


    jtxfNomeConta.setEditable(true);
    jtxfNomeConta.setBackground(Color.white);

    jtxfProcurarCodRed.setEditable(true);
    jtxfProcurarCodRed.setBackground(Color.cyan);

    jtxfProcurarCodigoContabil.setEditable(false);
    jtxfProcurarCodigoContabil.setBackground(Color.cyan);
  }
  //-----------------------------------------------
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



} //Fim PlanoDeContasGui


//=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=.=


