package com.example.erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.erp.entity.Vertical;

@Repository
public interface VerticalRepository extends JpaRepository<Vertical,Long> {
    
}
