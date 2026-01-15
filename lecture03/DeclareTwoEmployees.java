package lecture03;

public class DeclareTwoEmployees{
    
   public static void main(String[] args){
      Employee clerk = new Employee();
      Employee driver = new Employee();
      Employee receptionist = new Employee(123, "Peter", "Stock", 40000);
      
      clerk.setEmpNum(345);
      clerk.setEmpFirstName("Boban");
      clerk.setEmpLastName("Vesin");
      clerk.setEmpLastName("jshgdfj");
      
      driver.setEmpNum(567);
      driver.setEmpSalary(30000.5);
     
      System.out.println("The clerk's number is " +
        clerk.getEmpNum() + " and the driver's number is " +
        driver.getEmpNum());
      
      Employee manager = new Employee("John", "Smith"); 
      System.out.println("Name of new manager is: " +
        manager.getEmpFirstName() + " " +
        manager.getEmpLastName());
        
      String n = receptionist.getEmpFirstName();
      
   }
}
