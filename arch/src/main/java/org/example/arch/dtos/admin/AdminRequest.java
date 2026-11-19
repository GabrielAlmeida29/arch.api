package org.example.arch.dtos.admin;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminRequest {
    private String nome;
    private String email;
    private String senha;
    private boolean ativo;
}
