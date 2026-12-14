# Student Grade Management System

A Java command-line application for managing students and their grades. The program allows users to add students, record multiple grades, view student reports, calculate class statistics, and save student data between sessions.

I built this project to practice object-oriented programming in Java while focusing on input validation, data management, persistent storage, and a user-friendly command-line experience.

## Features

- Add and manage multiple students
- Prevent duplicate student IDs
- Find students by ID
- Add multiple grades at once
- Validate grades between 0 and 100
- Calculate student averages and letter grades
- View detailed student reports
- Remove students with confirmation
- View class averages and highest and lowest student averages
- Save student data between sessions
- Automatically load saved data when the program starts
- Clear all student data with protected confirmation
- Use menu numbers or text commands
- Handle invalid user input without crashing

## Technologies Used

- Java
- Object-Oriented Programming
- ArrayList
- Java File I/O
- Scanner
- Command-Line Interface (CLI)

## How to Run

### 1. Make Sure Java Is Installed

This project requires Java to run.

Open Terminal on macOS/Linux or Command Prompt/PowerShell on Windows and enter:

    java --version

Then check that the Java compiler is installed:

    javac --version

If both commands display a Java version, you are ready to continue.

### 2. Clone the Repository

Open Terminal or Command Prompt and run:

    git clone https://github.com/vidhipatel2327/java-student-grade-manager.git

This downloads the project to your computer.

### 3. Open the Project Folder

Move into the downloaded project folder:

    cd java-student-grade-manager

### 4. Compile the Java Files

Compile the source files by running:

    javac Main.java Student.java GradeManager.java

If the command completes without displaying an error, the project compiled successfully.

### 5. Run the Program

Start the application with:

    java Main

The Student Grade Management menu should appear:

    ================================
       STUDENT GRADE MANAGEMENT
    ================================

    1 - Add Student          [add student]
    2 - View All Students    [view students]
    3 - Find Student         [find student]
    4 - Add Grades           [add grades]
    5 - View Student Report  [view report]
    6 - Remove Student       [remove student]
    7 - View Class Summary   [class summary]
    8 - Clear All Data       [clear data]
    9 - Show Menu            [show menu]
    0 - Exit                 [exit]

You can select an option using either its number or its command.

For example, to add a student, you can enter:

    1

or:

    add student

To add multiple grades at once, select Add Grades and enter the grades separated by commas:

    92.5, 87, 95, 78.5

## Saved Data

The program automatically saves student information and grades locally in a `students.txt` file.

The next time you run the program, your saved students and grades will automatically load.

The `students.txt` file is not included in this GitHub repository, so each person who uses the program starts with their own empty grade manager.