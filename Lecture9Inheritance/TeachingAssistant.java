package Lecture9Inheritance;


// TeachingAssistant is another subclass of Employee
public class TeachingAssistant extends Employee {
    private int labHours;

    public TeachingAssistant(String name, int id, int labHours) {
        super(name, id);
        this.labHours = labHours;
    }

    @Override
    public void performDuties() {
        System.out.println(getName() + " is assisting in labs for " + labHours + " hours");
    }
}
