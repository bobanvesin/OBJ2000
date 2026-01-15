package lecture06;

public class ForLoopExamples {
    
    public static void main(String[] args) {
       
        // Simple for loop: prints numbers from 1 to 5
        for (int i = 1; i <= 5; i++) {
            System.out.println("Simple loop iteration: " + i);
        }
        

        // For loop to calculate factorial of 5
        int n = 5;
        int factorial = 1;
        for (int i = 2; i <= n; i++) {
            factorial = factorial * i;
        }
        System.out.println("Factorial of " + n + ": " + factorial);
        
        // More complex for loop: iterating over an array
        int[] numbers = {1, 2, 3, 4, 5};
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
        }
        System.out.println("Array element: " + sum);

        // Nested for loop: printing names of the chess board squares
        for (char c = 'A'; c <= 'H'; c++) {
            for (int i = 1; i <= 8; i++) {
                System.out.print(c + "" + i + " ");
            }
            System.out.println(); // Moves to the next line after printing each row
        }
    }
}
