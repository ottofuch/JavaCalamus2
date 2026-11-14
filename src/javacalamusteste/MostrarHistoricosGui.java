package javacalamusteste;

//MostrarHistoricosGui  //28-09-2005 Dialog

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

//------------------------------

import java.util.*;
import java.io.*;
import java.text.*;
import java.util.Date;
import java.sql.*;


import javax.swing.event.*;
import javax.swing.table.*;


/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0

 public class MostrarHistoricosGui extends JFrame
  public       MostrarHistoricosGui() 
  private void jbInit() throws Exception


*/

public class MostrarHistoricosGui extends JDialog //JFrame
{

  int intPosicao = 0;

  protected JTable m_table;
  protected HistoricosTableData m_data;
  //protected UHistoricos m_data;   //08-06-04
  protected JLabel m_title;

  String strConsultaSQL;

  JPanel contentPane;
  JPanel jpnlProcurar = new JPanel();
  JPanel jPanel1 = new JPanel();
  JPanel jPanel2 = new JPanel();

  Border border1;
  JScrollPane jscrollpps = new JScrollPane();
  Border border2;
  TitledBorder titledBorder1;
  Border border3;
  JTextField jtxfProcurar = new JTextField();

  JRadioButton jrbtNoTextoDoHistorico = new JRadioButton();
  JRadioButton jrbtnNoCodigoDoHistorico = new JRadioButton();

  final ButtonGroup group            = new ButtonGroup();

  JButton jbtnExecutarPesquisa = new JButton();

  Border border4;
  TitledBorder titledBorder2;

  JButton jbtnOrdemNumerica = new JButton();
  JButton jbtnOrdemAlfabetica = new JButton();

  JLabel jlblHome = new JLabel();
  JLabel jlblEnd = new JLabel();

  JButton jbtnInicio = new JButton();
  JButton jbtnFim = new JButton();

  JLabel jlblPgDwn = new JLabel();
  JLabel jlblPgUp = new JLabel();

  JButton jbtnAnterior = new JButton();
  JButton jbtnSeguinte = new JButton();
  JButton jbtnVoltar = new JButton();

  Connection conn = null;
  String strMensagem = "";

  private Action EscolherNoTextoDoHistorico  = new EscolherNoTextoDoHistorico();
  private Action EscolherNoCodigoDoHistorico = new EscolherNoCodigoDoHistorico();


  static MyOwnFocusTraversalPolicy newPolicy; 

