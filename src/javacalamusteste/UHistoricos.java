package javacalamusteste;

//UHistoricos; //30/01/2006


import java.text.*;
import java.util.*;
import java.util.Date;

import java.io.*;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;



/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 * 
 * public String localizarTextoHistorico(int intCodHist) //NOVO
   public int verificarSeCodHistExiste(Connection con, int intCodHist)
   public int incluirUmaConta(Connection con, String strCODIGOHISTORICO, String strTEXTOHISTORICO  )
   public int alterarUmaConta(Connection con, String strCODIGOHISTORICO, String strTEXTOHISTORICO  )
   public int excluirUmHistorico(Connection con, String strCodigoHistorico)

   // trazido do Delphi - inacabado
   public int     aplicarAtualizacao()
   public int     +buscarMaiorCodigoDeHistorico() 
   public int     +cabecalho(int intMaxLinhas, String strPrimeiraPagina) 
   public void    cancelarOperacao()
   public void    cancelarUpdates()
   public int     +contagemDeRegistros()
   public void    editarRegistroExistente()
   public int     excluirRegistroEAplicar()
   public int     +exportarHistoricos()
   public void    gravarRegistro()
   public int     imprimirHistoricos(boolean bolOpcaoCodHist, int intMaxLinhas)
   public void    incluirRegistro(String ansTextHist)
   public void    incluirRegistroNovo()
          void    +leArquivoIni() throws IOException
   public int     localizarCodigoHistorico(Connection con, int intCodHist)
   public void    moverFimTabela()
   public void    moverInicioTabela()
   public void    moverRegistroAnterior()
   public void    moverRegistroSeguinte()
   public void    povoarCampos()
   public void    preencherRegistro(String ansCodHist, String ansTextHist)
   public void    refrescarDataSetProvider()
   public void    +retrieveDataHistoricosLTD( String strConsultaSQL )
   public void    +ordenarPorOrdemAlfabetica()
   public void    +ordenarPorOrdemNumerica()
   public int     pesquisarNoTextoDoHistorico( String strTextoDoHistorico)
   public int     pesquisarNoCodigoDoHistorico(String strCodigoDoHistorico)
   public String  recuperarTextoImpressao()
   public int     salvarTexto(int intMaxLinhas)
   public String  textoDeErro(int intCodErro)  //superado, transferido para CalamGeral
   public int     textoRepresentaNumeroInteiroPositivo(String ansTexto)
??   public int     verificarSeCodHistExiste(int intCodHist)  REEXAMINAR contra public int localizarCodigoHistorico(Connection con, int intCodHist)

   public boolean verSeTabelaVazia()
   public int verSeTabelaVazia(Connection con)

   private void   +acessarBD()


 */

public class UHistoricos
{

   int    FintCodigoHistorico = 0;
   String FansTextoHistorico  = "";

   String Fnomeempresa = "";

   String strImprimeHistorico = "";
   int    intNumPag           = 0; 
   int    intContaLinhas      = 0; 

   protected SimpleDateFormat m_frm;
   protected Vector           m_vector;
   protected Date             m_date;

   String nomeArq        = "JavaCalamus.ini";
   String nomeServidor   = "";
   String caminhoBD      = "";
   String strConsultaSQL = "";

   int    intCodigoHistorico   = 0;
   String strTextoHistorico = "";

   Connection conn = null;

   ResultSet results;
   int intContagemRegistros = 0;

   String linha = "";
   //String strNomeEmpresa;
   //String strPeriodoContabilInicio;
   //String strPeriodoContabilFim;
   //String strMascara;

