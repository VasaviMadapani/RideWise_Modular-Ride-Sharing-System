# 🚗 RideWise – Modular Ride Sharing System

A **scalable, extensible ride-sharing backend system** built using **Core Java**, designed with **SOLID principles**, **clean architecture**, and **Strategy Design Pattern**.

This project simulates a simplified version of platforms like **Uber/Ola**, focusing on **Low-Level Design (LLD)**, **code maintainability**, and **extensibility**.

***

# 📌 Table of Contents

*   \#overview
*   \#features
*   \#architecture--design
*   \#project-structure
*   \#tech-stack
*   \#how-to-run
*   \#sample-workflow
*   \#solid-principles-applied
*   \#design-patterns-used
*   \#future-enhancements
*   \#author

***

# 📖 Overview

RideWise is a **console-based modular ride booking system** that:

*   Manages riders and drivers
*   Matches drivers using configurable strategies
*   Calculates fare using pluggable pricing algorithms
*   Tracks ride lifecycle from request to completion

The system is designed to be:
✅ Easily extendable  
✅ Easy to maintain  
✅ Cleanly structured

***

# ✅ Features

### 👤 Rider Management

*   Register new riders
*   Retrieve rider details

### 🚘 Driver Management

*   Register drivers
*   Track driver availability
*   View available drivers

### 🚖 Ride Booking

*   Request a ride
*   Auto-assign driver using strategy
*   Track ride status:
    *   `REQUESTED`
    *   `ASSIGNED`
    *   `COMPLETED`
    *   `CANCELLED`

### 💰 Fare Calculation

*   Dynamic pricing using strategies:
    *   Default pricing
    *   Peak hour pricing

### 🔄 Strategy-Based System

*   Change matching logic without touching service layer
*   Swap pricing algorithms easily

***

# 🏗 Architecture & Design

The project follows a **layered architecture**:

    Presentation Layer → Console (Main.java)
    Service Layer      → Business Logic
    Strategy Layer     → Dynamic Behaviors
    Model Layer        → Entities

***

# 📂 Project Structure

    ridewise/
    |
    ├── model/                  # Core Entities
    │   ├── Rider.java
    │   ├── Driver.java
    │   ├── Ride.java
    │   ├── FareReceipt.java
    │   └── enums/
    │       ├── RideStatus.java
    │       └── VehicleType.java
    |
    ├── strategy/               # Strategy Interfaces & Implementations
    │   ├── RideMatchingStrategy.java
    │   ├── NearestDriverStrategy.java
    │   ├── LeastActiveDriverStrategy.java
    │   ├── FareStrategy.java
    │   ├── DefaultFareStrategy.java
    │   └── PeakHourFareStrategy.java
    |
    ├── service/                # Business Logic Layer
    │   ├── RiderService.java
    │   ├── DriverService.java
    │   └── RideService.java
    |
    └── Main.java               # Entry point (Console UI)

***

# 🛠 Tech Stack

| Technology       | Purpose                   |
| ---------------- | ------------------------- |
| Java             | Core programming language |
| IntelliJ         | IDE                       |
| OOP              | Object-Oriented Design    |
| Strategy Pattern | Runtime behavior changes  |
| SOLID Principles | Clean architecture        |

***

# ▶️ How to Run

### ✅ Prerequisites

*   Java 8+
*   IntelliJ IDEA (recommended)

### ✅ Steps

1.  Clone the repository:

```bash
git clone https://github.com/vasavimadapani/ridewise.git
```

2.  Open in IntelliJ

3.  Navigate to:

<!---->

    Main.java

4.  Run the application

***

# 🔄 Sample Workflow

    1. Add Rider
    2. Add Driver
    3. View Available Drivers
    4. Request Ride
    5. Complete Ride
    6. View Rides

### Example Flow:

    Add Rider → R1
    Add Driver → D1

    Request Ride:
    Rider R1 → Distance 10 km

    → Driver assigned automatically
    → Fare calculated

    Complete Ride:
    → Receipt generated

***

# ✅ SOLID Principles Applied

### 1. Single Responsibility Principle (SRP)

*   `RideService` → handles rides only
*   `DriverService` → handles drivers
*   `FareStrategy` → handles fare logic

***

### 2. Open/Closed Principle (OCP)

*   Add new:
    *   Fare strategy ✅
    *   Matching logic ✅  
        WITHOUT modifying existing code

***

### 3. Liskov Substitution Principle (LSP)

*   Any `FareStrategy` can replace another without breaking logic

***

### 4. Interface Segregation Principle (ISP)

*   Small interfaces:
    *   `RideMatchingStrategy`
    *   `FareStrategy`

***

### 5. Dependency Inversion Principle (DIP)

*   `RideService` depends on:
    RideMatchingStrategy (interface)
    FareStrategy (interface)

NOT concrete classes

***

# 🧠 Design Patterns Used

## ✅ Strategy Pattern

Used for:

### 1. Driver Matching

```java
RideMatchingStrategy
```

*   Nearest Driver
*   Least Active Driver

### 2. Fare Calculation

```java
FareStrategy
```

*   Default Fare
*   Peak Hour Fare

***

## ✅ Composition Over Inheritance

Strategies are **injected via constructor**, making system flexible.

***

# 💡 Future Enhancements

This project can be upgraded into a **full production system**:

### 🔥 High Impact Features

*   ✅ Click Analytics Dashboard
*   ✅ Driver rating system
*   ✅ Surge pricing (dynamic pricing)
*   ✅ Location-based matching (GPS logic)
*   ✅ Ride history & reports
*   ✅ Multi-vehicle support
*   ✅ REST APIs (Spring Boot)
*   ✅ Database integration (PostgreSQL/Neon)
*   ✅ Authentication (JWT / Clerk)

***

# 📌 Why This Project Matters

✔ Real-world system design (Uber-like)  
✔ Strong LLD + Architecture understanding  
✔ Backend-focused (highly valuable)  
✔ Demonstrates clean coding practices  
✔ Easily extensible for full stack

***

# 👩‍💻 Author

**Vasavi Madapani**

***

# ⭐ Final Note

This project is not just a demo — it is a **solid foundation for building scalable backend systems**.

***
## ✅ Recent Update

- Improved documentation clarity
- Added better feature explanation
- Enhanced readability for recruiters
