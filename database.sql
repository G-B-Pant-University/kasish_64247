
CREATE DATABASE IF NOT EXISTS retaildb;

USE retaildb;

CREATE TABLE IF NOT EXISTS Product (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    price DOUBLE NOT NULL,
    stock INT NOT NULL
);

CREATE TABLE IF NOT EXISTS Customer (
    customer_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(15)
);

CREATE TABLE IF NOT EXISTS Bill (
    bill_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT,
    total_amount DOUBLE,
    discount DOUBLE,
    final_amount DOUBLE,
    bill_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES Customer(customer_id)
);

CREATE TABLE IF NOT EXISTS BillItem (
    item_id INT PRIMARY KEY AUTO_INCREMENT,
    bill_id INT,
    product_id INT,
    quantity INT,
    price DOUBLE,
    subtotal DOUBLE,
    FOREIGN KEY (bill_id) REFERENCES Bill(bill_id),
    FOREIGN KEY (product_id) REFERENCES Product(id)
);

CREATE TABLE IF NOT EXISTS Payment (
    payment_id INT PRIMARY KEY AUTO_INCREMENT,
    bill_id INT,
    payment_method VARCHAR(30),
    amount DOUBLE,
    payment_status VARCHAR(30),
    FOREIGN KEY (bill_id) REFERENCES Bill(bill_id)
);

INSERT INTO Product (id, name, price, stock) VALUES
(101, 'Keyboard', 1200, 5),
(102, 'Mouse', 600, 10),
(103, 'Headphones', 2000, 4);

INSERT INTO Customer (name, phone) VALUES
('Anushia Sharma', '9876543210'),
('Upasana Joshi', '9876543211'),
('Chhavi Saini', '9876543212');

INSERT INTO Bill
(customer_id, total_amount, discount, final_amount) VALUES
(1, 1800, 100, 1700),
(2, 2000, 200, 1800),
(3, 1200, 0, 1200);

INSERT INTO BillItem
(bill_id, product_id, quantity, price, subtotal) VALUES
(1, 101, 1, 1200, 1200),
(1, 102, 1, 600, 600),
(2, 103, 1, 2000, 2000),
(3, 102, 2, 600, 1200);

INSERT INTO Payment
(bill_id, payment_method, amount, payment_status) VALUES
(1, 'Cash', 1700, 'Paid'),
(2, 'UPI', 1800, 'Paid'),
(3, 'Card', 1200, 'Paid');

SHOW DATABASES;

USE retaildb;

SHOW TABLES;

SELECT * FROM Product;
SELECT * FROM Customer;
SELECT * FROM Bill;
SELECT * FROM BillItem;
SELECT * FROM Payment;
