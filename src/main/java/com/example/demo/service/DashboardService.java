package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.DashboardResponse;
import com.example.demo.repository.RechargeHistoryRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.WalletTransactionRepository;

@Service
public class DashboardService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private WalletTransactionRepository transactionRepo;

    @Autowired
    private RechargeHistoryRepository rechargeRepo;

    public DashboardResponse getDashboard() {

        DashboardResponse response = new DashboardResponse();

        response.setTotalUsers(userRepo.count());
        response.setTotalTransactions(transactionRepo.count());
        response.setTotalRecharges(rechargeRepo.count());

        return response;
    }

}