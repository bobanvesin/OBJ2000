package lecture02;

public class VariablesAndExpressions {

    // Constants: Use 'final' keyword
    private static final double PI = 3.14159;
    private static final String WELCOME_MESSAGE = "Welcome to Java!";

    public static void main(String[] args) {

        // Declaring and initializing individual variables
        int age = 25;
        double salary = 45000.50;
        char grade = 'A';
        boolean isActive = true;

        // Declaring multiple variables of the same type
        int x = 10, y = 20, z = 30;

        // Declaring first, then initializing
        String name;
        name = "John Doe";

        // Printing initial values
        System.out.println("Initial values:");
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Grade: " + grade);
        System.out.println("Is Active: " + isActive);
        System.out.println("Name: " + name);
        System.out.println("Constants: PI = " + PI + ", Welcome Message = " + WELCOME_MESSAGE);

        // Assigning new values to variables
        age = 30;
        salary = 50000.75;
        grade = 'B';
        isActive = false;
        name = "Jane Doe";

        // Printing updated values
        System.out.println("\nUpdated values:");
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Grade: " + grade);
        System.out.println("Is Active: " + isActive);
        System.out.println("Name: " + name);

        // Simple expressions
        int product; 
        int sum = x + y + z;
        double average = sum / 3.0;
        product = x * y * z;

        System.out.println("\nSimple Expressions:");
        System.out.println("Sum of x, y, z: " + sum);
        System.out.println("Average of x, y, z: " + average);
        System.out.println("Product of x, y, z: " + product);

        // More complicated expressions
        double circleArea = PI * Math.pow(10, 2); // Area of a circle with radius 10
        double compoundInterest = salary * Math.pow((1 + 0.05), 3); // Compound interest for 3 years at 5%
        boolean isEligible = (age > 18 && isActive) || grade == 'A';

        System.out.println("\nMore Complicated Expressions:");
        System.out.println("Area of a circle with radius 10: " + circleArea);
        System.out.println("Compound interest on salary after 3 years at 5%: " + compoundInterest);
        System.out.println("Is eligible based on conditions: " + isEligible);
    }
}
