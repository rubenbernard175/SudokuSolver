/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/

/**
 * Name: Ruben Bernard
 * Course: COP3503C - Computer Science II
 *  Knightro Sudoku
 * OH HINT TA
 */
public class SudokuSolver {

    public boolean solve(int[][] board) {
        if (board == null || board.length != 9) return false; // check board size
        for (int i = 0; i < 9; i++) {
            if (board[i] == null || board[i].length != 9) return false; // check row size
        }

        if (!isValidInitialBoard(board)) return false; // ensure starting board is valid
        return backtrack(board); // begin solving
    }

    private boolean backtrack(int[][] board) {
        int[] pos = findEmpty(board); // find next empty cell
        if (pos == null) return true; // no empty means solved

        int r = pos[0], c = pos[1]; // row and column of empty cell
        for (int num = 1; num <= 9; num++) {
            if (isSafe(board, r, c, num)) { // test number
                board[r][c] = num; // place it
                if (backtrack(board)) return true; // recurse deeper
                board[r][c] = 0; // reset on failure
            }
        }
        return false; // trigger backtracking
    }

    private int[] findEmpty(int[][] board) {
        for (int i = 0; i < 9; i++) { // scan rows
            for (int j = 0; j < 9; j++) { // scan columns
                if (board[i][j] == 0) return new int[]{i, j}; // return first empty
            }
        }
        return null; // no empty found
    }

    private boolean isSafe(int[][] board, int row, int col, int val) {
        for (int k = 0; k < 9; k++) { // row and column check
            if (board[row][k] == val) return false; // duplicate in row
            if (board[k][col] == val) return false; // duplicate in col
        }

        int r0 = (row / 3) * 3; // top-left row of subgrid
        int c0 = (col / 3) * 3; // top-left col of subgrid
        for (int i = r0; i < r0 + 3; i++) {
            for (int j = c0; j < c0 + 3; j++) {
                if (board[i][j] == val) return false; // duplicate in box
            }
        }
        return true; // safe placement
    }

    private boolean isValidInitialBoard(int[][] board) {
        for (int r = 0; r < 9; r++) { // check all rows
            for (int c = 0; c < 9; c++) { // check all cols
                int v = board[r][c];
                if (v == 0) continue; // skip empty
                board[r][c] = 0; // temporarily clear
                boolean ok = (v >= 1 && v <= 9) && isSafe(board, r, c, v); // test value
                board[r][c] = v; // restore
                if (!ok) return false; // invalid found
            }
        }
        return true; // board is valid
    }
}