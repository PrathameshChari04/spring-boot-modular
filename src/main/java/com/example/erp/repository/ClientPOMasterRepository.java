package com.example.erp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.erp.entity.ClientPOMaster;

@Repository
public interface ClientPOMasterRepository
        extends JpaRepository<ClientPOMaster, Long> {

    Optional<ClientPOMaster> findByClientPONumber(String clientPONumber);
}

