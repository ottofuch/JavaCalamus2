package javacalamusteste;

// UCalamGeral.java      29-09-2005

//package javacalamteste;

//import java.awt.*;
//import java.awt.event.*;
//import javax.swing.*;
//import javax.swing.border.*;

import java.text.*;
import java.util.*;
import java.util.Date;

import java.io.*;
import java.sql.*;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
   
   public String ajeitarData(String ansDataEntrada)
   public String centralizarTexto(String  strTexto,
                                  int     intComprimentoAlvo,
                                  String  strLado,
                                  boolean bolUnilateral)
   public String  convertPontoParaVirgulaEmValorMonetario(String strValorMonetario)
   public String  converterDataParaExtenso(String strData)
   public String  converterMesParaNumerico(String strMes)
   public String  converterVirgulaParaPontoEmValorMonetario(String strValorMonetario)
   public String  converterVirgulaParaPontoEmValorMonetarioExcluindoPontosSeparadores(String strValorMonetario)
   public String  converterUmaAspaEmDuasAspas(String strTextoAconverter)
   public String  ConverterMesParaPorExenso(String strMesNumero)
   public String  converterStringParaDataAmericana(String strDataBrasileira)
   public String  converterStringParaDataEscapeJDBC(String strDataEscapeODBC)
   public String  converterDataJavaParaDDMMAAAA(String strDataJava, String strSeparador)
   public String  conferirDataPorExtenso(String strDataPorExtenso)
   public boolean conferirDiaDoMes(String strDia, String strMes, String strAno)
   public boolean conferirNomeDoMes(String strMes)
   public int     conferirNumeroInteiro(String ansiNumero)
   public int     conferirFormatoDeData(String ansData)
   public int     conferirValorMonetario(String ansiValorMonetario)
   public String  converterStringParaDataAmericana(String strDataBrasileira)
   public String  converterStringParaDataEscapeJDBC(String strDataEscapeODBC)
   public String  converterDataJavaParaDDMMAAAA(String strDataJava, String strSeparador)

   public String  duplicarAspasSimples(String strAduplicarAspas)

   public int     verificarSeDataEmOrdemCrescente(String strDataMenor, String strDataMaior)
   public String  criarTextoTimeStamp()
   public Connection estabelecerConexao() throws SQLException, ClassNotFoundException
   public String  estofarTexto(String strTextoInicial,
                              String strEstofo,
                              int    intTamanhoMaximo,
                              String strLado)
   public string  formatarNumerosDouble(String strFormatar,String strEstofo,int intTamanhoMaximo, String strAntesDepois)
   public String  obterDAtaDeHoje(String strDelimitador)
   public String  obterDataDeHojeJava()
   public String  obterImpressoraMatricial();
   public String  stringDeCaracteres(String strEstofo, int intTamanho)
   public String  textoDeErro(int intCodErro)
   public boolean verificarSeCaractereAZaz(String strCaractere)
   public boolean verificarSeCaractereAZazExtend(String strCaractere)
   public boolean verificarSeCaractereENumero(String strCaractere)
          //O item acima s� est� verificando Numeros, mas n�o letras <==<<<
   public int     verificarSePrimeiraDataEposteriorAsegundaData(String strPrimeiraData, String strSegundaData)
   public boolean verSeCaractereTemNumero(String strCaractere)
   public boolean verSeContemSubstring(String strPrincipal, String strSubString)
   public boolean verSeSoTemNumero(string varToken)
   public boolean verSeSoTemNumeroOuPonto(String varToken)
   public boolean verSeSoTemNumeroOuPontoOuTraco(String strTexto) //reestudar
   public boolean verSeStringSoTemNumeros(String varToken)
   public boolean verSeTemPonto(String varToken)



   



 */

public class UCalamGeral 
{
   static String etiqueta = "UCalamGeral.java 29-09-2005";
   String strBarraOuTraco = "";

   Connection conn = null;

   String nomeArq         = "JavaCalamus.ini";
   String nomeServidor    = "";
   String caminhoBD       = "";



   //---------------------- ajeitarData ------------------------
   public String ajeitarData(String ansDataEntrada)
   {
     //ok 06-04-2004
     ///System.out.println("ansDataEntrada " + ansDataEntrada + ",============================================================================<< 20220430");
     String ansCarac;             
     String ansDataIntermediaria; 
     int    intLen = 0;           
     int    intContaBarras;       
     String ansAno;               
     String dataAjeitada;

     //{$IFDEF LINUX}
     //   strBarraOuTraco = '-';
     //{$ENDIF}
     //{$IFDEF WIN32}
        strBarraOuTraco = "-"; //."; //"/";
     //{$ENDIF}

     strBarraOuTraco = "-";
     
     ansDataIntermediaria = "";
     
     ansDataEntrada = ansDataEntrada.trim(); 
     
     intLen = ansDataEntrada.length();


     if(ansDataEntrada == "" || intLen < 1)
     {
       dataAjeitada = "Erro - digite uma data";
       return dataAjeitada;
     }

     //.............. 07.09.2004 ..............................
     // substituir / (barra) ou - (hifen) por . (ponto)
     ansDataEntrada = ansDataEntrada.replace('/','-'); //.');
     //ansDataEntrada = ansDataEntrada.replace('-','.');
     //System.out.println("ansDataEntrada: " + ansDataEntrada);
     //............................................

     dataAjeitada = ansDataEntrada.trim();

     
    switch (intLen)
    {
      case 10: //formato 00/00/0000
       {
        //------------------------------------
	if (dataAjeitada.charAt(2) == '-') { 
		dataAjeitada = dataAjeitada.substring(6,10) + "-" + dataAjeitada.substring(3,5) + "-" +  dataAjeitada.substring(0,2);
	}
        System.out.println("dataAjeitada " + dataAjeitada + " 2022 <><><><><><><><> 2022" );
	//----------------------------------- 
         return dataAjeitada; //Exit;
       }

      case 8: //formato 00/00/00 ou ddmmaaaa
        {

         // ver se tem duas barras
         intContaBarras = 0;
         for(int intI = 0; intI < intLen; intI++)
         {
            if(ansDataEntrada.substring(intI ,intI + 1).equals(strBarraOuTraco.substring(0,1)) ) // ||
            { 
              intContaBarras = intContaBarras + 1;
            }
         }

         switch(intContaBarras) 
         {           //01234567  
           case 0:   //06042004
           {  
             ansDataIntermediaria =  ansDataEntrada.substring(0,2) + strBarraOuTraco +
                                     ansDataEntrada.substring(2,4) + strBarraOuTraco +
                                     ansDataEntrada.substring(4,8);

             dataAjeitada = ansDataIntermediaria;
             return dataAjeitada;
            }
           case 2: //06/04/04
            {      //01234567
                ansAno = ansDataEntrada.substring(6,8);
                if( Integer.parseInt(ansAno) > 30) // StrToInt(ansAno) > 30 then
                {
                   ansDataIntermediaria =  ansDataEntrada.substring(0,6) + "19" +
                                           ansDataEntrada.substring(6,8);
                   dataAjeitada = ansDataIntermediaria;
                   return dataAjeitada;
                }
                else
                {
                   ansDataIntermediaria =  ansDataEntrada.substring(0,6) + "20" +
                                           ansDataEntrada.substring(6,8);
                   dataAjeitada = ansDataIntermediaria;
                   return dataAjeitada;
                }
                     
              //}
            }
            default:
            {
              return dataAjeitada;
            }
         }

      }
                                  //012345
      case 6:  //formato ddmmaa   //050404
       {
          ansAno = ansDataEntrada.substring(4,6);
 
          if(Integer.parseInt(ansAno) > 30)
          {
             ansDataIntermediaria =  ansDataEntrada.substring(0,2) + strBarraOuTraco +
                                     ansDataEntrada.substring(2,4) + strBarraOuTraco + "19" +
                                     ansDataEntrada.substring(4,6);
             dataAjeitada = ansDataIntermediaria;
             return dataAjeitada;
          }
          else
          {
             ansDataIntermediaria =  ansDataEntrada.substring(0,2) + strBarraOuTraco +
                                     ansDataEntrada.substring(2,4) + strBarraOuTraco + "20" +
                                     ansDataEntrada.substring(4,6);
             dataAjeitada = ansDataIntermediaria;
             return dataAjeitada;
          }
         //}
       }
      default: // else
       {
         return dataAjeitada;
       }   
      
    } //switch

   }
  

   //============================ centralizarTexto =======================================
   // ok 07-04-2004
   public String centralizarTexto(String  strTexto,
                                  int     intComprimentoAlvo,
                                  String  strLado,
                                  boolean bolUnilateral)
   {
     //ok 07-04-2004

     String  strTextoCentralizado = ""; //: AnsiString;
     int     intLen               = 0; //: Integer;
     int     intFatorDeEstofo     = 0; //: Integer;



     strTexto = strTexto.trim();
     strLado  = strLado.trim();
     intLen   = strTexto.length();
     intFatorDeEstofo = (intComprimentoAlvo - intLen) / 2; //div 2;

     if(strTexto.equals("")) {strTexto = " ";}
     if(intComprimentoAlvo <= 0) {intComprimentoAlvo = 1;}
     if(strLado.equals("")) {strLado = "E";}




     if( strLado.substring(0,1).equals("E")) // = ' E' then
     {
       if( bolUnilateral == true)
       {
         //strTextoCentralizado = StringOfChar(' ', intFatorDeEstofo * 2) + strTexto; 
         strTextoCentralizado = stringDeCaracteres(" ", intFatorDeEstofo * 2) + strTexto;          
       }
       else
       {
         //strTextoCentralizado := StringOfChar(' ', intFatorDeEstofo) + strTexto; 
         strTextoCentralizado = stringDeCaracteres(" ", intFatorDeEstofo) + strTexto;          
       }
     }
     else
     {
       if(strLado.substring(0,1).equals("C")) //  = 'C' then
       {
         //strTextoCentralizado := StringOfChar(' ', intFatorDeEstofo) + strTexto + StringOfChar(' ', intFatorDeEstofo);
         strTextoCentralizado = stringDeCaracteres(" ", intFatorDeEstofo) + strTexto + stringDeCaracteres(" ", intFatorDeEstofo);
       }
       else
       {  // strLado = 'D'
         if( bolUnilateral == true) 
         {
           //strTextoCentralizado := strTexto + StringOfChar(' ', intFatorDeEstofo * 2);
           strTextoCentralizado = strTexto + stringDeCaracteres(" ", intFatorDeEstofo * 2);
         }
         else
         {
           //strTextoCentralizado := strTexto + StringOfChar(' ', intFatorDeEstofo);
           strTextoCentralizado = strTexto + stringDeCaracteres(" ", intFatorDeEstofo);  
         }
       } // 'D'
     }

     return(strTextoCentralizado);

   }

 
   //============== convertPontoParaVirgulaEmValorMonetario =======================
   //ok 07-04-2004  
   public String convertPontoParaVirgulaEmValorMonetario(String strValorMonetario)
   {

     int    intI;                     //: Integer;
     String ansCarac;                 //: AnsiString;
     String ansValorComVirgulas = ""; //: AnsiString;

     // Converter ponto decimal para virgula no valor do lan�amento
     ansValorComVirgulas = "";
     strValorMonetario = strValorMonetario.trim();

     for(intI = 0; intI < strValorMonetario.length(); intI++) 
     {
        ansCarac = strValorMonetario.substring(intI,intI + 1);
        if(ansCarac.equals(".") ) 
        { 
          ansCarac = ",";
        }
        ansValorComVirgulas = ansValorComVirgulas + ansCarac.substring(0,1);
     }

     return( ansValorComVirgulas);

   }
   //==============
   public String  converterUmaAspaEmDuasAspas(String strTextoAconverter)
   {
//01110
     int    intI;                     
     String ansCarac;                 
     String strsComDuasAspasSimples = ""; 

     // Converter uma aspa simples em duas aspas simples //ponto decimal para virgula no valor do lan�amento
     strsComDuasAspasSimples = "";
     strTextoAconverter = strTextoAconverter.trim();

     for(intI = 0; intI < strTextoAconverter.length(); intI++) 
     {
        ansCarac = strTextoAconverter.substring(intI,intI + 1);
        if(ansCarac.equals("\'") ) 
        { 
          //ansCarac = "\'\'";
          strsComDuasAspasSimples = strsComDuasAspasSimples + "\'\'"; //ansCarac.substring(0,1)
        }
        else
        {
          strsComDuasAspasSimples = strsComDuasAspasSimples + ansCarac.substring(0,1);
        }
     }

     return( strsComDuasAspasSimples);

   }


   //=============== converterDataParaExtenso ===========================
   public String converterDataParaExtenso(String strData)
   {

     String strDataCurta  ; //: AnsiString;  
     String strDataExtensa; //: AnsiString;
     String strDia        ; //: AnsiString;
     String strMesNumero  ; //: AnsiString;
     String strMesExtenso ; //: AnsiString;
     String strAno        ; //: AnsiString;
     int    intErro       ; //: Integer;

     String strDataParaExtenso = "";

     strDia        = "";
     strMesNumero  = "";
     strMesExtenso = "";
     strAno        = "";

     strDataCurta = strData.trim();
     intErro      = 0;
     intErro      = conferirFormatoDeData(strDataCurta);
 
     if(intErro > 0)
     {
       strDataParaExtenso = "-" + intErro; //IntToStr(intErro);
       return strDataParaExtenso;
     }

     strDia        = strDataCurta.substring(0,2);
     strMesNumero  = strDataCurta.substring(3,5);
     strAno        = strDataCurta.substring(6,10);
     strMesExtenso = ConverterMesParaPorExenso(strMesNumero);

     if(strMesExtenso.substring(0,1) == "-")
     {
       strDataParaExtenso = strMesExtenso;
       return(strDataParaExtenso);
     }

     strDataParaExtenso = strDia +
               " de " + strMesExtenso +
               " de " + strAno;

      return(strDataParaExtenso);
   }



   //================ converterMesParaNumerico =========================

