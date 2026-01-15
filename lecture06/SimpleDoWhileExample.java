package lecture06;

import java.util.Scanner;

public class SimpleDoWhileExample {

    public static void main(String args[]) {
        // Print out numbers up to 10 using do-while loop
        int i = 21;
        do {
            System.out.println(i);
            i = i + 1;
        } while (i <= 10);

        // Print out the sum of first n numbers using do-while loop
        int sum = 0, n;
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter number n: ");
        n = keyboard.nextInt();

        int x = 1;
        do {
            sum = sum + x;
            x++;
        } while (x <= n);

        System.out.println("Sum: " + sum);

        keyboard.close();
    }
}
