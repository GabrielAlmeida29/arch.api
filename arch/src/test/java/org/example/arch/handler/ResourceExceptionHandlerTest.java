package org.example.arch.handler;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.example.arch.handler.exceptions.ContratoInexistenteException;
import org.example.arch.handler.exceptions.EnderecoInexistenteException;
import org.example.arch.handler.exceptions.EspecificadorInexistenteException;
import org.example.arch.handler.exceptions.GerenteInexistenteException;
import org.example.arch.handler.exceptions.LojaInexistenteException;
import org.example.arch.handler.exceptions.PontoInexistenteException;
import org.example.arch.handler.exceptions.UsuarioInexistenteException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

class ResourceExceptionHandlerTest {

    private final ResourceExceptionHandler handler = new ResourceExceptionHandler();

    @Test
    void contratoInexistenteRetornaNotFound() {
        assertNotFound(
                handler.contratoInexistente(new ContratoInexistenteException()),
                "Contrato não encontrado");
    }

    @Test
    void lojaInexistenteRetornaNotFound() {
        assertNotFound(
                handler.lojaInexistente(new LojaInexistenteException()), "Loja não encontrada");
    }

    @Test
    void especificadorInexistenteRetornaNotFound() {
        assertNotFound(
                handler.especificadorInexistente(new EspecificadorInexistenteException()),
                "Especificador não encontrado");
    }

    @Test
    void gerenteInexistenteRetornaNotFound() {
        assertNotFound(
                handler.gerenteInexistente(new GerenteInexistenteException()),
                "Gerente não encontrado");
    }

    @Test
    void enderecoInexistenteRetornaNotFound() {
        assertNotFound(
                handler.enderecoInexistente(new EnderecoInexistenteException()),
                "Endereço não encontrado");
    }

    @Test
    void pontoInexistenteRetornaNotFound() {
        assertNotFound(
                handler.pontoInexistente(new PontoInexistenteException()), "Ponto não encontrado");
    }

    @Test
    void usuarioInexistenteRetornaNotFound() {
        assertNotFound(
                handler.usuarioInexistente(new UsuarioInexistenteException()),
                "Usuário não encontrado");
    }

    private void assertNotFound(ResponseEntity<Error> response, String userMessage) {
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.NOT_FOUND.value(), response.getBody().getStatus());
        assertEquals("Not Found", response.getBody().getTitle());
        assertEquals(userMessage, response.getBody().getUserMessage());
        assertNotNull(response.getBody().getTimestamp());
    }
}
