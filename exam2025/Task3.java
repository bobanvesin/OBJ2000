package exam;

public class Task3 {
    public static void main(String[] args) {
        processNumber(6); // Test with an even number
        processNumber(7); // Test with an odd number
    }

    public static void processNumber(int n) {
        if (n % 2 == 0) {
            // n is even, so calculate and print the next 5 even numbers
            int currentNumber = n + 2; // Start with the next even number
            while (currentNumber <= n + 10) {
                System.out.print(currentNumber + " ");
                currentNumber += 2; // Move to the next even number
            }
            System.out.println(); // Move to the next line after printing
        } else {
            // n is odd, so multiply n by 25 and print the result
            System.out.println(n * 25);
        }
    }
}
