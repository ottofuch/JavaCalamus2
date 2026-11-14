package javacalamusteste;

// LancamentosGui //03-02-2006 Dialog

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
import java.util.logging.Level;
import java.util.logging.Logger;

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

  public void refrescarTela()

 */

public class LancamentosGui extends JDialog //JFrame 
{
  LancamentosTableData m_dataLanc  = new LancamentosTableData(); 

  private Action MostrarTabelaDeLancamentos = new MostrarTabelaDeLancamentos();
  private Action Voltar2                    = new Voltar2();
  private Action Balancete                  = new Balancete();
  private Action NovoPeriodo                = new NovoPeriodo();
  private Action Razao                      = new Razao();
  private Action PlanoDeContas              = new PlanoDeContas();
  private Action Historicos                 = new Historicos();
  private Action Molde                      = new Molde();
  private Action AlterarData                = new AlterarData(); 
  private Action ExcluirPartidaMultipla     = new ExcluirPartidaMultipla();

  String strConsultaSQL = "";
  int intPosicao        = 0;
  int intPosicaoAnt     = 0;
  int intStatus         = 0;

  JPanel contentPane;
  JPanel jpnlNavegar = new JPanel();
  Border border1;

  JButton jbtnFim = new JButton();
  JButton jbtnSeguinte = new JButton();
  JButton jbtnInicio = new JButton();
  JButton jbtnAnterior = new JButton();

  Border border2;
  Border border3;
  JPanel jpnlPartidasMultiplas = new JPanel();
  Border border4;
  TitledBorder titledBorder1;

  //JButton jbtnCarregar = new JButton();

  JButton jbtnMolde = new JButton();
  JButton jbtnAlterarData = new JButton();
  JButton jbtnExcluirPartidaMultipla = new JButton();

  JLabel jlblPartidaSimples = new JLabel();
  JPanel jpnlPartidaSimples = new JPanel();
  JPanel jpnlOperacoes = new JPanel();
  Border border5;

  JButton jbtnVoltar = new JButton();
  JButton jbtnGravar = new JButton();
  JButton jbtnCancelar = new JButton();
  JButton jbtnExcluir = new JButton();
  JButton jbtnAlterar = new JButton();
  JButton jbtnIncluir = new JButton();

  JLabel jlblDataDoLancamento = new JLabel();
  JTextField jtxfDataDoLancamento = new JTextField();
  JLabel klblClave = new JLabel();
  JTextField jtxfClave = new JTextField();

  JButton jbtnMostrarTabelaDeLancamentos = new JButton();

  JLabel jlblCodigoReduzido = new JLabel();
  JLabel jlblCodigoDoPlanodeContas = new JLabel();
  JLabel jlblDebito = new JLabel();
  JLabel jlblCredito = new JLabel();
  JTextField jtxfCodRedDebito = new JTextField();
  JTextField jtxfCodRedCredito = new JTextField();
  JTextField jtxfPlanConDebito = new JTextField();
  JTextField jtxfPlanConCredito = new JTextField();
  JTextField jtxfNomeContaDebito = new JTextField();
  JTextField jtxfNomeContaCredito = new JTextField();
  JLabel jlblValor = new JLabel();
  JLabel klblCodigoDoHistorico = new JLabel();
  JTextField jtxfValor = new JTextField();
  JTextField jtxfCodigoDoHistorico = new JTextField();
  JTextField jtxfTextoDoHistorico = new JTextField();
  JLabel jlblComplemento = new JLabel();
  JTextField jtxfTextoDoComplemento = new JTextField();
  JPanel jpnlStatus = new JPanel();
  JLabel jlblStatus = new JLabel();
  JLabel jlblNaoPrimeiraFormula = new JLabel();
  JTextField jtxfNaoPrimeiraFormula = new JTextField();
  JButton jbtnVoltar2 = new JButton();
  JPanel jPanel1 = new JPanel();
  TitledBorder titledBorder2;
  JTextField jtxfProcurar = new JTextField();
  JButton jbtnAchar = new JButton();
  JPanel jpnlConsultas = new JPanel();
  JButton jbtnBalancete = new JButton();
  JButton jbtnConsultarConta = new JButton();
  JButton jbtnNovoPeriodo = new JButton();
  JButton jbtnRazao = new JButton();
  JButton jbtnPlanoDeContas = new JButton();
  JButton jbtnHistoricos = new JButton();
  Border border6;

  long   lngCNPF    = 0;
  long   lngClaveMaisAlta = 0;
  String strDataJava = "";

  Connection conn = null;  
  String strMensagem = "";

  static MyOwnFocusTraversalPolicy newPolicy;
  
  String strInicioDoPeriodoContabil = "";
  String strFimDoPeriodoContabil    = "";

  //================================================
  public LancamentosGui(Frame f, String title, String message, String strPeriodoContabilInicio, String strPeriodoContabilFim) 
  {
     super(f, title, true);
     strMensagem = message;
     strInicioDoPeriodoContabil = strPeriodoContabilInicio;
     strFimDoPeriodoContabil    = strPeriodoContabilFim;
     executarLancamentosGui(); //conn);
  }
  //---------------------------------------------------
  public LancamentosGui(Frame f, String title, String message, Connection con, String strPeriodoContabilInicio, String strPeriodoContabilFim) 
  {
     super(f, title, true);
     strMensagem = message;
     strInicioDoPeriodoContabil = strPeriodoContabilInicio;
     strFimDoPeriodoContabil    = strPeriodoContabilFim;
     conn = con;
     executarLancamentosGui(); //conn);
  }
  //---------------------------------------------------
  //      LancamentosGui(JavaCalamusTeste.this, "Lancamentos","Versao JDialog", conn, strPeriodoContabilInicio, strPeriodoContabilFim)
  public LancamentosGui(JDialog f, String title, String message, Connection con, String strPeriodoContabilInicio, String strPeriodoContabilFim) 
  {
     super(f, title, true);
     strMensagem = message;
     strInicioDoPeriodoContabil = strPeriodoContabilInicio;
     strFimDoPeriodoContabil    = strPeriodoContabilFim;
     conn = con;
     executarLancamentosGui();//conn);
  }
  //---------------------------------------------------
  //      LancamentosGui(JavaCalamusTeste.this, "Lancamentos","Versao JDialog", conn, strPeriodoContabilInicio, strPeriodoContabilFim)
  public LancamentosGui(JDialog f, String title, String message, String strPeriodoContabilInicio, String strPeriodoContabilFim) 
  {
     super(f, title, true);
     strMensagem = message;
     strInicioDoPeriodoContabil = strPeriodoContabilInicio;
     strFimDoPeriodoContabil    = strPeriodoContabilFim;
     //conn = con;
     executarLancamentosGui();//conn);
  }

  //---------------------- com con ------------------------
  /*
  public void executarLancamentosGui() //Connection con) 
  {
    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    newPolicy = new MyOwnFocusTraversalPolicy();

    Connection conn = null; 
    //conn = con;
        
    KeyHandler listener = new KeyHandler();
    this.addKeyListener(listener);
    this.setFocusable(true);  

    try 
    {
      //.............................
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
        System.out.println("LancGUI (2) SQL Exception... 6. Erro dos Bravos");
        ex.printStackTrace();
      }
      //--------------------------------------------------------
      Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
      Set newForwardKeys = new HashSet(forwardKeys);
      newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
      setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
      this.setFocusTraversalPolicy(newPolicy);
      //-------------------------------------------------
//JOptionPane.showMessageDialog(null,"Parada 1");
      jbInit(); 
//JOptionPane.showMessageDialog(null,"Parada 1.1");
      if(conn == null)
       {
         //...............................................................
         try 
         {
             conn = SelectApp.connect();
            //ConectarFirebird fireBird  = new ConectarFirebird();
            //conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("LancGUI 1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
            }
            else
            {
              System.out.println("LancGUI 1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
            }
            new UPlanoContas();  //    conn); 20220503
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
       } 
       else
       {
         System.out.println("LancGUI 1 apurarOMaiorGrau()");
       }  //fim if..else
       //.................................................
//JOptionPane.showMessageDialog(null,"Parada 2");
      //.............................

      //............................
         //strConsultaSQL = "SELECT first(100) * from lancamentos order by clave";
         strConsultaSQL = "SELECT * from lancamentos order by clave";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_dataLanc.retrieveDataPCLTD(strConsultaSQL); //, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(LancamentosGui.this, "1 Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         //-----------------------------------------------

         //-----------------------------------------------
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         //===============================================
         //...............................................

         intPosicao = 0;
         LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intPosicao); 

         //----------------------------------------------
         UCalamGeral calamgeral = new UCalamGeral();
         strDataJava = ln.getDATALANCAM().toString();
         //jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));
         jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaAAAAMMDDseparadorHifen(strDataJava.trim(), "_"));

         //jtxfDataDoLancamento.setText(ln.getDATALANCAM().toString() );
         jtxfClave.setText(ln.getCLAVE().toString());   
         jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
         jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
         jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
         jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
         jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
         jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
         jtxfValor.setText(ln.getVALORPARTIDA().trim());
         jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
         jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
         jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
         jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );

         jtxfProcurar.setText("");
         //...............................................
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         //===============================================
      //............................

      ////contentPane.remove(jbtnCarregar);   
      //-------------------------------------------------
      //Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
      //Set newForwardKeys = new HashSet(forwardKeys);
      //newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
      //setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
      //this.setFocusTraversalPolicy(newPolicy);
      //------------------------------------------------- 

    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  } 
*/
  //==============================================
  //============== executarLancamentosGui sem con ================
  public void executarLancamentosGui() 
  {
    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    newPolicy = new MyOwnFocusTraversalPolicy();

    //Connection conn = null; 
    //conn = con;
        
    KeyHandler listener = new KeyHandler();
    this.addKeyListener(listener);
    this.setFocusable(true);  

    try 
    {
      //.............................
      //---------------------- Acessando o Firebird -----------------------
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
      //--------------------------------------------------------
      Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
      Set newForwardKeys = new HashSet(forwardKeys);
      newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
      setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);
      this.setFocusTraversalPolicy(newPolicy);
      //-------------------------------------------------
      jbInit(); 
      //............................
         strConsultaSQL = "SELECT * from lancamentos order by clave";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_dataLanc.retrieveDataPCLTD(strConsultaSQL); 
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(LancamentosGui.this, "1 Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         //...............................................

         intPosicao = 0;
         LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intPosicao); 

         //----------------------------------------------
         UCalamGeral calamgeral = new UCalamGeral();
	 //DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");  
         //String strDate = dateFormat.format(ln.m_DATALANCAM); 
         //strDataJava = ln.getDATALANCAM().toString();
         //jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));
         //------------------------------------------------------
          DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
          String dataFormatada = dateFormat.format(ln.getDATALANCAM());
          jtxfDataDoLancamento.setText(dataFormatada);
         //------------------------------------------------------
     
	 //jtxfDataDoLancamento.setText(strDate);

         //jtxfDataDoLancamento.setText(ln.getDATALANCAM().toString() );
         jtxfClave.setText(ln.getCLAVE().toString());   
         jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
         jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
         jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
         jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
         jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
         jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
         jtxfValor.setText(ln.getVALORPARTIDA().trim());
         jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
         jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
         jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
         jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );

         jtxfProcurar.setText("");
         //...............................................
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         //===============================================

