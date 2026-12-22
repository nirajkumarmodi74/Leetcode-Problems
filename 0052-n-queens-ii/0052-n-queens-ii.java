class Solution {
    static int ans;
    static char[][] board;

    private static boolean isSafe(int row, int col, int n) {
        // Diagonal Upward
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }
        // Diagonal Downward
        for (int i = row, j = col; i < n && j >= 0; i++, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }
        // ROW Checking
        for (int j = col; j >= 0; j--) {
            if (board[row][j] == 'Q') {
                return false;
            }
        }
        return true;
    }

    public static void solve(int col, int n) {
        if (col >= n) {
            ans++;
            return;
        }
        for (int row = 0; row < n; row++) {
            if (isSafe(row, col, n)) {
                board[row][col] = 'Q';
                solve(col + 1, n);
                board[row][col] = '.';
            }
        }
    }

    public int totalNQueens(int n) {
        ans = 0;
        board = new char[n][n];
        // for(int i=0;i<n;i++){
        //     Arrays.fill(board[i],'.');
        // }
        for (char[] elem : board) {
            Arrays.fill(elem, '.');
        }
        int col = 0;
        solve(col, n);
        return ans;
    }
}