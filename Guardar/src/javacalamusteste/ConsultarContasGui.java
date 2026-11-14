package javacalamusteste;

// ConsultarContasGui  Vers�o Dialog 23-01-2006 Dialog 

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

//------------------------------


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
 * @author not attributable    //jscrollpps
 * @version 1.0
 */

public class ConsultarContasGui extends JDialog //JFrame 
{

  protected JTable m_table;
  protected ConsultarContasTableData  m_data;
  protected JLabel m_title;

  JPanel contentPane;
  //Border border1;
  //TitledBorder titledBorder1;
  JButton jbtnPlanoDeContas = new JButton();
  JLabel jlblF2 = new JLabel();
  JLabel jlblClave = new JLabel();
  JLabel jlblData = new JLabel();
  JLabel jlblCNPF = new JLabel();
  JLabel jlblSaldoAcumulado = new JLabel();
  JTextField jtxfClave = new JTextField();
  JTextField jtxfData = new JTextField();
  JTextField jtxfSaldoAcumulado = new JTextField();
  JTextField jtxfCNPF = new JTextField();
  JLabel jlblDebito = new JLabel();
  JLabel jlblCredito = new JLabel();
  JLabel jlblHistorico = new JLabel();
  JTextField jtxfCodRedDebito = new JTextField();
  JTextField jtxfCodContabilDebito = new JTextField();
  JTextField jtxfNomeContaDebito = new JTextField();
  JTextField jtxfValorDebito = new JTextField();
  JTextField jtxfCodRedCredito = new JTextField();
  JTextField jtxfCodContabilCredito = new JTextField();
  JTextField jtxfNomeContaCredito = new JTextField();
  JTextField jtxfValorCredito = new JTextField();
  JTextField jtxfCodigoHistorico = new JTextField();
  JTextField jtxfTextoHistorico = new JTextField();
  JTextField jtxfComplementoHistorico = new JTextField();
  JPanel jPanel1 = new JPanel();
  Border border2;
  TitledBorder titledBorder2;
  JButton jbtnVoltar = new JButton();
  JLabel jlblSaldoInicial = new JLabel();
  JLabel jlblDebitos = new JLabel();
  JLabel jlblCreditos = new JLabel();
  JLabel jlblSaldoFinal = new JLabel();
  JTextField jtxfSaldoInicial = new JTextField();
  JTextField jtxfDebitos = new JTextField();
  JTextField jtxfCreditos = new JTextField();
  JTextField jtxfSaldoFinal = new JTextField();
  JPanel jPanel2 = new JPanel();
  Border border3;
  TitledBorder titledBorder3;
  JLabel jlblConta = new JLabel();
  JLabel jlblDataInicial = new JLabel();
  JLabel jlblDataFinal = new JLabel();
  JLabel jlblF5 = new JLabel();
  JLabel jlblF6 = new JLabel();
  JLabel jlblF7 = new JLabel();
  JLabel jlblF8 = new JLabel();
  JLabel jlblF9 = new JLabel();
  JTextField jtxfContaAconsultar = new JTextField();
  JTextField jtxfDataInicial = new JTextField();
  JTextField jtxfDataFinal = new JTextField();
  JButton jbtnAnterior = new JButton();
  JButton jbtnSeguinte = new JButton();
  JButton jbtnFim = new JButton();
  JButton jbtnInicio = new JButton();
  JButton jbtnConsultar = new JButton();
  JScrollPane jscrollpps = new JScrollPane();
  String strConsultaSQL = "";
  int intPosicao = 0;

  String strMensagem = "";
  Connection conn = null;

  static MyOwnFocusTraversalPolicy newPolicy; 

  //==================================================
  public ConsultarContasGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarConsultarContasGui(conn); 
  }
  //--------------------------------------------------
  public ConsultarContasGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     conn = con;
     strMensagem = message;
     executarConsultarContasGui(conn); 
  }
  //--------------------------------------------------
  public ConsultarContasGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     conn = con;
     strMensagem = message;
     executarConsultarContasGui(conn); 
  }
  //--------------------------------------------------
  public void executarConsultarContasGui(Connection con) 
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
       //.................................................
       Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
       Set newForwardKeys = new HashSet(forwardKeys);
       newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
       setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
       this.setFocusTraversalPolicy(newPolicy);
       //.................................................

      jbInit();
      focalizarContaAconsultar(); // n�o funciona -- porque?
      //if(conn == null)
      // {
      //   //...............................................................
      //   try 
      //   {
      //      ConectarFirebird fireBird  = new ConectarFirebird();
      //      conn = fireBird.abrirBD();
      //      if(conn == null)
      //      {
      //        System.out.println("1. ParametrosGui conn igual null");
      //      }
      //      else
      //      {
      //        System.out.println("2. ParametrosGui conn NOT igual null");
      //      }
      //   }
      //   catch(Exception ex) 
      //   {
      //     ex.printStackTrace();
      //   }
      // } 
      // else
      // {
      //   System.out.println("ParametrosGui conn conn diferente de null");
      // }  //fim if..else
    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  }

  //--------------------------------------------------------
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();

//    border1 = BorderFactory.createLineBorder(SystemColor.controlText,1);
//    titledBorder1 = new TitledBorder(border1," Par�metros para Consulta ");

    border2 = BorderFactory.createLineBorder(SystemColor.controlText,1);
