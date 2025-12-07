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
@Table(name = "vertical")
public class Vertical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // e.g. "RETAIL", "SME", "ENTERPRISE"
    @Column(nullable = false, unique = true, length = 64)
    private String name;

    @Column(length = 128)
    private String code; // optional short code

    @OneToMany(mappedBy = "vertical")
    private Set<Client> clients = new HashSet<>();

    // getters and setters
}

