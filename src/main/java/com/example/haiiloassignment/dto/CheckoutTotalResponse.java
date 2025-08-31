package com.example.haiiloassignment.dto;

import com.example.haiiloassignment.model.CheckoutItem;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

public record CheckoutTotalResponse(BigDecimal total, BigDecimal savings, List<CheckoutItem> items, List<String> scannedItems) {}
