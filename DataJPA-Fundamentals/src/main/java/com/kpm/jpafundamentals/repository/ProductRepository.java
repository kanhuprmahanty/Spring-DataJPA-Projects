package com.kpm.jpafundamentals.repository;

import com.kpm.jpafundamentals.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