   public String converterMesParaNumerico(String strMes)
   {
     String strMesNumerico; //: AnsiString;


     String strMesParaNumerico = "-999";

     strMes = strMes.trim();
     strMes = strMes.toLowerCase();

     //.....................................
     if( strMes.substring(3,4) == "�")
     {
       strMes = strMes.substring(0,3) + "�" + strMes.substring(4, strMes.length() - 1);
     }
     //.....................................

     strMesNumerico = "";

     if( strMes.equals("janeiro")  ) { strMesNumerico = "01";}
     if( strMes.equals("fevereiro")) { strMesNumerico = "02";}
     if( strMes.equals("mar�o")    ) { strMesNumerico = "03";}
     if( strMes.equals("marco")    ) { strMesNumerico = "03";}
     if( strMes.equals("abril")    ) { strMesNumerico = "05";}
     if( strMes.equals("maio")     ) { strMesNumerico = "05";}
     if( strMes.equals("junho")    ) { strMesNumerico = "06";}
     if( strMes.equals("julho")    ) { strMesNumerico = "07";}
     if( strMes.equals("agosto")   ) { strMesNumerico = "08";}
     if( strMes.equals("ag�sto")   ) { strMesNumerico = "08";}
     if( strMes.equals("setembro") ) { strMesNumerico = "09";}
     if( strMes.equals("outubro")  ) { strMesNumerico = "10";}
     if( strMes.equals("novembro") ) { strMesNumerico = "11";}
     if( strMes.equals("dezembro") ) { strMesNumerico = "12";}

     strMesParaNumerico =  strMesNumerico;
     return(strMesParaNumerico);

   }


   //================= ConverterMesParaPorExenso ========================
   // ok 07-04-2004
   public String ConverterMesParaPorExenso(String strMesNumero)
   {
     int intMesNumero; //: Integer;

     String strMesParaPorExenso = "";

     intMesNumero = Integer.parseInt(strMesNumero);

     if (intMesNumero < 1 || intMesNumero > 12) 
     {
        //'328 Os meses v�o de 1 a 12'
        strMesParaPorExenso = "-328";
        return(strMesParaPorExenso);
     }

     switch(intMesNumero) 
     {
       case 1:
         strMesParaPorExenso = "janeiro";
         break;
 
       case 2:
         strMesParaPorExenso = "fevereiro";
         break;

       case 3:
         strMesParaPorExenso = "mar�o";
         break;

       case 4:
         strMesParaPorExenso = "abril";
         break;

       case 5:
         strMesParaPorExenso = "maio";
         break;

       case 6:
         strMesParaPorExenso = "junho";
         break;

       case 7:
         strMesParaPorExenso = "julho";
         break;

       case 8:
         strMesParaPorExenso = "agosto" ;
         break;

       case 9:
         strMesParaPorExenso = "setembro";
         break;

       case 10:
         strMesParaPorExenso = "outubro";
         break;

       case 11:
         strMesParaPorExenso = "novembro";
         break;

       case 12:
         strMesParaPorExenso = "dezembro";
         break;
     } //switch

      return(strMesParaPorExenso);
   }


   //===========================================================
   public String converterDataJavaParaDDMMAAAA(String strDataJava, String strSeparador)
   {
    System.out.println("UCalamGeral strDataJava " + strDataJava +" strSeparador  " + strSeparador + "<===<<");   
       
     String strDataDDMMAAA = "";
     String strTrimado     = "";
     strTrimado = strDataJava.trim();
     
     strSeparador = strSeparador.trim(); 

     if(strSeparador.equals("/") == true ||
        strSeparador.equals("-") == true ||
        strSeparador.equals(".") == true)
     {
     }
     else
     {
        strSeparador = "/";
     }

///     strDataDDMMAAA = strTrimado.substring(8) + strSeparador       // "/" 
///                    + strTrimado.substring(5,7) + strSeparador // "/"
///                    + strTrimado.substring(0,4);

     return strDataDDMMAAA;  
   }
   //===========================================================
      //===========================================================
   public String converterDataJavaParaAAAAMMDDseparadorHifen(String strDataJava, String strSeparador)
   {
    System.out.println("UCalamGeral strDataJava " + strDataJava +" strSeparador  " + strSeparador + "<===<<");   
       
     String strDataAAAADDMMDD = "";
     String strTrimado     = "";
     strTrimado = strDataJava.trim();
     
     strSeparador = strSeparador.trim(); 

     if(strSeparador.equals("/") == true ||
        strSeparador.equals("-") == true ||
        strSeparador.equals(".") == true)
     {
     }
     else
     {
        strSeparador = "/";
     }

     strSeparador = "-";
     strDataAAAADDMMDD = strTrimado.substring(0,4) + strSeparador       // "/" 
                    + strTrimado.substring(5,7) + strSeparador // "/"
                    + strTrimado.substring(8);

     return strDataAAAADDMMDD;  
   }
   //===========================================================

  //odddo
   public String conferirDataPorExtenso(String strDataPorExtenso)
   {
     int    intStatus          = 0  ; // : Integer;
     String strCarac           = "" ; // : AnsiString;
     String strToken           = "" ; // : AnsiString;
     String strDia             = "" ; // : AnsiString;
     String strMes             = "" ; // : AnsiString;
     String strAno             = "" ; // : AnsiString;
     int    intLen             = 0  ; // : Integer;
     int    intI               = 0  ; // : Integer;
     String strDataAuxiliar    = "" ; // : AnsiString;
     int    intErro            = 0  ; // : Integer;
     int    intErro1           = 0  ; // : Integer;
     int    intErro2           = 0  ; // : Integer;
     String strRetornado       = "" ; // : AnsiString;
     String strDataExtenso     = "" ; // : AnsiString;
     String strDataCurta       = "" ; // : AnsiString;
     String strDataCurta8      = "" ; // : AnsiString;
     String strDataSoNumeros   = "" ; // : AnsiString;
     String confDataPorExtenso = "" ;

     
     //############################## Primeira Parte #############################
     strDataExtenso   = strDataPorExtenso.trim();
     strDataCurta     = strDataExtenso.substring(0, 9);
     strDataCurta8    = strDataExtenso.substring(0, 7);
     strDataSoNumeros = strDataExtenso.substring(0, 5);

     if(strDataExtenso.length() < 6)
     { 
        confDataPorExtenso = "-Muitocurto";
        return confDataPorExtenso; 
     }
     if(strDataExtenso.substring(0, 1).equals("-"))
     { 
        confDataPorExtenso = "-ComecouComSinalNegativo";
        return confDataPorExtenso; 
     }

     //-------------------------- Testar DataSoNumeros ----------------------
     intErro = 0;  strRetornado = ""; intErro1 = 0;
     intErro = conferirNumeroInteiro(strDataSoNumeros.trim() );
 
     if(intErro > 0)
     {
        // ???????????
     }
     else
     {
       strRetornado = ajeitarData(strDataSoNumeros.trim());
       intErro1     = conferirFormatoDeData(strRetornado.trim());
       if(intErro1 > 0)
       {
         // ????????????????????
       }
       else
       {
         strDataExtenso = converterDataParaExtenso(strRetornado.trim());
         if(strDataExtenso.substring(0,1).equals("-"))
         {
            //???????????????????
         }
         else
         {
           confDataPorExtenso = strDataExtenso;
           return(confDataPorExtenso);
         }
       }
     }   // fim strDataSoNumeros

     //----------------------- Testar strDataCurta ---------------------------
     intErro = 0;  strRetornado = ""; intErro1 = 0;
     strRetornado = strDataCurta.trim();
     intErro1     = conferirFormatoDeData(strRetornado.trim());
     if(intErro1 > 0)
     {
     }
     else
     {
         strDataExtenso = converterDataParaExtenso(strRetornado.trim()); 
         if(strDataExtenso.substring(0,1).equals("-"))
         {
         }
         else
         {
           confDataPorExtenso = strDataExtenso;
           return confDataPorExtenso;
         }
     }   // Fim strDataCursta

     //-------------------------- Testar strDataCurta8 -----------------------
     intErro = 0;  strRetornado = ""; intErro1 = 0;
     strRetornado = ajeitarData(strDataCurta8.trim());
     intErro1     = conferirFormatoDeData(strRetornado.trim());
     if(intErro1 > 0)
     {
     }
     else
     {
       strDataExtenso = converterDataParaExtenso(strRetornado.trim());
       if(strDataExtenso.substring(0,1).equals("-") )
       {
       }
       else
       {
         confDataPorExtenso = strDataExtenso;
         return(confDataPorExtenso);
       }
     }   // strDataCurta8
     //------------------------------------------------------
     //======================= FIM DATA POR EXTENSO ==============================
System.out.println("UCalamGeral 1 " + strDataPorExtenso);
     //############################### Segunda Parte #############################
     strDataAuxiliar = strDataPorExtenso.trim();
     intLen          = strDataAuxiliar.length();
     intStatus       = 1;


     if(intLen < 17)
     {
        //'324 A menor Data por extenso tem 17 caracteres (1 de maio de 2000)'
        confDataPorExtenso = "-324";
        return confDataPorExtenso;
     }

     strToken = "";
     for(intI = 0; intI < intLen; intI++) //1; intI < intLen; intI++)
     {
       strCarac = strDataAuxiliar.substring( intI, intI + 1);

       switch(intStatus)
       {
         case 1:                  // Primeiro d�gito do Dia
          if( (strCarac.equals("0")) ||
              (strCarac.equals("1")) ||
              (strCarac.equals("2")) ||
              (strCarac.equals("3")) ||
              (strCarac.equals("4")) ||
              (strCarac.equals("5")) ||
              (strCarac.equals("6")) ||
              (strCarac.equals("7")) ||
              (strCarac.equals("8")) ||
              (strCarac.equals("9")) )
          {
            strToken = strToken + strCarac.substring(0,1);
            strDia   = strToken; 
System.out.println("UCalamGeral UCalamGeral 1A: " + strDia );

            intStatus = 2;
          }
          else
          {
           //'325 A Data por extenso come�a com um n�mero'
            confDataPorExtenso = "-325";
            return(confDataPorExtenso);
          }
          break;
              
        case 2:                     //Segundo d�gito do Dia
System.out.println("UCalamGeral UCalamGeral case2: |" + strCarac + "|");
        if(   (strCarac.equals("0")) ||
              (strCarac.equals("1")) ||
              (strCarac.equals("2")) ||
              (strCarac.equals("3")) ||
              (strCarac.equals("4")) ||
              (strCarac.equals("5")) ||
              (strCarac.equals("6")) ||
              (strCarac.equals("7")) ||
              (strCarac.equals("8")) ||
              (strCarac.equals("9")) )
          {
            strToken  = strToken + strCarac.substring(0,1);
            strDia    = strToken; 
//System.out.println("UCalamGeral 1B: " + strDia );
            strToken  = "";
            intStatus = 21;
          }
          else
          {
            if(strCarac.equals(" ")) //#32))
            {
              intStatus = 3;
            }
            else
            {
              //'326 O dia de uma Data por extenso � constituido por dois n�meros';
              confDataPorExtenso = "-326";
              return confDataPorExtenso;
            }
          }
          break; 
 
      case 21:
        if(strCarac.equals(" ")) //#32) )
        {
           intStatus = 3;
        }
        else
        {
          //'330'
          confDataPorExtenso = "-1"; //330';
          return confDataPorExtenso;
        }
        break;

     case 3:             // um ou mais espa�os
        if(strCarac.equals(" ")) //#32))
        {
           intStatus = 3;
        }
        else
        {
          if (strCarac.equals("d") || strCarac.equals("D") )
          {
            strToken  = strCarac.substring(0,1);
            intStatus = 4;
          }
          else
          {
            //'327 Na Data por extenso, ap�s o dia vem um espa�o em branco'
            confDataPorExtenso = "-327";
            return(confDataPorExtenso);
          }
        }
        break;

     case 4:             // letra 'e'
        if( strCarac.equals("e") ||    //PAROU AQUI
            strCarac.equals("E") )
        {
           strToken  = strToken + strCarac.substring(0,1);
           strToken  = "";
           intStatus = 5;
        }
        else
        {
          //'329 Na Data por extenso, depois da preposi��o "de", do dia, mes, a ano,  deve vir um espa�o em branco'
          //'330 Erro no preenchimento da Data por extenso'
          confDataPorExtenso = "-2"; //330';
          return(confDataPorExtenso);
        }
        break;

     case 5:             // Primeiro espa�o
       if(strCarac.equals(" ")) //#32) )
        {
          intStatus = 51;
        }
        else
        {
          //'330 Erro no preenchimento da Data por extenso'
          confDataPorExtenso = "-3"; //330';
          return(confDataPorExtenso);
        }
        break;

     case 51:            // Mais espa�os
        if(strCarac.equals(" ")) //#32))
        {
          intStatus = 51;
        }
        else
        {     //um caractere a-z
          if(verificarSeCaractereAZaz(strCarac) == true )
          {
             strToken  = strToken + strCarac.substring(0,1);
             intStatus = 6;
          }
          else
          {
            //'330 Erro no preenchimento da Data por extenso'
            confDataPorExtenso = "-4"; //330';
            return(confDataPorExtenso);
          }
        }
        break;

     case 6:             // um ou mais caracteres de a-z
        if(strCarac.equals(" ")) //#32))
        {
          strMes    = strToken;
          if( conferirNomeDoMes(strMes) == false )
          {    //xuxu
            //'330 Erro no preenchimento da Data por extenso'
            confDataPorExtenso = "-5"; //330';
            return(confDataPorExtenso);
          }
          strToken  = "";
          intStatus = 7;
        }
        else
        {     //um caractere a-z
          if(verificarSeCaractereAZazExtend(strCarac) == true )
          {
             strToken  = strToken + strCarac.substring(0,1);
             intStatus = 6;
          }
          else
          {
            //'330 Erro no preenchimento da Data por extenso'
            confDataPorExtenso = "-6"; //330';
            return(confDataPorExtenso);
          }
        }
        break;

     case 7:             //
        if(strCarac.equals(" ")) //#32) )
        {
           intStatus = 7;
        }
        else
        {
          //if  VerificarSeCaractereAZaz(strCarac) = true then
          if( strCarac.equals("d") || strCarac.equals("D") )
          {
            strToken  = strCarac;
            intStatus = 8;
          }
          else
          {
            //'327 Na Data por extenso, ap�s o dia vem um espa�o em branco'
            confDataPorExtenso = "-7"; //327';
            return(confDataPorExtenso);
          }
        }
        break;

     case 8:             //
       if( strCarac.equals("e") ||
           strCarac.equals("E") )
        {
           strToken  = strToken + strCarac.substring(0,1);
           strToken  = "";
           intStatus = 9;
        }
        else
        {
          //'330 Erro no preenchimento da Data por extenso'
          confDataPorExtenso = "-8"; //330';
          return confDataPorExtenso;
        }
        break;

     case 9:            // primeiro espaco
        if(strCarac.equals(" ")) //#32) )
        {
           intStatus = 10;
        }
        else
        {
          //'330 Erro no preenchimento da Data por extenso'
          confDataPorExtenso = "-9"; //330';
          return confDataPorExtenso;
        }
        break;

     case 10:            // um ou mais espa�os
        if(strCarac.equals(" ")) //#32))
        {
           intStatus = 10;
        }
        else
        {
          if(verificarSeCaractereENumero(strCarac.trim()) == true )
          {
            strToken  = strToken + strCarac.substring(0,1);
            intStatus = 11;
          }
          else
          {
            //'330 Erro no preenchimento da Data por extenso'
            confDataPorExtenso = "-10"; //330';
            return(confDataPorExtenso);
          }
        }
        break;

     case 11:            // 1 de 4 quatros digitos entre 0-9  strAno
        if(verificarSeCaractereENumero(strCarac.trim()) == true )
        {
            strToken  = strToken + strCarac.substring(0,1);
            intStatus = 12;
        }
        else
        {
            //'330 Erro no preenchimento da Data por extenso'
            confDataPorExtenso = "-11"; //330';
            return(confDataPorExtenso);
        }
        break;

     case 12:
        if(verificarSeCaractereENumero(strCarac.trim()) == true )
        {
            strToken  = strToken + strCarac.substring(0,1);
            intStatus = 13;
        }
        else
        {
            //'330 Erro no preenchimento da Data por extenso'
            confDataPorExtenso = "-12"; //330';
            return(confDataPorExtenso);
        }
        break;


     case  13:
         if(verificarSeCaractereENumero(strCarac.trim()) == true )
         {
            strToken  = strToken + strCarac.substring(0,1);
            strAno    = strToken;
            if(conferirNumeroInteiro(strAno) > 0 )
            {
              confDataPorExtenso = "-13"; //330';
              return(confDataPorExtenso);
            }
              
            if( strDia.length() < 2 )
            {
              strDia = "0" + strDia; //05/11/2003
            }
//System.out.println("UCalamGeral 2: " + strDia + strMes + strAno);
            if(conferirDiaDoMes(strDia, strMes, strAno) == false )
            {
              confDataPorExtenso = "-14"; //330';
              return(confDataPorExtenso);
            }
                  
            confDataPorExtenso = strDia  + " de " + strMes + " de " + strAno;
            intStatus = 14;
         }
         else
         {
            //'330 Erro no preenchimento da Data por extenso'
            confDataPorExtenso = "-15"; //330';
            return(confDataPorExtenso);
         }
         break;

       default: //else  // case
       //'330 Erro no preenchimento da Data por extenso'
       confDataPorExtenso = "-16"; //330';
       break;
 
     } //switch

    //continua:

    } // For

      return(confDataPorExtenso);
   }


