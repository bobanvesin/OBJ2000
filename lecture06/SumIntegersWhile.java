package lecture06;

import java.util.Scanner;

public class SumIntegersWhile {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a positive integer to sum up to:");
        int n = scanner.nextInt();

        // Check for positive input
        while (n <= 0) {
            System.out.println("Please enter a positive integer:");
            n = scanner.nextInt();
        }

        int sum = 0;
        int i = 1;
        while (i <= n) {
            sum += i;
            i++;
        }

        System.out.println("The sum of the first " + n + " positive integers is: " + sum);
        scanner.close();
    }
}
