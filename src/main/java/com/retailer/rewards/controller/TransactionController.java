package com.retailer.rewards.controller;

import com.retailer.rewards.model.Transaction;
import com.retailer.rewards.repository.TransactionRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/transactions")
@Tag(name = "Transactions", description = "Endpoints for retrieving transactions")
@Slf4j
public class TransactionController {

    @Autowired
    private TransactionRepository transactionRepository;

    /**
     * Retrieves all recorded transactions.
     *
     * @return a ResponseEntity containing a list of all Transactions
     */
    @Operation(summary = "Get all transactions", description = "Retrieves all recorded transactions from the repository.")
    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        log.info("REST request to get all transactions");
        return ResponseEntity.ok(transactionRepository.findAll());
    }

    /**
     * Retrieves a transaction by its ID.
     *
     * @param id the ID of the transaction
     * @return the Transaction
     * @throws com.retailer.rewards.exception.ResourceNotFoundException if the transaction is not found
     */
    @Operation(summary = "Get transaction by ID", description = "Retrieves a specific transaction by its ID.")
    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(@org.springframework.web.bind.annotation.PathVariable Long id) {
        log.info("REST request to get transaction by ID: {}", id);
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new com.retailer.rewards.exception.ResourceNotFoundException("Transaction not found with id: " + id));
        return ResponseEntity.ok(transaction);
    }
}