   //=================== conferirDiaDoMes =============================

   public boolean conferirDiaDoMes(String strDia, String strMes, String strAno)
   {

     String strMesNumerico; // AnsiString;
     String strData       ; // AnsiString;

     boolean confDiaDoMes = false;

     //if( conferirNumeroInteiro(strDia) > 0)
     if(verSeStringSoTemNumeros(strDia) == false)
     {
       confDiaDoMes = false;
       return(confDiaDoMes);
     }
     strMesNumerico = converterMesParaNumerico(strMes);

     if(strMesNumerico.equals("-999") )
     {
       confDiaDoMes = false;
       return(confDiaDoMes);
     }
     if(conferirNumeroInteiro(strAno) > 0)
     {
       confDiaDoMes = false;
       return(confDiaDoMes);
     }

     strData = strDia.trim() + "." + strMesNumerico.trim() + "." + strAno.trim();
     if(conferirFormatoDeData(strData) > 1)
     {
       confDiaDoMes = false;
       return(confDiaDoMes);
     }
     confDiaDoMes = true;

     return(confDiaDoMes);
   }


   //================ conferirNomeDoMes =====================

   public boolean conferirNomeDoMes(String strMes)
   {

    boolean confNomeDoMes = false;
    strMes = strMes.toLowerCase();
    strMes = strMes.trim();

    //.....................................
    if(strMes.substring(3,4).equals("�") )
    {
      strMes = strMes.substring(0,2) + "�" + strMes.substring(3, strMes.length() - 4);
    }
    //.....................................

    if(strMes.equals("janeiro")   ||
       strMes.equals("fevereiro") ||
       strMes.equals("mar�o")     || strMes.equals("marco")  ||
       strMes.equals("abril")     ||
       strMes.equals("maio")      ||
       strMes.equals("junho")     ||
       strMes.equals("julho")     ||
       strMes.equals("agosto")    || strMes.equals("ag�sto") ||
       strMes.equals("setembro")  ||
       strMes.equals("outubro")   ||
       strMes.equals("novembro")  ||
       strMes.equals("dezembro") )
    {
      confNomeDoMes = true;
    }
    else
    {
      confNomeDoMes = false;
    }

      return(confNomeDoMes);

  }



   //=============== conferirNumeroInteiro ========================

   public int conferirNumeroInteiro(String ansiNumero)
   {

     String ansCarac; //: AnsiString;
     int    intI;     //:     Integer;
     int    confNumeroInteiro = 0;

     ansiNumero = ansiNumero.trim();
     for(intI = 0; intI < ansiNumero.length(); intI++ )
     {
       ansCarac = ansiNumero.substring(intI,intI + 1);

       if((ansCarac.equals("0")) ||
          (ansCarac.equals("1")) ||
          (ansCarac.equals("2")) ||
          (ansCarac.equals("3")) ||
          (ansCarac.equals("4")) ||
          (ansCarac.equals("5")) ||
          (ansCarac.equals("6")) ||
          (ansCarac.equals("7")) ||
          (ansCarac.equals("8")) ||
          (ansCarac.equals("9")) )
       {
       }  
       else
       {
         //ShowMessage('Erro 317: Apenas numeros de 0 a 9 ');
         confNumeroInteiro = 317;
         return confNumeroInteiro;
       }
     }
     return confNumeroInteiro;

   }


   //---------------------- conferirFormatoDeData -----------------------------------

   public int conferirFormatoDeData(String ansData)
   {
     String ansDia              ; //:  AnsiString;
     String ansMes              ; //:  AnsiString;
     String ansAno              ; //:  AnsiString;
     String ansDataSemBarra     ; //: AnsiString;
     int    intI                ; //:    Integer;
     String ansCarac            ; //: AnsiString;
     int    intAno              ; //:  Integer;
     int    intUltimDiaFevereiro; //: Integer;

     //{$IFDEF LINUX}
     //   strBarraOuTraco := '-';
     //{$ENDIF}
     //{$IFDEF WIN32}
       strBarraOuTraco = "-";  //"."; //"/"; 07.09.2004
     //{$ENDIF}


      int ConferirFormatoDeDataRetorna = 0;
      ansData = ansData.trim();
  System.out.println("UCalamGeral  " + ansData);
      if( ansData.length() != 10)
      {
        //ShowMessage('A data tem que ter 10 caracteres');
        return ConferirFormatoDeDataRetorna = 300;
      }
                         //3,4
     //if( ansData.substring(2,3).equals(strBarraOuTraco.substring(0,1)) == false)   //!= strBarraOuTraco.substring(0,1) )
     if( ansData.substring(4,5).equals(strBarraOuTraco.substring(0,1)) == false)   //2022
     {
       //ShowMessage('O terceiro caractere tem que ser a barra normal / ');
       ConferirFormatoDeDataRetorna = 301;
     }
        System.out.println("UCalamGeral 302 " + ansData.substring(5,6) + " : " + strBarraOuTraco.substring(0,1));                         //6,7
     //if( ansData.substring(5,6).equals(strBarraOuTraco.substring(0,1)) == false)   // != strBarraOuTraco.substring(0,1))
     if( ansData.substring(7,8).equals(strBarraOuTraco.substring(0,1)) == false)   //2022
     {
       //ShowMessage('O sexto caractere tem que ser a barra normal / ');
       ConferirFormatoDeDataRetorna = 302;
     }

     //ansDataSemBarra = ansData.substring(0,2) + ansData.substring(3,5) + ansData.substring(6,10);
     ///ansDataSemBarra = ansData.substring(8,10) + ansData.substring(5,7) + ansData.substring(0,4);
     ansDataSemBarra = ansData.replace("-", "");
    for(intI = 0;intI < ansDataSemBarra.length(); intI++)   
     {
       ansCarac = ansDataSemBarra.substring(intI,intI + 1);
       //System.out.println(ansCarac.substring(0,1));
       if( (ansCarac.substring(0,1).equals("0") ) || 
           (ansCarac.substring(0,1).equals("1") ) || 
           (ansCarac.substring(0,1).equals("2") ) || 
           (ansCarac.substring(0,1).equals("3") ) || 
           (ansCarac.substring(0,1).equals("4") ) || 
           (ansCarac.substring(0,1).equals("5") ) || 
           (ansCarac.substring(0,1).equals("6") ) || 
           (ansCarac.substring(0,1).equals("7") ) || 
           (ansCarac.substring(0,1).equals("8") ) || 
           (ansCarac.substring(0,1).equals("9") ) ) 
       {
       }
       else
       {
         //ShowMessage('Apenas numeros de 0 a 9 e barras s�o permitidas na data');
          return ConferirFormatoDeDataRetorna = 303;
       }
     }

     ansDia = ansData.substring(0,2);  //g(8,10); //
     ansMes = ansData.substring(3,5); //(5,7); //
     ansAno = ansData.substring(6,10);//(0,4); //
     //ansDia = ansData.substring(8,10); //(0,2);
     //ansMes = ansData.substring(5,7); //(3,5);
     ansAno = ansData.substring(0,4); //(6,10);
     System.out.println("\n>============================================>UCalamGeral ansAno " + ansData);     
     intAno = Integer.parseInt(ansAno);

    switch( Integer.parseInt(ansMes) )
    {
       case 1: //janeiro
           if( Integer.parseInt(ansDia) < 1 || Integer.parseInt(ansDia) > 31)
           {
             //ShowMessage('Janeiro tem 31 dias');
             return ConferirFormatoDeDataRetorna = 304;
           }  
           break; 

       case 2: //Fevereiro          Ver caso do ano bisexto
             //.......................... ver se ano � bisexto ...............
             if (intAno % 4 == 0)
             {
               intUltimDiaFevereiro = 29;
             }
             else
             {
               intUltimDiaFevereiro = 28;
             }
             //...............................................................
             if (Integer.parseInt(ansDia) < 1 || Integer.parseInt(ansDia) > intUltimDiaFevereiro) 
             {
                //ShowMessage('Fevereiro tem ' + IntToStr(intUltimDiaFevereiro) + ' dias');
                if( intUltimDiaFevereiro == 28)
                {
                  return ConferirFormatoDeDataRetorna = 318;
                }
                else
                {
                   if( intUltimDiaFevereiro == 29)
                   {
                     return ConferirFormatoDeDataRetorna = 319;
                   }
                   else
                   {                   
                     return ConferirFormatoDeDataRetorna = 305;
                   }
                }
             
             }
             //return ConferirFormatoDeDataRetorna;
             break;

        case 3: //mar�o
           if (Integer.parseInt(ansDia) < 1 || Integer.parseInt(ansDia) > 31 )
           {
              //ShowMessage('Mar�o tem 31 dias');
              return ConferirFormatoDeDataRetorna = 306;
           }
           break;

        case 4: //abril
           if (Integer.parseInt(ansDia) < 1 || Integer.parseInt(ansDia) > 30)
           {
              //ShowMessage('Abril tem 30 dias');
              return ConferirFormatoDeDataRetorna = 307;
           }
           break;

        case 5: //maio
           if (Integer.parseInt(ansDia) < 1 || Integer.parseInt(ansDia) > 31) 
           {
              //ShowMessage('Maio tem 31 dias');
              return ConferirFormatoDeDataRetorna = 308;
           }
           break;

        case 6: //junho
           if (Integer.parseInt(ansDia) < 1 || Integer.parseInt(ansDia) > 30)
           {
              //ShowMessage('Junho tem 30 dias');
              return ConferirFormatoDeDataRetorna = 309;
           }
           break;

        case 7: //julho
           if (Integer.parseInt(ansDia) < 1 || Integer.parseInt(ansDia) > 31)
           {
              //ShowMessage('Julho tem 31 dias');
              return ConferirFormatoDeDataRetorna = 310;
           }
           break;  

        case 8: //agosto
           if (Integer.parseInt(ansDia) < 1 || Integer.parseInt(ansDia) > 31)
           {
              //ShowMessage('Agosto tem 31 dias');
              return ConferirFormatoDeDataRetorna = 311;
           }
           break;

        case 9: //setembro
           if (Integer.parseInt(ansDia) < 1 || Integer.parseInt(ansDia) > 30)
           {
              //ShowMessage('setembro tem 30 dias');
              return ConferirFormatoDeDataRetorna = 312;
           }
           break;

       case 10: //outubro
           if (Integer.parseInt(ansDia) < 1 || Integer.parseInt(ansDia) > 31) 
           {
              //ShowMessage('Outubro tem 31 dias');
              return ConferirFormatoDeDataRetorna = 313;
           }
           break;  

       case 11: //novembro
           if (Integer.parseInt(ansDia) < 1 || Integer.parseInt(ansDia) > 30)
           {
              //ShowMessage('Novembro tem 30 dias');
              return ConferirFormatoDeDataRetorna = 314;
           }
           break;

       case 12: //dezembro
           if (Integer.parseInt(ansDia) < 1 || Integer.parseInt(ansDia) > 31)
           {
              //ShowMessage('Dezembro tem 31 dias');
              return ConferirFormatoDeDataRetorna = 315;
           }
           break;
       default:    
            //ShowMessage('Os meses v�o de 01 a 12');
            return ConferirFormatoDeDataRetorna = 316;

     } //switch end;


     return ConferirFormatoDeDataRetorna;
   }



   //================= conferirValorMonetario =======================

