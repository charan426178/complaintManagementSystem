## Run Project on Your System

### 1. Install
• Java 17+
• PostgreSQL

### 2. Create Database
Open pgAdmin → create DB:
complaints

Restore complaints.sql

### 3. Update DB credentials
Edit application.properties

spring.datasource.username=your_user  
spring.datasource.password=your_password

### 4. Run App

java -jar complaintSystem.jar

Open:
http://localhost:8080