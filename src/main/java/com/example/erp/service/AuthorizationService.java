package com.example.erp.service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.erp.entity.Client;
import com.example.erp.repository.ClientRepository;
import com.example.erp.repository.UserRoleAssignmentRepository;

@Service
public class AuthorizationService {

    private final UserRoleAssignmentRepository assignmentRepo;
    private final ClientRepository clientRepo;

    public AuthorizationService(UserRoleAssignmentRepository assignmentRepo,
                                ClientRepository clientRepo) {
        this.assignmentRepo = assignmentRepo;
        this.clientRepo = clientRepo;
    }

    @Transactional(readOnly = true)
    public boolean canAccessClient(Long userId, Long clientId) {
        Client client = clientRepo.findById(clientId)
                .orElseThrow(() -> new IllegalArgumentException("Client not found"));

        Long verticalId = client.getVertical() != null
                ? client.getVertical().getId()
                : null;

        // 1) Direct client assignment
        if (assignmentRepo.existsByUser_IdAndEntityNameAndEntityId(userId, "CLIENT", clientId)) {
            return true;
        }

        // 2) Vertical assignment
        if (verticalId != null && assignmentRepo
                .existsByUser_IdAndEntityNameAndEntityId(userId, "VERTICAL", verticalId)) {
            return true;
        }

        // 3) Global access to all clients
        if (assignmentRepo.existsByUser_IdAndEntityNameAndEntityIdIsNull(userId, "CLIENT")) {
            return true;
        }

        return false;
    }
}
