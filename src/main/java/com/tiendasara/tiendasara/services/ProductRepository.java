package com.tiendasara.tiendasara.services;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tiendasara.tiendasara.models.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}