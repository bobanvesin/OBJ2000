package december2020exam;

import java.util.Scanner;
// Task 2: Sum of odd factorials
public class Task2 {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter value of k: ");
        int k = scanner.nextInt();
        long sum = 0;

        for (int i = 1; i <= 2 * k + 1; i += 2) {
            sum += i*i;
        }

        System.out.println("Sum S = " + sum);
    }
}
