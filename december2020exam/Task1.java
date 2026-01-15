package december2020exam;

import java.util.Scanner;

// Task 1: Calculate percentage
public class Task1 {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter total number of questions: ");
        int totalQuestions = scanner.nextInt();
        
        System.out.print("Enter number of correct answers: ");
        int numRight = scanner.nextInt();

        double percentage =  ( (double)numRight / (double)totalQuestions) * 100;
        System.out.printf("Result: %.1f%%\n", percentage);
    }
}
