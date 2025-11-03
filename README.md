# Online Student Management System — (Spring + Hibernate)

Minimal demonstration of Spring Java-based DI, Hibernate CRUD and Spring Transaction Management.

## Files in this demo
- `AppConfig.java` — Spring Java @Configuration: DataSource, SessionFactory, TransactionManager, bean wiring
- `Student.java` — Hibernate entity (students table)
- `StudentDAOImpl.java` — DAO implementation performing CRUD with Hibernate Session
- `FeeServiceImpl.java` — Service layer marked `@Transactional` for payment/refund operations

## Features
- Dependency Injection via Spring Java config
- Hibernate ORM for persistence
- Transactional fee operations (atomic pay / refund)
- H2 in-memory DB by default (portable), MySQL configurable

## Prerequisites
- Java 11+
- Maven
- (Optional) MySQL if you switch to persistent DB

## Setup & Run
1. `mvn clean package`
2. `java -jar target/student-management-system-1.0.0.jar` (if MainApp main class present)
   - Or run from IDE.

## Switch to MySQL
Change `dataSource()` in `AppConfig.java`:
```java
ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
ds.setUrl("jdbc:mysql://localhost:3306/studentdb?useSSL=false");
ds.setUsername("root");
ds.setPassword("password");
