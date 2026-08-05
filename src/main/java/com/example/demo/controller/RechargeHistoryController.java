package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.AddRechargeRequest;
import com.example.demo.dto.DeleteRechargeRequest;
import com.example.demo.dto.GetAllRechargeResponse;
import com.example.demo.dto.GetRechargeByIdRequest;
import com.example.demo.dto.SearchRechargeRequest;
import com.example.demo.dto.UpdateRechargeRequest;
import com.example.demo.entity.RechargeHistory;
import com.example.demo.service.RechargeHistoryService;

@RestController
@RequestMapping("/recharge")
@CrossOrigin("*")
public class RechargeHistoryController {

    @Autowired
    private RechargeHistoryService service;

    // Add Recharge

    @PostMapping("/add")
    public String addRecharge(@RequestBody AddRechargeRequest request) {
        return service.addRecharge(request);
    }

    // Get All Recharge

    @GetMapping("/get-all")
    public List<GetAllRechargeResponse> getAllRecharge() {
        return service.getAllRecharge();
    }

    // Get Recharge By Id

    @PostMapping("/get-by-id")
    public RechargeHistory getRechargeById(@RequestBody GetRechargeByIdRequest request) {
        return service.getRechargeById(request);
    }

    // Update Recharge

    @PutMapping("/update")
    public String updateRecharge(@RequestBody UpdateRechargeRequest request) {
        return service.updateRecharge(request);
    }

    // Delete Recharge

    @DeleteMapping("/delete")
    public String deleteRecharge(@RequestBody DeleteRechargeRequest request) {
        return service.deleteRecharge(request);
    }

    // Search Recharge

    @PostMapping("/search")
    public List<GetAllRechargeResponse> searchRecharge(
            @RequestBody SearchRechargeRequest request) {

        return service.searchRecharge(request);
    }
}
