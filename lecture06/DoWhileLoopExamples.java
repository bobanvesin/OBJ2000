package lecture06;


public class DoWhileLoopExamples {
    
    public static void main(String[] args) {
        // Simple do-while loop: prints numbers from 1 to 5
        int count = 1;
        do {
            System.out.println("Simple do-while loop iteration: " + count);
            count++;
        } while (count <= 5);
        
        
    
        // Slightly more complex do-while loop: iterating over array until a condition is met
        int[] numbers = {1, 2, 3, 4, 5};
        int i = 0;
        do {
            if (numbers[i] > 3) break; // Exits loop if number is greater than 3
            System.out.println("Array element: " + numbers[i]);
            i++;
        } while (i < numbers.length);
    }
}
