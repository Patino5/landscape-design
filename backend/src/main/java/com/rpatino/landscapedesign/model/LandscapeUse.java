package com.rpatino.landscapedesign.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "landscape_use")
public class LandscapeUse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer landscapeUseId;

    @Column(nullable = false, unique = true)
    private String name;
}