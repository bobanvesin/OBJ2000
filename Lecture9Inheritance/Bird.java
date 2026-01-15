package Lecture9Inheritance;

public class Bird extends Animal {
    public Bird(String name, int age) {
        super(name, age);
    }

    @Override
    public void sound() {
        System.out.println(getName() + " chirps.");
    }

    public void fly() {
        System.out.println(getName() + " is flying.");
    }
}



