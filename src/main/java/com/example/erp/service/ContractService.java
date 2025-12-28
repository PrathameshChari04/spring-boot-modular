package com.example.erp.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.erp.dto.ContractResponseDTO;
import com.example.erp.dto.ContractServiceResponseDTO;
import com.example.erp.entity.ClientPOLine;
import com.example.erp.entity.ClientPOMaster;
import com.example.erp.entity.ContractMaster;
import com.example.erp.entity.ContractServiceMaster;
import com.example.erp.entity.ContractServiceRate;
import com.example.erp.entity.ContractServiceRatePolicy;
import com.example.erp.enums.BillingFrequency;
import com.example.erp.enums.BillingType;
import com.example.erp.enums.ContractStatus;
import com.example.erp.enums.EscalationFrequency;
import com.example.erp.enums.EscalationType;
import com.example.erp.enums.POStatus;
import com.example.erp.enums.RateType;
import com.example.erp.repository.ClientPOMasterRepository;
import com.example.erp.repository.ContractMasterRepository;

@Service
public class ContractService {
    
    private final ClientPOMasterRepository poRepository;
    private final ContractMasterRepository contractRepository;

    public ContractService(
            ClientPOMasterRepository poRepository,
            ContractMasterRepository contractRepository
    ) {
        this.poRepository = poRepository;
        this.contractRepository = contractRepository;
    }

    public ContractResponseDTO createContractFromPO(Long clientPOId) {

        ClientPOMaster po = poRepository.findById(clientPOId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Client PO not found")
                );
        
        // if (po.getPoStatus() != POStatus.DRAFT) {
        //     throw new IllegalStateException(
        //             "Only ACTIVE PO can be converted to Contract"
        //     );
        // }

        ContractMaster contract = new ContractMaster(
                generateContractCode(po),
                po.getClientId(),
                BillingFrequency.MONTHLY, // derived / configurable
                po.getValidFrom(),
                po.getValidTo(),
                ContractStatus.DRAFT
        );

        for (ClientPOLine poLine : po.getPoLines()) {

            // 4.1 ContractServiceMaster
            ContractServiceMaster service = new ContractServiceMaster(
                    generateContractServiceCode(contract, poLine),
                    po.getClientPONumber(),
                    poLine.getId().toString(),
                    poLine.getServiceId(),
                    poLine.getBillingType(),
                    poLine.getRateType(),
                    ContractStatus.DRAFT
            );

            contract.addContractService(service);

            // 4.2 ContractServiceRate (from PO rate)
            ContractServiceRate rate = new ContractServiceRate(
                    poLine.getAgreedRate(),
                    poLine.getValidFrom(),
                    poLine.getValidTo(),
                    ContractStatus.DRAFT
            );

            service.addRate(rate);

            if (poLine.getBillingType() == BillingType.FIXED_PER_MONTH) {

        ContractServiceRatePolicy policy =
                new ContractServiceRatePolicy(
                        EscalationType.PERCENTAGE,
                        new BigDecimal("5"),          // 5%
                        EscalationFrequency.YEARLY,
                        contract.getStartDate(),
                        ContractStatus.DRAFT
                );

        service.setRatePolicy(policy);
    }

            
        }

        ContractMaster saved = contractRepository.save(contract);

        // 6️⃣ Response
        return mapToResponse(saved);
    }

    private String generateContractCode(ClientPOMaster po) {
        return "CTR-" + po.getClientPONumber();
    }

    private String generateContractServiceCode(
            ContractMaster contract,
            ClientPOLine poLine
    ) {
        return contract.getContractCode() + "-SVC-" + poLine.getServiceId();
    }

    private ContractResponseDTO mapToResponse(ContractMaster contract) {

    ContractResponseDTO dto = new ContractResponseDTO();
    dto.setContractId(contract.getId());
    dto.setContractCode(contract.getContractCode());
    dto.setClientId(contract.getClientId());
    dto.setBillingFrequency(contract.getBillingFrequency());
    dto.setStartDate(contract.getStartDate());
    dto.setEndDate(contract.getEndDate());
    dto.setStatus(contract.getStatus());

    List<ContractServiceResponseDTO> services = new ArrayList<>();

    for (ContractServiceMaster service : contract.getContractServices()) {

        ContractServiceRate rate = service.getContractServiceRates().get(0);

        ContractServiceResponseDTO s = new ContractServiceResponseDTO();
        s.setContractServiceCode(service.getContractServiceCode());
        s.setServiceId(service.getServiceId());
        s.setBillingType(service.getBillingType());
        s.setRateType(service.getRateType());
        s.setClientRate(rate.getClientRate());
        s.setRateValidFrom(rate.getValidFrom());
        s.setRateValidTo(rate.getValidTo());
        s.setStatus(service.getStatus());

        services.add(s);
    }

    dto.setServices(services);
    return dto;
}

}
