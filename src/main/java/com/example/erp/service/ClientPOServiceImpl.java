package com.example.erp.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.erp.dto.ClientPOLineDTO;
import com.example.erp.dto.ClientPORequestDTO;
import com.example.erp.dto.ClientPOResponseDTO;
import com.example.erp.entity.ClientPOLine;
import com.example.erp.entity.ClientPOMaster;
import com.example.erp.enums.POStatus;
import com.example.erp.repository.ClientPOMasterRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
public class ClientPOServiceImpl implements ClientPOService {

    private final ClientPOMasterRepository poMasterRepository;

    public ClientPOServiceImpl(ClientPOMasterRepository poMasterRepository) {
        this.poMasterRepository = poMasterRepository;
    }

    @Override
    public ClientPOResponseDTO createPO(ClientPORequestDTO dto) {

        ClientPOMaster po = new ClientPOMaster(
                dto.getClientPONumber(),
                dto.getClientId(),
                dto.getPoType(),
                dto.getPoDate(),
                dto.getValidFrom(),
                dto.getValidTo(),
                POStatus.DRAFT
        );

        if (dto.getParentPOId() != null) {
            ClientPOMaster parent = poMasterRepository
                    .findById(dto.getParentPOId())
                    .orElseThrow(() -> new RuntimeException("Parent PO not found"));
            po.setParentPO(parent);
        }

        BigDecimal total = BigDecimal.ZERO;

        for (ClientPOLineDTO lineDTO : dto.getPoLines()) {

            ClientPOLine line = new ClientPOLine(
                    lineDTO.getServiceId(),
                    lineDTO.getServiceAlias(),
                    lineDTO.getBillingType(),
                    lineDTO.getRateType(),
                    lineDTO.getAgreedRate(),
                    lineDTO.getConsumptionUnitType(),
                    lineDTO.getApprovedUnitCount(),
                    lineDTO.getValidFrom(),
                    lineDTO.getValidTo(),
                    lineDTO.getStatus()
            );

            po.addLine(line);

            if (lineDTO.getAgreedRate() != null && lineDTO.getApprovedUnitCount() != null) {
                total = total.add(
                        lineDTO.getAgreedRate()
                                .multiply(BigDecimal.valueOf(lineDTO.getApprovedUnitCount()))
                );
            }
        }

        po.setTotalPOValue(total);

        ClientPOMaster saved = poMasterRepository.save(po);

        return mapToResponse(saved);
    }

    @Override
    public ClientPOResponseDTO getPO(Long id) {
        ClientPOMaster po = poMasterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("PO not found"));
        return mapToResponse(po);
    }

    private ClientPOResponseDTO mapToResponse(ClientPOMaster po) {

        ClientPOResponseDTO dto = new ClientPOResponseDTO();
        dto.setId(po.getId());
        dto.setClientPONumber(po.getClientPONumber());
        dto.setClientId(po.getClientId());
        dto.setPoType(po.getPoType());
        dto.setParentPOId(
                po.getParentPO() != null ? po.getParentPO().getId() : null
        );
        dto.setPoDate(po.getPoDate());
        dto.setValidFrom(po.getValidFrom());
        dto.setValidTo(po.getValidTo());
        dto.setTotalPOValue(po.getTotalPOValue());
        dto.setStatus(po.getPoStatus());

        List<ClientPOLineDTO> lines = new ArrayList<>();
        for (ClientPOLine line : po.getPoLines()) {
            ClientPOLineDTO l = new ClientPOLineDTO();
            l.setServiceId(line.getServiceId());
            l.setServiceAlias(line.getServiceAlias());
            l.setBillingType(line.getBillingType());
            l.setRateType(line.getRateType());
            l.setAgreedRate(line.getAgreedRate());
            l.setConsumptionUnitType(line.getConsumptionUnitType());
            l.setApprovedUnitCount(line.getApprovedUnitCount());
            l.setValidFrom(line.getValidFrom());
            l.setValidTo(line.getValidTo());
            l.setStatus(line.getPoStatus());
            lines.add(l);
        }

        dto.setPoLines(lines);
        return dto;
    }
}

