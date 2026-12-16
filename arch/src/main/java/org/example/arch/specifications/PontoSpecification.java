package org.example.arch.specifications;

import org.example.arch.dtos.admin.AdminFiltro;
import org.example.arch.dtos.ponto.PontoFiltro;
import org.example.arch.entities.Admin;
import org.example.arch.entities.Ponto;
import org.springframework.data.jpa.domain.Specification;

public class PontoSpecification {

    public static Specification<Ponto> id(Long id) {
        if (id == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("id"), id);
    }

    public static Specification<Ponto> ativo(Boolean ativo) {
        if (ativo == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("ativo"), ativo);
    }

    public static Specification<Ponto> especificadorId(Long especificadorId) {
        if (especificadorId == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("especificadorId"), especificadorId);
    }

    public static Specification<Ponto> comFiltro(PontoFiltro filtro) {
        return Specification.allOf(
                id(filtro.getId()),
                ativo(filtro.getAtivo()),
                especificadorId(filtro.getEspecificadorId())
        );
    }
}
