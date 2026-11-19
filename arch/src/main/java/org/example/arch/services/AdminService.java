package org.example.arch.services;

import lombok.RequiredArgsConstructor;
import org.example.arch.dtos.admin.AdminRequest;
import org.example.arch.dtos.admin.AdminResponse;
import org.example.arch.dtos.admin.AdminUpdateRequest;
import org.example.arch.entities.Admin;
import org.example.arch.mappers.AdminMapper;
import org.example.arch.repositories.AdminRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final AdminRepository repository;
    private final AdminMapper mapper;

    public void salvar(AdminRequest request) {
        Admin admin = mapper.toEntity(request);
        repository.save(admin);
    }

    public void atualizar(Long id, AdminUpdateRequest request){
        Admin admin = repository.findById(id)
                .orElseThrow(RuntimeException::new);
        mapper.copyToEntity(request, admin);
        repository.save(admin);
    }

    public void excluir(Long id){
        repository.findById(id)
                .orElseThrow(RuntimeException::new);
        repository.deleteById(id);
    }

    public List<AdminResponse> buscarTodos(){
       return repository.findAll()
               .stream()
               .map(mapper::toDto)
               .toList();
    }

    public AdminResponse buscarPorId(Long id){
        Admin admin = repository.findById(id).orElseThrow(RuntimeException::new);
        return mapper.toDto(admin);
    }

}
