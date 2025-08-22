package br.com.entity.oracle;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;

@Entity
@Table(name = "NATUREZA_JURIDICA")
public class NaturezaJuridicaEntity extends PanacheEntityBase {
    @Column(name = "SEQ_NATUREZA_JURIDICA")
    @Id
    public Long seqNaturezaJuridica;


    @Column(name = "COD_NATUREZA_JURIDICA")
    public String codNaturezaJuridica;

    @Column(name = "DSC_NATUREZA_JURIDICA")
    public String dscNaturezaJuridica;

    @Column(name = "COD_GRUPO_NAT_JURIDICA")
    public Long codGrupoNaturezaJuridica;

}


