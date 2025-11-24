# JavaFX Employment Application

A simple JavaFX desktop application for submitting employment applications with MySQL database integration.

## Requirements

- Java 21
- MySQL 8.0
- Maven

## Setup

### 1. Database Setup

Start MySQL and run the setup script:

```bash
mysql -u root -p < database_setup.sql
```

### 2. Configure Database Password

Edit `src/DBConnection.java` line 11 and replace `"yourpassword"` with your MySQL password.

### 3. Run the Application

```bash
mvnw.cmd clean compile javafx:run
```

## Features

- Employment application form
- MySQL database storage
- Form validation and error handling

## Project Structure

```
src/
  Main.java           - Application UI
  DBConnection.java   - Database connection
  DBTest.java         - Connection test
database_setup.sql    - Database schema
pom.xml              - Maven config
```

## Author

Marc Harty - Week 10 Lab

