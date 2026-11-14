package javacalamusteste;

//ConsultarLancamentosGui 23-01-2006 Dialog

import java.awt.*;
import java.awt.event.*;

import java.util.*;
import java.io.*;
//import java.io.File;
import java.text.*;
import java.util.Date;
import java.sql.*;
 
import javax.swing.*;
import javax.swing.border.*;

import javax.swing.event.*;
import javax.swing.table.*;


/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0

  public ConsultarLancamentosGui()

 */

public class ConsultarLancamentosGui  extends JDialog //JFrame 
{

  int intPosicao  = 0;

  protected JTable m_table;
  protected LancamentosTableData m_data;
  protected JLabel m_title;

  String strConsultaSQL = ""; 
  String linha         ; //= "C:\\DelphiCalamusCLX\\CALAMUSIDK.GDB";
  String nomeServidor  ;

  JPanel contentPane;
  JButton jbtnInicio = new JButton();

  JPanel jPanel1 = new JPanel();
  Border border1;
  TitledBorder titledBorder1;
  JTextArea jtaTextoSQL = new JTextArea();

  JScrollPane jscrollppsSQL = new JScrollPane();
  String strAjuda = "";
  int intStatusAjuda     = 0;

  Border border2;
  JPanel jPanel2 = new JPanel();
  Border border3;
  TitledBorder titledBorder2;
  JScrollPane jscrollpps = new JScrollPane();

  JButton jbtnAnterior                     = new JButton();
  JButton jbtnSeguinte                     = new JButton();
  JButton jbtnFim                          = new JButton();
  JButton jbtnVoltar                       = new JButton();
  JButton jbtnSaldoDeUmaConta              = new JButton();
  JButton jbtnSaldoDeUmPeriodo             = new JButton();
  JButton jbtnPesquisaComplementoHistorico = new JButton();
  JButton jbtnSaldoDeUmaData               = new JButton();
  JButton jbtnSomatorioDeLancamentos       = new JButton();
  JButton jbtnSomaDeLancamentosMultiplos   = new JButton();
  JButton jbtnExecutarSQL                  = new JButton();

  JButton jbtnConsultarPlanoDeContas       = new JButton();    
  JButton jbtnConsultarHistoricos          = new JButton();
  JButton jbtnSalvarConsulta               = new JButton();
  JButton jbtnRecuperarConsulta            = new JButton();
  JButton jbtnSalvarTabela                 = new JButton();
  JButton jbtnReiniciarTabela              = new JButton();
  JButton jbtnPlanilhaExterna              = new JButton();

  JLabel jlblResultado = new JLabel();
  JLabel jlblContaUm = new JLabel();
  JLabel klblPrimeiraData = new JLabel();
  JLabel jlblCampoUm = new JLabel();
  JLabel jlblCampo2 = new JLabel();
  JLabel jlblSegundaData = new JLabel();
  JLabel jlblCampoTres = new JLabel();
  JLabel jlblSaldoInicial = new JLabel();
  JLabel jlblDebito = new JLabel();
  JLabel jlblCredito = new JLabel();
  JLabel jlblSaldoFinal = new JLabel();

  JTextField jtxfCampoUm = new JTextField();
  JTextField jtxfCampoDois = new JTextField();
  JTextField jtxfCampoTres = new JTextField();
  JTextField jtxfSaldoInicial = new JTextField();
  JTextField jtxfDebitos = new JTextField();
  JTextField jtxfCreditos = new JTextField();
  JTextField jtxfSaldoFinal = new JTextField();

  Connection conn = null;
  String strMensagem = "";

  private Action SomatorioDeLancamentos       = new SomatorioDeLancamentos();
  private Action SomaDeLancamentosMultiplos   = new SomaDeLancamentosMultiplos();
  private Action PesquisaComplementoHistorico = new PesquisaComplementoHistorico();
  private Action ExecutarSQL                  = new ExecutarSQL();
  private Action SaldoDeUmaData               = new SaldoDeUmaData();
  private Action SaldoDeUmPeriodo             = new SaldoDeUmPeriodo();

  private Action ConsultarPlanoDeContas       = new ConsultarPlanoDeContas();
  private Action ConsultarHistoricos          = new ConsultarHistoricos();
  private Action SalvarConsulta               = new SalvarConsulta(); 
  private Action RecuperarConsulta            = new RecuperarConsulta();
  private Action SalvarTabela                 = new SalvarTabela();
  private Action ReiniciarTabela              = new ReiniciarTabela();
  private Action PlanilhaExterna              = new PlanilhaExterna();


  static MyOwnFocusTraversalPolicy newPolicy;

  //===============================================
  public ConsultarLancamentosGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarConsultarLancamentosGui(conn); 
  }
  //------------------------------------------------
  public ConsultarLancamentosGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarConsultarLancamentosGui(conn); 
  } 
  public ConsultarLancamentosGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarConsultarLancamentosGui(conn); 
  } 
  //------------------------------------------------
  public void executarConsultarLancamentosGui(Connection con) 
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

      //jtxfCampoUm.requestFocus();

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

