# Student Management System — Java

A console-based Java application for managing student records with full CRUD operations,
statistics, and sorting. Features a styled terminal UI with color output.

---

## Features

- Add student (auto-incremented ID, auto-calculated grade)
- View all students in a formatted table
- Search by ID or partial name
- Update name and/or marks with confirmation
- Delete student with confirmation prompt
- Statistics: average, top/lowest student, pass/fail count
- Sort by name (A–Z) or marks (high to low)
- Input validation throughout

---

## Grade Scale

| Marks   | Grade |
|---------|-------|
| 90–100  | A+    |
| 80–89   | A     |
| 70–79   | B     |
| 60–69   | C     |
| 50–59   | D     |
| 0–49    | F     |

---

## Project Structure

```
StudentManagementSystem/
├── src/
│   ├── Student.java                  # Student model class
│   ├── StudentManager.java           # Business logic & data layer
│   └── StudentManagementSystem.java  # Main application (UI + menu)
└── README.md
```

---

## How to Compile and Run

### Prerequisites
- Java JDK 11 or higher

### Compile
```bash
cd src
javac Student.java StudentManager.java StudentManagementSystem.java
```

### Run
```bash
java StudentManagementSystem
```

### One-liner (from project root)
```bash
cd src && javac *.java && java StudentManagementSystem
```

---

## Concepts Demonstrated

- Object-Oriented Programming (classes, encapsulation, methods)
- ArrayList and Java Streams (filter, sort, map)
- CRUD operations
- Input validation and error handling
- Modular code structure (model / manager / UI separation)
- ANSI terminal colors for enhanced console UI
