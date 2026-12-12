package javacalamusteste;

/**
 * Modelo de dados de um Histórico Contábil (tabela historicos no banco H2).
 */
public class HistoricosDados {

    private Integer codigohistorico;
    private String textohistorico;

    public HistoricosDados() {
        this.codigohistorico = 0;
        this.textohistorico = "";
    }

    public HistoricosDados(int codigohistorico, String textohistorico) {
        this.codigohistorico = codigohistorico;
        this.textohistorico = textohistorico == null ? "" : textohistorico.trim();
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
        this.textohistorico = textohistorico == null ? "" : textohistorico.trim();
    }
}