/*
       //...........................................
       jtxfCampoUm.requestFocus();

         strConsultaSQL = "SELECT * from lancamentos";
 
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           //m_data.retrieveDataLTD(strConsultaSQL, conn);
    ///       m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));
      //...........................................
      this.setFocusTraversalPolicy(newPolicy);

*/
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


  //=================================================
  private void jbInit() throws Exception  
  {

    contentPane = (JPanel) this.getContentPane();

    border1 = BorderFactory.createLineBorder(SystemColor.controlText,1);
//  titledBorder1 = new TitledBorder(border1, " Consultar Lan�amentos ");
    titledBorder1 = new TitledBorder(border1, " Consultar Lan�amentos ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border2 = BorderFactory.createLineBorder(Color.black,0); //1);

    border3 = BorderFactory.createLineBorder(SystemColor.controlText,1);
//  titledBorder2 = new TitledBorder(border3, " Somas ou Saldos ");
    titledBorder1 = new TitledBorder(border1, " Somas ou Saldos ",0,0,new java.awt.Font("Dialog", 0, 11)); 

/*
    contentPane = (JPanel) this.getContentPane();
    border1 = BorderFactory.createLineBorder(SystemColor.controlText,1);
    titledBorder1 = new TitledBorder(border1," Consultar Lan�amentos ");
    border2 = BorderFactory.createLineBorder(Color.black,1);
    border3 = BorderFactory.createLineBorder(SystemColor.controlText,1);
    titledBorder2 = new TitledBorder(border3," Somas ou Saldos ");
*/
    contentPane.setLayout(null);
    this.setSize(new Dimension(701, 500)); //441));
    this.setTitle("Consultar Tabela de Lan�amentos 23-01-2006 Dialog");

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
    jbtnInicio.setBounds(new Rectangle(16, 10, 48, 25)); //16, 25, 48, 25));
    jbtnInicio.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnInicio.setText("<<");
    jbtnInicio.setMargin(new Insets(2, 1, 2, 1));
    jbtnInicio.setFocusable(false);

    jbtnAnterior.setBounds(new Rectangle(65, 10, 48, 25));  //67, 26, 48, 25));
    jbtnAnterior.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnAnterior.setText("<");
    jbtnAnterior.setMargin(new Insets(2, 1, 2, 1));
    jbtnAnterior.setFocusable(false);

    jbtnSeguinte.setBounds(new Rectangle(113, 10, 48, 25)); //112, 26, 48, 25));
    jbtnSeguinte.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnSeguinte.setText(">");
    jbtnSeguinte.setMargin(new Insets(2, 1, 2, 1));
    jbtnSeguinte.setFocusable(false);

    jbtnFim.setBounds(new Rectangle(162, 10, 48, 25)); //159, 27, 52, 25));
    jbtnFim.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnFim.setText(">>");
    jbtnFim.setMargin(new Insets(2, 1, 2, 1));
    jbtnFim.setFocusable(false);

    jbtnVoltar.setBounds(new Rectangle(217, 10, 84, 25)); //217, 27, 84, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setFocusable(false);

    jPanel1.setFont(new java.awt.Font("Dialog", 0, 10));
    jPanel1.setBorder(titledBorder1);
    jPanel1.setBounds(new Rectangle(316, 17, 374, 232));
    jPanel1.setLayout(null);

    jtaTextoSQL.setFont(new java.awt.Font("Dialog", 0, 10));
    jtaTextoSQL.setBorder(border2);
    jtaTextoSQL.setText("");
    jtaTextoSQL.setBounds(new Rectangle(16, 41, 285, 54)); //16, 58, 285, 54));
    //.setFocusable(false);
    jtaTextoSQL.setLineWrap(true);

    strAjuda = "";
    //..........................................................
    jscrollppsSQL.setBorder(BorderFactory.createLineBorder(Color.black));
    jscrollppsSQL.setBounds(new Rectangle(16, 41, 285, 74)); //16, 58, 285, 54));
    jscrollppsSQL.setFocusable(false);
    jscrollppsSQL.setFocusable(false);    
    //..........................................................

    jPanel2.setBorder(titledBorder2);
    jPanel2.setBounds(new Rectangle(18, 126, 282, 121));
    jPanel2.setLayout(null);

    jscrollpps.setBounds(new Rectangle(16, 263, 661, 162));

    jbtnSaldoDeUmaConta.setBounds(new Rectangle(14, 21, 168, 26));
    jbtnSaldoDeUmaConta.setFont(new java.awt.Font("Dialog", 0, 10));
    jbtnSaldoDeUmaConta.setText("Saldo de Uma Conta F2");
    jbtnSaldoDeUmaConta.setMargin(new Insets(2, 1, 2, 1));
    jbtnSaldoDeUmaConta.setFocusable(false);

    jbtnSaldoDeUmPeriodo = new JButton(SaldoDeUmPeriodo);
    jbtnSaldoDeUmPeriodo.setBounds(new Rectangle(188, 21, 168, 26));
    jbtnSaldoDeUmPeriodo.setFont(new java.awt.Font("Dialog", 0, 10));
    //jbtnSaldoDeUmPeriodo.setText("Saldo de um per�odo*");
    jbtnSaldoDeUmPeriodo.setMargin(new Insets(2, 1, 2, 1));
    jbtnSaldoDeUmPeriodo.setFocusable(false);
                                                 
    jbtnPesquisaComplementoHistorico = new JButton(PesquisaComplementoHistorico);
    jbtnPesquisaComplementoHistorico.setBounds(new Rectangle(14, 49, 168, 26));
    jbtnPesquisaComplementoHistorico.setFont(new java.awt.Font("Dialog", 0, 10));
    //jbtnPesquisaComplementoHistorico.setText("Complemento de Hist�rico*");
    jbtnPesquisaComplementoHistorico.setMargin(new Insets(2, 1, 2, 1));
    jbtnPesquisaComplementoHistorico.setFocusable(false);

    jbtnSaldoDeUmaData = new JButton(SaldoDeUmaData);   
    jbtnSaldoDeUmaData.setBounds(new Rectangle(188, 49, 168, 26));
    jbtnSaldoDeUmaData.setFont(new java.awt.Font("Dialog", 0, 10));
    //jbtnSaldoDeUmaData.setText("Saldo de uma Data*");
    jbtnSaldoDeUmaData.setMargin(new Insets(2, 1, 2, 1));
    jbtnSaldoDeUmaData.setFocusable(false);
 
    jbtnSomatorioDeLancamentos = new JButton(SomatorioDeLancamentos);
    jbtnSomatorioDeLancamentos.setBounds(new Rectangle(14, 77, 168, 26));
    jbtnSomatorioDeLancamentos.setFont(new java.awt.Font("Dialog", 0, 10));
    //jbtnSomatorioDeLancamentos.setText("Somat�rio de Lan�amentos`*");
    jbtnSomatorioDeLancamentos.setMargin(new Insets(2, 1, 2, 1));
    jbtnSomatorioDeLancamentos.setFocusable(false);

    jbtnSomaDeLancamentosMultiplos = new JButton(SomaDeLancamentosMultiplos);
    jbtnSomaDeLancamentosMultiplos.setBounds(new Rectangle(188, 77, 168, 26));
    jbtnSomaDeLancamentosMultiplos.setFont(new java.awt.Font("Dialog", 0, 11));
    //jbtnSomaDeLancamentosMultiplos.setText("Soma de Lan�am. M�ltiplos*");
    jbtnSomaDeLancamentosMultiplos.setMargin(new Insets(2, 1, 2, 1));
    jbtnSomaDeLancamentosMultiplos.setFocusable(false);

    jlblContaUm.setFont(new java.awt.Font("Dialog", 0, 10));
    jlblContaUm.setText("Conta Clave ou Complemento F12");
    jlblContaUm.setBounds(new Rectangle(18, 113, 173, 16));

    klblPrimeiraData.setFont(new java.awt.Font("Dialog", 0, 10));
    klblPrimeiraData.setText("Primeira Data, Segunda Clave ou Segunda Conta");
    klblPrimeiraData.setBounds(new Rectangle(19, 146, 270, 16));

    jlblCampoUm.setFont(new java.awt.Font("Dialog", 0, 10));
    jlblCampoUm.setText("1.");
    jlblCampoUm.setBounds(new Rectangle(16, 131, 23, 16));

    jlblCampo2.setFont(new java.awt.Font("Dialog", 0, 10));
    jlblCampo2.setText("2.");
    jlblCampo2.setBounds(new Rectangle(19, 165, 21, 16));

    jlblSegundaData.setFont(new java.awt.Font("Dialog", 0, 10));
    jlblSegundaData.setText("Segunda Data");
    jlblSegundaData.setBounds(new Rectangle(17, 183, 125, 16));

    jlblCampoTres.setFont(new java.awt.Font("Dialog", 0, 10));
    jlblCampoTres.setText("3.");
    jlblCampoTres.setBounds(new Rectangle(19, 201, 18, 16));

    jtxfCampoUm.setFont(new java.awt.Font("Dialog", 0, 10));
    jtxfCampoUm.setText("");
    jtxfCampoUm.setBounds(new Rectangle(38, 129, 307, 18));

    jtxfCampoDois.setFont(new java.awt.Font("Dialog", 0, 10));
    jtxfCampoDois.setText("");
    jtxfCampoDois.setBounds(new Rectangle(37, 164, 309, 18));

    jtxfCampoTres.setFont(new java.awt.Font("Dialog", 0, 10));
    jtxfCampoTres.setText("");
    jtxfCampoTres.setBounds(new Rectangle(36, 199, 128, 17));
  
    jbtnExecutarSQL = new JButton(ExecutarSQL);
    jbtnExecutarSQL.setBounds(new Rectangle(180, 190, 171, 28));
    jbtnExecutarSQL.setFont(new java.awt.Font("Dialog", 0, 10));
    //jbtnExecutarSQL.setText("Executar SQL");
    jbtnExecutarSQL.setMargin(new Insets(2, 1, 2, 1));
    jbtnExecutarSQL.setFocusable(false);

    jlblSaldoInicial.setFont(new java.awt.Font("Dialog", 0, 10));
    jlblSaldoInicial.setText("Saldo Inicial");
    //jlblSaldoInicial.setBounds(new Rectangle(19, 23, 65, 16));
    jlblSaldoInicial.setBounds(new Rectangle(0, 45, 65, 16));

    jlblDebito.setFont(new java.awt.Font("Dialog", 0, 10));
    jlblDebito.setText("D�bito");
  //jlblDebito.setBounds(new Rectangle(0, 46, 65, 16));
    jlblDebito.setBounds(new Rectangle(0, 65, 65, 16)); // delta 22

    jlblCredito.setFont(new java.awt.Font("Dialog", 0, 10));
    jlblCredito.setText("Cr�dito");
    //jlblCredito.setBounds(new Rectangle(0, 66, 62, 16));
    jlblCredito.setBounds(new Rectangle(0, 85, 62, 16));

    jlblSaldoFinal.setFont(new java.awt.Font("Dialog", 0, 10));
    jlblSaldoFinal.setText("Saldo Final");
  //jlblSaldoFinal.setBounds(new Rectangle(0, 88, 69, 16));
    jlblSaldoFinal.setBounds(new Rectangle(0, 105, 69, 16));


    jtxfSaldoInicial.setFont(new java.awt.Font("Dialog", 0, 10));
    jtxfSaldoInicial.setText("");
    //jtxfSaldoInicial.setBounds(new Rectangle(95, 23, 117, 17));
    jtxfSaldoInicial.setBounds(new Rectangle(66, 46, 104, 18));
    jtxfSaldoInicial.setEditable(false);    
    jtxfSaldoInicial.setBackground(Color.orange);
    jtxfSaldoInicial.setHorizontalAlignment(SwingConstants.RIGHT);


    jtxfDebitos.setFont(new java.awt.Font("Dialog", 0, 10));
    jtxfDebitos.setText("");
    //jtxfDebitos.setBounds(new Rectangle(98, 47, 117, 18));
    jtxfDebitos.setBounds(new Rectangle(66, 65, 104, 18));
    jtxfDebitos.setEditable(false);    
    jtxfDebitos.setBackground(Color.orange);
    jtxfDebitos.setHorizontalAlignment(SwingConstants.RIGHT);

    jtxfCreditos.setFont(new java.awt.Font("Dialog", 0, 10));
    jtxfCreditos.setText("");
    //jtxfCreditos.setBounds(new Rectangle(96, 69, 114, 18));
    jtxfCreditos.setBounds(new Rectangle(66, 84, 104, 18));
    jtxfCreditos.setEditable(false);    
    jtxfCreditos.setBackground(Color.orange);
    jtxfCreditos.setHorizontalAlignment(SwingConstants.RIGHT);

    jtxfSaldoFinal.setFont(new java.awt.Font("Dialog", 0, 10));
    jtxfSaldoFinal.setText("");
    //jtxfSaldoFinal.setBounds(new Rectangle(94, 92, 115, 16));
    jtxfSaldoFinal.setBounds(new Rectangle(66, 103, 104, 18));
    jtxfSaldoFinal.setEditable(false);    
    jtxfSaldoFinal.setBackground(Color.orange);
    jtxfSaldoFinal.setHorizontalAlignment(SwingConstants.RIGHT);


    //=======================================================
    m_data = new LancamentosTableData();
    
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
                
    jscrollpps.getViewport().setBackground(m_table.getBackground());
    jscrollpps.getViewport().add(m_table);
 
    //getContentPane().add(ps, BorderLayout.CENTER);

    //=======================================================
    
    jlblResultado.setFont(new java.awt.Font("Dialog", 0, 10));
    jlblResultado.setText("Resultado:");
    jlblResultado.setBounds(new Rectangle(112, 155, 163, 16));


    jbtnConsultarPlanoDeContas = new JButton(ConsultarPlanoDeContas);
    jbtnConsultarPlanoDeContas.setBounds(new Rectangle(16, 120,  94, 25));
    jbtnConsultarPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 10));
    //jbtnConsultarPlanoDeContas.setText("Plano de Contas");
    jbtnConsultarPlanoDeContas.setMargin(new Insets(2, 1, 2, 1));
    jbtnConsultarPlanoDeContas.setFocusable(false);

    jbtnConsultarHistoricos = new JButton(ConsultarHistoricos);
    jbtnConsultarHistoricos.setBounds(new Rectangle(16 + 94 + 3, 120,  84, 25)); //94, 25));
    jbtnConsultarHistoricos.setFont(new java.awt.Font("Dialog", 0, 10));
    //jbtnConsultarHistoricos.setText("Hist�ricos");
    jbtnConsultarHistoricos.setMargin(new Insets(2, 1, 2, 1));
    jbtnConsultarHistoricos.setFocusable(false);

    jbtnSalvarConsulta = new JButton(SalvarConsulta);
    jbtnSalvarConsulta.setBounds(new Rectangle(16 + 94 + 3 + 87, 120, 104, 25)); //vertical 16, 141,  94, 25));
    jbtnSalvarConsulta.setFont(new java.awt.Font("Dialog", 0, 10));
    //jbtnSalvarConsulta.setText("Salvar Consulta");
    jbtnSalvarConsulta.setMargin(new Insets(2, 1, 2, 1));
    jbtnSalvarConsulta.setFocusable(false);

    jbtnRecuperarConsulta = new JButton(RecuperarConsulta);
    jbtnRecuperarConsulta.setBounds(new Rectangle(16 + 94 + 3 + 87, 147, 104, 25)); //vertical 16, 141,  94, 25));
    jbtnRecuperarConsulta.setFont(new java.awt.Font("Dialog", 0, 10));
    //jbtnRecuperarConsulta.setText("Recuperar Consulta");
    jbtnRecuperarConsulta.setMargin(new Insets(2, 1, 2, 1));           
    jbtnRecuperarConsulta.setFocusable(false);

    jbtnSalvarTabela = new JButton(SalvarTabela);
    jbtnSalvarTabela.setBounds(new Rectangle(16 + 94 + 3 + 87, 174, 104, 25)); //vertical 16, 141,  94, 25));
    jbtnSalvarTabela.setFont(new java.awt.Font("Dialog", 0, 10));
    //jbtnSalvarTabela.setText("Salvar Tabela");
    jbtnSalvarTabela.setMargin(new Insets(2, 1, 2, 1));           
    jbtnSalvarTabela.setFocusable(false);

    jbtnReiniciarTabela              = new JButton(ReiniciarTabela);
    jbtnReiniciarTabela.setBounds(new Rectangle(16 + 94 + 3 + 87, 201, 104, 25)); //vertical 16, 141,  94, 25));
    jbtnReiniciarTabela.setFont(new java.awt.Font("Dialog", 0, 10));
    //jbtnReiniciarTabela.setText("Reiniciar Tabela");
    jbtnReiniciarTabela.setMargin(new Insets(2, 1, 2, 1));           
    jbtnReiniciarTabela.setFocusable(false);


    jbtnPlanilhaExterna              = new JButton(PlanilhaExterna);
    jbtnPlanilhaExterna.setBounds(new Rectangle(16 + 94 + 3 + 87, 228, 104, 25)); //vertical 16, 141,  94, 25));
    jbtnPlanilhaExterna.setFont(new java.awt.Font("Dialog", 0, 10));
    //jbtnPlanilhaExterna.setText("Planilha Externa");
    jbtnPlanilhaExterna.setMargin(new Insets(2, 1, 2, 1));           
    jbtnPlanilhaExterna.setFocusable(false);


