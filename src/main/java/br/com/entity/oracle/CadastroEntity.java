package br.com.entity.oracle;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;

@Entity
@Table(name = "CADASTRO")
public class CadastroEntity extends PanacheEntityBase {
    @Column(name = "SEQ_CADASTRO")
    @Id
    public Long codigo;

    @Column(name = "DSC_NOME_CADASTRO")
    public String dscNomeCadastro;

    @Column(name = "DSC_CPFCNPJ")
    public String cpfCnpj;

    @Column(name = "NUM_TESTE")
    public int numTeste;

    @JoinColumn(name = "SEQ_ID_CALENDARIO")
    @ManyToOne
    public CalendarioEntity calendario;

    @Column(name = "COD_ORIGEM_CADASTRO")
    public Long codOrigemCadastro;

    @Column(name = "NUM_TIPO_PESSOA")
    public Integer numTipoPessoa;
}
