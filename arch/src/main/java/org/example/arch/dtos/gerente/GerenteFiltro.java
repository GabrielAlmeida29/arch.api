package org.example.arch.dtos.gerente;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class GerenteFiltro {

    private Long id;

    private String nome;

    private String email;

    private Boolean ativo;

    private List<Long> lojaIds;
}
