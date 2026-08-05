package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AddWalletTransactionRequest;
import com.example.demo.dto.DeleteTransactionRequest;
import com.example.demo.dto.GetAllTransactionResponse;
import com.example.demo.dto.GetTransactionByIdRequest;
import com.example.demo.dto.SearchTransactionRequest;
import com.example.demo.dto.UpdateTransactionRequest;
import com.example.demo.entity.WalletTransaction;
import com.example.demo.repository.WalletTransactionRepository;

@Service
public class WalletTransactionService {

    @Autowired
    private WalletTransactionRepository repo;

    // Add Transaction

    public String addTransaction(AddWalletTransactionRequest request) {

        WalletTransaction transaction = new WalletTransaction();

        transaction.setUserId(request.getUserId());
        transaction.setAmount(request.getAmount());
        transaction.setType(request.getType());
        transaction.setDate(request.getDate());

        repo.save(transaction);

        return "Transaction Added Successfully";
    }

    // Get All Transactions

    public List<GetAllTransactionResponse> getAllTransactions() {

        List<WalletTransaction> transactions = repo.findAll();

        List<GetAllTransactionResponse> response = new ArrayList<>();

        for (WalletTransaction transaction : transactions) {

            GetAllTransactionResponse dto = new GetAllTransactionResponse();

            dto.setId(transaction.getId());
            dto.setUserId(transaction.getUserId());
            dto.setAmount(transaction.getAmount());
            dto.setType(transaction.getType());
            dto.setDate(transaction.getDate());

            response.add(dto);
        }

        return response;
    }

    // Get Transaction By Id

    public WalletTransaction getTransactionById(GetTransactionByIdRequest request) {

        WalletTransaction transaction = repo.findById(request.getId()).orElse(null);

        if (transaction == null) {
            return null;
        }

        return transaction;
    }

    // Update Transaction

    public String updateTransaction(UpdateTransactionRequest request) {

        WalletTransaction transaction = repo.findById(request.getId()).orElse(null);

        if (transaction == null) {
            return "Transaction not found";
        }

        transaction.setUserId(request.getUserId());
        transaction.setAmount(request.getAmount());
        transaction.setType(request.getType());
        transaction.setDate(request.getDate());

        repo.save(transaction);

        return "Transaction Updated Successfully";
    }

    // Delete Transaction

    public String deleteTransaction(DeleteTransactionRequest request) {

        WalletTransaction transaction = repo.findById(request.getId()).orElse(null);

        if (transaction == null) {
            return "Transaction not found";
        }

        repo.delete(transaction);

        return "Transaction Deleted Successfully";
    }

    // Search Transaction

    public List<GetAllTransactionResponse> searchTransaction(SearchTransactionRequest request) {

        List<WalletTransaction> transactions = repo.findByTypeContaining(request.getKeyword());

        List<GetAllTransactionResponse> response = new ArrayList<>();

        for (WalletTransaction transaction : transactions) {

            GetAllTransactionResponse dto = new GetAllTransactionResponse();

            dto.setId(transaction.getId());
            dto.setUserId(transaction.getUserId());
            dto.setAmount(transaction.getAmount());
            dto.setType(transaction.getType());
            dto.setDate(transaction.getDate());

            response.add(dto);
        }

        return response;
    }

}