
import java.util.*;

public class Q17_FractionalKnapsack {

    static class Item {

        int weight, value;

        Item(int w, int v) {
            weight = w;
            value = v;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        Item[] items = new Item[n];
        int[] wt = new int[n], val = new int[n];
        System.out.println("Enter weight and value of each item:");
        for (int i = 0; i < n; i++) {
            wt[i] = sc.nextInt();
            val[i] = sc.nextInt();
            items[i] = new Item(wt[i], val[i]);
        }
        System.out.print("Enter capacity: ");
        int cap = sc.nextInt();
        Arrays.sort(items, (a, b) -> Double.compare((double) b.value / b.weight, (double) a.value / a.weight));
        double total = 0;
        int remaining = cap;
        for (Item item : items) {
            if (remaining == 0) {
                break;
            }
            int take = Math.min(remaining, item.weight);
            total += (double) take * item.value / item.weight;
            remaining -= take;
        }
        System.out.println("Fractional knapsack maximum value: " + total);

        int[][] dp = new int[n + 1][cap + 1];
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= cap; w++) {
                dp[i][w] = dp[i - 1][w];
                if (wt[i - 1] <= w) {
                    dp[i][w] = Math.max(dp[i][w], val[i - 1] + dp[i - 1][w - wt[i - 1]]);
                }
            }
        }
        System.out.println("0/1 knapsack maximum value: " + dp[n][cap]);
    }
}
// import java.util.*;

// public class FractionalKnapsack {
//     static class Item {
//         int weight, value;
//         Item(int weight, int value) {
//             this.weight = weight;
//             this.value = value;
//         }
//     }
//     public static void main(String[] args) {
//         Item[] items = {
//             new Item(10, 60),
//             new Item(20, 100),
//             new Item(30, 120)
//         };
//         int capacity = 50;
//         Arrays.sort(items, (a, b) ->
//                 Double.compare((double)b.value / b.weight,
//                                (double)a.value / a.weight));
//         double maxValue = 0;
//         for (Item item : items) {
//             if (capacity >= item.weight) {
//                 maxValue += item.value;
//                 capacity -= item.weight;
//             } else {
//                 maxValue += ((double)item.value / item.weight) * capacity;
//                 break;
//             }
//         }
//         System.out.println("Maximum Value = " + maxValue);
//     }
// }
