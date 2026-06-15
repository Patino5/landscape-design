package com.rpatino.landscapedesign.repository;

import com.rpatino.landscapedesign.model.SoilType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SoilTypeRepository
        extends JpaRepository<SoilType, Integer> {
}
