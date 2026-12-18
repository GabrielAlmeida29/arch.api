package org.example.arch.repositories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.example.arch.entities.Loja;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

@SpringBootTest
class LojaRepositoryQueryTest {

    @Autowired
    private LojaRepository lojaRepository;

    @Test
    void filtraPorAtivoEExecutaConsultaDeContagemPaginada() {
        Page<Loja> resultado = lojaRepository.buscar(
                null, null, null, null, true, null, PageRequest.of(0, 1));

        assertEquals(1, resultado.getNumberOfElements());
        assertEquals(2, resultado.getTotalElements());
        assertTrue(resultado.getContent().get(0).isAtivo());
    }
}
