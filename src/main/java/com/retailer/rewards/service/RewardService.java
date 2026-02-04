package com.retailer.rewards.service;

import com.retailer.rewards.model.RewardReport;
import java.util.List;

public interface RewardService {
    /**
     * Retrieves the reward report for a specific customer.
     *
     * @param customerId the ID of the customer
     * @return the reward report containing monthly and total points
     */
    RewardReport getRewardReportByCustomerId(Long customerId);

    /**
     * Retrieves reward reports for all customers.
     *
     * @return a list of reward reports for all customers
     */
    List<RewardReport> getAllRewardReports();

    /**
     * Calculates reward points for a single transaction amount.
     *
     * @param amount the transaction amount
     * @return the calculated points
     */
    int calculatePoints(Double amount);
}
