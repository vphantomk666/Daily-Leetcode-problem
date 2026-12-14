class Solution {

    private int solve(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        int count = 0;

        for (int i = 0; i < m; i++) {
            dp[i] = grid[i].clone();
        }

        for (int i = m - 2; i >= 0; i--) {
            for (int j = 1; j < n - 1; j++) {

                if (grid[i][j] == 0) {
                    continue;
                }

                int left = dp[i+1][j-1];
                int mid = dp[i+1][j];
                int right = dp[i+1][j+1];

                dp[i][j] = 1 + Math.min(
                    left, Math.min(mid, right)
                );

                count += dp[i][j] - 1;
            }
        }

        return count;
    }

    public int countPyramids(int[][] grid) {
        int m = grid.length;

        int normal = solve(grid);

        int[][] reversed = new int[m][];

        for (int i = 0; i < m; i++) {
            reversed[i] = grid[m - 1 - i];
        }

        int inverse = solve(reversed);

        return normal + inverse;
    }
}