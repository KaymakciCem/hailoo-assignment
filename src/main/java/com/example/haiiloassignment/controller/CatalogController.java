package com.example.haiiloassignment.controller;

import com.example.haiiloassignment.dto.*;
import com.example.haiiloassignment.service.CheckoutService;
import com.example.haiiloassignment.service.ProductCacheService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import com.example.haiiloassignment.model.Product;

@RestController
@RequestMapping("/api/v1/catalog")
@Validated
@RequiredArgsConstructor
public class CatalogController implements CatalogApi {
    
    private final CheckoutService checkoutService;
    private final ProductCacheService productCacheService;

    @Override
    @PostMapping("/products")
    public ResponseEntity<String> addNewProduct(@Valid @RequestBody AddNewItemRequest request) {
        checkoutService.addNewItem(request.getName(), request.getPrice(), request.getOffer(), request.getQuantity());
        return ResponseEntity.ok("Product '" + request.getName() + "' added successfully");
    }

    @Override
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productCacheService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    @Override
    @PutMapping("/products/{productName}/price")
    public ResponseEntity<String> updateProductPrice(@PathVariable String productName,
                                                     @Valid @RequestBody UpdateItemPriceRequest request) {
        checkoutService.updateItemPrice(productName, request.getPrice());
        return ResponseEntity.ok("Price updated for '" + productName + "' to " + request.getPrice());
    }

    @Override
    @PutMapping("/products/{productName}/offer")
    public ResponseEntity<String> updateProductOffer(@PathVariable String productName,
                                                   @Valid @RequestBody UpdateItemOfferRequest request) {
        checkoutService.updateItemOffer(productName, request.getOffer());
        return ResponseEntity.ok("Offer updated for '" + productName + "' to '" + request.getOffer() + "'");
    }

    @Override
    @PutMapping("/products/{productName}/quantity")
    public ResponseEntity<String> updateProductQuantity(@PathVariable String productName,
                                                      @Valid @RequestBody UpdateItemQuantityRequest request) {
        checkoutService.updateItemQuantity(productName, request.getQuantity());
        return ResponseEntity.ok("Quantity updated for '" + productName + "' to " + request.getQuantity());
    }

    @Override
    @PostMapping("/cache/reload")
    public ResponseEntity<String> reloadCache() {
        productCacheService.reloadCache();
        return ResponseEntity.ok("Product cache reloaded successfully");
    }

    @Override
    @DeleteMapping("/cache/clear")
    public ResponseEntity<String> clearCache() {
        productCacheService.clearCache();
        return ResponseEntity.ok("Product cache cleared successfully");
    }
}
