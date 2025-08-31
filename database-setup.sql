-- Database setup script for Supermarket Checkout System
-- Run this script in PostgreSQL to create the database

-- Create the database (run this as superuser)
-- CREATE DATABASE checkout_db;

-- Connect to the checkout_db database and run the following:

-- Create a user for the application (optional)
-- CREATE USER checkout_user WITH PASSWORD 'checkout_password';
-- GRANT ALL PRIVILEGES ON DATABASE checkout_db TO checkout_user;

-- The application will automatically create the tables using JPA/Hibernate
-- with the following structure:

/*
CREATE TABLE items (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    price DOUBLE PRECISION NOT NULL,
    offer VARCHAR(255) NOT NULL
);

-- Insert initial data (optional, the application will do this automatically)
INSERT INTO items (name, price, offer) VALUES
    ('Apple', 30.0, '2 for 45'),
    ('Banana', 50.0, '3 for 130'),
    ('Peach', 60.0, '-'),
    ('Kiwi', 20.0, '-');
*/

-- To run this setup:
-- 1. Install PostgreSQL if not already installed
-- 2. Start PostgreSQL service
-- 3. Run: psql -U postgres
-- 4. Execute: CREATE DATABASE checkout_db;
-- 5. Connect to checkout_db: \c checkout_db
-- 6. The application will create tables automatically on startup
