package br.com.dto;


import java.time.LocalDate;

public class CadastroDTO {

    private String dscCpfCnpj;
    private String dscNomeCadastro;
    private String telefoneContato;

    private LocalDate datNascimento;

    private String dscNomeMae;

    private String dscEmail;

    private String dscOrigemCadastro;

    private Long numTipoPessoa;

    public String getDscCpfCnpj() {
        return dscCpfCnpj;
    }

    public void setDscCpfCnpj(String dscCpfCnpj) {
        this.dscCpfCnpj = dscCpfCnpj;
    }

    public String getTelefoneContato() {
        return telefoneContato;
    }

    public void setTelefoneContato(String telefoneContato) {
        this.telefoneContato = telefoneContato;
    }

    public LocalDate getDatNascimento() {
        return datNascimento;
    }

    public void setDatNascimento(LocalDate datNascimento) {
        this.datNascimento = datNascimento;
    }

    public String getDscNomeCadastro() {
        return dscNomeCadastro;
    }

    public void setDscNomeCadastro(String dscNomeCadastro) {
        this.dscNomeCadastro = dscNomeCadastro;
    }

    public String getDscNomeMae() {
        return dscNomeMae;
    }

    public void setDscNomeMae(String dscNomeMae) {
        this.dscNomeMae = dscNomeMae;
    }

    public String getDscEmail() {
        return dscEmail;
    }

    public void setDscEmail(String dscEmail) {
        this.dscEmail = dscEmail;
    }

    public String getDscOrigemCadastro() {
        return dscOrigemCadastro;
    }

    public void setDscOrigemCadastro(String dscOrigemCadastro) {
        this.dscOrigemCadastro = dscOrigemCadastro;
    }

    public Long getNumTipoPessoa() {
        return numTipoPessoa;
    }

    public void setNumTipoPessoa(Long numTipoPessoa) {
        this.numTipoPessoa = numTipoPessoa;
    }
}
