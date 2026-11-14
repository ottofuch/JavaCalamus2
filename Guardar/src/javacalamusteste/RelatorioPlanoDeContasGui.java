package javacalamusteste;

// RelatorioPlanoDeContasGui 30-01-2006 Dialog

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

//..............................
import java.util.*;
import java.io.*;
//import java.text.*;
//import java.util.Date;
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

  public RelatorioPlanoDeContasGui(Frame f, String title, String message) 
  public RelatorioPlanoDeContasGui(JDialog f, String title, String message, Connection con) 
  public RelatorioPlanoDeContasGui(Frame f, String title, String message, Connection con) 

  public void executarRelatorioPlanoDeContasGui(Connection con) 
  public void ajuda()
  public void okLinhas()
  public void voltar()
  public void planoDeContas()
  public void salvarTexto()
  public void recuperarTexto()
  public void gerarRelatorioEmArquivo()
  public int gerarRelatorio()
  public void impressoraMatricial()
  public void impressoraGrafica()
  public void ativarConexaoFirebirdLancamentos()



 */


public class RelatorioPlanoDeContasGui extends JDialog //JFrame 
{
  JPanel contentPane;
  JPanel jpnlOpcoes = new JPanel();
  JPanel jpnlTipoDeRelatorio = new JPanel();
  JPanel jpnlCriterioDaOrdem = new JPanel();
  JPanel jpnlEscolherLinhas = new JPanel();

  JButton jbtnGerarRelatorio = new JButton();
  JButton jbtnSalvarTexto = new JButton();
  JButton jbtnRecuperarTexto = new JButton();
  JButton jbtnImpressoraMatricial = new JButton();
  JButton jbtnImpressoraGrafica = new JButton();
  JButton jbtnPlanoDeContas = new JButton();
  JButton jbtnAjuda = new JButton();
  JButton jbtnVoltar = new JButton();

  JTextArea jtxfPlanoDeContas = new JTextArea();

  JScrollPane jscrollpps = new JScrollPane();
  String strAjuda = "";
  int intStatusAjuda     = 0;


  Border border1;
  TitledBorder titledBorder1;
  Border border2;
  TitledBorder titledBorder2;
  Border border3;
  TitledBorder titledBorder3;
  Border border4;
  TitledBorder titledBorder4;

  JRadioButton jrbtbAnaliticasESinteticas = new JRadioButton();
  JRadioButton jrbtnSoContasAnaliticas    = new JRadioButton();
  JRadioButton jrbtnSoContasSinteticas    = new JRadioButton();
  final ButtonGroup groupOpcoes           = new ButtonGroup();

  JRadioButton jrbtnClassificacaoContabil = new JRadioButton();
  JRadioButton jrbtnCodigoReduzido        = new JRadioButton();
  JRadioButton jrbtnNomeDaConta           = new JRadioButton();
  final ButtonGroup groupOrdem            = new ButtonGroup();

  JRadioButton jrbtnTodoPlanoDeContas     = new JRadioButton();
  JRadioButton jrbtnUmGrupoDeContas       = new JRadioButton();
  final ButtonGroup groupTipo             = new ButtonGroup();

  JLabel jlblClassificacaoContabil = new JLabel();
  JTextField jtxfClassificacaoContabil = new JTextField();
  JComboBox jcbxEcolherLinhas = new JComboBox();
  JButton jbtnOkLinhas = new JButton();

  boolean bolNaoPermitidoGerar  = true;
  int     intPrimeiraFolha      = 0;
  int     intMaxLinhas          = 0;
  int     intPrimeiraFolhaNaoOK = 0;
  int     intMaxLinhasNaoOK     = 0;
  int     intTipoImpressao      = 0; // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
  int     intFolhaInicial       = 0;



//  .jrbtbAnaliticasESinteticas  E
//  .jrbtnSoContasAnaliticas     A
//  .jrbtnSoContasSinteticas     S
//  .jrbtnClassificacaoContabil  C
//  .jrbtnCodigoReduzido         R
//  .jrbtnNomeDaConta            N
//  .jrbtnTodoPlanoDeContas      T
//  .jrbtnUmGrupoDeContas        G
//  jtxfPlanoDeContas  TextoPlanoDeContas         P//= new JTextArea();

  private Action AnaliticasESinteticas = new AnaliticasESinteticas();
  private Action SoContasAnaliticas    = new SoContasAnaliticas();
  private Action SoContasSinteticas    = new SoContasSinteticas();
  private Action ClassificacaoContabil = new ClassificacaoContabil();
  private Action CodigoReduzido        = new CodigoReduzido();
  private Action NomeDaConta           = new NomeDaConta();
  private Action TodoPlanoDeContas     = new TodoPlanoDeContas();
  private Action UmGrupoDeContas       = new UmGrupoDeContas();
  //private Action TextoPlanoDeContas    = new TextoPlanoDeContas();

  final static String newline = "\n";
  Connection conn = null;
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy; 

