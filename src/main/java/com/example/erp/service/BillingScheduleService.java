package com.example.erp.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.erp.entity.BillingSchedule;
import com.example.erp.entity.ContractMaster;
import com.example.erp.entity.ContractServiceMaster;
import com.example.erp.entity.ContractServiceRate;
import com.example.erp.entity.ContractServiceRatePolicy;
import com.example.erp.enums.BillingCycle;
import com.example.erp.enums.BillingFrequency;
import com.example.erp.enums.BillingScheduleStatus;
import com.example.erp.enums.BillingType;
import com.example.erp.enums.ContractStatus;
import com.example.erp.enums.EscalationType;
import com.example.erp.enums.GeneratedFrom;
import com.example.erp.repository.BillingScheduleRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class BillingScheduleService {

    private final BillingScheduleRepository billingScheduleRepository;

    public BillingScheduleService(
            BillingScheduleRepository billingScheduleRepository) {
        this.billingScheduleRepository = billingScheduleRepository;
    }

    public void generateInitialSchedule(ContractMaster contract) {

        for (ContractServiceMaster service : contract.getContractServices()) {

            for (ContractServiceRate rate : service.getContractServiceRates()) {

                generateScheduleForRate(contract, service, rate);
            }
        }
    }

    private void generateScheduleForRate(
            ContractMaster contract,
            ContractServiceMaster service,
            ContractServiceRate rate) {

        YearMonth start = YearMonth.from(rate.getValidFrom());
        YearMonth end = YearMonth.from(rate.getValidTo());

        if (contract.getBillingFrequency() == BillingFrequency.MONTHLY) {
            generateMonthly(contract, service, rate, start, end);
        } else {
            generateQuarterly(contract, service, rate, start, end);
        }
    }

    private BillingCycle resolveBillingCycle(BillingType billingType) {

        return switch (billingType) {
            case FIXED_ONCE_PER_CONTRACT -> BillingCycle.ONCE;
            case FIXED_PER_MONTH -> BillingCycle.MONTHLY;
            case FIXED_PER_QUARTER -> BillingCycle.QUARTERLY;
            case FIXED_PER_YEAR -> BillingCycle.YEARLY;
            case ARREAR -> BillingCycle.MONTHLY;
        };
    }

    private String generateFrequencyCode(
            BillingFrequency frequency,
            int quarterIndex,
            int monthIndex) {
        if (frequency == BillingFrequency.MONTHLY) {
            return "M" + monthIndex;
        }
        return "Q" + quarterIndex + "-M" + monthIndex;
    }

    private void generateMonthly(
            ContractMaster contract,
            ContractServiceMaster service,
            ContractServiceRate rate,
            YearMonth start,
            YearMonth end) {
        int monthIndex = 1;

        for (YearMonth ym = start; !ym.isAfter(end); ym = ym.plusMonths(1)) {

            BillingSchedule schedule = new BillingSchedule(
                    contract.getContractCode(),
                    service.getContractServiceCode(),
                    generateFrequencyCode(BillingFrequency.MONTHLY, 0, monthIndex),
                    ym,
                    BillingFrequency.MONTHLY,
                    service.getBillingType(),
                    resolveBillingCycle(service.getBillingType()),
                    rate.getClientRate(),
                    null,
                    BillingScheduleStatus.PENDING,
                    GeneratedFrom.INITIAL);

            billingScheduleRepository.save(schedule);
            monthIndex++;
        }
    }

    private void generateQuarterly(
            ContractMaster contract,
            ContractServiceMaster service,
            ContractServiceRate rate,
            YearMonth start,
            YearMonth end) {
        int quarterIndex = 1;

        for (YearMonth quarterStart = start; !quarterStart.isAfter(end); quarterStart = quarterStart.plusMonths(3)) {

            for (int month = 1; month <= 3; month++) {

                YearMonth billingMonth = quarterStart.plusMonths(month - 1);

                if (billingMonth.isAfter(end)) {
                    break;
                }

                BillingSchedule schedule = new BillingSchedule(
                        contract.getContractCode(),
                        service.getContractServiceCode(),
                        generateFrequencyCode(
                                BillingFrequency.QUARTERLY,
                                quarterIndex,
                                month),
                        billingMonth,
                        BillingFrequency.QUARTERLY,
                        service.getBillingType(),
                        resolveBillingCycle(service.getBillingType()),
                        rate.getClientRate(),
                        null,
                        BillingScheduleStatus.PENDING,
                        GeneratedFrom.INITIAL);

                billingScheduleRepository.save(schedule);
            }
            quarterIndex++;
        }
    }

    private BigDecimal applyEscalation(
            BigDecimal baseRate,
            BigDecimal percent,
            int yearsElapsed) {
        BigDecimal multiplier = BigDecimal.ONE;

        for (int i = 0; i < yearsElapsed; i++) {
            multiplier = multiplier.add(
                    percent.divide(BigDecimal.valueOf(100)));
        }

        return baseRate.multiply(multiplier)
                .setScale(2, RoundingMode.HALF_UP);
    }

    private int yearsBetween(LocalDate effectiveFrom, YearMonth billingMonth) {

        LocalDate billingDate = billingMonth.atDay(1);

        if (billingDate.isBefore(effectiveFrom)) {
            return 0;
        }

        return billingDate.getYear() - effectiveFrom.getYear();
    }

    @Transactional
    public void applyEscalation(ContractMaster contract) {

        for (ContractServiceMaster service : contract.getContractServices()) {

            ContractServiceRatePolicy policy = service.getRatePolicy();

            if (policy == null || policy.getStatus() != ContractStatus.DRAFT) {
                continue;
            }

            if (policy.getEscalationType() != EscalationType.FLAT) {
                continue;
            }

            applyYearlyEscalation(contract, service, policy);
        }
    }

    private void applyYearlyEscalation(
        ContractMaster contract,
        ContractServiceMaster service,
        ContractServiceRatePolicy policy
) {
    List<BillingSchedule> schedules =
            billingScheduleRepository.findByContractCodeAndServiceCode(
                    contract.getContractCode(),
                    service.getContractServiceCode()
            );

    // base rate = first INITIAL schedule
    BigDecimal baseRate = schedules.stream()
            .filter(s -> s.getGeneratedFrom() == GeneratedFrom.INITIAL)
            .findFirst()
            .orElseThrow(() ->
                    new IllegalStateException("Base rate schedule missing")
            )
            .getRateSnapshot();

    for (BillingSchedule schedule : schedules) {

        int yearsElapsed = yearsBetween(
                policy.getEffectiveFrom(),
                schedule.getBillingDate()
        );

        if (yearsElapsed <= 0) {
            continue;
        }

        BigDecimal escalatedRate = applyEscalation(
                baseRate,
                policy.getEscalationPercent(),
                yearsElapsed
        );

        // create NEW schedule (do NOT overwrite)
        BillingSchedule escalated = new BillingSchedule(
                schedule.getContractCode(),
                schedule.getServiceCode(),
                schedule.getFrequencyCode(),
                schedule.getBillingDate(),
                schedule.getBillingFrequency(),
                schedule.getBillingType(),
                schedule.getBillingCycle(),
                escalatedRate,
                schedule.getUnitSnapshot(),
                BillingScheduleStatus.PENDING,
                GeneratedFrom.ESCALATION
        );

        billingScheduleRepository.save(escalated);
    }
}

private int monthsBetween(LocalDate effectiveFrom, YearMonth billingMonth) {

    LocalDate billingDate = billingMonth.atDay(1);

    if (billingDate.isBefore(effectiveFrom)) {
        return 0;
    }

    return (billingDate.getYear() - effectiveFrom.getYear()) * 12
            + (billingDate.getMonthValue() - effectiveFrom.getMonthValue());
}


}
