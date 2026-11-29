
import java.util.Arrays;

public class Main {

    static void bubble(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int t = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = t;
                }

            }
        }
    }

    public static void main(String[] args) {
        int ar[] = {56, 1, 90, 7, 6};
        bubble(ar);
        System.out.println(Arrays.toString(ar));
    }
}
