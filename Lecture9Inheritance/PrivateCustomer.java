package Lecture9Inheritance;

public class PrivateCustomer extends Customer {
    private String fullName;

    public PrivateCustomer(int id, double bal, String name) {
        super(id, bal);
        fullName = name;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Private Customer Name: " + fullName);
    }
}
