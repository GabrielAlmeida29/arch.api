package org.example.arch.dtos.admin;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminUpdateRequest {
    private String nome;
    private String email;
    private String senha;
    private boolean ativo;
}
