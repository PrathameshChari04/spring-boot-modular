package com.example.erp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import com.example.erp.entity.Client;
import com.example.erp.repository.ClientRepository;
import com.example.erp.security.CustomUserDetails;
import com.example.erp.service.AuthorizationService;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientRepository clientRepo;
    private final AuthorizationService authzService;

    public ClientController(ClientRepository clientRepo,
                            AuthorizationService authzService) {
        this.clientRepo = clientRepo;
        this.authzService = authzService;
    }

    // Requires RBAC permission CLIENT_READ
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('CLIENT_READ')")
    public ResponseEntity<Client> getClient(
            @PathVariable Long id,
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        Long userId = userDetails.getId();

        if (!authzService.canAccessClient(userId, id)) {
            return ResponseEntity.status(403).build();
        }

        Client client = clientRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Client not found"));

        return ResponseEntity.ok(client);
    }
}
