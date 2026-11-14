package javacalamusteste;

// CLASSE JavaCalamusTeste   //04-02-2005 (Calamus3 em 28-01-2006)
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.io.*;
//..............................
import java.util.*;
import java.text.*;
import java.util.Date;

import javax.swing.event.*;
import javax.swing.table.*;
//..............................


/**
 public class JavaCalamusTeste extends JFrameF
   public      JavaCalamusTeste()
   public void mostra() throws Exception
     jbtnSair.addActionListener(new ActionListener()
     jbtnPlanoDeContas.addActionListener(new ActionListener() 
     jbtnHistoricos.addActionListener(new java.awt.event.ActionListener() 
     jbtnLancamentos.addActionListener(new ActionListener() 
     jbtnRelatorios.addActionListener(new ActionListener() 
     jbtnExportacao.addActionListener(new ActionListener() 
     jbtnImportacao.addActionListener(new ActionListener() 
     jbtnParametros.addActionListener(new ActionListener() 
     jbtnConsultarGeral.addActionListener(new ActionListener() 
     jbtnConsultarContas.addActionListener(new ActionListener() 
     jbtnFerramentas.addActionListener(new ActionListener() 
     this.addWindowListener(new WindowAdapter()
   private       void aoFechar(WindowEvent e) 
   public static void main(String args[]) 
   private       void acessarBD()
                 void leArquivoIni() throws IOException  

*/

public class JavaCalamusTeste extends JFrame 
{

  // Insira aqui os dados da Cria��o dos Objetos
  JPanel jPanel2 = new javax.swing.JPanel();
  JPanel jPanel1 = new javax.swing.JPanel();
  JPanel jPanel3 = new javax.swing.JPanel();
  JPanel jPanel4 = new javax.swing.JPanel();
  JPanel jPanel6 = new javax.swing.JPanel();


  JButton jbtnPlanoDeContas   = new javax.swing.JButton();
  JButton jbtnHistoricos      = new javax.swing.JButton();
  JButton jbtnLancamentos     = new javax.swing.JButton();
  JButton jbtnRelatorios      = new javax.swing.JButton();
  JButton jbtnExportacao      = new javax.swing.JButton();
  JButton jbtnImportacao      = new javax.swing.JButton();
  JButton jbtnParametros      = new javax.swing.JButton();
  JButton jbtnConsultarGeral  = new javax.swing.JButton();
  JButton jbtnConsultarContas = new javax.swing.JButton();
  JButton jbtnFerramentas     = new javax.swing.JButton();
  JButton jbtnSair            = new javax.swing.JButton();

  JLabel  lblPrograma         = new javax.swing.JLabel();
  JLabel  lblAutor            = new javax.swing.JLabel();
  JLabel  lblVersao           = new javax.swing.JLabel();

  JLabel lblEmpresa          = new javax.swing.JLabel();
  JLabel lblNomeEmpresa      = new javax.swing.JLabel();
  JLabel lblInicioPeriodo    = new javax.swing.JLabel();
  JLabel lblDataInicio       = new javax.swing.JLabel();
  JLabel lblFimPeriodo       = new javax.swing.JLabel();
  JLabel lblDataFim          = new javax.swing.JLabel();
  JLabel lblMascara          = new javax.swing.JLabel();
  JLabel lblFormatoDaMascara = new javax.swing.JLabel();

  JLabel lblMultiplataforma  = new javax.swing.JLabel();

  private Icon icon = new ImageIcon("jbird1.gif", "My first icon");    
  private JLabel lblIcon = new JLabel(icon);
  int intStatus = 0;

  int intX, intY, interBotoes = 5;
  int intBotLargura = 152;
  int intBotAltura  = 30;
  String nomeArq = "JavaCalamus.ini";
  String linha = "";
  String nomeServidor = "";

  String strNomeEmpresa;
  String strPeriodoContabilInicio;
  String strPeriodoContabilFim;
  String strMascara;

  static MyOwnFocusTraversalPolicy newPolicy; 

  private Action Importacao = new Importacao();
  private Action Parametros = new Parametros();

  Connection conn = null;
  
