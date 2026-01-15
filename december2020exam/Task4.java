package december2020exam;


// Task 4: GCD of three numbers using while loop
public class Task4 {
    public static int gcd(int a, int b, int c) {
        int min = Math.min(a, Math.min(b, c));
        int gcd = 1;
        int i = 1;

        while (i <= min) {
            if (a % i == 0 && b % i == 0 && c % i == 0) {
                gcd = i;
            }
            i++;
        }

        return gcd;
    }

    public static void main(String[] args) {
        System.out.println(gcd(8, 12, 16));   // 4
        System.out.println(gcd(11, 17, 10));  // 1
        System.out.println(gcd(54, 26, 12));  // 2
        System.out.println(gcd(5, 10, 20));   // 5
    }
}
