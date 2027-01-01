CREATE DATABASE IF NOT EXISTS product_inventory_db;

USE product_inventory_db;

CREATE TABLE IF NOT EXISTS products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    quantity INT NOT NULL DEFAULT 0,
    category VARCHAR(100) NOT NULL,
    active BOOLEAN DEFAULT TRUE,

    CONSTRAINT chk_product_price CHECK (price > 0),
    CONSTRAINT chk_product_quantity CHECK (quantity >= 0)
);

INSERT INTO products
(name, description, price, quantity, category, active)
VALUES
('HP Victus Laptop', 'Gaming laptop with Ryzen processor', 65000.00, 10, 'Electronics', TRUE),
('Dell Monitor', '24 inch Full HD monitor', 12000.00, 15, 'Electronics', TRUE),
('Wireless Mouse', 'Bluetooth wireless mouse', 799.00, 30, 'Accessories', TRUE),
('Mechanical Keyboard', 'RGB gaming keyboard', 2499.00, 20, 'Accessories', TRUE),
('Office Chair', 'Ergonomic office chair', 5500.00, 8, 'Furniture', TRUE),
('Study Table', 'Wooden computer study table', 4500.00, 5, 'Furniture', TRUE);

SELECT * FROM products;