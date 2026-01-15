package Lecture9Inheritance;

public class Zoo {
    public static void main(String[] args) {
        Bird bird = new Bird("Parrot", 5);
        Fish fish = new Fish("Goldfish", 2);

        bird.eat();       // Inherited from Animal
        bird.sound();     // Overridden in Bird
        bird.fly();       // Specific to Bird

        fish.eat();       // Inherited from Animal
        fish.sound();     // Overridden in Fish
        fish.swim();      // Implemented from Swimmable interface
    }
}
