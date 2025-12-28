package com.example.erp.entity;

import java.math.BigDecimal;
import java.time.YearMonth;

import com.example.erp.enums.BillingCycle;
import com.example.erp.enums.BillingFrequency;
import com.example.erp.enums.BillingScheduleStatus;
import com.example.erp.enums.BillingType;
import com.example.erp.enums.GeneratedFrom;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "billing_schedule")
public class BillingSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String contractCode;
    private String serviceCode;

    @Column(name = "frequency_code")
    private String frequencyCode; // M1, M2, Q1-M1, Q1-M2

    @Column(name = "billing_date")
    private YearMonth billingDate;

    @Enumerated(EnumType.STRING)
    private BillingFrequency billingFrequency;

    @Enumerated(EnumType.STRING)
    private BillingType billingType;

    @Enumerated(EnumType.STRING)
    private BillingCycle billingCycle;

    @Column(name = "rate_snapshot")
    private BigDecimal rateSnapshot;

    @Column(name = "unit_snapshot")
    private Integer unitSnapshot;

    @Enumerated(EnumType.STRING)
    private BillingScheduleStatus status;

    @Enumerated(EnumType.STRING)
    private GeneratedFrom generatedFrom;

    protected BillingSchedule() {
        // JPA
    }

    public BillingSchedule(
            String contractCode,
            String serviceCode,
            String frequencyCode,
            YearMonth billingDate,
            BillingFrequency billingFrequency,
            BillingType billingType,
            BillingCycle billingCycle,
            BigDecimal rateSnapshot,
            Integer unitSnapshot,
            BillingScheduleStatus status,
            GeneratedFrom generatedFrom
    ) {
        this.contractCode = contractCode;
        this.serviceCode = serviceCode;
        this.frequencyCode = frequencyCode;
        this.billingDate = billingDate;
        this.billingFrequency = billingFrequency;
        this.billingType = billingType;
        this.billingCycle = billingCycle;
        this.rateSnapshot = rateSnapshot;
        this.unitSnapshot = unitSnapshot;
        this.status = status;
        this.generatedFrom = generatedFrom;
    }

    /* getters */
}

// @Table(
//     name = "billing_schedule",
//     uniqueConstraints = @UniqueConstraint(
//         columnNames = {
//             "contract_code",
//             "service_code",
//             "billing_date",
//             "generated_from"
//         }
//     )
// )
