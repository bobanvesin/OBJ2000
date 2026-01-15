package exam;


public class Task5 {

    public static void main(String[] args) {
        // Directly call the static method on the class
        printNumberOfDigitsAndLetters("I am 25 years old");
        printNumberOfDigitsAndLetters("Hello, World! 123");
    }

    public static void printNumberOfDigitsAndLetters(String input) {
        int digitCount = 0;
        int letterCount = 0;

        // Iterate over each character in the string
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            // Check if the character is a digit
            if (Character.isDigit(ch)) {
                digitCount++;
            }
            // Check if the character is a letter
            else if (Character.isLetter(ch)) {
                letterCount++;
            }
        }

        // Print the results
        System.out.println("The line contains " + digitCount + " digits and " + letterCount + " letters!");
    }
}
