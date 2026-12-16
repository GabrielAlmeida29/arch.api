package org.example.arch.specifications;

import org.example.arch.dtos.admin.AdminFiltro;
import org.example.arch.dtos.gerente.GerenteFiltro;
import org.example.arch.entities.Admin;
import org.example.arch.entities.Gerente;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public class GerenteSpecification {

    public static Specification<Gerente> id(Long id) {
        if (id == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("id"), id);
    }

    public static Specification<Gerente> nome(String nome){
        if (nome == null || nome.isBlank()) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("nome")), "%" + nome.toLowerCase() + "%");
    }

    public static Specification<Gerente> email(String nome){
        if (nome == null || nome.isBlank()) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("email")), "%" + nome.toLowerCase() + "%");
    }

    public static Specification<Gerente> ativo(Boolean ativo) {
        if (ativo == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("ativo"), ativo);
    }

    public static Specification<Gerente> lojaIds(List<Long> lojaIds) {
        if (lojaIds == null || lojaIds.isEmpty()) return Specification.unrestricted();
        return (root, query, cb) -> {
            query.distinct(true);
            return root.join("lojas").get("id").in(lojaIds);
        };
    }

    public static Specification<Gerente> comFiltro(GerenteFiltro filtro){
        return Specification.allOf(
                id(filtro.getId()),
                nome(filtro.getNome()),
                email(filtro.getEmail()),
                ativo(filtro.getAtivo()),
                lojaIds(filtro.getLojaIds())
        );
    }
}
