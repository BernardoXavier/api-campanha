package br.com.domain;

import br.com.dto.CnaeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CnaeRegra {

    private Long codigo;

    private int numRisco;

    private BigDecimal vlrCapitalFinal;

    private BigDecimal vlrCapitalInicial;

    private LocalDate datRegistro;

    private int numAtiva;

    private CnaeDTO cnaeDTO;

    private LocalDate datFim;

    private int numVistoria;

    private int numDocContribuinte;

    private int numDelegacia;

    private int numBaixaTse;

    private int numSedeOutraUf;

    private int numAplicaMei;

    private int numGeraIcms;

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public int getNumRisco() {
        return numRisco;
    }

    public void setNumRisco(int numRisco) {
        this.numRisco = numRisco;
    }

    public BigDecimal getVlrCapitalFinal() {
        return vlrCapitalFinal;
    }

    public void setVlrCapitalFinal(BigDecimal vlrCapitalFinal) {
        this.vlrCapitalFinal = vlrCapitalFinal;
    }

    public BigDecimal getVlrCapitalInicial() {
        return vlrCapitalInicial;
    }

    public void setVlrCapitalInicial(BigDecimal vlrCapitalInicial) {
        this.vlrCapitalInicial = vlrCapitalInicial;
    }

    public LocalDate getDatRegistro() {
        return datRegistro;
    }

    public void setDatRegistro(LocalDate datRegistro) {
        this.datRegistro = datRegistro;
    }

    public int getNumAtiva() {
        return numAtiva;
    }

    public void setNumAtiva(int numAtiva) {
        this.numAtiva = numAtiva;
    }

    public CnaeDTO getCnaeDTO() {
        return cnaeDTO;
    }

    public void setCnaeDTO(CnaeDTO cnaeDTO) {
        this.cnaeDTO = cnaeDTO;
    }

    public LocalDate getDatFim() {
        return datFim;
    }

    public void setDatFim(LocalDate datFim) {
        this.datFim = datFim;
    }

    public int getNumVistoria() {
        return numVistoria;
    }

    public void setNumVistoria(int numVistoria) {
        this.numVistoria = numVistoria;
    }

    public int getNumDocContribuinte() {
        return numDocContribuinte;
    }

    public void setNumDocContribuinte(int numDocContribuinte) {
        this.numDocContribuinte = numDocContribuinte;
    }

    public int getNumDelegacia() {
        return numDelegacia;
    }

    public void setNumDelegacia(int numDelegacia) {
        this.numDelegacia = numDelegacia;
    }

    public int getNumBaixaTse() {
        return numBaixaTse;
    }

    public void setNumBaixaTse(int numBaixaTse) {
        this.numBaixaTse = numBaixaTse;
    }

    public int getNumSedeOutraUf() {
        return numSedeOutraUf;
    }

    public void setNumSedeOutraUf(int numSedeOutraUf) {
        this.numSedeOutraUf = numSedeOutraUf;
    }

    public int getNumAplicaMei() {
        return numAplicaMei;
    }

    public void setNumAplicaMei(int numAplicaMei) {
        this.numAplicaMei = numAplicaMei;
    }

    public int getNumGeraIcms() {
        return numGeraIcms;
    }

    public void setNumGeraIcms(int numGeraIcms) {
        this.numGeraIcms = numGeraIcms;
    }
}