/*
    jbtnConsultarPlanoDeContas
    jbtnConsultarHistoricos
    jbtnSalvarConsulta
    jbtnRecuperarConsulta
    jbtnSalvarTabela
    jbtnReiniciarTabela
    jbtnPlanilhaExterna
*/

    contentPane.add(jbtnConsultarPlanoDeContas, null);
    contentPane.add(jbtnConsultarHistoricos, null);
    contentPane.add(jbtnSalvarConsulta, null);
    contentPane.add(jbtnRecuperarConsulta, null);
    contentPane.add(jbtnSalvarTabela, null);
    contentPane.add(jbtnReiniciarTabela, null);
    contentPane.add(jbtnPlanilhaExterna, null);
    contentPane.add(jlblResultado, null);

    //=======================================================

    contentPane.add(jbtnAnterior, null);
    contentPane.add(jbtnInicio, null);
    contentPane.add(jbtnSeguinte, null);
    contentPane.add(jbtnFim, null);
    contentPane.add(jbtnVoltar, null);
    //contentPane.add(jtaTextoSQL, null);


    contentPane.add(jscrollpps, BorderLayout.CENTER); //null);

    contentPane.add(jPanel1, null);
    jPanel1.add(jbtnSaldoDeUmaConta, null);
    jPanel1.add(jbtnSaldoDeUmPeriodo, null);
    jPanel1.add(jbtnPesquisaComplementoHistorico, null);
    jPanel1.add(jbtnSaldoDeUmaData, null);
    jPanel1.add(jbtnSomatorioDeLancamentos, null);
    jPanel1.add(jbtnSomaDeLancamentosMultiplos, null);
    jPanel1.add(jlblContaUm, null);
    jPanel1.add(klblPrimeiraData, null);
    jPanel1.add(jlblCampoUm, null);
    jPanel1.add(jlblCampo2, null);
    jPanel1.add(jlblSegundaData, null);
    jPanel1.add(jlblCampoTres, null);
    jPanel1.add(jtxfCampoUm, null);
    jPanel1.add(jtxfCampoDois, null);
    jPanel1.add(jtxfCampoTres, null);
    jPanel1.add(jbtnExecutarSQL, null);
    contentPane.add(jPanel2, null);
    jPanel2.add(jlblSaldoInicial, null);
    jPanel2.add(jlblDebito, null);
    jPanel2.add(jlblCredito, null);
    jPanel2.add(jlblSaldoFinal, null);
    jPanel2.add(jtxfDebitos, null);
    jPanel2.add(jtxfCreditos, null);
    jPanel2.add(jtxfSaldoFinal, null);
    jPanel2.add(jtxfSaldoInicial, null);

    //...................................
    //jtaTextoSQL
    contentPane.add(jscrollppsSQL, null);
    jscrollppsSQL.getViewport().setBackground(jtaTextoSQL.getBackground());
    jscrollppsSQL.getViewport().add(jtaTextoSQL); 
    //...................................


    //this.setVisible(true);

    //.......................................

    jbtnExecutarSQL.addActionListener( new java.awt.event.ActionListener() // Voltar
    {
      public void actionPerformed(ActionEvent ev)
      {
         //executarSQL();  
/*
        int intLen = 0;
        String strTextoSQL = "";
        strTextoSQL = jtaTextoSQL.getText();     
        strTextoSQL = strTextoSQL.trim();   
        intLen = strTextoSQL.length();
        String strOtherString = "";
        strOtherString = "SUM"; 

        UCalamGeral calamgeral = new UCalamGeral(); 

        if(strTextoSQL.equals("") == true)
        {  
         JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Digite a Consulta SQL no campo pr�prio", "Erro", JOptionPane.ERROR_MESSAGE);           
          return;
        }
        //..................................... select sum(
        if(calamgeral.verSeContemSubstring(strTextoSQL, strOtherString) == true)
        {
          JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "O operador " + strOtherString + " n�o � permitido", "Erro", JOptionPane.ERROR_MESSAGE);           
          return;
        }
        //..................................... select count(
        strOtherString = "COUNT";
        if(calamgeral.verSeContemSubstring(strTextoSQL, strOtherString) == true)
        {
          JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "O operador " + strOtherString + " n�o � permitido", "Erro", JOptionPane.ERROR_MESSAGE);           
          return;
        }

        //.....................................
        strConsultaSQL = strTextoSQL;
        //m_table.setModel(null); // d� erro
        retrieveData(); 
*/
      } 
    });
    //.......................................
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener() // Voltar  Button1
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar();
        //dispose();  //System.exit(0);
      } 
    });
    //.......................................
    //============================================================
    //.......................................
       jbtnInicio.addActionListener(new java.awt.event.ActionListener()
       {
          public void actionPerformed(ActionEvent evt)
          {
             inicio();
          }
       });
       //=============================================================
       jbtnFim.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent evt)
         {
            fim();
         }
       });
       //==============================================================
       jbtnAnterior.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent evt)
         {
            anterior();
         }
       });
       //=============================================================
       jbtnSeguinte.addActionListener(new java.awt.event.ActionListener()
       {
          public void actionPerformed(ActionEvent evt)
          {
             seguinte();
          }
        });
    //----------------------------------------------------------- 
    jbtnConsultarPlanoDeContas.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {

      }
    });
    //----------------------------------------------------------- 
    jbtnConsultarHistoricos.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {

      }
    });
    //----------------------------------------------------------- 
    jbtnSalvarConsulta.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {

      }
    });
    //----------------------------------------------------------- 
    jbtnRecuperarConsulta.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {

      }
    });
    //----------------------------------------------------------- 
    jbtnSalvarTabela.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {

      }
    });
    //----------------------------------------------------------- 
    jbtnReiniciarTabela.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {

      }
    });
    //----------------------------------------------------------- 
    jbtnPlanilhaExterna.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {

      }
    });
    //----------------------------------------------------------- 
    //============================================================
    jbtnSomaDeLancamentosMultiplos.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {//         
         jbtnSomaDeLancamentosMultiplos_actionPerformed(evt);
       }
    });
   
    //============================================================ 
    jbtnSomatorioDeLancamentos.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {//         
         jbtnSomatorioDeLancamentos_actionPerformed(evt);
       }
    });
    //============================================================
    jbtnPesquisaComplementoHistorico.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {//         
         jbtnPesquisaComplementoHistorico_actionPerformed(evt);
       }
    });
    //============================================================
    jbtnSaldoDeUmPeriodo.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {//         
         jbtnSaldoDeUmPeriodo_actionPerformed(evt);
       }
    });
    //=============================================================
    jbtnSaldoDeUmaData.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {//         
         jbtnSaldoDeUmaData_actionPerformed(evt);
       }
    });

    //=============================================================
    jbtnSaldoDeUmaConta.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {//         
         jbtnSaldoDeUmaConta_actionPerformed(evt);
       }
    }); 
    //============================================================
    //##################################################################
       //...........................................
       jtxfCampoUm.requestFocus();

         strConsultaSQL = "SELECT * from lancamentos";
 
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           //m_data.retrieveDataLTD(strConsultaSQL, conn);
           m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));
      //...........................................
      this.setFocusTraversalPolicy(newPolicy);
     //##################################################################

     this.setVisible(true);

  }  //Fim jbInit

