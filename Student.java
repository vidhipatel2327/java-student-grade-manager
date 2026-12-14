import java.util.ArrayList;

public class Student {

    private String name;
    private int studentId;
    private ArrayList<Double> grades;

    public Student(String name, int studentId) {
        this.name = name;
        this.studentId = studentId;
        this.grades = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getStudentId() {
        return studentId;
    }

    public void addGrade(double grade) {
        grades.add(grade);
    }

    public ArrayList<Double> getGrades() {
        return grades;
    }

    public double calculateAverage() {

        if (grades.isEmpty()) {
            return 0.0;
        }

        double total = 0.0;

        for (double grade : grades) {
            total += grade;
        }

        return total / grades.size();
    }

    public String getLetterGrade() {

        double average = calculateAverage();

        if (average >= 90) {
            return "A";

        } else if (average >= 80) {
            return "B";

        } else if (average >= 70) {
            return "C";

        } else if (average >= 60) {
            return "D";

        } else {
            return "F";
        }
    }
}