
import java.util.*;

public class ZeroOneKnapsack {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        int[] wt = new int[n], val = new int[n];
        System.out.println("Enter weight and value of each item:");
        for (int i = 0; i < n; i++) {
            wt[i] = sc.nextInt();
            val[i] = sc.nextInt();
        }
        System.out.print("Enter knapsack capacity: ");
        int cap = sc.nextInt();
        int[][] dp = new int[n + 1][cap + 1];
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= cap; w++) {
                dp[i][w] = dp[i - 1][w];
                if (wt[i - 1] <= w) {
                    dp[i][w] = Math.max(dp[i][w], val[i - 1] + dp[i - 1][w - wt[i - 1]]);
                }
            }
        }
        System.out.println("Maximum value: " + dp[n][cap]);
        System.out.print("Selected item numbers: ");
        int w = cap;
        for (int i = n; i >= 1; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                System.out.print(i + " ");
                w -= wt[i - 1];
            }
        }
        System.out.println();
        System.out.println("Time: O(n * capacity), space: O(n * capacity).");
    }
}
