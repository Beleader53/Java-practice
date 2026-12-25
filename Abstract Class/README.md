# Java Vehicle Management System

## Overview
A simple Java console-based Vehicle Management System built to practice Object-Oriented Programming (OOP) concepts, particularly abstraction, inheritance, interfaces, and polymorphism.

## Features
- **Abstraction:** Uses an abstract `Vehicle` class to define common vehicle properties and behavior.
- **Inheritance:** Implements `Car`, `Motorcycle`, and `Truck` as subclasses of `Vehicle`.
- **Interfaces:** Uses `Maintainable` and `Insurable` interfaces to define common vehicle behaviors.
- **Method Overriding:** Each vehicle provides its own implementation of `start()`, `service()`, and `calculateInsurance()`.
- **Runtime Polymorphism:** Uses a `Vehicle` array to store different vehicle objects and execute their overridden methods.

## Project Structure

```text
VehicleManagementSystem/
│
├── Vehicle.java
├── Maintainable.java
├── Insurable.java
├── Car.java
├── Motorcycle.java
├── Truck.java
└── Main.java
```

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- Java Interfaces and Abstract Classes

## How to Run

1. Clone this repository:
   ```bash
   git clone YOUR_REPOSITORY_URL
   ```
2. Navigate to the project directory.
3. Compile the Java files:
   ```bash
   javac *.java
   ```
4. Run the program:
   ```bash
   java Main
   ```

## Concepts Practiced
- Abstract classes and abstract methods
- Interface implementation
- Multiple interface implementation
- Inheritance using `extends`
- Method overriding using `@Override`
- Runtime polymorphism
- Superclass and interface references

## Learning Objective
The goal of this project was to strengthen my understanding of Java abstraction and interfaces by building a small system that demonstrates how different vehicle types can share common behavior while maintaining their own implementations.

---

**Project Status:** Completed  
**Language:** Java
