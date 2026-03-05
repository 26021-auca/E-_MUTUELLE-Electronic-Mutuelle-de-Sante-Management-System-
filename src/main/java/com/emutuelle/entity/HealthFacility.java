package com.emutuelle.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class HealthFacility {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String type;

    @ManyToMany
    @JoinTable(
        name = "healthfacility_membership",
        joinColumns = @JoinColumn(name = "healthfacility_id"),
        inverseJoinColumns = @JoinColumn(name = "membership_id")
    )
    private Set<Membership> memberships = new HashSet<>();

    // Getters and Setters
}