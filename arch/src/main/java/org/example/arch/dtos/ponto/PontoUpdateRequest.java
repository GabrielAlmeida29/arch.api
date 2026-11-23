package org.example.arch.dtos.ponto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PontoUpdateRequest {
    private boolean ativo;
    private Long especificadorId;
}
