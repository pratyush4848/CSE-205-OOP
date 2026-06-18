# Java Core Concepts – Practice Set Solutions

## Overview

This repository contains solutions for 15 scenario-based Java programming challenges covering core Object-Oriented Programming (OOP) and Java concepts.

## Topics Covered

### 1. Smart Warehouse

**Concepts:** Inheritance, Abstract Classes, Interfaces

* Create an abstract `StorageUnit` class.
* Create a `Refrigerated` interface.
* Implement both using a `ColdBox` class.

---

### 2. Student Grade Filter

**Concepts:** ArrayList, Loops, Conditionals

* Store exam scores in an ArrayList.
* Print:

  * Distinction (90+)
  * Pass (40–89)
  * Fail (<40)

---

### 3. Invalid Age Protector

**Concepts:** Custom Exceptions, Exception Handling

* Create `InvalidAgeException`.
* Throw exception when age is below 18.
* Handle exception using try-catch.

---

### 4. Daily Sales Log

**Concepts:** Arrays, File Handling

* Store weekly sales in a double array.
* Write sales data to `weekly_sales.txt`.

---

### 5. Device Manager

**Concepts:** Polymorphism, Abstract Methods

* Create abstract `ElectronicDevice`.
* Implement subclasses `Printer` and `Scanner`.
* Store objects in an array and call `powerOn()`.

---

### 6. Duplicate Finder

**Concepts:** ArrayList, Nested Loops

* Detect duplicate names in a guest list.
* Print all duplicate entries.

---

### 7. Safe Math Calculator

**Concepts:** Exception Handling, Scanner

* Accept two integers from the user.
* Handle:

  * ArithmeticException
  * InputMismatchException

---

### 8. Product Inventory

**Concepts:** Interfaces, Arrays

* Create `Discountable` interface.
* Implement using `Electronics` class.
* Apply discounts to all products in inventory.

---

### 9. Log File Reader

**Concepts:** File Reading, ArrayList

* Read data from `server.log`.
* Store lines containing `"ERROR"` into an ArrayList.

---

### 10. ATM Simulation

**Concepts:** Encapsulation

* Create a `BankAccount` class.
* Keep balance private.
* Implement secure withdrawal logic.

---

### 11. Vehicle Fleet

**Concepts:** Inheritance, Method Overriding

* Create a `Vehicle` superclass.
* Implement `Bike` and `Bus`.
* Calculate rental fees polymorphically.

---

### 12. Survey Analyzer

**Concepts:** Arrays, Loops

* Analyze survey ratings (1–5).
* Use a frequency array to count responses.

---

### 13. Library System

**Concepts:** Interfaces

* Create a `Searchable` interface.
* Implement search functionality for:

  * EBook
  * PhysicalBook

---

### 14. Config Loader

**Concepts:** File Handling, Exception Handling

* Load `config.txt`.
* If file is missing:

  * Catch FileNotFoundException
  * Create a default configuration file.

---

### 15. Employee Payroll

**Concepts:** Inheritance, ArrayList, File I/O

* Create Employee hierarchy.
* Calculate employee pay.
* Export payroll information to `payroll_report.txt`.
