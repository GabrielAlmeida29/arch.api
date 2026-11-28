package org.example.arch.mappers;

import org.example.arch.dtos.admin.AdminRequest;
import org.example.arch.dtos.admin.AdminResponse;
import org.example.arch.dtos.admin.AdminResumeResponse;
import org.example.arch.dtos.admin.AdminUpdateRequest;
import org.example.arch.entities.Admin;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AdminMapper {

    @Mapping(target = "id", ignore = true)
    Admin toEntity(AdminRequest request);

    void copyToEntity(AdminUpdateRequest resquest, @MappingTarget Admin entity);

    AdminResponse toDto(Admin entity);

    AdminResumeResponse toResumeDto(Admin entity);
}
