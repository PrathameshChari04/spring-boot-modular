// package com.example.erp.config;

// import java.time.LocalDateTime;
// import java.time.OffsetDateTime;

// import org.springframework.boot.CommandLineRunner;
// import org.springframework.stereotype.Component;

// import com.example.erp.entity.ServiceMaster;
// import com.example.erp.repository.ServiceMasterRepository;

// import lombok.RequiredArgsConstructor;

// @Component
// @RequiredArgsConstructor
// public class CommandLineTest implements CommandLineRunner{
    
//     private final ServiceMasterRepository serviceMasterRepository;

//     @Override
//     public void run(String... args){

//         ServiceMaster adv = new ServiceMaster();
//         adv.setServiceCode("ADV");
//         adv.setServiceName("ADV");
//         adv.setServiceDescription("ADV");
//         adv.setCreatedAt(OffsetDateTime.now());
//         adv.setCreatedBy("SYSTEM");
//         serviceMasterRepository.save(adv);
//         ServiceMaster cbs = new ServiceMaster();
//         cbs.setServiceCode("CBS");
//         cbs.setServiceName("CBS");
//         cbs.setServiceDescription("CBS");
//         cbs.setCreatedAt(OffsetDateTime.now());
//         cbs.setCreatedBy("SYSTEM");
//         serviceMasterRepository.save(cbs);
//         System.out.println("Service Added Successfully");
//     }
    
// }
