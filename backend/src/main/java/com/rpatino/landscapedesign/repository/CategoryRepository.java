package com.rpatino.landscapedesign.repository;

import com.rpatino.landscapedesign.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository
        extends JpaRepository<Category, Integer> {
}