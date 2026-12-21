class Solution {

    public char[][] updateBoard(char[][] board, int[] click) {

        int r = click[0];
        int c = click[1];

        // Case 1: Clicked on a mine
        if (board[r][c] == 'M') {
            board[r][c] = 'X';
            return board;
        }

        // Case 2: Clicked on an empty cell
        dfs(board, r, c);

        return board;
    }

    private void dfs(char[][] board, int r, int c) {

        int m = board.length;
        int n = board[0].length;

        // Count adjacent mines
        int mines = 0;

        // Check all 8 directions
        for (int dr = -1; dr <= 1; dr++) {

            for (int dc = -1; dc <= 1; dc++) {

                int nr = r + dr;
                int nc = c + dc;

                // Ignore current cell
                if (dr == 0 && dc == 0) {
                    continue;
                }

                // Check boundaries
                if (nr >= 0 && nc >= 0 &&
                    nr < m && nc < n &&
                    board[nr][nc] == 'M') {

                    mines++;
                }
            }
        }

        // If adjacent mines exist
        if (mines > 0) {

            board[r][c] = (char)('0' + mines);
            return;
        }

        // No adjacent mines
        board[r][c] = 'B';

        // Explore all 8 neighboring cells
        for (int dr = -1; dr <= 1; dr++) {

            for (int dc = -1; dc <= 1; dc++) {

                int nr = r + dr;
                int nc = c + dc;

                if (nr >= 0 && nc >= 0 &&
                    nr < m && nc < n &&
                    board[nr][nc] == 'E') {

                    dfs(board, nr, nc);
                }
            }
        }
    }
}