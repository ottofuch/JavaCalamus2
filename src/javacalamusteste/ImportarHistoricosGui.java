package javacalamusteste;

//ImportarHistoricosGui 23-01-2006 Dialog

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

public class ImportarHistoricosGui extends JDialog //JFrame 
{
  JPanel contentPane;
  JButton jbtnImportHistoricos = new JButton();
  JButton jbtnVoltar = new JButton();
  JPanel jpnlNavegar = new JPanel();
  Border border1;
  JScrollPane jscrollpps = new JScrollPane();
  Border border2;
  JButton jbtnInicio = new JButton();
  JButton jbtnAnterior = new JButton();
  JButton jbtnSeguinte = new JButton();
  JButton jbtnFim = new JButton();

  String strConsultaSQL = "";

  protected JTable m_table;
  protected HistoricosTableData m_data;
  protected JLabel m_title;

  Connection conn = null;
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy; 

  //====================================
  public ImportarHistoricosGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarImportarHistoricosGui(conn); 
  }
  //---------------------------------------
  public ImportarHistoricosGui(Frame f, String title, String message,Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarImportarHistoricosGui(conn); 
  }
  //-------------------------------------------------------
  //ImportarHistoricosGui(ImportarGui.this, "Importar Historicos", "Versao JDialog",conn);
  //---------------------------------------
  public ImportarHistoricosGui(JDialog f, String title, String message,Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarImportarHistoricosGui(conn); 
  }
  //---------------------------------------
    public ImportarHistoricosGui(JDialog f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarImportarHistoricosGui(conn); 
  }
  //---------------------------------------
    //================ executarImportarHistoricosGui sem con ==================
	public void executarImportarHistoricosGui() 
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
			//--------------------------------------------------------
			Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
			Set newForwardKeys = new HashSet(forwardKeys);
			newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
			setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
			this.setFocusTraversalPolicy(newPolicy);
			//-------------------------------------------------
			jbInit();
			//...........................................
			//.................................................
		}
		catch(Exception e) 
		{
			e.printStackTrace();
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
	}  //Fim executarImportarHistoricosGui sem con
	//========== executarImportarHistoricosGui com con =============================
  public void executarImportarHistoricosGui(Connection con) 
  {
    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    newPolicy = new MyOwnFocusTraversalPolicy();

    KeyHandler listener = new KeyHandler();
    this.addKeyListener(listener);
    this.setFocusable(true);
    con = null;
       //-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
		//------------------------------------
		if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
		else{System.out.println("2. (:-)= Conrexao conn NOT null");}
		//----------------------------------------------------
    conn = konn;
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
      //        System.out.println("1. ImportarPlanoDeContasGui conn igual null");
      //      }
      //      else
      //      {
      //        System.out.println("1. ImportarPlanoDeContasGui conn NOT igual null");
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
      //if(conn == null)
      // {
      //   JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "conn = null", "Error", JOptionPane.ERROR_MESSAGE);
      // }
       //...........................................

/*
       //...........................................
         strConsultaSQL = "SELECT * from historicos";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataHistoricosLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         if(conn == null)
         {
            JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); 
            return;
         } 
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
  } //Fim executarImportarHistoricosGui com con

  //=======================================
  //Component initialization
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();
    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border2 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));

    jbtnImportHistoricos.setBounds(new Rectangle(167, 32, 204, 30));
    jbtnImportHistoricos.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnImportHistoricos.setMargin(new Insets(2, 1, 2, 1));
    jbtnImportHistoricos.setText("Importar Hist�ricos F8");
    jbtnImportHistoricos.setFocusable(false); 
    jbtnImportHistoricos.setFont(new java.awt.Font("Dialog", 0, 11));

    contentPane.setLayout(null);

    this.setSize(new Dimension(561, 424));
    this.setTitle("Importar Historicos 23-01-2006 Dialog");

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
    m_data = new HistoricosTableData();
    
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


    jbtnVoltar.setBounds(new Rectangle(208, 76, 124, 31));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));

    jpnlNavegar.setBorder(border1);
    jpnlNavegar.setBounds(new Rectangle(47, 143, 231, 43));
    jpnlNavegar.setLayout(null);
    jscrollpps.setBorder(border2);
    jscrollpps.setBounds(new Rectangle(44, 188, 457, 166));

    jbtnInicio.setBounds(new Rectangle(15, 9, 40, 25));
    jbtnInicio.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnInicio.setMargin(new Insets(2, 1, 2, 1));
    jbtnInicio.setText("<<");
    jbtnInicio.setFocusable(false);

    jbtnAnterior.setBounds(new Rectangle(71, 9, 41, 25));
    jbtnAnterior.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnAnterior.setMargin(new Insets(2, 1, 2, 1));
    jbtnAnterior.setText("<");
    jbtnAnterior.setFocusable(false);

    jbtnSeguinte.setBounds(new Rectangle(128, 8, 40, 25));
    jbtnSeguinte.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnSeguinte.setMargin(new Insets(2, 1, 2, 1));
    jbtnSeguinte.setText(">");
    jbtnSeguinte.setFocusable(false);

    jbtnFim.setBounds(new Rectangle(180, 8, 37, 25));
    jbtnFim.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnFim.setMargin(new Insets(2, 1, 2, 1));
    jbtnFim.setText(">>");
    jbtnFim.setFocusable(false);

    jpnlNavegar.add(jbtnInicio, null);
    jpnlNavegar.add(jbtnFim, null);
    jpnlNavegar.add(jbtnAnterior, null);
    jpnlNavegar.add(jbtnSeguinte, null);

    contentPane.add(jscrollpps, null);
    contentPane.add(jbtnImportHistoricos, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jpnlNavegar, null);

    //=======================================================
/*
    m_data = new HistoricosTableData();
    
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


    //.......................................
    //this.setVisible(true);


    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        dispose();  //System.exit(0);
      }
    });
    //.......................................
    jbtnImportHistoricos.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        jbtnImportHistoricos_actionPerformed(ev);
      }
    });
    //.......................................
         strConsultaSQL = "SELECT * from historicos";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataHistoricosLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         if(conn == null)
         {
            JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); 
            return;
         } 
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));
       //...........................................

     this.setVisible(true);

  } //Fim Init


  //===========================================
  void jbtnImportHistoricos_actionPerformed(ActionEvent e) 
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
         importHistoricos();      
/*
        //- - - - - - - - - - - - - - - - - - - - - - -
        UHistoricos historicos = new UHistoricos();
        ULancamentos lancamentos = new ULancamentos();
        // Verificar de a tabela Lancamentos est� vazia

         //------------------------------
         if(conn == null)
         {
            JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "conn = null", "Erro", JOptionPane.ERROR_MESSAGE);
         } 
         //-----------------------------
         if(historicos.contarLinhasTabelaHistoricos(conn) > 0)
         {
            JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "A Tabela historicos n�o est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "A Tabela historicos est� vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }

         //-----------------------------
         if(lancamentos.contarLinhasTabelaLancamentos(conn) > 0 )
         {
            JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "A Tabela PlanoDeContas s� pode receber importa��o\nse a Tabela Lancamentos estiver vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "A Tabela Lancamentos est� vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }
         //------------------------------------------------------
         try
         {
            historicos.importarHistoricos(conn);   
            //...........................................
            strConsultaSQL = "SELECT * from historicos";
            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            try
            {
              m_data.retrieveDataHistoricosLTD(strConsultaSQL, conn);
            }
            catch(Exception ex)
            {
              JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
            if(conn == null)
            {
              JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE);
              return;
            } 
            setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
            m_title.setText(m_data.getTitle());
            m_table.tableChanged(new TableModelEvent(m_data));
         }
         catch(Exception ex)
         {
           ex.printStackTrace();
        }
        //- - - - - - - - - - - - - - - - - - - - - - -
*/
      }
    };
    SwingUtilities.invokeLater(updater);
  } //Fim ImportarHistoricos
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
          ImportarHistoricosGui d = new ImportarHistoricosGui(f, "Importar Historicos",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

      //ImportarHistoricosGui frame = new ImportarHistoricosGui();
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
             aComponent.equals(jbtnImportHistoricos     )       || // F8
             aComponent.equals(jbtnInicio)                      || // Home
             aComponent.equals(jbtnAnterior)                    || // PageDown
             aComponent.equals(jbtnSeguinte)                    || // PageUp
             aComponent.equals(jbtnFim)                            // End
          )
        {
           return ImportarHistoricosGui.this;
        } 
        return ImportarHistoricosGui.this;
     } 


     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
        if(
             aComponent.equals(jscrollpps)                      ||  
             aComponent.equals(jbtnVoltar)                      || // F4 
             aComponent.equals(jbtnImportHistoricos     )       || // F8
             aComponent.equals(jbtnInicio)                      || // Home
             aComponent.equals(jbtnAnterior)                    || // PageDown
             aComponent.equals(jbtnSeguinte)                    || // PageUp
             aComponent.equals(jbtnFim)                            // End
          )
        {
           return ImportarHistoricosGui.this;
        } 
        return ImportarHistoricosGui.this;
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
       return ImportarHistoricosGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return ImportarHistoricosGui.this; 
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
         return ImportarHistoricosGui.this;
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
        else if(keyCode == KeyEvent.VK_F8)        {importHistoricos()           ; }      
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
  jbtnVoltar
  jbtnImportHistoricos F8

  jbtnInicio
  jbtnAnterior
  jbtnSeguinte
  jbtnFim
