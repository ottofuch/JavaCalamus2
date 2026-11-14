package javacalamusteste;

// ExportarLancamentosGui 01-12-2004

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
//..............................



/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class ExportarLancamentosGui extends JFrame 
{
  JPanel contentPane;
  JPanel jpnlExportarLancamentos = new JPanel();
  JPanel jpnlCodigoNaoPrimeiraFormula = new JPanel();
  JPanel jpnlDataInicialEFinal = new JPanel();
  JPanel jpnlSomas = new JPanel();
  Border border1;
  TitledBorder titledBorder1;
  JButton jbtnTodaTabela = new JButton();
  JButton jbtnDeUmPeriodo = new JButton();
  JButton jbtnDeUmLancamentoMultiplo = new JButton();
  Border border3;
  TitledBorder titledBorder3;
  JLabel jlblPrimeiraFormula = new JLabel();
  JTextField jtxfProcurarCNPF = new JTextField();
  JButton jbtnAcharCNPF = new JButton();
  JButton jbtnVoltar = new JButton();
  Border border4;
  TitledBorder titledBorder4;
  JLabel jlblDataInicial = new JLabel();
  JTextField jtxfDataInicial = new JTextField();
  JTextField jtxfDataFinal = new JTextField();
  JLabel jlblDataFinal = new JLabel();
  JButton jbtnAtivarPeriodo = new JButton();
  Border border5;
  TitledBorder titledBorder5;
  JLabel jlblTotalDebito = new JLabel();
  JLabel jlblTotalCreditos = new JLabel();
  JTextField jtxfTotalDebitos = new JTextField();
  JTextField jtxfTotalCreditos = new JTextField();

  int intStatus = 0; // 0 = inativo; 1 = CNPF; 2 = De um Periodo

  Connection conn = null;
  String strConsultaSQL = "";

  static MyOwnFocusTraversalPolicy newPolicy; 

  //===========================================
  public ExportarLancamentosGui() 
  {
    executarExportarLancamentosGui(conn); 
  }
  //--------------------------------------------
  public ExportarLancamentosGui(Connection con) 
  {
    conn = con;
    executarExportarLancamentosGui(conn); 
  }
  //--------------------------------------------
  public void executarExportarLancamentosGui(Connection con) 
  {
    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    newPolicy = new MyOwnFocusTraversalPolicy();

    KeyHandler listener = new KeyHandler();
    this.addKeyListener(listener);
    this.setFocusable(true);

    try 
    {
      jbInit();
      if(conn == null)
       {
         //...............................................................
         try 
         {
            ConectarFirebird fireBird  = new ConectarFirebird();
            conn = fireBird.abrirBD();

            if(conn == null)
            {
              System.out.println("1. GerarDadosBasicosGui conec igual null");
            }

            else
            {
              System.out.println("2. GerarDadosBasicosGui conec NOT igual null");
            }
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
       } 
       else
       {
         System.out.println("GerarDadosBasicosGui conn diferente de null");
       }  //fim if..else
       //.................................................

       Set forwardKeys = getFocusTraversalKeys( KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS);
       Set newForwardKeys = new HashSet(forwardKeys);
       newForwardKeys.add(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
       setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, newForwardKeys);

       this.setFocusTraversalPolicy(newPolicy);
       //.................................................


    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  }


  //============================================

  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();

    border1 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder1 = new TitledBorder(border1, " Exportar Lan�amentos ");
    titledBorder1 = new TitledBorder(border1, " Exportar Lan�amentos ",0,0,new java.awt.Font("Dialog", 0, 11)); 

//    border2 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//    titledBorder2 = new TitledBorder(border2, " Exportar da Tabela ");

    border3 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder3 = new TitledBorder(border3, " C�digo N�o");
    titledBorder3 = new TitledBorder(border3, " C�digo N�o ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border4 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder4 = new TitledBorder(border4, " Datas Inicial e Final ");
    titledBorder4 = new TitledBorder(border4, " Datas Inicial e Final ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    border5 = BorderFactory.createEtchedBorder(Color.white,new Color(148, 145, 140));
//  titledBorder5 = new TitledBorder(border5, " Somas ");
    titledBorder5 = new TitledBorder(border5, " Somas ",0,0,new java.awt.Font("Dialog", 0, 11)); 

    contentPane.setLayout(null);

    this.setSize(new Dimension(702, 384));
    this.setTitle("Exportar Lan�amentos  01-12-2004");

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


    jpnlExportarLancamentos.setBackground(new Color(105, 144, 146));
    jpnlExportarLancamentos.setBorder(titledBorder1);
    jpnlExportarLancamentos.setBounds(new Rectangle(32, 40, 241, 176));
    jpnlExportarLancamentos.setLayout(null);
    jpnlCodigoNaoPrimeiraFormula.setBackground(Color.cyan);
    jpnlCodigoNaoPrimeiraFormula.setBorder(titledBorder3);  //42        
    jpnlCodigoNaoPrimeiraFormula.setBounds(new Rectangle(279, 40, 190, 176));     //279, 42, 190, 74)); //281, 126, 189, 148));
    jpnlCodigoNaoPrimeiraFormula.setLayout(null);
    jpnlDataInicialEFinal.setBackground(Color.magenta);
    jpnlDataInicialEFinal.setBorder(titledBorder4);  //38
    jpnlDataInicialEFinal.setBounds(new Rectangle(480, 40, 180, 176)); //159));
    jpnlDataInicialEFinal.setLayout(null);
    jpnlSomas.setBorder(titledBorder5);
    jpnlSomas.setBounds(new Rectangle(29, 233, 244, 81));
    jpnlSomas.setLayout(null);

    jbtnTodaTabela.setBounds(new Rectangle(19, 26, 199, 30));
    jbtnTodaTabela.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnTodaTabela.setMargin(new Insets(2, 1, 2, 1));
    jbtnTodaTabela.setText("Toda Tabela F2");
    jbtnTodaTabela.setFocusable(false);
    jbtnTodaTabela.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnDeUmPeriodo.setBounds(new Rectangle(18, 72, 199, 29));
    jbtnDeUmPeriodo.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnDeUmPeriodo.setMargin(new Insets(2, 1, 2, 1));
    jbtnDeUmPeriodo.setText("De um Per�odo F3");
    jbtnDeUmPeriodo.setFocusable(false);
    jbtnDeUmPeriodo.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnDeUmLancamentoMultiplo.setBounds(new Rectangle(20, 116, 200, 30));
    jbtnDeUmLancamentoMultiplo.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnDeUmLancamentoMultiplo.setMargin(new Insets(2, 1, 2, 1));
    jbtnDeUmLancamentoMultiplo.setText(" De um Lan�amento M�ltiplo F5");
    jbtnDeUmLancamentoMultiplo.setFocusable(false);
    jbtnDeUmLancamentoMultiplo.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblPrimeiraFormula.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblPrimeiraFormula.setText("Primeira F�rmula F12");
    jlblPrimeiraFormula.setBounds(new Rectangle(13, 19, 120, 15));
    jlblPrimeiraFormula.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfProcurarCNPF.setText("");
    jtxfProcurarCNPF.setBounds(new Rectangle(47, 56, 66, 21));
    jtxfProcurarCNPF.setFocusable(true);


    jbtnAcharCNPF.setBounds(new Rectangle(22, 99, 117, 25));
    jbtnAcharCNPF.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnAcharCNPF.setMargin(new Insets(2, 1, 2, 1));
    jbtnAcharCNPF.setText("Achar CNPF F7");
    jbtnAcharCNPF.setFocusable(false);
    jbtnAcharCNPF.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnVoltar.setBounds(new Rectangle(535, 242, 78, 28));
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnVoltar.setMargin(new Insets(2, 1, 2, 1));
    jbtnVoltar.setText("Voltar F4");
    jbtnVoltar.setFocusable(false);
    jbtnVoltar.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblDataInicial.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblDataInicial.setText("Data Inicial F11");
    jlblDataInicial.setBounds(new Rectangle(16, 22, 116, 15));
    jlblDataInicial.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfDataInicial.setText("");
    jtxfDataInicial.setBounds(new Rectangle(37, 41, 96, 21));

    jtxfDataFinal.setText("");
    jtxfDataFinal.setBounds(new Rectangle(37, 82, 95, 21));

    jlblDataFinal.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblDataFinal.setText("Data Final");
    jlblDataFinal.setBounds(new Rectangle(16, 67, 113, 15));
    jlblDataFinal.setFont(new java.awt.Font("Dialog", 0, 11));

    jbtnAtivarPeriodo.setBounds(new Rectangle(21, 117, 138, 25));
    jbtnAtivarPeriodo.setFont(new java.awt.Font("Dialog", 1, 11));
    jbtnAtivarPeriodo.setMargin(new Insets(2, 1, 2, 1));
    jbtnAtivarPeriodo.setText("Ativar Per�odo F6");
    jbtnAtivarPeriodo.setFocusable(false);
    jbtnAtivarPeriodo.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblTotalDebito.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblTotalDebito.setText("Total D�bitos");
    jlblTotalDebito.setBounds(new Rectangle(11, 21, 99, 15));
    jlblTotalDebito.setFont(new java.awt.Font("Dialog", 0, 11));

    jlblTotalCreditos.setFont(new java.awt.Font("Dialog", 1, 11));
    jlblTotalCreditos.setText("Total Cr�ditos");
    jlblTotalCreditos.setBounds(new Rectangle(12, 47, 92, 15));
    jlblTotalCreditos.setFont(new java.awt.Font("Dialog", 0, 11));

    jtxfTotalDebitos.setText("");
    jtxfTotalDebitos.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfTotalDebitos.setBounds(new Rectangle(112, 19, 113, 21));
    jtxfTotalDebitos.setFocusable(false);
    jtxfTotalDebitos.setBackground(Color.orange);

    jtxfTotalCreditos.setText("");
    jtxfTotalCreditos.setHorizontalAlignment(SwingConstants.RIGHT);
    jtxfTotalCreditos.setBounds(new Rectangle(111, 47, 114, 21));
    jtxfTotalCreditos.setFocusable(false);
    jtxfTotalCreditos.setBackground(Color.orange);

    contentPane.add(jpnlExportarLancamentos, null);
    jpnlExportarLancamentos.add(jbtnTodaTabela, null);
    jpnlExportarLancamentos.add(jbtnDeUmPeriodo, null);
    jpnlExportarLancamentos.add(jbtnDeUmLancamentoMultiplo, null);

    jpnlCodigoNaoPrimeiraFormula.add(jlblPrimeiraFormula, null);
    jpnlCodigoNaoPrimeiraFormula.add(jtxfProcurarCNPF, null);
    jpnlCodigoNaoPrimeiraFormula.add(jbtnAcharCNPF, null);
    contentPane.add(jbtnVoltar, null);
    contentPane.add(jpnlCodigoNaoPrimeiraFormula, null);
    jpnlDataInicialEFinal.add(jlblDataInicial, null);
    jpnlDataInicialEFinal.add(jlblDataFinal, null);
    jpnlDataInicialEFinal.add(jbtnAtivarPeriodo, null);
    jpnlDataInicialEFinal.add(jtxfDataInicial, null);
    jpnlDataInicialEFinal.add(jtxfDataFinal, null);
    contentPane.add(jpnlSomas, null);
    jpnlSomas.add(jlblTotalDebito, null);
    jpnlSomas.add(jlblTotalCreditos, null);
    jpnlSomas.add(jtxfTotalDebitos, null);
    jpnlSomas.add(jtxfTotalCreditos, null);
    contentPane.add(jpnlDataInicialEFinal, null); //<==<<

    jpnlDataInicialEFinal.setVisible(false); //true); 
    jpnlCodigoNaoPrimeiraFormula.setVisible(false); //true);
    //.......................................
     this.setVisible(true);

    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        voltar();
        //dispose();  //System.exit(0);
      }
    });
    //.......................................
    jbtnTodaTabela.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        jbtnTodaTabela_actionPerformed(ev);
      }
    });
    //.......................................
    jbtnDeUmPeriodo.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        jbtnDeUmPeriodo_actionPerformed(ev);
      }
    });
    //.......................................
    jbtnDeUmLancamentoMultiplo.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        jbtnDeUmLancamentoMultiplo_actionPerformed(ev);
      }
    });
    //.......................................

    jbtnAcharCNPF.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        jbtnAcharCNPF_actionPerformed(ev);
      }
    });
    //.......................................
    jbtnAtivarPeriodo.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        jbtnAtivarPeriodo_actionPerformed(ev);
      }
    });
    //.......................................



  }  //Fim Init

  //===========================================
  void jbtnTodaTabela_actionPerformed(ActionEvent ev)
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
        todaTabela(); 

