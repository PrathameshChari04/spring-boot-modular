package com.example.erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.erp.entity.UserRoleAssignment;

@Repository
public interface UserRoleAssignmentRepository extends JpaRepository<UserRoleAssignment, Long> {

    boolean existsByUser_IdAndEntityNameAndEntityId(Long userId, String entityName, Long entityId);

    // for global access when entityId is null
    boolean existsByUser_IdAndEntityNameAndEntityIdIsNull(Long userId, String entityName);
}

