package org.example.arch.dtos.contrato;

import lombok.Getter;
import lombok.Setter;
import org.example.arch.enums.ContratoStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class ContratoUpdateRequest {
    private BigDecimal valorBruto;
    private BigDecimal retencao;
    private BigDecimal desconto;
    private LocalDate dataVenda;
    private int numeroPedido;
    private Long lojaId;
    private Long especificadorId;
    private Long gerenteId;
    private ContratoStatus status;
}
