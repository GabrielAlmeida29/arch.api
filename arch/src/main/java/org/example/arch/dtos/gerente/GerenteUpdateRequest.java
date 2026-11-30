package org.example.arch.dtos.gerente;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class GerenteUpdateRequest {

    @NotBlank private String nome;

    @NotBlank @Email private String email;

    @NotBlank private String senha;

    private boolean ativo;

    private List<@NotNull @Positive Long> lojaIds;
}
