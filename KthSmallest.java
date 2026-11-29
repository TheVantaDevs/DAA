
import java.util.*;

public class KthSmallest {

    static int partition(int[] a, int low, int high) {
        int pivot = a[high], i = low;
        for (int j = low; j < high; j++) {
            if (a[j] <= pivot) {
                int t = a[i];
                a[i] = a[j];
                a[j] = t;
                i++;
            }
        }
        int t = a[i];
        a[i] = a[high];
        a[high] = t;
        return i;
    }

    static int quickSelect(int[] a, int low, int high, int k) {
        int p = partition(a, low, high);
        if (p == k) {
            return a[p];
        }
        if (p > k) {
            return quickSelect(a, low, p - 1, k);
        }
        return quickSelect(a, p + 1, high, k);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Enter k (1 for smallest): ");
        int k = sc.nextInt();
        if (k < 1 || k > n) {
            System.out.println("Invalid k.");
            return;
        }
        System.out.println(k + "th smallest element: " + quickSelect(a, 0, n - 1, k - 1));
        System.out.println("Average time: O(n), worst time: O(n^2).");
    }
}
