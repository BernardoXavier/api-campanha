package br.com.entity.oracle;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "SORTEIO_CADASTRO_EXCLUDENTE")
public class CadastroExcludentesSorteioEntity extends PanacheEntityBase {

    @Column(name = "SEQ_REGISTRO")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long seqRegistro;

    @Column(name = "DAT_INICIO")
    public LocalDate datInicio;

    @Column(name = "DAT_FIM")
    public LocalDate datFim;

    @Column(name = "SEQ_CADASTRO")
    public Long seqCadastro;

    @Column(name = "SEQ_SORTEIO")
    public Long seqSorteio;

    @Column(name = "CLOB_MOTIVO")
    public String dscMotivo;

}


