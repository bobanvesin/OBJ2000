package december2020exam;


// Task 5: Special concatenate
public class Task5 {
    public static String specialConcatenate(String str1, String str2) {
        return str1.substring(1) + str2.substring(1);
    }

    public static void main(String[] args) {
        System.out.println(specialConcatenate("Hello", "There")); // ellohere
        System.out.println(specialConcatenate("java", "code"));   // avaode
        System.out.println(specialConcatenate("shotl", "java"));  // hotlava
    }
}
