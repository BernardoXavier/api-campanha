package br.com.entity.postgresql;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "fundamentacao_legal")
public class FundamentacaoLegalEntity extends PanacheEntityBase {
    @Column(name = "seq_funda_legal")
    @Id
    public Integer codigo;

    @Column(name = "dsc_funda_legal")
    public String descricao;

    @Column(name = "dsc_obs")
    public String observacao;

    @Column(name = "num_situacao")
    public int situacao;

    @Column(name = "dat_regitro")
    public LocalDate dataRegistro;
}