      //............................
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
  }//Fim executarLancamentosGui sem con
  //================================================


  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();
    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
    border2 = BorderFactory.createLineBorder(SystemColor.controlText,1);
    border3 = BorderFactory.createLineBorder(SystemColor.controlText,1);

    border4 = BorderFactory.createLineBorder(SystemColor.controlText,1);
    //titledBorder1 = new TitledBorder(new EtchedBorder(EtchedBorder.RAISED,new Color(0, 234, 0),new Color(0, 114, 0))," Partidas M�ltiplas ");
    titledBorder1 = new TitledBorder(border4, " Partidas M�ltiplas ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border5 = BorderFactory.createLineBorder(SystemColor.controlText,1);
    //titledBorder2 = new TitledBorder(BorderFactory.createEtchedBorder(new Color(148, 205, 208),new Color(72, 100, 102))," Consultar pela Clave");
    titledBorder2 = new TitledBorder(border5, " Consultar pela Clave F12 ",0,0,new java.awt.Font("Dialog", 0, 11)); 
 
    border6 = new EtchedBorder(EtchedBorder.RAISED,Color.white,new Color(148, 145, 140));
    contentPane.setLayout(null);
    this.setSize(new Dimension(750, 503));
    this.setTitle("Lancamentos 03-02-2006 Dialog");

   //.......................................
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

    this.setLocation((screenSize.width - frameSize.width) / 2, (screenSize.height - frameSize.height) / 2);
    //..........................................................
    jpnlNavegar.setBackground(new Color(105, 144, 146));
    jpnlNavegar.setBorder(border1);
    jpnlNavegar.setBounds(new Rectangle(14, 22, 208, 41));
    jpnlNavegar.setLayout(null);

    //..................................
    //jbtnCarregar.setBounds(100,350,176,25);
    //jbtnCarregar.setText("Carregar");

    //jbtnCarregar.addActionListener(new java.awt.event.ActionListener()
    //{
    //  public void actionPerformed(ActionEvent e)
    //  {
    //    jbtnCarregar_actionPerformed(e);
    //  }
    //});    

    //..................................

    jbtnFim.setBounds(new Rectangle(156, 6, 37, 25));
    jbtnFim.setMargin(new Insets(2, 1, 2, 1));
    jbtnFim.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnFim.setText(">>");
    jbtnFim.setFocusable(false);

    jbtnSeguinte.setBounds(new Rectangle(106, 7, 39, 25));
    jbtnSeguinte.setMargin(new Insets(2, 1, 2, 1));
    jbtnSeguinte.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnSeguinte.setText(">");
    jbtnSeguinte.setFocusable(false);

    jbtnInicio.setBounds(new Rectangle(12, 8, 37, 25));
    jbtnInicio.setMargin(new Insets(2, 1, 2, 1));
    jbtnInicio.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnInicio.setText("<<");
    jbtnInicio.setFocusable(false);


    jbtnAnterior.setBounds(new Rectangle(57, 8, 38, 25));
    jbtnAnterior.setMargin(new Insets(2, 1, 2, 1));
    jbtnAnterior.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnAnterior.setText("<");
    jbtnAnterior.setFocusable(false);

    jpnlPartidasMultiplas.setBackground(new Color(0, 164, 0));
    jpnlPartidasMultiplas.setBorder(titledBorder1);
    jpnlPartidasMultiplas.setBounds(new Rectangle(445, 10, 268, 58));
    jpnlPartidasMultiplas.setLayout(null);

    jbtnMolde = new JButton(Molde); 
    jbtnMolde.setBounds(new Rectangle(186, 20, 63, 25));
    jbtnMolde.setMargin(new Insets(2, 1, 2, 1));
    jbtnMolde.setFont(new java.awt.Font("Dialog", 0, 12));
    //jbtnMolde.setText("Molde");
    jbtnMolde.setFocusable(false);

    jbtnAlterarData = new JButton(AlterarData);
    jbtnAlterarData.setBounds(new Rectangle(89, 21, 84, 25));
    jbtnAlterarData.setMargin(new Insets(2, 1, 2, 1));
    jbtnAlterarData.setFont(new java.awt.Font("Dialog", 0, 12));
    //jbtnAlterarData.setText("Alterar Data");
    jbtnAlterarData.setFocusable(false);

    jbtnExcluirPartidaMultipla = new JButton(ExcluirPartidaMultipla);
    jbtnExcluirPartidaMultipla.setBounds(new Rectangle(13, 22, 67, 25));
    jbtnExcluirPartidaMultipla.setMargin(new Insets(2, 1, 2, 1));
    jbtnExcluirPartidaMultipla.setFont(new java.awt.Font("Dialog", 0, 12));
    //jbtnExcluirPartidaMultipla.setText("Excluir");
    jbtnExcluirPartidaMultipla.setFocusable(false);

    jlblPartidaSimples.setFont(new java.awt.Font("Dialog", 1, 18));
    jlblPartidaSimples.setForeground(Color.white);
    jlblPartidaSimples.setHorizontalAlignment(SwingConstants.CENTER);
    jlblPartidaSimples.setText("Partida Simples");
    jlblPartidaSimples.setBounds(new Rectangle(7, 12, 183, 15));

    jpnlPartidaSimples.setBackground(Color.blue);
    jpnlPartidaSimples.setBorder(border3);
    jpnlPartidaSimples.setBounds(new Rectangle(229, 21, 203, 42));
    jpnlPartidaSimples.setLayout(null);

    jpnlOperacoes.setBackground(Color.gray);
    jpnlOperacoes.setBorder(border5);
    jpnlOperacoes.setBounds(new Rectangle(86, 76, 584, 35));
    jpnlOperacoes.setLayout(null);

    jbtnVoltar.setBounds(new Rectangle(485, 5, 79, 25));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);

    jbtnGravar.setBounds(new Rectangle(391, 7, 83, 25));
    jbtnGravar.setMargin(new Insets(2, 1, 2, 1));
    jbtnGravar.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnGravar.setText("Gravar F8");
    jbtnGravar.setFocusable(false);

    jbtnCancelar.setBounds(new Rectangle(285, 7, 93, 25));
    jbtnCancelar.setMargin(new Insets(2, 1, 2, 1));
    jbtnCancelar.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnCancelar.setText("Cancelar F7");
    jbtnCancelar.setFocusable(false);

    jbtnExcluir.setBounds(new Rectangle(192, 6, 81, 25));
    jbtnExcluir.setMargin(new Insets(2, 1, 2, 1));
    jbtnExcluir.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnExcluir.setText("Excluir F9");
    jbtnExcluir.setFocusable(false);

    jbtnAlterar.setBounds(new Rectangle(103, 6, 79, 25));
    jbtnAlterar.setMargin(new Insets(2, 1, 2, 1));
    jbtnAlterar.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnAlterar.setText("Alterar F6");
    jbtnAlterar.setFocusable(false);

    jbtnIncluir.setBounds(new Rectangle(17, 6, 77, 25));
    jbtnIncluir.setMargin(new Insets(2, 1, 2, 1));
    jbtnIncluir.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnIncluir.setText("Incluir F5");
    jbtnIncluir.setFocusable(false);

    jlblDataDoLancamento.setText("Data do Lancamento F11");
    jlblDataDoLancamento.setFont(new java.awt.Font("Dialog", 0, 12));
    jlblDataDoLancamento.setBounds(new Rectangle(22, 120, 146, 15)); //116, 15));  

    jtxfDataDoLancamento.setText("");
    jtxfDataDoLancamento.setBounds(new Rectangle(170, 116, 77, 21));    //140, 116, 77, 21));
 
    klblClave.setText("Clave");
    klblClave.setFont(new java.awt.Font("Dialog", 0, 12));
    klblClave.setBounds(new Rectangle(286, 120, 53, 15));  //246, 120, 53, 15));         

    jtxfClave.setText("");
    jtxfClave.setBounds(new Rectangle(321, 117, 57, 21));  
    jtxfClave.setEditable(false);    
    jtxfClave.setBackground(Color.orange);

    jbtnMostrarTabelaDeLancamentos = new JButton(MostrarTabelaDeLancamentos);
    jbtnMostrarTabelaDeLancamentos.setBounds(new Rectangle(469, 130 /*118*/, 192, 25));
    jbtnMostrarTabelaDeLancamentos.setMargin(new Insets(2, 1, 2, 1));
    jbtnMostrarTabelaDeLancamentos.setFont(new java.awt.Font("Dialog", 0, 12));
    //jbtnMostrarTabelaDeLancamentos.setText("Mostrar Tabela de Lancamentos ");
    jbtnMostrarTabelaDeLancamentos.setFocusable(false);

    jlblCodigoReduzido.setText("Codigo Reduzido");
    jlblCodigoReduzido.setFont(new java.awt.Font("Dialog", 0, 12));
    jlblCodigoReduzido.setBounds(new Rectangle(104, 153, 99, 15));

    jlblCodigoDoPlanodeContas.setText("Codigo do Plano de Contas");
    jlblCodigoDoPlanodeContas.setFont(new java.awt.Font("Dialog", 0, 12));
    jlblCodigoDoPlanodeContas.setBounds(new Rectangle(201, 156, 176, 15));

    jlblDebito.setText("Debito");
    jlblDebito.setFont(new java.awt.Font("Dialog", 0, 12));
    jlblDebito.setBounds(new Rectangle(32, 168, 53, 15));

    jlblCredito.setText("Credito");
    jlblCredito.setFont(new java.awt.Font("Dialog", 0, 12));
    jlblCredito.setBounds(new Rectangle(32, 198, 52, 15));

    jtxfCodRedDebito.setText("");
    jtxfCodRedDebito.setBounds(new Rectangle(104, 171, 57, 21));

    jtxfCodRedCredito.setText("");
    jtxfCodRedCredito.setBounds(new Rectangle(103, 197, 57, 21));

    jtxfPlanConDebito.setText("");
    jtxfPlanConDebito.setBounds(new Rectangle(198, 171, 160, 21));
    jtxfPlanConDebito.setEditable(false);
    jtxfPlanConDebito.setBackground(Color.orange);

    jtxfPlanConCredito.setText("");
    jtxfPlanConCredito.setBounds(new Rectangle(197, 195, 162, 21));
    jtxfPlanConCredito.setEditable(false);
    jtxfPlanConCredito.setBackground(Color.orange);

    jtxfNomeContaDebito.setText("");
    jtxfNomeContaDebito.setBounds(new Rectangle(364, 172, 334, 21));
    jtxfNomeContaDebito.setEditable(false);
    jtxfNomeContaDebito.setBackground(Color.orange);

    jtxfNomeContaCredito.setText("");
    jtxfNomeContaCredito.setBounds(new Rectangle(365, 194, 334, 21));
    jtxfNomeContaCredito.setEditable(false);
    jtxfNomeContaCredito.setBackground(Color.orange);

    jlblValor.setText("Valor");
    jlblValor.setFont(new java.awt.Font("Dialog", 0, 12));
    jlblValor.setBounds(new Rectangle(32, 229, 34, 15));

    klblCodigoDoHistorico.setText("Codigo do Historico");
    klblCodigoDoHistorico.setFont(new java.awt.Font("Dialog", 0, 12));
    klblCodigoDoHistorico.setBounds(new Rectangle(16, 253, 114, 15));

    jtxfValor.setText("");
    jtxfValor.setBounds(new Rectangle(104, 226, 120, 21));

    jtxfCodigoDoHistorico.setText("");
    jtxfCodigoDoHistorico.setBounds(new Rectangle(131, 250, 57, 21));

    jtxfTextoDoHistorico.setText("");
    jtxfTextoDoHistorico.setBounds(new Rectangle(200, 249, 204, 21));
    jtxfTextoDoHistorico.setEditable(false);
    jtxfTextoDoHistorico.setBackground(Color.orange);

    jlblComplemento.setText("Complemento");
    jlblComplemento.setFont(new java.awt.Font("Dialog", 0, 12));
    jlblComplemento.setBounds(new Rectangle(16, 274, 82, 15));

    jtxfTextoDoComplemento.setText("");
    jtxfTextoDoComplemento.setBounds(new Rectangle(131, 277, 567, 21));

    jpnlStatus.setBackground(Color.cyan);
    jpnlStatus.setBorder(BorderFactory.createLineBorder(Color.black));
    jpnlStatus.setBounds(new Rectangle(476, 224, 202, 39));
    jpnlStatus.setLayout(null);

    jlblStatus.setFont(new java.awt.Font("Dialog", 1, 18));
    jlblStatus.setHorizontalAlignment(SwingConstants.CENTER);
    jlblStatus.setText("Inativo");
    jlblStatus.setBounds(new Rectangle(13, 13, 172, 15));

    jlblNaoPrimeiraFormula.setText("Nao Primeira Forrmula");
    jlblNaoPrimeiraFormula.setFont(new java.awt.Font("Dialog", 0, 12));
    jlblNaoPrimeiraFormula.setBounds(new Rectangle(13, 307, 126, 15));

    jtxfNaoPrimeiraFormula.setText("");
    jtxfNaoPrimeiraFormula.setBounds(new Rectangle(144, 305, 57, 21));
    jtxfNaoPrimeiraFormula.setEditable(false);
    jtxfNaoPrimeiraFormula.setBackground(Color.orange);

    jbtnVoltar2 = new JButton(Voltar2);  
    jbtnVoltar2.setBounds(new Rectangle(359, 351, 99, 25));
    jbtnVoltar2.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar2.setFont(new java.awt.Font("Dialog", 0, 12));
    //jbtnVoltar2.setText("Voltar F4");
    jbtnVoltar2.setFocusable(false);

    jPanel1.setBackground(new Color(104, 144, 146));
    jPanel1.setBorder(titledBorder2);
    jPanel1.setBounds(new Rectangle(509, 310, 159, 101));
    jPanel1.setLayout(null);

    jtxfProcurar.setText("Procurar");
    jtxfProcurar.setBounds(new Rectangle(49, 30, 59, 21));

    jbtnAchar.setBounds(new Rectangle(25, 62, 108, 25));
    jbtnAchar.setMargin(new Insets(2, 1, 2, 1));
    jbtnAchar.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnAchar.setText("Achar F3");
    jbtnAchar.setFocusable(false);

    jpnlConsultas.setBackground(Color.lightGray);
    jpnlConsultas.setBorder(border6);
    //jpnlConsultas.setBounds(new Rectangle(22, 424, 695, 38));
    jpnlConsultas.setBounds(new Rectangle(38, 424, 659, 38));
    jpnlConsultas.setLayout(null);
                              
    jbtnBalancete = new JButton(Balancete);
    jbtnBalancete.setBounds(new Rectangle(570, 7, 73, 25));
    jbtnBalancete.setMargin(new Insets(2, 1, 2, 1));
    jbtnBalancete.setFont(new java.awt.Font("Dialog", 0, 12));
    //jbtnBalancete.setText("Balancete");
    jbtnBalancete.setFocusable(false);

    jbtnConsultarConta.setBounds(new Rectangle(428, 8, 127, 25));
    jbtnConsultarConta.setMargin(new Insets(2, 1, 2, 1));
    jbtnConsultarConta.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnConsultarConta.setText("Consultar Conta F2");
    jbtnConsultarConta.setFocusable(false);

    jbtnNovoPeriodo = new JButton(NovoPeriodo);
    jbtnNovoPeriodo.setBounds(new Rectangle(314, 8, 99, 25));
    jbtnNovoPeriodo.setMargin(new Insets(2, 1, 2, 1));
    jbtnNovoPeriodo.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnNovoPeriodo.setText("Novo Periodo");
    jbtnNovoPeriodo.setFocusable(false);
 
    jbtnRazao = new JButton(Razao);
    jbtnRazao.setBounds(new Rectangle(238, 8, 65, 25));
    jbtnRazao.setMargin(new Insets(2, 1, 2, 1));
    jbtnRazao.setFont(new java.awt.Font("Dialog", 0, 12));
    //jbtnRazao.setText("Raz�o");
    jbtnRazao.setFocusable(false);

    jbtnPlanoDeContas = new JButton(PlanoDeContas);
    jbtnPlanoDeContas.setBounds(new Rectangle(110, 9, 113, 25));
    jbtnPlanoDeContas.setMargin(new Insets(2, 1, 2, 1));
    jbtnPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 12));
    //jbtnPlanoDeContas.setText("Plano de Contas");
    jbtnPlanoDeContas.setFocusable(false);

    jbtnHistoricos = new JButton(Historicos);
    jbtnHistoricos.setBounds(new Rectangle(14, 8, 83, 25));
    jbtnHistoricos.setMargin(new Insets(2, 1, 2, 1));
    jbtnHistoricos.setFont(new java.awt.Font("Dialog", 0, 12));
    jbtnHistoricos.setText("Historicos");
    jbtnHistoricos.setFocusable(false);

    //contentPane.add(jbtnCarregar,null);

    contentPane.add(jpnlNavegar, null);
    jpnlNavegar.add(jbtnInicio, null);
    jpnlNavegar.add(jbtnAnterior, null);
    jpnlNavegar.add(jbtnSeguinte, null);
    jpnlNavegar.add(jbtnFim, null);
    jpnlPartidasMultiplas.add(jbtnExcluirPartidaMultipla, null);
    jpnlPartidasMultiplas.add(jbtnAlterarData, null);
    jpnlPartidasMultiplas.add(jbtnMolde, null);
    contentPane.add(jpnlOperacoes, null);
    jpnlOperacoes.add(jbtnIncluir, null);
    jpnlOperacoes.add(jbtnAlterar, null);
    jpnlOperacoes.add(jbtnCancelar, null);
    jpnlOperacoes.add(jbtnGravar, null);
    jpnlOperacoes.add(jbtnExcluir, null);
    jpnlOperacoes.add(jbtnVoltar, null);
    contentPane.add(jlblDataDoLancamento, null);
    contentPane.add(jtxfDataDoLancamento, null);
    contentPane.add(klblClave, null);
    contentPane.add(jtxfClave, null);
    contentPane.add(jbtnMostrarTabelaDeLancamentos, null);
    contentPane.add(jlblCodigoReduzido, null);
    contentPane.add(jlblCodigoDoPlanodeContas, null);
    contentPane.add(jtxfCodRedDebito, null);
    contentPane.add(jtxfPlanConDebito, null);
    contentPane.add(jtxfNomeContaDebito, null);
    contentPane.add(jlblDebito, null);
    contentPane.add(jtxfCodRedCredito, null);
    contentPane.add(jlblCredito, null);
    contentPane.add(jtxfPlanConCredito, null);
    contentPane.add(jtxfNomeContaCredito, null);
    contentPane.add(jtxfValor, null);
    contentPane.add(jlblValor, null);
    contentPane.add(klblCodigoDoHistorico, null);
    contentPane.add(jtxfTextoDoHistorico, null);
    contentPane.add(jlblComplemento, null);
    contentPane.add(jtxfCodigoDoHistorico, null);
    contentPane.add(jtxfTextoDoComplemento, null);
    contentPane.add(jpnlStatus, null);
    jpnlStatus.add(jlblStatus, null);
    contentPane.add(jlblNaoPrimeiraFormula, null);
    contentPane.add(jtxfNaoPrimeiraFormula, null);
    contentPane.add(jbtnVoltar2, null);
    contentPane.add(jPanel1, null);
    jPanel1.add(jbtnAchar, null);
    jPanel1.add(jtxfProcurar, null);
    contentPane.add(jpnlConsultas, null);
    jpnlConsultas.add(jbtnHistoricos, null);
    jpnlConsultas.add(jbtnPlanoDeContas, null);
    jpnlConsultas.add(jbtnRazao, null);
    jpnlConsultas.add(jbtnNovoPeriodo, null);
    jpnlConsultas.add(jbtnConsultarConta, null);
    jpnlConsultas.add(jbtnBalancete, null);
    contentPane.add(jpnlPartidaSimples, null);
    jpnlPartidaSimples.add(jlblPartidaSimples, null);
    contentPane.add(jpnlPartidasMultiplas, null);

    //this.setVisible(true);

    //.......................................
    jbtnMostrarTabelaDeLancamentos.addActionListener( new java.awt.event.ActionListener() // Voltar
    {
      public void actionPerformed(ActionEvent ev)
      {
         //----------------------------------------------
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma operacao estc em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
         //----------------------------------------------
         //new ConsultarLancamentosGui(conn);
      } 
    });
  
    //.......................................
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener() // Voltar  Button1
    {
      public void actionPerformed(ActionEvent ev)
      {
         voltar();
/* voltar()
         //----------------------------------------------
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         //----------------------------------------------

        dispose();  //System.exit(0);
*/
      } 
    });
    
    //.......................................
    jbtnVoltar2.addActionListener(new java.awt.event.ActionListener() // Voltar  Button1
    {
      public void actionPerformed(ActionEvent ev)
      {
         //----------------------------------------------
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
         //----------------------------------------------

        //dispose();  //System.exit(0);
      } 
    });
      
    //.......................................
    jbtnMolde.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         //----------------------------------------------
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
         //----------------------------------------------

        //JOptionPane.showMessageDialog(null, "jbtnMolde ativado"  ,"Informa��o", JOptionPane.INFORMATION_MESSAGE);
