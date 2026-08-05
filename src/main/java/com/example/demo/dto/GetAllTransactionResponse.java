package com.example.demo.dto;

import lombok.Data;

@Data
public class GetAllTransactionResponse {

    private Long id;
    private Long userId;
    private Double amount;
    private String type;
    private String date;

}
