package br.com.entity.postgresql;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;

@Entity
@Table(name = "grupo_nat_juridica")
public class GrupoNaturezaJuridicaEntity extends PanacheEntityBase {

    @Id
    @Column(name = "cod_grupo_nat_juridica")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "dsc_grupo_nat_juridica")
    public String dscGrupoNatJuridica;

}