//.............................................

  void jbtnSomaDeLancamentosMultiplos_actionPerformed(ActionEvent e) 
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
/*
         NumberFormat nf = NumberFormat.getInstance();

         int    intErro        = 0;
         double dblSomaDebito  = 0;
         double dblSomaCredito = 0;
         String strCampo       = "";

         jtxfSaldoInicial.setText("");
         jtxfDebitos.setText("");
         jtxfCreditos.setText("");
         jtxfSaldoFinal.setText("");

         jtxfCampoDois.setText("");
         jtxfCampoTres.setText("");


         ULancamentos lancamentos = new ULancamentos(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();

         //------------ somar debitos
         strCampo = jtxfCampoUm.getText();
         strCampo = strCampo.trim();

         if(strCampo.equals("") == true)
         {  
          JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Lan�amento M�ltiplo: Digite o C�digo Reduzido no Campo 1", "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }
      

         intErro  = calamgeral.conferirNumeroInteiro(strCampo);      
         if(intErro > 0)
         {
           jtxfSaldoInicial.setText("");
           jtxfDebitos.setText("");
           jtxfCreditos.setText("");
           jtxfSaldoFinal.setText("");
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Lan�amento M�ltiplo: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }
         strConsultaSQL = "Select sum(valordebito) from lancamentos where naoprimeiraformula = " +  strCampo;  
         dblSomaDebito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfDebitos.setText(nf.format(dblSomaDebito)); //new Double(dblSomaDebito).toString());

         //------------ somar creditos
         strConsultaSQL = "Select sum(valorcredito) from lancamentos where naoprimeiraformula = " +  strCampo;  
         dblSomaCredito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfCreditos.setText(nf.format(dblSomaCredito));   //new Double(dblSomaCredito).toString());
         //-----------  diferen�a entre somas
         jtxfSaldoFinal.setText(nf.format(dblSomaDebito - dblSomaCredito));   //new Double(dblSomaDebito - dblSomaCredito).toString());

         //------------ preencher Jtable
         strConsultaSQL = "Select * from lancamentos where naoprimeiraformula = " +  strCampo;
         retrieveData(); 
         //---------------------------------------
         //strConsultaSQL = "";
*/
      }
    };
    SwingUtilities.invokeLater(updater);
  }
  //====================================================
  void jbtnSomatorioDeLancamentos_actionPerformed(ActionEvent e) 
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
/*
  //jtxfSaldoInicial
  //jtxfDebitos
  //jtxfCreditos
  //jtxfSaldoFinal
  //jtxfCampoUm
  //jtxfCampoDois
  //jtxfCampoTres
  // select sum(valordebito), sum(valorcredito) from lancamentos where clave >= 3 and clave <= 200
  // saldo inicial:
  // select sum(valordebito)  from lancamentos where clave < 3
  // select sum(valorcredito) from lancamentos where clave < 3
   //movimento
   //select sum(valordebito)  from lancamentos where clave >= 3 and clave <= 200
   //select sum(valorcredito) from lancamentos where clave >= 3 and clave <= 200


         NumberFormat nf = NumberFormat.getInstance();

         int    intErro        = 0;
         double dblSomaDebitoIni  = 0;
         double dblSomaCreditoIni = 0;
         double dblSomaDebitoMov  = 0;
         double dblSomaCreditoMov = 0;
         double dblSaldoFinal     = 0;

         String strCampo1      = "";
         String strCampo2      = "";
         String strCampo3      = "";

         jtxfSaldoInicial.setText("");
         jtxfDebitos.setText("");
         jtxfCreditos.setText("");
         jtxfSaldoFinal.setText("");

         jtxfCampoTres.setText("");

         ULancamentos lancamentos = new ULancamentos(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();

     //SALDO INICIAL
         //------------ Saldo Inicial somar debitos
         strCampo1 = jtxfCampoUm.getText();
         strCampo1 = strCampo1.trim();

         if(strCampo1.equals("") == true)
         {  
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Soma de Lan�amentos: Digite o C�digo Reduzido no Campo 1", "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strCampo2 = jtxfCampoDois.getText();
         strCampo2 = strCampo2.trim();

         if(strCampo2.equals("") == true)
         {  
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Soma de Lan�amentos: Digite o C�digo Reduzido no Campo 2", "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }


         intErro  = calamgeral.conferirNumeroInteiro(strCampo1);      
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Campo 1: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         intErro  = calamgeral.conferirNumeroInteiro(strCampo2);      
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Campo 2: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strConsultaSQL      = "Select sum(valordebito) from lancamentos where clave < " +  strCampo1;  
         dblSomaDebitoIni    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         //jtxfDebitos.setText(new Double(dblSomaDebito).toString());

         //------------ Saldo Inicial somar creditos
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where clave < " +  strCampo1;  
         dblSomaCreditoIni   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfSaldoInicial.setText(nf.format(dblSomaDebitoIni - dblSomaCreditoIni)); //new Double(dblSomaDebitoIni - dblSomaCreditoIni).toString());

     //MOVIMENTO DO PERIODO
         strConsultaSQL      = "Select sum(valordebito) from lancamentos where clave >= " +  strCampo1 + " and clave <= " +  strCampo2;  
         dblSomaDebitoMov    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfDebitos.setText(nf.format(dblSomaDebitoMov)); //new Double(dblSomaDebitoMov).toString());

         //------------ Saldo Inicial somar creditos
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where clave >= " +  strCampo1 + " and clave <= " +  strCampo2;    
         dblSomaCreditoMov   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfCreditos.setText(nf.format(dblSomaCreditoMov)); //new Double(dblSomaCreditoMov).toString());

     //SALDO FINAL
         //-----------  diferen�a entre somas
         dblSaldoFinal = dblSomaDebitoIni -  dblSomaCreditoIni + dblSomaDebitoMov - dblSomaCreditoMov;
         jtxfSaldoFinal.setText(nf.format(dblSaldoFinal)); //new Double(dblSaldoFinal).toString());

         //------------ preencher Jtable
         strConsultaSQL = "Select * from lancamentos where clave >= " +  strCampo1 + " and clave <= " +  strCampo2;    
         retrieveData(); 
         //---------------------------------------
         //strConsultaSQL = "";
*/         

      }
    };
    SwingUtilities.invokeLater(updater);
  }

  //===================================================
  void jbtnSaldoDeUmPeriodo_actionPerformed(ActionEvent e) 
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
/*
  //jtxfSaldoInicial
  //jtxfDebitos
  //jtxfCreditos
  //jtxfSaldoFinal

  //jtxfCampoUm
  //jtxfCampoDois
  //jtxfCampoTres

  //select * from lancamentos where datalancam >= '24.07.2000' and datalancam <= '31.07.2004'
  //select * from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'
  //select sum(valordebito) as debito from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'

  // saldo inicial:
  // select sum(valordebito)  from lancamentos where datalancam < '24.07.2000'
  // select sum(valorcredito) from lancamentos where datalancam < '24.07.2000'

  // movimento
  // select sum(valordebito)  as debito from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'
  // select sum(valorcredito) as debito from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'


         int    intErro        = 0;
         double dblSomaDebitoIni  = 0;
         double dblSomaCreditoIni = 0;
         double dblSomaDebitoMov  = 0;
         double dblSomaCreditoMov = 0;
         double dblSaldoFinal     = 0;

         String strCampo1      = "";
         String strCampo2      = "";
         String strCampo3      = "";

         jtxfSaldoInicial.setText("");
         jtxfDebitos.setText("");
         jtxfCreditos.setText("");
         jtxfSaldoFinal.setText("");

         jtxfCampoUm.setText("");
         //jtxfCampoDois.setText("");
         //jtxfCampoTres.setText("");

         ULancamentos lancamentos = new ULancamentos(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();

     //SALDO INICIAL
         //------------ Saldo Inicial somar debitos
         //strCampo1 = jtxfCampoUm.getText();
         //strCampo1 = strCampo1.trim();

         strCampo2 = jtxfCampoDois.getText(); //data inicial
         strCampo2 = strCampo2.trim();
         
         strCampo3 = jtxfCampoTres.getText(); //data final
         strCampo3 = strCampo3.trim();

        
  //Data converter para dd.mm.aaaa

         strCampo2 = calamgeral.ajeitarData(strCampo2);
         intErro   = calamgeral.conferirFormatoDeData(strCampo2);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Campo 2: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strCampo3 = calamgeral.ajeitarData(strCampo3);
         intErro   = calamgeral.conferirFormatoDeData(strCampo3);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Campo 3: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         intErro = calamgeral.verificarSeDataEmOrdemCrescente(strCampo2,strCampo3);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Datas invertidas: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strConsultaSQL      = "Select sum(valordebito) from lancamentos where datalancam < '" +  strCampo2 + "'";  
         dblSomaDebitoIni    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         //jtxfDebitos.setText(new Double(dblSomaDebito).toString());

         NumberFormat nf = NumberFormat.getInstance();
         //------------ Saldo Inicial somar creditos
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where datalancam < '" +  strCampo2 + "'";  
         dblSomaCreditoIni   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfSaldoInicial.setText(nf.format(dblSomaDebitoIni - dblSomaCreditoIni)); //new Double(dblSomaDebitoIni - dblSomaCreditoIni).toString());

     //MOVIMENTO DO PERIODO
         strConsultaSQL      = "Select sum(valordebito) from lancamentos where datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";  
         dblSomaDebitoMov    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfDebitos.setText(nf.format(dblSomaDebitoMov)); //new Double(dblSomaDebitoMov).toString());

         //------------ Saldo Inicial somar creditos
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";    
         dblSomaCreditoMov   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfCreditos.setText(nf.format(dblSomaCreditoMov)); //new Double(dblSomaCreditoMov).toString());

     //SALDO FINAL
         //-----------  diferen�a entre somas
         dblSaldoFinal = dblSomaDebitoIni -  dblSomaCreditoIni + dblSomaDebitoMov - dblSomaCreditoMov;
         jtxfSaldoFinal.setText(nf.format(dblSaldoFinal)); //new Double(dblSaldoFinal).toString());

         //------------ preencher Jtable
         strConsultaSQL = "Select * from lancamentos where datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";
         retrieveData(); 
         //---------------------------------------
         //strConsultaSQL = "";

         jtxfCampoDois.setText(strCampo2); 
         jtxfCampoTres.setText(strCampo3);
*/         

      }
    };
    SwingUtilities.invokeLater(updater);
  }
  //===================================================
  void jbtnSaldoDeUmaData_actionPerformed(ActionEvent e) 
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {

    //jbtnSaldoDeUmaData
/*
  //jtxfSaldoInicial
  //jtxfDebitos
  //jtxfCreditos
  //jtxfSaldoFinal

  //jtxfCampoUm
  //jtxfCampoDois
  //jtxfCampoTres

   //select * from lancamentos where datalancam >= '24.07.2000' and datalancam <= '31.07.2004'
   //select * from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'
   //select sum(valordebito) as debito from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'

   //saldo inicial:
   //select sum(valordebito)  from lancamentos where datalancam < '24.07.2000'
   //select sum(valorcredito) from lancamentos where datalancam < '24.07.2000'

   //movimento
   //select sum(valordebito)  as debito from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'
   //select sum(valorcredito) as debito from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'


         int    intErro        = 0;
         double dblSomaDebitoIni  = 0;
         double dblSomaCreditoIni = 0;
         double dblSomaDebitoMov  = 0;
         double dblSomaCreditoMov = 0;
         double dblSaldoFinal     = 0;

         String strCampo1      = "";
         String strCampo2      = "";
         String strCampo3      = "";

         jtxfSaldoInicial.setText("");
         jtxfDebitos.setText("");
         jtxfCreditos.setText("");
         jtxfSaldoFinal.setText("");

         jtxfCampoUm.setText("");
         //jtxfCampoDois.setText("");
         //jtxfCampoTres.setText("");

         ULancamentos lancamentos = new ULancamentos(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();

     //SALDO INICIAL
         //------------ Saldo Inicial somar debitos
         //strCampo1 = jtxfCampoUm.getText();
         //strCampo1 = strCampo1.trim();

         strCampo2 = jtxfCampoDois.getText();
         strCampo2 = strCampo2.trim();
         
         jtxfCampoTres.setText(strCampo2);
         strCampo3 = jtxfCampoTres.getText();
         strCampo3 = strCampo3.trim();
        
  //Data converter para dd.mm.aaaa

         strCampo2 = calamgeral.ajeitarData(strCampo2);
         intErro   = calamgeral.conferirFormatoDeData(strCampo2);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "*** Campo 2: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strCampo3 = calamgeral.ajeitarData(strCampo3);
         intErro   = calamgeral.conferirFormatoDeData(strCampo3);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Campo 3: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strConsultaSQL      = "Select sum(valordebito) from lancamentos where datalancam < '" +  strCampo2 + "'";  
         dblSomaDebitoIni    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         //jtxfDebitos.setText(new Double(dblSomaDebito).toString());

         NumberFormat nf = NumberFormat.getInstance();
         //------------ Saldo Inicial somar creditos
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where datalancam < '" +  strCampo2 + "'";  
         dblSomaCreditoIni   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfSaldoInicial.setText(nf.format(dblSomaDebitoIni - dblSomaCreditoIni)); //new Double(dblSomaDebitoIni - dblSomaCreditoIni).toString());

     //MOVIMENTO DO PERIODO
         strConsultaSQL      = "Select sum(valordebito) from lancamentos where datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";  
         dblSomaDebitoMov    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfDebitos.setText(nf.format(dblSomaDebitoMov)); //new Double(dblSomaDebitoMov).toString());

         //------------ Saldo Inicial somar creditos
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";    
         dblSomaCreditoMov   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfCreditos.setText(nf.format(dblSomaCreditoMov)); //new Double(dblSomaCreditoMov).toString());


     //SALDO FINAL
         //-----------  diferen�a entre somas
         dblSaldoFinal = dblSomaDebitoIni -  dblSomaCreditoIni + dblSomaDebitoMov - dblSomaCreditoMov;
         jtxfSaldoFinal.setText(nf.format(dblSaldoFinal)); //new Double(dblSaldoFinal).toString());

         //------------ preencher Jtable
         strConsultaSQL = "Select * from lancamentos where datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";
         retrieveData(); 
         //---------------------------------------
         //strConsultaSQL = "";

         jtxfCampoDois.setText(strCampo2); 
         jtxfCampoTres.setText(strCampo3);
         
*/
      }
    };
    SwingUtilities.invokeLater(updater);
  }


  //===================================================

  void jbtnSaldoDeUmaConta_actionPerformed(ActionEvent e) 
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
         saldoDeUmaConta(); 

/* saldoDeUmaConta()
  jtxfSaldoInicial
  jtxfDebitos
  jtxfCreditos
  jtxfSaldoFinal

  jtxfCampoUm
  jtxfCampoDois
  jtxfCampoTres

select * from lancamentos where datalancam >= '24.07.2000' and datalancam <= '31.07.2004'
select * from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'
select sum(valordebito) as debito from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'

   saldo inicial:
   select sum(valordebito)  from lancamentos where datalancam < '24.07.2000'
   select sum(valorcredito) from lancamentos where datalancam < '24.07.2000'

   movimento
   select sum(valordebito)  as debito from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'
   select sum(valorcredito) as debito from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'

*/
/*
         int    intErro        = 0;
         double dblSomaDebitoIni  = 0;
         double dblSomaCreditoIni = 0;
         double dblSomaDebitoMov  = 0;
         double dblSomaCreditoMov = 0;
         double dblSaldoFinal     = 0;

         String strCampo1      = "";
         String strCampo2      = "";
         String strCampo3      = "";

         jtxfSaldoInicial.setText("");
         jtxfDebitos.setText("");
         jtxfCreditos.setText("");
         jtxfSaldoFinal.setText("");

         //jtxfCampoUm.setText("");
         //jtxfCampoDois.setText("");
         //jtxfCampoTres.setText("");

         ULancamentos lancamentos = new ULancamentos(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();

     //SALDO INICIAL
         //------------ Saldo Inicial somar debitos
         strCampo1 = jtxfCampoUm.getText();
         strCampo1 = strCampo1.trim();
         
         if(calamgeral.verSeStringSoTemNumeros(strCampo1) == false)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Campo 1: Digite um n�mero", "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strCampo2 = jtxfCampoDois.getText();
         strCampo2 = strCampo2.trim();
         
         strCampo3 = jtxfCampoTres.getText();
         strCampo3 = strCampo3.trim();
        
  //Data converter para dd.mm.aaaa

         strCampo2 = calamgeral.ajeitarData(strCampo2);
         intErro   = calamgeral.conferirFormatoDeData(strCampo2);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Campo 2: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strCampo3 = calamgeral.ajeitarData(strCampo3);
         intErro   = calamgeral.conferirFormatoDeData(strCampo3);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Campo 3: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         intErro = calamgeral.verificarSeDataEmOrdemCrescente(strCampo2,strCampo3);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Datas invertidas: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strConsultaSQL      = "Select sum(valordebito) from lancamentos where (debitoreduzido = " + strCampo1 + " or creditoreduzido = " + strCampo1  + ") and datalancam < '" +  strCampo2 + "'";  
         dblSomaDebitoIni    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         //jtxfDebitos.setText(new Double(dblSomaDebito).toString());

         //------------ Saldo Inicial somar creditos
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where  (debitoreduzido = " + strCampo1 + " or creditoreduzido = " + strCampo1  + ") and datalancam < '" +  strCampo2 + "'";  
         dblSomaCreditoIni   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfSaldoInicial.setText(new Double(dblSomaDebitoIni - dblSomaCreditoIni).toString());

     //MOVIMENTO DO PERIODO
         strConsultaSQL      = "Select sum(valordebito) from lancamentos where  (debitoreduzido = " + strCampo1 + " or creditoreduzido = " + strCampo1  + ") and datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";  
         dblSomaDebitoMov    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfDebitos.setText(new Double(dblSomaDebitoMov).toString());

         //------------ Saldo Inicial somar creditos
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where  (debitoreduzido = " + strCampo1 + " or creditoreduzido = " + strCampo1  + ") and datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";    
         dblSomaCreditoMov   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfCreditos.setText(new Double(dblSomaCreditoMov).toString());


     //SALDO FINAL
         //-----------  diferen�a entre somas
         dblSaldoFinal = dblSomaDebitoIni -  dblSomaCreditoIni + dblSomaDebitoMov - dblSomaCreditoMov;
         jtxfSaldoFinal.setText(new Double(dblSaldoFinal).toString());

         //------------ preencher Jtable
         strConsultaSQL = "Select * from lancamentos where  (debitoreduzido = " + strCampo1 + " or creditoreduzido = " + strCampo1  + ") and datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";
         retrieveData(); 
         //---------------------------------------
         //strConsultaSQL = "";

         jtxfCampoDois.setText(strCampo2); 
         jtxfCampoTres.setText(strCampo3);
         
*/
      }
    };
    SwingUtilities.invokeLater(updater);
  }



  //===================================================

  void jbtnPesquisaComplementoHistorico_actionPerformed(ActionEvent e) 
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
/*
  //jtxfSaldoInicial
  //jtxfDebitos
  //jtxfCreditos
  //jtxfSaldoFinal

  //jtxfCampoUm
  //jtxfCampoDois
  //jtxfCampoTres


         int    intErro        = 0;

         String strCampo1      = "";
         String strCampo2      = "";
         String strCampo3      = "";

         jtxfSaldoInicial.setText("");
         jtxfDebitos.setText("");
         jtxfCreditos.setText("");
         jtxfSaldoFinal.setText("");

         jtxfCampoTres.setText("");
         jtxfCampoDois.setText("");

         ULancamentos lancamentos = new ULancamentos(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();

         //------------ Saldo Inicial somar debitos
         strCampo1 = jtxfCampoUm.getText();
         strCampo1 = strCampo1.trim();

         if(strCampo1.equals("") == true)
         {  
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Pesquisa em Complemento: Digite algo no Campo 1", "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }


         //------------ preencher Jtable
         //Select * from lancamentos where upper(complemento) like upper('%AuTo%')
         strConsultaSQL = "Select * from lancamentos where upper(complemento) like upper('%" + strCampo1 + "%')";    
         retrieveData(); 
         //---------------------------------------
         //strConsultaSQL = "";
*/         

      }
    };
    SwingUtilities.invokeLater(updater);
  }



  //====================================================

