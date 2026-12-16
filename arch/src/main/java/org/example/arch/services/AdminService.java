package org.example.arch.services;

import lombok.RequiredArgsConstructor;
import org.example.arch.dtos.admin.AdminFiltro;
import org.example.arch.dtos.admin.AdminRequest;
import org.example.arch.dtos.admin.AdminResponse;
import org.example.arch.dtos.admin.AdminResumeResponse;
import org.example.arch.dtos.admin.AdminUpdateRequest;
import org.example.arch.entities.Admin;
import org.example.arch.handler.exceptions.RecursoNaoEncontradoException;
import org.example.arch.mappers.AdminMapper;
import org.example.arch.repositories.AdminRepository;
import org.example.arch.specifications.AdminSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final AdminRepository repository;
    private final AdminMapper mapper;

    public void salvar(AdminRequest request) {
        Admin admin = mapper.toEntity(request);
        repository.save(admin);
    }

    public void atualizar(Long id, AdminUpdateRequest request) {
        Admin admin = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Admin não encontrado"));
        mapper.copyToEntity(request, admin);
        repository.save(admin);
    }

    public void excluir(Long id) {
        repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Admin não encontrado"));
        repository.deleteById(id);
    }

    public Page<AdminResumeResponse> buscarTodos(AdminFiltro filtro, Pageable pageable) {
        return repository.findAll(AdminSpecification.comFiltro(filtro), pageable).map(mapper::toResumeDto);
    }

    public AdminResponse buscarPorId(Long id) {
        Admin admin = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Admin não encontrado"));
        return mapper.toDto(admin);
    }
}