  //====================================================
  public RelatorioPlanoDeContasGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarRelatorioPlanoDeContasGui(conn);
  }
  //----------------------------------------
  public RelatorioPlanoDeContasGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarRelatorioPlanoDeContasGui(conn);
  }
  //----------------------------------------
  public RelatorioPlanoDeContasGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarRelatorioPlanoDeContasGui(conn);
  }
  //-----------------------------------------
  public void executarRelatorioPlanoDeContasGui(Connection con) 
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
/*
       //...... aproveitar ...............................
       //  strConsultaSQL = "SELECT * from lancamaux";
       //  setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
       //  try
       //  {
       //    m_dataLancAux.retrieveDataPCLTD(strConsultaSQL, conn);
       //  }
       //  catch(Exception ex)
       //  {
       //    JOptionPane.showMessageDialog(LancamentoMultiploAuxiliarGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
       //  }
       //  if(conn == null){JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
       //  setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
       //  m_title.setText(m_dataLancAux.getTitle());
       //  m_table.tableChanged(new TableModelEvent(m_dataLancAux));
       //...........................................
       //===============================================
       //................................................. 
//       preencherCamposDaTabela(intPosicao);
//       obterSomasDeLancamAuxAbsoluta(conn);
*/    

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

  //=====================================================

  //------------------------------------------------
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();

    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder1 = new TitledBorder(border1," Op��es ");
    titledBorder1 = new TitledBorder(border1, " Op��es ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border2 = new EtchedBorder(EtchedBorder.RAISED,Color.white,new Color(148, 145, 140));
//  titledBorder2 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Crit�rio da Ordem ");
    titledBorder2 = new TitledBorder(border2, " Crit�rio da Ordem ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border3 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder3 = new TitledBorder(border3, " Tipo de Relat�rio ");
    titledBorder3 = new TitledBorder(border3, " Tipo de Relat�rio ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border4 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder4 = new TitledBorder(border4," Escolher Linhas ");
    titledBorder4 = new TitledBorder(border4, " Escolher Linhas F12",0,0,new java.awt.Font("Dialog", 0, 11)); 

    contentPane.setLayout(null);

    this.setSize(new Dimension(771, 510));
    this.setTitle("Relat�rio Plano de Contas  30-01-2006 Dialog");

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


    jpnlOpcoes.setBorder(titledBorder1);
    jpnlOpcoes.setBounds(new Rectangle(15, 27, 196, 109));
    jpnlOpcoes.setLayout(null);
    jpnlTipoDeRelatorio.setBorder(titledBorder3);
    jpnlTipoDeRelatorio.setBounds(new Rectangle(217, 29, 195, 111));
    jpnlTipoDeRelatorio.setLayout(null);
    jpnlCriterioDaOrdem.setBorder(titledBorder2);
    jpnlCriterioDaOrdem.setBounds(new Rectangle(15, 151, 198, 104));
    jpnlCriterioDaOrdem.setLayout(null);
    jpnlEscolherLinhas.setBorder(titledBorder4);
    jpnlEscolherLinhas.setBounds(new Rectangle(221, 154, 195, 101));
    jpnlEscolherLinhas.setLayout(null);

    jbtnGerarRelatorio.setBounds(new Rectangle(425, 34, 133, 25));
    jbtnGerarRelatorio.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnGerarRelatorio.setMargin(new Insets(2, 1, 2, 1));
    jbtnGerarRelatorio.setText("Gerar Relat�rio F8");
    jbtnGerarRelatorio.setFocusable(false);
    jbtnGerarRelatorio.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnSalvarTexto.setBounds(new Rectangle(428, 77, 130, 25));
    jbtnSalvarTexto.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnSalvarTexto.setMargin(new Insets(2, 1, 2, 1));
    jbtnSalvarTexto.setText("Salvar Texto F6");
    jbtnSalvarTexto.setFocusable(false);
    jbtnSalvarTexto.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnRecuperarTexto.setBounds(new Rectangle(428, 115, 130, 25));
    jbtnRecuperarTexto.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnRecuperarTexto.setMargin(new Insets(2, 1, 2, 1));
    jbtnRecuperarTexto.setText("Recuperar Texto F7 ");
    jbtnRecuperarTexto.setFocusable(false);
    jbtnRecuperarTexto.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnImpressoraMatricial.setBounds(new Rectangle(430, 160, 158, 40));
    jbtnImpressoraMatricial.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnImpressoraMatricial.setMargin(new Insets(2, 1, 2, 1));
    jbtnImpressoraMatricial.setText("Impressora Matricial F9");
    jbtnImpressoraMatricial.setFocusable(false);
    jbtnImpressoraMatricial.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnImpressoraGrafica.setBounds(new Rectangle(430, 213, 159, 38));
    jbtnImpressoraGrafica.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnImpressoraGrafica.setMargin(new Insets(2, 1, 2, 1));
    jbtnImpressoraGrafica.setText("Impressora Gr�fica F10");
    jbtnImpressoraGrafica.setFocusable(false);
    jbtnImpressoraGrafica.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnPlanoDeContas.setBounds(new Rectangle(580, 33, 165, 25));
    jbtnPlanoDeContas.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnPlanoDeContas.setText("Plano de Contas F5");
    jbtnPlanoDeContas.setFocusable(false);
    jbtnPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnAjuda.setBounds(new Rectangle(599, 74, 129, 25));
    jbtnAjuda.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnAjuda.setMargin(new Insets(2, 1, 2, 1));
    jbtnAjuda.setText("Ajuda F1");
    jbtnAjuda.setFocusable(false);
    jbtnAjuda.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnVoltar.setBounds(new Rectangle(630, 196, 92, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnOkLinhas.setBounds(new Rectangle(36, 56, 110, 25));
    jbtnOkLinhas.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnOkLinhas.setMargin(new Insets(2, 1, 2, 1));
    jbtnOkLinhas.setText("OK Linhas F3");
    jbtnOkLinhas.setFocusable(false);
    jbtnOkLinhas.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfPlanoDeContas.setBorder(BorderFactory.createLineBorder(Color.black));
    jtxfPlanoDeContas.setText("");
    jtxfPlanoDeContas.setLineWrap(false); //true);
    jtxfPlanoDeContas.setBounds(new Rectangle(16, 269, 699, 184));
    jtxfPlanoDeContas.setFocusable(true); // false); //
    jtxfPlanoDeContas.setEditable(true);  //false);  //
    jtxfPlanoDeContas.setFont(new java.awt.Font("MonoSpaced",0,12)); 
    //JOptionPane.showMessageDialog(null,jtxfPlanoDeContas.getFont());

    strAjuda = "";
    //..........................................................
    jscrollpps.setBorder(BorderFactory.createLineBorder(Color.black));
    jscrollpps.setBounds(new Rectangle(16, 269, 699, 184));   //14, 274, 675, 164));
    jscrollpps.setFocusable(false);
    //..........................................................


//  jrbtbAnaliticasESinteticas  E
//  jrbtnSoContasAnaliticas     A
//  jrbtnSoContasSinteticas     S
//  groupOpcoes
//  jrbtnClassificacaoContabil  C
//  jrbtnCodigoReduzido         R
//  jrbtnNomeDaConta            N
//  groupOrdem
//  jrbtnTodoPlanoDeContas      T
//  jrbtnUmGrupoDeContas        G
//  groupTipo

//  jbtnOKProcurarClave = new JButton(OKProcurarClave);

    //-------------------- opcoes -------------------- 
  jrbtbAnaliticasESinteticas = new JRadioButton(AnaliticasESinteticas);
    jrbtbAnaliticasESinteticas.setEnabled(true);
    jrbtbAnaliticasESinteticas.setFont(new java.awt.Font("Dialog", 1, 11));
    jrbtbAnaliticasESinteticas.setMargin(new Insets(2, 1, 2, 1));
    jrbtbAnaliticasESinteticas.setSelected(true);
    //jrbtbAnaliticasESinteticas.setText("Anal�ticas e Sint�ticas");
    jrbtbAnaliticasESinteticas.setBounds(new Rectangle(23, 24, 156, 23));
    jrbtbAnaliticasESinteticas.setActionCommand("optodas");
    jrbtbAnaliticasESinteticas.setFocusable(false);
    jrbtbAnaliticasESinteticas.setFont(new java.awt.Font("Dialog", 0, 11));

  jrbtnSoContasAnaliticas = new JRadioButton(SoContasAnaliticas);
    jrbtnSoContasAnaliticas.setFont(new java.awt.Font("Dialog", 1, 11));
    jrbtnSoContasAnaliticas.setMargin(new Insets(2, 1, 2, 1));
    //jrbtnSoContasAnaliticas.setText("S� Contas Anal�ticas");
    jrbtnSoContasAnaliticas.setBounds(new Rectangle(21, 45, 158, 23));
    jrbtnSoContasAnaliticas.setActionCommand("opanaliticas");
    jrbtnSoContasAnaliticas.setFocusable(false);
    jrbtnSoContasAnaliticas.setFont(new java.awt.Font("Dialog", 0, 11));

  jrbtnSoContasSinteticas = new JRadioButton(SoContasSinteticas);
    jrbtnSoContasSinteticas.setFont(new java.awt.Font("Dialog", 1, 11));
    jrbtnSoContasSinteticas.setMargin(new Insets(2, 1, 2, 1));
    //jrbtnSoContasSinteticas.setText("So Contas Sint�ticas");
    jrbtnSoContasSinteticas.setBounds(new Rectangle(21, 69, 163, 23));
    jrbtnSoContasSinteticas.setActionCommand("opsinteticas");
    jrbtnSoContasSinteticas.setFocusable(false);
    jrbtnSoContasSinteticas.setFont(new java.awt.Font("Dialog", 0, 11));


    groupOpcoes.add(jrbtbAnaliticasESinteticas);
    groupOpcoes.add(jrbtnSoContasAnaliticas);
    groupOpcoes.add(jrbtnSoContasSinteticas);

    //------------------- ordem ---------------------------
  jrbtnClassificacaoContabil = new JRadioButton(ClassificacaoContabil);
    jrbtnClassificacaoContabil.setEnabled(true);
    jrbtnClassificacaoContabil.setFont(new java.awt.Font("Dialog", 1, 11));
    jrbtnClassificacaoContabil.setMargin(new Insets(2, 1, 2, 1));
    jrbtnClassificacaoContabil.setSelected(true);
    //jrbtnClassificacaoContabil.setText("Classifica��o Cont�bil");
    jrbtnClassificacaoContabil.setBounds(new Rectangle(16, 23, 161, 23));
    jrbtnClassificacaoContabil.setActionCommand("ordclasscont");
    jrbtnClassificacaoContabil.setFocusable(false);
    jrbtnClassificacaoContabil.setFont(new java.awt.Font("Dialog", 0, 11));

  jrbtnCodigoReduzido = new JRadioButton(CodigoReduzido);
    jrbtnCodigoReduzido.setFont(new java.awt.Font("Dialog", 1, 11));
    jrbtnCodigoReduzido.setMargin(new Insets(2, 1, 2, 1));
    //jrbtnCodigoReduzido.setText("C�digo Reduzido");
    jrbtnCodigoReduzido.setBounds(new Rectangle(17, 43, 167, 23));
    jrbtnCodigoReduzido.setActionCommand("ordcodred");
    jrbtnCodigoReduzido.setFocusable(false);
    jrbtnCodigoReduzido.setFont(new java.awt.Font("Dialog", 0, 11));

  jrbtnNomeDaConta = new JRadioButton(NomeDaConta);
    jrbtnNomeDaConta.setFont(new java.awt.Font("Dialog", 1, 11));
    jrbtnNomeDaConta.setMargin(new Insets(2, 1, 2, 1));
    //jrbtnNomeDaConta.setText("Nome da Conta");
    jrbtnNomeDaConta.setBounds(new Rectangle(18, 65, 166, 23));
    jrbtnNomeDaConta.setActionCommand("ordnome");
    jrbtnNomeDaConta.setFocusable(false);
    jrbtnNomeDaConta.setFont(new java.awt.Font("Dialog", 0, 11));

    groupOrdem.add(jrbtnClassificacaoContabil);
    groupOrdem.add(jrbtnCodigoReduzido);
    groupOrdem.add(jrbtnNomeDaConta);

    //--------------------- tipo -----------------------
  jrbtnTodoPlanoDeContas = new JRadioButton(TodoPlanoDeContas);
    jrbtnTodoPlanoDeContas.setEnabled(true);
    jrbtnTodoPlanoDeContas.setFont(new java.awt.Font("Dialog", 1, 11));
    jrbtnTodoPlanoDeContas.setMargin(new Insets(2, 1, 2, 1));
    jrbtnTodoPlanoDeContas.setSelected(true);
    //jrbtnTodoPlanoDeContas.setText("Todo Plano de Contas");
    jrbtnTodoPlanoDeContas.setBounds(new Rectangle(15, 17, 162, 23));
    jrbtnTodoPlanoDeContas.setActionCommand("tiptodoplano");
    jrbtnTodoPlanoDeContas.setFocusable(false);
    jrbtnTodoPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 11));

  jrbtnUmGrupoDeContas = new JRadioButton(UmGrupoDeContas);
    jrbtnUmGrupoDeContas.setFont(new java.awt.Font("Dialog", 1, 11));
    jrbtnUmGrupoDeContas.setMargin(new Insets(2, 1, 2, 1));
    //jrbtnUmGrupoDeContas.setText("Um Grupo de Contas");
    jrbtnUmGrupoDeContas.setBounds(new Rectangle(14, 38, 162, 23));
    jrbtnUmGrupoDeContas.setActionCommand("tipgrupo");
    jrbtnUmGrupoDeContas.setFocusable(false);
    jrbtnUmGrupoDeContas.setFont(new java.awt.Font("Dialog", 0, 11));

    groupTipo.add(jrbtnTodoPlanoDeContas);
    groupTipo.add(jrbtnUmGrupoDeContas);
  
    //------------------- fim radio buttons -------------------------------

    jlblClassificacaoContabil.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblClassificacaoContabil.setText("Classifica��o Cont�bil F11");
    jlblClassificacaoContabil.setBounds(new Rectangle(18, 59, 157, 15));
    jlblClassificacaoContabil.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfClassificacaoContabil.setText("");
    jtxfClassificacaoContabil.setBounds(new Rectangle(17, 78, 160, 21));
    jtxfClassificacaoContabil.setFocusable(true); //false);
    jtxfClassificacaoContabil.setEditable(true);
    jtxfClassificacaoContabil.setFont(new java.awt.Font("Dialog", 0, 11));

    jcbxEcolherLinhas.setBounds(new Rectangle(23, 24, 134, 21));
    //jcbxEcolherLinhas.setFocusable(false);    
    jcbxEcolherLinhas.addItem("60");
    jcbxEcolherLinhas.addItem("96");
    jcbxEcolherLinhas.setEditable(true);
    jcbxEcolherLinhas.setFont(new java.awt.Font("Dialog", 0, 11));

    jpnlOpcoes.add(jrbtnSoContasSinteticas, null);
    jpnlOpcoes.add(jrbtnSoContasAnaliticas, null);
    jpnlOpcoes.add(jrbtbAnaliticasESinteticas, null);
    contentPane.add(jpnlCriterioDaOrdem, null);
    jpnlCriterioDaOrdem.add(jrbtnClassificacaoContabil, null);
    jpnlCriterioDaOrdem.add(jrbtnCodigoReduzido, null);
    jpnlCriterioDaOrdem.add(jrbtnNomeDaConta, null);
    contentPane.add(jtxfPlanoDeContas, null);
    contentPane.add(jpnlTipoDeRelatorio, null);
    jpnlTipoDeRelatorio.add(jrbtnUmGrupoDeContas, null);
    jpnlTipoDeRelatorio.add(jlblClassificacaoContabil, null);
    jpnlTipoDeRelatorio.add(jtxfClassificacaoContabil, null);
    jpnlTipoDeRelatorio.add(jrbtnTodoPlanoDeContas, null);
    contentPane.add(jpnlEscolherLinhas, null);
    contentPane.add(jpnlOpcoes, null);
    jpnlEscolherLinhas.add(jcbxEcolherLinhas, null);
    jpnlEscolherLinhas.add(jbtnOkLinhas, null);
    contentPane.add(jbtnGerarRelatorio, null);
    contentPane.add(jbtnSalvarTexto, null);
    contentPane.add(jbtnRecuperarTexto, null);
    contentPane.add(jbtnImpressoraMatricial, null);
    contentPane.add(jbtnImpressoraGrafica, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jbtnPlanoDeContas, null);
    contentPane.add(jbtnAjuda, null);

    //...................................
    contentPane.add(jscrollpps, null);
    jscrollpps.getViewport().setBackground(jtxfPlanoDeContas.getBackground());
    jscrollpps.getViewport().add(jtxfPlanoDeContas); 
    //...................................


    //this.setVisible(true);


    jbtnAjuda.addActionListener(new java.awt.event.ActionListener() // Voltar  Button1
    {
      public void actionPerformed(ActionEvent ev)
      {
        ajuda(); 
      }
    }); //              F1 
    //........................................................
    jbtnOkLinhas.addActionListener(new java.awt.event.ActionListener() // Voltar  Button1
    {
      public void actionPerformed(ActionEvent ev)
      {
        okLinhas(); 
      }
    }); //           F3
    //..................................................
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener() // Voltar  Button1
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar(); 
        //dispose();  //System.exit(0);
      }
    });
    //........................................................
    jbtnSalvarTexto.addActionListener(new java.awt.event.ActionListener() // Voltar  Button1
    {
      public void actionPerformed(ActionEvent ev)
      {
        salvarTexto(); 
      }
    }); //        F6
    //........................................................
    jbtnRecuperarTexto.addActionListener(new java.awt.event.ActionListener() // Voltar  Button1
    {
      public void actionPerformed(ActionEvent ev)
      {
        recuperarTexto(); 
      }
    }); //     F7
    //........................................................
    jbtnImpressoraMatricial.addActionListener(new java.awt.event.ActionListener() // Voltar  Button1
    {
      public void actionPerformed(ActionEvent ev)
      {
        impressoraMatricial(); 
      }
    }); //F9
    //........................................................
    jbtnGerarRelatorio.addActionListener(new java.awt.event.ActionListener() // Voltar  Button1
    {
      public void actionPerformed(ActionEvent ev)
      {
        gerarRelatorioEmArquivo();//gerarRelatorio(); 
      }
    }); //     F8
    //........................................................
    jbtnImpressoraGrafica.addActionListener(new java.awt.event.ActionListener() // Voltar  Button1
    {
      public void actionPerformed(ActionEvent ev)
      {
        impressoraGrafica(); 
      }
    }); //  F10

    //.........................................
    jbtnPlanoDeContas.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         planoDeContas();
         //new MostrarPlanoDeContasGui();
      } 
    });

    this.setVisible(true);

  } //Fim Init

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
          //ExcluirRegistrosDeumPeriodoGui d = new ExcluirRegistrosDeumPeriodoGui(f, "Excluir Registros de um Per�odo",
          //                        "Versao JDialog", con); //"Teste");  
          RelatorioPlanoDeContasGui d = new RelatorioPlanoDeContasGui(f, "Relatorio Plano De Contas", "Versao JDialog", con); 
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

    //RelatorioPlanoDeContasGui frame = new RelatorioPlanoDeContasGui();
    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //frame.setVisible(true);
  }
  //========================================================

  //============================================================================
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 

       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if (
             aComponent.equals(jtxfPlanoDeContas)          || //= new JTextArea();
             aComponent.equals(jtxfClassificacaoContabil)  || //= new JTextField();
             aComponent.equals(jbtnGerarRelatorio)         || //F8
             aComponent.equals(jbtnSalvarTexto)            || //F6
             aComponent.equals(jbtnRecuperarTexto)         || //F7
             aComponent.equals(jbtnImpressoraMatricial)    || //F9
             aComponent.equals(jbtnImpressoraGrafica)      || //F10
             aComponent.equals(jbtnPlanoDeContas)          || //F5 
             aComponent.equals(jbtnAjuda)                  || //F1
             aComponent.equals(jbtnVoltar)                 || //F4
             aComponent.equals(jbtnOkLinhas)               || //F3
             aComponent.equals(jrbtbAnaliticasESinteticas) || //E
             aComponent.equals(jrbtnSoContasAnaliticas)    || //A
             aComponent.equals(jrbtnSoContasSinteticas)    || //S
             aComponent.equals(jrbtnClassificacaoContabil) || //C
             aComponent.equals(jrbtnCodigoReduzido)        || //R
             aComponent.equals(jrbtnNomeDaConta)           || //N
             aComponent.equals(jrbtnTodoPlanoDeContas)     || // T
             aComponent.equals(jrbtnUmGrupoDeContas)       || //G
             aComponent.equals(jcbxEcolherLinhas)          )  //E    //= new JComboBox();
         { 
           return RelatorioPlanoDeContasGui.this;
         } 
         return RelatorioPlanoDeContasGui.this;
     } 