  //==========================================================
  //public MostrarHistoricosGui(Frame f, String title, String message) 
  //{
  //   super(f, title, true);
  //   strMensagem = message;
  //   executarMostrarHistoricosGui(conn);
  //}
  //-----------------------------------------------------------
  public MostrarHistoricosGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarMostrarHistoricosGui(conn);
  }
  //-----------------------------------------------------------
  public MostrarHistoricosGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarMostrarHistoricosGui(conn);
  }
  //--------------------------------------------------------------
  public void executarMostrarHistoricosGui(Connection con) 
  {
    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    newPolicy = new MyOwnFocusTraversalPolicy();

    KeyHandler listener = new KeyHandler();
    this.addKeyListener(listener);
    this.setFocusable(true);  

    try
    {
// JOptionPane.showMessageDialog(null, strMensagem);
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
  }

  //===========================================================

  private void jbInit() throws Exception
  {
    contentPane = (JPanel) this.getContentPane();
    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    //...............................................
    border2 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder1 = new TitledBorder(border2," Procurar ");
    titledBorder1 = new TitledBorder(border2, " Procurar F12 ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border3 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    //...............................................
    border4 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder2 = new TitledBorder(border4," Mostrar em");
    titledBorder2 = new TitledBorder(border4, " Mostrar em ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    contentPane.setLayout(null);
    this.setSize(new Dimension(700, 449));
    //this.setSize(new Dimension(758, 449));
    this.setTitle("Mostrar Hist�ricos 28-09-2005 Dialog");


//    titledBorder1 = new TitledBorder(border1, " Pesquisar F12 ",0,0,new java.awt.Font("Dialog", 0, 11)); 

//    //-------------------------------------------------------------------------------------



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



    jpnlProcurar.setBorder(titledBorder1);
    jpnlProcurar.setBounds(new Rectangle(29, 25, 430, 112));
    //jpnlProcurar.setBounds(new Rectangle(29, 25, 496, 112));
    jpnlProcurar.setLayout(null);

    jPanel1.setBorder(titledBorder2);
    jPanel1.setBounds(new Rectangle(479, 31, 185, 109));
    //jPanel1.setBounds(new Rectangle(537, 26, 185, 109));
    jPanel1.setLayout(null);

    jPanel2.setBorder(border1);
    jPanel2.setBounds(new Rectangle(480, 151, 181, 146));
    //jPanel2.setBounds(new Rectangle(545, 156, 173, 146));
    jPanel2.setLayout(null);

    jscrollpps.setBorder(border3);
    jscrollpps.setBounds(new Rectangle(29, 149, 430, 241));
    //jscrollpps.setBounds(new Rectangle(29, 149, 497, 241));

    jtxfProcurar.setText("");
    jtxfProcurar.setBounds(new Rectangle(19, 21, 361, 22));

    jrbtNoTextoDoHistorico = new JRadioButton(EscolherNoTextoDoHistorico);
    jrbtNoTextoDoHistorico.setMargin(new Insets(2, 1, 2, 1));
    jrbtNoTextoDoHistorico.setSelected(true);
    //jrbtNoTextoDoHistorico.setText("no Texto do Hist�rico");
    jrbtNoTextoDoHistorico.setBounds(new Rectangle(15, 55, 164, 23));
    jrbtNoTextoDoHistorico.setFont(new java.awt.Font("Dialog", 0, 12));
    jrbtNoTextoDoHistorico.setFocusable(false);

    jrbtnNoCodigoDoHistorico = new JRadioButton(EscolherNoCodigoDoHistorico);
    jrbtnNoCodigoDoHistorico.setMargin(new Insets(2, 1, 2, 1));
    //jrbtnNoCodigoDoHistorico.setText("no C�digo do Hist�rico");
    jrbtnNoCodigoDoHistorico.setBounds(new Rectangle(15, 77, 134, 23));
    jrbtnNoCodigoDoHistorico.setFont(new java.awt.Font("Dialog", 0, 12));
    jrbtnNoCodigoDoHistorico.setFocusable(false);

    jbtnExecutarPesquisa.setBounds(new Rectangle(248, 58, 154, 29));
    jbtnExecutarPesquisa.setMargin(new Insets(2, 1, 2, 1));
    jbtnExecutarPesquisa.setText("Executar Pesquisa F8");
    jbtnExecutarPesquisa.setFocusable(false);
    jbtnExecutarPesquisa.setFont(new java.awt.Font("Dialog", 0, 12));

    jbtnOrdemNumerica.setBounds(new Rectangle(17, 26, 151, 25));
    jbtnOrdemNumerica.setMargin(new Insets(2, 1, 2, 1));
    jbtnOrdemNumerica.setText("Ordem Num�rica F2");
    jbtnOrdemNumerica.setFocusable(false);
    jbtnOrdemNumerica.setFont(new java.awt.Font("Dialog", 0, 12));

    jbtnOrdemAlfabetica.setBounds(new Rectangle(16, 63, 149, 25));
    jbtnOrdemAlfabetica.setMargin(new Insets(2, 1, 2, 1));
    jbtnOrdemAlfabetica.setText("Ordem Alfab�tica F3");
    jbtnOrdemAlfabetica.setFocusable(false);
    jbtnOrdemAlfabetica.setFont(new java.awt.Font("Dialog", 0, 12));

    jlblHome.setText("Home");
    jlblHome.setBounds(new Rectangle(17, 15, 34, 15));
    jlblHome.setFont(new java.awt.Font("Dialog", 0, 12));

    jlblEnd.setText("End");
    jlblEnd.setBounds(new Rectangle(119, 15, 34, 15));
    jlblEnd.setFont(new java.awt.Font("Dialog", 0, 12));

    jbtnInicio.setBounds(new Rectangle(14, 34, 38, 25));
    jbtnInicio.setMargin(new Insets(2, 1, 2, 1));
    jbtnInicio.setText("<<");
    jbtnInicio.setFocusable(false);
    jbtnInicio.setFont(new java.awt.Font("Dialog", 0, 12));

    jbtnFim.setBounds(new Rectangle(111, 34, 40, 25));
    jbtnFim.setMargin(new Insets(2, 1, 2, 1));
    jbtnFim.setText(">>");
    jbtnFim.setFocusable(false);
    jbtnFim.setFont(new java.awt.Font("Dialog", 0, 12));

    jlblPgDwn.setText("PgDwn");
    jlblPgDwn.setBounds(new Rectangle(44, 73, 45, 15));
    jlblPgDwn.setFont(new java.awt.Font("Dialog", 0, 12));

    jlblPgUp.setText("PgUp");
    jlblPgUp.setBounds(new Rectangle(97, 73, 34, 15));
    jlblPgUp.setFont(new java.awt.Font("Dialog", 0, 12));

    jbtnAnterior.setBounds(new Rectangle(45, 91, 34, 25));
    jbtnAnterior.setMargin(new Insets(2, 1, 2, 1));
    jbtnAnterior.setText("<");
    jbtnAnterior.setFocusable(false);
    jbtnAnterior.setFont(new java.awt.Font("Dialog", 0, 12));

    jbtnSeguinte.setBounds(new Rectangle(93, 91, 38, 25));
    jbtnSeguinte.setMargin(new Insets(2, 1, 2, 1));
    jbtnSeguinte.setText(">");
    jbtnSeguinte.setFocusable(false);
    jbtnSeguinte.setFont(new java.awt.Font("Dialog", 0, 12));

    jbtnVoltar.setBounds(new Rectangle(530, 326, 73, 25));
    //jbtnVoltar.setBounds(new Rectangle(602, 328, 73, 25));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 12));

    contentPane.add(jpnlProcurar, null);
    jpnlProcurar.add(jtxfProcurar, null);
    contentPane.add(jPanel1, null);
    contentPane.add(jPanel2, null);
    contentPane.add(jscrollpps, null);
    jpnlProcurar.add(jrbtnNoCodigoDoHistorico, null);
    jpnlProcurar.add(jrbtNoTextoDoHistorico, null);
    jpnlProcurar.add(jbtnExecutarPesquisa, null);

    jrbtNoTextoDoHistorico.setActionCommand("texto");     
    jrbtnNoCodigoDoHistorico.setActionCommand("codigo");
    jrbtnNoCodigoDoHistorico.setFocusable(false);

    group.add(jrbtNoTextoDoHistorico);
    group.add(jrbtnNoCodigoDoHistorico);


    jPanel1.add(jbtnOrdemNumerica, null);
    jPanel1.add(jbtnOrdemAlfabetica, null);
    jPanel2.add(jlblEnd, null);
    jPanel2.add(jbtnInicio, null);
    jPanel2.add(jbtnAnterior, null);
    jPanel2.add(jbtnFim, null);
    jPanel2.add(jlblHome, null);
    jPanel2.add(jlblPgDwn, null);
    jPanel2.add(jbtnSeguinte, null);
    jPanel2.add(jlblPgUp, null);
    contentPane.add(jbtnVoltar, null);

    //this.setVisible(true);

    //=======================================================

    m_data = new HistoricosTableData();

    m_title = new JLabel(m_data.getTitle(), new ImageIcon("money.gif"), SwingConstants.CENTER);
    m_title.setFont(new Font("Helvetica", Font.PLAIN, 24));

    getContentPane().add(m_title, BorderLayout.NORTH);

    m_table = new JTable();
    m_table.setAutoCreateColumnsFromModel(false); //true); //false); //

    //-----------------
    m_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
    m_table.setColumnSelectionAllowed(true);
    //-----------------------

    m_table.setModel(m_data);


    for(int k=0; k< m_data.getColumnCount(); k++)
    {
      DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
      renderer.setHorizontalAlignment(HistoricosTableData.m_columns[k].m_alignment);
      TableColumn column = new TableColumn(k, HistoricosTableData.m_columns[k].m_width, renderer, null);
      m_table.addColumn(column);
    }

    JTableHeader header = m_table.getTableHeader();
    header.setUpdateTableInRealTime(false);

    //.................................

    jscrollpps.getViewport().setBackground(m_table.getBackground());
    jscrollpps.getViewport().add(m_table);

    //=======================================================


    //-----------------------------------------------------------
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        //dispose(); // System.exit(0); //
        voltar(); 
      }
    });
    //--------------------------------------
    //.......................................
    jbtnExecutarPesquisa.addActionListener( new java.awt.event.ActionListener() // Voltar
    {
      public void actionPerformed(ActionEvent ev)
      {
        retrieveDataHistoricos();
      }
    });
    //.......................................
    jbtnOrdemNumerica.addActionListener( new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent ev)
      {
        ordemNumerica(); 
      }
    });
    //.......................................
    jbtnOrdemAlfabetica.addActionListener( new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent ev)
      {
        ordemAlfabetica();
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

    //============================================================
    //############################################################
         strConsultaSQL = "SELECT * from Historicos";
	SwingUtilities.invokeLater(new Runnable() {
        public void run() {
            try {
                // Verificação de segurança: se a conexão ainda for nula, tentamos ativar
                if (conn == null) {
                    ativarConexaoFirebirdLancamentos();
                }

                if (conn != null) {
                    strConsultaSQL = "SELECT * from Historicos";
                    setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    
                    // Faz a busca usando a conexão garantida
                    m_data.retrieveDataHistoricosLTD(strConsultaSQL, conn);
                    
                    m_title.setText(m_data.getTitle());
                    m_table.tableChanged(new TableModelEvent(m_data));
                    setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                }
            } catch (Exception ex) {
                System.err.println("Erro na carga inicial: " + ex.getMessage());
                setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
            }
        }
    });
/*         
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataHistoricosLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(MostrarHistoricosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));

         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));
*/
    //############################################################

    this.setVisible(true);

  }  // fim Init

  //Overridden so we can exit when window is closed
  protected void processWindowEvent(WindowEvent e)
  {
    super.processWindowEvent(e);
    if (e.getID() == WindowEvent.WINDOW_CLOSING)
    {
      dispose(); //System.exit(0);
    }
  }

