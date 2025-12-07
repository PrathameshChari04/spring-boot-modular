package com.example.erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.erp.entity.Permission;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {
}
