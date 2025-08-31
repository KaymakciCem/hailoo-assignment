-- Initialize the product catalog with default items
-- This file is automatically executed by Spring Boot during startup

INSERT INTO products (name, price, offer, quantity) VALUES 
('Apple', 30.0, '2 for 45', 100),
('Banana', 50.0, '3 for 130', 150),
('Peach', 60.0, '', 75),
('Kiwi', 20.0, '', 200);
