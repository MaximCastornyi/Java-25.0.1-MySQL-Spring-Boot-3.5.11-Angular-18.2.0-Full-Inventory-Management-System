package com.netsdevs.InventoryManagementSystem.service;

import com.netsdevs.InventoryManagementSystem.dto.Response;
import com.netsdevs.InventoryManagementSystem.dto.SupplierDTO;

public interface SupplierService {
    Response addSupplier(SupplierDTO supplierDTO);
    Response updateSupplier(Long id, SupplierDTO supplierDTO);
    Response getAllSuppliers();
    Response getSupplierById(Long id);
    Response deleteSupplier(Long id);
}

