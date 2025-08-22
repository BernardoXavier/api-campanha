package br.com.entity.postgresql;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "cal_cadastro")
@NamedQueries({
        @NamedQuery(name = "CalCadastroEntity.findAnoMesDia", query = "from CalCadastroEntity c where c.ano = :ano and c.mes= :mes and c.dia=:dia"),
})
public class CalCadastroEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seq_cal_cadastro")
    public Long codigo;

    @Column(name = "num_ano")
    public Integer ano;

    @Column(name = "dat_registro")
    public LocalDate date;

    @Column(name = "num_situacao")
    public int status;

    @Column(name = "num_mes")
    public Integer mes;

    @Column(name = "num_dia")
    public Integer dia;

    public static List<CalCadastroEntity> findOrdered() {
        return find("ORDER BY seq_cal_cadastro").list();
    }
}
