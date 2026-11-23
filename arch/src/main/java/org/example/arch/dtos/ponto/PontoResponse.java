package org.example.arch.dtos.ponto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PontoResponse {
    private long id;
    private boolean ativo;
    private Long especificadorId;
}
