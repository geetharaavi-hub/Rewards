package com.retailer.rewards.config;

import com.retailer.rewards.model.Transaction;
import com.retailer.rewards.repository.TransactionRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.Arrays;

/**
 * Configuration class to load initial data into the database.
 */
@Configuration
@Slf4j
public class DataLoader {

    /**
     * Initializes the database with mock transaction data.
     *
     * @param repository the transaction repository
     * @return a CommandLineRunner that saves the data
     */
    @Bean
    CommandLineRunner initDatabase(TransactionRepository repository) {
        return args -> {
            log.debug("Preloading mock data...");
            repository.saveAll(Arrays.asList(
                // Customer 1
                new Transaction(null, 1L, 120.0, LocalDate.now().minusDays(10)), // 90 points
                new Transaction(null, 1L, 60.0, LocalDate.now().minusDays(5)),  // 10 points
                new Transaction(null, 1L, 50.0, LocalDate.now().minusMonths(1)), // 0 points
                new Transaction(null, 1L, 100.0, LocalDate.now().minusMonths(10).minusDays(5)), // 50 points
                
                // Customer 2
                new Transaction(null, 2L, 200.0, LocalDate.now().minusDays(2)), // 2*100 + 50 = 250 points
                new Transaction(null, 2L, 80.0, LocalDate.now().minusMonths(10)), // 30 points
                
                // Customer 3 - Boundary tests
                new Transaction(null, 3L, 100.0, LocalDate.now()), // 50 points
                new Transaction(null, 3L, 50.0, LocalDate.now()), // 0 points
                new Transaction(null, 3L, 51.0, LocalDate.now()) // 1 point
            ));
            log.info("Mock data loaded successfully.");
        };
    }
}
