package javacalamusteste;

//LancamentoMultiploAuxiliarGui 23-01-2006 Dialog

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

public class LancamentoMultiploAuxiliarGui extends JDialog //JFrame 
{

  //PlanoDeContasTableData m_dataPC  = new PlanoDeContasTableData(); 
  LancamauxTableData     m_dataLancAux = new LancamauxTableData();
  protected JTable m_table;
  protected JLabel m_title;

  String strConsultaSQL = "";
  Connection conn       = null;
  int intPosicao        = 0;
  int intPosicaoAnt     = 0;
  int intStatus         = 0;

  //------------------------------------
  JPanel contentPane;
  JPanel jPanel1 = new JPanel();
  Border border1;
  JPanel jpnlNavegar = new JPanel();
  Border border2;
  JLabel jlblData = new JLabel();
  JTextField jtxfData = new JTextField();
  JLabel jlblClave = new JLabel();
  JTextField jtxfClave = new JTextField();
  JLabel jlblStatus = new JLabel();
  JButton jbtnGravarSemRegistrosExcluidos = new JButton();

  private Action GravarSemRegistrosExcluidos = new GravarSemRegistrosExcluidos();
  private Action ConsultarHistoricos         = new ConsultarHistoricos();
  private Action OKProcurarClave             = new OKProcurarClave();
  private Action ConsultarLancamentos        = new ConsultarLancamentos();
  private Action EsvaziarTabelaAuxiliar      = new EsvaziarTabelaAuxiliar();
  private Action Ativar                      = new Ativar();

  Border border3;
  JButton jbtnIncluir = new JButton();
  JButton jbtnAlterar = new JButton();
  JButton jbtnExcluir = new JButton();
  JButton jbtnCancelar = new JButton();
  JButton jbtnGravar = new JButton();
  JButton jbtnInicio = new JButton();
  JLabel jlblDebite = new JLabel();
  JLabel jlblCredite = new JLabel();
  JLabel jlblValor = new JLabel();
  JLabel jlblHistorico = new JLabel();
  JLabel jlblComplemento = new JLabel();
  JTextField jtxfCodRedDebito = new JTextField();
  JTextField jtxfNomeContaDebito = new JTextField();
  JTextField jtxfCodContabilDebito = new JTextField();
  JTextField jtxfCodRedCredito = new JTextField();
  JTextField jtxfCodContabilCredito = new JTextField();
  JTextField jtxfNomeContaCredito = new JTextField();
  JTextField jtxfValorPartida = new JTextField();
  JTextField jtxfCodHistorico = new JTextField();
  JTextField jtxfTextoHistorico = new JTextField();
  JTextField jtxfCNPF = new JTextField();
  JTextField jtxfComplemento = new JTextField();
  JTextField jtxfSomaDebitos = new JTextField();
  JLabel jlblCNPF = new JLabel();
  JTextField jtxfSomaCreditos = new JTextField();
  JTextField jtxfDiferenca = new JTextField();
  JLabel jlblSomaDebitos = new JLabel();
  JLabel jlblSomaCreditos = new JLabel();
  JLabel jlblDiferenca = new JLabel();
  JPanel jpnlSelecionarLancamentoMultiplo = new JPanel();
  Border border4;
  JPanel jpnlProcurarClave = new JPanel();
  Border border5;
  JScrollPane jscrollpps = new JScrollPane();
  JButton jbtnConsultarLancamentos = new JButton();
  JButton jbtnConsultarHistoricos = new JButton();
  JButton jbtnConsultarContas = new JButton();
  JButton jbtnVoltar = new JButton();
  JLabel jlblConsultar = new JLabel();
  JLabel jlblCodigoCNPF = new JLabel();
  JTextField jtxfValorPartidaaSelecionar = new JTextField();
  JButton jbtnEsvaziarTabelaAuxiliar = new JButton();
  JButton jbtnAtivar = new JButton();
  JTextField jtxfProcurarClave = new JTextField();
  JButton jbtnOKProcurarClave = new JButton();
  JButton jbtnAnterior = new JButton();
  JButton jbtnSeguinte = new JButton();
  JButton jbtnFim = new JButton();
  JLabel jlblRegistroExcluidoLogicamente = new JLabel();
  JTextField jtxfValorPartidaCredito = new JTextField();
  JTextField jtxfValorPartidaDebito = new JTextField();
  Border border6;

  String strDataJava  = "";
  String strPeriodoInicio = "";
  String strPeriodoFim    = "";

  static MyOwnFocusTraversalPolicy newPolicy; 
  //KeyHandler listener = new KeyHandler();

  String strMensagem = "";

  //====================================================
  public LancamentoMultiploAuxiliarGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarLancamentoMultiploAuxiliarGui(conn);
  }
  //-----------------------------------------------------------------
  public LancamentoMultiploAuxiliarGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     conn = con;
     strMensagem = message;
     executarLancamentoMultiploAuxiliarGui(conn);
  }
  //-----------------------------------------------------------------
  //ancamentoMultiploAuxiliarGui(FerramentasGui.this,"Lancamentos Multiplos","Versao JDialog",conn);
  //-----------------------------------------------------------------
  public LancamentoMultiploAuxiliarGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     conn = con;
     strMensagem = message;
     executarLancamentoMultiploAuxiliarGui(conn);
  }
  public LancamentoMultiploAuxiliarGui(JDialog f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarLancamentoMultiploAuxiliarGui();
  }
  //============== executarLancamentoMultiploAuxiliarGui com con ====================
  public void executarLancamentoMultiploAuxiliarGui(Connection con) 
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
  } //Fim executarLancamentoMultiploAuxiliarGui com con
  //====================================================
    //================ executarLancamentoMultiploAuxiliarGui sem con ================
  public void executarLancamentoMultiploAuxiliarGui() 
  {
    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    newPolicy = new MyOwnFocusTraversalPolicy();

    KeyHandler listener = new KeyHandler();
    this.addKeyListener(listener);
    this.setFocusable(true);

    try 
    {
		//JOptionPane.showMessageDialog(null, strMensagem);
      //---------------------- Acessando o Firebird ------------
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
  } //Fim executarLancamentoMultiploAuxiliarGui sem con
  //====================================================


  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();

    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border2 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border3 = BorderFactory.createLineBorder(SystemColor.controlText,1);
    border4 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140))," Selecionar Lancamento Multiplo ");

    //border5 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border5 = new TitledBorder(BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140)),"F11",0,0,new java.awt.Font("Dialog", 0, 11));

    border6 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    contentPane.setLayout(null);

    this.setSize(new Dimension(750, 435));
    this.setTitle("Lancamento Multiplo Auxiliar 23-01-2006 Dialog");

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
    //.....................................

    jPanel1.setBackground(Color.gray);
    jPanel1.setBorder(border1);
    jPanel1.setBounds(new Rectangle(18, 12, 466, 39));
    jPanel1.setLayout(null);
    jpnlNavegar.setBackground(new Color(105, 144, 146));
    jpnlNavegar.setBorder(border2);
    jpnlNavegar.setBounds(new Rectangle(493, 10, 215, 38));
    jpnlNavegar.setLayout(null);
    jlblData.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblData.setText("Data");
    jlblData.setBounds(new Rectangle(21, 63, 34, 15));
    jtxfData.setText("00-00-0000");
    jtxfData.setBounds(new Rectangle(85, 57, 80, 21));
    jtxfData.setEditable(false); 
    jtxfData.setBackground(Color.orange);
  jtxfData.setFocusable(false);
    jlblClave.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblClave.setText("Clave");
    jlblClave.setBounds(new Rectangle(191, 62, 34, 15));
    jtxfClave.setText("Clave");
    jtxfClave.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfClave.setBounds(new Rectangle(238, 61, 73, 21));
    jtxfClave.setEditable(false);
    jtxfClave.setBackground(Color.orange);
  jtxfClave.setFocusable(false);
    jlblStatus.setBackground(Color.cyan);
    jlblStatus.setFont(new java.awt.Font("Dialog", 0, 16));
    jlblStatus.setBorder(border3);
    jlblStatus.setOpaque(true);
    jlblStatus.setHorizontalAlignment(SwingConstants.CENTER);
    jlblStatus.setText("Inativo");
    jlblStatus.setBounds(new Rectangle(352, 62, 132, 27));

 jbtnGravarSemRegistrosExcluidos = new JButton(GravarSemRegistrosExcluidos);
    jbtnGravarSemRegistrosExcluidos.setBounds(new Rectangle(498, 61, 207, 25));
    jbtnGravarSemRegistrosExcluidos.setFont(new java.awt.Font("Dialog", 0, 10));
    jbtnGravarSemRegistrosExcluidos.setMargin(new Insets(2, 1, 2, 1));
    //jbtnGravarSemRegistrosExcluidos.setText("Gravar SEM os Registros Excluidos");
    jbtnGravarSemRegistrosExcluidos.setFocusable(false);

 jbtnConsultarHistoricos = new JButton(ConsultarHistoricos);
    jbtnConsultarHistoricos.setBounds(new Rectangle(451, 279, 80, 25));
    jbtnConsultarHistoricos.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnConsultarHistoricos.setMargin(new Insets(2, 1, 2, 1));
    //jbtnConsultarHistoricos.setMnemonic('0');
    jbtnConsultarHistoricos.setText("Historicos");
    jbtnConsultarHistoricos.setFocusable(false);


    jbtnIncluir.setBounds(new Rectangle(11, 6, 73, 25));
    jbtnIncluir.setFont(new java.awt.Font("Dialog", 0, 10));
    jbtnIncluir.setMargin(new Insets(2, 1, 2, 1));
    jbtnIncluir.setText("Incluir F5");
 jbtnIncluir.setFocusable(false);
    jbtnAlterar.setBounds(new Rectangle(101, 7, 73, 25));
    jbtnAlterar.setFont(new java.awt.Font("Dialog", 0, 10));
    jbtnAlterar.setMargin(new Insets(2, 1, 2, 1));
    jbtnAlterar.setText("Alterar F6");
  jbtnAlterar.setFocusable(false);
    jbtnExcluir.setBounds(new Rectangle(188, 7, 73, 25));
    jbtnExcluir.setFont(new java.awt.Font("Dialog", 0, 10));
    jbtnExcluir.setMargin(new Insets(2, 1, 2, 1));
    jbtnExcluir.setText("Excluir F12");
  jbtnExcluir.setFocusable(false);
    jbtnCancelar.setBounds(new Rectangle(276, 6, 73, 25));
    jbtnCancelar.setFont(new java.awt.Font("Dialog", 0, 10));
    jbtnCancelar.setMargin(new Insets(2, 1, 2, 1));
    jbtnCancelar.setText("Cancelar F7");
  jbtnCancelar.setFocusable(false);
    jbtnGravar.setBounds(new Rectangle(364, 6, 78, 25));
    jbtnGravar.setFont(new java.awt.Font("Dialog", 0, 10));
    jbtnGravar.setMargin(new Insets(2, 1, 2, 1));
    jbtnGravar.setText("Gravar F8");
  jbtnGravar.setFocusable(false);
    jbtnInicio.setBounds(new Rectangle(13, 8, 40, 25));
    jbtnInicio.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnInicio.setMargin(new Insets(2, 1, 2, 1));
    jbtnInicio.setText("<<");
  jbtnInicio.setFocusable(false);
    jlblDebite.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblDebite.setText("Debite");
    jlblDebite.setBounds(new Rectangle(23, 100, 50, 15));
    jlblCredite.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblCredite.setText("Credite");
    jlblCredite.setBounds(new Rectangle(21, 126, 56, 15));
    jlblValor.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblValor.setText("Valor");
    jlblValor.setBounds(new Rectangle(23, 153, 46, 15));
    jlblHistorico.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblHistorico.setText("Histooico");
    jlblHistorico.setBounds(new Rectangle(21, 174, 54, 15));
    jlblComplemento.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblComplemento.setText("Complemento");
    jlblComplemento.setBounds(new Rectangle(22, 196, 85, 15));
    jtxfCodRedDebito.setText("CodRedDebito");
    jtxfCodRedDebito.setBounds(new Rectangle(82, 98, 57, 21));
