package org.example.arch.mappers;

import org.example.arch.dtos.ponto.PontoRequest;
import org.example.arch.dtos.ponto.PontoResponse;
import org.example.arch.dtos.ponto.PontoResumeResponse;
import org.example.arch.dtos.ponto.PontoUpdateRequest;
import org.example.arch.entities.Ponto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PontoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "especificador", ignore = true)
    Ponto toEntity(PontoRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "especificador", ignore = true)
    void copyToEntity(PontoUpdateRequest resquest, @MappingTarget Ponto entity);

    @Mapping(source = "especificador.id", target = "especificadorId")
    PontoResponse toDto(Ponto entity);

    PontoResumeResponse toResumeDto(Ponto entity);
}
