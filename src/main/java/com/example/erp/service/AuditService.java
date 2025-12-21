package com.example.erp.service;

import java.util.Objects;

import org.springframework.stereotype.Service;

import com.example.erp.entity.AuditLog;
import com.example.erp.repository.AuditLogRepository;
import com.example.erp.enums.*;

@Service
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    public AuditService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    /* -----------------------------
       ROOT ENTITY EVENTS
       ----------------------------- */

    public void logCreate(EntityType entityType, Long entityId) {
        save(entityType, entityId, null, null, null, AuditAction.CREATE);
    }

    private void save(
            EntityType entityType,
            Long entityId,
            String fieldName,
            String oldValue,
            String newValue,
            AuditAction action
    ) {

        AuditLog log = new AuditLog();
        log.setEntityType(EntityType.valueOf(entityType.name()));
        log.setEntityId(entityId);
        log.setFieldName(fieldName);
        log.setOldValue(oldValue);
        log.setNewValue(newValue);
        log.setAction(AuditAction.valueOf(action.name()));

        auditLogRepository.save(log);
    }

     public void logFieldChange(
            EntityType entityType,
            Long entityId,
            String fieldName,
            Object oldValue,
            Object newValue
    ) {

        if (Objects.equals(oldValue, newValue)) {
            return; // IMPORTANT: no noise
        }

        save(
            entityType,
            entityId,
            fieldName,
            value(oldValue),
            value(newValue),
            AuditAction.UPDATE
        );
    }

    private String value(Object obj) {
        return obj == null ? null : obj.toString();
    }

    public void logStatusChange(EntityType clientPo, Long poId, String name, String name2, AuditAction submit) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'logStatusChange'");
    }

    
    
}


