package com.app.application.impl;

import com.app.application.ports.out.RoleRepositoryPort;
import com.app.domain.Role;
import com.app.infrastructure.entities.RoleEntity;

public class RoleServiceImpl {


    private final RoleRepositoryPort roleRepositoryPort;

    public RoleServiceImpl(RoleRepositoryPort roleRepositoryPort) {
        this.roleRepositoryPort = roleRepositoryPort;
    }

    public void CreateRole(Role role){
        RoleEntity roleEntity = new RoleEntity();
        roleEntity.setName(role.getName());
        roleEntity.setPermissionList(role.getPermissionList());   
        roleRepositoryPort.save(roleEntity);
    }

}