/*
        jpnlDataInicialEFinal.setVisible(false); //true);
        jpnlCodigoNaoPrimeiraFormula.setVisible(false); //true);
        //----------------------------------------------
        if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
              "Deseja mesmo exportar todos Lan�amentos?",
               null, //BOX_TITLE,
               JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
        {
          return;
        }
        //------------- soma debitos e soma creditos ----
         int    intErro        = 0;
         double dblSomaDebito  = 0;
         double dblSomaCredito = 0;
         String strCampo       = "";

         jtxfTotalDebitos.setText("");
         jtxfTotalCreditos.setText("");

         ULancamentos lancamentos = new ULancamentos(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();

         strConsultaSQL = "Select sum(valordebito) from lancamentos";  
         dblSomaDebito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfTotalDebitos.setText(new Double(dblSomaDebito).toString());

         //------------ somar creditos
         strConsultaSQL = "Select sum(valorcredito) from lancamentos";  
         dblSomaCredito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfTotalCreditos.setText(new Double(dblSomaCredito).toString());

        //-----------------------------------------------
        lancamentos.exportarTodaTabelaDeLancamentos(conn);
*/

      }
    };
    SwingUtilities.invokeLater(updater);
  }

  //===============================================
  void jbtnDeUmPeriodo_actionPerformed(ActionEvent ev)
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
        deUmPeriodo();      

        //jpnlDataInicialEFinal.setVisible(true);
        //jpnlCodigoNaoPrimeiraFormula.setVisible(false); //true);
      }
    };
    SwingUtilities.invokeLater(updater);
  }
  //===========================================
  void jbtnDeUmLancamentoMultiplo_actionPerformed(ActionEvent ev)
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
        deUmLancamentoMultiplo();      

        //jpnlDataInicialEFinal.setVisible(false);
        //jpnlCodigoNaoPrimeiraFormula.setVisible(true);
      }
    };
    SwingUtilities.invokeLater(updater);
  }
  //===========================================

  void jbtnAtivarPeriodo_actionPerformed(ActionEvent ev)
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
        ativarPeriodo(); 
