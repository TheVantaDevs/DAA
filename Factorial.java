
import java.util.*;

public class Factorial {

    static long iterative(int n) {
        long ans = 1;
        for (int i = 2; i <= n; i++) {
            ans *= i;
        }
        return ans;
    }

    static long recursive(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * recursive(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative number (0 to 20): ");
        int n = sc.nextInt();
        if (n < 0 || n > 20) {
            System.out.println("Please enter a number from 0 to 20.");
            return;
        }
        System.out.println("Iterative factorial: " + iterative(n));
        System.out.println("Recursive factorial: " + recursive(n));
        System.out.println("Time: O(n) for both; iterative space O(1), recursive space O(n).");
    }
}
