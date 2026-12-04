-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3306
-- Generation Time: Dec 03, 2026 at 03:28 PM
-- Server version: 8.4.7
-- PHP Version: 8.3.28

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `e_commerce_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
CREATE TABLE IF NOT EXISTS `orders` (
  `order_id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  `customer_name` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `address` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `contact` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `payment_method` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `total_price` double NOT NULL,
  `order_status` varchar(30) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'Completed',
  `order_date` datetime DEFAULT CURRENT_TIMESTAMP,
  `payment_status` varchar(30) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'Pending',
  PRIMARY KEY (`order_id`)
) ENGINE=MyISAM AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `orders`
--

INSERT INTO `orders` (`order_id`, `user_id`, `customer_name`, `address`, `contact`, `payment_method`, `total_price`, `order_status`, `order_date`, `payment_status`) VALUES
(1, 1, 'Rodmar', 'Malaban', 'Not Provided', 'Cash on Delivery', 500, 'Processing', '2026-11-02 20:25:06', 'Pending'),
(2, 1, 'Ramdor', 'Canlalay', 'Not Provided', 'Cash on Delivery', 500, 'Completed', '2026-11-02 20:32:31', 'Pending'),
(3, 1, 'Maria', 'San Pablo', 'Not Provided', 'Cash on Delivery', 500, 'Completed', '2026-11-02 22:10:39', 'Paid'),
(4, 1, 'hai', 'kahit saan', 'Not Provided', 'Cash on Delivery', 500, 'Completed', '2026-11-24 15:34:19', 'Pending'),
(5, 4, 'hello', 'malaban', 'Not Provided', 'Cash on Delivery', 500, 'Completed', '2026-11-29 23:00:41', 'Pending'),
(6, 4, 'jeo', 'santa rosa', 'Qty: 1', 'GCash / E-Wallet', 5000, 'Cancelled', '2026-11-29 23:01:09', 'Pending'),
(7, 5, 'Dora', 'Sta Rosa', 'Qty: 1', 'Cash on Delivery', 5000, 'Shipped', '2026-12-01 20:10:34', 'Paid'),
(8, 5, 'Rod', 'Malaban', 'Not Provided', 'Cash on Delivery', 5000, 'Processing', '2026-12-02 20:21:37', 'Pending'),
(9, 5, 'Maria', 'Santa Rosa', 'Not Provided', 'Cash on Delivery', 500, 'Processing', '2026-12-03 17:39:06', 'Pending'),
(10, 3, 'Zeon', 'Manila', 'Not Provided', 'Cash on Delivery', 500, 'Shipped', '2026-12-03 18:32:14', 'Pending');

-- --------------------------------------------------------

--
-- Table structure for table `order_items`
--

DROP TABLE IF EXISTS `order_items`;
CREATE TABLE IF NOT EXISTS `order_items` (
  `item_id` int NOT NULL AUTO_INCREMENT,
  `order_id` int NOT NULL,
  `product_id` int NOT NULL,
  `product_name` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `price` double NOT NULL,
  `quantity` int NOT NULL,
  `subtotal` double NOT NULL,
  PRIMARY KEY (`item_id`)
) ENGINE=MyISAM AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `order_items`
--

INSERT INTO `order_items` (`item_id`, `order_id`, `product_id`, `product_name`, `price`, `quantity`, `subtotal`) VALUES
(1, 1, 3, 'Black Shoes', 500, 1, 500),
(2, 2, 1, 'Asus Laptop', 500, 1, 500),
(3, 3, 1, 'Asus Laptop', 500, 1, 500),
(4, 4, 3, 'Black Shoes', 500, 1, 500),
(5, 5, 3, 'Black Shoes', 500, 1, 500),
(6, 6, 2, 'Ipad', 5000, 1, 5000),
(7, 7, 2, 'Ipad', 5000, 1, 5000),
(8, 8, 2, 'Ipad', 5000, 1, 5000),
(9, 9, 1, 'Asus Laptop', 500, 1, 500),
(10, 10, 1, 'Asus Laptop', 500, 1, 500);

-- --------------------------------------------------------

