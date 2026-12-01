package org.example.arch.services;

import lombok.RequiredArgsConstructor;

import org.example.arch.dtos.gerente.GerenteRequest;
import org.example.arch.dtos.gerente.GerenteResponse;
import org.example.arch.dtos.gerente.GerenteResumeResponse;
import org.example.arch.dtos.gerente.GerenteUpdateRequest;
import org.example.arch.entities.Gerente;
import org.example.arch.entities.Loja;
import org.example.arch.handler.exceptions.RecursoNaoEncontradoException;
import org.example.arch.mappers.GerenteMapper;
import org.example.arch.repositories.GerenteRepository;
import org.example.arch.repositories.LojaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

// @Transactional: a lista de lojas do gerente é LAZY e é lida no mapper (toDto)
@Service
@RequiredArgsConstructor
@Transactional
public class GerenteService {

    private final GerenteRepository repository;
    private final LojaRepository lojaRepository;
    private final GerenteMapper mapper;

    public void salvar(GerenteRequest request) {
        Gerente gerente = mapper.toEntity(request);
        gerente.setLojas(buscarLojas(request.getLojaIds()));
        repository.save(gerente);
    }

    public void atualizar(Long id, GerenteUpdateRequest request) {
        Gerente gerente = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Gerente não encontrado"));
        mapper.copyToEntity(request, gerente);
        if (request.getLojaIds() != null) {
            gerente.setLojas(buscarLojas(request.getLojaIds()));
        }
        repository.save(gerente);
    }

    public void excluir(Long id) {
        repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Gerente não encontrado"));
        repository.deleteById(id);
    }

    public Page<GerenteResumeResponse> buscarTodos(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toResumeDto);
    }

    public GerenteResponse buscarPorId(Long id) {
        Gerente gerente = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Gerente não encontrado"));
        return mapper.toDto(gerente);
    }

    private List<Loja> buscarLojas(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return new ArrayList<>();
        }
        List<Long> distintos = ids.stream().distinct().toList();
        List<Loja> lojas = lojaRepository.findAllById(distintos);
        if (lojas.size() != distintos.size()) {
            throw new RecursoNaoEncontradoException("Loja não encontrada");
        }
        return new ArrayList<>(lojas);
    }
}
