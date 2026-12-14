import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class GradeManager {

    private ArrayList<Student> students;

    public GradeManager() {
        students = new ArrayList<>();
    }

    public boolean addStudent(Student student) {

        if (findStudent(student.getStudentId()) != null) {
            return false;
        }

        students.add(student);
        return true;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public Student findStudent(int studentId) {

        for (Student student : students) {

            if (student.getStudentId() == studentId) {
                return student;
            }
        }

        return null;
    }

    public boolean removeStudent(int studentId) {

        Student student = findStudent(studentId);

        if (student == null) {
            return false;
        }

        students.remove(student);
        return true;
    }

    public void saveStudents(String filename) {

        try {
            FileWriter writer = new FileWriter(filename);

            for (Student student : students) {

                writer.write(
                    student.getStudentId()
                    + "|"
                    + student.getName()
                    + "|"
                );

                ArrayList<Double> grades =
                    student.getGrades();

                for (
                    int i = 0;
                    i < grades.size();
                    i++
                ) {

                    writer.write(
                        String.valueOf(
                            grades.get(i)
                        )
                    );

                    if (i < grades.size() - 1) {
                        writer.write(",");
                    }
                }

                writer.write("\n");
            }

            writer.close();

        } catch (IOException error) {
            System.out.println(
                "Could not save student data."
            );
        }
    }

    public void loadStudents(String filename) {

        File file = new File(filename);

        if (!file.exists()) {
            return;
        }

        try {
            Scanner fileScanner =
                new Scanner(file);

            while (fileScanner.hasNextLine()) {

                String line =
                    fileScanner.nextLine().trim();

                if (line.isEmpty()) {
                    continue;
                }

                String[] parts =
                    line.split("\\|", -1);

                if (parts.length != 3) {
                    continue;
                }

                int studentId =
                    Integer.parseInt(parts[0]);

                String name = parts[1];

                Student student =
                    new Student(
                        name,
                        studentId
                    );

                if (!parts[2].isEmpty()) {

                    String[] gradeParts =
                        parts[2].split(",");

                    for (
                        String gradeText
                        : gradeParts
                    ) {

                        double grade =
                            Double.parseDouble(
                                gradeText
                            );

                        student.addGrade(grade);
                    }
                }

                addStudent(student);
            }

            fileScanner.close();

        } catch (
            IOException
            | NumberFormatException error
        ) {
            System.out.println(
                "Could not load student data."
            );
        }
    }

    public void clearAllStudents() {
        students.clear();
    }
}