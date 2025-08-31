package com.example.haiiloassignment.mapper;

import com.example.haiiloassignment.dto.PaymentResponse;
import com.example.haiiloassignment.dto.RevenueStatsResponse;
import com.example.haiiloassignment.model.Purchase;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.math.BigDecimal;
import java.util.List;

@Mapper(componentModel = "spring")
public interface PurchaseMapper {

    @Mapping(target = "success", constant = "true")
    @Mapping(target = "message", constant = "Payment processed successfully")
    PaymentResponse purchaseToPaymentResponse(Purchase purchase, BigDecimal total, BigDecimal savings);
}