   public int conferirValorMonetario(String ansiValorMonetario)
   {

     int    intI             ; //: Integer;
     String ansCarac         ; //: AnsiString;
     int    intContaPonto    ; //: Integer;
     int    intContaVirgula  ; //: Integer;
     int    intPosicaoDecimal; //: Integer;
     int    confValorMonetario = 0;

     intPosicaoDecimal  = 0;
     ansiValorMonetario = ansiValorMonetario.trim();

     intContaPonto   = 0;
     intContaVirgula = 0;
   System.out.println("UCalamGeral ConferirValorMonetario: " + ansiValorMonetario); //29.12.2004
     for(intI = 0; intI < ansiValorMonetario.length(); intI++)
     {
       ansCarac = ansiValorMonetario.substring(intI,intI + 1);
       if(ansCarac.equals("0") ||
          ansCarac.equals("1") ||
          ansCarac.equals("2") ||
          ansCarac.equals("3") ||
          ansCarac.equals("4") ||
          ansCarac.equals("5") ||
          ansCarac.equals("6") ||
          ansCarac.equals("7") ||
          ansCarac.equals("8") ||
          ansCarac.equals("9") ||
          ansCarac.equals(".") ||
          ansCarac.equals(",") )
       {
          if( ansCarac.equals(".") ) { intContaPonto   = intContaPonto   + 1;}
          if( ansCarac.equals(",") ) { intContaVirgula = intContaVirgula + 1;}
       }
       else
       {
          //ShowMessage('Apenas numeros de 0 a 9 e um ponto ou v�rgula decimais');
          confValorMonetario = 19;
          return confValorMonetario;
       }  // fim if
     } // fim for
 
     if (intContaPonto + intContaVirgula > 1 )
     {
       //ShowMessage('Apenas um ponto ou v�rgula decimal � permitido');
       confValorMonetario = 20;
       return(confValorMonetario);
     }
 
     for(intI = 0; intI < ansiValorMonetario.length(); intI++)
     {
       ansCarac = ansiValorMonetario.substring(intI,intI + 1);
       if (ansCarac.equals(".") || ansCarac.equals(",") )
       {
         intPosicaoDecimal = intI;
       }
     }
System.out.println("calamgeral: length = " + ansiValorMonetario.length() + " PosicaoDecimal = " + intPosicaoDecimal);
     if (((ansiValorMonetario.length() - 1) - intPosicaoDecimal) > 2  && intPosicaoDecimal > 0)
     {
       //ShowMessage('Apenas duas casas decimais depois do ponto ou v�rgula decimal s�o permitidas');
       //'21. Apenas duas casas decimais depois do ponto ou v�rgula decimal s�o permitidas';
       confValorMonetario = 21;
       return(confValorMonetario);
     }

      return(confValorMonetario);
   }


   //================ converterStringParaDataAmericana ====================================
   //ok
   public String converterStringParaDataAmericana(String strDataBrasileira)
   {

     String convStringParaDataAmericana = "";         
     String strDataAuxiliar                 ; //: AnsiString;
     String strDataUS                       ; //: AnsiString;

     strDataAuxiliar = "";
     strDataAuxiliar = strDataBrasileira.substring(3,6) + strDataBrasileira.substring(0,3) + strDataBrasileira.substring(6,10);
     strDataUS       = strDataAuxiliar;
     convStringParaDataAmericana = strDataUS;
     return(convStringParaDataAmericana);
   }

   //================ converterStringParaDataEscapeJDBC ====================================
   //
   public String converterStringParaDataEscapeJDBC(String strDataEscapeODBC)
   {

     String convStringParaDataEscapeODBC = "";         
     String strDataAuxiliar                 ; //: AnsiString;
     String strDataEscapeJDBC               ; //: AnsiString;

     strDataAuxiliar   = "";
     strDataAuxiliar   = strDataEscapeODBC.substring(6,10) + "-" + strDataEscapeODBC.substring(3,5) + "-" + strDataEscapeODBC.substring(0,2);
     strDataEscapeJDBC = strDataAuxiliar;
     convStringParaDataEscapeODBC = strDataEscapeJDBC;
     return(convStringParaDataEscapeODBC);
   }


  //==================== verificarSeDataEmOrdemCrescente =============================
  // OK
  public int verificarSeDataEmOrdemCrescente(String strDataMenor, String strDataMaior)
  {

    int intDataMenor;
    int intDataMaior;

    strDataMenor = strDataMenor.trim();
    strDataMaior = strDataMaior.trim();

    //strDataMenor = strDataMenor.substring(6,10) + strDataMenor.substring(3,5) + strDataMenor.substring(0,2); 
    //strDataMaior = strDataMaior.substring(6,10) + strDataMaior.substring(3,5) + strDataMaior.substring(0,2); 
    strDataMenor = strDataMenor.substring(0,4) + strDataMenor.substring(5,7) + strDataMenor.substring(8,10); 
    strDataMaior = strDataMaior.substring(0,4) + strDataMaior.substring(5,7) + strDataMaior.substring(8,10); 
    
    int verifSeDataEmOrdemCrescente = 0;

    intDataMenor = Integer.parseInt(strDataMenor);
    intDataMaior = Integer.parseInt(strDataMaior);
    if( intDataMenor > intDataMaior )
    {
      //'22. Inversao na ordem das datas - a que deveria ser anterior, eh posterior aa outra data';
      verifSeDataEmOrdemCrescente = 22;
    }
System.out.println("UCalamGeral verifSeDataEmOrdemCrescent  " + verifSeDataEmOrdemCrescente) ;    
    return(verifSeDataEmOrdemCrescente);

   }


   //================== converterVirgulaParaPontoEmValorMonetario ===================
   // OK
   public String converterVirgulaParaPontoEmValorMonetario(String strValorMonetario)
   {

     int    intI;
     String ansCarac;
     String ansValorComPontos;
     String convVirgulaParaPontoEmValorMonetario;

     // Converter virgula decimal para ponto no valor do lan�amento
     convVirgulaParaPontoEmValorMonetario =  strValorMonetario.trim();

     ansValorComPontos = "";
     strValorMonetario = strValorMonetario.trim();

     for(intI = 0; intI < strValorMonetario.length() ; intI++)
     {
        ansCarac = strValorMonetario.substring(intI, intI + 1);
        if(ansCarac.equals(",") ) {ansCarac = ".";}
        ansValorComPontos = ansValorComPontos + ansCarac;
     }
     convVirgulaParaPontoEmValorMonetario = ansValorComPontos;

     return(convVirgulaParaPontoEmValorMonetario);

   }
   //================= converterVirgulaParaPontoEmValorMonetarioExcluindoPontosSeparadores ===
   public String  converterVirgulaParaPontoEmValorMonetarioExcluindoPontosSeparadores(String strValorMonetario)
   {

     int    intI;
     String ansCarac;
     String ansValorComPontos;
     String convVirgulaParaPontoEmValorMonetario;

     // Converter virgula decimal para ponto no valor do lan�amento
     convVirgulaParaPontoEmValorMonetario =  strValorMonetario.trim();

     ansValorComPontos = "";
     strValorMonetario = strValorMonetario.trim();

     for(intI = 0; intI < strValorMonetario.length() ; intI++)
     {
        ansCarac = strValorMonetario.substring(intI, intI + 1);
        if(ansCarac.equals(".") ) {ansCarac = "";}
        ansValorComPontos = ansValorComPontos + ansCarac;
     }
     strValorMonetario = ansValorComPontos;

     ansValorComPontos = "";
     for(intI = 0; intI < strValorMonetario.length() ; intI++)
     {
        ansCarac = strValorMonetario.substring(intI, intI + 1);
        if(ansCarac.equals(",") ) {ansCarac = ".";}
        ansValorComPontos = ansValorComPontos + ansCarac;
     }

     convVirgulaParaPontoEmValorMonetario = ansValorComPontos;

     return(convVirgulaParaPontoEmValorMonetario);

   }



   //================ criarTextoTimeStamp ===================
   //tatoo
   public String criarTextoTimeStamp()
   {

     String strDataHora;
     String strNovaDataHora;
     int    intI;
     String strCarac;
     String strCriarTextoTimeStamp = "";
     
     Date date = new Date();     
     strDataHora = date.toString();

     strNovaDataHora = "";
     //strDataHora     = DateTimeToStr(Now);

     for(intI = 0; intI < strDataHora.length();intI++ )
     {
       strCarac = strDataHora.substring(intI, intI + 1);
       if (strCarac.equals(strBarraOuTraco) || strCarac.equals(":") ) { strCarac = "_";}
       if (strCarac.equals(" ")  ) {strCarac = "-";}
       strNovaDataHora = strNovaDataHora + strCarac;
     }

     strCriarTextoTimeStamp = strNovaDataHora;
     return(strCriarTextoTimeStamp);

   }
//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
  //-------------------------------------------------------
   public void leArquivoIni() throws IOException
   {
     BufferedReader br = new BufferedReader(new FileReader(nomeArq));
     caminhoBD         = br.readLine();
     nomeServidor      = br.readLine();
     System.out.println("UCalamGeral  " + caminhoBD);
     System.out.println("UCalamGeral  " + nomeServidor);
     br.close();
   }

//-----------------------------------------

  public Connection estabelecerConexao() throws SQLException, ClassNotFoundException
  {
   try
   {
     this.leArquivoIni();
   }
   catch(IOException ioe)
   {
     System.out.println("UCalamGeral Erro com LerArquivoIni");
   }
   //.......................................

   try
   {
     Class.forName("UCalamGeral org.firebirdsql.jdbc.FBDriver");
     conn = DriverManager.getConnection("jdbc:firebirdsql:" + nomeServidor + "/3050:" + caminhoBD  , "SYSDBA", "masterkey");
   }
   catch(Exception e)
   {
     System.out.println("UCalamGeral Erro com estabelecerConexao");
     conn = null;
     e.printStackTrace();
   }
   
   return conn;

 }



//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
   //================== estofarTexto =============================
   public String estofarTexto(String strTextoInicial,
                              String strEstofo,
                              int    intTamanhoMaximo,
                              String strLado)
   {
     int    intLenTextoInicial ; //: Integer;
     String strEstofamento     ; //: AnsiString;
     int    intI               ; //: Integer;
     String strCarac           ; //: AnsiString;
     String strEstofarTexto = "";

     String EstofarTextoRetorna = "";

     if(strEstofo.equals("") ) // = '' then 
     {
       strEstofo = " ";
     }

     if (intTamanhoMaximo < 1 || intTamanhoMaximo > 132) 
     {
       //'26. O Texto total ap�s estofado tem que ficar entre 1 e 132 caracteres')
       return EstofarTextoRetorna = "26 Erro";
     }

     if (strLado.equals("A") || strLado.equals("a") || strLado.equals("D") || strLado.equals("d") )
     {
      //
     }
     else
     {
       //'27. strLado pode term apenas os valores A de Antes, ou D de Depois'
       return EstofarTextoRetorna = "27 Erro";
     }

    intLenTextoInicial = strTextoInicial.length();

    if (intLenTextoInicial < 1 || intLenTextoInicial > 132)
    {
      //'28. O Texto a estofar deve ter um comprimento entre 1 e 132 caracteres'
      return EstofarTextoRetorna = "28 Erro";
    }

    if( intLenTextoInicial > intTamanhoMaximo)
    {
       //'29. O TextoInicial tem comprimento maior do que o texto final apos o estofamento'
       return EstofarTextoRetorna = "26 Erro";
    }

    strEstofamento = "";         //StringOfChar('A', 10);

    //charEstofo := ' ';

    //if Trim(strEstofo) = '#' then charEstofo := '#';
    //if Trim(strEstofo) = '$' then charEstofo := '$';
    //if Trim(strEstofo) = '%' then charEstofo := '%';
    //if Trim(strEstofo) = '^' then charEstofo := '^';
    //if Trim(strEstofo) = '&' then charEstofo := '&';
    //if Trim(strEstofo) = '!' then charEstofo := '!';
    //if Trim(strEstofo) = '~' then charEstofo := '~';
    //if Trim(strEstofo) = '*' then charEstofo := '*';
    //if Trim(strEstofo) = '-' then charEstofo := '-';

    //if Trim(strEstofo) = '_' then charEstofo := '_';
    //if Trim(strEstofo) = '+' then charEstofo := '+';
    //if Trim(strEstofo) = '=' then charEstofo := '=';
    //if Trim(strEstofo) = '|' then charEstofo := '|';
    //if Trim(strEstofo) = '[' then charEstofo := '[';
    //if Trim(strEstofo) = ']' then charEstofo := ']';
    //if Trim(strEstofo) = '{' then charEstofo := '{';
    //if Trim(strEstofo) = '}' then charEstofo := '}';
    //if Trim(strEstofo) = ':' then charEstofo := ':';

    //if Trim(strEstofo) = ';' then charEstofo := ';';
    //if Trim(strEstofo) = '"' then charEstofo := '"';
    //if Trim(strEstofo) = '''' then charEstofo := '''';
    //if Trim(strEstofo) = '<' then charEstofo := '<';
    //if Trim(strEstofo) = '>' then charEstofo := '>';
    //if Trim(strEstofo) = ',' then charEstofo := ',';
    //if Trim(strEstofo) = '.' then charEstofo := '.';

    //if Trim(strEstofo) = '?' then charEstofo := '?';
    //if Trim(strEstofo) = '/' then charEstofo := '/';

//    strEstofamento := StringOfChar(charEstofo, intTamanhoMaximo - intLenTextoInicial);

    //strEstofo = strEstofo.trim();

    for(int intK = 1; intK <= (intTamanhoMaximo - intLenTextoInicial); intK++)
    {
       strEstofamento += strEstofo.substring(0,1);
    }

    if  (strLado.equals("A") || strLado.equals("a") )
    {
      EstofarTextoRetorna = strEstofamento + strTextoInicial;
    }
    else
    {
      EstofarTextoRetorna = strTextoInicial + strEstofamento;
    }

    return(EstofarTextoRetorna);    


      //return("Susbstituir");
  }



   //===================== stringDeCaracteres ==============================

   public String stringDeCaracteres(String strEstofo, int intTamanho)
   {
     String strEstofamento = "";

     if(strEstofo.equals(""))
     {
       strEstofo = " ";
     }
     if(intTamanho < 0)
     {
       intTamanho = 1;
     }

 
     for(int intK = 1; intK <= intTamanho; intK++)
     {
       strEstofamento += strEstofo.substring(0,1);
     }      
     return strEstofamento;
   }

