package org.example.arch.dtos.loja;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LojaResponse {
    private long id;
    private String nome;
    private String cnpj;
    private String email;
    private Long enderecoId;
    private boolean status;
}
