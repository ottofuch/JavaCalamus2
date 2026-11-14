package javacalamusteste;

// RelatorioTermoDeAberturaGui 23-01-2006 Dialog

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

//..............................
import java.util.*;
import java.io.*;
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

public class RelatorioTermoDeAberturaGui extends JDialog //JFrame 
{
  JPanel contentPane;
  JPanel jPanel1 = new JPanel();
  JPanel jpanContabilista = new JPanel();
  JPanel jpnlAcentosNoTextoBasico = new JPanel();
  JButton jbtnGerarRelatorio = new JButton();
  JButton jbtnSalvarTexto = new JButton();
  JButton jbtnRecuperarTexto = new JButton();

/*
 String[] data = {"one", "two", "three", "four"};
 JList dataList = new JList(data);

 dataList.setSelectedIndex(1);  // select "two"
 dataList.getSelectedValue();   // returns "two"
*/


  String[] data = {"7", "8", "9", "10","11","12"};
  //JList dataList = new JList(data);

  JList jListFonte = new JList(data);
//  jListFonte.setSelectedIndex(1); 

  JButton jbtnImpressoraMatricial = new JButton();
  JButton jbtnImpressoraGrafica = new JButton();
  JButton jbtnAjuda = new JButton();
  JButton jbtnVoltar = new JButton();
  Border border1;
  TitledBorder titledBorder1;
  JLabel jlblFolhas = new JLabel();
  JLabel jlblPaginaInicial = new JLabel();
  JLabel jlblDiarioNumero = new JLabel();
  JTextField jtxfFolhas = new JTextField();
  JTextField jtxfPaginaInicial = new JTextField();
  JTextField jtxfDiarioNumero = new JTextField();
  JTextField jtxfDataPorExtenso = new JTextField();
  JLabel jlblDataPorExtenso = new JLabel();
  JComboBox jcmbxLinhasPorPagina = new JComboBox();
  JLabel jlblLinhasPorPagina = new JLabel();
  JButton jbtnOkLinhas = new JButton();
  JLabel jlblFonte = new JLabel();
  Border border2;
  TitledBorder titledBorder2;
  //JRadioButton jrbtnSemAcentos = new JRadioButton();
  //JRadioButton jrbtnComAcentos = new JRadioButton();
  Border border3;
  TitledBorder titledBorder3;
  JLabel jlblNome = new JLabel();
  JTextField jtxfNome = new JTextField();
  //JRadioButton jrbtnTecnico = new JRadioButton();
  //JRadioButton jrbtnContador = new JRadioButton();
  JLabel jlblConselho = new JLabel();
  JLabel jlblRegistro = new JLabel();
  JLabel jlblCRC = new JLabel();
  Border border4;
  JTextField jtxfConselhoEstado = new JTextField();
  JTextField jtxfRegistro = new JTextField();

  JTextArea jtxaTermoDeAbertura = new JTextArea();
  JScrollPane jscrollpps = new JScrollPane();
  String strAjuda = "";
  int intStatusAjuda     = 0;


  Border border5;

  //------------------------------------------------------
  JRadioButton jrbtnSemAcentos     = new JRadioButton();
  JRadioButton jrbtnComAcentos     = new JRadioButton();
  final ButtonGroup groupAcentos   = new ButtonGroup();

  JRadioButton jrbtnTecnico        = new JRadioButton();
  JRadioButton jrbtnContador       = new JRadioButton();
  final ButtonGroup groupCategoria = new ButtonGroup();
  //-------------------------------------------------------
  private Action TextoSemAcentos        = new  TextoSemAcentos();
  private Action TextoComAcentos        = new  TextoComAcentos();
  private Action TecnicoEmContabilidade = new  TecnicoEmContabilidade();
  private Action Contador               = new  Contador();

  Connection conn = null;
  String strMensagem = "";

  boolean bolNaoPermitidoGerar  = true;
  int     intMaxLinhasNaoOK     = 0;
  int     intTipoImpressao      = 0; // 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
  int     intFolhaInicial       = 0;
  int     intPrimeiraFolha      = 0;
  int     intMaxLinhas          = 0;
  int     intPrimeiraFolhaNaoOK = 0;
  String  strMaxLinhas          = "";
  boolean bolAtivado            = false;

  static MyOwnFocusTraversalPolicy newPolicy; 

  //===========================================
  public RelatorioTermoDeAberturaGui(Frame f, String title, String message) 
  {
     super(f, title, true);
     strMensagem = message;
     executarRelatorioTermoDeAberturaGui(conn);
  }
  //-------------------------------------------
  public RelatorioTermoDeAberturaGui(Frame f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;  
     executarRelatorioTermoDeAberturaGui(conn);
  }
  //-------------------------------------------
  public RelatorioTermoDeAberturaGui(JDialog f, String title, String message, Connection con) 
  {
     super(f, title, true);
     strMensagem = message;
     conn = con;  
     executarRelatorioTermoDeAberturaGui(conn);
  }
  //-------------------------------------------
  public void executarRelatorioTermoDeAberturaGui(Connection con)  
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
      //-------------------------------------------------
      UPlanoContas planodecontas = new UPlanoContas();
      UCalamGeral  calamgeral    = new UCalamGeral();
      int intErro = 0;

      intErro = planodecontas.testarGerarPeriodo(conn);
      if(intErro > 0)
      {
         JOptionPane.showMessageDialog(null,calamgeral.textoDeErro(intErro)  );
         bolNaoPermitidoGerar = true;
      }
      else
      {
         bolNaoPermitidoGerar = false;
      }
      //-------------------------------------------------

      jbInit();

      jtxfFolhas.requestFocus();

      //if(conn == null)
      //{
         //...............................................................
         //try 
         //{
         //   ConectarFirebird fireBird  = new ConectarFirebird();
         //   conn = fireBird.abrirBD();
         //   if(conn == null)
         //   {
         //     System.out.println("1. GerarDadosBasicosGui conec igual null");
         //   }
         //   else
         //   {
         //     System.out.println("2. GerarDadosBasicosGui conec NOT igual null");
         //   }
         //}
         //catch(Exception ex) 
         //{
         //  ex.printStackTrace();
         //}
       //} 
       //else
       //{
       //  System.out.println("GerarDadosBasicosGui conn diferente de null");
       //}  //fim if..else
       //.................................................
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

  //=================================================

