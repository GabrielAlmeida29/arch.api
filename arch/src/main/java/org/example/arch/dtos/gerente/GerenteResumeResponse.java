package org.example.arch.dtos.gerente;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GerenteResumeResponse {
    private String nome;
    private String email;
    private boolean ativo;
}
