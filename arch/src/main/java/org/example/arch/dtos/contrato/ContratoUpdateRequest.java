package org.example.arch.dtos.contrato;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;

import org.example.arch.enums.ContratoStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class ContratoUpdateRequest {

    @Positive private BigDecimal valorBruto;

    @PositiveOrZero private BigDecimal desconto;

    @PastOrPresent private LocalDate dataVenda;

    @Size(max = 50) private String numeroPedido;

    @NotNull @Positive private Long lojaId;

    @NotNull @Positive private Long especificadorId;

    @NotNull @Positive private Long gerenteId;

    @NotNull private ContratoStatus status;
}
