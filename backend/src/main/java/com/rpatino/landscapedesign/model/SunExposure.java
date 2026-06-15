package com.rpatino.landscapedesign.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "sun_exposure")
public class SunExposure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer sunExposureId;

    @Column(nullable = false, unique = true)
    private String name;
}