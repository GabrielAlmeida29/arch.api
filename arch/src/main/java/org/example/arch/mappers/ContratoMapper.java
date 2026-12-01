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

    Contrato toEntity(ContratoRequest request);

    void copyToEntity(ContratoUpdateRequest resquest, @MappingTarget Contrato entity);

    @Mapping(source = "loja.id", target = "lojaId")
    @Mapping(source = "especificador.id", target = "especificadorId")
    @Mapping(source = "gerente.id", target = "gerenteId")
    ContratoResponse toDto(Contrato entity);

    ContratoResumeResponse toResumeDto(Contrato entity);
}
