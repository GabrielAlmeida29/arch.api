package org.example.arch.specifications;

import org.example.arch.dtos.admin.AdminFiltro;
import org.example.arch.entities.Admin;
import org.springframework.data.jpa.domain.Specification;

public class AdminSpecification {

    public static Specification<Admin> nome(String nome){
        if (nome == null || nome.isBlank()) return null;
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("nome")), "%" + nome.toLowerCase() + "%");
    }

    public static Specification<Admin> comFiltro(AdminFiltro filtro) {
        return Specification.allOf(
                nome(filtro.getNome())
        );
    }
}
