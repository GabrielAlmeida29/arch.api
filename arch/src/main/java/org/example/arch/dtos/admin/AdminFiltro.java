package org.example.arch.dtos.admin;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminFiltro {
    private Long id;
    private String nome;
    private String email;
    private Boolean ativo;
}
