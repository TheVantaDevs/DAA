
import java.util.*;

public class KnapsackMultipleCases {

    static int knapsack(int[] wt, int[] val, int cap) {
        int n = wt.length;
        int[][] dp = new int[n + 1][cap + 1];
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= cap; w++) {
                dp[i][w] = dp[i - 1][w];
                if (wt[i - 1] <= w) {
                    dp[i][w] = Math.max(dp[i][w], val[i - 1] + dp[i - 1][w - wt[i - 1]]);
                }
            }
        }
        return dp[n][cap];
    }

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
        System.out.print("Enter number of test cases (capacities): ");
        int t = sc.nextInt();
        for (int i = 1; i <= t; i++) {
            System.out.print("Enter capacity for test case " + i + ": ");
            int cap = sc.nextInt();
            System.out.println("Maximum value = " + knapsack(wt, val, cap));
        }
    }
}
