package br.com.entity.postgresql;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;

@Entity
@Table(name = "origem_cadastro")
public class OrigemCadastroEntity extends PanacheEntityBase {

    @Id
    @Column(name = "cod_origem_cadastro")
    @JsonProperty("codOrigemCadastro")
    public Long codigo;

    @Column(name = "dsc_origem_cadastro")
    @JsonProperty("dscOrigemCadastro")
    public String descricao;

    @Column(name = "num_interessado")
    @JsonProperty("numInteressado")
    public int numInteressado;

    @Override
    public String toString() {
        return "OrigemCadastroEntity{" +
                "codigo=" + codigo +
                ", descricao='" + descricao + '\'' +
                '}';
    }
}
