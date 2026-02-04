package com.retailer.rewards.repository;

import com.retailer.rewards.model.Transaction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class TransactionRepositoryTest {

    @Autowired
    private TransactionRepository transactionRepository;

    @Test
    void saveTransaction_ShouldPersistData() {
        Transaction transaction = new Transaction(null, 1L, 120.0, LocalDate.now());
        Transaction savedTransaction = transactionRepository.save(transaction);

        assertNotNull(savedTransaction.getId());
        assertEquals(1L, savedTransaction.getCustomerId());
        assertEquals(120.0, savedTransaction.getAmount());
    }

    @Test
    void findByCustomerId_ShouldReturnTransactionsForCustomer() {
        Transaction t1 = new Transaction(null, 1L, 100.0, LocalDate.now());
        Transaction t2 = new Transaction(null, 1L, 50.0, LocalDate.now().minusDays(1));
        Transaction t3 = new Transaction(null, 2L, 200.0, LocalDate.now());

        transactionRepository.save(t1);
        transactionRepository.save(t2);
        transactionRepository.save(t3);

        List<Transaction> customer1Transactions = transactionRepository.findByCustomerId(1L);

        assertEquals(2, customer1Transactions.size());
        assertTrue(customer1Transactions.stream().anyMatch(t -> t.getAmount() == 100.0));
        assertTrue(customer1Transactions.stream().anyMatch(t -> t.getAmount() == 50.0));
    }

    @Test
    void findByCustomerId_ShouldReturnEmptyList_WhenNoTransactionsFound() {
        List<Transaction> transactions = transactionRepository.findByCustomerId(999L);
        assertTrue(transactions.isEmpty());
    }
}