//  titledBorder2 = new TitledBorder(border2, " Saldos e Movimentos Acumulados");
    titledBorder2 = new TitledBorder(border2, " Saldos e Movimentos Acumulados ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border3 = BorderFactory.createLineBorder(SystemColor.controlText,1);
//  titledBorder3 = new TitledBorder(BorderFactory.createLineBorder(Color.white,1)," Par�metros de Consulta ");
    titledBorder3 = new TitledBorder(border3, " Par�metros de Consulta ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    contentPane.setLayout(null);

    this.setSize(new Dimension(750 , 500)); //  729 , 500));
    this.setTitle("Consultar Contas - Vers�o Dialog 23-01-2006 Dialog");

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


    jbtnPlanoDeContas.setBounds(new Rectangle(602, 35, 103, 26));
    jbtnPlanoDeContas.setMargin(new Insets(2, 1, 2, 1));
    jbtnPlanoDeContas.setSelected(false);
    jbtnPlanoDeContas.setText("Plano de Contas");
    jbtnPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 11));
    //jbtnPlanoDeContas.setMargin(new Insets(2, 1, 2, 1));
    jbtnPlanoDeContas.setFocusable(false);

    jlblF2.setText("F2");
    jlblF2.setBounds(new Rectangle(603, 9, 23, 15));
    jlblF2.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblClave.setText("Clave");
    jlblClave.setBounds(new Rectangle(18, 97, 34, 15));
    jlblClave.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblData.setText("Data");
    jlblData.setBounds(new Rectangle(188, 96, 34, 15));
    jlblData.setFont(new java.awt.Font("Dialog", 0, 10));

    jlblCNPF.setText("CNPF");
    jlblCNPF.setBounds(new Rectangle(326, 90, 34, 15));
    jlblCNPF.setFont(new java.awt.Font("Dialog", 0, 10));

    jlblSaldoAcumulado.setText("Saldo Acumulado");
    jlblSaldoAcumulado.setBounds(new Rectangle(465, 89, 86, 15));
    jlblSaldoAcumulado.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfClave.setText("");
    jtxfClave.setBounds(new Rectangle(87, 88, 57, 21));
    jtxfClave.setFocusable(false);

    jtxfData.setText("");
    jtxfData.setBounds(new Rectangle(222, 88, 77, 21)); //57, 21));
    jtxfData.setFocusable(false);

    jtxfSaldoAcumulado.setText("");
    jtxfSaldoAcumulado.setBounds(new Rectangle(601, 86, 110, 21));
    jtxfSaldoAcumulado.setFocusable(false);

    jtxfCNPF.setText("");
    jtxfCNPF.setBounds(new Rectangle(374, 84, 57, 21));
    jtxfCNPF.setFocusable(false);

    jlblDebito.setText("D�bito");
    jlblDebito.setBounds(new Rectangle(18, 117, 34, 15));
    jlblDebito.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblCredito.setText("Cr�dito");
    jlblCredito.setBounds(new Rectangle(18, 141, 40, 15));
    jlblCredito.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblHistorico.setText("Hist�rico");
    jlblHistorico.setBounds(new Rectangle(6, 168, 50, 15));
    jlblHistorico.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfCodRedDebito.setText("");
    jtxfCodRedDebito.setBounds(new Rectangle(60, 114, 57, 21));
    jtxfCodRedDebito.setFocusable(false);

    jtxfCodContabilDebito.setText("");
    jtxfCodContabilDebito.setBounds(new Rectangle(125, 113, 172, 21));
    jtxfCodContabilDebito.setFocusable(false);

    jtxfNomeContaDebito.setText("");
    jtxfNomeContaDebito.setBounds(new Rectangle(298, 114, 292, 21));
    jtxfNomeContaDebito.setFocusable(false);

    jtxfValorDebito.setText("");
    jtxfValorDebito.setBounds(new Rectangle(601, 113, 109, 21));
    jtxfValorDebito.setFocusable(false);

    jtxfCodRedCredito.setText("");
    jtxfCodRedCredito.setBounds(new Rectangle(58, 139, 57, 21));
    jtxfCodRedCredito.setFocusable(false);

    jtxfCodContabilCredito.setText("");
    jtxfCodContabilCredito.setBounds(new Rectangle(127, 138, 165, 21));
    jtxfCodContabilCredito.setFocusable(false);

    jtxfNomeContaCredito.setText("");
    jtxfNomeContaCredito.setBounds(new Rectangle(297, 137, 291, 21));
    jtxfNomeContaCredito.setFocusable(false);

    jtxfValorCredito.setText("");
    jtxfValorCredito.setBounds(new Rectangle(599, 138, 107, 21));
    jtxfValorCredito.setFocusable(false);

    jtxfCodigoHistorico.setText("");
    jtxfCodigoHistorico.setBounds(new Rectangle(60, 162, 57, 21));
    jtxfCodigoHistorico.setFocusable(false);

    jtxfTextoHistorico.setText("");
    jtxfTextoHistorico.setBounds(new Rectangle(125, 164, 173, 21));
    jtxfTextoHistorico.setFocusable(false);

    jtxfComplementoHistorico.setText("");
    jtxfComplementoHistorico.setBounds(new Rectangle(302, 164, 401, 21));
    jtxfComplementoHistorico.setFocusable(false);

    jPanel1.setBackground(Color.cyan);
    jPanel1.setBorder(titledBorder2);
    jPanel1.setBounds(new Rectangle(11, 196, 586, 69));
    jPanel1.setLayout(null);

    jbtnVoltar.setBounds(new Rectangle(612, 217, 73, 25));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));

    jlblSaldoInicial.setText("Saldo Inicial");
    jlblSaldoInicial.setBounds(new Rectangle(21, 17, 73, 15));
    jlblSaldoInicial.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblDebitos.setText("D�bitos");
    jlblDebitos.setBounds(new Rectangle(156, 17, 57, 15));
    jlblDebitos.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblCreditos.setText("Cr�ditos");
    jlblCreditos.setBounds(new Rectangle(288, 15, 62, 15));
    jlblCreditos.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblSaldoFinal.setText("Saldo Final");
    jlblSaldoFinal.setBounds(new Rectangle(420, 15, 65, 15));
    jlblSaldoFinal.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfSaldoInicial.setText("");
    jtxfSaldoInicial.setBounds(new Rectangle(19, 37, 124, 21));
    jtxfSaldoInicial.setFocusable(false);

    jtxfDebitos.setText("");
    jtxfDebitos.setBounds(new Rectangle(155, 35, 121, 21));
    jtxfDebitos.setFocusable(false);

    jtxfCreditos.setText("");
    jtxfCreditos.setBounds(new Rectangle(290, 34, 119, 21));
    jtxfCreditos.setFocusable(false);

    jtxfSaldoFinal.setText("");
    jtxfSaldoFinal.setBounds(new Rectangle(419, 34, 126, 21));
    jtxfSaldoFinal.setFocusable(false);

    jPanel2.setBackground(new Color(105, 144, 146));
    jPanel2.setBorder(titledBorder3);
    jPanel2.setBounds(new Rectangle(16, 10, 575, 74));
    jPanel2.setLayout(null);

    jlblConta.setBackground(Color.lightGray);
    jlblConta.setForeground(Color.white);
    jlblConta.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblConta.setText("Conta F12");
    jlblConta.setBounds(new Rectangle(14, 18, 64, 15)); //34, 15));
    jlblConta.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblDataInicial.setForeground(Color.white);
    jlblDataInicial.setText("Data Inicial");
    jlblDataInicial.setBounds(new Rectangle(174, 22, 66, 15));
    jlblDataInicial.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblDataFinal.setForeground(Color.white);
    jlblDataFinal.setText("DataFinal");
    jlblDataFinal.setBounds(new Rectangle(264, 25, 55, 15));
    jlblDataFinal.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblF5.setForeground(Color.white);
    jlblF5.setText("F5");
    jlblF5.setBounds(new Rectangle(362, 16, 21, 15));
    jlblF5.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblF6.setForeground(Color.white);
    jlblF6.setText("F6");
    jlblF6.setBounds(new Rectangle(426, 15, 21, 15));
    jlblF6.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblF7.setForeground(Color.white);
    jlblF7.setText("F7");
    jlblF7.setBounds(new Rectangle(466, 17, 17, 15));
    jlblF7.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblF8.setForeground(Color.white);
    jlblF8.setText("F8");
    jlblF8.setBounds(new Rectangle(500, 16, 20, 15));
    jlblF8.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblF9.setForeground(Color.white);
    jlblF9.setText("F9");
    jlblF9.setBounds(new Rectangle(537, 14, 17, 15));
    jlblF9.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfContaAconsultar.setText(""); //Conta a Consultar");
    jtxfContaAconsultar.setBounds(new Rectangle(16, 37, 154, 21));
    jtxfContaAconsultar.setEditable(true);
    jtxfContaAconsultar.setFocusable(true);

    jtxfDataInicial.setText(""); //Data Inicial");
    jtxfDataInicial.setBounds(new Rectangle(176, 40, 68, 21));
    jtxfDataInicial.setFocusable(true);
    jtxfDataInicial.setEditable(true);

    jtxfDataFinal.setText(""); //00-00-0000");
    jtxfDataFinal.setBounds(new Rectangle(262, 40, 69, 21));
    jtxfDataFinal.setFocusable(true);
    jtxfDataFinal.setEditable(true);

    jbtnAnterior.setBounds(new Rectangle(459, 32, 30, 25));
    jbtnAnterior.setActionCommand("jbtnAnterior");
    jbtnAnterior.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAnterior.setMargin(new Insets(2, 1, 2, 1));
    jbtnAnterior.setText("<");
    jbtnAnterior.setFocusable(false);

    jbtnSeguinte.setBounds(new Rectangle(496, 33, 29, 25));
    jbtnSeguinte.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnSeguinte.setActionCommand("jbtnSeguinte");
    jbtnSeguinte.setMargin(new Insets(2, 1, 2, 1));
    jbtnSeguinte.setText(">");
    jbtnSeguinte.setFocusable(false);

    jbtnFim.setBounds(new Rectangle(531, 34, 31, 25));
    jbtnFim.setContentAreaFilled(true);
    jbtnFim.setMargin(new Insets(2, 1, 2, 1));
    jbtnFim.setText(">>");
    jbtnFim.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnFim.setFocusable(false);

    jbtnInicio.setBounds(new Rectangle(423, 33, 29, 25));
    jbtnInicio.setMargin(new Insets(2, 1, 2, 1));
    jbtnInicio.setText("<<");
    jbtnInicio.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnInicio.setFocusable(false);

    jbtnConsultar.setBounds(new Rectangle(339, 33, 73, 25));
    jbtnConsultar.setMargin(new Insets(2, 1, 2, 1));
    jbtnConsultar.setText("Consultar");
    //jbtnConsultar.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnConsultar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnConsultar.setFocusable(false);

    jscrollpps.setBorder(BorderFactory.createLineBorder(Color.black));
    jscrollpps.setBounds(new Rectangle(14, 274, 675, 164));
    jscrollpps.setFocusable(false);

    jPanel1.add(jlblSaldoInicial, null);
    jPanel1.add(jtxfSaldoInicial, null);
    jPanel1.add(jlblSaldoFinal, null);
    jPanel1.add(jtxfSaldoFinal, null);
    jPanel1.add(jtxfCreditos, null);
    jPanel1.add(jlblCreditos, null);
    jPanel1.add(jtxfDebitos, null);
    jPanel1.add(jlblDebitos, null);

    jPanel2.add(jlblConta, null);
    jPanel2.add(jtxfContaAconsultar, null);
    jPanel2.add(jbtnFim, null);
    jPanel2.add(jlblF9, null);
    jPanel2.add(jbtnSeguinte, null);
    jPanel2.add(jlblF8, null);
    jPanel2.add(jbtnAnterior, null);
    jPanel2.add(jlblF7, null);
    jPanel2.add(jbtnInicio, null);
    jPanel2.add(jlblF6, null);
    jPanel2.add(jbtnConsultar, null);
    jPanel2.add(jlblF5, null);
    jPanel2.add(jlblDataInicial, null);
    jPanel2.add(jlblDataFinal, null);
    jPanel2.add(jtxfDataFinal, null);
    jPanel2.add(jtxfDataInicial, null);

    contentPane.add(jlblData, null);
    contentPane.add(jlblCNPF, null);
    contentPane.add(jtxfData, null);
    contentPane.add(jtxfClave, null);
    contentPane.add(jtxfCNPF, null);
    contentPane.add(jlblSaldoAcumulado, null);
    contentPane.add(jlblClave, null);
    contentPane.add(jlblDebito, null);
    contentPane.add(jtxfCodRedDebito, null);
    contentPane.add(jtxfCodContabilDebito, null);
    contentPane.add(jtxfNomeContaDebito, null);
    contentPane.add(jlblCredito, null);
    contentPane.add(jtxfCodRedCredito, null);
    contentPane.add(jtxfNomeContaCredito, null);
    contentPane.add(jtxfCodContabilCredito, null);
    contentPane.add(jlblHistorico, null);
    contentPane.add(jtxfCodigoHistorico, null);
    contentPane.add(jtxfTextoHistorico, null);
    contentPane.add(jtxfComplementoHistorico, null);
    contentPane.add(jPanel1, null);
    contentPane.add(jlblF2, null);
    contentPane.add(jPanel2, null);

    contentPane.add(jbtnPlanoDeContas, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jscrollpps, null);
    contentPane.add(jtxfSaldoAcumulado, null);
    contentPane.add(jtxfValorDebito, null);
    contentPane.add(jtxfValorCredito, null);

    //this.setVisible(true);

    //=======================================================

    m_data = new  ConsultarContasTableData(); 
    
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

    //JOptionPane.showMessageDialog(ConsultarContasGui.this, "Contagem: " + m_data.getColumnCount());

    //...... N�o sei porque duplica as colunas da grid .....
    //for(int k=0; k< m_data.getColumnCount(); k++)
    //{
    //  DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
    //  renderer.setHorizontalAlignment(ConsultarContasTableData.m_columns[k].m_alignment); 
    //  TableColumn column = new TableColumn(k, ConsultarContasTableData.m_columns[k].m_width, renderer, null);
    //  m_table.addColumn(column);
    //}
    //................. fim N�o sei porque .................

    JTableHeader header = m_table.getTableHeader();
    header.setUpdateTableInRealTime(false);

    //.................................
    jscrollpps.getViewport().setBackground(m_table.getBackground());
    jscrollpps.getViewport().add(m_table);


    //=======================================================


    //.......................................
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener() // Voltar  Button1
    {
      public void actionPerformed(ActionEvent ev)
      {
         dispose(); //System.exit(0); // 
      } 
    });
    //.......................................
    jbtnPlanoDeContas.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         planoDeContas();    
      } 
    });
    //.......................................
    jbtnAnterior.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         anterior();
      } 
    });
    //.......................................
    jbtnSeguinte.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         seguinte();
      } 
    });
    //.......................................
    jbtnFim.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         fim();    
      } 
    });
    //.......................................
    jbtnInicio.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         inicio();    
      } 
    });
    //.......................................
    jbtnConsultar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         consultar();    
      } 
    });
    //.......................................

    this.setVisible(true);

    

  } //Fim Ini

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
          ConsultarContasGui d = new ConsultarContasGui(f, "Consultar Contas",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);

    //.........................................

