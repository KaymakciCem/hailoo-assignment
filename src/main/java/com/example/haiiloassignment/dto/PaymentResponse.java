package com.example.haiiloassignment.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {
    
    private boolean success;
    private Long purchaseId;
    private BigDecimal total;
    private BigDecimal savings;
    private LocalDateTime timestamp;
    private String message;
}
