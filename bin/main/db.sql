-- Active: 1764591940568@@127.0.0.1@3306@appdb
CREATE DATABASE appdb;

use appdb;

CREATE TABLE customers(
    customerId int AUTO_INCREMENT PRIMARY KEY NOT NULL,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL
);

CREATE TABLE books(
    bookId int AUTO_INCREMENT PRIMARY KEY NOT NULL,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    price DOUBLE NOT NULL,
    quantity int NOT NULL
);

CREATE TABLE orders(
    orderId int AUTO_INCREMENT PRIMARY KEY NOT NULL,
    customerId int NOT NULL,
    totalamt DOUBLE NOT NULL,
    orderDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY(customerId) REFERENCES customers(customerId) 
);

CREATE TABLE orderitems(
    itemId int AUTO_INCREMENT PRIMARY KEY NOT NULL,
    orderId int NOT NULL,
    bookId int NOT NULL,
    quantity int NOT NULL,
    priceatp DOUBLE NOT NULL,
    FOREIGN KEY(orderId) REFERENCES orders(orderId),
    FOREIGN KEY(bookId) REFERENCES books(bookId)
);

