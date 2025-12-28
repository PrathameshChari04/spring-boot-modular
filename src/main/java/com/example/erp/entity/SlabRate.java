package com.example.erp.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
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
@Table(name = "slab_rate")
public class SlabRate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer minUnits;
    private Integer maxUnits;

    private BigDecimal rate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contract_service_id", nullable = false)
    private ContractServiceMaster contractServiceMaster;

    protected SlabRate() {
    }

    public SlabRate(
            Integer minUnits,
            Integer maxUnits,
            BigDecimal rate
    ) {
        this.minUnits = minUnits;
        this.maxUnits = maxUnits;
        this.rate = rate;
    }

    void setContractServiceMaster(ContractServiceMaster contractServiceMaster) {
        this.contractServiceMaster = contractServiceMaster;
    }

    /* getters */
}
