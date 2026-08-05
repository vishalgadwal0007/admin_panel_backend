package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AddRechargeRequest;
import com.example.demo.dto.DeleteRechargeRequest;
import com.example.demo.dto.GetAllRechargeResponse;
import com.example.demo.dto.GetRechargeByIdRequest;
import com.example.demo.dto.SearchRechargeRequest;
import com.example.demo.dto.UpdateRechargeRequest;
import com.example.demo.entity.RechargeHistory;
import com.example.demo.repository.RechargeHistoryRepository;

@Service
public class RechargeHistoryService {

    @Autowired
    private RechargeHistoryRepository repo;

    // Add Recharge

    public String addRecharge(AddRechargeRequest request) {

        RechargeHistory recharge = new RechargeHistory();

        recharge.setUserId(request.getUserId());
        recharge.setAmount(request.getAmount());
        recharge.setStatus(request.getStatus());
        recharge.setDate(request.getDate());
        recharge.setMobileNumber(request.getMobileNumber());
        recharge.setOperator(request.getOperator());

        repo.save(recharge);

        return "Recharge Added Successfully";
    }

    // Get All Recharge

    public List<GetAllRechargeResponse> getAllRecharge() {

        List<RechargeHistory> recharges = repo.findAll();

        List<GetAllRechargeResponse> response = new ArrayList<>();

        for (RechargeHistory recharge : recharges) {

            GetAllRechargeResponse dto = new GetAllRechargeResponse();

            dto.setId(recharge.getId());
            dto.setUserId(recharge.getUserId());
            dto.setAmount(recharge.getAmount());
            dto.setStatus(recharge.getStatus());
            dto.setDate(recharge.getDate());
            dto.setMobileNumber(recharge.getMobileNumber());
            dto.setOperator(recharge.getOperator());

            response.add(dto);
        }

        return response;
    }

    // Get Recharge By Id

    public RechargeHistory getRechargeById(GetRechargeByIdRequest request) {

        RechargeHistory recharge = repo.findById(request.getId()).orElse(null);

        if (recharge == null) {
            return null;
        }

        return recharge;
    }

    // Update Recharge

    public String updateRecharge(UpdateRechargeRequest request) {

        RechargeHistory recharge = repo.findById(request.getId()).orElse(null);

        if (recharge == null) {
            return "Recharge not found";
        }

        recharge.setUserId(request.getUserId());
        recharge.setAmount(request.getAmount());
        recharge.setStatus(request.getStatus());
        recharge.setDate(request.getDate());

        repo.save(recharge);

        return "Recharge Updated Successfully";
    }

    // Delete Recharge

    public String deleteRecharge(DeleteRechargeRequest request) {

        RechargeHistory recharge = repo.findById(request.getId()).orElse(null);

        if (recharge == null) {
            return "Recharge not found";
        }

        repo.delete(recharge);

        return "Recharge Deleted Successfully";
    }

    // Search Recharge

    public List<GetAllRechargeResponse> searchRecharge(SearchRechargeRequest request) {

        List<RechargeHistory> recharges = repo.findByStatusContaining(request.getKeyword());

        List<GetAllRechargeResponse> response = new ArrayList<>();

        for (RechargeHistory recharge : recharges) {

            GetAllRechargeResponse dto = new GetAllRechargeResponse();

            dto.setId(recharge.getId());
            dto.setUserId(recharge.getUserId());
            dto.setAmount(recharge.getAmount());
            dto.setStatus(recharge.getStatus());
            dto.setDate(recharge.getDate());
            dto.setMobileNumber(recharge.getMobileNumber());
            dto.setOperator(recharge.getOperator());

            response.add(dto);
        }

        return response;
    }
}
