package org.example.arch.dtos.contrato;

import lombok.Getter;
import lombok.Setter;

import org.example.arch.enums.ContratoStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class ContratoResponse {
    private long id;
    private BigDecimal valorBruto;
    private BigDecimal retencao;
    private BigDecimal desconto;
    private LocalDate dataVenda;
    private String numeroPedido;
    private Long lojaId;
    private Long especificadorId;
    private Long gerenteId;
    private ContratoStatus status;
    private LocalDateTime dataCriacao;
    private LocalDateTime ultimaAlteracao;
    private LocalDateTime dataAprovacao;
}
