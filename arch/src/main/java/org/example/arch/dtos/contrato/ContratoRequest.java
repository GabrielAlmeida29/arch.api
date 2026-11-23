package org.example.arch.dtos.contrato;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class ContratoRequest {
    private BigDecimal valorBruto;
    private BigDecimal desconto;
    private LocalDate dataVenda;
    private int numeroPedido;
    private Long lojaId;
    private Long especificadorId;
    private Long gerenteId;
}
