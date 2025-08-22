package br.com.service;

import br.com.dto.*;
import br.com.entity.oracle.*;
import br.com.exceptions.GlobalException;
import br.com.mapper.SorteioMapper;
import br.com.repository.SorteioRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@ApplicationScoped
public class SorteioService {

    @Inject
    SorteioRepository repository;

    @Transactional
    public SorteioDTO salvarEditarSorteio(SorteioDTO dto) {
        // Em aprovação recebe situacao 1
        Long codSituacaoSorteio = 1L;
        SorteioDTO campanhaDTO;
        if (dto.getSeqSorteio() == null) {
            campanhaDTO = createSorteio(dto, codSituacaoSorteio);
        } else if (dto.getSeqSorteio() != null) {
            campanhaDTO = updateSorteio(dto, codSituacaoSorteio);
        } else {
            throw new GlobalException("Não é possivel enviar Campanha para Análise de Impacto.");
        }
        return campanhaDTO;
    }

    @Transactional
    public SorteioDTO enviarAnaliseImpacto(SorteioDTO dto, Long tipoRegistro) {
        // Analise de Impacto recebe situacao 2
        Long codSituacaoSorteio = 2L;
        SorteioDTO campanhaDTO;
        if (tipoRegistro == 1L) {
            campanhaDTO = createSorteio(dto, codSituacaoSorteio);
        } else if (tipoRegistro == 2L) {
            campanhaDTO = updateSorteio(dto, codSituacaoSorteio);
        } else {
            throw new GlobalException("Não é possivel enviar Campanha para Análise de Impacto.");
        }
        return campanhaDTO;
    }

    @Transactional
    public SorteioDTO enviarAprovacao(SorteioDTO dto, Long tipoRegistro) {
        // Aprovacao recebe situacao 3
        Long codSituacaoSorteio = 3L;
        SorteioDTO campanhaDTO;
        if (tipoRegistro == 1L) {
            campanhaDTO = createSorteio(dto, codSituacaoSorteio);
        } else if (tipoRegistro == 2L) {
            campanhaDTO = updateSorteio(dto, codSituacaoSorteio);
        } else {
            throw new GlobalException("Não é possivel enviar Campanha para Aprovação.");
        }
        return campanhaDTO;
    }



    @Transactional
    public SorteioDTO createSorteio(SorteioDTO dto, Long codSituacaoSorteio) {

        SorteioEntity entity = new SorteioEntity();
        entity = SorteioMapper.dtoToEntity(dto, entity);

        entity.codSituacaoSorteio = codSituacaoSorteio;

        entity.seqCadastro = buscaCadastro(dto.getCadastroRegistro().getCodigo());

        entity.persist();

        gerarTipoNotaFiscal(dto, entity);

        gerarFundamentacaoLegal(dto, entity);

        gerarPorteEmpresaExcludentes(dto, entity);

        gerarNaturezaJuridicaExcludentes(dto, entity);

        gerarCnaesExcludentes(dto, entity);

        gerarCadastrosExcludentes(dto, entity);

        gerarFaixasSorteio(dto, entity);

        gerarDivulgacaoSorteio(dto, entity);

        return SorteioMapper.entityToDto(entity);
    }

    @Transactional
    public SorteioDTO updateSorteio(SorteioDTO dto, Long codSituacaoSorteio) {

        SorteioEntity entity = SorteioEntity.findById(dto.getSeqSorteio());
        entity = SorteioMapper.dtoToEntity(dto, entity);

        entity.codSituacaoSorteio = codSituacaoSorteio;

        entity.seqCadastro = buscaCadastro(dto.getCadastroRegistro().getCodigo());

        entity.persist();

        editarTipoNotaFiscal(dto, entity);

        editarFundamentacaoLegal(dto, entity);

        editarPorteEmpresaExcludentes(dto, entity);

        editarNaturezaJuridicaExcludentes(dto, entity);

        editarCnaesExcludentes(dto, entity);

        editarCadastrosExcludentes(dto, entity);

        editarFaixasSorteio(dto, entity);

        editarDivulgacaoSorteio(dto, entity);

        return buscaSorteioPorId(entity.seqSorteio);

    }

