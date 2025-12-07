package com.example.erp.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.erp.entity.Client;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
}
