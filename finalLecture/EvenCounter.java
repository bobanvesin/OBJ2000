package finalLecture;

/*
 * Task: Count Even Numbers in an Array
 *
 * Write a method that takes an array of integers and returns
 * the number of even elements in the array.
 *
 * Method signature:
 * public static int countEvenNumbers(int[] array)
 *
 * Example: {2, 7, 8, 9, 10} → 3
 */

public class EvenCounter {

    public static int countEvenNumbers(int[] array) {
        int count = 0;

        for (int number : array) {
            if (number % 2 == 0) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] data = {2, 7, 8, 9, 10};

        int result = countEvenNumbers(data);
        System.out.println("Number of even values: " + result);
    }
}
