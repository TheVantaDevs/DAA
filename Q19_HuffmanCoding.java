
import java.util.*;

public class Q19_HuffmanCoding {

    static class Node {

        char ch;
        int freq;
        Node left, right;

        Node(char c, int f) {
            ch = c;
            freq = f;
        }

        Node(Node l, Node r) {
            ch = '#';
            freq = l.freq + r.freq;
            left = l;
            right = r;
        }
    }

    static void printCodes(Node root, String code) {
        if (root == null) {
            return;
        }
        if (root.left == null && root.right == null) {
            System.out.println(root.ch + " : " + (code.length() == 0 ? "0" : code));
            return;
        }
        printCodes(root.left, code + "0");
        printCodes(root.right, code + "1");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of characters: ");
        int n = sc.nextInt();
        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> a.freq - b.freq);
        System.out.println("Enter character and frequency:");
        for (int i = 0; i < n; i++) {
            pq.add(new Node(sc.next().charAt(0), sc.nextInt()));
        }
        if (n == 0) {
            return;
        }
        while (pq.size() > 1) {
            Node a = pq.poll(), b = pq.poll();
            pq.add(new Node(a, b));
        }
        System.out.println("Huffman codes:");
        printCodes(pq.poll(), "");
    }
}
