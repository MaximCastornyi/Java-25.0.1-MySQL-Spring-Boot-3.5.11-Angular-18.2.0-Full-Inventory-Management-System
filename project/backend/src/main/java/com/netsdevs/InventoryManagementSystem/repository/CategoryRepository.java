package com.netsdevs.InventoryManagementSystem.repository;

import com.netsdevs.InventoryManagementSystem.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
