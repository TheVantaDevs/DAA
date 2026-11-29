
import java.util.*;

public class KruskalsAlgorithm {

    static class Edge {

        int u, v, w;

        Edge(int u, int v, int w) {
            this.u = u;
            this.v = v;
            this.w = w;
        }
    }

    static int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    static void union(int[] parent, int[] rank, int a, int b) {
        a = find(parent, a);
        b = find(parent, b);
        if (rank[a] < rank[b]) {
            parent[a] = b; 
        }else if (rank[a] > rank[b]) {
            parent[b] = a; 
        }else {
            parent[b] = a;
            rank[a]++;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of vertices and edges: ");
        int n = sc.nextInt(), m = sc.nextInt();
        Edge[] edges = new Edge[m];
        System.out.println("Enter edges (source destination weight), vertices 0 to " + (n - 1) + ":");
        for (int i = 0; i < m; i++) {
            edges[i] = new Edge(sc.nextInt(), sc.nextInt(), sc.nextInt());
        }
        Arrays.sort(edges, (a, b) -> a.w - b.w);
        int[] parent = new int[n], rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        int total = 0, count = 0;
        System.out.println("Edges in Minimum Spanning Tree:");
        for (Edge e : edges) {
            if (find(parent, e.u) != find(parent, e.v)) {
                union(parent, rank, e.u, e.v);
                System.out.println(e.u + " - " + e.v + " : " + e.w);
                total += e.w;
                count++;
                if (count == n - 1) {
                    break;
                }
            }
        }
        System.out.println("Total MST weight: " + total);
        if (count != n - 1) {
            System.out.println("Graph is disconnected; MST does not exist.");
        }
    }
}
