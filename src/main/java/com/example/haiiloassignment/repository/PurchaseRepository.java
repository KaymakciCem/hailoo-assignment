package com.example.haiiloassignment.repository;

import com.example.haiiloassignment.model.Purchase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PurchaseRepository extends JpaRepository<Purchase, Long> {
    
    Page<Purchase> findAllByOrderByTimestampDesc(Pageable pageable);
}