  //--------------------------------------------------
  private void jbInit() throws Exception  
  {

/*
 String[] data = {"one", "two", "three", "four"};
 JList dataList = new JList(data);

 dataList.setSelectedIndex(1);  // select "two"
 dataList.getSelectedValue();   // returns "two"
*/

  jListFonte.setSelectedIndex(0); 

    contentPane = (JPanel) this.getContentPane();

    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder1 = new TitledBorder(border1," Dados Fornecidos ");
    titledBorder1 = new TitledBorder(border1, " Dados Fornecidos ",0,0,new java.awt.Font("Dialog", 0, 11)); 


    border2 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder2 = new TitledBorder(border2," Acentos no Texto B�sico ");
    titledBorder2 = new TitledBorder(border2, " Acentos no Texto B�sico ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border3 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder3 = new TitledBorder(border3, " Contabilista");
    titledBorder3 = new TitledBorder(border3, " Contabilista ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border4 = BorderFactory.createBevelBorder(BevelBorder.LOWERED,Color.white,Color.white,new Color(124, 124, 124),new Color(178, 178, 178));
    border5 = BorderFactory.createEtchedBorder(Color.white,new Color(178, 178, 178));
    contentPane.setLayout(null);

    this.setSize(new Dimension(727, 457));
    this.setTitle("Relat�rio: Termo de Abertura e Encerramento 23-01-2006 Dialog");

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


    jPanel1.setBackground(Color.cyan);
    jPanel1.setBorder(titledBorder1);
    jPanel1.setBounds(new Rectangle(16, 10, 325, 179));
    jPanel1.setLayout(null);
    jpanContabilista.setBorder(titledBorder3);
    jpanContabilista.setBounds(new Rectangle(19, 187, 678, 66));
    jpanContabilista.setLayout(null);
    jpnlAcentosNoTextoBasico.setBackground(Color.yellow);
    jpnlAcentosNoTextoBasico.setBorder(titledBorder2);
    jpnlAcentosNoTextoBasico.setBounds(new Rectangle(352, 126, 259, 59));
    jpnlAcentosNoTextoBasico.setLayout(null);

    jbtnGerarRelatorio.setBounds(new Rectangle(352, 18, 144, 25));
    jbtnGerarRelatorio.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnGerarRelatorio.setMargin(new Insets(2, 1, 2, 1));
    jbtnGerarRelatorio.setText("Gerar Relat�rio F8");
    jbtnGerarRelatorio.setFocusable(false);

    jbtnSalvarTexto.setBounds(new Rectangle(351, 55, 143, 25));
    jbtnSalvarTexto.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnSalvarTexto.setMargin(new Insets(2, 1, 2, 1));
    jbtnSalvarTexto.setText("Salvar Texto F6");
    jbtnSalvarTexto.setFocusable(false);

    jbtnRecuperarTexto.setBounds(new Rectangle(351, 88, 142, 25));
    jbtnRecuperarTexto.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnRecuperarTexto.setMargin(new Insets(2, 1, 2, 1));
    jbtnRecuperarTexto.setText("Recuperar Texto F7");
    jbtnRecuperarTexto.setFocusable(false);

    jListFonte.setFont(new java.awt.Font("Dialog", 0, 10));
    jListFonte.setBounds(new Rectangle(508, 18, 46, 98));
    jListFonte.setFocusable(true);

    jbtnImpressoraMatricial.setBounds(new Rectangle(564, 18, 140, 25));
    jbtnImpressoraMatricial.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnImpressoraMatricial.setMargin(new Insets(2, 1, 2, 1));
    jbtnImpressoraMatricial.setText("Impressora Matricial F9");
    jbtnImpressoraMatricial.setFocusable(false);

    jbtnImpressoraGrafica.setBounds(new Rectangle(563, 56, 140, 25));
    jbtnImpressoraGrafica.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnImpressoraGrafica.setMargin(new Insets(2, 1, 2, 1));
    jbtnImpressoraGrafica.setText("Impressora Gr�fica F10");
    jbtnImpressoraGrafica.setFocusable(false);

    jbtnAjuda.setBounds(new Rectangle(565, 92, 131, 25));
    jbtnAjuda.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnAjuda.setMargin(new Insets(2, 1, 2, 1));
    jbtnAjuda.setText("Ajuda F1");
    jbtnAjuda.setFocusable(false);

    jbtnVoltar.setBounds(new Rectangle(623, 140, 73, 25));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);

    jlblFolhas.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblFolhas.setText("Folhas F11");
    jlblFolhas.setBounds(new Rectangle(25, 25, 55, 15));
    jlblPaginaInicial.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblPaginaInicial.setText("P�gina Inicial");
    jlblPaginaInicial.setBounds(new Rectangle(121, 28, 81, 15));
    jlblDiarioNumero.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblDiarioNumero.setText("Di�rio N�mero");
    jlblDiarioNumero.setBounds(new Rectangle(220, 28, 94, 15));

    jtxfFolhas.setText("");
    jtxfFolhas.setBounds(new Rectangle(23, 41, 57, 21));

    jtxfPaginaInicial.setText("");
    jtxfPaginaInicial.setBounds(new Rectangle(121, 44, 57, 21));

    jtxfDiarioNumero.setText("");
    jtxfDiarioNumero.setBounds(new Rectangle(220, 42, 57, 21));

    jtxfDataPorExtenso.setText("");
    jtxfDataPorExtenso.setBounds(new Rectangle(21, 89, 282, 21));

    jlblDataPorExtenso.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblDataPorExtenso.setText("Data por Extenso (sem a cidade)");
    jlblDataPorExtenso.setBounds(new Rectangle(22, 74, 220, 15));

    jcmbxLinhasPorPagina.setBounds(new Rectangle(19, 132, 100, 21));
    jcmbxLinhasPorPagina.addItem("60");
    jcmbxLinhasPorPagina.addItem("96");
    jcmbxLinhasPorPagina.setEditable(true);
    jcmbxLinhasPorPagina.setFont(new java.awt.Font("Dialog", 0, 11));
    jcmbxLinhasPorPagina.setFocusable(true);

    jlblLinhasPorPagina.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblLinhasPorPagina.setText("Linhas por P�gina F12");
    jlblLinhasPorPagina.setBounds(new Rectangle(21, 117, 123, 15));

    jbtnOkLinhas.setBounds(new Rectangle(160, 126, 109, 25));
    jbtnOkLinhas.setFont(new java.awt.Font("Dialog", 0, 11));
    jbtnOkLinhas.setMargin(new Insets(2, 1, 2, 1));
    jbtnOkLinhas.setText("OK Linhas F3");
    jbtnOkLinhas.setFocusable(false);

    jlblFonte.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblFonte.setText("Fonte F2");
    jlblFonte.setBounds(new Rectangle(508, 3, 53, 15));

/*
  private Action .TextoSemAcentos        = new  TextoSemAcentos();
  private Action .TextoComAcentos        = new  TextoComAcentos();
  private Action .TecnicoEmContabilidade = new  TecnicoEmContabilidade();
  private Action .Contador               = new  Contador();

*/
    //--------------------- radio button --------------------

    jrbtnSemAcentos = new JRadioButton(TextoSemAcentos);
    jrbtnSemAcentos.setBackground(Color.yellow);
    jrbtnSemAcentos.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnSemAcentos.setMargin(new Insets(2, 1, 2, 1));
    jrbtnSemAcentos.setSelected(true);
    jrbtnSemAcentos.setBounds(new Rectangle(12, 19, 117, 23));
    jrbtnSemAcentos.setFocusable(false);
    jrbtnSemAcentos.setActionCommand("semacento");

    jrbtnComAcentos = new JRadioButton(TextoComAcentos);
    jrbtnComAcentos.setBackground(Color.yellow);
    jrbtnComAcentos.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnComAcentos.setMargin(new Insets(2, 1, 2, 1));
    jrbtnComAcentos.setBounds(new Rectangle(135, 19, 113, 23));
    jrbtnComAcentos.setFocusable(false);
    jrbtnComAcentos.setActionCommand("comacento");

    groupAcentos.add(jrbtnSemAcentos);
    groupAcentos.add(jrbtnComAcentos); 
    //---------------------------------------------------------

    jrbtnTecnico = new JRadioButton(TecnicoEmContabilidade);
    jrbtnTecnico.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnTecnico.setMargin(new Insets(1, 1, 1, 1));
    jrbtnTecnico.setSelected(true);
    jrbtnTecnico.setBounds(new Rectangle(377, 17, 92, 22));
    jrbtnTecnico.setFocusable(false);
    jrbtnTecnico.setActionCommand("tecnico");

    jrbtnContador = new JRadioButton(Contador);
    jrbtnContador.setFont(new java.awt.Font("Dialog", 0, 11));
    jrbtnContador.setMargin(new Insets(1, 1, 1, 1));
    jrbtnContador.setBounds(new Rectangle(376, 33, 91, 23));
    jrbtnContador.setFocusable(false);
    jrbtnContador.setActionCommand("contador");

    groupCategoria.add(jrbtnTecnico);
    groupCategoria.add(jrbtnContador);
    //------------------------------------------------------

    jlblNome.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblNome.setHorizontalAlignment(SwingConstants.CENTER);
    jlblNome.setText("Nome");
    jlblNome.setBounds(new Rectangle(148, 15, 50, 15));

    jtxfNome.setText("");
    jtxfNome.setBounds(new Rectangle(17, 32, 345, 21));

    jlblConselho.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblConselho.setText("Conselho");
    jlblConselho.setBounds(new Rectangle(490, 16, 67, 15));
    jlblRegistro.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblRegistro.setText("Registro");
    jlblRegistro.setBounds(new Rectangle(569, 17, 70, 15));
    jlblCRC.setBackground(Color.white);
    jlblCRC.setFont(new java.awt.Font("Dialog", 0, 11));
    jlblCRC.setBorder(border4);
    jlblCRC.setOpaque(true);
    jlblCRC.setText("CRC");
    jlblCRC.setBounds(new Rectangle(491, 30, 34, 21));

    jtxfConselhoEstado.setText("");
    jtxfConselhoEstado.setBounds(new Rectangle(527, 31, 36, 21));

    jtxfRegistro.setText("");
    jtxfRegistro.setBounds(new Rectangle(569, 32, 73, 21));

    jtxaTermoDeAbertura.setBorder(border5);
    jtxaTermoDeAbertura.setText(""); //Termo de Abertura e Encerramento");
    jtxaTermoDeAbertura.setBounds(new Rectangle(23, 261, 674, 151));
    jtxaTermoDeAbertura.setFont(new java.awt.Font("MonoSpaced",0,12));

    strAjuda = "";
    //..........................................................
    jscrollpps.setBorder(BorderFactory.createLineBorder(Color.black));
    jscrollpps.setBounds(new Rectangle(23, 261, 674, 151));   
    jscrollpps.setFocusable(false);
    //..........................................................


    jPanel1.add(jtxfDataPorExtenso, null);
    jPanel1.add(jlblDataPorExtenso, null);
    jPanel1.add(jcmbxLinhasPorPagina, null);
    jPanel1.add(jlblLinhasPorPagina, null);
    jPanel1.add(jlblDiarioNumero, null);
    jPanel1.add(jlblPaginaInicial, null);
    jPanel1.add(jlblFolhas, null);
    jPanel1.add(jtxfFolhas, null);
    jPanel1.add(jtxfPaginaInicial, null);
    jPanel1.add(jtxfDiarioNumero, null);
    jPanel1.add(jbtnOkLinhas, null);
    contentPane.add(jpanContabilista, null);
    contentPane.add(jbtnGerarRelatorio, null);
    contentPane.add(jbtnSalvarTexto, null);
    contentPane.add(jbtnRecuperarTexto, null);
    contentPane.add(jbtnImpressoraMatricial, null);
    contentPane.add(jbtnImpressoraGrafica, null);
    contentPane.add(jbtnAjuda, null);
    contentPane.add(jpnlAcentosNoTextoBasico, null);
    jpnlAcentosNoTextoBasico.add(jrbtnSemAcentos, null);
    jpnlAcentosNoTextoBasico.add(jrbtnComAcentos, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jPanel1, null);
    jpanContabilista.add(jlblNome, null);
    jpanContabilista.add(jtxfNome, null);
    jpanContabilista.add(jrbtnContador, null);
    jpanContabilista.add(jlblCRC, null);
    jpanContabilista.add(jtxfConselhoEstado, null);
    jpanContabilista.add(jtxfRegistro, null);
    jpanContabilista.add(jlblRegistro, null);
    jpanContabilista.add(jlblConselho, null);
    jpanContabilista.add(jrbtnTecnico, null);
    contentPane.add(jtxaTermoDeAbertura, null);
    contentPane.add(jListFonte, null);
    contentPane.add(jlblFonte, null);

    //...................................
    //jtxaTermoDeAbertura
    contentPane.add(jscrollpps, null);
    jscrollpps.getViewport().setBackground(jtxaTermoDeAbertura.getBackground());
    jscrollpps.getViewport().add(jtxaTermoDeAbertura); 
    //...................................


    //.......................................
    //this.setVisible(true);

    //jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    //{
    //  public void actionPerformed(ActionEvent ev)
    //  {
    //    dispose();  //System.exit(0);
    //  }
    //});
    //.......................................
    //........................................
                    // F1
    jbtnAjuda.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         ajuda();
      }
    });
    //.......................................
                 // F3
    jbtnOkLinhas.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        oKLinhas();
      }
    });
    //........................................    
                 // F4
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar(); 
        //dispose();  //System.exit(0);
      }
    });
    //.......................................
              // F6
    jbtnSalvarTexto.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         salvarTexto();
      }
    });
    //.......................................
           // F7
    jbtnRecuperarTexto.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        recuperarTexto();
      }
    });
    //.......................................
           // F8
    jbtnGerarRelatorio.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        gerarRelatorioEmArquivo();
      }
    });
    //.......................................
          // F9
    jbtnImpressoraMatricial.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        impressoraMatricial();
      }
    });
    //.......................................
        // F10
    jbtnImpressoraGrafica.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
         impressoraGrafica();
      }
    });
    //----------------------------------------------------------
    this.setVisible(true); 

  } //Fim INit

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
          RelatorioTermoDeAberturaGui d = new RelatorioTermoDeAberturaGui(f, "Relatorio Termo De Abertura",
                                  "Versao JDialog", con); //"Teste");  
       }
    });
     f.pack();
     f.setVisible(true);
    //.........................................
      //RelatorioTermoDeAberturaGui frame = new RelatorioTermoDeAberturaGui();
      //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      //frame.setVisible(true);
  }

  //============================================================================