//............................................

  //Overridden so we can exit when window is closed
  protected void processWindowEvent(WindowEvent e) 
  {
    super.processWindowEvent(e);
    if (e.getID() == WindowEvent.WINDOW_CLOSING) 
    {
      System.exit(0);
    }
  }


  //............................................

  public void retrieveData()
  {
     Runnable updater = new Runnable()
     {
       public void run()
       {

         if(strConsultaSQL.equals("") == true)
         {   
           strConsultaSQL = "SELECT * from lancamentos";
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           //m_data.retrieveDataLTD(strConsultaSQL, conn);
           m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));

       }

     };
  
     SwingUtilities.invokeLater(updater);

   }
   //------------------------------------------------

  //-------------------- Main -----------------------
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
          ConsultarLancamentosGui d = new ConsultarLancamentosGui(f, "Consultar Lancamentos",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................


    //ConsultarLancamentosGui frame = new ConsultarLancamentosGui(); //linha);
    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //frame.setVisible(true);
  }
  //--------------------------------------
  //==================================================================

  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 
       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if(aComponent.equals(jtxfCampoUm))
         {
           return jtxfCampoDois;
         }
         else if (aComponent.equals(jtxfCampoDois)) 
         { 
           return jtxfCampoTres; 
         } 
         else if (aComponent.equals(jtxfCampoTres)) 
         { 
           return ConsultarLancamentosGui.this;  
         } 
         else if (aComponent.equals(jtxfSaldoInicial)                 ||
                  aComponent.equals(jtxfDebitos)                      ||
                  aComponent.equals(jtxfCreditos)                     ||
                  aComponent.equals(jtxfSaldoFinal)                   ||
                  aComponent.equals(jtaTextoSQL)                      ||
                  aComponent.equals(jbtnAnterior)                     ||
                  aComponent.equals(jbtnSeguinte)                     ||
                  aComponent.equals(jbtnInicio)                       ||
                  aComponent.equals(jbtnFim)                          ||
                  aComponent.equals(jbtnSaldoDeUmaConta)              ||
                  aComponent.equals(jbtnExecutarSQL)                  ||
                  aComponent.equals(jbtnVoltar)                       ||
                  aComponent.equals(jbtnSaldoDeUmPeriodo)             ||
                  aComponent.equals(jbtnSaldoDeUmaData)               ||
                  aComponent.equals(jbtnSomatorioDeLancamentos)       ||
                  aComponent.equals(jbtnSomaDeLancamentosMultiplos)   ||
                  aComponent.equals(jbtnPesquisaComplementoHistorico) )
         {
            return ConsultarLancamentosGui.this;
         } 

         return ConsultarLancamentosGui.this; //jtxfCodRedDebito;
     } 

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
//  /jtaTextoSQL         ->ConsultarLancamentosGui.this

//  .jtxfCampoUm         ->jtxfCampoDois
//  .jtxfCampoDois       ->jtxfCampoTres
//  .jtxfCampoTres       ->ConsultarLancamentosGui.this
//  /jtxfSaldoInicial    ->ConsultarLancamentosGui.this    
//  /jtxfDebitos         ->ConsultarLancamentosGui.this
//  /jtxfCreditos        ->ConsultarLancamentosGui.this
//  /jtxfSaldoFinal      ->ConsultarLancamentosGui.this

//  .jbtnAnterior                    Page Down
//  .jbtnSeguinte                    Page Up
//  .jbtnInicio                      Home
//  .jbtnFim                         End
//  .jbtnSaldoDeUmaConta              F2
//  .jbtnVoltar                       F4 
//  .jbtnSaldoDeUmPeriodo             F5
//  .jbtnSaldoDeUmaData               F6

//  .jbtnSomatorioDeLancamentos       Alt+L
//  .jbtnSomaDeLancamentosMultiplos   Alt+M
//  .jbtnPesquisaComplementoHistorico Alt+C
//  .jbtnExecutarSQL                  Alt+S

         if(aComponent.equals(jtxfCampoUm))
         {
           return ConsultarLancamentosGui.this;  
         }
         else if (aComponent.equals(jtxfCampoDois)) 
         { 
           return jtxfCampoUm; 
         } 
         else if (aComponent.equals(jtxfCampoTres)) 
         { 
           return jtxfCampoDois; 
         } 
         else if (aComponent.equals(jtxfSaldoInicial)                 ||
                  aComponent.equals(jtxfDebitos)                      ||
                  aComponent.equals(jtxfCreditos)                     ||
                  aComponent.equals(jtxfSaldoFinal)                   ||
                  aComponent.equals(jtaTextoSQL)                      ||
                  aComponent.equals(jbtnAnterior)                     ||
                  aComponent.equals(jbtnSeguinte)                     ||
                  aComponent.equals(jbtnInicio)                       ||
                  aComponent.equals(jbtnFim)                          ||
                  aComponent.equals(jbtnSaldoDeUmaConta)              ||
                  aComponent.equals(jbtnExecutarSQL)                  ||
                  aComponent.equals(jbtnVoltar)                       ||
                  aComponent.equals(jbtnSaldoDeUmPeriodo)             ||
                  aComponent.equals(jbtnSaldoDeUmaData)               ||
                  aComponent.equals(jbtnSaldoDeUmaData)               ||
                  aComponent.equals(jbtnSomatorioDeLancamentos)       ||
                  aComponent.equals(jbtnSomaDeLancamentosMultiplos)   ||
                  aComponent.equals(jbtnPesquisaComplementoHistorico) )
         {
            return ConsultarLancamentosGui.this;
         } 

         return ConsultarLancamentosGui.this; //jtxfCodRedDebito;
     }
     public Component getDefaultComponent(Container focusCycleRoot) 
     {
        return ConsultarLancamentosGui.this;
     } 
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return jtxfCampoTres;
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
       return jtxfCampoUm; 
     }

   }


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

