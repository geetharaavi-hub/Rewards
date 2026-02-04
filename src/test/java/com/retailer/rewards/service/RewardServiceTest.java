package com.retailer.rewards.service;

import com.retailer.rewards.model.RewardReport;
import com.retailer.rewards.model.Transaction;
import com.retailer.rewards.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class RewardServiceTest {

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private RewardServiceImpl rewardService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void calculatePoints_AmountUnder50_ReturnsZero() {
        assertEquals(0, rewardService.calculatePoints(49.0));
        assertEquals(0, rewardService.calculatePoints(50.0));
    }

    @Test
    void calculatePoints_AmountBetween50And100_ReturnsOnePointPerDollarOver50() {
        assertEquals(1, rewardService.calculatePoints(51.0));
        assertEquals(50, rewardService.calculatePoints(100.0));
    }

    @Test
    void getRewardReportByCustomerId_CalculatesCorrectly() {
        Long customerId = 1L;
        Transaction t1 = new Transaction(1L, customerId, 120.0, LocalDate.now()); // 90 points
        Transaction t2 = new Transaction(2L, customerId, 51.0, LocalDate.now());  // 1 point
        
        when(transactionRepository.findByCustomerId(customerId)).thenReturn(Arrays.asList(t1, t2));

        RewardReport report = rewardService.getRewardReportByCustomerId(customerId);

        assertEquals(91, report.getTotalPoints());
    }

    @Test
    void getRewardReportByCustomerId_FiltersOldTransactions() {
        Long customerId = 1L;
        Transaction t1 = new Transaction(1L, customerId, 120.0, LocalDate.now()); // 90 points
        Transaction t2 = new Transaction(2L, customerId, 120.0, LocalDate.now().minusMonths(4)); // Should be ignored
        
        when(transactionRepository.findByCustomerId(customerId)).thenReturn(Arrays.asList(t1, t2));

        RewardReport report = rewardService.getRewardReportByCustomerId(customerId);

        assertEquals(90, report.getTotalPoints());
    }

    @Test
    void calculatePoints_NullAmount_ReturnsZero() {
        assertEquals(0, rewardService.calculatePoints(null));
    }

    @Test
    void getRewardReportByCustomerId_NoTransactions_ReturnsEmptyReport() {
        Long customerId = 1L;
        when(transactionRepository.findByCustomerId(customerId)).thenReturn(Collections.emptyList());

        RewardReport report = rewardService.getRewardReportByCustomerId(customerId);

        assertEquals(0, report.getTotalPoints());
        assertEquals(0, report.getMonthlyPoints().size());
    }

    @Test
    void getRewardReportByCustomerId_GroupsPointsByMonth() {
        Long customerId = 1L;
        // Current month
        Transaction t1 = new Transaction(1L, customerId, 120.0, LocalDate.now()); // 90 points
        // Previous month
        Transaction t2 = new Transaction(2L, customerId, 120.0, LocalDate.now().minusMonths(1)); // 90 points
        
        when(transactionRepository.findByCustomerId(customerId)).thenReturn(Arrays.asList(t1, t2));

        RewardReport report = rewardService.getRewardReportByCustomerId(customerId);

        assertEquals(180, report.getTotalPoints());
        assertEquals(2, report.getMonthlyPoints().size());
        
        String currentMonth = LocalDate.now().getMonth().toString();
        String previousMonth = LocalDate.now().minusMonths(1).getMonth().toString();
        
        assertEquals(90, report.getMonthlyPoints().get(currentMonth));
        assertEquals(90, report.getMonthlyPoints().get(previousMonth));
    }

    @Test
    void getAllRewardReports_ReturnsReportsForAllCustomers() {
        Transaction t1 = new Transaction(1L, 1L, 120.0, LocalDate.now());
        Transaction t2 = new Transaction(2L, 2L, 120.0, LocalDate.now());
        
        when(transactionRepository.findAll()).thenReturn(Arrays.asList(t1, t2));

        List<RewardReport> reports = rewardService.getAllRewardReports();

        assertEquals(2, reports.size());
    }
}