/*
  jrbtnSemAcentos
  jrbtnComAcentos
  jrbtnTecnico
  jrbtnContador

  jbtnGerarRelatorio      F8
  jbtnSalvarTexto         F6
  jbtnRecuperarTexto      F7
  jbtnImpressoraMatricial F9
  jbtnImpressoraGrafica   F10
  jbtnAjuda               F1
  jbtnVoltar              F4
  jbtnOkLinhas            F3

  jtxaTermoDeAbertura
  jcmbxLinhasPorPagina


  .jtxfFolhas
  .jtxfPaginaInicial
  .jtxfDiarioNumero
  .jtxfDataPorExtenso
  .jtxfNome
  .jtxfConselhoEstado
  .jtxfRegistro


*/
  
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 

       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
         if(aComponent.equals(jtxfFolhas))
         {
            return jtxfPaginaInicial;
         } 

         if(aComponent.equals(jtxfPaginaInicial)) 
         {
            return jtxfDiarioNumero;
         }

         if(aComponent.equals(jtxfDiarioNumero)) 
         {
            return jtxfDataPorExtenso;
         }
         if(aComponent.equals(jtxfDataPorExtenso)) 
         {
            return jtxfNome;
         }
         if(aComponent.equals(jtxfNome)) 
         {
            return jtxfConselhoEstado;
         }
         if(aComponent.equals(jtxfConselhoEstado)) 
         {
            return jtxfRegistro;
         }
         if(aComponent.equals(jtxfRegistro)) 
         {
            return RelatorioTermoDeAberturaGui.this;
         }
        if(
             aComponent.equals(jtxaTermoDeAbertura)     ||
             aComponent.equals(jcmbxLinhasPorPagina)    ||
             aComponent.equals(jbtnAjuda)               || // F1
             aComponent.equals(jbtnOkLinhas)            || // F3
             aComponent.equals(jbtnVoltar)              || // F4
             aComponent.equals(jbtnSalvarTexto)         || // F6
             aComponent.equals(jbtnRecuperarTexto)      || // F7
             aComponent.equals(jbtnGerarRelatorio)      || // F8
             aComponent.equals(jbtnImpressoraMatricial) || // F9
             aComponent.equals(jbtnImpressoraGrafica)   || // F10
             aComponent.equals(jrbtnSemAcentos)         ||
             aComponent.equals(jrbtnComAcentos)         ||
             aComponent.equals(jrbtnTecnico)            ||
             aComponent.equals(jrbtnContador)           //||
          )
        {
           return RelatorioTermoDeAberturaGui.this;
        } 
        return RelatorioTermoDeAberturaGui.this;
     } 

