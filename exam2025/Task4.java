package exam;


import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);  // Create a Scanner object for input
        System.out.println("Enter temperature in Celsius:");  // Prompt user for input

        double celsius = scanner.nextDouble();  // Read user input as a double
        double fahrenheit = convertCelsiusToFahrenheit(celsius);  // Convert to Fahrenheit

        System.out.println(celsius + " Celsius is " + fahrenheit + " Fahrenheit.");  // Output the result

        scanner.close();  // Close the scanner
    }

    public static double convertCelsiusToFahrenheit(double celsius) {
        return 9 * celsius / 5 + 32;  // Apply the formula to convert Celsius to Fahrenheit
    }
}
