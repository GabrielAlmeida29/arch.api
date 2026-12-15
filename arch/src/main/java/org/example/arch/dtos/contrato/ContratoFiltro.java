package org.example.arch.dtos.contrato;

import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import lombok.Getter;
import lombok.Setter;
import org.example.arch.enums.ContratoStatus;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class ContratoFiltro {

    private Long id;

    private BigDecimal valorBrutoMin;
    private BigDecimal valorBrutoMax;

    private BigDecimal retencaoMin;
    private BigDecimal retencaoMax;

    private BigDecimal descontoMin;
    private BigDecimal descontoMax;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dataVendaInicio;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dataVendaFim;

    private Integer numeroPedido;

    private Long lojaId;

    private Long especificadorId;

    private Long gerenteId;

    private ContratoStatus status;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDateTime dataCriacaoInicio;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDateTime dataCriacaoFim;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDateTime ultimaAlteracaoInicio;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDateTime ultimaAlteracaoFim;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDateTime dataAprovacaoInicio;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDateTime dataAprovacaoFim;
}
