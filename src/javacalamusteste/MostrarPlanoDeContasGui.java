package javacalamusteste;

//package javacalamteste;   //23-01-2006 Dialog

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

import java.util.*;
import java.io.*;
import java.text.*;
import java.util.Date;
import java.sql.*;

import javax.swing.event.*;
import javax.swing.table.*;

//import javax.swing.UIManager;

//..............................



/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 public class MostrarPlanoDeContasGui extends JFrame
   private void jbInit() throws Exception
   protected void processWindowEvent(WindowEvent e)
   public static void main(String argv[])                   // m_data <- Class PlanoDeContasTableData 
   public void retrieveDataPC()                             -> m_data.retrieveDataPCLTD(strConsultaSQL);
   void jbtnExecutarPesquisa_actionPerformed(ActionEvent e) -> retrieveDataPC()
   void jbtnVoltar_actionPerformed(ActionEvent e)   
   //void jbtnCarregar_actionPerformed(ActionEvent e)         -> m_data.retrieveDataPCLTD(strConsultaSQL)
   void jbtnCodigoReduzido_actionPerformed(ActionEvent e)   -> m_data.retrieveDataPCLTD(strConsultaSQL)
   void jbtnOrdemAlfabetica_actionPerformed(ActionEvent e)  -> m_data.retrieveDataPCLTD(strConsultaSQL)
   void jbtnCodigoContabil_actionPerformed(ActionEvent e)   -> m_data.retrieveDataPCLTD(strConsultaSQL);

 class ActionListener implements java.awt.event.ActionListener 



 */

public class MostrarPlanoDeContasGui extends JDialog //JFrame
{

  int intPosicao = 0;

  protected JTable m_table;
  //protected PlanoDeContasTableData m_data;
  PlanoDeContasTableData m_data;
  protected JLabel m_title;

  String strConsultaSQL;
  protected String strLinhaSQL = "";

  JPanel contentPane;
  JPanel jPanel1 = new JPanel();
  JPanel jPanel2 = new JPanel();
  JScrollPane jscrollpps = new JScrollPane();
  Border border1;
  TitledBorder titledBorder1;
  Border border2;
  TitledBorder titledBorder2;
  JButton jbtnCodigoReduzido    = new JButton();
  JButton jbtnCodigoContabil    = new JButton();
  JButton jbtnOrdemAlfabetica   = new JButton();
  JTextField jtxfTextoPesquisar = new JTextField();

  JRadioButton jrbtnNoNomeDaConta    = new JRadioButton();
  JRadioButton jrbtnNoCodigoReduzido = new JRadioButton();
  JRadioButton jrbtnNoCodigoContabil = new JRadioButton();

  final ButtonGroup group            = new ButtonGroup();

  JButton jbtnExecutarPesquisa = new JButton();
  JButton jbtnVoltar   = new JButton();
  JLabel jlblHome      = new JLabel();
  JLabel jlbPgDwn      = new JLabel();
  JLabel jlblPgUp      = new JLabel();
  JLabel jlblEnd       = new JLabel();
  JButton jbtnInicio   = new JButton();
  JButton jbtnAnterior = new JButton();
  JButton jbtnSeguinte = new JButton();
  JButton jbtnFim      = new JButton();
  //JButton jbtnCarregar = new JButton();

//public class EscolherNoNomeDaConta extends AbstractAction 
//public class EscolherCodigoReduzido extends AbstractAction 
//public class EscolherCodigoContabil extends AbstractAction 

  private Action EscolherNoNomeDaConta  = new EscolherNoNomeDaConta();
  private Action EscolherCodigoReduzido = new EscolherCodigoReduzido();
  private Action EscolherCodigoContabil = new EscolherCodigoContabil(); 

  static MyOwnFocusTraversalPolicy newPolicy; 
  //private Action GravarSemRegistrosExcluidos = new GravarSemRegistrosExcluidos();

  Connection conn = null;
  String strMensagem = "";

