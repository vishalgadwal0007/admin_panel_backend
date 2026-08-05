package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    // Login User

    public LoginResponse login(LoginRequest request) {

        User user = repo.findByEmail(request.getEmail());

        if (user == null) {
            return null;
        }

        if (!user.getPassword().equals(request.getPassword())) {
            return null;
        }

        LoginResponse response = new LoginResponse();

        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setMessage("Login Successful");

        return response;
    }

    // Add User

    public String addUser(AddUserRequest request) {

        User existingUser = repo.findByEmail(request.getEmail());

        if (existingUser != null) {
            return "Email already exists";
        }

        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());

        repo.save(user);

        return "User Added Successfully";
    }

    // Get All Users

    public List<UserResponse> getAllUsers() {

        List<User> users = repo.findAll();

        List<UserResponse> response = new ArrayList<>();

        for (User user : users) {

            UserResponse dto = new UserResponse();

            dto.setId(user.getId());
            dto.setUsername(user.getUsername());
            dto.setEmail(user.getEmail());
            dto.setRole(user.getRole());

            response.add(dto);
        }

        return response;
    }

    // Get User By Id

    public UserResponse getUserById(GetUserByIdRequest request) {

        User user = repo.findById(request.getId()).orElse(null);

        if (user == null) {
            return null;
        }

        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());

        return response;
    }

    // Update User

    public String updateUser(UpdateUserRequest request) {

        User user = repo.findById(request.getId()).orElse(null);

        if (user == null) {
            return "User not found";
        }

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());

        repo.save(user);

        return "User Updated Successfully";
    }

    // Delete User

    public String deleteUser(DeleteUserRequest request) {

        User user = repo.findById(request.getId()).orElse(null);

        if (user == null) {
            return "User not found";
        }

        repo.delete(user);

        return "User Deleted Successfully";
    }

    // Register User

    public String register(RegisterRequest request) {

        User existingUser = repo.findByEmail(request.getEmail());

        if (existingUser != null) {
            return "Email already exists";
        }

        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole("USER");

        repo.save(user);

        return "Registration Successful";
    }

    // Forgot Password

    public String forgotPassword(ForgotPasswordRequest request) {

        User user = repo.findByEmail(request.getEmail());

        if (user == null) {
            return "User not found";
        }

        user.setPassword(request.getNewPassword());

        repo.save(user);

        return "Password Updated Successfully";
    }

    // Change Password

    public String changePassword(ChangePasswordRequest request) {

        User user = repo.findByEmail(request.getEmail());

        if (user == null) {
            return "User not found";
        }

        if (!user.getPassword().equals(request.getOldPassword())) {
            return "Old Password Incorrect";
        }

        user.setPassword(request.getNewPassword());

        repo.save(user);

        return "Password Changed Successfully";
    }

    // Get Profile

    public User getProfile(GetProfileRequest request) {

        User user = repo.findByEmail(request.getEmail());

        if (user == null) {
            return null;
        }

        return user;
    }

    // Update Profile

    public String updateProfile(ProfileUpdateRequest request) {

        User user = repo.findById(request.getId()).orElse(null);

        if (user == null) {
            return "User not found";
        }

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        repo.save(user);

        return "Profile Updated Successfully";
    }

    // Delete Account

    public String deleteAccount(DeleteAccountRequest request) {

        User user = repo.findByEmail(request.getEmail());

        if (user == null) {
            return "User not found";
        }

        repo.delete(user);

        return "Account Deleted Successfully";
    }

    // Search User

    public List<UserResponse> searchUser(SearchUserRequest request) {

        List<User> users = repo.findByUsernameContainingOrEmailContaining(
                request.getKeyword(),
                request.getKeyword());

        List<UserResponse> response = new ArrayList<>();

        for (User user : users) {

            UserResponse dto = new UserResponse();

            dto.setId(user.getId());
            dto.setUsername(user.getUsername());
            dto.setEmail(user.getEmail());
            dto.setRole(user.getRole());

            response.add(dto);
        }

        return response;
    }
}