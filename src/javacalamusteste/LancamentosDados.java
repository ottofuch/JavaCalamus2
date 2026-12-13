package javacalamusteste;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Modelo de dados de um Lançamento Contábil (tabelas lancamentos e Lancamaux no banco H2).
 * Datas sempre armazenadas como String VARCHAR(8) no formato AAAAMMDD (nunca java.sql.Date / java.util.Date).
 * Valores monetários armazenados em BigDecimal com escala 2 (DECIMAL(15,2)).
 */
public class LancamentosDados {

    private long clave;
    private String datalancam;
    private int debitoreduzido;
    private String debitolongo;
    private int creditoreduzido;
    private String creditolongo;
    private BigDecimal valordebito;
    private BigDecimal valorcredito;
    private int codigohistorico;
    private String complemento;
    private long naoprimeiraformula;
    private String nomecontadebito;
    private String nomecontacredito;
    private String textocodigohistorio;
    private String valorpartida;

    public LancamentosDados() {
        this.clave = 0L;
        this.datalancam = "";
        this.debitoreduzido = 0;
        this.debitolongo = "";
        this.creditoreduzido = 0;
        this.creditolongo = "";
        this.valordebito = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        this.valorcredito = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        this.codigohistorico = 0;
        this.complemento = "";
        this.naoprimeiraformula = 0L;
        this.nomecontadebito = "";
        this.nomecontacredito = "";
        this.textocodigohistorio = "";
        this.valorpartida = "";
    }

    public LancamentosDados(
            long clave,
            String datalancam,
            int debitoreduzido,
            String debitolongo,
            int creditoreduzido,
            String creditolongo,
            BigDecimal valordebito,
            BigDecimal valorcredito,
            int codigohistorico,
            String complemento,
            long naoprimeiraformula,
            String nomecontadebito,
            String nomecontacredito,
            String textocodigohistorio,
            String valorpartida) {
        this.clave = clave;
        this.datalancam = limpar(datalancam);
        this.debitoreduzido = debitoreduzido;
        this.debitolongo = limpar(debitolongo);
        this.creditoreduzido = creditoreduzido;
        this.creditolongo = limpar(creditolongo);
        this.valordebito = normalizarValor(valordebito);
        this.valorcredito = normalizarValor(valorcredito);
        this.codigohistorico = codigohistorico;
        this.complemento = limpar(complemento);
        this.naoprimeiraformula = naoprimeiraformula;
        this.nomecontadebito = limpar(nomecontadebito);
        this.nomecontacredito = limpar(nomecontacredito);
        this.textocodigohistorio = limpar(textocodigohistorio);
        this.valorpartida = limpar(valorpartida);
    }

    public boolean isLancamentoMultiplo() {
        return naoprimeiraformula != 0L || debitoreduzido == 0 || creditoreduzido == 0;
    }

    public String getDataLancamFormatada() {
        return ValidadorData.formatarParaExibicao(datalancam);
    }

    public long getClave() {
        return clave;
    }

    public void setClave(long clave) {
        this.clave = clave;
    }

    public String getDatalancam() {
        return datalancam;
    }

    public void setDatalancam(String datalancam) {
        this.datalancam = limpar(datalancam);
    }

    public int getDebitoreduzido() {
        return debitoreduzido;
    }

    public void setDebitoreduzido(int debitoreduzido) {
        this.debitoreduzido = debitoreduzido;
    }

    public String getDebitolongo() {
        return debitolongo;
    }

    public void setDebitolongo(String debitolongo) {
        this.debitolongo = limpar(debitolongo);
    }

    public int getCreditoreduzido() {
        return creditoreduzido;
    }

    public void setCreditoreduzido(int creditoreduzido) {
        this.creditoreduzido = creditoreduzido;
    }

    public String getCreditolongo() {
        return creditolongo;
    }

    public void setCreditolongo(String creditolongo) {
        this.creditolongo = limpar(creditolongo);
    }

    public BigDecimal getValordebito() {
        return valordebito;
    }

    public void setValordebito(BigDecimal valordebito) {
        this.valordebito = normalizarValor(valordebito);
    }

    public BigDecimal getValorcredito() {
        return valorcredito;
    }

    public void setValorcredito(BigDecimal valorcredito) {
        this.valorcredito = normalizarValor(valorcredito);
    }

    public int getCodigohistorico() {
        return codigohistorico;
    }

    public void setCodigohistorico(int codigohistorico) {
        this.codigohistorico = codigohistorico;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = limpar(complemento);
    }

    public long getNaoprimeiraformula() {
        return naoprimeiraformula;
    }

    public void setNaoprimeiraformula(long naoprimeiraformula) {
        this.naoprimeiraformula = naoprimeiraformula;
    }

    public String getNomecontadebito() {
        return nomecontadebito;
    }

    public void setNomecontadebito(String nomecontadebito) {
        this.nomecontadebito = limpar(nomecontadebito);
    }

    public String getNomecontacredito() {
        return nomecontacredito;
    }

    public void setNomecontacredito(String nomecontacredito) {
        this.nomecontacredito = limpar(nomecontacredito);
    }

    public String getTextocodigohistorio() {
        return textocodigohistorio;
    }

    public void setTextocodigohistorio(String textocodigohistorio) {
        this.textocodigohistorio = limpar(textocodigohistorio);
    }

    public String getValorpartida() {
        return valorpartida;
    }

    public void setValorpartida(String valorpartida) {
        this.valorpartida = limpar(valorpartida);
    }

    private static BigDecimal normalizarValor(BigDecimal valor) {
        return (valor == null ? BigDecimal.ZERO : valor).setScale(2, RoundingMode.HALF_UP);
    }

    private static String limpar(String s) {
        return s == null ? "" : s.trim();
    }
}
