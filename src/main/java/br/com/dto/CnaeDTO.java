package br.com.dto;


import br.com.domain.CnaeRegra;

public class CnaeDTO {

    public Long id;

    public String codCnae;

    public String dscCnae;

    public Long fkSeqCnae;

    public CnaeRegra cnaeRegra;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodCnae() {
        return codCnae;
    }

    public void setCodCnae(String codCnae) {
        this.codCnae = codCnae;
    }

    public String getDscCnae() {
        return dscCnae;
    }

    public void setDscCnae(String dscCnae) {
        this.dscCnae = dscCnae;
    }

    public Long getFkSeqCnae() {
        return fkSeqCnae;
    }

    public void setFkSeqCnae(Long fkSeqCnae) {
        this.fkSeqCnae = fkSeqCnae;
    }

    public CnaeRegra getCnaeRegra() {
        return cnaeRegra;
    }

    public void setCnaeRegra(CnaeRegra cnaeRegra) {
        this.cnaeRegra = cnaeRegra;
    }
}
