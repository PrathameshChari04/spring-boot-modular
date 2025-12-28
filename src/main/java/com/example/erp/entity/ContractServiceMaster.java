package com.example.erp.entity;

import java.util.ArrayList;
import java.util.List;

import com.example.erp.enums.BillingType;
import com.example.erp.enums.ContractStatus;
import com.example.erp.enums.RateType;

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
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(
    name = "contract_service_master"
)
public class ContractServiceMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "contract_service_code", nullable = false, updatable = false)
    private String contractServiceCode;

    @Column(name = "source_po_number")
    private String sourcePONumber;

    @Column(name = "source_po_line_number")
    private String sourcePOLineNumber;

    @Column(name = "service_id", nullable = false)
    private Long serviceId; // FK to ServiceMaster

    @Enumerated(EnumType.STRING)
    private BillingType billingType;

    @Enumerated(EnumType.STRING)
    private RateType rateType;

    @Enumerated(EnumType.STRING)
    private ContractStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contract_id", nullable = false)
    private ContractMaster contractMaster;

    @OneToMany(
        mappedBy = "contractServiceMaster",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<ContractServiceRate> contractServiceRates = new ArrayList<>();

    @OneToMany(
        mappedBy = "contractServiceMaster",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<SlabRate> slabRates = new ArrayList<>();

    @OneToOne(
        mappedBy = "contractServiceMaster",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private ContractServiceRatePolicy ratePolicy;

    public void addRate(ContractServiceRate rate) {
    contractServiceRates.add(rate);
    rate.setContractServiceMaster(this);
    }

    public ContractServiceMaster() {
    }

    public ContractServiceMaster(
            String contractServiceCode,
            String sourcePONumber,
            String sourcePOLineNumber,
            Long serviceId,
            BillingType billingType,
            RateType rateType,
            ContractStatus status
    ) {
        this.contractServiceCode = contractServiceCode;
        this.sourcePONumber = sourcePONumber;
        this.sourcePOLineNumber = sourcePOLineNumber;
        this.serviceId = serviceId;
        this.billingType = billingType;
        this.rateType = rateType;
        this.status = status;
    }

    void setContractMaster(ContractMaster contractMaster) {
        this.contractMaster = contractMaster;
    }

    public void setRatePolicy(ContractServiceRatePolicy policy) {
    this.ratePolicy = policy;
    policy.setContractServiceMaster(this);
}


    /* getters */
}
