package com.retailer.rewards.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RewardReport {
    private Long customerId;
    private Map<String, Integer> monthlyPoints;
    private Integer totalPoints;
}
