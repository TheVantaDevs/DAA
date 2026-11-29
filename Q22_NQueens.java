import java.util.*;

public class Q22_NQueens {
    static int count = 0;
    static boolean safe(int[][] board, int row, int col, int n) {
        for (int i = 0; i < row; i++) if (board[i][col] == 1) return false;
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--)
            if (board[i][j] == 1) return false;
        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++)
            if (board[i][j] == 1) return false;
        return true;
    }
    static void solve(int[][] board, int row, int n) {
        if (row == n) {
            count++;
            System.out.println("Solution " + count + ":");
            for (int[] line : board) {
                for (int x : line) System.out.print(x + " ");
                System.out.println();
            }
            System.out.println();
            return;
        }
        for (int col = 0; col < n; col++)
            if (safe(board, row, col, n)) {
                board[row][col] = 1;
                solve(board, row + 1, n);
                board[row][col] = 0;
            }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        if (n <= 0 || n > 12) { System.out.println("Enter N from 1 to 12."); return; }
        solve(new int[n][n], 0, n);
        System.out.println("Total solutions: " + count);
    }
}
