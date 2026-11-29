
import java.util.*;

public class MaximumMinimum {

    static int[] findMinMax(int[] a, int l, int r) {
        if (l == r) {
            return new int[]{a[l], a[l]};
        }
        if (r == l + 1) {
            if (a[l] < a[r]) {
                return new int[]{a[l], a[r]};
            }
            return new int[]{a[r], a[l]};
        }
        int mid = (l + r) / 2;
        int[] left = findMinMax(a, l, mid);
        int[] right = findMinMax(a, mid + 1, r);
        return new int[]{Math.min(left[0], right[0]), Math.max(left[1], right[1])};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Array must not be empty.");
            return;
        }
        int[] a = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int[] ans = findMinMax(a, 0, n - 1);
        System.out.println("Minimum: " + ans[0]);
        System.out.println("Maximum: " + ans[1]);
    }
}