*/


  //-------------------------------------------------------------------
  //  jbtnVoltar          F4
  public void voltar()
  {
    dispose();  //System.exit(0);
  }
  ///================ importHistoricos() com con =====================
  //                      F8
  public void importHistoricos()
  {
    JOptionPane.showMessageDialog(null,"Apertou F8" );
        //- - - - - - - - - - - - - - - - - - - - - - -
        UHistoricos historicos = new UHistoricos();
        ULancamentos lancamentos = new ULancamentos();
        // Verificar de a tabela Lancamentos est� vazia

         //------------------------------
         if(conn == null)
         {
            JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "conn = null", "Erro", JOptionPane.ERROR_MESSAGE);
         } 
         //-----------------------------
         if(historicos.contarLinhasTabelaHistoricos(conn) > 0)
         {
            JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "A Tabela historicos n�o est� vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "A Tabela historicos est� vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }

         //-----------------------------
         if(lancamentos.contarLinhasTabelaLancamentos(conn) > 0 )
         {
            JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "A Tabela PlanoDeContas s� pode receber importa��o\nse a Tabela Lancamentos estiver vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "A Tabela Lancamentos est� vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }
         //------------------------------------------------------
         try
         {
            historicos.importarHistoricos();    //conn);
            //...........................................
            strConsultaSQL = "SELECT * from historicos";
            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            try
            {
              m_data.retrieveDataHistoricosLTD(strConsultaSQL, conn);
            }
            catch(Exception ex)
            {
              JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
            if(conn == null)
            {
              JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE);
              return;
            } 
            setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
            m_title.setText(m_data.getTitle());
            m_table.tableChanged(new TableModelEvent(m_data));
         }
         catch(Exception ex)
         {
           ex.printStackTrace();
        }
        //- - - - - - - - - - - - - - - - - - - - - - -


  } //Fim importHistoricos() com con
  //-------------------------------------------------------------------  
    //================ importHistoricos() sem con =====================
  //                      F8
  public void importHistoricos(String semCon)
  {
		JOptionPane.showMessageDialog(null,"Apertou F8" );
        //- - - - - - - - - - - - - - - - - - - - - - -
        UHistoricos historicos = new UHistoricos();
        ULancamentos lancamentos = new ULancamentos();
        // Verificar de a tabela Lancamentos esta vazia
		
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

         //------------------------------
         //if(conn == null)
         //{
         //   JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "conn = null", "Erro", JOptionPane.ERROR_MESSAGE);
         //} 
         //-----------------------------
         if(historicos.contarLinhasTabelaHistoricos() > 0) //conn) > 0)
         {
            JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "A Tabela historicos nao esta vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "A Tabela historicos esta vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }

         //-----------------------------
         if(lancamentos.contarLinhasTabelaLancamentos() > 0 ) //conn) > 0 )
         {
            JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "A Tabela Historicos so pode receber importacao\nse a Tabela Historicos estiver vazia", "Erro", JOptionPane.ERROR_MESSAGE);
            return;            
         }    
         else
         {
            JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "A Tabela Lancamentos esta vazia", "Tudo Bem", JOptionPane.ERROR_MESSAGE);
         }
         //------------------------------------------------------
         try
         {
            historicos.importarHistoricos();    //conn); 
            //...........................................
            strConsultaSQL = "SELECT * from historicos";
            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            try
            {
              m_data.retrieveDataHistoricosLTD(strConsultaSQL);  //, conn);
            }
            catch(Exception ex)
            {
              JOptionPane.showMessageDialog(ImportarHistoricosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
            //if(conn == null)
            //{
            //  JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE);
            //  return;
            //} 
            setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
            m_title.setText(m_data.getTitle());
            m_table.tableChanged(new TableModelEvent(m_data));
         }
         catch(Exception ex)
         {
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
        //- - - - - - - - - - - - - - - - - - - - - - -


  } //Fim importHistoricos()sem con
  //=============================================================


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
