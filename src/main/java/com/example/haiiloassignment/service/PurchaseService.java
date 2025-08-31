package com.example.haiiloassignment.service;

import com.example.haiiloassignment.mapper.PurchaseMapper;
import com.example.haiiloassignment.model.CheckoutItem;
import com.example.haiiloassignment.model.Purchase;
import com.example.haiiloassignment.repository.PurchaseRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PurchaseService {
    
    private final PurchaseRepository purchaseRepository;
    
    private final ObjectMapper objectMapper;
    
    private final PurchaseMapper purchaseMapper;
    
    public Purchase savePurchase(final List<CheckoutItem> checkoutItems, final BigDecimal totalAmount, final BigDecimal totalSavings) {
        try {
            // Convert checkout items to JSON for storage
            String itemBreakdown = objectMapper.writeValueAsString(checkoutItems);
            
            // Get list of item names
            List<String> itemNames = checkoutItems.stream()
                .map(item -> item.getQuantity() + "x " + item.getItemName())
                .toList();
            
            // Calculate total items
            int totalItems = checkoutItems.stream()
                .mapToInt(CheckoutItem::getQuantity)
                .sum();
            
            // Create and save purchase
            Purchase purchase = new Purchase(
                totalAmount,
                totalSavings,
                totalItems,
                itemNames,
                itemBreakdown
            );
            
            return purchaseRepository.save(purchase);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializing purchase data", e);
        }
    }
    
    public Page<Purchase> getAllPurchases(final Pageable pageable) {
        return purchaseRepository.findAllByOrderByTimestampDesc(pageable);
    }
    
    public Purchase getPurchaseById(Long id) {
        return purchaseRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Purchase not found with id: " + id));
    }

    public BigDecimal getTotalRevenue() {
        return purchaseRepository.findAll().stream()
            .map(Purchase::getTotalAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    public BigDecimal getTotalSavings() {
        return purchaseRepository.findAll().stream()
            .map(Purchase::getTotalSavings)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    public com.example.haiiloassignment.dto.PaymentResponse createPaymentResponse(Purchase purchase, BigDecimal total, BigDecimal savings) {
        return purchaseMapper.purchaseToPaymentResponse(purchase, total, savings);
    }

}