  public JavaCalamusTeste() 
  {
    //-----------------------------------
        //Connection conn =null;
        //try
       // {
       //     conn = SelectApp.connect();
       // }
       // catch(Exception ex)
       // {
       //      ex.printStackTrace();
       // }
    //------------------------------------  
		//------------------------------------
	//	if(conn == null)
	//	{
	//		System.out.println("JavaCalamusTeste 1.(:-( Conexao conn igual null");
	//	}
	//	else
	//	{
	//		System.out.println("JavaCalamusTeste 2. (:-)= Conrexao conn NOT null");
	//	}
		//----------------------------------------------------
      
    //.......................................
    try
    {
      this.leArquivoIni();
    }
    catch(IOException ioe)
    {
    
    }
    //.......................................

    try 
    {
      acessarBD();   
      mostra();
      newPolicy = new MyOwnFocusTraversalPolicy();

      KeyHandler listener = new KeyHandler();
      this.addKeyListener(listener);
      this.setFocusable(true);  

      Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
      Set newForwardKeys = new HashSet(forwardKeys);
      newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
      setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);

      this.setFocusTraversalPolicy(newPolicy);

    }
    catch(Exception ex) 
    {
      ex.printStackTrace();
    }
  }

  public void mostra() throws Exception 
  {

    this.getContentPane().setLayout(null);

    //...........................................
    Toolkit kit = Toolkit.getDefaultToolkit();

    Dimension screenSize = kit.getScreenSize();
    int screenHeight = screenSize.height;
    int screenWidth  = screenSize.width;

    this.setLocation((screenWidth - 600) / 2, (screenHeight - 460) / 2);

    //...........................................

    this.setSize(606, 460); //502); 

    this.setTitle("JavaCalamusTeste 04-02-2005 (Calamus3 em 28-01-2006)");
    this.setResizable(false);

        //===== jPanel1 ===============================

        jPanel1.setSize(180,520);        
        jPanel1.setBounds(new Rectangle(20, 8, 170, 400));
        jPanel1.setLayout(null); 

        jPanel1.setBackground(new java.awt.Color(128, 128, 128)); //255, 255));

        jPanel1.setBorder(new javax.swing.border.TitledBorder(" Opera��es ")); //("1 (um) jPanel1"));
        jPanel1.setMaximumSize(new java.awt.Dimension(165, 500));
        jPanel1.setPreferredSize(new java.awt.Dimension(165, 500));

        // ------------- bot�es ------------------

        intX = 10; intY = 30; //22;

        jbtnPlanoDeContas.setFont(new java.awt.Font("Dialog", 0, 12));
        jbtnPlanoDeContas.setText(" F2 Plano de Contas");
        jbtnPlanoDeContas.setActionCommand("PlanoDeContas");
        jbtnPlanoDeContas.setBounds(new Rectangle(intX, intY, intBotLargura,intBotAltura)); // 152, 30));
        jbtnPlanoDeContas.setFocusable(false); 

        jbtnHistoricos.setFont(new java.awt.Font("Dialog", 0, 12));
        jbtnHistoricos.setText("F3 Hist\u00f3ricos");
        jbtnHistoricos.setActionCommand("Historicos");
        jbtnHistoricos.setBounds(new Rectangle(intX, intY += 30 + interBotoes, 152, 30));
        jbtnHistoricos.setFocusable(false); 

        jbtnLancamentos.setFont(new java.awt.Font("Dialog", 0, 12));
        jbtnLancamentos.setText("F5 Lan\u00e7amentos");
        jbtnLancamentos.setActionCommand("Lancamentos");
        jbtnLancamentos.setBounds(new Rectangle(intX, intY += 30 + interBotoes, 152, 30));
        jbtnLancamentos.setFocusable(false); 

        jbtnRelatorios.setFont(new java.awt.Font("Dialog", 0, 12));
        jbtnRelatorios.setText("F6 Relat\u00f3rios");
        jbtnRelatorios.setActionCommand("Relatorios");
        jbtnRelatorios.setBounds(new Rectangle(intX, intY += 30 + interBotoes, 152, 30));
        jbtnRelatorios.setFocusable(false); 

        jbtnExportacao.setFont(new java.awt.Font("Dialog", 0, 12));
        jbtnExportacao.setText("F7 Exporta\u00e7\u00e3o");
        jbtnExportacao.setActionCommand("Exportacao");
        jbtnExportacao.setBounds(new Rectangle(intX, intY += 30 + interBotoes, 152, 30));
        jbtnExportacao.setFocusable(false); 

//     jbtnImportacao      Alt+I
//     jbtnParametros      Alt+P

      jbtnImportacao = new JButton(Importacao);
        jbtnImportacao.setFont(new java.awt.Font("Dialog", 0, 12));
        jbtnImportacao.setText("Importa\u00e7\u00e3o");
        jbtnImportacao.setActionCommand("Importacao");
        jbtnImportacao.setBounds(new Rectangle(intX, intY += 30 + interBotoes, 152, 30));
        jbtnImportacao.setFocusable(false); 

      jbtnParametros = new JButton(Parametros);
        jbtnParametros.setFont(new java.awt.Font("Dialog", 0, 12));
        jbtnParametros.setText("Par\u00e2metros");
        jbtnParametros.setActionCommand("Parametros");
        jbtnParametros.setBounds(new Rectangle(intX, intY += 30 + interBotoes, 152, 30));
        jbtnParametros.setFocusable(false); 

        jbtnConsultarGeral.setFont(new java.awt.Font("Dialog", 0, 12));
        jbtnConsultarGeral.setText("F8 Consultar Geral");
        jbtnConsultarGeral.setActionCommand("ConsultarGeral");
        jbtnConsultarGeral.setBounds(new Rectangle(intX, intY += 30 + interBotoes, 152, 30));
        jbtnConsultarGeral.setFocusable(false); 

        jbtnConsultarContas.setFont(new java.awt.Font("Dialog", 0, 12));
        jbtnConsultarContas.setText("F9 Consultar Contas");
        jbtnConsultarContas.setActionCommand("ConsultarContas");
        jbtnConsultarContas.setBounds(new Rectangle(intX, intY += 30 + interBotoes, 152, 30));
        jbtnConsultarContas.setFocusable(false); 

        jbtnFerramentas.setFont(new java.awt.Font("Dialog", 0, 12));
        jbtnFerramentas.setText("F10 Ferramentas");
        jbtnParametros.setActionCommand("Ferramentas");
        jbtnFerramentas.setBounds(new Rectangle(intX, intY += 30 + interBotoes, 152, 30));
        jbtnFerramentas.setFocusable(false);
 
        //------------------ add -----------------
        jPanel1.add(jbtnPlanoDeContas);
        jPanel1.add(jbtnHistoricos);
        jPanel1.add(jbtnLancamentos);
        jPanel1.add(jbtnRelatorios);
        jPanel1.add(jbtnExportacao);
        jPanel1.add(jbtnImportacao);
        jPanel1.add(jbtnParametros);
        jPanel1.add(jbtnConsultarGeral);
        jPanel1.add(jbtnConsultarContas);
        jPanel1.add(jbtnFerramentas);


        getContentPane().add(jPanel1); //, java.awt.BorderLayout.WEST);
  
        //====== jPanel2 =============================

        jPanel2.setLayout(null);
 
        jPanel2.setBorder(new javax.swing.border.TitledBorder(" Sobre Easy 20201218")); //2 (dois)(jPanel2)"));
        jPanel2.setBounds(new Rectangle(196, 9, 390, 120));
        jPanel2.setBackground(new java.awt.Color(210, 210, 200)); //255, 255));
        lblIcon.setBounds(new Rectangle(8, 10, 145,110)); 
        jPanel2.add(lblIcon,null);

        lblPrograma.setFont(new java.awt.Font("Dialog", 1, 24));
        lblPrograma.setText("JavaCalamusTeste");
        lblPrograma.setBounds(new Rectangle(160, 15, 192, 30));
        jPanel2.add(lblPrograma);

        lblAutor.setFont(new java.awt.Font("Dialog", 1, 14));
        lblAutor.setText("Autor: Otto Fuchshuber");
        lblAutor.setBounds(new Rectangle(160, 15 + 30 + 5, 192, 30));
        jPanel2.add(lblAutor);


        lblVersao.setFont(new java.awt.Font("Dialog", 1, 14));
        lblVersao.setText("Vers\u00e3o 0 Beta 0");
        lblVersao.setBounds(new Rectangle(160, 15 + 30 + 30 + 5, 192, 30));
        jPanel2.add(lblVersao);


        getContentPane().add(jPanel2);


        // =================== jPanel 3 =============================
        jPanel3.setLayout(null); 

        jPanel3.setBackground(new java.awt.Color(0, 255, 255));
        jPanel3.setBorder(new javax.swing.border.TitledBorder(" Dados da Empr�sa ")); //3 Dados da Empr�sa (jPanel3)"));
        jPanel3.setBounds(new Rectangle(196,130,390,170));

        //-------------------------------------
        intX = 10; intY = 15; //22;


        lblEmpresa.setText("Empresa:");
        lblEmpresa.setBounds(new Rectangle(intX , intY  + interBotoes, 100, 30));
        jPanel3.add(lblEmpresa);

        lblNomeEmpresa.setText("Nome da Empresa");
        lblNomeEmpresa.setBounds(new Rectangle(intX + 100 + 5, intY + interBotoes, 240, 30));
        jPanel3.add(lblNomeEmpresa);

        lblInicioPeriodo.setText("In\u00edcio do Per\u00edodo");
        lblInicioPeriodo.setBounds(new Rectangle(intX , intY += 30 + interBotoes, 100 + 20, 30));
        jPanel3.add(lblInicioPeriodo);

        lblDataInicio.setText("Data do Inicio do Per\u00edodo");
        lblDataInicio.setBounds(new Rectangle(intX + 100 + 5 + 20, intY , 240, 30));
        jPanel3.add(lblDataInicio);

        lblFimPeriodo.setText("Fim Do Per\u00edodo");
        lblFimPeriodo.setBounds(new Rectangle(intX , intY += 30 + interBotoes, 100, 30));
        jPanel3.add(lblFimPeriodo);

        lblDataFim.setText("Data do Fim do Per\u00edodo");
        lblDataFim.setBounds(new Rectangle(intX + 100 + 5 + 21, intY , 240, 30));
        jPanel3.add(lblDataFim);

        lblMascara.setText("M\u00e1scara");
        lblMascara.setBounds(new Rectangle(intX, intY += 30 + interBotoes, 240, 30));
        jPanel3.add(lblMascara);

        lblFormatoDaMascara.setText("Formato da M\u00e1scara");
        lblFormatoDaMascara.setBounds(new Rectangle(intX + 100 + 5, intY , 240, 30));
        jPanel3.add(lblFormatoDaMascara);

        getContentPane().add(jPanel3);     

        lblNomeEmpresa.setText(strNomeEmpresa);
        lblDataInicio.setText(strPeriodoContabilInicio);
        lblDataFim.setText(strPeriodoContabilFim);
        lblFormatoDaMascara.setText(strMascara);

        // ====================== jPanel 4 ==========================
        jPanel4.setLayout(null); 

        //jPanel4.setBackground(new java.awt.Color(0, 255, 255));
        jPanel4.setBorder(new javax.swing.border.TitledBorder("")); //4 (quatro) jPanel4"));
        jPanel4.setBounds(new Rectangle(196,130 + 172 ,390,106));
        jPanel4.setBackground(new java.awt.Color(210, 210, 200)); //255, 255));        

        jPanel6.setBackground(new java.awt.Color(51, 255, 0));
        jPanel6.setBorder(new javax.swing.border.EtchedBorder());
        jPanel6.setBounds(new Rectangle(20,35 ,240,40));


        lblMultiplataforma.setFont(new java.awt.Font("Dialog", 1, 18));
        lblMultiplataforma.setText("Java (Multiplataforma)");
        lblMultiplataforma.setBounds(new Rectangle(2,2 ,239,20));
        jPanel6.add(lblMultiplataforma);

        jbtnSair.setFont(new java.awt.Font("Dialog", 0, 12));
        jbtnSair.setText("F4 Sair");
        jbtnSair.setActionCommand("PlanoDeContas");
        jbtnSair.setBounds(new Rectangle(20 + 262 , 39, intBotLargura/2,intBotAltura)); // 152, 30));

        jPanel4.add(jPanel6);
        jPanel4.add(jbtnSair);

        getContentPane().add(jPanel4);

        //-----------------------------------------------------------
        jbtnSair.addActionListener(new java.awt.event.ActionListener()
        {
          public void actionPerformed(ActionEvent ev)
          {
            sair();//System.exit(0);
          } 
        });  
        jbtnPlanoDeContas.addActionListener(new java.awt.event.ActionListener() 
        {
          public void actionPerformed(ActionEvent evt) 
          {
            planoDeContas(); //new PlanoDeContasGui(conn);
          }
        });

        jbtnHistoricos.addActionListener(new java.awt.event.ActionListener() 
        {
          public void actionPerformed(ActionEvent evt) 
          {
            historicos(); //new HistoricosGui(conn); 
          }
        });

        jbtnLancamentos.addActionListener(new java.awt.event.ActionListener() 
        {
          public void actionPerformed(ActionEvent evt) 
          {
             lancamentos();
             //new LancamentosGui(conn);
          }
        });

        jbtnRelatorios.addActionListener(new java.awt.event.ActionListener() 
        {
          public void actionPerformed(ActionEvent evt) 
          {
             relatorios(); //new RelatoriosGui();  
          }
        });

        jbtnExportacao.addActionListener(new java.awt.event.ActionListener() 
        {
          public void actionPerformed(ActionEvent evt) 
          {
            exportacao(); //new ExportarGui(conn);  
          }
        });

        jbtnImportacao.addActionListener(new java.awt.event.ActionListener() 
        {
          public void actionPerformed(ActionEvent evt) 
          {
            //new ImportarGui(conn); 
            //new ImportarGui(JavaCalamusTeste.this, "Importar", "Versao JDialog",conn); 
            new ImportarGui(JavaCalamusTeste.this, "Importar",
                                  "Versao JDialog", conn);

          }
        });

        jbtnParametros.addActionListener(new java.awt.event.ActionListener() 
        {
          public void actionPerformed(ActionEvent evt) 
          {
            //new ParametrosGui(conn); 
            new ParametrosGui(JavaCalamusTeste.this, "Parametros",  "Versao JDialog"); //, conn);

          }
        });

        jbtnConsultarGeral.addActionListener(new java.awt.event.ActionListener() 
        {
          public void actionPerformed(ActionEvent evt) 
          {
            consultarGeral(); //new ConsultarLancamentosGui(conn);
          }
        }); 

        jbtnConsultarContas.addActionListener(new java.awt.event.ActionListener() 
        {
          public void actionPerformed(ActionEvent evt) 
          {
             consultarContas(); //new ConsultarContasGui(); 
          }
        });

        jbtnFerramentas.addActionListener(new java.awt.event.ActionListener() 
        {
          public void actionPerformed(ActionEvent evt) 
          {
            ferramentas(); //new FerramentasGui(conn); 
          }
        });



        //===========================================================

  
//  } //Fim init



    this.addWindowListener(new WindowAdapter() 
    {
      public void windowClosing(WindowEvent e) 
      {
        aoFechar(e);
      }
    });

  }


  private void aoFechar(WindowEvent e) 
  {
    System.exit(0);
  }

  public static void main(String args[]) 
  {
    try 
    {
      UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
    }
    catch(Exception e) 
    {
    }
    JavaCalamusTeste janela = new JavaCalamusTeste();
    janela.show();
  }

  // ==================== Acessar BD Firebird =================
  private void acessarBD()
  {
 
     try
     {
        conn = SelectApp.connect();
      }
      catch(Exception ex)
      {
         ex.printStackTrace();
      }
          
    UParamFix paramfix = new UParamFix();
    if(paramfix.contarLinhasTabelaParamFix(conn) < 1)
    {
      JOptionPane.showMessageDialog(null,"JCT A tabela ParametrosFixos est� vazia");
      return;
    }

    UParamVar paramvar = new UParamVar();
    if(paramvar.contarLinhasTabelaParamVar() < 1)////conn
    {
      JOptionPane.showMessageDialog(null,"JCT A tabela ParametrosVariaveis est� vazia");
      return;
    }
    String teste = "SELECT NomeEmpresa, PeriodoContabilInicio, PeriodoContabilFim,mascara FROM ParametrosFixos, ParametrosVariaveis;";
    //String teste = "SELECT * FROM ParametrosFixos, ParametrosVariaveis;";
    System.out.println("JavaCalamusTeste  JavaCalamusTeste " + teste);
    try
    {
      //Class.forName("org.firebirdsql.jdbc.FBDriver");
      //conn = DriverManager.getConnection("jdbc:firebirdsql:"+ nomeServidor + "/3050:" + linha  , "SYSDBA", "masterkey"); //*dajanela*

      //Class.forName("org.sqlite.JDBC");
      //conn = DriverManager.getConnection("jdbc:sqlite:/Calamus/JavaCalamus2006/JavaCalamusTeste/bd/calamus.s3db");
        
      Statement stm = conn.createStatement();
/**/
      ResultSet rs = stm.executeQuery(teste);
      
      UCalamGeral calamgeral = new UCalamGeral();
      while (rs.next())
      {
        //UCalamGeral calamgeral = new UCalamGeral();

        strNomeEmpresa           = rs.getString("NOMEEMPRESA");

        strPeriodoContabilInicio = rs.getString("PERIODOCONTABILINICIO");
    System.out.println("JavaCalamusTeste  strPeriodoContabilInicio  " + strPeriodoContabilInicio + "<====<<");    
        ///strPeriodoContabilInicio = calamgeral.converterDataJavaParaDDMMAAAA(strPeriodoContabilInicio.trim(),"-"); //".");

        strPeriodoContabilFim    = rs.getString("PERIODOCONTABILFIM");
    System.out.println("JavaCalamusTeste strPeriodoContabilFim " + strPeriodoContabilFim);     
        ///strPeriodoContabilFim = calamgeral.converterDataJavaParaDDMMAAAA(strPeriodoContabilFim.trim(), "-"); //".");

        strMascara               = rs.getString("MASCARA");
      }
/**/
    }
    catch(SQLException e)
    {
      System.out.println("JavaCalamusTeste  JCT SQL Exception... Erro dos Bravos");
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
 }

  //===========================================================
  void leArquivoIni() throws IOException
  {
    BufferedReader br = new BufferedReader(new FileReader(nomeArq));
    linha        = br.readLine();     
    nomeServidor = br.readLine();
    System.out.println("JavaCalamusTeste  linha " + linha);
    System.out.println("JavaCalamusTeste  nomeServidor " + nomeServidor);
    br.close();   
  }
  //===========================================================

//###############################################################
  //============================================================================
  //public class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 

//     ..jbtnSair            F4
//     ..jbtnPlanoDeContas   F2
//     ..jbtnHistoricos      F3
//     ..jbtnLancamentos     F5
//     ..jbtnRelatorios      F6
//     ..jbtnExportacao      F7
//     ..jbtnImportacao      Alt+I
//     ..jbtnParametros      Alt+P
//     ..jbtnConsultarGeral  F8
//     ..jbtnConsultarContas F9
//     ..jbtnFerramentas     F10

       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {

         if (aComponent.equals(jbtnSair)) //jtxfCodRedDebito)) 
         { 
           return JavaCalamusTeste.this; //tf2; 
         } 
         else if (aComponent.equals(jbtnPlanoDeContas)) //jtxfCodRedCredito)) 
         { 
           return JavaCalamusTeste.this; //tf3; 
         } 
         else if (aComponent.equals(jbtnHistoricos)) //tf3)) 
         {
           return JavaCalamusTeste.this;
         } 
         else if (aComponent.equals(jbtnLancamentos))
         { 
           return JavaCalamusTeste.this;
         } 
         else if (aComponent.equals(jbtnRelatorios)) //tf5)) 
         { 
           return JavaCalamusTeste.this;
         } 
         else if (aComponent.equals(jbtnExportacao)) //tf6)) 
         { 
           return JavaCalamusTeste.this; //return tf1;
         } 
         else if (aComponent.equals(jbtnImportacao)) 
         { 
           return JavaCalamusTeste.this; //tf1;
         } 
         else if (aComponent.equals(jbtnParametros)) 
         { 
           return JavaCalamusTeste.this; //tf1;
         } 
         else if (aComponent.equals(jbtnConsultarGeral)) 
         { 
           return JavaCalamusTeste.this;
         } 
         else if (aComponent.equals(jbtnConsultarContas)) 
         { 
           return JavaCalamusTeste.this;
         } 
         else if (aComponent.equals(jbtnParametros)) 
         { 
           return JavaCalamusTeste.this; //tf1;
         } 
         else if (aComponent.equals(jbtnFerramentas)) 
         { 
           return JavaCalamusTeste.this; //tf1;
         } 
         return JavaCalamusTeste.this; //jtxfCodRedDebito; //tf1;
     } 

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
         if (aComponent.equals(jbtnSair)) //jtxfCodRedDebito)) 
         { 
           return JavaCalamusTeste.this; //tf2; 
         } 
         else if (aComponent.equals(jbtnPlanoDeContas)) //jtxfCodRedCredito)) 
         { 
           return JavaCalamusTeste.this; //tf3; 
         } 
         else if (aComponent.equals(jbtnHistoricos)) //tf3)) 
         {
           return JavaCalamusTeste.this;
         } 
         else if (aComponent.equals(jbtnLancamentos))
         { 
           return JavaCalamusTeste.this;
         } 
         else if (aComponent.equals(jbtnRelatorios)) //tf5)) 
         { 
           return JavaCalamusTeste.this;
         } 
         else if (aComponent.equals(jbtnExportacao)) //tf6)) 
         { 
           return JavaCalamusTeste.this; //return tf1;
         } 
         else if (aComponent.equals(jbtnImportacao)) 
         { 
           return JavaCalamusTeste.this; //tf1;
         } 
         else if (aComponent.equals(jbtnParametros)) 
         { 
           return JavaCalamusTeste.this; //tf1;
         } 
         else if (aComponent.equals(jbtnConsultarGeral)) 
         { 
           return JavaCalamusTeste.this;
         } 
         else if (aComponent.equals(jbtnConsultarContas)) 
         { 
           return JavaCalamusTeste.this;
         } 
         else if (aComponent.equals(jbtnParametros)) 
         { 
           return JavaCalamusTeste.this; //tf1;
         } 
         else if (aComponent.equals(jbtnFerramentas)) 
         { 
           return JavaCalamusTeste.this; //tf1;
         } 
         return JavaCalamusTeste.this; //jtxfCodRedDebito; //tf1;
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
         return JavaCalamusTeste.this; //return LancamentoMultiploAuxiliarGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return JavaCalamusTeste.this; //return jtxfComplemento; //table;
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
       return JavaCalamusTeste.this; //return jtxfCodRedDebito; //tf1; 
     }

   }


  //=================================================