   //.........................................
   public UHistoricos(Connection con)
   {
      conn = con;
      String strConsultaSQL;
      strConsultaSQL = "SELECT * FROM Historicos;";

      if(conn == null)
      {
        System.out.println("2. UHistoricos conn igual null");
      }
      else
      {
        System.out.println("2. UHistoricos conn NOT igual null");
      }

      abrirTabelaHistoricos(con, strConsultaSQL);
   }
   //.....................................................
   public UHistoricos()
   {
     intCodigoHistorico   = 0;
     strTextoHistorico = "";
   }
   //......................................................
   public UHistoricos( 
      int    cintCodigoHistorico,
      String cstrTextoHistorico)
   {
     intCodigoHistorico = cintCodigoHistorico;
     strTextoHistorico  = cstrTextoHistorico ;
   }
                  // fim Constructors
   //============== abrirTabelaHistoricos vom con ====================================
   private void abrirTabelaHistoricos(Connection con, String strConsultaSQL) 
   {
      System.out.println("UHistoricos Entrando em abrirTabelaHistoricos()");
      Connection conn = null;
      
      try
      {
        conn = con;// SelectApp.connect();
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL);  //teste);
        while (rs.next())
        {
          intCodigoHistorico = rs.getInt("CODIGOHISTORICO");
          strTextoHistorico  = rs.getString("TEXTOHISTORICO");
          //String linha = rs.getString("CODIGOHISTORICO")        + "  " +
                         rs.getString("TEXTOHISTORICO"); 
          //System.out.println(linha);
        }
        System.out.println("select realizado\n");
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no Historicos");
        e.printStackTrace();
      }
   } //Fim  abrirTabelaHistoricos com con
   //==================================================
      //============== abrirTabelaHistoricos sem con ====================================
   private void abrirTabelaHistoricos(String strConsultaSQL) 
   {
      System.out.println("UHistoricos Entrando em abrirTabelaHistoricos()");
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
      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL);  //teste);
        while (rs.next())
        {
          intCodigoHistorico = rs.getInt("CODIGOHISTORICO");
          strTextoHistorico  = rs.getString("TEXTOHISTORICO");
          //String linha = rs.getString("CODIGOHISTORICO")        + "  " +
                         rs.getString("TEXTOHISTORICO"); 
          //System.out.println(linha);
        }
        System.out.println("select realizado\n");
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no Historicos");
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
   }  //Fim  abrirTabelaHistoricos sem con
   //================================================================================
   //----------------------------------------------- 
   public int  aplicarAtualizacao() //: Integer;           //
   {
      return(-1);
   }
   //-----------------------------------------------
   //------------------------ BuscarMaiorCodigoDeHistorico ------------------------
   public int buscarMaiorCodigoDeHistorico() ////Connection con)
   {
     int intBuscarMaiorCodigoDeHistorico = 0;
     int intErro = 0;
     strConsultaSQL = "select max(*) from historicos"; 
     //Connection conn = con;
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
		//----------------------------------------------------
     //---------------------- Acessando o Firebird -----------------------
     //if(conn == null)
     //try 
     //{
     //    System.out.println("buscarMaiorCodigoDeHistorico - Conn = null");
     //  //ativarConexaoFirebird();
     //}  
     //catch(Exception ex)  //SQLException ex) //
     //{
     //  System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
     //  ex.printStackTrace();
     //}
     //--------------------------------------------------------
     //----------------------------------------------------
     if(contarLinhasTabelaHistoricos(conn) < 1)
     {
       //"103 A tabela de Historicos esta vazia"
       intErro = 103;
       return intErro;
     }
     //----------------------------------------------------
     //--------------------------------------------------------
     try 
     {
       strConsultaSQL = "Select max(CODIGOHISTORICO) as maxCodHist  From Historicos ";
       //......................................................
       Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL);
       while (rs.next())
       {
         intBuscarMaiorCodigoDeHistorico  = rs.getInt("maxCodHist"); 
       } 
     }  
     catch(SQLException e)
     {
        System.out.println("(2) SQL Exception... Erro dos Bravos");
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
     //---------------------------------------------------------------
     return (intBuscarMaiorCodigoDeHistorico);
   }
   //--------------------------------------------------------------------
   //--------------------------------------------------------------------
   public void cancelarOperacao()
   {

   }
   //-----------------------------------------------------------
   public void cancelarUpdates()
   {

   }
   //-----------------------------------------------------------
   //------------------------ContagemDeRegistros de Firebird ----------------------------------
   public int contagemDeRegistros()
   {
     int intContagemDeRegistros = 0;
     strConsultaSQL = "select count(*) from historicos"; 
     //.......................................
     try
     {
       this.leArquivoIni();
     }
     catch(IOException ioe)
     {

     }
     //.......................................
     Connection conn = null;
     PreparedStatement pst = null;
     try
     {
       Class.forName("org.firebirdsql.jdbc.FBDriver");
       conn = DriverManager.getConnection("jdbc:firebirdsql:" + nomeServidor + "/3050:" + caminhoBD  , "SYSDBA", "masterkey");
       pst = conn.prepareStatement(strConsultaSQL); //QUERY);

       ResultSet results = pst.executeQuery();
       results = pst.executeQuery();

       //------------------------------------------------
       results.next();
       FintCodigoHistorico = results.getInt(1);
       int conta = results.getInt(1);
       intContagemDeRegistros = conta;       
       //--------------------------------------------

     }
     catch(Exception ex)
     { 
        System.out.println("Catch: intContagemDeRegistros");
        intContagemDeRegistros = -1;
     }

     return (intContagemDeRegistros);

   }
   //----------------------------- Excluir Registro e Aplicar -------ESQUISITO --------------
   public int excluirRegistroEAplicar()
   {

     int intExcluirRegistroEAplicar = 0;

     ///if (DataModule1Basico.ClientDataSetHistoric.ApplyUpdates(0)  > 0 )
     {
       //111 Erro ao aplicar Apply Updates
       intExcluirRegistroEAplicar = 111;
     }
     return(intExcluirRegistroEAplicar);
   }
   //==========================================================
   //============================== exportarHistoricos com con -==========================
   public int exportarHistoricos(Connection con)
   {
     int    intContagemDeCampos = 0; 
     int    intI                = 0; 
     String ansArquivExport     = "";
     String strLinhaExportar    = "";
     int intCaractereExportar   = 0;
     int intErro                = 0;
     FileOutputStream fout;

     int intExportarHistoricos = 0;
     ansArquivExport = "";

     strConsultaSQL = "Select * From Historicos Order By codigohistorico";
     conn = con;
     //-----------------------------------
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
       System.out.println("1. Em exportarHistoricos  conn igual null");
    }
 
     //---------------------- Abrir arquivo de saida ---------------------     
     try
     {
       fout = new FileOutputStream("Historic.txt");
     }
     catch(FileNotFoundException e)
     {
       //"115 Erro ao abrir arquivo de saida Historic.txt"  
       intErro = 115;
       return(intErro);
     }
    //===================== Acessando o Firebird ==============================

    try
    {
      //...............................................
      if(conn == null)
      {
        //...............................................................
        try 
        {
//           ConectarFirebird fireBird  = new ConectarFirebird();
           conn = con;// fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
           }
           else
           {
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
           }
           new UPlanoContas();      //conn); 20220503
        }
        catch(Exception ex) 
        {
          ex.printStackTrace();
        }
      } 
      else
      {
        //System.out.println("conn diferente de null");
      }  //fim if..else
     //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
     //----------------------------------------------------
     if(contarLinhasTabelaHistoricos(conn) < 1)
     {
       //JOptionPane.showMessageDialog(null,"A tabela Historicos est� vazia");
       //"103 A tabela de Historicos esta vazia"
       intErro = 103;
       return intErro;
     }
     //----------------------------------------------------
     //......................................................
      Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
      ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
      while (rs.next())
      {
        intCodigoHistorico  = rs.getInt("CODIGOHISTORICO");
        strTextoHistorico   = rs.getString("TEXTOHISTORICO");
        //----------- gravar os caracteres da linha  ---------------------------
        strLinhaExportar = "\" " + intCodigoHistorico +  "^" +  strTextoHistorico.trim() + "\"" + "\n";
        try
        {
          for(int intK = 0; intK < strLinhaExportar.length(); intK++)
          {
            //intCaractereExportar = Integer.parseInt(strLinhaExportar.substring(intK, intK+1) );
            intCaractereExportar = strLinhaExportar.charAt(intK); //, intK+1) ;
              fout.write(intCaractereExportar);
          }
        }         
        catch(IOException e)
        {
           System.out.println("Erro de Arquivo de Saida");
        }
        //--------------------------------------
        //System.out.println(strLinhaExportar);
      } //Fim while
      System.out.println("select realizado\n");
    }  //Fim Try?
    catch(SQLException e)
    {
      System.out.println("(2) SQL Exception... Erro dos Bravos");
      e.printStackTrace();
    }
   //=======================================================================

   try
   {
     fout.close();
   }
   catch(Exception e)
   {
     System.out.println("erro ao fechar arquivo Historic.txt");
   }

     return(-1);

  } //Fim exportarHistoricos com con
  //-----------------------------------------------------------
   //============================== exportarHistoricos com con -==========================
   public int exportarHistoricos()
   {
     int    intContagemDeCampos = 0; 
     int    intI                = 0; 
     String ansArquivExport     = "";
     String strLinhaExportar    = "";
     int intCaractereExportar   = 0;
     int intErro                = 0;
     FileOutputStream fout;

     int intExportarHistoricos = 0;
     ansArquivExport = "";

     strConsultaSQL = "Select * From Historicos Order By codigohistorico";

     //-----------------------------------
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
            System.out.println("1. Em exportarHistoricos  conn igual null");
        }
        //---------------------- Abrir arquivo de saida ---------------------     
        try
        {
            fout = new FileOutputStream("Historic.txt");
        }
        catch(FileNotFoundException e)
        {
            //"115 Erro ao abrir arquivo de saida Historic.txt"  
            intErro = 115;
            return(intErro);
        }
        //===================== Acessando o Firebird ==============================
        try
        {
        //...............................................
     if(contarLinhasTabelaHistoricos(conn) < 1)
     {
       //JOptionPane.showMessageDialog(null,"A tabela Historicos est� vazia");
       //"103 A tabela de Historicos esta vazia"
       intErro = 103;
       return intErro;
     }
     //----------------------------------------------------
     //......................................................
      Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
      ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
      while (rs.next())
      {
        intCodigoHistorico  = rs.getInt("CODIGOHISTORICO");
        strTextoHistorico   = rs.getString("TEXTOHISTORICO");
        //----------- gravar os caracteres da linha  ---------------------------
        strLinhaExportar = "\" " + intCodigoHistorico +  "^" +  strTextoHistorico.trim() + "\"" + "\n";
        try
        {
          for(int intK = 0; intK < strLinhaExportar.length(); intK++)
          {
            //intCaractereExportar = Integer.parseInt(strLinhaExportar.substring(intK, intK+1) );
            intCaractereExportar = strLinhaExportar.charAt(intK); //, intK+1) ;
              fout.write(intCaractereExportar);
          }
        }         
        catch(IOException e)
        {
           System.out.println("Erro de Arquivo de Saida");
        }
        //--------------------------------------
        //System.out.println(strLinhaExportar);
      } //Fim while
      System.out.println("select realizado\n");
    }  //Fim Try?
    catch(SQLException e)
    {
      System.out.println("(2) SQL Exception... Erro dos Bravos");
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
   //=======================================================================
   try
   {
     fout.close();
   }
   catch(Exception e)
   {
     System.out.println("erro ao fechar arquivo Historic.txt");
   }
     return(-1);
  } //Fim exportarHistoricos sem con
  //==========================================================================================
    //------------------------- GravarRegistro -------------------------------------
   public void gravarRegistro()
   {
     ///DataModule1Basico.ClientDataSetHistoric.Post;
   }
   //--------------------------------------------------------------------------
   //------------------------------- IncluirRegistro -----------------------------
   //public void incluirRegistro(String ansTextHist)
   //{
   //  int BuscarMaiorCodigoDeHistorico;
   //}

   //--------------------------- IncluirRegistroNovo ------------------------------
   //public void incluirRegistroNovo()
   //{
   //  ///DataModule1Basico.ClientDataSetHistoric.Insert; //.Append;
   //}
   //-----------------------------------------------------------------------------
   //----------------------- leArquivoIni ---------------------------------------
   //===========================================================
   void leArquivoIni() throws IOException
   {
     BufferedReader br = new BufferedReader(new FileReader(nomeArq));
      caminhoBD         = br.readLine();     
      nomeServidor      = br.readLine();
      System.out.println(caminhoBD);
      System.out.println(nomeServidor);
     br.close();   
   }    
   //===========================================================

   //------------- PARCE NAO USADO ----------------------------------------------------------------
   //------------------------- LocalizarCodigoHistorico com Locate-----------------
   /*
   public int localizarCodigoHistorico(Connection con, int intCodHist)
   {
     int intErro = 0;
     UCalamGeral calamgeral = new UCalamGeral();

     if(intCodHist == 0)
     {
       //106 O C�digo do Hist�rico � sempre maior do que 0 (zero)
       intErro = 0; //106;
       return(intErro);
     }
 
     if( intCodHist < 0)
     {
       intErro = 106;
       return(intErro);
     }

    //===================== Acessando o Firebird ==============================
    conn = con;
    try
    {
      //...............................................
      if(conn == null)
      {
        //...............................................................
        try 
        {
 //          ConectarFirebird fireBird  = new ConectarFirebird();
           conn = con; // fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. UHistoricos localizarCodigoHistorico conn igual null");
           }
           else
           {
             System.out.println("2. UHistoricos localizarCodigoHistorico conec NOT igual null");
           }
           //new UPlanoContas(conn);      
        }
        catch(Exception ex) 
        {
          ex.printStackTrace();
        }
      } 
      //----------------------------------------------------
      if(contarLinhasTabelaHistoricos(conn) < 1)
      {
        //"103 A tabela de Historicos esta vazia"
        intErro = 103;
        return intErro;
      }
      //----------------------------------------------------

     //+++++++++++++++++++++++++++++++ 01110 +++++++++++++++++++++++++++++++++++++++++++++++++
     //......................................................
      strConsultaSQL = "select count(*) from historicos where CODIGOHISTORICO = " + intCodHist;
      //strConsultaSQL = "select * from historicos where CODIGOHISTORICO = " + intCodHist;
      Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
      ResultSet rs = stm.executeQuery(strConsultaSQL); 
      //------------------------------------------------
      rs.next();
      int conta = rs.getInt(1);
      //int conta = rs.getInt("CODIGOHISTORICO");
      if(conta < 1)
      //if(rs.wasNull() == true)
      {
        //100 Codigo do Hist�rico N�O encontrado
        intErro = 100;
      }
      //--------------------------------------------

      System.out.println("select realizado UHistoricos.localizarCodigoHistorico\n");
      //conn.rollback();
      //conn.setAutoCommit(true);
    }  //Fim Try?
    catch(SQLException e)
    {
      System.out.println("(2) SQL Exception... localizarCodigoHistorico ... Erro dos Bravos");
      e.printStackTrace();
    }
   //=======================================================================

     return(intErro);

   }

*/
   //-------------------------------- MoverFimTabela-------------------------------
   //public void moverFimTabela()
   //{
   //   ///DataModule1Basico.ClientDataSetHistoric.Last;
   //}

   /*
   //-------------------------------Mover para Inicio da Tabela ------------------
   public void moverInicioTabela()
   {
     strConsultaSQL = "Select * From Historicos Order By codigohistorico";
 
     //===================== Acessando o Firebird ==============================
     //.......................................
     try
     {
       this.leArquivoIni();
     }
     catch(IOException ioe)
     {
     
     }
     //.......................................

     Connection conn = null;
     try
     {
       Class.forName("org.firebirdsql.jdbc.FBDriver");
       conn = DriverManager.getConnection("jdbc:firebirdsql:"+ nomeServidor + "/3050:" + caminhoBD  , "SYSDBA", "masterkey"); //*dajanela*

       System.out.println("Sucesso na conexao!\n");

       Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
     //  rs.first();
       //--------------------------------------
       System.out.println("select realizado\n");
    }

    catch(ClassNotFoundException e)
    {
      System.out.println("excecao ClassNotFound...");
      e.printStackTrace();
    }
    catch(SQLException e)
    {
      System.out.println("(3) SQL Exception... Erro dos Bravos");
      e.printStackTrace();
    }
    finally
    {
      try
      {
        conn.close();
      }
      catch(SQLException onConClose)
      {
        System.out.println("erro ao fechar");
        onConClose.printStackTrace();
      }
    }
     //=======================================================================

      ///DataModule1Basico.ClientDataSetHistoric.First;
   }
*/
/*   
   //-------------------------- MoverParaRegistroAnterior -------------------------
   public void moverRegistroAnterior()
   {
      ///DataModule1Basico.ClientDataSetHistoric.Prior;
      ///if( DataModule1Basico.ClientDataSetHistoric.Bof == true) 
      ///  {DataModule1Basico.ClientDataSetHistoric.First;}
   }
 */  
