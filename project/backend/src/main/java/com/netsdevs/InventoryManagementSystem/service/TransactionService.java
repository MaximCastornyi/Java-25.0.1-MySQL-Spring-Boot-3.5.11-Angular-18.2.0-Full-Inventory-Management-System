package com.netsdevs.InventoryManagementSystem.service;

import com.netsdevs.InventoryManagementSystem.dto.Response;
import com.netsdevs.InventoryManagementSystem.dto.TransactionRequest;
import com.netsdevs.InventoryManagementSystem.enums.TransactionStatus;

public interface TransactionService {
    Response restockInventory(TransactionRequest transactionRequest);
    Response sell(TransactionRequest transactionRequest);
    Response returnToSupplier(TransactionRequest transactionRequest);
    Response getAllTransactions(int page, int size, String searchText);
    Response getTransactionById(Long id);
    Response getAllTransactionByMonthAndYear(int month, int year);
    Response updateTransactionStatus(Long transactionId, TransactionStatus transactionStatus);
}

