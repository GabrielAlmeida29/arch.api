package org.example.arch.mappers;

import org.example.arch.dtos.usuario.UsuarioRequest;
import org.example.arch.dtos.usuario.UsuarioResponse;
import org.example.arch.dtos.usuario.UsuarioResumeResponse;
import org.example.arch.dtos.usuario.UsuarioUpdateRequest;
import org.example.arch.entities.Admin;
import org.example.arch.entities.Especificador;
import org.example.arch.entities.Gerente;
import org.example.arch.entities.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    @Mapping(target = "id", ignore = true)
    Usuario toEntity(UsuarioRequest request);

    @Mapping(target = "id", ignore = true)
    void copyToEntity(UsuarioUpdateRequest resquest, @MappingTarget Usuario entity);

    @Mapping(target = "tipo", expression = "java(tipoDe(entity))")
    UsuarioResponse toDto(Usuario entity);

    @Mapping(target = "tipo", expression = "java(tipoDe(entity))")
    UsuarioResumeResponse toResumeDto(Usuario entity);

    default String tipoDe(Usuario usuario) {
        if (usuario instanceof Admin) return "ADMIN";
        if (usuario instanceof Gerente) return "GERENTE";
        if (usuario instanceof Especificador) return "ESPECIFICADOR";
        return "USUARIO";
    }
}
