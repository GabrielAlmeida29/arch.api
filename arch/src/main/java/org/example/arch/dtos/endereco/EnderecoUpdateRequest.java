package org.example.arch.dtos.endereco;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EnderecoUpdateRequest {

    @NotBlank private String rua;

    @NotBlank private String numero;

    @NotBlank private String cidade;

    @NotBlank @Size(min = 2, max = 2) @Pattern(regexp = "^[A-Z]{2}$") private String uf;

    @NotBlank @Size(min = 8, max = 8) @Pattern(regexp = "^[0-9]{8}$") private String cep;
}
