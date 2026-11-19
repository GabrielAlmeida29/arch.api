package org.example.arch.mappers;

import org.example.arch.dtos.admin.AdminRequest;
import org.example.arch.dtos.admin.AdminResponse;
import org.example.arch.dtos.admin.AdminUpdateRequest;
import org.example.arch.dtos.contrato.ContratoRequest;
import org.example.arch.dtos.contrato.ContratoResponse;
import org.example.arch.dtos.contrato.ContratoUpdateRequest;
import org.example.arch.entities.Admin;
import org.example.arch.entities.Contrato;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ContratoMapper {

    @Mapping(target = "id", ignore = true)
    Contrato toEntity(ContratoRequest request);

    void copyToEntity(ContratoUpdateRequest resquest, @MappingTarget Contrato entity);

    ContratoResponse toDto(Contrato entity);

}
