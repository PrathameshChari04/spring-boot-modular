package com.example.erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.erp.entity.ClientPOLine;

@Repository
public interface ClientPOLineRepository
        extends JpaRepository<ClientPOLine, Long> {

    List<ClientPOLine> findByClientPOId(Long clientPOId);
}
