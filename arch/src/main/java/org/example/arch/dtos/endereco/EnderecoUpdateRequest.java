package org.example.arch.dtos.endereco;

import jakarta.validation.constraints.NotBlank;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EnderecoUpdateRequest {

    @NotBlank private String rua;

    @NotBlank private String numero;

    @NotBlank private String cidade;

    @NotBlank private String uf;

    @NotBlank private String cep;
}
