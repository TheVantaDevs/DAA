
import java.util.*;

public class CoinChange {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of coin types: ");
        int n = sc.nextInt();
        int[] coins = new int[n];
        System.out.println("Enter coin denominations:");
        for (int i = 0; i < n; i++) {
            coins[i] = sc.nextInt();
        }
        Arrays.sort(coins);
        System.out.print("Enter amount: ");
        int amount = sc.nextInt();
        int count = 0;
        System.out.print("Coins selected (greedy): ");
        for (int i = n - 1; i >= 0; i--) {
            while (amount >= coins[i] && coins[i] > 0) {
                amount -= coins[i];
                count++;
                System.out.print(coins[i] + " ");
            }
        }
        if (amount == 0) {
            System.out.println("\\nMinimum coins (for canonical coin systems, greedy works): " + count); 
        }else {
            System.out.println("\\nExact amount cannot be formed using the given coins.");
        }
        System.out.println("Note: Greedy does not give the minimum for every possible coin system.");
    }
}
