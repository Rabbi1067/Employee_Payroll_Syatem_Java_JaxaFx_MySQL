# Employee Payroll Management System

A modern **Employee Payroll Management System** developed using **JavaFX**, **MySQL**, and **JDBC**. This desktop application helps organizations efficiently manage employees, payroll, attendance, departments, and salary records through an intuitive graphical interface.

---

## 📌 Features

### 👤 Authentication

* Secure Login System
* Session Management
* Role-based Access (Admin & Employee)

### 👨‍💼 Employee Management

* Add Employee
* Update Employee Information
* Delete Employee
* Search Employee
* Employee Profile

### 💰 Payroll Management

* Generate Monthly Payroll
* Automatic Salary Calculation
* Bonus & Deduction Support
* Net Salary Calculation
* Payroll History

### 📄 Payslip

* Generate Payslip
* View Previous Payslips
* Cashout Status (Locked / Cashout)

### 🏢 Department & Designation

* Department Management
* Designation Management

### 📊 Dashboard

* Total Employees
* Total Departments
* Total Payroll
* Employee Overview Pie Chart
* Monthly Payroll Statistics

### 📅 Attendance (Optional Module)

* Attendance Tracking
* Attendance History

---

## 🛠️ Technologies Used

| Technology               | Description           |
| ------------------------ | --------------------- |
| Java                     | Programming Language  |
| JavaFX                   | Desktop UI Framework  |
| FXML                     | UI Design             |
| Scene Builder            | GUI Design            |
| MySQL                    | Database              |
| JDBC                     | Database Connectivity |
| CSS                      | JavaFX Styling        |
| IntelliJ IDEA / NetBeans | IDE                   |

---

## 📂 Project Structure

```
Employee_Payroll_System/
│
├── src/
│   ├── controller/
│   ├── model/
│   ├── service/
│   ├── database/
│   ├── utils/
│   ├── view/
│   └── Main.java
│
├── resources/
│   ├── fxml/
│   ├── css/
│   └── images/
│
├── database/
│   └── payroll.sql
│
└── README.md
```

---

## ⚙️ Installation

### 1. Clone Repository

```bash
git clone https://github.com/Rabbi1067/Employee_Payroll_Syatem_Java_JaxaFx_MySQL.git
```

### 2. Open Project

Open the project using:

* IntelliJ IDEA
* Apache NetBeans

---

### 3. Create Database

Create a MySQL database.

```sql
CREATE DATABASE payroll_system;
```

Import the provided SQL file into your MySQL server.

---

### 4. Configure Database

Update your database credentials.

```java
String url = "jdbc:mysql://localhost:3306/payroll_system";
String username = "root";
String password = "your_password";
```

---

### 5. Run the Project

Run the JavaFX application.

---

## 📸 Screenshots

Add screenshots here.

Example:

```
screenshots/
├── login.png
├── dashboard.png
├── employee.png
├── payroll.png
├── payslip.png
```

---

## 🚀 Future Improvements

* Email Payslip
* PDF Export
* Attendance Report
* Leave Management
* Tax Calculation
* Performance Evaluation
* Dark Mode
* Backup & Restore Database

---

## 📚 Learning Objectives

This project demonstrates:

* JavaFX Application Development
* MVC Architecture
* Object-Oriented Programming (OOP)
* JDBC Database Connectivity
* CRUD Operations
* SQL Queries
* Java Collections
* Data Visualization with Charts

---

## 👨‍💻 Author

**Md. Fazley Rabbi**

* GitHub: https://github.com/Rabbi1067

---

## ⭐ Support

If you found this project helpful:

* ⭐ Star this repository
* 🍴 Fork the project
* 📢 Share it with others

---

## 📄 License

This project is developed for **educational and learning purposes**. Feel free to use and modify it for personal or academic projects.
