package javacalamusteste;

// GerarDadosBasicosGui 30-01-2006 Dialog

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

//..............................
import java.util.*;
//import java.io.*;
//import java.text.*;
//import java.util.Date;
import java.sql.*;
import javax.swing.event.*;
//import javax.swing.table.*;
//..............................


/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

/* para uso mais adiante
        //########################################################
        strConsultaSQL = ""; 
        String choice = group.getSelection().getActionCommand();
        //.................................  
        if(choice.equals("analiticas") == true)
        {
           
        } 
        if(choice.equals("todas") == true)
        {

        }
        //.................................
        //JOptionPane.showMessageDialog(null,strConsultaSQL, "Teste"  , JOptionPane.ERROR_MESSAGE);
        
        //########################################################
*/

public class GerarDadosBasicosGui extends JDialog //JFrame 
{
  JPanel contentPane;
  JPanel jpnlDataInicialEFinal = new JPanel();
  JPanel jpnlGerarDadosBasicos = new JPanel();
  JPanel jPanel3 = new JPanel();
  JPanel jpnlTesteDeSomas = new JPanel();
  JPanel jpnlPeriodoContabil = new JPanel();
  Border border1;
  TitledBorder titledBorder1;
  Border border2;
  TitledBorder titledBorder2;
  Border border3;
  TitledBorder titledBorder3;
  Border border4;
  TitledBorder titledBorder4;
  Border border5;
  TitledBorder titledBorder5;
  JLabel jlblDataInicial = new JLabel();
  JLabel jlblDataFinal = new JLabel();
  JTextField jtxfDataInicial = new JTextField();
  JTextField jtxfDataFinal = new JTextField();
  JButton jbtnValidarDatas = new JButton();
  JButton jbtnDadosDoPeriodoAGerar = new JButton();
  JLabel jlblDataInicialDoPeriodoGerado = new JLabel();
  JLabel jlblDataFinalDoPeriodoGerado = new JLabel();
  JTextField jtxfDataInicialDoPeriodoGerado = new JTextField();
  JTextField jtxfFimDoPeriodoGerado = new JTextField();
  JLabel jlblInicioDoPeriodo = new JLabel();
  JLabel jlblFimDoPeriodo = new JLabel();
  JTextField jtxfInicioDoPeriodo = new JTextField();
  JTextField jtxfFimDoPeriodo = new JTextField();
  JLabel jlblSaldoAnterior = new JLabel();
  JTextField jtxfSaldoAnterior = new JTextField();
  JLabel jlblMovimentoDebito = new JLabel();
  JTextField jtxfMovimentoDebito = new JTextField();
  JLabel jlblMovimentoCredito = new JLabel();
  JTextField jtxfMovimentoCredito = new JTextField();
  JLabel jlblSaldoAtual = new JLabel();
  JTextField jtxfSaldoAtual = new JTextField();

  JRadioButton jrbtnSoContasAnaliticas = new JRadioButton();
  JRadioButton jrbtnSomarTodasAsContas = new JRadioButton();

  final ButtonGroup group              = new ButtonGroup();

  JButton jbtnTestarSomas = new JButton();
  JButton jbtnVoltar = new JButton();

  private Action SoContasAnaliticas = new SoContasAnaliticas();
  private Action SomarTodasAsContas = new SomarTodasAsContas();

  String strInicioDoPeriodo = "";
  String strFimDoPeriodo    = "";

  PlanoDeContasTableData m_dataPC  = new PlanoDeContasTableData(); 

  boolean bolValidarDatasOK = false;
  boolean bolSoAnaliticas   = false;

  Connection conn = null;
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy; 

  //========================================================
  public GerarDadosBasicosGui(Frame f, String title, String message, String strPeriodoInicio, String strPeriodoFim) 
  {
     super(f, title, true);
     strMensagem = message;
     strInicioDoPeriodo = strPeriodoInicio;
     strFimDoPeriodo    = strPeriodoFim;
     executarGerarDadosBasicosGui(conn);
  }
  //-------------------------------------------------
  public GerarDadosBasicosGui(Frame f, String title, String message, Connection con, String strPeriodoInicio, String strPeriodoFim) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
     strInicioDoPeriodo = strPeriodoInicio;
     strFimDoPeriodo    = strPeriodoFim;
     executarGerarDadosBasicosGui(conn);
  }
  //-------------------------------------------------
  public GerarDadosBasicosGui(JDialog f, String title, String message, Connection con, 
                              String strPeriodoInicio, String strPeriodoFim) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;
