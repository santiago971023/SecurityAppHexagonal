package com.app.application.ports.out;

import com.app.infrastructure.entities.RoleEntity;
import org.springframework.data.repository.CrudRepository;

public interface RoleRepositoryPort extends CrudRepository<RoleEntity, Long> {
}
