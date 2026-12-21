<div align="center">

# Student Management System

**Project Report**

Week 6 Final Project
6-Week Java Development Internship, InternNova

**Submitted by:** Sudharsan M S
**Year:** 2026

</div>

<div style="page-break-after: always;"></div>

## Contents

1. [Introduction](#1-introduction)
2. [Problem Statement](#2-problem-statement)
3. [Objectives](#3-objectives)
4. [System Requirements](#4-system-requirements)
5. [Technologies Used](#5-technologies-used)
6. [System Architecture](#6-system-architecture)
7. [Project Structure](#7-project-structure)
8. [Module Description](#8-module-description)
9. [OOP Concepts Implementation](#9-oop-concepts-implementation)
10. [Collections Framework](#10-collections-framework)
11. [Exception Handling](#11-exception-handling)
12. [File Handling](#12-file-handling)
13. [Multithreading](#13-multithreading)
14. [Application Features](#14-application-features)
15. [Testing and Results](#15-testing-and-results)
16. [Screenshots](#16-screenshots)
17. [Challenges Faced](#17-challenges-faced)
18. [Future Enhancements](#18-future-enhancements)
19. [Conclusion](#19-conclusion)

> Section numbering follows the report outline: the cover page above is item 1; sections 1 to 19 below correspond to items 2 to 20.

## 1. Introduction

The Student Management System is a console-based Java application that manages student records through a numbered menu. It was developed as the Week 6 Final Project of the InternNova 6-Week Java Development Internship and brings together the concepts studied during the programme.

## 2. Problem Statement

Keeping student details on paper or in ad hoc files makes searching, updating and sorting slow and error-prone. A simple program is needed that stores records, lets users manage them through a menu, tolerates invalid input and keeps data between sessions.

## 3. Objectives

- Build a menu-driven application covering add, view, search, update, delete, unique-course listing, sorting and saving.
- Apply object-oriented principles: classes, inheritance, abstraction, interfaces and polymorphism.
- Use `ArrayList`, `HashMap` and `HashSet`.
- Persist data in a text file.
- Handle invalid input gracefully.
- Demonstrate a background thread.

## 4. System Requirements

| Requirement | Specification |
|---|---|
| Operating system | Windows (tested using PowerShell) |
| Software | JDK with `javac` and `java` on PATH |
| Hardware | Any machine capable of running Java |
| Input | Keyboard (console) |

## 5. Technologies Used

| Technology | Use |
|---|---|
| Java | Implementation language |
| Collections Framework | In-memory data handling |
| Java I/O | Text-file persistence |
| `Thread` | Background task |
| PowerShell | Compile and run |
| Git | Version control |

## 6. System Architecture

The application is layered:

```text
+----------------------------+
|  Main (console menu / UI)  |
+-------------+--------------+
              |
+-------------v--------------+        +-------------------------+
| StudentManager (service)   | <----> | AutoSaveThread (threads)|
+-------------+--------------+        +-------------------------+
              |
+-------------v--------------+
| DataStorage (interface)    |
|   implemented by           |
| FileStorage -> students.txt|
+----------------------------+

Model: Person -> Student
```

`Main` handles interaction, `StudentManager` holds the business logic, `DataStorage`/`FileStorage` handle persistence, and the model classes represent data.

## 7. Project Structure

```text
Student-Management-System/
├── data/students.txt
├── docs/
├── screenshots/
└── src/studentmanagement/
    ├── Main.java
    ├── model/       (Person.java, Student.java)
    ├── service/     (StudentManager.java)
    ├── storage/     (DataStorage.java, FileStorage.java)
    └── threads/     (AutoSaveThread.java)
```

## 8. Module Description

| Package | Class | Responsibility |
|---|---|---|
| `studentmanagement` | `Main` | Entry point; displays the menu, reads input, dispatches actions |
| `model` | `Person` | Base class for common person attributes |
| `model` | `Student` | Student record; extends `Person` |
| `service` | `StudentManager` | Add, view, search, update, delete, unique courses, sort |
| `storage` | `DataStorage` | Interface defining the storage contract |
| `storage` | `FileStorage` | Text-file implementation of `DataStorage` |
| `threads` | `AutoSaveThread` | Background thread class |

## 9. OOP Concepts Implementation

| Concept | Implementation |
|---|---|
| Classes and Objects | Each student is a `Student` object managed by `StudentManager` |
| Constructors | Used to initialise `Person` and `Student` objects |
| `this` keyword | Refers to current object's fields in model classes |
| Static members | `static void main` in `Main` |
| Encapsulation | Private fields with accessor methods in model classes |
| Inheritance | `Student` extends `Person` |
| Abstraction | `Person` as a base type and the `DataStorage` interface hide implementation details |
| Overriding and Polymorphism | `Student` and `FileStorage` override inherited/interface methods |
| Interface | `DataStorage` implemented by `FileStorage` |

## 10. Collections Framework

| Collection | Purpose |
|---|---|
| `ArrayList` | Ordered list of students; also used for sorting by marks |
| `HashMap` | Fast lookup of students by ID |
| `HashSet` | Removes duplicates when listing courses |

Sorting by marks produces descending order (see [testing](#15-testing-and-results)).

## 11. Exception Handling

Invalid input is caught so the program does not terminate. Entering `ABC` for a Student ID produced:

```text
Invalid input! Please enter correct data types.
```

and the menu was displayed again. File operations are also part of exception-handled code in the storage layer.

## 12. File Handling

Records are stored in `data/students.txt` by `FileStorage`. As seen in the console output, "Student records saved successfully." appears after adding and updating a student, when option 8 is chosen, and on exit.

## 13. Multithreading

`AutoSaveThread` (package `threads`) runs a background task using the `Thread` API (`start()`, `run()`, `sleep()`). In the recorded run the console showed `Background Task Running: 1` to `5` followed by `Background Task Completed.` while the menu was waiting for input, demonstrating concurrent execution with the main thread.

## 14. Application Features

| Option | Feature |
|---|---|
| 1 | Add Student |
| 2 | View All Students |
| 3 | Search Student by ID |
| 4 | Update Student Details |
| 5 | Delete Student |
| 6 | Display Unique Courses |
| 7 | Sort Students by Marks |
| 8 | Save Records |
| 9 | Exit |

## 15. Testing and Results

12 manual test scenarios were executed; all passed.

| Test | Result |
|---|---|
| View empty records | Passed |
| Add student | Passed |
| Add multiple students | Passed |
| Search existing ID | Passed |
| Search unavailable ID | Passed |
| Update student | Passed |
| Sort by marks | Passed |
| Display unique courses | Passed |
| Invalid ID input | Passed |
| Save records | Passed |
| Exit application | Passed |
| Multithreading | Passed |

Delete Student has no recorded test. Full detail: [TESTING.md](TESTING.md).

## 16. Screenshots

Sorted output (descending by marks):

![Sorted students](../screenshots/11-sort-four-students.png)

Invalid input handling:

![Invalid input](../screenshots/04-sort-and-invalid-input.png)

Multithreading:

![Multithreading](../screenshots/09-multithreading.png)

All screenshots: [SCREENSHOTS.md](SCREENSHOTS.md).

## 17. Challenges Faced

- Structuring the program into packages with separate responsibilities.
- Handling non-numeric input without crashing.
- Compiling multiple packages from the command line; the compile command grew as packages were added (see [screenshot](../screenshots/01-compile-and-run.png)).
- Running a background thread alongside console input, which makes its output interleave with the menu prompt.

## 18. Future Enhancements

- Validation for duplicate IDs and marks range.
- Search by name or course.
- Database storage in place of text files.
- GUI or web front end.
- Automated unit tests.

## 19. Conclusion

The Student Management System demonstrates object-oriented design, collections, file handling, exception handling and multithreading in a complete console application. All manual tests that were recorded passed, and the project meets the Week 6 internship objectives.
