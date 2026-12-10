# Employee Management System

A desktop Employee Management System built with **Java Swing**. An administrator can log in, manage departments, add and update employees (full-time and part-time), and view everyone in a table. All data is stored in plain-text CSV files, so no database is required.

Built as **Project 6** of the Object-Oriented Programming (OOP) using Java course.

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
- [Built With](#built-with)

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

No compiling needed. A ready-to-run Windows build is included:

**`Lab6HW-v1.0.0-Windows-x64.zip`**

1. Download the zip file.
2. Extract it to any folder.
3. Double-click the `.exe` inside to launch the app.
4. Log in with `admin` / `admin123`.

Keep the extracted files together in one folder. The app creates a `data/` folder next to it to save your departments and employees. If the app doesn't start, make sure Java is installed.

## Run from Source

### Requirements

- **JDK 16 or newer** (the code uses pattern matching for `instanceof`)

### Steps

All source files are in the `BackEnd` package, and the images are loaded as classpath resources, so they must be copied next to the compiled classes.

First, open a terminal **inside the project folder** (the one that contains the `BackEnd` folder):

```bash
cd "Project 6 - Employee Managment GUI Application"
```

Then:

```bash
# 1. Compile
javac -d out BackEnd/*.java

# 2. Copy the images into the compiled package folder
cp BackEnd/*.png out/BackEnd/

# 3. Run
java -cp out BackEnd.Main
```

On Windows Command Prompt, use `copy BackEnd\*.png out\BackEnd\` for step 2.

Run the program from the project folder so the `data/` folder is created in the right place.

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

| File                   | Contents    |
|------------------------|-------------|
| `data/departments.txt` | Departments |
| `data/employees.txt`   | Employees   |

### Important: create your departments first

The interface lets you **search and rename** departments, but not create them. The **Add Employee** screen needs at least one department to choose from, so before adding employees, create `data/departments.txt` with one department per line in the format `id,name`:

```
1,Human Resources
2,Engineering
3,Finance
```

### File formats

**Departments:** `DepartmentID,Name`

**Employees:** `ID,FullName,Age,Type,Position,DepartmentID,Value1,Value2`

```
101,Sara Ahmed,29,Full Time,Software Engineer,2,12000.0,1500.0
102,Omar Hassan,22,Part Time,Intern,1,60.0,80.0
```

Lines that can't be parsed (bad numbers, unknown department, unknown type) are skipped and reported on the console.

---

## Employee Types and Salary

| Type          | Value 1      | Value 2      | Salary calculation           |
|---------------|--------------|--------------|------------------------------|
| **Full Time** | Basic salary | Bonus        | `basic salary + bonus`       |
| **Part Time** | Hourly rate  | Hours worked | `hourly rate × hours worked` |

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
├── EmployeeManager.java      # Employee logic (add, update, delete, search, payroll)
├── DepartmentManager.java    # Department logic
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

- The login credentials are hardcoded, and passwords are stored and compared as plain text
- The UI has no screen for adding or deleting departments (the logic exists in `DepartmentManager`)
- The UI has no delete button for employees (the logic exists in `EmployeeManager`)
- The Add Employee screen only accepts whole numbers for salary, bonus, rate and hours, while the Update screen accepts decimals

---

## Built With

- Java
- Java Swing / AWT
