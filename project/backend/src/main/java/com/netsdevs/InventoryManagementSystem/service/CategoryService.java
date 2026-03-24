package com.netsdevs.InventoryManagementSystem.service;

import com.netsdevs.InventoryManagementSystem.dto.CategoryDTO;
import com.netsdevs.InventoryManagementSystem.dto.Response;

public interface CategoryService {
    Response createCategory(CategoryDTO categoryDTO);
    Response getAllCategories();
    Response getCategoryById(Long id);
    Response updateCategory(Long id, CategoryDTO categoryDTO);
    Response deleteCategory(Long id);
}

