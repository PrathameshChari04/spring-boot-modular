package com.example.erp.dto;

import java.time.LocalDate;
import java.util.List;

import com.example.erp.enums.POType;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ClientPORequestDTO {

    private String clientPONumber;
    private Long clientId;

    private POType poType;
    private Long parentPOId;

    private LocalDate poDate;
    private LocalDate validFrom;
    private LocalDate validTo;

    private List<ClientPOLineDTO> poLines;
}
