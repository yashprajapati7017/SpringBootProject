package com.springsecurity.blogappapis.Repository;

import com.springsecurity.blogappapis.Entity.UserEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<UserEntity, Integer> {

    @EntityGraph(attributePaths = "role")
    public Optional<UserEntity> findByEmail(String email);
}
