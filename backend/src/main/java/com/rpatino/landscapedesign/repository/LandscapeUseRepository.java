package com.rpatino.landscapedesign.repository;

import com.rpatino.landscapedesign.model.LandscapeUse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LandscapeUseRepository
        extends JpaRepository<LandscapeUse, Integer> {
}
