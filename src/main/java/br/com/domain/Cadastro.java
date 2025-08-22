package br.com.domain;

import br.com.entity.postgresql.CalCadastroEntity;

public class Cadastro {
    private Long codigo;
    private String cpfCnpj;
    private String dscNomeCadastro;
    private Long codUnidadeAtendimento;
    private Integer tipoPessoa;
    private CalCadastroEntity calendario;
    private Boolean bloqueioCadastro;

    private OrigemCadastroAutoCadastro origemCadastro;

    private int numTeste;

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public String getCpfCnpj() {
        return cpfCnpj;
    }

    public void setCpfCnpj(String cpfCnpj) {
        this.cpfCnpj = cpfCnpj;
    }

    public Integer getTipoPessoa() {
        return tipoPessoa;
    }

    public void setTipoPessoa(Integer tipoPessoa) {
        this.tipoPessoa = tipoPessoa;
    }

    public CalCadastroEntity getCalendario() {
        return calendario;
    }

    public void setCalendario(CalCadastroEntity calendario) {
        this.calendario = calendario;
    }

    public String getDscNomeCadastro() {
        return dscNomeCadastro;
    }

    public void setDscNomeCadastro(String dscNomeCadastro) {
        this.dscNomeCadastro = dscNomeCadastro;
    }


    public Boolean getBloqueioCadastro() {
        return bloqueioCadastro;
    }

    public void setBloqueioCadastro(Boolean bloqueioCadastro) {
        this.bloqueioCadastro = bloqueioCadastro;
    }


    public Long getCodUnidadeAtendimento() {
        return codUnidadeAtendimento;
    }

    public void setCodUnidadeAtendimento(Long codUnidadeAtendimento) {
        this.codUnidadeAtendimento = codUnidadeAtendimento;
    }

    public int getNumTeste() {
        return numTeste;
    }

    public void setNumTeste(int numTeste) {
        this.numTeste = numTeste;
    }


    @Override
    public String toString() {
        return "Cadastro{" +
                "codigo=" + codigo +
                ", cpfCnpj='" + cpfCnpj + '\'' +
                ", dscNomeCadastro='" + dscNomeCadastro + '\'' +
                ", codUnidadeAtendimento=" + codUnidadeAtendimento +
                ", tipoPessoa=" + tipoPessoa +
                ", calendario=" + calendario +
                ", bloqueioCadastro=" + bloqueioCadastro +
                ", origemCadastro=" + origemCadastro +
                ", numTeste=" + numTeste +
                '}';
    }
}
