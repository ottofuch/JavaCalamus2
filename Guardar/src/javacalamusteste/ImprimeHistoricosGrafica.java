package javacalamusteste;

//package JFCBook.Chapter4; //31.01.2006

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

import java.sql.*;

//.............................
import java.text.*;
//.............................

public class ImprimeHistoricosGrafica //extends JDialog
{
  static JFrame      frame  = new JFrame("Printing Example 2");

  static JTextField  text   = new JTextField(40);
  static JButton     button = new JButton("Print...");
  static File        file;
  static Font        font; 
  static FontMetrics fontMetrics;
  static int         fontHeight;
  static int         fontAscent;

  Connection conn = null;
  FileOutputStream fout;
  String       strCabecalhoHistorico = "";

    //-------------------------------------------------------------
    int line    = fontAscent; // Pixel line on page
    int contadorGlobalDeLinhas = 0;
    int column  = 0;				// Pixel column on page
    int maxLine = 0; // pageSize.height - fontHeight;
    int topMargin  = 0;			// 1 inch
    int leftMargin = 0;
    int intDataHojeImprimir = 0;
    boolean isTab;					// True when we find a Tab
    boolean bolCabecalho = true; //??
    boolean bolPrimeiraPagina = true;

    int intPagina = 0;

    PrintJob printJob;
    Dimension pageSize; // = new Dimension(printJob.getPageDimension());
    int pageSize_height = 0;
    Graphics    graphics;
    //---------------------------------------------------------------


  //---------------------------------------------------
  public ImprimeHistoricosGrafica()
  {
  }
  //---------------------------------------------------
  public ImprimeHistoricosGrafica(Connection con, int intCriterioA, Font fonte)
  {
    //font = new Font("monospaced", Font.PLAIN, 7);

    //---------------------- Acessando o Firebird -----------------------
    conn = con;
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
    //-----------------------------------------------------------------------

    text.setEditable(false);

    frame.getContentPane().add(text, "Center");

    text.setText("Press \"Print\" to print"); 
    final int intCriterio = intCriterioA;
    frame.pack();

  }
  //----------------------------------------------------

