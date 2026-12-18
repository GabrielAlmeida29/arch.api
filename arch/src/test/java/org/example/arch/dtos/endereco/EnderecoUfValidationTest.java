package org.example.arch.dtos.endereco;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;

class EnderecoUfValidationTest {

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    @Test
    void aceitaUfValidaNaCriacao() {
        assertUfValida(novoEndereco("SP"));
    }

    @Test
    void rejeitaUfInvalidaNaCriacao() {
        for (String uf : new String[] {"", "S", "S1", "sp", "SPX"}) {
            assertUfInvalida(novoEndereco(uf));
        }
    }

    @Test
    void aceitaUfValidaNaAtualizacao() {
        assertUfValida(atualizacaoEndereco("RJ"));
    }

    @Test
    void rejeitaUfInvalidaNaAtualizacao() {
        for (String uf : new String[] {"", "R", "R1", "rj", "RJJ"}) {
            assertUfInvalida(atualizacaoEndereco(uf));
        }
    }

    private void assertUfValida(Object dto) {
        assertFalse(validator.validate(dto).stream()
                .anyMatch(error -> error.getPropertyPath().toString().equals("uf")));
    }

    private void assertUfInvalida(Object dto) {
        assertTrue(validator.validate(dto).stream()
                .anyMatch(error -> error.getPropertyPath().toString().equals("uf")));
    }

    private EnderecoRequest novoEndereco(String uf) {
        EnderecoRequest request = new EnderecoRequest();
        request.setRua("Rua Teste");
        request.setNumero("10");
        request.setCidade("São Paulo");
        request.setUf(uf);
        return request;
    }

    private EnderecoUpdateRequest atualizacaoEndereco(String uf) {
        EnderecoUpdateRequest request = new EnderecoUpdateRequest();
        request.setRua("Rua Teste");
        request.setNumero("10");
        request.setCidade("Rio de Janeiro");
        request.setUf(uf);
        request.setCep("20000000");
        return request;
    }
}
