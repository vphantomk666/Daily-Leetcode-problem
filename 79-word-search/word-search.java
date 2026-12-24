class Solution {

    int[][] directions = {
        {0, 1},   // Right
        {0, -1},  // Left
        {1, 0},   // Down
        {-1, 0}   // Up
    };

    private boolean solve(char[][] board, String word,int k, int i, int j) {

        int m = board.length;
        int n = board[0].length;

        if (i < 0 || i >= m || j < 0 || j >= n ||
            board[i][j] != word.charAt(k)) {
            return false;
        }

        if (k == word.length() - 1) {
            return true;
        }

        char temp = board[i][j];
        board[i][j] = '#';

        for (int[] dir : directions) {
            int nr = i + dir[0];
            int nc = j + dir[1];

            if (solve(board, word, k + 1, nr, nc)) {
                board[i][j] = temp;
                return true;
            }
        }

        board[i][j] = temp;

        return false;
    }

    public boolean exist(char[][] board, String word) {

        if (word.isEmpty()) return true;
        if (board.length == 0) return false;

        int m = board.length;
        int n = board[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (solve(board, word, 0, i, j)) {
                    return true;
                }
            }
        }

        return false;
    }
}