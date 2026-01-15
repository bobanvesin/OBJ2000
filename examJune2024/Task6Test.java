package examJune2024;


public class Task6Test {
    public static void main(String[] args) {

        // Task 6.11: Create instances of one Actor and one Director
        Actors actor1 = new Actors(101, "Tom", "Hanks", 65,
                "Drama", true);

        Directors director1 = new Directors(201, "Steven", "Spielberg", 74,
                "The Fabelmans");

        // Print details from both

        // Print actor’s details (will use the overridden print method)
        System.out.println("--- Actor's Information ---");
        actor1.print();  // Should include first name, last name, age, genre, availability

        System.out.println();

        // Print director’s details (demonstrating polymorphism)
        System.out.println("--- Director's Basic Information ---");
        director1.print();  // Prints only first and last name

        System.out.println("--- Director's Full Information ---");
        director1.printFullInfo(); // Prints everything including last movie directed
    }
}