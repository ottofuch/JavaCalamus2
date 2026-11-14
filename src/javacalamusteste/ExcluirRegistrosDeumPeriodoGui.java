package javacalamusteste;

// ExcluirRegistrosDeumPeriodoGui 12-02-2005 Dialog

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

//.........................
import java.util.*;
import java.io.*;
import java.text.*;
import java.util.Date;
import java.sql.*;

import javax.swing.event.*;
import javax.swing.table.*;
//.........................


public class ExcluirRegistrosDeumPeriodoGui extends JDialog //JFrame 
{
  int intPosicao = 0;

  LancamauxTableData     m_dataLancAux = new LancamauxTableData();
  protected JTable m_tableAux;
  protected JLabel m_titleAux;

  JPanel contentPane;
  JPanel jpnlPeriodoAExcluir = new JPanel();
  Border border1;
  JButton jbtnExcluirRegistros = new JButton();
  JLabel jlblDataInicial = new JLabel();
  JLabel jlblDataFinal = new JLabel();

  JTextField jtxfDataInicial = new JTextField();
  JTextField jtxfDataFinal = new JTextField();

  JButton jbtnVoltar = new JButton();
  JButton jbtnLancamentos =   new JButton();

  JButton jbtnInicio = new JButton();
  JButton jbtnAnterior = new JButton();
  JButton jbtnSeguinte = new JButton();
  JButton jbtnFim = new JButton();

  //JScrollPane jscrpTabelaAuxiliarDeLancamentos = new JScrollPane();
  JScrollPane  jscrpTabelaAuxiliarDeLancamentos = new JScrollPane();

  String strConsultaSQL    = "";
  String strConsultaSQLAux = "";

  Border border2;

  JPanel jpnlNavegar = new JPanel();
  Border border3;

  Connection conn = null;
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy; 

