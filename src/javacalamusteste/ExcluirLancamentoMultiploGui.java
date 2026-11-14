package javacalamusteste;

// ExcluirLancamentoMultiploGui 23-01-2006 Dialog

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

public class ExcluirLancamentoMultiploGui extends JDialog //JFrame 
{
  protected JTable m_table;
  protected LancamentosTableData m_data;
  protected JLabel m_title;

  LancamauxTableData     m_dataLancAux = new LancamauxTableData();
  protected JTable m_tableAux;
  protected JLabel m_titleAux;


  JPanel contentPane;
  JTextArea jtxaRoteiro = new JTextArea();
  JTextArea jtxaArrependimento = new JTextArea();
  JPanel jPanel1 = new JPanel();
  Border border1;
  TitledBorder titledBorder1;
  Border border2;
  Border border3;
  JLabel jlblCodigoNao = new JLabel();
  JLabel jlblPrimeiraFormula = new JLabel();
  JButton jbtnExcluir = new JButton();
  JButton jbtnArrependimento = new JButton();
  JTextField jtxfCodigoNaoPrimeiraFormula = new JTextField();
  JProgressBar jProgressBar1 = new JProgressBar();

  JLabel jlblTabelaDeLancamentos = new JLabel();
  JLabel jlblTabelaAuxiliarDeLancamentos = new JLabel();

  JScrollPane jscpTabelaDeLancamentos = new JScrollPane();
  //JScrollPane jscpTabelaDeLancAux     = new JScrollPane();

  Border border4;
  JScrollPane jscrpTabelaAuxiliarDeLancamentos = new JScrollPane();
  Border border5;
  JButton jbtnVoltar = new JButton();
  JLabel jlblSomaDebitos = new JLabel();
  JLabel jlblSomaCreditos = new JLabel();
  JTextField jtxfSomaDebitos = new JTextField();
  JTextField jtxfSomaCreditos = new JTextField();

  String strConsultaSQL    = "";
  String strConsultaSQLAux = "";

  int intArrependimento = 1;
  long lngCodigoNPF = 0;

  double dblSomaDebitos  = 0;
  double dblSomaCreditos = 0;

  Connection conn        = null;
  String     strMensagem = "";
  String     strCNPF     = "";

  static MyOwnFocusTraversalPolicy newPolicy; 

