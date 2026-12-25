# X Day 5 – University Management System

## 📌 Overview
A simple Java console-based University Management System built to practice Object-Oriented Programming (OOP), particularly **Inheritance, Method Overriding, Encapsulation, and Constructor Chaining**.

The project demonstrates how multiple classes can share common properties and methods through inheritance while maintaining their own specific attributes and behaviors.

## 🛠️ Concepts Practiced

- **Inheritance:** Used `extends` to create `Student` and `Teacher` subclasses from `Person`.
- **Encapsulation:** Used private fields and getter methods to control access to data.
- **Method Overriding:** Used `@Override` to provide specialized implementations of `displayInfo()`.
- **Constructor Chaining:** Used `super(name, age)` to initialize inherited fields through the parent constructor.
- **Code Reusability:** Reused the parent's `displayInfo()` implementation using `super.displayInfo()`.
- **Data Validation:** Implemented GPA and salary validation.

## 📂 Project Structure

```text
UniversityManagement/
├── Person.java
├── Student.java
├── Teacher.java
└── Main.java
```

## ⚙️ Features

- Create Student objects with names, ages, student IDs, and GPAs.
- Create Teacher objects with names, ages, subjects, and salaries.
- Display personal and role-specific information.
- Validate GPA values (0.0–4.0).
- Validate salary values.

## ▶️ How to Run

1. Clone the repository.
2. Navigate to the project directory.
3. Compile the Java files:

```bash
javac *.java
```

4. Run the program:

```bash
java Main
```

## 🎯 Learning Objective

The main objective was to understand how inheritance reduces code duplication and how subclasses can extend or modify the behavior of their parent classes.

## 📚 Learning Progress

**X Day 5 – Completed**

Next: X Day 6 – Polymorphism.
