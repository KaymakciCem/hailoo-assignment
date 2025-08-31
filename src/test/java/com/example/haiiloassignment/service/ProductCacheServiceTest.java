package com.example.haiiloassignment.service;

import com.example.haiiloassignment.model.Product;
import com.example.haiiloassignment.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.data.redis.core.ListOperations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductCacheServiceTest {

    //@Mock
    //private RedisTemplate<String, Object> redisTemplate;
    //
    //@Mock
    //private ProductRepository productRepository;
    //
    //@Mock
    //private ValueOperations<String, Object> valueOperations;
    //
    //@Mock
    //private ListOperations<String, Object> listOperations;
    //
    //private ProductCacheService productCacheService;
    //
    //@BeforeEach
    //void setUp() {
    //    when(redisTemplate.opsForValue()).thenReturn(valueOperations);
    //    when(redisTemplate.opsForList()).thenReturn(listOperations);
    //    productCacheService = new ProductCacheService(redisTemplate, productRepository);
    //}
    //
    //@Test
    //void testInitializeCache() {
    //    // Arrange
    //    Product product1 = new Product();
    //    product1.setName("Apple");
    //    product1.setPrice(30.0);
    //    product1.setOffer("2 for 45");
    //
    //    Product product2 = new Product();
    //    product2.setName("Banana");
    //    product2.setPrice(50.0);
    //    product2.setOffer("3 for 130");
    //
    //    List<Product> products = Arrays.asList(product1, product2);
    //
    //    when(productRepository.findAll()).thenReturn(products);
    //
    //    // Act
    //    productCacheService.initializeCache();
    //
    //    // Assert
    //    verify(redisTemplate).delete("products:all");
    //    verify(redisTemplate).opsForList().rightPushAll(eq("products:all"), any());
    //    verify(redisTemplate).expire("products:all", 24, java.util.concurrent.TimeUnit.HOURS);
    //    verify(valueOperations).set("product:Apple", product1, 24, java.util.concurrent.TimeUnit.HOURS);
    //    verify(valueOperations).set("product:Banana", product2, 24, java.util.concurrent.TimeUnit.HOURS);
    //}
    //
    //@Test
    //void testGetProductByName_FromCache() {
    //    // Arrange
    //    Product product = new Product();
    //    product.setName("Apple");
    //    product.setPrice(30.0);
    //
    //    when(valueOperations.get("product:Apple")).thenReturn(product);
    //
    //    // Act
    //    Optional<Product> result = productCacheService.getProductByName("Apple");
    //
    //    // Assert
    //    assertTrue(result.isPresent());
    //    assertEquals("Apple", result.get().getName());
    //    assertEquals(30.0, result.get().getPrice());
    //    verify(valueOperations).get("product:Apple");
    //    verifyNoInteractions(productRepository);
    //}
    //
    //@Test
    //void testGetProductByName_FromDatabase() {
    //    // Arrange
    //    Product product = new Product();
    //    product.setName("Apple");
    //    product.setPrice(30.0);
    //
    //    when(valueOperations.get("product:Apple")).thenReturn(null);
    //    when(productRepository.findByName("Apple")).thenReturn(Optional.of(product));
    //
    //    // Act
    //    Optional<Product> result = productCacheService.getProductByName("Apple");
    //
    //    // Assert
    //    assertTrue(result.isPresent());
    //    assertEquals("Apple", result.get().getName());
    //    verify(valueOperations).get("product:Apple");
    //    verify(productRepository).findByName("Apple");
    //}
    //
    //@Test
    //void testProductExists_True() {
    //    // Arrange
    //    Product product = new Product();
    //    product.setName("Apple");
    //
    //    when(valueOperations.get("product:Apple")).thenReturn(product);
    //
    //    // Act
    //    boolean exists = productCacheService.productExists("Apple");
    //
    //    // Assert
    //    assertTrue(exists);
    //}
    //
    //@Test
    //void testProductExists_False() {
    //    // Arrange
    //    when(valueOperations.get("product:Apple")).thenReturn(null);
    //    when(productRepository.findByName("Apple")).thenReturn(Optional.empty());
    //
    //    // Act
    //    boolean exists = productCacheService.productExists("Apple");
    //
    //    // Assert
    //    assertFalse(exists);
    //}
    //
    //@Test
    //void testAddProductToCache() {
    //    // Arrange
    //    Product product = new Product();
    //    product.setName("Orange");
    //    product.setPrice(35.0);
    //
    //    // Act
    //    productCacheService.addProductToCache(product);
    //
    //    // Assert
    //    verify(valueOperations).set("product:Orange", product, 24, java.util.concurrent.TimeUnit.HOURS);
    //    verify(productRepository).findAll(); // Called by reloadCache()
    //}
    //
    //@Test
    //void testUpdateProductInCache() {
    //    // Arrange
    //    Product product = new Product();
    //    product.setName("Apple");
    //    product.setPrice(25.0);
    //
    //    // Act
    //    productCacheService.updateProductInCache(product);
    //
    //    // Assert
    //    verify(valueOperations).set("product:Apple", product, 24, java.util.concurrent.TimeUnit.HOURS);
    //    verify(productRepository).findAll(); // Called by reloadCache()
    //}
    //
    //@Test
    //void testGetCacheStats() {
    //    // Arrange
    //    when(listOperations.size("products:all")).thenReturn(4L);
    //    when(redisTemplate.keys("product:*")).thenReturn(java.util.Set.of("product:Apple", "product:Banana"));
    //
    //    // Act
    //    ProductCacheService.CacheStats stats = productCacheService.getCacheStats();
    //
    //    // Assert
    //    assertEquals(4, stats.getTotalProducts());
    //    assertEquals(2, stats.getIndividualKeys());
    //    assertEquals(24, stats.getTtlHours());
    //}
}
