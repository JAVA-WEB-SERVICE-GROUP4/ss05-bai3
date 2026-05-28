package com.k24.ss05bai3.repository;

import com.k24.ss05bai3.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