//    ConsultarContasGui frame = new ConsultarContasGui();
//    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//    frame.setVisible(true);
  }

  //==================================================================================
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 
       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if(aComponent.equals(jtxfContaAconsultar))
         {
            return jtxfDataInicial;
         } 
         if(aComponent.equals(jtxfDataInicial))
         {
            return jtxfDataFinal;
         } 
         if(aComponent.equals(jtxfDataFinal))
         {
            return ConsultarContasGui.this;
         } 
         if(
             aComponent.equals(jtxfClave)                ||
             aComponent.equals(jtxfData)                 ||
             aComponent.equals(jtxfCNPF)                 ||
             aComponent.equals(jtxfSaldoAcumulado)       ||
             aComponent.equals(jtxfCodRedDebito)         ||
             aComponent.equals(jtxfCodContabilDebito)    ||
             aComponent.equals(jtxfNomeContaDebito)      ||
             aComponent.equals(jtxfValorDebito)          ||
             aComponent.equals(jtxfCodRedCredito)        ||
             aComponent.equals(jtxfCodContabilCredito)   ||
             aComponent.equals(jtxfNomeContaCredito)     ||
             aComponent.equals(jtxfValorCredito)         ||
             aComponent.equals(jtxfCodigoHistorico)      ||
             aComponent.equals(jtxfTextoHistorico)       ||
             aComponent.equals(jtxfComplementoHistorico) ||
             aComponent.equals(jtxfSaldoInicial)         ||
             aComponent.equals(jtxfDebitos)              ||
             aComponent.equals(jtxfCreditos)             ||
             aComponent.equals(jtxfSaldoFinal)           ||
             aComponent.equals(jbtnPlanoDeContas)        || // F2
             aComponent.equals(jbtnVoltar)               || // F4
             aComponent.equals(jbtnConsultar)            || // F5
             aComponent.equals(jbtnAnterior)             || // Page Down
             aComponent.equals(jbtnSeguinte)             || // Page Up
             aComponent.equals(jbtnFim)                  || // End
             aComponent.equals(jbtnInicio)               || // Home
             aComponent.equals(jscrollpps)
          )
        {
           return ConsultarContasGui.this;
        } 
        return ConsultarContasGui.this;
     } 


