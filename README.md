# Hostel Management System 🏨

A real-time Client-Server application built with **Java** and **MySQL**. This system manages student hostel registrations and room allocations using Socket Programming and a Multi-threaded Server architecture.

## 🛠 Tech Stack
*   **Frontend:** Java Swing (GUI)
*   **Backend:** Java (Socket Programming, Multi-threading)
*   **Database:** MySQL
*   **Driver:** JDBC (MySQL Connector/J)

## 📸 Screenshots

| Student Registration | Admin Dashboard |
|---|---|
| ![Client GUI](screenshots/client_gui.png) | ![Admin GUI](screenshots/admin_gui.png) |
| *Student Panel for Registration* | *Admin Panel for Allocation* |

## 🚀 Key Features
- **Student Panel:** Register with details and check allocation status in real-time.
- **Admin Panel:** View pending requests, check room availability, and allocate rooms.
- **Live Sync:** Changes made by the Admin are instantly reflected on the Student's status check via Socket communication.
- **Database Persistence:** All data is stored securely in MySQL, handling bed counts automatically upon allocation.

## ⚙️ Setup & Installation

### 1. Database Setup
Execute the following SQL in your MySQL Workbench:
```sql
CREATE DATABASE hostel_db;
USE hostel_db;

CREATE TABLE students (
    roll_no INT PRIMARY KEY,
    name VARCHAR(100),
    department VARCHAR(50),
    year INT,
    gender VARCHAR(10),
    room_no INT,
    status VARCHAR(20) DEFAULT 'Pending'
);

CREATE TABLE rooms (
    room_no INT PRIMARY KEY,
    available_beds INT DEFAULT 4
);
