package com.example.haiiloassignment.service;

import com.example.haiiloassignment.dto.CheckoutTotalResponse;
import com.example.haiiloassignment.dto.PaymentResponse;
import com.example.haiiloassignment.exception.ProductNotFoundException;
import com.example.haiiloassignment.mapper.CheckoutItemMapper;
import com.example.haiiloassignment.model.CheckoutItem;
import com.example.haiiloassignment.model.Product;
import com.example.haiiloassignment.model.Purchase;
import com.example.haiiloassignment.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class CheckoutService {
    
    private final ProductRepository productRepository;
    private final RedisCartService redisCartService;
    private final CheckoutItemMapper checkoutItemMapper;
    private final PurchaseService purchaseService;
    private final ProductCacheService productCacheService;
    
    public void addItem(String itemName, int quantity) {
        if (productCacheService.productExists(itemName)) {
            redisCartService.addItem(itemName, quantity);
        } else {
            throw new ProductNotFoundException(itemName, "scanning");
        }
    }
    
    public BigDecimal calculateTotal() {
        final Map<String, Integer> itemCounts = getItemCounts();
        BigDecimal total = BigDecimal.ZERO;
        
        for (Map.Entry<String, Integer> entry : itemCounts.entrySet()) {
            final String itemName = entry.getKey();
            final int quantity = entry.getValue();
            final Product product = productCacheService.getProductByName(itemName).orElseThrow(
                () -> new ProductNotFoundException(itemName, "calculating total")
            );

            final CheckoutItem checkoutItem = checkoutItemMapper.productToCheckoutItem(product, quantity);

            total = total.add(checkoutItem.getTotalPrice());
        }
        
        return total;
    }
    
    public List<CheckoutItem> getCheckoutItems() {
        Map<String, Integer> itemCounts = getItemCounts();
        List<CheckoutItem> checkoutItems = new ArrayList<>();
        
        for (Map.Entry<String, Integer> entry : itemCounts.entrySet()) {
            String itemName = entry.getKey();
            int quantity = entry.getValue();
            Product product = productCacheService.getProductByName(itemName).orElseThrow(
                () -> new ProductNotFoundException(itemName, "retrieving checkout items")
            );
            
            CheckoutItem checkoutItem = checkoutItemMapper.productToCheckoutItem(product, quantity);
            
            checkoutItems.add(checkoutItem);
        }
        
        return checkoutItems;
    }
    
    public BigDecimal getTotalSavings() {
        return getCheckoutItems().stream()
            .map(CheckoutItem::getSavings)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    private Map<String, Integer> getItemCounts() {
        return redisCartService.getScannedItems().stream()
            .collect(Collectors.groupingBy(
                item -> item,
                Collectors.collectingAndThen(Collectors.counting(), Long::intValue)
            ));
    }
    
    public void clearCart() {
        redisCartService.clearCart();
    }
    
    public List<String> getScannedItems() {
        return redisCartService.getScannedItems();
    }
    
    public void updateItemPrice(final String itemName, final BigDecimal newPrice) {
        Product product = productCacheService.getProductByName(itemName)
            .orElseThrow(() -> new ProductNotFoundException(itemName, "updating price"));
        product.setPrice(newPrice);
        productRepository.save(product);
        
        // Update cache after database change
        productCacheService.updateProductInCache(product);
    }
    
    public void updateItemOffer(final String itemName, final String newOffer) {
        Product product = productCacheService.getProductByName(itemName)
            .orElseThrow(() -> new ProductNotFoundException(itemName, "updating offer"));
        product.setOffer(newOffer);
        productRepository.save(product);
        
        // Update cache after database change
        productCacheService.updateProductInCache(product);
    }
    
    public void updateItemQuantity(final String itemName, final Integer newQuantity) {
        if (newQuantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        
        Product product = productCacheService.getProductByName(itemName)
            .orElseThrow(() -> new ProductNotFoundException(itemName, "updating quantity"));
        product.setQuantity(newQuantity);
        productRepository.save(product);
        
        // Update cache after database change
        productCacheService.updateProductInCache(product);
    }

    public void addNewItem(final String name, final BigDecimal price, final String offer, final Integer quantity) {
        final var newProduct = new Product();
        newProduct.setName(name);
        newProduct.setPrice(price);
        newProduct.setOffer(offer);
        newProduct.setQuantity(quantity);
        productRepository.save(newProduct);
        
        // Add to cache after database change
        // todo check how can I rollback this if db fails
        productCacheService.addProductToCache(newProduct);
    }
    
    // Cart Operations Business Logic
    public String addItemToCart(final String itemName, final Integer quantity) {

        Optional<Product> productByName = productCacheService.getProductByName(itemName);
        if (productByName.isPresent()) {

        }

        final int finalQuantity = quantity != null ? quantity : 1;
        addItem(itemName, finalQuantity);
        return finalQuantity + "x '" + itemName + "' added to cart";
    }
    
    public CheckoutTotalResponse getCartTotalResponse() {
        final BigDecimal total = calculateTotal();
        final BigDecimal savings = getTotalSavings();
        final List<CheckoutItem> items = getCheckoutItems();
        final List<String> scannedItems = getScannedItems();
        
        return new CheckoutTotalResponse(total, savings, items, scannedItems);
    }
    
    public void validateCartNotEmpty() {
        if (getCheckoutItems().isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }
    }
    
    public CheckoutData getCheckoutData() {
        BigDecimal total = calculateTotal();
        BigDecimal savings = getTotalSavings();
        List<CheckoutItem> items = getCheckoutItems();
        
        return new CheckoutData(total, savings, items);
    }
    
    public PaymentResponse processCheckout() {
        // Validate cart is not empty
        validateCartNotEmpty();
        
        // Get checkout data
        CheckoutData checkoutData = getCheckoutData();
        
        // Save purchase to database
        Purchase purchase = purchaseService.savePurchase(
            checkoutData.items(),
            checkoutData.total(),
            checkoutData.savings()
        );
        
        // Clear the cart after successful payment
        clearCart();
        
        // Create and return payment response
        return purchaseService.createPaymentResponse(
            purchase, 
            checkoutData.total(),
            checkoutData.savings()
        );
    }

    public record CheckoutData(BigDecimal total, BigDecimal savings, List<CheckoutItem> items) {}
}
