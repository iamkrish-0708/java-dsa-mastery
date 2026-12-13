package leetcode;

// LeetCode #37 - Sudoku Solver
// Difficulty: Hard (Top Interview 150)
// Problem: Write a program to solve a Sudoku puzzle by filling the empty cells.
//          A sudoku solution must satisfy all of the following rules:
//          1. Each of the digits 1-9 must occur exactly once in each row.
//          2. Each of the digits 1-9 must occur exactly once in each column.
//          3. Each of the digits 1-9 must occur exactly once in each of the 9 3x3 sub-boxes of the grid.
//          The '.' character indicates empty cells.
//
// =================================================================================================
// 💡 TECHNIQUE: 2D GRID CONSTRAINT BACKTRACKING (KRISH'S SOLVE - 256 ms ⚡)
// =================================================================================================
// - Mechanics & Lecture 74 Breakdown:
//     1. Empty Cell Discovery (emptyCellFinder):
//        Scan the 9x9 board to locate the next '.' cell and return its coordinates via int[] emptyCell.
//        - Base Case: If NO '.' cell remains, the entire board is validly filled -> return true!
//     2. 3-Way Constraint Validation (isSafe):
//        Before placing charValue ('1'..'9') at (rowIndex, colIndex):
//        - Row Check: Ensure charValue does not exist in board[rowIndex][0..8].
//        - Column Check: Ensure charValue does not exist in board[0..8][colIndex].
//        - 3x3 Subgrid Check: Snap to top-left corner of the 3x3 box using:
//              row = rowIndex - (rowIndex % 3)
//              col = colIndex - (colIndex % 3)
//          and scan the 3x3 block [row..row+2][col..col+2].
//     3. Choose -> Explore -> Backtrack with Early Exit:
//        - Place board[rowIndex][colIndex] = charValue.
//        - Recurse: if (solve(board)) return true; -> immediately bubbles up true without undoing!
//        - Backtrack: if no valid solution follows, restore board[rowIndex][colIndex] = '.' and try next digit.
//        - If digits 1..9 all fail, return false to trigger backtracking in the previous call frame.
//
// Complexity:
//   - Time Complexity: O(9^E) worst case, where E is the number of empty cells (heavily pruned by constraints).
//   - Space Complexity: O(E) Auxiliary Space for recursion call stack (at most 81 frames).
// =================================================================================================

public class LC37_SudokuSolver {

    // Helper: Find the next unassigned cell '.'
    static boolean emptyCellFinder(char[][] board, int[] emptyCell) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    emptyCell[0] = i;
                    emptyCell[1] = j;
                    return true;
                }
            }
        }
        return false;
    }

    // Helper: Validate row, column, and 3x3 sub-box constraints
    static boolean isSafe(char[][] board, char charValue, int rowIndex, int colIndex) {
        // horizontal check or entire row check
        for (int col = 0; col < 9; col++) {
            if (board[rowIndex][col] == charValue) {
                return false;
            }
        }
        // vertical check or entire column check
        for (int row = 0; row < 9; row++) {
            if (board[row][colIndex] == charValue) {
                return false;
            }
        }
        // 3x3 block check
        int row = rowIndex - (rowIndex % 3);
        int col = colIndex - (colIndex % 3);
        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                if (board[row + x][col + y] == charValue) {
                    return false;
                }
            }
        }

        // cell is safe for placing the charValue
        return true;
    }

    // Core Backtracking Solver (boolean return enables immediate freeze upon solution)
    static boolean solve(char[][] board) {
        // base case
        int[] emptyCell = new int[2];
        if (!emptyCellFinder(board, emptyCell)) {
            return true;
        }
        int rowIndex = emptyCell[0];
        int colIndex = emptyCell[1];
        for (int i = 1; i <= 9; i++) {
            char charValue = (char) (i + '0');
            if (isSafe(board, charValue, rowIndex, colIndex)) {
                board[rowIndex][colIndex] = charValue;
                // recursive call
                if (solve(board)) {
                    return true;
                }
                // backtrack
                board[rowIndex][colIndex] = '.';
            }
        }
        return false;
    }

    public void solveSudoku(char[][] board) {
        solve(board);
    }

    public static void main(String[] args) {
        LC37_SudokuSolver solver = new LC37_SudokuSolver();
        char[][] board = {
                {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
                {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
                {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
                {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
                {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
                {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
                {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
                {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
                {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };

        solver.solveSudoku(board);
        System.out.println("Solved Sudoku Board:");
        for (char[] row : board) {
            System.out.println(new String(row));
        }
        System.out.println("Expected row 0: 534678912"); // [added]
    }
}
