/**********************************************************
 * Defines the search space for a Sudoku Puzzle
 * 
 * Given a 9x9 grid, place digits 1-9
 *   so that every row, column, and 3x3 box contain no duplicates
 * 
 * This contains methods for implementing the search space
 * -- initialState() -> s
 * -- isSolution(s) -> boolean
 * -- getValidDigits(s) -> { a }
 * -- markDigit(s, d) -> s'
 **********************************************************/
import java.util.ArrayList;
import java.util.Arrays;

public class SudokuStateSpace {

    // Returns the initial state (no queens on board)
    public Sudoku initialState() {
        return new Sudoku();
    }

    // Returns true if all columns are filled (next column = N)
    public boolean isSolution(Sudoku sudoku) {
        return sudoku.nextPos == 81;
    }

    // Returns a list of valid actions in the given state
    // - checks which spots in the current row are still valid
    public Iterable<Integer> getValidDigits(Sudoku sudoku) {

        // Track which of the values are still valid
        boolean[] isValid = new boolean[10];
        Arrays.fill(isValid, true);

        int row = sudoku.nextPos / 9;
        int col = sudoku.nextPos % 9;

        // Mark all digits that exist in the same row
        for (int c = 0; c < 9; c++) {
            isValid[sudoku.grid[row][c]] = false;
        }

        // Mark all digits that exist in the same column
        for (int r = 0; r < 9; r++) {
            isValid[sudoku.grid[r][col]] = false;
        }

        // Mark all digits that exist in the same 3x3 box
        int boxRow = row / 3;
        int boxCol = col / 3;
        for (int br = 0; br < 3; br++) {
            for (int bc = 0; bc < 3; bc++) {
                isValid[sudoku.grid[3*boxRow + br][3*boxCol + bc]] = false;
            }
        }

        // Compile the list of valid digits
        var validDigits = new ArrayList<Integer>();
        for (int digit = 1; digit <= 9; digit++) {
            if (isValid[digit]) {
                validDigits.add(digit);
            }
        }

        return validDigits;
    }

    // Returns the state after applying the given action
    public Sudoku markDigitOnCopy(Sudoku sudoku, int digit) {
        Sudoku newSudoku = sudoku.clone();
        int row = sudoku.nextPos / 9;
        int col = sudoku.nextPos % 9;
        newSudoku.grid[row][col] = digit;
        newSudoku.nextPos++;
        return newSudoku;
    }

    // Modfies the given state after applying the given action
    public void markDigit(Sudoku sudoku, int digit) {
        int row = sudoku.nextPos / 9;
        int col = sudoku.nextPos % 9;
        sudoku.grid[row][col] = digit;
        sudoku.nextPos++;
    }

    // Modifies the given state after undoing the last action
    public void undoDigit(Sudoku sudoku) {
        sudoku.nextPos--;
        int row = sudoku.nextPos / 9;
        int col = sudoku.nextPos % 9;
        sudoku.grid[row][col] = 0;
    }
}
