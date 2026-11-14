/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javacalamusteste;

/**
 *
 * @author Otto
 */
public class HistoricosDados {
     Integer codigohistorico;
     String textohistorico;

    public HistoricosDados(int codigohistoric, String textohistorico)
    {
         this.codigohistorico  = codigohistorico;
         this.textohistorico = textohistorico;    
    }
    public HistoricosDados()
    {

    }

    public Integer getCodigohistorico() {
        return codigohistorico;
    }

    public void setCodigohistorico(Integer codigohistorico) {
        this.codigohistorico = codigohistorico;
    }

    public String getTextohistorico() {
        return textohistorico;
    }

    public void setTextohistorico(String textohistorico) {
        this.textohistorico = textohistorico;
    }
  
    
}
