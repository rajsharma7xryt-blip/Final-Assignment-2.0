🎓 SmartCampus System

🚀 A Java-based Campus Management System built as a Final Assessment Project
🎓 BTech 2nd Year — GNC College

📌 Overview

SmartCampus is a console-based campus management application designed to simplify administrative tasks like managing students, courses, and enrollments.

This project showcases strong fundamentals of Core Java, including object-oriented programming, collections, exception handling, and multithreading.

✨ Key Highlights
📚 Student & Course Management System
🔗 Dynamic Enrollment Handling
⚡ Multithreaded Processing
💾 File Handling for Data Persistence (Bonus)
🛡️ Strong Input Validation & Error Handling
👤 User Stories
Role	Goal	Outcome
Admin	Manage students & courses	Organized campus data
System	Handle async operations safely	Reliable performance
⚙️ Features
➕ Add Students
📘 Add Courses
🔗 Enroll Students in Courses
📄 View Students
📊 View Enrollments
⚡ Process Enrollments using Threads
💾 Save Data to File (Bonus)
📂 Load Data from File (Bonus)
🏗️ Project Architecture
SmartCampusSystem.java
│
├── InvalidInputException   → Custom exception handling
├── Student                → Student entity (ID, Name, Email)
├── Course                 → Course entity (ID, Name, Fee)
├── Enrollment             → Relationship mapping
├── EnrollmentProcessor    → Multithreading logic
├── CampusManager          → Business logic layer
└── SmartCampusSystem      → Entry point (Main Menu)
🧠 Concepts Demonstrated
Concept	Implementation
OOP Principles	Encapsulation via private fields & getters
Collections	HashMap, ArrayList
Exception Handling	Custom + try-catch
Multithreading	Runnable interface
File Handling	PrintWriter, BufferedReader
🚀 Getting Started
🔧 Compile
javac SmartCampusSystem.java
▶️ Run
java SmartCampusSystem
🖥️ Application Menu
1. Add Student
2. Add Course
3. Enroll Student
4. View Students
5. View Enrollments
6. Process Enrollments (Thread)
7. Save Data to File
8. Read Data from File
0. Exit
💡 Sample Output
Added: Student[ID=1, Name=Rahul Sharma, Email=rahul@gmail.com]

Added: Course[ID=1, Name=Java Programming, Fee=4999.0]

Enrolled: Rahul Sharma in Java Programming

[Thread-0] Processing enrollment...
[Thread-0] Completed successfully!
📂 Data Persistence

Data is stored in:

campus_data.txt
🔒 Input Validation & Errors
❌ Empty fields not allowed
❌ Invalid email format detection
❌ Negative values restricted
❌ Duplicate enrollments prevented
❌ ID validation for students/courses
📈 Future Enhancements
🌐 GUI (JavaFX / Swing)
🗄️ Database Integration (MySQL)
🔐 Login Authentication System
📊 Admin Dashboard
🔗 Connect with Me
GitHub   : https://github.com/your-username
LinkedIn : https://linkedin.com/in/your-profile
Email    : your.email@example.com

👉 (Replace with your actual links)

👨‍💻 Author

Raj Sharma
🎓 BTech 2nd Year | GNC College

💻 Java Developer | Problem Solver
🚀 Passionate about building real-world applications using Core Java
📚 Strong foundation in OOP, Data Structures & Multithreading

