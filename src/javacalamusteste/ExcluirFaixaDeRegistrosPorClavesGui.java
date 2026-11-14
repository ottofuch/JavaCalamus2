package javacalamusteste;

// ExcluirFaixaDeRegistrosPorClavesGui 12-02-2005 Dialog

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


/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class ExcluirFaixaDeRegistrosPorClavesGui extends JDialog //JFrame 
{
  int intPosicao = 0;

  protected JTable m_table;
  protected LancamentosTableData m_data;
  protected JLabel m_title;

  LancamauxTableData     m_dataLancAux = new LancamauxTableData();
  protected JTable m_tableAux;
  protected JLabel m_titleAux;

  JPanel contentPane;
  JPanel jpnlFaixaDeClaves = new JPanel();
  Border border1;
  TitledBorder titledBorder1;
  JLabel jlblRegras = new JLabel();
  JTextArea jtxaRegras = new JTextArea();
  Border border2;

  JButton jbtnVoltar = new JButton();
  JButton jbtnLancamentos =   new JButton();
  JLabel jlblTabelaAuxiliarDeLancamentos = new JLabel();
  JPanel jpnlNavegar = new JPanel();
  Border border3;

  //JScrollPane jscpTabelaDeLancamentos = new JScrollPane();
  JScrollPane  jscrpTabelaAuxiliarDeLancamentos = new JScrollPane();

  Border border4;

  JButton jbtnInicio = new JButton();
  JButton jbtnAnterior = new JButton();
  JButton jbtnSeguinte = new JButton();
  JButton jbtnFim = new JButton();

  JLabel jlblClaveInicial = new JLabel();
  JLabel jlblClaveFinal = new JLabel();
  JTextField jtxfClaveInicial = new JTextField();
  JTextField jtxfClaveFinal = new JTextField();
  JButton jbtnExcluirRegistros = new JButton();

  String strConsultaSQL    = "";
  String strConsultaSQLAux = "";

  Connection conn = null;
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy; 

  //==============================================
  public ExcluirFaixaDeRegistrosPorClavesGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarExcluirFaixaDeRegistrosPorClavesGui(conn); 
  }
  //----------------------------------------------
  public ExcluirFaixaDeRegistrosPorClavesGui(Frame f, String title, String message , Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarExcluirFaixaDeRegistrosPorClavesGui(conn);
  }
  //----------------------------------------------
  public ExcluirFaixaDeRegistrosPorClavesGui(JDialog f, String title, String message , Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarExcluirFaixaDeRegistrosPorClavesGui(conn);
  }
  //----------------------------------------------
  public void executarExcluirFaixaDeRegistrosPorClavesGui(Connection con) 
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
    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  }

  //------------------------------------------------
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();

    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder1 = new TitledBorder(border1," Faixa de Claves ");
    titledBorder1 = new TitledBorder(border1, " Faixa de Claves ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border2 = BorderFactory.createLineBorder(Color.black,1);
    border3 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border4 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    contentPane.setLayout(null);

    this.setSize(new Dimension(717, 424));
    this.setTitle("Excluir Faixa de Registros por Claves  12-02-2005 Dialog");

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


    jpnlFaixaDeClaves.setBackground(new Color(105, 144, 146));
    jpnlFaixaDeClaves.setBorder(titledBorder1);
    jpnlFaixaDeClaves.setBounds(new Rectangle(32, 26, 193, 141));
    jpnlFaixaDeClaves.setLayout(null);

    jlblRegras.setFont(new java.awt.Font("Dialog", 1, 15));
    jlblRegras.setForeground(Color.blue);
    jlblRegras.setText("Regras:");
    jlblRegras.setBounds(new Rectangle(241, 21, 104, 15));

    jtxaRegras.setFont(new java.awt.Font("Dialog", 0, 11));
    jtxaRegras.setForeground(Color.blue);
    jtxaRegras.setBorder(border2);
    jtxaRegras.setText("");
    jtxaRegras.append("\n 1. Desprezar as Claves de Partidas M�ltiplas incluidas na Faixa\n");
    jtxaRegras.append(" 2. A Soma dos D�bitos e a Soma dos Cr�ditos das Claves na Faixa devem ser iguais\n");
    jtxaRegras.append(" 3. Copiar as Claves a serem Excluidas para a Tabela Auxiliar de Lan�amentos\n");
    jtxaRegras.append(" 4. Excluir na Tabela de Lan�amentos as Claves da Faixa especificada\n");
    jtxaRegras.setBounds(new Rectangle(242, 41, 439, 103));
    jtxaRegras.setFocusable(false);

    jbtnVoltar.setBounds(new Rectangle(258, 156, 98, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);

    jbtnLancamentos.setBounds(new Rectangle(396, 9, 170, 25  )); //411, 70, 170, 30));

    jbtnLancamentos.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnLancamentos.setMargin(new Insets(2, 1, 2, 1)); 
    jbtnLancamentos.setText("Consultar Lancamentos F2");
    jbtnLancamentos.setFocusable(false);

//    jlblRegras.setBounds(new Rectangle(241, 21, 104, 15));

    jlblTabelaAuxiliarDeLancamentos.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblTabelaAuxiliarDeLancamentos.setText("Tabela Auxiliar de Lan�amentos");
    jlblTabelaAuxiliarDeLancamentos.setBounds(new Rectangle(32, 192, 210, 15));
    jpnlNavegar.setBorder(border3);
    jpnlNavegar.setBounds(new Rectangle(425, 158, 256, 40));
    jpnlNavegar.setLayout(null);

    //jscpTabelaDeLancamentos.setBorder(border4);
    //jscpTabelaDeLancamentos.setBounds(new Rectangle(31, 209, 649, 155));
    //jscpTabelaDeLancamentos.setFocusable(false);

    jscrpTabelaAuxiliarDeLancamentos.setBorder(border4);
    jscrpTabelaAuxiliarDeLancamentos.setBounds(new Rectangle(31, 209, 649, 155));
    jscrpTabelaAuxiliarDeLancamentos.setFocusable(false);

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

    jlblClaveInicial.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblClaveInicial.setForeground(Color.white);
    jlblClaveInicial.setText("Clave Inicial");
    jlblClaveInicial.setBounds(new Rectangle(16, 31, 84, 15));
    jlblClaveFinal.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblClaveFinal.setForeground(Color.white);
    jlblClaveFinal.setText("Clave Final");
    jlblClaveFinal.setBounds(new Rectangle(15, 53, 76, 15));

    jtxfClaveInicial.setText("");
    jtxfClaveInicial.setBounds(new Rectangle(101, 28, 71, 21));

    jtxfClaveFinal.setText("");
    jtxfClaveFinal.setBounds(new Rectangle(100, 54, 71, 21));

    jbtnExcluirRegistros.setBounds(new Rectangle(17, 97, 155, 25));
    jbtnExcluirRegistros.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnExcluirRegistros.setMargin(new Insets(2, 1, 2, 1));
    jbtnExcluirRegistros.setText("Excluir Registros F9");
    jbtnExcluirRegistros.setFocusable(false);

    //=======================================================
    //m_data = new LancamentosTableData();
    //  
    //m_title = new JLabel(m_data.getTitle(), new ImageIcon("money.gif"), SwingConstants.CENTER);
    //m_title.setFont(new Font("Helvetica", Font.PLAIN, 24));
    //getContentPane().add(m_title, null); //BorderLayout.NORTH);
    //
    //m_table = new JTable();
    //m_table.setAutoCreateColumnsFromModel(true); //false); //
    //m_table.setFocusable(false);
    //
    //-----------------
    //m_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
    //m_table.setColumnSelectionAllowed(true);
    //-----------------------
    //m_table.setModel(m_data);
    //JTableHeader header = m_table.getTableHeader();
    //header.setUpdateTableInRealTime(false);
    //.................................
    //jscpTabelaDeLancamentos.getViewport().setBackground(m_table.getBackground());
    //jscpTabelaDeLancamentos.getViewport().add(m_table);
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



    contentPane.add(jbtnVoltar, null);
    contentPane.add(jbtnLancamentos, null);
    //contentPane.add(jscpTabelaDeLancamentos, null);
    contentPane.add(jscrpTabelaAuxiliarDeLancamentos, null);
    jpnlNavegar.add(jbtnInicio, null);
    jpnlNavegar.add(jbtnSeguinte, null);
    jpnlNavegar.add(jbtnAnterior, null);
    jpnlNavegar.add(jbtnFim, null);
    contentPane.add(jlblTabelaAuxiliarDeLancamentos, null);
    contentPane.add(jpnlNavegar, null);
    contentPane.add(jpnlFaixaDeClaves, null);
    jpnlFaixaDeClaves.add(jlblClaveInicial, null);
    jpnlFaixaDeClaves.add(jbtnExcluirRegistros, null);
    jpnlFaixaDeClaves.add(jtxfClaveInicial, null);
    jpnlFaixaDeClaves.add(jtxfClaveFinal, null);
    jpnlFaixaDeClaves.add(jlblClaveFinal, null);
    contentPane.add(jtxaRegras, null);
    contentPane.add(jlblRegras, null);

    //.......................................
    //this.setVisible(true);

    //.......................................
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
/*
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
*/
    //####################################################

       //String strCNPF = "";
       //strCNPF = Long.toString(lngCodigoNPF);
       //..........................................................
       // 
       //  strConsultaSQL = "SELECT * from lancamentos where NaoPrimeiraFormula = " + strCNPF.trim();
       //  setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
       //  try
       //  {
       //    m_data.retrieveDataPCLTD(strConsultaSQL, conn);
       //  }
       //  catch(Exception ex)
       //  {
       //    JOptionPane.showMessageDialog(ExcluirLancamentoMultiploGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
       //  }
       //  setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
       //  m_title.setText(m_data.getTitle());
       //  m_table.tableChanged(new TableModelEvent(m_data));
       //.....................Esvaziar Tabela Auxiliar ......
       //ULancamAux  lancamaux  = new ULancamAux();
       //UCalamGeral calamgeral = new UCalamGeral();
       //int intErro = 0;
       //intErro = lancamaux.esvaziarTabelaAuxiliar(conn);
       //if(intErro > 0)
       //{
       //   JOptionPane.showMessageDialog(ExcluirLancamentoMultiploGui.this, "Erro esvaziando Tabela Auxiliar de Lancamentos\n" + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
       //   return;
       //}
       //....................................................
       //  strConsultaSQLAux = "SELECT * from lancamaux";
       //  setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
       //  try
       //  {
       //    m_dataLancAux.retrieveDataPCLTD(strConsultaSQLAux, conn);
       //  }
       //  catch(Exception ex)
       //  {
       //    JOptionPane.showMessageDialog(ExcluirLancamentoMultiploGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
       //  }
       //  if(conn == null){JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
       //  setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
       //  m_titleAux.setText(m_dataLancAux.getTitle());
       //  m_tableAux.tableChanged(new TableModelEvent(m_dataLancAux));
       //...........................................
       //NumberFormat nf = NumberFormat.getInstance(); //getCurrencyInstance(); //
       //nf.setMinimumFractionDigits(2);   
       //dblSomaDebitos  = somarAcumuladoLancamento(1); // 1 = debito, 2 = credito
       //dblSomaCreditos = somarAcumuladoLancamento(2);
       //jtxfSomaDebitos.setText(nf.format(dblSomaDebitos)); 
       //jtxfSomaCreditos.setText(nf.format(dblSomaCreditos)); 
       //####################################################


    //.......................................

    this.setVisible(true);

  } //Fim jbInit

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
          ExcluirFaixaDeRegistrosPorClavesGui d = new ExcluirFaixaDeRegistrosPorClavesGui(f, "Excluir Faixa De Registros Por Claves",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

      //ExcluirFaixaDeRegistrosPorClavesGui frame = new ExcluirFaixaDeRegistrosPorClavesGui();
      //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      //frame.setVisible(true);
  }

  //============================================================================

  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 
       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         //...............................................
         if(aComponent.equals(jtxfClaveInicial))
         {
           return jtxfClaveFinal;
         }
         if(aComponent.equals(jtxfClaveFinal))
         {
           return ExcluirFaixaDeRegistrosPorClavesGui.this;
         }
         if (
              aComponent.equals(jtxaRegras)           ||
              aComponent.equals(jscrpTabelaAuxiliarDeLancamentos) || //jscpTabelaDeLancamentos)  ||
              aComponent.equals(jbtnVoltar)           || // F4
              aComponent.equals(jbtnLancamentos)      || // F2
              aComponent.equals(jbtnExcluirRegistros) || // F9
              aComponent.equals(jbtnInicio)           || // Home
              aComponent.equals(jbtnAnterior)         || // Page Down
              aComponent.equals(jbtnSeguinte)         || // Page Up
              aComponent.equals(jbtnFim)                 // End
           )
         { 
            return ExcluirFaixaDeRegistrosPorClavesGui.this;
         } 
         //...............................................
         return ExcluirFaixaDeRegistrosPorClavesGui.this;
      } 
