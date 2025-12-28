package com.example.erp.service;

import com.example.erp.dto.ClientPORequestDTO;
import com.example.erp.dto.ClientPOResponseDTO;

public interface ClientPOService {

    ClientPOResponseDTO createPO(ClientPORequestDTO requestDTO);

    ClientPOResponseDTO getPO(Long poId);
}
