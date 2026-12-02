package com.springsecurity.blogappapis.Service;

import com.springsecurity.blogappapis.Dto.RoleRequestDto;
import com.springsecurity.blogappapis.Dto.RoleResponceDto;
import com.springsecurity.blogappapis.Entity.RoleEntity;


public interface RoleService {

    public RoleResponceDto findByRoleName(String name);
    public RoleResponceDto save(RoleRequestDto  roleRequestDto);
    public RoleResponceDto findById(Integer id);
    public RoleResponceDto update(RoleRequestDto roleRequestDto,int id);
    public void deleteById(Integer id);

}
