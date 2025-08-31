# 🛒 Supermarket Checkout System

A Spring Boot application that implements a supermarket checkout system with special pricing offers. The system calculates the total price of items while automatically applying special offers like "2 for 45" or "3 for 130".

## ✨ Features

- **Item Scanning**: Scan individual items or multiple items at once
- **Special Offers**: Automatic application of bulk pricing offers
- **Real-time Calculation**: Instant total calculation with savings breakdown
- **Dynamic Pricing**: Update item prices and special offers on the fly
- **Modern Web Interface**: Beautiful, responsive web UI for easy testing
- **RESTful API**: Full REST API for integration with other systems
- **Redis Caching**: High-performance product caching with automatic reloading
- **Cache Management**: Admin endpoints for cache control and monitoring

## 🚀 Performance Features

### Redis Product Caching
The system uses Redis to cache all products in memory for lightning-fast lookups:

- **Automatic Cache Initialization**: Products are loaded into Redis on application startup
- **Real-time Cache Updates**: Cache automatically refreshes when products are added/updated
- **Fallback to Database**: If Redis is unavailable, the system gracefully falls back to database queries
- **Cache Statistics**: Monitor cache performance and usage via admin endpoints
- **24-hour TTL**: Cache entries expire after 24 hours for data freshness

### Cache Management Endpoints
Administrators can manage the product cache through these endpoints:

```bash
# Reload the entire product cache from database
POST /api/catalog/cache/reload

# Get cache statistics (products count, keys, TTL)
GET /api/catalog/cache/stats

# Clear the entire product cache
DELETE /api/catalog/cache/clear
```

### Performance Benefits
- **~10x faster** product lookups compared to database queries
- **Reduced database load** during peak checkout times
- **Improved user experience** with instant product validation
- **Scalable architecture** that can handle high traffic loads

## 🏷️ Pricing Table

| Item | Price for 1 item | Special Offer |
|------|------------------|---------------|
| Apple | $30 | 2 for $45 |
| Banana | $50 | 3 for $130 |
| Peach | $60 | - |
| Kiwi | $20 | - |

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- Gradle 7.0 or higher
- PostgreSQL 12 or higher
- Redis 6 or higher

### Running the Application

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd haiilo-assignment
   ```

2. **Set up Databases**

   **Option A: Using Docker (Recommended for development)**
   ```bash
   # Start PostgreSQL and Redis using Docker Compose
   docker-compose up -d postgres redis
   
   # Wait a few seconds for the databases to be ready
   ```

   **Option B: Using local installations**
   ```bash
   # Start PostgreSQL service
   # On Windows: Start PostgreSQL service from Services
   # On macOS: brew services start postgresql
   # On Linux: sudo systemctl start postgresql
   
   # Create database
   psql -U postgres
   CREATE DATABASE checkout_db;
   \q
   
   # Start Redis service
   # On Windows: Start Redis service from Services
   # On macOS: brew services start redis
   # On Linux: sudo systemctl start redis
   ```

3. **Configure Database Connections** (if needed)
   - Edit `src/main/resources/application.properties`
   - Update PostgreSQL username, password, and database URL if different from defaults
   - Update Redis host, port, and database if different from defaults

4. **Run the application**
   ```bash
   ./gradlew bootRun
   ```

5. **Access the web interface**
   - Open your browser and go to: `http://localhost:8080`
   - The REST API is available at: `http://localhost:8080/api/checkout`

## 🧪 Testing

### Run Unit Tests
```bash
./gradlew test
```

### Manual Testing Examples

#### Example 1: Apple Special Offer
- Scan 2 Apples
- Expected total: $45 (instead of $60)
- Savings: $15

#### Example 2: Banana Special Offer
- Scan 3 Bananas
- Expected total: $130 (instead of $150)
- Savings: $20

#### Example 3: Mixed Items
- Scan 2 Apples + 1 Peach + 1 Kiwi
- Expected total: $155 (45 + 60 + 20)
- Savings: $15 (from Apple offer)

## 🔌 API Endpoints

### Core Checkout Operations

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/checkout/cart/add-items` | Add items to cart (quantity defaults to 1 if not specified) |
| `GET` | `/api/checkout/cart/total` | Get cart total price with breakdown |
| `GET` | `/api/checkout/cart/items` | Get cart items with pricing details |
| `GET` | `/api/checkout/cart/scanned` | Get list of scanned items in cart |
| `DELETE` | `/api/checkout/cart/clear` | Clear the shopping cart |
| `POST` | `/api/checkout/checkout` | Process checkout and save purchase |

### Catalog Management Operations

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/catalog/products` | Get all products from catalog |
| `POST` | `/api/catalog/products` | Add new product to catalog |
| `PUT` | `/api/catalog/products/{productName}/price` | Update product price |
| `PUT` | `/api/catalog/products/{productName}/offer` | Update special offer |
| `PUT` | `/api/catalog/products/{productName}/quantity` | Update product quantity |

