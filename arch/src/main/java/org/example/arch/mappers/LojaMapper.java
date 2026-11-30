package org.example.arch.mappers;

import org.example.arch.dtos.loja.LojaRequest;
import org.example.arch.dtos.loja.LojaResponse;
import org.example.arch.dtos.loja.LojaResumeResponse;
import org.example.arch.dtos.loja.LojaUpdateRequest;
import org.example.arch.entities.Loja;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface LojaMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "endereco", ignore = true)
    @Mapping(target = "contratos", ignore = true)
    Loja toEntity(LojaRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "endereco", ignore = true)
    @Mapping(target = "contratos", ignore = true)
    void copyToEntity(LojaUpdateRequest resquest, @MappingTarget Loja entity);

    @Mapping(source = "endereco.id", target = "enderecoId")
    LojaResponse toDto(Loja entity);

    LojaResumeResponse toResumeDto(Loja entity);
}
