package org.example.arch.specifications;

import org.example.arch.dtos.gerente.GerenteFiltro;
import org.example.arch.dtos.loja.LojaFiltro;
import org.example.arch.entities.Admin;
import org.example.arch.entities.Contrato;
import org.example.arch.entities.Gerente;
import org.example.arch.entities.Loja;
import org.example.arch.enums.ContratoStatus;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public class LojaSpecification {

//    public static Specification<Loja> id(Long id) {
//        if (id == null) return Specification.unrestricted();
//        return (root, query, cb) ->
//                cb.equal(root.get("id"), id);
//    }
//
//    public static Specification<Loja> nome(String nome){
//        if (nome == null || nome.isBlank()) return Specification.unrestricted();
//        return (root, query, cb) ->
//                cb.like(cb.lower(root.get("nome")), "%" + nome.toLowerCase() + "%");
//    }
//
//    public static Specification<Loja> cnpj(String cnpj){
//        if (cnpj == null || cnpj.isBlank()) return Specification.unrestricted();
//        return (root, query, cb) ->
//                cb.like(cb.lower(root.get("cnpj")), "%" + cnpj.toLowerCase() + "%");
//    }
//
//    public static Specification<Loja> email(String nome){
//        if (nome == null || nome.isBlank()) return Specification.unrestricted();
//        return (root, query, cb) ->
//                cb.like(cb.lower(root.get("email")), "%" + nome.toLowerCase() + "%");
//    }
//
//    public static Specification<Loja> enderecoId(Long enderecoId) {
//        if (enderecoId == null) return Specification.unrestricted();
//        return (root, query, cb) ->
//                cb.equal(root.get("enderecoId"), enderecoId);
//    }
//
//    public static Specification<Loja> ativo(Boolean ativo) {
//        if (ativo == null) return Specification.unrestricted();
//        return (root, query, cb) ->
//                cb.equal(root.get("ativo"), ativo);
//    }
//
//    public static Specification<Loja> comFiltro(LojaFiltro filtro){
//        return Specification.allOf(
//                id(filtro.getId()),
//                nome(filtro.getNome()),
//                email(filtro.getEmail()),
//                cnpj(filtro.getCnpj()),
//                enderecoId(filtro.getEnderecoId()),
//                ativo(filtro.getAtivo())
//        );
//    }
}
