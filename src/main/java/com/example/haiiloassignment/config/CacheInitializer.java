package com.example.haiiloassignment.config;

import com.example.haiiloassignment.service.ProductCacheService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class CacheInitializer {
    
    private static final Logger logger = LoggerFactory.getLogger(CacheInitializer.class);
    
    private final ProductCacheService productCacheService;
    
    @Autowired
    public CacheInitializer(ProductCacheService productCacheService) {
        this.productCacheService = productCacheService;
    }
    
    /**
     * Initialize product cache when application is ready
     */
    @EventListener(ApplicationReadyEvent.class)
    public void initializeCache() {
        try {
            logger.info("Application ready, initializing product cache...");
            productCacheService.initializeCache();
                
        } catch (Exception e) {
            logger.error("Failed to initialize product cache", e);
            // Don't throw exception to prevent application startup failure
            // Cache will fall back to database queries
        }
    }
}
