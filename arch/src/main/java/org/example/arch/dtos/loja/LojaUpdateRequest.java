package org.example.arch.dtos.loja;

import lombok.Getter;
import lombok.Setter;
import org.example.arch.entities.*;

import java.util.List;

@Getter
@Setter
public class LojaUpdateRequest {
    private String nome;
    private String cnpj;
    private String email;
    private Endereco endereco;
    private boolean status;
    private List<Contrato> contratos;
}
