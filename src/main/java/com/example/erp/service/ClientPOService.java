package com.example.erp.service;

import org.springframework.stereotype.Service;

import com.example.erp.dto.CreatePORequest;
import com.example.erp.entity.ClientPOLine;
import com.example.erp.entity.ClientPOMaster;
import com.example.erp.enums.AuditAction;
import com.example.erp.enums.EntityType;
import com.example.erp.enums.POStatus;
import com.example.erp.repository.ClientPOMasterRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ClientPOService {

    private final ClientPOMasterRepository poRepo;
    private final AuditService auditService;

    public ClientPOService(
            ClientPOMasterRepository poRepo,
            AuditService auditService
    ) {
        this.poRepo = poRepo;
        this.auditService = auditService;
    }

    public Long createPO(CreatePORequest req) {

        ClientPOMaster po = new ClientPOMaster();
        po.setClientPONumber(req.clientPONumber());
        po.setClientId(req.clientId());
        po.setPoType(req.poType());
        po.setPoDate(req.poDate());
        po.setValidFrom(req.validFrom());
        po.setValidTo(req.validTo());
        po.setPoStatus(POStatus.DRAFT);

        if (req.parentPOId() != null) {
            ClientPOMaster parent = poRepo.findById(req.parentPOId())
                    .orElseThrow(() -> new IllegalArgumentException("Parent PO not found"));
            po.setParentPO(parent);
        }

        req.lines().forEach(l -> {
            ClientPOLine line = new ClientPOLine();
            line.setServiceId(l.serviceId());
            line.setServiceAlias(l.serviceAlias());
            line.setBillingType(l.billingType());
            line.setRateType(l.rateType());
            line.setAgreedRate(l.agreedRate());
            po.addLine(line);
        });

        
        poRepo.save(po);

        // AUDIT: root create only
        auditService.logCreate(EntityType.CLIENT_PO, po.getId());

        return po.getId();
    }

    public void submitPO(Long poId) {
        ClientPOMaster po = getEditablePO(poId);

        auditService.logStatusChange(
                EntityType.CLIENT_PO,
                poId,
                po.getPoStatus().name(),
                POStatus.SUBMITTED.name(),
                AuditAction.SUBMIT
        );

        po.setPoStatus(POStatus.SUBMITTED);
    }

    public void approvePO(Long poId) {
        ClientPOMaster po = poRepo.findById(poId)
                .orElseThrow(() -> new IllegalArgumentException("PO not found"));

        if (po.getPoStatus() != POStatus.SUBMITTED) {
            throw new IllegalStateException("PO must be submitted first");
        }

        auditService.logStatusChange(
                EntityType.CLIENT_PO,
                poId,
                po.getPoStatus().name(),
                POStatus.APPROVED.name(),
                AuditAction.APPROVE
        );

        po.setPoStatus(POStatus.APPROVED);
    }

    private ClientPOMaster getEditablePO(Long poId) {
        ClientPOMaster po = poRepo.findById(poId)
                .orElseThrow(() -> new IllegalArgumentException("PO not found"));

        if (po.getPoStatus() != POStatus.DRAFT) {
            throw new IllegalStateException("PO not editable");
        }
        return po;
    }
}
