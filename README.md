# Hostel Management System 

A real-time Client-Server application built with **Java** and **MySQL**. This system manages student hostel registrations and room allocations using Socket Programming and a Multi-threaded Server architecture.

## Tech Stack
*   **Frontend:** Java Swing (GUI)
*   **Backend:** Java (Socket Programming, Multi-threading)
*   **Database:** MySQL
*   **Driver:** JDBC (MySQL Connector/J)

## Output Screenshots

### Student Client Interface


| Registration Form | Status Check |
|---|---|
| ![Registration](Screenshots/Client1.png) | ![Status](Screenshots/Client2.png) |

### Admin Dashboard


| View Available Rooms | View Requests | Room Full | Allocate Room |
|---|---|---|---|
| ![View Available Rooms](Screenshots/Admin1.png) | ![View Requests](Screenshots/Admin2.png) | ![Room Full](Screenshots/Admin3.png) | ![Allocate Room](Screenshots/Admin4.png) |


## Key Features
- **Student Panel:** Register with details and check allocation status in real-time.
- **Admin Panel:** View pending requests, check room availability, and allocate rooms.
- **Live Sync:** Changes made by the Admin are instantly reflected on the Student's status check via Socket communication.
- **Database Persistence:** All data is stored securely in MySQL, handling bed counts automatically upon allocation.

## How to Run the Project

Follow these steps exactly to ensure the system connects correctly:

### 1. Database Setup
* Open **MySQL Workbench**.
* Run the SQL script provided in the [Database Setup](#1-database-setup) section to create the tables and initial room data.

### 2. Add MySQL Connector
* Download the **MySQL Connector/J JAR** file.
* In your IDE (NetBeans/IntelliJ), right-click your project > **Properties** > **Libraries** > **Add JAR/Folder**.
* Select the downloaded MySQL connector file.

### 3. Execution Order (Very Important!)
You must run the files in this specific order:

1.  **Start the Server:** Run `ServerMain.java`. You should see a message saying `"Server Started..."` in the console.
2.  **Open Admin Panel:** Run `AdminGUI.java`. This allows you to manage incoming requests.
3.  **Open Student Panel:** Run `ClientGUI.java`. Now you can register a student and check status.

---
*Note: Ensure your MySQL service is running and the credentials in `DBConnection.java` match your local database settings.*


## Setup & Installation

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
