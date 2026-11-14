package javacalamusteste;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

import java.util.*;
import java.io.*;
import java.sql.*;


public class ExecutaCopyTesteHistoricos extends JFrame
{

  Connection conn = null;

  String nomeArq         = "JavaCalamus.ini";
  String nomeServidor    = "";
  String caminhoBD       = "";
  int    CODIGOHISTORICO = 0;
  String TEXTOHISTORICO  = "";
  int    MAX             = 0;
  int    COUNT           = 0;
  //?protected Vector       m_vector;
  int intCodigoHistoricoSeguinte = 0;

   private JButton jbtnExecutar = new JButton("Executar");
   private JButton jbtnVoltar = new JButton("Sair");


  public ExecutaCopyTesteHistoricos()
  {
    try
    {
      mostra();
      UCalamGeral calamGeral = new UCalamGeral();
      conn = calamGeral.estabelecerConexao();
      if(conn == null)
      {
        JOptionPane.showMessageDialog(null, "Erro na conex�o com o Banco de Dados" , "Error", JOptionPane.ERROR_MESSAGE);
      }
    }
    catch(Exception ex)
    {
      ex.printStackTrace();
    }
  }


  public ExecutaCopyTesteHistoricos(Connection con)
  {
    try
    {
      //JOptionPane.showMessageDialog(null, "Entrou em Executa" , "Error", JOptionPane.ERROR_MESSAGE);
      conn = con;
      if(conn == null)
      {
        JOptionPane.showMessageDialog(null, "Erro na conex�o com o Banco de Dados" , "Error", JOptionPane.ERROR_MESSAGE);
      }

      mostra();
      this.show();

      //UCalamGeral calamGeral = new UCalamGeral();
      //conn = calamGeral.estabelecerConexao();
    }
    catch(Exception ex)
    {
      ex.printStackTrace();
    }
  }




  public void mostra() throws Exception
  {


   this.getContentPane().setLayout(null);
   this.setSize(606, 402);


   JLabel lblData = new JLabel("Data: 03-05-2004");
   lblData.setBounds(new Rectangle(18, 5, 181,14)); 
   this.getContentPane().add(lblData,null);


    jbtnExecutar.setBounds(new Rectangle(57, 42, 100, 30));
    this.getContentPane().add(jbtnExecutar, null);
    jbtnVoltar.setBounds(new Rectangle(232, 43, 100, 30));
    this.getContentPane().add(jbtnVoltar, null);

    //-----------------------------------------------------------
    jbtnVoltar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
     {
        dispose(); // System.exit(0); //  dispose(); //
     }
    });
    //--------------------------------------
    jbtnExecutar.addActionListener(new java.awt.event.ActionListener()
    {
      public void actionPerformed(ActionEvent ev)
      {
        //.........................................
        if(conn == null)
        {
          JOptionPane.showMessageDialog(null, "conn == null " , "Error", JOptionPane.ERROR_MESSAGE);
          return;
        }
        //.........................................
        //new CopyTesteHistoricos(conn);
//        CopyTesteHistoricos application = new CopyTesteHistoricos(conn);
      }
    });
    //--------------------------------------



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
    dispose(); // System.exit(0);
  }

  public static void main(String args[]) {
    ExecutaCopyTesteHistoricos janela = new ExecutaCopyTesteHistoricos();
    janela.show();
  }

/*
  //===========================================================
   public void leArquivoIni() throws IOException
   {
     BufferedReader br = new BufferedReader(new FileReader(nomeArq));
     caminhoBD         = br.readLine();
     nomeServidor      = br.readLine();
     System.out.println(caminhoBD);
     System.out.println(nomeServidor);
     br.close();
   }

  //===========================================================


   //$............................................

  public void estabelecerConexao() throws SQLException, ClassNotFoundException
  {
   try
   {
     this.leArquivoIni();
   }
   catch(IOException ioe)
   {
     System.out.println("Erro com LerArquivoIni");
   }
   //.......................................
   //m_vector = new Vector();

   try
   {
     Class.forName("org.firebirdsql.jdbc.FBDriver");
     conn = DriverManager.getConnection("jdbc:firebirdsql:" + nomeServidor + "/3050:" + caminhoBD  , "SYSDBA", "masterkey");
   }
   catch(Exception e)
   {
     System.out.println("Erro com estabelecerConexao");
     e.printStackTrace();
   }


 }

 //===========================================================
*/


}


/*
// Cria��o dos Objetos
  private JButton jbtnExecutar = new JButton("Executar");
  private JButton jbtnVoltar = new JButton("Sair");

// Cria a Janela
    this.getContentPane().setLayout(null);
    this.setSize(479, 341);
    this.setTitle("Cafeteira - vers�o 1.03");
    this.setResizable(false);

// Cria os Controles na Janela
    jbtnExecutar.setBounds(new Rectangle(57, 42, 100, 30));
    this.getContentPane().add(jbtnExecutar, null);
    jbtnVoltar.setBounds(new Rectangle(232, 43, 100, 30));
    this.getContentPane().add(jbtnVoltar, null);

*/