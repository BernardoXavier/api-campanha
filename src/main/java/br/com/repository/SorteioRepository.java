package br.com.repository;

import br.com.dto.SituacaoSorteioDTO;
import br.com.dto.SorteioDTO;
import br.com.dto.TipoSorteioDTO;
import br.com.entity.oracle.*;
import br.com.mapper.SituacaoSorteioMapper;
import br.com.mapper.SorteioMapper;
import br.com.mapper.TipoSorteioMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@ApplicationScoped
public class SorteioRepository {

    @Transactional
    public SorteioDTO create(SorteioDTO dto) {
        SorteioEntity sorteioEntity =  new SorteioEntity();
        sorteioEntity = SorteioMapper.dtoToEntity(dto, sorteioEntity);

        SorteioEntity.persist(sorteioEntity);

        return SorteioMapper.entityToDto(sorteioEntity);
    }

    public SorteioDTO findById(Long id) {
        Optional<SorteioEntity> sorteioEntity = SorteioEntity.findByIdOptional(id);

        SorteioDTO sorteioDTO = SorteioMapper.entityToDto(sorteioEntity
                .orElseThrow(() -> new NotFoundException("Não foi encontrado nenhum Sorteio com este ID!")));

        return sorteioDTO;
    }

    public List<SorteioDTO> filtrarSorteioPaginado(int pagina, int tamanhoPagina) {
        String sql = getQuerySorteio();

        List<SorteioEntity> sorteioEntities = SorteioEntity
                .find(sql)
                .page(pagina, tamanhoPagina).list();

        return sorteioEntities.stream().map(SorteioMapper::entityToDto).collect(Collectors.toList());
    }

    public long countSorteio() {
        String sql = getQuerySorteio();

        return SorteioEntity.find(sql).count();
    }

    private String getQuerySorteio() {
        String query;

            query = "SELECT s FROM SorteioEntity s " +
                    "WHERE 1 = 1 ";

        return query;
    }

    public List<TipoSorteioDTO> listarTipoSorteio(){
        List<TipoSorteioEntity> tipoSorteioEntities = TipoSorteioEntity.findAll().list();
        return tipoSorteioEntities.stream().map(TipoSorteioMapper::entityToDto).collect(Collectors.toList());
    }

    public List<SituacaoSorteioDTO> listarSituacaoSorteio(){
        List<SituacaoSorteioEntity> situacaoSorteioEntities = SituacaoSorteioEntity.findAll().list();
        return situacaoSorteioEntities.stream().map(SituacaoSorteioMapper::entityToDto).collect(Collectors.toList());
    }

    public List<br.com.entity.postgresql.FundamentacaoLegalEntity> listarFundamentacoesLegais(){
        String query = "SELECT fl FROM FundamentacaoLegalEntity fl " +
                "WHERE 1 = 1 ";

        return br.com.entity.postgresql.FundamentacaoLegalEntity
                .find(query)
                .list();
    }

    public List<br.com.entity.postgresql.TipoPorteEmpresaEntity> listarPorteEmpresa(){
        String query = "SELECT pe FROM TipoPorteEmpresaEntity pe " +
                "WHERE 1 = 1 ";

        return TipoPorteEmpresaEntity
                .find(query)
                .list();
    }

    public List<br.com.entity.postgresql.NaturezaJuridicaEntity> listarNaturezaJuridica(){
        String query = "SELECT nj FROM NaturezaJuridicaEntity nj " +
                "WHERE 1 = 1 ";

        return NaturezaJuridicaEntity
                .find(query)
                .list();
    }

    public List<DomDocumentoFiscalEntity> listarNotaFiscal(){
        String query = "SELECT df FROM DomDocumentoFiscalEntity df " +
                "WHERE df.dscModeloDocumento is not null  ";

        return DomDocumentoFiscalEntity
                .find(query)
                .list();
    }

    public boolean isCodigoTipoSorteioEmUso(int codTipoSorteio) {
        return SorteioEntity.count("codTipoSorteio = ?1", (long) codTipoSorteio) > 0;
    }

    public boolean isCodigoSituacaoSorteioEmUso(int codSituacaoSorteio) {
        return SorteioEntity.count("codSituacaoSorteio = ?1", (long) codSituacaoSorteio) > 0;
    }
}
