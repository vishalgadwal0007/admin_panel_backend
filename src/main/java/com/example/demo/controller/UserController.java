package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.AddUserRequest;
import com.example.demo.dto.ChangePasswordRequest;
import com.example.demo.dto.DeleteAccountRequest;
import com.example.demo.dto.DeleteUserRequest;
import com.example.demo.dto.ForgotPasswordRequest;
import com.example.demo.dto.GetProfileRequest;
import com.example.demo.dto.GetUserByIdRequest;
import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.dto.ProfileUpdateRequest;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.dto.SearchUserRequest;
import com.example.demo.dto.UpdateUserRequest;
import com.example.demo.dto.UserResponse;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService service;

    // Register

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {

        return service.register(request);
    }

    // Login

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        return service.login(request);
    }

    // Forgot Password

    @PutMapping("/forgot-password")
    public String forgotPassword(@RequestBody ForgotPasswordRequest request) {

        return service.forgotPassword(request);
    }

    // Change Password

    @PutMapping("/change-password")
    public String changePassword(@RequestBody ChangePasswordRequest request) {

        return service.changePassword(request);
    }

    // Get Profile

    @PostMapping("/profile")
    public User getProfile(@RequestBody GetProfileRequest request) {

        return service.getProfile(request);
    }

    // Update Profile

    @PutMapping("/update-profile")
    public String updateProfile(@RequestBody ProfileUpdateRequest request) {

        return service.updateProfile(request);
    }

    // Delete Account

    @DeleteMapping("/delete-account")
    public String deleteAccount(@RequestBody DeleteAccountRequest request) {

        return service.deleteAccount(request);
    }

    // Get All Users

    @GetMapping("/get-all-users")
    public List<UserResponse> getAllUsers() {

        return service.getAllUsers();
    }

    // Get User By Id

    @PostMapping("/get-user-by-id")
    public UserResponse getUserById(@RequestBody GetUserByIdRequest request) {

        return service.getUserById(request);
    }

    // Add User

    @PostMapping("/add-user")
    public String addUser(@RequestBody AddUserRequest request) {

        return service.addUser(request);
    }

    // Update User

    @PutMapping("/update-user")
    public String updateUser(@RequestBody UpdateUserRequest request) {

        return service.updateUser(request);
    }

    // Delete User

    @DeleteMapping("/delete-user")
    public String deleteUser(@RequestBody DeleteUserRequest request) {

        return service.deleteUser(request);
    }

    // Search User

    @PostMapping("/search-user")
    public List<UserResponse> searchUser(@RequestBody SearchUserRequest request) {

        return service.searchUser(request);
    }

}