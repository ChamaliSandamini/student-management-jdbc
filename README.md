# Student Management System (Java + JDBC + MySQL)

## Project Description
A console-based Student Management System in Java using JDBC to connect to a MySQL database.  
Supports adding, viewing, updating, and deleting student records.

## Project Structure
- `src/StudentManagementSystem.java` → Java source code  
- `lib/mysql-connector-j-9.4.0.jar` → MySQL JDBC driver  
- `sql/create_students_table.sql` → SQL script to create database/table  

## Setup Instructions
1. Install XAMPP and start MySQL.
2. Run the SQL script in `sql/create_students_table.sql` to create the database and table.
3. Check `StudentManagementSystem.java` for database credentials:

```java
static final String DB_URL = "jdbc:mysql://localhost:3306/school?useSSL=false&serverTimezone=UTC";
static final String USER = "root";
static final String PASS = ""; 
