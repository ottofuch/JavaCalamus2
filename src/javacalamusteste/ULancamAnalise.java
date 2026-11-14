package javacalamusteste;

//ULancamAnalise 15-12-2004

import java.text.*;
import java.util.*;
import java.util.Date;

import java.io.*;
import java.sql.*;

/**
   //procedure CancelarOperacao;
   //procedure CancelarUpdates;
   //procedure EditarRegistroExistente;
   //procedure GravarRegistro;
   //procedure IncluirRegistroNovo;
   //procedure MoverFimTabela;
   //procedure MoverInicioTabela;
   //procedure MoverRegistroAnterior;
   //procedure MoverRegistroSeguinte;
   procedure PovoarCampos;
   //[procedure PreencherRegistro(ansCodHist: AnsiString; ansTextHist: AnsiString);  //ok
   //procedure ReverterRegistro;
   //procedure ExcluirRegistro;
   //procedure RefrescarDataSetProvider;
   //[procedure IncluirRegistro( ansTextHist: AnsiString);

   function EsvazAnalise:            Integer;
   function GerarDadosAnalise:      Integer;
   function ResumirPorContaAnalise:  Integer;
   function SaldosSinteticosAnalise: Integer;
   function SaldarAnalise:           Integer;
   function TestarSomasAnalise:      Integer;

   //function AplicarAtualizacao: Integer;           //ok
   //function BuscarMaiorCodigoDeHistorico: Integer; //ok
   function ContagemDeRegistros: Integer;          //ok
   //function LocalizarCodigoHistorico(intCodHist: Integer): Integer; //ok
   //function TextoDeErro(intCodErro: Integer):  AnsiString;          //ok
   //function TextoRepresentaNumeroInteiroPositivo(ansTexto: ansiString): Integer; //ok
   //function VerificarSeCodHistExiste(intCodHist: Integer): Integer; //ok
   //function VerSeTabelaVazia: Boolean;             //ok


*/

public class ULancamAnalise
{
   Connection conn = null;
   String strConsultaSQL = "";
   static String etiqueta = "ULancamAnalise.java 15/12/2004";

   public ULancamAnalise(Connection con )
   {
      conn = con;
      //strConsultaSQL = "SELECT * FROM PlanoDeContas;";

      if(conn == null)
      {
        System.out.println("1. ULancamAnalise conn igual null");
      }

      //abrirTabelaPlanoDeContas(strConsultaSQL);
   }

   public ULancamAnalise()
   {
   }

  //====================================================
  public static void main(String[] args)
  {
    String strMensagemDeErro = "";
    int intResultado      = 0;
    Connection conec = null;
    String strData = "";

    UCalamGeral  calamgeral    = new UCalamGeral();

    //-----------------------------------------
    if(args.length > 0) //== 1)
    {
      System.out.println("\nAutor     : Otto Fuchshuber\nAplicativo: JavaCalamus\nClasse    : " + etiqueta);
      return;
    }
    //-----------------------------------------
    try
    {
       //strData = planoDeContas.obterDataInicial(conec,".");
       //strData = strData + "  " + planoDeContas.obterDataFinal(conec,"-");
       //intResultado = planoDeContas.verificarSeCodigoReduzidoExiste(conec, 200);   //verSeTabelaPlanoContasVazio(conec);   

       //strData = "1";
       //intResultado = planoDeContas.determinarOGrauDaConta(strData);

       //planoDeContas.esvaziarTabelaPlanoContas(conec);  //importarPlanoDeContas(conec);
       //System.out.println("Grau " + intResultado); 

       //intResultado = planoDeContas.verificarSeCodigoContabilExiste(conec, "1.1.2.001", 6);

       //System.out.println("intResultado " + calamgeral.textoDeErro(intResultado));
       System.out.println("\nAutor     : Otto Fuchshuber\nAplicativo: JavaCalamus\nClasse    : " + etiqueta);
    }
    catch(Exception ex)
    {
      ex.printStackTrace();
    }
  }  //Fim main

   //======================== esvaziarTabelaAuxiliar ======= 

   public int  esvazAnalise(Connection con)
   {
     int intErro = 0;

     //===================== Acessando o Firebird ==============================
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
         //.............................................
       } 
       else
       {
         //System.out.println("conn diferente de null");
       }  //fim if..else
       //......................................................
       strConsultaSQL = "DELETE FROM LancamAnalise";
       Statement stm = conn.createStatement(); 
       int intUpdateCount = stm.executeUpdate(strConsultaSQL);