  public int printHistoricos(Connection con, int intCriterio, Font fonte) 
  {
    //------------------------------------------------------------------
    font = fonte;
    int intErro = 0;

    conn = con;
    if(conn == null)
    try 
    {
      ativarConexaoFirebird();
    } 
    catch(Exception ex) 
    {
      ex.printStackTrace();
    }
    //------------------------------------------------------------------
    //-------------------Criar arquivo texto vazio ---------------------
    try
    {
      fout = new FileOutputStream("RelHistGfx.txt", false);
    }
    catch(FileNotFoundException e)
    {
      //"221 Erro ao abrir arquivo de saida RelPContGfx.txt"  
      intErro = 221;
      return(intErro);
    }
    try
    {
      fout.close();
    }
    catch(Exception e)
    {
      System.out.println("erro ao fechar arquivo RelHistGfx.txt");
    }
    //---------------------- Abrir arquivo de saida ---------------------     
    try
    {
      fout = new FileOutputStream("RelHistGfx.txt", true);
    }
    catch(FileNotFoundException e)
    {
      //"221 Erro ao abrir arquivo de saida RelHistGfx.txt"  
      intErro = 221;
      return(intErro);
    }

    //----------------------- Filtrar Tabela --------------
    int    intPaginaCorrente   = 0 ;
    String strPaginaCorrente   = "";
    int intLinhaInicial        = 0 ;
    String strMaxLinhas        = "";
    String  strDataInicial     = "";
    String  strDataFinal       = "";
    String strLinhaDeFiltragem = "";   

    UParamFix    paramfix      = new UParamFix();
    UCalamGeral  calamgeral    = new UCalamGeral();
    UHistoricos  historicos    = new UHistoricos();
    //String       strCabecalhoHistorico = "";

    //------------------------------------------------------------------
    if(historicos.contarLinhasTabelaHistoricos(conn) < 1)
    {
      //JOptionPane.showMessageDialog(null,"A tabela Historicos est� vazia");
      //"103 A tabela de Historicos esta vazia"
      intErro = 103;
      return intErro;
   }


    if(intCriterio == 0)
    {

      strLinhaDeFiltragem = "select * from historicos order by codigohistorico"; 

    }
    else
    {
      if(intCriterio == 1)
      {
        strLinhaDeFiltragem = "select * from historicos order by textohistorico";
      }
      else
      {
         //"814 O Crit�rio s� pode ser ordenar pelo C�digo do Hist�rico ou em Ordem Alfab�tica"
         intErro = 814;
         return intErro;
      }
    }

    String strCodigoHistorico = "";
    String strTextoHistorico  = "";

    //------------------------------------------------------------------
     String data;



     try 
     {
        //----------------------------------------------------------------
        Statement stm = conn.createStatement();
        ResultSet rs  = stm.executeQuery(strLinhaDeFiltragem);
        //----------------------------------------------------------------

        text.setText("Printing started");
        int intContaTokens = 0;
        StringTokenizer stTokenizer;
        String strToken = "";

        int    intLen;
        String strCarac;
        int    intI;

        //---------------------------- rotina principal --------------------- 
        while (rs.next()) 
        {
          //................................................
          strCodigoHistorico       = rs.getString("CODIGOHISTORICO");
          strTextoHistorico        = rs.getString("TEXTOHISTORICO");

          strCodigoHistorico = strCodigoHistorico.trim();
          strTextoHistorico  = strTextoHistorico.trim();
          //............................     

          strCodigoHistorico = calamgeral.estofarTexto(strCodigoHistorico,
                              " ", //String strEstofo,
                              6,   //int    intTamanhoMaximo,
                              "A"  //String strLado A ou a = Antes; D ou d = Depois
                              );

          data = strCodigoHistorico + "  "  + strTextoHistorico; // + "\r\n";

          //................................................
 
          if (data.equals("")) 
          {
            data = " ";
          }
          //StringTokenizer stringTokenizer = new StringTokenizer(data, " \t", true);
          //while (stringTokenizer.hasMoreElements() == true) 
          //{
          //  String token = (String)stringTokenizer.nextElement();
          //  isTab = token.equals("\t");
          //  int stringWidth;
          //  
          //  if (isTab == true) 
          //  {
          //    int nextCol = ((column + tabGap)/tabGap) * tabGap;
          //    stringWidth = nextCol - column;
          //  } 
          //  else 
          //  {
          //    stringWidth = fontMetrics.stringWidth(token);
          //  }
          //      
          //  if (column + stringWidth > pageSize.width) 
          //  {
          //    line += fontHeight;
          //    column = 0;
          //    if (isTab == true) 
          //    {
          //      stringWidth = tabGap;
          //    }
          //    if (line > maxLine ) 
          //    {
          //      intPagina += 1;
          //      System.out.println("Mudou pagina para " + intPagina);
          //      bolCabecalho = true;
          //      graphics.dispose();                        // Flush page
          //      graphics = printJob.getGraphics();         // Access to printer
          //      graphics.translate(leftMargin, topMargin); // Skip margins
          //      graphics.clipRect(0, 0, pageSize.width, pageSize.height);
          //      graphics.setFont(font);
          //      line = fontAscent;
          //      column = 0;
          //      //------------------------------------------------------------
          //      if(bolCabecalho == true)
          //      {
          //        strCabecalhoHistorico = montarCabecalhoHistorico(conn, intPagina);
          //        line = inserirCabecalho(
          //               strCabecalhoHistorico,
          //               line,
          //               fontHeight,
          //               fontMetrics,
          //               graphics  
          //               );
          //     } 
          //     line += fontHeight;
          //     column = 0;
          //     bolCabecalho = false;
          //     //------------------------------------------------------------
          //    }
          //  }
          //  if (isTab == false) 
          //  {
          //    graphics.drawString(token, column, line);
          //  }
          //  column += stringWidth;
          //} //Fim while stringTokenizer
               
          //// End of line: go to next line
          //column = pageSize.width;
         //===================================================================
         //..................................................................
         salvarLinhas(data); //ansLinha);
         //intILinhas += 1;
         //..................................................................


       } //Fim while (rs.next())

       //graphics.dispose();  // Print the last page
    } //Fim try 
    catch (Exception e) 
    {
      System.out.println("Exception while reading file data: " + e);
    } 
    //finally 
    //{
    //  // Always terminate the print job
    //  printJob.end();
    //  text.setText("Printing completed");
    //  return intErro;
    //}

    imprimeLinhaHistoricos(conn);

    System.out.println("- - - F I M - - -");

    return intErro;

  } //Fim printHistoricos()