//  jtxfPlanoDeContas           P//= new JTextArea();
//  jtxfClassificacaoContabil //= new JTextField();
//  jbtnGerarRelatorio          F8
//  jbtnSalvarTexto             F6
//  jbtnRecuperarTexto          F7
//  jbtnImpressoraMatricial     F9
//  jbtnImpressoraGrafica       F10
//  jbtnPlanoDeContas           F5 
//  jbtnAjuda                   F1
//  jbtnVoltar                  F4
//  jbtnOkLinhas                F3
//  jrbtbAnaliticasESinteticas  E
//  jrbtnSoContasAnaliticas     A
//  jrbtnSoContasSinteticas     S
//  groupOpcoes
//  jrbtnClassificacaoContabil  C
//  jrbtnCodigoReduzido         R
//  jrbtnNomeDaConta            N
//  groupOrdem
//  jrbtnTodoPlanoDeContas      T
//  jrbtnUmGrupoDeContas        G
//  groupTipo
//  jcbxEcolherLinhas           E    //= new JComboBox();

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
       if (
             aComponent.equals(jtxfPlanoDeContas)          || //= new JTextArea();
             aComponent.equals(jtxfClassificacaoContabil)  || //= new JTextField();
             aComponent.equals(jbtnGerarRelatorio)         || //F8
             aComponent.equals(jbtnSalvarTexto)            || //F6
             aComponent.equals(jbtnRecuperarTexto)         || //F7
             aComponent.equals(jbtnImpressoraMatricial)    || //F9
             aComponent.equals(jbtnImpressoraGrafica)      || //F10
             aComponent.equals(jbtnPlanoDeContas)          || //F5 
             aComponent.equals(jbtnAjuda)                  || //F1
             aComponent.equals(jbtnVoltar)                 || //F4
             aComponent.equals(jbtnOkLinhas)               || //F3
             aComponent.equals(jrbtbAnaliticasESinteticas) || //E
             aComponent.equals(jrbtnSoContasAnaliticas)    || //A
             aComponent.equals(jrbtnSoContasSinteticas)    || //S
             aComponent.equals(jrbtnClassificacaoContabil) || //C
             aComponent.equals(jrbtnCodigoReduzido)        || //R
             aComponent.equals(jrbtnNomeDaConta)           || //N
             aComponent.equals(jrbtnTodoPlanoDeContas)     || // T
             aComponent.equals(jrbtnUmGrupoDeContas)       || //G
             aComponent.equals(jcbxEcolherLinhas)          )  //E    //= new JComboBox();
       {
         return RelatorioPlanoDeContasGui.this;
       } 
       return RelatorioPlanoDeContasGui.this; 
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
         return RelatorioPlanoDeContasGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return RelatorioPlanoDeContasGui.this; 
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
         return RelatorioPlanoDeContasGui.this;
     }

   }


  //=================================================