/*
  jrbtnSemAcentos
  jrbtnComAcentos
  jrbtnTecnico
  jrbtnContador

  jbtnGerarRelatorio      F8
  jbtnSalvarTexto         F6
  jbtnRecuperarTexto      F7
  jbtnImpressoraMatricial F9
  jbtnImpressoraGrafica   F10
  jbtnAjuda               F1
  jbtnVoltar              F4
  jbtnOkLinhas            F3

  jtxfFolhas
  jtxfPaginaInicial
  jtxfDiarioNumero
  jtxfDataPorExtenso
  jtxfNome
  jtxfConselhoEstado
  jtxfRegistro

  jtxaTermoDeAbertura

  jcmbxLinhasPorPagina


  >jrbtnSemAcentos
  >jrbtnComAcentos
  >jrbtnTecnico
  >jrbtnContador

  >jbtnGerarRelatorio      F8
  >jbtnSalvarTexto         F6
  >jbtnRecuperarTexto      F7
  >jbtnImpressoraMatricial F9
  >jbtnImpressoraGrafica   F10
  >jbtnAjuda               F1
  >jbtnVoltar              F4
  >jbtnOkLinhas            F3

  >jtxaTermoDeAbertura
  >jcmbxLinhasPorPagina
*/



     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
         if(aComponent.equals(jtxfFolhas))
         {
            return RelatorioTermoDeAberturaGui.this;
         } 

         if(aComponent.equals(jtxfPaginaInicial)) 
         {
            return jtxfFolhas;
         }

         if(aComponent.equals(jtxfDiarioNumero)) 
         {
            return jtxfPaginaInicial;
         }
         if(aComponent.equals(jtxfDataPorExtenso)) 
         {
            return jtxfDiarioNumero;
         }
         if(aComponent.equals(jtxfNome)) 
         {
            return jtxfDataPorExtenso;
         }
         if(aComponent.equals(jtxfConselhoEstado)) 
         {
            return jtxfNome;
         }
         if(aComponent.equals(jtxfRegistro)) 
         {
            return jtxfConselhoEstado;
         }
        if(
             aComponent.equals(jtxaTermoDeAbertura)     ||
             aComponent.equals(jcmbxLinhasPorPagina)    ||
             aComponent.equals(jbtnAjuda)               || // F1
             aComponent.equals(jbtnOkLinhas)            || // F3
             aComponent.equals(jbtnVoltar)              || // F4
             aComponent.equals(jbtnSalvarTexto)         || // F6
             aComponent.equals(jbtnRecuperarTexto)      || // F7
             aComponent.equals(jbtnGerarRelatorio)      || // F8
             aComponent.equals(jbtnImpressoraMatricial) || // F9
             aComponent.equals(jbtnImpressoraGrafica)   || // F10
             aComponent.equals(jrbtnSemAcentos)         ||
             aComponent.equals(jrbtnComAcentos)         ||
             aComponent.equals(jrbtnTecnico)            ||
             aComponent.equals(jrbtnContador)           //||
          )
        {
           return RelatorioTermoDeAberturaGui.this;
        } 
        return RelatorioTermoDeAberturaGui.this;
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
         return RelatorioTermoDeAberturaGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return jtxfConselhoEstado; 
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
         return jtxfFolhas;
     }

   }

  //=================================================
  //=================================================

  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
      if(     keyCode == KeyEvent.VK_F1)   {ajuda()              ; }
      else if(keyCode == KeyEvent.VK_F2)   {jListFonte.requestFocus() ;jListFonte.setSelectedIndex(0);}
      else if(keyCode == KeyEvent.VK_F3)   {oKLinhas()           ; }
      else if(keyCode == KeyEvent.VK_F4)   {voltar()             ; }
      //else if(keyCode == KeyEvent.VK_F5)   {esvaziar()           ; } //+
      else if(keyCode == KeyEvent.VK_F6)   {salvarTexto()        ; }
      else if(keyCode == KeyEvent.VK_F7)   {recuperarTexto()     ; }
      else if(keyCode == KeyEvent.VK_F8)   {gerarRelatorioEmArquivo()     ; }
      else if(keyCode == KeyEvent.VK_F9)   {impressoraMatricial(); }
      else if(keyCode == KeyEvent.VK_F10)  {impressoraGrafica()  ; }
      else if(keyCode == KeyEvent.VK_F11)  {jtxfFolhas.requestFocus()     ; }
      else if(keyCode == KeyEvent.VK_F12)  {jcmbxLinhasPorPagina.requestFocus()     ; }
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
  //  jbtnAjuda                   F1
  public void ajuda()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F1" );
    if(intStatusAjuda == 0)
    {
      strAjuda = 
      " Sequ�ncia de Opera��es (Clique dentro e use PageUp e PageDown para ler)" + 
      "\n" + "\n"  +
      "  a) Digitar quantidade de folhas do Di�rio" + "\n"  +
      "  b) Digitar a p�gina inicial do Di�rio" + "\n"  +
      "  c) Digitar o n�mero do Di�rio" + "\n"  +
      "  d) Digitar a data por extenso, sem a cidade" + "\n"  +
      "     ou alternativamente, se a data for 31 de dezembro de 2000," + "\n"  +
      "     digite 311200 ou 31/12/00 ou 31/12/2000" + "\n"  +  
      "  e) Digite o Nome do Contabilista" + "\n"  +
      "  f) Assinale a Categoria Profissional (T�cnico ou Contador)" + "\n"  +
      "  g) Digite o Estado do CRC (exemplo: RJ)" + "\n"  +
      "  h) Digite o registro profissional do contabilista" + "\n"  +
      "  i) Escolha Texto B�sico Sem Acentos para futura impress�o em" + "\n"  +
      "     Impressora Matricial, ou Com Acentos, para a Impressora Gr�fica" + "\n"  +
      "  k) Apertar botao [Gerar Relatorio]" + "\n"  +
  "  l) Escolha entre Impressora Matricial e Impressora Gr�fica." + "\n"  +
      "  m) Se a op��o for Impressora Gr�fica, escolha o tamanho da Fonte" + "\n"  +
      "     e a quantidade de Linhas por P�gina e [OK Linhas F3] antes de" + "\n"  +
      "     apertar o bot�o [Impressora Gr�fica F10]" + "\n"  +
      "  n) Se houver problema com a impress�o na impressora matricial, v�" + "\n"  +
      "     at� o prompt de comando (prompt do DOS) e digite" + "\n"  +
      "     copy termaber.txt prn [enter] para imprimir diretamente." + "\n"; 
      intStatusAjuda = 1;
      jtxaTermoDeAbertura.setText(strAjuda);
      jtxfRegistro.requestFocus();
    }
    else
    { 
      strAjuda = "";
      intStatusAjuda = 0; 
      jtxaTermoDeAbertura.setText(strAjuda);
      jtxfFolhas.requestFocus();
    }


  }
  //-------------------------------------------------------------------
  //  jbtnOkLinhas                F3
  public void oKLinhas()
  {
    //...................................................
    int intFolhas = 0;
    bolAtivado = false;

    UCalamGeral calamGeral = new UCalamGeral();

    //---------------------------- Folhas -----------------------
    if(calamGeral.verSeStringSoTemNumeros(jtxfFolhas.getText())== true)
    {
    }
    else
    {
       JOptionPane.showMessageDialog(RelatorioTermoDeAberturaGui.this, "A quantidade de Folhas tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
       bolAtivado = false;
       return;
    }
    intFolhas = Integer.parseInt(jtxfFolhas.getText().trim());
    if(intFolhas <= 0)
    {
      JOptionPane.showMessageDialog(RelatorioTermoDeAberturaGui.this, "Digite a quantidade de Folhas" , "Error", JOptionPane.ERROR_MESSAGE);
      bolAtivado = false;
      return;
    }
    //------------------------ Pagina Inicial ----------------------
    int intPaginaInicial = 0;
    if(calamGeral.verSeStringSoTemNumeros(jtxfPaginaInicial.getText()) == true)
    {
    }
    else
    {
       JOptionPane.showMessageDialog(RelatorioTermoDeAberturaGui.this, "A P�gina Inicial tem que ser um n�mero inteiro maior do que zero" , "Error", JOptionPane.ERROR_MESSAGE);
       bolAtivado = false;
       return;
    }
    intPaginaInicial = Integer.parseInt(jtxfPaginaInicial.getText().trim());
    if(intPaginaInicial <= 0)
    {
      JOptionPane.showMessageDialog(RelatorioTermoDeAberturaGui.this, "Digite a P�gina Inicial" , "Erro", JOptionPane.ERROR_MESSAGE);
      bolAtivado = false;
      return;
    }
    //------------------------ Diario Numero ----------------------
    int intDiarioNumero = 0;
    if(calamGeral.verSeStringSoTemNumeros(jtxfDiarioNumero.getText()) == true)
    {
    }
    else
    {
       JOptionPane.showMessageDialog(RelatorioTermoDeAberturaGui.this, "A O N�mero do Di�rio tem que ser um n�mero inteiro maior do que zero" , "Erro", JOptionPane.ERROR_MESSAGE);
       bolAtivado = false;
       return;
    }
    intDiarioNumero = Integer.parseInt(jtxfDiarioNumero.getText().trim());
    if(intDiarioNumero <= 0)
    {
      JOptionPane.showMessageDialog(RelatorioTermoDeAberturaGui.this, "Digite o N�mero do Di�rio" , "Erro", JOptionPane.ERROR_MESSAGE);
      bolAtivado = false;
      return;
    }
    //----------------------- Data por extenso ---------------------
    String strDataPorExtenso    = "";
    int    intLenDataPorExtenso =  0;
    int    intErro              =  0;
    String strErro              = "";
 
    strDataPorExtenso = jtxfDataPorExtenso.getText().trim();
    intLenDataPorExtenso = strDataPorExtenso.length();
    if(intLenDataPorExtenso <= 10)
    {
      strDataPorExtenso = calamGeral.ajeitarData(strDataPorExtenso);
      intErro = calamGeral.conferirFormatoDeData(strDataPorExtenso);
      if(intErro > 0)
      {
         JOptionPane.showMessageDialog(RelatorioTermoDeAberturaGui.this, "A Data digitada de forma errada" , "Erro", JOptionPane.ERROR_MESSAGE);
         bolAtivado = false;
         return;
      }
      strDataPorExtenso = calamGeral.converterDataParaExtenso(strDataPorExtenso);
      jtxfDataPorExtenso.setText(strDataPorExtenso);
    }
    else
    {
      strErro = calamGeral.conferirDataPorExtenso(strDataPorExtenso.trim());
      //JOptionPane.showMessageDialog(RelatorioTermoDeAberturaGui.this, "strErro: " + strErro);

      if(strErro.trim().substring(0,1).equals("-"))
      {
         JOptionPane.showMessageDialog(RelatorioTermoDeAberturaGui.this, "A Data digitada de forma errada" , "Erro", JOptionPane.ERROR_MESSAGE);
         bolAtivado = false;
         return;
      }
    }

    //------------------------ Linhas por P�gina --------------------
    strMaxLinhas = jcmbxLinhasPorPagina.getSelectedItem().toString();
    if(strMaxLinhas.trim().equals("") )
    {
       JOptionPane.showMessageDialog(RelatorioTermoDeAberturaGui.this, "Campo Linhas por P�gina vazio\nSelecione a quantidade de Linhas por P�gina;\nSe digitar valor diferente de 60 ou 96\naperte Enter" , "Erro", JOptionPane.ERROR_MESSAGE);
       bolAtivado = false;
       return;
    }    
    if(calamGeral.verSeStringSoTemNumeros(jcmbxLinhasPorPagina.getSelectedItem().toString()) == true)
    {
      intMaxLinhas =  Integer.parseInt(strMaxLinhas); 
      if(intMaxLinhas < 1)
      {
         JOptionPane.showMessageDialog(RelatorioTermoDeAberturaGui.this, "A quantidade de Linhas por P�gina tem que ser maior do que zero" , "Erro", JOptionPane.ERROR_MESSAGE);
         bolAtivado = false;
         return;
      }
      JOptionPane.showMessageDialog(RelatorioTermoDeAberturaGui.this, jcmbxLinhasPorPagina.getSelectedItem().toString() + " linhas\nSe voc� digitou um valor diferente, aperte Enter depois de digitar");
    }
    else
    {
       JOptionPane.showMessageDialog(RelatorioTermoDeAberturaGui.this, "Selecione a quantidade de Linhas por P�gina;\nSe digitar valor diferente de 60 ou 96\naperte Enter" , "Erro", JOptionPane.ERROR_MESSAGE);
       bolAtivado = false;
       return;
    }
    //...................................................

    intMaxLinhasNaoOK = 1;

    //...................................................
    bolAtivado = true;

  }
  //-------------------------------------------------------------------
  //  jbtnVoltar               F4
  public void voltar()
  {
    dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //  esvaziar                    F5
  public void esvaziar()
  {
    JOptionPane.showMessageDialog(null,"Apertou F5" );
  }
  //-------------------------------------------------------------------  
  //  jbtnSalvarTexto             F6
  public void salvarTexto()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F6" );
     int intQuantidadeDeLinhas = 0;
     if(jtxaTermoDeAbertura.getText().trim().equals(""))   
     {
        JOptionPane.showMessageDialog(null,"N�o h� Texto para Salvar" ); 
        return;
     }
     else
     {
        intQuantidadeDeLinhas = jtxaTermoDeAbertura.getLineCount();
        //JOptionPane.showMessageDialog(null,"Quantidade de Linhas " + intQuantidadeDeLinhas);      
     }
     //---------------------- Abrir arquivo de saida ---------------------     
     FileOutputStream fout;
     int    intCaractereExportar = 0;
     String strLinhaExportar     = "";

     try
     {
       fout = new FileOutputStream("TermAber.txt");
     }
     catch(FileNotFoundException e)
     {
       //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
       JOptionPane.showMessageDialog(null,"221 Erro ao abrir arquivo de saida TermAber.txt");
       return;
     }
     //......................................................

     strLinhaExportar = jtxaTermoDeAbertura.getText();

     try
     {
       for(int intK = 0; intK < strLinhaExportar.length(); intK++)
       {
          intCaractereExportar = strLinhaExportar.charAt(intK); //, intK+1) ;
          fout.write(intCaractereExportar);
       }
     }         
     catch(IOException e)
     {
        System.out.println("Erro de Arquivo de Saida");
     }
     //---------------------------------------------------------------
     try
     {
      fout.close();
     }
     catch(Exception e)
     {
       System.out.println("erro ao fechar arquivo TermAber.txt");
     }
     //------------------------------------------------------------

  }
  //-------------------------------------------------------------------  
  //  jbtnRecuperarTexto          F7
  public void recuperarTexto()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F7" );
    String strLinha = "";
    int intI        = 0;

    UCalamGeral  calamgeral  = new UCalamGeral();
    UPlanoContas planoContas = new UPlanoContas();

    jtxaTermoDeAbertura.setText("");
    //--------------------------------------------------------
    //conn = con;
    if(conn == null)
    try 
    {
      ativarConexaoFirebirdLancamentos();
    }  //Fim Try
    catch(Exception ex) 
    {
      ex.printStackTrace();
    }
    //--------------------------------------------------------
    byte buff[] = new byte[1];
    try 
    {
      InputStream fileIn = new FileInputStream("TermAber.txt");
      while(( intI =  fileIn.read(buff)) != -1)
      {
        String strCaractere = new String(buff);
        if(strCaractere.equals("\n") == true)
        {
          strLinha += strCaractere;
          jtxaTermoDeAbertura.append(strLinha);
          //..........................................
          strLinha = "";
        }
        else
        {
          strLinha += strCaractere;
        }
      }
    }
    catch(FileNotFoundException e) 
    {
    }
    catch(IOException e) 
    {
    }
    //------------------------------

    
  }
  //-------------------------------------------------------------------  
  //  jbtnGerarRelatorio          F8
  public void gerarRelatorioEmArquivo()
  {
    int intErro = 0;
    intTipoImpressao = 1;
    intErro =  gerarRelatorio();
    if(intErro > 0)
    {
      return;
    }
    recuperarTexto();
  }
  //---------------------------------------------------
  public int gerarRelatorio()
  {
    int intErro = 0;
    if(bolAtivado == false)
    {
      JOptionPane.showMessageDialog(RelatorioTermoDeAberturaGui.this, "Faltou apertar o bot�o [OK Linhas F3]" , "Error", JOptionPane.ERROR_MESSAGE);
      return 800;
    }
    if(intMaxLinhasNaoOK == 0)
    {
      JOptionPane.showMessageDialog(null,"Digite ou selecione o n�mero de Linhas por P�gina\ne a seguir aperte o bot�o [OK Linhas F3]");
      return 800;
    }
    //---------------------------------------------------
    if(intMaxLinhas < 1)
    {
      JOptionPane.showMessageDialog(null,"N�o pode ser Zero linhas" );
      return 800;
    }
    //----------------------------------------------
    int intAcentos   = 0;
    int intCategoria = 0;

    String strChoiceAcentos = groupAcentos.getSelection().getActionCommand();
    if(strChoiceAcentos.equals("comacento") == true)
    {
      intAcentos    = 1;   
    } 
    if(strChoiceAcentos.equals("semacento") == true)
    {
      intAcentos    = 0; 
      //strLinhaDeFiltragem = strLinhaDeFiltragem + " and (saldinicdeb > 0 or saldiniccred > 0 or movdeb > 0 or movcred > 0 or saldfindeb > 0 or saldfincred > 0) ";  
    } 
    //strLinhaDeFiltragem = strLinhaDeFiltragem + " order by codigodeclassificacao";

    //---------------- Categoria ----------------------------------
    String strChoiceCategoria = groupCategoria.getSelection().getActionCommand();
    if(strChoiceCategoria.equals("tecnico") == true)
    {
      intCategoria = 0;
    } 
    if(strChoiceCategoria.equals("contador") == true)
    {
      intCategoria = 1;
    } 
    //---------------------- nome contabilista em branco -------
    if(jtxfNome.getText().trim().equals(""))
    {
       JOptionPane.showMessageDialog(null,"O nome de Contabilista n�o pode ficar em branco");
       return 800;
    }
    //---------------------- estado maiusculas -----------------
    String strEstadoDoCRC = "";
    strEstadoDoCRC = jtxfConselhoEstado.getText().trim();
    if(strEstadoDoCRC.length() < 2)
    {
       JOptionPane.showMessageDialog(null,"A sigla do Estado referente ao CRC tem que ter dois caracteres");
       return 800;
    }

    if(strEstadoDoCRC.length() > 2)
    {
      strEstadoDoCRC = strEstadoDoCRC.substring(0,2);
    }
    strEstadoDoCRC = strEstadoDoCRC.toUpperCase();
    jtxfConselhoEstado.setText(strEstadoDoCRC);
    
    //----------- Registro no CRC em branco --------
    if(jtxfRegistro.getText().trim().equals(""))
    {
       JOptionPane.showMessageDialog(null,"O registro de Contabilista no CRC n�o pode ficar em branco");
       return 800;
    }
    //----------------------------------------------
    String strFonte = "";
    strFonte = (String)jListFonte.getSelectedValue(); 
    //JOptionPane.showMessageDialog(null,"Fonte " + strFonte);

    //-----------------------------------------------
    // Dados a serem remetidos para processamento:
    //
    // Connection
    // intTipoImpressao : 1 - gera arquivo *.txt; 2 - matricial; 3 - grafica
    // Folhas
    // Pagina Inicial
    // Diario Numero
    // Data por extenso
    // Linhas por pagina
    // Fonte
    // Acentos com/sem
    // Nome do Contabilista
    // Categoria tecnico/contador
    // Estado do CRC
    // Registro no CRC

    jtxaTermoDeAbertura.setText("");    

    //jtxaTermoDeAbertura.append("Tipo de Impressao:    " + Integer.toString(intTipoImpressao)  + "\n");
    //jtxaTermoDeAbertura.append("Folhas:               " + jtxfFolhas.getText().trim()         + "\n");
    //jtxaTermoDeAbertura.append("Pagina Inicial:       " + jtxfPaginaInicial.getText().trim()  + "\n");
    //jtxaTermoDeAbertura.append("Diario Numero:        " + jtxfDiarioNumero.getText().trim()   + "\n");
    //jtxaTermoDeAbertura.append("Data por extenso:     " + jtxfDataPorExtenso.getText().trim() + "\n");
    //jtxaTermoDeAbertura.append("Linhas por pagina:    " + Integer.toString(intMaxLinhas)      + "\n");
    //jtxaTermoDeAbertura.append("Fonte:                " + strFonte                            + "\n");
    //jtxaTermoDeAbertura.append("Acentos com/sem:      " + Integer.toString(intAcentos)        + "\n");
    //jtxaTermoDeAbertura.append("Nome do Contabilista: " + jtxfNome.getText().trim()           + "\n");
    //jtxaTermoDeAbertura.append("Categoria:            " + intCategoria                        + "\n"); 
    //jtxaTermoDeAbertura.append("Estado do CRC:        " + jtxfConselhoEstado.getText().trim() + "\n"); 
    //jtxaTermoDeAbertura.append("Registro no CRC:      " + jtxfRegistro.getText().trim()       + "\n");

    UTermoAbertura termoabertura = new UTermoAbertura();

    intErro = 0;
    switch(intTipoImpressao)
    {
      case 1:
        intErro = termoabertura.gerarTextoDoTermo(
          conn,
          Integer.toString(intTipoImpressao) , //strTipoImpressao,
          jtxfFolhas.getText().trim()        , //strFolhas,
          jtxfPaginaInicial.getText().trim() , //strPaginaInicial,
          jtxfDiarioNumero.getText().trim()  , //strDiarioNumero,
          jtxfDataPorExtenso.getText().trim(), //strDataPorExtenso,
          Integer.toString(intMaxLinhas)     , //strMaxLinhas,
          strFonte                           ,
          Integer.toString(intAcentos)       , //strAcentos,
          jtxfNome.getText().trim()          , //strNome,
          Integer.toString(intCategoria)     , //strCategoria,
          jtxfConselhoEstado.getText().trim(), //strConselhoEstado,
          jtxfRegistro.getText().trim()        //strRegistroCRC
          );
        break;
      case 2:
        PrinterParaArquivoTermo termoaberturaMatrix = new PrinterParaArquivoTermo();

        try
        {
          termoaberturaMatrix.gerarTextoDoTermo(
             conn       ,
             Integer.toString(intTipoImpressao) , //"1"         , 
             jtxfFolhas.getText().trim()        , //"100"       , //String strFolhas,
             jtxfPaginaInicial.getText().trim() , //"2"         , //String strPaginaInicial,
             jtxfDiarioNumero.getText().trim()  , //"3"         , //String strDiarioNumero,
             jtxfDataPorExtenso.getText().trim(), //"31 de agosto de 2000", //String strDataPorExtenso,
             Integer.toString(intMaxLinhas)     , //"60"        , //String strMaxLinhas,
             strFonte                           , //"12"        ,
             Integer.toString(intAcentos)       , //"0"         , //String strAcentos,
             jtxfNome.getText().trim()          , //"Otto Fuchshuber", //String strNome,
             Integer.toString(intCategoria)     , //Integer.toString(intCategoria)     , //strCategoria,"0"         , //String strCategoria,
             jtxfConselhoEstado.getText().trim(), //"RJ"        , //String strConselhoEstado,
             jtxfRegistro.getText().trim()      , //"011.015-53"  //String strRegistroCRC
             "TermAber.txt"
             );

          //   conec       ,
          //   "1"         , 
          //   "100"       , //String strFolhas,
          //   "2"         , //String strPaginaInicial,
          //   "3"         , //String strDiarioNumero,
          //   "31 de agosto de 2000", //String strDataPorExtenso,
          //   "60"        , //String strMaxLinhas,
          //   "12"        ,
          //   "0"         , //String strAcentos,
          //   "Otto Fuchshuber", //String strNome,
          //   "0"         , //String strCategoria,
          //   "RJ"        , //String strConselhoEstado,
          //   "011.015-53", //String strRegistroCRC
          //   "TermAber.txt"
          // );
     

 
     }
     catch(Exception ex)
     {
       ex.printStackTrace();
     }


        break;
      case 3:
//=============================================================================

       ImprimeTermoGrafica termoaberturaGrf = new ImprimeTermoGrafica();

/*
.          conn,
.          Integer.toString(intTipoImpressao) , //strTipoImpressao,
.          jtxfFolhas.getText().trim()        , //strFolhas,
.          jtxfPaginaInicial.getText().trim() , //strPaginaInicial,
.          jtxfDiarioNumero.getText().trim()  , //strDiarioNumero,
.          jtxfDataPorExtenso.getText().trim(), //strDataPorExtenso,
.          Integer.toString(intMaxLinhas)     , //strMaxLinhas,
.          strFonte                           ,
.          Integer.toString(intAcentos)       , //strAcentos,
.          jtxfNome.getText().trim()          , //strNome,
.          Integer.toString(intCategoria)     , //strCategoria,
.          jtxfConselhoEstado.getText().trim(), //strConselhoEstado,
.          jtxfRegistro.getText().trim()        //strRegistroCRC
*/ 
       termoaberturaGrf.printTermo(
          conn       ,
          Integer.toString(intTipoImpressao) , //"1"         , 
          jtxfFolhas.getText().trim()        , //"100"       , //String strFolhas,
          jtxfPaginaInicial.getText().trim() , //"2"         , //String strPaginaInicial,
          jtxfDiarioNumero.getText().trim()  , //"3"         , //String strDiarioNumero,
          jtxfDataPorExtenso.getText().trim(), //"31 de agosto de 2000", //String strDataPorExtenso,
          Integer.toString(intMaxLinhas)     , //"60"        , //String strMaxLinhas,
          strFonte                           , //"12"        ,
          Integer.toString(intAcentos)       , //"0"         , //String strAcentos,
          jtxfNome.getText().trim()          , //"Otto Fuchshuber", //String strNome,
          Integer.toString(intCategoria)     , //Integer.toString(intCategoria)     , //strCategoria,"0"         , //String strCategoria,
          jtxfConselhoEstado.getText().trim(), //"RJ"        , //String strConselhoEstado,
          jtxfRegistro.getText().trim()        //"011.015-53"  //String strRegistroCRC
          );





//=============================================================================

        break;
    }
    //----------------------------------------------------------------
    bolAtivado = false;
    return intErro;

  } //Fim gerarRelatorio
  //-------------------------------------------------------------------  
  //  jbtnImpressoraMatricial     F9
  public void impressoraMatricial()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F9" );
    intTipoImpressao = 2; // 1 - colocar na tela; 2 - matricial; 3 - grafica
    if(intMaxLinhas == 60)
    {
    }
    else
    {
      JOptionPane.showMessageDialog(null,"A impressora Matricial exige 60 linhas por p�gina" );
      return;
    }
    if(gerarRelatorio() > 0)
    {
       return;   
    }
  }
  //-------------------------------------------------------------------  
  //  jbtnImpressoraGrafica       F10
  public void impressoraGrafica()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F10" );
    intTipoImpressao = 3; // 1 - colocar na tela; 2 - matricial; 3 - grafica
    if(gerarRelatorio() > 0)
    {
       return;   
    }
  }
  //-------------------------------------------------------------------  


  //==================== Alt+X =============================
