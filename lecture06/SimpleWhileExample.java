package lecture06;

import java.util.Scanner;

public class SimpleWhileExample {

    public static void main(String args[]) {
        // Print out numbers up to 10 using while loop
        int i = 21;
        while (i <= 10) {
            System.out.println(i);
            i = i + 1;
        }

        // Print out the sum of first n numbers using while loop
        int sum = 0, n;
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter number n: ");
        n = keyboard.nextInt();

        int x = 1;
        while (x <= n) {
            sum = sum + x;
            x++;
        }

        System.out.println("Sum: " + sum);

        keyboard.close();
    }
}
