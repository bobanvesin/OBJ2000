package lecture06;
import java.util.Scanner;

public class WhileLoopExamples {
    
    public static void main(String[] args) {
        // Simple while loop: prints numbers from 1 to 5
        
        int count = 1;
        while (count <= 5) {
            System.out.println("Simple while loop iteration: " + count);
            count++;
        }
        
        // while loop that continuously prompts the user for input until an integer is provided. 
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter an integer:");

        // Loop until an integer is entered
        while (!scanner.hasNextInt()) {
            System.out.println("That's not an integer. Please enter an integer:");
            scanner.next(); // Read and discard the non-integer input
        }

        // At this point, an integer is entered
        int number = scanner.nextInt();
        System.out.println("Thank you! You entered: " + number);

        scanner.close();
        
        
        // More complex while loop: summing elements of an array
        int[] numbers = {1, 2, 3, 4, 5};
        int sum = 0;
        int i = 0;
        while (i < numbers.length) {
            sum += numbers[i];
            i++;
        }
        System.out.println("Sum of array elements: " + sum);
    }
}
