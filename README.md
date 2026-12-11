# College Management System (Desktop Practice Project)

A desktop-based Java application built from scratch for learning and practice, focusing on desktop UI design with Swing, centralized database connectivity using JDBC, and CRUD operations with MySQL.

## Tech Stack & Tools
* **Language:** Java
* **UI:** Java Swing (including layout/form libraries such as JGoodies)
* **Database & Workbench:** MySQL, MySQL Workbench
* **Connectivity:** JDBC Driver
* **IDE:** Eclipse IDE

## Project Structure
* `src/CollegeManagment/` — Contains the Java source files, including the centralized database connection class (`DBConnection`) and application screens/flows.
* `README.md` — Project overview, features, and setup notes.

## Application Flow & Features
* **Welcome Page:** Starting screen with navigation to the **Admin Login** page and the **Search** page.
* **Search Page (Read):** Allows searching student records while keeping data modification restricted to authenticated admin users.
* **Admin Login:** Uses manually configured admin credentials in this desktop app to grant access to admin actions.
* **Admin Actions & CRUD:** After logging in, the admin can perform:
  * **Add Student (Create):** Add new student records.
  * **Update Student (Update):** Update existing student records (admin-only).
  * **Delete Student (Delete):** Delete student records through the delete screen.

## What I Built & Improved
* Built desktop screens and navigation flows using Java Swing.
* Connected the application to MySQL (managed via MySQL Workbench) using JDBC.
* Implemented CRUD operations across the application flows.
* Refactored database connection logic into a dedicated connection class and reused it across other classes instead of repeating connection code everywhere.

## Setup Note
1. Open the project in Eclipse IDE and ensure the MySQL JDBC driver (and required JARs) are added to the build path.
2. Create the required database and table(s) in MySQL / MySQL Workbench.
3. Update the database URL, database name, username, and password in the `DBConnection` class before running locally (keep placeholder values like `YOUR_MYSQL_PASSWORD` when publishing to GitHub).

## Note
This project was created as a learning and practice exercise to strengthen core Java, JDBC, and CRUD fundamentals.