package br.com.entity.oracle;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;

@Entity
@Table(name = "CNAE")
public class CnaeEntity extends PanacheEntityBase {

    @Column(name = "SEQ_CNAE")
    @Id
    public Long seqCnae;

    @Column(name = "COD_CNAE")
    public String codCnae;

    @Column(name = "DSC_CNAE")
    public String dscCnae;

    @Column(name = "FK_SEQ_CNAE")
    public Long fkSeqCnae;


}


