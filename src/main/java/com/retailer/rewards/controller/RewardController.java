package com.retailer.rewards.controller;

import com.retailer.rewards.model.RewardReport;
import com.retailer.rewards.service.RewardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rewards")
@Tag(name = "Rewards", description = "Endpoints for retrieving reward points")
@Slf4j
public class RewardController {

    @Autowired
    private RewardService rewardService;

    /**
     * Retrieves reward reports for all customers.
     *
     * @return a ResponseEntity containing a list of RewardReports
     */
    @Operation(summary = "Get all reward reports", description = "Retrieves reward reports for all customers, including monthly and total points.")
    @GetMapping
    public ResponseEntity<List<RewardReport>> getAllRewards() {
        log.info("REST request to get all reward reports");
        List<RewardReport> reports = rewardService.getAllRewardReports();
        return ResponseEntity.ok(reports);
    }

    /**
     * Retrieves the reward report for a specific customer by their ID.
     *
     * @param customerId the ID of the customer
     * @return a ResponseEntity containing the RewardReport
     */
    @Operation(summary = "Get reward report by customer ID", description = "Retrieves the reward report for a specific customer.")
    @GetMapping("/{customerId}")
    public ResponseEntity<RewardReport> getRewardsByCustomerId(@PathVariable Long customerId) {
        log.info("REST request to get reward report for customer ID: {}", customerId);
        RewardReport report = rewardService.getRewardReportByCustomerId(customerId);
        return ResponseEntity.ok(report);
    }
}
