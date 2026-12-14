class Solution {
    public int count(int[][] grid) {
        int r = grid.length;
        int c = grid[0].length;
        int[][] dp = new int[r][c];
        int res = 0;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                dp[i][j] = grid[i][j];
            }
        }
        for (int i = 1; i < r; i++) {
            for (int j = 1; j < c - 1; j++) {
                if (grid[i][j] == 1) {
                    dp[i][j] = Math.min(
                            dp[i - 1][j - 1],
                            Math.min(dp[i - 1][j], dp[i - 1][j + 1])) + 1;
                    res += dp[i][j] - 1;
                }
            }
        }
        return res;
    }
    public int countPyramids(int[][] grid) {
        int res = count(grid);
        // Reverse rows
        int top = 0;
        int bottom = grid.length - 1;
        while (top < bottom) {
            int[] temp = grid[top];
            grid[top] = grid[bottom];
            grid[bottom] = temp;
            top++;
            bottom--;
        }
        res += count(grid);
        return res;
    }
}