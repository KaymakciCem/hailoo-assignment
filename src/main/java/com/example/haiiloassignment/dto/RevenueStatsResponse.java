package com.example.haiiloassignment.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RevenueStatsResponse {
    
    private BigDecimal totalRevenue;
    private BigDecimal totalSavings;
    private int totalPurchases;
}
