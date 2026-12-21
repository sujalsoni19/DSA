package leetcode.Recursion;

// lc 79. Word Search
// the approach is to use backtracking to find the word in the board. We will start from each cell in the board and try to find the word by moving in all four directions (up, down, left, right). We will keep track of the visited cells to avoid revisiting them. If we find the word, we return true; otherwise, we return false.
// use or(||) for four directions coz we need only one direction to be true to return true. If all four directions are false, we return false.

public class WordSearch {
    class Solution {
        public boolean exist(char[][] board, String word) {
            int m = board.length;
            int n = board[0].length;
            boolean[][] visited = new boolean[m][n];

            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (comb(board, visited, word, i, j, 0))
                        return true;
                }
            }
            return false;
        }

        private boolean comb(char[][] board, boolean[][] visited, String word, int r, int c, int index) {
            if (index == word.length())
                return true;

            if (r < 0 || r >= board.length || c < 0 || c >= board[0].length)
                return false;

            if (visited[r][c] || board[r][c] != word.charAt(index))
                return false;

            visited[r][c] = true;

            boolean found = comb(board, visited, word, r + 1, c, index + 1) ||
                    comb(board, visited, word, r - 1, c, index + 1) ||
                    comb(board, visited, word, r, c + 1, index + 1) ||
                    comb(board, visited, word, r, c - 1, index + 1);

            visited[r][c] = false;

            return found;
        }
    }
}
