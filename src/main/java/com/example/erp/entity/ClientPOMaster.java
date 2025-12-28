package com.example.erp.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.example.erp.enums.POStatus;
import com.example.erp.enums.POType;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Table(name = "client_po_master")
@Entity
public class ClientPOMaster{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String clientPONumber;

    @Column(nullable = false)
    private Long clientId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private POType poType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_po_id")
    private ClientPOMaster parentPO;

    @Column(nullable = false)
    private LocalDate poDate;

    private LocalDate validFrom;
    private LocalDate validTo;

    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal totalPOValue;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private POStatus poStatus;

    @OneToMany(
        mappedBy = "clientPOMaster",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<ClientPOLine> poLines = new ArrayList<>();

    public void addLine(ClientPOLine line) {
        poLines.add(line);
        line.setClientPOMaster(this);
    }
    
    public ClientPOMaster(
        String clientPONumber,
        Long clientId,
        POType poType,
        LocalDate poDate,
        LocalDate validFrom,
        LocalDate validTo,
        POStatus poStatus
) {
    this.clientPONumber = clientPONumber;
    this.clientId = clientId;
    this.poType = poType;
    this.poDate = poDate;
    this.validFrom = validFrom;
    this.validTo = validTo;
    this.poStatus = poStatus;
}

public ClientPOMaster(){}

    
}