//     .jbtnSair            F4
//     .jbtnPlanoDeContas   F2
//     .jbtnHistoricos      F3
//     .jbtnLancamentos     F5
//     .jbtnRelatorios      F6
//     .jbtnExportacao      F7
//     jbtnImportacao      Alt+I
//     jbtnParametros      Alt+P
//     .jbtnConsultarGeral  F8
//     .jbtnConsultarContas F9
//     .jbtnFerramentas     F10

  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {

      int keyCode = event.getKeyCode();
      //JOptionPane.showMessageDialog(null,"Algo foi digitado " );
      if(     keyCode == KeyEvent.VK_F5)  { lancamentos()    ; } //incluirLancamento() ; }
      else if(keyCode == KeyEvent.VK_F6)  { relatorios()     ; } //alterarLancamento() ; }
      else if(keyCode == KeyEvent.VK_F3)  { historicos()     ; } //excluirLancamento() ; }
      else if(keyCode == KeyEvent.VK_F7)  { exportacao()     ; } //cancelarLancamento(); }   
      else if(keyCode == KeyEvent.VK_F8)  { consultarGeral() ; } //gravarLancamento()  ; }
      else if(keyCode == KeyEvent.VK_F2)  { planoDeContas()  ; } //consultarContas()   ; }
      else if(keyCode == KeyEvent.VK_F4)  { sair()           ; } //voltar              ; }
      else if(keyCode == KeyEvent.VK_F9)  { consultarContas(); }
      else if(keyCode == KeyEvent.VK_F10) { ferramentas()    ; }

      //else if(keyCode == KeyEvent.VK_PAGE_UP)   {seguinte()    ; }
      //else if(keyCode == KeyEvent.VK_PAGE_DOWN) {anterior()    ; }
      //else if(keyCode == KeyEvent.VK_HOME)      {inicio()      ; }
      //else if(keyCode == KeyEvent.VK_END)       {fim()         ; }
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

  //======================= Fx ======================

  //----------------------------------------------------------
  //     .jbtnPlanoDeContas   F2
  public void planoDeContas()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F2" );
    //new PlanoDeContasGui(conn);
    new PlanoDeContasGui(JavaCalamusTeste.this, "Plano De Contas","Versao JDialog");////, conn);
  }
  //----------------------------------------------------------
  //     .jbtnHistoricos      F3
  public void historicos()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F3 " );
    //new HistoricosGui(conn); 
    new HistoricosGui(JavaCalamusTeste.this, "Historicos", "Versao JDialog", conn);      
  }
  //----------------------------------------------------------
  //   .jbtnSair              F4
  public void sair()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F4" );
    System.exit(0);
  }
  //----------------------------------------------------------
  //     .jbtnLancamentos     F5
  public void lancamentos() //inicio()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F5" );
    //new LancamentosGui(conn, strPeriodoContabilInicio, strPeriodoContabilFim);
    //new LancamentosGui(JavaCalamusTeste.this, "Lancamentos","Versao JDialog", conn, strPeriodoContabilInicio, strPeriodoContabilFim);
    new LancamentosGui(JavaCalamusTeste.this, "Lancamentos","Versao JDialog", strPeriodoContabilInicio, strPeriodoContabilFim);
    //JOptionPane.showMessageDialog(null, "Voltou Lancamentos");
  }
  //----------------------------------------------------------
  //     .jbtnRelatorios      F6
  public void relatorios()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F6" );
    //new RelatoriosGui(conn);

    //String strPeriodoContabilInicio;
    //String strPeriodoContabilFim;
    //new RelatoriosGui(conn, strPeriodoContabilInicio, strPeriodoContabilFim); 
    System.out.println("JavaCalamusTeste relatorios() strPeriodoContabilInicio " +  strPeriodoContabilInicio + "  strPeriodoContabilInicio " +  strPeriodoContabilInicio + "<========<<");  
    //new RelatoriosGui(JavaCalamusTeste.this,"Relatorios","Versao JDialog" ,conn, strPeriodoContabilInicio, strPeriodoContabilFim); 
    new RelatoriosGui(JavaCalamusTeste.this,"Relatorios","Versao JDialog" ,strPeriodoContabilInicio, strPeriodoContabilFim); 
  }
  //     .jbtnExportacao      F7
  public void exportacao()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F7" );   
    //new ExportarGui(conn);  
    new ExportarGui(JavaCalamusTeste.this,"Exportar","Versao JDialog" ,conn); 
  }
  //------------------------------------------------------------
  //     .jbtnConsultarGeral  F8
  public void consultarGeral()
  {
    //new ConsultarLancamentosGui(conn);
    new ConsultarLancamentosGui(JavaCalamusTeste.this, "Consultar Lancamentos",
                                  "Versao JDialog", conn);
  }
  //-------------------------------------------------------------
  //     .jbtnConsultarContas F9
  public void consultarContas()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F9" );
    //new ConsultarContasGui(conn);  
    //ConsultarContasGui d = 
    new ConsultarContasGui(JavaCalamusTeste.this, "Consultar Contas",
                                  "Versao JDialog", conn);

  }
  //------------------------------------------------------------
  //     .jbtnFerramentas     F10
  public void ferramentas()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F10" );
    //new FerramentasGui(conn, strPeriodoContabilInicio, strPeriodoContabilFim); 
    new FerramentasGui(JavaCalamusTeste.this, "Consultar Contas",
                        "Versao JDialog",conn, strPeriodoContabilInicio, strPeriodoContabilFim); 
  }
  //----------------------------------------------------------
  //public void seguinte()
  //{
  //       if(intStatus > 0)
  //       {
  //         JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
  //         return;
  //       }
  //       intPosicao = intPosicao + 1;
  //       if(intPosicao >= m_dataLancAux.getRowCount() ) {intPosicao = m_dataLancAux.getRowCount() - 1;}
  //       m_dataLancAux.getPosicaoAt(intPosicao);
  ////       JButton button = (JButton)evt.getSource();
  //       int index = intPosicao; 
  //       m_table.changeSelection(intPosicao , // int�rowIndex, 
  //                             0,             // int�columnIndex,
  //                             false,         // boolean�toggle,
  //                             false);        // boolean�extend)
  //       preencherCamposDaTabela(intPosicao);
  //}
  //-----------------------------------------------------------


  //====================== Alt + Tecla ==============
