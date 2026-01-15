package finalLecture;

/*
 * Task: Temperature Category
 *
 * Write a Java program that reads a temperature in Celsius from the user
 * and prints whether it is:
 * - "Cold" (below 10°C)
 * - "Moderate" (10–25°C)
 * - "Hot" (above 25°C)
 */

import java.util.Scanner;

public class TemperatureCategory {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask the user to enter temperature in Celsius
        System.out.print("Enter temperature in Celsius: ");
        double temp = scanner.nextDouble();

        // Determine and print the category
        if (temp < 10) {
            System.out.println("Cold");
        } else if (temp <= 25) {
            System.out.println("Moderate");
        } else {
            System.out.println("Hot");
        }

        scanner.close();
    }
}
