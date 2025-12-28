package com.example.erp.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import com.example.erp.enums.BillingType;
import com.example.erp.enums.ConsumptionUnitType;
import com.example.erp.enums.POStatus;
import com.example.erp.enums.RateType;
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
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "client_po_line")
public class ClientPOLine{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_po_master_id", nullable = false)
    private ClientPOMaster clientPOMaster;

    @Column(name = "service_id", nullable = false)
    private Long serviceId;

    private String serviceAlias;

    @Enumerated(EnumType.STRING)
    private BillingType billingType;

    @Enumerated(EnumType.STRING)
    private RateType rateType;

    private BigDecimal agreedRate;

    @Enumerated(EnumType.STRING)
    private ConsumptionUnitType consumptionUnitType;

    private Integer approvedUnitCount;

    private LocalDate validFrom;
    private LocalDate validTo;

    @Enumerated(EnumType.STRING)
    private POStatus poStatus;

    public ClientPOLine(){}

    public ClientPOLine(
        Long serviceId,
        String serviceAlias,
        BillingType billingType,
        RateType rateType,
        BigDecimal agreedRate,
        ConsumptionUnitType consumptionUnitType,
        Integer approvedUnitCount,
        LocalDate validFrom,
        LocalDate validTo,
        POStatus poStatus
) {
    this.serviceId = serviceId;
    this.serviceAlias = serviceAlias;
    this.billingType = billingType;
    this.rateType = rateType;
    this.agreedRate = agreedRate;
    this.consumptionUnitType = consumptionUnitType;
    this.approvedUnitCount = approvedUnitCount;
    this.validFrom = validFrom;
    this.validTo = validTo;
    this.poStatus = poStatus;
}

}
