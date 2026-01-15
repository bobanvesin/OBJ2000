package lecture05;

public class DecisionMakingExamples {

    public static void main(String[] args) {
        int number = 45;
        String day = "Monday";

        // Simple if statement
        if (number > 50){
            System.out.println("The number is greater than 50");
        }

        // If-else statement
        if (number % 2 == 0){
            System.out.println("The number is even");
        }else{
            System.out.println("The number is odd");
        }

        // If-else-if ladder
        if (number < 50) {
            System.out.println("The number is less than 50");
        } else if (number >= 50 && number <= 100) { // Demonstrating AND operator
            System.out.println("The number is between 50 and 100");
        } else {
            System.out.println("The number is greater than 100");
        }

        // Using OR operator
        number = 51;
        if (number < 30 || number > 70) {
            System.out.println("The number is either less than 30 or greater than 70");
        }

        // Switch statement example
        switch(day) {
            case "Monday":
                System.out.println("It's Monday! The week's first day.");
                break;
            case "Friday":
                System.out.println("It's Friday! Almost the weekend.");
                break;
            default:
                System.out.println("It's a regular day.");
        }
    }
}