    private static Long buscaCadastro(Long seqCadastro){
        Optional<br.com.entity.postgresql.CadastroEntity> cadastroPostGres = br.com.entity.postgresql.CadastroEntity.findByIdOptional(seqCadastro);

        if (cadastroPostGres.isPresent()) {
            Optional<CadastroEntity> cadastroOracle = CadastroEntity.findByIdOptional(seqCadastro);

            if (cadastroOracle.isEmpty()){
                br.com.entity.postgresql.CadastroEntity cadastroEntity = cadastroPostGres.get();
                CadastroEntity newCadastroOracle = new CadastroEntity();
                newCadastroOracle.codigo = cadastroEntity.getCodigo();
                newCadastroOracle.dscNomeCadastro = cadastroEntity.nomeCadastro;
                newCadastroOracle.cpfCnpj = cadastroEntity.cpfCnpj;
                newCadastroOracle.numTeste = cadastroEntity.numTeste;

                newCadastroOracle.calendario = buscaCalendario(cadastroEntity);
                newCadastroOracle.codOrigemCadastro = cadastroEntity.origemCadastro.codigo;
                newCadastroOracle.numTipoPessoa = cadastroEntity.tipoPessoa;

                newCadastroOracle.persist();
            }
        }
        return seqCadastro;


    }

    private static CalendarioEntity buscaCalendario(br.com.entity.postgresql.CadastroEntity cadastroEntity) {
        CalendarioEntity calendario = new CalendarioEntity();
        if (cadastroEntity != null && cadastroEntity.calendario != null) {
            int numAno = cadastroEntity.calendario.ano;
            int numMes = cadastroEntity.calendario.mes;
            int numDia = cadastroEntity.calendario.dia;
            calendario.numAno = numAno;
            calendario.numMes = numMes;
            calendario.numDia = numDia;
            DiaSemanaEntity diaSemana = new DiaSemanaEntity();
            diaSemana.codigo = (long) LocalDate.of(numAno, numMes, numDia).getDayOfWeek().getValue();

            calendario.diaSemana = diaSemana;
            calendario.datRegistro = LocalDateTime.now();

            CalendarioEntity calendarioEntityDB = CalendarioEntity.find("Select c from CalendarioEntity c " +
                    " where c.numAno = ?1 " +
                    " and c.numMes = ?2 " +
                    " and c.numDia = ?3 ", numAno, numMes, numDia).firstResult();

            if (calendarioEntityDB == null) {
                calendario.persistAndFlush();
            } else {
                calendario.seqIdCalendario = calendarioEntityDB.seqIdCalendario;
            }
        }
        return calendario;
    }

    private static void gerarTipoNotaFiscal(SorteioDTO dto, SorteioEntity entity) {
        if (!dto.getListTipoNf().isEmpty()) {
            for (Long codNF : dto.getListTipoNf()) {
                DocFiscalSorteioEntity docFiscalSorteioEntity = new DocFiscalSorteioEntity();
                docFiscalSorteioEntity.codDocumentoFsical = codNF;
                docFiscalSorteioEntity.seqSorteio = entity.seqSorteio;
                docFiscalSorteioEntity.datInicio = LocalDate.now();
                docFiscalSorteioEntity.persist();
            }
        }
    }

    private static void editarTipoNotaFiscal(SorteioDTO dto, SorteioEntity entity){
        inativarTipoNotaFiscal(entity.seqSorteio);
        gerarTipoNotaFiscal(dto, entity);
    }

    private static void inativarTipoNotaFiscal(Long seqSorteio){
        DocFiscalSorteioEntity docFiscalSorteioEntity = DocFiscalSorteioEntity.find(
                "Select doc from DocFiscalSorteioEntity doc " +
                        " where doc.seqSorteio = ?1 " +
                        " and doc.datFim is null ", seqSorteio).firstResult();

        if (docFiscalSorteioEntity != null ) {
            docFiscalSorteioEntity.datFim = LocalDate.now();
            docFiscalSorteioEntity.persistAndFlush();
        }
    }

