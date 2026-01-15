package Lecture9Inheritance;

// Base class demonstrating Encapsulation, Inheritance, and Polymorphism
public class Employee {
    private String name;
    private int id;

    // Constructor 1: basic employee
    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Constructor 2 (overloaded) - with default ID
    public Employee(String name) {
        this.name = name;
        this.id = 0; // default ID
        System.out.println("Overloaded constructor called for " + name);
    }

    // Getters and Setters - Encapsulation
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void showDetails() {
        System.out.println("Name: " + name + ", ID: " + id);
    }

    // Method for Polymorphism (can be overridden)
    public void performDuties() {
        System.out.println(name + " is performing general employee duties.");
    }
}
