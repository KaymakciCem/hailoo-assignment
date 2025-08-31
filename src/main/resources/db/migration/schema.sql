-- Database schema for the supermarket checkout system
-- This file is automatically executed by Spring Boot during startup

-- Create products table if it doesn't exist
CREATE TABLE IF NOT EXISTS products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    price DOUBLE PRECISION NOT NULL,
    offer VARCHAR(255) NOT NULL,
    quantity INTEGER NOT NULL DEFAULT 0
);

-- Create purchases table if it doesn't exist
CREATE TABLE IF NOT EXISTS purchases (
    id BIGSERIAL PRIMARY KEY,
    timestamp TIMESTAMP NOT NULL,
    total_amount DOUBLE PRECISION NOT NULL,
    total_savings DOUBLE PRECISION NOT NULL,
    total_items INTEGER NOT NULL,
    item_breakdown TEXT,
    status VARCHAR(50) NOT NULL
);

-- Create purchase_items table if it doesn't exist
CREATE TABLE IF NOT EXISTS purchase_items (
    id BIGSERIAL PRIMARY KEY,
    purchase_id BIGINT NOT NULL,
    item_name VARCHAR(255) NOT NULL,
    FOREIGN KEY (purchase_id) REFERENCES purchases(id) ON DELETE CASCADE
);