if(strPeriodoInicio == null) 
{
  //JOptionPane.showMessageDialog(null,"Inicio e Fim: |" + strPeriodoInicio + "| e |" + strPeriodoFim + "|");
  JOptionPane.showMessageDialog(null,"Inicio: |" + strPeriodoInicio + "|");  
  strPeriodoInicio = ""; 
}
if(strPeriodoFim == null) 
{
  //JOptionPane.showMessageDialog(null,"Inicio e Fim: |" + strPeriodoInicio + "| e |" + strPeriodoFim + "|");
  JOptionPane.showMessageDialog(null,"Fim: |" + strPeriodoFim + "|");  
  strPeriodoFim = ""; 
}

     strInicioDoPeriodo = strPeriodoInicio;
     strFimDoPeriodo    = strPeriodoFim;
     executarGerarDadosBasicosGui(conn);
  }
  //-------------------------------------------------
  public void executarGerarDadosBasicosGui(Connection con) 
  {
    UPlanoContas planoDeContas = new UPlanoContas();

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
        System.out.println("GerarDadosBasicosGui (2) SQL Exception... 6. Erro dos Bravos");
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
      //jtxfInicioDoPeriodo.setText(strInicioDoPeriodo); 
      //jtxfFimDoPeriodo.setText(strFimDoPeriodo); 

      //if(conn == null)
      // {
      //   //...............................................................
      //   try 
      //   {
      //      ConectarFirebird fireBird  = new ConectarFirebird();
      //      conn = fireBird.abrirBD();
      //      if(conn == null)
      //      {
      //        System.out.println("GerarDadosBasicosGui 1. GerarDadosBasicosGui conec igual null");
      //      }
      //      else
      //      {
      //        System.out.println("GerarDadosBasicosGui 2. GerarDadosBasicosGui conec NOT igual null");
      //      }
      //      //new UPlanoContas(conn);      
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
       //Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
       //Set newForwardKeys = new HashSet(forwardKeys);
       //newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
       //setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
       //this.setFocusTraversalPolicy(newPolicy);
   
       //.................................................
       jtxfDataInicialDoPeriodoGerado.setText(planoDeContas.obterDataInicial(conn, ".") );
       jtxfFimDoPeriodoGerado.setText(planoDeContas.obterDataFinal(conn, ".") );


    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  }

  //========================================================
  //-----------------------------------------------------
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();

    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder1 = new TitledBorder(border1," Datas Inicial e Final");
    titledBorder1 = new TitledBorder(border1, " Datas Inicial e Final ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border2 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder2 = new TitledBorder(border2," Gerar Dados Basicos");
    titledBorder2 = new TitledBorder(border2, " Gerar Dados Basicos ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border3 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder3 = new TitledBorder(border3," Per�odo Gerado");
    titledBorder3 = new TitledBorder(border3, " Periodo ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border4 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder4 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Per�do Cont�bil ");
    titledBorder4 = new TitledBorder(border4, " Exercicio Contabil ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border5 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder5 = new TitledBorder(border5," Teste de Somas ");
    titledBorder5 = new TitledBorder(border5, " Teste de Somas ",0,0,new java.awt.Font("Dialog", 0, 11)); 


    contentPane.setLayout(null);

    this.setSize(new Dimension(696, 381));
    this.setTitle("Gerar Dados Basicos 30-01-2006 Dialog");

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


    jpnlDataInicialEFinal.setBorder(titledBorder1);
    jpnlDataInicialEFinal.setBounds(new Rectangle(34, 24, 170, 186));
    jpnlDataInicialEFinal.setLayout(null);
    jpnlGerarDadosBasicos.setBorder(titledBorder2);
    jpnlGerarDadosBasicos.setBounds(new Rectangle(219, 22, 224, 71));
    jpnlGerarDadosBasicos.setLayout(null);
    jPanel3.setBorder(titledBorder3);
    jPanel3.setBounds(new Rectangle(219, 100, 225, 107));
    jPanel3.setLayout(null);
    jpnlTesteDeSomas.setBorder(titledBorder5);
    jpnlTesteDeSomas.setBounds(new Rectangle(459, 22, 208, 318));
    jpnlTesteDeSomas.setLayout(null);
    jpnlPeriodoContabil.setBorder(titledBorder4);
    jpnlPeriodoContabil.setBounds(new Rectangle(34, 229, 235, 96));
    jpnlPeriodoContabil.setLayout(null);

    jlblDataInicial.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblDataInicial.setText("Data Inicial F12");
    jlblDataInicial.setBounds(new Rectangle(19, 34, 92, 15));
    jlblDataInicial.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblDataFinal.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblDataFinal.setText("Data Final");
    jlblDataFinal.setBounds(new Rectangle(22, 81, 82, 15));
    jlblDataFinal.setFont(new java.awt.Font("Dialog", 0, 11));


    jtxfDataInicial.setText("");
    jtxfDataInicial.setBounds(new Rectangle(32, 55, 72, 21));

    jtxfDataFinal.setText("");
    jtxfDataFinal.setBounds(new Rectangle(35, 102, 71, 21));

    jbtnValidarDatas.setBounds(new Rectangle(20, 141, 123, 25));
    jbtnValidarDatas.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnValidarDatas.setMargin(new Insets(2, 1, 2, 1));
    jbtnValidarDatas.setText("Validar Datas F3");
    jbtnValidarDatas.setFocusable(false);
    jbtnValidarDatas.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnDadosDoPeriodoAGerar.setBounds(new Rectangle(20, 25, 186, 25));
    jbtnDadosDoPeriodoAGerar.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnDadosDoPeriodoAGerar.setMargin(new Insets(2, 1, 2, 1));
    jbtnDadosDoPeriodoAGerar.setText("Dados Do Periodo a Gerar F8");
    jbtnDadosDoPeriodoAGerar.setFocusable(false);
    jbtnDadosDoPeriodoAGerar.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblDataInicialDoPeriodoGerado.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblDataInicialDoPeriodoGerado.setText("Data Inicial");
    jlblDataInicialDoPeriodoGerado.setBounds(new Rectangle(18, 28, 72, 15));
    jlblDataInicialDoPeriodoGerado.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblDataFinalDoPeriodoGerado.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblDataFinalDoPeriodoGerado.setText("Data Final");
    jlblDataFinalDoPeriodoGerado.setBounds(new Rectangle(18, 62, 60, 15));
    jlblDataFinalDoPeriodoGerado.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfDataInicialDoPeriodoGerado.setText("00-00-0000");
    jtxfDataInicialDoPeriodoGerado.setBounds(new Rectangle(99, 25, 77, 21));
    jtxfDataInicialDoPeriodoGerado.setEditable(false); 
    jtxfDataInicialDoPeriodoGerado.setBackground(Color.GREEN);   // .orange);
    jtxfDataInicialDoPeriodoGerado.setFocusable(false);
    jtxfDataInicialDoPeriodoGerado.setFocusable(false);

    jtxfFimDoPeriodoGerado.setText("00-00-0000");
    jtxfFimDoPeriodoGerado.setBounds(new Rectangle(98, 59, 78, 21));
    jtxfFimDoPeriodoGerado.setEditable(false); 
    jtxfFimDoPeriodoGerado.setBackground(Color.GREEN);  // .orange);
    jtxfFimDoPeriodoGerado.setFocusable(false);
    jtxfFimDoPeriodoGerado.setFocusable(false);

    jlblInicioDoPeriodo.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblInicioDoPeriodo.setText("Inicio do Exercicio"); //Per�odo");
    jlblInicioDoPeriodo.setBounds(new Rectangle(19, 29, 104, 15));
    jlblInicioDoPeriodo.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblFimDoPeriodo.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblFimDoPeriodo.setText("Fim do Exercicio"); //do Per�odo");
    jlblFimDoPeriodo.setBounds(new Rectangle(20, 60, 101, 15));
    jlblFimDoPeriodo.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfInicioDoPeriodo.setText("99-00-0000");
    jtxfInicioDoPeriodo.setBounds(new Rectangle(133, 26, 77, 21));
    jtxfInicioDoPeriodo.setEditable(false); 
    jtxfInicioDoPeriodo.setBackground(Color.CYAN);  // .orange);
    jtxfInicioDoPeriodo.setFocusable(false);

    jtxfFimDoPeriodo.setText("99-00-0000");
    jtxfFimDoPeriodo.setBounds(new Rectangle(131, 56, 78, 21));
    jtxfFimDoPeriodo.setEditable(false); 
    jtxfFimDoPeriodo.setBackground(Color.CYAN); // .orange);
    jtxfFimDoPeriodo.setFocusable(false);

    jlblSaldoAnterior.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblSaldoAnterior.setText("Saldo Anterior");
    jlblSaldoAnterior.setBounds(new Rectangle(27, 21, 103, 15));
    jlblSaldoAnterior.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfSaldoAnterior.setText("");
    jtxfSaldoAnterior.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfSaldoAnterior.setBounds(new Rectangle(30, 40, 151, 21));
    jtxfSaldoAnterior.setEditable(false); 
    jtxfSaldoAnterior.setBackground(Color.orange);
    jtxfSaldoAnterior.setFocusable(false);

    jlblMovimentoDebito.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblMovimentoDebito.setText("Movimento Debito");
    jlblMovimentoDebito.setBounds(new Rectangle(27, 69, 153, 15));
    jlblMovimentoDebito.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfMovimentoDebito.setText("");
    jtxfMovimentoDebito.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfMovimentoDebito.setBounds(new Rectangle(29, 87, 155, 21));
    jtxfMovimentoDebito.setEditable(false); 
    jtxfMovimentoDebito.setBackground(Color.orange);
    jtxfMovimentoDebito.setFocusable(false);

    jlblMovimentoCredito.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblMovimentoCredito.setText("Movimento Credito");
    jlblMovimentoCredito.setBounds(new Rectangle(28, 112, 129, 15));
    jlblMovimentoCredito.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfMovimentoCredito.setText("");
    jtxfMovimentoCredito.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfMovimentoCredito.setBounds(new Rectangle(29, 129, 155, 21));
    jtxfMovimentoCredito.setEditable(false); 
    jtxfMovimentoCredito.setBackground(Color.orange);
    jtxfMovimentoCredito.setFocusable(false);

    jlblSaldoAtual.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblSaldoAtual.setText("Saldo Atual");
    jlblSaldoAtual.setBounds(new Rectangle(28, 153, 151, 15));
    jlblSaldoAtual.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfSaldoAtual.setText("");
    jtxfSaldoAtual.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfSaldoAtual.setBounds(new Rectangle(28, 173, 154, 21));
    jtxfSaldoAtual.setEditable(false); 
    jtxfSaldoAtual.setBackground(Color.orange);
    jtxfSaldoAtual.setFocusable(false);

    jrbtnSoContasAnaliticas = new JRadioButton(SoContasAnaliticas);
    jrbtnSoContasAnaliticas.setEnabled(true);
    jrbtnSoContasAnaliticas.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnSoContasAnaliticas.setMargin(new Insets(2, 1, 2, 12));
    jrbtnSoContasAnaliticas.setSelected(false); //true);
    //jrbtnSoContasAnaliticas.setText("So Contas Analiticas");
    jrbtnSoContasAnaliticas.setBounds(new Rectangle(25, 206, 155, 23));
    jrbtnSoContasAnaliticas.setActionCommand("analiticas");
    jrbtnSoContasAnaliticas.setFocusable(false);

    jrbtnSomarTodasAsContas = new JRadioButton(SomarTodasAsContas);
    jrbtnSomarTodasAsContas.setMargin(new Insets(2, 1, 2, 1));
    jrbtnSomarTodasAsContas.setSelected(true); 
    //jrbtnSomarTodasAsContas.setText("Somar Todas Contas");
    jrbtnSomarTodasAsContas.setBounds(new Rectangle(26, 230, 168, 23));
    jrbtnSomarTodasAsContas.setActionCommand("todas");
    jrbtnSomarTodasAsContas.setFocusable(false);
    jrbtnSomarTodasAsContas.setFont(new java.awt.Font("Dialog", 0, 11));

    group.add(jrbtnSoContasAnaliticas);
    group.add(jrbtnSomarTodasAsContas);

    jbtnTestarSomas.setBounds(new Rectangle(44, 268, 126, 25));
    jbtnTestarSomas.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnTestarSomas.setMargin(new Insets(2, 1, 2, 1));
    jbtnTestarSomas.setText("Testar Somas F2");
    jbtnTestarSomas.setFocusable(false);
    jbtnTestarSomas.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnVoltar.setBounds(new Rectangle(327, 254, 73, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));

    jpnlDataInicialEFinal.add(jlblDataInicial, null);
    jpnlDataInicialEFinal.add(jlblDataFinal, null);
    jpnlDataInicialEFinal.add(jtxfDataInicial, null);
    jpnlDataInicialEFinal.add(jtxfDataFinal, null);
    jpnlDataInicialEFinal.add(jbtnValidarDatas, null);
    contentPane.add(jpnlPeriodoContabil, null);
    jPanel3.add(jlblDataInicialDoPeriodoGerado, null);
    jPanel3.add(jlblDataFinalDoPeriodoGerado, null);
    jPanel3.add(jtxfDataInicialDoPeriodoGerado, null);
    jPanel3.add(jtxfFimDoPeriodoGerado, null);
    contentPane.add(jpnlTesteDeSomas, null);
    jpnlPeriodoContabil.add(jtxfInicioDoPeriodo, null);
    jpnlPeriodoContabil.add(jlblInicioDoPeriodo, null);
    jpnlPeriodoContabil.add(jlblFimDoPeriodo, null);
    jpnlPeriodoContabil.add(jtxfFimDoPeriodo, null);
    contentPane.add(jpnlGerarDadosBasicos, null);
    jpnlGerarDadosBasicos.add(jbtnDadosDoPeriodoAGerar, null);
    contentPane.add(jPanel3, null);
    jpnlTesteDeSomas.add(jtxfSaldoAnterior, null);
    jpnlTesteDeSomas.add(jlblMovimentoDebito, null);
    jpnlTesteDeSomas.add(jlblMovimentoCredito, null);
    jpnlTesteDeSomas.add(jlblSaldoAtual, null);
    jpnlTesteDeSomas.add(jrbtnSoContasAnaliticas, null);
    jpnlTesteDeSomas.add(jrbtnSomarTodasAsContas, null);
    jpnlTesteDeSomas.add(jbtnTestarSomas, null);
    jpnlTesteDeSomas.add(jlblSaldoAnterior, null);
    jpnlTesteDeSomas.add(jtxfMovimentoDebito, null);
    jpnlTesteDeSomas.add(jtxfMovimentoCredito, null);
    jpnlTesteDeSomas.add(jtxfSaldoAtual, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jpnlDataInicialEFinal, null);

    //.......................................
    //this.setVisible(true);

    //.......................................
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar();
        //dispose();  //System.exit(0);
      }
    }); //
    //.......................................
    jbtnValidarDatas.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         validarDatas();
      }
    }); //         F3
    //.......................................
    jbtnDadosDoPeriodoAGerar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         dadosDoPeriodoAGerar();
      }
    }); // F8
    //.......................................
    jbtnTestarSomas.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         testarSomas();
      }
    }); //          F2
    //.......................................
    jtxfInicioDoPeriodo.setText(strInicioDoPeriodo); 
    jtxfFimDoPeriodo.setText(strFimDoPeriodo); 

    UPlanoContas planoDeContas = new UPlanoContas();
    jtxfDataInicialDoPeriodoGerado.setText(planoDeContas.obterDataInicial(conn, ".") );
    jtxfFimDoPeriodoGerado.setText(planoDeContas.obterDataFinal(conn, ".") );

    this.setVisible(true);

  } //Fim Init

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
          //GerarDadosBasicosGui d = new GerarDadosBasicosGui(f, "Gerar Dados BasicosGui",
          //                        "Versao JDialog", "01.10.2000", "31.10.2000");
          GerarDadosBasicosGui d = new GerarDadosBasicosGui(f, "Gerar Dados BasicosGui",
                                  "Versao JDialog", "", "");

       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

    //GerarDadosBasicosGui frame = new GerarDadosBasicosGui("01.10.2000", "31.10.2000");
    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //frame.setVisible(true);
  }

  //============================================================================
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 

       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if (aComponent.equals(jtxfDataInicial)) 
         { 
           return jtxfDataFinal; 
         } 
         else if (aComponent.equals(jtxfDataFinal)) 
         { 
           return GerarDadosBasicosGui.this; 
         } 
         else if (
             aComponent.equals(jtxfDataInicialDoPeriodoGerado) ||
             aComponent.equals(jtxfFimDoPeriodoGerado)         ||
             aComponent.equals(jtxfInicioDoPeriodo)            ||
             aComponent.equals(jtxfFimDoPeriodo)               ||
             aComponent.equals(jtxfSaldoAnterior)              ||
             aComponent.equals(jtxfMovimentoDebito)            ||
             aComponent.equals(jtxfMovimentoCredito)           ||
             aComponent.equals(jtxfSaldoAtual)                 ||
             aComponent.equals(jrbtnSoContasAnaliticas)        ||
             aComponent.equals(jrbtnSomarTodasAsContas)        ||
             aComponent.equals(jbtnTestarSomas)                || 
             aComponent.equals(jbtnVoltar)                     ||
             aComponent.equals(jbtnValidarDatas)               ||
             aComponent.equals(jbtnDadosDoPeriodoAGerar)       ) 
         { 
           return GerarDadosBasicosGui.this; 
         } 
         return GerarDadosBasicosGui.this;
     } 

