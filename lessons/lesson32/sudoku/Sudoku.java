import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Sudoku {

    public int[][] grid;
    public int nextPos;

    public Sudoku() {
        grid = new int[9][9];
        nextPos = 0;
    }

    public Sudoku(int[][] grid, int nextPos) {
        this.grid = grid;
        this.nextPos = nextPos;
    }

    public Sudoku(File file) throws IOException {
        this.grid = new int[9][9];
        this.nextPos = 0;
        try (Scanner scanner = new Scanner(file)) {
            for (int r = 0; r < 9; r++) {
                String line = scanner.nextLine();
                if (line == null || line.length() < 9) {
                    throw new IOException("Invalid sudoku file format: expected 9 lines of 9 digits each");
                }
                for (int c = 0; c < 9; c++) {
                    char digit = line.charAt(c);
                    // Allow '.' to represent empty cells as well
                    if (digit == '.') {
                        this.grid[r][c] = 0;
                        continue;
                    }
                    if (digit < '0' || digit > '9') {
                        throw new IOException("Invalid character in sudoku file: " + digit);
                    }
                    this.grid[r][c] = digit - '0';
                }
            }
        }
    }

    @Override
    public Sudoku clone() {
        int[][] newGrid = new int[9][9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                newGrid[r][c] = grid[r][c];
            }
        }
        return new Sudoku(newGrid, nextPos);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                sb.append(grid[r][c]);
                if (c == 2 || c == 5) {
                    sb.append("|");
                }
            }
            sb.append("\n");
            if (r == 2 || r == 5) {
                sb.append("---+---+---\n");
            }
        }
        return sb.toString();
    }
}