  //--------------------------------------
  public MostrarPlanoDeContasGui(Frame f, String title, String message)
  {
     super(f, title, true);
     strMensagem = message;
     executarMostrarPlanoDeContasGui(conn);
  }
  //--------------------------------------------------
  public MostrarPlanoDeContasGui(Frame f, String title, String message, Connection con)
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarMostrarPlanoDeContasGui(conn);
  }
  //--------------------------------------------------
  public MostrarPlanoDeContasGui(JDialog f, String title, String message, Connection con)
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarMostrarPlanoDeContasGui(conn);
  }
    //--------------------------------------------------
  public MostrarPlanoDeContasGui(JDialog f, String title, String message)
  {
     super(f, title, true);
     strMensagem = message;
     //conn = con;
     executarMostrarPlanoDeContasGui(conn);
  }
	//$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$
  // --- MÉTODO CORRIGIDO ---
public void executarMostrarPlanoDeContasGui(Connection con)
  { 
    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    newPolicy = new MyOwnFocusTraversalPolicy();

    KeyHandler listener = new KeyHandler();
    this.addKeyListener(listener);
    this.setFocusable(true);  

    try 
    {
      // 1. PRIMEIRO: Garantir a conexão (Centralizado no SelectApp)
      this.conn = con;
      if (this.conn == null) {
          // Chama o método que centraliza o SQLite
          this.conn = SelectApp.connect(); 
      }

      // 2. CONFIGURAÇÕES DE FOCO
      Set forwardKeys = getFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
      Set newForwardKeys = new HashSet(forwardKeys);
      newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
      setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
      this.setFocusTraversalPolicy(newPolicy);
      
      // 3. INICIALIZA COMPONENTES (jbInit)
      jbInit();

      // 4. A SOLUÇÃO DE ONTEM: Envolver a carga de dados no invokeLater
      // Isso evita que a thread de UI tente ler o banco enquanto ele ainda está abrindo
      SwingUtilities.invokeLater(new Runnable() {
        public void run() {
          if (conn != null) {
              strConsultaSQL = "SELECT * from planodecontas";
              setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
              try {
                // Carrega os dados na tabela
                m_data.retrieveDataPCLTD(strConsultaSQL, conn);
                
                // Atualiza o título e a interface
                m_title.setText(m_data.getTitle());
         ///       m_table.tableChanged(new TableModelEvent(m_data));
              } catch (Exception ex) {
                JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, 
                    "Erro ao carregar dados: \n" + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
              } finally {
                setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
              }
          } else {
              // Se chegar aqui sem conexão, avisa o usuário
              JOptionPane.showMessageDialog(null, "Banco de dados não encontrado ou inacessível.");
          }
        }
      });
    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  }

	//##################################################################

  //--------------------------------------------------
  /*
  public void executarMostrarPlanoDeContasGui(Connection con)
  { 
    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    newPolicy = new MyOwnFocusTraversalPolicy();

    KeyHandler listener = new KeyHandler();
    this.addKeyListener(listener);
    this.setFocusable(true);  

    try 
    {
      //conn = con;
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

        //JOptionPane.showMessageDialog(null, "Erro na conex�o com o Banco de Dados" , "Error", JOptionPane.ERROR_MESSAGE);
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

      //.............................

      //   strConsultaSQL = "SELECT * from planodecontas";
      //   setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
      //   try
      //   {
      //     m_data.retrieveDataPCLTD(strConsultaSQL, conn);
      //   }
      //   catch(Exception ex)
      //   {
      //     JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
      //   }
      //   setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
      //   //JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "Ponto 3" , "Error", JOptionPane.ERROR_MESSAGE);
      //   m_title.setText(m_data.getTitle());
      //   m_table.tableChanged(new TableModelEvent(m_data));
         //.............................
         strConsultaSQL = "SELECT * from planodecontas";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         //JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "Ponto 3" , "Error", JOptionPane.ERROR_MESSAGE);

         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));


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
  */
  //-------------------------------------------------------



  //Component initialization
  private void jbInit() throws Exception
  {
    contentPane   = (JPanel) this.getContentPane();

    border1       = BorderFactory.createLineBorder(Color.black,1); //2);
 // titledBorder1 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Pesquisar ");
    titledBorder1 = new TitledBorder(border1, " Pesquisar F12 ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    //-------------------------------------------------------------------------------------
    border2       = BorderFactory.createLineBorder(Color.black,1); //  2);
//    titledBorder2 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Ordenar por ");
    titledBorder2 = new TitledBorder(border2, " Ordenar por ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    contentPane.setLayout(null);
    this.setSize(new Dimension(694, 438));
    this.setTitle("Mostrar Plano de Contas 23-01-2006 Dialog");
    //............................................
    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    Dimension frameSize  = this.getSize();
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
    jPanel1.setBorder(titledBorder1);
    jPanel1.setBounds(new Rectangle(32, 17, 318, 207));
    jPanel1.setLayout(null);
    jPanel2.setBorder(titledBorder2);
    jPanel2.setBounds(new Rectangle(361, 15, 202, 164));
    jPanel2.setLayout(null);
    jscrollpps.setBorder(BorderFactory.createLineBorder(Color.black));
    jscrollpps.setBounds(new Rectangle(31, 237, 640, 114));
    jscrollpps.setFocusable(false);

    jbtnCodigoReduzido.setBounds(new Rectangle(16, 28, 157, 27));
    jbtnCodigoReduzido.setMargin(new Insets(2, 1, 2, 1));
    jbtnCodigoReduzido.setText("Codigo Reduzido F5");
    jbtnCodigoReduzido.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jbtnCodigoReduzido_actionPerformed(e);
      }
    });
    jbtnCodigoReduzido.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnCodigoReduzido.setFocusable(false);

    jbtnCodigoContabil.setBounds(new Rectangle(18, 71, 157, 27));
    jbtnCodigoContabil.setMargin(new Insets(2, 1, 2, 1));
    jbtnCodigoContabil.setText("Codigo Contabil F6");
    jbtnCodigoContabil.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jbtnCodigoContabil_actionPerformed(e);
      }
    });
    jbtnCodigoContabil.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnCodigoContabil.setFocusable(false);

    jbtnOrdemAlfabetica.setBounds(new Rectangle(20, 115, 158, 25));
    jbtnOrdemAlfabetica.setMargin(new Insets(2, 1, 2, 1));
    jbtnOrdemAlfabetica.setText("Ordem Alfabetica F7");
    jbtnOrdemAlfabetica.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jbtnOrdemAlfabetica_actionPerformed(e);
      }
    });
    jbtnOrdemAlfabetica.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnOrdemAlfabetica.setFocusable(false);

    jtxfTextoPesquisar.setText(""); //TextoPesquisar");
    jtxfTextoPesquisar.setBounds(new Rectangle(20, 26, 274, 25));

    jrbtnNoNomeDaConta = new JRadioButton(EscolherNoNomeDaConta);      
    jrbtnNoNomeDaConta.setMargin(new Insets(2, 1, 2, 1));
    jrbtnNoNomeDaConta.setSelected(true);
    //jrbtnNoNomeDaConta.setText("No Nome da Conta");
    jrbtnNoNomeDaConta.setBounds(new Rectangle(24, 71, 124, 31));
    jrbtnNoNomeDaConta.setFont(new java.awt.Font("Dialog", 0, 11)); //12));
    jrbtnNoNomeDaConta.setFocusable(false);

    jrbtnNoCodigoReduzido = new JRadioButton(EscolherCodigoReduzido);
    jrbtnNoCodigoReduzido.setMargin(new Insets(2, 1, 2, 1));
    jrbtnNoCodigoReduzido.setText("No Codigo Reduzido");
    jrbtnNoCodigoReduzido.setBounds(new Rectangle(22, 117, 124, 24));
    jrbtnNoCodigoReduzido.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnNoCodigoReduzido.setFocusable(false);
    //
    jrbtnNoCodigoContabil = new JRadioButton(EscolherCodigoContabil);
    jrbtnNoCodigoContabil.setMargin(new Insets(2, 1, 2, 1));
    jrbtnNoCodigoContabil.setText("No Codigo Contabil");
    jrbtnNoCodigoContabil.setBounds(new Rectangle(21, 157, 128, 24));
    jrbtnNoCodigoContabil.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnNoCodigoContabil.setFocusable(false);
    //
    jbtnExecutarPesquisa.setBounds(new Rectangle(163, 110, 135, 29));
    jbtnExecutarPesquisa.setMargin(new Insets(2, 1, 2, 1));
    jbtnExecutarPesquisa.setText("Executar Pesquisa F8");
    jbtnExecutarPesquisa.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jbtnExecutarPesquisa_actionPerformed(e);
      }
    });
    jbtnExecutarPesquisa.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnExecutarPesquisa.setFocusable(false);
    //
    jbtnVoltar.setBounds(new Rectangle(572, 94, 96, 25));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.addActionListener(new ActionListener(this));
    //............
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {
        jbtnVoltar_actionPerformed(e);
      }
    });
    //...............
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnVoltar.setFocusable(false);
    //
    jlblHome.setText("Home");
    jlblHome.setBounds(new Rectangle(377, 180, 34, 15));
    jlblHome.setFont(new java.awt.Font("Dialog", 0, 11));
    //
    jlbPgDwn.setText("PgDwn");
    jlbPgDwn.setBounds(new Rectangle(457, 182, 47, 15));
    jlbPgDwn.setFont(new java.awt.Font("Dialog", 0, 11));
    //
    jlblPgUp.setText("PgUp");
    jlblPgUp.setBounds(new Rectangle(535, 183, 34, 15));
    jlblPgUp.setFont(new java.awt.Font("Dialog", 0, 11)); 
    //
    jlblEnd.setText("End");
    jlblEnd.setBounds(new Rectangle(603, 182, 34, 15));
    jlblEnd.setFont(new java.awt.Font("Dialog", 0, 11));
    //
    jbtnInicio.setBounds(new Rectangle(377, 200, 44, 25));
    jbtnInicio.setMargin(new Insets(2, 1, 2, 1));
    jbtnInicio.setText("<<");
    jbtnInicio.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnInicio.setFocusable(false);
    //
    jbtnAnterior.setBounds(new Rectangle(455, 201, 42, 25));
    jbtnAnterior.setMargin(new Insets(2, 1, 2, 1));
    jbtnAnterior.setText("<");
    jbtnAnterior.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnAnterior.setFocusable(false);
    //
    jbtnSeguinte.setBounds(new Rectangle(535, 203, 40, 25));
    jbtnSeguinte.setMargin(new Insets(2, 1, 2, 1));
    jbtnSeguinte.setText(">");
    jbtnSeguinte.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnSeguinte.setFocusable(false);
    //
    jbtnFim.setBounds(new Rectangle(608, 201, 36, 25));
    jbtnFim.setMargin(new Insets(2, 1, 2, 1));
    jbtnFim.setText(">>");
    jbtnFim.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnFim.setFocusable(false);
    //
    //jbtnCarregar.setBounds(new Rectangle(577, 24, 99, 26));
    //jbtnCarregar.setMargin(new Insets(2, 1, 2, 1));
    //jbtnCarregar.setText("Carregar");
    //jbtnCarregar.addActionListener(new java.awt.event.ActionListener()
    //{
    //  public void actionPerformed(ActionEvent e)
    //  {
    //    jbtnCarregar_actionPerformed(e);
    //  }
    //});

    jPanel2.add(jbtnCodigoReduzido, null);
    jPanel2.add(jbtnCodigoContabil, null);
    jPanel2.add(jbtnOrdemAlfabetica, null);
    //contentPane.add(jbtnCarregar, null);
    //
    contentPane.add(jbtnSeguinte, null);
    contentPane.add(jlblPgUp, null);
    contentPane.add(jlblEnd, null);
    contentPane.add(jbtnAnterior, null);
    contentPane.add(jlbPgDwn, null);
    contentPane.add(jbtnInicio, null);
    contentPane.add(jbtnFim, null);
    contentPane.add(jlblHome, null);
    contentPane.add(jPanel1, null);
    contentPane.add(jscrollpps, null);
    jPanel1.add(jtxfTextoPesquisar, null);
    jPanel1.add(jbtnExecutarPesquisa, null);
    jPanel1.add(jrbtnNoNomeDaConta, null);
    jPanel1.add(jrbtnNoCodigoReduzido, null);
    jPanel1.add(jrbtnNoCodigoContabil, null);
    //
    
    jrbtnNoNomeDaConta.setActionCommand("nome");
    jrbtnNoCodigoReduzido.setActionCommand("reduzido");
    jrbtnNoCodigoContabil.setActionCommand("contabil");

    group.add(jrbtnNoNomeDaConta);
    group.add(jrbtnNoCodigoReduzido);
    group.add(jrbtnNoCodigoContabil);


    group.add(jrbtnNoNomeDaConta);
    group.add(jrbtnNoCodigoReduzido);
    group.add(jrbtnNoCodigoContabil);
    //
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jPanel2, null);
    //
    m_data = new PlanoDeContasTableData();
    //
    m_title = new JLabel(m_data.getTitle(), new ImageIcon("money.gif"), SwingConstants.CENTER);
    m_title.setFont(new Font("Helvetica", Font.PLAIN, 24));
    getContentPane().add(m_title, BorderLayout.NORTH);
    //
    m_table = new JTable();
    m_table.setAutoCreateColumnsFromModel(false); //true); //false); //
    //
    //-----------------
    m_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
    ///m_table.setColumnSelectionAllowed(true);
    m_table.setColumnSelectionAllowed(false) ;
    //-----------------------
    //
    m_table.setModel(m_data);
    //
    //int intK = 0;
    for(int k=0; k< m_data.getColumnCount(); k++)
    {
      DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
      renderer.setHorizontalAlignment(PlanoDeContasTableData.m_columns[k].m_alignment);
      TableColumn column = new TableColumn(k, PlanoDeContasTableData.m_columns[k].m_width, renderer, null);
      m_table.addColumn(column);
      //intK += 1;
    }
    //JOptionPane.showMessageDialog(null,"colunas " + Integer.toString(intK), "Teste"  , JOptionPane.ERROR_MESSAGE);
    //
    JTableHeader header = m_table.getTableHeader();
    header.setUpdateTableInRealTime(false);
    //
    jscrollpps.getViewport().setBackground(m_table.getBackground());
    jscrollpps.getViewport().add(m_table);
    //
    //============================================================
    //.......................................
       jbtnInicio.addActionListener(new java.awt.event.ActionListener()
       {
          public void actionPerformed(ActionEvent evt)
          {
            intPosicao = 0;
            m_data.getPosicaoAt(intPosicao);
            JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            m_table.changeSelection(intPosicao , 0, false, false);
          }
       });
       //=============================================================
       jbtnFim.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent evt)
         {
            intPosicao = m_data.getRowCount() - 1;
            m_data.getPosicaoAt(intPosicao);
            JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            m_table.changeSelection(intPosicao , 0, false, false);
         }
       });
       //==============================================================
       jbtnAnterior.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent evt)
         {
            intPosicao = intPosicao - 1;
            if(intPosicao < 0) {intPosicao = 0;}
            m_data.getPosicaoAt(intPosicao);
            JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            m_table.changeSelection(intPosicao , 0, false, false);
         }
       });
       //=============================================================
       jbtnSeguinte.addActionListener(new java.awt.event.ActionListener()
       {
          public void actionPerformed(ActionEvent evt)
          {
             intPosicao = intPosicao + 1;
             //System.out.println("MostrarPlanoDeContasGui btnSeguinte.addActionListener intPosicao" + intPosicao);
             if(intPosicao >= m_data.getRowCount() ) {intPosicao =m_data.getRowCount() - 1;} 
             m_data.getPosicaoAt(intPosicao);
             JButton button = (JButton)evt.getSource();
             int index = intPosicao; 
             m_table.changeSelection(intPosicao , // int�rowIndex, 
                                   0,             // int�columnIndex,
                                   false,         // boolean�toggle,
                                   false);        // boolean�extend)
          }
        });

    //============================================================

    this.setVisible(true);

  } // fim JInit

  //Overridden so we can exit when window is closed
  protected void processWindowEvent(WindowEvent e)
  {
    super.processWindowEvent(e);
    if (e.getID() == WindowEvent.WINDOW_CLOSING)
    {
      System.exit(0);
    }
  }
  //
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
          MostrarPlanoDeContasGui d = new MostrarPlanoDeContasGui(f, "MostrarPlanoDeContasGui",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

    //MostrarPlanoDeContasGui frame = new MostrarPlanoDeContasGui();
    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //frame.setVisible(true);
  }
  // 
  public void retrieveDataPC()
  {
     Runnable updater = new Runnable()
     {
       public void run()
       {
        //########################################################
        strConsultaSQL = ""; 
        String choice = group.getSelection().getActionCommand();
        //.................................  
        if(choice.equals("nome") == true)
        {
          //strConsultaSQL = "select * from planodecontas where upper(nomedaconta) like upper('%DISP%')";
           strConsultaSQL = "select * from planodecontas where upper(nomedaconta) like upper('%" ;
           strConsultaSQL = strConsultaSQL + jtxfTextoPesquisar.getText() + "%')" ;
        } 
        if(choice.equals("reduzido") == true)
        {
          UCalamGeral calamGeral = new UCalamGeral();
          if(calamGeral.verSeStringSoTemNumeros(jtxfTextoPesquisar.getText()) == true)
          {
          }
          else
          {
            JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
            return;
          }
          strConsultaSQL = "select * from planodecontas where codigoreduzido = " ;
          strConsultaSQL = strConsultaSQL + jtxfTextoPesquisar.getText() ;
        }
        if(choice.equals("contabil") == true)
        {
           strConsultaSQL = "select * from planodecontas where codigodeclassificacao like '";
           strConsultaSQL = strConsultaSQL + jtxfTextoPesquisar.getText() + "%'";
        }
        //.................................
        //JOptionPane.showMessageDialog(null,strConsultaSQL, "Teste"  , JOptionPane.ERROR_MESSAGE);
        
        //########################################################

         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));

         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));

       }

     };

     SwingUtilities.invokeLater(updater);

   }

  //==================================== oottoo
  void jbtnExecutarPesquisa_actionPerformed(ActionEvent e)
   {
     Runnable updater = new Runnable()
     {
       public void run()
       {
         retrieveDataPC();
       }
     };
     SwingUtilities.invokeLater(updater);
   }

  //===================================
  void jbtnVoltar_actionPerformed(ActionEvent e)
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
        dispose();
      }
    };
    SwingUtilities.invokeLater(updater);
  }

  //====================================
  //void jbtnCarregar_actionPerformed(ActionEvent e)
  //{
  //   Runnable updater = new Runnable()
  //   {
  //     public void run()
  //     {
  //       strConsultaSQL = "SELECT * from planodecontas";
  //       setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
  //       try
  //       {
  //         m_data.retrieveDataPCLTD(strConsultaSQL, conn);
  //       }
  //       catch(Exception ex)
  //       {
  //         JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
  //       }
  //       setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
  //       //JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "Ponto 3" , "Error", JOptionPane.ERROR_MESSAGE);
  //       m_title.setText(m_data.getTitle());
  //       m_table.tableChanged(new TableModelEvent(m_data));
  //     }
  //   };
  //   SwingUtilities.invokeLater(updater);
  //}
  //
  void jbtnCodigoReduzido_actionPerformed(ActionEvent e)
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
        strConsultaSQL = "SELECT * from planodecontas order by CODIGOREDUZIDO";
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try
        {
          m_data.retrieveDataPCLTD(strConsultaSQL, conn);
        }
        catch(Exception ex)
        {
          JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));

        m_title.setText(m_data.getTitle());
        m_table.tableChanged(new TableModelEvent(m_data));

      }

    };
    SwingUtilities.invokeLater(updater);
  }
  //
  void jbtnOrdemAlfabetica_actionPerformed(ActionEvent e)
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
        strConsultaSQL = "SELECT * from planodecontas order by NOMEDACONTA";
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try
        {
          m_data.retrieveDataPCLTD(strConsultaSQL, conn);
        }
        catch(Exception ex)
        {
          JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
        m_title.setText(m_data.getTitle());
        m_table.tableChanged(new TableModelEvent(m_data));
      }
    };
    SwingUtilities.invokeLater(updater);
  }
  //
  void jbtnCodigoContabil_actionPerformed(ActionEvent e)
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
        strConsultaSQL = "SELECT * from planodecontas order by CODIGODECLASSIFICACAO";

        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

        try
        {
          m_data.retrieveDataPCLTD(strConsultaSQL, conn);
        }
        catch(Exception ex)
        {
          JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));

        m_title.setText(m_data.getTitle());
        m_table.tableChanged(new TableModelEvent(m_data));

      }

    };

    SwingUtilities.invokeLater(updater);

  }
  //============================================================================
  //public class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 

       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         //...............................................
         if (
             aComponent.equals(jtxfTextoPesquisar)    || 
             aComponent.equals(jrbtnNoNomeDaConta)    || 
             aComponent.equals(jrbtnNoCodigoReduzido) || 
             aComponent.equals(jrbtnNoCodigoContabil) || 
             aComponent.equals(jbtnCodigoReduzido)    || 
             aComponent.equals(jbtnCodigoContabil)    || 
             aComponent.equals(jbtnOrdemAlfabetica)   || 
             aComponent.equals(jbtnExecutarPesquisa)  || 
             aComponent.equals(jbtnVoltar)            || 
             aComponent.equals(jbtnInicio)            || 
             aComponent.equals(jbtnAnterior)          || 
             aComponent.equals(jbtnSeguinte)          || 
             aComponent.equals(jbtnFim)               )
         { 
            return MostrarPlanoDeContasGui.this;
         } 
         //...............................................
         return MostrarPlanoDeContasGui.this;
     } 
