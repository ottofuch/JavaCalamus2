package javacalamusteste;

//UPlanoContas  30-01-2006

import java.text.*;
import java.util.*;
import java.util.Date;

import java.io.*;
import java.sql.*;

import java.util.Stack;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

   

 

public class UPlanoContas
{

   Connection conn = null;
   String strConsultaSQL = "";

   static String etiqueta = "UPlanoContas.java 30-01-2006";

   //.........................................
   private long   lngCodigoReduzido;        //Integer
   private String strTipoDeConta;           //Char(1)
   private String strCodigoDeClassificacao; //Char(20)
   private String strNomeDaConta;           //Char(40)
   private double dblSaldoIniciacao;        //Numeric(12,2)  flag
   private double lngGrau;                  //SmallInt
   private String strDataInic;              //Date
   private String strDataFin;               //Date
   private double dblSaldInicDeb;           //Numeric(12,2)
   private double dblSaldInicCred;          //Numeric(12,2)
   private double dblMovDeb;                //Numeric(12,2)
   private double dblMovCred;               //Numeric(12,2)
   private double dblSaldFinDeb;            //Numeric(12,2)
   private double dblSaldFinCred;


   //.........................................
  // public UPlanoContas(Connection con )
   //{
      //conn = con;
      ///strConsultaSQL = "SELECT * FROM PlanoDeContas;";

      //if(conn == null)
      //{
      ///  System.out.println("2. Em UPlanoContas conn igual null");
      //}
      //else
      //{
      //  System.out.println("2. UPlanoContas conn NOT igual null");
      ///}
     /// abrirTabelaPlanoDeContas(strConsultaSQL,conn);
   //}

   public UPlanoContas()
   {
     lngCodigoReduzido        = 0;
     strTipoDeConta           = "";
     strCodigoDeClassificacao = "";
     strNomeDaConta           = "";
     dblSaldoIniciacao        = 0;
     lngGrau                  = 0;
     strDataInic              = "";
     strDataFin               = "";
     dblSaldInicDeb           = 0;
     dblSaldInicCred          = 0;
     dblMovDeb                = 0;
     dblMovCred               = 0;
     dblSaldFinDeb            = 0;
     dblSaldFinCred           = 0;
   }


   public UPlanoContas(
    long   clngCodigoReduzido,
    String cstrTipoDeConta,
    String cstrCodigoDeClassificacao,
    String cstrNomeDaConta,
    double cdblSaldoIniciacao,
    long   clngGrau,
    String cstrDataInic,
    String cstrDataFin,
    double cdblSaldInicDeb,
    double cdblSaldInicCred,
    double cdblMovDeb,
    double cdblMovCred,
    double cdblSaldFinDeb,
    double cdblSaldFinCred)

   {
     lngCodigoReduzido        = clngCodigoReduzido       ;
     strTipoDeConta           = cstrTipoDeConta          ;
     strCodigoDeClassificacao = cstrCodigoDeClassificacao;
     strNomeDaConta           = cstrNomeDaConta          ;
     dblSaldoIniciacao        = cdblSaldoIniciacao       ;
     lngGrau                  = clngGrau                 ;
     strDataInic              = cstrDataInic             ;
     strDataFin               = cstrDataFin              ;
     dblSaldInicDeb           = cdblSaldInicDeb          ;
     dblSaldInicCred          = cdblSaldInicCred         ;
     dblMovDeb                = cdblMovDeb               ;
     dblMovCred               = cdblMovCred              ;
     dblSaldFinDeb            = cdblSaldFinDeb           ;
     dblSaldFinCred           = cdblSaldFinCred          ;

   }

   //==================================================
   public String obterDataInicial(Connection con, String strSeparador)
   {
     String strDataInicial = "";
     con = null;
     //strConsultaSQL = "Select first(1) * From PlanoDeContas where tipodeconta = 'A' ";
     strConsultaSQL = "Select * From PlanoDeContas where tipodeconta = 'A' limit(1)";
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
       // //...............................................................
       // try 
       // {
//     //      ConectarFirebird fireBird  = new ConectarFirebird();
       //    conn = con; // fireBird.abrirBD();
       //    if(conn == null)
       //    {
       //      System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
       //    }
       //    else
       //    {
       //      System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
       //    }
        //   new UPlanoContas();       //conn);  20220503
        //}
        //catch(Exception ex) 
        //{
        //  ex.printStackTrace();
        //}
      //} 
      //else
      //{
      //  //System.out.println("conn diferente de null");
      //}  //fim if..else
      //......................................................
        if(contarLinhasTabelaPlanoDeContas() < 1) //conn) < 1)
        {
             System.out.println("A tabela PlanoDeContas est� vazia");
              //"206 A tabela PlanoDeContas est� vazia"
            return "-206";
        }
      //........................................................  //.TYPE_SCROLL_INSENSITIVE

        Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY , ResultSet.CONCUR_READ_ONLY);//);
        ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
        while (rs.next())
        {
            strDataInic               = rs.getString("DATAINIC");              // 7);
            //strDataFin                = rs.getString("DATAFIN");               // 8);
            strDataInicial = strDataInic.trim();  
        //--------------------------------------
       } //Fim while

     }  //Fim Try?
     catch(SQLException e)
     {
      System.out.println("(2A) SQL Exception... Erro dos Bravos");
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
      UCalamGeral calamgeral = new UCalamGeral();
      strSeparador = "-";
      strDataInicial = calamgeral.converterDataJavaParaAAAAMMDDseparadorHifen(strDataInic, strSeparador); //...converterDataJavaParaDDMMAAAA(strDataInicial,strSeparador); //".");
      return(strDataInicial);

   } //Fim obterDataInicial 

   //============================================================================
   public String obterDataFinal(Connection con, String strSeparador)
   {
     String strDataFinal = "";
     con = null;
     //strConsultaSQL = "Select first(1) * From PlanoDeContas where tipodeconta = 'A' ";
     strConsultaSQL = "Select * From PlanoDeContas where tipodeconta = 'A' limit(1)";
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
       // //...............................................................
       // try 
       // {
//     //      ConectarFirebird fireBird  = new ConectarFirebird();
       //    conn =  con; // fireBird.abrirBD();
       //    if(conn == null)
       //    {
       //      System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
       //    }
       //    else
       //    {
       //      System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
       //    }
       //    new UPlanoContas();    //  conn); 20220503
       // }
        //catch(Exception ex) 
        //{
        //  ex.printStackTrace();
        //}
      //} 
      //else
      //{
       // //System.out.println("conn diferente de null");
       //}  //fim if..else
      //......................................................
/* */     
   if(contarLinhasTabelaPlanoDeContas() < 1) //conn) < 1)
   {
     System.out.println("A tabela PlanoDeContas esta vazia");
     //"206 A tabela PlanoDeContas est� vazia"
     return "-206";
   }
/**/
      //......................................................//.TYPE_SCROLL_INSENSITIVE
      Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY , ResultSet.CONCUR_READ_ONLY);//);
      ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
      while (rs.next())
      {
        //strDataInic               = rs.getString("DATAINIC");              // 7);
        strDataFin                = rs.getString("DATAFIN");               // 8);
        strDataFinal = strDataFin.trim();  
        //--------------------------------------
       } //Fim while

     }  //Fim Try?
     catch(SQLException e)
     {
      System.out.println("(2B) SQL Exception... Erro dos Bravos");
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
      UCalamGeral calamgeral = new UCalamGeral();
      strDataFinal = calamgeral.converterDataJavaParaDDMMAAAA(strDataFinal, strSeparador); //".");
      return(strDataFinal);

   } //Fim obterDataFinal 

   //============================================================================
   private void abrirTabelaPlanoDeContas(String strConsultaSQL, Connection con)
   {
     conn =con;  
     if(conn == null)
     {
       System.out.println("Em abrirTabelaPlanoDeContas conn igual null");
     }

      System.out.println("UPlanoContas Entrando em abrirTabelaPlanoDeContas()");
      //String teste = "SELECT * FROM PlanoDeContas;";

      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL);  //teste);
        while (rs.next())
        {
          lngCodigoReduzido        = rs.getLong("CODIGOREDUZIDO");
          strTipoDeConta           = rs.getString("TIPODECONTA");
          strCodigoDeClassificacao = rs.getString("CODIGODECLASSIFICACAO");
          strNomeDaConta           = rs.getString("NOMEDACONTA");
          dblSaldoIniciacao        = rs.getDouble("SALDOINICIACAO");
          lngGrau                  = rs.getLong("GRAU");
          strDataInic              = rs.getString("DATAINIC");
          strDataFin               = rs.getString("DATAFIN");
          dblSaldInicDeb           = rs.getDouble("SALDINICDEB");
          dblSaldInicCred          = rs.getDouble("SALDINICCRED");
          dblMovDeb                = rs.getDouble("MOVDEB");
          dblMovCred               = rs.getDouble("MOVCRED");
          dblSaldFinDeb            = rs.getDouble("SALDFINDEB");
          dblSaldFinCred           = rs.getDouble("SALDFINCRED");

          String linha = rs.getString("CODIGOREDUZIDO")        + "  " +
                         rs.getString("TIPODECONTA")           + "  " +
                         rs.getString("CODIGODECLASSIFICACAO") + "  " +
                         rs.getString("NOMEDACONTA")           + "  " +
                         rs.getString("SALDOINICIACAO")        + "  " +
                         rs.getString("GRAU")                  + "  " +
                         rs.getString("DATAINIC")              + "  " +
                         rs.getString("DATAFIN")               + "  " +
                         rs.getString("SALDINICDEB")           + "  " +
                         rs.getString("SALDINICCRED")          + "  " +
                         rs.getString("MOVDEB")                + "  " +
                         rs.getString("MOVCRED")               + "  " +
                         rs.getString("SALDFINDEB")            + "  " +
                         rs.getString("SALDFINCRED");

          //System.out.println(linha);
        }

        System.out.println("select realizado\n");
      }

      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
       e.printStackTrace();
      }
//      finally
//      {
//        try
//        {
//          conn.close();
//        }
//        catch(SQLException onConClose)
//        {
//          System.out.println("erro ao fechar");
//          onConClose.printStackTrace();
//        }
//      }

   }  //Fim abrirTabelaPlanoDeContas


   //==================================================
   //----------------- exportarPlanoDeContas ----------------------
   public int exportarPlanoDeContas(Connection con)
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
     
   con = null;
   //-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
		//------------------------------------
		if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
		else{System.out.println("2. (:-)= Conrexao conn NOT null");}
		//----------------------------------------------------


     strConsultaSQL = "Select * From PlanoDeContas Order By CodigoDeClassificacao";
     conn = con;
     Connection conn = konn; //null;
     //---------------------- Abrir arquivo de saida ---------------------     
     try
     {
       fout = new FileOutputStream("PlanCont.txt");
     }
     catch(FileNotFoundException e)
     {
       //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
       intErro = 221;
       return(intErro);
     }
    //------------------------ Acessando o Firebird ------------------------

    try
    {
      //...............................................
      if(conn == null)
      {
        //...............................................................
        try 
        {
           conn =  con; // SelectApp.connect();
           //ConectarFirebird fireBird  = new ConectarFirebird();
           //conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
           }
           else
           {
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
           }
           new UPlanoContas();       // 20220503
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
     //......................................................
      Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
      ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
      while (rs.next())
      {
        //.........................................
        //intCodigoReduzido
        //strTipoDeConta
        //strCodigoDeClassificacao
        //strNomeDaConta
        //dblSaldoIniciacao
        //intGrau
        //strDataInic
        //strDataFin
        //dblSaldInicDeb
        //dblSaldInicCred
        //dblMovDeb
        //dblMovCred
        //dblSaldFinDeb
        //dblSaldFinCred
        //.........................................

        lngCodigoReduzido         = rs.getLong("CODIGOREDUZIDO");          // 1);
        strTipoDeConta            = rs.getString("TIPODECONTA");           // 2);
        strCodigoDeClassificacao  = rs.getString("CODIGODECLASSIFICACAO"); // 3);
        strNomeDaConta            = rs.getString("NOMEDACONTA");           // 4);
        dblSaldoIniciacao         = rs.getDouble("SALDOINICIACAO");        // 5);
        lngGrau                   = rs.getLong("GRAU");                    // 6);
        strDataInic               = rs.getString("DATAINIC");              // 7);
        strDataFin                = rs.getString("DATAFIN");               // 8);
        dblSaldInicDeb            = rs.getDouble("SALDINICDEB");           // 9);
        dblSaldInicCred           = rs.getDouble("SALDINICCRED");          //10);
        dblMovDeb                 = rs.getDouble("MOVDEB");                //11);
        dblMovCred                = rs.getDouble("MOVCRED");               //12);
        dblSaldFinDeb             = rs.getDouble("SALDFINDEB");            //13);
        dblSaldFinCred            = rs.getDouble("SALDFINCRED");           //14);

        //intCodigoHistorico  = rs.getInt("CODIGOHISTORICO");
        //strTextoHistorico   = rs.getString("TEXTOHISTORICO");
        //----------- gravar os caracteres da linha  ---------------------------
        //strLinhaExportar = "\" " + intCodigoHistorico +  "^" +  strTextoHistorico.trim() + "\"" + "\n";
        strLinhaExportar = "\" " 
            + lngCodigoReduzido +  "^"
            + strTipoDeConta.trim() +  "^"
            + strCodigoDeClassificacao.trim() +  "^"
            + strNomeDaConta.trim() +  "^"
            + dblSaldoIniciacao //+  "^"
          //  + lngGrau +  "^"
          //  + strDataInic.trim() +  "^"
          //  + strDataFin.trim() +  "^"
          //  + dblSaldInicDeb +  "^"
          //  + dblSaldInicCred +  "^"
          //  + dblMovDeb +  "^"
          //  + dblMovCred +  "^"
          //  + dblSaldFinDeb +  "^"
          //  + dblSaldFinCred +  "^"
            + "\"" + "\n";
        try
        {
//System.out.print(strLinhaExportar);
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
      //System.out.println("select realizado\n");
    }  //Fim Try?
    catch(SQLException e)
    {
      System.out.println("(2C) SQL Exception... Erro dos Bravos");
      e.printStackTrace();
    }
   //---------------------------------------------------------------

   try
   {
     fout.close();
   }
   catch(Exception e)
   {
     System.out.println("erro ao fechar arquivo PlanCont.txt");
   }


/* ...

     if (DataModule1Basico.SQLDataSetHistoric.IsEmpty = true )
     {
        intExportarHistoricos = 103; // '103 A tabela de Historicos esta vazia'
     }

       //-------------------------------------------------------
         if( DataModule1Basico.SQLDataSetHistoric.Fields[intI].IsNull == true)
         {
            ansArquivExport = ansArquivExport + " ";
         }
         ///else
         {
            ///ansArquivExport = ansArquivExport + Trim(DataModule1Basico.SQLDataSetHistoric.Fields[intI].AsString);
         }
         if (intI < (intContagemDeCampos - 1) )
         {
            ansArquivExport = ansArquivExport  + "^";
         }
         else
         {
            ansArquivExport = ansArquivExport  + "\"\"";
         }


       }
       //-------------------------------------------------------
... */
     return(intErro); //-1);
   } //Fim exportarPlanoDeContas

   //==================================================
   public int exportarPlanoDeContasComSaldos(Connection con)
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
     con = null;
     
     
     strConsultaSQL = "Select * From PlanoDeContas Order By CodigoDeClassificacao";
     //conn = con;
     //-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
		//------------------------------------
		if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
		else{System.out.println("2. (:-)= Conrexao conn NOT null");}
		//----------------------------------------------------
     Connection conn = konn; //null;
     //---------------------- Abrir arquivo de saida ---------------------     
     try
     {
       fout = new FileOutputStream("PlanContSaldos.txt");
     }
     catch(FileNotFoundException e)
     {
       //"222 Erro ao abrir arquivo de saida PlanContSaldos.txt"  
       intErro = 222;
       return(intErro);
     }
    //------------------- Acessando o Firebird -----------------------------

    try
    {
      //...............................................
      if(conn == null)
      {
        //...............................................................
        try 
        {
           conn =  con; // SelectApp.connect();
           //ConectarFirebird fireBird  = new ConectarFirebird();
           //conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
           }
           else
           {
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
           }
           new UPlanoContas();      //conn);   20220503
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
     //......................................................
      Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
      ResultSet rs = stm.executeQuery(strConsultaSQL); //teste);
      while (rs.next())
      {
        lngCodigoReduzido         = rs.getLong("CODIGOREDUZIDO");          // 1);
        strTipoDeConta            = rs.getString("TIPODECONTA");           // 2);
        strCodigoDeClassificacao  = rs.getString("CODIGODECLASSIFICACAO"); // 3);
        strNomeDaConta            = rs.getString("NOMEDACONTA");           // 4);
        dblSaldoIniciacao         = rs.getDouble("SALDOINICIACAO");        // 5);
        lngGrau                   = rs.getLong("GRAU");                    // 6);
        strDataInic               = rs.getString("DATAINIC");              // 7);
        strDataFin                = rs.getString("DATAFIN");               // 8);
        dblSaldInicDeb            = rs.getDouble("SALDINICDEB");           // 9);
        dblSaldInicCred           = rs.getDouble("SALDINICCRED");          //10);
        dblMovDeb                 = rs.getDouble("MOVDEB");                //11);
        dblMovCred                = rs.getDouble("MOVCRED");               //12);
        dblSaldFinDeb             = rs.getDouble("SALDFINDEB");            //13);
        dblSaldFinCred            = rs.getDouble("SALDFINCRED");           //14);

        //----------- gravar os caracteres da linha  ---------------------------
        strLinhaExportar = "\" " 
            + lngCodigoReduzido +  "^"
            + strTipoDeConta.trim() +  "^"
            + strCodigoDeClassificacao.trim() +  "^"
            + strNomeDaConta.trim() +  "^"
            + dblSaldoIniciacao + "^"
            + lngGrau +  "^"
            + strDataInic.trim() +  "^"
            + strDataFin.trim() +  "^"
            + dblSaldInicDeb +  "^"
            + dblSaldInicCred +  "^"
            + dblMovDeb +  "^"
            + dblMovCred +  "^"
            + dblSaldFinDeb +  "^"
            + dblSaldFinCred +  "^"
            + "\"" + "\n";
        try
        {
//System.out.print(strLinhaExportar);            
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
      //System.out.println("select realizado\n");
    }  //Fim Try?
    catch(SQLException e)
    {
      System.out.println("(2D) SQL Exception... Erro dos Bravos");
      e.printStackTrace();
    }
    //-----------------------------------------------------------

   try
   {
     fout.close();
   }
   catch(Exception e)
   {
     System.out.println("erro ao fechar arquivo PlanCont.txt");
   }

/* ...
     if (DataModule1Basico.SQLDataSetHistoric.IsEmpty = true )
     {
        intExportarHistoricos = 103; // '103 A tabela de Historicos esta vazia'
     }

       //-------------------------------------------------------
         if( DataModule1Basico.SQLDataSetHistoric.Fields[intI].IsNull == true)
         {
            ansArquivExport = ansArquivExport + " ";
         }
         ///else
         {
            ///ansArquivExport = ansArquivExport + Trim(DataModule1Basico.SQLDataSetHistoric.Fields[intI].AsString);
         }
         if (intI < (intContagemDeCampos - 1) )
         {
            ansArquivExport = ansArquivExport  + "^";
         }
         else
         {
            ansArquivExport = ansArquivExport  + "\"\"";
         }
       }
       //-------------------------------------------------------
... */
     return(intErro); 
   }  //Fim exportarPlanoDeContasComSaldos


   //==================================================
   

  public int PesquisarNoNomeDaConta(String strNomeDaConta)
  {
    String strTextoPrincipal;

    strTextoPrincipal = "select * from planodecontas where upper(nomedaconta) like upper('%" ;
    strTextoPrincipal = strTextoPrincipal + strNomeDaConta + "%')" ;

    //DataModule1Basico.SQLDataSetPlanCont.Active := false;
    //DataModule1Basico.SQLDataSetPlanCont.CommandText := strTextoPrincipal; //'Select * From PlanoDeContas Order By codigodeclassificacao';
    //DataModule1Basico.SQLDataSetPlanCont.Active := true;
    //DataModule1Basico.ClientDataSetPlanCont.Active := false;
    //DataModule1Basico.ClientDataSetPlanCont.Active := true;

    return 0;
  } //Fim PesquisarNoNomeDaConta



  //====================================================================
//
  public int dunga(Connection con, int intInicialMovimentoFinal, String strComplementoDigitado)
  {
    //-----------------------------------------------------
    int    intContagemDeCampos = 0; 
    int    intI                = 0; 
    String ansArquivExport     = "";
    String strLinhaExportar    = "";
    int intCaractereExportar   = 0;
    int intErro                = 0;
    FileOutputStream fout;

    int intExportarHistoricos  = 0;
    ansArquivExport            = "";

    String strDataInicial      = "";
    String strDataFinal        = "";
    String strDataLancam       = "";
    String strArquivoTexto     = "";
    con = null;
    //-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
		//------------------------------------
		if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
		else{System.out.println("2. (:-)= Conrexao conn NOT null");}
		//----------------------------------------------------
    
    Connection conn = konn; //null;
    //------------------------ Acessando o Firebird ------------------------
    try  
    {
      //...............................................
      if(conn == null)
      {
        //...............................................................
        try 
        {
            conn =  con; // SelectApp.connect();
           //ConectarFirebird fireBird  = new ConectarFirebird();
           //conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
           }
           else
           {
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
           }
           new UPlanoContas();      //conn); 20250503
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

      //--------------------- Ver se Tabela Plano de Contas Vazio --------
      Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
      strConsultaSQL = "select count(*) from planodecontas where tipodeconta = 'A'";  
      ResultSet rs = stm.executeQuery(strConsultaSQL); 
      rs.next();
      if(rs.getLong(1) < 1)
      {
        //"206 A tabela PlanoDeContas est� vazia"
        intErro = 206;
        return intErro;
      }
      //----------------------- Obter dataInicial e dataFinal ----
      strDataInicial = obterDataInicial(conn,".");
      strDataFinal   = obterDataFinal(conn,".");
      //----------------------------------------------------------
      switch(intInicialMovimentoFinal)
      {
        case 1: //SaldoInicial
           strArquivoTexto = "DungInic.txt";

           strDataLancam = strDataInicial; //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;

           if(strComplementoDigitado.trim().equals("") == true)
           { 
             strComplementoDigitado = "Lancamento do Saldo Inicial";
           } 
           else
           { 
             strComplementoDigitado = strComplementoDigitado.trim();
           } 
           break; 

        case 2: //Movimento 
          strArquivoTexto  = "DungMov.txt";
          strDataLancam = strDataFinal; //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datafin').AsString;

          if(strComplementoDigitado.trim().equals("") == true)
          {
            strComplementoDigitado = "Movimento entre " + strDataInicial +  " e " + strDataFinal;
          }
          else
          {
            strComplementoDigitado = strComplementoDigitado.trim();
          } 
          break;
        case 3: //SaldoFinal
           strArquivoTexto  = "DungFin.txt";
           strDataLancam = strDataFinal; //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datafin').AsString;
           if(strComplementoDigitado.trim().equals("") == true) 
           {
             strComplementoDigitado = "Lancamento do Saldo Final";
           }
           else
           {
             strComplementoDigitado = strComplementoDigitado.trim();
           }
           break; 
   } //Fim switch

    //---------------------- Abrir arquivo de saida ---------------------     
    try  //(3)
    {
      fout = new FileOutputStream(strArquivoTexto);
    }
    catch(FileNotFoundException e) // fim(3)
    {
      //"222 Erro ao abrir arquivo de saida PlanContSaldos.txt"  
      intErro = 222;
      return(intErro);
    }

   long intNumeracaoClave = 0;
   //------------------------ PRINCIPAL ------------------------------
   String strClave             = "";
   String strDebitoReduzido    = "";
   String strDebitoLongo       = "";
   String strCreditoReduzido   = "";
   String strCreditoLongo      = "";
   String strValorDebito       = "";
   String strValorCredito      = "";
   String strCodigoHistorico   = "";
   String strComplemento       = "";
   String strTextoCodHistorico = "";
   String strNaoPrimeira       = "";
   String strNomeContaDebito   = "";
   String strNomeContaCredito  = "";
   String strValorPartida      = "";

   double curInicDebPC     = 0;
   double curInicCredPC    = 0;
   double curMovDebPC      = 0;
   double curMovCredPC     = 0;
   double curSaldFinDebPC  = 0;
   double curSaldFinCredPC = 0;

   UCalamGeral calamgeral = new UCalamGeral();

   strConsultaSQL = "Select * from planodecontas where tipodeconta = 'A'";  
   rs = stm.executeQuery(strConsultaSQL); 

   System.out.println("2. " + strConsultaSQL);

   while (rs.next())
   {
     lngCodigoReduzido        = rs.getLong("CODIGOREDUZIDO");
     strTipoDeConta           = rs.getString("TIPODECONTA");
     strCodigoDeClassificacao = rs.getString("CODIGODECLASSIFICACAO");
     strNomeDaConta           = rs.getString("NOMEDACONTA");
     dblSaldoIniciacao        = rs.getDouble("SALDOINICIACAO");
     lngGrau                  = rs.getLong("GRAU");
     strDataInic              = rs.getString("DATAINIC");
     strDataFin               = rs.getString("DATAFIN");
     dblSaldInicDeb           = rs.getDouble("SALDINICDEB");
     dblSaldInicCred          = rs.getDouble("SALDINICCRED");
     dblMovDeb                = rs.getDouble("MOVDEB");
     dblMovCred               = rs.getDouble("MOVCRED");
     dblSaldFinDeb            = rs.getDouble("SALDFINDEB");
     dblSaldFinCred           = rs.getDouble("SALDFINCRED");

      switch(intInicialMovimentoFinal)
      {
         case 1: //SaldoInicial:
            //...........................................................
            curInicDebPC     = dblSaldInicDeb  ; //DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldInicDeb').AsCurrency;
            curInicCredPC    = dblSaldInicCred ; //DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldInicCred').AsCurrency;
            curMovDebPC      = dblMovDeb       ; //DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovDeb').AsCurrency;
            curMovCredPC     = dblMovCred      ; //DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovCred').AsCurrency;
            curSaldFinDebPC  = dblSaldFinDeb   ; //DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldFinDeb').AsCurrency;
            curSaldFinCredPC = dblSaldFinCred  ; //DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldFinCred').AsCurrency;
            //.................................................................

            if(curInicDebPC > 0.0) // Lan�amento d�bito
            { 
              intNumeracaoClave    = intNumeracaoClave + 1;
              strClave             = "" + intNumeracaoClave;              //IntToStr(intNumeracaoClave);

              strDataLancam        = rs.getString("DATAINIC");    //strDataFinal.trim(); // DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
              strDataLancam        = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancam.trim(), "/");

              strDebitoReduzido    = rs.getString("CODIGOREDUZIDO"); //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
              strDebitoLongo       = strCodigoDeClassificacao.trim();        // Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
              strCreditoReduzido   = "0";
              strCreditoLongo      = "*";
              strValorDebito       = rs.getString("SALDINICDEB").trim(); //CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curInicDebPC));
              strValorCredito      = "0";
              strCodigoHistorico   = "0";
              strComplemento       = strComplementoDigitado.trim();
              strTextoCodHistorico = "-";
              strNaoPrimeira       = "1";
              strNomeContaDebito   = strNomeDaConta.trim(); //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
              strNomeContaCredito  = "*";
              strTextoCodHistorico = ".";
              strValorPartida      = strValorDebito; //calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorDebito);   //mudar ponto para virgula
              //.................................................................
              ansArquivExport = ""; 
              ansArquivExport = "\" "
               + strClave.trim()             + "^"
               + strDataLancam.trim()        + "^"
               + strDebitoReduzido.trim()    + "^"
               + strDebitoLongo.trim()       + "^"
               + strCreditoReduzido.trim()   + "^"
               + strCreditoLongo.trim()      + "^"
               + strValorDebito.trim()       + "^"
               + strValorCredito.trim()      + "^"
               + strCodigoHistorico.trim()   + "^"
               + strComplemento.trim()       + "^"
               + strNaoPrimeira.trim()       + "^"
               + strNomeContaDebito.trim()   + "^"
               + strNomeContaCredito.trim()  + "^"
               + strTextoCodHistorico.trim() + "^"
               + strValorPartida.trim()  //    + "^"
               + "\"\n";
 
              strLinhaExportar = ansArquivExport;
             //.............................................                                     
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
             //.................................................................
           }  //Fim if end
           else
           { 
             if(curInicCredPC > 0) // Lancamento Credito
             { 
               //-------------------------------------------------
               intNumeracaoClave    = intNumeracaoClave + 1;
               strClave             = "" + intNumeracaoClave;

               strDataLancam        = rs.getString("DATAINIC");    //strDataFinal.trim(); // DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
               strDataLancam        = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancam.trim(), "/");

               strDebitoReduzido    = "0";
               strDebitoLongo       = "*";
               strCreditoReduzido   = rs.getString("CODIGOREDUZIDO");  //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
               strCreditoLongo      = strCodigoDeClassificacao.trim(); //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
               strValorDebito       = "0";
               strValorCredito      = rs.getString("SALDINICCRED");    //CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curInicCredPC));
               strCodigoHistorico   = "0";
               strComplemento       = strComplementoDigitado.trim();
               strTextoCodHistorico = "-";
               strNaoPrimeira       = "1";
               strNomeContaDebito   = "*";
               strNomeContaCredito  = strNomeDaConta; //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
               strTextoCodHistorico = ".";
               strValorPartida      = strValorCredito; //calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorCredito); //CalamGeral.ConvertPontoParaVirgulaEmValorMonetario(strValorCredito);
               //.................................................................
              ansArquivExport = "";
              ansArquivExport = "\" "
               + strClave.trim()             + "^"
               + strDataLancam.trim()        + "^"
               + strDebitoReduzido.trim()    + "^"
               + strDebitoLongo.trim()       + "^"
               + strCreditoReduzido.trim()   + "^"
               + strCreditoLongo.trim()      + "^"
               + strValorDebito.trim()       + "^"
               + strValorCredito.trim()      + "^"
               + strCodigoHistorico.trim()   + "^"
               + strComplemento.trim()       + "^"
               + strNaoPrimeira.trim()       + "^"
               + strNomeContaDebito.trim()   + "^"
               + strNomeContaCredito.trim()  + "^"
               + strTextoCodHistorico.trim() + "^"
               + strValorPartida.trim()  //    + "^"
               + "\"\n";

               strLinhaExportar = ansArquivExport;
               //.............................................                                     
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
               //.............................................
             } //Fim if
          } //Fim else 
          //.................................................................
          break; //Fim case 1: Saldo Iniciao //end;
  
      case 2: //Movimento:
         //...........................................................
            curInicDebPC     = dblSaldInicDeb  ; 
            curInicCredPC    = dblSaldInicCred ; 
            curMovDebPC      = dblMovDeb       ; 
            curMovCredPC     = dblMovCred      ; 
            curSaldFinDebPC  = dblSaldFinDeb   ; 
            curSaldFinCredPC = dblSaldFinCred  ; 
           //.................................................................
         if(curMovDebPC > curMovCredPC) // Movimento Debito maior que Movimento Credito
         { 
           curMovDebPC  = curMovDebPC - curMovCredPC;
           curMovCredPC = 0;

           intNumeracaoClave    = intNumeracaoClave + 1;
           strClave             = "" + intNumeracaoClave;

           strDataLancam        = rs.getString("DATAFIN");    //strDataFinal.trim(); // DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
           strDataLancam        = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancam.trim(), "/");
           //strDataLancam        = strDataFinal.trim(); //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;

           strDebitoReduzido    = rs.getString("CODIGOREDUZIDO");  //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
           strDebitoLongo       = strCodigoDeClassificacao.trim(); //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
           strCreditoReduzido   = "0";
           strCreditoLongo      = "*";
           strValorDebito       = "" + curMovDebPC; // CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curMovDebPC));
           strValorCredito      = "0";
           strCodigoHistorico   = "0";
           strComplemento       = strComplementoDigitado;
           strNaoPrimeira       = "1";
           strNomeContaDebito   = strNomeDaConta; ////Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
           strNomeContaCredito  = "*";
           strTextoCodHistorico = ".";
           strValorPartida      = strValorDebito; //calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorDebito);   //mudar ponto para virgula
           //.................................................................
              ansArquivExport = "";
              ansArquivExport = "\" "
               + strClave.trim()             + "^"
               + strDataLancam.trim()        + "^"
               + strDebitoReduzido.trim()    + "^"
               + strDebitoLongo.trim()       + "^"
               + strCreditoReduzido.trim()   + "^"
               + strCreditoLongo.trim()      + "^"
               + strValorDebito.trim()       + "^"
               + strValorCredito.trim()      + "^"
               + strCodigoHistorico.trim()   + "^"
               + strComplemento.trim()       + "^"
               + strNaoPrimeira.trim()       + "^"
               + strNomeContaDebito.trim()   + "^"
               + strNomeContaCredito.trim()  + "^"
               + strTextoCodHistorico.trim() + "^"
               + strValorPartida.trim() //     + "^"
               + "\"\n";

               strLinhaExportar = ansArquivExport;
               //.............................................                                     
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
               //.............................................
         } //Fim if
         else
         { 
           if(curMovCredPC > curMovDebPC)  // Movimento Credito Maior que Movimento Debito
           { 
            curMovCredPC = curMovCredPC - curMovDebPC;
            curMovDebPC  = 0;
            //-------------------------------------------------
            intNumeracaoClave    = intNumeracaoClave + 1;
            strClave             = "" + intNumeracaoClave;

            strDataLancam        = rs.getString("DATAFIN");    //strDataFinal.trim(); // DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
            strDataLancam        = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancam.trim(), "/");
            //strDataLancam        = strDataFinal.trim(); //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;

            strDebitoReduzido    = "0";
            strDebitoLongo       = "*";
            strCreditoReduzido   = rs.getString("CODIGOREDUZIDO");  //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
            strCreditoLongo      = strCodigoDeClassificacao.trim(); //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
            strValorDebito       = "0";
            strValorCredito      = "" + curMovCredPC; //CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curMovCredPC));
            strCodigoHistorico   = "0";
            strComplemento       = strComplementoDigitado;
            strNaoPrimeira       = "1";
            strNomeContaDebito   = "*";
            strNomeContaCredito  = strNomeDaConta; //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
            strTextoCodHistorico = ".";
            strValorPartida      = strValorCredito; //calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorCredito);
            //.................................................................
              ansArquivExport = "";
              ansArquivExport = "\" "
               + strClave.trim()             + "^"
               + strDataLancam.trim()        + "^"
               + strDebitoReduzido.trim()    + "^"
               + strDebitoLongo.trim()       + "^"
               + strCreditoReduzido.trim()   + "^"
               + strCreditoLongo.trim()      + "^"
               + strValorDebito.trim()       + "^"
               + strValorCredito.trim()      + "^"
               + strCodigoHistorico.trim()   + "^"
               + strComplemento.trim()       + "^"
               + strNaoPrimeira.trim()       + "^"
               + strNomeContaDebito.trim()   + "^"
               + strNomeContaCredito.trim()  + "^"
               + strTextoCodHistorico.trim() + "^"
               + strValorPartida.trim()     // + "^"
               + "\"\n";

               //.................................................................
               strLinhaExportar = ansArquivExport;
               //.............................................                                     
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
               //.............................................
           } //Fim ifend
         } //Fim else end;
       break; //Final Movimento end;

     case 3: //SaldoFinal:
         //curSaldFinDebPC
         //...........................................................
            curInicDebPC     = dblSaldInicDeb  ; 
            curInicCredPC    = dblSaldInicCred ; 
            curMovDebPC      = dblMovDeb       ; 
            curMovCredPC     = dblMovCred      ; 
            curSaldFinDebPC  = dblSaldFinDeb   ; 
            curSaldFinCredPC = dblSaldFinCred  ; 
         //.................................................................
         if(curSaldFinDebPC > 0 ) // Lan�amento d�bito
         { 
           intNumeracaoClave    = intNumeracaoClave + 1;
           strClave             = "" + intNumeracaoClave;

           strDataLancam        = rs.getString("DATAFIN");    //strDataFinal.trim(); // DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
           strDataLancam        = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancam.trim(), "/");

           strDebitoReduzido    = rs.getString("CODIGOREDUZIDO");  //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
           strDebitoLongo       = strCodigoDeClassificacao.trim(); //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
           strCreditoReduzido   = "0";
           strCreditoLongo      = "*";
           strValorDebito       = rs.getString("SALDFINDEB");  //CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curSaldFinDebPC));
           strValorCredito      = "0";
           strCodigoHistorico   = "0";
           strComplemento       = strComplementoDigitado;
           strNaoPrimeira       = "1";
           strNomeContaDebito   = strNomeDaConta; //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
           strNomeContaCredito  = "*";
           strTextoCodHistorico = ".";
           strValorPartida      = strValorDebito; //calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorDebito);   //mudar ponto para virgula
           //-------------------------------------------------
              ansArquivExport = "";
              ansArquivExport = "\" "
               + strClave.trim()             + "^"
               + strDataLancam.trim()        + "^"
               + strDebitoReduzido.trim()    + "^"
               + strDebitoLongo.trim()       + "^"
               + strCreditoReduzido.trim()   + "^"
               + strCreditoLongo.trim()      + "^"
               + strValorDebito.trim()       + "^"
               + strValorCredito.trim()      + "^"
               + strCodigoHistorico.trim()   + "^"
               + strComplemento.trim()       + "^"
               + strNaoPrimeira.trim()       + "^"
               + strNomeContaDebito.trim()   + "^"
               + strNomeContaCredito.trim()  + "^"
               + strTextoCodHistorico.trim() + "^"
               + strValorPartida.trim() //     + "^"
               + "\"\n";
               //.................................................................
               strLinhaExportar = ansArquivExport;
               //.............................................                                     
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
               //.............................................
         } //Fim ifend
         else
         { 
           if( curSaldFinCredPC > 0) // Lancamento Credito
           { 
           //-------------------------------------------------
            intNumeracaoClave    = intNumeracaoClave + 1;
            strClave             = "" + intNumeracaoClave;

            strDataLancam        = rs.getString("DATAFIN");    //strDataFinal.trim(); // DataModule1Basico.SQLDataSetPlanCont.fieldbyname('datainic').AsString;
            strDataLancam        = calamgeral.converterDataJavaParaDDMMAAAA(strDataLancam.trim(), "/");

            strDebitoReduzido    = "0";
            strDebitoLongo       = "*";
            strCreditoReduzido   = rs.getString("CODIGOREDUZIDO");  //DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoReduzido').AsString;
            strCreditoLongo      = strCodigoDeClassificacao.trim(); //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('CodigoDeClassificacao').AsString);
            strValorDebito       = "0";
            strValorCredito      = rs.getString("SALDFINCRED");    //CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(CurrToStr(curSaldFinCredPC));
            strCodigoHistorico   = "0";
            strComplemento       = strComplementoDigitado;
            strNaoPrimeira       = "1";
            strNomeContaDebito   = "*";
            strNomeContaCredito  = strNomeDaConta; //Trim(DataModule1Basico.SQLDataSetPlanCont.fieldbyname('NomeDaConta').AsString);
            strTextoCodHistorico = ".";
            strValorPartida      = strValorCredito; //calamgeral.convertPontoParaVirgulaEmValorMonetario(strValorCredito);
            //-------------------------------------------------
              ansArquivExport = "";
              ansArquivExport = "\" "
               + strClave.trim()             + "^"
               + strDataLancam.trim()        + "^"
               + strDebitoReduzido.trim()    + "^"
               + strDebitoLongo.trim()       + "^"
               + strCreditoReduzido.trim()   + "^"
               + strCreditoLongo.trim()      + "^"
               + strValorDebito.trim()       + "^"
               + strValorCredito.trim()      + "^"
               + strCodigoHistorico.trim()   + "^"
               + strComplemento.trim()       + "^"
               + strNaoPrimeira.trim()       + "^"
               + strNomeContaDebito.trim()   + "^"
               + strNomeContaCredito.trim()  + "^"
               + strTextoCodHistorico.trim() + "^"
               + strValorPartida.trim()     // + "^"
               + "\"\n";
               //.................................................................
               strLinhaExportar = ansArquivExport;
               //.............................................                                     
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
               //.............................................
           } //Fim if end;
         } //Fim else end;
         //.................................................................
         break;

       } //Fim swhitch

    } //Fim while

    try
    {
      fout.close();
    }
    catch(Exception e)
    {
      System.out.println("erro ao fechar arquivo PlanCont.txt");
    }
      //----------------------------------------------------------

    }
    catch(SQLException e) //fim (1)
    {
      System.out.println("(2E) SQL Exception... Erro dos Bravos");
      e.printStackTrace();
    }

    return(intErro);
  } //Fim dunga

  //====================== verificarSeCodigoReduzidoExiste com con ==================
  public int verificarSeCodigoReduzidoExiste(Connection con, int intCodigoReduzido)
  {
     int intErro = 0;
     long lngContagem = 0;
     conn = con; //null; //con;
     ResultSet rs = null;
     Statement stm = null;
     //++++++++++++++++++++++++++++
     conn =null;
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
            System.out.println("#### 1.(:-( Conexao conn igual null");
	}
	else
	{
            System.out.println("2. (:-)= Conrexao conn NOT null");
	}
     //+++++++++++++++++++++++++++
     if(conn == null)
     {
        System.out.println("Alfa #### 1.conn = null UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
        return intErro;
     }
     //+++++++++++++++++++++++++++
System.out.println("1. ####");
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
        System.out.println(">>>>>> conn igual a null verificarSeCodigoReduzidoExiste <<<<<<");
        //...............................................................
        try 
        {
            conn =  con; // SelectApp.connect();
           //ConectarFirebird fireBird  = new ConectarFirebird();
           //conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("#### 1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
           }
           else
           {
             System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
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
        //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
      }  //fim if..else
      //......................................................
      //conn.setAutoCommit(false);
      //......................................................
System.out.println("2 #### |||| Codigo reduzido = " + intCodigoReduzido);      
      if(intCodigoReduzido < 1)
      {
         //"200 Codigo Reduzido N�O encontrado"
         intErro = 2001; //200;
         return(intErro);
      }
      //--------------------- Ver se Tabela Plano de Contas Vazio --------
System.out.println("3. ####");      
      stm = conn.createStatement();
      strConsultaSQL = "select count(*) as contar from planodecontas where TipoDeConta = 'A' and CODIGOREDUZIDO = " + intCodigoReduzido;  
System.out.println("2002 " + strConsultaSQL);
       rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
int intK = rs.getInt("contar");       
System.out.println("longK " + intK);       
       //if(rs.getLong(1) < 1) 
       if(intK < 1)     
       {
           
         //"200 Codigo Reduzido N�O encontrado"
         intErro = 2002; //200;
       }
       //conn.commit();
       //conn.setAutoCommit(true);
      }
      catch(SQLException e) //fim (1)
      {
        System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
        e.printStackTrace();
      }finally {
        if(rs != null){
             try{
                  rs.close();
             } catch(Exception e){
                 e.printStackTrace();
             }
        }
        if(stm != null){
            try{
                stm.close();
            } catch(Exception e){
                e.printStackTrace();
            }
        }
    }
     
      return(intErro);
  } //verificarSeCodigoReduzidoExiste
  //======= verificarSeCodigoReduzidoExisteTodasContas =====================
   public int verificarSeCodigoReduzidoExisteTodasContas(Connection con, int intCodigoReduzido)
   {
     int intErro = 0;
     long lngContagem = 0;
     //conn = con;
     Connection conn = null; 
      Statement stm   = null; 
      ResultSet rs    = null;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
        System.out.println(">>>>>> conn igual a null verificarSeCodigoReduzidoExiste <<<<<<");
        //...............................................................
        try 
        {
            conn =  con; // SelectApp.connect();
           //ConectarFirebird fireBird  = new ConectarFirebird();
           //conn = fireBird.abrirBD();
           //if(conn == null)
           //{
           //  System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
           //}
           //else
           //{
           //  System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
           ///}
           //new UPlanoContas(conn);      
        }
        catch(Exception ex) 
        {
          ex.printStackTrace();
        }
      } 
      //else
      //{
      //  //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
      //}  //fim if..else
      //......................................................
      //conn.setAutoCommit(false);
      //......................................................
      if(intCodigoReduzido < 1)
      {
         //"200 Codigo Reduzido N�O encontrado"
         intErro = 200;
         return(intErro);
      }
      //--------------------- Ver se Tabela Plano de Contas Vazio --------
      stm = conn.createStatement();
      strConsultaSQL = "select count(*) from planodecontas where CODIGOREDUZIDO = " + intCodigoReduzido;  

       rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         intErro = 200;
       }
       //conn.commit();
       //conn.setAutoCommit(true);
      }
      catch(SQLException e) //fim (1)
      {
        System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
        e.printStackTrace();
      }finally {
        if(rs != null){
             try{
                  rs.close();
             } catch(Exception e){
                 e.printStackTrace();
             }
        }
        if(stm != null){
            try{
                stm.close();
            } catch(Exception e){
                e.printStackTrace();
            }
        }
    }
     
      return(intErro);


   } //Fim verificarSeCodigoReduzidoExisteTodasContas
  //========================================================================
  //--------------------------- verificarSeEcontaAnalitica -----------------
