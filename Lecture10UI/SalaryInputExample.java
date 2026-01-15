package Lecture10UI;

import javax.swing.JOptionPane;

public class SalaryInputExample {
    public static void main(String[] args) {
        // Prompt the user to enter their salary using a simple dialog.
        String salaryInput = JOptionPane.showInputDialog(
                null, 
                "Enter your salary:",
                "Salary Input",
                JOptionPane.QUESTION_MESSAGE);

        // Check if the input is null (cancelled) or empty.
        if (salaryInput == null || salaryInput.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    null, 
                    "No salary entered. Please enter a number.", 
                    "Input Error", 
                    JOptionPane.ERROR_MESSAGE);
        } else {
            try {
                // Try parsing the input as a double.
                double salary = Double.parseDouble(salaryInput);
                // Display the salary if it is valid.
                JOptionPane.showMessageDialog(
                        null, 
                        "Your salary is: " + salary, 
                        "Salary Info", 
                        JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException e) {
                // If parsing fails, notify the user about the invalid input.
                JOptionPane.showMessageDialog(
                        null, 
                        "Invalid input! Please enter a valid number.", 
                        "Input Error", 
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
