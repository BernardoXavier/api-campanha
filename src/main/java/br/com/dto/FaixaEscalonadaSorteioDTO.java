package br.com.dto;


import java.math.BigDecimal;

public class FaixaEscalonadaSorteioDTO {

    private Long seqSorteioFaixa;
    private Long seqSorteio;

    private BigDecimal vlrMinimo;

    private BigDecimal vlrMaximo;

    private BigDecimal vlrFaixa;

    public Long getSeqSorteioFaixa() {
        return seqSorteioFaixa;
    }

    public void setSeqSorteioFaixa(Long seqSorteioFaixa) {
        this.seqSorteioFaixa = seqSorteioFaixa;
    }

    public Long getSeqSorteio() {
        return seqSorteio;
    }

    public void setSeqSorteio(Long seqSorteio) {
        this.seqSorteio = seqSorteio;
    }

    public BigDecimal getVlrMinimo() {
        return vlrMinimo;
    }

    public void setVlrMinimo(BigDecimal vlrMinimo) {
        this.vlrMinimo = vlrMinimo;
    }

    public BigDecimal getVlrMaximo() {
        return vlrMaximo;
    }

    public void setVlrMaximo(BigDecimal vlrMaximo) {
        this.vlrMaximo = vlrMaximo;
    }

    public BigDecimal getVlrFaixa() {
        return vlrFaixa;
    }

    public void setVlrFaixa(BigDecimal vlrFaixa) {
        this.vlrFaixa = vlrFaixa;
    }
}
