package com.ermapsh.ecommerce.inventoryService.repository;

import com.ermapsh.ecommerce.inventoryService.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
