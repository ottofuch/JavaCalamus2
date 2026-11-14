package javacalamusteste;

//DungaGui 23-01-2006 Dialog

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



/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class DungaGui extends JDialog //JFrame 
{
  String strDataInicial = "";
  String strDataFinal   = "";
  String strConsultaSQL = "";
  protected JTable       m_table;
  PlanoDeContasTableData m_data;
  protected JLabel m_title;
  String strTextoDoComplemento = ""; // m�ximo 70 caracteres


  JPanel contentPane;
  JPanel jpnlDatasDoPeriodo = new JPanel();
  JPanel jpnlExportar = new JPanel();
  JPanel jpnlArquivosGerados = new JPanel();
  JScrollPane jscrollpps = new JScrollPane(); // jscrollpps
  JLabel jlblSaldoEscolhido = new JLabel();
  Border border1;
  JLabel jlblDigiteAquiOTextoDoComplemento = new JLabel();
  JTextField jtxfTextoDoComplemento = new JTextField();
  JButton jbtnVoltar = new JButton();
  Border border2;
  TitledBorder titledBorder1;
  Border border3;
  TitledBorder titledBorder2;
  Border border4;
  JTextPane jtxpArquivosGerados  = new JTextPane();
  JLabel jlblDataInicial         = new JLabel();
  JTextField jtxfDataInicial     = new JTextField();
  JLabel jlblDataFinal           = new JLabel();
  JTextField jtxfDataFinal       = new JTextField();
  JRadioButton jrbtnSaldoInicial = new JRadioButton();
  JButton jbtnAtivar             = new JButton();
  JRadioButton jrbtnMovimento    = new JRadioButton();
  JRadioButton jrbtnSaldoFinal   = new JRadioButton();
  JLabel jlblTabelaDeContas      = new JLabel();
  final ButtonGroup group        = new ButtonGroup();

//  jrbtnSaldoInicial I
//  jrbtnMovimento    M
//  jrbtnSaldoFinal   F


  private Action SaldoInicial = new SaldoInicial();
  private Action Movimento    = new Movimento();
  private Action SaldoFinal   = new SaldoFinal();

  Connection conn = null;
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy; 

  //==================================================
  public DungaGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarDungaGui(conn); 
  }
  //--------------------------------------------------
  public DungaGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarDungaGui(conn); 
  }
  //--------------------------------------------------
  public DungaGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     executarDungaGui(conn); 
  }
  //--------------------------------------------------
  public void executarDungaGui(Connection con) 
  {
      Connection conn = null;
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
      jtxfTextoDoComplemento.requestFocus();

      //if(conn == null)
      // {
      //   //...............................................................
      //   try 
      //   {
      //      ConectarFirebird fireBird  = new ConectarFirebird();
      //      conn = fireBird.abrirBD();
      //      if(conn == null)
      //      {
      //        System.out.println("1. GerarDadosBasicosGui conec igual null");
      //      }
      //      else
      //      {
      //        System.out.println("2. GerarDadosBasicosGui conec NOT igual null");
      //      }
      //   }
      //   catch(Exception ex) 
      //   {
      //     ex.printStackTrace();
      //   }
      // } 
      // else
      // {
      //   System.out.println("GerarDadosBasicosGui conn diferente de null");
      // }  //fim if..else
       //.................................................

/*
      //...................................................

         strConsultaSQL = "SELECT * from planodecontas where tipodeconta = 'A'";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(DungaGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         //JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "Ponto 3" , "Error", JOptionPane.ERROR_MESSAGE);

         m_table.tableChanged(new TableModelEvent(m_data));
        //.............................
        UPlanoContas planodecontas = new UPlanoContas();
        strDataInicial = planodecontas.obterDataInicial(conn,"/");
        jtxfDataInicial.setText(strDataInicial.trim());

        strDataFinal   = planodecontas.obterDataFinal(conn,"/");
        jtxfDataFinal.setText(strDataFinal.trim());
        //.............................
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
 
  //==================================================  
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();

    jtxfDataFinal.setText("00-00-0000");
    jtxfDataFinal.setBounds(new Rectangle(26, 83, 104, 21));
    jtxfDataFinal.setFocusable(false);
    jtxfDataFinal.setBackground(Color.orange);

    jlblDataFinal.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblDataFinal.setText("Data Final");
    jlblDataFinal.setBounds(new Rectangle(16, 63, 110, 15));
    jlblDataFinal.setFont(new java.awt.Font("Dialog", 0, 11));

    border1 = BorderFactory.createBevelBorder(BevelBorder.LOWERED,Color.white,Color.white,new Color(103, 101, 98),new Color(148, 145, 140));

    border2 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder1 = new TitledBorder(border2, " Datas do Per�odo ");
    titledBorder1 = new TitledBorder(border2, " Datas do Per�odo ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border3 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder2 = new TitledBorder(border3," Exportar");
    titledBorder2 = new TitledBorder(border3, " Exportar ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border4 = new EtchedBorder(EtchedBorder.RAISED,Color.white,new Color(148, 145, 140));
    contentPane.setLayout(null);

    this.setSize(new Dimension(717, 424));
    this.setTitle("Dunga: Exportar Saldo Inicial, ou Movimento, ou Saldo Final  23-01-2006 Dialog");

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


    jpnlDatasDoPeriodo.setBackground(Color.green);
    jpnlDatasDoPeriodo.setBorder(titledBorder1);
    jpnlDatasDoPeriodo.setBounds(new Rectangle(19, 19, 149, 121));
    jpnlDatasDoPeriodo.setLayout(null);
    jpnlExportar.setBackground(Color.cyan);
    jpnlExportar.setBorder(titledBorder2);
    jpnlExportar.setBounds(new Rectangle(213, 18, 148, 158));
    jpnlExportar.setLayout(null);
    jpnlArquivosGerados.setBorder(border4);
    jpnlArquivosGerados.setBounds(new Rectangle(400, 11, 276, 177));
    jpnlArquivosGerados.setLayout(null);
    jscrollpps.setBounds(new Rectangle(19, 248, 657, 121));

    jlblSaldoEscolhido.setFont(new java.awt.Font("Dialog", 1, 13));
    jlblSaldoEscolhido.setForeground(Color.blue);
    jlblSaldoEscolhido.setBorder(border1);
    jlblSaldoEscolhido.setHorizontalAlignment(SwingConstants.CENTER);
    jlblSaldoEscolhido.setText("SALDO FINAL");
    jlblSaldoEscolhido.setBounds(new Rectangle(20, 150, 141, 27));

    jlblDigiteAquiOTextoDoComplemento.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblDigiteAquiOTextoDoComplemento.setText("Digite aqu� o Texto do Complemento (at� 70 caracteres) F12");
    jlblDigiteAquiOTextoDoComplemento.setBounds(new Rectangle(20, 181, 350, 17));
    jlblDigiteAquiOTextoDoComplemento.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfTextoDoComplemento.setText("");
    jtxfTextoDoComplemento.setBounds(new Rectangle(21, 197, 465, 24));

    jbtnVoltar.setBounds(new Rectangle(545, 197, 73, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxpArquivosGerados.setForeground(Color.blue);                                                                      //"\n" +            
    jtxpArquivosGerados.setText("   Arquivos Gerados:\n" + "       DunigInic.txt\n" + "       DungMov.txt\n" + "       DungFin.txt\n" + " Para poderem ser novamente importados\n" + " estes arquivos devem ser renomeados para\n" +  "\n" + "       Lancamen.txt\n");
    jtxpArquivosGerados.setBounds(new Rectangle(15, 7, 250, 160)); //245
    jtxpArquivosGerados.setFocusable(false);

    jlblDataInicial.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblDataInicial.setText("Data Inicial");
    jlblDataInicial.setBounds(new Rectangle(13, 20, 78, 15));
    jlblDataInicial.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfDataInicial.setText("00-00-0000");
    jtxfDataInicial.setBounds(new Rectangle(23, 35, 108, 21));
    jtxfDataInicial.setFocusable(false);
    jtxfDataInicial.setBackground(Color.orange);

    jbtnAtivar.setBounds(new Rectangle(26, 113, 81, 25));
    jbtnAtivar.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnAtivar.setMargin(new Insets(2, 1, 2, 1));
    jbtnAtivar.setText("Ativar F8");
    jbtnAtivar.setFocusable(false);
    jbtnAtivar.setFont(new java.awt.Font("Dialog", 0, 11));

    jrbtnSaldoInicial = new JRadioButton(SaldoInicial);
    jrbtnSaldoInicial.setBackground(Color.cyan);
    jrbtnSaldoInicial.setFont(new java.awt.Font("Dialog", 1, 11));
    jrbtnSaldoInicial.setMargin(new Insets(2, 1, 2, 1));
    //jrbtnSaldoInicial.setText("Saldo Inicial F2");
    jrbtnSaldoInicial.setBounds(new Rectangle(16, 25, 110, 23));
    jrbtnSaldoInicial.setFocusable(false);
    jrbtnSaldoInicial.setFont(new java.awt.Font("Dialog", 0, 11));

    jrbtnMovimento = new JRadioButton(Movimento); 
    jrbtnMovimento.setBackground(Color.cyan);
    jrbtnMovimento.setFont(new java.awt.Font("Dialog", 1, 11));
    //jrbtnMovimento.setText("Movimento F3");
    jrbtnMovimento.setBounds(new Rectangle(17, 54, 110, 23));
    jrbtnMovimento.setFocusable(false);
    jrbtnMovimento.setFont(new java.awt.Font("Dialog", 0, 11));

    jrbtnSaldoFinal= new JRadioButton(SaldoFinal);
    jrbtnSaldoFinal.setBackground(Color.cyan);
    jrbtnSaldoFinal.setSelected(true);
    jrbtnSaldoFinal.setFont(new java.awt.Font("Dialog", 1, 11));
    jrbtnSaldoFinal.setSelected(true);
    //jrbtnSaldoFinal.setText("Saldo Final F5");
    jrbtnSaldoFinal.setBounds(new Rectangle(17, 84, 114, 23));
    jrbtnSaldoFinal.setFocusable(false);
    jrbtnSaldoFinal.setFont(new java.awt.Font("Dialog", 0, 11));

    jrbtnSaldoInicial.setActionCommand("inicial");
    jrbtnMovimento.setActionCommand("movimento");
    jrbtnSaldoFinal.setActionCommand("final");  


    group.add(jrbtnSaldoInicial);
    group.add(jrbtnMovimento);
    group.add(jrbtnSaldoFinal);


    jlblTabelaDeContas.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblTabelaDeContas.setText("Tabela de Contas");
    jlblTabelaDeContas.setBounds(new Rectangle(19, 232, 112, 15));
    jlblTabelaDeContas.setFont(new java.awt.Font("Dialog", 0, 11));

    contentPane.add(jpnlArquivosGerados, null);

    jpnlArquivosGerados.add(jtxpArquivosGerados, null);
    jpnlDatasDoPeriodo.add(jlblDataInicial, null);
    jpnlDatasDoPeriodo.add(jtxfDataInicial, null);
    jpnlDatasDoPeriodo.add(jlblDataFinal, null);
    jpnlDatasDoPeriodo.add(jtxfDataFinal, null);

    contentPane.add(jlblSaldoEscolhido, null);
    contentPane.add(jlblDigiteAquiOTextoDoComplemento, null);
    contentPane.add(jtxfTextoDoComplemento, null);
    contentPane.add(jpnlDatasDoPeriodo, null);

    jpnlExportar.add(jrbtnSaldoInicial, null);
    jpnlExportar.add(jrbtnMovimento, null);
    jpnlExportar.add(jrbtnSaldoFinal, null);
    jpnlExportar.add(jbtnAtivar, null);

    contentPane.add(jbtnVoltar, null);
    contentPane.add(jlblTabelaDeContas, null);
    contentPane.add(jscrollpps, null);
    contentPane.add(jpnlExportar, null);

    //......................................
    m_data = new PlanoDeContasTableData();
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
    for(int k=0; k< m_data.getColumnCount(); k++)
    {
      DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
      renderer.setHorizontalAlignment(PlanoDeContasTableData.m_columns[k].m_alignment);
      TableColumn column = new TableColumn(k, PlanoDeContasTableData.m_columns[k].m_width, renderer, null);
      m_table.addColumn(column);
      //intK += 1;
    } 
    JTableHeader header = m_table.getTableHeader();
    header.setUpdateTableInRealTime(false);
    //
    jscrollpps.getViewport().setBackground(m_table.getBackground());
    jscrollpps.getViewport().add(m_table);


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
       jbtnAtivar.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent ev)
         {
           jbtnAtivar_actionPerformed(ev);
         }
       });
       //.......................................

      //...................................................

         strConsultaSQL = "SELECT * from planodecontas where tipodeconta = 'A'";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(DungaGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         //JOptionPane.showMessageDialog(MostrarPlanoDeContasGui.this, "Ponto 3" , "Error", JOptionPane.ERROR_MESSAGE);

         m_table.tableChanged(new TableModelEvent(m_data));
        //.............................
        UPlanoContas planodecontas = new UPlanoContas();
        strDataInicial = planodecontas.obterDataInicial(conn,"/");
        jtxfDataInicial.setText(strDataInicial.trim());

        strDataFinal   = planodecontas.obterDataFinal(conn,"/");
        jtxfDataFinal.setText(strDataFinal.trim());
        //.............................

        this.setVisible(true);



  } //Fim Init
  //==============================================

  void jbtnAtivar_actionPerformed(ActionEvent ev)
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
        ativar();

 /* ativar
        int intErro = 0;

        //----------------------------------------------
        if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
              "Deseja mesmo exportar?",
               null, //BOX_TITLE,
               JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
        {
          return;
        }
        
        strTextoDoComplemento = jtxfTextoDoComplemento.getText(); 
        strTextoDoComplemento = strTextoDoComplemento.trim();
        if(strTextoDoComplemento.length() > 70)
        {
          strTextoDoComplemento = strTextoDoComplemento.substring(0,70);
          if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
              "O texto complemento tem mais de 70 caracteres e ser� truncado.\nDeseja continuar assim mesmo?",
               null, //BOX_TITLE,
               JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
          {
            return;
          }
        }         
        if(strTextoDoComplemento.length() < 1)
        {
          if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
              "O texto complemento est� vazio e ser� usado texto padr�o.\nDeseja continuar assim mesmo?",
               null, //BOX_TITLE,
               JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
          {
            return;
          }
        }         

        //^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
        UPlanoContas planodecontas = new UPlanoContas();
        UCalamGeral  calamgeral    = new UCalamGeral();
//01110
        String choice = group.getSelection().getActionCommand();
        
        //.................................  
        if(choice.equals("inicial") == true)   // 1
        {
          jlblSaldoEscolhido.setText("SALDO INICIAL");
          intErro = planodecontas.dunga(conn, 1, strTextoDoComplemento);
          if(intErro > 0) 
          {
             JOptionPane.showMessageDialog(DungaGui.this, "Error " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
             jlblSaldoEscolhido.setText("SALDO FINAL");
             return;
          }
        } 
        if(choice.equals("movimento") == true) // 2
        {
          jlblSaldoEscolhido.setText("MOVIMENTO");
          intErro = planodecontas.dunga(conn, 2, strTextoDoComplemento);
          if(intErro > 0) 
          {
             JOptionPane.showMessageDialog(DungaGui.this, "Error " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
             jlblSaldoEscolhido.setText("SALDO FINAL");
             return;
          }
        }
        if(choice.equals("final") == true)     // 3
        {
          jlblSaldoEscolhido.setText("SALDO FINAL");
          intErro = planodecontas.dunga(conn, 3, strTextoDoComplemento);
          if(intErro > 0) 
          {
             JOptionPane.showMessageDialog(DungaGui.this, "Error " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
             jlblSaldoEscolhido.setText("SALDO FINAL");
             return;
          }
        }
*/
      //^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
      }
    };
    SwingUtilities.invokeLater(updater);
  }

  //==============================================

  //Overridden so we can exit when window is closed
  protected void processWindowEvent(WindowEvent e) {
    super.processWindowEvent(e);
    if (e.getID() == WindowEvent.WINDOW_CLOSING) {
      System.exit(0);
    }
  }
  //DungaGui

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
          DungaGui d = new DungaGui(f, "Dunga",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

      //DungaGui frame = new DungaGui();
      //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      //frame.setVisible(true);
    }

  //============================================================================
 
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 

       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
        if(
             aComponent.equals(jtxpArquivosGerados)    ||
             aComponent.equals(jtxfTextoDoComplemento) ||
             aComponent.equals(jtxfDataInicial)        ||
             aComponent.equals(jtxfDataFinal)          ||
             aComponent.equals(jbtnVoltar)             || // F4
             aComponent.equals(jbtnAtivar)             || // F8
             aComponent.equals(jrbtnSaldoInicial)      || // Alt+I
             aComponent.equals(jrbtnMovimento)         || // Alt+M
             aComponent.equals(jrbtnSaldoFinal)           // Alt+F
          )
        {
           return DungaGui.this;
        } 
        return DungaGui.this;
     } 

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
        if(
             aComponent.equals(jtxpArquivosGerados)    ||
             aComponent.equals(jtxfTextoDoComplemento) ||
             aComponent.equals(jtxfDataInicial)        ||
             aComponent.equals(jtxfDataFinal)          ||
             aComponent.equals(jbtnVoltar)             || // F4
             aComponent.equals(jbtnAtivar)             || // F8
             aComponent.equals(jrbtnSaldoInicial)      || // Alt+I
             aComponent.equals(jrbtnMovimento)         || // Alt+M
             aComponent.equals(jrbtnSaldoFinal)           // Alt+F
          )
        {
           return DungaGui.this;
        } 
        return DungaGui.this;
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
         return DungaGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return DungaGui.this; 
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
         return DungaGui.this;
     }

   }

  //=================================================

  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if(     keyCode == KeyEvent.VK_F4)   {voltar()      ;}
      else if(keyCode == KeyEvent.VK_F2)   {saldoInicial();} // Alt+I  F2
      else if(keyCode == KeyEvent.VK_F3)   {movimento()   ;} // Alt+M  F3
      else if(keyCode == KeyEvent.VK_F5)   {saldoFinal()  ;} // Alt+F  F5
      else if(keyCode == KeyEvent.VK_F8)   {ativar()      ;}
      else if(keyCode == KeyEvent.VK_F12)  {jtxfTextoDoComplemento.requestFocus(); }
    }
    public void keyReleased(KeyEvent event)
    {
    }
    public void keyTyped(KeyEvent event)
    {
    }
  } //Fim class KeyHandler


