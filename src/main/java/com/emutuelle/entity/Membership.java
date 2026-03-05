package com.emutuelle.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Membership {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate startDate;

    private LocalDate endDate;

    @ManyToMany(mappedBy = "memberships")
    private Set<User> users = new HashSet<>();

    @ManyToMany(mappedBy = "memberships")
    private Set<HealthFacility> healthFacilities = new HashSet<>();

    // Getters and Setters
}