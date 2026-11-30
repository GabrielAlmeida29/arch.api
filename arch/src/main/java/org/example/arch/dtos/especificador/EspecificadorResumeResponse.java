package org.example.arch.dtos.especificador;

import lombok.Getter;
import lombok.Setter;

import org.example.arch.enums.Categoria;
import org.example.arch.enums.TipoDocumento;

import java.time.LocalDate;

@Getter
@Setter
public class EspecificadorResumeResponse {
    private String nome;
    private boolean ativo;
    private String escritorio;
    private Categoria categoria;
}