/*
  jtxfClaveInicial
  jtxfClaveFinal
  jtxaRegras
  jscpTabelaDeLancamentos
  jbtnVoltar             F4
  jbtnInicio             Home
  jbtnAnterior           Page Down 
  jbtnSeguinte           Page Up
  jbtnFim                End
  jbtnExcluirRegistros   F9

*/
     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
         //...............................................
         if(aComponent.equals(jtxfClaveInicial))
         {
           return ExcluirFaixaDeRegistrosPorClavesGui.this;
         }
         if(aComponent.equals(jtxfClaveFinal))
         {
           return jtxfClaveInicial;
         }
         if (
              aComponent.equals(jtxaRegras)           ||
              aComponent.equals(jscrpTabelaAuxiliarDeLancamentos) || //jscpTabelaDeLancamentos)         ||
              aComponent.equals(jbtnVoltar)           || // F4
              aComponent.equals(jbtnLancamentos)      || // F2
              aComponent.equals(jbtnExcluirRegistros) || // F9
              aComponent.equals(jbtnInicio)           || // Home
              aComponent.equals(jbtnAnterior)         || // Page Down
              aComponent.equals(jbtnSeguinte)         || // Page Up
              aComponent.equals(jbtnFim)                 // End
           )
         { 
            return ExcluirFaixaDeRegistrosPorClavesGui.this;
         } 
         //...............................................
         return ExcluirFaixaDeRegistrosPorClavesGui.this;
     }
     public Component getDefaultComponent(Container focusCycleRoot) 
     {
        return ExcluirFaixaDeRegistrosPorClavesGui.this;
     } 
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return jtxfClaveFinal;
     }
     public Component getFirstComponent(Container focusCycleRoot) 
     { 
       return jtxfClaveInicial; 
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
      else if(keyCode == KeyEvent.VK_F12)       {focoClaveInicial(); }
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


//  jbtnVoltar             F4
//  jbtnInicio             Home
//  jbtnAnterior           Page Down 
//  jbtnSeguinte           Page Up
//  jbtnFim                End
//  jbtnExcluirRegistros   F9


  //-------------------------------------------------------------------
  //  jbtnOrdemNumerica         F9
  public void excluirRegistros()
  {
    //JOptionPane.showMessageDialog(null, "Apertou F9");
    //=========== clave inicial =========================
    long    lngCodigoInicial = 0;
    long    lngCodigoFinal   = 0;
    String strCodigo = "";
    strCodigo = jtxfClaveInicial.getText();
    strCodigo = strCodigo.trim();

    UCalamGeral  calamGeral  = new UCalamGeral();
    ULancamentos lancamentos = new ULancamentos();

    // ----------- Confirmar exclusao ----------------------------------
    if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
           "Deseja mesmo excluir?",
            "Excluir Lan�amentos Simples", //BOX_TITLE,
            JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
    {
       return;
    }
    //-----------------------------------------------------------------
    if(calamGeral.verSeStringSoTemNumeros(jtxfClaveInicial.getText()) == true)
    {
    }
    else
    {
       JOptionPane.showMessageDialog(ExcluirFaixaDeRegistrosPorClavesGui.this, "Clave Inicial: 107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
       return;
    }
    lngCodigoInicial = Long.parseLong(strCodigo.trim());
    if(lngCodigoInicial < 1)
    {
       JOptionPane.showMessageDialog(ExcluirFaixaDeRegistrosPorClavesGui.this, "clave Inicial: 107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
       return;
    }
    //----------------------------------------------

    //=========== clave final ===========================    
    lngCodigoFinal = 0;
    strCodigo = "";
    strCodigo = jtxfClaveFinal.getText();
    strCodigo = strCodigo.trim();
                                              
    if(calamGeral.verSeStringSoTemNumeros(jtxfClaveFinal.getText()) == true)
    {
    }
    else
    {
      JOptionPane.showMessageDialog(ExcluirFaixaDeRegistrosPorClavesGui.this, "Clave Final: 107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
      return;
    }
    lngCodigoFinal = Long.parseLong(strCodigo.trim());
    if(lngCodigoFinal < 1)
    {
      JOptionPane.showMessageDialog(ExcluirFaixaDeRegistrosPorClavesGui.this, "Clave Final: 107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
      return;
    }
    //------------------ Clave Final maior que Clave Inicial ---------------------
    if(lngCodigoInicial > lngCodigoFinal)
    {
      JOptionPane.showMessageDialog(ExcluirFaixaDeRegistrosPorClavesGui.this, "A Clave Inicial n�o pode ser maior do que a Clava Final" , "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    //---- Verificar se Claves entre a menor e a maior Clave do Per�odo ---
    long lngClaveMinima = lancamentos.obterClaveMinimaDaTabelaLancamentos(conn);
    long lngClavaMaxima = lancamentos.obterClaveMaximaDaTabelaLancamentos(conn);
   
    if(lngCodigoInicial < lngClaveMinima)
    {
       JOptionPane.showMessageDialog(ExcluirFaixaDeRegistrosPorClavesGui.this, "A Clave Inicial n�o pode ser menor do que\na menor Clave da Tabela de Lan�amentos" , "Error", JOptionPane.ERROR_MESSAGE);
       return;
    } 
    if(lngCodigoInicial > lngClavaMaxima)
    {
       JOptionPane.showMessageDialog(ExcluirFaixaDeRegistrosPorClavesGui.this, "A Clave Inicial n�o pode ser maior do que\na maior Clave da Tabela de Lan�amentos" , "Error", JOptionPane.ERROR_MESSAGE);
       return;
    } 
    if(lngCodigoFinal < lngClaveMinima)
    {
       JOptionPane.showMessageDialog(ExcluirFaixaDeRegistrosPorClavesGui.this, "A Clave Final n�o pode ser menor do que\na menor Clave da Tabela de Lan�amentos" , "Error", JOptionPane.ERROR_MESSAGE);
       return;
    } 
    if(lngCodigoFinal > lngClavaMaxima)
    {
       JOptionPane.showMessageDialog(ExcluirFaixaDeRegistrosPorClavesGui.this, "A Clave Final n�o pode ser maior do que\na maior Clave da Tabela de Lan�amentos" , "Error", JOptionPane.ERROR_MESSAGE);
       return;
    } 
    //=====================================================================
    //####################################################

       //..........................................................
       //strConsultaSQL = "SELECT * from lancamentos where NaoPrimeiraFormula = " + strCNPF.trim();
       //strConsultaSQL = "SELECT * from lancamentos where NaoPrimeiraFormula = 0 and clave >= " + Long.toString(lngCodigoInicial) + " and clave <= " + Long.toString(lngCodigoFinal);  
       //
       //setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
       //try
       //{
       //  m_data.retrieveDataPCLTD(strConsultaSQL, conn);
       //}
       //catch(Exception ex)
       //{
       //  JOptionPane.showMessageDialog(ExcluirFaixaDeRegistrosPorClavesGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
       //}
       //setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
       //m_title.setText(m_data.getTitle());
       //m_table.tableChanged(new TableModelEvent(m_data));
       //

    // ----------- Verificar se soma debito igual soma credito ---------
    String strSomaDebitos  = "";
    String strSomaCreditos = ""; 

    double dblSomaDebitos  = 0;
    double dblSomaCreditos = 0;

    strConsultaSQL  = "SELECT sum(valordebito) from lancamentos where NaoPrimeiraFormula = 0 and clave >= " + Long.toString(lngCodigoInicial) + " and clave <= " + Long.toString(lngCodigoFinal);
    dblSomaDebitos  = lancamentos.somarColunaTabelaLancamentos(conn, strConsultaSQL); 

    strConsultaSQL  = "SELECT sum(valorcredito) from lancamentos where NaoPrimeiraFormula = 0 and clave >= " + Long.toString(lngCodigoInicial) + " and clave <= " + Long.toString(lngCodigoFinal);
    dblSomaCreditos = lancamentos.somarColunaTabelaLancamentos(conn, strConsultaSQL); 

    //strSomaDebitos  = calamGeral.converterVirgulaParaPontoEmValorMonetarioExcluindoPontosSeparadores(jtxfSomaDebitos.getText().trim());
    //strSomaCreditos = calamGeral.converterVirgulaParaPontoEmValorMonetarioExcluindoPontosSeparadores(jtxfSomaCreditos.getText().trim());

    //dblDiferenca = Double.parseDouble(strSomaDebitos.trim()) - Double.parseDouble(strSomaCreditos.trim());
    double dblDiferenca = 0;
    dblDiferenca = dblSomaDebitos - dblSomaCreditos;

    if(dblDiferenca > 0 || dblDiferenca < 0)
    {
      JOptionPane.showMessageDialog(ExcluirFaixaDeRegistrosPorClavesGui.this, "A soma dos D�bitos " + Double.toString(dblSomaDebitos) + "/n� diferente da soma dos Cr�ditos " + Double.toString(dblSomaCreditos), "Erro", JOptionPane.ERROR_MESSAGE);
      return;
    }
    //.....................Esvaziar Tabela Auxiliar ......
    ULancamAux  lancamaux  = new ULancamAux();
    UCalamGeral calamgeral = new UCalamGeral();
    int intErro = 0;
    setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
    intErro = lancamaux.esvaziarTabelaAuxiliar(); //conn);
    if(intErro > 0)
    {
       JOptionPane.showMessageDialog(ExcluirFaixaDeRegistrosPorClavesGui.this, "Erro esvaziando Tabela Auxiliar de Lancamentos\n" + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
       return;
    }
    //....................................................
    //--------------------- Copiar para Lancamaux --------------------
    String strCodigoNPF  = "";

    intErro = lancamaux.copiarRegistrosDaTabelaDeLancamentosParaTabelaAuxiliar(conn, lngCodigoInicial, lngCodigoFinal );

    if(intErro > 0)
    {
      JOptionPane.showMessageDialog(ExcluirFaixaDeRegistrosPorClavesGui.this, "Erro ao tentar copiar Lan�amento M�ltiplo a ser Excluido/npara a Tabela Auxiliar de Lancamentos\n" + calamGeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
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
      JOptionPane.showMessageDialog(ExcluirFaixaDeRegistrosPorClavesGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    if(conn == null){JOptionPane.showMessageDialog(null, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 

    m_titleAux.setText(m_dataLancAux.getTitle());
    m_tableAux.tableChanged(new TableModelEvent(m_dataLancAux));

   //...........................................

    //----------------- Excluir Faixa de Lancamentos da tabela LancaMENTOS --------------
    //intErro = lancamentos.excluirUmLancamentoMultiploDeLancamentos(conn, strCodigoNPF);
    intErro = lancamentos.excluirUmLancamentoMultiploDeLancamentos(conn, lngCodigoInicial, lngCodigoFinal);  
    if(intErro > 0)
    {
      JOptionPane.showMessageDialog(ExcluirFaixaDeRegistrosPorClavesGui.this, "Erro ao tentar copiar Lan�amento M�ltiplo a ser Excluido/npara a Tabela Auxiliar de Lancamentos\n" + calamGeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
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
      JOptionPane.showMessageDialog(ExcluirFaixaDeRegistrosPorClavesGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
      new ConsultarLancamentosGui(ExcluirFaixaDeRegistrosPorClavesGui.this, "Consultar Lancamentos",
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
  public void focoClaveInicial()
  {
     //JOptionPane.showMessageDialog(null, "Apertou F12");     
     jtxfClaveInicial.requestFocus();
  }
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
//  LancamauxTableData     m_dataLancAux = new LancamauxTableData();
//  protected JTable m_tableAux;
//  protected JLabel m_titleAux;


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



}
