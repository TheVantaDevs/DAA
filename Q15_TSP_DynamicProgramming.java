
import java.util.*;

public class Q15_TSP_DynamicProgramming {

    static int tsp(int[][] cost) {
        int n = cost.length, size = 1 << n, INF = 1000000000;
        int[][] dp = new int[size][n];
        for (int[] row : dp) {
            Arrays.fill(row, INF);
        }
        dp[1][0] = 0; // Start from city 0
        for (int mask = 1; mask < size; mask++) {
            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) == 0 || dp[mask][u] == INF) {
                    continue;
                }
                for (int v = 0; v < n; v++) {
                    if ((mask & (1 << v)) == 0) {
                        int next = mask | (1 << v);
                        dp[next][v] = Math.min(dp[next][v], dp[mask][u] + cost[u][v]);
                    }
                }
            }
        }
        int answer = INF, full = size - 1;
        for (int i = 1; i < n; i++) {
            answer = Math.min(answer, dp[full][i] + cost[i][0]);
        }
        return answer;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of cities (2 to 15): ");
        int n = sc.nextInt();
        if (n < 2 || n > 15) {
            System.out.println("Enter between 2 and 15.");
            return;
        }
        int[][] cost = new int[n][n];
        System.out.println("Enter cost matrix (0 on diagonal):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                cost[i][j] = sc.nextInt();
            }
        }
        System.out.println("Minimum tour cost: " + tsp(cost));
        System.out.println("DP time: O(n^2 * 2^n), space: O(n * 2^n).");
    }
}
