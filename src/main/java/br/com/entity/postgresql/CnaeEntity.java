package br.com.entity.postgresql;


import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;

@Entity
@Table(name = "cnae")
public class CnaeEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seq_cnae")
    public Long id;

    @Column(name = "cod_cnae")
    public String codCnae;

    @Column(name = "dsc_cnae")
    public String dscCnae;

    @Column(name = "fk_seq_cnae")
    public Long fkSeqCnae;

    public CnaeEntity() {
    }

    public CnaeEntity(Long id, String codCnae, String dscCnae, Long fkSeqCnae) {
        this.id = id;
        this.codCnae = codCnae;
        this.dscCnae = dscCnae;
        this.fkSeqCnae = fkSeqCnae;
    }
}
