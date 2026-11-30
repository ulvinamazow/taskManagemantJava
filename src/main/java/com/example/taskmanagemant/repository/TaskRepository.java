package com.example.taskmanagemant.repository;

import com.example.taskmanagemant.entity.TaskEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, Integer>,
        JpaSpecificationExecutor<TaskEntity> {
    boolean existsByTitleIgnoreCase(String title);
    boolean existsByTitleIgnoreCaseAndIdNot(String title, Integer id);

    @EntityGraph(attributePaths = {"createdBy", "assignee"})
    Optional<TaskEntity> findByIdAndStatusTrue(int id);

    @EntityGraph(attributePaths = {"createdBy", "assignee"})
    Page<TaskEntity> findAll(Specification<TaskEntity> specification, Pageable pageable);
}
