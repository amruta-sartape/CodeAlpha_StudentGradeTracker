import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    // Student class to hold student info
    static class Student {
        private String name;
        private double grade;

        public Student(String name, double grade) {
            this.name = name;
            this.grade = grade;
        }

        public String getName() {
            return name;
        }

        public double getGrade() {
            return grade;
        }

        public void setGrade(double grade) {
            this.grade = grade;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("=== Student Grade Tracker ===");

        while (true) {
            System.out.print("\nEnter student name (or type 'exit' to finish): ");
            String name = scanner.nextLine().trim();

            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            if (name.isEmpty()) {
                System.out.println("Name cannot be empty. Please try again.");
                continue;
            }

            if (isDuplicateName(students, name)) {
                System.out.println("Student name already exists. Please enter a unique name.");
                continue;
            }

            System.out.print("Enter grade for " + name + ": ");
            double grade = -1;

            while (true) {
                try {
                    String input = scanner.nextLine();
                    grade = Double.parseDouble(input);

                    if (grade < 0 || grade > 100) {
                        System.out.print("Invalid grade! Enter a grade between 0 and 100: ");
                    } else {
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.print("Invalid input! Please enter a numeric grade: ");
                }
            }

            students.add(new Student(name, grade));
            System.out.println("Added student: " + name + " with grade: " + grade);
        }

        if (students.isEmpty()) {
            System.out.println("\nNo student data entered.");
        } else {
            displaySummary(students);
        }

        scanner.close();
    }

    // Check for duplicate student name
    private static boolean isDuplicateName(ArrayList<Student> students, String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    // Display summary report
    private static void displaySummary(ArrayList<Student> students) {
        System.out.println("\n=== Summary Report ===");

        double total = 0;
        double highest = students.get(0).getGrade();
        double lowest = students.get(0).getGrade();

        for (Student s : students) {
            double grade = s.getGrade();
            total += grade;

            if (grade > highest) highest = grade;
            if (grade < lowest) lowest = grade;

            System.out.printf("Student: %-15s Grade: %.2f%n", s.getName(), grade);
        }

        double average = total / students.size();

        System.out.println("\nStatistics:");
        System.out.printf("Average Grade: %.2f%n", average);
        System.out.printf("Highest Grade: %.2f%n", highest);
        System.out.printf("Lowest Grade: %.2f%n", lowest);
    }
}
