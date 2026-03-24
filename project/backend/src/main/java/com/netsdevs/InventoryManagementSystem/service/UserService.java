package com.netsdevs.InventoryManagementSystem.service;


import com.netsdevs.InventoryManagementSystem.dto.LoginRequest;
import com.netsdevs.InventoryManagementSystem.dto.RegisterRequest;
import com.netsdevs.InventoryManagementSystem.dto.Response;
import com.netsdevs.InventoryManagementSystem.dto.UserDTO;
import com.netsdevs.InventoryManagementSystem.entity.User;

public interface UserService {
    Response registerUser(RegisterRequest registerRequest);
    Response loginUser(LoginRequest loginRequest);
    Response getAllUsers();
    User getCurrentLoggedInUser();
    Response updateUser(Long id, UserDTO userDTO);
    Response deleteUser(Long id);
    Response getUserTransactions(Long id);
}

