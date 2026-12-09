package com.example.Testing.repository;

import com.example.Testing.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product , Long> {
    public boolean existsByName(String name);
}
