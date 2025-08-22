package br.com.mapper;

import br.com.dto.TipoSorteioDTO;
import br.com.entity.oracle.TipoSorteioEntity;

import java.util.Objects;

public class TipoSorteioMapper {
    public static TipoSorteioEntity dtoToEntity(TipoSorteioDTO dto) {
        TipoSorteioEntity entity = null;

        if(Objects.nonNull(dto)){
            entity = new TipoSorteioEntity();
            entity.codigo = dto.getCodTipoSorteio();
            entity.dscTipoSorteio = dto.getDscTipoSorteio();
        }

        return entity;
    }

    public static TipoSorteioDTO entityToDto(TipoSorteioEntity entity) {
        TipoSorteioDTO dto = null;

        if(Objects.nonNull(entity)){
            dto = new TipoSorteioDTO();
            dto.setCodTipoSorteio(entity.codigo);
            dto.setDscTipoSorteio(entity.dscTipoSorteio);
        }

        return dto;
    }
}
