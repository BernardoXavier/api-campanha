package br.com.entity.oracle;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;


@Entity
@Table(name = "DOM_DOCUMENTO_FISCAL")
public class DomDocumentoFiscalEntity extends PanacheEntityBase {
    @Column(name = "COD_DOCUMENTO_FISCAL")
    @Id
    public Integer codigo;

    @Column(name = "DSC_DOCUMENTO_FISCAL")
    public String dscDocumentoFiscal;

    @Column(name = "COD_FORMATO_ARQUIVO")
    public String codFormatoArquivo;

    @Column(name = "DSC_MODELO_DOCUMENTO")
    public String dscModeloDocumento;

}
