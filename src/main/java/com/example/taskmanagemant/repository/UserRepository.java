package com.example.taskmanagemant.repository;

import com.example.taskmanagemant.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Integer> {
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

    boolean existsByUsernameAndIdNot(String username, Integer id);
    boolean existsByEmailAndIdNot(String email, Integer id);

    Optional<UserEntity> findByIdAndIsEnabledTrue(Integer id);
    Page<UserEntity> findAllByIsEnabledTrue(Pageable pageable);
}
