package com.example.erp.repository;

import java.time.YearMonth;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.erp.entity.BillingSchedule;
import com.example.erp.enums.GeneratedFrom;

@Repository
public interface BillingScheduleRepository extends JpaRepository<BillingSchedule, Long> {

    List<BillingSchedule> findByContractCodeAndServiceCode(String contractCode,String serviceCode);

    boolean existsByContractCodeAndServiceCodeAndBillingDateAndGeneratedFrom(
        String contractCode,
        String serviceCode,
        YearMonth billingDate,
        GeneratedFrom generatedFrom
);

}
