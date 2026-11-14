package javacalamusteste;

// MudarDataLancamentoMultiploGui  23-01-2006 Dialog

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

public class MudarDataLancamentoMultiploGui extends JDialog //JFrame 
{
  int intPosicao  = 0;

  protected JTable m_table;
  protected LancamentosTableData m_data;
  protected JLabel m_title;

  String strConsultaSQL = ""; 
  String linha         ; //= "C:\\DelphiCalamusCLX\\CALAMUSIDK.GDB";
  String nomeServidor  ;


  JPanel contentPane;
  JTextArea jtxaRoteiro = new JTextArea();
  JPanel jpnlNovaData = new JPanel();
  Border border1;
  TitledBorder titledBorder1;

  JPanel jpnlLancamentoMultiplo = new JPanel();
  Border border2;
  TitledBorder titledBorder2;

  JButton jbtnVoltar = new JButton();
  JLabel jlblLancamentoMultiplo = new JLabel();
  Border border3;
  JPanel jpnlNavegar = new JPanel();
  Border border4;
  JScrollPane jscrollpps = new JScrollPane();
  Border border5;
  Border border6;
  JButton jbtnInicio = new JButton();
  JButton jbtnAnterior = new JButton();
  JButton jbtnSeguinte = new JButton();
  JButton jbtnFim = new JButton();
  JLabel jlblDataAtual = new JLabel();
  JLabel jlblNovaData = new JLabel();
  JTextField jtxfDataAtual = new JTextField();
  JTextField jtxfNovaData = new JTextField();
  JButton jbtnConfirmarNovaData = new JButton();
  JLabel jlblCodigoNao = new JLabel();
  JLabel jlblPrimeiraFormula = new JLabel();
  JTextField jtxfCodigoNaoPrimeiraFormula = new JTextField();
  JButton jbtnMudarData = new JButton();

  int intStatus = 0; //0 = Inativo | 1 = Nova Data Confirmada

  Connection conn = null;
  String strMensagem = "";

  long       lngCodigoNPF = 0;
  String     strDataAtual = "";
  String strInicioDoPeriodoContabil = "" ;
  String strFimDoPeriodoContabil    = "";

  String strCodigoNPF = "";
  Long   lngCodNPF;//    = 0;

  static MyOwnFocusTraversalPolicy newPolicy; 

