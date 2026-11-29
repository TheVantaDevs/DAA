
import java.util.*;

public class GraphColoring {

    static final int N = 4, COLORS = 3;

    static boolean safe(int[][] graph, int[] color, int vertex, int c) {
        for (int i = 0; i < N; i++) {
            if (graph[vertex][i] == 1 && color[i] == c) {
                return false;
            }
        }
        return true;
    }

    static void solve(int[][] graph, int[] color, int vertex) {
        if (vertex == N) {
            System.out.println(Arrays.toString(color));
            return;
        }
        for (int c = 1; c <= COLORS; c++) {
            if (safe(graph, color, vertex, c)) {
                color[vertex] = c;
                solve(graph, color, vertex + 1);
                color[vertex] = 0;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] graph = new int[N][N];
        System.out.println("Enter 4x4 adjacency matrix (0 or 1):");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                graph[i][j] = sc.nextInt();
            }
        }
        System.out.println("Possible color assignments (1, 2, 3):");
        solve(graph, new int[N], 0);
    }
}
