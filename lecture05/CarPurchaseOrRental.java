package lecture05;

import java.util.Scanner;

public class CarPurchaseOrRental{

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Do you want to (1) Buy or (2) Rent a car?");
        System.out.print("Enter 1 for Buy, 2 for Rent: ");
        
        int choice = getIntInput(scanner);

        if (choice == 1) {
            showCarPrices();
        } else if (choice == 2) {
            showRentalOptions(scanner);
        } else {
            System.out.println("Invalid choice. Exiting program.");
        }

        scanner.close();
    }

    private static void showCarPrices() {
        System.out.println("\nAvailable Cars for Purchase:");
        System.out.println("- Toyota Corolla: $25,000");
        System.out.println("- Honda Civic: $26,500");
        System.out.println("- BMW 3 Series: $42,000");
        System.out.println("- Tesla Model 3: $45,000");
    }

    private static void showRentalOptions(Scanner scanner) {
        System.out.println("\nWhich type of car do you want to rent?");
        System.out.println("1. CUV");
        System.out.println("2. Hatchback");
        System.out.println("3. Sedan");
        System.out.print("Enter your choice (1-3): ");

        int carTypeChoice = getIntInput(scanner);
        showCarsForSelectedType(carTypeChoice);
    }

    private static void showCarsForSelectedType(int type) {
        System.out.println();
        switch (type) {
            case 1 -> {
                System.out.println("Available CUVs for Rent:");
                System.out.println("- Toyota RAV4: $50/day");
                System.out.println("- Honda CR-V: $55/day");
                System.out.println("- BMW X3: $90/day");
            }
            case 2 -> {
                System.out.println("Available Hatchbacks for Rent:");
                System.out.println("- Ford Fiesta: $35/day");
                System.out.println("- Volkswagen Golf: $40/day");
                System.out.println("- Honda Fit: $38/day");
            }
            case 3 -> {
                System.out.println("Available Sedans for Rent:");
                System.out.println("- Toyota Camry: $45/day");
                System.out.println("- Honda Accord: $50/day");
                System.out.println("- Mercedes C-Class: $85/day");
            }
            default -> System.out.println("Invalid choice. No cars available.");
        }
    }

    private static int getIntInput(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a valid number: ");
            scanner.next(); // Discard invalid input
        }
        return scanner.nextInt();
    }
}
