package org.example.arch.dtos.contrato;

import lombok.Getter;
import lombok.Setter;

import org.example.arch.enums.ContratoStatus;

import java.time.LocalDateTime;

@Getter
@Setter
public class ContratoResumeResponse {
    private String numeroPedido;
    private Long lojaId;
    private ContratoStatus status;
    private LocalDateTime dataAprovacao;
}
