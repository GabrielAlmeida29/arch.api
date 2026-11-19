package org.example.arch.dtos.endereco;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.example.arch.entities.Contrato;
import org.example.arch.entities.Endereco;

import java.util.List;

@Getter
@Setter
public class EnderecoResponse {
    private long id;
    private String rua;
    private String numero;
    private String cidade;
    private String uf;
    private String cep;
}
