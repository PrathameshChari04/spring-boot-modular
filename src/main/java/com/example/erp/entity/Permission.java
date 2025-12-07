package com.example.erp.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "permission")
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Logical resource: "CLIENT", "CONTRACT", "SERVICE", "INVOICE", etc.
    @Column(nullable = false, length = 64)
    private String resource;

    // Operation: "READ", "CREATE", "UPDATE", "DELETE", "APPROVE", etc.
    @Column(nullable = false, length = 64)
    private String action;

    // Unique name for convenience: e.g. "CLIENT_READ", "CONTRACT_APPROVE"
    @Column(nullable = false, unique = true, length = 128)
    private String name;

    @Column(length = 256)
    private String description;

    @ManyToMany(mappedBy = "permissions")
    private Set<Role> roles = new HashSet<>();

    // getters and setters
}
