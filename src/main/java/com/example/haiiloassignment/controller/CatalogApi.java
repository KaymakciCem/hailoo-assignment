package com.example.haiiloassignment.controller;

import com.example.haiiloassignment.dto.*;
import com.example.haiiloassignment.model.Product;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public interface CatalogApi {

    @Operation(summary = "Add a new product")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product added successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request")
    })
    @PostMapping("/products")
    ResponseEntity<String> addNewProduct(@Valid @RequestBody AddNewItemRequest request);

    @Operation(summary = "Get all products")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Products retrieved successfully")
    })
    @GetMapping("/products")
    ResponseEntity<List<Product>> getAllProducts();

    @Operation(summary = "Update product price")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product price updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request")
    })
    @PutMapping("/products/{productName}/price")
    ResponseEntity<String> updateProductPrice(@PathVariable String productName,
                                              @Valid @RequestBody UpdateItemPriceRequest request);

    @Operation(summary = "Update product offer")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product offer updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request")
    })
    @PutMapping("/products/{productName}/offer")
    ResponseEntity<String> updateProductOffer(@PathVariable String productName,
                                              @Valid @RequestBody UpdateItemOfferRequest request);

    @Operation(summary = "Update product quantity")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product quantity updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request")
    })
    @PutMapping("/products/{productName}/quantity")
    ResponseEntity<String> updateProductQuantity(@PathVariable String productName,
                                                 @Valid @RequestBody UpdateItemQuantityRequest request);

    @Operation(summary = "Reload product cache")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product cache reloaded successfully")
    })
    @PostMapping("/cache/reload")
    ResponseEntity<String> reloadCache();

    @Operation(summary = "Clear product cache")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product cache cleared successfully")
    })
    @DeleteMapping("/cache/clear")
    ResponseEntity<String> clearCache();
}
