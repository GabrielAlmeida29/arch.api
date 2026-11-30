package org.example.arch.dtos.ponto;

import jakarta.validation.constraints.Positive;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PontoUpdateRequest {

    private boolean ativo;

    @Positive private Long especificadorId;
}
