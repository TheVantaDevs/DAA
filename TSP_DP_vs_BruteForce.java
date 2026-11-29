
import java.util.*;

public class TSP_DP_vs_BruteForce {

    static int brute(int[][] c, boolean[] used, int current, int count, int cost) {
        int n = c.length;
        if (count == n) {
            return cost + c[current][0];
        }
        int best = Integer.MAX_VALUE;
        for (int next = 1; next < n; next++) {
            if (!used[next]) {
                used[next] = true;
                best = Math.min(best, brute(c, used, next, count + 1, cost + c[current][next]));
                used[next] = false;
            }
        }
        return best;
    }

    static int dpTsp(int[][] c) {
        int n = c.length, size = 1 << n, INF = 1000000000;
        int[][] dp = new int[size][n];
        for (int[] row : dp) {
            Arrays.fill(row, INF);
        }
        dp[1][0] = 0;
        for (int mask = 1; mask < size; mask++) {
            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) != 0 && dp[mask][u] < INF) {
                    for (int v = 0; v < n; v++) {
                        if ((mask & (1 << v)) == 0) {
                            dp[mask | (1 << v)][v] = Math.min(dp[mask | (1 << v)][v], dp[mask][u] + c[u][v]);
                        }
                    }
                }
            }
        }
        int ans = INF;
        for (int i = 1; i < n; i++) {
            ans = Math.min(ans, dp[size - 1][i] + c[i][0]);
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of cities (2 to 10): ");
        int n = sc.nextInt();
        if (n < 2 || n > 10) {
            System.out.println("Enter between 2 and 10.");
            return;
        }
        int[][] c = new int[n][n];
        System.out.println("Enter cost matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                c[i][j] = sc.nextInt();
            }
        }
        boolean[] used = new boolean[n];
        used[0] = true;
        long start = System.nanoTime();
        int b = brute(c, used, 0, 1, 0);
        long bruteTime = System.nanoTime() - start;
        start = System.nanoTime();
        int d = dpTsp(c);
        long dpTime = System.nanoTime() - start;
        System.out.println("Brute-force minimum cost: " + b + " (" + bruteTime + " ns)");
        System.out.println("DP minimum cost: " + d + " (" + dpTime + " ns)");
        System.out.println("Brute force: O(n!), DP: O(n^2 * 2^n).");
    }
}
