package Lecture07;


import java.util.Scanner;

public class StringManipulator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a sentence to reverse its words: ");
        String input = scanner.nextLine();
        
        // Use custom method to reverse the words in the sentence
        String reversed = reverseWords(input);
        
        // Output the result
        System.out.println("Original sentence: " + input);
        System.out.println("Reversed sentence: " + reversed);
        
        scanner.close();
    }
    
    /**
     * Reverses the order of words in a sentence.
     *
     * @param sentence The sentence to reverse the words of.
     * @return A string with the words in reversed order.
     */
    public static String reverseWords(String sentence) {
        String[] words = sentence.split("\\s+");
        StringBuilder reversedSentence = new StringBuilder();
        
        for (int i = words.length - 1; i >= 0; i--) {
            reversedSentence.append(words[i]);
            reversedSentence.append(' '); // Append a space after each word
        }
        
        // Remove the trailing space
        return reversedSentence.toString().trim();
    }
}
