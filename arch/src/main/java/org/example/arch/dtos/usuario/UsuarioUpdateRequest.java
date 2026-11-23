package org.example.arch.dtos.usuario;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioUpdateRequest {
    private String nome;
    private String email;
    private String senha;
    private boolean ativo;
}
