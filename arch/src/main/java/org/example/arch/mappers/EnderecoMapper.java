package org.example.arch.mappers;

import org.example.arch.dtos.endereco.EnderecoRequest;
import org.example.arch.dtos.endereco.EnderecoResponse;
import org.example.arch.dtos.endereco.EnderecoUpdateRequest;
import org.example.arch.dtos.loja.LojaRequest;
import org.example.arch.dtos.loja.LojaResponse;
import org.example.arch.dtos.loja.LojaUpdateRequest;
import org.example.arch.entities.Endereco;
import org.example.arch.entities.Loja;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EnderecoMapper {

    @Mapping(target = "id", ignore = true)
    Endereco toEntity(EnderecoRequest request);

    void copyToEntity(EnderecoUpdateRequest resquest, @MappingTarget Endereco entity);

    EnderecoResponse toDto(Endereco entity);

}