    private static void gerarFundamentacaoLegal(SorteioDTO dto, SorteioEntity entity) {
        if (!dto.getListFundamentacaoLegal().isEmpty()) {
            for (Long codfundamentacao : dto.getListFundamentacaoLegal()) {
                Integer seqFundLegal = Math.toIntExact(codfundamentacao);

                br.com.entity.postgresql.FundamentacaoLegalEntity fundamentacaoLegalPostGres = br.com.entity.postgresql.FundamentacaoLegalEntity.findById(seqFundLegal);

                if (fundamentacaoLegalPostGres != null) {
                    br.com.entity.oracle.FundamentacaoLegalEntity fundamentacaoLegalOracle = br.com.entity.oracle.FundamentacaoLegalEntity.findById(codfundamentacao);

                    if (fundamentacaoLegalOracle == null) {
                        fundamentacaoLegalOracle = new br.com.entity.oracle.FundamentacaoLegalEntity();
                        fundamentacaoLegalOracle.seqFundamentacaoLegal = codfundamentacao;
                        fundamentacaoLegalOracle.dscFundamentacaoLegal = fundamentacaoLegalPostGres.descricao;
                        fundamentacaoLegalOracle.dscObservacao = fundamentacaoLegalPostGres.observacao;
                        fundamentacaoLegalOracle.datRegistro = LocalDate.now();

                        fundamentacaoLegalOracle.persistAndFlush();
                    }

                }

                LegalidadeSorteioEntity legalidadeSorteioEntity = new LegalidadeSorteioEntity();
                legalidadeSorteioEntity.seqFundamentacaoLegal = codfundamentacao;
                legalidadeSorteioEntity.seqSorteio = entity.seqSorteio;
                legalidadeSorteioEntity.datInicio = LocalDate.now();
                legalidadeSorteioEntity.persistAndFlush();
            }
        }
    }

    private static void editarFundamentacaoLegal(SorteioDTO dto, SorteioEntity entity){
        inativarFundamentacaoLegal(entity.seqSorteio);
        gerarFundamentacaoLegal(dto, entity);
    }

    private static void inativarFundamentacaoLegal(Long seqSorteio){
        LegalidadeSorteioEntity legalidadeSorteioEntity = LegalidadeSorteioEntity.find(
                "Select ls from LegalidadeSorteioEntity ls " +
                        " where ls.seqSorteio = ?1 " +
                        " and ls.datFim is null ", seqSorteio).firstResult();

        if (legalidadeSorteioEntity != null ) {
            legalidadeSorteioEntity.datFim = LocalDate.now();
            legalidadeSorteioEntity.persistAndFlush();
        }
    }


    private static void gerarPorteEmpresaExcludentes(SorteioDTO dto, SorteioEntity entity) {
        if (!dto.getListPorteEmpresa().isEmpty()) {
            for (Long codPorteEmpresa : dto.getListPorteEmpresa()) {
                PorteEmpresaSorteioEntity porteEmpresaSorteioEntity = new PorteEmpresaSorteioEntity();
                porteEmpresaSorteioEntity.seqPorteEmpresa = codPorteEmpresa;
                porteEmpresaSorteioEntity.seqSorteio = entity.seqSorteio;
                porteEmpresaSorteioEntity.datInicio = LocalDate.now();
                porteEmpresaSorteioEntity.persist();
            }
        }
    }

    private static void editarPorteEmpresaExcludentes(SorteioDTO dto, SorteioEntity entity){
        inativarPorteEmpresaExcludentes(entity.seqSorteio);
        gerarPorteEmpresaExcludentes(dto, entity);
    }

    private static void inativarPorteEmpresaExcludentes(Long seqSorteio){
        PorteEmpresaSorteioEntity porteEmpresaSorteioEntity = PorteEmpresaSorteioEntity.find(
                "Select pe from PorteEmpresaSorteioEntity pe " +
                        " where pe.seqSorteio = ?1 " +
                        " and pe.datFim is null ", seqSorteio).firstResult();

        if (porteEmpresaSorteioEntity != null ) {
            porteEmpresaSorteioEntity.datFim = LocalDate.now();
            porteEmpresaSorteioEntity.persistAndFlush();
        }
    }

