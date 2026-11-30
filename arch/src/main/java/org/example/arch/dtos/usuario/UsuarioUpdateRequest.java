package org.example.arch.dtos.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioUpdateRequest {

    @NotBlank private String nome;

    @NotBlank @Email private String email;

    @NotBlank private String senha;

    private boolean ativo;
}
