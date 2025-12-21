package com.example.erp.dto;

import java.math.BigDecimal;

import com.example.erp.enums.BillingType;
import com.example.erp.enums.RateType;

public record CreatePOLineRequest(
        Long serviceId,
        String serviceAlias,
        BillingType billingType,
        RateType rateType,
        BigDecimal agreedRate
) {}
