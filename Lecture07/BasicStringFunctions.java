package Lecture07;

public class BasicStringFunctions {
    public static void main(String[] args) {
        // String Initialization
        String str1 = "Hello";
        String str2 = "World";

        // String Concatenation
        String str3 = str1 + ", " + str2 + "!";
        System.out.println(str3);
        System.out.println("World"); 
        
        // String Methods
        int length = str3.length();
        char charAtPosition = str3.charAt(1);
        String substring = str3.substring(7, 4);

        // Output Results
        System.out.println("Concatenated String: " + str3);
        System.out.println("Length of String: " + length);
        System.out.println("Character at Position 1: " + charAtPosition);
        System.out.println("Substring from 0 to 5: " + substring);
    }
}
