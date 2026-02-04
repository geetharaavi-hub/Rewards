package com.retailer.rewards.service;

import com.retailer.rewards.model.RewardReport;
import com.retailer.rewards.model.Transaction;
import com.retailer.rewards.repository.TransactionRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Implementation of the RewardService interface.
 * Contains business logic for calculating reward points based on transactions.
 */
@Service
@Slf4j
public class RewardServiceImpl implements RewardService {

    @Autowired
    private TransactionRepository transactionRepository;

    /**
     * Generates a reward report for a specific customer.
     *
     * @param customerId the ID of the customer
     * @return the RewardReport containing monthly and total points
     */
    @Override
    public RewardReport getRewardReportByCustomerId(Long customerId) {
        log.info("Generating reward report for customer ID: {}", customerId);
        List<Transaction> transactions = transactionRepository.findByCustomerId(customerId);
        return calculateRewardReport(customerId, transactions);
    }

    /**
     * Generates reward reports for all customers.
     *
     * @return a list of RewardReports for all customers
     */
    @Override
    public List<RewardReport> getAllRewardReports() {
        log.info("Generating reward reports for all customers");
        List<Transaction> allTransactions = transactionRepository.findAll();
        Map<Long, List<Transaction>> transactionsByCustomer = allTransactions.stream()
                .collect(Collectors.groupingBy(Transaction::getCustomerId));

        return transactionsByCustomer.entrySet().stream()
                .map(entry -> calculateRewardReport(entry.getKey(), entry.getValue()))
                .collect(Collectors.toList());
    }

    /**
     * Calculates the reward report for a customer based on their transactions.
     * Only considers transactions from the last 3 months.
     *
     * @param customerId   the ID of the customer
     * @param transactions the list of transactions
     * @return the calculated RewardReport
     */
    private RewardReport calculateRewardReport(Long customerId, List<Transaction> transactions) {
        Map<String, Integer> monthlyPoints = new HashMap<>();
        int totalPoints = 0; // Effectively final for lambda if needed, but here used in loop

        // Filter for last 3 months
        LocalDate threeMonthsAgo = LocalDate.now().minusMonths(3);

        for (Transaction transaction : transactions) {
            if (transaction.getDate().isAfter(threeMonthsAgo)) {
                int points = calculatePoints(transaction.getAmount());
                String month = transaction.getDate().getMonth().toString();
                
                monthlyPoints.put(month, monthlyPoints.getOrDefault(month, 0) + points);
                totalPoints += points;
            }
        }

        return new RewardReport(customerId, monthlyPoints, totalPoints);
    }

    /**
     * Calculates reward points based on the transaction amount.
     * Rules:
     * - 2 points for every dollar spent over $100
     * - 1 point for every dollar spent between $50 and $100
     *
     * @param amount the transaction amount
     * @return the calculated points
     */
    @Override
    public int calculatePoints(Double amount) {
        if (amount == null || amount <= 50) {
            return 0;
        }

        int points = 0;
        
        // 2 points for every dollar spent over $100
        if (amount > 100) {
            points += (int) ((amount - 100) * 2);
            points += 50; // The points for the 50-100 range are always 50 if amount > 100
        } else {
            // Amount is between 50 and 100
            points += (int) ((amount - 50) * 1);
        }

        return points;
    }
}
