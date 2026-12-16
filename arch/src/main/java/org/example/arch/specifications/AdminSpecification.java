package org.example.arch.specifications;

import org.example.arch.dtos.admin.AdminFiltro;
import org.example.arch.entities.Admin;
import org.springframework.data.jpa.domain.Specification;

public class AdminSpecification {

    public static Specification<Admin> id(Long id) {
        if (id == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("id"), id);
    }

    public static Specification<Admin> nome(String nome){
        if (nome == null || nome.isBlank()) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("nome")), "%" + nome.toLowerCase() + "%");
    }

    public static Specification<Admin> email(String nome){
        if (nome == null || nome.isBlank()) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("email")), "%" + nome.toLowerCase() + "%");
    }

    public static Specification<Admin> ativo(Boolean ativo) {
        if (ativo == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("ativo"), ativo);
    }

    public static Specification<Admin> comFiltro(AdminFiltro filtro) {
        return Specification.allOf(
                id(filtro.getId()),
                nome(filtro.getNome()),
                email(filtro.getEmail()),
                ativo(filtro.getAtivo())
        );
    }
}
