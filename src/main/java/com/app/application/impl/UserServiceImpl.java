package com.app.application.impl;

import com.app.application.ports.in.CreateUserUseCasePort;
import com.app.application.ports.out.UserRepositoryPort;
import com.app.domain.User;
import com.app.infrastructure.entities.UserEntity;

public class UserServiceImpl implements CreateUserUseCasePort {

    private final UserRepositoryPort userRepositoryPort;

    public UserServiceImpl(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    public void createUser(User user){
        UserEntity userEntity = new UserEntity();
        userEntity.setUsername(user.getUsername());
        userEntity.setPassword(user.getPassword());
        userRepositoryPort.save(userEntity);
    }

}
