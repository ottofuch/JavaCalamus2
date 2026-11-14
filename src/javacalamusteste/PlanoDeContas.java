package javacalamusteste;

//package javacalamteste;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

//import java.sql.*;
//import java.io.*;


/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author Otto Fuchshuber
 * @version 0.0
 */
            
public class PlanoDeContas extends JFrame 
{
  JPanel contentPane;
  JLabel jlblCodigoReduzido = new JLabel();
  JLabel jlblTipoDeConta = new JLabel();
  JLabel jlblCodigoDeClassificacao = new JLabel();
  JLabel jlblNomeDaConta = new JLabel();
  JTextField jTextField1 = new JTextField();
  JTextField jTextField2 = new JTextField();
  JTextField jTextField3 = new JTextField();
  JTextField jTextField4 = new JTextField();
  JButton jbtnMostrarPlanoContas = new JButton();
  JPanel jpnlStatus = new JPanel();
  Border border1;
  JPanel jpnlNavegar = new JPanel();
  Border border2;
  JButton jbtnInicio = new JButton();
  JButton jbtnFim = new JButton();
  JLabel jlblStatus = new JLabel();
  JPanel jpnlEscolherOuAlterar = new JPanel();
  Border border3;
  TitledBorder titledBorder1;
  JPanel jpnlProcurarCodigoReduzido = new JPanel();
  Border border4;
  TitledBorder titledBorder2;
  JPanel jpnlProcurarCodigoContabil = new JPanel();
  Border border5;
  TitledBorder titledBorder3;
  JCheckBox kchbxCodigoContabil = new JCheckBox();
  JCheckBox jchbxNomeDaConta = new JCheckBox();
  JLabel jLabel1 = new JLabel();
  JTextField jTextField5 = new JTextField();
  JButton jbtnAcharCodigoReduzido = new JButton();
  JLabel jlblProcurarCodigoContabil = new JLabel();
  JTextField jtxfProcurarCodigoContabil = new JTextField();
  JButton jbtnAcharCodigoContabil = new JButton();

  JPanel jpnlOperacoes = new JPanel();
  Border border6;
  TitledBorder titledBorder4;

  JButton jButton1 = new JButton();
  JButton jButton2 = new JButton();
  JButton jButton3 = new JButton();
  JButton jButton4 = new JButton();
  JButton jButton5 = new JButton();
  JButton jButton6 = new JButton();
  FlowLayout flowLayout1 = new FlowLayout();
  JButton jbtnAnterior = new JButton();
  JButton jbtnSeguinte = new JButton();

  //Construct the frame
  public PlanoDeContas() 
  {
    enableEvents(AWTEvent.WINDOW_EVENT_MASK);
    try 
    {
      jbInit();
    }
    catch(Exception e) 
    {
      e.printStackTrace();
    }
  }

