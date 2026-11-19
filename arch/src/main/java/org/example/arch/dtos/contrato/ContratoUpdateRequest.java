package org.example.arch.dtos.contrato;

import lombok.Getter;
import lombok.Setter;
import org.example.arch.entities.Especificador;
import org.example.arch.entities.Gerente;
import org.example.arch.entities.Loja;
import org.example.arch.enums.ContratoStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class ContratoUpdateRequest {
    private BigDecimal valorBruto;
    private BigDecimal retencao;
    private BigDecimal desconto;
    private LocalDate dataVenda;
    private int numeroPedido;
    private Loja loja;
    private Especificador especificador;
    private Gerente gerente;
    private ContratoStatus status;
}
