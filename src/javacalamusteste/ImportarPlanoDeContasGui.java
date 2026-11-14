package javacalamusteste;

//ImportarPlanoDeContasGui 23-01-2006 Dialog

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
 */

public class ImportarPlanoDeContasGui extends JDialog //JFrame 
{
  JPanel contentPane;
  JButton jbtnImportarPlanoDeContas = new JButton();
  JButton jbtnVoltar = new JButton();
  JPanel jpnlParametros = new JPanel();
  Border border1;
  TitledBorder titledBorder1;
  JScrollPane jscrollpps = new JScrollPane();
  JButton jbtnImportarParametrosFixos = new JButton();
  JButton jbtnImportarParametrosVariaveis = new JButton();
  Border border2;
  JPanel jpnlNavegar = new JPanel();
  Border border3;
  JButton jbtnInicio = new JButton();
  JButton jbtnAnterior = new JButton();
  JButton jbtnSeguinte = new JButton();
  JButton jbtnFim = new JButton();
  JLabel jlblPlanoDeContas = new JLabel();

  Connection conn = null;
  String strMensagem = "";

  protected JTable m_table;
  protected PlanoDeContasTableData m_data;
  protected JLabel m_title;


  String strConsultaSQL = ""; // = "SELECT * from lancamentos"; 

  static MyOwnFocusTraversalPolicy newPolicy; 

