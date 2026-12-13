# Complaint Registration and Tracking System

## Project Overview

A console-based Java application developed using Core Java, JDBC and MySQL. It allows customers to register and track complaints and administrators to manage complaints.

## User Module

- Register a complaint
- Generate a unique complaint ID
- Track complaint using ID and email

## Admin Module

- Admin login
- View all complaints
- Search complaint by ID
- Search complaint by name
- Update complaint status
- Delete complaint
- Logout

## Technologies Used

- Core Java
- JDBC
- MySQL
- XAMPP

## Core Java Concepts Used

- Classes and Objects
- Constructors
- Inheritance
- Method Overloading
- Method Overriding
- Exception Handling
- Packages
- Multithreading
- JDBC PreparedStatement
- Switch-case and Loops

## How to Run

1. Start Apache and MySQL in XAMPP.
2. Open http://localhost/phpmyadmin.
3. Import complaint_db.sql.
4. The MySQL JDBC Connector is included in the lib folder.
5. Open CMD in the project folder.
6. Compile the Java files:

```cmd
javac -d out model\*.java database\*.java app\*.java
```

7. Run the application:

```cmd
java -cp "out;lib/*" app.Main
```

## Admin Login

- Username: admin
- Password: admin123

These credentials are for classroom demonstration only.

## Database Configuration

- Database: complaint_db
- Host: localhost
- Port: 3306
- Username: root
- Password: Empty

Edit database/DBConnection.java if required.

## CRUD Operations

- Create: Register complaint
- Read: View, search and track complaints
- Update: Update complaint status
- Delete: Delete complaint

## Limitations

This project is developed for educational purposes. Customer tracking uses basic ID and email verification. Admin authentication uses SHA2 hashing for classroom simplicity.

## Developed By

Vaishnavi Sidramappa Uranna

MCA – Semester I

Core Java Mini Project
