package lecture06;

import java.util.Scanner;

public class SumIntegersDoWhile {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        // Ensure the user inputs a positive integer
        do {
            System.out.println("Enter a positive integer to sum up to:");
            while (!scanner.hasNextInt()) {
                System.out.println("That's not an integer. Please enter a positive integer:");
                scanner.next(); // Discard non-integer input
            }
            n = scanner.nextInt();
        } while (n <= 0);

        int sum = 0;
        int i = 1;
        do {
            sum += i;
            i++;
        } while (i <= n);

        System.out.println("The sum of the first " + n + " positive integers is: " + sum);
        scanner.close();
    }
}
