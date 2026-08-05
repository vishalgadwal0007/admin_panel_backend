package com.example.demo.dto;

import lombok.Data;

@Data
public class AddRechargeRequest {

    private Long userId;

    private String mobileNumber;

    private String operator;

    private Double amount;

    private String status;

    private String date;

}
