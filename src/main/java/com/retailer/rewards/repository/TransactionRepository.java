package com.retailer.rewards.repository;

import com.retailer.rewards.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    /**
     * Retrieves transactions for a specific customer.
     *
     * @param customerId the ID of the customer
     * @return a list of transactions for the given customer
     */
    List<Transaction> findByCustomerId(Long customerId);
}
