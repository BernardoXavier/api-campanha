package br.com.entity.oracle;

import jakarta.persistence.*;

@Entity
@Table(name = "DOM_DIA_SEMANA")
public class DiaSemanaEntity {
    @Column(name = "COD_DIA_SEMANA")
    @Id
    public Long codigo;

    @Column(name = "DSC_DIA_SEMANA")
    public String descricao;
}
