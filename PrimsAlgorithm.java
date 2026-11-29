
import java.util.*;

public class PrimsAlgorithm {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of vertices: ");
        int n = sc.nextInt();
        int[][] graph = new int[n][n];
        System.out.println("Enter adjacency matrix (0 means no edge):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                graph[i][j] = sc.nextInt();
            }
        }

        int[] key = new int[n], parent = new int[n];
        boolean[] used = new boolean[n];
        Arrays.fill(key, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        key[0] = 0;
        int total = 0;
        for (int count = 0; count < n; count++) {
            int u = -1;
            for (int i = 0; i < n; i++) {
                if (!used[i] && (u == -1 || key[i] < key[u])) {
                    u = i;
                }
            }
            if (u == -1 || key[u] == Integer.MAX_VALUE) {
                System.out.println("Graph is disconnected; MST does not exist.");
                return;
            }
            used[u] = true;
            total += key[u];
            for (int v = 0; v < n; v++) {
                if (graph[u][v] != 0 && !used[v] && graph[u][v] < key[v]) {
                    key[v] = graph[u][v];
                    parent[v] = u;
                }
            }
        }
        System.out.println("Edges in Minimum Spanning Tree:");
        for (int i = 1; i < n; i++) {
            System.out.println(parent[i] + " - " + i + " : " + key[i]);
        }
        System.out.println("Total MST weight: " + total);
        System.out.println("Time complexity with adjacency matrix: O(V^2).");
    }
}
