package finalLecture;

/*
 * Task 3: Print Multiples of 3 in a Range
 *
 * Write a method that takes two integers and prints all multiples of 3 between them (inclusive),
 * using a while loop.
 *
 * Then, write a program that:
 * 1. Prompts the user for the start and end numbers.
 * 2. Calls the method with the user’s input.
 *
 * Method signature:
 * public static void printMultiplesOfThree(int start, int end)
 *
 * Example:
 * Input: start = 5, end = 15
 * Output:
 * 6
 * 9
 * 12
 * 15
 */

import java.util.Scanner;

public class MultiplesOfThree {

    public static void printMultiplesOfThree(int start, int end) {
        // Ensure we start from the smaller number
        int current = Math.min(start, end);
        int stop = Math.max(start, end);

        // Move to the next multiple of 3 if needed
        while (current % 3 != 0) {
            current++;
        }

        // Print multiples of 3 in range
        while (current <= stop) {
            System.out.println(current);
            current += 3;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for input
        System.out.print("Enter start number: ");
        int start = scanner.nextInt();

        System.out.print("Enter end number: ");
        int end = scanner.nextInt();

        // Call the method
        printMultiplesOfThree(start, end);

        scanner.close();
    }
}