//        new LancamentosMultiplosGui();  
      }
    });
   
    jbtnExcluirPartidaMultipla.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         //----------------------------------------------
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
         //----------------------------------------------

//        new ExcluirLancamentoMultiploGui();  
      }
    });
    jbtnAlterarData.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         //----------------------------------------------
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
         //----------------------------------------------
         //        new MudarDataLancamentoMultiploGui();  
      }
    });
    jbtnPlanoDeContas.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         //----------------------------------------------
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
         //----------------------------------------------

//        new PlanoDeContasGui();
      }
    });
    jbtnHistoricos.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         //----------------------------------------------
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         // return;
         //}
         //----------------------------------------------
//        new HistoricosGui(); 
      }
    });
   
    jbtnConsultarConta.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
        consultarContas();
/* consultarContas()
         //----------------------------------------------
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         //----------------------------------------------

         //        new ConsultarContasGui(); 
*/
      }
    });
    jbtnRazao.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         //----------------------------------------------
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
         //----------------------------------------------

//        new RelatorioRazaoGui(); 
      }
    });
    jbtnNovoPeriodo.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         //----------------------------------------------
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
         //----------------------------------------------

//        new GerarDadosBasicosGui(); 
      }
    });
    jbtnBalancete.addActionListener(new java.awt.event.ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
         //----------------------------------------------
         //if(intStatus > 0)
         //{
         //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
         //  return;
         //}
         //----------------------------------------------

//        new RelatorioBalanceteGui(); 
      }
    });


    //=========================MOVIMENTAR=============================
 
    //.......................................

   jbtnInicio.addActionListener(new java.awt.event.ActionListener()
   {
      public void actionPerformed(ActionEvent evt)
      {
         inicio();
/* inicio()
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

        intPosicao = 0;

        //int    intCodRed    =  0; 
        //String strCodRed    = "";
        //String strTipoConta = "";   
        //String strNomeConta = "";

        //...............................................
        //PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao); //m_vector.get(intPosicao);
        LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intPosicao);
        //----------------------------------------------
         UCalamGeral calamgeral = new UCalamGeral();
         strDataJava = ln.getDATALANCAM().toString();
         jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));

         //jtxfDataDoLancamento.setText(ln.getDATALANCAM().toString() );
         jtxfClave.setText(ln.getCLAVE().toString());   
         jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
         jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
         jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
         jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
         jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
         jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
         jtxfValor.setText(ln.getVALORPARTIDA().trim());
         jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
         jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
         jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
         jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );
         jtxfProcurar.setText("");
        //...............................................
*/
      }
   });
   //---------------------------------------------------

   jbtnFim.addActionListener(new java.awt.event.ActionListener()
   {
     public void actionPerformed(ActionEvent evt)
     {
        fim();
/* fim()
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

        //int    intCodRed    =  0; 
        //String strCodRed    = "";
        //String strTipoConta = "";   
        //String strNomeConta = "";
        //...............................................
        intPosicao = m_dataLanc.getRowCount() - 1; 
        
        //PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao); //m_vector.get(intPosicao);
        LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intPosicao);
        //----------------------------------------------
         UCalamGeral calamgeral = new UCalamGeral();
         strDataJava = ln.getDATALANCAM().toString();
         jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));

         //jtxfDataDoLancamento.setText(ln.getDATALANCAM().toString() );
         jtxfClave.setText(ln.getCLAVE().toString());   
         jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
         jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
         jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
         jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
         jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
         jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
         jtxfValor.setText(ln.getVALORPARTIDA().trim());
         jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
         jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
         jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
         jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );
         jtxfProcurar.setText("");
        //...............................................
*/
     }
   });
   //----------------------------
 
   jbtnAnterior.addActionListener(new java.awt.event.ActionListener()
   {
     public void actionPerformed(ActionEvent evt)
     {
        anterior();
/* anterior()
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

        //int    intCodRed    =  0; 
        //String strCodRed    = "";
        //String strTipoConta = "";   
        //String strNomeConta = "";
        //...............................................
        intPosicao = intPosicao - 1;
        if(intPosicao < 0) {intPosicao = 0;}
        //PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao); //m_vector.get(intPosicao);
        LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intPosicao);
        //----------------------------------------------
         UCalamGeral calamgeral = new UCalamGeral();
         strDataJava = ln.getDATALANCAM().toString();
         jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));

         //jtxfDataDoLancamento.setText(ln.getDATALANCAM().toString() );
         jtxfClave.setText(ln.getCLAVE().toString());   
         jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
         jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
         jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
         jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
         jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
         jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
         jtxfValor.setText(ln.getVALORPARTIDA().trim());
         jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
         jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
         jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
         jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );
         jtxfProcurar.setText("");
        //...............................................
*/
     }
   });
   //---------------------------------------------

   jbtnSeguinte.addActionListener(new java.awt.event.ActionListener()
   {
      public void actionPerformed(ActionEvent evt)
      {
         seguinte();
/* seguinte()
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

         //int    intCodRed    =  0; 
         //String strCodRed    = "";
         //String strTipoConta = "";   
         //String strNomeConta = "";
         //...............................................
         intPosicao = intPosicao + 1;
         if(intPosicao >= m_dataLanc.getRowCount() ) {intPosicao = m_dataLanc.getRowCount() - 1;}

         //PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intPosicao); //m_vector.get(intPosicao);
        LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intPosicao);
        //----------------------------------------------
         UCalamGeral calamgeral = new UCalamGeral();
         strDataJava = ln.getDATALANCAM().toString();
         jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));

         //jtxfDataDoLancamento.setText(ln.getDATALANCAM().toString() );
         jtxfClave.setText(ln.getCLAVE().toString());   
         jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
         jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
         jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
         jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
         jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
         jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
         jtxfValor.setText(ln.getVALORPARTIDA().trim());
         jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
         jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
         jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
         jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );
         jtxfProcurar.setText("");
         //...............................................
*/
      }
    });
    //.......................................
    //..................................

    jbtnAchar.addActionListener(new java.awt.event.ActionListener()
    {
       public void actionPerformed(ActionEvent evt)
       {
 //2022        Achar(); //2022 redundante e com resultado errado
/**/ //Achar()
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

         Enumeration enumera = m_dataLanc.getElementos(); 

         int    intClave    =  0; 
         String strclave    = "";
         //String strTipoConta = "";   
         //String strNomeConta = "";

         //...............................................
         ///int    intClave  = 0;
         strclave = jtxfProcurar.getText();
   //      strclave = strclave.trim();
   //      sjtxfProcurar.setText(strclave);
   
         UCalamGeral calamGeral = new UCalamGeral();

         if(calamGeral.verSeStringSoTemNumeros(strclave)== true)
         {
         }
         else
         {
            JOptionPane.showMessageDialog(LancamentosGui.this, "Alfa 107 O Codigo tem que ser um numero inteiro maior do que zero" , "Acerto", JOptionPane.ERROR_MESSAGE);
            return;
         }
         intClave = Integer.parseInt(strclave);
         if(intClave <= 0)
         {
           JOptionPane.showMessageDialog(LancamentosGui.this, "107 O Cooigo tem que ser um numero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
           return;
         }
         //----------------------------------------------
         int intIteracoes = 0; boolean bolHouveBreak = false;
         while(enumera.hasMoreElements())
         {
           enumera.nextElement();
           LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intIteracoes); 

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
           JOptionPane.showMessageDialog(LancamentosGui.this, "Codigo nao encontrado" , "Mensagem", JOptionPane.ERROR_MESSAGE);
           //jtxfProcurar.setText("");  //2022
           return;
         } 
         //..............................................

         intPosicao = intIteracoes; 
         //PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intIteracoes); //m_vector.get(intPosicao);
         LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intIteracoes);  
         //----------------------------------------------
         UCalamGeral calamgeral = new UCalamGeral();
  //       strDataJava = ln.getDATALANCAM().toString();
  //       jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));
         //------------------------------------------------------
          DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
          String dataFormatada = dateFormat.format(ln.getDATALANCAM());
          //------------------------------------------------------

          jtxfDataDoLancamento.setText(dataFormatada);
         //jtxfDataDoLancamento.setText(ln.getDATALANCAM().toString() );
         jtxfClave.setText(ln.getCLAVE().toString());   
         jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
         jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
         jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
         jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
         jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
         jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
         jtxfValor.setText(ln.getVALORPARTIDA().trim());
         jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
         jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
         jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
         jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );
         //jtxfProcurar.setText("");
         //...............................................
/**/
       }

      });  //Fim acharCodigoReduzido
    //======================================================

      //==================== jbtnIncluir ====================
 
       jbtnIncluir.addActionListener(new java.awt.event.ActionListener()
       {
           public void actionPerformed(ActionEvent evt)
           { 
              incluirLancamento();
         }
       });
       //..................... fim Incluir ......................


       //====================== Alterar ========================
       jbtnAlterar.addActionListener(new java.awt.event.ActionListener()
       {
           public void actionPerformed(ActionEvent evt)
           { 
              alterarLancamento();
         }
       });
       //-------------------- fim Alterar -----------------------

       //===================== Gravar ===========================
       jbtnGravar.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent evt)
         {  
            gravarLancamento();

         }
       });
       //.................... fim Gravar .........................

       //====================== Excluir ==========================
       jbtnExcluir.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent evt)
         { 
            excluirLancamento();
        }
      });

       //....................... fim Excluir .....................

       //==================== Cancelar ===========================
       jbtnCancelar.addActionListener(new java.awt.event.ActionListener()
       {
         public void actionPerformed(ActionEvent evt)
         {  //
            cancelarLancamento();          
        }
      });

      //..................... fim Cancelar ........................

      //====================================================

      bloquearCampos();
      //............................
      
         strConsultaSQL = "SELECT * from lancamentos order by clave";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_dataLanc.retrieveDataPCLTD(strConsultaSQL); //, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(LancamentosGui.this, "2 Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         //-----------------------------------------------

      //-----------------------------------------------
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         //===============================================
         //...............................................

         intPosicao = 0;
