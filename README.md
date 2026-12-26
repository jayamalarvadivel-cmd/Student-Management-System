# Student Management System

## Project Description
The Student Management System is a Java-based application
used to manage student information efficiently.

It allows users to add, view, search, update, and delete
student records.

## Features
- Add new student details
- View all student records
- Search students using Student ID
- Update student information
- Delete student records
- Validate student ID, name, department, and email
- Automated testing using GitHub Actions

## Technologies Used
- Java
- Object-Oriented Programming
- Java Collections (ArrayList)
- Exception Handling
- GitHub
- GitHub Actions

## Project Structure
Student-Management-System/
- src/
  - Main.java
  - Student.java
  - StudentManager.java
  - StudentManagerTest.java
- .github/
  - workflows/
    - java.yml
- README.md

## How It Works
The application provides a menu-driven interface.
Users can select an operation and manage student records.

## Testing
The project includes tests for:
- Adding students
- Duplicate student IDs
- Searching students
- Updating students
- Deleting students
- Invalid student IDs
- Empty student names
- Invalid email addresses

## Build Automation
GitHub Actions automatically compiles the Java files
and runs the student management tests.

## Storage
Student records are currently stored in memory using
ArrayList. Records are not permanently saved.

## Author
Student Developer