  //========================================================
  public ExcluirLancamentoMultiploGui(Frame f, String title, String message, long lngCNPF) 
  {
     super(f, title, true);
     strMensagem = message;
     lngCodigoNPF = lngCNPF;
     executarExcluirLancamentoMultiploGui(conn);
  }
  //---------------------------------------------------------
  public ExcluirLancamentoMultiploGui(Frame f, String title, String message, Connection con, long lngCNPF) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     lngCodigoNPF = lngCNPF;
     executarExcluirLancamentoMultiploGui(conn); 
  }
  //---------------------------------------------------------
  public ExcluirLancamentoMultiploGui(JDialog f, String title, String message, Connection con, long lngCNPF) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     lngCodigoNPF = lngCNPF;
     executarExcluirLancamentoMultiploGui(conn); 
  }
  //---------------------------------------------------------
  public void executarExcluirLancamentoMultiploGui(Connection con) 
  {
    String strCodigoNPF = "";
    int  intErro = 0;;
    Long lngCodigoNPFLong = new Long(lngCodigoNPF);
    strCodigoNPF = lngCodigoNPFLong.toString();
    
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
//      jtxfCodigoNaoPrimeiraFormula.setText(strCodigoNPF);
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

/*
       String strCNPF = "";
       strCNPF = Long.toString(lngCodigoNPF);
       //..........................................................

         strConsultaSQL = "SELECT * from lancamentos where NaoPrimeiraFormula = " + strCNPF.trim();
 
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ExcluirLancamentoMultiploGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));

       //.....................Esvaziar Tabela Auxiliar ......
       ULancamAux  lancamaux  = new ULancamAux();
       UCalamGeral calamgeral = new UCalamGeral();

       intErro = lancamaux.esvaziarTabelaAuxiliar(conn);
       if(intErro > 0)
       {
          JOptionPane.showMessageDialog(ExcluirLancamentoMultiploGui.this, "Erro esvaziando Tabela Auxiliar de Lancamentos\n" + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
          return;
       }
       //....................................................
 
         strConsultaSQLAux = "SELECT * from lancamaux";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_dataLancAux.retrieveDataPCLTD(strConsultaSQLAux, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ExcluirLancamentoMultiploGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         if(conn == null){JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_titleAux.setText(m_dataLancAux.getTitle());
         m_tableAux.tableChanged(new TableModelEvent(m_dataLancAux));

       //...........................................



    NumberFormat nf = NumberFormat.getInstance(); //getCurrencyInstance(); //
    nf.setMinimumFractionDigits(2);   


       dblSomaDebitos  = somarAcumuladoLancamento(1); // 1 = debito, 2 = credito
       dblSomaCreditos = somarAcumuladoLancamento(2);

       jtxfSomaDebitos.setText(nf.format(dblSomaDebitos)); 
       jtxfSomaCreditos.setText(nf.format(dblSomaCreditos)); 


*/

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

  //=========================================================

  //---------------------------------------------------------
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();
//  border1 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Lan�amentos a Excluir ");
//...................................................................
    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    titledBorder1 = new TitledBorder(border1, " Lan�amentos a Excluir ",0,0,new java.awt.Font("Dialog", 0, 11)); 

//...................................................................

    border2 = BorderFactory.createBevelBorder(BevelBorder.LOWERED,Color.white,Color.white,new Color(124, 124, 124),new Color(178, 178, 178));
    border3 = BorderFactory.createBevelBorder(BevelBorder.LOWERED,Color.white,Color.white,new Color(124, 124, 124),new Color(178, 178, 178));
    border4 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border5 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));

    jtxaRoteiro.setBorder(border2);
    jtxaRoteiro.setText(" Instru��es\n 1) Apertar [Arrependimento]\n 2) Ler o texto\n 3)  Apertar [Arrependimento]\n 4) Apertar [Excluir]\n 5) Confirmar se deseja Excluir\n 6) Voltar");
    jtxaRoteiro.setBounds(new Rectangle(24, 30, 182, 119));
    jtxaRoteiro.setForeground(Color.blue);
    jtxaRoteiro.setFocusable(false);


    contentPane.setLayout(null);

    this.setSize(new Dimension(705, 497));
    this.setTitle("Excluir Lan�amento M�ltiplo 23-01-2006 Dialog");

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


    jtxaArrependimento.setBorder(border3);
    jtxaArrependimento.setText("Aperte o bot�o Arrependimento F2"); //Instru��es no caso de Arrependimento");
