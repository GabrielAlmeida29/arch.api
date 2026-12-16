package org.example.arch.specifications;

import lombok.Getter;
import lombok.Setter;
import org.example.arch.dtos.especificador.EspecificadorFiltro;
import org.example.arch.entities.Especificador;
import org.example.arch.enums.Categoria;
import org.example.arch.enums.TipoDocumento;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

@Getter
@Setter
public class EspecificadorSpecification {

    public static Specification<Especificador> id(Long id) {
        if (id == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("id"), id);
    }

    public static Specification<Especificador> nome(String nome){
        if (nome == null || nome.isBlank()) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("nome")), "%" + nome.toLowerCase() + "%");
    }

    public static Specification<Especificador> email(String nome){
        if (nome == null || nome.isBlank()) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("email")), "%" + nome.toLowerCase() + "%");
    }

    public static Specification<Especificador> ativo(Boolean ativo) {
        if (ativo == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("ativo"), ativo);
    }

    public static Specification<Especificador> tipoDocumento(TipoDocumento tipoDocumento) {
        if (tipoDocumento == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("tipoDocumento"), tipoDocumento);
    }

    public static Specification<Especificador> telefone(String telefone){
        if (telefone == null || telefone.isBlank()) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("telefone")), "%" + telefone.toLowerCase() + "%");
    }

    public static Specification<Especificador> dataDeNascimento(LocalDate dataDeNascimento) {
        if (dataDeNascimento == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("dataDeNascimento"), dataDeNascimento);
    }

    public static Specification<Especificador> enderecoId(Long id) {
        if (id == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("id"), id);
    }

    public static Specification<Especificador> escritorio(String escritorio){
        if (escritorio == null || escritorio.isBlank()) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("escritorio")), "%" + escritorio.toLowerCase() + "%");
    }

    public static Specification<Especificador> categoria(Categoria categoria) {
        if (categoria == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("categoria"), categoria);
    }

    public static Specification<Especificador> comFiltro(EspecificadorFiltro filtro) {
        return Specification.allOf(
                id(filtro.getId()),
                nome(filtro.getNome()),
                email(filtro.getEmail()),
                ativo(filtro.getAtivo()),
                tipoDocumento(filtro.getTipoDocumento()),
                telefone(filtro.getTelefone()),
                dataDeNascimento(filtro.getDataDeNascimento()),
                enderecoId(filtro.getEnderecoId()),
                escritorio(filtro.getEscritorio()),
                categoria(filtro.getCategoria())
        );
    }
}
