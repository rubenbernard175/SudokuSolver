import java.io.*;
import java.util.*;

public class KnightroSudokuDriver {
    public static void main(String[] args) throws IOException {
        
        // Scanner sc = new Scanner(new File("sudoku_input.txt"));
        Scanner sc = new Scanner(System.in);

        //Enter number of puzzles
        int n = sc.nextInt();

        //Enter board; 9 rows of 9 space separated integers (0-9), for each puzzle
        for (int k = 1; k <= n; k++) {
            int[][] board = new int[9][9];
            for (int i = 0; i < 9; i++)
                for (int j = 0; j < 9; j++)
                    board[i][j] = sc.nextInt();

            SudokuSolver solver = new SudokuSolver();
            System.out.println("\nPuzzle " + k + ":");
            if (solver.solve(board)) {
                for (int[] row : board) {
                    for (int num : row)
                        System.out.print(num + " ");
                    System.out.println();
                }
                // System.out.println();
            } else {
                System.out.println("No solution possible.");
            }
            System.out.println();
        }
        sc.close();
    }
}
