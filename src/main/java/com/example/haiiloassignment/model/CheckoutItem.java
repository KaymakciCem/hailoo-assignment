package com.example.haiiloassignment.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class CheckoutItem {
    
    private Long itemId;
    private String itemName;
    private int quantity;
    private BigDecimal individualPrice;
    private BigDecimal totalPrice;
    private BigDecimal savings;
    private String offer;
}
