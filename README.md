# 🎓 Student Management System (Java Console Application)

## 📌 Overview

The **Student Management System** is a console-based Java application designed to manage students, courses, and enrollments. It demonstrates core Java concepts such as collections, exception handling, file handling, and multithreading.

---

## 🚀 Features

* ➕ Add new students
* 📚 Add new courses
* 📝 Enroll students in courses
* 👨‍🎓 View all students
* 🔗 View enrollments
* 💾 Save student data to file
* ⚠️ Custom exception handling
* 🧵 Multithreading for enrollment processing

---

## 🛠️ Technologies Used

* Java (Core Java)
* Collections Framework (`HashMap`, `ArrayList`)
* File Handling (`PrintWriter`)
* Exception Handling (Custom Exception)
* Multithreading (`Thread` class)

---

## 📂 Project Structure

```
StudentManagementSystem.java
│
├── StudentManagementSystem (Main class)
├── Student (Model)
├── Course (Model)
├── EnrollmentProcessor (Thread)
└── InvalidDataException (Custom Exception)
```

---

## ▶️ How to Run

1. **Compile the program**

   ```bash
   javac StudentManagementSystem.java
   ```

2. **Run the program**

   ```bash
   java StudentManagementSystem
   ```

---

## 📋 Menu Options

```
1. Add Student
2. Add Course
3. Enroll Student
4. View Students
5. View Enrollments
6. Save Data
7. Exit
```

---

## ⚠️ Validations Implemented

* Empty fields are not allowed
* Course fee must be greater than zero
* Student and course must exist before enrollment
* Custom exceptions used for error handling

---

## 💾 File Storage

* Student data is saved in:

  ```
  students.txt
  ```
* Format:

  ```
  studentId,name,email
  ```

---

## 🧵 Multithreading

Enrollment is processed using a separate thread:

* Simulates background processing
* Adds delay using `Thread.sleep()`