//  .jbtnAjuda                   F1
//  .jbtnOkLinhas                F3
//  .jbtnVoltar                  F4
//  .jbtnPlanoDeContas           F5 
//  .jbtnSalvarTexto             F6
//  .jbtnRecuperarTexto          F7
//  .jbtnGerarRelatorio          F8
//  .jbtnImpressoraMatricial     F9
//  .jbtnImpressoraGrafica       F10

  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if(     keyCode == KeyEvent.VK_F1)   {ajuda()              ; }
      else if(keyCode == KeyEvent.VK_F3)   {okLinhas()           ; }
      else if(keyCode == KeyEvent.VK_F4)   {voltar()             ; }
      else if(keyCode == KeyEvent.VK_F5)   {planoDeContas()      ; }
      else if(keyCode == KeyEvent.VK_F6)   {salvarTexto()        ; }
      else if(keyCode == KeyEvent.VK_F7)   {recuperarTexto()     ; }
      else if(keyCode == KeyEvent.VK_F8)   {gerarRelatorioEmArquivo();} //gerarRelatorio()     ; }
      else if(keyCode == KeyEvent.VK_F9)   {impressoraMatricial(); }
      else if(keyCode == KeyEvent.VK_F10)  {impressoraGrafica()  ; }
      else if(keyCode == KeyEvent.VK_F11)  {jtxfClassificacaoContabil.requestFocus(); }
      else if(keyCode == KeyEvent.VK_F12)  {jcbxEcolherLinhas.requestFocus()        ; }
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
  //  jbtnAjuda                   F1
  public void ajuda()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F1" );
    if(intStatusAjuda == 0)
    {
      strAjuda = 
      " Sequ�ncia de Opera��es (Clique dentro e use PageUp e PageDown para " + "\n" +
      " ler)" + "\n" + "\n" +
      "  a) Escolha outra Op��o se for seu desejo" + "\n" +
      "  b) Mude o Criterio de Ordem se for seu desejo" + "\n" +
      "  c) Mude o Tipo de Relat�rio se for seu desejo" + "\n" +
      "     Se optar por um Grupo de Contas, digite a Classificacao Cont�bil" + "\n" +
      "  d) Escolher linhas por p�gina e apertar o bot�o [OK Linhas] " + "\n" +
      "        60 linhas para impressora matricial " + "\n" +
      "        96 linhas para impressora laser HP " + "\n" +
      "        Digitar manualmente o numero de linhas para outras " + "\n" +
      "           impressoras, tais como a jato de tinta " + "\n" +
      "  e) Apertar botao [Gerar Relatorio] " + "\n" +
      "  f) Apertar bot�o [Salvar Texto] (obrigat�rio com impressora " + "\n" +
      "     matricial)" + "\n" +
      "  g) Apertar bot�o [Imprimir Texto] " + "\n" +
      "     (Se foram escolhidas 60 linhas, vai aparecer uma tela preta " + "\n" +
      "      com um menu - selecionar a op��o 4 - Plano de Contas) " + "\n";
      intStatusAjuda = 1;
      jtxfPlanoDeContas.setText(strAjuda);
    }
    else
    { 
      strAjuda = "";
      intStatusAjuda = 0; 
      jtxfPlanoDeContas.setText(strAjuda);
    }
  }
  //-------------------------------------------------------------------  
  //  jbtnOkLinhas                F3
  public void okLinhas()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F3" );
    UCalamGeral calamGeral = new UCalamGeral();

    //------------------------ Linhas por P�gina --------------------
    //int intLinhas = 0;

    String strMaxLinhas = "";
    strMaxLinhas = jcbxEcolherLinhas.getSelectedItem().toString();

    if(calamGeral.verSeStringSoTemNumeros(strMaxLinhas.trim()) == true) // jcbxEcolherLinhas.getSelectedItem().toString()) == true)
    {
       JOptionPane.showMessageDialog(RelatorioPlanoDeContasGui.this, jcbxEcolherLinhas.getSelectedItem().toString() + " linhas\nSe voc� digitou um valor diferente, aperte Enter depois de digitar");
    }
    else
    {
       JOptionPane.showMessageDialog(RelatorioPlanoDeContasGui.this, "Selecione a quantidade de Linhas por P�gina;\nSe digitar valor diferente de 60 ou 96\naperte Enter" , "Error", JOptionPane.ERROR_MESSAGE);
       return;
    }
    //...................................................
    intMaxLinhas =  Integer.parseInt(strMaxLinhas); 
  }

  //-------------------------------------------------------------------
  //  jbtnVoltar               F4
  public void voltar()
  {
    dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //  jbtnPlanoDeContas           F5 
  public void planoDeContas()
  {
    //JOptionPane.showMessageDialog(null,"Temporariamente desativado" );
    new MostrarPlanoDeContasGui(RelatorioPlanoDeContasGui.this, "Mostrar Plano de Contas", "Versao JDialog", conn);      
  }
  //-------------------------------------------------------------------  

  //  jbtnSalvarTexto             F6
  public void salvarTexto()
  {
     int intQuantidadeDeLinhas = 0;
     if(jtxfPlanoDeContas.getText().trim().equals(""))   
     {
        JOptionPane.showMessageDialog(null,"N�o h� Texto para Salvar" ); 
        return;
     }
     else
     {
        intQuantidadeDeLinhas = jtxfPlanoDeContas.getLineCount();
        //JOptionPane.showMessageDialog(null,"Quantidade de Linhas " + intQuantidadeDeLinhas);      
     }
     //---------------------- Abrir arquivo de saida ---------------------     
     FileOutputStream fout;
     int    intCaractereExportar = 0;
     String strLinhaExportar     = "";

     try
     {
       fout = new FileOutputStream("RelPCont.txt");
     }
     catch(FileNotFoundException e)
     {
       //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
       JOptionPane.showMessageDialog(null,"221 Erro ao abrir arquivo de saida PlanCont.txt");
       return;
     }
     //......................................................

     strLinhaExportar = jtxfPlanoDeContas.getText();

     try
     {
       for(int intK = 0; intK < strLinhaExportar.length(); intK++)
       {
          intCaractereExportar = strLinhaExportar.charAt(intK); //, intK+1) ;
          fout.write(intCaractereExportar);
       }
     }         
     catch(IOException e)
     {
        System.out.println("Erro de Arquivo de Saida");
     }
     //---------------------------------------------------------------
     try
     {
      fout.close();
     }
     catch(Exception e)
     {
       System.out.println("erro ao fechar arquivo PlanCont.txt");
     }
     //------------------------------------------------------------


  }
  //-------------------------------------------------------------------  
  //  jbtnRecuperarTexto          F7
  public void recuperarTexto()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F7" );
    String strLinha = "";
    int intI        = 0;

    UCalamGeral  calamgeral  = new UCalamGeral();
    UPlanoContas planoContas = new UPlanoContas();

    //--------------------------------------------------------
    //conn = con;
    if(conn == null)
    try 
    {
      ativarConexaoFirebirdLancamentos();
    }  //Fim Try
    catch(Exception ex) 
    {
      ex.printStackTrace();
    }
    //--------------------------------------------------------
    byte buff[] = new byte[1];
    try 
    {
      InputStream fileIn = new FileInputStream("RelPCont.txt");
      while(( intI =  fileIn.read(buff)) != -1)
      {
        String strCaractere = new String(buff);
        if(strCaractere.equals("\n") == true)
        {
          strLinha += strCaractere;
          jtxfPlanoDeContas.append(strLinha);
          //..........................................
          strLinha = "";
        }
        else
        {
          strLinha += strCaractere;
        }
      }
    }
    catch(FileNotFoundException e) 
    {
    }
    catch(IOException e) 
    {
    }
    //------------------------------



  }
  //-------------------------------------------------------------------  
  //  jbtnGerarRelatorio          F8
  public void gerarRelatorioEmArquivo()
  { 
    intTipoImpressao = 1; // 1 - colocar na tela; 2 - matricial; 3 - grafica
    if(gerarRelatorio() > 0)
    {
       return;   
    }
    recuperarTexto();

  }

  //-------------------------------------------------------
  public int gerarRelatorio()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F8" );
    String strLinhaSql  = "";
    String strOpcoes    = "";
    String strOrderBy   = "";
    String strLinhasSql = "";
    int    intNumPag    = 0 ;
    String strLinha     = "";
    int intErro         = 0 ;

    String strTipo = "";
    String strLike = "";

    UPlanoContas planodecontas = new UPlanoContas();
    UCalamGeral  calamgeral    = new UCalamGeral();
    UParamVar    paramvar      = new UParamVar();

     //---------------------------------------------------
     if(intMaxLinhas < 1)
     {
       //ShowMessage('N�o pode ser Zero linhas');
       JOptionPane.showMessageDialog(null,"N�o pode ser Zero linhas" );
       intErro = 800;
       return intErro;
     }
     //---------------------------------------------------
     //strPrimeiraPagina = "S"
     //--------------- Opcoes --------------------------------
     String strChoiceOpcoes = groupOpcoes.getSelection().getActionCommand();
     if(strChoiceOpcoes.equals("optodas") == true)
     {
        strTipo = " where (tipodeconta = 'R' or tipodeconta = 'A' or tipodeconta = 'T') ";
     } 
     if(strChoiceOpcoes.equals("opanaliticas") == true)
     {
        strTipo = " where (tipodeconta = 'A') ";
     } 
     if(strChoiceOpcoes.equals("opsinteticas") == true)
     {
        strTipo = " where (tipodeconta = 'R' or tipodeconta = 'T') ";
     } 

     //---------------- Ordem ----------------------------------
     String strChoiceOrdem = groupOrdem.getSelection().getActionCommand();
     if(strChoiceOrdem.equals("ordcodred") == true)
     {
        strOrderBy = " order by codigoreduzido ";
     } 
     if(strChoiceOrdem.equals("ordclasscont") == true)
     {
        strOrderBy = " order by codigodeclassificacao ";
     } 
     if(strChoiceOrdem.equals("ordnome") == true)
     {
       strOrderBy = " order by nomedaconta ";
     } 
     //--------------- TodoPlano ou Grupo de Contas ----------------
     String strMascara = "";
     String strChoiceTipo = groupTipo.getSelection().getActionCommand();
     if(strChoiceTipo.equals("tiptodoplano") == true)
     {
        strLike = "";
     } 
     if(strChoiceTipo.equals("tipgrupo") == true)
     {
       //--------------- Conferir codigo contabil 
       if(jtxfClassificacaoContabil.getText().trim().equals("") )
       {
          JOptionPane.showMessageDialog(null,"Digite a Classifica��o Cont�bil");
          intErro = 800;
          return intErro;
       }

       strMascara = paramvar.obterMascara(conn);
       intErro  = paramvar.batimentoContraMascara(jtxfClassificacaoContabil.getText().trim(), strMascara);
       if(intErro > 0)
       {
         //ShowMessage(CalamGeral.TextoDeErro(intErro) );
         JOptionPane.showMessageDialog(null,calamgeral.textoDeErro(intErro));
         intErro = 800;
         return intErro;
       }
       //---------------------------------------
       //if( rbtSoContasAnaliticas.Checked != True)
       //if(strChoiceOpcoes.equals("opanaliticas") != true)
       //{
       //    //ShowMessage('Sele��o Por Um Grupo de Contas s� funciona se [S� Contas Anal�ticas] tamb�m tenha sido selecionado');
       //    JOptionPane.showMessageDialog(null,"Sele��o Por Um Grupo de Contas s� funciona se [S� Contas Anal�ticas] tamb�m tenha sido selecionado");
       //    return;
       //}
       strLike = " and codigodeclassificacao like '" + jtxfClassificacaoContabil.getText().trim() + "%'";
     } 

     //---------------------------------------------------------
     strLinhasSql = "Select * from planodecontas "
       + strTipo + strLike + strOrderBy;


     //jtxfPlanoDeContas.append(strLinhasSql + newline);
     jtxfPlanoDeContas.setText("");

     Font font;

     switch (intTipoImpressao)
     {
       case 1: // imprime para dentro de arquivo


         PrinterParaArquivoPlanoDeContas printerParaArquivo = new  PrinterParaArquivoPlanoDeContas();
        
         intErro = printerParaArquivo.processarImpressaoMatricialParaArquvio(
           conn          , 
           strLinhasSql  ,
           intMaxLinhas 
           ); 
        
         if( intErro > 0)
         {
           JOptionPane.showMessageDialog(null,calamgeral.textoDeErro(intErro)  );
           intErro = 800;
           return intErro;
         }
         break;

      case 2: // imprime em impressora Matricial
         PrinterMatrixPlanoDeContas printerMatricial = new PrinterMatrixPlanoDeContas();

         intErro = printerMatricial.processarImpressaoMatricialPlanoDeContas(
           conn        , 
           strLinhasSql,
           intMaxLinhas 
           );
         if(intErro > 0)
         {
           //JOptionPane.showMessageDialog(null,"Gui " + calamgeral.textoDeErro(intErro)  );
           return intErro;
         }
         break;

      case 3: // imprime em impressora Gr�fica
         //JOptionPane.showMessageDialog(null,strLinhasSql);
         ImprimePlanoDeContasGrafica imprimePlanoDeContasGrafica = new ImprimePlanoDeContasGrafica();

   //...........................................................
   //UPlanoContas planodecontas = new UPlanoContas();
   if(planodecontas.contarLinhasTabelaPlanoDeContas(conn) < 1)
   {
     //"206 A tabela PlanoDeContas est� vazia"
     //JOptionPane.showMessageDialog(null,"A tabela PlanoDeContas est� vazia");
     intErro = 206;
     return intErro;
   }
   //...........................................................


         font = new Font("monospaced", Font.PLAIN, 7);

         imprimePlanoDeContasGrafica.printPlanoDeContas(
           conn, 
           font,
           strLinhasSql,
           intMaxLinhas 
           );
        break;
     
    } //fim switch
 
     return intErro;
  }
  //-------------------------------------------------------------------  
  //  jbtnImpressoraMatricial     F9
  public void impressoraMatricial()
  {
    UCalamGeral calamgeral = new UCalamGeral();
    int intErro = 0;    

    intTipoImpressao = 2; // 1 - colocar na tela; 2 - matricial; 3 - grafica
    if(intMaxLinhas == 60)
    {
    }
    else
    {
      JOptionPane.showMessageDialog(null,"A impressora Matricial exige 60 linhas por p�gina" );
      return;
    }

    intErro = gerarRelatorio();
    if(intErro > 0)
    {
      JOptionPane.showMessageDialog(null,calamgeral.textoDeErro(intErro) );
    }
    return;   

  }
  //-------------------------------------------------------------------  
  //  jbtnImpressoraGrafica       F10
  public void impressoraGrafica()
  {
    int intErro = 0;
    UCalamGeral calamgeral = new UCalamGeral();
    intTipoImpressao = 3; // 1 - colocar na tela; 2 - matricial; 3 - grafica
    intErro = gerarRelatorio();
    if(intErro > 0)
    {
      JOptionPane.showMessageDialog(null,calamgeral.textoDeErro(intErro) );
    }
    return;   
  }
  //-------------------------------------------------------------------  

  //=================================================
  //====================== Alt + Tecla ==============
  //.......................................................
  //  groupOpcoes
  //  jrbtbAnaliticasESinteticas  E
  public class AnaliticasESinteticas extends AbstractAction 
  {
    public AnaliticasESinteticas() 
    {
      putValue(NAME, "Anal�ticas E Sint�ticas");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_E));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+E");
    }
  }
  //------------------------------------------------------
  //  jrbtnSoContasAnaliticas     A
  public class SoContasAnaliticas extends AbstractAction 
  {
    public SoContasAnaliticas() 
    {
      putValue(NAME, "S� Contas Anal�ticas");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_A));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+A");
    }
  }
  //------------------------------------------------------
  //  jrbtnSoContasSinteticas     S
  public class SoContasSinteticas extends AbstractAction 
  {
    public SoContasSinteticas() 
    {
      putValue(NAME, "S� Contas Sint�ticas");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_S));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+S");
    }
  }
  //.......................................................
  //  groupOrdem
  //  jrbtnClassificacaoContabil  C
  public class ClassificacaoContabil extends AbstractAction 
  {
    public ClassificacaoContabil() 
    {
      putValue(NAME, "Classifica��o Cont�bil");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_C));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+C");
    }
  }
  //------------------------------------------------------
  //  jrbtnCodigoReduzido         R
  public class CodigoReduzido extends AbstractAction 
  {
    public CodigoReduzido() 
    {
      putValue(NAME, "C�digo Reduzido");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_R));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+R");
    }
  }
  //------------------------------------------------------
  //  jrbtnNomeDaConta            N
  public class NomeDaConta extends AbstractAction 
  {
    public NomeDaConta() 
    {
      putValue(NAME, "Nome da Conta");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_N));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+N");
    }
  }
  //.......................................................
  //  groupTipo
  //  jrbtnTodoPlanoDeContas      T
  public class TodoPlanoDeContas extends AbstractAction 
  {
    public TodoPlanoDeContas() 
    {
      putValue(NAME, "Todo Plano de Contas");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_T));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+T");
    }
  }
  //------------------------------------------------------
  //  jrbtnUmGrupoDeContas        G
  public class UmGrupoDeContas extends AbstractAction 
  {
    public UmGrupoDeContas() 
    {
      putValue(NAME, "Um Grupo de Contas");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_G));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+G");
    }
  }
  //.......................................................
  //  jtxfPlanoDeContas  TextoPlanoDeContas         P//= new JTextArea();
  //public class TextoPlanoDeContas extends AbstractAction 
  //{
  //  public TextoPlanoDeContas() 
  //  {
  //    putValue(NAME, "");
  //    putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_P));
  //  }
  //  public void actionPerformed(ActionEvent ae) 
  //  {
  //    JOptionPane.showMessageDialog(null, "Apertou Alt+P");
  //  }
  //}


  //========================================================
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