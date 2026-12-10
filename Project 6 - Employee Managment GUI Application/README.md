<<<<<<< HEAD
# Employee Management System

A desktop Employee Management System built with **Java Swing**. It lets an administrator log in, manage departments, add and update employees (full-time and part-time), and view everyone in a table. All data is stored in plain-text CSV files, so no database is required.

This project was built as part of Lab 6 / Homework.

---

## Table of Contents

- [Features](#features)
- [Download and Run (Windows)](#download-and-run-windows)
- [Run from Source](#run-from-source)
- [Login Credentials](#login-credentials)
- [Data Files](#data-files)
- [Employee Types and Salary](#employee-types-and-salary)
- [Validation Rules](#validation-rules)
- [Project Structure](#project-structure)
- [Known Limitations](#known-limitations)

---

## Features

- **Login screen** with a custom background and an exit confirmation dialog
- **Dashboard** with quick access to every section of the app
- **Add Employee** for full-time or part-time staff
- **View Employees** in a table, with a refresh button
- **Search / Update Employee** by employee ID, then edit any field
- **Manage Departments** to search a department by ID and rename it
- **Persistent storage** in CSV text files, loaded at startup and saved after every change
- **Input validation** with clear error dialogs
- **Log out** that returns you to the login screen

---

## Download and Run (Windows)

A ready-to-run Windows build is provided so you don't need to compile anything:

**`Lab6HW-v1.0.0-Windows-x64.zip`**

1. Download `Lab6HW-v1.0.0-Windows-x64.zip` (from the repository's **Releases** page or the file list).
2. Extract the zip to any folder.
3. Double-click the `.exe` inside to launch the program.
4. Log in with the credentials listed [below](#login-credentials).

> The app creates a `data/` folder next to where it is launched. Keep the extracted files together in one folder so your saved data stays in the same place. If the program doesn't start, make sure Java is installed on your machine.

---

## Run from Source

### Requirements

- **JDK 16 or newer** (the code uses pattern matching for `instanceof`)

### Steps

All source files are in the `BackEnd` package, and the images are loaded as classpath resources, so they must be copied next to the compiled classes.

```bash
# 1. Compile
javac -d out BackEnd/*.java

# 2. Copy the images into the compiled package folder
cp BackEnd/*.png out/BackEnd/

# 3. Run
java -cp out BackEnd.Main
```

On Windows (Command Prompt), use `copy BackEnd\*.png out\BackEnd\` for step 2.

Alternatively, open the project in an IDE (IntelliJ IDEA, Eclipse, VS Code, NetBeans) and run `Main.java`. Make sure `BackG.png` and `loginpage.png` are on the classpath inside the `BackEnd` package.

---

## Login Credentials

| Username | Password   |
|----------|------------|
| `admin`  | `admin123` |

These credentials are hardcoded in `AuthService.java`.

---

## Data Files

The program stores its data in a `data/` folder, which is created automatically on first run:

| File                  | Contents    |
|-----------------------|-------------|
| `data/departments.txt` | Departments |
| `data/employees.txt`   | Employees   |

### Important: create your departments first

The current interface lets you **search and rename** departments, but not create them. Departments are read from `data/departments.txt`, and the **Add Employee** screen needs at least one department to choose from. Before adding employees, create `data/departments.txt` with one department per line in the format `id,name`:

```
1,Human Resources
2,Engineering
3,Finance
```

### File formats

**Departments**: `DepartmentID,Name`

**Employees**: `ID,FullName,Age,Type,Position,DepartmentID,Value1,Value2`

```
101,Sara Ahmed,29,Full Time,Software Engineer,2,12000.0,1500.0
102,Omar Hassan,22,Part Time,Intern,1,60.0,80.0
```

Lines that can't be parsed (bad numbers, unknown department, unknown type) are skipped and reported on the console.

---

## Employee Types and Salary

| Type          | Value 1       | Value 2       | Salary calculation          |
|---------------|---------------|---------------|-----------------------------|
| **Full Time** | Basic salary  | Bonus         | `basic salary + bonus`      |
| **Part Time** | Hourly rate   | Hours worked  | `hourly rate × hours worked`|

The same two input fields are reused for both types, which is why the forms are labeled *Basic Salary / Hourly Rate* and *Bonus / Hours Worked*.

---

## Validation Rules

- Employee ID, Department ID and Age must be positive integers
- Employee IDs must be unique
- Department IDs and names must be unique (names are case-insensitive)
- Full name, position and department name are required
- Names and positions cannot contain commas (they would break the CSV format)
- Salary, bonus, hourly rate and hours worked cannot be negative
- An employee must belong to an existing department
- A department that still has employees cannot be deleted
- If saving to disk fails, the change is rolled back in memory

---

## Project Structure

```
BackEnd/
├── Main.java                 # Entry point, opens the login window
├── LoginFrame.java           # Login window
├── AuthService.java          # Credential check
├── MainFrame.java            # Main window, wires up managers and panels (CardLayout)
│
├── DashboardPanel.java       # Main menu
├── AddEmployeePanel.java     # Add a new employee
├── ViewEmployeesPanel.java   # Table of all employees
├── SearchUpdatePanel.java    # Search by ID and update an employee
├── DepartmentPanel.java      # Search by ID and rename a department
│
├── Employee.java             # Abstract base class
├── FullTimeEmployee.java     # Salary = basic + bonus
├── PartTimeEmployee.java     # Salary = hourly rate × hours
├── Department.java           # Department model
│
├── EmployeeManager.java      # Employee business logic (add, update, delete, search, payroll)
├── DepartmentManager.java    # Department business logic
├── FileHandler.java          # Reads and writes the CSV files
│
├── BackG.png                 # Background used by the panels
├── loginpage.png             # Background of the login window
└── menu.png                  # Menu background artwork
```

### Design overview

- **OOP:** an abstract `Employee` class with `FullTimeEmployee` and `PartTimeEmployee` subclasses, each implementing its own salary calculation and CSV serialization
- **Separation of concerns:** UI panels talk to `EmployeeManager` and `DepartmentManager`, and only `FileHandler` touches the disk
- **Navigation:** a single `CardLayout` switches between the dashboard and the other panels

---

## Known Limitations

- The login credentials are hardcoded
- The UI has no screen for adding or deleting departments (the logic exists in `DepartmentManager`)
- The UI has no delete button for employees (the logic exists in `EmployeeManager`)
- The Add Employee screen only accepts whole numbers for salary, bonus, rate and hours, while the Update screen accepts decimals
- Passwords are stored and compared as plain text

---

## Built With

- Java
- Java Swing / AWT
=======
# Java OOP Coursework Projects

## About This Repository

This repository contains projects and practical assignments developed as part of my **Object-Oriented Programming (OOP) course in Java**.

The goal is to apply the concepts covered throughout the course by building projects of increasing complexity, strengthening my understanding of object-oriented design and Java programming.

## Repository Structure

Projects are organized into separate directories, with each project focusing on specific concepts and programming techniques covered in the coursework.

```text
Java-OOP/
├── README.md
├── Project-01/
├── Project-02/
└── ...
```

## Technologies

- Java
- Object-Oriented Programming (OOP)

## Objectives

- Apply theoretical OOP concepts through practical implementation.
- Develop problem-solving and programming skills.
- Practice writing organized, reusable, and maintainable Java code.
- Track my progress throughout the course.

---

*This repository will grow as I complete more coursework projects and explore additional OOP concepts.*
>>>>>>> 58162e608149369db7c8131f27b1466d9a703ddf
