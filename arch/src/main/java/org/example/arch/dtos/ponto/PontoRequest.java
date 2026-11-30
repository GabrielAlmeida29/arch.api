package org.example.arch.dtos.ponto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PontoRequest {

    private boolean ativo;

    @NotNull @Positive private Long especificadorId;
}
