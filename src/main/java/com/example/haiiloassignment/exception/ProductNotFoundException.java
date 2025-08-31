package com.example.haiiloassignment.exception;

public class ProductNotFoundException extends RuntimeException {
    
    public ProductNotFoundException(String message) {
        super(message);
    }
    
    public ProductNotFoundException(String productName, String operation) {
        super(String.format("Product '%s' not found for operation: %s", productName, operation));
    }
}
