# Student Management System

A beginner-friendly console application written in Java 17+ for managing student academic records. It uses CSV files for persistent local storage and requires no external libraries or database.

## Project Overview

The application provides an interactive menu for adding, viewing, searching, updating, deleting, and analyzing student records. Records are automatically saved in `data/students.csv` and loaded again when the application starts.

## Objectives

- Practice object-oriented programming in Java.
- Demonstrate practical CSV file handling.
- Use collections and exception handling.
- Build a clean console application that is easy to explain and maintain.

## Features

- Add and validate students
- Prevent duplicate student IDs
- View a formatted student table
- Search for a student by ID
- Update student information
- Confirm before deleting a student
- Calculate grade and percentage
- View total, average, highest, and lowest marks
- Load and save records automatically
- Safely handle invalid input and malformed CSV lines

## Technologies Used

- Java 17 or later
- Core Java
- ArrayList and Collections API
- Scanner
- Java I/O and NIO file APIs
- CSV file storage

## Java Concepts Demonstrated

- Classes and objects
- Encapsulation and private fields
- Constructors and getters/setters
- Method design and responsibility separation
- `ArrayList` and streams
- `try/catch` exception handling
- File reading and writing
- Input validation
- Menu-driven control flow
- Atomic-like temporary CSV file replacement

## Project Folder Structure

```text
Student Management System/
├── src/
│   ├── Main.java
│   ├── Student.java
│   ├── StudentService.java
│   ├── FileHandler.java
│   └── StudentManagementSystem.java
├── data/
│   └── students.csv
├── test/
├── screenshots/
├── README.md
└── .gitignore
```

## Class Responsibilities

- `Main.java` — application entry point.
- `Student.java` — represents a student and stores academic information.
- `StudentService.java` — manages add, search, update, delete, and statistics operations.
- `FileHandler.java` — loads and saves CSV records and handles file errors.
- `StudentManagementSystem.java` — displays the menu and handles validated user input.

## Installation Requirements

- JDK 17 or later
- A terminal or VS Code integrated terminal
- No third-party dependencies

Verify Java:

```powershell
java -version
javac -version
```

## Compile and Run

Open a terminal at the project folder, then run:

```powershell
javac -d out src\*.java
java -cp out Main
```

If your Java files are already inside the package structure instead of the default package, compile and run with package names instead.

From the project root, the CSV file is stored at:

```text
data/students.csv
```

## Grading Scale

| Marks | Grade |
|---:|:---:|
| 90-100 | A+ |
| 80-89.99 | A |
| 70-79.99 | B |
| 60-69.99 | C |
| 50-59.99 | D |
| 0-49.99 | F |

## Sample Application Output

```text
========================================
      STUDENT MANAGEMENT SYSTEM
========================================
1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Academic Performance
7. Student Statistics
8. Exit
========================================
Enter your choice: 2

ID       Name                 Course               Email                        Marks
------------------------------------------------------------------------------------------
101      Aarav Sharma         Computer Science     aarav.sharma@example.com     88.50
102      Diya Patel           Information Technology diya.patel@example.com       92.00
103      Karan Singh          Computer Science     karan.singh@example.com       76.25
```

## Screenshots

Add real application screenshots to the `screenshots/` directory. Suggested screenshots:

1. Main menu
2. Add student
3. Student table
4. Search result
5. Update result
6. Delete confirmation
7. Academic performance
8. Statistics

Do not add screenshots until the application has been run and a real image has been captured.

## Testing Checklist

- Add a student successfully.
- Try an existing ID and confirm duplicate rejection.
- View all student records.
- Search for an existing and nonexistent ID.
- Update an existing student's details.
- Cancel and confirm a delete operation.
- Enter text and out-of-range values for marks.
- Start with an empty CSV and verify the empty-record message.
- Restart the application and verify saved data is loaded.
- Add a malformed row to the CSV temporarily and verify it is skipped safely.

## Data Format

`data/students.csv` uses this structure:

```csv
id,name,course,email,marks
```

Values containing commas or quotes are escaped automatically by `FileHandler`.

## Project Description

A Java 17 console-based Student Management System using object-oriented principles, collections, input validation, exception handling, and CSV persistence. It supports CRUD operations, academic grading, and student statistics without external libraries.

## Future Enhancements

- Unit tests with JUnit
- Password-protected admin mode
- Multiple subject marks and GPA calculation
- Sorting and filtering records
- Export to PDF or Excel
- Migration to a database in a later version
- A graphical interface

## Author

Computer Science Engineering student project for portfolio and technical interview preparation.

## Problem Statement

Academic records are often scattered across manual registers or files that are difficult to update and search. This project provides a single menu-driven application for adding, viewing, searching, updating, deleting, grading, and analyzing student records while storing the data in a simple CSV file.

## Verified Project Status

The project has been compiled and tested with Microsoft OpenJDK 17. A total of 15 basic no-dependency smoke tests passed. The checks covered empty records, add, duplicate ID prevention, search, update, invalid marks, invalid email, CSV persistence after creating a new service instance, grades, statistics, and delete.

The console application was also run as an interactive process and verified for student viewing, nonexistent student search, statistics, and exit behavior.
