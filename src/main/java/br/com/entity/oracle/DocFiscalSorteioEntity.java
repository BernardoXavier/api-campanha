package br.com.entity.oracle;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "SORTEIO_DOC_FISCAL")
public class DocFiscalSorteioEntity extends PanacheEntityBase {

    @Column(name = "SEQ_REGISTRO")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long seqRegistro;

    @Column(name = "COD_DOCUMENTO_FISCAL")
    public Long codDocumentoFsical;

    @Column(name = "SEQ_SORTEIO")
    public Long seqSorteio;

    @Column(name = "DAT_INICIO")
    public LocalDate datInicio;

    @Column(name = "DAT_FIM")
    public LocalDate datFim;

}


