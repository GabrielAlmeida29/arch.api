package org.example.arch.services;

import lombok.RequiredArgsConstructor;
import org.example.arch.dtos.contrato.ContratoFiltro;
import org.example.arch.dtos.contrato.ContratoRequest;
import org.example.arch.dtos.contrato.ContratoResponse;
import org.example.arch.dtos.contrato.ContratoResumeResponse;
import org.example.arch.dtos.contrato.ContratoUpdateRequest;
import org.example.arch.entities.Contrato;
import org.example.arch.enums.ContratoStatus;
import org.example.arch.handler.exceptions.RecursoNaoEncontradoException;
import org.example.arch.mappers.ContratoMapper;
import org.example.arch.repositories.ContratoRepository;
import org.example.arch.repositories.EspecificadorRepository;
import org.example.arch.repositories.GerenteRepository;
import org.example.arch.repositories.LojaRepository;
import org.example.arch.specifications.ContratoSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ContratoService {

    private final ContratoRepository repository;
    private final LojaRepository lojaRepository;
    private final EspecificadorRepository especificadorRepository;
    private final GerenteRepository gerenteRepository;
    private final ContratoMapper mapper;

    public void salvar(ContratoRequest request) {
        Contrato contrato = mapper.toEntity(request);
        contrato.setLoja(
                lojaRepository
                        .findById(request.getLojaId())
                        .orElseThrow(() -> new RecursoNaoEncontradoException("Loja não encontrada")));
        contrato.setEspecificador(
                especificadorRepository
                        .findById(request.getEspecificadorId())
                        .orElseThrow(() -> new RecursoNaoEncontradoException("Especificador não encontrado")));
        contrato.setGerente(
                gerenteRepository
                        .findById(request.getGerenteId())
                        .orElseThrow(() -> new RecursoNaoEncontradoException("Gerente não encontrado")));
        contrato.setStatus(ContratoStatus.PENDENTE);
        contrato.setDataCriacao(LocalDateTime.now());
        contrato.setUltimaAlteracao(LocalDateTime.now());

        repository.save(contrato);
    }

    public void atualizar(Long id, ContratoUpdateRequest request) {
        Contrato contrato = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Contrato não encontrado"));
        mapper.copyToEntity(request, contrato);
        if (request.getLojaId() != null) {
            contrato.setLoja(
                    lojaRepository
                            .findById(request.getLojaId())
                            .orElseThrow(() -> new RecursoNaoEncontradoException("Loja não encontrada")));
        }
        if (request.getEspecificadorId() != null) {
            contrato.setEspecificador(
                    especificadorRepository
                            .findById(request.getEspecificadorId())
                            .orElseThrow(() -> new RecursoNaoEncontradoException("Especificador não encontrado")));
        }
        if (request.getGerenteId() != null) {
            contrato.setGerente(
                    gerenteRepository
                            .findById(request.getGerenteId())
                            .orElseThrow(() -> new RecursoNaoEncontradoException("Gerente não encontrado")));
        }
        contrato.setUltimaAlteracao(LocalDateTime.now());
        if (request.getStatus() == ContratoStatus.APROVADO) {
            contrato.setDataAprovacao(LocalDateTime.now());
        }
        repository.save(contrato);
    }

    public void excluir(Long id) {
        repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Contrato não encontrado"));
        repository.deleteById(id);
    }

    public Page<ContratoResumeResponse> buscarTodos(ContratoFiltro filtro, Pageable pageable) {
        return repository.findAll(ContratoSpecification.comFiltro(filtro), pageable).map(mapper::toResumeDto);
    }

    public ContratoResponse buscarPorId(Long id) {
        Contrato contrato = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Contrato não encontrado"));
        return mapper.toDto(contrato);
    }
}
