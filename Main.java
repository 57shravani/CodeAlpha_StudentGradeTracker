
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Student> students = new ArrayList<>();
    // Add Student
    public static void addStudent() {

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.print("Enter Marks (0-100): ");

        if (!sc.hasNextInt()) {
            System.out.println("Please enter valid numeric marks!");
            sc.nextLine();
            return;
        }

        int marks = sc.nextInt();
        sc.nextLine();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid Marks! Enter between 0 and 100.");
            return;
        }

        Student s = new Student(name, marks);

        students.add(s);

        System.out.println("Student Added Successfully!");
    }

    // View All Students
    public static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Available!");
            return;
        }

        System.out.println("\n===== STUDENT RECORDS =====");

        for (Student s : students) {
            s.display();
            System.out.println("--------------------");
        }
    }

    // Calculate Average
    public static void calculateAverage() {

        if (students.isEmpty()) {
            System.out.println("No Students Available!");
            return;
        }

        int total = 0;

        for (Student s : students) {
            total += s.marks;
        }

        double average = (double) total / students.size();

        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + average);
    }

    // Show Highest Marks
    public static void showHighestMarks() {

        if (students.isEmpty()) {
            System.out.println("No Students Available!");
            return;
        }

        Student highest = students.get(0);

        for (Student s : students) {
            if (s.marks > highest.marks) {
                highest = s;
            }
        }

        System.out.println("Highest Marks Student: " + highest.name);
        System.out.println("Highest Marks: " + highest.marks);
    }

    // Show Lowest Marks
    public static void showLowestMarks() {

        if (students.isEmpty()) {
            System.out.println("No Students Available!");
            return;
        }

        Student lowest = students.get(0);

        for (Student s : students) {
            if (s.marks < lowest.marks) {
                lowest = s;
            }
        }

        System.out.println("Lowest Marks Student: " + lowest.name);
        System.out.println("Lowest Marks: " + lowest.marks);
    }

    // Search Student
    public static void searchStudent() {

        if (students.isEmpty()) {
            System.out.println("No Students Available!");
            return;
        }

        System.out.print("Enter Student Name to Search: ");
        String searchName = sc.nextLine().trim();

        boolean found = false;

        for (Student s : students) {

            if (s.name.equalsIgnoreCase(searchName)) {

                System.out.println("\nStudent Found!");
                s.display();

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!");
        }
    }

    // Update Student Marks
    public static void updateStudent() {

        if (students.isEmpty()) {
            System.out.println("No Students Available!");
            return;
        }

        System.out.print("Enter Student Name to Update: ");
        String searchName = sc.nextLine().trim();

        for (Student s : students) {

            if (s.name.equalsIgnoreCase(searchName)) {

                System.out.print("Enter New Marks (0-100): ");

                if (!sc.hasNextInt()) {
                    System.out.println("Please enter valid numeric marks!");
                    sc.nextLine();
                    return;
                }

                int newMarks = sc.nextInt();
                sc.nextLine();

                if (newMarks < 0 || newMarks > 100) {
                    System.out.println("Invalid Marks!");
                    return;
                }

                s.updateMarks(newMarks);

                System.out.println("Student Updated Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // Delete Student
    public static void deleteStudent() {

        if (students.isEmpty()) {
            System.out.println("No Students Available!");
            return;
        }

        System.out.print("Enter Student Name to Delete: ");
        String searchName = sc.nextLine().trim();

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).name.equalsIgnoreCase(searchName)) {

                students.remove(i);

                System.out.println("Student Deleted Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // Main Method
    public static void main(String[] args) {

        int choice = 0;

        do {

            System.out.println("\n================================");
            System.out.println("      STUDENT GRADE TRACKER");
            System.out.println("================================");

            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Calculate Average Marks");
            System.out.println("4. Show Highest Marks");
            System.out.println("5. Show Lowest Marks");
            System.out.println("6. Search Student");
            System.out.println("7. Update Student Marks");
            System.out.println("8. Delete Student");
            System.out.println("9. Exit");

            System.out.print("Enter Your Choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid menu number!");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    calculateAverage();
                    break;

                case 4:
                    showHighestMarks();
                    break;

                case 5:
                    showLowestMarks();
                    break;

                case 6:
                    searchStudent();
                    break;

                case 7:
                    updateStudent();
                    break;

                case 8:
                    deleteStudent();
                    break;

                case 9:
                    System.out.println("Thank You for Using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid Choice! Please Try Again.");
            }

        } while (choice != 9);

        sc.close();
    }
}