  //==============================================================
  public ExcluirRegistrosDeumPeriodoGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarExcluirRegistrosDeumPeriodoGui(conn);
  }
  //------------------------------------------------
  public ExcluirRegistrosDeumPeriodoGui(Frame f, String title, String message ,Connection con) 
  {
     super(f, title, true);
     conn = con;
     strMensagem = message;
     executarExcluirRegistrosDeumPeriodoGui(conn);
  }
  //------------------------------------------------
  public ExcluirRegistrosDeumPeriodoGui(JDialog f, String title, String message ,Connection con) 
  {
     super(f, title, true);
     conn = con;
     strMensagem = message;
     executarExcluirRegistrosDeumPeriodoGui(conn);
  }
  //------------------------------------------------
  public void executarExcluirRegistrosDeumPeriodoGui(Connection con) 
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

      jtxfDataInicial.requestFocus();
      //......................................
    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  }

  //=============================================================

  //------------------------------------------------
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();
    border1 = new TitledBorder(BorderFactory.createLineBorder(Color.black,1)," Periodo a Excluir F12 ",0,0,new java.awt.Font("Dialog", 0, 11));

    border2 = BorderFactory.createLineBorder(Color.black,1);
    contentPane.setLayout(null);

    this.setSize(new Dimension(638, 412));
    this.setTitle("Excluir Registros de um Periodo 12-02-2005 Dialog");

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


    jpnlPeriodoAExcluir.setLayout(null);
    jpnlPeriodoAExcluir.setBorder(border1);
    jpnlPeriodoAExcluir.setBounds(new Rectangle(33, 28, 177, 140));

    jbtnExcluirRegistros.setBounds(new Rectangle(19, 94, 134, 25));
    jbtnExcluirRegistros.setMargin(new Insets(2, 1, 2, 1));
    jbtnExcluirRegistros.setText("Excluir Registros F9");
    jbtnExcluirRegistros.setFocusable(false);
    jbtnExcluirRegistros.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnInicio.setBounds(new Rectangle(17, 7, 45, 25));
    jbtnInicio.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnInicio.setMargin(new Insets(2, 1, 2, 1));
    jbtnInicio.setText("<<");
    jbtnInicio.setFocusable(false);

    jbtnAnterior.setBounds(new Rectangle(75, 9, 43, 25));
    jbtnAnterior.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAnterior.setMargin(new Insets(2, 1, 2, 1));
    jbtnAnterior.setText("<");
    jbtnAnterior.setFocusable(false);

    jbtnSeguinte.setBounds(new Rectangle(134, 8, 42, 25));
    jbtnSeguinte.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnSeguinte.setMargin(new Insets(2, 1, 2, 1));
    jbtnSeguinte.setText(">");
    jbtnSeguinte.setFocusable(false);

    jbtnFim.setBounds(new Rectangle(194, 8, 42, 25));
    jbtnFim.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnFim.setMargin(new Insets(2, 1, 2, 1));
    jbtnFim.setText(">>");
    jbtnFim.setFocusable(false);

    jlblDataInicial.setText("Data Inicial");
    jlblDataInicial.setBounds(new Rectangle(13, 26, 60, 27));
    jlblDataInicial.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblDataFinal.setText("DataFinal");
    jlblDataFinal.setBounds(new Rectangle(12, 54, 64, 23));
    jlblDataFinal.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfDataInicial.setText("");
    jtxfDataInicial.setBounds(new Rectangle(79, 27, 67, 24));

    jtxfDataFinal.setText("");
    jtxfDataFinal.setBounds(new Rectangle(80, 57, 66, 26));

    jbtnVoltar.setBounds(new Rectangle(286, 70, 97, 30));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
   
    jbtnLancamentos.setBounds(new Rectangle(411, 70, 170, 30));
    jbtnLancamentos.setText("Consultar Lancamentos F2");
    jbtnLancamentos.setMargin(new Insets(2, 1, 2, 1));
    jbtnLancamentos.setFocusable(false);
    jbtnLancamentos.setFont(new java.awt.Font("Dialog", 0, 11));


    jscrpTabelaAuxiliarDeLancamentos.setBorder(border2);
    jscrpTabelaAuxiliarDeLancamentos.setBounds(new Rectangle(27, 180, 584, 185));
    jscrpTabelaAuxiliarDeLancamentos.setFocusable(false);

    jpnlNavegar.setBorder(border3);
    //jpnlNavegar.setBounds(new Rectangle(425, 158, 256, 40));
    jpnlNavegar.setBounds(new Rectangle(375, 140, 256, 40));
    jpnlNavegar.setLayout(null);

    //=======================================================
    //m_dataLancAux = new LancamauxTableData();
    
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

    jpnlNavegar.add(jbtnInicio, null);
    jpnlNavegar.add(jbtnSeguinte, null);
    jpnlNavegar.add(jbtnAnterior, null);
    jpnlNavegar.add(jbtnFim, null);
    contentPane.add(jpnlNavegar, null);

    contentPane.add(jpnlPeriodoAExcluir, null);
    jpnlPeriodoAExcluir.add(jlblDataInicial, null);
    jpnlPeriodoAExcluir.add(jtxfDataInicial, null);
    jpnlPeriodoAExcluir.add(jbtnExcluirRegistros, null);
    jpnlPeriodoAExcluir.add(jlblDataFinal, null);
    jpnlPeriodoAExcluir.add(jtxfDataFinal, null);

    contentPane.add(jbtnVoltar, null);
    contentPane.add(jbtnLancamentos,null);
    contentPane.add(jscrpTabelaAuxiliarDeLancamentos, null);

    //this.setVisible(true);

    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()    //new ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar();  
        //dispose();  //System.exit(0);
      }
    });
    //.......................................
    jbtnLancamentos.addActionListener(new java.awt.event.ActionListener()    //new ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        lancamentos();  
      }
    });
    //.......................................
    jbtnExcluirRegistros.addActionListener(new java.awt.event.ActionListener()    //new ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         excluirRegistros();   
      }
    });
    //.......................................
    //.......................................
    jbtnInicio.addActionListener(new java.awt.event.ActionListener()    //new ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         inicio();
      }
    });
    //.......................................
    jbtnAnterior.addActionListener(new java.awt.event.ActionListener()    //new ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         anterior();   
      }
    });
    //.......................................
    jbtnSeguinte.addActionListener(new java.awt.event.ActionListener()    //new ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         seguinte();   
      }
    });
    //.......................................
    jbtnFim.addActionListener(new java.awt.event.ActionListener()    //new ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         fim(); 
      }        
    });
    //.......................................




    this.setVisible(true);

  }  //Fim jbInit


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
          ExcluirRegistrosDeumPeriodoGui d = new ExcluirRegistrosDeumPeriodoGui(f, "Excluir Registros de um Per�odo",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

    //ExcluirRegistrosDeumPeriodoGui frame = new ExcluirRegistrosDeumPeriodoGui();
    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //frame.setVisible(true);
  }


  //============================================================================

  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 
       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         //...............................................
         if(aComponent.equals(jtxfDataInicial))
         {
           return jtxfDataFinal;
         }
         if(aComponent.equals(jtxfDataFinal))
         {
           return ExcluirRegistrosDeumPeriodoGui.this;
         }
         if (
              aComponent.equals(jscrpTabelaAuxiliarDeLancamentos)         ||
              aComponent.equals(jbtnVoltar)           || // F4
              aComponent.equals(jbtnExcluirRegistros) || // F9
              aComponent.equals(jbtnLancamentos)      || // F2
              aComponent.equals(jbtnInicio)           || // Home
              aComponent.equals(jbtnAnterior)         || // Page Down
              aComponent.equals(jbtnSeguinte)         || // Page Up
              aComponent.equals(jbtnFim)                 // End
           )
         { 
            return ExcluirRegistrosDeumPeriodoGui.this;
         } 
         //...............................................
         return ExcluirRegistrosDeumPeriodoGui.this;
      } 
