class Solution {
    public int countPyramids(int[][] grid) {
        return countUpright(grid) + countUpright(reverseRows(grid));
    }

    private int countUpright(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int total = 0;

        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    if (i == m - 1 || j == 0 || j == n - 1) {
                        dp[i][j] = 1;
                    } else {
                        int below = Math.min(dp[i + 1][j], Math.min(dp[i + 1][j - 1], dp[i + 1][j + 1]));
                        dp[i][j] = 1 + below;
                    }
                    // Only heights >= 2 have more than 1 cell
                    if (dp[i][j] > 1) {
                        total += dp[i][j] - 1;
                    }
                }
            }
        }
        return total;
    }

    private int[][] reverseRows(int[][] grid) {
        int m = grid.length;
        int[][] copy = new int[m][];
        for (int i = 0; i < m; i++) {
            copy[i] = grid[m - 1 - i].clone();
        }
        return copy;
    }
}