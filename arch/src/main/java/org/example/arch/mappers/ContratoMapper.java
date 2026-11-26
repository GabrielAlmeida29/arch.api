package org.example.arch.mappers;

import org.example.arch.dtos.contrato.ContratoRequest;
import org.example.arch.dtos.contrato.ContratoResponse;
import org.example.arch.dtos.contrato.ContratoResumeResponse;
import org.example.arch.dtos.contrato.ContratoUpdateRequest;
import org.example.arch.entities.Contrato;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ContratoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "loja", ignore = true)
    @Mapping(target = "especificador", ignore = true)
    @Mapping(target = "gerente", ignore = true)
    @Mapping(target = "retencao", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "dataCriacao", ignore = true)
    @Mapping(target = "ultimaAlteracao", ignore = true)
    @Mapping(target = "dataAprovacao", ignore = true)
    Contrato toEntity(ContratoRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "loja", ignore = true)
    @Mapping(target = "especificador", ignore = true)
    @Mapping(target = "gerente", ignore = true)
    @Mapping(target = "dataCriacao", ignore = true)
    @Mapping(target = "ultimaAlteracao", ignore = true)
    @Mapping(target = "dataAprovacao", ignore = true)
    void copyToEntity(ContratoUpdateRequest resquest, @MappingTarget Contrato entity);

    @Mapping(source = "loja.id", target = "lojaId")
    @Mapping(source = "especificador.id", target = "especificadorId")
    @Mapping(source = "gerente.id", target = "gerenteId")
    ContratoResponse toDto(Contrato entity);

    ContratoResumeResponse toResumeDto(Contrato entity);

}
