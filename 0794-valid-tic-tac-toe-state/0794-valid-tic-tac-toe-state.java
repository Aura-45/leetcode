class Solution {

    public boolean validTicTacToe(String[] board) {

        int xCount = 0;
        int oCount = 0;

        // Step 1: Count X and O
        for (String row : board) {
            for (char ch : row.toCharArray()) {

                if (ch == 'X') {
                    xCount++;
                } 
                else if (ch == 'O') {
                    oCount++;
                }
            }
        }

        // Step 2: Validate move counts
        if (xCount != oCount && xCount != oCount + 1) {
            return false;
        }

        // Step 3: Check winners
        boolean xWins = checkWinner(board, 'X');
        boolean oWins = checkWinner(board, 'O');

        // Step 4: Both cannot win
        if (xWins && oWins) {
            return false;
        }

        // Step 5: X wins only if X played one extra move
        if (xWins && xCount != oCount + 1) {
            return false;
        }

        // Step 6: O wins only if both counts are equal
        if (oWins && xCount != oCount) {
            return false;
        }

        return true;
    }

    private boolean checkWinner(String[] board, char player) {

        // Check rows
        for (int i = 0; i < 3; i++) {

            if (board[i].charAt(0) == player &&
                board[i].charAt(1) == player &&
                board[i].charAt(2) == player) {

                return true;
            }
        }

        // Check columns
        for (int j = 0; j < 3; j++) {

            if (board[0].charAt(j) == player &&
                board[1].charAt(j) == player &&
                board[2].charAt(j) == player) {

                return true;
            }
        }

        // Check first diagonal
        if (board[0].charAt(0) == player &&
            board[1].charAt(1) == player &&
            board[2].charAt(2) == player) {

            return true;
        }

        // Check second diagonal
        if (board[0].charAt(2) == player &&
            board[1].charAt(1) == player &&
            board[2].charAt(0) == player) {

            return true;
        }

        return false;
    }
}