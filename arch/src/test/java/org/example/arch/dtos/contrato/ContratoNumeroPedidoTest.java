package org.example.arch.dtos.contrato;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.example.arch.entities.Contrato;
import org.example.arch.mappers.ContratoMapper;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

class ContratoNumeroPedidoTest {

    @Test
    void pedidoAlfanumericoPercorreEntidadeDtosEFiltro() {
        String numeroPedido = "PED-1";

        Contrato contrato = new Contrato();
        contrato.setNumeroPedido(numeroPedido);

        ContratoRequest request = new ContratoRequest();
        request.setNumeroPedido(numeroPedido);

        ContratoUpdateRequest updateRequest = new ContratoUpdateRequest();
        updateRequest.setNumeroPedido(numeroPedido);

        ContratoFiltro filtro = new ContratoFiltro();
        filtro.setNumeroPedido(numeroPedido);

        ContratoResponse response = new ContratoResponse();
        response.setNumeroPedido(numeroPedido);

        ContratoResumeResponse resumeResponse = new ContratoResumeResponse();
        resumeResponse.setNumeroPedido(numeroPedido);

        assertEquals(numeroPedido, contrato.getNumeroPedido());
        assertEquals(numeroPedido, request.getNumeroPedido());
        assertEquals(numeroPedido, updateRequest.getNumeroPedido());
        assertEquals(numeroPedido, filtro.getNumeroPedido());
        assertEquals(numeroPedido, response.getNumeroPedido());
        assertEquals(numeroPedido, resumeResponse.getNumeroPedido());
    }

    @Test
    void mapperPreservaPedidoAlfanumerico() {
        ContratoMapper mapper = Mappers.getMapper(ContratoMapper.class);
        ContratoRequest request = new ContratoRequest();
        request.setNumeroPedido("PED-1");

        Contrato contrato = mapper.toEntity(request);

        assertEquals("PED-1", contrato.getNumeroPedido());
        assertEquals("PED-1", mapper.toResumeDto(contrato).getNumeroPedido());
    }
}
