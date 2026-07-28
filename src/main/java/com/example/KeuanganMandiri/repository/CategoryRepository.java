package com.example.KeuanganMandiri.repository;

import com.example.KeuanganMandiri.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}