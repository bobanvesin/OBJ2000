package exam;

public class Task1 {
    public static void main(String[] args) {
        System.out.println(nextOdd(25));  // Output: 27
        System.out.println(nextOdd(34));  // Output: 35
        System.out.println(nextOdd(-7));  // Output: -5
    }

    public static int nextOdd(int x) {
        // Check if x is odd
        if (x % 2 == 0) {
            // If x is even, add 2 to get the next odd number
            return x + 1;
        } else {
            // If x is odd, add 1 to get the next odd number
            return x + 2;
        }
    }
}