//    jtxfCodRedDebito.setNextFocusableComponent(jtxfCodRedCredito);

    jtxfNomeContaDebito.setText("Nome da Conta Debito");
    jtxfNomeContaDebito.setBounds(new Rectangle(356, 96, 352, 21));
    jtxfNomeContaDebito.setEditable(false);
    jtxfNomeContaDebito.setEnabled(false);
    jtxfNomeContaDebito.setDisabledTextColor(Color.black);
    jtxfNomeContaDebito.setBackground(Color.orange);
  jtxfNomeContaDebito.setFocusable(false);
    jtxfCodContabilDebito.setText("Codigo Contabil D�bito");
    jtxfCodContabilDebito.setBounds(new Rectangle(157, 97, 191, 21));
    jtxfCodContabilDebito.setEditable(false);
    jtxfCodContabilDebito.setEnabled(false);
    jtxfCodContabilDebito.setDisabledTextColor(Color.black);
    jtxfCodContabilDebito.setBackground(Color.orange);
  jtxfCodContabilDebito.setFocusable(false);
    jtxfCodRedCredito.setText("CodRedCredito");
    jtxfCodRedCredito.setBounds(new Rectangle(84, 121, 57, 21));
//    jtxfCodRedCredito.setNextFocusableComponent(jtxfValorPartida);

    jtxfCodContabilCredito.setText("C�digo Cont�bil Cr�dito");
    jtxfCodContabilCredito.setBounds(new Rectangle(157, 122, 190, 21));
    jtxfCodContabilCredito.setEditable(false);
    jtxfCodContabilCredito.setEnabled(false);
    jtxfCodContabilCredito.setDisabledTextColor(Color.black);
    jtxfCodContabilCredito.setBackground(Color.orange);
  jtxfCodContabilCredito.setFocusable(false);  
    jtxfNomeContaCredito.setText("Nome da Conta Credito");
    jtxfNomeContaCredito.setBounds(new Rectangle(355, 121, 351, 21));
    jtxfNomeContaCredito.setEditable(false);
    jtxfNomeContaCredito.setEnabled(false);
    jtxfNomeContaCredito.setDisabledTextColor(Color.black);
    jtxfNomeContaCredito.setBackground(Color.orange);
  jtxfNomeContaCredito.setFocusable(false); 
    jtxfValorPartida.setText("00.000.000.000,00");
    jtxfValorPartida.setBounds(new Rectangle(81, 147, 135, 21));
//    jtxfValorPartida.setNextFocusableComponent(jtxfCodHistorico); 
    jtxfCodHistorico.setText("CodHistorico");
    jtxfCodHistorico.setBounds(new Rectangle(82, 172, 63, 21));