//  jtxfContaAconsultar
//  jtxfDataInicial
//  jtxfDataFinal
//  jtxfClave
//  jtxfData
//  jtxfCNPF
//  jtxfSaldoAcumulado
//  jtxfCodRedDebito
//  jtxfCodContabilDebito
//  jtxfNomeContaDebito
//  jtxfValorDebito
//  jtxfCodRedCredito
//  jtxfCodContabilCredito
//  jtxfNomeContaCredito
//  jtxfValorCredito
//  jtxfCodigoHistorico
//  jtxfTextoHistorico
//  jtxfComplementoHistorico
//  jtxfSaldoInicial
//  jtxfDebitos
//  jtxfCreditos
//  jtxfSaldoFinal

//  jbtnPlanoDeContas F2
//  jbtnVoltar        F4
//  jbtnConsultar     F5
//  jbtnAnterior      Page Down
//  jbtnSeguinte      Page Up
//  jbtnFim           End
//  jbtnInicio        Home

//  jscrollpps



     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
         if(aComponent.equals(jtxfContaAconsultar))
         {
            return ConsultarContasGui.this;
         } 
         if(aComponent.equals(jtxfDataInicial))
         {
            return jtxfContaAconsultar;
         } 
         if(aComponent.equals(jtxfDataFinal))
         {
            return jtxfDataInicial;
         } 
         if(
             aComponent.equals(jtxfClave)                ||
             aComponent.equals(jtxfData)                 ||
             aComponent.equals(jtxfCNPF)                 ||
             aComponent.equals(jtxfSaldoAcumulado)       ||
             aComponent.equals(jtxfCodRedDebito)         ||
             aComponent.equals(jtxfCodContabilDebito)    ||
             aComponent.equals(jtxfNomeContaDebito)      ||
             aComponent.equals(jtxfValorDebito)          ||
             aComponent.equals(jtxfCodRedCredito)        ||
             aComponent.equals(jtxfCodContabilCredito)   ||
             aComponent.equals(jtxfNomeContaCredito)     ||
             aComponent.equals(jtxfValorCredito)         ||
             aComponent.equals(jtxfCodigoHistorico)      ||
             aComponent.equals(jtxfTextoHistorico)       ||
             aComponent.equals(jtxfComplementoHistorico) ||
             aComponent.equals(jtxfSaldoInicial)         ||
             aComponent.equals(jtxfDebitos)              ||
             aComponent.equals(jtxfCreditos)             ||
             aComponent.equals(jtxfSaldoFinal)           ||
             aComponent.equals(jbtnPlanoDeContas)        || // F2
             aComponent.equals(jbtnVoltar)               || // F4
             aComponent.equals(jbtnConsultar)            || // F5
             aComponent.equals(jbtnAnterior)             || // Page Down
             aComponent.equals(jbtnSeguinte)             || // Page Up
             aComponent.equals(jbtnFim)                  || // End
             aComponent.equals(jbtnInicio)               || // Home
             aComponent.equals(jscrollpps)
          )
        {
           return ConsultarContasGui.this;
        } 
        return ConsultarContasGui.this;
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
       return ConsultarContasGui.this;
     } 
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return jtxfDataFinal; 
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
       return jtxfContaAconsultar;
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
              keyCode == KeyEvent.VK_F2)        {planoDeContas();} 
      else if(keyCode == KeyEvent.VK_F4)        {voltar()       ;}
      else if(keyCode == KeyEvent.VK_F5)        {consultar()    ;}
      else if(keyCode == KeyEvent.VK_F6)        {inicio()       ;}
      else if(keyCode == KeyEvent.VK_F7)        {seguinte()     ;}
      else if(keyCode == KeyEvent.VK_F8)        {anterior()     ;}
      else if(keyCode == KeyEvent.VK_F9)        {fim()          ;}
      else if(keyCode == KeyEvent.VK_PAGE_UP)   {seguinte()     ;}
      else if(keyCode == KeyEvent.VK_PAGE_DOWN) {anterior()     ;}
      else if(keyCode == KeyEvent.VK_HOME)      {inicio()       ;}
      else if(keyCode == KeyEvent.VK_END)       {fim()          ;}
      else if(keyCode == KeyEvent.VK_F12)       {focalizarContaAconsultar();}
    }
    public void keyReleased(KeyEvent event)
    {
    }
    public void keyTyped(KeyEvent event)
    {
    }
  } //Fim class KeyHandler

