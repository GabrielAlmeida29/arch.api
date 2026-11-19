package org.example.arch.dtos.loja;

import lombok.Getter;
import lombok.Setter;
import org.example.arch.entities.Contrato;
import org.example.arch.entities.Endereco;

import java.util.List;

@Getter
@Setter
public class LojaResponse {
    private long id;
    private String nome;
    private String cnpj;
    private String email;
    private Endereco endereco;
    private boolean status;
    private List<Contrato> contratos;
}
