package org.example.arch.dtos.especificador;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Positive;

import lombok.Getter;
import lombok.Setter;

import org.example.arch.enums.Categoria;
import org.example.arch.enums.TipoDocumento;

import java.time.LocalDate;

@Getter
@Setter
public class EspecificadorRequest {

    @NotBlank private String nome;

    @NotBlank @Email private String email;

    @NotBlank private String senha;

    private boolean ativo;

    @NotNull private TipoDocumento tipoDocumento;

    @NotBlank private String telefone;

    @NotNull @Past private LocalDate dataDeNascimento;

    @NotNull @Positive private Long enderecoId;

    @NotBlank private String escritorio;

    @NotNull private Categoria categoria;
}
