package br.com.dto;


import br.com.domain.Cadastro;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class SorteioDTO {

    private TipoSorteioDTO tipoSorteio;

    private Cadastro cadastroRegistro;

    private Cadastro cadastroAprovador;

    private Long seqSorteio;

    private String dscNomePublico;

    private SituacaoSorteioDTO situacaoSorteio;

    private String dscObjetivo;

    private String dscParticipacaoDesqualificacao;

    private LocalDateTime datInicio;

    private LocalDateTime datUltimoDiaResgate;

    private LocalDateTime datSorteioRealizada;

    private LocalDateTime datUltDiaRegulamento;

    private LocalDateTime datFimParticipacao;

    private LocalDateTime datFim;

    private BigDecimal vrlMinimoNF;

    private List<Long> listTipoNf;

    private String dscUrlRegulamento;

    private List<Long> listFundamentacaoLegal;

    private boolean simplesNacional;

    private List<Long> listPorteEmpresa;

    private List<Long> listNaturezaJuridica;

    private boolean participacaoPessoaJuridica;

    private List<CnaeDTO> listCnaeExcludentes;

    private boolean termoAceite;

    private boolean servidorPublicoEstadual;

    private List<CadastroExcludenteSorteioDTO> cadastrosExcludentes;

    private Long metodoCalculoCupom;

    private Long metodoApuracaoCupom;

    private boolean exigirRecolimento;

    private BigDecimal valorUnicoCupom;

    private List<FaixaEscalonadaSorteioDTO> faixaEscalonadaSorteio;

    private BigDecimal limiteMaximoTransacao;

    private boolean avisoDomicilioEletronicoContribuinte;

    private boolean publicacaoMidiasSociaisInstituicao;

    private boolean publicacaoMidiasSociaisTerceiros;

    private String urlPortalCampanha;

    private Long codMidiaDivulgacao;

    public TipoSorteioDTO getTipoSorteio() {
        return tipoSorteio;
    }

    public void setTipoSorteio(TipoSorteioDTO tipoSorteio) {
        this.tipoSorteio = tipoSorteio;
    }

    public Cadastro getCadastroRegistro() {
        return cadastroRegistro;
    }

    public void setCadastroRegistro(Cadastro cadastroRegistro) {
        this.cadastroRegistro = cadastroRegistro;
    }

    public Long getSeqSorteio() {
        return seqSorteio;
    }

    public void setSeqSorteio(Long seqSorteio) {
        this.seqSorteio = seqSorteio;
    }

    public String getDscNomePublico() {
        return dscNomePublico;
    }

    public void setDscNomePublico(String dscNomePublico) {
        this.dscNomePublico = dscNomePublico;
    }

    public SituacaoSorteioDTO getSituacaoSorteio() {
        return situacaoSorteio;
    }

    public void setSituacaoSorteio(SituacaoSorteioDTO situacaoSorteio) {
        this.situacaoSorteio = situacaoSorteio;
    }

    public String getDscObjetivo() {
        return dscObjetivo;
    }

    public void setDscObjetivo(String dscObjetivo) {
        this.dscObjetivo = dscObjetivo;
    }

    public String getDscParticipacaoDesqualificacao() {
        return dscParticipacaoDesqualificacao;
    }

    public void setDscParticipacaoDesqualificacao(String dscParticipacaoDesqualificacao) {
        this.dscParticipacaoDesqualificacao = dscParticipacaoDesqualificacao;
    }

    public LocalDateTime getDatInicio() {
        return datInicio;
    }

    public void setDatInicio(LocalDateTime datInicio) {
        this.datInicio = datInicio;
    }

    public LocalDateTime getDatUltimoDiaResgate() {
        return datUltimoDiaResgate;
    }

    public void setDatUltimoDiaResgate(LocalDateTime datUltimoDiaResgate) {
        this.datUltimoDiaResgate = datUltimoDiaResgate;
    }

    public LocalDateTime getDatSorteioRealizada() {
        return datSorteioRealizada;
    }

    public void setDatSorteioRealizada(LocalDateTime datSorteioRealizada) {
        this.datSorteioRealizada = datSorteioRealizada;
    }

    public LocalDateTime getDatUltDiaRegulamento() {
        return datUltDiaRegulamento;
    }

    public void setDatUltDiaRegulamento(LocalDateTime datUltDiaRegulamento) {
        this.datUltDiaRegulamento = datUltDiaRegulamento;
    }

    public LocalDateTime getDatFimParticipacao() {
        return datFimParticipacao;
    }

    public void setDatFimParticipacao(LocalDateTime datFimParticipacao) {
        this.datFimParticipacao = datFimParticipacao;
    }

    public LocalDateTime getDatFim() {
        return datFim;
    }

    public void setDatFim(LocalDateTime datFim) {
        this.datFim = datFim;
    }

    public BigDecimal getVrlMinimoNF() {
        return vrlMinimoNF;
    }

    public void setVrlMinimoNF(BigDecimal vrlMinimoNF) {
        this.vrlMinimoNF = vrlMinimoNF;
    }

    public List<Long> getListTipoNf() {
        return listTipoNf;
    }

    public void setListTipoNf(List<Long> listTipoNf) {
        this.listTipoNf = listTipoNf;
    }

    public String getDscUrlRegulamento() {
        return dscUrlRegulamento;
    }

    public void setDscUrlRegulamento(String dscUrlRegulamento) {
        this.dscUrlRegulamento = dscUrlRegulamento;
    }

    public List<Long> getListFundamentacaoLegal() {
        return listFundamentacaoLegal;
    }

    public void setListFundamentacaoLegal(List<Long> listFundamentacaoLegal) {
        this.listFundamentacaoLegal = listFundamentacaoLegal;
    }

    public boolean isSimplesNacional() {
        return simplesNacional;
    }

    public void setSimplesNacional(boolean simplesNacional) {
        this.simplesNacional = simplesNacional;
    }

    public List<Long> getListPorteEmpresa() {
        return listPorteEmpresa;
    }

    public void setListPorteEmpresa(List<Long> listPorteEmpresa) {
        this.listPorteEmpresa = listPorteEmpresa;
    }

    public List<Long> getListNaturezaJuridica() {
        return listNaturezaJuridica;
    }

    public void setListNaturezaJuridica(List<Long> listNaturezaJuridica) {
        this.listNaturezaJuridica = listNaturezaJuridica;
    }

    public boolean isParticipacaoPessoaJuridica() {
        return participacaoPessoaJuridica;
    }

    public void setParticipacaoPessoaJuridica(boolean participacaoPessoaJuridica) {
        this.participacaoPessoaJuridica = participacaoPessoaJuridica;
    }

    public List<CnaeDTO> getListCnaeExcludentes() {
        return listCnaeExcludentes;
    }

    public void setListCnaeExcludentes(List<CnaeDTO> listCnaeExcludentes) {
        this.listCnaeExcludentes = listCnaeExcludentes;
    }

    public boolean isTermoAceite() {
        return termoAceite;
    }

    public void setTermoAceite(boolean termoAceite) {
        this.termoAceite = termoAceite;
    }

    public boolean isServidorPublicoEstadual() {
        return servidorPublicoEstadual;
    }

    public void setServidorPublicoEstadual(boolean servidorPublicoEstadual) {
        this.servidorPublicoEstadual = servidorPublicoEstadual;
    }

    public List<CadastroExcludenteSorteioDTO> getCadastrosExcludentes() {
        return cadastrosExcludentes;
    }

    public void setCadastrosExcludentes(List<CadastroExcludenteSorteioDTO> cadastrosExcludentes) {
        this.cadastrosExcludentes = cadastrosExcludentes;
    }

    public Long getMetodoCalculoCupom() {
        return metodoCalculoCupom;
    }

    public void setMetodoCalculoCupom(Long metodoCalculoCupom) {
        this.metodoCalculoCupom = metodoCalculoCupom;
    }

    public Long getMetodoApuracaoCupom() {
        return metodoApuracaoCupom;
    }

    public void setMetodoApuracaoCupom(Long metodoApuracaoCupom) {
        this.metodoApuracaoCupom = metodoApuracaoCupom;
    }

    public boolean isExigirRecolimento() {
        return exigirRecolimento;
    }

    public void setExigirRecolimento(boolean exigirRecolimento) {
        this.exigirRecolimento = exigirRecolimento;
    }

    public BigDecimal getValorUnicoCupom() {
        return valorUnicoCupom;
    }

    public void setValorUnicoCupom(BigDecimal valorUnicoCupom) {
        this.valorUnicoCupom = valorUnicoCupom;
    }

    public List<FaixaEscalonadaSorteioDTO> getFaixaEscalonadaSorteio() {
        return faixaEscalonadaSorteio;
    }

    public void setFaixaEscalonadaSorteio(List<FaixaEscalonadaSorteioDTO> faixaEscalonadaSorteio) {
        this.faixaEscalonadaSorteio = faixaEscalonadaSorteio;
    }

    public BigDecimal getLimiteMaximoTransacao() {
        return limiteMaximoTransacao;
    }

    public void setLimiteMaximoTransacao(BigDecimal limiteMaximoTransacao) {
        this.limiteMaximoTransacao = limiteMaximoTransacao;
    }

    public boolean isAvisoDomicilioEletronicoContribuinte() {
        return avisoDomicilioEletronicoContribuinte;
    }

    public void setAvisoDomicilioEletronicoContribuinte(boolean avisoDomicilioEletronicoContribuinte) {
        this.avisoDomicilioEletronicoContribuinte = avisoDomicilioEletronicoContribuinte;
    }

    public boolean isPublicacaoMidiasSociaisInstituicao() {
        return publicacaoMidiasSociaisInstituicao;
    }

    public void setPublicacaoMidiasSociaisInstituicao(boolean publicacaoMidiasSociaisInstituicao) {
        this.publicacaoMidiasSociaisInstituicao = publicacaoMidiasSociaisInstituicao;
    }

    public boolean isPublicacaoMidiasSociaisTerceiros() {
        return publicacaoMidiasSociaisTerceiros;
    }

    public void setPublicacaoMidiasSociaisTerceiros(boolean publicacaoMidiasSociaisTerceiros) {
        this.publicacaoMidiasSociaisTerceiros = publicacaoMidiasSociaisTerceiros;
    }

    public String getUrlPortalCampanha() {
        return urlPortalCampanha;
    }

    public void setUrlPortalCampanha(String urlPortalCampanha) {
        this.urlPortalCampanha = urlPortalCampanha;
    }

    public Long getCodMidiaDivulgacao() {
        return codMidiaDivulgacao;
    }

    public void setCodMidiaDivulgacao(Long codMidiaDivulgacao) {
        this.codMidiaDivulgacao = codMidiaDivulgacao;
    }

    public Cadastro getCadastroAprovador() {
        return cadastroAprovador;
    }

    public void setCadastroAprovador(Cadastro cadastroAprovador) {
        this.cadastroAprovador = cadastroAprovador;
    }
}
