package org.example.arch.services;

import lombok.RequiredArgsConstructor;

import org.example.arch.dtos.ponto.PontoRequest;
import org.example.arch.dtos.ponto.PontoResponse;
import org.example.arch.dtos.ponto.PontoUpdateRequest;
import org.example.arch.entities.Ponto;
import org.example.arch.mappers.PontoMapper;
import org.example.arch.repositories.EspecificadorRepository;
import org.example.arch.repositories.PontoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PontoService {

    private final PontoRepository repository;
    private final EspecificadorRepository especificadorRepository;
    private final PontoMapper mapper;

    public void salvar(PontoRequest request) {
        Ponto ponto = mapper.toEntity(request);
        ponto.setEspecificador(
                especificadorRepository
                        .findById(request.getEspecificadorId())
                        .orElseThrow(RuntimeException::new));
        repository.save(ponto);
    }

    public void atualizar(Long id, PontoUpdateRequest request) {
        Ponto ponto = repository.findById(id).orElseThrow(RuntimeException::new);
        mapper.copyToEntity(request, ponto);
        if (request.getEspecificadorId() != null) {
            ponto.setEspecificador(
                    especificadorRepository
                            .findById(request.getEspecificadorId())
                            .orElseThrow(RuntimeException::new));
        }
        repository.save(ponto);
    }

    public void excluir(Long id) {
        repository.findById(id).orElseThrow(RuntimeException::new);
        repository.deleteById(id);
    }

    public List<PontoResponse> buscarTodos() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    public PontoResponse buscarPorId(Long id) {
        Ponto ponto = repository.findById(id).orElseThrow(RuntimeException::new);
        return mapper.toDto(ponto);
    }
}
