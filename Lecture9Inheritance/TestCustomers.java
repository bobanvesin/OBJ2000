package Lecture9Inheritance;

public class TestCustomers {
    public static void main(String[] args) {
        BusinessCustomer bc = new BusinessCustomer(1001, 5000.0, "TechCorp Inc.");
        PrivateCustomer pc = new PrivateCustomer(1002, 1200.0, "Alice Johnson");

        System.out.println("=== Business Customer ===");
        bc.display();

        System.out.println("\n=== Private Customer ===");
        pc.display();
    }
}
