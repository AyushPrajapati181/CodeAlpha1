import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== Student Grade Tracker ===");
            System.out.println("1. Add Student Grade");
            System.out.println("2. View All Students");
            System.out.println("3. Show Statistics");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    showStatistics();
                    break;
                case 4:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 4);
    }

    // Add new student
    private static void addStudent() {
        sc.nextLine(); // consume newline
        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        System.out.print("Enter grade (0-100): ");
        int grade = sc.nextInt();

        if (grade < 0 || grade > 100) {
            System.out.println("Invalid grade! Please enter between 0 and 100.");
            return;
        }

        students.add(new Student(name, grade));
        System.out.println("Student added successfully!");
    }

    // View all students
    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }
        System.out.println("\n--- Student List ---");
        for (Student s : students) {
            System.out.println(s.getName() + " : " + s.getGrade());
        }
    }

    // Show statistics
    private static void showStatistics() {
        if (students.isEmpty()) {
            System.out.println("No student records to analyze!");
            return;
        }

        int sum = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        for (Student s : students) {
            int grade = s.getGrade();
            sum += grade;
            if (grade > highest) highest = grade;
            if (grade < lowest) lowest = grade;
        }

        double average = (double) sum / students.size();
        System.out.println("\n--- Statistics ---");
        System.out.println("Average Grade: " + average);
        System.out.println("Highest Grade: " + highest);
        System.out.println("Lowest Grade: " + lowest);
    }
}