//  .jbtnAnterior                    Page Down
//  .jbtnSeguinte                    Page Up
//  .jbtnInicio                      Home
//  .jbtnFim                         End
//  ..jbtnSaldoDeUmaConta              F2
//  ..jbtnExecutarSQL                  F3
//  ..jbtnVoltar                       F4 
//  ..jbtnSaldoDeUmPeriodo             F5
//  .jbtnSaldoDeUmaData               F6



  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if(       keyCode == KeyEvent.VK_F2)      {saldoDeUmaConta()  ; }   
      //else if(keyCode == KeyEvent.VK_F3)       {executarSQL()      ; }
      else if(keyCode == KeyEvent.VK_F4)        {voltar()           ; }
      //else if( keyCode == KeyEvent.VK_F5)       {saldoDeUmPeriodo() ; }
      else if(keyCode == KeyEvent.VK_F12)       {jtxfCampoUm.requestFocus();}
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
       //JOptionPane.showMessageDialog(null,"Algo est� sendo preenchido " );
    }

  } //Fim class KeyHandler

  //-------------------------------------------------------------------
  public void fim()
  {
            intPosicao = m_data.getRowCount() - 1;
            m_data.getPosicaoAt(intPosicao);
            //JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            m_table.changeSelection(intPosicao , 0, false, false);
  }
  //-------------------------------------------------------------------
  public void inicio()
  {
            intPosicao = 0;
            m_data.getPosicaoAt(intPosicao);
            //JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            m_table.changeSelection(intPosicao , 0, false, false);
  }
  //-------------------------------------------------------------------
  public void anterior()
  {
            intPosicao = intPosicao - 1;
            if(intPosicao < 0) {intPosicao = 0;}
            m_data.getPosicaoAt(intPosicao);
            //JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            m_table.changeSelection(intPosicao , 0, false, false);
  }
  //-------------------------------------------------------------------
  public void seguinte()
  {
             intPosicao = intPosicao + 1;
             if(intPosicao >= m_data.getRowCount() ) {intPosicao = m_data.getRowCount() - 1;}
             m_data.getPosicaoAt(intPosicao);
             //JButton button = (JButton)evt.getSource();
             int index = intPosicao; 
             m_table.changeSelection(intPosicao , // int�rowIndex, 
                                   0,             // int�columnIndex,
                                   false,         // boolean�toggle,
                                   false);        // boolean�extend)
  }
  //-------------------------------------------------------------------
  public void voltar()
  {
        dispose();  //System.exit(0);
  }
  //-------------------------------------------------------------------
  //  jbtnSaldoDeUmaConta              F2
  public void saldoDeUmaConta()
  {

         int    intErro        = 0;
         double dblSomaDebitoIni  = 0;
         double dblSomaCreditoIni = 0;
         double dblSomaDebitoMov  = 0;
         double dblSomaCreditoMov = 0;
         double dblSaldoFinal     = 0;

         String strCampo1      = "";
         String strCampo2      = "";
         String strCampo3      = "";

         jtxfSaldoInicial.setText("");
         jtxfDebitos.setText("");
         jtxfCreditos.setText("");
         jtxfSaldoFinal.setText("");

         //jtxfCampoUm.setText("");
         //jtxfCampoDois.setText("");
         //jtxfCampoTres.setText("");

         ULancamentos lancamentos = new ULancamentos(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();

     //===========================================================  
        String strContaAConsultar = "";
        strContaAConsultar = jtxfCampoUm.getText(); //jtxfCampoUm.getText();
        strContaAConsultar = strContaAConsultar.trim();

        intErro    = 0;
        String strMascara = ""; 

        //UCalamGeral  calamgeral    = new UCalamGeral();        
        UPlanoContas planodecontas = new UPlanoContas();
        UParamVar    paramvar      = new UParamVar();

        if(strContaAConsultar.trim().equals(""))
        {
           JOptionPane.showMessageDialog(null, "Digite o C�digo Reduzido ou Cont�bil \nda Conta a Consultar\n(de 1 a 9 s� Codigo Reduzido)" , "Error", JOptionPane.ERROR_MESSAGE);          
           return;
        }        
        if(calamgeral.verSeSoTemNumeroOuPonto(strContaAConsultar.trim()) == true) 
        {
        }
        else
        {
           JOptionPane.showMessageDialog(null, "O C�digo da Conta a Consultar s�\n pode ter digitos de 0 a 9 e o ponto" , "Error", JOptionPane.ERROR_MESSAGE);          
           return;
        }        

        if(calamgeral.verSeStringSoTemNumeros(strContaAConsultar) == false)
        {
           //JOptionPane.showMessageDialog(ConsultarContasGui.this, "Digite o C�digo Reduzido da Conta a consultar", "Erro", JOptionPane.ERROR_MESSAGE);           
           //return;

           strMascara = paramvar.obterMascara(conn);
           intErro = paramvar.batimentoContraMascara(strContaAConsultar, strMascara);
           if(intErro > 0)
           {
              JOptionPane.showMessageDialog(null, calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);          
              return;
           }

           intErro = planodecontas.verificarSeContaEAnalitica(conn, strContaAConsultar);
           if(intErro < 1)
           {
              int intErro2 = intErro * -1;
              if(intErro2 > 0)
              {
                JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
                return;
              }  
              else
              {
                JOptionPane.showMessageDialog(null, "Ein ganz komischer Fehler " + intErro , "Error", JOptionPane.ERROR_MESSAGE);          
                return;
              }
           }
           else
           {
             strContaAConsultar = String.valueOf(intErro);
             jtxfCampoUm.setText(strContaAConsultar);
           }  
           //JOptionPane.showMessageDialog(ConsultarContasGui.this, strContaAConsultar, "Erro", JOptionPane.ERROR_MESSAGE);           
           //return;
        }
        //------------- Ver se Codigo Reduzido existe -----------
        //public int    verificarSeCodigoReduzidoExiste(Connection con, int intCodigoReduzido)
        intErro = calamgeral.conferirNumeroInteiro(strContaAConsultar.trim());        
        if(intErro > 0)
        {
           JOptionPane.showMessageDialog(null, "Codigo Reduzido da Conta - " + calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);          
           return;
        }
        int intContaAconsultar = 0;
        intContaAconsultar = Integer.parseInt(strContaAConsultar.trim());
        intErro = planodecontas.verificarSeCodigoReduzidoExiste(conn, intContaAconsultar);
        if(intErro > 0)
        {
           JOptionPane.showMessageDialog(null, "Codigo Reduzido da Conta - " + calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);          
           return;
        }
     //===========================================================

     //SALDO INICIAL
         //------------ Saldo Inicial somar debitos
         strCampo1 = jtxfCampoUm.getText();
         strCampo1 = strCampo1.trim();
         
         //if(calamgeral.verSeStringSoTemNumeros(strCampo1) == false)
         //{
         //  JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Campo 1: Digite um n�mero", "Erro", JOptionPane.ERROR_MESSAGE);           
         //  return;
         //}
     //===========================================================  
        strContaAConsultar = "";
        strContaAConsultar = jtxfCampoUm.getText();
        strContaAConsultar = strContaAConsultar.trim();

        if(calamgeral.verSeSoTemNumeroOuPonto(strCampo1.trim()) == true) 
        {
        }
        else
        {
           JOptionPane.showMessageDialog(null, "O C�digo da Conta a Consultar s�\n pode ter digitos de 0 a 9 e o ponto" , "Error", JOptionPane.ERROR_MESSAGE);          
           return;
        }        

        if(calamgeral.verSeStringSoTemNumeros(strCampo1) == false)
        {
           //JOptionPane.showMessageDialog(ConsultarContasGui.this, "Digite o C�digo Reduzido da Conta a consultar", "Erro", JOptionPane.ERROR_MESSAGE);           
           //return;

           strMascara = paramvar.obterMascara(conn);
           intErro = paramvar.batimentoContraMascara(strCampo1, strMascara);
           if(intErro > 0)
           {
              JOptionPane.showMessageDialog(null, calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);          
              return;
           }

           intErro = planodecontas.verificarSeContaEAnalitica(conn, strCampo1);
           if(intErro < 1)
           {
              int intErro2 = intErro * -1;
              if(intErro2 > 0)
              {
                JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
                return;
              }  
              else
              {
                JOptionPane.showMessageDialog(null, "Ein ganz komischer Fehler " + intErro , "Error", JOptionPane.ERROR_MESSAGE);          
                return;
              }
           }
           else
           {
             strContaAConsultar = String.valueOf(intErro);
             jtxfCampoUm.setText(strCampo1);
           }  
           //JOptionPane.showMessageDialog(ConsultarContasGui.this, strContaAConsultar, "Erro", JOptionPane.ERROR_MESSAGE);           
           //return;
        }
        //------------- Ver se Codigo Reduzido existe -----------
        intErro = calamgeral.conferirNumeroInteiro(strCampo1.trim());        
        if(intErro > 0)
        {
           JOptionPane.showMessageDialog(null, "Codigo Reduzido da Conta - " + calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);          
           return;
        }

        intContaAconsultar = 0;
        intContaAconsultar = Integer.parseInt(strCampo1.trim());
        intErro = planodecontas.verificarSeCodigoReduzidoExiste(conn, intContaAconsultar);
        if(intErro > 0)
        {
           JOptionPane.showMessageDialog(null, "Codigo Reduzido da Conta - " + calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);          
           return;
        }


     //===========================================================



         strCampo2 = jtxfCampoDois.getText();
         strCampo2 = strCampo2.trim();
         
         strCampo3 = jtxfCampoTres.getText();
         strCampo3 = strCampo3.trim();
        
  //Data converter para dd.mm.aaaa

         strCampo2 = calamgeral.ajeitarData(strCampo2);
         intErro   = calamgeral.conferirFormatoDeData(strCampo2);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Campo 2: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strCampo3 = calamgeral.ajeitarData(strCampo3);
         intErro   = calamgeral.conferirFormatoDeData(strCampo3);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Campo 3: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         intErro = calamgeral.verificarSeDataEmOrdemCrescente(strCampo2,strCampo3);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Datas invertidas: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

     //SALDO INICIAL
         strConsultaSQL      = "Select sum(valordebito) from lancamentos where (debitoreduzido = " + strCampo1 + ") and datalancam < '" +  strCampo2 + "'";  
         dblSomaDebitoIni    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         //jtxfDebitos.setText(new Double(dblSomaDebito).toString());

         NumberFormat nf = NumberFormat.getInstance();
         //------------ Saldo Inicial somar creditos
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where  ( creditoreduzido = " + strCampo1  + ") and datalancam < '" +  strCampo2 + "'";  
         dblSomaCreditoIni   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfSaldoInicial.setText(nf.format(dblSomaDebitoIni - dblSomaCreditoIni)); //new Double(dblSomaDebitoIni - dblSomaCreditoIni).toString());

     //MOVIMENTO DO PERIODO
         strConsultaSQL      = "Select sum(valordebito) from lancamentos where  (debitoreduzido = " + strCampo1 + ") and datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";  
         dblSomaDebitoMov    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfDebitos.setText(nf.format(dblSomaDebitoMov)); //new Double(dblSomaDebitoMov).toString());

         //------------ Saldo Inicial somar creditos
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where  (creditoreduzido = " + strCampo1  + ") and datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";    
         dblSomaCreditoMov   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfCreditos.setText(nf.format(dblSomaCreditoMov)); //new Double(dblSomaCreditoMov).toString());

     //SALDO FINAL
         //-----------  diferen�a entre somas
         dblSaldoFinal = dblSomaDebitoIni -  dblSomaCreditoIni + dblSomaDebitoMov - dblSomaCreditoMov;
         jtxfSaldoFinal.setText(nf.format(dblSaldoFinal)); //new Double(dblSaldoFinal).toString());

         //------------ preencher Jtable
         strConsultaSQL = "Select * from lancamentos where  (debitoreduzido = " + strCampo1 + " or creditoreduzido = " + strCampo1  + ") and datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";
         retrieveData(); 
         //---------------------------------------
         //strConsultaSQL = "";

         jtxfCampoDois.setText(strCampo2); 
         jtxfCampoTres.setText(strCampo3);

  }
  //-------------------------------------------------------------------
  //  jbtnExecutarSQL                  F3
/*
  public void executarSQL()
  {

        int intLen = 0;
        String strTextoSQL = "";
        strTextoSQL = jtaTextoSQL.getText();     
        strTextoSQL = strTextoSQL.trim();   
        intLen = strTextoSQL.length();
        String strOtherString = "";
        strOtherString = "SUM"; 

        UCalamGeral calamgeral = new UCalamGeral(); 

        if(strTextoSQL.equals("") == true)
        {  
         JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Digite a Consulta SQL no campo pr�prio", "Erro", JOptionPane.ERROR_MESSAGE);           
          return;
        }
        //..................................... select sum(
        if(calamgeral.verSeContemSubstring(strTextoSQL, strOtherString) == true)
        {
          JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "O operador " + strOtherString + " n�o � permitido", "Erro", JOptionPane.ERROR_MESSAGE);           
          return;
        }
        //..................................... select count(
        strOtherString = "COUNT";
        if(calamgeral.verSeContemSubstring(strTextoSQL, strOtherString) == true)
        {
          JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "O operador " + strOtherString + " n�o � permitido", "Erro", JOptionPane.ERROR_MESSAGE);           
          return;
        }

        //.....................................
        strConsultaSQL = strTextoSQL;
        //m_table.setModel(null); // d� erro
        retrieveData(); 
  }
*/
  //-------------------------------------------------------------------
/*
  //  jbtnSaldoDeUmPeriodo             F5
  public void saldoDeUmPeriodo()
  {

  }
*/
  //-------------------------------------------------------------------
  //  btnSaldoDeUmaData               F6
/*
  public void saldoDeUmaData()
  {

  }
  //-------------------------------------------------------------------
*/
  //====================== Alt + Tecla ==============
  //  jbtnExecutarSQL                  Alt+S
  public class ExecutarSQL extends AbstractAction  
  {
    public ExecutarSQL() 
    {
      putValue(NAME, "Executar SQL");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_S));
    }
    public void actionPerformed(ActionEvent ae) 
    {
        int intLen = 0;
        String strTextoSQL = "";
        strTextoSQL = jtaTextoSQL.getText();     
        strTextoSQL = strTextoSQL.trim();   
        intLen = strTextoSQL.length();
        String strOtherString = "";
        strOtherString = "SUM"; 

        UCalamGeral calamgeral = new UCalamGeral(); 

        if(strTextoSQL.equals("") == true)
        {  
         JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Digite a Consulta SQL no campo pr�prio", "Erro", JOptionPane.ERROR_MESSAGE);           
          return;
        }
        //..................................... select sum(
        if(calamgeral.verSeContemSubstring(strTextoSQL, strOtherString) == true)
        {
          JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "O operador " + strOtherString + " n�o � permitido", "Erro", JOptionPane.ERROR_MESSAGE);           
          return;
        }
        //..................................... select count(
        strOtherString = "COUNT";
        if(calamgeral.verSeContemSubstring(strTextoSQL, strOtherString) == true)
        {
          JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "O operador " + strOtherString + " n�o � permitido", "Erro", JOptionPane.ERROR_MESSAGE);           
          return;
        }

        //.....................................
        strConsultaSQL = strTextoSQL;
        retrieveData(); 

        jtxfCampoUm.setText("");
        jtxfCampoDois.setText("");
        jtxfCampoTres.setText("");
        jtxfSaldoInicial.setText("");
        jtxfDebitos.setText("");
        jtxfCreditos.setText("");
        jtxfSaldoFinal.setText("");
    }
  }
  //------------------------------------------------
  //  jbtnSomatorioDeLancamentos       Alt+L
  public class SomatorioDeLancamentos extends AbstractAction            
  {
    public SomatorioDeLancamentos() 
    {
      putValue(NAME, "Somat�rio de Lan�amentos");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_L));
    }
    public void actionPerformed(ActionEvent ae) 
    {
         int    intErro        = 0;
         double dblSomaDebitoIni  = 0;
         double dblSomaCreditoIni = 0;
         double dblSomaDebitoMov  = 0;
         double dblSomaCreditoMov = 0;
         double dblSaldoFinal     = 0;

         String strCampo1      = "";
         String strCampo2      = "";
         String strCampo3      = "";

         jtxfSaldoInicial.setText("");
         jtxfDebitos.setText("");
         jtxfCreditos.setText("");
         jtxfSaldoFinal.setText("");

         jtxfCampoTres.setText("");

         ULancamentos lancamentos = new ULancamentos(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();

     //SALDO INICIAL
         //------------ Saldo Inicial somar debitos
         strCampo1 = jtxfCampoUm.getText();
         strCampo1 = strCampo1.trim();

         if(strCampo1.equals("") == true)
         {  
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Soma de Lan�amentos: Digite o C�digo Reduzido no Campo 1", "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strCampo2 = jtxfCampoDois.getText();
         strCampo2 = strCampo2.trim();

         if(strCampo2.equals("") == true)
         {  
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Soma de Lan�amentos: Digite o C�digo Reduzido no Campo 2", "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }


         intErro  = calamgeral.conferirNumeroInteiro(strCampo1);      
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Campo 1: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         intErro  = calamgeral.conferirNumeroInteiro(strCampo2);      
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Campo 2: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strConsultaSQL      = "Select sum(valordebito) from lancamentos where clave < " +  strCampo1;  
         dblSomaDebitoIni    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         //jtxfDebitos.setText(new Double(dblSomaDebito).toString());

         NumberFormat nf = NumberFormat.getInstance();
         //------------ Saldo Inicial somar creditos
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where clave < " +  strCampo1;  
         dblSomaCreditoIni   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfSaldoInicial.setText(nf.format(dblSomaDebitoIni - dblSomaCreditoIni)); //new Double(dblSomaDebitoIni - dblSomaCreditoIni).toString());

     //MOVIMENTO DO PERIODO
         strConsultaSQL      = "Select sum(valordebito) from lancamentos where clave >= " +  strCampo1 + " and clave <= " +  strCampo2;  
         dblSomaDebitoMov    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfDebitos.setText(nf.format(dblSomaDebitoMov)); //new Double(dblSomaDebitoMov).toString());

         //------------ Saldo Inicial somar creditos
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where clave >= " +  strCampo1 + " and clave <= " +  strCampo2;    
         dblSomaCreditoMov   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfCreditos.setText(nf.format(dblSomaCreditoMov)); //new Double(dblSomaCreditoMov).toString());


     //SALDO FINAL
         //-----------  diferen�a entre somas
         dblSaldoFinal = dblSomaDebitoIni -  dblSomaCreditoIni + dblSomaDebitoMov - dblSomaCreditoMov;
         jtxfSaldoFinal.setText(nf.format(dblSaldoFinal)); //new Double(dblSaldoFinal).toString());

         //------------ preencher Jtable
         strConsultaSQL = "Select * from lancamentos where clave >= " +  strCampo1 + " and clave <= " +  strCampo2;    
         retrieveData(); 
         //---------------------------------------
         //strConsultaSQL = "";

    }
  }
  //-------------------------------------------------
  //  jbtnSomaDeLancamentosMultiplos   Alt+M
  public class SomaDeLancamentosMultiplos extends AbstractAction 
  {
    public SomaDeLancamentosMultiplos() 
    {
      putValue(NAME, "Soma de Lan�am. M�ltiplos");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_M));
    }
    public void actionPerformed(ActionEvent ae) 
    {
         int    intErro        = 0;
         double dblSomaDebito  = 0;
         double dblSomaCredito = 0;
         String strCampo       = "";

         jtxfSaldoInicial.setText("");
         jtxfDebitos.setText("");
         jtxfCreditos.setText("");
         jtxfSaldoFinal.setText("");

         jtxfCampoDois.setText("");
         jtxfCampoTres.setText("");


         ULancamentos lancamentos = new ULancamentos(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();

         //------------ somar debitos
         strCampo = jtxfCampoUm.getText();
         strCampo = strCampo.trim();

         if(strCampo.equals("") == true)
         {  
          JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Lan�amento M�ltiplo: Digite o C�digo Reduzido no Campo 1", "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }
      

         intErro  = calamgeral.conferirNumeroInteiro(strCampo);      
         if(intErro > 0)
         {
           jtxfSaldoInicial.setText("");
           jtxfDebitos.setText("");
           jtxfCreditos.setText("");
           jtxfSaldoFinal.setText("");
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Lan�amento M�ltiplo: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }
         NumberFormat nf = NumberFormat.getInstance();

         strConsultaSQL = "Select sum(valordebito) from lancamentos where naoprimeiraformula = " +  strCampo;  
         dblSomaDebito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfDebitos.setText(nf.format(dblSomaDebito)); //new Double(dblSomaDebito).toString());

         //------------ somar creditos
         strConsultaSQL = "Select sum(valorcredito) from lancamentos where naoprimeiraformula = " +  strCampo;  
         dblSomaCredito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfCreditos.setText(nf.format(dblSomaCredito)); //new Double(dblSomaCredito).toString());
         //-----------  diferen�a entre somas
         jtxfSaldoFinal.setText(nf.format(dblSomaDebito - dblSomaCredito)); //new Double(dblSomaDebito - dblSomaCredito).toString());

         //------------ preencher Jtable
         strConsultaSQL = "Select * from lancamentos where naoprimeiraformula = " +  strCampo;
         retrieveData(); 
         //---------------------------------------
         //strConsultaSQL = "";
    }
  }
  //-------------------------------------------
  //  jbtnPesquisaComplementoHistorico Alt+C
  public class PesquisaComplementoHistorico extends AbstractAction 
  {
    public PesquisaComplementoHistorico() 
    {
      putValue(NAME, "Complemento de Hist�rico");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_C));
    }
    public void actionPerformed(ActionEvent ae) 
    {
       String strCampo1 = jtxfCampoUm.getText();
       strCampo1 = strCampo1.trim();
       if(strCampo1.equals("") == true)
       {  
         JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Digite  no Campo 1 a Palavra que pretende \npesquisar no Complemento do Hist�rico", "Erro", JOptionPane.ERROR_MESSAGE);           
         return;
       } 
       strConsultaSQL = "Select * from lancamentos where UPPER(complemento) like UPPER('%" + strCampo1 + "%')";
       //retrieveDataPCLTD( String strConsultaSQL, Connection con)
       retrieveData();
       //jtxfCampoUm.setText("");
       jtxfCampoDois.setText("");
       jtxfCampoTres.setText("");
       jtxfSaldoInicial.setText("");
       jtxfDebitos.setText("");
       jtxfCreditos.setText("");
       jtxfSaldoFinal.setText("");
    }
  }
  //-------------------------------------------
  // Alt+D
  public class SaldoDeUmaData extends AbstractAction
  {
    public SaldoDeUmaData() 
    {
      putValue(NAME, "Saldo de uma Data");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_D));
    }
    public void actionPerformed(ActionEvent ae) 
    {

/*
  jtxfSaldoInicial
  jtxfDebitos
  jtxfCreditos
  jtxfSaldoFinal

  jtxfCampoUm
  jtxfCampoDois
  jtxfCampoTres

select * from lancamentos where datalancam >= '24.07.2000' and datalancam <= '31.07.2004'
select * from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'
select sum(valordebito) as debito from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'

   saldo inicial:
   select sum(valordebito)  from lancamentos where datalancam < '24.07.2000'
   select sum(valorcredito) from lancamentos where datalancam < '24.07.2000'

   movimento
   select sum(valordebito)  as debito from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'
   select sum(valorcredito) as debito from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'

*/
         int    intErro        = 0;
         double dblSomaDebitoIni  = 0;
         double dblSomaCreditoIni = 0;
         double dblSomaDebitoMov  = 0;
         double dblSomaCreditoMov = 0;
         double dblSaldoFinal     = 0;

         String strCampo1      = "";
         String strCampo2      = "";
         String strCampo3      = "";

         jtxfSaldoInicial.setText("");
         jtxfDebitos.setText("");
         jtxfCreditos.setText("");
         jtxfSaldoFinal.setText("");

         jtxfCampoUm.setText("");
         //jtxfCampoDois.setText("");
         //jtxfCampoTres.setText("");

         ULancamentos lancamentos = new ULancamentos(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();

     //SALDO INICIAL
         //------------ Saldo Inicial somar debitos
         //strCampo1 = jtxfCampoUm.getText();
         //strCampo1 = strCampo1.trim();

         strCampo2 = jtxfCampoDois.getText();
         strCampo2 = strCampo2.trim();
         
         jtxfCampoTres.setText(strCampo2);
         strCampo3 = jtxfCampoTres.getText();
         strCampo3 = strCampo3.trim();
        
  //Data converter para dd.mm.aaaa

         strCampo2 = calamgeral.ajeitarData(strCampo2);
         intErro   = calamgeral.conferirFormatoDeData(strCampo2);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "*** Campo 2: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strCampo3 = calamgeral.ajeitarData(strCampo3);
         intErro   = calamgeral.conferirFormatoDeData(strCampo3);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Campo 3: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strConsultaSQL      = "Select sum(valordebito) from lancamentos where datalancam < '" +  strCampo2 + "'";  
         dblSomaDebitoIni    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         //jtxfDebitos.setText(new Double(dblSomaDebito).toString());

         NumberFormat nf = NumberFormat.getInstance();

         //------------ Saldo Inicial somar creditos
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where datalancam < '" +  strCampo2 + "'";  
         dblSomaCreditoIni   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfSaldoInicial.setText(nf.format(dblSomaDebitoIni - dblSomaCreditoIni)); //new Double(dblSomaDebitoIni - dblSomaCreditoIni).toString());

     //MOVIMENTO DO PERIODO
         strConsultaSQL      = "Select sum(valordebito) from lancamentos where datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";  
         dblSomaDebitoMov    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfDebitos.setText(nf.format(dblSomaDebitoMov)); //new Double(dblSomaDebitoMov).toString());

         //------------ Saldo Inicial somar creditos
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";    
         dblSomaCreditoMov   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfCreditos.setText(nf.format(dblSomaCreditoMov)); //new Double(dblSomaCreditoMov).toString());


     //SALDO FINAL
         //-----------  diferen�a entre somas
         dblSaldoFinal = dblSomaDebitoIni -  dblSomaCreditoIni + dblSomaDebitoMov - dblSomaCreditoMov;
         jtxfSaldoFinal.setText(nf.format(dblSaldoFinal)); //new Double(dblSaldoFinal).toString());

         //------------ preencher Jtable
         strConsultaSQL = "Select * from lancamentos where datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";
         retrieveData(); 
         //---------------------------------------
         //strConsultaSQL = "";

         jtxfCampoDois.setText(strCampo2); 
         jtxfCampoTres.setText(strCampo3);
         

    }     

  } //Fim class SaldoDeUmaData()
  //-------------------------------------------
  // Alt+P
  public class SaldoDeUmPeriodo extends AbstractAction
  {
    public SaldoDeUmPeriodo() 
    {
      putValue(NAME, "Saldo de um Per�odo");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_P));
    }
    public void actionPerformed(ActionEvent ae) 
    {
/*
  jtxfSaldoInicial
  jtxfDebitos
  jtxfCreditos
  jtxfSaldoFinal

  jtxfCampoUm
  jtxfCampoDois
  jtxfCampoTres

select * from lancamentos where datalancam >= '24.07.2000' and datalancam <= '31.07.2004'
select * from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'
select sum(valordebito) as debito from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'

   saldo inicial:
   select sum(valordebito)  from lancamentos where datalancam < '24.07.2000'
   select sum(valorcredito) from lancamentos where datalancam < '24.07.2000'

   movimento
   select sum(valordebito)  as debito from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'
   select sum(valorcredito) as debito from lancamentos where datalancam between  '24.07.2000' and  '31.07.2004'

*/
         int    intErro        = 0;
         double dblSomaDebitoIni  = 0;
         double dblSomaCreditoIni = 0;
         double dblSomaDebitoMov  = 0;
         double dblSomaCreditoMov = 0;
         double dblSaldoFinal     = 0;

         String strCampo1      = "";
         String strCampo2      = "";
         String strCampo3      = "";

         jtxfSaldoInicial.setText("");
         jtxfDebitos.setText("");
         jtxfCreditos.setText("");
         jtxfSaldoFinal.setText("");

         jtxfCampoUm.setText("");
         //jtxfCampoDois.setText("");
         //jtxfCampoTres.setText("");

         ULancamentos lancamentos = new ULancamentos(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();

     //SALDO INICIAL
         //------------ Saldo Inicial somar debitos
         //strCampo1 = jtxfCampoUm.getText();
         //strCampo1 = strCampo1.trim();

         strCampo2 = jtxfCampoDois.getText(); //data inicial
         strCampo2 = strCampo2.trim();
         
         strCampo3 = jtxfCampoTres.getText(); //data final
         strCampo3 = strCampo3.trim();

        
  //Data converter para dd.mm.aaaa

         strCampo2 = calamgeral.ajeitarData(strCampo2);
         intErro   = calamgeral.conferirFormatoDeData(strCampo2);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Campo 2: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strCampo3 = calamgeral.ajeitarData(strCampo3);
         intErro   = calamgeral.conferirFormatoDeData(strCampo3);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Campo 3: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         intErro = calamgeral.verificarSeDataEmOrdemCrescente(strCampo2,strCampo3);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Datas invertidas: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strConsultaSQL      = "Select sum(valordebito) from lancamentos where datalancam < '" +  strCampo2 + "'";  
         dblSomaDebitoIni    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         //jtxfDebitos.setText(new Double(dblSomaDebito).toString());

         NumberFormat nf = NumberFormat.getInstance();

         //------------ Saldo Inicial somar creditos
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where datalancam < '" +  strCampo2 + "'";  
         dblSomaCreditoIni   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfSaldoInicial.setText(nf.format(dblSomaDebitoIni - dblSomaCreditoIni)); //new Double(dblSomaDebitoIni - dblSomaCreditoIni).toString());

     //MOVIMENTO DO PERIODO
         strConsultaSQL      = "Select sum(valordebito) from lancamentos where datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";  
         dblSomaDebitoMov    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfDebitos.setText(nf.format(dblSomaDebitoMov)); //new Double(dblSomaDebitoMov).toString());

         //------------ Saldo Inicial somar creditos
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";    
         dblSomaCreditoMov   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfCreditos.setText(nf.format(dblSomaCreditoMov)); //new Double(dblSomaCreditoMov).toString());


     //SALDO FINAL
         //-----------  diferen�a entre somas
         dblSaldoFinal = dblSomaDebitoIni -  dblSomaCreditoIni + dblSomaDebitoMov - dblSomaCreditoMov;
         jtxfSaldoFinal.setText(nf.format(dblSaldoFinal)); //new Double(dblSaldoFinal).toString());

         //------------ preencher Jtable
         strConsultaSQL = "Select * from lancamentos where datalancam between  '" +  strCampo2 + "' and  '" +  strCampo3 + "'";
         retrieveData(); 
         //---------------------------------------
         //strConsultaSQL = "";

         jtxfCampoDois.setText(strCampo2); 
         jtxfCampoTres.setText(strCampo3);
    }
  }
  //========================================================
  // ConsultarPlanoDeContas  N
  public class ConsultarPlanoDeContas extends AbstractAction  
  {
    public ConsultarPlanoDeContas() 
    {
      putValue(NAME, "Plano de Contas");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_N));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //new MostrarPlanoDeContasGui(conn);
      new MostrarPlanoDeContasGui(ConsultarLancamentosGui.this, "Mostrar Plano de Contas", "Versao JDialog", conn);      
    }
  }
  //--------------------------------------------------------
  //ConsultarHistoricos   H
  public class ConsultarHistoricos extends AbstractAction  
  {
    public ConsultarHistoricos() 
    {
      putValue(NAME, "Historicos");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_H));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //new MostrarHistoricosGui(conn);
      new MostrarHistoricosGui(ConsultarLancamentosGui.this, "Mostrar Historicos", "Versao JDialog", conn);      
    }
  }
  //--------------------------------------------------------
  //SalvarConsulta       V
  public class SalvarConsulta extends AbstractAction  
  {
    FileOutputStream fout;

    public SalvarConsulta() 
    {
      putValue(NAME, "Salvar Consulta");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_V));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      int    intI                = 0; 
      String strArquivoGravacaoConsulta = "";
      String strConstulaExportar = "";
      int intCaractereExportar   = 0;
      //FileOutputStream fout;

      strConstulaExportar = jtaTextoSQL.getText();
      strConstulaExportar = strConstulaExportar.trim(); 

      if(strConstulaExportar.equals("") == true)
      {  
        JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "N�o exista Consulta SQL no campo pr�prio a salvar", "Erro", JOptionPane.ERROR_MESSAGE);           
         return;
      }
      //....................................................
