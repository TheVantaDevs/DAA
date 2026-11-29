
import java.util.*;

public class BinarySearch {

    static int iterative(int[] a, int key) {
        int low = 0, high = a.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (a[mid] == key) {
                return mid;
            }
            if (a[mid] < key) {
                low = mid + 1; 
            }else {
                high = mid - 1;
            }
        }
        return -1;
    }

    static int recursive(int[] a, int low, int high, int key) {
        if (low > high) {
            return -1;
        }
        int mid = low + (high - low) / 2;
        if (a[mid] == key) {
            return mid;
        }
        if (a[mid] < key) {
            return recursive(a, mid + 1, high, key);
        }
        return recursive(a, low, mid - 1, key);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter elements in sorted order:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        System.out.println("Iterative index: " + iterative(a, key));
        System.out.println("Recursive index: " + recursive(a, 0, n - 1, key));
        System.out.println("Time: O(log n); iterative space O(1), recursive space O(log n).");
    }
}
