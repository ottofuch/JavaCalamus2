package javacalamusteste;

//ImportarLancamentosGui 23-03-2005 Dialog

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
import java.util.logging.Level;
import java.util.logging.Logger;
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

public class ImportarLancamentosGui extends JDialog //JFrame 
{
  JPanel contentPane;
  JPanel jpnlEsvaziarArquivo = new JPanel();
  Border border1;
  JPanel jPanel2 = new JPanel();
  Border border2;
  JPanel jpnlCopiarArquivosDunga = new JPanel();
  Border border3;
  JPanel jPanel4 = new JPanel();
  Border border4;
  JPanel jpnlOpcoesSobreClaves = new JPanel();
  Border border5;
  JButton jbtnImportarLancamentos = new JButton();
  JButton jbtnValidarDadosImportados = new JButton();
  JButton jbtnTransferirDados = new JButton();
  JProgressBar jProgressBar1 = new JProgressBar();
  JButton jbtnEsvaziarArquivoAuxiliar = new JButton();
  JLabel jlblSomaDebitos = new JLabel();
  JLabel jlblSomaCreditos = new JLabel();
  JTextField jtxfSomaDebitos = new JTextField();    
  JTextField jtxfSomaCreditos = new JTextField();
  JLabel jlblCopiarArquivoDunga = new JLabel();
  JLabel jlblParaAPastaCorrente = new JLabel();
  JButton jbtnCopiarArquivoDunga = new JButton();


  JRadioButton jrbtnDungInic   = new JRadioButton();
  JRadioButton jrbtnDungMov    = new JRadioButton();
  JRadioButton jrbtnDungFin    = new JRadioButton();

  JButton jbtnRenomearParaLancamentxt = new JButton();
  JButton jbtnTamanhoArquivoTxT = new JButton();
  JButton jbtnContagemDeRegistros = new JButton();
  JButton jbtnVoltar = new JButton();
  JScrollPane jscrollpps  = new JScrollPane();
  Border border6;

  JRadioButton jrbtnManterClavesAnteriores = new JRadioButton();
  JRadioButton jrbtnCriarClavesNovas = new JRadioButton();

  JTextArea jtxaInstrucoesSobreClaves = new JTextArea();
  Border border7;
  JLabel jlblTabelaAuxiliar = new JLabel();
  JLabel jlblDeLancamentos = new JLabel();
  Border border8;

  final ButtonGroup groupClave    = new ButtonGroup();
  final ButtonGroup groupRenomear = new ButtonGroup();

  Connection conn = null;
  String strMensagem = "";

  protected JTable m_table;
  protected LancamauxTableData m_data;
  protected JLabel m_title;

  int intSequenciaOp = 0;   // 0 = inativo; 1 = esvaziou tabela;
                            // 2 = importou 3 = validou

  String strConsultaSQL = ""; // = "SELECT * from lancamentos"; 

  private Action DungInic               = new DungInic();
  private Action DungMov                = new DungMov();
  private Action DungFin                = new DungFin();
  private Action ManterClavesAnteriores = new ManterClavesAnteriores();
  private Action CriarClavesNovas       = new CriarClavesNovas();

  static MyOwnFocusTraversalPolicy newPolicy;

  //===============================================
  public ImportarLancamentosGui(Frame f, String title, String message) 
  {  
     super(f, title, true);
     strMensagem = message;
     executarImportarLancamentosGui(conn);
  }
  //---------------------------------------------------
  public ImportarLancamentosGui(Frame f, String title, String message,Connection con) 
  {  
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarImportarLancamentosGui(conn);
  }
  //---------------------------------------------------
  public ImportarLancamentosGui(JDialog f, String title, String message,Connection con) 
  {  
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarImportarLancamentosGui(conn);
  }
  //------------------------------------------------
  public void executarImportarLancamentosGui(Connection con) 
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
      //        System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
      //      }
      //      else
      //      {
      //        System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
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
      //   System.out.println("conn diferente de null");
      // }  //fim if..else
       //.................................................

/*
       //...........................................
         strConsultaSQL = "SELECT * from lancamaux";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "0 Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         if(conn == null){JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));
       //...........................................
*/
       //-------------------------------------------------
       // Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
       // Set newForwardKeys = new HashSet(forwardKeys);
       // newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
       // setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
       // this.setFocusTraversalPolicy(newPolicy);
       //...........................................

    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  }
  //-----------------------------------------------
  public ImportarLancamentosGui(Connection con) 
  {
    conn = con;
    executarImportarLancamentosGui(conn);
  
/*
    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    try 
    {
      //.............................
      conn = con;


      if(conn == null)
      {
        JOptionPane.showMessageDialog(null, "Erro na conex�o com o Banco de Dados" , "Error", JOptionPane.ERROR_MESSAGE);
      }
      //.............................
      jbInit();
      //...........................................
         strConsultaSQL = "SELECT * from lancamaux";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         if(conn == null){JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));
      //...........................................
    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
*/

  }

  //================================================

  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();
    border1 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Esvaziar Arquivo F12",0,0,new java.awt.Font("Dialog", 0, 11));
    border2 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Soma D�bitos e Cr�ditos ",0,0,new java.awt.Font("Dialog", 0, 11));
    border3 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Copiar Arquivos Dunga ",0,0,new java.awt.Font("Dialog", 0, 11));
    border4 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Renomear Arquivos Dunga ",0,0,new java.awt.Font("Dialog", 0, 11));
    border5 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Op��es sobre Claves ",0,0,new java.awt.Font("Dialog", 0, 11));
    border6 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border7 = BorderFactory.createBevelBorder(BevelBorder.LOWERED,Color.white,Color.white,new Color(124, 124, 124),new Color(178, 178, 178));
    border8 = BorderFactory.createBevelBorder(BevelBorder.LOWERED,Color.white,Color.white,new Color(103, 101, 98),new Color(148, 145, 140));
    contentPane.setLayout(null);

//    titledBorder1 = new TitledBorder(border1, " Imprimir com Movimento Zero? ",0,0,new java.awt.Font("Dialog", 0, 11)); 


    this.setSize(new Dimension(717, 433));
    this.setTitle("Importar Lan�amentos  23-03-2005 Dialog");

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


    jpnlEsvaziarArquivo.setBorder(border1);
    jpnlEsvaziarArquivo.setBounds(new Rectangle(22, 15, 219, 58));
    jpnlEsvaziarArquivo.setLayout(null);
    jPanel2.setBorder(border2);
    jPanel2.setBounds(new Rectangle(268, 14, 171, 108));
    jPanel2.setLayout(null);
    jpnlCopiarArquivosDunga.setBackground(Color.orange);
    jpnlCopiarArquivosDunga.setBorder(border3);
    jpnlCopiarArquivosDunga.setBounds(new Rectangle(469, 14, 221, 106));
    jpnlCopiarArquivosDunga.setLayout(null);
    jPanel4.setBackground(Color.orange);
    jPanel4.setBorder(border4);
    jPanel4.setBounds(new Rectangle(472, 123, 220, 134));
    jPanel4.setLayout(null);
    jpnlOpcoesSobreClaves.setBackground(Color.cyan);
    jpnlOpcoesSobreClaves.setBorder(border5);
    jpnlOpcoesSobreClaves.setBounds(new Rectangle(25, 219, 282, 147));
    jpnlOpcoesSobreClaves.setLayout(null);

    jbtnEsvaziarArquivoAuxiliar.setBounds(new Rectangle(11, 21, 192, 25));
    jbtnEsvaziarArquivoAuxiliar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnEsvaziarArquivoAuxiliar.setMargin(new Insets(2, 1, 2, 1));
    jbtnEsvaziarArquivoAuxiliar.setText("Esvaziar Arquivo Auxiliar F5");
    jbtnEsvaziarArquivoAuxiliar.setFocusable(true); //false); 

    jbtnImportarLancamentos.setBounds(new Rectangle(33, 80, 193, 25));
    jbtnImportarLancamentos.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnImportarLancamentos.setMargin(new Insets(2, 1, 2, 1));
    jbtnImportarLancamentos.setText("Importar Lan�amentos F6");
    jbtnImportarLancamentos.setFocusable(false);

    jbtnValidarDadosImportados.setBounds(new Rectangle(33, 115, 190, 25));
    jbtnValidarDadosImportados.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnValidarDadosImportados.setMargin(new Insets(2, 1, 2, 1));
    jbtnValidarDadosImportados.setText("Validar Dados Importados F7");
    jbtnValidarDadosImportados.setFocusable(false);

    jbtnTransferirDados.setBounds(new Rectangle(34, 154, 191, 25));
    jbtnTransferirDados.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnTransferirDados.setMargin(new Insets(2, 1, 2, 1));
    jbtnTransferirDados.setText("Transferir Dados F8");
    jbtnTransferirDados.setFocusable(false);

    jProgressBar1.setBorder(border8);
    jProgressBar1.setBounds(new Rectangle(26, 190, 339, 25));
    jProgressBar1.setFocusable(false);

    jlblSomaDebitos.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblSomaDebitos.setText("Soma D�bitos");
    jlblSomaDebitos.setBounds(new Rectangle(13, 17, 136, 15));
    jlblSomaCreditos.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblSomaCreditos.setText("Soma C�ditos");
    jlblSomaCreditos.setBounds(new Rectangle(14, 57, 130, 15));

    jtxfSomaDebitos.setText("");  
    jtxfSomaDebitos.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfSomaDebitos.setBounds(new Rectangle(14, 32, 143, 21));
    jtxfSomaDebitos.setFocusable(false);
    jtxfSomaDebitos.setEditable(false);    
    jtxfSomaDebitos.setBackground(Color.orange);


    jtxfSomaCreditos.setText("");
    jtxfSomaCreditos.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfSomaCreditos.setBounds(new Rectangle(15, 71, 145, 21));
    jtxfSomaCreditos.setFocusable(false);
    jtxfSomaCreditos.setEditable(false);    
    jtxfSomaCreditos.setBackground(Color.orange);


    jlblCopiarArquivoDunga.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblCopiarArquivoDunga.setText("Copiar Arquivo Dunga");
    jlblCopiarArquivoDunga.setBounds(new Rectangle(50, 23, 138, 15));
    jlblParaAPastaCorrente.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblParaAPastaCorrente.setText("para a Pasta Corrente");
    jlblParaAPastaCorrente.setBounds(new Rectangle(51, 37, 142, 15));

    jbtnCopiarArquivoDunga.setBounds(new Rectangle(47, 59, 125, 25));
    jbtnCopiarArquivoDunga.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnCopiarArquivoDunga.setMargin(new Insets(2, 1, 2, 1));
    jbtnCopiarArquivoDunga.setText("Copiar Arquivo F2");
    jbtnCopiarArquivoDunga.setFocusable(false);
 
    //----------------------------------------------------------------
    jrbtnDungInic = new JRadioButton(DungInic);
    jrbtnDungInic.setBackground(Color.orange);
    jrbtnDungInic.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnDungInic.setMargin(new Insets(2, 1, 2, 1));
    //jrbtnDungInic.setText("DungInic.txt");
    jrbtnDungInic.setBounds(new Rectangle(17, 15, 116, 23));
    jrbtnDungInic.setActionCommand("DungInic");
    jrbtnDungInic.setFocusable(false);

    jrbtnDungMov = new JRadioButton(DungMov);
    jrbtnDungMov.setBackground(Color.orange);
    jrbtnDungMov.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnDungMov.setMargin(new Insets(2, 1, 2, 1));
    //jrbtnDungMov.setText("DungMov.txt");
    jrbtnDungMov.setBounds(new Rectangle(16, 39, 127, 23));
    jrbtnDungMov.setActionCommand("DungMov");
    jrbtnDungMov.setFocusable(false);

    jrbtnDungFin = new JRadioButton(DungFin);
    jrbtnDungFin.setBackground(Color.orange);
    jrbtnDungFin.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnDungFin.setMaximumSize(new Dimension(101, 23));
    jrbtnDungFin.setMargin(new Insets(2, 1, 2, 1));
    jrbtnDungFin.setSelected(true);
    //jrbtnDungFin.setText("DungFin.txt");
    jrbtnDungFin.setBounds(new Rectangle(17, 63, 108, 23));
    jrbtnDungFin.setActionCommand("DungFin");
    jrbtnDungFin.setFocusable(false);

    groupRenomear.add(jrbtnDungInic);
    groupRenomear.add(jrbtnDungMov);
    groupRenomear.add(jrbtnDungFin);

//groupClave groupRenomear

    jbtnRenomearParaLancamentxt.setBounds(new Rectangle(16, 91, 173, 25));
    jbtnRenomearParaLancamentxt.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnRenomearParaLancamentxt.setMargin(new Insets(2, 1, 2, 1));
    jbtnRenomearParaLancamentxt.setText("Renomear para Lancamen.txt F3");
    jbtnRenomearParaLancamentxt.setFocusable(false);

    jbtnTamanhoArquivoTxT.setBounds(new Rectangle(256, 127, 202, 25));
    jbtnTamanhoArquivoTxT.setFont(new java.awt.Font("Dialog", 0, 10));
    jbtnTamanhoArquivoTxT.setMargin(new Insets(2, 1, 2, 1));
    jbtnTamanhoArquivoTxT.setText("Tamanho do arquivo Lancamen.txt F9");
    jbtnTamanhoArquivoTxT.setFocusable(false);

    jbtnContagemDeRegistros.setBounds(new Rectangle(255, 159, 201, 25));
    jbtnContagemDeRegistros.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnContagemDeRegistros.setMargin(new Insets(2, 1, 2, 1));
    jbtnContagemDeRegistros.setText("Contagem de Registros F10");
    jbtnContagemDeRegistros.setFocusable(false);

    jbtnVoltar.setBounds(new Rectangle(384, 203, 73, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);

    jscrollpps .setBorder(border6);
    jscrollpps .setBounds(new Rectangle(321, 260, 368, 104));
    jscrollpps.setFocusable(false);

    jrbtnManterClavesAnteriores = new JRadioButton(ManterClavesAnteriores);
    jrbtnManterClavesAnteriores.setBackground(Color.cyan);
    jrbtnManterClavesAnteriores.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnManterClavesAnteriores.setMargin(new Insets(2, 1, 2, 1));
    //jrbtnManterClavesAnteriores.setText("Manter Claves Anteriores");
    jrbtnManterClavesAnteriores.setBounds(new Rectangle(23, 21, 212, 23));
    jrbtnManterClavesAnteriores.setActionCommand("ManterClave");
    jrbtnManterClavesAnteriores.setFocusable(false);

    jrbtnCriarClavesNovas = new JRadioButton(CriarClavesNovas);
    jrbtnCriarClavesNovas.setBackground(Color.cyan);
    jrbtnCriarClavesNovas.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnCriarClavesNovas.setMargin(new Insets(2, 1, 2, 1));
    jrbtnCriarClavesNovas.setSelected(true);
    //jrbtnCriarClavesNovas.setText("Criar Claves Novas");
    jrbtnCriarClavesNovas.setBounds(new Rectangle(24, 42, 169, 23));
    jrbtnCriarClavesNovas.setActionCommand("CriarClave");
    jrbtnCriarClavesNovas.setFocusable(false);

    groupClave.add(jrbtnManterClavesAnteriores);
    groupClave.add(jrbtnCriarClavesNovas);


//groupClave groupRenomear

    jtxaInstrucoesSobreClaves.setBackground(Color.cyan);
    jtxaInstrucoesSobreClaves.setFont(new java.awt.Font("Dialog", 0, 11));
    jtxaInstrucoesSobreClaves.setBorder(border7);
    jtxaInstrucoesSobreClaves.setText("    Para manter as Claves anteriores, a Tabela de Lan�amentos   tem " +
    "que estar vazia, e n�o pode    haver Claves repetidas no arquivo " +
    "Lancamen.txt");
    jtxaInstrucoesSobreClaves.setLineWrap(true);
    jtxaInstrucoesSobreClaves.setBounds(new Rectangle(14, 73, 243, 59));
    jtxaInstrucoesSobreClaves.setFocusable(false);

    jlblTabelaAuxiliar.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblTabelaAuxiliar.setText("Tabela Auxiliar");
    jlblTabelaAuxiliar.setBounds(new Rectangle(321, 235, 114, 15));
    jlblDeLancamentos.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblDeLancamentos.setText("de Lan�amentos");
    jlblDeLancamentos.setBounds(new Rectangle(320, 245, 134, 15));
    jPanel2.add(jlblSomaDebitos, null);
    jPanel2.add(jtxfSomaDebitos, null);
    jPanel2.add(jlblSomaCreditos, null);
    jPanel2.add(jtxfSomaCreditos, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jbtnTamanhoArquivoTxT, null);
    contentPane.add(jbtnContagemDeRegistros, null);
    contentPane.add(jpnlCopiarArquivosDunga, null);
    contentPane.add(jpnlEsvaziarArquivo, null);
    jpnlEsvaziarArquivo.add(jbtnEsvaziarArquivoAuxiliar, null);
    contentPane.add(jbtnImportarLancamentos, null);
    contentPane.add(jbtnValidarDadosImportados, null);
    contentPane.add(jbtnTransferirDados, null);
    jpnlCopiarArquivosDunga.add(jbtnCopiarArquivoDunga, null);
    jpnlCopiarArquivosDunga.add(jlblCopiarArquivoDunga, null);
    jpnlCopiarArquivosDunga.add(jlblParaAPastaCorrente, null);
    contentPane.add(jPanel4, null);
    jPanel4.add(jrbtnDungInic, null);
    jPanel4.add(jrbtnDungMov, null);
    jPanel4.add(jrbtnDungFin, null);
    jPanel4.add(jbtnRenomearParaLancamentxt, null);
    contentPane.add(jProgressBar1, null);
    contentPane.add(jpnlOpcoesSobreClaves, null);
    jpnlOpcoesSobreClaves.add(jrbtnManterClavesAnteriores, null);
    jpnlOpcoesSobreClaves.add(jrbtnCriarClavesNovas, null);
    jpnlOpcoesSobreClaves.add(jtxaInstrucoesSobreClaves, null);
    contentPane.add(jscrollpps , null);
    contentPane.add(jlblDeLancamentos, null);
    contentPane.add(jlblTabelaAuxiliar, null);
    contentPane.add(jPanel2, null);
    //=======================================================
    m_data = new LancamauxTableData();
    
    m_title = new JLabel(m_data.getTitle(), new ImageIcon("money.gif"), SwingConstants.CENTER);
    m_title.setFont(new Font("Helvetica", Font.PLAIN, 24));
    getContentPane().add(m_title, BorderLayout.NORTH);

    m_table = new JTable();
    m_table.setAutoCreateColumnsFromModel(true); //false); //

    //-----------------
    m_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
    m_table.setColumnSelectionAllowed(true);
    //-----------------------

    m_table.setModel(m_data);

    JTableHeader header = m_table.getTableHeader();
    header.setUpdateTableInRealTime(false);

    //.................................
                
    //setJMenuBar(createMenuBar());
    //.................................
    //jscrollpps
    //JScrollPane ps = new JScrollPane();
    jscrollpps.getViewport().setBackground(m_table.getBackground());
    jscrollpps.getViewport().add(m_table);
 
    //getContentPane().add(ps, BorderLayout.CENTER);

    //=======================================================
    jbtnTamanhoArquivoTxT.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        tamanhoArquivoTxT();
      }
    });    
    //.......................................................................
    jbtnContagemDeRegistros.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         contagemDeRegistros(); 
      }
    });    
    //.......................................................................
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        dispose();  //System.exit(0);
      }
    });
    //.......................................
    jbtnCopiarArquivoDunga.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         copiarArquivoDunga();
      }
    });
    //.......................................
    jbtnRenomearParaLancamentxt.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         renomearParaLancamentxt();         
      }
    });

    //============================================================
    jbtnEsvaziarArquivoAuxiliar.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {//         
         jbtnEsvaziarArquivoAuxiliar_actionPerformed(evt);
       }
    });
    //=============================================================
    jbtnImportarLancamentos.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {         
         jbtnImportarLancamentos_actionPerformed(evt);
       }
    });

    //=============================================================
    jbtnValidarDadosImportados.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {         
         jbtnValidarDadosImportados_actionPerformed(evt);
       }
    });
    //=============================================================
    jbtnTransferirDados.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {         
         jbtnTransferirDados_actionPerformed(evt);
       }
    });
    //=============================================================
       //...........................................
         strConsultaSQL = "SELECT * from lancamaux";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataPCLTD(strConsultaSQL);//, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "1 Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         if(conn == null){JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));
       //...........................................


    //.......................................
    this.setVisible(true);


  } //Fim Init

  //===================================================
  void jbtnEsvaziarArquivoAuxiliar_actionPerformed(ActionEvent e) 
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
         esvaziarArquivoAuxiliar();

/* esvaziarArquivoAuxiliar();

        ULancamAux lancamaux = new ULancamAux(); 

        //if(intSequenciaOp > 0)
        //{
        //   JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "Uma outra opera��o est� em curso: " + intSequenciaOp, "Erro", JOptionPane.ERROR_MESSAGE);
        //   return;            
        //}    

        // 1) Verificar se tabela LancamAux est� vazia
        double dblErro = 0; 
        //=========================================
        if(conn == null)
        { 
          JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "jbtnEsvaziarArquivoAuxiliar_actionPerformed\nConn = null", "Erro", JOptionPane.ERROR_MESSAGE);
          return;
        }
        //=========================================
        dblErro = lancamaux.verSeTabelaLancamAuxVazia(conn);//verSeTabelaLancamAuxVazia(conn);
        if(dblErro == 0)
        {
          JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "503 A Tabela LANCAMAUX j� est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
          return;
        }
        //......................................
        int intErro = 0;
        UCalamGeral calamgeral = new UCalamGeral();
        intErro = lancamaux.esvaziarTabelaAuxiliar(conn);
        if(intErro > 0)
        {
          JOptionPane.showMessageDialog(ImportarLancamentosGui.this, calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
          return;
        }
        //...........................................
         strConsultaSQL = "SELECT * from lancamaux";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "2 Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         if(conn == null)
         {
           JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); 
           intSequenciaOp = 0;
           return;
         } 
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));
        //...........................................
        intSequenciaOp = 1;
*/

      }
    };
    SwingUtilities.invokeLater(updater);
  }
  //=================================================
  void jbtnImportarLancamentos_actionPerformed(ActionEvent e) 
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
          importarLancamentos();
          
          /* importarLancamentos()
          //- - - - - - - - - - - - - - - - - - - - - - -
          ULancamAux lancamaux = new ULancamAux();
          // 1) Verificar se tabela LancamAux est� vazia
          double dblErro = 0;
          dblErro = lancamaux.verSeTabelaLancamAuxVazia(conn);
          if(dblErro > 0)
          {
          JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "517 A Tabela LANCAMAUX n�o est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
          jtxfSomaDebitos.setText("");
          jtxfSomaCreditos.setText("");
          return;
          }
          
          lancamaux.importarLancamAux(conn);  // Revisar 30-09-2004
          //...........................................
          strConsultaSQL = "SELECT * from lancamaux";
          setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
          try
          {
          m_data.retrieveDataPCLTD(strConsultaSQL, conn);
          }
          catch(Exception ex)
          {
          JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "3 Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
          }
          if(conn == null)
          {
          JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE);
          jtxfSomaDebitos.setText("");
          jtxfSomaCreditos.setText("");
          return;
          }
          setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
          m_title.setText(m_data.getTitle());
          m_table.tableChanged(new TableModelEvent(m_data));
          //...........................................
          intSequenciaOp = 2;
          //- - - - - - - - - - - - - - - - - - - - - - -
          */
      }
    };
    SwingUtilities.invokeLater(updater);
  }
  //=================================================
  void jbtnValidarDadosImportados_actionPerformed(ActionEvent e) 
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
       validarDadosImportados();

/* validarDadosImportados()
        //- - - - - - - - - - - - - - - - - - - - - - -
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        int intErro = 0;
        double dblSomaValorDebito  = 0;
        double dblSomaValorCredito = 0;

        ULancamAux   lancamaux   = new ULancamAux(conn);
        UPlanoContas planoContas = new UPlanoContas();
        UHistoricos  historicos  = new UHistoricos(); 

        jtxfSomaDebitos.setText(""); 
        jtxfSomaCreditos.setText("");

        //Verificar se tabela LancamAux est� vazia
        double dblErro = 0; 
        dblErro = lancamaux.verSeTabelaLancamAuxVazia(conn);
        if(dblErro == 0)
        {
          JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "508 A Tabela LANCAMAUX est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
          jtxfSomaDebitos.setText(""); 
          jtxfSomaCreditos.setText("");
          return;
        }
        // ---- Verificar se tabela PlanoDeContas est� vazia ----
        intErro = planoContas.verSeTabelaPlanoContasVazio(conn); //"206 A tabela PlanoDeContas est� vazia"
        if(intErro > 0)
        { 
          if(intErro == 206)
          {
            JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "206 A tabela PlanoDeContas est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            jtxfSomaDebitos.setText(""); 
            jtxfSomaCreditos.setText("");
            return;
          } 
          else
          {
            JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "Erro n�o identificado referente acesso ao Plano de Contas (bug)", "Erro", JOptionPane.ERROR_MESSAGE);
            jtxfSomaDebitos.setText(""); 
            jtxfSomaCreditos.setText("");
            return;
          }
        }
        // ------- Verificar se tabela historicos est� vazia -----
        //verSeTabelaVazia(Connection con); //"103 A tabela de Historicos esta vazia"
        intErro = historicos.verSeTabelaVazia(conn); //"103 A tabela de Historicos esta vazia"
        if(intErro > 0)
        { 
          if(intErro == 103)
          {
            JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "103 A tabela de Historicos esta vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            jtxfSomaDebitos.setText(""); 
            jtxfSomaCreditos.setText("");
            return;
          } 
          else
          {
            JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "Erro n�o identificado referente acesso aos Historicos (bug)", "Erro", JOptionPane.ERROR_MESSAGE);
            jtxfSomaDebitos.setText(""); 
            jtxfSomaCreditos.setText("");
            return;
          }
        }

        //--- 4) confirmar igualdade de d�bitos e cr�ditos ---
        strConsultaSQL      = "Select sum(valordebito) from lancamaux";  
        dblSomaValorDebito  = lancamaux.somarColunaTabelaLancamentos(conn,strConsultaSQL);

        strConsultaSQL      = "Select sum(valorcredito) from lancamaux";  
        dblSomaValorCredito = lancamaux.somarColunaTabelaLancamentos(conn,strConsultaSQL);

        NumberFormat nf = NumberFormat.getInstance();
        //System.out.println("Soma ValorDebito: " + nf.format(dblSomaValorDebito)); 



        jtxfSomaDebitos.setText(nf.format(dblSomaValorDebito)); 
        jtxfSomaCreditos.setText(nf.format(dblSomaValorCredito));

        if(dblSomaValorDebito != dblSomaValorCredito)
        {
           JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "A soma dos D�bitos � diferente da soma dos Cr�ditos" + intSequenciaOp, "Erro", JOptionPane.ERROR_MESSAGE);
           return;            
        }
        // ========== Percorrendo todos registros da tabela auxiliar ========
        // 5) existencia do codigo do historico na tabela Historicos
        // 6) no Plano de contas existencia dos codigos reduzidos da conta debitada e da conta Creditada
        // 7) CodRedDeb = 0 and CodRedCred = 0
        //setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

//########################################
       long lngLinhas     = 0L;
       long lngIncremento = 0L;
       long lngSkip       = 0L;        
       long lngDivisor    = 1000;

       strConsultaSQL = "select count(clave) from lancamaux";
       lngLinhas = lancamaux.contarLinhasTabelaLancamAux(conn, strConsultaSQL);
       if(lngLinhas < 1)
       {
          //"508 A Tabela LANCAMAUX est� vazia"
          JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "508 A Tabela LANCAMAUX est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
          jtxfSomaDebitos.setText(""); 
          jtxfSomaCreditos.setText("");
          return;
       } 
       //JOptionPane.showMessageDialog(null,"* 3 *");
       lngIncremento = lngLinhas/lngDivisor; //1000;
       JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "lngIncremento: " + lngLinhas + " " + lngIncremento , "Informa��o", JOptionPane.ERROR_MESSAGE);

//###########################################

       int intI = 0;
       for(intI = 0; intI <= lngIncremento; intI++)
       {    
          lngSkip = intI * lngDivisor; //1000;
//     JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "lngSkip: " + lngSkip, "Informa��o", JOptionPane.ERROR_MESSAGE);

          intErro = lancamaux.validarDadosLancamAux(conn, lngSkip);
          //intErro = lancamaux.validarDadosLancamAux(conn);
          if(intErro > 0)
          {
             JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "H� erros sem�nticosna tabela LancamAux. Consulte o arquivo ErrosImp.txt", "Erro", JOptionPane.ERROR_MESSAGE);
             return;            
          }  
        }
        setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
        //---------------------------------------------
        intSequenciaOp = 3;
        //- - - - - - - - - - - - - - - - - - - - - - -
*/
      }
    };
    SwingUtilities.invokeLater(updater);
  }
  //=================================================
  void jbtnTransferirDados_actionPerformed(ActionEvent e) 
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
         transferirDados();

/* transferirDados()
        //- - - - - - - - - - - - - - - - - - - - - - -
        ULancamAux   lancamaux   = new ULancamAux();
        ULancamentos lancamentos = new ULancamentos();
        long lngNovaClave = 0; // = 0 -> Mantem a clave de Lancamaux. 
                               // > 1 -> Gera novas claves a partir de lngNovaClave
                               //        quer ser� igual � Clave M�xima atual + 1

        long lngContagemDeRegistros = 0;

        if(intSequenciaOp != 3)
        {
           JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "Valide os Dados antes de transferi-los", "Erro", JOptionPane.ERROR_MESSAGE);
           return;            
        }    
        String choiceClave = groupClave.getSelection().getActionCommand();

        lngContagemDeRegistros = lancamentos.contarLinhasTabelaLancamentos(conn); 
        //.................................  
        if(choiceClave.equals("ManterClave") == true)
        {
           lngNovaClave = 0;
           // verificar se a tabela Lancamentos est� vazia
             
           if(lngContagemDeRegistros > 0)
           {
             JOptionPane.showMessageDialog(null,"Para manter as Claves antigas na importa��o\na Tabela Lacamentos deve estar vazia", "Erro"  , JOptionPane.ERROR_MESSAGE);
             return;
           } 
        } 
        if(choiceClave.equals("CriarClave") == true)
        {
          if(lngContagemDeRegistros == 0)
          {
             lngNovaClave = 1;
          }
          else
          { 
            lngNovaClave = lancamentos.obterClaveMaximaDaTabelaLancamentos(conn) + 1; 
          }
        }
        //.................................
        //JOptionPane.showMessageDialog(null,"lngNovaClave = " + lngNovaClave , "Teste"  , JOptionPane.ERROR_MESSAGE);
         
        lancamentos.importarTodaTabelaLancamAuxParaTabelaLancamentos(conn, lngNovaClave);

        //---------------------------------------------
        jtxfSomaDebitos.setText(""); 
        jtxfSomaCreditos.setText("");
        intSequenciaOp = 0;
        //- - - - - - - - - - - - - - - - - - - - - - -
*/
      }
    };
    SwingUtilities.invokeLater(updater);
  }
  //=================================================



  //Overridden so we can exit when window is closed
  protected void processWindowEvent(WindowEvent e) {
    super.processWindowEvent(e);
    if (e.getID() == WindowEvent.WINDOW_CLOSING) {
      System.exit(0);
    }
  }

  //ImportarLancamentosGui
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
//...............................................
JOptionPane.showMessageDialog(null,"N�o use para fazer teste de importa��o\nVai dar erros" , "Teste"  , JOptionPane.ERROR_MESSAGE);
//...............................................
          //----------------------------------------------------------
          ImportarLancamentosGui d = new ImportarLancamentosGui(f, "Importar Lancamentos",
                                  "Versao JDialog", con); 
          //----------------------------------------------------------
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

      //ImportarLancamentosGui frame = new ImportarLancamentosGui();
      //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      //frame.setVisible(true);
    }
  //==================================================================



  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 
       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if (
              aComponent.equals(jProgressBar1)               ||
              aComponent.equals(jscrollpps)                  ||
              aComponent.equals(jtxaInstrucoesSobreClaves)   ||
              aComponent.equals(jtxfSomaDebitos)             ||
              aComponent.equals(jtxfSomaCreditos)            ||
              aComponent.equals(jrbtnDungInic)               ||
              aComponent.equals(jrbtnDungMov)                ||
              aComponent.equals(jrbtnDungFin)                ||
              aComponent.equals(jrbtnManterClavesAnteriores) ||
              aComponent.equals(jrbtnCriarClavesNovas)       ||
              aComponent.equals(jbtnCopiarArquivoDunga)      ||
              aComponent.equals(jbtnRenomearParaLancamentxt) || //F3
              aComponent.equals(jbtnVoltar)                  || //F4
              aComponent.equals(jbtnEsvaziarArquivoAuxiliar) || //F5
              aComponent.equals(jbtnImportarLancamentos)     || //F6
              aComponent.equals(jbtnValidarDadosImportados)  || //F7
              aComponent.equals(jbtnTransferirDados)         || //F8
              aComponent.equals(jbtnTamanhoArquivoTxT)       || //F9
              aComponent.equals(jbtnContagemDeRegistros)        //F10
            )
         {
            return ImportarLancamentosGui.this;
         } 

         return ImportarLancamentosGui.this;
     } 

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
       if (
              aComponent.equals(jProgressBar1)               ||
              aComponent.equals(jscrollpps)                  ||
              aComponent.equals(jtxaInstrucoesSobreClaves)   ||
              aComponent.equals(jtxfSomaDebitos)             ||
              aComponent.equals(jtxfSomaCreditos)            ||
              aComponent.equals(jrbtnDungInic)               ||
              aComponent.equals(jrbtnDungMov)                ||
              aComponent.equals(jrbtnDungFin)                ||
              aComponent.equals(jrbtnManterClavesAnteriores) ||
              aComponent.equals(jrbtnCriarClavesNovas)       ||
              aComponent.equals(jbtnCopiarArquivoDunga)      ||
              aComponent.equals(jbtnRenomearParaLancamentxt) || //F3
              aComponent.equals(jbtnVoltar)                  || //F4
              aComponent.equals(jbtnEsvaziarArquivoAuxiliar) || //F5
              aComponent.equals(jbtnImportarLancamentos)     || //F6
              aComponent.equals(jbtnValidarDadosImportados)  || //F7
              aComponent.equals(jbtnTransferirDados)         || //F8
              aComponent.equals(jbtnTamanhoArquivoTxT)       || //F9
              aComponent.equals(jbtnContagemDeRegistros)        //F10
           )
         {
            return ImportarLancamentosGui.this;
         } 
         return ImportarLancamentosGui.this;
     }
     public Component getDefaultComponent(Container focusCycleRoot) 
     {
        return ImportarLancamentosGui.this;
     } 
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return ImportarLancamentosGui.this;
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
       return ImportarLancamentosGui.this; 
     }

   }


  //=================================================
  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if(     keyCode == KeyEvent.VK_F2)        {copiarArquivoDunga()  ; }   
      else if(keyCode == KeyEvent.VK_F3)        {renomearParaLancamentxt()      ; }
      else if(keyCode == KeyEvent.VK_F4)        {voltar()           ; }
      else if(keyCode == KeyEvent.VK_F5)        {esvaziarArquivoAuxiliar() ; }
      else if(keyCode == KeyEvent.VK_F6)        {importarLancamentos()   ; }
      else if(keyCode == KeyEvent.VK_F7)        {validarDadosImportados()   ; }
      else if(keyCode == KeyEvent.VK_F8)        {transferirDados()   ; }
      else if(keyCode == KeyEvent.VK_F9)        {tamanhoArquivoTxT()   ; }
      else if(keyCode == KeyEvent.VK_F10)       {contagemDeRegistros()   ; }
      else if(keyCode == KeyEvent.VK_F12)       {jbtnEsvaziarArquivoAuxiliar.requestFocus();}
      else if(keyCode == KeyEvent.VK_PAGE_UP)   {seguinte()   ; }
      else if(keyCode == KeyEvent.VK_PAGE_DOWN) {anterior()   ; }
      else if(keyCode == KeyEvent.VK_HOME)      {inicio()     ; }
      else if(keyCode == KeyEvent.VK_END)       {fim()        ; }
    }
    public void keyReleased(KeyEvent event)
    {
    }

    public void keyTyped(KeyEvent event)
    {
    }

  } //Fim class KeyHandler

  //-------------------------------------------------------------------
  public void fim()
  {
    JOptionPane.showMessageDialog(null, "End");

/*
            intPosicao = m_data.getRowCount() - 1;
            m_data.getPosicaoAt(intPosicao);
            //JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            m_table.changeSelection(intPosicao , 0, false, false);
*/
  }
  //-------------------------------------------------------------------
  public void inicio()
  {
    JOptionPane.showMessageDialog(null, "apertou Home");
/*
            intPosicao = 0;
            m_data.getPosicaoAt(intPosicao);
            //JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            m_table.changeSelection(intPosicao , 0, false, false);
*/
  }
  //-------------------------------------------------------------------
  public void anterior()
  {
    JOptionPane.showMessageDialog(null, "apertou Page Down");
  }
  //-------------------------------------------------------------------
  public void seguinte()
  {
    JOptionPane.showMessageDialog(null, "apertou Page UP");
  }
  //-------------------------------------------------------------------
  //                F2
  public void copiarArquivoDunga()
  {
    //JOptionPane.showMessageDialog(null, "apertou F2");
       //....................................................
       JFileChooser chooser = new JFileChooser();
       int    status = chooser.showOpenDialog(null);
       int    intI = 0;
       String strConsultaSQL = "";
       String strArquivoGravacaoConsulta = "";
       String strTeste = "";

       if(status == JFileChooser.APPROVE_OPTION)
       {
          File choice = chooser.getSelectedFile();
          //---------------------------------------------
          strArquivoGravacaoConsulta = chooser.getName(choice);
          
          File ArquivoExistente = new File(strArquivoGravacaoConsulta);
          if(ArquivoExistente.exists() == true)
          {
             ArquivoExistente.delete();
          }

          choice.renameTo(new File(strArquivoGravacaoConsulta)); //strTeste + "\\" + 

          //---------------------------------------------
       }
       //....................................................
  }
  //-------------------------------------------------------------------
  //                    F3
  public void renomearParaLancamentxt()
  {
    //JOptionPane.showMessageDialog(null, "apertou F3");


//    groupRenomear.add(jrbtnDungInic);
//    groupRenomear.add(jrbtnDungMov);
//    groupRenomear.add(jrbtnDungFin);
//.DungInic
//.DungMov
// DungFin

       String choiceClave = groupRenomear.getSelection().getActionCommand();
       String strNomeArquivoDunga = "";
        
        //.................................  
        if(choiceClave.equals("DungInic") == true)
        {
           strNomeArquivoDunga = "DungInic.txt";
        } 
        else
        {
          if(choiceClave.equals("DungMov") == true)
          {
             strNomeArquivoDunga = "DungMov.txt";     
          }
          else
          { 
             strNomeArquivoDunga = "DungFin.txt"; 
          }
        }
        //.................................
        //JOptionPane.showMessageDialog(null,strNomeArquivoDunga);

       //....................................................
       //JFileChooser chooser = new JFileChooser();
       //int    status = chooser.showOpenDialog(null);
       //int    intI = 0;
       //String strConsultaSQL = "";
       //String strArquivoGravacaoConsulta = "";
       //String strTeste = "";

       //if(status == JFileChooser.APPROVE_OPTION)
       //{
          File choice = new File(strNomeArquivoDunga); //chooser.getSelectedFile();
          //---------------------------------------------
          //strArquivoGravacaoConsulta = chooser.getName(choice);
          
          File ArquivoExistente = new File("lancamen.txt"); //strArquivoGravacaoConsulta);
          if(ArquivoExistente.exists() == true)
          {
             ArquivoExistente.delete();
          }

          choice.renameTo(new File("lancamen.txt")); //strArquivoGravacaoConsulta));
          //---------------------------------------------
       //}
       //....................................................


  }
  //-------------------------------------------------------------------
  //                   F4
  public void voltar()
  {
    dispose();  //System.exit(0);
  }
  //-------------------------------------------------------------------
  //               F5
  public void esvaziarArquivoAuxiliar()
  {
    //JOptionPane.showMessageDialog(null, "apertou F5");

        ULancamAux lancamaux = new ULancamAux(); 

        //if(intSequenciaOp > 0)
        //{
        //   JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "Uma outra opera��o est� em curso: " + intSequenciaOp, "Erro", JOptionPane.ERROR_MESSAGE);
        //   return;            
        //}    

        // 1) Verificar se tabela LancamAux est� vazia
        //-------------- oficial ------------------------
        Connection conn =null;
        try
        {
            conn = SelectApp.connect();
        }
        catch(Exception ex)
        {
             ex.printStackTrace();
        }
		//------------------------------------
		if(conn == null)
		{
             System.out.println("1.(:-( Conexao conn igual null");
		}
		else
		{
             System.out.println("2. (:-)= Conrexao conn NOT null");
		}
		//----------------------------------------------------
        double dblErro = 0; 
        //=========================================
        if(conn == null)
        { 
          JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "jbtnEsvaziarArquivoAuxiliar_actionPerformed\nConn = null", "Erro", JOptionPane.ERROR_MESSAGE);
          return;
        }
        //=========================================
        dblErro = lancamaux.verSeTabelaLancamAuxVazia();  //conn //verSeTabelaLancamAuxVazia(conn);
        if(dblErro == 0)
        {
          JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "503 A Tabela LANCAMAUX j� est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
          return;
        }
        //......................................
        int intErro = 0;
        UCalamGeral calamgeral = new UCalamGeral();
        intErro = lancamaux.esvaziarTabelaAuxiliar(); //conn);
        if(intErro > 0)
        {
          JOptionPane.showMessageDialog(ImportarLancamentosGui.this, calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
          return;
        }
        //...........................................
         strConsultaSQL = "SELECT * from lancamaux";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "4 Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
         //if(conn == null)
         //{
         //  JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); 
         //  intSequenciaOp = 0;
         //  return;
         //} 
         
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));
        //...........................................
        intSequenciaOp = 1;


  }
  //-------------------------------------------------------------------
  //                 F6
  public void importarLancamentos() //throws FileNotFoundException
  {
    //JOptionPane.showMessageDialog(null, "apertou F6");
    int intErro = 0;
    UCalamGeral  calamgeral  = new UCalamGeral();
    ULancamentos lancamentos = new ULancamentos(); 
    ULancamAux   lancamaux   = new ULancamAux();
       //- - - - - - - - - - - - - - - - - - - - - - -
        // 1) Verificar se tabela LancamAux est� vazia
        double dblErro = 0; 
        dblErro = lancamaux.verSeTabelaLancamAuxVazia(); //conn);
        if(dblErro > 0)
        {
          JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "A. 517 A Tabela LANCAMAUX nAo est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
          jtxfSomaDebitos.setText(""); 
          jtxfSomaCreditos.setText("");
          return;
        }
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
      try {
          lancamaux.importarLancamAuxNovo(); //importarLancamAux(); //conn);  // Revisar 30-09-2004
      } catch (FileNotFoundException ex) {
          Logger.getLogger(ImportarLancamentosGui.class.getName()).log(Level.SEVERE, null, ex);
      }
        //importarLancamAux(); //conn);  // Revisar 30-09-2004
        setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));       
        //................ renumerar claves.............................
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        long lngLinhasTabLancamentos = 0;
        lngLinhasTabLancamentos = lancamentos.contarLinhasTabelaLancamentos(); //conn);
        String choiceClave = groupClave.getSelection().getActionCommand();

        if(choiceClave.equals("CriarClave") == true ||
           lngLinhasTabLancamentos > 0)
        {
           if(lngLinhasTabLancamentos > 0)
           { 
             JOptionPane.showMessageDialog(ImportarLancamentosGui.this,"B. A tabela Lancamentos nao esta vazia,\ne assim novas Claves serao geradas" , "Erro", JOptionPane.ERROR_MESSAGE);              
           }
           intErro = lancamaux.renumerarClavesLancamAux();//conn);
           if(intErro > 0)
           {
             JOptionPane.showMessageDialog(ImportarLancamentosGui.this,calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);              
             setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
             return;
           }
           //............. CNPF ser� reajustado �s novas claves ..............
           intErro = lancamaux.renumerarCNPFemLancamaux(); //conn);
           if(intErro > 0)
           {
             JOptionPane.showMessageDialog(ImportarLancamentosGui.this,calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);              
             setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
             return;
           }
           //.................................................................

        }
        setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
        //........................................................................


        //...........................................
         strConsultaSQL = "SELECT * from lancamaux";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataPCLTD(strConsultaSQL); //, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "5 Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         if(conn == null)
         {
           JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE);
           jtxfSomaDebitos.setText(""); 
           jtxfSomaCreditos.setText("");
           return;
         } 
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));
        //...........................................
        intSequenciaOp = 2;
        //- - - - - - - - - - - - - - - - - - - - - - -


  }
  //-------------------------------------------------------------------
  //                 F7
  public void validarDadosImportados()
  {
    //JOptionPane.showMessageDialog(null, "apertou F");
        //- - - - - - - - - - - - - - - - - - - - - - -
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        long intErro = 0;
        double dblSomaValorDebito  = 0;
        double dblSomaValorCredito = 0;

        ULancamAux   lancamaux   = new ULancamAux(conn);
        UPlanoContas planoContas = new UPlanoContas();
        UHistoricos  historicos  = new UHistoricos(); 

        jtxfSomaDebitos.setText(""); 
        jtxfSomaCreditos.setText("");

        //Verificar se tabela LancamAux est� vazia
        double dblErro = 0; 
        dblErro = lancamaux.verSeTabelaLancamAuxVazia(conn);
        if(dblErro == 0)
        {
          JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "C. 508 A Tabela LANCAMAUX est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
          jtxfSomaDebitos.setText(""); 
          jtxfSomaCreditos.setText("");
          return;
        }
        // ---- Verificar se tabela PlanoDeContas est� vazia ----
        intErro = planoContas.verSeTabelaPlanoContasVazio();  //conn);   //"206 A tabela PlanoDeContas est� vazia"
        if(intErro > 0)
        { 
          if(intErro == 206)
          {
            JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "D. 206 A tabela PlanoDeContas est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            jtxfSomaDebitos.setText(""); 
            jtxfSomaCreditos.setText("");
            return;
          } 
          else
          {
            JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "Erro n�o identificado referente acesso ao Plano de Contas (bug)", "Erro", JOptionPane.ERROR_MESSAGE);
            jtxfSomaDebitos.setText(""); 
            jtxfSomaCreditos.setText("");
            return;
          }
        }
        // ------- Verificar se tabela historicos est� vazia -----
        //verSeTabelaVazia(Connection con); //"103 A tabela de Historicos esta vazia"
        intErro = historicos.verSeTabelaVazia();  //conn); //"103 A tabela de Historicos esta vazia"
        if(intErro > 0)
        { 
          if(intErro == 103)
          {
            JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "D. 103 A tabela de Historicos esta vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            jtxfSomaDebitos.setText(""); 
            jtxfSomaCreditos.setText("");
            return;
          } 
          else
          {
            JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "Erro n�o identificado referente acesso aos Historicos (bug)", "Erro", JOptionPane.ERROR_MESSAGE);
            jtxfSomaDebitos.setText(""); 
            jtxfSomaCreditos.setText("");
            return;
          }
        }

        //--- 4) confirmar igualdade de d�bitos e cr�ditos ---
        strConsultaSQL      = "Select sum(valordebito) from lancamaux";  
        dblSomaValorDebito  = lancamaux.somarColunaTabelaLancamentos(strConsultaSQL); //conn,strConsultaSQL);

        strConsultaSQL      = "Select sum(valorcredito) from lancamaux";  
        dblSomaValorCredito = lancamaux.somarColunaTabelaLancamentos(strConsultaSQL); //conn,

        NumberFormat nf = NumberFormat.getInstance();
        System.out.println("Soma ValorDebito: " + nf.format(dblSomaValorDebito)); 

        double saldoSomas =  lancamaux.somarSaldarColunasTabelaLancamaux();

        jtxfSomaDebitos.setText(nf.format(dblSomaValorDebito)); 
        jtxfSomaCreditos.setText(nf.format(dblSomaValorCredito));

        if(saldoSomas == 0.0)   //dblSomaValorDebito != dblSomaValorCredito)
        {
            
        } else 
        {
           JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "1 A soma dos Debitos e diferente da soma dos Creditos" + intSequenciaOp, "Erro", JOptionPane.ERROR_MESSAGE);
           return;            
        }
        //--------- Conferindo o saldo dos Lancamentos Multiplos -----------
        String strErro = "";   
        strErro = lancamaux.conferirSomaLancMultipoEmLancamAux();//conn
        if(strErro.trim().equals(""))
        {
        }
        else 
        {
           JOptionPane.showMessageDialog(ImportarLancamentosGui.this, strErro, "Erro", JOptionPane.ERROR_MESSAGE);
           return;            
        }
        // ========== Percorrendo todos registros da tabela auxiliar ========
        // 5) existencia do codigo do historico na tabela Historicos
        // 6) no Plano de contas existencia dos codigos reduzidos da conta debitada e da conta Creditada
        // 7) CodRedDeb = 0 and CodRedCred = 0
        //setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

       long lngLinhas     = 0L;
       long lngIncremento = 0L;
       long lngSkip       = 0L;        
       long lngDivisor    = 1000;

       strConsultaSQL = "select count(clave) from lancamaux";
       lngLinhas = lancamaux.contarLinhasTabelaLancamAux( strConsultaSQL); //conn, strConsultaSQL);
       if(lngLinhas < 1)
       {
          //"508 A Tabela LANCAMAUX est� vazia"
          JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "E. 508 A Tabela LANCAMAUX est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
          jtxfSomaDebitos.setText(""); 
          jtxfSomaCreditos.setText("");
          return;
       } 
       //JOptionPane.showMessageDialog(null,"* 3 *");
       lngIncremento = lngLinhas/lngDivisor; //1000;
       //JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "lngIncremento: " + lngLinhas + " " + lngIncremento , "Informa��o", JOptionPane.ERROR_MESSAGE);

       int intI = 0;
       for(intI = 0; intI <= lngIncremento; intI++)
       {    
          lngSkip = intI * lngDivisor; //1000;
          // JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "lngSkip: " + lngSkip, "Informa��o", JOptionPane.ERROR_MESSAGE);

          intErro = lancamaux.validarDadosLancamAux(); //lngSkip); //conn, 
          //intErro = lancamaux.validarDadosLancamAux(conn);
          if(intErro > 0)
          {
             JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "999 Ha erros semanticosna tabela LancamAux. Consulte o arquivo ErrosImp.txt", "Erro", JOptionPane.ERROR_MESSAGE);
 //            return;            
          }  
        }
        setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
        //---------------------------------------------
        intSequenciaOp = 3;
        //- - - - - - - - - - - - - - - - - - - - - - -


  }
  //-------------------------------------------------------------------
  //                 F8
  public void transferirDados()
  {
    //JOptionPane.showMessageDialog(null, "apertou F8");
        //- - - - - - - - - - - - - - - - - - - - - - -
        ULancamAux   lancamaux   = new ULancamAux();
        ULancamentos lancamentos = new ULancamentos();
        long lngNovaClave = 0; // = 0 -> Mantem a clave de Lancamaux. 
                               // > 1 -> Gera novas claves a partir de lngNovaClave
                               //        quer ser� igual � Clave M�xima atual + 1

        long lngContagemDeRegistros = 0;

        if(intSequenciaOp != 3)
        {
           JOptionPane.showMessageDialog(ImportarLancamentosGui.this, "Valide os Dados antes de transferi-los", "Erro", JOptionPane.ERROR_MESSAGE);
           return;            
        }    
        String choiceClave = groupClave.getSelection().getActionCommand();

        lngContagemDeRegistros = lancamentos.contarLinhasTabelaLancamentos(conn); 
        //.................................  
        if(choiceClave.equals("ManterClave") == true)
        {
           lngNovaClave = 0;
           // verificar se a tabela Lancamentos est� vazia
             
           if(lngContagemDeRegistros > 0)
           {
             JOptionPane.showMessageDialog(null,"Para manter as Claves antigas na importa��o\na Tabela Lacamentos deve estar vazia", "Erro"  , JOptionPane.ERROR_MESSAGE);
             return;
           } 
        } 
        if(choiceClave.equals("CriarClave") == true)
        {
          if(lngContagemDeRegistros == 0)
          {
             lngNovaClave = 1;
          }
          else
          { 
            lngNovaClave = lancamentos.obterClaveMaximaDaTabelaLancamentos(conn) + 1; 
          }
        }
        //.................................
        //JOptionPane.showMessageDialog(null,"lngNovaClave = " + lngNovaClave , "Teste"  , JOptionPane.ERROR_MESSAGE);
         
        lancamentos.importarTodaTabelaLancamAuxParaTabelaLancamentos(lngNovaClave); //conn, lngNovaClave);

        //---------------------------------------------
        jtxfSomaDebitos.setText(""); 
        jtxfSomaCreditos.setText("");
        intSequenciaOp = 0;
        //- - - - - - - - - - - - - - - - - - - - - - -

  }
  //-------------------------------------------------------------------
  //                 F9
  public void tamanhoArquivoTxT()
  {
    //JOptionPane.showMessageDialog(null, "apertou F9");
    long lngTamanhoDoArquivo = 0;

    File arquivo = new File("lancamen.txt");
    if(arquivo.exists() == true)
    {
       lngTamanhoDoArquivo = arquivo.length();
       JOptionPane.showMessageDialog(null,"O arquivo lancament.txt cont�m  " + lngTamanhoDoArquivo + " bytes" , "Tamanho do Arquivo lancamen.txt"  , JOptionPane.INFORMATION_MESSAGE);  //ERROR_MESSAGE);      
    }
    else
    {
      JOptionPane.showMessageDialog(null,"O arquivo lancament.txt n�o foi encontrado" , "Tamanho do Arquivo lancamen.txt"  , JOptionPane.INFORMATION_MESSAGE);  //ERROR_MESSAGE);
    }

  }
  //-------------------------------------------------------------------
  //                 F10
  public void contagemDeRegistros()
  {
    //JOptionPane.showMessageDialog(null, "apertou F10");
    long lngContagemDeLinhas = 0;
    ULancamAux lancamaux = new ULancamAux();
    strConsultaSQL = "select count(clave) from lancamaux";
    lngContagemDeLinhas  =  lancamaux.contarLinhasTabelaLancamAux(conn, strConsultaSQL);
    JOptionPane.showMessageDialog(null,"A tabela LancamAux cont�m  " + lngContagemDeLinhas + " Registros" , "Contagem de Registros"  , JOptionPane.INFORMATION_MESSAGE);  //ERROR_MESSAGE);

  }
  //-------------------------------------------------------------------


  //====================== Alt + Tecla ==============
  //DungInic
  //DungMov
  //DungFin
  //ManterClavesAnteriores
  //CriarClavesNovas
  //-------------------------------------------------------------------
  //         I
  public class  DungInic extends AbstractAction 
  {
    public DungInic() 
    {
      putValue(NAME, "DungInic.txt");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_I));
    }
    public void actionPerformed(ActionEvent ae) 
    {

    }
  }
  //-------------------------------------------------------------------
  //         M
  public class  DungMov extends AbstractAction 
  {
    public DungMov() 
    {
      putValue(NAME, "DungMov.txt");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_M));
    }
    public void actionPerformed(ActionEvent ae) 
    {

    }
  }
  //-------------------------------------------------------------------
  //         F
  public class DungFin extends AbstractAction 
  {
    public DungFin() 
    {
      putValue(NAME, "DungFin.txt");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_F));
    }
    public void actionPerformed(ActionEvent ae) 
    {

    }
  }
  //-------------------------------------------------------------------
  //         C
  public class ManterClavesAnteriores extends AbstractAction 
  {
    public ManterClavesAnteriores() 
    {
      putValue(NAME, "Manter Claves Anteriores");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_C));
    }
    public void actionPerformed(ActionEvent ae) 
    {

    }
  }
  //-------------------------------------------------------------------
  //         N
  public class CriarClavesNovas extends AbstractAction 
  {
    public CriarClavesNovas() 
    {
      putValue(NAME, "Criar Claves Novas");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_N));
    }
    public void actionPerformed(ActionEvent ae) 
    {

    }
  }
  //-------------------------------------------------------------------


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
