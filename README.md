# SudokuSolver
Sudoku solver that uses recursive backtracking to fill empty cells while validating row, column, and subgrid rules. Searches for numbers 1–9, backtracks when invalid, and completes fully solvable puzzles.
# 🧩 Knightro Sudoku Solver — Java Backtracking Algorithm

Backtracking-based Sudoku solver built for COP3503C. Knightro discovers a magical 9×9 grid, and this solver fills empty cells using recursion + constraint checking. Ensures valid row, column, and 3×3 subgrid values, and returns a completed puzzle if solvable.  [oai_citation:0‡COP3503C_Fall25-PA2.pdf](sediment://file_0000000031c071fd9f05891afb155b1c)

---

## 🔥 Features
- Solves any valid 9×9 Sudoku puzzle
- Uses **recursive backtracking search**
- Validates row, column, and subgrid constraints
- Returns true/false depending on solvability
- Efficient pruning to reduce branching

---

## 📂 Input/Output (via driver)
Driver reads:
