package finalLecture;

/*
 * Task: Even/Odd Checker
 *
 * Write a Java program that asks the user to enter an integer.
 * The program should then check whether the number is even or odd
 * and print an appropriate message.
 *
 * Example Output:
 * Enter a number: 7
 * The number is odd.
 */

import java.util.Scanner;

public class EvenOddChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask the user for input
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // Check if the number is even or odd
        if (number % 2 == 0) {
            System.out.println("The number is even.");
        } else {
            System.out.println("The number is odd.");
        }

        scanner.close();
    }
}
