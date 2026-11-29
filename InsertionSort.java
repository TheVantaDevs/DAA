
import java.util.*;

public class InsertionSort {

    static void insertionSort(int[] a) {
        int comparisons = 0, shifts = 0;
        for (int i = 1; i < a.length; i++) {
            int key = a[i], j = i - 1;
            while (j >= 0) {
                comparisons++;
                if (a[j] > key) {
                    a[j + 1] = a[j];
                    shifts++;
                    j--;
                } else {
                    break;
                }
            }
            a[j + 1] = key;
        }
        System.out.println("Sorted array: " + Arrays.toString(a));
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Shifts: " + shifts);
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
        insertionSort(a);
        System.out.println("Best case: O(n), Average/Worst case: O(n^2), Space: O(1)");
    }
}
