package com.rpatino.landscapedesign.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "soil_type")
public class SoilType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer soilTypeId;

    @Column(nullable = false, unique = true)
    private String name;
}