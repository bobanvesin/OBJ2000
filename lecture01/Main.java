package lecture01;

public class Main {
    public static void main(String[] args) {
        // Creating instances of Dog class
        Dog ginger = new Dog("Ginger", 6, "Akita", "Up to date");
        Dog bowser = new Dog("Bowser", 2, "Retriever", "Up to date");
        Dog roxy = new Dog("Roxy", 1, "Beagle", "Up to date");

        // Display details of each dog
        ginger.displayDetails();
        bowser.displayDetails();
        roxy.displayDetails();
    }
}
