package br.com.mapper;

import br.com.dto.SituacaoSorteioDTO;
import br.com.entity.oracle.SituacaoSorteioEntity;

import java.util.Objects;

public class SituacaoSorteioMapper {
    public static SituacaoSorteioEntity dtoToEntity(SituacaoSorteioDTO dto) {
        SituacaoSorteioEntity entity = null;

        if(Objects.nonNull(dto)){
            entity = new SituacaoSorteioEntity();
            entity.codigo = dto.getCodSituacaoSorteio();
            entity.dscSituacaoSorteio = dto.getDscSituacaoSorteio();
        }

        return entity;
    }

    public static SituacaoSorteioDTO entityToDto(SituacaoSorteioEntity entity) {
        SituacaoSorteioDTO dto = null;

        if(Objects.nonNull(entity)){
            dto = new SituacaoSorteioDTO();
            dto.setCodSituacaoSorteio(entity.codigo);
            dto.setDscSituacaoSorteio(entity.dscSituacaoSorteio);
        }

        return dto;
    }
}
