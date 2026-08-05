package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.AddWalletTransactionRequest;
import com.example.demo.dto.DeleteTransactionRequest;
import com.example.demo.dto.GetAllTransactionResponse;
import com.example.demo.dto.GetTransactionByIdRequest;
import com.example.demo.dto.SearchTransactionRequest;
import com.example.demo.dto.UpdateTransactionRequest;
import com.example.demo.entity.WalletTransaction;
import com.example.demo.service.WalletTransactionService;

@RestController
@RequestMapping("/wallet")
@CrossOrigin("*")
public class WalletTransactionController {

    @Autowired
    private WalletTransactionService service;

    // Add Transaction

    @PostMapping("/add")
    public String addTransaction(@RequestBody AddWalletTransactionRequest request) {
        return service.addTransaction(request);
    }

    // Get All Transactions

    @GetMapping("/get-all")
    public List<GetAllTransactionResponse> getAllTransactions() {
        return service.getAllTransactions();
    }

    // Get Transaction By Id

    @PostMapping("/get-by-id")
    public WalletTransaction getTransactionById(@RequestBody GetTransactionByIdRequest request) {
        return service.getTransactionById(request);
    }

    // Update Transaction

    @PutMapping("/update")
    public String updateTransaction(@RequestBody UpdateTransactionRequest request) {
        return service.updateTransaction(request);
    }

    // Delete Transaction

    @DeleteMapping("/delete")
    public String deleteTransaction(@RequestBody DeleteTransactionRequest request) {
        return service.deleteTransaction(request);
    }

    // Search Transaction

    @PostMapping("/search")
    public List<GetAllTransactionResponse> searchTransaction(
            @RequestBody SearchTransactionRequest request) {

        return service.searchTransaction(request);
    }

}