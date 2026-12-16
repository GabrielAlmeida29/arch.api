package org.example.arch.specifications;

import org.example.arch.dtos.admin.AdminFiltro;
import org.example.arch.dtos.usuario.UsuarioFiltro;
import org.example.arch.entities.Admin;
import org.example.arch.entities.Usuario;
import org.springframework.data.jpa.domain.Specification;

public class UsuarioSpecification {

    public static Specification<Usuario> id(Long id) {
        if (id == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("id"), id);
    }

    public static Specification<Usuario> nome(String nome){
        if (nome == null || nome.isBlank()) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("nome")), "%" + nome.toLowerCase() + "%");
    }

    public static Specification<Usuario> email(String nome){
        if (nome == null || nome.isBlank()) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("email")), "%" + nome.toLowerCase() + "%");
    }

    public static Specification<Usuario> ativo(Boolean ativo) {
        if (ativo == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("ativo"), ativo);
    }

    public static Specification<Usuario> tipo(String tipo){
        if (tipo == null || tipo.isBlank()) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("tipo")), "%" + tipo.toLowerCase() + "%");
    }

    public static Specification<Usuario> comFiltro(UsuarioFiltro filtro) {
        return Specification.allOf(
                id(filtro.getId()),
                nome(filtro.getNome()),
                email(filtro.getEmail()),
                ativo(filtro.getAtivo()),
                tipo(filtro.getTipo())
        );
    }
}
