package com.example.erp.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.example.erp.enums.POStatus;
import com.example.erp.enums.POType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientPOResponseDTO {

    private Long id;
    private String clientPONumber;
    private Long clientId;

    private POType poType;
    private Long parentPOId;

    private LocalDate poDate;
    private LocalDate validFrom;
    private LocalDate validTo;

    private BigDecimal totalPOValue;
    private POStatus status;

    private List<ClientPOLineDTO> poLines;
}