/*
    jtxaArrependimento.setText(
    //"\n"                                 +
    " Em caso de Arrependimento:\n"      +
    " V� para Importacao->Lancamentos\n" +
    " e Execute:\n"                      +
    //"\n"                                 +
    " 1. VERIFICAR DADOS IMPORTADOS\n"   +
    //"\n"                                 +
    " 2. TRANSFERIR\n"                   +
    //"\n"                                 +
    " Nota: Isto s� pode ser feito\n"    +
    " enquanto a Tabela Auxiliar de\n"   +
    " Lancamentos contiver os dados!\n" );
*/
    jtxaArrependimento.setLineWrap(true);
    jtxaArrependimento.setWrapStyleWord(false);
    jtxaArrependimento.setBounds(new Rectangle(429, 28, 243, 150));
    jtxaArrependimento.setFocusable(false);
    jtxaArrependimento.setForeground(Color.blue);

    jPanel1.setBorder(border1);
    jPanel1.setBounds(new Rectangle(226, 20, 185, 161));
    jPanel1.setLayout(null);
    jPanel1.setBorder(titledBorder1);

    jlblCodigoNao.setHorizontalAlignment(SwingConstants.CENTER);
    jlblCodigoNao.setText("C�digo N�o");
    jlblCodigoNao.setBounds(new Rectangle(61, 23, 66, 15));
    jlblCodigoNao.setFont(new java.awt.Font("Dialog", 0, 12));

    jlblPrimeiraFormula.setHorizontalAlignment(SwingConstants.CENTER);
    jlblPrimeiraFormula.setText("Primeira F�rmula");
    jlblPrimeiraFormula.setBounds(new Rectangle(39, 38, 115, 15));
    jlblPrimeiraFormula.setFont(new java.awt.Font("Dialog", 0, 12));

    jbtnExcluir.setBounds(new Rectangle(57, 83, 73, 25));
    jbtnExcluir.setMargin(new Insets(2, 1, 2, 1));
    jbtnExcluir.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnExcluir.setText("Excluir F9");
    jbtnExcluir.setFocusable(false);

    jbtnArrependimento.setBounds(new Rectangle(30, 119, 121, 25));
    jbtnArrependimento.setMargin(new Insets(2, 1, 2, 1));
    jbtnArrependimento.setText("Arrependimento F2");
    jbtnArrependimento.setFocusable(false);
    jbtnArrependimento.setFont(new java.awt.Font("Dialog", 0, 12));

    jtxfCodigoNaoPrimeiraFormula.setText("");
    jtxfCodigoNaoPrimeiraFormula.setBounds(new Rectangle(64, 55, 57, 21));
    jtxfCodigoNaoPrimeiraFormula.setFocusable(false);


    jProgressBar1.setBounds(new Rectangle(22, 161, 184, 20));
    jProgressBar1.setFocusable(false);

    jlblTabelaDeLancamentos.setText("Tabela de Lan�amentos");
    jlblTabelaDeLancamentos.setBounds(new Rectangle(23, 192, 137, 15));
    jlblTabelaDeLancamentos.setFont(new java.awt.Font("Dialog", 0, 12));

    jlblTabelaAuxiliarDeLancamentos.setText("Tabela Auxiliar de Lan�amentos");
    jlblTabelaAuxiliarDeLancamentos.setBounds(new Rectangle(19, 314, 199, 15));
    jlblTabelaAuxiliarDeLancamentos.setFont(new java.awt.Font("Dialog", 0, 12));

    jscpTabelaDeLancamentos.setBorder(border4);
    jscpTabelaDeLancamentos.setBounds(new Rectangle(20, 207, 468, 110));
    jscpTabelaDeLancamentos.setFocusable(false);

    jscrpTabelaAuxiliarDeLancamentos.setBorder(border5);
    jscrpTabelaAuxiliarDeLancamentos.setBounds(new Rectangle(20, 329, 468, 110));
    jscrpTabelaAuxiliarDeLancamentos.setFocusable(false);

    jbtnVoltar.setBounds(new Rectangle(557, 228, 73, 25));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);

    jlblSomaDebitos.setText("Soma D�bitos");
    jlblSomaDebitos.setBounds(new Rectangle(527, 295, 94, 15));
    jlblSomaDebitos.setFont(new java.awt.Font("Dialog", 0, 12));
    jlblSomaCreditos.setText("Soma Cr�ditos");
    jlblSomaCreditos.setBounds(new Rectangle(526, 342, 84, 15));
    jlblSomaCreditos.setFont(new java.awt.Font("Dialog", 0, 12));

    jtxfSomaDebitos.setText("Soma D�bitosd");
    jtxfSomaDebitos.setBounds(new Rectangle(527, 312, 135, 21));
    jtxfSomaDebitos.setFocusable(false);
    jtxfSomaDebitos.setBackground(Color.orange);

    jtxfSomaCreditos.setText("Soma Cr�ditos");
    jtxfSomaCreditos.setBounds(new Rectangle(527, 358, 140, 21));
    jtxfSomaCreditos.setFocusable(false);
    jtxfSomaCreditos.setBackground(Color.orange);

    //=======================================================
    m_data = new LancamentosTableData();
    
    m_title = new JLabel(m_data.getTitle(), new ImageIcon("money.gif"), SwingConstants.CENTER);
    m_title.setFont(new Font("Helvetica", Font.PLAIN, 24));
    getContentPane().add(m_title, null); //BorderLayout.NORTH);

    m_table = new JTable();
    m_table.setAutoCreateColumnsFromModel(true); //false); //
    m_table.setFocusable(false);

    //-----------------
    m_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
    m_table.setColumnSelectionAllowed(true);
    //-----------------------

    m_table.setModel(m_data);

    JTableHeader header = m_table.getTableHeader();
    header.setUpdateTableInRealTime(false);

    //.................................
                
    jscpTabelaDeLancamentos.getViewport().setBackground(m_table.getBackground());
    jscpTabelaDeLancamentos.getViewport().add(m_table);
 

    //=======================================================

    //=======================================================
    m_dataLancAux = new LancamauxTableData();
    
    m_titleAux = new JLabel(m_dataLancAux.getTitle(), new ImageIcon("money.gif"), SwingConstants.CENTER);
    m_titleAux.setFont(new Font("Helvetica", Font.PLAIN, 24));
    getContentPane().add(m_titleAux, null); //BorderLayout.NORTH);

    m_tableAux = new JTable();
    m_tableAux.setAutoCreateColumnsFromModel(true); //false); //

    //-----------------
    m_tableAux.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
    m_tableAux.setColumnSelectionAllowed(true);
    m_tableAux.setFocusable(false);
    //-----------------------

    m_tableAux.setModel(m_dataLancAux);

    JTableHeader headerAux = m_tableAux.getTableHeader();
    headerAux.setUpdateTableInRealTime(false);

    jscrpTabelaAuxiliarDeLancamentos.getViewport().setBackground(m_tableAux.getBackground());
    jscrpTabelaAuxiliarDeLancamentos.getViewport().add(m_tableAux);
 

    //=======================================================



    contentPane.add(jtxaRoteiro, null);
    jPanel1.add(jbtnArrependimento, null);
    jPanel1.add(jbtnExcluir, null);
    jPanel1.add(jtxfCodigoNaoPrimeiraFormula, null);
    jPanel1.add(jlblCodigoNao, null);
    jPanel1.add(jlblPrimeiraFormula, null);
    contentPane.add(jtxfSomaCreditos, null);
    contentPane.add(jtxfSomaDebitos, null);
    contentPane.add(jlblSomaDebitos, null);
    contentPane.add(jlblSomaCreditos, null);
    contentPane.add(jtxaArrependimento, null);
    contentPane.add(jProgressBar1, null);
    contentPane.add(jlblTabelaDeLancamentos, null);
    contentPane.add(jscpTabelaDeLancamentos, null);
    //contentPane.add(jscpTabelaDeLancAux, null);
    contentPane.add(jlblTabelaAuxiliarDeLancamentos, null);
    contentPane.add(jscrpTabelaAuxiliarDeLancamentos, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jPanel1, null);

    //this.setVisible(true);

    //..................................................
    jbtnExcluir.addActionListener(new java.awt.event.ActionListener() // Voltar
    {
      public void actionPerformed(ActionEvent ev)
      {
          try {   
              excluir();
          } catch (SQLException ex) {
              Logger.getLogger(ExcluirLancamentoMultiploGui.class.getName()).log(Level.SEVERE, null, ex);
          }
      } 
    });
    //..................................................
    jbtnArrependimento.addActionListener(new java.awt.event.ActionListener() // Voltar
    {
      public void actionPerformed(ActionEvent ev)
      {
         arrependimento();
      } 
    });
    //..................................................
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener() // Voltar
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar();
        //dispose();  //System.exit(0);
      } 
    });

    //.........................................

    //.........................................

    //####################################################

       String strCNPF = "";
       strCNPF = Long.toString(lngCodigoNPF);
       //..........................................................

         strConsultaSQL = "SELECT * from lancamentos where NaoPrimeiraFormula = " + strCNPF.trim();
 
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ExcluirLancamentoMultiploGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));

       //.....................Esvaziar Tabela Auxiliar ......
       ULancamAux  lancamaux  = new ULancamAux();
       UCalamGeral calamgeral = new UCalamGeral();
       int intErro = 0;
       intErro = lancamaux.esvaziarTabelaAuxiliar(); //conn);
       if(intErro > 0)
       {
          JOptionPane.showMessageDialog(ExcluirLancamentoMultiploGui.this, "Erro esvaziando Tabela Auxiliar de Lancamentos\n" + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
          return;
       }
       //....................................................
 
         strConsultaSQLAux = "SELECT * from lancamaux";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_dataLancAux.retrieveDataPCLTD(strConsultaSQLAux, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ExcluirLancamentoMultiploGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         if(conn == null){JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_titleAux.setText(m_dataLancAux.getTitle());
         m_tableAux.tableChanged(new TableModelEvent(m_dataLancAux));

       //...........................................



    NumberFormat nf = NumberFormat.getInstance(); //getCurrencyInstance(); //
    nf.setMinimumFractionDigits(2);   


       dblSomaDebitos  = somarAcumuladoLancamento(1); // 1 = debito, 2 = credito
       dblSomaCreditos = somarAcumuladoLancamento(2);

       jtxfSomaDebitos.setText(nf.format(dblSomaDebitos)); 
       jtxfSomaCreditos.setText(nf.format(dblSomaCreditos)); 

    //####################################################
    jtxfCodigoNaoPrimeiraFormula.setText(Long.toString(lngCodigoNPF) );


    this.setVisible(true);

  } //Fim jbInit

  //Overridden so we can exit when window is closed
  protected void processWindowEvent(WindowEvent e) 
  {
    super.processWindowEvent(e);
    if (e.getID() == WindowEvent.WINDOW_CLOSING) 
    {
      dispose();  //System.exit(0);
    }
  }

  //--------------------------------------------------------
  public double somarAcumuladoLancamento(int intDebitoOuCredito) // 1 = debito, 2 = credito
  {
      double dblSomaAcumulada = 0;

      //public Double getVALORDEBITO() 
      //public Double getVALORCREDITO()

  //protected JTable m_table;
  //protected LancamentosTableData m_data;


         Enumeration enumer = m_data.getElementos(); 
         int    intClave    =  0; 
         String strclave    = "";
         //...............................................

         UCalamGeral calamGeral = new UCalamGeral();

         //----------------------------------------------
         int intIteracoes = 0; 
         while(enumer.hasMoreElements())
         {
           enumer.nextElement();
           LancamentosData ln = (LancamentosData)m_data.getPosicaoAt(intIteracoes); 

           //if(ln.getCLAVE().intValue()  ==  intClave ) 
 //          if(ln.getNAOPRIMEIRAFORMULA().doubleValue() > 0)
 //          {
 //            switch(intDebitoOuCredito)
 //            {
 //               case 1:
////                 dblSomaAcumulada = dblSomaAcumulada + ln.getVALORDEBITO().doubleValue();
//                  break;
//                case 2:
// //                 dblSomaAcumulada = dblSomaAcumulada + ln.getVALORCREDITO().doubleValue();
//                  break;
//                default:
//                  JOptionPane.showMessageDialog(ExcluirLancamentoMultiploGui.this, "Erro Fatal na Soma " + intDebitoOuCredito  , "Mensagem", JOptionPane.ERROR_MESSAGE);
                  return 0;
//             }
//           }

//           intIteracoes += 1;
         }
         //...............................................
         //} 
         //..............................................

         return dblSomaAcumulada;
  }
  //-------------------------------------------------------------------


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
          ExcluirLancamentoMultiploGui d = new ExcluirLancamentoMultiploGui(f, "Excluir Lancamento Multiplo", "Versao JDialog", 10);  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

    //ExcluirLancamentoMultiploGui frame = new ExcluirLancamentoMultiploGui(10);
    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //frame.setVisible(true);
  }

  //==================================================================================
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 
       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if(
             aComponent.equals(jtxfSomaDebitos)                  ||
             aComponent.equals(jtxfSomaCreditos)                 ||
             aComponent.equals(jtxfCodigoNaoPrimeiraFormula)     ||
             aComponent.equals(jtxaRoteiro)                      ||
             aComponent.equals(jtxaArrependimento)               ||
             aComponent.equals(jbtnExcluir)                      ||
             aComponent.equals(jbtnArrependimento)               ||
             aComponent.equals(jbtnVoltar)                       ||
             aComponent.equals(jscpTabelaDeLancamentos)          ||
             aComponent.equals(jscrpTabelaAuxiliarDeLancamentos) ||
             aComponent.equals(jProgressBar1) 
          )
        {
           return ExcluirLancamentoMultiploGui.this;
        } 
        return ExcluirLancamentoMultiploGui.this;
     } 