/*
        //----------------------------------------------
        if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
              "Deseja mesmo exportar os Lan�amentos de um Per�odo?",
               null, //BOX_TITLE,
               JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
        {
          jpnlDataInicialEFinal.setVisible(false);
          jpnlCodigoNaoPrimeiraFormula.setVisible(false);
          return;
        }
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

        //------------------------------------------------------
         jtxfTotalDebitos.setText("");
         jtxfTotalCreditos.setText("");
         double dblSomaDebito  = 0;
         double dblSomaCredito = 0;

         ULancamentos lancamentos = new ULancamentos(conn );

         strConsultaSQL = "Select sum(valordebito) from lancamentos where datalancam between'" + strDataInicial + "' and  '" + strDataFinal + "'";  
         //JOptionPane.showMessageDialog(null, "Debito: " + strConsultaSQL , "Error", JOptionPane.ERROR_MESSAGE);          
         dblSomaDebito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfTotalDebitos.setText(new Double(dblSomaDebito).toString());

         //------------ somar creditos
         strConsultaSQL = "Select sum(valorcredito) from lancamentos  where datalancam between'" + strDataInicial + "' and  '" + strDataFinal + "'";  
         //JOptionPane.showMessageDialog(null, "Credito: " + strConsultaSQL , "Error", JOptionPane.ERROR_MESSAGE);          
         dblSomaCredito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfTotalCreditos.setText(new Double(dblSomaCredito).toString());

         //-----------------------------------------------
         jpnlDataInicialEFinal.setVisible(false);
         jpnlCodigoNaoPrimeiraFormula.setVisible(false);
 
         intErro = lancamentos.exportarLancamentosDeUmPeriodo(conn, strDataInicial, strDataFinal);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(null, "Data Final - " + calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);          
           return;
         }
        //-----------------------------------------------
*/

      }
    };
    SwingUtilities.invokeLater(updater);
  }

  //=========================================== 
