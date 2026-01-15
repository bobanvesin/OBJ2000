package Lecture07;


import java.util.Scanner;

public class StringCaseTransformer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String input = scanner.nextLine();

        // Sentence case
        String sentenceCase = input.substring(0, 1).toUpperCase() + input.substring(1).toLowerCase();

        // Upper case
        String upperCase = input.toUpperCase();

        // Lower case
        String lowerCase = input.toLowerCase();

        // Output Results
        System.out.println("Sentence Case: " + sentenceCase);
        System.out.println("Upper Case: " + upperCase);
        System.out.println("Lower Case: " + lowerCase);

        scanner.close();
    }
}
