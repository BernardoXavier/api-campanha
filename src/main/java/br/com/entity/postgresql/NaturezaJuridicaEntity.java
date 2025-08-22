package br.com.entity.postgresql;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;

@Entity
@Table(name = "natureza_juridica")
public class NaturezaJuridicaEntity extends PanacheEntityBase {

    @Id
    @Column(name = "seq_natureza_juridica")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "cod_natureza_juridica")
    public String codNaturezaJurica;

    @Column(name = "dsc_natureza_juridica")
    public String dscNaturezaJuridica;

    @OneToOne
    @JoinColumn(name = "cod_grupo_nat_juridica", foreignKey = @ForeignKey(name = "fk_grupo_nat_jur_r_nat_jur"))
    public GrupoNaturezaJuridicaEntity grupoNaturezaJuridica;
}
