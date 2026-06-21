-- ============================================
-- Food Ordering System - MySQL Schema
-- ============================================

CREATE DATABASE IF NOT EXISTS food_ordering_db;
USE food_ordering_db;

-- Users Table
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('ADMIN','CUSTOMER') DEFAULT 'CUSTOMER',
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(15),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Categories Table
CREATE TABLE categories (
    category_id INT AUTO_INCREMENT PRIMARY KEY,
    category_name VARCHAR(50) NOT NULL UNIQUE
);

-- Menu Items Table
CREATE TABLE menu_items (
    item_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    price DECIMAL(10,2) NOT NULL,
    category_id INT,
    available TINYINT(1) DEFAULT 1,
    FOREIGN KEY (category_id) REFERENCES categories(category_id)
);

-- Orders Table
CREATE TABLE orders (
    order_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status ENUM(
        'PENDING',
        'CONFIRMED',
        'PREPARING',
        'DELIVERED',
        'CANCELLED'
    ) DEFAULT 'PENDING',
    total_amount DECIMAL(10,2) DEFAULT 0.00,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- Order Items Table
CREATE TABLE order_items (
    order_item_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL,
    item_id INT NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    unit_price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(order_id),
    FOREIGN KEY (item_id) REFERENCES menu_items(item_id)
);

-- Bills Table
CREATE TABLE bills (
    bill_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL UNIQUE,
    subtotal DECIMAL(10,2) NOT NULL,
    tax_amount DECIMAL(10,2) NOT NULL,
    discount DECIMAL(10,2) DEFAULT 0.00,
    grand_total DECIMAL(10,2) NOT NULL,
    bill_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    file_path VARCHAR(255),
    FOREIGN KEY (order_id) REFERENCES orders(order_id)
);

-- ============================================
-- Sample Data
-- ============================================

INSERT INTO categories(category_name)
VALUES
('Starters'),
('Main Course'),
('Desserts'),
('Beverages');

INSERT INTO users(
    username,
    password,
    role,
    full_name,
    email
)
VALUES(
    'admin',
    SHA2('admin123',256),
    'ADMIN',
    'System Admin',
    'admin@food.com'
);

INSERT INTO menu_items(
    name,
    description,
    price,
    category_id,
    available
)
VALUES
('Spring Rolls','Crispy veg rolls',80.00,1,1),
('Paneer Tikka','Grilled cottage cheese',150.00,1,1),
('Butter Chicken','Creamy tomato curry',280.00,2,1),
('Veg Biryani','Fragrant rice dish',220.00,2,1),
('Paneer Butter Masala','Rich paneer gravy',260.00,2,1),
('Chocolate Brownie','Warm fudge brownie',120.00,3,1),
('Gulab Jamun','Sweet milk dumplings',80.00,3,1),
('Cold Coffee','Chilled coffee blend',100.00,4,1),
('Fresh Lime Soda','Tangy fizzy drink',60.00,4,1),
('Mango Lassi','Sweet yogurt drink',90.00,4,1);