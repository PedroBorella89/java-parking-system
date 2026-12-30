# Parking System

English | [Português](README.pt-BR.md)

## Project Overview

A parking management system developed in Java with a
console-based interface.

The project was developed to practice object-oriented
programming concepts, business rules, date and time
manipulation, exception handling, and code organization.

## Features

- Vehicle registration.
- Listing of parked vehicles.
- Duplicate license plate validation.
- Vehicle entry time registration.
- Parking duration calculation.
- Parking fee calculation.
- Payment simulation and vehicle checkout.
- Total revenue tracking.
- Input validation and exception handling.

## Parking Rates

- First hour or fraction thereof: $10.00.
- Each additional hour or fraction thereof: $5.00.
- Minimum fee: $10.00.

| Parking Duration | Fee |
|------------------|-----|
| 00h 30m | $10.00 |
| 01h 00m | $10.00 |
| 01h 01m | $15.00 |
| 02h 00m | $15.00 |
| 02h 01m | $20.00 |

## Technologies

- Java 21
- Java Standard Library
- Git
- GitHub

## Project Structure

```text
src/
├── application/
│   └── Program.java
├── entities/
│   ├── ParkingLot.java
│   └── Vehicle.java
└── exceptions/
    └── DomainException.java
```

- `Program`: user interface and application flow control.
- `Vehicle`: representation of parked vehicles.
- `ParkingLot`: vehicle management and business rules.
- `DomainException`: custom exception for business rule violations.

## How to Run

### Prerequisites

- Java Development Kit (JDK) 21.
- Git.

### Clone the repository

```bash
git clone https://github.com/PedroBorella89/java-parking-system.git
cd java-parking-system
```

### Run using an IDE

1. Open the project in a Java-compatible IDE.
2. Configure JDK 21.
3. Run the `Program.java` class located in the `application` package.

### Run using the terminal

```bash
javac -d out -sourcepath src src/application/Program.java
java -cp out application.Program
```

## Usage Example

```text
===== PARKING SYSTEM =====

1 - Register vehicle
2 - List parked vehicles
3 - Vehicle checkout
4 - Show total revenue
0 - Exit
```

Example of a parking fee for a vehicle parked for
1 hour and 1 minute:

```text
Parking duration: 01h 01m
Parking fee: $15.00

Confirm payment (Y/N): y

Payment confirmed successfully!
```

## Concepts Applied

- Object-oriented programming (OOP).
- Encapsulation.
- Classes, objects, and constructors.
- Methods, parameters, and return types.
- Collections (`List` and `ArrayList`).
- Conditional statements and loops.
- Date and time manipulation using the `java.time` API.
- Custom exception handling.
- Constants and access modifiers.
- Separation of responsibilities.
- Code refactoring.
- Version control with Git.

## Testing

The project was validated through manual functional,
boundary value, and regression testing.

All 26 test scenarios in the final regression testing
phase were completed successfully.

## Current Limitations

- Console-based interface only.
- Data stored in memory, without persistence.
- Exit time entered manually for simulation purposes.
- Simulated payments, without financial integration.