package org.example.arch.dtos.loja;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LojaResumeResponse {
    private String nome;
    private String cnpj;
    private boolean status;
}
