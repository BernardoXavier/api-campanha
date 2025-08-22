package br.com.entity.oracle;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "SORTEIO_CNAE_EXCLUDENTE")
public class CnaeSorteioEntity extends PanacheEntityBase {

    @Column(name = "SEQ_REGISTRO")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long seqRegistro;

    @Column(name = "DAT_INICIO")
    public LocalDate datInicio;

    @Column(name = "DAT_FIM")
    public LocalDate datFim;

    @Column(name = "SEQ_CNAE")
    public Long seqCnae;

    @Column(name = "SEQ_SORTEIO")
    public Long seqSorteio;



}


