# MotorPH Employee Information System

## Overview

The **MotorPH Employee Information System** is a Java console application that allows users to log in, load employee records from a CSV file, and retrieve employee information using an employee number.

This project demonstrates core Java programming concepts such as file handling, collections, user input processing, exception handling, and efficient data retrieval using a `HashMap`.

---

## Features

* User authentication through a login system
* Reads employee data from a CSV file
* Stores employee records using a `HashMap` for efficient lookup
* Search employee details using an employee number
* Displays employee information including:

  * Employee Number
  * Employee Name
  * Birthday
  * Address
* Menu-driven console interface

---

## Technologies Used

* Java
* BufferedReader
* FileReader
* HashMap
* Scanner

---

## Project Structure

```text
MotorPH/
│
├── MotorPH.java
├── MotorPH_Employee Data - Employee Details.csv
└── README.md
```

---

## How It Works

### 1. Login

The user must enter valid credentials before accessing the system.

#### Default Credentials

```text
Username: employee
Password: 1234
```

---

### 2. Load Employee Data

After a successful login, the application reads employee records from the CSV file and stores them in a `HashMap`.

* The Employee Number serves as the key.
* Employee information is stored as an array of strings.

---

### 3. Search Employee Information

Users can enter an employee number to view the corresponding employee details.

#### Sample Output

```text
Employee Number: 10001
Employee Name: Dela Cruz, Juan
Birthday: 01/15/1995
Address: Manila, Philippines
```

---

### 4. Exit Program

Users may exit the application through the menu.

---

## CSV File Format

The application expects a CSV file named:

```text
MotorPH_Employee Data - Employee Details.csv
```

### Sample Format

```csv
Employee Number,Last Name,First Name,Birthday,Address
10001,Dela Cruz,Juan,01/15/1995,Manila
10002,Santos,Maria,05/22/1997,Cebu
```

---

## Concepts Demonstrated

* Java Fundamentals
* File Handling (`FileReader` and `BufferedReader`)
* Collections Framework (`HashMap`)
* Exception Handling
* User Input Processing (`Scanner`)
* CSV File Parsing
* Data Storage and Retrieval
* Console-Based Application Development

---

## Author

**Samantha Kobe Basbas**
