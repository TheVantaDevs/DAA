
import java.util.*;

public class QuickSortPivot {

    static int partition(int[] a, int low, int high, int choice) {
        int pivotIndex;
        if (choice == 1) {
            pivotIndex = low;          // First element
         }else if (choice == 2) {
            pivotIndex = high;    // Last element
         }else {
            pivotIndex = low + (high - low) / 2;  // Middle element
        }
        int temp = a[pivotIndex];
        a[pivotIndex] = a[high];
        a[high] = temp;
        int pivot = a[high], i = low - 1;
        for (int j = low; j < high; j++) {
            if (a[j] <= pivot) {
                i++;
                temp = a[i];
                a[i] = a[j];
                a[j] = temp;
            }
        }
        temp = a[i + 1];
        a[i + 1] = a[high];
        a[high] = temp;
        return i + 1;
    }

    static void sort(int[] a, int low, int high, int choice) {
        if (low < high) {
            int p = partition(a, low, high, choice);
            sort(a, low, p - 1, choice);
            sort(a, p + 1, high, choice);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] original = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            original[i] = sc.nextInt();
        }
        for (int choice = 1; choice <= 3; choice++) {
            int[] a = original.clone();
            sort(a, 0, n - 1, choice);
            String name = choice == 1 ? "First pivot" : choice == 2 ? "Last pivot" : "Middle pivot";
            System.out.println(name + ": " + Arrays.toString(a));
        }
        System.out.println("Pivot choice can affect performance; average O(n log n), worst O(n^2).");
    }
}
