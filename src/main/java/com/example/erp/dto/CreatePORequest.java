package com.example.erp.dto;

import java.time.LocalDate;
import java.util.List;

import com.example.erp.enums.POType;

public record CreatePORequest(String clientPONumber,
        Long clientId,
        POType poType,
        Long parentPOId,
        LocalDate poDate,
        LocalDate validFrom,
        LocalDate validTo,
        String currency,
        List<CreatePOLineRequest> lines) {
}