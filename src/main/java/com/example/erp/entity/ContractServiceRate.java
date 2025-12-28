package com.example.erp.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.erp.enums.ContractStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "contract_service_rate")
public class ContractServiceRate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal clientRate;

    private LocalDate validFrom;
    private LocalDate validTo;

    @Enumerated(EnumType.STRING)
    private ContractStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contract_service_id", nullable = false)
    private ContractServiceMaster contractServiceMaster;

    protected ContractServiceRate() {
    }

    public ContractServiceRate(
            BigDecimal clientRate,
            LocalDate validFrom,
            LocalDate validTo,
            ContractStatus status
    ) {
        this.clientRate = clientRate;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.status = status;
    }

    void setContractServiceMaster(ContractServiceMaster contractServiceMaster) {
        this.contractServiceMaster = contractServiceMaster;
    }

    /* getters */
}