//01110
  void jbtnAcharCNPF_actionPerformed(ActionEvent ev)
  {
    Runnable updater = new Runnable()
    {
      public void run()
      {
         acharCNPF();
/*
        //----------------------------------------------
        if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
              "Deseja mesmo exportar os Lan�amentos de um Registro M�ltiplo?",
               null, //BOX_TITLE,
               JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
        {
          jpnlDataInicialEFinal.setVisible(false);
          jpnlCodigoNaoPrimeiraFormula.setVisible(false);
          return;
        }
        //------------------------------------------------


         int    intErro        = 0;
         double dblSomaDebito  = 0;
         double dblSomaCredito = 0;
         String strCampo       = "";

         jtxfTotalDebitos.setText("");
         jtxfTotalCreditos.setText("");

         ULancamentos lancamentos = new ULancamentos(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();

         //------------ somar debitos
         strCampo = jtxfProcurarCNPF.getText();
         strCampo = strCampo.trim();

         if(strCampo.equals("") == true)
         {  
           JOptionPane.showMessageDialog(ExportarLancamentosGui.this, "Lan�amento M�ltiplo: Digite o C�digo Reduzido no Campo 1", "Error", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         intErro  = calamgeral.conferirNumeroInteiro(strCampo);      
         if(intErro > 0)
         {
           jtxfTotalDebitos.setText("");
           jtxfTotalCreditos.setText("");
           dblSomaDebito  = 0;
           dblSomaCredito = 0;
           jpnlDataInicialEFinal.setVisible(false);
           jpnlCodigoNaoPrimeiraFormula.setVisible(false);

           JOptionPane.showMessageDialog(ExportarLancamentosGui.this, "Lan�amento M�ltiplo: " + calamgeral.textoDeErro(intErro), "Error", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strConsultaSQL = "Select sum(valordebito) from lancamentos where naoprimeiraformula = " +  strCampo;  
         dblSomaDebito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfTotalDebitos.setText(new Double(dblSomaDebito).toString());

         //------------ somar creditos
         strConsultaSQL = "Select sum(valorcredito) from lancamentos where naoprimeiraformula = " +  strCampo;  
         dblSomaCredito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfTotalCreditos.setText(new Double(dblSomaCredito).toString());

         jpnlDataInicialEFinal.setVisible(false);
         jpnlCodigoNaoPrimeiraFormula.setVisible(false);

         intErro = lancamentos.exportarLancamentoMultiplo(conn, strCampo);
         if(intErro > 0)
         {
           jtxfTotalDebitos.setText("");
           jtxfTotalCreditos.setText("");
           dblSomaDebito  = 0;
           dblSomaCredito = 0;
           jpnlDataInicialEFinal.setVisible(false);
           jpnlCodigoNaoPrimeiraFormula.setVisible(false);

           JOptionPane.showMessageDialog(ExportarLancamentosGui.this, "Lan�amento M�ltiplo: " + calamgeral.textoDeErro(intErro), "Error", JOptionPane.ERROR_MESSAGE);           
           return;
         }
*/
      }
    };
    SwingUtilities.invokeLater(updater);
  }
  //===========================================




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

    ExportarLancamentosGui frame = new ExportarLancamentosGui();
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setVisible(true);
  }
  //============================================================================
 
  class MyOwnFocusTraversalPolicy extends FocusTraversalPolicy 
  { 

       public Component getComponentAfter(Container focusCycleRoot, Component aComponent) 
       {
        if(aComponent.equals(jtxfDataInicial))
        {
           return jtxfDataFinal;
        }
        if(aComponent.equals(jtxfDataFinal))
        {
           return ExportarLancamentosGui.this;
        } 
        if(
             aComponent.equals(jtxfProcurarCNPF)           ||
             //aComponent.equals(jtxfDataInicial)            ||
             aComponent.equals(jtxfDataFinal)              ||
             aComponent.equals(jbtnTodaTabela)             || // F2
             aComponent.equals(jbtnDeUmPeriodo)            || // F3
             aComponent.equals(jbtnVoltar)                 || // F4
             aComponent.equals(jbtnDeUmLancamentoMultiplo) || // F5
             aComponent.equals(jbtnAtivarPeriodo)          || // F6
             aComponent.equals(jbtnAcharCNPF)                 // F7
          )
        {
           return ExportarLancamentosGui.this;
        } 
        return ExportarLancamentosGui.this;
     } 

     public Component getComponentBefore(Container focusCycleRoot, Component aComponent) 
     {
        if(aComponent.equals(jtxfDataInicial))
        {
           return ExportarLancamentosGui.this;
        }
        if(aComponent.equals(jtxfDataFinal))
        {
           return jtxfDataInicial;
        } 
        if(
             aComponent.equals(jtxfProcurarCNPF)           ||
             aComponent.equals(jtxfDataInicial)            ||
             aComponent.equals(jtxfDataFinal)              ||
             aComponent.equals(jbtnTodaTabela)             || // F2
             aComponent.equals(jbtnDeUmPeriodo)            || // F3
             aComponent.equals(jbtnVoltar)                 || // F4
             aComponent.equals(jbtnDeUmLancamentoMultiplo) || // F5
             aComponent.equals(jbtnAtivarPeriodo)          || // F6
             aComponent.equals(jbtnAcharCNPF)                 // F7
          )
        {
           return ExportarLancamentosGui.this;
        } 
        return ExportarLancamentosGui.this;
     }

     public Component getDefaultComponent(Container focusCycleRoot) 
     {
         return ExportarLancamentosGui.this;
     } 
     
     public Component getLastComponent(Container focusCycleRoot) 
     {
       return ExportarLancamentosGui.this; 
     }

     public Component getFirstComponent(Container focusCycleRoot) 
     { 
         return ExportarLancamentosGui.this;
     }

   }

  //=================================================
  //=================================================

  private class KeyHandler implements KeyListener
  {
    public void keyPressed(KeyEvent event)
    {
      int keyCode = event.getKeyCode();
           if(keyCode == KeyEvent.VK_F2)   {todaTabela() ; }
      else if(keyCode == KeyEvent.VK_F3)   {deUmPeriodo(); }
      else if(keyCode == KeyEvent.VK_F4)   {voltar()     ; }
      else if(keyCode == KeyEvent.VK_F5)   {deUmLancamentoMultiplo(); }
      else if(keyCode == KeyEvent.VK_F6)   {ativarPeriodo(); }
      else if(keyCode == KeyEvent.VK_F7)   {acharCNPF()    ; }
      else if(keyCode == KeyEvent.VK_F11)  {/*if(intStatus == 2)*/ jtxfDataInicial.requestFocus() ;}
      else if(keyCode == KeyEvent.VK_F12)  {/*if(intStatus == 1)*/ jtxfProcurarCNPF.requestFocus();}
    }
    public void keyReleased(KeyEvent event)
    {
    }
    public void keyTyped(KeyEvent event)
    {
       //JOptionPane.showMessageDialog(null,"Algo est� sendo preenchido " );
    }
  } //Fim class KeyHandler