//    jtxfCodHistorico.setNextFocusableComponent(jtxfComplemento); 
    jtxfTextoHistorico.setText("TextoHistorico");
    jtxfTextoHistorico.setBounds(new Rectangle(148, 173, 350, 21));
    jtxfTextoHistorico.setEditable(false); 
    jtxfTextoHistorico.setEnabled(false);
    jtxfTextoHistorico.setDisabledTextColor(Color.black);
    jtxfTextoHistorico.setBackground(Color.orange);
  jtxfTextoHistorico.setFocusable(false);
    jtxfCNPF.setText("99.999.999.999,99");
    jtxfCNPF.setBounds(new Rectangle(581, 174, 123, 21));
    jtxfCNPF.setEditable(false);
    jtxfCNPF.setEnabled(false);
    jtxfCNPF.setDisabledTextColor(Color.black);
    jtxfCNPF.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfCNPF.setBackground(Color.pink);
  jtxfCNPF.setFocusable(false);
    jtxfComplemento.setText("Texto Complemento");
    //jtxfComplemento.setNextFocusableComponent(jtxfCodRedDebito);
    jtxfComplemento.setBounds(new Rectangle(110, 199, 374, 21));
    jtxfSomaDebitos.setText("Soma Debitos");
    jtxfSomaDebitos.setBounds(new Rectangle(580, 200, 126, 21));
    jtxfSomaDebitos.setEditable(false);
    jtxfSomaDebitos.setEnabled(false);
    jtxfSomaDebitos.setDisabledTextColor(Color.black);
    jtxfSomaDebitos.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfSomaDebitos.setBackground(Color.pink);
  jtxfSomaDebitos.setFocusable(false);
    jlblCNPF.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblCNPF.setText("CNFP");
    jlblCNPF.setBounds(new Rectangle(537, 176, 42, 15));
    jtxfSomaCreditos.setText("Soma Creditos");
    jtxfSomaCreditos.setBounds(new Rectangle(579, 225, 126, 21));
    jtxfSomaCreditos.setEditable(false);
    jtxfSomaCreditos.setEnabled(false);
    jtxfSomaCreditos.setDisabledTextColor(Color.black);
    jtxfSomaCreditos.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfSomaCreditos.setBackground(Color.pink);
  jtxfSomaCreditos.setFocusable(false);
    jtxfDiferenca.setText("Diferenca");
    jtxfDiferenca.setBounds(new Rectangle(579, 249, 126, 21));
    jtxfDiferenca.setEditable(false);
    jtxfDiferenca.setEnabled(false);
    jtxfDiferenca.setDisabledTextColor(Color.black);
    jtxfDiferenca.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfDiferenca.setBackground(Color.pink);
  jtxfDiferenca.setFocusable(false);
    jlblSomaDebitos.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblSomaDebitos.setText("Soma Debitos");
    jlblSomaDebitos.setBounds(new Rectangle(491, 201, 90, 15));
    jlblSomaCreditos.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblSomaCreditos.setText("Soma Creditos");
    jlblSomaCreditos.setBounds(new Rectangle(488, 226, 89, 15));
    jlblDiferenca.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblDiferenca.setText("Diferenca");
    jlblDiferenca.setBounds(new Rectangle(513, 253, 62, 15));

    jpnlSelecionarLancamentoMultiplo.setBackground(new Color(105, 144, 146));
    jpnlSelecionarLancamentoMultiplo.setBorder(border4);
    jpnlSelecionarLancamentoMultiplo.setBounds(new Rectangle(20, 225, 262, 83)); //20, 225, 262, 83));
    jpnlSelecionarLancamentoMultiplo.setLayout(null);

    jpnlProcurarClave.setBackground(Color.cyan);
    jpnlProcurarClave.setFont(new java.awt.Font("Dialog", 0, 11));
    jpnlProcurarClave.setBorder(border5);
    jpnlProcurarClave.setBounds(new Rectangle(291, 222, 164, 49));
    jpnlProcurarClave.setLayout(null);

    jscrollpps.setBorder(border6);
    jscrollpps.setBounds(new Rectangle(23, 311, 687, 70));

  jbtnConsultarLancamentos = new JButton(ConsultarLancamentos);
    jbtnConsultarLancamentos.setBounds(new Rectangle(368, 281, 73, 25));
    jbtnConsultarLancamentos.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnConsultarLancamentos.setMargin(new Insets(2, 1, 2, 1));
    jbtnConsultarLancamentos.setText("Lancam");
    jbtnConsultarLancamentos.setFocusable(false);
 

    jbtnConsultarContas.setBounds(new Rectangle(541, 278, 79, 25));
    jbtnConsultarContas.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnConsultarContas.setMargin(new Insets(2, 1, 2, 1));
    jbtnConsultarContas.setText("Contas F2");
  jbtnConsultarContas.setFocusable(false);

    jbtnVoltar.setBounds(new Rectangle(627, 276, 79, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
  jbtnVoltar.setFocusable(false);

    jlblConsultar.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblConsultar.setText("Consultar:");
    jlblConsultar.setBounds(new Rectangle(294, 284, 67, 15));
    jlblCodigoCNPF.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblCodigoCNPF.setForeground(Color.white);
    jlblCodigoCNPF.setText("Codigo CNPF");
    jlblCodigoCNPF.setBounds(new Rectangle(58, 21, 87, 15));
    jtxfValorPartidaaSelecionar.setText("CodigoCNPF a Selecionar");
    jtxfValorPartidaaSelecionar.setBounds(new Rectangle(150, 19, 88, 21));
    jtxfValorPartidaaSelecionar.setFocusable(true); //false);

  jbtnEsvaziarTabelaAuxiliar= new JButton(EsvaziarTabelaAuxiliar);
    jbtnEsvaziarTabelaAuxiliar.setBounds(new Rectangle(12, 47, 150, 25));
    jbtnEsvaziarTabelaAuxiliar.setFont(new java.awt.Font("Dialog", 0, 10));
    jbtnEsvaziarTabelaAuxiliar.setMargin(new Insets(2, 1, 2, 1));
    //jbtnEsvaziarTabelaAuxiliar.setText("Esvaziar Tabela Auxiliar");
    jbtnEsvaziarTabelaAuxiliar.setFocusable(false);

  jbtnAtivar= new JButton(Ativar);
    jbtnAtivar.setBounds(new Rectangle(179, 44, 61, 25));
    jbtnAtivar.setFont(new java.awt.Font("Dialog", 0, 10));
    jbtnAtivar.setMargin(new Insets(2, 1, 2, 1));
    //jbtnAtivar.setText("Ativar");
    jbtnAtivar.setFocusable(false);


    jtxfProcurarClave.setText("");
    jtxfProcurarClave.setBounds(new Rectangle(11, 16, 69, 21)); //11, 14, 69, 21));
    jtxfProcurarClave.setFocusable(true); //false);

 jbtnOKProcurarClave = new JButton(OKProcurarClave);
    jbtnOKProcurarClave.setBounds(new Rectangle(94, 13, 54, 25));
    jbtnOKProcurarClave.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnOKProcurarClave.setMargin(new Insets(2, 1, 2, 1));
    //jbtnOKProcurarClave.setText("OK");
    jbtnOKProcurarClave.setFocusable(false);

    jbtnAnterior.setBounds(new Rectangle(66, 7, 38, 25));
    jbtnAnterior.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAnterior.setMargin(new Insets(2, 1, 2, 1));
    jbtnAnterior.setText("<");
  jbtnAnterior.setFocusable(false);

    jbtnSeguinte.setBounds(new Rectangle(117, 7, 38, 25));
    jbtnSeguinte.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnSeguinte.setMargin(new Insets(2, 1, 2, 1));
    jbtnSeguinte.setText(">");
  jbtnSeguinte.setFocusable(false); 

    jbtnFim.setBounds(new Rectangle(165, 7, 38, 25));
    jbtnFim.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnFim.setMargin(new Insets(2, 1, 2, 1));
    jbtnFim.setText(">>");
  jbtnFim.setFocusable(false);
    jlblRegistroExcluidoLogicamente.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblRegistroExcluidoLogicamente.setText("Registro Excluido Logicamente");
    jlblRegistroExcluidoLogicamente.setBounds(new Rectangle(229, 152, 195, 15));
    jtxfValorPartidaCredito.setText("ValorCredito");
    jtxfValorPartidaCredito.setBounds(new Rectangle(568, 148, 135, 21));
    jtxfValorPartidaCredito.setEditable(false);
    jtxfValorPartidaCredito.setEnabled(false);
    jtxfValorPartidaCredito.setDisabledTextColor(Color.black);
    jtxfValorPartidaCredito.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfValorPartidaCredito.setBackground(Color.orange);
  jtxfValorPartidaCredito.setFocusable(false);
    jtxfValorPartidaDebito.setText("ValorDebito");
    jtxfValorPartidaDebito.setBounds(new Rectangle(436, 147, 120, 21));
    jtxfValorPartidaDebito.setEditable(false);
    jtxfValorPartidaDebito.setEnabled(false);
    jtxfValorPartidaDebito.setDisabledTextColor(Color.black);
    jtxfValorPartidaDebito.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfValorPartidaDebito.setBackground(Color.orange);
  jtxfValorPartidaDebito.setFocusable(false);
    contentPane.add(jPanel1, null);
    jPanel1.add(jbtnIncluir, null);
    jPanel1.add(jbtnGravar, null);
    jPanel1.add(jbtnCancelar, null);
    jPanel1.add(jbtnExcluir, null);
    jPanel1.add(jbtnAlterar, null);
    contentPane.add(jlblData, null);
    contentPane.add(jtxfData, null);
    contentPane.add(jlblClave, null);
    contentPane.add(jpnlNavegar, null);
    contentPane.add(jlblDebite, null);
    contentPane.add(jlblCredite, null);
    contentPane.add(jlblValor, null);
    contentPane.add(jlblHistorico, null);
    contentPane.add(jlblComplemento, null);
    contentPane.add(jtxfCodRedDebito, null);
    contentPane.add(jtxfCodRedCredito, null);
    contentPane.add(jtxfCodContabilCredito, null);
    contentPane.add(jtxfValorPartida, null);
    contentPane.add(jtxfCodHistorico, null);

    jpnlSelecionarLancamentoMultiplo.add(jbtnEsvaziarTabelaAuxiliar, null);
    jpnlSelecionarLancamentoMultiplo.add(jbtnAtivar, null);
    jpnlSelecionarLancamentoMultiplo.add(jtxfValorPartidaaSelecionar, null);
    jpnlSelecionarLancamentoMultiplo.add(jlblCodigoCNPF, null);
    contentPane.add(jpnlProcurarClave, null);
    contentPane.add(jtxfComplemento, null);
    contentPane.add(jpnlSelecionarLancamentoMultiplo, null);
    contentPane.add(jscrollpps, null);
    contentPane.add(jbtnConsultarLancamentos, null);
    contentPane.add(jbtnConsultarHistoricos, null);
    contentPane.add(jbtnConsultarContas, null);
    contentPane.add(jbtnVoltar, null);
    jpnlProcurarClave.add(jbtnOKProcurarClave, null);
    jpnlProcurarClave.add(jtxfProcurarClave, null);
    contentPane.add(jlblConsultar, null);
    contentPane.add(jlblStatus, null);
    contentPane.add(jbtnGravarSemRegistrosExcluidos, null);
    contentPane.add(jtxfClave, null);
    contentPane.add(jtxfNomeContaDebito, null);
    contentPane.add(jtxfCodContabilDebito, null);
    contentPane.add(jtxfNomeContaCredito, null);
    contentPane.add(jtxfTextoHistorico, null);
    contentPane.add(jtxfSomaCreditos, null);
    contentPane.add(jtxfSomaDebitos, null);
    contentPane.add(jlblDiferenca, null);
    contentPane.add(jtxfCNPF, null);
    contentPane.add(jlblCNPF, null);
    contentPane.add(jlblSomaDebitos, null);
    contentPane.add(jlblSomaCreditos, null);
    contentPane.add(jtxfValorPartidaCredito, null);
    contentPane.add(jtxfValorPartidaDebito, null);
    contentPane.add(jlblRegistroExcluidoLogicamente, null);
    contentPane.add(jtxfDiferenca, null);
    jpnlNavegar.add(jbtnFim, null);
    jpnlNavegar.add(jbtnSeguinte, null);
    jpnlNavegar.add(jbtnInicio, null);
    jpnlNavegar.add(jbtnAnterior, null);

    //=======================================================
    m_dataLancAux = new LancamauxTableData();

    //-----------------------------------------------
    strConsultaSQL = "SELECT * from lancamaux order by clave";
//    setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
    try  //01110
    {          
      m_dataLancAux.retrieveDataPCLTD(strConsultaSQL,conn);
    }
    catch(Exception ex)
    {
      JOptionPane.showMessageDialog(LancamentoMultiploAuxiliarGui.this, "Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    //-----------------------------------------------

    
    m_title = new JLabel(m_dataLancAux.getTitle(), new ImageIcon("money.gif"), SwingConstants.CENTER);
    m_title.setFont(new Font("Helvetica", Font.PLAIN, 24));
    getContentPane().add(m_title, BorderLayout.NORTH);

    m_table = new JTable();
    m_table.setAutoCreateColumnsFromModel(true); //false); //

    //-----------------
    m_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
    m_table.setColumnSelectionAllowed(true);
  m_table.setFocusable(false);
    //-----------------------

    m_table.setModel(m_dataLancAux);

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
//============================================================
    //.......................................
    jbtnInicio.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

         intPosicao = 0;
         //...............................................
         if(intPosicao < 0 || intPosicao >= m_dataLancAux.getRowCount() )
         {
           JOptionPane.showMessageDialog(null,"A tabela Auxiliar estah vazia");
           return; //nRow = getRowCount() - 1;  //23-01-2006
         }
         //...............................................
         m_dataLancAux.getPosicaoAt(intPosicao);
         JButton button = (JButton)evt.getSource();
         int index = intPosicao; 
         m_table.changeSelection(intPosicao , 0, false, false);
         preencherCamposDaTabela(intPosicao);
       }
    });
    //=============================================================
    jbtnFim.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         intPosicao = m_dataLancAux.getRowCount() - 1;
         //...............................................
         if(intPosicao < 0 || intPosicao >= m_dataLancAux.getRowCount() )
         {
           JOptionPane.showMessageDialog(null,"A tabela Auxiliar estah vazia");
           return; //nRow = getRowCount() - 1;  //23-01-2006
         }
         //...............................................
         m_dataLancAux.getPosicaoAt(intPosicao);
         JButton button = (JButton)evt.getSource();
         int index = intPosicao; 
         m_table.changeSelection(intPosicao , 0, false, false);
         preencherCamposDaTabela(intPosicao);
      }
    });
    //==============================================================
    jbtnAnterior.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent evt)
      {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         intPosicao = intPosicao - 1;
         if(intPosicao < 0) {intPosicao = 0;}
         //...............................................
         if(intPosicao < 0 || intPosicao >= m_dataLancAux.getRowCount() )
         {
           JOptionPane.showMessageDialog(null,"A tabela Auxiliar estah vazia");
           return; //nRow = getRowCount() - 1;  //23-01-2006
         }
         //...............................................
         m_dataLancAux.getPosicaoAt(intPosicao);
         JButton button = (JButton)evt.getSource();
         int index = intPosicao; 
         m_table.changeSelection(intPosicao , 0, false, false);
         preencherCamposDaTabela(intPosicao);
      }
    });
    //=============================================================
    jbtnSeguinte.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {
         //seguinte();
 
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         intPosicao = intPosicao + 1;
         if(intPosicao >= m_dataLancAux.getRowCount() ) {intPosicao = m_dataLancAux.getRowCount() - 1;}
         //...............................................
         if(intPosicao < 0 || intPosicao >= m_dataLancAux.getRowCount() )
         {
           JOptionPane.showMessageDialog(null,"A tabela Auxiliar estah vazia");
           return; //nRow = getRowCount() - 1;  //23-01-2006
         }
         //...............................................
         m_dataLancAux.getPosicaoAt(intPosicao);
         JButton button = (JButton)evt.getSource();
         int index = intPosicao; 
         m_table.changeSelection(intPosicao , // int�rowIndex, 
                               0,             // int�columnIndex,
                               false,         // boolean�toggle,
                               false);        // boolean�extend)
         preencherCamposDaTabela(intPosicao);

      }
   });
   //============================================================
    //.......................................
    //this.setVisible(true);

    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         voltar();
