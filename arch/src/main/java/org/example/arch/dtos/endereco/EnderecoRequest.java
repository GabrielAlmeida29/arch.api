package org.example.arch.dtos.endereco;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EnderecoRequest {
    private String rua;
    private String numero;
    private String cidade;
    private String uf;
    private String cep;
}
