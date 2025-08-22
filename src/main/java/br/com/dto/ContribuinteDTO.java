package br.com.dto;


import java.time.LocalDate;

public class ContribuinteDTO {

    private String dscCpfCnpj;
    private String dscRazaoSocial;
    private String dscIe;
    private Long calendario;
    private Long porteEmpresa;
    private String dscNomeFantasia;
    private Long classificacao;
    private Long origemCadastro;

    public String getDscCpfCnpj() {
        return dscCpfCnpj;
    }

    public void setDscCpfCnpj(String dscCpfCnpj) {
        this.dscCpfCnpj = dscCpfCnpj;
    }

    public String getDscRazaoSocial() {
        return dscRazaoSocial;
    }

    public void setDscRazaoSocial(String dscRazaoSocial) {
        this.dscRazaoSocial = dscRazaoSocial;
    }

    public String getDscIe() {
        return dscIe;
    }

    public void setDscIe(String dscIe) {
        this.dscIe = dscIe;
    }

    public Long getCalendario() {
        return calendario;
    }

    public void setCalendario(Long calendario) {
        this.calendario = calendario;
    }

    public Long getPorteEmpresa() {
        return porteEmpresa;
    }

    public void setPorteEmpresa(Long porteEmpresa) {
        this.porteEmpresa = porteEmpresa;
    }

    public String getDscNomeFantasia() {
        return dscNomeFantasia;
    }

    public void setDscNomeFantasia(String dscNomeFantasia) {
        this.dscNomeFantasia = dscNomeFantasia;
    }

    public Long getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(Long classificacao) {
        this.classificacao = classificacao;
    }

    public Long getOrigemCadastro() {
        return origemCadastro;
    }

    public void setOrigemCadastro(Long origemCadastro) {
        this.origemCadastro = origemCadastro;
    }
}
