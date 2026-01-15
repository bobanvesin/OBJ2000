package Lecture9Inheritance;


/// StudentAdvisor is another subclass
public class StudentAdvisor extends Employee {
    private int adviseeCount;

    public StudentAdvisor(String name, int id, int adviseeCount) {
        super(name, id);
        this.adviseeCount = adviseeCount;
    }
}
