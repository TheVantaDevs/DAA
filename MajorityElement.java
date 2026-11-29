
import java.util.*;

public class MajorityElement {

    static int count(int[] a, int value, int l, int r) {
        int c = 0;
        for (int i = l; i <= r; i++) {
            if (a[i] == value) {
                c++;
            }
        }
        return c;
    }

    static int divide(int[] a, int l, int r) {
        if (l == r) {
            return a[l];
        }
        int mid = (l + r) / 2;
        int x = divide(a, l, mid), y = divide(a, mid + 1, r);
        if (x == y) {
            return x;
        }
        int cx = count(a, x, l, r), cy = count(a, y, l, r);
        return cx > cy ? x : y;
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
        if (n == 0) {
            return;
        }
        int candidate = divide(a, 0, n - 1);
        int freq = count(a, candidate, 0, n - 1);
        if (freq > n / 2) {
            System.out.println("Majority element (Divide and Conquer): " + candidate); 
        }else {
            System.out.println("No majority element.");
        }
        Map<Integer, Integer> map = new HashMap<>();
        for (int v : a) {
            map.put(v, map.getOrDefault(v, 0) + 1);
        }
        System.out.println("Counting approach:");
        boolean found = false;
        for (int v : map.keySet()) {
            if (map.get(v) > n / 2) {
                System.out.println("Majority element: " + v);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No majority element.");
        }
    }
}
