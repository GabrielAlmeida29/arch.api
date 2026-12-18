package org.example.arch.dtos.endereco;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.example.arch.entities.Endereco;
import org.example.arch.mappers.EnderecoMapper;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

class EnderecoCepValidationTest {

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    @Test
    void aceitaCepComOitoDigitosNaCriacao() {
        assertFalse(validator.validate(novoEndereco("01310100")).stream()
                .anyMatch(error -> error.getPropertyPath().toString().equals("cep")));
    }

    @Test
    void mapeiaCepDoDtoParaEntidade() {
        EnderecoRequest request = novoEndereco("01310100");
        Endereco endereco = Mappers.getMapper(EnderecoMapper.class).toEntity(request);

        assertEquals("01310100", endereco.getCep());
    }

    @Test
    void copiaCepDoDtoDeAtualizacaoParaEntidade() {
        EnderecoUpdateRequest request = atualizacaoEndereco("80020090");
        Endereco endereco = new Endereco();
        endereco.setCep("00000000");

        Mappers.getMapper(EnderecoMapper.class).copyToEntity(request, endereco);

        assertEquals("80020090", endereco.getCep());
    }

    @Test
    void rejeitaCepInvalidoNaCriacao() {
        for (String cep : new String[] {"", "1234567", "123456789", "1234-678"}) {
            assertTrue(validator.validate(novoEndereco(cep)).stream()
                    .anyMatch(error -> error.getPropertyPath().toString().equals("cep")));
        }
    }

    @Test
    void aceitaCepComOitoDigitosNaAtualizacao() {
        assertFalse(validator.validate(atualizacaoEndereco("80020090")).stream()
                .anyMatch(error -> error.getPropertyPath().toString().equals("cep")));
    }

    @Test
    void rejeitaCepInvalidoNaAtualizacao() {
        for (String cep : new String[] {"", "1234567", "123456789", "1234-678"}) {
            assertTrue(validator.validate(atualizacaoEndereco(cep)).stream()
                    .anyMatch(error -> error.getPropertyPath().toString().equals("cep")));
        }
    }

    private EnderecoRequest novoEndereco(String cep) {
        EnderecoRequest request = new EnderecoRequest();
        request.setRua("Rua Teste");
        request.setNumero("10");
        request.setCidade("São Paulo");
        request.setUf("SP");
        request.setCep(cep);
        return request;
    }

    private EnderecoUpdateRequest atualizacaoEndereco(String cep) {
        EnderecoUpdateRequest request = new EnderecoUpdateRequest();
        request.setRua("Rua Teste");
        request.setNumero("10");
        request.setCidade("São Paulo");
        request.setUf("SP");
        request.setCep(cep);
        return request;
    }
}
