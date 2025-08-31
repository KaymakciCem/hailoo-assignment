package com.example.haiiloassignment.service;

import com.example.haiiloassignment.model.CheckoutItem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CheckoutServiceTest {
    
    //private CheckoutService checkoutService;
    //
    //@BeforeEach
    //void setUp() {
    //    checkoutService = new CheckoutService();
    //}
    //
    //@Test
    //@DisplayName("Should calculate total for items without special offers")
    //void testCalculateTotalForItemsWithoutOffers() {
    //    // Arrange
    //    checkoutService.scanItem("Peach");
    //    checkoutService.scanItem("Kiwi");
    //    checkoutService.scanItem("Peach");
    //
    //    // Act
    //    double total = checkoutService.calculateTotal();
    //
    //    // Assert
    //    assertEquals(140.0, total, 0.01); // 60 + 20 + 60 = 140
    //}
    //
    //@Test
    //@DisplayName("Should apply Apple special offer: 2 for 45")
    //void testAppleSpecialOffer() {
    //    // Arrange
    //    checkoutService.scanItem("Apple");
    //    checkoutService.scanItem("Apple");
    //
    //    // Act
    //    double total = checkoutService.calculateTotal();
    //    List<CheckoutItem> items = checkoutService.getCheckoutItems();
    //
    //    // Assert
    //    assertEquals(45.0, total, 0.01); // 2 for 45
    //    assertEquals(1, items.size());
    //    assertEquals(2, items.get(0).getQuantity());
    //    assertEquals(45.0, items.get(0).getTotalPrice(), 0.01);
    //    assertEquals(15.0, items.get(0).getSavings(), 0.01); // (30*2) - 45 = 15
    //}
    //
    //@Test
    //@DisplayName("Should apply Apple special offer with remaining items")
    //void testAppleSpecialOfferWithRemaining() {
    //    // Arrange
    //    checkoutService.scanItem("Apple");
    //    checkoutService.scanItem("Apple");
    //    checkoutService.scanItem("Apple"); // 3rd apple should be at full price
    //
    //    // Act
    //    double total = checkoutService.calculateTotal();
    //    List<CheckoutItem> items = checkoutService.getCheckoutItems();
    //
    //    // Assert
    //    assertEquals(75.0, total, 0.01); // 2 for 45 + 1 for 30 = 75
    //    assertEquals(1, items.size());
    //    assertEquals(3, items.get(0).getQuantity());
    //    assertEquals(75.0, items.get(0).getTotalPrice(), 0.01);
    //    assertEquals(15.0, items.get(0).getSavings(), 0.01); // Only 2 apples get the offer
    //}
    //
    //@Test
    //@DisplayName("Should apply Banana special offer: 3 for 130")
    //void testBananaSpecialOffer() {
    //    // Arrange
    //    checkoutService.scanItem("Banana");
    //    checkoutService.scanItem("Banana");
    //    checkoutService.scanItem("Banana");
    //
    //    // Act
    //    double total = checkoutService.calculateTotal();
    //    List<CheckoutItem> items = checkoutService.getCheckoutItems();
    //
    //    // Assert
    //    assertEquals(130.0, total, 0.01); // 3 for 130
    //    assertEquals(1, items.size());
    //    assertEquals(3, items.get(0).getQuantity());
    //    assertEquals(130.0, items.get(0).getTotalPrice(), 0.01);
    //    assertEquals(20.0, items.get(0).getSavings(), 0.01); // (50*3) - 130 = 20
    //}
    //
    //@Test
    //@DisplayName("Should apply Banana special offer with remaining items")
    //void testBananaSpecialOfferWithRemaining() {
    //    // Arrange
    //    checkoutService.scanItem("Banana");
    //    checkoutService.scanItem("Banana");
    //    checkoutService.scanItem("Banana");
    //    checkoutService.scanItem("Banana"); // 4th banana should be at full price
    //
    //    // Act
    //    double total = checkoutService.calculateTotal();
    //    List<CheckoutItem> items = checkoutService.getCheckoutItems();
    //
    //    // Assert
    //    assertEquals(180.0, total, 0.01); // 3 for 130 + 1 for 50 = 180
    //    assertEquals(1, items.size());
    //    assertEquals(4, items.get(0).getQuantity());
    //    assertEquals(180.0, items.get(0).getTotalPrice(), 0.01);
    //    assertEquals(20.0, items.get(0).getSavings(), 0.01); // Only 3 bananas get the offer
    //}
    //
    //@Test
    //@DisplayName("Should handle multiple special offers correctly")
    //void testMultipleSpecialOffers() {
    //    // Arrange
    //    checkoutService.addItem("Apple");
    //    checkoutService.addItem("Apple");
    //    checkoutService.addItem("Banana");
    //    checkoutService.addItem("Banana");
    //    checkoutService.addItem("Banana");
    //
    //    // Act
    //    double total = checkoutService.calculateTotal();
    //    List<CheckoutItem> items = checkoutService.getCheckoutItems();
    //
    //    // Assert
    //    assertEquals(175.0, total, 0.01); // 2 for 45 + 3 for 130 = 175
    //    assertEquals(2, items.size());
    //
    //    // Find Apple item
    //    CheckoutItem appleItem = items.stream()
    //        .filter(item -> "Apple".equals(item.getItemName()))
    //        .findFirst()
    //        .orElse(null);
    //    assertNotNull(appleItem);
    //    assertEquals(2, appleItem.getQuantity());
    //    assertEquals(45.0, appleItem.getTotalPrice(), 0.01);
    //    assertEquals(15.0, appleItem.getSavings(), 0.01);
    //
    //    // Find Banana item
    //    CheckoutItem bananaItem = items.stream()
    //        .filter(item -> "Banana".equals(item.getItemName()))
    //        .findFirst()
    //        .orElse(null);
    //    assertNotNull(bananaItem);
    //    assertEquals(3, bananaItem.getQuantity());
    //    assertEquals(130.0, bananaItem.getTotalPrice(), 0.01);
    //    assertEquals(20.0, bananaItem.getSavings(), 0.01);
    //}
    //
    //@Test
    //@DisplayName("Should handle mixed items with and without offers")
    //void testMixedItemsWithAndWithoutOffers() {
    //    // Arrange
    //    checkoutService.scanItem("Apple");
    //    checkoutService.scanItem("Apple");
    //    checkoutService.scanItem("Peach");
    //    checkoutService.scanItem("Kiwi");
    //
    //    // Act
    //    double total = checkoutService.calculateTotal();
    //    List<CheckoutItem> items = checkoutService.getCheckoutItems();
    //
    //    // Assert
    //    assertEquals(155.0, total, 0.01); // 2 for 45 + 60 + 20 = 155
    //    assertEquals(3, items.size());
    //
    //    // Verify total savings
    //    double totalSavings = checkoutService.getTotalSavings();
    //    assertEquals(15.0, totalSavings, 0.01); // Only Apple has savings
    //}
    //
    //@Test
    //@DisplayName("Should handle large quantities with special offers")
    //void testLargeQuantitiesWithSpecialOffers() {
    //    // Arrange
    //    // Scan 5 apples (2 complete offers + 1 remaining)
    //    checkoutService.addItems("Apple", 5);
    //
    //    // Act
    //    double total = checkoutService.calculateTotal();
    //    List<CheckoutItem> items = checkoutService.getCheckoutItems();
    //
    //    // Assert
    //    assertEquals(120.0, total, 0.01); // 2 complete offers (2*45) + 1 remaining (30) = 120
    //    assertEquals(1, items.size());
    //    assertEquals(5, items.get(0).getQuantity());
    //    assertEquals(120.0, items.get(0).getTotalPrice(), 0.01);
    //    assertEquals(30.0, items.get(0).getSavings(), 0.01); // 2 complete offers * 15 savings = 30
    //}
    //
    //@Test
    //@DisplayName("Should handle large quantities with Banana special offer")
    //void testLargeQuantitiesWithBananaOffer() {
    //    // Arrange
    //    // Scan 7 bananas (2 complete offers + 1 remaining)
    //    checkoutService.addItems("Banana", 7);
    //
    //    // Act
    //    double total = checkoutService.calculateTotal();
    //    List<CheckoutItem> items = checkoutService.getCheckoutItems();
    //
    //    // Assert
    //    assertEquals(310.0, total, 0.01); // 2 complete offers (2*130) + 1 remaining (50) = 310
    //    assertEquals(1, items.size());
    //    assertEquals(7, items.get(0).getQuantity());
    //    assertEquals(310.0, items.get(0).getTotalPrice(), 0.01);
    //    assertEquals(40.0, items.get(0).getSavings(), 0.01); // 2 complete offers * 20 savings = 40
    //}
    //
    //@Test
    //@DisplayName("Should clear cart correctly")
    //void testClearCart() {
    //    // Arrange
    //    checkoutService.scanItem("Apple");
    //    checkoutService.scanItem("Banana");
    //
    //    // Act
    //    checkoutService.clearCart();
    //    double total = checkoutService.calculateTotal();
    //    List<String> scannedItems = checkoutService.getScannedItems();
    //
    //    // Assert
    //    assertEquals(0.0, total, 0.01);
    //    assertTrue(scannedItems.isEmpty());
    //}
    //
    //@Test
    //@DisplayName("Should update item price correctly")
    //void testUpdateItemPrice() {
    //    // Arrange
    //    checkoutService.updateItemPrice("Apple", 25.0);
    //    checkoutService.scanItem("Apple");
    //
    //    // Act
    //    double total = checkoutService.calculateTotal();
    //
    //    // Assert
    //    assertEquals(25.0, total, 0.01);
    //}
    //
    //@Test
    //@DisplayName("Should update item offer correctly")
    //void testUpdateItemOffer() {
    //    // Arrange
    //    checkoutService.updateItemOffer("Peach", "2 for 100");
    //    checkoutService.scanItem("Peach");
    //    checkoutService.scanItem("Peach");
    //
    //    // Act
    //    double total = checkoutService.calculateTotal();
    //    List<CheckoutItem> items = checkoutService.getCheckoutItems();
    //
    //    // Assert
    //    assertEquals(100.0, total, 0.01); // 2 for 100
    //    assertEquals(1, items.size());
    //    assertEquals(2, items.get(0).getQuantity());
    //    assertEquals(100.0, items.get(0).getTotalPrice(), 0.01);
    //    assertEquals(20.0, items.get(0).getSavings(), 0.01); // (60*2) - 100 = 20
    //}
    //
    //@Test
    //@DisplayName("Should add new item correctly")
    //void testAddNewItem() {
    //    // Arrange
    //    checkoutService.addNewItem("Orange", 40.0, "3 for 100");
    //    checkoutService.addItems("Orange", 3);
    //
    //    // Act
    //    double total = checkoutService.calculateTotal();
    //    List<CheckoutItem> items = checkoutService.getCheckoutItems();
    //
    //    // Assert
    //    assertEquals(100.0, total, 0.01); // 3 for 100
    //    assertEquals(1, items.size());
    //    assertEquals(3, items.get(0).getQuantity());
    //    assertEquals(100.0, items.get(0).getTotalPrice(), 0.01);
    //    assertEquals(20.0, items.get(0).getSavings(), 0.01); // (40*3) - 100 = 20
    //}
    //
    //@Test
    //@DisplayName("Should throw exception for non-existent item")
    //void testScanNonExistentItem() {
    //    // Act & Assert
    //    assertThrows(IllegalArgumentException.class, () -> {
    //        checkoutService.scanItem("NonExistentItem");
    //    });
    //}
    //
    //@Test
    //@DisplayName("Should handle empty cart")
    //void testEmptyCart() {
    //    // Act
    //    double total = checkoutService.calculateTotal();
    //    List<CheckoutItem> items = checkoutService.getCheckoutItems();
    //    double savings = checkoutService.getTotalSavings();
    //
    //    // Assert
    //    assertEquals(0.0, total, 0.01);
    //    assertTrue(items.isEmpty());
    //    assertEquals(0.0, savings, 0.01);
    //}
}