//Main method
  //------------------------------------------------------------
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
          MostrarHistoricosGui d = new MostrarHistoricosGui(f, "Mostrar Historicos",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................
    //new MostrarHistoricosGui();
  }

  //......................................
   public void retrieveDataHistoricos()
   {

     Runnable updater = new Runnable()
     {
       public void run()
       {
        strConsultaSQL = ""; 
        String choice = group.getSelection().getActionCommand();
        //.................................  
        if(choice.equals("texto") == true)
        {
           strConsultaSQL = "select * from Historicos where upper(textohistorico) like upper('%" ;
           strConsultaSQL = strConsultaSQL + jtxfProcurar.getText() + "%')" ;
        } 
        //System.out.println("retrieveDataHistoricos() " +  strConsultaSQL);
        if(choice.equals("codigo") == true)
        {
          UCalamGeral calamGeral = new UCalamGeral();
          if(calamGeral.verSeStringSoTemNumeros(jtxfProcurar.getText()) == true)
          {
          }
          else
          {
            JOptionPane.showMessageDialog(MostrarHistoricosGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
            return;
          }
          strConsultaSQL = "select * from Historicos where codigohistorico = " ;
          strConsultaSQL = strConsultaSQL + jtxfProcurar.getText() ;
        }
        //.................................
        //JOptionPane.showMessageDialog(null,strConsultaSQL, "Teste"  , JOptionPane.ERROR_MESSAGE);

         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

         try
         {
           m_data.retrieveDataHistoricosLTD(strConsultaSQL); //, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(MostrarHistoricosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));

         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));
       }
     };
     SwingUtilities.invokeLater(updater);
   }
   //......................................
  //============================================================================

  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 

       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         //...............................................
         if (
             aComponent.equals(jtxfProcurar)             || 
             aComponent.equals(jrbtNoTextoDoHistorico)   || 
             aComponent.equals(jrbtnNoCodigoDoHistorico) || 
             aComponent.equals(jbtnOrdemNumerica)        || 
             aComponent.equals(jbtnOrdemAlfabetica)      || 
             aComponent.equals(jbtnExecutarPesquisa)     || 
             aComponent.equals(jbtnVoltar)               || 
             aComponent.equals(jbtnInicio)               || 
             aComponent.equals(jbtnAnterior)             || 
             aComponent.equals(jbtnSeguinte)             || 
             aComponent.equals(jbtnFim)               )
         { 
            return MostrarHistoricosGui.this;
         } 
         //...............................................
         return MostrarHistoricosGui.this;
     } 

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
         //...............................................
         if (
             aComponent.equals(jtxfProcurar)             || 
             aComponent.equals(jrbtNoTextoDoHistorico)   || 
             aComponent.equals(jrbtnNoCodigoDoHistorico) || 
             aComponent.equals(jbtnOrdemNumerica)        || 
             aComponent.equals(jbtnOrdemAlfabetica)      || 
             aComponent.equals(jbtnExecutarPesquisa)     || 
             aComponent.equals(jbtnVoltar)               || 
             aComponent.equals(jbtnInicio)               || 
             aComponent.equals(jbtnAnterior)             || 
             aComponent.equals(jbtnSeguinte)             || 
             aComponent.equals(jbtnFim)               )
         { 
            return MostrarHistoricosGui.this;
         } 
         //...............................................
         return MostrarHistoricosGui.this;
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
        return MostrarHistoricosGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return jtxfProcurar;
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
       return jtxfProcurar; 
     }

   }


  //=================================================

  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if(     keyCode == KeyEvent.VK_F4)        {voltar()          ; }
      else if(keyCode == KeyEvent.VK_F2)        {ordemNumerica()   ; }   
      else if(keyCode == KeyEvent.VK_F3)        {ordemAlfabetica() ; }
      else if(keyCode == KeyEvent.VK_F8)        {executarPesquisa(); }
      else if(keyCode == KeyEvent.VK_F12) {focalizarTextoPesquisar();}
      else if(keyCode == KeyEvent.VK_PAGE_UP)   {seguinte()        ; }
      else if(keyCode == KeyEvent.VK_PAGE_DOWN) {anterior()        ; }
      else if(keyCode == KeyEvent.VK_HOME)      {inicio()          ; }
      else if(keyCode == KeyEvent.VK_END)       {fim()             ; }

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
  public void focalizarTextoPesquisar()
  {
     jtxfProcurar.requestFocus();
  }
  //-------------------------------------------------------------------
  //  jbtnOrdemNumerica         F2
  public void ordemNumerica()
  {
        //----------------------------------
        strConsultaSQL = "SELECT * from Historicos order by CODIGOHISTORICO";
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try
        {
          m_data.retrieveDataHistoricosLTD(strConsultaSQL); //, conn);
        }
        catch(Exception ex)
        {
          JOptionPane.showMessageDialog(MostrarHistoricosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
        m_title.setText(m_data.getTitle());
        m_table.tableChanged(new TableModelEvent(m_data));
        //---------------------------------
  }
  //----------------------------------------------------------------
  //  jbtnOrdemAlfabetica       F3
  public void ordemAlfabetica()
  {
        //----------------------------------
        strConsultaSQL = "SELECT * from Historicos order by TEXTOHISTORICO";
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try
        {
          m_data.retrieveDataHistoricosLTD(strConsultaSQL); //, conn);
        }
        catch(Exception ex)
        {
          JOptionPane.showMessageDialog(MostrarHistoricosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
        m_title.setText(m_data.getTitle());
        m_table.tableChanged(new TableModelEvent(m_data));
        //---------------------------------
  }
  //----------------------------------------------------------------
  //  jbtnVoltar                F4
  public void voltar()
  {
         dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //  jbtnExecutarPesquisa      F8
  public void executarPesquisa()
  {
     retrieveDataHistoricos();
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
  }
  //-----------------------------------------------------------  

  //====================== Alt + Tecla ==============
  //------------------------------------------------
  //  jrbtnNoNomeDaConta  Alt+T
  public class EscolherNoTextoDoHistorico extends AbstractAction 
  {
    public EscolherNoTextoDoHistorico() 
    {
      putValue(NAME, "No Texto do Hist�rico");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_T));
    }
    public void actionPerformed(ActionEvent ae) 
    {    
      //JOptionPane.showMessageDialog(null, "Apertou Alt+T");
    }
  }
  //--------------------------------------------------
  // EscolherNoCodigoDoHistorico Alt+C
  public class EscolherNoCodigoDoHistorico extends AbstractAction 
  {
    public EscolherNoCodigoDoHistorico() 
    {
      putValue(NAME, "No C�digo do Hist�rico");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_C));
    }
    public void actionPerformed(ActionEvent ae) 
    {    
      //JOptionPane.showMessageDialog(null, "Apertou Alt+C");
    }
  }
  //--------------------------------------------------



  //------------------------------------------------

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



} //Fim classe MostrarHistoricosGui