   //========================================================
   public String textoDeErro(int intCodErro)
   {

     // Erros proprios de lan�amentos tem codigo 4xx
      String textoDeErroRetorno = "";

      switch(intCodErro)
      {
       case   0:  textoDeErroRetorno = "0. Resultado Esperado"; break;
       case   1:  textoDeErroRetorno = "1. A mascara, ou o codigo contabil, nao pode come�ar com um ponto"; break;
       case   2:  textoDeErroRetorno = "2. A mascara, ou o codigo contabil, nao pode terminar com um ponto"; break;
       case   3:  textoDeErroRetorno = "3. O comprimento da Mascara, ou o codigo contabil, nao pode ser maior que 20 caracteres"; break;
       case   4:  textoDeErroRetorno = "4. A Mascara, ou o codigo contabil, tem que ter, no minimo, cinco caracteres R.T.A"; break;
       case   5:  textoDeErroRetorno = "5. Nao pode haver dois pontos consecutivos"; break;
       case   6:  textoDeErroRetorno = "6. Apenas as letras  R(Raiz), T (Titulo), A (Analitica) s�o permitidos na Mascara  ou no Tipo de Conta"; break;
       case   7:  textoDeErroRetorno = "7. Apenas digitos de 1 a 9 e Pontos sao permitidos no codigo contabil"; break;
       case   8:  textoDeErroRetorno = "8. Aqui, ou o caractere T ou o ponto"; break;
       case   9:  textoDeErroRetorno = "9. O primeiro caractere tem que ser R"; break;
       case  10:  textoDeErroRetorno = "10. O segundo caractere tem que ser um ponto"; break;
       case  11:  textoDeErroRetorno = "11. O Tipo do Codigo Contabil n�o corresponde ao Tipo da Mascara"; break;
       case  12:  textoDeErroRetorno = "12. O Codigo Contabil n�o est� em conformidade com a mascara"; break;
       case  13:  textoDeErroRetorno = "13. Erro na digita��o da data. Use dd/mm/aaaa (exemplo: 01/01/2000)"; break;
       case  14:  textoDeErroRetorno = "14. Data fora do per�odo cont�bil vigente"; break;
       case  15:  textoDeErroRetorno = "15. Data Inicial do Periodo Cont�bil maior que a Data Final do Periodo Cont�bil"; break;
       case  16:  textoDeErroRetorno = "16. Data Inicial maior que Data Final"; break;
       case  17:  textoDeErroRetorno = "17. Campos em branco n�o s�o permitidos"; break;
       case  18:  textoDeErroRetorno = "18. Nao foi encontrado caractere A ou o fim da Mascara"; break;
       case  19:  textoDeErroRetorno = "19. Apenas numeros de 0 a 9 e um ponto ou v�rgula decimais"; break;
       case  20:  textoDeErroRetorno = "20. Apenas um ponto ou v�rgula decimal � permitido"; break;
       case  21:  textoDeErroRetorno = "21. Apenas duas casas decimais depois do ponto ou v�rgula decimal s�o permitidas"; break;
       case  22:  textoDeErroRetorno = "22. Invers�o na ordem das datas - a que deveria ser anterior, � posterior � outra data"; break;
       case  23:  textoDeErroRetorno = "23. MaxLinhas � menor do que 1"; break;
       case  24:  textoDeErroRetorno = "24. MaxLinhas � menor do que 60"; break;
       case  25:  textoDeErroRetorno = "25. Erro Absurdo"; break;
       case  26:  textoDeErroRetorno = "26. O Texto total ap�s estofado tem que ficar entre 1 e 132 caracteres"; break;
       case  27:  textoDeErroRetorno = "27. strLado pode term apenas os valores A de Antes, ou D de Depois"; break;
       case  28:  textoDeErroRetorno = "28. O Texto a estofar deve ter um comprimento entre 1 e 132 caracteres"; break;
       case  29:  textoDeErroRetorno = "29. O TextoInicial tem comprimento maior do que o texto final apos o estofamento"; break;
       case  30:  textoDeErroRetorno = "30. Aqui, o caractere T"; break;
       case  31:  textoDeErroRetorno = "31. A mascara tem que terminar no m�nimo com uma letra A"; break; 
       case  32:  textoDeErroRetorno = "32. Apenas numeros de 0 a 9 s�o permitidos"; break;
       case  33:  textoDeErroRetorno = "33. Ainda nao implementado"; break;
       //..............................................

       //Parametros Fixos
       case  51: textoDeErroRetorno = "51. O Texto do Nome da Empresa est� vazio"; break;
       case  52: textoDeErroRetorno = "52. O Texto do Cep est� vazio"; break;
       case  53: textoDeErroRetorno = "53. O Texto da Cidade est� vazio"; break;
       case  54: textoDeErroRetorno = "54. O Texto do Estado est� vazio"; break;
       case  55: textoDeErroRetorno = "55. O Texto do CNPJ est� vazio"; break;
       case  56: textoDeErroRetorno = "56. O Texto da Inscri��o Estadual est� vazio"; break;
       case  57: textoDeErroRetorno = "57. O Texto da Inscri��o Municipal est� vazio"; break;
       case  58: textoDeErroRetorno = "58. O Texto da Junta Comercial est� vazio"; break;
       case  59: textoDeErroRetorno = "59. Tabela ParametrosFixos: ChangeLog n�o est� vazio"; break;
       case  60: textoDeErroRetorno = "60. A Tabela ParametrosFixos est� vazia"; break;
       case  61: textoDeErroRetorno = "61 Erro ao abrir arquivo de saida ParamFix.txt"; break;


       case  81:  textoDeErroRetorno = "81. Teste 1"; break;
       case  82:  textoDeErroRetorno = "82. Teste 2"; break;
       case  83:  textoDeErroRetorno = "83. Teste 3"; break;
       case  84:  textoDeErroRetorno = "84. Teste 4"; break;
       case  85:  textoDeErroRetorno = "85. Teste 5"; break;
       case  86:  textoDeErroRetorno = "86. Teste 6"; break;

       //,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,,
       // Historicos
      case 100: textoDeErroRetorno = "100 Codigo do Historico nao encontrado"; break;
      case 101: textoDeErroRetorno = "101 O Texto do Historico esta vazio"; break;
      case 102: textoDeErroRetorno = "102 Nao ha texto SQL a executar - Digite o que vai pesquisar"; break;
      case 103: textoDeErroRetorno = "103 A tabela de Historicos esta vazia"; break;
      case 104: textoDeErroRetorno = "104 A tabela de Historicos NAO esta vazia"; break;
      case 105: textoDeErroRetorno = "105 O arquivo Historic.txt anterior foi excluido"; break;
      case 106: textoDeErroRetorno = "106 O Codigo do Historico e sempre maior do que 0 (zero)"; break;
      case 107: textoDeErroRetorno = "107 O Codigo tem que ser um numero inteiro maior do que zero"; break;
      case 108: textoDeErroRetorno = "108 Codigo do Historico nao encontrado com Lookup"; break;
      case 109: textoDeErroRetorno = "109 O Texto esta vazio"; break;
      case 110: textoDeErroRetorno = "110 O Texto nao representa um numero inteiro positivo"; break;
      case 111: textoDeErroRetorno = "111 Erro ao aplicar Apply Updates"; break;
      case 112: textoDeErroRetorno = "112 Faltou digitar o texto ou numero a pesquisar"; break;
      case 113: textoDeErroRetorno = "113 A tabela resultante da Selecao esta vazia"; break;
      case 114: textoDeErroRetorno = "114 Erro na geracao do Relatorio dos Historicos"; break;
      case 115: textoDeErroRetorno = "115 Erro ao abrir arquivo de saida Historic.txt"; break;

      // Plano de contas
      case 200: textoDeErroRetorno = "200 Codigo Reduzido N�O encontrado"; break;
      case 201: textoDeErroRetorno = "201 O C�digo Reduzido � sempre maior do que 0 (zero)"; break;
      case 202: textoDeErroRetorno = "202 O C�digo Reduzido n�o pode ser menor do que zero"; break;
      case 203: textoDeErroRetorno = "203 O C�digo Reduzido tem que ser um n�mero inteiro maior do que zero"; break;
      case 204: textoDeErroRetorno = "204 C�digo Cont�bil N�O encontrado"; break;
      case 205: textoDeErroRetorno = "205 Apenas n�meros s�o permitidos para pesquisar o c�digo reduzido de uma conta"; break;
      case 206: textoDeErroRetorno = "206 A tabela PlanoDeContas est� vazia"; break;
      case 207: textoDeErroRetorno = "207 N�o gravou o zeramento dos campos monet�rios no Plano de Contas"; break;
      case 208: textoDeErroRetorno = "208 PlanoDeContas: ChangeLog n�o est� vazio"; break;
      case 209: textoDeErroRetorno = "209 N�o gravou o saldo inicial d�bito e datas no Plano de Contas"; break;
      case 210: textoDeErroRetorno = "210 Somas n�o s�o iguas no Batimento dos Debitos da Tabela Lancamentos contra a Tabela PlanoDeContas"; break;
      case 211: textoDeErroRetorno = "211 Somas n�o s�o iguas no Batimento dos Creditos da Tabela Lancamentos contra a Tabela PlanoDeContas"; break;
      case 212: textoDeErroRetorno = "212 A Soma do Saldo Inicial Debito � diferente da Soma do Saldo Inicial Credito"; break;
      case 213: textoDeErroRetorno = "213 A Soma Movimento Debito � diferente da Soma Movimento Credito"; break;
      case 214: textoDeErroRetorno = "214 A Soma do Saldo Final Debito � diferente da Soma do Saldo Final Credito"; break;
      case 215: textoDeErroRetorno = "215 � preciso gerar novamente o per�odo, pois houve modifica��es desde a �ltima vez em que o per�odo foi gerado"; break;
      case 216: textoDeErroRetorno = "216 A Conta que se pretende excluir tem Conta subordinada e assim n�o pode ser excluida"; break;
      case 217: textoDeErroRetorno = "217 A Conta encontrada n�o � Conta Anal�tica"; break;
      case 218: textoDeErroRetorno = "218 Nome da Conta para o Codigo Reduzido Pesquisado n�o encontrado"; break;
      case 219: textoDeErroRetorno = "219 Falhou a Filtragem pelas Classes 3 (Despesas) e 4 (Receitos)"; break;
      case 220: textoDeErroRetorno = "220 Erro ao Gerar Cabe�alho"; break;
      case 221: textoDeErroRetorno = "221 Erro ao abrir arquivo de saida PlanCont.txt"; break;
      case 222: textoDeErroRetorno = "222 Erro ao abrir arquivo de saida PlanContSaldos.txt"; break;
      case 223: textoDeErroRetorno = "223 Falhou a apura��o do Grau M�ximo da Tabela PlanoDeContas"; break;      
      case 224: textoDeErroRetorno = "224 Erro ao Testar Somas do Plano de Contas"; break;      
      case 225: textoDeErroRetorno = "225 Erro na obten��o do Tipo da Conta"; break;
      case 226: textoDeErroRetorno = "226 A Conta Anal�tica que se pretende excluir � usada em Lan�amento e assim n�o pode ser excluida"; break;
      case 227: textoDeErroRetorno = "227 Erro desconhecido {:-( na verifica��o da existencia de\nsubcontas ou lan�amentos com a conta"; break;
      case 228: textoDeErroRetorno = "228 O C�digo Cont�bil j� existe"; break;
      case 229: textoDeErroRetorno = "229 O texto do C�digo Contabil est� em branco"; break;
      case 230: textoDeErroRetorno = "230 Apenas os campos saldinicdeb, saldiniccred, movdeb, movcred, saldfindeb e saldfincred\ndo Plano de Contas podem ser somados"; break;

      // Datas
      case 300:  textoDeErroRetorno = "300 A data tem que ter 10 caracteres"; break;
      case 301:  textoDeErroRetorno = "301 O terceiro caractere tem que ser a barra normal / "; break;
      case 302:  textoDeErroRetorno = "302 O sexto caractere tem que ser a barra normal / "; break;
      case 303:  textoDeErroRetorno = "303 Apenas numeros de 0 a 9 e barras s�o permitidas na data"; break;
      case 304:  textoDeErroRetorno = "304 Janeiro tem 31 dias"; break;
      case 305:  textoDeErroRetorno = "305 Fevereiro tem 29 dias nos anos bisextos, e 28 dias nos demais anos"; break;
      case 306:  textoDeErroRetorno = "306 Mar�o tem 31 dias"; break;
      case 307:  textoDeErroRetorno = "307 Abril tem 30 dias"; break;
      case 308:  textoDeErroRetorno = "308 Maio tem 31 dias"; break;
      case 309:  textoDeErroRetorno = "309 Junho tem 30 dias"; break;
      case 310:  textoDeErroRetorno = "310 Julho tem 31 dias"; break;
      case 311:  textoDeErroRetorno = "311 Agosto tem 31 dias"; break;
      case 312:  textoDeErroRetorno = "312 setembro tem 30 dias"; break;
      case 313:  textoDeErroRetorno = "313 Outubro tem 31 dias"; break;
      case 314:  textoDeErroRetorno = "314 Novembro tem 30 dias"; break;
      case 315:  textoDeErroRetorno = "315 Dezembro tem 31 dias"; break;
      case 316:  textoDeErroRetorno = "316 Os meses v�o de 01 a 12"; break;
      case 317:  textoDeErroRetorno = "317 Apenas n�meros de 0 a 9 s�o permitidos"; break;
      case 318:  textoDeErroRetorno = "318 Fevereiro tem 28 dias"; break;
      case 319:  textoDeErroRetorno = "319 Fevereiro tem 29 dias nos anos bisextos"; break;
      case 320:  textoDeErroRetorno = "320 A Data Inicial � anterior ao in�cio do Per�odo Cont�bil"; break;
      case 321:  textoDeErroRetorno = "321 A Data Inicial � posterior ao fim do Per�odo Cont�bil"; break;
      case 322:  textoDeErroRetorno = "322 A Data Final � anterior ao in�cio do Per�odo Cont�bil"; break;
      case 323:  textoDeErroRetorno = "323 A Data Final � posterior ao fim do Per�odo Cont�bil"; break;
      case 324:  textoDeErroRetorno = "324 A menor Data por extenso tem 17 caracteres (1 de maio de 2000)"; break;
      case 325:  textoDeErroRetorno = "325 A Data por extenso come�a com um n�mero"; break;
      case 326:  textoDeErroRetorno = "326 O dia de uma Data por extenso � constituido por dois n�meros"; break;
      case 327:  textoDeErroRetorno = "327 Na Data por extenso, ap�s o dia vem um espa�o em branco"; break;
      case 328:  textoDeErroRetorno = "328 Os meses v�o de 1 a 12"; break;
      case 329:  textoDeErroRetorno = "329 Na Data por extenso, depois da preposi��o [de], do dia, mes, a ano,  deve vir um espa�o em branco"; break;
      case 330:  textoDeErroRetorno = "330 Erro no preenchimento da Data por extenso"; break;
      case 331:  textoDeErroRetorno = "331 A Data est� fora do per�odo cont�bil vigente"; break;      

      //Lancamentos
      case 400: textoDeErroRetorno = "400 Clave N�O encontrada"; break;
      case 407: textoDeErroRetorno = "407 A Clave tem que ser um n�mero inteiro maior do que zero"; break;
      case 408: textoDeErroRetorno = "408 A tabela de Lancamentos est� vazia"; break;
      case 409: textoDeErroRetorno = "409 A tabela de Lancamentos filtrada pelo CNPF est� vazia"; break;
      case 410: textoDeErroRetorno = "410 A mudan�a global da data de Lan�amento M�ltiplo n�o ocorreu"; break;
      case 411: textoDeErroRetorno = "411 N�o gravou corretamente a mudan�a global da data de Lan�amento M�ltiplo"; break;
      case 412: textoDeErroRetorno = "412 A exclus�o de Lan�amento M�ltiplo falhou: DELETE FROM lancamentos where naoprimeiraformula =  + Trim(strCNPF);"; break;
      case 413: textoDeErroRetorno = "413 A opera��o: select * from lancamentos where naoprimeiraformula =  + Trim(strCNPF) falhou"; break;
      case 414: textoDeErroRetorno = "414 A operacao: DataModule1Basico.ClientDataSetLancam.ApplyUpdates(0) gerou erros"; break;
      case 415: textoDeErroRetorno = "415 A tabela de Lancamentos filtrada por Clave Inicial e Clave Final est� vazia"; break;
      case 416: textoDeErroRetorno = "416 A tabela de Lancamentos filtrada por Data Inicial e Data Final est� vazia"; break;
      case 417: textoDeErroRetorno = "417 Lancamentos: ChangeLog n�o est� vazio"; break;
      case 418: textoDeErroRetorno = "418 Faltou digitar o texto da Consulta SQL"; break;
      case 419: textoDeErroRetorno = "419 Erro na Consulta SQL"; break;
      case 420: textoDeErroRetorno = "420 Contagem de Campos n�o confere com o esperado"; break;
      case 421: textoDeErroRetorno = "421 Nomes dos Campos n�o conferem com os da tabela Lancamentos"; break;
      case 422: textoDeErroRetorno = "422 A tabela criada pela consulta est� vazia"; break;
      case 423: textoDeErroRetorno = "423 O nome do arquivo texto a gravar estava vazio"; break;
      case 424: textoDeErroRetorno = "424 Existem lan�amentos a D�bito ou a Cr�dito para a Conta que se quer excluir"; break;
      case 425: textoDeErroRetorno = "425 Clave Inicial N�O foi encontrada"; break;
      case 426: textoDeErroRetorno = "426 Clave Final N�O foi encontrada"; break;
      case 427: textoDeErroRetorno = "427 A soma dos D�bitos N�O � igual � soma dos Cr�ditos"; break;
      case 428: textoDeErroRetorno = "428 Erro ao abrir arquivo de saida lancamen.txt"; break;      
      case 429: textoDeErroRetorno = "429 Erro ao abrir o arquivo de erros Conferencia.txt"; break;      
      //--------------------------------------------

      // Lancamaux
      case 500: textoDeErroRetorno = "500 LancamAux: ChangeLog n�o est� vazio"; break;
      case 501: textoDeErroRetorno = "501 Nao gravou corretamente na Tabela Lancamentos, a partir da Tabela LancamAux, dos valores de Lan�amento M�ltipo criado ou alterado"; break;
      case 503: textoDeErroRetorno = "503 A Tabela LANCAMAUX j� est� vazia"; break;
      case 504: textoDeErroRetorno = "504 N�o gravou corretamente a c�pia do Lan�amento M�ltiplo antes do mesmo ter sua data alterada"; break;
      case 505: textoDeErroRetorno = "505 Erro: DataModule1Basico.ClientDataSetLancAux.ApplyUpdates(0) deu valor maior do que zero"; break;
      case 506: textoDeErroRetorno = "506 N�o encontrou a Clave em TLancamAux.ExclusaoInclusaoVirtualDeLancamento(Clave)"; break;
      case 507: textoDeErroRetorno = "507 N�o gravou corretamente a c�pia do Lan�amento M�ltiplo antes de ser alterado para Molde"; break;
      case 508: textoDeErroRetorno = "508 A Tabela LANCAMAUX est� vazia"; break;
      case 509: textoDeErroRetorno = "509 ChangeCount est� igual a Zero - Nenhuma mudan�a foi efetuada"; break;
      case 510: textoDeErroRetorno = "510 A Soma dos D�bitos n�o � igual � Soma dos Cr�ditos"; break;
      case 511: textoDeErroRetorno = "511 Saldo Devedor e Saldo Credor, ao mesmo tempo ambos maiores do que ZERO. Investique o ERRO"; break;
      case 512: textoDeErroRetorno = "512 Saldo Devedor ou Saldo Credor,  menor do que ZERO. Investique o ERRO"; break;
      case 513: textoDeErroRetorno = "513 Algum campo de entrada de dados est� vazio"; break;
      case 514: textoDeErroRetorno = "514 CancelUpdates(0) retornou Erro"; break;
      case 515: textoDeErroRetorno = "515 Erro ao Executar a Fun��o SomaDebitoContaEncerramento"; break;
      case 516: textoDeErroRetorno = "516 Erro ao Executar a Fun��o SomaCreditoContaEncerramento"; break;
      case 517: textoDeErroRetorno = "517 A Tabela LANCAMAUX n�o est� vazia";      
      case 518: textoDeErroRetorno = "518 Todos Lancamentos da tabela LancamAux est�o com CNPF negativo";break;
      case 519: textoDeErroRetorno = "519 H� mais do que um CNPF na tabela LancamAux";break;
      case 520: textoDeErroRetorno = "520 H� mais do que uma Data na tabela LancamAux";break;     
      case 521: textoDeErroRetorno = "521 H� Registros com o campo NaoPrimeiraFormula igual a zero (0) na tabela LancamAux";break;     
      case 522: textoDeErroRetorno = "522 H� Claves repetidas na tabela LancamAux";break;     
      case 523: textoDeErroRetorno = "523 Um Lan�amento M�ltiplo tem que ter pelo menos duas partidas na tabela LancamAux";break;
      case 524: textoDeErroRetorno = "524 Existe um Lan�mento M�ltiplo desbalanceado";break;

      //----------------------------------------------------
      // Lancanalise
      case 600: textoDeErroRetorno = "600 LancamAnalise: ChangeLog n�o est� vazio"; break;
      case 601: textoDeErroRetorno = "601 Nao gravou corretamente na Tabela LancamAnalise, a partir da Tabela Lancamentos, os valores desdobrados"; break;
      case 603: textoDeErroRetorno = "603 A Tabela LANCAMAUX j� est� vazia"; break;

      //Parametros Variaveis
      case 700:  textoDeErroRetorno = "700 Tabela ParametrosVariaveis: ChangeLog n�o est� vazio"; break;
      case 701:  textoDeErroRetorno = "701 A Tabela ParametrosVariaveis est� vazia"; break;
      case 703:  textoDeErroRetorno = "703 H� erros na Mascara"; break;
      case 704:  textoDeErroRetorno = "704 Erro ao abrir arquivo de saida ParamVar.txt"; break;

      //800 Relatorios
      case 800:  textoDeErroRetorno = "800 Erro n�o comentado, por desnecess�rio"; break;
      case 801:  textoDeErroRetorno = "801 A pagina inicial tem mais do que 5 d�gitos"; break;
      case 802:  textoDeErroRetorno = "802 O grau da primeira conta lida tem que ser igual a 1"; break;
      case 803:  textoDeErroRetorno = "803 O grau atual � maior ou igual ao grau da conta seguinte, o que impede a totaliza��o"; break;
      case 804:  textoDeErroRetorno = "804 Contas do tipo A (anal�ticas) devem ser todas de um mesmo n�vel"; break;
      case 805:  textoDeErroRetorno = "805 O Tipo de Conta tem que ser ou R(raiz), ou T (Titulo) ou A (Analitica)"; break;
      case 806:  textoDeErroRetorno = "806 Problemas na impress�o matricial - veja se a impressora est� conectada e ligada"; break;
      case 807:  textoDeErroRetorno = "807 Campo <Codigo de Busca> Vazio"; break;
      case 808:  textoDeErroRetorno = "808 Apenas os caracteres * (asterisco) ou / (barra simples) s�o permitidos"; break;
      case 809:  textoDeErroRetorno = "809 Escreva  no inicio do campo maior os c�digos das contas cujo Raz�o deseja gerar"; break;
      case 810:  textoDeErroRetorno = "810 Apenas os caracteres de 0 a 9 e o ponto s�o admitidos como valores " +
                           "e apenas o espa�o_em_branco, e <Enter> podem ser usados como separadores"; break;
      case 811:  textoDeErroRetorno = "811 A tabela a ser usada est� vazia"; break;
      case 812:  textoDeErroRetorno = "812 String vazia: strToParse = paramfix.obterConteudoCamposDaEmpresa(conn)"; break;  
      case 813:  textoDeErroRetorno = "813 Erro ao abrir arquivo de saida TermAber.txt"; break;
      case 814:  textoDeErroRetorno = "814 O Crit�rio s� pode ser ordenar pelo C�digo do Hist�rico ou em Ordem Alfab�tica"; break;


      //900 Banco de Dados
      case 900:  textoDeErroRetorno = "900 Erro ao recuperar dados do Banco de Dados"; break;

      //---------------------------------------------
    } // fim switch



      return(textoDeErroRetorno);
   }


