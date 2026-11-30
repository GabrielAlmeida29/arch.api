package org.example.arch.mappers;

import org.example.arch.dtos.gerente.GerenteRequest;
import org.example.arch.dtos.gerente.GerenteResponse;
import org.example.arch.dtos.gerente.GerenteResumeResponse;
import org.example.arch.dtos.gerente.GerenteUpdateRequest;
import org.example.arch.entities.Gerente;
import org.example.arch.entities.Loja;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface GerenteMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "lojas", ignore = true)
    @Mapping(target = "contratos", ignore = true)
    Gerente toEntity(GerenteRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "lojas", ignore = true)
    @Mapping(target = "contratos", ignore = true)
    void copyToEntity(GerenteUpdateRequest resquest, @MappingTarget Gerente entity);

    @Mapping(source = "lojas", target = "lojaIds")
    GerenteResponse toDto(Gerente entity);

    GerenteResumeResponse toResumeDto(Gerente entity);

    default Long lojaParaId(Loja loja) {
        return loja == null ? null : loja.getId();
    }
}
