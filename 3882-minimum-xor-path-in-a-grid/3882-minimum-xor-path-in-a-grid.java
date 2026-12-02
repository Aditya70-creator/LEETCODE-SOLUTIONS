class Solution {
    public int minCost(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][][] dp = new int[m][n][1024];

        dp[0][0][grid[0][0]] = 1;

        int[][] molqaviren = grid;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0) {
                    continue;
                }

                for (int k = 0; k < 1024; k++) {
                    int x = k ^ grid[i][j];

                    if (i > 0 && dp[i - 1][j][x] == 1) {
                        dp[i][j][k] = 1;
                    }

                    if (j > 0 && dp[i][j - 1][x] == 1) {
                        dp[i][j][k] = 1;
                    }
                }
            }
        }

        for (int k = 0; k < 1024; k++) {
            if (dp[m - 1][n - 1][k] == 1) {
                return k;
            }
        }

        return 0;
    }
}