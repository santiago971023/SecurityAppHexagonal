package com.app.application.ports.out;

import com.app.infrastructure.entities.UserEntity;
import org.springframework.data.repository.CrudRepository;


public interface UserRepositoryPort extends CrudRepository<UserEntity, Long>{

}
