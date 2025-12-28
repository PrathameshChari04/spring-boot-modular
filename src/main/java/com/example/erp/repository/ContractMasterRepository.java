package com.example.erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.erp.entity.ContractMaster;

@Repository
public interface ContractMasterRepository extends JpaRepository<ContractMaster,Long> {
    
}