  //=======================================================
  public MudarDataLancamentoMultiploGui(Frame f, String title, String message,String strVelhaData, long lngCNPF) 
  {
    super(f, title, true);
    strMensagem = message;
    strDataAtual = strVelhaData;
    lngCodigoNPF = lngCNPF;
    executarMudarDataLancamentoMultiploGui(conn);  
  }
  //--------------------------------------------------------
  public MudarDataLancamentoMultiploGui(Frame f, String title, String message, Connection con, 
                 String strVelhaData, long lngCNPF, 
                 String strPeriodoContabilInicio, 
                 String strPeriodoContabilFim) 
  {
    super(f, title, true);
    strMensagem = message;
    conn = con;
    strDataAtual = strVelhaData;
    lngCodigoNPF = lngCNPF;
    strInicioDoPeriodoContabil = strPeriodoContabilInicio.trim(); 
    strFimDoPeriodoContabil    = strPeriodoContabilFim.trim();
    executarMudarDataLancamentoMultiploGui(conn);  
  }
  public MudarDataLancamentoMultiploGui(JDialog f, String title, String message, Connection con, 
                 String strVelhaData, long lngCNPF, 
                 String strPeriodoContabilInicio, 
                 String strPeriodoContabilFim) 
  {
    super(f, title, true);
    strMensagem = message;
    conn = con;
    strDataAtual = strVelhaData;
    lngCodigoNPF = lngCNPF;
    strInicioDoPeriodoContabil = strPeriodoContabilInicio.trim(); 
    strFimDoPeriodoContabil    = strPeriodoContabilFim.trim();
    executarMudarDataLancamentoMultiploGui(conn);  
  }
  //--------------------------------------------------------
  public void executarMudarDataLancamentoMultiploGui(Connection con) 
  {
    strCodigoNPF   = "";
    lngCodNPF      = new Long(lngCodigoNPF);
    strCodigoNPF   = lngCodNPF.toString();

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
        ativarConexaoFirebird();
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
//      jtxfDataAtual.setText(strDataAtual);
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

       //...........................................
/*
      jtxfDataAtual.setText(strDataAtual);
      jtxfCodigoNaoPrimeiraFormula.setText(strCodigoNPF);

       String strCNPF = "";
       strCNPF = Long.toString(lngCodigoNPF);
       //JOptionPane.showMessageDialog(MudarDataLancamentoMultiploGui.this, "strCNPF " + strCNPF, "Acompanhamento", JOptionPane.ERROR_MESSAGE);

         strConsultaSQL = "SELECT * from lancamentos where NaoPrimeiraFormula = " + strCNPF.trim();
 
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(MudarDataLancamentoMultiploGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));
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

  //========================================================

  //--------------------------------------------------------
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();

    //  border1 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Nova Data");
    //...................................................................
    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    titledBorder1 = new TitledBorder(border1, " Nova Data ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    //    border2 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Lan�amento M�ltiplo ");
    //...................................................................
    border2 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    titledBorder2 = new TitledBorder(border2, " Lan�amento M�ltiplo ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border3 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border4 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border5 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border6 = BorderFactory.createBevelBorder(BevelBorder.LOWERED,Color.white,Color.white,new Color(124, 124, 124),new Color(178, 178, 178));

    jtxaRoteiro.setForeground(Color.blue);
    jtxaRoteiro.setBorder(border6);
    //jtxaRoteiro.setText("Roteiro de Execu��o");
    jtxaRoteiro.setText(
    " Instru��es:\n" + 
    " 1) Digitar a Nova Data\n" +
    " 2) Apertar [Confirmar Nova Data]\n" +
    //" 3) Digitar o Codigo do Grupo\n" +
    //"    de Lan�amentos (N�o \n" +
    //"   Primei ra F�rmula)\n" +
    " 3) Apertar [Mudar a Data F8]\n" +
    " 4) Confirmar a grava��o\n" +
    " 5) Voltar");

    jtxaRoteiro.setLineWrap(true);
    jtxaRoteiro.setBounds(new Rectangle(24, 25, 184, 167));
    jtxaRoteiro.setFocusable(false);

    contentPane.setLayout(null);

    this.setSize(new Dimension(684, 442));
    this.setTitle("Mudar data de Lan�amento M�ltiplo  23-01-2006 Dialog");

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


    jpnlNovaData.setBackground(Color.cyan);
    jpnlNovaData.setBorder(border1);
    jpnlNovaData.setBounds(new Rectangle(222, 16, 186, 177));
    jpnlNovaData.setLayout(null);
    jpnlNovaData.setBorder(titledBorder1);


    jpnlLancamentoMultiplo.setBackground(Color.yellow);
    jpnlLancamentoMultiplo.setBorder(border2);
    jpnlLancamentoMultiplo.setBounds(new Rectangle(417, 16, 163, 167));
    jpnlLancamentoMultiplo.setLayout(null);
    jpnlLancamentoMultiplo.setBorder(titledBorder2);

    jbtnVoltar.setBounds(new Rectangle(589, 85, 71, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);

    jlblLancamentoMultiplo.setBackground(Color.lightGray);
    jlblLancamentoMultiplo.setBorder(border3);
    jlblLancamentoMultiplo.setHorizontalAlignment(SwingConstants.CENTER);
    jlblLancamentoMultiplo.setText("Lan�amento M�ltiplo cuja data deve ser mudada");
    jlblLancamentoMultiplo.setBounds(new Rectangle(22, 212, 289, 23));
    jlblLancamentoMultiplo.setFont(new java.awt.Font("Dialog", 0, 12));

    jpnlNavegar.setBackground(Color.gray);
    jpnlNavegar.setBorder(border4);
    jpnlNavegar.setBounds(new Rectangle(326, 193, 328, 47));
    jpnlNavegar.setLayout(null);

    jscrollpps.setBorder(border5);
    jscrollpps.setBounds(new Rectangle(24, 243, 633, 145));
    jscrollpps.setFocusable(false);

    jbtnInicio.setBounds(new Rectangle(25, 11, 46, 25));
    jbtnInicio.setMargin(new Insets(2, 1, 2, 1));
    jbtnInicio.setText("<<");
    jbtnInicio.setFocusable(false);
    jbtnInicio.setFont(new java.awt.Font("Dialog", 0, 12));

    jbtnAnterior.setBounds(new Rectangle(95, 10, 50, 25));
    jbtnAnterior.setMargin(new Insets(2, 1, 2, 1));
    jbtnAnterior.setText("<");
    jbtnAnterior.setFocusable(false);
    jbtnAnterior.setFont(new java.awt.Font("Dialog", 0, 12));

    jbtnSeguinte.setBounds(new Rectangle(170, 11, 54, 25));
    jbtnSeguinte.setMargin(new Insets(2, 1, 2, 1));
    jbtnSeguinte.setText(">");
    jbtnSeguinte.setFocusable(false);
    jbtnSeguinte.setFont(new java.awt.Font("Dialog", 0, 12));

    jbtnFim.setBounds(new Rectangle(248, 12, 53, 25));
    jbtnFim.setMargin(new Insets(2, 1, 2, 1));
    jbtnFim.setText(">>");
    jbtnFim.setFocusable(false);
    jbtnFim.setFont(new java.awt.Font("Dialog", 0, 12));

    jlblDataAtual.setHorizontalAlignment(SwingConstants.CENTER);
    jlblDataAtual.setText("Data Atual");
    jlblDataAtual.setBounds(new Rectangle(33, 26, 90, 15));
    jlblDataAtual.setFont(new java.awt.Font("Dialog", 0, 12));

    jlblNovaData.setHorizontalAlignment(SwingConstants.CENTER);
    jlblNovaData.setText("Nova Data");
    jlblNovaData.setBounds(new Rectangle(45, 71, 74, 15));
    jlblNovaData.setFont(new java.awt.Font("Dialog", 0, 12));

    jtxfDataAtual.setText("00-00-0000");
    jtxfDataAtual.setBounds(new Rectangle(51, 42, 84, 21));
    jtxfDataAtual.setFocusable(false); 
    jtxfDataAtual.setBackground(Color.orange);

    jtxfNovaData.setText("");
    jtxfNovaData.setBounds(new Rectangle(53, 86, 86, 21));

    jbtnConfirmarNovaData.setBounds(new Rectangle(17, 122, 151, 25));
    jbtnConfirmarNovaData.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnConfirmarNovaData.setMargin(new Insets(2, 1, 2, 1));
    jbtnConfirmarNovaData.setText("Confirmar Nova Data F5");
    jbtnConfirmarNovaData.setFocusable(false);

    jlblCodigoNao.setHorizontalAlignment(SwingConstants.CENTER);
    jlblCodigoNao.setText("C�digo N�o");
    jlblCodigoNao.setBounds(new Rectangle(35, 26, 91, 15));
    jlblCodigoNao.setFont(new java.awt.Font("Dialog", 0, 12));

    jlblPrimeiraFormula.setHorizontalAlignment(SwingConstants.CENTER);
    jlblPrimeiraFormula.setText("Primeira F�rmula");
    jlblPrimeiraFormula.setBounds(new Rectangle(30, 43, 107, 15));
    jlblPrimeiraFormula.setFont(new java.awt.Font("Dialog", 0, 12));

    jtxfCodigoNaoPrimeiraFormula.setText("C�digo N�o Primeira F�rmula");
    jtxfCodigoNaoPrimeiraFormula.setBounds(new Rectangle(38, 71, 80, 21));
    jtxfCodigoNaoPrimeiraFormula.setFocusable(false);
    jtxfCodigoNaoPrimeiraFormula.setBackground(Color.orange);

    jbtnMudarData.setBounds(new Rectangle(19, 116, 119, 25));
    jbtnMudarData.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnMudarData.setMargin(new Insets(2, 1, 2, 1));
    jbtnMudarData.setText("Mudar a Data F8");
    jbtnMudarData.setFocusable(false);

    jpnlNavegar.add(jbtnInicio, null);
    jpnlNavegar.add(jbtnFim, null);
    jpnlNavegar.add(jbtnSeguinte, null);
    jpnlNavegar.add(jbtnAnterior, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jlblLancamentoMultiplo, null);
    contentPane.add(jscrollpps, null);
    contentPane.add(jpnlLancamentoMultiplo, null);
    jpnlNovaData.add(jlblNovaData, null);
    jpnlNovaData.add(jtxfDataAtual, null);
    jpnlNovaData.add(jtxfNovaData, null);
    jpnlNovaData.add(jlblDataAtual, null);
    jpnlNovaData.add(jbtnConfirmarNovaData, null);
    contentPane.add(jtxaRoteiro, null);
    contentPane.add(jpnlNovaData, null);
    jpnlLancamentoMultiplo.add(jbtnMudarData, null);
    jpnlLancamentoMultiplo.add(jtxfCodigoNaoPrimeiraFormula, null);
    jpnlLancamentoMultiplo.add(jlblCodigoNao, null);
    jpnlLancamentoMultiplo.add(jlblPrimeiraFormula, null);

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



    contentPane.add(jpnlNavegar, null);

    //this.setVisible(true);

    //.......................................
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar();
        //dispose();  //System.exit(0);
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
    jbtnAnterior.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        anterior();   
      }
    });
    jbtnSeguinte.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         seguinte();   
      }
    });
    jbtnFim.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         fim();   
      }
    });
    jbtnConfirmarNovaData.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         confirmarNovaData();   
      }
    });
    jbtnMudarData.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        mudarData();   
      }
    });
    //########################################################
      jtxfDataAtual.setText(strDataAtual);
      jtxfCodigoNaoPrimeiraFormula.setText(strCodigoNPF);

       String strCNPF = "";
       strCNPF = Long.toString(lngCodigoNPF);
       //JOptionPane.showMessageDialog(MudarDataLancamentoMultiploGui.this, "strCNPF " + strCNPF, "Acompanhamento", JOptionPane.ERROR_MESSAGE);

         strConsultaSQL = "SELECT * from lancamentos where NaoPrimeiraFormula = " + strCNPF.trim();
 
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(MudarDataLancamentoMultiploGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));
       //.................................................

    //########################################################

    this.setVisible(true);

  } //Fim Init

  //Overridden so we can exit when window is closed
  protected void processWindowEvent(WindowEvent e) 
   {
    super.processWindowEvent(e);
    if (e.getID() == WindowEvent.WINDOW_CLOSING) 
    {
      dispose();  //System.exit(0);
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
          MudarDataLancamentoMultiploGui d = new MudarDataLancamentoMultiploGui(f, "Mudar Data de Lancamento Multiplo", "Versao JDialog","01.06.2000", 1);          
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

   //MudarDataLancamentoMultiploGui frame = new MudarDataLancamentoMultiploGui("01.06.2000", 1);
   //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
   //frame.setVisible(true);
 }

  //==================================================================================
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 
       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if(
             aComponent.equals(jtxfDataAtual)                ||
             aComponent.equals(jtxfNovaData)                 ||
             aComponent.equals(jtxfCodigoNaoPrimeiraFormula) ||
             aComponent.equals(jtxaRoteiro)                  ||
             aComponent.equals(jbtnVoltar)                   || // F4 
             aComponent.equals(jbtnInicio)                   || // Home
             aComponent.equals(jbtnAnterior)                 || // Page Down
             aComponent.equals(jbtnSeguinte)                 || // Page Up
             aComponent.equals(jbtnFim)                      || // End
             aComponent.equals(jbtnConfirmarNovaData)        || // F5
             aComponent.equals(jbtnMudarData)                || // F9
             aComponent.equals(jscrollpps)
          )
        {
           return MudarDataLancamentoMultiploGui.this;
        } 
        return MudarDataLancamentoMultiploGui.this;
     } 

/* ottto
  jtxfDataAtual
  jtxfNovaData
  jtxfCodigoNaoPrimeiraFormula

  jtxaRoteiro

  jbtnVoltar            F4 
  jbtnInicio            Home
  jbtnAnterior          Page Down
  jbtnSeguinte          Page Up
  jbtnFim               End
  jbtnConfirmarNovaData F5
  jbtnMudarData         F9

  jscrollpps

*/

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
         if(
             aComponent.equals(jtxfDataAtual)                ||
             aComponent.equals(jtxfNovaData)                 ||
             aComponent.equals(jtxfCodigoNaoPrimeiraFormula) ||
             aComponent.equals(jtxaRoteiro)                  ||
             aComponent.equals(jbtnVoltar)                   || // F4 
             aComponent.equals(jbtnInicio)                   || // Home
             aComponent.equals(jbtnAnterior)                 || // Page Down
             aComponent.equals(jbtnSeguinte)                 || // Page Up
             aComponent.equals(jbtnFim)                      || // End
             aComponent.equals(jbtnConfirmarNovaData)        || // F5
             aComponent.equals(jbtnMudarData)                || // F9
             aComponent.equals(jscrollpps)
          )
        {
           return MudarDataLancamentoMultiploGui.this;
        } 
        return MudarDataLancamentoMultiploGui.this;
     }
     public Component getDefaultComponent(Container focusCycleRoot) 
     {
       return MudarDataLancamentoMultiploGui.this;
     } 
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return MudarDataLancamentoMultiploGui.this; 
     }
     public Component getFirstComponent(Container focusCycleRoot) 
     { 
       return MudarDataLancamentoMultiploGui.this;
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
              keyCode == KeyEvent.VK_F5)  {confirmarNovaData() ;} 
      else if(keyCode == KeyEvent.VK_F4)  {voltar()            ;}
      else if(keyCode == KeyEvent.VK_F8)  {mudarData()         ;}
      else if(keyCode == KeyEvent.VK_F12) {focalizarNovaData() ;}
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
  //  jbtnInicio            Home
  public void inicio()
  {
    JOptionPane.showMessageDialog(null,"Apertou Home" );
  }
  //-------------------------------------------------------------------
  //  jbtnAnterior          Page Down
  public void anterior()
  {
    JOptionPane.showMessageDialog(null,"Apertou Page Down" );
  }
  //-------------------------------------------------------------------
  //  jbtnSeguinte          Page Up
  public void seguinte()
  {
    JOptionPane.showMessageDialog(null,"Apertou Page Up" );
  }
  //-------------------------------------------------------------------
  //  jbtnFim               End
  public void fim()
  {
    JOptionPane.showMessageDialog(null,"Apertou End" );
  }
  //-------------------------------------------------------------------
  //  jbtnVoltar               F4
  public void voltar()
  {
    dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //                  F5
  public void confirmarNovaData()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F5" );
        //-------------- preparar datas ------------------------
        int intErro = 0;
        intStatus   = 0;
        UCalamGeral calamgeral = new UCalamGeral();        

        String strDataNova = "";
        String strDataAtual   = "";
        //...............................................
        strDataAtual = jtxfDataAtual.getText().trim();
        strDataAtual = calamgeral.ajeitarData(strDataAtual);
  
        intErro = calamgeral.conferirFormatoDeData(strDataAtual);
        if(intErro > 0)
        {
           JOptionPane.showMessageDialog(null, "Data Atual - " + calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);          
           intStatus = 0;
           return;
        }
        jtxfDataAtual.setText(strDataAtual.trim());

        //................................................
        strDataNova = jtxfNovaData.getText().trim();
        strDataNova = calamgeral.ajeitarData(strDataNova);
  
        intErro = calamgeral.conferirFormatoDeData(strDataNova);
        if(intErro > 0)
        {
           JOptionPane.showMessageDialog(null, "Data Nova - " + calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);          
           intStatus = 0;
           return;
        }
        UParamVar paramvar = new UParamVar();
        if(paramvar.bolVerificarSeDataEmPeriodo(conn, strDataNova, strInicioDoPeriodoContabil, strFimDoPeriodoContabil) == false)
        {
          //"331 A Data est� fora do per�odo cont�bil vigente"
           intErro = 331;
           JOptionPane.showMessageDialog(null, "Data Nova - " + calamgeral.textoDeErro(intErro) + "\nque vai de " + strInicioDoPeriodoContabil + " at� " + strFimDoPeriodoContabil, "Error", JOptionPane.ERROR_MESSAGE);          
           intStatus = 0;
           return;
        
        }

        jtxfNovaData.setText(strDataNova.trim());
        //..............................................
        intStatus = 1;
        
  }
  //-------------------------------------------------------------------
  //                 F8
  public void mudarData()
  {
    int intErro = 0;
    ULancamentos lancamentos = new ULancamentos();
    UCalamGeral  calamgeral  = new UCalamGeral();

    //JOptionPane.showMessageDialog(null,"Apertou F8" );
    if(intStatus < 1)
    {
      JOptionPane.showMessageDialog(null,"    Confirme a Data antes", "Display",JOptionPane.PLAIN_MESSAGE);
      intStatus = 0;
      return;
    }
    if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
           "Deseja mesmo mudar a Data?",
            null, //BOX_TITLE,
            JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
    {
      intStatus = 0;
      return;
    }

    String strCodigoNPF = "";
    strCodigoNPF = Long.toString(lngCodigoNPF);

    intErro = lancamentos.alterarUmCampoDeTodosRegistros(conn, 
          "NAOPRIMEIRAFORMULA"         , //    String   strCampoWhere, 
          strCodigoNPF.trim()          , //    String   strConteudoCampoWhere, 
          "DATALANCAM"                 , //    String   strCampoQueSeraAlterado, 
          jtxfNovaData.getText().trim(), //    String   strNovoConteudo,
          false                        , //    boolean  bolComAspasSimplesConteudoWhere,
          true                           //    boolean  bolComAspasSimplesNovoConteudo
         );
    if(intErro > 0)
    {
      JOptionPane.showMessageDialog(null, "Data Nova - " + calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);          
      intStatus = 0;
      return;
    }
    //..................................................
    intStatus = 0;

       //...........................................
       //JOptionPane.showMessageDialog(MudarDataLancamentoMultiploGui.this, "strCNPF " + strCNPF, "Acompanhamento", JOptionPane.ERROR_MESSAGE);

         strConsultaSQL = "SELECT * from lancamentos where NaoPrimeiraFormula = " + strCodigoNPF.trim();
 
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_data.retrieveDataPCLTD(strConsultaSQL, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(MudarDataLancamentoMultiploGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }

         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         m_title.setText(m_data.getTitle());
         m_table.tableChanged(new TableModelEvent(m_data));
       //.................................................
       Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
       Set newForwardKeys = new HashSet(forwardKeys);
       newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
       setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);


  }
  //-------------------------------------------------------------------
  //                     F12
  public void focalizarNovaData()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F12" );
    jtxfNovaData.requestFocus();
  }
  //-------------------------------------------------------------------


  //=================================================
  //=========================================================
  public void ativarConexaoFirebird() //Connection con)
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
