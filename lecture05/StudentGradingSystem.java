package lecture05;
import java.util.Scanner;

public class StudentGradingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for marks
        System.out.print("Enter the student's marks (0 - 100): ");
        int marks = scanner.nextInt();

        // If-else-if ladder for grading
        if (marks < 50) {
            System.out.println("Grade: F (Fail)");
        } else if (marks >= 50 && marks < 60) { // Demonstrating AND operator
            System.out.println("Grade: D (Needs Improvement)");
        } else if (marks >= 60 && marks < 70) {
            System.out.println("Grade: C (Average)");
        } else if (marks >= 70 && marks < 80) {
            System.out.println("Grade: B (Good)");
        } else if (marks >= 80 && marks < 90) {
            System.out.println("Grade: A (Very Good)");
        } else if (marks >= 90 && marks <= 100) {
            System.out.println("Grade: A+ (Excellent)");
        } else {
            System.out.println("Invalid input! Marks should be between 0 and 100.");
        }

        scanner.close();
    }
}
