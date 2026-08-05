package com.example.demo.dto;

import lombok.Data;

@Data
public class UpdateTransactionRequest {

    private Long id;
    private Long userId;
    private Double amount;
    private String type;
    private String date;

}