--
-- Table structure for table `products`
--

DROP TABLE IF EXISTS `products`;
CREATE TABLE IF NOT EXISTS `products` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `price` double NOT NULL,
  `category` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `quantity` int NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `products`
--

INSERT INTO `products` (`id`, `name`, `price`, `category`, `quantity`) VALUES
(1, 'Asus Laptop', 500, 'Electronics', 8),
(2, 'Ipad', 5000, 'Electronics', 1),
(3, 'Black Shoes', 500, 'Fashion and Apparel', 7),
(4, 'Basketball', 699, 'Sport and Outdoor', 10),
(5, 'Pencil Set', 199, 'Hobbies', 20),
(6, 'Hammer', 250, 'Hardware', 5),
(7, 'Rice (5 kg)', 250, 'Groceries and Supermarket', 5),
(8, 'Frying Pan', 499, 'Kitchen and Living', 10),
(9, 'T-Shirt', 150, 'Fashion and Apparel', 20),
(10, 'Electric Fan', 1299, 'Home Appliances', 5),
(13, 'Knee Pads', 100, 'Sport and Outdoor', 3);

-- --------------------------------------------------------

--
-- Table structure for table `product_reviews`
--

DROP TABLE IF EXISTS `product_reviews`;
CREATE TABLE IF NOT EXISTS `product_reviews` (
  `review_id` int NOT NULL AUTO_INCREMENT,
  `product_id` int NOT NULL,
  `user_id` int NOT NULL,
  `stars` int NOT NULL,
  `comment` text COLLATE utf8mb4_unicode_ci,
  `review_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`review_id`),
  KEY `fk_review_product` (`product_id`),
  KEY `fk_review_user` (`user_id`)
) ENGINE=MyISAM AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `product_reviews`
--

INSERT INTO `product_reviews` (`review_id`, `product_id`, `user_id`, `stars`, `comment`, `review_date`) VALUES
(1, 1, 3, 4, '', '2026-12-03 10:59:05'),
(2, 2, 3, 5, '', '2026-12-03 11:00:44'),
(3, 3, 3, 3, '', '2026-12-03 11:02:28'),
(4, 4, 3, 5, '', '2026-12-03 11:04:01'),
(5, 5, 3, 4, '', '2026-12-03 11:05:25'),
(6, 1, 5, 4, '', '2026-12-03 11:08:59'),
(7, 2, 5, 5, '', '2026-12-03 11:12:04'),
(8, 3, 5, 4, '', '2026-12-03 11:19:41');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
CREATE TABLE IF NOT EXISTS `users` (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `email` varchar(150) COLLATE utf8mb4_unicode_ci NOT NULL,
  `password` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `role` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'User',
  `delivery_address` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `email` (`email`)
) ENGINE=MyISAM AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `username`, `email`, `password`, `role`, `delivery_address`) VALUES
(1, 'Rodmar', 'rodmarapeta@gmail.com', '120000:nK4VhKAnx4Jj8BpCXpoSRg==:ZNXkTEGXQwOmKpA0jupV3if8xVyk2WiJRbKB5DENYpg=', 'Admin', NULL),
(2, 'Hello', 'hello@gmail.com', '120000:qf3KjRGwjZhEGS3Vq6bAaw==:l2dJeOctx7Bfh1dvt3+tWGZuTEzBYuXHn3qq0FUuXQs=', 'User', NULL),
(3, 'dsa', 'data@gmail.com', '120000:FKPzyzt3PVfb2vErU4YQZA==:L4y9oat5m1QumNMYA3NN8BOGIAsZOChodjrw9nXmBCc=', 'User', NULL),
(4, 'admin', 'admin@gmail.com', '120000:8CZtlp5uk6eTcckONxok+g==:D2FBey/QQro5C0SmHrQr2Lzelw6tHnOaikasyF85R2E=', 'Admin', NULL),
(5, 'rocky', 'rockyrod@gmail.com', '120000:sZWIaB6VpZ+NlQ8adhjI0A==:Mc+20UjIK019FbZZMOCPNv6y9he7X47CC1VM0kJaT4M=', 'USER', 'Malaban');
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
