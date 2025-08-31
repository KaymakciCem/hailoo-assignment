package com.example.haiiloassignment.controller;

import com.example.haiiloassignment.dto.*;
import com.example.haiiloassignment.model.CheckoutItem;
import com.example.haiiloassignment.model.Purchase;
import com.example.haiiloassignment.service.CheckoutService;
import com.example.haiiloassignment.service.PurchaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/checkout")
@Validated
@RequiredArgsConstructor
public class CheckoutController implements CheckoutApi {
    
    private final CheckoutService checkoutService;
    private final PurchaseService purchaseService;
    
    // Cart Operations
    @Override
    @PostMapping("/cart/add-items")
    public ResponseEntity<String> addItemToCart(@Valid @RequestBody ScanMultipleItemsRequest request) {
        String result = checkoutService.addItemToCart(request.getItemName(), request.getQuantity());
        return ResponseEntity.ok(result);
    }

    @Override
    @GetMapping("/cart/items")
    public ResponseEntity<List<CheckoutItem>> getCartItems() {
        return ResponseEntity.ok(checkoutService.getCheckoutItems());
    }

    @Override
    @GetMapping("/cart/total")
    public ResponseEntity<CheckoutTotalResponse> getCartTotal() {
        CheckoutTotalResponse response = checkoutService.getCartTotalResponse();
        return ResponseEntity.ok(response);
    }

    @Override
    @GetMapping("/cart/scanned")
    public ResponseEntity<List<String>> getScannedItems() {
        return ResponseEntity.ok(checkoutService.getScannedItems());
    }

    @Override
    @DeleteMapping("/cart/clear")
    public ResponseEntity<String> clearCart() {
        checkoutService.clearCart();
        return ResponseEntity.ok("Cart cleared successfully");
    }
    
    // Checkout Operations
    @Override
    @PostMapping("/checkout")
    public ResponseEntity<PaymentResponse> processCheckout() {
        PaymentResponse response = checkoutService.processCheckout();
        return ResponseEntity.ok(response);
    }
    
    // Purchase History
    @Override
    @GetMapping("/purchases")
    public ResponseEntity<Page<Purchase>> getAllPurchases(@PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(purchaseService.getAllPurchases(pageable));
    }

    @Override
    @GetMapping("/purchases/{id}")
    public ResponseEntity<Purchase> getPurchaseById(@PathVariable Long id) {
        Purchase purchase = purchaseService.getPurchaseById(id);
        return ResponseEntity.ok(purchase);
    }

    @Override
    @GetMapping("/purchases/totalRevenue")
    public ResponseEntity<BigDecimal> getTotalRevenue() {
        return ResponseEntity.ok(purchaseService.getTotalRevenue());
    }

    @Override
    @GetMapping("/purchases/totalSavings")
    public ResponseEntity<BigDecimal> getTotalSavings() {
        return ResponseEntity.ok(purchaseService.getTotalSavings());
    }

}
