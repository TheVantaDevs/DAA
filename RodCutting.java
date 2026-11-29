
import java.util.*;

public class RodCutting {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rod length: ");
        int n = sc.nextInt();
        int[] price = new int[n + 1];
        System.out.println("Enter price for each length from 1 to " + n + ":");
        for (int i = 1; i <= n; i++) {
            price[i] = sc.nextInt();
        }
        int[] dp = new int[n + 1], firstCut = new int[n + 1];
        for (int len = 1; len <= n; len++) {
            for (int cut = 1; cut <= len; cut++) {
                if (price[cut] + dp[len - cut] > dp[len]) {
                    dp[len] = price[cut] + dp[len - cut];
                    firstCut[len] = cut;
                }
            }
        }
        System.out.println("Maximum revenue: " + dp[n]);
        System.out.print("Cuts used: ");
        int len = n;
        while (len > 0 && firstCut[len] > 0) {
            System.out.print(firstCut[len] + " ");
            len -= firstCut[len];
        }
        System.out.println("\\nTime: O(n^2), space: O(n).");
    }
}
