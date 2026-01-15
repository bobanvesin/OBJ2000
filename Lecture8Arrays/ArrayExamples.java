package Lecture8Arrays;


public class ArrayExamples {

    public static void main(String[] args) {
        // Declare and instantiate an array of integers
        int[] intArray = new int[5];

        // Initialize the array
        for (int i = 0; i < intArray.length; i++) {
            intArray[i] = i * 2; // Assign values to each element
        }

        // Declare, instantiate, and initialize an array of strings in one line
        String[] stringArray = {"Hello", "World", "This", "Is", "Java"};

        // Access and modify elements in the array
        intArray[2] = 10; // Change the value of the third element
        stringArray[4] = "Arrays"; // Change the value of the last element

        // Iterate over the integer array using a for loop
        System.out.println("Integer array:");
        for (int i = 0; i < intArray.length; i++) {
            System.out.println("Element at index " + i + ": " + intArray[i]);
        }

        // Enhanced for loop (for-each loop) to iterate through the string array
        System.out.println("\nString array:");
        for (String element : stringArray) {
            System.out.println(element);
        }

        // Declare and initialize a multidimensional array
        int[][] multiArray = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // Access an element from the multidimensional array
        System.out.println("\nElement at multiArray[1][2]: " + multiArray[1][2]);

        // Iterate over a multidimensional array
        System.out.println("\nMultidimensional array:");
        for (int i = 0; i < multiArray.length; i++) {
            for (int j = 0; j < multiArray[i].length; j++) {
                System.out.print(multiArray[i][j] + " ");
            }
            System.out.println(); // New line after each row
        }
    }
}