   //===================== verificarSeCaractereAZaz =============

   public boolean verificarSeCaractereAZaz(String strCaractere)
   {

     boolean verificarSeAZaz = false;

     if( strCaractere.equals("A") ||
         strCaractere.equals("B") ||
         strCaractere.equals("C") ||
         strCaractere.equals("D") ||
         strCaractere.equals("E") ||
         strCaractere.equals("F") ||
         strCaractere.equals("G") ||
         strCaractere.equals("H") ||
         strCaractere.equals("I") ||
         strCaractere.equals("J") ||
         strCaractere.equals("K") ||
         strCaractere.equals("L") ||
         strCaractere.equals("M") ||
         strCaractere.equals("N") ||
         strCaractere.equals("O") ||
         strCaractere.equals("P") ||
         strCaractere.equals("Q") ||
         strCaractere.equals("R") ||
         strCaractere.equals("S") ||
         strCaractere.equals("T") ||
         strCaractere.equals("U") ||
         strCaractere.equals("V") ||
         strCaractere.equals("W") ||
         strCaractere.equals("X") ||
         strCaractere.equals("Y") ||
         strCaractere.equals("Z") ||

         strCaractere.equals("a") ||
         strCaractere.equals("b") ||
         strCaractere.equals("c") ||
         strCaractere.equals("d") ||
         strCaractere.equals("e") ||
         strCaractere.equals("f") ||
         strCaractere.equals("g") ||
         strCaractere.equals("h") ||
         strCaractere.equals("i") ||
         strCaractere.equals("j") ||
         strCaractere.equals("k") ||
         strCaractere.equals("l") ||
         strCaractere.equals("m") ||
         strCaractere.equals("n") ||
         strCaractere.equals("o") ||
         strCaractere.equals("p") ||
         strCaractere.equals("q") ||
         strCaractere.equals("r") ||
         strCaractere.equals("s") ||
         strCaractere.equals("t") ||
         strCaractere.equals("u") ||
         strCaractere.equals("v") ||
         strCaractere.equals("w") ||
         strCaractere.equals("x") ||
         strCaractere.equals("y") ||
         strCaractere.equals("z") )
       {
         verificarSeAZaz = true;
       }
       else
       {
          verificarSeAZaz = false;
       }
       return(verificarSeAZaz);

   }


   //================ verificarSeCaractereAZazExtend =====================
 
   public boolean verificarSeCaractereAZazExtend(String strCaractere)
   {

    boolean verificarSeAZazExtend = false;

    if(strCaractere.equals("A") || strCaractere .equals("�") || strCaractere.equals("�") || strCaractere.equals("�") ||
       strCaractere.equals("B") ||
       strCaractere.equals("C") || strCaractere.equals("�") ||
       strCaractere.equals("D") ||
       strCaractere.equals("E") || strCaractere.equals("�") || strCaractere.equals("�") || strCaractere.equals("�") ||
       strCaractere.equals("F") ||
       strCaractere.equals("G") ||
       strCaractere.equals("H") ||
       strCaractere.equals("I") || strCaractere.equals("�") || strCaractere.equals("�") ||
       strCaractere.equals("J") ||
       strCaractere.equals("K") ||
       strCaractere.equals("L") ||
       strCaractere.equals("M") ||
       strCaractere.equals("N") ||
       strCaractere.equals("O") || strCaractere.equals("�") || strCaractere.equals("�") || strCaractere.equals("�") || strCaractere.equals("�") ||
       strCaractere.equals("P") ||
       strCaractere.equals("Q") ||
       strCaractere.equals("R") ||
       strCaractere.equals("S") ||
       strCaractere.equals("T") ||
       strCaractere.equals("U") || strCaractere.equals("�") || strCaractere.equals("�") || strCaractere.equals("�") ||
       strCaractere.equals("V") ||
       strCaractere.equals("W") ||
       strCaractere.equals("X") ||
       strCaractere.equals("Y") ||
       strCaractere.equals("X") ||

       strCaractere.equals("a") || strCaractere.equals("�") || strCaractere.equals("�") || strCaractere.equals("�") ||
       strCaractere.equals("b") ||
       strCaractere.equals("c") || strCaractere.equals("�") ||
       strCaractere.equals("d") ||
       strCaractere.equals("e") || strCaractere.equals("�") || strCaractere.equals("�") || strCaractere.equals("�") ||
       strCaractere.equals("f") ||
       strCaractere.equals("g") ||
       strCaractere.equals("h") ||
       strCaractere.equals("i") || strCaractere.equals("�") || strCaractere.equals("�") || strCaractere.equals("�") ||
       strCaractere.equals("j") ||
       strCaractere.equals("k") ||
       strCaractere.equals("l") ||
       strCaractere.equals("m") ||
       strCaractere.equals("n") ||
       strCaractere.equals("o") || strCaractere.equals("�") || strCaractere.equals("�") || strCaractere.equals("�") || strCaractere.equals("�") ||
       strCaractere.equals("p") ||
       strCaractere.equals("q") ||
       strCaractere.equals("r") ||
       strCaractere.equals("s") ||
       strCaractere.equals("t") ||
       strCaractere.equals("u") || strCaractere.equals("�") || strCaractere.equals("�") || strCaractere.equals("�") ||
       strCaractere.equals("v") ||
       strCaractere.equals("w") ||
       strCaractere.equals("x") ||
       strCaractere.equals("y") ||
       strCaractere.equals("z") )
       {
         verificarSeAZazExtend = true;
       }
       else
       {
         verificarSeAZazExtend = false;
       }
       return(verificarSeAZazExtend);
   }



   //================ verificarSeCaractereENumero ========================

