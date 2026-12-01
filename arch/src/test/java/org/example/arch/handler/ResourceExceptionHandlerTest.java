package org.example.arch.handler;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.example.arch.handler.exceptions.RecursoNaoEncontradoException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

class ResourceExceptionHandlerTest {

    private final ResourceExceptionHandler handler = new ResourceExceptionHandler();

    @Test
    void recursoNaoEncontradoRetornaNotFound() {
        assertNotFound(
                handler.recursoNaoEncontrado(
                        new RecursoNaoEncontradoException("Usuário não encontrado")),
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
