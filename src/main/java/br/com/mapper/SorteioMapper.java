package br.com.mapper;

import br.com.domain.Cadastro;
import br.com.dto.*;
import br.com.entity.oracle.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SorteioMapper {
    public static SorteioEntity dtoToEntity(SorteioDTO dto, SorteioEntity entity) {

        if(Objects.nonNull(dto)){

            if (dto.getSeqSorteio() != null ) {
                entity.seqSorteio = dto.getSeqSorteio();
            }

            entity.datRegistro = LocalDateTime.now();
            entity.datInicio = dto.getDatInicio();
            entity.datFim = dto.getDatFim();

            entity.datUltDiaResgate = dto.getDatUltimoDiaResgate();
            entity.datSorteioRealizada = dto.getDatSorteioRealizada();
            entity.datFimParticipacao = dto.getDatFimParticipacao();
            entity.datUltDiaRegulamento = dto.getDatUltDiaRegulamento();

            entity.codTipoSorteio = dto.getTipoSorteio().getCodTipoSorteio();
            entity.codSituacaoSorteio = dto.getSituacaoSorteio().getCodSituacaoSorteio();
            entity.dscObjetivo = dto.getDscObjetivo();
            entity.dscCriterios = dto.getDscParticipacaoDesqualificacao();
            entity.dscCampanha = dto.getDscNomePublico();
            entity.vlrUnico = dto.getValorUnicoCupom();
            entity.vrlMinDocFiscal = dto.getVrlMinimoNF();
            entity.dscUrlRegulamento = dto.getDscUrlRegulamento();
            entity.numSimplesNacional = dto.isSimplesNacional() ? 1L : 0L;
            entity.numTermoAceite = dto.isTermoAceite() ? 1L : 0L;
            entity.numServidorEstado = dto.isServidorPublicoEstadual() ? 1L : 0L;
            entity.numMetodoCalculo = dto.getMetodoCalculoCupom();
            entity.numExigirRecolhimento = dto.isExigirRecolimento() ? 1L : 0L;
            entity.numMetodoApuracao = dto.getMetodoApuracaoCupom();
            entity.vlrLimiteMaxTransacao = dto.getLimiteMaximoTransacao() != null ? dto.getLimiteMaximoTransacao() : null;
            entity.numAutorizaCNPJ = dto.isParticipacaoPessoaJuridica() ? 1L : 0L;
            entity.codMidiaDivulgacao = dto.getCodMidiaDivulgacao();
            entity.dscSiteCampanha = dto.getUrlPortalCampanha();


        }

        return entity;
    }

    public static SorteioDTO entityToDto(SorteioEntity entity) {
        SorteioDTO dto = null;

        if(Objects.nonNull(entity)){

            dto = new SorteioDTO();

            if (entity.seqSorteio != null ){
                dto.setSeqSorteio(entity.seqSorteio);
            }

            dto.setCadastroRegistro(getCadastro(entity.seqCadastro));

            if (entity.seqAprovador != null) {
                dto.setCadastroAprovador(getCadastro(entity.seqAprovador));
            }

            dto.setTipoSorteio(getTipoSorteio(entity));
            dto.setDscNomePublico(entity.dscCampanha);

            dto.setSituacaoSorteio(getSituacaoSorteio(entity));
            dto.setDscObjetivo(entity.dscObjetivo);
            dto.setDscParticipacaoDesqualificacao(entity.dscCriterios);
            dto.setDatInicio(entity.datInicio);
            dto.setDatFim(entity.datFim);
            dto.setDatUltimoDiaResgate(entity.datUltDiaResgate);
            dto.setDatUltDiaRegulamento(entity.datUltDiaRegulamento);
            dto.setDatFimParticipacao(entity.datFimParticipacao);
            dto.setDatSorteioRealizada(entity.datSorteioRealizada);
            dto.setVrlMinimoNF(entity.vrlMinDocFiscal);

            dto.setListTipoNf(getListTipoNf(entity));
            dto.setListFundamentacaoLegal(getListFundamentacao(entity));
            dto.setListPorteEmpresa(getListPorteEmpresa(entity));
            dto.setListNaturezaJuridica(getListNaturezaJuridica(entity));
            dto.setListCnaeExcludentes(getListCnaeSorteio(entity));
            dto.setCadastrosExcludentes(getListCadastrosExcludentes(entity));
            dto.setFaixaEscalonadaSorteio(getListFaixas(entity));

            buscarDivulgacaoSorteio(dto, entity);

            dto.setDscUrlRegulamento(entity.dscUrlRegulamento);
            dto.setSimplesNacional(entity.numSimplesNacional == 1L);
            dto.setParticipacaoPessoaJuridica(entity.numAutorizaCNPJ == 1L);
            dto.setTermoAceite(entity.numTermoAceite == 1L);
            dto.setServidorPublicoEstadual(entity.numServidorEstado == 1L);
            dto.setMetodoCalculoCupom(entity.numMetodoCalculo);
            dto.setMetodoApuracaoCupom(entity.numMetodoApuracao);
            dto.setExigirRecolimento(entity.numExigirRecolhimento == 1L);
            dto.setValorUnicoCupom(entity.vlrUnico);
            dto.setLimiteMaximoTransacao(entity.vlrLimiteMaxTransacao);
            dto.setCodMidiaDivulgacao(entity.codMidiaDivulgacao);

        }

        return dto;
    }

    private static SituacaoSorteioDTO getSituacaoSorteio(SorteioEntity entity) {
        SituacaoSorteioDTO situacaoSorteio = new SituacaoSorteioDTO();
        SituacaoSorteioEntity situacaoSorteioEntity = SituacaoSorteioEntity.findById(entity.codSituacaoSorteio);
        situacaoSorteio.setCodSituacaoSorteio(situacaoSorteioEntity.codigo);
        situacaoSorteio.setDscSituacaoSorteio(situacaoSorteioEntity.dscSituacaoSorteio);
        return situacaoSorteio;
    }

    private static TipoSorteioDTO getTipoSorteio(SorteioEntity entity) {
        TipoSorteioDTO tipoSorteio = new TipoSorteioDTO();
        TipoSorteioEntity tipoSorteioEntity = TipoSorteioEntity.findById(entity.codTipoSorteio);
        tipoSorteio.setCodTipoSorteio(tipoSorteioEntity.codigo);
        tipoSorteio.setDscTipoSorteio(tipoSorteioEntity.dscTipoSorteio);

        return tipoSorteio;
    }

    private static Cadastro getCadastro(Long seqCadastro) {
        Cadastro cadastro = new Cadastro();
        CadastroEntity cadastroEntity = CadastroEntity.findById(seqCadastro);
        cadastro.setCodigo(cadastroEntity.codigo);
        cadastro.setCpfCnpj(cadastroEntity.cpfCnpj);
        cadastro.setDscNomeCadastro(cadastroEntity.dscNomeCadastro);
        return cadastro;
    }

    private static List<Long> getListTipoNf(SorteioEntity entity){
        List<Long> listDocFiscal = new ArrayList<>();
        List<DocFiscalSorteioEntity> listDocFiscalSorteio = DocFiscalSorteioEntity.find(" Select dcs from DocFiscalSorteioEntity dcs " +
                " where dcs.seqSorteio = ?1 " +
                "and dcs.datFim is null  ", entity.seqSorteio).list();

        if (!listDocFiscalSorteio.isEmpty()) {
            for (DocFiscalSorteioEntity docFiscalSorteio : listDocFiscalSorteio ) {
                listDocFiscal.add(docFiscalSorteio.codDocumentoFsical);
            }
            return listDocFiscal;

        } else {
            return null;
        }
    }

    private static List<Long> getListFundamentacao(SorteioEntity entity){
        List<Long> listLegalidades = new ArrayList<>();
        List<LegalidadeSorteioEntity> listLegalidadeSorteio = LegalidadeSorteioEntity.find(" Select ls from LegalidadeSorteioEntity ls " +
                " where ls.seqSorteio = ?1 " +
                " and ls.datFim is null  ", entity.seqSorteio).list();

        if (!listLegalidadeSorteio.isEmpty()) {
            for (LegalidadeSorteioEntity legalidadeSorteio : listLegalidadeSorteio ) {
                listLegalidades.add(legalidadeSorteio.seqFundamentacaoLegal);
            }
            return listLegalidades;

        } else {
            return null;
        }
    }

    private static List<Long> getListPorteEmpresa(SorteioEntity entity){
        List<Long> listPorteEmpresa = new ArrayList<>();
        List<PorteEmpresaSorteioEntity> listPorteEmpresaEntity = PorteEmpresaSorteioEntity.find(" Select pes from PorteEmpresaSorteioEntity pes " +
                " where pes.seqSorteio = ?1 " +
                " and pes.datFim is null  ", entity.seqSorteio).list();

        if (!listPorteEmpresaEntity.isEmpty()) {
            for (PorteEmpresaSorteioEntity porteEmpresaSorteio : listPorteEmpresaEntity ) {
                listPorteEmpresa.add(porteEmpresaSorteio.seqPorteEmpresa);
            }
            return listPorteEmpresa;

        } else {
            return null;
        }
    }

    private static List<Long> getListNaturezaJuridica(SorteioEntity entity){
        List<Long> listNaturezaJuridica = new ArrayList<>();
        List<NaturezaJuridicaSorteioEntity> listNaturezaJuridicaEntity = NaturezaJuridicaSorteioEntity.find(
                " Select njs from NaturezaJuridicaSorteioEntity njs " +
                        " where njs.seqSorteio = ?1 " +
                        " and njs.datFim is null  ", entity.seqSorteio).list();

        if (!listNaturezaJuridicaEntity.isEmpty()) {
            for (NaturezaJuridicaSorteioEntity naturezaJuridicaSorteio : listNaturezaJuridicaEntity ) {
                listNaturezaJuridica.add(naturezaJuridicaSorteio.seqNaturezaJuridica);
            }
            return listNaturezaJuridica;

        } else {
            return null;
        }
    }

    private static List<CnaeDTO> getListCnaeSorteio(SorteioEntity entity){
        List<CnaeDTO> listCnaeDto = new ArrayList<>();
        List<CnaeSorteioEntity> listCnaeSorteioEntity = CnaeSorteioEntity.find(
                " Select cnaes from CnaeSorteioEntity cnaes " +
                        " where cnaes.seqSorteio = ?1 " +
                        " and cnaes.datFim is null  ", entity.seqSorteio).list();

        if (!listCnaeSorteioEntity.isEmpty()) {
            for (CnaeSorteioEntity cnaeSorteioEntity : listCnaeSorteioEntity ) {
                listCnaeDto.add(getCnaeEntityToDto(cnaeSorteioEntity));
            }
            return listCnaeDto;

        } else {
            return null;
        }
    }

    private static List<CadastroExcludenteSorteioDTO> getListCadastrosExcludentes(SorteioEntity entity){
        List<CadastroExcludenteSorteioDTO> listCadastrosExcludentes = new ArrayList<>();
        List<CadastroExcludentesSorteioEntity> listCadastrosExcludentesEntity = CadastroExcludentesSorteioEntity.find(
                " Select ces from CadastroExcludentesSorteioEntity ces " +
                        " where ces.seqSorteio = ?1 " +
                        " and ces.datFim is null  ", entity.seqSorteio).list();

        if (!listCadastrosExcludentesEntity.isEmpty()) {
            for (CadastroExcludentesSorteioEntity cadastroExcludenteEntity : listCadastrosExcludentesEntity ) {
                listCadastrosExcludentes.add(getCadastroExcludenteEntityToDto(cadastroExcludenteEntity));
            }
            return listCadastrosExcludentes;

        } else {
            return null;
        }
    }

    private static List<FaixaEscalonadaSorteioDTO> getListFaixas(SorteioEntity entity){
        List<FaixaEscalonadaSorteioDTO> listFaixasDto = new ArrayList<>();
        List<FaixaSorteioEntity> listFaixaSorteioEntity = FaixaSorteioEntity.find(
                " Select fs from FaixaSorteioEntity fs " +
                        " where fs.seqSorteio = ?1 " +
                        " and fs.datFim is null  ", entity.seqSorteio).list();

        if (!listFaixaSorteioEntity.isEmpty()) {
            for (FaixaSorteioEntity faixaSorteioEntity : listFaixaSorteioEntity ) {
                listFaixasDto.add(getFaixaSorteioEntityToDto(faixaSorteioEntity));
            }
            return listFaixasDto;

        } else {
            return null;
        }
    }

    private static void buscarDivulgacaoSorteio(SorteioDTO dto, SorteioEntity entity) {
        List<DivulgacaoSorteioEntity> listDivulgacaoSorteio = DivulgacaoSorteioEntity.find(
                "Select ds from DivulgacaoSorteioEntity ds " +
                        " where ds.seqSorteio = ?1 " +
                        " and ds.datFim is null  ", entity.seqSorteio).list();

        if (!listDivulgacaoSorteio.isEmpty()){
            for (DivulgacaoSorteioEntity divulgacaoSorteioEntity : listDivulgacaoSorteio ) {
                if (divulgacaoSorteioEntity.codMidiaDivulgacao == 1){
                    dto.setAvisoDomicilioEletronicoContribuinte(true);
                } else if (divulgacaoSorteioEntity.codMidiaDivulgacao == 2) {
                    dto.setPublicacaoMidiasSociaisInstituicao(true);
                } else if (divulgacaoSorteioEntity.codMidiaDivulgacao == 3) {
                    dto.setPublicacaoMidiasSociaisTerceiros(true);
                } else if (divulgacaoSorteioEntity.codMidiaDivulgacao == 4) {
                    dto.setUrlPortalCampanha(divulgacaoSorteioEntity.dscUrlDivulgacao);
                }

            }
        }

    }

    private static CnaeDTO getCnaeEntityToDto(CnaeSorteioEntity entity) {
        CnaeDTO dto = new CnaeDTO();

        CnaeEntity cnaeEntity = CnaeEntity.findById(entity.seqCnae);
        dto.id = cnaeEntity.seqCnae;
        dto.codCnae = cnaeEntity.codCnae;
        dto.dscCnae = cnaeEntity.dscCnae;

        return dto;
    }

    private static CadastroExcludenteSorteioDTO getCadastroExcludenteEntityToDto(CadastroExcludentesSorteioEntity entity){
        CadastroExcludenteSorteioDTO dto = new CadastroExcludenteSorteioDTO();
        CadastroEntity cadastro = CadastroEntity.findById(entity.seqCadastro);
        dto.setSeqCadastro(entity.seqCadastro);
        dto.setCpfCnpj(cadastro.cpfCnpj);
        dto.setDscNomeUsuario(cadastro.dscNomeCadastro);
        dto.setDscMotivo(entity.dscMotivo);
        return dto;
    }

    private static FaixaEscalonadaSorteioDTO getFaixaSorteioEntityToDto(FaixaSorteioEntity entity){
        FaixaEscalonadaSorteioDTO dto = new FaixaEscalonadaSorteioDTO();
        dto.setSeqSorteioFaixa(entity.seqSorteioFaixa);
        dto.setVlrFaixa(entity.vlrFaixa);
        dto.setVlrMinimo(entity.vlrMinimo);
        dto.setVlrMaximo(entity.vlrMaximo);
        return dto;
    }


}
