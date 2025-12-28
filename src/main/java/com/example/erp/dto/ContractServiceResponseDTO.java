package com.example.erp.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.erp.enums.BillingType;
import com.example.erp.enums.ContractStatus;
import com.example.erp.enums.RateType;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ContractServiceResponseDTO {

    private String contractServiceCode;
    private Long serviceId;

    private BillingType billingType;
    private RateType rateType;

    private BigDecimal clientRate;
    private LocalDate rateValidFrom;
    private LocalDate rateValidTo;

    private ContractStatus status;

    // getters & setters
}
