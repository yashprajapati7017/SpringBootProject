package com.springsecurity.blogappapis.ServiceImple;

import com.springsecurity.blogappapis.Dto.RoleRequestDto;
import com.springsecurity.blogappapis.Dto.RoleResponceDto;
import com.springsecurity.blogappapis.Entity.RoleEntity;
import com.springsecurity.blogappapis.ExceptionHandling.ResourcenNotFound;
import com.springsecurity.blogappapis.Repository.RoleRepo;
import com.springsecurity.blogappapis.Service.RoleService;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl implements RoleService {

    private RoleRepo roleRepo;

    public RoleServiceImpl(RoleRepo roleRepo) {
        this.roleRepo = roleRepo;
    }

    @Override
    public RoleResponceDto findByRoleName(String name) {
        return null;
    }

    @Override
    public RoleResponceDto save(RoleRequestDto roleRequestDto) {
        RoleEntity roleEntity=changeToRoleEntity(roleRequestDto);
        roleRepo.save(roleEntity);
        RoleResponceDto roleResponceDto=changeToRoleResponceDto(roleEntity);
        return roleResponceDto;
    }

    @Override
    public RoleResponceDto findById(Integer id) {
        RoleEntity roleEntity=roleRepo.findById(id).orElseThrow(
                ()->new ResourcenNotFound("role",id)
                );
        RoleResponceDto roleResponceDto=changeToRoleResponceDto(roleEntity);
        return roleResponceDto;
    }

    @Override
    public RoleResponceDto update(RoleRequestDto roleRequestDto, int id) {

        RoleEntity roleEntity=roleRepo.findById(id).orElseThrow(
                ()->new ResourcenNotFound("role",id));

        roleEntity.setRoleName(roleRequestDto.getRoleName());
        roleRepo.save(roleEntity);

        RoleResponceDto roleResponceDto=changeToRoleResponceDto(roleEntity);
        return roleResponceDto;
    }

    @Override
    public void deleteById(Integer id) {

        RoleEntity roleEntity=roleRepo.findById(id).orElseThrow(
                ()->new ResourcenNotFound("role",id));
        roleRepo.delete(roleEntity);
    }

    public RoleEntity changeToRoleEntity(RoleRequestDto roleRequestDto) {

        RoleEntity roleEntity = new RoleEntity();
        roleEntity.setRoleName(roleRequestDto.getRoleName());
        return roleEntity;
    }

    public RoleResponceDto changeToRoleResponceDto(RoleEntity roleEntity) {
        RoleResponceDto roleResponceDto = new RoleResponceDto();
        roleResponceDto.setRoleName(roleEntity.getRoleName());
        roleResponceDto.setRoleId(roleEntity.getRoleId());
        return roleResponceDto;
    }

}
