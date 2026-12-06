# Lecture 74: Sudoku Solver — 2D Constraint Backtracking (`LC 37`)

## 1. Core Problem & Why Backtracking?
Given a partially filled $9 \times 9$ Sudoku grid (`'.'` denotes an empty cell), fill every empty cell with digits `'1'`–`'9'` such that:
1. Every **row** contains `'1'`–`'9'` without duplicates.
2. Every **column** contains `'1'`–`'9'` without duplicates.
3. Every **$3 \times 3$ sub-box** contains `'1'`–`'9'` without duplicates.

Because an early valid placement might lead to a dead end several cells later, we must **try a digit $\to$ recurse $\to$ undo (`'.'`)** if that branch fails.

---

## 2. Three Key Building Blocks

### A. Empty Cell Discovery (`emptyCellFinder`)
- Scans the $9 \times 9$ board to locate the next `'.'` cell.
- Uses an `int[] emptyCell = new int[2]` array (pass-by-reference in Java) to return `(rowIndex, colIndex)`.
- **Base Case:** If `emptyCellFinder` returns `false`, **zero empty cells remain** $\implies$ the Sudoku is completely solved $\implies$ `return true;`!

### B. 3-Way Safety Validation (`isSafe`)
Before placing `charValue` at `(rowIndex, colIndex)`:
1. **Row Check:** Loop `col` from `0` to `8` $\to$ check `board[rowIndex][col] == charValue`.
2. **Column Check:** Loop `row` from `0` to `8` $\to$ check `board[row][colIndex] == charValue`.
3. **$3 \times 3$ Sub-Box Check:**
   Snap `(rowIndex, colIndex)` to the **top-left corner** of its $3 \times 3$ box:
   ```java
   int row = rowIndex - (rowIndex % 3); // or 3 * (rowIndex / 3)
   int col = colIndex - (colIndex % 3); // or 3 * (colIndex / 3)
   ```
   Then check all 9 cells in `[row .. row + 2][col .. col + 2]`.

### C. Choose $\to$ Explore $\to$ Backtrack (`boolean solve`)
Unlike **N-Queens** (which finds *all* solutions), Sudoku only needs **one valid solution** and must **freeze the board** in place (`void solveSudoku`):
- Returning `boolean` from `solve` is critical:
  ```java
  if (solve(board)) {
      return true; // Propagate success immediately — DO NOT backtrack!
  }
  board[rowIndex][colIndex] = '.'; // Backtrack only if recursive branch returned false
  ```
- If all digits `'1'`–`'9'` fail at the current cell, `return false;` signals the caller frame to undo its choice and try the next digit.

---

## 3. Complexity & Optimization Notes
- **Time Complexity:** $\mathcal{O}(9^E)$ worst case ($E =$ empty cells $\le 81$), heavily pruned in practice by `isSafe`.
- **Space Complexity:** $\mathcal{O}(E)$ recursion stack depth ($\le 81$ frames).
- **Why 256 ms $\to$ How to reach 1–2 ms:**
  - Scanning the full $9 \times 9$ grid in `emptyCellFinder` and scanning 27 cells in `isSafe` on every recursive call adds constant overhead.
  - **Optimization:** Pass `(row, col)` coordinates directly (`solve(board, r, c + 1)`) instead of re-scanning from `(0, 0)`, and use three `boolean[9][9]` lookup tables (`rows`, `cols`, `boxes`) for $\mathcal{O}(1)$ safety checks!
