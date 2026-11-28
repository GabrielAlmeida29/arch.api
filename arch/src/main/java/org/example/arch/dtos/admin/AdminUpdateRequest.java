package org.example.arch.dtos.admin;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminUpdateRequest {
    @NotBlank private String nome;

    @Email private String email;

    @NotBlank private String senha;

    private boolean ativo;
}
