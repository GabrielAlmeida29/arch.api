package org.example.arch.specifications;

import org.example.arch.dtos.contrato.ContratoFiltro;
import org.example.arch.entities.Contrato;
import org.example.arch.enums.ContratoStatus;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Locale;

public class ContratoSpecification {

    public static Specification<Contrato> id(Long id) {
        if (id == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("id"), id);
    }

    private static Specification<Contrato> maiorOuIgual(String campo, BigDecimal min) {
        if (min == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.greaterThanOrEqualTo(root.<BigDecimal>get(campo), min);
    }

    private static Specification<Contrato> menorOuIgual(String campo, BigDecimal max) {
        if (max == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.lessThanOrEqualTo(root.<BigDecimal>get(campo), max);
    }

    private static Specification<Contrato> dataMaiorOuIgual(String campo, LocalDate inicio) {
        if (inicio == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.greaterThanOrEqualTo(root.<LocalDate>get(campo), inicio);
    }

    private static Specification<Contrato> dataMenorOuIgual(String campo, LocalDate fim) {
        if (fim == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.lessThanOrEqualTo(root.<LocalDate>get(campo), fim);
    }

    private static Specification<Contrato> numeroPedido(String numeroPedido) {
        if (numeroPedido == null || numeroPedido.isBlank()) return Specification.unrestricted();
        String pedidoNormalizado = numeroPedido.toLowerCase(Locale.ROOT);
        return (root, query, cb) ->
                cb.equal(cb.lower(root.<String>get("numeroPedido")), pedidoNormalizado);
    }

    private static Specification<Contrato> lojaId(Long lojaId){
        if (lojaId == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("loja").get("id"), lojaId);
    }

    private static Specification<Contrato> especificadorId(Long especificadorId){
        if (especificadorId == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("loja").get("id"), especificadorId);
    }

    private static Specification<Contrato> gerenteId(Long gerenteId){
        if (gerenteId == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("loja").get("id"), gerenteId);
    }

    public static Specification<Contrato> status(ContratoStatus status) {
        if (status == null) return Specification.unrestricted();
        return (root, query, cb) ->
                cb.equal(root.get("status"), status);
    }

    public static Specification<Contrato> comFiltro(ContratoFiltro filtro) {
        return Specification.allOf(
                id(filtro.getId()),
                maiorOuIgual("valorBruto", filtro.getValorBrutoMin()),
                menorOuIgual("valorBruto", filtro.getValorBrutoMax()),
                maiorOuIgual("retencao", filtro.getRetencaoMin()),
                menorOuIgual("retencao", filtro.getRetencaoMax()),
                maiorOuIgual("desconto", filtro.getDescontoMin()),
                menorOuIgual("desconto", filtro.getDescontoMax()),
                dataMaiorOuIgual("dataVenda", filtro.getDataVendaInicio()),
                dataMenorOuIgual("dataVenda", filtro.getDataVendaFim()),
                numeroPedido(filtro.getNumeroPedido()),
                lojaId(filtro.getLojaId()),
                especificadorId(filtro.getEspecificadorId()),
                gerenteId(filtro.getGerenteId()),
                status(filtro.getStatus())
        );
    }
}