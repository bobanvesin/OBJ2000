package examJune2024;

/**
 * Task 3. (15 points)
 *
 * Write a method that takes an integer number n as an argument.
 * If n is positive, the program should use a do-while loop to
 * write a countdown from n to n-5.
 *
 * If n is negative, the program should print the absolute value of n.
 *
 * E.g. 1: for n = 6, the program should write: 6,5,4,3,2,1
 * E.g. 2: for n = -7, the program should write: 7
 */
public class Task3 {

    /**
     * Prints a countdown (using a do-while loop) if the number is positive,
     * or prints the absolute value if the number is negative.
     *
     * @param n integer number provided as input.
     */
    public static void countdownOrAbsolute(int n) {
        // If n is positive, use a do-while loop to write a countdown from n to n-5
        if (n > 0) {
            int end = n - 5;   // We count down to n - 5
            int current = n;   // Start counting from n

            do {
                // Print the current number
                System.out.print(current);
                // Decrement current
                current--;

                // Print comma if we still have numbers left in the countdown
                if (current >= end) {
                    System.out.print(",");
                }
            }
            while (current >= end);

            // Move to next line after finishing
            System.out.println();

        } else {
            // n is negative or zero, so we print the absolute value
            // (The task specifies negative, but zero will also come here and print 0.)
            System.out.println(Math.abs(n));
        }
    }

    /**
     * Main method to test the countdownOrAbsolute method.
     */
    public static void main(String[] args) {
        // Test with n = 6 (positive)
        countdownOrAbsolute(6);   // Expected output: 6,5,4,3,2,1

        // Test with n = -7 (negative)
        countdownOrAbsolute(-7);  // Expected output: 7

        // Test with n = 0 (edge case not explicitly specified in the task)
        countdownOrAbsolute(0);   // Expected output: 0
    }
}