//JOptionPane.showMessageDialog(null,"Parada 1.1.16");
   //----------------------------------------------------
   UCalamGeral calamgeral = new UCalamGeral();
   ULancamentos lancamentos = new ULancamentos();
//JOptionPane.showMessageDialog(null,"Parada 1.1.16.1");   

   if(lancamentos.contarLinhasTabelaLancamentos() < 1) //conn
   {
     JOptionPane.showMessageDialog(null,"1. A tabela Lancamentos está vazia");
 //    return;
   }
/**/
   else
   {   
       
           LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intPosicao); 
           //----------------------------------------------
           //------------------------------------------------------
          DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
          String dataFormatada = dateFormat.format(ln.getDATALANCAM());  //2022-06-07  ##############################################################
          //jtxfDataDoLancamento.setText(dataFormatada);
         //------------------------------------------------------
           strDataJava = dataFormatada; //ln.getDATALANCAM().toString(); //
           jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));
           jtxfClave.setText(ln.getCLAVE().toString());   
           jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
           jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
           jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
           jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
           jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
           jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
           jtxfValor.setText(ln.getVALORPARTIDA().trim());
           jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
           jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
           jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
           jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );
           
    } 
         jtxfProcurar.setText("");
/**/
//JOptionPane.showMessageDialog(null,"Parada 1.1.17");
         //...............................................
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         //===============================================
      //............................
      
      this.setVisible(true);
    
  } //fim JBInit

  //====================================
  //void jbtnCarregar_actionPerformed(ActionEvent e)
  //{
  //   Runnable updater = new Runnable()
  //   {
  //     public void run()
  //     {
  //
  //       strConsultaSQL = "SELECT first(100) * from lancamentos order by clave";
  //       setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
  //       try
  //       {
  //         m_dataLanc.retrieveDataPCLTD(strConsultaSQL, conn);
  //       }
  //       catch(Exception ex)
  //       {
  //         JOptionPane.showMessageDialog(LancamentosGui.this, "Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
  //       }
  //       //-----------------------------------------------
  //       //-----------------------------------------------
  //       //setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
  //       //===============================================
  //       //...............................................
  //       intPosicao = 0;
  //       LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intPosicao); 
  //       //----------------------------------------------
  //       jtxfDataDoLancamento.setText(ln.getDATALANCAM().toString() );
  //       jtxfClave.setText(ln.getCLAVE().toString());   
  //       jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
  //       jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
  //       jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
  //       jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
  //       jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
  //       jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
  //       jtxfValor.setText(ln.getVALORPARTIDA().trim());
  //       jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
  //       jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
  //       jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
  //       jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );
  //       jtxfProcurar.setText("");
  //       //jtxfCodRed.setText(strCodRed.valueOf(p.getCodigoReduzido()));
  //       //jtxfTipoConta.setText(p.getTipoDeConta());                   
  //       //jtxfCodClassif.setText(p.getCodigoClassificacao());          
  //       //jtxfNomeConta.setText(p.getNomeDaConta());             
  //       //...............................................
  //       setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
  //       //===============================================
  //     }
  //   };
  //   SwingUtilities.invokeLater(updater);
  //====================================================
  //}  //Fim 



  //Overridden so we can exit when window is closed
  protected void processWindowEvent(WindowEvent e) 
  {
    super.processWindowEvent(e);
    if (e.getID() == WindowEvent.WINDOW_CLOSING) 
    {
      dispose();  //System.exit(0);
    }
  }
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


    ULancamentos lancamentos = new ULancamentos();
    UCalamGeral  calamgeral  = new UCalamGeral();
    long lngLinhas = 0;

//    if(m_dataLanc.estaVazio() == true)
//    {
//      lngLinhas = 0;
//    } 
//    else
//    {
//      lngLinhas = 1;
//    }
    NumberFormat nf = NumberFormat.getInstance(); //getCurrencyInstance(); //
    nf.setMinimumFractionDigits(2);   

    if(lngLinhas > 0)  
    {
      LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intPosicao); 
      //----------------------------------------------
//      strDataJava = ln.getDATALANCAM().toString();
        //------------------------------------------------------
          DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
          String dataFormatada = dateFormat.format(ln.getDATALANCAM());
          jtxfDataDoLancamento.setText(dataFormatada);
         //------------------------------------------------------
      //jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));

//         jtxfClave.setText(ln.getCLAVE().toString());   
//         jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
//         jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
//         jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
//         jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
//         jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
//         jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
//         jtxfValor.setText(ln.getVALORPARTIDA().trim());
//         jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
//         jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
//         jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
//         jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );
    }
    else
    {
         jtxfDataDoLancamento.setText("");
         jtxfClave.setText("");   
         jtxfCodRedDebito.setText("");
         jtxfCodRedCredito.setText("");
         jtxfPlanConDebito.setText("");
         jtxfPlanConCredito.setText("");
         jtxfNomeContaDebito.setText("");
         jtxfNomeContaCredito.setText("");
         jtxfValor.setText("");
         jtxfCodigoDoHistorico.setText("");
         jtxfTextoDoComplemento.setText("");
         jtxfTextoDoHistorico.setText("");
         jtxfNaoPrimeiraFormula.setText("");
    }
  }

  //===================================================
  public void refrescarTela()
  {

   //----------------------------------------------------
   ULancamentos lancamentos = new ULancamentos();
   if(lancamentos.contarLinhasTabelaLancamentos() < 1) //conn) < 1)
   {
     JOptionPane.showMessageDialog(null,"refrescarTela: 2. A tabela Lancamentos está vazia");
     //return;
   }
   //----------------------------------------------------
   else
   {
         strConsultaSQL = "SELECT * from lancamentos order by clave";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_dataLanc.retrieveDataPCLTD(strConsultaSQL); //, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(LancamentosGui.this, "3 Erro recuperando dados: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         //-----------------------------------------------
         LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intPosicao); 

         //----------------------------------------------
         UCalamGeral calamgeral = new UCalamGeral();
 //        strDataJava = ln.getDATALANCAM().toString();
         //jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));
         //------------------------------------------------------
          DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
          String dataFormatada = dateFormat.format(ln.getDATALANCAM());
          jtxfDataDoLancamento.setText(dataFormatada);
         //------------------------------------------------------

         //jtxfDataDoLancamento.setText(ln.getDATALANCAM().toString() );
//         jtxfClave.setText(ln.getCLAVE().toString());   
//         jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
//         jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
//         jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
//         jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
//         jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
//         jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
//         jtxfValor.setText(ln.getVALORPARTIDA().trim());
//         jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
//         jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
//         jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
//         jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );

         //jtxfProcurar.setText(""); //2022
         //...............................................
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
         //===============================================
     }
         //===============================================
         preencherCamposDaTabela(intPosicao);
         //===============================================
    

  } //Fim refrescarTela

  //.....................................
  public static void main(String argv[])
  {
    try
    {
      //UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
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
          LancamentosGui d = new LancamentosGui(f, "Lancamentos",
                                  "Versao JDialog", con, "31.12.2019", "31.12.2020");
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................

    //LancamentosGui frame = new LancamentosGui("31.12.1999", "31.12.2000");
    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //frame.setVisible(true);
  }
  //==================================================================
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 
       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if(aComponent.equals(jtxfDataDoLancamento))
         {
           return jtxfCodRedDebito;
         }
         else if (aComponent.equals(jtxfCodRedDebito)) 
         { 
           return jtxfCodRedCredito; 
         } 
         else if (aComponent.equals(jtxfCodRedCredito)) 
         { 
           return jtxfValor;  
         } 
         else if (aComponent.equals(jtxfValor))  
         {
           return jtxfCodigoDoHistorico; 
         } 
         else if (aComponent.equals(jtxfCodigoDoHistorico)) 
         { 
           return jtxfTextoDoComplemento; 
         } 
         else if (aComponent.equals(jtxfTextoDoComplemento)) 
         { 
           return LancamentosGui.this; 
         } 
         else if (aComponent.equals(jtxfProcurar)) 
         { 
           return LancamentosGui.this; 
         } 
         else if (aComponent.equals(jbtnExcluirPartidaMultipla)     ||
                  aComponent.equals(jbtnVoltar2)                    ||
                  aComponent.equals(jbtnBalancete)                  ||
                  aComponent.equals(jbtnNovoPeriodo)                ||
                  aComponent.equals(jbtnRazao)                      ||
                  aComponent.equals(jbtnPlanoDeContas)              ||
                  aComponent.equals(jbtnHistoricos)                 ||
                  aComponent.equals(jbtnMolde)                      ||
                  aComponent.equals(jbtnAlterarData)                ||
                  aComponent.equals(jbtnMostrarTabelaDeLancamentos) ||
                  aComponent.equals(jbtnExcluirPartidaMultipla)     )
         {
            return LancamentosGui.this;
         } 

         return jtxfDataDoLancamento; //jtxfCodRedDebito; //tf1;
     } 

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
// jtxfDataDoLancamento
// jtxfCodRedDebito
// jtxfCodRedCredito
// jtxfValor
// jtxfCodigoDoHistorico
// jtxfTextoDoComplemento
// jtxfProcurar
         if(aComponent.equals(jtxfDataDoLancamento))
         {
           return LancamentosGui.this; 
         }
         else if (aComponent.equals(jtxfCodRedDebito)) 
         { 
           return jtxfDataDoLancamento; 
         } 
         else if (aComponent.equals(jtxfCodRedCredito)) 
         { 
           return jtxfCodRedDebito;  
         } 
         else if (aComponent.equals(jtxfValor))  
         {
           return jtxfCodRedCredito; 
         } 
         else if (aComponent.equals(jtxfCodigoDoHistorico)) 
         { 
           return jtxfValor; 
         } 
         else if (aComponent.equals(jtxfTextoDoComplemento)) 
         { 
           return jtxfCodigoDoHistorico; 
         } 
         else if (aComponent.equals(jtxfProcurar)) 
         { 
           return LancamentosGui.this; 
         } 
         return jtxfTextoDoComplemento; //jtxfComplemento; //tf1; 
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
        return LancamentosGui.this; //LancamentoMultiploAuxiliarGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return jtxfTextoDoComplemento; //return jtxfComplemento; //table;
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
       return jtxfDataDoLancamento; //return jtxfCodRedDebito; //tf1; 
     }

   }


  //=================================================


