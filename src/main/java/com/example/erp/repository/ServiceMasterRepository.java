package com.example.erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.erp.entity.ServiceMaster;

@Repository
public interface ServiceMasterRepository extends JpaRepository<ServiceMaster,Long> {
    
}
