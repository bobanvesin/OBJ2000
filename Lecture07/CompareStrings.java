package Lecture07;

import java.util.Scanner;
public class CompareStrings{
    
   public static void main(String[] args){
      String password = "Carmen";
      String enteredPassword;
      Scanner input = new Scanner(System.in);
      System.out.print("Enter your password > ");
      enteredPassword = input.nextLine();
      
      if(password.equals(enteredPassword))
         System.out.println("Entered password is correct ");
      else
         System.out.println("Entered password is not correct ");
   }
   
}
