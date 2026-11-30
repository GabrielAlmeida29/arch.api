package org.example.arch.mappers;

import org.example.arch.dtos.especificador.EspecificadorRequest;
import org.example.arch.dtos.especificador.EspecificadorResponse;
import org.example.arch.dtos.especificador.EspecificadorResumeResponse;
import org.example.arch.dtos.especificador.EspecificadorUpdateRequest;
import org.example.arch.entities.Especificador;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EspecificadorMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "endereco", ignore = true)
    @Mapping(target = "contratos", ignore = true)
    @Mapping(target = "saldo", ignore = true)
    Especificador toEntity(EspecificadorRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "endereco", ignore = true)
    @Mapping(target = "contratos", ignore = true)
    @Mapping(target = "saldo", ignore = true)
    void copyToEntity(EspecificadorUpdateRequest resquest, @MappingTarget Especificador entity);

    @Mapping(source = "endereco.id", target = "enderecoId")
    EspecificadorResponse toDto(Especificador entity);

    @Mapping(source = "endereco.id", target = "enderecoId")
    EspecificadorResumeResponse toResumeDto(Especificador entity);
}
