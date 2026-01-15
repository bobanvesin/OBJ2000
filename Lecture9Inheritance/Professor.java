package Lecture9Inheritance;


// Professor is a specialized type of Employee - Inheritance
public class Professor extends Employee {
    private String subject;

    public Professor(String name, int id, String subject) {
        super(name, id);
        this.subject = subject;
    }

    // Overriding performDuties - Polymorphism
    @Override
    public void performDuties() {
        System.out.println(getName() + " is teaching " + subject);
    }
}
