package org.example.arch.dtos.usuario;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioResponse {
    private long id;
    private String nome;
    private String email;
    private boolean ativo;
    private String tipo;
}