  //Component initialization
  private void jbInit() throws Exception  
  {
    contentPane = (JPanel) this.getContentPane();
    border1 = BorderFactory.createBevelBorder(BevelBorder.LOWERED,Color.cyan,Color.cyan,new Color(0, 124, 124),new Color(0, 178, 178));
    border2 = BorderFactory.createLineBorder(SystemColor.controlText,1);
    border3 = BorderFactory.createLineBorder(SystemColor.controlText,1);
    titledBorder1 = new TitledBorder(border3,"Escolher ou Alterar");
    border4 = BorderFactory.createLineBorder(SystemColor.controlText,1);
    titledBorder2 = new TitledBorder(BorderFactory.createLineBorder(SystemColor.activeCaptionText,1),"Procurar");
    border5 = BorderFactory.createLineBorder(SystemColor.controlText,1);
    titledBorder3 = new TitledBorder(BorderFactory.createLineBorder(SystemColor.text,1),"Procurar");

    border6 = BorderFactory.createLineBorder(SystemColor.controlText,1);
    titledBorder4 = new TitledBorder(BorderFactory.createLineBorder(SystemColor.textText,1),"Opera��es");

    contentPane.setMaximumSize(new Dimension(600, 600));
    contentPane.setMinimumSize(new Dimension(600, 600));
    contentPane.setPreferredSize(new Dimension(600, 600));

    jlblCodigoReduzido.setText("C�digo Reduzido");
    jlblCodigoReduzido.setBounds(new Rectangle(24, 24,100, 15)); // 87, 15));

    contentPane.setLayout(null);
    this.setSize(new Dimension(600,460)); //575, 407));
    this.setTitle("Plano de Contas 16-03-2004");

    jlblTipoDeConta.setText("Tipo de Conta");
    jlblTipoDeConta.setBounds(new Rectangle(30, 53, 86, 15)); //73, 15));

    jlblCodigoDeClassificacao.setText("C�digo de Classifica��o");
    jlblCodigoDeClassificacao.setBounds(new Rectangle(17, 82, 139, 15));//116, 15));

    jlblNomeDaConta.setText("Nome da Conta");
    jlblNomeDaConta.setBounds(new Rectangle(24, 111, 97 /*84*/, 15));

    jTextField1.setText("CodRed");
    jTextField1.setBounds(new Rectangle(136, 23, 53, 21));

    jTextField2.setText("TipoConta");
    jTextField2.setBounds(new Rectangle(137, 51, 29, 21));

    jTextField3.setText("CodClassif");
    jTextField3.setBounds(new Rectangle(161 /*138*/, 80, 220, 21));

    jTextField4.setText("NomeConta");
    jTextField4.setBounds(new Rectangle(137, 109, 398, 21));

    jbtnMostrarPlanoContas.setBounds(new Rectangle(393, 82, 176 /*153*/, 24));
    jbtnMostrarPlanoContas.setText("Mostrar Plano De Contas");

    jpnlStatus.setBackground(Color.cyan);
    jpnlStatus.setBorder(border1);
    jpnlStatus.setBounds(new Rectangle(198, 20, 136, 44));
    jpnlStatus.setLayout(null);
    jpnlNavegar.setBackground(Color.gray);
    jpnlNavegar.setBorder(border2);
    jpnlNavegar.setBounds(new Rectangle(343, 16, 210, 46));
    jpnlNavegar.setLayout(null);
    jbtnInicio.setBounds(new Rectangle(6, 10, 50, 25));
    jbtnInicio.setText("<<");
    jbtnFim.setBounds(new Rectangle(154, 10, 48, 25));
    jbtnFim.setText(">>");
    jlblStatus.setFont(new java.awt.Font("Dialog", 1, 16));
    jlblStatus.setHorizontalAlignment(SwingConstants.CENTER);
    jlblStatus.setText("Inativo");
    jlblStatus.setBounds(new Rectangle(13, 17, 109, 15));
    jpnlEscolherOuAlterar.setBackground(Color.green);
    jpnlEscolherOuAlterar.setBorder(titledBorder1);
    jpnlEscolherOuAlterar.setBounds(new Rectangle(25, 141, 140, 112));
    jpnlEscolherOuAlterar.setLayout(null);
    jpnlProcurarCodigoReduzido.setBackground(new Color(105, 144, 146));
    jpnlProcurarCodigoReduzido.setBorder(titledBorder2);
    jpnlProcurarCodigoReduzido.setBounds(new Rectangle(203, 144, 142, 109));
    jpnlProcurarCodigoReduzido.setLayout(null);
    jpnlProcurarCodigoContabil.setBackground(new Color(105, 144, 146));
    jpnlProcurarCodigoContabil.setBorder(titledBorder3);
    jpnlProcurarCodigoContabil.setBounds(new Rectangle(383, 141, 166, 112));
    jpnlProcurarCodigoContabil.setLayout(null);

    kchbxCodigoContabil.setOpaque(false);
    kchbxCodigoContabil.setText("C�digo Cont�bil");
    kchbxCodigoContabil.setBounds(new Rectangle(15, 30, 114/*101*/, 26));

    jchbxNomeDaConta.setOpaque(false);
    jchbxNomeDaConta.setText("Nome da Conta");
    jchbxNomeDaConta.setBounds(new Rectangle(17, 67, 112, 19));
    jLabel1.setForeground(Color.white);
    jLabel1.setText("C�digo Reduzido");
    jLabel1.setBounds(new Rectangle(14, 21, 97, 15));
    jTextField5.setText("Procurar Codigo Reduzido");
    jTextField5.setBounds(new Rectangle(11, 44, 117, 23));

    jbtnAcharCodigoReduzido.setBounds(new Rectangle(22, 74, 93, 25));
    jbtnAcharCodigoReduzido.setText("Achar F2");

    jlblProcurarCodigoContabil.setForeground(Color.white);
    jlblProcurarCodigoContabil.setText("C�digo Cont�bil");
    jlblProcurarCodigoContabil.setBounds(new Rectangle(39, 16, 100 /*87*/, 24));
   
    jtxfProcurarCodigoContabil.setText("Procurar Codigo Contabil");
    jtxfProcurarCodigoContabil.setBounds(new Rectangle(16, 44, 147 /*134*/, 21));
 
    jbtnAcharCodigoContabil.setBounds(new Rectangle(32, 75, 102, 25));
    jbtnAcharCodigoContabil.setText("Achar F3");
 
    jpnlOperacoes.setBackground(new Color(158, 164, 0));
    jpnlOperacoes.setAlignmentY((float) 0.5);
    jpnlOperacoes.setBorder(titledBorder4);
    jpnlOperacoes.setBounds(new Rectangle(10 /*19*/, 270,580 /*535*/, 68));
    jpnlOperacoes.setLayout(flowLayout1);

    jButton1.setText("Voltar F4");
//jButton1.setActionCommand("Voltar F4");

    //.......................................
    /*
    jButton1.addActionListener(new ActionListener() // Voltar
    {
      public void actionPerformed(ActionEvent ev)
      {
        dispose();  //System.exit(0);
      } 
    });
*/
    //.......................................

    jButton2.setText("Excluir F9");
    jButton3.setText("Alterar F8");
    jButton4.setText("Alterar F7");
    jButton5.setText("Alterar F6");
    jButton6.setText("Incluir F5");
    jbtnAnterior.setBounds(new Rectangle(62, 10, 41, 25));
    jbtnAnterior.setText("<");
    jbtnSeguinte.setBounds(new Rectangle(108, 9, 42, 25));
    jbtnSeguinte.setText(">");

    contentPane.add(jlblCodigoReduzido, null);
    contentPane.add(jlblNomeDaConta, null);
    contentPane.add(jbtnMostrarPlanoContas, null);
    contentPane.add(jpnlProcurarCodigoContabil, null);
    contentPane.add(jpnlProcurarCodigoReduzido, null);

    jpnlProcurarCodigoReduzido.add(jLabel1, null);
    jpnlProcurarCodigoReduzido.add(jTextField5, null);
    jpnlProcurarCodigoReduzido.add(jbtnAcharCodigoReduzido, null);

    contentPane.add(jpnlOperacoes, null);
    jpnlNavegar.add(jbtnInicio, null);
    jpnlNavegar.add(jbtnAnterior, null);
    jpnlNavegar.add(jbtnSeguinte, null);
    jpnlNavegar.add(jbtnFim, null);
    contentPane.add(jlblCodigoDeClassificacao, null);
    contentPane.add(jpnlStatus, null);
    jpnlStatus.add(jlblStatus, null);
    contentPane.add(jlblTipoDeConta, null);
    contentPane.add(jTextField1, null);
    contentPane.add(jTextField2, null);
    contentPane.add(jTextField3, null);
    contentPane.add(jTextField4, null);
    contentPane.add(jpnlNavegar, null);
    contentPane.add(jpnlEscolherOuAlterar, null);
    jpnlEscolherOuAlterar.add(jchbxNomeDaConta, null);
    jpnlEscolherOuAlterar.add(kchbxCodigoContabil, null);
    jpnlProcurarCodigoContabil.add(jbtnAcharCodigoContabil, null);
    jpnlProcurarCodigoContabil.add(jtxfProcurarCodigoContabil, null);
  
    jpnlProcurarCodigoContabil.add(jlblProcurarCodigoContabil, null);

    jpnlOperacoes.add(jButton6, null);
    jpnlOperacoes.add(jButton5, null);
    jpnlOperacoes.add(jButton4, null);
    jpnlOperacoes.add(jButton3, null);
    jpnlOperacoes.add(jButton2, null);
    jpnlOperacoes.add(jButton1, null);

    //..................................
    /*
    jbtnMostrarPlanoContas.addActionListener(new ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
        new MostrarPlanoDeContasGui();  //ottto
      }
    }); 
*/

    //..................................

  }

  //Overridden so we can exit when window is closed
  protected void processWindowEvent(WindowEvent e) 
  {
    super.processWindowEvent(e);
    if (e.getID() == WindowEvent.WINDOW_CLOSING) 
    {
      dispose();  //System.exit(0);
    }
  }


}