// VK_END       jbtnFim             fim()
// VK_PAGE_UP   jbtnSeguinte        seguinte()
// VK_HOME      jbtnInicio          inicio()
// VK_PAGE_DOWN jbtnAnterior        anterior()
// VK_F4        jbtnVoltar          voltar()
// VK_F8        jbtnGravar          gravarLancamento()
// VK_F7        jbtnCancelar        cancelarLancamento()
// VK_F9        jbtnExcluir         excluirLancamento()
// VK_F6        jbtnAlterar         alterarLancamento()
// VK_F5        jbtnIncluir         incluirLancamento()
// VK_F3        jbtnAchar           Achar() 
// VK_F2        jbtnConsultarConta  consultarContas()


  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();

      //JOptionPane.showMessageDialog(null,"Algo foi digitado " );
      if(     keyCode == KeyEvent.VK_F5)  {incluirLancamento() ; }
      else if(keyCode == KeyEvent.VK_F2)  {consultarContas()   ; }
      else if(keyCode == KeyEvent.VK_F3)  {Achar()             ; }
      else if(keyCode == KeyEvent.VK_F4)  {voltar()            ; }
      else if(keyCode == KeyEvent.VK_F6)  {alterarLancamento() ; }
      else if(keyCode == KeyEvent.VK_F7)  {cancelarLancamento(); }   
      else if(keyCode == KeyEvent.VK_F8)  {gravarLancamento()  ; }
      else if(keyCode == KeyEvent.VK_F9)  {excluirLancamento() ; }
      else if(keyCode == KeyEvent.VK_F11) {focalizarDataDoLancamento()  ;}
      else if(keyCode == KeyEvent.VK_F12) {focalizarConsultarPelaClave();}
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
  //                        F11
  public void focalizarDataDoLancamento()
  {
    if(intStatus > 0)
    {
      jtxfDataDoLancamento.requestFocus();
    }
  }
  //-------------------------------------------------------------------
  //                        F12
  public void focalizarConsultarPelaClave()
  {
    if(intStatus > 0)
    {
      //JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
      return;
    }
    else
    {     
      jtxfProcurar.requestFocus();
    }
  }
  //-------------------------------------------------------------------
  public void fim()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

     //----------------------------------------------------
     ULancamentos lancamentos = new ULancamentos();
     if(lancamentos.contarLinhasTabelaLancamentos() < 1) //conn) < 1)
     {
       JOptionPane.showMessageDialog(null,"3. A tabela Lancamentos está vazia");
       return;
     }
     //----------------------------------------------------
     else      
     {
        //...............................................
        intPosicao = m_dataLanc.getRowCount() - 1; 
        LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intPosicao);
        
        //----------------------------------------------
         UCalamGeral calamgeral = new UCalamGeral();
         //------------------------------------------------------
          DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
          String dataFormatada = dateFormat.format(ln.getDATALANCAM());
          //------------------------------------------------------
         strDataJava = dataFormatada;//ln.getDATALANCAM().toString();
         jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));
         System.out.println("fim() " + ln.getDATALANCAM().toString());
         jtxfDataDoLancamento.setText(ln.getDATALANCAM().toString() );
         jtxfDataDoLancamento.setText(dataFormatada); // jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaAAAAMMDDseparadorHifen(jtxfDataDoLancamento.getText(), "-"));
         jtxfClave.setText(ln.getCLAVE().toString());   
         jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
         jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
         jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
         jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
         jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
         jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
         jtxfValor.setText(ln.getVALORPARTIDA().trim());
         jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
         jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
         jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
         jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );
        // jtxfProcurar.setText(""); //2022
        //...............................................
     }
  }
  //-------------------------------------------------------------------
  //-------------------------------------------------------------------
  public void fim2()
  {
        // if(intStatus > 0)
        // {
        //   JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
        //   return;
        // }

     //----------------------------------------------------
     ULancamentos lancamentos = new ULancamentos();
     if(lancamentos.contarLinhasTabelaLancamentos() < 1) //conn) < 1)
     {
       JOptionPane.showMessageDialog(null,"3. A tabela Lancamentos está vazia");
       return;
     }
     //----------------------------------------------------
     else      
     {
        //...............................................
        intPosicao = m_dataLanc.getRowCount() - 1; 
        LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intPosicao);
        
        //----------------------------------------------
         UCalamGeral calamgeral = new UCalamGeral();
         //------------------------------------------------------
          DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
          String dataFormatada = dateFormat.format(ln.getDATALANCAM());
          //------------------------------------------------------
         strDataJava = dataFormatada;//ln.getDATALANCAM().toString();
         jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));
         System.out.println("fim() " + ln.getDATALANCAM().toString());
         jtxfDataDoLancamento.setText(ln.getDATALANCAM().toString() );
         jtxfDataDoLancamento.setText(dataFormatada); // jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaAAAAMMDDseparadorHifen(jtxfDataDoLancamento.getText(), "-"));
         jtxfClave.setText(ln.getCLAVE().toString());   
         jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
         jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
         jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
         jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
         jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
         jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
         jtxfValor.setText(ln.getVALORPARTIDA().trim());
         jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
         jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
         jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
         jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );
        // jtxfProcurar.setText(""); //2022
        //...............................................
     }
  }
  //-------------------------------------------------------------------
  public void inicio()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

        intPosicao = 0;

     //----------------------------------------------------
     ULancamentos lancamentos = new ULancamentos();

     if(lancamentos.contarLinhasTabelaLancamentos() < 1) //conn) < 1)
     {
       JOptionPane.showMessageDialog(null,"4. A tabela Lancamentos está vazia");
       return;
     }
     //----------------------------------------------------
     else      
     {
          //...............................................
          LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intPosicao);
          //----------------------------------------------
          //DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
          UCalamGeral calamgeral = new UCalamGeral();
          System.out.println("inicio() " +  ln.getDATALANCAM().toString());    
           //------------------------------------------------------
           //------------------------------------------------------
          DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
          String dataFormatada = dateFormat.format(ln.getDATALANCAM());
          jtxfDataDoLancamento.setText(dataFormatada);
         //------------------------------------------------------
          //String dataFormatada = dateFormat.format(ln.getDATALANCAM());
           //------------------------------------------------------
          //strDataJava = ln.getDATALANCAM().toString(); strDataJava = calamgeral.converterDataJavaParaAAAAMMDDseparadorHifen(strDataJava, "-");
          //jtxfDataDoLancamento.setText(dataFormatada);     //calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));
          jtxfClave.setText(ln.getCLAVE().toString());   
          jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
          jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
          jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
          jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
          jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
          jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
          jtxfValor.setText(ln.getVALORPARTIDA().trim());
          jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
          jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
          jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
          jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );
          jtxfProcurar.setText("");
          //...............................................
     }  
  }
  //-------------------------------------------------------------------
  public void anterior()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

     //----------------------------------------------------
     ULancamentos lancamentos = new ULancamentos();
     if(lancamentos.contarLinhasTabelaLancamentos() < 1) //conn) < 1)
     {
       JOptionPane.showMessageDialog(null,"5. A tabela Lancamentos está vazia");
       return;
     }
     //----------------------------------------------------
     else      
     {
        //...............................................
        intPosicao = intPosicao - 1;
        if(intPosicao < 0) {intPosicao = 0;}
        LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intPosicao);
        //----------------------------------------------
         UCalamGeral calamgeral = new UCalamGeral();
         strDataJava = ln.getDATALANCAM().toString();
        System.out.println("anterior() " +  ln.getDATALANCAM().toString());
         jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));
          //------------------------------------------------------
          DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
          String dataFormatada = dateFormat.format(ln.getDATALANCAM());
          //------------------------------------------------------
         jtxfDataDoLancamento.setText(ln.getDATALANCAM().toString() ); 
         jtxfDataDoLancamento.setText(dataFormatada); //jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaAAAAMMDDseparadorHifen(jtxfDataDoLancamento.getText(), "-"));
         jtxfClave.setText(ln.getCLAVE().toString());   
         jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
         jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
         jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
         jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
         jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
         jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
         jtxfValor.setText(ln.getVALORPARTIDA().trim());
         jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
         jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
         jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
         jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );
         jtxfProcurar.setText("");
        //...............................................
     }
  }
  //-------------------------------------------------------------------
  public void seguinte()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }


     //----------------------------------------------------
     ULancamentos lancamentos = new ULancamentos();
     if(lancamentos.contarLinhasTabelaLancamentos() < 1) //conn) < 1)
     {
       JOptionPane.showMessageDialog(null,"6. A tabela Lancamentos está vazia");
       return;
     }
     //----------------------------------------------------
     else      
     {
         //...............................................
         intPosicao = intPosicao + 1;
         if(intPosicao >= m_dataLanc.getRowCount() ) {intPosicao = m_dataLanc.getRowCount() - 1;}
         LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intPosicao);
        //----------------------------------------------
         UCalamGeral calamgeral = new UCalamGeral();
 	 //------------------------------------------------------
          DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
          String dataFormatada = dateFormat.format(ln.getDATALANCAM());
          //------------------------------------------------------
         strDataJava = ln.getDATALANCAM().toString();
        System.out.println("seguinte() " +  ln.getDATALANCAM().toString());        
         jtxfDataDoLancamento.setText(dataFormatada); //jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaAAAAMMDDseparadorHifen(strDataJava.trim(), "-"));
         jtxfClave.setText(ln.getCLAVE().toString());   
         jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
         jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
         jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
         jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
         jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
         jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
         jtxfValor.setText(ln.getVALORPARTIDA().trim());
         jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
         jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
         jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
         jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );
       jtxfProcurar.setText("");
         //...............................................
    }
  }
  //-------------------------------------------------------------------
  public void excluirLancamento() //F9
  {
           // ------------ ver se h� opera��o em curso ----------------
           if(intStatus > 0)
           {
              JOptionPane.showMessageDialog(null,"Uma opera�ca esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
              return;
           }
           //----------------------------------------------
           if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
                  "Deseja mesmo excluir?",
                  null, //BOX_TITLE,
                  JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
           {
             bloquearCampos();
             return;
           }
           //JOptionPane.showMessageDialog(null,"Aqui ser� executada a rotina de exclus�o ", "Display",JOptionPane.PLAIN_MESSAGE);

           UCalamGeral  calamgeral  = new UCalamGeral();
           ULancamentos lancamentos = new ULancamentos();
           int intErro = 0;

           int intOperacaoLancMult = 3;

           setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

           //-------------- Ver se campos est�o vazios ------------------
           if(jtxfCodRedDebito.getText().trim().equals(""))
           {
             JOptionPane.showMessageDialog(null,"Os Campo C�digo Reduzidos D�bito n�o pode estar vazio", "Erro",JOptionPane.PLAIN_MESSAGE);
             setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
             String strNovoCodigo = "";
             intStatus = 0; //0=inativo, 1=incluir, 2=alterar
             bloquearCampos();
             return;              
           }
           if(jtxfCodRedCredito.getText().trim().equals(""))
           {
             JOptionPane.showMessageDialog(null,"Os Campo C�digo Reduzidos Credito n�o pode estar vazio", "Erro",JOptionPane.PLAIN_MESSAGE);
             setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
             String strNovoCodigo = "";
             intStatus = 0; //0=inativo, 1=incluir, 2=alterar
             bloquearCampos();
             return;              
           }
           if(jtxfNaoPrimeiraFormula.getText().trim().equals(""))
           {
             JOptionPane.showMessageDialog(null,"Os Campo N�o Primeira F�rmula n�o pode estar vazio", "Erro",JOptionPane.PLAIN_MESSAGE);
             setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
             String strNovoCodigo = "";
             intStatus = 0; //0=inativo, 1=incluir, 2=alterar
             bloquearCampos();
             return;              
           }
           //------------------------------------------------------------

           int intCodigoReduzidoDebito  = Integer.parseInt(jtxfCodRedDebito.getText().trim());           
           int intCodigoReduzidoCredito = Integer.parseInt(jtxfCodRedCredito.getText().trim());
           long lngNaoPrimeiraFormula = Long.parseLong(jtxfNaoPrimeiraFormula.getText().trim());


           if(intCodigoReduzidoDebito == intCodigoReduzidoCredito)
           {
             JOptionPane.showMessageDialog(null,"Os C�digos Reduzidos D�bito e Cr�dito n�o podem ser iguais", "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }

           if(intCodigoReduzidoDebito  < 1 ||
              intCodigoReduzidoCredito < 1 ||
              lngNaoPrimeiraFormula > 0)
           {           
             new LancamentosMultiplosGui(LancamentosGui.this,"Lancamentos", "Versao JDialog", 
                conn, 
                intOperacaoLancMult          , // 1=incluir, 2= alterar, 3 = excluir
                jtxfClave.getText().trim()   ,
                jtxfNaoPrimeiraFormula.getText().trim()       
             ); 
           }
           else
           {
             intErro = lancamentos.excluirUmRegistroDaTabelaLancamentos(conn, jtxfClave.getText().trim());
             if(intErro > 0)
             { 
               JOptionPane.showMessageDialog(null,"Clave: " + calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
               return;
             }
           }  

         strConsultaSQL = "SELECT * from lancamentos order by clave";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_dataLanc.retrieveDataPCLTD(strConsultaSQL); //, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(LancamentosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         if(conn == null){JOptionPane.showMessageDialog(LancamentosGui.this, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));

         //...........................................
         //===============================================
         preencherCamposDaTabela(intPosicao);
         //===============================================



          setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
          String strNovoCodigo = "";
          intStatus = 0; //0=inativo, 1=incluir, 2=alterar
          bloquearCampos();
  }
  //----------------- GRAVAR LANCAMENOTS --------------------------------------------------
  public void gravarLancamento()  //F8
  {
      String strDataAjeitada   = "";
      UParamVar    paramvar    = new UParamVar();
      ULancamentos lancamentos = new ULancamentos();
      String strValorDebito    = "";
      String strValorCredito   = "";


           // ------------ ver se h� opera��o em curso ----------------
           if(intStatus < 1)
           {
             JOptionPane.showMessageDialog(null,"Nenhuma operacao esta em curso. Execute antes Incluir ou Alterar", "Display",JOptionPane.PLAIN_MESSAGE);
             bloquearCampos();
             return;
           }
           //------------------------- ver se clave � n�mero Inteiro -------
           UCalamGeral calamgeral = new UCalamGeral();
           int intErro = 0;           
           intErro = calamgeral.conferirNumeroInteiro(jtxfClave.getText().trim());
           if(intErro > 0)
           { 
             JOptionPane.showMessageDialog(null,"Clave: " + calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
        //.............. Validar Formato Data .......
	//ValidadorData validata = new ValidadorData();

	String datasQLite = ValidadorData.formatarData(jtxfDataDoLancamento.getText().trim());
	if(datasQLite.equals("Formato inválido")){
		JOptionPane.showMessageDialog(null, "Data Formato Inválido");
		return;
	}
        else{
		//JOptionPane.showMessageDialog(null, "Data Formato Válido" + datasQLite);
        }
	//...........................................           
           
           //---------------------- ajeitar e verificar data ----------------
           ///strDataAjeitada = calamgeral.ajeitarData(jtxfDataDoLancamento.getText().trim());
           ///if(strDataAjeitada.equals("Erro - digite uma data"))
           ///{
           ///  jtxfDataDoLancamento.setText("");
           ///  JOptionPane.showMessageDialog(null,"Erro - digite uma data", "Erro",JOptionPane.PLAIN_MESSAGE);  
           ///  return;
           ///}
           //jtxfDataDoLancamento.setText(strDataAjeitada.trim());
           //.........................................................
           strDataAjeitada = datasQLite;
           //ValidadorData validata = new ValidadorData();
           // boolean valida = validata.validarData(strDataAjeitada.trim());
           // if(valida == false){
           //    JOptionPane.showMessageDialog(null,"Data Incálida " + strDataAjeitada.trim(), "Erro",JOptionPane.PLAIN_MESSAGE);
           //     return;
           //  }
            
           //.......................................................
           ///intErro = 0;   
           /// JOptionPane.showMessageDialog(null,"strDataAjeitada: " + strDataAjeitada.trim(), "Mostrar",JOptionPane.PLAIN_MESSAGE);
           ///intErro = calamgeral.conferirFormatoDeData(strDataAjeitada.trim()); 
           ///if(intErro > 0)
           ///{ 
           ///    JOptionPane.showMessageDialog(null,"Data Erro =  |" + strDataAjeitada.trim() + "|: " +  calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
             //JOptionPane.showMessageDialog(null,"Data<*>: " + calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
             ///return;
           //}
           //verificar se dentro do periodo cont�bil
           if(paramvar.bolVerificarSeDataEmPeriodo(conn, strDataAjeitada.trim()) == false)
           {
              JOptionPane.showMessageDialog(null,"<o> A Data digitada est� fora do Per�odo Cont�bil (Exerc�cio)", "Erro",JOptionPane.PLAIN_MESSAGE);
              return;
           }

           // --------------------- verificar se C�digo Reduzido D�bito � numero inteiro --------------
           if(jtxfCodRedDebito.getText().trim().equals("") )
           {
             JOptionPane.showMessageDialog(null,"C�digo Reduzido D�bito: n�o pode ficar em branco" , "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           intErro = 0;           
           intErro = calamgeral.conferirNumeroInteiro(jtxfCodRedDebito.getText().trim());
           if(intErro > 0)
           { 
             JOptionPane.showMessageDialog(null,"C�digo Reduzido D�bito: " + calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           //---------------------------- verificar se C�digo Reduzido Cr�dito � numero inteiro
           if(jtxfCodRedCredito.getText().trim().equals("") )
           {
             JOptionPane.showMessageDialog(null,"C�digo Reduzido Cr�dito: n�o pode ficar em branco" , "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           intErro = 0;           
           intErro = calamgeral.conferirNumeroInteiro(jtxfCodRedCredito.getText().trim());
           if(intErro > 0)
           { 
             JOptionPane.showMessageDialog(null,"C�digo Reduzido Cr�dito: " + calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           //----------------------Verificar se valor � um valor monet�rio -------------------------------
           if(jtxfValor.getText().trim().equals("") )
           {
             JOptionPane.showMessageDialog(null,"Valor: n�o pode ficar em branco" , "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           intErro = 0;           
           intErro = calamgeral.conferirValorMonetario(jtxfValor.getText().trim());
           if(intErro > 0)
           { 
             JOptionPane.showMessageDialog(null,jtxfValor.getText().trim() + " Valor: " + calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           String strValorMonetario = "";
           strValorMonetario = calamgeral.converterVirgulaParaPontoEmValorMonetario(jtxfValor.getText().trim()); //String strValorMonetario)
          
           // --------------------------- Verificar se o C�digo do Hist�rico � um numero inteiro ---------------------
           if(jtxfCodigoDoHistorico.getText().trim().equals("") )
           {
             JOptionPane.showMessageDialog(null,"Codigo do Historico: nao pode ficar em branco" , "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           intErro = 0;           
           intErro = calamgeral.conferirNumeroInteiro(jtxfCodigoDoHistorico.getText().trim());
           if(intErro > 0)
           { 
             JOptionPane.showMessageDialog(null,"Cdigo do Historico: " + calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }

           //========================= buscar os elementos faltantes ===============================
           jtxfNaoPrimeiraFormula.setText("0"); //2022
           //---------- Verificar se Codigo Reduzido Debito � igual ao Codigo Reduzido Credito -----
           int intCodigoReduzidoDebito  = Integer.parseInt(jtxfCodRedDebito.getText().trim());           
           int intCodigoReduzidoCredito = Integer.parseInt(jtxfCodRedCredito.getText().trim());
           if(intCodigoReduzidoDebito == intCodigoReduzidoCredito)
           {
             JOptionPane.showMessageDialog(null,"Os C�digos Reduzidos D�bito e Cr�dito n�o podem ser iguais", "Erro",JOptionPane.PLAIN_MESSAGE);
             return;
           }
           //------------------- codigo contabil debito ---------------------------------------
           String strErro = "";
           UPlanoContas planodecontas = new UPlanoContas(); 
           //int intCodigoReduzidoDebito = Integer.parseInt(jtxfCodRedDebito.getText().trim());
           if(intCodigoReduzidoDebito > 0)
           {
             strErro = planodecontas.obterCodigoContabil(conn, intCodigoReduzidoDebito);
             if(strErro.substring(0,1).equals("-"))
             {
               JOptionPane.showMessageDialog(null,"Erro na obten��o do C�digo Cont�bil D�bito" , "Erro",JOptionPane.PLAIN_MESSAGE);
               return;
             }
             else
             {
               jtxfPlanConDebito.setText(strErro.trim());
             }
           }
           else
           {
               jtxfPlanConDebito.setText("*");
               if(intStatus == 1)
               { 
                 jtxfNaoPrimeiraFormula.setText(jtxfClave.getText().trim());
               }
           } 
           //------------------- nome da conta debito ----------------------------------------
           if(intCodigoReduzidoDebito > 1)
           {
             strErro = planodecontas.obterNomeDaConta(conn, intCodigoReduzidoDebito);
             if(strErro.substring(0,1).equals("-"))
             {
               JOptionPane.showMessageDialog(null,"Erro na obten��o do Nome da Conta D�bito" , "Erro",JOptionPane.PLAIN_MESSAGE);
               return;
             }
             else
             {
               jtxfNomeContaDebito.setText(strErro.trim());
             }
             //jtxfNomeContaDebito.setText(planodecontas.obterNomeDaConta(conn, intCodigoReduzidoDebito));
           }
           else
           {
              jtxfNomeContaDebito.setText("*");
           }
           //--------------------codigo contabil credito -------------------------------------
           //int intCodigoReduzidoCredito = Integer.parseInt(jtxfCodRedCredito.getText().trim());
           if(intCodigoReduzidoCredito > 0)
           {
             strErro = planodecontas.obterCodigoContabil(conn, intCodigoReduzidoCredito);
             if(strErro.substring(0,1).equals("-"))
             {
               JOptionPane.showMessageDialog(null,"Erro na obten��o do C�digo Cont�bil Cr�dito" , "Erro",JOptionPane.PLAIN_MESSAGE);
               return;
             }
             else
             {
               jtxfPlanConCredito.setText(strErro.trim());
             }
           }
           else
           {           
              jtxfPlanConCredito.setText("*");
              if(intStatus == 1)
              { 
                jtxfNaoPrimeiraFormula.setText(jtxfClave.getText().trim());
              }
           }
           //--------------------- nome da conta credito -------------------------------------
           if(intCodigoReduzidoCredito > 1)
           {
             strErro = planodecontas.obterNomeDaConta(conn, intCodigoReduzidoCredito);
             if(strErro.substring(0,1).equals("-"))
             {
               JOptionPane.showMessageDialog(null,"Erro na obten��o do Nome da Conta Cr�bito" , "Erro",JOptionPane.PLAIN_MESSAGE);
               return;
             }
             else
             {
               jtxfNomeContaCredito.setText(strErro.trim());
             }
             //jtxfNomeContaCredito.setText(planodecontas.obterNomeDaConta(conn, intCodigoReduzidoCredito));
           }
           else
           {
              jtxfNomeContaCredito.setText("*");
           }
          //----------------------- valor debito -------------------------------------------
          strValorDebito = strValorMonetario;                     
          if(intCodigoReduzidoDebito < 1)
          {
             strValorDebito = "0";
          }
          //------------------------ valor credito -------------------------------------------            
          strValorCredito = strValorMonetario;
          if(intCodigoReduzidoCredito < 1)
          {
             strValorCredito = "0";
          }
          //------------------------- texto do Codigo do Historico ---------------------------
          UHistoricos historicos = new UHistoricos();
          int intCodigoHistorico = Integer.parseInt(jtxfCodigoDoHistorico.getText().trim());
          if(intCodigoHistorico > 0)
          {
             strErro = historicos.obterTextoDoHistorico(conn, intCodigoHistorico);
             if(strErro.substring(0,1).equals("-"))
             {
               JOptionPane.showMessageDialog(null,"Erro na obten��o do Texto do Historico" , "Erro",JOptionPane.PLAIN_MESSAGE);
               return;
             }
             else
             {
               jtxfTextoDoHistorico.setText(strErro.trim());
             }
          }
          else          
          {
            jtxfTextoDoHistorico.setText("-");
          }
          //----------------------------------------------------------------------------------- 

           //==================== verificar se a Partida M�ltipla ======================
           int intOperacaoLancMult = 0;
           intOperacaoLancMult = intStatus;
           long lngNaoPrimeiraFormula = Long.parseLong(jtxfNaoPrimeiraFormula.getText().trim());
System.out.println("intCodigoReduzidoDebito = " + intCodigoReduzidoDebito + " intCodigoReduzidoCredito + " + intCodigoReduzidoCredito + " lngNaoPrimeiraFormula = " + lngNaoPrimeiraFormula);
           if(intCodigoReduzidoDebito  > 0 &&
              intCodigoReduzidoCredito > 0 &&
              lngNaoPrimeiraFormula > 0)
           { //gravar
               JOptionPane.showMessageDialog(null,"Voce nao pode transformar um Lancamento Multiplo\nem Lanaamento Simples" , "Erro",JOptionPane.PLAIN_MESSAGE);
               return;
           }

           if(intCodigoReduzidoDebito  < 1 ||
              intCodigoReduzidoCredito < 1 ||
              lngNaoPrimeiraFormula > 0)
           {

          try {
              //JOptionPane.showMessageDialog(null,"Lancamento Multiplo" , "Teste",JOptionPane.PLAIN_MESSAGE);
              
              
              new LancamentosMultiplosGui(LancamentosGui.this,"Lancamentos", "Versao JDialog"  , conn,
                      intOperacaoLancMult                     ,  // 1=incluir, 2= alterar, 3 = excluir
                      jtxfClave.getText().trim()              ,
                      strDataAjeitada                         , //String strDataLamcam        ,
                      jtxfCodRedDebito.getText().trim()       , //String strDebitoReduzido    ,
                      jtxfPlanConDebito.getText().trim()      ,
                      jtxfCodRedCredito.getText().trim()      , //String strCreditoReduzido   ,
                      jtxfPlanConCredito.getText().trim()     ,
                      strValorDebito                          , //strValorMonetario.trim()
                      strValorCredito                         , //strValorMonetario.trim()
                      jtxfCodigoDoHistorico.getText().trim()  , //String strCodigoHistorico   ,
                      jtxfTextoDoComplemento.getText().trim() ,  //String strComplemento       ,
                      jtxfNaoPrimeiraFormula.getText().trim() ,
                      jtxfNomeContaDebito.getText().trim()    ,
                      jtxfNomeContaCredito.getText().trim()   ,
                      jtxfTextoDoHistorico.getText().trim()   ,
                      jtxfValor.getText().trim()              ,    //String strValorPartida
                      strInicioDoPeriodoContabil              ,
                      strFimDoPeriodoContabil
              )  ;
              // LancamentosMultiplosGui d = new LancamentosMultiplosGui(f, "Lancamentos Multiplos", "Versao JDialog", con, 1, "31.12.1999", "31.12.2000");
              //JOptionPane.showMessageDialog(null,"Voltou de LancamentosMultiplosGui", "Display",JOptionPane.PLAIN_MESSAGE);
              //refrescarTela();
          } catch (SQLException ex) {
              Logger.getLogger(LancamentosGui.class.getName()).log(Level.SEVERE, null, ex);
          }

           }
           else
           {
               
             //.....................................................
			System.out.println(jtxfClave.getText().trim() + "\n" +               
                     strDataAjeitada  + "\n" +      
                     jtxfCodRedDebito.getText().trim() + "\n" +       
                     jtxfPlanConDebito.getText().trim() + "\n" +    
                     jtxfCodRedCredito.getText().trim() + "\n" +               
                     jtxfPlanConCredito.getText().trim() + "\n" + 
                     strValorCredito + "\n" + 
                     strValorDebito + "\n" +
                     jtxfCodigoDoHistorico.getText().trim() + "\n" +   
                     jtxfTextoDoComplemento.getText().trim() + "\n" +  
                     jtxfNaoPrimeiraFormula.getText().trim() + "\n" +  
                     jtxfNomeContaDebito.getText().trim() + "\n" +      
                     jtxfNomeContaCredito.getText().trim() + "\n" +     
                     jtxfTextoDoHistorico.getText().trim() + "\n" +    
                     jtxfValor.getText().trim() + "\n" +                  
                     strInicioDoPeriodoContabil + "\n" +    
                     strFimDoPeriodoContabil);
		//..........................................................  
             //==================== Incluir ou Alterar Partida Simples ===================
             switch(intStatus)
             {
               case 1: // Incluir
                    intErro = lancamentos.incluirRegistroLancamentos(conn,
                     jtxfClave.getText().trim()              ,
                     strDataAjeitada                         , //String strDataLamcam        ,
                     jtxfCodRedDebito.getText().trim()       , //String strDebitoReduzido    ,
                     jtxfPlanConDebito.getText().trim()      ,       
                     jtxfCodRedCredito.getText().trim()      , //String strCreditoReduzido   ,                     
                     jtxfPlanConCredito.getText().trim()     ,
                     strValorDebito                          , //strValorMonetario.trim()
                     strValorCredito                         , //strValorMonetario.trim()
                     jtxfCodigoDoHistorico.getText().trim()  , //String strCodigoHistorico   ,
                     jtxfTextoDoComplemento.getText().trim() ,  //String strComplemento       ,
                     jtxfNaoPrimeiraFormula.getText().trim() ,
                     jtxfNomeContaDebito.getText().trim()    ,
                     jtxfNomeContaCredito.getText().trim()   ,
                     jtxfTextoDoHistorico.getText().trim()   ,
                     jtxfValor.getText().trim()              ,    //String strValorPartida      
                     strInicioDoPeriodoContabil              ,
                     strFimDoPeriodoContabil  
                  );  
                 if(intErro > 0)
                 { 
                   JOptionPane.showMessageDialog(null,"Codigo do Historico: " + calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
                   return;
                  }
                  //===============================================
                  preencherCamposDaTabela(intPosicao);
                  //===============================================
                  fim2();
              
                  break;
               case 2: //Alterar
JOptionPane.showMessageDialog(null,"1 Parada UM " + strDataAjeitada, "Teste",JOptionPane.PLAIN_MESSAGE);                   
                 intErro = lancamentos.alterarUmRegistroEmLancamentos(conn,
                     jtxfClave.getText().trim()              ,
                     strDataAjeitada                         , //String strDataLamcam        ,
                     jtxfCodRedDebito.getText().trim()       , //String strDebitoReduzido    ,
                     jtxfPlanConDebito.getText().trim()      ,       
                     jtxfCodRedCredito.getText().trim()      , //String strCreditoReduzido   ,                     
                     jtxfPlanConCredito.getText().trim()     ,
                     strValorDebito                          , //strValorMonetario.trim()
                     strValorCredito                         , //strValorMonetario.trim()
                     jtxfCodigoDoHistorico.getText().trim()  , //String strCodigoHistorico   ,
                     jtxfTextoDoComplemento.getText().trim() ,  //String strComplemento       ,
                     jtxfNaoPrimeiraFormula.getText().trim() ,
                     jtxfNomeContaDebito.getText().trim()    ,
                     jtxfNomeContaCredito.getText().trim()   ,
                     jtxfTextoDoHistorico.getText().trim()   ,
                     jtxfValor.getText().trim()              ,    //String strValorPartida      
                     strInicioDoPeriodoContabil              ,
                     strFimDoPeriodoContabil  
                  );  
                 if(intErro > 0)
                 { 
                   JOptionPane.showMessageDialog(null,"C�digo do Hist�rico: " + calamgeral.textoDeErro(intErro), "Erro",JOptionPane.PLAIN_MESSAGE);
                   return;
                 }
                 break;
             }
           } //Fim switch
           jpnlStatus.setBackground(Color.cyan);
           jlblStatus.setBackground(Color.cyan);
           jlblStatus.setText("Inativo");

         //================================================== 
         m_dataLanc.getPosicaoAt(intPosicao);
         int index = intPosicao; 
         //...........................................
         strConsultaSQL = "SELECT * from lancamentos order by clave";
         setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
         try
         {
           m_dataLanc.retrieveDataPCLTD(strConsultaSQL); //, conn);
         }
         catch(Exception ex)
         {
           JOptionPane.showMessageDialog(LancamentosGui.this, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
         }
         //if(conn == null){JOptionPane.showMessageDialog(LancamentosGui.this, "*** conn = null ***" , "Error", JOptionPane.ERROR_MESSAGE); return;} 
         setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));

         //...........................................
         //===============================================
 //        preencherCamposDaTabela(intPosicao); ///2022
         //===============================================

           setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
           String strNovoCodigo = "";
           intStatus = 0; //0=inativo, 1=incluir, 2=alterar
           bloquearCampos();  

  }
  //-------------------------------------------------------------------
  public void cancelarLancamento() //F7
  {
   //----------------------------------------------------
   ULancamentos lancamentos = new ULancamentos();
   if(lancamentos.contarLinhasTabelaLancamentos() < 1) //conn) < 1)
   {
     JOptionPane.showMessageDialog(null,"7. A tabela Lancamentos está vazia");
     //return;
   }
   //----------------------------------------------------
   else
   {
           // ------------ ver se ha operacao em curso ----------------
           if(intStatus < 1)
           {
             //refrescarTela();
             bloquearCampos();
             return;
           }
           //----------------------------------------------
           
           intPosicao = intPosicaoAnt;
           int    intCodigoHistorico = 0;
           String strCodigoHistorico = "";
           String strTextoHistorico  = "";

          try
          {
                // refrescarTela();  //2022

             jpnlStatus.setBackground(Color.cyan);
             jlblStatus.setBackground(Color.cyan);
             jlblStatus.setText("Inativo");
          }
          catch(Exception ex)
          {
            JOptionPane.showMessageDialog(null, "Error retrieving data: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
          }
          //.................................................
    }
          setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
          String strNovoCodigo = "";
          intStatus = 0; //0=inativo, 1=incluir, 2=alterar
          bloquearCampos();
            //..............................................
             //refrescarTela(); //
             jpnlStatus.setBackground(Color.cyan);
             jlblStatus.setBackground(Color.cyan);
             jlblStatus.setText("Inativo");
    //..............................................

  }
  //-------------------------------------------------------------------pos
  public void alterarLancamento()
  {
             // ------------ ver se h� opera��o em curso ----------------
             if(intStatus > 0)
             {
                JOptionPane.showMessageDialog(null,"Uma opera�cao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
                return;
             }
             jpnlStatus.setBackground(new Color(255,255,0)); //Color.cyan);
             jlblStatus.setBackground(new Color(255,255,0)); //Color.green);
             jlblStatus.setText("Alterando");
             String strNovoCodigo = "";
             intStatus = 2; //0=inativo, 1=incluir, 2=alterar
             desBloquearCampos();
  }
  //-------------------------------------------------------------------
  public void voltar()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
        dispose();  //System.exit(0);
  }
  //-------------------------------------------------------------------
  public void Achar()
  {
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }

         Enumeration enumer = m_dataLanc.getElementos(); 

         int    intClave    =  0; 
         String strclave    = "";
         //String strTipoConta = "";   
         //String strNomeConta = "";

         //...............................................
         ///int    intClave  = 0;
         strclave = jtxfProcurar.getText();
         strclave = strclave.trim();
         jtxfProcurar.setText(strclave);

         UCalamGeral calamGeral = new UCalamGeral();

         if(calamGeral.verSeStringSoTemNumeros(strclave)== true)
         {
System.out.println("String so tem numeros " + strclave);
         }
         else
         {
            JOptionPane.showMessageDialog(LancamentosGui.this, "A - 107 O Codigo tem que ser um numero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
            return;
         }
         intClave = Integer.parseInt(strclave);
         if(intClave <= 0)
         {
           JOptionPane.showMessageDialog(LancamentosGui.this, "B - 107 O Codigo tem que ser um numero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
           return;
         }
         //----------------------------------------------
         int intIteracoes = 0; boolean bolHouveBreak = false;
         while(enumer.hasMoreElements())
         {
           enumer.nextElement();
           LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intIteracoes); 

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
           JOptionPane.showMessageDialog(LancamentosGui.this, "Codigo nao encontrado" , "Mensagem", JOptionPane.ERROR_MESSAGE);
           jtxfProcurar.setText(""); 
           return;
         } 
         //..............................................

         intPosicao = intIteracoes; 
         //PlanContData p = (PlanContData)m_dataPC.getPosicaoAt(intIteracoes); //m_vector.get(intPosicao);
         LancamentosData ln = (LancamentosData)m_dataLanc.getPosicaoAt(intIteracoes);  
         //----------------------------------------------
         UCalamGeral calamgeral = new UCalamGeral();
//         strDataJava = ln.getDATALANCAM().toString();
         jtxfDataDoLancamento.setText(calamgeral.converterDataJavaParaDDMMAAAA(strDataJava.trim(), "."));

         //jtxfDataDoLancamento.setText(ln.getDATALANCAM().toString() );
//         jtxfClave.setText(ln.getCLAVE().toString());   
//         jtxfCodRedDebito.setText(ln.getDEBITOREDUZIDO().toString());
//         jtxfCodRedCredito.setText(ln.getCREDITOREDUZIDO().toString() );
//         jtxfPlanConDebito.setText(ln.getDEBITOLONGO());
//         jtxfPlanConCredito.setText(ln.getCREDITOLONGO());
//         jtxfNomeContaDebito.setText(ln.getNOMECONTADEBITO());
//         jtxfNomeContaCredito.setText(ln.getNOMECONTACREDITO());
//         jtxfValor.setText(ln.getVALORPARTIDA().trim());
//         jtxfCodigoDoHistorico.setText(ln.getCODIGOHISTORICO().toString() );
//         jtxfTextoDoComplemento.setText(ln.getCOMPLEMENTO().toString() );
//         jtxfTextoDoHistorico.setText(ln.getTEXTOCODIGOHISTORIO() );
//         jtxfNaoPrimeiraFormula.setText(ln.getNAOPRIMEIRAFORMULA().toString() );
         jtxfProcurar.setText("");
         //...............................................


  }
  //-------------------------------------------------------------------
  public void consultarContas() //F2
  {
         //----------------------------------------------
         if(intStatus > 0)
         {
           JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
           return;
         }
         //----------------------------------------------
         //        new ConsultarContasGui(); 
     new ConsultarContasGui(LancamentosGui.this, "Consultar Contas",
                                  "Versao JDialog", conn);

  }
  //-------------------------------------------------------------------
  public void incluirLancamento() //F5
  {
     ULancamentos lancamentos = new ULancamentos();
     lngClaveMaisAlta = 0;     
     

             // ------------ ver se h� opera��o em curso ----------------
             if(intStatus > 0)
             {
                JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
                return;
             }
             //------------- retrieve
             intPosicaoAnt = intPosicao;

             setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

             try
             {
                 jpnlStatus.setBackground(Color.green); //cyan); //.setOpaque(true); 
                 jlblStatus.setBackground(Color.green);
                 jlblStatus.setText("Incluindo");

             }
             catch(Exception ex)
             {
               JOptionPane.showMessageDialog(null, "Error cancelling: \n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
               bloquearCampos();
             }

             setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
             String strNovoCodigo = "";

           intStatus = 1; //0=inativo, 1=incluir, 2=alterar
           desBloquearCampos();   
           //------------------- nova clave ------
           lngClaveMaisAlta = lancamentos.obterClaveMaximaDaTabelaLancamentos(); //conn);
           jtxfClave.setText(Long.toString(lngClaveMaisAlta + 1)); 
           //-------------------------------------


  }



  //====================== Alt + Tecla ==============

//. T  jbtnMostrarTabelaDeLancamentos 
//. V  jbtnVoltar2                    
//. B  jbtnBalancete                  
//. N  jbtnNovoPeriodo                 
//. R  jbtnRazao
//. C  jbtnPlanoDeContas
//. H  jbtnHistoricos
//. M  jbtnMolde
//. A  jbtnAlterarData
//. X  jbtnExcluirPartidaMultipla


  public class MostrarTabelaDeLancamentos extends AbstractAction  //ok L
  {
    public MostrarTabelaDeLancamentos() 
    {
      putValue(NAME, "Mostrar Tabela de Lancamentos");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_T));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+T");
      //new ConsultarLancamentosGui(conn);
      new ConsultarLancamentosGui(LancamentosGui.this, "Consultar Lancamentos",
                                  "Versao JDialog", conn);
    }
  }
  //------------------------------------------------
  // V  jbtnVoltar2
  public class Voltar2 extends AbstractAction            // ok V
  {
    public Voltar2() 
    {
      putValue(NAME, "Voltar");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_V));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+V");
      dispose();  //System.exit(0);
    }
  }

  //-------------------------------------------------
  // B  jbtnBalancete
  public class Balancete extends AbstractAction 
  {
    public Balancete() 
    {
      putValue(NAME, "Balancete");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_B));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+B");
      //procurarClave();
      new RelatorioBalanceteGui(LancamentosGui.this, "Relatorio Balancete", "Versao JDialog", conn); 
    }
  }
  //-------------------------------------------
  // N  jbtnNovoPeriodo
  public class NovoPeriodo extends AbstractAction 
  {
    public NovoPeriodo() 
    {
      putValue(NAME, "Novo Per�odo");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_N));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+N");

      new GerarDadosBasicosGui(LancamentosGui.this, "Gerar Dados B�sicos", "Versao JDialog", conn,strInicioDoPeriodoContabil, strFimDoPeriodoContabil); 
    }
  }
  //-------------------------------------------
  // R  jbtnRazao
  public class Razao extends AbstractAction 
  {
    public Razao() 
    {
      putValue(NAME, "Razao");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_R));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+R");
      //procurarClave();
      new RelatorioRazaoGui(LancamentosGui.this, "Relatorio Razao","Versao JDialog", conn);
   }
  }
  //-------------------------------------------
  // C  jbtnPlanoDeContas
  public class PlanoDeContas extends AbstractAction 
  {
    public PlanoDeContas() 
    {
      putValue(NAME, "Plano de Contas");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_C));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+C");
      //procurarClave();
      new MostrarPlanoDeContasGui(LancamentosGui.this, "Mostrar Plano de Contas", "Versao JDialog", conn);      
    }
  }
  //-------------------------------------------
  // H  jbtnHistoricos
  public class Historicos extends AbstractAction 
  {
    public Historicos() 
    {
      putValue(NAME, "Hist�ricos");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_H));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+H");
      //procurarClave();
      new MostrarHistoricosGui(LancamentosGui.this, "Mostrar Historicos", "Versao JDialog", conn);      
    }
  }
  //-------------------------------------------
  // M  jbtnMolde
  public class Molde extends AbstractAction 
  {
    int intOperacaoLancMult = 4; // 1=incluir, 2= alterar, 3 = excluir 4 = modo Molde

    public Molde() 
    {
      putValue(NAME, "Molde");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_M));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      if(jtxfNaoPrimeiraFormula.getText().trim().equals(""))
      { 
        JOptionPane.showMessageDialog(null, "O campo Nao Primeira Formula esa vazio");
        return;
      }
      lngCNPF = Integer.parseInt(jtxfNaoPrimeiraFormula.getText().trim());
      if(lngCNPF < 1)
      {
        JOptionPane.showMessageDialog(null,"Apenas Lan�amento Multiplo pode servir de Molde ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      new LancamentosMultiplosGui(LancamentosGui.this,"Lancamentos", "Versao JDialog"  , conn,    //Molde
                intOperacaoLancMult                    , //int    intOperacao, // 1=incluir, 2= alterar, 3 = excluir , 4 = modo Molde
                jtxfClave.getText().trim()             , //String strClave             ,
                jtxfNaoPrimeiraFormula.getText().trim(), //String strNaoPrimeira,
                strInicioDoPeriodoContabil             , //strIncioDoPeriodo,
                strFimDoPeriodoContabil             );   //String strFimDoPeriodo
        refrescarTela();
    }
  }
  //-------------------------------------------
  // A  jbtnAlterarData Alt+A
  public class AlterarData extends AbstractAction 
  {
    public AlterarData() 
    {
      putValue(NAME, "AlterarData");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_A));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      if(jtxfNaoPrimeiraFormula.getText().trim().equals(""))
      { 
        JOptionPane.showMessageDialog(null, "O campo Nao Primeira F�rmula esta vazio");
        return;
      }
      lngCNPF = Integer.parseInt(jtxfNaoPrimeiraFormula.getText().trim());
      if(lngCNPF < 1)
      {
        JOptionPane.showMessageDialog(null,"Apenas Lancamento Multiplo pode aqui ter a Data alterada ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }

      new  MudarDataLancamentoMultiploGui(
                 LancamentosGui.this, 
                 "Mudar Data de Lancamento Multiplo", 
                 "Versao JDialog", 
                 conn,
                 jtxfDataDoLancamento.getText().trim(), 
                 lngCNPF,
                 strInicioDoPeriodoContabil,
                 strFimDoPeriodoContabil
                 //String strVelhaData, 
                 //long lngCNPF, 
                 //String strPeriodoContabilInicio, 
                 //String strPeriodoContabilFim) 
           ); 
         //================================================== 
         refrescarTela();
    }
  }
  //-------------------------------------------
  // X  jbtnExcluirPartidaMultipla
  public class ExcluirPartidaMultipla extends AbstractAction 
  {
    public ExcluirPartidaMultipla() 
    {
      putValue(NAME, "Excluir");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_X));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma operacao esta em curso. Termine-a antes ou cancele a operacao ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }

      if(jtxfNaoPrimeiraFormula.getText().trim().equals(""))
      { 
        JOptionPane.showMessageDialog(null, "O campo Nao Primeira F�rmula esta vazio");
        return;
      }
      lngCNPF = Integer.parseInt(jtxfNaoPrimeiraFormula.getText().trim());

      if(lngCNPF < 1)
      {
        JOptionPane.showMessageDialog(null,"Apenas Lancamento Multiplo pode aqui ser excluido ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      new ExcluirLancamentoMultiploGui(LancamentosGui.this, "ExcluirLancamentoMultiplo", "Versao JDialog", conn, lngCNPF);      
      //JOptionPane.showMessageDialog(null,"Voltou de LancamentosMultiplosGui", "Display",JOptionPane.PLAIN_MESSAGE);
      refrescarTela();

    }
  }
  //-------------------------------------------
// jtxfDataDoLancamento
// jtxfCodRedDebito
// jtxfCodRedCredito
// jtxfValor
// jtxfCodigoDoHistorico
// jtxfTextoDoComplemento
// jtxfProcurar

  //---------------------------------------------------
  public void bloquearCampos()
  {
    jtxfDataDoLancamento.setEditable(false);
    jtxfDataDoLancamento.setBackground(Color.cyan);

    jtxfCodRedDebito.setEditable(false);
    jtxfCodRedDebito.setBackground(Color.cyan);

    jtxfCodRedCredito.setEditable(false);
    jtxfCodRedCredito.setBackground(Color.cyan);

    jtxfValor.setEditable(false);
    jtxfValor.setBackground(Color.cyan);

    jtxfCodigoDoHistorico.setEditable(false);
    jtxfCodigoDoHistorico.setBackground(Color.cyan);

    jtxfTextoDoComplemento.setEditable(false);
    jtxfTextoDoComplemento.setBackground(Color.cyan);
  }
  
  public void desBloquearCampos()
  {
       if(jtxfNaoPrimeiraFormula.getText().trim().equals(null))
       {
         jtxfNaoPrimeiraFormula.setText("0");
       }
       if(jtxfNaoPrimeiraFormula.getText().trim().equals(""))
       {
         jtxfNaoPrimeiraFormula.setText("0");
       }

       long lngNaoPrimeiraFormula = Long.parseLong(jtxfNaoPrimeiraFormula.getText().trim());
       if(lngNaoPrimeiraFormula == 0 || intStatus == 1)
       {
         jtxfDataDoLancamento.setEditable(true);
         jtxfDataDoLancamento.setBackground(Color.white);
         jtxfDataDoLancamento.requestFocus();
       }

       jtxfCodRedDebito.setEditable(true);
       jtxfCodRedDebito.setBackground(Color.white);

       jtxfCodRedCredito.setEditable(true);
       jtxfCodRedCredito.setBackground(Color.white);

       jtxfValor.setEditable(true);
       jtxfValor.setBackground(Color.white);

       jtxfCodigoDoHistorico.setEditable(true);
       jtxfCodigoDoHistorico.setBackground(Color.white);

       jtxfTextoDoComplemento.setEditable(true);
       jtxfTextoDoComplemento.setBackground(Color.white);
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
              System.out.println("LancGUI 1. UParamVar conn igual null");
            }
            else
            {
              System.out.println("LancGUI 2. UParamVar conn NOT igual null");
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
         //System.out.println("LancGUI 3. UParamVar 2 conn diferente de null");
       }  //fim if..else
       //......................................................
     }  //Fim Try
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("LancGUI (4) SQL Exception... 6. Erro dos Bravos -- UParamVar");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

  } //Fim ativarConexaoFirebird
  //==================================================================


}



//