    private static void gerarNaturezaJuridicaExcludentes(SorteioDTO dto, SorteioEntity entity) {
        if (!dto.getListNaturezaJuridica().isEmpty()) {
            for (Long codNaturezaJuridica : dto.getListNaturezaJuridica()) {
                NaturezaJuridicaSorteioEntity naturezaJuridicaSorteioEntity = new NaturezaJuridicaSorteioEntity();
                naturezaJuridicaSorteioEntity.seqNaturezaJuridica = codNaturezaJuridica;
                naturezaJuridicaSorteioEntity.seqSorteio = entity.seqSorteio;
                naturezaJuridicaSorteioEntity.datInicio = LocalDate.now();
                naturezaJuridicaSorteioEntity.persist();
            }
        }
    }

    private static void editarNaturezaJuridicaExcludentes(SorteioDTO dto, SorteioEntity entity){
        inativarNaturezaJuridicaExcludentes(entity.seqSorteio);
        gerarNaturezaJuridicaExcludentes(dto, entity);
    }

    private static void inativarNaturezaJuridicaExcludentes(Long seqSorteio){
        NaturezaJuridicaSorteioEntity naturezaJuridicaSorteioEntity = NaturezaJuridicaSorteioEntity.find(
                "Select nj from NaturezaJuridicaSorteioEntity nj " +
                        " where nj.seqSorteio = ?1 " +
                        " and nj.datFim is null ", seqSorteio).firstResult();

        if (naturezaJuridicaSorteioEntity != null ) {
            naturezaJuridicaSorteioEntity.datFim = LocalDate.now();
            naturezaJuridicaSorteioEntity.persistAndFlush();
        }
    }

    private static void gerarCnaesExcludentes(SorteioDTO dto, SorteioEntity entity) {
        if (!dto.getListCnaeExcludentes().isEmpty()) {
            for (CnaeDTO cnae : dto.getListCnaeExcludentes()) {

                br.com.entity.postgresql.CnaeEntity cnaePostGres = br.com.entity.postgresql.CnaeEntity.findById(cnae.id);

                if (cnaePostGres != null) {
                    CnaeEntity cnaeOracle = CnaeEntity.findById(cnae.id);
                    if (cnaeOracle == null) {
                        CnaeEntity cnaeEntity = new CnaeEntity();
                        cnaeEntity.seqCnae = cnae.id;
                        cnaeEntity.codCnae = cnaePostGres.codCnae;
                        cnaeEntity.dscCnae = cnaePostGres.dscCnae;

                        cnaeEntity.persist();
                    }

                }


                CnaeSorteioEntity cnaeSorteioEntity = new CnaeSorteioEntity();
                cnaeSorteioEntity.seqCnae = cnae.getId();
                cnaeSorteioEntity.seqSorteio = entity.seqSorteio;
                cnaeSorteioEntity.datInicio = LocalDate.now();
                cnaeSorteioEntity.persist();
            }
        }
    }

    private static void editarCnaesExcludentes(SorteioDTO dto, SorteioEntity entity){
        inativarCnaesExcludentes(entity.seqSorteio);
        gerarCnaesExcludentes(dto, entity);
    }

    private static void inativarCnaesExcludentes(Long seqSorteio){
        CnaeSorteioEntity cnaeSorteioEntity = CnaeSorteioEntity.find(
                "Select cs from CnaeSorteioEntity cs " +
                        " where cs.seqSorteio = ?1 " +
                        " and cs.datFim is null ", seqSorteio).firstResult();

        if (cnaeSorteioEntity != null ) {
            cnaeSorteioEntity.datFim = LocalDate.now();
            cnaeSorteioEntity.persistAndFlush();
        }
    }

