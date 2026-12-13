CREATE DATABASE IF NOT EXISTS complaint_db;
USE complaint_db;
CREATE TABLE IF NOT EXISTS complaints (
 complaint_id INT PRIMARY KEY AUTO_INCREMENT,
 customer_name VARCHAR(100) NOT NULL,
 email VARCHAR(100) NOT NULL,
 mobile VARCHAR(15) NOT NULL,
 category VARCHAR(50) NOT NULL,
 description TEXT NOT NULL,
 complaint_date DATE NOT NULL,
 status VARCHAR(30) NOT NULL DEFAULT 'Pending'
);
CREATE TABLE IF NOT EXISTS admin (
 admin_id INT PRIMARY KEY AUTO_INCREMENT,
 username VARCHAR(50) UNIQUE NOT NULL,
 password_hash VARCHAR(255) NOT NULL
);
INSERT IGNORE INTO admin(username,password_hash) VALUES ('admin',SHA2('admin123',256));
