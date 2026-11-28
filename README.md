# 🎓 Demo UMS – University Management System

A simple Java console-based University Management System developed to demonstrate basic university management operations using object-oriented programming and file handling.

The system allows an administrator to manage student records and assign courses through a menu-driven console interface.

## ✨ Features

- **Admin Login** – Authenticate administrators using username and password.
- **Add Student** – Register students with their ID, name, program, batch, password, and CGPA.
- **Search Student** – Find student information using their student ID.
- **Assign Course** – Assign courses to students using their student ID and course ID.
- **Search Courses** – View courses assigned to a particular student.
- **File Handling** – Store and retrieve student and course records using text files.

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- File Handling
- `RandomAccessFile`
- Java Scanner

## 📁 Project Structure

```text
demo-ums/
├── Main.java
├── Login.java
├── Student.java
├── Course.java
├── FileManager.java
├── admin.txt
├── student.txt
└── course.txt
```

## 🧠 Concepts Demonstrated

- Classes and Objects
- Constructors
- Encapsulation
- Getters and Setters
- Conditional Statements
- Loops
- Methods
- Exception Handling
- File Reading and Writing

## 🚀 Getting Started

### Prerequisites

- Java JDK installed
- IntelliJ IDEA or any Java-compatible IDE

### Installation

Clone the repository:

```bash
git clone https://github.com/isa-khan-sami/demo-ums.git
```

Navigate to the project directory:

```bash
cd demo-ums
```

Compile the Java files:

```bash
javac *.java
```

Run the application:

```bash
java Main
```

## 🗄️ Data Storage

This project uses text files for data persistence instead of a database.

| File | Purpose |
|------|---------|
| `admin.txt` | Stores administrator login credentials |
| `student.txt` | Stores student records |
| `course.txt` | Stores student course assignments |

Student and course records are stored as comma-separated values.

## 📌 Project Objective

The objective of this project is to build a basic university management system while practicing Java programming, object-oriented design, and file handling.

This project serves as an introductory demonstration of how a simple management system can be implemented using core Java concepts.

## 👨‍💻 Developer

**MD. Isa Khan Sami**

Department of Computer Science and Engineering  
Southeast University, Bangladesh
