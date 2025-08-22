package br.com.entity.oracle;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "SORTEIO_FAIXA")
public class FaixaSorteioEntity extends PanacheEntityBase {

    @Column(name = "SEQ_SORTEIO_FAIXA")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long seqSorteioFaixa;

    @Column(name = "DAT_INICIO")
    public LocalDate datInicio;

    @Column(name = "DAT_FIM")
    public LocalDate datFim;

    @Column(name = "SEQ_SORTEIO")
    public Long seqSorteio;

    @Column(name = "VLR_MINIMO")
    public BigDecimal vlrMinimo;

    @Column(name = "VLR_MAXIMO")
    public BigDecimal vlrMaximo;

    @Column(name = "VLR_FAIXA")
    public BigDecimal vlrFaixa;


}