/*
 *     JFileChooser chooser = new JFileChooser();
 *     ExampleFileFilter filter = new ExampleFileFilter(
 *                   new String{"gif", "jpg"}, "JPEG & GIF Images")
 *     chooser.addChoosableFileFilter(filter);
 *     chooser.showOpenDialog(this);

*/
      JFileChooser chooser = new JFileChooser();
      //salvarConsultaFileFilter filter = new ExampleFileFilter( new String{"sql"}, "Consulta SQL")


      //setFileFilter(FileFilter�filter)

      //int status = chooser.showOpenDialog(null); //f);
      int status = chooser.showSaveDialog(null); 
      if(status == JFileChooser.APPROVE_OPTION)
      {
         File choice = chooser.getSelectedFile();
         strArquivoGravacaoConsulta = chooser.getName(choice);
         strArquivoGravacaoConsulta = strArquivoGravacaoConsulta.trim();
         //JOptionPane.showMessageDialog(null,"You choose: \"" + strArquivoGravacaoConsulta + "\".", "Thanks", JOptionPane.INFORMATION_MESSAGE);
      }
      //....................................................

      //---------------------- Abrir arquivo de saida da consulta--------------------     
      try
      {
        fout = new FileOutputStream(strArquivoGravacaoConsulta); //"Historic.txt");
      }
      catch(FileNotFoundException e)
      {
        JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Erro ao abrir arquivo de saida do " + strArquivoGravacaoConsulta + ".sql", "Erro", JOptionPane.ERROR_MESSAGE);  
      }

      //----------- gravar os caracteres da consulta  ---------------------------
      try
      {
        for(int intK = 0; intK < strConstulaExportar.length(); intK++)
        {
          intCaractereExportar = strConstulaExportar.charAt(intK);
          fout.write(intCaractereExportar);
        }
      }         
      catch(IOException e)
      {
        System.out.println("Erro de Arquivo de Saida");
      }
      try
      {
        fout.close();
      }
      catch(Exception e)
      {
        System.out.println("erro ao fechar arquivo ");
      }




    }
  }
  //--------------------------------------------------------
  //RecuperarConsulta    U
  public class RecuperarConsulta extends AbstractAction  
  {
    public RecuperarConsulta() 
    {
      putValue(NAME, "Recuperar Consulta");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_U));
    }
    public void actionPerformed(ActionEvent ae) 
    {
       //....................................................
       JFileChooser chooser = new JFileChooser();
       int    status = chooser.showOpenDialog(null);
       int    intI = 0;
       String strConsultaSQL = "";
       String strArquivoGravacaoConsulta = "";

       //int status = chooser.showSaveDialog(null); 
       if(status == JFileChooser.APPROVE_OPTION)
       {
          File choice = chooser.getSelectedFile();
          //JOptionPane.showMessageDialog(null,"You choose: \"" + choice + "\".", "Thanks", JOptionPane.INFORMATION_MESSAGE);
          //---------------------------------------------
          strArquivoGravacaoConsulta = chooser.getName(choice);
          //------------------------------
          try 
          {
            //...........................................
            BufferedReader br = new BufferedReader(new FileReader(strArquivoGravacaoConsulta));
            String inputLine = "";

            while((inputLine = br.readLine()) != null)
            {
              strConsultaSQL = strConsultaSQL + inputLine;
            } 
            br.close();    
            //........................................... 
            jtaTextoSQL.setText(strConsultaSQL);

          }
          catch(FileNotFoundException e) 
          {
          }
          catch(IOException e) 
          {
          }
          //---------------------------------------------
       }
       //....................................................
    }
  }
  //--------------------------------------------------------
  //SalvarTabela         T
  public class SalvarTabela extends AbstractAction  
  {
    public SalvarTabela() 
    {
      putValue(NAME, "Salvar Tabela");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_T));
    }
    public void actionPerformed(ActionEvent ae) 
    {
       UCalamGeral calamgeral = new UCalamGeral();
       ULancamAux  lancamaux  = new ULancamAux();

       int intErro = 0;

         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           //.................................................
           intErro = lancamaux.esvaziarTabelaAuxiliar(); //conn);
           if(intErro > 0)
           {
             JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Esvaziar Tabela: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
             return;
           }
           //.................................................
           intErro = m_data.salvarPlanilhaEmLancamAux(conn);
           if(intErro > 0)
           {
             JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Salvar Tabela: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
             return;
           }

           //JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "intErro = " + intErro, "Error", JOptionPane.ERROR_MESSAGE);            

         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
    }
  }
  //--------------------------------------------------------
  //ReiniciarTabela      R
  public class ReiniciarTabela extends AbstractAction  
  {
    public ReiniciarTabela() 
    {
      putValue(NAME, "Reiniciar Tabela");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_R));
    }
    public void actionPerformed(ActionEvent ae) 
    {
       //String strCampo1 = jtxfCampoUm.getText();
       //strCampo1 = strCampo1.trim();
       //if(strCampo1.equals("") == true)
       //{  
       //  JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Digite  no Campo 1 a Palavra que pretende \npesquisar no Complemento do Hist�rico", "Erro", JOptionPane.ERROR_MESSAGE);           
       //  return;
       //} 
       strConsultaSQL = "Select * from lancamentos ";
       retrieveData();

       jtxfCampoUm.setText("");
       jtxfCampoDois.setText("");
       jtxfCampoTres.setText("");
       jtxfSaldoInicial.setText("");
       jtxfDebitos.setText("");
       jtxfCreditos.setText("");
       jtxfSaldoFinal.setText("");

       jtxfCampoUm.requestFocus();
    }
  }
  //--------------------------------------------------------
  //PlanilhaExterna      E
  public class PlanilhaExterna extends AbstractAction  
  {

    public PlanilhaExterna() 
    {
      putValue(NAME, "Planilha Externa");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_E));
    }
    public void actionPerformed(ActionEvent ae) 
    {
       String strArquivoConsultaPlanilha = "";
       //....................................................
       JFileChooser chooser = new JFileChooser();
       //int status = chooser.showOpenDialog(null); //f);
       int status = chooser.showSaveDialog(null); 
       if(status == JFileChooser.APPROVE_OPTION)
       {
          File choice = chooser.getSelectedFile();
          //JOptionPane.showMessageDialog(null,"You choose: \"" + choice + "\".", "Thanks", JOptionPane.INFORMATION_MESSAGE);
           
          strArquivoConsultaPlanilha = chooser.getName(choice);           

          setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
          try
          {
            m_data.exportarParaPlanilha(strArquivoConsultaPlanilha);
          }
          catch(Exception ex)
          {
            JOptionPane.showMessageDialog(ConsultarLancamentosGui.this, "Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
          }
          setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));



       }
       //....................................................
    }
  }
  //--------------------------------------------------------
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


} //Fim class ConsultarLancamentosGui