//  .jtxfTextoPesquisar

//  .jrbtnNoNomeDaConta
//  .jrbtnNoCodigoReduzido
//  .jrbtnNoCodigoContabil

//  .jbtnCodigoReduzido    F5
//  .jbtnCodigoContabil    F6
//  .jbtnOrdemAlfabetica   F7
//  .jbtnExecutarPesquisa  F8
//  .jbtnVoltar            F4
//  .jbtnInicio            Home
//  .jbtnAnterior          Page Down
//  .jbtnSeguinte          Page Up
//  .jbtnFim               End

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
         //...............................................
         if (
             aComponent.equals(jtxfTextoPesquisar)    || 
             aComponent.equals(jrbtnNoNomeDaConta)    || 
             aComponent.equals(jrbtnNoCodigoReduzido) || 
             aComponent.equals(jrbtnNoCodigoContabil) || 
             aComponent.equals(jbtnCodigoReduzido)    || 
             aComponent.equals(jbtnCodigoContabil)    || 
             aComponent.equals(jbtnOrdemAlfabetica)   || 
             aComponent.equals(jbtnExecutarPesquisa)  || 
             aComponent.equals(jbtnVoltar)            || 
             aComponent.equals(jbtnInicio)            || 
             aComponent.equals(jbtnAnterior)          || 
             aComponent.equals(jbtnSeguinte)          || 
             aComponent.equals(jbtnFim)               )
         { 
            return MostrarPlanoDeContasGui.this;
         } 
         //...............................................
         return MostrarPlanoDeContasGui.this;
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
        return MostrarPlanoDeContasGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return MostrarPlanoDeContasGui.this;
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
       return jtxfTextoPesquisar; 
     }

   }


  //=================================================

  //-----------------------------------------------
