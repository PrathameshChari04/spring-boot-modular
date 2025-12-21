package com.example.erp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.erp.dto.CreatePORequest;
import com.example.erp.service.ClientPOService;

@RestController
@RequestMapping("/api/client-pos")
public class ClientPOController {

    private final ClientPOService poService;

    public ClientPOController(ClientPOService poService) {
        this.poService = poService;
    }

    @PostMapping
    public ResponseEntity<Long> createPO(
            @RequestBody CreatePORequest request
    ) {
        return ResponseEntity.ok(poService.createPO(request));
    }

    @PostMapping("/{id}/submit")
    public ResponseEntity<Void> submit(@PathVariable Long id) {
        poService.submitPO(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<Void> approve(@PathVariable Long id) {
        poService.approvePO(id);
        return ResponseEntity.ok().build();
    }
}
