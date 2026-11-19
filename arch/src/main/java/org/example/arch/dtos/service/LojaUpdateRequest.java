package org.example.arch.dtos.service;

import lombok.Getter;
import lombok.Setter;
import org.example.arch.entities.*;
import org.example.arch.enums.ContratoStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