### Cache Management Operations

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/catalog/cache/reload` | Reload product cache from database |
| `GET` | `/api/catalog/cache/stats` | Get cache statistics and performance metrics |
| `DELETE` | `/api/catalog/cache/clear` | Clear entire product cache |

### Purchase Operations

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/checkout/purchases` | Get all purchases |
| `GET` | `/api/checkout/purchases/{id}` | Get purchase by ID |
| `GET` | `/api/checkout/revenue` | Get revenue statistics |

### API Request Examples

#### Add Items to Cart (Single Item)
```bash
curl -X POST http://localhost:8080/api/checkout/cart/add-items \
  -H "Content-Type: application/json" \
  -d '{"itemName": "Apple"}'
```

#### Add Items to Cart (Multiple Items)
```bash
curl -X POST http://localhost:8080/api/checkout/cart/add-items \
  -H "Content-Type: application/json" \
  -d '{"itemName": "Banana", "quantity": 3}'
```

#### Get Cart Total
```bash
curl http://localhost:8080/api/checkout/cart/total
```

#### Update Product Price
```bash
curl -X PUT http://localhost:8080/api/catalog/products/Apple/price \
  -H "Content-Type: application/json" \
  -d '{"itemName": "Apple", "price": 25.0}'
```

#### Update Special Offer
```bash
curl -X PUT http://localhost:8080/api/catalog/products/Peach/offer \
  -H "Content-Type: application/json" \
  -d '{"offer": "2 for 100"}'
```

#### Update Product Quantity
```bash
curl -X PUT http://localhost:8080/api/catalog/products/Apple/quantity \
  -H "Content-Type: application/json" \
  -d '{"quantity": 150}'
```

#### Add New Product
```bash
curl -X POST http://localhost:8080/api/catalog/products \
  -H "Content-Type: application/json" \
  -d '{"name": "Orange", "price": 35.0, "offer": "3 for 90", "quantity": 50}'
```

#### Get All Products
```bash
curl http://localhost:8080/api/catalog/products
```

#### Process Checkout
```bash
curl -X POST http://localhost:8080/api/checkout/checkout
```

#### Get Purchase History
```bash
curl http://localhost:8080/api/checkout/purchases
```

#### Get Revenue Statistics
```bash
curl http://localhost:8080/api/checkout/revenue
```

#### Cache Management Examples

##### Reload Product Cache
```bash
curl -X POST http://localhost:8080/api/catalog/cache/reload
```

##### Get Cache Statistics
```bash
curl http://localhost:8080/api/catalog/cache/stats
```

##### Clear Product Cache
```bash
curl -X DELETE http://localhost:8080/api/catalog/cache/clear
```

### API Response Examples

#### Checkout Total Response
```json
{
  "total": 155.0,
  "savings": 15.0,
  "items": [
    {
      "itemId": 1,
      "itemName": "Apple",
      "quantity": 2,
      "individualPrice": 30.0,
      "totalPrice": 45.0,
      "savings": 15.0,
      "offer": "2 for 45"
    }
  ],
  "scannedItems": ["Apple", "Apple", "Peach", "Kiwi"]
}
```

#### Payment Response
```json
{
  "success": true,
  "purchaseId": 1,
  "total": 155.0,
  "savings": 15.0,
  "timestamp": "2024-01-15T10:30:00",
  "message": "Payment processed successfully"
}
```

#### Revenue Statistics Response
```json
{
  "totalRevenue": 1250.0,
  "totalSavings": 150.0,
  "totalPurchases": 8
}
```

#### Error Response
```json
{
  "error": "Validation failed",
  "details": {
    "itemName": "Item name is required",
    "price": "Price must be greater than 0"
  }
}
```

#### Cache Statistics Response
```json
{
  "totalProducts": 4,
  "individualKeys": 4,
  "ttlHours": 24
}
```

#### All Products Response
```json
[
  {
    "id": 1,
    "name": "Apple",
    "price": 30.0,
    "offer": "2 for 45",
    "quantity": 100
  },
  {
    "id": 2,
    "name": "Banana",
    "price": 50.0,
    "offer": "3 for 130",
    "quantity": 50
  },
  {
    "id": 3,
    "name": "Peach",
    "price": 60.0,
    "offer": "-",
    "quantity": 200
  },
  {
    "id": 4,
    "name": "Kiwi",
    "price": 20.0,
    "offer": "-",
    "quantity": 100
  }
]
```

## 🏗️ Architecture

### Core Components

