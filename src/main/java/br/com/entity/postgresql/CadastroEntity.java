package br.com.entity.postgresql;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "cadastro")
public class CadastroEntity extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seq_cadastro")
    public Long codigo;

    @Column(name = "dsc_cpfcnpj")
    public String cpfCnpj;

    @Column(name = "dsc_nome_cadastro")
    public String nomeCadastro;

    @Column(name = "num_tipo_pessoa")
    public Integer tipoPessoa;

    @Column(name = "num_teste")
    public int numTeste;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seq_calendario")
    public CalCadastroEntity calendario;

    @JoinColumn(name = "cod_origem_cadastro")
    @ManyToOne(fetch = FetchType.LAZY)
    public OrigemCadastroEntity origemCadastro;

    public static List<CadastroEntity> findOrdered() {
        return find("ORDER BY seq_cadastro").list();
    }

    public Long getCodigo() {
        return codigo;
    }
}
