package Lecture9Inheritance;

public class Customer{
    
   private int idNumber;
   private double balanceOwed;
   
   public Customer(int id, double bal){
      idNumber = id;
      balanceOwed = bal;
   }
   
   public void display(){
      System.out.println("Customer #" + idNumber +
        " Balance $" + balanceOwed);
   }
   
    public double getBalanceOwed(){
        return balanceOwed;
    } 
    
    public void setBalanceOwed(double balance){
        balanceOwed = balance;
    }
   
   public void display(int i){
        System.out.println("Customer #" + idNumber +
        " Balance $" + balanceOwed + ", code:" + i);
   }
   
}
