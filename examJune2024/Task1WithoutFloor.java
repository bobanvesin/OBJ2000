package examJune2024;

/**
 * Task 1 (10 points)
 * Write a method that takes a double value (input) as an argument and returns
 * the biggest odd integer number smaller than the input number. For example:
 * For input = 25.2, the method returns 25.
 * For input = 7.0, the method returns 5.
 * For input = -5.75, the method returns -7.
 *
 * Note: This solution does NOT use the Math.floor method.
 */
public class Task1WithoutFloor {

    /**
     * Returns the biggest odd integer number strictly smaller than the given input,
     * without using Math.floor.
     *
     * The approach:
     * 1. Cast the double to an int to truncate towards zero.
     * 2. If the truncated value is greater than the input, decrement it by 1 to simulate flooring.
     * 3. If the candidate equals the input (i.e. the input is an integer), decrement it by 1
     *    to ensure the result is strictly smaller.
     * 4. If the candidate is even, decrement it by 1 to get an odd number.
     *
     * @param input the input double value.
     * @return the biggest odd integer strictly smaller than input.
     */
    public static int getBiggestOddIntegerSmallerThan(double input) {
        int candidate = (int) input;  // Truncates toward zero.
        
        // Adjust candidate for negative non-integer values.
        if (candidate > input) {
            candidate--;
        }
        
        // If input is an integer, we need the next smaller integer.
        if (candidate == input) {
            candidate--;
        }
        
        // Ensure the candidate is odd; if even, decrement by 1.
        if (candidate % 2 == 0) {
            candidate--;
        }
        
        return candidate;
    }
    
    /**
     * Main method to test the method with sample inputs.
     */
    public static void main(String[] args) {
        double[] testValues = {25.2, 7.0, -5.75};
        
        for (double value : testValues) {
            int result = getBiggestOddIntegerSmallerThan(value);
            System.out.printf("Input: %.2f  =>  Biggest odd integer smaller: %d%n", value, result);
        }
    }
}
