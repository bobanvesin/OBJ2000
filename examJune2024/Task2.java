package examJune2024;

/**
 * Task 2. (15 points)
 *
 * Write a Java program that uses two for loops to print out a pyramid of numbers.
 * The pyramid should have a number of rows equal to the height specified by the user.
 * Each row should display incrementing numbers starting from 1.
 * For example, if the user specifies a height of 4, the pyramid printed should look like this:
 *
 * 1
 * 1 2
 * 1 2 3
 * 1 2 3 4
 *
 * The program should prompt the user to enter the desired height and then output the pyramid accordingly.
 * Each level of the pyramid should have increasing numbers starting from 1, up to the number of the row.
 */

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Prompt the user
        System.out.print("Enter the desired height of the pyramid: ");
        int height = scanner.nextInt();
        
        // Outer loop for the rows
        for (int row = 1; row <= height; row++) {
            // Inner loop for printing numbers in each row
            for (int num = 1; num <= row; num++) {
                System.out.print(num + " ");
            }
            // Move to the next line
            System.out.println();
        }
        
        scanner.close();
    }
}