/*
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         dispose();  //System.exit(0);
*/
      }
    });

    jbtnEsvaziarTabelaAuxiliar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
      }
    }); 


    jbtnAtivar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
      }
    }); 

    //.......................................
    jbtnConsultarHistoricos.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
//        new HistoricosGui(); 
      }
    });
    jbtnConsultarLancamentos.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
//        new ConsultarLancamentosGui(); 
      }
    });
    jbtnOKProcurarClave.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {

/*   //procurarClave         
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         Enumeration enum = m_dataLancAux.getElementos(); 
         int    intClave    =  0; 
         String strclave    = "";
         //String strTipoConta = "";   
         //String strNomeConta = "";
         //...............................................
         ///int    intClave  = 0;
         strclave = jtxfProcurarClave.getText();
         strclave = strclave.trim();
         jtxfProcurarClave.setText(strclave);

         UCalamGeral calamGeral = new UCalamGeral();

         if(calamGeral.verSeStringSoTemNumeros(strclave)== true)
         {
         }
         else
         {
            JOptionPane.showMessageDialog(LancamentoMultiploAuxiliarGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
            return;
         }
         intClave = Integer.parseInt(strclave);
         if(intClave <= 0)
         {
           JOptionPane.showMessageDialog(LancamentoMultiploAuxiliarGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
           return;
         }
         //----------------------------------------------
         int intIteracoes = 0; boolean bolHouveBreak = false;
         while(enum.hasMoreElements())
         {
           enum.nextElement();
           LancamauxData ln = (LancamauxData)m_dataLancAux.getPosicaoAt(intIteracoes); 

           if(ln.getCLAVE().intValue()  ==  intClave ) 
           {
              bolHouveBreak = true;
              break;
           }

           intIteracoes += 1;
         }
         //...............................................
         if(bolHouveBreak == false)
         {
           // clave n�o encontrada 
           JOptionPane.showMessageDialog(LancamentoMultiploAuxiliarGui.this, "C�digo n�o encontrado" , "Mensagem", JOptionPane.ERROR_MESSAGE);
           jtxfProcurarClave.setText(""); 
           return;
         } 
         //..............................................

         intPosicao = intIteracoes; 
         preencherCamposDaTabela(intPosicao);

         //LancamentosData ln = (LancamentosData)m_dataLancAux.getPosicaoAt(intIteracoes);  
         ////----------------------------------------------
         //jtxfDataDoLancamento.setText(ln.getDATALANCAM().toString() );
         //jtxfClave.setText(ln.getCLAVE().toString());   
         //jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
         //jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
         //jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
         //jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
         //jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
         //jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
         //jtxfValor.setText(ln.getVALORPARTIDA().trim());
         //jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
         //jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
         //jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
         //jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );
         //jtxfProcurar.setText("");
         //...............................................
*/
       }

      });  //Fim acharCodigoReduzido
    //======================================================

      //==================== jbtnIncluir ====================
 
       jbtnIncluir.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent evt)
         { 
           jbtnIncluir_actionPerformed(evt);
         }
       });
       //..................... fim Incluir ......................


       //====================== Alterar ========================
       jbtnAlterar.addActionListener(new java.awt.event.ActionListener()
       {
           public void actionPerformed(ActionEvent evt)
           {  //
             // ------------ ver se h� opera��o em curso ----------------
             alterarLancamento();
         }
       });
       //-------------------- fim Alterar -----------------------

       //===================== Gravar ===========================
       jbtnGravar.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent evt)
         {  //
            gravarLancamento();
/*            
           // ------------ ver se h� opera��o em curso ----------------
           if(intStatus < 1)
           {
             JOptionPane.showMessageDialog(null,"Nenhuma opera��o est� em curso. Execute antes Incluir ou Alterar", "Display",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           //==================== Incluir ou Alterar ===================
           switch(intStatus)
           {
             case 1: // Incluir
                  //if(jtxfTextoDoHistorico.getText().trim().equals("") || jtxfTextoDoHistorico.getText().trim().length() < 1)
                  //{
                  //  JOptionPane.showMessageDialog(null,"Digite o Texto do Hist�rico", "Display",JOptionPane.PLAIN_MESSAGE);
                  //  return;
                  //}
                  break;
             case 2: //Alterar
                  //=======================================================
                  //if(jtxfTextoDoHistorico.getText().trim().equals("") || jtxfTextoDoHistorico.getText().trim().length() < 1)
                  //{
                  //  JOptionPane.showMessageDialog(null,"Digite o Texto do Hist�rico", "Display",JOptionPane.PLAIN_MESSAGE);
                  //  return;
                  //}
                  break; 
           }
           //jpnlStatus.setBackground(Color.cyan);
           jlblStatus.setBackground(Color.cyan);
           jlblStatus.setText("Inativo");

           setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
           String strNovoCodigo = "";
           intStatus = 0; //0=inativo, 1=incluir, 2=alterar
         }
       });
       //.................... fim Gravar .........................

       //====================== Excluir ==========================
       jbtnExcluir.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent evt)
         {  //

           excluirLancamento()
/*
           // ------------ ver se h� opera��o em curso ----------------
           if(intStatus > 0)
           {
              JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
              return;
           }
           //----------------------------------------------
           if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
                  "Deseja mesmo excluir?",
                  null, //BOX_TITLE,
                  JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
           {
             return;
           }
           //JOptionPane.showMessageDialog(null,"Aqui ser� executada a rotina de exclus�o ", "Display",JOptionPane.PLAIN_MESSAGE);
           //#################################################################
           //=======================================================

           setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
          setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
          String strNovoCodigo = "";
          intStatus = 0; //0=inativo, 1=incluir, 2=alterar
*/
        }
      });

       //....................... fim Excluir .....................

       //==================== Cancelar ===========================
       jbtnCancelar.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent evt)
         {  //

           cancelarLancamento();
/* 
           // ------------ ver se h� opera��o em curso ----------------
           if(intStatus < 1)
           {
             return;
           }
           //----------------------------------------------
           intPosicao = intPosicaoAnt;
           int    intCodigoHistorico = 0;
           String strCodigoHistorico = "";
           String strTextoHistorico  = "";

          try
          {
             //jpnlStatus.setBackground(Color.cyan);
             jlblStatus.setBackground(Color.cyan);
             jlblStatus.setText("Inativo");
          }
          catch(Exception ex)
          {
            JOptionPane.showMessageDialog(null, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
          }
          //.................................................
          setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
          String strNovoCodigo = "";
          intStatus = 0; //0=inativo, 1=incluir, 2=alterar
*/
        }
      });

      //..................... fim Cancelar ........................

      jbtnConsultarContas.addActionListener(new java.awt.event.ActionListener() 
      {
        public void actionPerformed(ActionEvent evt) 
        {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         consultarContas();
        }
      });
      //..................................
      //====================================================

      jbtnGravarSemRegistrosExcluidos.addActionListener(new java.awt.event.ActionListener() 
      {
        public void actionPerformed(ActionEvent evt) 
        {
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
        }
      });
      //..................................

     bloquearCampos();

     //...........................................
     intPosicao = 0;
     //...............................................
     if(intPosicao < 0 || intPosicao >= m_dataLancAux.getRowCount() )
     {
       JOptionPane.showMessageDialog(null,"A tabela Auxiliar estah vazia");
       return; //nRow = getRowCount() - 1;  //23-01-2006
     }
     //...............................................
     m_dataLancAux.getPosicaoAt(intPosicao);
     int index = intPosicao; 
     m_table.changeSelection(intPosicao , 0, false, false);
     preencherCamposDaTabela(intPosicao);
     obterSomasDeLancamAuxAbsoluta(conn);
     //...........................................

     this.setVisible(true);     

  } //Fim Init

  //---------------------------------------------------
  public void bloquearCampos()
  {
    jtxfCodRedDebito.setEditable(false);
    jtxfCodRedDebito.setBackground(Color.cyan);

    jtxfCodRedCredito.setEditable(false);
    jtxfCodRedCredito.setBackground(Color.cyan);

    jtxfValorPartida.setEditable(false);
    jtxfValorPartida.setBackground(Color.cyan);

    jtxfCodHistorico.setEditable(false);
    jtxfCodHistorico.setBackground(Color.cyan);

    jtxfComplemento.setEditable(false);
    jtxfComplemento.setBackground(Color.cyan);
  }
  
  public void desBloquearCampos()
  {
    jtxfCodRedDebito.setEditable(true);
    jtxfCodRedDebito.setBackground(Color.white);

    jtxfCodRedCredito.setEditable(true);
    jtxfCodRedCredito.setBackground(Color.white);

    jtxfValorPartida.setEditable(true);
    jtxfValorPartida.setBackground(Color.white);

    jtxfCodHistorico.setEditable(true);
    jtxfCodHistorico.setBackground(Color.white);

    jtxfComplemento.setEditable(true);
    jtxfComplemento.setBackground(Color.white);
  }


  //=================== actionPerformed =========================
  void jbtnIncluir_actionPerformed(ActionEvent e) 
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
        //- - - - - - - - - - - - - - - - - - - - - - -
        incluirLancamento();
        //- - - - - - - - - - - - - - - - - - - - - - -
      }
    };
    SwingUtilities.invokeLater(updater);
  }


  //===================================================
  public void obterSomasDeLancamAux(Connection con)
  {
    // N�o soma os valores deletados l�gicamente mediante CNPF negativo

    double dblSomaDebitos  = 0;
    double dblSomaCreditos = 0;
    double dblDiferenca    = 0;

    String strSQL          = "";
    ULancamAux lancamaux = new ULancamAux();    
    
    strSQL = "select sum(valordebito) from lancamaux where naoprimeiraformula >= 0";
    dblSomaDebitos  = lancamaux.somarColunaTabelaLancamentos(con, strSQL); 

    strSQL = "select sum(valorcredito) from lancamaux where naoprimeiraformula >= 0";
    dblSomaCreditos = lancamaux.somarColunaTabelaLancamentos(con, strSQL); 

    NumberFormat nf = NumberFormat.getInstance();

    jtxfSomaDebitos.setText(nf.format(dblSomaDebitos));    //strSomaDebitos.valueOf(dblSomaDebitos));
    jtxfSomaCreditos.setText(nf.format(dblSomaCreditos));    //strSomaCreditos.valueOf(dblSomaCreditos));

    dblDiferenca = dblSomaDebitos - dblSomaCreditos;  
    jtxfDiferenca.setText(nf.format(dblDiferenca));

  }

  //===================================================
  public void obterSomasDeLancamAuxAbsoluta(Connection con)
  {
    // Soma todos valores, inclusive dos registros com CNPF negativo

    double dblSomaDebitos  = 0;
    double dblSomaCreditos = 0;
    double dblDiferenca    = 0;

    String strSQL          = "";
    ULancamAux lancamaux = new ULancamAux();    
    
    strSQL = "select sum(valordebito) from lancamaux";
    dblSomaDebitos  = lancamaux.somarColunaTabelaLancamentos(con, strSQL); 

    strSQL = "select sum(valorcredito) from lancamaux";
    dblSomaCreditos = lancamaux.somarColunaTabelaLancamentos(con, strSQL); 

    NumberFormat nf = NumberFormat.getInstance();

    jtxfSomaDebitos.setText(nf.format(dblSomaDebitos));    //strSomaDebitos.valueOf(dblSomaDebitos));
    jtxfSomaCreditos.setText(nf.format(dblSomaCreditos));    //strSomaCreditos.valueOf(dblSomaCreditos));

    dblDiferenca = dblSomaDebitos - dblSomaCreditos;  
    jtxfDiferenca.setText(nf.format(dblDiferenca));

  }

  //===================================================

  //===================================================
  public void preencherCamposDaTabela(int intPosicao)
  {
    //intPosicao = 0;
    String  strClave               = "";
    String  strDataLancam          = "";
    String  strDebitoReduzido      = "";
    String  strDebitoLongo         = "";
    String  strCreditoReduzido     = "";
    String  strCreditoLongo        = "";
    String  strValorDebito         = "";
    String  strValorCredito        = "";
    String  strCodigoHistorico     = "";
    String  strComplemento         = "";
    String  strNaoPrimeiraFormula  = "";
    String  strNomeContaDebito     = "";
    String  strNomeContaCredito    = "";
    String  strTextoCodigoHistorio = "";
    String  strValorPartida        = "";

    double dblSomaDebitos  = 0;
    double dblSomaCreditos = 0;
    double dblDiferenca    = 0;

    ULancamAux lancamaux = new ULancamAux();
    long lngLinhas = 0;

    if(m_dataLancAux.estaVazio() == true)
    {
      lngLinhas = 0;
    } 
    else
    {
      lngLinhas = 1;
    }

//    lngLinhas = lancamaux.verSeTabelaLancamAuxVazia(conn); // problema

    NumberFormat nf = NumberFormat.getInstance(); //getCurrencyInstance(); //
    nf.setMinimumFractionDigits(2);   
/*
    //----------------------------------------------
    ///jtxfData.setText(strClave.valueOf(laux.getDATALANCAM()));
    jtxfData.setText(ValidadorData.formatarData(strClave.valueOf(laux.getDATALANCAM())));
    jtxfClave.setText(strClave.valueOf(laux.getCLAVE()));
    jtxfCodRedDebito.setText(strClave.valueOf(laux.getDEBITOREDUZIDO()));
    jtxfNomeContaDebito.setText(strClave.valueOf(laux.getNOMECONTADEBITO()));
    jtxfCodContabilDebito.setText(strClave.valueOf(laux.getDEBITOLONGO()));
    jtxfCodRedCredito.setText(strClave.valueOf(laux.getCREDITOREDUZIDO()));
    jtxfCodContabilCredito.setText(strClave.valueOf(laux.getCREDITOLONGO()));
    jtxfNomeContaCredito.setText(strClave.valueOf(laux.getNOMECONTACREDITO()));
    jtxfValorPartida.setText(strClave.valueOf(laux.getVALORPARTIDA()));
    jtxfValorPartida.setText(jtxfValorPartida.getText().trim());
    jtxfCodHistorico.setText(strClave.valueOf(laux.getCODIGOHISTORICO()));
    jtxfTextoHistorico.setText(strClave.valueOf(laux.getTEXTOCODIGOHISTORIO()));
    jtxfComplemento.setText(strClave.valueOf(laux.getCOMPLEMENTO()));
    jtxfCNPF.setText(strClave.valueOf(laux.getNAOPRIMEIRAFORMULA()));
    jtxfValorPartidaDebito.setText(strClave.valueOf(laux.getVALORDEBITO()));
    jtxfValorPartidaCredito.setText(strClave.valueOf(laux.getVALORCREDITO()));
    //...............................................


*/
    if(lngLinhas > 0)  
    {
      LancamauxData laux = (LancamauxData)m_dataLancAux.getPosicaoAt(intPosicao);
      //----------------------------------------------
      UCalamGeral calamgeral = new UCalamGeral();
      ///strDataJava = laux.getDATALANCAM().toString();
      ////strDataJava = ValidadorData.formatarData(laux.getDATALANCAM().toString());
      strDataJava = laux.getDATALANCAM().toString();
      ///jtxfData.setText(calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));
      
      System.out.println(strDataJava + "<=====================================================<<");
      jtxfData.setText(strDataJava); //2026
      //jtxfDataDoLancamento.setText(strClave.valueOf(laux.getDATALANCAM()));
       jtxfClave.setText(strClave.valueOf(laux.getCLAVE()));
      jtxfCodRedDebito.setText(strClave.valueOf(laux.getDEBITOREDUZIDO()));
      jtxfNomeContaDebito.setText(strClave.valueOf(laux.getNOMECONTADEBITO()));
      jtxfCodContabilDebito.setText(strClave.valueOf(laux.getDEBITOLONGO()));
      jtxfCodRedCredito.setText(strClave.valueOf(laux.getCREDITOREDUZIDO()));
      jtxfCodContabilCredito.setText(strClave.valueOf(laux.getCREDITOLONGO()));
      jtxfNomeContaCredito.setText(strClave.valueOf(laux.getNOMECONTACREDITO()));
      jtxfValorPartida.setText(strClave.valueOf(laux.getVALORPARTIDA()));
      jtxfValorPartida.setText(jtxfValorPartida.getText().trim());
      jtxfCodHistorico.setText(strClave.valueOf(laux.getCODIGOHISTORICO()));
      jtxfTextoHistorico.setText(strClave.valueOf(laux.getTEXTOCODIGOHISTORIO()));
      jtxfComplemento.setText(strClave.valueOf(laux.getCOMPLEMENTO()));
      jtxfCNPF.setText(strClave.valueOf(laux.getNAOPRIMEIRAFORMULA()));
      //...............................................
      //------------ somar ----------------------------
      //double somarAcumulado(int intDebitoOuCredito) // 1 = debito, 2 = credito
 
      dblSomaDebitos  = somarAcumulado(1); // 1 = debito, 2 = credito
      dblSomaCreditos = somarAcumulado(2);

      jtxfSomaDebitos.setText(nf.format(dblSomaDebitos));
      jtxfSomaCreditos.setText(nf.format(dblSomaCreditos));

      String strSomaDebitos  = "";
      String strSomaCreditos = ""; 

      strSomaDebitos  = calamgeral.converterVirgulaParaPontoEmValorMonetarioExcluindoPontosSeparadores(jtxfSomaDebitos.getText().trim());
      strSomaCreditos = calamgeral.converterVirgulaParaPontoEmValorMonetarioExcluindoPontosSeparadores(jtxfSomaCreditos.getText().trim());

      dblDiferenca = Double.parseDouble(strSomaDebitos.trim()) - Double.parseDouble(strSomaCreditos.trim());

      if(dblDiferenca > 0 || dblDiferenca < 0)
      {
         jtxfDiferenca.setBackground(Color.red);
         jtxfDiferenca.setForeground(Color.white);
      }
      else
      {
         jtxfDiferenca.setBackground(Color.green);
         jtxfDiferenca.setForeground(Color.black); 
      } 

      //JOptionPane.showMessageDialog(null,strSomaDebitos + " | " + strSomaCreditos + " | " + dblDiferenca , "Conferencia", JOptionPane.ERROR_MESSAGE);

      jtxfDiferenca.setText(nf.format(dblDiferenca));
      //===============================================
      //---------------- Lancamento excluido logicamente -------------------
      if(Long.parseLong(jtxfCNPF.getText().trim()) < 0)
      {
         jtxfCNPF.setBackground(Color.red);

      }
      else
      {
         jtxfCNPF.setBackground(Color.green);
      }
      //--------------------------------------------------------------------


    }
    else
    {

      jtxfData.setText("");
      jtxfClave.setText("");
      jtxfCodRedDebito.setText("");
      jtxfNomeContaDebito.setText("");
      jtxfCodContabilDebito.setText("");
      jtxfCodRedCredito.setText("");
      jtxfCodContabilCredito.setText("");
      jtxfNomeContaCredito.setText("");
      jtxfValorPartida.setText("");
      jtxfValorPartida.setText("");
      jtxfCodHistorico.setText("");
      jtxfTextoHistorico.setText("");
      jtxfComplemento.setText("");
      jtxfCNPF.setText("");

      //------------ somar ----------------------------
      jtxfSomaDebitos.setText("");
      jtxfSomaCreditos.setText("");
      jtxfDiferenca.setText("");
    }

      //===============================================

  }

  //===================================================
  public void procurarClave()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         Enumeration enumer = m_dataLancAux.getElementos(); 
         int    intClave    =  0; 
         String strclave    = "";
         //...............................................
         strclave = jtxfProcurarClave.getText();
         strclave = strclave.trim();
         jtxfProcurarClave.setText(strclave);

         UCalamGeral calamGeral = new UCalamGeral();

         if(calamGeral.verSeStringSoTemNumeros(strclave)== true)
         {
         }
         else
         {
            JOptionPane.showMessageDialog(LancamentoMultiploAuxiliarGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
            return;
         }
         intClave = Integer.parseInt(strclave);
         if(intClave <= 0)
         {
           JOptionPane.showMessageDialog(LancamentoMultiploAuxiliarGui.this, "107 O C�digo tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
           return;
         }
         //----------------------------------------------
         int intIteracoes = 0; boolean bolHouveBreak = false;
         while(enumer.hasMoreElements())
         {
           enumer.nextElement();
           LancamauxData ln = (LancamauxData)m_dataLancAux.getPosicaoAt(intIteracoes); 

           if(ln.getCLAVE().intValue()  ==  intClave ) 
           {
              bolHouveBreak = true;
              break;
           }

           intIteracoes += 1;
         }
         //...............................................
         if(bolHouveBreak == false)
         {
           // clave n�o encontrada 
           JOptionPane.showMessageDialog(LancamentoMultiploAuxiliarGui.this, "C�digo n�o encontrado" , "Mensagem", JOptionPane.ERROR_MESSAGE);
           jtxfProcurarClave.setText(""); 
           return;
         } 
         //..............................................
         intPosicao = intIteracoes; 
         preencherCamposDaTabela(intPosicao);
  }

  //====================================================

  //Overridden so we can exit when window is closed
  protected void processWindowEvent(WindowEvent e) 
  {
    super.processWindowEvent(e);
    if (e.getID() == WindowEvent.WINDOW_CLOSING) 
    {
      System.exit(0);
    }
  }

  //LancamentoMultiploAuxiliarGui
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
          LancamentoMultiploAuxiliarGui d = new LancamentoMultiploAuxiliarGui(f, "Lancamento Multiplo Auxiliar",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);

    //.........................................
    //LancamentoMultiploAuxiliarGui frame = new LancamentoMultiploAuxiliarGui();
    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //frame.setVisible(true);

  }


  //============================================================================
  //public class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 

       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if (aComponent.equals(jtxfCodRedDebito)) //tf1)) 
         { 
           //enterPressesWhenFocused(tf1); 
           return jtxfCodRedCredito; //tf2; 
         } 
         else if (aComponent.equals(jtxfCodRedCredito)) //tf2)) 
         { 
           return jtxfValorPartida; //tf3; 
         } 
         else if (aComponent.equals(jtxfValorPartida)) //tf3)) 
         {
           return jtxfCodHistorico; //tf4; 
         } 
         else if (aComponent.equals(jtxfCodHistorico)) //tf4)) 
         { 
           return jtxfComplemento; //tf5; 
         } 
         else if (aComponent.equals(jtxfComplemento)) //tf5)) 
         { 
           //return jtxfCodRedDebito; //tf6; 
           return LancamentoMultiploAuxiliarGui.this; //25-10 ottto
         } 
         else if (aComponent.equals(jtxfProcurarClave)) //tf6)) 
         { 
           return LancamentoMultiploAuxiliarGui.this; //return tf1; //table;
         } 
         else if (aComponent.equals(jtxfValorPartidaaSelecionar)) 
         { 
           return LancamentoMultiploAuxiliarGui.this; //tf1;
         } 
         return jtxfCodRedDebito; //tf1;
     } 

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
       if (aComponent.equals(jtxfCodRedDebito)) //tf1))
       {
         return jtxfComplemento; //table; 
       }
       else if (aComponent.equals(jtxfCodRedCredito)) //tf2)) 
       {
         return jtxfCodRedDebito; //tf1;
       }
       else if (aComponent.equals(jtxfValorPartida)) //tf3)) 
       {
         return jtxfCodRedCredito; //tf2; 
       }
       else if (aComponent.equals(jtxfCodHistorico)) //tf4))
       { 
         return jtxfValorPartida; //tf3;
       }
       else if (aComponent.equals(jtxfComplemento)) //tf5)) 
       {
         return jtxfCodRedDebito; //tf4;
       }
       //else if (aComponent.equals(jtxfProcurarClave))
       //{ 
       //  return tf5;
       //}
       //else if (aComponent.equals(table)) 
       //{ 
       //  return tf6;
       //} 
       return jtxfComplemento; //tf1; 
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
//       return jtxfCodRedDebito; //tf1; 
         return LancamentoMultiploAuxiliarGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return jtxfComplemento; //table;
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
       return jtxfCodRedDebito; //tf1; 
     }

   }


  //=================================================

  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      //JOptionPane.showMessageDialog(null,"Algo foi digitado " );
      if(     keyCode == KeyEvent.VK_F5)  {incluirLancamento() ; }
      else if(keyCode == KeyEvent.VK_F6)  {alterarLancamento() ; }
      else if(keyCode == KeyEvent.VK_F12) {excluirLancamento() ; }
      else if(keyCode == KeyEvent.VK_F7)  {cancelarLancamento(); }   
      else if(keyCode == KeyEvent.VK_F8)  {gravarLancamento()  ; }
      else if(keyCode == KeyEvent.VK_F2)  {consultarContas()   ; }
      else if(keyCode == KeyEvent.VK_F4)  {voltar()            ; }
      else if(keyCode == KeyEvent.VK_F11) {jtxfProcurarClave.requestFocus(); }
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
       //JOptionPane.showMessageDialog(null,"Algo est� sendo preenchido " );
    }

  } //Fim class KeyHandler

  //-------------------------------------------------------------------
  public void consultarContas()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         //JOptionPane.showMessageDialog(null, "Apertou Contas F2"); 
         //new PlanoDeContasGui();
         new ConsultarContasGui(LancamentoMultiploAuxiliarGui.this, "Consultar Contas",
                                  "Versao JDialog", conn);
  }

  public void voltar()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  public void inicio()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

         intPosicao = 0;
          //...............................................
         if(intPosicao < 0 || intPosicao >= m_dataLancAux.getRowCount() )
         {
           JOptionPane.showMessageDialog(null,"A tabela Auxiliar estah vazia");
           return; //nRow = getRowCount() - 1;  //23-01-2006
         }
         //...............................................
         m_dataLancAux.getPosicaoAt(intPosicao);
         //JButton button = (JButton)evt.getSource();
         int index = intPosicao; 
         m_table.changeSelection(intPosicao , 0, false, false);
         preencherCamposDaTabela(intPosicao);
  }
  //----------------------------------------------------------
  public void seguinte()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         intPosicao = intPosicao + 1;
         if(intPosicao >= m_dataLancAux.getRowCount() ) {intPosicao = m_dataLancAux.getRowCount() - 1;}
         m_dataLancAux.getPosicaoAt(intPosicao);
  //       JButton button = (JButton)evt.getSource();
         int index = intPosicao; 
         m_table.changeSelection(intPosicao , // int�rowIndex, 
                               0,             // int�columnIndex,
                               false,         // boolean�toggle,
                               false);        // boolean�extend)
         preencherCamposDaTabela(intPosicao);
  }
  //-----------------------------------------------------------
  public void anterior()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         intPosicao = intPosicao - 1;
         if(intPosicao < 0) {intPosicao = 0;}
         m_dataLancAux.getPosicaoAt(intPosicao);
         //JButton button = (JButton)evt.getSource();
         int index = intPosicao; 
         m_table.changeSelection(intPosicao , 0, false, false);
         preencherCamposDaTabela(intPosicao);

  }
  //-----------------------------------------------------------
  public void fim()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         intPosicao = m_dataLancAux.getRowCount() - 1;
         m_dataLancAux.getPosicaoAt(intPosicao);
         //JButton button = (JButton)evt.getSource();
         int index = intPosicao; 
         m_table.changeSelection(intPosicao , 0, false, false);
         preencherCamposDaTabela(intPosicao);

  }
  //-----------------------------------------------------------  
  public void cancelarLancamento()
  {
           // ------------ ver se h� opera��o em curso ----------------
           if(intStatus < 1)
           {
             return;
           }
           //----------------------------------------------
           intPosicao = intPosicaoAnt;
           int    intCodigoHistorico = 0;
           String strCodigoHistorico = "";
           String strTextoHistorico  = "";

          try
          {
             //jpnlStatus.setBackground(Color.cyan);
             jlblStatus.setBackground(Color.cyan);
             jlblStatus.setText("Inativo");
             m_table.changeSelection(intPosicao , 0, false, false);
             preencherCamposDaTabela(intPosicao);
          }
          catch(Exception ex)
          {
            JOptionPane.showMessageDialog(null, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            bloquearCampos();
          }
          //.................................................
          setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
          String strNovoCodigo = "";
          intStatus = 0; //0=inativo, 1=incluir, 2=alterar
          bloquearCampos();

  }  //Fim cancelarLancamento

  public void gravarLancamento()
  {
           // ------------ ver se h� opera��o em curso ----------------
           if(intStatus < 1)
           {
             JOptionPane.showMessageDialog(null,"Nenhuma opera��o est� em curso. Execute antes Incluir ou Alterar", "Display",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           //==================== Incluir ou Alterar ===================
           switch(intStatus)
           {
             case 1: // Incluir
                  //if(jtxfTextoDoHistorico.getText().trim().equals("") || jtxfTextoDoHistorico.getText().trim().length() < 1)
                  //{
                  //  JOptionPane.showMessageDialog(null,"Digite o Texto do Hist�rico", "Display",JOptionPane.PLAIN_MESSAGE);
                  //  return;
                  //}
                  break;
             case 2: //Alterar
                  //=======================================================
                  //if(jtxfTextoDoHistorico.getText().trim().equals("") || jtxfTextoDoHistorico.getText().trim().length() < 1)
                  //{
                  //  JOptionPane.showMessageDialog(null,"Digite o Texto do Hist�rico", "Display",JOptionPane.PLAIN_MESSAGE);
                  //  return;
                  //}
                  break; 
           }
           //jpnlStatus.setBackground(Color.cyan);
           jlblStatus.setBackground(Color.cyan);
           jlblStatus.setText("Inativo");

           setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
           String strNovoCodigo = "";
           intStatus = 0; //0=inativo, 1=incluir, 2=alterar
           bloquearCampos();
  }  //Fim gravarLancamento

  public void incluirLancamento()
  {
     //JOptionPane.showMessageDialog(null,"F5 foi apertado " + keyCode);
     // ------------ ver se h� opera��o em curso ----------------
     if(intStatus > 0)
     {
       JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
       return;
     }
     //------------- retrieve
     intPosicaoAnt = intPosicao;

     setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

     try
     {
       // jpnlStatus.setBackground(Color.green); //cyan); //.setOpaque(true); 
       jlblStatus.setBackground(Color.green);
       jlblStatus.setText("Incluindo");
       desBloquearCampos();

     }
     catch(Exception ex)
     {
       JOptionPane.showMessageDialog(null, "Error cancelling: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
       bloquearCampos();
     }

     setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
     String strNovoCodigo = "";

     intStatus = 1; //0=inativo, 1=incluir, 2=alterar
  }

  public void alterarLancamento()
  {
    if(intStatus > 0)
    {
      JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
      return;
    }
    //jpnlStatus.setBackground(new Color(255,255,0)); //Color.cyan);
    jlblStatus.setBackground(new Color(255,255,0)); //Color.green);
    jlblStatus.setText("Alterando");
    String strNovoCodigo = "";
    intStatus = 2; //0=inativo, 1=incluir, 2=alterar
    desBloquearCampos(); 

  }

  public void excluirLancamento()
  {
    // ------------ ver se h� opera��o em curso ----------------
    if(intStatus > 0)
    {
      JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
      return;
    }
    //----------------------------------------------
    if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
           "Deseja mesmo excluir?",
            null, //BOX_TITLE,
            JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
    {
      return;
    }
    //JOptionPane.showMessageDialog(null,"Aqui ser� executada a rotina de exclus�o ", "Display",JOptionPane.PLAIN_MESSAGE);

    setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
    setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
    String strNovoCodigo = "";
    intStatus = 0; //0=inativo, 1=incluir, 2=alterar
    bloquearCampos();

  } //Fim excluirRegistro

  //====================== Alt + Tecla ==============
  public class GravarSemRegistrosExcluidos extends AbstractAction 
  {
    public GravarSemRegistrosExcluidos() 
    {
      putValue(NAME, "Gravar SEM os Registros Excluidos");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_G));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      JOptionPane.showMessageDialog(null, "Apertou G");
    }
  }
  //------------------------------------------------
  public class ConsultarHistoricos extends AbstractAction 
  {
    public ConsultarHistoricos() 
    {
      putValue(NAME, "Hist�ricos");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_H));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+H");
      new MostrarHistoricosGui(LancamentoMultiploAuxiliarGui.this, "Mostrar Historicos", "Versao JDialog", conn);      
    }
  }
  //-------------------------------------------------
  public class OKProcurarClave extends AbstractAction 
  {
    public OKProcurarClave() 
    {
      putValue(NAME, "OK");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_O));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //jtxfProcurarClave.setNextFocusableComponent(LancamentoMultiploAuxiliarGui.this);  //oooto

      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+O");
      procurarClave();
    }
  }
  //-------------------------------------------
  public class ConsultarLancamentos extends AbstractAction 
  {
    public ConsultarLancamentos() 
    {
      putValue(NAME, "Lan�am");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_L));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+L");
      new ConsultarLancamentosGui(LancamentoMultiploAuxiliarGui.this, "Consultar Lancamentos", "Versao JDialog", conn) ;
    }
  }
  //-------------------------------------------------
  public class EsvaziarTabelaAuxiliar extends AbstractAction 
  {
    public EsvaziarTabelaAuxiliar() 
    {
      putValue(NAME, "Esvaziar Tabela Auxiliar");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_E));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      JOptionPane.showMessageDialog(null, "Apertou Alt+E");
    }
  }
  //-------------------------------------------------
  public class Ativar extends AbstractAction 
  {
    public Ativar() 
    {
      putValue(NAME, "Ativar");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_A));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      JOptionPane.showMessageDialog(null, "Apertou Alt+A");
    }
  }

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

  //--------------------------------------------------------
  public double somarAcumulado(int intDebitoOuCredito) // 1 = debito, 2 = credito
  {
      double dblSomaAcumulada = 0;

      //public Double getVALORDEBITO() 
      //public Double getVALORCREDITO()

         Enumeration enumer = m_dataLancAux.getElementos(); 
         int    intClave    =  0; 
         String strclave    = "";
         //...............................................

         UCalamGeral calamGeral = new UCalamGeral();

         //----------------------------------------------
         int intIteracoes = 0; 
         while(enumer.hasMoreElements())
         {
           enumer.nextElement();
           LancamauxData ln = (LancamauxData)m_dataLancAux.getPosicaoAt(intIteracoes); 

           //if(ln.getCLAVE().intValue()  ==  intClave ) 
           if(ln.getNAOPRIMEIRAFORMULA().doubleValue() > 0)
           {
             switch(intDebitoOuCredito)
             {
                case 1:
                  dblSomaAcumulada = dblSomaAcumulada + ln.getVALORDEBITO().doubleValue();
                  break;
                case 2:
                  dblSomaAcumulada = dblSomaAcumulada + ln.getVALORCREDITO().doubleValue();
                  break;
                default:
                  JOptionPane.showMessageDialog(LancamentoMultiploAuxiliarGui.this, "Erro Fatal na Soma " + intDebitoOuCredito  , "Mensagem", JOptionPane.ERROR_MESSAGE);
                  return 0;
             }
           }

           intIteracoes += 1;
         }
         //...............................................
         //} 
         //..............................................
//JOptionPane.showMessageDialog(LancamentosMultiplosGui.this, "Erro Fatal na Soma " + intDebitoOuCredito  , "Mensagem", JOptionPane.ERROR_MESSAGE);

         return dblSomaAcumulada;
  }
  //-------------------------------------------------------------------


} //Fim classeLancamentoMultiploAuxiliarGui



