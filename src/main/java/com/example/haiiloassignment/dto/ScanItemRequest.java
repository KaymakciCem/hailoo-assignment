package com.example.haiiloassignment.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScanItemRequest {
    
    @NotBlank(message = "Item name is required")
    private String itemName;
}
