package Lecture9Inheritance;

public class BusinessCustomer extends Customer {
    private String companyName;

    public BusinessCustomer(int id, double bal, String company) {
        super(id, bal);
        companyName = company;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Company: " + companyName);
    }
}
