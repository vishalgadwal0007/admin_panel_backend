package com.example.demo.dto;

import lombok.Data;

@Data
public class ProfileUpdateRequest {

    private Long id;

    private String username;

    private String email;

}