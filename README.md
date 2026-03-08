# FSAD_SKILL2_SEC56 - Hibernate CRUD Operations

## Retail Inventory Management System

### Project Structure
```
FSAD_SKILL2_SEC56/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   └── com/retail/
        │       ├── entity/
        │       │   └── Product.java        ← JPA Entity with ID strategies
        │       ├── util/
        │       │   └── HibernateUtil.java  ← SessionFactory setup
        │       ├── dao/
        │       │   └── ProductDAO.java     ← All CRUD operations
        │       └── main/
        │           └── Main.java           ← Entry point
        └── resources/
            └── hibernate.cfg.xml           ← DB + Hibernate config
```

### Entity: Product
| Field       | Type   | Annotation         |
|-------------|--------|--------------------|
| id          | int    | @Id, @GeneratedValue |
| name        | String | @Column            |
| description | String | @Column            |
| price       | double | @Column            |
| quantity    | int    | @Column            |

### ID Generation Strategies (Task 7)
```java
// AUTO - Hibernate decides strategy
@GeneratedValue(strategy = GenerationType.AUTO)

// IDENTITY - Uses DB auto-increment
@GeneratedValue(strategy = GenerationType.IDENTITY)

// SEQUENCE - Uses DB sequence
@GeneratedValue(strategy = GenerationType.SEQUENCE)
```

### CRUD Operations
- **Create** → `dao.insertProduct(product)`
- **Read**   → `dao.getProductById(id)` / `dao.getAllProducts()`
- **Update** → `dao.updateProduct(id, newPrice, newQuantity)`
- **Delete** → `dao.deleteProduct(id)`

### Setup & Run
1. Install MySQL and create database: `retail_db`
2. Update `hibernate.cfg.xml` with your MySQL username/password
3. Run with Maven:
```bash
mvn clean compile exec:java -Dexec.mainClass="com.retail.main.Main"
```

### Technologies Used
- Java 17
- Hibernate 6.4.4
- MySQL 8
- Maven
- JPA Annotations