    private static void gerarCadastrosExcludentes(SorteioDTO dto, SorteioEntity entity) {
        if (!dto.getCadastrosExcludentes().isEmpty()) {
            for (CadastroExcludenteSorteioDTO cadastroExcludente : dto.getCadastrosExcludentes()) {
                CadastroExcludentesSorteioEntity cadastroExcludentesSorteioEntity = new CadastroExcludentesSorteioEntity();
                cadastroExcludentesSorteioEntity.seqCadastro = buscaCadastro(cadastroExcludente.getSeqCadastro());
                cadastroExcludentesSorteioEntity.seqSorteio = entity.seqSorteio;
                cadastroExcludentesSorteioEntity.dscMotivo = cadastroExcludente.getDscMotivo();
                cadastroExcludentesSorteioEntity.datInicio = LocalDate.now();
                cadastroExcludentesSorteioEntity.persist();
            }
        }
    }

    private static void editarCadastrosExcludentes(SorteioDTO dto, SorteioEntity entity){
        inativarCadastrosExcludentes(entity.seqSorteio);
        gerarCadastrosExcludentes(dto, entity);
    }

    private static void inativarCadastrosExcludentes(Long seqSorteio){
        CadastroExcludentesSorteioEntity cadastroExcludentesSorteioEntity = CadastroExcludentesSorteioEntity.find(
                "Select cse from CadastroExcludentesSorteioEntity cse " +
                        " where cse.seqSorteio = ?1 " +
                        " and cse.datFim is null ", seqSorteio).firstResult();

        if (cadastroExcludentesSorteioEntity != null ) {
            cadastroExcludentesSorteioEntity.datFim = LocalDate.now();
            cadastroExcludentesSorteioEntity.persistAndFlush();
        }
    }

    private static void gerarFaixasSorteio(SorteioDTO dto, SorteioEntity entity) {
        if (!dto.getFaixaEscalonadaSorteio().isEmpty()) {
            for (FaixaEscalonadaSorteioDTO faixaSorteio : dto.getFaixaEscalonadaSorteio()) {
                FaixaSorteioEntity faixaSorteioEntity = new FaixaSorteioEntity();
                faixaSorteioEntity.seqSorteio = entity.seqSorteio;
                faixaSorteioEntity.vlrFaixa = faixaSorteio.getVlrFaixa();
                faixaSorteioEntity.vlrMinimo = faixaSorteio.getVlrMinimo();
                faixaSorteioEntity.vlrMaximo = faixaSorteio.getVlrMaximo();
                faixaSorteioEntity.datInicio = LocalDate.now();

                faixaSorteioEntity.persist();
            }
        }
    }

    private static void editarFaixasSorteio(SorteioDTO dto, SorteioEntity entity){
        inativarFaixasSorteio(entity.seqSorteio);
        gerarFaixasSorteio(dto, entity);
    }

    private static void inativarFaixasSorteio(Long seqSorteio){
        FaixaSorteioEntity faixaSorteioEntity = FaixaSorteioEntity.find(
                "Select fs from FaixaSorteioEntity fs " +
                        " where fs.seqSorteio = ?1 " +
                        " and fs.datFim is null ", seqSorteio).firstResult();

        if (faixaSorteioEntity != null ) {
            faixaSorteioEntity.datFim = LocalDate.now();
            faixaSorteioEntity.persistAndFlush();
        }

    }

    private static void gerarDivulgacaoSorteio(SorteioDTO dto, SorteioEntity entity) {
        List<Long> listDivulgacao = new ArrayList<>();

        if (dto.isAvisoDomicilioEletronicoContribuinte()){
            listDivulgacao.add(1L);
        }

        if (dto.isPublicacaoMidiasSociaisInstituicao()){
           listDivulgacao.add(2L);
        }
        if (dto.isPublicacaoMidiasSociaisTerceiros()){
            listDivulgacao.add(3L);
        }
        if (dto.getUrlPortalCampanha() != null) {
            listDivulgacao.add(4L);
        }

        if (!listDivulgacao.isEmpty()) {
            for (Long codDivulgacao : listDivulgacao) {
                DivulgacaoSorteioEntity divulgacaoSorteioEntity = new DivulgacaoSorteioEntity();
                divulgacaoSorteioEntity.codMidiaDivulgacao = codDivulgacao;
                divulgacaoSorteioEntity.seqSorteio = entity.seqSorteio;
                divulgacaoSorteioEntity.datInicio = LocalDate.now();
                if (codDivulgacao == 4L) {
                    divulgacaoSorteioEntity.dscUrlDivulgacao = dto.getUrlPortalCampanha();
                }
                divulgacaoSorteioEntity.persist();
            }
        }
    }