//  jtxfTextoPesquisar

//  jrbtnNoNomeDaConta
//  jrbtnNoCodigoReduzido
//  jrbtnNoCodigoContabil

//  jbtnCodigoReduzido    F5
//  jbtnCodigoContabil    F6
//  jbtnOrdemAlfabetica   F7
//  jbtnExecutarPesquisa  F8
//  jbtnVoltar            F4
//  jbtnInicio            Home
//  jbtnAnterior          Page Down
//  jbtnSeguinte          Page Up
//  jbtnFim               End
//  jbtnCarregar         (excluir)


  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if(     keyCode == KeyEvent.VK_F4)        {voltar()            ; }
      else if(keyCode == KeyEvent.VK_F5)        {codigoReduzido() ; }
      else if(keyCode == KeyEvent.VK_F6)        {codigoContabil() ; }
      else if(keyCode == KeyEvent.VK_F7)        {ordemAlfabetica(); }   
      else if(keyCode == KeyEvent.VK_F8)        {retrieveDataPC() ; } //ok
      else if(keyCode == KeyEvent.VK_F12) {focalizarfTextoPesquisar();}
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
  // jtxfTextoPesquisar     F12
  public void focalizarfTextoPesquisar()
  {
     jtxfTextoPesquisar.requestFocus();
  }
  //-------------------------------------------------------------------
  //  jbtnCodigoReduzido    F5
  public void codigoReduzido()
  {
        strConsultaSQL = "SELECT * from planodecontas order by CODIGOREDUZIDO";
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try
        {
          m_data.retrieveDataPCLTD(strConsultaSQL, conn);
        }
        catch(Exception ex)
        {
          JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));

        m_title.setText(m_data.getTitle());
        m_table.tableChanged(new TableModelEvent(m_data));

  }
  //-------------------------------------------------------------------
  //  jbtnCodigoContabil    F6
  public void codigoContabil()
  {
        strConsultaSQL = "SELECT * from planodecontas order by CODIGODECLASSIFICACAO";

        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

        try
        {
          m_data.retrieveDataPCLTD(strConsultaSQL, conn);
        }
        catch(Exception ex)
        {
          JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));

        m_title.setText(m_data.getTitle());
        m_table.tableChanged(new TableModelEvent(m_data));
 
  }
  //-------------------------------------------------------------------
  //  jbtnOrdemAlfabetica   F7
  public void ordemAlfabetica()
  {
        strConsultaSQL = "SELECT * from planodecontas order by NOMEDACONTA";
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try
        {
          m_data.retrieveDataPCLTD(strConsultaSQL, conn);
        }
        catch(Exception ex)
        {
          JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
        m_title.setText(m_data.getTitle());
        m_table.tableChanged(new TableModelEvent(m_data));

  }
  //-------------------------------------------------------------------
  //  jbtnExecutarPesquisa  F8
  //public void executarPesquisa()
  //{
  //
  //}
  //----------------------------------------------------------------
  //  jbtnVoltar              F4
  public void voltar()
  {
         dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //  jbtnInicio              Home
  public void inicio()
  {
    intPosicao = 0;
    m_data.getPosicaoAt(intPosicao);
    //JButton button = (JButton)evt.getSource();
    int index = intPosicao; 
    m_table.changeSelection(intPosicao , 0, false, false);


     /*
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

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
*/
  }
  //----------------------------------------------------------
  //  jbtnSeguinte            Page Up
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



/*
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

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
*/
  }
  //-----------------------------------------------------------
  //  jbtnAnterior            Page Down
  public void anterior()
  {
            intPosicao = intPosicao - 1;
            if(intPosicao < 0) {intPosicao = 0;}
            m_data.getPosicaoAt(intPosicao);
            //JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            m_table.changeSelection(intPosicao , 0, false, false);

/*
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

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
*/
  }
  //-----------------------------------------------------------
  //  jbtnFim                 End
  public void fim()
  {
            intPosicao = m_data.getRowCount() - 1;
            m_data.getPosicaoAt(intPosicao);
            //JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            m_table.changeSelection(intPosicao , 0, false, false);

/*
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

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
*/
  }
  //-----------------------------------------------------------  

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
  //  jrbtnNoNomeDaConta  Alt+N
  public class EscolherNoNomeDaConta extends AbstractAction 
  {
    public EscolherNoNomeDaConta() 
    {
      putValue(NAME, "No Nome da Conta");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_N));
    }
    public void actionPerformed(ActionEvent ae) 
    {    
      //JOptionPane.showMessageDialog(null, "Apertou Alt+M");
    }
  }
  //--------------------------------------------------
  // EscolherCodigoReduzido Alt+R
  public class EscolherCodigoReduzido extends AbstractAction 
  {
    public EscolherCodigoReduzido() 
    {
      putValue(NAME, "No C�digo Reduzido");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_R));
    }
    public void actionPerformed(ActionEvent ae) 
    {    
      //JOptionPane.showMessageDialog(null, "Apertou Alt+C");
    }
  }
  //--------------------------------------------------
  // EscolherCodigoContabil   Alt+C
  public class EscolherCodigoContabil extends AbstractAction 
  {
    public EscolherCodigoContabil() 
    {
      putValue(NAME, "No C�digo Cont�bil");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_C));
    }
    public void actionPerformed(ActionEvent ae) 
    {    
      //JOptionPane.showMessageDialog(null, "Apertou Alt+N");
    }
  }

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



} // fim classe MostrarPlanoDeContas

//
class ActionListener implements java.awt.event.ActionListener 
{
  MostrarPlanoDeContasGui adaptee;

  ActionListener(MostrarPlanoDeContasGui adaptee) 
  {
    this.adaptee = adaptee;
  }
  public void actionPerformed(ActionEvent e) 
  {
    adaptee.jbtnVoltar_actionPerformed(e);
  }
}

