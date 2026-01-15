package examJune2024;

/**
 * Task 5. (15 points)
 *
 * Write a Java program that analyzes the input string using the method:
 *      public void analyzeString(String input){}
 * The analysis should include: the number of uppercase letters, the number
 * of lowercase letters, the string length, and the number of spaces.
 *
 * E.g.: if the input string is: "Madam, I’m Adam", the method should print:
 * • The string contains 2 uppercase letters!
 * • The string contains 7 lowercase letters!
 * • The string is 16 characters long!
 * • The string contains 2 spaces!
 */

import java.util.Scanner;

public class Task5 {

    /**
     * Analyzes the given input string and prints:
     * 1) Number of uppercase letters
     * 2) Number of lowercase letters
     * 3) String length
     * 4) Number of spaces
     *
     * @param input The string to analyze.
     */
    public void analyzeString(String input) {
        int uppercaseCount = 0;
        int lowercaseCount = 0;
        int spaceCount = 0;

        // Iterate over each character to count uppercase, lowercase, and spaces
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isUpperCase(c)) {
                uppercaseCount++;
            } else if (Character.isLowerCase(c)) {
                lowercaseCount++;
            }
            if (c == ' ') {
                spaceCount++;
            }
        }

        // Print the results
        System.out.println("The string contains " + uppercaseCount + " uppercase letters!");
        System.out.println("The string contains " + lowercaseCount + " lowercase letters!");
        System.out.println("The string is " + input.length() + " characters long!");
        System.out.println("The string contains " + spaceCount + " spaces!");
    }

    /**
     * Main method to test the analyzeString method.
     */
    public static void main(String[] args) {
        // Create a scanner to read from the user
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for a string
        System.out.print("Enter a string to analyze: ");
        String userInput = scanner.nextLine();

        // Create an instance of Task5 and analyze the input
        Task5 task5 = new Task5();
        task5.analyzeString(userInput);

        scanner.close();
    }
}
