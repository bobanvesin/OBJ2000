package Lecture9Inheritance;


public class Fish extends Animal implements Swimmable {
    public Fish(String name, int age) {
        super(name, age);
    }

    @Override
    public void sound() {
        System.out.println(getName() + " cannot make sound.");
    }

    @Override
    public void swim() {
        System.out.println(getName() + " is swimming.");
    }
}
