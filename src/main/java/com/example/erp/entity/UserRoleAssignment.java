package com.example.erp.entity;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
    name = "user_role_assignment",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"user_id", "role_id", "entity_name", "entity_id"}
    )
)
public class UserRoleAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Optional label / description of this assignment
    @Column(length = 128)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    /**
     * Type of entity this assignment is scoped to.
     * Examples:
     *  - "CLIENT"
     *  - "VERTICAL"
     *  - "CONTRACT"
     *  - "SERVICE"
     * If null -> treat as pure global RBAC (role without additional scope).
     */
    @Column(name = "entity_name", length = 64)
    private String entityName;

    /**
     * ID of the scoped entity.
     * - When entityName = "CLIENT"   -> clientId
     * - When entityName = "VERTICAL" -> verticalId
     * - When null                    -> all entities of that type (or global if entityName also null)
     */
    @Column(name = "entity_id")
    private Long entityId;

    // getters and setters
}
