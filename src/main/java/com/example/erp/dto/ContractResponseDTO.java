package com.example.erp.dto;

import java.time.LocalDate;
import java.util.List;

import com.example.erp.enums.BillingFrequency;
import com.example.erp.enums.ContractStatus;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ContractResponseDTO {

    private Long contractId;
    private String contractCode;
    private Long clientId;
    private BillingFrequency billingFrequency;
    private LocalDate startDate;
    private LocalDate endDate;
    private ContractStatus status;

    private List<ContractServiceResponseDTO> services;

    // getters & setters
}
