package org.example.arch.dtos.loja;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LojaFiltro {

    private Long id;

    private String nome;

    private String cnpj;

    private String email;

    private Long enderecoId;

    private Boolean ativo;
}