/*
   //----------------------------------------------------------------------
   //procedure MoverRegistroSeguinte;        //ok
   //---------------------------Mover para Registro Seguinte ----------------------
   public void moverRegistroSeguinte()
   {
      ///DataModule1Basico.ClientDataSetHistoric.Next;
      ///if(DataModule1Basico.ClientDataSetHistoric.Eof == true)
      /// { DataModule1Basico.ClientDataSetHistoric.Last;}
   }
*/
/*   
   //----------------------------------------------------------------------
   //procedure PovoarCampos;                 //ok
   //---------------------- povoarCampos ----------------------------------
   public void povoarCampos()
   {
     ///FintCodigoHistorico =  DataModule1Basico.ClientDataSetHistoric.FieldByName('CodigoHistorico').AsInteger;
     ///FansTextoHistorico  =  DataModule1Basico.ClientDataSetHistoric.FieldByName('TextoHistorico').AsString;
   }
*/
   //----------------------------------------------------------------------
   /*
   //procedure PreencherRegistro(ansCodHist: AnsiString; ansTextHist: AnsiString);  //ok
   //---------------------------------- PreencherRegistro -------------------------
   public void preencherRegistro(String ansCodHist, String ansTextHist)
   {
     int intCodHist = 0;
     ///intCodHist = StrToInt(ansCodHist);

     int    intCodigoHistorico = intCodHist;
     String ansTextoHistorico  = ansTextHist;

     ///DataModule1Basico.ClientDataSetHistoric.FieldByName('CodigoHistorico').AsInteger = FintCodigoHistorico;
     ///DataModule1Basico.ClientDataSetHistoric.FieldByName('TextoHistorico').AsString   = FansTextoHistorico;
   }
   */