  //============================ NOVO ==================================================
  public int imprimeLinhaHistoricos(
    Connection con
    ) 
  {
    int intErro = 0;
    // Print the file content
    text.setText("Imprimindo arquivo ..."); //Printing file...");

    Properties props = new Properties();
		
    //PrintJob 
    PrintJob printJob = Toolkit.getDefaultToolkit().getPrintJob(frame, "Print File", props);

    if (printJob == null) 
    {
      text.setText("Printing cancelled");
      return intErro;
    }

    int printerResolution = printJob.getPageResolution();
    topMargin  = printerResolution;			// 1 inch
    leftMargin = printerResolution/2;		// 0.5 inches
 
    Dimension pageSize = new Dimension(printJob.getPageDimension());
    pageSize.width    -= 2 *leftMargin;
    pageSize.height   -= 2 * topMargin;

    pageSize_height = pageSize.height;
    int intPageSize_Width = pageSize.width;

    try
    {
      String data = "";   
      font        = new Font("monospaced", Font.PLAIN, 7);
      // Set margin and clip
      Graphics graphics = printJob.getGraphics();
      graphics.translate(leftMargin, topMargin);	// Skip margins
      graphics.clipRect(0, 0, pageSize.width, pageSize.height);
      graphics.setFont(font);

      // Get font metrics from the printer graphics
      fontMetrics = graphics.getFontMetrics();
      fontHeight  = fontMetrics.getHeight();
      fontAscent  = fontMetrics.getAscent();

      int line    = fontAscent; // Pixel line on page
      int column  = 0;				// Pixel column on page

      maxLine = pageSize.height - fontHeight;
      int tabGap  = 8 * fontMetrics.stringWidth(" ");
      boolean isTab;					// True when we find a Tab

      file = new File("RelHistGfx.txt");

      BufferedReader bufferedReader = new BufferedReader(new FileReader(file));

      System.out.println("pageSize.width   : " + pageSize.width);
      System.out.println("printerResolution: " + printerResolution);
      System.out.println("pageSize.height  : " + pageSize.height);
      System.out.println("fontHeight       : " + fontHeight);
      System.out.println("maxLine          : " + maxLine);
      System.out.println("line             : " + line);
      System.out.println("contadorGlobalDeLinhas: " + contadorGlobalDeLinhas);
      //-------------- cabecalho pela primeira vez ---------------------
      //int intPagina = 0;

      text.setText("Printing started");
      //........... Primeiro cabecalho ................................
          //------------------------------------------------------------
          strCabecalhoHistorico = montarCabecalhoHistorico(
             conn,
             intPagina);
          line = inserirCabecalho(
                  strCabecalhoHistorico,
                  line       ,
                  fontHeight ,
                  fontMetrics,
                  graphics   
                  );

          line += fontHeight; 
          column = 0;
          bolCabecalho = false;
          //------------------------------------------------------------

      while((data = bufferedReader.readLine()) != null)
      {
        //................................................
        if (data.equals("")) 
        {
          data = " ";
        }
        //.................................................
        if (line > maxLine) 
        {
          intPagina += 1;
          //------------------------------------------------------------
          graphics.dispose();                        // Flush page
          graphics = printJob.getGraphics();         // Access to printer
          graphics.translate(leftMargin, topMargin); // Skip margins
          graphics.clipRect(0, 0, pageSize.width, pageSize.height);  //pageSize.width, pageSize.height);
          graphics.setFont(font);
          line = fontAscent;   contadorGlobalDeLinhas = 0;
          column = 0;
          //------------------------------------------------------------
          strCabecalhoHistorico = montarCabecalhoHistorico(
             conn,
             intPagina);
          line = inserirCabecalho(
                  strCabecalhoHistorico,
                  line       ,
                  fontHeight ,
                  fontMetrics,
                  graphics   
                  );

          line += fontHeight; 
          column = 0;
          bolCabecalho = false;
          //------------------------------------------------------------
        }//Fim if (line > maxLine
        //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++

        graphics.drawString(data, column, line); //token, column, line);
        line += fontHeight; 
        //===================================================================

      } //Fim while data = readLine() ...
//      graphics.dispose();


    } //Fim try
    catch(Exception e)
    {
      System.out.println("Excecao ao ler dados do arquivo: " + e); 
    }
    finally
    {
      printJob.end();
      text.setText("Printing completed");
    }
    return intErro;


  } //Fim imprimeLinhaBalancete

  //=============================== FIM NOVO =============================================
    //==============================================================

  //----------------------- salvarLinhas -------------------------------
  public int salvarLinhas(String linhaASalvar)
  {
     int intErro              = 0;
     int intCaractereExportar = 0;

     try
     {
        for(int intK = 0; intK < linhaASalvar.length(); intK++)
        {
          intCaractereExportar = linhaASalvar.charAt(intK); //, intK+1) ;
          fout.write(intCaractereExportar);
        }
        fout.write('\r');
        fout.write('\n');
     }
     catch(IOException e)
     {
       System.out.println("Erro de Arquivo de Saida");
     }


      return intErro;
   }
   //-------------------------------------------------------------------
 

