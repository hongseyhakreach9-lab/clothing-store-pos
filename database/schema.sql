
CREATE DATABASE IF NOT EXISTS clothing_store_pos;
USE clothing_store_pos;

CREATE TABLE IF NOT EXISTS categories (
    category_id INT AUTO_INCREMENT PRIMARY KEY,
    category_name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS products (
    product_id INT AUTO_INCREMENT PRIMARY KEY,
    product_name VARCHAR(150) NOT NULL,
    category_id INT NOT NULL,
    description TEXT,
    image_path VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id)
        REFERENCES categories(category_id)
);

CREATE TABLE IF NOT EXISTS product_variants (
    variant_id INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT NOT NULL,
    size VARCHAR(30) NOT NULL,
    color VARCHAR(50) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    UNIQUE(product_id, size, color),
    FOREIGN KEY (product_id)
        REFERENCES products(product_id)
        ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS inventory (
    variant_id INT PRIMARY KEY,
    quantity INT NOT NULL DEFAULT 0,
    low_stock_level INT NOT NULL DEFAULT 5,
    FOREIGN KEY (variant_id)
        REFERENCES product_variants(variant_id)
        ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS stock_in (
    stock_in_id INT AUTO_INCREMENT PRIMARY KEY,
    variant_id INT NOT NULL,
    quantity_added INT NOT NULL,
    note VARCHAR(255),
    received_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (variant_id)
        REFERENCES product_variants(variant_id)
);

INSERT IGNORE INTO categories(category_name, description)
VALUES
('T-Shirts', 'Casual shirts'),
('Pants', 'Jeans and trousers'),
('Dresses', 'Dresses and skirts'),
('Jackets', 'Outerwear');

