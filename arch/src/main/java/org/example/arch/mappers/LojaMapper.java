package org.example.arch.mappers;

import org.example.arch.dtos.loja.LojaRequest;
import org.example.arch.dtos.loja.LojaResponse;
import org.example.arch.dtos.loja.LojaUpdateRequest;
import org.example.arch.entities.Loja;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface LojaMapper {

    @Mapping(target = "id", ignore = true)
    Loja toEntity(LojaRequest request);

    void copyToEntity(LojaUpdateRequest resquest, @MappingTarget Loja entity);

    LojaResponse toDto(Loja entity);

}
