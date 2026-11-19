package org.example.arch.dtos.admin;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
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
