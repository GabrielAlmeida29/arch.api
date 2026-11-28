package org.example.arch.dtos.especificador;

import lombok.Getter;
import lombok.Setter;

import org.example.arch.enums.Categoria;
import org.example.arch.enums.TipoDocumento;

import java.time.LocalDate;

@Getter
@Setter
public class EspecificadorUpdateRequest {
    private String nome;
    private String email;
    private String senha;
    private boolean ativo;
    private TipoDocumento tipoDocumento;
    private String telefone;
    private LocalDate dataDeNascimento;
    private Long enderecoId;
    private String escritorio;
    private Categoria categoria;
}
