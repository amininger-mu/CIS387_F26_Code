import java.util.Arrays;

public class EPState {
    public final int[][] grid;
    public final int zeroRow;
    public final int zeroCol;
    private final int N;

    public EPState(int[][] grid) {
        this.grid = grid;
        this.N = grid.length;
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                if (grid[r][c] == 0) {
                    zeroRow = r;
                    zeroCol = c;
                    return;
                }
            }
        }
        throw new IllegalArgumentException("No 0 cell in given grid");
    }


    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (this == obj) return true;
        if (!(obj instanceof EPState)) return false;
        EPState puzzle2 = (EPState)obj;
        return Arrays.deepEquals(grid, puzzle2.grid);
    }

    public int hashCode() {
        return Arrays.deepHashCode(grid);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                sb.append(String.format(" %2d", grid[r][c]));
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
