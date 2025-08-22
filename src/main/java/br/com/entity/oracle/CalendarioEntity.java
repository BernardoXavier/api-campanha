package br.com.entity.oracle;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "CALENDARIO")
public class CalendarioEntity extends PanacheEntityBase {

    @Column(name = "SEQ_ID_CALENDARIO")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long seqIdCalendario;

    @Column(name = "NUM_DIA")
    public Integer numDia;

    @Column(name = "NUM_MES")
    public Integer numMes;

    @Column(name = "NUM_ANO")
    public Integer numAno;

    @JoinColumn(name = "COD_DIA_SEMANA")
    @ManyToOne
    public DiaSemanaEntity diaSemana;

    @Column(name = "DAT_REGISTRO")
    public LocalDateTime datRegistro;
}
