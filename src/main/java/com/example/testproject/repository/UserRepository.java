package com.example.testproject.repository;

import com.example.testproject.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByUsername(String username);


    UserEntity findByUsernameAndPassword(String username, String password);
}