//  jrbtnSemAcentos
//  jrbtnComAcentos
//  jrbtnTecnico
//  jrbtnContador

  //------------------------------------------------
  //  jrbtnSemAcentos  Alt+S
  public class TextoSemAcentos extends AbstractAction 
  {
    public TextoSemAcentos() 
    {
      putValue(NAME, "Sem Acentos");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_S));
    }
    public void actionPerformed(ActionEvent ae) 
    {    
      //JOptionPane.showMessageDialog(null, "Apertou Alt+T");
    }
  }
  //--------------------------------------------------------
  //  jrbtnComAcentos  Alt+A
  public class TextoComAcentos extends AbstractAction 
  {
    public TextoComAcentos() 
    {
      putValue(NAME, "Com Acentos");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_A));
    }
    public void actionPerformed(ActionEvent ae) 
    {    
      //JOptionPane.showMessageDialog(null, "Apertou Alt+T");
    }
  }
  //--------------------------------------------------
  // jrbtnTecnico Alt+T
  public class TecnicoEmContabilidade extends AbstractAction 
  {
    public TecnicoEmContabilidade() 
    {
      putValue(NAME, "T�cnico");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_T));
    }
    public void actionPerformed(ActionEvent ae) 
    {    
      //JOptionPane.showMessageDialog(null, "Apertou Alt+C");
    }
  }
  //--------------------------------------------------

  //--------------------------------------------------
  // jrbtnContador Alt+C
  public class Contador extends AbstractAction 
  {
    public Contador() 
    {
      putValue(NAME, "Contador");
      putValue(MNEMONIC_KEY, new Integer(KeyEvent.VK_C));
    }
    public void actionPerformed(ActionEvent ae) 
    {    
      //JOptionPane.showMessageDialog(null, "Apertou Alt+C");
    }
  }
  //--------------------------------------------------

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
//