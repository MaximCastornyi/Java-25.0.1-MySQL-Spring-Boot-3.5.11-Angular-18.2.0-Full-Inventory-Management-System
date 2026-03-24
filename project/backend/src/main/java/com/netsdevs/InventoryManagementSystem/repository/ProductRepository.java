package com.netsdevs.InventoryManagementSystem.repository;

import com.netsdevs.InventoryManagementSystem.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

