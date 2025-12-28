package com.example.erp.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.example.erp.enums.BillingFrequency;
import com.example.erp.enums.ContractStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(
    name = "contract_master"
)
public class ContractMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "contract_code", nullable = false, updatable = false)
    private String contractCode;

    @Column(name = "client_id", nullable = false)
    private Long clientId;   // FK to ClientMaster

    @Enumerated(EnumType.STRING)
    @Column(name = "billing_frequency", nullable = false)
    private BillingFrequency billingFrequency;

    private LocalDate startDate;
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    private ContractStatus status;

    @OneToMany(
        mappedBy = "contractMaster",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<ContractServiceMaster> contractServices = new ArrayList<>();

    protected ContractMaster() {
        // JPA
    }

    public ContractMaster(
            String contractCode,
            Long clientId,
            BillingFrequency billingFrequency,
            LocalDate startDate,
            LocalDate endDate,
            ContractStatus status
    ) {
        this.contractCode = contractCode;
        this.clientId = clientId;
        this.billingFrequency = billingFrequency;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public void addContractService(ContractServiceMaster service) {
        contractServices.add(service);
        service.setContractMaster(this);
    }

    /* getters */
}
