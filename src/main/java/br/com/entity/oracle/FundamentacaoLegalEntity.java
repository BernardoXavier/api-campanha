package br.com.entity.oracle;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "FUNDAMENTACAO_LEGAL")
public class FundamentacaoLegalEntity extends PanacheEntityBase {

    @Column(name = "SEQ_FUNDA_LEGAL")
    @Id
    public Long seqFundamentacaoLegal;

    @Column(name = "DSC_FUNDA_LEGAL")
    public String dscFundamentacaoLegal;

    @Column(name = "DAT_REGISTRO")
    public LocalDate datRegistro;

    @Column(name = "DSC_OBS")
    public String dscObservacao;

}