//  int intStatus = 0; // 0 = inativo; 1 = CNPF; 2 = De um Periodo

//  .jbtnTodaTabela              F2
//  .jbtnDeUmPeriodo             F3
//  .jbtnVoltar                  F4
//  .jbtnDeUmLancamentoMultiplo  F5
//  .jbtnAtivarPeriodo           F6
//  .jbtnAcharCNPF               F7

  //-------------------------------------------------------------------  
  //               F2
  public void todaTabela()
  {
    //JOptionPane.showMessageDialog(null,"Apertou F2" );
        jpnlDataInicialEFinal.setVisible(false); //true);
        jpnlCodigoNaoPrimeiraFormula.setVisible(false); //true);
        //----------------------------------------------
        if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
              "Deseja mesmo exportar todos Lan�amentos?",
               null, //BOX_TITLE,
               JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
        {
          intStatus = 0;
          return;
        }
        //------------- soma debitos e soma creditos ----
         int    intErro        = 0;
         double dblSomaDebito  = 0;
         double dblSomaCredito = 0;
         String strCampo       = "";

         jtxfTotalDebitos.setText("");
         jtxfTotalCreditos.setText("");
         //-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
		//------------------------------------
		if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
		else{System.out.println("2. (:-)= Conrexao conn NOT null");}
		//----------------------------------------------------

         ULancamentos lancamentos = new ULancamentos(konn );
         UCalamGeral  calamgeral  = new UCalamGeral();

         strConsultaSQL = "Select sum(valordebito) from lancamentos";  
         dblSomaDebito   = lancamentos.somarColunaTabelaLancamentos(konn,strConsultaSQL);
         jtxfTotalDebitos.setText(new Double(dblSomaDebito).toString());

         //------------ somar creditos
         strConsultaSQL = "Select sum(valorcredito) from lancamentos";  
         dblSomaCredito   = lancamentos.somarColunaTabelaLancamentos(konn,strConsultaSQL);
         jtxfTotalCreditos.setText(new Double(dblSomaCredito).toString());

        //-----------------------------------------------
        lancamentos.exportarTodaTabelaDeLancamentos(konn);
        intStatus = 0;
  }
  //-------------------------------------------------------------------  
  //               F3
  public void deUmPeriodo()
  { //ok
    //JOptionPane.showMessageDialog(null,"Apertou F3" );
    jpnlDataInicialEFinal.setVisible(true);
    jpnlCodigoNaoPrimeiraFormula.setVisible(false);
    int intStatus = 2; // 0 = inativo; 1 = CNPF; 2 = De um Periodo
    jtxfDataInicial.requestFocus();
  }
  //-------------------------------------------------------------------
  //  jbtnVoltar               F4
  public void voltar()
  { //ok
    dispose();  //System.exit(0);
  }
  //----------------------------------------------------------
  //                      F5
  public void deUmLancamentoMultiplo()
  { //ok
    //JOptionPane.showMessageDialog(null,"Apertou F5" );
    jpnlDataInicialEFinal.setVisible(false);
    jpnlCodigoNaoPrimeiraFormula.setVisible(true);
    int intStatus = 1; // 0 = inativo; 1 = CNPF; 2 = De um Periodo
    jtxfProcurarCNPF.requestFocus();
  }
  //-------------------------------------------------------------------  
  //               F6
  public void ativarPeriodo()
  { //ok
    //JOptionPane.showMessageDialog(null,"Apertou F6" );

      int intStatus = 0; // 0 = inativo; 1 = CNPF; 2 = De um Periodo
        //----------------------------------------------
        if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
              "Deseja mesmo exportar os Lan�amentos de um Per�odo?",
               null, //BOX_TITLE,
               JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
        {
          jpnlDataInicialEFinal.setVisible(false);
          jpnlCodigoNaoPrimeiraFormula.setVisible(false);
          return;
        }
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

        //------------------------------------------------------
         jtxfTotalDebitos.setText("");
         jtxfTotalCreditos.setText("");
         double dblSomaDebito  = 0;
         double dblSomaCredito = 0;

         ULancamentos lancamentos = new ULancamentos(conn );

         strConsultaSQL = "Select sum(valordebito) from lancamentos where datalancam between'" + strDataInicial + "' and  '" + strDataFinal + "'";  
         //JOptionPane.showMessageDialog(null, "Debito: " + strConsultaSQL , "Error", JOptionPane.ERROR_MESSAGE);          
         dblSomaDebito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfTotalDebitos.setText(new Double(dblSomaDebito).toString());

         //------------ somar creditos
         strConsultaSQL = "Select sum(valorcredito) from lancamentos  where datalancam between'" + strDataInicial + "' and  '" + strDataFinal + "'";  
         //JOptionPane.showMessageDialog(null, "Credito: " + strConsultaSQL , "Error", JOptionPane.ERROR_MESSAGE);          
         dblSomaCredito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfTotalCreditos.setText(new Double(dblSomaCredito).toString());

         //-----------------------------------------------
         jpnlDataInicialEFinal.setVisible(false);
         jpnlCodigoNaoPrimeiraFormula.setVisible(false);
 
         intErro = lancamentos.exportarLancamentosDeUmPeriodo(conn, strDataInicial, strDataFinal);
         if(intErro > 0)
         {
           JOptionPane.showMessageDialog(null, "Data Final - " + calamgeral.textoDeErro(intErro) , "Error", JOptionPane.ERROR_MESSAGE);          
           return;
         }
        //-----------------------------------------------
  }
  //-------------------------------------------------------------------  
  //               F7
  public void acharCNPF()
  { //ok
    //JOptionPane.showMessageDialog(null,"Apertou F7" );

    int intStatus = 0; // 0 = inativo; 1 = CNPF; 2 = De um Periodo

        //----------------------------------------------
        if(JOptionPane.showConfirmDialog(null, //DialogBoxes.this,
              "Deseja mesmo exportar os Lan�amentos de um Registro M�ltiplo?",
               null, //BOX_TITLE,
               JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
        {
          jpnlDataInicialEFinal.setVisible(false);
          jpnlCodigoNaoPrimeiraFormula.setVisible(false);
          return;
        }
        //------------------------------------------------
         int    intErro        = 0;
         double dblSomaDebito  = 0;
         double dblSomaCredito = 0;
         String strCampo       = "";

         jtxfTotalDebitos.setText("");
         jtxfTotalCreditos.setText("");

         ULancamentos lancamentos = new ULancamentos(conn );
         UCalamGeral  calamgeral  = new UCalamGeral();

         //------------ somar debitos
         strCampo = jtxfProcurarCNPF.getText();
         strCampo = strCampo.trim();

         if(strCampo.equals("") == true)
         {  
           JOptionPane.showMessageDialog(ExportarLancamentosGui.this, "Lan�amento M�ltiplo: Digite o C�digo Reduzido no Campo 1", "Error", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         intErro  = calamgeral.conferirNumeroInteiro(strCampo);      
         if(intErro > 0)
         {
           jtxfTotalDebitos.setText("");
           jtxfTotalCreditos.setText("");
           dblSomaDebito  = 0;
           dblSomaCredito = 0;
           jpnlDataInicialEFinal.setVisible(false);
           jpnlCodigoNaoPrimeiraFormula.setVisible(false);

           JOptionPane.showMessageDialog(ExportarLancamentosGui.this, "Lan�amento M�ltiplo: " + calamgeral.textoDeErro(intErro), "Error", JOptionPane.ERROR_MESSAGE);           
           return;
         }

         strConsultaSQL = "Select sum(valordebito) from lancamentos where naoprimeiraformula = " +  strCampo;  
         dblSomaDebito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfTotalDebitos.setText(new Double(dblSomaDebito).toString());

         //------------ somar creditos
         strConsultaSQL = "Select sum(valorcredito) from lancamentos where naoprimeiraformula = " +  strCampo;  
         dblSomaCredito   = lancamentos.somarColunaTabelaLancamentos(conn,strConsultaSQL);
         jtxfTotalCreditos.setText(new Double(dblSomaCredito).toString());

         jpnlDataInicialEFinal.setVisible(false);
         jpnlCodigoNaoPrimeiraFormula.setVisible(false);

         intErro = lancamentos.exportarLancamentoMultiplo(conn, strCampo);
         if(intErro > 0)
         {
           jtxfTotalDebitos.setText("");
           jtxfTotalCreditos.setText("");
           dblSomaDebito  = 0;
           dblSomaCredito = 0;
           jpnlDataInicialEFinal.setVisible(false);
           jpnlCodigoNaoPrimeiraFormula.setVisible(false);

           JOptionPane.showMessageDialog(ExportarLancamentosGui.this, "Lan�amento M�ltiplo: " + calamgeral.textoDeErro(intErro), "Error", JOptionPane.ERROR_MESSAGE);           
           return;
         }

  }
  //-------------------------------------------------------------------  

  //=================================================


}
