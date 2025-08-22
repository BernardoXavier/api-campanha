package br.com.entity.oracle;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;

@Entity
@Table(name = "DOM_SITUACAO_SORTEIO")
public class SituacaoSorteioEntity extends PanacheEntityBase {
    @Column(name = "COD_SITUACAO_SORTEIO")
    @Id
    public Long codigo;


    @Column(name = "DSC_SITUACAO_SORTEIO")
    public String dscSituacaoSorteio;

}


