package com.example.haiiloassignment.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "purchases")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Purchase {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private LocalDateTime timestamp;
    
    @Column(nullable = false)
    private BigDecimal totalAmount;
    
    @Column(nullable = false)
    private BigDecimal totalSavings;
    
    @Column(nullable = false)
    private Integer totalItems;
    
    @ElementCollection
    @CollectionTable(name = "purchase_items", joinColumns = @JoinColumn(name = "purchase_id"))
    @Column(name = "item_name")
    private List<String> items;
    
    @Column(columnDefinition = "TEXT")
    private String itemBreakdown; // JSON string of item details
    
    public Purchase(BigDecimal totalAmount,
                    BigDecimal totalSavings,
                    Integer totalItems,
                    List<String> items,
                    String itemBreakdown) {
        this.timestamp = LocalDateTime.now();
        this.totalAmount = totalAmount;
        this.totalSavings = totalSavings;
        this.totalItems = totalItems;
        this.items = items;
        this.itemBreakdown = itemBreakdown;
    }
}
