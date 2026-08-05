package com.example.demo.dto;

import lombok.Data;

@Data
public class UpdateRechargeRequest {

    private Long id;
    private Long userId;
    private Double amount;
    private String status;
    private String date;

}
