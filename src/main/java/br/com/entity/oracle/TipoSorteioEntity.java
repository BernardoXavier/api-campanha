package br.com.entity.oracle;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;

@Entity
@Table(name = "DOM_TIPO_SORTEIO")
public class TipoSorteioEntity extends PanacheEntityBase {
    @Column(name = "COD_TIPO_SORTEIO")
    @Id
    public Long codigo;


    @Column(name = "DSC_TIPO_SORTEIO")
    public String dscTipoSorteio;

}


