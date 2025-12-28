package com.example.erp.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.erp.enums.ContractStatus;
import com.example.erp.enums.EscalationFrequency;
import com.example.erp.enums.EscalationType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "contract_service_rate_policy")
public class ContractServiceRatePolicy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private EscalationType escalationType;

    private BigDecimal escalationPercent;

    @Enumerated(EnumType.STRING)
    private EscalationFrequency escalationFrequency;

    private LocalDate effectiveFrom;

    @Enumerated(EnumType.STRING)
    private ContractStatus status;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contract_service_id", nullable = false)
    private ContractServiceMaster contractServiceMaster;

    protected ContractServiceRatePolicy() {
    }

    public ContractServiceRatePolicy(
            EscalationType escalationType,
            BigDecimal escalationPercent,
            EscalationFrequency escalationFrequency,
            LocalDate effectiveFrom,
            ContractStatus status
    ) {
        this.escalationType = escalationType;
        this.escalationPercent = escalationPercent;
        this.escalationFrequency = escalationFrequency;
        this.effectiveFrom = effectiveFrom;
        this.status = status;
    }

    void setContractServiceMaster(ContractServiceMaster contractServiceMaster) {
        this.contractServiceMaster = contractServiceMaster;
    }

    /* getters */
}
