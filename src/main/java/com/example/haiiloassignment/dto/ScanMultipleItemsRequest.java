package com.example.haiiloassignment.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScanMultipleItemsRequest {
    
    @NotBlank(message = "Item name is required")
    private String itemName;
    
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity; // Optional field, will default to 1 if not provided
}
