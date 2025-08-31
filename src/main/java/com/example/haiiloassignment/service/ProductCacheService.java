package com.example.haiiloassignment.service;

import com.example.haiiloassignment.model.Product;
import com.example.haiiloassignment.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ProductCacheService {
    
    private static final Logger logger = LoggerFactory.getLogger(ProductCacheService.class);
    private static final String PRODUCT_CACHE_KEY = "products:all";
    private static final String PRODUCT_KEY_PREFIX = "product:";
    private static final long CACHE_TTL_HOURS = 24; // Cache for 24 hours
    
    private final RedisTemplate<String, Object> redisTemplate;
    private final ProductRepository productRepository;
    
    /**
     * Initialize the product cache on application startup
     */
    public void initializeCache() {
        logger.info("Initializing product cache...");
        reloadCache();
        logger.info("Product cache initialized successfully");
    }
    
    /**
     * Reload the entire product cache from database
     */
    public void reloadCache() {
        try {
            List<Product> products = productRepository.findAll();
            
            // Clear existing cache
            redisTemplate.delete(PRODUCT_CACHE_KEY);
            
            // Cache all products as a list
            if (!products.isEmpty()) {
                redisTemplate.opsForList().rightPushAll(PRODUCT_CACHE_KEY, products.toArray());
                redisTemplate.expire(PRODUCT_CACHE_KEY, CACHE_TTL_HOURS, TimeUnit.HOURS);
                
                // Cache individual products for quick lookup
                for (Product product : products) {
                    String individualKey = PRODUCT_KEY_PREFIX + product.getName();
                    redisTemplate.opsForValue().set(individualKey, product, CACHE_TTL_HOURS, TimeUnit.HOURS);
                }
            }
            
            logger.info("Product cache reloaded with {} products", products.size());
        } catch (Exception e) {
            logger.error("Error reloading product cache", e);
            throw new RuntimeException("Failed to reload product cache", e);
        }
    }
    
    /**
     * Get all products from cache
     */
    public List<Product> getAllProducts() {
        try {
            List<Object> cachedProducts = redisTemplate.opsForList().range(PRODUCT_CACHE_KEY, 0, -1);
            if (!CollectionUtils.isEmpty(cachedProducts)) {
                return cachedProducts.stream()
                    .map(Product.class::cast)
                    .toList();
            }
        } catch (Exception e) {
            logger.warn("Error reading from product cache, falling back to database", e);
        }
        
        // Fallback to database if cache fails
        return productRepository.findAll();
    }
    
    /**
     * Get a product by name from cache
     */
    public Optional<Product> getProductByName(final String productName) {
        try {
            String key = PRODUCT_KEY_PREFIX + productName;
            Object cachedProduct = redisTemplate.opsForValue().get(key);
            if (cachedProduct != null) {
                return Optional.of((Product) cachedProduct);
            }
        } catch (Exception e) {
            logger.warn("Error reading product '{}' from cache, falling back to database", productName, e);
        }
        
        // Fallback to database if cache fails
        return productRepository.findByName(productName);
    }
    
    /**
     * Check if a product exists by name using cache
     */
    public boolean productExists(String productName) {
        return getProductByName(productName).isPresent();
    }
    
    /**
     * Add a new product to cache
     */
    public void addProductToCache(Product product) {
        try {
            // Add to individual product cache
            String individualKey = PRODUCT_KEY_PREFIX + product.getName();
            redisTemplate.opsForValue().set(individualKey, product, CACHE_TTL_HOURS, TimeUnit.HOURS);
            
            // Reload the entire cache to maintain consistency
            reloadCache();
            
            logger.info("Product '{}' added to cache", product.getName());
        } catch (Exception e) {
            logger.error("Error adding product '{}' to cache", product.getName(), e);
            throw new RuntimeException("Failed to add product to cache", e);
        }
    }
    
    /**
     * Update a product in cache
     */
    public void updateProductInCache(Product product) {
        try {
            // Update individual product cache
            String individualKey = PRODUCT_KEY_PREFIX + product.getName();
            redisTemplate.opsForValue().set(individualKey, product, CACHE_TTL_HOURS, TimeUnit.HOURS);
            
            // Reload the entire cache to maintain consistency
            reloadCache();
            
            logger.info("Product '{}' updated in cache", product.getName());
        } catch (Exception e) {
            logger.error("Error updating product '{}' in cache", product.getName(), e);
            throw new RuntimeException("Failed to update product in cache", e);
        }
    }

    /**
     * Clear the entire product cache
     */
    public void clearCache() {
        try {
            // Get all keys with product prefix
            Set<String> keys = redisTemplate.keys(PRODUCT_KEY_PREFIX + "*");
            if (CollectionUtils.isEmpty(keys)) {
                redisTemplate.delete(keys);
            }
            
            // Clear the main products list
            redisTemplate.delete(PRODUCT_CACHE_KEY);
            
            logger.info("Product cache cleared successfully");
        } catch (Exception e) {
            logger.error("Error clearing product cache", e);
            throw new RuntimeException("Failed to clear product cache", e);
        }
    }
}
