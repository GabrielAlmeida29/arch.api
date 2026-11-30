package org.example.arch.dtos.usuario;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioResumeResponse {
    private String nome;
    private boolean ativo;
    private String tipo;
}
