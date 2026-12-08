# Training Institute Management System

## Requirements
- Java 17 or later
- MySQL 8+
- MySQL Connector/J added to the project classpath

## Setup
1. Open MySQL Workbench.
2. Run `database.sql`.
3. Open the Java project in VS Code or your IDE.
4. Open `src/training/DBConnection.java`.
5. Replace `your_mysql_password` with your MySQL root password.
6. Add MySQL Connector/J to the Java project.
7. Run `training.Main`.

## Project classes
- Student, Course, Enrollment: Model classes
- DBConnection: MySQL connection
- StudentDAO, CourseDAO, EnrollmentDAO: JDBC database operations
- TrainingService: Business logic and Collections
- Main: Console menu and user input

The project uses ArrayList<Student>, HashMap<Integer, Course>, PreparedStatement,
JOIN queries, foreign keys, and a transaction for student enrollment.
