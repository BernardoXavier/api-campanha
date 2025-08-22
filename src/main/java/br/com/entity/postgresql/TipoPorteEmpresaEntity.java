package br.com.entity.postgresql;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;

@Entity
@Table(name = "tipo_porte_empresa")
public class TipoPorteEmpresaEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_porte_empresa")
    public Long codPorteEmpresa;

    @Column(name = "dsc_porte_empresa")
    public String dscPorteEmpresa;

}
