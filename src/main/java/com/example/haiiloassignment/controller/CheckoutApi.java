package com.example.haiiloassignment.controller;

import com.example.haiiloassignment.dto.*;
import com.example.haiiloassignment.model.CheckoutItem;
import com.example.haiiloassignment.model.Purchase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

public interface CheckoutApi {

    // Cart Operations
    @Operation(summary = "Add items to the cart")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Items added successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request")
    })
    @PostMapping("/cart/add-items")
    ResponseEntity<String> addItemToCart(@Valid @RequestBody ScanMultipleItemsRequest request);

    @Operation(summary = "Get all items in the cart")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cart items retrieved successfully")
    })
    @GetMapping("/cart/items")
    ResponseEntity<List<CheckoutItem>> getCartItems();

    @Operation(summary = "Get the total cost of items in the cart")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cart total retrieved successfully")
    })
    @GetMapping("/cart/total")
    ResponseEntity<CheckoutTotalResponse> getCartTotal();

    @Operation(summary = "Get the total cost of items in the cart")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cart total retrieved successfully")
    })
    @GetMapping("/cart/scanned")
    ResponseEntity<List<String>> getScannedItems();

    @Operation(summary = "Clear all items in the cart")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cart cleared successfully")
    })
    @DeleteMapping("/cart/clear")
    ResponseEntity<String> clearCart();

    // Checkout Operations
    @Operation(summary = "Process the checkout")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Checkout processed successfully")
    })
    @PostMapping("/checkout")
    ResponseEntity<PaymentResponse> processCheckout();

    // Purchase History
    @Operation(summary = "Get all purchase history")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Purchase history retrieved successfully")
    })
    @GetMapping("/purchases")
    ResponseEntity<Page<Purchase>> getAllPurchases(@PageableDefault(size = 20) Pageable pageable);

    @Operation(summary = "Get purchase details by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Purchase details retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Purchase not found")
    })
    @GetMapping("/purchases/{id}")
    ResponseEntity<Purchase> getPurchaseById(@PathVariable Long id);

    @Operation(summary = "Get total revenue")
    @GetMapping("/purchases/{id}")
    ResponseEntity<BigDecimal> getTotalRevenue();

    @Operation(summary = "Get total savings")
    @GetMapping("/purchases/totalSavings")
    ResponseEntity<BigDecimal> getTotalSavings();

}
