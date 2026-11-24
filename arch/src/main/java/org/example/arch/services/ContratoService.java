package org.example.arch.services;

import lombok.RequiredArgsConstructor;
import org.example.arch.dtos.contrato.ContratoRequest;
import org.example.arch.dtos.contrato.ContratoResponse;
import org.example.arch.dtos.contrato.ContratoUpdateRequest;
import org.example.arch.entities.Contrato;
import org.example.arch.enums.ContratoStatus;
import org.example.arch.mappers.ContratoMapper;
import org.example.arch.repositories.ContratoRepository;
import org.example.arch.repositories.EspecificadorRepository;
import org.example.arch.repositories.GerenteRepository;
import org.example.arch.repositories.LojaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratoService {

    private final ContratoRepository repository;
    private final LojaRepository lojaRepository;
    private final EspecificadorRepository especificadorRepository;
    private final GerenteRepository gerenteRepository;
    private final ContratoMapper mapper;

    public void salvar(ContratoRequest request){
        Contrato contrato = mapper.toEntity(request);
        contrato.setLoja(lojaRepository.findById(request.getLojaId()).orElseThrow(RuntimeException::new));
        contrato.setEspecificador(especificadorRepository.findById(request.getEspecificadorId()).orElseThrow(RuntimeException::new));
        contrato.setGerente(gerenteRepository.findById(request.getGerenteId()).orElseThrow(RuntimeException::new));
        contrato.setStatus(ContratoStatus.PENDENTE);
        contrato.setDataCriacao(LocalDateTime.now());
        contrato.setUltimaAlteracao(LocalDateTime.now());
        repository.save(contrato);
    }

    public void atualizar(Long id, ContratoUpdateRequest request){
        Contrato contrato = repository.findById(id)
                .orElseThrow(RuntimeException::new);
        mapper.copyToEntity(request, contrato);
        if (request.getLojaId() != null) {
            contrato.setLoja(lojaRepository.findById(request.getLojaId()).orElseThrow(RuntimeException::new));
        }
        if (request.getEspecificadorId() != null) {
            contrato.setEspecificador(especificadorRepository.findById(request.getEspecificadorId()).orElseThrow(RuntimeException::new));
        }
        if (request.getGerenteId() != null) {
            contrato.setGerente(gerenteRepository.findById(request.getGerenteId()).orElseThrow(RuntimeException::new));
        }
        contrato.setUltimaAlteracao(LocalDateTime.now());
        if (request.getStatus() == ContratoStatus.APROVADO) {
            contrato.setDataAprovacao(LocalDateTime.now());
        }
        repository.save(contrato);
    }

    public void excluir(Long id){
        repository.findById(id)
                .orElseThrow(RuntimeException::new);
        repository.deleteById(id);
    }

    public Page<ContratoResponse> buscarTodos(Pageable pageable){
        return repository.findAll(pageable)
                .map(object -> mapper.toDto(object));
    }

    public ContratoResponse buscarPorId(Long id){
        Contrato contrato = repository.findById(id)
                .orElseThrow(RuntimeException::new);
        return mapper.toDto(contrato);
    }

}