//     .jbtnSair            F4
//     .jbtnPlanoDeContas   F2
//     .jbtnHistoricos      F3
//     .jbtnLancamentos     F5
//     .jbtnRelatorios      F6
//     .jbtnExportacao      F7
//     jbtnImportacao      Alt+I
//     jbtnParametros      Alt+P
//     .jbtnConsultarGeral  F8
//     .jbtnConsultarContas F9
//     .jbtnFerramentas     F10




  //--------------------------------------------
  public class Importacao extends AbstractAction 
  {
    public Importacao() 
    {
      putValue(NAME, "Importa��o");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_I));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      if(intStatus > 0)
      {
        JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
        return;
      }
      //JOptionPane.showMessageDialog(null, "Apertou Alt+I");
    }
  }
  //------------------------------------------------
  public class Parametros extends AbstractAction 
  {
    public Parametros() 
    {
      putValue(NAME, "Par�metros");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_P));
    }
    public void actionPerformed(ActionEvent ae) 
    {
      //if(intStatus > 0)
      //{
      //  JOptionPane.showMessageDialog(null,"Uma opera��o est� em curso. Termine-a antes ou cancele a opera��o ", "Display",JOptionPane.PLAIN_MESSAGE);
      //  return;
      //}
      //JOptionPane.showMessageDialog(null, "Apertou Alt+P");
     
//      new ParametrosGui(conn); 
    }
  }
  //------------------------------------------------
 



}


//