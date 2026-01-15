package lecture02;

import java.util.Scanner;

public class MultipleInputOutput {
    
    public static void main(String[] args) {
        // Creating a Scanner object for reading input from the console
        Scanner scanner = new Scanner(System.in);

        // Declaring various types of variables
        int integerVariable;
        double doubleVariable;
        char charVariable;
        String stringVariable;
        boolean booleanVariable;

        // Reading integer value
        System.out.print("Enter an integer value: ");
        integerVariable = scanner.nextInt();

        // Reading double value
        System.out.print("Enter a double value: ");
        doubleVariable = scanner.nextDouble();

        // Reading a character
        System.out.print("Enter a single character: ");
        charVariable = scanner.next().charAt(0);

        // Clearing the scanner's buffer
        scanner.nextLine();

        // Reading a string
        System.out.print("Enter a string: ");
        stringVariable = scanner.nextLine();

        // Reading a boolean value
        System.out.print("Enter a boolean value (true or false): ");
        booleanVariable = scanner.nextBoolean();

        // Performing some operations
        int sum = integerVariable + (int) doubleVariable;
        boolean comparisonResult = doubleVariable > integerVariable;

        // Displaying the results
        System.out.println("You entered integer: " + integerVariable);
        System.out.println("You entered double: " + doubleVariable);
        System.out.println("You entered character: " + charVariable);
        System.out.println("You entered string: " + stringVariable);
        System.out.println("You entered boolean: " + booleanVariable);

        // Displaying the results of operations
        System.out.println("Sum of integer and double (as integer): " + sum);
        System.out.println("Is the double greater than the integer? " + comparisonResult);

        // Closing the scanner
        scanner.close();
    }
}