/*
  jtxfDataInicial
  jtxfDataFinal
  jbtnExcluirRegistros F9
  jbtnVoltar           F4
  jscrpTabelaAuxiliarDeLancamentos

*/
     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
         //...............................................
         //...............................................
         if(aComponent.equals(jtxfDataInicial))
         {
           return ExcluirRegistrosDeumPeriodoGui.this;
         }
         if(aComponent.equals(jtxfDataFinal))
         {
           return jtxfDataInicial;
         }
         if (
              aComponent.equals(jscrpTabelaAuxiliarDeLancamentos)         ||
              aComponent.equals(jbtnVoltar)           || // F4
              aComponent.equals(jbtnLancamentos)      || // F2
              aComponent.equals(jbtnExcluirRegistros) || // F9
              aComponent.equals(jbtnInicio)           || // Home
              aComponent.equals(jbtnAnterior)         || // Page Down
              aComponent.equals(jbtnSeguinte)         || // Page Up
              aComponent.equals(jbtnFim)                 // End
           )
         { 
            return ExcluirRegistrosDeumPeriodoGui.this;
         } 
         //...............................................
         return ExcluirRegistrosDeumPeriodoGui.this;
     }
     public Component getDefaultComponent(Container focusCycleRoot) 
     {
        return ExcluirRegistrosDeumPeriodoGui.this;
     } 
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return jtxfDataFinal;
     }
     public Component getFirstComponent(Container focusCycleRoot) 
     { 
       return jtxfDataInicial; 
     }
   }

  //=================================================

  //-----------------------------------------------

  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if(   
              keyCode == KeyEvent.VK_F9)        {excluirRegistros(); }    
      else if(keyCode == KeyEvent.VK_F4)        {voltar()          ; }
      else if(keyCode == KeyEvent.VK_F12)       {focoDataInicial(); }
    }
    public void keyReleased(KeyEvent event)
    {
    }
    public void keyTyped(KeyEvent event)
    {
    }

  } //Fim class KeyHandler

