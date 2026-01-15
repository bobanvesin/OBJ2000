package examJune2024;

/**
 * Task 4 (10 points)
 * Write a Java program that reads a volume in gallons from the user and converts
 * it to liters using the formula: liters = gallons * 3.785.
 *
 * E.g. 1: If gallons is 1, the method returns 3.785.
 * E.g. 2: If gallons is 5, the method returns 18.925.
 */

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for the volume in gallons
        System.out.print("Enter volume in gallons: ");
        double gallons = scanner.nextDouble();

        // Convert gallons to liters using the given formula
        double liters = gallons * 3.785;

        // Print out the result
        System.out.println(gallons + " gallon(s) is " + liters + " liter(s).");

        scanner.close();
    }
}
