package com.example.erp.entity;

import java.math.BigDecimal;

import com.example.erp.enums.BillingType;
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
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "client_po_line")
public class ClientPOLine extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_po_id", nullable = false)
    private ClientPOMaster clientPO;

    @Column(nullable = false)
    private Long serviceId;

    @Column(length = 100)
    private String serviceAlias;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private BillingType billingType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RateType rateType;

    @Column(nullable = false, precision = 18, scale = 6)
    private BigDecimal agreedRate;

}
