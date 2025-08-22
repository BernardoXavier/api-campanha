package br.com.dto;

public class CadastroExcludenteSorteioDTO {

    public Long seqCadastro;

    public Long seqSorteio;

    public String cpfCnpj;

    public String dscNomeUsuario;

    public String dscMotivo;

    public Long getSeqCadastro() {
        return seqCadastro;
    }

    public void setSeqCadastro(Long seqCadastro) {
        this.seqCadastro = seqCadastro;
    }

    public Long getSeqSorteio() {
        return seqSorteio;
    }

    public void setSeqSorteio(Long seqSorteio) {
        this.seqSorteio = seqSorteio;
    }

    public String getDscMotivo() {
        return dscMotivo;
    }

    public void setDscMotivo(String dscMotivo) {
        this.dscMotivo = dscMotivo;
    }

    public String getCpfCnpj() {
        return cpfCnpj;
    }

    public void setCpfCnpj(String cpfCnpj) {
        this.cpfCnpj = cpfCnpj;
    }

    public String getDscNomeUsuario() {
        return dscNomeUsuario;
    }

    public void setDscNomeUsuario(String dscNomeUsuario) {
        this.dscNomeUsuario = dscNomeUsuario;
    }
}