  //================================================
  public ImportarPlanoDeContasGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarImportarPlanoDeContasGui(conn);
  }
  //-----------------------------------------------
  public ImportarPlanoDeContasGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     //conn = con;
     Connection conn = null;
     
     executarImportarPlanoDeContasGui(conn);
  }
  //-----------------------------------------------
  public ImportarPlanoDeContasGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     //conn = con;
     Connection conn = null;
     
     executarImportarPlanoDeContasGui(conn);
  }
  //-----------------------------------------------
  public void executarImportarPlanoDeContasGui(Connection con) 
  {
    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    newPolicy = new MyOwnFocusTraversalPolicy();
    Connection conn = null;
    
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
         conn = SelectApp.connect();
        //ativarConexaoFirebirdLancamentos();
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
      //        System.out.println("1. ExportarGui conn igual null");
      //      }
      //      else
      //      {
      //        System.out.println("2. ExportarGui conn NOT igual null");
      //      }
      //   }
      //   catch(Exception ex) 
      //   {
      //     ex.printStackTrace();
      //   }
      // } 
      // else
      // {
      //   System.out.println("ExportarGui conn conn diferente de null");
      // }  //fim if..else

/*
      //...........................................
         strConsultaSQL = "SELECT * from planodecontas";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         if(conn == null){JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));
      //...........................................
       //.................................................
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

  //=======================================================




  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();

    border1 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Importar tamb�m " ,0,0,new java.awt.Font("Dialog", 0, 11)); 

    border2 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border3 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));

    jbtnImportarPlanoDeContas.setBounds(new Rectangle(50, 53, 212, 35));
    jbtnImportarPlanoDeContas.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnImportarPlanoDeContas.setMargin(new Insets(2, 1, 2, 4));
    jbtnImportarPlanoDeContas.setText("Importar Plano de Contas F8");
    jbtnImportarPlanoDeContas.setFocusable(false); 
    jbtnImportarPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 11));
 
    contentPane.setLayout(null);

    this.setSize(new Dimension(694, 424));
    this.setTitle("Importar Plano de Contas  23-01-2006 Dialog");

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

    //=======================================================
    m_data = new PlanoDeContasTableData();
    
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



    jbtnVoltar.setBounds(new Rectangle(111, 111, 97, 29));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false); 
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));

    jpnlParametros.setBorder(border1);
    jpnlParametros.setBounds(new Rectangle(337, 20, 223, 135));
    jpnlParametros.setLayout(null);

    jscrollpps.setBorder(border2);
    jscrollpps.setBounds(new Rectangle(29, 219, 621, 136));

    jbtnImportarParametrosFixos.setBounds(new Rectangle(19, 33, 183, 25));
    jbtnImportarParametrosFixos.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnImportarParametrosFixos.setMargin(new Insets(2, 1, 2, 1));
    jbtnImportarParametrosFixos.setText("Par�metros Fixos F5");
    jbtnImportarParametrosFixos.setFocusable(false); 
    jbtnImportarParametrosFixos.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnImportarParametrosVariaveis.setBounds(new Rectangle(20, 79, 180, 25));
    jbtnImportarParametrosVariaveis.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnImportarParametrosVariaveis.setMargin(new Insets(2, 1, 2, 1));
    jbtnImportarParametrosVariaveis.setText("Parametros Vari�veis F6");
    jbtnImportarParametrosVariaveis.setFocusable(false); 
    jbtnImportarParametrosVariaveis.setFont(new java.awt.Font("Dialog", 0, 11));

    jpnlNavegar.setBorder(border3);
    jpnlNavegar.setBounds(new Rectangle(449, 176, 200, 41));
    jpnlNavegar.setLayout(null);

    jbtnInicio.setBounds(new Rectangle(12, 7, 36, 25));
    jbtnInicio.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnInicio.setMargin(new Insets(2, 1, 2, 1));
    jbtnInicio.setText("<<");
    jbtnInicio.setFocusable(false); 

    jbtnAnterior.setBounds(new Rectangle(56, 7, 35, 25));
    jbtnAnterior.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnAnterior.setMargin(new Insets(2, 1, 2, 1));
    jbtnAnterior.setText("<");
    jbtnAnterior.setFocusable(false); 

    jbtnSeguinte.setBounds(new Rectangle(102, 7, 37, 25));
    jbtnSeguinte.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnSeguinte.setMargin(new Insets(2, 1, 2, 1));
    jbtnSeguinte.setText(">");
    jbtnSeguinte.setFocusable(false); 

    jbtnFim.setBounds(new Rectangle(148, 7, 40, 25));
    jbtnFim.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnFim.setMargin(new Insets(2, 1, 2, 1));
    jbtnFim.setText(">>");
    jbtnFim.setFocusable(false); 

    jlblPlanoDeContas.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblPlanoDeContas.setText("Plano de Contas");
    jlblPlanoDeContas.setBounds(new Rectangle(32, 202, 203, 15));
    jlblPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 11));

    jpnlParametros.add(jbtnImportarParametrosFixos, null);
    jpnlParametros.add(jbtnImportarParametrosVariaveis, null);
    contentPane.add(jbtnImportarPlanoDeContas, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jscrollpps, null);
    contentPane.add(jpnlNavegar, null);
    jpnlNavegar.add(jbtnInicio, null);
    jpnlNavegar.add(jbtnAnterior, null);
    jpnlNavegar.add(jbtnSeguinte, null);
    jpnlNavegar.add(jbtnFim, null);
    contentPane.add(jpnlParametros, null);
    contentPane.add(jlblPlanoDeContas, null);

    //.......................................
    //this.setVisible(true);

    //=======================================================
/*
    m_data = new PlanoDeContasTableData();
    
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

    //JTableHeader header = m_table.getTableHeader();
    header.setUpdateTableInRealTime(false);

    //.................................
                
    //setJMenuBar(createMenuBar());
    //.................................
    //jscrollpps
    //JScrollPane ps = new JScrollPane();
    jscrollpps.getViewport().setBackground(m_table.getBackground());
    jscrollpps.getViewport().add(m_table);
 
    //getContentPane().add(ps, BorderLayout.CENTER);
*/
    //=======================================================


    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar();
        //dispose();  //System.exit(0);
      }
    });
    //.......................................
    jbtnImportarPlanoDeContas.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        jbtnImportarPlanoDeContas_actionPerformed(ev);
      }
    });
    //.......................................
    jbtnImportarParametrosFixos.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        jbtnImportarParametrosFixos_actionPerformed(ev);
      }
    });
    //.......................................
    jbtnImportarParametrosVariaveis.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        jbtnImportarParametrosVariaveis_actionPerformed(ev);
      }
    });
    //.......................................
    Connection conn = null;
      //...........................................
         strConsultaSQL = "SELECT * from planodecontas";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           conn = SelectApp.connect();  
           m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         if(conn == null){JOptionPane.showMessageDialog(null, "*** PC conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));
      //...........................................
       //.................................................

      this.setVisible(true);


  }  //Fim Init

  //=================================================

  void jbtnImportarPlanoDeContas_actionPerformed(ActionEvent e) 
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
        //- - - - - - - - - - - - - - - - - - - - - - -
        UPlanoContas planocontas = new UPlanoContas();
        ULancamentos lancamentos = new ULancamentos();
        // Verificar de a tabela Lancamentos est� vazia

         //------------------------------
         if(conn == null)
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "conn = null", "Erro", JOptionPane.ERROR_MESSAGE);
         } 
         //-----------------------------
         if(planocontas.contarLinhasTabelaPlanoDeContas(conn) > 0)
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela PlanoDeContas n�o est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela PlanoDeContas est� vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }

         //-----------------------------
         if(lancamentos.contarLinhasTabelaLancamentos(conn) > 0 )
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela PlanoDeContas s� pode receber importa��o\nse a Tabela Lancamentos estiver vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela Lancamentos est� vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }
         //------------------------------------------------------
         try
         {
            planocontas.importarPlanoDeContas(conn);
            //..............................................
            strConsultaSQL = "SELECT * from planodecontas";
            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            try
            {
              m_data.retrieveDataPCLTD(strConsultaSQL, conn);
            }
            catch(Exception ex)
            {
              JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
            if(conn == null)
            {
              JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE);
              return;
            } 
            setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
            //..............................................           
            m_title.setText(m_data.getTitle());
            m_table.tableChanged(new TableModelEvent(m_data));

         }
         catch(Exception ex)
         {
           ex.printStackTrace();
        }

        //- - - - - - - - - - - - - - - - - - - - - - -
      }
    };
    SwingUtilities.invokeLater(updater);
  }
  //=================================================

  void jbtnImportarParametrosFixos_actionPerformed(ActionEvent e) 
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
        //- - - - - - - - - - - - - - - - - - - - - - -
        UParamFix paramfix = new UParamFix();
        ULancamentos lancamentos = new ULancamentos();
        // Verificar de a tabela Lancamentos est� vazia

         //------------------------------
         if(conn == null)
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "conn = null", "Erro", JOptionPane.ERROR_MESSAGE);
         } 
         //-----------------------------
         if(paramfix.contarLinhasTabelaParamFix(conn) > 0)
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela ParametrosFixos n�o est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela ParametrosFixos est� vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }

         //-----------------------------
         if(lancamentos.contarLinhasTabelaLancamentos(conn) > 0 )
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela PlanoDeContas s� pode receber importa��o\nse a Tabela Lancamentos estiver vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela Lancamentos est� vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }
         //------------------------------------------------------
         try
         {
            paramfix.importarParametrosFixos(conn);   
         }
         catch(Exception ex)
         {
           ex.printStackTrace();
        }

        //- - - - - - - - - - - - - - - - - - - - - - -
      }
    };
    SwingUtilities.invokeLater(updater);
  }
  //=================================================

  void jbtnImportarParametrosVariaveis_actionPerformed(ActionEvent e) 
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
        //- - - - - - - - - - - - - - - - - - - - - - -
        UParamVar paramvar = new UParamVar();
        ULancamentos lancamentos = new ULancamentos();
        // Verificar de a tabela Lancamentos est� vazia

         //------------------------------
         if(conn == null)
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "conn = null", "Erro", JOptionPane.ERROR_MESSAGE);
         } 
         //-----------------------------
         if(paramvar.contarLinhasTabelaParamVar() > 0) ///conn
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela ParametrosVariaveis n�o est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela ParametrosVariaveis est� vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }

         //-----------------------------
         if(lancamentos.contarLinhasTabelaLancamentos(conn) > 0 )
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela PlanoDeContas s� pode receber importa��o\nse a Tabela Lancamentos estiver vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela Lancamentos est� vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }
         //------------------------------------------------------
         try
         {
            paramvar.importarParametrosVariaveis(conn);   
         }
         catch(Exception ex)
         {
           ex.printStackTrace();
        }

        //- - - - - - - - - - - - - - - - - - - - - - -
      }
    };
    SwingUtilities.invokeLater(updater);
  } //Fim ImportarParametrosVariaeis
  //=================================================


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
          ImportarPlanoDeContasGui d = new ImportarPlanoDeContasGui(f, "Importar Plano De Contas",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

      //ImportarPlanoDeContasGui frame = new ImportarPlanoDeContasGui();
      //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      //frame.setVisible(true);
  }

  //==================================================================================
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 
       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
        if(
             aComponent.equals(jscrollpps)                      ||  
             aComponent.equals(jbtnVoltar)                      || // F4 
             aComponent.equals(jbtnImportarParametrosFixos)     || // F5
             aComponent.equals(jbtnImportarParametrosVariaveis) || // F6
             aComponent.equals(jbtnImportarPlanoDeContas)       || // F8
             aComponent.equals(jbtnInicio)                      || // Home
             aComponent.equals(jbtnAnterior)                    || // PageDown
             aComponent.equals(jbtnSeguinte)                    || // PageUp
             aComponent.equals(jbtnFim)                            // End
          )
        {
           return ImportarPlanoDeContasGui.this;
        } 
        return ImportarPlanoDeContasGui.this;
     } 

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
        if(
             aComponent.equals(jscrollpps)                      ||  
             aComponent.equals(jbtnVoltar)                      || // F4 
             aComponent.equals(jbtnImportarParametrosFixos)     || // F5
             aComponent.equals(jbtnImportarParametrosVariaveis) || // F6
             aComponent.equals(jbtnImportarPlanoDeContas)       || // F8
             aComponent.equals(jbtnInicio)                      || // Home
             aComponent.equals(jbtnAnterior)                    || // PageDown
             aComponent.equals(jbtnSeguinte)                    || // PageUp
             aComponent.equals(jbtnFim)                            // End
          )
        {
           return ImportarPlanoDeContasGui.this;
        } 
        return ImportarPlanoDeContasGui.this;
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
       return ImportarPlanoDeContasGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return ImportarPlanoDeContasGui.this; 
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
         return ImportarPlanoDeContasGui.this;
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
                keyCode == KeyEvent.VK_F4)        {voltar()                     ; }                     
        else if(keyCode == KeyEvent.VK_F5)        {importarParametrosFixos()    ; }    
        else if(keyCode == KeyEvent.VK_F6)        {importarParametrosVariaveis(); }
        else if(keyCode == KeyEvent.VK_F8)        {importarPlanoDeContas()      ; }      
        else if(keyCode == KeyEvent.VK_PAGE_UP)   {seguinte()                   ; }
        else if(keyCode == KeyEvent.VK_PAGE_DOWN) {anterior()                   ; }
        else if(keyCode == KeyEvent.VK_HOME)      {inicio()                     ; }
        else if(keyCode == KeyEvent.VK_END)       {fim()                        ; }
    }
    public void keyReleased(KeyEvent event)
    {
    }
    public void keyTyped(KeyEvent event)
    {
    }
  } //Fim class KeyHandler

