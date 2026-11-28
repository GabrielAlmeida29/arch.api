package org.example.arch.dtos.admin;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminResponse {
    private Long id;
    private String nome;
    private String email;
    private boolean ativo;
}
