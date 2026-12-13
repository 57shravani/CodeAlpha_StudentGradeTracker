
public class Student {

    String name;
    int marks;
    String grade;

    // Constructor
    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
        calculateGrade();
    }

    // Calculate Grade
    void calculateGrade() {

        if (marks >= 90) {
            grade = "A+";
        } else if (marks >= 80) {
            grade = "A";
        } else if (marks >= 70) {
            grade = "B";
        } else if (marks >= 60) {
            grade = "C";
        } else if (marks >= 50) {
            grade = "D";
        } else {
            grade = "Fail";
        }
    }

    // Update Marks
    void updateMarks(int marks) {
        this.marks = marks;
        calculateGrade();
    }

    // Display Student Details
    void display() {

        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }
}
