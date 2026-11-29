
import java.util.*;

public class Fibonacci {

    static long recursive(int n) {
        if (n <= 1) {
            return n;
        }
        return recursive(n - 1) + recursive(n - 2);
    }

    static long dynamic(int n) {
        if (n <= 1) {
            return n;
        }
        long[] dp = new long[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n (0 to 45): ");
        int n = sc.nextInt();
        if (n < 0 || n > 45) {
            System.out.println("Enter n from 0 to 45.");
            return;
        }
        long start = System.nanoTime();
        long r = recursive(n);
        long recursiveTime = System.nanoTime() - start;
        start = System.nanoTime();
        long d = dynamic(n);
        long dpTime = System.nanoTime() - start;
        System.out.println("Recursive result: " + r + ", time: " + recursiveTime + " ns");
        System.out.println("DP result: " + d + ", time: " + dpTime + " ns");
        System.out.println("Recursive time is O(2^n), DP time O(n); DP space O(n).");
    }
}
