<?php


class ConferirChavesBG
{

   function __construct()
   {
  
   }

   //------------------------- importarTodasTabelas -----------------

   public function verificarParidade() 
   {

      //====================================================================================
      $nomeTabela       = "casos"; //"regI250";
      $nomeArquivoExImp = "LancamentosTableData2.java"; //"casos.csv";    
      //----------------- ler ----------
      $arquivoImp = fopen(dirname(__FILE__).'/' . $nomeArquivoExImp,"r"); 
      $LinhaImp = fread($arquivoImp,filesize(dirname(__FILE__).'/' . $nomeArquivoExImp)); 
      //=========================================       
      $strCarac = "";
      $lenLinhaImp = strlen($LinhaImp);
      $intI = 0; //1;
      $strLinhaGerada = "";       
		$intContaLinhas = 0;
	  
      echo $nomeArquivoExImp . " lenLinhaImp = " . $lenLinhaImp . "\r\n";
		$findmeE  = '{';  //'/*'; //
		$findmeD  = '}';  //'*/'; //
		
      while($intI <= $lenLinhaImp)
      {
		$strCarac = substr($LinhaImp,$intI,1);
         //if($strCarac == '"'){$strCarac = '';}
         //if($strCarac == '|'){$strCarac = '';}
         if($strCarac == '\r'){$strCarac = '';}
         if($strCarac == "\n")
         {
		   $intContaLinhas = $intContaLinhas + 1;		 
			//-------------------------------------
			$posE = strpos($strLinhaGerada, $findmeE);
			$posD = strpos($strLinhaGerada, $findmeD);
		
				if($posD === false){} else
				{
					//echo "A string findmeD '$findmeD' foi encontrada'";
					//echo " e existe na posicao $posD" . "\r\n";
					echo $intContaLinhas . ": " . $strLinhaGerada . "\r\n";				
				}
				if($posE === false){} else
				{
					//echo "A string findme '$findmeE' foi encontrada'";
					//echo " e existe na posição $posE" . "\r\n";
					echo $intContaLinhas . ": " . $strLinhaGerada . "\r\n";
				}	
				
				//echo $intContaLinhas . ": " . $strLinhaGerada . "\r\n";
           //.......................................
           $strLinhaGerada = "";
         }
         else 
         {
           $strLinhaGerada = $strLinhaGerada . $strCarac;
         }  
         //--------------------------------
         $intI = $intI + 1;
      } // Fim while

      fclose($arquivoImp);
      //====================================================================================
   }
}
//------------------------- Fim I250

$restaurar = new ConferirChavesBG;
$restaurar->verificarParidade()

?>

