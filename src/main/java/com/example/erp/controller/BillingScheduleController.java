package com.example.erp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.erp.entity.ContractMaster;
import com.example.erp.repository.ContractMasterRepository;
import com.example.erp.service.BillingScheduleService;

@RestController
@RequestMapping("/api/billing-schedules")
public class BillingScheduleController {

    private final ContractMasterRepository contractRepository;
    private final BillingScheduleService billingScheduleService;

    public BillingScheduleController(
            ContractMasterRepository contractRepository,
            BillingScheduleService billingScheduleService
    ) {
        this.contractRepository = contractRepository;
        this.billingScheduleService = billingScheduleService;
    }

    @PostMapping("/generate/{contractId}")
    public ResponseEntity<String> generateBillingSchedule(
            @PathVariable Long contractId
    ) {
        ContractMaster contract = contractRepository.findById(contractId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Contract not found with id: " + contractId
                        )
                );

        billingScheduleService.generateInitialSchedule(contract);

        return ResponseEntity.ok(
                "Billing schedule generated successfully for contract: "
                        + contract.getContractCode()
        );
    }
}