/* ottto
  jtxfSomaDebitos
  jtxfSomaCreditos
  jtxfCodigoNaoPrimeiraFormula

  jtxaRoteiro
  jtxaArrependimento

  jbtnExcluir
  jbtnArrependimento
  jbtnVoltar

  jscpTabelaDeLancamentos
  jscrpTabelaAuxiliarDeLancamentos

  jProgressBar1

*/

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
         if(
             aComponent.equals(jtxfSomaDebitos)                  ||
             aComponent.equals(jtxfSomaCreditos)                 ||
             aComponent.equals(jtxfCodigoNaoPrimeiraFormula)     ||
             aComponent.equals(jtxaRoteiro)                      ||
             aComponent.equals(jtxaArrependimento)               ||
             aComponent.equals(jbtnExcluir)                      ||
             aComponent.equals(jbtnArrependimento)               ||
             aComponent.equals(jbtnVoltar)                       ||
             aComponent.equals(jscpTabelaDeLancamentos)          ||
             aComponent.equals(jscrpTabelaAuxiliarDeLancamentos) ||
             aComponent.equals(jProgressBar1) 
          )
        {
           return ExcluirLancamentoMultiploGui.this;
        } 
        return ExcluirLancamentoMultiploGui.this;
     }
     public Component getDefaultComponent(Container focusCycleRoot) 
     {
       return ExcluirLancamentoMultiploGui.this;
     } 
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return ExcluirLancamentoMultiploGui.this; 
     }
     public Component getFirstComponent(Container focusCycleRoot) 
     { 
       return ExcluirLancamentoMultiploGui.this;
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
              keyCode == KeyEvent.VK_F2)  {arrependimento();} 
      else if(keyCode == KeyEvent.VK_F4)  {voltar()        ;}
      else if(keyCode == KeyEvent.VK_F9)  {try {
          excluir()       ;
          } catch (SQLException ex) {
              Logger.getLogger(ExcluirLancamentoMultiploGui.class.getName()).log(Level.SEVERE, null, ex);
          }
}
      else if(keyCode == KeyEvent.VK_F12) {focalizarCNPF() ;}
    }
    public void keyReleased(KeyEvent event)
    {
    }
    public void keyTyped(KeyEvent event)
    {
    }
  } //Fim class KeyHandler


