// package com.example.erp.config;

// import com.example.erp.entity.*;
// import com.example.erp.repository.*;
// import com.example.erp.service.AuthorizationService;
// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;
// import org.springframework.boot.CommandLineRunner;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.transaction.annotation.Transactional;

// import java.util.Set;

// @Configuration
// public class AuthTestRunner {

//     private static final Logger log = LoggerFactory.getLogger(AuthTestRunner.class);

//     @Bean
//     @Transactional
//     public CommandLineRunner authDemoRunner(
//             UserRepository userRepo,
//             RoleRepository roleRepo,
//             PermissionRepository permissionRepo,
//             VerticalRepository verticalRepo,
//             ClientRepository clientRepo,
//             UserRoleAssignmentRepository assignmentRepo,
//             AuthorizationService authorizationService,
//             PasswordEncoder passwordEncoder
//     ) {
//         return args -> {

//             log.info("===== AUTH DEMO RUNNER START =====");

//             // --- 1. Create Permissions ---
//             Permission clientRead = new Permission();
//             clientRead.setResource("CLIENT");
//             clientRead.setAction("READ");
//             clientRead.setName("CLIENT_READ");
//             clientRead.setDescription("Read client data");

//             Permission clientUpdate = new Permission();
//             clientUpdate.setResource("CLIENT");
//             clientUpdate.setAction("UPDATE");
//             clientUpdate.setName("CLIENT_UPDATE");
//             clientUpdate.setDescription("Update client data");

//             permissionRepo.save(clientRead);
//             permissionRepo.save(clientUpdate);

//             // --- 2. Create Roles ---
//             Role clientOperator = new Role();
//             clientOperator.setName("CLIENT_OPERATOR");
//             clientOperator.setDescription("Can read specific clients");
//             clientOperator.setPermissions(Set.of(clientRead));

//             Role clientManager = new Role();
//             clientManager.setName("CLIENT_MANAGER");
//             clientManager.setDescription("Can read clients in a vertical");
//             clientManager.setPermissions(Set.of(clientRead, clientUpdate));

//             Role clientAdmin = new Role();
//             clientAdmin.setName("CLIENT_ADMIN");
//             clientAdmin.setDescription("Can read/update all clients");
//             clientAdmin.setPermissions(Set.of(clientRead, clientUpdate));

//             roleRepo.save(clientOperator);
//             roleRepo.save(clientManager);
//             roleRepo.save(clientAdmin);

//             // --- 3. Create Verticals ---
//             Vertical retail = new Vertical();
//             retail.setName("RETAIL");
//             retail.setCode("V-RETAIL");

//             Vertical sme = new Vertical();
//             sme.setName("SME");
//             sme.setCode("V-SME");

//             verticalRepo.save(retail);
//             verticalRepo.save(sme);

//             // --- 4. Create Clients ---
//             Client c1 = new Client();
//             c1.setCode("CUST1001");
//             c1.setName("Client One");
//             c1.setVertical(retail);

//             Client c2 = new Client();
//             c2.setCode("CUST1002");
//             c2.setName("Client Two");
//             c2.setVertical(retail);

//             Client c3 = new Client();
//             c3.setCode("CUST2001");
//             c3.setName("Client Three");
//             c3.setVertical(sme);

//             clientRepo.save(c1);
//             clientRepo.save(c2);
//             clientRepo.save(c3);

//             // --- 5. Create Users ---
//             User userA = new User();
//             userA.setUsername("userA");
//             userA.setEmail("userA@test.com");
//             userA.setPassword(passwordEncoder.encode("password"));
//             userA.setEnabled(true);

//             User userB = new User();
//             userB.setUsername("userB");
//             userB.setEmail("userB@test.com");
//             userB.setPassword(passwordEncoder.encode("password"));
//             userB.setEnabled(true);

//             User admin = new User();
//             admin.setUsername("admin");
//             admin.setEmail("admin@test.com");
//             admin.setPassword(passwordEncoder.encode("password"));
//             admin.setEnabled(true);

//             userRepo.save(userA);
//             userRepo.save(userB);
//             userRepo.save(admin);

//             // --- 6. Assign Roles with ACL (UserRoleAssignment) ---

//             // userA: CLIENT_OPERATOR for only Client c1
//             UserRoleAssignment a1 = new UserRoleAssignment();
//             a1.setUser(userA);
//             a1.setRole(clientOperator);
//             a1.setEntityName("CLIENT");
//             a1.setEntityId(c1.getId());

//             // userB: CLIENT_MANAGER for entire RETAIL vertical
//             UserRoleAssignment b1 = new UserRoleAssignment();
//             b1.setUser(userB);
//             b1.setRole(clientManager);
//             b1.setEntityName("VERTICAL");
//             b1.setEntityId(retail.getId());

//             // admin: CLIENT_ADMIN for ALL clients
//             UserRoleAssignment admin1 = new UserRoleAssignment();
//             admin1.setUser(admin);
//             admin1.setRole(clientAdmin);
//             admin1.setEntityName("CLIENT");
//             admin1.setEntityId(null); // null => ALL clients

//             assignmentRepo.save(a1);
//             assignmentRepo.save(b1);
//             assignmentRepo.save(admin1);

//             log.info("Users, roles, permissions, verticals, clients and assignments created.");

//             Long userAId = userA.getId();
//             Long userBId = userB.getId();
//             Long adminId = admin.getId();

//             Long c1Id = c1.getId();
//             Long c2Id = c2.getId();
//             Long c3Id = c3.getId();

//             // --- 7. Test various authorization cases ---
//             log.info("===== AUTHORIZATION CHECKS =====");

//             // User A: only client c1
//             log.info("UserA -> Client1: {}", authorizationService.canAccessClient(userAId, c1Id)); // expected true
//             log.info("UserA -> Client2: {}", authorizationService.canAccessClient(userAId, c2Id)); // expected false
//             log.info("UserA -> Client3: {}", authorizationService.canAccessClient(userAId, c3Id)); // expected false

//             // User B: all clients in RETAIL vertical (c1, c2), but not SME (c3)
//             log.info("UserB -> Client1: {}", authorizationService.canAccessClient(userBId, c1Id)); // expected true
//             log.info("UserB -> Client2: {}", authorizationService.canAccessClient(userBId, c2Id)); // expected true
//             log.info("UserB -> Client3: {}", authorizationService.canAccessClient(userBId, c3Id)); // expected false

//             // Admin: all clients
//             log.info("Admin -> Client1: {}", authorizationService.canAccessClient(adminId, c1Id)); // expected true
//             log.info("Admin -> Client2: {}", authorizationService.canAccessClient(adminId, c2Id)); // expected true
//             log.info("Admin -> Client3: {}", authorizationService.canAccessClient(adminId, c3Id)); // expected true

//             log.info("===== AUTH DEMO RUNNER END =====");
//         };
//     }
// }