/*
  .jtxpArquivosGerados
  .jtxfTextoDoComplemento
  .jtxfDataInicial
  .jtxfDataFinal
  .jrbtnSaldoInicial I
  .jrbtnMovimento    M
  .jrbtnSaldoFinal   F
  .jbtnVoltar        F4
  jbtnAtivar        F8
*/

  //------------------------------------------------------------------- 
  //                           F2
  public void saldoInicial()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F2" );
    jrbtnSaldoInicial.setSelected(true);
    jlblSaldoEscolhido.setText("SALDO INICIAL");
  }
  //-------------------------------------------------------------------
  //                           F3
  public void movimento()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F3" );
    jrbtnMovimento.setSelected(true);
    jlblSaldoEscolhido.setText("MOVIMENTO");
  }
  //-------------------------------------------------------------------
  //                           F5
  public void saldoFinal()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F5" );
    jrbtnSaldoFinal.setSelected(true);
    jlblSaldoEscolhido.setText("SALDO FINAL");
  }
  //-------------------------------------------------------------------
  //  jbtnVoltar               F4
  public void voltar()
  { 
    dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //               F8
  public void ativar()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F8 Falta Implementar" );

        int intErro = 0;

        //----------------------------------------------
        if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
              "Deseja mesmo exportar?",
               null, //BOX_TITLE,
               JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
        {
          return;
        }
        
        strTextoDoComplemento = jtxfTextoDoComplemento.getText(); 
        strTextoDoComplemento = strTextoDoComplemento.trim();
        if(strTextoDoComplemento.length() > 70)
        {
          strTextoDoComplemento = strTextoDoComplemento.substring(0,70);
          if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
              "O texto complemento tem mais de 70 caracteres e ser� truncado.\nDeseja continuar assim mesmo?",
               null, //BOX_TITLE,
               JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
          {
            return;
          }
        }         
        if(strTextoDoComplemento.length() < 1)
        {
          if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
              "O texto complemento est� vazio e ser� usado texto padr�o.\nDeseja continuar assim mesmo?",
               null, //BOX_TITLE,
               JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
          {
            return;
          }
        }         

        //^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
        UPlanoContas planodecontas = new UPlanoContas();
        UCalamGeral  calamgeral    = new UCalamGeral();
        String choice = group.getSelection().getActionCommand();
        
        //.................................  
        if(choice.equals("inicial") == true)   // 1
        {
          jlblSaldoEscolhido.setText("SALDO INICIAL");
          intErro = planodecontas.dunga(conn, 1, strTextoDoComplemento);
          if(intErro > 0) 
          {
             JOptionPane.showMessageDialog(DungaGui.this, "Error " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
             jlblSaldoEscolhido.setText("SALDO FINAL");
             return;
          }
        } 
        if(choice.equals("movimento") == true) // 2
        {
          jlblSaldoEscolhido.setText("MOVIMENTO");
          intErro = planodecontas.dunga(conn, 2, strTextoDoComplemento);
          if(intErro > 0) 
          {
             JOptionPane.showMessageDialog(DungaGui.this, "Error " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
             jlblSaldoEscolhido.setText("SALDO FINAL");
             return;
          }
        }
        if(choice.equals("final") == true)     // 3
        {
          jlblSaldoEscolhido.setText("SALDO FINAL");
          intErro = planodecontas.dunga(conn, 3, strTextoDoComplemento);
          if(intErro > 0) 
          {
             JOptionPane.showMessageDialog(DungaGui.this, "Error " + calamgeral.textoDeErro(intErro), "Erro", JOptionPane.ERROR_MESSAGE);
             jlblSaldoEscolhido.setText("SALDO FINAL");
             return;
          }
        }
  }
  //-------------------------------------------------------------------  

  //=================================================
  //====================== Alt + Tecla ==============
  //jrbtnSaldoInicial I  F2
  //jrbtnMovimento    M  F3
  //jrbtnSaldoFinal   F  F5
  //.......................................................
  //  SaldoInicial                    I
  public class SaldoInicial extends AbstractAction 
  {
    public SaldoInicial() 
    {
      putValue(NAME, "Saldo Inicial F2");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_I));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+I");
      jlblSaldoEscolhido.setText("SALDO INICIAL");
    }
  }
  //------------------------------------------------------
  //   Movimento                      M
  public class Movimento extends AbstractAction 
  {
    public Movimento() 
    {
      putValue(NAME, "Movimento F3");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_M));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+M");
      jlblSaldoEscolhido.setText("MOVIMENTO");
    }
  }
  //------------------------------------------------------
  //  SaldoFinal                        F
  public class SaldoFinal extends AbstractAction 
  {
    public SaldoFinal() 
    {
      putValue(NAME, "Saldo Final F5");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_F));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+F");
      jlblSaldoEscolhido.setText("SALDO FINAL");
    }
  }
  //------------------------------------------------------

  //======================================================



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