/*
  jbtnExcluirRegistros F9
  jbtnVoltar           F4

         jtxfDataInicial
         jtxfDataFinal


*/

  //-------------------------------------------------------------------
  //  jbtnOrdemNumerica         F9
  public void excluirRegistros()
  {
    //JOptionPane.showMessageDialog(null, "Apertou F9");
        ULancamentos lancamentos = new ULancamentos();
  
        //-------------- preparar datas ------------------------
        int intErro = 0;
        UCalamGeral calamgeral = new UCalamGeral();        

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
        //-------------------- Verificar se datas crescentes ---------
        intErro = calamgeral.verificarSeDataEmOrdemCrescente(strDataInicial.trim(), strDataFinal); 
        if(intErro > 0)
        {
           JOptionPane.showMessageDialog(null, calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);          
           return;
        }
      //------------------------------------------------------
      // ----------- Confirmar exclusao ----------------------------------
      if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
           "Deseja mesmo excluir os Lancamentos\ndo Periodo de " + strDataInicial + " a " + strDataFinal + "?",
            "Excluir Lan�amentos de um Per�odo", //BOX_TITLE,
            JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
      {
         return;
      }
    //-----------------------------------------------------------------


    // ----------- Verificar se soma debito igual soma credito ---------
    String strSomaDebitos  = "";
    String strSomaCreditos = ""; 

    double dblSomaDebitos  = 0;
    double dblSomaCreditos = 0;

    strConsultaSQL  = "SELECT sum(valordebito) from lancamentos where DataLancam >= '" + strDataInicial.trim() + "' and DataLancam <= '" + strDataFinal.trim() + "'";
    dblSomaDebitos  = lancamentos.somarColunaTabelaLancamentos(conn, strConsultaSQL); 

    strConsultaSQL  = "SELECT sum(valorcredito) from lancamentos where DataLancam >= '" + strDataInicial.trim() + "' and DataLancam <= '" + strDataFinal.trim() + "'";
    dblSomaCreditos = lancamentos.somarColunaTabelaLancamentos(conn, strConsultaSQL); 
    double dblDiferenca = 0;
    dblDiferenca = dblSomaDebitos - dblSomaCreditos;

    if(dblDiferenca > 0 || dblDiferenca < 0)
    {
      JOptionPane.showMessageDialog(ExcluirRegistrosDeumPeriodoGui.this, "A soma dos D�bitos " + Double.toString(dblSomaDebitos) + "/n� diferente da soma dos Cr�ditos " + Double.toString(dblSomaCreditos), "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    //.....................Esvaziar Tabela Auxiliar ......
    ULancamAux  lancamaux  = new ULancamAux();
    //UCalamGeral calamgeral = new UCalamGeral();
    //int intErro = 0;
    setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
    intErro = lancamaux.esvaziarTabelaAuxiliar(); //conn);
    if(intErro > 0)
    {
       JOptionPane.showMessageDialog(ExcluirRegistrosDeumPeriodoGui.this, "Erro esvaziando Tabela Auxiliar de Lancamentos\n" + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
       return;
    }
    //....................................................
    //--------------------- Copiar para Lancamaux --------------------
//  jtxfDataInicial strDataInicial
//  jtxfDataFinal   strDataFinal

    String strCodigoNPF  = "";
    strConsultaSQL  = "SELECT * from lancamentos where DataLancam >= '" + strDataInicial.trim() + "' and DataLancam <= '" + strDataFinal.trim() + "' order by datalancam";
    //intErro = lancamaux.copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(conn, strDataInicial, strDataFinal );
    intErro = lancamaux.copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliarSQL(conn, strConsultaSQL );
    if(intErro > 0)
    {
      JOptionPane.showMessageDialog(ExcluirRegistrosDeumPeriodoGui.this, "Erro ao tentar copiar Lan�amento M�ltiplo a ser Excluido/npara a Tabela Auxiliar de Lancamentos\n" + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
      setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));  
      return;
    }
    //....................................................

    strConsultaSQLAux = "SELECT * from lancamaux order by clave";
    setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
    try
    {
       m_dataLancAux.retrieveDataPCLTD(strConsultaSQLAux, conn);
    }
    catch(Exception ex)
    {
      JOptionPane.showMessageDialog(ExcluirRegistrosDeumPeriodoGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    if(conn == null){JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 

    m_titleAux.setText(m_dataLancAux.getTitle());
    m_tableAux.tableChanged(new TableModelEvent(m_dataLancAux));

   //...........................................

    //----------------- Excluir Faixa de Lancamentos da tabela LancaMENTOS --------------
    strConsultaSQL = "DELETE FROM Lancamentos WHERE DataLancam >= '" + strDataInicial.trim() + "' and DataLancam <= '" + strDataFinal.trim() + "'";
    //CLAVE = " + strClave

    intErro = lancamentos.excluirVariosRegistrosDaTabelaLancamentosSQL(conn, strConsultaSQL);  
    if(intErro > 0)
    {
      JOptionPane.showMessageDialog(ExcluirRegistrosDeumPeriodoGui.this, "Erro ao tentar copiar Lan�amento M�ltiplo a ser Excluido/npara a Tabela Auxiliar de Lancamentos\n" + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
      setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));  
      return;
    }

    //--------------------- refrescar tela ----------------------------
    //....................................................
    strConsultaSQLAux = "SELECT * from lancamaux order by clave";
    setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
    try
    {
      m_dataLancAux.retrieveDataPCLTD(strConsultaSQLAux, conn);
    }
    catch(Exception ex)
    {
      JOptionPane.showMessageDialog(ExcluirRegistrosDeumPeriodoGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    if(conn == null){JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
    setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
    m_titleAux.setText(m_dataLancAux.getTitle());
    m_tableAux.tableChanged(new TableModelEvent(m_dataLancAux));
    //...........................................
     setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));  
    //=====================================================================

  }
  //----------------------------------------------------------------
  //jbtnLancamentos              F2
  public void lancamentos()
  {
      new ConsultarLancamentosGui(ExcluirRegistrosDeumPeriodoGui.this, "Consultar Lancamentos",
                                  "Versao JDialog", conn);
 }
  //----------------------------------------------------------------
  //  jbtnVoltar                F4
  public void voltar()
  {
     dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //               F12
  public void focoDataInicial()
  {
     //JOptionPane.showMessageDialog(null, "Apertou F12");     
     jtxfDataInicial.requestFocus();
  }
  //----------------------------------------------------------
 //----------------------------------------------------------
  //  jbtnInicio              Home
  public void inicio()
  {
     //JOptionPane.showMessageDialog(null, "Apertou Home");     
            intPosicao = 0;
            if(m_dataLancAux.getRowCount() < 1)  { return;}
            m_dataLancAux.getPosicaoAt(intPosicao);
            //JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            m_tableAux.changeSelection(intPosicao , 0, false, false);
  }
  //----------------------------------------------------------
  //  jbtnSeguinte            Page Up
  public void seguinte()
  {
     //JOptionPane.showMessageDialog(null, "Apertou Page Up");
             if(m_dataLancAux.getRowCount() < 1)  { return;}
             intPosicao = intPosicao + 1;
             if(intPosicao >= m_dataLancAux.getRowCount() ) {intPosicao = m_dataLancAux.getRowCount() - 1;}
             m_dataLancAux.getPosicaoAt(intPosicao);
             //JButton button = (JButton)evt.getSource();
             int index = intPosicao; 
             m_tableAux.changeSelection(intPosicao , // int�rowIndex, 
                                   0,             // int�columnIndex,
                                   false,         // boolean�toggle,
                                   false);        // boolean�extend)
  }
  //-----------------------------------------------------------
  //  jbtnAnterior            Page Down
  public void anterior()
  {
     //OptionPane.showMessageDialog(null, "Apertou Page Down");
            if(m_dataLancAux.getRowCount() < 1)  { return;}
            intPosicao = intPosicao - 1;
            if(intPosicao < 0) {intPosicao = 0;}
            m_dataLancAux.getPosicaoAt(intPosicao);
            //JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            m_tableAux.changeSelection(intPosicao , 0, false, false);
  }
  //-----------------------------------------------------------
  //  jbtnFim                 End
  public void fim()
  {
     //JOptionPane.showMessageDialog(null, "Apertou Page End");
            if(m_dataLancAux.getRowCount() < 1)  { return;}
            intPosicao = m_dataLancAux.getRowCount() - 1;
            m_dataLancAux.getPosicaoAt(intPosicao);
            //JButton button = (JButton)evt.getSource();
            int index = intPosicao; 
            m_tableAux.changeSelection(intPosicao , 0, false, false);
  }
  //-----------------------------------------------------------  

  //====================== Alt + Tecla ==============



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


} //Fim classe ExcluirRegistrosDeumPeriodoGui