    private static void editarDivulgacaoSorteio(SorteioDTO dto, SorteioEntity entity){
        inativarDivulgacaoSorteio(entity.seqSorteio);
        gerarDivulgacaoSorteio(dto, entity);
    }

    private static void inativarDivulgacaoSorteio(Long seqSorteio){
        DivulgacaoSorteioEntity divulgacaoSorteioEntity = DivulgacaoSorteioEntity.find(
                "Select ds from DivulgacaoSorteioEntity ds " +
                        " where ds.seqSorteio = ?1 " +
                        " and ds.datFim is null ", seqSorteio).firstResult();


        if (divulgacaoSorteioEntity != null ) {
            divulgacaoSorteioEntity.datFim = LocalDate.now();
            divulgacaoSorteioEntity.persistAndFlush();
        }

    }

    public SorteioDTO buscaSorteioPorId(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public SorteioDTO ativarSorteio(Long seqCadastro,Long seqSorteio) {
        SorteioEntity sorteioEntity = SorteioEntity.findById(seqSorteio);

        if (validaSorteio(sorteioEntity)) {
            sorteioEntity.seqAprovador = buscaCadastro(seqCadastro);
            sorteioEntity.codSituacaoSorteio = 4L;
            sorteioEntity.datInicio = LocalDateTime.now();
            sorteioEntity.persistAndFlush();

            return repository.findById(seqSorteio);
        }
        else {
            throw new GlobalException("Não é possivel ativar Campanha, código inválido");
        }

    }

    private static boolean validaSorteio(SorteioEntity sorteioEntity) {

        if (sorteioEntity != null && (sorteioEntity.codSituacaoSorteio == 1 || sorteioEntity.codSituacaoSorteio == 3)) {
            return true;
        } else {
            throw new GlobalException("Não é possivel ativar Campanha, Status inválido");
        }
    }


    public Map<String, Object> listarSorteiosPaginado(int pagina, int tamanhoPagina){
        List<SorteioDTO> sorteios = repository.filtrarSorteioPaginado(pagina-1, tamanhoPagina);


        Map<String, Object> allSorteioPaginado = new HashMap<>();
        allSorteioPaginado.put("sorteios", sorteios);
        allSorteioPaginado.put("pagina", pagina);
        allSorteioPaginado.put("tamanhoPagina", tamanhoPagina);
        allSorteioPaginado.put("totalElementos", repository.countSorteio());

        return allSorteioPaginado;
    }

    public List<TipoSorteioDTO> listarTipoSorteio() {
        return repository.listarTipoSorteio();

    }

    public List<SituacaoSorteioDTO> listarSituacaoSorteio() {
        return repository.listarSituacaoSorteio();

    }

    public List<br.com.entity.postgresql.FundamentacaoLegalEntity> listarFundamentacoesLegais(){
        return repository.listarFundamentacoesLegais();
    }

    public List<br.com.entity.postgresql.TipoPorteEmpresaEntity> listarPorteEmpresa(){
        return repository.listarPorteEmpresa();
    }

    public List<br.com.entity.postgresql.NaturezaJuridicaEntity> listarNaturezaJuridica(){
        return repository.listarNaturezaJuridica();
    }

    public List<DomDocumentoFiscalEntity> listarNotaFiscal(){
        return repository.listarNotaFiscal();
    }

    public boolean isCodigoTipoSorteioEmUso(int codTipoSorteio) {
        return repository.isCodigoTipoSorteioEmUso(codTipoSorteio);
    }

    public boolean isCodigoSituacaoSorteioEmUso(int codSituacaoSorteio) {
        return repository.isCodigoSituacaoSorteioEmUso(codSituacaoSorteio);
    }
}
