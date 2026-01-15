package exam;

public class Task2 {
    public static void main(String[] args) {
        // Outer loop for rows (1 through 8)
        for (int row = 1; row <= 8; row++) {
            // Inner loop for columns ('A' through 'H')
            for (char col = 'A'; col <= 'H'; col++) {
                // Print each cell followed by a space
                System.out.print(col + "" + row + " ");
            }
            // After each row, print a newline
            System.out.println();
        }
    }
}
