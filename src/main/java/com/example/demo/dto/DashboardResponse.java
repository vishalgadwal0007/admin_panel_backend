package com.example.demo.dto;

import lombok.Data;

@Data
public class DashboardResponse {

    private Long totalUsers;
    private Long totalTransactions;
    private Long totalRecharges;

}