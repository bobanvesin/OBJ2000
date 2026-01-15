package lecture03;

public class ExampleMethods {

    // Method without arguments and without a return value
    public void printMessage() {
        System.out.println("This is a simple method.");
    }

    // Method with arguments that calculates something and prints values in the console
    public static void printSum(int a, int b) {
        int sum = a + b;
        System.out.println("The sum of " + a + " and " + b + " is: " + sum);
    }


    // Method with multiple arguments and returns an integer value
    public static int multiply(int a, int b) {
        return a * b;
    }

    // Method with multiple arguments and returns a string value
    public static String concatenateStrings(String str1, String str2) {
        return str1 + str2;
    }

    // Main method to test all the methods
    public static void main(String[] args) {
        ExampleMethods example = new ExampleMethods();
        
        System.out.println("Method examples ");
        // Test the simple method
        example.printMessage();

        // Test the method with arguments that prints values
        printSum(5, 7);
        // example.printSum(5); // do not have proper number of arguments
        // example.printSum(); // do not have proper number of arguments
        // example.printSum(5.6, 7.2); // do not have proper type of arguments
        int first = 5;
        int second = 19;
        printSum(first, second);

        // Test the method that returns an integer
        int product = multiply(4, 5);
        System.out.println("The product is: " + product);
        int formula = multiply(first, 5) + multiply(6, second);
        System.out.println("The formula result is: " + formula);

        // Test the method that returns a string
        String result = concatenateStrings("Hello, ", "World!");
        System.out.println(result);
        
        //same effect:
        System.out.println(concatenateStrings("Hello, ", "World!"));
    }
}
