# Student Grade Manager

A console-based Java application that manages students and their grades in two subjects: Mathematics and Science.

The project demonstrates core Java OOP concepts through a `Student` class and an array of student objects, with features for searching, updating, analyzing, and sorting student records.

## Features

- **Student Registration:** Register students with unique IDs and validated grades.
- **Display All Students:** View all registered students and their academic information.
- **Search by ID:** Find and display a specific student's record.
- **Update Grades:** Modify Mathematics and Science grades with input validation.
- **Highest Average:** Identify the student with the highest average.
- **Passed Students:** Display all students who achieved a passing average.
- **Pass/Fail Statistics:** Calculate the total number of passed and failed students.
- **Sort by Average:** Sort students from highest to lowest average using Merge Sort.

## OOP Concepts

- Classes and Objects
- Encapsulation and Access Modifiers
- Constructors and Constructor Chaining
- `static` and `final` Keywords
- Getters and Setters
- Arrays of Objects
- Methods and Method Reusability

## Validation Rules

- Student IDs must be unique.
- Student count must be a positive number.
- Grades must be between 0 and 100.
- Invalid grades are rejected without changing the previous value.
- A student passes when their average is at least 60.

## Technologies

- Java
- IntelliJ IDEA (or any Java IDE)

## Project Structure

```text
StudentGradeManager/
│
├── src/
│   ├── data/
│   │   └── Student.java
│   │
│   ├── helper/
│   │   └── HelperMethods.java
│   │
│   └── Main.java
│
└── README.md
```

## How to Run

1. Clone the repository.
2. Open the project in your preferred Java IDE.
3. Run `Main.java`.
4. Enter the number of students and register their information.
5. Use the menu to manage student records.

## Sorting Algorithm

The optional sorting feature uses **Merge Sort** to arrange students in descending order based on their average grades, while keeping each student's information together.

---

**Project:** Java OOP – Assignment 4  
**Application:** Student Grade Manager
