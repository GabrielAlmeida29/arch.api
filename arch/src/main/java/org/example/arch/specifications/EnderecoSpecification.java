package org.example.arch.specifications;

import org.example.arch.dtos.endereco.EnderecoFiltro;
import org.example.arch.entities.Endereco;
import org.springframework.data.jpa.domain.Specification;

public class EnderecoSpecification {

    public static Specification<Endereco> id(Long id) {
        if (id == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("id"), id);
    }

    public static Specification<Endereco> rua(String rua){
        if (rua == null || rua.isBlank()) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("rua")), "%" + rua.toLowerCase() + "%");
    }

    public static Specification<Endereco> numero(String numero){
        if (numero == null || numero.isBlank()) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("numero")), "%" + numero.toLowerCase() + "%");
    }

    public static Specification<Endereco> cidade(String cidade){
        if (cidade == null || cidade.isBlank()) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("cidade")), "%" + cidade.toLowerCase() + "%");
    }

    public static Specification<Endereco> uf(String uf){
        if (uf == null || uf.isBlank()) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("uf")), "%" + uf.toLowerCase() + "%");
    }

    public static Specification<Endereco> cep(String cep){
        if (cep == null || cep.isBlank()) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("cep")), "%" + cep.toLowerCase() + "%");
    }

    public static Specification<Endereco> comFiltro(EnderecoFiltro filtro) {
        return Specification.allOf(
                id(filtro.getId()),
                rua(filtro.getRua()),
                numero(filtro.getNumero()),
                cidade(filtro.getCidade()),
                uf(filtro.getUf()),
                cep(filtro.getCep())
        );
    }
}