//  jtxfDataInicial -> jtxfDataFinal
//  jtxfDataFinal   <- jtxfDataInicial

//  jtxfDataInicialDoPeriodoGerado
//  jtxfFimDoPeriodoGerado
//  jtxfInicioDoPeriodo
//  jtxfFimDoPeriodo
//  jtxfSaldoAnterior
//  jtxfMovimentoDebito
//  jtxfMovimentoCredito
//  jtxfSaldoAtual
//  jrbtnSoContasAnaliticas
//  jrbtnSomarTodasAsContas
//  jbtnTestarSomas          F2 
//  jbtnVoltar               F4
//  jbtnValidarDatas         F3
//  jbtnDadosDoPeriodoAGerar F8


     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
       if (aComponent.equals(jtxfDataInicial))
       {
         return GerarDadosBasicosGui.this; 
       }
       else if (aComponent.equals(jtxfDataFinal)) 
       {
         return jtxfDataInicial; 
       }
       else if (
             aComponent.equals(jtxfDataInicialDoPeriodoGerado) ||
             aComponent.equals(jtxfFimDoPeriodoGerado)         ||
             aComponent.equals(jtxfInicioDoPeriodo)            ||
             aComponent.equals(jtxfFimDoPeriodo)               ||
             aComponent.equals(jtxfSaldoAnterior)              ||
             aComponent.equals(jtxfMovimentoDebito)            ||
             aComponent.equals(jtxfMovimentoCredito)           ||
             aComponent.equals(jtxfSaldoAtual)                 ||
             aComponent.equals(jrbtnSoContasAnaliticas)        ||
             aComponent.equals(jrbtnSomarTodasAsContas)        ||
             aComponent.equals(jbtnTestarSomas)                || 
             aComponent.equals(jbtnVoltar)                     ||
             aComponent.equals(jbtnValidarDatas)               ||
             aComponent.equals(jbtnDadosDoPeriodoAGerar)       ) 
       {
         return GerarDadosBasicosGui.this;
       } 
       return GerarDadosBasicosGui.this; 
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
         return GerarDadosBasicosGui.this;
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
  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      //JOptionPane.showMessageDialog(null,"Algo foi digitado " );
      if(     keyCode == KeyEvent.VK_F2)  {testarSomas()          ; }
      else if(keyCode == KeyEvent.VK_F3)  {validarDatas()         ; }
      else if(keyCode == KeyEvent.VK_F4)  {voltar()               ; }
      else if(keyCode == KeyEvent.VK_F8)  {dadosDoPeriodoAGerar() ; }
      else if(keyCode == KeyEvent.VK_F12) {jtxfDataInicial.requestFocus(); }
    }
    public void keyReleased(KeyEvent event)
    {
    }

    public void keyTyped(KeyEvent event)
    {
       //JOptionPane.showMessageDialog(null,"Algo est� sendo preenchido " );
    }

  } //Fim class KeyHandler

  //-------------------------------------------------------------------
  //  jbtnTestarSomas          F2 
  public void testarSomas()
  {
    //   JOptionPane.showMessageDialog(null, "Apertou Contas F2"); 
    UPlanoContas planoDeContas = new UPlanoContas();
    //#######################################################
    String choice = group.getSelection().getActionCommand();
    //.................................  
    if(choice.equals("analiticas") == true)
    {
       bolSoAnaliticas = true;
    } 
    if(choice.equals("todas") == true)
    {
       bolSoAnaliticas = false;
    }
    //.................................
    //########################################################

    jtxfSaldoAnterior.setText(planoDeContas.testarSomas(conn, 1, bolSoAnaliticas)); //false));
    jtxfMovimentoDebito.setText(planoDeContas.testarSomas(conn, 2, bolSoAnaliticas));
    jtxfMovimentoCredito.setText(planoDeContas.testarSomas(conn, 3, bolSoAnaliticas));
    jtxfSaldoAtual.setText(planoDeContas.testarSomas(conn, 4, bolSoAnaliticas));

  }
  //-------------------------------------------------------------------
  //  jbtnVoltar               F4
  public void voltar()
  {
         dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //  jbtnValidarDatas         F3
  public void validarDatas()
  {
    //JOptionPane.showMessageDialog(null, "Apertou Contas F3"); 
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
           bolValidarDatasOK = false;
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
           bolValidarDatasOK = false;
           return;
        }
        jtxfDataFinal.setText(strDataFinal);

        //------------------------------------------------------
        //-------------------- Verificar se datas crescentes ---------
        intErro = calamgeral.verificarSeDataEmOrdemCrescente(strDataInicial.trim(), strDataFinal.trim()); 
        if(intErro > 0)
        {
           JOptionPane.showMessageDialog(null, calamgeral.textoDeErro(intErro) , "Erro", JOptionPane.ERROR_MESSAGE);          
           bolValidarDatasOK = false;
           return;
        }
        //-------------------- verificar se dentro do Exercicio Contabil -----
        if(strInicioDoPeriodo.length() < 1)
        {
            JOptionPane.showMessageDialog(null, "strInicioDoPeriodo: comprimento < 1"); // + strInicioDoPeriodo);
            return;
        }
        //---------------------- Verificar se campos est�o vazios -------------------------
        if(strInicioDoPeriodo.trim().equals(""))
        { 
           JOptionPane.showMessageDialog(null, "O campo Inicio do Exercicio esta vazio" , "Erro", JOptionPane.ERROR_MESSAGE);          
           bolValidarDatasOK = false;
           return;
        }
        if(strFimDoPeriodo.trim().equals(""))
        { 
           JOptionPane.showMessageDialog(null, "O Fim do Exercicio esta vazio" , "Erro", JOptionPane.ERROR_MESSAGE);          
           bolValidarDatasOK = false;
           return;
        }
        //-----------------------------------------------------------------------------
        //A strInicioDoPeriodo
        //B strFimDoPeriodo   

        //A > I  onde A � o in�cio do Exercicio
        System.out.println("strInicioDoPeriodo.trim() = " + strInicioDoPeriodo.trim() + " strDataInicial.trim() = " + strDataInicial.trim() + " ###########################|||||||||") ;
        intErro = calamgeral.verificarSePrimeiraDataEposteriorAsegundaData(strInicioDoPeriodo.trim(), strDataInicial.trim());
        //intErro = calamgeral.verificarSePrimeiraDataEposteriorAsegundaData("31-12-2019", strDataInicial.trim());
    System.out.println("GerarDadosBasicosGui strInicioDoPeriodo.trim() " + strInicioDoPeriodo.trim() + " strDataInicial.trim() " + strDataInicial.trim());
        if(intErro > 0)
        {
           JOptionPane.showMessageDialog(null, " X Data Inicial do Periodo a ser gerado anterior ao Inicio do Exeri�cio" , "Erro", JOptionPane.ERROR_MESSAGE);          
           bolValidarDatasOK = false;
           return;
        }
        //A > F  onde A � o in�cio do Exercicio
        intErro = calamgeral.verificarSePrimeiraDataEposteriorAsegundaData(strInicioDoPeriodo, strDataFinal.trim());
    System.out.println("XX GerarDadosBasicosGui calamgeral.verificarSePrimeiraDataEposteriorAsegundaData strInicioDoPeriodo  " + strInicioDoPeriodo);    
        if(intErro > 0)
        {
           JOptionPane.showMessageDialog(null, "XXX Data Final do Periodo a ser gerado anterior ao Inicio do Exercicio" , "Erro", JOptionPane.ERROR_MESSAGE);          
           bolValidarDatasOK = false;
           return;
        }
        //--------------------------------------------------------------------
        //I > B  onde B � o fim do Exercicio
        intErro = calamgeral.verificarSePrimeiraDataEposteriorAsegundaData(strDataInicial.trim(),strFimDoPeriodo.trim());
        if(intErro > 0)
        {
           JOptionPane.showMessageDialog(null, "XX Data Inicial do Periodo a ser gerado posteror ao Fim do Exercicio" , "Erro", JOptionPane.ERROR_MESSAGE);          
           bolValidarDatasOK = false;
           return;
        }
        //F > B  onde B � o in�cio do Exercicio
        intErro = calamgeral.verificarSePrimeiraDataEposteriorAsegundaData(strDataFinal.trim(),strFimDoPeriodo.trim());
        //intErro = calamgeral.verificarSePrimeiraDataEposteriorAsegundaData(strDataFinal.trim(),"31-12-2020");
        if(intErro > 0)
        {
           bolValidarDatasOK = false;
           return;
        }

        //--------------------------------------------------------------------

        bolValidarDatasOK = true;

  }
  //----------------------------------------------------------
  //  jbtnDadosDoPeriodoAGerar F8
  public void dadosDoPeriodoAGerar()
  {
    String strDataInicial = "";
    String strDataFinal   = "";

    if (bolValidarDatasOK == false)
    { 
      JOptionPane.showMessageDialog(null,"Valide as Datas antes para poder prosseguir", "Erro", JOptionPane.ERROR_MESSAGE);;
      jtxfDataInicial.requestFocus();
      return;
    } 

    strDataInicial = jtxfDataInicial.getText().trim();
    strDataFinal = jtxfDataFinal.getText().trim();
    
JOptionPane.showMessageDialog(null,"strDataInicial " + strDataInicial + "strDataFinal " + strDataFinal );      

    UCalamGeral    calamgeral    = new UCalamGeral();
    //ULancamAnalise lancamanalise = new ULancamAnalise();
    UPlanoContas planoDeContas   = new UPlanoContas(); 
    int intErro = 0;

    setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
    intErro = planoDeContas.gerarPeriodoNovo( conn, strDataInicial.trim(), strDataFinal.trim() );
    intErro = m_dataPC.intGerarPeriodo(conn, strDataInicial.trim(), strDataFinal.trim());
    if(intErro > 0)
    {
      JOptionPane.showMessageDialog(null,"jbtnDadosDoPeriodoAGerar planoDeContas.gerarPeriodoNovo " + calamgeral.textoDeErro(intErro));
      bolValidarDatasOK = false;
      setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
      return;
    }
    //---------------------------------------
    bolValidarDatasOK = false;
    setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));

    //obterDataInicial(Connection con, String strSeparador)
    //obterDataFinal(Connection con, String strSeparador)

    jtxfDataInicialDoPeriodoGerado.setText(planoDeContas.obterDataInicial(conn, "-")); //".") );
    jtxfFimDoPeriodoGerado.setText(planoDeContas.obterDataFinal(conn, "-")); // ".") );

    jrbtnSomarTodasAsContas.setSelected(true); 
    bolSoAnaliticas = false;

    jtxfSaldoAnterior.setText(planoDeContas.testarSomas(conn, 1, bolSoAnaliticas)); //false));
    jtxfMovimentoDebito.setText(planoDeContas.testarSomas(conn, 2, bolSoAnaliticas));
    jtxfMovimentoCredito.setText(planoDeContas.testarSomas(conn, 3, bolSoAnaliticas));
    jtxfSaldoAtual.setText(planoDeContas.testarSomas(conn, 4, bolSoAnaliticas));


  }
  //=================================================

//  private Action SoContasAnaliticas = new SoContasAnaliticas();
//  private Action SomarTodasAsContas = new SomarTodasAsContas();

  //====================== Alt + Tecla ==============
  //       S
  public class SoContasAnaliticas extends AbstractAction 
  {
    public SoContasAnaliticas() 
    {
      putValue(NAME, "So Contas Analiticas");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_S));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+S");
    }
  }
  //------------------------------------------------------
  //      T
  public class SomarTodasAsContas extends AbstractAction 
  {
    public SomarTodasAsContas() 
    {
      putValue(NAME, "Somar Todas Contas");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_T));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //JOptionPane.showMessageDialog(null, "Apertou Alt+T");
    }
  }
  //.......................................................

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
              System.out.println("GerarDadosBasicosGui 1. UParamVar conn igual null");
            }
            else
            {
              System.out.println("GerarDadosBasicosGui 2. UParamVar conn NOT igual null");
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
         //System.out.println("GerarDadosBasicosGui 3. UParamVar conn diferente de null");
       }  //fim if..else
       //......................................................
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("GerarDadosBasicosGui (4) SQL Exception... 6. Erro dos Bravos -- UParamVar");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

  } //Fim ativarConexaoFirebird
  //==================================================================


}
