package org.example.arch.dtos.especificador;

import lombok.Getter;
import lombok.Setter;
import org.example.arch.enums.Categoria;
import org.example.arch.enums.TipoDocumento;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Getter
@Setter
public class EspecificadorFiltro {

    private Long id;

    private String nome;

    private String email;

    private Boolean ativo;

    private TipoDocumento tipoDocumento;

    private String telefone;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dataDeNascimento;

    private Long enderecoId;

    private String escritorio;

    private Categoria categoria;
}
