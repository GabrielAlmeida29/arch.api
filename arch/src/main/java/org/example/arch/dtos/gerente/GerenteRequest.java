package org.example.arch.dtos.gerente;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class GerenteRequest {
    private String nome;
    private String email;
    private String senha;
    private boolean ativo;
    private List<Long> lojaIds;
}
