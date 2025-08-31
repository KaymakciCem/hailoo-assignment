package com.example.haiiloassignment.mapper;

import com.example.haiiloassignment.model.CheckoutItem;
import com.example.haiiloassignment.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CheckoutItemMapper {

    @Mapping(target = "itemId", source = "product.id")
    @Mapping(target = "itemName", source = "product.name")
    @Mapping(target = "individualPrice", source = "product.price")
    @Mapping(target = "offer", source = "product.offer")
    @Mapping(target = "totalPrice", ignore = true)
    @Mapping(target = "savings", ignore = true)
    CheckoutItem productToCheckoutItem(Product product, int quantity);
}
