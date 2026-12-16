package org.example.arch.dtos.usuario;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioFiltro {
    private Long id;

    private String nome;

    private String email;

    private Boolean ativo;

    private String tipo;
}