//  jbtnArrependimento  F2
//  jbtnVoltar          F4 
//  jbtnExcluir         F9


  //-------------------------------------------------------------------
  //                  F2
  public void arrependimento()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F2" );
    if(intArrependimento == 0)
    {
      intArrependimento = 1;
      jtxaArrependimento.setForeground(Color.blue);
      jtxaArrependimento.setText("Aperte o bot�o Arrependimento F2"); 
    }
    else
    { 
      intArrependimento = 0; 
      jtxaArrependimento.setForeground(Color.red);
      jtxaArrependimento.setText(
      //"\n"                                 +
      " Em caso de Arrependimento:\n"      +
      " V� para Importacao->Lancamentos\n" +
      " e Execute:\n"                      +
      //"\n"                                 +
      " 1. VERIFICAR DADOS IMPORTADOS\n"   +
      //"\n"                                 +
      " 2. TRANSFERIR\n"                   +
      //"\n"                                 +
      " Nota: Isto s� pode ser feito\n"    +
      " enquanto a Tabela Auxiliar de\n"   +
      " Lancamentos contiver os dados!\n" );
    }
  }
  //-------------------------------------------------------------------
  //  jbtnVoltar               F4
  public void voltar()
  {
    dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //-------------------------------------------------------------------
  //  Excluir        F9
  public void excluir() throws SQLException
  {
    double dblDiferenca = 0;
    int intErro = 0;
    UCalamGeral calamGeral = new UCalamGeral();

    if(calamGeral.verSeStringSoTemNumeros(jtxfCodigoNaoPrimeiraFormula.getText()) == true)
    {
    }
    else
    {
      JOptionPane.showMessageDialog(ExcluirLancamentoMultiploGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
      return;
    }
    // ----------- Verificar se soma debito igual soma credito ---------
    String strSomaDebitos  = "";
    String strSomaCreditos = ""; 

    strSomaDebitos  = calamGeral.converterVirgulaParaPontoEmValorMonetarioExcluindoPontosSeparadores(jtxfSomaDebitos.getText().trim());
    strSomaCreditos = calamGeral.converterVirgulaParaPontoEmValorMonetarioExcluindoPontosSeparadores(jtxfSomaCreditos.getText().trim());

    dblDiferenca = Double.parseDouble(strSomaDebitos.trim()) - Double.parseDouble(strSomaCreditos.trim());

    if(dblDiferenca > 0 || dblDiferenca < 0)
    {
      JOptionPane.showMessageDialog(ExcluirLancamentoMultiploGui.this, "A soma dos D�bitos " + jtxfSomaDebitos.getText().trim() + "/n� diferente da soma dos Cr�ditos " + jtxfSomaCreditos.getText().trim(), "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    // ----------- Confirmar exclusao ----------------------------------
    if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
           "Deseja mesmo excluir?",
            null, //BOX_TITLE,
            JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
    {
       return;
    }
    //--------------------- Copiar para Lancamaux --------------------
    ULancamAux lancamaux = new ULancamAux();
    String strCodigoNPF  = "";
    strCodigoNPF = Long.toString(lngCodigoNPF).trim(); 
    intErro = lancamaux.copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(conn, strCodigoNPF);
    if(intErro > 0)
    {
      JOptionPane.showMessageDialog(ExcluirLancamentoMultiploGui.this, "Erro ao tentar copiar Lan�amento M�ltiplo a ser Excluido/npara a Tabela Auxiliar de Lancamentos\n" + calamGeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    //--------------------- Excluir Lancamento Multiplo --------------
    ULancamentos lancamentos = new ULancamentos();
    intErro = lancamentos.excluirUmLancamentoMultiploDeLancamentos(conn, strCodigoNPF);
    if(intErro > 0)
    {
      JOptionPane.showMessageDialog(ExcluirLancamentoMultiploGui.this, "Erro ao tentar copiar Lan�amento M�ltiplo a ser Excluido/npara a Tabela Auxiliar de Lancamentos\n" + calamGeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    //--------------------- refrescar tela ----------------------------
    //....................................................
    strConsultaSQLAux = "SELECT * from lancamaux";
    setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
    try
    {
      m_dataLancAux.retrieveDataPCLTD(strConsultaSQLAux, conn);
    }
    catch(Exception ex)
    {
      JOptionPane.showMessageDialog(ExcluirLancamentoMultiploGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    if(conn == null){JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
    setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
    m_titleAux.setText(m_dataLancAux.getTitle());
    m_tableAux.tableChanged(new TableModelEvent(m_dataLancAux));
   //...........................................



  }
  //-------------------------------------------------------------------
  //                     F12
  public void focalizarCNPF()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F12" );
    jtxfCodigoNaoPrimeiraFormula.requestFocus();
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
