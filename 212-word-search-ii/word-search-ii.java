class Solution {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word = null;
    }

    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = new TrieNode();
        for (String w : words) {
            TrieNode node = root;
            for (char c : w.toCharArray()) {
                int idx = c - 'a';
                if (node.children[idx] == null) node.children[idx] = new TrieNode();
                node = node.children[idx];
            }
            node.word = w;
        }

        List<String> res = new ArrayList<>();
        int m = board.length, n = board[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dfs(board, root, i, j, res);
            }
        }
        return res;
    }

    private void dfs(char[][] board, TrieNode node, int i, int j, List<String> res) {
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length) return;

        char c = board[i][j];
        if (c == '#' || node.children[c - 'a'] == null) return;

        node = node.children[c - 'a'];

        if (node.word != null) {
            res.add(node.word);
            node.word = null;
        }

        char temp = board[i][j];
        board[i][j] = '#';

        dfs(board, node, i + 1, j, res);
        dfs(board, node, i - 1, j, res);
        dfs(board, node, i, j + 1, res);
        dfs(board, node, i, j - 1, res);

        board[i][j] = temp;
    }
}