package com.example.erp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.erp.dto.ClientPORequestDTO;
import com.example.erp.dto.ClientPOResponseDTO;
import com.example.erp.service.ClientPOService;

@RestController
@RequestMapping("/api/client-pos")
public class ClientPOController {

    private final ClientPOService clientPOService;

    public ClientPOController(ClientPOService clientPOService) {
        this.clientPOService = clientPOService;
    }

    @PostMapping
    public ResponseEntity<ClientPOResponseDTO> createPO(
            @RequestBody ClientPORequestDTO request) {
        return ResponseEntity.ok(clientPOService.createPO(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientPOResponseDTO> getPO(@PathVariable Long id) {
        return ResponseEntity.ok(clientPOService.getPO(id));
    }
}
