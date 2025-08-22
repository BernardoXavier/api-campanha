package br.com.entity.oracle;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "SORTEIO")
public class SorteioEntity extends PanacheEntityBase {
    @Column(name = "SEQ_SORTEIO")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    public Long seqSorteio;

    @Column(name = "SEQ_CADASTRO")
    public Long seqCadastro;

    @Column(name = "SEQ_APROVADOR")
    public Long seqAprovador;

    @Column(name = "COD_TIPO_SORTEIO")
    public Long codTipoSorteio;

    @Column(name = "DAT_REGISTRO")
    public LocalDateTime datRegistro;

    @Column(name = "DAT_INICIO")
    public LocalDateTime datInicio;

    @Column(name = "DAT_FIM")
    public LocalDateTime datFim;
    @Column(name = "DAT_PREVISTO_SORTEIO")
    public LocalDateTime datPrevistoSorteio;

    @Column(name = "DSC_OBJETIVO")
    public String dscObjetivo;

    @Column(name = "DSC_CRITERIOS")
    public String dscCriterios;

    @Column(name = "DSC_CAMPANHA")
    public String dscCampanha;

    @Column(name = "DSC_SITE_CAMPANHA")
    public String dscSiteCampanha;

    @Column(name= "NUM_EXIGIR_RECOLHIMENTO")
    public Long numExigirRecolhimento;

    @Column(name = "DAT_ULT_DIA_RESGATE")
    public LocalDateTime datUltDiaResgate;

    @Column(name = "DAT_SORTEIO_REALIZADA")
    public LocalDateTime datSorteioRealizada;

    @Column(name = "DAT_FIM_PARTICIPACAO")
    public LocalDateTime datFimParticipacao;

    @Column(name = "DAT_ULT_DIA_REGULAMENTO")
    public LocalDateTime datUltDiaRegulamento;

    @Column(name = "VLR_UNICO")
    public BigDecimal vlrUnico;
    @Column(name = "VRL_MIN_DOC_FISCAL")
    public BigDecimal vrlMinDocFiscal;

    @Column(name = "COD_SITUACAO_SORTEIO")
    public Long codSituacaoSorteio;

    @Column(name = "DSC_URL_REGULAMENTO")
    public String dscUrlRegulamento;

    @Column(name = "NUM_SIMPLES_NACIONAL")
    public Long numSimplesNacional;

    @Column(name = "NUM_TERMO_ACEITE")
    public Long numTermoAceite;

    @Column(name = "NUM_SERVIDOR_ESTADO")
    public Long numServidorEstado;

    @Column(name = "NUM_METODO_CALCULO_VLR")
    public Long numMetodoCalculo;

    @Column(name = "NUM_METODO_APURACAO_VLR")
    public Long numMetodoApuracao;

    @Column(name = "NUM_AUTORIZA_CNPJ")
    public Long numAutorizaCNPJ;

    @Column(name = "VLR_LIMITE_MAX_TRANSACAO")
    public BigDecimal vlrLimiteMaxTransacao;

    @Column(name = "COD_MIDIA_DIVULGACAO")
    public Long codMidiaDivulgacao;





}