  //---------------------------- main ----------------------------------
  public static void main(String[] args) 
  {

/*
    //Connection con = null;
    font = new Font("monospaced", Font.PLAIN, 7);
    final int intCriterio = 0;
    //ImprimeHistoricosGrafica imprimeHistoricosGrafica = new ImprimeHistoricosGrafica( con, intCriterio, font); //Connection con, int intCriterioA, Font fonte);   




    final ImprimeHistoricosGrafica ImprimeHistGrafica = new ImprimeHistoricosGrafica();


    final Connection con = null;


    font = new Font("monospaced", Font.PLAIN, 7);

    text.setEditable(false);
    frame.getContentPane().add(text, "Center");
    text.setText("Press \"Print\" to print"); 
    frame.getContentPane().add(button, "East");

    button.addActionListener(new ActionListener() 
    {
      public void actionPerformed(ActionEvent evt) 
      {
        ImprimeHistGrafica.printHistoricos(con, intCriterio, font);
      }
    });

    frame.pack();
    frame.addWindowListener(new WindowAdapter() 
    {
      public void windowClosing(WindowEvent evt) 
      {
        System.exit(0);
      }
    });
    frame.setVisible(true);
*/

  }

   //=========================================================
   public void ativarConexaoFirebird() 
   {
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
   //===================================================================================

  //----------------------------------------------------------------
  public String montarCabecalhoHistorico(
       Connection con,
       int intPaginaCorrente
       )
  {

     String strNomeDaEmpresa    = "";
     String strHistorico        = "";
     String strPag              = "";
     String strNumeroDaPagina   = "";
     String strPulaLinha        = "";
     String strPaginaCorrente   = "";

     String strMontarCabecalhoHistorico = "";

     int intComprimento         = 0;
     int intI                   = 0;
     int intErro                = 0;

     UParamFix    paramfix      = new UParamFix();
     UCalamGeral  calamgeral    = new UCalamGeral();
     UHistoricos  historicos    = new UHistoricos();

     strNomeDaEmpresa = paramfix.obterNomeDaEmpresa(conn); 
     strNomeDaEmpresa = strNomeDaEmpresa.trim();
     intComprimento   = strNomeDaEmpresa.trim().length();

     if(intComprimento > 40)
     {
        strNomeDaEmpresa = strNomeDaEmpresa.substring(0,40); 
     }
     else
     {
       for( intI = intComprimento; intI <= 40; intI++)
       {
          strNomeDaEmpresa = strNomeDaEmpresa + " ";
       }
     }
     //--------------------- pagina inicial -------------------------
     NumberFormat nf = NumberFormat.getInstance();

     intPaginaCorrente = intPaginaCorrente + 1;

     if(intPaginaCorrente > 99999)   
     {
        //801:  TextoDeErro := '801 A pagina inicial tem mais do que 5 d�gitos';
        strMontarCabecalhoHistorico = "-801"; //'Erro 801: A p�gina tem mais do que 5 d�gitos';
        return strMontarCabecalhoHistorico;
     }
     else
     {
       strPaginaCorrente = nf.format(intPaginaCorrente); 
       //............................     
       strPaginaCorrente = calamgeral.estofarTexto(strPaginaCorrente,
                              "0", //String strEstofo,
                              5,   //int    intTamanhoMaximo,
                              "A"  //String strLado A ou a = Antes; D ou d = Depois
                              );
       //............................

     }
     //--------------------------------

     //--------------------
     strHistorico   = " TABELA DE HISTORICOS                           PAG."; 
     strPulaLinha   =  "^"; //"^\r\n";//"^"; //"\r\n";   //#13#10;

       strMontarCabecalhoHistorico = strPulaLinha + strPulaLinha
          // + "Enxerto" + strPulaLinha
           + strNomeDaEmpresa 
           + strHistorico
           + strPaginaCorrente
          // + strPulaLinha
           + strPulaLinha;

     return strMontarCabecalhoHistorico;

  } //Fim montarCabecalhoHistorico
  //--------------------------------------------------------------
  //--------------------------------------------------------------
  public int inserirCabecalho(
    String      strCabecalhoHistorico,
    int         line,
    int         fontHeight,
    FontMetrics fontMetrics,
    Graphics    graphics  
    )
  {
    int    column   = 0; 
    int    intLen   = strCabecalhoHistorico.length();
    String strCarac = "";
    int    intI;      
        
    for(intI = 0; intI < intLen; intI++)
    {
       strCarac = strCabecalhoHistorico.substring(intI,intI + 1);

       if(strCarac.equals("^")) 
       {
         line += fontHeight;
         column = 0;                    
       } //Fim ^
       else
       {
         if(strCarac.equals("\r") || strCarac.equals("\n"))
         {
         }
         else
         {
            if (strCarac.equals("")) 
            {
              strCarac = "***";
            }
            //------------------------------------------------
            int stringWidth;
            stringWidth = fontMetrics.stringWidth(strCarac);
            //-----------------------------------------------
            graphics.drawString(strCarac, column, line);
            column += stringWidth;
          }
       }
    } //Fim for
    return line;
  }


} //Fim Class
//