       System.out.println(" >>>>>>>>>>> Executou DELETE FROM LancamAnalise >>>>>>>>>>>");
       //.............................................

     }  //Fim Try

     catch(SQLException ex) //Exception ex)  //
     {
       System.out.println("(2) SQL Exception... 5. Erro dos Bravos - Excluir LancamAnalise");
       ex.printStackTrace();
     }
     //--------------------------------------------------------
     return (intErro);
   } //Fim esvazAnalise




} //Fim class ULancamAnalise

/* //####################Codigo Delphi ###################################
unit ULancamAnalise;

interface
type
 TLancamAnalise = Class
 private
   FClave:          Integer;    // Integer
   FDataLancam:     AnsiString; // Date
   FDebCred:        AnsiString; // Char 1
   FClassificacao:  AnsiString; // Char 20
   FValorPartida:   Currency;   // Numeric(12,2) -> ValorDebito
 protected
   //
 public
   constructor Create;
   //----------------------------------------------------------------
   property intClave:         Integer    read FClave         write Fclave;
   property ansDataLancam:    AnsiString read FDataLancam    write FDataLancam;
   property ansDebCred:       AnsiString read FDebCred       write FDebCred;
   property ansClassificacao: AnsiString read FClassificacao write FClassificacao;
   property curValorPartida:  Currency   read FValorPartida  write FValorPartida;
   //----------------------------------------------------------------

   //procedure CancelarOperacao;
   //procedure CancelarUpdates;
   //procedure EditarRegistroExistente;
   //procedure GravarRegistro;
   //procedure IncluirRegistroNovo;
   //procedure MoverFimTabela;
   //procedure MoverInicioTabela;
   //procedure MoverRegistroAnterior;
   //procedure MoverRegistroSeguinte;
   procedure PovoarCampos;
   //[procedure PreencherRegistro(ansCodHist: AnsiString; ansTextHist: AnsiString);  //ok
   //procedure ReverterRegistro;
   //procedure ExcluirRegistro;
   //procedure RefrescarDataSetProvider;
   //[procedure IncluirRegistro( ansTextHist: AnsiString);

   function EsvazAnalise:            Integer;
   function GerarDadosAnalise:      Integer;
   function ResumirPorContaAnalise:  Integer;
   function SaldosSinteticosAnalise: Integer;
   function SaldarAnalise:           Integer;
   function TestarSomasAnalise:      Integer;

   //function AplicarAtualizacao: Integer;           //ok
   //function BuscarMaiorCodigoDeHistorico: Integer; //ok
   function ContagemDeRegistros: Integer;          //ok
   //function LocalizarCodigoHistorico(intCodHist: Integer): Integer; //ok
   //function TextoDeErro(intCodErro: Integer):  AnsiString;          //ok
   //function TextoRepresentaNumeroInteiroPositivo(ansTexto: ansiString): Integer; //ok
   //function VerificarSeCodHistExiste(intCodHist: Integer): Integer; //ok
   //function VerSeTabelaVazia: Boolean;             //ok

   //-----------------------------------------------------------------





function TLancamAnalise.ContagemDeRegistros: Integer;
begin
  ContagemDeRegistros := DataModule1Basico.ClientDataSetLancAnalise.RecordCount;
end;


// IMPLEMENTADO
//function TLancamAnalise.EsvazAnalise: Integer;
//begin
//  EsvazAnalise := 0;
//  if DataModule1Basico.SQLDataSetLancAux.RecordCount > 0 then
//     //ShowMessage('CHEIO: RecordCount = ' + IntToStr(DataModule1_Basico.SQLDataSetLancAux.RecordCount))
//  else
//  begin
//     {'603 A Tabela LANCAMAUX j� est� vazia';}
//     EsvazAnalise := 603;
//     exit;
//  end;
//  //------------------------------------------------
//
//  DataModule1Basico.SQLDataSetLancAnalise.Close;
//  DataModule1Basico.SQLDataSetLancAnalise.CommandType := ctQuery;
//  DataModule1Basico.SQLDataSetLancAnalise.CommandText := 'DELETE FROM LANCAMANALISE';
//  DataModule1Basico.SQLDataSetLancAnalise.ExecSQL;
//
//  DataModule1Basico.SQLDataSetLancAnalise.Close;
//  DataModule1Basico.SQLDataSetLancAnalise.CommandType := ctQuery;
//  DataModule1Basico.SQLDataSetLancAnalise.CommandText := 'SELECT * FROM LANCAMANALISE';
//  DataModule1Basico.SQLDataSetLancAnalise.Open;
//
//  if DataModule1Basico.ClientDataSetLancAnalise.ChangeCount = 0 then
//    DataModule1Basico.ClientDataSetLancAnalise.Refresh
//  else
//  begin
//    //'600 LancamAnalise: ChangeLog n�o est� vazio'
//    EsvazAnalise := 600;
//  end;
//
//end;

function TLancamAnalise.GerarDadosAnalise: Integer;
var
  strDataInicial:     AnsiString;
  strDataFinal:       AnsiString;
  strDataAtual:       AnsiString;
  intStatus:          Integer;
  lngVoltas:          Integer;

  curAnteriorDeb:     Currency;
  curAnteriorCrd:     Currency;
  curNoPeriodoDeb:    Currency;
  curNoPeriodoCrd:    Currency;
  curPosteriorDeb:    Currency;
  curPosteriorCrd:    Currency;

  lngContarRegistros: Integer;

label
  primeira,
  segunda;

begin
  GerarDadosAnalise := 0;

  curAnteriorDeb  := 0;
  curAnteriorCrd  := 0;
  curNoPeriodoDeb := 0;
  curNoPeriodoCrd := 0;
  curPosteriorDeb := 0;
  curPosteriorCrd := 0;

  lngVoltas       := 0;
  intStatus       := 0;

  //'datAnalise

  //'-------------------------------------------------

  lngContarRegistros := 0;


  DataModule1Basico.ClientDataSetLancam.First;

  //'----- primeira rodada --------------------------------

  //While datLancam.Recordset.EOF = False
  while DataModule1Basico.ClientDataSetLancam.Eof = false do
  begin
    lngVoltas := lngVoltas + 1;
    //If lngVoltas > 30000 Then
    //  MsgBox "lngVoltas ultrapassou 30000"
    //  strProcessOk = "N"
    //  'LabelStatus.Caption = ""
    //  Exit Sub
    //End If


    //'-------- partida debito ----------------------------
    //If datLancam.Recordset("debitolongo") = "*" Then
    if DataModule1Basico.ClientDataSetLancam.FieldByName('debitolongo').AsString = '*' then
    begin
       GoTo primeira;
    //End If
    end;
    //datAnalise.Recordset.AddNew
    DataModule1Basico.ClientDataSetLancAnalise.Append;

    //datAnalise.Recordset("clave") = datLancam.Recordset("clave")
    DataModule1Basico.ClientDataSetLancAnalise.FieldByName('clave').AsInteger
      := DataModule1Basico.ClientDataSetLancam.FieldByName('clave').AsInteger;

    //datAnalise.Recordset("datalancam") = datLancam.Recordset("datalancam")
    DataModule1Basico.ClientDataSetLancAnalise.FieldByName('datalancam').AsString
      := DataModule1Basico.ClientDataSetLancam.FieldByName('datalancam').AsString;

    //datAnalise.Recordset("deb_cred") = "D"
    DataModule1Basico.ClientDataSetLancAnalise.FieldByName('deb_cred').AsString := 'D';

    //datAnalise.Recordset("classificacao") = datLancam.Recordset("debitolongo")
    DataModule1Basico.ClientDataSetLancAnalise.FieldByName('classificacao').AsString
      := DataModule1Basico.ClientDataSetLancam.FieldByName('debitolongo').AsString;

    //datAnalise.Recordset("valordebito") = datLancam.Recordset("valordebito")
    DataModule1Basico.ClientDataSetLancAnalise.FieldByName('valordebito').AsCurrency
      := DataModule1Basico.ClientDataSetLancam.FieldByName('valordebito').AsCurrency;

    //datAnalise.Recordset.Update
    DataModule1Basico.ClientDataSetLancAnalise.Post;
    //------------------------------------------------
   { try
      DataModule1Basico.ClientDataSetLancAnalise.ApplyUpdates(0)
    except
      GerarDadosAnalise := 601; //'601 Nao gravou corretamente na Tabela LancamAnalise, a partir da Tabela Lancamentos, os valores desdobrados';
    end;
   }
    //'-------- partida credito ----------------------------
primeira:
    //If datLancam.Recordset("creditolongo") = "*" Then
    if DataModule1Basico.ClientDataSetLancam.FieldByName('creditolongo').AsString = '*' then
    begin
       GoTo segunda;
    //End If
    end;
    //datAnalise.Recordset.AddNew
    DataModule1Basico.ClientDataSetLancAnalise.Append;

    //datAnalise.Recordset("clave") = datLancam.Recordset("clave")
    DataModule1Basico.ClientDataSetLancAnalise.FieldByName('clave').AsInteger
      := DataModule1Basico.ClientDataSetLancam.FieldByName('clave').AsInteger;

    //datAnalise.Recordset("datalancam") = datLancam.Recordset("datalancam")
    DataModule1Basico.ClientDataSetLancAnalise.FieldByName('datalancam').AsString
      := DataModule1Basico.ClientDataSetLancam.FieldByName('datalancam').AsString;

    //datAnalise.Recordset("deb_cred") = "C"
    DataModule1Basico.ClientDataSetLancAnalise.FieldByName('deb_cred').AsString := 'C';

    //datAnalise.Recordset("classificacao") = datLancam.Recordset("creditolongo")
    DataModule1Basico.ClientDataSetLancAnalise.FieldByName('classificacao').AsString
      := DataModule1Basico.ClientDataSetLancam.FieldByName('creditolongo').AsString;

    //datAnalise.Recordset("valordebito") = datLancam.Recordset("valorcredito")
    DataModule1Basico.ClientDataSetLancAnalise.FieldByName('valordebito').AsCurrency
      := DataModule1Basico.ClientDataSetLancam.FieldByName('valorcredito').AsCurrency;


    //datAnalise.Recordset.Update
    DataModule1Basico.ClientDataSetLancAnalise.Post;
    //------------------------------------------------
    try
      DataModule1Basico.ClientDataSetLancAnalise.ApplyUpdates(0)
    except
      GerarDadosAnalise := 601; //'601 Nao gravou corretamente na Tabela LancamAnalise, a partir da Tabela Lancamentos, os valores desdobrados';
    end;
    //'----------------------------------------------------
segunda:
    //'---------------------------------------------
    lngContarRegistros := lngContarRegistros + 1;
    //ProgressBar1.Value = lngContarRegistros
    //'---------------------------------------------

    //datLancam.Recordset.MoveNext
    DataModule1Basico.ClientDataSetLancam.Next ;
  //Wend
  end; // fim while

  //DataModule1Basico.ClientDataSetLancam.Post;
  {
  try
     DataModule1Basico.ClientDataSetLancAnalise.ApplyUpdates(0)
  except
     GerarDadosAnalise := 601; //'601 Nao gravou corretamente na Tabela LancamAnalise, a partir da Tabela Lancamentos, os valores desdobrados';
  end;
  }
  //strAuxVazio = "N"
  //ProgressBar1.Visible = False
  //'MsgBox "Dados do Periodo Gerados"
  //strProcessOk = "S"



end;

procedure TLancamAnalise.PovoarCampos;
begin

  FClave         := DataModule1Basico.ClientDataSetLancAnalise.FieldByName('Clave').AsInteger;         // Integer
  FDataLancam    := DataModule1Basico.ClientDataSetLancAnalise.FieldByName('DataLancam').AsString;     //   AnsiString; // Date
  FDebCred       := DataModule1Basico.ClientDataSetLancAnalise.FieldByName('DebCred').AsString;        //       AnsiString; // Char 1
  FClassificacao := DataModule1Basico.ClientDataSetLancAnalise.FieldByName('Classificacao').AsString ; //AnsiString; // Char 20
  FValorPartida  := DataModule1Basico.ClientDataSetLancAnalise.FieldByName('ValorPartida').AsCurrency; //Currency;

end;

function TLancamAnalise.ResumirPorContaAnalise: Integer;
begin
(*

*)

end;

function TLancamAnalise.SaldarAnalise: Integer;
begin

end;

function TLancamAnalise.SaldosSinteticosAnalise: Integer;
begin

end;

function TLancamAnalise.TestarSomasAnalise: Integer;
begin

end;

end.

*/ //####################################################################################