1. **Product**: Entity representing a supermarket product with name, price, and special offer
2. **SpecialOffer**: Utility class for parsing and calculating special offer pricing
3. **CheckoutItem**: Represents an item in the checkout with quantity and calculated pricing
4. **CheckoutService**: Core business logic for scanning items and calculating totals
5. **CheckoutController**: REST API endpoints for the checkout system
6. **RedisCartService**: Manages cart data in Redis for persistence and scalability
7. **Purchase**: Entity representing completed checkout purchases
8. **PurchaseService**: Manages purchase operations and analytics
9. **ProductCacheService**: High-performance Redis caching for products with automatic reloading
10. **CacheInitializer**: Automatically initializes product cache on application startup

### Data Transfer Objects (DTOs)

The API uses strongly-typed DTOs for better type safety and validation:

#### Request DTOs:
- **ScanMultipleItemsRequest**: For adding items to cart (quantity defaults to 1 if not specified)
- **UpdateItemPriceRequest**: For updating product prices
- **UpdateItemOfferRequest**: For updating special offers
- **UpdateItemQuantityRequest**: For updating product quantities
- **AddNewItemRequest**: For adding new products to the catalog (includes optional quantity)

#### Response DTOs:
- **CheckoutTotalResponse**: Contains total, savings, items breakdown, and scanned items
- **PaymentResponse**: Contains payment success status, purchase ID, and transaction details
- **RevenueStatsResponse**: Contains revenue statistics (total revenue, savings, purchase count)
- **ErrorResponse**: Standardized error response with error message and validation details

### Object Mapping with MapStruct

The application uses MapStruct for automatic object mapping between DTOs and domain models:

#### Mappers:
- **ProductMapper**: Handles conversions between Product entity and DTOs
- **CheckoutItemMapper**: Maps Product to CheckoutItem with quantity
- **PurchaseMapper**: Converts Purchase entities to response DTOs

#### Benefits:
- **Type Safety**: Compile-time mapping validation
- **Performance**: Generated code with no reflection overhead
- **Maintainability**: Automatic mapping updates when models change
- **Clean Code**: Eliminates manual mapping boilerplate

### Validation

All API endpoints include comprehensive validation:
- Required field validation
- Numeric range validation (e.g., price > 0, quantity >= 1)
- String format validation
- Automatic error response generation with detailed field-level error messages

### Special Offer Logic

The system automatically applies special offers when the required quantity is met:

- **Apple (2 for $45)**: When 2 or more apples are scanned, the first 2 get the special price, remaining apples are charged at full price
- **Banana (3 for $130)**: When 3 or more bananas are scanned, the first 3 get the special price, remaining bananas are charged at full price

### Pricing Calculation

For items with special offers:
1. Calculate how many complete offer groups fit in the quantity
2. Apply the special price to complete groups
3. Charge remaining items at individual price
4. Calculate total savings

## 🎯 Key Features Explained

### 1. Flexible Item Ordering
Items can be scanned in any order. The system automatically groups them by type and applies special offers accordingly.

### 2. Dynamic Pricing Updates
Prices and special offers can be updated in real-time without restarting the application.

### 3. Comprehensive Savings Tracking
The system tracks and displays total savings from special offers, making it easy to see the value of bulk purchases.

### 4. Scalable Architecture
The modular design makes it easy to add new items, modify pricing rules, or extend functionality.

### 5. Redis Integration
- **Persistence**: Cart data persists across application restarts
- **Scalability**: Redis provides fast, distributed storage for cart data
- **Session Management**: Easy to implement user-specific carts
- **Performance**: In-memory storage with optional persistence to disk

### 6. Database Initialization
- **Automatic Setup**: Database schema and initial data are automatically created on startup
- **SQL-based**: Uses `schema.sql` and `data.sql` for clean, version-controlled database setup
- **Idempotent**: Safe to run multiple times without creating duplicates

## 🔧 Configuration

The application uses Spring Boot's default configuration. Key settings can be modified in `src/main/resources/application.properties`:

```properties
# Server port (default: 8080)
server.port=8080

# Database configuration (if using persistent storage)
spring.datasource.url=jdbc:postgresql://localhost:5432/checkout
spring.datasource.username=username
spring.datasource.password=password
```

## 🚀 Future Enhancements

- **Persistent Storage**: Database integration for storing item catalog and transaction history
- **User Management**: Customer accounts and purchase history
- **Inventory Management**: Stock tracking and low stock alerts
- **Advanced Offers**: Percentage discounts, buy-one-get-one, etc.
- **Receipt Generation**: PDF receipt generation and email functionality
- **Analytics**: Sales reports and customer behavior analysis

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

If you encounter any issues or have questions, please:

1. Check the existing issues in the repository
2. Create a new issue with detailed information about your problem
3. Include steps to reproduce the issue and any error messages

---

**Happy Shopping! 🛒✨**
