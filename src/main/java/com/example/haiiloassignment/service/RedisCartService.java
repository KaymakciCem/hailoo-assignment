package com.example.haiiloassignment.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class RedisCartService {
    
    private static final String CART_KEY_PREFIX = "cart:";
    private static final String SESSION_ID = "default"; // In a real app, this would be user-specific
    
    private final RedisTemplate<String, Object> redisTemplate;
    
    public void addItem(String itemName, int quantity) {
        String key = getCartKey();
        for (int i = 0; i < quantity; i++) {
            redisTemplate.opsForList().rightPush(key, itemName);
        }
        // Set expiration for 24 hours
        redisTemplate.expire(key, 24, TimeUnit.HOURS);
    }
    
    public List<Object> getAllItems() {
        String key = getCartKey();
        return redisTemplate.opsForList().range(key, 0, -1);
    }
    
    public void clearCart() {
        String key = getCartKey();
        redisTemplate.delete(key);
    }
    
    private String getCartKey() {
        return CART_KEY_PREFIX + SESSION_ID;
    }
    
    // Method to get items as strings (for compatibility with existing code)
    public List<String> getScannedItems() {
        List<Object> items = getAllItems();
        return items.stream()
            .map(Object::toString)
            .toList();
    }
}
