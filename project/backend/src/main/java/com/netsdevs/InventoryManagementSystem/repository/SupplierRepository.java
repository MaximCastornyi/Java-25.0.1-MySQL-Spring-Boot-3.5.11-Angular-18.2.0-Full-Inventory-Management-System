package com.netsdevs.InventoryManagementSystem.repository;


import com.netsdevs.InventoryManagementSystem.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
}