   public boolean verificarSeCaractereENumero(String strCaractere)
   {
     boolean bolCaractENumero = false; 

     if( strCaractere.length() < 1)
     {
        return bolCaractENumero;
     }

     if( strCaractere.substring(0,1).equals("0") ||
         strCaractere.substring(0,1).equals("1") ||
         strCaractere.substring(0,1).equals("2") ||
         strCaractere.substring(0,1).equals("3") ||
         strCaractere.substring(0,1).equals("4") ||
         strCaractere.substring(0,1).equals("5") ||
         strCaractere.substring(0,1).equals("6") ||
         strCaractere.substring(0,1).equals("7") ||
         strCaractere.substring(0,1).equals("8") ||
         strCaractere.substring(0,1).equals("9") )
    {
      bolCaractENumero = true;
    }
    else
    {
      bolCaractENumero = false;
    }

    return bolCaractENumero;

   }


// *****************************************************
//DUPLICATA - excluir no final
//   public long verificarSeDataEmOrdemCrescente(String strDataMenor, String strDataMaior)
//   {
//
//var
//  dataDataMenor: TDateTime;
//  dataDataMaior:   TDateTime;
//begin
//  VerificarSeDataEmOrdemCrescente := 0;
//  dataDataMenor := StrToDate(Trim(strDataMenor));
//  dataDataMaior := StrToDate(Trim(strDataMaior))//;
//
//  if dataDataMenor > dataDataMaior then
//  begin
//    //'22. Invers�o na ordem das datas - a que deveria ser anterior, � posterior � outra data"; break;
//    VerificarSeDataEmOrdemCrescente := 22;
//  end;
//
//end;
//
//// * /
//      return 0;
//   }
// *********************************************************
   //==================== verSeCaractereTemNumero ===========
    public boolean verSeCaractereTemNumero(String strCaractere)
    {

     boolean bolVerSeSoTemNumero = false; 

     if( strCaractere.length() < 1)
     {
        return bolVerSeSoTemNumero;
     }

     if( strCaractere.substring(0,1).equals("0") ||
         strCaractere.substring(0,1).equals("1") ||
         strCaractere.substring(0,1).equals("2") ||
         strCaractere.substring(0,1).equals("3") ||
         strCaractere.substring(0,1).equals("4") ||
         strCaractere.substring(0,1).equals("5") ||
         strCaractere.substring(0,1).equals("6") ||
         strCaractere.substring(0,1).equals("7") ||
         strCaractere.substring(0,1).equals("8") ||
         strCaractere.substring(0,1).equals("9") )
    {
      bolVerSeSoTemNumero = true;
    }
    else
    {
      bolVerSeSoTemNumero = false;
    }

    return bolVerSeSoTemNumero;


/*
     int    intLen;
     String strCarac;
     String strToken;
     int    intI;
     boolean verSeSoTemNumero;

     verSeSoNumeroOuPonto = true;
     strToken = varToken.trim();
     intLen   = strToken.length();

     for(intI = 0; intI < intLen; intI++)
     {
       strCarac = strToken.substring(intI,intI + 1);

       if(strCarac.equals("0") ||
          strCarac.equals("1") ||
          strCarac.equals("2") ||
          strCarac.equals("3") ||
          strCarac.equals("4") ||
          strCarac.equals("5") ||
          strCarac.equals("6") ||
          strCarac.equals("7") ||
          strCarac.equals("8") ||
          strCarac.equals("9") )
       {
        //
       }
       else
       {
         verSeSoTemNumero = false;
         return verSeSoTemNumero;
       }
     }
     
     return verSeSoTemNumero;
*/
   }

   //=================== verSeSoTemNumeroOuPonto =======================
   // 
   public boolean verSeSoTemNumeroOuPonto(String varToken)
   {
     int    intLen;
     String strCarac;
     String strToken;
     int    intI;
     boolean verSeSoNumeroOuPonto;

     verSeSoNumeroOuPonto = true;
     strToken = varToken.trim();
     intLen   = strToken.length();

     for(intI = 0; intI < intLen; intI++)
     {
       strCarac = strToken.substring(intI,intI + 1);

       if(strCarac.equals("0") ||
          strCarac.equals("1") ||
          strCarac.equals("2") ||
          strCarac.equals("3") ||
          strCarac.equals("4") ||
          strCarac.equals("5") ||
          strCarac.equals("6") ||
          strCarac.equals("7") ||
          strCarac.equals("8") ||
          strCarac.equals("9") ||
          strCarac.equals(".") )
       {
        //
       }
       else
       {
         verSeSoNumeroOuPonto = false;
         return verSeSoNumeroOuPonto;
       }
     }
     
     return verSeSoNumeroOuPonto;

   }


   //============ verSeSoTemNumeroOuPontoOuTraco ====================
    
   public boolean verSeSoTemNumeroOuPontoOuTraco(String strTexto)
   {

     int     intLen        ; //: Integer;
     int     intI          ; //: Integer;
     int     intStatus     ; //: Integer;
     String  strCarac      ; //: AnsiString;
     String  strToken      ; //: AnsiString;
     String  strTextoLocal ; //: AnsiString;
     boolean bolVerSeSoTemNumeroOuPontoOuTraco;

     bolVerSeSoTemNumeroOuPontoOuTraco = false;

     intLen        = 0;
     intI          = 0;
     intStatus     = 1;
     strCarac      = "";
     strToken      = "";
     strTextoLocal = "";


     strTextoLocal = strTexto.trim();
     intLen        = strTextoLocal.length();

     for( intI = 0; intI < intLen; intI++)
     {
       strCarac = strTextoLocal.substring(intI, intI + 1);

       switch(intStatus)
       {
         case 1:
           if(strCarac.equals(" ")) // = #32 then
           {
             intStatus = 1;
           }
           else
           {
             if(verificarSeCaractereENumero(strCarac) == true)
             {
               strToken  = strToken + strCarac;
               bolVerSeSoTemNumeroOuPontoOuTraco = true;
               intStatus = 3;
             }
             else
             {
               if(strCarac.trim().equals("-") == true || strCarac.trim().equals("+") == true)
               {
                 strToken  = strToken + strCarac;
                 bolVerSeSoTemNumeroOuPontoOuTraco = true;
                 intStatus = 2;
               }
               else
               {  
                 bolVerSeSoTemNumeroOuPontoOuTraco = false;
                 return(bolVerSeSoTemNumeroOuPontoOuTraco);
               }

             }
           }
           break;

        case 2:
           if(verificarSeCaractereENumero(strCarac) == true)
           {
              strToken  = strToken + strCarac;
              bolVerSeSoTemNumeroOuPontoOuTraco = true;
              intStatus = 3;
           }
           else
           {  
             if( strCarac.equals(".") )          //11.
             {
               strToken  = strToken + strCarac;
               bolVerSeSoTemNumeroOuPontoOuTraco = true;
               intStatus = 4;
             }
             else
             {
               bolVerSeSoTemNumeroOuPontoOuTraco = false;
               return(bolVerSeSoTemNumeroOuPontoOuTraco);
             }
           }

        case 3:
           if(verificarSeCaractereENumero(strCarac) == true)
           {
             strToken  = strToken + strCarac;    //11
             bolVerSeSoTemNumeroOuPontoOuTraco = true;
             intStatus = 3;
           }
           else
           {
             if( strCarac.equals(".") )          //11.
             {
               strToken  = strToken + strCarac;
               bolVerSeSoTemNumeroOuPontoOuTraco = true;
               intStatus = 4;
             }
             else
             {
               bolVerSeSoTemNumeroOuPontoOuTraco = false;
               return bolVerSeSoTemNumeroOuPontoOuTraco;
             }
           }
           break;

        case 4:
           if( verificarSeCaractereENumero(strCarac) == true)
           {
             strToken  = strToken + strCarac;
             intStatus = 4;
             bolVerSeSoTemNumeroOuPontoOuTraco = true;
           }
           else
           {
              bolVerSeSoTemNumeroOuPontoOuTraco = false;
              return bolVerSeSoTemNumeroOuPontoOuTraco;
           }
           break;

       default:
           bolVerSeSoTemNumeroOuPontoOuTraco = false;
           return(bolVerSeSoTemNumeroOuPontoOuTraco);
       } //case
     } //for


      return(bolVerSeSoTemNumeroOuPontoOuTraco);
   }


   
   //================ verSeStringSoTemNumeros ===============
   public boolean verSeStringSoTemNumeros(String varToken)
   {

     int     intLen;
     String  strCarac;
     String  strToken;
     int     intI;
     boolean bolVerSeStringSoTemNumeros;

     bolVerSeStringSoTemNumeros = false;
     strToken = varToken.trim();
     intLen   = strToken.length();

     for(intI = 0; intI < intLen; intI++ )
     {
       strCarac = strToken.substring(intI,intI + 1);

       if(strCarac.substring(0,1).equals("0") || 
          strCarac.substring(0,1).equals("1") || 
          strCarac.substring(0,1).equals("2") || 
          strCarac.substring(0,1).equals("3") || 
          strCarac.substring(0,1).equals("4") || 
          strCarac.substring(0,1).equals("5") || 
          strCarac.substring(0,1).equals("6") || 
          strCarac.substring(0,1).equals("7") || 
          strCarac.substring(0,1).equals("8") || 
          strCarac.substring(0,1).equals("9")  )
       {
          bolVerSeStringSoTemNumeros = true;
       }
       else
       { 
         bolVerSeStringSoTemNumeros = false;
         return bolVerSeStringSoTemNumeros;
       }
     }

     return bolVerSeStringSoTemNumeros;
   }
   
   //==================== verSeContemSubstring ===============
   public boolean verSeContemSubstring(String strPrincipal, String strSubString)
   {
 
      int intLenPrincipal = strPrincipal.length();
      int intLenSubstring = strSubString.length();

      String strOtherString = "";
      strOtherString = strSubString; 

      boolean bolRetorno = false;

      //..................................... select sum(
      for(int intI = 0; intI < (intLenPrincipal - intLenSubstring); intI++)
      {  
        if(strPrincipal.regionMatches(
                      true,           // boolean�ignoreCase,
                      intI,           // int�toffset,     //7
                      strOtherString, // String�other,
                      0,              // int�ooffset,
                      intLenSubstring //3   //  int�len)
                                    )== true)
        {
            bolRetorno = true;
            return bolRetorno;
        }
     }
     //.....................................
     return bolRetorno;


   }

   //=================== verSeTemPonto =======================
   // boolean
   public boolean verSeTemPonto(String varToken)
   {

     int     intLen;
     String  strCarac;
     String  strToken;
     int     intI;
     boolean strVerSeTemPonto;

     strVerSeTemPonto = false;
     strToken = varToken.trim();
     intLen   = strToken.length();

     for(intI = 0; intI < intLen; intI++ )
     {
       strCarac = strToken.substring(intI,intI + 1);

       if(strCarac.equals(".") )
       {
         strVerSeTemPonto = true;
         return strVerSeTemPonto;
       }
     }

     return strVerSeTemPonto;
   }

  //====================== obterDataDeHoje ===============
  public String obterDataDeHojeJava()
  {
    String strDataHoje = "";
    Date dNow = new Date();    
    //SimpleDateFormat formatter = new SimpleDateFormat("yyyy.MM.dd");
    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
    
    strDataHoje = formatter.format(dNow);
    //System.out.println("UCalamGeral  " + strDataHoje);

    return strDataHoje;
  }
  //=======================================================
  public String obterDAtaDeHoje(String strDelimitador)
  {
     String strDataHoje = "";
     strDelimitador = strDelimitador.trim();
     if(strDelimitador.equals("/") ||
        strDelimitador.equals("-") ||
        strDelimitador.equals(".") )
     {
     }
     else
     {
        strDelimitador = ".";
     }

     Calendar calendario = Calendar.getInstance();

     int    intDiaDeHoje = calendario.get(Calendar.DAY_OF_MONTH);
     String strDiaDeHoje = Integer.toString(intDiaDeHoje);  
     if(strDiaDeHoje.length() < 2) {strDiaDeHoje = "0" + strDiaDeHoje;}        

     int    intMesHoje   = calendario.get(Calendar.MONTH) + 1;
     String strMesHoje   = Integer.toString(intMesHoje);          
     if(strMesHoje.length() < 2) {strMesHoje = "0" + strMesHoje;}

     int    intAnoHoje   = calendario.get(Calendar.YEAR);
     String strAnoHoje   = Integer.toString(intAnoHoje);          

     strDataHoje  = strDiaDeHoje + strDelimitador + strMesHoje + strDelimitador + strAnoHoje;

     //------------------------------
     return strDataHoje;
  }
//======================================================
  public int verificarSePrimeiraDataEposteriorAsegundaData(String strPrimeiraData, String strSegundaData)
  {
    int    intErro = 0;
    String strPrimData = "";
    String strSegData  = "";

    strPrimData = strPrimeiraData.trim();
    strSegData  = strSegundaData.trim();
 System.out.println("1 strPrimData = " + strPrimData + " strSegData = " + strSegData );
    strPrimData = ajeitarData(strPrimData);
    intErro = conferirFormatoDeData(strPrimData);
    if(intErro > 0)
    {
      return intErro;
    }
    strSegData = ajeitarData(strSegData);
    intErro = conferirFormatoDeData(strSegData);
    if(intErro > 0)
    {
      return intErro;
    }

    //strPrimData = converterStringParaDataEscapeJDBC(strPrimData);
    //strSegData  = converterStringParaDataEscapeJDBC(strSegData);
System.out.println("2 strPrimData = " + strPrimData + " strSegData = " + strSegData );
    //int intAnoPrim = 0; int intMesPrim = 0; int intDiaPrim = 0;
	//int intAnoSeg = 0; int intMesSeg = 0; int intDiaSeg = 0;
	
	String strAnoPrim = strPrimData.substring(0,4) + strPrimData.substring(5,7) + strPrimData.substring(8);
	String strAnoSeg   = strSegData.substring(0,4)  + strSegData.substring(5,7)  + strSegData.substring(8);
System.out.println("3 strPrimData = " + strAnoPrim + " strSegData = " + strAnoSeg );	
	Integer intAnoPrim = Integer.parseInt(strAnoPrim); 
	Integer intAnoSeg  = Integer.parseInt(strAnoSeg);  
	
    if(intAnoPrim > intAnoSeg)
    { 
      intErro = 16;
      return intErro;
    }	

    //intAnoPrim = Integer.parseInt(strPrimData.substring(0,4));
    //intMesPrim = Integer.parseInt(strPrimData.substring(5,7));     
    //intDiaPrim = Integer.parseInt(strPrimData.substring(8));

    //Date   datPrimeiraData = new GregorianCalendar(intAno, intMes, intDia, 0, 0).getTime();


    //intAnoSeg = Integer.parseInt(strSegData.substring(0,4));
    //intMesSeg = Integer.parseInt(strSegData.substring(5,7));     
    //intDiaSeg = Integer.parseInt(strSegData.substring(8));

    //Date   datSegundaData = new GregorianCalendar(intAno, intMes, intDia, 0, 0).getTime();
   
    //if(datPrimeiraData.getTime() > datSegundaData.getTime())
    //{ 
    //  intErro = 16;
    //  return intErro;
    //}

    return intErro;
 
  } //Fim verificarSePrimeiraDataEanteriorAsegundaData
  //========== verificarSePrimeiraDataEposteriorAsegundaData ======================
  

