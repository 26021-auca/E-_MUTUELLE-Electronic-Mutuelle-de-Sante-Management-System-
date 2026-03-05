package com.emutuelle.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Province {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String code;

    @OneToMany(mappedBy = "province", cascade = CascadeType.ALL)
    private List<Location> locations = new ArrayList<>();

    // Getters and Setters
}