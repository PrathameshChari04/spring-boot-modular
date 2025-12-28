package com.example.erp.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.erp.enums.BillingType;
import com.example.erp.enums.ConsumptionUnitType;
import com.example.erp.enums.POStatus;
import com.example.erp.enums.RateType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientPOLineDTO {

    private Long serviceId;
    private String serviceAlias;
    
    private BillingType billingType;
    private RateType rateType;

    private BigDecimal agreedRate;

    private ConsumptionUnitType consumptionUnitType;
    private Integer approvedUnitCount;

    private LocalDate validFrom;
    private LocalDate validTo;

    private POStatus status;
}
