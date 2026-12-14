import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        GradeManager manager = new GradeManager();

        manager.loadStudents("students.txt");

        showMenu();

        while (true) {

            System.out.print(
                "\nChoose an option (number or command): "
            );

            String choice = scanner.nextLine().trim().toLowerCase();

            if (
                choice.equals("1")
                || choice.equals("add student")
            ) {
                addStudent(scanner, manager);

            } else if (
                choice.equals("2")
                || choice.equals("view students")
            ) {
                viewAllStudents(manager);

            } else if (
                choice.equals("3")
                || choice.equals("find student")
            ) {
                findStudent(scanner, manager);

            } else if (
                choice.equals("4")
                || choice.equals("add grades")
            ) {
                addGrades(scanner, manager);

            } else if (
                choice.equals("5")
                || choice.equals("view report")
            ) {
                viewStudentReport(scanner, manager);

            } else if (
                choice.equals("6")
                || choice.equals("remove student")
            ) {
                removeStudent(scanner, manager);

            } else if (
                choice.equals("7")
                || choice.equals("class summary")
            ) {
                viewClassSummary(manager);

            } else if (
                choice.equals("8")
                || choice.equals("clear data")
            ) {
                clearAllData(scanner, manager);

            } else if (
                choice.equals("9")
                || choice.equals("show menu")
            ) {
                showMenu();

            } else if (
                choice.equals("0")
                || choice.equals("exit")
            ) {
                manager.saveStudents("students.txt");
                System.out.println("Goodbye!");
                break;

            } else {
                System.out.println(
                    "Invalid option. Enter a menu number or command."
                );
            }
        }

        scanner.close();
    }


    public static void showMenu() {

        System.out.println(
            "\n================================"
        );
        System.out.println(
            "   STUDENT GRADE MANAGEMENT"
        );
        System.out.println(
            "================================"
        );

        System.out.println(
            "1 - Add Student          [add student]"
        );
        System.out.println(
            "2 - View All Students    [view students]"
        );
        System.out.println(
            "3 - Find Student         [find student]"
        );
        System.out.println(
            "4 - Add Grades           [add grades]"
        );
        System.out.println(
            "5 - View Student Report  [view report]"
        );
        System.out.println(
            "6 - Remove Student       [remove student]"
        );
        System.out.println(
            "7 - View Class Summary   [class summary]"
        );
        System.out.println(
            "8 - Clear All Data       [clear data]"
        );
        System.out.println(
            "9 - Show Menu            [show menu]"
        );
        System.out.println(
            "0 - Exit                 [exit]"
        );
    }


    public static int getIntegerInput(
        Scanner scanner,
        String message
    ) {

        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);

            } catch (NumberFormatException error) {
                System.out.println(
                    "Please enter a valid whole number."
                );
            }
        }
    }


    public static boolean getConfirmation(
        Scanner scanner,
        String message
    ) {

        while (true) {
            System.out.print(message);

            String answer =
                scanner.nextLine().trim().toLowerCase();

            if (answer.equals("yes")) {
                return true;

            } else if (answer.equals("no")) {
                return false;

            } else {
                System.out.println(
                    "Please enter yes or no."
                );
            }
        }
    }


    public static void addStudent(
        Scanner scanner,
        GradeManager manager
    ) {

        String name;

        while (true) {
            System.out.print("\nEnter student name: ");
            name = scanner.nextLine().trim();

            if (!name.isEmpty()) {
                break;
            }

            System.out.println(
                "Student name cannot be empty."
            );
        }

        int studentId = getIntegerInput(
            scanner,
            "Enter student ID: "
        );

        Student student =
            new Student(name, studentId);

        boolean added =
            manager.addStudent(student);

        if (added) {
            manager.saveStudents("students.txt");

            System.out.println(
                "Student added successfully."
            );

        } else {
            System.out.println(
                "A student with that ID already exists."
            );
        }
    }


    public static void viewAllStudents(
        GradeManager manager
    ) {

        if (manager.getStudents().isEmpty()) {
            System.out.println(
                "\nNo students have been added yet."
            );
            return;
        }

        System.out.println(
            "\n================================"
        );
        System.out.println(
            "          ALL STUDENTS"
        );
        System.out.println(
            "================================"
        );

        for (Student student : manager.getStudents()) {
            System.out.println(
                student.getStudentId()
                + " - "
                + student.getName()
            );
        }
    }


    public static void findStudent(
        Scanner scanner,
        GradeManager manager
    ) {

        int studentId = getIntegerInput(
            scanner,
            "\nEnter student ID: "
        );

        Student student =
            manager.findStudent(studentId);

        if (student == null) {
            System.out.println(
                "Student not found."
            );
            return;
        }

        System.out.println(
            "\n================================"
        );
        System.out.println(
            "         STUDENT FOUND"
        );
        System.out.println(
            "================================"
        );

        System.out.println(
            "Name: " + student.getName()
        );

        System.out.println(
            "Student ID: "
            + student.getStudentId()
        );
    }


    public static void addGrades(
        Scanner scanner,
        GradeManager manager
    ) {

        if (manager.getStudents().isEmpty()) {
            System.out.println(
                "\nNo students have been added yet."
            );
            return;
        }

        int studentId = getIntegerInput(
            scanner,
            "\nEnter student ID: "
        );

        Student student =
            manager.findStudent(studentId);

        if (student == null) {
            System.out.println(
                "Student not found."
            );
            return;
        }

        System.out.println(
            "Student: " + student.getName()
        );

        System.out.println(
            "Enter grades separated by commas."
        );

        System.out.println(
            "Example: 92.5, 87, 95, 78.5"
        );

        while (true) {

            System.out.print("\nGrades: ");

            String input =
                scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println(
                    "Please enter at least one grade."
                );
                continue;
            }

            String[] gradeInputs =
                input.split(",");

            double[] grades =
                new double[gradeInputs.length];

            boolean valid = true;

            for (
                int i = 0;
                i < gradeInputs.length;
                i++
            ) {

                try {
                    double grade =
                        Double.parseDouble(
                            gradeInputs[i].trim()
                        );

                    if (
                        grade < 0
                        || grade > 100
                    ) {
                        System.out.println(
                            "Each grade must be between 0 and 100."
                        );

                        valid = false;
                        break;
                    }

                    grades[i] = grade;

                } catch (
                    NumberFormatException error
                ) {
                    System.out.println(
                        "\""
                        + gradeInputs[i].trim()
                        + "\" is not a valid grade."
                    );

                    valid = false;
                    break;
                }
            }

            if (!valid) {
                System.out.println(
                    "No grades were added. Please try again."
                );
                continue;
            }

            for (double grade : grades) {
                student.addGrade(grade);
            }

            manager.saveStudents(
                "students.txt"
            );

            System.out.println(
                grades.length
                + " grade(s) added successfully for "
                + student.getName()
                + "."
            );

            break;
        }
    }


    public static void viewStudentReport(
        Scanner scanner,
        GradeManager manager
    ) {

        if (manager.getStudents().isEmpty()) {
            System.out.println(
                "\nNo students have been added yet."
            );
            return;
        }

        int studentId = getIntegerInput(
            scanner,
            "\nEnter student ID: "
        );

        Student student =
            manager.findStudent(studentId);

        if (student == null) {
            System.out.println(
                "Student not found."
            );
            return;
        }

        System.out.println(
            "\n================================"
        );
        System.out.println(
            "        STUDENT REPORT"
        );
        System.out.println(
            "================================"
        );

        System.out.println(
            "\nName: " + student.getName()
        );

        System.out.println(
            "Student ID: "
            + student.getStudentId()
        );

        System.out.println("\nGRADES");
        System.out.println(
            "--------------------------------"
        );

        if (student.getGrades().isEmpty()) {
            System.out.println(
                "No grades have been added yet."
            );

        } else {

            for (
                double grade : student.getGrades()
            ) {
                System.out.printf(
                    "%.2f%n",
                    grade
                );
            }

            System.out.printf(
                "\nAverage: %.2f%n",
                student.calculateAverage()
            );

            System.out.println(
                "Letter Grade: "
                + student.getLetterGrade()
            );
        }
    }


    public static void removeStudent(
        Scanner scanner,
        GradeManager manager
    ) {

        if (manager.getStudents().isEmpty()) {
            System.out.println(
                "\nNo students have been added yet."
            );
            return;
        }

        int studentId = getIntegerInput(
            scanner,
            "\nEnter student ID to remove: "
        );

        Student student =
            manager.findStudent(studentId);

        if (student == null) {
            System.out.println(
                "Student not found."
            );
            return;
        }

        System.out.println(
            "Student found: "
            + student.getName()
            + " ("
            + student.getStudentId()
            + ")"
        );

        boolean confirm = getConfirmation(
            scanner,
            "Are you sure you want to remove this student? (yes/no): "
        );

        if (confirm) {
            manager.removeStudent(studentId);

            manager.saveStudents(
                "students.txt"
            );

            System.out.println(
                "Student removed successfully."
            );

        } else {
            System.out.println(
                "Student removal cancelled."
            );
        }
    }


    public static void viewClassSummary(
        GradeManager manager
    ) {

        if (manager.getStudents().isEmpty()) {
            System.out.println(
                "\nNo students have been added yet."
            );
            return;
        }

        int studentsWithGrades = 0;
        double totalAverage = 0.0;

        Student highestStudent = null;
        Student lowestStudent = null;

        for (
            Student student
            : manager.getStudents()
        ) {

            if (
                student.getGrades().isEmpty()
            ) {
                continue;
            }

            double average =
                student.calculateAverage();

            totalAverage += average;
            studentsWithGrades++;

            if (
                highestStudent == null
                || average
                > highestStudent.calculateAverage()
            ) {
                highestStudent = student;
            }

            if (
                lowestStudent == null
                || average
                < lowestStudent.calculateAverage()
            ) {
                lowestStudent = student;
            }
        }

        System.out.println(
            "\n================================"
        );
        System.out.println(
            "         CLASS SUMMARY"
        );
        System.out.println(
            "================================"
        );

        System.out.println(
            "\nTotal Students: "
            + manager.getStudents().size()
        );

        System.out.println(
            "Students With Grades: "
            + studentsWithGrades
        );

        if (studentsWithGrades == 0) {
            System.out.println(
                "\nNo grades have been added yet."
            );
            return;
        }

        double classAverage =
            totalAverage / studentsWithGrades;

        System.out.printf(
            "Class Average: %.2f%n",
            classAverage
        );

        System.out.println(
            "\nHighest Average:"
        );

        System.out.printf(
            "%s (%d) - %.2f%n",
            highestStudent.getName(),
            highestStudent.getStudentId(),
            highestStudent.calculateAverage()
        );

        System.out.println(
            "\nLowest Average:"
        );

        System.out.printf(
            "%s (%d) - %.2f%n",
            lowestStudent.getName(),
            lowestStudent.getStudentId(),
            lowestStudent.calculateAverage()
        );
    }


    public static void clearAllData(
        Scanner scanner,
        GradeManager manager
    ) {

        if (manager.getStudents().isEmpty()) {
            System.out.println(
                "\nThere is no student data to clear."
            );
            return;
        }

        System.out.println(
            "\nWARNING: This will permanently remove "
            + "all students and grades."
        );

        System.out.println(
            "Students that will be removed: "
            + manager.getStudents().size()
        );

        boolean confirm = getConfirmation(
            scanner,
            "\nAre you sure you want to clear all data? (yes/no): "
        );

        if (!confirm) {
            System.out.println(
                "Clear cancelled."
            );
            return;
        }

        System.out.print(
            "Type CLEAR to confirm: "
        );

        String finalConfirm =
            scanner.nextLine().trim();

        if (!finalConfirm.equals("CLEAR")) {
            System.out.println(
                "Confirmation did not match. "
                + "No data was cleared."
            );
            return;
        }

        manager.clearAllStudents();

        manager.saveStudents(
            "students.txt"
        );

        System.out.println(
            "All student data has been cleared."
        );

        System.out.println(
            "You can now start with a new class."
        );
    }
}