/*
  jbtnVoltar                      F4 
  jbtnImportarParametrosFixos     F5
  jbtnImportarParametrosVariaveis F6
  jbtnImportarPlanoDeContas       F8
  jbtnInicio                      Home
  jbtnAnterior                    PageDown
  jbtnSeguinte                    PageUp
  jbtnFim                         End
*/


  //-------------------------------------------------------------------
  //  jbtnVoltar          F4
  public void voltar()
  {
    dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //                      F5
  public void importarParametrosFixos()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F5" );

        //- - - - - - - - - - - - - - - - - - - - - - -
        UParamFix paramfix = new UParamFix();
        ULancamentos lancamentos = new ULancamentos();
        // Verificar de a tabela Lancamentos est� vazia

         //------------------------------
         if(conn == null)
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "conn = null", "Erro", JOptionPane.ERROR_MESSAGE);
         } 
         //-----------------------------
         if(paramfix.contarLinhasTabelaParamFix(conn) > 0)
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela ParametrosFixos n�o est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela ParametrosFixos est� vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }

         //-----------------------------
         if(lancamentos.contarLinhasTabelaLancamentos(conn) > 0 )
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela PlanoDeContas s� pode receber importa��o\nse a Tabela Lancamentos estiver vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela Lancamentos est� vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }
         //------------------------------------------------------
         try
         {
            paramfix.importarParametrosFixos(conn);   
         }
         catch(Exception ex)
         {
           ex.printStackTrace();
        }

        //- - - - - - - - - - - - - - - - - - - - - - -


  }
  //-------------------------------------------------------------------  
  //----------------------------------------------------------
  //                      F6
  public void importarParametrosVariaveis()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F6" );

        //- - - - - - - - - - - - - - - - - - - - - - -
        UParamVar paramvar = new UParamVar();
        ULancamentos lancamentos = new ULancamentos();
        // Verificar de a tabela Lancamentos est� vazia

         //------------------------------
         if(conn == null)
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "conn = null", "Erro", JOptionPane.ERROR_MESSAGE);
         } 
         //-----------------------------
         if(paramvar.contarLinhasTabelaParamVar() > 0) ////conn
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela ParametrosVariaveis n�o est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela ParametrosVariaveis est� vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }

         //-----------------------------
         if(lancamentos.contarLinhasTabelaLancamentos(conn) > 0 )
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela PlanoDeContas s� pode receber importa��o\nse a Tabela Lancamentos estiver vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela Lancamentos est� vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }
         //------------------------------------------------------
         try
         {
            paramvar.importarParametrosVariaveis(conn);   
         }
         catch(Exception ex)
         {
           ex.printStackTrace();
        }

        //- - - - - - - - - - - - - - - - - - - - - - -


  }
  //-------------------------------------------------------------------  
  //----------------------------------------------------------
  //                      F8
  public void importarPlanoDeContas()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F8" );
        //- - - - - - - - - - - - - - - - - - - - - - -
        UPlanoContas planocontas = new UPlanoContas();
        ULancamentos lancamentos = new ULancamentos();
        // Verificar de a tabela Lancamentos est� vazia

         //------------------------------
         if(conn == null)
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "conn = null", "Erro", JOptionPane.ERROR_MESSAGE);
         } 
         //-----------------------------
         if(planocontas.contarLinhasTabelaPlanoDeContas(conn) > 0)
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela PlanoDeContas n�o est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela PlanoDeContas est� vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }

         //-----------------------------
         if(lancamentos.contarLinhasTabelaLancamentos(conn) > 0 )
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela PlanoDeContas s� pode receber importa��o\nse a Tabela Lancamentos estiver vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "A Tabela Lancamentos est� vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }
         //------------------------------------------------------
         try
         {
            planocontas.importarPlanoDeContas(conn);
            //..............................................
            strConsultaSQL = "SELECT * from planodecontas";
            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            try
            {
              m_data.retrieveDataPCLTD(strConsultaSQL, conn);
            }
            catch(Exception ex)
            {
              JOptionPane.showMessageDialog(ImportarPlanoDeContasGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
            if(conn == null)
            {
              JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE);
              return;
            } 
            setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
            //..............................................           
            m_title.setText(m_data.getTitle());
            m_table.tableChanged(new TableModelEvent(m_data));

         }
         catch(Exception ex)
         {
           ex.printStackTrace();
        }

        //- - - - - - - - - - - - - - - - - - - - - - -


  }
  //-------------------------------------------------------------------  

  //----------------------------------------------------------
  //  jbtnInicio              Home
  public void inicio()
  {
         //if(intStatus > 0)
         //{
    JOptionPane.showMessageDialog(null,"Apertou Home");
         //  return;
         //}

        //intPosicao = 0;

        //int    intCodRed    =  0; 
        //String strCodRed    = "";
        //String strTipoConta = "";   
        //String strNomeConta = "";

        //...............................................
        //PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao); //m_vector.get(intPosicao);
        //----------------------------------------------
        //jtxfCodRed.setText(strCodRed.valueOf(p.getCodigoReduzido()));
        //jtxfTipoConta.setText(p.getTipoDeConta());                   
        //jtxfCodClassif.setText(p.getCodigoClassificacao());          
        //jtxfNomeConta.setText(p.getNomeDaConta());             
        //...............................................

  }
  //----------------------------------------------------------
  //  jbtnSeguinte            Page Up
  public void seguinte()
  {
         //if(intStatus > 0)
         //{
    JOptionPane.showMessageDialog(null,"Apertou Page Up");
         //  return;
         //}

         //int    intCodRed    =  0; 
         //String strCodRed    = "";
         //String strTipoConta = "";   
         //String strNomeConta = "";
         //...............................................
         //intPosicao = intPosicao + 1;
         //if(intPosicao >= m_dataPC.m_vector.size() ) {intPosicao = m_dataPC.m_vector.size() - 1;}
         //if(intPosicao >= m_dataPC.getRowCount() ) {intPosicao = m_dataPC.getRowCount() - 1;}

         //PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao); //m_vector.get(intPosicao);
         //----------------------------------------------
         //jtxfCodRed.setText(strCodRed.valueOf(p.getCodigoReduzido()));
         //jtxfTipoConta.setText(p.getTipoDeConta());                   
         //jtxfCodClassif.setText(p.getCodigoClassificacao());          
         //jtxfNomeConta.setText(p.getNomeDaConta());             
         //...............................................

  }
  //-----------------------------------------------------------
  //  jbtnAnterior            Page Down
  public void anterior()
  {
         //if(intStatus > 0)
         //{
      JOptionPane.showMessageDialog(null,"Apertou Page Down");
         //  return;
         //}

        //int    intCodRed    =  0; 
        //String strCodRed    = "";
        //String strTipoConta = "";   
        //String strNomeConta = "";
        //...............................................
        //intPosicao = intPosicao - 1;
        //if(intPosicao < 0) {intPosicao = 0;}
        //PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao); //m_vector.get(intPosicao);
        //----------------------------------------------
        //jtxfCodRed.setText(strCodRed.valueOf(p.getCodigoReduzido()));
        //jtxfTipoConta.setText(p.getTipoDeConta());                   
        //jtxfCodClassif.setText(p.getCodigoClassificacao());          
        //jtxfNomeConta.setText(p.getNomeDaConta());             
        //...............................................

  }
  //-----------------------------------------------------------
  //  jbtnFim                 End
  public void fim()
  {
         //if(intStatus > 0)
         //{
           JOptionPane.showMessageDialog(null,"Apertou End");
         //  return;
         //}

        //int    intCodRed    =  0; 
        //String strCodRed    = "";
        //String strTipoConta = "";   
        //String strNomeConta = "";
        //...............................................
        //intPosicao = m_dataPC.getRowCount() - 1; //m_vector.size() - 1;
        //PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao); //m_vector.get(intPosicao);
        //----------------------------------------------
        //jtxfCodRed.setText(strCodRed.valueOf(p.getCodigoReduzido()));
        //jtxfTipoConta.setText(p.getTipoDeConta());                   
        //jtxfCodClassif.setText(p.getCodigoClassificacao());          
        //jtxfNomeConta.setText(p.getNomeDaConta());             
        //...............................................

  }
  //-----------------------------------------------------------  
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
