package lecture02;

import javax.swing.JOptionPane;

public class Examples{
    
    public static void main(String args[]){
        int x;
        int y = 7;
        int z, m, n;
        int a = 1, b = 2, c;
        boolean isItPayday = false;
        boolean isBigger = b > a;
        final double PI = 3.14;
        char myMiddleInitial = 'M';
        String text = "hksgdf kjsdgf";
        System.out.println(text);
        System.out.println("text");
        
        y = b + 4;
        isBigger = (7-5) > b;
    
        int creditDays = 30;
        JOptionPane.showMessageDialog (null, "Every bill is due in " + creditDays + " days");
        
    }
}
