package december2020exam;


// Task 3: First multiple greater than b using while loop
public class Task3 {
    public static int firstMultiple(int a, int b) {
        int multiple = a;
        while (multiple <= b) {
            multiple += a;
        }
        return multiple;
    }

    public static void main(String[] args) {
        System.out.println(firstMultiple(2, 8));  // 10
        System.out.println(firstMultiple(3, 5));  // 6
        System.out.println(firstMultiple(6, 4));  // 6
    }
}