  //====================== oiigninal ======================================
 /*
  public int verificarSePrimeiraDataEposteriorAsegundaData(String strPrimeiraData, String strSegundaData)
  {
    int    intErro = 0;
    String strPrimData = "";
    String strSegData  = "";

    strPrimData = strPrimeiraData.trim();
    strSegData  = strSegundaData.trim();
    
    strPrimData = ajeitarData(strPrimData);
    intErro = conferirFormatoDeData(strPrimData);
    if(intErro > 0)
    {
      return intErro;
    }
    strSegData = ajeitarData(strSegData);
    intErro = conferirFormatoDeData(strSegData);
    if(intErro > 0)
    {
      return intErro;
    }

    strPrimData = converterStringParaDataEscapeJDBC(strPrimData);
    strSegData  = converterStringParaDataEscapeJDBC(strSegData);

    int intAno = 0; int intMes = 0; int intDia = 0;

    intAno = Integer.parseInt(strPrimData.substring(0,4));
    intMes = Integer.parseInt(strPrimData.substring(5,7));     
    intDia = Integer.parseInt(strPrimData.substring(8));

    Date   datPrimeiraData = new GregorianCalendar(intAno, intMes, intDia, 0, 0).getTime();

    intAno = Integer.parseInt(strSegData.substring(0,4));
    intMes = Integer.parseInt(strSegData.substring(5,7));     
    intDia = Integer.parseInt(strSegData.substring(8));

    Date   datSegundaData = new GregorianCalendar(intAno, intMes, intDia, 0, 0).getTime();

    System.out.println("UCalamGeral UCalamGeral Data Inicial: " + datPrimeiraData.getTime() + " Data Final: " + datSegundaData.getTime() );
    
    if(datPrimeiraData.getTime() > datSegundaData.getTime())
    { 
      //"16. Data Inicial maior que Data Final"
      intErro = 16;
      return intErro;
    }

    return intErro;
 
  } //Fim verificarSePrimeiraDataEanteriorAsegundaData
*/
  //======================================================  
  public String  duplicarAspasSimples(String strAduplicarAspas)
  { 
     String aspasDuplicadas = "";

     int    intI         = 0;    
     String strCaractere = "";   

     strAduplicarAspas = strAduplicarAspas.trim();

     for(intI = 0; intI < strAduplicarAspas.length(); intI++) 
     {
        strCaractere = strAduplicarAspas.substring(intI,intI + 1);

        if(strCaractere.equals("\'"))
        {
          aspasDuplicadas += "\'\'";
        }
        else
        {
              aspasDuplicadas += strCaractere;
        } 
    }

    return aspasDuplicadas;
  }
  //======================== formatarNumerosDouble ========================
  public String  formatarNumerosDouble(String strFormatar,String strEstofo,int intTamanhoMaximo, String strAntesDepois)
  {
    String strFormatado = "";

    NumberFormat nf = NumberFormat.getInstance();
    nf.setMinimumFractionDigits(2);

    double dblValorAFormatar = 0;

    if(verSeSoTemNumeroOuPontoOuTraco(strFormatar) == false)
    {
       strFormatado = "Erro - n�o � numero inteiro ou decimal";
       return strFormatado;  
    }
    //...........................................................
    dblValorAFormatar = Double.parseDouble(strFormatar);




    if(dblValorAFormatar < 0)
    {
      dblValorAFormatar = dblValorAFormatar * -1;
    }

    strFormatado = nf.format(dblValorAFormatar);

    if(strFormatado.length() < 16)
    {
      strFormatado = estofarTexto(strFormatado," ",intTamanhoMaximo,"A");
    }


    return strFormatado;
  } //Fim formatarNumeros
  //======================= obterImpressoraMatricial ===========================
  public String  obterImpressoraMatricial() throws IOException
  {
    String strImpressoraMatricial = "";
    String nomeArq                = "JavaCalamus.ini";
    String caminhoBD              = "";
    String nomeServidor           = "";

    try
    {
      BufferedReader br = new BufferedReader(new FileReader(nomeArq));

      caminhoBD              = br.readLine();     
      nomeServidor           = br.readLine();
      strImpressoraMatricial = br.readLine();
      System.out.println("UCalamGeral " + caminhoBD);
      System.out.println("UCalamGeral " + nomeServidor);
      System.out.println("UCalamGeral " + strImpressoraMatricial);

      br.close();   
    }
    catch(IOException ioe)
    {
      System.out.println("UCalamGeral Erro com LerArquivoIni para obter nome da impressora matricial");
    }
    return strImpressoraMatricial;

  }
     //---------------------- ajeitarDataSQLite ------------------------
   public String ajeitarDataSQLite(String ansDataEntrada)
   {
     //ok 18-12-2020

     String ansCarac;             
     String ansDataIntermediaria; 
     int    intLen = 0;           
     int    intContaBarras;       
     String ansAno;               
     String dataAjeitada;
     String strDataSaida ="";
     
     ansDataIntermediaria = "";
     ansDataEntrada = ansDataEntrada.trim(); 
     intLen = ansDataEntrada.length();

     if(ansDataEntrada == "" || intLen < 1)
     {
       dataAjeitada = "Erro - digite uma data";
       return dataAjeitada;
     }

     //.............. 07.09.2004 ..............................
     // substituir / (barra) por - (hifen)
     ansDataEntrada = ansDataEntrada.replace('/','-'); //.');
     //ansDataEntrada = ansDataEntrada.replace('-','-');
     //System.out.println("ansDataEntrada: " + ansDataEntrada);
     //............................................

     dataAjeitada = ansDataEntrada.trim();

     
    switch (intLen)
    {
      case 10: //formato 00/00/0000
       {
         //return dataAjeitada; //Exit;
		 break;
       }

      case 8: //formato 00/00/00 ou ddmmaaaa
        {

         // ver se tem duas barras
         intContaBarras = 0;
         for(int intI = 0; intI < intLen; intI++)
         {
            if(ansDataEntrada.substring(intI ,intI + 1).equals(strBarraOuTraco.substring(0,1)) ) // ||
            { 
              intContaBarras = intContaBarras + 1;
            }
         }

         switch(intContaBarras) 
         {           //01234567  
           case 0:   //06042004
           {  
             ansDataIntermediaria =  ansDataEntrada.substring(0,2) + strBarraOuTraco +
                                     ansDataEntrada.substring(2,4) + strBarraOuTraco +
                                     ansDataEntrada.substring(4,8);

             dataAjeitada = ansDataIntermediaria;
             //return dataAjeitada;
			 break;
            }
           case 2: //06/04/04
            {      //01234567
                ansAno = ansDataEntrada.substring(6,8);
                if( Integer.parseInt(ansAno) > 30) // StrToInt(ansAno) > 30 then
                {
                   ansDataIntermediaria =  ansDataEntrada.substring(0,6) + "19" +
                                           ansDataEntrada.substring(6,8);
                   dataAjeitada = ansDataIntermediaria;
                   //return dataAjeitada;
				   break;
                }
                else
                {
                   ansDataIntermediaria =  ansDataEntrada.substring(0,6) + "20" +
                                           ansDataEntrada.substring(6,8);
                   dataAjeitada = ansDataIntermediaria;
                   //return dataAjeitada;
				   break;
                }
            }
            //default:
            //{
            //  return dataAjeitada;
            //}
         }

      }
                                  //012345
      case 6:  //formato ddmmaa   //050404
       {
          ansAno = ansDataEntrada.substring(4,6);
 
          if(Integer.parseInt(ansAno) > 30)
          {
             ansDataIntermediaria =  ansDataEntrada.substring(0,2) + strBarraOuTraco +
                                     ansDataEntrada.substring(2,4) + strBarraOuTraco + "19" +
                                     ansDataEntrada.substring(4,6);
             dataAjeitada = ansDataIntermediaria;
             //return dataAjeitada;
			 break;
          }
          else
          {
             ansDataIntermediaria =  ansDataEntrada.substring(0,2) + strBarraOuTraco +
                                     ansDataEntrada.substring(2,4) + strBarraOuTraco + "20" +
                                     ansDataEntrada.substring(4,6);
             dataAjeitada = ansDataIntermediaria;
             //return dataAjeitada;
			 break;
          }
       }
       //default: // else
       //{
         //return dataAjeitada;
       //}   
      
    } //switch
	//-------------------------------------------
System.out.println("dataAjeitada " + dataAjeitada);
System.out.println(dataAjeitada.substring(4) + "-" + dataAjeitada.substring(2,4) + "-" + dataAjeitada.substring(0,2));
        String[] textoSeparado = dataAjeitada.split("-");
        //strDataSaida = textoSeparado[2] + "-" + textoSeparado[1] + "-" + textoSeparado[0];
        strDataSaida = dataAjeitada.substring(4) + "-" + dataAjeitada.substring(2,4) + "-" + dataAjeitada.substring(0,2);
System.out.println("strDataSaida " + strDataSaida);        
	  return strDataSaida;
	//-------------------------------------------
   }
   //============================ Fim ajeitarDataSQLite ==============================
  //=================================================================
  public static void main(String[] args) 
  {
    String strDataEntrada    = "";
    String strDataSaida      = "";
    String strMensagemDeErro = "";
    int intResultado      = 0;
    String strCentralizar = "";
    String strInteiro     = "";
    boolean bolaVerdadeiroFalso = false;
    String strTexto       = "";

    //-----------------------------------------
    if(args.length > 0) //== 1)
    {
      System.out.println("\nOtto Fuchshuber\nJavaCalamus\n" + etiqueta);
      return;
    }

    //-----------------------------------------
   // UCalamGeral CalamGeral = new UCalamGeral();
    //String Data = "291220";
    //CalamGeral.testeDataTemo(Data);
    //----------------------------------------
  
      //strDataEntrada = args[0];
      //intResultado = Integer.parseInt(args[1] ) ;

      //UCalamGeral CalamGeral = new UCalamGeral();
      //System.out.println("verSeStringSoTemNumeros " + CalamGeral.verSeStringSoTemNumeros("25"));
      //strDataEntrada = "301220"; //CalamGeral.obterDAtaDeHoje("-"); //     /");//"2020-12-30";//
      //System.out.println(strDataEntrada); //CalamGeral.obterDataDeHojeJava()); //   );
      //strDataSaida = CalamGeral.ajeitarDataSQLite(strDataEntrada);
      //strDataSaida = CalamGeral.ajeitarDataSQLite(strDataEntrada);
      //System.out.println(strDataSaida);
      

        //intResultado = CalamGeral.conferirFormatoDeData(strDataSaida);
      //strMensagemDeErro = CalamGeral.textoDeErro(intResultado);

      //System.out.println(strDataSaida + " Mensagem de Erro: <o> " + strMensagemDeErro);   
      //strCentralizar = CalamGeral.centralizarTexto(strDataEntrada, 12,"C", true);
      //strCentralizar = CalamGeral.stringDeCaracteres( args[0], intResultado); //args[0], Integer.parseInt(args[1] ) ; //String strEstofo, int intTamanho)   
      //System.out.println(strCentralizar);
      
      //strDataSaida = CalamGeral.convertPontoParaVirgulaEmValorMonetario(strDataEntrada);
      //strDataSaida  = CalamGeral.converterStringParaDataEscapeJDBC(args[0]);

      //System.out.println("|" + strMensagemDeErro + "|");   
      //System.out.println("|" + strCentralizar + "|");        

      //intResultado = CalamGeral.verificarSeDataEmOrdemCrescente("21/12/2003", "21/12/2003");
      //strDataSaida = CalamGeral.converterVirgulaParaPontoEmValorMonetario(args[0]);


      //strDataSaida = CalamGeral.estofarTexto(args[0],
      //                                       args[1],  // strEstofo,
      //                                       Integer.parseInt(args[2]), //20,  // intTamanhoMaximo,
      //                                       args[3] ); // strLado)

      //bolaVerdadeiroFalso = CalamGeral.verSeSoTemNumeroOuPontoOuTraco(args[0]) ; //verSeTemPonto(args[0]);   //verSeSoTemNumeroOuPonto(args[0]);

      //strDataSaida = CalamGeral.criarTextoTimeStamp() ;//args[0]);

      //System.out.println(strDataSaida); //bolaVerdadeiroFalso);
      //}
      
      //strMensagemDeErro = CalamGeral.conferirDataPorExtenso("30 de setembro de 2000");
      //System.out.println(strMensagemDeErro); 

      //strTexto = " +12345.37";
      //if(CalamGeral.verSeSoTemNumeroOuPontoOuTraco(strTexto) == true)
      //{
      //  System.out.println("strTexto " + strTexto + " satisfaz as condicoes = verdadeiro");
      //}
      //else
      //{
      //  System.out.println("strTexto " + strTexto + " satisfaz as condicoes = falso");
      //}
 
      //System.out.println(strTexto + " = |" + CalamGeral.formatarNumerosDouble(strTexto," ",16, "A") + "|");

//      try
//      {
//        strMensagemDeErro = CalamGeral.obterImpressoraMatricial();
//        //System.out.println(strMensagemDeErro);
//      }
//      catch(Exception e)
//      {
//         System.out.println("Erro com obterImpressoraMatricial");
//         e.printStackTrace();
//      }

  } //Fim main
  //===============================================================
  
  	public String inverteDDMMAAemAAAAMMDD(String strParaInverter){
		if(strParaInverter.charAt(4) == '-' && strParaInverter.charAt(7) == '-'){
			
		} else if(strParaInverter.charAt(2) == '-' && strParaInverter.charAt(5) == '-'){
			strParaInverter = strParaInverter.substring(6,10) + "-"
			+ strParaInverter.substring(3,5) + "-"
			+  strParaInverter.substring(3,5);
		}
		return strParaInverter;
	}
	//==========================================================
	public void testeDataTemo(String Data)
	{
		UCalamGeral CalamGeral = new UCalamGeral();
		System.out.println("verSeStringSoTemNumeros " + CalamGeral.verSeStringSoTemNumeros(Data));
		String strDataEntrada = Data; //"301220"; 
		System.out.println(strDataEntrada); 
                String strDataSaida = CalamGeral.ajeitarDataSQLite(strDataEntrada);
		System.out.println(strDataSaida);
		int intResultado = CalamGeral.conferirFormatoDeData(strDataSaida);
		String strMensagemDeErro = CalamGeral.textoDeErro(intResultado);
                System.out.println(strDataSaida + " Mensagem de Erro: " + strMensagemDeErro);   
		
	}
	//=======================================================


}


   
