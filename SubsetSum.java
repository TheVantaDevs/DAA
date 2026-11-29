
import java.util.*;

public class SubsetSum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter non-negative elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Enter required sum: ");
        int sum = sc.nextInt();
        boolean[][] dp = new boolean[n + 1][sum + 1];
        for (int i = 0; i <= n; i++) {
            dp[i][0] = true;
        }
        for (int i = 1; i <= n; i++) {
            for (int s = 1; s <= sum; s++) {
                dp[i][s] = dp[i - 1][s];
                if (a[i - 1] <= s) {
                    dp[i][s] |= dp[i - 1][s - a[i - 1]];
                }
            }
        }
        System.out.println("Subset with sum " + sum + " exists: " + dp[n][sum]);
        System.out.println("Time: O(n * sum), space: O(n * sum).");
    }
}