/*
   //----------------------------------------------------------------------
   //procedure RefrescarDataSetProvider;
   //------------------------------- RefrescarDataSetProvider ---------------------
   public void refrescarDataSetProvider()
   {
     ///DataModule1Basico.SQLDataSetHistoric.Close;
     ///DataModule1Basico.SQLDataSetHistoric.CommandText = "select * from historicos";
     ///DataModule1Basico.SQLDataSetHistoric.Open;
   }
*/
   /*
   //-------------------- retrieveDataHistoricosLTD -------------------------
   //static final String QUERY = "SELECT * from Historicos";
   //----------------- retrieveDataHistoricosLTD ----------------------------
   //-----------------------------------------------------------------------
   //procedure ReverterRegistro;             //ok
   //------------------------------ ReverterRegistro ------------------------------
   public void reverterRegistro()
   {
     ///DataModule1Basico.ClientDataSetHistoric.RevertRecord;
   }

   //-------------------------------------------------------------------------
   //procedure OrdenarPorOrdemAlfabetica;
   //---------------------- OrdenarPorOrdemAlfabetica-------------------------
   public void ordenarPorOrdemAlfabetica()
   {
      strConsultaSQL = "Select * From Historicos Order By textohistorico";
 
     //===================== Acessando o Firebird ==============================
     //.......................................
     try
     {
       this.leArquivoIni();
     }
     catch(IOException ioe)
     {
 
     }
     //.......................................

     Connection conn = null;
     try
     {
       Class.forName("org.firebirdsql.jdbc.FBDriver");
       conn = DriverManager.getConnection("jdbc:firebirdsql:"+ nomeServidor + "/3050:" + caminhoBD  , "SYSDBA", "masterkey"); //*dajanela*

       System.out.println("Sucesso na conexao!\n");

       Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
       //--------------------------------------
       System.out.println("select realizado\n");
    }

    catch(ClassNotFoundException e)
    {
      System.out.println("excecao ClassNotFound...");
      e.printStackTrace();
    }
    catch(SQLException e)
    {
      System.out.println("(4) SQL Exception... Erro dos Bravos");
      e.printStackTrace();
    }
    finally
    {
      try
      {
        conn.close();
      }
      catch(SQLException onConClose)
      {
        System.out.println("erro ao fechar");
        onConClose.printStackTrace();
      }
    }
     //=======================================================================
   }
*/
/*
   //-------------------------------------------------------------------------
   //procedure OrdenarPorOrdemNumerica;
   //-------------------- ordenarPorOrdemNumerica ---------------------------
   public void ordenarPorOrdemNumerica()
   {
     strConsultaSQL = "Select * From Historicos Order By codigohistorico";
 
     //===================== Acessando o Firebird ==============================
     //.......................................
     try
     {
       this.leArquivoIni();
     }
     catch(IOException ioe)
     {
 
     }
     //.......................................

     Connection conn = null;
     try
     {
       Class.forName("org.firebirdsql.jdbc.FBDriver");
       conn = DriverManager.getConnection("jdbc:firebirdsql:"+ nomeServidor + "/3050:" + caminhoBD  , "SYSDBA", "masterkey"); //*dajanela*

       System.out.println("Sucesso na conexao!\n");

       Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
       //--------------------------------------
       System.out.println("select realizado\n");
    }

    catch(ClassNotFoundException e)
    {
      System.out.println("excecao ClassNotFound...");
      e.printStackTrace();
    }
    catch(SQLException e)
    {
      System.out.println("(5) SQL Exception... Erro dos Bravos");
      e.printStackTrace();
    }
    finally
    {
      try
      {
        conn.close();
      }
      catch(SQLException onConClose)
      {
        System.out.println("erro ao fechar");
        onConClose.printStackTrace();
      }
    }
     //=======================================================================
   }
*/
  
   //------------------------------------------------------------------------
   //function  PesquisarNoTextoDoHistorico(strTextoDoHistorico: AnsiString): Integer;
   //------------------ pesquisarNoTextoDoHistorico -------------------------
   public int pesquisarNoTextoDoHistorico( String strTextoDoHistorico)
   {
     String strTextoPrincipal = "";
     int intPesquisarNoTextoDoHistorico = 0;

     if(strTextoDoHistorico.trim().equals("") ||
        strTextoDoHistorico.length() < 1 )
     {
       //'112 Faltou digitar o texto ou n�mero a pesquisar'
       intPesquisarNoTextoDoHistorico = 112;
       return(intPesquisarNoTextoDoHistorico);
     }

     strTextoPrincipal = "Select * From Historicos where upper(textohistorico) like upper(\'%" ;
     strTextoPrincipal = strTextoPrincipal + strTextoDoHistorico + "%'')" ;
    
      return(-1);
   }

   //--------------------------------------------------------------------------
   //function  PesquisarNoCodigoDoHistorico(strCodigoDoHistorico: AnsiString): Integer;
   //------------------------ pesquisarNoCodigoDoHistorico----------------------
   public int pesquisarNoCodigoDoHistorico(String strCodigoDoHistorico)
   {
     ///CalamGeral:        TCalamGeral;
     String strTextoPrincipal = "";
     int intErro              = 0;

     int intPesquisarNoCodigoDoHistorico = 0;

     if( strCodigoDoHistorico.trim().equals("") ||
         strCodigoDoHistorico.length() < 1 ) 
     {
       //'112 Faltou digitar o texto ou n�mero a pesquisar'
       intPesquisarNoCodigoDoHistorico = 112;
       return(intPesquisarNoCodigoDoHistorico);
     }

     if (intErro > 0 )
     {
        //'317 Apenas n�meros de 0 a 9 s�o permitidos'
        intPesquisarNoCodigoDoHistorico = 317;
        return(intPesquisarNoCodigoDoHistorico);
     }

     strTextoPrincipal = "Select * From Historicos  where codigohistorico = ";

     return(-1);
     
   }
 
   //-------------------------------------------------------------------------
   //function  RecuperarTextoImpressao: AnsiString;
   //--------------- recuperarTextoImpressao ---------------------------------
   /*
   public String recuperarTextoImpressao()
   {
     ///ArquivoTexto:      TextFile;
     String strFileName                = ""; //:       AnsiString;
     String strLinhaHistoricoRecup     = ""; //: AnsiString;
     String strHistoricoRecup          = ""; //: AnsiString;
     String strRecuperarTextoImpressao = "";

     ///AssignFile(ArquivoTexto,'RelHist.txt');
     ///Reset(ArquivoTexto);

     strHistoricoRecup = "";
 
     //while( not Eof(ArquivoTexto) ) //do
     {
       ///Readln(ArquivoTexto, strLinhaHistoricoRecup);
       strHistoricoRecup = strHistoricoRecup + strLinhaHistoricoRecup + "\n"; //#13 + #10;
     }
     strRecuperarTextoImpressao = strHistoricoRecup;
     ///CloseFile(ArquivoTexto);
     return(strRecuperarTextoImpressao);

   }
 */
   //------------------------------------------------------------------------
   //function  SalvarTexto(intMaxLinhas: Integer): Integer;
   //--------------------- salvarTexto --------------------------------------
   public int salvarTexto(int intMaxLinhas)
   {
     ///ArquivoTexto:    TextFile;
     String strFileName;
     String ansArquivExport;
     int    intLenImprimeHist;
     int    intI;
     String strCarac;
     int    intStatus;
     String strToken;

     int intSalvarTexto = 0;

     if(intMaxLinhas < 1)
     {
       //'23. MaxLinhas � menor do que 1'
       intSalvarTexto = 23;
       return(intSalvarTexto);
     }

     ansArquivExport = "";
     ///AssignFile(ArquivoTexto,"RelHist.txt");
     ///Rewrite(ArquivoTexto);

     intLenImprimeHist = strImprimeHistorico.length();
     if( intLenImprimeHist < 1)
     {
       //'109 O Texto est� vazio'
       intSalvarTexto = 109;
       return(intSalvarTexto);
     }

     intI      = 0;
     strCarac  = "";
     intStatus = 0;
     strToken  = "";

     for( intI = 0; intI < intLenImprimeHist; intI++)
     {
       strCarac = strImprimeHistorico.substring(intI,intI + 1);
       ///Write(ArquivoTexto, strCarac);
     }
     ///CloseFile(ArquivoTexto);

     return(-1);

   }

   //-------------------------------------------------------------------------
   //function  TextoDeErro(intCodErro: Integer):  AnsiString;          //ok
   //---------------------------------- TextoDeErro-------------------------------
   public String textoDeErro(int intCodErro)
   {
      String TextoDeErro = "";

      switch(intCodErro)
      {
        case   0: TextoDeErro = "0 Resultado Esperado"; break;
        case 100: TextoDeErro = "100 Codigo do Hist�rico n�o encontrado com locate";break;
        case 101: TextoDeErro = "101 O Texto do Historico esta vazio";break;
        case 102: TextoDeErro = "102 Nao ha texto SQL a executar - Digite o que vai pesquisar";break;
        case 103: TextoDeErro = "103 A tabela de Historicos esta vazia";break;
        case 104: TextoDeErro = "104 A tabela de Historicos NAO esta vazia";break;
        case 105: TextoDeErro = "105 O arquivo Historic.txt anterior foi excluido";break;
        case 106: TextoDeErro = "106 O C�digo do Hist�rico � sempre maior do que 0 (zero)";break;
        case 107: TextoDeErro = "107 O C�digo tem que ser um n�mero inteiro maior do que zero";break;
        case 108: TextoDeErro = "108 Codigo do Historico n�o encontrado com Lookup";break;
        case 109: TextoDeErro = "109 O Texto est� vazio";break;
        case 110: TextoDeErro = "110 O Texto n�o representa um numero inteiro positivo";break;
        case 111: TextoDeErro = "111 Erro ao aplicar Apply Updates";break;

      }
      return(TextoDeErro);

   }

   //------------------------------------------------------------------------- 
   //function  TextoRepresentaNumeroInteiroPositivo(ansTexto: ansiString): Integer; //ok
   //-------------------- TextoRepresentaNumeroInteiroPositivo ------------------
   public int textoRepresentaNumeroInteiroPositivo(String ansTexto)
   {
      String ansTextoLocal  = "";
      int    intComprimento = 0;
      int    intI           = 0;

      int    intTextoRepresentaNumeroInteiroPositivo = 0;

      ansTextoLocal  = ansTexto.trim();
      intComprimento = ansTextoLocal.length();
      if (intComprimento  < 1) 
      {
         //109 O Texto est� vazio
         intTextoRepresentaNumeroInteiroPositivo = 109;
         return(intTextoRepresentaNumeroInteiroPositivo);
      }

      for( intI = 0; intI < intComprimento; intI++)
      {
        if(ansTextoLocal.substring(intI,intI+1).equals("0") ||
           ansTextoLocal.substring(intI,intI+1).equals("1") ||
           ansTextoLocal.substring(intI,intI+1).equals("2") ||
           ansTextoLocal.substring(intI,intI+1).equals("3") ||
           ansTextoLocal.substring(intI,intI+1).equals("4") ||
           ansTextoLocal.substring(intI,intI+1).equals("5") ||
           ansTextoLocal.substring(intI,intI+1).equals("6") ||
           ansTextoLocal.substring(intI,intI+1).equals("7") ||
           ansTextoLocal.substring(intI,intI+1).equals("8") ||
           ansTextoLocal.substring(intI,intI+1).equals("9") )
        {
           //
        }
        else
        {
          //110 O Texto n�o representa um numero inteiro positivo
          intTextoRepresentaNumeroInteiroPositivo = 110;
          return(intTextoRepresentaNumeroInteiroPositivo);
        }
      }  //for

      return(-1);
   }


   //--------------------------------------------------------------------------
   //1. function  VerificarSeCodHistExiste(intCodHist: Integer): Integer; //ok
   //----------------- VerificarSeCodHistExiste com Lookup -----------------------
   public int verificarSeCodHistExiste(Connection con, int intCodHist)
   {
     int intErro = 0;

     if(intCodHist == 0)
     {
       //106 O C�digo do Hist�rico � sempre maior do que 0 (zero)
       intErro = 106;
       return(intErro);
     }
     if( intCodHist <= 0)
     {
       intErro = 106;
       return(intErro);
     }
     //..................................................
     long lngContagem = 0;
     //conn = 
     con = null;
     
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
	//----------------------------------------------------
     
     //------------------------ Acessando o Firebird ------------------------
     try
     {
        //...............................................
        //if(conn == null)
        //{
        //  //...............................................................
        //  try 
        //  {
//      //      ConectarFirebird fireBird  = new ConectarFirebird();
        //     conn = conn = con; // fireBird.abrirBD();
        //     if(conn == null)
        //     {
        //       System.out.println("1. UHistoricos retrieveDataPCLTD conec igual null");
        //     }
        //    else
        //    {
        //     System.out.println("2. UHistoricos retrieveDataPCLTD conec NOT igual null");
        //    }
        //  }
        //  catch(Exception ex) 
        //  {
        //    ex.printStackTrace();
        //  }
        //} 
        //else
        //{
        //}  //fim if..else
        //......................................................
        //--------------------- Ver se Codigo do Historico existe --------
        Statement stm = conn.createStatement(); 
        strConsultaSQL = "select count(*) from historicos where codigohistorico = " + intCodHist;  
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
        rs.next();
        if(rs.getLong(1) < 1)
        {
          //"100 Codigo do Hist�rico n�o encontrado"
          intErro = 100;
        }
      }
      catch(SQLException e) //fim (1)
      {
        System.out.println("(2) SQL Exception... Erro dos Bravos");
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
      return(intErro);
   } //Fim verificarSeCodHistExiste
   //=============== 2. VerificarSeCodHistExiste sem con ==============
   public int verificarSeCodHistExiste(int intCodHist)
   {
     int intErro = 0;
     if(intCodHist == 0)
     {
       //106 O C�digo do Hist�rico � sempre maior do que 0 (zero)
       intErro = 106;
       return(intErro);
     }
     if( intCodHist <= 0)
     {
       intErro = 106;
       return(intErro);
     }
     //..................................................
     long lngContagem = 0;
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
		//----------------------------------------------------
     //------------------------ Acessando o Firebird ------------------------
     try
     {
        //--------------------- Ver se Codigo do Historico existe --------
        Statement stm = conn.createStatement(); 
        strConsultaSQL = "select count(*) from historicos where codigohistorico = " + intCodHist;  
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
        rs.next();
        if(rs.getLong(1) < 1)
        {
          //"100 Codigo do Hist�rico n�o encontrado"
          intErro = 100;
        }
      }
      catch(SQLException e) //fim (1)
      {
        System.out.println("(2) SQL Exception... Erro dos Bravos");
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
      return(intErro);
   } //Fim VerificarSeCodHistExiste sem con
   //===========================================================
   //--------------------------------------------------------------------------
   //function  VerSeTabelaVazia: Boolean;             //ok
   //---------------------- verSeTabelaVazia com con ----------------------------------
   //02220
   public int verSeTabelaVazia(Connection con) //"103 A tabela de Historicos esta vazia"
   {
     int intErro = 0;
     long lngContagem = 0;
     //conn = con;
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
		//----------------------------------------------------
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       //if(conn == null)
       //{
        //...............................................................
        ///ry 
        //{
//      //     ConectarFirebird fireBird  = new ConectarFirebird();
        //   conn = conn = con; // fireBird.abrirBD();
        //   if(conn == null)
        //   {
        //     System.out.println("1. UHistoricos retrieveDataPCLTD conec igual null");
        //   }
        //   else
        //   {
        //     System.out.println("2. UHistoricos retrieveDataPCLTD conec NOT igual null");
        //   }
        //   //new UPlanoContas(conn);      
        //}
        //catch(Exception ex) 
        //{
        //  ex.printStackTrace();
        //}
      //} 
     // else
     // {
//   //     System.out.println("conn diferente de null");
     // }  //fim if..else
      //......................................................
         //--------------------- Ver se Tabela Plano de Contas Vazio --------
         Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
         strConsultaSQL = "select count(*) from historicos";  
         ResultSet rs = stm.executeQuery(strConsultaSQL); 
         rs.next();
         if(rs.getLong(1) < 1)
         {
           //"103 A tabela de Historicos esta vazia"
           intErro = 103;
         }
      }
      catch(SQLException e) //fim (1)
      {
        System.out.println("(2) SQL Exception... Erro dos Bravos");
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
      return(intErro);

   } //Fim verSeTabelaVazia com con

   //==========================================================
   //========================= verSeTabelaVazia sem  con =============================
    public int verSeTabelaVazia() //"103 A tabela de Historicos esta vazia"
   {
     int intErro = 0;
     long lngContagem = 0;
     //conn = con;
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
		//----------------------------------------------------
     try
     {
         //--------------------- Ver se Tabela Plano de Contas Vazio --------
         Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
         strConsultaSQL = "select count(*) from historicos";  
         ResultSet rs = stm.executeQuery(strConsultaSQL); 
         rs.next();
         if(rs.getLong(1) < 1)
         {
           //"103 A tabela de Historicos esta vazia"
           intErro = 103;
         }
      }
      catch(SQLException e) //fim (1)
      {
        System.out.println("(2) SQL Exception... Erro dos Bravos");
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
      return(intErro);

   } //Fim verSeTabelaVazia sem  con 
   //==========================================================

   // ==================== Acessar BD Firebird =================

   //-----------------------------------------------------------------
   private void acessarBD()
   {
     //.......................................
     try
     {
       this.leArquivoIni();
     }
     catch(IOException ioe)
     {

     }
     //.......................................

    Connection conn = null;
    String teste = "SELECT * FROM historicos;";
    try
    {
      Class.forName("org.firebirdsql.jdbc.FBDriver");
      conn = DriverManager.getConnection("jdbc:firebirdsql:"+ nomeServidor + "/3050:" + caminhoBD  , "SYSDBA", "masterkey"); //*dajanela*

      //System.out.println("Sucesso na conexao!\n");

      Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
      ResultSet rs = stm.executeQuery(teste);
      rs.next();
      while (rs.next())
      {
        FintCodigoHistorico = rs.getInt("CODIGOHISTORICO");
        FansTextoHistorico  = rs.getString("TEXTOHISTORICO");

        //String linha = rs.getInt("CODIGOHISTORICO") + "  " + rs.getString("TEXTOHISTORICO");
        //System.out.println(linha);
      }

      //System.out.println("select realizado\n");
    }
    catch(ClassNotFoundException e)
    {
      System.out.println("excecao ClassNotFound...");
      e.printStackTrace();
    }
    catch(SQLException e)
    {
      System.out.println("(6) SQL Exception... Erro dos Bravos");
      e.printStackTrace();
    }
    finally
    {
      try
      {
        conn.close();
      }
      catch(SQLException onConClose)
      {
        System.out.println("erro ao fechar");
        onConClose.printStackTrace();
      }
   }

 }

  //===========================================================
  //================== importarHistoricos cem con =================
  public int importarHistoricos(Connection con)
  {
    int intErro     = 0; 
    String strLinha = "";
    //String strLinhaTokens = ""; 
    String strToken = "";
    int intI        = 0;
    StringTokenizer stTokenizer;

    int intContaTokens = 0;
    //------------------------------
    //.......................................
    String intCodigoHistorico = "";
    String strTextoHistorico  = "";
    //.........................................
    //String strMascara               = ""; 
    //String lngUltimaConta           = "";
    //String intUltimoHistorico       = "";
    //String lngUltimaClave           = "";
    //String datPeriodoContabilInicio = "";
    //String datPeriodoContabilFim    = "";
    //.........................................


    UCalamGeral  calamgeral  = new UCalamGeral();

     //----------------------- Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
//            ConectarFirebird fireBird  = new ConectarFirebird();
            conn = conn = con; // fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. UHistoricos importarHistoricos conn igual null");
            }
            else
            {
              System.out.println("2. UHistoricos importarHistoricos conn NOT igual null");
            }
            //new UPlanoContas(conn);      
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
         //.............................................
       } 
       else
       {
         //System.out.println("3. UHistoricos importarHistoricos conn diferente de null");
       }  //fim if..else
       //......................................................
     }  //Fim Try

     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(4) SQL Exception... 6. Erro dos Bravos -- UHistoricos importarHistoricos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

    //------------------------------
    byte buff[] = new byte[1];
    try 
    {
      InputStream fileIn = new FileInputStream("Historic.txt");
      while(( intI =  fileIn.read(buff)) != -1)
      {
        String strCaractere = new String(buff);
        if(strCaractere.equals("\n") == true)
        {
        //System.out.println(strLinha);

          intContaTokens = 0;
          stTokenizer = new StringTokenizer(strLinha,"^");
          //----------------------------------------------
          while(stTokenizer.hasMoreElements())
          {
            strToken = "";
            strToken += stTokenizer.nextElement();
            //System.out.println(strToken);
            intContaTokens += 1;
            //------------------------------

            switch(intContaTokens)
            {
              case  1:
               intCodigoHistorico = strToken;
               break;
              case  2:
               strTextoHistorico  = strToken;
               break;
          } //Fim switch
          //------------------------------

         } //Fim while

         //.............................................
         strConsultaSQL = "INSERT INTO HISTORICOS VALUES ("
           + ""   + intCodigoHistorico + ","
           + "'"  + strTextoHistorico  + "')";

           //+ "'"  + strMascara               + "',"
           //+ ""   + lngUltimaConta           + ","
           //+ ""   + intUltimoHistorico       + ","
           //+ ""   + lngUltimaClave           + ","
           //+ "'"  + calamgeral.ajeitarData(datPeriodoContabilInicio.trim()) + "',"
           //+ "'"  + calamgeral.ajeitarData(datPeriodoContabilFim.trim())    + "')";


     //System.out.println(strConsultaSQL);

          try 
          {
            Statement stm = conn.createStatement(); 
            int intUpdateCount = stm.executeUpdate(strConsultaSQL);
          }
          catch(SQLException ex) //Exception ex)  //
          {
            System.out.println("(2) SQL Exception... 7. Erro dos Bravos");
            ex.printStackTrace();
          }

          //..........................................
          strLinha = "";
        }
        else
        {
          if(strCaractere.equals("\"") == true || strCaractere.equals("\r") == true)
          {
          }
          else
          { 
             strLinha += strCaractere;
          }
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
    return intErro;
  } //Fim importarHistoricos cem con
  //====================================================
//================== importarHistoricos sem con =================
  public int importarHistoricos()
  {
    int intErro     = 0; 
    String strLinha = "";
    String strToken = "";
    int intI        = 0;
    StringTokenizer stTokenizer;
    int intContaTokens = 0;
    //.......................................
    String intCodigoHistorico = "";
    String strTextoHistorico  = ""; 
    //.........................................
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
		//----------------------------------------------------
		UCalamGeral  calamgeral  = new UCalamGeral();
     //----------------------- Acessando o Firebird ------------------------
    //------------------------------
    byte buff[] = new byte[1];
    try 
    {
      InputStream fileIn = new FileInputStream("Historic.txt");
      while(( intI =  fileIn.read(buff)) != -1)
      {
        String strCaractere = new String(buff);
        if(strCaractere.equals("\n") == true)
        {
        //System.out.println(strLinha);
          intContaTokens = 0;
          stTokenizer = new StringTokenizer(strLinha,"^");
          //----------------------------------------------
          while(stTokenizer.hasMoreElements())
          {
            strToken = "";
            strToken += stTokenizer.nextElement();
            //System.out.println(strToken);
            intContaTokens += 1;
            //------------------------------
            switch(intContaTokens)
            {
              case  1:
               intCodigoHistorico = strToken;
               break;
              case  2:
               strTextoHistorico  = strToken;
               break;
          } //Fim switch
          //------------------------------

         } //Fim while
         //.............................................
         strConsultaSQL = "INSERT INTO HISTORICOS VALUES ("
           + ""   + intCodigoHistorico + ","
           + "'"  + strTextoHistorico  + "')";
			//System.out.println(strConsultaSQL);

          try 
          {
            Statement stm = conn.createStatement(); 
            int intUpdateCount = stm.executeUpdate(strConsultaSQL);
          }
          catch(SQLException ex) //Exception ex)  //
          {
            System.out.println("(2) SQL Exception... 7. Erro dos Bravos");
            ex.printStackTrace();
          }
          //..........................................
          strLinha = "";
        }
        else
        {
          if(strCaractere.equals("\"") == true || strCaractere.equals("\r") == true)
          {
          }
          else
          { 
             strLinha += strCaractere;
          }
        }
      }
    }
    catch(FileNotFoundException e) 
    {
    }
    catch(IOException e) 
    {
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
    //------------------------------
    return intErro;
  } //Fim importarHistoricos sem con
  //====================================================
  public int  esvaziarTabelaHistoricos(Connection con)
  {
     int intErro = 0;

     //---------------------- Acessando o Firebird ----------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
//            ConectarFirebird fireBird  = new ConectarFirebird();
            conn = conn = con; // fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. UHistoricos esvaziarTabelaHistoricos conn igual null");
            }
            else
            {
              System.out.println("2. UHistoricos esvaziarTabelaHistoricos conn NOT igual null");
            }
            new UPlanoContas();      //conn);   20220503
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
         //.............................................
         strConsultaSQL = "DELETE FROM Historicos";
         Statement stm = conn.createStatement();

         int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         //.............................................
   
       } 
       else
       {
         //System.out.println("conn diferente de null");
       }  //fim if..else
       //......................................................

     }  //Fim Try

     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(3) SQL Exception... 5. Erro dos Bravos UHistoricos esvaziarTabelaHistoricos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

     return (intErro);

  } //Fim esvaziarParametrosVariaveis
  //=====================================================

  //=====================================================
   //------------------- contar linhas -------------
   public long contarLinhasTabelaHistoricos(Connection con) 
   {
      String strConsultaSQL = "";
      //strConsultaSQL = "Select count(*) as contagem from historicos";

      //if(conn == null){ System.out.println("###### conn = null #####");}
//===========================================================
     //con = null;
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
		//----------------------------------------------------
     //------------------------ Acessando o Firebird ------------------------
     //-----------------------------------
        //Connection conn =null;
        try
        {
            conn = SelectApp.connect();
        }
        catch(Exception ex)
        {
             ex.printStackTrace();
        }
		//------------------------------------
       //...............................................
       if(conn == null)
       {
         System.out.println(">>>>>> conn igual a null contarLinhas <<<<<<");
         //...............................................................
         try 
         { 
 //          ConectarFirebird fireBird  = new ConectarFirebird();
           conn = con; // fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. UPlanoContas contarLinhas con igual null");
           }
           else
           {
             System.out.println("2. UPlanoContas contarLinhas con NOT igual null");
           }
           //new UPlanoContas(conn);      
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
       } 
       else
       {
         //System.out.println("conn diferente de null verificarSeCodigoHistoricoExiste");
       }  //fim if..else
       //......................................................
      //long lngContagem = 0;
      int intContagem = 0;
      strConsultaSQL = "Select count(*) as contagem from historicos";

      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        //lngContagem = rs.getLong(1);
        intContagem = rs.getInt("contagem");
        return intContagem ;

      }

      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no UHistoricos contarLinhasTabelaHistoricos");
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
      return  intContagem;  //lngContagem;

   } //Fim contarLinhas com con
   //========================================================================
      //=========== contarLinhasTabelaHistoricos sem con ==================
   public long contarLinhasTabelaHistoricos() 
   {
		String strConsultaSQL = "";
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
		//----------------------------------------------------
		int intContagem = 0;
		strConsultaSQL = "Select count(*) as contagem from historicos";

		try
		{
				Statement stm = conn.createStatement();
				ResultSet rs = stm.executeQuery(strConsultaSQL); 
				rs.next(); 
				intContagem = rs.getInt("contagem");
				return intContagem ;
		}
		catch(SQLException e)
		{
			System.out.println("SQL Exception... Erro dos Bravos no UHistoricos contarLinhasTabelaHistoricos");
			e.printStackTrace();
		}
		finally 
		{
			if (conn != null) {
			try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
		}
        return  intContagem;  //lngContagem;

   } //Fim  contarLinhasTabelaHistoricos sem con
   //===================================================


  //============== obterTextoDoHistorico com con o======================================
  public String  obterTextoDoHistorico(Connection con, int intCodigoHistorico) 
  {
     String strTextoDoHistorico = "";
     //int intErro = 0;
     long lngContagem = 0;
     //conn = con;
     con = null;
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
	//----------------------------------------------------
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       ////...............................................
       //if(conn == null)
      // {
      //  System.out.println(">>>>>> conn igual a null verificarSeCodigoReduzidoExiste <<<<<<");
      //  //...............................................................
      //  try 
      //  {
//    //       ConectarFirebird fireBird  = new ConectarFirebird();
      //     conn = conn = con; // fireBird.abrirBD();
      //     if(conn == null)
      //     {
      //       System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
      //     }
      //     else
      //     {
      //       System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
      //     }
      //     //new UPlanoContas(conn);      
      //  }
      //  catch(Exception ex) 
      //  {
      //    ex.printStackTrace();
      //  }
      //} 
      //else
      //{
      //  //System.out.println("conn diferente de null verificarSeCodigoHistoricoExiste");
      //}  //fim if..else
      //......................................................
      //conn.setAutoCommit(false);
      //......................................................
      if(intCodigoHistorico < 1)
      {
         //"100 Codigo do Hist�rico n�o encontrado"
         //intErro = 200;
         strTextoDoHistorico = "-100";
         return(strTextoDoHistorico);
      }
      //--------------------- Ver se Codigo do Historico existe --------
      Statement stm = conn.createStatement();
      strConsultaSQL = "select count(*) from historicos where CODIGOHISTORICO = " + intCodigoHistorico;  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strTextoDoHistorico = "-100";
         return strTextoDoHistorico; 
       }
      stm = conn.createStatement();
      strConsultaSQL = "select * from historicos where CODIGOHISTORICO = " + intCodigoHistorico;  

       rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       strTextoDoHistorico = rs.getString("TEXTOHISTORICO");
       strTextoDoHistorico = strTextoDoHistorico.trim();

    }
    catch(SQLException e) //fim (1)
    {
        System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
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

    return strTextoDoHistorico;

  } //Fim obterTextoDoHistorico com con 
    //============== obterTextoDoHistorico com con o======================================
  public String  obterTextoDoHistorico(int intCodigoHistorico) 
  {
     String strTextoDoHistorico = "";
     //int intErro = 0;
     long lngContagem = 0;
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
	//----------------------------------------------------

     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
      if(intCodigoHistorico < 1)
      {
         //"100 Codigo do Hist�rico n�o encontrado"
         //intErro = 200;
         strTextoDoHistorico = "-100";
         return(strTextoDoHistorico);
      }
      //--------------------- Ver se Codigo do Historico existe --------
      Statement stm = conn.createStatement();
      strConsultaSQL = "select count(*) from historicos where CODIGOHISTORICO = " + intCodigoHistorico;  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strTextoDoHistorico = "-100";
         return strTextoDoHistorico; 
       }
      stm = conn.createStatement();
      strConsultaSQL = "select * from historicos where CODIGOHISTORICO = " + intCodigoHistorico;  

       rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       strTextoDoHistorico = rs.getString("TEXTOHISTORICO");
       strTextoDoHistorico = strTextoDoHistorico.trim();

    }
    catch(SQLException e) //fim (1)
    {
        System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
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

    return strTextoDoHistorico;

  } //Fim obterTextoDoHistorico sem con 
  //===================================================================================


  //=======================i incluirUmaConta com con ============================================
  public int incluirUmaConta(Connection con, String strCODIGOHISTORICO, String strTEXTOHISTORICO  )
  {
     int intErro = 0;
     //int intI    = 0;
     //------------------------------
     Connection conn = con;
     //------------------------------
     UCalamGeral  calamgeral    = new UCalamGeral();
     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     {
       //
        System.out.println("incluirUmaConta -- conn = ull");
     }
     //--------------------------------------------------------
     //System.out.println("  >>>> Iniciando <<<<");

     //--------------------------------------------------------  
     //strConsultaSQL = "INSERT INTO HISTORICOS VALUES ("              
     //     + " CODIGOHISTORICO = " + strCODIGOHISTORICO.trim()     + ", "
     //     + " TEXTOHISTORICO  = '" + strTEXTOHISTORICO.trim()     + "'" 
     //       ;

     strConsultaSQL = "INSERT INTO HISTORICOS VALUES ("
           + ""  + strCODIGOHISTORICO.trim()  + ","
           + "'"  + strTEXTOHISTORICO.trim()  + "')";


        System.out.println(strConsultaSQL);
         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }
         //.............................................


        return intErro;
    }//Fim incluirUmaCont com con
    //=============== incluirUmaConta sem con =======================================
    public int incluirUmaConta(String strCODIGOHISTORICO, String strTEXTOHISTORICO  )
    {
	int intErro = 0;
	//------------------------------
	//UCalamGeral  calamgeral = new UCalamGeral();
	//--------------------------------------------------------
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
            System.out.println("1.(:-( Conexao conn igual null incluirUmaConta(String strCODIGOHISTORICO, String strTEXTOHISTORICO");
	}
	else
	{
             System.out.println("2. (:-)= Conexao conn NOT null incluirUmaConta(String strCODIGOHISTORICO, String strTEXTOHISTORICO");
	}
	//--------------------------------------------------------  
	strConsultaSQL = "INSERT INTO HISTORICOS VALUES ("
           + strCODIGOHISTORICO.trim()  + ","
           + "'"  + strTEXTOHISTORICO.trim()  + "')";

	 System.out.println(strConsultaSQL);
         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos - incluirUmaConta(String strCODIGOHISTORICO, String strTEXTOHISTORICO  )");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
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
         //.............................................
	return intErro;
    } //Fim incluirUmaConta sem con
	//==============================================================
  
  //==================== alterarUmaConta com con ==========================================
  public int alterarUmaConta(Connection con, 
          String strCODIGOHISTORICO, String strTEXTOHISTORICO  )
  {
     int intErro = 0;
     //int intI        = 0;
     //------------------------------
     Connection conn = con;
     //------------------------------
     UCalamGeral  calamgeral = new UCalamGeral();
     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     {
         System.out.println("alterarUmaConta - conn = null");
         //ativarConexaoFirebird();
     }
     //--------------------------------------------------------
     //System.out.println("  >>>> Iniciando <<<<");

     //--------------------------------------------------------  
     strConsultaSQL = "UPDATE HISTORICOS SET "              
          + " TEXTOHISTORICO   = '" + strTEXTOHISTORICO.trim()     + "'"   
          + " where  CODIGOHISTORICO  = " + strCODIGOHISTORICO.trim();
         System.out.println(strConsultaSQL);
         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }
         //.............................................


    return intErro;
  } //Fim alterarUmaConta com con
  	//==================== alterarUmaConta sem con ==========================================
	public int alterarUmaConta(  String strCODIGOHISTORICO, String strTEXTOHISTORICO  )
	{
		int intErro = 0;
		//UCalamGeral  calamgeral = new UCalamGeral();
		//---------------------------------------------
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
		//----------------------------------------------------
		//--------------------------------------------------------  
		strConsultaSQL = "UPDATE HISTORICOS SET "              
          + " TEXTOHISTORICO   = '" + strTEXTOHISTORICO.trim()     + "'"   
          + " where  CODIGOHISTORICO  = " + strCODIGOHISTORICO.trim();
         System.out.println("Alterar " + strConsultaSQL);
         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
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
         //.............................................


		return intErro;
	} //Fim alterarUmaConta sem con
	//================================================================================
  //=========================== excluirUmHistorico com con =======================  
  public int excluirUmHistorico(Connection con, String strCodigoHistorico)  
  {
     int intErro = 0;
     strCodigoHistorico = strCodigoHistorico.trim();
     //...............................................
     Connection conn = con;
     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     try 
     {
         System.out.println("excluirUmHistorico - conn = null");
         //ativarConexaoFirebird();
     }  
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     UCalamGeral calamgeral = new UCalamGeral();
     // -------- verificar se strCodigoReduzido � um numero inteiro positivo
     intErro = calamgeral.conferirNumeroInteiro(strCodigoHistorico);
     if(intErro > 0)
     {
        return intErro;
     }
     // -------- verificar se este Codigo Reduzido existe
     int intCodigoReduzido = 0;
     intCodigoReduzido = Integer.parseInt(strCodigoHistorico);
//%%##
     //intErro = verificarSeCodHistExiste(conn, Integer.parseInt(strCodigoHistorico));
     intErro = verificarSeCodHistExiste(Integer.parseInt(strCodigoHistorico));
     if(intErro > 0)
     {
        return intErro;
     }
     //......... excluir o registro da conta .........................
     strConsultaSQL = "DELETE FROM Historicos  WHERE CODIGOHISTORICO = " + strCodigoHistorico.trim();
     System.out.println(strConsultaSQL);
     try
     {
       //strConsultaSQL = "DELETE FROM Historicos  WHERE CODIGOHISTORICO = " + strCodigoHistorico.trim();
       Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       int intUpdateCount = stm.executeUpdate(strConsultaSQL);

       System.out.println(" >>>>>>>>>>> Executou DELETE de um Registro FROM Historicos <<<<<<<<<<<");
       //.............................................
     }  //Fim Try
     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos -- excluirUmaConta");
       ex.printStackTrace();
     }
     //--------------------------------------------------------


    return intErro;
  }
     //=============== VerificarSeCodHistExiste sem con ==============
    //=========================== excluirUmHistorico sem con =======================  
  public int excluirUmHistorico(String strCodigoHistorico)  
  {
     int intErro = 0;
     strCodigoHistorico = strCodigoHistorico.trim();
     //...............................................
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
		//----------------------------------------------------
     //--------------------------------------------------------
     UCalamGeral calamgeral = new UCalamGeral();
     // -------- verificar se strCodigoReduzido � um numero inteiro positivo
     intErro = calamgeral.conferirNumeroInteiro(strCodigoHistorico);
     if(intErro > 0)
     {
        return intErro;
     }
     // -------- verificar se este Codigo Reduzido existe
     int intCodigoReduzido = 0;
     intCodigoReduzido = Integer.parseInt(strCodigoHistorico);
     intErro = verificarSeCodHistExiste(Integer.parseInt(strCodigoHistorico));
     if(intErro > 0)
     {
        return intErro;
     }
     //......... excluir o registro da conta .........................
     strConsultaSQL = "DELETE FROM Historicos  WHERE CODIGOHISTORICO = " + strCodigoHistorico.trim();
     System.out.println(strConsultaSQL);
     try
     {
       //strConsultaSQL = "DELETE FROM Historicos  WHERE CODIGOHISTORICO = " + strCodigoHistorico.trim();
       Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       int intUpdateCount = stm.executeUpdate(strConsultaSQL);

       System.out.println(" >>>>>>>>>>> Executou DELETE de um Registro FROM Historicos <<<<<<<<<<<");
       //.............................................
     }  //Fim Try
     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos -- excluirUmaConta");
       ex.printStackTrace();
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
     //--------------------------------------------------------
    return intErro;
  } //Fim excluirUmHistorico sem con
  //==========================================================

  /*
   public int verificarSeCodHistExiste(int intCodHist)
   {
     int intErro = 0;
     if(intCodHist == 0)
     {
       //106 O C�digo do Hist�rico � sempre maior do que 0 (zero)
       intErro = 106;
       return(intErro);
     }
     if( intCodHist <= 0)
     {
       intErro = 106;
       return(intErro);
     }
     //..................................................
     long lngContagem = 0;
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
		//----------------------------------------------------
     //------------------------ Acessando o Firebird ------------------------
     try
     {
        //--------------------- Ver se Codigo do Historico existe --------
        Statement stm = conn.createStatement(); 
        strConsultaSQL = "select count(*) from historicos where codigohistorico = " + intCodHist;  
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
        rs.next();
        if(rs.getLong(1) < 1)
        {
          //"100 Codigo do Hist�rico n�o encontrado"
          intErro = 100;
        }
      }
      catch(SQLException e) //fim (1)
      {
        System.out.println("(2) SQL Exception... Erro dos Bravos");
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
      return(intErro);
   } //Fim VerificarSeCodHistExiste sem con
*/  
   //===========================================================
     //----------------- localizarTextoHistorico novo -----------------
    public String localizarTextoHistorico(int intCodHist)
    {
		String strTextoHistorico = "";
		if(intCodHist <= 0)
		{
			//106 O Codigo do Historico e sempre maior do que 0 (zero)
			strTextoHistorico = "erro 106 O Codigo do Historico e sempre maior do que 0 (zero";
			return strTextoHistorico;
		}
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
	//----------------------------------------------------
		String strErro;
		String strConsultaSQL = "select codigohistorico,  textohistorico from historicos  where codigohistorico = " + intCodHist ;
		Statement stm;
             try {
			stm = conn.createStatement();
                //} catch (SQLException ex) {
                //    Logger.getLogger(UHistoricos.class.getName()).log(Level.SEVERE, null, ex);
                //}
			ResultSet rs = stm.executeQuery( strConsultaSQL); 
			//try 
			//{   
			if (rs.next()) {
				strTextoHistorico  = rs.getString("textohistorico");
                                return strTextoHistorico;
			} else {
				//100 Codigo do Historico Nao encontrado
				strTextoHistorico = "Erro 100 Codigo do Historico Nao encontrado";
                                return strTextoHistorico;
			}

                }	//}  //Fim Try
		catch(SQLException e)
		{
			System.out.println("validarDadosLancamAux sem (2) SQL Exception... 9. Erro dos Bravos");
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
		return strTextoHistorico;
	} //Fim localizarTextoHistorico novo
	//=================================================
  
  //================================== Implementacao =============================
  public static void main(String[] args) 
  {
      
 
    String strMensagemDeErro = "";
    int intResultado         = 0;
    //Connection conec         = null;
    UCalamGeral calamgeral   = new UCalamGeral();
    UHistoricos historicos   = new UHistoricos();
    String strConsultaSQL    = "Select * from historicos"; //"UPDATE HISTORICOS SET TEXTOHISTORICO   = 'Leasing/Safra no.75515727-3 Teste ' where  CODIGOHISTORICO  = 97";
    Connection conn = null;
    String resposta = "";
    
    try
    {
        conn = SelectApp.connect();
        historicos.importarHistoricos();
        //System.out.println("UHistoricos 30/01/2006\n");
        //historicos.exportarHistoricos(conn); 
        //intResultado = historicos.localizarCodigoHistorico(conn,15); //30); //
        //historicos.consultIdEmUmReg(1);
        //resposta = historicos.localizarTextoHistorico(51);
        //System.out.println("resposta = " + resposta);

        //historicos.incluirUmaConta("21", "Segundo Direto de Main em UHistoricos"  );
        //historicos.alterarUmaConta(  "21", "Segundo Direto de Main alterado em main"  );
 	//historicos.excluirUmHistorico("20");

        //strMensagemDeErro = calamgeral.textoDeErro(intResultado);       
        //System.out.println("Resultado: " + strMensagemDeErro);//intResultado);      //

        //historicos.esvaziarTabelaHistoricos(conn);  // importarHistoricos(conec);
        //intResultado = historicos.verificarSeCodHistExiste(conn, 3);
        //System.out.println("Resultado: " + calamgeral.textoDeErro(intResultado));     

     //intResultado =  historicos.alterarUmaConta(conec, "97", "Leasing/Safra no.75515727-3 Teste"  );
     //intResultado =  historicos.incluirUmaConta(conec, "98", "Teste de Inclusao"  );
       //historicos.abrirTabelaHistoricos(strConsultaSQL);
       //intResultado  = historicos.exportarHistoricos(conn);   //buscarMaiorCodigoDeHistorico(conec);
       //System.out.println(intResultado);
    }
    catch(Exception ex)
    {
      ex.printStackTrace();
    }
  }
     //=========================================================

  public void ativarConexaoFirebird(Connection con)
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
//            ConectarFirebird fireBird  = new ConectarFirebird();
            conn = con; // fireBird.abrirBD();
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
     

  } //Fim ativarConexaoFirebird
  //################################################################################################
            //=============================================================		
		public HistoricosDados consultIdEmUmReg(int IdProcurado)
		{       
			 HistoricosDados historicDados = new  HistoricosDados();
                         if(IdProcurado < 1){
                             IdProcurado = 1;
                         }
			//-------------------------------------------------
			Connection conn = null;
			try
			{
				conn = SelectApp.connect();
			}
			catch(Exception ex)
			{
				ex.printStackTrace();
			}
     
			String strConsultaSQL = "";
			strConsultaSQL = "select codigohistorico, textohistorico  from historicos  where  codigohistorico = " + IdProcurado;
			//------------------------------------
			if(conn == null)
			{
                            System.out.println("1.(:-( Conexao conn igual null");
			}
			else
			{
                             System.out.println("2. (:-)= Conrexao conn NOT null");
			}
			System.out.println("<< " + strConsultaSQL);
			//-----------------------------------  
			try
			{
				Statement stm = conn.createStatement();
				ResultSet rs = stm.executeQuery(strConsultaSQL); 
				
				historicDados.setCodigohistorico(Integer.parseInt(rs.getString("codigohistorico")));
				historicDados.setTextohistorico(rs.getString("textohistorico"));
				//--------------------------------
                                System.out.println("consultIdEmUmReg: " + historicDados.getCodigohistorico()  + " , " + historicDados.getTextohistorico() ); 
			}
			catch(SQLException e)
			{
				System.out.println("JCT SQL Exception... Erro dos Bravos");
				e.printStackTrace();
			}
			finally {
				if (conn != null) {
					try {
						conn.close(); // <-- This is important
					} catch (SQLException e) {
						/* handle exception */
					}
				}
			}
			return historicDados;
		
		} //Fim consultIdEmUmReg
		//============================================	
                //======================== 08/05/2022 =====================================		
		public HistoricosDados consultIdEmUmReg(int IdProcurado, int intDirecao) //intDirecao 1 = a mesma, 2 = anterior, 3 = seguinte
		{       
			 HistoricosDados historicDados = new  HistoricosDados();
                        if(IdProcurado < 1){
                            IdProcurado = 1;
                        }
			//-------------------------------------------------
			Connection conn = null;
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
			String strConsultaSQL = "";
			switch(intDirecao)
			{
				case 1: //direto
					strConsultaSQL = "select codigohistorico, textohistorico  from historicos  where  codigohistorico = " + IdProcurado;
					break;
				case 2: //anterior
					strConsultaSQL = "SELECT codigohistorico, textohistorico  FROM historicos  WHERE  codigohistorico < "  + IdProcurado + " ORDER BY codigohistorico DESC LIMIT 1 ";
					break;
				case 3: //seguinte
					strConsultaSQL = "SELECT codigohistorico, textohistorico  FROM historicos  WHERE  codigohistorico > "  + IdProcurado + " ORDER BY codigohistorico LIMIT 1 ";
					break;
				default:
					System.out.println("UHistoricos.consultIdEmUmReg(int IdProcurado, int intDirecao) so 1 a 3");
					return historicDados;
			}
			System.out.println("UHistoricos.consultIdEmUmReg(int IdProcurado, int intDirecao)\n " + strConsultaSQL);
			//-----------------------------------  
			try
			{
				Statement stm = conn.createStatement();
				ResultSet rs = stm.executeQuery(strConsultaSQL); 
				
				historicDados.setCodigohistorico(Integer.parseInt(rs.getString("codigohistorico")));
				historicDados.setTextohistorico(rs.getString("textohistorico"));
				//--------------------------------
                                System.out.println("consultIdEmUmReg: " + historicDados.getCodigohistorico()  + " , " + historicDados.getTextohistorico() ); 
			}
			catch(SQLException e)
			{
				System.out.println("JCT SQL Exception... Erro dos Bravos");
				e.printStackTrace();
			}
			finally {
				if (conn != null) {
					try {
						conn.close(); // <-- This is important
					} catch (SQLException e) {
						/* handle exception */
					}
				}
			}
			return historicDados;
		
		} //Fim consultIdEmUmReg(int IdProcurado, int intDirecao)
		//============================================	

  //###############################################################################################
} //fim classe



class  HistDados 
{
   public Integer  m_CODIGOHISTORICO;
   public String   m_TEXTOHISTORICO;

   public HistDados(
      int    CODIGOHISTORICO,
      String TEXTOHISTORICO)
  {
    m_CODIGOHISTORICO = new Integer(CODIGOHISTORICO);
    m_TEXTOHISTORICO  = TEXTOHISTORICO;
  }
}