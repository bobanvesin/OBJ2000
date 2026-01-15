package lecture01;

// File: Dog.java
public class Dog {
    private String name;
    private int age;
    private String breed;
    private String shotStatus;

    // Constructor
    public Dog(String name, int age, String breed, String shotStatus) {
        this.name = name;
        this.age = age;
        this.breed = breed;
        this.shotStatus = shotStatus;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getBreed() {
        return breed;
    }

    public String getShotStatus() {
        return shotStatus;
    }

    // Method to display dog details
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age + " years");
        System.out.println("Breed: " + breed);
        System.out.println("Shot Status: " + shotStatus);
        System.out.println();
    }
}
