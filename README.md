# Supply Chain Shipment Tracking and Exception Manager

## 1. Project Overview

The Supply Chain Shipment Tracking and Exception Manager is a Java-based application designed to manage customers, orders, shipments, shipment tracking, freight charges, and delivery exceptions.

The application helps track shipment progress, validate shipment activities, calculate freight charges based on weight, and identify delayed shipments.

It uses Java, JDBC, MySQL, and Maven to provide database connectivity and structured application development.

## 2. Objectives

- Manage customer and order information.
- Create shipments and assign carriers.
- Link multiple orders with shipments.
- Record shipment scan events.
- Track shipment status.
- Calculate freight charges based on weight.
- Automatically identify delayed shipments.
- Open and resolve shipment exceptions.
- Generate shipment and delivery reports.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java 25 | Application development |
| MySQL | Database management |
| JDBC | Database connectivity |
| Maven | Dependency and build management |
| JUnit 5 | Unit testing |
| IntelliJ IDEA | Development environment |

## 4. Project Structure

```text
SupplyChainManager/
│
├── database/
│   ├── schema.sql
│   ├── sample_data.sql
│   ├── procedures.sql
│   ├── reports.sql
│   ├── views.sql
│   └── transactions.sql
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/hexaware/
│   │   │       ├── model/
│   │   │       ├── dao/
│   │   │       ├── service/
│   │   │       │   └── impl/
│   │   │       ├── exception/
│   │   │       ├── util/
│   │   │       └── main/
│   │   │
│   │   └── resources/
│   │       └── db.properties
│   │
│   └── test/
│       └── java/
│           ├── CustomerServiceTest.java
│           ├── OrderServiceTest.java
│           └── ShipmentServiceTest.java
│
├── pom.xml
└── README.md
```

## 5. Database Setup

### Step 1: Create the database

```sql
CREATE DATABASE supply_chain_db;
```

### Step 2: Select the database

```sql
USE supply_chain_db;
```

### Step 3: Execute SQL scripts

Execute the scripts in the following order:

1. `schema.sql`
2. `sample_data.sql`
3. `procedures.sql`
4. `views.sql`
5. `reports.sql`
6. `transactions.sql`

### Step 4: Configure database connection

Update `src/main/resources/db.properties` with your local MySQL credentials.

```properties
db.url=jdbc:mysql://localhost:3306/supply_chain_db
db.username=root
db.password=YOUR_MYSQL_PASSWORD
```

**Note:** Do not upload your actual database password to GitHub.

## 6. Functional Requirements

### FR1 – Customer and Order Management
- Add and retrieve customer details.
- Create and retrieve orders.
- Store order weight and fragile status.

### FR2 – Shipment Management
- Create shipments.
- Assign carriers.
- Select origin and destination hubs.
- Link orders with shipments.

### FR3 – Shipment Tracking
- Record shipment scan events.
- Retrieve shipment tracking history.
- Update shipment status.

### FR4 – Freight Charge Calculation
- Calculate freight charges based on total shipment weight.
- Store and retrieve freight charge details.

### FR5 – Exception Management
- Identify delayed shipments.
- Automatically create delay exceptions.
- View and resolve exception records.

## 7. Business Rules

- **BR1:** Shipment scans must follow the valid sequence: Created → InTransit → OutForDelivery → Delivered.
- **BR2:** A shipment delayed by more than 24 hours beyond its estimated delivery time must trigger an exception.
- **BR3:** Fragile orders must be assigned only to fragile-certified carriers.
- **BR4:** Delivered shipments cannot be modified.

## 8. Reports

The application supports the following reports:

- **R1:** On-time delivery percentage per carrier.
- **R2:** Average transit time per route.
- **R3:** Exception cases grouped by exception type.

## 9. Testing

JUnit 5 is used for unit testing.

| Test Class | Tests |
|---|---:|
| CustomerServiceTest | 5 |
| OrderServiceTest | 7 |
| ShipmentServiceTest | 3 |
| **Total** | **15** |

### Test Results

- Total tests: 15
- Passed: 15
- Failed: 0
- Errors: 0
- Skipped: 0

## 10. Build and Execution

### Build the project

```bash
mvn clean package
```

### Run the application

Open the project in IntelliJ IDEA and run:

`com.hexaware.main.Main`

Ensure MySQL is running and the database connection properties are configured correctly.

## 11. Project Outcome

The project provides a menu-driven shipment management system with database integration, transaction handling, shipment tracking, freight calculation, exception management, and reporting.

It demonstrates object-oriented programming, JDBC, SQL, layered architecture, exception handling, and unit testing using Java and MySQL.

---

**Project:** Supply Chain Shipment Tracking and Exception Manager   
**Language:** Java  
**Database:** MySQL