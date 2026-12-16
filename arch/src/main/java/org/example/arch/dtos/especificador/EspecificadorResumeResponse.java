package org.example.arch.dtos.especificador;

import lombok.Getter;
import lombok.Setter;

import org.example.arch.enums.Categoria;

@Getter
@Setter
public class EspecificadorResumeResponse {
    private String nome;
    private boolean ativo;
    private String escritorio;
    private Categoria categoria;
}
