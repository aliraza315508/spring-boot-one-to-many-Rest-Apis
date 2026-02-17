This project demonstrates how to implement a proper One-To-Many relationship using Spring Boot and JPA with MySQL.

The goal of this application is to clearly show how two entities are mapped together using JPA annotations and how relational data can be created, stored, and retrieved through REST APIs.

🎯 Project Objective

To understand and implement:

One-To-Many relationship using JPA

Entity mapping with @OneToMany and @ManyToOne

Bidirectional relationships

Foreign key handling

Cascade operations

JSON serialization handling in relationships

REST API integration with relational data

This project focuses on clean entity design and correct database mapping rather than complex business logic.

🏗 Relationship Structure

The project follows this structure:

Parent Entity
⬇ (One-To-Many)
Child Entity

One parent can have multiple child records.

Each child belongs to exactly one parent.

A foreign key is maintained in the child table.

Example conceptually:

One Department → Many Employees
OR

One Order → Many Items

(The exact entity names are based on your project files.)

🛠 Tech Stack

Java 25

Spring Boot 4.0.1

Spring Data JPA

Hibernate

MySQL

Maven

🧠 JPA Concepts Used

@Entity

@Table

@Id

@GeneratedValue

@OneToMany

@ManyToOne

@JoinColumn

cascade = CascadeType.ALL

mappedBy

Fetch strategies (EAGER / LAZY)

The project properly demonstrates how JPA manages relational integrity and automatically handles foreign key relationships.

📌 How It Works

A parent object is created.

Child objects are attached to the parent.

When the parent is saved, child records are automatically persisted (due to cascade configuration).

When retrieving a parent, associated children are also fetched based on fetch strategy.

This shows how JPA handles relational mapping without writing manual SQL joins.

⚙️ Database Setup

Create the database:

CREATE DATABASE relationship_db;


Update your application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/relationship_db
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true


Hibernate automatically creates tables with foreign key constraints.

▶️ Running the Application
mvn clean install
mvn spring-boot:run


Application runs on:

http://localhost:8080

📖 What This Project Demonstrates

Real-world relational database modeling

How JPA simplifies foreign key management

Proper entity structure for scalable applications

Clean layered architecture (Controller → Service → Repository)

How Spring Boot integrates seamlessly with Hibernate
