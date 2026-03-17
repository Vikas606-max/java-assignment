import java.util.*;

public class WeightedMaze {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // rows
        int m = sc.nextInt(); // cols

        int[][] grid = new int[n][m];

        // Input grid
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        int[][] dp = new int[n][m];

        // Start point
        dp[0][0] = grid[0][0];

        // First row
        for (int j = 1; j < m; j++) {
            dp[0][j] = Math.max(dp[0][j - 1], grid[0][j]);
        }

        // First column
        for (int i = 1; i < n; i++) {
            dp[i][0] = Math.max(dp[i - 1][0], grid[i][0]);
        }

        // Fill DP table
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                int fromTop = Math.max(dp[i - 1][j], grid[i][j]);
                int fromLeft = Math.max(dp[i][j - 1], grid[i][j]);

                dp[i][j] = Math.min(fromTop, fromLeft);
            }
        }

        // Result
        System.out.println("Minimum weight to exit = " + dp[n - 1][m - 1]);

        sc.close();
    }
}