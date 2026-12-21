# Student Management System

A console-based Java application for managing student records, built as the **Week 6 Final Project** of the 6-Week Java Development Internship at **InternNova**.

**Author:** Sudharsan M S

## Table of Contents

- [Overview](#overview)
- [Internship Context](#internship-context)
- [Objectives](#objectives)
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Java Concepts Demonstrated](#java-concepts-demonstrated)
- [Project Structure](#project-structure)
- [Application Workflow](#application-workflow)
- [Installation Requirements](#installation-requirements)
- [Compile and Run (Windows PowerShell)](#compile-and-run-windows-powershell)
- [Sample Console Output](#sample-console-output)
- [Screenshots](#screenshots)
- [Data Storage](#data-storage)
- [Testing Summary](#testing-summary)
- [Future Enhancements](#future-enhancements)
- [Conclusion](#conclusion)

## Overview

The Student Management System lets a user add, view, search, update, delete, sort and save student records from a text menu. Records are persisted to a plain text file so they remain available between runs. The project is organised into packages (`model`, `service`, `storage`, `threads`) to keep responsibilities separate.

## Internship Context

| Item | Detail |
|---|---|
| Programme | 6-Week Java Development Internship |
| Organisation | InternNova |
| Deliverable | Week 6 Final Project |

## Objectives

- Apply core Java and object-oriented programming concepts in one complete application.
- Use the Collections Framework to store and process records.
- Persist data using text-file handling.
- Handle invalid user input with exception handling.
- Demonstrate basic multithreading.
- Document the project clearly for evaluation.

## Features

| # | Menu Option | Description |
|---|---|---|
| 1 | Add Student | Enter ID, name, age, course and marks to create a record |
| 2 | View All Students | List all stored records (shows a message when empty) |
| 3 | Search Student | Find a student by ID |
| 4 | Update Student | Replace name, age, course and marks of an existing student |
| 5 | Delete Student | Remove a student record |
| 6 | Display Unique Courses | List each course name once |
| 7 | Sort Students by Marks | Display records in descending order of marks |
| 8 | Save Records | Write records to the text file |
| 9 | Exit | Save and close the application |

## Technologies Used

| Technology | Purpose |
|---|---|
| Java (JDK) | Application language |
| Java Collections Framework | `ArrayList`, `HashMap`, `HashSet` |
| `java.io` text-file handling | Persistent storage |
| `Thread` API | Background task |
| Windows PowerShell, `javac`, `java` | Build and run |
| Git | Version control |

## Java Concepts Demonstrated

| Concept | Where it is used | Brief explanation |
|---|---|---|
| Classes and Objects | `Person`, `Student`, `StudentManager` | Classes define structure; objects hold student data at runtime |
| Constructors | `Student`, `Person` | Initialise an object when it is created |
| `this` keyword | Model classes | Distinguishes fields from constructor/method parameters |
| Static members | `Main` (`main` method) | Members belonging to the class rather than an instance |
| Encapsulation | `Person`, `Student` | Private fields accessed through getters/setters |
| Inheritance | `Student` extends `Person` | Reuses common attributes from the parent class |
| Abstraction | `Person`, `DataStorage` | Exposes what an object does while hiding details |
| Method Overriding and Polymorphism | `Student`, `FileStorage` | Subclasses supply their own behaviour for inherited methods |
| Interface | `DataStorage` implemented by `FileStorage` | Defines a storage contract |
| Exception Handling | `Main`, `FileStorage` | Handles invalid input and file errors |
| ArrayList | `StudentManager` | Ordered list of students |
| HashMap | `StudentManager` | Lookup by student ID |
| HashSet | `StudentManager` | Unique course names |
| File Handling | `FileStorage` -> `data/students.txt` | Reads and writes records as text |
| Multithreading | `AutoSaveThread` | `Thread`, `start()`, `run()`, `sleep()` for a background task |

See [docs/PROJECT_REPORT.md](docs/PROJECT_REPORT.md) for a detailed discussion.

## Project Structure

```text
Student-Management-System/
├── CONTRIBUTING.md
├── LICENSE
├── README.md
├── data/
│   └── students.txt
├── docs/
│   ├── GIT_WORKFLOW.md
│   ├── PROJECT_REPORT.md
│   ├── SCREENSHOTS.md
│   └── TESTING.md
├── screenshots/
│   └── (console screenshots)
└── src/
    └── studentmanagement/
        ├── Main.java
        ├── model/
        │   ├── Person.java
        │   └── Student.java
        ├── service/
        │   └── StudentManager.java
        ├── storage/
        │   ├── DataStorage.java
        │   └── FileStorage.java
        └── threads/
            └── AutoSaveThread.java
```

## Application Workflow

```text
Start -> Load/initialise records -> Display main menu
      -> Read choice -> Run selected operation -> Return to menu
      -> Choice 9 -> Save records -> Exit
```

1. `Main` shows the menu and reads the user's choice.
2. `StudentManager` performs the operation on the in-memory collections.
3. `FileStorage` (via the `DataStorage` interface) writes records to `data/students.txt`.
4. Invalid input (for example letters in a numeric field) is caught and reported, and the menu is shown again.

## Installation Requirements

- Java Development Kit (JDK) installed, with `javac` and `java` available on the PATH.
- Windows PowerShell (or any terminal; commands below are for PowerShell).

Verify with:

```powershell
java -version
javac -version
```

## Compile and Run (Windows PowerShell)

Run from the `Student-Management-System` folder:

```powershell
javac -d out src/studentmanagement/model/*.java src/studentmanagement/storage/*.java src/studentmanagement/service/*.java src/studentmanagement/threads/*.java src/studentmanagement/Main.java

java -cp out studentmanagement.Main
```

## Sample Console Output

Taken from an actual run:

```text
STUDENT MANAGEMENT SYSTEM

========== MAIN MENU ==========
1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Display Unique Courses
7. Sort Students by Marks
8. Save Records
9. Exit
===============================
Enter your choice: 2
No student records available.

Enter your choice: 1
Enter Student ID: 101
Enter Student Name: RAMKUMAR
Enter Age: 19
Enter Course: CSE
Enter Marks: 59
Student added successfully!
Student records saved successfully.
```

## Screenshots

| Add Student | Sort by Marks | Invalid Input |
|---|---|---|
| ![Add student](screenshots/02-startup-empty-and-add-101.png) | ![Sort](screenshots/11-sort-four-students.png) | ![Invalid input](screenshots/04-sort-and-invalid-input.png) |

The full indexed set is in [docs/SCREENSHOTS.md](docs/SCREENSHOTS.md).

## Data Storage

Records are stored in `data/students.txt`, a plain text file handled by `FileStorage`. Records are saved after add and update operations, when **Save Records** is chosen, and on exit, as shown in the console output.

## Testing Summary

Manual testing covered 12 scenarios (empty records, add, search, update, sort, unique courses, invalid input, save, exit and multithreading). All 12 passed. Details: [docs/TESTING.md](docs/TESTING.md).

## Future Enhancements

- Input validation (duplicate IDs, marks range, empty fields).
- Search by name or course.
- Database storage (for example JDBC) in place of a text file.
- Graphical or web interface.
- Automated unit tests.

## Conclusion

The project combines object-oriented design, collections, file handling, exception handling and multithreading in a working console application, completing the InternNova Java Development Internship.

## Documentation

- [Project Report](docs/PROJECT_REPORT.md)
- [Testing](docs/TESTING.md)
- [Screenshots](docs/SCREENSHOTS.md)
- [Git Workflow](docs/GIT_WORKFLOW.md)
- [Contributing](CONTRIBUTING.md)
- [License](LICENSE)
