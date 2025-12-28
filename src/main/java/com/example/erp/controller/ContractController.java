package com.example.erp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.erp.dto.ContractResponseDTO;
import com.example.erp.service.ContractService;

@RestController
@RequestMapping("/api/contracts")
public class ContractController {

    private final ContractService contractService;

    public ContractController(ContractService contractService) {
        this.contractService = contractService;
    }

    @PostMapping("/from-po/{poId}")
    public ResponseEntity<ContractResponseDTO> createFromPO(
            @PathVariable Long poId
    ) {
        return ResponseEntity.ok(
                contractService.createContractFromPO(poId)
        );
    }
}
