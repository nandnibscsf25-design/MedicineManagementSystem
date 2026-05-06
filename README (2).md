# Medicine Management System

## Description

This is my semester project for OOP course. I made a medicine management system in Java where a pharmacist or store manager can easily handle medicine records. The system lets you add new medicines, search them by ID, update their details, delete them and view the complete list. I built the interface using Java Swing and connected everything to a MySQL database through JDBC.

## Developer

Name: Nandni Daimbra
CMS ID: 023-25-0085
Section: E

## Purpose

Medicine shops usually manage their records on paper which causes a lot of problems like losing records or making mistakes. I made this project to solve that problem. This desktop app makes it easy to manage all medicine records in one place without any paperwork.

## Classes and What They Do

Main.java is the starting point of the whole program. It just calls the Dashboard class to open the main window.

Medicine.java is my model class. It holds the data of each medicine like the id, name, company, price and quantity. I kept all the variables private and made getters and setters for them which is basically encapsulation.

MedicineStore.java is where all the main logic is. It has methods for adding a medicine, searching by id, updating details and deleting a record. It stores everything in an ArrayList.

DBConnection.java handles the database connection. It connects to MySQL using the JDBC driver.

Dashboard.java is the main window that opens when you run the project. It has buttons for every feature.

AddMedicine.java opens a form where you fill in the medicine details and add it.

SearchMedicine.java lets you search any medicine by entering its ID.

UpdateMedicine.java lets you update the details of a medicine. This one connects directly to the MySQL database.

DeleteMedicine.java lets you delete a medicine record using its ID.

## OOP Concepts

I used encapsulation in the Medicine class by making all fields private and using getters and setters to access them. I applied abstraction through the MedicineStore class which keeps all the logic separate from the GUI. And each feature has its own separate class which is modularity, it keeps the code organized and easy to work with.

## Database

I used MySQL for the database. The database name is medicine_db and it has one table called medicines with these columns: id, name, company, price and quantity.

To set it up run this in MySQL Workbench:

```sql
CREATE DATABASE medicine_db;
USE medicine_db;
CREATE TABLE medicines (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    company VARCHAR(100),
    price DOUBLE,
    quantity INT
);
```

Then open DBConnection.java and change the password to your own MySQL password.

## How to Run

You need Java JDK 11 or higher, IntelliJ IDEA, MySQL running on your machine and the MySQL Connector JAR file.

First open the project in IntelliJ. Then go to File, Project Structure, Libraries and add the MySQL connector JAR. Set up the database using the SQL above. Then open Main.java and click Run. The dashboard will open.

## Demo Video

https://youtu.be/HdSYDvPC8as?si=72caXDs1JipfxIH5

## GitHub Repository

https://github.com/nandnibscsf25-design/MedicineManagementSystem

## Technologies

Java, Java Swing, MySQL, JDBC, IntelliJ IDEA
