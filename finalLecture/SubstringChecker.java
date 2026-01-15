package finalLecture;

/*
 * Task:
 * Write a method that takes two strings as input:
 * 1. A full text string
 * 2. A keyword to search for
 *
 * The method should check if the keyword is a substring of the full text.
 * It should return:
 * - "Match found!" if the keyword is found
 * - "No match." if the keyword is not found
 *
 * Method signature:
 * public static String checkSubstring(String text, String keyword)
 *
 * Example:
 * checkSubstring("Java programming is fun", "programming") → "Match found!"
 * checkSubstring("Hello world", "test") → "No match."
 */

public class SubstringChecker {

    public static String checkSubstring(String text, String keyword) {
        if (text.contains(keyword)) {
            return "Match found!";
        } else {
            return "No match.";
        }
    }

    public static void main(String[] args) {
        // Example test cases
        System.out.println(checkSubstring("Java programming is fun", "programming"));  // Match found!
        System.out.println(checkSubstring("Hello world", "test"));                    // No match.
    }
}