//  jbtnPlanoDeContas F2
//  jbtnVoltar        F4
//  jbtnConsultar     F5
//  jbtnAnterior      Page Down
//  jbtnSeguinte      Page Up
//  jbtnFim           End
//  jbtnInicio        Home
//                       F12   focalizarEmpresa()

  //-------------------------------------------------------------------
  //                  F2
  public void planoDeContas()
  {
    //JOptionPane.showMessageDialog(null,"Consultar Plano de Contas ter�\nque ser reimplementado como jDialog" );
    //new MostrarPlanoDeContasGui(conn);  
    new MostrarPlanoDeContasGui(ConsultarContasGui.this, "Mostrar Plano de Contas", "Versao JDialog", conn);
  }
  //-------------------------------------------------------------------
  //  jbtnVoltar               F4
  public void voltar()
  {
    dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //jbtnConsultar     F5
  public void consultar()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F5" );

        String strContaAConsultar = "";
        strContaAConsultar = jtxfContaAconsultar.getText(); //jtxfCampoUm.getText();
        strContaAConsultar = strContaAConsultar.trim();

        if(strContaAConsultar.equals("") || strContaAConsultar.length() < 1)
        {
           JOptionPane.showMessageDialog(null, "Digite o C�digo da Conta a ser Consultada" , "Error", JOptionPane.ERROR_MESSAGE);          
           return;
        }

        int    intErro    = 0;
        String strMascara = ""; 

        UCalamGeral  calamgeral    = new UCalamGeral();        
        UPlanoContas planodecontas = new UPlanoContas();
        UParamVar    paramvar      = new UParamVar();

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

           //return;

           strMascara = paramvar.obterMascara(conn);

           //JOptionPane.showMessageDialog(ConsultarContasGui.this,"strContaAConsultar " + strContaAConsultar + " strMascara " + strMascara , "Erro", JOptionPane.ERROR_MESSAGE);           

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
                JOptionPane.showMessageDialog(ConsultarContasGui.this, calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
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
             jtxfContaAconsultar.setText(strContaAConsultar);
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


         
        //-------------- preparar datas ------------------------

        String strDataInicial = "";
        String strDataFinal   = "";

        strDataInicial = jtxfDataInicial.getText().trim();
        strDataInicial = calamgeral.ajeitarData(strDataInicial);
  
        intErro = calamgeral.conferirFormatoDeData(strDataInicial);
        if(intErro > 0)
        {
           JOptionPane.showMessageDialog(null, "Data Inicial - " + calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);          
           return;
        }
        jtxfDataInicial.setText(strDataInicial.trim());
        //..............................................

        strDataFinal = jtxfDataFinal.getText().trim();
        strDataFinal = calamgeral.ajeitarData(strDataFinal);
  
        intErro = calamgeral.conferirFormatoDeData(strDataFinal);
        if(intErro > 0)
        {
           JOptionPane.showMessageDialog(null, "Data Final - " + calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);          
           return;
        }
        jtxfDataFinal.setText(strDataFinal);

        //------------------------------------------------------
        //-------------------- Verificar se datas crescentes ---------
        intErro = calamgeral.verificarSeDataEmOrdemCrescente(strDataInicial.trim(), strDataFinal); 
        if(intErro > 0)
        {
           JOptionPane.showMessageDialog(null, calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);          
           return;
        }

         //int    intErro        = 0;
         double dblSomaDebitoIni  = 0;
         double dblSomaCreditoIni = 0;
         double dblSomaDebitoMov  = 0;
         double dblSomaCreditoMov = 0;
         double dblSaldoFinal     = 0;


         //String strDataInicial     = ""; 
         //String strDataFinal       = "";  

         jtxfSaldoInicial.setText("");
         jtxfDebitos.setText("");
         jtxfCreditos.setText("");
         jtxfSaldoFinal.setText("");


         ULancamentos lancamentos = new ULancamentos(conn );
         //UCalamGeral  calamgeral  = new UCalamGeral();

     //SALDO INICIAL
         //------------ Saldo Inicial somar debitos

         strDataInicial = jtxfDataInicial.getText();
         strDataInicial = strDataInicial.trim();
         
         strDataFinal = jtxfDataFinal.getText();
         strDataFinal = strDataFinal.trim();
        
  //Data converter para dd.mm.aaaa

         strDataInicial = calamgeral.ajeitarData(strDataInicial);
         intErro   = calamgeral.conferirFormatoDeData(strDataInicial);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarContasGui.this, "Campo 2: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strDataFinal = calamgeral.ajeitarData(strDataFinal);
         intErro   = calamgeral.conferirFormatoDeData(strDataFinal);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarContasGui.this, "Campo 3: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         intErro = calamgeral.verificarSeDataEmOrdemCrescente(strDataInicial,strDataFinal);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(ConsultarContasGui.this, "Datas invertidas: " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         //strConsultaSQL      = "Select sum(valordebito) from lancamentos where (debitoreduzido = " + strContaAConsultar + " or creditoreduzido = " + strContaAConsultar  + ") and datalancam < '" +  strDataInicial + "'";  
         strConsultaSQL      = "Select sum(valordebito) from lancamentos where (debitoreduzido = " + strContaAConsultar + ") and datalancam < '" +  strDataInicial + "'";  
         dblSomaDebitoIni    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);

         NumberFormat nf = NumberFormat.getInstance();
         //------------ Saldo Inicial somar creditos
         //strConsultaSQL      = "Select sum(valorcredito) from lancamentos where  (debitoreduzido = " + strContaAConsultar + " or creditoreduzido = " + strContaAConsultar  + ") and datalancam < '" +  strDataInicial + "'";  
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where  ( creditoreduzido = " + strContaAConsultar  + ") and datalancam < '" +  strDataInicial + "'";  
         dblSomaCreditoIni   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfSaldoInicial.setText(nf.format(dblSomaDebitoIni - dblSomaCreditoIni)); //new Double(dblSomaDebitoIni - dblSomaCreditoIni).toString());

     //MOVIMENTO DO PERIODO
         //strConsultaSQL      = "Select sum(valordebito) from lancamentos where  (debitoreduzido = " + strContaAConsultar + " or creditoreduzido = " + strContaAConsultar  + ") and datalancam between  '" +  strDataInicial + "' and  '" +  strDataFinal + "'";  
         strConsultaSQL      = "Select sum(valordebito) from lancamentos where  (debitoreduzido = " + strContaAConsultar + ") and datalancam between  '" +  strDataInicial + "' and  '" +  strDataFinal + "'";  
         dblSomaDebitoMov    = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfDebitos.setText(nf.format(dblSomaDebitoMov)); //new Double(dblSomaDebitoMov).toString());

         //------------ movimento somar creditos
         //strConsultaSQL      = "Select sum(valorcredito) from lancamentos where  (debitoreduzido = " + strContaAConsultar + " or creditoreduzido = " + strContaAConsultar  + ") and datalancam between  '" +  strDataInicial + "' and  '" +  strDataFinal + "'";    
         strConsultaSQL      = "Select sum(valorcredito) from lancamentos where  (creditoreduzido = " + strContaAConsultar  + ") and datalancam between  '" +  strDataInicial + "' and  '" +  strDataFinal + "'";    
         dblSomaCreditoMov   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfCreditos.setText(nf.format(dblSomaCreditoMov)); //new Double(dblSomaCreditoMov).toString());

     //SALDO FINAL
         //-----------  diferen�a entre somas
         dblSaldoFinal = dblSomaDebitoIni -  dblSomaCreditoIni + dblSomaDebitoMov - dblSomaCreditoMov;
         jtxfSaldoFinal.setText(nf.format(dblSaldoFinal)); //new Double(dblSaldoFinal).toString());

         //------------ preencher Jtable
         strConsultaSQL = "Select * from lancamentos where  (debitoreduzido = " + strContaAConsultar + " or creditoreduzido = " + strContaAConsultar  + ") and datalancam between  '" +  strDataInicial + "' and  '" +  strDataFinal + "'";
         //retrieveData(); 
         //---------------------------------------
         //strConsultaSQL = "";

         jtxfDataInicial.setText(strDataInicial); 
         jtxfDataFinal.setText(strDataFinal);
     //TABLE
       //.................................................
         //strConsultaSQL = "SELECT * from lancamentos";
         //strConsultaSQL = "select * from lancamentos"       +
         //                 " where (debitoreduzido = 63"     +
         //                 " or creditoreduzido = 63)"       +
         //                 " and datalancam >= '01.08.2000'" +
         //                 " and datalancam <= '31.08.2000' order by datalancam";

         strConsultaSQL      = "Select * from lancamentos where  (debitoreduzido = " + strContaAConsultar + " or creditoreduzido = " + strContaAConsultar  + ") and datalancam >= '" +  strDataInicial + "' and datalancam <= '" + strDataFinal + "' order by datalancam";   
         //JOptionPane.showMessageDialog(ConsultarContasGui.this,strConsultaSQL); //, "Error", JOptionPane.ERROR_MESSAGE);
         long lngContaAConsultar = 0;
         lngContaAConsultar = Integer.parseInt(strContaAConsultar.trim());
         double dblSaldoInicial = 0;
         dblSaldoInicial = dblSomaDebitoIni - dblSomaCreditoIni;  //Double.parseDouble(jtxfSaldoInicial.getText().trim());

         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           //m_data.retrieveDataLTD(strConsultaSQL, conn);
           m_data.retrieveDataPCLTD(strConsultaSQL, conn, lngContaAConsultar, dblSaldoInicial);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ConsultarContasGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));
        //.................................................
        inicio();


  }
  //-------------------------------------------------------------------

  //  jbtnAnterior      Page Down
  public void anterior()
  {
    //JOptionPane.showMessageDialog(null,"Apertou Page Down" );

    NumberFormat nf = NumberFormat.getInstance(); //getCurrencyInstance(); //
    nf.setMinimumFractionDigits(2);   

    //------------------------------------------------
    long   lngClave                = 0;
    String strClave                = "";
    String strData                 = "";
    long   lngCNPF                 = 0;
    String strCNPF                 = "";
    double dblSaldoAcumulado       = 0;
    String strSaldoAcumulado       = "";
    long   lngCodRedDebito         = 0;
    String strCodRedDebito         = "";
    String strCodContabilDebito    = "";
    String strNomeContaDebito      = "";
    double dblValorDebito          = 0;
    String strValorDebito          = "";
    long   lngCodRedCredito        = 0;
    String strCodRedCredito        = "";
    String strCodContabilCredito   = "";
    String strNomeContaCredito     = "";
    double dblValorCredito         = 0;
    String strValorCredito         = "";
    long   lngCodigoHistorico      = 0;
    String strCodigoHistorico      = "";
    String strTextoHistorico       = "";
    String strComplementoHistorico = "";
    //------------------------------------------------
    intPosicao = intPosicao - 1;
    if(intPosicao < 0) {intPosicao = 0;}
//    ConsultarContasData p = (ConsultarContasData)m_data.getPosicaoAt(intPosicao);
    //----------------------------------------------
//        jtxfClave.setText(strClave.valueOf(p.getCLAVE()));
//        jtxfData.setText(strData.valueOf(p.getDATALANCAM()));
//        jtxfCNPF.setText(strCNPF.valueOf(p.getNAOPRIMEIRAFORMULA()));

        //jtxfSaldoAcumulado.setText(strSaldoAcumulado.valueOf(p.getSALDO()));
//        jtxfSaldoAcumulado.setText(nf.format(p.getSALDO()));

//        jtxfCodRedDebito.setText(strCodRedDebito.valueOf(p.getDEBITOREDUZIDO()));
//        jtxfCodContabilDebito.setText(p.getDEBITOLONGO());
//        jtxfNomeContaDebito.setText(p.getNOMECONTADEBITO()); 

        //jtxfValorDebito.setText(strValorDebito.valueOf(p.getVALORDEBITO()));
//        jtxfValorDebito.setText(nf.format(p.getVALORDEBITO()));

//        jtxfCodRedCredito.setText(strCodRedCredito.valueOf(p.getCREDITOREDUZIDO()));
//        jtxfCodContabilCredito.setText(p.getCREDITOLONGO());
//        jtxfNomeContaCredito.setText(p.getNOMECONTACREDITO());

        //jtxfValorCredito.setText(strValorCredito.valueOf(p.getVALORCREDITO()));
//        jtxfValorCredito.setText(nf.format(p.getVALORCREDITO()));

//        jtxfCodigoHistorico.setText(strCodigoHistorico.valueOf(p.getCODIGOHISTORICO()));
//        jtxfTextoHistorico.setText(p.getTEXTOCODIGOHISTORIO());
//        jtxfComplementoHistorico.setText(p.getCOMPLEMENTO());
    //...............................................
    UCalamGeral calamgeral = new UCalamGeral();   
    jtxfData.setText(calamgeral.converterDataJavaParaDDMMAAAA(jtxfData.getText().trim(), "."));
    m_table.changeSelection(intPosicao , 0, false, false);

    iluminarContaConsultada();

  }
  //-------------------------------------------------------------------  
  //  jbtnSeguinte      Page Up
  public void seguinte()
  {
    //JOptionPane.showMessageDialog(null,"Apertou Page UP" );

    NumberFormat nf = NumberFormat.getInstance(); //getCurrencyInstance(); //
    nf.setMinimumFractionDigits(2);   

    //------------------------------------------------
    long   lngClave                = 0;
    String strClave                = "";
    String strData                 = "";
    long   lngCNPF                 = 0;
    String strCNPF                 = "";
    double dblSaldoAcumulado       = 0;
    String strSaldoAcumulado       = "";
    long   lngCodRedDebito         = 0;
    String strCodRedDebito         = "";
    String strCodContabilDebito    = "";
    String strNomeContaDebito      = "";
    double dblValorDebito          = 0;
    String strValorDebito          = "";
    long   lngCodRedCredito        = 0;
    String strCodRedCredito        = "";
    String strCodContabilCredito   = "";
    String strNomeContaCredito     = "";
    double dblValorCredito         = 0;
    String strValorCredito         = "";
    long   lngCodigoHistorico      = 0;
    String strCodigoHistorico      = "";
    String strTextoHistorico       = "";
    String strComplementoHistorico = "";
    //------------------------------------------------
    intPosicao = intPosicao + 1;
    if(intPosicao >= m_data.getRowCount() ) {intPosicao = m_data.getRowCount() - 1;}

    //PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao); //m_vector.get(intPosicao);
//    ConsultarContasData p = (ConsultarContasData)m_data.getPosicaoAt(intPosicao);
    //----------------------------------------------
//        jtxfClave.setText(strClave.valueOf(p.getCLAVE()));
//        jtxfData.setText(strData.valueOf(p.getDATALANCAM()));
//        jtxfCNPF.setText(strCNPF.valueOf(p.getNAOPRIMEIRAFORMULA()));
//        jtxfSaldoAcumulado.setText(nf.format(p.getSALDO()));
//        jtxfCodRedDebito.setText(strCodRedDebito.valueOf(p.getDEBITOREDUZIDO()));
//        jtxfCodContabilDebito.setText(p.getDEBITOLONGO());
//        jtxfNomeContaDebito.setText(p.getNOMECONTADEBITO()); 

        //jtxfValorDebito.setText(strValorDebito.valueOf(p.getVALORDEBITO()));
//        jtxfValorDebito.setText(nf.format(p.getVALORDEBITO()));

//        jtxfCodRedCredito.setText(strCodRedCredito.valueOf(p.getCREDITOREDUZIDO()));
//        jtxfCodContabilCredito.setText(p.getCREDITOLONGO());
//        jtxfNomeContaCredito.setText(p.getNOMECONTACREDITO());

        //jtxfValorCredito.setText(strValorCredito.valueOf(p.getVALORCREDITO()));
//        jtxfValorCredito.setText(nf.format(p.getVALORCREDITO()));

//        jtxfCodigoHistorico.setText(strCodigoHistorico.valueOf(p.getCODIGOHISTORICO()));
//        jtxfTextoHistorico.setText(p.getTEXTOCODIGOHISTORIO());
//        jtxfComplementoHistorico.setText(p.getCOMPLEMENTO());
    //...............................................
    UCalamGeral calamgeral = new UCalamGeral();   
    jtxfData.setText(calamgeral.converterDataJavaParaDDMMAAAA(jtxfData.getText().trim(), "."));
    m_table.changeSelection(intPosicao , 0, false, false);

    //-----------------------------
    iluminarContaConsultada();
    //-----------------------------   

  }
  //-------------------------------------------------------------------
  //  jbtnFim           End
  public void fim()
  {
    //JOptionPane.showMessageDialog(null,"Apertou End" );

    NumberFormat nf = NumberFormat.getInstance(); //getCurrencyInstance(); //
    nf.setMinimumFractionDigits(2);   

    //------------------------------------------------
    long   lngClave                = 0;
    String strClave                = "";
    String strData                 = "";
    long   lngCNPF                 = 0;
    String strCNPF                 = "";
    double dblSaldoAcumulado       = 0;
    String strSaldoAcumulado       = "";
    long   lngCodRedDebito         = 0;
    String strCodRedDebito         = "";
    String strCodContabilDebito    = "";
    String strNomeContaDebito      = "";
    double dblValorDebito          = 0;
    String strValorDebito          = "";
    long   lngCodRedCredito        = 0;
    String strCodRedCredito        = "";
    String strCodContabilCredito   = "";
    String strNomeContaCredito     = "";
    double dblValorCredito         = 0;
    String strValorCredito         = "";
    long   lngCodigoHistorico      = 0;
    String strCodigoHistorico      = "";
    String strTextoHistorico       = "";
    String strComplementoHistorico = "";
    //------------------------------------------------
    intPosicao = m_data.getRowCount() - 1;

    //PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao); //m_vector.get(intPosicao);
 //   ConsultarContasData p = (ConsultarContasData)m_data.getPosicaoAt(intPosicao);
    //----------------------------------------------
//        jtxfClave.setText(strClave.valueOf(p.getCLAVE()));
//        jtxfData.setText(strData.valueOf(p.getDATALANCAM()));
//        jtxfCNPF.setText(strCNPF.valueOf(p.getNAOPRIMEIRAFORMULA()));
//        jtxfSaldoAcumulado.setText(nf.format(p.getSALDO()));
//        jtxfCodRedDebito.setText(strCodRedDebito.valueOf(p.getDEBITOREDUZIDO()));
//        jtxfCodContabilDebito.setText(p.getDEBITOLONGO());
//        jtxfNomeContaDebito.setText(p.getNOMECONTADEBITO()); 

        //jtxfValorDebito.setText(strValorDebito.valueOf(p.getVALORDEBITO()));
//        jtxfValorDebito.setText(nf.format(p.getVALORDEBITO()));

//        jtxfCodRedCredito.setText(strCodRedCredito.valueOf(p.getCREDITOREDUZIDO()));
//        jtxfCodContabilCredito.setText(p.getCREDITOLONGO());
//        jtxfNomeContaCredito.setText(p.getNOMECONTACREDITO());

        //jtxfValorCredito.setText(strValorCredito.valueOf(p.getVALORCREDITO()));
//        jtxfValorCredito.setText(nf.format(p.getVALORCREDITO()));

//        jtxfCodigoHistorico.setText(strCodigoHistorico.valueOf(p.getCODIGOHISTORICO()));
//        jtxfTextoHistorico.setText(p.getTEXTOCODIGOHISTORIO());
//        jtxfComplementoHistorico.setText(p.getCOMPLEMENTO());
    //...............................................
    UCalamGeral calamgeral = new UCalamGeral();   
    jtxfData.setText(calamgeral.converterDataJavaParaDDMMAAAA(jtxfData.getText().trim(), "."));
    m_table.changeSelection(intPosicao , 0, false, false);

    iluminarContaConsultada();

  }
  //-------------------------------------------------------------------
  //  jbtnInicio        Home
  public void inicio()
  {
    //JOptionPane.showMessageDialog(null,"Apertou Home" );

    NumberFormat nf = NumberFormat.getInstance(); //getCurrencyInstance(); //
    nf.setMinimumFractionDigits(2);   

        intPosicao = 0;

        long   lngClave                = 0;
        String strClave                = "";
        String strData                 = "";
        long   lngCNPF                 = 0;
        String strCNPF                 = "";
        double dblSaldoAcumulado       = 0;
        String strSaldoAcumulado       = "";
        long   lngCodRedDebito         = 0;
        String strCodRedDebito         = "";
        String strCodContabilDebito    = "";
        String strNomeContaDebito      = "";
        double dblValorDebito          = 0;
        String strValorDebito          = "";
        long   lngCodRedCredito        = 0;
        String strCodRedCredito        = "";
        String strCodContabilCredito   = "";
        String strNomeContaCredito     = "";
        double dblValorCredito         = 0;
        String strValorCredito         = "";
        long   lngCodigoHistorico      = 0;
        String strCodigoHistorico      = "";
        String strTextoHistorico       = "";
        String strComplementoHistorico = "";

        //...............................................
 //       ConsultarContasData p = (ConsultarContasData)m_data.getPosicaoAt(intPosicao);
        //----------------------------------------------
//        jtxfClave.setText(strClave.valueOf(p.getCLAVE()));
//        jtxfData.setText(strData.valueOf(p.getDATALANCAM()));
//        jtxfCNPF.setText(strCNPF.valueOf(p.getNAOPRIMEIRAFORMULA()));
//        jtxfSaldoAcumulado.setText(nf.format(p.getSALDO()));
//        jtxfCodRedDebito.setText(strCodRedDebito.valueOf(p.getDEBITOREDUZIDO()));
//        jtxfCodContabilDebito.setText(p.getDEBITOLONGO());
//        jtxfNomeContaDebito.setText(p.getNOMECONTADEBITO()); 

        //jtxfValorDebito.setText(strValorDebito.valueOf(p.getVALORDEBITO()));
//        jtxfValorDebito.setText(nf.format(p.getVALORDEBITO()));

  //      jtxfCodRedCredito.setText(strCodRedCredito.valueOf(p.getCREDITOREDUZIDO()));
//        jtxfCodContabilCredito.setText(p.getCREDITOLONGO());
//        jtxfNomeContaCredito.setText(p.getNOMECONTACREDITO());

        //jtxfValorCredito.setText(strValorCredito.valueOf(p.getVALORCREDITO()));
//        jtxfValorCredito.setText(nf.format(p.getVALORCREDITO()));

//        jtxfCodigoHistorico.setText(strCodigoHistorico.valueOf(p.getCODIGOHISTORICO()));
//        jtxfTextoHistorico.setText(p.getTEXTOCODIGOHISTORIO());
//        jtxfComplementoHistorico.setText(p.getCOMPLEMENTO());
        //...............................................
    UCalamGeral calamgeral = new UCalamGeral();   
    jtxfData.setText(calamgeral.converterDataJavaParaDDMMAAAA(jtxfData.getText().trim(), "."));

    m_table.changeSelection(intPosicao , 0, false, false);

    iluminarContaConsultada();

  }
  //-------------------------------------------------------------------
  //                     F12
  public void focalizarContaAconsultar()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F12" );
    jtxfContaAconsultar.requestFocus();
  }
  //-------------------------------------------------------------------

  //=================================================
  //--------------------------------------------------------------------
  public void iluminarContaConsultada()
  {
    if(jtxfCodRedDebito.getText().trim().equals(jtxfContaAconsultar.getText().trim()) )
    {
       jtxfCodRedDebito.setBackground(Color.yellow);
       jtxfCodContabilDebito.setBackground(Color.yellow);
       jtxfNomeContaDebito.setBackground(Color.yellow);
       jtxfValorDebito.setBackground(Color.yellow);
    }
    else
    {
       jtxfCodRedDebito.setBackground(Color.white);
       jtxfCodContabilDebito.setBackground(Color.white);
       jtxfNomeContaDebito.setBackground(Color.white);
       jtxfValorDebito.setBackground(Color.white);
    }
    if(jtxfCodRedCredito.getText().trim().equals(jtxfContaAconsultar.getText().trim()) )
    {
       jtxfCodRedCredito.setBackground(Color.yellow);
       jtxfCodContabilCredito.setBackground(Color.yellow);
       jtxfNomeContaCredito.setBackground(Color.yellow);
       jtxfValorCredito.setBackground(Color.yellow);
    }
    else
    {
       jtxfCodRedCredito.setBackground(Color.white);
       jtxfCodContabilCredito.setBackground(Color.white);
       jtxfNomeContaCredito.setBackground(Color.white);
       jtxfValorCredito.setBackground(Color.white);
    }
  }
  //--------------------------------------------------------------------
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


}