/*  falta implementar
  public int     verificarSeEcontaAnalitica(Connection con, int intCodigoReduzido)
  {
     int intErro = 0;
     long lngContagem = 0;
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
        System.out.println(">>>>>> conn igual a null verificarSeCodigoReduzidoExiste <<<<<<");
        //...............................................................
        try 
        {
           ConectarFirebird fireBird  = new ConectarFirebird();
           conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
           }
           else
           {
             System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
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
        //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
      }  //fim if..else
      //......................................................
      //conn.setAutoCommit(false);
      //......................................................
      if(intCodigoReduzido < 1)
      {
         //"200 Codigo Reduzido N�O encontrado"
         intErro = 200;
         return(intErro);
      }
      //--------------------- Ver se Tabela Plano de Contas Vazio --------
      Statement stm = conn.createStatement();
      strConsultaSQL = "select * from planodecontas where TipoDeConta = 'A' and CODIGOREDUZIDO = " + intCodigoReduzido;  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         intErro = 200;
       }
       //conn.commit();
       //conn.setAutoCommit(true);
      }
      catch(SQLException e) //fim (1)
      {
        System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
        e.printStackTrace();
      }
      return(intErro);


 
  } //Fim verificarSeEcontaAnalitica
*/
  //=================== verificarSeCodigoContabilExiste (3 m�todos) ------------------
   //---------(1)--------- verificaca��o a partir do c�digo cont�bil  ---------- 1 ----------
   public int verificarSeCodigoContabilExiste(Connection con, String strCodigoContabil)
   {
     int intErro = 0;
     long lngContagem = 0;
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
          System.out.println(">>>>>> conn igual a null verificarSeCodigoContabilExiste <<<<<<");
          //...............................................................
          try 
          {
//             ConectarFirebird fireBird  = new ConectarFirebird();
             conn =  con; // fireBird.abrirBD();
             if(conn == null)
             {
               System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
             }
             else
             {
               System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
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
         //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
       }  //fim if..else

        //"228 O C�digo Cont�bil j� existe"
       //......................................................
       if(strCodigoContabil.trim().equals("") == true)
       {
          //229 O texto do C�digo Contabil est� em branco"
          intErro = 229;
          return(intErro);
       }
       //--------------------- Ver se Tabela Plano de Contas Vazio --------
       Statement stm = conn.createStatement();
       strConsultaSQL = "select count(*) from planodecontas where  CODIGODECLASSIFICACAO = '" + strCodigoContabil + "'";

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"204 C�digo Cont�bil N�O encontrado"
         intErro = 204;
       }

    }
    catch(SQLException e) //fim (1)
    {
      System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
      e.printStackTrace();
    }
    //-----------------------------------------------------
   		finally {
			if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
		}
    //-----------------------------------------------------
    return(intErro);
  } //Fim a partir do codigo contabil int
   	//---------(1)--------- verificarSeCodigoContabilExiste(String strCodigoContabil)  --------- 2 ----------- 2022
	public int verificarSeCodigoContabilExiste(String strCodigoContabil)
	{
		int intErro = 0;
		long lngContagem = 0;
     
	 	//--------------------------------------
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
			if(strCodigoContabil.trim().equals("") == true)
			{
				//229 O texto do Codigo Contabil esta em branco"
				intErro = 229;
				return(intErro);
			}
			//--------------------- Ver se Tabela Plano de Contas Vazio --------
			Statement stm = conn.createStatement();
			strConsultaSQL = "select count(*) from planodecontas where  CODIGODECLASSIFICACAO = '" + strCodigoContabil + "'";

			ResultSet rs = stm.executeQuery(strConsultaSQL); 
			rs.next();
			if(rs.getLong(1) < 1)
			{
				//"204 Codigo Contabil NAO encontrado"
				intErro = 204;
			}

		}
		catch(SQLException e) //fim (1)
		{
			System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
			e.printStackTrace();
		}
		//-----------------------------------------------------
		finally {
			if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
		}
		//-----------------------------------------------------
		return(intErro);
	} //Fim verificarSeCodigoContabilExiste(String strCodigoContabil)


   //---------(2)--------- verificaca��o a partir do c�digo cont�bil  -------------------- 
   public boolean verificarSeCodigoContabilExisteBoolean(Connection con, String strCodigoContabil)
   {
     boolean bolErro = false;
     long lngContagem = 0;
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
          System.out.println(">>>>>> conn igual a null verificarSeCodigoContabilExiste <<<<<<");
          //...............................................................
          try 
          {
//             ConectarFirebird fireBird  = new ConectarFirebird();
             conn =  con; // fireBird.abrirBD();
             if(conn == null)
             {
               System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
             }
             else
             {
               System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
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
         //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
       }  //fim if..else

        //"228 O C�digo Cont�bil j� existe"
       //......................................................
       //if(strCodigoContabil.trim().equals("") == true)
       //{
       //   //229 O texto do C�digo Contabil est� em branco"
       //   intErro = 229;
       //   return(intErro);
       //}
       //--------------------- Ver se Tabela Plano de Contas Vazio --------
       Statement stm = conn.createStatement();
       strConsultaSQL = "select count(*) from planodecontas where  CODIGODECLASSIFICACAO = '" + strCodigoContabil + "'";

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"204 C�digo Cont�bil N�O encontrado"
         bolErro = false;
       }
       else
       {
          bolErro = true;
       }
    }
    catch(SQLException e) //fim (1)
    {
      System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
      e.printStackTrace();
    }
    return(bolErro);
  } //Fim a partir do codigo contabil boolean
   //============= verificarSeCodigoContabilExisteBoolean sem con ===============
   public boolean verificarSeCodigoContabilExisteBoolean(String strCodigoContabil)
   {
     boolean bolErro = false;
     long lngContagem = 0;
	//--------------------------------------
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
       //......................................................
       //if(strCodigoContabil.trim().equals("") == true)
       //{
       //   //229 O texto do C�digo Contabil est� em branco"
       //   intErro = 229;
       //   return(intErro);
       //}
       //--------------------- Ver se Tabela Plano de Contas Vazio --------
       Statement stm = conn.createStatement();
       strConsultaSQL = "select count(*) from planodecontas where  CODIGODECLASSIFICACAO = '" + strCodigoContabil + "'";

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"204 C�digo Cont�bil N�O encontrado"
         bolErro = false;
       }
       else
       {
          bolErro = true;
       }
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
    return(bolErro);
  } //Fim verificarSeCodigoContabilExisteBoolean sem con
	//===========================================================
   //-------(3)----------- verificaca��o a partir de codigo reduzido --------------------
   public int verificarSeCodigoContabilExiste(Connection con, String strCodigoContabil, int intCodigoReduzido)
   {
     int intErro = 0;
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
       //...............................................
       //if(conn == null)
       //{
       //   System.out.println(">>>>>> conn igual a null verificarSeCodigoContabilExiste <<<<<<");
       //   //...............................................................
       //   try 
       //   {
//     //        ConectarFirebird fireBird  = new ConectarFirebird();
       //      conn =  con; // fireBird.abrirBD();
       //      if(conn == null)
       //      {
       //        System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
       //      }
       //      else
       //      {
       //        System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
       //      }
       //      //new UPlanoContas(conn);      
       //   }
       //   catch(Exception ex) 
       //   {
       //     ex.printStackTrace();
       //   }
       //} 
       //else
       //{
       //  //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
       //}  //fim if..else
       ////......................................................
       if(intCodigoReduzido < 1)
       {
          //"204 C�digo Cont�bil N�O encontrado"
          intErro = 204;
          return(intErro);
       }
       //--------------------- Ver se Tabela Plano de Contas Vazio --------
       Statement stm = conn.createStatement();
       strConsultaSQL = "select count(*) from planodecontas where TipoDeConta = 'A' and CODIGOREDUZIDO = " + intCodigoReduzido  + " AND CODIGODECLASSIFICACAO  = '" + strCodigoContabil + "'";

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         intErro = 200;
       }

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
    return(intErro);
  }
      //===================verificarSeCodigoContabilExiste sem Con ==================
   public int verificarSeCodigoContabilExiste(String strCodigoContabil, int intCodigoReduzido)
   {
     int intErro = 0;
     long lngContagem = 0;
	 //--------------------------------------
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
       //......................................................
       if(intCodigoReduzido < 1)
       {
          //"204 Codigo Contabil Não encontrado"
          intErro = 204;
          return(intErro);
       }
       //--------------------- Ver se Tabela Plano de Contas Vazio --------
       Statement stm = conn.createStatement();
       strConsultaSQL = "select count(*) from planodecontas where TipoDeConta = 'A' and CODIGOREDUZIDO = " + intCodigoReduzido  + " AND CODIGODECLASSIFICACAO  = '" + strCodigoContabil + "'";

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido Nao encontrado"
         intErro = 200;
       }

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
    return(intErro);
  } //Fim verificarSeCodigoContabilExiste sem Con
  //-------------------------------------------------------------------------------
  //=========================== verSeTabelaPlanoContasVazio com con ==========================
  public int verSeTabelaPlanoContasVazio(Connection con) //"206 A tabela PlanoDeContas est� vazia"
  {
     int intErro = 0;

      long lngContagem = 0;

      //try
      //{
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
        //...............................................................
        try 
        {
//           ConectarFirebird fireBird  = new ConectarFirebird();
           conn =  con; // fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
           }
           else
           {
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
           }
           new UPlanoContas();       //conn);  20220503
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
      //......................................................
         //--------------------- Ver se Tabela Plano de Contas Vazio --------
         Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
         strConsultaSQL = "select count(*) from planodecontas where tipodeconta = 'A'";  
         ResultSet rs = stm.executeQuery(strConsultaSQL); 
         rs.next();
         if(rs.getLong(1) < 1)
         {
           //"206 A tabela PlanoDeContas est� vazia"
           intErro = 206;
         }
      }
      catch(SQLException e) //fim (1)
      {
        System.out.println("(2F) SQL Exception... Erro dos Bravos");
        e.printStackTrace();
      }
      return(intErro);
  } //Fim verSeTabelaPlanoContasVazio com con 
  //====================================================
  //=========================== verSeTabelaPlanoContasVazio sem con ==========================
  public int verSeTabelaPlanoContasVazio() //"206 A tabela PlanoDeContas est� vazia"
  {
     int intErro = 0;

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
           //......................................................
         //--------------------- Ver se Tabela Plano de Contas Vazio --------
    try
    {
         Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
         strConsultaSQL = "select count(*) from planodecontas where tipodeconta = 'A'";  
         ResultSet rs = stm.executeQuery(strConsultaSQL); 
         rs.next();
         if(rs.getLong(1) < 1)
         {
           //"206 A tabela PlanoDeContas est� vazia"
           intErro = 206;
         }
      }
      catch(SQLException e) //fim (1)
      {
        System.out.println("(2F) SQL Exception... Erro dos Bravos");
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
  } //Fim verSeTabelaPlanoContasVazio sem con 
  //====================================================
//01110
  public int determinarOGrauDaConta(String ansCodContabil)
  {
    int intI    = 0;
    int intGrau = 0;
    int intLen  = 0;
    String strCodContabil = "";
    strCodContabil = ansCodContabil.trim();

    intLen = strCodContabil.length();

    for(intI = 0; intI < intLen; intI++)
    {
      if(strCodContabil.charAt(intI) == '.')
      { 
        intGrau += 1;
      }
    }
    intGrau += 1;
    return intGrau;
  }
  //================== importarPlanoDeContas =================

  public int importarPlanoDeContas(Connection con)
  {
    int intErro     = 0; 
    String strLinha = "";
    String strLinhaTokens = ""; 
    String strToken = "";
    int intI        = 0;
    StringTokenizer stTokenizer;

    int intContaTokens = 0;
    StringBuilder strBuildConsultaSQL = new StringBuilder();
    //------------------------------
    String strCodigoReduzido        = "";
    String strTipoDeConta           = "";
    String strCodigoDeClassificacao = "";
    String strNomeDaConta           = "";
    String strSaldoIniciacao        = "";
    String strGrau                  = "";
    String strDataInic              = "";
    String strDataFin               = "";
    String strSaldInicDeb           = "0";
    String strSaldInicCred          = "0";
    String strMovDeb                = "0";
    String strMovCred               = "0";
    String strSaldFinDeb            = "0";
    String strSaldFinCred           = "0";
    String strVazio                 = "0";
    //------------------------------
    con = null;
    UCalamGeral  calamgeral  = new UCalamGeral();
    UPlanoContas planoContas = new UPlanoContas();
    //-------------- oficial ------------------------
    con = null;
    //-------------- oficial ------------------------------
        Connection konn = null;
        try{konn = SelectApp.connect();}
        catch(Exception ex){}
		//------------------------------------
		if(konn == null){System.out.println("1.(:-( Conexao conn igual null");}
		else{System.out.println("2. (:-)= Conrexao conn NOT null");}
		//----------------------------------------------------
                
        Connection conn = konn; //null;
        //try
        //{
        //    conn = SelectApp.connect();
        //}
        //catch(Exception ex)
        //{
        //     ex.printStackTrace();
        //}
	//------------------------------------
	//if(conn == null)
	//{
        //     System.out.println("1.(:-( Conexao conn igual null");
	//}
	//else
	//{
        //     System.out.println("2. (:-)= Conrexao conn NOT null");
	//}
	//----------------------------------------------------

     //===================== Acessando o Firebird ==============================
     //try
    // {

       //...............................................
       //if(conn == null)
       //{
       //  //...............................................................
       //  try 
       //  {
       //      conn =  con; // SelectApp.connect();
       //     //ConectarFirebird fireBird  = new ConectarFirebird();
       //     //conn = fireBird.abrirBD();
       //     if(conn == null)
       //     {
       //       System.out.println("1. UPlanoContas importarPlanoDeContas conn igual null");
       //     }
       //     else
       //     {
       //       System.out.println("2. UPlanoContas importarPlanoDeContas conn NOT igual null");
       //     }
            //new UPlanoContas(conn);      
       //  }
       //  catch(Exception ex) 
       //  {
       //    ex.printStackTrace();
       //  }
         //.............................................
       //} 
       //else
       //{
       //  //System.out.println("3. UPlanoContas importarPlanoDeContas conn diferente de null");
       //}  //fim if..else
       //......................................................
     //}  //Fim Try

     //catch(Exception ex)  //SQLException ex) //
     //{
     //  System.out.println("(4) SQL Exception... 6. Erro dos Bravos -- UPlanoContas importarPlanoDeContas");
     //  ex.printStackTrace();
    // }
     //--------------------------------------------------------

    //------------------------------
    byte buff[] = new byte[1];
    try 
    {
      InputStream fileIn = new FileInputStream("PlanCont.txt");
      while(( intI =  fileIn.read(buff)) != -1)
      {
        String strCaractere = new String(buff);
        if(strCaractere.equals("\n") == true)
        {
   //System.out.println(strLinha);

          intContaTokens = 0;
          strLinhaTokens = "";
          stTokenizer = new StringTokenizer(strLinha,"^");
          //----------------------------------------------
          while(stTokenizer.hasMoreElements())
          {
            strToken = "";
            strToken += stTokenizer.nextElement();
            //System.out.println(strToken + "|");
            intContaTokens += 1;
            //------------------------------

            switch(intContaTokens)
            {
              case  1:
               strCodigoReduzido        = strToken;
               break;
              case  2:
               strTipoDeConta           = strToken;
               break;
              case  3:
               strCodigoDeClassificacao = strToken;
               break;
              case  4:
               strNomeDaConta           = strToken;
               break;
              case  5:
               strSaldoIniciacao        = "0.0"; //strToken;
               break;
          } //Fim switch
          //------------------------------

         } //Fim while

         strGrau         = "" + planoContas.determinarOGrauDaConta(strCodigoDeClassificacao);
         strDataInic     = calamgeral.obterDataDeHojeJava();    
         strDataFin      = calamgeral.obterDataDeHojeJava();
         strSaldInicDeb  = "0";
         strSaldInicCred = "0";
         strMovDeb       = "0";
         strMovCred      = "0";
         strSaldFinDeb   = "0";
         strSaldFinCred  = "0";
         strVazio         = "0";
         //.............................................
 //strBuildConsultaSQL.setLength(0);
         strConsultaSQL = "INSERT INTO PLANODECONTAS VALUES ("
           + ""  + strCodigoReduzido        + ","
           + "'" + strTipoDeConta           + "',"
           + "'" + strCodigoDeClassificacao + "',"
           + "'" + strNomeDaConta           + "',"
           + ""  + strSaldoIniciacao        + ","
           + ""  + strGrau                  + ","
           + "'" + strDataInic              + "',"
           + "'" + strDataFin               + "',"
           + ""  + strSaldInicDeb           + ","
           + ""  + strSaldInicCred          + ","
           + ""  + strMovDeb                + ","
           + ""  + strMovCred               + ","
           + ""  + strSaldFinDeb            + ","
           + ""  + strSaldFinCred           + ")";  //","
     ///      + ""  + strVazio                 + ")" ;

System.out.println(strConsultaSQL);         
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

         //.............................................
         //----------------------------------------
         strLinhaTokens = "";
         strLinhaTokens = "{"     
           + "'" + strCodigoReduzido        + "',"
           + "'" + strTipoDeConta           + "',"
           + "'" + strCodigoDeClassificacao + "',"
           + "'" + strNomeDaConta           + "',"
           + "'" + strSaldoIniciacao        + "',"
           + "'" + strGrau                  + "',"
           + "'" + strDataInic              + "',"
           + "'" + strDataFin               + "',"
           + "'" + strSaldInicDeb           + "',"
           + "'" + strSaldInicCred          + "',"
           + "'" + strMovDeb                + "',"
           + "'" + strMovCred               + "',"
           + "'" + strSaldFinDeb            + "',"
           + "'" + strSaldFinCred           + "',"
           + "'" + strVazio                 + "'}" ;


          //----------------------------------------
//          System.out.println(strLinhaTokens);   
//          System.out.println("------------------------------------------");
          strLinhaTokens = "";
          //..........................................
          strLinha = "";
        }
        else
        {
          if(strCaractere.equals("\"") == true)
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
  } //Fim importarLancamAux

  //====================================================
  public int  esvaziarTabelaPlanoContas(Connection con)
  {
     int intErro = 0;
     Connection conn = null;
     //---------------------- Acessando o Firebird ----------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
            conn =  con; // SelectApp.connect();
            //ConectarFirebird fireBird  = new ConectarFirebird();
            //conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. UPlanoContas esvaziarTabelaPlanoContas conn igual null");
            }
            else
            {
              System.out.println("2. UPlanoContas esvaziarTabelaPlanoContas conn NOT igual null");
            }
            new UPlanoContas();      //conn);  20220503
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
         //.............................................
         strConsultaSQL = "DELETE FROM PlanoDeContas";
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
       System.out.println("(3) SQL Exception... 5. Erro dos Bravos UPlanoContas esvaziarTabelaPlanoContas");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

     return (intErro);

  } //Fim esvaziarTabelaPlanoContas
  //=====================================================
   //------------------- contar linhas -------------
   public long contarLinhasTabelaPlanoDeContas(Connection con) 
   {
      String strConsultaSQL = "";
      strConsultaSQL = "Select count(codigoreduzido) from planodecontas";
      
      con = null;
     //conn = con;
     //Connection conn = con; //null;
      if(conn == null){ System.out.println("1-###### conn = null #####");}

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

      try
      {
         //conn =  con; // SelectApp.connect();
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        lngContagem = rs.getLong(1);
        return lngContagem;

      }

      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas contarLinhasTabelaPlanoDeContas");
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
      return lngContagem;

   } //Fim contarLinhasTabelaPlanoDeContas
   //==================== contarLinhasTabelaPlanoDeContas sem con ===============
   public long contarLinhasTabelaPlanoDeContas() 
   {
      String strConsultaSQL = "";
      strConsultaSQL = "Select count(codigoreduzido) from planodecontas";

     //--------------------------------------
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

      long lngContagem = 0;

      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
    
        rs.next(); 
        lngContagem = rs.getLong(1);
        return lngContagem;

      }

      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas contarLinhasTabelaPlanoDeContas");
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
      return lngContagem;

   } //Fim contarLinhasTabelaPlanoDeContas sem con
   //=============================================
   //=== 2 ================================================
   public long contarLinhasTabelaPlanoDeContas(Connection con, String strSQLConsulta) 
   {
      long lngContagem = 0;
      String strConsultaSQL = strSQLConsulta.trim();
      //--------------------------------------------------------
      //conn = con;
      Connection conn = null;
      
      if(conn == null)
      try 
      {
          conn =  con; // SelectApp.connect();
        //ativarConexaoFirebird();
      }  //Fim Try
      catch(Exception ex) 
      {
        ex.printStackTrace();
      }
      //--------------------------------------------------------

//oottoo
      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strConsultaSQL); 
        if(rs.last() == false)
        {
           System.out.println("Falso");    
           return 0;
        }
        else
        {
          rs = stm.executeQuery(strConsultaSQL);
          rs.next(); 
          lngContagem =  rs.getLong(1);
          return lngContagem;
        }
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas contarLinhasTabelaPlanoDeContas");
        e.printStackTrace();
      }
      return lngContagem;

   } //Fim contarLinhasTabelaPlanoDeContas - com SQL


   //====================================================
   //public int verificarSeContaEAnalitica(Connection con,int intCodigoReduzido)
   //{
   //  boolean bolResposta = false;
   //  return bolResposta;
   //}
   //====================================================
   public int verificarSeContaEAnalitica(Connection con, String strCodigoContabil)   
   {
     int intErro = 0;
     long lngContagem = 0;
     //conn = con;
     Connection conn = null;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
          System.out.println(">>>>>> conn igual a null verificarSeCodigoContabilExiste <<<<<<");
          //...............................................................
          try 
          { 
              conn =  con; // SelectApp.connect();
             //ConectarFirebird fireBird  = new ConectarFirebird();
             //conn = fireBird.abrirBD();
             if(conn == null)
             {
               System.out.println("1. UPlanoContas verificarSeContaEAnalitica con igual null");
             }
             else
             {
               System.out.println("2. UPlanoContas verificarSeContaEAnalitica con NOT igual null");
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
         //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
       }  //fim if..else
       //--------------------- Ver se Tabela Plano de Contas Vazio --------
       Statement stm = conn.createStatement();
       strConsultaSQL = "select count(*) from planodecontas where TipoDeConta = 'A' and CODIGODECLASSIFICACAO  = '" + strCodigoContabil + "'";

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"204 C�digo Cont�bil N�O encontrado"
         intErro = -204;
         return intErro;
       }
       //................................................
       strConsultaSQL = "select * from planodecontas where CODIGODECLASSIFICACAO  = '" + strCodigoContabil + "'";

       rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       intErro        = rs.getInt("CODIGOREDUZIDO");

       //if(rs.getLong(1) < 1)
       //{
       //  //"204 C�digo Cont�bil N�O encontrado"
       //  intErro = -204;
       //  return intErro;
       //}

       return intErro;

    }
    catch(SQLException e) //fim (1)
    {
      System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
      e.printStackTrace();
    }
    return(intErro);

   }
   //====================================================
   public void reAtivarConexao(Connection con)
   {
     //===================== Acessando o Firebird ==============================
     try
     {
       //conn = con;
       Connection conn = null;
       //...............................................
       if(conn == null)
       {
         //...............................................................
         try 
         {
             conn =  con; // SelectApp.connect();
            //ConectarFirebird fireBird  = new ConectarFirebird();
            //conn = fireBird.abrirBD();
            if(conn == null)
            {
              System.out.println("1. UPlanoContas  conn igual null");
            }
            else
            {
              System.out.println("2. UPlanoContas  conn NOT igual null");
            }
         }
         catch(Exception ex) 
         {
           ex.printStackTrace();
         }
   
       } 
       else
       {
         System.out.println("UPlandoContas conn diferente de null");
       }  //fim if..else
     }  //Fim Try

     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
       ex.printStackTrace();
     }
     //--------------------------------------------------------

     //===========================================================================
  } //Fim reativarConexao

  //-------------------------- Determinar Codigo Contabil Pai --------------------
  public String determinarCodContabilPai(String strCodContabilFilho )
  {
    String strCodigoContabilPai  = "";
    int    intPosicaoUltimoPonto = 0;
    int    intI                  = 0;
    String ansChar               = "";

    strCodContabilFilho = strCodContabilFilho.trim();

    if(strCodContabilFilho.trim().equals("0") ||
       strCodContabilFilho.trim().equals("1") ||
       strCodContabilFilho.trim().equals("2") ||
       strCodContabilFilho.trim().equals("3") ||
       strCodContabilFilho.trim().equals("4") ||
       strCodContabilFilho.trim().equals("5") ||
       strCodContabilFilho.trim().equals("6") ||
       strCodContabilFilho.trim().equals("7") ||
       strCodContabilFilho.trim().equals("8") ||
       strCodContabilFilho.trim().equals("9") )
    {
        // C�digo Raiz, n�o tem pai
        strCodigoContabilPai = strCodContabilFilho;
    }
    else
    {  // Codigo Pai
       // Posi�ao do �ltimo ponto
      for(intI = 0; intI < strCodContabilFilho.length(); intI++)
      {
         ansChar = strCodContabilFilho.substring(intI,intI + 1); //  ,intI,1);
         if( ansChar.equals(".") )
         {
            intPosicaoUltimoPonto = intI;
         }
      }
      // Texto at� antes do �ltimo ponto
      strCodContabilFilho  = strCodContabilFilho.substring(0,intPosicaoUltimoPonto);
      strCodigoContabilPai = strCodContabilFilho;
    }
    return strCodigoContabilPai;

  } //Fim DeterminarCodContabilPai

  // ------------------------ testarSomas ------------------------
  public String  testarSomas(Connection con, int intSaldoOuMovimento, boolean bolSoAnaliticas) //SaldoOuMovimento: 1 inicial, 2 movdeb, 3 movcred, 4 final
  {
    String strSomaOuSaldo = "";
    //conn = con;
    //Connection conn = null;
    con= null;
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
    //conn =  con; // SelectApp.connect();
    //reAtivarConexao(conn);
    if(intSaldoOuMovimento < 1 || intSaldoOuMovimento > 4)
    {
      //"224 Erro ao Testar Somas do Plano de Contas"
      strSomaOuSaldo = "Erro 224";       
      return strSomaOuSaldo;
    }

    if(bolSoAnaliticas == true)
    {
       strConsultaSQL = "select sum(saldinicdeb) inicdeb, sum(saldiniccred) as iniccred, " +
          " sum(movdeb) as movideb, sum(movcred) as movicred, " +
          " sum(saldfindeb) as findeb, sum(saldfincred) as fincred " +
          " from planodecontas where tipodeconta = 'A' ";
    }
    else
    {
       strConsultaSQL = "select sum(saldinicdeb) inicdeb, sum(saldiniccred) as iniccred, " +
          " sum(movdeb) as movideb, sum(movcred) as movicred, " +
          " sum(saldfindeb) as findeb, sum(saldfincred) as fincred " +
          " from planodecontas ";
    }

    double dblSaldoInicial     = 0;
    double dblMovimentoDebito  = 0;
    double dblMovimentoCredito = 0;
    double dblSaldoFinal       = 0;

    try
    {
      Statement stm = conn.createStatement();
      ResultSet rs = stm.executeQuery(strConsultaSQL); 
      rs.next();

      NumberFormat nf = NumberFormat.getInstance();

      switch(intSaldoOuMovimento)
      {
        case 1:    
         dblSaldoInicial     = rs.getDouble("inicdeb") - rs.getDouble("iniccred");
          strSomaOuSaldo = nf.format(dblSaldoInicial);
          break; 
        case 2:
          dblMovimentoDebito  = rs.getDouble("movideb");
          strSomaOuSaldo = nf.format(dblMovimentoDebito);
          break;
        case 3:
          dblMovimentoCredito = rs.getDouble("movicred");
          strSomaOuSaldo = nf.format(dblMovimentoCredito);
          break;
        case 4:        
          dblSaldoFinal       = rs.getDouble("findeb") - rs.getDouble("fincred");
          strSomaOuSaldo = nf.format(dblSaldoFinal);
          break;
        default:
          strSomaOuSaldo = "Erro 224";
          break;
      }
   }  
   catch(SQLException e)
   {
     System.out.println("(2H) SQL Exception... Erro dos Bravos");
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
/*
select sum(saldinicdeb) inicdeb, sum(saldiniccred) as iniccred,
       sum(movdeb) as movideb, sum(movcred) as movicred,
       sum(saldfindeb) as findeb, sum(saldfincred) as fincred
from planodecontas

select sum(saldinicdeb) inicdeb, sum(saldiniccred) as iniccred,
       sum(movdeb) as movideb, sum(movcred) as movicred,
       sum(saldfindeb) as findeb, sum(saldfincred) as fincred
from planodecontas
where tipodeconta = 'A'
*/
    return strSomaOuSaldo;
  }

  //----------------------------------- obterCodigoContabil ----------------
  public String  obterCodigoContabil(Connection con, int intCodigoReduzido)
  {
     String strCodigoContabil = "";
     //int intErro = 0;
     long lngContagem = 0;
     //conn = con;
     //Connection conn = null;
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
       // System.out.println(">>>>>> conn igual a null verificarSeCodigoReduzidoExiste <<<<<<");
       // //...............................................................
       // try 
       // {
       //     conn =  con; // SelectApp.connect();
       //    //ConectarFirebird fireBird  = new ConectarFirebird();
       //    //conn = fireBird.abrirBD();
       //    if(conn == null)
       //    {
       //      System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
       //    }
       //    else
       //    {
       //      System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
       //    }
       //    //new UPlanoContas(conn);      
        //}
        //catch(Exception ex) 
        //{
        //  ex.printStackTrace();
        //}
      //} 
      //else
      //{
      //  //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
      //}  //fim if..else
      //......................................................
      //conn.setAutoCommit(false);
      //......................................................
      if(intCodigoReduzido < 1)
      {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strCodigoContabil = "-200";
         return(strCodigoContabil);
      }
      //--------------------- Ver se Tabela Plano de Contas Vazio --------
      Statement stm = conn.createStatement();
      strConsultaSQL = "select count(*) from planodecontas where TipoDeConta = 'A' and CODIGOREDUZIDO = " + intCodigoReduzido;  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strCodigoContabil = "-200";
         return strCodigoContabil; 
       }
      stm = conn.createStatement();
      strConsultaSQL = "select * from planodecontas where TipoDeConta = 'A' and CODIGOREDUZIDO = " + intCodigoReduzido;  

       rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       strCodigoContabil = rs.getString("CODIGODECLASSIFICACAO");
       strCodigoContabil = strCodigoContabil.trim();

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

    return strCodigoContabil;

  } //Fim obterCodigoContabil
  //--------------------------- obterCodigoContabilTodosTipos -----------------
  public String obterCodigoContabilTodosTipos(Connection con, int intCodigoReduzido)
  {
     String strCodigoContabil = "";
     //int intErro = 0;
     long lngContagem = 0;
     //conn = con;
     Connection conn = null;     

//------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
        System.out.println(">>>>>> conn igual a null verificarSeCodigoReduzidoExiste <<<<<<");
        //...............................................................
        try 
        {
//           ConectarFirebird fireBird  = new ConectarFirebird();
           conn =  con; // fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
           }
           else
           {
             System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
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
        //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
      }  //fim if..else
      //......................................................
      //conn.setAutoCommit(false);
      //......................................................
      if(intCodigoReduzido < 1)
      {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strCodigoContabil = "-200";
         return(strCodigoContabil);
      }
      //--------------------- Ver se Tabela Plano de Contas Vazio --------
      Statement stm = conn.createStatement();
      strConsultaSQL = "select count(*) from planodecontas where  CODIGOREDUZIDO = " + intCodigoReduzido;  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strCodigoContabil = "-200";
         return strCodigoContabil; 
       }
      stm = conn.createStatement();
      strConsultaSQL = "select * from planodecontas where  CODIGOREDUZIDO = " + intCodigoReduzido;  

       rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       strCodigoContabil = rs.getString("CODIGODECLASSIFICACAO");
       strCodigoContabil = strCodigoContabil.trim();

    }
    catch(SQLException e) //fim (1)
    {
        System.out.println("(3) SQL Exception... UPlanoContas verificarSeCodigoReduzidoExiste ... Erro dos Bravos");
        e.printStackTrace();
    }

    return strCodigoContabil;

  } //Fim obterCodigoContabilTodosTipos

  //--------------------------- obterNomeDaConta ---------------------------
  public String  obterNomeDaConta(Connection con, int intCodigoReduzido) 
  {
     String strNomeDaConta = "";
     //int intErro = 0;
     long lngContagem = 0;
     //conn = con;
     //Connection conn = null;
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
       // System.out.println(">>>>>> conn igual a null verificarSeCodigoReduzidoExiste <<<<<<");
       // //...............................................................
       // try 
       // {
       //     conn =  con; // SelectApp.connect();
       //    //ConectarFirebird fireBird  = new ConectarFirebird();
       //    //conn = fireBird.abrirBD();
       //    if(conn == null)
       //    {
       //      System.out.println("1. UPlanoContas verificarSeCodigoReduzidoExiste con igual null");
       //    }
       //    else
       //    {
       //      System.out.println("2. UPlanoContas verificarSeCodigoReduzidoExiste con NOT igual null");
       //    }
       //    //new UPlanoContas(conn);      
       // }
        //catch(Exception ex) 
        //{
        //  ex.printStackTrace();
        //}
      //} 
      //else
      //{
      //  //System.out.println("conn diferente de null verificarSeCodigoReduzidoExiste");
      //}  //fim if..else
      //......................................................
      //conn.setAutoCommit(false);
      //......................................................
      if(intCodigoReduzido < 1)
      {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strNomeDaConta = "-200";
         return(strNomeDaConta);
      }
      //--------------------- Ver se Tabela Plano de Contas Vazio --------
      Statement stm = conn.createStatement();
      strConsultaSQL = "select count(*) from planodecontas where TipoDeConta = 'A' and CODIGOREDUZIDO = " + intCodigoReduzido;  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strNomeDaConta = "-200";
         return strNomeDaConta; 
       }
      stm = conn.createStatement();
      strConsultaSQL = "select * from planodecontas where TipoDeConta = 'A' and CODIGOREDUZIDO = " + intCodigoReduzido;  

       rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       strNomeDaConta = rs.getString("NOMEDACONTA");
       strNomeDaConta = strNomeDaConta.trim();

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

    return strNomeDaConta;

  } //Fim obteNomeDaConta
  //---------------------- obterTipoDaConta --------------------------
  public String  obterTipoDaConta(Connection con, int intCodigoReduzido) 
  {
     String strTipoDaConta    = "";
     String strCodigoReduzido = "";
     long lngContagem         = 0;
     //conn                     = con;
     Connection conn = null;
     
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
        System.out.println(">>>>>> conn igual a null verificarSeCodigoReduzidoExiste <<<<<<");
        //...............................................................
        try 
        {
           conn =  con; // SelectApp.connect();
           //ConectarFirebird fireBird  = new ConectarFirebird();
           //conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. UPlanoContas obterTipoDaConta con igual null");
           }
           else
           {
             System.out.println("2. UPlanoContas obterTipoDaConta con NOT igual null");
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
        //System.out.println("conn diferente de null obterTipoDaConta");
      }  //fim if..else
      //......................................................
      //......................................................
      if(intCodigoReduzido < 1)
      {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strTipoDaConta = "-200";
         return(strTipoDaConta);
      }
      //--------------------- Ver se Tabela Plano de Contas Vazio --------
      strCodigoReduzido = Integer.toString(intCodigoReduzido);

      Statement stm = conn.createStatement();
      strConsultaSQL = "select count(*) from planodecontas where CODIGOREDUZIDO = " + strCodigoReduzido;  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strTipoDaConta = "-200";
         return strTipoDaConta; 
       }
      stm = conn.createStatement();
      strConsultaSQL = "select * from planodecontas where CODIGOREDUZIDO = " + strCodigoReduzido;  

       rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       strTipoDaConta = rs.getString("TIPODECONTA");
       strTipoDaConta = strTipoDaConta.trim();

    }
    catch(SQLException e) //fim (1)
    {
        System.out.println("(3) SQL Exception... UPlanoContas obterTipoDeConta ... Erro dos Bravos");
        e.printStackTrace();
    }

    return strTipoDaConta;

  } //Fim obterTipoDaConta

  // ================== VerSeTemContaFilho ==========================  
    //=================== obterTipoDaConta sem con 
  public String  obterTipoDaConta(int intCodigoReduzido) 
  {
     String strTipoDaConta    = "";
     String strCodigoReduzido = "";
     long lngContagem         = 0;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //......................................................
	   //--------------------------------------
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
       //......................................................
      if(intCodigoReduzido < 1)
      {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strTipoDaConta = "-200";
         return(strTipoDaConta);
      }
      //--------------------- Ver se Tabela Plano de Contas Vazio --------
      strCodigoReduzido = Integer.toString(intCodigoReduzido);

      Statement stm1 = conn.createStatement();
/* 20220505 */    
      strConsultaSQL = "select count(*) from planodecontas where CODIGOREDUZIDO = " + strCodigoReduzido;  

       ResultSet rs1 = stm1.executeQuery(strConsultaSQL); 
       rs1.next();
       if(rs1.getLong(1) < 1)
       {
         //"200 Codigo Reduzido N�O encontrado"
         //intErro = 200;
         strTipoDaConta = "-200";
         return strTipoDaConta; 
       }
/**/       
       Statement stm2 = conn.createStatement();
       strConsultaSQL = "select * from planodecontas where CODIGOREDUZIDO = " + strCodigoReduzido;  

       ResultSet rs2 = stm2.executeQuery(strConsultaSQL); 
       rs2.next();
       strTipoDaConta = rs2.getString("TIPODECONTA");
       strTipoDaConta = strTipoDaConta.trim();
    }
    catch(SQLException e) //fim (1)
    {
        System.out.println("(3) SQL Exception... UPlanoContas obterTipoDeConta ... Erro dos Bravos");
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

    return strTipoDaConta;

  } //obterTipoDaConta sem con
  // ==========================================================  

  public boolean verSeTemContaFilho( String strCodigoClassificacaoPai)///
  {
     boolean bolTemContaFilho = true;
     long lngContagem         = 0;

     strCodigoClassificacaoPai = strCodigoClassificacaoPai.trim();
     //conn = con;

      //......................................................
      if(strCodigoClassificacaoPai.equals("") )
      {
         bolTemContaFilho = true;
         return(bolTemContaFilho);
      }
     //------------------------ Acessando o Firebird ------------------------
     try
     {
         //--------------------------------------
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
       //...............................................
       //if(conn == null)
       //{
        //System.out.println(">>>>>> conn igual a null verificarSeCodigoReduzidoExiste <<<<<<");
        //...............................................................
        //try 
        //{
//      //     ConectarFirebird fireBird  = new ConectarFirebird();
        //   conn =  con; // fireBird.abrirBD();
        //   if(conn == null)
        //   {
        //     System.out.println("1. UPlanoContas verSeTemContaFilho con igual null");
        //   }
        //   else
        //   {
        //     System.out.println("2. UPlanoContas verSeTemContaFilho con NOT igual null");
        //   }
           //new UPlanoContas(conn);      
        //}
        //catch(Exception ex) 
        //{
        //  ex.printStackTrace();
        //}
      //} 
      //else
      //{
      //  //System.out.println("conn diferente de null obterTipoDaConta");
      //}  //fim if..else
      //......................................................
      //--------------------- Ver se Tabela Plano de Contas Vazio --------

      Statement stm = conn.createStatement();
      strConsultaSQL = "select count(*) as contagem from planodecontas where codigodeclassificacao like '" + strCodigoClassificacaoPai.trim() + "%'";  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       lngContagem = rs.getLong("CONTAGEM");

    }
    catch(SQLException e) //fim (1)
    {
        System.out.println("(3) SQL Exception... UPlanoContas obterTipoDeConta ... Erro dos Bravos");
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

    if(lngContagem > 1 || lngContagem < 1)
    {
      bolTemContaFilho = true;
    }
    else
    {
      bolTemContaFilho = false;
    }

    return bolTemContaFilho;

  } //Fim verSeTemContaFilho

  //======================== alterarUmRegistro =======================
  public int alterarUmaConta(Connection con, 
      String strCODIGOREDUZIDO       ,  
      String strTIPODECONTA          ,
      String strCODIGODECLASSIFICACAO,
      String strNOMEDACONTA          ,
      String strSALDOINICIACAO       ,
      String strGRAU                 ,
      String strDATAINI              ,
      String strDATAFIN              ,
      String strSALDINICDEB          ,
      String strSALDINICCRED         ,
      String strMOVDEB               ,
      String strMOVCRED              ,
      String strSALDFINDEB           ,
      String strSALDFINCRED          )
  {
     int intErro = 0;
     int intI    = 0;
     //------------------------------
      String strCODIGOREDUZIDO_inc        = "";  
      String strTIPODECONTA_inc           = "";
      String strCODIGODECLASSIFICACAO_inc = "";
      String strNOMEDACONTA_inc           = "";
      String strSALDOINICIACAO_inc        = "";
      String strGRAU_inc                  = "";
      String strDATAINI_inc               = "";
      String strDATAFIN_inc               = "";
      String strSALDINICDEB_inc           = "";
      String strSALDINICCRED_inc          = "";
      String strMOVDEB_inc                = "";
      String strMOVCRED_inc               = "";
      String strSALDFINDEB_inc            = "";
      String strSALDFINCRED_inc           = "";

     //------------------------------
     UCalamGeral  calamgeral    = new UCalamGeral();
     UParamVar    paramvar      = new UParamVar();
     //UPlanoContas planodecontas = new UPlanoContas();
     //UHistoricos  historicos    = new UHistoricos();
     //---------------------- Acessando o Firebird -----------------------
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
     //--------------------------------------------------------
     //System.out.println("  >>>> Iniciando <<<<");

     strCODIGOREDUZIDO_inc = strCODIGOREDUZIDO.trim();
     if(strCODIGOREDUZIDO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strCODIGOREDUZIDO_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     //--------------------------------------------------------
     strTIPODECONTA_inc = strTIPODECONTA.trim(); 
     if(strTIPODECONTA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     //--------------------------------------------------------
     strCODIGODECLASSIFICACAO_inc = strCODIGODECLASSIFICACAO.trim();
     if(strCODIGODECLASSIFICACAO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     String strMascaraObtida = "";
     strMascaraObtida = paramvar.obterMascara();//conn); 20220503
     intErro = paramvar.batimentoContraMascara(strCODIGODECLASSIFICACAO_inc, strMascaraObtida);
     if(intErro > 0)
     {
        return intErro; 
     }
     //intErro = verificarSeCodigoContabilExiste(conn, strCODIGODECLASSIFICACAO_inc, Integer.parseInt(strCODIGOREDUZIDO_inc.trim()));     
     intErro = verificarSeCodigoContabilExiste(strCODIGODECLASSIFICACAO_inc, Integer.parseInt(strCODIGOREDUZIDO_inc.trim()));     
     if(intErro > 0)
     {
        return intErro; 
     }
     //--------------------------------------------------------
     strNOMEDACONTA_inc = strNOMEDACONTA.trim();
     if(strNOMEDACONTA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     //--------------------------------------------------------
     strSALDOINICIACAO_inc = strSALDOINICIACAO.trim();
     if(strSALDOINICIACAO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDOINICIACAO_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDOINICIACAO_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDOINICIACAO_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strGRAU_inc = strGRAU.trim();
     if(strGRAU_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strGRAU_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     //----------------------------------------------------
     strDATAINI_inc = strDATAINI.trim();
     if(strDATAINI_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strDATAINI_inc = calamgeral.ajeitarData(strDATAINI_inc);
     strDATAINI_inc = strDATAINI_inc.replace(".", "-");
     strDATAINI_inc =  calamgeral.inverteDDMMAAemAAAAMMDD(strDATAINI_inc);
     System.out.println("UPlanoContas alterarUmaConta strDATAINI_inc " + strDATAINI_inc + "<@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@<<" );
     intErro = calamgeral.conferirFormatoDeData(strDATAINI_inc);
     if(intErro > 0)
     {
         System.out.println("UPlanoDeConas alterarUmaConta(Connection con, intErro " + intErro + "@@@@@@@@@@@----------@@@@@@@@@@@");
       return intErro;
     }
     // verificar se est� no periodo contabil
     //if(paramvar.bolVerificarSeDataEmPeriodo(conn, strDATAINI_inc) == false)
     //{
     //  //"331 A Data est� fora do per�odo cont�bil vigente"
     //  intErro = 331;
     //  return intErro;
     //}
     //----------------------------------------------------
     strDATAFIN_inc = strDATAFIN.trim();
     if(strDATAFIN_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strDATAFIN_inc = calamgeral.ajeitarData(strDATAFIN_inc);
     strDATAFIN_inc = strDATAFIN_inc.replace(".", "-");
     strDATAFIN_inc =  calamgeral.inverteDDMMAAemAAAAMMDD(strDATAFIN_inc);
     intErro = calamgeral.conferirFormatoDeData(strDATAFIN_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     // verificar se est� no periodo contabil

     //if(paramvar.bolVerificarSeDataEmPeriodo(conn, strDATAFIN_inc) == false)
     //{
     //  //"331 A Data est� fora do per�odo cont�bil vigente"
     //  intErro = 331;
     //  return intErro;
     //}
     //----------------------------------------------------
     strSALDINICDEB_inc   = strSALDINICDEB.trim();
     if(strSALDINICDEB_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDINICDEB_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDINICDEB_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDINICDEB_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strSALDINICCRED_inc = strSALDINICCRED.trim();
     if(strSALDINICCRED_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDINICCRED_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDINICCRED_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDINICCRED_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strMOVDEB_inc       = strMOVDEB.trim();
     if(strMOVDEB_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strMOVDEB_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strMOVDEB_inc);
     intErro = calamgeral.conferirValorMonetario(strMOVDEB_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strMOVCRED_inc      = strMOVCRED.trim();
     if(strMOVCRED_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strMOVCRED_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strMOVCRED_inc);
     intErro = calamgeral.conferirValorMonetario(strMOVCRED_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strSALDFINDEB_inc   = strSALDFINDEB.trim();
     if(strSALDFINDEB_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDFINDEB_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDFINDEB_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDFINDEB_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strSALDFINCRED_inc  = strSALDFINCRED.trim();
     if(strSALDFINCRED_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDFINCRED_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDFINCRED_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDFINCRED_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //+++++++++++++++++++++++++++++++++++++++++++++++++++++++



     //--------------------------------------------------------
     strConsultaSQL = "UPDATE PLANODECONTAS SET "              
        //+ " CODIGOREDUZIDO        =  " + strCODIGOREDUZIDO_inc        + " ,"
          + " TIPODECONTA           = '" +  strTIPODECONTA_inc          + "',"
          + " CODIGODECLASSIFICACAO = '" + strCODIGODECLASSIFICACAO_inc + "',"
          + " NOMEDACONTA           = '" + strNOMEDACONTA_inc           + "',"
          + " SALDOINICIACAO        =  " + strSALDOINICIACAO_inc        + ","
          + " GRAU                  =  " + strGRAU_inc                  + ","
          + " DATAINIC              = '" + strDATAINI_inc               + "',"
          + " DATAFIN               = '" + strDATAFIN_inc               + "',"
          + " SALDINICDEB           =  " + strSALDINICDEB_inc           + ","
          + " SALDINICCRED          =  " + strSALDINICCRED_inc          + ","
          + " MOVDEB                =  " + strMOVDEB_inc                + ","
          + " MOVCRED               =  " + strMOVCRED_inc               + ","
          + " SALDFINDEB            =  " + strSALDFINDEB_inc            + ","
          + " SALDFINCRED           =  " + strSALDFINCRED_inc           //+ ""
          + " WHERE CODIGOREDUZIDO  =  " + strCODIGOREDUZIDO_inc;

         //System.out.println(strConsultaSQL);

         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos/nincluirRegistro");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }

         //.............................................

         //.............................................
     return intErro;
  } //Fim alterarUmaConta
  //==============alterarUmaConta sem con =======================
  public int alterarUmaConta(
      String strCODIGOREDUZIDO       ,  
      String strTIPODECONTA          ,
      String strCODIGODECLASSIFICACAO,
      String strNOMEDACONTA          ,
      String strSALDOINICIACAO       ,
      String strGRAU                 ,
      String strDATAINI              ,
      String strDATAFIN              ,
      String strSALDINICDEB          ,
      String strSALDINICCRED         ,
      String strMOVDEB               ,
      String strMOVCRED              ,
      String strSALDFINDEB           ,
      String strSALDFINCRED          )
  {
     int intErro = 0;
     int intI    = 0;
     //------------------------------
      String strCODIGOREDUZIDO_inc        = "";  
      String strTIPODECONTA_inc           = "";
      String strCODIGODECLASSIFICACAO_inc = "";
      String strNOMEDACONTA_inc           = "";
      String strSALDOINICIACAO_inc        = "";
      String strGRAU_inc                  = "";
      String strDATAINI_inc               = "";
      String strDATAFIN_inc               = "";
      String strSALDINICDEB_inc           = "";
      String strSALDINICCRED_inc          = "";
      String strMOVDEB_inc                = "";
      String strMOVCRED_inc               = "";
      String strSALDFINDEB_inc            = "";
      String strSALDFINCRED_inc           = "";

     //------------------------------
     UCalamGeral  calamgeral    = new UCalamGeral();
     UParamVar    paramvar      = new UParamVar();
     //UPlanoContas planodecontas = new UPlanoContas();
     //UHistoricos  historicos    = new UHistoricos();
	//--------------------------------------
//        Connection conn =null;
//        try
//        {
//            conn = SelectApp.connect();
//        }
//        catch(Exception ex)
//        {
//             ex.printStackTrace();
//        }
		//------------------------------------
//		if(conn == null)
//		{
//                    System.out.println("1.(:-( Conexao conn igual null");
//		}
//		else
//		{
//                    System.out.println("2. (:-)= Conrexao conn NOT null");
//		}
		//----------------------------------------------------
     //System.out.println("  >>>> Iniciando <<<<");

     strCODIGOREDUZIDO_inc = strCODIGOREDUZIDO.trim();
     if(strCODIGOREDUZIDO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strCODIGOREDUZIDO_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     //--------------------------------------------------------
     strTIPODECONTA_inc = strTIPODECONTA.trim(); 
     if(strTIPODECONTA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     //--------------------------------------------------------
     strCODIGODECLASSIFICACAO_inc = strCODIGODECLASSIFICACAO.trim();
     if(strCODIGODECLASSIFICACAO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     String strMascaraObtida = "";
     strMascaraObtida = paramvar.obterMascara(); //conn); 2022053
     intErro = paramvar.batimentoContraMascara(strCODIGODECLASSIFICACAO_inc, strMascaraObtida);
     if(intErro > 0)
     {
        return intErro; 
     }
     intErro = verificarSeCodigoContabilExiste(strCODIGODECLASSIFICACAO_inc, Integer.parseInt(strCODIGOREDUZIDO_inc.trim()));     
     if(intErro > 0)
     {
        return intErro; 
     }
     //--------------------------------------------------------
     strNOMEDACONTA_inc = strNOMEDACONTA.trim();
     if(strNOMEDACONTA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     //--------------------------------------------------------
     strSALDOINICIACAO_inc = strSALDOINICIACAO.trim();
     if(strSALDOINICIACAO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDOINICIACAO_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDOINICIACAO_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDOINICIACAO_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strGRAU_inc = strGRAU.trim();
     if(strGRAU_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strGRAU_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     //----------------------------------------------------
     strDATAINI_inc = strDATAINI.trim();
     if(strDATAINI_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strDATAINI_inc = calamgeral.ajeitarData(strDATAINI_inc);
     strDATAINI_inc = strDATAINI_inc.replace(".", "-");
     strDATAINI_inc =  calamgeral.inverteDDMMAAemAAAAMMDD(strDATAINI_inc);
     System.out.println("UPlanoContas alterarUmaConta strDATAINI_inc " + strDATAINI_inc + "<@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@<<" );
     intErro = calamgeral.conferirFormatoDeData(strDATAINI_inc);
     if(intErro > 0)
     {
         System.out.println("UPlanoDeConas alterarUmaConta(Connection con, intErro " + intErro + "@@@@@@@@@@@----------@@@@@@@@@@@");
       return intErro;
     }
     //----------------------------------------------------
     strDATAFIN_inc = strDATAFIN.trim();
     if(strDATAFIN_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strDATAFIN_inc = calamgeral.ajeitarData(strDATAFIN_inc);
     strDATAFIN_inc = strDATAFIN_inc.replace(".", "-");
     strDATAFIN_inc =  calamgeral.inverteDDMMAAemAAAAMMDD(strDATAFIN_inc);
     intErro = calamgeral.conferirFormatoDeData(strDATAFIN_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     //----------------------------------------------------
     strSALDINICDEB_inc   = strSALDINICDEB.trim();
     if(strSALDINICDEB_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDINICDEB_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDINICDEB_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDINICDEB_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strSALDINICCRED_inc = strSALDINICCRED.trim();
     if(strSALDINICCRED_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDINICCRED_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDINICCRED_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDINICCRED_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strMOVDEB_inc       = strMOVDEB.trim();
     if(strMOVDEB_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strMOVDEB_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strMOVDEB_inc);
     intErro = calamgeral.conferirValorMonetario(strMOVDEB_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strMOVCRED_inc      = strMOVCRED.trim();
     if(strMOVCRED_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strMOVCRED_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strMOVCRED_inc);
     intErro = calamgeral.conferirValorMonetario(strMOVCRED_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strSALDFINDEB_inc   = strSALDFINDEB.trim();
     if(strSALDFINDEB_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDFINDEB_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDFINDEB_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDFINDEB_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strSALDFINCRED_inc  = strSALDFINCRED.trim();
     if(strSALDFINCRED_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDFINCRED_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDFINCRED_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDFINCRED_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //+++++++++++++++++++++++++++++++++++++++++++++++++++++++
     //####################################################
	//	if (conn != null) {
	//		try {
	//			conn.close(); // <-- This is important
	//		} catch (SQLException e) {
	//			// handle exception 
	//		}
	//	}
		//--------------------------------------
        //	Connection conn =null;
        //	try
        //	{
        //	    conn = SelectApp.connect();
        //	}
        //	catch(Exception ex)
        //	{
        //	     ex.printStackTrace();
        //	}
		//------------------------------------
    //##########################################################
     //--------------------------------------------------------
     strConsultaSQL = "UPDATE PLANODECONTAS SET "              
        //+ " CODIGOREDUZIDO        =  " + strCODIGOREDUZIDO_inc        + " ,"
          + " TIPODECONTA           = '" +  strTIPODECONTA_inc          + "',"
          + " CODIGODECLASSIFICACAO = '" + strCODIGODECLASSIFICACAO_inc + "',"
          + " NOMEDACONTA           = '" + strNOMEDACONTA_inc           + "',"
          + " SALDOINICIACAO        =  " + strSALDOINICIACAO_inc        + ","
          + " GRAU                  =  " + strGRAU_inc                  + ","
          + " DATAINIC              = '" + strDATAINI_inc               + "',"
          + " DATAFIN               = '" + strDATAFIN_inc               + "',"
          + " SALDINICDEB           =  " + strSALDINICDEB_inc           + ","
          + " SALDINICCRED          =  " + strSALDINICCRED_inc          + ","
          + " MOVDEB                =  " + strMOVDEB_inc                + ","
          + " MOVCRED               =  " + strMOVCRED_inc               + ","
          + " SALDFINDEB            =  " + strSALDFINDEB_inc            + ","
          + " SALDFINCRED           =  " + strSALDFINCRED_inc           //+ ""
          + " WHERE CODIGOREDUZIDO  =  " + strCODIGOREDUZIDO_inc;

         System.out.println("UPlanoContas alterarUmaConta: " + strConsultaSQL);

         //3########################################20220503
                        if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
         intErro = gravarAlteracaoFinal(strConsultaSQL);
         //#########################################
         
         //try 
         //{
         //  Statement stm = conn.createStatement(); 
         //  int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         //}
         //catch(SQLException ex) //Exception ex)  //
         //{
         //  System.out.println("(2) SQL Exception... 7. Erro dos Bravos/nincluirRegistro");
         //  System.out.println(strConsultaSQL);
         //  ex.printStackTrace();
         //}
	 //	finally {
			if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
		//}
         //.............................................

         //.............................................
     return intErro;
  } //Fim alterarUmaConta sem con

//====================================================
	int gravarAlteracaoFinal(String strConsultaSQL)
	{
		int intErro = 0;	
                //--------------------------------------
                if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
		//--------------------------------------
               
        Connection connn =null;
        try
        {
            connn = SelectApp.connect();
        }
        catch(Exception ex)
        {
             ex.printStackTrace();
        }
		//------------------------------------
		if(connn == null)
		{
                    System.out.println("1.gravarAlteracaoFinal :-( Conexao connn igual null");
		}
		else
		{
                    System.out.println("2. gravarAlteracaoFinal (:-)= Conrexao connn NOT null");
		}
		//----------------------------------------------------

		//----------------------------------------------------
         System.out.println("UPlanoContas alterarUmaConta:\n" + strConsultaSQL);
         try 
         {
           Statement stm = connn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) 
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos/nincluirRegistro");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }
		finally {
			if (connn != null) {
				try {
					connn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
		}
		return intErro;
	} //Fim gravarAlteracaoFinal 1
	//============================================================
        //====================================================
	int gravarAlteracaoFinal(
            String strCODIGOREDUZIDO       ,  
            String strTIPODECONTA          ,
            String strCODIGODECLASSIFICACAO,
            String strNOMEDACONTA          ,
            String strSALDOINICIACAO       ,
            String strGRAU                 ,
            String strDATAINI              ,
            String strDATAFIN              ,
            String strSALDINICDEB          ,
            String strSALDINICCRED         ,
            String strMOVDEB               ,
            String strMOVCRED              ,
            String strSALDFINDEB           ,
            String strSALDFINCRED          )
	{
		//------------------------------
		String strCODIGOREDUZIDO_inc        = strCODIGOREDUZIDO;  
		String strTIPODECONTA_inc           = strTIPODECONTA;
		String strCODIGODECLASSIFICACAO_inc = strCODIGODECLASSIFICACAO;
		String strNOMEDACONTA_inc           = strNOMEDACONTA;
		String strSALDOINICIACAO_inc        = strSALDOINICIACAO;
		String strGRAU_inc                  = strGRAU;
		String strDATAINI_inc               = strDATAINI;
		String strDATAFIN_inc               = strDATAFIN;
		String strSALDINICDEB_inc           = strSALDINICDEB;
		String strSALDINICCRED_inc          = strSALDINICCRED;
		String strMOVDEB_inc                = strMOVDEB;
		String strMOVCRED_inc               = strMOVCRED;
		String strSALDFINDEB_inc            = strSALDFINDEB;
		String strSALDFINCRED_inc           = strSALDFINCRED;
		int intErro = 0;	
		//##########################################################
		//--------------------------------------------------------
		strConsultaSQL = "UPDATE PLANODECONTAS SET "              
		//+ " CODIGOREDUZIDO        =  " + strCODIGOREDUZIDO_inc        + " ,"
          + " TIPODECONTA           = '" +  strTIPODECONTA_inc          + "',"
          + " CODIGODECLASSIFICACAO = '" + strCODIGODECLASSIFICACAO_inc + "',"
          + " NOMEDACONTA           = '" + strNOMEDACONTA_inc           + "',"
          + " SALDOINICIACAO        =  " + strSALDOINICIACAO_inc        + ","
          + " GRAU                  =  " + strGRAU_inc                  + ","
          + " DATAINIC              = '" + strDATAINI_inc               + "',"
          + " DATAFIN               = '" + strDATAFIN_inc               + "',"
          + " SALDINICDEB           =  " + strSALDINICDEB_inc           + ","
          + " SALDINICCRED          =  " + strSALDINICCRED_inc          + ","
          + " MOVDEB                =  " + strMOVDEB_inc                + ","
          + " MOVCRED               =  " + strMOVCRED_inc               + ","
          + " SALDFINDEB            =  " + strSALDFINDEB_inc            + ","
          + " SALDFINCRED           =  " + strSALDFINCRED_inc           //+ ""
          + " WHERE CODIGOREDUZIDO  =  " + strCODIGOREDUZIDO_inc;
         System.out.println("UPlanoContas alterarUmaConta: " + strConsultaSQL);
         //########################################20220503
		 Connection connn =null;
        try
        {
            connn = SelectApp.connect();
        }
        catch(Exception ex)
        {
             ex.printStackTrace();
        }
		//------------------------------------
		if(connn == null)
		{
              System.out.println("1.gravarAlteracaoFinal :-( Conexao connn igual null");
		}
		else
		{
               System.out.println("2. gravarAlteracaoFinal (:-)= Conrexao connn NOT null");
		}
		//----------------------------------------------------

         System.out.println("UPlanoContas alterarUmaConta:\n" + strConsultaSQL);
         try 
         {
           Statement stm = connn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) 
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos/nincluirRegistro");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }
		finally {
			if (connn != null) {
				try {
					connn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
		}
		return intErro;
	} //Fim gravarAlteracaoFinal 2 
	//============================================================



  //====================== Zerar Todos Campos de Valor ==============
  public int     zerarTodosCamposDeValorDoPlanoDeContas(Connection con)  
  {
     int intErro = 0;
     //------------------------------
     UCalamGeral  calamgeral    = new UCalamGeral();
     UParamVar    paramvar      = new UParamVar();
     //UPlanoContas planodecontas = new UPlanoContas();
     //UHistoricos  historicos    = new UHistoricos();
     //---------------------- Acessando o Firebird -----------------------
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
     //--------------------------------------------------------
     //--------------------------------------------------------
     strConsultaSQL = "UPDATE PLANODECONTAS SET "              
          + " SALDINICDEB           =  0 ,"
          + " SALDINICCRED          =  0 ,"
          + " MOVDEB                =  0 ,"
          + " MOVCRED               =  0 ,"
          + " SALDFINDEB            =  0 ,"
          + " SALDFINCRED           =  0" ;

         //System.out.println(strConsultaSQL);

         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos/nincluirRegistro");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }

         //.............................................

     return intErro;

  } //Fim zerarTodosCamposDeValor
  
  //=================================================================
  public int zerarSomasSinteticas(Connection con)
  {
     int intErro = 0;
     //------------------------------
     UCalamGeral  calamgeral    = new UCalamGeral();
     UParamVar    paramvar      = new UParamVar();
     //---------------------- Acessando o Firebird -----------------------
     if(conn == null)
     try 
     {
       ativarConexaoFirebird();
     }  
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     //--------------------------------------------------------
     strConsultaSQL = "UPDATE PLANODECONTAS SET "              
          + " SALDINICDEB           =  0 ,"
          + " SALDINICCRED          =  0 ,"
          + " MOVDEB                =  0 ,"
          + " MOVCRED               =  0 ,"
          + " SALDFINDEB            =  0 ,"
          + " SALDFINCRED           =  0  " 
          + " WHERE TIPODECONTA = 'R' OR TIPODECONTA = 'T' "
          + " OR    TIPODECONTA = 'r' OR TIPODECONTA = 't' " ;

         //System.out.println(strConsultaSQL);

         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos/nzerarSomasSinteticas");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }

         //.............................................

     return intErro;

  } //Fim zerarSomasSinteticas

  //====================== incluir uma Cobnta =======================
  public int incluirUmaConta( ////Connection con, 
      String strCODIGOREDUZIDO       ,  
      String strTIPODECONTA          ,
      String strCODIGODECLASSIFICACAO,
      String strNOMEDACONTA          ,
      String strSALDOINICIACAO       ,
      String strGRAU                 ,
      String strDATAINI              ,
      String strDATAFIN              ,
      String strSALDINICDEB          ,
      String strSALDINICCRED         ,
      String strMOVDEB               ,
      String strMOVCRED              ,
      String strSALDFINDEB           ,
      String strSALDFINCRED          )
  {
     int intErro = 0;
     int intI    = 0;
     //con = null;
     //------------------------------
     	 //------------------------------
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
     //------------------------------
     //-----------------------------
      String strCODIGOREDUZIDO_inc        = "";  
      String strTIPODECONTA_inc           = "";
      String strCODIGODECLASSIFICACAO_inc = "";
      String strNOMEDACONTA_inc           = "";
      String strSALDOINICIACAO_inc        = "";
      String strGRAU_inc                  = "";
      String strDATAINI_inc               = "";
      String strDATAFIN_inc               = "";
      String strSALDINICDEB_inc           = "";
      String strSALDINICCRED_inc          = "";
      String strMOVDEB_inc                = "";
      String strMOVCRED_inc               = "";
      String strSALDFINDEB_inc            = "";
      String strSALDFINCRED_inc           = "";

     //------------------------------
     UCalamGeral  calamgeral    = new UCalamGeral();
     UParamVar    paramvar      = new UParamVar();
     //UPlanoContas planodecontas = new UPlanoContas();
     //UHistoricos  historicos    = new UHistoricos();
     //---------------------- Acessando o Firebird -----------------------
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
     //--------------------------------------------------------
System.out.println("upLANCONTAS incluirUmaConta I  >>>> Iniciando <<<<  <+++++++++++++++++++++++++++++++<<,");

     strCODIGOREDUZIDO_inc = strCODIGOREDUZIDO.trim();
     if(strCODIGOREDUZIDO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strCODIGOREDUZIDO_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     //--------------------------------------------------------
     strTIPODECONTA_inc = strTIPODECONTA.trim(); 
     if(strTIPODECONTA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     //--------------------------------------------------------
System.out.println("A  <oooooooooooooooooooooooooooooooooo<<");
     strCODIGODECLASSIFICACAO_inc = strCODIGODECLASSIFICACAO.trim();
     if(strCODIGODECLASSIFICACAO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
System.out.println("B  <ooooooooooooooooooooooooooooooooooooooooooo<<");
     String strMascaraObtida = "";
     strMascaraObtida = paramvar.obterMascara();  //conn); 20220503
     intErro = paramvar.batimentoContraMascara(strCODIGODECLASSIFICACAO_inc, strMascaraObtida);
     if(intErro > 0)
     {
        return intErro; 
     } 

     //intErro = verificarSeCodigoContabilExiste(conn, strCODIGODECLASSIFICACAO_inc); //, Integer.parseInt(strCODIGOREDUZIDO_inc.trim()));     
     intErro = verificarSeCodigoContabilExiste(strCODIGODECLASSIFICACAO_inc); //, Integer.parseInt(strCODIGOREDUZIDO_inc.trim()));     
     if(intErro > 0)
     {
        //return intErro; 
     }
     else
     {
        //"228 O C�digo Cont�bil j� existe"
        return 228;
     }
System.out.print("C  <oooooooooooooooooooooooooooooooooooooooo<<");
     //--------------------------------------------------------
     strNOMEDACONTA_inc = strNOMEDACONTA.trim();
     if(strNOMEDACONTA_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     //--------------------------------------------------------
     strSALDOINICIACAO_inc = strSALDOINICIACAO.trim();
     if(strSALDOINICIACAO_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDOINICIACAO_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDOINICIACAO_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDOINICIACAO_inc);
System.out.println("D  <oooooooooooooooooooooooooooooooooooooooo<<");     
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strGRAU_inc = strGRAU.trim();
     if(strGRAU_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     intErro = calamgeral.conferirNumeroInteiro(strGRAU_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     //----------------------------------------------------
     strDATAINI_inc = strDATAINI.trim();
System.out.print("E  <oooooooooooooooooooooooooooooooooooooooo<<");     
     if(strDATAINI_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     
     strDATAINI_inc = strDATAINI_inc.replace(".", "-");
     strDATAINI_inc = calamgeral.ajeitarData(strDATAINI_inc);
     intErro = calamgeral.conferirFormatoDeData(strDATAINI_inc);
     System.out.println("E1.1 <oooooooooooooooooooooooooooooooooooooooo<<" + " strDATAINI_inc " + strDATAINI_inc);       
     if(intErro > 0)
     {
       return intErro;
     }
     System.out.print("E1.2 <oooooooooooooooooooooooooooooooooooooooo<<");            
     // verificar se est� no periodo contabil
     //if(paramvar.bolVerificarSeDataEmPeriodo(conn, strDATAINI_inc) == false)
     //{
     //  //"331 A Data est� fora do per�odo cont�bil vigente"
     //  intErro = 331;
     //  return intErro;
     //}
     //----------------------------------------------------
     strDATAFIN_inc = strDATAFIN.trim();
     strDATAFIN_inc =  strDATAFIN_inc.replace(".", "-");
     System.out.print("E1  <oooooooooooooooooooooooooooooooooooooooo<<");  
     if(strDATAFIN_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strDATAFIN_inc = calamgeral.ajeitarData(strDATAFIN_inc);
     intErro = calamgeral.conferirFormatoDeData(strDATAFIN_inc);
     if(intErro > 0)
     {
       return intErro;
     }
     // verificar se est� no periodo contabil

     //if(paramvar.bolVerificarSeDataEmPeriodo(conn, strDATAFIN_inc) == false)
     //{
     //  //"331 A Data est� fora do per�odo cont�bil vigente"
     //  intErro = 331;
     //  return intErro;
     //}
     //----------------------------------------------------
System.out.print( "F  <oooooooooooooooooooooooooooooooooooooooo<<");   
     strSALDINICDEB_inc   = strSALDINICDEB.trim();
     if(strSALDINICDEB_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDINICDEB_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDINICDEB_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDINICDEB_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strSALDINICCRED_inc = strSALDINICCRED.trim();
     if(strSALDINICCRED_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDINICCRED_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDINICCRED_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDINICCRED_inc);
System.out.print("G  <oooooooooooooooooooooooooooooooooooooooo<<");        
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strMOVDEB_inc       = strMOVDEB.trim();
     if(strMOVDEB_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strMOVDEB_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strMOVDEB_inc);
     intErro = calamgeral.conferirValorMonetario(strMOVDEB_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strMOVCRED_inc      = strMOVCRED.trim();
     if(strMOVCRED_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strMOVCRED_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strMOVCRED_inc);
     intErro = calamgeral.conferirValorMonetario(strMOVCRED_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strSALDFINDEB_inc   = strSALDFINDEB.trim();
     if(strSALDFINDEB_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDFINDEB_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDFINDEB_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDFINDEB_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //----------------------------------------------------
     strSALDFINCRED_inc  = strSALDFINCRED.trim();
     if(strSALDFINCRED_inc.equals("") == true)
     {
       //"17. Campos em branco n�o s�o permitidos"
       intErro = 17;
       return intErro;
     }
     strSALDFINCRED_inc = calamgeral.converterVirgulaParaPontoEmValorMonetario(strSALDFINCRED_inc);
     intErro = calamgeral.conferirValorMonetario(strSALDFINCRED_inc);
     if(intErro > 0)
     {
        return intErro; 
     }
     //+++++++++++++++++++++++++++++++++++++++++++++++++++++++



     //--------------------------------------------------------
     strConsultaSQL = "INSERT INTO PLANODECONTAS VALUES ("             
          + ""  + strCODIGOREDUZIDO_inc        + " ,"
          + "'" +  strTIPODECONTA_inc          + "',"
          + "'" + strCODIGODECLASSIFICACAO_inc + "',"
          + "'" + strNOMEDACONTA_inc           + "',"
          + ""  + strSALDOINICIACAO_inc        + ","
          + ""  + strGRAU_inc                  + ","
          + "'" + strDATAINI_inc               + "',"
          + "'" + strDATAFIN_inc               + "',"
          + ""  + strSALDINICDEB_inc           + ","
          + ""  + strSALDINICCRED_inc          + ","
          + ""  + strMOVDEB_inc                + ","
          + ""  + strMOVCRED_inc               + ","
          + ""  + strSALDFINDEB_inc            + ","
          + ""  + strSALDFINCRED_inc           + ", "
          + "'x'"  
          + ")";

         System.out.println(strConsultaSQL);

         try 
         {
           Statement stm = conn.createStatement(); 
           int intUpdateCount = stm.executeUpdate(strConsultaSQL);
         }
         catch(SQLException ex) //Exception ex)  //
         {
           System.out.println("(2) SQL Exception... 7. Erro dos Bravos/nincluirRegistro");
           System.out.println(strConsultaSQL);
           ex.printStackTrace();
         }
         //.............................................
         //--------------------------------------------- 2022
		 finally {
			if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
                 }
		 //---------------------------------------------

     return intErro;
  } //Fim incluirUmaConta

  // ======================= excluirUmaConta =========================
  public int excluirUmaConta(String strCodigoReduzido)  ////Connection con, 
  // public int excluirUmRegistroDaTabelaLancamentos(Connection con, String strClave)
   {
     //if (con != null) {
    //				try {
//					con.close(); // <-- This is important
//				} catch (SQLException e) {
//					// handle exception 
//				}
//			} 
     int intErro = 0;
     strCodigoReduzido = strCodigoReduzido.trim();
     //...............................................
     //---------------------------------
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
     //if(conn == null); 
     //try 
     //{
     //  ativarConexaoFirebird();
     //}  //Fim Try
     //catch(Exception ex)  //SQLException ex) //
     //{
     //  System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
     //  ex.printStackTrace();
     //}
     //--------------------------------------------------------
     UCalamGeral calamgeral = new UCalamGeral();
     // -------- verificar se strCodigoReduzido � um numero inteiro positivo
     intErro = calamgeral.conferirNumeroInteiro(strCodigoReduzido);
     if(intErro > 0)
     {
        return intErro;
     }
     // -------- verificar se este Codigo Reduzido existe
     int intCodigoReduzido = 0;
     intCodigoReduzido = Integer.parseInt(strCodigoReduzido);
//%%##
     intErro = verificarSeCodigoReduzidoExiste(conn, intCodigoReduzido);
     if(intErro > 0)
     {
        return intErro;
     }
     // -------- Verificar se tem subcontas ou se est� vinculado a algum lan�amento
     //UPlanoContas planodecontas = new UPlanoContas();
     ULancamentos lancamentos   = new ULancamentos();

     String strObterTipo = "";
     //int    intCodigoReduzido = 0;
     //intCodigoReduzido = Integer.parseInt(strCodigoReduzido);

     strObterTipo = obterTipoDaConta(conn, intCodigoReduzido);
     if(strObterTipo.trim().length() > 1) 
     {
       if(strObterTipo.trim().substring(0,1).equals("-"))
       {
         //JOptionPane.showMessageDialog(null,"Erro (1) na obten��o do Tipo da Conta ", "Aviso",JOptionPane.PLAIN_MESSAGE);
         //"225 Erro na obten��o do Tipo da Conta"
         intErro = 225;
         return intErro;
       }
     }
     int intTipoDeConta = 0; //1 = R; 2 = T; 3 = A
     if(strObterTipo.trim().equals("R") || strObterTipo.trim().equals("r"))
     {
       intTipoDeConta = 1;
     }
     else
     {
       if(strObterTipo.trim().equals("T") || strObterTipo.trim().equals("t"))
       {
         intTipoDeConta = 2;
       }
       else
       {
         if(strObterTipo.trim().equals("A") || strObterTipo.trim().equals("a"))
         {
           intTipoDeConta = 3;
         }
         else
         {
           //JOptionPane.showMessageDialog(null,"Erro (2) na obten��o do Tipo da Conta ", "Aviso",JOptionPane.PLAIN_MESSAGE);
           //"225 Erro na obten��o do Tipo da Conta"
           intErro = 225;
           return intErro;
         }
      }
   }
   String strCodClassif = "";
   strCodClassif = obterCodigoContabil(conn, intCodigoReduzido);
   
   switch(intTipoDeConta)
   {
      case 1: // R
      case 2: // T N�o pode ter subconta no plano de contas
        if(verSeTemContaFilho(strCodClassif.trim()) == true) ////conn, 
        {  //Estudar se vai permitir alterar  <<*****
          //JOptionPane.showMessageDialog(PlanoDeContasGui.this,"A conta " + jtxfCodClassif.getText().trim() + " tem subcontas\ne assim n�o pode ser excluida");
          //"216 A Conta que se pretende excluir tem Conta subordinada"
          intErro = 216;
          return intErro;
        }
        break;
      case 3: // A N�o pode estar em nenhum lancamento na tabela lancamentos
        if(lancamentos.verificarSeTemLancamentoComDadaConta( strCodClassif.trim()) == true) ////conn, 
        {  //Estudar se vai permitir alterar  <<*****
          //JOptionPane.showMessageDialog(PlanoDeContasGui.this,"A conta " + jtxfCodClassif.getText().trim() + " consta em lancamentos\ne assim n�o pode ser excluida");
          //"226 A Conta Anal�tica que se pretende excluir � usada em Lan�amento e assim n�o pode ser excluida" 
          intErro = 226;
          return intErro;
        }
        break;
      default: // Erro
        //JOptionPane.showMessageDialog(null,"Erro (3) na verifica��o da existencia de\nsubcontas ou lan�amentos com a conta", "Aviso",JOptionPane.PLAIN_MESSAGE);
        //"227 Erro desconhecido {:-( na verifica��o da existencia de\nsubcontas ou lan�amentos com a conta"
        intErro = 227;
        return intErro;
    }

    //......... excluir o registro da conta .........................
     try
     {
       strConsultaSQL = "DELETE FROM PlanoDeContas  WHERE CODIGOREDUZIDO = " + strCodigoReduzido.trim();
       Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       int intUpdateCount = stm.executeUpdate(strConsultaSQL);

       System.out.println(" >>>>>>>>>>> Executou DELETE de um Registro FROM PlanoDeContas <<<<<<<<<<<");
       //.............................................
     }  //Fim Try
     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos -- excluirUmaConta");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     		finally {
			if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
		}

     return (intErro);


   } // Fim excluirUmaConta

   //================= VerificarConsistenciaPlanoContas ==============
   public String  verificarConsistenciaPlanoContas(Connection con)
   {
      FileOutputStream fout;
      int    intErro = 0;
      String strErro = "";
      conn = con;
      //---------------------- Abrir arquivo de saida ---------------------     
      try
      {
        fout = new FileOutputStream("Conferencia.txt");
      }
      catch(FileNotFoundException e)
      {
        //"429 Erro ao abrir o arquivo de erros Conferencia.txt"  
        intErro = 429 * -1;
        strErro = Integer.toString(intErro);
        return(strErro);
      }
      //---------------------- Acessando o Firebird -----------------------
      if(conn == null)
      try 
      {
        ativarConexaoFirebird();
      }  //Fim Try
      catch(Exception ex)  //SQLException ex) //
      {
        System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
        ex.printStackTrace();
        //--------------------------------------------------------
        try
        {
          fout.close();
        }
        catch(Exception ec)
        {
          System.out.println("erro ao fechar arquivo Conferencia.txt");
        }
        //------------------------------------------------------
      }
      //--------------------------------------------------------

      String strCodigoContabilPai = "";
      int    intIteracoes         = 0;
      int    intGrauCalculado     = 0;
      String strMensagemDeErro    = "";
      String vbCrLf               = "\n"; //#13+#10;
   
      String strVerificarConsistenciaPlanoContas = "";

      //DataModule1Basico.ClientDataSetPlanCont.Refresh;

      intErro = verSeTabelaPlanoContasVazio(conn);
      if(intErro > 0)
      {
         strErro = "206 A tabela PlanoDeContas est� vazia";
         //--------------------------------------------------------
         try
         {
           fout.close();
         }
         catch(Exception e)
         {
           System.out.println("erro ao fechar arquivo lancamentos.txt");
         }
         //------------------------------------------------------
         return strErro;
      }

   //------------------------ Verificar se existe conta pai -----------------
   //DataModule1Basico.ClientDataSetPlanCont.First;
   String strRichTextBox1 = "";
   strMensagemDeErro = "";
   intIteracoes      = 0;
   int intCaractereExportar = 0;

    try
    {
       UCalamGeral calamgeral = new UCalamGeral();
       strConsultaSQL = "select * from planodecontas order by codigodeclassificacao";

       Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL);

       strRichTextBox1 = ""; 

       //while DataModule1Basico.ClientDataSetPlanCont.Eof = false do
       while (rs.next())
       {
         strMensagemDeErro = "";

         //if(Trim(DataModule1Basico.ClientDataSetPlanCont.FieldByName('TipoDeConta').AsString) ) = 'R'  then
         if(rs.getString("TIPODECONTA").equals("R") == true)
         { 
         } 
         else
         { 
           //strCodigoContabilPai := DeterminarCodContabilPai(Trim(DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoDeClassificacao').AsString) );
           strCodigoContabilPai = determinarCodContabilPai(rs.getString("CODIGODECLASSIFICACAO")); //String strCodContabilFilho );
           //if DataModule1AuxiliarCLX.ClientDataSetPlanContAux.Locate('CodigoDeClassificacao',strCodigoContabilPai,[loCaseInsensitive]) = true then
           if(verificarSeCodigoContabilExisteBoolean(conn, strCodigoContabilPai.trim()) == true)
           { 
           } 
           else
           { 
               strMensagemDeErro = strMensagemDeErro + "Erro na Conta de Codigo Reduzido "
               + rs.getString("CODIGOREDUZIDO")
               + " Codigo Contabil Pai n�o encontrado - conta orf� " + vbCrLf;
               //System.out.println("1. " + strMensagemDeErro);
               intErro = intErro + 1;
           } 
         } //end;
         intIteracoes = intIteracoes + 1;

         //......................................................
         if(strMensagemDeErro.length() > 1000 )
         { 
           strMensagemDeErro = strMensagemDeErro +  vbCrLf
             + " Primeira fase: Verificar se h� conta Pai" + vbCrLf
             + " H� mais erros - corrija estes primeiro, e depois reaplique o Teste" + vbCrLf;
             //System.out.println("*** " + strMensagemDeErro);
             intErro = intErro + 1;
           //----------- gravar os caracteres da linha  ---------------------------
           try
           {
             for(int intK = 0; intK < strMensagemDeErro.length(); intK++)
             {
               intCaractereExportar = strMensagemDeErro.charAt(intK); 
               fout.write(intCaractereExportar);
             }
           }         
           catch(IOException e)
           {
              System.out.println("Erro de Arquivo de Saida");
           }
           //--------------------------------------
         } 
         //------------------------------------------------

         //DataModule1Basico.ClientDataSetPlanCont.Next;
       } //Fim while

       //--------------------------- Verificar se grau est� correto ----------------
       //DeterminarOGrauDaConta  
       //DataModule1Basico.ClientDataSetPlanCont.First;
       intGrauCalculado = 0;
       intIteracoes = 0;

       //while DataModule1Basico.ClientDataSetPlanCont.Eof = false do
       while (rs.next())
       {
         strMensagemDeErro = "";
         intGrauCalculado = 0;
         intGrauCalculado = determinarOGrauDaConta(rs.getString("CODIGODECLASSIFICACAO").trim());//DeterminarOGrauDaConta(DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoDeClassificacao').AsString);

         if( intGrauCalculado == rs.getInt("GRAU")) //DataModule1Basico.ClientDataSetPlanCont.FieldByName('Grau').AsInteger ) 
         { 
         } 
         else
         { 
           //'204 C�digo Cont�bil N�O encontrado');
           strMensagemDeErro = strMensagemDeErro + "Erro na Conta de Codigo Reduzido "
               + rs.getString("CODIGOREDUZIDO")    //IntToStr(DataModule1Basico.ClientDataSetPlanCont.FieldByName('CodigoReduzido').AsInteger)
               + " C�digo do Grau ERRADO "
               + " Grau registrado: " + rs.getString("Grau")
               + " Grau Calculado: "  + Integer.toString(intGrauCalculado) + vbCrLf;
               //System.out.println("2. " + strMensagemDeErro);
               intErro = intErro + 1;
         }
 
         //intIteracoes = intIteracoes + 1;

         //......................................................
         if(strMensagemDeErro.length() > 1000)
         { 
           strMensagemDeErro = strMensagemDeErro +  vbCrLf
             + " Segunda fase: Verificar recalculando o Grau da Conta" + vbCrLf
             + " H� mais erros - corrija estes primeiro, e depois reaplique o Teste" + vbCrLf;
         } 
         //------------------------------------------------

         //DataModule1Basico.ClientDataSetPlanCont.Next;
       } //end; //while

       //if( strMensagemDeErro.equals(""))
       //{ 
       //  strMensagemDeErro = "";
       //}
       //strVerificarConsistenciaPlanoContas = strMensagemDeErro;
       //---------------------------------------------------------------------------


    }

    catch(SQLException e)
    {
        System.out.println("SQL Exception... Erro dos Bravos em Lancamentos");
        e.printStackTrace();
         //--------------------------------------------------------
         try
         {
           fout.close();
         }
         catch(Exception ed)
         {
           System.out.println("erro ao fechar arquivo lancamentos.txt");
         }
         //------------------------------------------------------

    }

    if(intErro < 1)     //strMensagemDeErro.equals("") == true)
    {
       strErro = "";
    }
    else
    {         
       strErro = "Com Erro(s)";
    } 
    System.out.println("VerificarConsistenciaPlanoContas: " + strErro);

         //--------------------------------------------------------
         try
         {
           fout.close();
         }
         catch(Exception e)
         {
           System.out.println("erro ao fechar arquivo lancamentos.txt");
         }
         //------------------------------------------------------


      return strErro;

   } //Fim VerificarConsistenciaPlanoContas
  
   //=== 1 =============== apurarSaldoFinalTotalAnaliticas ===========
   public double  apurarSaldoFinalTotalContasAnaliticas(Connection con, String strCampoAserSomado)
   {
     double dblSoma = 0;
     //saldinicdeb, saldiniccred, movdeb, movcred, saldfindeb, saldfincred
     strCampoAserSomado = strCampoAserSomado.trim();

     if(strCampoAserSomado.equals("saldinicdeb") ||
        strCampoAserSomado.equals("saldiniccred") ||
        strCampoAserSomado.equals("movdeb") ||
        strCampoAserSomado.equals("movcred") ||
        strCampoAserSomado.equals("saldfindeb") ||
        strCampoAserSomado.equals("saldfincred") )
     {
     }
     else
     {
       //"230 Apenas os campos saldinicdeb, saldiniccred, movdeb, movcred, saldfindeb e saldfincred\ndo Plano de Contas podem ser somados"  
       dblSoma = -230; 
       return dblSoma;
     }
     //---------------------- Acessando o Firebird -----------------------
     conn = con;
     if(conn == null)
     try 
     {
       ativarConexaoFirebird();
     }  
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------



     //select sum(saldfindeb) as soma from planodecontas where tipodeconta = 'A'
     try
     {
      //-----------------------------

      Statement stm = conn.createStatement();
      strConsultaSQL = "select sum(" + strCampoAserSomado + ") as soma from planodecontas where tipodeconta = 'A'";  

       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       dblSoma = rs.getDouble("soma");

    }
    catch(SQLException e) //fim (1)
    {
        System.out.println("(3) SQL Exception... UPlanoContas obterTipoDeConta ... Erro dos Bravos");
        e.printStackTrace();
    }

      //----------------------------------------------------
      return dblSoma;
   } //Fim apurarSaldoFinalTotalAnaliticas

   //===== 2 ==incluindo Grupos de Contas = apurarSaldoFinalTotalContasAnaliticas ======
   public double  apurarSaldoFinalTotalContasAnaliticas(Connection con, String strCampoAserSomado, String strGruposDeContas)
   {
     double dblSoma = 0;
     //saldinicdeb, saldiniccred, movdeb, movcred, saldfindeb, saldfincred
     strCampoAserSomado = strCampoAserSomado.trim();

     if(strCampoAserSomado.equals("saldinicdeb") ||
        strCampoAserSomado.equals("saldiniccred") ||
        strCampoAserSomado.equals("movdeb") ||
        strCampoAserSomado.equals("movcred") ||
        strCampoAserSomado.equals("saldfindeb") ||
        strCampoAserSomado.equals("saldfincred") )
     {
     }
     else
     {
       //"230 Apenas os campos saldinicdeb, saldiniccred, movdeb, movcred, saldfindeb e saldfincred\ndo Plano de Contas podem ser somados"  
       dblSoma = -230; 
       return dblSoma;
     }
     // ----- Veriicar se strGrupoDeContas s� contem 0 a 9  "0123456789"
     strConsultaSQL = "select sum(" + strCampoAserSomado + ") as soma from planodecontas where tipodeconta = 'A'";  

     int    intContaOcorrencias   = 0;
     String strGruposSelecionados = "";

     strGruposDeContas = strGruposDeContas.trim();
     if( strGruposDeContas.indexOf('0') >= 0)
     {
        //intContaOcorrencias = intContaOcorrencias + 1;
     }
     else
     {
        if( strGruposDeContas.indexOf('1') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('1%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('1%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
        if( strGruposDeContas.indexOf('2') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('2%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('2%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
        if( strGruposDeContas.indexOf('3') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('3%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('3%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
        if( strGruposDeContas.indexOf('4') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('4%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('4%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
        if( strGruposDeContas.indexOf('5') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('5%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('5%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
        if( strGruposDeContas.indexOf('6') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('6%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('6%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
        if( strGruposDeContas.indexOf('7') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('7%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('7%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
        if( strGruposDeContas.indexOf('8') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('8%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('8%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
        if( strGruposDeContas.indexOf('9') >= 0)
        {
          if(intContaOcorrencias < 1)
          { 
            strGruposSelecionados = strGruposSelecionados + " and (codigodeclassificacao like('9%') ";
          }
          else
          {
            strGruposSelecionados = strGruposSelecionados + " or codigodeclassificacao like('9%') ";    
          }
          intContaOcorrencias = intContaOcorrencias + 1;
        }
     }
     if(intContaOcorrencias > 0)
     {
        strGruposSelecionados = strGruposSelecionados + ")";
     }

     strConsultaSQL = strConsultaSQL + strGruposSelecionados; 
     //System.out.println(strConsultaSQL); 
     // "select sum(" + strCampoAserSomado + ") as soma from planodecontas 
     //  where tipodeconta = 'A' and";  

     // select sum(saldfindeb) as soma from planodecontas
     // where tipodeconta = 'A' and codigodeclassificacao like('1%') 

     // select sum(saldfindeb) as soma from planodecontas
     // where tipodeconta = 'A' and (codigodeclassificacao like('1%') or codigodeclassificacao like('2%'))

     //---------------------- Acessando o Firebird -----------------------
     conn = con;
     if(conn == null)
     try 
     {
       ativarConexaoFirebird();
     }  
     catch(Exception ex)  //SQLException ex) //
     {
       System.out.println("(2) SQL Exception... 6. Erro dos Bravos");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     try
     {
       Statement stm = conn.createStatement();
       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       dblSoma = rs.getDouble("soma");

    }
    catch(SQLException e) //fim (1)
    {
        System.out.println("(3) SQL Exception... UPlanoContas obterTipoDeConta ... Erro dos Bravos");
        e.printStackTrace();
    }

      //----------------------------------------------------
      return dblSoma;
   } //Fim incluindo Grupos de Contas / apurarSaldoFinalTotalContasAnaliticas

  //===================================================================================

  public int gerarCorpoDoRelatorio(
     Connection con,
     String strLinhasSQL ,
     String strLinhas,
     int intTipoImpressao) // 1 - colocar na tela/arquivo; 2 - matricial; 3 - grafica)
  {
    String strFileName       = "";
    String ansArquivExport   = "";
    int    intI              = 0;
    String strCarac          = "";
    String strToken          = "";
    String strCabecalho      = "";

    int    intMaxLinhas      = 0;
    int    intLinhaAtual     = 0;
    int    intPaginaAtual    = 1;

    int intErro              = 0;
    UCalamGeral calamgeral = new UCalamGeral();

    if(calamgeral.verSeStringSoTemNumeros(strLinhas.trim()) == true)
    {
      intMaxLinhas = Integer.parseInt(strLinhas.trim());
    }
    else
    {
       //"32. Apenas numeros de 0 a 9 s�o permitidos"
       intErro = 32;
       //JOptionPane.showMessageDialog(RelatorioPlanoDeContasGui.this, "Selecione a quantidade de Linhas por P�gina;\nSe digitar valor diferente de 60 ou 96\naperte Enter" , "Error", JOptionPane.ERROR_MESSAGE);
       return intErro;
    }
    //...................................................

    if( intMaxLinhas < 1 )
    {
      //'23. MaxLinhas � menor do que 1;
      intErro = 23;
      return intErro;
    }

    //--------------------------------------------------------
    conn = con;
    if(conn == null)
    try 
    {
      ativarConexaoFirebird();
    }  //Fim Try
    catch(Exception ex) 
    {
      ex.printStackTrace();
    }
    //--------------------------------------------------------

    //--------------------------------------------------------
    ////memPlanoContas.Font.Name := 'Courier New';
    ////memPlanoContas.Font.Size := 7;
    ////memPlanoContas.Text      := '';

    if(verSeTabelaPlanoContasVazio(conn) > 0)
    {
       //"206 A tabela PlanoDeContas est� vazia"
       intErro = 206;
       return intErro; 
    }   

     int    intContagemDeCampos = 0; 
     String strLinhaExportar    = "";
     int intCaractereExportar   = 0;
     FileOutputStream fout;

     int intExportarHistoricos = 0;
     ansArquivExport = "";

     strConsultaSQL = strLinhasSQL.trim();
     //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
    
     //if(intTipoImpressao == 1)
     //{
       //---------------------- Abrir arquivo de saida ---------------------     
       try
       {
         fout = new FileOutputStream("RelPCont.txt");
       }
       catch(FileNotFoundException e)
       {
        //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
         intErro = 221;
         return(intErro);
       }
     //}
     //......................................................
     String strCodigoReduzido = "";
     String strGrau           = "";
     
     try
     {
       Statement stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       ResultSet rs = stm.executeQuery(strConsultaSQL);
       while (rs.next())
       {
          //lngCodigoReduzido         = rs.getLong("CODIGOREDUZIDO");          // 1);
          strCodigoReduzido         = rs.getString("CODIGOREDUZIDO");          // 1);

          strTipoDeConta            = rs.getString("TIPODECONTA");           // 2);
          strCodigoDeClassificacao  = rs.getString("CODIGODECLASSIFICACAO"); // 3);
          strNomeDaConta            = rs.getString("NOMEDACONTA");           // 4);
          dblSaldoIniciacao         = rs.getDouble("SALDOINICIACAO");        // 5);

          //lngGrau                   = rs.getLong("GRAU");                    // 6);
          strGrau                   = rs.getString("GRAU");                    // 6);

          strDataInic               = rs.getString("DATAINIC");              // 7);
          strDataFin                = rs.getString("DATAFIN");               // 8);
          dblSaldInicDeb            = rs.getDouble("SALDINICDEB");           // 9);
          dblSaldInicCred           = rs.getDouble("SALDINICCRED");          //10);
          dblMovDeb                 = rs.getDouble("MOVDEB");                //11);
          dblMovCred                = rs.getDouble("MOVCRED");               //12);
          dblSaldFinDeb             = rs.getDouble("SALDFINDEB");            //13);
          dblSaldFinCred            = rs.getDouble("SALDFINCRED");           //14);

          //-------------- gravar cabecalho --------------------------------------
          intLinhaAtual += 1;
          if(intLinhaAtual > Integer.parseInt(strLinhas) || intPaginaAtual == 1)
          {
            strCabecalho    = cabecalho(conn, intPaginaAtual);
            //System.out.println(strCabecalho);

            intLinhaAtual   = 6; //4;
            intPaginaAtual += 1;
            switch(intTipoImpressao)
            {
              case 1:
                try
                {
                  for(int intK = 0; intK < strCabecalho.length(); intK++)
                  {
                    intCaractereExportar = strCabecalho.charAt(intK); //, intK+1) ;
                    fout.write(intCaractereExportar);
                  }
                }
                catch(IOException e)
                {
                  System.out.println("Erro de Arquivo de Saida");
                }
                break;
              case 2:

                break;
              case 3:

                break;
            } //Fim switch
          } // Fim if
          //----------- gravar os caracteres da linha  ---------------------------
          strLinhaExportar = 
              strCodigoReduzido     +  "\t"
              + strTipoDeConta +  " "
              + strCodigoDeClassificacao +  " "
              + strNomeDaConta +  " "
              + strGrau +  "\r\n";
 
          //=============================================
          switch(intTipoImpressao)
          {
            case 1: 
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
              break;
            case 2:
     
              break;
            case 3:

              break;

          } //Fim switch
          //==========================================================

        } //Fim while


      }  //Fim Try?
      catch(SQLException e)
      {
        System.out.println("(2I) SQL Exception... Erro dos Bravos");
        e.printStackTrace();
      }
      //---------------------------------------------------------------
      //if(intTipoImpressao == 1)
      //{
        try
        {
          fout.close();
        }
        catch(Exception e)
        {
          System.out.println("erro ao fechar arquivo PlanCont.txt");
        }
      //}
      return intErro;
   } //Fim gerarCorpoDoRelatorio


   //============================ Cabecalho ================================
   public String cabecalho(Connection con, int intNumPag)
   {
     UCalamGeral calamgeral = new UCalamGeral();
     UParamFix   paramfix   = new UParamFix();

     String strImprimePlanCont = "";
     String strCabecalho       = "";

     //strCabecalho       = "";
     //strImprimePlanCont = "";

     //--------------------------------------------------------
     conn = con;
     if(conn == null)
     try 
     {
       ativarConexaoFirebird();
     }  //Fim Try
     catch(Exception ex) 
     {
       ex.printStackTrace();
     }
     //--------------------------------------------------------


     strImprimePlanCont =
        "\r\n" //#13 + #10
      + paramfix.obterNomeDaEmpresa(conn)         
      + calamgeral.stringDeCaracteres(" ", 30) //StringOfChar(' ', 30) //String(30, ' ')
      + "PLANO DE CONTAS" + calamgeral.stringDeCaracteres(" ", 20)     //StringOfChar(' ', 20)
      + calamgeral.stringDeCaracteres(" ", 7) + "PAG. "
      + Integer.toString(intNumPag) + "\r\n\r\n"                       //#13 + #10 + #13 + #10
      + "REDUZ TIPO         CLASSIF  NOME  E GRAU"
      + "\r\n\r\n" ; //#13 + #10 + #13 + #10;

      strCabecalho = strImprimePlanCont;
      //'220 Erro ao Geral Cabe�alho'
      return strCabecalho;

   }

   //======================================================================


  public int processarImpressaoBalancete(
     Connection con,
     int intImprimirNulos,
     int intImprimirDataHoje, 
     int intMaxLinhas,
     int intFolhaInicial,
     int intTipoImpressora,
     String strLinhaDeFiltragem)   
  { 
    int intErro = 0;    

    int    intPaginaCorrente = 0 ;
    String strPaginaCorrente = "";
    int intLinhaInicial      = 0 ;
    String strMaxLinhas      = "";
    String  strDataInicial   = "";
    String  strDataFinal     = "";



    UParamFix paramfix     = new UParamFix();
    UCalamGeral calamgeral = new UCalamGeral();

    intPaginaCorrente = intFolhaInicial;
    String strLinhaDeFiltragemSQL = "";

    strDataInicial = obterDataInicial(conn, "/");
    strDataFinal   = obterDataFinal(conn, "/");

    //----------------------- Filtrar Tabela --------------
    strLinhaDeFiltragemSQL = strLinhaDeFiltragem.trim(); 
    intErro = processarLinha(
                                conn,
                                intImprimirNulos ,
                                intTipoImpressora, // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
                                intMaxLinhas,
                                intFolhaInicial, 
                                intImprimirDataHoje,
                                intLinhaInicial, 
                                strDataInicial ,
                                strDataFinal   , 
                                strLinhaDeFiltragemSQL);
    if (intErro > 0)
    {
      //ShowMessage(CalamGeral.TextoDeErro(intErro));

      return intErro;
    }

    return intErro;
  } //Fim processarImpressao

   //===================================================================================

   public int processarLinha(
                             Connection con        ,
                             int intValoresNules   ,
                             int intTipoImpressora , // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
                             int intMaxLinhas      ,
                             int intPaginaInicial  ,
                             int intImprimeDataHoje,
                             int intLinhaInicial   ,
                             String strDataInicial ,
                             String strDataFinal   , 
                             String strLinhaDeFiltragemSQL)
   {
      UPlanoContas planodecontas = new UPlanoContas();
      UCalamGeral  calamgeral    = new UCalamGeral();

      int    intGrauMaximo          = 0 ;
      int    intGrauAtual           = 0 ;
      int    intGrauSeginte         = 0 ;
      int    intGrauAnterior        = 0 ;
      int    intI                   = 0 ;
      int    intContagemDeLinhas    = 0 ;
      int    intContagemDeRegistros = 0 ;
      int    intErro                = 0 ;
      String ansLinha               = "";

      double curSaldoAnterior   = 0;
      double curSaldoAtual      = 0;

      String ansBarraVertical   = ""; //1
      String ansCodRed          = ""; //4      Format('%4u', [4444])
      String ansCodContabil     = ""; //20     Format('%-20s', ['abcde'])
      String ansNomeConta       = ""; //40     Format('%-40s', ['abcde'])
      String ansSaldoAnterior   = ""; //12/16  Format('%16.2n', [-8976517123.45])
      String ansDebito          = "";
      String ansCredito         = "";
      String ansSaldoAtual      = "";
      String ansFimDeLinha      = "";
      String ansUmEspaco        = "";

      int    intLenAnsLinha     = 0 ;
      String strEnchimento      = "";

      boolean bolPrimeiraPagina = true;
      int     intPaginaCorrente = 0 ;
      int     intLinhaAtual     = 0 ;

      FileOutputStream fout;
      int    intCaractereExportar = 0;
      int    intStatusLinha       = 0;
      String strMontarCabecalho   = "";

      intPaginaCorrente = intPaginaInicial;
 
      intLinhaAtual  = intLinhaInicial ;
                       

      //------------------------------------------------------------------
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
      //--------------------------------------------------------
      intGrauMaximo = apurarGrauMaximoDaTabela(conn); 

      //-------------------Criar arquivo texto vazio ---------------------
      if(intTipoImpressora == 1)
      {
        try
        {
          fout = new FileOutputStream("Balncete.txt", false);
        }
        catch(FileNotFoundException e)
        {
          //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
          intErro = 221;
          return(intErro);
        }
        try
        {
          fout.close();
        }
        catch(Exception e)
        {
          System.out.println("erro ao fechar arquivo PlanCont.txt");
        }
      }
      //---------------------- Abrir arquivo de saida ---------------------     
      try
      {
        fout = new FileOutputStream("Balncete.txt", true);
      }
      catch(FileNotFoundException e)
      {
        //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
        intErro = 221;
        return(intErro);
      }
      //--------------------------------------------------------------------

      String strCabecalho = "";
     
      NumberFormat nf    = NumberFormat.getInstance();

      NumberFormat nfCur = NumberFormat.getInstance();
      nfCur.setMinimumFractionDigits(2);

      Stack stack = new Stack();  
      int intGrau  = 0;
      intGrauAtual = 0;
      int intCodigoReduzido = 0;

      int    intCodRedPop       = 0;
      String strNomeDaContaPop  = "";
      String strCodContabilPoP  = "";
      int    intGrauPop         = 0;
      double dblSaldInicDebPop  = 0;
      double dblSaldInicCredPop = 0;
      double dblMovDebPop       = 0;
      double dblMovCredPop      = 0;
      double dblSaldFinDebPop   = 0;
      double dblSaldFinCredPop  = 0;

      String ansCodRedPop        =  "";
      String ansSaldoAnteriorPop =  "";
      String ansDebitoPop        =  "";
      String ansCreditoPop       =  "";
      String ansSaldoAtualPop    =  "";

      double curSaldoAnteriorPop = 0;
      double curSaldoAtualPop    = 0;

      int    intGrausAPopar     = 0; 
      int    intRestaPopar      = 0;

      try
      {
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(strLinhaDeFiltragemSQL);
        while (rs.next())
        {
          lngCodigoReduzido        = rs.getLong("CODIGOREDUZIDO");
          intCodigoReduzido        = rs.getInt("CODIGOREDUZIDO");
          strTipoDeConta           = rs.getString("TIPODECONTA");
          strCodigoDeClassificacao = rs.getString("CODIGODECLASSIFICACAO");
          strNomeDaConta           = rs.getString("NOMEDACONTA");
          dblSaldoIniciacao        = rs.getDouble("SALDOINICIACAO");
          //lngGrau                  = rs.getLong("GRAU");
          intGrau                  = rs.getInt("GRAU");
          strDataInic              = rs.getString("DATAINIC");
          strDataFin               = rs.getString("DATAFIN");
          dblSaldInicDeb           = rs.getDouble("SALDINICDEB");
          dblSaldInicCred          = rs.getDouble("SALDINICCRED");
          dblMovDeb                = rs.getDouble("MOVDEB");
          dblMovCred               = rs.getDouble("MOVCRED");
          dblSaldFinDeb            = rs.getDouble("SALDFINDEB");
          dblSaldFinCred           = rs.getDouble("SALDFINCRED");

          //-------------- gravar cabecalho --------------------------------------
          intLinhaAtual += 1;
          if(intLinhaAtual > intMaxLinhas || /*intPaginaCorrente == 1 ||*/  bolPrimeiraPagina == true)
          {
             strCabecalho = montarCabecalhoBalancete(
                            conn, 
                            intPaginaCorrente,
                            strDataInic,
                            strDataFin,
                            intImprimeDataHoje, 
                            intTipoImpressora);

            intLinhaAtual   = 6; //4;
            intPaginaCorrente += 1;
            bolPrimeiraPagina = false;
//utttu
//===============================================================================
            switch(intTipoImpressora) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
            {
              case 1: //1 - gera arquivo .txt

              try
              {
                for(int intK = 0; intK < strCabecalho.length(); intK++)
                {
                  intCaractereExportar = strCabecalho.charAt(intK); //, intK+1) ;
                  fout.write(intCaractereExportar);
                }
              }
              catch(IOException e)
              {
                 System.out.println("Erro de Arquivo de Saida");
              }
              break;
              //--------------------------------------
               
              case 2: // 2 - impressora matricial
                //--------------------------------------  
                System.out.println("Impressora Matricial - nao implementado");
                //"33. Ainda nao implementado"
                intErro = 33;
                return intErro;
                //break;
                //-------------------------------------- 

              case 3: // 3 - impressora grafica
                //--------------------------------------
                System.out.println("Impressora Grafica - nao implementado");  
                //"33. Ainda nao implementado"
                intErro = 33;
                return intErro;
                //break;
                //--------------------------------------
          } // fim switch // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica

//===========================================================================


          }
          //--------------------------------------------------------

        
          //------------------------------------------------------
          // Inverter sinal das contas de saldo credor
          curSaldoAnterior = dblSaldInicDeb - dblSaldInicCred; //PlanoContas.curSaldInicDeb - PlanoContas.curSaldInicCred;
          curSaldoAtual    = dblSaldFinDeb  - dblSaldFinCred;  //PlanoContas.curSaldFinDeb  - PlanoContas.curSaldFinCred;

          curSaldoAnterior = inverterSinalDeContasPares(strCodigoDeClassificacao.trim(), curSaldoAnterior);
          curSaldoAtual    = inverterSinalDeContasPares(strCodigoDeClassificacao.trim(), curSaldoAtual);
          //-------------------------------------------------------

          ansLinha = "";
          ansBarraVertical = "|";      //1
          ansCodRed        =  nf.format(lngCodigoReduzido); //Format('%4u',    [PlanoContas.intCodigoReduzido]);          //4      Format('%4u', [4444])
          ansCodContabil   =  strCodigoDeClassificacao;//Format('%-20s',  [PlanoContas.ansCodigoDeClassificacao]); //20     Format('%-20s', ['abcde'])
          ansNomeConta     =  strNomeDaConta; //Format('%-40s',  [PlanoContas.ansNomeDaConta]);           //40     Format('%-40s', ['abcde'])
          ansSaldoAnterior =  nfCur.format(curSaldoAnterior); //Format('%16.2n', [curSaldoAnterior]);   //PlanoContas.curSaldInicDeb - PlanoContas.curSaldInicCred ]);   //12/16  Format('%16.2n', [-8976517123.45])
          ansDebito        =  nfCur.format(dblMovDeb); //Format('%16.2n', [PlanoContas.curMovDeb ]);              //12/16  Format('%16.2n', [-8976517123.45])
          ansCredito       =  nfCur.format(dblMovCred);  //Format('%16.2n', [PlanoContas.curMovCred ]);
          ansSaldoAtual    =  nfCur.format(curSaldoAtual); //Format('%16.2n', [curSaldoAtual]);      //PlanoContas.curSaldFinDeb - PlanoContas.curSaldFinCred ]);
          ansFimDeLinha    =  "\r\n"; //#13#10';
          ansUmEspaco      = " ";

          if(ansSaldoAnterior.trim().equals("-0,00")) {ansSaldoAnterior = "0,00";}
          if(ansSaldoAtual.trim().equals("-0,00"))    {ansSaldoAtual    = "0,00";}

          //...........................................................
          //variavel, estofo, tamanho, A ou D
          ansCodRed        = calamgeral.estofarTexto(ansCodRed,"0",4,"A" );
          ansSaldoAnterior = calamgeral.estofarTexto(ansSaldoAnterior,"*",18, "A");
          ansDebito        = calamgeral.estofarTexto(ansDebito,"*",18, "A");
          ansCredito       = calamgeral.estofarTexto(ansCredito,"*",18, "A");
          ansSaldoAtual    = calamgeral.estofarTexto(ansSaldoAtual,"*",18, "A");
          //...........................................................
          intGrauAnterior  = intGrauAtual;
          intGrauAtual     = rs.getInt("GRAU"); //PlanoContas.intGrau;

          //---------------------- Montar Linha a Imprimir --------------------------- 
          if(intGrauAtual < intGrauMaximo)
          {
            if(intGrauAtual > intGrauAnterior) // push e imprimir
            {
               stack.push(new Acumulado(
                 intCodigoReduzido,
                 ansNomeConta     ,                 
                 ansCodContabil   ,
                 intGrau          ,
                 dblSaldInicDeb   ,
                 dblSaldInicCred  ,
                 dblMovDeb        ,
                 dblMovCred       ,
                 dblSaldFinDeb    , 
                 dblSaldFinCred )  
                 );
               //................................................
               ansLinha = ansCodRed + ansBarraVertical + ansCodContabil + ansUmEspaco + 
                  ansNomeConta; // + ansSaldoAnterior + ansUmEspaco + ansDebito + ansUmEspaco + 
                  //ansCredito + ansUmEspaco + ansSaldoAtual;

            }
            else  // pop n graus e imprimir; push novo valor e imprimir
            { 
               //0003|        ** TOTAL DE  CAIXA...................................      277.402,09    1.644.119,93    1.797.014,05      124.507,97 
               //........................................................

               intGrausAPopar = intGrauMaximo - intGrauAtual;

               while(stack.empty() == false && intGrausAPopar > 0)
               {
                  Acumulado output = (Acumulado)stack.pop();

                  intCodRedPop       = output.m_intCodRed      ;
                  strNomeDaContaPop  = output.m_strNomeDaConta ;
                  strCodContabilPoP  = output.m_strCodClassific;
                  intGrauPop         = output.m_intGrau        ;
                  dblSaldInicDebPop  = output.m_dblSaldInicDeb ;
                  dblSaldInicCredPop = output.m_dblSaldInicCred;
                  dblMovDebPop       = output.m_dblMovDeb      ;
                  dblMovCredPop      = output.m_dblMovCred     ;
                  dblSaldFinDebPop   = output.m_dblSaldFinDeb  ;
                  dblSaldFinCredPop  = output.m_dblSaldFinCred ;

                  //------------------------------------------------------
                  // Inverter sinal das contas de saldo credor
                  curSaldoAnteriorPop = dblSaldInicDebPop - dblSaldInicCredPop; 
                  curSaldoAtualPop    = dblSaldFinDebPop  - dblSaldFinCredPop; 

                  curSaldoAnteriorPop = inverterSinalDeContasPares(strCodContabilPoP.trim(), curSaldoAnteriorPop);
                  curSaldoAtualPop    = inverterSinalDeContasPares(strCodContabilPoP.trim(), curSaldoAtualPop);

//System.out.println(strCodContabilPoP + " Ant " + curSaldoAnteriorPop + " Depois " + curSaldoAnteriorPop);
//ottto
                  //-------------------------------------------------------
                  //===========================================================================
                  ansLinha = "";
                  ansCodRedPop        =  nf.format(intCodRedPop);
                  ansSaldoAnteriorPop =  nfCur.format(curSaldoAnteriorPop); //dblSaldInicDebPop - dblSaldInicCredPop);
                  ansDebitoPop        =  nfCur.format(dblMovDebPop); 
                  ansCreditoPop       =  nfCur.format(dblMovCredPop);
                  ansSaldoAtualPop    =  nfCur.format(curSaldoAtualPop); //dblSaldFinDebPop - dblSaldFinCredPop); 

                  if(ansSaldoAnteriorPop.trim().equals("-0,00")) {ansSaldoAnteriorPop = "0,00";}
                  if(ansSaldoAtualPop.trim().equals("-0,00"))    {ansSaldoAtualPop    = "0,00";}

                  //...........................................................
                  //variavel, estofo, tamanho, A ou D
                  ansCodRedPop        = calamgeral.estofarTexto(ansCodRedPop,"0",4,"A" );
                  ansSaldoAnteriorPop = calamgeral.estofarTexto(ansSaldoAnteriorPop,"*",18, "A");
                  ansDebitoPop        = calamgeral.estofarTexto(ansDebitoPop,"*",18, "A");
                  ansCreditoPop       = calamgeral.estofarTexto(ansCreditoPop,"*",18, "A");
                  ansSaldoAtualPop    = calamgeral.estofarTexto(ansSaldoAtualPop,"*",18, "A");
                  //=============================================================================

                  ansLinha = ansCodRedPop + ansBarraVertical + "        ** TOTAL DE  "  + 
                    strNomeDaContaPop +
                    ansSaldoAnteriorPop + ansUmEspaco + ansDebitoPop + ansUmEspaco + 
                    ansCreditoPop + ansUmEspaco + ansSaldoAtualPop;

//===============================================================================
                   switch(intTipoImpressora) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
                   {
                     case 1: //1 - gera arquivo .txt
                       //-------------- gravar linha --------------------------------------
                       try
                       {
                         for(int intK = 0; intK < ansLinha.length(); intK++)
                         {
                           intCaractereExportar = ansLinha.charAt(intK); //, intK+1) ;
                           fout.write(intCaractereExportar);
                         }
                         fout.write('\r'); //0x0D);
                         fout.write('\n'); //0x0A);
                       }
                       catch(IOException e)
                       {
                         System.out.println("Erro de Arquivo de Saida");
                       }
                       break;
                      //--------------------------------------
                    case 2: // 2 - impressora matricial
                      //--------------------------------------  
                      System.out.println("Impressora Matricial - nao implementado");
                      break;
                      //-------------------------------------- 
                    case 3: // 3 - impressora grafica
                      //--------------------------------------
                      System.out.println("Impressora Grafica - nao implementado");  
                      break;
                      //--------------------------------------
                  } // fim switch // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
 
//===========================================================================

                  intGrausAPopar = intGrausAPopar - 1; 
               }

               //........................................................
               stack.push(new Acumulado(
                 intCodigoReduzido,
                 ansNomeConta     ,
                 ansCodContabil   , 
                 intGrau          ,
                 dblSaldInicDeb   ,
                 dblSaldInicCred  ,
                 dblMovDeb        ,
                 dblMovCred       ,
                 dblSaldFinDeb    , 
                 dblSaldFinCred )  
                 );
               //........................................................
               ansLinha = ansCodRed + ansBarraVertical + ansCodContabil + ansUmEspaco + 
                  ansNomeConta; // + ansSaldoAnterior + ansUmEspaco + ansDebito + ansUmEspaco + 
                  //ansCredito + ansUmEspaco + ansSaldoAtual;
            }
          }
          else //imprimir
          {
            ansLinha = ansCodRed + ansBarraVertical + ansCodContabil + ansUmEspaco + ansNomeConta +
                  ansSaldoAnterior + ansUmEspaco + ansDebito + ansUmEspaco + ansCredito + ansUmEspaco + ansSaldoAtual; // +  #13#10; //ansFimDeLinha;

          }
          //-------------------------------------------------------------------------

//          System.out.println(ansLinha);

//================================================================================
          //-------------------------- Gravar ou Imprimir -----------------------------
          switch(intTipoImpressora) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
          {
            case 1: //1 - gera arquivo .txt
              //-------------- gravar linha --------------------------------------
              try
              {
                 for(int intK = 0; intK < ansLinha.length(); intK++)
                 {
                   intCaractereExportar = ansLinha.charAt(intK); //, intK+1) ;
                   fout.write(intCaractereExportar);
                 }
                 fout.write('\r'); //0x0D);
                 fout.write('\n'); //0x0A);
              }
              catch(IOException e)
              {
                 System.out.println("Erro de Arquivo de Saida");
              }
              break;
              //--------------------------------------

            case 2: // 2 - impressora matricial
              //--------------------------------------  
              System.out.println("Impressora Matricial - nao implementado"); 
              break;
              //-------------------------------------- 

            case 3: // 3 - impressora grafica
              //--------------------------------------
              System.out.println("Impressora Grafica - nao implementado");
              break;
              //--------------------------------------
          } // fim switch // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica

//================================================================================

        } //Fim while
       //............. ultima rodada - ajustar ao case.......................

               intGrausAPopar = intGrauMaximo - intGrauAtual;

               while(stack.empty() == false) // && intGrausAPopar > 0)
               {
                  Acumulado output = (Acumulado)stack.pop();

                  intCodRedPop       = output.m_intCodRed      ;
                  strNomeDaContaPop  = output.m_strNomeDaConta ;
                  strCodContabilPoP  = output.m_strCodClassific;
                  intGrauPop         = output.m_intGrau        ;
                  dblSaldInicDebPop  = output.m_dblSaldInicDeb ;
                  dblSaldInicCredPop = output.m_dblSaldInicCred;
                  dblMovDebPop       = output.m_dblMovDeb      ;
                  dblMovCredPop      = output.m_dblMovCred     ;
                  dblSaldFinDebPop   = output.m_dblSaldFinDeb  ;
                  dblSaldFinCredPop  = output.m_dblSaldFinCred ;

          //------------------------------------------------------
          // Inverter sinal das contas de saldo credor
          curSaldoAnteriorPop = dblSaldInicDebPop - dblSaldInicCredPop; 
          curSaldoAtualPop    = dblSaldFinDebPop  - dblSaldFinCredPop; 

          curSaldoAnteriorPop = inverterSinalDeContasPares(strCodContabilPoP.trim(), curSaldoAnteriorPop);
          curSaldoAtualPop    = inverterSinalDeContasPares(strCodContabilPoP.trim(), curSaldoAtualPop);
          //-------------------------------------------------------

          //===========================================================================
          ansLinha = "";
          ansCodRedPop        =  nf.format(intCodRedPop);
          ansSaldoAnteriorPop =  nfCur.format(curSaldoAnteriorPop); //dblSaldInicDebPop - dblSaldInicCredPop);
          ansDebitoPop        =  nfCur.format(dblMovDebPop); 
          ansCreditoPop       =  nfCur.format(dblMovCredPop);
          ansSaldoAtualPop    =  nfCur.format(curSaldoAtualPop); //dblSaldFinDebPop - dblSaldFinCredPop); 

          if(ansSaldoAnteriorPop.trim().equals("-0,00")) {ansSaldoAnteriorPop = "0,00";}
          if(ansSaldoAtualPop.trim().equals("-0,00"))    {ansSaldoAtualPop    = "0,00";}

          //...........................................................
          //variavel, estofo, tamanho, A ou D
          ansCodRedPop        = calamgeral.estofarTexto(ansCodRedPop,"0",4,"A" );
          ansSaldoAnteriorPop = calamgeral.estofarTexto(ansSaldoAnteriorPop,"*",18, "A");
          ansDebitoPop        = calamgeral.estofarTexto(ansDebitoPop,"*",18, "A");
          ansCreditoPop       = calamgeral.estofarTexto(ansCreditoPop,"*",18, "A");
          ansSaldoAtualPop    = calamgeral.estofarTexto(ansSaldoAtualPop,"*",18, "A");
          //=============================================================================

          ansLinha = ansCodRedPop + ansBarraVertical + "        ** TOTAL DE  "  + 
             strNomeDaContaPop +
             ansSaldoAnteriorPop + ansUmEspaco + ansDebitoPop + ansUmEspaco + 
             ansCreditoPop + ansUmEspaco + ansSaldoAtualPop;

          ansLinha = ansCodRedPop + ansBarraVertical + "        ** TOTAL DE  "  + 
             strNomeDaContaPop +
             ansSaldoAnteriorPop + ansUmEspaco + ansDebitoPop + ansUmEspaco + 
             ansCreditoPop + ansUmEspaco + ansSaldoAtualPop;

//======================================================================================
          //-------------------------- Gravar ou Imprimir -----------------------------
          switch(intTipoImpressora) // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica
          {
            case 1: //1 - gera arquivo .txt

                  //-------------- gravar linha --------------------------------------
                  try
                  {
                     for(int intK = 0; intK < ansLinha.length(); intK++)
                     {
                       intCaractereExportar = ansLinha.charAt(intK); //, intK+1) ;
                       fout.write(intCaractereExportar);
                     }
                     fout.write('\r'); //0x0D);
                     fout.write('\n'); //0x0A);
                  }
                  catch(IOException e)
                  {
                     System.out.println("Erro de Arquivo de Saida");
                  }
              break;
              //--------------------------------------

            case 2: // 2 - impressora matricial
              //--------------------------------------  
              System.out.println("Impressora Matricial - nao implementado");
              break;
              //-------------------------------------- 
              
            case 3: // 3 - impressora grafica
              //--------------------------------------
              System.out.println("Impressora Grafica - nao implementado");
              break;
              //--------------------------------------
          } // fim switch // 1 - gera arquivo .txt; 2 - matricial; 3 - grafica

//=======================================================================================

       }

       //........................................................



        System.out.println("select realizado\n");
      } //Fim try

      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
       e.printStackTrace();
      }



 
//---------------------------------------------
//tipo  //=============================================================
// 1    //0001|1................... ATIVO
        //0002|1.1................. CIRCULANTE                                              ................                ................
        //0003|1.1.1............... CAIXA                                   ................                ................
// 2    //0004|1.1.1.001........... NUMERARIOS EM CAIXA.....................       46.621,80       38.489,92       42.351,73       42.759,99

       //0152|1.3.2.02.003........ COMPUTADOR E PROGRAMAS..................        1.009,60            0,00            0,00        1.009,60
// 3   //0063|        ** TOTAL DE  OUTRAS IMOBILIZACOES....................        3.241,27            0,00            0,00        3.241,27
       //0060|        ** TOTAL DE  IMOBILIZADO.............................        7.667,62            0,00            0,00        7.667,62
       //0059|        ** TOTAL DE  PERMANENTE..............................        7.667,62            0,00            0,00        7.667,62
       //0001|        ** TOTAL DE  A T I V O...............................       12.432,79        2.631,40        4.079,31       10.984,88





    //---------------------------------------------------------------
     try
     {
      fout.close();
     }
     catch(Exception e)
     {
       System.out.println("erro ao fechar arquivo PlanCont.txt");
     }
     //--------------------------------------------------------------


     return intErro;

   } //Fim processarLinha

   //================================================================

  //--------------------- *** PROCESSAR MAXLINHAS *** -----------------
  //public int processarMaxLinhasBalancete(
  //                              Connection con,
  //                              int intMaxLinhas,
  //                              int intLinhaAtual,
  //                              int intPaginaCorrente,
  //                              String strDataInic, 
  //                              String strDataFin,
  //                              int intTipoImpressora,
  //                              int intImprimirDataHoje)
  //{
  //  int intLinhaAtualLocal = 0;
  //  int intProcessarMaxLinhas = 0;
  //  int intErro = 0;
  //
  //  intLinhaAtualLocal = intLinhaAtual + 1;
  //  if(intLinhaAtualLocal > intMaxLinhas)
  //  {
  //    intProcessarMaxLinhas = 1 + 5; 
  //    intErro = montarCabecalhoBalancete(
  //                    conn, 
  //                    intPaginaCorrente,
  //                    strDataInic,
  //                    strDataFin,
  //                    intImprimirDataHoje, 
  //                    intTipoImpressora);
  //    if(intErro < 0)
  //    { 
  //       intProcessarMaxLinhas = intErro;
  //       return intProcessarMaxLinhas;
  //    }
  //  }
  //  else
  //  {
  //     intProcessarMaxLinhas = intLinhaAtualLocal;
  //  }
  //  return intProcessarMaxLinhas;
  //
  //} //Fim processarMaxLinhas
  //===================================================================================

  public String montarCabecalhoBalancete(  //31-03-2005
       Connection con,
       int    intPaginaCorrente,
       String strDataInicio,
       String strDataFim,
       int    intImprimeDataHoje,
       int    intTipoImpressora
       )
  {
     String strNomeDaEmpresa    = "";
     String strBalancete        = "";
     String strDataInicial      = "";
     String strAte              = "";
     String strDataFinal        = "";
     String strPag              = "";
     String strNumeroDaPagina   = "";
     String strPulaLinha        = "";
     String strTitulosDeColunas = "";
     String strPaginaCorrente   = "";

     String strMontarCabecalho      = "";
     String strCabecalho1Branco     = "";
     String strCabecalho2Empresa    = ""; //Viacao Vera Cruz S.A.                              BALANCETE         PERIODO DE 29/02/2000 ATE 29/02/2000       PAG.  1
     String strCabecalho3BrancoData = "";
     String strCabecalho4Titulos    = ""; //                               NOME                              SALDO ANTERIOR       DEBITOS        CREDITOS      SALDO ATUAL
     String strCabecalho5Branco     = "";

     int intComprimento         = 0;
     int intI                   = 0;
     int intPaginaCorrenteLocal = 0;
     int intErro                = 0;
     int intMontarCabecalho     = 0;

     UParamFix   paramfix   = new UParamFix();
     UCalamGeral calamgeral = new UCalamGeral();

     FileOutputStream fout;

     //Viacao Vera Cruz S.A.                              BALANCETE         PERIODO DE 29/02/2000 ATE 29/02/2000       PAG.  1
     //
     //                               NOME                              SALDO ANTERIOR       DEBITOS        CREDITOS      SALDO ATUAL
     //------------------- nome da empresa -------------------------
     intMontarCabecalho = intPaginaCorrente;

     //ParamFix.PovoarCampos;

     //PlanoContas := TPlanoContas.Create;
     //PlanoContas.PovoarCampos;

     strNomeDaEmpresa = paramfix.obterNomeDaEmpresa(conn); //Trim(ParamFix.ansNomeEmpresa);
     strNomeDaEmpresa = strNomeDaEmpresa.trim();
     intComprimento   = strNomeDaEmpresa.trim().length();

     if(intComprimento > 40)
     {
        strNomeDaEmpresa = strNomeDaEmpresa.substring(0,40);  //copy(strNomeDaEmpresa,1,40);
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

     intPaginaCorrenteLocal = intPaginaCorrente + 1;
  //   intPaginaCorrente      = intPaginaCorrenteLocal;

     if(intPaginaCorrente > 99999)     //intComprimento > 5 then
     {
        //801:  TextoDeErro := '801 A pagina inicial tem mais do que 5 d�gitos';
        strMontarCabecalho = "-801"; //'Erro 801: A p�gina tem mais do que 5 d�gitos';
        return strMontarCabecalho;
     }
     else
     {
       //strPaginaCorrente = Format('%5u', [intPaginaCorrente + 1]);
       strPaginaCorrente = nf.format(intPaginaCorrente); // + 1);
       //............................     
       strPaginaCorrente = calamgeral.estofarTexto(strPaginaCorrente,
                              "0", //String strEstofo,
                              5,   //int    intTamanhoMaximo,
                              "A"  //String strLado A ou a = Antes; D ou d = Depois
                              );
       //............................

       intMontarCabecalho = intPaginaCorrente;
     }
     //--------------------------------
     //--------------------
     strBalancete   = "                         BALANCETE         PERIODO DE ";
     strDataInicial = obterDataInicial(conn, "/");  //PlanoContas.ansDataInic; 
     strAte         = " ATE ";
     strDataFinal   = obterDataFinal(conn, "/");  //PlanoContas.ansDataFin;   //strDataFim;
     strPag         = "    PAG." ;
     strPulaLinha   = "\r\n";   //#13#10;
     strTitulosDeColunas = "                                  NOME                              SALDO ANTERIOR       DEBITOS        CREDITOS      SALDO ATUAL";

     String strDataHoje = calamgeral.obterDAtaDeHoje("/");

     if(intImprimeDataHoje == 0)
     {
       strMontarCabecalho = strPulaLinha + strPulaLinha + strNomeDaEmpresa 
           + strBalancete + strDataInicial + strAte
           + strDataFinal + strPag + strPaginaCorrente + strPulaLinha + strPulaLinha
           + strTitulosDeColunas + strPulaLinha + strPulaLinha;

       strCabecalho1Branco     = " ";
       strCabecalho2Empresa    = strNomeDaEmpresa + strBalancete + strDataInicial 
                                 + strAte  + strDataFinal + strPag + strPaginaCorrente;
       strCabecalho3BrancoData = " ";
       strCabecalho4Titulos    = strTitulosDeColunas;
       strCabecalho5Branco     = " ";
     }
     else
     {
       strMontarCabecalho = strPulaLinha + strNomeDaEmpresa + strBalancete 
           + strDataInicial + strAte
           + strDataFinal + strPag + strPaginaCorrente + strPulaLinha
           + "      (Impresso em " + strDataHoje + ")" + strPulaLinha
           + strTitulosDeColunas + strPulaLinha + strPulaLinha;

       strCabecalho1Branco     = " ";
       strCabecalho2Empresa    = strNomeDaEmpresa + strBalancete 
                                    + strDataInicial + strAte  + strDataFinal 
                                    + strPag + strPaginaCorrente;
       strCabecalho3BrancoData = "      (Impresso em "  + strDataHoje + ")";
       strCabecalho4Titulos    = strTitulosDeColunas;
       strCabecalho5Branco     = " ";
     }

     //System.out.println(strMontarCabecalho);

     //---------------------- Abrir arquivo de saida ---------------------     
     //try
     //{
     //  //fout = new FileOutputStream("Balncete.txt");
     //  fout = new FileOutputStream("Balncete.txt", true);
     //}
     //catch(FileNotFoundException e)
     //{
     //  //"221 Erro ao abrir arquivo de saida PlanCont.txt"  
     //  intErro = 221;
     //  return(intErro);
     //}
     //--------------------------------------------------------------------
    //int intCaractereExportar = 0;

    //switch(intTipoImpressora) //case intTipoImpressora of
    //{
    //     case 1: //gravar arquivo texto
    //         //intTipoImpressora = 1
    //         // frmRelatBalanceteCLX.memImprimBalancete.Text = 
    //         //    frmRelatBalanceteCLX.memImprimBalancete.Text + strMontarCabecalho;
    //         //-------------- gravar cabecalho --------------------------------------
    //         try
    //         {
    //           for(int intK = 0; intK < strMontarCabecalho.length(); intK++)
    //           {
    //             intCaractereExportar = strMontarCabecalho.charAt(intK); //, intK+1) ;
    //             fout.write(intCaractereExportar);
    //           }
    //         }
    //         catch(IOException e)
    //         {
    //            System.out.println("Erro de Arquivo de Saida");
    //         }
    //         //--------------------------------------
    //         break;
    //
    //    case  2: //Imprimir em Impressora Matricial
    //          //inserir avan�ar p�gina
    //          //           Printer.NewPage;
//! //             intErro = self.ImprimirMatricial(strCabecalho1Branco,     Self, 1);
//! //             intErro = self.ImprimirMatricial(strCabecalho2Empresa,    Self, 0);
//! //             intErro = self.ImprimirMatricial(strCabecalho3BrancoData, Self, 0);
//! //             intErro = self.ImprimirMatricial(strCabecalho4Titulos,    Self, 0);
//! //             intErro = self.ImprimirMatricial(strCabecalho5Branco,     Self, 0); 
    //
    //          if(intErro > 0)
    //          {
    //             // '806 Problemas na impress�o matricial'
    //             intMontarCabecalho = intErro;
    //             return intMontarCabecalho;
    //          }
    //
    //        break;
    //    case 3: //Imprimir em Impressora Gr�fica
    //
    //        break;
    //  } //Fim  end case

     //MontarCabecalho := strMontarCabecalho;
    //---------------------------------------------------------------
     //try
     //{
     // fout.close();
     //}
     //catch(Exception e)
     //{
     //  System.out.println("erro ao fechar arquivo PlanCont.txt");
     //}
     //--------------------------------------------------------------


     return strMontarCabecalho;  //intMontarCabecalho;


  } //Fim montarCabecalhoBalancete


   //===================================================================================
   public static void main(String[] args)
   {
     String strMensagemDeErro = "";
     int intResultado      = 0;
     Connection conn = null;
     String strData = "";

     UPlanoContas planoDeContas = new UPlanoContas();
     UCalamGeral  calamgeral    = new UCalamGeral();

     conn = SelectApp.connect();
    //-----------------------------------------
    if(args.length > 0) //== 1)
    {
      System.out.println("\nAutor     : Otto Fuchshuber\nAplicativo: JavaCalamus\nClasse    : " + etiqueta);
      return;
    }
    //-----------------------------------------

    String strDataInicial = "01.09.2000";
    String strDataFinal   = "30.09.2000";
    String strCodigoContabil = "1";  //"1.1";  //"1.1.1";  //"1.1.1.001";

    try
    {
        System.out.println("contarLinhasTabelaPlanoDeContas " + planoDeContas.contarLinhasTabelaPlanoDeContas());
       //System.out.println("Grau " + intResultado); 
       //System.out.println("Data " + new java.util.Date() + "\n");    
       //planoDeContas.zerarTodosOsCampos(conn);
       //planoDeContas.apurarSaldoInicialDebito(conn, "2020-10-01", "2020-10-31.");  
       //planoDeContas.testeGroupBy(conn);

       //planoDeContas.zerarTodosOsCampos(conn);
       //planoDeContas.gravarDatasInicialeFinaldoPeriodo(conn, strDataInicial, strDataFinal); 
       //planoDeContas.apurarSaldoInicialDebito(conn, strDataInicial, strDataFinal);
       //planoDeContas.apurarMovimentoDebito(conn, strDataInicial, strDataFinal);
       //planoDeContas.apurarSaldoInicialCredito(conn, strDataInicial, strDataFinal);
       //planoDeContas.apurarMovimentoCredito(   conn, strDataInicial, strDataFinal);
       //planoDeContas.gerarPeriodoNovo( conn, strDataInicial, strDataFinal);
       //System.out.println("Grau m�ximo: " + planoDeContas.apurarGrauMaximoDaTabela(conn));
       //System.out.println("Filho: " + strCodigoContabil + " Pai: " + planoDeContas.determinarCodContabilPai(strCodigoContabil) );
       //System.out.println("Movimento Debito : " + planoDeContas.testarSomas(conn, 2, false) ); //SaldoOuMovimento: 1 inicial, 2 movdeb, 3 movcred, 4 final    
       //System.out.println("Movimento Credito: " + planoDeContas.testarSomas(conn, 3, false) ); //SaldoOuMovimento: 1 inicial, 2 movdeb, 3 movcred, 4 final    
    
       //System.out.println(planoDeContas.apurarSaldoFinalTotalContasAnaliticas(conn, "saldfindeb"));
       //System.out.println(planoDeContas.apurarSaldoFinalTotalContasAnaliticas(conn, "saldfincred"));

       //System.out.println(planoDeContas.apurarSaldoFinalTotalContasAnaliticas(conn, "saldfindeb", "12") ); 
       //System.out.println(planoDeContas.apurarSaldoFinalTotalContasAnaliticas(conn, "saldfincred", "12") );

       //String strSQLConsulta = "Select CODIGOREDUZIDO, CODIGODECLASSIFICACAO from planodecontas  where TIPODECONTA = 'A' and CODIGOREDUZIDO = 804 "; //4"; //
       //String strSQLConsulta = "Select count(CODIGOREDUZIDO) from planodecontas  where TIPODECONTA = 'A' and CODIGOREDUZIDO = 4"; //804 "; //
       //System.out.println(planoDeContas.contarLinhasTabelaPlanoDeContas(conn, strSQLConsulta) ); 

       //System.out.println(planoDeContas.zerarTodosCamposDeValorDoPlanoDeContas(conn));
       //System.out.println(planoDeContas.zerarTodosOsCampos(conn));

       //planoDeContas.gerarCorpoDoRelatorio(
       //  conn,
       //  "Select * from planodecontas  where (tipodeconta = 'R' or tipodeconta = 'A' or tipodeconta = 'T')  order by codigodeclassificacao " ,
       //  "60");
       //System.out.println(planoDeContas.cabecalho(conn, 60) );

       //planoDeContas.montarCabecalhoBalancete(
       //   conn        , //Connection con,
       //   1           , //int    intPaginaCorrente,
       //   "01/08/2000", //String strDataInicio,
       //   "31/08/2000", //String strDataFim,
       //   1           , //int    intImprimeDataHoje,
       //   1             //int    intTipoImpressora
       //);

       //intResultado = planoDeContas.processarMaxLinhasBalancete(
       //                         conn               , //Connection con,
       //                         60, //intMaxLinhas       , //int intMaxLinhas,
       //                         60, //intLinhaAtual      , //int intLinhaAtual,
       //                         1, //intPaginaCorrente  , //int intPaginaCorrente,
       //                         "01/09/2000", //strDataInicial     , //String strDataInic,
       //                         "30/09/2000", // strDataFinal       , //String strDataFin,
       //                         1, //intTipoImpressora  , //int intTipoImpressora,
       //                         1 //intImprimeDataHoje   //int intImprimirDataHoje
       //                         );     
       // System.out.println("intResultado = " + intResultado);

       //System.out.println(planoDeContas.inverterSinalDeContasPares("2.1.1.001", -550.00));

       //planoDeContas.processarLinha(
       //                      conn        ,
       //                      0,  //int intValoresNules   ,
       //                      1,  //int intTipoImpressora ,
       //                      60, //int intMaxLinhas      ,
       //                      1,  //int intPaginaInicial  ,
       //                      1,  //int intImprimeDataHoje,
       //                      60, //1,  //int intLinhaInicial   ,
       //                      "01/09/2000",
       //                      "30/09/2000",
       //                      "select * from planodecontas order by codigodeclassificacao" );

    //    intResultado = planoDeContas.importarPlanoDeContas(conn);

    }
    catch(Exception ex)
    {
      ex.printStackTrace();
    }


   }  //Fim main
   //=========================================================
   //               (*** INVERTER SINAL DE CONTAS PARES ***)
   public double inverterSinalDeContasPares(
      String strCodigoContabil,
      double curValorOriginal)
   {
     String strPrimeiroDigito       = "";
     double curValorComSinalTrocado = 0 ;

     curValorComSinalTrocado = curValorOriginal;
     strPrimeiroDigito = strCodigoContabil.trim().substring(0,1); //   ),1,1);
 
     if(strPrimeiroDigito.equals("2") || // contas passivas ou que normalmente tem saldo credor
        strPrimeiroDigito.equals("4") ||
        strPrimeiroDigito.equals("6") ||
        strPrimeiroDigito.equals("8") )
     {
        curValorComSinalTrocado    = curValorComSinalTrocado * -1;
        //InverterSinalDeContasPares = curValorComSinalTrocado;
     }
     else
     {  // contas ativas ou que normalmente tem saldo devedor
        if( strPrimeiroDigito.equals("1") ||
            strPrimeiroDigito.equals("3") ||
            strPrimeiroDigito.equals("5") ||
            strPrimeiroDigito.equals("7") ||
            strPrimeiroDigito.equals("9") )
        {
           curValorComSinalTrocado    = curValorComSinalTrocado;
           //InverterSinalDeContasPares = curValorComSinalTrocado;
        }
        else
        {
          // raise error
        }
     }
     return curValorComSinalTrocado;

   } //Fim inverterSinalDeContasPares



   //=========================================================
   public int testarGerarPeriodo(Connection con) 
   //function TPlanoContas.TestarGerarPeriodo: Integer;
   {
     int intErro = 0;

     long lngContagem = 0;

     //--------------------------------------------------------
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
     //--------------------------------------------------------
     //--------------------- Ver se Tabela Plano de Contas Vazio --------
     try
     {
       Statement stm = conn.createStatement(); //ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//);
       strConsultaSQL = "select count(*) from planodecontas where saldoiniciacao > 0";  
       ResultSet rs = stm.executeQuery(strConsultaSQL); 
       rs.next();
       if(rs.getLong(1) < 1)
       {
       }
       else
       {
         //"215 � preciso gerar novamente o per�odo, pois houve modifica��es desde a �ltima vez em que o per�odo foi gerado"
         intErro = 215; 
       }
     }
     catch(SQLException e) //fim (1)
     {
       System.out.println("(2K) SQL Exception... Erro dos Bravos");
       e.printStackTrace();
     }
     return(intErro);

  }

  //===========================================================
  public void ativarConexaoFirebird() //Connection con)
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
//            conn = fireBird.abrirBD();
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


 
   // ------------------------ Gerar Periodo Novo ------------------------------
   public int gerarPeriodoNovo(Connection con, String strDataInicial, String strDataFinal)
   {
      int intErro = 0;
      conn = con;
      reAtivarConexao(conn);
      zerarTodosOsCampos(conn);
      gravarDatasInicialeFinaldoPeriodo(conn, strDataInicial, strDataFinal); 
      apurarSaldoInicialDebito( conn, strDataInicial, strDataFinal);
      apurarMovimentoDebito(    conn, strDataInicial, strDataFinal);
      apurarSaldoInicialCredito(conn, strDataInicial, strDataFinal);
      apurarMovimentoCredito(   conn, strDataInicial, strDataFinal);

//em PlanoDeContasTableData:
//   public int apurarSaldos(Connection con)  throws SQLException, ClassNotFoundException


      return intErro;
   }
   //--------------------------- apurarCodigoMaximoDaTabela -----------------
   public  int apurarCodigoMaximoDaTabela(Connection con)
   {
     int intErro = -1;
     //====================================================      
     String strDataInicial = "";
     Connection conn = con;
     strConsultaSQL = "Select max(CODIGOREDUZIDO) as maxCodRed  From PlanoDeContas ";
     conn = con;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       if(conn == null)
       {
        //...............................................................
        try 
        {
            System.out.println("apurarCodigoMaximoDaTabela - conn = null");
           //ConectarFirebird fireBird  = new ConectarFirebird();
           //conn = fireBird.abrirBD();
           if(conn == null)
           {
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
           }
           else
           {
             System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
           }
           new UPlanoContas();      //conn);  20220503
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
      //......................................................
      Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
      ResultSet rs = stm.executeQuery(strConsultaSQL);
      while (rs.next())
      {
        intErro  = rs.getInt("maxCodRed"); 
        //--------------------------------------
      } //Fim while

     }  //Fim Try?
     catch(SQLException e)
     {
       System.out.println("(2L) SQL Exception... Erro dos Bravos");
       e.printStackTrace();
     }
     //---------------------------------------------------------------


     //====================================================
      return intErro;
   }  //Fim gerarPeriodoNovo(Connection con, String strDataInicial, String strDataFinal)
   //============================================================
    	//-------------------- apurarCodigoMaximoDaTabela() -----------------
	public  int apurarCodigoMaximoDaTabela()
	{
		int intErro = -1;
		//====================================================      
		String strDataInicial = "";
		//Connection conn = con;
		strConsultaSQL = "Select max(CODIGOREDUZIDO) as maxCodRed  From PlanoDeContas ";
		//--------------------------------------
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
			Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);//);
			ResultSet rs = stm.executeQuery(strConsultaSQL);
			//rs.next()
			intErro  = rs.getInt("maxCodRed"); 

		}  //Fim Try
		catch(SQLException e)
		{
			System.out.println("(2L) SQL Exception... Erro dos Bravos");
			e.printStackTrace();
		}
		//---------------------------------------------------------------
		finally {
			if (conn != null) {
				try {
					conn.close(); // <-- This is important
				} catch (SQLException e) {
					// handle exception 
				}
			}
		}

		//====================================================
		return intErro;
	}  //Fim apurarCodigoMaximoDaTabela()

   //--------------------------- apurarGrauMaximoDaTabela --------------------

   public  int apurarGrauMaximoDaTabela(Connection con)
   {
     int intErro = -1;
     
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
     //====================================================      
     String strDataInicial = "";
     //Connection conn = con;    
     con = null;
     strConsultaSQL = "Select max(grau) as maxGrau  From PlanoDeContas ";
     //conn = con;
     //------------------------ Acessando o Firebird ------------------------
     try
     {
       //...............................................
       //if(conn == null)
       //{
       // //...............................................................
       // try 
       // {
       //     System.out.println("apurarGrauMaximoDaTabela - conn = null");
       //    //ConectarFirebird fireBird  = new ConectarFirebird();
       //    //conn = fireBird.abrirBD();
       //    if(conn == null)
       //    {
       //      System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec igual null");
       //    }
       //    else
       //    {
       //      System.out.println("1. PlanoDeContasTableData retrieveDataPCLTD conec NOT igual null");
       //    }
       //    new UPlanoContas();      //conn);  20220503
       // }
       // catch(Exception ex) 
       // {
       //   ex.printStackTrace();
       // }
      //} 
      //else
      //{
        //System.out.println("conn diferente de null");
      //}  //fim if..else
      //...................................................... //.TYPE_SCROLL_INSENSITIVE
      Statement stm = conn.createStatement(ResultSet.TYPE_FORWARD_ONLY , ResultSet.CONCUR_READ_ONLY);//);
      ResultSet rs = stm.executeQuery(strConsultaSQL);
      while (rs.next())
      {
        intErro  = rs.getInt("maxGrau"); 
        //--------------------------------------
      } //Fim while

     }  //Fim Try?
     catch(SQLException e)
     {
       System.out.println("(2M) SQL Exception... Erro dos Bravos");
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


     //====================================================
      return intErro;
   }  //Fim apurarGrauMaximoDaTabela

   //--------------------------- zerarTodosOsCampos ----------------------------
   public int zerarTodosOsCampos(Connection con)
   {
     int intErro = 0;
     //====================================================      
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
             System.out.println("1. zerarTodosOsCampos (:-( Conexao conn igual null");
	}
	else
	{
             System.out.println("2.zerarTodosOsCampos  (:-)= Conrexao conn NOT null");
	}
		//----------------------------------------------------
     String strUpdateSQL    = "";
     String strDataHoje     = "";
     String strDataUS       = "";
     String strDataAuxiliar = "";

     Date dNow = new Date();
     SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");// ("dd-MM-yyyy") ("dd.MM.yyyy")
     String strFormatado = "";
     strFormatado = formatter.format(dNow);

     strDataHoje     = strFormatado; //"01.02.2004"; 
     strDataAuxiliar = "";
     strDataAuxiliar = strFormatado; //"01.02.2004"; 
     //strDataUS       = strDataAuxiliar;  //01-01-2020 
     	 strDataUS = strDataAuxiliar.substring(6,10) + "-" + 
         strDataAuxiliar.substring(3,5) + "-" +
	 strDataAuxiliar.substring(0,2);

     //===========================================================================
     strUpdateSQL = "update PlanoDeContas set "; 
     strUpdateSQL = strUpdateSQL + "   datainic = '" +  strDataUS + "' ";
     strUpdateSQL = strUpdateSQL + " , datafin  = '" +  strDataUS + "' ";
     strUpdateSQL = strUpdateSQL + " , SaldInicDeb = 0 ";
     strUpdateSQL = strUpdateSQL + " , SaldInicCred = 0 ";
     strUpdateSQL = strUpdateSQL + " , MovDeb = 0 ";
     strUpdateSQL = strUpdateSQL + " , MovCred = 0 ";
     strUpdateSQL = strUpdateSQL + " , SaldFinDeb = 0 ";
     strUpdateSQL = strUpdateSQL + " , SaldFinCred = 0 ";
     //===========================================================================
     //DataModule1Basico.SQLConnection1.ExecuteDirect(strUpdateSQL);
System.out.println("zerarTodosOsCampos " + strUpdateSQL);
     //===================== Acessando o Firebird ==============================
     //conn = con;
     //reAtivarConexao(conn);

     try
     {
       //......................................................
       Statement stm = conn.createStatement();
       int intUpdateCount = stm.executeUpdate(strUpdateSQL); //strConsultaSQL);
       System.out.println("zerarTodosOsCampos >>>>>>>>>>> Executou UPDATE PLANODECONTAS >>>>>>>>>>> intUpdateCount " + intUpdateCount);
       //.............................................

     }  //Fim Try
     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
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
     //===========================================================================
     //System.out.println(strUpdateSQL);

     //====================================================
      return intErro;
   }  //Fim zerarTodosOsCampos
   //------------------ zerarCampoSaldoIniciacaoDoPlanoDeContas ----------------
   public int  zerarCampoSaldoIniciacaoDoPlanoDeContas(Connection con)
   {
     int intErro = 0;

     String strUpdateSQL    = "";

     strUpdateSQL = "update PlanoDeContas set " + 
     "  saldoiniciacao = 0";
     //===========================================================================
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
     //===================== Acessando o Firebird ==============================
     //conn = con;
     con = null;
     //reAtivarConexao(conn);
     try
     {
       //......................................................
       Statement stm = conn.createStatement();
       int intUpdateCount = stm.executeUpdate(strUpdateSQL);
       //System.out.println(" >>>>>>>>>>> Executou UPDATE PLANODECONTAS >>>>>>>>>>>");
       //.............................................

     } 
     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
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
     //====================================================
     return intErro;
   }

   //--------------------------- Teste group by ---------------------------
   public int testeGroupBy(Connection con)
   {
      int    intErro = 0;
      conn = con;
      reAtivarConexao(conn);

      String strDEBITOLONGO        = "";
      String strSALDOINICIALDEBITO = "";
      String strUpdateSQL = "";

      strConsultaSQL = "select debitolongo, sum(valordebito) as saldoinicialdebito from lancamentos ";
      strConsultaSQL = strConsultaSQL + " where datalancam < '01.08.2000'";  //strDataInicialUS.trim() + "' ";
      strConsultaSQL = strConsultaSQL + " and debitolongo <> '*' group by debitolongo ";

      try
      {
        String linha = "\nDEBITOlONGO"   + "  " + "SALDOINICIALDEBITO\n"; 
        System.out.println(linha);
 
        Statement stmLanc = conn.createStatement();
        ResultSet rsLanc = stmLanc.executeQuery(strConsultaSQL);  //teste);
        while (rsLanc.next())
        {
          //lngCodigoReduzido        = rsLanc.getLong("CODIGOREDUZIDO");
          //strTipoDeConta           = rsLanc.getString("TIPODECONTA");
          //strCodigoDeClassificacao = rsLanc.getString("CODIGODECLASSIFICACAO");
          //strNomeDaConta           = rsLanc.getString("NOMEDACONTA");
          //dblSaldoIniciacao        = rsLanc.getDouble("SALDOINICIACAO");
          //lngGrau                  = rsLanc.getLong("GRAU");
          //strDataInic              = rsLanc.getString("DATAINIC");
          //strDataFin               = rsLanc.getString("DATAFIN");
          //dblSaldInicDeb           = rsLanc.getDouble("SALDINICDEB");
          //dblSaldInicCred          = rsLanc.getDouble("SALDINICCRED");
          //dblMovDeb                = rsLanc.getDouble("MOVDEB");
          //dblMovCred               = rsLanc.getDouble("MOVCRED");
          //dblSaldFinDeb            = rsLanc.getDouble("SALDFINDEB");
          //dblSaldFinCred           = rsLanc.getDouble("SALDFINCRED");

          strDEBITOLONGO        = rsLanc.getString("DEBITOLONGO").trim();
          strSALDOINICIALDEBITO = rsLanc.getString("SALDOINICIALDEBITO").trim();


          //===========================================================================
          strUpdateSQL = "update PlanoDeContas set "; 
          //strUpdateSQL = strUpdateSQL + "   datainic = '" +  strDataUS + "' ";
          //strUpdateSQL = strUpdateSQL + " , datafin  = '" +  strDataUS + "' ";
          strUpdateSQL = strUpdateSQL + "  SaldInicDeb = " + strSALDOINICIALDEBITO;
          //strUpdateSQL = strUpdateSQL + " , SaldInicCred = 0 ";
          //strUpdateSQL = strUpdateSQL + " , MovDeb = 0";
          //strUpdateSQL = strUpdateSQL + " , MovCred = 0";
          //strUpdateSQL = strUpdateSQL + " , SaldFinDeb = 0";
          //strUpdateSQL = strUpdateSQL + " , SaldFinCred = 0";
          strUpdateSQL = strUpdateSQL + " where CODIGODECLASSIFICACAO = '" + strDEBITOLONGO + "'"; 
          //===========================================================================

          try
          {
            //......................................................
            Statement stmPC = conn.createStatement();
            int intUpdateCount = stmPC.executeUpdate(strUpdateSQL); //strConsultaSQL);
            //System.out.println(" >>>>>>>>>>> Executou UPDATE PLANODECONTAS >>>>>>>>>>>");
            //.............................................

          }  //Fim Try
          catch(SQLException ex) //Exception ex)  //
          {
            System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
            ex.printStackTrace();
          }
          //===========================================================================


          //String 
          linha =  strDEBITOLONGO.trim() + "    " + //rs.getString("DEBITOLONGO").trim() + "  " +
                   strSALDOINICIALDEBITO.trim();    //rs.getString("SALDOINICIALDEBITO").trim();

                         //rs.getString("CODIGOREDUZIDO")        + "  " +
                         //rs.getString("TIPODECONTA")           + "  " +
                         //rs.getString("CODIGODECLASSIFICACAO") + "  " +
                         //rs.getString("NOMEDACONTA")           + "  " +
                         //rs.getString("SALDOINICIACAO")        + "  " +
                         //rs.getString("GRAU")                  + "  " +
                         //rs.getString("DATAINIC")              + "  " +
                         //rs.getString("DATAFIN")               + "  " +
                         //rs.getString("SALDINICDEB")           + "  " +
                         //rs.getString("SALDINICCRED")          + "  " +
                         //rs.getString("MOVDEB")                + "  " +
                         //rs.getString("MOVCRED")               + "  " +
                         //rs.getString("SALDFINDEB")            + "  " +
                         //rs.getString("SALDFINCRED");

          System.out.println(linha);
        }
        System.out.println("select realizado\n");
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
        e.printStackTrace();
      }

      return intErro;
   }

   
   //----------------------- saldo Inicial Debito --------------------------------------------
   public  int apurarSaldoInicialDebito(Connection con, String strDataInicial, String strDataFinal)
   {
      int    intErro = 0;
      //conn = con;
      //reAtivarConexao(conn);

      String strDEBITOLONGO        = "";
      String strSALDOINICIALDEBITO = "";
      String strUpdateSQL = "";
      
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
      
      String strDataUSInic = strDataInicial.substring(6,10) + "-" +
		strDataInicial.substring(3,5) + "-" +
		strDataInicial.substring(0,2);
     strDataInicial = strDataUSInic;
      String strDataUSFin = strDataFinal.substring(6,10) + "-" +
		strDataFinal.substring(3,5) + "-" +
		strDataFinal.substring(0,2);
      strDataFinal = strDataUSFin;
      
      //System.out.println("strDataInicial " + strDataInicial + " strDataFinal " + strDataFinal + "<!!!!!!!!!!!!!!!!!!!!!!!!!!");

      strConsultaSQL = "select debitolongo, sum(valordebito) as saldoinicialdebito from lancamentos ";
      strConsultaSQL = strConsultaSQL + " where datalancam < '" + strDataInicial.trim() + "'";  //strDataInicialUS.trim() + "' ";
      strConsultaSQL = strConsultaSQL + " and debitolongo <> '*' group by debitolongo ";
        //System.out.println("UPlano/contads apurarSaldoInicialDebito " + strConsultaSQL + "<!!!!!!!!!!!!!!!!!!!!!!!!<");
      try
      {
        String linha = "\nDEBITOlONGO"   + "  " + "SALDOINICIALDEBITO\n"; 
        System.out.println(linha);
 //System.out.println("Parada 1");
        Statement stmLanc = conn.createStatement();
        ResultSet rsLanc = stmLanc.executeQuery(strConsultaSQL);  //teste);
 //System.out.println("Parada 2");       
        while (rsLanc.next())
        {
          //lngCodigoReduzido        = rsLanc.getLong("CODIGOREDUZIDO");
          //strTipoDeConta           = rsLanc.getString("TIPODECONTA");
          //strCodigoDeClassificacao = rsLanc.getString("CODIGODECLASSIFICACAO");
          //strNomeDaConta           = rsLanc.getString("NOMEDACONTA");
          //dblSaldoIniciacao        = rsLanc.getDouble("SALDOINICIACAO");
          //lngGrau                  = rsLanc.getLong("GRAU");
          //strDataInic              = rsLanc.getString("DATAINIC");
          //strDataFin               = rsLanc.getString("DATAFIN");
          //dblSaldInicDeb           = rsLanc.getDouble("SALDINICDEB");
          //dblSaldInicCred          = rsLanc.getDouble("SALDINICCRED");
          //dblMovDeb                = rsLanc.getDouble("MOVDEB");
          //dblMovCred               = rsLanc.getDouble("MOVCRED");
          //dblSaldFinDeb            = rsLanc.getDouble("SALDFINDEB");
          //dblSaldFinCred           = rsLanc.getDouble("SALDFINCRED");

          strDEBITOLONGO        = rsLanc.getString("DEBITOLONGO").trim();
          strSALDOINICIALDEBITO = rsLanc.getString("SALDOINICIALDEBITO").trim();

//System.out.println("Parada 3");
          //===========================================================================
          strUpdateSQL = "update PlanoDeContas set "; 
          strUpdateSQL = strUpdateSQL + "   datainic = '" + strDataInicial + "' "; //strDataUS + "' ";
          strUpdateSQL = strUpdateSQL + " , datafin  = '" + strDataFinal   + "' "; //strDataUS + "' ";
          strUpdateSQL = strUpdateSQL + " , SaldInicDeb = " + strSALDOINICIALDEBITO;
          strUpdateSQL = strUpdateSQL + " , SaldInicCred = 0 ";
          strUpdateSQL = strUpdateSQL + " , MovDeb = 0";
          strUpdateSQL = strUpdateSQL + " , MovCred = 0";
          strUpdateSQL = strUpdateSQL + " , SaldFinDeb = 0";
          strUpdateSQL = strUpdateSQL + " , SaldFinCred = 0";
          strUpdateSQL = strUpdateSQL + " where CODIGODECLASSIFICACAO = '" + strDEBITOLONGO + "'"; 
          //===========================================================================
//System.out.println(strUpdateSQL);
          try
          {
            //......................................................
            Statement stmPC = conn.createStatement();
            int intUpdateCount = stmPC.executeUpdate(strUpdateSQL); //strConsultaSQL);
            //System.out.println(" >>>>>>>>>>> Executou UPDATE PLANODECONTAS >>>>>>>>>>>");
            //.............................................

          }  //Fim Try
          catch(SQLException ex) //Exception ex)  //
          {
            System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
            ex.printStackTrace();
          }
          
          //===========================================================================


          //String 
          linha =  strDEBITOLONGO.trim() + "    " + //rs.getString("DEBITOLONGO").trim() + "  " +
                   strSALDOINICIALDEBITO.trim();    //rs.getString("SALDOINICIALDEBITO").trim();

                         //rs.getString("CODIGOREDUZIDO")        + "  " +
                         //rs.getString("TIPODECONTA")           + "  " +
                         //rs.getString("CODIGODECLASSIFICACAO") + "  " +
                         //rs.getString("NOMEDACONTA")           + "  " +
                         //rs.getString("SALDOINICIACAO")        + "  " +
                         //rs.getString("GRAU")                  + "  " +
                         //rs.getString("DATAINIC")              + "  " +
                         //rs.getString("DATAFIN")               + "  " +
                         //rs.getString("SALDINICDEB")           + "  " +
                         //rs.getString("SALDINICCRED")          + "  " +
                         //rs.getString("MOVDEB")                + "  " +
                         //rs.getString("MOVCRED")               + "  " +
                         //rs.getString("SALDFINDEB")            + "  " +
                         //rs.getString("SALDFINCRED");

//          System.out.println(linha);
        }
        System.out.println("select realizado\n");
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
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
      return intErro;
   } //Fim apurarSaldoInicialDebito

   //-------------------------- movimentoDebito ------------
   public  int apurarMovimentoDebito(Connection con, String strDataInicial, String strDataFinal)
   {
      int    intErro = 0;
      //conn = con;
      //reAtivarConexao(conn);

      String strDEBITOLONGO     = "";
      String strMOVIMENTODEBITO = "";
      String strUpdateSQL       = "";
      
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
      	//---------------------------------------------------      
	String strDataUSInic = strDataInicial.substring(6,10) + "-" +
		strDataInicial.substring(3,5) + "-" +
		strDataInicial.substring(0,2);
	strDataInicial = strDataUSInic;
	String strDataUSFin = strDataFinal.substring(6,10) + "-" +
		strDataFinal.substring(3,5) + "-" +
		strDataFinal.substring(0,2);
	strDataFinal = strDataUSFin;
	//---------------------------------------------------


      strConsultaSQL = "select debitolongo, sum(valordebito) as saldoinicialdebito from lancamentos ";
      strConsultaSQL = strConsultaSQL + " where datalancam >= '" + strDataInicial.trim() + "'";  //strDataInicialUS.trim() + "' ";
      strConsultaSQL = strConsultaSQL + " and datalancam <= '" + strDataFinal.trim() + "'";
      strConsultaSQL = strConsultaSQL + " and debitolongo <> '*' group by debitolongo ";
      
      //System.out.println("apurarMovimentoDebito strConsultaSQL " + strConsultaSQL);
      
      try
      {
        String linha = "\nDEBITOlONGO"   + "  " + "SALDOINICIALDEBITO\n"; 
        System.out.println(linha);
 
        Statement stmLanc = conn.createStatement();
        ResultSet rsLanc = stmLanc.executeQuery(strConsultaSQL);  //teste);
        while (rsLanc.next())
        {
          //lngCodigoReduzido        = rsLanc.getLong("CODIGOREDUZIDO");
          //strTipoDeConta           = rsLanc.getString("TIPODECONTA");
          //strCodigoDeClassificacao = rsLanc.getString("CODIGODECLASSIFICACAO");
          //strNomeDaConta           = rsLanc.getString("NOMEDACONTA");
          //dblSaldoIniciacao        = rsLanc.getDouble("SALDOINICIACAO");
          //lngGrau                  = rsLanc.getLong("GRAU");
          //strDataInic              = rsLanc.getString("DATAINIC");
          //strDataFin               = rsLanc.getString("DATAFIN");
          //dblSaldInicDeb           = rsLanc.getDouble("SALDINICDEB");
          //dblSaldInicCred          = rsLanc.getDouble("SALDINICCRED");
          //dblMovDeb                = rsLanc.getDouble("MOVDEB");
          //dblMovCred               = rsLanc.getDouble("MOVCRED");
          //dblSaldFinDeb            = rsLanc.getDouble("SALDFINDEB");
          //dblSaldFinCred           = rsLanc.getDouble("SALDFINCRED");

          strDEBITOLONGO     = rsLanc.getString("DEBITOLONGO").trim();
          strMOVIMENTODEBITO = rsLanc.getString("SALDOINICIALDEBITO").trim();


          //===========================================================================
          strUpdateSQL = "update PlanoDeContas set "; 
          //strUpdateSQL = strUpdateSQL + "   datainic = '" +  strDataUS + "' ";
          //strUpdateSQL = strUpdateSQL + " , datafin  = '" +  strDataUS + "' ";
          //strUpdateSQL = strUpdateSQL + "  SaldInicDeb = " + strSALDOINICIALDEBITO;
          //strUpdateSQL = strUpdateSQL + " , SaldInicCred = 0 ";
          strUpdateSQL = strUpdateSQL + "  MovDeb = " + strMOVIMENTODEBITO;
          //strUpdateSQL = strUpdateSQL + " , MovCred = 0";
          //strUpdateSQL = strUpdateSQL + " , SaldFinDeb = 0";
          //strUpdateSQL = strUpdateSQL + " , SaldFinCred = 0";
          strUpdateSQL = strUpdateSQL + " where CODIGODECLASSIFICACAO = '" + strDEBITOLONGO + "'"; 
          //===========================================================================

          try
          {
            //......................................................
            Statement stmPC = conn.createStatement();
            int intUpdateCount = stmPC.executeUpdate(strUpdateSQL); //strConsultaSQL);
            //System.out.println(" >>>>>>>>>>> Executou UPDATE PLANODECONTAS >>>>>>>>>>>");
            //.............................................

          }  //Fim Try
          catch(SQLException ex) //Exception ex)  //
          {
            System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
            ex.printStackTrace();
          }
          //===========================================================================


          //String 
          linha =  strDEBITOLONGO.trim() + "    " + //rs.getString("DEBITOLONGO").trim() + "  " +
                   strMOVIMENTODEBITO.trim();    //rs.getString("SALDOINICIALDEBITO").trim();

                         //rs.getString("CODIGOREDUZIDO")        + "  " +
                         //rs.getString("TIPODECONTA")           + "  " +
                         //rs.getString("CODIGODECLASSIFICACAO") + "  " +
                         //rs.getString("NOMEDACONTA")           + "  " +
                         //rs.getString("SALDOINICIACAO")        + "  " +
                         //rs.getString("GRAU")                  + "  " +
                         //rs.getString("DATAINIC")              + "  " +
                         //rs.getString("DATAFIN")               + "  " +
                         //rs.getString("SALDINICDEB")           + "  " +
                         //rs.getString("SALDINICCRED")          + "  " +
                         //rs.getString("MOVDEB")                + "  " +
                         //rs.getString("MOVCRED")               + "  " +
                         //rs.getString("SALDFINDEB")            + "  " +
                         //rs.getString("SALDFINCRED");

//          System.out.println(linha);
        }
        System.out.println("select realizado\n");
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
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

      return intErro;
   } //Fim movimentoDebito


   //----------------- apurar Saldo Inicial Credito --------------------------
   public  int apurarSaldoInicialCredito(Connection con, String strDataInicial, String strDataFinal)
   {
      int    intErro = 0;
      //conn = con;
      con = null;
      reAtivarConexao(conn);

      String strCREDITOLONGO        = "";
      String strSALDOINICIALCREDITO = "";
      String strUpdateSQL = "";
      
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

      //---------------------------------------------------      
	String strDataUSInic = strDataInicial.substring(6,10) + "-" +
		strDataInicial.substring(3,5) + "-" +
		strDataInicial.substring(0,2);
	strDataInicial = strDataUSInic;
	String strDataUSFin = strDataFinal.substring(6,10) + "-" +
		strDataFinal.substring(3,5) + "-" +
		strDataFinal.substring(0,2);
	strDataFinal = strDataUSFin;
	//---------------------------------------------------
        
      strConsultaSQL = "select creditolongo, sum(valorCredito) as saldoinicialcredito from lancamentos ";
      strConsultaSQL = strConsultaSQL + " where datalancam < '" + strDataInicial + "'";  //strDataInicialUS.trim() + "' ";
      strConsultaSQL = strConsultaSQL + " and creditolongo <> '*' group by creditolongo ";
      
      //System.out.println("strConsultaSQL strConsultaSQL " + strConsultaSQL + "<oooooooooooooooooooo<<");

      try
      {
        //String linha = "\nCREDITOlONGO"   + "  " + "SALDOINICIALCREDITO\n"; 
        //System.out.println(linha);
 
        Statement stmLanc = conn.createStatement();
        ResultSet rsLanc = stmLanc.executeQuery(strConsultaSQL);  //teste);
        while (rsLanc.next())
        {
          //lngCodigoReduzido        = rsLanc.getLong("CODIGOREDUZIDO");
          //strTipoDeConta           = rsLanc.getString("TIPODECONTA");
          //strCodigoDeClassificacao = rsLanc.getString("CODIGODECLASSIFICACAO");
          //strNomeDaConta           = rsLanc.getString("NOMEDACONTA");
          //dblSaldoIniciacao        = rsLanc.getDouble("SALDOINICIACAO");
          //lngGrau                  = rsLanc.getLong("GRAU");
          //strDataInic              = rsLanc.getString("DATAINIC");
          //strDataFin               = rsLanc.getString("DATAFIN");
          //dblSaldInicDeb           = rsLanc.getDouble("SALDINICDEB");
          //dblSaldInicCred          = rsLanc.getDouble("SALDINICCRED");
          //dblMovDeb                = rsLanc.getDouble("MOVDEB");
          //dblMovCred               = rsLanc.getDouble("MOVCRED");
          //dblSaldFinDeb            = rsLanc.getDouble("SALDFINDEB");
          //dblSaldFinCred           = rsLanc.getDouble("SALDFINCRED");

          strCREDITOLONGO        = rsLanc.getString("CREDITOLONGO").trim();
          strSALDOINICIALCREDITO = rsLanc.getString("SALDOINICIALCREDITO").trim();


          //===========================================================================
          strUpdateSQL = "update PlanoDeContas set "; 
          //strUpdateSQL = strUpdateSQL + "   datainic = '" +  strDataUS + "' ";
          //strUpdateSQL = strUpdateSQL + " , datafin  = '" +  strDataUS + "' ";
          //strUpdateSQL = strUpdateSQL + "  SaldInicDeb = " + strSALDOINICIALDEBITO;
          strUpdateSQL = strUpdateSQL + "  SaldInicCred = "+ strSALDOINICIALCREDITO;
          //strUpdateSQL = strUpdateSQL + " , MovDeb = 0";
          //strUpdateSQL = strUpdateSQL + " , MovCred = 0";
          //strUpdateSQL = strUpdateSQL + " , SaldFinDeb = 0";
          //strUpdateSQL = strUpdateSQL + " , SaldFinCred = 0";
          strUpdateSQL = strUpdateSQL + " where CODIGODECLASSIFICACAO = '" + strCREDITOLONGO + "'"; 
          //===========================================================================

          try
          {
            //......................................................
            Statement stmPC = conn.createStatement();
            int intUpdateCount = stmPC.executeUpdate(strUpdateSQL); //strConsultaSQL);
            //System.out.println(" >>>>>>>>>>> Executou UPDATE PLANODECONTAS >>>>>>>>>>>");
            //.............................................

          }  //Fim Try
          catch(SQLException ex) //Exception ex)  //
          {
            System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
            ex.printStackTrace();
          }
          //===========================================================================


          String linha = ""; 
          linha =  strCREDITOLONGO.trim() + "    " + //rs.getString("DEBITOLONGO").trim() + "  " +
                   strSALDOINICIALCREDITO.trim();    //rs.getString("SALDOINICIALDEBITO").trim();

                         //rs.getString("CODIGOREDUZIDO")        + "  " +
                         //rs.getString("TIPODECONTA")           + "  " +
                         //rs.getString("CODIGODECLASSIFICACAO") + "  " +
                         //rs.getString("NOMEDACONTA")           + "  " +
                         //rs.getString("SALDOINICIACAO")        + "  " +
                         //rs.getString("GRAU")                  + "  " +
                         //rs.getString("DATAINIC")              + "  " +
                         //rs.getString("DATAFIN")               + "  " +
                         //rs.getString("SALDINICDEB")           + "  " +
                         //rs.getString("SALDINICCRED")          + "  " +
                         //rs.getString("MOVDEB")                + "  " +
                         //rs.getString("MOVCRED")               + "  " +
                         //rs.getString("SALDFINDEB")            + "  " +
                         //rs.getString("SALDFINCRED");

//          System.out.println(linha);
        }
        System.out.println("select realizado\n");
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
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

      return intErro;
   } //Fim apurarSaldoInicialCredito

   //----------------------------- apurarMovimentoCredito ---------------------------
   public int  apurarMovimentoCredito(Connection con, String strDataInicial, String strDataFinal)
   {
     int intErro = 0;
      //conn = con;
      con = null;
      reAtivarConexao(conn);

      String strCREDITOLONGO      = "";
      String strMOVIMENTIOCREDITO = "";
      String strUpdateSQL = "";
      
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
      
      	//---------------------------------------------------      
	String strDataUSInic = strDataInicial.substring(6,10) + "-" +
		strDataInicial.substring(3,5) + "-" +
		strDataInicial.substring(0,2);
	strDataInicial = strDataUSInic;
	String strDataUSFin = strDataFinal.substring(6,10) + "-" +
		strDataFinal.substring(3,5) + "-" +
		strDataFinal.substring(0,2);
	strDataFinal = strDataUSFin;
	//---------------------------------------------------


      strConsultaSQL = "select creditolongo, sum(valorCredito) as MOVIMENTIOCREDITO from lancamentos ";
      strConsultaSQL = strConsultaSQL + " where datalancam >= '" + strDataInicial + "'";
      strConsultaSQL = strConsultaSQL + " and datalancam <= '" + strDataFinal + "'";
      strConsultaSQL = strConsultaSQL + " and creditolongo <> '*' group by creditolongo ";
      
      //System.out.println("apurarMovimentoCredito strConsultaSQL "+ strConsultaSQL + "<ooooooooooooooooooooo<<");

      try
      {
 
        Statement stmLanc = conn.createStatement();
        ResultSet rsLanc = stmLanc.executeQuery(strConsultaSQL);  //teste);
        while (rsLanc.next())
        {
          strCREDITOLONGO      = rsLanc.getString("CREDITOLONGO").trim();
          strMOVIMENTIOCREDITO = rsLanc.getString("MOVIMENTIOCREDITO").trim();
          //===========================================================================
          strUpdateSQL = "update PlanoDeContas set "; 
          //strUpdateSQL = strUpdateSQL + "   datainic = '" +  strDataUS + "' ";
          //strUpdateSQL = strUpdateSQL + " , datafin  = '" +  strDataUS + "' ";
          //strUpdateSQL = strUpdateSQL + "  SaldInicDeb = " + strSALDOINICIALDEBITO;
          //strUpdateSQL = strUpdateSQL + "  SaldInicCred = " + strSALDOINICIALCREDITO;
          //strUpdateSQL = strUpdateSQL + " , MovDeb = 0";
          strUpdateSQL = strUpdateSQL + "  MovCred = " + strMOVIMENTIOCREDITO;
          //strUpdateSQL = strUpdateSQL + " , SaldFinDeb = 0";
          //strUpdateSQL = strUpdateSQL + " , SaldFinCred = 0";
          strUpdateSQL = strUpdateSQL + " where CODIGODECLASSIFICACAO = '" + strCREDITOLONGO + "'"; 
          //===========================================================================

          try
          {
            //......................................................
            Statement stmPC = conn.createStatement();
            int intUpdateCount = stmPC.executeUpdate(strUpdateSQL); //strConsultaSQL);
            //System.out.println(" >>>>>>>>>>> Executou UPDATE PLANODECONTAS >>>>>>>>>>>");
            //.............................................

          }  //Fim Try
          catch(SQLException ex) //Exception ex)  //
          {
            System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
            ex.printStackTrace();
          }
          //===========================================================================
          String linha = ""; 
          linha =  strCREDITOLONGO.trim() + "    " + //rs.getString("DEBITOLONGO").trim() + "  " +
                   strMOVIMENTIOCREDITO.trim();    //rs.getString("SALDOINICIALDEBITO").trim();

                         //rs.getString("CODIGOREDUZIDO")        + "  " +
                         //rs.getString("TIPODECONTA")           + "  " +
                         //rs.getString("CODIGODECLASSIFICACAO") + "  " +
                         //rs.getString("NOMEDACONTA")           + "  " +
                         //rs.getString("SALDOINICIACAO")        + "  " +
                         //rs.getString("GRAU")                  + "  " +
                         //rs.getString("DATAINIC")              + "  " +
                         //rs.getString("DATAFIN")               + "  " +
                         //rs.getString("SALDINICDEB")           + "  " +
                         //rs.getString("SALDINICCRED")          + "  " +
                         //rs.getString("MOVDEB")                + "  " +
                         //rs.getString("MOVCRED")               + "  " +
                         //rs.getString("SALDFINDEB")            + "  " +
                         //rs.getString("SALDFINCRED");

//          System.out.println(linha);
        }
        System.out.println("select realizado\n");
      }
      catch(SQLException e)
      {
        System.out.println("SQL Exception... Erro dos Bravos no PlanoDeContas");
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

     return intErro;

   } //Fim apurarMovimentoCredito


   //------------------------------ Datas Incial e Final do Periodo -----------------
   public int gravarDatasInicialeFinaldoPeriodo(Connection con, String strDataInicial, String strDataFinal) 
   {
     int intErro = 0;
     //conn = con;
     con = null;
     reAtivarConexao(conn);

     String strClassLancamam = "";
     String strClassPlanCont = "";

     String strDataAuxiliar  = "";
     String strDataInicialUS = "";
     String strDataFinalUS   = "";
     String strConsultaSQL   = "";
     String strUpdateSQL     = "";
     String strValorLancam   = "";
     String intProgresso     = "";

     UCalamGeral calamgeral  = new UCalamGeral();
     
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
     //-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-
     strDataInicial = strDataInicial.trim();
     strDataFinal   = strDataFinal.trim();

     strDataAuxiliar  = "";
     strDataAuxiliar  = strDataInicial; //Copy(strDataInicial,4,3) + Copy(strDataInicial,1,3) + Copy(strDataInicial,7,4);
     //strDataInicialUS = strDataAuxiliar;
     strDataInicialUS = strDataAuxiliar.substring(6,10) + "-" +
		strDataAuxiliar.substring(3,5) + "-" +
		strDataAuxiliar.substring(0,2);

     strDataAuxiliar  = "";
     strDataAuxiliar  = strDataFinal; //Copy(strDataFinal,4,3) + Copy(strDataFinal,1,3) + Copy(strDataFinal,7,4);
     //strDataFinalUS   = strDataAuxiliar;
     strDataFinalUS = strDataAuxiliar.substring(6,10) + "-" + 
		strDataAuxiliar.substring(3,5) + "-" +
		strDataAuxiliar.substring(0,2);

     //===========================================================================
     strUpdateSQL = "update PlanoDeContas set "; 
     strUpdateSQL = strUpdateSQL + " datainic = '" +  strDataInicialUS + "' ";
     strUpdateSQL = strUpdateSQL + " , datafin  = '" +  strDataFinalUS   + "' ";

System.out.println("Uplanodeconta gravarDatasInicialeFinaldoPeriodo " + strUpdateSQL + "<+++++++++++++++++++++++++++++++,," );
     //DataModule1Basico.SQLConnection1.ExecuteDirect(strUpdateSQL);
     try
     {
       //......................................................
       Statement stm = conn.createStatement();
       int intUpdateCount = stm.executeUpdate(strUpdateSQL); //strConsultaSQL);
       System.out.println(" >>>>>>>>>>> Executou UPDATE PLANODECONTAS >>>>>>>>>>>");
       //.............................................

     }  //Fim Try
     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos Update PlanoDeContas");
       ex.printStackTrace();
     }
     //===========================================================================


     return intErro;

   } //Fim gravarDatasInicialeFinaldoPeriodo

   //---------------------------------------------------------------------------------
   public int     apurarPosMovimentoDebito(Connection con, String strDataInicial, String trDataFinal)
   {
     int intErro = 0;
     return intErro;

   }
   public int     apurarPosMovimentoCredito(Connection con, String strDataInicial, String strDataFinal)
   {
     int intErro = 0;
     return intErro;

   }
   public int     batimentoDosTotais(Connection con)
   {
     int intErro = 0;
     return intErro;

   }

   //----------------------- apurarSaldos ---------------------------------------
   //Transferido para PlanoDeCotnasTableData
/*
   public int apurarSaldos(Connection con)  throws SQLException, ClassNotFoundException
   {
     int intErro = 0;
     conn = con;
     reAtivarConexao(conn);

     PreparedStatement pst = null;

     try
     {

    
       strConsultaSQL = "Select * From PlanoDeContas where tipodeconta = 'A' Order By codigodeclassificacao";
       pst = conn.prepareStatement(strConsultaSQL); 
       ResultSet results = pst.executeQuery();
       results.next();

     }
     catch(Exception ex) 
     {
       ex.printStackTrace();
     }
     finally
     {
       if(pst  != null) pst.close();
     }
     //---------------------------------------


*/

/*
   // Ideia Inicial:
   // a) Criar Vector Object no tamanho da tabela PlanoDecontas com as colunas
   //    rs.getString("CODIGODECLASSIFICACAO")
   //    rs.getString("SALDINICDEB")          
   //    rs.getString("SALDINICCRED")         
   //    rs.getString("MOVDEB")               
   //    rs.getString("MOVCRED")              
   //    rs.getString("SALDFINDEB")           
   //    rs.getString("SALDFINCRED")
   // b) Povoar este Vector 
   // c) Calcular os saldos inicial e final
   // d) Gravar saldos na tabela PlanoDeContas



var
   CalamGeral:        TCalamGeral;

   curInicDebPC:      Currency;
   curInicCredPC:     Currency;

   curSaldInicDebPC:  Currency;
   curSaldInicCredPC: Currency;
   curMovDebPC:       Currency;
   curMovCredPC:      Currency;
   curSaldFinDebPC:   Currency;
   curSaldFinCredPC:  Currency;

   curApuracaoDoSaldo: Currency;

   strUpdateSQL:      AnsiString;
   strClassPlanCont:  AnsiString;

   strSaldInicDebPC:  AnsiString;
   strSaldInicCredPC: AnsiString;
   strMovDebPC:       AnsiString;
   strMovCredPC:      AnsiString;
   strSaldFinDebPC:   AnsiString;
   strSaldFinCredPC:  AnsiString;

begin
  ApurarSaldos := 0;
  //-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-

   DataModule1Basico.SQLDataSetPlanCont.Close;
   DataModule1Basico.SQLDataSetPlanCont.CommandType := ctQuery;
   DataModule1Basico.SQLDataSetPlanCont.CommandText := 'Select * From PlanoDeContas where tipodeconta = ''A'' Order By codigodeclassificacao';
   DataModule1Basico.SQLDataSetPlanCont.Open;

   CalamGeral := TCalamGeral.Create;

   DataModule1Basico.SQLDataSetPlanCont.First;

   while DataModule1Basico.SQLDataSetPlanCont.Eof = false do
   begin
     //-------------------------------------------
     curApuracaoDoSaldo := 0;
     strClassPlanCont := DataModule1Basico.SQLDataSetPlanCont.FieldByName('CodigoDeClassificacao').AsString;

     curInicDebPC     := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldInicDeb').AsCurrency;
     curInicCredPC    := DataModule1Basico.SQLDataSetPlanCont.FieldByName('SaldInicCred').AsCurrency;
     curMovDebPC      := DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovDeb').AsCurrency;
     curMovCredPC     := DataModule1Basico.SQLDataSetPlanCont.FieldByName('MovCred').AsCurrency;

     if curInicDebPC = curInicCredPC then
     begin
       curSaldInicDebPC  := 0;//curSaldFinDebPC  := 0;
       curSaldInicCredPC := 0;//curSaldFinCredPC := 0;
     end
     else
     begin
       if curInicDebPC > curInicCredPC then
       begin
         curSaldInicDebPC  := curInicDebPC - curInicCredPC;;
         curSaldInicCredPC := 0;
       end
       else  //curInicDebPC < curInicCredPC
       begin
         curSaldInicDebPC  := 0;
         curSaldInicCredPC := curInicCredPC - curInicDebPC;
       end
     end;

     curApuracaoDoSaldo := curInicDebPC - curInicCredPC + curMovDebPC - curMovCredPC;

     if curApuracaoDoSaldo = 0 then
     begin
        curSaldFinDebPC  := 0;
        curSaldFinCredPC := 0;
     end
     else
     begin
       if curApuracaoDoSaldo > 0 then
       begin
         curSaldFinDebPC  := curApuracaoDoSaldo;
         curSaldFinCredPC := 0;
       end
       else
       begin
         curSaldFinDebPC  := 0;
         curSaldFinCredPC := curApuracaoDoSaldo * -1;
       end
     end;

     //-----------------------------------------------------
     strSaldInicDebPC  := CurrToStr(curSaldInicDebPC);
     strSaldInicCredPC := CurrToStr(curSaldInicCredPC);
     //strMovDebPC       := CurrToStr(curMovDebPC);
     //strMovCredPC      := CurrToStr(curMovCredPC);
     strSaldFinDebPC   := CurrToStr(curSaldFinDebPC);
     strSaldFinCredPC  := CurrToStr(curSaldFinCredPC);

     strSaldInicDebPC  := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strSaldInicDebPC);
     strSaldInicCredPC := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strSaldInicCredPC);
     //strMovDebPC       := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strMovDebPC);
     //strMovCredPC      := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strMovCredPC);
     strSaldFinDebPC   := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strSaldFinDebPC);
     strSaldFinCredPC  := CalamGeral.ConverterVirgulaParaPontoEmValorMonetario(strSaldFinCredPC);
     //-----------------------------------------------------

     strUpdateSQL := 'update PlanoDeContas set SaldInicDeb = ' + strSaldInicDebPC;
     strUpdateSQL := strUpdateSQL + ' , SaldInicCred = ' + strSaldInicCredPC;
     //strUpdateSQL := strUpdateSQL + ' , movdeb       = ' + strMovDebPC;
     //strUpdateSQL := strUpdateSQL + ' , movcred      = ' + strMovCredPC;
     strUpdateSQL := strUpdateSQL + ' , saldfindeb   = ' + strSaldFinDebPC;
     strUpdateSQL := strUpdateSQL + ' , saldfincred  = ' + strSaldFinCredPC;
     strUpdateSQL := strUpdateSQL + ' where codigodeclassificacao = ';
     strUpdateSQL := strUpdateSQL + QuotedStr(Trim(strClassPlanCont)) ;

     DataModule1Basico.SQLConnection1.ExecuteDirect(strUpdateSQL);

     //-------------------------------------------
     DataModule1Basico.SQLDataSetPlanCont.Next;
   end;
   FreeAndNil(CalamGeral);


     return intErro;

   } //Fim apurarSaldos
*/
   //-----------------------------------
   public String  testarSomas(Connection con)
   {
     String strErro = "";
     return strErro;
   }
   public int     apurarSaldosContasSinteticas(Connection con)
   {
     int intErro = 0;
     return intErro;

   }
   public int     saldarContasSinteticas(Connection con)
   {
     int intErro = 0;
     return intErro;

   }


} //Fim classUPlanoContas

class Acumulado 
{
    int    m_intCodRed      ;
    String m_strNomeDaConta ;
    String m_strCodClassific;
    int    m_intGrau        ;
    double m_dblSaldInicDeb ;
    double m_dblSaldInicCred;
    double m_dblMovDeb      ;
    double m_dblMovCred     ;
    double m_dblSaldFinDeb  ;
    double m_dblSaldFinCred ;

    public Acumulado() {};

    public Acumulado(
      int    intCodRed      ,
      String strNomeDaConta ,
      String strCodClassific,
      int    intGrau        ,
      double dblSaldInicDeb ,
      double dblSaldInicCred,
      double dblMovDeb      ,
      double dblMovCred     ,
      double dblSaldFinDeb  ,
      double dblSaldFinCred )
    { 
      m_intCodRed       = intCodRed      ;
      m_strNomeDaConta  = strNomeDaConta ;
      m_strCodClassific = strCodClassific;
      m_intGrau         = intGrau        ;
      m_dblSaldInicDeb  = dblSaldInicDeb ;
      m_dblSaldInicCred = dblSaldInicCred; 
      m_dblMovDeb       = dblMovDeb      ;
      m_dblMovCred      = dblMovCred     ;
      m_dblSaldFinDeb   = dblSaldFinDeb  ;
      m_dblSaldFinCred  = dblSaldFinCred ;
    }
} //Fim class Acumulado







