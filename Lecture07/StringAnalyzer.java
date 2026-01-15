package Lecture07;


import javax.swing.*;
import java.awt.*;

public class StringAnalyzer {
    public static void main(String[] args) {
        // Use SwingUtilities to ensure thread safety
        SwingUtilities.invokeLater(() -> {
            // Prompt user for input using JDialog
            String input = JOptionPane.showInputDialog(null, "Enter your text:");

            if (input != null && !input.isEmpty()) {
                // Analysis
                int wordCount = input.split("\\s+").length;
                int characterCount = input.replace(" ", "").length();
                int lineCount = input.split("\\r?\\n").length;
                int lengthWithSpaces = input.length();

                // Create a JDialog to show results
                JDialog dialog = new JDialog();
                dialog.setLayout(new GridLayout(5, 1));
                dialog.add(new JLabel("Word count: " + wordCount));
                dialog.add(new JLabel("Character count (without spaces): " + characterCount));
                dialog.add(new JLabel("Line count: " + lineCount));
                dialog.add(new JLabel("Overall length (with spaces): " + lengthWithSpaces));

                // Configure and show the dialog
                dialog.setTitle("String Analysis");
                dialog.setSize(300, 200);
                dialog.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                dialog.setLocationRelativeTo(null);
                dialog.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "No text entered.");
            }
        });
    }
}
