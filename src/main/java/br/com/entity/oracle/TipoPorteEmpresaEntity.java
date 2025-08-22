package br.com.entity.oracle;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;

@Entity
@Table(name = "TIPO_PORTE_EMPRESA")
public class TipoPorteEmpresaEntity extends PanacheEntityBase {
    @Column(name = "COD_PORTE_EMPRESA")
    @Id
    public Long codigo;


    @Column(name = "DSC_PORTE_EMPRESA")
    public String dscPorteEmpresa;

}


